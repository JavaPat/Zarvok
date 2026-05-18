package ps.disergent.client.interfaces;

import ps.disergent.client.TextDrawingArea;

public class InterfaceInstanceStatus extends Interface {

	@Override
	public void load(TextDrawingArea[] fonts) {
		int startIndex = 57800;
		int widgetIndex = startIndex;

		Widget widget = Widget.addInterface(widgetIndex++);
		addText(widgetIndex++, "Kill count:", 0xfec02f, false, true, 0, fonts, 2, 0, 1, 1);
		addText(widgetIndex++, "0", 0xfec02f, true, true, 0, fonts, 2, 0, 1, 1);
		addText(widgetIndex++, "Time left:", 0xfec02f, false, true, 0, fonts, 2, 0, 1, 1);
		addText(widgetIndex++, "00:00", 0xfec02f, true, true, 0, fonts, 2, 0, 1, 1);

		widget.children(widgetIndex - startIndex - 1);
		widgetIndex = startIndex + 1;
		int childIndex = 0;
		int startX = 5;
		int startY = 20;

		widget.child(childIndex++, widgetIndex++, startX, startY);
		widget.child(childIndex++, widgetIndex++, startX + 90, startY);
		widget.child(childIndex++, widgetIndex++, startX, startY + 18);
		widget.child(childIndex++, widgetIndex++, startX + 90, startY + 18);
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
