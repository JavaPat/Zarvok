package ps.disergent.client.interfaces;

import ps.disergent.client.TextDrawingArea;

public class InterfaceSlayerProgression2 extends Interface {

	@Override
	public void load(TextDrawingArea[] fonts) {
		// TODO Auto-generated method stub

		// TODO Auto-generated method stub

		final int STARTING_POINT = 29_050;
		Widget inter = Widget.addInterface(STARTING_POINT);
		Widget.addTransparentSpriteWSpriteLoader(STARTING_POINT + 1, 59005, 210);
		Widget.addButtonWSpriteLoader(STARTING_POINT + 25, 60061,  "BACK", 34, 33);
		addClickableText(STARTING_POINT + 26, "Back book @whi@(1)", "BACK", fonts, 0, ColorConstants.SKYBLUE1, true, true, 50, 10);
	Widget.addButtonWSpriteLoader(STARTING_POINT + 27, 60061,  "NEXT", 34, 33);
	addClickableText(STARTING_POINT + 28, "Next book @or2@(3)", "NEXT", fonts, 0, ColorConstants.SKYBLUE1, true, true, 50, 10);

		Widget.addText(STARTING_POINT + 2, "Slayer Minigame: Adventure Trail @yel@(2)", fonts, 2, ColorConstants.SKYBLUE1, false, false);

	
		
		Widget.addButtonWSpriteLoader(STARTING_POINT + 3, 60021, "Teleport-to compost mound", 34, 33);
		addClickableText(STARTING_POINT + 4, "12) Compost mound", "Teleport", fonts, 1, 0xFE972F, false, true, 50, 10);
		Widget.addButtonWSpriteLoader(STARTING_POINT + 5, 60022,  "Teleport-to chinchompa", 34, 33);
		addClickableText(STARTING_POINT + 6, "13) Chinchompa", "Teleport", fonts, 1, 0xFE972F, false, true, 50, 10);

		
		
		Widget.addButtonWSpriteLoader(STARTING_POINT + 7, 60023,  "Teleport-to vampire bat", 34, 33);
		addClickableText(STARTING_POINT + 8, "14) Vampire bat", "Teleport", fonts, 1, 0xFE972F, false, true, 50, 10);

		Widget.addButtonWSpriteLoader(STARTING_POINT + 9, 60024,  "Teleport-to honey badger", 34, 33);
		addClickableText(STARTING_POINT + 10, "15) Honey badger", "Teleport", fonts, 1, 0xFE972F, false, true, 50, 10);

		Widget.addButtonWSpriteLoader(STARTING_POINT + 11, 60025,  "Teleport-to beaver", 34, 33);
		addClickableText(STARTING_POINT + 12, "16) Beaver", "Teleport", fonts, 1, 0xFE972F, false, true, 50, 10);
		Widget.addButtonWSpriteLoader(STARTING_POINT + 13, 60026,  "Teleport-to bronze minotaur", 34, 33);
		addClickableText(STARTING_POINT + 14, "17) Bronze minotaur", "Teleport", fonts, 1, 0xFE972F, false, true, 50, 10);
		Widget.addButtonWSpriteLoader(STARTING_POINT + 15, 60027,  "Teleport-to bull ant", 34, 33);
		addClickableText(STARTING_POINT + 16, "18) Bull ant", "Teleport", fonts, 1, 0xFE972F, false, true, 50, 10);
		Widget.addButtonWSpriteLoader(STARTING_POINT + 17, 60028,  "Teleport-to macaw", 34, 33);
		addClickableText(STARTING_POINT + 18, "19) Macaw", "Teleport", fonts, 1, 0xFE972F, false, true, 60, 20);
		Widget.addButtonWSpriteLoader(STARTING_POINT + 19, 60029,  "Teleport-to evil tunip", 34, 33);
		addClickableText(STARTING_POINT + 20, "20) Evil turnip", "Teleport", fonts, 1, 0xFE972F, false, true, 50, 10);
		Widget.addButtonWSpriteLoader(STARTING_POINT + 21, 60030,  "Teleport-to iron minotaur", 34, 33);
		addClickableText(STARTING_POINT + 22, "21) Iron minotaur", "Teleport", fonts, 1, 0xFE972F, false, true, 50, 10);
		Widget.addButtonWSpriteLoader(STARTING_POINT + 23, 60031,  "Teleport-to pyrelord", 34, 33);
		addClickableText(STARTING_POINT + 24, "22) Pyrelord", "Teleport", fonts, 1, 0xFE972F, false, true, 50, 10);
		Widget.addButtonWSpriteLoader(STARTING_POINT + 41, 60032,  "Teleport-to magpie", 34, 33);
		addClickableText(STARTING_POINT + 42, "23) Magpie", "Teleport", fonts, 1, 0xFE972F, false, true, 50, 10);
		Widget.addButtonWSpriteLoader(STARTING_POINT + 44, 60033,  "Teleport-to terror bird", 34, 33);
		addClickableText(STARTING_POINT + 45, "24) Terror bird", "Teleport", fonts, 1, 0xFE972F, false, true, 50, 10);
	
		Widget.addTransparentSpriteWSpriteLoader(STARTING_POINT + 29, 60021, 150);
		Widget.addTransparentSpriteWSpriteLoader(STARTING_POINT + 30, 60022, 150);
		Widget.addTransparentSpriteWSpriteLoader(STARTING_POINT + 31, 60023, 150);
		Widget.addTransparentSpriteWSpriteLoader(STARTING_POINT + 32, 60024, 150);
		Widget.addTransparentSpriteWSpriteLoader(STARTING_POINT + 33, 60025, 150);
		Widget.addTransparentSpriteWSpriteLoader(STARTING_POINT + 34, 60026, 150);
		Widget.addTransparentSpriteWSpriteLoader(STARTING_POINT + 35, 60027, 150);
		Widget.addTransparentSpriteWSpriteLoader(STARTING_POINT + 36, 60028, 150);
		Widget.addTransparentSpriteWSpriteLoader(STARTING_POINT + 37, 60029, 150);
		Widget.addTransparentSpriteWSpriteLoader(STARTING_POINT + 38, 60030, 150);
		Widget.addTransparentSpriteWSpriteLoader(STARTING_POINT + 39, 60031, 150);
		Widget.addTransparentSpriteWSpriteLoader(STARTING_POINT + 40, 60032, 150);
		Widget.addTransparentSpriteWSpriteLoader(STARTING_POINT + 43, 60033, 150);
		
		
		inter.setChildren(45);
		inter.child(0, STARTING_POINT + 1, 10, 20);
	
		inter.child(1, STARTING_POINT + 2, 150, 30);
		inter.child(2, STARTING_POINT + 29, 315, 80-10+3-12);//sprite
		inter.child(3, STARTING_POINT + 3,215, 96);//sprite / NPC
		
		inter.child(4, STARTING_POINT + 4,  345, 80-10+3);//t
		inter.child(5, STARTING_POINT + 30, 315, 100-15+6-12);//sprite
		inter.child(6, STARTING_POINT + 5, 260,105);//sprite  / NPC
		inter.child(7, STARTING_POINT + 6, 345, 100-15+6);//t
		inter.child(8, STARTING_POINT + 31,315, 120-20+9-12);//sprite
		inter.child(9, STARTING_POINT + 7, 165, 85);//sprite / NPC
		inter.child(10, STARTING_POINT + 8, 345, 120-20+9);//t
		inter.child(11, STARTING_POINT + 32, 315, 140-25+12-12);//sprite
		inter.child(12, STARTING_POINT + 9, 120,120);//sprite / NPC
		inter.child(13, STARTING_POINT + 10, 345, 140-25+12);//t
		inter.child(14, STARTING_POINT + 33, 315, 160-30+15-12);//sprite
		inter.child(15, STARTING_POINT + 11, 50, 135);//sprite / NPC
		inter.child(16, STARTING_POINT + 12, 345, 160-30+15);//t
		inter.child(17, STARTING_POINT + 34, 315, 180-35+18-12);//sprite
		inter.child(18, STARTING_POINT + 13,60,80);//sprite / NPC BRONZE MINOTAUR
		inter.child(19, STARTING_POINT + 14, 345, 180-35+18);//t
		inter.child(20, STARTING_POINT + 35,315, 200-40+21-12);//sprite
		inter.child(21, STARTING_POINT + 15, 46, 225);//sprite / NPC BULL ANT
		inter.child(22, STARTING_POINT + 16, 345, 200-40+21);//t
		inter.child(23, STARTING_POINT + 36, 315, 220-45+24-12);//sprite
		inter.child(24, STARTING_POINT + 17,60,270);//sprite / NPC MACAW
		inter.child(25, STARTING_POINT + 18, 345, 220-45+24);//t
		inter.child(26, STARTING_POINT + 37, 315, 240-50+27-12);//sprite
		inter.child(27, STARTING_POINT + 19, 120, 220);//sprite / NPCEVIL TURNIP
		inter.child(28, STARTING_POINT + 20, 345, 240-50+27);//t
		inter.child(29, STARTING_POINT + 38,315, 260-55+30-12);//sprite
		inter.child(30, STARTING_POINT + 21,260,170);//sprite / NPC IRON MINUTAR
		inter.child(31, STARTING_POINT + 22, 345, 260-55+30);//t
		inter.child(32, STARTING_POINT + 39,  315, 280-60+33-12	);//sprite
		inter.child(33, STARTING_POINT + 23, 260, 270);//sprite / NPC PRYRELORD
		inter.child(34, STARTING_POINT + 24, 345, 280-60+33);//t
		inter.child(35, STARTING_POINT + 40,  315, 300-65+36-12	);//sprite
		inter.child(36, STARTING_POINT + 41, 150, 275);//sprite / NPC MAGIE
		inter.child(37, STARTING_POINT + 42, 345, 300-65+36);//t
		inter.child(38, STARTING_POINT + 43, 315, 320-70+39-12	);//sprite
		inter.child(39, STARTING_POINT + 44, 185, 165);//sprite / NPC TERRO
		inter.child(40, STARTING_POINT + 45, 345, 320-70+39);//t
		inter.child(41, STARTING_POINT + 25,20, 270-243);//BACAK
		inter.child(42, STARTING_POINT + 26, 20+7, 273-243);//BACK text
		inter.child(43, STARTING_POINT + 27, 425, 270-243);//NEXT
		inter.child(44, STARTING_POINT + 28, 432,273-243);//NEXT text
	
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
