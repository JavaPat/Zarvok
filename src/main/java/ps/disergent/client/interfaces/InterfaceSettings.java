package ps.disergent.client.interfaces;

import ps.disergent.client.Client;
import ps.disergent.client.ClientSettings;
import ps.disergent.client.Sprite;
import ps.disergent.client.TextDrawingArea;
import ps.disergent.client.gameframes.*;

public class InterfaceSettings extends Interface {

	public static final int SETTINGS_CONTAINER = 57_750;

	public static final int SETTINGS_SUB_1 = 52_000;
	public static final int SETTINGS_SUB_5 = 52_200;

	public static final int SETTINGS_SUB_2 = 52_025;

	public static final int SETTINGS_SUB_3 = 52_050;

	public static final int SETTINGS_SUB_4 = 52_075;

	public static final int ADVANCED_OPTIONS = 52_100;
	
	

	public static Object[][] buttonConfigs;

	public static void onUpdated(String string) {
		if (string.equals("hd_minimap")) {
			if (Client.loggedIn) {
				Client.instance.loadingStage = 1;
			}
		} else if (string.equals("gameframe")) {
			int gameframe = ClientSettings.getInt("gameframe");
			if (gameframe == 602) {
			Client.instance.setGameframe(new Gameframe602());
			

			} else if (gameframe == 525) {
				Client.instance.setGameframe(new Gameframe525());
				

			} else if (gameframe == 474) {
				Client.instance.setGameframe(new Gameframe474());
			

			} else if (gameframe == 459) {
				Client.instance.setGameframe(new Gameframe459());
			} else if (gameframe == 317) {
				Client.instance.setGameframe(new Gameframe317());
			}
		} else if (string.equals("resizable_pov")) {
			if (Client.instance.fixed()) {
				Client.instance.pushMessage("This setting only effects resizable mode.", 0, "");
			}
		} else if (string.equals("screen_mode")) {
			int mode = ClientSettings.getInt("screen_mode");
			if (mode == 0) {
				Client.instance.frameMode(Client.ScreenMode.FIXED);
			} else if (mode == 1) {
				Client.instance.frameMode(Client.ScreenMode.RESIZABLE);
				if (ClientSettings.getInt("screen_width") > 0 && ClientSettings.getInt("screen_height") > 0) {
					Client.instance.refreshFrameSize(false, ClientSettings.getInt("screen_width"), ClientSettings.getInt("screen_height"), true, false);
				}
			}
		}
	}

	public static void updateConfigs() {
		Widget.get(SETTINGS_CONTAINER).children[0] = SETTINGS_SUB_5;
		Client.instance.settings[1075] = 0;

		int[] configs = Client.instance.settings;
		for (Object[] objects : buttonConfigs) {
			int opcode = Integer.parseInt("" + objects[0]);
			int config = Integer.valueOf("" + objects[1]);
			String key = String.valueOf(objects[2]);
			onUpdated(key);
			if (opcode == 0) {
				configs[config] = getBinary(key);
			} else if (opcode == 1) {
				int count = Integer.parseInt("" + objects[3]);
				int keyValue = ClientSettings.getInt(key);
				for (int i = 4; i < 4 + count; i++) {
					int indexValue = Integer.parseInt("" + objects[i]);
					if (indexValue == keyValue) {
						configs[config] = i - 4;
						break;
					}
				}
			}
		}
	}

	public static int getBinary(String string) {
		return ClientSettings.getBoolean(string) ? 1 : 0;
	}

