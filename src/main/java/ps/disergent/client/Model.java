package ps.disergent.client;

import java.util.ArrayList;
import java.util.Arrays;

public class Model extends Renderable {
	private static boolean useHighlightFlat() {
	    return Texture.overrideColor != -1;
	}
	private static final int TOTAL_MODELS = 200000;

	public static Model EMPTY_MODEL = new Model(true);

	public static int anInt1620;

	public static boolean aBoolean1684;

	public static int anInt1685;

	public static int anInt1686;

	public static int anInt1687;

	public static int anIntArray1689[] = new int[TOTAL_MODELS];

	public static int anIntArray1688[] = new int[TOTAL_MODELS];

	public static int modelIntArray1[] = Texture.anIntArray1470;

	public static int modelIntArray2[] = Texture.anIntArray1471;

	private static int modelIntArray3[] = Texture.anIntArray1482;

	private static int modelIntArray4[] = Texture.anIntArray1469;

	private static ModelHeader headers[][];

	private static OnDemandFetcherParent aOnDemandFetcherParent_1662;

	private static boolean aBooleanArray1663[] = new boolean[TOTAL_MODELS];

	private static boolean aBooleanArray1664[] = new boolean[TOTAL_MODELS];

	private static int anIntArray1665[] = new int[TOTAL_MODELS];

	private static int anIntArray1666[] = new int[TOTAL_MODELS];

	private static int anIntArray1667[] = new int[TOTAL_MODELS];

	private static int anIntArray1668[] = new int[TOTAL_MODELS];

	private static int anIntArray1669[] = new int[TOTAL_MODELS];

	private static int anIntArray1670[] = new int[TOTAL_MODELS];

	private static int vertexPerspectiveDepth[] = new int[TOTAL_MODELS];

	private static int anIntArray1671[] = new int[TOTAL_MODELS];

	private static int anIntArray1622[] = new int[TOTAL_MODELS];

	private static int anIntArray1623[] = new int[TOTAL_MODELS];

	private static int anIntArray1624[] = new int[TOTAL_MODELS];

	private static int anIntArray1625[] = new int[TOTAL_MODELS];

	private static int anIntArrayArray1672[][] = new int[TOTAL_MODELS][512];

	private static int anIntArray1673[] = new int[12];

	private static int anIntArrayArray1674[][] = new int[12][TOTAL_MODELS];

	private static int anIntArray1675[] = new int[TOTAL_MODELS];

	private static int anIntArray1676[] = new int[TOTAL_MODELS];

	private static int anIntArray1677[] = new int[12];

	private static int anIntArray1678[] = new int[10];

	private static int anIntArray1679[] = new int[10];

	private static int anIntArray1680[] = new int[10];

	private static int centriodX;

	private static int centroidY;

	private static int centroidZ;


	public int vertexCount;

	public int vertexX[];

	public int vertexY[];

	public int vertexZ[];

	public int triangleCount;

	public int triangleA[];

	public int triangleB[];

	public int triangleC[];

	public int anIntArray1634[];

	public int anIntArray1635[];

	public int anIntArray1636[];

	public int faceTypes[];

	public int facePriorities[];

	public int alphas[];

	public int colors[];

	public int modelPriority;

	public int texturedTriangleCount;

	public int anIntArray1643[];

	public int anIntArray1644[];

	public int anIntArray1645[];

	public int anInt1646;

	public int anInt1647;

	public int anInt1648;

	public int anInt1649;

	public int anInt1650;

	public int anInt1651;

	public int anInt1652;

	public int anInt1653;

	public int anInt1654;

	private int vertexSkins[];

	private int skinIds[];

	public int vertexGroups[][];//ARLO
	private int[] pri9Models = {
			130187,130189,130185};
	
	private int[] pri10Models = {
			70390,//battleaxe100019,
			100001,130183,130198,130196,62582,100019,	100017,100021,42790,
			139941,139939,139938,139936,139934,139932,130926,8416,8418,8421,8420,
			42211,42213,42209,70393,70395,70397,70399,70401,70403,70405,70407,70409,70411,70492,70514,70513,70512,70511,70510,70509,70973,70516,70519,70773,70772,70826,70825,70829,70828,70930,70929,8405,8407,8409,12724,13993,3239,3240,12713,12715,12717,12719,12720,12722,12724,12726,12728,12730,12704,12706,12708,12710,12711,12693,12695,12697,12699,12700,12702,12677,12679,12681,12683,12685,12687,12689,12691,12675,12656,12658,12660,12662,12664,12645,12647,12649,12651,3378,8423,8425,8427,8429,8430,70957,13896,8402,8412,8420,42237,70939,70941,70943,37046,37044,42284,42280,42277,42275,42273,42282,70945,70947,70949,70951 };
	public int faceGroups[][];

	public boolean aBoolean1659;

	private boolean aBoolean1618;

	Vertex aVertexArray1660[];

	public int[] texture_coordinates;
	
	public Model(int modelId, int modelLoadIndex) {
		
		byte[] is = headers[modelLoadIndex][modelId].data;
		if (is[is.length - 1] == -1 && is[is.length - 2] == -1)
			read622Model(is, modelId, modelLoadIndex);
		else {
			readOldModel(modelId, modelLoadIndex);
		}

	    if (modelId == 100001) {
	        scaled(87, 121, 140); // smaller than normal
	        method466();       // recalculate bounds
	    }

	    if (modelId == 100007) {
	        scaled(50, 50, 50); // smaller than normal
	        translated(0, -70, 10); // moves model UP
	        // translate(0, -20, 0); // moves DOWN
	        method466();       // recalculate bounds
	    }
		
	for (int id : pri10Models) {
        if (modelId == id) {
        	facePriorities = new int[triangleCount];
            for (int i = 0; i < triangleCount; i++) {
            	facePriorities[i] = 10;
            }
        }
    }
	for (int id : pri9Models) {
        if (modelId == id) {
        	facePriorities = new int[triangleCount];
            for (int i = 0; i < triangleCount; i++) {
            	facePriorities[i] = 11;
            }
        }
    }
	}
	private Model(boolean flag) {
		aBoolean1618 = true;
		aBoolean1659 = false;
		if (!flag)
			aBoolean1618 = !aBoolean1618;
	}

	public Model(int i, Model amodel[]) {
		aBoolean1618 = true;
		aBoolean1659 = false;
		anInt1620++;
		boolean flag = false;
		boolean flag1 = false;
		boolean flag2 = false;
		boolean flag3 = false;
		vertexCount = 0;
		triangleCount = 0;
		texturedTriangleCount = 0;
		modelPriority = -1;
		for (int k = 0; k < i; k++) {
			Model model = amodel[k];
			if (model != null) {
				vertexCount += model.vertexCount;
				triangleCount += model.triangleCount;
				texturedTriangleCount += model.texturedTriangleCount;
				flag |= model.faceTypes != null;
				if (model.facePriorities != null) {
					flag1 = true;
				} else {
					if (modelPriority == -1)
						modelPriority = model.modelPriority;
					if (modelPriority != model.modelPriority)
						flag1 = true;
				}
				flag2 |= model.alphas != null;
				flag3 |= model.skinIds != null;
			}
		}

		vertexX = new int[vertexCount];
		vertexY = new int[vertexCount];
		vertexZ = new int[vertexCount];
		vertexSkins = new int[vertexCount];
		triangleA = new int[triangleCount];
		triangleB = new int[triangleCount];
		triangleC = new int[triangleCount];
		anIntArray1643 = new int[texturedTriangleCount];
		anIntArray1644 = new int[texturedTriangleCount];
		anIntArray1645 = new int[texturedTriangleCount];
		if (flag)
			faceTypes = new int[triangleCount];
		if (flag1)
			facePriorities = new int[triangleCount];
		if (flag2)
			alphas = new int[triangleCount];
		if (flag3)
			skinIds = new int[triangleCount];
		colors = new int[triangleCount];
		vertexCount = 0;
		triangleCount = 0;
		texturedTriangleCount = 0;
		int l = 0;
		for (int i1 = 0; i1 < i; i1++) {
			Model model_1 = amodel[i1];
			if (model_1 != null) {
				for (int j1 = 0; j1 < model_1.triangleCount; j1++) {
					if (flag)
						if (model_1.faceTypes == null) {
							faceTypes[triangleCount] = 0;
						} else {
							int k1 = model_1.faceTypes[j1];
							if ((k1 & 2) == 2)
								k1 += l << 2;
							faceTypes[triangleCount] = k1;
						}
					if (flag1)
						if (model_1.facePriorities == null)
							facePriorities[triangleCount] = model_1.modelPriority;
						else
							facePriorities[triangleCount] = model_1.facePriorities[j1];
					if (flag2)
						if (model_1.alphas == null)
							alphas[triangleCount] = 0;
						else
							alphas[triangleCount] = model_1.alphas[j1];

					if (flag3 && model_1.skinIds != null)
						skinIds[triangleCount] = model_1.skinIds[j1];
					colors[triangleCount] = model_1.colors[j1];
					triangleA[triangleCount] = method465(model_1, model_1.triangleA[j1]);
					triangleB[triangleCount] = method465(model_1, model_1.triangleB[j1]);
					triangleC[triangleCount] = method465(model_1, model_1.triangleC[j1]);
					triangleCount++;
				}

				for (int l1 = 0; l1 < model_1.texturedTriangleCount; l1++) {
					anIntArray1643[texturedTriangleCount] = method465(model_1, model_1.anIntArray1643[l1]);
					anIntArray1644[texturedTriangleCount] = method465(model_1, model_1.anIntArray1644[l1]);
					anIntArray1645[texturedTriangleCount] = method465(model_1, model_1.anIntArray1645[l1]);
					texturedTriangleCount++;
				}

				l += model_1.texturedTriangleCount;
			}
		}

	}

	public Model(Model amodel[]) {
		int i = 2;
		aBoolean1618 = true;
		aBoolean1659 = false;
		anInt1620++;
		boolean flag1 = false;
		boolean flag2 = false;
		boolean flag3 = false;
		boolean flag4 = false;
		vertexCount = 0;
		triangleCount = 0;
		texturedTriangleCount = 0;
		modelPriority = -1;
	
		for (int k = 0; k < i; k++) {
			Model model = amodel[k];
			if (model != null) {
				vertexCount += model.vertexCount;
				triangleCount += model.triangleCount;
				texturedTriangleCount += model.texturedTriangleCount;
				flag1 |= model.faceTypes != null;
				if (model.facePriorities != null) {
					flag2 = true;
				} else {
					if (modelPriority == -1)
						modelPriority = model.modelPriority;
					if (modelPriority != model.modelPriority)
						flag2 = true;
				}
				flag3 |= model.alphas != null;
				flag4 |= model.colors != null;
			}
		}

		vertexX = new int[vertexCount];
		vertexY = new int[vertexCount];
		vertexZ = new int[vertexCount];
		triangleA = new int[triangleCount];
		triangleB = new int[triangleCount];
		triangleC = new int[triangleCount];
		anIntArray1634 = new int[triangleCount];
		anIntArray1635 = new int[triangleCount];
		anIntArray1636 = new int[triangleCount];
		anIntArray1643 = new int[texturedTriangleCount];
		anIntArray1644 = new int[texturedTriangleCount];
		anIntArray1645 = new int[texturedTriangleCount];
		if (flag1)
			faceTypes = new int[triangleCount];
		if (flag2)
			facePriorities = new int[triangleCount];
		if (flag3)
			alphas = new int[triangleCount];
		if (flag4)
			colors = new int[triangleCount];
		vertexCount = 0;
		triangleCount = 0;
		texturedTriangleCount = 0;
		int i1 = 0;
		for (int j1 = 0; j1 < i; j1++) {
			Model model_1 = amodel[j1];
			if (model_1 != null) {
				int k1 = vertexCount;
				for (int l1 = 0; l1 < model_1.vertexCount; l1++) {
					vertexX[vertexCount] = model_1.vertexX[l1];
					vertexY[vertexCount] = model_1.vertexY[l1];
					vertexZ[vertexCount] = model_1.vertexZ[l1];
					vertexCount++;
				}

				for (int i2 = 0; i2 < model_1.triangleCount; i2++) {
					triangleA[triangleCount] = model_1.triangleA[i2] + k1;
					triangleB[triangleCount] = model_1.triangleB[i2] + k1;
					triangleC[triangleCount] = model_1.triangleC[i2] + k1;
					anIntArray1634[triangleCount] = model_1.anIntArray1634[i2];
					anIntArray1635[triangleCount] = model_1.anIntArray1635[i2];
					anIntArray1636[triangleCount] = model_1.anIntArray1636[i2];
					if (flag1)
						if (model_1.faceTypes == null) {
							faceTypes[triangleCount] = 0;
						} else {
							int j2 = model_1.faceTypes[i2];
							if ((j2 & 2) == 2)
								j2 += i1 << 2;
							faceTypes[triangleCount] = j2;
						}
					if (flag2)
						if (model_1.facePriorities == null)
							facePriorities[triangleCount] = model_1.modelPriority;
						else
							facePriorities[triangleCount] = model_1.facePriorities[i2];
					if (flag3)
						if (model_1.alphas == null)
							alphas[triangleCount] = 0;
						else
							alphas[triangleCount] = model_1.alphas[i2];
					if (flag4 && model_1.colors != null)
						colors[triangleCount] = model_1.colors[i2];

					triangleCount++;
				}

				for (int k2 = 0; k2 < model_1.texturedTriangleCount; k2++) {
					anIntArray1643[texturedTriangleCount] = model_1.anIntArray1643[k2] + k1;
					anIntArray1644[texturedTriangleCount] = model_1.anIntArray1644[k2] + k1;
					anIntArray1645[texturedTriangleCount] = model_1.anIntArray1645[k2] + k1;
					texturedTriangleCount++;
				}

				i1 += model_1.texturedTriangleCount;
			}
		}

		method466();
	}

