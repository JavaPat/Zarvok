package ps.disergent.client;
// Decompiled by Jad v1.5.8f. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 


public class Entity extends Renderable {

	public final int index = -1;

	public final int[] smallX;

	public final int[] smallY;

	final int[] hitArray;

	final int[] hitMarkTypes;

	final int[] hitsLoopCycle;

	final int[] hitsOpacityCycle;

	final int[] hitsIcon;

	final boolean[] aBooleanArray1553;

	public int entScreenX;

	public int entScreenY;

	public int interactingEntity;

	public String textSpoken;

	public int height;

	public int turnDirection;

	public int forcedAnimationId;

	public int loopCycleStatus;

	public int currentHealth;

	public int maxHealth;

	public int x;

	public int y;

	public int nextAnimationFrame;

	public int nextIdleAnimationFrame;

	public int nextGraphicsAnimationFrame;

	int anInt1503;

	int anInt1504;

	int runAnimation;

	int idleAnimation;

	int turnAnimation;

	int anInt1513;

	int idleAnimationId;

	int anInt1518;

	int anInt1519;

	int graphic;

	int currentAnimation;

	int anInt1522;

	int graphicDelay;

	int graphicHeight;

	int smallXYIndex;

	int forcedAnimFrame;

	int anInt1528;

	int animationDelay;

	int anInt1530;

	int anInt1531;

	int textCycle;

	int anInt1537;

	int anInt1538;

	int anInt1539;

	int anInt1540;

	boolean aBoolean1541;

	int anInt1542;

	int firstForcedX;

	int secondForcedX;

	int firstForcedY;

	int secondForcedY;

	int firstForcedCycle;

	int secondForcedCycle;

	int forcedFace;

	int anInt1552;

	int walkingAnimation;

	int halfTurnAnimation;

	int quarterClockwiseTurnAnimation;

	int quarterAntiClockwiseTurnAnimation;

	Entity() {
		smallX = new int[10];
		smallY = new int[10];
		interactingEntity = -1;
		anInt1504 = 32;
		runAnimation = -1;
		height = 200;
		idleAnimation = -1;
		turnAnimation = -1;
		hitArray = new int[4];
		hitMarkTypes = new int[4];
		hitsLoopCycle = new int[4];
		hitsOpacityCycle = new int[4];
		hitsIcon = new int[4];
		idleAnimationId = -1;
		graphic = -1;
		forcedAnimationId = -1;
		loopCycleStatus = -1000;
		textCycle = 100;
		anInt1540 = 1;
		aBoolean1541 = false;
		aBooleanArray1553 = new boolean[10];
		walkingAnimation = -1;
		halfTurnAnimation = -1;
		quarterClockwiseTurnAnimation = -1;
		quarterAntiClockwiseTurnAnimation = -1;
	}

	public final void setPos(int i, int j, boolean flag) {
		if (forcedAnimationId != -1 && Animation.getAnim(this, forcedAnimationId).anInt364 == 1)
			forcedAnimationId = -1;
		if (!flag) {
			int k = i - smallX[0];
			int l = j - smallY[0];
			if (k >= -8 && k <= 8 && l >= -8 && l <= 8) {
				if (smallXYIndex < 9)
					smallXYIndex++;
				for (int i1 = smallXYIndex; i1 > 0; i1--) {
					smallX[i1] = smallX[i1 - 1];
					smallY[i1] = smallY[i1 - 1];
					aBooleanArray1553[i1] = aBooleanArray1553[i1 - 1];
				}

				smallX[0] = i;
				smallY[0] = j;
				aBooleanArray1553[0] = false;
				return;
			}
		}
		smallXYIndex = 0;
		anInt1542 = 0;
		anInt1503 = 0;
		smallX[0] = i;
		smallY[0] = j;
		x = smallX[0] * 128 + anInt1540 * 64;
		y = smallY[0] * 128 + anInt1540 * 64;
	}

	public final void method446() {
		smallXYIndex = 0;
		anInt1542 = 0;
	}

	public final void updateHitData(int j, int k, int l, int icon) {
		for (int i1 = 0; i1 < 4; i1++)
			if (hitsLoopCycle[i1] <= l) {
				hitArray[i1] = k;
				hitMarkTypes[i1] = j;
				hitsLoopCycle[i1] = l + 70;
				hitsOpacityCycle[i1] = 0;
				hitsIcon[i1] = icon;
				return;
			}
	}

	public final void moveInDir(boolean flag, int i) {
		int j = smallX[0];
		int k = smallY[0];
		if (i == 0) {
			j--;
			k++;
		}
		if (i == 1)
			k++;
		if (i == 2) {
			j++;
			k++;
		}
		if (i == 3)
			j--;
		if (i == 4)
			j++;
		if (i == 5) {
			j--;
			k--;
		}
		if (i == 6)
			k--;
		if (i == 7) {
			j++;
			k--;
		}
		if (forcedAnimationId != -1 && Animation.getAnim(this, forcedAnimationId).anInt364 == 1)
			forcedAnimationId = -1;
		if (smallXYIndex < 9)
			smallXYIndex++;
		for (int l = smallXYIndex; l > 0; l--) {
			smallX[l] = smallX[l - 1];
			smallY[l] = smallY[l - 1];
			aBooleanArray1553[l] = aBooleanArray1553[l - 1];
		}
		smallX[0] = j;
		smallY[0] = k;
		aBooleanArray1553[0] = flag;
	}

	public boolean isVisible() {
		return false;
	}
}
