package ps.disergent.client;

public final class NpcDefinition {
	public int rdc = 0;
	public int rdc2 = 0;
	public int rdc3 = 0;

	public static int anInt56;

	public static Stream stream;

	public static Stream streamOSRS;

	public static int[] streamIndices;

	public static int[] streamIndicesOSRS;

	public static NpcDefinition[] cache;

	public static Client clientInstance;

	public static MRUNodes mruNodes = new MRUNodes(30);

	public boolean oldschool;

	public int rotateAnticlockwiseAnimation;

	public int varbit;

	public int halfTurnAnimation;

	public int varp;

	public int combatLevel;

	public String name;

	public String actions[];

	public int walkingAnimation;

	public byte size;

	public int[] replacementColors;

	public int[] additionalModels;

	public int overheadIcon;

	public int[] originalColors;

	public int standAnimation;

	public int id;

	public int anInt79;

	public int rotateClockwiseAnimation;

	public boolean containsActions;

	public int lightModifier;

	public int scaleZ;

	public boolean visibleOnMinimap;

	public int morphisms[];

	public byte description[];

	public int scaleXY;

	public int shadowModifier;

	public boolean aBoolean93;

	public int[] modelIds;

	public NpcDefinition() {
		rotateAnticlockwiseAnimation = -1;
		varbit = -1;
		halfTurnAnimation = -1;
		varp = -1;
		combatLevel = -1;
		walkingAnimation = -1;
		size = 1;
		overheadIcon = -1;
		standAnimation = -1;
		id = -1;
		anInt79 = 32;
		rotateClockwiseAnimation = -1;
		containsActions = true;
		scaleZ = 128;
		visibleOnMinimap = true;
		scaleXY = 128;
		aBoolean93 = false;
		oldschool = false;
	}

	public static void unpackConfig(StreamLoader streamLoader) {
		stream = new Stream(streamLoader.getDataForName("npc.dat"));
		Stream stream2 = new Stream(streamLoader.getDataForName("npc.idx"));
		int totalNPCs = stream2.readUShort();
		streamIndices = new int[totalNPCs];
		int i = 2;
		for (int j = 0; j < totalNPCs; j++) {
			streamIndices[j] = i;
			i += stream2.readUShort();
		}

		streamOSRS = new Stream(FileUtil.readAllBytes(Signlink.findcachedir(), "raw", "osrs", "npc.dat"));
		stream2 = new Stream(FileUtil.readAllBytes(Signlink.findcachedir(), "raw", "osrs", "npc.idx"));
		totalNPCs = stream2.readUShort();
		streamIndicesOSRS = new int[totalNPCs];
		i = 2;
		for (int j = 0; j < totalNPCs; j++) {
			streamIndicesOSRS[j] = i;
			i += stream2.readUShort();
		}

		cache = new NpcDefinition[20];
		for (int k = 0; k < 20; k++)
			cache[k] = new NpcDefinition();
	}

	public static NpcDefinition forID(int id) {
		for (int j = 0; j < 20; j++)
			if (cache[j].id == (long) id)
				return cache[j];

		anInt56 = (anInt56 + 1) % 20;
		NpcDefinition definition = cache[anInt56] = new NpcDefinition();

		if (id >= 30_000) {
			if (id - 30_000 >= streamIndicesOSRS.length) {
				return forID(0);
			}

			streamOSRS.position = streamIndicesOSRS[id - 30_000];
			definition.id = id;
			definition.readValuesOSRS(streamOSRS);
			definition.oldschool = true;
			if (definition.morphisms != null) {
				for (int k = 0; k < definition.morphisms.length; k++) {
					definition.morphisms[k] += 30_000;
				}
			}

			return NpcDefinitionHardcode.get(definition);
		}

		if (id >= streamIndices.length)
			id = 0;

		stream.position = streamIndices[id];
		definition.id = id;
		definition.readValues(stream);

		return NpcDefinitionHardcode.get(definition);
	}

	public static NpcDefinition clone(NpcDefinition def, int clone) {
		NpcDefinition def2 = forID(clone);
		def.rotateAnticlockwiseAnimation = def2.rotateAnticlockwiseAnimation;
		def.varbit = def2.varbit;
		def.halfTurnAnimation = def2.halfTurnAnimation;
		def.varp = def2.varp;
		def.combatLevel = def2.combatLevel;
		def.walkingAnimation = def2.walkingAnimation;
		def.size = def2.size;
		def.overheadIcon = def2.overheadIcon;
		def.standAnimation = def2.standAnimation;
		def.anInt79 = def2.anInt79;
		def.rotateClockwiseAnimation = def2.rotateClockwiseAnimation;
		def.containsActions = def2.containsActions;
		def.scaleZ = def2.scaleZ;
		def.visibleOnMinimap = def2.visibleOnMinimap;
		def.scaleXY = def2.scaleXY;
		def.aBoolean93 = def2.aBoolean93;
		def.rdc = def2.rdc;
		def.rdc2 = def2.rdc2;
		def.rdc3 = def2.rdc3;
		return def;
	}