	public Model(boolean flag, boolean flag1, boolean flag2, Model model) {
		aBoolean1618 = true;
		aBoolean1659 = false;
		anInt1620++;
		vertexCount = model.vertexCount;
		triangleCount = model.triangleCount;
		texturedTriangleCount = model.texturedTriangleCount;
		if (flag2) {
			vertexX = model.vertexX;
			vertexY = model.vertexY;
			vertexZ = model.vertexZ;
		} else {
			vertexX = new int[vertexCount];
			vertexY = new int[vertexCount];
			vertexZ = new int[vertexCount];
			for (int j = 0; j < vertexCount; j++) {
				vertexX[j] = model.vertexX[j];
				vertexY[j] = model.vertexY[j];
				vertexZ[j] = model.vertexZ[j];
			}

		}
		if (flag) {
			colors = model.colors;
		} else {
			colors = new int[triangleCount];
			for (int k = 0; k < triangleCount; k++)
				colors[k] = model.colors[k];

		}
		if (flag1) {
			alphas = model.alphas;
		} else {
			alphas = new int[triangleCount];
			if (model.alphas == null) {
				for (int l = 0; l < triangleCount; l++)
					alphas[l] = 0;

			} else {
				for (int i1 = 0; i1 < triangleCount; i1++)
					alphas[i1] = model.alphas[i1];

			}
		}
		vertexSkins = model.vertexSkins;
		skinIds = model.skinIds;
		faceTypes = model.faceTypes;
		triangleA = model.triangleA;
		triangleB = model.triangleB;
		triangleC = model.triangleC;
		facePriorities = model.facePriorities;
		modelPriority = model.modelPriority;
		anIntArray1643 = model.anIntArray1643;
		anIntArray1644 = model.anIntArray1644;
		anIntArray1645 = model.anIntArray1645;
	}

	public Model(boolean flag, boolean flag1, Model model) {
		aBoolean1618 = true;
		aBoolean1659 = false;
		anInt1620++;
		vertexCount = model.vertexCount;
		triangleCount = model.triangleCount;
		texturedTriangleCount = model.texturedTriangleCount;
		if (flag) {
			vertexY = new int[vertexCount];
			for (int j = 0; j < vertexCount; j++)
				vertexY[j] = model.vertexY[j];

		} else {
			vertexY = model.vertexY;
		}
		if (flag1) {
			anIntArray1634 = new int[triangleCount];
			anIntArray1635 = new int[triangleCount];
			anIntArray1636 = new int[triangleCount];
			for (int k = 0; k < triangleCount; k++) {
				anIntArray1634[k] = model.anIntArray1634[k];
				anIntArray1635[k] = model.anIntArray1635[k];
				anIntArray1636[k] = model.anIntArray1636[k];
			}

			faceTypes = new int[triangleCount];
			if (model.faceTypes == null) {
				for (int l = 0; l < triangleCount; l++)
					faceTypes[l] = 0;

			} else {
				for (int i1 = 0; i1 < triangleCount; i1++)
					faceTypes[i1] = model.faceTypes[i1];

			}
			super.vertices = new Vertex[vertexCount];
			for (int j1 = 0; j1 < vertexCount; j1++) {
				Vertex vertex = super.vertices[j1] = new Vertex();
				Vertex vertex_1 = model.vertices[j1];
				vertex.anInt602 = vertex_1.anInt602;
				vertex.anInt603 = vertex_1.anInt603;
				vertex.anInt604 = vertex_1.anInt604;
				vertex.anInt605 = vertex_1.anInt605;
			}

			aVertexArray1660 = model.aVertexArray1660;
		} else {
			anIntArray1634 = model.anIntArray1634;
			anIntArray1635 = model.anIntArray1635;
			anIntArray1636 = model.anIntArray1636;
			faceTypes = model.faceTypes;
		}
		vertexX = model.vertexX;
		vertexZ = model.vertexZ;
		colors = model.colors;
		alphas = model.alphas;
		facePriorities = model.facePriorities;
		modelPriority = model.modelPriority;
		triangleA = model.triangleA;
		triangleB = model.triangleB;
		triangleC = model.triangleC;
		anIntArray1643 = model.anIntArray1643;
		anIntArray1644 = model.anIntArray1644;
		anIntArray1645 = model.anIntArray1645;
		super.modelHeight = model.modelHeight;

		anInt1650 = model.anInt1650;
		anInt1653 = model.anInt1653;
		anInt1652 = model.anInt1652;
		anInt1646 = model.anInt1646;
		anInt1648 = model.anInt1648;
		anInt1649 = model.anInt1649;
		anInt1647 = model.anInt1647;
	}

	public static void nullLoader() {
		headers = null;
		aBooleanArray1663 = null;
		aBooleanArray1664 = null;
		anIntArray1666 = null;
		anIntArray1667 = null;
		anIntArray1668 = null;
		anIntArray1669 = null;
		anIntArray1670 = null;
		anIntArray1671 = null;
		anIntArrayArray1672 = null;
		anIntArray1673 = null;
		anIntArrayArray1674 = null;
		anIntArray1675 = null;
		anIntArray1676 = null;
		anIntArray1677 = null;
		modelIntArray1 = null;
		modelIntArray2 = null;
		modelIntArray3 = null;
		modelIntArray4 = null;
	}

	public static void method460(byte[] data, int id, int modelLoadIndex) {
		if (data == null) {
			ModelHeader header = headers[modelLoadIndex][id] = new ModelHeader();
			header.vertexCount = 0;
			header.triangleCount = 0;
			header.texturedTriangleCount = 0;
			return;
		}

		Stream stream = new Stream(data);
		stream.position = data.length - 18;

		ModelHeader header = headers[modelLoadIndex][id] = new ModelHeader();
		header.data = data;

		header.vertexCount = stream.readUShort();
		header.triangleCount = stream.readUShort();
		header.texturedTriangleCount = stream.readUnsignedByte();

		int faceTypes = stream.readUnsignedByte();
		int priority = stream.readUnsignedByte();
		int alphas = stream.readUnsignedByte();
		int skins = stream.readUnsignedByte();
		int texture = stream.readUnsignedByte();
		int vertexSkins = stream.readUShort();
		int i2 = stream.readUShort();
		int j2 = stream.readUShort();
		int k2 = stream.readUShort();

		int l2 = 0;

		header.anInt372 = l2;
		l2 += header.vertexCount;

		header.anInt378 = l2;
		l2 += header.triangleCount;

		header.facePriorities = l2;

		if (priority == 255)
			l2 += header.triangleCount;
		else
			header.facePriorities = -priority - 1;

		header.skins = l2;

		if (skins == 1)
			l2 += header.triangleCount;
		else
			header.skins = -1;

		header.faceTypes = l2;

		if (faceTypes == 1)
			l2 += header.triangleCount;
		else
			header.faceTypes = -1;

		header.vertexSkins = l2;

		if (texture == 1)
			l2 += header.vertexCount;
		else
			header.vertexSkins = -1;

		header.alphas = l2;

		if (alphas == 1)
			l2 += header.triangleCount;
		else
			header.alphas = -1;

		header.anInt377 = l2;
		l2 += k2;
		header.anInt379 = l2;
		l2 += header.triangleCount * 2;
		header.anInt384 = l2;
		l2 += header.texturedTriangleCount * 6;
		header.anInt373 = l2;
		l2 += vertexSkins;
		header.anInt374 = l2;
		l2 += i2;
		header.anInt375 = l2;
		l2 += j2;
	}

	public static void method459(int i, OnDemandFetcherParent onDemandFetcherParent) {
		headers = new ModelHeader[3][];
		headers[0] = new ModelHeader[200_000];
		headers[1] = new ModelHeader[200_000];
		headers[2] = new ModelHeader[200_000];
		aOnDemandFetcherParent_1662 = onDemandFetcherParent;
	}

	public static void method461(int j) {
		headers[j] = null;
	}

	public static Model getModel(int j, int cacheIndex, int modelLoadIndex) {
		if (headers == null)
			return null;
		ModelHeader class21 = headers[modelLoadIndex][j];
		if (class21 == null) {
			aOnDemandFetcherParent_1662.method548(j, cacheIndex);
			return null;
		} else {
			return new Model(j, modelLoadIndex);
		}
	}
	


	public static Model getModel(int j) {
		if (headers == null)
			return null;
		ModelHeader class21 = headers[0][j];
		if (class21 == null) {
			aOnDemandFetcherParent_1662.method548(j, 0);
			return null;
		} else {
			return new Model(j, 0);
		}
	}

	public static boolean loaded(int i, int cacheIndex, int modelLoadIndex) {
		if (headers == null)
			return false;

		ModelHeader class21 = headers[modelLoadIndex][i];
		if (class21 == null) {
			aOnDemandFetcherParent_1662.method548(i, cacheIndex);
			return false;
		} else {
			return true;
		}
	}

	public static final int method481(int i, int j, int k) {
		if (i == 65535)
			return 0;
		if ((k & 2) == 2) {
			if (j < 0)
				j = 0;
			else if (j > 127)
				j = 127;
			j = 127 - j;
			return j;
		}

		j = j * (i & 0x7f) >> 7;
		if (j < 2)
			j = 2;
		else if (j > 126)
			j = 126;
		return (i & 0xff80) + j;
	}

	public void convertTexturesTo317(short[] textureIds, int[] texa, int[] texb, int[] texc, boolean osrs, byte[] texture_coordinates) {
		int set = 0;
		int set2 = 0;
		int max = osrs ? Texture.textureAmount : 50;
		if (Client.instance.debug) {
			System.out.printf("Texture ids: %s osrs model: %s", Arrays.toString(textureIds), osrs);
		}
		if (textureIds != null) {
			anIntArray1643 = new int[triangleCount];
			anIntArray1644 = new int[triangleCount];
			anIntArray1645 = new int[triangleCount];

			for (int i = 0; i < triangleCount; i++) {
				if (textureIds[i] == -1 && faceTypes[i] == 2) {
					faceTypes[i] = 0;
				}
				if (textureIds[i] >= max || textureIds[i] < 0 || textureIds[i] == 39) {
					faceTypes[i] = 0;
					continue;
				}
				faceTypes[i] = 2 + set2;
				set2 += 4;
				int a = triangleA[i];
				int b = triangleB[i];
				int c = triangleC[i];
				colors[i] = textureIds[i];

				int texture_type = -1;
				if (texture_coordinates != null) {
					texture_type = texture_coordinates[i] & 0xff;
					if (texture_type != 0xff)
						if (texa[texture_type] >= anIntArray1669.length || texb[texture_type] >= anIntArray1668.length || texc[texture_type] >= anIntArray1670.length) {
							texture_type = -1;
					}
				}
				if (texture_type == 0xff) {
					texture_type = -1;
				}

				anIntArray1643[set] = texture_type == -1 ? a : texa[texture_type];
				anIntArray1644[set] = texture_type == -1 ? b : texb[texture_type];
				anIntArray1645[set++] = texture_type == -1 ? c : texc[texture_type];

			}
			texturedTriangleCount = set;
		}
	}

