package ps.disergent.client.gameframes;

import java.awt.*;
import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import ps.disergent.client.*;
import ps.disergent.client.interfaces.Widget;
import ps.disergent.client.privilege.Crown;

/**
 * Gameframe emulation
 *
 * @author Michael Sasse
 */
public abstract class Gameframe {

	public static final Pattern CROWN_PATTERN = Pattern.compile(Pattern.quote("@") + "\\w{3,}" + Pattern.quote("@"));

	public static Client c;

	/*
	 * flag for if [press enter to chat] is shown or accepts input
	 */
	public static boolean chatInputActivated = false;

	public static boolean coinPouchOpen = false;

	/*
	 * Orb fading variables
	 */
	private static int[] orbFadeAlpha = new int[3];

	private static boolean[] orbFadePos = new boolean[3];

	private int[] hintAlpha = new int[2];

	public Gameframe() {
	}

	public static void channelModeMenu(int i) {
		if (i == 0) {
			c.menuActionName[c.menuActionRow] = "Switch tab";
			c.menuActionID[c.menuActionRow] = 1733;
			c.menuActionRow++;
		} else if (i == 1) {
			c.menuActionName[c.menuActionRow] = "Off game";
			c.menuActionID[c.menuActionRow] = 1732;
			c.menuActionRow++;
			c.menuActionName[c.menuActionRow] = "On game";
			c.menuActionID[c.menuActionRow] = 1731;
			c.menuActionRow++;
			c.menuActionName[c.menuActionRow] = "Switch tab";
			c.menuActionID[c.menuActionRow] = 1730;
			c.menuActionRow++;
		} else if (i == 2) {
			c.menuActionName[c.menuActionRow] = "Hide public";
			c.menuActionID[c.menuActionRow] = 1717;
			c.menuActionRow++;
			c.menuActionName[c.menuActionRow] = "Off public";
			c.menuActionID[c.menuActionRow] = 1716;
			c.menuActionRow++;
			c.menuActionName[c.menuActionRow] = "Friends public";
			c.menuActionID[c.menuActionRow] = 1715;
			c.menuActionRow++;
			c.menuActionName[c.menuActionRow] = "On public";
			c.menuActionID[c.menuActionRow] = 1714;
			c.menuActionRow++;
			c.menuActionName[c.menuActionRow] = "Switch tab";
			c.menuActionID[c.menuActionRow] = 1713;
			c.menuActionRow++;
		} else if (i == 3) {
			c.menuActionName[c.menuActionRow] = "Off private";
			c.menuActionID[c.menuActionRow] = 1721;
			c.menuActionRow++;
			c.menuActionName[c.menuActionRow] = "Friends private";
			c.menuActionID[c.menuActionRow] = 1720;
			c.menuActionRow++;
			c.menuActionName[c.menuActionRow] = "On private";
			c.menuActionID[c.menuActionRow] = 1719;
			c.menuActionRow++;
			c.menuActionName[c.menuActionRow] = "Switch tab";
			c.menuActionID[c.menuActionRow] = 1718;
			c.menuActionRow++;
		} else if (i == 4) {
			c.menuActionName[c.menuActionRow] = "Off clan";
			c.menuActionID[c.menuActionRow] = 1729;
			c.menuActionRow++;
			c.menuActionName[c.menuActionRow] = "Friends clan";
			c.menuActionID[c.menuActionRow] = 1728;
			c.menuActionRow++;
			c.menuActionName[c.menuActionRow] = "On clan";
			c.menuActionID[c.menuActionRow] = 1727;
			c.menuActionRow++;
			c.menuActionName[c.menuActionRow] = "Switch tab";
			c.menuActionID[c.menuActionRow] = 1726;
			c.menuActionRow++;
		} else if (i == 5) {
			c.menuActionName[c.menuActionRow] = "Off trade";
			c.menuActionID[c.menuActionRow] = 1725;
			c.menuActionRow++;
			c.menuActionName[c.menuActionRow] = "Friends trade";
			c.menuActionID[c.menuActionRow] = 1724;
			c.menuActionRow++;
			c.menuActionName[c.menuActionRow] = "On trade";
			c.menuActionID[c.menuActionRow] = 1723;
			c.menuActionRow++;
			c.menuActionName[c.menuActionRow] = "Switch tab";
			c.menuActionID[c.menuActionRow] = 1722;
			c.menuActionRow++;
		}
	}

	/*
	 * Fixed tab area sprite
	 */
	public abstract Sprite getFixedTabArea();

	/*
	 * Resized tab area sprites
	 */
	public abstract Sprite getResizeDefaultTabArea();

	public abstract Point getResizeDefaultTabAreaPoint();

	public abstract Sprite getResizeDefaultTabBG();

	public abstract Point getResizeDefaultTabBGPoint();

	/*
	 * Resized tab area sprites (where sidestones are stacked at bottom)
	 */
	public abstract Sprite getResizeStackedTabArea();

	public abstract Point getResizeStackedTabAreaPoint();

	public abstract Sprite getResizeStackedTabBG();

	public abstract Point getResizeStackedTabBGPoint();

	/*
	 * Tab icons
	 */
	public abstract Sprite getTabIcon(int tab);

	/*
	 * Fixed tab icon points
	 */
	public abstract Point getTabIconPoint(int tab);

	/*
	 * Fixed red stones
	 */
	public abstract Sprite getRedStone(int tab);

	public abstract Point getRedStonePoint(int tab);

	/*
	 * Resized tab area stones/icons (where sidestones are stakced at bottom)
	 */
	public abstract Sprite getResizeStone(int tab);

	public abstract Sprite getResizeRedStone(int tab);

	public abstract Point getResizeRedStoneOffset(int tab);

	public abstract Point getResizeStonePoint(int tab);

	public abstract Point getResizeTabIconPoint(int tab);

	public abstract Sprite getTabHoverSprite();

	/*
	 * Tab interface offset for resizable
	 */
	public abstract Point getResizeStackedTabInterfaceOffset();

	/*
	 * Tab interface offset (used for both screen modes)
	 */
	public abstract int getTabInterfaceXOffset();

	/*
	 * Map area sprites
	 */
	public abstract Sprite getFixedMapArea();

	public abstract Sprite getResizeMapArea();

	public abstract Point getResizeMapAreaPoint();

	public abstract Point getResizeOrbOffset();

	/*
	 * Minimap point offset
	 */
	public abstract Point getMinimapPoint();

	/**
	 * @return true for circle minimap on fixed
	 */
	public abstract boolean isCircularMinimap();

	/*
	 * Compass point offset
	 */
	public abstract Point getCompassPoint();

	/*
	 * Chat area sprites
	 */
	public abstract Sprite getFixedChatArea();

	public abstract Sprite getResizeChatArea();

	public abstract Sprite getTransparentChatArea();

	public abstract Point getTransparentChatAreaOffset();

	/*
	 * Player username offset in chat area
	 */
	public abstract Point getLocalChatNameOffset();

	/*
	 * Offsets the size of the chat message container
	 */
	public abstract int getMessageAreaSizeOffset();

	/*
	 * Offset position of chat messages
	 */
	public abstract int getMessageXOffset();

	/*
	 * Various chat area offsets
	 */
	public abstract int getChatBorderXOffset();

	public abstract int getChatBorderLengthOffset();

	public abstract int getChatMessageStartYOffset();

	public abstract int getChatBorderColor();

	/*
	 * Scrollbar offsets
	 */
	public abstract int getScrollbarXOffset();

	public abstract int getScrollbarYOffset();

	public abstract int getScrollbarLengthOffset();

	public abstract boolean isNewScrollbar();

	/*
	 * Returns channel button type
	 */
	public abstract ChannelButtonType getChannelButtonType();

	/**
	 * @return the OrbType
	 */
	public abstract OrbType getOrbType();

	/*
	 * Gameframe emulation version
	 */
	public abstract int getVersion();

	public abstract void onMinimapDraw();

	public boolean isChatInputActivated() {
		return !ClientSettings.getBoolean("wasd_camera") || chatInputActivated;
	}

	public Point getWalkableInterfacePoint(int interfaceId) {
		if (!c.fixed()) {
			switch (interfaceId) {
				case 197:
					return new Point(c.frameWidth - 520, -100);
				// case BountyHunterInterface.INTERFACE_ID:
				// return new Point(c.frameWidth - 890, 0);
				case 40145:
					return new Point(-460, -100);
				case 40100:
					return new Point(c.frameWidth - 890, 0);
			}
		}

		return new Point(0, 0);
	}

	public boolean isDefaultSidestoneArrangement() {
		return c.fixed() || !ClientSettings.getBoolean("resized_tab_area_arragenment");
	}

	public boolean isTransparentChatArea() {
		return !c.fixed() && ClientSettings.getBoolean("transparent_chat_area");
	}

	public boolean isSidestonesStacked() {
		return c.frameWidth <= 985;
	}

	public boolean isMouseInsideTabArea() {
		if (c.frameMode == Client.ScreenMode.FIXED || isDefaultSidestoneArrangement()) {
			Sprite sprite = getResizeDefaultTabArea();
			int offsetX = 0;
			int offsetY = 0;

			if (c.frameMode != Client.ScreenMode.FIXED) {
				Sprite tabarea = getFixedTabArea();
				offsetX += c.frameWidth - tabarea.myWidth;
				offsetY += c.frameHeight - tabarea.myHeight;

			} else {
				offsetX += 516;
				offsetY += 168;
			}

			return sprite.hovered(offsetX, offsetY, 0, 0);
		} else {
			Sprite area = this.getResizeStackedTabArea();
			Point tabareaPoint = getResizeStackedTabAreaPoint();
			Point p = new Point(0, isSidestonesStacked() ? -72 : -36);
			area.drawSprite(c.frameWidth - area.myWidth + tabareaPoint.x + p.x, c.frameHeight - area.myHeight + tabareaPoint.y + p.y);

			if (area.hovered(c.frameWidth - area.myWidth + tabareaPoint.x + p.x, c.frameHeight - area.myHeight + tabareaPoint.y + p.y, 0, 0)) {
				return true;
			}

			for (int tab = 0; tab < 14; tab++) {
				Sprite sprite = getResizeStone(tab);
				boolean stacked = isSidestonesStacked();

				Point offset = getResizeStonePoint(tab);
				int x = (c.frameWidth - (sprite.myWidth * (stacked ? 7 : 14))) - offset.x - 1;
				int y = (c.frameHeight - (sprite.myHeight * (stacked ? 2 : 1))) - offset.y;
				Point point = new Point(x, y);
				if (stacked) {
					point.x += tab % 7 * sprite.myWidth;
					point.y += tab / 7 * sprite.myHeight;
				} else {
					point.x += tab * sprite.myWidth;
				}

				if (sprite.hovered(point.x, point.y, 0, 0)) {
					return true;
				}
			}
			/// XXX: stones are arranged at bottom
		}

		return false;
	}