	public static void nullLoader() {
		mruNodes = null;
		streamIndices = null;
		cache = null;
		stream = null;
	}

	public void cloneFrom(int id) {
		NpcDefinition def = forID(id);
		oldschool = def.oldschool;
		rotateAnticlockwiseAnimation = def.rotateAnticlockwiseAnimation;
		varbit = def.varbit;
		halfTurnAnimation = def.halfTurnAnimation;
		varp = def.varp;
		combatLevel = def.combatLevel;
		name = def.name;
		actions = def.actions;
		walkingAnimation = def.walkingAnimation;
		size = def.size;
		replacementColors = def.replacementColors;
		additionalModels = def.additionalModels;
		overheadIcon = def.overheadIcon;
		originalColors = def.originalColors;
		standAnimation = def.standAnimation;
		anInt79 = def.anInt79;
		rotateClockwiseAnimation = def.rotateClockwiseAnimation;
		containsActions = def.containsActions;
		lightModifier = def.lightModifier;
		scaleZ = def.scaleZ;
		visibleOnMinimap = def.visibleOnMinimap;
		morphisms = def.morphisms;
		description = def.description;
		scaleXY = def.scaleXY;
		shadowModifier = def.shadowModifier;
		aBoolean93 = def.aBoolean93;
		modelIds = def.modelIds;
	}

	public int[] models() {
		
		return modelIds;
	}

	public Model model() {
		if (morphisms != null) {
			NpcDefinition definition = morph();
			return definition == null ? null : definition.model();
		}

		if (additionalModels == null) {
			return null;
		}

		boolean unprepared = false;
		for (int i = 0; i < additionalModels.length; i++) {
			if (!Model.loaded(additionalModels[i], oldschool ? 7 : 0, oldschool ? 2 : 0)) {
				unprepared = true;
			}
		}

		if (unprepared) {
			return null;
		}

		Model[] additional = new Model[additionalModels.length];
		for (int index = 0; index < additionalModels.length; index++) {
			additional[index] = Model.getModel(additionalModels[index], oldschool ? 7 : 0, oldschool ? 2 : 0);
		}

		Model model = (additional.length == 1) ? additional[0] : new Model(additional.length, additional);

		if (originalColors != null) {
			for (int index = 0; index < originalColors.length; index++) {
				model.setColors(originalColors[index], replacementColors[index]);
			}
		}
		ApplyingTexture.applyNPCTexturing(model, id);
		if (rdc > 0)
			model.method1337(rdc);
		if (rdc2 != 0)
			model.method1338(rdc2);
		if (rdc3 != 0)
			model.method1339(rdc3);
		return model;
	}

	public NpcDefinition morph() {
		int child = -1;
		if (varbit != -1 && varbit < VarBit.cache.length) {
			VarBit varBit = VarBit.cache[varbit];
			int variable = varBit.setting;
			int low = varBit.low;
			int high = varBit.high;
			int mask = Client.BIT_MASKS[high - low];
			child = clientInstance.settings[variable] >> low & mask;
		} else if (varp != -1) {
			child = clientInstance.settings[varp];
		}

		if (child < 0 || child >= morphisms.length || morphisms[child] == -1) {
			return null;
		}

		return forID(morphisms[child]);
	}

