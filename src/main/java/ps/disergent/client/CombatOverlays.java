package ps.disergent.client;

import java.util.ArrayList;
import java.util.Iterator;

public class CombatOverlays {

	private static final ArrayList<Overlay> overlays = new ArrayList<Overlay>();

	private static final ArrayList<Integer> collapsed = new ArrayList<Integer>();

	public static long lastChange = System.currentTimeMillis();

	private static int[] lastCurrents = new int[40];

	private static Entity lastCombatant = null;

	private static long combatantSet = 0;

	private static int boostedHeight = 0;

	public static int forcedCombatantIndex = -1;
	public static int forcedMaxHealth;
	public static int forcedCurrentHealth;
	public static boolean updateRequired = false;

	public static void clearOverlays() {
		overlays.clear();
	}

	public static void add(int opcode, int time) {
		for (Iterator<Overlay> it = overlays.iterator(); it.hasNext(); ) {
			if (it.next().opcode == opcode) {
				it.remove();
			}
		}
		time = (int) (((double) time) * 0.6);
		overlays.add(new Overlay(opcode, time));
	}

	public static void menuClick(int action, int i) {
		if (action == -100) {
			if (i < overlays.size()) {
				int opcode = overlays.get(i).opcode;
				if (collapsed.contains((Integer) opcode)) {
					collapsed.remove((Integer) opcode);
				} else {
					collapsed.add((Integer) opcode);
				}
			}
		}
	}

	public static boolean isOverlayHover() {
		if (!ClientSettings.getBoolean("timer_overlay"))
			return false;

		int x = 512;
		int y = Client.instance.frameHeight - 290;
		boolean fixed = Client.instance.fixed();
		Client c = Client.instance;

		int iterations = 0;
		for (int i = 0; i < overlays.size(); i++) {
			Overlay overlay = overlays.get(i);
			if (collapsed.contains(overlay.opcode)) {
				Sprite closed = Client.getSprite(462);
				x -= closed.myWidth;
				if (closed.hovered(x, y, fixed ? 4 : 0, fixed ? 4 : 0)) {
					c.menuActionName[c.menuActionRow] = overlay.getTitle();
					c.menuActionID[c.menuActionRow] = -100;
					c.menuActionCmd2[c.menuActionRow] = i;
					c.menuActionRow++;
					return true;
				}
			} else {
				Sprite open = Client.getSprite(461);
				x -= open.myWidth;
				if (open.hovered(x, y, fixed ? 4 : 0, fixed ? 4 : 0)) {
					c.menuActionName[c.menuActionRow] = overlay.getTitle();
					c.menuActionID[c.menuActionRow] = -100;
					c.menuActionCmd2[c.menuActionRow] = i;
					c.menuActionRow++;
					return true;
				}
			}

			if (++iterations >= 2) {
				iterations = 0;
				y -= 36;
				x = 512;
			}
		}
		return false;
	}

	public static void drawOverlays() {
		boolean draw = ClientSettings.getBoolean("timer_overlay");
		int x = 512;
		int y = Client.instance.frameHeight - 290;

		int iterations = 0;
		for (Iterator<Overlay> it = overlays.iterator(); it.hasNext(); ) {
			Overlay overlay = it.next();
			if (System.currentTimeMillis() - overlay.last >= 1000) {
				long difference = (System.currentTimeMillis() - overlay.last) - 1000;
				overlay.last = System.currentTimeMillis() - difference;
				if (--overlay.time <= 0) {
					it.remove();
					continue;
				}
			}

			if (draw) {
				if (collapsed.contains(overlay.opcode)) {
					Sprite closed = Client.getSprite(462);
					x -= closed.myWidth;
					closed.drawSprite(x, y);
				} else {
					Sprite open = Client.getSprite(461);
					Sprite sprite = overlay.getSprite();
					x -= open.myWidth - 1;
					open.drawSprite(x, y);
					if (sprite != null) {
						sprite.drawSprite(x + 26 - (sprite.myWidth / 2), y + 12 - (sprite.myHeight / 2));
					}
					Client.instance.newSmallFont.drawCenteredString("" + overlay.time, x + 26, y + 33, 0xFFFFFFF, 0);
				}

				if (++iterations >= 2) {
					iterations = 0;
					y -= 36;
					x = 512;
				}
			}
		}
	}

