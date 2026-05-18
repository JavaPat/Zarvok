package ps.disergent.client.widgets;

import ps.disergent.client.TextDrawingArea;
import ps.disergent.client.interfaces.ColorConstants;
import ps.disergent.client.interfaces.Interface;
import ps.disergent.client.interfaces.Widget;

import java.util.Arrays;

public class TradingPostInterface extends Widget {

    private static void createMain() {
        final int STARTING_POINT = 48072;
        Widget main = addInterface(STARTING_POINT);
        main.totalChildren(18);
        addSpriteLoader(STARTING_POINT + 1, 1310);
        main.child(0, STARTING_POINT + 1, 11, 10);
        addTextComponent(STARTING_POINT + 2, "Trading Post", fonts, 2, ColorConstants.BRIGHTER_ORANGE, false, true, 0, 0);
        main.child(1, STARTING_POINT + 2, 225, 19);
        addTextComponent(STARTING_POINT + 3, "Coffer", fonts, 2, ColorConstants.BRIGHTER_ORANGE, false, true, 0, 0);
        main.child(2, STARTING_POINT + 3, 20, 45);
        addHoverableSprite(STARTING_POINT + 4, 1314, 1315, true, "Claim");
        main.child(3, STARTING_POINT + 4, 22, 65);
        addTextComponent(STARTING_POINT + 5, "0 GP", fonts, 1, ColorConstants.BRIGHTER_ORANGE, true, true, 0, 0);
        main.child(4, STARTING_POINT + 5, 85, 75);
        addTextComponent(STARTING_POINT + 6, "Search for...", fonts, 2, ColorConstants.BRIGHTER_ORANGE, true, true, 0, 0);
        main.child(5, STARTING_POINT + 6, 62, 254);
        addHoverableSprite(STARTING_POINT + 7, 1316, 1317, true, "Item");
        main.child(6, STARTING_POINT + 7, 23, 274);
        addHoverableSprite(STARTING_POINT + 8, 1316, 1317, true, "Player");
        main.child(7, STARTING_POINT + 8, 98, 274);
        addHoverableSprite(STARTING_POINT + 9, 1316, 1317, true, "Recent");
        main.child(8, STARTING_POINT + 9, 173, 273);
        addTextComponent(STARTING_POINT + 10, "Item", fonts, 2, ColorConstants.BRIGHTER_ORANGE, true, true, 0, 0);
        main.child(9, STARTING_POINT + 10, 58, 283);
        addTextComponent(STARTING_POINT + 11, "Player", fonts, 2, ColorConstants.BRIGHTER_ORANGE, true, true, 0, 0);
        main.child(10, STARTING_POINT + 11, 134, 283);
        addTextComponent(STARTING_POINT + 12, "Recent", fonts, 2, ColorConstants.BRIGHTER_ORANGE, true, true, 0, 0);
        main.child(11, STARTING_POINT + 12, 209, 282);
        addTextComponent(STARTING_POINT + 13, "My Offers...", fonts, 2, ColorConstants.BRIGHTER_ORANGE, false, true, 0, 0);
        main.child(12, STARTING_POINT + 13, 255, 50);
        addHoverableSprite(STARTING_POINT + 14, 1318, 1319, true, "List item for sale");
        main.child(13, STARTING_POINT + 14, 297, 272);
        addTextComponent(STARTING_POINT + 15, "List item for sale", fonts, 2, ColorConstants.BRIGHTER_ORANGE, false, true, 0, 0);
        main.child(14, STARTING_POINT + 15, 316, 281);
        addTextComponent(STARTING_POINT + 16, "History", fonts, 2, ColorConstants.BRIGHTER_ORANGE, false, true, 0, 0);
        main.child(15, STARTING_POINT + 16, 24, 102);
        main.child(16, STARTING_POINT + 50, 7, 126);
        main.child(17, STARTING_POINT + 151, 245, 72);


        Widget history = addInterface(STARTING_POINT + 50);
        history.width = 220;
        history.height = 117;
        history.scrollMax = 3300;
        history.totalChildren(100);
        int historyTextY = 4;
        for (int i = 0; i < 100; i++) {
            addTextComponent(STARTING_POINT + 51 + i, "1 x Loop half of a key\\n   sold for 31k coins", fonts, 1, ColorConstants.BRIGHTER_ORANGE, true, true, 0, 0);
            history.child(i, STARTING_POINT + 51 + i, 120, historyTextY);
            historyTextY += 33;
        }

        createAddItemText(STARTING_POINT);
        createAddItem(STARTING_POINT);
        createOffers(STARTING_POINT);
        Widget offers = addInterface(STARTING_POINT + 151);
        offers.totalChildren(1);
        offers.child(0, STARTING_POINT + 30, 0, 0);

    }

