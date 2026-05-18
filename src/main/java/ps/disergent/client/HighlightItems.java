package ps.disergent.client;

import java.util.HashMap;
import java.util.Map;

/** Which items should render in flat highlight, and in what color. */
public final class HighlightItems {
    private static final Map<Integer, Integer> COLOR = new HashMap<>(
    		4151,4913
    		); // itemId -> ARGB

    /** Register an item id with a highlight color. Color can be 0xRRGGBB or 0xAARRGGBB. */
    public static void put(int itemId, int argbOrRgb) {
        int argb = (argbOrRgb & 0xFF000000) == 0 ? (0xFF000000 | argbOrRgb) : argbOrRgb;
        COLOR.put(itemId, argb);
    }

    /** true if this item should be highlighted. */
    public static boolean has(int itemId) {
        return COLOR.containsKey(itemId);
    }

    /** highlight color (ARGB) for this item; defaults to magenta if missing. */
    public static int color(int itemId) {
        Integer v = COLOR.get(itemId);
        return v != null ? v : 0xFFFF00FF;
    }

    private HighlightItems() {}
}
