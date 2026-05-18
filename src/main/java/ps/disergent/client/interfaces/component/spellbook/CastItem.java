package ps.disergent.client.interfaces.component.spellbook;

import java.util.ArrayList;
import java.util.List;

public enum CastItem {

    AIR(new int[]{1381}, 556, 4695, 4696, 4697),
    WATER(new int[]{1383,6562}, 555, 4695, 4698, 4694),
    EARTH(new int[]{1385,6562}, 557, 4696, 4698, 4699),
    FIRE(new int[]{1387}, 554, 4694, 4697, 4699),
    MIND(558),
    CHAOS(562),
    DEATH(560),
    BLOOD(565),
    WRATH(51880),
    BODY(559),
    COSMIC(564),
    NATURE(561),
    LAW(563),
    SOUL(566),
    ASTRAL(9075),
    STAFF_OF_IBAN(1409),
    SLAYER_STAFF(4170),
    UNPOWERED_ORB(567),
    SARADOMIN_STAFF(2415),
    GUTHIX_STAFF(2416),
    ZAMORAK_STAFF(2417),
    BANANA(1963)
    ;

    private final int[] staffIds;
    private final int[] runeIds;

    CastItem(int... runeIds) {
        this(new int[0], runeIds);
    }

    CastItem(int[] staffIds, int... runeIds) {
        this.staffIds = staffIds;
        this.runeIds = runeIds;
    }

    public int[] getStaffIds() {
        return staffIds;
    }

    public int[] getRuneIds() {
        return runeIds;
    }

    public int[] getInterfaceConfig() {
        List<Integer> values = new ArrayList<>();

        for (int runeId : getRuneIds()) {
            values.add(4);
            values.add(3214);
            values.add(runeId);
        }

        for (int staffId : getStaffIds()) {
            values.add(10);
            values.add(1688);
            values.add(staffId);
        }
        values.add(0);

        int[] valueArray = values.stream().mapToInt(i -> i).toArray();
        return valueArray;
    }

}