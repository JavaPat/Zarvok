package ps.disergent.client;

final class TextInput {

	private static final char[] aCharArray631 = new char[100];

	private static final Stream stream = new Stream(new byte[100]);

	public static String method525(int i, Stream stream) {
		int j = 0;
		for (int l = 0; l < i; l++) {
			int i1 = stream.readUnsignedByte();
			aCharArray631[j++] = (char) i1;
		}
		boolean flag1 = true;
		for (int k1 = 0; k1 < j; k1++) {
			char c = aCharArray631[k1];
			if (flag1 && c >= 'a' && c <= 'z') {
				aCharArray631[k1] += '\uFFE0';
				flag1 = false;
			}
			if (c == '.' || c == '!' || c == '?') {
				flag1 = true;
			}
		}
		return new String(aCharArray631, 0, j);
	}

	public static void method526(String s, Stream stream) {
		if (s.length() > 80)
			s = s.substring(0, 80);
		s = s.toLowerCase();
		for (int j = 0; j < s.length(); j++) {
			char c = s.charAt(j);
			stream.writeByte((int) c);
		}
	}

	public static String processText(String s) {
		stream.position = 0;
		method526(s, stream);
		int j = stream.position;
		stream.position = 0;
		return method525(j, stream);
	}

}
