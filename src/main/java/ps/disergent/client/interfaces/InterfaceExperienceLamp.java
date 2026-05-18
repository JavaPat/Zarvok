package ps.disergent.client.interfaces;

import ps.disergent.client.Client;
import ps.disergent.client.Sprite;
import ps.disergent.client.TextDrawingArea;

/**
 * Created by Ryley Kimmel on 11/14/2016.
 */
public class InterfaceExperienceLamp extends Interface {
	@Override
	public void load(TextDrawingArea[] fonts) {
		Widget inter = Widget.addInterface(41800);
		int index = 41801;

		// Background
		addSprite(index++, "lamp 1");

		// Row 1
		addConfig(index++, "779", "27-skill", "Select Attack");
		addConfig(index++, "781", "1-skill", "Select Strength");
		addConfig(index++, "783", "20-skill", "Select Ranged");
		addConfig(index++, "785", "22-skill", "Select Magic");
		addConfig(index++, "780", "0-skill", "Select Defence");
		addConfig(index++, "791", "3-skill", "Select Crafting");
		addConfig(index++, "782", "12-skill", "Select Constitution");

		// Row 2
		addConfig(index++, "784", "21-skill", "Select Prayer");
		addConfig(index++, "795", "7-skill", "Select Agility");
		addConfig(index++, "794", "6-skill", "Select Herblore");
		addConfig(index++, "796", "8-skill", "Select Thieving");
		addConfig(index++, "789", "26-skill", "Select Fishing");
		addConfig(index++, "799", "11-skill", "Select Runecrafting");
		addConfig(index++, "797", "9-skill", "Select Slayer");

		// Row 3
		addConfig(index++, "798", "10-skill", "Select Farming");
		addConfig(index++, "793", "5-skill", "Select Mining");
		addConfig(index++, "792", "4-skill", "Select Smithing");
		addConfig(index++, "801", "14-skill", "Select Hunter");
		addConfig(index++, "786", "23-skill", "Select Cooking");
		addConfig(index++, "790", "2-skill", "Select Firemaking");
		addConfig(index++, "787", "24-skill", "Select Woodcutting");

		// Row 4
		addConfig(index++, "788", "25-skill", "Select Fletching");
		addConfig(index++, "800", "13-skill", "Select Zoning");
		addConfig(index++, "802", "15-skill", "Select Summoning");
		addConfig(index++, "803", "16-skill", "Select Dungeoneering");

		// Close buttons
		Widget.addHoverButtonWSpriteLoader(index++, 130, 21, 21, "Close", 250, index++, 3);
		Widget.addHoveredImageWSpriteLoader(index - 1, 129, 21, 21, index++);

		addHover(41850, 41851, "lamp 2", "Confirm");
		addHovered(41851, "lamp 3", 41852);

		int children = index - 41801 - 1;
		inter.children(children + 2);

		Sprite sprite = Client.getSprite("lamp 1");
		int x = Client.instance.screenAreaWidth - sprite.myWidth >> 1;
		int y = Client.instance.screenAreaHeight - sprite.myHeight >> 1;

		int child = 0, childIndex = 41801;

		// Background
		inter.child(child++, childIndex++, x, y);

		// Row 1
		inter.child(child++, childIndex++, 60, 70);
		inter.child(child++, childIndex++, 120, 70);
		inter.child(child++, childIndex++, 170, 71);
		inter.child(child++, childIndex++, 232, 70);
		inter.child(child++, childIndex++, 300, 72);
		inter.child(child++, childIndex++, 345, 70);
		inter.child(child++, childIndex++, 400, 72);

		// Row 2
		inter.child(child++, childIndex++, 58, 130);
		inter.child(child++, childIndex++, 120, 130);
		inter.child(child++, childIndex++, 170, 130);
		inter.child(child++, childIndex++, 232, 134);
		inter.child(child++, childIndex++, 286, 130);
		inter.child(child++, childIndex++, 342, 130);
		inter.child(child++, childIndex++, 400, 126);

		// Row 3
		inter.child(child++, childIndex++, 58, 195);
		inter.child(child++, childIndex++, 120, 195);
		inter.child(child++, childIndex++, 175, 195);
		inter.child(child++, childIndex++, 232, 185);
		inter.child(child++, childIndex++, 286, 190);
		inter.child(child++, childIndex++, 342, 195);
		inter.child(child++, childIndex++, 405, 195);

		// Row 4
		inter.child(child++, childIndex++, 120, 250);
		inter.child(child++, childIndex++, 175, 250);
		inter.child(child++, childIndex++, 235, 250);
		inter.child(child++, childIndex++, 295, 250);

		// Close buttons
		inter.child(child++, childIndex++, 440, y + 15);
		inter.child(child++, childIndex++, 440, y + 15);

		// Confirm button
		inter.child(child++, 41850, 370, 265);
		inter.child(child++, 41851, 370, 265);
	}

	private void addConfig(int index, String enabledSprite, String disabledSprite, String tooltip) {
		addConfigButton(index, 41800, enabledSprite, disabledSprite, 40, 40, tooltip, 0, 4, index - 40_000);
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
