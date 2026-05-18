package ps.disergent.client.interfaces;

import ps.disergent.client.Client;
import ps.disergent.client.Sprite;
import ps.disergent.client.TextDrawingArea;

/**
 * Created by Jason MacKeigan on 2017-05-02 at 8:39 AM
 */
public class InterfacePresetEquipment extends Interface {

    @Override
    public void load(TextDrawingArea[] fonts) {
        Widget parent = Widget.addInterface(42001);

        addSprite(42002, 1083);
        Widget.addCloseButton(42003, 42004, 42005);
        addText(42006, "", 0xFD851A, true, true, 0, fonts, 2, 0, fonts[2].getTextWidth("Presets"), 14);
        Widget.addDropMenu(42007, fonts[1].getTextWidth("Empty Preset") + 10, 20,0xFD851A, fonts[1],
                new InterfaceMenuItem("Empty Preset"),
                new InterfaceMenuItem("Empty Preset"),
                new InterfaceMenuItem("Empty Preset"),
                new InterfaceMenuItem("Empty Preset"),
                new InterfaceMenuItem("Empty Preset"),
                new InterfaceMenuItem("Empty Preset")
        );
        for (int dropdown = 42007; dropdown <= 42014; dropdown++) {
            Widget.setHideActionsWhenHidden(dropdown, true);
        }
        addText(42017, "Name:", 0xFD851A, false, true, 0, fonts, 2, 0, fonts[2].getTextWidth("Name:"), 14);
        addText(42018, "Preset:", 0xFD851A, false, true, 0, fonts, 2, 0, fonts[2].getTextWidth("Preset:"), 14);
        Widget.addSprite(42019, Client.getSprite(372).scale(190, 240));
        Widget.addSprite(42020, Client.getSprite(371).scale(190, 240));
        Widget.addSprite(42021, Client.getSprite(372).scale(190, 240));
        Widget.addSprite(42022, Client.getSprite(371).scale(190, 240));

        //inventory buttons
        addButton(42023, Client.getSprite(1071).scale(60, 25), "Load");
        addButton(42024, Client.getSprite(1072).scale(60, 25), "Clear");
        //addText(42025, "Load", 0xFD851A, false, true, 0, fonts, 1, 0, fonts[2].getTextWidth("Load"), 14);
       // addText(42026, "Clear", 0xFD851A, false, true, 0, fonts, 1, 0, fonts[2].getTextWidth("Clear"), 14);
        addButton(42028, 1014, "Information");
        addButton(42029, Client.getSprite(1071).scale(60, 25), "Save");
        //addText(42030, "Save", 0xFD851A, false, true, 0, fonts, 1, 0, fonts[2].getTextWidth("Save"), 14);
        addButton(42031, 944, "Back to Bank");

        Sprite loadInventory = Client.getSprite(1086).copy();
        loadInventory.flipHorizontally();

        Widget.addSprite(42025, loadInventory);
        addSprite(42026, 1084);
        addSprite(42030, 1086);
        addSprite(42032, 946);

        //equipment buttons
        addButton(42033, Client.getSprite(1071).scale(60, 25), "Save");
        addButton(42034, Client.getSprite(1072).scale(60, 25), "Clear");
        addButton(42035, Client.getSprite(1071).scale(60, 25), "Load");

        Widget.addSprite(42036, Client.getSprite(1085));
        Widget.addSprite(42037, Client.getSprite(1084));

        Sprite load = Client.getSprite(1085).copy();
        load.flipHorizontally();

        Widget.addSprite(42038, load);

        addText(42039, "Equipment", 0xFD851A, false, true, 0, fonts, 1, 0, fonts[2].getTextWidth("Equipment"), 14);
        addText(42040, "Inventory", 0xFD851A, false, true, 0, fonts, 1, 0, fonts[2].getTextWidth("Inventory"), 14);

        Widget input = Widget.addSprite(42027, Client.getSprite(441).scale(85, 20));
        input.width = 85;
        input.height = 20;
        input.inputField = true;
        input.inputFieldInteractsWithServer = true;
        input.message = "Empty Preset";
        input.defaultInputFieldString = input.message;
        input.inputFieldStringX = input.enabledSprite.myWidth / 2;
        input.inputFieldStringY = input.enabledSprite.myHeight - 4;

        loadInventoryPreset(fonts);
        loadEquipmentPreset(fonts);
        loadDescription(fonts);


        Widget.setHideActionsWhenHidden(42100, true);
        Widget.setHideActionsWhenHidden(42200, true);
        Widget.setHideActionsWhenHidden(42300, true);
        Widget.widgets[42100].hidden = false;
        Widget.widgets[42200].hidden = false;
        Widget.widgets[42300].hidden = true;

        Widget.setChildren(32, parent);
        Widget.setBounds(42002, 12, 12, 0, parent);
        Widget.setBounds(42003, 470, 18, 1, parent);
        Widget.setBounds(42004, 470, 18, 2, parent);
        Widget.setBounds(42006, 231, 21, 3, parent);
        Widget.setBounds(42007, 212, 95, 4, parent);
        Widget.setBounds(42019, 20, 40, 5, parent);
        Widget.setBounds(42020, 20, 40, 6, parent);
        Widget.setBounds(42021, 300, 40, 7, parent);
        Widget.setBounds(42022, 300, 40, 8, parent);
        Widget.setBounds(42023, 430, 281, 9, parent);
        Widget.setBounds(42025, 445, 282, 10, parent);
        Widget.setBounds(42024, 365, 281, 11, parent);
        Widget.setBounds(42026, 380, 282, 12, parent);
        Widget.setBounds(42027, 212, 55, 13, parent);
        Widget.setBounds(42028, 20, 20, 14, parent);
        Widget.setBounds(42029, 300, 281, 15, parent);
        Widget.setBounds(42030, 315, 282, 16, parent);
        Widget.setBounds(42031, 235, 264, 17, parent);
        Widget.setBounds(42032, 235, 264, 18, parent);
        Widget.setBounds(42017, 212, 40, 19, parent);
        Widget.setBounds(42018, 212, 80, 20, parent);

        Widget.setBounds(42033, 20, 281, 21, parent);
        Widget.setBounds(42034, 85, 281, 22, parent);
        Widget.setBounds(42035, 150, 281, 23, parent);
        Widget.setBounds(42036, 35, 282, 24, parent);
        Widget.setBounds(42037, 100, 282, 25, parent);
        Widget.setBounds(42038, 165, 282, 26, parent);

        Widget.setBounds(42039, 90, 25, 27, parent);
        Widget.setBounds(42040, 375, 25, 28, parent);


        Widget.setBounds(42100, 320, 45, 29, parent);
        Widget.setBounds(42200, -140, -25, 30, parent);
        Widget.setBounds(42300, 0, 0, 31, parent);
    }

