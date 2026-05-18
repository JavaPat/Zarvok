package ps.disergent.client.gameframes;

import java.awt.*;

import ps.disergent.client.Client;
import ps.disergent.client.Sprite;

public class Gameframe317 extends Gameframe {

	@Override
	public Sprite getFixedTabArea() {
		return Client.getSprite(0);
	}

	@Override
	public Sprite getResizeDefaultTabArea() {
		return Client.getSprite(380);
	}

	@Override
	public Sprite getTabIcon(int tab) {
		return Client.getSprite(1 + tab);
	}

	@Override
	public Point getTabIconPoint(int tab) {
		switch (tab) {
			case 0:
				return new Point(32, 12);
			case 1:
				return new Point(56, 6);
			case 2:
				return new Point(84, 6);
			case 3:
				return new Point(115, 5);
			case 4:
				return new Point(156, 6);
			case 5:
				return new Point(184, 6);
			case 6:
				return new Point(210, 8);

			case 7:
				return new Point(32, 300);
			case 8:
				return new Point(56, 304);
			case 9:
				return new Point(84, 304);
			case 10:
				return new Point(118, 304);
			case 11:
				return new Point(157, 302);
			case 12:
				return new Point(186, 304);
			case 13:
				return new Point(212, 304);
		}
		return new Point(0, 0);
	}

	@Override
	public Point getResizeTabIconPoint(int tab) {
		int x = 4;
		int y = 4;

		if (tab == 0) {
			x += 3;
			y += 4;
		}
		if (tab == 1) {
			x += 1;
			y += 1;
		}
		if (tab == 2) {
			x += 1;
			y += 2;
		}
		if (tab == 3) {
			x -= 2;
		}
		if (tab == 4) {
			x += 1;
		}
		if (tab == 5) {
			x += 1;
		}
		if (tab == 8 || tab == 9) {
			y += 3;
		}
		if (tab == 10) {
			x += 1;
			y += 2;
		}
		if (tab == 11) {
			x += 1;
			y += 0;
		}
		if (tab == 12) {
			x += 5;
			y += 1;
		}
		if (tab == 13) {
			x += 3;
			y += 2;
		}

		return new Point(x, y);
	}

	@Override
	public Sprite getRedStone(int tab) {
		int sprite = 15;
		switch (tab) {
			case 0:
				sprite = 15;
				break;
			case 1:
				sprite = 20;
				break;
			case 2:
				sprite = 20;
				break;
			case 3:
				sprite = 17;
				break;
			case 4:
				sprite = 22;
				break;
			case 5:
				sprite = 22;
				break;
			case 6:
				sprite = 16;
				break;
			case 7:
				sprite = 18;
				break;
			case 8:
				sprite = 23;
				break;
			case 9:
				sprite = 23;
				break;
			case 10:
				sprite = 21;
				break;
			case 11:
				sprite = 24;
				break;
			case 12:
				sprite = 24;
				break;
			case 13:
				sprite = 19;
				break;
		}
		return Client.getSprite(sprite);
	}

	@Override
	public Point getRedStonePoint(int tab) {
		switch (tab) {
			case 0:
				return new Point(23, 2);
			case 1:
				return new Point(55, 1);
			case 2:
				return new Point(82, 1);
			case 3:
				return new Point(110, 0);
			case 4:
				return new Point(154, 1);
			case 5:
				return new Point(181, 1);
			case 6:
				return new Point(210, 2);

			case 7:
				return new Point(23, 298);
			case 8:
				return new Point(55, 298);
			case 9:
				return new Point(82, 298);
			case 10:
				return new Point(111, 299);
			case 11:
				return new Point(154, 298);
			case 12:
				return new Point(182, 298);
			case 13:
				return new Point(209, 297);
		}
		return new Point(0, 0);
	}

	@Override
	public Point getResizeStonePoint(int tab) {
		return new Point(0, 0);
	}

	@Override
	public Sprite getFixedMapArea() {
		return Client.getSprite(25);
	}

	@Override
	public Sprite getFixedChatArea() {
		return Client.getSprite(26);
	}

	@Override
	public ChannelButtonType getChannelButtonType() {
		return ChannelButtonType.REV_317;
	}

	@Override
	public int getMessageAreaSizeOffset() {
		if (this.isTransparentChatArea()) {
			return 22;
		}
		return 0;
	}

	@Override
	public Point getLocalChatNameOffset() {
		if (this.isTransparentChatArea()) {
			return new Point(-10, 23);
		}
		return null;
	}

	@Override
	public int getChatBorderXOffset() {
		if (this.isTransparentChatArea()) {
			return -10;
		}
		return 0;
	}

	@Override
	public int getChatBorderLengthOffset() {
		if (this.isTransparentChatArea()) {
			return 27;
		}
		return 0;
	}

	@Override
	public int getChatBorderColor() {
		return 0;
	}

	@Override
	public int getMessageXOffset() {
		if (this.isTransparentChatArea()) {
			return -10;
		}
		return 0;
	}

	@Override
	public int getChatMessageStartYOffset() {
		if (this.isTransparentChatArea()) {
			return 20;
		}
		return 0;
	}

	@Override
	public int getTabInterfaceXOffset() {
		return 0;
	}

	@Override
	public int getScrollbarXOffset() {
		if (this.isTransparentChatArea()) {
			return 17;
		}
		return 0;
	}

	@Override
	public int getScrollbarYOffset() {
		if (this.isTransparentChatArea()) {
			return -12;
		}
		return 0;
	}

	@Override
	public int getScrollbarLengthOffset() {
		if (this.isTransparentChatArea()) {
			return 34;
		}
		return 0;
	}

	@Override
	public int getVersion() {
		return 317;
	}

	@Override
	public boolean isNewScrollbar() {
		if (this.isTransparentChatArea()) {
			return true;
		}
		return false;
	}

	@Override
	public Sprite getResizeMapArea() {
		return Client.getSprite(368);
	}

	@Override
	public Sprite getResizeChatArea() {
		return Client.getSprite(382);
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
	public Sprite getResizeDefaultTabBG() {
		return Client.getSprite(381);
	}

	@Override
	public Point getResizeDefaultTabAreaPoint() {
		return new Point(8, 10);
	}

	@Override
	public Point getResizeDefaultTabBGPoint() {
		return new Point(32, 52);
	}

	@Override
	public Point getResizeMapAreaPoint() {
		return new Point(36, 2);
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
	public Point getMinimapPoint() {
		if (Client.instance.fixed()) {
			return new Point(0, 0);
		} else {
			return new Point(7, 0);
		}
	}

	@Override
	public Sprite getResizeStone(int tab) {
		return Client.getSprite(383);
	}

	@Override
	public Sprite getResizeRedStone(int tab) {
		return Client.getSprite(384);
	}

	@Override
	public Point getResizeStackedTabInterfaceOffset() {
		return new Point(22 - 4, 31 - 3);
	}

	@Override
	public Sprite getResizeStackedTabArea() {
		return Client.getSprite(371);
	}

	@Override
	public Point getResizeStackedTabAreaPoint() {
		return new Point(0, 0 - 3);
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
