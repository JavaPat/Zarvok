package ps.disergent.client.interfaces.component.spellbook;

import static ps.disergent.client.interfaces.component.spellbook.CastItem.*;

public enum Spells {

    TRAINING_TELEPORT(new ButtonSpellWidget("A teleport which requires no runes and no required level that teleports you to training areas", 12, 0)),
    MINIGAME_TELEPORT(new ButtonSpellWidget("A teleport which requires no runes and no required level that teleports you to minigame areas", 15, 0)),
    WILDERNESS_TELEPORT(new ButtonSpellWidget("A teleport which requires no runes and no required level that teleports you to Wilderness areas", 18, 0)),
    BOSS_TELEPORT(new ButtonSpellWidget("A teleport which requires no runes and no required level that teleports you to bossing areas", 22, 0)),
    SKILLING_TELEPORT(new ButtonSpellWidget("A teleport which requires no runes and no required level that teleports you to sklling areas", 39, 0)),
    CITY_TELEPORT(new ButtonSpellWidget("A teleport which requires no runes and no required level that teleports you to cities", 40, 0)),

    HOME_TELEPORT(new ButtonSpellWidget("A teleport which requires no runes and no required level that teleports you to the main land", 87, 0)),
    WIND_STRIKE(new CharacterSpellWidget("A basic Air missile", 0, 1, CastCost.of(AIR, 1, MIND, 1))),
    CONFUSE(new CharacterSpellWidget("Reduces your opponent's attack by 5%", 1, 3, CastCost.of(WATER, 3, EARTH, 2, BODY, 1))),
    ENCHANT_CROSSBOW_BOLT(new InventorySpellWidget("Minimum level 4 Magic Multiple other requirements", 89, 4)),
    WATER_STRIKE(new CharacterSpellWidget("A basic Water missile", 2, 5, CastCost.of(WATER, 1, AIR, 1, MIND, 1))),
    LVL1_ENCHANT(new InventorySpellWidget("For use on sapphire and opal jewellery", 3, 7, CastCost.of(WATER, 1, COSMIC, 1))),
    EARTH_STRIKE(new CharacterSpellWidget("A basic Earth misille", 4, 9, CastCost.of(EARTH, 2, AIR, 1, MIND, 1))),
    WEAKEN(new CharacterSpellWidget("Reduce your opponent's strength by 5%", 5, 11, CastCost.of(WATER, 3, EARTH, 2, BODY, 1))),
    FIRE_STRIKE(new CharacterSpellWidget("A basic Fire missile", 6, 13, CastCost.of(FIRE, 3, AIR, 2, MIND, 1))),
    BONES_TO_BANANAS(new ButtonSpellWidget("Changes all held bones into bananas", 7, 15, CastCost.of(EARTH, 2, WATER, 2, NATURE, 1))),
    WIND_BOLT(new CharacterSpellWidget("A low level Air missile", 8, 17, CastCost.of(AIR, 2, CHAOS, 1))),
    CURSE(new CharacterSpellWidget("Reduces your opponent's defence by 5%", 9, 19, CastCost.of(WATER, 2, EARTH, 3, BODY, 1))),
    BIND(new CharacterSpellWidget("Holds your ponnent for 5 seconds", 50, 20, CastCost.of(EARTH, 3, WATER, 3, NATURE, 2))),
    LOW_LEVEL_ALCHEMY(new InventorySpellWidget("Converts an item into gold", 10, 21, CastCost.of(FIRE, 3, NATURE, 1))),
    WATER_BOLT(new CharacterSpellWidget("A low level Water missile", 11, 23, CastCost.of(WATER, 2, AIR, 2, CHAOS, 1))),
    VARROCK_TELEPORT(new ButtonSpellWidget("Teleports you to Varrock", 12, 25, CastCost.of(FIRE, 1, AIR, 3, LAW, 1))),
    LVL2_ENCHANT(new InventorySpellWidget("For use on emerald and jade jewellery", 13, 27, CastCost.of(AIR, 3, COSMIC, 1))),
    EARTH_BOLT(new CharacterSpellWidget("A low level Earth missile", 14, 29, CastCost.of(EARTH, 3, AIR, 2, CHAOS, 1))),
    LUMBRIDGE_TELEPORT(new ButtonSpellWidget("Teleports you to Lumbridge", 15, 31, CastCost.of(EARTH, 1, AIR, 3, LAW, 1))),
    TELEKINETIC_GRAB(new ItemSpellWidget("Take an item you can see but can't reach", 16, 33, CastCost.of(AIR, 1, LAW, 1))),
    FIRE_BOLT(new CharacterSpellWidget("A low level Fire missile", 17, 35, CastCost.of(FIRE, 4, AIR, 3, CHAOS, 1))),
    FALADOR_TELEPORT(new ButtonSpellWidget("Teleports you to Falador", 18, 37, CastCost.of(WATER, 1, AIR, 3, LAW, 1))),
    CRUMBLE_UNDEAD(new CharacterSpellWidget("Hits skeletons, ghosts, shades & zombies hard", 19, 39, CastCost.of(EARTH, 2, AIR, 2, CHAOS, 1))),
    TELEPORT_TO_HOUSE(new ButtonSpellWidget("Teleports you to your house", 86, 40, CastCost.of(LAW, 1, AIR, 1, EARTH, 1))),
    WIND_BLAST(new CharacterSpellWidget("A medium level Air missile", 20, 41, CastCost.of(AIR, 3, DEATH, 1))),
    SUPERHEAT_ITEM(new InventorySpellWidget("Smelt ore without a furnace", 21, 43, CastCost.of(FIRE, 4, NATURE, 1))),
    CAMELOT_TELEPORT(new ButtonSpellWidget("Teleports you to Camelot", 22, 45, CastCost.of(AIR, 5, LAW, 1))),
    WATER_BLAST(new CharacterSpellWidget("A medium level Water missile", 23, 47, CastCost.of(WATER, 3, AIR, 3, DEATH, 1))),
    LVL3_ENCHANT(new InventorySpellWidget("For use on ruby and topaz jewellery", 24, 49, CastCost.of(FIRE, 5, COSMIC, 1))),
    IBAN_BLAST(new CharacterSpellWidget("Summons the wrath of Iban", 38, 50, CastCost.of(FIRE, 5, DEATH, 1, STAFF_OF_IBAN, 1))),
    SNARE(new CharacterSpellWidget("Holds your opponent for 10 seconds", 51, 50, CastCost.of(EARTH, 4, WATER, 4, NATURE, 3))),
    MAGIC_DART(new CharacterSpellWidget("A magic dart of slaying", 55, 50, CastCost.of(DEATH, 1, MIND, 4, SLAYER_STAFF, 1))),
    ARDOUGNE_TELEPORT(new ButtonSpellWidget("Teleports you to Ardougne", 39, 51, CastCost.of(WATER, 2, LAW, 2))),
    EARTH_BLAST(new CharacterSpellWidget("A medium level Earth missile", 25, 53, CastCost.of(EARTH, 4, AIR, 3, DEATH, 1))),
    HIGH_LEVEL_ALCHEMY(new InventorySpellWidget("Coverts an item into more gold", 26, 55, CastCost.of(FIRE, 5, NATURE, 1))),
    CHARGE_WATER_ORB(new ObjectSpellWidget("Needs to be cast on a water obelisk", 27, 56, CastCost.of(WATER, 30, COSMIC, 3, UNPOWERED_ORB, 1))),
    LVL4_ENCHANT(new InventorySpellWidget("For use on diamond jewellery", 28, 57, CastCost.of(EARTH, 10, COSMIC, 1))),
    WATCHTOWER_TELEPORT(new ButtonSpellWidget("Teleports you to the Watchtower", 40, 58, CastCost.of(EARTH, 2, LAW, 2))),
    FIRE_BLAST(new CharacterSpellWidget("A medium level Fire missile", 29, 59, CastCost.of(FIRE, 5, AIR, 4, DEATH, 1))),
    CHARGE_EARTH_ORGB(new ObjectSpellWidget("Needs to be cast on an earth obelisk", 30, 60, CastCost.of(EARTH, 30, COSMIC, 3, UNPOWERED_ORB, 1))),
    BONES_TO_PEACHES(new ButtonSpellWidget("Turns Bones into Peaches", 85, 60, CastCost.of(NATURE, 2, WATER, 4, EARTH, 4))),
    SARADOMIN_STRIKE(new CharacterSpellWidget("Summons the power of Saradomin", 46, 60, CastCost.of(FIRE, 2, BLOOD, 2, AIR, 1, SARADOMIN_STAFF, 1))),
    CLAWS_OF_GUTHIX(new CharacterSpellWidget("Summons the power of Guthix", 45, 60, CastCost.of(FIRE, 1, BLOOD, 2, AIR, 4, GUTHIX_STAFF, 1))),
    FLAMES_OF_ZAMORAK(new CharacterSpellWidget("Summons the power of Zamorak", 44, 60, CastCost.of(FIRE, 4, BLOOD, 2, AIR, 1, ZAMORAK_STAFF, 1))),
    TROLLHEIM_TELEPORT(new ButtonSpellWidget("Teleports you to Trollheim", 54, 61, CastCost.of(FIRE, 2, LAW, 2))),
    WIND_WAVE(new CharacterSpellWidget("A high level Air missile", 31, 62, CastCost.of(AIR, 5, BLOOD, 1))),
    CHARGE_FIRE_ORB(new ObjectSpellWidget("Needs to be cast on a fire obelisk", 32, 63, CastCost.of(FIRE, 30, COSMIC, 3, UNPOWERED_ORB, 1))),
    TELEPORT_TO_APE_ATOLL(new ButtonSpellWidget("Teleports you to Ape Atoll", 88, 64, CastCost.of(FIRE, 2, WATER, 2, LAW, 2, BANANA, 1))),
    WATER_WAVE(new CharacterSpellWidget("A high level Water missile", 33, 65, CastCost.of(WATER, 7, AIR, 5, BLOOD, 1))),
    CHARGE_AIR_ORB(new ObjectSpellWidget("Needs to be cast on an air obelisk", 34, 66, CastCost.of(AIR, 30, COSMIC, 3, UNPOWERED_ORB, 1))),
    VULNERABILITY(new CharacterSpellWidget("Reduces your opponent's defence by 10%", 41, 66, CastCost.of(EARTH, 5, WATER, 5, SOUL, 1))),
    LVL5_ENCHANT(new InventorySpellWidget("For use on dragonstone jewellery", 35, 68, CastCost.of(WATER, 15, EARTH, 15, COSMIC, 1))),
    TELEPORT_TO_KOUREND(new ButtonSpellWidget("Teleports you to Kourend", 91, 69, CastCost.of(LAW, 2, SOUL, 2, AIR, 4, FIRE, 5))),
    EARTH_WAVE(new CharacterSpellWidget("A high level Earth missile", 36, 70, CastCost.of(EARTH, 7, AIR, 5, BLOOD, 1))),
    ENFEEBLE(new CharacterSpellWidget("Reduces your opponent's strength by 10%", 42, 73, CastCost.of(EARTH, 8, WATER, 8, SOUL, 1))),
    TELEOTHER_LUMBRIDGE(new CharacterSpellWidget("Teleports target to Lumbridge", 80, 74, CastCost.of(SOUL, 1, LAW, 1, EARTH, 1))),
    FIRE_WAVE(new CharacterSpellWidget("A high level Fire missile", 37, 75, CastCost.of(FIRE, 7, AIR, 5, BLOOD, 1))),
    ENTANGLE(new CharacterSpellWidget("Holds your opponent for 16 seconds", 52, 79, CastCost.of(EARTH, 5, WATER, 5, NATURE, 4))),
    STUN(new CharacterSpellWidget("Reduces your opponent's attack\by 10%", 43, 80, CastCost.of(EARTH, 12, WATER, 12, SOUL, 1))),
    CHARGE(new ButtonSpellWidget("Temporarily increase the power of the three arena spells when wearing Mage Arena capes", 53, 80, CastCost.of(FIRE, 3, BLOOD, 3, AIR, 3))),
    WIND_SURGE(new CharacterSpellWidget("A very high level Air missile", 93, 81, CastCost.of(AIR, 7, WRATH, 1))),
    TELEOTHER_FALADOR(new CharacterSpellWidget("Teleports target to Falador", 81, 82, CastCost.of(SOUL, 1, WATER, 1, LAW, 1))),
    WATER_SURGE(new CharacterSpellWidget("A very high level Water missile", 94, 85, CastCost.of(WATER, 10, AIR, 7, WRATH, 1))),
    TELE_BLOCK(new CharacterSpellWidget("Stops your target from teleporting", 83, 85, CastCost.of(LAW, 1, CHAOS, 1, DEATH, 1))),
    TELEPORT_TO_TARGET(new ButtonSpellWidget("Teleports you near your Bounty Hunter target", 90, 85, CastCost.of(LAW, 1, DEATH, 1, CHAOS, 1))),
    LVL6_ENCHANT(new InventorySpellWidget("For use on onyx jewellery", 84, 87, CastCost.of(EARTH, 20, FIRE, 20, COSMIC, 1))),
    TELEOTHER_CAMELOT(new CharacterSpellWidget("Teleports target to Camelot", 82, 90, CastCost.of(SOUL, 2, LAW, 1))),
    EARTH_SURGE(new CharacterSpellWidget("A very high level Earth missile", 95, 90, CastCost.of(EARTH, 10, AIR, 7, WRATH, 1))),
    LVL7_ENCHANT(new InventorySpellWidget("For use on zenyte jewellery", 92, 93, CastCost.of(BLOOD, 20, SOUL, 20, COSMIC, 1))),
    FIRE_SURGE(new CharacterSpellWidget("A very high level Fire missile", 96, 95, CastCost.of(FIRE, 10, AIR, 7, WRATH, 1)));

    private final SpellWidget widget;

    Spells(SpellWidget widget) {
        this.widget = widget;
        assignName();
    }

    private void assignName() {
        String spellName = "";

        for (String part : name().split("_")) {
            if (!spellName.isEmpty()) {
                spellName += " ";
            }

            char first = part.toUpperCase().charAt(0);
            String rest = part.toLowerCase().substring(1);
            spellName += first + rest;
        }

        getWidget().setSpellName(spellName);
    }

    public SpellWidget getWidget() {
        return widget;
    }

}