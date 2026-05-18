package ps.disergent.client;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import ps.disergent.client.privilege.Crown;

public final class Player extends Entity {

	// === Model-highlight state (one per equipment slot) ===
	public Model[]   highlightModels  = new Model[14];   // animated sub-model per slot to re-render flat
	public int[]     highlightColors  = new int[14];     // ARGB color per slot
	public boolean[] highlightEnabled = new boolean[14]; // gate per slot

	// Optional single-weapon fields (kept for compatibility; unused by the new per-slot system)
	public Model equippedWeaponHighlightModel = null;
	public int equippedHighlightColor = 0xFF00FF;
	public boolean equippedHighlightEnabled = false;

	// === Highlight registry (itemId -> ARGB). Register with setHighlight(...) at startup. ===
	private static final Map<Integer, Integer> HIGHLIGHT_ITEMS = new HashMap<>(4151,4913);
	/** Register or update a highlight color for an item id. Accepts 0xRRGGBB or 0xAARRGGBB. */
	public static void setHighlight(int itemId, int argbOrRgb) {
		int argb = (argbOrRgb & 0xFF000000) == 0 ? (0xFF000000 | argbOrRgb) : argbOrRgb;
		HIGHLIGHT_ITEMS.put(itemId, argb);
	}
	private static boolean highlightHas(int itemId) { return HIGHLIGHT_ITEMS.containsKey(itemId); }
	private static int highlightColor(int itemId) {
		Integer v = HIGHLIGHT_ITEMS.get(itemId);
		return v != null ? v : 0xFFFF00FF; // magenta fallback
	}

	// === Equipment slot constants ===
	public static final int head = 0;
	public static final int cape = 1;
	public static final int necklace = 2;
	public static final int weapon = 3;
	public static final int body = 4;
	public static final int shield = 5;
	public static final int enchantment = 6;
	public static final int legs = 7;
	public static final int sigil = 8;
	public static final int gloves = 9;
	public static final int boots = 10;
	public static final int arrows = 11;

	static final int[] skinColor2 = {4540, 4529, 5674, 5667, 5785, 6802, 8072, 4562};

	static MRUNodes mruNodes = new MRUNodes(320);

	public final int[] equipment;
	final int[] appearanceColor;

	public String title;
	public boolean titleBehindName;
	public int bountyHunterIcon;

	private List<Crown> crowns = new ArrayList<>();

	public boolean skulled = false;

	public NpcDefinition npcDefinition;
	public int team;
	public int gender;
	public String name;
	public int combatLevel;
	public int headIcon;
	public int skullIcon;
	public int hintIcon;

	public int anInt1707;
	public boolean visible;
	boolean aBoolean1699;

	int anInt1708;
	int anInt1709;
	int anInt1711;
	int anInt1712;
	int anInt1713;

	Model aModel_1714;

	int anInt1719;
	int anInt1720;
	int anInt1721;
	int anInt1722;

	int skill;

	private long aLong1697;
	private long appearance;

	public Player() {
		aLong1697 = -1L;
		aBoolean1699 = false;
		appearanceColor = new int[5];
		visible = false;
		equipment = new int[14];
	}

	public Model getRotatedModel() {
		if (!visible) return null;
		Model animatedModel = getAnimatedModel();
		if (animatedModel == null) return null;

		super.height = animatedModel.modelHeight;
		animatedModel.aBoolean1659 = true;

		if (aBoolean1699) return animatedModel;

		if (super.graphic != -1 && super.currentAnimation != -1) {
			Graphic graphic = Graphic.lookup(this, super.graphic);
			if (graphic != null) {
				Animation animation = graphic.animation;
				if (animation != null) {
					Model graphicModel = graphic.getModel();
					int frame = animation.primaryFrames[super.currentAnimation];
					if (Frame.getHeader(frame) == null) {
						graphicModel = null;
					}
					if (graphicModel != null) {
						Model model = new Model(true, Frame.isInvalid(super.currentAnimation), false, graphicModel);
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

						Model[] models = {animatedModel, model};
						animatedModel = new Model(models);
					}
				}
			}
		}

		if (aModel_1714 != null) {
			if (Client.loopCycle >= anInt1708) aModel_1714 = null;
			if (Client.loopCycle >= anInt1707 && Client.loopCycle < anInt1708) {
				Model model_1 = aModel_1714;
				model_1.translate(anInt1711 - super.x, anInt1712 - anInt1709, anInt1713 - super.y);
				if (super.turnDirection == 512) {
					model_1.rotateClockwise(); model_1.rotateClockwise(); model_1.rotateClockwise();
				} else if (super.turnDirection == 1024) {
					model_1.rotateClockwise(); model_1.rotateClockwise();
				} else if (super.turnDirection == 1536) {
					model_1.rotateClockwise();
				}
				Model combo[] = {animatedModel, model_1};
				animatedModel = new Model(combo);
				if (super.turnDirection == 512) {
					model_1.rotateClockwise();
				} else if (super.turnDirection == 1024) {
					model_1.rotateClockwise(); model_1.rotateClockwise();
				} else if (super.turnDirection == 1536) {
					model_1.rotateClockwise(); model_1.rotateClockwise(); model_1.rotateClockwise();
				}
				model_1.translate(super.x - anInt1711, anInt1709 - anInt1712, super.y - anInt1713);
			}
		}

		animatedModel.aBoolean1659 = true;
		return animatedModel;
	}

