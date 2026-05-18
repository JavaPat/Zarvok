package ps.disergent.client;

public final class ObjectDefinition {

	public static final Model[] parts = new Model[4];

	final static int[] hotSpotIDs = new int[] {13374, 13375, 13376, 13377, 13378, 39260, 39261, 39262, 39263, 39264, 39265, 2715, 13366, 13367, 13368, 13369, 13370, 13371, 13372,
			15361, 15362, 15363, 15366, 15367, 15364, 15365, 15410, 15412, 15411, 15414, 15415, 15413, 15416, 15416, 15418, 15419, 15419, 15419, 15419, 15419, 15419, 15419, 15419, 15402,
			15405, 15401, 15398, 15404, 15403, 15400, 15400, 15399, 15302, 15302, 15302, 15302, 15302, 15302, 15304, 15303, 15303, 15301, 15300, 15300, 15300, 15300, 15299, 15299, 15299,
			15299, 15298, 15443, 15445, 15447, 15446, 15444, 15441, 15439, 15448, 15450, 15266, 15265, 15264, 15263, 15263, 15263, 15263, 15263, 15263, 15263, 15263, 15267, 15262, 15260,
			15261, 15268, 15379, 15378, 15377, 15386, 15383, 15382, 15384, 34255, 15380, 15381, 15346, 15344, 15345, 15343, 15342, 15296, 15297, 15297, 15294, 15293, 15292, 15291, 15290,
			15289, 15288, 15287, 15286, 15282, 15281, 15280, 15279, 15278, 15277, 15397, 15396, 15395, 15393, 15392, 15394, 15390, 15389, 15388, 15387, 44909, 44910, 44911, 44908, 15423,
			15423, 15423, 15423, 15420, 48662, 15422, 15421, 15425, 15425, 15424, 18813, 18814, 18812, 18815, 18811, 18810, 15275, 15275, 15271, 15271, 15276, 15270, 15269, 13733, 13733,
			13733, 13733, 13733, 13733, 15270, 15274, 15273, 15406, 15407, 15408, 15409, 15368, 15375, 15375, 15375, 15375, 15376, 15376, 15376, 15376, 15373, 15373, 15374, 15374, 15370,
			15371, 15372, 15369, 15426, 15426, 15435, 15438, 15434, 15434, 15431, 15431, 15431, 15431, 15436, 15436, 15436, 15436, 15436, 15436, 15437, 15437, 15437, 15437, 15437, 15437,
			15350, 15348, 15347, 15351, 15349, 15353, 15352, 15354, 15356, 15331, 15331, 15331, 15331, 15355, 15355, 15355, 15355, 15330, 15330, 15330, 15330, 15331, 15331, 15323, 15325,
			15325, 15324, 15324, 15329, 15328, 15326, 15327, 15325, 15325, 15324, 15324, 15330, 15330, 15330, 15330, 15331, 15331, 34138, 15330, 15330, 34138, 34138, 15330, 34138, 15330,
			15331, 15331, 15337, 15336, 39230, 39231, 36692, 39229, 36676, 34138, 15330, 15330, 34138, 34138, 15330, 34138, 15330, 15331, 15331, 36675, 36672, 36672, 36675, 36672, 36675,
			36675, 36672, 15331, 15331, 15330, 15330, 15257, 15256, 15259, 15259, 15327, 15326
	};

	public static boolean lowMem;

	public static Stream stream;

	public static Stream stream667;

	public static Stream streamOSRS;

	public static int[] streamIndices;

	public static int[] streamIndices667;

	public static int[] streamIndicesOSRS;

	public static Client clientInstance;

	public static int cacheIndex;

	public static MRUNodes models = new MRUNodes(30);

	public static ObjectDefinition[] cache;

	public static MRUNodes baseModels = new MRUNodes(500);

	public boolean oldschool;

	public boolean aBoolean736;

	public byte aByte737;

	public int translateX;

	public String name;

	public int scaleZ;

	public byte aByte742;

	public int width;

	public int translateY;

	public int anInt746;

	public int[] originalModelColors;

	public int scaleX;

	public int configId;

	public boolean inverted;

	public int type;

	public boolean impenetrable;

	public int anInt758;

	public int morphisms[];

	public int supportItems;

	public int length;

