package ps.disergent.client;

import java.math.BigInteger;

public final class Stream extends Cacheable {

	private static final int[] BIT_MASKS = {0, 1, 3, 7, 15, 31, 63, 127, 255, 511, 1023, 2047, 4095, 8191, 16383, 32767, 65535, 0x1ffff, 0x3ffff, 0x7ffff, 0xfffff, 0x1fffff,
	 0x3fffff, 0x7fffff, 0xffffff, 0x1ffffff, 0x3ffffff, 0x7ffffff, 0xfffffff, 0x1fffffff, 0x3fffffff, 0x7fffffff, -1
	};

	public byte[] buffer;

	public int position;

	public int bitPosition;

	public ISAACRandomGen encryption;

	public Stream(byte[] buffer) {
		this.buffer = buffer;
		position = 0;
	}

	public static Stream create() {
		return new Stream(new byte[5000]);
	}

	public int readShort2() {
		position += 2;
		int i = ((buffer[position - 2] & 0xff) << 8) + (buffer[position - 1] & 0xff);
		if(i > 32767)
			i -= 65537;
		return i;
	}

	final int v(int i) {
		position += 3;
		return (0xff & buffer[position - 3] << 16) + (0xff & buffer[position - 2] << 8) + (0xff & buffer[position - 1]);
	}

	public int readUSmart2() {
		int baseVal = 0;
		int lastVal = 0;
		while ((lastVal = readSmart()) == 32767) {
			baseVal += 32767;
		}
		return baseVal + lastVal;
	}

	public String readNewString() {
		int i = position;
		while (buffer[position++] != 0)
			;
		return new String(buffer, i, position - i - 1);
	}

	public void createFrame(int i) {
		buffer[position++] = (byte) (i + encryption.getNextKey());
	}

	public void writeByte(int i) {
		buffer[position++] = (byte) i;
	}

	public void writeWord(int i) {
		buffer[position++] = (byte) (i >> 8);
		buffer[position++] = (byte) i;
	}

	public void method400(int i) {
		buffer[position++] = (byte) i;
		buffer[position++] = (byte) (i >> 8);
	}

	public void writeDWordBigEndian(int i) {
		buffer[position++] = (byte) (i >> 16);
		buffer[position++] = (byte) (i >> 8);
		buffer[position++] = (byte) i;
	}

	public void writeDWord(int i) {
		buffer[position++] = (byte) (i >> 24);
		buffer[position++] = (byte) (i >> 16);
		buffer[position++] = (byte) (i >> 8);
		buffer[position++] = (byte) i;
	}

	public void method403(int j) {
		buffer[position++] = (byte) j;
		buffer[position++] = (byte) (j >> 8);
		buffer[position++] = (byte) (j >> 16);
		buffer[position++] = (byte) (j >> 24);
	}

	public void writeQWord(long l) {
		buffer[position++] = (byte) (int) (l >> 56);
		buffer[position++] = (byte) (int) (l >> 48);
		buffer[position++] = (byte) (int) (l >> 40);
		buffer[position++] = (byte) (int) (l >> 32);
		buffer[position++] = (byte) (int) (l >> 24);
		buffer[position++] = (byte) (int) (l >> 16);
		buffer[position++] = (byte) (int) (l >> 8);
		buffer[position++] = (byte) (int) l;
	}

	public void writeString(String s) {
		System.arraycopy(s.getBytes(), 0, buffer, position, s.length());
		position += s.length();
		buffer[position++] = 10;
	}

	public void writeBytes(byte abyte0[], int i, int j) {
		for (int k = j; k < j + i; k++)
			buffer[position++] = abyte0[k];
	}

	public void writeBytes(int i) {
		buffer[position - i - 1] = (byte) i;
	}

	public int nglb() {
		return -buffer[position++] & 0xff;
	}

	public int readUnsignedByte() {
		return buffer[position++] & 0xff;
	}

	public byte readSignedByte() {
		return buffer[position++];
	}

	public int readWordBigEndian() {
		position += 2;
		return ((buffer[position - 1] & 0xff) << 8) + (buffer[position - 2] - 128 & 0xff);
	}

	public int readRuseShortA() {
		position += 2;
		return ((buffer[position - 2] & 0xff) << 8) + (buffer[position - 1] - 128 & 0xff);
	}

	public int readUShort() {
		position += 2;
		return ((buffer[position - 2] & 0xff) << 8) + (buffer[position - 1] & 0xff);
	}

	public int readSignedWord() {
		position += 2;
		int i = ((buffer[position - 2] & 0xff) << 8) + (buffer[position - 1] & 0xff);
		if (i > 32767)
			i -= 0x10000;
		return i;
	}

	public int read3Bytes() {
		position += 3;
		return ((buffer[position - 3] & 0xff) << 16) + ((buffer[position - 2] & 0xff) << 8) + (buffer[position - 1] & 0xff);
	}

	public int readInt() {
		position += 4;
		return ((buffer[position - 4] & 0xff) << 24) + ((buffer[position - 3] & 0xff) << 16) + ((buffer[position - 2] & 0xff) << 8) + (buffer[position - 1] & 0xff);
	}

	public long readQWord() {
		long l = (long) readInt() & 0xffffffffL;
		long l1 = (long) readInt() & 0xffffffffL;
		return (l << 32) + l1;
	}

	public String readString() {
		int i = position;
		while (buffer[position++] != 10)
			;
		return new String(buffer, i, position - i - 1);
	}

