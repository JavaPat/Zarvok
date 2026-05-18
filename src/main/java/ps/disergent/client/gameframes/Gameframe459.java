package ps.disergent.client.gameframes;

import java.awt.*;

import ps.disergent.client.Client;
import ps.disergent.client.Sprite;

public class Gameframe459 extends Gameframe317 {

	@Override
	public Sprite getTabIcon(int tab) {
		if (tab == 3)
			return Client.getSprite(188);
		return Client.getSprite(32 + tab);
	}

	@Override
	public Point getTabIconPoint(int tab) {
		switch (tab) {
			case 0:
				return new Point(32, 12);
			case 1:
				return new Point(58, 8);
			case 2:
				return new Point(86, 8);
			case 3:
				return new Point(116, 4);
			case 4:
				return new Point(156, 4);
			case 5:
				return new Point(183, 5);
			case 6:
				return new Point(212, 10);

			case 7:
				return new Point(32, 300);
			case 8:
				return new Point(57, 305);
			case 9:
				return new Point(85, 305);
			case 10:
				return new Point(120, 302);
			case 11:
				return new Point(156, 304);
			case 12:
				return new Point(186, 302);
			case 13:
				return new Point(212, 302);
		}
		return new Point(0, 0);
	}

	@Override
	public int getVersion() {
		return 459;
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
			y += 1;
		}
		if (tab == 2) {
			x += 1;
			y += 2;
		}
		if (tab == 3) {
			x -= 3;
		}
		if (tab == 4) {
			x += 1;
			y -= 2;
		}
		if (tab == 5) {
			y -= 2;
		}
		if (tab == 8 || tab == 9) {
			y += 3;
		}
		if (tab == 10) {
			x += 2;
			y += 0;
		}
		if (tab == 11) {
			x += 1;
			y += 2;
		}
		if (tab == 12) {
			x += 3;
		}
		if (tab == 13) {
			x += 2;
			y += 2;
		}

		return new Point(x, y);
	}
}
