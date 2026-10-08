package com.personal.kaydicraft;
import com.personal.mizunocraft.*;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.*;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.neoforge.registries.*;
import java.util.*;
@Mod(KaydicraftAddon.MODID) public final class KaydicraftAddon {
public static final String MODID="kaydicraft"; static final DeferredRegister.Blocks BLOCKS=DeferredRegister.createBlocks(MODID); static final DeferredRegister.Items ITEMS=DeferredRegister.createItems(MODID); static final DeferredRegister<CreativeModeTab> TABS=DeferredRegister.create(Registries.CREATIVE_MODE_TAB,MODID); static final List<DeferredHolder<Item,BlockItem>> DISPLAY=new ArrayList<>(); static int wallCount;
public KaydicraftAddon(IEventBus bus){register(); TABS.register("kaydicraft",()->CreativeModeTab.builder().title(Component.translatable("itemGroup.kaydicraft")).icon(()->DISPLAY.get(0).get().getDefaultInstance()).displayItems((p,o)->DISPLAY.forEach(x->o.accept(x.get()))).build()); BLOCKS.register(bus); ITEMS.register(bus); TABS.register(bus); bus.addListener(this::setup);}
static BlockBehaviour.Properties props(){return BlockBehaviour.Properties.of().strength(0.5f);}
static void register(){
KaydiReg0.register();
KaydiReg1.register();
KaydiReg2.register();
KaydiReg3.register();
KaydiReg4.register();
KaydiReg5.register();
KaydiReg6.register();
KaydiReg7.register();
}
static void add(String id,double[][] shape,java.util.function.Supplier<Block> factory,boolean wall){ModelShapeBlock.registerExternalShape(MODID+":"+id,shape,0,0,false); var h=BLOCKS.register(id,factory); var i=ITEMS.register(id,()->new BlockItem(h.get(),new Item.Properties())); DISPLAY.add(i); if(wall) wallCount++; DecorWorkbenchCatalog.registerExternal(ResourceLocation.fromNamespaceAndPath(MODID,id),wall?"frames":"furniture",16);}
private void setup(FMLCommonSetupEvent e){e.enqueueWork(()->System.out.println("KAYDICRAFT_VERIFIED: blocks="+DISPLAY.size()+" wall_blocks="+wallCount+" rail_blocks="+(DISPLAY.size()-wallCount)));}
}
