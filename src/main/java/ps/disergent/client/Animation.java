package ps.disergent.client;

public final class Animation {

	public static int anInt367;

	private static Animation anims[];

	private static Animation anims498[];

	private static Animation animsOSRS[];

	public boolean is474;

	public boolean isOSRS;

	public int frameCount;

	public int primaryFrames[];

	public int secondaryFrames[];

	public int[] durations;

	public int loopOffset;

	public int interleaveOrder[];

	public boolean stretches;

	public int priority;

	public int playerOffhand;

	public int playerMainhand;

	public int maximumLoops;

	public int animatingPrecedence;

	public int anInt364;

	public int replayMode;

	public int id;

	private Animation() {
		loopOffset = -1;
		stretches = false;
		is474 = false;
		isOSRS = false;
		priority = 5;
		playerOffhand = -1; //Removes shield
		playerMainhand = -1; //Removes weapon
		maximumLoops = 99;
		animatingPrecedence = -1; //Stops character from moving
		anInt364 = -1;
		replayMode = 1;
	}

	public static void unpackConfig(StreamLoader streamLoader) {
		Stream stream = new Stream(streamLoader.getDataForName("seq.dat"));
		int length = stream.readUShort();
		if (anims == null)
			anims = new Animation[16_000];
		for (int j = 0; j < length; j++) {
			if (anims[j] == null)
				anims[j] = new Animation();
			anims[j].readValues(stream);
			anims[j].id = j;
		}

		stream = new Stream(FileUtil.readAllBytes(Signlink.findcachedir(), "raw", "seq.dat"));
		length = stream.readUShort();
		if (anims498 == null)
			anims498 = new Animation[length];
		for (int j = 0; j < length; j++) {
			if (anims498[j] == null)
				anims498[j] = new Animation();
			anims498[j].readValues498(stream);
			anims498[j].is474 = true;
			anims498[j].id = j;
		}

		stream = new Stream(FileUtil.readAllBytes(Signlink.findcachedir(), "raw", "osrs", "seq.dat"));
		length = stream.readUShort();
		if (animsOSRS == null)
			animsOSRS = new Animation[length];
		for (int j = 0; j < length; j++) {
			if (animsOSRS[j] == null)
				animsOSRS[j] = new Animation();
			animsOSRS[j].readValuesOSRS(stream);
			animsOSRS[j].isOSRS = true;
			animsOSRS[j].id = j + 20_000;

			if (animsOSRS[j].playerOffhand != -1) {
				animsOSRS[j].playerOffhand += 30_000;
			}
			if (animsOSRS[j].playerMainhand != -1) {
				animsOSRS[j].playerMainhand += 30_000;
			}
		}

        /*
       * Gano anims.
    	 */
		anims[15475] = new Animation(); // runt stand
		anims[15475].frameCount = 24;
		anims[15475].durations = new int[] {4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4
		};
		anims[15475].primaryFrames = new int[] {250675320, 250675227, 250675235, 250675318, 250675289, 250675274, 250675214, 250675239, 250675253, 250675220, 250675243, 250675278, 250675225,
		 250675329, 250675231, 250675327, 250675228, 250675209, 250675298, 250675323, 250675269, 250675207, 250675248, 250675255
		};

		anims[15476] = new Animation(); // runt walk
		anims[15476].frameCount = 10;
		anims[15476].durations = new int[] {7, 7, 7, 7, 7, 7, 7, 3, 3, 1};
		anims[15476].primaryFrames = new int[] {250675240, 250675263, 250675250, 250675234, 250675226, 250675212, 250675286, 250675265, 250675245, 250675236
		};

		anims[15477] = new Animation(); // runt attack
		anims[15477].frameCount = 25;
		anims[15477].anInt364 = 6;
		anims[15477].durations = new int[] {3, 3, 3, 3, 1, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3
		};
		anims[15477].primaryFrames = new int[] {250675268, 250675315, 250675316, 250675288, 250675203, 250675270, 250675293, 250675325, 250675304, 250675299, 250675202, 250675205, 250675251,
		 250675331, 250675261, 250675291, 250675317, 250675322, 250675297, 250675279, 250675332, 250675295, 250675275, 250675292, 250675219
		};

		anims[15478] = new Animation(); // runt defense
		anims[15478].frameCount = 22;
		anims[15478].durations = new int[] {3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3
		};
		anims[15478].primaryFrames = new int[] {250675290, 250675201, 250675213, 250675310, 250675216, 250675333, 250675307, 250675276, 250675266, 250675273, 250675301, 250675252, 250675321,
		 250675282, 250675215, 250675308, 250675281, 250675294, 250675302, 250675210, 250675328, 250675218
		};

		anims[15480] = new Animation(); // runt death
		anims[15480].frameCount = 34;
		anims[15480].animatingPrecedence = 1;
		anims[15480].anInt364 = 10;
		anims[15480].durations = new int[] {3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 1, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 4, 5, 6, 7, 8, 8
		};
		anims[15480].primaryFrames = new int[] {250675257, 250675224, 250675326, 250675237, 250675256, 250675244, 250675217, 250675221, 250675229, 250675241, 250675232, 250675204, 250675283,
		 250675271, 250675267, 250675314, 250675264, 250675246, 250675303, 250675306, 250675260, 250675313, 250675312, 250675277, 250675223, 250675285, 250675296, 250675334, 250675254,
		 250675242, 250675309, 250675311, 250675200, 250675280
		};

		anims[15464] = new Animation(); // beast stand
		anims[15464].frameCount = 24;
		anims[15464].durations = new int[] {5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5
		};
		anims[15464].primaryFrames = new int[] {250609690, 250609706, 250609808, 250609726, 250609712, 250609765, 250609680, 250609705, 250609738, 250609709, 250609687, 250609748, 250609722,
		 250609766, 250609739, 250609747, 250609741, 250609771, 250609778, 250609780, 250609720, 250609727, 250609784, 250609814
		};

		anims[15465] = new Animation(); // beast walk
		anims[15465].frameCount = 28;
		anims[15465].durations = new int[] {3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3
		};
		anims[15465].primaryFrames = new int[] {250609792, 250609730, 250609769, 250609806, 250609801, 250609760, 250609787, 250609749, 250609734, 250609696, 250609689, 250609685, 250609700,
		 250609764, 250609671, 250609731, 250609681, 250609774, 250609821, 250609677, 250609711, 250609742, 250609758, 250609703, 250609721, 250609804, 250609666, 250609737
		};

		anims[15466] = new Animation(); // beast attack meele
		anims[15466].frameCount = 20;
		anims[15466].anInt364 = 6;
		anims[15466].durations = new int[] {3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3
		};
		anims[15466].primaryFrames = new int[] {250609789, 250609819, 250609762, 250609728, 250609793, 250609818, 250609718, 250609704, 250609740, 250609672, 250609756, 250609686, 250609719,
		 250609753, 250609682, 250609674, 250609668, 250609708, 250609678, 250609746
		};

		anims[15468] = new Animation(); // beast defense
		anims[15468].frameCount = 23;
		anims[15468].durations = new int[] {3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3
		};
		anims[15468].primaryFrames = new int[] {250609744, 250609798, 250609698, 250609675, 250609669, 250609750, 250609694, 250609807, 250609803, 250609811, 250609810, 250609714, 250609776,
		 250609800, 250609710, 250609665, 250609713, 250609691, 250609781, 250609743, 250609797, 250609777, 250609794
		};

		anims[15470] = new Animation(); // beast attack mage //1470 gfx
		anims[15470].frameCount = 19;
		anims[15470].anInt364 = 7;
		anims[15470].durations = new int[] {3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3
		};
		anims[15470].primaryFrames = new int[] {250609667, 250609763, 250609755, 250609779, 250609745, 250609799, 250609770, 250609802, 250609767, 250609702, 250609785, 250609679, 250609790,
		 250609816, 250609717, 250609815, 250609809, 250609759, 250609725
		};

		anims[15473] = new Animation(); // beast death
		anims[15473].frameCount = 43;
		anims[15473].animatingPrecedence = 1;
		anims[15473].anInt364 = 10;
		anims[15473].durations = new int[] {3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 3
		};
		anims[15473].primaryFrames = new int[] {250609813, 250609795, 250609699, 250609754, 250609736, 250609732, 250609775, 250609688, 250609664, 250609683, 250609786, 250609707, 250609724,
		 250609768, 250609761, 250609697, 250609782, 250609796, 250609757, 250609805, 250609791, 250609715, 250609735, 250609701, 250609693, 250609817, 250609692, 250609788, 250609783,
		 250609670, 250609751, 250609752, 250609723, 250609695, 250609684, 250609716, 250609673, 250609812, 250609729, 250609772, 250609676, 250609820, 250609773
		};


		copy(13560, 624, 16315); // Mining animation for primal
		copy(13561, 867, 16381);


	}