	public int readShort() {
		position += 2;
		return ((buffer[position - 2] & 0xff) << 8) + (buffer[position - 1] & 0xff);
	}

	public byte[] readBytes() {
		int i = position;
		while (buffer[position++] != 10)
			;
		byte abyte0[] = new byte[position - i - 1];
		System.arraycopy(buffer, i, abyte0, 0, position - 1 - i);
		return abyte0;
	}

	public void readBytes(int i, int j, byte abyte0[]) {
		for (int l = j; l < j + i; l++) {
			abyte0[l] = buffer[position++];
		}
	}

	public void initBitAccess() {
		bitPosition = position * 8;
	}

	public int readBits(int i) {
		int k = bitPosition >> 3;
		int l = 8 - (bitPosition & 7);
		int i1 = 0;
		bitPosition += i;
		for (; i > l; l = 8) {
			i1 += (buffer[k++] & BIT_MASKS[l]) << i - l;
			i -= l;
		}
		if (i == l) {
			i1 += buffer[k] & BIT_MASKS[l];
		} else {
			i1 += buffer[k] >> l - i & BIT_MASKS[i];
		}
		return i1;
	}

	public void finishBitAccess() {
		position = (bitPosition + 7) / 8;
	}

	public int method421() {
		int i = buffer[position] & 0xff;
		if (i < 128) {
			return readUnsignedByte() - 64;
		} else {
			return readUShort() - 49152;
		}
	}

	public int readSmart() {
		int i = buffer[position] & 0xff;
		if (i < 128) {
			return readUnsignedByte();
		} else {
			return readUShort() - 32768;
		}
	}

	public void doKeys() {
		int i = position;
		position = 0;
		byte abyte0[] = new byte[i];
		readBytes(i, 0, abyte0);
		BigInteger biginteger2 = new BigInteger(abyte0);
		BigInteger biginteger3 = biginteger2;//.modPow(RSA_EXPONENT, RSA_MODULUS);
		byte abyte1[] = biginteger3.toByteArray();
		position = 0;
		writeByte(abyte1.length);
		writeBytes(abyte1, abyte1.length, 0);
	}

	public int readByteS() {
		return 128 - buffer[position++] & 0xff;
	}

	public void method424(int i) {
		buffer[position++] = (byte) (-i);
	}

	public void method425(int j) {
		buffer[position++] = (byte) (128 - j);
	}

	public int readUByteA() {
		return buffer[position++] - 128 & 0xff;
	}

	public int method427() {
		return -buffer[position++] & 0xff;
	}

	public int readUByteS() {
		return 128 - buffer[position++] & 0xff;
	}

	public byte method429() {
		return (byte) (-buffer[position++]);
	}

	public byte method430() {
		return (byte) (128 - buffer[position++]);
	}

	public void writeShort(int i) {
		buffer[position++] = (byte) i;
		buffer[position++] = (byte) (i >> 8);
	}

	public void writeShort1(int i) { // writes a short packet
		buffer[position++] = (byte) (i >> 8);
		buffer[position++] = (byte) i;
	}

	public void method432(int j) {
		buffer[position++] = (byte) (j >> 8);
		buffer[position++] = (byte) (j + 128);
	}

	public void method433(int j) {
		buffer[position++] = (byte) (j + 128);
		buffer[position++] = (byte) (j >> 8);
	}

	public int readLEUShort() {
		position += 2;
		return ((buffer[position - 1] & 0xff) << 8) + (buffer[position - 2] & 0xff);
	}

	public int method435() {
		position += 2;
		return ((buffer[position - 2] & 0xff) << 8) + (buffer[position - 1] - 128 & 0xff);
	}

	public int method436() {
		position += 2;
		return ((buffer[position - 1] & 0xff) << 8) + (buffer[position - 2] - 128 & 0xff);
	}

	public int ig2() {
		position += 2;
		return ((buffer[position - 1] & 0xff) << 8) + (buffer[position - 2] & 0xff);
	}

	public int method437() {
		position += 2;
		int j = ((buffer[position - 1] & 0xff) << 8) + (buffer[position - 2] & 0xff);
		if (j > 32767)
			j -= 0x10000;
		return j;
	}

	public int method438() {
		position += 2;
		int j = ((buffer[position - 1] & 0xff) << 8) + (buffer[position - 2] - 128 & 0xff);
		if (j > 32767)
			j -= 0x10000;
		return j;
	}

	public int method439() {
		position += 4;
		return ((buffer[position - 2] & 0xff) << 24) + ((buffer[position - 1] & 0xff) << 16) + ((buffer[position - 4] & 0xff) << 8) + (buffer[position - 3] & 0xff);
	}

	public int method440() {
		position += 4;
		return ((buffer[position - 3] & 0xff) << 24) + ((buffer[position - 4] & 0xff) << 16) + ((buffer[position - 1] & 0xff) << 8) + (buffer[position - 2] & 0xff);
	}

	public void method441(int i, byte abyte0[], int j) {
		for (int k = (i + j) - 1; k >= i; k--) {
			buffer[position++] = (byte) (abyte0[k] + 128);
		}
	}

	public void method442(int i, int j, byte abyte0[]) {
		for (int k = (j + i) - 1; k >= j; k--) {
			abyte0[k] = buffer[position++];
		}
	}

	public void skip(int offset) {
		this.position += offset;
	}
}
