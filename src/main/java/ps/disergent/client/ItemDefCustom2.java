package ps.disergent.client;


public class ItemDefCustom2 {
	
	public static boolean get(ItemDefinition itemDef) {
		int color1 = 7516;
		int color3 = 60;
		int color2 = 56215;
		   switch (itemDef.id) {
			case 767:
				itemDef.name = "Lucky @pr3@Armadyl crossbow";
				 ItemDefinition saracross = ItemDefinition.forID(837);
					itemDef.cloneFrom(saracross);
				//		itemDef.oldschool = false;
				//		itemDef.osrs = true;
					itemDef.spriteScale = 1500;
					//	itemDef.name = "@pr2@Zilyana crossbow";
						itemDef.modelId = 67833;
						itemDef.primaryMaleModel = 67832;
						itemDef.secondaryMaleModel = 67832;
						itemDef.primaryFemaleModel = 67832;
						itemDef.secondaryFemaleModel = 67832;
						itemDef.rdc2 = 8444;
				break;
		   case 2040:
			   itemDef.name = "Protector";
				itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};

				itemDef.modelId = 12675;
				itemDef.primaryMaleModel = 12675;
				itemDef.primaryFemaleModel = 12675;
				itemDef.spriteScale = 2809;
				itemDef.spriteRoll = 78;
				itemDef.spritePitch = 322;
			itemDef.spriteYaw = 0;
			itemDef.spriteTranslateX = -26;
			itemDef.spriteTranslateY = -287;
			itemDef.rdc2  =23562235;
				break;
			
			case 4830:
				itemDef.name = "King black dragon bone";
				ItemDefinition dbone = ItemDefinition.forID(41943);
				itemDef.cloneFrom(dbone);
			itemDef.oldschool = true;
			itemDef.osrs = true;
				itemDef.originalModelColors= new int[] {10};
				itemDef.modifiedModelColors  = new int[] {127};
				break;
			case 4832:
				itemDef.name = "Metallic bone";
				ItemDefinition dbone2 = ItemDefinition.forID(41943);
				itemDef.cloneFrom(dbone2);
			itemDef.oldschool = true;
			itemDef.osrs = true;
				itemDef.originalModelColors= new int[] {10};
				itemDef.modifiedModelColors  = new int[] {127};
				break;
			
			case 6729: 
				itemDef.name = "Ash bone";
				break;
			case 9703:

				   itemDef.name = "Demonic Glaive";
					itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};