	public void read525Model(byte abyte0[], int modelID, int modelLoadIndex) {
		Stream nc1 = new Stream(abyte0);
		Stream nc2 = new Stream(abyte0);
		Stream nc3 = new Stream(abyte0);
		Stream nc4 = new Stream(abyte0);
		Stream nc5 = new Stream(abyte0);
		Stream nc6 = new Stream(abyte0);
		Stream nc7 = new Stream(abyte0);
		nc1.position = abyte0.length - 23;
		int numVertices = nc1.readUShort();
		int numTriangles = nc1.readUShort();
		int numTexTriangles = nc1.readUnsignedByte();
		ModelHeader ModelDef_1 = headers[modelLoadIndex][modelID] = new ModelHeader();
		ModelDef_1.data = abyte0;
		ModelDef_1.vertexCount = numVertices;
		ModelDef_1.triangleCount = numTriangles;
		ModelDef_1.texturedTriangleCount = numTexTriangles;
		int l1 = nc1.readUnsignedByte();
		boolean bool = (0x1 & l1 ^ 0xffffffff) == -2;
		int i2 = nc1.readUnsignedByte();
		int j2 = nc1.readUnsignedByte();
		int k2 = nc1.readUnsignedByte();
		int l2 = nc1.readUnsignedByte();
		int i3 = nc1.readUnsignedByte();
		int j3 = nc1.readUShort();
		int k3 = nc1.readUShort();
		int l3 = nc1.readUShort();
		int i4 = nc1.readUShort();
		int j4 = nc1.readUShort();
		int k4 = 0;
		int l4 = 0;
		int i5 = 0;
		byte[] x = null;
		byte[] O = null;
		byte[] J = null;
		byte[] F = null;
		byte[] cb = null;
		byte[] gb = null;
		byte[] lb = null;
		int[] kb = null;
		int[] y = null;
		int[] N = null;
		short[] D = null;
		int[] triangleColours2 = new int[numTriangles];
		if (numTexTriangles > 0) {
			O = new byte[numTexTriangles];
			nc1.position = 0;
			for (int j5 = 0; j5 < numTexTriangles; j5++) {
				byte byte0 = O[j5] = nc1.readSignedByte();
				if (byte0 == 0)
					k4++;
				if (byte0 >= 1 && byte0 <= 3)
					l4++;
				if (byte0 == 2)
					i5++;
			}
		}
		int k5 = numTexTriangles;
		int l5 = k5;
		k5 += numVertices;
		int i6 = k5;
		if (l1 == 1)
			k5 += numTriangles;
		int j6 = k5;
		k5 += numTriangles;
		int k6 = k5;
		if (i2 == 255)
			k5 += numTriangles;
		int l6 = k5;
		if (k2 == 1)
			k5 += numTriangles;
		int i7 = k5;
		if (i3 == 1)
			k5 += numVertices;
		int j7 = k5;
		if (j2 == 1)
			k5 += numTriangles;
		int k7 = k5;
		k5 += i4;
		int l7 = k5;
		if (l2 == 1)
			k5 += numTriangles * 2;
		int i8 = k5;
		k5 += j4;
		int j8 = k5;
		k5 += numTriangles * 2;
		int k8 = k5;
		k5 += j3;
		int l8 = k5;
		k5 += k3;
		int i9 = k5;
		k5 += l3;
		int j9 = k5;
		k5 += k4 * 6;
		int k9 = k5;
		k5 += l4 * 6;
		int l9 = k5;
		k5 += l4 * 6;
		int i10 = k5;
		k5 += l4;
		int j10 = k5;
		k5 += l4;
		int k10 = k5;
		k5 += l4 + i5 * 2;
		int[] vertexX = new int[numVertices];
		int[] vertexY = new int[numVertices];
		int[] vertexZ = new int[numVertices];
		int[] facePoint1 = new int[numTriangles];
		int[] facePoint2 = new int[numTriangles];
		int[] facePoint3 = new int[numTriangles];
		vertexSkins = new int[numVertices];
		faceTypes = new int[numTriangles];
		facePriorities = new int[numTriangles];
		alphas = new int[numTriangles];
		skinIds = new int[numTriangles];
		if (i3 == 1)
			vertexSkins = new int[numVertices];
		if (bool)
			faceTypes = new int[numTriangles];
		if (i2 == 255)
			facePriorities = new int[numTriangles];
		if (j2 == 1)
			alphas = new int[numTriangles];
		if (k2 == 1)
			skinIds = new int[numTriangles];
		if (l2 == 1)
			D = new short[numTriangles];
		if (l2 == 1 && numTexTriangles > 0)
			x = new byte[numTriangles];
		int[] texTrianglesPoint1 = null;
		int[] texTrianglesPoint2 = null;
		int[] texTrianglesPoint3 = null;
		if (numTexTriangles > 0) {
			texTrianglesPoint1 = new int[numTexTriangles];
			texTrianglesPoint2 = new int[numTexTriangles];
			texTrianglesPoint3 = new int[numTexTriangles];
			if (l4 > 0) {
				kb = new int[l4];
				N = new int[l4];
				y = new int[l4];
				gb = new byte[l4];
				lb = new byte[l4];
				F = new byte[l4];
			}
			if (i5 > 0) {
				cb = new byte[i5];
				J = new byte[i5];
			}
		}
		nc1.position = l5;
		nc2.position = k8;
		nc3.position = l8;
		nc4.position = i9;
		nc5.position = i7;
		int l10 = 0;
		int i11 = 0;
		int j11 = 0;
		for (int k11 = 0; k11 < numVertices; k11++) {
			int l11 = nc1.readUnsignedByte();
			int j12 = 0;
			if ((l11 & 1) != 0)
				j12 = nc2.method421();
			int l12 = 0;
			if ((l11 & 2) != 0)
				l12 = nc3.method421();
			int j13 = 0;
			if ((l11 & 4) != 0)
				j13 = nc4.method421();
			vertexX[k11] = l10 + j12;
			vertexY[k11] = i11 + l12;
			vertexZ[k11] = j11 + j13;
			l10 = vertexX[k11];
			i11 = vertexY[k11];
			j11 = vertexZ[k11];
			if (vertexSkins != null)
				vertexSkins[k11] = nc5.readUnsignedByte();
		}
		nc1.position = j8;
		nc2.position = i6;
		nc3.position = k6;
		nc4.position = j7;
		nc5.position = l6;
		nc6.position = l7;
		nc7.position = i8;
		for (int i12 = 0; i12 < numTriangles; i12++) {
			triangleColours2[i12] = nc1.readUShort();
			if (l1 == 1) {
				faceTypes[i12] = nc2.readSignedByte();
				if (faceTypes[i12] == 2)
					triangleColours2[i12] = 65535;
				faceTypes[i12] = 0;
			}
			if (i2 == 255) {
				facePriorities[i12] = nc3.readSignedByte();
			}
			if (j2 == 1) {
				alphas[i12] = nc4.readSignedByte();
				if (alphas[i12] < 0)
					alphas[i12] = (256 + alphas[i12]);
			}
			if (k2 == 1)
				skinIds[i12] = nc5.readUnsignedByte();
			if (l2 == 1)
				D[i12] = (short) (nc6.readUShort() - 1);
			if (x != null)
				if (D[i12] != -1)
					x[i12] = (byte) (nc7.readUnsignedByte() - 1);
				else
					x[i12] = -1;
		}

		nc1.position = k7;
		nc2.position = j6;
		int k12 = 0;
		int i13 = 0;
		int k13 = 0;
		int l13 = 0;
		for (int i14 = 0; i14 < numTriangles; i14++) {
			int j14 = nc2.readUnsignedByte();
			if (j14 == 1) {
				k12 = nc1.method421() + l13;
				l13 = k12;
				i13 = nc1.method421() + l13;
				l13 = i13;
				k13 = nc1.method421() + l13;
				l13 = k13;
				facePoint1[i14] = k12;
				facePoint2[i14] = i13;
				facePoint3[i14] = k13;
			}
			if (j14 == 2) {
				i13 = k13;
				k13 = nc1.method421() + l13;
				l13 = k13;
				facePoint1[i14] = k12;
				facePoint2[i14] = i13;
				facePoint3[i14] = k13;
			}
			if (j14 == 3) {
				k12 = k13;
				k13 = nc1.method421() + l13;
				l13 = k13;
				facePoint1[i14] = k12;
				facePoint2[i14] = i13;
				facePoint3[i14] = k13;
			}
			if (j14 == 4) {
				int l14 = k12;
				k12 = i13;
				i13 = l14;
				k13 = nc1.method421() + l13;
				l13 = k13;
				facePoint1[i14] = k12;
				facePoint2[i14] = i13;
				facePoint3[i14] = k13;
			}
		}
		nc1.position = j9;
		nc2.position = k9;
		nc3.position = l9;
		nc4.position = i10;
		nc5.position = j10;
		nc6.position = k10;
		for (int k14 = 0; k14 < numTexTriangles; k14++) {
			int i15 = O[k14] & 0xff;
			if (i15 == 0) {
				texTrianglesPoint1[k14] = nc1.readUShort();
				texTrianglesPoint2[k14] = nc1.readUShort();
				texTrianglesPoint3[k14] = nc1.readUShort();
			}
			if (i15 == 1) {
				texTrianglesPoint1[k14] = nc2.readUShort();
				texTrianglesPoint2[k14] = nc2.readUShort();
				texTrianglesPoint3[k14] = nc2.readUShort();
				kb[k14] = nc3.readUShort();
				N[k14] = nc3.readUShort();
				y[k14] = nc3.readUShort();
				gb[k14] = nc4.readSignedByte();
				lb[k14] = nc5.readSignedByte();
				F[k14] = nc6.readSignedByte();
			}
			if (i15 == 2) {
				texTrianglesPoint1[k14] = nc2.readUShort();
				texTrianglesPoint2[k14] = nc2.readUShort();
				texTrianglesPoint3[k14] = nc2.readUShort();
				kb[k14] = nc3.readUShort();
				N[k14] = nc3.readUShort();
				y[k14] = nc3.readUShort();
				gb[k14] = nc4.readSignedByte();
				lb[k14] = nc5.readSignedByte();
				F[k14] = nc6.readSignedByte();
				cb[k14] = nc6.readSignedByte();
				J[k14] = nc6.readSignedByte();
			}
			if (i15 == 3) {
				texTrianglesPoint1[k14] = nc2.readUShort();
				texTrianglesPoint2[k14] = nc2.readUShort();
				texTrianglesPoint3[k14] = nc2.readUShort();
				kb[k14] = nc3.readUShort();
				N[k14] = nc3.readUShort();
				y[k14] = nc3.readUShort();
				gb[k14] = nc4.readSignedByte();
				lb[k14] = nc5.readSignedByte();
				F[k14] = nc6.readSignedByte();
			}
		}
		if (i2 != 255) {
			for (int i12 = 0; i12 < numTriangles; i12++)
				facePriorities[i12] = i2;
		}
		colors = triangleColours2;
		vertexCount = numVertices;
		triangleCount = numTriangles;
		this.vertexX = vertexX;
		this.vertexY = vertexY;
		this.vertexZ = vertexZ;
		triangleA = facePoint1;
		triangleB = facePoint2;
		triangleC = facePoint3;

		for (int k = 0; k < triangleCount; k++) {
			if (colors != null && alphas != null)
				if (colors[k] == 65535 // Most triangles
						// || colors[k] == 4// black triangles
						 || colors[k] == 16705) { // Nezzy Green
					// Triangles//GWD
					// White Triangles
					alphas[k] = 255;
				}
		}
		filterTriangles();
		fixFlatFloorFlicker();
		convertTexturesTo317(D, texTrianglesPoint1, texTrianglesPoint2, texTrianglesPoint3, modelLoadIndex == 2, x);
	}

