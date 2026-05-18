package ps.disergent.client;

import java.util.HashMap;
import java.util.Map;

public enum ItemDescription {
	ZONE1(20121,  "Gives bonus zoning Exp", " +@red@ 1 @whi@Max hit", " +@gre@ 5 @whi@Attack speed", " +@mag@ 1% Drop rate @whi@ bonus."),
	ZONE2(20124,  "Gives bonus zoning Exp", " +@red@ 3 @whi@Max hit", " +@gre@ 4 @whi@Attack speed", " +@mag@ 2% Drop rate @whi@ bonus."),
	ZONE3(20125,  "Gives bonus zoning Exp", " +@red@ 5 @whi@Max hit", " +@gre@ 5 @whi@Attack speed", " +@mag@ 2% Drop rate @whi@ bonus."),
	ZONE4(20126,  "Gives bonus zoning Exp", " +@red@ 7 @whi@Max hit", " +@gre@ 5 @whi@Attack speed", " +@mag@ 2% Drop rate @whi@ bonus."),
	ZONE5(20127,  "Gives bonus zoning Exp", " +@red@ 9 @whi@Max hit", " +@gre@ 5 @whi@Attack speed", " +@mag@ 3% Drop rate @whi@ bonus."),
	ZONE6(20128,  "Gives bonus zoning Exp", " +@red@ 11 @whi@Max hit", " +@gre@ 5 @whi@Attack speed", " +@mag@ 3% Drop rate @whi@ bonus."),
	ZONE7(20129,  "Gives bonus zoning Exp", " +@red@ 13 @whi@Max hit", " +@gre@ 5 @whi@Attack speed", " +@mag@ 3% Drop rate @whi@ bonus."),
	ZONE8(20130,  "Gives bonus zoning Exp", " +@red@ 15 @whi@Max hit", " +@gre@ 4 @whi@Attack speed", " +@mag@ 3% Drop rate @whi@ bonus."),
	ZONE9(20131,  "Gives bonus zoning Exp", " +@red@ 17 @whi@Max hit", " +@gre@ 5 @whi@Attack speed", " +@mag@ 3% Drop rate @whi@ bonus."),
	ZONE10(20132, "Gives bonus zoning Exp", " +@red@ 19 @whi@Max hit", " +@gre@ 5 @whi@Attack speed", " +@mag@ 3% Drop rate @whi@ bonus."),
	ZONE11(20133, "Gives bonus zoning Exp", " +@red@ 21 @whi@Max hit", " +@gre@ 5 @whi@Attack speed", " +@mag@ 4% Drop rate @whi@ bonus."),
	ZONE12(20134, "Gives bonus zoning Exp", " +@red@ 23 @whi@Max hit", " +@gre@ 4 @whi@Attack speed", " +@mag@ 4% Drop rate @whi@ bonus."),
	ZONE13(19475, "Gives bonus zoning Exp", " +@red@ 25 @whi@Max hit", " +@gre@ 5 @whi@Attack speed", " +@mag@ 4% Drop rate @whi@ bonus."),
	ZONE14(19476, "Gives bonus zoning Exp", " +@red@ 27 @whi@Max hit", " +@gre@ 4 @whi@Attack speed", " +@mag@ 4% Drop rate @whi@ bonus."),
	ZONE15(19477, "Gives bonus zoning Exp", " +@red@ 29 @whi@Max hit", " +@gre@ 5 @whi@Attack speed", " +@mag@ 4% Drop rate @whi@ bonus."),
	ZONE16(19478, "Gives bonus zoning Exp", " +@red@ 31 @whi@Max hit", " +@gre@ 5 @whi@Attack speed", " +@mag@ 5% Drop rate @whi@ bonus."),
	ZONE17(19479, "Gives bonus zoning Exp", " +@red@ 33 @whi@Max hit", " +@gre@ 4 @whi@Attack speed", " +@mag@ 5% Drop rate @whi@ bonus."),
	ZONE18(19480, "Gives bonus zoning Exp", " +@red@ 35 @whi@Max hit", " +@gre@ 4 @whi@Attack speed", " +@mag@ 5% Drop rate @whi@ bonus."),
	ZONE19(19481, "Gives bonus zoning Exp", " +@red@ 37 @whi@Max hit", " +@gre@ 5 @whi@Attack speed", " +@mag@ 5% Drop rate @whi@ bonus."),
	ZONE20(19482, "Gives bonus zoning Exp", " +@red@ 39 @whi@Max hit", " +@gre@ 5 @whi@Attack speed", " +@mag@ 6% Drop rate @whi@ bonus."),
	ZONE21(19483, "Gives bonus zoning Exp", " +@red@ 41 @whi@Max hit", " +@gre@ 4 @whi@Attack speed", " +@mag@ 6% Drop rate @whi@ bonus."),
	ZONE22(19484, "Gives bonus zoning Exp", " +@red@ 43 @whi@Max hit", " +@gre@ 4 @whi@Attack speed", " +@mag@ 6% Drop rate @whi@ bonus."),
	ZONE23(19485, "Gives bonus zoning Exp", " +@red@ 45 @whi@Max hit", " +@gre@ 5 @whi@Attack speed", " +@mag@ 7% Drop rate @whi@ bonus."),
	ZONE24(19486, "Gives bonus zoning Exp", " +@red@ 47 @whi@Max hit", " +@gre@ 5 @whi@Attack speed", " +@mag@ 7% Drop rate @whi@ bonus."),
	ZONE25(19487, "Gives bonus zoning Exp", " +@red@ 48 @whi@Max hit", " +@gre@ 5 @whi@Attack speed", " +@mag@ 7% Drop rate @whi@ bonus."),
	ZONE26(19488, "Gives bonus zoning Exp", " +@red@ 49 @whi@Max hit", " +@gre@ 5 @whi@Attack speed", " +@mag@ 8% Drop rate @whi@ bonus."),
	ZONE27(19489, "Gives bonus zoning Exp", " +@red@ 50 @whi@Max hit", " +@gre@ 5 @whi@Attack speed", " +@mag@ 9% Drop rate @whi@ bonus."),
	ZONE28(19490, "Gives bonus zoning Exp", " +@red@ 55 @whi@Max hit", " +@gre@ 4 @whi@Attack speed", " +@mag@ 10% Drop rate @whi@ bonus."),
    BRACELET_OF_SLAUGHTERER(51183, "25% chance to not count slayer task", "It still gives you the experience for it.", "1/250 chance to shatter into dust."),
    IMBUEHEART(50724, "Boosts magic stats by 10%", "you can use it every 7 minutes."),
    SHARPHEART(35010, "Boosts ranged stats by 10%", "you can use it every 7 minutes."),
    FURUHEART(35011, "Boosts strength stats by 10%", "you can use it every 7 minutes."),
    IMBUEHEART1(35008, "Boosts magic stats by 25%", "you can use it every 4 minutes."),
    SHARPHEART1(35009, "Boosts ranged stats by 25%", "you can use it every 4 minutes."),
    FURUHEART1(35012, "Boosts strength stats by 25%", "you can use it every 4 minutes."),
    DRAGON_CLAWS(7458, "Added custom item info", "for certain items", "so we can see a bit more", "information on the item", "where it came from etc."),
    BREAKVIAL(455, "This unlocks breaking vials", ""),
    EASTER_RING2(15246, "(@gre@+@whi@) @or3@Auto-banks npc drops", "(@gre@+@whi@) @or3@Ring of wealth(x) effect", "(@gre@+@whi@) @or3@Lightbearer ring stats"),