	public boolean aBoolean762;

	public boolean aBoolean764;

	public boolean aBoolean766;

	public boolean solid;

	public int surroundings;

	public boolean delayShading;

	public int scaleY;

	public int[] modelIds;

	public int varbitIndex;

	public int anInt775;

	public int[] modelTypes;

	public byte description[];

	public boolean hasActions;

	public boolean aBoolean779;

	public int animation;

	public int translateZ;

	public int[] modifiedModelColors;

	public String actions[];

	public ObjectDefinition() {
		type = -1;
	}

	public static void unpackConfig(StreamLoader streamLoader) {
		stream = new Stream(streamLoader.getDataForName("loc.dat"));
		Stream stream = new Stream(streamLoader.getDataForName("loc.idx"));
		stream667 = new Stream(streamLoader.getDataForName("loc2.dat"));
		Stream streamIdx667 = new Stream(streamLoader.getDataForName("loc2.idx"));
		streamOSRS = new Stream(FileUtil.readAllBytes(Signlink.findcachedir(), "raw", "osrs", "loc.dat"));
		Stream streamIdxOSRS = new Stream(FileUtil.readAllBytes(Signlink.findcachedir(), "raw", "osrs", "loc.idx"));

		int totalObjects = stream.readUShort();
		int totalObjects667 = streamIdx667.readUShort();
		int totalObjectsOSRS = streamIdxOSRS.readUShort();

		streamIndices = new int[totalObjects];
		streamIndices667 = new int[totalObjects667];
		streamIndicesOSRS = new int[totalObjectsOSRS];

		int i = 2;
		for (int j = 0; j < totalObjects; j++) {
			streamIndices[j] = i;
			i += stream.readUShort();
		}

		i = 2;
		for (int j = 0; j < totalObjects667; j++) {
			streamIndices667[j] = i;
			i += streamIdx667.readUShort();
		}

		i = 2;
		for (int j = 0; j < totalObjectsOSRS; j++) {
			streamIndicesOSRS[j] = i;
			i += streamIdxOSRS.readUShort();
		}

		cache = new ObjectDefinition[20];
		for (int k = 0; k < 20; k++)
			cache[k] = new ObjectDefinition();
	}

	public static ObjectDefinition forID(int i) {
		for (int j = 0; j < 20; j++)
			if (cache[j].type == i)
				return cache[j];

		if (i >= 70_000) {
			cacheIndex = (cacheIndex + 1) % 20;
			ObjectDefinition class46 = cache[cacheIndex];
			int id = i - 70_000;
			if (id < 0 || id >= streamIndicesOSRS.length) {
				return null;
			}
			streamOSRS.position = streamIndicesOSRS[id];
			class46.type = i;
			class46.setDefaults();
			class46.readValuesOSRS(streamOSRS);
			class46.oldschool = true;
			if (class46.morphisms != null) {
				for (int k = 0; k < class46.morphisms.length; k++) {
					class46.morphisms[k] += 70_000;
				}
			}
			return ObjectDefHardCode.get(class46);
		}

		boolean forceNew = false;
		int[] forceNewIds = {21792, 37682, 733};
		for (int force : forceNewIds) {
			if (force == i) {
				forceNew = true;
				break;
			}
		}

		if (forceNew || i >= streamIndices.length) {
			if (i >= streamIndices667.length)
				return null;
			return forIDNew(i);
		}

		cacheIndex = (cacheIndex + 1) % 20;
		ObjectDefinition class46 = cache[cacheIndex];
		stream.position = streamIndices[i];
		class46.type = i;
		class46.setDefaults();
		class46.readValues(stream);
		return ObjectDefHardCode.get(class46);
	}

	public static ObjectDefinition forIDNew(int i) {
		for (int j = 0; j < 20; j++)
			if (cache[j].type == i)
				return cache[j];
		cacheIndex = (cacheIndex + 1) % 20;
		ObjectDefinition class46 = cache[cacheIndex];
		stream667.position = streamIndices667[i];
		class46.type = i;
		class46.setDefaults();
		class46.readValues(stream667);
		return ObjectDefHardCode.get(class46);
	}

	public static void nullLoader() {
		baseModels = null;
		models = null;
		streamIndices = null;
		cache = null;
		stream = null;
	}

