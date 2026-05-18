package ps.disergent.client.interfaces;

import ps.disergent.client.Client;
import ps.disergent.client.Sprite;
import ps.disergent.client.TextDrawingArea;

/**
 * Created by Ryley Kimmel on 11/14/2016.
 */
public final class InterfaceRunePouch extends Interface {

	@Override
	public void load(TextDrawingArea[] fonts) {
		Widget inter = Widget.addInterface(41700);
		int index = 41701;

		addSprite(index++, "runebg");

		// Runes in pouch container
		Widget container = Widget.addInterface(index++);
		Widget.addToItemGroup(container, 3, 1, 24, 1, false, null, null, null);

		// Inventory container
		container = Widget.addInterface(index++);
		Widget.addToItemGroup(container, 7, 4, 13, 2, false, null, null, null);

		Widget.addCloseButton(index++, index++, index++);

		index = 41701;
		inter.totalChildren(5);

		Sprite sprite = Client.getSprite("runebg");
		int x = Client.instance.screenAreaWidth - sprite.myWidth >> 1;
		int y = Client.instance.screenAreaHeight - sprite.myHeight >> 1;

		inter.child(0, index++, x, y);
		inter.child(1, index++, 185, 86);
		inter.child(2, index++, 105, 160);
		inter.child(3, index++, 404, y + 6);
		inter.child(4, index++, 404, y + 6);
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
