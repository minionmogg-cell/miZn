package com.personal.mizunocraft;

import io.netty.buffer.Unpooled;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.SingleRecipeInput;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.server.ServerStartedEvent;
import org.slf4j.LoggerFactory;

/** Opt-in CI validation against the running server's real datapack/registry state. */
@EventBusSubscriber(modid=MizunoCraft.MODID)
public final class DecorWorkbenchVerification {
    @SubscribeEvent public static void verify(ServerStartedEvent event) {
        if (!Boolean.getBoolean("mizunocraft.verifyWorkbench")) return;
        var server=event.getServer();var level=server.overworld();
        var recipes=level.getRecipeManager().getAllRecipesFor(DecorWorkbenchRegistration.RECIPE_TYPE.get());
        require(recipes.size()==30,"Expected 30 grouped recipes");
        for(var holder:recipes) {
            var recipe=holder.value();var input=recipe.ingredient().getItems();
            require(input.length>0,"Empty material tag: "+recipe.material());
            var buffer=new RegistryFriendlyByteBuf(Unpooled.buffer(),server.registryAccess());
            try {
                DecorWorkbenchRecipe.STREAM_CODEC.encode(buffer,recipe);
                require(recipe.equals(DecorWorkbenchRecipe.STREAM_CODEC.decode(buffer)),"Recipe sync mismatch");
            } finally { buffer.release(); }
        }
        int count=0;
        for(var entry:DecorWorkbenchCatalog.entries()) {
            var recipe=DecorWorkbenchCatalog.recipe(level,entry.id());
            require(recipe!=null,"Uncraftable entry: "+entry.id());
            for(var material:recipe.ingredient().getItems()) {
                var raw=material.copyWithCount(recipe.cost());
                require(recipe.matches(new SingleRecipeInput(raw),level),"Material mismatch: "+entry.id());
            }
            var in=new SimpleContainer(recipe.ingredient().getItems()[0].copyWithCount(recipe.cost()));
            var out=new SimpleContainer(1);
            require(DecorWorkbenchMenu.transact(in,out,entry.stack(),recipe.cost()),"Craft failed: "+entry.id());
            require(in.isEmpty() && out.getItem(0).getCount()==1,"Incorrect accounting: "+entry.id());
            require(!DecorWorkbenchMenu.transact(in,out,entry.stack(),recipe.cost()),"Unpaid repeat: "+entry.id());
            count++;
        }
        LoggerFactory.getLogger(MizunoCraft.MODID).info("WORKBENCH_VERIFIED: {} outputs, {} recipes; material tags, network codec and repeat-request accounting pass",count,recipes.size());
    }
    private static void require(boolean valid,String message) { if(!valid)throw new IllegalStateException(message); }
}