	public static void drawCombatant() {
		Client c = Client.instance;
		Player player = Client.myPlayer;

		if(!ClientSettings.getBoolean("combatant_overlay") && forcedCombatantIndex != -1) {
			Entity combatant;
			if (forcedCombatantIndex < 32768) {
				combatant = c.npcArray[forcedCombatantIndex];
			} else {
				combatant = c.playerArray[forcedCombatantIndex - 32_768];
			}

			if(combatant == null) {
				forcedCombatantIndex = -1;
				return;
			}

			String name;

			if (!ClientSettings.getBoolean("constitution") && updateRequired) {
				forcedCurrentHealth = (int) Math.ceil(((double) forcedCurrentHealth) / 10d);
				forcedMaxHealth = (int) Math.ceil(((double) forcedMaxHealth) / 10d);
			}

			if (combatant instanceof Player) {
				name = ((Player) combatant).name;
			} else {
				Npc npc = ((Npc) combatant);
				if (npc.definition != null) {
					name = npc.definition.name;
				} else {
					return;
				}
			}

			int x = 2;
			int y = 34 + boostedHeight - 14;

			Sprite sprite = Client.getSprite("combat_overlay");
			sprite.drawSprite(x, y);

			// Health
			int healthWidth = 180;
			int healthHeight = (38 / 2) - 1;
			int healthY = y + 20;

			double percent = ((double) forcedCurrentHealth) / ((double) forcedMaxHealth);
			int bars = (int) (((double) healthWidth) * percent);
			if (bars > healthWidth)
				bars = healthWidth;

			DrawingArea.drawPixels(x + 2, healthY, healthWidth, healthHeight, 0xcc0000);
			DrawingArea.drawPixels(x + 2, healthY, bars, healthHeight, 0x00cc00);

			c.newSmallFont
			 .drawCenteredString("@bla@" + forcedCurrentHealth + " / " + forcedMaxHealth, x + (healthWidth / 2), healthY + (healthHeight / 2) + 5, 0, 1);
			DrawingArea.drawPixels(x, healthY, healthWidth, 2, 0x121212);
			DrawingArea.drawPixels(x, healthY + healthHeight, healthWidth, 2, 0x121212);
			DrawingArea.drawPixels(x, healthY, 2, healthHeight, 0x121212);
			DrawingArea.drawPixels(x + healthWidth, healthY, 2, healthHeight + 2, 0x121212);

			if (c.newSmallFont.getTextWidth(name) > 69) {
				name = name.substring(0, name.length() - 5) + "...";
			}

			c.newSmallFont.drawCenteredString(name, x + (sprite.myWidth / 2), y + 15, 0xFD851A, 0);
			updateRequired = false;
			return;
		}

		int interacting = player.interactingEntity;
		if (interacting != -1 && interacting != 65_535) {
			Entity combatant = null;
			if (interacting < 32768) {
				combatant = c.npcArray[interacting];
			} else {
				combatant = c.playerArray[interacting - 32_768];
			}

			if (combatant != null) {
				for (int cycle : combatant.hitsLoopCycle) {
					if (cycle > Client.loopCycle) {
						lastCombatant = combatant;
						combatantSet = System.currentTimeMillis();
					}
				}
			}
		}

		if (lastCombatant != null) {
			String name = "null";
			int health = lastCombatant.currentHealth;
			int maxhealth = lastCombatant.maxHealth;


			if (!ClientSettings.getBoolean("constitution")) {
				health = (int) Math.ceil(((double) health) / 10d);
				maxhealth = (int) Math.ceil(((double) maxhealth) / 10d);
			}

			if (lastCombatant instanceof Player) {
				name = ((Player) lastCombatant).name;
			} else {
				Npc npc = ((Npc) lastCombatant);
				if (npc.definition != null) {
					name = npc.definition.name;
				} else {
					lastCombatant = null;
					return;
				}
			}

			if (ClientSettings.getBoolean("combatant_overlay")) {

				int x = 2;
				int y = 70 + boostedHeight - 10;
				int width = 126;
				int height = 38;

				// BG
				DrawingArea.drawTransparentPixels(x, y, width, height, 0x121212, 100);
				DrawingArea.drawPixels(x, y, width, 1, 0x121212);
				DrawingArea.drawPixels(x, y + height, width, 1, 0x121212);
				DrawingArea.drawPixels(x, y, 1, height, 0x121212);
				DrawingArea.drawPixels(x + width, y, 1, height + 1, 0x121212);

				// Health
				int healthWidth = width - 4;
				int healthHeight = height / 2 - 1;
				int healthX = x + 3;
				int healthY = y + 18;

				double percent = ((double) health) / ((double) maxhealth);
				int bars = (int) (((double) healthWidth) * percent);
				if (bars > healthWidth)
					bars = healthWidth;

				DrawingArea.drawTransparentPixels(healthX, healthY, healthWidth, healthHeight, 0xFF000D, 126);
				DrawingArea.drawTransparentPixels(healthX, healthY, bars, healthHeight, 0x0BFF03, 126);

				if (c.newBoldFont.getTextWidth(name) > width - 6)
					name = name.substring(0, 14).trim() + "...";

				c.newBoldFont.drawCenteredString(name, x + (width / 2), y + 13, 0xFFFFFFFF, 0);

				c.newSmallFont
				 .drawCenteredString(TextClass.putCommasInNumber(health) + "/" + TextClass.putCommasInNumber(maxhealth), healthX + (healthWidth / 2), healthY + (healthHeight / 2) + 5,
					0xFFFFFFFF, 0);
			}

			if (System.currentTimeMillis() - combatantSet >= 7_000) {
				lastCombatant = null;
			}
		}
	}