	@Override
	public void load(TextDrawingArea[] fonts) {
		Widget inter = Widget.addInterface(50_700);
		int child1 = 50_701;

		// Screen
		addConfigButton(child1, inter.id, 340, 341, 40, 40, "Quickshops", 0, 4, 1075);
		Widget.get(child1).clickingChangesConfig = false;
		child1++;
		addSprite(child1, 6607);
		child1++;

		// Sound

		addConfigButton(child1, inter.id, 340, 341, 40, 40, "Settings", 1, 4, 1075);
		Widget.get(child1).clickingChangesConfig = false;
		child1++;
		addSprite(child1, 342);
		child1++;

		// Chat
		addConfigButton(child1, inter.id, 340, 341, 40, 40, "Chat", 2, 4, 1075);
		Widget.get(child1).clickingChangesConfig = false;
		child1++;
		addSprite(child1, 600);
		child1++;

		// Controls
		addConfigButton(child1, inter.id, 340, 341, 40, 40, "Controls", 3, 4, 1075);
		Widget.get(child1).clickingChangesConfig = false;
		child1++;
		addSprite(child1, 345);
		child1++;

		// Container background
		addSprite(child1, 339);
		child1++;

		// House settings sprite
		addSprite(child1, 6612);
		child1++;

		// Bonds button
		addButton(child1, 340, "Donator Deals");
		child1++;
		addSprite(child1, 6634);
		child1++;

		// Create the container that holds the sub interfaces
		Widget container = Widget.addInterface(SETTINGS_CONTAINER);
		container.setChildren(1);
		container.child(0, SETTINGS_SUB_1, 0, 0);

		int child2 = 50_701;
		inter.setChildren(10 + (child1 - child2) - 3);
		int childIndex = 0;
		int bof = 44;
		int boy = 221;

		// Accept aid
		int buttonX = 8;
		inter.child(childIndex, 12464, buttonX, boy);
		childIndex++;
		inter.child(childIndex, 949, buttonX + 4, boy + 6);
		childIndex++;

		// Energy
		buttonX = 8 + bof;
		inter.child(childIndex, 152, buttonX, boy);
		childIndex++;
		inter.child(childIndex, 947, buttonX + 11, boy + 4);
		childIndex++;
		inter.child(childIndex, 149, buttonX + 6, boy + 22);
		childIndex++;

		// House settings
		buttonX = 8 + bof + bof;

		/*
		 addConfigButton(957, 904, 385, 386, 40, 40,
				"Toggle-Split Private Chat", 1, 5, 287);
		 */
		addConfigButton(19156, inter.id, 340, 341, 40, 40, "Toggle Others pets", 3, 4, 2999);
		inter.child(childIndex, 19156, buttonX, boy);
		childIndex++;
		//inter.child(childIndex, 19157, buttonX + 5, boy + 4);
		//childIndex++;

		// Screen
		buttonX = 8;
		inter.child(childIndex, child2, buttonX, 4);
		childIndex++;
		child2++;
		inter.child(childIndex, child2, buttonX + 4, 4 + 4);
		childIndex++;
		child2++;

		// Sound
		buttonX = 8 + bof;
		inter.child(childIndex, child2, buttonX, 4);
		childIndex++;
		child2++;
		inter.child(childIndex, child2, buttonX + 4, 4 + 4);
		childIndex++;
		child2++;

		// Chat
		buttonX = 8 + bof + bof;
		inter.child(childIndex, child2, buttonX, 4);
		childIndex++;
		child2++;
		inter.child(childIndex, child2, buttonX + 4, 4 + 4);
		childIndex++;
		child2++;

		// Controls
		buttonX = 8 + bof + bof + bof;
		inter.child(childIndex, child2, buttonX, 4);
		childIndex++;
		child2++;
		inter.child(childIndex, child2, buttonX + 6, 4 + 4);
		childIndex++;
		child2++;

		// Current interface container
		inter.child(childIndex, child2, 2, 45);
		childIndex++;
		child2++;

		// House sprite re-added
		buttonX = 8 + bof + bof;
		inter.child(childIndex, child2, buttonX + 5, boy + 4);
		childIndex++;
		child2++;

		// Bonds
		buttonX = 8 + bof + bof + bof;
		inter.child(childIndex, child2, buttonX, boy);
		childIndex++;
		child2++;
		inter.child(childIndex, child2, buttonX + 4, boy + 4);
		childIndex++;
		child2++;

		inter.child(childIndex, SETTINGS_CONTAINER, 2, 45);
		childIndex++;

		loadSub1(fonts);
		loadSub2(fonts);
		loadSub3(fonts);
		loadSub4(fonts);
		loadSub5(fonts);
		loadAdvancedSettings(fonts);
	}
	public void loadSub5(TextDrawingArea[] fonts) {
	    Widget inter = Widget.addInterface(SETTINGS_SUB_5);

	    int id = SETTINGS_SUB_5 + 1;

	    // Title
	    addText(id, "Quick shops", ColorConstants.LIMEGREEN1, false, true, 2, fonts, 2, 0, 1, 1);
	    int titleId = id++;
	    
	    // Scroll container
	    int scrollId = id++;
	    Widget scroll = Widget.addInterface(scrollId);
	    scroll.width = 180-15;
	    scroll.height = 150-5;
	    scroll.scrollMax = 260; // raise if you add more rows

	    // Button data
	    String[] names = {
	        "N/A", "N/A", "N/A",
	        "N/A", "N/A", "N/A",
	        "N/A", "N/A", "N/A",
	        "N/A", "N/A", "N/A",
	        "N/A", "N/A", "N/A",
	        "Extras 1", "Extras 2", "Extras 3"
	    };

	    int[] colors = {
	        ColorConstants.YELLOW1, ColorConstants.YELLOW1, ColorConstants.YELLOW1,
	        ColorConstants.YELLOW1, ColorConstants.YELLOW1, ColorConstants.YELLOW1,
	        ColorConstants.YELLOW1, ColorConstants.YELLOW1, ColorConstants.YELLOW1,
	        ColorConstants.YELLOW1, ColorConstants.YELLOW1, ColorConstants.YELLOW1,
	        ColorConstants.YELLOW1, ColorConstants.YELLOW1, ColorConstants.YELLOW1,
	        ColorConstants.YELLOW1, ColorConstants.YELLOW1, ColorConstants.YELLOW1
	    };

	    String[] tooltips = {
	        "click", "click", "click",
	        "click", "click", "click",
	        "click", "click", "click",
	        "click", "click", "click",
	        "click", "click", "click",
	        "click", "click", "click"
	    };

	    int buttonCount = names.length;
	    scroll.setChildren(buttonCount * 2);

	    int child = 0;

	    int startX = 8;
	    int startY = 6;

	    int buttonW = 40;
	    int buttonH = 40;

	    int colSpacing = 52;   // space between columns
	    int rowSpacing = 52;   // space between rows

	    int textOffsetX = 20;  // centers text under button
	    int textOffsetY = 10;

	    for (int i = 0; i < buttonCount; i++) {
	        int col = i % 3;
	        int row = i / 3;

	        int x = startX + (col * colSpacing);
	        int y = startY + (row * rowSpacing);

	        // Button using sprite 944 (40x40)
	        addButton(id, 944, tooltips[i]);
	        int buttonId = id++;
	        
	        // Label under button
	        addText(id, names[i], colors[i], true, true, 2, fonts, 0, 0, 1, 1);
	        int textId = id++;

	        scroll.child(child++, buttonId, x, y);
	        scroll.child(child++, textId, x + textOffsetX, y + textOffsetY);
	    }

	    // Main interface children
	    inter.setChildren(2);
	    inter.child(0, titleId, 40, 5);
	    inter.child(1, scrollId, 0, 25);
	}
	public void loadSub1(TextDrawingArea[] fonts) {
		Widget inter = Widget.addInterface(SETTINGS_SUB_1);
		int child1 = SETTINGS_SUB_1 + 1;

		addButton(child1, 347, "Open Advanced Options");
		child1++;

		addText(child1, "-View Extra Settings", ColorConstants.LIMEGREEN1, false, true, 2, fonts, 2, 0, 1, 1);
		child1++;

		// Screen mode buttons
		addConfigButton(child1, inter.id, 333, 335, 62, 54, "Fixed Screen", 0, 4, 1071);
		Widget.get(child1).clickingChangesConfig = false;
		child1++;
		addConfigButton(child1, inter.id, 334, 336, 62, 54, "Resizeable Screen", 1, 4, 1071);
		Widget.get(child1).clickingChangesConfig = false;
		child1++;

		int child2 = SETTINGS_SUB_1 + 1;
		inter.setChildren(0 + (child1 - child2));
		int child3 = 0;

		// Brightness
	/*	int brightnessY = 20;
		int brightnessX = 15;
		inter.child(child3, 905, brightnessX + 4, brightnessY - 9);
		child3++;
		inter.child(child3, 906, brightnessX + 40, brightnessY);
		child3++;
		inter.child(child3, 908, brightnessX + 65, brightnessY);
		child3++;
		inter.child(child3, 910, brightnessX + 90, brightnessY);
		child3++;
		inter.child(child3, 912, brightnessX + 115, brightnessY);
		child3++;
*/
		// "Advanced options"
		inter.child(child3, child2, 22, 122);
		child3++;
		child2++;
		inter.child(child3, child2, 22 + 3, 122 + 8);
		child3++;
		child2++;

		// Screen modes
		inter.child(child3, child2, 22, 75 - 24);
		child3++;
		child2++;
		inter.child(child3, child2, 22 + 78, 75 - 24);
		child3++;
		child2++;
	}

