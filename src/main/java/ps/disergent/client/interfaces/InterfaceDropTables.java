package ps.disergent.client.interfaces;

import java.io.BufferedReader;
import java.io.FileReader;
import java.util.LinkedList;

import ps.disergent.client.Client;
import ps.disergent.client.NpcDefinition;
import ps.disergent.client.Signlink;
import ps.disergent.client.TextDrawingArea;

public class InterfaceDropTables extends Interface {

	private static final LinkedList<Integer> npcs = new LinkedList<Integer>();

	private static int npcStart = 0;

	private static int[] currentViewNpcs = new int[100];

	public static void load() {
		try {
			BufferedReader reader = new BufferedReader(new FileReader(Signlink.findcachedir() + "/media/npcs.txt"));
			String line = null;
			while ((line = reader.readLine()) != null) {
				npcs.add(Integer.parseInt(line));
			}
			reader.close();

			for (int i = 100_000; i <= 100_023; i++) {
				npcs.add(i);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public static void defaults() {
		int index = 0;
		int viewIndex = 0;

		for (int i = 0; i < currentViewNpcs.length; i++)
			currentViewNpcs[i] = -1;
		Widget.get(npcStart - 1).scrollPosition = 0;

		Widget.get(60_914).message = "Enter a name to search";
		Widget.get(60_914).defaultInputFieldString = "Enter a name to search";
		for (int i = index; i < 100; i++) {
			Widget.get(npcStart + i).message = "";
		}

		Object[][] defaults = {
		 {"Casket", 100000},
		 {"Stardust Exchange", 100022},
		 {"Crystal Chest", 100001},
		 {"Ruined Backpack", 100002},
		 {"Player Killing", 100003},
		 {"Abyssal Sire", 35886},
		 {"Avatar of Creation", 8597},
		 {"Avatar of Destruction", 8596},
		 {"Barrelchest", 5666},
		 {"Balance Elemental", 8281},
		 {"Balance Elemental", 8283},
		 {"Balance Elemental", 8284},
		 {"Bork", 7134},
		 {"Callisto", 36609},
		 {"Cerberus", 35862},
		 {"Chaos Elemental", 3200},
		 {"Chaos fanatic", 36619},
		 {"Corporeal Beast", 8133},
		 {"Crazy archaeologist", 36618},
		 {"Dagannoth Rex", 2883},
		 {"Dagannoth Prime", 2882},
		 {"Dagannoth Surpreme", 2881},
		 {"Demonic Gorilla", 37151},
		 {"Glod", 5996},
		 {"Glacor", 1382},
		 {"Ice Queen", 795},
		 {"Ice Strykewyrm", 9463},
		 {"Jungle Strykewyrm", 9467},
		 {"Desert Strykewyrm", 9465},
		 {"King Black Dragon", 50},
		 {"Kalphite queen", 1158},
		 {"Kraken", 30494},
		 {"Kree'arra", 6222},
		 {"General Graardor", 6260},
		
		 {"Commander Zilyana", 6247},
		 {"K'ril Tsutsuroth", 6203},
		 {"Luminescent Icefiend", 9928},
		 {"Lizardman Shaman", 36766},
		 {"Lava Dragon", 36593},
		 {"Mithril Dragon", 5363},
		 {"Nex", 13447},
		 {"Nomad", 8528},
		 {"Plane-freezer Lakhrahnaz", 9939},
		 {"Revenant imp", 37881},
		 {"Revenant goblin", 37931},
		 {"Revenant pyrefiend", 37932},
		 {"Revenant hobgoblin", 37933},
		 {"Revenant cyclops", 37934},
		 {"Revenant hellhound", 37935},
		 {"Revenant demon", 37936},
		 {"Revenant ork", 37937},
		 {"Revenant dark beast", 37938},
		 {"Revenant knight", 37939},
		 {"Revenant dragon", 37940},
		 {"Scorpia", 36615},
		 {"Tormented Demon", 8349},
		 {"Venenatis", 36610},
		 {"Vet'ion", 36611},
		 {"Zulrah", 32042},
		 //{"Enraged General Graardor", 2820},
		};

		for (Object[] def : defaults) {
			Widget.get(npcStart + index++).message = (String) def[0];
			currentViewNpcs[viewIndex++] = (int) def[1];
		}
	}

	@Override
	public boolean button(int button) {
		if (button >= 61068 && button <= 61147) {
			int index = button - 61068;
			if (currentViewNpcs[index] > -1) {
				Client.instance.stream.createFrame(231);
				Client.instance.stream.writeDWord(currentViewNpcs[index]);
			}
		}
		return false;
	}

	@Override
	public boolean onInputFieldEdited(int child) {
		if (child == 60_914) {
			int index = 0;
			int viewIndex = 0;

			String input = Widget.get(child).message.toLowerCase();
			for (int i = 0; i < currentViewNpcs.length; i++)
				currentViewNpcs[i] = -1;
			Widget.get(npcStart - 1).scrollPosition = 0;


			if (Widget.get(child).message.equals(Widget.get(child).defaultInputFieldString)) {
				defaults();
				return true;
			}

			for (int i = 0; i < npcs.size(); i++) {
				int id = npcs.get(i);
				String name = null;

				if (id < 100_000) {
					NpcDefinition def = NpcDefinition.forID(npcs.get(i));
					name = def.name;
				} else {
					switch (id) {
						case 100_000:
							name = "Casket";
							break;
						case 100_001:
							name = "Crystal Chest";
							break;
						case 100_002:
							name = "Ruined backpack";
							break;
						case 100_003:
							name = "Player Killing";
							break;
						case 100_004:
							name = "Casket (easy)";
							break;
						case 100_005:
							name = "Casket (medium)";
							break;
						case 100_006:
							name = "Casket (hard)";
							break;
						case 100_007:
							name = "Casket (elite)";
							break;
						case 100_008:
							name = "Super Mystery Box";
							break;
						case 100_009:
							name = "Baby Impling jar";
							break;
						case 100_010:
							name = "Young Impling jar";
							break;
						case 100_011:
							name = "Gormet Impling jar";
							break;
						case 100_012:
							name = "Earth Impling jar";
							break;
						case 100_013:
							name = "Essence Impling jar";
							break;
						case 100_014:
							name = "Eclectic Impling jar";
							break;
						case 100_015:
							name = "Nature Impling jar";
							break;
						case 100_016:
							name = "Magpie Impling jar";
							break;
						case 100_017:
							name = "Ninja Impling jar";
							break;
						case 100_018:
							name = "Dragon Impling jar";
							break;
						case 100_019:
							name = "Kingly Impling jar";
							break;
						case 100_020:
							name = "Mystery Box";
							break;
						case 100_021:
							name = "Vote Book";
							break;
						case 100_022:
							name = "Stardust Exchange";
							break;
						case 100_023:
							name = "Supply Crate";
							break;
					}
				}

				if (name != null && name.toLowerCase().contains(input)) {
					if (name.length() > 20)
						name = name.substring(0, 20) + "...";
					Widget.get(npcStart + index++).message = name;
					currentViewNpcs[viewIndex++] = npcs.get(i);
					if (index >= 99)
						return true;
				}

			}

			for (int i = index; i < 100; i++) {
				Widget.get(npcStart + i).message = "";
			}

			return true;
		}
		return false;
	}

	@Override
	public void load(TextDrawingArea[] fonts) {
		Widget inter = Widget.addInterface(60_912);
		int child1 = 60_913;

		addSprite(child1, 2609);
		child1++;

		//Interface.addText(child1, "Reward points: 0", 0xFE972F, true, true, 0, fonts, 0, 0, 1, 1);
		//child1++;

		addSprite(child1, 1259);
		Widget input = Widget.get(child1);
		input.inputField = true;
		input.message = "Enter a name to search";
		input.defaultInputFieldString = input.message;
		input.inputFieldStringX = input.enabledSprite.myWidth / 2;
		input.inputFieldStringY = (input.enabledSprite.myHeight / 2) + 3;
		child1++;

		// Start scroll

		Widget scrollable = Widget.addInterface(child1);
		child1++;
		scrollable.width = 320-5;
		scrollable.height = 256;
		scrollable.scrollMax = 232-5;

		int invSpritePadX = 28;
		addItemContainer(child1, 5, 30, new String[] {null, null, null, null, null}, invSpritePadX, 32);
		Widget container = Widget.get(child1);
		container.invDynamicScrollbar = true;
		container.invDefaultScrollMax = 260;
		//container.hideInvStackSizes = true;
		child1++;
		for (int i = 0; i < container.inv.length; i++) {
			addText(child1, "<img=1>", ColorConstants.WHITE, true, true, 0, fonts, 0, 0, 1, 1);
			child1++;
		}

		scrollable.setChildren(1 + container.inv.length);
		int itemOffsetX = 24, itemOffsetY = 4;
		scrollable.child(0, container.id, 4 + itemOffsetX, 4 + itemOffsetY);
		int child4 = child1 - container.inv.length;
		for (int i = 0; i < container.inv.length; i++) {
			scrollable.child(1 + i, child4, itemOffsetX + 20 + ((i % 5) * (invSpritePadX + 32)), itemOffsetY + 35 + ((i / 5) * 64));
			child4++;
		}

		// End scroll

		// Start scroll2
		int nextScrollable = child1;
		Widget scrollable2 = Widget.addInterface(child1);
		child1++;
		scrollable2.width = 114+20;
		scrollable2.height = 222-5;
		scrollable2.scrollMax = 800+100;
		//scrollable2.invDynamicScrollbar = true;

		npcStart = child1;
		for (int i = 0; i < 100; i++) {
			addClickableText(child1, "", "Click to view drop table", fonts, 1, ColorConstants.SNOW_WHITE, true, false, 128, 10);
			//Interface.addClik(child1, "??????????", 0xFE972F, true, true, 0, fonts, 0, 0, 1, 1);
			child1++;
		}

		int child5 = child1 - 100;
		scrollable2.setChildren(100);

		for (int i = 0; i < 100; i++) {
			scrollable2.child(i, child5, 0, i * 15);
			child5++;
		}

		// End scroll2

		addText(60_910, "Drop Tables", 0xFE972F, true, true, 0, fonts, 2, 0, 1, 1);

		int child2 = 60_913;
		int child3 = 0;
		inter.setChildren(7);

		inter.child(child3, child2, 10, 16);
		child3++;
		child2++;

		inter.child(child3, child2, 350, 58);
		child3++;
		child2++;

		//inter.child(child3, child2, 424, 54);
		//child3++;
		//child2++;

		inter.child(child3, child2, 2, 51);
		child3++;
		child2++;

		inter.child(child3, nextScrollable, 345, 51 + 36);
		child3++;
		child2++;

		inter.child(child3, 5384, 470, 22);
		child3++;

		inter.child(child3, 5380, 470, 22);
		child3++;

		inter.child(child3, 60_910, 253, 24);
		child3++;

		defaults();
	}

	@Override
	public boolean configPacketReceived(int config, int value) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public boolean configButtonClicked(int config, int value) {
		// TODO Auto-generated method stub
		return false;
	}

}
