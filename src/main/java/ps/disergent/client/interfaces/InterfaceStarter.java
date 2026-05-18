package ps.disergent.client.interfaces;

import ps.disergent.client.TextDrawingArea;

public class InterfaceStarter extends Interface {

	public static final int STARTING_POINT = 26050;

	public static final int NORMAL_MODE = STARTING_POINT + 10;
	public static final int IRONMAN_MODE = STARTING_POINT + 11;
	public static final int HARDCORE_MODE = STARTING_POINT + 12;

	public static final int REGULAR_EXP = STARTING_POINT + 20;
	public static final int ROGUE_EXP = STARTING_POINT + 21;
	public static final int REALISM_EXP = STARTING_POINT + 22;

	public static final int CONFIRM = STARTING_POINT + 40;

	public static final int DETAILS_TITLE = STARTING_POINT + 60;
	public static final int DETAILS_TEXT_START = STARTING_POINT + 61;

	public static final int SELECTED_MODE_TEXT = STARTING_POINT + 80;
	public static final int SELECTED_EXP_TEXT = STARTING_POINT + 81;

	public static final int STARTER_ITEMS = STARTING_POINT + 100;

	@Override
	public void load(TextDrawingArea[] fonts) {

		Widget inter = Widget.addInterface(STARTING_POINT);

		Widget.addTransparentSpriteWSpriteLoader(STARTING_POINT + 1, 7739, 250);

		Widget.addText(STARTING_POINT + 2, "Account Creation", fonts, 2, ColorConstants.RS_ORANGE, true, true);

		Widget.addText(STARTING_POINT + 3, "Game Mode:", fonts, 2, ColorConstants.RS_ORANGE, false, true);
		Widget.addText(STARTING_POINT + 4, "Experience Mode:", fonts, 2, ColorConstants.RS_ORANGE, false, true);
		Widget.addText(STARTING_POINT + 5, "Mode Details:", fonts, 2, ColorConstants.RS_ORANGE, true, true);
		Widget.addText(STARTING_POINT + 6, "Starter Items", fonts, 2, ColorConstants.RS_ORANGE, true, true);

		// Game mode buttons
		Widget.addButtonWSpriteLoader(NORMAL_MODE, 1405, "Select Normal", 161, 32);
		Widget.addText(STARTING_POINT + 200, "@gre@+ Normal", fonts, 1, 0xFFFFFF, false, true);

		Widget.addButtonWSpriteLoader(IRONMAN_MODE, 1405, "Select Ironman", 161, 32);
		Widget.addText(STARTING_POINT + 201, "@whi@- Ironman", fonts, 1, 0xFFFFFF, false, true);

		Widget.addButtonWSpriteLoader(HARDCORE_MODE, 1405, "Select Hardcore Ironman", 161, 32);
		Widget.addText(STARTING_POINT + 202, "@whi@- Hardcore Ironman", fonts, 1, 0xFFFFFF, false, true);

		// Experience buttons
		Widget.addButtonWSpriteLoader(REGULAR_EXP, 1405, "Select Regular", 161, 32);
		Widget.addText(STARTING_POINT + 210, "@gre@+ Regular @gre@(x20)", fonts, 1, 0xFFFFFF, false, true);

		Widget.addButtonWSpriteLoader(ROGUE_EXP, 1405, "Select Rogue", 161, 32);
		Widget.addText(STARTING_POINT + 211, "@whi@- Rogue @gre@(x5)", fonts, 1, 0xFFFFFF, false, true);

		Widget.addButtonWSpriteLoader(REALISM_EXP, 1405, "Select Realism", 161, 32);
		Widget.addText(STARTING_POINT + 212, "@whi@- Realism @gre@(x1)", fonts, 1, 0xFFFFFF, false, true);

		// Details
		Widget.addText(DETAILS_TITLE, "Normal Mode", fonts, 2, ColorConstants.RS_ORANGE, true, true);

		String[] lines = {
				"The standard game mode.",
				"No restrictions.",
				"Can trade other players.",
				"Can use shops freely.",
				"Good for normal gameplay.",
				"",
				"",
				"Choose both a game mode",
				"and experience mode.",
				"",
				"",
				"",
				""
		};

		for (int i = 0; i < lines.length; i++) {
			Widget.addText(DETAILS_TEXT_START + i, lines[i], fonts, 0, 0xFFFFFF, true, true);
		}

		Widget.addText(SELECTED_MODE_TEXT, "Game Mode: @gre@Normal", fonts, 0, 0xFFFFFF, true, true);
		Widget.addText(SELECTED_EXP_TEXT, "Experience: @gre@Regular x10", fonts, 0, 0xFFFFFF, true, true);

		// Starter items grid
		Widget.addToItemGroup(STARTER_ITEMS, 4, 6, 2, 6, false);

		Widget.addText(STARTING_POINT + 300, "", fonts, 0, ColorConstants.RS_ORANGE, true, true);
		Widget.addText(STARTING_POINT + 301, "", fonts, 2, ColorConstants.RS_ORANGE, true, true);

		Widget.addButtonWSpriteLoader(CONFIRM, 879, "Create Account", 111, 42);
		Widget.addText(STARTING_POINT + 302, "Create", fonts, 2, ColorConstants.RS_ORANGE, true, true);
		Widget.addText(STARTING_POINT + 303, "Account!", fonts, 2, ColorConstants.RS_ORANGE, true, true);

		inter.setChildren(40);

		int child = 0;

		inter.child(child++, STARTING_POINT + 1, 5, 20);
		inter.child(child++, STARTING_POINT + 2, 255, 9+20);

		inter.child(child++, STARTING_POINT + 3, 18, 40+18);
		inter.child(child++, STARTING_POINT + 4, 18, 160+18+10);
		inter.child(child++, STARTING_POINT + 5, 260, 40+18);
		inter.child(child++, STARTING_POINT + 6, 425, 40+18);

		inter.child(child++, NORMAL_MODE, 15, 62+20-3);
		inter.child(child++, STARTING_POINT + 200, 35, 65+20-3);

		inter.child(child++, IRONMAN_MODE, 15, 84+40-9-3);
		inter.child(child++, STARTING_POINT + 201, 35, 87+40-9-3);

		inter.child(child++, HARDCORE_MODE, 15, 106+60-18-3);
		inter.child(child++, STARTING_POINT + 202, 35, 109+60-18-3);

		inter.child(child++, REGULAR_EXP, 15, 182+30);
		inter.child(child++, STARTING_POINT + 210, 35, 185+30);

		inter.child(child++, ROGUE_EXP, 15, 204+20+30-9);
		inter.child(child++, STARTING_POINT + 211, 35, 207+20+30-9);

		inter.child(child++, REALISM_EXP, 15, 226+20+20+30-18);
		inter.child(child++, STARTING_POINT + 212, 35, 229+20+20+30-18);

		inter.child(child++, DETAILS_TITLE, 260, 64+20);

		for (int i = 0; i < lines.length; i++) {
			inter.child(child++, DETAILS_TEXT_START + i, 260, 86+15 + (i * 13));
		}

		inter.child(child++, SELECTED_MODE_TEXT, 260, 250+25);
		inter.child(child++, SELECTED_EXP_TEXT, 260, 264+25);

		inter.child(child++, STARTER_ITEMS, 365, 66+8);

		inter.child(child++, STARTING_POINT + 300, 425, 255+10);
		inter.child(child++, STARTING_POINT + 301, 425, 272);

		inter.child(child++, CONFIRM, 372, 268);
		inter.child(child++, STARTING_POINT + 302, 400+25, 282);
		inter.child(child++, STARTING_POINT + 303, 400+25, 282+10);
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