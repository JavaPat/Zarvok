package ps.disergent.client.interfaces;

import ps.disergent.client.TextDrawingArea;

public class InterfaceTeleports extends Interface {

	@Override
	public void load(TextDrawingArea[] fonts) {
		Widget inter = Widget.addInterface(50_500);
		int child1 = 50_501;

		addSprite(child1, 323);
		child1++;

		addHover(child1, 3, 0, child1 + 1, 61, 16, 16, "Close Window");
		child1++;
		addHovered(child1, 62, 16, 16, child1 + 1);
		child1++;
		child1++;

		addText(child1, "Where would you like to teleport?", 0xFE972F, true, true, 0, fonts, 2, 0, 1, 1);
		child1++;

		addHover(child1, 4, 0, child1 + 1, 326, 17, 13, "Show next");
		child1++;
		addHovered(child1, 328, 17, 13, child1 + 1);
		child1++;
		child1++;

		addHover(child1, 4, 0, child1 + 1, 327, 17, 13, "Show previous");
		child1++;
		addHovered(child1, 329, 17, 13, child1 + 1);
		child1++;
		child1++;
		
		/*for (int i = 0; i < 8; i++) {
			Interface.addNPC(child1, 90 + i, 2000, false);
			child1++;
		}*/

		String[] text = {"@whi@<img=47>Easy", "@whi@<img=48>Medium", "@whi@<img=49>Hard", "@whi@<img=50>Elite", "@whi@<img=51>Wildy", "@red@<img=55>Donor"};
		final int selectionBoxes = text.length;
		for (int i = 0; i < selectionBoxes; i++) {
			addConfigButton(child1, 50_500, 325, 324, 66, 20, "Switch to tab", 1 + i, 4, 1070);
			Widget.get(child1).hoverType = child1 + 1;
			Widget.get(child1).clickingChangesConfig = false;
			child1++;
			addHovered(child1, 324, child1 + 1);
			child1++;
			child1++;

			addText(child1, text[i], 0xFE972F, true, true, 0, fonts, 0, 0, 1, 1);
			child1++;
		}

		addSprite(child1, 319);
		Widget.get(child1).opacity = (byte) 160;
		child1++;

		for (int i = 311; i <= 318; i++) {
			addSprite(child1, i);
			Widget.get(child1).opacity = (byte) 100;
			child1++;
		}

		addSprite(child1, 319);
		Widget.get(child1).opacity = (byte) 200;
		child1++;

		for (int i = 0; i < 8; i++) {
			addNPC(child1, 50_500, 110, 2400, false);
			//System.out.println("npc " + i + " = " + child1);
			child1++;
			addClickableText(child1, "Teleport", "Teleport", fonts, 0, 0xFE972F, true, true, 80, 300);
			//System.out.println("Clickable text " + i + " = " + child1);
			child1++;
		}

		int boxWidth = 19;
		int boxHeight = 19;

		int child2 = 50_501;
		int child3 = 0;
		// Default children
		int children = child1 - child2 - 1 - selectionBoxes - 4 - 8;

		// Teleport boxes
		children += (8 * (boxWidth * boxHeight));

		// Clickable text header
		children += (8 * (boxWidth * 2));

		// Edges
		children += (8 * 4);

		// x top border
		children += ((boxWidth - 2) * 8);

		// x bottom border
		children += ((boxWidth - 2) * 8);

		// y right border
		children += ((boxHeight - 2) * 8);

		// y left border
		children += ((boxHeight - 2) * 8);

		inter.setChildren(children);


		//bg
		inter.child(child3, child2, 10, 16);
		child2++;
		child3++;

		//close
		inter.child(child3, child2, 472, 25);
		child3++;
		child2++;
		inter.child(child3, child2, 472, 25);
		child3++;
		child2++;
		child2++;

		//header
		inter.child(child3, child2, 253, 27);
		child3++;
		child2++;

		//next button
		inter.child(child3, child2, 444 + 16, 58);
		child3++;
		child2++;
		inter.child(child3, child2, 444 + 16, 58);
		child3++;
		child2++;
		child2++;

		//prev button
		inter.child(child3, child2, 424 + 16, 58);
		child3++;
		child2++;
		inter.child(child3, child2, 424 + 16, 58);
		child3++;
		child2++;
		child2++;

		//selection buttons
		for (int i = 0; i < selectionBoxes; i++) {
			inter.child(child3, child2, 20 + (i * 70), 56);
			child3++;
			child2++;
			inter.child(child3, child2, 20 + (i * 70), 56);
			child3++;
			child2++;
			child2++;

			inter.child(child3, child2, 20 + (i * 70) + 33, 60);
			child3++;
			child2++;
		}

		// Boxes in background
		for (int box = 0; box < 8; box++) {
			int xOffset = ((box % 4) * boxWidth * 6) + ((box % 4) * 1);
			int yOffset = (box / 4) * (boxHeight * 6) + ((box / 4) * 1);

			// BG
			for (int x = 0; x < boxWidth; x++) {
				for (int y = 0; y < boxHeight; y++) {
					inter.child(child3, child2, xOffset + 24 + (x * 6), yOffset + 84 + (y * 6));
					child3++;
				}
			}
		}
		child2++;

		// Borders and corners

		for (int box = 0; box < 8; box++) {
			int xOffset = ((box % 4) * boxWidth * 6) + ((box % 4) * 1);
			int yOffset = (box / 4) * (boxHeight * 6) + ((box / 4) * 1);

			for (int x = 1; x < boxWidth - 1; x++) {
				inter.child(child3, child2 + 4, xOffset + 24 + (x * 6), 84 + yOffset + 12);
				child3++;
			}

			for (int x = 1; x < boxWidth - 1; x++) {
				inter.child(child3, child2 + 5, xOffset + 24 + (x * 6), 84 + yOffset + 12 + (boxHeight * 6) - 14);
				child3++;
			}

			for (int y = 1; y < boxHeight - 1; y++) {
				inter.child(child3, child2 + 7, xOffset + 24 + (boxWidth * 6) - 2, 84 + yOffset + (y * 6) + 6);
				child3++;
			}

			for (int y = 1; y < boxHeight - 1; y++) {
				inter.child(child3, child2 + 6, xOffset + 24, 84 + yOffset + (y * 6) + 8 + (y == boxHeight - 2 ? -2 : 0));
				child3++;
			}

			inter.child(child3, child2, xOffset + 24, 84 + yOffset + 12);
			child3++;

			inter.child(child3, child2 + 1, xOffset + 24 + (boxWidth * 6) - 6, 84 + yOffset + 12);
			child3++;

			inter.child(child3, child2 + 2, xOffset + 24 + (boxWidth * 6) - 6, 84 + yOffset + 12 + (boxHeight * 6) - 18);
			child3++;

			inter.child(child3, child2 + 3, xOffset + 24, 84 + yOffset + 12 + (boxHeight * 6) - 18);
			child3++;
		}

		child2 += 8;

		// Header for clickable text
		for (int box = 0; box < 8; box++) {
			int xOffset = ((box % 4) * boxWidth * 6) + ((box % 4) * 1);
			int yOffset = (box / 4) * (boxHeight * 6) + ((box / 4) * 1);
			for (int x = 0; x < boxWidth; x++) {
				for (int y = 0; y < 2; y++) {
					inter.child(child3, child2, xOffset + 24 + (x * 6), yOffset + 84 + (y * 6));
					child3++;
				}
			}
		}
		child2++;

		// Clickable text and npc
		for (int i = 0; i < 8; i++) {
			int xOffset = ((i % 4) * boxWidth * 6) + ((i % 4) * 1);
			int yOffset = (i / 4) * (boxHeight * 6) + ((i / 4) * 1);

			//npc
			inter.child(child3, child2, xOffset - 8, yOffset + 86);
			Widget.get(child2).defaultX = xOffset - 8;
			Widget.get(child2).defaultY = yOffset + 86;
			child3++;
			child2++;

			// teleport clickable text
			inter.child(child3, child2, xOffset + 44, yOffset + 84);
			child3++;
			child2++;
		}
		
		/*for (int i = 0; i < 8; i++) {
			inter.child(child3, child2, -40 + ((i % 4) * 100), 90 + ((i / 4) * 100));
			child2++;	child3++;
		}*/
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
