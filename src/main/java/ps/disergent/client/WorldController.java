package ps.disergent.client;


// Decompiled by Jad v1.5.8f. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 


final class WorldController {

	public static int fov = 512;

	private static int extendedRenderDistance = 25;

	private static final int[] anIntArray463 = {53, -53, -53, 53};

	private static final int[] anIntArray464 = {-53, -53, 53, 53};

	private static final int[] anIntArray465 = {-45, 45, 45, -45};

	private static final int[] anIntArray466 = {45, 45, -45, -45};

	private static final int anInt472;

	private static final CullingCluster[] A_CULLING_CLUSTER_ARRAY_476 = new CullingCluster[500];

	private static final int[] anIntArray478 = {19, 55, 38, 155, 255, 110, 137, 205, 76};

	private static final int[] anIntArray479 = {160, 192, 80, 96, 0, 144, 80, 48, 160};

	private static final int[] anIntArray480 = {76, 8, 137, 4, 0, 1, 38, 2, 19};

	private static final int[] anIntArray481 = {0, 0, 2, 0, 0, 2, 1, 1, 0};

	private static final int[] anIntArray482 = {2, 0, 0, 2, 0, 0, 0, 4, 4};

	private static final int[] anIntArray483 = {0, 4, 4, 8, 0, 0, 8, 0, 0};

	private static final int[] anIntArray484 = {1, 1, 0, 0, 0, 8, 0, 0, 8};

	private static final int[] anIntArray485 = {41, 39248, 41, 4643, 41, 41, 41, 41, 41, 41, 41, 41, 41, 41, 41, 43086, 41, 41, 41, 41, 41, 41, 41, 8602, 41, 28992, 41, 41, 41, 41,
	 41, 5056, 41, 41, 41, 7079, 41, 41, 41, 41, 41, 41, 41, 41, 41, 41, 3131, 41, 41, 41
	};

	public static boolean lowMem = true;

	public static int anInt470 = -1;

	public static int anInt471 = -1;

	private static int anInt446;

	private static int anInt447;

	private static int anInt448;

	private static int anInt449;

	private static int anInt450;

	private static int anInt451;

	private static int anInt452;

	private static int anInt453;

	private static int anInt454;

	private static int anInt455;

	private static int anInt456;

	private static int anInt457;

	private static int anInt458;

	private static int anInt459;

	private static int anInt460;

	private static int anInt461;

	private static GameObject[] aClass28Array462 = new GameObject[100];

	private static boolean aBoolean467;

	private static int anInt468;

	private static int anInt469;

	private static int[] anIntArray473;

	private static CullingCluster[][] aCullingClusterArrayArray474;

	private static int anInt475;

	private static NodeList aClass19_477 = new NodeList();

	private static boolean[][][][] aBooleanArrayArrayArrayArray491 = new boolean[8][32][(extendedRenderDistance * 2) + 1][(extendedRenderDistance * 2) + 1];

	private static boolean[][] aBooleanArrayArray492;

	private static int anInt493;

	private static int anInt494;

	private static int anInt495;

	private static int anInt496;

	private static int anInt497;

	private static int anInt498;

	static {
		anInt472 = 4;
		anIntArray473 = new int[anInt472];
		aCullingClusterArrayArray474 = new CullingCluster[anInt472][500];
	}

	private final int anInt437;

	private final int anInt438;

	private final int anInt439;

	private final int[][][] anIntArrayArrayArray440;

	private final SceneTile[][][] sceneTileArray;

	private final GameObject[] obj5Cache;

	private final int[][][] anIntArrayArrayArray445;

	private final int[] anIntArray486;

	private final int[] anIntArray487;

	private final int[][] anIntArrayArray489 = {new int[16], {1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1}, {1, 0, 0, 0, 1, 1, 0, 0, 1, 1, 1, 0, 1, 1, 1, 1},
	 {1, 1, 0, 0, 1, 1, 0, 0, 1, 0, 0, 0, 1, 0, 0, 0}, {0, 0, 1, 1, 0, 0, 1, 1, 0, 0, 0, 1, 0, 0, 0, 1}, {0, 1, 1, 1, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1},
	 {1, 1, 1, 0, 1, 1, 1, 0, 1, 1, 1, 1, 1, 1, 1, 1}, {1, 1, 0, 0, 1, 1, 0, 0, 1, 1, 0, 0, 1, 1, 0, 0}, {0, 0, 0, 0, 0, 0, 0, 0, 1, 0, 0, 0, 1, 1, 0, 0},
	 {1, 1, 1, 1, 1, 1, 1, 1, 0, 1, 1, 1, 0, 0, 1, 1}, {1, 1, 1, 1, 1, 1, 0, 0, 1, 0, 0, 0, 1, 0, 0, 0}, {0, 0, 0, 0, 0, 0, 1, 1, 0, 1, 1, 1, 0, 1, 1, 1},
	 {0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 0, 1, 1, 1, 1}
	};

	private final int[][] anIntArrayArray490 = {{0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15}, {12, 8, 4, 0, 13, 9, 5, 1, 14, 10, 6, 2, 15, 11, 7, 3},
	 {15, 14, 13, 12, 11, 10, 9, 8, 7, 6, 5, 4, 3, 2, 1, 0}, {3, 7, 11, 15, 2, 6, 10, 14, 1, 5, 9, 13, 0, 4, 8, 12}
	};

	private boolean aBoolean434;

	private int anInt442;

	private int obj5CacheCurrPos;

	private int anInt488;

	public WorldController(int ai[][][]) {
		int i = 104;// was parameter
		int j = 104;// was parameter
		int k = 4;// was parameter
		aBoolean434 = true;
		obj5Cache = new GameObject[5000];
		anIntArray486 = new int[10000];
		anIntArray487 = new int[10000];
		anInt437 = k;
		anInt438 = j;
		anInt439 = i;
		sceneTileArray = new SceneTile[k][j][i];
		anIntArrayArrayArray445 = new int[k][j + 1][i + 1];
		anIntArrayArrayArray440 = ai;
		initToNull();
	}

	public static void nullLoader() {
		aClass28Array462 = null;
		anIntArray473 = null;
		aCullingClusterArrayArray474 = null;
		aClass19_477 = null;
		aBooleanArrayArrayArrayArray491 = null;
		aBooleanArrayArray492 = null;
	}

	public static void method277(int i, int j, int k, int l, int i1, int j1, int l1, int i2) {
		CullingCluster cullingCluster = new CullingCluster();
		cullingCluster.anInt787 = j / 128;
		cullingCluster.anInt788 = l / 128;
		cullingCluster.anInt789 = l1 / 128;
		cullingCluster.anInt790 = i1 / 128;
		cullingCluster.anInt791 = i2;
		cullingCluster.anInt792 = j;
		cullingCluster.anInt793 = l;
		cullingCluster.anInt794 = l1;
		cullingCluster.anInt795 = i1;
		cullingCluster.anInt796 = j1;
		cullingCluster.anInt797 = k;
		aCullingClusterArrayArray474[i][anIntArray473[i]++] = cullingCluster;
	}

	public static void setupViewport(int i, int j, int k, int l, int ai[]) {
		anInt495 = 0;
		anInt496 = 0;
		anInt497 = k;
		anInt498 = l;
		anInt493 = k / 2;
		anInt494 = l / 2;
		boolean aflag[][][][] = new boolean[9][32][((extendedRenderDistance + 2) * 2) - 1][((extendedRenderDistance + 2) * 2) - 1];
		for (int i1 = 128; i1 <= 384; i1 += 32) {
			for (int j1 = 0; j1 < 2048; j1 += 64) {
				anInt458 = Model.modelIntArray1[i1];
				anInt459 = Model.modelIntArray2[i1];
				anInt460 = Model.modelIntArray1[j1];
				anInt461 = Model.modelIntArray2[j1];
				int l1 = (i1 - 128) / 32;
				int j2 = j1 / 64;
				for (int l2 = -26; l2 <= 26; l2++) {
					for (int j3 = -26; j3 <= 26; j3++) {
						int k3 = l2 * 128;
						int i4 = j3 * 128;
						boolean flag2 = false;
						for (int k4 = -i; k4 <= j; k4 += 128) {
							if (!method311(ai[l1] + k4, i4, k3))
								continue;
							flag2 = true;
							break;
						}

						aflag[l1][j2][l2 + extendedRenderDistance + 1][j3 + extendedRenderDistance + 1] = flag2;
					}

				}

			}

		}

		for (int k1 = 0; k1 < 8; k1++) {
			for (int i2 = 0; i2 < 32; i2++) {
				for (int k2 = -extendedRenderDistance; k2 < extendedRenderDistance; k2++) {
					for (int i3 = -extendedRenderDistance; i3 < extendedRenderDistance; i3++) {
						boolean flag1 = false;
						label0:
						for (int l3 = -1; l3 <= 1; l3++) {
							for (int j4 = -1; j4 <= 1; j4++) {
								if (aflag[k1][i2][k2 + l3 + extendedRenderDistance + 1][i3 + j4 + extendedRenderDistance + 1])
									flag1 = true;
								else if (aflag[k1][(i2 + 1) % 31][k2 + l3 + extendedRenderDistance + 1][i3 + j4 + extendedRenderDistance + 1])
									flag1 = true;
								else if (aflag[k1 + 1][i2][k2 + l3 + extendedRenderDistance + 1][i3 + j4 + extendedRenderDistance + 1]) {
									flag1 = true;
								} else {
									if (!aflag[k1 + 1][(i2 + 1) % 31][k2 + l3 + extendedRenderDistance + 1][i3 + j4 + extendedRenderDistance + 1])
										continue;
									flag1 = true;
								}
								break label0;
							}

						}
						aBooleanArrayArrayArrayArray491[k1][i2][k2 + extendedRenderDistance][i3 + extendedRenderDistance] = flag1;
					}
				}
			}
		}
	}

	private static boolean method311(int i, int j, int k) {
		int l = j * anInt460 + k * anInt461 >> 16;
		int i1 = j * anInt461 - k * anInt460 >> 16;
		int j1 = i * anInt458 + i1 * anInt459 >> 16;
		int k1 = i * anInt459 - i1 * anInt458 >> 16;
		if (j1 < 50 || (j1 > 3500))
			return false;
		int l1 = anInt493 + l * fov / j1;
		int i2 = anInt494 + k1 * fov / j1;
		return l1 >= anInt495 && l1 <= anInt497 && i2 >= anInt496 && i2 <= anInt498;
	}

	public void initToNull() {
		for (int j = 0; j < anInt437; j++) {
			for (int k = 0; k < anInt438; k++) {
				for (int i1 = 0; i1 < anInt439; i1++)
					sceneTileArray[j][k][i1] = null;
			}
		}
		for (int l = 0; l < anInt472; l++) {
			for (int j1 = 0; j1 < anIntArray473[l]; j1++)
				aCullingClusterArrayArray474[l][j1] = null;
			anIntArray473[l] = 0;
		}

		for (int k1 = 0; k1 < obj5CacheCurrPos; k1++)
			obj5Cache[k1] = null;

		obj5CacheCurrPos = 0;
		for (int l1 = 0; l1 < aClass28Array462.length; l1++)
			aClass28Array462[l1] = null;

	}

	public void method275(int i) {
		anInt442 = i;
		for (int k = 0; k < anInt438; k++) {
			for (int l = 0; l < anInt439; l++)
				if (sceneTileArray[i][k][l] == null)
					sceneTileArray[i][k][l] = new SceneTile(i, k, l);

		}

	}

	public void method276(int i, int j) {
		SceneTile class30_sub3 = sceneTileArray[0][j][i];
		for (int l = 0; l < 3; l++) {
			SceneTile class30_sub3_1 = sceneTileArray[l][j][i] = sceneTileArray[l + 1][j][i];
			if (class30_sub3_1 != null) {
				class30_sub3_1.anInt1307--;
				for (int j1 = 0; j1 < class30_sub3_1.anInt1317; j1++) {
					GameObject class28 = class30_sub3_1.obj5Array[j1];
					if ((class28.uid >> 29 & 3) == 2 && class28.anInt523 == j && class28.anInt525 == i)
						class28.anInt517--;
				}

			}
		}
		if (sceneTileArray[0][j][i] == null)
			sceneTileArray[0][j][i] = new SceneTile(0, j, i);
		sceneTileArray[0][j][i].aClass30_Sub3_1329 = class30_sub3;
		sceneTileArray[3][j][i] = null;
	}

	public void method278(int i, int j, int k, int l) {
		SceneTile class30_sub3 = sceneTileArray[i][j][k];
		if (class30_sub3 != null) {
			sceneTileArray[i][j][k].anInt1321 = l;
		}
	}

