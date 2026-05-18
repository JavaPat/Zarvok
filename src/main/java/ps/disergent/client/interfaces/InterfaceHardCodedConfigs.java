package ps.disergent.client.interfaces;

import ps.disergent.client.Client;
import ps.disergent.client.TextDrawingArea;

public class InterfaceHardCodedConfigs extends Interface {

	@Override
	public void load(TextDrawingArea[] fonts) {
		Widget wilderness = Widget.get(198);
		wilderness.enabledSprite = wilderness.disabledSprite;
	}

	@Override
	public boolean button(int button) {
		return false;
	}

	@Override
	public boolean configPacketReceived(int config, int value) {
		if (config == 2043) {
			Widget wilderness = Widget.get(198);
			if (value == 1) {
				wilderness.disabledSprite = Client.getSprite(450);
			} else {
				wilderness.disabledSprite = wilderness.enabledSprite;
			}
		}
		return false;
	}

	@Override
	public boolean configButtonClicked(int config, int value) {
		return false;
	}

}
