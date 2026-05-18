package ps.disergent.client;

import java.nio.ByteBuffer;

/**
 * Created by Ryley Kimmel on 1/30/2017.
 */
public final class Floors {
	private static final boolean SNOW = false;

	public static final class OSRSFloor {
		public static OSRSFloor[] overlays;
		public static OSRSFloor[] underlays;

		public int texture;
		public int rgb;
		public boolean occlude;
		public int anotherRgb;

		public int hue;
		public int saturation;
		public int lumiance;

		public int anotherHue;
		public int anotherSaturation;
		public int anotherLuminance;

		public int weightedHue;
		public int chroma;
		public int colour;

		private OSRSFloor() {
			texture = -1;
			occlude = true;
		}

		public static void unpackConfig() {
			ByteBuffer buffer = ByteBuffer.wrap(FileUtil.readAllBytes(Signlink.findcachedir(), "raw", "osrs", "flo.dat"));
			int underlayAmount = buffer.getShort();
			underlays = new OSRSFloor[underlayAmount];

			System.out.println(String.format("Loaded: %d underlays", underlayAmount));

			for (int i = 0; i < underlayAmount; i++) {
				if (underlays[i] == null) {
					underlays[i] = new OSRSFloor();
				}
				underlays[i].readValuesUnderlay(buffer);
				underlays[i].generateHsl(true);
			}
			int overlayAmount = buffer.getShort();

			System.out.println(String.format("Loaded: %d overlays", overlayAmount));

			overlays = new OSRSFloor[overlayAmount];
			for (int i = 0; i < overlayAmount; i++) {
				if (overlays[i] == null) {
					overlays[i] = new OSRSFloor();
				}
				overlays[i].readValuesOverlay(buffer);
				overlays[i].generateHsl(false);
			}
		}

		private void generateHsl(boolean isUnderlay) {
			if (anotherRgb != -1) {
				rgbToHsl(anotherRgb);
				anotherHue = hue;
				anotherSaturation = saturation;
				anotherLuminance = lumiance;
			}
			int color = isUnderlay && SNOW ? 0xFFFFFF : rgb;
			rgbToHsl(color);
		}

		private void readValuesUnderlay(ByteBuffer buffer) {
			for (; ; ) {
				int opcode = buffer.get();
				if (opcode == 0) {
					break;
				} else if (opcode == 1) {
					rgb = ((buffer.get() & 0xff) << 16) + ((buffer.get() & 0xff) << 8) + (buffer.get() & 0xff);
				} else {
					System.out.println("Error unrecognised underlay code: " + opcode);
				}
			}
		}

		private void readValuesOverlay(ByteBuffer buffer) {
			for (; ; ) {
				int opcode = buffer.get();
				if (opcode == 0) {
					break;
				} else if (opcode == 1) {
					rgb = ((buffer.get() & 0xff) << 16) + ((buffer.get() & 0xff) << 8) + (buffer.get() & 0xff);
				} else if (opcode == 2) {
					texture = buffer.get() & 0xff;
				} else if (opcode == 5) {
					occlude = false;
				} else if (opcode == 7) {
					anotherRgb = ((buffer.get() & 0xff) << 16) + ((buffer.get() & 0xff) << 8) + (buffer.get() & 0xff);
				} else {
					System.out.println("Error unrecognised overlay code: " + opcode);
				}
			}
		}

