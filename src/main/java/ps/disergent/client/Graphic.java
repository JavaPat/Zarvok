package ps.disergent.client;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

public final class Graphic {

	public static MRUNodes aMRUNodes_415 = new MRUNodes(30);

	private static Graphic cache[];

	private static Graphic cache474[];

	private static Graphic cacheOSRS[];

	private final int[] originalModelColours;

	private final int[] modifiedModelColours;

	public boolean oldschool;

	public int modelId;

	public Animation animation;

	public int resizeXY;

	public int resizeZ;

	public int rotation;

	public int modelBrightness;

	public int modelShadow;

	private int anInt404;

	private int animationId;

	private Graphic() {
		animationId = -1;
		originalModelColours = new int[6];
		modifiedModelColours = new int[6];
		resizeXY = 128;
		resizeZ = 128;
		oldschool = false;
	}
	// Creates or clones a gfx in the 317 cache[] range (id < 20_000), then tweaks fields.
	private static void createOrCloneGfx317(int newId, int baseId, int newModelId,
	                                        int resizeXY, int resizeZ, int rotation,
	                                        int ambient, int contrast) {
	    if (cache == null) return;

	    // Ensure capacity up to newId
	    if (newId >= cache.length) {
	        // grow to next power-of-two-ish
	        int newLen = Math.max(newId + 1, cache.length * 2);
	        Graphic[] grown = new Graphic[newLen];
	        System.arraycopy(cache, 0, grown, 0, cache.length);
	        cache = grown;
	    }

	    Graphic base = null;
	    if (baseId >= 0 && baseId < cache.length) base = cache[baseId];
	    if (base == null) {
	        base = new Graphic(); // blank if base missing
	        base.anInt404 = baseId;
	    }

	    Graphic g = cloneOf(base);
	    g.anInt404 = newId;
	    g.oldschool = false;            // stays in 317 cache path
	    g.modelId = newModelId;         // << your item model here (e.g., 70473)
	    if (g.animation == null && base.animation != null) {
	        g.animation = base.animation;
	    }
	    g.animationId = base.animationId; // direct copy
	    if (resizeXY > 0) g.resizeXY = resizeXY;
	    if (resizeZ  > 0) g.resizeZ  = resizeZ;
	    g.rotation = rotation;
	    g.modelBrightness = ambient;
	    g.modelShadow = contrast;

	    cache[newId] = g;
	}

	// Shallow clone of a Graphic's fields (enough for model/anim/size/orient/tints).
	private static Graphic cloneOf(Graphic src) {
	    Graphic g = new Graphic();
	    g.oldschool = src.oldschool;
	    g.modelId = src.modelId;
	    g.animation = src.animation;
	    g.resizeXY = src.resizeXY;
	    g.resizeZ = src.resizeZ;
	    g.rotation = src.rotation;
	    g.modelBrightness = src.modelBrightness;
	    g.modelShadow = src.modelShadow;

	    // Copy recolors
	    for (int i = 0; i < 6; i++) {
	        g.originalModelColours[i] = src.originalModelColours[i];
	        g.modifiedModelColours[i] = src.modifiedModelColours[i];
	    }
	    return g;
	}

	// 👉 Put your custom gfx definitions here.
	private static void applyCustomOverrides() {
		
	    // Clone gfx 1855 (Morrigan javelin flight) to 8600 and swap model to your Atlatl dart (70473).
	    // Tweak scale/rotation if needed.
	    createOrCloneGfx317(
	        8600,     // new gfx id you will use in code
	        1855,     // base gfx to clone (keeps same animation)
	        70473,    // NEW model id (Atlatl dart item model)
	        128,      // resizeXY (128 = 1.0x)
	        128,      // resizeZ
	        0,        // rotation (try 0/90/180/270 if it flies sideways)
	        0,        // ambient (brightness)
	        0         // contrast (shadow)
	    );

	    // (Optional) impact effect: clone 1856/another burst to 8601
	    // createOrCloneGfx317(8601, 1856, 70473, 110, 110, 0, 0, 0);
	}