	public void setDefaults() {
		oldschool = false;
		modelIds = null;
		modelTypes = null;
		name = null;
		description = null;
		modifiedModelColors = null;
		originalModelColors = null;
		width = 1;
		length = 1;
		solid = true;
		impenetrable = true;
		hasActions = false;
		aBoolean762 = false;
		delayShading = false;
		aBoolean764 = false;
		animation = -1;
		anInt775 = 16;
		aByte737 = 0;
		aByte742 = 0;
		actions = null;
		anInt746 = -1;
		anInt758 = -1;
		inverted = false;
		aBoolean779 = true;
		scaleX = 128;
		scaleY = 128;
		scaleZ = 128;
		surroundings = 0;
		translateX = 0;
		translateY = 0;
		translateZ = 0;
		aBoolean736 = false;
		aBoolean766 = false;
		supportItems = -1;
		varbitIndex = -1;
		configId = -1;
		morphisms = null;
	}

	public void method574(OnDemandFetcher class42_sub1) {
		if (modelIds == null)
			return;
		for (int j = 0; j < modelIds.length; j++)
			class42_sub1.method560(modelIds[j] & 0xffff, 0);
	}

	public boolean method577(int i) {
		if (modelTypes == null) {
			if (modelIds == null)
				return true;
			if (i != 10)
				return true;
			boolean flag1 = true;
			for (int k = 0; k < modelIds.length; k++)
				flag1 &= Model.loaded(modelIds[k] & 0xffff, oldschool ? 7 : 0, oldschool ? 2 : 0);
			return flag1;
		}
		for (int j = 0; j < modelTypes.length; j++)
			if (modelTypes[j] == i)
				return Model.loaded(modelTypes[j] & 0xffff, oldschool ? 7 : 0, oldschool ? 2 : 0);

		return true;
	}

	public Model modelAt(int i, int j, int k, int l, int i1, int j1, int k1) {
		Model model = model(i, k1, j);
		if (model == null)
			
			return null;
		if (aBoolean762 || delayShading)
			model = new Model(aBoolean762, delayShading, model);
		if (aBoolean762) {
			int l1 = (k + l + i1 + j1) / 4;
			for (int i2 = 0; i2 < model.vertexCount; i2++) {
				int j2 = model.vertexX[i2];
				int k2 = model.vertexZ[i2];
				int l2 = k + ((l - k) * (j2 + 64)) / 128;
				int i3 = j1 + ((i1 - j1) * (j2 + 64)) / 128;
				int j3 = l2 + ((i3 - l2) * (k2 + 64)) / 128;
				model.vertexY[i2] += j3 - l1;
			}

			model.method467();
		}
		
		return model;
	}

	public boolean method579() {
		if (modelIds == null)
			return true;
		boolean flag1 = true;
		for (int i = 0; i < modelIds.length; i++)
			flag1 &= Model.loaded(modelIds[i] & 0xffff, oldschool ? 7 : 0, oldschool ? 2 : 0);
		return flag1;
	}

	public ObjectDefinition method580() {
		int configIndex = -1;
		if (varbitIndex != -1) {
			VarBit varBit = VarBit.cache[varbitIndex];
			int j = varBit.setting;
			int k = varBit.low;
			int l = varBit.high;
			int i1 = Client.BIT_MASKS[l - k];
			configIndex = clientInstance.settings[j] >> k & i1;
		} else if (configId != -1) {
			configIndex = clientInstance.settings[configId];
		}
		if (configIndex < 0 || configIndex >= morphisms.length || morphisms[configIndex] == -1)
			return null;
		else {
			return forID(morphisms[configIndex]);
		}
	}