	public void loadSub2(TextDrawingArea[] fonts) {
		
		Widget inter = Widget.addInterface(SETTINGS_SUB_2);
		int child1 = SETTINGS_SUB_2 + 1;
		addButton(child1, 347, "Open Advanced Options");
		child1++;

		addText(child1, "<img=3>Advanced Options", ColorConstants.WHITE, false, true, 2, fonts, 2, 0, 1, 1);
		child1++;

		// Screen mode buttons
		addConfigButton(child1, inter.id, 333, 335, 62, 54, "Fixed Screen", 0, 4, 1071);
		Widget.get(child1).clickingChangesConfig = false;
		child1++;
		addConfigButton(child1, inter.id, 334, 336, 62, 54, "Resizeable Screen", 1, 4, 1071);
		Widget.get(child1).clickingChangesConfig = false;
		child1++;

		int child2 = SETTINGS_SUB_1 + 1;
		inter.setChildren(-6 + (child1 - child2));
		int child3 = 12;
		
		//inter.setChildren2(5 + (child1 - child2));
	//inter.setChildren(6  *3);
		int child = 0;
	
		int x = 20;
		int y = 20;
		int j = 10;	
		// Music
		inter.child(child, 907, x - 10, y - 9 - j);
		child++;
		inter.child(child, 930, x + 25, y- j);
		child++;
		inter.child(child, 931, x + 50, y- j);
		child++;
		inter.child(child, 932, x + 75, y- j);
		child++;
		inter.child(child, 933, x + 100, y- j);
		child++;
		inter.child(child, 934, x + 125, y- j);
		child++;

		// Local sound
		y += 50;
		int t = 15;
		inter.child(child, 909, x - 10, y - 9 - t - j);
		child++;
		inter.child(child, 941, x + 25, y- t- j);
		child++;
		inter.child(child, 942, x + 50, y- t- j);
		child++;
		inter.child(child, 943, x + 75, y- t- j);
		child++;
		inter.child(child, 944, x + 100, y- t- j);
		child++;
		inter.child(child, 945, x + 125, y- t- j);
		child++;

		// Other sound
		y += 50;
		inter.child(child, 19155, x - 10, y - 9- t- j);
		child++;
		inter.child(child, 19150, x + 25, y- t- j);
		child++;
		inter.child(child, 19151, x + 50, y- t- j);
		child++;
		inter.child(child, 19152, x + 75, y- t- j);
		child++;
		inter.child(child, 19153, x + 100, y- t- j);
		child++;
		inter.child(child, 19154, x + 125, y- t- j);
		child++;
		
		// "Advanced options"
		inter.child(child3, child2, 22, 122+20);
		child3++;
		child2++;
		inter.child(child3, child2, 22 + 3, 122 + 8+21);
		child3++;
		child2++;

		// Screen modes
		inter.child(child3, child2, 22, 75 - 24+37);
		child3++;
		child2++;
		inter.child(child3, child2, 22 + 78, 75 - 24+37);
		child3++;
		child2++;
		int brightnessY = 70;
		int brightnessX = 15;
		
		inter.child(child, 905, brightnessX + 4, brightnessY - 9);
		child++;
		inter.child(child, 906, brightnessX + 40, brightnessY);
		child++;
		inter.child(child, 908, brightnessX + 65, brightnessY);
		child++;
		inter.child(child, 910, brightnessX + 90, brightnessY);
		child++;
		inter.child(child, 912, brightnessX + 115, brightnessY);
		child++;

	}

