package com.personal.marcraft;

import com.personal.mizunocraft.ModelShapeBlock;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

/** Exact source cuboids for ray tests, independent of compact collision envelopes. */
record FurnitureLayout(Part[] solids, Board[] boards, Vec3[] seats) {
    static FurnitureLayout of(BlockState state) {
        var id = BuiltInRegistries.BLOCK.getKey(state.getBlock());
        return id.getNamespace().equals(MarcraftAddon.MODID) ? GeneratedFurniture.ALL.get(id.getPath()) : null;
    }
    int capacity() { return boards.length == 0 ? 0 : boards.length * boards[0].columns(); }
    static Part part(double x0,double y0,double z0,double x1,double y1,double z1,
                     double ox,double oy,double oz,double axis,double angle) {
        return new Part(new AABB(x0,y0,z0,x1,y1,z1),new Vec3(ox,oy,oz),(int)axis,angle);
    }
    static Vec3 rotate(Vec3 p, int axis, double angle) {
        double c=Math.cos(Math.toRadians(angle)),s=Math.sin(Math.toRadians(angle));
        return switch(axis) {
            case 0 -> new Vec3(p.x,p.y*c-p.z*s,p.y*s+p.z*c);
            case 1 -> new Vec3(p.x*c+p.z*s,p.y,-p.x*s+p.z*c);
            default -> new Vec3(p.x*c-p.y*s,p.x*s+p.y*c,p.z);
        };
    }
    static Vec3 local(Vec3 world, BlockPos pos, BlockState state) {
        var p=world.subtract(Vec3.atLowerCornerOf(pos)).scale(16).subtract(8,8,8);
        return rotate(p,1,state.getValue(ModelShapeBlock.YAW)*45).add(8,8,8);
    }
    static Vec3 world(Vec3 local, BlockPos pos, BlockState state) {
        return rotate(local.subtract(8,8,8),1,-state.getValue(ModelShapeBlock.YAW)*45)
            .add(8,8,8).scale(1.0/16).add(Vec3.atLowerCornerOf(pos));
    }
    Vec3 hit(Vec3 start, Vec3 end) {
        Vec3 best=null;
        for (Part part:solids) {
            var candidate=part.hit(start,end);
            if(candidate!=null && (best==null || candidate.distanceToSqr(start)<best.distanceToSqr(start))) best=candidate;
        }
        // Aim at displayed items as well as their supporting boards.
        for(int slot=0;slot<capacity();slot++) {
            var point=point(slot).add(0,1.5,0);
            var candidate=new AABB(point,point).inflate(2.5).clip(start,end).orElse(null);
            if(candidate!=null && (best==null || candidate.distanceToSqr(start)<best.distanceToSqr(start))) best=candidate;
        }
        return best;
    }
    Vec3 point(int slot) {
        var board=boards[slot/boards[0].columns()];return board.point(slot%board.columns());
    }
    int slot(Vec3 hit) {
        int result=-1; double closest=Double.POSITIVE_INFINITY;
        for(int i=0;i<capacity();i++) {
            double distance=point(i).distanceToSqr(hit);
            if(distance<closest){closest=distance;result=i;}
        }
        return result;
    }
    record Part(AABB box,Vec3 origin,int axis,double angle) {
        Vec3 forward(Vec3 p){return rotate(p.subtract(origin),axis,angle).add(origin);}
        Vec3 inverse(Vec3 p){return rotate(p.subtract(origin),axis,-angle).add(origin);}
        Vec3 hit(Vec3 start,Vec3 end){return box.inflate(.001).clip(inverse(start),inverse(end)).map(this::forward).orElse(null);}
    }
    record Board(Part part,int columns) {
        Vec3 point(int column) {
            var b=part.box();
            return part.forward(new Vec3(b.minX+(b.getXsize()*(column+.5)/columns),b.maxY,(b.minZ+b.maxZ)/2));
        }
    }
}