	public void scale2(int i) {
		for (int i1 = 0; i1 < vertexCount; i1++) {
			vertexX[i1] = vertexX[i1] / i;
			vertexY[i1] = vertexY[i1] / i;
			vertexZ[i1] = vertexZ[i1] / i;
		}
	}
	private void fixFlatFloorFlicker() {
		if (vertexY == null || triangleA == null || triangleB == null || triangleC == null) {
			return;
		}

		boolean[] movedVertex = new boolean[vertexCount];

		for (int i = 0; i < triangleCount; i++) {
			int a = triangleA[i];
			int b = triangleB[i];
			int c = triangleC[i];

			if (a < 0 || b < 0 || c < 0 || a >= vertexCount || b >= vertexCount || c >= vertexCount) {
				continue;
			}

			// Only touch perfectly flat faces.
			if (vertexY[a] == vertexY[b] && vertexY[b] == vertexY[c]) {

				if (!movedVertex[a]) {
					vertexY[a] -= 2;
					movedVertex[a] = true;
				}

				if (!movedVertex[b]) {
					vertexY[b] -= 2;
					movedVertex[b] = true;
				}

				if (!movedVertex[c]) {
					vertexY[c] -= 2;
					movedVertex[c] = true;
				}
			}
		}
	}
	public void read622Model(byte abyte0[], int modelID, int modelLoadIndex) {
		Stream nc1 = new Stream(abyte0);
		Stream nc2 = new Stream(abyte0);
		Stream nc3 = new Stream(abyte0);
		Stream nc4 = new Stream(abyte0);
		Stream nc5 = new Stream(abyte0);
		Stream nc6 = new Stream(abyte0);
		Stream nc7 = new Stream(abyte0);
		nc1.position = abyte0.length - 23;
		int numVertices = nc1.readUShort();
		int numTriangles = nc1.readUShort();
		int numTexTriangles = nc1.readUnsignedByte();
		ModelHeader ModelDef_1 = headers[modelLoadIndex][modelID] = new ModelHeader();
		ModelDef_1.data = abyte0;
		ModelDef_1.vertexCount = numVertices;
		ModelDef_1.triangleCount = numTriangles;
		ModelDef_1.texturedTriangleCount = numTexTriangles;
		int l1 = nc1.readUnsignedByte();
		boolean bool = (0x1 & l1 ^ 0xffffffff) == -2;
		boolean bool_78_ = (l1 & 0x2 ^ 0xffffffff) == -3;
		boolean bool_25_ = (0x4 & l1) == 4;
		boolean bool_26_ = (0x8 & l1) == 8;
		if (!bool_26_) {
			read525Model(abyte0, modelID, modelLoadIndex);
			return;
		}
		int newformat = 0;
		if (bool_26_) {
			nc1.position -= 7;
			newformat = nc1.readUnsignedByte();
			nc1.position += 6;
		}
		int i2 = nc1.readUnsignedByte();
		int j2 = nc1.readUnsignedByte();
		int k2 = nc1.readUnsignedByte();
		int l2 = nc1.readUnsignedByte();
		int i3 = nc1.readUnsignedByte();
		int j3 = nc1.readUShort();
		int k3 = nc1.readUShort();
		int l3 = nc1.readUShort();
		int i4 = nc1.readUShort();
		int j4 = nc1.readUShort();
		int k4 = 0;
		int l4 = 0;
		int i5 = 0;
		int v = 0;
		int hb = 0;
		int P = 0;
		byte G = 0;
		byte[] x = null;
		byte[] O = null;
		byte[] J = null;
		byte[] F = null;
		byte[] cb = null;
		byte[] gb = null;
		byte[] lb = null;
		int[] ab = null;
		int[] kb = null;
		int[] y = null;
		int[] N = null;
		short[] D = null;
		int[] triangleColours2 = new int[numTriangles];
		if (numTexTriangles > 0) {
			O = new byte[numTexTriangles];
			nc1.position = 0;
			for (int j5 = 0; j5 < numTexTriangles; j5++) {
				byte byte0 = O[j5] = nc1.readSignedByte();
				if (byte0 == 0)
					k4++;
				if (byte0 >= 1 && byte0 <= 3)
					l4++;
				if (byte0 == 2)
					i5++;
			}
		}
		int k5 = numTexTriangles;
		int l5 = k5;
		k5 += numVertices;
		int i6 = k5;
		if (bool)
			k5 += numTriangles;
		if (l1 == 1)
			k5 += numTriangles;
		int j6 = k5;
		k5 += numTriangles;
		int k6 = k5;
		if (i2 == 255)
			k5 += numTriangles;
		int l6 = k5;
		if (k2 == 1)
			k5 += numTriangles;
		int i7 = k5;
		if (i3 == 1)
			k5 += numVertices;
		int j7 = k5;
		if (j2 == 1)
			k5 += numTriangles;
		int k7 = k5;
		k5 += i4;
		int l7 = k5;
		if (l2 == 1)
			k5 += numTriangles * 2;
		int i8 = k5;
		k5 += j4;
		int j8 = k5;
		k5 += numTriangles * 2;
		int k8 = k5;
		k5 += j3;
		int l8 = k5;
		k5 += k3;
		int i9 = k5;
		k5 += l3;
		int j9 = k5;
		k5 += k4 * 6;
		int k9 = k5;
		k5 += l4 * 6;
		int i_59_ = 6;
		if (newformat != 14) {
			if (newformat >= 15)
				i_59_ = 9;
		} else
			i_59_ = 7;
		int l9 = k5;
		k5 += i_59_ * l4;
		int i10 = k5;
		k5 += l4;
		int j10 = k5;
		k5 += l4;
		int k10 = k5;
		k5 += l4 + i5 * 2;
		v = numVertices;
		hb = numTriangles;
		P = numTexTriangles;
		int[] vertexX = new int[numVertices];
		int[] vertexY = new int[numVertices];
		int[] vertexZ = new int[numVertices];
		int[] facePoint1 = new int[numTriangles];
		int[] facePoint2 = new int[numTriangles];
		int[] facePoint3 = new int[numTriangles];
		vertexSkins = new int[numVertices];
		faceTypes = new int[numTriangles];
		facePriorities = new int[numTriangles];
		alphas = new int[numTriangles];
		skinIds = new int[numTriangles];
		if (i3 == 1)
			vertexSkins = new int[numVertices];
		if (bool)
			faceTypes = new int[numTriangles];
		if (i2 == 255)
			facePriorities = new int[numTriangles];
		else
			G = (byte) i2;
		if (j2 == 1)
			alphas = new int[numTriangles];
		if (k2 == 1)
			skinIds = new int[numTriangles];
		if (l2 == 1)
			D = new short[numTriangles];
		if (l2 == 1 && numTexTriangles > 0)
			x = new byte[numTriangles];
		triangleColours2 = new int[numTriangles];
		int i_115_ = k5;
		int[] texTrianglesPoint1 = null;
		int[] texTrianglesPoint2 = null;
		int[] texTrianglesPoint3 = null;
		if (numTexTriangles > 0) {
			texTrianglesPoint1 = new int[numTexTriangles];
			texTrianglesPoint2 = new int[numTexTriangles];
			texTrianglesPoint3 = new int[numTexTriangles];
			if (l4 > 0) {
				kb = new int[l4];
				N = new int[l4];
				y = new int[l4];
				gb = new byte[l4];
				lb = new byte[l4];
				F = new byte[l4];
			}
			if (i5 > 0) {
				cb = new byte[i5];
				J = new byte[i5];
			}
		}
		nc1.position = l5;
		nc2.position = k8;
		nc3.position = l8;
		nc4.position = i9;
		nc5.position = i7;
		int l10 = 0;
		int i11 = 0;
		int j11 = 0;
		for (int k11 = 0; k11 < numVertices; k11++) {
			int l11 = nc1.readUnsignedByte();
			int j12 = 0;
			if ((l11 & 1) != 0)
				j12 = nc2.method421();
			int l12 = 0;
			if ((l11 & 2) != 0)
				l12 = nc3.method421();
			int j13 = 0;
			if ((l11 & 4) != 0)
				j13 = nc4.method421();
			vertexX[k11] = l10 + j12;
			vertexY[k11] = i11 + l12;
			vertexZ[k11] = j11 + j13;
			l10 = vertexX[k11];
			i11 = vertexY[k11];
			j11 = vertexZ[k11];
			if (vertexSkins != null)
				vertexSkins[k11] = nc5.readUnsignedByte();
		}
		nc1.position = j8;
		nc2.position = i6;
		nc3.position = k6;
		nc4.position = j7;
		nc5.position = l6;
		nc6.position = l7;
		nc7.position = i8;
		for (int i12 = 0; i12 < numTriangles; i12++) {
			triangleColours2[i12] = nc1.readUShort();
			if (l1 == 1) {
				faceTypes[i12] = nc2.readSignedByte();
				if (faceTypes[i12] == 2)
					triangleColours2[i12] = 65535;
				faceTypes[i12] = 0;
			}
			if (i2 == 255) {
				facePriorities[i12] = nc3.readSignedByte();
			}
			if (j2 == 1) {
				alphas[i12] = nc4.readSignedByte();
				if (alphas[i12] < 0)
					alphas[i12] = (256 + alphas[i12]);
			}
			if (k2 == 1)
				skinIds[i12] = nc5.readUnsignedByte();
			if (l2 == 1)
				D[i12] = (short) (nc6.readUShort() - 1);
			if (x != null)
				if (D[i12] != -1)
					x[i12] = (byte) (nc7.readUnsignedByte() - 1);
				else
					x[i12] = -1;
		}
		nc1.position = k7;
		nc2.position = j6;
		int k12 = 0;
		int i13 = 0;
		int k13 = 0;
		int l13 = 0;
		for (int i14 = 0; i14 < numTriangles; i14++) {
			int j14 = nc2.readUnsignedByte();
			if (j14 == 1) {
				k12 = nc1.method421() + l13;
				l13 = k12;
				i13 = nc1.method421() + l13;
				l13 = i13;
				k13 = nc1.method421() + l13;
				l13 = k13;
				facePoint1[i14] = k12;
				facePoint2[i14] = i13;
				facePoint3[i14] = k13;
			}
			if (j14 == 2) {
				i13 = k13;
				k13 = nc1.method421() + l13;
				l13 = k13;
				facePoint1[i14] = k12;
				facePoint2[i14] = i13;
				facePoint3[i14] = k13;
			}
			if (j14 == 3) {
				k12 = k13;
				k13 = nc1.method421() + l13;
				l13 = k13;
				facePoint1[i14] = k12;
				facePoint2[i14] = i13;
				facePoint3[i14] = k13;
			}
			if (j14 == 4) {
				int l14 = k12;
				k12 = i13;
				i13 = l14;
				k13 = nc1.method421() + l13;
				l13 = k13;
				facePoint1[i14] = k12;
				facePoint2[i14] = i13;
				facePoint3[i14] = k13;
			}
		}
		nc1.position = j9;
		nc2.position = k9;
		nc3.position = l9;
		nc4.position = i10;
		nc5.position = j10;
		nc6.position = k10;
		for (int k14 = 0; k14 < numTexTriangles; k14++) {
			int i15 = O[k14] & 0xff;
			if (i15 == 0) {
				texTrianglesPoint1[k14] = nc1.readUShort();
				texTrianglesPoint2[k14] = nc1.readUShort();
				texTrianglesPoint3[k14] = nc1.readUShort();
			}
			if (i15 == 1) {
				texTrianglesPoint1[k14] = nc2.readUShort();
				texTrianglesPoint2[k14] = nc2.readUShort();
				texTrianglesPoint3[k14] = nc2.readUShort();
				if (newformat < 15) {
					kb[k14] = nc3.readUShort();
					if (newformat >= 14)
						N[k14] = nc3.v(-1);
					else
						N[k14] = nc3.readUShort();
					y[k14] = nc3.readUShort();
				} else {
					kb[k14] = nc3.v(-1);
					N[k14] = nc3.v(-1);
					y[k14] = nc3.v(-1);
				}
				gb[k14] = nc4.readSignedByte();
				lb[k14] = nc5.readSignedByte();
				F[k14] = nc6.readSignedByte();
			}
			if (i15 == 2) {
				texTrianglesPoint1[k14] = nc2.readUShort();
				texTrianglesPoint2[k14] = nc2.readUShort();
				texTrianglesPoint3[k14] = nc2.readUShort();
				if (newformat >= 15) {
					kb[k14] = nc3.v(-1);
					N[k14] = nc3.v(-1);
					y[k14] = nc3.v(-1);
				} else {
					kb[k14] = nc3.readUShort();
					if (newformat < 14)
						N[k14] = nc3.readUShort();
					else
						N[k14] = nc3.v(-1);
					y[k14] = nc3.readUShort();
				}
				gb[k14] = nc4.readSignedByte();
				lb[k14] = nc5.readSignedByte();
				F[k14] = nc6.readSignedByte();
				cb[k14] = nc6.readSignedByte();
				J[k14] = nc6.readSignedByte();
			}
			if (i15 == 3) {
				texTrianglesPoint1[k14] = nc2.readUShort();
				texTrianglesPoint2[k14] = nc2.readUShort();
				texTrianglesPoint3[k14] = nc2.readUShort();
				if (newformat < 15) {
					kb[k14] = nc3.readUShort();
					if (newformat < 14)
						N[k14] = nc3.readUShort();
					else
						N[k14] = nc3.v(-1);
					y[k14] = nc3.readUShort();
				} else {
					kb[k14] = nc3.v(-1);
					N[k14] = nc3.v(-1);
					y[k14] = nc3.v(-1);
				}
				gb[k14] = nc4.readSignedByte();
				lb[k14] = nc5.readSignedByte();
				F[k14] = nc6.readSignedByte();
			}
		}
		if (i2 != 255) {
			for (int i12 = 0; i12 < numTriangles; i12++)
				facePriorities[i12] = i2;
		}
		colors = triangleColours2;
		vertexCount = numVertices;
		triangleCount = numTriangles;
		this.vertexX = vertexX;
		this.vertexY = vertexY;
		this.vertexZ = vertexZ;
		triangleA = facePoint1;
		triangleB = facePoint2;
		triangleC = facePoint3;

		scale2(4);// 2 is too big -- 3 is almost right

		if (facePriorities != null) {
			for (int j = 0; j < facePriorities.length; j++)
				facePriorities[j] = 10;
		}

		for (int k = 0; k < triangleCount; k++) {
			if (colors != null && alphas != null)
				if (colors[k] == 65535 // Most triangles
						 || colors[k] == 16705) { // Nezzy Green
					// Triangles//GWD
					// White Triangles
					alphas[k] = 255;
				}
		}
		filterTriangles();
		fixFlatFloorFlicker();
		convertTexturesTo317(D, texTrianglesPoint1, texTrianglesPoint2, texTrianglesPoint3, modelLoadIndex == 2, x);
	}

	private void readOldModel(int i, int modelLoadIndex) {
		aBoolean1618 = true;
		aBoolean1659 = false;
		anInt1620++;

		ModelHeader header = headers[modelLoadIndex][i];

		vertexCount = header.vertexCount;
		triangleCount = header.triangleCount;
		texturedTriangleCount = header.texturedTriangleCount;

		vertexX = new int[vertexCount];
		vertexY = new int[vertexCount];
		vertexZ = new int[vertexCount];

		triangleA = new int[triangleCount];
		triangleB = new int[triangleCount];
		triangleC = new int[triangleCount];

		anIntArray1643 = new int[texturedTriangleCount];
		anIntArray1644 = new int[texturedTriangleCount];
		anIntArray1645 = new int[texturedTriangleCount];

		if (header.vertexSkins >= 0) {
			vertexSkins = new int[vertexCount];
		}

		if (header.faceTypes >= 0) {
			faceTypes = new int[triangleCount];
		}

		if (header.facePriorities >= 0) {
			facePriorities = new int[triangleCount];
		} else {
			modelPriority = -header.facePriorities - 1;
			// XXX: Oldschool has this as:
			// modelPriority = (byte) header.facePriorities;
		}

		if (header.alphas >= 0) {
			alphas = new int[triangleCount];
		}

		if (header.skins >= 0) {
			skinIds = new int[triangleCount];
		}

		colors = new int[triangleCount];

		Stream footer = new Stream(header.data);
		footer.position = header.anInt372;
		Stream triangleBuffer = new Stream(header.data);
		triangleBuffer.position = header.anInt373;
		Stream priorityBuffer = new Stream(header.data);
		priorityBuffer.position = header.anInt374;
		Stream alphaBuffer = new Stream(header.data);
		alphaBuffer.position = header.anInt375;
		Stream skinBuffer = new Stream(header.data);
		skinBuffer.position = header.vertexSkins;

		int currentX = 0;
		int currentY = 0;
		int currentZ = 0;

		for (int j1 = 0; j1 < vertexCount; j1++) {
			int flags = footer.readUnsignedByte();

			int vertexDX = 0;
			if ((flags & 1) != 0)
				vertexDX = triangleBuffer.method421();

			int vertexDY = 0;
			if ((flags & 2) != 0)
				vertexDY = priorityBuffer.method421();

			int vertexDZ = 0;
			if ((flags & 4) != 0)
				vertexDZ = alphaBuffer.method421();

			vertexX[j1] = currentX + vertexDX;
			vertexY[j1] = currentY + vertexDY;
			vertexZ[j1] = currentZ + vertexDZ;

			currentX = vertexX[j1];
			currentY = vertexY[j1];
			currentZ = vertexZ[j1];

			if (vertexSkins != null)
				vertexSkins[j1] = skinBuffer.readUnsignedByte();
		}

		footer.position = header.anInt379;
		triangleBuffer.position = header.faceTypes;
		priorityBuffer.position = header.facePriorities;
		alphaBuffer.position = header.alphas;
		skinBuffer.position = header.skins;

		for (int l1 = 0; l1 < triangleCount; l1++) {
			colors[l1] = footer.readUShort();

			if (faceTypes != null) {
				faceTypes[l1] = triangleBuffer.readUnsignedByte();
			}

			if (facePriorities != null) {
				facePriorities[l1] = priorityBuffer.readUnsignedByte();
			}

			if (alphas != null) {
				alphas[l1] = alphaBuffer.readUnsignedByte();
			}

			if (skinIds != null) {
				skinIds[l1] = skinBuffer.readUnsignedByte();
			}
		}

		footer.position = header.anInt377;
		triangleBuffer.position = header.anInt378;
		int j2 = 0;
		int l2 = 0;
		int j3 = 0;
		int k3 = 0;
		for (int l3 = 0; l3 < triangleCount; l3++) {
			int i4 = triangleBuffer.readUnsignedByte();
			if (i4 == 1) {
				j2 = footer.method421() + k3;
				k3 = j2;
				l2 = footer.method421() + k3;
				k3 = l2;
				j3 = footer.method421() + k3;
				k3 = j3;
				triangleA[l3] = j2;
				triangleB[l3] = l2;
				triangleC[l3] = j3;
			}
			if (i4 == 2) {
				l2 = j3;
				j3 = footer.method421() + k3;
				k3 = j3;
				triangleA[l3] = j2;
				triangleB[l3] = l2;
				triangleC[l3] = j3;
			}
			if (i4 == 3) {
				j2 = j3;
				j3 = footer.method421() + k3;
				k3 = j3;
				triangleA[l3] = j2;
				triangleB[l3] = l2;
				triangleC[l3] = j3;
			}
			if (i4 == 4) {
				int k4 = j2;
				j2 = l2;
				l2 = k4;
				j3 = footer.method421() + k3;
				k3 = j3;
				triangleA[l3] = j2;
				triangleB[l3] = l2;
				triangleC[l3] = j3;
			}
		}
		footer.position = header.anInt384;
		for (int j4 = 0; j4 < texturedTriangleCount; j4++) {
			anIntArray1643[j4] = footer.readUShort();
			anIntArray1644[j4] = footer.readUShort();
			anIntArray1645[j4] = footer.readUShort();
		}
	}

