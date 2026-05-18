package ps.disergent.client.gameframes;

import java.awt.*;

import ps.disergent.client.Client;
import ps.disergent.client.Sprite;

public class Gameframe525 extends Gameframe474 {

	@Override
	public Sprite getFixedTabArea() {
		return Client.getSprite(440);
	}

	@Override
	public Sprite getFixedMapArea() {
		return Client.getSprite(399);
	}

	@Override
	public Sprite getFixedChatArea() {
		return Client.getSprite(398);
	}

	@Override
	public Sprite getResizeChatArea() {
		return Client.getSprite(398);
	}

	public Point getMinimapPoint() {
		if (Client.instance.fixed()) {
			return new Point(-16, 0);
		} else {
			return new Point(7, 0);
		}
	}

	@Override
	public Point getCompassPoint() {
		if (Client.instance.fixed()) {
			return new Point(-23, 4);
		} else {
			return new Point(7, 3);
		}
	}

	@Override
	public int getVersion() {
		return 602;
	}

	@Override
	public ChannelButtonType getChannelButtonType() {
		return ChannelButtonType.REV_602;
	}

	@Override
	public OrbType getOrbType() {
		return OrbType.REV_602;
	}

	@Override
	public boolean isCircularMinimap() {
		return true;
	}

	@Override
	public void onMinimapDraw() {
	}
}
