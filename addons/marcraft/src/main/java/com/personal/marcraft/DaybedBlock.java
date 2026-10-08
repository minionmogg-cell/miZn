package com.personal.marcraft;
import com.personal.mizunocraft.ModelShapeBlock;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
final class DaybedBlock extends ModelShapeBlock {
    DaybedBlock(String id,BlockBehaviour.Properties properties){super(id,properties);}
    @Override protected void onRemove(BlockState state,Level level,BlockPos pos,BlockState next,boolean moved){
        if(state!=next&&level instanceof ServerLevel server)
            for(var seat:server.getEntitiesOfClass(DaybedSeatEntity.class,new AABB(pos).inflate(3),s->s.anchor().equals(pos))){
                seat.ejectPassengers();seat.discard();
            }
        super.onRemove(state,level,pos,next,moved);
    }
}