	public void method464(Model model, boolean flag) {
		vertexCount = model.vertexCount;
		triangleCount = model.triangleCount;
		texturedTriangleCount = model.texturedTriangleCount;
		if (anIntArray1622.length < vertexCount) {
			anIntArray1622 = new int[vertexCount + 10000];
			anIntArray1623 = new int[vertexCount + 10000];
			anIntArray1624 = new int[vertexCount + 10000];
		}
		vertexX = anIntArray1622;
		vertexY = anIntArray1623;
		vertexZ = anIntArray1624;
		for (int k = 0; k < vertexCount; k++) {
			vertexX[k] = model.vertexX[k];
			vertexY[k] = model.vertexY[k];
			vertexZ[k] = model.vertexZ[k];
		}

		if (flag) {
			alphas = model.alphas;
		} else {
			if (anIntArray1625.length < triangleCount)
				anIntArray1625 = new int[triangleCount + 100];
			alphas = anIntArray1625;
			if (model.alphas == null) {
				for (int l = 0; l < triangleCount; l++)
					alphas[l] = 0;

			} else {
				for (int i1 = 0; i1 < triangleCount; i1++)
					alphas[i1] = model.alphas[i1];

			}
		}
		faceTypes = model.faceTypes;
		colors = model.colors;
		facePriorities = model.facePriorities;
		modelPriority = model.modelPriority;
		faceGroups = model.faceGroups;
		vertexGroups = model.vertexGroups;
		triangleA = model.triangleA;
		triangleB = model.triangleB;
		triangleC = model.triangleC;
		anIntArray1634 = model.anIntArray1634;
		anIntArray1635 = model.anIntArray1635;
		anIntArray1636 = model.anIntArray1636;
		anIntArray1643 = model.anIntArray1643;
		anIntArray1644 = model.anIntArray1644;
		anIntArray1645 = model.anIntArray1645;
	}

	private final int method465(Model model, int i) {
		int j = -1;
		int k = model.vertexX[i];
		int l = model.vertexY[i];
		int i1 = model.vertexZ[i];
		for (int j1 = 0; j1 < vertexCount; j1++) {
			if (k != vertexX[j1] || l != vertexY[j1] || i1 != vertexZ[j1])
				continue;
			j = j1;
			break;
		}

		if (j == -1) {
			vertexX[vertexCount] = k;
			vertexY[vertexCount] = l;
			vertexZ[vertexCount] = i1;
			if (model.vertexSkins != null)
				vertexSkins[vertexCount] = model.vertexSkins[i];
			j = vertexCount++;
		}
		return j;
	}

	public void method466() {
		super.modelHeight = 0;
		anInt1650 = 0;
		anInt1651 = 0;
		for (int i = 0; i < vertexCount; i++) {
			int j = vertexX[i];
			int k = vertexY[i];
			int l = vertexZ[i];
			if (-k > super.modelHeight)
				super.modelHeight = -k;
			if (k > anInt1651)
				anInt1651 = k;
			int i1 = j * j + l * l;
			if (i1 > anInt1650)
				anInt1650 = i1;
		}
		anInt1650 = (int) (Math.sqrt(anInt1650) + 0.98999999999999999D);
		anInt1653 = (int) (Math.sqrt(anInt1650 * anInt1650 + super.modelHeight * super.modelHeight) + 0.98999999999999999D);
		anInt1652 = anInt1653 + (int) (Math.sqrt(anInt1650 * anInt1650 + anInt1651 * anInt1651) + 0.98999999999999999D);
	}

	public void method467() {
		super.modelHeight = 0;
		anInt1651 = 0;
		for (int i = 0; i < vertexCount; i++) {
			int j = vertexY[i];
			if (-j > super.modelHeight)
				super.modelHeight = -j;
			if (j > anInt1651)
				anInt1651 = j;
		}

		anInt1653 = (int) (Math.sqrt(anInt1650 * anInt1650 + super.modelHeight * super.modelHeight) + 0.98999999999999999D);
		anInt1652 = anInt1653 + (int) (Math.sqrt(anInt1650 * anInt1650 + anInt1651 * anInt1651) + 0.98999999999999999D);
	}

	public void method468(int i) {
		super.modelHeight = 0;
		anInt1650 = 0;
		anInt1651 = 0;
		anInt1646 = 0xf423f;
		anInt1647 = 0xfff0bdc1;
		anInt1648 = 0xfffe7961;
		anInt1649 = 0x1869f;
		for (int j = 0; j < vertexCount; j++) {
			int k = vertexX[j];
			int l = vertexY[j];
			int i1 = vertexZ[j];
			if (k < anInt1646)
				anInt1646 = k;
			if (k > anInt1647)
				anInt1647 = k;
			if (i1 < anInt1649)
				anInt1649 = i1;
			if (i1 > anInt1648)
				anInt1648 = i1;
			if (-l > super.modelHeight)
				super.modelHeight = -l;
			if (l > anInt1651)
				anInt1651 = l;
			int j1 = k * k + i1 * i1;
			if (j1 > anInt1650)
				anInt1650 = j1;
		}

		anInt1650 = (int) Math.sqrt(anInt1650);
		anInt1653 = (int) Math.sqrt(anInt1650 * anInt1650 + super.modelHeight * super.modelHeight);
		if (i != 21073) {
			return;
		} else {
			anInt1652 = anInt1653 + (int) Math.sqrt(anInt1650 * anInt1650 + anInt1651 * anInt1651);
			return;
		}
	}

	public void skin() {
		if (vertexSkins != null) {
			int ai[] = new int[256];
			int j = 0;
			for (int l = 0; l < vertexCount; l++) {
				int j1 = vertexSkins[l];
				ai[j1]++;
				if (j1 > j)
					j = j1;
			}

			vertexGroups = new int[j + 1][];
			for (int k1 = 0; k1 <= j; k1++) {
				vertexGroups[k1] = new int[ai[k1]];
				ai[k1] = 0;
			}

			for (int j2 = 0; j2 < vertexCount; j2++) {
				int l2 = vertexSkins[j2];
				vertexGroups[l2][ai[l2]++] = j2;
			}

			vertexSkins = null;
		}
		if (skinIds != null) {
			int ai1[] = new int[256];
			int k = 0;
			for (int i1 = 0; i1 < triangleCount; i1++) {
				int l1 = skinIds[i1];
				ai1[l1]++;
				if (l1 > k)
					k = l1;
			}

			faceGroups = new int[k + 1][];
			for (int i2 = 0; i2 <= k; i2++) {
				faceGroups[i2] = new int[ai1[i2]];
				ai1[i2] = 0;
			}

			for (int k2 = 0; k2 < triangleCount; k2++) {
				int i3 = skinIds[k2];
				faceGroups[i3][ai1[i3]++] = k2;
			}

			skinIds = null;
		}
	}

	public void method470Tween(int frame, int nextFrame, int end, int cycle, boolean is474) {
		if (vertexGroups != null && frame != -1) {
			Frame currentAnimation = is474 ? Frame.get498Header(frame) : Frame.getHeader(frame);
			if (currentAnimation == null)
				return;
			FrameBase list1 = currentAnimation.base;
			centriodX = 0;
			centroidY = 0;
			centroidZ = 0;
			Frame nextAnimation = null;
			FrameBase list2 = null;
			if (nextFrame != -1) {
				nextAnimation = is474 ? Frame.get498Header(nextFrame) : Frame.getHeader(nextFrame);
				if (nextAnimation != null) {
					if (nextAnimation.base != list1)
						nextAnimation = null;
					if (nextAnimation != null) {
						list2 = nextAnimation.base;
					}
				}
			}
			if (nextAnimation == null || list2 == null) {
				for (int i_263_ = 0; i_263_ < currentAnimation.transformationCount; i_263_++) {
					int i_264_ = currentAnimation.transformationIndices[i_263_];
					transform(list1.transformationTypes[i_264_], list1.groups[i_264_], currentAnimation.transformX[i_263_], currentAnimation.transformY[i_263_],
					 currentAnimation.transformZ[i_263_]);

				}
			} else {
				for (int i1 = 0; i1 < currentAnimation.transformationCount; i1++) {
					int n1 = currentAnimation.transformationIndices[i1];
					int opcode = list1.transformationTypes[n1];
					int[] skin = list1.groups[n1];
					int x = currentAnimation.transformX[i1];
					int y = currentAnimation.transformY[i1];
					int z = currentAnimation.transformZ[i1];
					boolean found = false;
					for (int i2 = 0; i2 < nextAnimation.transformationCount; i2++) {
						int n2 = nextAnimation.transformationIndices[i2];
						if (list2.groups[n2].equals(skin)) {
							if (opcode != 2) {
								x += (nextAnimation.transformX[i2] - x) * cycle / end;
								y += (nextAnimation.transformY[i2] - y) * cycle / end;
								z += (nextAnimation.transformZ[i2] - z) * cycle / end;
							} else {
								x &= 0xff;
								y &= 0xff;
								z &= 0xff;
								int dx = nextAnimation.transformX[i2] - x & 0xff;
								int dy = nextAnimation.transformY[i2] - y & 0xff;
								int dz = nextAnimation.transformZ[i2] - z & 0xff;
								if (dx >= 128) {
									dx -= 256;
								}
								if (dy >= 128) {
									dy -= 256;
								}
								if (dz >= 128) {
									dz -= 256;
								}
								x = x + dx * cycle / end & 0xff;
								y = y + dy * cycle / end & 0xff;
								z = z + dz * cycle / end & 0xff;
							}
							found = true;
							break;
						}
					}
					if (!found) {
						if (opcode != 3 && opcode != 2) {
							x = x * (end - cycle) / end;
							y = y * (end - cycle) / end;
							z = z * (end - cycle) / end;
						} else if (opcode == 3) {
							x = (x * (end - cycle) + (cycle << 7)) / end;
							y = (y * (end - cycle) + (cycle << 7)) / end;
							z = (z * (end - cycle) + (cycle << 7)) / end;
						} else {
							x &= 0xff;
							y &= 0xff;
							z &= 0xff;
							int dx = -x & 0xff;
							int dy = -y & 0xff;
							int dz = -z & 0xff;
							if (dx >= 128) {
								dx -= 256;
							}
							if (dy >= 128) {
								dy -= 256;
							}
							if (dz >= 128) {
								dz -= 256;
							}
							x = x + dx * cycle / end & 0xff;
							y = y + dy * cycle / end & 0xff;
							z = z + dz * cycle / end & 0xff;
						}
					}
					transform(opcode, skin, x, y, z);
				}
			}
		}
	}

	public void apply_osrs(int frame) {
		if (vertexGroups == null) {
			return;
		}

		if (frame == -1) {
			return;
		}

		Frame animation = Frame.getOSRSHeader(frame);
		if (animation == null) {
			return;
		}

		FrameBase base = animation.base;
		centriodX = 0;
		centroidY = 0;
		centroidZ = 0;

		for (int transformation = 0; transformation < animation.transformationCount; transformation++) {
			int group = animation.transformationIndices[transformation];
			transform(base.transformationTypes[group], base.groups[group], animation.transformX[transformation], animation.transformY[transformation],
			 animation.transformZ[transformation]);
		}
	}

	public void apply_474(int frame) {
		if (vertexGroups == null) {
			return;
		}

		if (frame == -1) {
			return;
		}

		Frame animation = Frame.get498Header(frame);
		if (animation == null) {
			return;
		}

		FrameBase base = animation.base;
		centriodX = 0;
		centroidY = 0;
		centroidZ = 0;

		for (int transformation = 0; transformation < animation.transformationCount; transformation++) {
			int group = animation.transformationIndices[transformation];
			transform(base.transformationTypes[group], base.groups[group], animation.transformX[transformation], animation.transformY[transformation],
			 animation.transformZ[transformation]);
		}
	}

	public void apply_602(int frame) {
		if (vertexGroups == null) {
			return;
		}

		if (frame == -1) {
			return;
		}

		Frame animation = Frame.getHeader(frame);
		if (animation == null) {
			return;
		}

		FrameBase base = animation.base;
		centriodX = 0;
		centroidY = 0;
		centroidZ = 0;

		for (int transformation = 0; transformation < animation.transformationCount; transformation++) {
			int group = animation.transformationIndices[transformation];
			transform(base.transformationTypes[group], base.groups[group], animation.transformX[transformation], animation.transformY[transformation],
			 animation.transformZ[transformation]);
		}
	}
	public void boostColors(int lightBoost, int saturationBoost) {
		if (colors == null) {
			return;
		}

		for (int i = 0; i < colors.length; i++) {
			int color = colors[i];

			// Skip invalid / transparent / texture marker colors
			if (color <= 0 || color == 65535 || color < 2 || color > 65534) {
				continue;
			}

			// Skip likely texture ids / weird low texture values
			if (color < 128) {
				continue;
			}

			int hue = color & 0xFC00;
			int sat = color & 0x0380;
			int light = color & 0x007F;

			light += lightBoost;
			sat += saturationBoost << 7;

			if (light < 2) {
				light = 2;
			}

			if (light > 126) {
				light = 126;
			}

			if (sat > 0x0380) {
				sat = 0x0380;
			}

			colors[i] = hue | sat | light;
		}
	}
	public void apply_osrs(int[] interleaveOrder, int secondaryId, int primaryId) {
		if (primaryId == -1) {
			return;
		}

		if (interleaveOrder == null || secondaryId == -1) {
			apply_osrs(primaryId);
			return;
		}

		Frame primary = Frame.getOSRSHeader(primaryId);
		if (primary == null) {
			return;
		}

		Frame secondary = Frame.getOSRSHeader(secondaryId);

		if (secondary == null) {
			apply_osrs(primaryId);
			return;
		}

		FrameBase base = primary.base;
		centriodX = 0;
		centroidY = 0;
		centroidZ = 0;

		int index = 0;
		int next = interleaveOrder[index++];

		for (int transformation = 0; transformation < primary.transformationCount; transformation++) {
			int group = primary.transformationIndices[transformation];
			while (group > next) {
				next = interleaveOrder[index++];
			}

			if (group != next || base.transformationTypes[group] == 0) {
				transform(base.transformationTypes[group], base.groups[group], primary.transformX[transformation], primary.transformY[transformation], primary.transformZ[transformation]);
			}
		}

		centriodX = 0;
		centroidY = 0;
		centroidZ = 0;

		index = 0;
		next = interleaveOrder[index++];

		for (int transformation = 0; transformation < secondary.transformationCount; transformation++) {
			int group = secondary.transformationIndices[transformation];
			while (group > next) {
				next = interleaveOrder[index++];
			}

			if (group == next || base.transformationTypes[group] == 0) {
				transform(base.transformationTypes[group], base.groups[group], secondary.transformX[transformation], secondary.transformY[transformation],
				 secondary.transformZ[transformation]);
			}
		}
	}

