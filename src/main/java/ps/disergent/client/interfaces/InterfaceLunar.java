package ps.disergent.client.interfaces;

import ps.disergent.client.Client;
import ps.disergent.client.TextDrawingArea;

public class InterfaceLunar extends Interface {

	public static void addLunarSprite(int i, int spriteId) {
		Widget RsInterface = Widget.addInterface(i);
		RsInterface.id = i;
		RsInterface.parentID = i;
		RsInterface.type = 5;
		RsInterface.atActionType = 0;
		RsInterface.contentType = 0;
		RsInterface.opacity = 0;
		RsInterface.hoverType = 52;
		RsInterface.disabledSprite = Client.getSprite(spriteId);
		RsInterface.width = 500;
		RsInterface.height = 500;
		RsInterface.tooltip = "";
	}

	public static void drawRune(int i, int spriteId) {
		Widget RsInterface = Widget.addInterface(i);
		RsInterface.type = 5;
		RsInterface.atActionType = 0;
		RsInterface.contentType = 0;
		RsInterface.opacity = 0;
		RsInterface.hoverType = 52;
		RsInterface.disabledSprite = Client.getSprite(spriteId);
		RsInterface.width = 500;
		RsInterface.height = 500;
	}

	public static void addLunar3RunesSmallBox(int ID, int r1, int r2, int r3, int ra1, int ra2, int ra3, int rune1, int rune2, int lvl, String name, String descr,
																						TextDrawingArea[] TDA, int sid, int suo, int type) {
		Widget rsInterface = Widget.addInterface(ID);
		rsInterface.id = ID;
		rsInterface.parentID = 1151;
		rsInterface.type = 5;
		rsInterface.atActionType = type;
		rsInterface.contentType = 0;
		rsInterface.hoverType = ID + 1;
		rsInterface.spellUsableOn = suo;
		rsInterface.selectedActionName = "Cast on";
		rsInterface.width = 20;
		rsInterface.height = 20;
		rsInterface.tooltip = "Cast @gre@" + name;
		rsInterface.spellName = name;
		rsInterface.anIntArray245 = new int[4];
		rsInterface.anIntArray212 = new int[4];
		rsInterface.anIntArray245[0] = 3;
		rsInterface.anIntArray212[0] = ra1;
		rsInterface.anIntArray245[1] = 3;
		rsInterface.anIntArray212[1] = ra2;
		rsInterface.anIntArray245[2] = 3;
		rsInterface.anIntArray212[2] = ra3;
		rsInterface.anIntArray245[3] = 3;
		rsInterface.anIntArray212[3] = lvl;
		rsInterface.valueIndexArray = new int[4][];
		rsInterface.valueIndexArray[0] = new int[4];
		rsInterface.valueIndexArray[0][0] = 4;
		rsInterface.valueIndexArray[0][1] = 3214;
		rsInterface.valueIndexArray[0][2] = r1;
		rsInterface.valueIndexArray[0][3] = 0;
		rsInterface.valueIndexArray[1] = new int[4];
		rsInterface.valueIndexArray[1][0] = 4;
		rsInterface.valueIndexArray[1][1] = 3214;
		rsInterface.valueIndexArray[1][2] = r2;
		rsInterface.valueIndexArray[1][3] = 0;
		rsInterface.valueIndexArray[2] = new int[4];
		rsInterface.valueIndexArray[2][0] = 4;
		rsInterface.valueIndexArray[2][1] = 3214;
		rsInterface.valueIndexArray[2][2] = r3;
		rsInterface.valueIndexArray[2][3] = 0;
		rsInterface.valueIndexArray[3] = new int[3];
		rsInterface.valueIndexArray[3][0] = 1;
		rsInterface.valueIndexArray[3][1] = 6;
		rsInterface.valueIndexArray[3][2] = 0;
		rsInterface.enabledSprite = Client.getSprite(230 + sid);//imageLoader(sid, "Lunar/LUNARON");
		rsInterface.disabledSprite =
		 name.contains("Teleport") || name.contains("Tele") ? Client.getSprite(230 + sid) : Client.getSprite(191 + sid);//imageLoader(sid, "Lunar/LUNAROFF");
		Widget INT = Widget.addInterface(ID + 1);
		INT.isMouseoverTriggered = true;
		INT.hoverType = -1;
		Widget.setChildren(9, INT);
		addLunarSprite(ID + 2, 284);
		Widget.setBounds(ID + 2, 0, 0, 0, INT);
		Widget.addText(ID + 3, "Level " + (lvl + 1) + ": " + name, 0xFF981F, true, true, 52, TDA, 1);
		Widget.setBounds(ID + 3, 90, 4, 1, INT);
		Widget.addText(ID + 4, descr, 0xAF6A1A, true, true, 52, TDA, 0);
		Widget.setBounds(ID + 4, 90, 19, 2, INT);
		Widget.setBounds(30016, 14, 35, 3, INT);
		Widget.setBounds(rune1, 74, 35, 4, INT);
		Widget.setBounds(rune2, 130, 35, 5, INT);
		addRuneText(ID + 5, ra1 + 1, r1, TDA);
		Widget.setBounds(ID + 5, 26, 66, 6, INT);
		addRuneText(ID + 6, ra2 + 1, r2, TDA);
		Widget.setBounds(ID + 6, 87, 66, 7, INT);
		addRuneText(ID + 7, ra3 + 1, r3, TDA);
		Widget.setBounds(ID + 7, 142, 66, 8, INT);
	}

