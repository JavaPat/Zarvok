package ps.disergent.client.interfaces;

import ps.disergent.client.TextDrawingArea;

public class InterfaceSlayerProgression1 extends Interface {

	@Override
	public void load(TextDrawingArea[] fonts) {
		// TODO Auto-generated method stub

		final int STARTING_POINT = 29_000;
		Widget inter = Widget.addInterface(STARTING_POINT);
		Widget.addTransparentSpriteWSpriteLoader(STARTING_POINT + 1, 59004, 210);
		Widget.addText(STARTING_POINT + 25, "<img=46>Slayer Map Legend", fonts, 2, ColorConstants.SKYBLUE1, true, false);
		addClickableText(STARTING_POINT + 26, "", "null", fonts, 2, 0xFE972F, true, true, 50, 10);
	Widget.addButtonWSpriteLoader(STARTING_POINT + 27, 60061,  "NEXT", 34, 33);
	addClickableText(STARTING_POINT + 28, "Next book @yel@(2)", "NEXT", fonts, 0, ColorConstants.SKYBLUE1, true, true, 50, 10);

		Widget.addText(STARTING_POINT + 2, "<img=220>Slayer Minigame: Adventure Trail @whi@(1)", fonts, 2, ColorConstants.SKYBLUE1, false, true);

	
		
		Widget.addButtonWSpriteLoader(STARTING_POINT + 3, 60010, "Teleport-to Wolf", 34, 33);
		addClickableText(STARTING_POINT + 4, "1) Wolf", "Teleport", fonts, 1, 0xFE972F, false, true, 50, 10);
		Widget.addButtonWSpriteLoader(STARTING_POINT + 5, 60011,  "Teleport-to Dreadfowl", 34, 33);
		addClickableText(STARTING_POINT + 6, "2) Dreadfowl", "Teleport", fonts, 1, 0xFE972F, false, true, 50, 10);

		
		
		Widget.addButtonWSpriteLoader(STARTING_POINT + 7, 60012,  "Teleport-to Spirit spider", 34, 33);
		addClickableText(STARTING_POINT + 8, "3) Spirit spider", "Teleport", fonts, 1, 0xFE972F, false, true, 50, 10);

		Widget.addButtonWSpriteLoader(STARTING_POINT + 9, 60013,  "Teleport-to Thorny snail", 34, 33);
		addClickableText(STARTING_POINT + 10, "4) Thorny snail", "Teleport", fonts, 1, 0xFE972F, false, true, 50, 10);

		Widget.addButtonWSpriteLoader(STARTING_POINT + 11, 60014,  "Teleport-to Granite crab", 34, 33);
		addClickableText(STARTING_POINT + 12, "5) Granite crab", "Teleport", fonts, 1, 0xFE972F, false, true, 50, 10);
		Widget.addButtonWSpriteLoader(STARTING_POINT + 13, 60015,  "Teleport-to Mosquito", 34, 33);
		addClickableText(STARTING_POINT + 14, "6) Mosquito", "Teleport", fonts, 1, 0xFE972F, false, true, 50, 10);
		Widget.addButtonWSpriteLoader(STARTING_POINT + 15, 60016,  "Teleport-to Desert wyrm", 34, 33);
		addClickableText(STARTING_POINT + 16, "7) Desert wyrm", "Teleport", fonts, 1, 0xFE972F, false, true, 50, 10);
		Widget.addButtonWSpriteLoader(STARTING_POINT + 17, 60017,  "Teleport-to Scorpian", 34, 33);
		addClickableText(STARTING_POINT + 18, "8) Scorpian", "Teleport", fonts, 1, 0xFE972F, false, true, 50, 10);
		Widget.addButtonWSpriteLoader(STARTING_POINT + 19, 60018,  "Teleport-to Tz-kh", 34, 33);
		addClickableText(STARTING_POINT + 20, "9) Tz-kih", "Teleport", fonts, 1, 0xFE972F, false, true, 50, 10);
		Widget.addButtonWSpriteLoader(STARTING_POINT + 21, 60019,  "Teleport-to Albino rat", 34, 33);
		addClickableText(STARTING_POINT + 22, "10) Albion rat", "Teleport", fonts, 1, 0xFE972F, false, true, 50, 10);
		Widget.addButtonWSpriteLoader(STARTING_POINT + 23, 60020,  "Teleport-to Kalphite", 34, 33);
		addClickableText(STARTING_POINT + 24, "11) Kalphite", "Teleport", fonts, 1, 0xFE972F, false, true, 50, 10);
		Widget.addTransparentSpriteWSpriteLoader(STARTING_POINT + 29, 60010, 150);
		Widget.addTransparentSpriteWSpriteLoader(STARTING_POINT + 30, 60011, 150);
		Widget.addTransparentSpriteWSpriteLoader(STARTING_POINT + 31, 60012, 150);
		Widget.addTransparentSpriteWSpriteLoader(STARTING_POINT + 32, 60013, 150);
		Widget.addTransparentSpriteWSpriteLoader(STARTING_POINT + 33, 60014, 150);
		Widget.addTransparentSpriteWSpriteLoader(STARTING_POINT + 34, 60015, 150);
		Widget.addTransparentSpriteWSpriteLoader(STARTING_POINT + 35, 60016, 150);
		Widget.addTransparentSpriteWSpriteLoader(STARTING_POINT + 36, 60017, 150);
		Widget.addTransparentSpriteWSpriteLoader(STARTING_POINT + 37, 60018, 150);
		Widget.addTransparentSpriteWSpriteLoader(STARTING_POINT + 38, 60019, 150);
		Widget.addTransparentSpriteWSpriteLoader(STARTING_POINT + 39, 60020, 150);

		
		
		inter.setChildren(39);
		inter.child(0, STARTING_POINT + 1, 10, 20);
	
		inter.child(1, STARTING_POINT + 2, 150, 30);
		inter.child(2, STARTING_POINT + 29, 295+20, 80-12);//sprite
		inter.child(3, STARTING_POINT + 3, 65, 145);//sprite tele wolf
		
		inter.child(4, STARTING_POINT + 4,  325+20, 80);//t
		inter.child(5, STARTING_POINT + 30, 295+20,100-12);//sprite
		inter.child(6, STARTING_POINT + 5, 123,165);//sprite tele dread
		inter.child(7, STARTING_POINT + 6, 325+20,100);//t
		inter.child(8, STARTING_POINT + 31,295+20, 120-12);//sprite
		inter.child(9, STARTING_POINT + 7, 105, 90);//sprite tele spider
		inter.child(10, STARTING_POINT + 8, 325+20, 120);//t
		inter.child(11, STARTING_POINT + 32, 295+20, 140-12);//sprite
		inter.child(12, STARTING_POINT + 9, 65, 220);//sprite tele thorny
		inter.child(13, STARTING_POINT + 10, 325+20, 140);//t
		inter.child(14, STARTING_POINT + 33, 295+20, 160-12);//sprite
		inter.child(15, STARTING_POINT + 11, 80, 275);//sprite tele granite crab
		inter.child(16, STARTING_POINT + 12, 325+20, 160);//t
		inter.child(17, STARTING_POINT + 34, 295+20,180-12);//sprite
		inter.child(18, STARTING_POINT + 13,140,235);//sprite tele mosquito
		inter.child(19, STARTING_POINT + 14, 325+20, 180);//t
		inter.child(20, STARTING_POINT + 35,295+20, 200-12);//sprite
		inter.child(21, STARTING_POINT + 15, 180, 160);//sprite tele deert wyrm
		inter.child(22, STARTING_POINT + 16,  325+20, 200);//t
		inter.child(23, STARTING_POINT + 36, 295+20,220-12);//sprite
		inter.child(24, STARTING_POINT + 17,195,90);//sprite tele scorpian
		inter.child(25, STARTING_POINT + 18,325+20,220);//t
		inter.child(26, STARTING_POINT + 37, 295+20, 240-12);//sprite
		inter.child(27, STARTING_POINT + 19, 260, 80);//sprite tele tz kih
		inter.child(28, STARTING_POINT + 20, 325+20, 240);//t
		inter.child(29, STARTING_POINT + 38, 295+20,260-12);//sprite
		inter.child(30, STARTING_POINT + 21,200,260);//sprite tele albion rat
		inter.child(31, STARTING_POINT + 22, 325+20,260);//t
		inter.child(32, STARTING_POINT + 39,  295+20, 280-12	);//sprite
		inter.child(33, STARTING_POINT + 23, 250, 155);//sprit telee kalphite
		inter.child(34, STARTING_POINT + 24, 325+20, 280);//t
		inter.child(35, STARTING_POINT + 25,370, 60);//BACAK
		inter.child(36, STARTING_POINT + 26, 20+7, 132+3);//BACK text
		inter.child(37, STARTING_POINT + 27, 425, 270-243);//NEXT
		inter.child(38, STARTING_POINT + 28, 432, 273-243);//NEXT text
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
