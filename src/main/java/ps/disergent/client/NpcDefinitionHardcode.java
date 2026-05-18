package ps.disergent.client;



public class NpcDefinitionHardcode {
	static int red = 926;
	static int green = 22430;
	static int dblue = 43968;
	static int lblue = 38585;
	static int indigo = 4012;
	static int orange = 5056;
	static int yellow = 11200;
	static int purple = 47945;
	static int grey = 60;
	static int maroon = 910;
	static int black = 00;
	static int olive = 13088;
	static int cyan = 32718;
	static int pink = 54088;
	static int magenta = 47902;
	static int lime = 23367;
		static int white = 127;
	static int brown = 2714;
	public static NpcDefinition get(NpcDefinition npc) {
		if (npc.id >= 37151 && npc.id <= 37153) {
			if (npc.id != 37152) {
				npc.cloneFrom(37152);
			}
			npc.actions = new String[] {null, "Attack", null, null, null};
			npc.halfTurnAnimation = npc.walkingAnimation;
			npc.rotateAnticlockwiseAnimation = npc.walkingAnimation;
			npc.rotateClockwiseAnimation = npc.walkingAnimation;
		}
		switch (npc.id) {
		case 970:
			npc.cloneFrom(35795);
			npc.name = "Mithril seed dealer";//purple
			npc.originalColors = new int[] {8741, 9104, 25238,926,4626,-22464, 25238};
			npc.replacementColors = new int[] {red  ,green,yellow  , red,dblue,orange,grey};
			npc.actions = new String[] { "Talk-to", null, null, null, null };

			break;
		case 1246:
			npc.name = "Assasin shadow";
			npc.actions = new String[] { null, null, null, null, null };
			npc.scaleXY = 50;
			npc.scaleZ = 50;
			break;
		case 1250:
			npc.name = "Perkfecutionist";
			npc.actions = new String[] { null, null, null, null, null };
			npc.combatLevel = 0;
			npc.halfTurnAnimation = npc.walkingAnimation;
			npc.rotateAnticlockwiseAnimation = npc.walkingAnimation;
			npc.rotateClockwiseAnimation = npc.walkingAnimation;
			break;
		case 1450:
			npc.name = "Skiller monkey";
			npc.actions = new String[] { "Sell-theiving", null, "Skilling-point-shop", null, null };

			break;
			case 5916:
				npc.actions = new String[] { "Clean-herbs", null, null, null, null };
				npc.rdc2 = 2052;
				break;
			case 32148:
			case 32149:
				npc.name = "Trading-post";
			//	npc.name = "Bank Clerk";
				npc.actions = new String[] { "Talk-to", null, null, null, null };
				break;
			case 32117:
				npc.name = "Banker";
				//	npc.name = "Bank Clerk";
					npc.actions = new String[] { "Talk-to", null, null, null, null };
					break;
			case 3689:
			case 3690:
			case 3691:
			case 3692:
			case 3693:
			case 3694:
				npc.containsActions = true;
				npc.visibleOnMinimap = false;
				npc.actions = new String[] { "Collect", null, null, null, null };
				break;
			case 8725:
				npc.actions = new String[] { "Talk-to", null, "View-armor", "View-supplies", "View-untradeables"};
				break;
			case 11111:
			case 11110: // Need to fix npc name as it has an invalid character (supposed to be "Naïve bloodrager")
				npc.name = "Naive bloodrager";
				break;
		case 37200:
			npc.size = 2;
			npc.name = "The Overseer";
			npc.actions = new String[] { "Talk-to", null, null, null, null };
			npc.modelIds = new int[] { 29518 };
			npc.standAnimation = 27116;
			break;
			
		case 525:
		//	npc.size = 2;
			npc.name = "stripper";
			npc.actions = new String[] { null, null, null, null, null };
			npc.modelIds = new int[] { 70353,70351,70349,70347,70345 };
			npc.standAnimation = 20808;
			npc.walkingAnimation = 22128;
			npc.shadowModifier = 5000;
			npc.lightModifier = 10;
			npc.visibleOnMinimap = false;
			break;
		case 526:
			//	npc.size = 2;
				npc.name = "black stripper";
				npc.actions = new String[] { null, null, null, null, null };
				npc.modelIds = new int[] { 70353,70351,70349,70347,70345 };
				npc.standAnimation = 20808;
				npc.walkingAnimation = 22107;
				npc.shadowModifier = 5000;
				npc.lightModifier = 10;
				npc.visibleOnMinimap = false;
				npc.rdc2 = 1115111;
				break;
			case 37697: // jalimkot
			case 37707: // ancestral glyph
			case 37150: // tortured gorilla
				npc.halfTurnAnimation = npc.walkingAnimation;
				npc.rotateAnticlockwiseAnimation = npc.walkingAnimation;
				npc.rotateClockwiseAnimation = npc.walkingAnimation;
				break;
			case 35886:
				npc.actions = new String[] {null, "Attack", null, null, null};
				npc.standAnimation = 4527;
				break;
			case 2700:
				npc.name = "Jack jack";
				npc.combatLevel = 1;
				npc.actions = new String[] {null, "Attack", null, null, null};
npc.modelIds = new int[] {12652,12653,12654};
				
				npc.standAnimation = 2904;
				npc.walkingAnimation = 189;
				break;
			case 2701:
				npc.name = "Dark shadow mewtwo";
				npc.combatLevel = 1;
				npc.actions = new String[] {null, "Attack", null, null, null};
npc.modelIds = new int[] {12656,12666,12667,12668,12669,12670};
				
				npc.standAnimation = 808;
				npc.walkingAnimation = 819;
				break;
			case 2702:
				npc.name = "Bulbasaur";
				npc.combatLevel = 1;
				npc.actions = new String[] {null, "Attack", null, null, null};
npc.modelIds = new int[] {12671};
break;
			case 2703:
				npc.name = "Charmander";
				npc.combatLevel = 1;
				npc.actions = new String[] {null, "Attack", null, null, null};
npc.modelIds = new int[] {12672};
break;
			case 2704:
				npc.name = "Starter pokemon";
				npc.combatLevel = 1;
				npc.actions = new String[] {null, "Attack", null, null, null};
npc.modelIds = new int[] {12674};
break;
			case 2705:
				npc.name = "Squirtle";
				npc.combatLevel = 1;
				npc.actions = new String[] {null, "Attack", null, null, null};
npc.modelIds = new int[] {12673};
break;
			case 2580:
				npc.modelIds = new int[] {8405,8407,8409,8410,8412};
				
				npc.standAnimation = 808;
				npc.walkingAnimation = 819;
			npc.scaleXY = 128;
			npc.scaleZ = 128;
				npc.additionalModels = NpcDefinition.forID(517).additionalModels;
				npc.oldschool = false;
					break;
			case 35887:
				npc.actions = new String[] {null, "Attack", null, null, null};
				break;
			case 37151:
				npc.overheadIcon = 0;
				break;
			case 37152:
				npc.overheadIcon = 1;
				break;
			case 37153:
				npc.overheadIcon = 2;
				break;
			case 32127: // Zulrah pet
			case 35907:
			case 35557:
			
				npc.actions = null;
			//	npc.scaleXY = 50;
			//	npc.scaleZ = 50;npc.size = 1;	npc.combatLevel = 0;
				break;
			case 200://arlo
				NpcDefinition.clone(npc, 31234);
				npc.modelIds = NpcDefinition.forID(31234).modelIds;
				npc.name = "Instance Master";
				npc.actions = new String[] {"View-instance-store", null, "View-scroll-store", null, null};
	//npc.modelIds = new int[] {8405,8407,8409,8410,8412};
				
			
			npc.scaleXY = 128;
			npc.scaleZ = 128;
			npc.combatLevel = 0;
				npc.additionalModels = NpcDefinition.forID(517).additionalModels;
				break;
			case 2451://arlo
				NpcDefinition.clone(npc, 37266);
				npc.modelIds = NpcDefinition.forID(37266).modelIds;
				npc.name = "Training crab";
				npc.actions = new String[] {null, "Attack", null, null, null};
				npc.oldschool = true;
	npc.rdc2 = 35118;
				
	break;
			case 117:
				npc.cloneFrom(33329);//5519
				npc.name = "Hill giant";
				npc.actions = new String[] {null, "Attack", null, null, null};
				npc.combatLevel = 90;
			
						npc.visibleOnMinimap = true;

				
				break;
			case 111:
				npc.cloneFrom(37878);//5519
				npc.name = "Ice giant";
				npc.actions = new String[] {null, "Attack", null, null, null};
				npc.combatLevel = 90;
			
						npc.visibleOnMinimap = true;
				break;
			case 253:
				npc.cloneFrom(37875);
				npc.name = "Black demon";
			
				npc.combatLevel = 159;
				npc.visibleOnMinimap = true;
				npc.actions = new String[] {null, "Attack", null, null, null};
				break;
			case 49:
				npc.cloneFrom(33133);
				npc.name = "Hellhound";
			npc.rdc2 = 2239;
				npc.combatLevel = 189;
				npc.visibleOnMinimap = true;
				npc.actions = new String[] {null, "Attack", null, null, null};
				break;
				////
			case 182:
				npc.cloneFrom(36607);
				break;
				
				//
				//
				case 246:
				npc.cloneFrom(35792);
				npc.name = "Evil Party Pete";//purple
				npc.originalColors = new int[] {8741, 9104, 25238,926,4626,-22464, 25238};
				npc.replacementColors = new int[] {0  ,0,0  ,0 ,0,0,0};
					npc.actions = new String[5];	
					npc.walkingAnimation = 818;
					npc.combatLevel = 113;
						npc.actions[1] = "Attack";
						break;
			case 247:
				npc.cloneFrom(35792);
				npc.name = "Party Pete";//white
				npc.originalColors = new int[] {8741, 9104, 25238,926};
				npc.replacementColors = new int[] {127  ,100,127  ,127 };
					npc.actions = new String[5];	
					npc.walkingAnimation = 818;
					npc.combatLevel = 113;
						npc.actions[1] = "Attack";
						break;
			case 252:
				npc.cloneFrom(35792);
				npc.name = "Party Pete";//green
				npc.originalColors = new int[] {8741, 9104, 25238,926};
				npc.replacementColors = new int[] {22464  ,100,22464  ,22464 };
					npc.actions = new String[5];	
					npc.walkingAnimation = 818;
					npc.combatLevel = 113;
						npc.actions[1] = "Attack";
						break;
			case 251:
				npc.cloneFrom(35792);
				npc.name = "Party Pete";//yellow
				npc.originalColors = new int[] {8741, 9104, 25238,926};
				npc.replacementColors = new int[] {11200 ,100,11200 ,11200};
					npc.actions = new String[5];	
					npc.walkingAnimation = 818;
					npc.combatLevel = 113;
						npc.actions[1] = "Attack";
						break;
			case 249:
				npc.cloneFrom(35792);
				npc.name = "Party Pete";//blue
				npc.originalColors = new int[] {8741, 9104, 25238,926};
				npc.replacementColors = new int[] {-21568 ,100,-21568 ,-21568 };
					npc.actions = new String[5];	
					npc.walkingAnimation = 818;
					npc.combatLevel = 113;
						npc.actions[1] = "Attack";
					
						break;
			case 250:
				npc.cloneFrom(35792);
				npc.name = "Party Pete";//red
				npc.originalColors = new int[] {8741, 9104, 25238,926};
				npc.replacementColors = new int[] {925 ,100,925 ,925 };
					npc.actions = new String[5];	
					npc.walkingAnimation = 818;
					npc.combatLevel = 113;
						npc.actions[1] = "Attack";
					
						break;
			case 248:
				npc.cloneFrom(35792);
				npc.name = "Party Pete";//purple
				npc.originalColors = new int[] {8741, 9104, 25238,926};
				npc.replacementColors = new int[] {-14400 ,100,-14400 ,-14400 };
					npc.actions = new String[5];	
					npc.walkingAnimation = 818;
					npc.combatLevel = 113;
						npc.actions[1] = "Attack";
						break;
			case 1888:
				npc.cloneFrom(37331);
				npc.name = "Demon Pete";
				npc.standAnimation = 818;
				npc.actions = new String[] {"Talk-to", null, null, null, null};
				break;
			case 13460:
				npc.cloneFrom(13456);
				npc.rdc2 = 80;
				npc.actions = new String[5];
				npc.actions[1] = "Attack";
				break;
			case 13461:
				npc.cloneFrom(13457);
				npc.rdc2 = 80;
				npc.actions = new String[5];
				npc.actions[1] = "Attack";
				break;
	
			case 11226:
				npc.cloneFrom(8284);//dark nex
				npc.name = "Forgotten Elemental";
				npc.rdc2 = 58185;//9322125 () 4322125
				npc.actions = new String[5];
				npc.actions[1] = "Attack";
				npc.combatLevel = 750;
				break;
			case 11227:
				npc.name = "Forgotten warrior";
				npc.standAnimation = 808;
				npc.walkingAnimation = 819;
				npc.actions = new String[5];
				npc.actions[1] = "Attack";
				npc.combatLevel = 350;
				break;
			case 11228:
				npc.name = "Celestial wizard";
				npc.standAnimation = 808;
				npc.walkingAnimation = 819;
				npc.actions = new String[5];
				npc.actions[1] = "Attack";
				npc.combatLevel = 350;
				break;
			case 9767:
				npc.standAnimation = 13058;
				npc.walkingAnimation = 13059;
				npc.actions = new String[5];
				npc.actions[1] = "Attack";
		break;
			case 10111:
				npc.standAnimation = 13058;
				npc.walkingAnimation = 13059;
				npc.actions = new String[5];
				npc.actions[1] = "Attack";
		break;
			case 10073:
				npc.standAnimation = 12998;
				npc.walkingAnimation = 12999;
				npc.actions = new String[5];
				npc.actions[1] = "Attack";
				break;
			case 11140:
				npc.standAnimation = 13672;
				npc.walkingAnimation = 13673;
				npc.actions = new String[5];
				npc.actions[1] = "Attack";
				npc.visibleOnMinimap = true;
				npc.combatLevel = 125;
				break;
			case 10136:
				
				npc.standAnimation = 14382;
				npc.walkingAnimation = 14379;
				npc.actions = new String[5];
				npc.actions[1] = "Attack";
				break;
			case 10137:
				npc.cloneFrom(10073);
				npc.name = "Extreme donator bulwark";
				npc.standAnimation = 12998;
				npc.walkingAnimation = 12999;
				npc.actions = new String[5];
				npc.actions[1] = "Attack";
				npc.rdc2 = 32523;
				npc.size = 2;
				npc.scaleXY = 85;
				npc.scaleZ = 85;
				npc.combatLevel = 126;
				break;
		
			case 10138:
				npc.cloneFrom(10073);
				npc.name = "Extreme donator bulwark";
				npc.standAnimation = 12998;
				npc.walkingAnimation = 12999;
				npc.actions = null;
				npc.rdc2 = 32523;
				npc.size = 2;
				npc.scaleXY = 30;
				npc.scaleZ = 30;
				npc.combatLevel = 0;
				break;
			case 11229:
				npc.cloneFrom(13447);
				npc.rdc2 = 788;
				npc.name = "Amascut nex";
				npc.combatLevel = 1250;
				npc.actions = new String[5];
				npc.actions[1] = "Attack";
				npc.scaleXY = 200;
				npc.scaleZ = 200;
				break;
			case 11230:
			
				npc.cloneFrom(51);
				npc.rdc2 = 32155;
				npc.name = "Fury dragon";
				npc.actions = new String[5];
				npc.actions[1] = "Attack";
				break;
			
		
		
			case 255:
		//	case 83:
				npc.cloneFrom(32030);
				npc.name = "Greater demon";
			//npc.rdc2 = 2239;
				npc.combatLevel = 130;
				npc.visibleOnMinimap = true;
				npc.actions = new String[] {null, "Attack", null, null, null};
			
				break;
			case 2359:
			
						npc.cloneFrom(35294);
						npc.name = "Elf warrior";
					
						npc.combatLevel = 120;
						npc.visibleOnMinimap = true;
						npc.actions = new String[] {null, "Attack", null, null, null};
					
						break;
			case 254:
				//	case 83:
						npc.cloneFrom(37866);
						npc.name = "Lesser demon";
					//npc.rdc2 = 2239;
						npc.combatLevel = 130;
						npc.visibleOnMinimap = true;
						npc.actions = new String[] {null, "Attack", null, null, null};
					
						break;
			case 110:
				npc.cloneFrom(37027);//5519
				npc.name = "Fire giant";
				npc.actions = new String[] {null, "Attack", null, null, null};
				npc.combatLevel = 90;
		//	npc.rdc2 = 7894;
						npc.visibleOnMinimap = true;
				
				break;
			case 221:
				npc.scaleXY = 200;
				npc.scaleZ = 200;
				break;
			case 112:
				npc.cloneFrom(37262);//5519
				npc.name = "Moss giant";
				npc.actions = new String[] {null, "Attack", null, null, null};
				npc.combatLevel = 90;
			
						npc.visibleOnMinimap = true;
				break;
			case 201://arlo
				npc.name = "Elixir";
				npc.actions[1] = "Attack";
				npc.combatLevel = 454;	npc.modelIds = new int[] {42273,42275,42277,42280,42284,42279,42282};
				
				npc.standAnimation = 20809;
				npc.walkingAnimation = 1146;
				npc.originalColors = new int[] {56};
				npc.replacementColors = new int[] {97};
			npc.scaleXY = 128;
			npc.scaleZ = 128;
				npc.additionalModels = NpcDefinition.forID(32875).additionalModels;
				break;
			case 32:
				npc.cloneFrom(31208);
				npc.name = "Guard";
				npc.combatLevel = 20;
				npc.actions = new String[] {null, null, "Pick-pocket", null, null};
				break;
			case 3321:
				npc.name = "Salvager";
				
				npc.actions = new String[] {"Trade-with", null, null, null, null};
				break;
			case 3324:
				npc.name = "Salvage points shop";
				
				npc.actions = new String[] {"View", null, null, null, null};
				break;
			case 26:
				npc.cloneFrom(33297);
				npc.name = "Knight";
				npc.combatLevel = 46;
				npc.actions = new String[] {"Pick-pocket1","Pick-pocket3", "Pick-pocket", "Pick-pocket7", "Pick-pocket4"};
				break;
			case 21:
				npc.cloneFrom(33295);
				npc.name = "Hero";
				npc.combatLevel = 69;
				npc.actions = new String[] {null, null, "Pick-pocket", null, null};
				break;
			case 20:
				npc.cloneFrom(31144);
				npc.name = "Paladin";
				npc.combatLevel = 96;
				npc.actions = new String[] {null, null, "Pick-pocket", null, null};
				break;
			case 561:
			case 31791:
				npc.cloneFrom(33921);
				npc.name = "Skilling store";
				npc.actions = new String[] {"View-general", null, "View-herblore", null, null};
				break;
			case 5032:
				npc.cloneFrom(36947);
				npc.name = "Farming & herblore store";
				npc.actions = new String[] {null, null, "View-Shop", null, null};
			//	npc.size = 4;
				break;
			case 10:
				npc.cloneFrom(33959);
				npc.name = "Island boy";
				npc.combatLevel = 0;
				
				npc.actions = new String[] {"Talk-to", null, null, null, null};
				break;
			case 11:
				npc.cloneFrom(34177);
				npc.name = "Monkey pet";
				npc.combatLevel = 0;
				npc.scaleXY = 100;
				npc.scaleZ = 100;
				npc.originalColors = new int[] {926};
				npc.replacementColors = new int[] {5931};
				npc.actions = new String[] {null, null, null, null, null};
				npc.visibleOnMinimap = false;
				break;
			case 941: //Green dragon
				npc.cloneFrom(30261);
			//	npc.originalColors = new int[] {2469, 912, 1938, 1814, 2588, 910};
			//	npc.replacementColors = new int[] {24341, 26502, 24341, 24341, 24341,24341};
				npc.scaleXY = 120;
				npc.scaleZ = 120;
				break;
			case 2458: //GREAT OLM
				npc.cloneFrom(510);
				npc.modelIds = new int[] { 70518 };
			//	npc.originalColors = new int[] {2469, 912, 1938, 1814, 2588, 910};
			//	npc.replacementColors = new int[] {24341, 26502, 24341, 24341, 24341,24341};
				npc.scaleXY = 120;
				npc.scaleZ = 120;
				break;
			case 515: //GREAT OLM
				npc.cloneFrom(550);
				npc.modelIds = new int[] { 70374 };
			//	npc.originalColors = new int[] {2469, 912, 1938, 1814, 2588, 910};
			//	npc.replacementColors = new int[] {24341, 26502, 24341, 24341, 24341,24341};
				npc.scaleXY = 120;
				npc.scaleZ = 120;
				break;
			case 55: //blue dragon
				npc.cloneFrom(30265);
			//	npc.originalColors = new int[] {2469, 912, 1938, 1814, 2588, 910};
			//	npc.replacementColors = new int[] {24341, 26502, 24341, 24341, 24341,24341};
				npc.scaleXY = 120;
				npc.scaleZ = 120;
				break;
			case 54: //black dragon
				npc.cloneFrom(30252);
			//	npc.originalColors = new int[] {2469, 912, 1938, 1814, 2588, 910};
			//	npc.replacementColors = new int[] {24341, 26502, 24341, 24341, 24341,24341};
				npc.scaleXY = 120;
				npc.scaleZ = 120;
				break;
			case 53	: //black dragon
				npc.cloneFrom(30247);
			//	npc.originalColors = new int[] {2469, 912, 1938, 1814, 2588, 910};
			//	npc.replacementColors = new int[] {24341, 26502, 24341, 24341, 24341,24341};
				npc.scaleXY = 120;
				npc.scaleZ = 120;
				break;
			case 1590: //bronze dragon
				npc.cloneFrom(30270);
				npc.name = "Bronze dragon";
			//	npc.originalColors = new int[] {2469, 912, 1938, 1814, 2588, 910};
			//	npc.replacementColors = new int[] {5652, 6795, 5652, 5652, 5652,5652};	
				npc.scaleXY = 130;
				npc.scaleZ = 130;
				break;
			case 4372: //bronze dragon
				npc.cloneFrom(11);
				npc.name = "Donator Monkey";
			
				npc.actions = new String[5];
				npc.actions[1] = "Attack";
				npc.combatLevel = 10;
				npc.scaleXY = 400;
				npc.scaleZ = 400;
				npc.visibleOnMinimap = true;
				npc.rdc2 = 295295;
				break;
			case 4373: //bronze dragon
				npc.cloneFrom(3052);
				npc.name = "Super Donator Phoenix";
			
				npc.actions = new String[5];
				npc.actions[1] = "Attack";
				npc.combatLevel = 50;
				npc.scaleXY = 120;
				npc.scaleZ = 120;
				npc.visibleOnMinimap = true;
				npc.rdc2 = 456555555;
				break;
			case 4371: //bronze dragon
				npc.cloneFrom(11);
				npc.name = "Donator Monkey";
			
				npc.actions = new String[] {null, null, null, null, null};
				npc.visibleOnMinimap = false;
				
				npc.rdc2 = 295295;
				break;
			case 1902: //bronze dragon
				npc.cloneFrom(30270);
				npc.name = "Regular donator dragon";
			
		npc.rdc2 = 325123;
				npc.scaleXY = 130;
				npc.scaleZ = 130;
				break;
			case 1903: //bronze dragon
				npc.cloneFrom(30270);
				npc.name = "Regular donator dragon";
			
		npc.rdc2 = 233451;
				npc.scaleXY = 130;
				npc.scaleZ = 130;
				break;
			case 1591: //Iron dragon
				npc.cloneFrom(37254);
				npc.name = "Iron dragon";
			//	npc.originalColors = new int[] {2469, 912, 1938, 1814, 2588, 910};
			//	npc.replacementColors = new int[] {20, 15, 20, 20, 20,20};	
				npc.scaleXY = 130;
				npc.scaleZ = 130;
				break;
			case 1592: //Steel dragon
				npc.cloneFrom(38086);
				npc.name = "Steel dragon";
			//	npc.originalColors = new int[] {2469, 912, 1938, 1814, 2588, 910};
			//	npc.replacementColors = new int[] {78, 50, 78, 78, 78,78};	
				npc.scaleXY = 130;
				npc.scaleZ = 130;
				break;
			case 5363: //Steel dragon
				npc.cloneFrom(38089);
				npc.name = "Mithril dragon";	
			npc.scaleXY = 130;
				npc.scaleZ = 130;
				break;
		
			case 5364: //Steel dragon
				npc.cloneFrom(38030);
				npc.name = "Adamant dragon";
				//npc.originalColors = new int[] { -27364, -27359, -27479, -22233, -27446, -27471};
				//npc.replacementColors = new int[] {78, 50, 78, 78, 78,78};	
				npc.scaleXY = 130;
				npc.scaleZ = 130;
				break;
			case 5365: //Steel dragon
				npc.cloneFrom(38027);
				npc.name = "Rune dragon";
				//npc.originalColors = new int[] { -27364, -27359, -27479, -22233, -27446, -27471};
				//npc.replacementColors = new int[] {78, 50, 78, 78, 78,78};	
				npc.scaleXY = 130;
				npc.scaleZ = 130;
				break;
			case 2784: //Brutal
				npc.cloneFrom(38081);
				npc.name = "Brutal green dragon";
			//	npc.originalColors = new int[] { -27364, -27359, -27479, -22233, -27446, -27471};
			//	npc.replacementColors = new int[] {78, 50, 78, 78, 78,78};	
				//npc.name = "Brutal green dragon";
				npc.scaleXY = 130;
				npc.scaleZ = 130;
				break;
				
			case 2785:
				npc.cloneFrom(38087);
				npc.name = "Brutal red dragon";
				npc.scaleXY = 130;
				npc.scaleZ = 130;
				break;
			case 2786:
				npc.cloneFrom(37273);
				npc.name = "Brutal blue dragon";
				npc.scaleXY = 130;
				npc.scaleZ = 130;
				break;
			case 2787:
				npc.cloneFrom(37275);
				npc.name = "Brutal black dragon";
				npc.scaleXY = 130;
				npc.scaleZ = 130;
				break;
			case 2788:
				npc.cloneFrom(35194);
				npc.originalColors = new int[] { 910, 912, 1938, 1814, 2588, 2469 };
				npc.replacementColors = new int[] {17705, 18320, 18196, 18072, 4267, 4275};
				break;//green
			case 2789:
				npc.cloneFrom(30137);break;//red
			case 2790:
				npc.cloneFrom(30241);break;//blue
			case 2791:
				npc.cloneFrom(31872);
				npc.originalColors = new int[] { 910, 912, 1938, 1814, 2588, 2469 };
				npc.replacementColors = new int[] { 8, 13, 7, 11, 4267, 4275  };	
				break;//black
			case 793:
				npc.cloneFrom(30815);
				npc.actions = new String[] {"Talk-to", null, null, null, null};
				break;
			case 1788:
				
				npc.cloneFrom(35194);
				npc.name = "Baby green dragon pet";
				npc.actions = null;
				npc.originalColors = new int[] { 910, 912, 1938, 1814, 2588, 2469 };
				npc.replacementColors = new int[] {17705, 18320, 18196, 18072, 4267, 4275};
				npc.scaleXY = 50;
				npc.scaleZ = 50;
				npc.size = 1;
				npc.combatLevel = 0;break;//green
			case 1789:
				npc.cloneFrom(30137);
				npc.name = "Baby red dragon pet";
				npc.actions = null;
				npc.combatLevel = 0;
				npc.scaleXY = 50;
				npc.scaleZ = 50;		npc.size = 1;break;//red
			case 36613:
				npc.combatLevel = 0;
				break;
			case 3504:
			case 33099:
			case 30497:
			case 35536:
			case 36640:
			case 35883:
	
				npc.actions = null;
				npc.scaleXY = 50;
				npc.scaleZ = 50;npc.size = 1;	npc.combatLevel = 0;
				break;
			case 1790:
				npc.cloneFrom(30241);npc.name = "Baby blue dragon pet";
				npc.actions = null;
				npc.scaleXY = 50;
				npc.scaleZ = 50;		npc.size = 1;	npc.combatLevel = 0;break;//blue
			case 1791:
				npc.cloneFrom(31872);
				npc.originalColors = new int[] { 910, 912, 1938, 1814, 2588, 2469 };
				npc.replacementColors = new int[] { 8, 13, 7, 11, 4267, 4275  };	
				npc.name = "Baby black dragon pet";
				npc.actions = null;
				npc.scaleXY = 50;
				npc.scaleZ = 50;		npc.size = 1;	npc.combatLevel = 0;break;//black
			case 1792:
				npc.cloneFrom(31872);
				npc.originalColors = new int[] { 910, 912, 1938, 1814, 2588, 2469 };
				npc.replacementColors = new int[] { 9128, 9128, 9128, 9128, 4267, 4275  };	
				npc.name = "Baby golden dragon pet";
				npc.actions = null;
				npc.scaleXY = 50;
				npc.scaleZ = 50;		npc.size = 1;	npc.combatLevel = 0;break;//black
			/*case 90://skeleton
				//	npc.cloneFrom(30070);
					npc.modelIds = new int[] { 3230 };
					npc.standAnimation = -1;
					npc.walkingAnimation = -1;
					//npc.oldschool = true;
					break;*/
				case 8162:	//zombie
					npc.cloneFrom(37486);
					npc.name = "Zombie";
					npc.actions = new String[] {null, "Attack", null, null, null};
					npc.combatLevel = 77;
					npc.visibleOnMinimap = true;

				
					break;
				case 90:	//zombie
					npc.cloneFrom(30082);
					npc.name = "Skeleton";
					npc.actions = new String[] {null, "Attack", null, null, null};
					npc.combatLevel = 77;
					npc.visibleOnMinimap = true;

				
					break;
				case 73:
					npc.modelIds = new int[] { 3231 };
					
					npc.standAnimation = 51;
					npc.walkingAnimation = 375;
					npc.originalColors = new int[] {34341};
					npc.replacementColors = new int[] {12821};
					break;
				case 74:
					npc.name = "Zombie";//teal
					npc.modelIds = new int[] { 3231 };			
					npc.standAnimation = 51;
					npc.walkingAnimation = 375;
					npc.originalColors = new int[] {27831};		
					npc.replacementColors = new int[] {926};
				
					break;
				case 75:
					npc.name = "Zombie";//mithril
					npc.modelIds = new int[] { 3231 };			
					npc.standAnimation = 51;
					npc.walkingAnimation = 375;
					npc.originalColors = new int[] {34341};		
					npc.replacementColors = new int[] {43297};
					
					break;
				case 76:
					npc.name = "Zombie";//dark gold
					npc.modelIds = new int[] { 3231 };			
					npc.standAnimation = 51;
					npc.walkingAnimation = 375;
					npc.originalColors = new int[] {34341};		
					npc.replacementColors = new int[] {6400};
				
					break;
				case 77:
					npc.name = "Zombie";//dark purple
					npc.modelIds = new int[] { 3231 };			
					npc.standAnimation = 51;
					npc.walkingAnimation = 375;
					npc.originalColors = new int[] {34341};		
					npc.replacementColors = new int[] {61093};
				
					break;
				
				case 4402:	//unicorn
					//	npc.cloneFrom(30026);
						npc.modelIds = new int[] { 3233 };
						
						npc.standAnimation = -1;
						npc.walkingAnimation = -1;
					//	npc.oldschool = true;
						break;
			case 552:
			case 31789:
				npc.cloneFrom(38688);
				npc.name = "Food & potion store";
				npc.actions = new String[] {"Trade", null, null, null, null};
				break;
			case 2538:
			case 31788:
				npc.name = "Pure store";
				npc.actions = new String[] {"View", null, null, null, null};
				break;
			case 550:
			case 36057:
				npc.name = "Range store";
				npc.actions = new String[] {"Trade", null, null, null, null};
				break;
			case 461:
			case 33247:
				npc.name = "Magic store";
				npc.actions = new String[] {"Trade", null, null, null, null};
				break;
			case 549:
			case 32875:
				npc.name = "Melee store";
				npc.actions = new String[] {"Trade", null, null, null, null};
				break;
			
			case 437:
			
				npc.cloneFrom(35919);
			
				npc.name = "Agility instructor";
				npc.actions = new String[] {"Talk-to", null, "Trade", null, null};
				break;


		//	case 13458: // Nex blood reaver
			//	npc.size = 2;
				//break;
			case 1597://turiel
				npc.cloneFrom(30401);
				npc.name = "Vannaka (<col=acd072>easy@yel@)";
				break;
			case 8275://dur
				npc.cloneFrom(30403);
				npc.name = "Duradel (<col=d0c572>med@yel@)";
				break;
			case 9085://dur
				npc.cloneFrom(30405);
				npc.name = "Kuradel (<col=d07972>hard@yel@)";
				break;
			case 7780://dur
				npc.cloneFrom(37110);
				npc.name = "Sumona (<col=9e72d0>boss@yel@)";
				npc.actions = new String[] {"Talk-to", null, "Assignment", "Trade", "Rewards"};
				break;
			case 37663:
				npc.name = "Krystilia (<col=7294d0>Wilderness@yel@)";
			break;
			case 180:
				npc.cloneFrom(30525);
				break;
			case 181:
				npc.cloneFrom(30520);
				break;
		
			
			case 2028://karil
				npc.cloneFrom(31675);
				break;
			case 2027://guthan
				npc.cloneFrom(31674);
				break;
			case 2025://ahrim
				npc.cloneFrom(31672);
				break;
			case 2026://dh
				npc.cloneFrom(31673);
				break;
			case 2030://verac
			npc.cloneFrom(31677);
				break;
			case 2029://torag
				npc.cloneFrom(31676);
					break;
			
			case 957://zombie
				npc.cloneFrom(30026);
				break;
			
			case 124://earth warrior
				npc.cloneFrom(32840);
				break;
			case 8085:
				npc.cloneFrom(38193);
				npc.actions = new String[] {"Talk-to", null, null, null, null};
				npc.name = "Loyalty titles";
				break;
			case 8284: // Balance elemental (magic)
				npc.actions = new String[5];
				npc.actions[1] = "Attack";
				npc.combatLevel = 454;
				break;

			case 6390: // Death office npc
				npc.cloneFrom(38608);
				
			npc.name = "Death";
		
			break;
			case 720:
				npc.name = "testing test";
				npc.modelIds = new int[] {42790,12724,43111};
				npc.standAnimation = 808;
				npc.walkingAnimation = 819;
				npc.originalColors = new int[] {17711,90,46,43,92,91,22437,21580,
						29795,20909,27748,25701,28719,1050,1059,47,61486,1049,1058,30766,40099,40107,37026,37034,8127,6078,9022,6973,969,970,971,20287,20289,20288,949,948,950};
				
				npc.replacementColors = new int[] {924,924,924,924,924,924,924,924
						,80,80,80,80,924,924,50,924,924,924,924,50,924,924,924,924,100,90,100,90,
						924,924,924,924,924,924,924,924,924};
				
				break;
			case 721:
				npc.name = "testing test";
				npc.modelIds = new int[] {42790,12724,43111};
				npc.standAnimation = 808;
				npc.walkingAnimation = 819;
				npc.originalColors = new int[] {17711,90,46,43,92,91,22437,21580,
						29795,20909,27748,25701,28719,1050,1059,47,61486,1049,1058,30766,40099,40107,37026,37034,8127,6078,9022,6973,969,970,971,20287,20289,20288,949,948,950};
				
				npc.replacementColors = new int[] {40645,40645,40645,40645,40645,40645,40645,40645
						,80,80,80,80,40645,40645,50,40645,40645,40645,40645,50,40645,40645,40645,40645,100,90,100,90,
						40645,40645,40645,40645,40645,40645,40645,40645,40645};
				
				break;
			case 722:
			//	int sup = 40645;
				npc.name = "testing test";
				npc.modelIds = new int[] {42790,12724,43111};
				npc.standAnimation = 808;
				npc.walkingAnimation = 819;
				npc.originalColors = new int[] {17711,90,46,43,92,91,22437,21580,
						29795,20909,27748,25701,28719,1050,1059,47,61486,1049,1058,30766,40099,40107,37026,37034,8127,6078,9022,6973,969,970,971,20287,20289,20288,949,948,950};
				
				npc.replacementColors = new int[] {24351,24351,24351,24351,24351,24351,24351,24351
						,80,80,80,80,24351,24351,50,24351,24351,24351,24351,50,24351,24351,24351,24351,100,90,100,90,
						24351,24351,24351,24351,24351,24351,24351,24351,24351};
				
				break;
			case 723:
				npc.name = "testing test";
				npc.modelIds = new int[] {42790,12724,43111};
				npc.standAnimation = 808;
				npc.walkingAnimation = 819;
				npc.originalColors = new int[] {17711,90,46,43,92,91,22437,21580,
						29795,20909,27748,25701,28719,1050,1059,47,61486,1049,1058,30766,40099,40107,37026,37034,8127,6078,9022,6973,969,970,971,20287,20289,20288,949,948,950};
				
				npc.replacementColors = new int[] {46768,46768,46768,46768,46768,46768,46768,46768
						,80,80,80,80,46768,46768,50,46768,46768,46768,46768,50,46768,46768,46768,46768,100,90,100,90,
						46768,46768,46768,46768,46768,46768,46768,46768,46768};
				
				break;
			case 724:
				npc.name = "testing test";
				npc.modelIds = new int[] {42790,12724,43111};
				npc.standAnimation = 808;
				npc.walkingAnimation = 819;
				npc.originalColors = new int[] {17711,90,46,43,92,91,22437,21580,
						29795,20909,27748,25701,28719,1050,1059,47,61486,1049,1058,30766,40099,40107,37026,37034,8127,6078,9022,6973,969,970,971,20287,20289,20288,949,948,950};
				
				npc.replacementColors = new int[] {53834,53834,53834,53834,53834,53834,53834,53834
						,80,80,80,80,53834,53834,50,53834,53834,53834,53834,50,53834,53834,53834,53834,100,90,100,90,
						53834,53834,53834,53834,53834,53834,53834,53834,53834};
				
				break;
			case 725:
				npc.name = "testing test";
				npc.modelIds = new int[] {42790,12724,43111};
				npc.standAnimation = 808;
				npc.walkingAnimation = 819;
				npc.originalColors = new int[] {17711,90,46,43,92,91,22437,21580,
						29795,20909,27748,25701,28719,1050,1059,47,61486,1049,1058,30766,40099,40107,37026,37034,8127,6078,9022,6973,969,970,971,20287,20289,20288,949,948,950};
				
				npc.replacementColors = new int[] {4926,4926,4926,4926,4926,4926,4926,4926
						,80,80,80,80,4926,4926,50,4926,4926,4926,4926,50,4926,4926,4926,4926,100,90,100,90,
						4926,4926,4926,4926,4926,4926,4926,4926,4926};
				
				break;
			case 4286:
				NpcDefinition.clone(npc, 34286);
				npc.name = "Sir Prestige";
				npc.combatLevel = 9000;
				npc.actions = new String[5];
				npc.actions = new String[] {"Prestige-Manager", null, "Prestige-Perks", "Prestige-Shop", null};
				break;
			case 788:
				NpcDefinition.clone(npc, 31878);
			
				npc.modelIds = NpcDefinition.forID(31878).modelIds;
				npc.actions = new String[5];
				npc.actions = new String[] {"Talk-to", null, "@cya@Prestige", "Rewards", null};
			
				npc.name = "Prestige master";
				npc.oldschool = true;
				break;
			case 726:
				npc.name = "testing test";
				npc.modelIds = new int[] {42790,12724,43111};
				npc.standAnimation = 808;
				npc.walkingAnimation = 819;
				npc.originalColors = new int[] {17711,90,46,43,92,91,22437,21580,
						29795,20909,27748,25701,28719,1050,1059,47,61486,1049,1058,30766,40099,40107,37026,37034,8127,6078,9022,6973,969,970,971,20287,20289,20288,949,948,950};
				
				npc.replacementColors = new int[] {10183,10183,10183,10183,10183,10183,10183,10183
						,80,80,80,80,10183,10183,50,10183,10183,10183,10183,50,10183,10183,10183,10183,100,90,100,90,
						10183,10183,10183,10183,10183,10183,10183,10183,10183};
				
				break;
			case 800:
				npc.name = "testing test";
				npc.modelIds = new int[] {42262};
				npc.standAnimation = 808;
				npc.walkingAnimation = 819;
				npc.scaleXY = 75;
				npc.scaleZ = 75;
				break;
			case 801:
				npc.name = "Blaziken";
				npc.modelIds = new int[] {42263};
				npc.standAnimation = 808;
				npc.walkingAnimation = 819;
				npc.scaleXY = 75;
				npc.scaleZ = 75;
				break;
			
			case 13000:
				npc.name = "Ganodermic Runt";
				npc.description = "Your adventure ends here.".getBytes();
				npc.modelIds = new int[] {13895};
				npc.standAnimation = 15475;
				npc.walkingAnimation = 15476;
				npc.actions = new String[5];
				npc.actions[1] = "Attack";
				npc.combatLevel = 90;
				break;
			case 13001:
				npc.name = "Ganodermic Beast";
				npc.description = "Your adventure ends here.".getBytes();
				npc.modelIds = new int[] {13888};
				npc.size = 3;
				npc.standAnimation = 15464;
				npc.walkingAnimation = 15465;
				npc.actions = new String[5];
				npc.actions[1] = "Attack";
				npc.combatLevel = 280;
				break;

			case 8842:
			case 8841:
			case 233:
			case 316:
			case 312:
			case 313:
			case 318:
				String[] actions = npc.actions.clone();
				String name = npc.name;
				int id = npc.id;
				NpcDefinition.clone(npc, 33317);
				npc.id = id;
				npc.modelIds = NpcDefinition.forID(33317).modelIds;
				npc.actions = actions;
				npc.name = name;
				npc.oldschool = true;

				if (npc.id == 318) {
					npc.actions = new String[] {"Net", null, "Lure", null, null};
				}
				break;
			case 2000:
				
			
			
				NpcDefinition.clone(npc, 50);
			
				npc.modelIds = NpcDefinition.forID(50).modelIds;
				npc.actions = null;
				npc.name = "Baby king black dragon";
				npc.size = 2;
				npc.scaleXY = 50;
				npc.scaleZ = 50;
				break;
			
			case 36593:
				npc.name = "Lava dragon";
				npc.actions = new String[] {null, "Attack", null, null, null};
				
				npc.size = 4;
				npc.scaleXY = 140;
				npc.scaleZ = 140;
				break;
		
			case 52:
				npc.cloneFrom(36593);
				npc.name = "Frost Dragon";
				npc.originalColors = new int[] {40,31,7,8,9,10,11,12,13,14,15,16,17,18,19,20,21,22,23,24,25};
			int frost = 127;
			npc.replacementColors = new int[] {1,1,frost,frost,frost,frost ,frost,frost,frost,frost,frost,frost,frost,frost,frost,frost,frost,frost,frost,frost,frost};
				
			break;
			case 51:
				npc.name = "Frost Dragon";
				npc.modelIds = new int[] {56767,55294};
				//npc.originalColors = new int[] {404,396,36146,36150,36026,36022,36023,37175,37167,37163,36029,37179,37171,36024,36025,35130,37312,37181,37177,37189,37185,37173,36007,36019,37193,36027,36035,36163,36151,37197,36010,36031,36015,36030,36011,36179,53390,53394};
				//npc.replacementColors = new int[] {15,1,10,15,5,10,15,5,10,15,5,10,15,5,10,15,5,10,15,5,10,15,5,10,15,5,10,15,5,10,15,5,10,5,10,15,5,10};
				break;
			case 510:
				npc.name = "Lava frost dragon";
				npc.actions = new String[] {null, "Attack", null, null, null};
				NpcDefinition.clone(npc, 50);
				npc.modelIds = new int[] {13899};
				npc.size = 2;
				npc.scaleXY = 100;
				npc.scaleZ = 100;
				break;
			case 430:
				npc.cloneFrom(37367);
				npc.name = "Account guardian";
				npc.visibleOnMinimap = true;
				npc.scaleZ = 140;
				npc.actions = new String[] {"Talk-to", null, null, null, null};
				break;
			case 37:
				npc.cloneFrom(34353);
				npc.name = "Daily tasks";
				npc.actions = new String[] {"Talk-to", null, null, null, null};
				break;
			case 796:
				npc.cloneFrom(35527);
				npc.name = "Achievement shop";
				npc.actions = new String[] {"Talk-to", null, null, null, null};
				break;
			case 2238:
				npc.cloneFrom(35449);
				npc.name = "Herbalist";
				npc.actions = new String[] {"Decant-potions", null, null, null, null};
				break;
			case 659:
				npc.cloneFrom(38020);//5519
			npc.name = "Vote shop";
			npc.actions = new String[] {"Trade", null, null, null, null};
				
			npc.standAnimation = -1;
				break;
			
			case 500:
				npc.cloneFrom(36607);
				npc.modelIds  = new int[] { 28285, 181, 249, 28286, 32063, 176, 32062 };
				npc.originalColors = new int[] {94, -22087, -22097, -22308, -22421, -22196,929,127};
				npc.replacementColors = new int[] {7114 , 7114 , 7114 , 7114 , 7114 , 7114 ,7114,7114};
				npc.oldschool = true;
			//	npc.osrs
				break;
			case 1625:
				npc.cloneFrom(30499);
				break;
			case 658:
				npc.cloneFrom(34066);
				npc.name = "Donator Shop";
				npc.actions = new String[] {"Talk-to", null, null, "Trade", null};
		
			
				break;
			case 30315:
				npc.cloneFrom(37943);
				npc.name = "Blood trader";
				
				npc.actions = new String[] {null, null, "Trade", "Toggle-streaks", "Skull"};
			
				break;
			case 530:
				npc.cloneFrom(33930);
				npc.name = "PvM guard";
				
				npc.actions = new String[] {null, null, "Trade", null, null};
			
			
				break;
			case 210:	
			
				npc.cloneFrom(31150);
				
				break;
			case 373:
				npc.name = "Nurse";
				npc.actions = new String[] {"Heal-me", null, null, null, null};
				break;
			case 340:
				npc.name = "Baby appa";
				npc.modelIds = new int[] {37050};
				npc.scaleXY = 25;
				npc.scaleZ = 25;
				npc.size = 1;
				npc.actions = null;
			//	npc.rdc2= 100;
				break;
			case 341:
				
				npc.name = "Spooky";
				npc.modelIds = new int[] {37051};
				npc.scaleXY = 72;
				npc.scaleZ = 72;
				npc.size =1;
				npc.actions = null;
				npc.rdc2 = 66351491;
				npc.standAnimation = 11813;
				npc.walkingAnimation = 6388;
				break;
			case 342:
				npc.name = "Blood spider";
				npc.modelIds = new int[] {37052};
				npc.scaleXY = 25;
				npc.scaleZ = 25;
				npc.actions = null;
				npc.size = 1;
				npc.rdc2 = 1039999;
				break;
			case 445:
				npc.name = "Faljo";
				
				npc.standAnimation = 808;
				npc.walkingAnimation = 819;
			
				npc.modelIds = new int[] {37054};
				npc.scaleXY = 60;
				npc.scaleZ = 60;
				npc.actions = null;
				break;
			case 344:
				npc.name = "Bebot";
				npc.modelIds = new int[] {37055};
				npc.scaleXY = 65;
				npc.scaleZ = 65;
				npc.actions = null;
				break;
			case 345:
				npc.name = "Dracula";
				npc.modelIds = new int[] {37056};
				npc.scaleXY = 80;
				npc.scaleZ = 80;
				npc.actions = null;
				break;
			case 346:
				npc.name = "Blox-goblin";
				npc.modelIds = new int[] {37057};
				npc.scaleXY = 35;
				npc.scaleZ = 35;
				npc.actions = null;
				break;
			case 347:
				npc.name = "Blox-skeleton";
				npc.modelIds = new int[] {37058};
				npc.scaleXY = 35;
				npc.scaleZ = 35;
				npc.actions = null;
				break;
			case 348:
				npc.name = "Blox-witch";
				npc.modelIds = new int[] {37059};
				npc.scaleXY = 35;
				npc.scaleZ = 35;
				npc.actions = null;
				break;
			case 349 :
				npc.name = "Blox-wizard";
				npc.modelIds = new int[] {37060};
				npc.scaleXY = 35;
				npc.scaleZ = 35;
				npc.actions = null;
				break;
			case 350 :
				npc.name = "Blox-zombie";
				npc.modelIds = new int[] {37061};
				npc.scaleXY = 35;
				npc.scaleZ = 35;
				npc.actions = null;
				break;
			case 351:
				npc.name = "Botcrab";
				npc.modelIds = new int[] {37062};
				npc.scaleXY = 65;
				npc.scaleZ = 65;
				npc.actions = null;
				break;
			case 352:
				npc.name = "Clown";
				npc.modelIds = new int[] {37063};
				npc.scaleXY = 24;
				npc.scaleZ = 24;
				npc.actions = null;
				break;
			case 353:
				npc.name = "Sunbird";
				npc.modelIds = new int[] {37064};
				npc.scaleXY = 18;
				npc.scaleZ = 18;
				npc.actions = null;
				break;
			case 354:
				npc.name = "Ooze";
				npc.modelIds = new int[] {37065};
				npc.scaleXY = 78;
				npc.scaleZ = 78;
				npc.actions = null;
				break;
			case 355:
				npc.name = "Fuzz";
				npc.modelIds = new int[] {37066};
				npc.scaleXY = 65;
				npc.scaleZ = 65;
				npc.actions = null;
				break;
			case 356:
				npc.name = "Viri";
				npc.modelIds = new int[] {37067};
				npc.scaleXY = 80;
				npc.scaleZ = 80;
				npc.actions = null;
				break;
			case 357:
				npc.name = "Apetron";
				npc.modelIds = new int[] {37068};
				npc.scaleXY = 55;
				npc.scaleZ = 55;
				npc.actions = null;
				break;
			case 358:
				npc.name = "Drillbot";
				npc.modelIds = new int[] {37069};
				npc.scaleXY = 70;
				npc.scaleZ = 70;
				npc.actions = null;
				break;
			case 359:
				npc.name = "Shiny";
				npc.modelIds = new int[] {37070};
				npc.scaleXY = 60;
				npc.scaleZ = 60;
				npc.actions = null;
				break;
			case 360:
				npc.name = "Cactus";
				npc.modelIds = new int[] {37071};
				npc.scaleXY = 80;
				npc.scaleZ = 80;
				npc.actions = null;
				break;
			case 361:
				npc.name = "Roger";
				npc.modelIds = new int[] {37072};
				npc.scaleXY = 80;
				npc.scaleZ = 80;
				npc.actions = null;
				break;
			case 362:
				npc.name = "Cyan";
				npc.modelIds = new int[] {37073};
				npc.scaleXY = 80;
				npc.scaleZ = 80;
				npc.actions = null;
				break;
			case 363:
				npc.name = "Dizzy";
				npc.modelIds = new int[] {37074};
				npc.scaleXY = 60;
				npc.scaleZ = 60;
				npc.actions = null;
				break;
			case 364:
				npc.name = "mush";
				npc.modelIds = new int[] {37075};
				npc.scaleXY = 85;
				npc.scaleZ = 85;
				npc.actions = null;
				break;
			case 365:
				npc.name = "Rage";
				npc.modelIds = new int[] {37076};
				npc.scaleXY = 15;
				npc.scaleZ = 15;
				npc.actions = null;
				
				break;
			case 366:
				npc.name = "happy";
				npc.modelIds = new int[] {37077};
				npc.scaleXY = 25;
				npc.scaleZ = 25;
				npc.actions = null;
				break;
			case 367:
				npc.name = "Hoot";
				npc.modelIds = new int[] {37078};
				npc.scaleXY = 60;
				npc.scaleZ = 60;
				npc.actions = null;
				break;
			case 368:
				npc.name = "Chic";
				npc.modelIds = new int[] {37079};
				npc.scaleXY = 60;
				npc.scaleZ = 60;
				npc.actions = null;
				break;
			case 369:
				npc.name = "Slayer dog";
				npc.modelIds = new int[] {37080};
				npc.scaleXY = 70;
				npc.scaleZ = 70;
				npc.actions = null;
				npc.combatLevel = 0;
				break;
			case 1960:
				npc.cloneFrom(566);
				npc.name = "Halloween Irksol";
				//npc.standAnimation = 1600;
				npc.combatLevel = 0;
				npc.actions = new String[] {"Talk-to", null, null, null, null};

				break;
			
			case 5002:
				npc.name= "Sanctum Frost Shark";
				npc.combatLevel = 1000;
				npc.scaleXY = 200;
				npc.scaleZ = 200;
				npc.size = 3;
				npc.actions = new String[] {null, "Attack", null, null, null};
				npc.visibleOnMinimap = true;
				npc.modelIds = new int[] {130212};
				break;
			case 3003:
				npc.name= "Marvin";
				npc.modelIds = new int[] {99350};
				break;
			case 3004:
				npc.name= "Bugs Bunny";
				npc.modelIds = new int[] {99351};
				break;	
			case 3005:
				npc.name= "Coyote";
				npc.modelIds = new int[] {99352};
				break;	
			case 3006:
				npc.name= "Daffy Duck";
				npc.modelIds = new int[] {99353};
				break;	
			case 3007:
				npc.name= "Slyvester";
				npc.modelIds = new int[] {99354};
				break;	
			case 3008:
				npc.name= "Tasmanian devil";
				npc.modelIds = new int[] {99355};
				break;	
			case 3009:
				npc.name= "Tweety bird";
				npc.modelIds = new int[] {99356};
				break;	
			case 2709:
				npc.name= "Yosemite Sam";
				npc.modelIds = new int[] {99357};
				break;	
			case 2710:
				npc.name= "Ice dragon";
				npc.modelIds = new int[] {100002};
				break;
			case 2711:
				npc.name= "Black dragon";
				npc.modelIds = new int[] {100003};
				break;	
			case 2712:
				npc.name= "heaven seal sasuke";
				npc.modelIds = new int[] {100004};
				break;	
			case 2713:
				npc.name= "rayquaza";
				npc.modelIds = new int[] {100005};
				break;	
			case 2714:
				npc.name= "gold dragon";
				npc.modelIds = new int[] {100006};
				break;	
			case 2715:
				npc.cloneFrom(33077);
				npc.name= "Frost Yveltal";
				npc.modelIds = new int[] {100008};
				npc.originalColors = new int[] {   688,831,810,31772,31786,
					    801,
					  };
				
				npc.replacementColors = new int[] { 38585,400,400,440,500,
						38585,
						};
				npc.oldschool = false;
			//
				break;	
			case 2716:
				npc.name = "Frosty Bane";
				npc.combatLevel = 239;
				npc.modelIds = new int[] {70979};
				npc.standAnimation = 808;
				npc.walkingAnimation = 819;
				npc.actions = new String[] {null, "Attack", null, null, null};
				npc.shadowModifier = 5000;
				npc.lightModifier = 25;
				npc.scaleXY = 50;
				npc.visibleOnMinimap = true;
				npc.scaleZ = 50;
				break;
			case 2717:
				npc.name = "Obsidian Reaver";//prot melee
				npc.combatLevel = 239-150;
				npc.modelIds = new int[] {100015};
				npc.standAnimation = 808;
				npc.walkingAnimation = 819;
				npc.actions = new String[] {null, "Attack", null, null, null};
				npc.shadowModifier = 5000;
				npc.lightModifier = 25;
				npc.overheadIcon = 0;
				npc.visibleOnMinimap = true;
				break;
			case 2718:
				npc.name = "Infernal Juggernaut";//prot magic
				npc.combatLevel = 239-125;
				npc.modelIds = new int[] {100014};
				npc.standAnimation = 808;
				npc.walkingAnimation = 819;
				npc.actions = new String[] {null, "Attack", null, null, null};
				npc.shadowModifier = 5000;
				npc.lightModifier = 25;
				npc.overheadIcon = 2;
				npc.visibleOnMinimap = true;
				break;
			case 2719:
				npc.name = "Champion Warframe";//prot ranged
				npc.combatLevel = 239+100;
				npc.modelIds = new int[] {100013};
				npc.standAnimation = 808;
				npc.walkingAnimation = 819;
				npc.actions = new String[] {null, "Attack", null, null, null};
				npc.shadowModifier = 5000;
				npc.lightModifier = 25;
				npc.overheadIcon = 1;	
				npc.visibleOnMinimap = true;
				break;
			case 2720:
				npc.name = "Verdant Protector";//prot melee
				npc.combatLevel = 239-75;
				npc.modelIds = new int[] {100012};
				npc.standAnimation = 808;
				npc.walkingAnimation = 819;
				npc.actions = new String[] {null, "Attack", null, null, null};
				npc.shadowModifier = 5000;
				npc.lightModifier = 25;
				npc.overheadIcon = 0;
				npc.visibleOnMinimap = true;
				break;
			case 2721:
				npc.name = "Arcane Enforcer";//prot ranged
				npc.combatLevel = 239-50;
				npc.modelIds = new int[] {100011};
				npc.standAnimation = 808;
				npc.walkingAnimation = 819;
				npc.actions = new String[] {null, "Attack", null, null, null};
				npc.shadowModifier = 5000;
				npc.lightModifier = 25;
				npc.visibleOnMinimap = true;
				npc.overheadIcon = 1;	
				break;
			case 2722:
				npc.name = "Frostcore Guardian";//prot magic
				npc.combatLevel = 239-25;
				npc.modelIds = new int[] {100010};
				npc.standAnimation = 808;
				npc.walkingAnimation = 819;
				npc.actions = new String[] {null, "Attack", null, null, null};
				npc.shadowModifier = 5000;
				npc.lightModifier = 25;
				npc.visibleOnMinimap = true;
				npc.overheadIcon = 2;
				break;
			case 2723:
				npc.name = "Rustborn Sentinel";//prot melee
				npc.combatLevel = 239-10;
				npc.modelIds = new int[] {100009};
				npc.standAnimation = 808;
				npc.walkingAnimation = 819;
				npc.actions = new String[] {null, "Attack", null, null, null};
				npc.shadowModifier = 5000;
				npc.lightModifier = 25;
				npc.overheadIcon = 0;
				npc.visibleOnMinimap = true;
				break;
			case 2725:
				npc.cloneFrom(38611);
				npc.name= "Super Shenron";
				npc.combatLevel = 987;
				npc.visibleOnMinimap = true;
				npc.modelIds = new int[] {12144};
				npc.oldschool= true;
				
			
				break;
			case 5000:
				npc.cloneFrom(35782);
				npc.name = "Easter Baby mole";
				//npc.standAnimation = 1600;
				npc.combatLevel = 99;
				npc.actions = new String[] {null, "Attack", null, null, null};
			//	npc.scaleZ = npc.scaleXY = 300;
				npc.visibleOnMinimap = true;
				npc.shadowModifier = 5000;
				npc.lightModifier = 25;
				
				npc.size = 1;
				npc.originalColors = new int[] {   5388,
					    5392,
					    5268,
					    5272,
					    5276,
					    4558};
				/*npc.replacementColors = new int[] { 317,
					    322,
					    326,
					    328,
					    332,
					    63706};*/
				npc.replacementColors = new int[] { 38585,
						38585,
						38585,
						38585,
						38585,
						38585};
				
				npc.rdc2 =848;
				break;
			case 5001:
				npc.cloneFrom(39118);
				npc.name = "Easter Bunny";
				//npc.standAnimation = 1600;
			npc.combatLevel = 0;
				npc.actions = new String[] {"Talk-to", null, null, null, null};
		npc.scaleZ = npc.scaleXY = 300;
			//	npc.visibleOnMinimap = true;
			//	npc.shadowModifier = 5000;
			//	npc.lightModifier = 25;
				
				npc.size = 1;
			
			
				break;
			case 829:
				npc.cloneFrom(36755);
				npc.name = "QUIZ MASTER";
				npc.actions = new String[] {"Talk-to", null, null, null, null};
				break;
			case 4766:
				npc.name = "Halloween dog";
				npc.standAnimation = 1600;
				npc.combatLevel = 0;
				npc.modelIds = new int[] {70714};
			break;
			case 951:
				npc.name = "chicken";
				///npc.rdc2 = 2924;
				break;
			case 370:
				npc.name = "Tiggy";
				npc.modelIds = new int[] {37081};
				npc.scaleXY = 36;
				npc.scaleZ = 36;
				npc.actions = null;
				npc.originalColors = new int[] {120,120,120,110,127,9,120,120,120};
				npc.replacementColors = new int[] {42752,-5208,-5219,93,127,9,-5452,-3779,-3665};
				
			//	npc.rdc2 = 3221;
				break;
			case 371:
				npc.name = "Lych";
				npc.modelIds = new int[] {37082};
				npc.scaleXY = 80;
				npc.scaleZ = 80;
				npc.actions = null;
				break;
			case 372:
				npc.name = "Dwarfs Rino";
				npc.modelIds = new int[] {37083};
				npc.scaleXY = 80;
				npc.scaleZ = 80;
				npc.actions = null;
				npc.combatLevel = 0;
				break;
			case 375:
				npc.name = "Pika";
				npc.modelIds = new int[] {70963};
				npc.scaleXY = 60;
				npc.scaleZ = 60;
				npc.actions = null;
				break;
			case 379:
				npc.name = "Poly";
				npc.modelIds = new int[] {70964};
				npc.standAnimation = 808;
				npc.walkingAnimation = 819;
				npc.scaleXY = 80;
				npc.scaleZ = 80;
				npc.actions = null;
				break;
			case 380:
				npc.name = "Poo";
				npc.modelIds = new int[] {70965};
				npc.standAnimation = 808;
				npc.walkingAnimation = 819;
				npc.scaleXY = 80;
				npc.scaleZ = 80;
				npc.actions = null;
				break;
		
			case 382:
				npc.name = "puffin";
				npc.modelIds = new int[] {70967};
				npc.standAnimation = 808;
				npc.walkingAnimation = 819;
				npc.scaleXY = 120;
				npc.scaleZ = 120;
				npc.actions = null;

				break;
			case 383:
				npc.name = "purp";
				npc.modelIds = new int[] {70968};
				npc.standAnimation = 808;
				npc.walkingAnimation = 819;
				npc.scaleXY = 80;
				npc.scaleZ = 80;
				npc.actions = null;

				break;
			case 384:
				
				npc.name = "Toad";
				npc.modelIds = new int[] {70969};
				npc.standAnimation = 808;
				npc.walkingAnimation = 819;
				npc.scaleXY = 40;
				npc.scaleZ = 40;
				npc.actions = null;

				break;
			case 385:
				npc.name = "skor";
				npc.actions = null;

				break;
			case 386:
				npc.name = "ribbit";
				npc.modelIds = new int[] {70970};
				npc.standAnimation = 808;
				npc.walkingAnimation = 819;
				npc.scaleXY = 40;
				npc.scaleZ = 40;
				npc.actions = null;

				break;
			case 387:
				npc.name = "skoll";
				npc.modelIds = new int[] {70971};
				npc.standAnimation = 808;
				npc.walkingAnimation = 819;
				npc.scaleXY = 75;
				npc.scaleZ = 75;
				npc.actions = null;
				break;
			case 388:
				npc.name = "skip";
				npc.modelIds = new int[] {70972};
				npc.standAnimation = 808;
				npc.walkingAnimation = 819;
				npc.scaleXY = 75;
				npc.scaleZ = 75;
				npc.actions = null;

				break;
			case 389:
				npc.name = "Law";
				npc.modelIds = new int[] {70514,70513,70512,70511,70510,70509};
				npc.standAnimation = 808;
				npc.walkingAnimation = 819;
				npc.scaleXY = 75;
			npc.scaleZ = 75;
				npc.actions = null;
			
				break;
			
			
			case 398:
				npc.name = "tusk";
				npc.modelIds = new int[] {70974};
				npc.standAnimation = 808;
				npc.walkingAnimation = 819;
				npc.scaleXY = 80;
				npc.scaleZ = 80;
				npc.actions = null;
				break;
			case 399:
				npc.name = "volt";
				npc.modelIds = new int[] {70975};
				npc.standAnimation = 808;
				npc.walkingAnimation = 819;
				npc.scaleXY = 80;
				npc.scaleZ = 80;
				npc.actions = null;
				break;
			case 406:
				npc.name = "phob";
				npc.modelIds = new int[] {70976};
				npc.standAnimation = 808;
				npc.walkingAnimation = 819;
				npc.scaleXY = 80;
				npc.scaleZ = 80;
				npc.actions = null;
				npc.rdc2 =28934;
				break;
			case 407:
				npc.name = "erak";
				npc.modelIds = new int[] {70977};
				npc.standAnimation = 808;
				npc.walkingAnimation = 819;
				npc.scaleXY = 60;
				npc.scaleZ = 60;
				npc.actions = null;
				break;
			case 408:
				npc.name = "bane";
				npc.modelIds = new int[] {70979};
				npc.standAnimation = 808;
				npc.walkingAnimation = 819;
				npc.scaleXY = 15;
				npc.scaleZ = 15;
				npc.actions = null;
				break;
			case 409:
				npc.name = "elf";
				npc.modelIds = new int[] {70978};
			
				npc.scaleXY = 20;
				npc.scaleZ = 20;
				npc.actions = null;
				npc.rdc2 = 10220;
				break;
			case 410:
				npc.name = "dogo";
				npc.modelIds = new int[] {70980	};		
				npc.scaleXY = 25;
				npc.scaleZ = 25;
				npc.actions = null;
				break;
			case 421:
				npc.name = "doon";
				npc.modelIds = new int[] {70981	};		
				npc.scaleXY = 35;
				npc.scaleZ = 35;
				npc.standAnimation = 808;
				npc.walkingAnimation = 819;
				npc.actions = null;
				break;
			case 422:
				npc.name = "zaros";
				npc.modelIds = new int[] {70982	};		
				npc.scaleXY = 80;
				npc.standAnimation = 808;
				npc.walkingAnimation = 819;
				npc.scaleZ = 80;
				npc.actions = null;
				break;
			case 485:
				npc.name = "Sovereign";
				npc.modelIds = new int[] {70983	};		
				npc.scaleXY = 35;
				npc.scaleZ = 35;
				npc.actions = null;
				npc.standAnimation = 808;
				npc.walkingAnimation = 819;
				break;
			case 444:
				npc.name = "sonar";
				npc.modelIds = new int[] {70984	};		
				npc.scaleXY = 35;
				npc.scaleZ = 35;
				npc.actions = null;
				npc.standAnimation = 808;
				npc.walkingAnimation = 819;
				break;
			case 433:
				npc.name = "jonar";
				npc.modelIds = new int[] {70985	};		
				npc.scaleXY = 35;
				npc.scaleZ = 35;
				npc.actions = null;
				npc.standAnimation = 808;
				npc.walkingAnimation = 819;
				break;
			case 434:
				npc.name = "tonar";
				npc.modelIds = new int[] {70986	};		
				npc.scaleXY = 40;
				npc.scaleZ = 40;
				npc.actions = null;
				npc.standAnimation = 808;
				npc.walkingAnimation = 819;
				break;
			case 435:
				npc.cloneFrom(38775);
				npc.scaleXY = 50;
				npc.scaleZ = 50;
				npc.size = 1;
				npc.actions = null;
				break;
			case 436:
				npc.name = "@blu@mew";
				npc.modelIds = new int[] {70988};
				npc.standAnimation = 808;
				npc.walkingAnimation = 819;
				npc.scaleXY = 70;
				npc.scaleZ = 70;
				npc.actions = null;
				npc.halfTurnAnimation = npc.walkingAnimation;
				npc.rotateAnticlockwiseAnimation = npc.walkingAnimation;
				npc.rotateClockwiseAnimation = npc.walkingAnimation;
				
			//	npc.rdc2= 2821860;
				npc.replacementColors = new int[] {56666, 127, 35535};
				npc.originalColors = new int[] {52133,-13403,10040};
				/*
				 * itemDef.originalModelColors = new int[] {1, 1, 1};
				itemDef.modifiedModelColors = new int[] {52133,-13403,10040};
			
				 */
				break;
			case 438:
				npc.name = "tiffy";
				npc.modelIds = new int[] {70989};
				npc.standAnimation = 808;
				npc.walkingAnimation = 819;
				npc.scaleXY = 80;
				npc.scaleZ = 80;	
				npc.actions = null;
				break;
			case 440:
				npc.name = "demo";
				npc.modelIds = new int[] {70990};
				npc.standAnimation = 808;
				npc.walkingAnimation = 819;
				npc.scaleXY = 70;
				npc.scaleZ = 70;
				npc.actions = null;
				break;
			case 442:
				npc.cloneFrom(40400);
				npc.name = "Guardian";
			//	npc.modelIds = new int[] {70991};
			////	npc.standAnimation = 808;
			//.walkingAnimation = 819;
				npc.combatLevel =0;
				npc.size = 1;
				npc.scaleXY = 35;
				
				npc.scaleZ = 35;
				npc.actions = null;
				npc.oldschool = true;
				break;
			case 5417:
				npc.combatLevel = 210;
				break;
			case 5418:
				npc.combatLevel = 90;
				break;
			case 6715:
				npc.combatLevel = 91;
				break;
			case 6716:
				npc.combatLevel = 128;
				break;
			case 6701:
				npc.combatLevel = 173;
				break;
			case 6725:
				npc.combatLevel = 224;
				break;
			case 6691:
				npc.size = 2;
				npc.combatLevel = 301;
				break;
			case 8710:
			case 8707:
			case 8706:
			case 8705:
				npc.name = "Musician";
				npc.actions = new String[] {"Listen-to", null, null, null, null};
				break;
			case 947:
				npc.name = "Grand Exchange clerk";
				break;
			case 9939:
				npc.combatLevel = 607;
				break;
			case 688:
				npc.name = "Archer";
				break;
			case 4540:
				npc.combatLevel = 299;
				break;
			case 3101:
				npc.scaleZ = npc.scaleXY = 80;
				npc.size = 1;
				npc.actions = new String[] {"Talk-to", null, "Start", "Rewards", null};
				break;
			case 6222:
				npc.name = "Kree'arra";
				npc.size = 5;
				npc.standAnimation = 6972;
				npc.walkingAnimation = 6973;
				npc.actions = new String[] {null, "Attack", null, null, null};
				npc.scaleZ = npc.scaleXY = 110;
				break;
			case 6203:
				npc.modelIds = new int[] {27768, 27773, 27764, 27765, 27770};
				npc.name = "K'ril Tsutsaroth";
				npc.size = 5;
				npc.standAnimation = 6943;
				npc.walkingAnimation = 6942;
				npc.actions = new String[] {null, "Attack", null, null, null};
				npc.scaleZ = npc.scaleXY = 110;
				break;
			case 1610:
			case 491:
			case 10216:
				npc.actions = new String[] {null, "Attack", null, null, null};
				break;
			case 3000:
				npc.actions = new String[]{null, "Attack", null, null, null};
				npc.name = "Yvetal";
				npc.modelIds = new int[] {42205};
				
				npc.combatLevel = 800;
				
			
				npc.actions = new String[] {null, "Attack", null, null, null};
			
			break;
			case 3001:
				npc.name = "Browser";
				npc.modelIds = new int[] {42215};
				break;
			case 3002:
				npc.name = "Piccolo";
				npc.modelIds = new int[] {37042};
				break;
				
			case 7969:
				npc.actions = new String[] {"Talk-to", null, "Trade", null, null};
				break;
			case 1382:
				npc.name = "Glacor";
				npc.modelIds = new int[] {58940};
				npc.size = 3;
				// npc.scaleZ = 475;
				npc.scaleXY = npc.scaleZ = 180;
				npc.standAnimation = 10869;
				npc.walkingAnimation = 10867;
				npc.actions = new String[] {null, "Attack", null, null, null};
				npc.combatLevel = 123;
				npc.visibleOnMinimap = true;
				npc.combatLevel = 188;
				break;
		/*
		 * case 1383: npc.name = "Unstable glacyte"; npc.modelIds = new
		 * int[]{58942}; npc.standAnimation = 10867; npc.walkingAnimation =
		 * 10901; npc.actions = new String[]{null, "Attack", null, null, null};
		 * npc.combatLevel = 101; npc.aBoolean87 = false; break; case 1384:
		 * npc.name = "Sapping glacyte"; npc.modelIds = new int[]{58939};
		 * npc.standAnimation = 10867; npc.walkingAnimation = 10901; npc.actions
		 * = new String[]{null, "Attack", null, null, null}; npc.combatLevel =
		 * 101; npc.aBoolean87 = true; break; case 1385: npc.name =
		 * "Enduring glacyte"; npc.modelIds = new int[]{58937};
		 * npc.standAnimation = 10867; npc.walkingAnimation = 10901; npc.actions
		 * = new String[]{null, "Attack", null, null, null}; npc.combatLevel =
		 * 101; npc.aBoolean87 = true; break;
		 */
			case 4249:
				npc.name = "Gambler";
				break;
			case 6970:
				npc.actions = new String[] {"Trade", null, "Exchange Shards", null, null};
				break;
			case 4657:
				npc.actions = new String[] {"Talk-to", null, "Claim Items", "Check Total", "Teleport"};
				break;
			case 605:
				npc.actions = new String[] {"Talk-to", null, "Vote Rewards", "Loyalty Titles", null};
				break;
			case 8591:
				npc.actions = new String[] {"Talk-to", null, "Trade", null, null};
				break;
		/*
		 * case 316: case 315: case 309: case 310: case 314: case 312: case 313:
		 * npc.scaleXY = 30; break;
		 */
			case 494:
				npc.cloneFrom(31618);
				break;
			case 4114:
				npc.cloneFrom(6994);
				npc.name = "Snow kalphite";
				npc.rdc2 = 224;
		
				break;
			case 4115:
				npc.cloneFrom(7329);
				npc.name = "Frozen abominable";
				npc.combatLevel = 100;
				npc.visibleOnMinimap = true;
				npc.actions = new String[] {null, "Attack", null, null, null};

				npc.rdc2 = 221237;
				break;
			case 4117:
				npc.name = "Balloon Animal";
				npc.cloneFrom(30370);
				//npc.modelIds = new int[] {16034};
				npc.combatLevel = 126;
				npc.size = 3;
				npc.actions = null;
				npc.scaleXY = 300;
				npc.scaleZ = 300;
		//		npc.rdc2 = 25922;
				npc.oldschool = true;
				npc.actions = new String[] {null, "Attack", null, null, null};

			//	npc.rdc2= 100;
				break;
			case 1552:
				npc.visibleOnMinimap = true;
				break;
			case 4116:
				npc.cloneFrom(7365);
				npc.name = "Sabertooth";
				//npc.rdc2 = 10;
				npc.combatLevel = 75;
				npc.visibleOnMinimap = true;
				npc.actions = new String[] {null, "Attack", null, null, null};

				break;
		
			case 804:
				npc.cloneFrom(37511);
				npc.name = "Tanner";
				npc.actions = new String[] {"Tan-hide", null, null, null, null};
				break;
			case 702:
				npc.cloneFrom(37519);
				break;
			case 703:
				npc.cloneFrom(38336);
				break;
		
			case 3789:
				npc.cloneFrom(35513);
				//npc.name = "Elite void knight"
				npc.actions = new String[] {"Exchange", null, null, null, null};
				break;
			case 3155:
			
				npc.cloneFrom(31324);
				npc.name = "Champion tutor";
				break;
			case 701:
				npc.cloneFrom(37690);
				break;
			case 844:
			
			//case 5112:
			case 802:
			//case 520:
			//case 32813:
			case 521:
		//	case 11226:
				npc.actions = new String[] {"Trade", null, null, null, null};
				break;
			case 5112:
				npc.cloneFrom(31503);
				break;
			case 520:
				npc.cloneFrom(32894);
				break;
			case 4278://b
				npc.cloneFrom(32450);
				break;
			case 4279:
				npc.cloneFrom(32451);
				break;
			case 4280:
				npc.cloneFrom(32452);
				break;
			case 4281:
				npc.cloneFrom(32453);
				break;
			case 4282:	
				npc.cloneFrom(32454);
				break;
			case 4283:
				npc.cloneFrom(32455);
				break;
			case 4284:
				npc.cloneFrom(32456);
				break;
			case 650:
				
				npc.cloneFrom(35083);
				npc.actions = new String[] {"Trade", null, null, null, null};
				npc.name = "Warrior's guild tutor";
				break;
			case 32813:
				npc.name = "General store";
				npc.actions = new String[] {"Trade", null, null, null, null};
				break;
			case 8022:
			case 8028:
				String color = npc.id == 8022 ? "Yellow" : "Green";
				npc.name = "" + color + " energy source";
				npc.actions = new String[] {"Siphon", null, null, null, null};
				break;
			case 8444:
				npc.actions = new String[5];
				npc.actions[0] = "Trade";
				break;
			
			case 2579:
				npc.name = "Max";
				npc.description = "One of Ruse's veterans.".getBytes();
				npc.combatLevel = 200;
				npc.actions = new String[5];
				npc.actions[0] = "Talk-to";
				npc.actions[2] = "Trade";
				npc.modelIds = new int[7];
				npc.modelIds[0] = 65289;
				npc.modelIds[1] = 62746;
				npc.modelIds[2] = 62743;
				npc.modelIds[3] = 65305;
				npc.modelIds[4] = 13319;
				npc.modelIds[5] = 27738;
				npc.modelIds[6] = 20147;
				npc.standAnimation = 808;
				npc.walkingAnimation = 819;
				npc.additionalModels = NpcDefinition.forID(517).additionalModels;
				break;
		//	case 6830: // USE
			//case 6841: // USE
			case 6796:
				npc.combatLevel = 60;
				npc.actions = new String[] {null, "Attack", null, null, null};

				npc.visibleOnMinimap = true;
				break;
			case 7331:
				npc.combatLevel = 70;
				npc.actions = new String[] {null, "Attack", null, null, null};

				npc.visibleOnMinimap = true;
				break;
			case 6831:
				npc.combatLevel = 80;
				npc.actions = new String[] {null, "Attack", null, null, null};

				npc.visibleOnMinimap = true;
				break;
			//case 7361:
			case 6847:
				npc.combatLevel = 101;
				npc.actions = new String[] {null, "Attack", null, null, null};

				npc.visibleOnMinimap = true;
				break;
			case 6872:
				npc.combatLevel = 74;
				npc.actions = new String[] {null, "Attack", null, null, null};

				npc.visibleOnMinimap = true;
				break;
			case 7353:
				npc.combatLevel = 87;
				npc.actions = new String[] {null, "Attack", null, null, null};

				npc.visibleOnMinimap = true;
				break;
				
			case 6835:
				npc.combatLevel = 93;
				npc.actions = new String[] {null, "Attack", null, null, null};

				npc.visibleOnMinimap = true;
				break;
			case 6845:
				npc.combatLevel = 99;
				npc.actions = new String[] {null, "Attack", null, null, null};

				npc.visibleOnMinimap = true;
				break;
			case 6808:
				npc.combatLevel = 101;
				npc.actions = new String[] {null, "Attack", null, null, null};

				npc.visibleOnMinimap = true;
				break;
		
			case 7370:
			case 7333:
			case 7351:
			//case 7367:
			case 6853:
				npc.combatLevel = 110;
				npc.actions = new String[] {null, "Attack", null, null, null};

				npc.visibleOnMinimap = true;
				break;
			case 6852:
				npc.combatLevel = 74;
				npc.actions = new String[] {null, "Attack", null, null, null};

				npc.visibleOnMinimap = true;
				break;
			case 6851:
				npc.combatLevel = 111;
				npc.actions = new String[] {null, "Attack", null, null, null};

				npc.visibleOnMinimap = true;
				break;
			case 6833:
				npc.combatLevel = 62;
				npc.actions = new String[] {null, "Attack", null, null, null};

				npc.visibleOnMinimap = true;
				break;
			case 6855:
				npc.combatLevel = 70;
				npc.actions = new String[] {null, "Attack", null, null, null};

				npc.visibleOnMinimap = true;
				break;
			case 7377:
				npc.combatLevel = 82;
				npc.actions = new String[] {null, "Attack", null, null, null};

				npc.visibleOnMinimap = true;
				break;
			case 6824:
				npc.combatLevel = 91;
				npc.actions = new String[] {null, "Attack", null, null, null};

				npc.visibleOnMinimap = true;
				break;
			case 6992:
				npc.combatLevel = 98;
				npc.actions = new String[] {null, "Attack", null, null, null};

				npc.visibleOnMinimap = true;
				break;
		//	case 6855:
			case 6857:
		
				npc.combatLevel = 128;
				npc.actions = new String[] {null, "Attack", null, null, null};

				npc.visibleOnMinimap = true;
				break;
			case 6859:
			case 6861:
			//case 6863:
		//	case 9481:
			case 6827:
			//case 6889:
			case 6813:
			case 6817:
			//case 7372:
			//case 6839:
			case 8575:
			case 7345:
			case 6799:
			case 7335:
			//case 7347:
			//case 6800: //USE
			//case 9488: // USE
			//case 6804: // USE
			//case 6822: // USE
			//case 6849: // USE
		//	case 7355: // USE
			//case 7357: // USE
			case 7359:
			case 7341:
			case 7329:
			//case 7339:
		//	case 7349: // USE
			case 7375:
			case 7343:
		//	case 6820: // USE
			case 6865:
			case 6809:
			//case 7363:
			case 7337: // USE
			case 7365:
			//case 6991: // USE
		//	case 6992:
			//case 6869:
			case 6818:
			case 6843:
			case 6823:
		//	case 7377:
			case 6887:
			case 6885:
			case 6883:
			case 6881:
			case 6879:
			case 6877:
			case 6875:
		//	case 6833:
		//	case 6851:
			case 5079:
			case 5080:
			//case 6824: // USE
				npc.actions = new String[] {null, null, null, null, null};
				break;
			
			case 6806: // thorny snail
			case 6807:
			case 6994: // spirit kalphite
			case 6995:
			case 6867: // bull ant
			case 6868:
			//case 6794: // spirit terrorbird
			case 6795:
			//case 6815: // war tortoise
			case 6816:
			case 6874:// pack yak
			//case 6873: // pack yak
			case 3594: // yak
			case 3590: // war tortoise
			case 3596: // terrorbird
				npc.combatLevel = 50;
				npc.visibleOnMinimap = true;
				npc.actions = new String[] {null, "Attack", null, null, null};

				break;
			case 548:
				npc.actions = new String[] {"Trade", null, null, null, null};
				break;
			case 3299:
				npc.cloneFrom(30732);
				npc.actions = new String[] {"Trade", null, null, null, null};
				break;
			case 1265:
			case 1267:
			case 8459:
				npc.visibleOnMinimap = true;
				break;
			case 961:
				npc.actions = new String[] {null, null, "Buy Consumables", "Restore Stats", null};
				npc.name = "Healer";
				break;
			case 705:
				npc.actions = new String[] {null, null, "Buy Armour", "Buy Weapons", "Buy Jewelries"};
				npc.name = "Warrior";
				break;
			case 1861:
				npc.actions = new String[] {null, null, "Buy Equipment", "Buy Ammunition", null};
				npc.name = "Archer";
				break;
			case 32108:
				npc.actions = new String[] {null, null, "View-skillcapes", null, null};
				break;
			case 2292:
				npc.actions = new String[] {"Trade", null, null, null, null};
				npc.name = "Merchant";
				break;
			case 2676:
				npc.actions = new String[] {"Makeover", null, null, null, null};
				break;
			case 1685:
				npc.name = "Pure";
				npc.actions = new String[] {"Trade", null, null, null, null};
				break;
			case 36616:
				npc.actions = null;
		
				break;
			case 3030:
				npc.name = "King black dragon";
				npc.actions = new String[5];
				npc.actions = null;
				npc.modelIds = new int[] {17414, 17415, 17429, 17422};
				npc.combatLevel = 276;
				npc.standAnimation = 90;
				npc.walkingAnimation = 4635;
				npc.actions = null;
				npc.scaleXY = 25;
				npc.scaleZ = 25;npc.size = 1;	npc.combatLevel = 0;
				
				npc.size = 3;
				break;
			case 1001:
				npc.name = "Vote Boss (Thanos)";
		
				npc.actions = new String[] {null, "Attack", null, null, null};
				npc.modelIds = new int[] {37047};
				npc.combatLevel = 276;
			
				npc.scaleZ = 200;
				npc.scaleXY = 200;
				npc.size = 3;
				break;
			case 35935:
				npc.visibleOnMinimap = true;
				break;
			case 1003:
				npc.name = "Global Boss (Lord Iban)";
				npc.actions = new String[] {null, "Attack", null, null, null};
				npc.modelIds = new int[] {70917};
				npc.combatLevel = 871;
				npc.walkingAnimation = 1836;
				npc.standAnimation = 808;
				break;
			case 300:
			//	npc.combatLevel = 1000;
				npc.cloneFrom(37540);
				npc.actions = new String[] {null, "Attack", null, null, null};
			npc.standAnimation = 7490;
			npc.walkingAnimation = 7477;
				break;
			case 86:
			
				npc.cloneFrom(39026);
				npc.name = "Giant rat";
				npc.rdc2 = 68598;
				npc.combatLevel = 10;
				npc.visibleOnMinimap = true;
				break;
			case 990:
				
			
				npc.name = "Doom demon";
				npc.modelIds = new int[] {131449};
				npc.combatLevel = 210;
				npc.visibleOnMinimap = true;
				npc.size = 6;
				npc.scaleXY = 75;
				npc.scaleZ = 75;
				npc.originalColors = new int[] {6, 47913, 64297, 16540};
				npc.replacementColors = new int[] {915, 127, 924, 21534};
				npc.actions = new String[] {null, "Attack", null, null, null};
				break;
			case 3646:
				
				npc.cloneFrom(34688);
				npc.name = "Angry unicorn";
				//npc.rdc2 = 6666;
				npc.combatLevel = 10;
				npc.visibleOnMinimap = true;
				break;
			case 2686:
				npc.cloneFrom(34691);
				npc.name = "Hobgoblin";
			//	npc.rdc2 = 96445;
				npc.combatLevel = 10;
				npc.visibleOnMinimap = true;
				npc.scaleXY = 200;
				npc.scaleZ = 200;
				npc.size = 2;
				break;
			case 128:
				
				npc.cloneFrom(32131);
				npc.name = "Giant snake";
				npc.rdc2 = 50;
				npc.actions = new String[] {null, "Attack", null, null, null};
				npc.combatLevel = 45;
				npc.visibleOnMinimap = true;
				
				break;
case 132:
				
				npc.cloneFrom(37212);
				npc.name = "Monkey";
			//	npc.rdc2 = 50;
				npc.actions = new String[] {null, "Attack", null, null, null};
				npc.combatLevel = 65;
				npc.visibleOnMinimap = true;
				npc.scaleXY = 200;
				npc.scaleZ = 200;
				break;
case 1880:
	
	npc.cloneFrom(31833);
	npc.name = "Desert bandit";
	npc.actions = new String[] {null, "Attack", null, null, null};
	npc.combatLevel = 77;
	npc.visibleOnMinimap = true;

	break;
case 18:
	npc.cloneFrom(33883);//5519
	npc.name = "Desert warrior";
	npc.actions = new String[] {null, "Attack", null, null, null};
	npc.combatLevel = 75;
	npc.visibleOnMinimap = true;

	
	break;	
case 140:
	npc.cloneFrom(33617);//5519
	npc.name = "Desert soulless";
	npc.actions = new String[] {null, "Attack", null, null, null};
	npc.combatLevel = 90;
	npc.walkingAnimation = 5543;
	//npc.rdc2 = 8585;
	npc.standAnimation = 5539;
			npc.visibleOnMinimap = true;

	
	break;
			case 59:
			
				npc.cloneFrom(39643);
				npc.name = "Giant spider";
				npc.actions = new String[] {null, "Attack", null, null, null};
				npc.combatLevel = 20;
				npc.visibleOnMinimap = true;
				//npc.rdc2 = 295295;
				break;
			case 5529:
				npc.cloneFrom(33601);
			npc.size = 2;
				npc.actions = new String[] {null, "Attack", null, null, null};
				npc.combatLevel = 30;
				npc.visibleOnMinimap = true;
				break;
			case 301:
			//	npc.combatLevel = 1000;
				npc.cloneFrom(37563);
				npc.actions = new String[] {null, "Attack", null, null, null};
				//npc.standAnimation = 7490;
				//npc.walkingAnimation = 7477;
				break;
			case 302:
				//npc.combatLevel = 1000;
				npc.cloneFrom(37584);
				npc.actions = new String[] {null, "Attack", null, null, null};
				//npc.standAnimation = 7490;
			//npc.walkingAnimation = 7477;
				break;
			case 303:
			//	npc.combatLevel = 1000;
				npc.cloneFrom(37527);
				npc.actions = new String[] {null, "Attack", null, null, null};
				npc.standAnimation = 7434;
			npc.walkingAnimation = 7436;
				break;
			case 304:
			//	npc.combatLevel = 1000;
				npc.cloneFrom(37530);
				npc.actions = new String[] {null, "Attack", null, null, null};
			npc.standAnimation = 7449;
			npc.walkingAnimation = 7461;
				break;
			case 305:
			//	npc.combatLevel = 1000;
				npc.cloneFrom(37566);
				npc.actions = new String[] {null, "Attack", null, null, null};
			npc.standAnimation = 7413;
			npc.walkingAnimation = 7985;
				break;
			case 306:
				//npc.combatLevel = 1000;
				npc.cloneFrom(38373);
				npc.actions = new String[] {null, "Attack", null, null, null};
			//npc.standAnimation = 7490;
			//npc.walkingAnimation = 7477;
				break;
			case 307://verik
				//npc.combatLevel = 1000;
				npc.cloneFrom(38360);
				npc.actions = new String[] {null, "Attack", null, null, null};
			//npc.standAnimation = 7490;
			//npc.walkingAnimation = 7477;
				break;
			case 400:
			//	npc.combatLevel = 1000;
				npc.cloneFrom(38354);
				npc.actions = new String[] {null, "Attack", null, null, null};
			//npc.standAnimation = 7490;
			//npc.walkingAnimation = 7477;
				break;
			case 401:
				//npc.combatLevel = 1000;
				npc.cloneFrom(38359);
				npc.actions = new String[] {null, "Attack", null, null, null};
			//npc.standAnimation = 7490;
			//npc.walkingAnimation = 7477;
				break;
			case 402:
				//npc.combatLevel = 1000;
				npc.cloneFrom(38388);
				npc.actions = new String[] {null, "Attack", null, null, null};
			//npc.standAnimation = 7490;
			//npc.walkingAnimation = 7477;
				break;
			case 403:
				//npc.combatLevel = 1000;
				npc.cloneFrom(38339);
				npc.actions = new String[] {null, "Attack", null, null, null};
			npc.standAnimation = 8058;
		npc.walkingAnimation = 8058;
				break;
		
			case 404:
				//npc.combatLevel = 1000;
				npc.cloneFrom(38337);
				npc.actions = new String[5];
				npc.actions = null;			//npc.standAnimation = 7490;
			//npc.walkingAnimation = 7477;
				break;
			case 3031:
				npc.name = "General graardor";
				npc.actions = new String[5];
				npc.actions = null;				npc.modelIds = new int[] {27785, 27789};
				npc.combatLevel = 624;
				npc.standAnimation = 7059;
				npc.walkingAnimation = 7058;
				npc.scaleZ = 25;
				npc.scaleXY = 25;
				npc.size = 1;
				npc.combatLevel = 0;
				break;

			case 3032:
				npc.name = "TzTok-Jad";
				npc.actions = new String[5];
				npc.actions = null;				npc.modelIds = new int[] {34131};
				npc.combatLevel = 702;
				npc.standAnimation = 9274;
				npc.walkingAnimation = 9273;
				npc.scaleZ = 20;
				npc.scaleXY = 20;
				npc.size = 1;
				break;

			case 3033:
				npc.name = "Chaos elemental";
				npc.actions = new String[5];
				npc.actions = null;				npc.modelIds = new int[] {11216};
				npc.combatLevel = 305;
				npc.standAnimation = 3144;
				npc.walkingAnimation = 3145;
				npc.scaleZ = 62;
				npc.scaleXY = 62;
				break;

			case 3034:
				npc.name = "Corporeal beast";
				npc.actions = new String[5];
				npc.actions = null;				npc.modelIds = new int[] {40955};
				npc.combatLevel = 785;
				npc.standAnimation = 10056;
				npc.walkingAnimation = 10055;
				npc.scaleZ = 20;
				npc.scaleXY = 20;
				npc.size = 1;
				break;

			case 3035:
				npc.name = "Kree'arra";
				npc.actions = new String[5];
				npc.actions = null;				npc.modelIds = new int[] {28003, 28004};
				npc.combatLevel = 580;
				npc.standAnimation = 6972;
				npc.walkingAnimation = 6973;
				npc.scaleZ = 20;
				npc.scaleXY = 20;
				npc.size = 1;
				npc.combatLevel = 0;
				break;

			case 3036:
				npc.name = "K'ril tsutsaroth";
				npc.actions = new String[5];
				npc.actions = null;				npc.modelIds = new int[] {27768, 27773, 27764, 27765, 27770};
				npc.combatLevel = 650;
				npc.standAnimation = 6943;
				npc.walkingAnimation = 6942;
				npc.scaleZ = 17;
				npc.scaleXY = 17;
				npc.size = 1;
				npc.combatLevel = 0;
				break;
			case 3037:
				npc.name = "Commander zilyana";
				npc.actions = new String[5];
				npc.actions = null;				npc.modelIds = new int[] {28057, 28071, 28078, 28056};
				npc.combatLevel = 596;
				npc.standAnimation = 6963;
				npc.walkingAnimation = 6962;
				npc.scaleZ = 50;
				npc.scaleXY = 50;
				npc.size = 1;
				break;
			case 3038:
				npc.name = "Dagannoth supreme";
				npc.actions = new String[5];
				npc.actions = null;				npc.modelIds = new int[] {9941, 9943};
				npc.combatLevel = 303;
				npc.standAnimation = 2850;
				npc.walkingAnimation = 2849;
				npc.scaleZ = 50;
				npc.scaleXY = 50;
				npc.size = 1;
				npc.combatLevel = 0;
				break;

			case 3039:
				npc.name = "Dagannoth prime"; // 9940, 9943, 9942
				npc.actions = new String[5];
				npc.actions = null;				npc.modelIds = new int[] {9940, 9943, 9942};
				npc.originalColors = new int[] {11930, 27144, 16536, 16540};
				npc.replacementColors = new int[] {5931, 1688, 21530, 21534};
				npc.combatLevel = 303;
				npc.standAnimation = 2850;
				npc.walkingAnimation = 2849;
				npc.scaleZ = 50;
				npc.scaleXY = 50;
				npc.size = 1;
				npc.combatLevel = 0;
				break;

			case 3040:
				npc.name = "Dagannoth rex";
				npc.actions = new String[5];
				npc.actions = null;				npc.modelIds = new int[] {9941};
				npc.originalColors = new int[] {16536, 16540, 27144, 2477};
				npc.replacementColors = new int[] {7322, 7326, 10403, 2595};
				npc.combatLevel = 303;
				npc.standAnimation = 2850;
				npc.walkingAnimation = 2849;
				npc.scaleZ = 50;
				npc.scaleXY = 50;
				npc.size = 1;
				npc.combatLevel = 0;
				break;
			case 3047:
				NpcDefinition npcDef21 = NpcDefinition.forID(51);
				npc.modelIds = npcDef21.modelIds;
				npc.name = npcDef21.name;
				npc.combatLevel = npcDef21.combatLevel;
				npc.standAnimation = npcDef21.standAnimation;
				npc.walkingAnimation = npcDef21.walkingAnimation;
				npc.halfTurnAnimation = npcDef21.halfTurnAnimation;
				npc.rotateAnticlockwiseAnimation = npcDef21.rotateAnticlockwiseAnimation;
				npc.rotateClockwiseAnimation = npcDef21.rotateClockwiseAnimation;
				npc.id = npcDef21.id;
				npc.anInt79 = npcDef21.anInt79;
				npc.modelIds = new int[] {56767, 55294};
				npc.actions = new String[5];
				npc.actions = null;				
				npc.scaleZ = 38;
				npc.scaleXY = 38;
				npc.size = 1;
				npc.combatLevel = 0;
				break;

			case 3048:
				NpcDefinition.clone(npc, 8349);
				npc.modelIds = NpcDefinition.forID(8349).modelIds;
			npc.name = "Tormented demon";
			npc.combatLevel = 0;
			npc.overheadIcon = 0;
			//	npc.actions = new String[5];
				npc.actions = null;				
				npc.scaleZ = 30;
				npc.scaleXY = 30;
				npc.size = 1;
				npc.combatLevel = 0;
				break;
			case 3050:
				npc.modelIds = new int[] {24602, 24605, 24606};
				npc.name = "Kalphite queen";
			//	npc.actions = new String[5];
				npc.actions = null;				npc.combatLevel = 333;
				npc.standAnimation = 6236;
				npc.walkingAnimation = 6236;
				npc.scaleZ = 30;
				npc.scaleXY = 30;
				npc.size = 1;
				npc.combatLevel = 0;
				break;
			case 3051:
				npc.modelIds = new int[] {46141};
				npc.name = "Slash bash";
			//	npc.actions = new String[5];
				npc.actions = null;				npc.combatLevel = 111;
				npc.standAnimation = 11460;
				npc.walkingAnimation = 11461;
				npc.scaleZ = 30;
				npc.scaleXY = 30;
				npc.size = 1;
				npc.combatLevel = 0;
				break;
			case 3052:
				npc.modelIds = new int[] {45412};
				npc.name = "Phoenix";
			//	npc.actions = new String[5];
				npc.actions = null;				npc.combatLevel = 235;
				npc.standAnimation = 11074;
				npc.walkingAnimation = 11075;
				npc.scaleZ = 30;
				npc.scaleXY = 30;
				npc.size = 1;
				npc.combatLevel = 0;
				break;
			case 516:
				npc.modelIds = new int[] {45412};
				npc.name = "Super Donator Phoenix";
			//	npc.actions = new String[5];
				npc.actions = null;				npc.combatLevel = 0;
				npc.standAnimation = 11074;
				npc.walkingAnimation = 11075;
				npc.visibleOnMinimap = false;
				npc.scaleZ = 30;
				npc.scaleXY = 30;
				npc.size = 1;
				npc.combatLevel = 0;
				npc.rdc2 = 456555555;
				break;
			case 3053:
				npc.modelIds = new int[] {46058, 46057};
				npc.name = "Bandos avatar";
				npc.actions = null;
				npc.combatLevel = 299;
				npc.standAnimation = 11242;
				npc.walkingAnimation = 11255;
				npc.scaleZ = 30;
				npc.scaleXY = 30;
				npc.size = 1;
				npc.combatLevel = 0;
				break;
			case 3054:
				npc.modelIds = new int[] {62717};
				npc.name = "Nex";
				npc.actions = null;
				npc.combatLevel = 565;
				npc.standAnimation = 6320;
				npc.walkingAnimation = 6319;
				npc.scaleZ = 45;
				npc.scaleXY = 45;
				npc.size = 1;
				npc.combatLevel = 0;
				break;
			case 3055:
				npc.modelIds = new int[] {51852, 51853};
				npc.name = "Jungle strykewyrm";
				npc.actions = null;
				npc.combatLevel = 110;
				npc.standAnimation = 12790;
				npc.walkingAnimation = 12790;
				npc.scaleZ = 40;
				npc.scaleXY = 40;
				npc.size = 1;
				npc.combatLevel = 0;
				break;
			case 3056:
				npc.modelIds = new int[] {51848, 51850};
				npc.name = "Desert strykewyrm";
				npc.actions = null;
				npc.combatLevel = 130;
				npc.standAnimation = 12790;
				npc.walkingAnimation = 12790;
				npc.scaleZ = 40;
				npc.scaleXY = 40;
				npc.size = 1;
				npc.combatLevel = 0;
				break;
			case 3057:
				npc.modelIds = new int[] {51847, 51849};
				npc.name = "Ice strykewyrm";
				npc.actions = null;
				npc.combatLevel = 210;
				npc.standAnimation = 12790;
				npc.walkingAnimation = 12790;
				npc.scaleZ = 40;
				npc.scaleXY = 40;
				npc.size = 1;
				npc.combatLevel = 0;
				break;
			case 3058:
				npc.modelIds = new int[] {49142, 49144};
				npc.name = "Green dragon";
				npc.actions = null;
				npc.combatLevel = 79;
				npc.standAnimation = 12248;
				npc.walkingAnimation = 12246;
				npc.scaleZ = 40;
				npc.scaleXY = 40;
				npc.size = 1;
				npc.combatLevel = 0;
				break;
			case 3059:
				npc.modelIds = new int[] {57937};
				npc.name = "Baby blue dragon";
				npc.actions = null;
				npc.combatLevel = 48;
				npc.standAnimation = 14267;
				npc.walkingAnimation = 14268;
				npc.scaleZ = 75;
				npc.scaleXY = 75;
				npc.size = 1;
				npc.combatLevel = 0;
				break;
			case 3060:
				npc.modelIds = new int[] {49137, 49144};
				npc.name = "Blue dragon";
				npc.actions = null;
				npc.combatLevel = 111;
				npc.standAnimation = 12248;
				npc.walkingAnimation = 12246;
				npc.scaleZ = 35;
				npc.scaleXY = 35;
				npc.size = 1;
				npc.combatLevel = 0;
				break;
			case 3061:
				npc.modelIds = new int[] {14294, 49144};
				npc.name = "Black dragon";
				npc.actions = null;
				npc.combatLevel = 227;
				npc.standAnimation = 12248;
				npc.walkingAnimation = 12246;
				npc.scaleZ = 35;
				npc.scaleXY = 35;
				npc.size = 1;
				npc.combatLevel = 0;
				break;
			case 600:
				npc.cloneFrom(38444);
				break;
			case 601:
				npc.cloneFrom(38448);
				break;
			case 602:
				npc.cloneFrom(38410);
				break;
			case 603:
				npc.cloneFrom(38474);

				npc.actions = null;
			
				break;
			case 604:
				npc.cloneFrom(38424);
				break;
			case 606:
				npc.cloneFrom(38431);
				break;
			case 6825:
			//	npc.name = "Fowl";
				npc.visibleOnMinimap = true;
				npc.combatLevel = 5;
				npc.actions = new String[] {null, "Attack", null, null, null};
				break;
			case 9481:
			//	npc.name = "Serpent";
				npc.visibleOnMinimap = true;
				npc.combatLevel = 10;
				npc.actions = new String[] {null, "Attack", null, null, null};
				break;
			case 6841:
			//	npc.name = "Widow";
				npc.visibleOnMinimap = true;
			//	npc.scaleXY = 200;
				//npc.scaleZ = 200;
				npc.combatLevel = 30;	//npc 6825
				npc.actions = new String[] {null, "Attack", null, null, null};
			//	npc.replacementColors = new int[] {20, 20, 20, 20, 20, 20, 20, 20, 20, 20, 20, 20, 20};
				//npc.originalColors = new int[] {65451, 933, 926, 3889, 1957, 4015, 2888, 685, 945, 929, 710, 565, 6088};
				break;
				
			case 7372:
				npc.name = "Hopper";
				npc.combatLevel = 15;	
				npc.visibleOnMinimap = true;//npc 6825
				npc.actions = new String[] {null, "Attack", null, null, null};
				npc.replacementColors = new int[] {40, 40, 40, 40, 40, 40, 40};
				npc.originalColors = new int[] {8637, 8631, 8646, 8650, 8654, 8658, 10401};
				break;
			case 6830:
				npc.name = "Wolf";
				npc.combatLevel = 20;
				npc.visibleOnMinimap = true;
				npc.actions = new String[] {null, "Attack", null, null, null};
				npc.scaleXY = 120;
				npc.scaleZ = 120;
			//	npc.replacementColors = new int[] {40, 40, 40, 40, 40, 40, 40};
				//npc.originalColors = new int[] {38094, 38102, 43067, 9152, 43113, 43109, 8421};
				break;
			case 2820:
				NpcDefinition.clone(npc, 6260);
				npc.modelIds = NpcDefinition.forID(6260).modelIds;
			
				npc.shadowModifier = 125;
				npc.lightModifier = 125;
				npc.name = "General Graardor (or)";
				npc.actions = new String[] {null, "Attack", null, null, null};
				//npc.oldschool = true;
				break;
			case 2821:
				NpcDefinition.clone(npc, 6203);
				npc.modelIds = NpcDefinition.forID(6203).modelIds;
				npc.shadowModifier = 125;
				npc.lightModifier = 125;
			//	npc.rdc2 = 245955;
				npc.name = "K'ril Tsutsuroth (or)";
				npc.actions = new String[] {null, "Attack", null, null, null};
				
				break;
			case 2822:
				NpcDefinition.clone(npc, 6247);
				npc.modelIds = NpcDefinition.forID(6247).modelIds;
				npc.shadowModifier = 125;
				npc.lightModifier = 125;
			//	npc.rdc2 = 14581;
				npc.name = "Commander Zilyana (or)";
				npc.actions = new String[] {null, "Attack", null, null, null};
				break;
			case 2823:
				NpcDefinition.clone(npc, 6222);
				npc.modelIds = NpcDefinition.forID(6222).modelIds;
				npc.shadowModifier = 125;
				npc.lightModifier = 125;
				//npc.rdc2 = 43567;
				npc.name = "Kree'arra (or)";
				npc.actions = new String[] {null, "Attack", null, null, null};
				break;
				
				//
			case 2830:
				NpcDefinition.clone(npc, 30800);
				npc.modelIds = NpcDefinition.forID(30800).modelIds;
			
				npc.name = "Locust rider (DT)";
				npc.oldschool = true;
				npc.combatLevel = 126;
				npc.actions = new String[] {null, "Attack", null, null, null};
				break;
			case 2831:
				NpcDefinition.clone(npc, 34797);
			npc.modelIds = NpcDefinition.forID(34797).modelIds;
				//npc.shadowModifier = 25;
			//	npc.lightModifier = 25;
			npc.scaleXY = 230;
			npc.scaleZ = 230;
		//	npc.rdc2 = 545911;
			npc.size = 5;
				npc.oldschool = true;
				npc.name = "Slug Prince (DT)";
				npc.actions = new String[] {null, "Attack", null, null, null};
				break;
			case 2832:
				NpcDefinition.clone(npc, 35840);
				npc.modelIds = NpcDefinition.forID(35840).modelIds;
				npc.oldschool = true;
				npc.scaleXY = 200;
				npc.scaleZ = 200;
				npc.combatLevel = 127;
				npc.name = "Salvager (TD)";
				npc.actions = new String[] {null, "Attack", null, null, null};
				break;
			case 2833:
				NpcDefinition.clone(npc, 35567);
				npc.modelIds = NpcDefinition.forID(35567).modelIds;
				npc.oldschool = true;
				npc.scaleXY = 200;
				npc.scaleZ = 200;
		//	npc.rdc2 = 545911;
				npc.name = "Death Impersonator (TD)";
				npc.combatLevel = 127;
				npc.actions = new String[] {null, "Attack", null, null, null};
				break;
				//
			case 2824:
				NpcDefinition.clone(npc, 2881);
				npc.modelIds = NpcDefinition.forID(2881).modelIds;
				npc.shadowModifier = 5000;
				npc.lightModifier = 50;
				npc.rdc2 = 34356;
				npc.name = "Enraged Dagganoth";
				npc.actions = new String[] {null, "Attack", null, null, null};
				break;
			case 2825:
				NpcDefinition.clone(npc, 2882);
				npc.modelIds = NpcDefinition.forID(2882).modelIds;
				npc.shadowModifier = 5000;
				npc.lightModifier = 50;
				npc.rdc2 = 9453;
				npc.name = "Enraged Dagganoth";
				npc.actions = new String[] {null, "Attack", null, null, null};
				break;
			case 2826:
				NpcDefinition.clone(npc, 2883);
				npc.modelIds = NpcDefinition.forID(2883).modelIds;
				npc.shadowModifier = 5000;
				npc.lightModifier = 50;
				npc.rdc2 = 23435;
				npc.name = "Enraged Dagganoth";
				npc.actions = new String[] {null, "Attack", null, null, null};
				break;
			case 2827:
				NpcDefinition.clone(npc, 7134);
				npc.modelIds = NpcDefinition.forID(7134).modelIds;
				npc.shadowModifier = 125;
				npc.lightModifier = 125;
			//	npc.rdc2 = 23435;
				npc.name = "Bork (or)";
				npc.actions = new String[] {null, "Attack", null, null, null};
				break;
			case 1023:
				npc.modelIds = new int[] {70831};
				break;
			case 2828:
				NpcDefinition.clone(npc, 1158);
				npc.modelIds = NpcDefinition.forID(1158).modelIds;
				npc.shadowModifier = 5000;
				npc.lightModifier = 50;
				npc.rdc2 = 454545;
				npc.name = "Enraged Kalphite Queen";
				npc.actions = new String[] {null, "Attack", null, null, null};
				break;
			case 2829:
				NpcDefinition.clone(npc, 1160);
				npc.modelIds = NpcDefinition.forID(1160).modelIds;
				npc.shadowModifier = 5000;
				npc.lightModifier = 50;
				npc.rdc2 = 23435;
				npc.name = "Enraged Kalphite Queen";
				npc.actions = new String[] {null, "Attack", null, null, null};
				break;
			case 2851:
				NpcDefinition.clone(npc, 1382);
				npc.modelIds = NpcDefinition.forID(1382).modelIds;
				npc.shadowModifier = 5000;
				npc.lightModifier = 50;
				npc.rdc2 = 5743;
				npc.name = "Enraged Glacior";
				npc.actions = new String[] {null, "Attack", null, null, null};
				break;
			case 2852:
				NpcDefinition.clone(npc, 8133);
				npc.modelIds = NpcDefinition.forID(8133).modelIds;
				npc.shadowModifier = 5000;
				npc.lightModifier = 50;
				npc.rdc2 = 324234;
				npc.name = "Enraged corporeal beast";
				npc.actions = new String[] {null, "Attack", null, null, null};
				break;
			case 2853:
				NpcDefinition.clone(npc, 13447);
				npc.modelIds = new int[] {70381};
				npc.shadowModifier = 5000;
				npc.lightModifier = 50;
				//npc.rdc2 = 22423;
				npc.name = "Enraged Nex";
				npc.standAnimation = 020;
				npc.actions = new String[] {null, "Attack", null, null, null};
				break;
			case 2854:
				NpcDefinition.clone(npc, 50);
				npc.modelIds = NpcDefinition.forID(50).modelIds;
				npc.shadowModifier = 5000;
				npc.lightModifier = 50;
				npc.rdc2 = 4512212;
				npc.name = "Enraged King black dragon";
				npc.actions = new String[] {null, "Attack", null, null, null};
				break;
			case 2855:
				NpcDefinition.clone(npc, 8349);
				npc.modelIds = NpcDefinition.forID(8349).modelIds;
				npc.shadowModifier = 5000;
				npc.lightModifier = 50;
				npc.rdc2 = 234123;
				npc.name = "Enraged Tormented demon";
				npc.actions = new String[] {null, "Attack", null, null, null};
				break;
			case 2856:
				NpcDefinition.clone(npc, 9463);
				npc.modelIds = NpcDefinition.forID(9463).modelIds;
				npc.shadowModifier = 5000;
				npc.lightModifier = 50;
				npc.rdc2 = 3452632;
				npc.name = "Enraged ice_strykewyrms";
				npc.actions = new String[] {null, "Attack", null, null, null};
				break;
			case 2857:
				NpcDefinition.clone(npc, 9465);
				npc.modelIds = NpcDefinition.forID(9465).modelIds;
				npc.shadowModifier = 5000;
				npc.lightModifier = 50;
				npc.rdc2 = 3452632;
				npc.name = "Enraged ice_strykewyrms";
				npc.actions = new String[] {null, "Attack", null, null, null};
				break;
			case 2858:
				NpcDefinition.clone(npc, 9467);
				npc.modelIds = NpcDefinition.forID(9467).modelIds;
				npc.shadowModifier = 5000;
				npc.lightModifier = 50;
				npc.rdc2 = 3452632;
				npc.name = "Enraged ice_strykewyrms";
				npc.actions = new String[] {null, "Attack", null, null, null};
				break;
			case 2860:
				NpcDefinition.clone(npc, 36619);
				npc.modelIds = NpcDefinition.forID(36619).modelIds;
				npc.shadowModifier = 5000;
				npc.lightModifier = -100;
				//npc.rdc2 = 881121;
				npc.name = "Enraged chaos_fanatic";
				npc.actions = new String[] {null, "Attack", null, null, null};
				break;
			case 2861:
				NpcDefinition.clone(npc, 36615);
				npc.modelIds = NpcDefinition.forID(36615).modelIds;
				npc.shadowModifier = 2000;
				npc.lightModifier = 20;
				npc.rdc2 = 668622;
				npc.name = "Enraged scorpia";
				npc.actions = new String[] {null, "Attack", null, null, null};
				break;
			case 2863:
				NpcDefinition.clone(npc, 36618);
				npc.modelIds = NpcDefinition.forID(36618).modelIds;
				npc.oldschool = true;
				npc.shadowModifier = 5000;
				npc.lightModifier = 100;
				npc.rdc2 = 717717;
				npc.name = "Enraged crazy_archaeologist";
				npc.actions = new String[] {null, "Attack", null, null, null};
				break;
			case 2865:
				NpcDefinition.clone(npc, 36610);
				npc.modelIds = NpcDefinition.forID(36610).modelIds;
				npc.oldschool = true;
				npc.shadowModifier = 5000;
				npc.lightModifier = 100;
				npc.rdc2 = 281342841;
				npc.name = "Enraged venenatis";
				npc.actions = new String[] {null, "Attack", null, null, null};
				break;
			case 2867:
				NpcDefinition.clone(npc, 36609);
				npc.modelIds = NpcDefinition.forID(36609).modelIds;
			npc.oldschool = true;
				npc.shadowModifier = 5000;
				npc.lightModifier = 100;
		npc.rdc2 = 281;
				npc.name = "Enraged callisto";
				npc.actions = new String[] {null, "Attack", null, null, null};
				break;
			case 2868:
				NpcDefinition.clone(npc, 36611);
				npc.modelIds = NpcDefinition.forID(36611).modelIds;
			npc.oldschool = true;
				npc.shadowModifier = 5000;
				npc.lightModifier = 100;
		npc.rdc2 = 281;
				npc.name = "Enraged vetion (phase 1)";
				npc.actions = new String[] {null, "Attack", null, null, null};
				break;
			case 2870:
				NpcDefinition.clone(npc, 36612);
				npc.modelIds = NpcDefinition.forID(36612).modelIds;
			npc.oldschool = true;
				npc.shadowModifier = 5000;
				npc.lightModifier = 100;
		npc.rdc2 = 3255315;
				npc.name = "Enraged vetion (phase 2)";
				npc.actions = new String[] {null, "Attack", null, null, null};
				break;
				/** EASTER CHAOS ELEMENTAL
				 * case 2871:
				NpcDefinition.clone(npc, 3200);
				npc.modelIds = NpcDefinition.forID(3200).modelIds;
				npc.shadowModifier = 5000;
				npc.lightModifier = 50;
				npc.rdc2 = 245955;
				npc.name = "Enraged Chaos elemental";
				npc.actions = new String[] {null, "Attack", null, null, null};
				break;
				 */
			case 2871:
				NpcDefinition.clone(npc, 3200);
				npc.modelIds = NpcDefinition.forID(3200).modelIds;
				npc.shadowModifier = 5000;
				npc.lightModifier = 50;
				npc.rdc2 = 192387;
				npc.name = "Enraged Chaos elemental";
				npc.actions = new String[] {null, "Attack", null, null, null};
				break;
			case 2873:
				NpcDefinition.clone(npc, 5666);
				npc.modelIds = NpcDefinition.forID(5666).modelIds;
				npc.shadowModifier = 5000;
				npc.lightModifier = -50;
				npc.rdc2 = 1371378;
				npc.name = "Enraged Barelchest";
				npc.actions = new String[] {null, "Attack", null, null, null};
				break;
			case 2875:
				NpcDefinition.clone(npc, 30494);
				npc.modelIds = NpcDefinition.forID(30494).modelIds;
				npc.oldschool = true;
				npc.shadowModifier = 5000;
				npc.lightModifier = -50;
				npc.rdc2 = 227412;
				npc.name = "Enraged Barelchest";
				npc.actions = new String[] {null, "Attack", null, null, null};
				break;
			case 6839:
				npc.name = "Arctic bear";
				npc.combatLevel = 25;	
				npc.visibleOnMinimap = true;
				npc.actions = new String[] {null, "Attack", null, null, null};
				npc.replacementColors = new int[] {40, 40, 40, 40, 40, 40, 40};
				npc.originalColors = new int[] {32848, 32840, 32836, 32827, 32829, 32821, 32823};
				break;
			case 7347:
				npc.name = "Alien beast";
				npc.combatLevel = 35;
				npc.visibleOnMinimap = true;
				npc.actions = new String[] {null, "Attack", null, null, null};
				npc.replacementColors = new int[] {40, 40, 40};
				npc.originalColors = new int[] {6439, 7607, 7624};
				break;
			case 7361:
				npc.name = "Tz-bat";
				npc.combatLevel = 40;
				npc.visibleOnMinimap = true;
				npc.actions = new String[] {null, "Attack", null, null, null};
				npc.replacementColors = new int[] {21, 21, 21 ,21,20,20,21,21};
				npc.originalColors = new int[] {5958, 2989, 3008, 59303, 1994, 3016, 3012, 1988};
break;
			case 6849:
				
				npc.name = "Dreamer";
				npc.combatLevel = 45;
				npc.visibleOnMinimap = true;
				npc.actions = new String[] {null, "Attack", null, null, null};
				npc.replacementColors = new int[] {20, 20, 20 ,20,20,20,20,21,21};
				npc.originalColors = new int[] {32910, 32906, 33030, 32794, 32786, 33666, 32790, 10471, 10475};
				
				break;
			case 6889:
				npc.name = "Hallucination";
				npc.combatLevel = 50;
				npc.visibleOnMinimap = true;
				npc.actions = new String[] {null, "Attack", null, null, null};
				npc.replacementColors = new int[] {20, 21, 21,20,21,21,22};
				npc.originalColors = new int[] {6439, 12510, 12519,6319, 55184, 60312, 52176};
				npc.scaleXY = 200;
				npc.scaleZ = 200;
				break;
			case 9488:
				npc.name = "Leviathan";
				npc.combatLevel = 55;
				npc.visibleOnMinimap = true;
				npc.actions = new String[] {null, "Attack", null, null, null};
				npc.replacementColors = new int[] {20, 20, 20,20,20,20,20};
				npc.originalColors = new int[] {295, 39161, 39154,33956, 31908, 33958, 33960};
				break;
			case 7367:
				npc.name = "Revenger";
				npc.combatLevel = 55;
				npc.visibleOnMinimap = true;
				npc.actions = new String[] {null, "Attack", null, null, null};
				npc.replacementColors = new int[] {20, 20, 20,20,20,20,20};
				npc.originalColors = new int[] {10772, 21902, 21778,21784, 21782, 10421, 21578};
				break;
			case 6804:
				npc.name = "Spike";
				npc.combatLevel = 55;
				npc.visibleOnMinimap = true;
				npc.actions = new String[] {null, "Attack", null, null, null};
				npc.replacementColors = new int[] {20, 20, 20,20,20,20,20};
				npc.originalColors = new int[] {11718, 11701, 11709,11032, 8412, 8404, 10644};
				break;
			case 6837:
				npc.combatLevel = 90;
				npc.actions = new String[] {null, "Attack", null, null, null};

				npc.visibleOnMinimap = true;
				break;
				
			case 6794:
			//	npc.name = "Galaxy bird";
				npc.combatLevel = 126;
				npc.visibleOnMinimap = true;
				npc.actions = new String[] {null, "Attack", null, null, null};
				//npc.replacementColors = new int[] {20, 20, 20,20,20,20,20,20,20};
				//npc.originalColors = new int[] {6437, 6957, 6837,6841, 6717, 43352, 7370, 43200, 43183};
				break;
			case 6800:
				npc.name = "Groot";
				npc.combatLevel = 55;
				npc.visibleOnMinimap = true;
				npc.actions = new String[] {null, "Attack", null, null, null};
		//		npc.replacementColors = new int[] {20, 20, 20,20,21,20,20,21,21,103,103,103};
			//	npc.originalColors = new int[] {16685, 16693, 2590,2838, 7326, 9552, 9556,7326, 7333,6315,6319,7349};
				break;
			case 7363:
				npc.name = "Beastboy";
				npc.combatLevel = 60;
				npc.visibleOnMinimap = true;
				npc.actions = new String[] {null, "Attack", null, null, null};
				npc.replacementColors = new int[] {20, 20, 20,20,20,20,20};
				npc.originalColors = new int[] {4521, 3610, 3782,3790, 22451, 22464, 8423};
				break;
			case 6863:
				npc.name = "Minotaur";
				npc.combatLevel = 65;
				npc.visibleOnMinimap = true;
				npc.actions = new String[] {null, "Attack", null, null, null};
				npc.replacementColors = new int[] {20, 20, 20,20,20,20,20,20,21,21,21};
				npc.originalColors = new int[] {32798, 32809, 10533,10657, 32817, 7485, 8518, 8398, 788, 912, 664};
				break;
			case 6822:
				npc.name = "Stallion";
				npc.combatLevel = 70;
				npc.visibleOnMinimap = true;
				npc.actions = new String[] {null, "Attack", null, null, null};
				npc.replacementColors = new int[] {20, 20,20,20,20,20,20};
				npc.originalColors = new int[] {5576, 6602, 5572,6352, 6356, 6348, 11224};
				break;
			case 6815:
				npc.name = "Turtle";
				npc.combatLevel = 75;
				npc.visibleOnMinimap = true;
				npc.actions = new String[] {null, "Attack", null, null, null};
				npc.replacementColors = new int[] {20, 20,20,21,21,21,21,21,21};
				npc.originalColors = new int[] {4003, 4007, 4005,5392, 5388, 5268, 22, 5318, 5309};
				break;
			case 6820:
				npc.name = "Vulture";
				npc.combatLevel = 80;
				npc.visibleOnMinimap = true;
				npc.actions = new String[] {null, "Attack", null, null, null};
				npc.replacementColors = new int[] {20, 20,20,20,21,21};
				npc.originalColors = new int[] {2735, 2615, 2611,654, 2712,2836};
				break;
			case 6991:
				//npc.name = "Ganorunt";
				//npc.description = "Your adventure ends here.".getBytes();
			//	npc.modelIds = new int[] {13895};
				//npc.standAnimation = 15475;
				//npc.walkingAnimation = 15476;
				npc.actions = new String[5];
				npc.actions[1] = "Attack";
				//npc.scaleXY = 200;
				//npc.scaleZ = 200;
				npc.visibleOnMinimap = true;
			//	npc.size = 3;
				npc.combatLevel = 90;
				/*	`
				npc.name = "Crane";
				npc.combatLevel = 85;
				npc.visibleOnMinimap = true;
				npc.actions = new String[] {null, "Attack", null, null, null};
				npc.replacementColors = new int[] {20,20,20,20,20,20,20,20};
				npc.originalColors = new int[] {10450, 10454, 26706,10330, 26690,26698,26702,26694};*/
				break;
			case 7355:
				npc.name = "Fyrefighter";
				npc.combatLevel = 85;
				npc.visibleOnMinimap = true;
				npc.actions = new String[] {null, "Attack", null, null, null};
				npc.replacementColors = new int[] {20,20,20,21,21};
				npc.originalColors = new int[] {7114, 7112, 9166,3018, 2756};
				break;
			case 7349:
				npc.name = "Berserker";
				npc.combatLevel = 85;
				npc.visibleOnMinimap = true;
				npc.actions = new String[] {null, "Attack", null, null, null};
				npc.replacementColors = new int[] {20,20,20,20,20,20,21,21};
				npc.originalColors = new int[] {2601, 2716, 2481,3484, 3604,2964,3365,3489};
				break;
			case 7357:
				npc.name = "Ecofriendly";
				npc.combatLevel = 85;
				npc.visibleOnMinimap = true;
				npc.actions = new String[] {null, "Attack", null, null, null};
				npc.replacementColors = new int[] {10,11,10,10,10,11,10,10,11,10,10,11,11};
				npc.originalColors = new int[] {15774, 17686, 15779,5272,17709, 17713,14872,17587,21665,16557,17575,11191,11181};
				break;
			case 6873:
				npc.name = "PakYak";
				npc.combatLevel = 85;
				npc.size = 1;
				npc.visibleOnMinimap = true;
				npc.actions = new String[] {null, "Attack", null, null, null};
				npc.replacementColors = new int[] {10,10,10,10,10,11,11,11,11,11,12};
				npc.originalColors = new int[] {8530, 10462, 5425,8770,10456, 8410,7366,10469,7566,8633,5413};
				break;
			case 7339:
				npc.name = "Geyser";
				npc.combatLevel = 85;
				npc.visibleOnMinimap = true;
				npc.actions = new String[] {null, "Attack", null, null, null};
				npc.replacementColors = new int[] {10,10,10,10,11,11,11,11,11};
				npc.originalColors = new int[] {10324, 10332, 37999,37072,36048, 36042,39132,41077,38102};
				break;
			case 6869:
				npc.name = "Twinkle";
				npc.combatLevel = 85;
				npc.visibleOnMinimap = true;
				npc.actions = new String[] {null, "Attack", null, null, null};
				npc.replacementColors = new int[] {10,10,10,10};
				npc.originalColors = new int[] {3501, 3625, 8410,8414};
				npc.scaleXY = 350;
				npc.scaleZ = 350;
				break;
			case 1227:
				npc.cloneFrom(6869);
				String pet27 = "Bloodtinger";
				npc.name = pet27;
				npc.visibleOnMinimap = false;
				npc.combatLevel = 0;
				npc.size = 1;
					npc.actions = new String[5];
					npc.actions[0] = null;
					npc.scaleXY = 150;
					npc.scaleZ = 150;
					break;
			case 1226:
				npc.cloneFrom(7339);
				npc.modelIds = new int[] { 30538 };
				String pet26 = "Geyser titan";
				npc.name = pet26;
				npc.visibleOnMinimap = false;
				npc.combatLevel = 0;
				npc.size = 1;
					npc.actions = new String[5];
					npc.actions[0] = null;
					npc.scaleXY = 50;
					npc.scaleZ = 50;
					npc.originalColors = new int[] {10,10,10,10,11,11,11,11,11};
					npc.replacementColors = new int[] {10324, 10332, 37999,37072,36048, 36042,39132,41077,38102};
					
					break;
			case 1225:
				npc.cloneFrom(6873);
				String pet25 = "Pak yak";
				npc.name = pet25;
				npc.visibleOnMinimap = false;
				npc.combatLevel = 0;
				npc.size = 1;
					npc.actions = new String[5];
					npc.actions[0] = null;
					npc.scaleXY = 50;
					npc.scaleZ = 50;
					break;
			case 1224:
				npc.cloneFrom(7357);
				String pet24 = "Earth titan";
				npc.name = pet24;
				npc.visibleOnMinimap = false;
				npc.combatLevel = 0;
			npc.size = 1;
					npc.actions = new String[5];
					npc.actions[0] = null;
					npc.scaleXY = 55;
					npc.scaleZ = 55;
					break;
			case 1002:
				npc.name = "PARTY DOG";
				npc.combatLevel = 85;
				npc.visibleOnMinimap = true;
				npc.actions = new String[] {null, "Attack", null, null, null};
				npc.modelIds = new int[] { 42296 };
				npc.scaleXY = 250;
				npc.scaleZ = 250;
				npc.size = 3;
				break;
			case 1223:
				npc.cloneFrom(7349);
				String pet23 = "Water titan";
				npc.name = pet23;
				npc.visibleOnMinimap = false;
				npc.combatLevel = 0;
				npc.size = 1;
				npc.actions = new String[5];
					npc.actions[0] = null;
					npc.scaleXY = 55;
					npc.scaleZ = 55;
					break;
			case 1222:
				npc.cloneFrom(36733);
				String pet22 = "Air troll";
				npc.name = pet22;
				npc.visibleOnMinimap = false;
				npc.combatLevel = 0;
			npc.size = 1;
					npc.actions = new String[5];
					npc.actions[0] = null;	
					npc.scaleXY = 70;
					npc.scaleZ = 70;
					npc.oldschool = true;
					npc.originalColors = new int[] {
						   61};
					npc.replacementColors = new int[] { 
							29784};
					break;
			case 1221:
				npc.cloneFrom(6991);
				String pet21 = "Ganorunt pet";
				npc.name = pet21;
				npc.visibleOnMinimap = false;
				npc.combatLevel = 0;
			//	npc.size = 2;
					npc.actions = new String[5];
					npc.actions[0] = null;
					npc.scaleXY = 100;
					npc.scaleZ = 100;
					break;
			case 1220:
				npc.cloneFrom(31267);
				String pet20 = "Vulture";
				npc.name = pet20;
				npc.visibleOnMinimap = false;
				npc.combatLevel = 0;
				npc.size = 1;
					npc.actions = new String[5];
					npc.actions[0] = null;
					npc.scaleXY = 80;
					npc.scaleZ = 80;
					break;
			case 1219:
				npc.cloneFrom(34912);
				String pet19 = "Tortoise";
				npc.name = pet19;
				npc.visibleOnMinimap = false;
				npc.combatLevel = 0;
				npc.size = 1;
				npc.oldschool =true;
			npc.walkingAnimation= 3953;
					npc.actions = new String[5];
					npc.actions[0] = null;
					npc.scaleXY = 30;
					npc.scaleZ = 30;
					break;
			case 1218:
				npc.cloneFrom(6822);
				String pet18 = "Unicorn stallion";
				npc.name = pet18;
				npc.visibleOnMinimap = false;
				npc.combatLevel = 0;
				npc.size = 1;
					npc.actions = new String[5];
					npc.actions[0] = null;
					npc.scaleXY = 60;
					npc.scaleZ = 60;
					break;
			case 1217:
				npc.cloneFrom(38709);
				String pet17 = "Minotaur";
				npc.name = pet17;
				npc.visibleOnMinimap = false;
				npc.combatLevel = 0;
			npc.size = 1;
		//	npc.standAnimation = 
					npc.actions = new String[5];
					npc.actions[0] = null;
					npc.scaleXY = 50;
					npc.scaleZ = 50;
					npc.oldschool = true;
					break;
			case 1216:
				npc.cloneFrom(33358);
				String pet16 = "Giant skull";
				npc.name = pet16;
				npc.visibleOnMinimap = false;
				npc.combatLevel = 0;
				npc.size = 1;
					npc.actions = new String[5];
					npc.actions[0] = null;
					npc.scaleXY = 70;
					npc.scaleZ = 70;
					break;
			case 1215:
				npc.cloneFrom(35848);
				String pet14 = "Giant ent";
				npc.name = pet14;
				npc.visibleOnMinimap = false;
				npc.combatLevel = 0;
			npc.size = 1;
		//	npc.modelIds = new int[] {11979};
					npc.actions = new String[5];
					npc.actions[0] = null;
					npc.scaleXY = 70;
					npc.scaleZ = 70;
					npc.oldschool = true;
					
					break;
			case 13458:
				npc.combatLevel = 60;
				npc.size = 1;
				npc.visibleOnMinimap = true;
				npc.actions = new String[] {null, "Attack", null, null, null};
				break;
			case 1214:
				npc.cloneFrom(13458);
				String pet145 = "Bloodreaver";
				npc.name = pet145;
				npc.visibleOnMinimap = false;
				npc.combatLevel = 0;
			npc.size = 1;
					npc.actions = new String[5];
					npc.actions[0] = null;
					npc.scaleXY = 55;
					npc.scaleZ = 55;
					break;
			case 1213:
				npc.cloneFrom(6794);
				String pet15 = "Terror bird";
				npc.name = pet15;
				npc.visibleOnMinimap = false;
				npc.combatLevel = 0;
		npc.size = 1;
					npc.actions = new String[5];
					npc.actions[0] = null;
					npc.scaleXY = 65;
					npc.scaleZ = 65;
					break;
			case 1212:
				npc.cloneFrom(36624);
			String pet13 = "Energy Spirit";
			npc.name = pet13;
			npc.visibleOnMinimap = false;
			npc.combatLevel = 0;
			npc.originalColors = new int[] {111,
				    107,
				    103,
				    115,
				    99,
				    94};
			npc.replacementColors = new int[] { 
					24976,
				    24973,
				    24971,
				    25106,
				    24726,
				    24606};
			
	npc.size = 1;
				npc.actions = new String[5];
				npc.actions[0] = null;
				npc.scaleXY = 70;
				npc.scaleZ = 70;
				break;
			case 1211:
				npc.cloneFrom(7367);
			String pet11 = "Void";
			npc.name = pet11;
			npc.visibleOnMinimap = false;
			npc.combatLevel = 0;
		//	npc.size = 1;
				npc.actions = new String[5];
				npc.actions[0] = null;
				npc.scaleXY = 70;
				npc.scaleZ = 70;
				npc.replacementColors = new int[]{11520, 11520, 11520,11520,11520,11520,11520};
				npc.originalColors = new int[] {10772, 21902, 21778,21784, 21782, 10421, 21578};
				
				break;
			case 1209:
				npc.cloneFrom(33600);
			String pet10 = "Frogeel";
			npc.name = pet10;
			npc.visibleOnMinimap = false;
			npc.combatLevel = 0;
			npc.size = 1;
			npc.walkingAnimation =5840;
				npc.actions = new String[5];
				npc.actions[0] = null;
				npc.scaleXY = 50;
				npc.scaleZ = 50;
				break;
			case 1210:
				npc.name = "Hellhound";
				//npc.modelIds = new int[] {26252}; OLD HELL DOG
				npc.cloneFrom(33133);
				npc.scaleXY = 45;
				npc.scaleZ = 45;
				npc.actions = null;
				npc.combatLevel = 0;
				npc.visibleOnMinimap = false;
				npc.oldschool = true;
				npc.size = 1;
				break;
				
			case 1208:
				npc.cloneFrom(6849);
			String pet9 = "Shadow lobster";
			npc.name = pet9;
			npc.visibleOnMinimap = false;
			npc.combatLevel = 0;
		//	npc.size = 1;
				npc.actions = new String[5];
				npc.actions[0] = null;
				npc.scaleXY = 90;
				npc.scaleZ = 90;
				break;
			case 1207:
				npc.cloneFrom(7361);
			String pet8 = "Shadow bat";
			npc.name = pet8;
			npc.visibleOnMinimap = false;
			npc.combatLevel = 0;
		//	npc.size = 1;
				npc.actions = new String[5];
				npc.actions[0] = null;
				npc.scaleXY = 120;
				npc.scaleZ = 120;
				break;
			case 1206:
				npc.cloneFrom(39045);
			String pet7 = "Saberwolf";
			npc.name = pet7;
			npc.combatLevel = 0;
		npc.size = 1;
				npc.actions = new String[5];
				npc.actions[0] = null;
				npc.scaleXY = 50;
				npc.scaleZ = 50;
				npc.visibleOnMinimap = false;
				break;
			case 1200:
				npc.cloneFrom(32805);
			String pet = "Chicken";
			npc.name = pet;
			npc.combatLevel = 0;
		//	npc.size = 1;
				npc.actions = new String[5];
				npc.actions[0] = null;
				npc.scaleXY = 60;
				npc.scaleZ = 60;
				npc.visibleOnMinimap = false;
				break;
			case 1201:
				npc.name ="Duck";
				npc.modelIds = new int[] {26873};
				npc.scaleXY = 128;
				npc.scaleZ = 128;
				npc.actions = null;
				npc.visibleOnMinimap = false;
			npc.standAnimation = 6813;
				npc.walkingAnimation = 6819;
				npc.oldschool = true;
				break;
			case 1300:
				npc.cloneFrom(32125);
				npc.name = "Badger";
				npc.actions = new String[] {null, null, null, null, null};
				npc.visibleOnMinimap = false;
				npc.combatLevel = 0;
				npc.scaleXY = 70;
				npc.scaleZ = 70;
				npc.size = 1;
				break;
			case 1301:
				npc.cloneFrom(30462);
				npc.name = "Lizard";
				npc.actions = new String[] {null, null, null, null, null};
				npc.visibleOnMinimap = false;
				npc.combatLevel = 0;
				npc.scaleXY = 35;
				npc.scaleZ = 35;
				npc.size = 1;
				break;
			case 1302:
				npc.cloneFrom(30450);
				npc.name = "Crawling hand";
				npc.actions = new String[] {null, null, null, null, null};
				npc.visibleOnMinimap = false;
				npc.combatLevel = 0;
				npc.scaleXY = 80;
				npc.scaleZ = 80;
				npc.size = 1;
				break;
			case 1303:
				npc.cloneFrom(31176);
				npc.name = "Little lamb";
				npc.actions = new String[] {null, null, null, null, null};
				npc.visibleOnMinimap = false;
				npc.combatLevel = 0;
				npc.scaleXY = 70;
				npc.scaleZ = 70;
				npc.size = 1;
				break;
			case 1304:
				npc.cloneFrom(30312);
				npc.name = "Small frog";
				npc.actions = new String[] {null, null, null, null, null};
				npc.visibleOnMinimap = false;
				npc.combatLevel = 0;
				npc.scaleXY = 40;
				npc.scaleZ = 40;
				npc.size = 1;
				break;
			case 1305:
				npc.cloneFrom(30312);
				npc.name = "Big frog";
				npc.actions = new String[] {null, null, null, null, null};
				npc.visibleOnMinimap = false;
				npc.combatLevel = 0;
				npc.scaleXY = 70;
				npc.scaleZ = 70;
				npc.size = 1;
				break;
			case 1306:
				npc.cloneFrom(32800);
				npc.name = "Piglet";
				npc.actions = new String[] {null, null, null, null, null};
				npc.visibleOnMinimap = false;
				npc.combatLevel = 0;
				npc.scaleXY = 70;
				npc.scaleZ = 70;
				npc.size = 1;
				break;
			case 1307:
				npc.cloneFrom(32693);
				npc.name = "Sheep";
				npc.actions = new String[] {null, null, null, null, null};
				npc.visibleOnMinimap = false;
				npc.combatLevel = 0;
				npc.scaleXY = 65;
				npc.scaleZ = 65;
				npc.size = 1;
				break;
			case 1308:
				npc.cloneFrom(30023);
				npc.name = "Monkey";
				npc.actions = new String[] {null, null, null, null, null};
				npc.visibleOnMinimap = false;
				npc.combatLevel = 0;
				npc.scaleXY = 90;
				npc.scaleZ = 90;
				npc.size = 1;
				break;
			case 1309:
				npc.cloneFrom(30111);
				npc.name = "Dog";
				npc.actions = new String[] {null, null, null, null, null};
				npc.visibleOnMinimap = false;
				npc.combatLevel = 0;
				npc.scaleXY = 65;
				npc.scaleZ = 65;
				npc.size = 1;
				break;
			case 1310:
				npc.cloneFrom(31831);
				npc.name = "Swan";
				npc.actions = new String[] {null, null, null, null, null};
				npc.visibleOnMinimap = false;
				npc.combatLevel = 0;
				npc.scaleXY = 50;
				npc.scaleZ = 50;
				npc.size = 1;
				break;
			case 1311:
				npc.cloneFrom(35816);
				npc.name = "Yak";
				npc.actions = new String[] {null, null, null, null, null};
				npc.visibleOnMinimap = false;
				npc.combatLevel = 0;
				npc.scaleXY = 60;
				npc.scaleZ = 60;
				npc.size = 1;
				break;
			case 1312:
				npc.cloneFrom(33901);
				npc.name = "Fox";
				npc.actions = new String[] {null, null, null, null, null};
				npc.visibleOnMinimap = false;
				npc.combatLevel = 0;
				npc.scaleXY = 100;
				npc.scaleZ = 100;
				npc.size = 1;
				break;
			case 1313:
				npc.cloneFrom(30106);
				npc.name = "Wolf";
				npc.actions = new String[] {null, null, null, null, null};
				npc.visibleOnMinimap = false;
				npc.combatLevel = 0;
				npc.scaleXY = 60;
				npc.scaleZ = 60;
				npc.size = 1;
				break;
			case 1314:
				npc.cloneFrom(31258);
				npc.name = "Fluffie";
				npc.actions = new String[] {null, null, null, null, null};
				npc.visibleOnMinimap = false;
				npc.combatLevel = 0;
				npc.scaleXY = 50;
				npc.scaleZ = 50;
				npc.size = 1;
				break;

			case 1315:
				npc.cloneFrom(30137);
				npc.name = "Baby red dragon";
				npc.actions = new String[] {null, null, null, null, null};
				npc.visibleOnMinimap = false;
				npc.combatLevel = 0;
				npc.scaleXY = 50;
				npc.scaleZ = 50;
				npc.size = 1;
				break;
			case 1316:
				npc.cloneFrom(35194);
				npc.name = "Baby green dragon";
				npc.actions = new String[] {null, null, null, null, null};
				npc.visibleOnMinimap = false;
				npc.combatLevel = 0;
				npc.scaleXY = 40;
				npc.scaleZ = 50;
				npc.size = 1;
				break;
			case 1317:
				npc.cloneFrom(30241);
				npc.name = "Baby blue dragon";
				npc.actions = new String[] {null, null, null, null, null};
				npc.visibleOnMinimap = false;
				npc.combatLevel = 0;
				npc.scaleXY = 40;
				npc.scaleZ = 50;
				npc.size = 1;
				break;
			case 1318:
				npc.cloneFrom(31872);
				npc.name = "Baby black dragon";
				npc.actions = new String[] {null, null, null, null, null};
				npc.visibleOnMinimap = false;
				npc.combatLevel = 0;
				npc.scaleXY = 40;
				npc.scaleZ = 50;
				npc.size = 1;
				break;
			case 1319:
				npc.cloneFrom(35975);
				npc.name = "Flying book";
				npc.actions = new String[] {null, null, null, null, null};
				npc.visibleOnMinimap = false;
				npc.combatLevel = 0;
				npc.scaleXY = 100;
				npc.scaleZ = 100;
				npc.size = 1;
				break;
			case 1320:
				npc.cloneFrom(33291);
				npc.name = "Postie pete";
				npc.actions = new String[] {null, null, null, null, null};
				npc.visibleOnMinimap = false;
				npc.combatLevel = 0;
				npc.scaleXY = 80;
				npc.scaleZ = 80;
				npc.size = 1;
				break;
			case 1321:
				npc.cloneFrom(30233);
				npc.name = "Penguin";
				npc.actions = new String[] {null, null, null, null, null};
				npc.visibleOnMinimap = false;
				npc.combatLevel = 0;
				npc.scaleXY = 50;
				npc.scaleZ = 50;
				npc.size = 1;
				break;
			case 1322:
				npc.cloneFrom(33610);
				npc.name = "Mining cart";
				npc.actions = new String[] {null, null, null, null, null};
				npc.visibleOnMinimap = false;
				npc.combatLevel = 0;
				npc.scaleXY = 60;
				npc.scaleZ = 60;
				npc.size = 1;
				break;
			case 1323:
				npc.cloneFrom(37024);
				npc.name = "Purple unicorn";
				npc.actions = new String[] {null, null, null, null, null};
				npc.visibleOnMinimap = false;
				npc.combatLevel = 0;
				npc.scaleXY = 50;
				npc.scaleZ = 50;
				npc.size = 1;
				break;
			case 1324:
				npc.cloneFrom(32644);
				npc.name = "Carpet cats";
				npc.actions = new String[] {null, null, null, null, null};
				npc.visibleOnMinimap = false;
				npc.combatLevel = 0;
				npc.scaleXY = 50;
				npc.scaleZ = 50;
				npc.size = 1;
				break;
			case 1325:
				npc.cloneFrom(31388);
				npc.name = "Eagle";
				npc.actions = new String[] {null, null, null, null, null};
				npc.visibleOnMinimap = false;
				npc.combatLevel = 0;
				npc.scaleXY = 20;
				npc.scaleZ = 20;
				npc.size = 1;
				break;
			case 1326:
				npc.cloneFrom(33543);
				npc.name = "Camel";
				npc.actions = new String[] {null, null, null, null, null};
				npc.visibleOnMinimap = false;
				npc.combatLevel = 0;
				npc.scaleXY = 50;
				npc.scaleZ = 50;
				npc.size = 1;
				break;
			case 1327:
				npc.cloneFrom(38094);
				npc.name = "Galvek";
				npc.actions = new String[] {null, null, null, null, null};
				npc.visibleOnMinimap = false;
				npc.combatLevel = 0;
				npc.scaleXY = 20;
				npc.scaleZ = 20;
				npc.size = 1;
				break;
			case 4000:
				npc.cloneFrom(40658);
				npc.oldschool = true;
				break;
			case 4677:
				npc.cloneFrom(38081);
				npc.combatLevel  = 90;
				npc.name = "Green dragon";
				break;
			case 4682:
				npc.cloneFrom(37273);
				npc.combatLevel  = 100;
				npc.name = "Blue dragon";
				break;
			
			case 4674:
				npc.cloneFrom(38093);
				npc.combatLevel  = 250;
				npc.name = "Black dragon";
				npc.actions = new String[] {null, "Attack", null, null, null};
				break;
			case 1328:
				npc.cloneFrom(40398);
				npc.name = "Shadow wyrm";
				npc.actions = new String[] {null, null, null, null, null};
				npc.visibleOnMinimap = false;
				npc.combatLevel = 0;
				npc.scaleXY = 35;
				npc.scaleZ = 40;
				npc.size = 1;
				break;
			case 1329:
				npc.cloneFrom(40400);
				npc.name = "Drake";
				npc.actions = new String[] {null, null, null, null, null};
				npc.visibleOnMinimap = false;
				npc.combatLevel = 0;
				npc.scaleXY = 35;
				npc.scaleZ = 35;
				npc.size = 1;
				break;
			case 1330:
				npc.cloneFrom(37692);
				npc.name = "Jal-MejRah";
				npc.actions = new String[] {null, null, null, null, null};
				npc.visibleOnMinimap = false;
				npc.combatLevel = 0;
				npc.scaleXY = 60;
				npc.scaleZ = 60;
				npc.size = 1;
				break;
			case 1331:
				npc.cloneFrom(37693);
				npc.name = "Jal-Ak";
				npc.actions = new String[] {null, null, null, null, null};
				npc.visibleOnMinimap = false;
				npc.combatLevel = 0;
				npc.scaleXY = 30;
				npc.scaleZ = 30;
				npc.size = 1;
				break;
			case 1332:
				npc.cloneFrom(37699);
				npc.name = "Jal-Zek";
				npc.actions = new String[] {null, null, null, null, null};
				npc.visibleOnMinimap = false;
				npc.combatLevel = 0;
				npc.scaleXY = 40;
				npc.scaleZ = 40;
				npc.size = 1;
				break;
			case 1333:
				npc.cloneFrom(37792);
				npc.name = "Wyvern";
				npc.actions = new String[] {null, null, null, null, null};
				npc.visibleOnMinimap = false;
				npc.combatLevel = 0;
				npc.scaleXY = 40;
				npc.scaleZ = 40;
				npc.size = 1;
				break;
			case 1370:
				npc.oldschool = true;
				npc.modelIds = new int[] { 14776,14777 };
				npc.walkingAnimation = 199;
				break;
			case 1371:
				npc.oldschool = true;
				npc.modelIds = new int[] { 2077 };
				
				npc.walkingAnimation = 199;
				break;
			case 1334:
				
				npc.cloneFrom(37887);
				npc.name = "Legendary Dusk";
				npc.actions = new String[] {null, null, null, null, null};
				npc.visibleOnMinimap = false;
				npc.combatLevel = 0;
				
				npc.scaleXY = 45;
				npc.scaleZ = 45;
				npc.size = 1;
				npc.standAnimation = 7779;
				npc.walkingAnimation = 7780;
			//	npc.rdc2 = 2923925;
				break;
			case 1360:
				npc.combatLevel = 228;
				npc.cloneFrom(37887);
				npc.name = "Legendary Dusk";
				npc.actions = new String[] {null, "Attack", null, null, null};
				npc.combatLevel = 228;
				npc.visibleOnMinimap = true;
		
				npc.standAnimation = 7807;
				npc.walkingAnimation = 7806;
				npc.size = 6;
			//	npc.rdc2 = 2923925;
				break;
			case 1361:
				npc.name= "Vorkath";
				npc.cloneFrom(38060);
				break;
			case 1362:
				npc.name= "Vorki";
				npc.cloneFrom(38060);
				npc.scaleXY = 15;
				npc.scaleZ = 15;
				npc.actions = new String[] {null, null, null, null, null};
				npc.visibleOnMinimap = false;
				npc.combatLevel = 0;
				
				break;
			case 1367:
				npc.name= "Wyrm";
				npc.cloneFrom(38611);
				break;
			case 1363:
				npc.name= "The Mimic";
				npc.cloneFrom(38633);
				break;
			case 1364:
				npc.name= "The Beast";
				npc.cloneFrom(38777);
				break;
			case 1365:
				npc.name= "Smolcano";
				npc.cloneFrom(38731);
				break;
			case 1366:
				npc.name= "Smolcano";
				npc.cloneFrom(39399);
				break;
			case 1335:
				npc.cloneFrom(37409);
				npc.name = "Night beast";
				npc.actions = new String[] {null, null, null, null, null};
				npc.visibleOnMinimap = false;
				npc.combatLevel = 0;
				npc.scaleXY = 35;
				npc.scaleZ = 35;
				npc.size = 1;
				break;
			case 1336:
				npc.cloneFrom(32207);
				npc.name = "Growler";
				npc.actions = new String[] {null, null, null, null, null};
				npc.visibleOnMinimap = false;
				npc.combatLevel = 0;
				npc.scaleXY = 50;
				npc.scaleZ = 50;
				npc.size = 1;
				break;
			case 1337:
				npc.cloneFrom(32206);
				npc.name = "Starlight";
				npc.actions = new String[] {null, null, null, null, null};
				npc.visibleOnMinimap = false;
				npc.combatLevel = 0;
				npc.scaleXY = 50;
				npc.scaleZ = 50;
				npc.size = 1;
				break;
			case 1338:
				npc.cloneFrom(39258);
				npc.name = "Balisk";
				npc.actions = new String[] {null, null, null, null, null};
				npc.visibleOnMinimap = false;
				npc.combatLevel = 0;
				npc.scaleXY = 32;
				npc.scaleZ = 32;
				npc.size = 1;
				break;
			case 1339:
				npc.cloneFrom(8596);
				npc.name = "Lil' destructor";
				npc.actions = new String[] {null, null, null, null, null};
				npc.visibleOnMinimap = false;
				npc.combatLevel = 0;
				npc.scaleXY = 25;
				npc.scaleZ = 25;
				npc.size = 1;
				break;
			case 1340:
				npc.cloneFrom(8597);
				npc.name = "Lil' creator";
				npc.actions = new String[] {null, null, null, null, null};
				npc.visibleOnMinimap = false;
				npc.combatLevel = 0;
				npc.scaleXY = 25;
				npc.scaleZ = 25;
				npc.size = 1;
				break;
			case 1202:
				npc.cloneFrom(32902);
			String pet3 = "Stray dog";
			npc.name = pet3;
			npc.visibleOnMinimap = false;
			npc.combatLevel = 0;
			npc.size = 1;
				npc.actions = new String[5];
				npc.actions[0] = null;
				npc.scaleXY = 90;
				npc.scaleZ = 90;
				break;
			case 299:
				npc.cloneFrom(31310);
				npc.visibleOnMinimap = false;
				break;
			case 1203:
				npc.cloneFrom(30115);
			String pet4 = "Wolf";
			npc.name = pet4;
			npc.visibleOnMinimap = false;
			npc.combatLevel = 0;
			npc.size = 1;
				npc.actions = new String[5];
				npc.actions[0] = null;
				npc.scaleXY = 50;
				npc.scaleZ = 50;
				break;
			case 1204:
				npc.cloneFrom(31060);
			String pet5 = "Angry bear";
			npc.name = pet5;
			npc.visibleOnMinimap = false;
			npc.combatLevel = 0;
			npc.size = 1;
				npc.actions = new String[5];
				npc.actions[0] = null;
				npc.scaleXY = 40;
				npc.scaleZ = 40;
				break;
			case 1205:
				npc.cloneFrom(6841);
			String pet6 = "Tarantula";
			npc.name = pet6;
			npc.visibleOnMinimap = false;
			npc.combatLevel = 0;
		//	npc.size = 1;
				npc.actions = new String[5];
				npc.actions[0] = null;
				npc.scaleXY = 90;
				npc.scaleZ = 90;
				npc.actions = null;
				break;
			case 537:
				npc.cloneFrom(9939);
			npc.rdc2 = 2292492;
				break;
			case 538:
				npc.cloneFrom(9939);
			npc.rdc2 = 23521;
				break;
			case 539:
				npc.cloneFrom(9939);
			npc.rdc2 = 345261;
				break;
		}

		return npc;
	}

}