	public static void unpackConfig(StreamLoader streamLoader) {
	
		Stream stream = new Stream(streamLoader.getDataForName("spotanim.dat"));
		int length = stream.readUShort();
		if (cache == null)
			cache = new Graphic[5_000];
		for (int j = 0; j < length; j++) {
			if (cache[j] == null)
				cache[j] = new Graphic();
			cache[j].anInt404 = j;
			cache[j].readValues(stream);
		}

		stream = new Stream(FileUtil.readAllBytes(Signlink.findcachedir(), "raw", "spotanim.dat"));
		length = stream.readUShort();
		if (cache474 == null)
			cache474 = new Graphic[length];
		for (int j = 0; j < length; j++) {
			if (cache474[j] == null)
				cache474[j] = new Graphic();
			cache474[j].anInt404 = j;
			cache474[j].readValues474(stream);
		}

		stream = new Stream(FileUtil.readAllBytes(Signlink.findcachedir(), "raw", "osrs", "spotanim.dat"));
		length = stream.readUShort();
		if (cacheOSRS == null)
			cacheOSRS = new Graphic[length];
		for (int j = 0; j < length; j++) {
			if (cacheOSRS[j] == null)
				cacheOSRS[j] = new Graphic();
			cacheOSRS[j].anInt404 = j;
			cacheOSRS[j].readValuesOSRS(stream);
			cacheOSRS[j].oldschool = true;
		}
		 applyCustomOverrides();
		 registerAtlatlGfx();
		try {
		    Graphic g = cache[1855];
		    if (g != null) {
		        g.modelId = 70473;     // your Atlatl model
		        g.resizeXY = 128;
		        g.resizeZ  = 128;
		        g.rotation = 0;
		        g.oldschool = true;    // <-- important in many mixed caches
		        System.out.println("[GFX] 1855 overridden to model 70473 (oldschool=true)");
		    } else {
		        System.out.println("[GFX] cache[1855] is null");
		    }
		} catch (Throwable t) {
		    t.printStackTrace();
		} 
	}

	private static void registerAtlatlGfx() {
	    int flightId = 4990;     // within 0..4999
	    int impactId = 4991;     // within 0..4999
	    int baseFlight = 1855;   // Morrigan’s javelin flight
	    int baseImpact = 1856;   // compatible impact burst (or pick another)
	    int atlatlModel = 70473; // your 317-bank model id

	    if (cache == null) return;

	    Graphic baseF = (baseFlight >= 0 && baseFlight < cache.length) ? cache[baseFlight] : null;
	    Graphic baseI = (baseImpact >= 0 && baseImpact < cache.length) ? cache[baseImpact] : null;
	    if (baseF == null) { System.out.println("[GFX] Missing base flight " + baseFlight); return; }
	    if (baseI == null) { System.out.println("[GFX] Missing base impact " + baseImpact); return; }

	    // Flight (4990)
	    Graphic gF = new Graphic();
	    gF.anInt404 = flightId;
	    gF.oldschool = false;      // <- important (317 bank)
	    gF.modelId = atlatlModel;
	    gF.animation = baseF.animation;
	    gF.resizeXY = baseF.resizeXY;
	    gF.resizeZ  = baseF.resizeZ;
	    gF.rotation = baseF.rotation;       // tweak if sideways (0/90/180/270)
	    gF.modelBrightness = baseF.modelBrightness;
	    gF.modelShadow     = baseF.modelShadow;
	    for (int i = 0; i < 6; i++) { gF.originalModelColours[i] = baseF.originalModelColours[i]; gF.modifiedModelColours[i] = baseF.modifiedModelColours[i]; }
	    cache[flightId] = gF;

	    // Impact (4991)
	    Graphic gI = new Graphic();
	    gI.anInt404 = impactId;
	    gI.oldschool = false;      // <- 317 bank
	    gI.modelId = atlatlModel;  // can reuse the dart, or use a small spark model you have
	    gI.animation = baseI.animation;
	    gI.resizeXY = baseI.resizeXY;
	    gI.resizeZ  = baseI.resizeZ;
	    gI.rotation = baseI.rotation;
	    gI.modelBrightness = baseI.modelBrightness;
	    gI.modelShadow     = baseI.modelShadow;
	    for (int i = 0; i < 6; i++) { gI.originalModelColours[i] = baseI.originalModelColours[i]; gI.modifiedModelColours[i] = baseI.modifiedModelColours[i]; }
	    cache[impactId] = gI;

	    // quick sanity
	    try {
	        Model m = Model.getModel(atlatlModel, 0, 0);
	        System.out.println("[GFX] Atlatl: models loaded=" + (m != null) + " (317)");
	    } catch (Throwable t) {
	        System.out.println("[GFX] Atlatl model " + atlatlModel + " not in 317 bank");
	    }
	}


	public static Graphic lookup(Renderable animable, int id) {
		if (id >= 20_000) {
			if (id - 20_000 >= cacheOSRS.length)
				return cacheOSRS[0];
			return cacheOSRS[id - 20_000];
		}

		if (id >= cache.length || cache[id] == null) {
			System.err.println("No gfx: " + id);
			return cache[0];
		}

		return cache[id];
	}

	public static void nullLoader() {
		cache = null;
		cache474 = null;
		cacheOSRS = null;
	}