	public void loadSub3(TextDrawingArea[] fonts) {
		Widget inter = Widget.addInterface(SETTINGS_SUB_3);
		int child1 = SETTINGS_SUB_3 + 1;

		//mouse buttons 955
		//colors 953
		//chat 951

		addConfigButton(child1, inter.id, 340, 341, 40, 40, "Toggle Hide Private Chat", 1, 4, 1076);
		Widget.get(child1).clickingChangesConfig = false;
		child1++;
		addSprite(child1, 349);
		child1++;

		addConfigButton(child1, inter.id, 340, 341, 40, 40, "Toggle Profanity Filter", 1, 4, 1077);
		Widget.get(child1).clickingChangesConfig = false;
		child1++;
		addSprite(child1, 348);
		child1++;

		addConfigButton(child1, inter.id, 340, 341, 40, 40, "Toggle login/logout notification timeout", 1, 4, 1078);
		Widget.get(child1).clickingChangesConfig = false;
		child1++;
		addSprite(child1, 350);
		child1++;

		int child2 = SETTINGS_SUB_3 + 1;
		inter.setChildren(4 + (child1 - child2));
		int child = 0;

		int x = 17;
		int y = 35;

		inter.child(child, 915, x, y);
		child++;
		inter.child(child, 953, x + 4, y + 7);
		child++;

		x += 55;
		inter.child(child, 957, x, y);
		child++;
		inter.child(child, 951, x + 4, y + 7);
		child++;

		x += 55;
		inter.child(child, child2, x, y);
		child++;
		child2++;
		inter.child(child, child2, x + 8, y + 6);
		child++;
		child2++;

		y += 60;
		x = 17 + (55 / 2);
		inter.child(child, child2, x, y);
		child++;
		child2++;
		inter.child(child, child2, x + 4, y + 6);
		child++;
		child2++;

		x += 55;
		inter.child(child, child2, x, y);
		child++;
		child2++;
		inter.child(child, child2, x + 6, y + 4);
		child++;
		child2++;
	}