	public void method279(int i, int j, int k, int l, int i1, int j1, int k1, int l1, int i2, int j2, int k2, int l2, int i3, int j3, int k3, int l3, int i4, int j4, int k4,
												int l4) {
		if (l == 0) {
			SimpleTile simpleTile = new SimpleTile(k2, l2, i3, j3, -1, k4, false);
			for (int i5 = i; i5 >= 0; i5--)
				if (sceneTileArray[i5][j][k] == null)
					sceneTileArray[i5][j][k] = new SceneTile(i5, j, k);

			sceneTileArray[i][j][k].aSimpleTile_1311 = simpleTile;
			return;
		}
		if (l == 1) {
			SimpleTile simpleTile_1 = new SimpleTile(k3, l3, i4, j4, j1, l4, k1 == l1 && k1 == i2 && k1 == j2);
			for (int j5 = i; j5 >= 0; j5--)
				if (sceneTileArray[j5][j][k] == null)
					sceneTileArray[j5][j][k] = new SceneTile(j5, j, k);

			sceneTileArray[i][j][k].aSimpleTile_1311 = simpleTile_1;
			return;
		}
		ShapedTile shapedTile = new ShapedTile(k, k3, j3, i2, j1, i4, i1, k2, k4, i3, j2, l1, k1, l, j4, l3, l2, j, l4);
		for (int k5 = i; k5 >= 0; k5--)
			if (sceneTileArray[k5][j][k] == null)
				sceneTileArray[k5][j][k] = new SceneTile(k5, j, k);

		sceneTileArray[i][j][k].aShapedTile_1312 = shapedTile;
	}

	public void method280(int i, int j, int k, Renderable class30_sub2_sub4, byte byte0, int i1, int j1, int var) {
		if (class30_sub2_sub4 == null)
			return;
		GroundDecoration groundDecoration = new GroundDecoration();//GroundDecoration
		groundDecoration.aClass30_Sub2_Sub4_814 = class30_sub2_sub4;
		groundDecoration.anInt812 = j1 * 128 + 64;//x
		groundDecoration.anInt813 = k * 128 + 64;//y
		groundDecoration.anInt811 = j;//z
		groundDecoration.uid = i1;
		groundDecoration.aByte816 = byte0;//objConfig
		groundDecoration.setNewUID(var);
		if (sceneTileArray[i][j1][k] == null)
			sceneTileArray[i][j1][k] = new SceneTile(i, j1, k);
		sceneTileArray[i][j1][k].groundDecoration = groundDecoration;
	}

	public void method281(int i, int j, Renderable class30_sub2_sub4, int k, Renderable class30_sub2_sub4_1, Renderable class30_sub2_sub4_2, int l, int i1) {
		GroundItem object4 = new GroundItem();
		object4.aClass30_Sub2_Sub4_48 = class30_sub2_sub4_2;
		object4.anInt46 = i * 128 + 64;
		object4.anInt47 = i1 * 128 + 64;
		object4.anInt45 = k;
		object4.uid = j;
		object4.aClass30_Sub2_Sub4_49 = class30_sub2_sub4;
		object4.aClass30_Sub2_Sub4_50 = class30_sub2_sub4_1;
		int j1 = 0;
		SceneTile class30_sub3 = sceneTileArray[l][i][i1];
		if (class30_sub3 != null) {
			for (int k1 = 0; k1 < class30_sub3.anInt1317; k1++)
				if (class30_sub3.obj5Array[k1].aClass30_Sub2_Sub4_521 instanceof Model) {
					int l1 = ((Model) class30_sub3.obj5Array[k1].aClass30_Sub2_Sub4_521).anInt1654;
					if (l1 > j1)
						j1 = l1;
				}

		}
		object4.itemHeight = j1;
		if (sceneTileArray[l][i][i1] == null)
			sceneTileArray[l][i][i1] = new SceneTile(l, i, i1);
		sceneTileArray[l][i][i1].groundItem = object4;
	}

	public void method282(int i, Renderable class30_sub2_sub4, int j, int k, byte byte0, int l, Renderable class30_sub2_sub4_1, int i1, int j1, int k1, int var) {
		if (class30_sub2_sub4 == null && class30_sub2_sub4_1 == null)
			return;
		Wall wallObj = new Wall();//WallObject
		wallObj.uid = j;
		wallObj.aByte281 = byte0;//objConfig
		wallObj.anInt274 = l * 128 + 64;//x
		wallObj.anInt275 = k * 128 + 64;//y
		wallObj.anInt273 = i1;//z
		wallObj.aClass30_Sub2_Sub4_278 = class30_sub2_sub4;
		wallObj.aClass30_Sub2_Sub4_279 = class30_sub2_sub4_1;
		wallObj.orientation = i;
		wallObj.orientation1 = j1;
		wallObj.setNewUID(var);
		for (int l1 = k1; l1 >= 0; l1--)
			if (sceneTileArray[l1][l][k] == null)
				sceneTileArray[l1][l][k] = new SceneTile(l1, l, k);
		sceneTileArray[k1][l][k].obj1 = wallObj;
	}

	public void method283(int i, int j, int k, int i1, int j1, int k1, Renderable class30_sub2_sub4, int l1, byte byte0, int i2, int j2, int var) {
		if (class30_sub2_sub4 == null)
			return;
		WallDecoration wallDecoration = new WallDecoration();//WallDecoration
		wallDecoration.uid = i;
		wallDecoration.aByte506 = byte0;//objConfig
		wallDecoration.anInt500 = l1 * 128 + 64 + j1;//x
		wallDecoration.anInt501 = j * 128 + 64 + i2;//y
		wallDecoration.anInt499 = k1;//z
		wallDecoration.aClass30_Sub2_Sub4_504 = class30_sub2_sub4;
		wallDecoration.anInt502 = j2;//facebits
		wallDecoration.anInt503 = k;//face
		wallDecoration.setNewUID(var);
		for (int k2 = i1; k2 >= 0; k2--)
			if (sceneTileArray[k2][l1][j] == null)
				sceneTileArray[k2][l1][j] = new SceneTile(k2, l1, j);

		sceneTileArray[i1][l1][j].obj2 = wallDecoration;
	}

	public boolean method284(int i, byte byte0, int j, int k, Renderable class30_sub2_sub4, int l, int i1, int j1, int k1, int l1, int var11) {
		if (class30_sub2_sub4 == null) {
			return true;
		} else {
			int i2 = l1 * 128 + 64 * l;
			int j2 = k1 * 128 + 64 * k;
			return method287(i1, l1, k1, l, k, i2, j2, j, class30_sub2_sub4, j1, false, i, byte0, var11);
		}
	}

	public boolean method285(int i, int j, int k, int l, int i1, int j1, int k1, Renderable class30_sub2_sub4, boolean flag) {
		if (class30_sub2_sub4 == null)
			return true;
		int l1 = k1 - j1;
		int i2 = i1 - j1;
		int j2 = k1 + j1;
		int k2 = i1 + j1;
		if (flag) {
			if (j > 640 && j < 1408)
				k2 += 128;
			if (j > 1152 && j < 1920)
				j2 += 128;
			if (j > 1664 || j < 384)
				i2 -= 128;
			if (j > 128 && j < 896)
				l1 -= 128;
		}
		l1 /= 128;
		i2 /= 128;
		j2 /= 128;
		k2 /= 128;
		return method287(i, l1, i2, (j2 - l1) + 1, (k2 - i2) + 1, k1, i1, k, class30_sub2_sub4, j, true, l, (byte) 0, 0);
	}

	public boolean method286(int j, int k, Renderable class30_sub2_sub4, int l, int i1, int j1, int k1, int l1, int i2, int j2, int k2) {
		return class30_sub2_sub4 == null || method287(j, l1, k2, (i2 - l1) + 1, (i1 - k2) + 1, j1, k, k1, class30_sub2_sub4, l, true, j2, (byte) 0, 0);
	}

	private boolean method287(int i, int j, int k, int l, int i1, int j1, int k1, int l1, Renderable class30_sub2_sub4, int i2, boolean flag, int j2, byte byte0, int var) {
		for (int k2 = j; k2 < j + l; k2++) {
			for (int l2 = k; l2 < k + i1; l2++) {
				if (k2 < 0 || l2 < 0 || k2 >= anInt438 || l2 >= anInt439)
					return false;
				SceneTile tile = sceneTileArray[i][k2][l2];
				if (tile != null && tile.anInt1317 >= 5)
					return false;
			}
		}
		GameObject interactableObj = new GameObject();//InteractableObject
		interactableObj.uid = j2;
		interactableObj.aByte530 = byte0;//objConfig
		interactableObj.anInt517 = i;//z
		interactableObj.anInt519 = j1;//worldX
		interactableObj.anInt520 = k1;//worldY
		interactableObj.anInt518 = l1;//worldZ
		interactableObj.aClass30_Sub2_Sub4_521 = class30_sub2_sub4;
		interactableObj.anInt522 = i2;//rotation
		interactableObj.anInt523 = j;//tileLeft
		interactableObj.anInt525 = k;//tileTop
		interactableObj.anInt524 = (j + l) - 1;//tileRight
		interactableObj.anInt526 = (k + i1) - 1;//tileBottom
		interactableObj.setNewUID(var);
		for (int i3 = j; i3 < j + l; i3++) {
			for (int j3 = k; j3 < k + i1; j3++) {
				int k3 = 0;
				if (i3 > j)
					k3++;
				if (i3 < (j + l) - 1)
					k3 += 4;
				if (j3 > k)
					k3 += 8;
				if (j3 < (k + i1) - 1)
					k3 += 2;
				for (int l3 = i; l3 >= 0; l3--)
					if (sceneTileArray[l3][i3][j3] == null)
						sceneTileArray[l3][i3][j3] = new SceneTile(l3, i3, j3);
				SceneTile tile = sceneTileArray[i][i3][j3];
				tile.obj5Array[tile.anInt1317] = interactableObj;
				tile.anIntArray1319[tile.anInt1317] = k3;
				tile.attributes |= k3;
				tile.anInt1317++;
			}
		}
		if (flag)
			obj5Cache[obj5CacheCurrPos++] = interactableObj;
		return true;
	}

	public void clearObj5Cache() {
		for (int i = 0; i < obj5CacheCurrPos; i++) {
			GameObject gameObject = obj5Cache[i];
			method289(gameObject);
			obj5Cache[i] = null;
		}

		obj5CacheCurrPos = 0;
	}

	private void method289(GameObject class28) {
		for (int j = class28.anInt523; j <= class28.anInt524; j++) {
			for (int k = class28.anInt525; k <= class28.anInt526; k++) {
				SceneTile class30_sub3 = sceneTileArray[class28.anInt517][j][k];
				if (class30_sub3 != null) {
					for (int l = 0; l < class30_sub3.anInt1317; l++) {
						if (class30_sub3.obj5Array[l] != class28)
							continue;
						class30_sub3.anInt1317--;
						for (int i1 = l; i1 < class30_sub3.anInt1317; i1++) {
							class30_sub3.obj5Array[i1] = class30_sub3.obj5Array[i1 + 1];
							class30_sub3.anIntArray1319[i1] = class30_sub3.anIntArray1319[i1 + 1];
						}

						class30_sub3.obj5Array[class30_sub3.anInt1317] = null;
						break;
					}

					class30_sub3.attributes = 0;
					for (int j1 = 0; j1 < class30_sub3.anInt1317; j1++)
						class30_sub3.attributes |= class30_sub3.anIntArray1319[j1];

				}
			}

		}

	}

	public void method290(int i, int k, int l, int i1) {
		SceneTile class30_sub3 = sceneTileArray[i1][l][i];
		if (class30_sub3 == null)
			return;
		WallDecoration class26 = class30_sub3.obj2;
		if (class26 != null) {
			int j1 = l * 128 + 64;
			int k1 = i * 128 + 64;
			class26.anInt500 = j1 + ((class26.anInt500 - j1) * k) / 16;
			class26.anInt501 = k1 + ((class26.anInt501 - k1) * k) / 16;
		}
	}

	public void method291(int i, int j, int k, byte byte0) {
		SceneTile class30_sub3 = sceneTileArray[j][i][k];
		if (byte0 != -119)
			aBoolean434 = !aBoolean434;
		if (class30_sub3 != null) {
			class30_sub3.obj1 = null;
		}
	}

	public void method292(int j, int k, int l) {
		SceneTile class30_sub3 = sceneTileArray[k][l][j];
		if (class30_sub3 != null) {
			class30_sub3.obj2 = null;
		}
	}

	public void method293(int i, int k, int l) {
		SceneTile class30_sub3 = sceneTileArray[i][k][l];
		if (class30_sub3 == null)
			return;
		for (int j1 = 0; j1 < class30_sub3.anInt1317; j1++) {
			GameObject class28 = class30_sub3.obj5Array[j1];
			if ((class28.uid >> 29 & 3) == 2 && class28.anInt523 == k && class28.anInt525 == l) {
				method289(class28);
				return;
			}
		}

	}

	public void method294(int i, int j, int k) {
		SceneTile class30_sub3 = sceneTileArray[i][k][j];
		if (class30_sub3 == null)
			return;
		class30_sub3.groundDecoration = null;
	}

	public void method295(int i, int j, int k) {
		SceneTile class30_sub3 = sceneTileArray[i][j][k];
		if (class30_sub3 != null) {
			class30_sub3.groundItem = null;
		}
	}

