package ps.disergent.client.interfaces;

import ps.disergent.client.TextDrawingArea;

public class InterfaceKotsTimeLeft extends Interface {

	@Override
	public void load(TextDrawingArea[] fonts) {
		int startIndex = 58800;
		int widgetIndex = startIndex;

		Widget widget = Widget.addInterface(widgetIndex++);
		addText(widgetIndex++, "", 0xffffff, true, true, 0, fonts, 1, 0, 1, 1);

		widget.children(widgetIndex - startIndex - 1);
		widgetIndex = startIndex + 1;
		widget.child(0, widgetIndex, 30, 315);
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
