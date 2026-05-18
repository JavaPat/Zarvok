package ps.disergent.client;

/**
 * Created by Ryley Kimmel on 8/22/2017.
 */
public final class ScreenFade {
	private int stage = -1;
	private int lastChange;

	private void fadeout(Client client) {
		boolean end = Client.loopCycle - lastChange > 100;
		int opacity = end ? 255 : (int) (255d * ((Client.loopCycle - lastChange) / 100d));
		DrawingArea.drawAlphaPixels(0, 0, client.frameWidth, client.frameHeight, 0x000000, opacity);
		DrawingArea.setDrawingArea(client.frameHeight, 0, client.frameWidth, 0);
	}

	private void fadein(Client client) {
		if(Client.loopCycle - lastChange <= 100) {
			int opacity = 255 - (int) (255d * ((Client.loopCycle - lastChange) / 100d));
			DrawingArea.drawAlphaPixels(0, 0, client.frameWidth, client.frameHeight, 0x000000, opacity);
			DrawingArea.setDrawingArea(client.frameHeight, 0, client.frameWidth, 0);
			if (opacity == 0) {
				setStage(-1);
			}
		}
	}

	public void setStage(int stage) {
		this.stage = stage;
		this.lastChange = stage == -1 ? 0 : Client.loopCycle;
	}

	public void pulse(Client client) {
		if(stage == 0) {
			fadeout(client);
		} else if(stage == 1) {
			fadein(client);
		}
	}
}