	public Model model(int type, int frame, int orientation) {
		Model base = null;
		long key;

		if (modelTypes == null) {
			if (type != 10) {
				return null;
			}

			key = (long) ((this.type << 8) + orientation) + ((long) (frame + 1) << 32);

			Model model = (Model) models.insertFromCache(key);
			if (model != null) {
				ApplyingTexture.applyOBJTexturing(model, type);
				return model;
			}

			if (modelIds == null) {
				return null;
			}

			boolean invert = inverted ^ (orientation > 3);
			int count = modelIds.length;

			for (int index = 0; index < count; index++) {
				int id = modelIds[index];
				if (invert) {
					id += 0x10000;
				}

				base = (Model) baseModels.insertFromCache(id + (oldschool ? 70_000 : 0));

				if (base == null) {
					base = Model.getModel(id & 0xffff, oldschool ? 7 : 0, oldschool ? 2 : 0);

					if (base == null) {
						return null;
					}

					if (invert) {
						base.invert();
					}

					baseModels.removeFromCache(base, id + (oldschool ? 70_000 : 0));
				}

				if (count > 1) {
					parts[index] = base;
				}
			}

			if (count > 1) {
				base = new Model(count, parts);
			}
		} else {
			int index = -1;
			for (int i = 0; i < modelTypes.length; i++) {
				if (modelTypes[i] != type) {
					continue;
				}

				index = i;
				break;
			}

			if (index == -1) {
				return null;
			}

			key = (long) ((this.type << 8) + (index << 3) + orientation) + ((long) (frame + 1) << 32);
			Model model = (Model) models.insertFromCache(key);
			if (model != null) {
				ApplyingTexture.applyOBJTexturing(model, type);
				return model;
			}

			if (modelIds == null) {
				return null;
			}

			int id = modelIds[index];
			boolean invert = inverted ^ (orientation > 3);
			if (invert) {
				id += 0x10000;
			}

			base = (Model) baseModels.insertFromCache(id);
			if (base == null) {
				base = Model.getModel(id & 0xffff, oldschool ? 7 : 0, oldschool ? 2 : 0);

				if (base == null) {
					return null;
				}

				if (invert) {
					base.invert();
				}

				baseModels.removeFromCache(base, id);
			}
		}

		boolean scale = scaleX != 128 || scaleY != 128 || scaleZ != 128;
		boolean translate = translateX != 0 || translateY != 0 || translateZ != 0;

		Model model = new Model(modifiedModelColors == null, Frame.isInvalid(frame), orientation == 0 && frame == -1 && !scale && !translate, base);
		if (frame != -1) {
			model.skin();

			if (oldschool) {
				model.apply_osrs(frame);
			} else {
				model.apply_602(frame);
			}

			model.faceGroups = null;
			model.vertexGroups = null;
		}

		while (orientation-- > 0) {
			model.rotateClockwise();
		}

		if (modifiedModelColors != null) {
			for (int index = 0; index < modifiedModelColors.length; index++) {
				model.setColors(modifiedModelColors[index], originalModelColors[index]);
			}
		}

		if (scale) {
			model.scale(scaleX, scaleZ, scaleY);
		}

		if (translate) {
			model.translate(translateX, translateY, translateZ);
		}
		ApplyingTexture.applyOBJTexturing(model, type);
		model.light(64 + aByte737, 768 + aByte742 * 5, -50, -10, -50, !delayShading);

		if (supportItems == 1) {
			model.anInt1654 = model.modelHeight;
		}

		models.removeFromCache(model, key);
		
		return model;
	}

