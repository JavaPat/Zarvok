package ps.disergent.client.interfaces;

import ps.disergent.client.TextDrawingArea;

public final class ItemSpawnAssistant extends Interface {
    @Override
    public void load(TextDrawingArea[] fonts) {
        Widget inter = Widget.addTabInterface(60_000);
        int child1 = 60_001;

        Interface.addSprite(child1++, 357);
        Interface.addText(child1++, "Item Spawn Assistant", 0xFE972F, true, true, 0, fonts, 3, 0, 1, 1);
        Widget.addCloseButton(child1++, child1++, child1++);

        int child2 = 60_001;
        int child3 = 0;
        int x = 71;
        int y = 25;

        inter.children(4);

        inter.child(child3++, child2++, x, y);
        inter.child(child3++, child2++, x + 184, y + 6);
        inter.child(child3++, child2++, x + 340, y + 6);
        inter.child(child3++, child2++, x + 340, y + 6);
        child2++;
    }

    @Override
    public boolean button(int button) {
        return false;
    }

    @Override
    public boolean configPacketReceived(int config, int value) {
        return false;
    }

    @Override
    public boolean configButtonClicked(int config, int value) {
        return false;
    }
}