	public static void copy(int newId, int copyId, int item) {
		Animation c = anims[copyId];
		anims[newId] = new Animation();
		anims[newId].frameCount = c.frameCount;
		anims[newId].animatingPrecedence = c.animatingPrecedence;
		anims[newId].anInt364 = c.anInt364;
		anims[newId].durations = c.durations;
		anims[newId].primaryFrames = c.primaryFrames;
		anims[newId].playerMainhand = item + 512;
	}

	public static Animation getAnim(Renderable entity, int id) {
		if (id >= 20_000) {
			int newId = id - 20_000;
			if (newId >= animsOSRS.length || animsOSRS[newId] == null) {
				return animsOSRS[0];
			}
			return animsOSRS[newId];
		}

		if (entity instanceof Npc) {
			if (((Npc) entity).definition != null && ((Npc) entity).definition.oldschool) {
				if (id >= animsOSRS.length) {
					return animsOSRS[0];
				}
				return animsOSRS[id];
			}
		}

		if (entity instanceof Player) {
			Player player = (Player) entity;
			if (player.npcDefinition != null && player.npcDefinition.oldschool) {
				if (id >= animsOSRS.length)
					return animsOSRS[0];
				return animsOSRS[id];
			}
		}

		if (id >= anims.length || anims[id] == null) {
			System.err.println("Null forcedAnimationId: " + id);
			return anims[0];
		}

		return anims[id];
	}

