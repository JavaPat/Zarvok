package ps.disergent.client;
// Decompiled by Jad v1.5.8f. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 


public final class IdentityKit {

	public static boolean pack = false;

	public static int length;

	public static IdentityKit cache[];

	private final int[] oldColors;

	private final int[] newColors;

	private final int[] anIntArray661 = {-1, -1, -1, -1, -1
	};

	public int anInt657;

	public boolean aBoolean662;

	private int[] modelArray;

	private IdentityKit() {
		anInt657 = -1;
		oldColors = new int[6];
		newColors = new int[6];
		aBoolean662 = false;
	}

	public static void unpackConfig(StreamLoader streamLoader) {
		Stream stream = new Stream(streamLoader.getDataForName("idk.dat"));
		length = stream.readUShort();
		if (cache == null)
			cache = new IdentityKit[length];
		for (int j = 0; j < length; j++) {
			if (cache[j] == null)
				cache[j] = new IdentityKit();
			cache[j].readValues(stream);
		}

		if (pack) {
			for (int k = 0; k < cache.length; k++) {
				if (cache[k] != null && cache[k].modelArray != null) {
					for (int model : cache[k].modelArray) {
						if (model > -1) {
							Client.instance.packModel(model, 5);
						}
					}

					for (int model : cache[k].anIntArray661) {
						if (model > -1) {
							Client.instance.packModel(model, 5);
						}
					}
				}
			}
		}
	}

	private void readValues(Stream stream) {
		do {
			int i = stream.readUnsignedByte();
			if (i == 0)
				return;
			if (i == 1)
				anInt657 = stream.readUnsignedByte();
			else if (i == 2) {
				int j = stream.readUnsignedByte();
				modelArray = new int[j];
				for (int k = 0; k < j; k++)
					modelArray[k] = stream.readUShort();

			} else if (i == 3)
				aBoolean662 = true;
			else if (i >= 40 && i < 50)
				oldColors[i - 40] = stream.readUShort();
			else if (i >= 50 && i < 60)
				newColors[i - 50] = stream.readUShort();
			else if (i >= 60 && i < 70)
				anIntArray661[i - 60] = stream.readUShort();
			else
				System.out.println("Error unrecognised config code: " + i);
		} while (true);
	}

	public boolean bodyModelExists(boolean forcenew) {
		if (modelArray == null)
			return true;
		boolean flag = true;
		for (int j = 0; j < modelArray.length; j++)
			if (!Model.loaded(modelArray[j], !forcenew ? 4 : 0, !forcenew ? 1 : 0))
				flag = false;

		return flag;
	}

	public Model getModel(boolean forcenew) {
		if (modelArray == null)
			return null;
		Model models[] = new Model[modelArray.length];
		for (int i = 0; i < modelArray.length; i++)
			models[i] = Model.getModel(modelArray[i], !forcenew ? 4 : 0, !forcenew ? 1 : 0);

		Model model;
		if (models.length == 1)
			model = models[0];
		else
			model = new Model(models.length, models);
		for (int index = 0; index < 6; index++) {
			if (oldColors[index] == 0)
				break;
			model.setColors(oldColors[index], newColors[index]);
		}

		return model;
	}
}