    private void loadDescription(TextDrawingArea[] fonts) {
        Widget parent = Widget.addInterface(42300);

        Widget.darken(42301, 488, 300, 0x000000, (byte) (Byte.MAX_VALUE * .98));
        Widget.addSprite(42302, Client.getSprite(1077).scale(300, 210));
        addButton(42303, 1068, "Close");
        addText(42304, "A preset contains an inventory and", 0xFD851A, true, true, 0, fonts, 1, 0, 120, 14);
        addText(42305, "equipment container. These containers", 0xFD851A, true, true, 0, fonts, 1, 0, 120, 14);
        addText(42306, "hold items that you can import and export.", 0xFD851A, true, true, 0, fonts, 1, 0, 120, 14);
        addText(42307, "To import items to the inventory container,", 0xFD851A, true, true, 0, fonts, 1, 0, 120, 14);
        addText(42308, "simply fill your inventory with items that", 0xFD851A, true, true, 0, fonts, 1, 0, 120, 14);
        addText(42309, "you would like to use later, and click save.", 0xFD851A, true, true, 0, fonts, 1, 0, 120, 14);
        addText(42310, "This can also be applied to equipment. If", 0xFD851A, true, true, 0, fonts, 1, 0, 120, 14);
        addText(42311, "at anytime you want to start over, click clear.", 0xFD851A, true, true, 0, fonts, 1, 0, 120, 14);
        addText(42312, "You can go back to the bank at anytime by", 0xFD851A, true, true, 0, fonts, 1, 0, 120, 14);
        addText(42313, "clicking the bank button in the middle.", 0xFD851A, true, true, 0, fonts, 1, 0, 120, 14);

        Widget.setChildren(13, parent);

        Widget.setBounds(42301, 12, 12, 0, parent);
        Widget.setBounds(42302, 110, 55, 1, parent);
        Widget.setBounds(42303, 382, 60, 2, parent);

        Widget.setBounds(42304, 200, 60, 3, parent);
        Widget.setBounds(42305, 200, 80, 4, parent);
        Widget.setBounds(42306, 200, 100, 5, parent);
        Widget.setBounds(42307, 200, 120, 6, parent);
        Widget.setBounds(42308, 200, 140, 7, parent);
        Widget.setBounds(42309, 200, 160, 8, parent);
        Widget.setBounds(42310, 200, 180, 9, parent);
        Widget.setBounds(42311, 200, 200, 10, parent);
        Widget.setBounds(42312, 200, 220, 11, parent);
        Widget.setBounds(42313, 200, 240, 12, parent);
    }

    private void loadInventoryPreset(TextDrawingArea[] fonts) {
        Widget parent = Widget.addInterface(42100);

        addItemContainer(42101, 4, 7, new String[] {}, 8, 0);
        Widget.populateItemContainer(42101, 4152, 1);

        Widget.setChildren(1, parent);
        Widget.setBounds(42101, 0, 0, 0, parent);
    }

    private void loadEquipmentPreset(TextDrawingArea[] fonts) {
        Widget equipment = Widget.addInterface(42200);

        int xLocation[] = { 389, 348, 389, 333, 389, 445, 389, 333, 389, 445, 430 };

        int yLocation[] = { 78, 117, 117, 156, 156, 156, 196, 236, 236, 236, 117 };

        if (xLocation.length != yLocation.length) {
            throw new IllegalStateException("xLocation and yLocation lengths must be the same.");
        }
        int components = 2;

        Widget.setChildren(xLocation.length * components, equipment);

        for (int i = 0; i < equipment.children.length; i += components) {
            int index = i / components;

            addSprite(42201 + i, 340);

            addSingleItemContainer(42201 + i + 1, new String[] { }, 4152, 1, Byte.MAX_VALUE);

            Widget.widgets[42201 + i + 1].hideActionsWhenHidden = true;

            Widget.setBounds(42201 + i, xLocation[index] - 155, yLocation[index] + 3, i, equipment);

            Widget.setBounds(42201 + i + 1, xLocation[index] - 151, yLocation[index] + 6, i + 1, equipment);
        }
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
