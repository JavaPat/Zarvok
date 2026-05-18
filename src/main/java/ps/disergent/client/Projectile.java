package ps.disergent.client;

public final class Projectile extends Renderable {

	public final int endTick;
	public final int startTick;

	public final int destinationElevation;
	public final int target;
	private final int sourceElevation;
	private final int elevationPitch;
	private final int leapScale;
	private final Graphic graphic;
	private double acceleration;

	private final int sourceX;
	private final int sourceY;
	public final int plane;

	public double x;
	public double y;
	public double z;

	private int pitch;
	public int yaw;

	private double velocity;
	private double velocityX;
	private double velocityY;
	private double velocityZ;

	private int frameIndex;
	private int elapsed;

	private boolean mobile;

	public Projectile(int elevationPitch, int destinationElevation, int endTick, int startTick, int leapScale, int plane, int sourceElevation, int sourceY, int sourceX, int target,
										int graphic) {
		this.graphic = Graphic.lookup(this, graphic);
		this.plane = plane;
		this.sourceX = sourceX;
		this.sourceY = sourceY;
		this.sourceElevation = sourceElevation;
		this.endTick = endTick;
		this.startTick = startTick;
		this.elevationPitch = elevationPitch;
		this.leapScale = leapScale;
		this.target = target;
		this.destinationElevation = destinationElevation;
		mobile = false;
	}

	public void target(int endTick, int destY, int destZ, int destX) {
		if (!mobile) {
			double dx = destX - sourceX;
			double dy = destY - sourceY;
			double distance = Math.sqrt(dx * dx + dy * dy);
			x = (double) sourceX + (dx * (double) leapScale) / distance;
			y = (double) sourceY + (dy * (double) leapScale) / distance;
			z = sourceElevation;
		}

		double tick = (startTick + 1) - endTick;
		velocityX = ((double) destX - x) / tick;
		velocityY = ((double) destY - y) / tick;
		velocity = Math.sqrt(velocityX * velocityX + velocityY * velocityY);

		if (!mobile) {
			velocityZ = -velocity * Math.tan((double) elevationPitch * 0.02454369D);
		}

		acceleration = (2D * ((double) destZ - z - velocityZ * tick)) / (tick * tick);
	}

	public Model getRotatedModel() {
		Model base = graphic.getModel();
		if (base == null) {
			return null;
		}

		int frame = -1;
		Animation animation = graphic.animation;
		if (animation != null) {
			frame = animation.primaryFrames[frameIndex];
		}

		Model model = new Model(true, Frame.isInvalid(frame), false, base);
		if (frame != -1) {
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

		model.pitch(pitch);
		model.light(64 + graphic.modelBrightness, 850 + graphic.modelShadow, -30, -50, -30, true);
		return model;
	}

	public void update(int time) {
		mobile = true;
		x += velocityX * (double) time;
		y += velocityY * (double) time;
		z += velocityZ * (double) time + 0.5D * acceleration * (double) time * (double) time;
		velocityZ += acceleration * (double) time;
		yaw = (int) (Math.atan2(velocityX, velocityY) * 325.94900000000001D) + 1024 & 0x7ff;
		pitch = (int) (Math.atan2(velocityZ, velocity) * 325.94900000000001D) & 0x7ff;

		if (graphic.animation != null) {
			for (elapsed += time; elapsed > graphic.animation.getDelay(frameIndex); ) {
				elapsed -= graphic.animation.getDelay(frameIndex) + 1;
				frameIndex++;
				if (frameIndex >= graphic.animation.frameCount) {
					frameIndex = 0;
				}
			}
		}
	}
}