	public Wall method296(int i, int j, int k) {
		SceneTile class30_sub3 = sceneTileArray[i][j][k];
		if (class30_sub3 == null)
			return null;
		else
			return class30_sub3.obj1;
	}

	public WallDecoration method297(int i, int k, int l) {
		SceneTile class30_sub3 = sceneTileArray[l][i][k];
		if (class30_sub3 == null)
			return null;
		else
			return class30_sub3.obj2;
	}

	public GameObject method298(int i, int j, int k) {
		SceneTile class30_sub3 = sceneTileArray[k][i][j];
		if (class30_sub3 == null)
			return null;
		for (int l = 0; l < class30_sub3.anInt1317; l++) {
			GameObject class28 = class30_sub3.obj5Array[l];
			if ((class28.uid >> 29 & 3) == 2 && class28.anInt523 == i && class28.anInt525 == j)
				return class28;
		}
		return null;
	}

	public GroundDecoration method299(int i, int j, int k) {
		SceneTile class30_sub3 = sceneTileArray[k][j][i];
		if (class30_sub3 == null || class30_sub3.groundDecoration == null)
			return null;
		else
			return class30_sub3.groundDecoration;
	}

	//fetchWallObjectUID
	public int method300(int i, int j, int k) {
		SceneTile tile = sceneTileArray[i][j][k];
		if (tile == null || tile.obj1 == null)
			return 0;
		else
			return tile.obj1.uid;
	}

	//fetchWallObjectNewUID
	public int fetchWallObjectNewUID(int i, int j, int k) {
		SceneTile tile = sceneTileArray[i][j][k];
		if (tile == null || tile.obj1 == null)
			return 0;
		else
			return tile.obj1.getNewUID();
	}

	//fetchWallDecorationUID
	public int method301(int i, int j, int l) {
		SceneTile tile = sceneTileArray[i][j][l];
		if (tile == null || tile.obj2 == null)
			return 0;
		else
			return tile.obj2.uid;
	}

	//fetchWallDecorationNewUID
	public int fetchWallDecorationNewUID(int i, int j, int l) {
		SceneTile tile = sceneTileArray[i][j][l];
		if (tile == null || tile.obj2 == null)
			return 0;
		else
			return tile.obj2.getNewUID();
	}

	//fetchObjectMeshUID
	public int method302(int z, int x, int y) {
		SceneTile tile = sceneTileArray[z][x][y];
		if (tile == null)
			return 0;
		for (int l = 0; l < tile.anInt1317; l++) {
			GameObject interactableObject = tile.obj5Array[l];
			if ((interactableObject.uid >> 29 & 3) == 2 && interactableObject.anInt523 == x && interactableObject.anInt525 == y) {
				return interactableObject.uid;
			}
		}
		return 0;
	}

	//fetchObjectMeshNewUID
	public int fetchObjectMeshNewUID(int z, int x, int y) {
		SceneTile tile = sceneTileArray[z][x][y];
		if (tile == null)
			return 0;
		for (int l = 0; l < tile.anInt1317; l++) {
			GameObject interactableObject = tile.obj5Array[l];
			if ((interactableObject.uid >> 29 & 3) == 2 && interactableObject.anInt523 == x && interactableObject.anInt525 == y) {
				return interactableObject.getNewUID();
			}
		}
		return 0;
	}

	//fetchGroundDecorationUID
	public int method303(int i, int j, int k) {
		SceneTile tile = sceneTileArray[i][j][k];
		if (tile == null || tile.groundDecoration == null)
			return 0;
		else
			return tile.groundDecoration.uid;
	}

	//fetchGroundDecorationNewUID
	public int fetchGroundDecorationNewUID(int i, int j, int k) {
		SceneTile tile = sceneTileArray[i][j][k];
		if (tile == null || tile.groundDecoration == null)
			return 0;
		else
			return tile.groundDecoration.getNewUID();
	}

	//fetchObjectIDTAGForXYZ
	public int method304(int z, int x, int y, int objectMesh) {//fecthObjectIDXYZ
		SceneTile tile = sceneTileArray[z][x][y];
		if (tile == null)
			return -1;
		if (tile.obj1 != null && tile.obj1.uid == objectMesh)//obj1 = wall
			return tile.obj1.aByte281 & 255;
		if (tile.obj2 != null && tile.obj2.uid == objectMesh)//obj2 = wallDec
			return tile.obj2.aByte506 & 255;
		if (tile.groundDecoration != null && tile.groundDecoration.uid == objectMesh)//groundDecoration = groundDec
			return tile.groundDecoration.aByte816 & 255;
		for (int i1 = 0; i1 < tile.anInt1317; i1++)//anInt1317 = count?
			if (tile.obj5Array[i1].uid == objectMesh)
				return tile.obj5Array[i1].aByte530 & 255;

		return -1;
	}

	public void method305(int i, int k, int i1) {
		int j = 64;// was parameter
		int l = 768;// was parameter
		int j1 = (int) Math.sqrt(k * k + i * i + i1 * i1);
		int k1 = l * j1 >> 8;
		for (int l1 = 0; l1 < anInt437; l1++) {
			for (int i2 = 0; i2 < anInt438; i2++) {
				for (int j2 = 0; j2 < anInt439; j2++) {
					SceneTile class30_sub3 = sceneTileArray[l1][i2][j2];
					if (class30_sub3 != null) {
						Wall class10 = class30_sub3.obj1;
						if (class10 != null && class10.aClass30_Sub2_Sub4_278 != null && class10.aClass30_Sub2_Sub4_278.vertices != null) {
							method307(l1, 1, 1, i2, j2, (Model) class10.aClass30_Sub2_Sub4_278);
							if (class10.aClass30_Sub2_Sub4_279 != null && class10.aClass30_Sub2_Sub4_279.vertices != null) {
								method307(l1, 1, 1, i2, j2, (Model) class10.aClass30_Sub2_Sub4_279);
								method308((Model) class10.aClass30_Sub2_Sub4_278, (Model) class10.aClass30_Sub2_Sub4_279, 0, 0, 0, false);
								((Model) class10.aClass30_Sub2_Sub4_279).method480(j, k1, k, i, i1);
							}
							((Model) class10.aClass30_Sub2_Sub4_278).method480(j, k1, k, i, i1);
						}
						for (int k2 = 0; k2 < class30_sub3.anInt1317; k2++) {
							GameObject class28 = class30_sub3.obj5Array[k2];
							if (class28 != null && class28.aClass30_Sub2_Sub4_521 != null && class28.aClass30_Sub2_Sub4_521.vertices != null) {
								method307(l1, (class28.anInt524 - class28.anInt523) + 1, (class28.anInt526 - class28.anInt525) + 1, i2, j2, (Model) class28.aClass30_Sub2_Sub4_521);
								((Model) class28.aClass30_Sub2_Sub4_521).method480(j, k1, k, i, i1);
							}
						}

						GroundDecoration class49 = class30_sub3.groundDecoration;
						if (class49 != null && class49.aClass30_Sub2_Sub4_814.vertices != null) {
							method306(i2, l1, (Model) class49.aClass30_Sub2_Sub4_814, j2);
							((Model) class49.aClass30_Sub2_Sub4_814).method480(j, k1, k, i, i1);
						}
					}
				}

			}

		}

	}

	private void method306(int i, int j, Model model, int k) {
		if (i < anInt438) {
			SceneTile class30_sub3 = sceneTileArray[j][i + 1][k];
			if (class30_sub3 != null && class30_sub3.groundDecoration != null && class30_sub3.groundDecoration.aClass30_Sub2_Sub4_814.vertices != null)
				method308(model, (Model) class30_sub3.groundDecoration.aClass30_Sub2_Sub4_814, 128, 0, 0, true);
		}
		if (k < anInt438) {
			SceneTile class30_sub3_1 = sceneTileArray[j][i][k + 1];
			if (class30_sub3_1 != null && class30_sub3_1.groundDecoration != null && class30_sub3_1.groundDecoration.aClass30_Sub2_Sub4_814.vertices != null)
				method308(model, (Model) class30_sub3_1.groundDecoration.aClass30_Sub2_Sub4_814, 0, 0, 128, true);
		}
		if (i < anInt438 && k < anInt439) {
			SceneTile class30_sub3_2 = sceneTileArray[j][i + 1][k + 1];
			if (class30_sub3_2 != null && class30_sub3_2.groundDecoration != null && class30_sub3_2.groundDecoration.aClass30_Sub2_Sub4_814.vertices != null)
				method308(model, (Model) class30_sub3_2.groundDecoration.aClass30_Sub2_Sub4_814, 128, 0, 128, true);
		}
		if (i < anInt438 && k > 0) {
			SceneTile class30_sub3_3 = sceneTileArray[j][i + 1][k - 1];
			if (class30_sub3_3 != null && class30_sub3_3.groundDecoration != null && class30_sub3_3.groundDecoration.aClass30_Sub2_Sub4_814.vertices != null)
				method308(model, (Model) class30_sub3_3.groundDecoration.aClass30_Sub2_Sub4_814, 128, 0, -128, true);
		}
	}

	private void method307(int i, int j, int k, int l, int i1, Model model) {
		boolean flag = true;
		int j1 = l;
		int k1 = l + j;
		int l1 = i1 - 1;
		int i2 = i1 + k;
		for (int j2 = i; j2 <= i + 1; j2++)
			if (j2 != anInt437) {
				for (int k2 = j1; k2 <= k1; k2++)
					if (k2 >= 0 && k2 < anInt438) {
						for (int l2 = l1; l2 <= i2; l2++)
							if (l2 >= 0 && l2 < anInt439 && (!flag || k2 >= k1 || l2 >= i2 || l2 < i1 && k2 != l)) {
								SceneTile class30_sub3 = sceneTileArray[j2][k2][l2];
								if (class30_sub3 != null) {
									int i3 =
									 (anIntArrayArrayArray440[j2][k2][l2] + anIntArrayArrayArray440[j2][k2 + 1][l2] + anIntArrayArrayArray440[j2][k2][l2 + 1] + anIntArrayArrayArray440[j2][k2 + 1][l2
																																																																																									 + 1])
										/ 4 -
										(anIntArrayArrayArray440[i][l][i1] + anIntArrayArrayArray440[i][l + 1][i1] + anIntArrayArrayArray440[i][l][i1 + 1] + anIntArrayArrayArray440[i][l + 1][i1 + 1])
										 / 4;
									Wall class10 = class30_sub3.obj1;
									if (class10 != null && class10.aClass30_Sub2_Sub4_278 != null && class10.aClass30_Sub2_Sub4_278.vertices != null)
										method308(model, (Model) class10.aClass30_Sub2_Sub4_278, (k2 - l) * 128 + (1 - j) * 64, i3, (l2 - i1) * 128 + (1 - k) * 64, flag);
									if (class10 != null && class10.aClass30_Sub2_Sub4_279 != null && class10.aClass30_Sub2_Sub4_279.vertices != null)
										method308(model, (Model) class10.aClass30_Sub2_Sub4_279, (k2 - l) * 128 + (1 - j) * 64, i3, (l2 - i1) * 128 + (1 - k) * 64, flag);
									for (int j3 = 0; j3 < class30_sub3.anInt1317; j3++) {
										GameObject class28 = class30_sub3.obj5Array[j3];
										if (class28 != null && class28.aClass30_Sub2_Sub4_521 != null && class28.aClass30_Sub2_Sub4_521.vertices != null) {
											int k3 = (class28.anInt524 - class28.anInt523) + 1;
											int l3 = (class28.anInt526 - class28.anInt525) + 1;
											method308(model, (Model) class28.aClass30_Sub2_Sub4_521, (class28.anInt523 - l) * 128 + (k3 - j) * 64, i3, (class28.anInt525 - i1) * 128 + (l3 - k) * 64,
											 flag);
										}
									}

								}
							}

					}

				j1--;
				flag = false;
			}

	}

