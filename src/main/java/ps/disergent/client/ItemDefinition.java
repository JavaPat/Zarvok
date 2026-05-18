package ps.disergent.client;

public final class ItemDefinition {
	public int rdc = 0;
	public int rdc2 = 0;
	public int rdc3 = 0;
	public static boolean pack = false;

	public static MRUNodes mruNodes2 = new MRUNodes(50);

	public static boolean isMembers = true;

	public static int TOTAL_ITEMS;

	static MRUNodes mruNodes1 = new MRUNodes(100);

	private static ItemDefinition[] cache;

	private static int cacheIndex;

	private static Stream stream;

	private static Stream stream474;

	private static Stream streamOSRS;
	boolean animateInventory = true;
	private static int[] streamIndices;

	private static int[] streamIndices474;

	private static int[] streamIndicesOSRS;

	public boolean grandexchange;

	public boolean oldschool;

	public boolean osrs;

	public boolean hardcode;

	public int lendID;

	public int lentItemID;

	public int value;// anInt155

	public int[] modifiedModelColors;// newModelColor

	public int[] modifiedTextureColors;

	public int[] originalTextureColors;

	public int id;// anInt157

	public int[] originalModelColors;

	public boolean members;// aBoolean161

	public int secondaryFemaleModel;// femArmModel

	public int primaryMaleModel;// maleWieldModel

	public String groundActions[];

	public int spriteTranslateX;

	public String name;// itemName

	public int modelId;// dropModel

	public int primaryMaleHeadPiece;

	public boolean stackable;// itemStackable

	public int spriteId;

	public String description;// itemExamine

	public int noteInfoId;

	public int spriteScale;

	public int secondaryMaleModel;// maleArmModel

	public String itemActions[];// itemMenuOption

	public int spritePitch;// modelRotateUp

	public int[] stackIDs;// modelStack

	public int spriteTranslateY;//

	public int primaryFemaleHeadPiece;

	public int spriteRoll;// modelRotateRight

	public int primaryFemaleModel;// femWieldModel

	public int[] stackAmounts;// itemAmount

	public int team;

	public int spriteYaw;// modelPositionUp

	int equipOffsetMale1;

	int equipOffsetMale2;

	int equipOffsetFemale1;

	int equipOffsetFemale2;

	public int notedTemplateId;

	private byte femaleTransition;

	private byte origAByte154;

	private int tertiaryFemaleEquipmentModel;

	private int secondaryMaleHeadPiece;

	private int groundScaleX;

	private int secondaryFemaleHeadPiece;

	private int diffusion;

	private int tertiaryMaleEquipmentModel;

	private int groundScaleZ;

	private int groundScaleY;

	private int ambience;

	private byte maleTranslation;

	private byte origAByte205;
	static int red = 926;
	static int green = 22430;
	static int dblue = 43968;
	static int lblue = 38585;
	static int indigo = 4012;
	static int orange = 5056;
	static int yellow = 11200;
	static int purple = 47945;
	static int grey = 60;

	static int maroon = 910;
	static int black = 00;
	static int olive = 13088;
	static int cyan = 32718;
	static int pink = 54088;
	static int magenta = 47902;
	static int lime = 23367;
		static int white = 127;
	static int brown = 2714;
	private ItemDefinition() {
		id = -1;
	}

	public static ItemDefinition forID(int i) {
		return forID(i, false, false);
	}

	public static ItemDefinition forID(int i, boolean ignoreHardcode, boolean forcenew) {
		for (int j = 0; j < 10; j++) {
			if (cache[j].id == i) {
				if (!cache[j].hardcode) {
					if (i < streamIndices474.length && cache[j].oldschool) {
						break;
					}
					if (i < streamIndices474.length && cache[j].oldschool && forcenew) {
						break;
					}
				}
				return cache[j];
			}
		}

		cacheIndex = (cacheIndex + 1) % 10;
		ItemDefinition itemDef = cache[cacheIndex];
		itemDef.id = i;
		itemDef.setDefaults();

		boolean hardcode = ItemDefHardcode.get(itemDef);

		boolean dis = ItemDefCustom.get(itemDef);
		boolean custom = ItemDefDissolve.get(itemDef);
		boolean job = ItemDefBeta.get(itemDef);
		boolean carnage = CustomItems.get(itemDef);
		boolean newe = ItemDefNew.get(itemDef);
		boolean meeb = ItemDefCustom2.get(itemDef);
		boolean pets = ItemDefPets.get(itemDef);

		if (i >= 30_000) {
			if (i - 30_000 >= streamIndicesOSRS.length)
				return null;
			streamOSRS.position = streamIndicesOSRS[i - 30_000];
			itemDef.readValuesOSRS(streamOSRS);
			itemDef.oldschool = true;
			itemDef.osrs = true;
			if (itemDef.noteInfoId != -1)
				itemDef.noteInfoId += 30_000;
			if (itemDef.notedTemplateId != -1)
				itemDef.notedTemplateId += 30_000;
			if (itemDef.stackIDs != null) {
				for (int k = 0; k < itemDef.stackIDs.length; k++) {
					itemDef.stackIDs[k] += 30_000;
				}
			}
		} else if (!hardcode && !forcenew && i < streamIndices474.length) {
			if (i < 0 || i >= streamIndices474.length)
				return null;
			stream474.position = streamIndices474[i];
			itemDef.readValues602(stream474);
			itemDef.oldschool = true;
		} else {
			if (i >= streamIndices.length)
				return null;
			stream.position = streamIndices[i];
			itemDef.readValues(stream);
		}
		switch (itemDef.id) {
		case 6570:
			itemDef.animateInventory = true;
			break;
		}
		/* Customs added here? */
		switch (i) {
		case 2568:
			itemDef.itemActions[2] = "Check charges";
			break;
		}

		if (itemDef.notedTemplateId != -1)
			itemDef.toNote();

		if (!ignoreHardcode) {
			itemDef.hardcode = ItemDefCustom2.get(itemDef);
			   itemDef.hardcode = true;
			    itemDef.oldschool = false;
		}
		if (!ignoreHardcode) {
			itemDef.hardcode = ItemDefHardcode.get(itemDef);
			   itemDef.hardcode = true;
			    itemDef.oldschool = false;
		}
		if (!ignoreHardcode) {
			itemDef.hardcode = ItemDefCustom.get(itemDef);
			itemDef.hardcode = true;
		    itemDef.oldschool = false;
		}

		if (!ignoreHardcode) {
			itemDef.hardcode = ItemDefDissolve.get(itemDef);
			itemDef.hardcode = true;
		    itemDef.oldschool = false;
		}
		if (!ignoreHardcode) {
			itemDef.hardcode = ItemDefBeta.get(itemDef);
			itemDef.hardcode = true;
		    itemDef.oldschool = false;
		}
		if (!ignoreHardcode) {
			itemDef.hardcode = CustomItems.get(itemDef);
			itemDef.hardcode = true;
		    itemDef.oldschool = false;
		}
		if (!ignoreHardcode) {
			itemDef.hardcode = ItemDefNew.get(itemDef);
			itemDef.hardcode = true;
		    itemDef.oldschool = false;
		}

		if (!ignoreHardcode) {
			itemDef.hardcode = ItemDefPets.get(itemDef);
			itemDef.hardcode = true;
		    itemDef.oldschool = false;
		}

		if (itemDef.originalModelColors != null) {
			for (int l = 0; l < itemDef.originalModelColors.length; l++) {
				if (itemDef.originalModelColors[l] == 0)
					itemDef.originalModelColors[l] = 1;
				if (itemDef.modifiedModelColors[l] == 0)
					itemDef.modifiedModelColors[l] = 1;
			}
		}

		return itemDef;
	}

