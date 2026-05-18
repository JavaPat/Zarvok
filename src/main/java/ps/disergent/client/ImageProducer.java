package ps.disergent.client;

import java.awt.*;
import java.awt.image.*;
import java.util.Hashtable;

public final class ImageProducer {
	private static final ColorModel COLOR_MODEL = new DirectColorModel(32, 0xFF0000, 0xff00, 0xff);

	public final int[] canvasRaster;

	public final int canvasWidth;

	public final int canvasHeight;

	private final BufferedImage bufferedImage;

	public ImageProducer(int canvasWidth, int canvasHeight) {
		this.canvasWidth = canvasWidth;
		this.canvasHeight = canvasHeight;

		int count = canvasWidth * canvasHeight;
		canvasRaster = new int[count];
		bufferedImage = new BufferedImage(COLOR_MODEL,
																			Raster.createWritableRaster(COLOR_MODEL.createCompatibleSampleModel(canvasWidth, canvasHeight), new DataBufferInt(canvasRaster, count), null),
																			false, new Hashtable<>());
		initDrawingArea();
	}

	public void initDrawingArea() {
		DrawingArea.initDrawingArea(canvasHeight, canvasWidth, canvasRaster);
	}

	public void drawGraphics(int y, Graphics graphics, int x) {
		graphics.drawImage(bufferedImage, x, y, null);
	}
}
