package com.personal.mizunocraft;

import java.util.*;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;
import net.neoforged.neoforge.network.PacketDistributor;
import net.minecraft.resources.ResourceLocation;

/** 24px recipe targets, category tabs, text search and explicit touch scroll controls. */
public final class DecorWorkbenchScreen extends AbstractContainerScreen<DecorWorkbenchMenu> {
    private EditBox search;
    private String category = "plants";
    private int row;
    private List<DecorWorkbenchCatalog.Entry> filtered = List.of();
    private ResourceLocation selected;
    private static final ResourceLocation GUI = ResourceLocation.fromNamespaceAndPath(MizunoCraft.MODID, "textures/gui/decor_workbench.png");
    public DecorWorkbenchScreen(DecorWorkbenchMenu menu, Inventory inventory, Component title) {
        super(menu, inventory, title); imageWidth=270; imageHeight=232; inventoryLabelY=138;
    }
    @Override protected void init() {
        super.init();
        search = new EditBox(font, leftPos+96, topPos+5, 162, 18, Component.translatable("gui.mizunocraft.search"));
        search.setHint(Component.translatable("gui.mizunocraft.search"));
        search.setResponder(s -> { row=0; refresh(); }); addRenderableWidget(search);
        String[] cats=DecorWorkbenchConfig.CATEGORIES;
        int tabX = leftPos + 8;
        for (int i=0;i<cats.length;i++) {
            final String cat=cats[i];
            if (i % 5 == 0) tabX = leftPos + 8;
            int start = (i / 5) * 5;
            int preferred = 0;
            for (int j = start; j < Math.min(start + 5, cats.length); j++)
                preferred += font.width(Component.translatable("category.mizunocraft." + cats[j])) + 10;
            int tabWidth = i % 5 == 4 ? leftPos + 262 - tabX
                : Math.round(250f * (font.width(Component.translatable("category.mizunocraft." + cat)) + 10) / preferred);
            addRenderableWidget(new Button(tabX,topPos+27+(i/5)*25,tabWidth,24,
                    Component.translatable("category.mizunocraft."+cat), b -> {category=cat;row=0;refresh();}, supplier -> supplier.get()) {
                @Override protected void renderWidget(GuiGraphics g, int mx, int my, float partial) {
                    boolean active = category.equals(cat);
                    g.fill(getX(),getY(),getX()+width,getY()+height,active?0xff996a3d:0xff65452f);
                    g.renderOutline(getX(),getY(),width,height,active?0xffffd477:0xffb88b5b);
                    g.fill(getX()+2,getY()+2,getX()+width-2,getY()+3,active?0xffd4a45f:0xff89613d);
                    int textWidth = font.width(getMessage());
                    float scale = Math.min(1f, (width - 6f) / Math.max(1, textWidth));
                    g.pose().pushPose();
                    g.pose().translate(getX()+width/2f,getY()+(height-9*scale)/2f,0);
                    g.pose().scale(scale,scale,1);
                    g.drawString(font,getMessage(),-textWidth/2,0,active?0xffffdf95:0xffffebc6,true);
                    g.pose().popPose();
                    if (active) g.fill(getX()+5,getY()+height-4,getX()+width-5,getY()+height-3,0xffffd477);
                }
            });
            tabX += tabWidth + 1;
        }
        addRenderableWidget(Button.builder(Component.literal("▲"), b -> scroll(-1)).bounds(leftPos+238,topPos+80,24,26).build());
        addRenderableWidget(Button.builder(Component.literal("▼"), b -> scroll(1)).bounds(leftPos+238,topPos+111,24,26).build());
        refresh();
    }
    private void refresh() {
        if (minecraft==null || minecraft.level==null || search==null) return;
        String query=search.getValue().toLowerCase(Locale.ROOT);
        filtered=DecorWorkbenchCatalog.entries().stream().filter(e -> e.category().equals(category))
                .filter(e -> e.id().toString().contains(query) || e.stack().getHoverName().getString().toLowerCase(Locale.ROOT).contains(query))
                .filter(e -> DecorWorkbenchCatalog.recipe(minecraft.level,e.id())!=null).toList();
        row=Math.min(row,Math.max(0,(filtered.size()+6)/7-2));
    }
    private void scroll(int change) { row=Math.max(0,Math.min(row+change,Math.max(0,(filtered.size()+6)/7-2))); }
    private int cell(double x,double y) {
        int cx=(int)x-leftPos-66,cy=(int)y-topPos-80;
        if(cx<0 || cy<0 || cx>=168 || cy>=48)return -1;
        int i=row*7+(cy/24)*7+cx/24;
        return i<filtered.size()?i:-1;
    }
    @Override public boolean mouseClicked(double x,double y,int button) {
        int i=cell(x,y);
        if(button==0 && i>=0) {
            selected = filtered.get(i).id();
            PacketDistributor.sendToServer(new DecorWorkbenchNetwork.Select(filtered.get(i).id()));
            return true;
        }
        return super.mouseClicked(x,y,button);
    }
    @Override public boolean mouseScrolled(double x,double y,double horizontal,double vertical) {
        if (x>=leftPos+64 && x<leftPos+264 && y>=topPos+78 && y<topPos+140) { scroll(vertical>0?-1:1);return true; }
        return super.mouseScrolled(x,y,horizontal,vertical);
    }
    @Override public boolean keyPressed(int key,int scan,int modifiers) {
        if (search.isFocused() && key!=256) return search.keyPressed(key,scan,modifiers);
        return super.keyPressed(key,scan,modifiers);
    }
    @Override protected boolean isHovering(int x,int y,int w,int h,double mx,double my) {
        // Input and output slots get 24px hit areas; inventory remains vanilla.
        if(w==16 && h==16 && x==18) return super.isHovering(x-4,y-4,24,24,mx,my);
        return super.isHovering(x,y,w,h,mx,my);
    }
    @Override protected void renderBg(GuiGraphics g,float partial,int mx,int my) {
        g.blit(GUI, leftPos, topPos, 0, 0, imageWidth, imageHeight, imageWidth, imageHeight);
        for(var slot:menu.slots) {
            int x=leftPos+slot.x-1,y=topPos+slot.y-1;
            g.fill(x,y,x+18,y+18,0xffb48c5e);
            g.fill(x+1,y+1,x+17,y+17,0xff342a24);
            g.fill(x+1,y+1,x+17,y+2,0xff1c1714);
        }
        for(int i=0;i<14;i++) {
            int index=row*7+i;if(index>=filtered.size())break;
            var e=filtered.get(index);int x=leftPos+66+(i%7)*24,y=topPos+80+(i/7)*24;
            var recipe=DecorWorkbenchCatalog.recipe(minecraft.level,e.id());
            boolean available=recipe!=null && recipe.accepts(menu.input()) && menu.input().getCount()>=recipe.cost();
            boolean chosen=selected!=null && selected.equals(e.id());
            g.fill(x,y,x+23,y+23,chosen?0xffd9a63a:(available?0xffd5c09c:0xff765d4b));
            if(chosen) g.renderOutline(x,y,24,24,0xffffe27a);
            g.renderItem(e.stack(),x+4,y+2);
            g.drawString(font,Integer.toString(recipe==null?0:recipe.cost()),x+16,y+15,available?0xffffffff:0xffffccaa,false);
        }
        g.drawString(font,Component.translatable("gui.mizunocraft.raw"),leftPos+8,topPos+80,0xffffebc6,false);
        g.drawString(font,Component.literal("↓"),leftPos+22,topPos+112,0xffffebc6,false);
        if (selected != null) {
            var chosen = DecorWorkbenchCatalog.recipe(minecraft.level, selected);
            if (chosen != null) g.drawString(font, Component.translatable("gui.mizunocraft.price", chosen.cost()), leftPos+180, topPos+139, 0xffffe0a0, false);
        }
    }
    @Override protected void renderLabels(GuiGraphics g,int mx,int my) {
        g.drawString(font,Component.translatable("gui.mizunocraft.decor"),8,10,0xffffebc6,false);
    }
    @Override public void render(GuiGraphics g,int mx,int my,float partial) {
        super.render(g,mx,my,partial);renderTooltip(g,mx,my);
        int i=cell(mx,my); if(i>=0)g.renderTooltip(font,filtered.get(i).stack(),mx,my);
    }
}