	public static ItemDefinition getWithOldMethod(int i) {
		ItemDefinition itemDef = new ItemDefinition();
		itemDef.id = i;
		itemDef.setDefaults();
		stream.position = streamIndices[i];
		itemDef.readValues(stream);
		return itemDef;
	}

	public static void unpackConfig(StreamLoader archive) {
		stream = new Stream(archive.getDataForName("obj.dat"));
		Stream stream = new Stream(archive.getDataForName("obj.idx"));

		TOTAL_ITEMS = stream.readUShort() + 21;
		streamIndices = new int[TOTAL_ITEMS + 50000];
		int i = 2;
		for (int j = 0; j < TOTAL_ITEMS - 21; j++) {
			streamIndices[j] = i;
			i += stream.readUShort();
		}

		stream474 = new Stream(FileUtil.readAllBytes(Signlink.findcachedir(), "raw", "obj.dat"));
		Stream stream2 = new Stream(FileUtil.readAllBytes(Signlink.findcachedir(), "raw", "obj.idx"));

		int total474 = stream2.readUShort();
		streamIndices474 = new int[total474];
		i = 2;
		for (int j = 0; j < total474; j++) {
			streamIndices474[j] = i;
			i += stream2.readUShort();
		}

		streamOSRS = new Stream(FileUtil.readAllBytes(Signlink.findcachedir(), "raw", "osrs", "obj.dat"));
		Stream stream3 = new Stream(FileUtil.readAllBytes(Signlink.findcachedir(), "raw", "osrs", "obj.idx"));

		int totalOSRS = stream3.readUShort();
		streamIndicesOSRS = new int[totalOSRS];
		i = 2;
		for (int j = 0; j < totalOSRS; j++) {
			streamIndicesOSRS[j] = i;
			i += stream3.readUShort();
		}

		cache = new ItemDefinition[10];
		for (int k = 0; k < 10; k++)
			cache[k] = new ItemDefinition();

		if (pack) {
			for (int k = 0; k < streamIndices474.length; k++) {
				try {
					ItemDefinition def = forID(k, true, false);
					if (def != null) {
						for (int model : def.models()) {
							if (model > 0) {
								if (Client.instance.packModel(model, 5)) {
								}
							}
						}
					}
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		}
	}

	public static void nullLoader() {
		mruNodes2 = null;
		mruNodes1 = null;
		streamIndices = null;
		streamIndices474 = null;
		cache = null;
		stream = null;
		stream474 = null;
	}

	public static Sprite getSprite(int i, int j, int k) {
		
		if (k == 0) {
			Sprite sprite = (Sprite) mruNodes1.insertFromCache(i);
			if (sprite != null && sprite.anInt1445 != j && sprite.anInt1445 != -1) {

				sprite.unlink();
				sprite = null;
			}
			if (sprite != null)

				return sprite;
		}
		ItemDefinition itemDef = forID(i);

if (j > 1 && itemDef.stackIDs != null && itemDef.stackAmounts != null) {
    int pick = -1;
    int n = Math.min(itemDef.stackIDs.length, itemDef.stackAmounts.length);
    for (int k1 = 0; k1 < n; k1++) {
        int threshold = itemDef.stackAmounts[k1];
        if (threshold != 0 && j >= threshold) {
            pick = itemDef.stackIDs[k1];
        }
    }
    if (pick != -1) {
    	itemDef = forID(pick);
    }
}

		if (itemDef.spriteId != -1) {
			Sprite sprite = Client.getSprite(itemDef.spriteId).copy();
			if (k > 0) {
				sprite.outline(0xFFFFFF);
			}
			return sprite;
		}

		Model model = itemDef.method201(1);

		if (model == null)
			return null;
		Sprite sprite = null;
		if (itemDef.notedTemplateId != -1) {
			sprite = getSprite(itemDef.noteInfoId, 10, -1);
			if (sprite == null)
				return null;
		}
		Sprite enabledSprite = new Sprite(32, 32);
		int k1 = Texture.textureInt1;
		int l1 = Texture.textureInt2;
		int ai[] = Texture.lineOffsets;
		int ai1[] = DrawingArea.pixels;
		int i2 = DrawingArea.width;
		int j2 = DrawingArea.height;
		int k2 = DrawingArea.topX;
		int l2 = DrawingArea.bottomX;
		int i3 = DrawingArea.topY;
		int j3 = DrawingArea.bottomY;
		Texture.aBoolean1464 = false;
		DrawingArea.initDrawingArea(32, 32, enabledSprite.myPixels);
		DrawingArea.method336(32, 0, 0, 0, 32);
		Texture.method364();
		Texture.clearDepthBuffer();
		int k3 = itemDef.spriteScale;
		if (k == -1)
			k3 = (int) ((double) k3 * 1.5D);
		if (k > 0)
			k3 = (int) ((double) k3 * 1.04D);
		int l3 = Texture.anIntArray1470[itemDef.spritePitch] * k3 >> 16;
		int i4 = Texture.anIntArray1471[itemDef.spritePitch] * k3 >> 16;
		model.method482(itemDef.spriteRoll, itemDef.spriteYaw, itemDef.spritePitch, itemDef.spriteTranslateX,
				l3 + model.modelHeight / 2 + itemDef.spriteTranslateY, i4 + itemDef.spriteTranslateY);
		for (int i5 = 31; i5 >= 0; i5--) {
			for (int j4 = 31; j4 >= 0; j4--)
				if (enabledSprite.myPixels[i5 + j4 * 32] == 0)
					if (i5 > 0 && enabledSprite.myPixels[(i5 - 1) + j4 * 32] > 1)
						enabledSprite.myPixels[i5 + j4 * 32] = 1;
					else if (j4 > 0 && enabledSprite.myPixels[i5 + (j4 - 1) * 32] > 1)
						enabledSprite.myPixels[i5 + j4 * 32] = 1;
					else if (i5 < 31 && enabledSprite.myPixels[i5 + 1 + j4 * 32] > 1)
						enabledSprite.myPixels[i5 + j4 * 32] = 1;
					else if (j4 < 31 && enabledSprite.myPixels[i5 + (j4 + 1) * 32] > 1)
						enabledSprite.myPixels[i5 + j4 * 32] = 1;

		}

		if (k > 0) {
			for (int j5 = 31; j5 >= 0; j5--) {
				for (int k4 = 31; k4 >= 0; k4--)
					if (enabledSprite.myPixels[j5 + k4 * 32] == 0)
						if (j5 > 0 && enabledSprite.myPixels[(j5 - 1) + k4 * 32] == 1)
							enabledSprite.myPixels[j5 + k4 * 32] = k;
						else if (k4 > 0 && enabledSprite.myPixels[j5 + (k4 - 1) * 32] == 1)
							enabledSprite.myPixels[j5 + k4 * 32] = k;
						else if (j5 < 31 && enabledSprite.myPixels[j5 + 1 + k4 * 32] == 1)
							enabledSprite.myPixels[j5 + k4 * 32] = k;
						else if (k4 < 31 && enabledSprite.myPixels[j5 + (k4 + 1) * 32] == 1)
							enabledSprite.myPixels[j5 + k4 * 32] = k;

			}

		} else if (k == 0) {
			for (int k5 = 31; k5 >= 0; k5--) {
				for (int l4 = 31; l4 >= 0; l4--)
					if (enabledSprite.myPixels[k5 + l4 * 32] == 0 && k5 > 0 && l4 > 0
							&& enabledSprite.myPixels[(k5 - 1) + (l4 - 1) * 32] > 0)
						enabledSprite.myPixels[k5 + l4 * 32] = 0x302020;

			}

		}
		if (itemDef.notedTemplateId != -1) {
			int l5 = sprite.anInt1444;
			int j6 = sprite.anInt1445;
			sprite.anInt1444 = 32;
			sprite.anInt1445 = 32;
			sprite.drawSprite(0, 0);
			sprite.anInt1444 = l5;
			sprite.anInt1445 = j6;
		}
		if (k == 0 && !itemDef.animateInventory) {
			mruNodes1.removeFromCache(enabledSprite, (long) i);
		}
		// if (k == 0)
		// mruNodes1.removeFromCache(enabledSprite, i);
		DrawingArea.initDrawingArea(j2, i2, ai1);
		DrawingArea.setDrawingArea(j3, k2, l2, i3);
		Texture.textureInt1 = k1;
		Texture.textureInt2 = l1;
		Texture.lineOffsets = ai;
		Texture.aBoolean1464 = true;
		if (itemDef.stackable)
			enabledSprite.anInt1444 = 33;
		else
			enabledSprite.anInt1444 = 32;
		enabledSprite.anInt1445 = j;
		return enabledSprite;
	}

	public static Sprite getSpriteNoDecorations(int i, int j, int k) {
		ItemDefinition itemDef = forID(i);
		if (itemDef.stackIDs == null)
			j = -1;
		if (j > 1) {
			int i1 = -1;
			for (int j1 = 0; j1 < 10; j1++)
				if (j >= itemDef.stackAmounts[j1] && itemDef.stackAmounts[j1] != 0)
					i1 = itemDef.stackIDs[j1];

			if (i1 != -1)
				itemDef = forID(i1);
		}
		Model model = itemDef.method201(1);
		if (model == null)
			return null;
		Sprite sprite = null;
		if (itemDef.notedTemplateId != -1) {
			sprite = getSprite(itemDef.noteInfoId, 10, -1);
			if (sprite == null)
				return null;
		}
		Sprite enabledSprite = new Sprite(32, 32);
		int k1 = Texture.textureInt1;
		int l1 = Texture.textureInt2;
		int ai[] = Texture.lineOffsets;
		int ai1[] = DrawingArea.pixels;
		int i2 = DrawingArea.width;
		int j2 = DrawingArea.height;
		int k2 = DrawingArea.topX;
		int l2 = DrawingArea.bottomX;
		int i3 = DrawingArea.topY;
		int j3 = DrawingArea.bottomY;
		Texture.aBoolean1464 = false;
		DrawingArea.initDrawingArea(32, 32, enabledSprite.myPixels);
		DrawingArea.method336(32, 0, 0, 0, 32);
		Texture.method364();
		Texture.clearDepthBuffer();
		int k3 = itemDef.spriteScale;
		if (k == -1)
			k3 = (int) ((double) k3 * 1.5D);
		if (k > 0)
			k3 = (int) ((double) k3 * 1.04D);
		int l3 = Texture.anIntArray1470[itemDef.spritePitch] * k3 >> 16;
		int i4 = Texture.anIntArray1471[itemDef.spritePitch] * k3 >> 16;
		model.method482(itemDef.spriteRoll, itemDef.spriteYaw, itemDef.spritePitch, itemDef.spriteTranslateX,
				l3 + model.modelHeight / 2 + itemDef.spriteTranslateY, i4 + itemDef.spriteTranslateY);

		if (itemDef.notedTemplateId != -1) {
			int l5 = sprite.anInt1444;
			int j6 = sprite.anInt1445;
			sprite.anInt1444 = 32;
			sprite.anInt1445 = 32;
			sprite.drawSprite(0, 0);
			sprite.anInt1444 = l5;
			sprite.anInt1445 = j6;
		}
		if (k == 0)
			mruNodes1.removeFromCache(enabledSprite, i);
		DrawingArea.initDrawingArea(j2, i2, ai1);
		DrawingArea.setDrawingArea(j3, k2, l2, i3);
		Texture.textureInt1 = k1;
		Texture.textureInt2 = l1;
		Texture.lineOffsets = ai;
		Texture.aBoolean1464 = true;
		if (itemDef.stackable)
			enabledSprite.anInt1444 = 33;
		else
			enabledSprite.anInt1444 = 32;
		enabledSprite.anInt1445 = j;
		return enabledSprite;
	}

	public boolean method192(int j) {
		int k = primaryMaleHeadPiece;
		int l = secondaryMaleHeadPiece;
		if (j == 1) {
			k = primaryFemaleHeadPiece;
			l = secondaryFemaleHeadPiece;
		}
		if (k == -1)
			return true;
		boolean flag = true;
		if (!Model.loaded(k, osrs ? 7 : oldschool ? 4 : 0, osrs ? 2 : oldschool ? 1 : 0))
			flag = false;
		if (l != -1 && !Model.loaded(l, osrs ? 7 : oldschool ? 4 : 0, osrs ? 2 : oldschool ? 1 : 0))
			flag = false;
		return flag;
	}

	public int[] models() {
		return new int[] { primaryMaleHeadPiece, secondaryMaleHeadPiece, primaryFemaleHeadPiece,
				secondaryFemaleHeadPiece, primaryMaleModel, secondaryMaleModel, tertiaryMaleEquipmentModel,
				primaryFemaleModel, secondaryFemaleModel, tertiaryFemaleEquipmentModel, modelId, };
	}

	public boolean nameContains(String string) {
		if (name != null) {
			return name.toLowerCase().contains(string.toLowerCase());
		}
		return false;
	}

	public Model method194(int j) {
		int k = primaryMaleHeadPiece;
		int l = secondaryMaleHeadPiece;
		if (j == 1) {
			k = primaryFemaleHeadPiece;
			l = secondaryFemaleHeadPiece;
		}
		if (k == -1)
			return null;
		Model model = Model.getModel(k, osrs ? 7 : oldschool ? 4 : 0, osrs ? 2 : oldschool ? 1 : 0);
		if (l != -1) {
			Model model_1 = Model.getModel(l, osrs ? 7 : oldschool ? 4 : 0, osrs ? 2 : oldschool ? 1 : 0);
			Model aclass30_sub2_sub4_sub6s[] = { model, model_1 };
			model = new Model(2, aclass30_sub2_sub4_sub6s);
		}
		if (modifiedModelColors != null) {
			for (int i1 = 0; i1 < modifiedModelColors.length; i1++)
				model.setColors(modifiedModelColors[i1], originalModelColors[i1]);
		}
		if (originalTextureColors != null) {
			for (int i1 = 0; i1 < originalTextureColors.length; i1++)
				model.setColors(originalTextureColors[i1], modifiedTextureColors[i1]);
		}
	
		ApplyingTexture.applyTexturing(model, id);
		if (rdc > 0)
			model.method1337(rdc);
		if (rdc2 != 0)
			model.method1338(rdc2);
		if (rdc3 != 0)
			model.method1339(rdc3);
		return model;
	}
	
	public boolean method195(int j) {
		int k = primaryMaleModel;
		int l = secondaryMaleModel;
		int i1 = tertiaryMaleEquipmentModel;
		if (j == 1) {
			k = primaryFemaleModel;
			l = secondaryFemaleModel;
			i1 = tertiaryFemaleEquipmentModel;
		}

		if (k == -1)
			return true;
		boolean flag = true;
		if (!Model.loaded(k, osrs ? 7 : oldschool ? 4 : 0, osrs ? 2 : oldschool ? 1 : 0))
			flag = false;
		if (l != -1 && !Model.loaded(l, osrs ? 7 : oldschool ? 4 : 0, osrs ? 2 : oldschool ? 1 : 0))
			flag = false;
		if (i1 != -1 && !Model.loaded(i1, osrs ? 7 : oldschool ? 4 : 0, osrs ? 2 : oldschool ? 1 : 0))
			flag = false;
		return flag;
	}

	public Model getModel(int i) {
	    int j = primaryMaleModel;
	    int k = secondaryMaleModel;
	    int l = tertiaryMaleEquipmentModel;

	    if (i == 1) {
	        j = primaryFemaleModel;
	        k = secondaryFemaleModel;
	        l = tertiaryFemaleEquipmentModel;
	    }

	    if (j == -1)
	        return null;

	    Model model = Model.getModel(j, osrs ? 7 : oldschool ? 4 : 0, osrs ? 2 : oldschool ? 1 : 0);
	    if (model == null)
	        return null;

	    if (k != -1) {
	        if (l != -1) {
	            Model model_1 = Model.getModel(k, osrs ? 7 : oldschool ? 4 : 0, osrs ? 2 : oldschool ? 1 : 0);
	            Model model_3 = Model.getModel(l, osrs ? 7 : oldschool ? 4 : 0, osrs ? 2 : oldschool ? 1 : 0);
	            model = new Model(3, new Model[] { model, model_1, model_3 });
	        } else {
	            Model model_2 = Model.getModel(k, osrs ? 7 : oldschool ? 4 : 0, osrs ? 2 : oldschool ? 1 : 0);
	            model = new Model(2, new Model[] { model, model_2 });
	        }
	    }

	    // apply custom item-specific edits HERE, after all combining
	  /*  if (id == 4913) {//vitur
	        int scale = 80;
	        int offset = (128 - scale) / 2; // = 24

	        model.scale(scale, scale, scale);
	        model.translate(-offset/2, -offset-2, -offset);
	        model.method466();
	    }
	    if (id == 50997) {//tbow
	        int scale = 80;
	        int offset = (128 - scale) / 2; // = 24

	        model.scale(scale, scale, scale);
	        model.translate(-offset/2, -offset/2-15, -offset/2+5);
	        model.method466();
	    }*/

	    if (i == 0 && maleTranslation != 0) {
	        model.translate(equipOffsetMale1, maleTranslation, equipOffsetMale2);
	    }

	    if (i == 1 && femaleTransition != 0) {
	        model.translate(equipOffsetFemale1, femaleTransition, equipOffsetFemale2);
	    }

	    if (modifiedModelColors != null) {
	        for (int i1 = 0; i1 < modifiedModelColors.length; i1++) {
	            model.setColors(modifiedModelColors[i1], originalModelColors[i1]);
	        }
	    }

	    if (originalTextureColors != null) {
	        for (int i1 = 0; i1 < originalTextureColors.length; i1++) {
	            model.setColors(originalTextureColors[i1], modifiedTextureColors[i1]);
	        }
	    }

	    ApplyingTexture.applyTexturing(model, id);

	    if (rdc > 0)
	        model.method1337(rdc);
	    if (rdc2 != 0)
	        model.method1338(rdc2);
	    if (rdc3 != 0)
	        model.method1339(rdc3);

	    return model;
	}

	private void setDefaults() {
		spriteId = -1; // default
		oldschool = false;
		osrs = false;
		hardcode = false;
		equipOffsetMale1 = 0;
		equipOffsetMale2 = 0;
		equipOffsetFemale1 = 0;
		equipOffsetFemale2 = 0;
		origAByte205 = 0;
		origAByte154 = 0;
		modelId = 0;
		name = null;
		description = null;
		modifiedModelColors = null;
		originalModelColors = null;
		spriteScale = 2000;
		spritePitch = 0;
		spriteRoll = 0;
		spriteYaw = 0;
		spriteTranslateX = 0;
		spriteTranslateY = 0;
		stackable = false;
		value = 1;
		members = false;
		groundActions = null;
		itemActions = null;
		primaryMaleModel = -1;
		secondaryMaleModel = -1;
		maleTranslation = 0;
		primaryFemaleModel = -1;
		secondaryFemaleModel = -1;
		femaleTransition = 0;
		tertiaryMaleEquipmentModel = -1;
		tertiaryFemaleEquipmentModel = -1;
		primaryMaleHeadPiece = -1;
		secondaryMaleHeadPiece = -1;
		primaryFemaleHeadPiece = -1;
		secondaryFemaleHeadPiece = -1;
		stackIDs = null;
		stackAmounts = null;
		noteInfoId = -1;
		notedTemplateId = -1;
		groundScaleX = 128;
		groundScaleY = 128;
		groundScaleZ = 128;
		ambience = 0;
		diffusion = 0;
		rdc = 0;
		rdc2 = 0;
		rdc3 = 0;
		team = 0;
		lendID = -1;
		lentItemID = -1;
	}

	public void setName(String name) {
		this.name = name;
	}

	public void setActions(String... actions) {
		itemActions = new String[5];
		for (int i = 0; i < itemActions.length; i++) {
			if (i >= actions.length) {
				break;
			}
			itemActions[i] = actions[i];
		}
	}

	public boolean hasAction(String action) {
		if (itemActions == null)
			return false;
		for (String string : itemActions) {
			if (string != null && string.equalsIgnoreCase(action)) {
				return true;
			}
		}

		return false;
	}

	private void toNote() {
		ItemDefinition itemDef = forID(notedTemplateId);

		if (itemDef == null) {
			return;
		}
		modelId = itemDef.modelId;
		spriteScale = itemDef.spriteScale;
		spritePitch = itemDef.spritePitch;
		spriteRoll = itemDef.spriteRoll;

		spriteYaw = itemDef.spriteYaw;
		spriteTranslateX = itemDef.spriteTranslateX;
		spriteTranslateY = itemDef.spriteTranslateY;
		modifiedModelColors = itemDef.modifiedModelColors;
		originalModelColors = itemDef.originalModelColors;
		ItemDefinition itemDef_1 = forID(noteInfoId);

		if (itemDef_1 == null) {
			return;
		}
		name = itemDef_1.name;
		members = itemDef_1.members;
		value = itemDef_1.value;
		stackable = true;
	}

	public Model method201(int i) {
		if (stackIDs != null && i > 1) {
			int j = -1;
			for (int k = 0; k < 10; k++)
				if (i >= stackAmounts[k] && stackAmounts[k] != 0)
					j = stackIDs[k];

			if (j != -1)
				return forID(j).method201(1);
		}
		Model model = (Model) mruNodes2.insertFromCache(id);
		if (model != null)

			return model;

		model = Model.getModel(modelId, osrs ? 7 : oldschool ? 4 : 0, osrs ? 2 : oldschool ? 1 : 0);

		if (model == null)
			return null;
		if (groundScaleX != 128 || groundScaleY != 128 || groundScaleZ != 128)
			model.scale(groundScaleX, groundScaleZ, groundScaleY);
		
		if (modifiedModelColors != null) {
			for (int l = 0; l < modifiedModelColors.length; l++)
				model.setColors(modifiedModelColors[l], originalModelColors[l]);
		}

		if (originalTextureColors != null) {

			for (int i1 = 0; i1 < originalTextureColors.length; i1++)
				model.setColors(originalTextureColors[i1], modifiedTextureColors[i1]);
		}if (rdc > 0)
			model.method1337(rdc);
		if (rdc2 != 0)
			model.method1338(rdc2);
		if (rdc3 != 0)
			model.method1339(rdc3);
		
		ApplyingTexture.applyTexturing(model, id);
		
		model.light(64 + ambience, 768 + diffusion, -50, -10, -50, true);
		model.aBoolean1659 = true;

		mruNodes2.removeFromCache(model, id);
		
		return model;
	}

	public Model method202(int i) {
		if (stackIDs != null && i > 1) {
			int j = -1;
			for (int k = 0; k < 10; k++)
				if (i >= stackAmounts[k] && stackAmounts[k] != 0)
					j = stackIDs[k];

			if (j != -1)
				return forID(j).method202(1);
		}
		Model model = Model.getModel(modelId, osrs ? 7 : oldschool ? 4 : 0, osrs ? 2 : oldschool ? 1 : 0);
		if (model == null)
			return null;
		if (modifiedModelColors != null) {
			for (int l = 0; l < modifiedModelColors.length; l++)
				model.setColors(modifiedModelColors[l], originalModelColors[l]);
		}
		if (originalTextureColors != null) {
			for (int i1 = 0; i1 < originalTextureColors.length; i1++)
				model.setColors(originalTextureColors[i1], modifiedTextureColors[i1]);
		}
		
		ApplyingTexture.applyTexturing(model, id);
		if (rdc > 0)
			model.method1337(rdc);
		if (rdc2 != 0)
			model.method1338(rdc2);
		if (rdc3 != 0)
			model.method1339(rdc3);
		return model;
	}

	private void readValuesOSRS(Stream stream) {
		while (true) {
			int opcode = stream.readUnsignedByte();
			if (opcode == 0)
				return;
			if (opcode == 1)
				modelId = stream.readUShort();
			else if (opcode == 2)
				name = stream.readString();
			else if (opcode == 3)
				description = stream.readString();
			else if (opcode == 4)
				spriteScale = stream.readUShort();
			else if (opcode == 5)
				spritePitch = stream.readUShort();
			else if (opcode == 6)
				spriteRoll = stream.readUShort();
			else if (opcode == 7) {
				spriteTranslateX = stream.readUShort();
				if (spriteTranslateX > 32767)
					spriteTranslateX -= 0x10000;
			} else if (opcode == 8) {
				spriteTranslateY = stream.readUShort();
				if (spriteTranslateY > 32767)
					spriteTranslateY -= 0x10000;
			} else if (opcode == 10) {
				stream.readShort();
			} else if (opcode == 11)
				stackable = true;
			else if (opcode == 12)
				value = stream.readInt();
			else if (opcode == 16)
				members = true;
			else if (opcode == 23) {
				primaryMaleModel = stream.readUShort();
				maleTranslation = stream.readSignedByte();
				origAByte205 = maleTranslation;
			} else if (opcode == 24)
				secondaryMaleModel = stream.readUShort();
			else if (opcode == 25) {
				primaryFemaleModel = stream.readUShort();
				femaleTransition = stream.readSignedByte();
				origAByte154 = femaleTransition;
			} else if (opcode == 26)
				secondaryFemaleModel = stream.readUShort();
			else if (opcode >= 30 && opcode < 35) {
				if (groundActions == null)
					groundActions = new String[5];
				groundActions[opcode - 30] = stream.readString();
				if (groundActions[opcode - 30].equalsIgnoreCase("hidden"))
					groundActions[opcode - 30] = null;
			} else if (opcode >= 35 && opcode < 40) {
				if (itemActions == null)
					itemActions = new String[5];
				itemActions[opcode - 35] = stream.readString();
			} else if (opcode == 40) {
				int size = stream.readUnsignedByte();
				originalModelColors = new int[size];
				modifiedModelColors = new int[size];
				for (int index = 0; index < size; index++) {
					originalModelColors[index] = stream.readUShort();
					modifiedModelColors[index] = stream.readUShort();
				}
			} else if (opcode == 41) {
				int size = stream.readUnsignedByte();
				originalTextureColors = new int[size];
				modifiedTextureColors = new int[size];
				for (int index = 0; index < size; index++) {
					modifiedTextureColors[index] = stream.readUShort();
					originalTextureColors[index] = stream.readUShort();
				}
			} else if (opcode == 65) {
				grandexchange = true;
			} else if (opcode == 78)
				tertiaryMaleEquipmentModel = stream.readUShort();
			else if (opcode == 79)
				tertiaryFemaleEquipmentModel = stream.readUShort();
			else if (opcode == 90)
				primaryMaleHeadPiece = stream.readUShort();
			else if (opcode == 91)
				primaryFemaleHeadPiece = stream.readUShort();
			else if (opcode == 92)
				secondaryMaleHeadPiece = stream.readUShort();
			else if (opcode == 93)
				secondaryFemaleHeadPiece = stream.readUShort();
			else if (opcode == 95)
				spriteYaw = stream.readUShort();
			else if (opcode == 97)
				noteInfoId = stream.readUShort();
			else if (opcode == 98)
				notedTemplateId = stream.readUShort();
			else if (opcode >= 100 && opcode < 110) {
				if (stackIDs == null) {
					stackIDs = new int[10];
					stackAmounts = new int[10];
				}
				stackIDs[opcode - 100] = stream.readUShort();
				stackAmounts[opcode - 100] = stream.readUShort();
			} else if (opcode == 110)
				groundScaleX = stream.readUShort();
			else if (opcode == 111)
				groundScaleY = stream.readUShort();
			else if (opcode == 112)
				groundScaleZ = stream.readUShort();
			else if (opcode == 113)
				ambience = stream.readSignedByte();
			else if (opcode == 114)
				diffusion = stream.readSignedByte() * 5;
			else if (opcode == 115)
				team = stream.readUnsignedByte();
			else if (opcode == 139)
				stream.readUShort();
			else if (opcode == 140)
				stream.readUShort();
			else if (opcode == 148)
				stream.readUShort();
			else if (opcode == 149)
				stream.readUShort();
			else {
				System.out.println("Error loading item " + id + ", opcode " + opcode);
			}
		}
	}

	public void readValues602(Stream stream) {
		do {
			int i = stream.readUnsignedByte();
			if (i == 0)
				return;
			if (i == 1)
				modelId = stream.readUShort();
			else if (i == 2)
				name = stream.readString();
			else if (i == 3)
				description = stream.readBytes().toString();
			else if (i == 4)
				spriteScale = stream.readUShort();
			else if (i == 5)
				spritePitch = stream.readUShort();
			else if (i == 6)
				spriteRoll = stream.readUShort();
			else if (i == 7) {
				spriteTranslateX = stream.readUShort();
				if (spriteTranslateX > 32767)
					spriteTranslateX -= 0x10000;
			} else if (i == 8) {
				spriteTranslateY = stream.readUShort();
				if (spriteTranslateY > 32767)
					spriteTranslateY -= 0x10000;
			} else if (i == 10)
				stream.readUShort();
			else if (i == 11)
				stackable = true;
			else if (i == 12)
				value = stream.readInt();
			else if (i == 16)
				members = true;
			else if (i == 23) {
				primaryMaleModel = stream.readUShort();
				maleTranslation = stream.readSignedByte();
				origAByte205 = maleTranslation;
			} else if (i == 24)
				secondaryMaleModel = stream.readUShort();
			else if (i == 25) {
				primaryFemaleModel = stream.readUShort();
				femaleTransition = stream.readSignedByte();
				origAByte154 = femaleTransition;
			} else if (i == 26)
				secondaryFemaleModel = stream.readUShort();
			else if (i >= 30 && i < 35) {
				if (groundActions == null)
					groundActions = new String[5];
				groundActions[i - 30] = stream.readString();
				if (groundActions[i - 30].equalsIgnoreCase("hidden"))
					groundActions[i - 30] = null;
			} else if (i >= 35 && i < 40) {
				if (itemActions == null)
					itemActions = new String[5];
				itemActions[i - 35] = stream.readString();
			} else if (i == 40) {
				int j = stream.readUnsignedByte();
				originalModelColors = new int[j];
				modifiedModelColors = new int[j];
				for (int k = 0; k < j; k++) {
					modifiedModelColors[k] = stream.readUShort();
					originalModelColors[k] = stream.readUShort();
				}
			} else if (i == 78)
				tertiaryMaleEquipmentModel = stream.readUShort();
			else if (i == 79)
				tertiaryFemaleEquipmentModel = stream.readUShort();
			else if (i == 90)
				primaryMaleHeadPiece = stream.readUShort();
			else if (i == 91)
				primaryFemaleHeadPiece = stream.readUShort();
			else if (i == 92)
				secondaryMaleHeadPiece = stream.readUShort();
			else if (i == 93)
				secondaryFemaleHeadPiece = stream.readUShort();
			else if (i == 95)
				spriteYaw = stream.readUShort();
			else if (i == 97)
				noteInfoId = stream.readUShort();
			else if (i == 98)
				notedTemplateId = stream.readUShort();
			else if (i >= 100 && i < 110) {
				if (stackIDs == null) {
					stackIDs = new int[10];
					stackAmounts = new int[10];
				}
				stackIDs[i - 100] = stream.readUShort();
				stackAmounts[i - 100] = stream.readUShort();
			} else if (i == 110)
				groundScaleX = stream.readUShort();
			else if (i == 111)
				groundScaleY = stream.readUShort();
			else if (i == 112)
				groundScaleZ = stream.readUShort();
			else if (i == 113)
				ambience = stream.readSignedByte();
			else if (i == 114)
				diffusion = stream.readSignedByte() * 5;
			else if (i == 115)
				team = stream.readUnsignedByte();
		} while (true);
	}

	private void readValues(Stream stream) {
		do {
			int i = stream.readUnsignedByte();
			if (i == 0)
				return;
			if (i == 1) {
				modelId = stream.readUShort();
			} else if (i == 2)
				name = stream.readString();
			else if (i == 3)
				description = stream.readString();
			else if (i == 4)
				spriteScale = stream.readUShort();
			else if (i == 5)
				spritePitch = stream.readUShort();
			else if (i == 6)
				spriteRoll = stream.readUShort();
			else if (i == 7) {
				spriteTranslateX = stream.readUShort();
				if (spriteTranslateX > 32767)
					spriteTranslateX -= 0x10000;
			} else if (i == 8) {
				spriteTranslateY = stream.readUShort();
				if (spriteTranslateY > 32767)
					spriteTranslateY -= 0x10000;
			} else if (i == 10)
				stream.readUShort();
			else if (i == 11)
				stackable = true;
			else if (i == 12)
				value = stream.readUShort();
			else if (i == 16)
				members = true;
			else if (i == 23) {
				primaryMaleModel = stream.readUShort();
				maleTranslation = stream.readSignedByte();
			} else if (i == 24)
				secondaryMaleModel = stream.readUShort();
			else if (i == 25) {
				primaryFemaleModel = stream.readUShort();
				femaleTransition = stream.readSignedByte();
			} else if (i == 26)
				secondaryFemaleModel = stream.readUShort();
			else if (i >= 30 && i < 35) {
				if (groundActions == null)
					groundActions = new String[5];
				groundActions[i - 30] = stream.readString();
				if (groundActions[i - 30].equalsIgnoreCase("hidden"))
					groundActions[i - 30] = null;
			} else if (i >= 35 && i < 40) {
				if (itemActions == null)
					itemActions = new String[5];
				itemActions[i - 35] = stream.readString();
				if (itemActions[i - 35].equalsIgnoreCase("null"))
					itemActions[i - 35] = null;
			} else if (i == 40) {
				int j = stream.readUnsignedByte();
				originalModelColors = new int[j];
				modifiedModelColors = new int[j];
				for (int k = 0; k < j; k++) {
					modifiedModelColors[k] = stream.readUShort();
					originalModelColors[k] = stream.readUShort();
				}
			} else if (i == 78)
				tertiaryMaleEquipmentModel = stream.readUShort();
			else if (i == 79)
				tertiaryFemaleEquipmentModel = stream.readUShort();
			else if (i == 90)
				primaryMaleHeadPiece = stream.readUShort();
			else if (i == 91)
				primaryFemaleHeadPiece = stream.readUShort();
			else if (i == 92)
				secondaryMaleHeadPiece = stream.readUShort();
			else if (i == 93)
				secondaryFemaleHeadPiece = stream.readUShort();
			else if (i == 95)
				spriteYaw = stream.readUShort();
			else if (i == 97)
				noteInfoId = stream.readUShort();
			else if (i == 98)
				notedTemplateId = stream.readUShort();
			else if (i >= 100 && i < 110) {
				if (stackIDs == null) {
					stackIDs = new int[10];
					stackAmounts = new int[10];
				}
				stackIDs[i - 100] = stream.readUShort();
				stackAmounts[i - 100] = stream.readUShort();
			} else if (i == 110)
				groundScaleX = stream.readUShort();
			else if (i == 111)
				groundScaleY = stream.readUShort();
			else if (i == 112)
				groundScaleZ = stream.readUShort();
			else if (i == 113)
				ambience = stream.readSignedByte();
			else if (i == 114)
				diffusion = stream.readSignedByte() * 5;
			else if (i == 115)
				team = stream.readUnsignedByte();
			else if (i == 116)
				lendID = stream.readUShort();
			else if (i == 117)
				lentItemID = stream.readUShort();
		} while (true);
	}

	public byte getOrigByte154() {
		return origAByte154;
	}

	public void setOrigByte154(int origAByte154) {
		this.origAByte154 = (byte) origAByte154;
	}

	public byte getOrigByte205() {
		return origAByte205;
	}

	public void setOrigByte205(int origAByte205) {
		this.origAByte205 = (byte) origAByte205;
	}

	public void setByte154(int aByte154) {
		this.femaleTransition = (byte) aByte154;
	}

	public void setByte205(int aByte205) {
		this.maleTranslation = (byte) aByte205;
	}

	public void cloneFrom(ItemDefinition reg) {
		modelId = reg.modelId;
		spriteScale = reg.spriteScale;
		spritePitch = reg.spritePitch;
		spriteRoll = reg.spriteRoll;
		spriteTranslateX = reg.spriteTranslateX;
		spriteTranslateY = reg.spriteTranslateY;
		spriteYaw = reg.spriteYaw;
		stackable = false;
		members = true;
		primaryMaleModel = reg.primaryMaleModel;
		primaryFemaleModel = reg.primaryFemaleModel;
		itemActions = reg.itemActions;
		setByte154(reg.getOrigByte154());
		setByte205(reg.getOrigByte205());
		modifiedModelColors = reg.modifiedModelColors;
		originalModelColors = reg.originalModelColors;
		value = reg.value;
		tertiaryFemaleEquipmentModel = reg.tertiaryFemaleEquipmentModel;
		notedTemplateId = reg.notedTemplateId;
		secondaryFemaleModel = reg.secondaryFemaleModel;
		groundScaleX = reg.groundScaleX;
		groundActions = reg.groundActions;
		secondaryFemaleHeadPiece = reg.secondaryFemaleHeadPiece;
		primaryMaleHeadPiece = reg.primaryMaleHeadPiece;
		noteInfoId = reg.noteInfoId;
		diffusion = reg.diffusion;
		tertiaryMaleEquipmentModel = reg.tertiaryMaleEquipmentModel;
		secondaryMaleModel = reg.secondaryMaleModel;
		groundScaleZ = reg.groundScaleZ;
		groundScaleY = reg.groundScaleY;
		ambience = reg.ambience;
		primaryFemaleHeadPiece = reg.primaryFemaleHeadPiece;
		stackIDs = reg.stackIDs;
		team = reg.team;
		stackAmounts = reg.stackAmounts;
	}

	@Override
	public String toString() {
		return String.format("id=%s, name=%s", id, name);
	}
	static void recolorSplitHalf(ItemDefinition itemDef, int lowColor, int highColor) {
		Model model = Model.getModel(
			itemDef.modelId,
			itemDef.osrs ? 7 : itemDef.oldschool ? 4 : 0,
			itemDef.osrs ? 2 : itemDef.oldschool ? 1 : 0
		);

		if (model == null || model.colors == null) {
			return;
		}

		java.util.ArrayList<Integer> colors = getUniqueSortedColors(model.colors);
		if (colors.isEmpty()) {
			return;
		}

		int split = colors.size() / 2;

		itemDef.modifiedModelColors = new int[colors.size()];
		itemDef.originalModelColors = new int[colors.size()];

		for (int i = 0; i < colors.size(); i++) {
			itemDef.modifiedModelColors[i] = colors.get(i);
			itemDef.originalModelColors[i] = i < split ? lowColor : highColor;
		}
	}

	static void recolorSplitThirds(ItemDefinition itemDef, int lowColor, int midColor, int highColor) {
		Model model = Model.getModel(
			itemDef.modelId,
			itemDef.osrs ? 7 : itemDef.oldschool ? 4 : 0,
			itemDef.osrs ? 2 : itemDef.oldschool ? 1 : 0
		);

		if (model == null || model.colors == null) {
			return;
		}

		java.util.ArrayList<Integer> colors = getUniqueSortedColors(model.colors);
		if (colors.isEmpty()) {
			return;
		}

		int firstSplit = colors.size() / 3;
		int secondSplit = (colors.size() * 2) / 3;

		itemDef.modifiedModelColors = new int[colors.size()];
		itemDef.originalModelColors = new int[colors.size()];

		for (int i = 0; i < colors.size(); i++) {
			itemDef.modifiedModelColors[i] = colors.get(i);

			if (i < firstSplit) {
				itemDef.originalModelColors[i] = lowColor;
			} else if (i < secondSplit) {
				itemDef.originalModelColors[i] = midColor;
			} else {
				itemDef.originalModelColors[i] = highColor;
			}
		}
	}
	static void recolorSplitFour(ItemDefinition itemDef, int color1, int color2, int color3, int color4) {
		Model model = Model.getModel(
			itemDef.modelId,
			itemDef.osrs ? 7 : itemDef.oldschool ? 4 : 0,
			itemDef.osrs ? 2 : itemDef.oldschool ? 1 : 0
		);

		if (model == null || model.colors == null) {
			return;
		}

		java.util.ArrayList<Integer> colors = getUniqueSortedColors(model.colors);
		if (colors.isEmpty()) {
			return;
		}

		int split1 = colors.size() / 4;
		int split2 = colors.size() / 2;
		int split3 = (colors.size() * 3) / 4;

		itemDef.modifiedModelColors = new int[colors.size()];
		itemDef.originalModelColors = new int[colors.size()];

		for (int i = 0; i < colors.size(); i++) {
			itemDef.modifiedModelColors[i] = colors.get(i);

			if (i < split1) {
				itemDef.originalModelColors[i] = color1;
			} else if (i < split2) {
				itemDef.originalModelColors[i] = color2;
			} else if (i < split3) {
				itemDef.originalModelColors[i] = color3;
			} else {
				itemDef.originalModelColors[i] = color4;
			}
		}
	}

	static void recolorSplitFive(ItemDefinition itemDef, int color1, int color2, int color3, int color4, int color5) {
		Model model = Model.getModel(
			itemDef.modelId,
			itemDef.osrs ? 7 : itemDef.oldschool ? 4 : 0,
			itemDef.osrs ? 2 : itemDef.oldschool ? 1 : 0
		);

		if (model == null || model.colors == null) {
			return;
		}

		java.util.ArrayList<Integer> colors = getUniqueSortedColors(model.colors);
		if (colors.isEmpty()) {
			return;
		}

		int split1 = colors.size() / 5;
		int split2 = (colors.size() * 2) / 5;
		int split3 = (colors.size() * 3) / 5;
		int split4 = (colors.size() * 4) / 5;

		itemDef.modifiedModelColors = new int[colors.size()];
		itemDef.originalModelColors = new int[colors.size()];

		for (int i = 0; i < colors.size(); i++) {
			itemDef.modifiedModelColors[i] = colors.get(i);

			if (i < split1) {
				itemDef.originalModelColors[i] = color1;
			} else if (i < split2) {
				itemDef.originalModelColors[i] = color2;
			} else if (i < split3) {
				itemDef.originalModelColors[i] = color3;
			} else if (i < split4) {
				itemDef.originalModelColors[i] = color4;
			} else {
				itemDef.originalModelColors[i] = color5;
			}
		}
	}

	private static java.util.ArrayList<Integer> getUniqueSortedColors(int[] modelColors) {
		java.util.ArrayList<Integer> colors = new java.util.ArrayList<>();

		for (int color : modelColors) {
			if (color > 0 && color != 65535 && !colors.contains(color)) {
				colors.add(color);
			}
		}

		java.util.Collections.sort(colors);
		return colors;
	}
	static void recolorByGroups(ItemDefinition itemDef, int[] range, int newColor) {

		Model model = Model.getModel(
			itemDef.modelId,
			itemDef.osrs ? 7 : itemDef.oldschool ? 4 : 0,
			itemDef.osrs ? 2 : itemDef.oldschool ? 1 : 0
		);

		if (model == null || model.colors == null) {
			return;
		}

		int start = range[0];
		int end = range[1];

		java.util.ArrayList<Integer> from = new java.util.ArrayList<>();
		java.util.ArrayList<Integer> to = new java.util.ArrayList<>();
		 for (int color : model.colors) {
			    System.out.println(color);
			}
		for (int color : model.colors) {

			if (color >= start && color <= end && !from.contains(color)) {
				from.add(color);
				to.add(newColor);
			}
		}

		itemDef.modifiedModelColors = new int[from.size()];
		itemDef.originalModelColors = new int[to.size()];

		for (int i = 0; i < from.size(); i++) {
			itemDef.modifiedModelColors[i] = from.get(i);
			itemDef.originalModelColors[i] = to.get(i);
		}
}
}
