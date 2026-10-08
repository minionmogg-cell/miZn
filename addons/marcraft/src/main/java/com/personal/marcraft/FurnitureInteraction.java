package com.personal.marcraft;
import com.personal.mizunocraft.ModelShapeBlock;
import com.personal.mizunocraft.RotationKeyItem;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import net.neoforged.bus.api.EventPriority;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;
import net.neoforged.neoforge.event.entity.player.PlayerEvent;

@EventBusSubscriber(modid=MarcraftAddon.MODID)
public final class FurnitureInteraction {
    record Target(BlockPos pos,Vec3 hit){}
    static boolean handles(Player player,FurnitureLayout layout){
        if(player.getMainHandItem().getItem() instanceof RotationKeyItem)return false;
        return layout.boards().length>0 || (player.getMainHandItem().isEmpty()&&!player.isShiftKeyDown()&&!player.isPassenger());
    }
    /** Scan only on a use action. Exact source solids include the overhanging shelves. */
    static Target pick(Player player){
        var level=player.level();var eye=player.getEyePosition();
        var end=eye.add(player.getLookAngle().scale(player.blockInteractionRange()));
        Target best=null;double distance=Double.POSITIVE_INFINITY;
        int x0=(int)Math.floor(Math.min(eye.x,end.x))-2,x1=(int)Math.floor(Math.max(eye.x,end.x))+2;
        int y0=(int)Math.floor(Math.min(eye.y,end.y))-2,y1=(int)Math.floor(Math.max(eye.y,end.y))+2;
        int z0=(int)Math.floor(Math.min(eye.z,end.z))-2,z1=(int)Math.floor(Math.max(eye.z,end.z))+2;
        for(int x=x0;x<=x1;x++)for(int y=y0;y<=y1;y++)for(int z=z0;z<=z1;z++){
            var pos=new BlockPos(x,y,z);if(!level.hasChunkAt(pos))continue;
            var state=level.getBlockState(pos);var layout=FurnitureLayout.of(state);
            if(layout==null||!handles(player,layout))continue;
            var hit=layout.hit(FurnitureLayout.local(eye,pos,state),FurnitureLayout.local(end,pos,state));
            if(hit==null)continue;
            var world=FurnitureLayout.world(hit,pos,state);double candidate=world.distanceToSqr(eye);
            if(candidate<distance){best=new Target(pos,world);distance=candidate;}
        }
        if(best!=null){
            var obstruction=level.clip(new ClipContext(eye,best.hit(),ClipContext.Block.OUTLINE,ClipContext.Fluid.NONE,player));
            if(obstruction.getType()!=HitResult.Type.MISS&&!obstruction.getBlockPos().equals(best.pos())
                    && obstruction.getLocation().distanceToSqr(eye)+.0001<distance)return null;
            var entityArea=player.getBoundingBox().expandTowards(best.hit().subtract(eye)).inflate(1);
            for(var entity:level.getEntities(player,entityArea,e->e.isPickable()&&!e.isSpectator())){
                var hit=entity.getBoundingBox().inflate(entity.getPickRadius()).clip(eye,best.hit());
                if(hit.isPresent()&&hit.get().distanceToSqr(eye)+.0001<distance)return null;
            }
        }
        return best;
    }
    static void request(ServerPlayer player,BlockPos requested){
        if(!player.isAlive()||player.isSpectator()||!player.mayBuild())return;
        var target=pick(player);
        if(target==null||!target.pos().equals(requested))return;
        var hit=new BlockHitResult(target.hit(),Direction.UP,target.pos(),false);
        // Reuse ordinary protection events; canceled events never reach our LOWEST handler.
        NeoForge.EVENT_BUS.post(new PlayerInteractEvent.RightClickBlock(player,InteractionHand.MAIN_HAND,target.pos(),hit));
    }
    @SubscribeEvent(priority=EventPriority.LOWEST)
    public static void interact(PlayerInteractEvent.RightClickBlock event){
        if(event.getHand()!=InteractionHand.MAIN_HAND)return;
        var player=event.getEntity();var level=event.getLevel();var pos=event.getPos();var state=level.getBlockState(pos);
        var layout=FurnitureLayout.of(state);if(layout==null||!handles(player,layout))return;
        event.setCanceled(true);event.setCancellationResult(InteractionResult.sidedSuccess(level.isClientSide()));
        if(!(level instanceof ServerLevel server)||!player.isAlive()||player.isSpectator()||!player.mayBuild()
            ||!server.mayInteract(player,pos)||!player.canInteractWithBlock(pos,1)){
            event.setCancellationResult(InteractionResult.FAIL);return;
        }
        var eye=player.getEyePosition();var hit=event.getHitVec().getLocation();
        if(hit.distanceToSqr(eye)>Math.pow(player.blockInteractionRange()+.1,2)){
            event.setCancellationResult(InteractionResult.FAIL);return;
        }
        var trace=layout.hit(FurnitureLayout.local(eye,pos,state),FurnitureLayout.local(hit.add(hit.subtract(eye).normalize().scale(.02)),pos,state));
        if(trace==null){event.setCancellationResult(InteractionResult.FAIL);return;}
        var obstruction=server.clip(new ClipContext(eye,hit,ClipContext.Block.OUTLINE,ClipContext.Fluid.NONE,player));
        if(obstruction.getType()!=HitResult.Type.MISS&&!obstruction.getBlockPos().equals(pos)
            && obstruction.getLocation().distanceToSqr(eye)+.0001<hit.distanceToSqr(eye)){
            event.setCancellationResult(InteractionResult.FAIL);return;
        }
        var data=player.getPersistentData();long now=server.getGameTime();
        if(data.contains("marcraft_use_tick")&&data.getLong("marcraft_use_tick")==now)return;
        data.putLong("marcraft_use_tick",now);
        boolean success=use(server,player,pos,FurnitureLayout.local(hit,pos,state));
        if(!success)event.setCancellationResult(InteractionResult.FAIL);
    }
    static boolean use(ServerLevel level,Player player,BlockPos pos,Vec3 localHit){
        var state=level.getBlockState(pos);var layout=FurnitureLayout.of(state);if(layout==null)return false;
        if(layout.boards().length>0&&level.getBlockEntity(pos) instanceof TrayBlockEntity tray){
            int slot=layout.slot(localHit);var held=player.getMainHandItem();
            if(!held.isEmpty())return tray.insert(slot,held,player.getAbilities().instabuild);
            var taken=tray.extract(slot);if(taken.isEmpty())return false;
            if(!player.getInventory().add(taken))player.drop(taken,false);
            return true;
        }
        if(layout.seats().length!=2||!player.getMainHandItem().isEmpty()||player.isPassenger()||player.isShiftKeyDown())return false;
        int first=layout.seats()[0].distanceToSqr(localHit)<=layout.seats()[1].distanceToSqr(localHit)?0:1;
        for(int i=0;i<2;i++){
            int slot=(first+i)%2;
            var occupied=level.getEntitiesOfClass(DaybedSeatEntity.class,new AABB(pos).inflate(3),s->s.anchor().equals(pos)&&s.slot()==slot&&!s.isRemoved());
            if(occupied.stream().anyMatch(s->s.isVehicle()))continue;
            occupied.forEach(DaybedSeatEntity::discard);
            var seat=FurnitureRegistration.SEAT.get().create(level);if(seat==null)return false;
            seat.bind(pos,state,player.position(),player.getUUID(),slot);
            var point=FurnitureLayout.world(layout.seats()[slot],pos,state);
            seat.setPos(point.x,point.y+.025,point.z);seat.setYRot(state.getValue(ModelShapeBlock.YAW)*45+180);
            if(!level.addFreshEntity(seat)){seat.discard();return false;}
            if(player.startRiding(seat,true)){player.setYRot(seat.getYRot());player.setYHeadRot(seat.getYRot());return true;}
            seat.discard();
        }
        return false;
    }
    @SubscribeEvent public static void logout(PlayerEvent.PlayerLoggedOutEvent event){
        if(event.getEntity().getVehicle() instanceof DaybedSeatEntity seat){event.getEntity().stopRiding();seat.discard();}
    }
}
