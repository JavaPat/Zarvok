package ps.disergent.client.interfaces;

import java.util.Iterator;
import java.util.LinkedList;

import ps.disergent.client.*;

public class ExperienceCounter extends Interface {

	private static final LinkedList<SkillUpdate> gains = new LinkedList<>();

	// We no longer need a long-running queue buildup; keep it only to clear if toggled off.
	// If your project still calls gainsQueue elsewhere, leaving it here is harmless.
	private static final LinkedList<SkillUpdate> gainsQueue = new LinkedList<>();

	// Stacking window (adds XP to the current drop instead of creating endless drops)
	private static final long MERGE_WINDOW_MS = 800;
	private static long lastMerge = 0;

	private static int lastSkillTrained = -1;
	private static long lastExperienceDrop = 0;

	// Smooth movement timing
	private static long lastDrawTimeMs = 0;

	// Tuning (faster + smoother)
	private static final float DROP_SPEED_PX_PER_SEC = 80f; // increase for faster (try 180-320)
	private static final float START_Y = 120f;
	private static final float END_Y = -1f;

	public static void draw() {

		if (!ClientSettings.getBoolean("experience_counter")) {
			gains.clear();
			gainsQueue.clear();
			lastDrawTimeMs = 0;
			return;
		}

		int drawX = Client.instance.frameWidth - 316;

		// delta-time for smooth movement (FPS independent)
		long now = System.currentTimeMillis();
		if (lastDrawTimeMs == 0) lastDrawTimeMs = now;
		float dt = (now - lastDrawTimeMs) / 1000f; // seconds
		lastDrawTimeMs = now;

		RSFont font = Client.instance.newSmallFont;

		for (Iterator<SkillUpdate> it = gains.iterator(); it.hasNext(); ) {
			SkillUpdate update = it.next();

			// Smooth move up (faster)
			update.y -= (DROP_SPEED_PX_PER_SEC * dt);

			// Smooth fade based on progress from START_Y -> END_Y
			float t = (START_Y - update.y) / (START_Y - END_Y); // 0..1
			if (t < 0f) t = 0f;
			if (t > 1f) t = 1f;
			update.trans = (int) (256f * (1f - t));

			String number = TextClass.putCommasInNumber(update.experience);

			// NOTE: Your existing RSFont call doesn't use alpha.
			// This will still be smoother because movement is time-based.
			// If your RSFont has an alpha method, swap it here.
			font.drawBasicString(number, drawX, (int) (30 + update.y), Integer.MAX_VALUE, 0);

			int offsetx = 0;
			for (int i = 0; i < update.skills.length; i++) {
				if (update.skills[i] == 1) {
					Sprite icon = Client.getSprite(106 + i);

					if (i == 22)
						icon = Client.getSprite(106 + 21);
					if (i == 21)
						icon = Client.getSprite(128);

					icon.drawAdvancedSprite(drawX - 20 - offsetx, (int) (26 + update.y - (icon.myHeight / 2)));
					offsetx += 19;
				}
			}

			if (update.y <= END_Y) {
				it.remove();
			}
		}

		if (ClientSettings.getBoolean("experience_counter_total")) {

			// Total
			long total = 0;
			for (int exp : Client.instance.currentExp)
				total += exp;

			Sprite background = Client.getSprite(159);
			if (showExperienceCounterProgress()) {
				Sprite regular = Client.getSprite(159);
				background = regular.copy().getSubImage2(0, 0, regular.myWidth, regular.myHeight - 3);
			}

			background.drawTransparentSprite(drawX - 62, 1, 170);
			Client.getSprite(33).drawSprite(drawX - 60, 4);
			font.drawCenteredString("" + TextClass.putCommasInNumber(total), drawX + 12, 20, Integer.MAX_VALUE, 0);
		}

		if (showExperienceCounterProgress()) {
			int offsetY = !ClientSettings.getBoolean("experience_counter_total") ? 26 : 0;
			Client.getSprite(164).drawTransparentSprite(drawX - 62, 27 - offsetY, 170);
			Sprite progressPart = Client.getSprite(179);
			int currentLevel = Client.instance.maxStats[lastSkillTrained];
			int currentExperience = Client.instance.currentExp[lastSkillTrained];

			int experienceAtLevel = 0;
			if (currentLevel > 1)
				experienceAtLevel = Client.experienceForLevels[currentLevel - 2];
			else
				experienceAtLevel = 0;

			int currentExperienceProgress = currentExperience - experienceAtLevel;
			int experienceToNext = Client.experienceForLevels[currentLevel - 1] - experienceAtLevel;
			double percentToLevel = (double) currentExperienceProgress / (double) experienceToNext;
			if (currentLevel == 99)
				percentToLevel = 1.0d;

			for (int i = 0; i < (int) ((113d / 2d) * percentToLevel); i++) {
				progressPart.drawSprite(drawX - 59 + (i * 2), 29 - offsetY);
			}
		}
	}

	public static boolean showExperienceCounterProgress() {
		return System.currentTimeMillis() - lastExperienceDrop <= 20_000
				&& ClientSettings.getBoolean("experience_counter_progress")
				&& lastSkillTrained != -1
				&& (Client.instance.currentStats[lastSkillTrained] < 99
				|| lastSkillTrained == 5 && Client.instance.currentStats[5] < 990);
	}

	public static void skillUpdated(int skill, int experience) {
		if (!ClientSettings.getBoolean("experience_counter") || experience <= 0) return;

		long now = System.currentTimeMillis();

		// Merge into the current/last drop if still within the stacking window
		if (!gains.isEmpty() && (now - lastMerge) <= MERGE_WINDOW_MS) {
			SkillUpdate last = gains.getLast();
			last.experience += experience;
			last.skills[skill] = 1;

			// Refresh visibility so it doesn't drift off while you're still gaining xp
			last.y = Math.max(last.y, START_Y);

			lastSkillTrained = skill;
			lastExperienceDrop = now;
			lastMerge = now;
			return;
		}

		// Start a new drop
		SkillUpdate drop = new SkillUpdate(0, 0, 0f);
		drop.experience = experience;
		drop.skills[skill] = 1;

		if (gains.isEmpty()) {
			drop.y = START_Y;
		} else {
			SkillUpdate prev = gains.getLast();
			drop.y = (prev.y >= 60f) ? (prev.y + 20f) : START_Y;
		}

		gains.add(drop);

		lastSkillTrained = skill;
		lastExperienceDrop = now;
		lastMerge = now;
	}

	@Override
	public void load(TextDrawingArea[] fonts) {
	}

	@Override
	public boolean button(int button) {
		return false;
	}

	@Override
	public boolean configPacketReceived(int config, int value) {
		return false;
	}

	@Override
	public boolean configButtonClicked(int config, int value) {
		return false;
	}

	static class SkillUpdate {
		int skill;
		int experience;
		float y;                 // float for smooth movement
		int[] skills = new int[28];
		int trans = 256;

		public SkillUpdate(int skill, int experience, float y) {
			this.skill = skill;
			this.experience = experience;
			this.y = y;
		}
	}
}