	public static void drawBoostedStats() {
		Client c = Client.instance;

		boolean[] boosted = new boolean[40];
		boolean draw = false;
		for (int i = 0; i < 7; i++) {
			if (i != 3 && i != 5 && c.maxStats[i] != c.currentStats[i]) {
				boosted[i] = true;
				draw = true;
			}
		}
		long elapsed = (System.currentTimeMillis() - lastChange) / 1_000;

		if (elapsed == 60 + (Client.instance.settings[615] == 1 ? 12 : 0))
			lastChange = System.currentTimeMillis();
		boostedHeight = 0;

		if (draw && ClientSettings.getBoolean("boosted_stats_overlay")) {
			int x = 2;
			int y = 70 - 10;

			int textX = x + 6;

			int length = 126;
			int height = 20;

			for (int i = 0; i < boosted.length; i++)
				if (boosted[i])
					height += 12;

			DrawingArea.drawTransparentPixels(x, y, length, height, 0x121212, 90);
			DrawingArea.drawPixels(x, y - 1, length, 1, 0x121212);
			DrawingArea.drawPixels(x, y + height, length, 1, 0x121212);
			DrawingArea.drawPixels(x, y, 1, height, 0x121212);
			DrawingArea.drawPixels(x + length, y - 1, 1, height + 2, 0x121212);

			RSFont font = c.newSmallFont;
			font.drawString("<col=F5F5F5>Next change:", textX, y + 12);
			font.drawString("<col=F5F5F5>" + String.valueOf(60 - elapsed + (Client.instance.settings[615] == 1 ? 12 : 0)), textX + 96, y + 12);
			//126 across
			//clientsettings
			int stats = 0;
			for (int i = 0; i < boosted.length; i++) {
				if (boosted[i]) {
					String color = "<col=" + (c.currentStats[i] > c.maxStats[i] ? "01F901" : "FF000D") + ">";
					font.drawString("<col=F5F5F5>" + TextClass.fixName(Skills.skillNamesCorrect[i]) + ":", textX, y + 14 + 12 + (stats * 12));
					String s = color + c.currentStats[i] + "</col><col=F5F5F5>/" + c.maxStats[i];
					font.drawString(s, textX + 108 - c.newSmallFont.getTextWidth(s), y + 14 + 12 + (stats * 12));
					boostedHeight = stats * 12;
					stats++;
				}
			}

			boostedHeight += 32;
		}

		for (int i = 0; i < c.currentStats.length; i++) {
			if (i != 5 && lastCurrents[i] != c.currentStats[i]) {
				if (Math.abs(lastCurrents[i] - c.currentStats[i]) == 1) {
					lastChange = System.currentTimeMillis();
				}
			}
		}

		for (int i = 0; i < c.currentStats.length; i++)
			lastCurrents[i] = c.currentStats[i];
	}


