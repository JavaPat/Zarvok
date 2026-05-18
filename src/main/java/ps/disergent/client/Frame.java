package ps.disergent.client;

import javax.swing.JFrame;

public final class Frame {

	private static Frame[][][] animationlist = new Frame[3][15_000][0];

	public int anInt636;

	public FrameBase base;

	public int transformationCount;

	public int transformationIndices[];

	public int transformX[];

	public int transformY[];

	public int transformZ[];

	public Frame() {
	}

	public static void load(int file, byte[] array, int index) {
		try {
			Stream stream = new Stream(array);
			FrameBase skinList = new FrameBase(stream);
			int k1 = stream.readUShort();
			animationlist[index][file] = new Frame[(int) (k1 * 3)];
			int ai[] = new int[500];
			int ai1[] = new int[500];
			int ai2[] = new int[500];
			int ai3[] = new int[500];
			for (int l1 = 0; l1 < k1; l1++) {
				int i2 = stream.readUShort();
				Frame frameReader = animationlist[index][file][i2] = new Frame();

				frameReader.base = skinList;
				int j2 = stream.readUnsignedByte();
				int l2 = 0;
				int k2 = -1;
				for (int i3 = 0; i3 < j2; i3++) {
					int j3 = stream.readUnsignedByte();

					if (j3 > 0) {
						if (skinList.transformationTypes[i3] != 0) {
							for (int l3 = i3 - 1; l3 > k2; l3--) {
								if (skinList.transformationTypes[l3] != 0)
									continue;
								ai[l2] = l3;
								ai1[l2] = 0;
								ai2[l2] = 0;
								ai3[l2] = 0;
								l2++;
								break;
							}

						}
						ai[l2] = i3;
						short c = 0;
						if (skinList.transformationTypes[i3] == 3)
							c = (short) 128;

						if ((j3 & 1) != 0)
							ai1[l2] = (short) stream.readShort2();
						else
							ai1[l2] = c;
						if ((j3 & 2) != 0)
							ai2[l2] = stream.readShort2();
						else
							ai2[l2] = c;
						if ((j3 & 4) != 0)
							ai3[l2] = stream.readShort2();
						else
							ai3[l2] = c;
						k2 = i3;
						l2++;
					}
				}

				frameReader.transformationCount = l2;
				frameReader.transformationIndices = new int[l2];
				frameReader.transformX = new int[l2];
				frameReader.transformY = new int[l2];
				frameReader.transformZ = new int[l2];
				for (int k3 = 0; k3 < l2; k3++) {
					frameReader.transformationIndices[k3] = ai[k3];
					frameReader.transformX[k3] = ai1[k3];
					frameReader.transformY[k3] = ai2[k3];
					frameReader.transformZ[k3] = ai3[k3];
				}

			}
		} catch (Exception exception) {
			//XXX: exception.printStackTrace();
		}
	}

	public static void nullLoader() {
		animationlist = null;
	}

	public static Frame getOSRSHeader(int packed) {
	    int group = packed >>> 16;
	    int idx   = packed & 0xFFFF;

	    // 1) Make sure the 'group' slot exists
	    if (animationlist.length <= 2         // make sure animationlist[2] exists
	     || animationlist[2] == null
	     || group < 0 
	     || group >= animationlist[2].length) 
	    {
	        Client.instance.onDemandFetcher.method558(6, group);
	        return null;
	    }

	    // 2) Make sure that specific frame array exists and 'idx' is in-bounds
	    Frame[] frames = animationlist[2][group];
	    if (frames == null 
	     || idx < 0 
	     || idx >= frames.length) 
	    {
	        Client.instance.onDemandFetcher.method558(6, group);
	        return null;
	    }

	    // 3) Safe to return
	    return frames[idx];
	}

	public static Frame get498Header(int int1) {
		try {
			int int2 = int1 >> 16;
			int1 = int1 & 0xffff;
			if (animationlist[1][int2].length == 0) {
				Client.instance.onDemandFetcher.method558(5, int2);
				return null;
			}
			return animationlist[1][int2][int1];
		} catch (Exception ex) {
			ex.printStackTrace();
			return null;
		}
	}

	public static Frame getHeader(int int1) {
		try {
			int int2 = int1 >> 16;
			int1 = int1 & 0xffff;
			if (animationlist[0][int2].length == 0) {
				Client.instance.onDemandFetcher.method558(1, int2);
				return null;
			}
			return animationlist[0][int2][int1];
		} catch (Exception ex) {
			ex.printStackTrace();
			return null;
		}
	}

	public static boolean isInvalid(int i) {
		return i == -1;
	}

}