	public void loadSub4(TextDrawingArea[] fonts) {
		Widget inter = Widget.addInterface(SETTINGS_SUB_4);
		int child1 = SETTINGS_SUB_4 + 1;

		addConfigButton(child1, inter.id, 340, 341, 40, 40, "Toggle Mouse Camera", 1, 4, 1079);
		Widget.get(child1).clickingChangesConfig = false;
		child1++;
		addSprite(child1, 351);
		child1++;

		addButton(child1, 340, "Set Keybinding");
		child1++;
		addSprite(child1, 352);
		child1++;

		addText(child1, "Attack option priority:", 0xFE972F, false, true, 0, fonts, 1, 0, 1, 1);
		child1++;

		addConfigButton(child1, inter.id, 353, 355, 40, 40, "Select", 0, 4, 1080);
		Widget.get(child1).clickingChangesConfig = false;
		child1++;

		addText(child1, "Depends on combat levels.", 0xFE972F, false, true, 0, fonts, 0, 0, 1, 1);
		child1++;

		addConfigButton(child1, inter.id, 353, 355, 40, 40, "Select", 1, 4, 1080);
		Widget.get(child1).clickingChangesConfig = false;
		child1++;

		addText(child1, "Left-click where available.", 0xFE972F, false, true, 0, fonts, 0, 0, 1, 1);
		child1++;

		addConfigButton(child1, inter.id, 353, 355, 40, 40, "Select", 2, 4, 1080);
		Widget.get(child1).clickingChangesConfig = false;
		child1++;

		addText(child1, "Always right-click.", 0xFE972F, false, true, 0, fonts, 0, 0, 1, 1);
		child1++;

		int child2 = SETTINGS_SUB_4 + 1;
		inter.setChildren(2 + (child1 - child2));
		int child = 0;

		int x = 17;
		int y = 22;

		// Multiple mouse buttons
		inter.child(child, 913, x, y);
		child++;
		inter.child(child, 955, x + 4, y + 4);
		child++;

		x += 55;
		inter.child(child, child2, x, y);
		child++;
		child2++;
		inter.child(child, child2, x + 4, y + 4);
		child++;
		child2++;

		x += 55;
		inter.child(child, child2, x, y);
		child++;
		child2++;
		inter.child(child, child2, x + 7, y + 7);
		child++;
		child2++;

		// Attack option priority
		y = 75;
		inter.child(child, child2, 16, y);
		child++;
		child2++;

		y += 18;
		inter.child(child, child2, 16, y);
		child++;
		child2++;

		inter.child(child, child2, 16 + 18, y + 1);
		child++;
		child2++;

		y += 18;
		inter.child(child, child2, 16, y);
		child++;
		child2++;

		inter.child(child, child2, 16 + 18, y + 1);
		child++;
		child2++;

		y += 18;
		inter.child(child, child2, 16, y);
		child++;
		child2++;

		inter.child(child, child2, 16 + 18, y + 1);
		child++;
		child2++;
	}