	public static class Overlay {
		public int opcode;

		public int time;

		public long last = System.currentTimeMillis();

		private int x = 512, y = Client.instance.frameHeight - 222;

		public Overlay(int opcode, int time) {
			this.opcode = opcode;
			this.time = time;

			if (Client.instance.fixed()) {
				if (Client.instance.walkableInterfaces.contains(197)) {
					y -= 80;
				}
			}
		}

		public void setX(int x) {
			this.x = x;
		}

		public void setY(int y) {
			this.y = y;
		}

		public Sprite getSprite() {
			int id = -1;
			switch (opcode) {
				case 0:
					id = 463;
					break; // Barrage
				case 1:
					id = 464;
					break; // Veng
				case 2:
					id = 465;
					break; // TB
				case 3: // Overload
					return ItemDefinition.getSprite(15332, 1, -1);
				case 4: // Antipoison
					return ItemDefinition.getSprite(2446, 1, -1);
				case 5: // Super anti fire
					return ItemDefinition.getSprite(15304, 1, -1);
				 case 6:  
					 return ItemDefinition.getSprite(50724, 1, -1); // Double Hit Chance (whip icon example)
			        case 7:  
			        	return ItemDefinition.getSprite(11700, 1, -1); // Critical Strike (godsword example)
			        case 8:  
			        	return ItemDefinition.getSprite(11846, 1, -1); // Life Steal
			        case 9: 
			        	return ItemDefinition.getSprite(560, 1, -1);   // Prayer Leech (death rune example)
			        case 10: 
			        	return ItemDefinition.getSprite(2440, 1, -1);  // Defence Boost (super def)
			        case 11: 
			        	return ItemDefinition.getSprite(2436, 1, -1);  // Accuracy Boost (super att)
			        case 12: return ItemDefinition.getSprite(2442, 1, -1);  // Damage Reduction (super str)
			        case 13: 
			        	return ItemDefinition.getSprite(11283, 1, -1); // Reflect Damage (dfs-ish)
			        case 14: 
			        	return ItemDefinition.getSprite(6585, 1, -1);  // Berserker Mode (fury example)
			        case 15: 
			        	return ItemDefinition.getSprite(2572, 1, -1);  // Double Drop Rate (ring of wealth)
			        case 16: 
			        	return ItemDefinition.getSprite(995, 1, -1);   // Double Loot (coins)
			        case 17: 
			        	return ItemDefinition.getSprite(2528, 1, -1);  // Bonus Exp (lamp example)
			        case 18: 
			        	return ItemDefinition.getSprite(12791, 1, -1); // Fast Skilling (bond-ish)
			        case 19: 
			        	return ItemDefinition.getSprite(11941, 1, -1); // Double Points (loot crate example)
			        case 20: 
			        	return ItemDefinition.getSprite(11840, 1, -1); // Boss Damage Boost
			        case 21: 
			        	return ItemDefinition.getSprite(13263, 1, -1); // Slayer Damage Boost (slayer helm)
			        case 22: 
			        	return ItemDefinition.getSprite(4155, 1, -1);  // Slayer Exp Boost (slayer gem)
			        case 23: 
			        	return ItemDefinition.getSprite(11944, 1, -1); // Drop Rate Boss Only
			        case 24: 
			        	return ItemDefinition.getSprite(861, 1, -1);   // Executioner (msb example)
			        case 25: 
			        	return ItemDefinition.getSprite(12625, 1, -1); // Unlimited Run (stamina potion)
			        case 26: 
			        	return ItemDefinition.getSprite(10008, 1, -1); // No Item Degrade (barrows repair-ish)
			        case 27: 
			        	return ItemDefinition.getSprite(2434, 1, -1);  // Prayer Drain Reduction (pray pot)
			        case 28: 
			        	return ItemDefinition.getSprite(23224, 1, -1); // Spec Regen (lightbearer-ish)
			        case 29: 
			        	return ItemDefinition.getSprite(6199, 1, -1);  // Auto Banking (mystery box example)

			        // if you add 30-39:
			        case 30: 
			        	return ItemDefinition.getSprite(995, 1, -1);
			        case 31: 
			        	return ItemDefinition.getSprite(995, 1, -1);
			        case 32: 
			        	return ItemDefinition.getSprite(995, 1, -1);
			        case 33: 
			        	return ItemDefinition.getSprite(995, 1, -1);
			        case 34: 
			        	return ItemDefinition.getSprite(995, 1, -1);
			        case 35: 
			        	return ItemDefinition.getSprite(995, 1, -1);
			        case 36: 
			        	return ItemDefinition.getSprite(995, 1, -1);
			        case 37:
			        	return ItemDefinition.getSprite(995, 1, -1);
			        case 38: 
			        	return ItemDefinition.getSprite(995, 1, -1);
			        case 39: 
			        	return ItemDefinition.getSprite(995, 1, -1);
			    }
			
			return Client.getSprite(id);
		}