	public static Animation[] anims() {
		return anims;
	}

	public static Animation[] anims474() {
		return anims498;
	}

	public static Animation[] animsOSRS() {
		return animsOSRS;
	}

	public static void nullLoader() {
		anims = null;
		anims498 = null;
		animsOSRS = null;
	}

	public int getDelay(int i) {
		int j = durations[i];
		if (j == 0) {
			Frame sequenceFrame;
			if (!is474 && !isOSRS) {
				sequenceFrame = Frame.getHeader(primaryFrames[i]);
			} else if (isOSRS) {
				sequenceFrame = Frame.getOSRSHeader(primaryFrames[i]);
			} else {
				sequenceFrame = Frame.get498Header(primaryFrames[i]);
			}
			if (sequenceFrame != null)
				j = durations[i] = sequenceFrame.anInt636;
		}
		if (j == 0)
			j = 1;
		return j;
	}

	private void readValues498(Stream stream) {
		do {
			int opcode = stream.readUnsignedByte();
			if (opcode == 0)
				break;
			if (opcode == 1) {
				frameCount = stream.readUShort();
				primaryFrames = new int[frameCount];
				secondaryFrames = new int[frameCount];
				durations = new int[frameCount];
				for (int i_ = 0; i_ < frameCount; i_++) {
					primaryFrames[i_] = stream.readInt();
					secondaryFrames[i_] = -1;
				}
				for (int i_ = 0; i_ < frameCount; i_++)
					durations[i_] = stream.readUnsignedByte();
			} else if (opcode == 2)
				loopOffset = stream.readUShort();
			else if (opcode == 3) {
				int k = stream.readUnsignedByte();
				interleaveOrder = new int[k + 1];
				for (int l = 0; l < k; l++)
					interleaveOrder[l] = stream.readUnsignedByte();
				interleaveOrder[k] = 0x98967f;
			} else if (opcode == 4)
				stretches = true;
			else if (opcode == 5)
				priority = stream.readUnsignedByte();
			else if (opcode == 6)
				playerOffhand = stream.readUShort();
			else if (opcode == 7)
				playerMainhand = stream.readUShort();
			else if (opcode == 8)
				maximumLoops = stream.readUnsignedByte();
			else if (opcode == 9)
				animatingPrecedence = stream.readUnsignedByte();
			else if (opcode == 10)
				priority = stream.readUnsignedByte();
			else if (opcode == 11)
				replayMode = stream.readUnsignedByte();
			else
				System.out.println("Unrecognized seq.dat config code: " + opcode);
		} while (true);
		if (frameCount == 0) {
			frameCount = 1;
			primaryFrames = new int[1];
			primaryFrames[0] = -1;
			secondaryFrames = new int[1];
			secondaryFrames[0] = -1;
			durations = new int[1];
			durations[0] = -1;
		}
		if (animatingPrecedence == -1)
			if (interleaveOrder != null)
				animatingPrecedence = 2;
			else
				animatingPrecedence = 0;
		if (anInt364 == -1) {
			if (interleaveOrder != null) {
				anInt364 = 2;
				return;
			}
			anInt364 = 0;
		}
	}