		private void rgbToHsl(int rgb) {
			double r = (rgb >> 16 & 0xff) / 256.0;
			double g = (rgb >> 8 & 0xff) / 256.0;
			double b = (rgb & 0xff) / 256.0;
			double min = r;
			if (g < min) {
				min = g;
			}
			if (b < min) {
				min = b;
			}
			double max = r;
			if (g > max) {
				max = g;
			}
			if (b > max) {
				max = b;
			}
			double h = 0.0;
			double s = 0.0;
			double l = (min + max) / 2.0;
			if (min != max) {
				if (l < 0.5) {
					s = (max - min) / (max + min);
				}
				if (l >= 0.5) {
					s = (max - min) / (2.0 - max - min);
				}
				if (r == max) {
					h = (g - b) / (max - min);
				} else if (g == max) {
					h = 2.0 + (b - r) / (max - min);
				} else if (b == max) {
					h = 4.0 + (r - g) / (max - min);
				}
			}
			h /= 6.0;
			hue = (int) (h * 256.0);
			saturation = (int) (s * 256.0);
			lumiance = (int) (l * 256.0);
			if (saturation < 0) {
				saturation = 0;
			} else if (saturation > 255) {
				saturation = 255;
			}
			if (lumiance < 0) {
				lumiance = 0;
			} else if (lumiance > 255) {
				lumiance = 255;
			}
			if (l > 0.5) {
				chroma = (int) ((1.0 - l) * s * 512.0);
			} else {
				chroma = (int) (l * s * 512.0);
			}
			if (chroma < 1) {
				chroma = 1;
			}
			weightedHue = (int) (h * chroma);
			colour = hslToRgb(hue, saturation, lumiance);
		}

		private final static int hslToRgb(int h, int s, int l) {
			if (l > 179) {
				s /= 2;
			}
			if (l > 192) {
				s /= 2;
			}
			if (l > 217) {
				s /= 2;
			}
			if (l > 243) {
				s /= 2;
			}
			return (h / 4 << 10) + (s / 32 << 7) + l / 2;
		}
	}

	public static final class OverLayFlo317 {
		public static OverLayFlo317[] overLayFlo317s;

		public boolean aBoolean393;// To add

		public int textureId = -1;

		public int rgb;

		public boolean boolean_5;

		public int anotherRgb;

		public int int_9;

		public boolean boolean_10;

		public int int_11;

		public boolean boolean_12;

		public int int_13;

		public int int_14;

		public int int_15;

		public int int_16;

		/**
		 * Hsl
		 */
		public int hue;

		public int saturation;

		public int luminance;

		public int anotherHue;

		public int anotherSaturation;

		public int anotherLuminance;

		public int anInt397;

		public int anInt398;

		public int anInt399;

		public static void unpackConfig(StreamLoader streamLoader) {
			ByteBuffer bb = ByteBuffer.wrap(streamLoader.getDataForName("flo2.dat"));
			int count = bb.getShort();
			overLayFlo317s = new OverLayFlo317[count];
			for (int i = 0; i < count; i++) {
				if (overLayFlo317s[i] == null) {
					overLayFlo317s[i] = new OverLayFlo317();
				}
				overLayFlo317s[i].parse(bb);
				overLayFlo317s[i].generateHsl();
			}
		}

		public void generateHsl() {
			if (this.anotherRgb != -1) {
				this.rgbToHsl(this.anotherRgb);
				this.anotherHue = this.hue;
				this.anotherSaturation = this.saturation;
				this.anotherLuminance = this.luminance;
			}
			this.rgbToHsl(this.rgb);
		}

