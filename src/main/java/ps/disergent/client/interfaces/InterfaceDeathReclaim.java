package ps.disergent.client.interfaces;

import ps.disergent.client.TextDrawingArea;

public class InterfaceDeathReclaim extends Interface {

	@Override
	public void load(TextDrawingArea[] fonts) {
		Widget inter = Widget.addInterface(50_300);
		int child1 = 50_301;

		addSprite(child1, 291);
		child1++;

		addText(child1, "Death's Office", 0xFE972F, true, true, 0, fonts, 2, 0, 1, 1);
		child1++;

		addSprite(child1, 319);
		Widget.get(child1).imageTrans = 160;
		child1++;

		addHover(child1, child1 + 1, 86, "Claim Items");
		child1++;
		addHovered(child1, 85, child1 + 1);
		child1++;
		child1++;
		addText(child1, "Claim", 0xFE972F, true, true, 0, fonts, 2, 0, 1, 1);
		child1++;

		addText(child1, "Cost: %1", 0xFE972F, true, true, 0, fonts, 2, 0, 1, 1);
		child1++;

		String[] text = {"When you die to an npc", "outside of the Wilderness", "your items are collected.", "", "When you die inside the", "Wilderness your items", "are dropped.", "",
		 "When you die outside the", "Wilderness with items", "still collected here", "the items stored here", "are erased."
		};

		int texts = 14;
		for (int i = 0; i < texts; i++) {
			addText(child1, i >= text.length ? "" : text[i], 0xFE972F, false, true, 0, fonts, 0, 0, 1, 1);
			child1++;
		}

		for (int i = 311; i <= 318; i++) {
			addSprite(child1, i);
			Widget.get(child1).imageTrans = 160;
			child1++;
		}

		addItemContainer(child1, 8, 6, new String[5], 9, 9);
		for (int i = 0; i < 6 * 8; i++)
			Widget.get(child1).inv[i] = 4152;
		child1++;

		// Children
		inter.setChildren(9 + (55 * 41) + (53 * 2) + (39 * 2) + 4 + texts);
		int child3 = 0;
		int child2 = 50_301;

		// BG
		inter.child(child3, child2, 10, 16);
		child3++;
		child2++;

		// "Death item reclaiming"
		inter.child(child3, child2, 253, 27);
		child3++;
		child2++;

		// Close button
		inter.child(child3, 5384, 470, 23);
		child3++;
		inter.child(child3, 5380, 470, 23);
		child3++;

		// inventory background
		for (int x = 0; x < 55; x++) {
			for (int y = 0; y < 41; y++) {
				inter.child(child3, child2, 20 + (x * 6), 54 + (y * 6));
				child3++;
			}
		}
		child2++;

		// "Claim" button
		int xOffset = 0;
		int yOffset = 0;
		inter.child(child3, child2, 300 + xOffset + 90, 256 + yOffset);
		child3++;
		child2++;
		inter.child(child3, child2, 300 + xOffset + 90, 256 + yOffset);
		child3++;
		child2++;
		child2++;
		inter.child(child3, child2, 300 + 31 + xOffset + 90, 256 + 9 + yOffset);
		child3++;
		child2++;

		// "Cost: 500,000"
		inter.child(child3, child2, 426, 230);
		child3++;
		child2++;

		// Text
		for (int i = 0; i < texts; i++) {
			inter.child(child3, child2, 360, 56 + (i * 12));
			child3++;
			child2++;
		}

		// Border
		inter.child(child3, child2, 20, 54);
		child3++;
		child2++;

		// Border
		inter.child(child3, child2, 20 + (54 * 6), 54);
		child3++;
		child2++;

		// Border
		inter.child(child3, child2, 20 + (54 * 6), 54 + (40 * 6));
		child3++;
		child2++;

		// Border
		inter.child(child3, child2, 20, 54 + (40 * 6));
		child3++;
		child2++;

		// Border
		for (int x = 1; x < 54; x++) {
			inter.child(child3, child2, 20 + (x * 6), 54);
			child3++;
		}
		child2++;

		// Border
		for (int x = 1; x < 54; x++) {
			inter.child(child3, child2, 20 + (x * 6), 54 + (40 * 6) + 4);
			child3++;
		}
		child2++;

		// Border
		for (int y = 1; y < 40; y++) {
			inter.child(child3, child2, 20, 54 + (y * 6));
			child3++;
		}
		child2++;

		// Border
		for (int y = 1; y < 40; y++) {
			inter.child(child3, child2, 20 + (54 * 6) + 4, 54 + (y * 6));
			child3++;
		}
		child2++;

		// Inventory
		inter.child(child3, child2, 24, 59);
		child3++;
		child2++;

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