    EASTER_RING(6020, "(@gre@+@whi@) @or3@Auto-banks npc drops", "(@gre@+@whi@) @or3@Ring of wealth effect", "(@gre@+@whi@) @or3@warrior ring stats"),
    WEALTH_FOCUS(20104, "(@gre@+@whi@) @or3@Gives a 5% Drop bonus",""),
    DEVELOPERS_CAPE(20122, "BIS cape","(@gre@+@whi@) @or3@Gives a 30% Drop bonus"),

    GLARIAS_AMULET(295, "(@gre@+@whi@) @or3@Auto-banks npc drops", "(@gre@+@whi@) @or3@Ring of wealth effect", "(@gre@+@whi@) @or3@Amulet of fury stats"),

    DONATOR_TICKETS(711, "Donator currency used in", "the @yel@donator@whi@ shop. Located", "outside of home bank"),
    BOND5(700, "Opens @yel@50 donator tickets.", "you'll also receive +$5", "donated upon opening bond."),
    MBOX1(17768, "Opens @yel@10 Mystery boxes.", "you'll also receive +$40", "donated upon opening box."),
    MBOX2(17774, "Opens @yel@10 Super Mystery boxes.", "you'll also receive +$80", "donated upon opening box."),
    MBOX3(17772, "Opens @yel@10 Alpha Mystery boxes.", "you'll also receive +$160", "donated upon opening box."),
    MBOX4(17770, "Opens @yel@10 Royal Mystery boxes.", "you'll also receive +$400", "donated upon opening box."),