	public static void addRuneText(int ID, int runeAmount, int RuneID, TextDrawingArea[] font) {
		Widget rsInterface = Widget.addInterface(ID);
		rsInterface.id = ID;
		rsInterface.parentID = 1151;
		rsInterface.type = 4;
		rsInterface.atActionType = 0;
		rsInterface.contentType = 0;
		rsInterface.width = 0;
		rsInterface.height = 14;
		rsInterface.opacity = 0;
		rsInterface.hoverType = -1;
		rsInterface.anIntArray245 = new int[1];
		rsInterface.anIntArray212 = new int[1];
		rsInterface.anIntArray245[0] = 3;
		rsInterface.anIntArray212[0] = runeAmount;
		rsInterface.valueIndexArray = new int[1][4];
		rsInterface.valueIndexArray[0][0] = 4;
		rsInterface.valueIndexArray[0][1] = 3214;
		rsInterface.valueIndexArray[0][2] = RuneID;
		rsInterface.valueIndexArray[0][3] = 0;
		rsInterface.centerText = true;
		rsInterface.textDrawingAreas = font[0];
		rsInterface.textShadow = true;
		rsInterface.message = "%1/" + runeAmount + "";
		rsInterface.aString228 = "";
		rsInterface.textColor = 12582912;
		rsInterface.anInt219 = 49152;
	}

	public static void addLunar3RunesBigBox(int ID, int r1, int r2, int r3, int ra1, int ra2, int ra3, int rune1, int rune2, int lvl, String name, String descr,
																					TextDrawingArea[] TDA, int sid, int suo, int type) {
		Widget rsInterface = Widget.addInterface(ID);
		rsInterface.id = ID;
		rsInterface.parentID = 1151;
		rsInterface.type = 5;
		rsInterface.atActionType = type;
		rsInterface.contentType = 0;
		rsInterface.hoverType = ID + 1;
		rsInterface.spellUsableOn = suo;
		rsInterface.selectedActionName = "Cast on";
		rsInterface.width = 20;
		rsInterface.height = 20;
		rsInterface.tooltip = "Cast @gre@" + name;
		rsInterface.spellName = name;
		rsInterface.anIntArray245 = new int[4];
		rsInterface.anIntArray212 = new int[4];
		rsInterface.anIntArray245[0] = 3;
		rsInterface.anIntArray212[0] = ra1;
		rsInterface.anIntArray245[1] = 3;
		rsInterface.anIntArray212[1] = ra2;
		rsInterface.anIntArray245[2] = 3;
		rsInterface.anIntArray212[2] = ra3;
		rsInterface.anIntArray245[3] = 3;
		rsInterface.anIntArray212[3] = lvl;
		rsInterface.valueIndexArray = new int[4][];
		rsInterface.valueIndexArray[0] = new int[4];
		rsInterface.valueIndexArray[0][0] = 4;
		rsInterface.valueIndexArray[0][1] = 3214;
		rsInterface.valueIndexArray[0][2] = r1;
		rsInterface.valueIndexArray[0][3] = 0;
		rsInterface.valueIndexArray[1] = new int[4];
		rsInterface.valueIndexArray[1][0] = 4;
		rsInterface.valueIndexArray[1][1] = 3214;
		rsInterface.valueIndexArray[1][2] = r2;
		rsInterface.valueIndexArray[1][3] = 0;
		rsInterface.valueIndexArray[2] = new int[4];
		rsInterface.valueIndexArray[2][0] = 4;
		rsInterface.valueIndexArray[2][1] = 3214;
		rsInterface.valueIndexArray[2][2] = r3;
		rsInterface.valueIndexArray[2][3] = 0;
		rsInterface.valueIndexArray[3] = new int[3];
		rsInterface.valueIndexArray[3][0] = 1;
		rsInterface.valueIndexArray[3][1] = 6;
		rsInterface.valueIndexArray[3][2] = 0;
		rsInterface.enabledSprite = Client.getSprite(230 + sid);//imageLoader(sid, "Lunar/LUNARON");
		rsInterface.disabledSprite =
		 name.contains("Teleport") || name.contains("Tele") ? Client.getSprite(230 + sid) : Client.getSprite(191 + sid);//imageLoader(sid, "Lunar/LUNAROFF");
		Widget INT = Widget.addInterface(ID + 1);
		INT.isMouseoverTriggered = true;
		INT.hoverType = -1;
		Widget.setChildren(9, INT);
		addLunarSprite(ID + 2, 285);
		Widget.setBounds(ID + 2, 0, 0, 0, INT);
		Widget.addText(ID + 3, "Level " + (lvl + 1) + ": " + name, 0xFF981F, true, true, 52, TDA, 1);
		Widget.setBounds(ID + 3, 90, 4, 1, INT);
		Widget.addText(ID + 4, descr, 0xAF6A1A, true, true, 52, TDA, 0);
		Widget.setBounds(ID + 4, 90, 21, 2, INT);
		Widget.setBounds(30016, 14, 48, 3, INT);
		Widget.setBounds(rune1, 74, 48, 4, INT);
		Widget.setBounds(rune2, 130, 48, 5, INT);
		addRuneText(ID + 5, ra1 + 1, r1, TDA);
		Widget.setBounds(ID + 5, 26, 79, 6, INT);
		addRuneText(ID + 6, ra2 + 1, r2, TDA);
		Widget.setBounds(ID + 6, 87, 79, 7, INT);
		addRuneText(ID + 7, ra3 + 1, r3, TDA);
		Widget.setBounds(ID + 7, 142, 79, 8, INT);
	}

