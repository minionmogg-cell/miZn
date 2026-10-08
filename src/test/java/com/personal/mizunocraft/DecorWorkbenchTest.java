package com.personal.mizunocraft;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.resources.ResourceLocation;

class DecorWorkbenchTest {
    @BeforeAll static void bootstrap() { net.minecraft.SharedConstants.tryDetectVersion();net.minecraft.server.Bootstrap.bootStrap(); }
    @Test void fullOrDifferentOutputCannotConsumeOrPartiallyInsert() {
        var in=new SimpleContainer(new ItemStack(Items.OAK_PLANKS,12));
        var out=new SimpleContainer(new ItemStack(Items.STICK,64));
        assertFalse(DecorWorkbenchMenu.transact(in,out,new ItemStack(Items.STICK),2));
        assertEquals(12,in.getItem(0).getCount()); assertEquals(64,out.getItem(0).getCount());
        out.setItem(0,new ItemStack(Items.APPLE));
        assertFalse(DecorWorkbenchMenu.transact(in,out,new ItemStack(Items.STICK),2));
        assertEquals(12,in.getItem(0).getCount());assertTrue(out.getItem(0).is(Items.APPLE));
    }
    @Test void repeatedRequestsNeverExceedPaidOutputAndLeftoversStayInInput() {
        var in=new SimpleContainer(new ItemStack(Items.OAK_LEAVES,32));var out=new SimpleContainer(1);
        int crafted=0;
        for(int i=0;i<10000;i++) if(DecorWorkbenchMenu.transact(in,out,new ItemStack(Items.STICK),3))crafted++;
        assertEquals(10,crafted);assertEquals(10,out.getItem(0).getCount());assertEquals(2,in.getItem(0).getCount());
    }
    @Test void invalidCostsAndEmptyResultsAreRejected() {
        var in=new SimpleContainer(new ItemStack(Items.OAK_PLANKS,2));var out=new SimpleContainer(1);
        for(int cost:new int[]{-3,0,3})assertFalse(DecorWorkbenchMenu.transact(in,out,new ItemStack(Items.STICK),cost));
        assertFalse(DecorWorkbenchMenu.transact(in,out,ItemStack.EMPTY,1));
        assertFalse(DecorWorkbenchMenu.transact(in,out,new ItemStack(Items.STICK,64),1));
        assertEquals(2,in.getItem(0).getCount());assertTrue(out.isEmpty());
    }
    @Test void catalogRejectsVanillaAndUnknownIdsAndIncludesAllPlants() {
        assertNull(DecorWorkbenchCatalog.get(ResourceLocation.withDefaultNamespace("diamond_block")));
        assertNull(DecorWorkbenchCatalog.get(ResourceLocation.fromNamespaceAndPath(MizunoCraft.MODID,"no_such_block")));
        assertEquals("plants",DecorWorkbenchCatalog.get(ResourceLocation.fromNamespaceAndPath(MizunoCraft.MODID,"vine_0")).category());
        for(var e:DecorWorkbenchCatalog.entries())assertFalse(e.stack().isEmpty(),e.id().toString());
    }
    @Test void generatedVariantPropertiesExistOnEveryRegisteredBlock() throws Exception {
        for(var holder:MizunoCraft.BLOCKS.getEntries()) {
            String path="/assets/mizunocraft/blockstates/"+holder.getId().getPath()+".json";
            try(var stream=getClass().getResourceAsStream(path)) {
                assertNotNull(stream,path);
                var json=com.google.gson.JsonParser.parseReader(new java.io.InputStreamReader(stream,java.nio.charset.StandardCharsets.UTF_8)).getAsJsonObject();
                if(!json.has("variants"))continue;
                var variants=json.getAsJsonObject("variants");
                if(!variants.has("")) assertEquals(holder.get().getStateDefinition().getPossibleStates().size(),variants.size(),path);
                for(var variant:variants.keySet()) {
                    if(variant.isEmpty())continue;
                    for(var field:variant.split(",")) {
                        var parts=field.split("=",2);
                        var property=holder.get().getStateDefinition().getProperty(parts[0]);
                        assertNotNull(property,path+": unsupported "+parts[0]);
                        assertTrue(property.getValue(parts[1]).isPresent(),path+": invalid "+field);
                    }
                }
            }
        }
    }
    @Test void configThresholdEdgesAndReversedThresholdsAreDefined() {
        assertEquals(1,DecorWorkbenchConfig.tier(16,16,21));assertEquals(2,DecorWorkbenchConfig.tier(16.1,16,21));
        assertEquals(2,DecorWorkbenchConfig.tier(21,16,21));assertEquals(3,DecorWorkbenchConfig.tier(22,16,21));
        assertEquals(3,DecorWorkbenchConfig.tier(22,21,16));
        assertThrows(IllegalArgumentException.class,()->DecorWorkbenchConfig.tier(Double.NaN,16,21));
    }
    @Test void allTorchStatesEmitVanillaTorchLight() {
        int count = 0;
        for (var holder : MizunoCraft.BLOCKS.getEntries()) {
            if (!holder.getId().getPath().contains("torch")) continue;
            for (var state : holder.get().getStateDefinition().getPossibleStates()) {
                assertEquals(14, state.getLightEmission(), holder.getId().toString());
            }
            count++;
        }
        assertTrue(count > 0);
    }
}
