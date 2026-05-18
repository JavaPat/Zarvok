package ps.disergent.client;

public final class FrameBase {

	public final int[] transformationTypes;

	public final int[][] groups;

	public FrameBase(Stream stream) {
		int amt = stream.readUShort();
		transformationTypes = new int[amt];
		groups = new int[amt][];
		for (int j = 0; j < amt; j++)
			transformationTypes[j] = stream.readUShort();

		for (int j = 0; j < amt; j++)
			groups[j] = new int[stream.readUShort()];

		for (int j = 0; j < amt; j++)
			for (int l = 0; l < groups[j].length; l++)
				groups[j][l] = stream.readUShort();

	}
}
