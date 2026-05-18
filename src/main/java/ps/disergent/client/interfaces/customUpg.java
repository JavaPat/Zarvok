package ps.disergent.client.interfaces;

import ps.disergent.client.TextDrawingArea;

public class customUpg extends Interface {

	@Override
	public void load(TextDrawingArea[] fonts) {
        final int STARTING_POINT = 21300;
        Widget inter = Widget.addInterface(STARTING_POINT);
        Widget.addSpriteLoader(STARTING_POINT + 1, 1570);
        Widget.addHoverButtonWSpriteLoader(STARTING_POINT + 2, 1571, 127, 34, "Upgrade", -1, STARTING_POINT + 3, 1);
        Widget.addHoveredImageWSpriteLoader(STARTING_POINT + 3, 1572, 127, 34, STARTING_POINT + 4);
        Widget.addText(STARTING_POINT + 5, "craft now!	", fonts, 2, ColorConstants.ORANGE);
        Widget.addToItemGroup(STARTING_POINT + 6, 1, 1, 1, 1, true, new String[]{null, null, null, null, null});
        Widget.addText(STARTING_POINT + 7, "", fonts, 2, ColorConstants.ORANGE);
        Widget.addText(STARTING_POINT + 8, "required items to craft", fonts, 2, ColorConstants.ORANGE);
        Widget.addText(STARTING_POINT + 9, "product", fonts, 2, ColorConstants.ORANGE);
        Widget.addToItemGroup(STARTING_POINT + 10, 4, 4, 7, 7, true, new String[]{null, null, null, null, null});
        Widget.addCloseButtonSmall(STARTING_POINT + 11, STARTING_POINT + 12, STARTING_POINT + 13);
        Widget.addText(STARTING_POINT + 14, "Upgrading", fonts, 2, ColorConstants.ORANGE);
        Widget.addText(STARTING_POINT + 15, "Select the item", fonts, 2, ColorConstants.ORANGE);
        Widget.addText(STARTING_POINT + 16, "must be in @red@inventory", fonts, 0, ColorConstants.SNOW_WHITE);
        Widget.addText(STARTING_POINT + 17, "Success rate: @gre@100%", fonts, 0, ColorConstants.SNOW_WHITE);
        inter.totalChildren(16);
        inter.child(0, STARTING_POINT + 1, 40, 10);
        inter.child(1, STARTING_POINT + 2, 280-10, 273);
        inter.child(2, STARTING_POINT + 3, 280-10, 273);
        inter.child(3, STARTING_POINT + 5, 319-20, 282);
        inter.child(4, STARTING_POINT + 6, 285+30, 215	);
        inter.child(5, STARTING_POINT + 20, 0+30, 85);
        inter.child(6, STARTING_POINT + 7, 40+30, 20);
        inter.child(7, STARTING_POINT + 8, 230-10+30, 56-6);
        inter.child(8, STARTING_POINT + 9, 300, 184);
        inter.child(9, STARTING_POINT + 10, 228+30, 74);
		inter.child(10, STARTING_POINT + 11, 465+30, 19);
		inter.child(11, STARTING_POINT + 12, 465+30, 19);
		inter.child(12, STARTING_POINT + 14, 150+30, 20);
		inter.child(13, STARTING_POINT + 15, 20+15+30, 35+10);
		inter.child(14, STARTING_POINT + 16, 27+30, 43+13+7);
		inter.child(15, STARTING_POINT + 17, 222+30,23);
		Widget scroll = Widget.addInterface(STARTING_POINT + 20);
      //  Widget.scroll = Widget(STARTING_POINT + 20);
        scroll.width = 155;
        scroll.height = 232;
        scroll.scrollMax = 500;

        scroll.totalChildren(1);
        scroll.child(0, STARTING_POINT + 21, 35, 0);
        Widget.addToItemGroup(STARTING_POINT + 21, 3, 10, 7, 7, true, new String[]{"Select", null, null, null, null});

    //    addToItemGroup(STARTING_POINT + 21, 4, 3, 5, 7, true, new String[]{"Select", null, null, null, null});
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