					itemDef.modelId = 130927;
					itemDef.primaryMaleModel = 130926;
					itemDef.primaryFemaleModel = 130926;
					itemDef.stackable = false;
					itemDef.spriteScale = 2000;
					itemDef.spriteRoll = 100;
				//	itemDef.rdc2 = 98885;
					break;
			case 4812:
				itemDef.name = "Eternal bone";
				ItemDefinition dbone5 = ItemDefinition.forID(41943);
				itemDef.cloneFrom(dbone5);
			itemDef.oldschool = true;
			itemDef.osrs = true;
				itemDef.originalModelColors= new int[] {10};
				itemDef.modifiedModelColors  = new int[] {127};
				break;
				///
				//
				//
				//
				//
				//
		   case 9491:
				itemDef.name = "Beginner helm";
				ItemDefinition aa1 = ItemDefinition.forID(4716);
				itemDef.cloneFrom(aa1);
				itemDef.modelId = 37000;
				itemDef.primaryMaleModel = 37001;
				itemDef.primaryFemaleModel = 37001;
				itemDef.spriteRoll = 40;
				itemDef.spritePitch = 10;
				itemDef.spriteScale = 1000;
				itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};

				itemDef.originalModelColors= new int[] {10, color1, color1, color1};
				itemDef.modifiedModelColors  = new int[] {53714, 5055, 3774, 3756};
			//	itemDef.oldschool = false;
				break;
		  
		   case 3190:
			   itemDef.name = "Staff (wind strike)";
			   ItemDefinition mage01 = ItemDefinition.forID(31379);
				itemDef.cloneFrom(mage01);
				itemDef.spriteId = 12111;
				break;
		   case 3192:
			   itemDef.name = "Staff (water strike)";
			   ItemDefinition mage02 = ItemDefinition.forID(31379);
				itemDef.cloneFrom(mage02);
				itemDef.spriteId = 52499;
				break;
		   case 3194:
			   itemDef.name = "Staff (earth strike)";
			   ItemDefinition mage03 = ItemDefinition.forID(31379);
				itemDef.cloneFrom(mage03);
				itemDef.spriteId = 52500;
				break;
		   case 3196:
			   itemDef.name = "Staff (fire strike)";
			   ItemDefinition mage04 = ItemDefinition.forID(31379);
				itemDef.cloneFrom(mage04);
				itemDef.spriteId = 52501;
				break;
		   case 1810:		
			   itemDef.name = "Black party icon";
			   itemDef.itemActions = new String[5];
				itemDef.itemActions[1] = "Equip";
				itemDef.itemActions[4] = "Drop";
			   itemDef.modelId = 13994;
			   itemDef.primaryFemaleModel = 13994;
			   itemDef.primaryMaleModel = 13994;
				itemDef.originalModelColors= new int[] {0};
				itemDef.modifiedModelColors  = new int[] {11089};
				itemDef.spriteScale = 3300;
				itemDef.spritePitch = 113;
				itemDef.spriteRoll = 426;
				itemDef.spriteTranslateX = 0;
				itemDef.spriteTranslateY = 0;
			   break;
		   case 1811:		
			   itemDef.name = "Blue party icon";
			   itemDef.itemActions = new String[5];
				itemDef.itemActions[1] = "Equip";
				itemDef.itemActions[4] = "Drop";
			   itemDef.modelId = 13994;
			   itemDef.primaryFemaleModel = 13994;
			   itemDef.primaryMaleModel = 13994;
				itemDef.originalModelColors= new int[] {-21568};
				itemDef.modifiedModelColors  = new int[] {11089};
				itemDef.spriteScale = 3300;
				itemDef.spritePitch = 113;
				itemDef.spriteRoll = 426;
				itemDef.spriteTranslateX = 0;
				itemDef.spriteTranslateY = 0;
			   break;
		   case 1812:		
			   itemDef.name = "Green party icon";
			   itemDef.itemActions = new String[5];
				itemDef.itemActions[1] = "Equip";
				itemDef.itemActions[4] = "Drop";
			   itemDef.modelId = 13994;
			   itemDef.primaryFemaleModel = 13994;
			   itemDef.primaryMaleModel = 13994;
				itemDef.originalModelColors= new int[] {22464};
				itemDef.modifiedModelColors  = new int[] {11089};
				itemDef.spriteScale = 3300;
				itemDef.spritePitch = 113;
				itemDef.spriteRoll = 426;
				itemDef.spriteTranslateX = 0;
				itemDef.spriteTranslateY = 0;
			   break;
		   case 1814:		
			   itemDef.name = "Red party icon";
			   itemDef.itemActions = new String[5];
				itemDef.itemActions[1] = "Equip";
				itemDef.itemActions[4] = "Drop";
			   itemDef.modelId = 13994;
			   itemDef.primaryFemaleModel = 13994;
			   itemDef.primaryMaleModel = 13994;
				itemDef.originalModelColors= new int[] {926};
				itemDef.modifiedModelColors  = new int[] {11089};
				itemDef.spriteScale = 3300;
				itemDef.spritePitch = 113;
				itemDef.spriteRoll = 426;
				itemDef.spriteTranslateX = 0;
				itemDef.spriteTranslateY = 0;
			   break;
		   case 1815:		
			   itemDef.name = "Yellow party icon";
			   itemDef.itemActions = new String[5];
				itemDef.itemActions[1] = "Equip";
				itemDef.itemActions[4] = "Drop";
			   itemDef.modelId = 13994;
			   itemDef.primaryFemaleModel = 13994;
			   itemDef.primaryMaleModel = 13994;
				itemDef.originalModelColors= new int[] {11200};
				itemDef.modifiedModelColors  = new int[] {11089};
				itemDef.spriteScale = 3300;
				itemDef.spritePitch = 113;
				itemDef.spriteRoll = 426;
				itemDef.spriteTranslateX = 0;
				itemDef.spriteTranslateY = 0;
			   break;
		   case 1816:		
			   itemDef.name = "White party icon";
			   itemDef.itemActions = new String[5];
				itemDef.itemActions[1] = "Equip";
				itemDef.itemActions[4] = "Drop";
			   itemDef.modelId = 13994;
			   itemDef.primaryFemaleModel = 13994;
			   itemDef.primaryMaleModel = 13994;
				itemDef.originalModelColors= new int[] {127};
				itemDef.modifiedModelColors  = new int[] {11089};
				itemDef.spriteScale = 3300;
				itemDef.spritePitch = 113;
				itemDef.spriteRoll = 426;
				itemDef.spriteTranslateX = 0;
				itemDef.spriteTranslateY = 0;
			   break;
		   case 1817:		
			   itemDef.name = "Purple party icon";
			   itemDef.itemActions = new String[5];
				itemDef.itemActions[1] = "Equip";
				itemDef.itemActions[4] = "Drop";
			   itemDef.modelId = 13994;
			   itemDef.primaryFemaleModel = 13994;
			   itemDef.primaryMaleModel = 13994;
				itemDef.originalModelColors= new int[] {-14400};
				itemDef.modifiedModelColors  = new int[] {11089};
				itemDef.spriteScale = 3300;
				itemDef.spritePitch = 113;
				itemDef.spriteRoll = 426;
				itemDef.spriteTranslateX = 0;
				itemDef.spriteTranslateY = 0;
			   break;
		   case 601:		
			   itemDef.name = "Black party wings";
			   itemDef.itemActions = new String[5];
				itemDef.itemActions[1] = "Equip";
				itemDef.itemActions[4] = "Drop";
			   itemDef.modelId = 13992;
			   itemDef.primaryFemaleModel = 13993;
			   itemDef.primaryMaleModel = 13993;
				itemDef.originalModelColors= new int[] {0,0};
				itemDef.modifiedModelColors  = new int[] {70, 31830};
				itemDef.spriteScale = 2357;
				itemDef.spritePitch = 565;
				itemDef.spriteRoll = 1383;
				itemDef.spriteTranslateX = 0;
				itemDef.spriteTranslateY = 0;
			   break;
		   case 2885:		
			   itemDef.name = "Black party wings";
			   itemDef.itemActions = new String[5];
				itemDef.itemActions[1] = "Equip";
				itemDef.itemActions[4] = "Drop";
			   itemDef.modelId = 70961;
			   itemDef.primaryFemaleModel = 70962;
			   itemDef.primaryMaleModel = 70962;
	
				itemDef.spriteScale = 2200;
				itemDef.spritePitch = 200;
				itemDef.spriteRoll = 1800;
				itemDef.spriteTranslateX = 0;
				itemDef.spriteTranslateY = 0;
				itemDef.originalModelColors= new int[] {0,0};
				itemDef.modifiedModelColors  = new int[] {70, 31830};
			   break;
		   case 2886:		
			   itemDef.name = "Black party wings";
			   itemDef.itemActions = new String[5];
				itemDef.itemActions[1] = "Equip";
				itemDef.itemActions[4] = "Drop";
			   itemDef.modelId = 70961;
			   itemDef.primaryFemaleModel = 70962;
			   itemDef.primaryMaleModel = 70962;
			
				itemDef.spriteScale = 2357;
				itemDef.spritePitch = 565;
				itemDef.spriteRoll = 1383;
				itemDef.spriteTranslateX = 0;
				itemDef.spriteTranslateY = 0;
				itemDef.rdc2 = 20259;//green
			   break;
		   case 2887:		
			   itemDef.name = "Black party wings";
			   itemDef.itemActions = new String[5];
				itemDef.itemActions[1] = "Equip";
				itemDef.itemActions[4] = "Drop";
			   itemDef.modelId = 70961;
			   itemDef.primaryFemaleModel = 70962;
			   itemDef.primaryMaleModel = 70962;
			
				itemDef.spriteScale = 2357;
				itemDef.spritePitch = 565;
				itemDef.spriteRoll = 1383;
				itemDef.spriteTranslateX = 0;
				itemDef.spriteTranslateY = 0;
				itemDef.rdc2 = 104302;
			   break;
		   case 2888:		
			   itemDef.name = "Loyalty wings (cosmetic)";
			   itemDef.itemActions = new String[5];
				itemDef.itemActions[1] = "Equip";
				itemDef.itemActions[4] = "Drop";
			   itemDef.modelId = 70961;
			   itemDef.primaryFemaleModel = 70962;
			   itemDef.primaryMaleModel = 70962;
			
				itemDef.spriteScale = 3000;
				itemDef.spritePitch = 500;
				itemDef.spriteRoll = 300;
				itemDef.spriteTranslateX = 0;
				itemDef.spriteTranslateY = 0;
				itemDef.rdc2 = 1924;
			   break;
		   case 2884:		
			   itemDef.name = "Black party wings";
			   itemDef.itemActions = new String[5];
				itemDef.itemActions[1] = "Equip";
				itemDef.itemActions[4] = "Drop";
			   itemDef.modelId = 70961;
			   itemDef.primaryFemaleModel = 70962;
			   itemDef.primaryMaleModel = 70962;
			
				itemDef.spriteScale = 2357;
				itemDef.spritePitch = 565;
				itemDef.spriteRoll = 1383;
				itemDef.spriteTranslateX = 0;
				itemDef.spriteTranslateY = 0;
				itemDef.rdc2 =29529;
			   break;
		   case 602:		
			   itemDef.name = "Blue party wings";
			   itemDef.itemActions = new String[5];
				itemDef.itemActions[1] = "Equip";
				itemDef.itemActions[4] = "Drop";
			   itemDef.modelId = 13992;
			   itemDef.primaryFemaleModel = 13993;
			   itemDef.primaryMaleModel = 13993;
				itemDef.originalModelColors= new int[] {-21568,-21568};
				itemDef.modifiedModelColors  = new int[] {70, 31830};
				itemDef.spriteScale = 2357;
				itemDef.spritePitch = 565;
				itemDef.spriteRoll = 1383;
				itemDef.spriteTranslateX = 0;
				itemDef.spriteTranslateY = 0;
			   break;
		   case 603:		
			   itemDef.name = "Purple party wing wings";
			   itemDef.itemActions = new String[5];
				itemDef.itemActions[1] = "Equip";
				itemDef.itemActions[4] = "Drop";
			   itemDef.modelId = 13992;
			   itemDef.primaryFemaleModel = 13993;
			   itemDef.primaryMaleModel = 13993;
				itemDef.originalModelColors= new int[] {-14400,-14400};
				itemDef.modifiedModelColors  = new int[] {70, 31830};
				itemDef.spriteScale = 2357;
				itemDef.spritePitch = 565;
				itemDef.spriteRoll = 1383;
				itemDef.spriteTranslateX = 0;
				itemDef.spriteTranslateY = 0;
			   break;
		   case 604:		
			   itemDef.name = "Green party wings";
			   itemDef.itemActions = new String[5];
				itemDef.itemActions[1] = "Equip";
				itemDef.itemActions[4] = "Drop";
			   itemDef.modelId = 13992;
			   itemDef.primaryFemaleModel = 13993;
			   itemDef.primaryMaleModel = 13993;
				itemDef.originalModelColors= new int[] {22464,22464};
				itemDef.modifiedModelColors  = new int[] {70, 31830};
				itemDef.spriteScale = 2357;
				itemDef.spritePitch = 565;
				itemDef.spriteRoll = 1383;
				itemDef.spriteTranslateX = 0;
				itemDef.spriteTranslateY = 0;
			   break;
		   case 605:		
			   itemDef.name = "Red party wings";
			   itemDef.itemActions = new String[5];
				itemDef.itemActions[1] = "Equip";
				itemDef.itemActions[4] = "Drop";
			   itemDef.modelId = 13992;
			   itemDef.primaryFemaleModel = 13993;
			   itemDef.primaryMaleModel = 13993;
				itemDef.originalModelColors= new int[] {926,926};
				itemDef.modifiedModelColors  = new int[] {70, 31830};
				itemDef.spriteScale = 2357;
				itemDef.spritePitch = 565;
				itemDef.spriteRoll = 1383;
				itemDef.spriteTranslateX = 0;
				itemDef.spriteTranslateY = 0;
			   break;
		   case 606:		
			   itemDef.name = "Yellow party wings";
			   itemDef.itemActions = new String[5];
				itemDef.itemActions[1] = "Equip";
				itemDef.itemActions[4] = "Drop";
			   itemDef.modelId = 13992;
			   itemDef.primaryFemaleModel = 13993;
			   itemDef.primaryMaleModel = 13993;
				itemDef.originalModelColors= new int[] {11200,11200};
				itemDef.modifiedModelColors  = new int[] {70, 31830};
				itemDef.spriteScale = 2357;
				itemDef.spritePitch = 565;
				itemDef.spriteRoll = 1383;
				itemDef.spriteTranslateX = 0;
				itemDef.spriteTranslateY = 0;
			   break;
		   case 609:		
			   itemDef.name = "White party wings";
			   itemDef.itemActions = new String[5];
				itemDef.itemActions[1] = "Equip";
				itemDef.itemActions[4] = "Drop";
			   itemDef.modelId = 13992;
			   itemDef.primaryFemaleModel = 13993;
			   itemDef.primaryMaleModel = 13993;
				itemDef.originalModelColors= new int[] {127,127};
				itemDef.modifiedModelColors  = new int[] {70, 31830};
				itemDef.spriteScale = 2357;
				itemDef.spritePitch = 565;
				itemDef.spriteRoll = 1383;
				itemDef.spriteTranslateX = 0;
				itemDef.spriteTranslateY = 0;
			   break;
		   case 599:		
			   itemDef.name = "Cyan party wings";
			   itemDef.itemActions = new String[5];
				itemDef.itemActions[1] = "Equip";
				itemDef.itemActions[4] = "Drop";
			   itemDef.modelId = 13992;
			   itemDef.primaryFemaleModel = 13993;
			   itemDef.primaryMaleModel = 13993;
				itemDef.originalModelColors= new int[] {33498,33498};
				itemDef.modifiedModelColors  = new int[] {70, 31830};
				itemDef.spriteScale = 2357;
				itemDef.spritePitch = 565;
				itemDef.spriteRoll = 1383;
				itemDef.spriteTranslateX = 0;
				itemDef.spriteTranslateY = 0;
			   break;
		   case 9492:
				itemDef.name = "Beginner body";
				ItemDefinition aa2 = ItemDefinition.forID(13911);
				itemDef.cloneFrom(aa2);
				itemDef.modelId = 37002;
				itemDef.primaryMaleModel = 37003;
				itemDef.primaryFemaleModel = 37003;
		itemDef.spriteTranslateY = 5;
		itemDef.spriteTranslateX = 0;
		itemDef.spriteScale = 1700;
		itemDef.itemActions = new String[5];
		itemDef.itemActions[1] = "Wear";
		itemDef.itemActions[4] = "Drop";
		itemDef.originalModelColors= new int[] {10, color1, color1, color1};
		itemDef.modifiedModelColors  = new int[] {53714, 5055, 3774, 3756};
				break;
			
			case 9493:
				itemDef.name = "Beginner legs";
				ItemDefinition aa3 = ItemDefinition.forID(13917);
				itemDef.cloneFrom(aa3);
				itemDef.modelId = 37004;
				itemDef.spriteScale = 2000;
				itemDef.primaryMaleModel = 37005;
				itemDef.primaryFemaleModel = 37005;
				itemDef.spriteTranslateY = 5;
				
				itemDef.itemActions = new String[5];
				itemDef.itemActions[1] = "Wear";
				itemDef.itemActions[4] = "Drop";
				itemDef.originalModelColors= new int[] {10, color1, color1, color1};
				itemDef.modifiedModelColors  = new int[] {53714, 5055, 3774, 3756};
				break;
			case 40822:
				itemDef.name = "Apprentice body";
				itemDef.modifiedModelColors  = new int[] {5409, 5285, 5400, 5289, 3226, 5404, 5293};
				itemDef.originalModelColors= new int[] {10, 20, 30, 10,20,30,10};
				break;
			case 40824:
				itemDef.name = "Apprentice legs";
				itemDef.modifiedModelColors  = new int[] {5409, 5285, 5400, 5289, 3226, 5404, 5293};
				itemDef.originalModelColors= new int[] {10, 20, 30, 10,20,30,10};
				break;
			case 10796:
				itemDef.name = "Apprentice hat";
				itemDef.modifiedModelColors  = new int[] {15009, 15252, 17294, 4003, 922};
				itemDef.originalModelColors= new int[] {10, 20, 30, 10357,10357};
				break;
			case 39706:
				itemDef.name = "Apprentice arrows";
				itemDef.modifiedModelColors  = new int[] {926, 61, 5012, 57};
				itemDef.originalModelColors= new int[] {30, 20, 55,45};
				break;
			case 39703:
				itemDef.name = "Apprentice sword";
				itemDef.modifiedModelColors  = new int[] {11200, 5010, 61};
				itemDef.originalModelColors= new int[] {20, 10, 55};
				break;
			case 50553:
				itemDef.name = "Apprentice wand";
				itemDef.modifiedModelColors  = new int[] {4626, 664, 4760, 11028, 14100, 11160};
				itemDef.originalModelColors= new int[] {20, 30, 40, 55,55,55};
				break;
			case 39705:
				itemDef.name = "Dragon shortbow";
				itemDef.modifiedModelColors  = new int[] {11200, 6674, 61};
				itemDef.originalModelColors= new int[] {949, 949, 61};
				break;
			case 14287:
				ItemDefinition magicsword = ItemDefinition.forID(39703);
				itemDef.cloneFrom(magicsword);
				itemDef.name = "Magic sword";
				itemDef.modifiedModelColors  = new int[] {11200, 5010, 61};
				itemDef.originalModelColors= new int[] {20, 10, 55};
				
				break;
			case 14297:
				ItemDefinition magicwand = ItemDefinition.forID(50553);
				itemDef.cloneFrom(magicwand);
				itemDef.name = "Magic wand";
				itemDef.modifiedModelColors  = new int[] {4626, 664, 4760, 11028, 14100, 11160};
				itemDef.originalModelColors= new int[] {20, 30, 40, 55,55,55};
				break;
			case 14192:
				ItemDefinition magicbow = ItemDefinition.forID(39705);
				itemDef.cloneFrom(magicbow);
				itemDef.name = "Magic shortbow";
				itemDef.modifiedModelColors  = new int[] {11200, 6674, 61};
				itemDef.originalModelColors= new int[] {20, 20, 55};
				break;
			case 758:
				itemDef.name = "Sigil of luck (weak)";
				itemDef.itemActions = new String[] {null, "Wear", null, null, "Destroy"};
				itemDef.spriteId = 50041; //
				break;
			case 759:
				itemDef.name = "Sigil of tormented (weak)";
				itemDef.itemActions = new String[] {null, "Wear", null, null, "Destroy"};
				itemDef.spriteId = 50045; //
				break;
			case 770:
				itemDef.name = "Sigil of gatestone (weak)";
				itemDef.itemActions = new String[] {null, "Wear", null, null, "Destroy"};
				itemDef.spriteId = 50044; //
				break;
			case 761:
				itemDef.name = "Sigil of health (weak)";
				itemDef.itemActions = new String[] {null, "Wear", null, null, "Destroy"};
				itemDef.spriteId = 50043; //
				break;
			case 762:
				itemDef.name = "Sigil of anguish (weak)";
				itemDef.itemActions = new String[] {null, "Wear", null, null, "Destroy"};
				itemDef.spriteId = 50042; //
				break;
			case 763:
				itemDef.name = "Sigil of fury (weak)";
				itemDef.itemActions = new String[] {null, "Wear", null, null, "Destroy"};
				itemDef.spriteId = 50040; //
				break;
			case 764:
				itemDef.name = "Sigil of champion (weak)";
				itemDef.itemActions = new String[] {null, "Wear", null, null, "Destroy"};
				itemDef.spriteId = 50039; //
				break;
			case 765:
				itemDef.name = "Sigil of gold (weak)";
				itemDef.itemActions = new String[] {null, "Wear", null, null, "Destroy"};
				itemDef.spriteId = 50038; //
				break;
			case 769:
				itemDef.name = "Sigil of Experience (weak)";
				itemDef.itemActions = new String[] {null, "Wear", null, null, "Destroy"};
				itemDef.spriteId = 50037; //
				break;
			case 766:
				itemDef.name = "Sigil of luck (common)";
				itemDef.itemActions = new String[] {null, "Wear", null, null, "Destroy"};
				itemDef.spriteId = 50032; //
				break;
			case 794:
				itemDef.name = "Sigil of tormented (common)";
				itemDef.itemActions = new String[] {null, "Wear", null, null, "Destroy"};
				itemDef.spriteId = 50028; //
				break;
			case 795:
				itemDef.name = "Sigil of gatestone (common)";
				itemDef.itemActions = new String[] {null, "Wear", null, null, "Destroy"};
				itemDef.spriteId = 50029; //
				break;
			case 796:
				itemDef.name = "Sigil of health (common)";
				itemDef.itemActions = new String[] {null, "Wear", null, null, "Destroy"};
				itemDef.spriteId = 50030; //
				break;
			case 775:
				itemDef.name = "Sigil of anguish (common)";
				itemDef.itemActions = new String[] {null, "Wear", null, null, "Destroy"};
				itemDef.spriteId = 50031; //
				break;
			case 776:
				itemDef.name = "Sigil of fury (common)";
				itemDef.itemActions = new String[] {null, "Wear", null, null, "Destroy"};
				itemDef.spriteId = 50033; //
				break;
			case 777:
				itemDef.name = "Sigil of champion (common)";
				itemDef.itemActions = new String[] {null, "Wear", null, null, "Destroy"};
				itemDef.spriteId = 50034; //
				break;
			case 778:
				itemDef.name = "Sigil of gold (common)";
				itemDef.itemActions = new String[] {null, "Wear", null, null, "Destroy"};
				itemDef.spriteId = 50035; //
				break;
			case 779:
				itemDef.name = "Sigil of Experience (common)";
				itemDef.itemActions = new String[] {null, "Wear", null, null, "Destroy"};
				itemDef.spriteId = 50036; //
				break;
			case 271:
				itemDef.name = "Custom Pet Token";
				itemDef.itemActions = new String[] {"Spin", null, null, null, "Destroy"};
				itemDef.spriteId = 23061; // what id is 32x32? let me make one reeal quick
				break;
			case 962:
				itemDef.itemActions = new String[] {"Spin", null, null, null, "Destroy"};

				break;
			case 964:
				ItemDefinition crakcer = ItemDefinition.forID(962);
				itemDef.cloneFrom(crakcer);
				itemDef.name = "Halloween cracker";
				itemDef.rdc2 = 15411;
				itemDef.itemActions = new String[] {"Spin", null, null, null, "Destroy"};