    private static void createAddItemText(final int originalStartingPoint) {
        final int STARTING_POINT = originalStartingPoint + 30;
        Widget main = addInterface(STARTING_POINT);
        main.totalChildren(3);
        addTextComponent(STARTING_POINT + 1, "Select an item", fonts, 2, ColorConstants.BRIGHTER_ORANGE, false, true, 0, 0);
        main.child(0, STARTING_POINT + 1, 75, 40);
        addTextComponent(STARTING_POINT + 2, "from your", fonts, 2, ColorConstants.BRIGHTER_ORANGE, false, true, 0, 0);
        main.child(1, STARTING_POINT + 2, 95, 58);
        addTextComponent(STARTING_POINT + 3, "inventory.", fonts, 2, ColorConstants.BRIGHTER_ORANGE, false, true, 0, 0);
        main.child(2, STARTING_POINT + 3, 93, 76);
        // interfaceCache[STARTING_POINT + 18].setVisible(false);
        // interfaceCache[STARTING_POINT + 19].setVisible(false);
        // interfaceCache[STARTING_POINT + 20].setVisible(false);
    }

    private static void createAddItem(final int originalStartingPoint) {
        final int STARTING_POINT = originalStartingPoint + 34;
        Widget main = addInterface(STARTING_POINT);
        main.totalChildren(10);
        addSpriteLoader(STARTING_POINT + 1, 1211);
        main.child(0, STARTING_POINT + 1, 95, 4);
        addToItemGroup(STARTING_POINT + 2, 1, 1, 0, 0, false, null);
        main.child(1, STARTING_POINT + 2, 102, 13);
        addTextComponent(STARTING_POINT + 3, "Grimy toadflax", fonts, 2, ColorConstants.BRIGHTER_ORANGE, true, true, 0, 0);
        main.child(2, STARTING_POINT + 3, 121, 55);
        addTextComponent(STARTING_POINT + 4, "Price (each): 1", fonts, 1, ColorConstants.BRIGHTER_ORANGE, false, true, 0, 0);
        main.child(3, STARTING_POINT + 4, 83, 75);
        addTextComponent(STARTING_POINT + 5, "Quantity: 1", fonts, 1, ColorConstants.BRIGHTER_ORANGE, false, true, 0, 0);
        main.child(4, STARTING_POINT + 5, 83, 89);
        addHoverableSprite(STARTING_POINT + 6, 1316, 1317, true, "Set price");
        main.child(5, STARTING_POINT + 6, 88, 104);
        addHoverableSprite(STARTING_POINT + 7, 1316, 1317, true, "Confirm");
        main.child(6, STARTING_POINT + 7, 88, 140);
        addTextComponent(STARTING_POINT + 8, "Set", fonts, 2, ColorConstants.BRIGHTER_ORANGE, false, true, 0, 0);
        main.child(7, STARTING_POINT + 8, 113, 107);
        addTextComponent(STARTING_POINT + 9, "price", fonts, 2, ColorConstants.BRIGHTER_ORANGE, false, true, 0, 0);
        main.child(8, STARTING_POINT + 9, 108, 118);
        addTextComponent(STARTING_POINT + 10, "Confirm", fonts, 2, ColorConstants.BRIGHTER_ORANGE, false, true, 0, 0);
        main.child(9, STARTING_POINT + 10, 99, 148);
    }

    private static void createOffers(final int originalStartingPoint) {
        final int STARTING_POINT = originalStartingPoint + 160;
        Widget main = addInterface(STARTING_POINT);
        main.width = 215;
        main.height = 183;
        main.scrollMax = 2600;
        main.totalChildren(151);
        addToItemGroup(STARTING_POINT + 1, 1, 100, 0, 20, true, new String[]{"Remove 1", "Remove 5", "Remove 10", "Remove All", "Remove X"});
        main.child(0, STARTING_POINT + 1, 48, 5);
        int textY = 35;
        for (int i = 0; i < 50; i++) {
            addTextComponent(STARTING_POINT + 2 + i, "", fonts, 1, ColorConstants.BRIGHTER_ORANGE, true, true, 0, 0);
            addTextComponent(STARTING_POINT + 52 + i, "Dragon boots", fonts, 1, ColorConstants.BRIGHTER_ORANGE, true, true, 0, 0);
            addTextComponent(STARTING_POINT + 102 + i, "0 / 1", fonts, 1, ColorConstants.BRIGHTER_ORANGE, true, true, 0, 0);
            main.child(i + 1, STARTING_POINT + 2 + i, 63, textY);
            main.child(i + 51, STARTING_POINT + 52 + i, 140, textY - 27);
            main.child(i + 101, STARTING_POINT + 102 + i, 145, textY - 12);
            textY += 52;
        }
    }