	public Point getTabInterfacePoint() {
		Sprite tabarea = getFixedTabArea();
		int tabInterfaceX = 36 + getTabInterfaceXOffset();
		int tabInterfaceY = 34;

		if (c.frameMode != Client.ScreenMode.FIXED) {
			tabInterfaceX += c.frameWidth - tabarea.myWidth;
			tabInterfaceY += c.frameHeight - tabarea.myHeight;
			if (!isDefaultSidestoneArrangement()) {
				Point p = getResizeStackedTabInterfaceOffset();
				tabInterfaceX += p.x;
				tabInterfaceY += p.y;
				if (!isSidestonesStacked()) {
					tabInterfaceY += -36;
				} else {
					tabInterfaceY += -72;
				}
			}
		}

		return new Point(tabInterfaceX, tabInterfaceY);
	}

	public void drawTabArea() {
		/*
		 * Begin
		 */
		if (c.frameMode == Client.ScreenMode.FIXED) {
			c.tabAreaImageProducer.initDrawingArea();
		}
		Texture.lineOffsets = c.tabAreaPixels;

		/*
		 * Draw tab area sprite
		 */
		Sprite tabarea = getFixedTabArea();
		if (c.frameMode == Client.ScreenMode.FIXED) {
			tabarea.drawSprite(0, 0);
		} else {
			if (!isDefaultSidestoneArrangement()) {
				Sprite area = this.getResizeStackedTabArea();
				Point tabareaPoint = getResizeStackedTabAreaPoint();
				Sprite bg = this.getResizeStackedTabBG();
				Point bgPoint = this.getResizeStackedTabBGPoint();

				Point p = new Point(0, isSidestonesStacked() ? -72 : -36);
				area.drawSprite(c.frameWidth - area.myWidth + tabareaPoint.x + p.x, c.frameHeight - area.myHeight + tabareaPoint.y + p.y);

				bg.drawTransparentSprite(c.frameWidth - area.myWidth + tabareaPoint.x + p.x + bgPoint.x, c.frameHeight - area.myHeight + tabareaPoint.y + p.y + bgPoint.y,
						ClientSettings.getBoolean("transparent_tab_area") ? 100 : 256);
			} else {
				Sprite resized = getResizeDefaultTabArea();
				Point tabareaPoint = getResizeDefaultTabAreaPoint();
				Sprite bg = getResizeDefaultTabBG();
				Point bgPoint = getResizeDefaultTabBGPoint();
				bg.drawTransparentSprite(c.frameWidth - resized.myWidth + bgPoint.x, c.frameHeight - resized.myHeight + bgPoint.y,
						ClientSettings.getBoolean("transparent_tab_area") ? 100 : 256);
				resized.drawARGBSprite(c.frameWidth - resized.myWidth + tabareaPoint.x, c.frameHeight - resized.myHeight + tabareaPoint.y);
			}
		}

		/*
		 * Draw tab icons
		 */
		drawTabIcons();

		/*
		 * Draw tab interface
		 */
		Point offset = getTabInterfacePoint();
		if (c.invOverlayInterfaceID != -1) {
			c.drawInterface(0, offset.x, Widget.get(c.invOverlayInterfaceID), offset.y);
		} else if (c.tabInterfaceIDs[c.tabID] != -1) {
			c.drawInterface(0, offset.x, Widget.get(c.tabInterfaceIDs[c.tabID]), offset.y);
		}
		
		c.drawDescriptionInterface(offset);
		
		/*
		 * Draw menu
		 */
		if (c.menuOpen) {
			c.drawMenu(516, 168);
		} else {
			c.drawSceneHover(516, 168);
		}

		/*
		 * Finish
		 */
		if (c.frameMode == Client.ScreenMode.FIXED) {
			c.tabAreaImageProducer.drawGraphics(168, c.graphics, 516);
			c.titleScreenImageProducer.initDrawingArea();
		}
		Texture.lineOffsets = c.gameAreaOffsets;
	}

	public void drawTabIcons() {
		int offsetX = 0;
		int offsetY = 0;
		if (c.frameMode != Client.ScreenMode.FIXED) {
			Sprite tabarea = getFixedTabArea();
			offsetX += c.frameWidth - tabarea.myWidth;
			offsetY += c.frameHeight - tabarea.myHeight;
		}

		/*
		 * Draw regular stones (resizable)
		 */
		if (!isDefaultSidestoneArrangement()) {
			for (int tab = 0; tab < 14; tab++) {
				Sprite sprite = getResizeStone(tab);
				boolean stacked = isSidestonesStacked();

				Point offset = getResizeStonePoint(tab);
				int x = (c.frameWidth - (sprite.myWidth * (stacked ? 7 : 14))) - offset.x - 1;
				int y = (c.frameHeight - (sprite.myHeight * (stacked ? 2 : 1))) - offset.y;
				Point point = new Point(x, y);
				if (stacked) {
					point.x += tab % 7 * sprite.myWidth;
					point.y += tab / 7 * sprite.myHeight;
				} else {
					point.x += tab * sprite.myWidth;
				}

				sprite.drawSprite(point.x, point.y);
			}
		}

		if (c.invOverlayInterfaceID == -1) {
			if (getTabHoverSprite() != null) {
				if (!isDefaultSidestoneArrangement()) {
					for (int tab2 = 0; tab2 < 14; tab2++) {
						Sprite sprite = getResizeStone(tab2);
						boolean stacked = isSidestonesStacked();

						Point offset = getResizeStonePoint(tab2);
						int x = (c.frameWidth - (sprite.myWidth * (stacked ? 7 : 14))) - offset.x - 1;
						int y = (c.frameHeight - (sprite.myHeight * (stacked ? 2 : 1))) - offset.y;
						Point point = new Point(x, y);
						if (stacked) {
							point.x += tab2 % 7 * sprite.myWidth;
							point.y += tab2 / 7 * sprite.myHeight;
						} else {
							point.x += tab2 * sprite.myWidth;
						}

						if (sprite.hovered(point.x, point.y, 0, 0)) {
							Point ro = getResizeRedStoneOffset(tab2);
							getTabHoverSprite().drawSprite(point.x - (c.fixed() ? ro.x : 0), point.y + (!c.fixed() ? ro.y : 0));
						}
					}
				} else {
					int offsetX2 = 0;
					int offsetY2 = 0;

					if (c.frameMode != Client.ScreenMode.FIXED) {
						Sprite tabarea = getFixedTabArea();
						offsetX2 += c.frameWidth - tabarea.myWidth;
						offsetY2 += c.frameHeight - tabarea.myHeight;
					} else {
						offsetX2 += 516;
						offsetY2 += 168;
					}

					for (int tab2 = 0; tab2 < 14; tab2++) {
						Point point = getRedStonePoint(tab2);
						Sprite sprite = getRedStone(tab2);
						if (sprite != null && sprite.hovered(point.x, point.y, offsetX2, offsetY2)) {
							Point ro = getResizeRedStoneOffset(tab2);
							getTabHoverSprite().drawSprite(point.x - ro.x + (!c.fixed() ? offsetX2 : 0), point.y + (!c.fixed() ? offsetY2 : 0));
						}
					}
				}
			}

			for (int tab = 0; tab < 14; tab++) {
				/*
				 * Draw redstone
				 */
				if (c.tabID == tab) {
					Point point = getRedStonePoint(tab);
					Sprite sprite = getRedStone(tab);
					if (sprite != null) {
						if (!isDefaultSidestoneArrangement()) {
							sprite = getResizeStone(tab);
							boolean stacked = isSidestonesStacked();

							Point offset = getResizeStonePoint(tab);
							int x = (c.frameWidth - (sprite.myWidth * (stacked ? 7 : 14))) - offset.x - 1;
							int y = (c.frameHeight - (sprite.myHeight * (stacked ? 2 : 1))) - offset.y;
							point = new Point(x, y);
							if (stacked) {
								point.x += tab % 7 * sprite.myWidth;
								point.y += tab / 7 * sprite.myHeight;
							} else {
								point.x += tab * sprite.myWidth;
							}

							Point redOffset = getResizeRedStoneOffset(tab);
							getResizeRedStone(tab).drawSprite(point.x + redOffset.x, point.y + redOffset.y);

						} else {
							sprite.drawSprite(point.x + offsetX, point.y + offsetY);
						}
					}
				}

				/*
				 * Draw tab icons
				 */
				if (c.tabInterfaceIDs[tab] != -1 && (c.anInt1054 != 0 || Client.loopCycle % 20 < 10)) {
					Point point = getTabIconPoint(tab);
					Sprite sprite = getTabIcon(tab);
					if (sprite != null) {
						if (!isDefaultSidestoneArrangement()) {

							Sprite tabsprite = getResizeStone(tab);
							boolean stacked = isSidestonesStacked();

							Point offset = getResizeStonePoint(tab);
							Point offset2 = getResizeTabIconPoint(tab);
							int x = (c.frameWidth - (tabsprite.myWidth * (stacked ? 7 : 14))) - offset.x - 1;
							int y = (c.frameHeight - (tabsprite.myHeight * (stacked ? 2 : 1))) - offset.y;
							Point point2 = new Point(x, y);
							if (stacked) {
								point2.x += tab % 7 * tabsprite.myWidth;
								point2.y += tab / 7 * tabsprite.myHeight;
							} else {
								point2.x += tab * tabsprite.myWidth;
							}

							// point2.x += sprite.myWidth / 2;
							// point2.y += sprite.myHeight / 2;

							sprite.drawSprite(point2.x + offset2.x, point2.y + offset2.y);

						} else {
							sprite.drawSprite(point.x + offsetX, point.y + offsetY);
						}
					}
				}
			}
		}
	}

	public void processTabAreaClick() {
		if (c.clickMode3 == 1 && !c.menuOpen) {

			if (!isDefaultSidestoneArrangement()) {
				for (int tab = 0; tab < 14; tab++) {
					Sprite sprite = getResizeStone(tab);
					boolean stacked = isSidestonesStacked();

					Point offset = getResizeStonePoint(tab);
					int x = (c.frameWidth - (sprite.myWidth * (stacked ? 7 : 14))) - offset.x - 1;
					int y = (c.frameHeight - (sprite.myHeight * (stacked ? 2 : 1))) - offset.y;
					Point point = new Point(x, y);
					if (stacked) {
						point.x += tab % 7 * sprite.myWidth;
						point.y += tab / 7 * sprite.myHeight;
					} else {
						point.x += tab * sprite.myWidth;
					}

					if (sprite.clicked(point.x, point.y, 0, 0)) {
						c.setTab(tab);
					}
				}
			} else {
				int offsetX = 0;
				int offsetY = 0;

				if (c.frameMode != Client.ScreenMode.FIXED) {
					Sprite tabarea = getFixedTabArea();
					offsetX += c.frameWidth - tabarea.myWidth;
					offsetY += c.frameHeight - tabarea.myHeight;
				} else {
					offsetX += 516;
					offsetY += 168;
				}

				for (int tab = 0; tab < 14; tab++) {
					Point point = getRedStonePoint(tab);
					Sprite sprite = getRedStone(tab);
					if (sprite != null && sprite.clicked(point.x, point.y, offsetX, offsetY)) {
						c.setTab(tab);
					}
				}
			}
		}
	}