    BOND10(701, "Opens @yel@100 donator tickets.", "you'll also receive +$10", "donated upon opening bond."),
    BOND20(702, "Opens Opens for @yel@200 donator tickets.", "you'll also receive +$20", "donated upon opening bond."),
    BOND30(703, "Opens @yel@300 donator tickets.", "you'll also receive +$30", "donated upon opening bond."),
    BOND45(704, "Opens @yel@450 donator tickets.", "you'll also receive +$45", "donated upon opening bond."),
    BOND75(705, "Opens @yel@750 donator tickets.", "you'll also receive +$75", "donated upon opening bond."),
    BOND100(706, "Opens @yel@1000 donator tickets.", "you'll also receive +$100", "donated upon opening bond." , "+ @gre@1 FREE donator box"),
    BOND200(707, "Opens @yel@2000 donator tickets.", "you'll also receive +$200", "donated upon opening bond.", "+ @gre@3 FREE donator box"),
    BOND500(708, "Opens @yel@5000 donator tickets.", "you'll also receive +$500", "donated upon opening bond.", "+ @gre@8 FREE donator box",  "+ @mag@ 1 FREE pet mystery box"),
    AURA1(17935, "Additional @lre@+5000@whi@ Magic Bonus.", "you'll also receive @gre@+5%@whi@ Dr bonus"),
    AURA2(17936, "Additional @lre@+5000@whi@ Strength Bonus.", "you'll also receive @gre@+5%@whi@ Dr bonus"),
    SLAYERTAB(43666, "Quick teleport to your slayer task.",""),
    AURA3(17937, "Additional @lre@+5000@whi@ Ranged Bonus.", "you'll also receive @gre@+5%@whi@ Dr bonus"),
    DARK_SHOWDOW(8441, "Armour set contains @lre@Helm, Body, Legs, Gloves, Boots", "you'll also receive @gre@+5%@whi@ Dr bonus for complete set"),
    CUSTOM_BOX(8443, "Request a Custom armour that contains"," @lre@Helm, Body, Legs, Gloves, Boots", "you'll also receive @gre@+10%@whi@ Dr bonus for complete set" ,"stats on these sets are eqavaluent to @lre@Tier 15"),
    CUSTOM_BOW2(8445, "Request a Custom weapon that contains","@lre@Weapon Option @whi@(melee,ranged,magic)@lre@, Aura, Sigil", "you'll also receive @gre@+10%@whi@ Dr bonus for weapon" ,"stats on these sets are eqavaluent to @lre@Tier 15"),
    EXCAVATOR(18202,
    	    "Excavator: @gre@25%@whi@ chance to bank mined ores",
    	    "@lre@On proc:@whi@ grants @gre@+1@whi@ extra ore",
    	    "@lre@Type:@whi@ Skilling passive",
    	    ""),
    VOUCHERDXP(4447, "Grants @yel@60 minute(s)@whi@ of double experience", ""),
    VOUCHERSLAYERSKIP(7788, "Grants @yel@1 Slayer task@whi@ skip", "- with experience & points", ""),
    VOUCHERDMG(7790, "Grants @yel@30 minute(s)@whi@ of double damage", "- pvm only", ""),
    VOUCHERSLAYERLOOT(7791, "Grants @yel@1 Slayer task@whi@ ship & loot", "- with experience & points & loot", ""),
    VOUCHERRAIDRUN(7793, "Grants @yel@5 Raid runs@whi@ with double key", ""),
    VOUCHERSALVAGE(7792, "Grants @yel@10 minute(s)@whi@ of Salvage boost", "- with salvage trader npc", ""),
    VOUCHERSPEED(7795, "Grants @yel@30 minute(s)@whi@ of 1 tick faster", "weapon speed", ""),
    VOUCHERDROPRATE(3275, "Grants @yel@15% Drop rate bonus@whi@ permenantly", "- not stackable", ""),
    CHARMINGIMP(3708, "Auto-burns artifacts", "- from drops & artifact box", ""),
    	DIVINE_WOODCUTTER(18203,
    	    "Divine Woodcutter: @gre@25%@whi@ chance to auto-burn logs",
    	    "@lre@On burn:@whi@ each log grants @gre@1@whi@ Blood Money",
    	    "@lre@Type:@whi@ Skilling passive",
    	    ""),

