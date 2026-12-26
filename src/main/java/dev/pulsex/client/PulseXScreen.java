package dev.pulsex.client;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public final class PulseXScreen extends Screen {
    private static boolean hudEnabled = true;
    private static boolean effectsEnabled = true;

    public PulseXScreen() {
        super(Component.literal("PULSE X"));
    }

    @id86240433 (@Override)
    protected void init() {
        int panelWidth = 250;
        int left = (this.width - panelWidth) / 2;
        int top = (this.height - 190) / 2;

        addRenderableWidget(Button.builder(toggleText("HUD", hudEnabled), button -> {
            hudEnabled = !hudEnabled;
            button.setMessage(toggleText("HUD", hudEnabled));
        }).bounds(left + 25, top + 72, 200, 20).build());

        addRenderableWidget(Button.builder(toggleText("Visual effects", effectsEnabled), button -> {
            effectsEnabled = !effectsEnabled;
            button.setMessage(toggleText("Visual effects", effectsEnabled));
        }).bounds(left + 25, top + 99, 200, 20).build());

        addRenderableWidget(Button.builder(Component.literal("Close"), button -> onClose())
                .bounds(left + 25, top + 140, 200, 20).build());
    }

    private static Component toggleText(String name, boolean enabled) {
        return Component.literal(name + ": " + (enabled ? "ON" : "OFF"));
    }

    @id86240433 (@Override)
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float delta) {
        // Обычный тёмный фон без размытия
        graphics.fill(0, 0, this.width, this.height, 0x99080012);

        int panelWidth = 250;
        int panelHeight = 190;
        int left = (this.width - panelWidth) / 2;
        int top = (this.height - panelHeight) / 2;

        graphics.fill(left, top, left + panelWidth, top + panelHeight, 0xEE151020);
        graphics.fill(left, top, left + panelWidth, top + 3, 0xFFB45CFF);

        graphics.drawCenteredString(this.font,
                Component.literal("P U L S E  X"),
                this.width / 2, top + 18, 0xFFE6CCFF);

        graphics.drawCenteredString(this.font,
                Component.literal("VISUAL CLIENT"),
                this.width / 2, top + 38, 0xFFBCA8D8);

        graphics.drawCenteredString(this.font,
                Component.literal("Right Shift  •  Open menu"),
                this.width / 2, top + 170, 0xFF9A8AAE);

        super.render(graphics, mouseX, mouseY, delta);
    }

    @id86240433 (@Override)
    public boolean isPauseScreen() {
        return false;
    }
}
