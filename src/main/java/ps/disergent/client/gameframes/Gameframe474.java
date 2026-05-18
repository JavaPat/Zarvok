package ps.disergent.client.gameframes;

import java.awt.*;

import ps.disergent.client.Client;
import ps.disergent.client.Sprite;

public class Gameframe474 extends Gameframe {

	@Override
	public Sprite getFixedTabArea() {
		return Client.getSprite(27);
	}

	@Override
	public Sprite getResizeDefaultTabArea() {
		return Client.getSprite(365);
	}

	@Override
	public Point getResizeDefaultTabAreaPoint() {
		return new Point(-2, 0);
	}

	@Override
	public Sprite getResizeDefaultTabBG() {
		return Client.getSprite(366);
	}

	@Override
	public Point getResizeDefaultTabBGPoint() {
		return new Point(16, 21);
	}

	@Override
	public Sprite getResizeMapArea() {
		return Client.getSprite(368);
	}

	@Override
	public Point getResizeMapAreaPoint() {
		return new Point(36, 2);
	}

	@Override
	public Point getMinimapPoint() {
		if (Client.instance.fixed()) {
			return new Point(0, 0);
		} else {
			return new Point(7, 0);
		}
	}

	@Override
	public Sprite getResizeChatArea() {
		return Client.getSprite(369);
	}

	@Override
	public Sprite getTransparentChatArea() {
		return Client.getSprite(373);
	}

	@Override
	public Point getTransparentChatAreaOffset() {
		return new Point(3, 6);
	}

	@Override
	public Sprite getTabIcon(int tab) {
		return Client.getSprite(32 + tab);
	}

	@Override
	public Point getCompassPoint() {
		if (Client.instance.fixed()) {
			return new Point(0, 0);
		} else {
			return new Point(7, 3);
		}
	}

	@Override
	public Point getTabIconPoint(int tab) {
		Point point = new Point(15 + ((tab % 7) * 33), 302);
		if (tab <= 6)
			point = new Point(15 + (tab * 33), 7);
		if (tab == 0) {
			point.x += 2;
			point.y += 2;
		}
		if (tab == 1)
			point.x += 1;
		if (tab == 3)
			point.y -= 4;
		if (tab == 3)
			point.x -= 1;
		if (tab == 2)
			point.x += 2;
		if (tab == 3)
			point.y += 1;
		if (tab == 4)
			point.y -= 5;
		if (tab == 5)
			point.y -= 4;
		if (tab == 7)
			point.y += 1;
		if (tab == 8 || tab == 9) {
			point.y += 3;
			point.x += 1;
		}
		if (tab == 10)
			point.x += 1;
		if (tab == 11)
			point.y += 2;
		if (tab == 10)
			point.x += 1;
		if (tab == 13)
			point.y += 2;
		if (tab == 13)
			point.x += 2;
		if (tab == 12)
			point.x += 2;
		return point;
	}

	@Override
	public Point getResizeTabIconPoint(int tab) {
		int x = 4;
		int y = 4;

		if (tab == 0) {
			x += 3;
			y += 3;
		}
		if (tab == 1) {
			x += 1;
			y += 2;
		}
		if (tab == 2) {
			x += 1;
			y += 2;
		}
		if (tab == 4) {
			y -= 2;
		}
		if (tab == 5) {
			y -= 2;
		}
		if (tab == 6) {
			y += 1;
		}
		if (tab == 8 || tab == 9) {
			y += 3;
		}
		if (tab == 10) {
			x += 2;
			y -= 1;
		}
		if (tab == 11) {
			x += 1;
			y += 1;
		}
		if (tab == 12) {
			x += 3;
		}
		if (tab == 13) {
			x += 1;
		}

		return new Point(x, y);
	}

	@Override
	public Sprite getRedStone(int tab) {
		int sprite = 47;
		if (tab == 0)
			sprite = 28;
		if (tab == 6)
			sprite = 29;
		if (tab == 7)
			sprite = 30;
		if (tab == 13)
			sprite = 31;
		return Client.getSprite(sprite);
	}

	@Override
	public Point getRedStonePoint(int tab) {
		if (tab == 0)
			return new Point(6, 0);
		if (tab == 6)
			return new Point(209, 0);
		if (tab == 7)
			return new Point(6, 298);
		if (tab == 13)
			return new Point(209, 298);
		return new Point(44 + (((tab - 1) % 7) * 33), tab <= 6 ? 0 : 298);
	}

	@Override
	public Point getResizeStonePoint(int tab) {
		return new Point(0, 0);
	}

	@Override
	public Sprite getResizeStone(int tab) {
		return Client.getSprite(367);
	}

	@Override
	public Sprite getResizeRedStone(int tab) {
		return Client.getSprite(47);
	}

	@Override
	public Point getResizeStackedTabInterfaceOffset() {
		return new Point(22, 31);
	}

	@Override
	public int getTabInterfaceXOffset() {
		return -4;
	}


	@Override
	public Sprite getFixedMapArea() {
		return Client.getSprite(25);
	}

	@Override
	public Sprite getFixedChatArea() {
		return Client.getSprite(46);
	}

	@Override
	public int getMessageAreaSizeOffset() {
		return 22;
	}

	@Override
	public Point getLocalChatNameOffset() {
		return new Point(-12, this.isTransparentChatArea() ? 23 : 22);
	}

	@Override
	public int getChatBorderXOffset() {
		return -10;
	}

	@Override
	public int getChatBorderLengthOffset() {
		return 27;
	}

	@Override
	public int getChatBorderColor() {
		return 0x7E7561;
	}

	@Override
	public int getMessageXOffset() {
		return -12;
	}

	@Override
	public int getChatMessageStartYOffset() {
		return 24;
	}

	@Override
	public int getScrollbarXOffset() {
		return 17;
	}

	@Override
	public int getScrollbarYOffset() {
		return -12;
	}

	@Override
	public int getScrollbarLengthOffset() {
		return 34;
	}

	@Override
	public int getVersion() {
		return 474;
	}

	@Override
	public boolean isNewScrollbar() {
		return true;
	}

	@Override
	public Sprite getResizeStackedTabArea() {
		return Client.getSprite(371);
	}

	@Override
	public Point getResizeStackedTabAreaPoint() {
		return new Point(0, 0);
	}

	@Override
	public Sprite getResizeStackedTabBG() {
		return Client.getSprite(372);
	}

	@Override
	public Point getResizeStackedTabBGPoint() {
		return new Point(7, 6);
	}

	@Override
	public ChannelButtonType getChannelButtonType() {
		return ChannelButtonType.REV_474;
	}

	@Override
	public OrbType getOrbType() {
		return OrbType.REV_474;
	}

	@Override
	public boolean isCircularMinimap() {
		return false;
	}

	@Override
	public void onMinimapDraw() {
	}

	@Override
	public Point getResizeOrbOffset() {
		return new Point(0, 0);
	}

	@Override
	public Point getResizeRedStoneOffset(int tab) {
		return new Point(0, 0);
	}

	@Override
	public Sprite getTabHoverSprite() {
		// TODO Auto-generated method stub
		return null;
	}
}
