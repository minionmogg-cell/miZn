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
public static final String MODID="kaydicraft"; static final DeferredRegister.Blocks BLOCKS=DeferredRegister.createBlocks(MODID); static final DeferredRegister.Items ITEMS=DeferredRegister.createItems(MODID); static final DeferredRegister<CreativeModeTab> TABS=DeferredRegister.create(Registries.CREATIVE_MODE_TAB,MODID); static final List<DeferredHolder<Item,BlockItem>> DISPLAY=new ArrayList<>(); static final Map<String,double[][]> SHAPES=new LinkedHashMap<>(); static final Map<String,String> CATS=new LinkedHashMap<>();
public KaydicraftAddon(IEventBus bus){register();TABS.register("kaydicraft",()->CreativeModeTab.builder().title(Component.translatable("itemGroup.kaydicraft")).icon(()->DISPLAY.get(0).get().getDefaultInstance()).displayItems((p,o)->DISPLAY.forEach(x->o.accept(x.get()))).build());BLOCKS.register(bus);ITEMS.register(bus);TABS.register(bus);bus.addListener(this::setup);}
static void register(){
KaydiPart0.register(); KaydiPart1.register(); KaydiPart2.register(); KaydiPart3.register(); KaydiPart4.register(); KaydiPart5.register(); KaydiPart6.register(); KaydiPart7.register();
}
static BlockBehaviour.Properties props(){return BlockBehaviour.Properties.of().strength(0.5f);}
static void add(String id,String cat,double[][] boxes,java.util.function.Supplier<Block> s){var h=BLOCKS.register(id,s);var i=ITEMS.register(id,()->new BlockItem(h.get(),new Item.Properties()));DISPLAY.add(i);SHAPES.put(id,boxes);CATS.put(id,cat);}
private void setup(FMLCommonSetupEvent e){e.enqueueWork(()->{SHAPES.forEach((id,b)->{ModelShapeBlock.registerExternalShape(MODID+":"+id,b,0,0,false);DecorWorkbenchCatalog.registerExternal(ResourceLocation.fromNamespaceAndPath(MODID,id),CATS.get(id),16);});int states=0; for(var h:BLOCKS.getEntries()) states+=h.get().getStateDefinition().getPossibleStates().size(); System.out.println("KAYDICRAFT_VERIFIED: blocks="+SHAPES.size()+" states="+states);});}
}