	public void drawChannelModes() {
		boolean trans = !c.fixed() && isTransparentChatArea() && !c.messagePromptRaised && c.inputDialogState == 0 && c.aString844 == null && c.backDialogID == -1 && c.dialogID == -1;
		int offset = c.frameMode == Client.ScreenMode.FIXED ? 0 : c.frameHeight - getFixedChatArea().myHeight;
		if (getChannelButtonType() == ChannelButtonType.REV_317 && !trans) {
			String text[] = {"On", "Friends", "Off", "Hide"};

			int textColor[] = {65280, 0xffff00, 0xff0000, 65535};
			c.boldText.method389(true, 422+12, 0xffffff, "Maxscape", 147 + offset);
			c.smallText.method389(true, 25, 0xffffff, "public chat", 142 + offset);
			c.smallText.method389(true, 150, 0xffffff, "private chat", 142 + offset);
			c.smallText.method389(true, 285, 0xffffff, "trade/compete", 142 + offset);
			c.smallText.method382(textColor[c.publicChatMode], 55, text[c.publicChatMode], 153 + offset, true);
			c.smallText.method382(textColor[c.privateChatMode], 180, text[c.privateChatMode], 153 + offset, true);
			c.smallText.method382(textColor[c.tradeMode], 325, text[c.tradeMode], 153 + offset, true);
		}
		if (getChannelButtonType() == ChannelButtonType.REV_474 || getChannelButtonType() == ChannelButtonType.REV_317 && trans) {

			if (this.isTransparentChatArea()) {
				DrawingArea.drawTransparentPixels(3, c.frameHeight - 29, this.getTransparentChatArea().myWidth - 1, 30, 0, 80);
			}

			for (int i = 0; i < 7; i++) {
				if (i == 6) {
					if (Client.getSprite(186).hovered(8 + (i * 66), 142 + offset, 0, (c.frameMode == Client.ScreenMode.FIXED ? 338 : 0))) {
						Client.getSprite(187).drawSprite(8 + (i * 66), 142 + offset);
					} else {
						Client.getSprite(186).drawSprite(8 + (i * 66), 142 + offset);
					}
				} else {
					boolean toggled = false;
					if (i == 0 && c.chatTypeView == 0)
						toggled = true;
					if (i == 1 && c.chatTypeView == 5)
						toggled = true;
					if (i == 5 && c.chatTypeView == 4)
						toggled = true;
					if (i == 4 && c.chatTypeView == 3)
						toggled = true;
					if (i == 3 && c.chatTypeView == 2)
						toggled = true;
					if (i == 2 && c.chatTypeView == 1)
						toggled = true;
					Client.getSprite(toggled ? 184 : 181).drawSprite(5 + (i * 66), 142 + offset);
				}
			}

			String text[] = {"On", "Friends", "Off", "Hide"};
			String text2[] = {"On", "Off"};
			int textColor[] = {65280, 0xffff00, 0xff0000, 65535};
			int textColor2[] = {65280, 0xff0000};
			c.smallText.method389(true, 425, 0xffffff, "@whi@Discord", 157 + offset);
			c.smallText.method389(true, 26, 0xffffff, "All", 157 + offset);
			c.smallText.method389(true, 86, 0xffffff, "Game", 152 + offset);
			c.smallText.method389(true, 150, 0xffffff, "Public", 152 + offset);
			c.smallText.method389(true, 212, 0xffffff, "Private", 152 + offset);
			c.smallText.method389(true, 286, 0xffffff, "Clan", 152 + offset);
			c.smallText.method389(true, 349, 0xffffff, "Trade", 152 + offset);
			c.smallText.method382(textColor2[c.gameChatMode], 98, text2[c.gameChatMode], 163 + offset, true);
			c.smallText.method382(textColor[c.publicChatMode], 164, text[c.publicChatMode], 163 + offset, true);
			c.smallText.method382(textColor[c.privateChatMode], 230, text[c.privateChatMode], 163 + offset, true);
			c.smallText.method382(textColor[c.clanChatMode], 296, text[c.clanChatMode], 163 + offset, true);
			c.smallText.method382(textColor[c.tradeMode], 362, text[c.tradeMode], 163 + offset, true);
		} else if (getChannelButtonType() == ChannelButtonType.REV_602) {

			if (this.isTransparentChatArea()) {
				DrawingArea.drawTransparentPixels(3, c.frameHeight - 29, this.getTransparentChatArea().myWidth - 1, 30, 0, 80);
			}

			int spriteOffset = 57;
			for (int i = 0; i < 8; i++) {
				if (i == 7) {
					if (Client.getSprite(186).hovered(6 + (i * spriteOffset), 143 + offset, 0, (c.frameMode == Client.ScreenMode.FIXED ? 338 : 0))) {
						Client.getSprite(187).drawSprite(6 + (i * spriteOffset), 143 + offset);
					} else {
						Client.getSprite(186).drawSprite(6 + (i * spriteOffset), 143 + offset);
					}
				} else {
					boolean toggled = false;
					if (i == 0 && c.chatTypeView == 0)
						toggled = true;
					if (i == 1 && c.chatTypeView == 5)
						toggled = true;
					if (i == 5 && c.chatTypeView == 4)
						toggled = true;
					if (i == 4 && c.chatTypeView == 3)
						toggled = true;
					if (i == 3 && c.chatTypeView == 2)
						toggled = true;
					if (i == 2 && c.chatTypeView == 1)
						toggled = true;
					Client.getSprite(toggled ? 184 : 181).drawSprite(5 + (i * spriteOffset), 143 + offset);
				}
			}

			int textColor[] = {65280, 0xffff00, 0xff0000, 65535};
			int textColor2[] = {65280, 0xff0000};
			String text[] = {"On", "Friends", "Off", "Hide"};
			String text2[] = {"All", "Off"};
			String[] headers = {"All", "Game", "Public", "Private", "Clan", "Trade", "Assist"};
			String[] modes = {"", text2[c.gameChatMode], text[c.publicChatMode], text[c.privateChatMode], text[c.clanChatMode], text[c.tradeMode], "On"};
			int[] colors = {textColor[0], textColor2[c.gameChatMode], textColor[c.publicChatMode], textColor[c.privateChatMode], textColor[c.clanChatMode], textColor[c.tradeMode],
					textColor[0]
			};

			RSFont smallFont = c.newSmallFont;

			int x = 32;
			int y = 157 + offset;
			for (int i = 0; i < headers.length; i++) {
				smallFont.drawCenteredString(headers[i], x, y - (i > 0 ? 5 : 0), 0xFFFFFF, 0);
				smallFont.drawCenteredString(modes[i], x, y + 6, colors[i], 0);
				x += 57;
			}

			c.smallText.method389(true, 425, 0xffffff, "@yel@Discord", 157 + offset);
		}
	}

	public void processChatModeClick() {
		if (getChannelButtonType() == ChannelButtonType.REV_317) {
			if (c.clickMode3 == 1) {
				if (c.saveClickX >= 6 && c.saveClickX <= 106 && c.saveClickY >= c.frameHeight - 36 && c.saveClickY <= c.frameHeight - 4) {
					c.publicChatMode = (c.publicChatMode + 1) % 4;
					c.inputTaken = true;
					c.stream.createFrame(95);
					c.stream.writeByte(c.publicChatMode);
					c.stream.writeByte(c.privateChatMode);
					c.stream.writeByte(c.tradeMode);
				}
				if (c.saveClickX >= 135 && c.saveClickX <= 235 && c.saveClickY >= c.frameHeight - 36 && c.saveClickY <= c.frameHeight - 4) {
					c.privateChatMode = (c.privateChatMode + 1) % 3;
					c.inputTaken = true;
					c.stream.createFrame(8);
					c.stream.writeDWord(990 + c.privateChatMode);
				}
				if (c.saveClickX >= 273 && c.saveClickX <= 373 && c.saveClickY >= c.frameHeight - 36 && c.saveClickY <= c.frameHeight - 4) {
					c.tradeMode = (c.tradeMode + 1) % 3;
					c.inputTaken = true;
					c.stream.createFrame(95);
					c.stream.writeByte(c.publicChatMode);
					c.stream.writeByte(c.privateChatMode);
					c.stream.writeByte(c.tradeMode);
				}
				if (c.saveClickX >= 412 && c.saveClickX <= 512 && c.saveClickY >= c.frameHeight - 36 && c.saveClickY <= c.frameHeight - 4)
					c.launchURL("https://maxscape.net/");
				/*
				 * Client.anInt940++; if(Client.anInt940 > 1386) {
				 * Client.anInt940 = 0; c.stream.createFrame(165);
				 * c.stream.writeWordBigEndian(0); int j = c.stream.position;
				 * c.stream.writeWordBigEndian(139);
				 * c.stream.writeWordBigEndian(150); c.stream.writeWord(32131);
				 * c.stream.writeWordBigEndian((int)(Math.random() * 256D));
				 * c.stream.writeWord(3250); c.stream.writeWordBigEndian(177);
				 * c.stream.writeWord(24859); c.stream.writeWordBigEndian(119);
				 * if((int)(Math.random() * 2D) == 0) c.stream.writeWord(47234);
				 * if((int)(Math.random() * 2D) == 0)
				 * c.stream.writeWordBigEndian(21);
				 * c.stream.writeBytes(c.stream.position - j); }
				 */
			}
		}
		if (getChannelButtonType() == ChannelButtonType.REV_474) {
			// if(c.clickMode3 == 1) {
			int offset = c.frameMode == Client.ScreenMode.FIXED ? 0 : c.frameHeight - getFixedChatArea().myHeight;
			for (int i = 0; i < 7; i++) {
				if (i == 6) {
					if (Client.getSprite(186).hovered(8 + (i * 66), 142 + offset, 0, (c.frameMode == Client.ScreenMode.FIXED ? 338 : 0))) {
						if (c.clickMode3 == 1) {
							c.launchURL("discord.com/invite/V9C7qDvMHT");
						}
					}
				} else {
					if (Client.getSprite(181).hovered(5 + (i * 66), 142 + offset, 0, (c.frameMode == Client.ScreenMode.FIXED ? 338 : 0))) {
						channelModeMenu(i);
					}
				}
			}
			// }
		} else if (getChannelButtonType() == ChannelButtonType.REV_602) {

			// if(c.clickMode3 == 1) {
			int spriteOffset = 57;
			int offset = c.frameMode == Client.ScreenMode.FIXED ? 0 : c.frameHeight - getFixedChatArea().myHeight;
			for (int i = 0; i < 8; i++) {
				if (i == 7) {
					if (Client.getSprite(186).hovered(6 + (i * spriteOffset), 143 + offset, 0, (c.frameMode == Client.ScreenMode.FIXED ? 338 : 0))) {
						if (c.clickMode3 == 1) {
							c.launchURL("https://maxscape.net/");
						}
					}
				} else {
					if (Client.getSprite(181).hovered(5 + (i * spriteOffset), 143 + offset, 0, (c.frameMode == Client.ScreenMode.FIXED ? 338 : 0))) {
						channelModeMenu(i);
					}
				}
			}
			// }

		}
	}