break;
			case 17935:
				itemDef.name = "Sorcery Aura";
				itemDef.itemActions = new String[] {null, "Wear", null, null, "Destroy"};
				itemDef.spriteId = 23045; // what id is 32x32? let me make one reeal quick
				break;
			case 17936:
				itemDef.name = "Granite Aura";
				itemDef.itemActions = new String[] {null, "Wear", null, null, "Destroy"};
				itemDef.spriteId = 23050; // what id is 32x32? let me make one reeal quick
				break;
			case 6828:
				itemDef.spriteId = 23173; // what id is 32x32? let me make one reeal quick
				itemDef.itemActions = new String[] {"Spin", null, null, null, "Drop"};
				itemDef.name = "Raid rare chest lottery";
				break;
			case 17937:
				itemDef.name = "Sharp Aura";
				itemDef.itemActions = new String[] {null, "Wear", null, null, "Destroy"};
				itemDef.spriteId = 23051; // what id is 32x32? let me make one reeal quick
				itemDef.name = "Sharp Aura";
				break;
			case 2001:
				itemDef.spriteId = 1558; // what id is 32x32? let me make one reeal quick
				itemDef.itemActions = new String[] {null, null, null, null, "Drop"};
				itemDef.name = "Head Slot";
				break;
		
			case 2003:
				itemDef.spriteId = 1562; // what id is 32x32? let me make one reeal quick
				itemDef.itemActions = new String[] {null, null, null, null, "Drop"};
				itemDef.name = "Body Slot";
				break;
			case 2005:
				itemDef.spriteId = 1557; // what id is 32x32? let me make one reeal quick
				itemDef.itemActions = new String[] {null, null, null, null, "Drop"};
				itemDef.name = "Legs Slot";
				break;
			case 2007:
				itemDef.spriteId = 1561; // what id is 32x32? let me make one reeal quick
				itemDef.itemActions = new String[] {null, null, null, null, "Drop"};
				itemDef.name = "Cape Slot";
				break;
			case 2009:
				itemDef.spriteId = 1554; // what id is 32x32? let me make one reeal quick
				itemDef.itemActions = new String[] {null, null, null, null, "Drop"};
				itemDef.name = "Shield Slot";
				break;
			case 2011:
				itemDef.spriteId = 1553; // what id is 32x32? let me make one reeal quick
				itemDef.itemActions = new String[] {null, null, null, null, "Drop"};
				itemDef.name = "Weapon Slot";
				break;
			case 2013:
				itemDef.spriteId = 1560; // what id is 32x32? let me make one reeal quick
				itemDef.itemActions = new String[] {null, null, null, null, "Drop"};
				itemDef.name = "Boots Slot";
				break;
			case 2015:
				itemDef.spriteId = 1559; // what id is 32x32? let me make one reeal quick
				itemDef.itemActions = new String[] {null, null, null, null, "Drop"};
				itemDef.name = "Glove Slot";
				break;
			case 2017:
				itemDef.spriteId = 1555; // what id is 32x32? let me make one reeal quick
				itemDef.itemActions = new String[] {null, null, null, null, "Drop"};
				itemDef.name = "Ring Slot";
				break;
			case 2019:
				itemDef.spriteId = 1556; // what id is 32x32? let me make one reeal quick
				itemDef.itemActions = new String[] {null, null, null, null, "Drop"};
				itemDef.name = "Amulet Slot";
				break;
			case 9494:
				ItemDefinition aa4 = ItemDefinition.forID(4716);
				itemDef.cloneFrom(aa4);
				itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};

				itemDef.name = "Beginner gloves";
				itemDef.modelId = 37006;
				itemDef.primaryMaleModel = 37007;
				itemDef.primaryFemaleModel = 37007;
				itemDef.spriteTranslateY = 0;
				itemDef.spriteTranslateX = 25;
				itemDef.spriteScale =500;
				itemDef.originalModelColors= new int[] {10, color1, color1, color1};
				itemDef.modifiedModelColors  = new int[] {53714, 5055, 3774, 3756};
				
			break;
			case 9495:
				ItemDefinition aa5 = ItemDefinition.forID(4716);
				
				itemDef.cloneFrom(aa5);
				itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};

				itemDef.modelId = 37008;
				itemDef.primaryMaleModel = 37008;
				itemDef.primaryFemaleModel = 37008;
				itemDef.name = "Beginner boots";
				itemDef.originalModelColors= new int[] {10, color1, color1, color1};
				itemDef.modifiedModelColors  = new int[] {53714, 5055, 3774, 3756};
			break;
			case 9496:
				ItemDefinition aa6 = ItemDefinition.forID(1171);
				itemDef.cloneFrom(aa6);
				itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};

				itemDef.spriteScale = 2000;
				itemDef.modelId = 37009;
				itemDef.primaryMaleModel = 37010;
				itemDef.primaryFemaleModel = 37010;
				itemDef.name = "Beginner shield";
				itemDef.originalModelColors= new int[] {10, color1, color1, color1};
				itemDef.modifiedModelColors  = new int[] {53714, 5055, 3774, 3756};
			break;
			case 9497:
				ItemDefinition aa7 = ItemDefinition.forID(1171);
				itemDef.cloneFrom(aa7);
				itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};

				itemDef.modelId = 37012;
				itemDef.primaryMaleModel = 37011;
				itemDef.primaryFemaleModel = 37011;
				itemDef.name = "Beginner sword";
				itemDef.spriteScale = 1600;
				itemDef.spriteTranslateX = 40;
				itemDef.spriteTranslateY = 100;
				itemDef.originalModelColors= new int[] {10, color1, color1, color1};
				itemDef.modifiedModelColors  = new int[] {53714, 5055, 3774, 3756};
			break;
			case 9498:
				ItemDefinition aa8 = ItemDefinition.forID(1171);
				itemDef.cloneFrom(aa8);
				itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};

				itemDef.modelId = 37012;
				itemDef.primaryMaleModel = 37013;
				itemDef.primaryFemaleModel = 37013;
				itemDef.name = "Wyrm defender";
				itemDef.spriteScale = 1600;
				itemDef.spriteTranslateX = 40;
				itemDef.spriteTranslateY = 100;
				itemDef.originalModelColors= new int[] {10, color1, color1, color1};
				itemDef.modifiedModelColors  = new int[] {53714, 5055, 3774, 3756};
			break;
			case 9499:
				ItemDefinition aa9 = ItemDefinition.forID(1171);
				itemDef.cloneFrom(aa9);
				itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};

				itemDef.modelId = 37014;
				itemDef.primaryMaleModel = 37015;
				itemDef.primaryFemaleModel = 37015;
				itemDef.name = "Beginner staff";
				itemDef.spriteScale = 2100;
				itemDef.spriteTranslateX = 40;
				itemDef.spriteTranslateY = 100;
				itemDef.originalModelColors= new int[] {10, color1, color1, color1};
				itemDef.modifiedModelColors  = new int[] {53714, 5055, 3774, 3756};
			break;
			case 9500:
				ItemDefinition a10 = ItemDefinition.forID(1171);
				itemDef.cloneFrom(a10);
				itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};

				itemDef.modelId = 37016;
				itemDef.primaryMaleModel = 37017;
				itemDef.primaryFemaleModel = 37017;
				itemDef.name = "Beginner bow";
				itemDef.spriteScale = 2500;
				itemDef.spriteRoll = 10;
				itemDef.spriteTranslateX = 20;
				itemDef.spriteTranslateY = -30;
		
			itemDef.originalModelColors= new int[] {10, color1, color1, color1};
				itemDef.modifiedModelColors  = new int[] {53714, 5055, 3774, 3756};
			break;
	
			 case 9501:
					itemDef.name = "Serpent helm";
					ItemDefinition ab1 = ItemDefinition.forID(4716);
					itemDef.cloneFrom(ab1);
					itemDef.modelId = 37018;
					itemDef.primaryMaleModel = 37019;
					itemDef.primaryFemaleModel = 37019;
					itemDef.spriteRoll = 40;
					itemDef.spritePitch = 10;
					itemDef.spriteScale = 1000;
					itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};

					itemDef.originalModelColors= new int[] 
					{color2,color2,color2,color2,color2,color2,color2,color2,color2,color2,color2,color2,color2,color2,color2};
					itemDef.modifiedModelColors  = new int[] 
					{51095, 51098, 51096, 51082,51088,51079, 51083,51094,51085,51095,51087,51091,51086,51089, 51099};
				//	itemDef.oldschool = false;
					break;
			   case 9502:
					itemDef.name = "Serpent body";
					ItemDefinition ab2 = ItemDefinition.forID(13911);
					itemDef.cloneFrom(ab2);
					itemDef.modelId = 37020;
					itemDef.primaryMaleModel = 37021;
					itemDef.primaryFemaleModel = 37021;
			itemDef.spriteTranslateY = 5;
			itemDef.spriteTranslateX = 0;
			itemDef.spriteScale = 1700;
			itemDef.itemActions = new String[5];
			itemDef.itemActions[1] = "Wear";
			itemDef.itemActions[4] = "Drop";
			itemDef.originalModelColors= new int[] 
					{color2,color2,color2,color2,color2,color2,color2,color2,color2,color2,color2,color2,color2,color2,color2,color2,
							color2,color2,color2,color2,color2,color2,color2,color2,color2,color2,color2,color2,color2,color2,color2,color2};
					itemDef.modifiedModelColors  = new int[] 
					{51094,51100, 51101, 51092,51095,51090,51091, 51098, 51096, 51082,51088,51079, 51083,51094,51085,51095,51087,51091,51086,51089, 51099
							,51114, 51111, 51106, 51097, 51105, 51108, 51099, 51112, 51109,51086,51081};
				//
					break;
				
			
				case 9503:
					itemDef.name = "Serpent legs";
					ItemDefinition ab3 = ItemDefinition.forID(13917);
					itemDef.cloneFrom(ab3);
					itemDef.spriteScale = 2000;
					//
					itemDef.modelId = 37022;
					itemDef.primaryMaleModel = 37023;
					itemDef.primaryFemaleModel = 37023;
					itemDef.spriteTranslateY = 5;
					
					itemDef.itemActions = new String[5];
					itemDef.itemActions[1] = "Wear";
					itemDef.itemActions[4] = "Drop";
					itemDef.originalModelColors= new int[] 
							{color2,color2,color2,color2,color2,color2,color2,color2,color2,color2,color2,color2,color2,color2,color2,color2,
									color2,color2,color2,color2,color2,color2,color2,color2,color2,color2,color2,color2,color2,color2,color2,color2};
							itemDef.modifiedModelColors  = new int[] 
							{51094,51100, 51101, 51092,51095,51090,51091, 51098, 51096, 51082,51088,51079, 51083,51094,51085,51095,51087,51091,51086,51089, 51099
									,51114, 51111, 51106, 51097, 51105, 51108, 51099, 51112, 51109,51086,51081};
						//
					break;
				
				case 9504:
					ItemDefinition ab4 = ItemDefinition.forID(4716);
					itemDef.cloneFrom(ab4);
					itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};

					itemDef.name = "Serpent gloves";
					itemDef.modelId = 37024;
					itemDef.primaryMaleModel = 37025;
					itemDef.primaryFemaleModel = 37025;
					itemDef.spriteTranslateY = 0;
					itemDef.spriteTranslateX = -8;
					itemDef.spriteScale =1000;
					itemDef.originalModelColors= new int[] 
							{color2,color2,color2,color2,color2,color2,color2,color2,color2,color2,color2,color2,color2,color2,color2,color2,
									color2,color2,color2,color2,color2,color2,color2,color2,color2,color2,color2,color2,color2,color2,color2,color2};
							itemDef.modifiedModelColors  = new int[] 
							{51094,51100, 51101, 51092,51095,51090,51091, 51098, 51096, 51082,51088,51079, 51083,51094,51085,51095,51087,51091,51086,51089, 51099
									,51114, 51111, 51106, 51097, 51105, 51108, 51099, 51112, 51109,51086,51081};
						//
				break;
				case 9505:
					ItemDefinition ab5 = ItemDefinition.forID(4716);
					
					itemDef.cloneFrom(ab5);
					itemDef.modelId = 37008;
					itemDef.primaryMaleModel = 37008;
					itemDef.primaryFemaleModel = 37008;
					itemDef.name = "Beginner boots";
					itemDef.originalModelColors= new int[] {color2, color2, color2, color2};
					itemDef.modifiedModelColors  = new int[] {53714, 5055, 3774, 3756};
				break;
				case 9506:
					ItemDefinition ab9 = ItemDefinition.forID(1171);
					itemDef.cloneFrom(ab9);
					itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};

					itemDef.modelId = 37027;
					itemDef.primaryMaleModel = 37028;
					itemDef.primaryFemaleModel = 37028;
					itemDef.name = "Serpent spear";
					itemDef.spriteScale = 2100;
					itemDef.spriteTranslateX = 40;
					itemDef.spriteTranslateY = 100;
					itemDef.originalModelColors= new int[] 
							{color2,color2,color2,color2,color2,color2,color2,color2,color2,color2,color2,color2,color2,color2,color2,color2,
									color2,color2,color2,color2,color2,color2,color2,color2,color2,color2,color2,color2,color2,color2,color2,color2};
							itemDef.modifiedModelColors  = new int[] 
							{51094,51100, 51103, 51092,51095,51090,51091, 51098, 51096, 51082,51088,51079, 51083,51094,51085,51095,51087,51091,51086,51089, 51099
									,51114, 51111, 51106, 51097, 51105, 51108, 51099, 51112, 51109,51086,51081};
						//
				break;
				case 9507:
					itemDef.name = "Serpent cape";
					ItemDefinition ab10 = ItemDefinition.forID(1052);
					itemDef.cloneFrom(ab10);
					itemDef.modelId = 37029;
					itemDef.primaryMaleModel = 37030;
					itemDef.primaryFemaleModel = 37030;
					itemDef.spriteTranslateY = -5;
					itemDef.itemActions = new String[5];
					itemDef.itemActions[1] = "Wear";
					itemDef.itemActions[4] = "Drop";
					itemDef.originalModelColors= new int[] 
							{color2,color2,color2,color2,color2,color2,color2,color2,color2,color2,color2,color2,color2,color2,color2,color2,
									color2,color2,color2,color2,color2,color2,color2,color2,color2,color2,color2,color2,color2,color2,color2,color2};
							itemDef.modifiedModelColors  = new int[] 
							{51094,49079, 50097, 51092,51095,51090,51091, 51098, 51096, 51082,51088,51079, 51083,51094,51085,51095,51087,51091,51086,51089, 51099
									,51114, 51111, 51106, 51097, 51105, 51108, 51099, 51112, 51109,51086,51081};
						//
					itemDef.spriteScale = 2000;
					
					break;
				  case 8940:
						itemDef.name = "Hopper helm";
						ItemDefinition ac1 = ItemDefinition.forID(4716);
						itemDef.cloneFrom(ac1);
						itemDef.modelId = 37031;
						itemDef.primaryMaleModel = 37032;
						itemDef.primaryFemaleModel = 37032;
						itemDef.spriteRoll = 40;
						itemDef.spritePitch = 10;
						itemDef.spriteScale = 1000;
						itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};

						itemDef.originalModelColors= new int[] {10, color3, color3, color3};
						itemDef.modifiedModelColors  = new int[] {53714, 5055, 3774, 3756};
					//	itemDef.oldschool = false;
						break;
				   case 8941:
						itemDef.name = "Hopper body";
						ItemDefinition ac2 = ItemDefinition.forID(13911);
						itemDef.cloneFrom(ac2);
						itemDef.modelId = 37033;
						itemDef.primaryMaleModel = 37034;
						itemDef.primaryFemaleModel = 37034;
				itemDef.spriteTranslateY = 5;
				itemDef.spriteTranslateX = 0;
				itemDef.spriteScale = 1700;
				itemDef.itemActions = new String[5];
				itemDef.itemActions[1] = "Wear";
				itemDef.itemActions[4] = "Drop";
				itemDef.originalModelColors= new int[] {10, color3, color3, color3};
				itemDef.modifiedModelColors  = new int[] {53714, 5055, 3774, 3756};
						break;
					
					
					case 8942:
						itemDef.name = "Hopper legs";
						ItemDefinition ac3 = ItemDefinition.forID(13917);
						itemDef.cloneFrom(ac3);
						itemDef.modelId = 37035;
						itemDef.spriteScale = 2000;
						itemDef.primaryMaleModel = 37036;
						itemDef.primaryFemaleModel = 37036;
						itemDef.spriteTranslateY = 5;
						
						itemDef.itemActions = new String[5];
						itemDef.itemActions[1] = "Wear";
						itemDef.itemActions[4] = "Drop";
						itemDef.originalModelColors= new int[] {10, color3, color3, color3};
						itemDef.modifiedModelColors  = new int[] {53714, 5055, 3774, 3756};
						break;
					case 4178:
						ItemDefinition vinew = ItemDefinition.forID(4151);
						itemDef.cloneFrom(vinew);
						itemDef.name = "Abyssal vine whip";
						itemDef.modelId = 70788;
						itemDef.primaryMaleModel = 70787;
						itemDef.secondaryMaleModel = 70787;
						itemDef.primaryFemaleModel = 70786;	
						itemDef.secondaryFemaleModel = 70786;	
						itemDef.spriteTranslateX = 10;
						itemDef.oldschool = false;
						itemDef.osrs = false;
						 ItemDefinition.recolorSplitThirds(itemDef, ItemDefinition.lblue,  ItemDefinition.pink, ItemDefinition.lblue);
						//ItemDefinition.recolorByGroups(itemDef, new int[] {1, 58000}, 53714);

						itemDef.itemActions = new String[] {null, "Wield", null, null, "Drop"};

						   break;
					case 8197:
						ItemDefinition torva3 = ItemDefinition.forID(14008);
						itemDef.cloneFrom(torva3);
								itemDef.name = "Torviciar full helm";
								itemDef.modelId = 70410;
								itemDef.primaryMaleModel = 70409;
								itemDef.secondaryMaleModel = 70409;
								itemDef.primaryFemaleModel = 70409;	
								itemDef.secondaryFemaleModel = 70409;	
								itemDef.spriteScale = 700;
								itemDef.spriteRoll = 100;
								itemDef.spriteTranslateX = 0;
							itemDef.spriteTranslateY = -5;
							itemDef.modifiedModelColors = new int[] {40};
							itemDef.originalModelColors = new int[] {77};
								break;
						case 8198:
							itemDef.name = "Torviciar body";
							ItemDefinition predator_body = ItemDefinition.forID(13911);
							itemDef.cloneFrom(predator_body);
							itemDef.modelId = 42210;
							itemDef.primaryMaleModel = 42211;
							itemDef.primaryFemaleModel = 42211;
						itemDef.spriteTranslateY = -11;
						itemDef.itemActions = new String[5];
						itemDef.itemActions[1] = "Wear";
						itemDef.itemActions[4] = "Drop";
						itemDef.originalModelColors = new int[1];
						itemDef.originalModelColors[0] = 77;
						itemDef.modifiedModelColors = new int[1];
						itemDef.modifiedModelColors[0] = 51;
								break;
						case 8199:
						ItemDefinition torva5 = ItemDefinition.forID(14010);
						itemDef.cloneFrom(torva5);
								itemDef.name = "Torviciar platelegs";
								itemDef.modelId = 70406;
								itemDef.primaryMaleModel = 70405;
								itemDef.secondaryMaleModel = 70405;
								itemDef.primaryFemaleModel = 70405;	
								itemDef.secondaryFemaleModel = 70405;	
								itemDef.spriteScale = 1800;
							itemDef.spriteTranslateX = 0;
							itemDef.spriteTranslateY = 10;
							itemDef.modifiedModelColors = new int[] {40};
							itemDef.originalModelColors = new int[] {77};
								break;
						case 8200:
						ItemDefinition jno1 = ItemDefinition.forID(4716);
						itemDef.cloneFrom(jno1);
								itemDef.name = "Pernasori helmet";
								itemDef.modelId = 70400;
								itemDef.primaryMaleModel = 70399;
								itemDef.secondaryMaleModel = 70399;
								itemDef.primaryFemaleModel = 70399;	
								itemDef.secondaryFemaleModel = 70399;	
								itemDef.spriteScale = 700;
								itemDef.spriteRoll = 100;
								itemDef.spriteTranslateX = 0;
							itemDef.spriteTranslateY = -5;
							itemDef.modifiedModelColors = new int[] {40};
							itemDef.originalModelColors = new int[] {78};
								break;
						case 8201:
						ItemDefinition jno2 = ItemDefinition.forID(13911);
						itemDef.cloneFrom(jno2);
								itemDef.name = "Pernasori chestplate";
								itemDef.modelId = 70398;
								itemDef.primaryMaleModel = 70397;
								itemDef.secondaryMaleModel = 70397;
								itemDef.primaryFemaleModel = 70397;	
								itemDef.secondaryFemaleModel = 70397;	
								itemDef.spriteScale = 1275;
							itemDef.spriteTranslateX = 0;
							itemDef.spriteTranslateY = -5;
							itemDef.modifiedModelColors = new int[] {40};
							itemDef.originalModelColors = new int[] {78};
								break;
						case 8202:
						ItemDefinition jno3 = ItemDefinition.forID(14010);
						itemDef.cloneFrom(jno3);
								itemDef.name = "Pernasori chainskirt";
								itemDef.modelId = 70396;
								itemDef.primaryMaleModel = 70395;
								itemDef.secondaryMaleModel = 70395;
								itemDef.primaryFemaleModel = 70395;	
								itemDef.secondaryFemaleModel = 70395;	
								itemDef.spriteScale = 1800;
							itemDef.spriteTranslateX = 0;
							itemDef.spriteTranslateY = 10;
							itemDef.modifiedModelColors = new int[] {40};
							itemDef.originalModelColors = new int[] {78};
								break;
						case 8203:
						ItemDefinition jno5 = ItemDefinition.forID(1191);
						itemDef.cloneFrom(jno5);
								itemDef.name = "Pernasori shield";
								itemDef.modelId = 70394;
								itemDef.primaryMaleModel = 70393;
								itemDef.secondaryMaleModel = 70393;
								itemDef.primaryFemaleModel = 70393;	
								itemDef.secondaryFemaleModel = 70393;	
								itemDef.spriteScale = 1800;
							itemDef.spriteTranslateX = 0;
							itemDef.spriteTranslateY = 10;
							itemDef.modifiedModelColors = new int[] {40};
							itemDef.originalModelColors = new int[] {78};
								break;
						case 8204:
							ItemDefinition jno51 = ItemDefinition.forID(4129);
							itemDef.cloneFrom(jno51);
									itemDef.name = "Torviciar boots";
									itemDef.modelId = 70392;
									itemDef.primaryMaleModel = 70392;
									itemDef.secondaryMaleModel = 70392;
									itemDef.primaryFemaleModel = 70392;	
									itemDef.secondaryFemaleModel = 70392;	
							//		itemDef.spriteScale = 1800;
									itemDef.spriteTranslateX = 4;
									itemDef.spriteTranslateY = -10;
									itemDef.spriteScale = 720;
								itemDef.modifiedModelColors = new int[] {40};
								itemDef.originalModelColors = new int[] {77};
									break;
						case 8205:
							ItemDefinition jno511 = ItemDefinition.forID(4129);
							itemDef.cloneFrom(jno511);
									itemDef.name = "Ancestrix boots";
									itemDef.modelId = 70392;
									itemDef.primaryMaleModel = 70392;
									itemDef.secondaryMaleModel = 70392;
									itemDef.primaryFemaleModel = 70392;	
									itemDef.secondaryFemaleModel = 70392;	
							//		itemDef.spriteScale = 1800;
									itemDef.spriteTranslateX = 4;
									itemDef.spriteTranslateY = -10;
									itemDef.spriteScale = 720;
								itemDef.modifiedModelColors = new int[] {40};
								itemDef.originalModelColors = new int[] {79};
									break;
						case 8206:
							ItemDefinition jon52 = ItemDefinition.forID(4129);
							itemDef.cloneFrom(jon52);
									itemDef.name = "Pernasori boots";
									itemDef.modelId = 70392;
									itemDef.primaryMaleModel = 70392;
									itemDef.secondaryMaleModel = 70392;
									itemDef.primaryFemaleModel = 70392;	
									itemDef.secondaryFemaleModel = 70392;	
							//		itemDef.spriteScale = 1800;
								itemDef.spriteTranslateX = 4;
								itemDef.spriteTranslateY = -10;
								itemDef.spriteScale = 720;
								itemDef.modifiedModelColors = new int[] {40};
								itemDef.originalModelColors = new int[] {78};
									break;
						case 20048:
							itemDef.name = "Ancestrix helm";
							ItemDefinition predator_helm = ItemDefinition.forID(4716);
							itemDef.cloneFrom(predator_helm);
							itemDef.modelId = 42208;
							itemDef.itemActions = new String[5];
							itemDef.itemActions[1] = "Wear";
							itemDef.itemActions[4] = "Drop";
							itemDef.primaryMaleModel = 42209;
							itemDef.primaryFemaleModel = 42209;
							itemDef.originalModelColors = new int[1];
							itemDef.originalModelColors[0] = 79;
							itemDef.modifiedModelColors = new int[1];
							itemDef.modifiedModelColors[0] = 51;
							
							break;//arlo	
						case 20049:
							itemDef.name = "Ancestrix body";
							ItemDefinition predator_body1 = ItemDefinition.forID(13911);
							itemDef.cloneFrom(predator_body1);
							itemDef.modelId = 42210;
							itemDef.primaryMaleModel = 42211;
							itemDef.primaryFemaleModel = 42211;
						itemDef.spriteTranslateY = -11;
						itemDef.itemActions = new String[5];
						itemDef.itemActions[1] = "Wear";
						itemDef.itemActions[4] = "Drop";
						itemDef.originalModelColors = new int[1];
						itemDef.originalModelColors[0] = 79;
						itemDef.modifiedModelColors = new int[1];
						itemDef.modifiedModelColors[0] = 51;
				//		itemDef.spriteScale = 150;
							break;
						case 20050:
							itemDef.name = "Ancestrix legs";
							ItemDefinition predator_legs = ItemDefinition.forID(13917);
							itemDef.cloneFrom(predator_legs);
							itemDef.modelId = 42212;
							itemDef.primaryMaleModel = 42213;
							itemDef.primaryFemaleModel = 42213;
							itemDef.spriteTranslateY = -5;
							itemDef.itemActions = new String[5];
							itemDef.itemActions[1] = "Wear";
							itemDef.itemActions[4] = "Drop";
							itemDef.originalModelColors = new int[1];
							itemDef.originalModelColors[0] = 79;
							itemDef.modifiedModelColors = new int[1];
							itemDef.modifiedModelColors[0] = 51;
							break;
					case 8943:
						ItemDefinition ac4 = ItemDefinition.forID(4716);
						itemDef.cloneFrom(ac4);
						itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};

						itemDef.name = "Hopper gloves";
						itemDef.modelId = 37037;
						itemDef.primaryMaleModel = 37038;
						itemDef.primaryFemaleModel = 37038;
						itemDef.spriteTranslateY = -10;
						itemDef.spriteTranslateX = -10;
						
						itemDef.spriteScale =500;
				//		itemDef.rdc2= 3256;
					itemDef.originalModelColors= new int[] {10, color3, color3, color3};
						itemDef.modifiedModelColors  = new int[] {53714, 5055, 3774, 3756};
					break;
					case 8944:
						ItemDefinition ac5 = ItemDefinition.forID(4716);
						
						itemDef.cloneFrom(ac5);
						itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};

						itemDef.modelId = 37039;
						itemDef.primaryMaleModel = 37039;
						itemDef.primaryFemaleModel = 37039;
						itemDef.name = "Hopper boots";
						itemDef.originalModelColors= new int[] {10, color3, color3, color3};
						itemDef.modifiedModelColors  = new int[] {10814, 5055, 3774, 3756};
					break;
					case 8945:
						ItemDefinition ac6 = ItemDefinition.forID(1171);
						itemDef.cloneFrom(ac6);
						itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};

						itemDef.spriteScale = 2000;
						itemDef.modelId = 37040;
						itemDef.primaryMaleModel = 37041;
						itemDef.primaryFemaleModel = 37041;
						itemDef.name = "Hopper minigun";
						itemDef.originalModelColors= new int[] {17968, 17968, 17968, color3};
						itemDef.modifiedModelColors  = new int[] {10814, 49246, 64162, 3756};
					break;
					case 623:
						itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
						itemDef.spriteScale = 652;
						itemDef.spritePitch = 200;
							itemDef.spriteRoll = 400;
							itemDef.spriteTranslateX = 5;
							itemDef.spriteTranslateY = 8;
						itemDef.modelId = 37043;
						itemDef.primaryMaleModel = 37044;
						itemDef.primaryFemaleModel = 37044;
						itemDef.name = "Thanos infinity gauntlet";
						break;
					case 610:
						ItemDefinition thano = ItemDefinition.forID(623);
						itemDef.cloneFrom(thano);
						itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
						itemDef.modelId = 37045;
						itemDef.primaryMaleModel = 37046;
						itemDef.primaryFemaleModel = 37046;
						itemDef.name = "Empty gauntlet";
						break;
					case 14459:
						itemDef.name = "Thunder Abyssal whip";
						ItemDefinition whipyellow = ItemDefinition.forID(4151);
						itemDef.cloneFrom(whipyellow);
						itemDef.itemActions = new String[] {null, "Wield", null, null, "Drop"};
						  itemDef.itemActions[3] = "<col=C3C0B2>Upgrade";
						itemDef.modifiedModelColors  = new int[] {528};
						itemDef.originalModelColors= new int[] {12287};
						break;
					case 14458:
						itemDef.name = "Pink Abyssal whip";
						ItemDefinition whippink = ItemDefinition.forID(4151);
						itemDef.cloneFrom(whippink);
						itemDef.itemActions = new String[] {null, "Wield", null, null, "Drop"};
						  itemDef.itemActions[3] = "<col=C3C0B2>Upgrade";
						itemDef.modifiedModelColors  = new int[] {528};
						itemDef.originalModelColors= new int[] {53119};
						break;
					case 14432:
						itemDef.name = "Lime whip";
						ItemDefinition kbdwhip = ItemDefinition.forID(4151);
						itemDef.cloneFrom(kbdwhip);
						itemDef.modelId = 70373;
						itemDef.primaryMaleModel = 70372;
						itemDef.primaryFemaleModel = 70372;
						itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
					//	itemDef.spriteTranslateX = 0;//x
						itemDef.spriteTranslateY = 95;//yz
					//	itemDef.spritePitch = 1000;//rotationy
					///	itemDef.spriteRoll = 368;//rotationx
						itemDef.spriteScale = 1000;//zoom
						itemDef.modifiedModelColors  = new int[] {4,12,31,5,40};
						itemDef.originalModelColors= new int[] {10,10,78,10,78};

					break;
					case 14460:
						itemDef.name = "Icey Abyssal whip";
						ItemDefinition whipcyan = ItemDefinition.forID(4151);
						itemDef.cloneFrom(whipcyan);
						itemDef.itemActions = new String[] {null, "Wield", null, null, "Drop"};
						  itemDef.itemActions[3] = "<col=C3C0B2>Upgrade";
						itemDef.modifiedModelColors  = new int[] {528};
						itemDef.originalModelColors= new int[] {34743};
						break;
					case 14461:
						itemDef.name = "White Abyssal whip";
						ItemDefinition whipwite = ItemDefinition.forID(4151);
						itemDef.cloneFrom(whipwite);
						itemDef.itemActions = new String[] {null, "Wield", null, null, "Drop"};
						  itemDef.itemActions[3] = "<col=C3C0B2>Upgrade";
						itemDef.modifiedModelColors  = new int[] {528};
						itemDef.originalModelColors= new int[] {127};
						break;
					case 14462:
						itemDef.name = "Lava Abyssal whip";
						ItemDefinition whipdino = ItemDefinition.forID(4151);
						itemDef.cloneFrom(whipdino);
						itemDef.itemActions = new String[] {null, "Wield", null, null, "Drop"};
						  itemDef.itemActions[3] = "<col=C3C0B2>Upgrade";
						itemDef.modifiedModelColors  = new int[] {528};
						itemDef.originalModelColors= new int[] {4054};
						break;
					case 14463:
						itemDef.name = "Iron Abyssal whip";
						ItemDefinition whipiron = ItemDefinition.forID(4151);
						itemDef.cloneFrom(whipiron);
						itemDef.itemActions = new String[] {null, "Wield", null, null, "Drop"};
						  itemDef.itemActions[3] = "<col=C3C0B2>Upgrade";
						itemDef.modifiedModelColors  = new int[] {528};
						itemDef.originalModelColors= new int[] {30};
						break;
					case 14464:
						itemDef.name = "Water Abyssal whip";
						ItemDefinition whipsky1 = ItemDefinition.forID(4151);
						itemDef.cloneFrom(whipsky1);
						itemDef.itemActions = new String[] {null, "Wield", null, null, "Drop"};
						  itemDef.itemActions[3] = "<col=C3C0B2>Upgrade";
						itemDef.modifiedModelColors  = new int[] {528};
						itemDef.originalModelColors= new int[] {40638};
						break;
					case 14465:
						itemDef.name = "Voilet Abyssal whip";
						ItemDefinition Purplewhip = ItemDefinition.forID(4151);
						itemDef.cloneFrom(Purplewhip);
						itemDef.itemActions = new String[] {null, "Wield", null, null, "Drop"};
						  itemDef.itemActions[3] = "<col=C3C0B2>Upgrade";
						itemDef.modifiedModelColors  = new int[] {528};
						itemDef.originalModelColors= new int[] {45890};
						break;
					case 14466:
						itemDef.name = "Dragon Abyssal whip";
						ItemDefinition Dragonwhip = ItemDefinition.forID(4151);
						itemDef.cloneFrom(Dragonwhip);
						itemDef.itemActions = new String[] {null, "Wield", null, null, "Drop"};
						  itemDef.itemActions[3] = "<col=C3C0B2>Upgrade";
						itemDef.modifiedModelColors  = new int[] {528};
						itemDef.originalModelColors= new int[] {937};
						break;
					case 14467:
						itemDef.name = "Steel Abyssal whip";
						ItemDefinition darkbluehwup = ItemDefinition.forID(4151);
						itemDef.cloneFrom(darkbluehwup);
						itemDef.itemActions = new String[] {null, "Wield", null, null, "Drop"};
						  itemDef.itemActions[3] = "<col=C3C0B2>Upgrade";
						itemDef.modifiedModelColors= new int[] {528};
						itemDef.originalModelColors  = new int[] {36950};
						break;
					case 14468:
						itemDef.name = "Nature Abyssal whip";
						ItemDefinition naturewhip = ItemDefinition.forID(4151);
						itemDef.cloneFrom(naturewhip);
						itemDef.itemActions = new String[] {null, "Wield", null, null, "Drop"};
						  itemDef.itemActions[3] = "<col=C3C0B2>Upgrade";
						itemDef.modifiedModelColors  = new int[] {528};
						itemDef.originalModelColors= new int[] {22430};
						break;
					case 14469:
						itemDef.name = "Mud Abyssal whip";
						ItemDefinition whiporange = ItemDefinition.forID(4151);
						itemDef.cloneFrom(whiporange);
						itemDef.itemActions = new String[] {null, "Wield", null, null, "Drop"};
						  itemDef.itemActions[3] = "<col=C3C0B2>Upgrade";
						itemDef.modifiedModelColors  = new int[] {528};
						itemDef.originalModelColors= new int[] {8104};
						break;
					case 14470:
						itemDef.name = "Rune Abyssal whip";
						ItemDefinition whiprune = ItemDefinition.forID(4151);
						itemDef.cloneFrom(whiprune);
						itemDef.itemActions = new String[] {null, "Wield", null, null, "Drop"};
						  itemDef.itemActions[3] = "<col=C3C0B2>Upgrade";
						itemDef.modifiedModelColors  = new int[] {528};
						itemDef.originalModelColors= new int[] {36133};
						break;
					case 14471:
						itemDef.name = "Blood orange Abyssal whip";
						ItemDefinition PEachwhip = ItemDefinition.forID(4151);
						itemDef.cloneFrom(PEachwhip);
						itemDef.itemActions = new String[] {null, "Wield", null, null, "Drop"};
						  itemDef.itemActions[3] = "<col=C3C0B2>Upgrade";
						itemDef.modifiedModelColors  = new int[] {528};
						itemDef.originalModelColors= new int[] {1858};
						break;
					case 14488:
						itemDef.name = "Cyan Abyssal whip";
						ItemDefinition adamantwhip = ItemDefinition.forID(4151);
						itemDef.cloneFrom(adamantwhip);
						itemDef.itemActions = new String[] {null, "Wield", null, null, "Drop"};
						  itemDef.itemActions[3] = "<col=C3C0B2>Upgrade";
						itemDef.modifiedModelColors  = new int[] {528};
						itemDef.originalModelColors= new int[] {35839};
						break;	
					case 14489:
						itemDef.name = "Earth Abyssal whip";
						ItemDefinition earthwhip = ItemDefinition.forID(4151);
						itemDef.cloneFrom(earthwhip);
						itemDef.itemActions = new String[] {null, "Wield", null, null, "Drop"};
						  itemDef.itemActions[3] = "<col=C3C0B2>Upgrade";
						itemDef.modifiedModelColors  = new int[] {528};
						itemDef.originalModelColors= new int[] {14005};
						break;	
					case 14505:
						itemDef.name = "Cosmic Abyssal whip";
						ItemDefinition whipcosmic = ItemDefinition.forID(4151);
						itemDef.cloneFrom(whipcosmic);
						itemDef.itemActions = new String[] {null, "Wield", null, null, "Drop"};
						  itemDef.itemActions[3] = "<col=C3C0B2>Upgrade";
						itemDef.modifiedModelColors  = new int[] {528};
						itemDef.originalModelColors= new int[] {11200};
						break;	
					case 14503:
						itemDef.name = "Soul Abyssal whip";
						ItemDefinition whipsssoul = ItemDefinition.forID(4151);
						itemDef.cloneFrom(whipsssoul);
						itemDef.itemActions = new String[] {null, "Wield", null, null, "Drop"};
						  itemDef.itemActions[3] = "<col=C3C0B2>Upgrade";
						itemDef.modifiedModelColors  = new int[] {528};
						itemDef.originalModelColors= new int[] {43484};
						break;
					case 14496:
						itemDef.name = "Dark Abyssal whip";
						ItemDefinition darkwhip = ItemDefinition.forID(4151);
						itemDef.cloneFrom(darkwhip);
						itemDef.itemActions = new String[] {null, "Wield", null, null, "Drop"};
						  itemDef.itemActions[3] = "<col=C3C0B2>Upgrade";
						itemDef.modifiedModelColors  = new int[] {528};
						itemDef.originalModelColors= new int[] {0};
						break;
					case 14507:
						itemDef.name = "Purple Abyssal whip";
						ItemDefinition ppwhip = ItemDefinition.forID(4151);
						itemDef.cloneFrom(ppwhip);
						itemDef.itemActions = new String[] {null, "Wield", null, null, "Drop"};
						  itemDef.itemActions[3] = "<col=C3C0B2>Upgrade";
						itemDef.modifiedModelColors  = new int[] {528};
						itemDef.originalModelColors= new int[] {-14400};
						break;
					case 14508:
						itemDef.name = "Elemental Abyssal whip";
						ItemDefinition bbluewhip = ItemDefinition.forID(4151);
						itemDef.cloneFrom(bbluewhip);
						itemDef.itemActions = new String[] {null, "Wield", null, null, "Drop"};
						  itemDef.itemActions[3] = "<col=C3C0B2>Upgrade";
						itemDef.modifiedModelColors  = new int[] {528};
						itemDef.originalModelColors= new int[] {-21568};
						break;
					case 14509:
						itemDef.name = "Green Abyssal whip";
						ItemDefinition whipgreen = ItemDefinition.forID(4151);
						itemDef.cloneFrom(whipgreen);
						itemDef.itemActions = new String[] {null, "Wield", null, null, "Drop"};
						  itemDef.itemActions[3] = "<col=C3C0B2>Upgrade";
						itemDef.modifiedModelColors  = new int[] {528};
						itemDef.originalModelColors= new int[] {22464};
						break;
					case 14510:
						itemDef.name = "Fire Abyssal whip";
						ItemDefinition yellowhip = ItemDefinition.forID(4151);
						itemDef.cloneFrom(yellowhip);
						itemDef.itemActions = new String[] {null, "Wield", null, null, "Drop"};
						  itemDef.itemActions[3] = "<col=C3C0B2>Upgrade";
						itemDef.modifiedModelColors  = new int[] {528};
						itemDef.originalModelColors= new int[] {1023};
						break;
					case 14511:
						itemDef.name = "Bronze Abyssal whip";
						ItemDefinition tetwhip = ItemDefinition.forID(4151);
						itemDef.cloneFrom(tetwhip);
						itemDef.itemActions = new String[] {null, "Wield", null, null, "Drop"};
						  itemDef.itemActions[3] = "<col=C3C0B2>Upgrade";
						itemDef.modifiedModelColors  = new int[] {528};
						itemDef.originalModelColors= new int[] {7833};
						break;
					case 14512:
						itemDef.name = "Adamant Abyssal whip";
						ItemDefinition lightrealwhip = ItemDefinition.forID(4151);
						itemDef.cloneFrom(lightrealwhip);
						itemDef.itemActions = new String[] {null, "Wield", null, null, "Drop"};
						  itemDef.itemActions[3] = "<col=C3C0B2>Upgrade";
						itemDef.modifiedModelColors  = new int[] {528};
						itemDef.originalModelColors= new int[] {27831};
						break;
					case 14513:
						itemDef.name = "Peach Abyssal whip";
						ItemDefinition babypinkwhp = ItemDefinition.forID(4151);
						itemDef.cloneFrom(babypinkwhp);
						itemDef.itemActions = new String[] {null, "Wield", null, null, "Drop"};
						  itemDef.itemActions[3] = "<col=C3C0B2>Upgrade";
						itemDef.modifiedModelColors  = new int[] {528};
						itemDef.originalModelColors= new int[] {53503};
						break;
					case 14631:
						itemDef.name = "<img=8><col=2d7be6>Helper crown";

						itemDef.rdc2 = 29349;
						break;
					case 14662:
						itemDef.name = "<img=9><col=b6c3c2>Moderator crown";

						itemDef.rdc2 = 23451;
						break;	
					case 14663:
						itemDef.name = "<img=10><col=f9e634>Administrator crown";
						itemDef.rdc2 = 658;
						break;	

					case 11758:
						itemDef.name = "Fighters full torso";
						itemDef.rdc2= 91002;
						break;
					case 19757:
						itemDef.name = "Fighters gaurded torso";
						itemDef.rdc2= 2611122;
						break;
					case 3290:
						itemDef.name = "Camo Shrouds";
						ItemDefinition wings0 = ItemDefinition.forID(2054);
						itemDef.cloneFrom(wings0);
						itemDef.rdc2 = 24454925;
break;
					case 3289:
						itemDef.name = "Amethyst Shrouds";
						ItemDefinition wings1 = ItemDefinition.forID(2054);
						itemDef.cloneFrom(wings1);
						itemDef.rdc2 = 245250;
break;
					case 2665:
						ItemDefinition saradomin12 = ItemDefinition.forID(32665);
						itemDef.cloneFrom(saradomin12);
					itemDef.osrs = false;
						itemDef.oldschool = true;
						break;
					case 2661:
						ItemDefinition saradomin13 = ItemDefinition.forID(32661);
						itemDef.cloneFrom(saradomin13);
					itemDef.osrs = true;
						itemDef.oldschool = true;
						break;
					case 2784:
						itemDef.rdc2 = 40;
						itemDef.name = "Pvm Casket";
						itemDef.spriteScale = 1500;
						break;
					case 7956:
						itemDef.rdc2 = 9242;
						break;
	}
		return false;

}
}