	public static void addLunar2RunesSmallBox(int ID, int r1, int r2, int ra1, int ra2, int rune1, int lvl, String name, String descr, TextDrawingArea[] TDA, int sid, int suo,
																						int type) {
		Widget rsInterface = Widget.addInterface(ID);
		rsInterface.id = ID;
		rsInterface.parentID = 1151;
		rsInterface.type = 5;
		rsInterface.atActionType = type;
		rsInterface.contentType = 0;
		rsInterface.hoverType = ID + 1;
		rsInterface.spellUsableOn = suo;
		rsInterface.selectedActionName = "Cast On";
		rsInterface.width = 20;
		rsInterface.height = 20;
		rsInterface.tooltip = "Cast @gre@" + name;
		rsInterface.spellName = name;
		rsInterface.anIntArray245 = new int[3];
		rsInterface.anIntArray212 = new int[3];
		rsInterface.anIntArray245[0] = 3;
		rsInterface.anIntArray212[0] = ra1;
		rsInterface.anIntArray245[1] = 3;
		rsInterface.anIntArray212[1] = ra2;
		rsInterface.anIntArray245[2] = 3;
		rsInterface.anIntArray212[2] = lvl;
		rsInterface.valueIndexArray = new int[3][];
		rsInterface.valueIndexArray[0] = new int[4];
		rsInterface.valueIndexArray[0][0] = 4;
		rsInterface.valueIndexArray[0][1] = 3214;
		rsInterface.valueIndexArray[0][2] = r1;
		rsInterface.valueIndexArray[0][3] = 0;
		rsInterface.valueIndexArray[1] = new int[4];
		rsInterface.valueIndexArray[1][0] = 4;
		rsInterface.valueIndexArray[1][1] = 3214;
		rsInterface.valueIndexArray[1][2] = r2;
		rsInterface.valueIndexArray[1][3] = 0;
		rsInterface.valueIndexArray[2] = new int[3];
		rsInterface.valueIndexArray[2][0] = 1;
		rsInterface.valueIndexArray[2][1] = 6;
		rsInterface.valueIndexArray[2][2] = 0;
		rsInterface.enabledSprite = Client.getSprite(230 + sid);//imageLoader(sid, "Lunar/LUNARON");
		rsInterface.disabledSprite =
		 name.contains("Teleport") || name.contains("Tele") ? Client.getSprite(230 + sid) : Client.getSprite(191 + sid);//imageLoader(sid, "Lunar/LUNAROFF");
		Widget INT = Widget.addInterface(ID + 1);
		INT.isMouseoverTriggered = true;
		INT.hoverType = -1;
		Widget.setChildren(7, INT);
		addLunarSprite(ID + 2, 284);
		Widget.setBounds(ID + 2, 0, 0, 0, INT);
		Widget.addText(ID + 3, "Level " + (lvl + 1) + ": " + name, 0xFF981F, true, true, 52, TDA, 1);
		Widget.setBounds(ID + 3, 90, 4, 1, INT);
		Widget.addText(ID + 4, descr, 0xAF6A1A, true, true, 52, TDA, 0);
		Widget.setBounds(ID + 4, 90, 19, 2, INT);
		Widget.setBounds(30016, 37, 35, 3, INT);// CastItem
		Widget.setBounds(rune1, 112, 35, 4, INT);// CastItem
		addRuneText(ID + 5, ra1 + 1, r1, TDA);
		Widget.setBounds(ID + 5, 50, 66, 5, INT);
		addRuneText(ID + 6, ra2 + 1, r2, TDA);
		Widget.setBounds(ID + 6, 123, 66, 6, INT);
	}

