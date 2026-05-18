package ps.disergent.client;

public final class Npc extends Entity {

	public NpcDefinition definition;

	private Model getAnimatedModel() {
		if (super.forcedAnimationId >= 0 && super.animationDelay == 0) {
			int k = Animation.getAnim(this, super.forcedAnimationId).primaryFrames[super.forcedAnimFrame];
			int i1 = -1;
			if (super.idleAnimationId >= 0 && super.idleAnimationId != super.idleAnimation)
				i1 = Animation.getAnim(this, super.idleAnimationId).primaryFrames[super.anInt1518];
			return definition.getAnimatedModel(i1, k, Animation.getAnim(this, super.forcedAnimationId).primaryFrames);
		}
		int l = -1;
		if (super.idleAnimationId >= 0)
			l = Animation.getAnim(this, super.idleAnimationId).primaryFrames[super.anInt1518];
		return definition.getAnimatedModel(-1, l, null);
	}

	public Model getRotatedModel() {
		if (definition == null) {
			return null;
		}

		Model animated = getAnimatedModel();
		if (animated == null) {
			return null;
		}

		super.height = animated.modelHeight;

		if (super.graphic != -1 && super.currentAnimation != -1) {
			Graphic graphic = Graphic.lookup(this, super.graphic);
			Model graphicModel = graphic.getModel();
			Animation animation = graphic.animation;

			if (graphicModel != null) {
				int frame = animation.primaryFrames[super.currentAnimation];
				Model model = new Model(true, Frame.isInvalid(frame), false, graphicModel);
				model.translate(0, -super.graphicHeight, 0);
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

				if (graphic.resizeXY != 128 || graphic.resizeZ != 128) {
					model.scale(graphic.resizeXY, graphic.resizeXY, graphic.resizeZ);
				}

				model.light(64 + graphic.modelBrightness, 850 + graphic.modelShadow, -30, -50, -30, true);

				Model[] models = {animated, model};
				animated = new Model(models);
			}
		}

		if (definition.size == 1) {
			animated.aBoolean1659 = true;
		}
		return animated;
	}

	public boolean isVisible() {
		return definition != null;
	}
}
