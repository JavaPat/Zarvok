package ps.disergent.client.gameframes;

import java.awt.*;

import ps.disergent.client.Client;
import ps.disergent.client.Sprite;

public class Gameframe602 extends Gameframe474 {

	@Override
	public Sprite getFixedTabArea() {
		return Client.getSprite(395);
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

	@Override
	public Sprite getResizeDefaultTabArea() {
		return Client.getSprite(435);
	}

	@Override
	public Sprite getRedStone(int tab) {
		return Client.getSprite(397);
	}

	@Override
	public Sprite getResizeRedStone(int tab) {
		return Client.getSprite(397);
	}

	@Override
	public Sprite getTabIcon(int tab) {
		int sprite = 400;
		switch (tab) {
			case 0:
				sprite = 415;
				break;
			case 1:
				sprite = 414;
				break;
			case 2:
				sprite = 412;
				break;
			case 3:
				sprite = 400;
				break;
			case 4:
				sprite = 401;
				break;
			case 5:
				sprite = 402;
				break;
			case 6:
				sprite = 403;
				break;
			case 7:
				sprite = 406;
				break;
			case 8:
				sprite = 404;
				break;
			case 9:
				sprite = 405;
				break;
			case 10:
				sprite = 411;
				break;
			case 11:
				sprite = 407;
				break;
			case 12:
				sprite = 408;
				break;
			case 13:
				sprite = 409;
				break;
		}
		return Client.getSprite(sprite);
	}

	@Override
	public Point getTabIconPoint(int tab) {
		Point point = new Point(13 + (tab % 7 * 30), 306);
		if (tab <= 6)
			point = new Point(13 + ((tab + (tab >= 3 ? 1 : 0)) * 30), 8);
		return point;
	}

	@Override
	public Point getResizeTabIconPoint(int tab) {
		Sprite sprite = this.getTabIcon(tab);
		Point point = new Point(1 + (sprite.myWidth / 4), (sprite.myHeight / 4) + 1);
		if (tab == 0)
			point.x += 1;
		else if (tab == 4)
			point.x += 2;
		else if (tab == 9)
			point.x += 1;
		else if (tab == 8)
			point.x += 1;
		else if (tab == 2)
			point.x -= 1;
		else if (tab == 7) {
			point.x -= 2;
			point.y += 1;
		} else
			point.x -= 2;
		return point;
	}

	@Override
	public Point getRedStonePoint(int tab) {
		Point point = new Point(7 + (tab % 7 * 30), 306 - 8);
		if (tab <= 6)
			point = new Point(7 + ((tab + (tab >= 3 ? 1 : 0)) * 30), 0);
		return point;
	}

	@Override
	public Point getResizeStonePoint(int tab) {
		return new Point(0, 0);
	}

	@Override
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
	public Point getResizeOrbOffset() {
		return new Point(0, 0);
	}

	@Override
	public Sprite getResizeStone(int tab) {
		return Client.getSprite(438);
	}

	@Override
	public Point getResizeRedStoneOffset(int tab) {
		return new Point(-1, -1);
	}

	@Override
	public Point getResizeDefaultTabAreaPoint() {
		return new Point(0, 0);
	}

	@Override
	public Sprite getResizeDefaultTabBG() {
		return Client.getSprite(439);
	}

	@Override
	public Point getResizeDefaultTabBGPoint() {
		return new Point(24, 25);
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

	@Override
	public Sprite getTabHoverSprite() {
		return Client.getSprite(396);
	}
}
