package ps.disergent.client.interfaces;

import ps.disergent.client.Client;
import ps.disergent.client.Sprite;
import ps.disergent.client.TextDrawingArea;

/**
 * Created by Jason MacKeigan on 2017-06-12 at 10:59 AM
 */
public class InterfacePlayerOwendShop extends Interface {

    @Override
    public void load(TextDrawingArea[] fonts) {
        Widget parent = Widget.addInterface(56000);
        Widget.setChildren(17, parent);

        addSprite(56001, 1061);
        Widget.addCloseButton(56002, 56003, 56004);
        addButton(56005, Client.getSprite(1071).scale(104, 24), "Search by Player");
        addButton(56006, Client.getSprite(1071).scale(104, 24), "Search by Item");
        Widget.addText(56007, "Search by Player", fonts, 1, 0xFD851A, false, true);
        Widget.addText(56008, "Search by Item", fonts, 1, 0xFD851A, false, true);
        Widget.addText(56009, "Sponsored Stores", fonts, 2, 0xFD851A, true, true);
        Widget.addText(56010, "Player owned Shops", fonts, 2, 0xFD851A, true, true);
        addButton(56011, 43, "Edit Store");
        addButton(56012, 411, "Create advertisement");
        Widget.addText(56013, "Player Result", fonts, 2, 0xFD851A, true, true);
        Widget.addText(56014, "Item Results (20)", fonts, 2, 0xFD851A, true, true);

        createShopInterface(fonts);
        createViewingShopInterface(fonts);
        createAdvertisementInterface(fonts);
        Widget.widgets[56050].hidden = true;

        Widget.setBounds(56001, 12, 12, 0, parent);
        Widget.setBounds(56002, 470, 18, 1, parent);
        Widget.setBounds(56003, 470, 18, 2, parent);
        Widget.setBounds(56100, 0, 0, 3, parent);
        Widget.setBounds(56005, 90, 276, 4, parent);
        Widget.setBounds(56006, 295, 276, 5, parent);
        Widget.setBounds(56007, 95, 279, 6, parent);
        Widget.setBounds(56008, 305, 279, 7, parent);
        Widget.setBounds(56009, 256, 55, 8, parent);
        Widget.setBounds(56010, 256, 20, 9, parent);
        Widget.setBounds(56011, 20, 18, 10, parent);
        Widget.setBounds(56012, 50, 18, 11, parent);
        Widget.setBounds(56013, 140, 230, 12, parent);
        Widget.setBounds(56014, 350, 150, 13, parent);
        Widget.setBounds(56200, 45, 250, 14, parent);
        Widget.setBounds(56400, 255, 170, 15, parent);
        Widget.setBounds(56050, 12, 12, 16, parent);

        Widget sponsoredComponent = Widget.addInterface(56100);

        Sprite sponsoredSpriteBackground = Client.getSprite(441).scale(100, 30);

        int x = 45;

        int y = 80;

        int components = 3;

        int subComponents = 8;

        Widget.setChildren(components * subComponents, sponsoredComponent);
        for (int index = 0; index < (components * subComponents); index += components) {
            addButton(56101 + index, sponsoredSpriteBackground, "View Sponsored Shop");
            Widget.addText(56101 + index + 1, "Username1234", fonts, 1, 0xFD851A, true, true);
            Widget.addText(56101 + index + 2, "10h remaining", fonts, 0, 0xFD851A, true, true);

            Widget.setBounds(56101 + index, x, y, index, sponsoredComponent);
            Widget.setBounds(56101 + index + 1, x + 50, y + 1, index + 1, sponsoredComponent);
            Widget.setBounds(56101 + index + 2, x + 50, y + 15, index + 2, sponsoredComponent);

            if (index == (components * 3)) {
                x = 45;
                y += 35;
            } else {
                x += 105;
            }
        }
        Widget searchByPlayer = Widget.addInterface(56200);

        searchByPlayer.height = 120;
        searchByPlayer.width = 190;
        Widget.setChildren(2, searchByPlayer);
        Widget.darken(56201, searchByPlayer.width, 20, 0x000000, Byte.MAX_VALUE);
        addClickableText(56202, "", "Click to view player shop.", fonts, 1, 0xFD851A, false, true, searchByPlayer.width, 20);
        Widget.setBounds(56201, 0, 0, 0, searchByPlayer);
        Widget.setBounds(56202, 2, 3, 1, searchByPlayer);


        Widget searchByItem = Widget.addInterface(56400);
        searchByItem.height = 100;
        searchByItem.width = 190;
        searchByItem.scrollMax = 400;
        components = 2;
        subComponents = 20;
        y = 0;

        Widget.setChildren(components * subComponents, searchByItem);
        for (int index = 0; index < (components * subComponents); index += components) {
            Widget.darken(56401 + index, searchByItem.width, 20, 0x000000, index % 4 == 0 ? Byte.MAX_VALUE : Byte.MAX_VALUE / 2);
            addClickableText(56401 + index + 1, "", "Click to view player shop.", fonts, 1, 0xFD851A, false, true, searchByItem.width, 20);
            Widget.setBounds(56401 + index, 0, y, index, searchByItem);
            Widget.setBounds(56401 + index + 1, 2, y + 3, index + 1, searchByItem);
            y += 20;
        }
    }

