package ps.disergent.client.interfaces;

import ps.disergent.client.TextClass;
import ps.disergent.client.TextDrawingArea;

/**
 * Created by Jason MacKeigan on 2017-03-08 at 10:13 AM
 */
public class InterfaceSlayer extends Interface {

    @Override
    public void load(TextDrawingArea[] fonts) {
        Widget parent = Widget.addInterface(51500);

        addSprite(51501, 1061);
        addButton(51502, 1068, "Close");
        Widget.addText(51503, "Slayer Rewards", fonts, 2, 0xFD851A, true);
        addConfigButton(51504, 51500, 1071, 1072, 83, 20, "Unlock", 1, 1, 2950);
        addConfigButton(51505, 51500, 1071, 1072, 83, 20, "Extend", 1, 1, 2951);
        addConfigButton(51506, 51500, 1071, 1072, 83, 20, "Buy", 1, 1, 2952);
        addConfigButton(51507, 51500, 1071, 1072, 83, 20, "Tasks", 1, 1, 2953);
        Widget.addText(51508, "Unlock", fonts, 0, 0xFD851A, true);
        Widget.addText(51509, "Extend", fonts, 0, 0xFD851A, true);
        Widget.addText(51510, "Buy", fonts, 0, 0xFD851A, true);
        Widget.addText(51511, "Tasks", fonts, 0, 0xFD851A, true);
        Widget.addText(51512, "Reward points: 9001", fonts, 0, 0xFD851A, false);

        Widget.setChildren(17, parent);
        Widget.setBounds(51501, 12, 12, 0, parent);
        Widget.setBounds(51502, 468, 18, 1, parent);
        Widget.setBounds(51503, 264, 22, 2, parent);
        Widget.setBounds(51504, 23, 47, 3, parent);
        Widget.setBounds(51505, 108, 47, 4, parent);
        Widget.setBounds(51506, 193, 47, 5, parent);
        Widget.setBounds(51507, 278, 47, 6, parent);
        Widget.setBounds(51508, 63, 51, 7, parent);
        Widget.setBounds(51509, 148, 51, 8, parent);
        Widget.setBounds(51510, 233, 51, 9, parent);
        Widget.setBounds(51511, 318, 51, 10, parent);
        Widget.setBounds(51512, 373, 51, 11, parent);
        Widget.setBounds(51600, 23, 68, 12, parent);
        Widget.setBounds(51800, 23, 68, 13, parent);
        Widget.setBounds(51550, 0, 0, 14, parent);
        Widget.setBounds(51000, 23, 68, 15, parent);
        Widget.setBounds(51300, 0, 30, 16, parent);
        createRewardComponent(fonts);
        createExtendComponent(fonts);
        createConfirmationComponent(fonts);
        createBuyComponent(fonts);
        createTaskComponent(fonts);

        Widget.widgets[51600].hidden = true;
        Widget.widgets[51800].hidden = true;
        Widget.widgets[51550].hidden = true;
        Widget.widgets[51000].hidden = true;
        Widget.widgets[51300].hidden = false;
    }