	private void readValuesOSRS(Stream stream) {
			int opcode;
			while ((opcode = stream.readUnsignedByte()) != 0) {

				if (opcode == 1) {
					frameCount = stream.readUShort();
					primaryFrames = new int[frameCount];
					secondaryFrames = new int[frameCount];
					durations = new int[frameCount];

					for (int j = 0; j < frameCount; j++)
						durations[j] = stream.readUShort();


					for (int j = 0; j < frameCount; j++) {
						primaryFrames[j] = stream.readUShort();
						secondaryFrames[j] = -1;
					}

					for (int j = 0; j < frameCount; j++) {
						primaryFrames[j] += stream.readUShort() << 16;
					}
				} else if (opcode == 2) {
					loopOffset = stream.readUShort();
				} else if (opcode == 3) {
					int length = stream.readUnsignedByte();
					interleaveOrder = new int[length + 1];
					for (int i = 0; i < length; i++) {
						interleaveOrder[i] = stream.readUnsignedByte();
					}
					interleaveOrder[length] = 9999999;
				} else if (opcode == 4) {
					stretches = true;
				} else if (opcode == 5) {
					priority = stream.readUnsignedByte();
				} else if (opcode == 6) {
					playerOffhand = stream.readUShort();
				} else if (opcode == 7) {
					playerMainhand = stream.readUShort();
				} else if (opcode == 8) {
					maximumLoops = stream.readUnsignedByte();
				} else if (opcode == 9) {
					animatingPrecedence = stream.readUnsignedByte();
				} else if (opcode == 10) {
					priority = stream.readUnsignedByte();
				} else if (opcode == 11) {
					replayMode = stream.readUnsignedByte();
				} else if (opcode == 12) {
					int len = stream.readUnsignedByte();
					stream.skip(4 * len);
				} else if(opcode == 13) {
					int len = stream.readUnsignedByte();
					stream.skip(3 * len);
				} else if (opcode == 127) {

				} else {
					System.out.println("Error unrecognised seq config code: " + opcode);
				}
			}
		}

	private void readValues(Stream stream) {
		do {
			int i = stream.readUnsignedByte();
			if (i == 0)
				break;
			if (i == 1) {
				frameCount = stream.readUShort();
				primaryFrames = new int[frameCount];
				secondaryFrames = new int[frameCount];
				durations = new int[frameCount];
				for (int j = 0; j < frameCount; j++) {
					primaryFrames[j] = stream.readInt();
					secondaryFrames[j] = -1;
				}


				for (int j = 0; j < frameCount; j++)
					durations[j] = stream.readUnsignedByte();

			} else if (i == 2)
				loopOffset = stream.readUShort();
			else if (i == 3) {
				int k = stream.readUnsignedByte();
				interleaveOrder = new int[k + 1];
				for (int l = 0; l < k; l++)
					interleaveOrder[l] = stream.readUnsignedByte();
				interleaveOrder[k] = 0x98967f;
			} else if (i == 4)
				stretches = true;
			else if (i == 5)
				priority = stream.readUnsignedByte();
			else if (i == 6)
				playerOffhand = stream.readUShort();
			else if (i == 7)
				playerMainhand = stream.readUShort();
			else if (i == 8)
				maximumLoops = stream.readUnsignedByte();
			else if (i == 9)
				animatingPrecedence = stream.readUnsignedByte();
			else if (i == 10)
				anInt364 = stream.readUnsignedByte();
			else if (i == 11)
				replayMode = stream.readUnsignedByte();
			else if (i == 12)
				stream.readInt();
			else
				System.out.println("Error unrecognised seq config code: " + i);
		} while (true);
		if (frameCount == 0) {
			frameCount = 1;
			primaryFrames = new int[1];
			primaryFrames[0] = -1;
			secondaryFrames = new int[1];
			secondaryFrames[0] = -1;
			durations = new int[1];
			durations[0] = -1;
		}
		if (animatingPrecedence == -1)
			if (interleaveOrder != null)
				animatingPrecedence = 2;
			else
				animatingPrecedence = 0;
		if (anInt364 == -1) {
			if (interleaveOrder != null) {
				anInt364 = 2;
				return;
			}
			anInt364 = 0;
		}
		if (playerOffhand == 65535)
			playerOffhand = 0;
		if (playerMainhand == 65535)
			playerMainhand = 0;
	}
}
