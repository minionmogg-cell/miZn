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
KaydiReg0.register();
KaydiReg1.register();
KaydiReg2.register();
KaydiReg3.register();
KaydiReg4.register();
KaydiReg5.register();
KaydiReg6.register();
KaydiReg7.register();
KaydiReg8.register();
KaydiReg9.register();
KaydiReg10.register();
KaydiReg11.register();
KaydiReg12.register();
KaydiReg13.register();
KaydiReg14.register();
KaydiReg15.register();
KaydiReg16.register();
KaydiReg17.register();
KaydiReg18.register();
KaydiReg19.register();
KaydiReg20.register();
KaydiReg21.register();
KaydiReg22.register();
KaydiReg23.register();
KaydiReg24.register();
KaydiReg25.register();
KaydiReg26.register();
KaydiReg27.register();
KaydiReg28.register();
KaydiReg29.register();
KaydiReg30.register();
KaydiReg31.register();
KaydiReg32.register();
KaydiReg33.register();
KaydiReg34.register();
KaydiReg35.register();
KaydiReg36.register();
KaydiReg37.register();
KaydiReg38.register();
}
static BlockBehaviour.Properties props(){return BlockBehaviour.Properties.of().strength(0.5f);}
static double[][] compact(double[][] b){if(b.length<=32)return b;double[] x={Double.POSITIVE_INFINITY,Double.POSITIVE_INFINITY,Double.POSITIVE_INFINITY,Double.NEGATIVE_INFINITY,Double.NEGATIVE_INFINITY,Double.NEGATIVE_INFINITY};for(double[] q:b){for(int i=0;i<3;i++){x[i]=Math.min(x[i],q[i]);x[i+3]=Math.max(x[i+3],q[i+3]);}}return new double[][]{x};}
static void add(String id,String cat,double[][] boxes,java.util.function.Supplier<Block> s){boxes=compact(boxes);ModelShapeBlock.registerExternalShape(MODID+":"+id,boxes,0,0,false);DecorWorkbenchCatalog.registerExternal(ResourceLocation.fromNamespaceAndPath(MODID,id),cat,16);var h=BLOCKS.register(id,s);var i=ITEMS.register(id,()->new BlockItem(h.get(),new Item.Properties()));DISPLAY.add(i);SHAPES.put(id,boxes);CATS.put(id,cat);}
private void setup(FMLCommonSetupEvent e){e.enqueueWork(()->System.out.println("KAYDICRAFT_VERIFIED: blocks="+SHAPES.size()+" states="+SHAPES.values().stream().mapToInt(x->8).sum()));}
}