    private void createTaskComponent(TextDrawingArea[] fonts) {
        Widget component = Widget.addInterface(51300);

        Widget.addText(51301, "@or2@You may spend points to @whi@Cancel @or2@or @whi@Block@or2@ your current task.\\n" +
                "@or2@If you @whi@cancel@or2@ it, you may be assigned that target again in the future. @red@(30 points)\\n" +
                "@or2@If you @whi@block@or2@ it, you will not get that assignment again. @red@(100 points)\\n" +
                "@whi@Neither @or2@option will reset your current tally of completed Slayer tasks.", fonts, 0, 0xFD851A, true);
        addSprite(51302, 1070);
        Widget.addText(51303, "Current assignment:", fonts, 2, 0xFD851A, true);
        Widget.addText(51304, "155x Bloodveld", fonts, 1, 0xFFFFFF, true);
        addConfigButton(51305, 51300, 1071, 1072, 83, 20, "Cancel task", 1, 1, 2848);
        Widget.addText(51306, "Cancel task", fonts, 0, 0xFD851A, false);
        addConfigButton(51307, 51300, 1071, 1072, 83, 20, "Block task", 1, 1, 2849);
        Widget.addText(51308, "Block task", fonts, 0, 0xFD851A, false);
        Widget.addText(51309, "Blocked tasks:", fonts, 2, 0xFD851A, true);

        Widget.setChildren(33, component);
        Widget.setBounds(51301, 256, 40, 0, component);
        Widget.setBounds(51302, 20, 85, 1, component);
        Widget.setBounds(51303, 145, 90, 2, component);
        Widget.setBounds(51304, 145, 105, 3, component);
        Widget.setBounds(51305, 300, 95, 4, component);
        Widget.setBounds(51306, 310, 100, 5, component);
        Widget.setBounds(51307, 400, 95, 6, component);
        Widget.setBounds(51308, 415, 100, 7, component);
        Widget.setBounds(51309, 256, 125, 8, component);

        int components = 4;

        for (int index = 0; index < 6 * components; index += components) {
            int child = index / components;

            Widget.addText(51310 + index, String.format("Slot: %s", child + 1), fonts, 1, 0xFD851A, true);
            Widget.addText(51310 + index + 1, "Empty", fonts, 1, 0xFD851A, true);
            addConfigButton(51310 + index + 2, 51300, 1071, 1072, 83, 20, "Unblock task", 1, 1, 2850 + child);
            Widget.addText(51310 + index + 3, "Unblock task", fonts, 0, 0xFD851A, false);
            Widget.setBounds(51310 + index, 70, 140 + child * 22, 9 + index, component);
            Widget.setBounds(51310 + index + 1, 256, 140 + child * 22, 9 + index + 1, component);
            Widget.setBounds(51310 + index + 2, 350, 140 + child * 22, 9 + index + 2, component);
            Widget.setBounds(51310 + index + 3, 360, 140 + child * 22 + 4, 9 + index + 3, component);
        }
    }


    private void createBuyComponent(TextDrawingArea[] fonts) {
        Widget component = Widget.addInterface(51000);

        component.setChildren(1);
        Widget.setBounds(3900, 4, 10, 0, component);
//        component.width = 450;
//        component.height = 236;
//        component.scrollMax = 237;
//
//        int child = 0;
//
//        int x = 40;
//
//        int y = 0;
//
//        RSInterface.setChildren(Purchase.values().length * 2, component);
//        for (Purchase purchase : Purchase.values()) {
//            addSingleItemContainer(51001 + child, new String[] { "Purchase" }, purchase.item + 1, 1, 100);
//            RSInterface.addText(51001 + child + 1, Integer.toString(purchase.points), fonts, 1, 0xFD851A, true);
//            RSInterface.setBounds(51001 + child, x, y, child, component);
//            RSInterface.setBounds(51001 + child + 1, x + 16, y + 32, child + 1, component);
//            child += 2;
//            x += 80;
//
//            if (child % 10 == 0) {
//                y += 60;
//                x = 40;
//            }
//        }
    }