	public void updatePlayer(Stream stream) {
		stream.position = 0;
		gender = stream.readUnsignedByte();
		headIcon = stream.readUnsignedByte();
		bountyHunterIcon = stream.readUnsignedByte();
		skulled = stream.readUShort() == 1;
		npcDefinition = null;
		team = 0;

		for (int j = 0; j < 12; j++) {
			int k = stream.readUnsignedByte();
			if (k == 0) {
				equipment[j] = 0;
				continue;
			}
			int i1 = stream.readUnsignedByte();
			equipment[j] = (k << 8) + i1;
			if (j == 0 && equipment[0] == 65535) {
				npcDefinition = NpcDefinition.forID(stream.readUShort());
				break;
			}
			if (equipment[j] >= 512 && equipment[j] - 512 < ItemDefinition.TOTAL_ITEMS) {
				ItemDefinition def = ItemDefinition.forID(equipment[j] - 512);
				int l1 = def.team;
				if (l1 != 0) team = l1;
			}
		}

		for (int l = 0; l < 5; l++) {
			int j1 = stream.readUnsignedByte();
			if (j1 < 0 || j1 >= Client.VALID_COLORS[l].length) j1 = 0;
			appearanceColor[l] = j1;
		}

		super.idleAnimation = stream.readUShort();
		if (super.idleAnimation == 65535) super.idleAnimation = -1;

		super.turnAnimation = stream.readUShort();
		if (super.turnAnimation == 65535) super.turnAnimation = -1;

		super.walkingAnimation = stream.readUShort();
		if (super.walkingAnimation == 65535) super.walkingAnimation = -1;

		super.halfTurnAnimation = stream.readUShort();
		if (super.halfTurnAnimation == 65535) super.halfTurnAnimation = -1;

		super.quarterClockwiseTurnAnimation = stream.readUShort();
		if (super.quarterClockwiseTurnAnimation == 65535) super.quarterClockwiseTurnAnimation = -1;

		super.quarterAntiClockwiseTurnAnimation = stream.readUShort();
		if (super.quarterAntiClockwiseTurnAnimation == 65535) super.quarterAntiClockwiseTurnAnimation = -1;

		super.runAnimation = stream.readUShort();
		if (super.runAnimation == 65535) super.runAnimation = -1;

		if (npcDefinition != null) {
			turnAnimation = -1;
			runAnimation = -1;

			idleAnimation = npcDefinition.standAnimation;
			walkingAnimation = npcDefinition.walkingAnimation;
			halfTurnAnimation = npcDefinition.halfTurnAnimation;
			quarterClockwiseTurnAnimation = npcDefinition.rotateClockwiseAnimation;
			quarterAntiClockwiseTurnAnimation = npcDefinition.rotateAnticlockwiseAnimation;
		}

		name = TextClass.fixName(TextClass.nameForLong(stream.readQWord()));
		if (this == Client.instance.playerArray[Client.instance.myPlayerIndex]) Client.instance.inputTaken = true;
		combatLevel = stream.readUnsignedByte();
		int amountOfCrowns = stream.readUnsignedByte();
		crowns.clear();
		if (amountOfCrowns > 0) {
			for (; amountOfCrowns > 0; amountOfCrowns--) {
				int crownId = stream.readUnsignedByte();
				Crown crown = Crown.values()[crownId];
				crowns.add(crown);
			}
		}
		title = stream.readString();
		titleBehindName = stream.readUnsignedByte() == 0;

		int firstCustomSlot = stream.readShort() + 512;
		int secondCustomSlot = stream.readShort() + 512;

		if(firstCustomSlot == 512) firstCustomSlot = 0;
		if(secondCustomSlot == 512) secondCustomSlot = 0;

		equipment[12] = firstCustomSlot;
		equipment[13] = secondCustomSlot;

		visible = true;

		appearance = 0L;

		for (int k1 = 0; k1 < 12; k1++) {
			appearance <<= 4;
			if (equipment[k1] >= 256) appearance += equipment[k1] - 256;
		}
		appearance += equipment[12];
		appearance += equipment[13];
		equipment[12] = firstCustomSlot;
		equipment[13] = secondCustomSlot;
		if (equipment[0] >= 256) appearance += equipment[0] - 256 >> 4;
		if (equipment[1] >= 256) appearance += equipment[1] - 256 >> 8;
		for (int i2 = 0; i2 < 5; i2++) {
			appearance <<= 3;
			appearance += appearanceColor[i2];
		}
		appearance <<= 1;
		appearance += gender;
	}