	public void handleGameframeAction(int action) {
		if (action == 1733) {
			c.chatTypeView = 0;
			c.inputTaken = true;
		}
		if (action == 1730) {
			c.chatTypeView = 5;
			c.inputTaken = true;
		}
		if (action == 1713) {
			c.chatTypeView = 1;
			c.inputTaken = true;
		}
		if (action == 1718) {
			c.chatTypeView = 2;
			c.inputTaken = true;
		}
		if (action == 1726) {
			c.chatTypeView = 3;
			c.inputTaken = true;
		}
		if (action == 1722) {
			c.chatTypeView = 4;
			c.inputTaken = true;
		}
		if (action >= 1723 && action <= 1725) {
			c.tradeMode = action - 1723;
			c.inputTaken = true;
			c.stream.createFrame(95);
			c.stream.writeByte(c.publicChatMode);
			c.stream.writeByte(c.privateChatMode);
			c.stream.writeByte(c.tradeMode);
		}
		if (action >= 1719 && action <= 1721) {
			c.privateChatMode = action - 1719;
			c.inputTaken = true;
			c.stream.createFrame(8);
			c.stream.writeDWord(990 + c.privateChatMode);
		}
		if (action >= 1714 && action <= 1717) {
			c.publicChatMode = action - 1714;
			c.inputTaken = true;
			c.stream.createFrame(95);
			c.stream.writeByte(c.publicChatMode);
			c.stream.writeByte(c.privateChatMode);
			c.stream.writeByte(c.tradeMode);
		}
		if (action >= 1731 && action <= 1732) {
			c.gameChatMode = action - 1731;
			c.inputTaken = true;
		}

		if (action == 1700) {
			ClientSettings.flip("experience_counter");
		} else if (action == 1703) {
			ClientSettings.flip("experience_counter_total");
		} else if (action == 1704) {
			ClientSettings.flip("experience_counter_progress");
		} else if (action == 1705) {
			ClientSettings.flip("bunch_exp_drops");
		} else if (action == 1701) {
			c.stream.createFrame(185);
			c.stream.writeWord(17200);
		} else if (action == 1702) {
			c.stream.createFrame(185);
			c.stream.writeWord(17201);
		} else if (action == 1706) {
			c.faceSouth();
		} else if (action == 1707) {
			c.faceNorth();
		} else if (action == 1708) {
			c.stream.createFrame(185);
			c.stream.writeWord(19158);
		} else if (action == 1709) {
			c.stream.createFrame(185);
			c.stream.writeWord(50_500);
		} else if (action == 1712) {
			coinPouchOpen = !coinPouchOpen;
		} else if (action == 1711) {
			c.stream.createFrame(185);
			c.stream.writeWord(-100);
		} else if (action == 1710) {
			c.pushMessage("You have " + TextClass.putCommasInNumber(c.coinsInPouch) + " coins in your pouch.", 0, "");
		} else if (action == 1734) {
			c.stream.createFrame(185);
			c.stream.writeWord(1);
		} else if (action == 1735) {
			c.stream.createFrame(185);
			c.stream.writeWord(50_501);
		}
	}

	public boolean isMouseInsideChatArea() {
		int offset = c.frameMode == Client.ScreenMode.FIXED ? 0 : c.frameHeight - getFixedChatArea().myHeight;
		return getFixedChatArea().hovered(0, offset, 0, c.frameMode == Client.ScreenMode.FIXED ? 516 : 0);
	}

	public void buildChatAreaMenu(int arg1) {
		if (c.activeInterfaceType != 0) {
			return;
		}
		int j = 0;
		for (int k = 0; k < 100; k++) {
			if (c.chatMessages[k] != null) {
				int chatType = c.chatTypes[k];
				int i1 = (70 + getChatMessageStartYOffset() - j * 14) + c.anInt1089;
				String name = c.chatNames[k];

				if (name != null) {
					Matcher matcher = CROWN_PATTERN.matcher(name);

					while (matcher.find()) {
						String group = matcher.group();

						name = name.substring(group.length());
					}
				}

				if (chatType == 16) {
					if (c.chatTypeView == 3 || c.chatTypeView == 0) {
						if (i1 > 0 && i1 < 110) {

						}
						j++;
					}
				}

				if (chatType == 0 && c.gameChatMode == 0) {
					if (c.chatTypeView == 5 || c.chatTypeView == 0) {
						if (i1 > 0 && i1 < 110) {

						}
						j++;
					}
				}
				if ((chatType == 1 || chatType == 2) && (chatType == 1 || c.publicChatMode == 0 || c.publicChatMode == 1 && c.isFriendOrSelf(name))) {

					if (c.chatTypeView == 1 || c.chatTypeView == 0) {
						if (arg1 > i1 - 14 && arg1 <= i1 && !name.equals(Client.myPlayer.name)) {
							if (c.isFriendOrSelf(name)) {
								c.menuActionName[c.menuActionRow] = "Message @whi@" + name;
								c.menuActionID[c.menuActionRow] = Client.MESSAGE_FRIEND_ACTION;
								c.menuActionRow++;
							} else {
								c.menuActionName[c.menuActionRow] = "Add ignore @whi@" + name;
								c.menuActionID[c.menuActionRow] = 42;
								c.menuActionRow++;
								c.menuActionName[c.menuActionRow] = "Add friend @whi@" + name;
								c.menuActionID[c.menuActionRow] = 337;
								c.menuActionRow++;
							}
						}
						j++;
					}
				}
				if ((chatType == 3 || chatType == 7) && (c.splitPrivateChat == 0 || c.chatTypeView == 2) && (chatType == 7 || c.privateChatMode == 0 || c.privateChatMode == 1 && c.isFriendOrSelf(name))) {
					if (c.chatTypeView == 2 || c.chatTypeView == 0) {
						if (i1 > 0 && i1 < 110) {
							if (arg1 > i1 - 14 && arg1 <= i1) {
								if (c.isFriendOrSelf(name)) {
									c.menuActionName[c.menuActionRow] = "Message @whi@" + name;
									c.menuActionID[c.menuActionRow] = Client.MESSAGE_FRIEND_ACTION;
									c.menuActionRow++;
								} else {
									c.menuActionName[c.menuActionRow] = "Add ignore @whi@" + name;
									c.menuActionID[c.menuActionRow] = 42;
									c.menuActionRow++;
									c.menuActionName[c.menuActionRow] = "Add friend @whi@" + name;
									c.menuActionID[c.menuActionRow] = 337;
									c.menuActionRow++;
								}
							}
						}
						j++;
					}
				}

				if (chatType == 4 && (c.tradeMode == 0 || c.tradeMode == 1 && c.isFriendOrSelf(name))) {

					if (c.chatTypeView == 4 || c.chatTypeView == 0) {

						if (i1 > 0 && i1 < 110) {
							if (arg1 > i1 - 14 && arg1 <= i1) {
								c.menuActionName[c.menuActionRow] = "Accept trade @whi@" + name;
								c.menuActionID[c.menuActionRow] = 484;
								c.menuActionRow++;
							}
						}
						j++;
					}
				}
				if (chatType == 5 && (c.splitPrivateChat == 0 || c.chatTypeView == 2) && c.privateChatMode < 2) {
					if (c.chatTypeView == 2 || c.chatTypeView == 0) {
						if (i1 > 0 && i1 < 110) {

						}
						j++;
					}
				}
				if (chatType == 6 && (c.splitPrivateChat == 0 || c.chatTypeView == 2) && c.privateChatMode < 2) {
					if (c.chatTypeView == 2 || c.chatTypeView == 0) {
						if (i1 > 0 && i1 < 110) {

						}
						j++;
					}
				}
				if (chatType == 8 && (c.tradeMode == 0 || c.tradeMode == 1 && c.isFriendOrSelf(name))) {
					if (c.chatTypeView == 3 || c.chatTypeView == 0) {
						if (i1 > 0 && i1 < 110) {
							if (arg1 > i1 - 14 && arg1 <= i1) {
								c.menuActionName[c.menuActionRow] = "Accept challenge @whi@" + name;
								c.menuActionID[c.menuActionRow] = 6;
								c.menuActionRow++;
							}
						}
						j++;
					}
				}

				if (chatType == 21) {
					if (arg1 > i1 - 14 && arg1 <= i1) {
						c.menuActionName[c.menuActionRow] = "Accept gamble @whi@" + name;
						c.menuActionID[c.menuActionRow] = 1673;
						c.menuActionRow++;
					}
					j++;
				}

			}
		}
	}

