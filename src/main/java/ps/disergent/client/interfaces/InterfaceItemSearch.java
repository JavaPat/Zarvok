package ps.disergent.client.interfaces;

import java.io.BufferedReader;
import java.io.FileReader;
import java.util.HashMap;
import java.util.Map;

import ps.disergent.client.*;

public class InterfaceItemSearch extends Interface {

	private static final Map<Integer, int[]> tables = new HashMap<>();

	private static int[] currentViewItems = new int[100];

	private static int[] currentViewNpcs = new int[20];

	private static int itemSelectContainer = 0;

	private static int npcSelectContainer = 0;

	private static int inputField = 0;

	static {
		for (int i = 0; i < currentViewItems.length; i++) {
			currentViewItems[i] = -1;
		}

		try {
			BufferedReader reader = new BufferedReader(new FileReader(Signlink.findcachedir() + "media/items.txt"));
			String line;
			while ((line = reader.readLine()) != null) {
				String[] args = line.split("/");
				int item = Integer.parseInt(args[0]);
				int[] npcs = new int[args.length - 1];
				for (int i = 1; i < args.length; i++) {
					npcs[i - 1] = Integer.parseInt(args[i]);
				}
				tables.put(item, npcs);
			}

			reader.close();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public static boolean skip(ItemDefinition def) {
		if (def.lentItemID != -1)
			return true;
		for (String end : new String[] {"(broken)"}) {
			if (def.name.toLowerCase().endsWith(end)) {
				return true;
			}
		}
		if (def.name.equalsIgnoreCase("abyssal whip") && def.id != 4151) {
			return true;
		}
		return false;
	}

	public static void addHDSprite(int id, int spriteId, int sprite2) {
		Widget tab = Widget.widgets[id] = new Widget();
		tab.id = id;
		tab.parentID = id;
		tab.type = 5;
		tab.advancedSprite = true;
		tab.atActionType = 0;
		tab.contentType = 0;
		tab.opacity = (byte) 0;
		tab.hoverType = 52;
		tab.disabledSpriteId = spriteId;
		tab.enabledSpriteId = sprite2;

		tab.width = 512;
		tab.height = 1024;
	}

	@Override
	public boolean onInputFieldEdited(int child) {
		try {
			if (child == inputField) {
				String input = Widget.get(child).message.toLowerCase();
				for (int i = 0; i < currentViewItems.length; i++) {
					currentViewItems[i] = -1;
				}

				Widget.get(itemSelectContainer).scrollPosition = 0;
				Widget.get(npcSelectContainer).scrollPosition = 0;

				if (Widget.get(child).message.equals(Widget.get(child).defaultInputFieldString)) {
					for (int i = 0; i < 100; i++) {
						Widget string = Widget.get(itemSelectContainer + 1 + i);
						string.message = "-";
					}
					return true;
				}


				int index = 0;
				main:
				for (Map.Entry<Integer, int[]> entry : tables.entrySet()) {
					if (entry.getKey() < 1) {
						continue;
					}

					ItemDefinition def = ItemDefinition.forID(entry.getKey());
					if (def != null && def.name != null) {


						if (skip(def)) {
							continue main;
						}

						if (def.name.toLowerCase().contains(input)) {
							currentViewItems[index++] = entry.getKey();
							if (index >= 99) {
								break;
							}
						}
					}
				}

				for (int i = 0; i < 100; i++) {
					Widget string = Widget.get(itemSelectContainer + 1 + i);
					if (currentViewItems[i] != -1) {
						String name = ItemDefinition.forID(currentViewItems[i]).name;
						if (name.length() > 18)
							name = name.substring(0, 16) + "..";
						string.message = name;
					} else {
						string.message = "-";
					}
				}

			}
		} catch (Exception e) {
			e.printStackTrace();
		}

		return false;
	}

	@Override
	public void load(TextDrawingArea[] fonts) {
		Widget inter = Widget.addTabInterface(61_850);
		int child1 = 61_851;

		Interface.addSprite(child1++, 357);
		Interface.addText(child1++, "Item Statistics", 0xFE972F, true, true, 0, fonts, 3, 0, 1, 1);
		Widget.addCloseButton(child1++, child1++, child1++);

		inputField = child1;
		Interface.addSprite(child1, 441);
		Widget input = Widget.get(child1);
		input.inputField = true;
		input.message = "Enter a name to search";
		input.defaultInputFieldString = input.message;
		input.inputFieldStringX = input.enabledSprite.myWidth / 2;
		input.inputFieldStringY = (input.enabledSprite.myHeight / 2) + 3;
		child1++;

		addHDSprite(child1++, 654, 654);
		Interface.addItemContainer(child1++, 1, 1, null, 1, 1);

		Interface.addText(child1++, "---", 0xFE972F, true, true, 0, fonts, 3, 0, 1, 1);
		Interface.addText(child1++, "Equipment Bonuses", 0xFE972F, true, true, 0, fonts, 2, 0, 1, 1);

		String[] strings = {"Attack", "Stab:", "Slash:", "Crush:", "Magic:", "Range:", "Defence", "Stab:", "Slash:", "Crush:", "Magic:", "Range:", "Other", "Strength:", "Prayer:",
		 "Range Str:", "Magic Dam:"
		};

		for (int i = 0; i < strings.length; i++) {
			Interface.addText(child1++, strings[i], 0xFE972F, false, true, 0, fonts, 0, 0, 1, 1);
		}

		Interface.addText(child1++, "Requirements", 0xFE972F, true, true, 0, fonts, 2, 0, 1, 1);
		String[] strings2 = {"Att:", "Def:", "Str:", "Hit:", "Rang:", "Pray:", "Mag:",
		};
		for (int i = 0; i < strings2.length; i++) {
			Interface.addText(child1++, strings2[i], 0xFE972F, false, true, 0, fonts, 0, 0, 1, 1);
		}

		String[] strings3 = {"Value: -", "Stackable: -", "2handed: -", "Slot: -",
		};
		for (int i = 0; i < strings3.length; i++) {
			Interface.addText(child1++, strings3[i], 0xFE972F, false, true, 0, fonts, 0, 0, 1, 1);
		}

		Interface.addText(child1++, "Drop Tables", 0xFE972F, true, true, 0, fonts, 2, 0, 1, 1);

		itemSelectContainer = child1;

		Widget scrollable = Widget.addInterface(child1);
		child1++;
		scrollable.width = 109;
		scrollable.height = 202;
		scrollable.scrollMax = 1000;
		int child4 = child1;
		int child5 = 0;
		for (int i = 0; i < 100; i++) {
			Interface.addClickableText(child1++, "-", "Click to view information", fonts, 0, 0xFD9639, true, true, 128, 10);
		}
		scrollable.setChildren(100);
		for (int i = 0; i < 100; i++) {
			scrollable.child(child5++, child4++, -10, i * 10);
		}

		npcSelectContainer = child1;
		int scroll2id = child1;
		Widget scrollable2 = Widget.addInterface(child1);
		child1++;
		scrollable2.width = 120;
		scrollable2.height = 82;
		scrollable2.scrollMax = 210;
		int child6 = child1;
		int child7 = 0;
		for (int i = 0; i < 20; i++) {
			Interface.addClickableText(child1++, "-", "Click to view drop table", fonts, 0, 0xFD9639, true, true, 128, 10);
		}
		scrollable2.setChildren(20);
		for (int i = 0; i < 20; i++) {
			scrollable2.child(child7++, child6++, 0, i * 10);
		}

		Interface.addSprite(child1++, 474);

		int numbers = 21;
		for (int i = 0; i < numbers; i++) {
			Interface.addText(child1++, "-", 0xFE972F, false, true, 0, fonts, 0, 0, 1, 1);
		}

		inter.setChildren(14 + strings.length + strings2.length + strings3.length + numbers);

		int child2 = 61_851;
		int child3 = 0;
		int x = 71;
		int y = 25;

		inter.child(child3++, child2++, x, y);
		inter.child(child3++, child2++, x + 184, y + 6);
		inter.child(child3++, child2++, x + 340, y + 6);
		inter.child(child3++, child2++, x + 340, y + 6);
		child2++;
		inter.child(child3++, child2++, x + 236, y + 38);

		inter.child(child3++, child2++, x + 10, y + 40);
		inter.child(child3++, child2++, x + 10 + 4, y + 40 + 2);

		inter.child(child3++, child2++, x + 136, y + 36);

		inter.child(child3++, child2++, x + 116, y + 84);//Equipment Bonuses String
		for (int i = 0; i < strings.length; i++) {
			inter.child(child3++, child2++, x + 16 + (i / 6 * 68), y + 100 + (i % 6 * 12));
		}

		inter.child(child3++, child2++, x + 188, y + 176);//Requirements Strings
		for (int i = 0; i < strings2.length; i++) {
			inter.child(child3++, child2++, x + 146 + (i / 4 * 40), y + 200 + (i % 4 * 12));
		}

		for (int i = 0; i < strings3.length; i++) {//Value and others stuff
			inter.child(child3++, child2++, x + 60 + (i % 2 * 80), y + 58 + (i / 2 * 12));
		}

		inter.child(child3++, child2++, x + 74, y + 176);

		inter.child(child3++, child2++, x + 236, y + 62);
		inter.child(child3++, scroll2id, x + 4, y + 194);

		inter.child(child3++, scroll2id + 21, x + 236, y + 62);

		for (int i = 0; i < numbers; i++) {
			int child = scroll2id + 22 + i;

			if (i < 14) {
				inter.child(child3++, child, x + 52 + (i / 5 * 68) + (i > 9 ? 24 : 0), y + 113 + (i % 5 * 12));
			} else {
				int c = i - 14;
				inter.child(child3++, child, x + 170 + (c / 4 * 46), y + 200 + (c % 4 * 12));
			}
		}
	}

	@Override
	public boolean button(int button) {
		if (button >= itemSelectContainer + 1 && button < itemSelectContainer + 1 + 100) {
			int index = button - (itemSelectContainer + 1);
			if (currentViewItems[index] != -1) {
				Client.instance.stream.createFrame(20);
				Client.instance.stream.writeDWord(currentViewItems[index]);

				for (int i = 0; i < currentViewNpcs.length; i++) {
					currentViewNpcs[i] = -1;
				}
			}
		}

		if (button >= npcSelectContainer + 1 && button < npcSelectContainer + 1 + 100) {
			int index = button - (npcSelectContainer + 1);
			if (currentViewNpcs[index] != -1) {
				Client.instance.stream.createFrame(231);
				Client.instance.stream.writeDWord(currentViewNpcs[index]);
			}
		}

		return false;
	}

	@Override
	public boolean configPacketReceived(int config, int value) {
		if (config == 2178) {
			for (int i = npcSelectContainer + 1; i < npcSelectContainer + 1 + 20; i++) {
				Widget.get(i).message = "-";
			}

			for (int i = 0; i < currentViewNpcs.length; i++) {
				currentViewNpcs[i] = -1;
			}

			if (tables.containsKey(value)) {
				int[] npcs = tables.get(value);

				int index = 0;
				for (int i = 0; i < npcs.length; i++) {
					int npc = npcs[i];
					if (npc < 1) {
						continue;
					}

					NpcDefinition def = NpcDefinition.forID(npc);
					if (def != null && def.name != null) {
						currentViewNpcs[index] = npc;
						String name = def.name;
						if (name.length() >= 20)
							name = name.substring(0, 18) + "..";
						Widget.get(npcSelectContainer + 1 + index).message = name;
						index++;
						if (index >= 20)
							break;
					}
				}
			}
		}
		return false;
	}

	@Override
	public boolean configButtonClicked(int config, int value) {
		return false;
	}

}