    private void createConfirmationComponent(TextDrawingArea[] fonts) {
        Widget confirmation = Widget.addInterface(51550);

        addSprite(51551, 1073);
        Widget.addText(51552, "Bloodveld", fonts, 1, 0xFD851A, true);
        Widget.addText(51553, "Your current task will be cancelled, and the\\n" +
                "Slayer Masters will be blocked from\\nassigning this category to you again.", fonts, 1, 0xFD851A, true);

        Widget.addText(51554, "Cost: 100 points", fonts, 1, 0xFB0007, true);
        Widget.addText(51555, "If you unblock this creature in the future, \\nyou will not get your points back.",
                fonts, 1, 0xFD851A, true);

        addHover(51556, 1, 0, 51557, 1071, 83, 20, "Back");
        addHovered(51557, 1072, 83, 20, 51558);
        Widget.addText(51559, "Back", fonts, 1, 0xFD851A, true);

        addHover(51560, 1, 0, 51561, 1071, 83, 20, "Confirm");
        addHovered(51561, 1072, 83, 20, 51562);
        Widget.addText(51563, "Confirm", fonts, 1, 0xFD851A, true);

        Widget.setChildren(11, confirmation);
        Widget.setBounds(51551, 120, 80, 0, confirmation);
        Widget.setBounds(51552, 256, 100, 1, confirmation);
        Widget.setBounds(51553, 256, 120, 2, confirmation);
        Widget.setBounds(51554, 256, 170, 3, confirmation);
        Widget.setBounds(51555, 256, 200, 4, confirmation);
        Widget.setBounds(51556, 160, 245, 5, confirmation);
        Widget.setBounds(51557, 160, 245, 6, confirmation);
        Widget.setBounds(51559, 200, 247, 7, confirmation);
        Widget.setBounds(51560, 265, 245, 8, confirmation);
        Widget.setBounds(51561, 265, 245, 9, confirmation);
        Widget.setBounds(51563, 305, 247, 10, confirmation);

    }

    private void createExtendComponent(TextDrawingArea[] fonts) {
        Widget extensionWidget = Widget.addInterface(51800);

        Widget.setChildren(Extension.values().length * 7, extensionWidget);
        extensionWidget.height = 236;
        extensionWidget.width = 450;
        extensionWidget.scrollMax = 70 * Extension.values().length / 2;

        int realChild = 0;

        int child = 0;

        int x = 0;

        int y = 0;

        int configButton = 2910;

        for (Extension extension : Extension.values()) {
            addHover(51801 + child, 1, 0, 51801 + child + 1, 1064, 224, 84, "Click");
            addHovered(51801 + child + 1, 1065, 224, 84, 51801 + child + 2);
            addSprite(51801 + child + 3, extension.resourceId);
            addConfigButton(51801 + child + 4, 51800, 1066, 1067, 14, 15, "Unlock", 1, 1, configButton++);
            Widget.addText(51801 + child + 5, TextClass.capitalize(extension.name().replaceAll("_", " ")), fonts, 1, 0xFD851A, true);
            Widget.addText(51801 + child + 6, extension.text, fonts, 0, 0xFD851A, false);
            Widget.addText(51801 + child + 7, String.format("(%s points)", extension.points), fonts, 0, 0xFB0007, true);
            Widget.setBounds(51801 + child, x, y, realChild, extensionWidget);
            Widget.setBounds(51801 + child + 1, x, y, realChild + 1, extensionWidget);
            Widget.setBounds(51801 + child + 3, x + 4, y + 8, realChild + 2, extensionWidget);
            Widget.setBounds(51801 + child + 4, x + 40, y + 12, realChild + 3, extensionWidget);
            Widget.setBounds(51801 + child + 5, x + 140, y + 12, realChild + 4, extensionWidget);
            Widget.setBounds(51801 + child + 6, x + 4, y + 40, realChild + 5, extensionWidget);
            Widget.setBounds(51801 + child + 7, x + 140, y + 27, realChild + 6, extensionWidget);
            x += 226;
            child += 8;
            if (child % 16 == 0) {
                y += 66;
                x = 0;
            }
            realChild += 7;
        }
    }

