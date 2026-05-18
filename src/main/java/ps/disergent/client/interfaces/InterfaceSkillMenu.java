package ps.disergent.client.interfaces;

import ps.disergent.client.TextDrawingArea;

public class InterfaceSkillMenu extends Interface {

	private boolean loaded = false;

	@Override
	public void load(TextDrawingArea[] fonts) {
		Widget.replaceInterface(8822);
		Widget.replaceInterface(8824);

		Widget inter = Widget.addInterface(38_997);
		addClickableText(38_998, "Button", "Ok", fonts, 1, 0xFFFFFFFF, true, true, 68, 20);
		inter.setChildren(2);
		inter.child(0, 38_996, 0, 0);
		inter.child(1, 38_998, 3, 10);

		if (!loaded) {
			Widget.get(8714).expandChildren(1);
			Widget.addSprite(38_996, Widget.unpackCacheSprite(Widget.cacheArchive2, "combatboxes", 2), 68, 20);
			loaded = true;
		}

		Widget.get(8714).child(Widget.get(8714).children.length - 1, 38_997, 422, 76);

		//RSInterface.get(8847).scrollMax = 1200;
		//RSInterface.get(8847).invDynamicScrollbar = true;
		//RSInterface.get(8847).invDefaultScrollMax = 5000;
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
