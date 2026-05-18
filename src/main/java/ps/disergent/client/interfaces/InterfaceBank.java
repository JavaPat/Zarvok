package ps.disergent.client.interfaces;

import java.util.Arrays;

import ps.disergent.client.Client;
import ps.disergent.client.TextDrawingArea;

public class InterfaceBank extends Interface {

	public static final int BANK_INTERFACE = 5382;

	public static final int TAB_CAPACITY = 100;

	public static final int TABS = 9;

	public static void addHoverBox(int id, int ParentID, String text, String text2, int configId, int configFrame) {
		Widget rsi = Widget.addInterface(id);
		rsi.id = id;
		rsi.parentID = ParentID;
		rsi.type = 8;
		rsi.aString228 = text;
		rsi.message = text2;
		rsi.anIntArray245 = new int[1];
		rsi.anIntArray212 = new int[1];
		rsi.anIntArray245[0] = 1;
		rsi.anIntArray212[0] = configId;
		rsi.valueIndexArray = new int[1][3];
		rsi.valueIndexArray[0][0] = 5;
		rsi.valueIndexArray[0][1] = configFrame;
		rsi.valueIndexArray[0][2] = 0;
	}

	public static void addHover(int i, int aT, int cT, int hoverid, int spriteId, int W, int H, String tip) {
		Widget hover = Widget.addInterface(i);
		hover.id = i;
		hover.parentID = i;
		hover.type = 5;
		hover.atActionType = aT;
		hover.contentType = cT;
		hover.hoverType = hoverid;
		hover.disabledSprite = Client.getSprite(spriteId);
		hover.enabledSprite = Client.getSprite(spriteId);
		hover.width = W;
		hover.height = H;
		hover.tooltip = tip;
	}

	public static void addHovered(int i, int spriteId, int w, int h, int IMAGEID) {
		Widget hover = Widget.addInterface(i);
		hover.parentID = i;
		hover.id = i;
		hover.type = 0;
		hover.atActionType = 0;
		hover.width = w;
		hover.height = h;
		hover.isMouseoverTriggered = true;
		hover.hoverType = -1;
		addSprite(IMAGEID, spriteId);
		Widget.setChildren(1, hover);
		Widget.setBounds(IMAGEID, 0, 0, 0, hover);
	}

	public static void addSprite(int ID, int spriteId1, int spriteId2, int configId, int configFrame) {
		Widget Tab = Widget.addInterface(ID);
		Tab.id = ID;
		Tab.parentID = ID;
		Tab.type = 5;
		Tab.atActionType = 0;
		Tab.contentType = 0;
		Tab.width = 512;
		Tab.height = 334;
		Tab.opacity = (byte) 0;
		Tab.hoverType = -1;
		Tab.anIntArray245 = new int[1];
		Tab.anIntArray212 = new int[1];
		Tab.anIntArray245[0] = 1;
		Tab.anIntArray212[0] = configId;
		Tab.valueIndexArray = new int[1][3];
		Tab.valueIndexArray[0][0] = 5;
		Tab.valueIndexArray[0][1] = configFrame;
		Tab.valueIndexArray[0][2] = 0;
		Tab.disabledSprite = Client.getSprite(spriteId1);
		Tab.enabledSprite = Client.getSprite(spriteId2);
	}

