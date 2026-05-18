package ps.disergent.client.interfaces;

import ps.disergent.client.TextDrawingArea;

public class InterfaceSlayerProgression3 extends Interface {

	@Override
	public void load(TextDrawingArea[] fonts) {
		// TODO Auto-generated method stub

		// TODO Auto-generated method stub

		final int STARTING_POINT = 29_100;
		Widget inter = Widget.addInterface(STARTING_POINT);
		Widget.addTransparentSpriteWSpriteLoader(STARTING_POINT + 1, 59006, 210);
		Widget.addButtonWSpriteLoader(STARTING_POINT + 25, 60061,  "BACK", 34, 33);
		addClickableText(STARTING_POINT + 26, "Back book @yel@(2)", "BACK", fonts, 0, ColorConstants.SKYBLUE1, true, true, 50, 10);
	Widget.addButtonWSpriteLoader(STARTING_POINT + 27, 60061,  "NEXT", 34, 33);
	addClickableText(STARTING_POINT + 28, "Next book @red@(4)", "NEXT", fonts, 0, ColorConstants.SKYBLUE1, true, true, 50, 10);

		Widget.addText(STARTING_POINT + 2, "Slayer Minigame: Adventure Trail @or2@(3)", fonts, 2, ColorConstants.SKYBLUE1, false, false);

	
		
		Widget.addButtonWSpriteLoader(STARTING_POINT + 3, 60034, "Teleport-to jelly", 34, 33);
		addClickableText(STARTING_POINT + 4, "25) Spirit jelly", "Teleport", fonts, 1, 0xFE972F, false, true, 50, 10);
		Widget.addButtonWSpriteLoader(STARTING_POINT + 5, 60035,  "Teleport-to Ibis", 34, 33);
		addClickableText(STARTING_POINT + 6, "26) Spirit Ibis", "Teleport", fonts, 1, 0xFE972F, false, true, 50, 10);

		
		
		Widget.addButtonWSpriteLoader(STARTING_POINT + 7, 60036,  "Teleport-to steel minotaur", 34, 33);
		addClickableText(STARTING_POINT + 8, "27) Steel minotaur", "Teleport", fonts, 1, 0xFE972F, false, true, 50, 20);

		Widget.addButtonWSpriteLoader(STARTING_POINT + 9, 60037,  "Teleport-to graahk", 34, 33);
		addClickableText(STARTING_POINT + 10, "28) Graahk", "Teleport", fonts, 1, 0xFE972F, false, true, 50, 10);

		Widget.addButtonWSpriteLoader(STARTING_POINT + 11, 60038,  "Teleport-to kyatt", 34, 33);
		addClickableText(STARTING_POINT + 12, "29) Kyatt", "Teleport", fonts, 1, 0xFE972F, false, true, 50, 10);
		Widget.addButtonWSpriteLoader(STARTING_POINT + 13, 60039,  "Teleport-to larupia", 34, 33);
		addClickableText(STARTING_POINT + 14, "30) Larupia", "Teleport", fonts, 1, 0xFE972F, false, true, 50, 10);
		Widget.addButtonWSpriteLoader(STARTING_POINT + 15, 60040,  "Teleport-to smoke devil", 34, 33);
		addClickableText(STARTING_POINT + 16, "31) Smoke devil", "Teleport", fonts, 1, 0xFE972F, false, true, 50, 10);
		Widget.addButtonWSpriteLoader(STARTING_POINT + 17, 60041,  "Teleport-to toad", 34, 33);
		addClickableText(STARTING_POINT + 18, "32) Toad", "Teleport", fonts, 1, 0xFE972F, false, true, 60, 20);
		Widget.addButtonWSpriteLoader(STARTING_POINT + 19, 60042,  "Teleport-to mithril minotaur", 34, 33);
		addClickableText(STARTING_POINT + 20, "33) Mithril minotaur", "Teleport", fonts, 1, 0xFE972F, false, true, 50, 10);
		Widget.addButtonWSpriteLoader(STARTING_POINT + 21, 60043,  "Teleport-to war tortoise", 34, 33);
		addClickableText(STARTING_POINT + 22, "34) War tortoise", "Teleport", fonts, 1, 0xFE972F, false, true, 50, 10);
		Widget.addButtonWSpriteLoader(STARTING_POINT + 23, 60044,  "Teleport-to arctic bear", 34, 33);
		addClickableText(STARTING_POINT + 24, "35) Arctic bear", "Teleport", fonts, 1, 0xFE972F, false, true, 50, 10);
		Widget.addButtonWSpriteLoader(STARTING_POINT + 41, 60045,  "Teleport-to obsidian golem", 34, 33);
		addClickableText(STARTING_POINT + 42, "36) Obsidian golem", "Teleport", fonts, 1, 0xFE972F, false, true, 50, 10);
	
		Widget.addTransparentSpriteWSpriteLoader(STARTING_POINT + 29, 60034, 150);
		Widget.addTransparentSpriteWSpriteLoader(STARTING_POINT + 30, 60035, 150);
		Widget.addTransparentSpriteWSpriteLoader(STARTING_POINT + 31, 60036, 150);
		Widget.addTransparentSpriteWSpriteLoader(STARTING_POINT + 32, 60037, 150);
		Widget.addTransparentSpriteWSpriteLoader(STARTING_POINT + 33, 60038, 150);
		Widget.addTransparentSpriteWSpriteLoader(STARTING_POINT + 34, 60039, 150);
		Widget.addTransparentSpriteWSpriteLoader(STARTING_POINT + 35, 60040, 150);
		Widget.addTransparentSpriteWSpriteLoader(STARTING_POINT + 36, 60041, 150);
		Widget.addTransparentSpriteWSpriteLoader(STARTING_POINT + 37, 60042, 150);
		Widget.addTransparentSpriteWSpriteLoader(STARTING_POINT + 38, 60043, 150);
		Widget.addTransparentSpriteWSpriteLoader(STARTING_POINT + 39, 60044, 150);
		Widget.addTransparentSpriteWSpriteLoader(STARTING_POINT + 40, 60045, 150);
		
		
		
		inter.setChildren(42);
		inter.child(0, STARTING_POINT + 1, 10, 20);
	
		inter.child(1, STARTING_POINT + 2, 150, 30);
		inter.child(2, STARTING_POINT + 29, 315, 80-10+3-12);//sprite
		inter.child(3, STARTING_POINT + 3, 75, 265);//sprite / NPC JELLY
		
		inter.child(4, STARTING_POINT + 4,  345, 80-10+3);//t
		inter.child(5, STARTING_POINT + 30,  315, 100-10+3-12);//sprite
		inter.child(6, STARTING_POINT + 5, 80,200);//sprite  / NPC IBIS
		inter.child(7, STARTING_POINT + 6,  345, 100-10+3);//t
		inter.child(8, STARTING_POINT + 31, 315, 120-10+3-12);//sprite
		inter.child(9, STARTING_POINT + 7, 162, 265);//sprite / NPC STEEL MINOTAUR
		inter.child(10, STARTING_POINT + 8, 345, 120-10+3);//t
		inter.child(11, STARTING_POINT + 32, 315, 140-10+3-12);//sprite
		inter.child(12, STARTING_POINT + 9, 197,195);//sprite / NPC GRAAHK
		inter.child(13, STARTING_POINT + 10, 345, 140-10+3);//t
		inter.child(14, STARTING_POINT + 33,  315, 160-10+3-12);//sprite
		inter.child(15, STARTING_POINT + 11, 230, 215);//sprite / NPC KYATT
		inter.child(16, STARTING_POINT + 12,345, 160-10+3);//t
		inter.child(17, STARTING_POINT + 34, 315, 180-10+3-12);//sprite
		inter.child(18, STARTING_POINT + 13,250,266);//sprite / NPC LARUPIA
		inter.child(19, STARTING_POINT + 14, 345, 180-10+3);//t
		inter.child(20, STARTING_POINT + 35, 315, 200-10+3-12);//sprite
		inter.child(21, STARTING_POINT + 15, 265, 160);//sprite / NPC SMOKE DEVIL
		inter.child(22, STARTING_POINT + 16,  345, 200-10+3);//t
		inter.child(23, STARTING_POINT + 36,  315, 220-10+3-12);//sprite
		inter.child(24, STARTING_POINT + 17,250,70);//sprite / NPC TOAD
		inter.child(25, STARTING_POINT + 18, 345, 220-10+3);//t
		inter.child(26, STARTING_POINT + 37,  315, 240-10+3-12);//sprite
		inter.child(27, STARTING_POINT + 19, 90, 70);//sprite / NPC MITHRIL MINOTAUR
		inter.child(28, STARTING_POINT + 20, 345, 240-10+3);//t
		inter.child(29, STARTING_POINT + 38, 315, 260-10+3-12);//sprite
		inter.child(30, STARTING_POINT + 21,60,108);//sprite / NPC WAR TORTOISE
		inter.child(31, STARTING_POINT + 22, 345, 260-10+3);//t
		inter.child(32, STARTING_POINT + 39,  315, 280-10+3-12	);//sprite
		inter.child(33, STARTING_POINT + 23, 177, 60);//sprite / NPC ARCTIC BEAR
		inter.child(34, STARTING_POINT + 24, 345, 280-10+3);//t
		inter.child(35, STARTING_POINT + 40,  315, 300-10+3-12);//sprite
		inter.child(36, STARTING_POINT + 41, 155, 160);//sprite / NPC OBSIDIAN GOLEM
		inter.child(37, STARTING_POINT + 42, 345, 300-10+3);//t
	
		inter.child(38, STARTING_POINT + 25,20, 270-243);//BACAK
		inter.child(39, STARTING_POINT + 26, 20+7, 273-243);//BACK text
		inter.child(40, STARTING_POINT + 27, 425, 270-243);//NEXT
		inter.child(41, STARTING_POINT + 28, 432,273-243);//NEXT text
	
	}

	@Override
	public boolean button(int button) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public boolean configPacketReceived(int config, int value) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public boolean configButtonClicked(int config, int value) {
		// TODO Auto-generated method stub
		return false;
	}

}