	public Model getAnimatedModel() {
		if (npcDefinition != null) {
			int frame = -1;
			if (super.forcedAnimationId >= 0 && super.animationDelay == 0)
				frame = Animation.getAnim(this, super.forcedAnimationId).primaryFrames[super.forcedAnimFrame];
			else if (super.idleAnimationId >= 0)
				frame = Animation.getAnim(this, super.idleAnimationId).primaryFrames[super.anInt1518];
			Model model = npcDefinition.getAnimatedModel(-1, frame, null);
			return model;
		}

		long cachedAppearance = appearance;

		int currentFrame = -1;
		int nextFrame = -1;
		int cycle1 = 0;
		int cycle2 = 0;

		int i1 = -1;
		int leftHandItem = -1;
		int rightHandItem = -1;

		boolean oldschool = false;
		boolean oldschool2 = false;

		if (super.forcedAnimationId >= 0 && super.animationDelay == 0) {
			Animation animation = Animation.getAnim(this, super.forcedAnimationId);
			oldschool = animation.isOSRS;
			currentFrame = animation.primaryFrames[super.forcedAnimFrame];
			if (super.nextAnimationFrame < animation.primaryFrames.length) {
				nextFrame = animation.primaryFrames[super.nextAnimationFrame];
			}
			cycle1 = animation.durations[super.forcedAnimFrame];
			cycle2 = super.anInt1528;
			if (super.idleAnimationId >= 0 && super.idleAnimationId != super.idleAnimation) {
				Animation idleAnimation = Animation.getAnim(this, super.idleAnimationId);
				i1 = idleAnimation.primaryFrames[super.anInt1518];
				oldschool2 = idleAnimation.isOSRS;
			} else {
				oldschool2 = oldschool;
			}
			if (animation.playerOffhand >= 0) {
				leftHandItem = animation.playerOffhand;
				cachedAppearance += leftHandItem - equipment[5] << 8;
			}
			if (animation.playerMainhand >= 0) {
				rightHandItem = animation.playerMainhand;
				cachedAppearance += rightHandItem - equipment[3] << 16;
			}
		} else if (super.idleAnimationId >= 0) {
			Animation animation = Animation.getAnim(this, super.idleAnimationId);
			currentFrame = animation.primaryFrames[super.anInt1518];
			nextFrame = animation.primaryFrames[super.nextIdleAnimationFrame];
			cycle1 = animation.durations[super.anInt1518];
			cycle2 = super.anInt1519;
			oldschool = animation.isOSRS;
		}

		Model item = (Model) mruNodes.insertFromCache(cachedAppearance);

		// capture raw per-slot parts before combine:
		Model[] partBase = new Model[14];
		// ALWAYS collect per-slot raw parts for highlighting, even if the full model came from cache
		{
		    int rh = rightHandItem, lh = leftHandItem;
		    for (int index = 0; index < 14; index++) {
		        int equipmentId = equipment[index];
		        if (rh >= 0 && index == Player.weapon) equipmentId = rh;
		        if (lh >= 0 && index == Player.shield) equipmentId = lh;

		        if (equipmentId >= 256 && equipmentId < 512) {
		            Model m = IdentityKit.cache[equipmentId - 256].getModel(false);
		            partBase[index] = m; // may be null; that’s fine
		        } else if (equipmentId >= 512) {
		            ItemDefinition def = ItemDefinition.forID(equipmentId - 512, false, false);
		            Model m = offset(index, def).getModel(gender);
		            partBase[index] = m;
		        } else {
		            partBase[index] = null;
		        }
		    }
		}


		if (item == null) {
			boolean flag = false;
			for (int index = 0; index < 14; index++) {
				int equipmentId = equipment[index];
				if (rightHandItem >= 0 && index == 3) equipmentId = rightHandItem;
				if (leftHandItem  >= 0 && index == 5) equipmentId = leftHandItem;
				if (equipmentId >= 256 && equipmentId < 512 && !IdentityKit.cache[equipmentId - 256].bodyModelExists(false)) flag = true;
				if (equipmentId >= 512 && !ItemDefinition.forID(equipmentId - 512, false, false).method195(gender)) flag = true;
			}
			if (flag) {
				if (aLong1697 != -1L) item = (Model) mruNodes.insertFromCache(aLong1697);
				if (item == null) return null;
			}
		}

		if (item == null) {
			Model models[] = new Model[14];
			int count = 0;

			for (int index = 0; index < 14; index++) {
				int equipmentId = equipment[index];
				if (rightHandItem >= 0 && index == 3) equipmentId = rightHandItem;
				if (leftHandItem  >= 0 && index == 5) equipmentId = leftHandItem;

				if (equipmentId >= 256 && equipmentId < 512) {
					Model m = IdentityKit.cache[equipmentId - 256].getModel(false);
					if (m != null) {
						models[count++] = m;
						partBase[index] = m;
					}
				} else if (equipmentId >= 512) {
					ItemDefinition def = ItemDefinition.forID(equipmentId - 512, false, false);
					Model m = offset(index, def).getModel(gender);
					if (m != null) {
						models[count++] = m;
						partBase[index] = m; // capture per slot
					}
				}
			}

			item = new Model(count, models);

			for (int index = 0; index < 5; index++) if (appearanceColor[index] != 0) {
				item.setColors(Client.VALID_COLORS[index][0], Client.VALID_COLORS[index][appearanceColor[index]]);
				if (index == 4) item.setColors(skinColor2[0], skinColor2[appearanceColor[index]]);
				if (index == 1) item.setColors(Client.anIntArray1204[0], Client.anIntArray1204[appearanceColor[index]]);
			}

			item.skin();
			int playersize = 128;
			item.scale(playersize, playersize, playersize);
			item.light(64, 850, -30, -50, -30, true);
			mruNodes.removeFromCache(item, cachedAppearance);
			aLong1697 = cachedAppearance;
		}

		if (aBoolean1699) return item;

		boolean tween = oldschool == oldschool2 && ClientSettings.getBoolean("tweening");

		Model model_2 = Model.EMPTY_MODEL;
		model_2.method464(item, Frame.isInvalid(currentFrame) & Frame.isInvalid(i1));

		if (currentFrame != -1 && i1 != -1) {
			if (oldschool) {
				model_2.apply_osrs(Animation.getAnim(this, super.forcedAnimationId).interleaveOrder, i1, currentFrame);
			} else {
				model_2.apply(Animation.getAnim(this, super.forcedAnimationId).interleaveOrder, i1, currentFrame);
			}
		} else if (tween && currentFrame != -1 && nextFrame != -1) {
			model_2.method470Tween(currentFrame, nextFrame, cycle1, cycle2, oldschool);
		} else if (currentFrame != -1) {
			if (oldschool) model_2.apply_osrs(currentFrame);
			else           model_2.apply_602(currentFrame);
		}

		// === per-slot animated highlight submodels ===
		for (int s = 0; s < 14; s++) {
			highlightModels[s] = null;
			highlightEnabled[s] = false;
			highlightColors[s] = 0;
		}

		int[] slots = {
			Player.weapon, Player.shield, Player.cape, Player.head, Player.body,
			Player.legs, Player.gloves, Player.boots, Player.necklace, Player.arrows,
			Player.enchantment, Player.sigil
		};

		for (int s : slots) {
			Model base = partBase[s];
			if (base == null) continue;

			int eq = equipment[s];
			int itemId = (eq >= 512) ? (eq - 512) : -1;
			if (itemId == -1) continue;

			if (!highlightHas(itemId)) continue;

			Model anim = animatePart(base, currentFrame, nextFrame, cycle1, cycle2, i1, oldschool, tween);
			if (anim != null) {
				highlightModels[s]  = anim;
				highlightEnabled[s] = true;
				highlightColors[s]  = highlightColor(itemId);
			}
		}

		model_2.method466();
		model_2.faceGroups = null;
		model_2.vertexGroups = null;

		return model_2;
	}