	public static void addBankHover(int interfaceID, int actionType, int hoverid, int spriteId, int spriteId2, int Width, int Height, int configFrame, int configId, String Tooltip,
																	int hoverId2, int hoverSpriteId, int hoverSpriteId2, int hoverId3, String hoverDisabledText, String hoverEnabledText, int X, int Y) {
		Widget hover = Widget.addInterface(interfaceID);
		hover.id = interfaceID;
		hover.parentID = interfaceID;
		hover.type = 5;
		hover.atActionType = actionType;
		hover.contentType = 0;
		hover.opacity = 0;
		hover.hoverType = hoverid;
		hover.disabledSprite = Client.getSprite(spriteId);
		hover.enabledSprite = Client.getSprite(spriteId2);
		hover.width = Width;
		hover.tooltip = Tooltip;
		hover.height = Height;
		hover.anIntArray245 = new int[1];
		hover.anIntArray212 = new int[1];
		hover.anIntArray245[0] = 1;
		hover.anIntArray212[0] = configId;
		hover.valueIndexArray = new int[1][3];
		hover.valueIndexArray[0][0] = 5;
		hover.valueIndexArray[0][1] = configFrame;
		hover.valueIndexArray[0][2] = 0;
		hover = Widget.addInterface(hoverid);
		hover.parentID = hoverid;
		hover.id = hoverid;
		hover.type = 0;
		hover.atActionType = 0;
		hover.width = 550;
		hover.height = 334;
		hover.isMouseoverTriggered = true;
		hover.hoverType = -1;
		addSprite(hoverId2, hoverSpriteId, hoverSpriteId2, configId, configFrame);
		addHoverBox(hoverId3, interfaceID, hoverDisabledText, hoverEnabledText, configId, configFrame);
		Widget.setChildren(2, hover);
		Widget.setBounds(hoverId2, 15, 60, 0, hover);
		Widget.setBounds(hoverId3, X, Y, 1, hover);
	}

	public static void addBankHover1(int interfaceID, int actionType, int hoverid, int spriteId, int Width, int Height, String Tooltip, int hoverId2, int hoverSpriteId, int hoverId3,
																	 String hoverDisabledText, int X, int Y) {
		Widget hover = Widget.addInterface(interfaceID);
		hover.id = interfaceID;
		hover.parentID = interfaceID;
		hover.type = 5;
		hover.atActionType = actionType;
		hover.contentType = 0;
		hover.opacity = 0;
		hover.hoverType = hoverid;
		hover.disabledSprite = Client.getSprite(spriteId);
		hover.width = Width;
		hover.tooltip = Tooltip;
		hover.height = Height;
		hover = Widget.addInterface(hoverid);
		hover.parentID = hoverid;
		hover.id = hoverid;
		hover.type = 0;
		hover.atActionType = 0;
		hover.width = 550;
		hover.height = 334;
		hover.isMouseoverTriggered = true;
		hover.hoverType = -1;
		addSprite(hoverId2, hoverSpriteId, hoverSpriteId, 0, 0);
		addHoverBox(hoverId3, interfaceID, hoverDisabledText, hoverDisabledText, 0, 0);
		Widget.setChildren(2, hover);
		Widget.setBounds(hoverId2, 15, 60, 0, hover);
		Widget.setBounds(hoverId3, X, Y, 1, hover);
	}

