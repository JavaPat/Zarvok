package ps.disergent.client;

import java.awt.Color;

public class JagexColor {

	public static int fromHex(String hex) {
		if (hex == null) {
			return 0;
		}

		hex = hex.replace("#", "").trim();

		if (hex.length() == 3) {
			hex = "" + hex.charAt(0) + hex.charAt(0)
					+ hex.charAt(1) + hex.charAt(1)
					+ hex.charAt(2) + hex.charAt(2);
		}

		int rgb = Integer.parseInt(hex, 16);

		int r = (rgb >> 16) & 0xFF;
		int g = (rgb >> 8) & 0xFF;
		int b = rgb & 0xFF;

		float[] hsl = rgbToHsl(r, g, b);

		int hue = clamp((int) (hsl[0] * 64.0F), 0, 63);
		int saturation = clamp((int) (hsl[1] * 8.0F), 0, 7);
		int lightness = clamp((int) (hsl[2] * 128.0F), 0, 127);

		return (hue << 10) | (saturation << 7) | lightness;
	}

	private static float[] rgbToHsl(int r, int g, int b) {
		float rf = r / 255.0F;
		float gf = g / 255.0F;
		float bf = b / 255.0F;

		float max = Math.max(rf, Math.max(gf, bf));
		float min = Math.min(rf, Math.min(gf, bf));

		float h = 0.0F;
		float s;
		float l = (max + min) / 2.0F;

		if (max == min) {
			h = 0.0F;
			s = 0.0F;
		} else {
			float d = max - min;
			s = l > 0.5F ? d / (2.0F - max - min) : d / (max + min);

			if (max == rf) {
				h = (gf - bf) / d + (gf < bf ? 6.0F : 0.0F);
			} else if (max == gf) {
				h = (bf - rf) / d + 2.0F;
			} else {
				h = (rf - gf) / d + 4.0F;
			}

			h /= 6.0F;
		}

		return new float[] { h, s, l };
	}

	private static int clamp(int value, int min, int max) {
		return Math.max(min, Math.min(max, value));
	}
}