	public void apply(int[] interleaveOrder, int secondaryId, int primaryId) {
		if (primaryId == -1) {
			return;
		}

		if (interleaveOrder == null || secondaryId == -1) {
			apply_602(primaryId);
			return;
		}

		Frame primary = Frame.getHeader(primaryId);
		if (primary == null) {
			return;
		}

		Frame secondary = Frame.getHeader(secondaryId);

		if (secondary == null) {
			apply_602(primaryId);
			return;
		}

		FrameBase base = primary.base;
		centriodX = 0;
		centroidY = 0;
		centroidZ = 0;

		int index = 0;
		int next = interleaveOrder[index++];

		for (int transformation = 0; transformation < primary.transformationCount; transformation++) {
			int group = primary.transformationIndices[transformation];
			while (group > next) {
				next = interleaveOrder[index++];
			}

			if (group != next || base.transformationTypes[group] == 0) {
				transform(base.transformationTypes[group], base.groups[group], primary.transformX[transformation], primary.transformY[transformation], primary.transformZ[transformation]);
			}
		}

		centriodX = 0;
		centroidY = 0;
		centroidZ = 0;

		index = 0;
		next = interleaveOrder[index++];

		for (int transformation = 0; transformation < secondary.transformationCount; transformation++) {
			int group = secondary.transformationIndices[transformation];
			while (group > next) {
				next = interleaveOrder[index++];
			}

			if (group == next || base.transformationTypes[group] == 0) {
				transform(base.transformationTypes[group], base.groups[group], secondary.transformX[transformation], secondary.transformY[transformation],
				 secondary.transformZ[transformation]);
			}
		}
	}

	private void transform(int i, int ai[], int j, int k, int l) {
		int i1 = ai.length;
		if (i == 0) {
			int j1 = 0;
			centriodX = 0;
			centroidY = 0;
			centroidZ = 0;
			for (int k2 = 0; k2 < i1; k2++) {
				int l3 = ai[k2];
				if (l3 < vertexGroups.length) {
					int ai5[] = vertexGroups[l3];
					for (int i5 = 0; i5 < ai5.length; i5++) {
						int j6 = ai5[i5];
						centriodX += vertexX[j6];
						centroidY += vertexY[j6];
						centroidZ += vertexZ[j6];
						j1++;
					}

				}
			}

			if (j1 > 0) {
				centriodX = centriodX / j1 + j;
				centroidY = centroidY / j1 + k;
				centroidZ = centroidZ / j1 + l;
				return;
			} else {
				centriodX = j;
				centroidY = k;
				centroidZ = l;
				return;
			}
		}
		if (i == 1) {
			for (int k1 = 0; k1 < i1; k1++) {
				int l2 = ai[k1];
				if (l2 < vertexGroups.length) {
					int ai1[] = vertexGroups[l2];
					for (int i4 = 0; i4 < ai1.length; i4++) {
						int j5 = ai1[i4];
						vertexX[j5] += j;
						vertexY[j5] += k;
						vertexZ[j5] += l;
					}

				}
			}

			return;
		}
		if (i == 2) {
			for (int l1 = 0; l1 < i1; l1++) {
				int i3 = ai[l1];
				if (i3 < vertexGroups.length) {
					int ai2[] = vertexGroups[i3];
					for (int j4 = 0; j4 < ai2.length; j4++) {
						int k5 = ai2[j4];
						vertexX[k5] -= centriodX;
						vertexY[k5] -= centroidY;
						vertexZ[k5] -= centroidZ;
						int k6 = (j & 0xff) * 8;
						int l6 = (k & 0xff) * 8;
						int i7 = (l & 0xff) * 8;
						if (i7 != 0) {
							int j7 = modelIntArray1[i7];
							int i8 = modelIntArray2[i7];
							int l8 = vertexY[k5] * j7 + vertexX[k5] * i8 >> 16;
							vertexY[k5] = vertexY[k5] * i8 - vertexX[k5] * j7 >> 16;
							vertexX[k5] = l8;
						}
						if (k6 != 0) {
							int k7 = modelIntArray1[k6];
							int j8 = modelIntArray2[k6];
							int i9 = vertexY[k5] * j8 - vertexZ[k5] * k7 >> 16;
							vertexZ[k5] = vertexY[k5] * k7 + vertexZ[k5] * j8 >> 16;
							vertexY[k5] = i9;
						}
						if (l6 != 0) {
							int l7 = modelIntArray1[l6];
							int k8 = modelIntArray2[l6];
							int j9 = vertexZ[k5] * l7 + vertexX[k5] * k8 >> 16;
							vertexZ[k5] = vertexZ[k5] * k8 - vertexX[k5] * l7 >> 16;
							vertexX[k5] = j9;
						}
						vertexX[k5] += centriodX;
						vertexY[k5] += centroidY;
						vertexZ[k5] += centroidZ;
					}

				}
			}
			return;
		}
		if (i == 3) {
			for (int i2 = 0; i2 < i1; i2++) {
				int j3 = ai[i2];
				if (j3 < vertexGroups.length) {
					int ai3[] = vertexGroups[j3];
					for (int k4 = 0; k4 < ai3.length; k4++) {
						int l5 = ai3[k4];
						vertexX[l5] -= centriodX;
						vertexY[l5] -= centroidY;
						vertexZ[l5] -= centroidZ;
						vertexX[l5] = (vertexX[l5] * j) / 128;
						vertexY[l5] = (vertexY[l5] * k) / 128;
						vertexZ[l5] = (vertexZ[l5] * l) / 128;
						vertexX[l5] += centriodX;
						vertexY[l5] += centroidY;
						vertexZ[l5] += centroidZ;
					}
				}
			}
			return;
		}
		if (i == 5 && faceGroups != null && alphas != null) {
			for (int j2 = 0; j2 < i1; j2++) {
				int k3 = ai[j2];
				if (k3 < faceGroups.length) {
					int ai4[] = faceGroups[k3];
					for (int l4 = 0; l4 < ai4.length; l4++) {
						int i6 = ai4[l4];
						alphas[i6] += j * 8;
						if (alphas[i6] < 0)
							alphas[i6] = 0;
						if (alphas[i6] > 255)
							alphas[i6] = 255;
					}
				}
			}
		}
	}

	public void rotateClockwise() {
		for (int j = 0; j < vertexCount; j++) {
			int k = vertexX[j];
			vertexX[j] = vertexZ[j];
			vertexZ[j] = -k;
		}
	}

	public void pitch(int i) {
		int k = modelIntArray1[i];
		int l = modelIntArray2[i];
		for (int i1 = 0; i1 < vertexCount; i1++) {
			int j1 = vertexY[i1] * l - vertexZ[i1] * k >> 16;
			vertexZ[i1] = vertexY[i1] * k + vertexZ[i1] * l >> 16;
			vertexY[i1] = j1;
		}
	}

	public void translated(int i, int j, int l) {
		for (int i1 = 0; i1 < vertexCount; i1++) {
			vertexX[i1] += i;
			vertexY[i1] += j;
			vertexZ[i1] += l;
		}
	}

	public void setColors(int i, int j) {
		for (int k = 0; k < triangleCount; k++)
			if (colors != null && colors[k] == i)
				colors[k] = j;
	}

	public void invert() {
		for (int j = 0; j < vertexCount; j++)
			vertexZ[j] = -vertexZ[j];
		for (int k = 0; k < triangleCount; k++) {
			int l = triangleA[k];
			triangleA[k] = triangleC[k];
			triangleC[k] = l;
		}
	}

	public void scale(int i, int j, int l) {
		for (int i1 = 0; i1 < vertexCount; i1++) {
			vertexX[i1] = (vertexX[i1] * i) / 128;
			vertexY[i1] = (vertexY[i1] * l) / 128;
			vertexZ[i1] = (vertexZ[i1] * j) / 128;
		}
	}
	public void scaled(int x, int y, int z) {
	    for (int i = 0; i < vertexCount; i++) {
	        vertexX[i] = vertexX[i] * x / 128;
	        vertexY[i] = vertexY[i] * y / 128;
	        vertexZ[i] = vertexZ[i] * z / 128;
	    }
	}
	public void translate(int x, int y, int z) {
	    for (int i = 0; i < vertexCount; i++) {
	        vertexX[i] += x; // left/right
	        vertexY[i] += y; // up/down
	        vertexZ[i] += z; // forward/back
	    }
	}
	public final void light(int i, int j, int k, int l, int i1, boolean flag) {
		int j1 = (int) Math.sqrt(k * k + l * l + i1 * i1);
		int k1 = j * j1 >> 8;
		if (anIntArray1634 == null) {
			anIntArray1634 = new int[triangleCount];
			anIntArray1635 = new int[triangleCount];
			anIntArray1636 = new int[triangleCount];
		}
		if (super.vertices == null) {
			super.vertices = new Vertex[vertexCount];
			for (int l1 = 0; l1 < vertexCount; l1++)
				super.vertices[l1] = new Vertex();
		}
		for (int i2 = 0; i2 < triangleCount; i2++) {
			int j2 = triangleA[i2];
			int l2 = triangleB[i2];
			int i3 = triangleC[i2];
			int j3 = vertexX[l2] - vertexX[j2];
			int k3 = vertexY[l2] - vertexY[j2];
			int l3 = vertexZ[l2] - vertexZ[j2];
			int i4 = vertexX[i3] - vertexX[j2];
			int j4 = vertexY[i3] - vertexY[j2];
			int k4 = vertexZ[i3] - vertexZ[j2];
			int l4 = k3 * k4 - j4 * l3;
			int i5 = l3 * i4 - k4 * j3;
			int j5;
			for (j5 = j3 * j4 - i4 * k3; l4 > 8192 || i5 > 8192 || j5 > 8192 || l4 < -8192 || i5 < -8192 || j5 < -8192; j5 >>= 1) {
				l4 >>= 1;
				i5 >>= 1;
			}

			int k5 = (int) Math.sqrt(l4 * l4 + i5 * i5 + j5 * j5);
			if (k5 <= 0)
				k5 = 1;
			l4 = (l4 * 256) / k5;
			i5 = (i5 * 256) / k5;
			j5 = (j5 * 256) / k5;

			if (faceTypes == null || (faceTypes[i2] & 1) == 0) {
				Vertex vertex_2 = super.vertices[j2];
				vertex_2.anInt602 += l4;
				vertex_2.anInt603 += i5;
				vertex_2.anInt604 += j5;
				vertex_2.anInt605++;
				vertex_2 = super.vertices[l2];
				vertex_2.anInt602 += l4;
				vertex_2.anInt603 += i5;
				vertex_2.anInt604 += j5;
				vertex_2.anInt605++;
				vertex_2 = super.vertices[i3];
				vertex_2.anInt602 += l4;
				vertex_2.anInt603 += i5;
				vertex_2.anInt604 += j5;
				vertex_2.anInt605++;
			} else {
				int l5 = i + (k * l4 + l * i5 + i1 * j5) / (k1 + k1 / 2);
				anIntArray1634[i2] = method481(colors[i2], l5, faceTypes[i2]);

			}
		}

		if (flag) {
			method480(i, k1, k, l, i1);
			method466();
		} else {
			aVertexArray1660 = new Vertex[vertexCount];
			for (int k2 = 0; k2 < vertexCount; k2++) {
				Vertex vertex = super.vertices[k2];
				Vertex vertex_1 = aVertexArray1660[k2] = new Vertex();
				vertex_1.anInt602 = vertex.anInt602;
				vertex_1.anInt603 = vertex.anInt603;
				vertex_1.anInt604 = vertex.anInt604;
				vertex_1.anInt605 = vertex.anInt605;
			}
			method468(21073);
		}
	}
	public void darkenLowLightColors(int amount) {
		if (colors == null) {
			return;
		}

		for (int i = 0; i < colors.length; i++) {
			int color = colors[i];

			if (color <= 0 || color == 65535) {
				continue;
			}

			int light = color & 0x7F;

			if (light < 45) {
				light -= amount;
				if (light < 2) {
					light = 2;
				}

				colors[i] = (color & 0xFF80) | light;
			}
		}
	}
	public final void method480(int i, int j, int k, int l, int i1) {
		for (int j1 = 0; j1 < triangleCount; j1++) {
			int k1 = triangleA[j1];
			int i2 = triangleB[j1];
			int j2 = triangleC[j1];
			if (faceTypes == null) {
				int i3 = colors[j1];
				Vertex vertex = super.vertices[k1];
				int k2 = i + (k * vertex.anInt602 + l * vertex.anInt603 + i1 * vertex.anInt604) / (j * vertex.anInt605);
				anIntArray1634[j1] = method481(i3, k2, 0);
				vertex = super.vertices[i2];
				k2 = i + (k * vertex.anInt602 + l * vertex.anInt603 + i1 * vertex.anInt604) / (j * vertex.anInt605);
				anIntArray1635[j1] = method481(i3, k2, 0);
				vertex = super.vertices[j2];
				k2 = i + (k * vertex.anInt602 + l * vertex.anInt603 + i1 * vertex.anInt604) / (j * vertex.anInt605);
				anIntArray1636[j1] = method481(i3, k2, 0);
			} else if ((faceTypes[j1] & 1) == 0) {
				int j3 = colors[j1];
				int k3 = faceTypes[j1];
				Vertex vertex_1 = super.vertices[k1];
				int l2 = i + (k * vertex_1.anInt602 + l * vertex_1.anInt603 + i1 * vertex_1.anInt604) / (j * vertex_1.anInt605);
				anIntArray1634[j1] = method481(j3, l2, k3);
				vertex_1 = super.vertices[i2];
				l2 = i + (k * vertex_1.anInt602 + l * vertex_1.anInt603 + i1 * vertex_1.anInt604) / (j * vertex_1.anInt605);
				anIntArray1635[j1] = method481(j3, l2, k3);
				vertex_1 = super.vertices[j2];
				l2 = i + (k * vertex_1.anInt602 + l * vertex_1.anInt603 + i1 * vertex_1.anInt604) / (j * vertex_1.anInt605);
				anIntArray1636[j1] = method481(j3, l2, k3);
			}
		}

		super.vertices = null;
		aVertexArray1660 = null;
		vertexSkins = null;
		skinIds = null;
		if (faceTypes != null) {
			for (int l1 = 0; l1 < triangleCount; l1++)
				if ((faceTypes[l1] & 2) == 2)
					return;

		}
		colors = null;
	}