	public Model getAnimatedModel(int primaryFrame, int secondaryFrame, int[] interleaveOrder) {
		if (morphisms != null) {
			NpcDefinition definition = morph();
			if (definition == null) {
				return null;
			}
			return definition.getAnimatedModel(primaryFrame, secondaryFrame, interleaveOrder);
		}

		Model model = (Model) mruNodes.insertFromCache(id);
		if (model == null) {
			boolean unprepared = false;

			for (int modelId : modelIds) {
				if (!Model.loaded(modelId, oldschool ? 7 : 0, oldschool ? 2 : 0)) {
					unprepared = true;
				}
			}

			if (unprepared) {
				return null;
			}

			Model[] models = new Model[modelIds.length];
			for (int part = 0; part < modelIds.length; part++) {
				models[part] = Model.getModel(modelIds[part], oldschool ? 7 : 0, oldschool ? 2 : 0);
			}

			if (models.length == 1) {
				model = models[0];
			} else {
				model = new Model(models.length, models);
			}

			if (originalColors != null) {
				for (int index = 0; index < originalColors.length; index++) {
					model.setColors(originalColors[index], replacementColors[index]);
				}
			}
			if (rdc > 0)
				model.method1337(rdc);
			if (rdc2 != 0)
				model.method1338(rdc2);
			if (rdc3 != 0)
				model.method1339(rdc3);
			ApplyingTexture.applyNPCTexturing(model, id);
			//System.out.println("Applied textures for " + id);
			model.skin();
			model.light(64 + lightModifier, 850 + shadowModifier, -30, -50, -30, true);
		
			mruNodes.removeFromCache(model, id);
		}

		Model empty = Model.EMPTY_MODEL;
		empty.method464(model, Frame.isInvalid(secondaryFrame) & Frame.isInvalid(primaryFrame));

		if (secondaryFrame != -1 && primaryFrame != -1) {
			if (oldschool) {
				empty.apply_osrs(interleaveOrder, primaryFrame, secondaryFrame);
			} else {
				empty.apply(interleaveOrder, primaryFrame, secondaryFrame);
			}
		} else if (secondaryFrame != -1) {
			if (oldschool) {
				empty.apply_osrs(secondaryFrame);
			} else {
				empty.apply_602(secondaryFrame);
			}
		}

		if (scaleXY != 128 || scaleZ != 128) {
			empty.scale(scaleXY, scaleXY, scaleZ);
		}

		empty.method466();
		//ModelUtil.applyNPCTexturing(empty, id);
		empty.faceGroups = null;
		empty.vertexGroups = null;
		if (size == 1) {
			empty.aBoolean1659 = true;
		}
		//ModelUtil.applyNPCTexturing(empty, id);
		//System.out.println("Called for " + id);
		return empty;
	}

	public void readValuesOSRS(Stream stream) {
		rdc = 0;
		rdc2 = 0;
		rdc3 = 0;
		do {
			int i = stream.readUnsignedByte();
			if (i == 0)
				return;
			if (i == 1) {
				int j = stream.readUnsignedByte();
				modelIds = new int[j];
				for (int j1 = 0; j1 < j; j1++)
					modelIds[j1] = stream.readUShort();

			} else if (i == 2)
				name = stream.readString();
			else if (i == 3)
				description = stream.readString().getBytes();
			else if (i == 12)
				size = stream.readSignedByte();
			else if (i == 13)
				standAnimation = stream.readUShort() + 20_000;
			else if (i == 14)
				walkingAnimation = stream.readUShort() + 20_000;
			else if (i == 17) {
				walkingAnimation = stream.readUShort();
				halfTurnAnimation = stream.readUShort();
				rotateClockwiseAnimation = stream.readUShort();
				rotateAnticlockwiseAnimation = stream.readUShort();
				if (walkingAnimation == 65535) {
					walkingAnimation = -1;
				} else {
					walkingAnimation += 20_000;
				}
				if (halfTurnAnimation == 65535) {
					halfTurnAnimation = -1;
				} else {
					halfTurnAnimation += 20_000;
				}
				if (rotateClockwiseAnimation == 65535) {
					rotateClockwiseAnimation = -1;
				} else {
					rotateClockwiseAnimation += 20_000;
				}
				if (rotateAnticlockwiseAnimation == 65535) {
					rotateAnticlockwiseAnimation = -1;
				} else {
					rotateAnticlockwiseAnimation += 20_000;
				}
			} else if (i >= 30 && i < 35) {
				if (actions == null)
					actions = new String[5];
				actions[i - 30] = stream.readString();
				if (actions[i - 30].equalsIgnoreCase("hidden"))
					actions[i - 30] = null;
			} else if (i == 40) {
				int k = stream.readUnsignedByte();
				originalColors = new int[k];
				replacementColors = new int[k];
				for (int i2 = 0; i2 < k; i2++) {
					originalColors[i2] = stream.readUShort();
					replacementColors[i2] = stream.readUShort();
				}
			} else if (i == 60) {
				int l = stream.readUnsignedByte();
				additionalModels = new int[l];
				for (int l1 = 0; l1 < l; l1++)
					additionalModels[l1] = stream.readUShort();

			} else if (i == 90)
				stream.readUShort();
			else if (i == 91)
				stream.readUShort();
			else if (i == 92)
				stream.readUShort();
			else if (i == 93)
				visibleOnMinimap = false;
			else if (i == 95)
				combatLevel = stream.readUShort();
			else if (i == 97)
				scaleXY = stream.readUShort();
			else if (i == 98)
				scaleZ = stream.readUShort();
			else if (i == 99)
				aBoolean93 = true;
			else if (i == 100)
				lightModifier = stream.readSignedByte();
			else if (i == 101)
				shadowModifier = stream.readSignedByte();
			else if (i == 102)
				overheadIcon = stream.readUShort();
			else if (i == 103)
				anInt79 = stream.readUShort();
			else if (i == 106) {
				varbit = stream.readUShort();
				if (varbit == 65535)
					varbit = -1;
				varp = stream.readUShort();
				if (varp == 65535)
					varp = -1;
				int i1 = stream.readUnsignedByte();
				morphisms = new int[i1 + 1];
				for (int i2 = 0; i2 <= i1; i2++) {
					morphisms[i2] = stream.readUShort();
					if (morphisms[i2] == 65535)
						morphisms[i2] = -1;
				}

			} else if (i == 107) {
				containsActions = false;
			}
		} while (true);
	}