    	ANIMAL_WRANGLER(18204,
    	    "Animal Wrangler: @gre@25%@whi@ chance to auto-cook caught fish & note it",
    	    "@lre@Bonus:@whi@ notes @lre@Impling Jars@whi@ on catch",
    	    "@lre@Type:@whi@ Skilling passive",
    	    ""),

    	GOLDEN_FOOTED(18205,
    	    "Golden-Footed: @gre@50%@whi@ faster special attack restoration",
    	    "@lre@Plus:@whi@ @gre@25%@whi@ chance for an extra Agility ticket",
    	    "@lre@Type:@whi@ Utility passive",
    	    ""),

    	FARMING_FRENZY(18207,
    	    "Farming Frenzy: @gre@2×@whi@ Farming experience",
    	    "@lre@Plus:@whi@ earn coins based on seeds used",
    	    "@lre@Type:@whi@ Skilling passive",
    	    ""),

    	FIVE_FINGER_DISCOUNT(18206,
    	    "Five-Finger Discount: @gre@25%@whi@ chance to bank stall loot",
    	    "@lre@Plus:@whi@ add @gre@50,000@whi@ coins to money pouch on proc",
    	    "@lre@Type:@whi@ Thieving passive",
    	    ""),

    	PRODUCTION_MASTER(18211,
    	    "Production Master: Combines @lre@Excavator@whi@, @lre@Divine Woodcutter@whi@, @lre@Animal Wrangler",
    	    "@lre@Plus:@whi@ @gre@+25%@whi@ XP to non-combat skills",
    	    "@lre@Type:@whi@ Skilling set bonus",
    	    ""),

    	REJUVENATED(18212,
    	    "Rejuvenated: Applies @lre@Farming Frenzy@whi@ & @lre@Golden-Footed",
    	    "@lre@Plus:@whi@ @gre@10%@whi@ chance to gain melee damage reduction",
    	    "@lre@Type:@whi@ Hybrid passive",
    	    ""),

    	CLUE_CONNOISSEUR(18213,
    	    "Clue Connoisseur: Includes @lre@Five-Finger Discount",
    	    "@lre@Plus:@whi@ @gre@8%@whi@ chance for an extra clue (any tier) on open",
    	    "@lre@Type:@whi@ Clue/loot passive",
    	    ""),