	public final void method482(int j, int k, int l, int i1, int j1, int k1) {
		int i = 0;
		int l1 = Texture.textureInt1;
		int i2 = Texture.textureInt2;
		int j2 = modelIntArray1[i];
		int k2 = modelIntArray2[i];
		int l2 = modelIntArray1[j];
		int i3 = modelIntArray2[j];
		int j3 = modelIntArray1[k];
		int k3 = modelIntArray2[k];
		int l3 = modelIntArray1[l];
		int i4 = modelIntArray2[l];
		int j4 = j1 * l3 + k1 * i4 >> 16;
		for (int k4 = 0; k4 < vertexCount; k4++) {
			int l4 = vertexX[k4];
			int i5 = vertexY[k4];
			int j5 = vertexZ[k4];
			if (k != 0) {
				int k5 = i5 * j3 + l4 * k3 >> 16;
				i5 = i5 * k3 - l4 * j3 >> 16;
				l4 = k5;
			}
			if (i != 0) {
				int l5 = i5 * k2 - j5 * j2 >> 16;
				j5 = i5 * j2 + j5 * k2 >> 16;
				i5 = l5;
			}
			if (j != 0) {
				int i6 = j5 * l2 + l4 * i3 >> 16;
				j5 = j5 * i3 - l4 * l2 >> 16;
				l4 = i6;
			}
			l4 += i1;
			i5 += j1;
			j5 += k1;
			int j6 = i5 * i4 - j5 * l3 >> 16;
			j5 = i5 * l3 + j5 * i4 >> 16;
			i5 = j6;
			anIntArray1667[k4] = j5 - j4;
			vertexPerspectiveDepth[k4] = j5;
			anIntArray1665[k4] = l1 + (l4 << 9) / j5;
			anIntArray1666[k4] = i2 + (i5 << 9) / j5;
			if (texturedTriangleCount > 0) {
				anIntArray1668[k4] = l4;
				anIntArray1669[k4] = i5;
				anIntArray1670[k4] = j5;
			}
		}

		try {
			method483(false, false, 0, 0);
			return;
		} catch (Exception _ex) {
			return;
		}
	}

	public final void render(int x, int y, int orientation, int l, int i1, int j1, int k1, int l1, int height, int var) {
		int j2 = l1 * i1 - j1 * l >> 16;
		int k2 = k1 * y + j2 * orientation >> 16;
		int l2 = anInt1650 * orientation >> 16;
		int i3 = k2 + l2;
		if (i3 <= 50 || (k2 >= 3500))
			return;
		int j3 = l1 * l + j1 * i1 >> 16;
		int k3 = (j3 - anInt1650) * WorldController.fov;
		if (k3 / i3 >= DrawingArea.centerY)
			return;
		int l3 = (j3 + anInt1650) * WorldController.fov;
		if (l3 / i3 <= -DrawingArea.centerY)
			return;
		int i4 = k1 * orientation - j2 * y >> 16;
		int j4 = anInt1650 * y >> 16;
		int k4 = (i4 + j4) * WorldController.fov;
		if (k4 / i3 <= -DrawingArea.anInt1387)
			return;
		int l4 = j4 + (super.modelHeight * orientation >> 16);
		int i5 = (i4 - l4) * WorldController.fov;
		if (i5 / i3 >= DrawingArea.anInt1387)
			return;
		int j5 = l2 + (super.modelHeight * y >> 16);
		boolean flag = false;
		if (k2 - j5 <= 50)
			flag = true;
		boolean flag1 = false;
		if (height > 0 && aBoolean1684) {
			int k5 = k2 - l2;
			if (k5 <= 50)
				k5 = 50;
			if (j3 > 0) {
				k3 /= i3;
				l3 /= k5;
			} else {
				l3 /= i3;
				k3 /= k5;
			}
			if (i4 > 0) {
				i5 /= i3;
				k4 /= k5;
			} else {
				k4 /= i3;
				i5 /= k5;
			}
			int i6 = anInt1685 - Texture.textureInt1;
			int k6 = anInt1686 - Texture.textureInt2;
			if (i6 > k3 && i6 < l3 && k6 > i5 && k6 < k4)
				if (aBoolean1659) {
					anIntArray1689[anInt1687] = var;
					anIntArray1688[anInt1687++] = height;
				} else
					flag1 = true;
		}
		int l5 = Texture.textureInt1;
		int j6 = Texture.textureInt2;
		int l6 = 0;
		int i7 = 0;
		if (x != 0) {
			l6 = modelIntArray1[x];
			i7 = modelIntArray2[x];
		}
		for (int j7 = 0; j7 < vertexCount; j7++) {
			int k7 = vertexX[j7];
			int l7 = vertexY[j7];
			int i8 = vertexZ[j7];
			if (x != 0) {
				int j8 = i8 * l6 + k7 * i7 >> 16;
				i8 = i8 * i7 - k7 * l6 >> 16;
				k7 = j8;
			}
			k7 += j1;
			l7 += k1;
			i8 += l1;
			int k8 = i8 * l + k7 * i1 >> 16;
			i8 = i8 * i1 - k7 * l >> 16;
			k7 = k8;
			k8 = l7 * orientation - i8 * y >> 16;
			i8 = l7 * y + i8 * orientation >> 16;
			l7 = k8;
			anIntArray1667[j7] = i8 - k2;
			if (i8 >= 50) {
				vertexPerspectiveDepth[j7] = i8;
				anIntArray1665[j7] = l5 + k7 * WorldController.fov / i8;
				anIntArray1666[j7] = j6 + l7 * WorldController.fov / i8;
			} else {
				anIntArray1665[j7] = -5000;
				flag = true;
			}
			if (flag || texturedTriangleCount > 0) {
				anIntArray1668[j7] = k7;
				anIntArray1669[j7] = l7;
				anIntArray1670[j7] = i8;
			}
		}

		try {
			method483(flag, flag1, height, var);
		} catch (Exception _ex) {
			return;
		}
	}

	private final void method483(boolean projected, boolean hasInput, int bitset, int var) {
		for (int j = 0; j < anInt1652; j++) {
			anIntArray1671[j] = 0;
		}

		for (int t = 0; t < triangleCount; t++) {
			if (faceTypes == null || faceTypes[t] != -1) {
				int a = triangleA[t];
				int b = triangleB[t];
				int c = triangleC[t];

				int xA = anIntArray1665[a];
				int xB = anIntArray1665[b];
				int xC = anIntArray1665[c];
				if (!projected || xA != -5000 && xB != -5000 && xC != -5000) {
					if (hasInput && method486(anInt1685, anInt1686, anIntArray1666[a], anIntArray1666[b], anIntArray1666[c], xA, xB, xC)) {
						anIntArray1689[anInt1687] = var;
						anIntArray1688[anInt1687++] = bitset;
						hasInput = false;
					}
					if ((xA - xB) * (anIntArray1666[c] - anIntArray1666[b]) - (anIntArray1666[a] - anIntArray1666[b]) * (xC - xB) > 0) {
						aBooleanArray1664[t] = false;
						aBooleanArray1663[t] = xA < 0 || xB < 0 || xC < 0 || xA > DrawingArea.centerX || xB > DrawingArea.centerX || xC > DrawingArea.centerX;
						int k5 = (anIntArray1667[a] + anIntArray1667[b] + anIntArray1667[c]) / 3 + anInt1653;
						anIntArrayArray1672[k5][anIntArray1671[k5]++] = t;
					}
				}
			}
		}

		if (facePriorities == null) {
			for (int i1 = anInt1652 - 1; i1 >= 0; i1--) {
				int l1 = anIntArray1671[i1];
				if (l1 > 0) {
					int ai[] = anIntArrayArray1672[i1];
					for (int j3 = 0; j3 < l1; j3++)
						method484(ai[j3]);

				}
			}

			return;
		}
		for (int j1 = 0; j1 < 12; j1++) {
			anIntArray1673[j1] = 0;
			anIntArray1677[j1] = 0;
		}

		for (int i2 = anInt1652 - 1; i2 >= 0; i2--) {
			int k2 = anIntArray1671[i2];
			if (k2 > 0) {
				int ai1[] = anIntArrayArray1672[i2];
				for (int i4 = 0; i4 < k2; i4++) {
					int l4 = ai1[i4];
					int l5 = facePriorities[l4];
					int j6 = anIntArray1673[l5]++;
					anIntArrayArray1674[l5][j6] = l4;
					if (l5 < 10)
						anIntArray1677[l5] += i2;
					else if (l5 == 10)
						anIntArray1675[j6] = i2;
					else
						anIntArray1676[j6] = i2;
				}

			}
		}

		int l2 = 0;
		if (anIntArray1673[1] > 0 || anIntArray1673[2] > 0)
			l2 = (anIntArray1677[1] + anIntArray1677[2]) / (anIntArray1673[1] + anIntArray1673[2]);
		int k3 = 0;
		if (anIntArray1673[3] > 0 || anIntArray1673[4] > 0)
			k3 = (anIntArray1677[3] + anIntArray1677[4]) / (anIntArray1673[3] + anIntArray1673[4]);
		int j4 = 0;
		if (anIntArray1673[6] > 0 || anIntArray1673[8] > 0)
			j4 = (anIntArray1677[6] + anIntArray1677[8]) / (anIntArray1673[6] + anIntArray1673[8]);
		int i6 = 0;
		int k6 = anIntArray1673[10];
		int ai2[] = anIntArrayArray1674[10];
		int ai3[] = anIntArray1675;
		if (i6 == k6) {
			i6 = 0;
			k6 = anIntArray1673[11];
			ai2 = anIntArrayArray1674[11];
			ai3 = anIntArray1676;
		}
		int i5;
		if (i6 < k6)
			i5 = ai3[i6];
		else
			i5 = -1000;
		for (int l6 = 0; l6 < 10; l6++) {
			while (l6 == 0 && i5 > l2) {
				method484(ai2[i6++]);
				if (i6 == k6 && ai2 != anIntArrayArray1674[11]) {
					i6 = 0;
					k6 = anIntArray1673[11];
					ai2 = anIntArrayArray1674[11];
					ai3 = anIntArray1676;
				}
				if (i6 < k6)
					i5 = ai3[i6];
				else
					i5 = -1000;
			}
			while (l6 == 3 && i5 > k3) {
				method484(ai2[i6++]);
				if (i6 == k6 && ai2 != anIntArrayArray1674[11]) {
					i6 = 0;
					k6 = anIntArray1673[11];
					ai2 = anIntArrayArray1674[11];
					ai3 = anIntArray1676;
				}
				if (i6 < k6)
					i5 = ai3[i6];
				else
					i5 = -1000;
			}
			while (l6 == 5 && i5 > j4) {
				method484(ai2[i6++]);
				if (i6 == k6 && ai2 != anIntArrayArray1674[11]) {
					i6 = 0;
					k6 = anIntArray1673[11];
					ai2 = anIntArrayArray1674[11];
					ai3 = anIntArray1676;
				}
				if (i6 < k6)
					i5 = ai3[i6];
				else
					i5 = -1000;
			}
			int i7 = anIntArray1673[l6];
			int ai4[] = anIntArrayArray1674[l6];
			for (int j7 = 0; j7 < i7; j7++)
				method484(ai4[j7]);

		}

		while (i5 != -1000) {
			method484(ai2[i6++]);
			if (i6 == k6 && ai2 != anIntArrayArray1674[11]) {
				i6 = 0;
				ai2 = anIntArrayArray1674[11];
				k6 = anIntArray1673[11];
				ai3 = anIntArray1676;
			}
			if (i6 < k6)
				i5 = ai3[i6];
			else
				i5 = -1000;
		}
	}

	private final void method484(int i) {
		if (aBooleanArray1664[i]) {
			method485(i);
			return;
		}
		int j = triangleA[i];
		int k = triangleB[i];
		int l = triangleC[i];
		Texture.aBoolean1462 = aBooleanArray1663[i];
		if (alphas == null)
			Texture.anInt1465 = 0;
		else
			Texture.anInt1465 = alphas[i];
		int i1;
		if (faceTypes == null)
			i1 = 0;
		else
			i1 = faceTypes[i] & 3;
		if (i1 == 0) {
			
			Texture
			 .drawGouraudTriangle(anIntArray1666[j], anIntArray1666[k], anIntArray1666[l], anIntArray1665[j], anIntArray1665[k], anIntArray1665[l], anIntArray1634[i], anIntArray1635[i],
				anIntArray1636[i], vertexPerspectiveDepth[j], vertexPerspectiveDepth[k], vertexPerspectiveDepth[l]);
			return;
		}
		if (i1 == 1) {
			Texture.drawFlatTriangle(anIntArray1666[j], anIntArray1666[k], anIntArray1666[l], anIntArray1665[j], anIntArray1665[k], anIntArray1665[l], modelIntArray3[anIntArray1634[i]],
			 vertexPerspectiveDepth[j], vertexPerspectiveDepth[k], vertexPerspectiveDepth[l]);
			return;
		}
		if (i1 == 2) {
			int j1 = faceTypes[i] >> 2;
			int l1 = anIntArray1643[j1];
			int j2 = anIntArray1644[j1];
			int l2 = anIntArray1645[j1];
			Texture
			 .drawTexturedTriangle(anIntArray1666[j], anIntArray1666[k], anIntArray1666[l], anIntArray1665[j], anIntArray1665[k], anIntArray1665[l], anIntArray1634[i], anIntArray1635[i],
				anIntArray1636[i], anIntArray1668[l1], anIntArray1668[j2], anIntArray1668[l2], anIntArray1669[l1], anIntArray1669[j2], anIntArray1669[l2], anIntArray1670[l1],
				anIntArray1670[j2], anIntArray1670[l2], colors[i], vertexPerspectiveDepth[j], vertexPerspectiveDepth[k], vertexPerspectiveDepth[l]);
			return;
		}
		if (i1 == 3) {
			int k1 = faceTypes[i] >> 2;
			int i2 = anIntArray1643[k1];
			int k2 = anIntArray1644[k1];
			int i3 = anIntArray1645[k1];
			Texture
			 .drawTexturedTriangle(anIntArray1666[j], anIntArray1666[k], anIntArray1666[l], anIntArray1665[j], anIntArray1665[k], anIntArray1665[l], anIntArray1634[i], anIntArray1634[i],
				anIntArray1634[i], anIntArray1668[i2], anIntArray1668[k2], anIntArray1668[i3], anIntArray1669[i2], anIntArray1669[k2], anIntArray1669[i3], anIntArray1670[i2],
				anIntArray1670[k2], anIntArray1670[i3], colors[i], vertexPerspectiveDepth[j], vertexPerspectiveDepth[k], vertexPerspectiveDepth[l]);
		}
	}