		public String getTitle() {
		    switch (opcode) {
		        case 0:  return "Freeze";
		        case 1:  return "Vengeance";
		        case 2:  return "Teleblock";
		        case 3:  return "Overload";
		        case 4:  return "Poison Immunity";
		        case 5:  return "Dragonfire Immunity";
		        //
		        case 6:  return "Double Hit Chance";
		        case 7:  return "Critical Strike";
		        case 8:  return "Life Steal";
		        case 9:  return "Prayer Leech";
		        case 10: return "Defence Boost";
		        case 11: return "Accuracy Boost";
		        case 12: return "Damage Reduction";
		        case 13: return "Reflect Damage";
		        case 14: return "Berserker Mode";
		        case 15: return "Double Drop Rate";
		        case 16: return "Double Loot";
		        case 17: return "Bonus Exp";
		        case 18: return "Fast Skilling";
		        case 19: return "Double Points";
		        case 20: return "Boss Damage Boost";
		        case 21: return "Slayer Damage Boost";
		        case 22: return "Slayer Exp Boost";
		        case 23: return "Boss Drop Rate";
		        case 24: return "Executioner";
		        case 25: return "Unlimited Run";
		        case 26: return "No Item Degrade";
		        case 27: return "Prayer Drain Reduction";
		        case 28: return "Special Attack Regen";
		        case 29: return "Auto Banking";
		        // 30-39 if you add them on server:
		        case 30: return "Overlay 30";
		        case 31: return "Overlay 31";
		        case 32: return "Overlay 32";
		        case 33: return "Overlay 33";
		        case 34: return "Overlay 34";
		        case 35: return "Overlay 35";
		        case 36: return "Overlay 36";
		        case 37: return "Overlay 37";
		        case 38: return "Overlay 38";
		        case 39: return "Overlay 39";
		    }
		    return "???";
		}
	}

}

