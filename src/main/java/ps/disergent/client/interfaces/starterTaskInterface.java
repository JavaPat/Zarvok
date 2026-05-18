package ps.disergent.client.interfaces;

import ps.disergent.client.TextDrawingArea;

public class starterTaskInterface extends Interface {
	@Override


	public void load(TextDrawingArea[] fonts) {
		Widget inter = Widget.addInterface(53200);

	
		Widget.addTransparentSpriteWSpriteLoader(53201, 1569, 250);

		Widget.addHoverButtonWSpriteLoader(53250, 1457, 137, 28, "Close Interface", -1, 53250, 1);
	Widget.addText(53202, "Mini-Quests Guide",fonts , 2, ColorConstants.ORANGE, true, true);
	Widget.addText(53203, "Quests list",fonts , 2,ColorConstants.ORANGE, true, false);

Widget.addText(53220, "click on a task",fonts , 0,0xffa256, false, true);

Widget.addText(53221, "To see it's Description",fonts , 0,0xffa256,false, true);
Widget.addText(53222, "you get the reward",fonts , 0,0xffa256,false, true);

Widget.addText(53223, "Once you complete all Quests",fonts , 0,0xffa256,false, true);

	Widget.addText(53224, "Mini-Quests Information",fonts , 2,ColorConstants.ORANGE,true, false);

	Widget.addText(53225, "",fonts , 0, 0xffa256,false, true);

	Widget.addText(53226, "",fonts , 0, 0xffa256,false, true);

	Widget.addText(53227, "Preview All Quest Rewards",fonts , 2, ColorConstants.ORANGE,true, false);

	Widget.addText(53230, "Claim Reward",fonts , 2, ColorConstants.BLACK,true, false);

Widget.addHoverButtonWSpriteLoader(53229, 1456, 137, 28, "Claim Rewards", -1, 53229, 1);
	inter.setChildren(16);

	inter.child(0, 53201, 45, 25);
	inter.child(1, 53202, 250, 18+14);
	inter.child(2, 53203, 97+30, 65);
	inter.child(3, 53204, 205, 236);
	inter.child(4, 53206, 39, 64+15);

	/**
	 * Text childs for description
	 */
	inter.child(5, 53220, 250, 85);
	inter.child(6, 53221, 250, 105);
	inter.child(7, 53222, 250, 125);
	inter.child(8, 53223, 250, 145);
	inter.child(9, 53224, 325, 65);
	inter.child(10, 53225, 250	, 190+12);
	inter.child(11, 53226, 250, 165);
	inter.child(12, 53227, 325, 221);
	inter.child(13, 53229, 22+28, 278); // button claim reward
	inter.child(14, 53230, 100+27, 287); // text claim reward
	inter.child(15, 53250, 430, 32);
	Widget scroll = Widget.addInterface(53204);

	//RSInterface scroll = addTabInterface(53204); // item scroll
	scroll.totalChildren(1);
	scroll.child(0, 53205, 30, 5);
	Interface.addItemContainer(53205, 5, 10, new String[] { null, null, null, null, null }, 2,-1);

	//scroll.addToItemGroup(53205, 6, 6, 10, 15, true, new String[5]);
	scroll.height = 73;
	scroll.width = 214;
	scroll.scrollMax = 250;
	Widget  tasks = Widget.addInterface(53206);
	//RSInterface tasks = addTabInterface(53206); // task scroll
	tasks.totalChildren(13);
	tasks.height = 195;
	tasks.width = 167-15;
	tasks.scrollMax = 500;
	int id = 53207;
	int index = 0;
	int child = 0;
	int x = 27;
	int y = 0;
	for (int i = 0; i < 13; i++) {
		addClickableText(id, "" + id, "Select", fonts, 1, 0xFE972F, true, true, 100, 10);

	
		tasks.child(child++, id++, x, y + 2);

		y += 15;
	}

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