	/** Animate a single part with the same frames/tween as the main model, then prep it to align. */
	private Model animatePart(Model source,
	                          int currentFrame, int nextFrame, int cycle1, int cycle2,
	                          int i1, boolean oldschool, boolean tween) {
		if (source == null) return null;

		Model work = Model.EMPTY_MODEL;
		work.method464(source, Frame.isInvalid(currentFrame) & Frame.isInvalid(i1));

		if (currentFrame != -1 && i1 != -1) {
			if (oldschool) {
				work.apply_osrs(Animation.getAnim(this, super.forcedAnimationId).interleaveOrder, i1, currentFrame);
			} else {
				work.apply(Animation.getAnim(this, super.forcedAnimationId).interleaveOrder, i1, currentFrame);
			}
		} else if (tween && currentFrame != -1 && nextFrame != -1) {
			work.method470Tween(currentFrame, nextFrame, cycle1, cycle2, oldschool);
		} else if (currentFrame != -1) {
			if (oldschool) work.apply_osrs(currentFrame);
			else           work.apply_602(currentFrame);
		}

		work.method466();
		work.faceGroups = null;
		work.vertexGroups = null;

		// Match player prep so it lines up
		work.skin();
		int playersize = 128;
		work.scale(playersize, playersize, playersize);
		work.light(64, 850, -30, -50, -30, true);

		return work;
	}