	public void readValuesOSRS(Stream stream) {
		do {
			int opcode = stream.readUnsignedByte();
			 if (opcode == 0) {
		            // print here just before returning
		           // System.out.println("GFX OSRS " + anInt404 + " -> modelId=" + modelId + " animationId=" + animationId);
		            return;
		        }
			if (opcode == 1)
				modelId = stream.readUShort();
			else if (opcode == 2) {
				animationId = stream.readUShort();
				if (Animation.animsOSRS() != null && animationId < Animation.animsOSRS().length) {
					animation = Animation.animsOSRS()[animationId];
				}
			} else if (opcode == 4)
				resizeXY = stream.readUShort();
			else if (opcode == 5)
				resizeZ = stream.readUShort();
			else if (opcode == 6)
				rotation = stream.readUShort();
			else if (opcode == 7)
				modelBrightness = stream.readUShort();
			else if (opcode == 8)
				modelShadow = stream.readUShort();
			else if (opcode == 40) {
				int size = stream.readUnsignedByte();
				for (int k = 0; k < size; k++) {
					originalModelColours[k] = stream.readUShort();
					modifiedModelColours[k] = stream.readUShort();
				}
			} else
				System.out.println("Error unrecognised spotanim config code: " + opcode);
		} while (true);
		
	}

	public void readValues474(Stream stream) {
		do {
			int i = stream.readUnsignedByte();
			if (i == 0) {
	            // print here just before returning
	          //  System.out.println("GFX 474 " + anInt404 + " -> modelId=" + modelId + " animationId=" + animationId);
	            return;
	        }
			if (i == 1)
				modelId = stream.readUShort();
			else if (i == 2) {
				animationId = stream.readUShort();
				if (Animation.animsOSRS() != null && animationId < Animation.animsOSRS().length)
					animation = Animation.animsOSRS()[animationId];
			} else if (i == 4)
				resizeXY = stream.readUShort();
			else if (i == 5)
				resizeZ = stream.readUShort();
			else if (i == 6)
				rotation = stream.readUShort();
			else if (i == 7)
				modelBrightness = stream.readUnsignedByte();
			else if (i == 8)
				modelShadow = stream.readUnsignedByte();
			else if (i == 40) {
				int j = stream.readUnsignedByte();
				for (int k = 0; k < j; k++) {
					originalModelColours[k] = stream.readUShort();
					modifiedModelColours[k] = stream.readUShort();
				}
			} else
				System.out.println("Error unrecognised spotanim config code: " + i);
		} while (true);
	}

	public void readValues(Stream stream) {
		do {
			int i = stream.readUnsignedByte();
			if (i == 0) {
	            // print here just before returning
	//	Graphic.dumpAll();
	//      System.out.println("GFX " + anInt404 + " -> modelId=" + modelId + " animationId=" + animationId);
	            return;
	        }
			if (i == 1)
				modelId = stream.readUShort();
			else if (i == 2) {
				animationId = stream.readUShort();
				if (Animation.anims() != null && animationId < Animation.anims().length) {
					animation = Animation.anims()[animationId];
				} else {
					System.out.println("no forcedAnimationId for: " + anInt404);
				}
			} else if (i == 4)
				resizeXY = stream.readUShort();
			else if (i == 5)
				resizeZ = stream.readUShort();
			else if (i == 6)
				rotation = stream.readUShort();
			else if (i == 7)
				modelBrightness = stream.readUnsignedByte();
			else if (i == 8)
				modelShadow = stream.readUnsignedByte();
			else if (i == 40) {
				int j = stream.readUnsignedByte();
				for (int k = 0; k < j; k++) {
					originalModelColours[k] = stream.readUShort();
					modifiedModelColours[k] = stream.readUShort();
				}
			} else
				System.out.println("Error unrecognised spotanim config code: " + i);
		} while (true);
	}

	public static void dumpAll() {
	    dumpCache("317", cache, 0);
	    dumpCache("474", cache474, 0);
	    dumpCache("OSRS", cacheOSRS, 20000); // OSRS lookup uses +20000 offset
	}

	private static void dumpCache(String name, Graphic[] cache, int idOffset) {
	    if (cache == null) return;
	    try {
	        File file = new File(Signlink.findcachedir() + "gfx_dump_" + name + ".txt");
	        try (PrintWriter out = new PrintWriter(new FileWriter(file))) {
	            for (int i = 0; i < cache.length; i++) {
	                Graphic g = cache[i];
	                if (g == null) continue;
	                int actualId = i + idOffset;
	                out.println("[" + name + "] GFX " + actualId + 
	                            " -> modelId=" + g.modelId + 
	                            " animationId=" + g.animationId);
	            }
	        }
	        System.out.println("Dumped " + name + " GFX definitions to gfx_dump_" + name + ".txt");
	    } catch (IOException e) {
	        e.printStackTrace();
	    }
	}

	public Model getModel() {
		Model model = (Model) aMRUNodes_415.insertFromCache(anInt404 + (oldschool ? 30_000 : 0));
		if (model != null)
			return model;
		model = Model.getModel(modelId, oldschool ? 7 : 0, oldschool ? 2 : 0);
		if (model == null)
			return null;
		for (int i = 0; i < 6; i++) {
			if (originalModelColours[0] != 0) {
				model.setColors(originalModelColours[i], modifiedModelColours[i]);
			}
		}

		aMRUNodes_415.removeFromCache(model, anInt404 + (oldschool ? 30_000 : 0));
		return model;
	}

}
