package ps.disergent.client.widgets;

import ps.disergent.client.interfaces.Interface;
import ps.disergent.client.interfaces.Widget;

import java.util.Arrays;

public class RaidInterface extends Widget {

    public static void create() {
        final int STARTING_POINT = 31202;
        Widget main = addInterface(STARTING_POINT);
        main.totalChildren(25);
        addSpriteLoader(STARTING_POINT + 1, 6000);
        main.child(0, STARTING_POINT + 1, 14, 2);
        addTextComponent(STARTING_POINT + 2, "Raids Interface", fonts, 2, 0xFFFF00, true, true, 0, 0);
        main.child(1, STARTING_POINT + 2, 255, 10);
        addCloseButton(STARTING_POINT + 3);
        main.child(2, STARTING_POINT + 3, 475, 9);

        addTextComponent(STARTING_POINT + 4, "Raid Title", fonts, 2, 0xFFFF00, true, true, 0, 0);
        main.child(3, STARTING_POINT + 4, 410, 60);

        for (int i = 0; i < 3; i++) {
            addTextComponent(STARTING_POINT + 5 + i,
                    "Description " + (i + 1),
                    fonts,
                    0,
                    0xFFFFFF,
                    true,
                    true,
                    0,
                    0);
            main.child(4 + i, STARTING_POINT + 5 + i, 410, 75 + (i * 13));
        }

        addHoverableSprite(STARTING_POINT + 8, 6001, 6002, true, "Select");
        main.child(7, STARTING_POINT + 8, 335, 257);

        addHoverableSprite(STARTING_POINT + 9, 6001, 6002, true, "Select");
        main.child(8, STARTING_POINT + 9, 413, 257);

        addTextComponent(STARTING_POINT + 10, "Invite", fonts, 2, 0xFFFFFF, true, true, 0, 0);
        main.child(9, STARTING_POINT + 10, 371, 266);

        addTextComponent(STARTING_POINT + 11, "Create", fonts, 2, 0xFFFFFF, true, true, 0, 0);
        main.child(10, STARTING_POINT + 11, 449, 266);

        addHoverableConfigSprite(STARTING_POINT + 12, 6001, 6002, true, "Select", 0, 2500);
        main.child(11, STARTING_POINT + 12, 25, 295);

        addHoverableConfigSprite(STARTING_POINT + 13, 6001, 6002, true, "Select", 1, 2500);
        main.child(12, STARTING_POINT + 13, 103, 295);

        addHoverableConfigSprite(STARTING_POINT + 14, 6001, 6002, true, "Select", 2, 2500);
        main.child(13, STARTING_POINT + 14, 181, 295);

        addTextComponent(STARTING_POINT + 15, "Novice", fonts, 2, 0xFFFFFF, true, true, 0, 0);
        main.child(14, STARTING_POINT + 15, 60, 304);

        addTextComponent(STARTING_POINT + 16, "Hard", fonts, 2, 0xFFFFFF, true, true, 0, 0);
        main.child(15, STARTING_POINT + 16, 138, 304);

        addTextComponent(STARTING_POINT + 17, "Expert", fonts, 2, 0xFFFFFF, true, true, 0, 0);
        main.child(16, STARTING_POINT + 17, 216, 304);

        addTextComponent(STARTING_POINT + 18,
                "Difficulty: NOVICE",
                fonts,
                2,
                0xFFFFFF,
                false,
                true,
                0,
                0);
        main.child(17, STARTING_POINT + 18, 260, 296);

        addTextComponent(STARTING_POINT + 19, "HP: (X1)", fonts, 2, 0xFFFFFF, false, true, 0, 0);
        main.child(18, STARTING_POINT + 19, 260, 312);

        addHoverableSprite(STARTING_POINT + 20, 6001, 6002, true, "Select");
        main.child(19, STARTING_POINT + 20, 415, 296);

        addTextComponent(STARTING_POINT + 21, "Start", fonts, 2, 0xFFFFFF, true, true, 0, 0);
        main.child(20, STARTING_POINT + 21, 451, 305);

        main.child(21, STARTING_POINT + 30, 26, 60);

        Widget raidListLayer = addInterface(STARTING_POINT + 30);
        raidListLayer.width = 285;
        raidListLayer.height = 232;
        raidListLayer.scrollMax = 550;

        raidListLayer.totalChildren(21);

        for (int i = 0; i < 10; i++) {
            addSpriteLoader(STARTING_POINT + 31 + i, 6003);
            raidListLayer.child(i, STARTING_POINT + 31 + i, 5, i * 55);
        }

        addToItemGroup(STARTING_POINT + 41, 1, 10, 0, 23, false, null);
        raidListLayer.child(10, STARTING_POINT + 41, 10, 10);
        Arrays.fill(Widget.widgets[STARTING_POINT + 41].inv, 6200);
        Arrays.fill(Widget.widgets[STARTING_POINT + 41].stacks, 1);

        for (int i = 0; i < 10; i++) {
            Interface.addHoverableText(STARTING_POINT + 42 + i,
                    "Raid Title " + (i + 1),
                    "Select",
                    fonts,
                    2,
                    true,
                    true,
                    100,
                    0xFFFF00,
                    0xFFFFFF);
            raidListLayer.child(11 + i, STARTING_POINT + 42 + i, 98, 19 + (i * 55));
        }


        // party

        addTextComponent(STARTING_POINT + 60, "Party", fonts, 2, 0xFFFF00, true, true, 0, 0);
        main.child(22, STARTING_POINT + 60, 411, 121);

        addRectangle(STARTING_POINT + 61, 0, 0xadadad, false, 148, 1);
        main.child(23, STARTING_POINT + 61, 337, 140);

        main.child(24, STARTING_POINT + 62, 337, 143);

        Widget raidPartyLayer = addInterface(STARTING_POINT + 62);
        raidPartyLayer.width = 132;
        raidPartyLayer.height = 108;
        raidPartyLayer.scrollMax = 262;

        raidPartyLayer.totalChildren(20);

        for (int i = 0; i < 20; i++) {
            addTextComponent(STARTING_POINT + 63 + i,
                    "Player name " + (i + 1),
                    fonts,
                    0,
                    0xFFFFFF,
                    false,
                    true,
                    0,
                    0);
            raidPartyLayer.child(i, STARTING_POINT + 63 + i, 2, 2 + (i * 13));
        }
    }

}