	public void loadAdvancedSettings(TextDrawingArea[] fonts) {
		Widget inter = Widget.addInterface(ADVANCED_OPTIONS);
		int child1 = ADVANCED_OPTIONS + 1;

		addSprite(child1, 357);
		child1++;

		addText(child1, "Advanced Options", 0xFE972F, true, true, 0, fonts, 2, 0, 1, 1);
		child1++;

		addConfigButton(child1, inter.id, 340, 341, 40, 40, "Toggle Transparent Tabarea (Resizeable)", 1, 4, 1081);
		Widget.get(child1).clickingChangesConfig = false;
		child1++;
		addSprite(child1, 358);
		child1++;

		addConfigButton(child1, inter.id, 340, 341, 40, 40, "Toggle Hide Roofs", 1, 4, 1082);
		Widget.get(child1).clickingChangesConfig = false;
		child1++;
		addSprite(child1, 360);
		child1++;

		addConfigButton(child1, inter.id, 340, 341, 40, 40, "Toggle Orbs", 1, 4, 1083);
		Widget.get(child1).clickingChangesConfig = false;
		child1++;
		addSprite(child1, 362);
		child1++;

		addConfigButton(child1, inter.id, 340, 341, 40, 40, "Toggle Transparent Chatbox (Resizeable)", 1, 4, 1084);
		Widget.get(child1).clickingChangesConfig = false;
		child1++;
		addSprite(child1, 359);
		child1++;

		addConfigButton(child1, inter.id, 340, 341, 40, 40, "Toggle Sidestone Arrangement (Resizeable)", 1, 4, 1085);
		Widget.get(child1).clickingChangesConfig = false;
		child1++;
		addSprite(child1, 361);
		child1++;

		String[] toggles = {"HD Minimap", "HD Shading", "Fog", "Tweening", "Constitution", "New HP Bar", "Menu hovers", "Player names", "Smooth minimap", "Stats overlay",
		 "Cmb overlay", "Timer overlay",
		};

		for (int i = 0; i < toggles.length; i++) {
			addConfigButton(child1, inter.id, 337, 338, 16, 16, "Toggle", 1, 4, 1086 + i);
			Widget.get(child1).clickingChangesConfig = false;
			child1++;
			addText(child1, toggles[i], ColorConstants.WHITE, false, true, 0, fonts, 0, 0, 1, 1);
			child1++;
		}

		child1 += 12;

		String[][] selections = {{"Gameframe", "317", "459", "474", "525", "602"}, {"Hitmarks", "317", "562", "602"}, {"Menus", "317", "562", "602"},
		};

		for (int i = 0; i < selections.length; i++) {
			addText(child1, selections[i][0], ColorConstants.LIME_GREEN, true, true, 2, fonts, 0, 0, 1, 1);
			child1++;
			for (int k = 1; k < selections[i].length; k++) {
				addConfigButton(child1, inter.id, 363, 364, 29, 19, "Select", k - 1, 4, 2010 + i);
				Widget.get(child1).clickingChangesConfig = false;
				child1++;
				addText(child1, selections[i][k], ColorConstants.WHITE, true, true, 0, fonts, 0, 0, 1, 1);
				child1++;
			}
		}

		int child2 = ADVANCED_OPTIONS + 1;
		inter.setChildren((child1 - child2) + 2 - 12);
		int child = 0;

		// BG
		inter.child(child, child2, 70, 24);
		child++;
		child2++;

		// Title
		inter.child(child, child2, 254, 34);
		child++;
		child2++;

		// Close
		inter.child(child, 5384, 412, 31);
		child++;
		inter.child(child, 5380, 412, 31);
		child++;

		// OSRS Toggle Buttons
		for (int toggle = 0; toggle < 5; toggle++) {
			int x = 115 + (toggle * 60);
			inter.child(child, child2, x, 85);
			child++;
			child2++;
			Sprite sprite = Widget.get(child2).enabledSprite;
			inter.child(child, child2, x + 20 - (sprite.myWidth / 2), 85 + 20 - (sprite.myHeight / 2));
			child++;
			child2++;
		}

		// New Toggle buttons
		for (int button = 0; button < toggles.length; button++) {
			int xOffset = (button % 3) * 100;
			int x = 115 + xOffset;
			int y = 140 + ((button / 3) * 17);
			inter.child(child, child2, x, y);
			child++;
			child2++;
			inter.child(child, child2, x + 18, y + 2);
			child++;
			child2++;
		}

		child2 += 12;

		// Selection buttons
		final int theX = 160;
		for (int i = 0; i < selections.length; i++) {
			int x = theX;
			int y = 220 + (i * 22);
			inter.child(child, child2, x + 30, y + 2);
			child++;
			child2++;
			for (int selection = 1; selection < selections[i].length; selection++) {
				x = theX + 60 + ((selection - 1) * 35);
				inter.child(child, child2, x, y);
				child++;
				child2++;
				inter.child(child, child2, x + 14, y + 3);
				child++;
				child2++;
			}
		}

		buttonConfigs = new Object[][] {{0, 1086, "hd_minimap", 52113}, {0, 1087, "smooth_shading", 52115}, {0, 1088, "fog", 52117}, {0, 1089, "tweening", 52119},
		 {0, 1090, "constitution", 52121}, {0, 1091, "new_hitbar", 52123}, {0, 1092, "menu_scene_hovers", 52125}, {0, 1093, "names_above_head", 52127},
		 {0, 1094, "smooth_minimap", 52129}, {0, 1095, "boosted_stats_overlay", 52131}, {0, 1096, "combatant_overlay", 52133}, {0, 1097, "timer_overlay", 52135},

		 {0, 1083, "orbs_enabled", 52107}, {0, 1082, "roofs_disabled", 52105}, {0, 1079, "mouse_camera", 52076}, {0, 1077, "censor", 52053}, {0, 1081, "transparent_tab_area", 52103},
		 {0, 1084, "transparent_chat_area", 52109}, {0, 1085, "resized_tab_area_arragenment", 52111}, {0, 2013, "old_characters", 52005},

		 {1, 2010, "gameframe", 5, 317, 459, 474, 525, 602, 52150, 52152, 52154, 52156, 52158}, {1, 2011, "hitmarks", 3, 317, 562, 602, 52159 + 2, 52161 + 2, 52163 + 2},
		 {1, 2012, "menu", 3, 317, 562, 602, 52166 + 2, 52168 + 2, 52170 + 2},

		 {1, 1080, "attack_option_type", 3, 0, 2, 1, 52081, 52083, 52085}, {1, 1071, "screen_mode", 2, 0, 1, 52003, 52004},
		};
	}