	private void method308(Model model, Model model_1, int i, int j, int k, boolean flag) {
		anInt488++;
		int l = 0;
		int ai[] = model_1.vertexX;
		int i1 = model_1.vertexCount;
		for (int j1 = 0; j1 < model.vertexCount; j1++) {
			Vertex vertex = model.vertices[j1];
			Vertex vertex_1 = model.aVertexArray1660[j1];
			if (vertex_1.anInt605 != 0) {
				int i2 = model.vertexY[j1] - j;
				if (i2 <= model_1.anInt1651) {
					int j2 = model.vertexX[j1] - i;
					if (j2 >= model_1.anInt1646 && j2 <= model_1.anInt1647) {
						int k2 = model.vertexZ[j1] - k;
						if (k2 >= model_1.anInt1649 && k2 <= model_1.anInt1648) {
							for (int l2 = 0; l2 < i1; l2++) {
								Vertex vertex_2 = model_1.vertices[l2];
								Vertex vertex_3 = model_1.aVertexArray1660[l2];
								if (j2 == ai[l2] && k2 == model_1.vertexZ[l2] && i2 == model_1.vertexY[l2] && vertex_3.anInt605 != 0) {
									vertex.anInt602 += vertex_3.anInt602;
									vertex.anInt603 += vertex_3.anInt603;
									vertex.anInt604 += vertex_3.anInt604;
									vertex.anInt605 += vertex_3.anInt605;
									vertex_2.anInt602 += vertex_1.anInt602;
									vertex_2.anInt603 += vertex_1.anInt603;
									vertex_2.anInt604 += vertex_1.anInt604;
									vertex_2.anInt605 += vertex_1.anInt605;
									l++;
									anIntArray486[j1] = anInt488;
									anIntArray487[l2] = anInt488;
								}
							}

						}
					}
				}
			}
		}

		if (l < 3 || !flag)
			return;
		for (int k1 = 0; k1 < model.triangleCount; k1++)
			if (anIntArray486[model.triangleA[k1]] == anInt488 && anIntArray486[model.triangleB[k1]] == anInt488 && anIntArray486[model.triangleC[k1]] == anInt488)
				model.faceTypes[k1] = -1;

		for (int l1 = 0; l1 < model_1.triangleCount; l1++)
			if (anIntArray487[model_1.triangleA[l1]] == anInt488 && anIntArray487[model_1.triangleB[l1]] == anInt488 && anIntArray487[model_1.triangleC[l1]] == anInt488)
				model_1.faceTypes[l1] = -1;

	}

	public void method309(int pixels[], int pixelOffset, int k, int l, int i1) {
		if (ClientSettings.getBoolean("hd_minimap")) {
			SceneTile class30_sub3 = sceneTileArray[k][l][i1];
			if (class30_sub3 == null) {
				return;
			}
			SimpleTile simpleTile = class30_sub3.aSimpleTile_1311;
			if (simpleTile != null) {
				if (simpleTile.anInt716 != 12345678) {
					if (simpleTile.anInt722 == 0) {
						return;
					}
					int hs = simpleTile.anInt716 & ~0x7f;
					int l1 = simpleTile.anInt719 & 0x7f;
					int l2 = simpleTile.anInt718 & 0x7f;
					int l3 = (simpleTile.anInt716 & 0x7f) - l1;
					int l4 = (simpleTile.anInt717 & 0x7f) - l2;
					l1 <<= 2;
					l2 <<= 2;
					for (int k1 = 0; k1 < 4; k1++) {
						if (!simpleTile.aBoolean721) {
							pixels[pixelOffset] = Texture.anIntArray1482[hs | (l1 >> 2)];
							pixels[pixelOffset + 1] = Texture.anIntArray1482[hs | (l1 * 3 + l2 >> 4)];
							pixels[pixelOffset + 2] = Texture.anIntArray1482[hs | (l1 + l2 >> 3)];
							pixels[pixelOffset + 3] = Texture.anIntArray1482[hs | (l1 + l2 * 3 >> 4)];
						} else {
							int j1 = simpleTile.anInt722;
							int lig = 0xff - ((l1 >> 1) * (l1 >> 1) >> 8);
							pixels[pixelOffset] = ((j1 & 0xff00ff) * lig & ~0xff00ff) + ((j1 & 0xff00) * lig & 0xff0000) >> 8;
							lig = 0xff - ((l1 * 3 + l2 >> 3) * (l1 * 3 + l2 >> 3) >> 8);
							pixels[pixelOffset + 1] = ((j1 & 0xff00ff) * lig & ~0xff00ff) + ((j1 & 0xff00) * lig & 0xff0000) >> 8;
							lig = 0xff - ((l1 + l2 >> 2) * (l1 + l2 >> 2) >> 8);
							pixels[pixelOffset + 2] = ((j1 & 0xff00ff) * lig & ~0xff00ff) + ((j1 & 0xff00) * lig & 0xff0000) >> 8;
							lig = 0xff - ((l1 + l2 * 3 >> 3) * (l1 + l2 * 3 >> 3) >> 8);
							pixels[pixelOffset + 3] = ((j1 & 0xff00ff) * lig & ~0xff00ff) + ((j1 & 0xff00) * lig & 0xff0000) >> 8;
						}
						l1 += l3;
						l2 += l4;
						pixelOffset += 512;
					}
					return;
				}
				int mapColor = simpleTile.anInt722;
				if (mapColor == 0) {
					return;
				}
				for (int k1 = 0; k1 < 4; k1++) {
					pixels[pixelOffset] = mapColor;
					pixels[pixelOffset + 1] = mapColor;
					pixels[pixelOffset + 2] = mapColor;
					pixels[pixelOffset + 3] = mapColor;
					pixelOffset += 512;
				}
				return;
			}
			ShapedTile shapedTile = class30_sub3.aShapedTile_1312;
			if (shapedTile == null) {
				return;
			}
			int l1 = shapedTile.anInt684;
			int i2 = shapedTile.anInt685;
			int j2 = shapedTile.anInt686;
			int k2 = shapedTile.anInt687;
			int ai1[] = anIntArrayArray489[l1];
			int ai2[] = anIntArrayArray490[i2];
			int l2 = 0;
			if (shapedTile.color62 != 12345678) {
				int hs1 = shapedTile.color62 & ~0x7f;
				int l11 = shapedTile.color92 & 0x7f;
				int l21 = shapedTile.color82 & 0x7f;
				int l31 = (shapedTile.color62 & 0x7f) - l11;
				int l41 = (shapedTile.color72 & 0x7f) - l21;
				l11 <<= 2;
				l21 <<= 2;
				for (int k1 = 0; k1 < 4; k1++) {
					if (!shapedTile.textured) {
						if (ai1[ai2[l2++]] != 0) {
							pixels[pixelOffset] = Texture.anIntArray1482[hs1 | (l11 >> 2)];
						}
						if (ai1[ai2[l2++]] != 0) {
							pixels[pixelOffset + 1] = Texture.anIntArray1482[hs1 | (l11 * 3 + l21 >> 4)];
						}
						if (ai1[ai2[l2++]] != 0) {
							pixels[pixelOffset + 2] = Texture.anIntArray1482[hs1 | (l11 + l21 >> 3)];
						}
						if (ai1[ai2[l2++]] != 0) {
							pixels[pixelOffset + 3] = Texture.anIntArray1482[hs1 | (l11 + l21 * 3 >> 4)];
						}
					} else {
						int j1 = k2;
						if (ai1[ai2[l2++]] != 0) {
							int lig = 0xff - ((l11 >> 1) * (l11 >> 1) >> 8);
							pixels[pixelOffset] = ((j1 & 0xff00ff) * lig & ~0xff00ff) + ((j1 & 0xff00) * lig & 0xff0000) >> 8;
						}
						if (ai1[ai2[l2++]] != 0) {
							int lig = 0xff - ((l11 * 3 + l21 >> 3) * (l11 * 3 + l21 >> 3) >> 8);
							pixels[pixelOffset + 1] = ((j1 & 0xff00ff) * lig & ~0xff00ff) + ((j1 & 0xff00) * lig & 0xff0000) >> 8;
						}
						if (ai1[ai2[l2++]] != 0) {
							int lig = 0xff - ((l11 + l21 >> 2) * (l11 + l21 >> 2) >> 8);
							pixels[pixelOffset + 2] = ((j1 & 0xff00ff) * lig & ~0xff00ff) + ((j1 & 0xff00) * lig & 0xff0000) >> 8;
						}
						if (ai1[ai2[l2++]] != 0) {
							int lig = 0xff - ((l11 + l21 * 3 >> 3) * (l11 + l21 * 3 >> 3) >> 8);
							pixels[pixelOffset + 3] = ((j1 & 0xff00ff) * lig & ~0xff00ff) + ((j1 & 0xff00) * lig & 0xff0000) >> 8;
						}
					}
					l11 += l31;
					l21 += l41;
					pixelOffset += 512;
				}
				if (j2 != 0 && shapedTile.color61 != 12345678) {
					pixelOffset -= 512 << 2;
					l2 -= 16;
					hs1 = shapedTile.color61 & ~0x7f;
					l11 = shapedTile.color91 & 0x7f;
					l21 = shapedTile.color81 & 0x7f;
					l31 = (shapedTile.color61 & 0x7f) - l11;
					l41 = (shapedTile.color71 & 0x7f) - l21;
					l11 <<= 2;
					l21 <<= 2;
					for (int k1 = 0; k1 < 4; k1++) {
						if (ai1[ai2[l2++]] == 0) {
							pixels[pixelOffset] = Texture.anIntArray1482[hs1 | (l11 >> 2)];
						}
						if (ai1[ai2[l2++]] == 0) {
							pixels[pixelOffset + 1] = Texture.anIntArray1482[hs1 | (l11 * 3 + l21 >> 4)];
						}
						if (ai1[ai2[l2++]] == 0) {
							pixels[pixelOffset + 2] = Texture.anIntArray1482[hs1 | (l11 + l21 >> 3)];
						}
						if (ai1[ai2[l2++]] == 0) {
							pixels[pixelOffset + 3] = Texture.anIntArray1482[hs1 | (l11 + l21 * 3 >> 4)];
						}
						l11 += l31;
						l21 += l41;
						pixelOffset += 512;
					}
				}
				return;
			}
			if (j2 != 0) {
				for (int i3 = 0; i3 < 4; i3++) {
					pixels[pixelOffset] = ai1[ai2[l2++]] != 0 ? k2 : j2;
					pixels[pixelOffset + 1] = ai1[ai2[l2++]] != 0 ? k2 : j2;
					pixels[pixelOffset + 2] = ai1[ai2[l2++]] != 0 ? k2 : j2;
					pixels[pixelOffset + 3] = ai1[ai2[l2++]] != 0 ? k2 : j2;
					pixelOffset += 512;
				}
				return;
			}
			for (int j3 = 0; j3 < 4; j3++) {
				if (ai1[ai2[l2++]] != 0) {
					pixels[pixelOffset] = k2;
				}
				if (ai1[ai2[l2++]] != 0) {
					pixels[pixelOffset + 1] = k2;
				}
				if (ai1[ai2[l2++]] != 0) {
					pixels[pixelOffset + 2] = k2;
				}
				if (ai1[ai2[l2++]] != 0) {
					pixels[pixelOffset + 3] = k2;
				}
				pixelOffset += 512;
			}
		} else {
			int j = 512;//was parameter
			SceneTile class30_sub3 = sceneTileArray[k][l][i1];
			if (class30_sub3 == null)
				return;
			SimpleTile simpleTile = class30_sub3.aSimpleTile_1311;
			if (simpleTile != null) {
				int j1 = simpleTile.anInt722;
				if (j1 == 0)
					return;
				for (int k1 = 0; k1 < 4; k1++) {
					pixels[pixelOffset] = j1;
					pixels[pixelOffset + 1] = j1;
					pixels[pixelOffset + 2] = j1;
					pixels[pixelOffset + 3] = j1;
					pixelOffset += j;
				}

				return;
			}
			ShapedTile shapedTile = class30_sub3.aShapedTile_1312;
			if (shapedTile == null)
				return;
			int l1 = shapedTile.anInt684;
			int i2 = shapedTile.anInt685;
			int j2 = shapedTile.anInt686;
			int k2 = shapedTile.anInt687;
			int ai1[] = anIntArrayArray489[l1];
			int ai2[] = anIntArrayArray490[i2];
			int l2 = 0;
			if (j2 != 0) {
				for (int i3 = 0; i3 < 4; i3++) {
					pixels[pixelOffset] = ai1[ai2[l2++]] != 0 ? k2 : j2;
					pixels[pixelOffset + 1] = ai1[ai2[l2++]] != 0 ? k2 : j2;
					pixels[pixelOffset + 2] = ai1[ai2[l2++]] != 0 ? k2 : j2;
					pixels[pixelOffset + 3] = ai1[ai2[l2++]] != 0 ? k2 : j2;
					pixelOffset += j;
				}

				return;
			}
			for (int j3 = 0; j3 < 4; j3++) {
				if (ai1[ai2[l2++]] != 0)
					pixels[pixelOffset] = k2;
				if (ai1[ai2[l2++]] != 0)
					pixels[pixelOffset + 1] = k2;
				if (ai1[ai2[l2++]] != 0)
					pixels[pixelOffset + 2] = k2;
				if (ai1[ai2[l2++]] != 0)
					pixels[pixelOffset + 3] = k2;
				pixelOffset += j;
			}
		}
	}

	public void method312(int i, int j) {
		aBoolean467 = true;
		anInt468 = j;
		anInt469 = i;
		anInt470 = -1;
		anInt471 = -1;
	}