		private void parse(ByteBuffer byteBuffer) {
			for (; ; ) {
				int attributeId = byteBuffer.get();
				if (attributeId == 0) {
					break;
				} else if (attributeId == 1) {
					rgb = ((byteBuffer.get() & 0xff) << 16) + ((byteBuffer.get() & 0xff) << 8) + (byteBuffer.get() & 0xff);
				} else if (attributeId == 2) {
					textureId = byteBuffer.get() & 0xff;
				} else if (attributeId == 3) {
					textureId = byteBuffer.getShort() & 0xffff;
					if (textureId == 65535) {
						textureId = -1;
					}
				} else if (attributeId == 4) {

				} else if (attributeId == 5) {
					boolean_5 = false;
				} else if (attributeId == 6) {

				} else if (attributeId == 7) {
					anotherRgb = ((byteBuffer.get() & 0xff) << 16) + ((byteBuffer.get() & 0xff) << 8) + (byteBuffer.get() & 0xff);
				} else if (attributeId == 8) {

				} else if (attributeId == 9) {
					int_9 = byteBuffer.getShort() & 0xffff;
				} else if (attributeId == 10) {
					boolean_10 = false;
				} else if (attributeId == 11) {
					int_11 = byteBuffer.get() & 0xff;
				} else if (attributeId == 12) {
					boolean_12 = true;
				} else if (attributeId == 13) {
					int_13 = ((byteBuffer.get() & 0xff) << 16) + ((byteBuffer.get() & 0xff) << 8) + (byteBuffer.get() & 0xff);
				} else if (attributeId == 14) {
					int_14 = byteBuffer.get() & 0xff;
				} else if (attributeId == 15) {
					int_15 = byteBuffer.getShort() & 0xffff;
					if (int_15 == 65535) {
						int_15 = -1;
					}
				} else if (attributeId == 16) {
					int_16 = byteBuffer.get() & 0xff;
				} else {
					System.err.println("[OverlayFloor] Missing AttributeId: " + attributeId);
				}
			}
		}

		private void rgbToHsl(int arg0) {
			double d = (arg0 >> 16 & 0xff) / 256.0;
			double d_5_ = (arg0 >> 8 & 0xff) / 256.0;
			double d_6_ = (arg0 & 0xff) / 256.0;
			double d_7_ = d;
			if (d_5_ < d_7_) {
				d_7_ = d_5_;
			}
			if (d_6_ < d_7_) {
				d_7_ = d_6_;
			}
			double d_8_ = d;
			if (d_5_ > d_8_) {
				d_8_ = d_5_;
			}
			if (d_6_ > d_8_) {
				d_8_ = d_6_;
			}
			double d_9_ = 0.0;
			double d_10_ = 0.0;
			double d_11_ = (d_7_ + d_8_) / 2.0;
			if (d_7_ != d_8_) {
				if (d_11_ < 0.5) {
					d_10_ = (d_8_ - d_7_) / (d_8_ + d_7_);
				}
				if (d_11_ >= 0.5) {
					d_10_ = (d_8_ - d_7_) / (2.0 - d_8_ - d_7_);
				}
				if (d == d_8_) {
					d_9_ = (d_5_ - d_6_) / (d_8_ - d_7_);
				} else if (d_5_ == d_8_) {
					d_9_ = 2.0 + (d_6_ - d) / (d_8_ - d_7_);
				} else if (d_6_ == d_8_) {
					d_9_ = 4.0 + (d - d_5_) / (d_8_ - d_7_);
				}
			}
			d_9_ /= 6.0;
			hue = (int) (d_9_ * 256.0);
			saturation = (int) (d_10_ * 256.0);
			luminance = (int) (d_11_ * 256.0);
			if (saturation < 0) {
				saturation = 0;
			} else if (saturation > 255) {
				saturation = 255;
			}
			if (luminance < 0) {
				luminance = 0;
			} else if (luminance > 255) {
				luminance = 255;
			}
			if (d_11_ > 0.5) {
				anInt398 = (int) ((1.0 - d_11_) * d_10_ * 512.0);
			} else {
				anInt398 = (int) (d_11_ * d_10_ * 512.0);
			}
			if (anInt398 < 1) {
				anInt398 = 1;
			}
			anInt397 = (int) (d_9_ * anInt398);
			anInt399 = method263(hue, saturation, luminance);
		}

		private final int method263(int arg0, int arg1, int arg2) {
			if (arg2 > 179) {
				arg1 /= 2;
			}
			if (arg2 > 192) {
				arg1 /= 2;
			}
			if (arg2 > 217) {
				arg1 /= 2;
			}
			if (arg2 > 243) {
				arg1 /= 2;
			}
			int i = (arg0 / 4 << 10) + (arg1 / 32 << 7) + arg2 / 2;
			return i;
		}
	}

}