	@Override
	public boolean button(int button) {
		int[][] display = {{50_701, SETTINGS_SUB_5, 0}, {50_703, SETTINGS_SUB_2, 1}, {50_705, SETTINGS_SUB_3, 2}, {50_707, SETTINGS_SUB_4, 3},
		};

		for (int[] data : display) {
			if (button == data[0]) {
				Widget.get(SETTINGS_CONTAINER).children[0] = data[1];
				Client.instance.settings[1075] = data[2];
				return true;
			}
		}

		for (Object[] objects : buttonConfigs) {
			int opcode = Integer.parseInt("" + objects[0]);
			int config = Integer.valueOf("" + objects[1]);
			String key = String.valueOf(objects[2]);
			if (opcode == 0) {
				if (button == Integer.parseInt("" + objects[3])) {
					ClientSettings.flip(key);
					Client.instance.settings[config] = getBinary(key);
					onUpdated(key);
				}
			} else if (opcode == 1) {
				int values = Integer.parseInt("" + objects[3]);
				int[] buttons = new int[values];
				int index = 0;
				for (int i = objects.length - values; i < objects.length; i++)
					buttons[index++] = Integer.parseInt("" + objects[i]);
				for (int i = 0; i < buttons.length; i++) {
					if (button == buttons[i]) {
						ClientSettings.set(key, Integer.parseInt("" + objects[4 + i]));
						Client.instance.settings[config] = i;
						onUpdated(key);
						break;
					}
				}
			}
		}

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