	public void method313(int i, int j, int k, int l, int i1, int j1) {
		Texture.clearDepthBuffer();
		if (i < 0)
			i = 0;
		else if (i >= anInt438 * 128)
			i = anInt438 * 128 - 1;
		if (j < 0)
			j = 0;
		else if (j >= anInt439 * 128)
			j = anInt439 * 128 - 1;
		anInt448++;
		anInt458 = Model.modelIntArray1[j1];
		anInt459 = Model.modelIntArray2[j1];
		anInt460 = Model.modelIntArray1[k];
		anInt461 = Model.modelIntArray2[k];
		aBooleanArrayArray492 = aBooleanArrayArrayArrayArray491[(j1 - 128) / 32][k / 64];
		anInt455 = i;
		anInt456 = l;
		anInt457 = j;
		anInt453 = i / 128;
		anInt454 = j / 128;
		anInt447 = i1;
		anInt449 = anInt453 - extendedRenderDistance;
		if (anInt449 < 0)
			anInt449 = 0;
		anInt451 = anInt454 - extendedRenderDistance;
		if (anInt451 < 0)
			anInt451 = 0;
		anInt450 = anInt453 + extendedRenderDistance;
		if (anInt450 > anInt438)
			anInt450 = anInt438;
		anInt452 = anInt454 + extendedRenderDistance;
		if (anInt452 > anInt439)
			anInt452 = anInt439;
		method319();
		anInt446 = 0;
		for (int k1 = anInt442; k1 < anInt437; k1++) {
			SceneTile aclass30_sub3[][] = sceneTileArray[k1];
			for (int i2 = anInt449; i2 < anInt450; i2++) {
				for (int k2 = anInt451; k2 < anInt452; k2++) {
					SceneTile class30_sub3 = aclass30_sub3[i2][k2];
					if (class30_sub3 != null)
						if (class30_sub3.anInt1321 > i1 || !aBooleanArrayArray492[(i2 - anInt453) + extendedRenderDistance][(k2 - anInt454) + extendedRenderDistance] && anIntArrayArrayArray440[k1][i2][k2] - l < 2000) {
							class30_sub3.aBoolean1322 = false;
							class30_sub3.aBoolean1323 = false;
							class30_sub3.anInt1325 = 0;
						} else {
							class30_sub3.aBoolean1322 = true;
							class30_sub3.aBoolean1323 = true;
							class30_sub3.aBoolean1324 = class30_sub3.anInt1317 > 0;
							anInt446++;
						}
				}

			}

		}

		for (int l1 = anInt442; l1 < anInt437; l1++) {
			SceneTile aclass30_sub3_1[][] = sceneTileArray[l1];
			for (int l2 = -extendedRenderDistance; l2 <= 0; l2++) {
				int i3 = anInt453 + l2;
				int k3 = anInt453 - l2;
				if (i3 >= anInt449 || k3 < anInt450) {
					for (int i4 = -extendedRenderDistance; i4 <= 0; i4++) {
						int k4 = anInt454 + i4;
						int i5 = anInt454 - i4;
						if (i3 >= anInt449) {
							if (k4 >= anInt451) {
								SceneTile class30_sub3_1 = aclass30_sub3_1[i3][k4];
								if (class30_sub3_1 != null && class30_sub3_1.aBoolean1322)
									method314(class30_sub3_1, true);
							}
							if (i5 < anInt452) {
								SceneTile class30_sub3_2 = aclass30_sub3_1[i3][i5];
								if (class30_sub3_2 != null && class30_sub3_2.aBoolean1322)
									method314(class30_sub3_2, true);
							}
						}
						if (k3 < anInt450) {
							if (k4 >= anInt451) {
								SceneTile class30_sub3_3 = aclass30_sub3_1[k3][k4];
								if (class30_sub3_3 != null && class30_sub3_3.aBoolean1322)
									method314(class30_sub3_3, true);
							}
							if (i5 < anInt452) {
								SceneTile class30_sub3_4 = aclass30_sub3_1[k3][i5];
								if (class30_sub3_4 != null && class30_sub3_4.aBoolean1322)
									method314(class30_sub3_4, true);
							}
						}
						if (anInt446 == 0) {
							aBoolean467 = false;
							return;
						}
					}

				}
			}

		}

		for (int j2 = anInt442; j2 < anInt437; j2++) {
			SceneTile aclass30_sub3_2[][] = sceneTileArray[j2];
			for (int j3 = -extendedRenderDistance; j3 <= 0; j3++) {
				int l3 = anInt453 + j3;
				int j4 = anInt453 - j3;
				if (l3 >= anInt449 || j4 < anInt450) {
					for (int l4 = -extendedRenderDistance; l4 <= 0; l4++) {
						int j5 = anInt454 + l4;
						int k5 = anInt454 - l4;
						if (l3 >= anInt449) {
							if (j5 >= anInt451) {
								SceneTile class30_sub3_5 = aclass30_sub3_2[l3][j5];
								if (class30_sub3_5 != null && class30_sub3_5.aBoolean1322)
									method314(class30_sub3_5, false);
							}
							if (k5 < anInt452) {
								SceneTile class30_sub3_6 = aclass30_sub3_2[l3][k5];
								if (class30_sub3_6 != null && class30_sub3_6.aBoolean1322)
									method314(class30_sub3_6, false);
							}
						}
						if (j4 < anInt450) {
							if (j5 >= anInt451) {
								SceneTile class30_sub3_7 = aclass30_sub3_2[j4][j5];
								if (class30_sub3_7 != null && class30_sub3_7.aBoolean1322)
									method314(class30_sub3_7, false);
							}
							if (k5 < anInt452) {
								SceneTile class30_sub3_8 = aclass30_sub3_2[j4][k5];
								if (class30_sub3_8 != null && class30_sub3_8.aBoolean1322)
									method314(class30_sub3_8, false);
							}
						}
						if (anInt446 == 0) {
							aBoolean467 = false;
							return;
						}
					}

				}
			}

		}

		aBoolean467 = false;
	}

