package dev.itzshadowice.iceclick;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;

public final class IceClickScreen extends Screen {
    private ButtonWidget breakButton;
    private ButtonWidget placeButton;
    private ButtonWidget bridgeButton;
    private ButtonWidget reloadButton;
    private ButtonWidget intervalButton;
    private ButtonWidget distanceButton;

    public IceClickScreen() {
        super(Text.literal("IceClick"));
    }

    @Override
    protected void init() {
        int left = width / 2 - 105;
        int top = height / 2 - 78;
        breakButton = addDrawableChild(button(left, top, "Ice Break", () -> {
            IceClickClient.CONFIG.fastBreak = !IceClickClient.CONFIG.fastBreak;
            saveAndRefresh();
        }));
        placeButton = addDrawableChild(button(left, top + 27, "Ice Place", () -> {
            IceClickClient.CONFIG.fastPlace = !IceClickClient.CONFIG.fastPlace;
            saveAndRefresh();
        }));
        bridgeButton = addDrawableChild(button(left, top + 54, "Quick Bridge", () -> {
            IceClickClient.CONFIG.quickBridge = !IceClickClient.CONFIG.quickBridge;
            saveAndRefresh();
        }));
        reloadButton = addDrawableChild(button(left, top + 81, "Ice Reload Monitor", () -> {
            IceClickClient.CONFIG.reloadMonitor = !IceClickClient.CONFIG.reloadMonitor;
            saveAndRefresh();
        }));
        intervalButton = addDrawableChild(button(left, top + 108, "Repeat interval", () -> {
            int[] values = {1, 2, 3, 4, 8};
            int current = IceClickClient.CONFIG.intervalTicks;
            int next = 1;
            for (int i = 0; i < values.length; i++) {
                if (values[i] == current) next = values[(i + 1) % values.length];
            }
            IceClickClient.CONFIG.intervalTicks = next;
            saveAndRefresh();
        }));
        distanceButton = addDrawableChild(button(left, top + 135, "Assist distance", () -> {
            IceClickClient.CONFIG.assistDistance = IceClickClient.CONFIG.assistDistance % 4 + 1;
            saveAndRefresh();
        }));
        updateLabels();
    }

    private ButtonWidget button(int x, int y, String label, Runnable action) {
        return ButtonWidget.builder(Text.literal(label), b -> action.run())
                .dimensions(x, y, 210, 20)
                .build();
    }

    private void saveAndRefresh() {
        IceClickClient.CONFIG.save();
        updateLabels();
    }

    private void updateLabels() {
        if (breakButton == null) return;
        breakButton.setMessage(toggle("Ice Break", IceClickClient.CONFIG.fastBreak));
        placeButton.setMessage(toggle("Ice Place", IceClickClient.CONFIG.fastPlace));
        bridgeButton.setMessage(toggle("Quick Bridge", IceClickClient.CONFIG.quickBridge));
        reloadButton.setMessage(toggle("Ice Reload Monitor", IceClickClient.CONFIG.reloadMonitor));
        intervalButton.setMessage(Text.literal("Repeat interval: " + IceClickClient.CONFIG.intervalTicks + " tick(s)"));
        distanceButton.setMessage(Text.literal("Assist distance: " + IceClickClient.CONFIG.assistDistance + " (display only)"));
    }

    private Text toggle(String name, boolean enabled) {
        return Text.literal(name + ": " + (enabled ? "ON" : "OFF"));
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        renderBackground(context, mouseX, mouseY, delta);
        int panelLeft = width / 2 - 118;
        int panelTop = height / 2 - 105;
        context.fill(panelLeft, panelTop, panelLeft + 236, panelTop + 225, 0xEE101B2A);
        context.fill(panelLeft, panelTop, panelLeft + 236, panelTop + 3, 0xFF63D8FF);
        context.drawCenteredTextWithShadow(textRenderer, "ICECLICK", width / 2, panelTop + 12, 0xFFBDEEFF);
        context.drawCenteredTextWithShadow(textRenderer, "Client utilities • 1.21.11", width / 2, panelTop + 25, 0xFF9BB5C8);
        super.render(context, mouseX, mouseY, delta);
        context.drawCenteredTextWithShadow(textRenderer, "Right Shift • close with Esc", width / 2, panelTop + 205, 0xFF9BB5C8);
    }

    @Override
    public boolean shouldPause() {
        return false;
    }
}