	public ItemDefinition offset(int index, ItemDefinition definition) {
		definition.setByte154(definition.getOrigByte154());
		definition.setByte205(definition.getOrigByte205());
		definition.equipOffsetFemale1 = 0;
		definition.equipOffsetFemale2 = 0;
		definition.equipOffsetMale1 = 0;
		definition.equipOffsetMale2 = 0;

		if (index == Player.gloves) {
			if (!definition.oldschool) {
				definition.setByte154(definition.getOrigByte154() + 8);
				definition.setByte205(definition.getOrigByte205() - 2);
				definition.equipOffsetMale2 = 0;
				definition.equipOffsetFemale2 = 0;
			} else {
				definition.setByte154(definition.getOrigByte154());
				definition.setByte205(definition.getOrigByte205());
			}
		}

		if (index == Player.head) {
			if (!definition.oldschool) {
				definition.setByte154(definition.getOrigByte154() + 10);
				definition.setByte205(definition.getOrigByte205() + 6);
			}
		}

		if (index == Player.legs) {
			if (!definition.oldschool) {
				definition.setByte154(definition.getOrigByte154() + 6);
			}
		}

		if (index == Player.body) {
			if (!definition.oldschool) {
				definition.setByte154(definition.getOrigByte154() + 6);
				definition.setByte205(definition.getOrigByte205() + 4);
			}
		}

		if (index == Player.necklace) {
			if (!definition.oldschool) {
				definition.setByte154(definition.getOrigByte154() + 10);
				definition.setByte205(definition.getOrigByte205() + 8);
				definition.equipOffsetFemale1 = 0;
				definition.equipOffsetFemale2 = -4;
			}
		}

		if (index == Player.shield) {
			if (!definition.oldschool) {
				definition.equipOffsetFemale1 = -4;
				definition.setByte205(definition.getOrigByte205() - 8);
				definition.setByte154(definition.getOrigByte154() - 8);
			}
		}

		if (index == Player.cape) {
			if (!definition.oldschool) {
				definition.setByte154(definition.getOrigByte154() + 8);
			}
		}

		return definition;
	}

	public boolean isVisible() { return visible; }
	public final List<Crown> getCrowns() { return crowns; }
}