	private void method314(SceneTile class30_sub3, boolean flag) {
		aClass19_477.insertHead(class30_sub3);
		do {
			try {
				SceneTile front;
				do {
					front = (SceneTile) aClass19_477.popHead();
					if (front == null)
						return;
				} while (!front.aBoolean1323);
				int i = front.anInt1308;
				int j = front.anInt1309;
				int k = front.anInt1307;
				int l = front.anInt1310;
				SceneTile planeTiles[][] = sceneTileArray[k];
				if (front.aBoolean1322) {
					if (flag) {
						if (k > 0) {
							SceneTile class30_sub3_2 = sceneTileArray[k - 1][i][j];
							if (class30_sub3_2 != null && class30_sub3_2.aBoolean1323)
								continue;
						}
						if (i <= anInt453 && i > anInt449) {
							SceneTile class30_sub3_3 = planeTiles[i - 1][j];
							if (class30_sub3_3 != null && class30_sub3_3.aBoolean1323 && (class30_sub3_3.aBoolean1322 || (front.attributes & 1) == 0))
								continue;
						}
						if (i >= anInt453 && i < anInt450 - 1) {
							SceneTile class30_sub3_4 = planeTiles[i + 1][j];
							if (class30_sub3_4 != null && class30_sub3_4.aBoolean1323 && (class30_sub3_4.aBoolean1322 || (front.attributes & 4) == 0))
								continue;
						}
						if (j <= anInt454 && j > anInt451) {
							SceneTile class30_sub3_5 = planeTiles[i][j - 1];
							if (class30_sub3_5 != null && class30_sub3_5.aBoolean1323 && (class30_sub3_5.aBoolean1322 || (front.attributes & 8) == 0))
								continue;
						}
						if (j >= anInt454 && j < anInt452 - 1) {
							SceneTile class30_sub3_6 = planeTiles[i][j + 1];
							if (class30_sub3_6 != null && class30_sub3_6.aBoolean1323 && (class30_sub3_6.aBoolean1322 || (front.attributes & 2) == 0))
								continue;
						}
					} else {
						flag = true;
					}
					front.aBoolean1322 = false;
					if (front.aClass30_Sub3_1329 != null) {
						SceneTile class30_sub3_7 = front.aClass30_Sub3_1329;
						if (class30_sub3_7.aSimpleTile_1311 != null) {
							if (!method320(0, i, j))
								method315(class30_sub3_7.aSimpleTile_1311, 0, anInt458, anInt459, anInt460, anInt461, i, j);
						} else if (class30_sub3_7.aShapedTile_1312 != null && !method320(0, i, j))
							method316(i, anInt458, anInt460, class30_sub3_7.aShapedTile_1312, anInt459, j, anInt461);
						Wall class10 = class30_sub3_7.obj1;
						if (class10 != null)
							class10.aClass30_Sub2_Sub4_278
							 .render(0, anInt458, anInt459, anInt460, anInt461, class10.anInt274 - anInt455, class10.anInt273 - anInt456, class10.anInt275 - anInt457, class10.uid,
								class10.getNewUID());
						for (int i2 = 0; i2 < class30_sub3_7.anInt1317; i2++) {
							GameObject class28 = class30_sub3_7.obj5Array[i2];
							if (class28 != null)
								class28.aClass30_Sub2_Sub4_521
								 .render(class28.anInt522, anInt458, anInt459, anInt460, anInt461, class28.anInt519 - anInt455, class28.anInt518 - anInt456, class28.anInt520 - anInt457,
									class28.uid, class28.getNewUID());
						}

					}
					boolean flag1 = false;
					if (front.aSimpleTile_1311 != null) {
						if (!method320(l, i, j)) {
							flag1 = true;
							method315(front.aSimpleTile_1311, l, anInt458, anInt459, anInt460, anInt461, i, j);
						}
					} else if (front.aShapedTile_1312 != null && !method320(l, i, j)) {
						flag1 = true;
						method316(i, anInt458, anInt460, front.aShapedTile_1312, anInt459, j, anInt461);
					}
					int j1 = 0;
					int j2 = 0;
					Wall class10_3 = front.obj1;
					WallDecoration class26_1 = front.obj2;
					if (class10_3 != null || class26_1 != null) {
						if (anInt453 == i)
							j1++;
						else if (anInt453 < i)
							j1 += 2;
						if (anInt454 == j)
							j1 += 3;
						else if (anInt454 > j)
							j1 += 6;
						j2 = anIntArray478[j1];
						front.anInt1328 = anIntArray480[j1];
					}
					if (class10_3 != null) {
						if ((class10_3.orientation & anIntArray479[j1]) != 0) {
							if (class10_3.orientation == 16) {
								front.anInt1325 = 3;
								front.anInt1326 = anIntArray481[j1];
								front.anInt1327 = 3 - front.anInt1326;
							} else if (class10_3.orientation == 32) {
								front.anInt1325 = 6;
								front.anInt1326 = anIntArray482[j1];
								front.anInt1327 = 6 - front.anInt1326;
							} else if (class10_3.orientation == 64) {
								front.anInt1325 = 12;
								front.anInt1326 = anIntArray483[j1];
								front.anInt1327 = 12 - front.anInt1326;
							} else {
								front.anInt1325 = 9;
								front.anInt1326 = anIntArray484[j1];
								front.anInt1327 = 9 - front.anInt1326;
							}
						} else {
							front.anInt1325 = 0;
						}
						if ((class10_3.orientation & j2) != 0 && !method321(l, i, j, class10_3.orientation))
							class10_3.aClass30_Sub2_Sub4_278
							 .render(0, anInt458, anInt459, anInt460, anInt461, class10_3.anInt274 - anInt455, class10_3.anInt273 - anInt456, class10_3.anInt275 - anInt457, class10_3.uid,
								class10_3.getNewUID());
						if ((class10_3.orientation1 & j2) != 0 && !method321(l, i, j, class10_3.orientation1))
							class10_3.aClass30_Sub2_Sub4_279
							 .render(0, anInt458, anInt459, anInt460, anInt461, class10_3.anInt274 - anInt455, class10_3.anInt273 - anInt456, class10_3.anInt275 - anInt457, class10_3.uid,
								class10_3.getNewUID());
					}
					if (class26_1 != null && !method322(l, i, j, class26_1.aClass30_Sub2_Sub4_504.modelHeight)) {
						Texture.renderWallDecors = true;
						if ((class26_1.anInt502 & j2) != 0)
							class26_1.aClass30_Sub2_Sub4_504
							 .render(class26_1.anInt503, anInt458, anInt459, anInt460, anInt461, class26_1.anInt500 - anInt455, class26_1.anInt499 - anInt456, class26_1.anInt501 - anInt457,
								class26_1.uid, class26_1.getNewUID());
						else if ((class26_1.anInt502 & 0x300) != 0) {
							int j4 = class26_1.anInt500 - anInt455;
							int l5 = class26_1.anInt499 - anInt456;
							int k6 = class26_1.anInt501 - anInt457;
							int i8 = class26_1.anInt503;
							int k9;
							if (i8 == 1 || i8 == 2)
								k9 = -j4;
							else
								k9 = j4;
							int k10;
							if (i8 == 2 || i8 == 3)
								k10 = -k6;
							else
								k10 = k6;
							if ((class26_1.anInt502 & 0x100) != 0 && k10 < k9) {
								int i11 = j4 + anIntArray463[i8];
								int k11 = k6 + anIntArray464[i8];
								class26_1.aClass30_Sub2_Sub4_504.render(i8 * 512 + 256, anInt458, anInt459, anInt460, anInt461, i11, l5, k11, class26_1.uid, class26_1.getNewUID());
							}
							if ((class26_1.anInt502 & 0x200) != 0 && k10 > k9) {
								int j11 = j4 + anIntArray465[i8];
								int l11 = k6 + anIntArray466[i8];
								class26_1.aClass30_Sub2_Sub4_504.render(i8 * 512 + 1280 & 0x7ff, anInt458, anInt459, anInt460, anInt461, j11, l5, l11, class26_1.uid, class26_1.getNewUID());
							}
						}
						Texture.renderWallDecors = false;
					}
					if (flag1) {
						GroundDecoration decor = front.groundDecoration;
						if (decor != null)
							decor.aClass30_Sub2_Sub4_814
							 .render(0, anInt458, anInt459, anInt460, anInt461, decor.anInt812 - anInt455, decor.anInt811 - anInt456, decor.anInt813 - anInt457, decor.uid, decor.getNewUID());
						GroundItem item = front.groundItem;
						if (item != null && item.itemHeight == 0) {
							if (item.aClass30_Sub2_Sub4_49 != null)
								item.aClass30_Sub2_Sub4_49
								 .render(0, anInt458, anInt459, anInt460, anInt461, item.anInt46 - anInt455, item.anInt45 - anInt456, item.anInt47 - anInt457, item.uid, 0);
							if (item.aClass30_Sub2_Sub4_50 != null)
								item.aClass30_Sub2_Sub4_50
								 .render(0, anInt458, anInt459, anInt460, anInt461, item.anInt46 - anInt455, item.anInt45 - anInt456, item.anInt47 - anInt457, item.uid, 0);
							if (item.aClass30_Sub2_Sub4_48 != null)
								item.aClass30_Sub2_Sub4_48
								 .render(0, anInt458, anInt459, anInt460, anInt461, item.anInt46 - anInt455, item.anInt45 - anInt456, item.anInt47 - anInt457, item.uid, 0);
						}
					}
					/*int k4 = front.attributes;
					if (k4 != 0) {
						if (i < anInt453 && (k4 & 4) != 0) {
							SceneTile tile = planeTiles[i + 1][j];
							if (tile != null && tile.aBoolean1323)
								aClass19_477.insertHead(tile);
						}
						if (j < anInt454 && (k4 & 2) != 0) {
							SceneTile tile = planeTiles[i][j + 1];
							if (tile != null && tile.aBoolean1323)
								aClass19_477.insertHead(tile);
						}
						if (i > anInt453 && (k4 & 1) != 0) {
							SceneTile tile = planeTiles[i - 1][j];
							if (tile != null && tile.aBoolean1323)
								aClass19_477.insertHead(tile);
						}
						if (j > anInt454 && (k4 & 8) != 0) {
							SceneTile tile = planeTiles[i][j - 1];
							if (tile != null && tile.aBoolean1323)
								aClass19_477.insertHead(tile);
						}
					}*/
				}
				if (front.anInt1325 != 0) {
					boolean flag2 = true;
					for (int k1 = 0; k1 < front.anInt1317; k1++) {
						if (front.obj5Array[k1].anInt528 == anInt448 || (front.anIntArray1319[k1] & front.anInt1325) != front.anInt1326)
							continue;
						flag2 = false;
						break;
					}

					if (flag2) {
						Wall class10_1 = front.obj1;
						if (!method321(l, i, j, class10_1.orientation))
							class10_1.aClass30_Sub2_Sub4_278
							 .render(0, anInt458, anInt459, anInt460, anInt461, class10_1.anInt274 - anInt455, class10_1.anInt273 - anInt456, class10_1.anInt275 - anInt457, class10_1.uid,
								class10_1.getNewUID());
						front.anInt1325 = 0;
					}
				}
				if (front.aBoolean1324)
					try {
						int i1 = front.anInt1317;
						front.aBoolean1324 = false;
						int l1 = 0;
						label0:
						for (int k2 = 0; k2 < i1; k2++) {
							GameObject class28_1 = front.obj5Array[k2];
							if (class28_1.anInt528 == anInt448)
								continue;
							for (int k3 = class28_1.anInt523; k3 <= class28_1.anInt524; k3++) {
								for (int l4 = class28_1.anInt525; l4 <= class28_1.anInt526; l4++) {
									SceneTile class30_sub3_21 = planeTiles[k3][l4];
									if (class30_sub3_21.aBoolean1322) {
										front.aBoolean1324 = true;
									} else {
										if (class30_sub3_21.anInt1325 == 0)
											continue;
										int l6 = 0;
										if (k3 > class28_1.anInt523)
											l6++;
										if (k3 < class28_1.anInt524)
											l6 += 4;
										if (l4 > class28_1.anInt525)
											l6 += 8;
										if (l4 < class28_1.anInt526)
											l6 += 2;
										if ((l6 & class30_sub3_21.anInt1325) != front.anInt1327)
											continue;
										front.aBoolean1324 = true;
									}
									continue label0;
								}

							}

							aClass28Array462[l1++] = class28_1;
							int i5 = anInt453 - class28_1.anInt523;
							int i6 = class28_1.anInt524 - anInt453;
							if (i6 > i5)
								i5 = i6;
							int i7 = anInt454 - class28_1.anInt525;
							int j8 = class28_1.anInt526 - anInt454;
							if (j8 > i7)
								class28_1.anInt527 = i5 + j8;
							else
								class28_1.anInt527 = i5 + i7;
						}

						while (l1 > 0) {
							int i3 = -50;
							int l3 = -1;
							for (int j5 = 0; j5 < l1; j5++) {
								GameObject class28_2 = aClass28Array462[j5];
								if (class28_2.anInt528 != anInt448)
									if (class28_2.anInt527 > i3) {
										i3 = class28_2.anInt527;
										l3 = j5;
									} else if (class28_2.anInt527 == i3) {
										int j7 = class28_2.anInt519 - anInt455;
										int k8 = class28_2.anInt520 - anInt457;
										int l9 = aClass28Array462[l3].anInt519 - anInt455;
										int l10 = aClass28Array462[l3].anInt520 - anInt457;
										if (j7 * j7 + k8 * k8 > l9 * l9 + l10 * l10)
											l3 = j5;
									}
							}

							if (l3 == -1)
								break;
							GameObject class28_3 = aClass28Array462[l3];
							class28_3.anInt528 = anInt448;
							if (!method323(l, class28_3.anInt523, class28_3.anInt524, class28_3.anInt525, class28_3.anInt526, class28_3.aClass30_Sub2_Sub4_521.modelHeight))
								class28_3.aClass30_Sub2_Sub4_521
								 .render(class28_3.anInt522, anInt458, anInt459, anInt460, anInt461, class28_3.anInt519 - anInt455, class28_3.anInt518 - anInt456, class28_3.anInt520 - anInt457,
									class28_3.uid, class28_3.getNewUID());
							for (int k7 = class28_3.anInt523; k7 <= class28_3.anInt524; k7++) {
								for (int l8 = class28_3.anInt525; l8 <= class28_3.anInt526; l8++) {
									SceneTile class30_sub3_22 = planeTiles[k7][l8];
									if (class30_sub3_22.anInt1325 != 0)
										aClass19_477.insertHead(class30_sub3_22);
									else if ((k7 != i || l8 != j) && class30_sub3_22.aBoolean1323)
										aClass19_477.insertHead(class30_sub3_22);
								}

							}

						}
						if (front.aBoolean1324)
							continue;
					} catch (Exception _ex) {
						_ex.printStackTrace();
						front.aBoolean1324 = false;
					}
				if (!front.aBoolean1323 || front.anInt1325 != 0)
					continue;
				if (i <= anInt453 && i > anInt449) {
					SceneTile class30_sub3_8 = planeTiles[i - 1][j];
					if (class30_sub3_8 != null && class30_sub3_8.aBoolean1323)
						continue;
				}
				if (i >= anInt453 && i < anInt450 - 1) {
					SceneTile class30_sub3_9 = planeTiles[i + 1][j];
					if (class30_sub3_9 != null && class30_sub3_9.aBoolean1323)
						continue;
				}
				if (j <= anInt454 && j > anInt451) {
					SceneTile class30_sub3_10 = planeTiles[i][j - 1];
					if (class30_sub3_10 != null && class30_sub3_10.aBoolean1323)
						continue;
				}
				if (j >= anInt454 && j < anInt452 - 1) {
					SceneTile class30_sub3_11 = planeTiles[i][j + 1];
					if (class30_sub3_11 != null && class30_sub3_11.aBoolean1323)
						continue;
				}
				front.aBoolean1323 = false;
				anInt446--;
				GroundItem object4 = front.groundItem;
				if (object4 != null && object4.itemHeight != 0) {
					if (object4.aClass30_Sub2_Sub4_49 != null)
						object4.aClass30_Sub2_Sub4_49
						 .render(0, anInt458, anInt459, anInt460, anInt461, object4.anInt46 - anInt455, object4.anInt45 - anInt456 - object4.itemHeight, object4.anInt47 - anInt457,
							object4.uid, 0);
					if (object4.aClass30_Sub2_Sub4_50 != null)
						object4.aClass30_Sub2_Sub4_50
						 .render(0, anInt458, anInt459, anInt460, anInt461, object4.anInt46 - anInt455, object4.anInt45 - anInt456 - object4.itemHeight, object4.anInt47 - anInt457,
							object4.uid, 0);
					if (object4.aClass30_Sub2_Sub4_48 != null)
						object4.aClass30_Sub2_Sub4_48
						 .render(0, anInt458, anInt459, anInt460, anInt461, object4.anInt46 - anInt455, object4.anInt45 - anInt456 - object4.itemHeight, object4.anInt47 - anInt457,
							object4.uid, 0);
				}
				if (front.anInt1328 != 0) {
					WallDecoration class26 = front.obj2;
					if (class26 != null && !method322(l, i, j, class26.aClass30_Sub2_Sub4_504.modelHeight)) {
						Texture.renderWallDecors = true;
						if ((class26.anInt502 & front.anInt1328) != 0)
							class26.aClass30_Sub2_Sub4_504
							 .render(class26.anInt503, anInt458, anInt459, anInt460, anInt461, class26.anInt500 - anInt455, class26.anInt499 - anInt456, class26.anInt501 - anInt457, class26.uid,
								class26.getNewUID());
						else if ((class26.anInt502 & 0x300) != 0) {
							int l2 = class26.anInt500 - anInt455;
							int j3 = class26.anInt499 - anInt456;
							int i4 = class26.anInt501 - anInt457;
							int k5 = class26.anInt503;
							int j6;
							if (k5 == 1 || k5 == 2)
								j6 = -l2;
							else
								j6 = l2;
							int l7;
							if (k5 == 2 || k5 == 3)
								l7 = -i4;
							else
								l7 = i4;
							if ((class26.anInt502 & 0x100) != 0 && l7 >= j6) {
								int i9 = l2 + anIntArray463[k5];
								int i10 = i4 + anIntArray464[k5];
								class26.aClass30_Sub2_Sub4_504.render(k5 * 512 + 256, anInt458, anInt459, anInt460, anInt461, i9, j3, i10, class26.uid, class26.getNewUID());
							}
							if ((class26.anInt502 & 0x200) != 0 && l7 <= j6) {
								int j9 = l2 + anIntArray465[k5];
								int j10 = i4 + anIntArray466[k5];
								class26.aClass30_Sub2_Sub4_504.render(k5 * 512 + 1280 & 0x7ff, anInt458, anInt459, anInt460, anInt461, j9, j3, j10, class26.uid, class26.getNewUID());
							}
						}
						Texture.renderWallDecors = false;
					}
					Wall class10_2 = front.obj1;
					if (class10_2 != null) {
						if ((class10_2.orientation1 & front.anInt1328) != 0 && !method321(l, i, j, class10_2.orientation1))
							class10_2.aClass30_Sub2_Sub4_279
							 .render(0, anInt458, anInt459, anInt460, anInt461, class10_2.anInt274 - anInt455, class10_2.anInt273 - anInt456, class10_2.anInt275 - anInt457, class10_2.uid,
								class10_2.getNewUID());
						if ((class10_2.orientation & front.anInt1328) != 0 && !method321(l, i, j, class10_2.orientation))
							class10_2.aClass30_Sub2_Sub4_278
							 .render(0, anInt458, anInt459, anInt460, anInt461, class10_2.anInt274 - anInt455, class10_2.anInt273 - anInt456, class10_2.anInt275 - anInt457, class10_2.uid,
								class10_2.getNewUID());
					}
				}
				if (k < anInt437 - 1) {
					SceneTile class30_sub3_12 = sceneTileArray[k + 1][i][j];
					if (class30_sub3_12 != null && class30_sub3_12.aBoolean1323)
						aClass19_477.insertHead(class30_sub3_12);
				}
				if (i < anInt453) {
					SceneTile class30_sub3_13 = planeTiles[i + 1][j];
					if (class30_sub3_13 != null && class30_sub3_13.aBoolean1323)
						aClass19_477.insertHead(class30_sub3_13);
				}
				if (j < anInt454) {
					SceneTile class30_sub3_14 = planeTiles[i][j + 1];
					if (class30_sub3_14 != null && class30_sub3_14.aBoolean1323)
						aClass19_477.insertHead(class30_sub3_14);
				}
				if (i > anInt453) {
					SceneTile class30_sub3_15 = planeTiles[i - 1][j];
					if (class30_sub3_15 != null && class30_sub3_15.aBoolean1323)
						aClass19_477.insertHead(class30_sub3_15);
				}
				if (j > anInt454) {
					SceneTile class30_sub3_16 = planeTiles[i][j - 1];
					if (class30_sub3_16 != null && class30_sub3_16.aBoolean1323)
						aClass19_477.insertHead(class30_sub3_16);
				}
			} catch (Exception e) {
				e.printStackTrace();
			}
		} while (true);
	}