	private void readValuesOSRS(Stream buffer) {
		int opcode;
		do {
			opcode = buffer.readUnsignedByte();
			if (opcode == 0)
				break;
			if (opcode == 1) {
				int modelLength = buffer.readUnsignedByte();
				modelIds = new int[modelLength];
				modelTypes = new int[modelLength];
				for (int i2 = 0; i2 < modelLength; i2++) {
					modelIds[i2] = buffer.readUShort();
					modelTypes[i2] = buffer.readUnsignedByte();
				}
			} else if (opcode == 2)
				name = buffer.readString();
			else if (opcode == 3)
				description = buffer.readString().getBytes();
			else if (opcode == 5) {
				int length = buffer.readUnsignedByte();
				modelTypes = null;
				modelIds = new int[length];
				for (int l1 = 0; l1 < length; l1++)
					modelIds[l1] = buffer.readUShort();
			} else if (opcode == 14)
				length = buffer.readUnsignedByte();
			else if (opcode == 15)
				width = buffer.readUnsignedByte();
			else if (opcode == 17)
				solid = false;
			else if (opcode == 18)
				impenetrable = false;
			else if (opcode == 19) {
				hasActions = buffer.readUnsignedByte() == 1;
			} else if (opcode == 21)
				aBoolean762 = true;
			else if (opcode == 22)
				delayShading = true;
			else if (opcode == 23)
				aBoolean764 = true;
			else if (opcode == 24) {
				animation = buffer.readUShort() + 20_000;
				if (animation == 65535) {
					animation = -1;
				}
			} else if (opcode == 27) {
			} else if (opcode == 28)
				anInt775 = buffer.readUnsignedByte();
			else if (opcode == 29)
				aByte737 = buffer.readSignedByte();
			else if (opcode == 39)
				aByte742 = buffer.readSignedByte();
			else if (opcode >= 30 && opcode < 39) {
				if (actions == null)
					actions = new String[10];
				actions[opcode - 30] = buffer.readString();
				if (actions[opcode - 30].equalsIgnoreCase("hidden"))
					actions[opcode - 30] = null;
			} else if (opcode == 40) {
				int i1 = buffer.readUnsignedByte();
				originalModelColors = new int[i1];
				modifiedModelColors = new int[i1];
				for (int i2 = 0; i2 < i1; i2++) {
					modifiedModelColors[i2] = buffer.readUShort();
					originalModelColors[i2] = buffer.readUShort();
				}
			} else if (opcode == 41) {
				int length = buffer.readUnsignedByte();
				for (int textureId = 0; textureId < length; textureId++) {
					buffer.readUShort();
					buffer.readUShort();
				}
			} else if (opcode == 62)
				inverted = true;
			else if (opcode == 64)
				aBoolean779 = false;
			else if (opcode == 65)
				scaleX = buffer.readUShort();
			else if (opcode == 66)
				scaleY = buffer.readUShort();
			else if (opcode == 67)
				scaleZ = buffer.readUShort();
			else if (opcode == 68)
				anInt758 = buffer.readUShort();
			else if (opcode == 69)
				surroundings = buffer.readUnsignedByte();
			else if (opcode == 70)
				translateX = buffer.readSignedWord();
			else if (opcode == 71)
				translateY = buffer.readSignedWord();
			else if (opcode == 72)
				translateZ = buffer.readSignedWord();
			else if (opcode == 73)
				aBoolean736 = true;
			else if (opcode == 74) {
				aBoolean766 = true;
			} else if (opcode == 75) {
				supportItems = buffer.readUnsignedByte();
			} else if (opcode == 78) {
				buffer.readUShort(); // ambient sound id
				buffer.readUnsignedByte();
			} else if (opcode == 79) {
				buffer.readUShort();
				buffer.readUShort();
				buffer.readUnsignedByte();
				int len = buffer.readUnsignedByte();

				for (int i = 0; i < len; i++) {
					buffer.readUShort();
				}
			} else if (opcode == 81) {
				buffer.readUnsignedByte();
			} else if (opcode == 82) {
				anInt746 = buffer.readUShort();
				if (anInt746 == 0xFFFF) {
					anInt746 = -1;
				}
			} else if (opcode == 77 || opcode == 92) {
				varbitIndex = buffer.readUShort();
				if (varbitIndex == 0xFFFF) {
					varbitIndex = -1;
				}

				configId = buffer.readUShort();
				if (configId == 0xFFFF) {
					configId = -1;
				}

				int value = -1;
				if (opcode == 92) {
					value = buffer.readUShort();
					if (value == 0xFFFF) {
						value = -1;
					}
				}

				int len = buffer.readUnsignedByte();

				morphisms = new int[len + 2];
				for (int i = 0; i <= len; ++i) {
					morphisms[i] = buffer.readUShort();
					if (morphisms[i] == 0xFFFF) {
						morphisms[i] = -1;
					}
				}
				morphisms[len + 1] = value;
			} else {
				System.out.println("invalid opcode: " + opcode);
			}
		} while (true);
		if (name != null && !name.equals("null")) {
			hasActions = modelIds != null && (modelTypes == null || modelTypes[0] == 10);
			if (actions != null)
				hasActions = true;
		}
		if (aBoolean766) {
			solid = false;
			impenetrable = false;
		}
		if (supportItems == -1) {
			supportItems = solid ? 1 : 0;
		}
	}

