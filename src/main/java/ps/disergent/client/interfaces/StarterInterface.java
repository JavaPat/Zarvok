package ps.disergent.client.interfaces;

import ps.disergent.client.Client;
import ps.disergent.client.Sprite;
import ps.disergent.client.TextDrawingArea;

public final class StarterInterface extends Interface {

	enum ModeButton {
		REGULAR(new Button("1009", "Regular mode")),
		PK(new Button("m_18", "PK mode")),
		IRONMAN(new Button("m_0", "Ironman mode")),
		HARDCORE_IRONMAN(new Button("m_1", "Hardcore Ironman mode")),
		ULTIMATE_IRONMAN(new Button("m_13", "Ultimate Ironman mode")),
		KOTS_IRONMAN(new Button("m_26", "KOTS Ironman mode"));

		private final Button button;

		ModeButton(Button button) {
			this.button = button;
		}
	}

	@Override
	public void load(TextDrawingArea[] fonts) {
		Widget rsi = Widget.addTabInterface(34000);
		rsi.totalChildren(16);

		Sprite background = Client.getSprite(1253);
		int centerX = Client.instance.screenAreaWidth - background.myWidth >> 1;
		int centerY = Client.instance.screenAreaHeight - background.myHeight >> 1;

		String text = "Character creation";
		int width = fonts[2].getTextWidth(text);

		Sprite regularCrown = Client.getSprite(ModeButton.REGULAR.button.icon).copy();
		regularCrown.drawOffsetY = -4;
		

		Sprite pkCrown = Client.getSprite(ModeButton.PK.button.icon).copy();
		pkCrown.drawOffsetY = -3;

		Sprite ironCrown = Client.getSprite(ModeButton.IRONMAN.button.icon).copy();
		ironCrown.drawOffsetY = -3;

		Sprite hciCrown = Client.getSprite(ModeButton.HARDCORE_IRONMAN.button.icon).copy();
		hciCrown.drawOffsetY = -3;

		Sprite uimCrown = Client.getSprite(ModeButton.ULTIMATE_IRONMAN.button.icon).copy();
		uimCrown.drawOffsetY = -3;

		Sprite kotsIronmanCrown = Client.getSprite(ModeButton.KOTS_IRONMAN.button.icon).copy();
		kotsIronmanCrown.drawOffsetY = -3;
		
		int child = 0;
		int start = 34001;
		addSprite(start, 1253);
		rsi.child(child++, start++, centerX, centerY); // Background

		Widget.addText(start, text, fonts, 2, 0xff9040);
		rsi.child(child++, start++, centerX + ((background.myWidth - width) / 2) + 105, 19); // Title text

		addSprite(start, 808);
		rsi.child(child++, start++, centerX + 20, 65); // Spacer

		Widget.addText(start, "Player Game Mode", fonts, 2, 0xff9040);
		rsi.child(child++, start++, centerX + 60, 40-20); // Experience restriction text

		Widget.addText(start, "Experience Mode", fonts, 2, 0xff9040);
		rsi.child(child++, start++, centerX + 60, 175 + 3-16); // Experience restriction text

		// ..
		Widget.addHoverButton(start, 1255, 1255, 126, 41, "Confirm", -1, 34027, 1);
		rsi.child(child++, start++, centerX + 288+30, 294-50); // Confirm button

		Widget.addHoveredButton(start, 1254, 1254, 126, 41, 34028);
		rsi.child(child++, start++, centerX + 288+30, 294-50); // Confirm hover

		Widget.addText(start, "Confirm", fonts, 2, 0xff9040);
		rsi.child(child++, start++, centerX + 310+58, 302-45); // Confirm text
		// ..

		Widget.darken(start, 221, 65, 0x000000, (byte) 48);
		rsi.child(child++, start++, centerX + 9, 66); // Darkened scroll pane

		Widget.darken(start, 221, 101, 0x000000, (byte) 48);
		rsi.child(child++, start++, centerX + 10, 209); // Darkened scroll pane

		rsi.child(child++, 34110, centerX -22, 67); // Scroll
		rsi.child(child++, 34210, centerX -22, 210); // Scroll

		addSprite(start, 808);
		rsi.child(child++, start++, centerX + 20, 208); // Spacer

		Widget.addDropMenu(start, 140, 20,0xff9040, fonts[1],
		 new InterfaceMenuItem("x200 - Default"),
		 new InterfaceMenuItem("x20 - Legend")
			// new InterfaceMenuItem("x10 - Extreme"),
			//	 new InterfaceMenuItem("x5 - Supreme"),
		);
		rsi.child(child++, start++, centerX + 55, 188); // Experience drop down selection

		start += 500;
		Widget.addDropMenu(start, 140, 20,0xff9040, fonts[1],
		 new InterfaceMenuItem(regularCrown, "Regular mode"),
	
		 new InterfaceMenuItem(ironCrown, "Ironman"),
		 new InterfaceMenuItem(hciCrown, "Hardcore Ironman"),
		 new InterfaceMenuItem(uimCrown, "Ultimate Ironman")
		 //new InterfaceMenuItem(pkCrown, "PK mode"),
		// new InterfaceMenuItem(kotsIronmanCrown, "KOTS Ironman")
		);
		rsi.child(child++, start++, centerX + 55, 45); // Game mode drop down selection

		Widget container = Widget.addInterface(34100);
		Widget.addToItemGroup(container, 6, 5, 2, 3, false, null, null, null);
		rsi.child(child++, 34100, centerX + 265, 50); // Item container

		Widget scrollrsi = Widget.addTabInterface(34110);
		scrollrsi.contentType = 0;
		scrollrsi.width = 240;
		scrollrsi.height = 68;
		scrollrsi.scrollPosition = 0;
		scrollrsi.scrollMax = 200;
		int x = 35, y = 1;
		int numLines = 100;
		scrollrsi.totalChildren(numLines);
		for (int i = 0; i < numLines; i++) {
			Widget.addText(34111 + i, "", fonts, 0, 0xff9933);
			scrollrsi.child(i, 34111 + i, x, y);
			y += 10;
		}

		scrollrsi = Widget.addTabInterface(34210);
		scrollrsi.contentType = 0;
		scrollrsi.width = 240;
		scrollrsi.height = 97;
		scrollrsi.scrollPosition = 0;
		scrollrsi.scrollMax = 200;
		scrollrsi.totalChildren(numLines);
		y = 1;
		for (int i = 0; i < numLines; i++) {
			Widget.addText(34211 + i, "", fonts, 0, 0xff9933);
			scrollrsi.child(i, 34211 + i, x, y);
			y += 10;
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


	private static final class Button {
		final String icon;

		final String text;

		public Button(String icon, String text) {
			this.icon = icon;
			this.text = text;
		}
	}

}