	private void method315(SimpleTile class43, int i, int j, int k, int l, int i1, int j1, int k1) {
		int l1;
		int i2 = l1 = (j1 << 7) - anInt455;
		int j2;
		int k2 = j2 = (k1 << 7) - anInt457;
		int l2;
		int i3 = l2 = i2 + 128;
		int j3;
		int k3 = j3 = k2 + 128;
		int l3 = anIntArrayArrayArray440[i][j1][k1] - anInt456;
		int i4 = anIntArrayArrayArray440[i][j1 + 1][k1] - anInt456;
		int j4 = anIntArrayArrayArray440[i][j1 + 1][k1 + 1] - anInt456;
		int k4 = anIntArrayArrayArray440[i][j1][k1 + 1] - anInt456;
		int l4 = k2 * l + i2 * i1 >> 16;
		k2 = k2 * i1 - i2 * l >> 16;
		i2 = l4;
		l4 = l3 * k - k2 * j >> 16;
		k2 = l3 * j + k2 * k >> 16;
		l3 = l4;
		if (k2 < 50) {
			return;
		}
		l4 = j2 * l + i3 * i1 >> 16;
		j2 = j2 * i1 - i3 * l >> 16;
		i3 = l4;
		l4 = i4 * k - j2 * j >> 16;
		j2 = i4 * j + j2 * k >> 16;
		i4 = l4;
		if (j2 < 50) {
			return;
		}
		l4 = k3 * l + l2 * i1 >> 16;
		k3 = k3 * i1 - l2 * l >> 16;
		l2 = l4;
		l4 = j4 * k - k3 * j >> 16;
		k3 = j4 * j + k3 * k >> 16;
		j4 = l4;
		if (k3 < 50) {
			return;
		}
		l4 = j3 * l + l1 * i1 >> 16;
		j3 = j3 * i1 - l1 * l >> 16;
		l1 = l4;
		l4 = k4 * k - j3 * j >> 16;
		j3 = k4 * j + j3 * k >> 16;
		k4 = l4;
		if (j3 < 50) {
			return;
		}
		int i5 = Texture.textureInt1 + i2 * WorldController.fov / k2;
		int j5 = Texture.textureInt2 + l3 * WorldController.fov / k2;
		int k5 = Texture.textureInt1 + i3 * WorldController.fov / j2;
		int l5 = Texture.textureInt2 + i4 * WorldController.fov / j2;
		int i6 = Texture.textureInt1 + l2 * WorldController.fov / k3;
		int j6 = Texture.textureInt2 + j4 * WorldController.fov / k3;
		int k6 = Texture.textureInt1 + l1 * WorldController.fov / j3;
		int l6 = Texture.textureInt2 + k4 * WorldController.fov / j3;
		Texture.anInt1465 = 0;
		if ((i6 - k6) * (l5 - l6) - (j6 - l6) * (k5 - k6) > 0) {
			Texture.aBoolean1462 = i6 < 0 || k6 < 0 || k5 < 0 || i6 > DrawingArea.centerX || k6 > DrawingArea.centerX || k5 > DrawingArea.centerX;
			if (aBoolean467 && method318(anInt468, anInt469, j6, l6, l5, i6, k6, k5)) {
				anInt470 = j1;
				anInt471 = k1;
			}
			if (class43.anInt720 == -1 || class43.anInt720 > 50) {
				if (class43.anInt718 != 0xbc614e) {
					Texture.drawGouraudTriangle(j6, l6, l5, i6, k6, k5, class43.anInt718, class43.anInt719, class43.anInt717, k3, j3, j2);
				}
			} else if (!lowMem) {
				if (class43.aBoolean721)
					Texture
					 .drawTexturedTriangle(j6, l6, l5, i6, k6, k5, class43.anInt718, class43.anInt719, class43.anInt717, i2, i3, l1, l3, i4, k4, k2, j2, j3, class43.anInt720, k3, j3, j2);
				else
					Texture
					 .drawTexturedTriangle(j6, l6, l5, i6, k6, k5, class43.anInt718, class43.anInt719, class43.anInt717, l2, l1, i3, j4, k4, i4, k3, j3, j2, class43.anInt720, k3, j3, j2);
			} else {
				int i7 = anIntArray485[class43.anInt720];
				Texture.drawGouraudTriangle(j6, l6, l5, i6, k6, k5, method317(i7, class43.anInt718), method317(i7, class43.anInt719), method317(i7, class43.anInt717), k3, j3, j2);
			}
		}
		if ((i5 - k5) * (l6 - l5) - (j5 - l5) * (k6 - k5) > 0) {
			Texture.aBoolean1462 = i5 < 0 || k5 < 0 || k6 < 0 || i5 > DrawingArea.centerX || k5 > DrawingArea.centerX || k6 > DrawingArea.centerX;
			if (aBoolean467 && method318(anInt468, anInt469, j5, l5, l6, i5, k5, k6)) {
				anInt470 = j1;
				anInt471 = k1;
			}
			if (class43.anInt720 == -1 || class43.anInt720 > 50) {
				if (class43.anInt716 != 0xbc614e) {
					Texture.drawGouraudTriangle(j5, l5, l6, i5, k5, k6, class43.anInt716, class43.anInt717, class43.anInt719, k2, j2, j3);
				}
			} else {
				if (!lowMem) {
					Texture
					 .drawTexturedTriangle(j5, l5, l6, i5, k5, k6, class43.anInt716, class43.anInt717, class43.anInt719, i2, i3, l1, l3, i4, k4, k2, j2, j3, class43.anInt720, k2, j2, j3);
					return;
				}
				int j7 = anIntArray485[class43.anInt720];
				Texture.drawGouraudTriangle(j5, l5, l6, i5, k5, k6, method317(j7, class43.anInt716), method317(j7, class43.anInt717), method317(j7, class43.anInt719), k2, j2, j3);
			}
		}
	}

	private void method316(int i, int j, int k, ShapedTile class40, int l, int i1, int j1) {
		int k1 = class40.anIntArray673.length;
		for (int l1 = 0; l1 < k1; l1++) {
			int i2 = class40.anIntArray673[l1] - anInt455;
			int k2 = class40.anIntArray674[l1] - anInt456;
			int i3 = class40.anIntArray675[l1] - anInt457;
			int k3 = i3 * k + i2 * j1 >> 16;
			i3 = i3 * j1 - i2 * k >> 16;
			i2 = k3;
			k3 = k2 * l - i3 * j >> 16;
			i3 = k2 * j + i3 * l >> 16;
			k2 = k3;
			if (i3 < 50)
				return;
			if (class40.anIntArray682 != null) {
				ShapedTile.anIntArray690[l1] = i2;
				ShapedTile.anIntArray691[l1] = k2;
				ShapedTile.anIntArray692[l1] = i3;
			}
			ShapedTile.anIntArray688[l1] = Texture.textureInt1 + i2 * WorldController.fov / i3;
			ShapedTile.anIntArray689[l1] = Texture.textureInt2 + k2 * WorldController.fov / i3;
			ShapedTile.depthPoint[l1] = i3;
		}

		Texture.anInt1465 = 0;
		k1 = class40.anIntArray679.length;
		for (int j2 = 0; j2 < k1; j2++) {
			int l2 = class40.anIntArray679[j2];
			int j3 = class40.anIntArray680[j2];
			int l3 = class40.anIntArray681[j2];
			int i4 = ShapedTile.anIntArray688[l2];
			int j4 = ShapedTile.anIntArray688[j3];
			int k4 = ShapedTile.anIntArray688[l3];
			int l4 = ShapedTile.anIntArray689[l2];
			int i5 = ShapedTile.anIntArray689[j3];
			int j5 = ShapedTile.anIntArray689[l3];
			if ((i4 - j4) * (j5 - i5) - (l4 - i5) * (k4 - j4) > 0) {
				Texture.aBoolean1462 = i4 < 0 || j4 < 0 || k4 < 0 || i4 > DrawingArea.centerX || j4 > DrawingArea.centerX || k4 > DrawingArea.centerX;
				if (aBoolean467 && method318(anInt468, anInt469, l4, i5, j5, i4, j4, k4)) {
					anInt470 = i;
					anInt471 = i1;
				}
				if (class40.anIntArray682 == null || class40.anIntArray682[j2] == -1 || class40.anIntArray682[j2] > 50) {
					if (class40.anIntArray676[j2] != 0xbc614e) {
						Texture.drawGouraudTriangle(l4, i5, j5, i4, j4, k4, class40.anIntArray676[j2], class40.anIntArray677[j2], class40.anIntArray678[j2], ShapedTile.depthPoint[l2],
						 ShapedTile.depthPoint[j3], ShapedTile.depthPoint[l3]);
					}
				} else if (!lowMem) {
					if (class40.aBoolean683)
						Texture.drawTexturedTriangle(l4, i5, j5, i4, j4, k4, class40.anIntArray676[j2], class40.anIntArray677[j2], class40.anIntArray678[j2], ShapedTile.anIntArray690[0],
						 ShapedTile.anIntArray690[1], ShapedTile.anIntArray690[3], ShapedTile.anIntArray691[0], ShapedTile.anIntArray691[1], ShapedTile.anIntArray691[3],
						 ShapedTile.anIntArray692[0], ShapedTile.anIntArray692[1], ShapedTile.anIntArray692[3], class40.anIntArray682[j2], ShapedTile.depthPoint[l2], ShapedTile.depthPoint[j3],
						 ShapedTile.depthPoint[l3]);
					else
						Texture.drawTexturedTriangle(l4, i5, j5, i4, j4, k4, class40.anIntArray676[j2], class40.anIntArray677[j2], class40.anIntArray678[j2], ShapedTile.anIntArray690[l2],
						 ShapedTile.anIntArray690[j3], ShapedTile.anIntArray690[l3], ShapedTile.anIntArray691[l2], ShapedTile.anIntArray691[j3], ShapedTile.anIntArray691[l3],
						 ShapedTile.anIntArray692[l2], ShapedTile.anIntArray692[j3], ShapedTile.anIntArray692[l3], class40.anIntArray682[j2], ShapedTile.depthPoint[l2],
						 ShapedTile.depthPoint[j3], ShapedTile.depthPoint[l3]);
				} else {
					int k5 = anIntArray485[class40.anIntArray682[j2]];
					Texture.drawGouraudTriangle(l4, i5, j5, i4, j4, k4, method317(k5, class40.anIntArray676[j2]), method317(k5, class40.anIntArray677[j2]),
					 method317(k5, class40.anIntArray678[j2]), ShapedTile.depthPoint[l2], ShapedTile.depthPoint[j3], ShapedTile.depthPoint[l3]);
				}
			}
		}

	}

	private int method317(int j, int k) {
		k = 127 - k;
		k = (k * (j & 0x7f)) / 160;
		if (k < 2)
			k = 2;
		else if (k > 126)
			k = 126;
		return (j & 0xff80) + k;
	}

	private boolean method318(int i, int j, int k, int l, int i1, int j1, int k1, int l1) {
		if (j < k && j < l && j < i1)
			return false;
		if (j > k && j > l && j > i1)
			return false;
		if (i < j1 && i < k1 && i < l1)
			return false;
		if (i > j1 && i > k1 && i > l1)
			return false;
		int i2 = (j - k) * (k1 - j1) - (i - j1) * (l - k);
		int j2 = (j - i1) * (j1 - l1) - (i - l1) * (k - i1);
		int k2 = (j - l) * (l1 - k1) - (i - k1) * (i1 - l);
		return i2 * k2 > 0 && k2 * j2 > 0;
	}

