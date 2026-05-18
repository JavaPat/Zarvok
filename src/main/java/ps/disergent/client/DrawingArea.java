package ps.disergent.client;

import java.awt.AlphaComposite;
import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.geom.Arc2D;
import java.awt.image.ColorModel;
import java.awt.image.DirectColorModel;
import java.util.Hashtable;
import java.awt.image.*;

public class DrawingArea extends Cacheable {

    private static final ColorModel COLOR_MODEL = new DirectColorModel(32, 0xff0000, 0xff00, 0xff);

    public static Graphics2D createGraphics(int[] pixels, int width, int height) {
        return new BufferedImage(COLOR_MODEL, java.awt.image.Raster.createWritableRaster(COLOR_MODEL
                .createCompatibleSampleModel(width, height), new DataBufferInt(pixels, width * height), null), false, new Hashtable<>())
                .createGraphics();
    }
	
	 public static void drawArc(double x, double y, double width, double height, int stroke, double start, double sweep, int color, int alpha, int closure, boolean fill) {
	        Graphics2D graphics = DrawingArea.createGraphics(DrawingArea.pixels, DrawingArea.width, DrawingArea.height);
	        final Color CONVERTED_COLOR = new Color((color >> 16 & 0xff), (color >> 8 & 0xff), (color & 0xff), alpha);
	        graphics.setColor(CONVERTED_COLOR);
	        RenderingHints render = new RenderingHints(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
	        render.put(RenderingHints.KEY_STROKE_CONTROL, RenderingHints.VALUE_STROKE_PURE);

	        graphics.setRenderingHints(render);
	        graphics.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, 1f));
	        graphics.setStroke(new BasicStroke(Math.max(stroke, 1)));

	        // Closure types - OPEN(0), CHORD(1), PIE(2)
	        Arc2D.Double arc = new Arc2D.Double(x + stroke, y + stroke, width, height, start, sweep, closure);

