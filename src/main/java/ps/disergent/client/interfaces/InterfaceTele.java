// ================================
// CLIENT: InterfaceTele.java (FULL FILE)
// - Big hoverable rows list
// - Adds Search + Clear buttons:
//      22620 = Search
//      22621 = Clear
// ================================
package ps.disergent.client.interfaces;

import ps.disergent.client.TextDrawingArea;

public class InterfaceTele extends Interface {

    @Override
    public void load(TextDrawingArea[] fonts) {

        final int STARTING_POINT = 22_050;
        Widget inter = Widget.addInterface(STARTING_POINT);

        Widget.addTransparentSpriteWSpriteLoader(STARTING_POINT + 1, 2609, 250);

        String[] teleports = { " @whi@ Monsters", "  @whi@Bosses", "   @whi@Minigame", "  @whi@Skilling", "  @whi@Wildy" };
        inter.setChildren(43); // was 41, +2 for search/clear
        inter.child(0, STARTING_POINT + 1, 10, 5);

        int childStart = 1;
        int xPos = 45;
        int spot = 0;

        for (int i = 0; i < teleports.length * 5; i += 5) {
            Widget.addHoverButtonWSpriteLoader(STARTING_POINT + 2 + i, 2604, 67, 55, teleports[spot], -1,
                    STARTING_POINT + 3 + i, 1);
            Widget.addHoveredImageWSpriteLoader(STARTING_POINT + 3 + i, 2605, 67, 55, STARTING_POINT + 4 + i);
            inter.child(childStart++, STARTING_POINT + 2 + i, xPos, 27);
            inter.child(childStart++, STARTING_POINT + 3 + i, xPos, 27);

            xPos += 70;
            spot++;
        }

        addSprite(STARTING_POINT + 30, 40032);
        addSprite(STARTING_POINT + 31, 40015);
        addSprite(STARTING_POINT + 32, 40004);
        addSprite(STARTING_POINT + 33, 40024);
        addSprite(STARTING_POINT + 34, 40026);
        addSprite(STARTING_POINT + 35, 326);
        addSprite(STARTING_POINT + 36, 327);

        int textStart = 11;
        int textX = 55 + 18;
        for (int i = 0; i < teleports.length; i++) {
            Widget.addText(STARTING_POINT + 40 + i, teleports[i], fonts, 2, ColorConstant.RS_ORANGE, true, true);
            inter.child(textStart, STARTING_POINT + 40 + i, textX, 30);
            textStart++;
            textX += 70;
        }

        Widget.addText(STARTING_POINT + 46, "", fonts, 1, ColorConstant.RS_YELLOW, false, true);
        Widget.addText(STARTING_POINT + 47, "Npc Name", fonts, 0, ColorConstant.RS_YELLOW, false, true);
        Widget.addText(STARTING_POINT + 48, "", fonts, 1, ColorConstant.RS_YELLOW, false, true);
        Widget.addText(STARTING_POINT + 49, "", fonts, 1, ColorConstant.RS_YELLOW, false, true);
        Widget.addText(STARTING_POINT + 50, "NPCS: 1", fonts, 0, ColorConstant.RS_YELLOW, false, true);

        inter.child(16, STARTING_POINT + 100, 15, 90);

        inter.child(17, STARTING_POINT + 46, 56 - 10, 73);
        inter.child(18, STARTING_POINT + 47, 214 - 20 + 30 - 10, 73 + 15 + 5);
        inter.child(19, STARTING_POINT + 50, 214 - 20 + 30 - 10, 73 + 15 + 220);
        inter.child(20, STARTING_POINT + 49, 221 - 10, 220);
        inter.child(21, STARTING_POINT + 48, 386 - 3, 220);

        inter.child(22, STARTING_POINT + 51, 190 + 50, 267 - 20);
        inter.child(23, STARTING_POINT + 52, 395 - 30 - 30 - 30 + 10, 73 + 15 + 5);
        inter.child(24, STARTING_POINT + 53, 415 - 50, 282 - 20);
        inter.child(25, STARTING_POINT + 54, 415 - 50, 267 - 20);
        inter.child(26, STARTING_POINT + 55, 190 + 50, 282 - 20);
        inter.child(27, STARTING_POINT + 56, 270, 11);

        inter.child(28, STARTING_POINT + 57, 392+30, 32-5);

        inter.child(29, STARTING_POINT + 58, 174 + 85, 292 - 5 - 10);
        inter.child(30, STARTING_POINT + 59, 174 + 85, 292 - 5 - 10);
        inter.child(31, STARTING_POINT + 61, 264 + 3, 293 - 8);
        inter.child(32, STARTING_POINT + 62, 160+30, 90 + 15);
        inter.child(33, STARTING_POINT + 63, 295+50, 100 + 25);
        inter.child(34, STARTING_POINT + 30, 70, 45 + 3);
        inter.child(35, STARTING_POINT + 31, 140, 45 + 2);
        inter.child(36, STARTING_POINT + 32, 140 + 70, 45 + 3);
        inter.child(37, STARTING_POINT + 33, 140 + 70 + 68, 45 + 1);
        inter.child(38, STARTING_POINT + 34, 140 + 70 + 70 + 67, 45);
        inter.child(39, STARTING_POINT + 35, 177 + 50+15, 285);
        inter.child(40, STARTING_POINT + 36, 463 - 63-3, 285);

        Widget.addText(STARTING_POINT + 51, "Attacks with:@whi@ Melee", fonts, 0, 0xFF981F, false, true);
        Widget.addText(STARTING_POINT + 52, "Quick command @whi@::home", fonts, 0, ColorConstant.RS_YELLOW, false, true);
        Widget.addText(STARTING_POINT + 53, "Health:@whi@ 50000", fonts, 0, 0xFF981F, true, true);
        Widget.addText(STARTING_POINT + 54, "Max hit:@whi@ 450", fonts, 0, 0xFF981F, true, true);
        Widget.addText(STARTING_POINT + 55, "Weakness @whi@N/A", fonts, 0, 0xFF981F, false, true);
        Widget.addText(STARTING_POINT + 56, "", fonts, 2, ColorConstant.RS_YELLOW, true, true);

        addClickableText(STARTING_POINT + 57, "Close X", "close", fonts, 0, 0xFE972F, true, true, 50, 10);

        Widget.addHoverButtonWSpriteLoader(STARTING_POINT + 58, 1364, 137, 28, "Teleport", -1, STARTING_POINT + 59, 1);
        Widget.addHoveredImageWSpriteLoader(STARTING_POINT + 59, 1363, 137, 28, STARTING_POINT + 60);

        Widget.addText(STARTING_POINT + 61, "@or2@CLICK TO TELEPORT", fonts, 2, ColorConstant.RS_YELLOW, false, true);

        addNPC(STARTING_POINT + 62, STARTING_POINT + 62, 110, 2400, false);

        Interface.addItemContainer(STARTING_POINT + 63, 4, 50, new String[]{ null, null, null, null, null }, 2, -1);

        // ============================================
        // Search + Clear buttons (YOU SAID):
        // 22620 = search
        // 22621 = clear
        // ============================================
        final int SEARCH_BTN = 22620;
        final int CLEAR_BTN  = 22621;

        // Choose small button sprites (replace if you want)
        // Using same style as teleport button for consistency
        Widget.addHoverButtonWSpriteLoader(SEARCH_BTN, 5700, 40, 36, "Search", -1, SEARCH_BTN + 1, 1);
        Widget.addHoveredImageWSpriteLoader(SEARCH_BTN + 1, 638, 40, 36, SEARCH_BTN + 2);

        Widget.addHoverButtonWSpriteLoader(CLEAR_BTN, 5701, 40, 36, "Clear", -1, CLEAR_BTN + 1, 1);
        Widget.addHoveredImageWSpriteLoader(CLEAR_BTN + 1, 638, 40, 36, CLEAR_BTN + 2);

        // Place them above the list area (adjust if you want)
        inter.child(41, SEARCH_BTN, 400, 45);
        inter.child(42, CLEAR_BTN, 439, 45);

        // ============================================
        // BIG ROW LIST (BG + HOVER + ITEM + TEXT)
        // ============================================
        final int LIST_BUTTON_BASE = STARTING_POINT + 152; // 22202...
        final int LIST_HOVER_BASE  = STARTING_POINT + 500;
        final int LIST_TEXT_BASE   = STARTING_POINT + 700;
        final int LIST_ITEM_BASE   = STARTING_POINT + 900;

        final int LIST_COUNT = 33;

        final int ROW_W = 168;
        final int ROW_H = 41;
        final int ROW_X = 5;
        final int ROW_Y_START = 2;

        final int ICON_X = 10;
        final int TEXT_X = 45;

        final int SPR_ROW_BG = 2607;
        final int SPR_ROW_HOVER = 2608;

        Widget scroll = Widget.addInterface(STARTING_POINT + 100);
        scroll.totalChildren(LIST_COUNT * 4);

        int child = 0;
        int y = ROW_Y_START;

        for (int i = 0; i < LIST_COUNT; i++) {
            int buttonId = LIST_BUTTON_BASE + i;
            int hoverId  = LIST_HOVER_BASE + i;
            int textId   = LIST_TEXT_BASE + i;
            int itemId   = LIST_ITEM_BASE + i;

            Widget.addHoverButtonWSpriteLoader(buttonId, SPR_ROW_BG, ROW_W, ROW_H, "Select", -1, hoverId, 1);
            Widget.addHoveredImageWSpriteLoader(hoverId, SPR_ROW_HOVER, ROW_W, ROW_H, hoverId + 6000);

            Interface.addItemContainer(itemId, 1, 1, new String[]{ null, null, null, null, null }, 0, -1);

            Widget.addText(textId, "", fonts, 2, ColorConstant.ORANGE, false, true);

            scroll.child(child++, buttonId, ROW_X, y);
            scroll.child(child++, hoverId,  ROW_X, y);

            scroll.child(child++, itemId, ICON_X, y + 8);
            scroll.child(child++, textId, TEXT_X, y + 10);

            y += ROW_H + 2;
        }

        scroll.width = 175;
        scroll.height = 233;
        scroll.scrollMax = (LIST_COUNT * (ROW_H + 2)) + 10;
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
