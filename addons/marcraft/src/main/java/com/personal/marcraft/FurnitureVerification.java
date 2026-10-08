package com.personal.marcraft;
import com.mojang.authlib.GameProfile;
import com.personal.mizunocraft.ModelShapeBlock;
import java.util.UUID;
import net.minecraft.core.BlockPos;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.network.Connection;
import net.minecraft.network.PacketListener;
import net.minecraft.network.PacketSendListener;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.PacketFlow;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.level.ClientInformation;
import net.minecraft.server.network.CommonListenerCookie;
import net.minecraft.server.network.ServerGamePacketListenerImpl;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.GameType;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.neoforged.bus.api.EventPriority;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;

@EventBusSubscriber(modid=MarcraftAddon.MODID)
public final class FurnitureVerification {
    private static boolean protect;
    private static BlockPos testPos;
    @SubscribeEvent(priority=EventPriority.HIGHEST) public static void protectTest(PlayerInteractEvent.RightClickBlock event){
        if(protect&&event.getPos().equals(testPos))event.setCanceled(true);
    }
    private static void check(boolean pass,String reason){if(!pass)throw new IllegalStateException("Marcraft furniture: "+reason);}
    static void verify(ServerLevel level){
        var pos=new BlockPos(level.getSharedSpawnPos().getX()+8,200,level.getSharedSpawnPos().getZ());testPos=pos;
        var before=level.getBlockState(pos);var area=new AABB(pos).inflate(4);
        var players=new ServerPlayer[3];
        for(int i=0;i<3;i++){
            var profile=new GameProfile(UUID.nameUUIDFromBytes(("marcraft_ci_"+i).getBytes(java.nio.charset.StandardCharsets.UTF_8)),"MarcraftCI"+i);
            players[i]=new ServerPlayer(level.getServer(),level,profile,ClientInformation.createDefault());
            players[i].connection=new ServerGamePacketListenerImpl(level.getServer(),new OfflineConnection(),players[i],CommonListenerCookie.createInitial(profile,false)){
                @Override public void send(Packet<?> packet){}
                @Override public void send(Packet<?> packet,PacketSendListener listener){}
            };
            players[i].gameMode.changeGameModeForPlayer(GameType.SURVIVAL);players[i].getInventory().clearContent();
        }
        try{
            int testedSlots=0;
            for(var entry:GeneratedFurniture.ALL.entrySet()){
                var id=ResourceLocation.fromNamespaceAndPath(MarcraftAddon.MODID,entry.getKey());var block=BuiltInRegistries.BLOCK.get(id);
                var layout=entry.getValue();level.setBlock(pos,block.defaultBlockState(),3);
                if(layout.boards().length>0){
                    var tray=(TrayBlockEntity)level.getBlockEntity(pos);
                    check(tray!=null&&tray.size()==(entry.getKey().equals("tray_rack")?4:12),"capacity "+id);
                    for(int yaw=0;yaw<8;yaw++){
                        var state=block.defaultBlockState().setValue(ModelShapeBlock.YAW,yaw);level.setBlock(pos,state,3);
                        check(level.getBlockEntity(pos)==tray,"yaw lost inventory "+id);
                        for(int slot=0;slot<tray.size();slot++){
                            var point=layout.point(slot);var world=FurnitureLayout.world(point,pos,state);
                            var back=FurnitureLayout.local(world,pos,state);
                            check(point.distanceToSqr(back)<1e-10&&layout.slot(back)==slot,"slot transform "+id+" yaw "+yaw);
                            var board=layout.boards()[slot/layout.boards()[0].columns()];
                            var normal=FurnitureLayout.rotate(new Vec3(0,1,0),0,board.part().angle());
                            var hit=board.part().hit(point.add(normal.scale(3)),point.subtract(normal.scale(3)));
                            check(hit!=null&&hit.distanceToSqr(point)<.001,"item is not on source shelf "+id);
                        }
                    }
                    level.setBlock(pos,block.defaultBlockState(),3);
                    for(int slot=0;slot<tray.size();slot++){
                        var input=new ItemStack(slot%2==0?Items.DIAMOND:Items.IRON_SWORD,2);
                        input.set(DataComponents.CUSTOM_NAME,Component.literal("Shelf "+slot));
                        if(input.isDamageableItem())input.setDamageValue(42);
                        check(tray.insert(slot,input,false)&&input.getCount()==1,"insert/payment");
                        check(!tray.insert(slot,input,false)&&input.getCount()==1,"occupied slot consumed item");testedSlots++;
                    }
                    var saved=tray.getUpdateTag(level.registryAccess());
                    var clone=new TrayBlockEntity(pos,level.getBlockState(pos));clone.loadAdditional(saved,level.registryAccess());
                    for(int slot=0;slot<tray.size();slot++)check(ItemStack.matches(clone.item(slot),tray.item(slot)),"item component save/load");
                    check(tray.getUpdatePacket()!=null,"missing synchronization packet");
                    var taken=tray.extract(0);check(!taken.isEmpty()&&tray.extract(0).isEmpty(),"duplicate extraction");
                    check(tray.insert(0,taken,false),"reinsert");
                    int beforeDrops=level.getEntitiesOfClass(ItemEntity.class,area).stream().mapToInt(e->e.getItem().getCount()).sum();
                    level.setBlock(pos,Blocks.AIR.defaultBlockState(),3);
                    int afterDrops=level.getEntitiesOfClass(ItemEntity.class,area).stream().mapToInt(e->e.getItem().getCount()).sum();
                    check(afterDrops-beforeDrops==tray.size(),"break lost or duplicated items");
                    tray.dropAll();check(level.getEntitiesOfClass(ItemEntity.class,area).stream().mapToInt(e->e.getItem().getCount()).sum()==afterDrops,"repeat break duplicated items");
                }else{
                    for(int yaw=0;yaw<8;yaw++){
                        var state=block.defaultBlockState().setValue(ModelShapeBlock.YAW,yaw);level.setBlock(pos,state,3);
                        for(var player:players){player.setItemInHand(InteractionHand.MAIN_HAND,ItemStack.EMPTY);player.setPos(pos.getX(),200,pos.getZ()-2);}
                        players[0].setPos(FurnitureLayout.world(layout.seats()[0],pos,state));
                        check(FurnitureInteraction.use(level,players[0],pos,layout.seats()[0]),"first passenger "+id);
                        players[1].setPos(FurnitureLayout.world(layout.seats()[1],pos,state));
                        check(FurnitureInteraction.use(level,players[1],pos,layout.seats()[0]),"second passenger fallback "+id);
                        check(!FurnitureInteraction.use(level,players[2],pos,layout.seats()[1]),"third passenger occupied daybed");
                        var seats=level.getEntitiesOfClass(DaybedSeatEntity.class,area,s->s.anchor().equals(pos));
                        check(seats.size()==2&&players[0].getVehicle()!=players[1].getVehicle(),"independent passenger slots");
                        for(var seat:seats){
                            var expected=FurnitureLayout.world(layout.seats()[seat.slot()],pos,state).add(0,.025,0);
                            check(seat.position().distanceToSqr(expected)<1e-9&&!seat.shouldBeSaved(),"seat position/save "+id);
                        }
                        var freed=(DaybedSeatEntity)players[0].getVehicle();players[0].stopRiding();freed.tick();
                        check(freed.isRemoved()&&FurnitureInteraction.use(level,players[2],pos,layout.seats()[0]),"dismount did not free seat");
                        level.setBlock(pos,state.setValue(ModelShapeBlock.YAW,(yaw+1)%8),3);
                        check(!players[1].isPassenger()&&!players[2].isPassenger(),"rotation retained passengers");
                        check(level.getEntitiesOfClass(DaybedSeatEntity.class,area,s->!s.isRemoved()).isEmpty(),"orphan seats");
                    }
                }
            }
            var rack=BuiltInRegistries.BLOCK.get(ResourceLocation.fromNamespaceAndPath(MarcraftAddon.MODID,"tray_rack_dual_b"));
            level.setBlock(pos,rack.defaultBlockState(),3);var tray=(TrayBlockEntity)level.getBlockEntity(pos);
            var layout=FurnitureLayout.of(level.getBlockState(pos));int top=tray.size()-2;
            var target=FurnitureLayout.world(layout.point(top),pos,level.getBlockState(pos));var player=players[0];
            aim(player,target.add(0,.2,-3),target);player.setItemInHand(InteractionHand.MAIN_HAND,new ItemStack(Items.APPLE,2));
            player.getPersistentData().remove("marcraft_use_tick");
            var picked=FurnitureInteraction.pick(player);check(picked!=null&&picked.pos().equals(pos),"overhanging top shelf ray");
            FurnitureInteraction.request(player,pos.east());check(tray.item(top).isEmpty(),"forged anchor accepted");
            protect=true;FurnitureInteraction.request(player,pos);protect=false;
            check(tray.item(top).isEmpty()&&player.getMainHandItem().getCount()==2,"protection event bypassed");
            FurnitureInteraction.request(player,pos);check(!tray.item(top).isEmpty()&&player.getMainHandItem().getCount()==1,"top shelf request/payment");
            player.setItemInHand(InteractionHand.MAIN_HAND,ItemStack.EMPTY);FurnitureInteraction.request(player,pos);
            check(!tray.item(top).isEmpty(),"same-tick request bypassed throttle");
            player.getPersistentData().remove("marcraft_use_tick");FurnitureInteraction.request(player,pos);
            check(tray.item(top).isEmpty()&&player.getInventory().countItem(Items.APPLE)==1,"tap did not return item");
            player.setItemInHand(InteractionHand.MAIN_HAND,new ItemStack(Items.APPLE,2));
            player.getPersistentData().remove("marcraft_use_tick");
            var wall=BlockPos.containing(player.getEyePosition().add(player.getLookAngle().scale(1)));var oldWall=level.getBlockState(wall);
            try{level.setBlock(wall,Blocks.STONE.defaultBlockState(),3);FurnitureInteraction.request(player,pos);check(tray.item(top).isEmpty(),"request through wall");}
            finally{level.setBlock(wall,oldWall,3);}
            aim(player,target.add(0,.2,-10),target);FurnitureInteraction.request(player,pos);check(tray.item(top).isEmpty(),"out-of-reach request");
            aim(player,target.add(0,.2,-3),target);player.gameMode.changeGameModeForPlayer(GameType.SPECTATOR);
            FurnitureInteraction.request(player,pos);check(tray.item(top).isEmpty(),"spectator request");
            player.gameMode.changeGameModeForPlayer(GameType.SURVIVAL);
            check(testedSlots==28,"not every tray slot tested");
            org.slf4j.LoggerFactory.getLogger(MarcraftAddon.MODID).info("MARCRAFT_FURNITURE_VERIFIED: 28 tray slots, 6 two-seat daybeds, all 8 yaws; payment, NBT/components, synchronization, break drops, upper-shelf ray, protections and forged/repeated requests pass");
        }finally{
            protect=false;
            for(var player:players){player.stopRiding();player.getInventory().clearContent();player.getPersistentData().remove("marcraft_use_tick");}
            level.getEntitiesOfClass(DaybedSeatEntity.class,area).forEach(DaybedSeatEntity::discard);
            level.setBlock(pos,before,3);level.getEntitiesOfClass(ItemEntity.class,area).forEach(ItemEntity::discard);
        }
    }
    private static void aim(ServerPlayer player,Vec3 eye,Vec3 target){
        player.setPos(eye.x,eye.y-player.getEyeHeight(),eye.z);var delta=target.subtract(eye);
        player.setYRot((float)(Math.toDegrees(Math.atan2(delta.z,delta.x))-90));
        player.setXRot((float)-Math.toDegrees(Math.atan2(delta.y,Math.sqrt(delta.x*delta.x+delta.z*delta.z))));
    }
    /** Match NeoForge's dummy connection, but keep normal ServerPlayer riding/teleport behavior. */
    private static final class OfflineConnection extends Connection {
        OfflineConnection(){super(PacketFlow.SERVERBOUND);}
        @Override public void setListenerForServerboundHandshake(PacketListener listener){}
    }
}
