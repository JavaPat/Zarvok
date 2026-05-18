package ps.disergent.client.interfaces;

import ps.disergent.client.TextDrawingArea;

public class InterfaceItemsKeptOnDeath extends Interface {

	@Override
	public void load(TextDrawingArea[] fonts) {
		Widget inter = Widget.addInterface(41_378);
		int child1 = 41_379;

		addSprite(child1, 298);
		child1++;

		addItemContainer(child1, 8, 1, new String[5], 6, 6);
		child1++;

		addItemContainer(child1, 8, 5, new String[5], 6, 6);
		child1++;

		int totalLines = 11;
		for (int i = 0; i < totalLines; i++) {
			addText(child1, "S" + i, 0xFE972F, false, true, 0, fonts, 0, 0, 1, 1);
			child1++;
		}

		addText(child1, "3", 0xFE972F, true, true, 0, fonts, 1, 0, 1, 1);
		child1++;

		addText(child1, "Items you will keep on death:", 0xFE972F, false, true, 0, fonts, 1, 0, 1, 1);
		child1++;

		addText(child1, "Items you will lose on death:", 0xFE972F, false, true, 0, fonts, 1, 0, 1, 1);
		child1++;

		addHover(child1 + 14, 3, 0, child1 + 10, 61, 16, 16, "Close Window");
		addHovered(child1 + 10, 62, 16, 16, child1 + 15);

		inter.setChildren((child1 - 41_379) + 2);
		int child2 = 41_379;
		int index = 0;

		inter.child(index++, child2, 6, 8);
		child2++;

		inter.child(index++, child2, 28, 74);
		child2++;

		inter.child(index++, child2, 28, 130);
		child2++;

		for (int i = 0; i < totalLines; i++) {
			inter.child(index++, child2, 346, 100 + (i * 11));
			child2++;
		}

		inter.child(index++, child2, 420, 294);
		child2++;

		inter.child(index++, child2, 24, 50);
		child2++;

		inter.child(index++, child2, 24, 110);
		child2++;

		inter.child(index++, child2 + 14, 479, 17);
		inter.child(index++, child2 + 10, 479, 17);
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
