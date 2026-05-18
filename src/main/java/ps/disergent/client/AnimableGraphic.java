package ps.disergent.client;

final class AnimableGraphic extends Renderable {

	public final int plane;
	public final int x;
	public final int y;
	public final int renderHeight;
	public final int tick;
	private final Graphic graphic;
	public boolean finishedAnimating;
	private int currentFrame;
	private int currentFrameDelay;

	public AnimableGraphic(int plane, int currentTime, int delay, int graphic, int renderHeight, int y, int x) {
		this.graphic = Graphic.lookup(this, graphic);
		this.plane = plane;
		this.x = x;
		this.y = y;
		this.renderHeight = renderHeight;
		tick = currentTime + delay;
	}

	public Model getRotatedModel() {
		Model graphicModel = graphic.getModel();
		if (graphicModel == null) {
			return null;
		}

		Animation animation = graphic.animation;
		int frame = animation.primaryFrames[currentFrame];
		Model model = new Model(true, Frame.isInvalid(frame), false, graphicModel);

		if (!finishedAnimating) {
			model.skin();
			if (animation.is474) {
				model.apply_474(frame);
			} else if (animation.isOSRS) {
				model.apply_osrs(frame);
			} else {
				model.apply_602(frame);
			}
			model.faceGroups = null;
			model.vertexGroups = null;
		}

		if (graphic.resizeXY != 128 || graphic.resizeZ != 128) {
			model.scale(graphic.resizeXY, graphic.resizeXY, graphic.resizeZ);
		}

		if (graphic.rotation != 0) {
			if (graphic.rotation == 90) {
				model.rotateClockwise();
			}
			if (graphic.rotation == 180) {
				model.rotateClockwise();
				model.rotateClockwise();
			}
			if (graphic.rotation == 270) {
				model.rotateClockwise();
				model.rotateClockwise();
				model.rotateClockwise();
			}
		}
	
		model.light(64 + graphic.modelBrightness, 850 + graphic.modelShadow, -30, -50, -30, true);
		return model;
	}

	public void animationStep(int elapsed) {
		for (currentFrameDelay += elapsed; currentFrameDelay > graphic.animation.getDelay(currentFrame); ) {
			currentFrameDelay -= graphic.animation.getDelay(currentFrame) + 1;
			currentFrame++;
			if (currentFrame >= graphic.animation.frameCount && (currentFrame < 0 || currentFrame >= graphic.animation.frameCount)) {
				currentFrame = 0;
				finishedAnimating = true;
			}
		}
	}
}
