
package ps.disergent.client;

public class ObjectDefHardCode {

	public static ObjectDefinition get(ObjectDefinition objectDef) {
		int i = objectDef.type;
		boolean removeObject =
		 i == 5244 || i == 2623 || i == 2956 || i == 463 || i == 462 || i == 10527 || i == 10529 || i == 40257 || i == 296 || i == 300 || i == 1747 || i == 7332 || i == 7326
			|| i == 7325 || i == 7385 || i == 7331 || i == 7385 || i == 7320 || i == 7317 || i == 7323 || i == 7354 || i == 1536 || i == 1537 || i == 5126 || i == 1551 || i == 1553
			|| i == 1516 || i == 1519 || i == 1557 || i == 1558 || i == 7126 /*|| i == 733 */ || i == 14233 || i == 14235 || i == 1596 || i == 1597 || i == 14751 || i == 14752
			|| i == 14923 || i == 36844 || i == 30864 || i == 2514 || i == 1805 || i == 15536 || i == 2399 || i == 14749 || i == 29315 || i == 29316 || i == 29319 || i == 29320
			|| i == 29360 || i == 1528 || i == 36913 || i == 36915 || i == 15516 || i == 35549 || i == 35551 || i == 26808 || i == 26910 || i == 26913 || i == 24381 || i == 15514
			|| i == 25891 || i == 26082 || i == 26081 || i == 1530 || i == 16776 || i == 16778 || i == 28589 || i == 1533 || i == 17089 || i == 1600 || i == 1601 || i == 11707
			|| i == 24376 || i == 24378 || i == 40108 || i == 59 || i == 2069 || i == 36846 || i == 26938 || i == 26824 || i == 107434;
		if (removeObject) {
			objectDef.modelIds = null;
			objectDef.solid = false;
			return objectDef;
		}
		if (i == 93709) {
			objectDef.modifiedModelColors = new int[] {65197,36824,32999};
			objectDef.originalModelColors = new int[] {23970,23970,23760};
		
		}
		if (i == 96257) {
			objectDef.modifiedModelColors = new int[] {9152,9149,10171};
			objectDef.originalModelColors = new int[] {23970,23970,23760};
		}
		if (i == 83641) {
			objectDef.modifiedModelColors = new int[] {50072,49829,49750,33};
			objectDef.originalModelColors = new int[] {21412,23970,23970,23970};
		}
		if (i == 103466 || i == 103465 ||i == 103467) {
			objectDef.modifiedModelColors = new int[] {675,542,532,7741,5813};
			objectDef.originalModelColors = new int[] {23975,23970,23960,43091,43080};
		}
		if (i == 106367) {
			objectDef.modifiedModelColors = new int[] {33003,32995,532,7741,5813};
			objectDef.originalModelColors = new int[] {23970,23970,23960,43091,43080};
		}
		if (i == 106559) {
			objectDef.modifiedModelColors = new int[] {32995,33905,43096};
			objectDef.originalModelColors = new int[] {23980,23970,7455};
		
		}
		if (i == 107842) {
			objectDef.modifiedModelColors = new int[] {0,262,268,274,280,10401,10394,10388,21522};
			objectDef.originalModelColors = new int[] {43080,43080,43091,43097,43111,23760,7455,7455,23970};
		
		}
		
		if (i == 80738) {
			objectDef.name = "Prestige panel";
			objectDef.actions = new String[] {"Prestige-Manager", null, "Prestige-Shop", null, null};
		}
		if (i == 80093) {
			objectDef.name = "Prestige Statue";
			objectDef.actions = new String[] {"Prestige-Perks", null, null, null, null};
		}
		if (i == 104065) {
			objectDef.modifiedModelColors = new int[] {10508,10514,10520,49948,50072,50072,49953,49705,1455};
			objectDef.originalModelColors = new int[] {23960,23970,23970,23960,23960,23960,23970,23960,23950};
			
			objectDef.name = "Red wood tree";
			objectDef.actions = new String[] {"Chop down", null,null, null, null};

		}
		if (i == 104061) {
			objectDef.name = "Red wood stump";
			objectDef.actions = new String[] {null, null,null, null, null};

		}
		if (i == 86845 || i == 91306 || i == 91307) {
			objectDef.actions = null;
		}
		if (i == 71318) {
			objectDef.actions = null;
			objectDef.name ="Christmas tree";
		}
		if (i == 97096) {
		//	objectDef.actions = null;
			objectDef.name ="PVP Tournament Portal";
		}
		if (i == 71090) {
		    objectDef.name = "Chair";
		    objectDef.hasActions = true;
		    objectDef.actions = new String[] {"Sit", null, null, null, null};
		}
		if (i == 99709) {
			objectDef.actions = null;
			objectDef.solid = false;
			objectDef.name = "Ghost of Christmas";
			
		}
		if (i == 101808 || i == 83140) {
			objectDef.actions = null;
			objectDef.solid = false;
		
			objectDef.name = null;
		}
		if (i == 83129) {
			objectDef.actions = null;
			objectDef.solid = false;
			objectDef.name = "PVP Tournament ring";
			
		}
		if (i == 94749) {
			objectDef.name = "Trivia wall";
			objectDef.solid = true;
			objectDef.actions =  new String[] {"Climb-over", null,null, null, null};
		}
		if (i == 74527) {
			objectDef.name = "Pond";
			objectDef.solid = true;
			objectDef.actions =  new String[] {"Fish", null,null, null, null};
		}
		if (i == 72582) {
			objectDef.name = "Rock";
			objectDef.solid = true;
			objectDef.actions =  new String[] {"Mine", null,null, null, null};
		}
		if (i == 71409) {
			objectDef.name = "Plant";
			objectDef.solid = true;
			objectDef.actions =  new String[] {"Farm", null,null, null, null};
		}
		if (i == 71996) {
			objectDef.name = "Altar";
			objectDef.solid = true;
			objectDef.actions =  new String[] {"Craft", null,null, null, null};
		}
		if (i == 74982) {
			objectDef.name = "Herbs";
			objectDef.solid = true;
			objectDef.actions =  new String[] {"Herblore", null,null, null, null};
		}
		if (i == 93133) {
			objectDef.name = "Obstacle";
			objectDef.solid = true;
			objectDef.actions =  new String[] {"Climb", null,null, null, null};
		}
		if (i == 90331) {
			objectDef.name = "Stall";
			objectDef.solid = true;
			objectDef.actions =  new String[] {"Thieve", null,null, null, null};
		}
		if (i == 71292) {
			objectDef.name = "Tree";
			objectDef.solid = true;
			objectDef.actions =  new String[] {"Cut", null,null, null, null};
		}
		if (i == 79682) {
			objectDef.name = "Range";
			objectDef.solid = true;
			objectDef.actions =  new String[] {"Cook", null,null, null, null};
		}
		if (i == 72672) {
			objectDef.name = "Anvil";
			objectDef.solid = true;
			objectDef.actions =  new String[] {"Smith", null,null, null, null};
		}
		if (i == 75249) {
			objectDef.name = "Fire";
			objectDef.solid = true;
			objectDef.actions =  new String[] {"Burn", null,null, null, null};
		}
		if (i == 96807) {
			objectDef.name = "Rules & Guidelines";
		}
		if (i == 94452) {
			objectDef.name = "Donator information booth";
			objectDef.actions =  new String[] {"Show-Donator-Benefits", "Show-Deals-Interface",null, null, null};
		}
		if (i == 70203 || i == 80787) {
			
			objectDef.actions = null;
			ObjectDefinition def1 = ObjectDefinition.forID(1784);
			objectDef.actions = null;
			objectDef.modelTypes = def1.modelTypes;
			objectDef.modelIds = def1.modelIds;
			objectDef.name = null;
		}
		if (i == 70312) {
			objectDef.name = "Coins bags";
			objectDef.modelIds = new int[] {905};
		
		}
		if (i == 70304) {
			ObjectDefinition def1 = ObjectDefinition.forID(84896);
		objectDef.actions =  new String[] {null, "Pick",null, null, null};
			objectDef.modelTypes = def1.modelTypes;
			objectDef.modelIds = new int[] {2591};
			objectDef.name = "Halloween Field";
			objectDef.modifiedModelColors = new int[] {6075};
			objectDef.originalModelColors = new int[] {47945};
		
		}
		if (i == 87248) {
			objectDef.name = "Slayer combiner";
			objectDef.modelIds = new int[] {70375};
			objectDef.actions =  new String[] {"Open-combiner", null,null, null, null};

			//objectDef.animation = 0;
		
		}
		
		if (i == 92847) {
			objectDef.name = "Slayer combiner";
		//	objectDef.modelIds = new int[] {70374};
			objectDef.actions =  new String[] {"Open-combiner", null,null, null, null};

			//objectDef.animation = 0;
		
		}
		if (i == 101714) {
			objectDef.name = "Enchantment statue";
		//	objectDef.modelIds = new int[] {70374};
			objectDef.modifiedModelColors = new int[] {62261,960,982,5268,419,1436,1449,685,1455};
			objectDef.originalModelColors = new int[] {23960,23970,23950,23960,23960,23950,23970,23960,23950};
			
			objectDef.actions =  new String[] {"Inspect", null,null, null, null};

			//objectDef.animation = 0;
		
		}
		if (i == 102148) {
			objectDef.name = "Upgradable table";
			objectDef.modifiedModelColors = new int[] {960,821,412,406,419,1436,1449,685,1455};
			objectDef.originalModelColors = new int[] {23960,239460,23960,23970,23960,23950,23970,23960,23950};
			
			objectDef.actions =  new String[] {"Study", null,null, null, null};
			
		}
		if (i == 100970) {
			objectDef.name = "Salvage clam";
			objectDef.modifiedModelColors = new int[] {46883,44700,47787,48945,47665,44822,45966};
			objectDef.originalModelColors = new int[] {23970,23970,23972,23970,23970,23970,23970};
			objectDef.actions =  new String[] {"Salvage-items", null,null, "Open-shop", null};			
		}
		if (i == 100871) {
		//	objectDef.modifiedModelColors = new int[] {960,821,412,406,419,1436,1449,685,1455};
		//	objectDef.originalModelColors = new int[] {23970,23971,23972,23970,23960,23950,23970,23960,23950};
			
			objectDef.name = "Upgradable Table";
			
			objectDef.actions =  new String[] {"upgrade", null,null,null, null};
			
		}
		if (i == 98859) {
			objectDef.name = "Donator Goodies";
			objectDef.actions =  new String[] {"Open-bag", null,null, null, null};
			
		}
		if (i == 87241) {
			objectDef.name = "Upgradable Machine";
			objectDef.actions =  new String[] {"Spawn", null,null, null, null};
			objectDef.animation = 4560;
			objectDef.modelIds = new int[] {17084};
objectDef.oldschool = false;
objectDef.modifiedModelColors = new int[] {24};
objectDef.originalModelColors = new int[] {59};
			//objectDef.animation = 0;
		
		}
	
		if (i == 107844 || i == 88804) {
			objectDef.name = "CoX chest";
			objectDef.actions =  new String[] {"Open-key", null,null, "Check-rewards", null};
			
		}
		if (i == 102758 || i == 88806) {
			objectDef.name = "ToB chest";
			objectDef.actions =  new String[] {"Open-key", null,null, "Check-rewards", null};
			
		}
		if (i == 105988 || i == 88808) {
			objectDef.name = "DoN chest";
			objectDef.actions =  new String[] {"Open-key", null,null, "Check-rewards", null};
			
		}
		if (i == 83633) {
			objectDef.name = "2026 NEW YEARS PARTY PORTAL";
		objectDef.actions =  new String[] {"Enter-Lobby", null,null, null, null};
			
		}
		if (i == 72357) {
			objectDef.name = "Bush";
			objectDef.actions =  null;
			
		}
		if (i == 88813) {
			objectDef.name = "SoF chest";
			objectDef.actions =  new String[] {"Open-key", null,null, "Check-rewards", null};
			
		}
		if (i == 355 || i == 83571) {
			objectDef.name = "Trading post exchange";
			objectDef.modelIds = new int[] {35627};
		
		
		
		}
		if (i == 354) {
			objectDef.name = "Pet Diamond Spawn Eggs";
			objectDef.actions =  new String[] {"Spawn", null,null, null, null};

			objectDef.modelIds = new int[] {4570, 4573, 4572};
			objectDef.animation =1347;
		objectDef.scaleX = 55;
			objectDef.scaleY = 75;
			objectDef.scaleZ = 55;
		
		}
	
		if (i == 109094) {
			objectDef.name = "Rune Essence";
			objectDef.actions =  new String[] {"Mine", null,null, null, null};
		//	objectDef

		
		}
		if (i == 72153) {
			objectDef.actions =  new String[] {"Burn", null,null, null, null};

		
		}
		if (i == 95155) {
			objectDef.actions =  new String[] {"Burn", null,null, null, null};

		
		}
		if (i == 88826) {
			objectDef.name = "farming patch";
			ObjectDefinition def1 = ObjectDefinition.forID(85063);
			objectDef.actions =  new String[] {"use", null,null, null, null};
			objectDef.modelTypes = def1.modelTypes;
			objectDef.modelIds = def1.modelIds;
		objectDef.oldschool = true;
		
		}
		if (i == 5343 || i == 75343) {
			objectDef.oldschool = true;
			objectDef.name = "Farm patch";
			ObjectDefinition def1 = ObjectDefinition.forID(85063);
			objectDef.modelTypes = def1.modelTypes;
			objectDef.modelIds = def1.modelIds;
			//objectDef.actions = def1.actions;
		objectDef.actions = new String[] {"Rake", null, "Rake1", null, null};
		objectDef.name = "Farm patch";
		}
		if (i == 103014) {
			objectDef.name = "Enchanting ornament table";
		//	objectDef.actions = new String[] {"use", "Open-shop", null, null};
		//objectDef.rdc2 = 2924;
		
		}
		if (i == 80061 || i == 80060) {
			objectDef.actions = null;
			objectDef.solid = true;//objectDef.name = null;
			objectDef.delayShading = false;
		}
		if (i >= 99668 || i == 99671 || i >= 100339) {
			objectDef.delayShading = false;
		}
		if (i == 98566) {
			objectDef.name = "Edgeville Altar";
			objectDef.actions = new String[] {"Pray", "Switch-spellbook", "Switch-prayers", null, null};
		}
		if (i == 101858 || i == 99147 || i == 99149) {
			objectDef.name = "Magic Altar";
			objectDef.actions = new String[] {"Venerate", "Switch-normal", "Switch-ancient", "Switch-lunar", null};
		}
		if (i == 71333) {
			objectDef.scaleX = 25;
			objectDef.scaleY = 50;
			objectDef.scaleZ = 25;
		}
		if (i ==70678) {
			objectDef.impenetrable = false;
			objectDef.solid = false;
		}
		if (i == 409 || i == 102630) {
			objectDef.name = "Curse Altar";
			ObjectDefinition def1 = ObjectDefinition.forID(411);
			objectDef.modelTypes = def1.modelTypes;
			objectDef.modelIds = def1.modelIds;
			objectDef.actions = new String[] {"Pray-at", "Switch-normal", "Switch-curses", null, null};
		}
		if (i == 86265 ||i == 70684 || i == 86264 || i == 77143 || i == 1 || i == 78006 || i == 80343 || i == 95276 ||
				i == 91151) {
			objectDef.name = null;
			objectDef.actions = null;
		}
		if (i == 884 || i == 73641) {
			objectDef.name = "Well of Good Will";
			objectDef.description = "Hey! There's money in here!".getBytes();
			objectDef.actions = new String[] {"Donate-to", null, null, null, null};
		//	objectDef.scaleY = 160;
			
		}
		if (i == 87247) {
			objectDef.name = "Upgrade Table";
			objectDef.description = "Upgrade table!".getBytes();
			objectDef.actions = new String[] {"Use", null, null, null, null};
		//	objectDef.scaleY = 160;
			
		}
		if (i == 721) {
			objectDef.name = "Cave Entrance";
			objectDef.actions = new String[] {"Enter", null, null, null, null};
		}
		if (i == 109162) {
			objectDef.name = "Blood pool";
			objectDef.actions = new String[] {"Exit", null, null, null, null};
		}
		if (i == 19189) {
			ObjectDefinition def1 = ObjectDefinition.forID(19191);
			objectDef.modelTypes = def1.modelTypes;
		}
		if (i == 3830) {
			objectDef.actions = new String[5];
			objectDef.actions[0] = "Climb-down";
		}
		if (i == 74187) {
			objectDef.actions = new String[5];
			objectDef.actions[0] = "Climb-up";
		}
	
		if (i == 86105) {
			objectDef.actions = new String[5];
			objectDef.hasActions = false;
			objectDef.impenetrable = false;
			objectDef.solid = false;
		}
		if (i == 7836 || i == 7808) {
			objectDef.hasActions = true;
			objectDef.actions = new String[] {"Dump-weeds", null, null, null, null};
			objectDef.name = "Compost bin";
		}
		if (i == 25014 || i == 25026 || i == 25020 || i == 25019 || i == 25024 || i == 25025 || i == 25016 || i == 5167 || i == 5168) {
			objectDef.actions = new String[5];
		}
		if (i == 1948) {
			objectDef.name = "Wall";
		}
		if (i == 19187 || i == 19175) {
			objectDef.actions = new String[5];
			objectDef.actions[0] = "Dismantle";
		}
		if (i == 6434) {
			objectDef.actions = new String[5];
			objectDef.actions[0] = "Enter";
		}
		if (i == 2182) {
			objectDef.actions = new String[5];
			objectDef.actions[0] = "Buy-Items";
			objectDef.name = "Culinaromancer's chest";
		}
		if (i == 10177) {
			objectDef.actions = new String[5];
			objectDef.actions[0] = "Climb-down";
			objectDef.actions[1] = "Climb-up";
		}
		if (i == 2026) {
			objectDef.actions = new String[5];
			objectDef.actions[0] = "Net";
		}
		if (i == 2029) {
			objectDef.actions = new String[5];
			objectDef.actions[0] = "Lure";
			objectDef.actions[1] = "Bait";
		}
		if (i == 2030) {
			objectDef.actions = new String[5];
			objectDef.actions[0] = "Cage";
			objectDef.actions[1] = "Harpoon";
		}
		if (i == 7352 || i == 100842) {
			objectDef.name = "Slayer trap door";
			objectDef.actions = new String[5];
			objectDef.actions[0] = "Climb-down";
		}
		if (i == 74875 || i == 74876 || i == 74877 || i == 74874 || i == 74878) {
		//	objectDef.modelIds = new int[] {4761};
			objectDef.modifiedModelColors = new int[] {6585, 5673, 5797, 4517,11};
			objectDef.originalModelColors = new int[] {50, 60, 70, 40,30};
		}
		if (  i == 96259) {
			objectDef.name = "Teleport spirit tree";
			objectDef.modifiedModelColors = new int[] {2,3,4,5,6,7,8,9,10,11,12,13};
			objectDef.originalModelColors = new int[] {106,106,106,106,106,106,106,106,106,106,106,106};
			objectDef.actions = new String[5];
			objectDef.actions[0] = "Open-teleports";
		}
		if (  i == 96741) {
			objectDef.name = "Raid party viewing";
		}
		if (  i == 83389) {
			objectDef.name = "Enchanted crystal chest";
			objectDef.modifiedModelColors = new int[] {7093,8128,4510};
			objectDef.originalModelColors = new int[] {23970,23970,7455};
			objectDef.actions =  new String[] {"Open", null,null, "Check-Rewards", null};

		}
		if (  i == 101622 || i == 101618) {
			objectDef.name = "Raid party lobby";
			objectDef.modifiedModelColors = new int[] {49705,49829,49953,49948,50072,50072,49953,49705,1455};
			objectDef.originalModelColors = new int[] {23960,23970,23950,23960,23960,23950,23970,23960,23950};
			
		}
		if (  i == 99267) {
			objectDef.name = "Fence";
			objectDef.actions = new String[5];
			objectDef.actions[0] = null;
		}
		if (  i == 99351) {
			objectDef.name = null;
		
			objectDef.actions = null;
		}
		
		if (i == 83290) {
			objectDef.name = "Wildy chest";
		}
		if (i == 95115) {
			objectDef.name = null;
			objectDef.actions =  new String[] {null, null,null, null, null};

			
		}
		if (i == 97095) {
			objectDef.name = "SKILL ZONE PORTAL";
			//objectDef.actions =  new String[] {"Mine", null,null, null, null};

			
		}
		
		if (i == 11356) {
			objectDef.name = "World Portal";
		}
		if (i == 47120) {
			objectDef.name = "Altar";
			objectDef.actions = new String[5];
			objectDef.actions[0] = "Craft-rune";
		}
		if (i == 20331) {
			objectDef.actions = new String[5];
			objectDef.actions[0] = "Steal-from";
		}
		if (i == 2783 ||i== 72031) {
			objectDef.hasActions = true;
			objectDef.name = "Anvil";
			objectDef.actions = new String[5];
			objectDef.actions[0] = "Smith-on";
		}
		if (i == 172 || i ==70172 || i ==72587) {
			objectDef.name = "Crystal Chest";
			objectDef.actions =  new String[] {"Open", null,null, "Check-Rewards", null};

		}
		if (i == 8550 || i == 8150 || i == 8551 || i == 7847 || i == 8550) {
			objectDef.actions = new String[] {null, "Inspect", null, "Guide", null};
			objectDef.hasActions = true;
			objectDef.modelIds = new int[] {905};
		}
		if (i == 99262) {
			objectDef.hasActions = false;
			
		}
		if (i == 42151 || i == 42160) {
			objectDef.name = "Rocks";
			objectDef.hasActions = true;
			objectDef.anInt758 = 11;
		}
		if (i == 42158 || i == 42157) {
			objectDef.name = "Rocks";
			objectDef.hasActions = true;
			objectDef.anInt758 = 12;
		}
		if (i == 42123 || i == 42124 || i == 42119 || i == 42120 || i == 42118 || i == 42122) {
			objectDef.name = "Tree";
			objectDef.hasActions = true;
			objectDef.actions = new String[] {"Cut", null, null, null, null};
			objectDef.anInt758 = 0;
		}
		if (i == 42127 || i == 42131 || i == 42133 || i == 42129 || i == 42134) {
			objectDef.name = "Tree";
			objectDef.hasActions = true;
			objectDef.actions = new String[] {"Cut", null, null, null, null};
			objectDef.anInt758 = 6;
		}
		if (i == 42082 || i == 42083)
			objectDef.anInt758 = 0;
		if (i >= 42087 && i <= 42117)
			objectDef.anInt758 = 4;
		if (i > 30000 && objectDef.name != null && objectDef.name.toLowerCase().contains("gravestone"))
			objectDef.anInt758 = 34;
		if (i == 36676) {
			objectDef.modelIds = new int[] {17374, 17383};
			objectDef.modelTypes = null;
		}
		if (i == 34255) {
			objectDef.configId = 8002;
			objectDef.morphisms = new int[] {15385
			};
		}
		if (i == 13830) {
			objectDef.configId = 8003;
			objectDef.morphisms = new int[] {13217, 13218, 13219, 13220, 13221, 13222, 13223
			};
		}
		if (i == 21634) {
			objectDef.hasActions = true;
			objectDef.actions = new String[5];
			objectDef.actions[0] = "Sail";
		}
		if (i == 10284) {
			objectDef.name = "Chest";
			objectDef.hasActions = true;
			objectDef.actions = new String[5];
			objectDef.actions[0] = "Open";
		}
		if (i == 22721) {
			objectDef.hasActions = true;
			objectDef.actions = new String[5];
			objectDef.actions[0] = "Smelt";
		}
		if (i == 7837) {
			objectDef.hasActions = true;
			objectDef.actions = new String[5];
		}
		if (i == 26280) {
			objectDef.hasActions = true;
			objectDef.actions = new String[5];
			objectDef.actions[0] = "Study";
		}
		if (i == 27339 || i == 27306) {
			objectDef.hasActions = true;
			objectDef.name = "Mystical Monolith";
			objectDef.actions = new String[5];
			objectDef.actions[0] = "Travel";
			objectDef.actions[1] = "Pray-at";
		}

		for (int i1 : ObjectDefinition.hotSpotIDs) {
			if (i1 == i) {
				objectDef.configId = 8000;
				objectDef.morphisms = new int[] {i, 0 - 1};
			}
		}
		if (i == 15314 || i == 15313) {
			objectDef.configId = 8000;
			objectDef.morphisms = new int[] {i, -1};
		}
		if (i == 15306) {
			objectDef.configId = 8001;
			objectDef.morphisms = new int[] {i, -1, 13015};
		}
		if (i == 15305) {
			objectDef.configId = 8001;
			objectDef.morphisms = new int[] {i, -1, 13016};
		}
		if (i == 15317) {
			objectDef.configId = 8001;
			objectDef.morphisms = new int[] {i, -1, 13096};
		}
		if (i == 8550) {
			objectDef.morphisms = new int[] {8576, 8575, 8574, 8573, 8576, 8576, 8558, 8559, 8560, 8561, 8562, 8562, 8562, 8580, 8581, 8582, 8583, 8584, 8584, 8584, 8535, 8536, 8537,
			 8538, 8539, 8539, 8539, 8641, 8642, 8643, 8644, 8645, 8645, 8645, 8618, 8619, 8620, 8621, 8622, 8623, 8624, 8624, 8624, 8595, 8596, 8597, 8598, 8599, 8600, 8601, 8601, 8601,
			 8656, 8657, 8658, 8659, 8660, 8661, 8662, 8663, 8664, 8664, 8664, 8576, 8576, 8576, 8576, 8576, 8576, 8576, 8563, 8564, 8565, 8566, 8576, 8576, 8576, 8585, 8586, 8587, 8588,
			 8576, 8576, 8576, 8540, 8541, 8542, 8543, 8576, 8576, 8576, 8646, 8647, 8648, 8649, 8576, 8576, 8576, 8625, 8626, 8627, 8628, 8629, 8630, 8576, 8576, 8576, 8602, 8603, 8604,
			 8605, 8606, 8607, 8576, 8576, 8576, 8665, 8666, 8667, 8668, 8669, 8670, 8671, 8672, 8576, 8576, 8576, 8576, 8576, 8576, 8576, 8576, 8576, 8576, 8576, 8567, 8568, 8569, 8576,
			 8576, 8576, 8576, 8589, 8590, 8591, 8576, 8576, 8576, 8576, 8544, 8545, 8546, 8576, 8576, 8576, 8576, 8650, 8651, 8652, 8576, 8576, 8576, 8576, 8631, 8632, 8633, 8634, 8635,
			 8576, 8576, 8576, 8576, 8608, 8609, 8610, 8611, 8612, 8576, 8576, 8576, 8576, 8673, 8674, 8675, 8676, 8677, 8678, 8679, 8576, 8576, 8576, 8576, 8576, 8576, 8576, 8576, 8576,
			 8576, 8576, 8570, 8571, 8572, 8576, 8576, 8576, 8576, 8592, 8593, 8594, 8576, 8576, 8576, 8576, 8547, 8548, 8549, 8576, 8576, 8576, 8576, 8653, 8654, 8655, 8576, 8576, 8576,
			 8576, 8636, 8637, 8638, 8639, 8640, 8576, 8576, 8576, 8576, 8613, 8614, 8615, 8616, 8617, 8576, 8576, 8576, 8576, 8680, 8681, 8682, 8683, 8684, 8685, 8686, 8576, 8576, 8576,
			 8576
			};
		}
		if (i == 8551) {
			objectDef.morphisms = new int[] {8576, 8575, 8574, 8573, 8576, 8576, 8558, 8559, 8560, 8561, 8562, 8562, 8562, 8580, 8581, 8582, 8583, 8584, 8584, 8584, 8535, 8536, 8537,
			 8538, 8539, 8539, 8539, 8641, 8642, 8643, 8644, 8645, 8645, 8645, 8618, 8619, 8620, 8621, 8622, 8623, 8624, 8624, 8624, 8595, 8596, 8597, 8598, 8599, 8600, 8601, 8601, 8601,
			 8656, 8657, 8658, 8659, 8660, 8661, 8662, 8663, 8664, 8664, 8664, 8576, 8576, 8576, 8576, 8576, 8576, 8576, 8563, 8564, 8565, 8566, 8576, 8576, 8576, 8585, 8586, 8587, 8588,
			 8576, 8576, 8576, 8540, 8541, 8542, 8543, 8576, 8576, 8576, 8646, 8647, 8648, 8649, 8576, 8576, 8576, 8625, 8626, 8627, 8628, 8629, 8630, 8576, 8576, 8576, 8602, 8603, 8604,
			 8605, 8606, 8607, 8576, 8576, 8576, 8665, 8666, 8667, 8668, 8669, 8670, 8671, 8672, 8576, 8576, 8576, 8576, 8576, 8576, 8576, 8576, 8576, 8576, 8576, 8567, 8568, 8569, 8576,
			 8576, 8576, 8576, 8589, 8590, 8591, 8576, 8576, 8576, 8576, 8544, 8545, 8546, 8576, 8576, 8576, 8576, 8650, 8651, 8652, 8576, 8576, 8576, 8576, 8631, 8632, 8633, 8634, 8635,
			 8576, 8576, 8576, 8576, 8608, 8609, 8610, 8611, 8612, 8576, 8576, 8576, 8576, 8673, 8674, 8675, 8676, 8677, 8678, 8679, 8576, 8576, 8576, 8576, 8576, 8576, 8576, 8576, 8576,
			 8576, 8576, 8570, 8571, 8572, 8576, 8576, 8576, 8576, 8592, 8593, 8594, 8576, 8576, 8576, 8576, 8547, 8548, 8549, 8576, 8576, 8576, 8576, 8653, 8654, 8655, 8576, 8576, 8576,
			 8576, 8636, 8637, 8638, 8639, 8640, 8576, 8576, 8576, 8576, 8613, 8614, 8615, 8616, 8617, 8576, 8576, 8576, 8576, 8680, 8681, 8682, 8683, 8684, 8685, 8686, 8576, 8576, 8576,
			 8576
			};
		}
		if (i == 7847) {
			objectDef.morphisms = new int[] {7843, 7842, 7841, 7840, 7843, 7843, 7843, 7843, 7867, 7868, 7869, 7870, 7871, 7899, 7900, 7901, 7902, 7903, 7883, 7884, 7885, 7886, 7887,
			 7919, 7920, 7921, 7922, 7923, 7851, 7852, 7853, 7854, 7855, 7918, 7917, 7916, 7915, 41538, 41539, 41540, 41541, 41542, 7843, 7843, 7843, 7843, 7843, 7843, 7843, 7843, 7843,
			 7843, 7843, 7843, 7843, 7843, 7843, 7843, 7843, 7843, 7843, 7843, 7843, 7843, 7843, 7843, 7843, 7843, 7843, 7843, 7843, 7843, 7872, 7873, 7874, 7875, 7843, 7904, 7905, 7906,
			 7907, 7843, 7888, 7889, 7890, 7891, 7843, 7924, 7925, 7926, 7927, 7843, 7856, 7857, 7858, 7859, 7843, 7843, 7843, 7843, 7843, 7843, 7843, 7843, 7843, 7843, 7843, 7843, 7843,
			 7843, 7843, 7843, 7843, 7843, 7843, 7843, 7843, 7843, 7843, 7843, 7843, 7843, 7843, 7843, 7843, 7843, 7843, 7843, 7843, 7843, 7843, 7843, 7843, 7843, 7843, 7843, 7843, 7876,
			 7877, 7878, 7843, 7843, 7908, 7909, 7910, 7843, 7843, 7892, 7893, 7894, 7843, 7843, 7928, 7929, 7930, 7843, 7843, 7860, 7861, 7862, 7843, 7843, 7843, 7843, 7843, 7843, 7843,
			 7843, 7843, 7843, 7843, 7843, 7843, 7843, 7843, 7843, 7843, 7843, 7843, 7843, 7843, 7843, 7843, 7843, 7843, 7843, 7843, 7843, 7843, 7843, 7843, 7843, 7843, 7843, 7843, 7843,
			 7843, 7843, 7843, 7843, 7843, 7879, 7880, 7881, 7882, 7843, 7911, 7912, 7913, 7914, 7843, 7895, 7896, 7897, 7898, 7843, 7931, 7932, 7933, 7934, 7843, 7863, 7864, 7865, 7866,
			 7843, 7843, 7843, 7843, 7843, 7843, 7843, 7843, 7843, 7843, 7843, 7843, 7843, 7843, 7843, 7843, 7843, 7843, 7843, 7843, 7843, 7843, 7843, 7843, 7843, 7843, 7843, 7843, 7843,
			 7843, 7843
			};
		}
		if (i == 8150) {
			objectDef.morphisms = new int[] {8135, 8134, 8133, 8132, 8139, 8140, 8141, 8142, 8143, 8143, 8143, 8139, 8140, 8141, 8142, 8143, 8143, 8143, 8139, 8140, 8141, 8142, 8143,
			 8143, 8143, 8139, 8140, 8141, 8142, 8143, 8143, 8143, 8139, 8140, 8141, 8142, 8143, 8143, 8143, 8139, 8140, 8141, 8142, 8143, 8143, 8143, 8139, 8140, 8141, 8142, 8143, 8143,
			 8143, 8139, 8140, 8141, 8142, 8143, 8143, 8143, 21101, 21127, 21159, 21178, 21185, 21185, 21185, 17776, 8139, 8140, 8141, 8142, 8143, 8143, 8143, 8139, 8140, 8141, 8142,
			 8143, 8143, 8143, 8139, 8140, 8141, 8142, 8143, 8143, 8143, 8139, 8140, 8141, 8142, 8143, 8143, 8143, 8139, 8140, 8141, 8142, 8143, 8143, 8143, 8139, 8140, 8141, 8142, 8143,
			 8143, 8143, 17777, 17778, 17780, 17781, 17781, 17781, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 8144, 8145, 8146, 8144, 8145, 8146, 8144, 8145, 8146, 8144, 8145, 8146,
			 8144, 8145, 8146, 8144, 8145, 8146, 8144, 8145, 8146, 8144, 8145, 8146, 8144, 8145, 8146, 8144, 8145, 8146, 8144, 8145, 8146, 8144, 8145, 8146, 8144, 8145, 8146, 8144, 8145,
			 8146, 8147, 8148, 8149, 8144, 8145, 8146, 8144, 8145, 8146, 8135, 8135, 8135, 8135, 8135, 8135, 8135, 8135, 8135, 8135, 8135, 8135, 8135, 9044, 9045, 9046, 9047, 9048, 9048,
			 9049, 9050, 9051, 9052, 9053, 9054, 8139, 8140, 8141, 8142, 8143, 8143, 8143, 8144, 8145, 8146, 8135, 8135, 8135, 8135, 8135, 8135, -1, 8135, 8135, 8135, 8135, 8135, 8135,
			 8135, 8135, 8135, 8135, 8135, 8135, 8135, 8135, 8135, 8135, 8135, 8135, 8135, 8135, 8135, 8135, 8135, 8135, 8135, 8135, 8135, 8135, 8135, 8135, 8135, 8135, 8135, 8135, 8135
			};
		}

		switch (i) {
		case 101858:
			objectDef.animation = 27303;
			break;
		case 99131:
			objectDef.name = null;
			objectDef.actions = null;
			break;
			case 96714:
				//ObjectDefinition def1 = ObjectDefinition.forID(18769);
			//	objectDef.modelTypes = def1.modelTypes;
			//	objectDef.modelIds = def1.modelIds;
				objectDef.name = "Cape rack";
				objectDef.actions = new String[5];
				objectDef.actions[0] = "Take from";
				objectDef.actions[1] = "View hoods";
				break;
			case 590:
				objectDef.actions = new String[5];
				objectDef.hasActions = false;
				break;
			case 4306:
				objectDef.actions = new String[5];
				objectDef.actions[0] = "Use";
				break;
			case 2732:
				objectDef.actions = new String[5];
				objectDef.actions[0] = "Add logs";
				break;
			case 2:
				objectDef.name = "Entrance";
				break;
			case 11356:objectDef.name = "Zoning resource portal";break;
			case 74756:objectDef.name = "Zoning resource stairs";break;
			case 80595:objectDef.name = "Zoning resource cave";break;
			case 80230:objectDef.name = "Zoning resource ladder";break;
				
				
		}

		return objectDef;
	}

}