	public void drawChatArea() {
		if (c.frameMode == Client.ScreenMode.FIXED) {
			c.chatAreaImageProducer.initDrawingArea();
		}

		Texture.lineOffsets = c.chatAreaPixels;
		int offset = c.frameMode == Client.ScreenMode.FIXED ? 0 : c.frameHeight - getFixedChatArea().myHeight;
		int os = 20;
		int moffsetx = getMessageXOffset();

		boolean trans = !c.fixed() && isTransparentChatArea() && !c.messagePromptRaised && c.inputDialogState == 0 && c.aString844 == null && c.backDialogID == -1 && c.dialogID == -1;
		if (trans) {
			Point p = this.getTransparentChatAreaOffset();
			this.getTransparentChatArea().drawARGBSprite(0 + p.x, offset + p.y);
		} else {
			(c.fixed() ? getFixedChatArea() : getResizeChatArea()).drawSprite(0, offset);
		}

		drawChannelModes();

		/*
		 * if (!c.inputTaken) { c.aRSImageProducer_1166.drawGraphics(338,
		 * c.graphics, 0); c.aRSImageProducer_1165.initDrawingArea();
		 * Texture.anIntArray1472 = c.anIntArray1182; return; }
		 */

		RSFont font = c.newRegularFont;

		if (c.messagePromptRaised) {
			c.regularText.drawText(0, c.aString1121, 40 + os + offset, 239 + os);
			c.regularText.drawText(128, c.promptInput + "*", 60 + os + offset, 239 + os);
		} else if (c.inputDialogState == 1) {
			c.regularText.drawText(0, c.inputTitle == null || c.inputTitle.length() == 0 ? "Enter amount:" : c.inputTitle, 40 + os + offset, 239 + os);
			c.regularText.drawText(128, c.amountOrNameInput + "*", 60 + os + offset, 239 + os);
		} else if (c.inputDialogState == 2) {
			c.regularText.drawText(0, c.inputTitle == null || c.inputTitle.length() == 0 ? "Enter name:" : c.inputTitle, 40 + os + offset, 239 + os);
			c.regularText.drawText(128, c.amountOrNameInput + "*", 60 + os + offset, 239 + os);
		} else if (c.inputDialogState == 3) {
			String append = c.amountOrNameInput.length() >= 25 ? "" : "*";
			c.newBoldFont.drawCenteredString((c.inputTitle == null || c.inputTitle.isEmpty() ? "Enter item:" : c.inputTitle) + " <col=255>" + c.amountOrNameInput + append, 239 + os, os + offset + 1,0, -1);
			c.drawInterface(-2, 8, Widget.get(37499), os + offset);
		} else if (c.aString844 != null) {
			c.regularText.drawText(0, c.aString844, 40 + os + offset, 239 + os);
			c.regularText.drawText(128, "u w0t m8", 60 + os + offset, 239 + os);
		} else if (c.backDialogID != -1)
			c.drawInterface(-2, os, Widget.get(c.backDialogID), os + offset);
		else if (c.dialogID != -1) {
			c.drawInterface(-2, os, Widget.get(c.dialogID), os + offset);
		} else {
			TextDrawingArea textDrawingArea = c.smallText;
			int j = 0;
			DrawingArea.setDrawingArea(96 + getMessageAreaSizeOffset() + offset, 0, 496, 7);
			ArrayList<Integer> crowns = new ArrayList<>();

			for (int k = 0; k < 100; k++) {
				if (c.chatMessages[k] != null) {
					int chatType = c.chatTypes[k];
					int positionY = (70 + getChatMessageStartYOffset() - j * 14) + c.anInt1089;
					String name = c.chatNames[k];
					crowns.clear();

					if (name != null) {
						Matcher matcher = CROWN_PATTERN.matcher(name);

						while (matcher.find()) {
							String group = matcher.group();

							int crownId = Integer.parseInt(group.replace("@", "").replace("cr", ""));

							name = name.substring(group.length());

							crowns.add(crownId);
						}
					}

					if (chatType == 16) {
						if (c.chatTypeView == 3 || c.chatTypeView == 0) {
							if (positionY > 0 && positionY < 110) {
								font.drawBasicString(c.chatMessages[k], 4 + os + moffsetx, positionY + os + offset, trans ? 0xFFFFFFFF : 0, trans ? 0 : -1);
							}
							j++;
						}
					}

					if (chatType == 0 && c.gameChatMode == 0) {
						if (c.chatTypeView == 5 || c.chatTypeView == 0) {
							if (positionY > 0 && positionY < 110) {
								font.drawBasicString(c.chatMessages[k], 4 + os + moffsetx, positionY + os + offset, trans ? 0xFFFFFFFF : 0, trans ? 0 : -1);
							}
							j++;
						}//nvm scrap that one, ur chat system is written differently so u can't really pick dev rank and say it's animated
						// would have to do this some other day cuz itll take longer
					}
					if ((chatType == 1 || chatType == 2) && (chatType == 1 || c.publicChatMode == 0 || c.publicChatMode == 1 && c.isFriendOrSelf(name))) {
						if (c.chatTypeView == 1 || c.chatTypeView == 0) {
							if (positionY > 0 && positionY < 110) {
								int j1 = 4;

								if (!crowns.isEmpty()) {
									for (int crown : crowns) {
										c.modIcons[crown - 1].drawSprite(j1 + os + moffsetx, positionY - 12 + os + offset + 0);
										j1 += c.modIcons[crown - 1].myWidth;
										if (c.modIcons[crown - 1].myWidth < 14) {
											j1 += 1;
										}
									}
								}
								font.drawRawString(name + ":", j1 + os + moffsetx, positionY + os + offset, trans ? 0xFFFFFFFF : 0, trans ? 0 : -1);
								j1 += font.getTextWidth(name) + 8;
								font.drawRawString(c.chatMessages[k], j1 + os + moffsetx, positionY + os + offset, trans ? 0x7FA9FF : 255, trans ? 0 : -1);
							}
							j++;
						}
					}
					if ((chatType == 3 || chatType == 7) && (c.splitPrivateChat == 0 || c.chatTypeView == 2) && (chatType == 7 || c.privateChatMode == 0 || c.privateChatMode == 1 && c.isFriendOrSelf(name))) {
						if (c.chatTypeView == 2 || c.chatTypeView == 0) {
							if (positionY > 0 && positionY < 110) {
								int k1 = 4;
								font.drawRawString("From", k1 + os + moffsetx, positionY + os + offset, trans ? 0xFFFFFFFF : 0, trans ? 0 : -1);
								k1 += font.getTextWidth("From ");

								if (!crowns.isEmpty()) {
									for (int crown : crowns) {
									
										c.modIcons[crown - 1].drawSprite(k1 + os + moffsetx, positionY - 12 + os + offset);
										k1 += c.modIcons[crown - 1].myWidth;
										if (c.modIcons[crown - 1].myWidth < 14) {
											k1 += 1;
										}
									}
								}

								font.drawRawString(name + ":", k1 + os + moffsetx, positionY + os + offset, trans ? 0xFFFFFFFF : 0, trans ? 0 : -1);
								k1 += font.getTextWidth(name) + 8;
								font.drawRawString(c.chatMessages[k], k1 + os + moffsetx, positionY + os + offset, trans ? 0xFF5256 : 0x800000, trans ? 0 : -1);
							}
							j++;
						}
					}
					if (chatType == 4 && (c.tradeMode == 0 || c.tradeMode == 1 && c.isFriendOrSelf(name))) {
						if (c.chatTypeView == 4 || c.chatTypeView == 0) {
							if (positionY > 0 && positionY < 110) {
								font.drawRawString(name + " " + c.chatMessages[k], 4 + os + moffsetx, positionY + os + offset, trans ? 0x800080 : 0x800080, trans ? 0 : -1);
							}
							j++;
						}
					}
					if (chatType == 5 && (c.splitPrivateChat == 0 || c.chatTypeView == 2) && c.privateChatMode < 2) {
						if (c.chatTypeView == 2 || c.chatTypeView == 0) {
							if (positionY > 0 && positionY < 110) {
								font.drawBasicString(c.chatMessages[k], 4 + os + moffsetx, positionY + os + offset, trans ? 0x800000 : 0x800000, trans ? 0 : -1);
							}
							j++;
						}
					}
					if (chatType == 6 && (c.splitPrivateChat == 0 || c.chatTypeView == 2) && c.privateChatMode < 2) {
						if (c.chatTypeView == 2 || c.chatTypeView == 0) {
							if (positionY > 0 && positionY < 110) {
								font.drawRawString("To " + name + ":", 4 + os + moffsetx, positionY + os + offset, trans ? 0xFFFFFFFF : 0, trans ? 0 : -1);
								font.drawRawString(c.chatMessages[k], 12 + font.getTextWidth("To " + name) + os + moffsetx, positionY + os + offset, trans ? 0xFF5256 : 0x800000, trans ? 0 : -1);
							}
							j++;
						}
					}
					if (chatType == 8 && (c.tradeMode == 0 || c.tradeMode == 1 && c.isFriendOrSelf(name))) {
						if (c.chatTypeView == 3 || c.chatTypeView == 0) {
							if (positionY > 0 && positionY < 110) {
								font.drawRawString(name + " " + c.chatMessages[k], 4 + os + moffsetx, positionY + os + offset, trans ? 0x7e3200 : 0x7e3200, trans ? 0 : -1);
							}
							j++;
						}
					}

					if (chatType == 21 && (c.tradeMode == 0 || c.tradeMode == 1 && c.isFriendOrSelf(name))) {
						if (c.chatTypeView == 3 || c.chatTypeView == 0) {
							if (positionY > 0 && positionY < 210) {
								c.newRegularFont.drawBasicString(name + " " + c.chatMessages[k], 4 + os + moffsetx,
										positionY + os + offset, 0xf01322, -1);
							}
							j++;
						}
					}

				}
			}
			DrawingArea.defaultDrawingAreaSize();
			c.anInt1211 = j * 14 + 7;
			if (c.anInt1211 < 78 + getScrollbarLengthOffset())
				c.anInt1211 = 78 + getScrollbarLengthOffset();
			c.drawScrollbar(77 + getScrollbarLengthOffset(), c.anInt1211 - c.anInt1089 - (77 + getScrollbarLengthOffset()), 19 + getScrollbarYOffset() + offset,
					480 + getScrollbarXOffset(), c.anInt1211, isTransparentChatArea()/* , !isNewScrollbar() */);
			/// XXX ^disabled new scrollbar

			String username = "";
			if (Client.myPlayer != null && Client.myPlayer.name != null) {
				username = Client.myPlayer.name;
				if (Client.myPlayer.title != null && Client.myPlayer.title.length() > 0) {
					if (Client.myPlayer.titleBehindName) {
						username = "<col=C96300>" + Client.myPlayer.title + " </col>" + username;
					} else {
						username = username + " <col=C96300>" + Client.myPlayer.title;
					}
				}
			}
			Point nameoffset = getLocalChatNameOffset();
			int offsetx = (nameoffset != null ? nameoffset.x : 0) + 4;
			int offsety = nameoffset != null ? nameoffset.y : 0;
			if (Client.myPlayer.getCrowns().size() > 0) {

				for (Crown crown : Client.myPlayer.getCrowns()) {
					int rights = crown.getId();

					int customY = (rights >= 4 && rights <= 7) ? -1 : 0;
					c.modIcons[rights].drawAdvancedSprite(offsetx + os, 79 + os + offsety + customY + offset);
					offsetx += c.modIcons[rights].myWidth;
					if (c.modIcons[rights].myWidth < 14) {
						offsetx += 1;
					}
				}
			}

			font.drawBasicString(username + ":", 1 + os + offsetx, 90 + os + offsety + offset, trans ? 0xFFFFFFFF : 0, trans ? 0 : -1);
			font.drawRawString(c.inputString + "*", 1 + font.getTextWidth(username + ": ") + os + offsetx, 90 + os + offsety + offset, trans ? 0x7FA9FF : 255, trans ? 0 : -1);
			if (!trans) {
				DrawingArea.drawLine(96 + offsety + offset, getChatBorderColor(), 479 + getChatBorderLengthOffset(), 17 + getChatBorderXOffset());
			}
		}
		if (c.menuOpen) {
			c.drawMenu(0, 338);
		} else {
			c.drawSceneHover(0, 338);
		}
		if (c.frameMode == Client.ScreenMode.FIXED) {
			c.chatAreaImageProducer.drawGraphics(338, c.graphics, 0);
			c.titleScreenImageProducer.initDrawingArea();
		}

		Texture.lineOffsets = c.gameAreaOffsets;
	}