	public void readValues(Stream stream) {
		int i = -1;
		label0:
		do {
			int opcode;
			do {
				opcode = stream.readUnsignedByte();
				if (opcode == 0)
					break label0;
				if (opcode == 1) {
					int k = stream.readUnsignedByte();
					if (k > 0)
						if (modelIds == null || lowMem) {
							modelTypes = new int[k];
							modelIds = new int[k];
							for (int k1 = 0; k1 < k; k1++) {
								modelIds[k1] = stream.readUShort();
								modelTypes[k1] = stream.readUnsignedByte();
							}
						} else {
							stream.position += k * 3;
						}
				} else if (opcode == 2)
					name = stream.readString();
				else if (opcode == 3)
					description = stream.readBytes();
				else if (opcode == 5) {
					int l = stream.readUnsignedByte();
					if (l > 0)
						if (modelIds == null || lowMem) {
							modelTypes = null;
							modelIds = new int[l];
							for (int l1 = 0; l1 < l; l1++)
								modelIds[l1] = stream.readUShort();
						} else {
							stream.position += l * 2;
						}
				} else if (opcode == 14)
					length = stream.readUnsignedByte(); // width
				else if (opcode == 15)
					width = stream.readUnsignedByte(); // length
				else if (opcode == 17)
					solid = false;
				else if (opcode == 18)
					impenetrable = false;
				else if (opcode == 19) {
					i = stream.readUnsignedByte();
					if (i == 1)
						hasActions = true;
				} else if (opcode == 21)
					aBoolean762 = true;
				else if (opcode == 22)
					delayShading = false;
				else if (opcode == 23)
					aBoolean764 = true;
				else if (opcode == 24) {
					animation = stream.readUShort();
					if (animation == 65535) {
						animation = -1;
					}
				} else if (opcode == 28)
					anInt775 = stream.readUnsignedByte();
				else if (opcode == 29)
					aByte737 = stream.readSignedByte();
				else if (opcode == 39)
					aByte742 = stream.readSignedByte();
				else if (opcode >= 30 && opcode < 39) {
					if (actions == null)
						actions = new String[10];
					actions[opcode - 30] = stream.readString();
					if (actions[opcode - 30].equalsIgnoreCase("hidden"))
						actions[opcode - 30] = null;
				} else if (opcode == 40) {
					int i1 = stream.readUnsignedByte();
					modifiedModelColors = new int[i1];
					originalModelColors = new int[i1];
					for (int i2 = 0; i2 < i1; i2++) {
						modifiedModelColors[i2] = stream.readUShort();
						originalModelColors[i2] = stream.readUShort();
					}
				} else if (opcode == 60)
					anInt746 = stream.readUShort();
				else if (opcode == 62)
					inverted = true;
				else if (opcode == 64)
					aBoolean779 = false;
				else if (opcode == 65)
					scaleX = stream.readUShort();
				else if (opcode == 66)
					scaleY = stream.readUShort();
				else if (opcode == 67)
					scaleZ = stream.readUShort();
				else if (opcode == 68)
					anInt758 = stream.readUShort();
				else if (opcode == 69)
					surroundings = stream.readUnsignedByte();
				else if (opcode == 70)
					translateX = stream.readSignedWord();
				else if (opcode == 71)
					translateY = stream.readSignedWord();
				else if (opcode == 72)
					translateZ = stream.readSignedWord();
				else if (opcode == 73)
					aBoolean736 = true;
				else if (opcode == 74) {
					aBoolean766 = true;
				} else {
					if (opcode != 75)
						continue;
					supportItems = stream.readUnsignedByte();
				}
				continue label0;
			} while (opcode != 77);
			varbitIndex = stream.readUShort();
			if (varbitIndex == 65535)
				varbitIndex = -1;
			configId = stream.readUShort();
			if (configId == 65535)
				configId = -1;
			int j1 = stream.readUnsignedByte();
			morphisms = new int[j1 + 1];
			for (int j2 = 0; j2 <= j1; j2++) {
				morphisms[j2] = stream.readUShort();
				if (morphisms[j2] == 65535)
					morphisms[j2] = -1;
			}

		} while (true);
		if (i == -1) {
			hasActions = modelIds != null && (modelTypes == null || modelTypes[0] == 10);
			if (actions != null)
				hasActions = true;
		}
		if (aBoolean766) {
			solid = false;
			impenetrable = false;
		}
		if (supportItems == -1)
			supportItems = solid ? 1 : 0;
	}

}