	private void method319() {
		int j = anIntArray473[anInt447];
		CullingCluster aclass47[] = aCullingClusterArrayArray474[anInt447];
		anInt475 = 0;
		for (int k = 0; k < j; k++) {
			CullingCluster cullingCluster = aclass47[k];
			if (cullingCluster.anInt791 == 1) {
				int l = (cullingCluster.anInt787 - anInt453) + extendedRenderDistance;
				if (l < 0 || l > 50)
					continue;
				int k1 = (cullingCluster.anInt789 - anInt454) + extendedRenderDistance;
				if (k1 < 0)
					k1 = 0;
				int j2 = (cullingCluster.anInt790 - anInt454) + extendedRenderDistance;
				if (j2 > 50)
					j2 = 50;
				boolean flag = false;
				while (k1 <= j2)
					if (aBooleanArrayArray492[l][k1++]) {
						flag = true;
						break;
					}
				if (!flag)
					continue;
				int j3 = anInt455 - cullingCluster.anInt792;
				if (j3 > 32) {
					cullingCluster.anInt798 = 1;
				} else {
					if (j3 >= -32)
						continue;
					cullingCluster.anInt798 = 2;
					j3 = -j3;
				}
				cullingCluster.anInt801 = (cullingCluster.anInt794 - anInt457 << 8) / j3;
				cullingCluster.anInt802 = (cullingCluster.anInt795 - anInt457 << 8) / j3;
				cullingCluster.anInt803 = (cullingCluster.anInt796 - anInt456 << 8) / j3;
				cullingCluster.anInt804 = (cullingCluster.anInt797 - anInt456 << 8) / j3;
				A_CULLING_CLUSTER_ARRAY_476[anInt475++] = cullingCluster;
				continue;
			}
			if (cullingCluster.anInt791 == 2) {
				int i1 = (cullingCluster.anInt789 - anInt454) + extendedRenderDistance;
				if (i1 < 0 || i1 > 50)
					continue;
				int l1 = (cullingCluster.anInt787 - anInt453) + extendedRenderDistance;
				if (l1 < 0)
					l1 = 0;
				int k2 = (cullingCluster.anInt788 - anInt453) + extendedRenderDistance;
				if (k2 > 50)
					k2 = 50;
				boolean flag1 = false;
				while (l1 <= k2)
					if (aBooleanArrayArray492[l1++][i1]) {
						flag1 = true;
						break;
					}
				if (!flag1)
					continue;
				int k3 = anInt457 - cullingCluster.anInt794;
				if (k3 > 32) {
					cullingCluster.anInt798 = 3;
				} else {
					if (k3 >= -32)
						continue;
					cullingCluster.anInt798 = 4;
					k3 = -k3;
				}
				cullingCluster.anInt799 = (cullingCluster.anInt792 - anInt455 << 8) / k3;
				cullingCluster.anInt800 = (cullingCluster.anInt793 - anInt455 << 8) / k3;
				cullingCluster.anInt803 = (cullingCluster.anInt796 - anInt456 << 8) / k3;
				cullingCluster.anInt804 = (cullingCluster.anInt797 - anInt456 << 8) / k3;
				A_CULLING_CLUSTER_ARRAY_476[anInt475++] = cullingCluster;
			} else if (cullingCluster.anInt791 == 4) {
				int j1 = cullingCluster.anInt796 - anInt456;
				if (j1 > 128) {
					int i2 = (cullingCluster.anInt789 - anInt454) + extendedRenderDistance;
					if (i2 < 0)
						i2 = 0;
					int l2 = (cullingCluster.anInt790 - anInt454) + extendedRenderDistance;
					if (l2 > 50)
						l2 = 50;
					if (i2 <= l2) {
						int i3 = (cullingCluster.anInt787 - anInt453) + extendedRenderDistance;
						if (i3 < 0)
							i3 = 0;
						int l3 = (cullingCluster.anInt788 - anInt453) + extendedRenderDistance;
						if (l3 > 50)
							l3 = 50;
						boolean flag2 = false;
						label0:
						for (int i4 = i3; i4 <= l3; i4++) {
							for (int j4 = i2; j4 <= l2; j4++) {
								if (!aBooleanArrayArray492[i4][j4])
									continue;
								flag2 = true;
								break label0;
							}

						}

						if (flag2) {
							cullingCluster.anInt798 = 5;
							cullingCluster.anInt799 = (cullingCluster.anInt792 - anInt455 << 8) / j1;
							cullingCluster.anInt800 = (cullingCluster.anInt793 - anInt455 << 8) / j1;
							cullingCluster.anInt801 = (cullingCluster.anInt794 - anInt457 << 8) / j1;
							cullingCluster.anInt802 = (cullingCluster.anInt795 - anInt457 << 8) / j1;
							A_CULLING_CLUSTER_ARRAY_476[anInt475++] = cullingCluster;
						}
					}
				}
			}
		}

	}

	private boolean method320(int i, int j, int k) {
		int l = anIntArrayArrayArray445[i][j][k];
		if (l == -anInt448)
			return false;
		if (l == anInt448)
			return true;
		int i1 = j << 7;
		int j1 = k << 7;
		if (method324(i1 + 1, anIntArrayArrayArray440[i][j][k], j1 + 1) && method324((i1 + 128) - 1, anIntArrayArrayArray440[i][j + 1][k], j1 + 1) && method324((i1 + 128) - 1,
		 anIntArrayArrayArray440[i][j + 1][k + 1], (j1 + 128) - 1) && method324(i1 + 1, anIntArrayArrayArray440[i][j][k + 1], (j1 + 128) - 1)) {
			anIntArrayArrayArray445[i][j][k] = anInt448;
			return true;
		} else {
			anIntArrayArrayArray445[i][j][k] = -anInt448;
			return false;
		}
	}

	private boolean method321(int i, int j, int k, int l) {
		if (!method320(i, j, k))
			return false;
		int i1 = j << 7;
		int j1 = k << 7;
		int k1 = anIntArrayArrayArray440[i][j][k] - 1;
		int l1 = k1 - 120;
		int i2 = k1 - 230;
		int j2 = k1 - 238;
		if (l < 16) {
			if (l == 1) {
				if (i1 > anInt455) {
					if (!method324(i1, k1, j1))
						return false;
					if (!method324(i1, k1, j1 + 128))
						return false;
				}
				if (i > 0) {
					if (!method324(i1, l1, j1))
						return false;
					if (!method324(i1, l1, j1 + 128))
						return false;
				}
				return method324(i1, i2, j1) && method324(i1, i2, j1 + 128);
			}
			if (l == 2) {
				if (j1 < anInt457) {
					if (!method324(i1, k1, j1 + 128))
						return false;
					if (!method324(i1 + 128, k1, j1 + 128))
						return false;
				}
				if (i > 0) {
					if (!method324(i1, l1, j1 + 128))
						return false;
					if (!method324(i1 + 128, l1, j1 + 128))
						return false;
				}
				return method324(i1, i2, j1 + 128) && method324(i1 + 128, i2, j1 + 128);
			}
			if (l == 4) {
				if (i1 < anInt455) {
					if (!method324(i1 + 128, k1, j1))
						return false;
					if (!method324(i1 + 128, k1, j1 + 128))
						return false;
				}
				if (i > 0) {
					if (!method324(i1 + 128, l1, j1))
						return false;
					if (!method324(i1 + 128, l1, j1 + 128))
						return false;
				}
				return method324(i1 + 128, i2, j1) && method324(i1 + 128, i2, j1 + 128);
			}
			if (l == 8) {
				if (j1 > anInt457) {
					if (!method324(i1, k1, j1))
						return false;
					if (!method324(i1 + 128, k1, j1))
						return false;
				}
				if (i > 0) {
					if (!method324(i1, l1, j1))
						return false;
					if (!method324(i1 + 128, l1, j1))
						return false;
				}
				return method324(i1, i2, j1) && method324(i1 + 128, i2, j1);
			}
		}
		if (!method324(i1 + 64, j2, j1 + 64))
			return false;
		if (l == 16)
			return method324(i1, i2, j1 + 128);
		if (l == 32)
			return method324(i1 + 128, i2, j1 + 128);
		if (l == 64)
			return method324(i1 + 128, i2, j1);
		if (l == 128) {
			return method324(i1, i2, j1);
		} else {
			System.out.println("Warning unsupported wall type");
			return true;
		}
	}

	private boolean method322(int i, int j, int k, int l) {
		if (!method320(i, j, k))
			return false;
		int i1 = j << 7;
		int j1 = k << 7;
		return method324(i1 + 1, anIntArrayArrayArray440[i][j][k] - l, j1 + 1) && method324((i1 + 128) - 1, anIntArrayArrayArray440[i][j + 1][k] - l, j1 + 1) && method324(
		 (i1 + 128) - 1, anIntArrayArrayArray440[i][j + 1][k + 1] - l, (j1 + 128) - 1) && method324(i1 + 1, anIntArrayArrayArray440[i][j][k + 1] - l, (j1 + 128) - 1);
	}

	private boolean method323(int i, int j, int k, int l, int i1, int j1) {
		if (j == k && l == i1) {
			if (!method320(i, j, l))
				return false;
			int k1 = j << 7;
			int i2 = l << 7;
			return method324(k1 + 1, anIntArrayArrayArray440[i][j][l] - j1, i2 + 1) && method324((k1 + 128) - 1, anIntArrayArrayArray440[i][j + 1][l] - j1, i2 + 1) && method324(
			 (k1 + 128) - 1, anIntArrayArrayArray440[i][j + 1][l + 1] - j1, (i2 + 128) - 1) && method324(k1 + 1, anIntArrayArrayArray440[i][j][l + 1] - j1, (i2 + 128) - 1);
		}
		for (int l1 = j; l1 <= k; l1++) {
			for (int j2 = l; j2 <= i1; j2++)
				if (anIntArrayArrayArray445[i][l1][j2] == -anInt448)
					return false;

		}

		int k2 = (j << 7) + 1;
		int l2 = (l << 7) + 2;
		int i3 = anIntArrayArrayArray440[i][j][l] - j1;
		if (!method324(k2, i3, l2))
			return false;
		int j3 = (k << 7) - 1;
		if (!method324(j3, i3, l2))
			return false;
		int k3 = (i1 << 7) - 1;
		return method324(k2, i3, k3) && method324(j3, i3, k3);
	}

	private boolean method324(int i, int j, int k) {
		for (int l = 0; l < anInt475; l++) {
			CullingCluster cullingCluster = A_CULLING_CLUSTER_ARRAY_476[l];
			if (cullingCluster.anInt798 == 1) {
				int i1 = cullingCluster.anInt792 - i;
				if (i1 > 0) {
					int j2 = cullingCluster.anInt794 + (cullingCluster.anInt801 * i1 >> 8);
					int k3 = cullingCluster.anInt795 + (cullingCluster.anInt802 * i1 >> 8);
					int l4 = cullingCluster.anInt796 + (cullingCluster.anInt803 * i1 >> 8);
					int i6 = cullingCluster.anInt797 + (cullingCluster.anInt804 * i1 >> 8);
					if (k >= j2 && k <= k3 && j >= l4 && j <= i6)
						return true;
				}
			} else if (cullingCluster.anInt798 == 2) {
				int j1 = i - cullingCluster.anInt792;
				if (j1 > 0) {
					int k2 = cullingCluster.anInt794 + (cullingCluster.anInt801 * j1 >> 8);
					int l3 = cullingCluster.anInt795 + (cullingCluster.anInt802 * j1 >> 8);
					int i5 = cullingCluster.anInt796 + (cullingCluster.anInt803 * j1 >> 8);
					int j6 = cullingCluster.anInt797 + (cullingCluster.anInt804 * j1 >> 8);
					if (k >= k2 && k <= l3 && j >= i5 && j <= j6)
						return true;
				}
			} else if (cullingCluster.anInt798 == 3) {
				int k1 = cullingCluster.anInt794 - k;
				if (k1 > 0) {
					int l2 = cullingCluster.anInt792 + (cullingCluster.anInt799 * k1 >> 8);
					int i4 = cullingCluster.anInt793 + (cullingCluster.anInt800 * k1 >> 8);
					int j5 = cullingCluster.anInt796 + (cullingCluster.anInt803 * k1 >> 8);
					int k6 = cullingCluster.anInt797 + (cullingCluster.anInt804 * k1 >> 8);
					if (i >= l2 && i <= i4 && j >= j5 && j <= k6)
						return true;
				}
			} else if (cullingCluster.anInt798 == 4) {
				int l1 = k - cullingCluster.anInt794;
				if (l1 > 0) {
					int i3 = cullingCluster.anInt792 + (cullingCluster.anInt799 * l1 >> 8);
					int j4 = cullingCluster.anInt793 + (cullingCluster.anInt800 * l1 >> 8);
					int k5 = cullingCluster.anInt796 + (cullingCluster.anInt803 * l1 >> 8);
					int l6 = cullingCluster.anInt797 + (cullingCluster.anInt804 * l1 >> 8);
					if (i >= i3 && i <= j4 && j >= k5 && j <= l6)
						return true;
				}
			} else if (cullingCluster.anInt798 == 5) {
				int i2 = j - cullingCluster.anInt796;
				if (i2 > 0) {
					int j3 = cullingCluster.anInt792 + (cullingCluster.anInt799 * i2 >> 8);
					int k4 = cullingCluster.anInt793 + (cullingCluster.anInt800 * i2 >> 8);
					int l5 = cullingCluster.anInt794 + (cullingCluster.anInt801 * i2 >> 8);
					int i7 = cullingCluster.anInt795 + (cullingCluster.anInt802 * i2 >> 8);
					if (i >= j3 && i <= k4 && k >= l5 && k <= i7)
						return true;
				}
			}
		}

		return false;
	}
}
