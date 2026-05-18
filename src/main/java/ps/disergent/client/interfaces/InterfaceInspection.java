package ps.disergent.client.interfaces;

import ps.disergent.client.TextDrawingArea;

/**
 * Created by Ryley Kimmel on 1/24/2017.
 */
public final class InterfaceInspection extends Interface {
	@Override
	public void load(TextDrawingArea[] fonts) {
		Widget tab = Widget.addTabInterface(26700);

		Widget container = Widget.addInterface(26701);
		Widget.addToItemGroup(container, 6, 7, -3, 5, false, null, null, null);

		tab.totalChildren(1);
		tab.child(0, 26701, 9, 9);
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
