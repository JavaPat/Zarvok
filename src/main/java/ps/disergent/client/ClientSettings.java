package ps.disergent.client;

import java.io.*;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import java.util.Map.Entry;

public class ClientSettings {

	private static final String SAVE_FILE = Signlink.findcachedir() + "preferences.txt";

	private static Map<String, Long> values = new HashMap<String, Long>();

	private static LinkedList<String> unsaved = new LinkedList<String>();

	//default settings
	static {
		set("withdraw-x", 0);
		set("esc_closes_interface", 0);
		set("mouse_camera", true);
		set("gameframe", 474);
		set("hd_minimap", false);
		set("orbs_enabled", true);
		set("fog", false);
		set("tweening", false);
		set("hitmarks", 317);
		set("menus", 317);
		set("names_above_head", true);
		set("hp_above_head", true);
		set("experience_counter_total", true);
		set("experience_counter_progress", true);
		set("dragging_threshold", 15);
		set("remember-username", false);
		set("enable-shift-drop", true);
		set("combatant_overlay", true);
		
	}

	private ClientSettings() {
	}

	/**
	 * Flip a value 0->1 or 1->0
	 *
	 * @param key the key
	 */
	public static void flip(String key) {
		if (!values.containsKey(key)) {
			values.put(key, 1l);
		} else {
			values.put(key, values.get(key) == 0 ? 1l : 0l);
		}
	}

	public static void setUnsaved(String key) {
		if (!unsaved.contains(key)) {
			unsaved.add(key);
		}
	}

	public static void set(String key, boolean value) {
		values.put(key, (long) (value ? 1 : 0));
	}

	public static void set(String key, long value) {
		values.put(key, value);
	}

	public static int getInt(String key) {
		return values.get(key) == null ? 0 : ((int) ((long) values.get(key)));
	}

	public static boolean getBoolean(String key) {
		return values.get(key) != null && values.get(key) == 1;
	}

	public static void save() {
		try {
			BufferedWriter writer = new BufferedWriter(new FileWriter(SAVE_FILE));
			for (Iterator<Entry<String, Long>> it = values.entrySet().iterator(); it.hasNext(); ) {
				Entry<String, Long> entry = it.next();
				if (!unsaved.contains(entry.getKey())) {
					writer.write(entry.getKey() + ":" + entry.getValue());
					writer.newLine();
				}
			}
			writer.close();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public static void load() {
		try {
			if (!new File(SAVE_FILE).exists())
				return;
			BufferedReader reader = new BufferedReader(new FileReader(SAVE_FILE));
			String line = null;
			while ((line = reader.readLine()) != null) {
				String[] data = line.split(":");
				String key = data[0];
				if (!unsaved.contains(key)) {
					long value = Long.parseLong(data[1]);
					values.put(key, value);
				}
			}
			reader.close();
		} catch (Exception e) {
			e.printStackTrace();
		}

		if (values.containsKey("username") && getBoolean("remember_me")) {
			Client.instance.myUsername = TextClass.nameForLong(values.get("username"));
		}

		if (values.containsKey("cameraZoom")) {
			Client.instance.setCameraZoom(values.get("cameraZoom").intValue());
		}
	}
}
