package ps.disergent.client.interfaces;

import ps.disergent.client.Client;
import ps.disergent.client.ClientSettings;
import ps.disergent.client.Sprite;
import ps.disergent.client.TextDrawingArea;

public class InterfaceKeyBinding extends Interface {

	@Override
	public void load(TextDrawingArea[] fonts) {
		Widget inter = Widget.addInterface(64_434);
		int child1 = 64_435;

		addSprite(child1, 445);
		Sprite sprite = Widget.get(child1).disabledSprite;
		child1++;

		int start = 64_437;
		for (int i = 0; i < 14; i++) {
			Widget.addText(start++, "Click to set", fonts, 1, 0xFE972F);
			Widget.addButton(start++, "Set as Escape Key", 78, 16);
			Widget.addButton(start++, "Enter F Key", 78, 16);
		}

		addConfigButton(start, inter.id, 353, 355, 40, 40, "Select", ClientSettings.getInt("esc closes interface"), 4, 1199);
		Widget.get(start++).clickingChangesConfig = false;

		Widget.addText(start++, "Esc closes current interface", fonts, 1, 0xFE972F);

		Widget.addButton(start++, "Restore Defaults", 150, 30);
		Widget.addCloseButton(start++, start++, start++);

		inter.setChildren(6 + (14 * 3));
		int child2 = 64_435;
		int child3 = 0;
		inter.child(child3++, child2++, (512 / 2) - (sprite.myWidth / 2), ((334 / 2) - (sprite.myHeight / 2)));

		start = 64_437;
		for (int i = 0; i < 14; i++) {
			inter.child(child3++, start++, 73 + ((i / 5) * 160), 69 + ((i % 5) * 43));
			inter.child(child3++, start++, 73 + ((i / 5) * 160), 69 + ((i % 5) * 43));
			inter.child(child3++, start++, 73 + ((i / 5) * 160), 69 + ((i % 5) * 43));
		}

		inter.child(child3++, start++, 40, 285); // select button
		inter.child(child3++, start++, 60, 285); // esc closes current interface text
		inter.child(child3++, start++, 343, 275);
		inter.child(child3++, start++, 479, 24);
		inter.child(child3++, start++, 479, 24);
	}

	@Override
	public boolean button(int button) {
		if (button == 64479) {
			int current = ClientSettings.getInt("esc closes interface");
			int config = current == 0 ? 1 : 0;
			ClientSettings.set("esc closes interface", config);
			Client.instance.settings[1199] = config;
		}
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