    	BANKERS_NOTE(18218,
    	    "Banker's Note: Applies @lre@Production Master",
    	    "@lre@Utility:@whi@ enables @gre@::bank@whi@ & @gre@::restore@whi@, grants @gre@+5%@whi@ drop rate",
    	    "@lre@Type:@whi@ Account utility",
    	    ""),

    	ASSASSINS_INSIGHT(18209,
    	    "Assassin's Insight: @gre@10%@whi@ chance to perform Saradomin sword special",
    	    "@lre@Plus:@whi@ @gre@10%@whi@ chance to receive a Slayer Tome upon task completion",
    	    "@lre@Type:@whi@ Combat (melee) passive",
    	    ""),

    	FAIRYS_FLIGHT(18208,
    	    "Fairy's Flight: @gre@10%@whi@ chance to perform Dragonfire Shield special",
    	    "@lre@Plus:@whi@ @gre@10%@whi@ chance to count 2 kills for @gre@::bossevents",
    	    "@lre@Type:@whi@ Combat (magic) passive",
    	    ""),

    	VOIDWAKER(18210,
    	    "Voidwaker: @gre@10%@whi@ chance to perform Dark Bow special",
    	    "@lre@Plus:@whi@ @gre@10%@whi@ chance for @gre@2×@whi@ Pest Control commendations",
    	    "@lre@Type:@whi@ Combat (ranged) passive",
    	    ""),

    	PERFECTION(18219,
    	    "Perkection: Applies @lre@Rejuvenated",
    	    "@lre@Plus:@whi@ @gre@10%@whi@ chance to spawn Perkfecutionist",
    	    "@lre@Type:@whi@ Hybrid progression",
    	    ""),

    	BARBARISM(18214,
    	    "Barbarism: Applies @lre@Assassin's Insight",
    	    "@lre@Plus:@whi@ Dharok-style @gre@damage scaling@whi@ for @lre@Melee",
    	    "@lre@Type:@whi@ Combat (melee) augment",
    	    ""),

    	CRIT_HAPPENS(18215,
    	    "Crit Happens: Applies @lre@Fairy's Flight",
    	    "@lre@Plus:@whi@ Dharok-style @gre@damage scaling@whi@ for @lre@Magic",
    	    "@lre@Type:@whi@ Combat (magic) augment",
    	    ""),

    	BOMBARDMENT(18216,
    	    "Bombardment: Applies @lre@Voidwaker",
    	    "@lre@Plus:@whi@ Dharok-style @gre@damage scaling@whi@ for @lre@Ranged",
    	    "@lre@Type:@whi@ Combat (ranged) augment",
    	    ""),

    	SOULBOURNE(18217,
    	    "Soulbourne: Applies @lre@Barbarism@whi@, @lre@Crit Happens@whi@, @lre@Bombardment",
    	    "@lre@Effect:@whi@ tri-style augment active",
    	    "@lre@Type:@whi@ Master combat synergy",
    	    ""),

    	ASCENSION(18220,
    	    "Ascension: Applies @lre@Perfection@whi@ & @lre@Clue Connoisseur",
    	    "@lre@Plus:@whi@ reflects @gre@50%@whi@ damage taken from NPCs",
    	    "@lre@Type:@whi@ Endgame defensive",
    	    ""),

    	EVERLASTING_FAITH(18222,
    	    "Everlasting Faith: Applies @lre@Banker's Note",
    	    "@lre@Plus:@whi@ @gre@10%@whi@ chance to grant Blood Money & coins during eligible actions",
    	    "@lre@Type:@whi@ Economy/utility passive",
    	    ""),

    	SPECIALIST(18221,
    	    "Specialist: Applies @lre@Soulbourne",
    	    "@lre@Plus:@whi@ @gre@10%@whi@ chance to reflect incoming damage",
    	    "@lre@Type:@whi@ Master combat passive",
    	    ""),

