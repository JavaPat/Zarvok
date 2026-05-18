package ps.disergent.client;

public final class VarBit {

	public static VarBit cache[];

	public int setting;

	public int low;

	public int high;

	boolean aBoolean651;

	public static void unpackConfig(StreamLoader streamLoader) {
		Stream stream = new Stream(FileUtil.readAllBytes(Signlink.findcachedir(), "raw", "osrs", "varbit.dat"));
		int cacheSize = stream.readUShort();
		if (cache == null)
			cache = new VarBit[cacheSize];
		for (int j = 0; j < cacheSize; j++) {
			if (cache[j] == null) {
				cache[j] = new VarBit();
			}
			cache[j].readValues(stream);
		}
		if (stream.position != stream.buffer.length) {
			System.out.println("varbit load mismatch");
		}
	}

	private void readValues(Stream stream) {
		int opcode = stream.readUnsignedByte();
		if(opcode == 0) {
			return;
		}
		if (opcode == 1) {
			setting = stream.readUShort();
			low = stream.readUnsignedByte();
			high = stream.readUnsignedByte();
		}
	}
}
