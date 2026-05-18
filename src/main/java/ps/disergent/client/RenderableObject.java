package ps.disergent.client;

public final class RenderableObject extends Renderable {

	public static Client clientInstance;
	private final int[] morphisms;
	private final int morphVarbitIndex;
	private final int morphVariableIndex;
	private final int anInt1603;
	private final int center;
	private final int anInt1605;
	private final int anInt1606;
	private final int id;
	private final int type;
	private final int orientation;
	private int currentFrameId;
	private Animation animation;
	private int currentFrameDuration;

	public RenderableObject(int id, int orientation, int type, int l, int i1, int j1, int k1, int animationId, boolean randomFrame) {
		this.id = id;
		this.type = type;
		this.orientation = orientation;
		anInt1603 = j1;
		center = l;
		anInt1605 = i1;
		anInt1606 = k1;

		if (animationId != -1) {
			animation = Animation.getAnim(this, animationId);
			currentFrameId = 0;
			currentFrameDuration = Client.loopCycle;
			if (randomFrame && this.animation.loopOffset != -1) {
				currentFrameId = (int) (Math.random() * (double) animation.frameCount);
				currentFrameDuration -= (int) (Math.random() * (double) animation.getDelay(currentFrameId));
			}
		}

		ObjectDefinition definition = ObjectDefinition.forID(this.id);
		morphVarbitIndex = definition.varbitIndex;
		morphVariableIndex = definition.configId;
		morphisms = definition.morphisms;
	}

	private ObjectDefinition morph() {
		int state = -1;
		if (morphVarbitIndex != -1) {
			VarBit varBit = VarBit.cache[morphVarbitIndex];
			int var = varBit.setting;
			int low = varBit.low;
			int high = varBit.high;
			int mask = Client.BIT_MASKS[high - low];
			state = clientInstance.settings[var] >> low & mask;
		} else if (morphVariableIndex != -1 && morphVariableIndex < clientInstance.settings.length) {
			state = clientInstance.settings[morphVariableIndex];
		}
        if (state < 0 || state >= morphisms.length || morphisms[state] == -1) {
            return null;
        } else {
            return ObjectDefinition.forID(morphisms[state]);
        }
	}

	public Model getRotatedModel() {
		int lastFrame = -1;
		if (animation != null) {
			int tickDelta = Client.loopCycle - currentFrameDuration;
			if (tickDelta > 100 && animation.loopOffset > 0) {
				tickDelta = 100;
			}
			while (tickDelta > animation.getDelay(currentFrameId)) {
				tickDelta -= animation.getDelay(currentFrameId);
				currentFrameId++;
				if (currentFrameId < animation.frameCount) {
					continue;
				}
				currentFrameId -= animation.loopOffset;
				if (currentFrameId >= 0 && currentFrameId < animation.frameCount) {
					continue;
				}
				animation = null;
				break;
			}
			currentFrameDuration = Client.loopCycle - tickDelta;
			if (animation != null) {
				lastFrame = animation.primaryFrames[currentFrameId];
			}
		}

		/*ObjectDefinition definition = morphisms != null ? morph() : ObjectDefinition.forID(id);*/
		ObjectDefinition definition = ObjectDefinition.forID(id);

		if (definition == null) {
			return null;
		} else {
			return definition.modelAt(type, orientation, anInt1603, center, anInt1605, anInt1606, lastFrame);
		}
	}
}