    	PACK_A_PUNCH_BOX(18223,
    	    "Pack A Punch Machine: @gre@Activates all relic effects simultaneously",
    	    "@lre@Warning:@whi@ very powerful global synergy",
    	    "@lre@Type:@whi@ Ultimate set bonus",
    	    ""),
    	
    APPRENTICE1(6722, "cast zombie head", "@lre@auto-cast zombie spell"),
    ZOMBIEHEAD1(5000, "cast King zombie head", "@lre@auto-cast king zombie spell"),
   // APPRENTICE2(40822, "Tier level@lre@ 0", ""),
GLDENCRACKER(20083, "Talk to demon pete to pull", ""),
    PUMPKIN(1959, "Best food in-game", "Heals over 99 HP"),
    APPRENTICE3(40824, "Tier level@lre@ 0", ""),
    APPRENTICE4(50578, "Tier level@lre@ 0", ""),
    APPRENTICE5(39705, "Tier level@lre@ 0", ""),
    APPRENTICE6(39703, "Tier level@lre@ 0", ""),
    APPRENTICE7(50553, "Tier level@lre@ 0", "@lre@auto-cast spell"),
    STARTZONE1(35574, "Tier level@lre@ 1", ""),
    STARTZONE2(35575, "Tier level@lre@ 1", ""),
    STARTZONE3(35576, "Tier level@lre@ 1", ""),
    STARTZONE4(35556, "Tier level@lre@ 1", ""),
    STARTZONE5(35557, "Tier level@lre@ 1", ""),
    STARTZONE6(50000, "Tier level@lre@ 1", ""),
    STARTZONE7(2096, "hits 1 (@gre@30%@whi@ chance)", "hits 2 (@gre@50%@whi@ chance)", "hits 3 (@gre@20%@whi@ chance)"),
    PRAYER1(51034, " Scroll allows the player"," to unlock the prayer Rigour", ""),
    PRAYER2(51079, " Scroll allows the player"," to unlock the prayer Augury", ""),
    PRAYER3(51036, " Scroll allows the player"," to unlock @lre@Ancient curses", ""),
    PRAYER4(30615, " Activates unlimited prayer"," for @lre@normal @whi@prayers book", ""),
    PRAYER5(30613, " Activates unlimited prayer"," for @lre@ancient curses @whi@prayers book", ""),

    STARTZONE8(36562, "Tier level@lre@ 1", "@lre@auto-cast spell"),
    LEGEND1(51298, "Tier level@lre@ 10", ""),
    LEGEND2(51301, "Tier level@lre@ 10", ""),
    LEGEND3(51304, "Tier level@lre@ 10", ""),
   // LEGEND4(11128, "Tier level@lre@ 10", ""),
   // LEGEND5(1052, "Tier level@lre@ 10", ""),
    LEGEND6(36523, "Tier level@lre@ 10", ""),
    LEGEND7(6522, "Tier level@lre@ 10", ""),
    LEGEND8(36526, "Tier level@lre@ 10", "@lre@auto-cast spell"),
    KEY_SPINNER(6828, "Once you open this Key spinner", "you will get a chance to get" , "one Mystery key item" , "@yel@goodluck!"),

    WELCOME_PET_BOX(271, "Once you open this Pet spinner", "you will get a chance to get" , "one legendary starter pet" , "@yel@goodluck!"),

    ABYSSAL_WHIP(35529, "This is an", "Abyssal whip and", "It is obtainable from", "Some npcs that", "I don't know the", "Name of unfortunately");


    ItemDescription(int id, String... description) {
        this.id = id;
        this.description = description;
    }

    private final int id;
    private final String[] description;
    private static final Map<Integer, ItemDescription> descriptions = new HashMap<>();

    public static void init() {
        for (ItemDescription itemDescription : values()) {
            descriptions.put(itemDescription.id, itemDescription);
        }
    }

    public static String[] getDescription(int id) {
        ItemDescription itemDescription = descriptions.get(id);
        if(itemDescription == null) {
            return null;
        }
        return itemDescription.description;
    }
}