	public void buildGameframeMenu() {
		// Teleport
		int offset = c.frameMode == Client.ScreenMode.FIXED ? 0 : (c.frameWidth - getFixedMapArea().myWidth + 26);
		int containerX = c.frameMode == Client.ScreenMode.FIXED ? 516 : 0;

		boolean osrs = getOrbType() == OrbType.REV_474;

		if (Client.instance.fixed()) {
			if (!osrs) {
				if (Client.getSprite(416).hovered(10, 124, 516, 0)) {
					c.menuActionName[c.menuActionRow] = "View Teleports";
					c.menuActionID[c.menuActionRow] = 1734;
					c.menuActionRow++;
				}
			} else {
				if (Client.getSprite(459).hovered(200, 15, 516, 0)) {
					c.menuActionName[c.menuActionRow] = "View Teleports";
					c.menuActionID[c.menuActionRow] = 1734;
					c.menuActionRow++;
				}
			}
		} else {
			int offset1 = c.frameWidth - 54;
			if (!osrs) {
				if (Client.getSprite(457).hovered(10 + offset1, 0, 0, 0)) {
					c.menuActionName[c.menuActionRow] = "View Teleports";
					c.menuActionID[c.menuActionRow] = 1734;
					c.menuActionRow++;
				}
			} else {
				if (Client.getSprite(459).hovered(14 + offset1, 6, 0, 0)) {
					c.menuActionName[c.menuActionRow] = "View Teleports";
					c.menuActionID[c.menuActionRow] = 1734;
					c.menuActionRow++;
				}
			}
		}

		if (ClientSettings.getBoolean("orbs_enabled")) {
			int xpOffsetX = !osrs && !c.fixed() ? -2 : 0;
			int xpOffsetY = osrs ? 0 : c.fixed() ? 24 : -6;

			if (!c.fixed()) {
				xpOffsetX += getResizeOrbOffset().x;
				xpOffsetY += getResizeOrbOffset().y;
			}

			if (Client.getSprite(osrs ? 160 : 420).hovered(2 + offset + xpOffsetX, 22 + xpOffsetY, containerX, 0)) {
				c.menuActionName[c.menuActionRow] = "Toggle combined drops";
				c.menuActionID[c.menuActionRow] = 1705;
				c.menuActionRow++;
				c.menuActionName[c.menuActionRow] = "Toggle progress bar";
				c.menuActionID[c.menuActionRow] = 1704;
				c.menuActionRow++;
				c.menuActionName[c.menuActionRow] = "Toggle total exp";
				c.menuActionID[c.menuActionRow] = 1703;
				c.menuActionRow++;
				c.menuActionName[c.menuActionRow] = "Toggle counter";
				c.menuActionID[c.menuActionRow] = 1700;
				c.menuActionRow++;
			}

			Point[] orbDrawPoints;

			if (this.getOrbType() == OrbType.REV_474) {
				orbDrawPoints = new Point[] {
						new Point(4 + offset, 41),
						new Point(5 + offset, 41 + 45),
						new Point(5 + 26 + offset + 4, 41 + 45 + 36)};
			} else {
				if (c.fixed()) {
					orbDrawPoints = new Point[] {
							new Point(170 + 4 + offset, 15),
							new Point(184 + 5 + offset, 55),
							new Point(156 + 5 + 26 + offset, 94)};
				} else {
					orbDrawPoints = new Point[] {
							new Point(4 + offset, 41 + 5),
							new Point(5 + offset, 41 + 45 + 5),
							new Point(5 + 26 + offset, 41 + 45 + 36 + 5)};
				}
			}

			if (!c.fixed()) {
				for (Point point : orbDrawPoints) {
					point.x += getResizeOrbOffset().x;
					point.y += getResizeOrbOffset().y;
				}
			}

			if (Client.getSprite(48).hovered(orbDrawPoints[2].x, orbDrawPoints[2].y, containerX, 0)) {
				c.menuActionName[c.menuActionRow] = "Toggle run";
				c.menuActionID[c.menuActionRow] = 1708;
				c.menuActionRow++;
			}

			if (specOrbHover) {
				c.menuActionName[1] = "Special Attack Status";
			}

			if (Client.getSprite(48).hovered(orbDrawPoints[1].x, orbDrawPoints[1].y, containerX, 0)) {
				c.menuActionName[c.menuActionRow] = "Select Quick-prayers";
				c.menuActionID[c.menuActionRow] = 1701;
				c.menuActionRow++;
				c.menuActionName[c.menuActionRow] = "Activate Quick-prayers";
				c.menuActionID[c.menuActionRow] = 1702;
				c.menuActionRow++;
			}

			int coinX = offset;
			int coinY = 83;
			if (!c.fixed()) {
				coinY += 72;
				coinX += 144;
			} else {
				if (getVersion() < 500) {
					coinY += 52;
				}
			}

			String name = coinPouchOpen ? "money_pouch_open" : "money_pouch_closed";
			if (Client.getSprite(name).hovered(coinX, coinY, containerX, 0)) {
				c.menuActionName[c.menuActionRow] = "Examine Money Pouch";
				c.menuActionID[c.menuActionRow] = 1710;
				c.menuActionRow++;
				c.menuActionName[c.menuActionRow] = "Withdraw Money Pouch";
				c.menuActionID[c.menuActionRow] = 1711;
				c.menuActionRow++;
				c.menuActionName[c.menuActionRow] = "Toggle Money Pouch";
				c.menuActionID[c.menuActionRow] = 1712;
				c.menuActionRow++;
			}
		}

		Point compassPoint = this.getCompassPoint();
		int compassX = c.frameMode == Client.ScreenMode.FIXED ? 516 : (c.frameWidth - getFixedMapArea().myWidth + 26);
		if (c.mouseX >= compassX + 32 + compassPoint.x && c.mouseY >= 5 + compassPoint.y && c.mouseX <= compassX + 67 + compassPoint.x && c.mouseY <= 37 + compassPoint.y) {
			c.menuActionName[c.menuActionRow] = "Face South";
			c.menuActionID[c.menuActionRow] = 1706;
			c.menuActionRow++;
			c.menuActionName[c.menuActionRow] = "Face North";
			c.menuActionID[c.menuActionRow] = 1707;
			c.menuActionRow++;
		}
	}

	public boolean isMouseInsideMinimap() {
		int drawX = c.frameMode == Client.ScreenMode.FIXED ? 516 : (c.frameWidth - getFixedMapArea().myWidth + 26);
		Point point = this.getMinimapPoint();
		// return getFixedMapArea().hovered(drawX + point.x - 7, 0 + point.y, 0,
		// 0);

		int x = drawX + point.x - 7;
		int y = 0 + point.y;
		int mousex = Client.instance.mouseX;
		int mousey = Client.instance.mouseY;
		return mousex >= x && mousey >= y && mousex <= x + getFixedMapArea().myWidth && mousey <= y + getFixedMapArea().myHeight + 22;
	}