	public static void addLunar3RunesLargeBox(int ID, int r1, int r2, int r3, int ra1, int ra2, int ra3, int rune1, int rune2, int lvl, String name, String descr,
																						TextDrawingArea[] TDA, int sid, int suo, int type) {
		Widget rsInterface = Widget.addInterface(ID);
		rsInterface.id = ID;
		rsInterface.parentID = 1151;
		rsInterface.type = 5;
		rsInterface.atActionType = type;
		rsInterface.contentType = 0;
		rsInterface.hoverType = ID + 1;
		rsInterface.spellUsableOn = suo;
		rsInterface.selectedActionName = "Cast on";
		rsInterface.width = 20;
		rsInterface.height = 20;
		rsInterface.tooltip = "Cast @gre@" + name;
		rsInterface.spellName = name;
		rsInterface.anIntArray245 = new int[4];
		rsInterface.anIntArray212 = new int[4];
		rsInterface.anIntArray245[0] = 3;
		rsInterface.anIntArray212[0] = ra1;
		rsInterface.anIntArray245[1] = 3;
		rsInterface.anIntArray212[1] = ra2;
		rsInterface.anIntArray245[2] = 3;
		rsInterface.anIntArray212[2] = ra3;
		rsInterface.anIntArray245[3] = 3;
		rsInterface.anIntArray212[3] = lvl;
		rsInterface.valueIndexArray = new int[4][];
		rsInterface.valueIndexArray[0] = new int[4];
		rsInterface.valueIndexArray[0][0] = 4;
		rsInterface.valueIndexArray[0][1] = 3214;
		rsInterface.valueIndexArray[0][2] = r1;
		rsInterface.valueIndexArray[0][3] = 0;
		rsInterface.valueIndexArray[1] = new int[4];
		rsInterface.valueIndexArray[1][0] = 4;
		rsInterface.valueIndexArray[1][1] = 3214;
		rsInterface.valueIndexArray[1][2] = r2;
		rsInterface.valueIndexArray[1][3] = 0;
		rsInterface.valueIndexArray[2] = new int[4];
		rsInterface.valueIndexArray[2][0] = 4;
		rsInterface.valueIndexArray[2][1] = 3214;
		rsInterface.valueIndexArray[2][2] = r3;
		rsInterface.valueIndexArray[2][3] = 0;
		rsInterface.valueIndexArray[3] = new int[3];
		rsInterface.valueIndexArray[3][0] = 1;
		rsInterface.valueIndexArray[3][1] = 6;
		rsInterface.valueIndexArray[3][2] = 0;
		rsInterface.enabledSprite = Client.getSprite(230 + sid);//imageLoader(sid, "Lunar/LUNARON");
		rsInterface.disabledSprite =
		 name.contains("Teleport") || name.contains("Tele") ? Client.getSprite(230 + sid) : Client.getSprite(191 + sid);//imageLoader(sid, "Lunar/LUNAROFF");
		Widget INT = Widget.addInterface(ID + 1);
		INT.isMouseoverTriggered = true;
		INT.hoverType = -1;
		Widget.setChildren(9, INT);
		addLunarSprite(ID + 2, 286);
		Widget.setBounds(ID + 2, 0, 0, 0, INT);
		Widget.addText(ID + 3, "Level " + (lvl + 1) + ": " + name, 0xFF981F, true, true, 52, TDA, 1);
		Widget.setBounds(ID + 3, 90, 4, 1, INT);
		Widget.addText(ID + 4, descr, 0xAF6A1A, true, true, 52, TDA, 0);
		Widget.setBounds(ID + 4, 90, 34, 2, INT);
		Widget.setBounds(30016, 14, 61, 3, INT);
		Widget.setBounds(rune1, 74, 61, 4, INT);
		Widget.setBounds(rune2, 130, 61, 5, INT);
		addRuneText(ID + 5, ra1 + 1, r1, TDA);
		Widget.setBounds(ID + 5, 26, 92, 6, INT);
		addRuneText(ID + 6, ra2 + 1, r2, TDA);
		Widget.setBounds(ID + 6, 87, 92, 7, INT);
		addRuneText(ID + 7, ra3 + 1, r3, TDA);
		Widget.setBounds(ID + 7, 142, 92, 8, INT);
	}

