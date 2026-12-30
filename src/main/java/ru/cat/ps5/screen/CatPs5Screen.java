package ru.cat.ps5.screen;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.options.OptionsScreen;
import net.minecraft.client.gui.screens.worldselection.SelectWorldScreen;
import net.minecraft.client.gui.screens.multiplayer.JoinMultiplayerScreen;
import net.minecraft.network.chat.Component;

import java.util.Random;

public final class CatPs5Screen extends Screen {
    private final Random stars = new Random(17);

    public CatPs5Screen() {
        super(Component.literal("CAT PS5"));
    }

    @Override
    protected void init() {
        int cx = this.width / 2;
        int y = this.height - 66;
        int gap = 12;
        int bw = Math.min(150, (this.width - 80) / 4);
        int start = cx - (bw * 2 + gap * 1.5f > Integer.MAX_VALUE ? bw * 2 : (bw * 2 + gap * 1) );

        this.addRenderableWidget(Button.builder(Component.literal("Одиночная игра"), b ->
                this.minecraft.setScreen(new SelectWorldScreen(this)))
                .bounds(cx - 230, 28, 180, 30).build());
        this.addRenderableWidget(Button.builder(Component.literal("Сетевая игра"), b ->
                this.minecraft.setScreen(new JoinMultiplayerScreen(this)))
                .bounds(cx - 40, 28, 180, 30).build());

        this.addRenderableWidget(Button.builder(Component.literal("МИРЫ"), b ->
                this.minecraft.setScreen(new SelectWorldScreen(this)))
                .bounds(cx - 310, y, bw, 32).build());
        this.addRenderableWidget(Button.builder(Component.literal("СЕРВЕРЫ"), b ->
                this.minecraft.setScreen(new JoinMultiplayerScreen(this)))
                .bounds(cx - 155, y, bw, 32).build());
        this.addRenderableWidget(Button.builder(Component.literal("БИБЛИОТЕКА"), b ->
                this.minecraft.setScreen(new SelectWorldScreen(this)))
                .bounds(cx, y, bw, 32).build());
        this.addRenderableWidget(Button.builder(Component.literal("НАСТРОЙКИ"), b ->
                this.minecraft.setScreen(new OptionsScreen(this, this.minecraft.options)))
                .bounds(cx + 155, y, bw, 32).build());
        this.addRenderableWidget(Button.builder(Component.literal("ВЫХОД"), b -> this.minecraft.stop())
                .bounds(this.width - 105, this.height - 42, 90, 28).build());
    }

    @Override
    public void render(GuiGraphics g, int mouseX, int mouseY, float delta) {
        int w = this.width, h = this.height;
        g.fillGradient(0, 0, w, h, 0xff080817, 0xff160b2c);
        // subtle star field
        for (int i = 0; i < 95; i++) {
            int x = Math.floorMod(i * 97 + 31, Math.max(1, w));
            int y = Math.floorMod(i * 53 + 19, Math.max(1, h));
            g.fill(x, y, x + 2, y + 2, 0xffa99bd0);
        }
        // purple atmospheric glow
        g.fillGradient(0, h / 3, w / 2, h, 0x443f18a5, 0x00100820);
        g.drawString(this.font, "CAT  /  PLAYSTATION STYLE", 28, 22, 0xffe7dcff, false);
        g.drawString(this.font, "Профиль     ⚙", w - 155, 22, 0xffd8caff, false);

        g.drawString(this.font, "Игры", 42, 86, 0xffffffff, false);
        String[] names = {"meadow", "ASTRO", "Гонки", "Приключения", "Minecraft"};
        int tile = Math.min(116, Math.max(76, (w - 100) / 7));
        int gap = 16;
        int x0 = 42;
        int top = Math.max(116, h / 2 - 88);
        for (int i = 0; i < names.length; i++) {
            int x = x0 + i * (tile + gap);
            int color = i == 0 ? 0xff6335b7 : 0xff29243d;
            g.fill(x - 4, top - 4, x + tile + 4, top + tile + 4, i == 0 ? 0xffa66aff : 0xff504765);
            g.fill(x, top, x + tile, top + tile, color);
            g.drawCenteredString(this.font, names[i], x + tile / 2, top + tile / 2 - 4, 0xffffffff);
            if (i == 0) g.drawString(this.font, "Домашняя", x, top + tile + 12, 0xffc7a8ff, false);
        }

        int panelY = h - 118;
        int panelW = Math.max(120, (w - 100) / 3);
        String[] panels = {"Активность друзей", "Сообщения", "Друзья онлайн"};
        for (int i = 0; i < 3; i++) {
            int x = 30 + i * (panelW + 20);
            g.fill(x, panelY, x + panelW, panelY + 40, 0x99302a48);
            g.drawString(this.font, panels[i], x + 12, panelY + 14, 0xffe8ddff, false);
        }
        super.render(g, mouseX, mouseY, delta);
    }

    @Override
    public boolean shouldCloseOnEsc() {
        return false;
    }
}