	public final void method485(int i) {
		if (colors != null)
			if (colors[i] == 65535)
				return;
		int j = Texture.textureInt1;
		int k = Texture.textureInt2;
		int l = 0;
		int i1 = triangleA[i];
		int j1 = triangleB[i];
		int k1 = triangleC[i];

		int l1 = anIntArray1670[i1];
		int i2 = anIntArray1670[j1];
		int j2 = anIntArray1670[k1];

		if (l1 >= 50) {
			anIntArray1678[l] = anIntArray1665[i1];
			anIntArray1679[l] = anIntArray1666[i1];
			anIntArray1680[l++] = anIntArray1634[i];
		} else {
			int k2 = anIntArray1668[i1];
			int k3 = anIntArray1669[i1];
			int k4 = anIntArray1634[i];
			if (j2 >= 50) {
				int k5 = (50 - l1) * modelIntArray4[j2 - l1];
				anIntArray1678[l] = j + (k2 + ((anIntArray1668[k1] - k2) * k5 >> 16)) * WorldController.fov / 50;
				anIntArray1679[l] = k + (k3 + ((anIntArray1669[k1] - k3) * k5 >> 16)) * WorldController.fov / 50;
				anIntArray1680[l++] = k4 + ((anIntArray1636[i] - k4) * k5 >> 16);
			}
			if (i2 >= 50) {
				int l5 = (50 - l1) * modelIntArray4[i2 - l1];
				anIntArray1678[l] = j + (k2 + ((anIntArray1668[j1] - k2) * l5 >> 16)) * WorldController.fov / 50;
				anIntArray1679[l] = k + (k3 + ((anIntArray1669[j1] - k3) * l5 >> 16)) * WorldController.fov / 50;
				anIntArray1680[l++] = k4 + ((anIntArray1635[i] - k4) * l5 >> 16);
			}
		}
		if (i2 >= 50) {
			anIntArray1678[l] = anIntArray1665[j1];
			anIntArray1679[l] = anIntArray1666[j1];
			anIntArray1680[l++] = anIntArray1635[i];
		} else {
			int l2 = anIntArray1668[j1];
			int l3 = anIntArray1669[j1];
			int l4 = anIntArray1635[i];
			if (l1 >= 50) {
				int i6 = (50 - i2) * modelIntArray4[l1 - i2];
				anIntArray1678[l] = j + (l2 + ((anIntArray1668[i1] - l2) * i6 >> 16)) * WorldController.fov / 50;
				anIntArray1679[l] = k + (l3 + ((anIntArray1669[i1] - l3) * i6 >> 16)) * WorldController.fov / 50;
				anIntArray1680[l++] = l4 + ((anIntArray1634[i] - l4) * i6 >> 16);
			}
			if (j2 >= 50) {
				int j6 = (50 - i2) * modelIntArray4[j2 - i2];
				anIntArray1678[l] = j + (l2 + ((anIntArray1668[k1] - l2) * j6 >> 16)) * WorldController.fov / 50;
				anIntArray1679[l] = k + (l3 + ((anIntArray1669[k1] - l3) * j6 >> 16)) * WorldController.fov / 50;
				anIntArray1680[l++] = l4 + ((anIntArray1636[i] - l4) * j6 >> 16);
			}
		}
		if (j2 >= 50) {
			anIntArray1678[l] = anIntArray1665[k1];
			anIntArray1679[l] = anIntArray1666[k1];
			anIntArray1680[l++] = anIntArray1636[i];
		} else {
			int i3 = anIntArray1668[k1];
			int i4 = anIntArray1669[k1];
			int i5 = anIntArray1636[i];
			if (i2 >= 50) {
				int k6 = (50 - j2) * modelIntArray4[i2 - j2];
				anIntArray1678[l] = j + (i3 + ((anIntArray1668[j1] - i3) * k6 >> 16)) * WorldController.fov / 50;
				anIntArray1679[l] = k + (i4 + ((anIntArray1669[j1] - i4) * k6 >> 16)) * WorldController.fov / 50;
				anIntArray1680[l++] = i5 + ((anIntArray1635[i] - i5) * k6 >> 16);
			}
			if (l1 >= 50) {
				int l6 = (50 - j2) * modelIntArray4[l1 - j2];
				anIntArray1678[l] = j + (i3 + ((anIntArray1668[i1] - i3) * l6 >> 16)) * WorldController.fov / 50;
				anIntArray1679[l] = k + (i4 + ((anIntArray1669[i1] - i4) * l6 >> 16)) * WorldController.fov / 50;
				anIntArray1680[l++] = i5 + ((anIntArray1634[i] - i5) * l6 >> 16);
			}
		}
		int j3 = anIntArray1678[0];
		int j4 = anIntArray1678[1];
		int j5 = anIntArray1678[2];
		int i7 = anIntArray1679[0];
		int j7 = anIntArray1679[1];
		int k7 = anIntArray1679[2];
		if ((j3 - j4) * (k7 - j7) - (i7 - j7) * (j5 - j4) > 0) {
			Texture.aBoolean1462 = false;
			if (l == 3) {
				if (j3 < 0 || j4 < 0 || j5 < 0 || j3 > DrawingArea.centerX || j4 > DrawingArea.centerX || j5 > DrawingArea.centerX)
					Texture.aBoolean1462 = true;
				int l7;
				if (faceTypes == null)
					l7 = 0;
				else
					l7 = faceTypes[i] & 3;
				if (l7 == 0)
					if (useHighlightFlat()) {
					    Texture.drawFlatTriangle(i7, j7, k7, j3, j4, j5, Texture.overrideColor, -1, -1, -1);
					} else {
					    Texture.drawGouraudTriangle(i7, j7, k7, j3, j4, j5,
					        anIntArray1680[0], anIntArray1680[1], anIntArray1680[2]);
					}	else if (l7 == 1)
						if (useHighlightFlat()) {
						    Texture.drawFlatTriangle(i7, j7, k7, j3, j4, j5, Texture.overrideColor, -1, -1, -1);
						} else {
						    Texture.drawFlatTriangle(i7, j7, k7, j3, j4, j5,
						        modelIntArray3[anIntArray1634[i]], -1, -1, -1);
						}
					else if (l7 == 2) {
					int j8 = faceTypes[i] >> 2;
					int k9 = anIntArray1643[j8];
					int k10 = anIntArray1644[j8];
					int k11 = anIntArray1645[j8];
					if (useHighlightFlat()) {
					    Texture.drawFlatTriangle(i7, j7, k7, j3, j4, j5, Texture.overrideColor, -1, -1, -1);
					} else {
					    Texture.drawTexturedTriangle(
					        i7, j7, k7, j3, j4, j5,
					        anIntArray1680[0], anIntArray1680[1], anIntArray1680[2],
					        anIntArray1668[k9], anIntArray1668[k10], anIntArray1668[k11],
					        anIntArray1669[k9], anIntArray1669[k10], anIntArray1669[k11],
					        anIntArray1670[k9], anIntArray1670[k10], anIntArray1670[k11],
					        colors[i], -1, -1, -1
					    );
					}} else if (l7 == 3) {
					int k8 = faceTypes[i] >> 2;
					int l9 = anIntArray1643[k8];
					int l10 = anIntArray1644[k8];
					int l11 = anIntArray1645[k8];
					Texture
					 .drawTexturedTriangle(i7, j7, k7, j3, j4, j5, anIntArray1634[i], anIntArray1634[i], anIntArray1634[i], anIntArray1668[l9], anIntArray1668[l10], anIntArray1668[l11],
						anIntArray1669[l9], anIntArray1669[l10], anIntArray1669[l11], anIntArray1670[l9], anIntArray1670[l10], anIntArray1670[l11], colors[i], -1, -1, -1);
				}
			}
			if (l == 4) {
				if (j3 < 0 || j4 < 0 || j5 < 0 || j3 > DrawingArea.centerX || j4 > DrawingArea.centerX || j5 > DrawingArea.centerX || anIntArray1678[3] < 0
						 || anIntArray1678[3] > DrawingArea.centerX)
					Texture.aBoolean1462 = true;
				int i8;
				if (faceTypes == null)
					i8 = 0;
				else
					i8 = faceTypes[i] & 3;
				if (i8 == 0) {
					Texture.drawGouraudTriangle(i7, j7, k7, j3, j4, j5, anIntArray1680[0], anIntArray1680[1], anIntArray1680[2], -1, -1, -1);
					Texture.drawGouraudTriangle(i7, k7, anIntArray1679[3], j3, j5, anIntArray1678[3], anIntArray1680[0], anIntArray1680[2], anIntArray1680[3], -1, -1, -1);
					return;
				}
				if (i8 == 1) {
					int l8 = modelIntArray3[anIntArray1634[i]];
					Texture.drawFlatTriangle(i7, j7, k7, j3, j4, j5, l8, -1, -1, -1);
					Texture.drawFlatTriangle(i7, k7, anIntArray1679[3], j3, j5, anIntArray1678[3], l8, -1, -1, -1);
					return;
				}
				if (i8 == 2) {
					int i9 = faceTypes[i] >> 2;
					int i10 = anIntArray1643[i9];
					int i11 = anIntArray1644[i9];
					int i12 = anIntArray1645[i9];
					Texture
					 .drawTexturedTriangle(i7, j7, k7, j3, j4, j5, anIntArray1680[0], anIntArray1680[1], anIntArray1680[2], anIntArray1668[i10], anIntArray1668[i11], anIntArray1668[i12],
						anIntArray1669[i10], anIntArray1669[i11], anIntArray1669[i12], anIntArray1670[i10], anIntArray1670[i11], anIntArray1670[i12], colors[i], -1, -1, -1);
					Texture.drawTexturedTriangle(i7, k7, anIntArray1679[3], j3, j5, anIntArray1678[3], anIntArray1680[0], anIntArray1680[2], anIntArray1680[3], anIntArray1668[i10],
					 anIntArray1668[i11], anIntArray1668[i12], anIntArray1669[i10], anIntArray1669[i11], anIntArray1669[i12], anIntArray1670[i10], anIntArray1670[i11], anIntArray1670[i12],
					 colors[i], -1, -1, -1);
					return;
				}
				if (i8 == 3) {
					int j9 = faceTypes[i] >> 2;
					int j10 = anIntArray1643[j9];
					int j11 = anIntArray1644[j9];
					int j12 = anIntArray1645[j9];
					Texture
					 .drawTexturedTriangle(i7, j7, k7, j3, j4, j5, anIntArray1634[i], anIntArray1634[i], anIntArray1634[i], anIntArray1668[j10], anIntArray1668[j11], anIntArray1668[j12],
						anIntArray1669[j10], anIntArray1669[j11], anIntArray1669[j12], anIntArray1670[j10], anIntArray1670[j11], anIntArray1670[j12], colors[i], -1, -1, -1);
					Texture.drawTexturedTriangle(i7, k7, anIntArray1679[3], j3, j5, anIntArray1678[3], anIntArray1634[i], anIntArray1634[i], anIntArray1634[i], anIntArray1668[j10],
					 anIntArray1668[j11], anIntArray1668[j12], anIntArray1669[j10], anIntArray1669[j11], anIntArray1669[j12], anIntArray1670[j10], anIntArray1670[j11], anIntArray1670[j12],
					 colors[i], -1, -1, -1);
				}
			}
		}
	}

	public void filterTriangles() {
		for (int triangleId = 0; triangleId < triangleCount; triangleId++) {
			int l = triangleA[triangleId];
			int k1 = triangleB[triangleId];
			int j2_ = triangleC[triangleId];
			boolean b = true;
			label2:
			for (int triId = 0; triId < triangleCount; triId++) {
				if (triId == triangleId)
					continue label2;
				if (triangleA[triId] == l) {
					b = false;
					break label2;
				}
				if (triangleB[triId] == k1) {
					b = false;
					break label2;
				}
				if (triangleC[triId] == j2_) {
					b = false;
					break label2;
				}
			}
			if (b) {
				if (faceTypes != null)
					alphas[triangleId] = 255;
			}
		}
	}

	private final boolean method486(int i, int j, int k, int l, int i1, int j1, int k1, int l1) {
		if (j < k && j < l && j < i1)
			return false;
		if (j > k && j > l && j > i1)
			return false;
		if (i < j1 && i < k1 && i < l1)
			return false;
		return i <= j1 || i <= k1 || i <= l1;
	}

	  public void setTexture(final int tex,final int fromColor) {
	        //printModelColours(this);
	        int foundAmt = 0;
	        int set2 = 0;
	        for (int i = 0; i < colors.length; i++) {
	            if (fromColor == colors[i]) {
	                foundAmt++;
	            }
	        }
	        if (foundAmt == 0) {
	            return;
	        }
	        this.texturedTriangleCount = this.triangleCount;

	        if (this.faceTypes == null) {
	            this.faceTypes = new int[this.triangleCount];
	        }

	        if (this.colors == null) {
	            this.colors = new int[this.triangleCount];
	        }
	        anIntArray1643 = new int[triangleCount];
	        anIntArray1644 = new int[triangleCount];
	        anIntArray1645 = new int[triangleCount];

	        int assigned = 0;
	        for (int i = 0; i < triangleCount; i++) {
	        	 if (alphas != null) {
	        	        alphas[i] = 0; // fully visible
	        	    }
	            if (fromColor == colors[i]) {
	            	colors[i] = tex;
	                this.faceTypes[i] = 3 + set2;
	                set2 += 4;
	                this.anIntArray1643[assigned] = this.triangleA[i];
	                this.anIntArray1644[assigned] = this.triangleB[i];
	                this.anIntArray1645[assigned] = this.triangleC[i];
	                assigned++;
	            }
	        }
	    }
	  public void method1337(int j) {
			for (int k = 0; k < triangleCount; k++) {
				colors[k] = j;
			}
		}

	    public void method1338(int j) {
	        j += 100;
	        int kcolor = 0;
	        for (int k = 0; k < triangleCount; k++) {
	            kcolor = colors[k];
	            if (k + j >= 0)
	            	colors[k] = kcolor + j;
	        }
	    }

	    public void method1339(int j) {
	        j += 1;
	        for (int k = 0; k < triangleCount; k++) {
	            if (k + j >= 0)
	            	colors[k] = k + j;
	        }
	    }

	

	   


	  
	

}
