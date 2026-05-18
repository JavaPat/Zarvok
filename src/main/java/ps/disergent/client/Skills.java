package ps.disergent.client;
// Decompiled by Jad v1.5.8f. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 


public final class Skills {

	public static final int skillsCount = 23;

	public static final String[] skillNamesCorrect = {"attack", "defence", "strength", "hitpoints", "ranged", "prayer", "magic", "cooking", "woodcutting", "fletching", "fishing",
	 "firemaking", "crafting", "smithing", "mining", "herblore", "agility", "thieving", "slayer", "farming", "runecraft", "-unused-", "-unused-", "-unused-", "-unused-"
	};

	public static final boolean[] skillEnabled = {true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, false, true, true,
	 true
	};

	public static String[] skillNames = {"Attack", "Hitpoints", "Mining", "Strength", "Agility", "Smithing", "Defence", "Herblore", "Fishing", "Ranged", "Thieving", "Cooking",
	 "Prayer", "Crafting", "Firemaking", "Magic", "Fletching", "Woodcutting", "Runecrafting", "Slayer", "Farming", "Zoning", "Hunter"
	};

	public static int[] skillIdsMatchSkillNames = {0, 3, 14, 2, 16, 13, 1, 15, 10, 4, 17, 7, 5, 12, 11, 6, 9, 8, 20, 18, 19, 21, 22
	};

	public enum SkillData {
		ATTACK,
		//0
		DEFENCE,
		//1
		STRENGTH,
		//2
		CONSTITUTION,
		//3
		RANGED,
		//4
		PRAYER,
		//5
		MAGIC,
		//6
		COOKING,
		//7
		WOODCUTTING,
		//8
		FLETCHING,
		//9
		FISHING,
		//10
		FIREMAKING,
		//11
		CRAFTING,
		//12
		SMITHING,
		//13
		MINING,
		//14
		HERBLORE,
		//15
		AGILITY,
		//16
		THIEVING,
		//17
		SLAYER,
		//18
		FARMING,
		//19
		RUNECRAFTING,
		//20
		ZONING,
		//21
		HUNTER,
		//22
	}

}