	@Override
	public void load(TextDrawingArea[] fonts) {
		int newChildren = 2 + 10 + 10 + 1;//additions to bank
		int newChildrenStartNumber = 20;

		Widget inter = Widget.replaceInterface(5292);
		Widget.setChildren(20 + newChildren, inter);

		addSprite(5293, 60);
		Widget.setBounds(5293, 12, 2, 0, inter);

		addHover(5384, 3, 0, 5380, 289, 21, 21, "Close Window");
		addHovered(5380, 290, 21, 21, 5379);

		Widget.setBounds(5384, 472, 9, 3, inter);
		Widget.setBounds(5380, 472, 9, 4, inter);

		//addHover(5294, 4, 0, 5295, 63, 114, 25, "Set A  Bank PIN");
		//addHovered(5295, 64, 114, 25, 5296);
		addText(5294, "%1", 0xFD9639, true, true, 0, fonts, 0, 0, 1, 1);
		addText(5295, Integer.toString(TABS * TAB_CAPACITY), 0xFD9639, true, true, 0, fonts, 0, 0, 1, 1);
		addText(32025, "", 0xFD9639, true, true, 0, fonts, 3, 0, 1, 1);

		Widget child = Widget.get(5294);
		child.valueIndexArray = new int[1][3];
		child.valueIndexArray[0][0] = 23;
		child.valueIndexArray[0][1] = 5382;
		child.valueIndexArray[0][2] = 0;

		Widget.setBounds(5294, 32, 7, 5, inter);
		Widget.setBounds(5295, 32, 19, 6, inter);

		//addBankHover(32000, 4, 32001, 65, 68, 35, 25, 304, 1, "Swap Mode", 32002, 67, 66, 32003, "Switch to insert items \nmode", "Switch to swap items \nmode.", 12, 20);
		Widget.setBounds(32000, 25, 285, 7, inter);
		Widget.setBounds(32001, 10, 225, 8, inter);

		addBankHover(32004, 4, 32005, 73, 73, 36, 36, 0, 1, "Search", 32006, 73, 73, 32007, "Click here to search your \nbank", "Click here to search your \nbank", 12, 20);
		Widget.setBounds(32004, 386, 291, 9, inter);
		Widget.setBounds(32005, 386 - 15, 291 - 60, 10, inter);

		//addBankHover(32008, 4, 32005, 73, 36, 36, 25, 0, 1, "Search", 32006, 73, 73, 32007, "Click here to search your \nbank", "Click here to search your \nbank", 12, 20);
		//addBankHover(32008, 4, 32009, 69, 71, 35, 25, 115, 1, "Switch withdrawal mode", 32010, 70, 72, 32011, "Switch to note withdrawal \nmode", "Switch to item withdrawal \nmode", 12, 20);
		Widget.setBounds(32008, 240, 285, 11, inter);
		Widget.setBounds(32009, 225, 225, 12, inter);

		addBankHover1(32012, 5, 32013, 77, 36, 36, "Deposit carried tems", 32014, 78, 32015, "Empty your backpack into\nyour bank", 0, 20);
		Widget.setBounds(32012, 422, 291, 13, inter);
		Widget.setBounds(32013, 422 - 15, 291 - 60, 14, inter);

		addBankHover1(32016, 5, 32017, 79, 36, 36, "Deposit worn items", 32018, 80, 32019, "Empty the items your are\nwearing into your bank", 0, 20);
		Widget.setBounds(32016, 458, 291, 15, inter);
		Widget.setBounds(32017, 458 - 15, 291 - 60, 16, inter);

		addConfigButton(32020, 5292, "81", "82", 36, 36, "Always set placeholders", 0, 4, 32020 - 30_000);
		Widget.addHoverButtonWSpriteLoader(32021, 81, 36, 36, "Release all placeholders", 0, -1, 5);

		Widget.setBounds(32020, 164, 291, 18, inter);
		Widget.setBounds(32021, 164, 291, 17, inter);

		Widget presetsParent = Widget.addInterface(32026);
		Widget.setChildren(1, presetsParent);
		addButton(32027, 1082, "Edit presets");

		Widget.setBounds(32027, 0, 0, 0, presetsParent);
		Widget.setBounds(32026, 350, 291, 19, inter);


		Widget.setBounds(5383, 178, 12, 1, inter);
		Widget.setBounds(5385, -4, 78, 2, inter);
		Widget.get(5383).centerText = true;

		//new children here
		addItemContainer(31976, 8, 1, new String[] {"Switch to tab", null, null, null, null}, 8, 10);
		Widget.get(31976).shiftInvLeft = true;
		Widget.get(31976).aBoolean259 = true;
		Widget.get(31976).hideInvStackSizes = true;

		addItemContainer(31976 + 11, 1, 1, new String[] {null, null, null, null, null}, 15, 10);
		//RSInterface.get(31976 + 11).inv[0] = 0;

		Widget.get(31976).invItemSprite = Client.getSprite(93);
		Widget.get(31976).invNoItemSprite = Client.getSprite(94);
		Widget.get(31976).invItemSprite.drawOffsetX = -4;
		Widget.get(31976).invItemSprite.drawOffsetY = -2;
		Widget.get(31976).invNoItemSprite.drawOffsetX = -4;
		Widget.get(31976).invNoItemSprite.drawOffsetY = -2;

		inter.child(newChildrenStartNumber, 31976, 100, 39);
		newChildrenStartNumber++;

		addButton(31977, 38, 38, "Switch to main tab");
		inter.child(newChildrenStartNumber, 31977, 56, 40);
		newChildrenStartNumber++;

		for (int i = 0; i < 9; i++) {
			addConfigSprite(31978 + i, 96, -1, 456 + i, 0);
			inter.child(newChildrenStartNumber, 31978 + i, 56 + (i * 40), 74);
			newChildrenStartNumber++;
		}

		inter.child(newChildrenStartNumber, 31976 + 11, 60, 44);
		newChildrenStartNumber++;

		//old bank buttons

		inter.child(newChildrenStartNumber, 5390, 40, 290);//button1 above text
		newChildrenStartNumber++;

		inter.child(newChildrenStartNumber, 8130, 16, 298);//button1
		newChildrenStartNumber++;
		inter.child(newChildrenStartNumber, 8133, 16 + 22, 298 + 11);//button1 text
		newChildrenStartNumber++;

		inter.child(newChildrenStartNumber, 8131, 86, 298);//button2
		newChildrenStartNumber++;
		inter.child(newChildrenStartNumber, 8132, 86 + 20, 298 + 11);//button2 text
		newChildrenStartNumber++;

		inter.child(newChildrenStartNumber, 5388, 264 - 20, 292);//button2 above text
		newChildrenStartNumber++;

		inter.child(newChildrenStartNumber, 5387, 226 - 20, 298);//button3
		newChildrenStartNumber++;
		inter.child(newChildrenStartNumber, 5389, 226 - 20 + 22, 298 + 11);//button3 text
		newChildrenStartNumber++;

		inter.child(newChildrenStartNumber, 5386, 296 - 20, 298);//button4
		newChildrenStartNumber++;
		inter.child(newChildrenStartNumber, 5391, 296 - 20 + 22, 298 + 11);//button4 text
		newChildrenStartNumber++;

		inter.child(newChildrenStartNumber, 32025, 32, 7);
		newChildrenStartNumber++;


		//end old bank buttons

		inter = Widget.get(5385);
		inter.height = 211;
		inter.width = 480;
		inter.scrollMax = 380 * (TAB_CAPACITY / 100);
		int capacity = TABS * TAB_CAPACITY;
		inter.inv = new int[capacity];
		inter.stacks = new int[capacity];
		inter.itemOpacity = new int[capacity];
		Arrays.fill(inter.itemOpacity, -1);

		inter = Widget.get(5382);
		inter.parentID = 5385;
		inter.itemSearch = true;
		inter.width = 10;
		
		inter.invSpritePadX = 12;
		inter.invSpritePadY = 0;
		inter.height = 90;
		inter.inv = new int[capacity];
		inter.stacks = new int[capacity];
		inter.itemOpacity = new int[capacity];
		Arrays.fill(inter.itemOpacity, -1);
		inter.invClearWhiteSpace = false;
		inter.invClearWhiteSpaceSeperator = Client.getSprite(104);
		inter.invWhiteSpaceSeperatorCutoff = 100 * (TAB_CAPACITY / 100);
	}

	@Override
	public boolean button(int button) {
		if (button == 32004) {
			Client.instance.openPromptForInput("Enter an item to search for");
			Widget.get(5385).scrollPosition = 0;
		}
		return false;
	}

	@Override
	public boolean configPacketReceived(int config, int value) {
		if (config >= 456 && config <= 456 + 9) {

			if (value == 1) {
				Widget.get(5385).scrollPosition = 0;
				Widget.get(5385).invStartIndex = (config - 456) * TAB_CAPACITY;

				if (config == 456) {
					Widget.get(5382).invClearWhiteSpace = true;
					Widget.get(5382).invDynamicScrollbar = true;
					Widget.get(5382).invDefaultScrollMax = 212;
				} else {
					Widget.get(5382).invClearWhiteSpace = false;
					Widget.get(5382).invDynamicScrollbar = false;
					Widget.get(5385).scrollMax = 380 * (TAB_CAPACITY / 100);
				}
			}
		}

		return false;
	}



	@Override
	public boolean configButtonClicked(int config, int value) {
		// TODO Auto-generated method stub
		return false;
	}

}