    private void createRewardComponent(TextDrawingArea[] fonts) {
        Widget rewards = Widget.addInterface(51600);

        Widget.setChildren(Reward.values().length * 7, rewards);
        rewards.height = 236;
        rewards.width = 450;
        rewards.scrollMax = 86 * Reward.values().length / 2;

        int realChild = 0;

        int child = 0;

        int x = 0;

        int y = 0;

        int configButton = 2955;

        for (Reward reward : Reward.values()) {
            addHover(51601 + child, 1, 0, 51601 + child + 1, 1062, 224, 84, "Click");
            addHovered(51601 + child + 1, 1063, 224, 84, 51601 + child + 2);
            addSprite(51601 + child + 3, reward.resourceId);
            addConfigButton(51601 + child + 4, 51600, 1066, 1067, 14, 15, "Unlock", 1, 1, configButton++);
            Widget.addText(51601 + child + 5, TextClass.capitalize(reward.name().replaceAll("_", " ")), fonts, 1, 0xFD851A, true);
            Widget.addText(51601 + child + 6, reward.text, fonts, 0, 0xFD851A, false);
            Widget.addText(51601 + child + 7, String.format("(%s points)", reward.points), fonts, 0, 0xFB0007, true);
            Widget.setBounds(51601 + child, x, y, realChild, rewards);
            Widget.setBounds(51601 + child + 1, x, y, realChild + 1, rewards);
            Widget.setBounds(51601 + child + 3, x + 4, y + 8, realChild + 2, rewards);
            Widget.setBounds(51601 + child + 4, x + 40, y + 15, realChild + 3, rewards);
            Widget.setBounds(51601 + child + 5, x + 140, y + 15, realChild + 4, rewards);
            Widget.setBounds(51601 + child + 6, x + 4, y + 50, realChild + 5, rewards);
            Widget.setBounds(51601 + child + 7, x + 140, y + 32, realChild + 6, rewards);
            x += 226;
            child += 8;
            if (child % 16 == 0) {
                y += 86;
                x = 0;
            }
            realChild += 7;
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

    private enum Purchase {
        RING_OF_SLAYING(13281, 5),

        RING_OF_WEALTH(2572, 200),

        FIGHTER_TORSO(10551, 25),

        BONECRUSHER(18337, 350),

        HEXCREST(15488, 500),

        FOCUS_SIGHT(15490, 500),

        SLAYER_HELMET(13263, 600)
        ;

        private final int item;

        private final int points;

        Purchase(int item, int points) {
            this.item = item;
            this.points = points;
        }
    }

    private enum Reward {
        GARGOYLE_SMASHER(120, 1029, "Automatically smash gargoyles when\\nthey're on critical health, if you have the\\nright tool."),
        SLUG_SALTER(80, 1030, "Automatically salt rock slugs when they're\\non critical health, if you have salt."),
        REPTILE_FREEZER(90, 1031, "Automatically freeze dessert lizzards when\\nthey're on critical health, if you have ice\\nwater."),
        SHRROOM_SPRAYER(110,1032,  "Automatically spray mutated zygomites\\nwhen they're on critical health, if you\\nhave fungicide."),
        BROADER_FLETCHING(300, 1033, "Learn to fletch broad arrows (with level 52\\nFletching) and broad bolts (with level 55\\nFletching)"),
     //   MALEVOLENT_MASQUERADE(400, 1034, "Learn to combine protective Slayer\\nheadgear and Slayer gem into one\\nuniversal helmet, with level 55 Crafting."),
        RING_BLING(300, 1035, "Masters will allow you to buy the ring from\\nthem for a price."),
        SEEING_RED(50, 1036, "Duradel and Kuradal will be able to assign\\nRed Dragons as your task."),
        I_HOPE_YOU_MITH_ME(80, 1037, "Duradel and Kuradal will be able to assign\\nMithril Dragons as your task."),
        WATCH_THE_BIRDIE(80, 1038, "Duradel, Kuradal and Chaeldar will be able\\nto assign Aviansies as your task."),
        HOT_STUFF(100, 1039, "Duradel and Kuradal will be able to assign\\nTzHaar as your task. You may also be\\noffered a chance to slayer TzTok-Jad."),
        REPTILE_GOT_RIPPED(75, 1040, "Duradel, Kuradal and Chaeldar will be able\\nto assign you Lizardmen. You need\\nShayzien House favour to fight lizardmen."),
        LIKE_A_BOSS(200, 1041, "Duradel and Kuradal will be able to assign\\nboss monsters as your task. They will\\nchoose which boss you must kill."),
      //  KING_BLACK_BONNET(1000,1042,  "Learn how to combine KBD head with your\\nslayer helm to colour it black."),
      //  KALPHITE_KHAT(1000, 1043, "Learn how to combine a Kalphite Queen\\nhead with your slayer helmet to color it\\ngreen."),
     //   UNHOLY_HELMET(1000, 1044, "Learn how to combine an Abyssal Demon\\nhead with your slayer helm to color it red."),
        EXPERIENCE(10, 773, "Increase your slayer experience by\\n10,000."),
        DOUBLE_EXPERIENCE(300, 420, "Permanently increase the slayer experience\\nobtained per kill.")
        ;

        private final int points;

        private final int resourceId;

        private final String text;

        Reward(int points, int resourceId, String text) {
            this.points = points;
            this.resourceId = resourceId;
            this.text = text;
        }
    }

    private enum Extension {
        NEED_MORE_DARKNESS(100, 1045, "Whenever you get a Dark Beast task, it\\nwill be a bigger task."),
        ANKOU_VERY_MUCH(100, 1046, "Whenever you get an ankou task, it will be\\na bigger task."),
        SUQ_A_NOTHER_ONE(100, 1047, "Whenever you get a Suqah, it will be\\na bigger task."),
        FIRE_AND_DARKNESS(50, 1048, "Whenever you get a Black Dragon task, it\\nwill be a bigger task."),
        PEDAL_TO_THE_METALS(100, 1049, "Whenever you get a Bronze, Iron, or Steel\\nDragon task, it will be a bigger task."),
        I_REALLY_MITH_YOU(120, 1037, "Whenever you get a Mithril Dragon task, it\\nwill be a bigger task."),
        SPIRITUAL_FERVOUR(100, 1050, "Whenever you get a Spiritual Creature\\ntask, it will be a bigger task."),
        BIRDS_OF_A_FEATHER(100, 1038, "Whenever you get an Avainsie task\\nit will be a bigger task."),
        GREATER_CHALLENGE(100, 1051, "Whenever you get a Greater Demon task\\nit will be a bigger task."),
        ITS_DARK_IN_HERE(100, 1052, "Whenever you get a Black Demon task, it\\nwill be a bigger task."),
        BLEED_ME_DRY(75, 1053, "Whenever you get a Bloodveld task, it will\\nbe a bigger task."),
        SMELL_YA_LATER(100, 1054, "Whenever you get an Aberrant Spectre\\ntask, it will be a bigger task."),
        HORRORIFIC(100, 1055, "Whenever you get a Cave Horror task, it\\nwill be a bigger task."),
        TO_DUST_YOU_SHALL_RETURN(100, 1056, "Whenever you get a Dust Devil task, it will\\nbe a bigger task."),
        WYVER_NOTHER_ONE(100, 1057, "Whenever you get a Skeletal Wyvern task, \\nit will be a bigger task."),
        GET_SMASHED(100, 1029, "Whenever you get a Gargoyle task, it will\\nbe a bigger task."),
        NECHS_PLEASE(100, 1058, "Whenever you get a Nechryael task, it will\\nbe a bigger task."),
        AUGMENT_MY_ABBIES(100, 1059, "Whenever you get an Abyssal Demon task,\\nit will be a bigger task."),
        KRACK_ON(100, 1060, "Whenever you get a Cave Kraken task, it\\nwill be a bigger task.")
        ;

        private final int points;

        private final int resourceId;

        private final String text;

        Extension(int points, int resourceId, String text) {
            this.points = points;
            this.resourceId = resourceId;
            this.text = text;
        }
    }
}