    private void createShopInterface(TextDrawingArea[] fonts) {
        Widget parent = Widget.addInterface(56600);

        addSprite(56601, 1061);
        Widget.addCloseButton(56602, 56603, 56604);
        Widget shopInterface = addItemContainer(56605, 6, 5, new String[] { "Price", "Change Price", "Remove 1", "Remove 5", "Remove 10", "Remove X", "Remove All" }, 32, 14);

        shopInterface.hideExamine = true;

        Widget.populateItemContainer(56605, 4152, 1);

        Widget inventoryContainer = Widget.addTabInterface(56606);
        addItemContainer(56607, 4, 7, new String[] { "Add 1", "Add 5", "Add 10", "Add X", "Add All" }, 10, 4);
        Widget.setChildren(1, inventoryContainer);
        Widget.populateItemContainer(56607, 4152, 1);
        Widget.setBounds(56607, 16, 8, 0, inventoryContainer);

        Widget.addText(56608, "Jason's Player owned Shop", fonts, 1, 0xFD851A, true, true);

        addHover(56609, 1, 0, 56610, 327, 17, 13, "Back");
        addHovered(56610, 329, 17, 13, 56611);

        Widget.addText(56612, "1/20", fonts, 1, 0xFD851A, true, true);

        Widget.setChildren(8, parent);
        Widget.setBounds(56601, 12, 12, 0, parent);
        Widget.setBounds(56602, 470, 19, 1, parent);
        Widget.setBounds(56603, 470, 19, 2, parent);
        Widget.setBounds(56605, 75, 65, 3, parent);
        Widget.setBounds(56608, 256, 22, 4, parent);
        Widget.setBounds(56609, 20, 22, 5, parent);
        Widget.setBounds(56610, 20, 22, 6, parent);
        Widget.setBounds(56612, 75, 22, 7, parent);
    }

    private void createViewingShopInterface(TextDrawingArea[] fonts) {
            Widget parent = Widget.addInterface(56700);

        addSprite(56701, 1061);
        Widget.addCloseButton(56702, 56603, 56704);
        Widget shopInterface = addItemContainer(56705, 6, 5, new String[] { "Price", "Buy 1", "Buy 5", "Buy 10", "Buy X", "Buy All" }, 32, 14);

        shopInterface.hideExamine = true;

        Widget.populateItemContainer(56705, 4152, 1);

        Widget inventoryContainer = Widget.addTabInterface(56706);

        addItemContainer(56707, 4, 7, new String[] { "" }, 10, 4);
        Widget.setChildren(1, inventoryContainer);
        Widget.populateItemContainer(56707, 4152, 1);
        Widget.setBounds(56707, 16, 8, 0, inventoryContainer);

        Widget.addText(56708, "Jason's Player owned Shop", fonts, 1, 0xFD851A, true, true);

        addHover(56709, 1, 0, 56710, 327, 17, 13, "Back");
        addHovered(56710, 329, 17, 13, 56611);
        Widget.setChildren(7, parent);
        Widget.setBounds(56701, 12, 12, 0, parent);
        Widget.setBounds(56702, 470, 19, 1, parent);
        Widget.setBounds(56703, 470, 19, 2, parent);
        Widget.setBounds(56705, 75, 65, 3, parent);
        Widget.setBounds(56708, 256, 22, 4, parent);
        Widget.setBounds(56709, 20, 22, 5, parent);
        Widget.setBounds(56710, 20, 22, 6, parent);
    }

    private void createAdvertisementInterface(TextDrawingArea[] fonts) {
        Widget advertisement = Widget.addInterface(56050);

        Widget.darken(56051, 487, 300, 0x000000, Byte.MAX_VALUE);
        addSprite(56052, 1062);
        Widget.addText(56053, "Create Advertisement", fonts, 2, 0xFD851A, true, true);
        Widget.addText(56054, "An advertisement allows anyone to\\n" +
                "click your name and view your shop.\\n" +
                "This costs 30m and last for 2 hours.", fonts, 1, 0xFD851A, false, true);
        addButton(56055, Client.getSprite(1071), "Create");
        Widget.addText(56056, "Create", fonts, 2, 0xFD851A, false, true);
        Widget.addSmallCloseButton(56057, 56058, 56059);
        Widget.widgets[56057].atActionType = 5;
        Widget.widgets[56057].atActionType = 5;

        Widget.setChildren(8, advertisement);
        Widget.setBounds(56051, 0, 0, 0, advertisement);
        Widget.setBounds(56052, 128, 100, 1, advertisement);
        Widget.setBounds(56053, 236, 105, 2, advertisement);
        Widget.setBounds(56054, 136, 120, 3, advertisement);
        Widget.setBounds(56055, 200, 160, 4, advertisement);
        Widget.setBounds(56056, 220, 163, 5, advertisement);
        Widget.setBounds(56057, 330, 103, 6, advertisement);
        Widget.setBounds(56058, 330, 103, 7, advertisement);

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