	public void readValues(Stream stream) {
		rdc = 0;
		rdc2 = 0;
		rdc3 = 0;
		do {
			int i = stream.readUnsignedByte();
			if (i == 0)
				return;
			if (i == 1) {
				int j = stream.readUnsignedByte();
				modelIds = new int[j];
				for (int j1 = 0; j1 < j; j1++)
					modelIds[j1] = stream.readUShort();
			} else if (i == 2)
				name = stream.readNewString();
			else if (i == 3) {
				description = stream.readNewString().getBytes();
			} else if (i == 12)
				size = stream.readSignedByte();
			else if (i == 13)
				standAnimation = stream.readUShort();
			else if (i == 14) {
				walkingAnimation = stream.readUShort();
			} else if (i == 17) {
				walkingAnimation = stream.readUShort();
				halfTurnAnimation = stream.readUShort();
				rotateClockwiseAnimation = stream.readUShort();
				rotateAnticlockwiseAnimation = stream.readUShort();
				if (walkingAnimation == 65535)
					walkingAnimation = -1;
				if (halfTurnAnimation == 65535)
					halfTurnAnimation = -1;
				if (rotateClockwiseAnimation == 65535)
					rotateClockwiseAnimation = -1;
				if (rotateAnticlockwiseAnimation == 65535)
					rotateAnticlockwiseAnimation = -1;
			} else if (i >= 30 && i < 40) {
				if (actions == null)
					actions = new String[5];
				actions[i - 30] = stream.readNewString();
				if (actions[i - 30].equalsIgnoreCase("hidden"))
					actions[i - 30] = null;
			} else if (i == 40) {
				int k = stream.readUnsignedByte();
				originalColors = new int[k];
				replacementColors = new int[k];
				for (int k1 = 0; k1 < k; k1++) {
					originalColors[k1] = stream.readUShort();
					replacementColors[k1] = stream.readUShort();
				}
			} else if (i == 60) {
				int l = stream.readUnsignedByte();
				additionalModels = new int[l];
				for (int l1 = 0; l1 < l; l1++)
					additionalModels[l1] = stream.readUShort();
			} else if (i == 90)
				stream.readUShort();
			else if (i == 91)
				stream.readUShort();
			else if (i == 92)
				stream.readUShort();
			else if (i == 93)
				visibleOnMinimap = false;
			else if (i == 95)
				combatLevel = stream.readUShort();
			else if (i == 97)
				scaleXY = stream.readUShort();
			else if (i == 98)
				scaleZ = stream.readUShort();
			else if (i == 99)
				aBoolean93 = true;
			else if (i == 100)
				lightModifier = stream.readSignedByte();
			else if (i == 101)
				shadowModifier = stream.readSignedByte() * 5;
			else if (i == 102)
				overheadIcon = stream.readUShort();
			else if (i == 103)
				anInt79 = stream.readUShort();
			else if (i == 106) {
				varbit = stream.readUShort();
				if (varbit == 65535)
					varbit = -1;
				varp = stream.readUShort();
				if (varp == 65535)
					varp = -1;
				int i1 = stream.readUnsignedByte();
				morphisms = new int[i1 + 1];
				for (int i2 = 0; i2 <= i1; i2++) {
					morphisms[i2] = stream.readUShort();
					if (morphisms[i2] == 65535)
						morphisms[i2] = -1;
				}
			} else if (i == 107)
				containsActions = false;
		} while (true);
	}

}