    private static void createListings() {
        final int STARTING_POINT = 48672;
        Widget main = addInterface(STARTING_POINT);
        main.totalChildren(13);
        addSpriteLoader(STARTING_POINT + 1, 1311);
        main.child(0, STARTING_POINT + 1, 11, 7);
        addTextComponent(STARTING_POINT + 2, "Trading Post marketplace", fonts, 2, ColorConstants.BRIGHTER_ORANGE, true, true, 0, 0);
        main.child(1, STARTING_POINT + 2, 267, 16);
        addHoverableSprite(STARTING_POINT + 3, 1312, 1313, true, "Go back");
        main.child(2, STARTING_POINT + 3, 21, 287);
        addHoverableSprite(STARTING_POINT + 4, 1316, 1317, true, "Prev page");
        main.child(3, STARTING_POINT + 4, 342, 288);
        addHoverableSprite(STARTING_POINT + 5, 1316, 1317, true, "Next page");
        main.child(4, STARTING_POINT + 5, 418, 287);
        addTextComponent(STARTING_POINT + 6, "Prev page", fonts, 1, 16777215, false, true, 0, 0);
        main.child(5, STARTING_POINT + 6, 349, 296);
        addTextComponent(STARTING_POINT + 7, "Next page", fonts, 1, 16777215, false, true, 0, 0);
        main.child(6, STARTING_POINT + 7, 425, 295);
        main.child(7, STARTING_POINT + 20, 0, 65);

        addTextComponent(STARTING_POINT + 9, "Quantity", fonts, 2, ColorConstants.RS_ORANGE, false, true, 0, 0);
        main.child(8, STARTING_POINT + 9, 30, 47);
        addTextComponent(STARTING_POINT + 10, "Name", fonts, 2, ColorConstants.RS_ORANGE, false, true, 0, 0);
        main.child(9, STARTING_POINT + 10, 123, 47);
        addTextComponent(STARTING_POINT + 11, "Price", fonts, 2, ColorConstants.RS_ORANGE, false, true, 0, 0);
        main.child(10, STARTING_POINT + 11, 216, 47);
        addTextComponent(STARTING_POINT + 12, "Seller", fonts, 2, ColorConstants.RS_ORANGE, false, true, 0, 0);
        main.child(11, STARTING_POINT + 12, 309, 47);
        addTextComponent(STARTING_POINT + 13, "Total Sold", fonts, 2, ColorConstants.RS_ORANGE, false, true, 0, 0);
        main.child(12, STARTING_POINT + 13, 402, 47);

        Widget listings = addInterface(STARTING_POINT + 20);
        listings.width = 468;
        listings.height = 216;
        listings.scrollMax = 2100;

        listings.totalChildren(401);
        addToItemGroup(STARTING_POINT + 21, 1, 300, 0, 10, true, new String[]{"Buy 1", "Buy 5", "Buy 10", "Buy All", "Buy X"});
        listings.child(0, STARTING_POINT + 21, 33, 0);
        int y = 10;
        for (int i = 0; i < 100; i++) {
            addTextComponent(STARTING_POINT + 22 + i, "Dharok's armour set", fonts, 1, ColorConstants.BRIGHTER_ORANGE, true, true, 0, 0);
            addTextComponent(STARTING_POINT + 122 + i, "20,000,000", fonts, 1, ColorConstants.RS_ORANGE, true, true, 0, 0);
            addTextComponent(STARTING_POINT + 222 + i, "someuser_" + i, fonts, 1, ColorConstants.BRIGHTER_ORANGE, true, true, 0, 0);
            addTextComponent(STARTING_POINT + 322 + i, "101", fonts, 1, ColorConstants.BRIGHTER_ORANGE, true, true, 0, 0);
            listings.child(1 + i, STARTING_POINT + 22 + i, 140, y);
            listings.child(101 + i, STARTING_POINT + 122 + i, 240, y);
            listings.child(201 + i, STARTING_POINT + 222 + i, 328, y);
            listings.child(301 + i, STARTING_POINT + 322 + i, 427, y);
            y += 42;
        }
    }

    public static void load() {
        createMain();
        createListings();
    }
}