	public void drawMinimap() {
		int offsetX = c.frameMode == Client.ScreenMode.FIXED ? 0 : (c.frameWidth - getFixedMapArea().myWidth + 26);
		if (c.frameMode == Client.ScreenMode.FIXED) {
			c.aRSImageProducer_1164.initDrawingArea();
		}

		int i = c.minimapInt1 + c.minimapInt2 & 0x7ff;
		int j = 48 + Client.myPlayer.x / 32;
		int l2 = 464 - Client.myPlayer.y / 32;

		Point mapPoint = this.getMinimapPoint();

		c.configureMinimap(c.fixed() && !isCircularMinimap() ? 1 : 0);
		c.minimapImage.method352(151, i, c.anIntArray1229, 256 + c.minimapInt3, c.anIntArray1052, l2, 9 + mapPoint.y, 59 + offsetX + mapPoint.x, 146, j);

		for (int j5 = 0; j5 < c.anInt1071; j5++) {
			int k = (c.anIntArray1072[j5] * 4 + 2) - Client.myPlayer.x / 32;
			int i3 = (c.anIntArray1073[j5] * 4 + 2) - Client.myPlayer.y / 32;
			markMinimap(c.aClass30_Sub2_Sub1_Sub1Array1140[j5], k, i3, offsetX);

			//CUSTOM MINIMAP ICONS MAPFUNCTIONS
			markMinimap(c.mapFunctions[0], ((3656 - c.baseX) * 4 + 2) - Client.myPlayer.x / 32, ((3638 - c.baseY) * 4 + 2) - Client.myPlayer.y / 32, offsetX);
			markMinimap(c.mapFunctions[19], ((3652 - c.baseX) * 4 + 2) - Client.myPlayer.x / 32, ((3620 - c.baseY) * 4 + 2) - Client.myPlayer.y / 32, offsetX);
			markMinimap(c.mapFunctions[5], ((3698 - c.baseX) * 4 + 2) - Client.myPlayer.x / 32, ((3612 - c.baseY) * 4 + 2) - Client.myPlayer.y / 32, offsetX);
			markMinimap(c.mapFunctions[34], ((3686 - c.baseX) * 4 + 2) - Client.myPlayer.x / 32, ((3589 - c.baseY) * 4 + 2) - Client.myPlayer.y / 32, offsetX);
			markMinimap(c.mapFunctions[51], ((3686 - c.baseX) * 4 + 2) - Client.myPlayer.x / 32, ((3642 - c.baseY) * 4 + 2) - Client.myPlayer.y / 32, offsetX);
			markMinimap(c.mapFunctions[57], ((3668 - c.baseX) * 4 + 2) - Client.myPlayer.x / 32, ((3615 - c.baseY) * 4 + 2) - Client.myPlayer.y / 32, offsetX);
			markMinimap(c.mapFunctions[64], ((3681 - c.baseX) * 4 + 2) - Client.myPlayer.x / 32, ((3614 - c.baseY) * 4 + 2) - Client.myPlayer.y / 32, offsetX);
			markMinimap(c.mapFunctions[75], ((3672 - c.baseX) * 4 + 2) - Client.myPlayer.x / 32, ((3595 - c.baseY) * 4 + 2) - Client.myPlayer.y / 32, offsetX);
			markMinimap(c.mapFunctions[82], ((3671 - c.baseX) * 4 + 2) - Client.myPlayer.x / 32, ((3640 - c.baseY) * 4 + 2) - Client.myPlayer.y / 32, offsetX);
			markMinimap(c.mapFunctions[83], ((3667 - c.baseX) * 4 + 2) - Client.myPlayer.x / 32, ((3626 - c.baseY) * 4 + 2) - Client.myPlayer.y / 32, offsetX);
			markMinimap(c.mapFunctions[84], ((3657 - c.baseX) * 4 + 2) - Client.myPlayer.x / 32, ((3599 - c.baseY) * 4 + 2) - Client.myPlayer.y / 32, offsetX);
			markMinimap(c.mapFunctions[72], ((3679 - c.baseX) * 4 + 2) - Client.myPlayer.x / 32, ((3600 - c.baseY) * 4 + 2) - Client.myPlayer.y / 32, offsetX);
			markMinimap(c.mapFunctions[86], ((3694 - c.baseX) * 4 + 2) - Client.myPlayer.x / 32, ((3643 - c.baseY) * 4 + 2) - Client.myPlayer.y / 32, offsetX);

			markMinimap(c.mapFunctions[5], ((3673 - c.baseX) * 4 + 2) - Client.myPlayer.x / 32, ((3619 - c.baseY) * 4 + 2) - Client.myPlayer.y / 32, offsetX);
			markMinimap(c.mapFunctions[19], ((2734 - c.baseX) * 4 + 2) - Client.myPlayer.x / 32, ((3042 - c.baseY) * 4 + 2) - Client.myPlayer.y / 32, offsetX);
		//	markMinimap(c.mapFunctions[78], ((3106 - c.baseX) * 4 + 2) - Client.myPlayer.x / 32, ((3496 - c.baseY) * 4 + 2) - Client.myPlayer.y / 32, offsetX);
			markMinimap(c.mapFunctions[12], ((2717 - c.baseX) * 4 + 2) - Client.myPlayer.x / 32, ((3025 - c.baseY) * 4 + 2) - Client.myPlayer.y / 32, offsetX);
			markMinimap(c.mapFunctions[51], ((2714 - c.baseX) * 4 + 2) - Client.myPlayer.x / 32, ((3027 - c.baseY) * 4 + 2) - Client.myPlayer.y / 32, offsetX);
		//	markMinimap(c.mapFunctions[39], ((3078 - c.baseX) * 4 + 2) - Client.myPlayer.x / 32, ((3481 - c.baseY) * 4 + 2) - Client.myPlayer.y / 32, offsetX);

		}

		for (int k5 = 0; k5 < 104; k5++) {
			for (int l5 = 0; l5 < 104; l5++) {
				NodeList class19 = c.groundArray[c.plane][k5][l5];
				if (class19 != null) {
					int l = (k5 * 4 + 2) - Client.myPlayer.x / 32;
					int j3 = (l5 * 4 + 2) - Client.myPlayer.y / 32;
					markMinimap(c.mapDotItem, l, j3, offsetX);
				}
			}

		}

		for (int i6 = 0; i6 < c.npcCount; i6++) {
			Npc npc = c.npcArray[c.npcIndices[i6]];
			if (npc != null && npc.isVisible()) {
				try {
					NpcDefinition entityDef = npc.definition;
					if (entityDef.morphisms != null)
						entityDef = entityDef.morph();
					if (entityDef != null && entityDef.visibleOnMinimap && entityDef.containsActions) {
						int i1 = npc.x / 32 - Client.myPlayer.x / 32;
						int k3 = npc.y / 32 - Client.myPlayer.y / 32;
						markMinimap(c.mapDotNPC, i1, k3, offsetX);
					}
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		}

		for (int j6 = 0; j6 < c.playerCount; j6++) {
			Player player = c.playerArray[c.playerIndices[j6]];
			if (player != null && player.isVisible()) {
				int j1 = player.x / 32 - Client.myPlayer.x / 32;
				int l3 = player.y / 32 - Client.myPlayer.y / 32;
				boolean isFriend = false;
				long l6 = TextClass.longForName(player.name);
				for (int k6 = 0; k6 < c.friendsCount; k6++) {
					if (l6 != c.friendsListAsLongs[k6] || c.friendsNodeIDs[k6] == 0)
						continue;
					isFriend = true;
					break;
				}

				boolean isTeam = false;
				if (Client.myPlayer.team != 0 && player.team != 0 && Client.myPlayer.team == player.team)
					isTeam = true;

				try {
					for (int k2 = 23100; k2 <= 23600; k2++) {
						Widget inter = Widget.get(k2);
						if (inter == null) continue;
						String username = inter.message;
						if (username == null) continue;

						if (username.startsWith("@")) {
							String rankText = username.substring(0, username.indexOf('@', 1) + 1);
							username = username.substring(rankText.length());
						}

						if (username.equalsIgnoreCase(player.name)) {
							isTeam = true;
						}
					}
				} catch (Exception e) {
					e.printStackTrace();
				}

				if (isFriend)
					markMinimap(c.mapDotFriend, j1, l3, offsetX);
				else if (isTeam)
					markMinimap(c.mapDotTeam, j1, l3, offsetX);
				else
					markMinimap(c.mapDotPlayer, j1, l3, offsetX);
			}
		}

		if (c.anInt855 != 0 && Client.loopCycle % 20 < 10) {

			int offset_x = 0, offset_y = 0;
			if (Client.instance.frameMode == Client.ScreenMode.FIXED) {
				if (getChannelButtonType() == ChannelButtonType.REV_602) {
					offset_x = 16;
					offset_y = 1;
				}
			} else {
				if (Client.instance.frameMode == Client.ScreenMode.RESIZABLE) {
					offset_x = -7;
				}
			}

			if (c.anInt855 == 1 && c.anInt1222 >= 0 && c.anInt1222 < c.npcArray.length) {
				Npc npc = c.npcArray[c.anInt1222];
				if (npc != null) {
					int x = npc.x / 32 - Client.myPlayer.x / 32;
					int y = npc.y / 32 - Client.myPlayer.y / 32;
					method81(c.mapMarker, y + offset_y, x + offset_x, offsetX);
				}
			}
			if (c.anInt855 == 2) {
				int x = ((c.anInt934 - c.baseX) * 4 + 2) - Client.myPlayer.x / 32;
				int y = ((c.anInt935 - c.baseY) * 4 + 2) - Client.myPlayer.y / 32;
				method81(c.mapMarker, y + offset_y, x + offset_x, offsetX);
			}
			if (c.anInt855 == 10 && c.anInt933 >= 0 && c.anInt933 < c.playerArray.length) {
				Player player = c.playerArray[c.anInt933];
				if (player != null) {
					int x = player.x / 32 - Client.myPlayer.x / 32;
					int y = player.y / 32 - Client.myPlayer.y / 32;
					method81(c.mapMarker, y + offset_y, x + offset_x, offsetX);
				}
			}
		}
		if (c.destX != 0) {
			int j2 = (c.destX * 4 + 2) - Client.myPlayer.x / 32;
			int l4 = (c.destY * 4 + 2) - Client.myPlayer.y / 32;
			markMinimap(c.mapFlag, j2, l4, offsetX);
		}

		DrawingArea.drawPixels(97 + 34 + offsetX + mapPoint.x, 78 + 4 + mapPoint.y, 3, 3, 0xffffff);

		if (c.anInt1021 == 2 || c.anInt1021 == 3) {
			if(c.fixed()) {
				DrawingArea.fillCircle(97 + 34 + offsetX + mapPoint.x, 78 + 4 + mapPoint.y, 100, 0x000000);
			} else {
				DrawingArea.fillCircle(97 + 34 + offsetX + mapPoint.x - 3, 78 + 4 + mapPoint.y, 79, 0x000000);
			}
		}

		if (c.fixed()) {
			getFixedMapArea().drawSprite(offsetX, 0);
		} else {
			Point point = getResizeMapAreaPoint();
			getResizeMapArea().drawSprite(offsetX + point.x, 0 + point.y);
		}

		Point compassPoint = this.getCompassPoint();
		c.compass.method352(33, c.minimapInt1, c.anIntArray1057, 256, c.anIntArray968, 25, 4 + compassPoint.y, 34 + offsetX + compassPoint.x, 33, 25);

		if (ClientSettings.getBoolean("orbs_enabled")) {
			drawOrbs(offsetX);
		}

		onMinimapDraw();

		if (c.menuOpen) {
			c.drawMenu(516, 0);
		} else {
			c.drawSceneHover(516, 0);
		}

		if (c.frameMode == Client.ScreenMode.FIXED) {
			c.titleScreenImageProducer.initDrawingArea();
		}
	}

	public static int specialOrb = 0;

	private int specialEnabled = 0;
	private boolean specOrbHover;
	public void drawSpecialOrb(int offset) {
		boolean osrs = getOrbType() == OrbType.REV_474;
		int offsetX = osrs ? 0 : 4;
		int offsetY = osrs ? 0 : 13;

		if (!c.fixed()) {
			offsetX += getResizeOrbOffset().x;
			offsetY += getResizeOrbOffset().y;
		}

		Client.getSprite(specOrbHover ? 1248 : 1247).drawAdvancedSprite(43 + offset + offsetX, 133 + offsetY);
		Client.getSprite(specialEnabled == 0 ? 427 : 428).drawAdvancedSprite(69 + offset + offsetX, 137 + offsetY);
		Client.getSprite(1252).drawAdvancedSprite(74 + offset + offsetX, 142 + offsetY);

		double percent = specialOrb / (double) 100;

		Client.getSprite(49).height = (int) (26 * (1 - percent));
		Client.getSprite(49).drawSprite(70 + offset + offsetX, 138 + offsetY);
		c.smallText.drawCenteredText(getOrbTextColor((int) (percent * 100)), 57 + offset + offsetX, specialOrb + "", 160 + offsetY, true);
	}

	public void drawHint(int index, int x, int y) {
		if (c.gameframeHint == index) {
			hintAlpha[0] += (hintAlpha[1] == 0 ? 17 : -17);
			if (hintAlpha[1] == 0 && hintAlpha[0] >= 236) {
				hintAlpha[1] = 1;
			} else if (hintAlpha[1] == 1 && hintAlpha[0] <= 24) {
				hintAlpha[1] = 0;
			}
			Client.getSprite(469).drawTransparentSprite(x, y, hintAlpha[0]);
		}
	}

	public void drawOrbs(int offset) {
		boolean osrs = getOrbType() == OrbType.REV_474;
		Sprite orb = Client.getSprite(osrs ? 48 : c.fixed() ? 418 : 436);
		Sprite orbHover = Client.getSprite(osrs ? 180 : c.fixed() ? 419 : 437);

		Point[] points;

		if (osrs) {
			points = new Point[] {
					new Point(4 + offset, 41),
					new Point( 4 + offset, 41 + 35),
					new Point(12 + offset + 4, 41 + 45 + 22)};
		} else {
			if (c.fixed()) {
				points = new Point[] {
						new Point(170 + 4 + offset, 15),
						new Point(184 + 5 + offset, 55),
						new Point(156 + 5 + 26 + offset, 94)};
			} else {
				points = new Point[] {
						new Point(4 + offset, 41 + 5),
						new Point(5 + offset, 41 + 45 + 5),
						new Point(5 + 26 + offset, 41 + 45 + 36 + 5)};
			}
		}

		if (!c.fixed()) {
			for (Point point : points) {
				point.x += getResizeOrbOffset().x;
				point.y += getResizeOrbOffset().y;
			}
		}

		int[] data = {

				!ClientSettings.getBoolean("constitution") ? (int) Math.ceil(((double) c.currentStats[3]) / 10d) : c.currentStats[3], c.currentStats[5], c.energy
		};

		int[] maxData = {c.maxStats[3], c.maxStats[5], 100};

		int[] orbs = {c.settings[800] == 1 ? 55 : c.settings[800] == 2 ? 305 : 54, c.settings[801] == 1 ? 57 : 56, c.settings[173] == 1 ? 59 : 58};

		int[] icons = {osrs ? 50 : 429, c.settings[801] == 1 ? 304 : 51, c.settings[173] == 1 ? 53 : 52};

		for (int i = 0; i < points.length; i++) {
			Point p = points[i];
			(i > 0 && orb.hovered(p.x, p.y, c.frameMode == Client.ScreenMode.FIXED ? 516 : 0, 0) ? orbHover : orb).drawSprite(p.x, p.y);
		}

		RSFont font = c.newSmallFont;

		for (int i = 0; i < 3; i++) {
			int level = (int) (((double) data[i] / (double) maxData[i]) * 100D);
			double percent = level / 100D;
			int fill = 27 - (int) (percent * 27);
			Sprite orbFill = Client.getSprite(49);
			Sprite icon = Client.getSprite(icons[i]);
			Sprite regFill = Client.getSprite(orbs[i]);

			orbFill.myHeight = fill;
			orbFill.setTransparency(255, 255, 255);

			int x = points[i].x;
			int y = points[i].y;

			if (osrs || !c.fixed()) {
				regFill.drawSprite(x + 27, y + 3 + 1);
				orbFill.drawSprite(x + 28 - 1, y + 3 + 1);
			} else {
				regFill.drawSprite(x + 3, y + 3 + 1);
				orbFill.drawSprite(x + 3, y + 3 + 1);
			}

			int iconXOffset = osrs || !c.fixed() ? 0 : -24;
			int textXOffset = osrs || !c.fixed() ? 0 : 26;
			if (percent <= 0.45 && i != 3 && level != 0) {
				int speed = percent <= 0.25 ? 8 : 5;
				if (orbFadePos[i]) {
					orbFadeAlpha[i] += speed;
					if (orbFadeAlpha[i] >= 250)
						orbFadePos[i] = false;
				} else {
					orbFadeAlpha[i] -= speed;
					if (orbFadeAlpha[i] <= 20)
						orbFadePos[i] = true;
				}
				icon.drawTransparentSprite(x - (icon.myWidth / 2) + 40 + iconXOffset, y - (icon.myHeight / 2) + 17, orbFadeAlpha[i]);
			} else {
				icon.drawSprite(x - (icon.myWidth / 2) + 40 + iconXOffset, y - (icon.myHeight / 2) + 17);
			}

			font.drawCenteredString(String.valueOf(data[i]), x + 14 + textXOffset, y + 26, getOrbTextColor((int) level), 0);

		}

		// experience counter orb
		int offsetX = !osrs && !c.fixed() ? -2 : 0;
		int offsetY = osrs ? 0 : c.fixed() ? 24 : -6;

		if (!c.fixed()) {
			offsetX += getResizeOrbOffset().x;
			offsetY += getResizeOrbOffset().y;
		}

		if (osrs && Client.getSprite(160).hovered(2 + offset + offsetX, 22 + offsetY, c.frameMode == Client.ScreenMode.FIXED ? 516 : 0, 0)) {
			if (!ClientSettings.getBoolean("experience_counter")) {
				Client.getSprite(163).drawSprite(2 + offset + offsetX, 22 + offsetY);
			} else {
				Client.getSprite(162).drawSprite(2 + offset + offsetX, 22 + offsetY);
			}
		} else {
			if (!ClientSettings.getBoolean("experience_counter")) {
				Client.getSprite(osrs ? 160 : 420).drawSprite(2 + offset + offsetX, 22 + offsetY);
			} else {
				Client.getSprite(osrs ? 161 : 421).drawSprite(2 + offset + offsetX, 22 + offsetY);
			}
		}

		int coinX = offset;
		int coinY = 85;
		if (!c.fixed()) {
			coinY += 72;
			coinX += 144;
		} else {
			if (getVersion() < 500) {
				coinY += 52;
			}
		}

		String name = coinPouchOpen ? "money_pouch_open" : "money_pouch_closed";
		int x = coinPouchOpen ? coinX - 50 : coinX - 1;
		int y = coinY;

		if (c.fixed()) {
			if (Client.getSprite(name).hovered(x, y, c.fixed() ? 516 : 0, 0)) {
				Client.getSprite(name + "_hover").drawSprite(x, y);
			} else {
				Client.getSprite(name).drawSprite(x, y);
			}
		}

		// World map
		if (Client.instance.fixed()) {
			if (!osrs) {
				if (Client.getSprite(416).hovered(10, 124, 516, 0)) {
					Client.getSprite(417).drawSprite(10, 124);
				} else {
					Client.getSprite(416).drawSprite(10, 124);
				}
				drawHint(2, 13, 96);
			} else {
				if (Client.getSprite(459).hovered(200, 15, 516, 0)) {
					Client.getSprite(460).drawSprite(200, 15);
				} else {
					Client.getSprite(459).drawSprite(200, 15);
				}
				drawHint(2, 205, 0);
			}
		} else {
			int offset1 = c.frameWidth - 54;
			if (!osrs) {
				if (Client.getSprite(457).hovered(10 + offset1, 0, 0, 0)) {
					Client.getSprite(458).drawSprite(10 + offset1, 0);
				} else {
					Client.getSprite(457).drawSprite(10 + offset1, 0);
				}
				drawHint(2, 10 + offset1 + 8, -6);
			} else {
				if (Client.getSprite(459).hovered(14 + offset1, 6, 0, 0)) {
					Client.getSprite(460).drawSprite(14 + offset1, 6);
				} else {
					Client.getSprite(459).drawSprite(14 + offset1, 6);
				}
				drawHint(2, 14 + offset1 + 5, -6);
			}
		}
	}


	public void drawCoinsInPouch() {
		int offsetX = c.frameMode == Client.ScreenMode.FIXED ? 0 : (c.frameWidth - getFixedMapArea().myWidth + 26);
		int coinX = c.fixed() ? c.frameWidth - 319 : offsetX - 66;
		int coinY = 85 + (!c.fixed() ? 3 : 0);

		if (!c.fixed()) {
			coinY += 72;
			coinX += 144;
		} else {
			if (getVersion() < 500) {
				coinY += 52;
			}
		}

		if (coinPouchOpen) {
			Client.getSprite("money_pouch_open").drawSprite(coinX + 23, coinY - 4);
		} else {
			Client.getSprite("money_pouch_closed").drawSprite(coinX + 64, coinY - 4);
		}

		String name = coinPouchOpen ? "money_pouch_open" : "money_pouch_closed";

		if (!c.fixed()) {
			int mod = coinPouchOpen ? 23 : 64;
			if (Client.getSprite(name).hovered(coinX + mod, coinY - 4, c.fixed() ? 516 : 0, 0)) {
				Client.getSprite(name + "_hover").drawSprite(coinX + mod, coinY - 4);
			}
		} else {
			int fixedX = 0;
			int fixedY = 85;
			if (getVersion() < 500) {
				fixedY += 52;
			}

			int x = coinPouchOpen ? fixedX - 50 : fixedX - 4;
			int y = fixedY;
			int mod = coinPouchOpen ? 23 : 64;
			if (Client.getSprite(name).hovered(x, y, c.fixed() ? 516 : 0, 0)) {
				Client.getSprite(name + "_hover").drawSprite(coinX + mod, coinY - 4);
			}
		}

		if (coinPouchOpen) {
			int color = c.coinsInPouch >= 10_000_000 ? 0x00FF80 : c.coinsInPouch >= 100_000 ? 0xFFFFFF : 0xFFFF00;
			String coins = String.valueOf(c.coinsInPouch);

			if (c.coinsInPouch >= 10_000_000)
				coins = String.valueOf(c.coinsInPouch / 1_000_000) + "M";
			else if (c.coinsInPouch >= 100_000)
				coins = String.valueOf(c.coinsInPouch / 1_000) + "K";

			c.newSmallFont.drawCenteredString(coins, coinX + 45, coinY + 22, color, 0);
		}
	}


	public void markMinimap(Sprite sprite, int i, int j, int offsetX) {
		Point mapPoint = this.getMinimapPoint();
		int k = c.minimapInt1 + c.minimapInt2 & 0x7ff;
		int l = i * i + j * j;
		if (l > 6400)
			return;
		int i1 = Model.modelIntArray1[k];
		int j1 = Model.modelIntArray2[k];
		i1 = (i1 * 256) / (c.minimapInt3 + 256);
		j1 = (j1 * 256) / (c.minimapInt3 + 256);
		int k1 = j * i1 + i * j1 >> 16;
		int l1 = j * j1 - i * i1 >> 16;
		try {
			int x = ((94 + k1) - sprite.anInt1444 / 2) + 4 + 34 + offsetX + mapPoint.x;
			int y = 83 - l1 - sprite.anInt1445 / 2 - 4 + 4 + mapPoint.y;
			sprite.drawSprite(x, y);
		} catch (Exception e) {
		}
	}

	public void method81(Sprite sprite, int j, int k, int offsetX) {
		Point mapPoint = this.getMinimapPoint();
		int l = k * k + j * j;
		if (l > 4225 && l < 0x15f90) {
			int i1 = c.minimapInt1 + c.minimapInt2 & 0x7ff;
			int j1 = Model.modelIntArray1[i1];
			int k1 = Model.modelIntArray2[i1];
			j1 = (j1 * 256) / (c.minimapInt3 + 256);
			k1 = (k1 * 256) / (c.minimapInt3 + 256);
		} else {
			markMinimap(sprite, k + mapPoint.y, j, offsetX + mapPoint.x);
		}
	}

	public int getOrbTextColor(int statusInt) {
		if (statusInt >= 75 && statusInt <= Integer.MAX_VALUE)
			return 0x00FF00;
		else if (statusInt >= 50 && statusInt <= 74)
			return 0xFFFF00;
		else if (statusInt >= 25 && statusInt <= 49)
			return 0xFF981F;
		else
			return 0xFF0000;
	}

	public enum ChannelButtonType {
		REV_317,
		REV_474,
		REV_602
	}


	public enum OrbType {
		REV_474,
		REV_602
	}
}