	        if (fill) {
	            graphics.fill(arc);
	            graphics.setColor(Color.decode("0x3f372c").darker());
	        }
	        graphics.draw(arc);
	    }
	
	public static int pixels[];

	public static int width;

	public static int height;

	public static int topY;

	public static int bottomY;

	public static int topX;

	public static int bottomX;

	public static int centerX;

	public static int centerY;

	public static int anInt1387;
	
	public static void drawAlphaFilledPixels(int xPos, int yPos, int pixelWidth, int pixelHeight, int color,
			int alpha) {// method586
		if (xPos < topX) {
			pixelWidth -= topX - xPos;
			xPos = topX;
		}
		if (yPos < topY) {
			pixelHeight -= topY - yPos;
			yPos = topY;
		}
		if (xPos + pixelWidth > bottomX)
			pixelWidth = bottomX - xPos;
		if (yPos + pixelHeight > bottomY)
			pixelHeight = bottomY - yPos;
		color = ((color & 0xff00ff) * alpha >> 8 & 0xff00ff) + ((color & 0xff00) * alpha >> 8 & 0xff00);
		int k1 = 256 - alpha;
		int l1 = width - pixelWidth;
		int i2 = xPos + yPos * width;
		//color = Client.instance.hueShift(Client.instance.particleTick).getRGB();
		for (int j2 = 0; j2 < pixelHeight; j2++) {
			for (int k2 = -pixelWidth; k2 < 0; k2++) {
				int l2 = pixels[i2];
				l2 = ((l2 & 0xff00ff) * k1 >> 8 & 0xff00ff) + ((l2 & 0xff00) * k1 >> 8 & 0xff00);
				pixels[i2++] = color + l2;
			}
			i2 += l1;
		}
	}
	
	public static void drawStroke(int xPos, int yPos, int width, int height, int color, int strokeWidth) {

		drawVerticalStrokeLine(xPos, yPos, height, color, strokeWidth);
		drawVerticalStrokeLine((xPos + width) - strokeWidth, yPos, height, color, strokeWidth);
		drawHorizontalStrokeLine(xPos, yPos, width, color, strokeWidth);
		drawHorizontalStrokeLine(xPos, (yPos + height) - strokeWidth, width, color, strokeWidth);

	}

	private static void drawVerticalStrokeLine(int xPosition, int yPosition, int height, int hexColor,
			int strokeWidth) {
		if (xPosition < topX || xPosition >= bottomX)
			return;
		if (yPosition < topY) {
			height -= topY - yPosition;
			yPosition = topY;
		}
		if (yPosition + height > bottomY)
			height = bottomY - yPosition;
		int pixelIndex = xPosition + yPosition * width;
		for (int rowIndex = 0; rowIndex < height; rowIndex++) {
			for (int x = 0; x < strokeWidth; x++) {
				pixels[pixelIndex + x + rowIndex * width] = hexColor;
			}
		}
	}

	private static void drawHorizontalStrokeLine(int xPos, int yPos, int w, int hexColor, int strokeWidth) {
		if (yPos < topY || yPos >= bottomY)
			return;
		if (xPos < topX) {
			w -= topX - xPos;
			xPos = topX;
		}
		if (xPos + w > bottomX)
			w = bottomX - xPos;
		int index = xPos + yPos * width;
		int leftWidth = width - w;
		for (int x = 0; x < strokeWidth; x++) {
			for (int y = 0; y < w; y++) {
				pixels[index++] = hexColor;
			}
			index += leftWidth;
		}

	}

	public static void initDrawingArea(int i, int j, int ai[]) {
		pixels = ai;
		width = j;
		height = i;
		setDrawingArea(i, 0, j, 0);
	}

	public static void drawLine(int i, int j, int k, int l) {
		if (i < topY || i >= bottomY)
			return;
		if (l < topX) {
			k -= topX - l;
			l = topX;
		}
		if (l + k > bottomX)
			k = bottomX - l;
		int i1 = l + i * width;
		for (int j1 = 0; j1 < k; j1++)
			pixels[i1 + j1] = j;

	}

	public static void drawFilledPixels(int x, int y, int pixelWidth, int pixelHeight, int color) {// method578
		if (x < topX) {
			pixelWidth -= topX - x;
			x = topX;
		}
		if (y < topY) {
			pixelHeight -= topY - y;
			y = topY;
		}
		if (x + pixelWidth > bottomX) {
			pixelWidth = bottomX - x;
		}
		if (y + pixelHeight > bottomY) {
			pixelHeight = bottomY - y;
		}
		int pixel = x + y * width;
		for (int widthCounter = -pixelWidth; widthCounter < 0; widthCounter++) {
			pixels[pixel++] = color;
		}
		for (int heightCounter = 0; heightCounter < pixelHeight; heightCounter++) {
			System.arraycopy(pixels, pixel - pixelWidth, pixels, (pixel - pixelWidth) + width * heightCounter,
					pixelWidth);
		}
	}

	public static void drawAlphaGradient(int x, int y, int gradientWidth, int gradientHeight, int startColor,
			int endColor, int alpha) {
		int k1 = 0;
		int l1 = 0x10000 / gradientHeight;
		if (x < topX) {
			gradientWidth -= topX - x;
			x = topX;
		}
		if (y < topY) {
			k1 += (topY - y) * l1;
			gradientHeight -= topY - y;
			y = topY;
		}
		if (x + gradientWidth > bottomX)
			gradientWidth = bottomX - x;
		if (y + gradientHeight > bottomY)
			gradientHeight = bottomY - y;
		int i2 = width - gradientWidth;
		int result_alpha = 256 - alpha;
		int total_pixels = x + y * width;
		for (int k2 = -gradientHeight; k2 < 0; k2++) {
			int gradient1 = 0x10000 - k1 >> 8;
			int gradient2 = k1 >> 8;
			int gradient_color = ((startColor & 0xff00ff) * gradient1 + (endColor & 0xff00ff) * gradient2 & 0xff00ff00)
					+ ((startColor & 0xff00) * gradient1 + (endColor & 0xff00) * gradient2 & 0xff0000) >>> 8;
			int color = ((gradient_color & 0xff00ff) * alpha >> 8 & 0xff00ff)
					+ ((gradient_color & 0xff00) * alpha >> 8 & 0xff00);
			for (int k3 = -gradientWidth; k3 < 0; k3++) {
				int colored_pixel = pixels[total_pixels];
				colored_pixel = ((colored_pixel & 0xff00ff) * result_alpha >> 8 & 0xff00ff)
						+ ((colored_pixel & 0xff00) * result_alpha >> 8 & 0xff00);
				pixels[total_pixels++] = color + colored_pixel;
			}
			total_pixels += i2;
			k1 += l1;
		}
	}

	public static void defaultDrawingAreaSize() {
		topX = 0;
		topY = 0;
		bottomX = width;
		bottomY = height;
		centerX = bottomX;
		centerY = bottomX / 2;
	}

	// DrawingArea.drawTransparentPixels(16, y, x, 0, textWidth, 60);
	public static void drawTransparentPixels(int x, int y, int theWidth, int theHeight, int color, int transparency) {
		if (x < topX) {
			theWidth -= topX - x;
			x = topX;
		}
		if (y < topY) {
			theHeight -= topY - y;
			y = topY;
		}
		if (x + theWidth > bottomX)
			theWidth = bottomX - x;
		if (y + theHeight > bottomY)
			theHeight = bottomY - y;
		int k1 = width - theWidth;
		int l1 = x + y * width;
		for (int i2 = -theHeight; i2 < 0; i2++) {
			for (int j2 = -theWidth; j2 < 0; j2++) {
				// pixels[l1++] = l;
				int pixel = pixels[l1];
				int trans1 = transparency;
				int trans = 256 - trans1;
				pixels[l1++] = ((color & 0xff00ff) * trans1 + (pixel & 0xff00ff) * trans & 0xff00ff00)
						+ ((color & 0xff00) * trans1 + (pixel & 0xff00) * trans & 0xff0000) >> 8;
			}

			l1 += k1;
		}

	}

	public static void drawHorizontalLine(int drawX, int drawY, int lineWidth, int i_62_) {
		if (drawY >= topY && drawY < bottomY) {
			if (drawX < topX) {
				lineWidth -= topX - drawX;
				drawX = topX;
			}
			if (drawX + lineWidth > bottomX) {
				lineWidth = bottomX - drawX;
			}
			int i_63_ = drawX + drawY * width;
			for (int i_64_ = 0; i_64_ < lineWidth; i_64_++) {
				pixels[i_63_ + i_64_] = i_62_;
			}
		}
	}

	public static void setDrawingArea(int i, int j, int k, int l) {
		if (j < 0) {
			j = 0;
		}
		if (l < 0) {
			l = 0;
		}
		if (k > width) {
			k = width;
		}
		if (i > height) {
			i = height;
		}
		topX = j;
		topY = l;
		bottomX = k;
		bottomY = i;
		centerX = bottomX;
		centerY = bottomX / 2;
		anInt1387 = bottomY / 2;
	}

	public static void setAllPixelsToZero() {
		int i = width * height;
		for (int j = 0; j < i; j++) {
			pixels[j] = 0;
		}
		for (int j = 0; j < i; j++) {
			pixels[j] = 0;
		}
	}

	public static void method336(int i, int j, int k, int l, int i1) {
		if (k < topX) {
			i1 -= topX - k;
			k = topX;
		}
		if (j < topY) {
			i -= topY - j;
			j = topY;
		}
		if (k + i1 > bottomX)
			i1 = bottomX - k;
		if (j + i > bottomY)
			i = bottomY - j;
		int k1 = width - i1;
		int l1 = k + j * width;
		for (int i2 = -i; i2 < 0; i2++) {
			for (int j2 = -i1; j2 < 0; j2++)
				pixels[l1++] = l;

			l1 += k1;
		}

	}

	public static void method335(int i, int j, int k, int l, int i1, int k1) {
		if (k1 < topX) {
			k -= topX - k1;
			k1 = topX;
		}
		if (j < topY) {
			l -= topY - j;
			j = topY;
		}
		if (k1 + k > bottomX)
			k = bottomX - k1;
		if (j + l > bottomY)
			l = bottomY - j;
		int l1 = 256 - i1;
		int i2 = (i >> 16 & 0xff) * i1;
		int j2 = (i >> 8 & 0xff) * i1;
		int k2 = (i & 0xff) * i1;
		int k3 = width - k;
		int l3 = k1 + j * width;
		for (int i4 = 0; i4 < l; i4++) {
			for (int j4 = -k; j4 < 0; j4++) {
				int l2 = (pixels[l3] >> 16 & 0xff) * l1;
				int i3 = (pixels[l3] >> 8 & 0xff) * l1;
				int j3 = (pixels[l3] & 0xff) * l1;
				int k4 = ((i2 + l2 >> 8) << 16) + ((j2 + i3 >> 8) << 8) + (k2 + j3 >> 8);
				pixels[l3++] = k4;
			}

			l3 += k3;
		}
	}

	public static void drawAlphaPixels(int x, int y, int w, int h, int color, int alpha) {
		if (x < topX) {
			w -= topX - x;
			x = topX;
		}
		if (y < topY) {
			h -= topY - y;
			y = topY;
		}
		if (x + w > bottomX)
			w = bottomX - x;
		if (y + h > bottomY)
			h = bottomY - y;
		int l1 = 256 - alpha;
		int i2 = (color >> 16 & 0xff) * alpha;
		int j2 = (color >> 8 & 0xff) * alpha;
		int k2 = (color & 0xff) * alpha;
		int k3 = width - w;
		int l3 = x + y * width;
		for (int i4 = 0; i4 < h; i4++) {
			for (int j4 = -w; j4 < 0; j4++) {
				int l2 = (pixels[l3] >> 16 & 0xff) * l1;
				int i3 = (pixels[l3] >> 8 & 0xff) * l1;
				int j3 = (pixels[l3] & 0xff) * l1;
				int k4 = ((i2 + l2 >> 8) << 16) + ((j2 + i3 >> 8) << 8) + (k2 + j3 >> 8);
				pixels[l3++] = k4;
			}

			l3 += k3;
		}
	}

	public static void drawPixels(int theX, int theY, int theWidth, int theHeight, int theColor) {
		if (theX < topX) {
			theWidth -= topX - theX;
			theX = topX;
		}
		if (theY < topY) {
			theHeight -= topY - theY;
			theY = topY;
		}
		if (theX + theWidth > bottomX)
			theWidth = bottomX - theX;
		if (theY + theHeight > bottomY)
			theHeight = bottomY - theY;
		int k1 = width - theWidth;
		int l1 = theX + theY * width;
		for (int i2 = -theHeight; i2 < 0; i2++) {
			for (int j2 = -theWidth; j2 < 0; j2++)
				pixels[l1++] = theColor;

			l1 += k1;
		}

	}

	public static void fillPixels(int i, int j, int k, int l, int i1) {
		method339(i1, l, j, i);
		method339((i1 + k) - 1, l, j, i);
		method341(i1, l, k, i);
		method341(i1, l, k, (i + j) - 1);
	}

	public static void method338(int i, int j, int k, int l, int i1, int j1) {
		method340(l, i1, i, k, j1);
		method340(l, i1, (i + j) - 1, k, j1);
		if (j >= 3) {
			method342(l, j1, k, i + 1, j - 2);
			method342(l, (j1 + i1) - 1, k, i + 1, j - 2);
		}
	}

	public static void method339(int i, int j, int k, int l) {
		if (i < topY || i >= bottomY)
			return;
		if (l < topX) {
			k -= topX - l;
			l = topX;
		}
		if (l + k > bottomX)
			k = bottomX - l;
		int i1 = l + i * width;
		for (int j1 = 0; j1 < k; j1++)
			pixels[i1 + j1] = j;

	}

	private static void method340(int i, int j, int k, int l, int i1) {
		if (k < topY || k >= bottomY)
			return;
		if (i1 < topX) {
			j -= topX - i1;
			i1 = topX;
		}
		if (i1 + j > bottomX)
			j = bottomX - i1;
		int j1 = 256 - l;
		int k1 = (i >> 16 & 0xff) * l;
		int l1 = (i >> 8 & 0xff) * l;
		int i2 = (i & 0xff) * l;
		int i3 = i1 + k * width;
		for (int j3 = 0; j3 < j; j3++) {
			int j2 = (pixels[i3] >> 16 & 0xff) * j1;
			int k2 = (pixels[i3] >> 8 & 0xff) * j1;
			int l2 = (pixels[i3] & 0xff) * j1;
			int k3 = ((k1 + j2 >> 8) << 16) + ((l1 + k2 >> 8) << 8) + (i2 + l2 >> 8);
			pixels[i3++] = k3;
		}

	}

	public static void method341(int i, int j, int k, int l) {
		if (l < topX || l >= bottomX)
			return;
		if (i < topY) {
			k -= topY - i;
			i = topY;
		}
		if (i + k > bottomY)
			k = bottomY - i;
		int j1 = l + i * width;
		for (int k1 = 0; k1 < k; k1++)
			pixels[j1 + k1 * width] = j;

	}

	private static void method342(int i, int j, int k, int l, int i1) {
		if (j < topX || j >= bottomX)
			return;
		if (l < topY) {
			i1 -= topY - l;
			l = topY;
		}
		if (l + i1 > bottomY)
			i1 = bottomY - l;
		int j1 = 256 - k;
		int k1 = (i >> 16 & 0xff) * k;
		int l1 = (i >> 8 & 0xff) * k;
		int i2 = (i & 0xff) * k;
		int i3 = j + l * width;
		for (int j3 = 0; j3 < i1; j3++) {
			int j2 = (pixels[i3] >> 16 & 0xff) * j1;
			int k2 = (pixels[i3] >> 8 & 0xff) * j1;
			int l2 = (pixels[i3] & 0xff) * j1;
			int k3 = ((k1 + j2 >> 8) << 16) + ((l1 + k2 >> 8) << 8) + (i2 + l2 >> 8);
			pixels[i3] = k3;
			i3 += width;
		}
	}

	public static void drawRectangle(int x, int y, int width, int height, int color, int alpha) {
		drawHorizontalLine(x, y, width, color, alpha);
		drawHorizontalLine(x, y + height - 1, width, color, alpha);
		if (height >= 3) {
			drawVerticalLine(x, y + 1, height - 2, color, alpha);
			drawVerticalLine(x + width - 1, y + 1, height - 2, color, alpha);
		}
	}

	public static void drawRectangle(int x, int y, int width, int height, int color) {
		drawHorizontalLine(x, y, width, color);
		drawHorizontalLine(x, (y + height) - 1, width, color);
		drawVerticalLine(x, y, height, color, 255);
		drawVerticalLine((x + width) - 1, y, height, color, 255);
	}
	
	  public static void drawTransparentBox(int leftX, int topY, int width, int height, int rgbColour, int opacity) {
	        if (leftX < DrawingArea.topX) { // if leftX is less than topX
	            width -= DrawingArea.topX - leftX; // substract (topX - leftX) from width
	            leftX = DrawingArea.topX; // set leftX equal to topX
	        }
	        if (topY < DrawingArea.topY) { // same thing as above but with Y/height
	            height -= DrawingArea.topY - topY;
	            topY = DrawingArea.topY;
	        }
	        if (leftX + width > bottomX) // if sum of leftX/Width is greater than bottomX
	            width = bottomX - leftX; // set width equal to the sum of bottomX - leftX
	        if (topY + height > bottomY) // same as above just with Y/height
	            height = bottomY - topY;
	        int transparency = 256 - opacity; // set transparency equal to 256 - opacity
	        int red = (rgbColour >> 16 & 0xff) * opacity; // set red equal to rgbColour shifted left by 16 bits & 0xff aka
	        // 255 since thats the rgb limit, multiplied by opacity
	        int green = (rgbColour >> 8 & 0xff) * opacity; // same as with red, but shift 8 bits instead of 16
	        int blue = (rgbColour & 0xff) * opacity; // same as green/red, but just & 0xff aka 255
	        int leftOver = DrawingArea.width - width; // set leftOver equal to the drawing area's width substracted by the
	        // width in params
	        int pixelIndex = leftX + topY * DrawingArea.width; // set pixel index equal to the sum of (leftX * topY *
	        // DrawingArea.width)
	        for (int rowIndex = 0; rowIndex < height; rowIndex++) { // loop thru all the y pixels (i guess)
	            for (int columnIndex = 0; columnIndex < width; columnIndex++) { // loop thru all the x pixels (i guess)
	                int otherRed = (pixels[pixelIndex] >> 16 & 0xff) * transparency; // set otherRed equal to pixels at
	                // pixelIndex shifted by 16 bits to
	                // the left & 0xff
	                int otherGreen = (pixels[pixelIndex] >> 8 & 0xff) * transparency; // same as above just 8 bits shifted
	                // to the left
	                int otherBlue = (pixels[pixelIndex] & 0xff) * transparency; // same as above but no bits shifted
	                int transparentColour = ((red + otherRed >> 8) << 16) + ((green + otherGreen >> 8) << 8) // calculating
	                        // the
	                        // transparentColour
	                        + (blue + otherBlue >> 8);
	                pixels[pixelIndex++] = transparentColour; // set pixels[pixelIndex] incremented every iteration equal to
	                // transparentColour
	            }
	            pixelIndex += leftOver; // increment pixelIndex by leftOver
	        }
	    }

	public static void fillRectangle(int x, int y, int width, int height, int color, int alpha) {
		if (x < topX) {
			width -= topX - x;
			x = topX;
		}
		if (y < topY) {
			height -= topY - y;
			y = topY;
		}
		if (x + width > bottomX) {
			width = bottomX - x;
		}
		if (y + height > bottomY) {
			height = bottomY - y;
		}
		final int l1 = 256 - alpha;
		final int i2 = (color >> 16 & 0xff) * alpha;
		final int j2 = (color >> 8 & 0xff) * alpha;
		final int k2 = (color & 0xff) * alpha;
		final int k3 = width - width;
		int l3 = x + y * width;
		for (int i4 = 0; i4 < height; i4++) {
			for (int j4 = -width; j4 < 0; j4++) {
				final int l2 = (pixels[l3] >> 16 & 0xff) * l1;
				final int i3 = (pixels[l3] >> 8 & 0xff) * l1;
				final int j3 = (pixels[l3] & 0xff) * l1;
				final int k4 = (i2 + l2 >> 8 << 16) + (j2 + i3 >> 8 << 8) + (k2 + j3 >> 8);
				pixels[l3++] = k4;
			}
			l3 += k3;
		}
	}

	public static void drawHorizontalLine(int x, int y, int length, int color, int alpha) {
		if (y < topY || y >= bottomY) {
			return;
		}
		if (x < topX) {
			length -= topX - x;
			x = topX;
		}
		if (x + length > bottomX) {
			length = bottomX - x;
		}
		final int j1 = 256 - alpha;
		final int k1 = (color >> 16 & 0xff) * alpha;
		final int l1 = (color >> 8 & 0xff) * alpha;
		final int i2 = (color & 0xff) * alpha;
		int i3 = x + y * width;
		for (int j3 = 0; j3 < length; j3++) {
			final int j2 = (pixels[i3] >> 16 & 0xff) * j1;
			final int k2 = (pixels[i3] >> 8 & 0xff) * j1;
			final int l2 = (pixels[i3] & 0xff) * j1;
			final int k3 = (k1 + j2 >> 8 << 16) + (l1 + k2 >> 8 << 8) + (i2 + l2 >> 8);
			pixels[i3++] = k3;
		}
	}

	public static void drawVerticalLine(int x, int y, int length, int color, int alpha) {
		if (x < topX || x >= bottomX) {
			return;
		}
		if (y < topY) {
			length -= topY - y;
			y = topY;
		}
		if (y + length > bottomY) {
			length = bottomY - y;
		}
		final int j1 = 256 - alpha;
		final int k1 = (color >> 16 & 0xff) * alpha;
		final int l1 = (color >> 8 & 0xff) * alpha;
		final int i2 = (color & 0xff) * alpha;
		int i3 = x + y * width;
		for (int j3 = 0; j3 < length; j3++) {
			final int j2 = (pixels[i3] >> 16 & 0xff) * j1;
			final int k2 = (pixels[i3] >> 8 & 0xff) * j1;
			final int l2 = (pixels[i3] & 0xff) * j1;
			final int k3 = (k1 + j2 >> 8 << 16) + (l1 + k2 >> 8 << 8) + (i2 + l2 >> 8);
			pixels[i3] = k3;
			i3 += width;
		}
	}

	public static void fillCircleAlpha(int posX, int posY, int radius, int colour, int alpha) {
		int dest_intensity = 256 - alpha;
		int src_red = (colour >> 16 & 0xff) * alpha;
		int src_green = (colour >> 8 & 0xff) * alpha;
		int src_blue = (colour & 0xff) * alpha;
		int i3 = posY - radius;
		if (i3 < 0)
			i3 = 0;
		int j3 = posY + radius;
		if (j3 >= height)
			j3 = height - 1;
		for (int y = i3; y <= j3; y++) {
			int l3 = y - posY;
			int i4 = (int) Math.sqrt(radius * radius - l3 * l3);
			int x = posX - i4;
			if (x < 0)
				x = 0;
			int k4 = posX + i4;
			if (k4 >= width)
				k4 = width - 1;
			int pixel_offset = x + y * width;
			for (int i5 = x; i5 <= k4; i5++) {
				int dest_red = (pixels[pixel_offset] >> 16 & 0xff) * dest_intensity;
				int dest_green = (pixels[pixel_offset] >> 8 & 0xff) * dest_intensity;
				int dest_blue = (pixels[pixel_offset] & 0xff) * dest_intensity;
				int result_rgb = ((src_red + dest_red >> 8) << 16) + ((src_green + dest_green >> 8) << 8)
						+ (src_blue + dest_blue >> 8);
				pixels[pixel_offset++] = result_rgb;
			}

		}

	}

	public static void fillCircle(int posX, int posY, int radius, int colour) {
		int i3 = posY - radius;
		if (i3 < 0)
			i3 = 0;
		int j3 = posY + radius;
		if (j3 >= height)
			j3 = height - 1;
		for (int y = i3; y <= j3; y++) {
			int l3 = y - posY;
			int i4 = (int) Math.sqrt(radius * radius - l3 * l3);
			int x = posX - i4;
			if (x < 0)
				x = 0;
			int k4 = posX + i4;
			if (k4 >= width)
				k4 = width - 1;
			int pixel_offset = x + y * width;
			for (int i5 = x; i5 <= k4; i5++) {

				pixels[pixel_offset++] = colour;
			}

		}

	}
	public static void drawPixelsAlpha(int x, int y, int w, int h, int rgb, int alpha) {
	    if (alpha <= 0 || w <= 0 || h <= 0) return;
	    if (alpha >= 255) { drawPixels(x, y, w, h, rgb); return; }

	    if (x < topX) { w -= topX - x; x = topX; }
	    if (y < topY) { h -= topY - y; y = topY; }
	    if (x + w > bottomX) w = bottomX - x;
	    if (y + h > bottomY) h = bottomY - y;
	    if (w <= 0 || h <= 0) return;

	    final int invA = 255 - alpha;
	    final int r = (rgb >> 16) & 0xFF, g = (rgb >> 8) & 0xFF, b = rgb & 0xFF;

	    int rowSkip = width - w;
	    int idx = x + y * width;
	    for (int yy = 0; yy < h; yy++) {
	        for (int xx = 0; xx < w; xx++, idx++) {
	            int dst = pixels[idx];
	            int dr = (dst >> 16) & 0xFF, dg = (dst >> 8) & 0xFF, db = dst & 0xFF;
	            int nr = (r * alpha + dr * invA) / 255;
	            int ng = (g * alpha + dg * invA) / 255;
	            int nb = (b * alpha + db * invA) / 255;
	            pixels[idx] = (nr << 16) | (ng << 8) | nb;
	        }
	        idx += rowSkip;
	    }
	}


	public static void drawDiagonalLine(int x, int y, int areaWidth, int areaHeight, int color) {// method577
		areaWidth -= x;
		areaHeight -= y;
		if (areaHeight == 0)
			if (areaWidth >= 0) {
				drawHorizontalLine(x, y, areaWidth + 1, color);
				return;
			} else {
				drawHorizontalLine(x + areaWidth, y, -areaWidth + 1, color);
				return;
			}
		if (areaWidth == 0)
			if (areaHeight >= 0) {
				drawLine(x, y, areaHeight + 1, color);
				return;
			} else {
				drawLine(x, y + areaHeight, -areaHeight + 1, color);
				return;
			}
		if (areaWidth + areaHeight < 0) {
			x += areaWidth;
			areaWidth = -areaWidth;
			y += areaHeight;
			areaHeight = -areaHeight;
		}
		if (areaWidth > areaHeight) {
			y <<= 16;
			y += 32768;
			areaHeight <<= 16;
			int j1 = (int) Math.floor((double) areaHeight / (double) areaWidth + 0.5D);
			areaWidth += x;
			if (x < topX) {
				y += j1 * (topX - x);
				x = topX;
			}
			if (areaWidth >= bottomX)
				areaWidth = bottomX - 1;
			for (; x <= areaWidth; x++) {
				int l1 = y >> 16;
				if (l1 >= topY && l1 < bottomY)
					pixels[x + l1 * width] = color;
				y += j1;
			}
			return;
		}
		x <<= 16;
		x += 32768;
		areaWidth <<= 16;
		int k1 = (int) Math.floor((double) areaWidth / (double) areaHeight + 0.5D);
		areaHeight += y;
		if (y < topY) {
			x += k1 * (topY - y);
			y = topY;
		}
		if (areaHeight >= bottomY)
			areaHeight = bottomY - 1;
		for (; y <= areaHeight; y++) {
			int i2 = x >> 16;
			if (i2 >= topX && i2 < bottomX)
				pixels[i2 + y * width] = color;
			x += k1;
		}
	}
}