	@Override
	public void load(TextDrawingArea[] fonts) {

		Widget Interface = Widget.addInterface(29999);
		Widget.setChildren(80, Interface);
		int yoff = 4;
		Widget.setBounds(30000, 11, 10 + yoff, 0, Interface);
		Widget.setBounds(30017, 40, 9 + yoff, 1, Interface);
		Widget.setBounds(30025, 71, 12 + yoff, 2, Interface);
		Widget.setBounds(30032, 103, 10 + yoff, 3, Interface);
		Widget.setBounds(30040, 135, 12 + yoff, 4, Interface);
		Widget.setBounds(30048, 165, 10 + yoff, 5, Interface);
		Widget.setBounds(30056, 8, 38 + yoff, 6, Interface);
		Widget.setBounds(30064, 39, 39 + yoff, 7, Interface);
		Widget.setBounds(30075, 71, 39 + yoff, 8, Interface);
		Widget.setBounds(30083, 103, 39 + yoff, 9, Interface);
		Widget.setBounds(30091, 135, 39 + yoff, 10, Interface);
		Widget.setBounds(30099, 165, 37 + yoff, 11, Interface);
		Widget.setBounds(30106, 12, 68 + yoff, 12, Interface);
		Widget.setBounds(30114, 42, 68 + yoff, 13, Interface);
		Widget.setBounds(30122, 71, 68 + yoff, 14, Interface);
		Widget.setBounds(30130, 103, 68 + yoff, 15, Interface);
		Widget.setBounds(30138, 135, 68 + yoff, 16, Interface);
		Widget.setBounds(30146, 165, 68 + yoff, 17, Interface);
		Widget.setBounds(30154, 14, 97 + yoff, 18, Interface);
		Widget.setBounds(30162, 42, 97 + yoff, 19, Interface);
		Widget.setBounds(30170, 71, 97 + yoff, 20, Interface);
		Widget.setBounds(30178, 101, 97 + yoff, 21, Interface);
		Widget.setBounds(30186, 135, 98 + yoff, 22, Interface);
		Widget.setBounds(30194, 168, 98 + yoff, 23, Interface);
		Widget.setBounds(30202, 11, 125 + yoff, 24, Interface);
		Widget.setBounds(30210, 42, 124 + yoff, 25, Interface);
		Widget.setBounds(30218, 74, 125 + yoff, 26, Interface);
		Widget.setBounds(30226, 103, 125 + yoff, 27, Interface);
		Widget.setBounds(30234, 135, 125 + yoff, 28, Interface);
		Widget.setBounds(30242, 164, 126 + yoff, 29, Interface);
		Widget.setBounds(30250, 10, 155 + yoff, 30, Interface);
		Widget.setBounds(30258, 42, 155 + yoff, 31, Interface);
		Widget.setBounds(30266, 71, 155 + yoff, 32, Interface);
		Widget.setBounds(30274, 103, 155 + yoff, 33, Interface);
		Widget.setBounds(30282, 136, 155 + yoff, 34, Interface);
		Widget.setBounds(30290, 165, 155 + yoff, 35, Interface);
		//RSInterface.setBounds(30298, 13, 185, 36, Interface);
		//RSInterface.setBounds(30306, 42, 185, 37, Interface);
		//RSInterface.setBounds(30314, 71, 184, 38, Interface);
		Widget.setBounds(30314, 10, 184 + yoff, 36, Interface);
		Widget.setBounds(30322, 42, 184 + yoff, 37, Interface);
		Widget.setBounds(30298, 73, 185 + yoff, 38, Interface);
		Widget.setBounds(30306, 104, 185 + yoff, 39, Interface);
		//RSInterface.setBounds(30322, 104, 184 + yoff, 39, Interface);

		Widget.setBounds(30001, 6, 184, 40, Interface);// hover
		Widget.setBounds(30018, 5, 176, 41, Interface);// hover
		Widget.setBounds(30026, 5, 176, 42, Interface);// hover
		Widget.setBounds(30033, 5, 163, 43, Interface);// hover
		Widget.setBounds(30041, 5, 176, 44, Interface);// hover
		Widget.setBounds(30049, 5, 176, 45, Interface);// hover
		Widget.setBounds(30057, 5, 176, 46, Interface);// hover
		Widget.setBounds(30065, 5, 176, 47, Interface);// hover
		Widget.setBounds(30076, 5, 163, 48, Interface);// hover
		Widget.setBounds(30084, 5, 176, 49, Interface);// hover
		Widget.setBounds(30092, 5, 176, 50, Interface);// hover
		Widget.setBounds(30100, 5, 176, 51, Interface);// hover
		Widget.setBounds(30107, 5, 176, 52, Interface);// hover
		Widget.setBounds(30115, 5, 163, 53, Interface);// hover
		Widget.setBounds(30123, 5, 176, 54, Interface);// hover
		Widget.setBounds(30131, 5, 163, 55, Interface);// hover
		Widget.setBounds(30139, 5, 163, 56, Interface);// hover
		Widget.setBounds(30147, 5, 163, 57, Interface);// hover
		Widget.setBounds(30155, 5, 176, 58, Interface);// hover
		Widget.setBounds(30163, 5, 176, 59, Interface);// hover
		Widget.setBounds(30171, 5, 176, 60, Interface);// hover
		Widget.setBounds(30179, 5, 163, 61, Interface);// hover
		Widget.setBounds(30187, 5, 176, 62, Interface);// hover
		Widget.setBounds(30195, 5, 149, 63, Interface);// hover
		Widget.setBounds(30203, 5, 176, 64, Interface);// hover
		Widget.setBounds(30211, 5, 163, 65, Interface);// hover
		Widget.setBounds(30219, 5, 163, 66, Interface);// hover
		Widget.setBounds(30227, 5, 176, 67, Interface);// hover
		Widget.setBounds(30235, 5, 149, 68, Interface);// hover
		Widget.setBounds(30243, 5, 176, 69, Interface);// hover
		Widget.setBounds(30251, 5, 5, 70, Interface);// hover
		Widget.setBounds(30259, 5, 5, 71, Interface);// hover
		Widget.setBounds(30267, 5, 5, 72, Interface);// hover
		Widget.setBounds(30275, 5, 5, 73, Interface);// hover
		Widget.setBounds(30283, 5, 5, 74, Interface);// hover
		Widget.setBounds(30291, 5, 5, 75, Interface);// hover
		//RSInterface.setBounds(30299, 5, 5, 76, Interface);// hover
		//RSInterface.setBounds(30307, 5, 5, 77, Interface);// hover
		//RSInterface.setBounds(30323, 5, 5, 78, Interface);// hover
		Widget.setBounds(30323, 5, 5, 76, Interface);// hover
		Widget.setBounds(30299, 5, 5, 77, Interface);// hover
		Widget.setBounds(30307, 5, 5, 78, Interface);// hover
		Widget.setBounds(30315, 5, 5, 79, Interface);// hover

		Widget rsInterface = Widget.addInterface(30000);
		rsInterface.tooltip = "Cast @gre@Lunar Home Teleport";
		rsInterface.id = 30000;
		rsInterface.parentID = 30000;
		rsInterface.type = 5;
		rsInterface.atActionType = 5;
		rsInterface.contentType = 0;
		rsInterface.opacity = 0;
		rsInterface.hoverType = 30001;
		rsInterface.disabledSprite = Client.getSprite(190);
		rsInterface.enabledSprite = Client.getSprite(190);
		rsInterface.width = 20;
		rsInterface.height = 20;
		Widget Int = Widget.addInterface(30001);
		Int.isMouseoverTriggered = true;
		Int.hoverType = -1;
		Widget.setChildren(1, Int);
		addLunarSprite(30002, 189);
		Widget.setBounds(30002, 0, 0, 0, Int);

		drawRune(30003, 270 + 0);
		drawRune(30004, 270 + 1);
		drawRune(30005, 270 + 2);
		drawRune(30006, 270 + 3);
		drawRune(30007, 270 + 4);
		drawRune(30008, 270 + 5);
		drawRune(30009, 270 + 6);
		drawRune(30010, 270 + 7);
		drawRune(30011, 270 + 8);
		drawRune(30012, 270 + 9);
		drawRune(30013, 270 + 10);
		drawRune(30014, 270 + 11);
		drawRune(30015, 270 + 12);
		drawRune(30016, 270 + 13);
		addLunar3RunesSmallBox(30017, 9075, 554, 555, 0, 4, 3, 30003, 30004, 64, "Bake Pie", "Bake pies without a stove", fonts, 0, 16, 2);
		addLunar2RunesSmallBox(30025, 9075, 557, 0, 7, 30006, 65, "Cure Plant", "Cure disease on farming patch", fonts, 1, 4, 2);
		addLunar3RunesBigBox(30032, 9075, 564, 558, 0, 0, 0, 30013, 30007, 65, "Monster Examine", "Detect the combat statistics of a\\nmonster", fonts, 2, 2, 2);
		addLunar3RunesSmallBox(30040, 9075, 564, 556, 0, 0, 1, 30013, 30005, 66, "NPC Contact", "Speak with varied NPCs", fonts, 3, 0, 2);
		addLunar3RunesSmallBox(30048, 9075, 563, 557, 0, 0, 9, 30012, 30006, 67, "Cure Other", "Cure poisoned players", fonts, 4, 8, 2);
		addLunar3RunesSmallBox(30056, 9075, 555, 554, 0, 2, 0, 30004, 30003, 67, "Humidify", "Fills certain vessels with water", fonts, 5, 0, 5);
		addLunar3RunesSmallBox(30064, 9075, 563, 557, 1, 0, 1, 30012, 30006, 68, "Moonclan Teleport", "Teleports you to moonclan island", fonts, 6, 0, 5);
		addLunar3RunesBigBox(30075, 9075, 563, 557, 1, 0, 3, 30012, 30006, 69, "Tele Group Moonclan", "Teleports players to Moonclan\\nisland", fonts, 7, 0, 5);
		addLunar3RunesSmallBox(30083, 9075, 563, 557, 1, 0, 5, 30012, 30006, 70, "Ourania Teleport", "Teleports you to ourania rune altar", fonts, 8, 0, 5);
		addLunar3RunesSmallBox(30091, 9075, 564, 563, 1, 1, 0, 30013, 30012, 70, "Cure Me", "Cures Poison", fonts, 9, 0, 5);
		addLunar2RunesSmallBox(30099, 9075, 557, 1, 1, 30006, 70, "Hunter Kit", "Get a kit of hunting gear", fonts, 10, 0, 5);
		addLunar3RunesSmallBox(30106, 9075, 563, 555, 1, 0, 0, 30012, 30004, 71, "Waterbirth Teleport", "Teleports you to Waterbirth island", fonts, 11, 0, 5);
		addLunar3RunesBigBox(30114, 9075, 563, 555, 1, 0, 4, 30012, 30004, 72, "Tele Group Waterbirth", "Teleports players to Waterbirth\\nisland", fonts, 12, 0, 5);
		addLunar3RunesSmallBox(30122, 9075, 564, 563, 1, 1, 1, 30013, 30012, 73, "Cure Group", "Cures Poison on players", fonts, 13, 0, 5);
		addLunar3RunesBigBox(30130, 9075, 564, 559, 1, 1, 4, 30013, 30008, 74, "Stat Spy", "Cast on another player to see their\\nskill levels", fonts, 14, 8, 2);
		addLunar3RunesBigBox(30138, 9075, 563, 554, 1, 1, 2, 30012, 30003, 74, "Barbarian Teleport", "Teleports you to the Barbarian\\noutpost", fonts, 15, 0, 5);
		addLunar3RunesBigBox(30146, 9075, 563, 554, 1, 1, 5, 30012, 30003, 75, "Tele Group Barbarian", "Teleports players to the Barbarian\\noutpost", fonts, 16, 0, 5);
		addLunar3RunesSmallBox(30154, 9075, 554, 556, 1, 5, 9, 30003, 30005, 76, "Superglass Make", "Make glass without a furnace", fonts, 17, 16, 2);
		addLunar3RunesSmallBox(30162, 9075, 563, 555, 1, 1, 3, 30012, 30004, 77, "Khazard Teleport", "Teleports you to Port khazard", fonts, 18, 0, 5);
		addLunar3RunesSmallBox(30170, 9075, 563, 555, 1, 1, 7, 30012, 30004, 78, "Tele Group Khazard", "Teleports players to Port khazard", fonts, 19, 0, 5);
		addLunar3RunesBigBox(30178, 9075, 564, 559, 1, 0, 4, 30013, 30008, 78, "Dream", "Take a rest and restore hitpoints 3\\n times faster", fonts, 20, 0, 5);
		addLunar3RunesSmallBox(30186, 9075, 557, 555, 1, 9, 4, 30006, 30004, 79, "String Jewellery", "String amulets without wool", fonts, 21, 0, 5);
		addLunar3RunesLargeBox(30194, 9075, 557, 555, 1, 9, 9, 30006, 30004, 80, "Stat Restore Pot\\nShare", "Share a potion with up to 4 nearby\\nplayers", fonts, 22, 0, 5);
		addLunar3RunesSmallBox(30202, 9075, 554, 555, 1, 6, 6, 30003, 30004, 81, "Magic Imbue", "Combine runes without a talisman", fonts, 23, 0, 5);
		addLunar3RunesBigBox(30210, 9075, 561, 557, 2, 1, 14, 30010, 30006, 82, "Fertile Soil", "Fertilise a farming patch with super\\ncompost", fonts, 24, 4, 2);
		addLunar3RunesBigBox(30218, 9075, 557, 555, 2, 11, 9, 30006, 30004, 83, "Boost Potion Share", "Shares a potion with up to 4 nearby\\nplayers", fonts, 25, 0, 5);
		addLunar3RunesSmallBox(30226, 9075, 563, 555, 2, 2, 9, 30012, 30004, 84, "Fishing Guild Teleport", "Teleports you to the fishing guild", fonts, 26, 0, 5);
		addLunar3RunesLargeBox(30234, 9075, 563, 555, 1, 2, 13, 30012, 30004, 85, "Tele Group Fishing Guild", "Teleports players to the Fishing\\nGuild", fonts, 27, 0, 5);
		addLunar3RunesSmallBox(30242, 9075, 557, 561, 2, 14, 0, 30006, 30010, 85, "Plank Make", "Turn Logs into planks", fonts, 28, 16, 5);
		addLunar3RunesSmallBox(30250, 9075, 563, 555, 2, 2, 9, 30012, 30004, 86, "Catherby Teleport", "Teleports you to Catherby", fonts, 29, 0, 5);
		addLunar3RunesSmallBox(30258, 9075, 563, 555, 2, 2, 14, 30012, 30004, 87, "Tele Group Catherby", "Teleports players to Catherby", fonts, 30, 0, 5);
		addLunar3RunesSmallBox(30266, 9075, 563, 555, 2, 2, 7, 30012, 30004, 88, "Ice Plateau Teleport", "Teleports you to Ice Plateau", fonts, 31, 0, 5);
		addLunar3RunesLargeBox(30274, 9075, 563, 555, 2, 2, 15, 30012, 30004, 89, "Tele Group Ice Plateau", "Teleports players to Ice Plateau", fonts, 32, 0, 5);
		addLunar3RunesBigBox(30282, 9075, 563, 561, 2, 1, 0, 30012, 30010, 90, "Energy Transfer", "Spend HP and SA energy to\\n give another SA and run energy", fonts, 33, 8, 2);
		addLunar3RunesBigBox(30290, 9075, 563, 565, 2, 2, 0, 30012, 30014, 91, "Heal Other", "Transfer up to 75% of hitpoints\\n to another player", fonts, 34, 8, 2);
		addLunar3RunesBigBox(30298, 9075, 560, 557, 2, 1, 9, 30009, 30006, 92, "Vengeance Other", "Allows another player to rebound\\ndamage to an opponent", fonts, 35, 8, 2);
		addLunar3RunesSmallBox(30306, 9075, 560, 557, 3, 1, 9, 30009, 30006, 93, "Vengeance", "Rebound damage to an opponent", fonts, 36, 0, 5);
		addLunar3RunesBigBox(30314, 9075, 565, 563, 3, 2, 5, 30014, 30012, 91, "Heal Group", "Transfer up to 75% of hitpoints\\n to a group", fonts, 37, 0, 5);
		addLunar3RunesBigBox(30322, 9075, 564, 563, 2, 1, 0, 30013, 30012, 92, "Spellbook Swap", "Change to another spellbook for 1\\nspell cast", fonts, 38, 0, 5);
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
		// TODO Auto-generated method stub
		return false;
	}

}
