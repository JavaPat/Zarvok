package ps.disergent.client;


public class ItemDefCustom {
	
	public static boolean get(ItemDefinition itemDef) {
		   switch (itemDef.id) {
		   case 20084:
			 itemDef.spriteScale = 1240;
			 itemDef.spritePitch = 400;
			 itemDef.spriteRoll = 1050;
		   break;
		   case 1961:
		   case 1959:
			
			   break;
		
		   case 40556:
		   case 40557:
		   case 40558:
		   case 40559:
				 itemDef.spriteScale = 1120;
				break;
		   case 1053:
		   case 1055:
		   case 1057:
		  // case 1050:
			   itemDef.spritePitch = 450;

				 break;
		   case 1050:
				 itemDef.spriteScale = 550;
			//   itemDef.spriteRoll = 11;
				 break;
		   case 18349:
		
		   case 18357:
		
				 itemDef.spriteRoll = 100;
		
			   break;
		   case 455:
			   itemDef.name = "Break vials scroll";
			   break;
		   case 18353:
		   case 18355:

				 itemDef.spriteRoll = 400;
		
			   break;
		   case 43145:
			   itemDef.name = "Small Exp lamp";
			   break;
		   case 43146:
			   itemDef.name = "Medium Exp lamp";
			   break;
		   case 43148:
			   itemDef.name = "Large Exp lamp";
			   break;
		   case 7788:
			   itemDef.name = "Voucher: Slayer Skip";
			   itemDef.spriteId = 6729; // what id is 32x32? let me make one reeal quickyyyy	

			   break;
			 
		   case 7790:
			   itemDef.name = "Voucher: Double Damage";
			   itemDef.spriteId = 6731; // what id is 32x32? let me make one reeal quickyyyy	

			   break;
		   case 7792:
			   itemDef.name = "Voucher: Salvage Boost";
			   itemDef.spriteId = 6733; // what id is 32x32? let me make one reeal quickyyyy	

			   break;
		   case 7793:
			   itemDef.name = "Voucher: Raid Runs";
			   itemDef.spriteId = 6734; // what id is 32x32? let me make one reeal quickyyyy	

			   break;
		   case 7794:
			   itemDef.name = "Voucher: 15% Drop Rate";
			   itemDef.spriteId = 6735; // what id is 32x32? let me make one reeal quickyyyy	

			   break;
		   case 7795:
			   itemDef.name = "Voucher: Attack speed";
			   itemDef.spriteId = 6736; // what id is 32x32? let me make one reeal quickyyyy	

			   break;
		   case 4447:
			   itemDef.name = "Voucher: Double Exp";
			   itemDef.spriteId = 6732; // what id is 32x32? let me make one reeal quickyyyy	

			   break;
		   case 7791:
			   itemDef.name = "Voucher: Slayer Loot";
			   itemDef.spriteId = 6730; // what id is 32x32? let me make one reeal quickyyyy	

			   break;
		   case 7789:
			   itemDef.name = "<col=ff4d4d>M<col=ff944d>a<col=ffe44d>s<col=4dff4d>t<col=4da6ff>e<col=b84dff>r @lre@Exp Lamp";
			   itemDef.spriteId = 7726; // what id is 32x32? let me make one reeal quickyyyy	

			   break;
		   case 18351:
				 itemDef.spriteScale = 1650;
				 itemDef.spriteRoll = 200;
				 itemDef.spritePitch = 1300;
			   break;
		   case 3072:
			   itemDef.name = "Disk of confusion";
			   ItemDefinition disk1 = ItemDefinition.forID(981);
				itemDef.cloneFrom(disk1);
				itemDef.rdc2 = 299784;
			break;
		   case 2579:
			
			   ItemDefinition disk11 = ItemDefinition.forID(32579);
				itemDef.cloneFrom(disk11);
				itemDef.oldschool = true;
				itemDef.osrs = true;
			break;
		   case 42727:
			   itemDef.modifiedModelColors= new int[] {0,5400,5404,10382};
				itemDef.originalModelColors  = new int[] {40,127,1,127};
				
			 
			   break;
		   case 37190:
				 ItemDefinition cox1 = ItemDefinition.forID(50526);
					itemDef.cloneFrom(cox1);
				
			itemDef.name = "Dungeons of Nex key - <col=a59468>Common";
			itemDef.rdc2 = 515;
					break;
			case 37191:
				 ItemDefinition cox2 = ItemDefinition.forID(50526);
					itemDef.cloneFrom(cox2);
				
			itemDef.name = "Dungeons of Nex key - <col=d4cbaa>Uncommon";
			itemDef.rdc2 = 5155;
					break;
			case 37192:
				 ItemDefinition cox3 = ItemDefinition.forID(50526);
					itemDef.cloneFrom(cox3);
				
			itemDef.name = "Dungeons of Nex key - @pr8@Rare";
			itemDef.rdc2 = 774555;
					break;
			   case 7999:
				   itemDef.name = "Obelisk";
				   itemDef.modelId = 14776;
				 itemDef.spritePitch = 300;
				   itemDef.spriteScale = 8000;
				   break;
			   case 18616:
				   itemDef.rdc2 = 0;
				   break;
		   case 20552:
			   itemDef.name = "giant rat pet";
			   itemDef.modelId = 2959;
			   itemDef.spriteRoll = 100;
			   itemDef.spritePitch = 100;
			   itemDef.spriteScale = 2000;
			   itemDef.spriteTranslateX = 20;
			   itemDef.spriteTranslateY = -10;
			   break;
		   case 4679:
			   itemDef.name = "Ancient Staff (rush)";
			   ItemDefinition ancient = ItemDefinition.forID(4675);
				itemDef.cloneFrom(ancient);
			
			itemDef.spriteScale = 1400;
			itemDef.spritePitch = 150;
			break;
		   case 1846:
			   ItemDefinition fnacy2 = ItemDefinition.forID(39005);
				itemDef.cloneFrom(fnacy2);
				itemDef.rdc2 = 900;//10223334
				
				itemDef.oldschool = true;
				break;
		   case 74:
			   ItemDefinition sl1yerhelm2 = ItemDefinition.forID(41865);
				itemDef.cloneFrom(sl1yerhelm2);
				itemDef.rdc2 = 37782277;
				
				itemDef.osrs= true;
				break;
		   case 1327:
			   ItemDefinition blackscim = ItemDefinition.forID(31327);
				itemDef.cloneFrom(blackscim);
			
				
				itemDef.osrs= true;
				break;
		   case 4125:
			   ItemDefinition blackboot = ItemDefinition.forID(34125);
				itemDef.cloneFrom(blackboot);
			
				
				itemDef.osrs= true;
				break;
		   case 1061:
			   ItemDefinition leather = ItemDefinition.forID(31061);
				itemDef.cloneFrom(leather);
			
				
				itemDef.osrs= true;
				break;
		   case 1540:
			   ItemDefinition antidragon = ItemDefinition.forID(31540);
				itemDef.cloneFrom(antidragon);
			
				
				itemDef.osrs= true;
				break;
		  
		   case 1837:
			   ItemDefinition fnacy3 = ItemDefinition.forID(39006);
				itemDef.cloneFrom(fnacy3);
				itemDef.rdc2 = 101290;//101290
				itemDef.oldschool = true;
				break;
		   case 3678:
			   itemDef.name = "Gadderhammer";
			   ItemDefinition gadder2 = ItemDefinition.forID(7668);
				itemDef.cloneFrom(gadder2);
				itemDef.rdc2 = 91399169;
			break;
		
		   case 3680:
			   itemDef.name = "Rubber chicken";
			   ItemDefinition gadder3 = ItemDefinition.forID(4566);
				itemDef.cloneFrom(gadder3);
				itemDef.rdc2 = 913999;
			break;
		   case 728:
			   ItemDefinition mon = ItemDefinition.forID(49677);
				itemDef.cloneFrom(mon);
			   itemDef.name = "Loyalty shard";
		//	   itemDef.rdc2= 29592;
			 itemDef.oldschool = true;
			 itemDef.osrs = true;
			 itemDef.spriteScale = 430;
			 itemDef.spriteTranslateX = 0;
			 itemDef.spriteTranslateY = -10;
			 itemDef.spritePitch = 300;
				itemDef.itemActions = new String[] {"Convert-all",null, null, null, "Drop"};
itemDef.rdc2 = 1244445;//23535
			   break;
		  
		   case 51387:
			   itemDef.name = "Loyalty boss book";
			   break;
		   case 729:
			   ItemDefinition donatormonkey = ItemDefinition.forID(4033);
				itemDef.cloneFrom(donatormonkey);
			   itemDef.name = "Donator monkey";
			   itemDef.rdc2= 295295;
			 //  itemDef.stackable = true;
				itemDef.itemActions = new String[] {null,null, null, null, "Summon"};
			   break;
		   case 6020:
			   ItemDefinition ringeaster = ItemDefinition.forID(6737);
				itemDef.cloneFrom(ringeaster);
				itemDef.modelId = 42256;
				itemDef.primaryMaleModel = 42256;
				itemDef.primaryFemaleModel = 42256;
				itemDef.spriteScale = 700;
				itemDef.spriteTranslateY = -1;
				itemDef.name = "Collector ring";
				break;
		   case 3074:
			   itemDef.name = "Disk of CoX";
			   ItemDefinition disk2 = ItemDefinition.forID(981);
				itemDef.cloneFrom(disk2);
				itemDef.rdc2 = 57342;
			break;
		   case 3076:
			   itemDef.name = "Disk of ToB";
			   ItemDefinition disk3 = ItemDefinition.forID(981);
				itemDef.cloneFrom(disk3);
				itemDef.rdc2 = 2115597;
			break;
		   case 3078:
			   itemDef.name = "Disk of DoN";
			   ItemDefinition disk4 = ItemDefinition.forID(981);
				itemDef.cloneFrom(disk4);
				itemDef.rdc2 = 274757;
			break;
		   case 6199:
			   ItemDefinition edfdf = ItemDefinition.forID(36199);
				itemDef.cloneFrom(edfdf);
				itemDef.oldschool = true;
			  itemDef.rdc2= 851651;
			   break;
		   case 6198:
			   ItemDefinition edfdf1 = ItemDefinition.forID(36199);
				itemDef.cloneFrom(edfdf1);
				itemDef.itemActions = new String[5];
				itemDef.itemActions[1] = "Open";
				itemDef.itemActions = new String[] {"Open-box",null, null, null, "Drop"};

				itemDef.oldschool = true;
				itemDef.spriteId = 23171; // what id is 32x32? let me make one reeal quickyyyy	

			 //  itemDef.rdc2= 145114;
			   break;
		   case 15725:
			   ItemDefinition edfdf11 = ItemDefinition.forID(50747);
				itemDef.cloneFrom(edfdf11);
				itemDef.name = "Master Summoner's egg";
				itemDef.itemActions = new String[5];
				itemDef.itemActions[0] = "Unlock";
				   itemDef.spriteId = 23006;
itemDef.stackable = false;
itemDef.oldschool = true;

			   break;
		   case 15726:
			   ItemDefinition edfdf111 = ItemDefinition.forID(50747);
				itemDef.cloneFrom(edfdf111);
				itemDef.name = "Master blesser's chest";
				itemDef.itemActions = new String[5];
				itemDef.itemActions[0] = "Unlock";
				   itemDef.spriteId = 23002;
itemDef.stackable = false;
itemDef.oldschool = true;

			   break;
		   case 15727:
			   ItemDefinition dfdf = ItemDefinition.forID(50747);
				itemDef.cloneFrom(dfdf);
				itemDef.name = "Recruit blesser's chest";
				itemDef.itemActions = new String[5];
				itemDef.itemActions[0] = "Unlock";
				   itemDef.spriteId = 23040;
itemDef.stackable = false;
itemDef.oldschool = true;

			   break;
		   case 15728:
			   ItemDefinition dfdf1 = ItemDefinition.forID(50747);
				itemDef.cloneFrom(dfdf1);
				itemDef.name = "Party Custom's treasure";
				itemDef.itemActions = new String[5];
				itemDef.itemActions[0] = "Unlock";
				   itemDef.spriteId = 23059;
itemDef.stackable = false;
itemDef.oldschool = true;

			   break;
		   case 11770:
			   itemDef.spriteId = 50046;
			   itemDef.name = "Double slayer points";
			   break;
		   case 11771:
			   itemDef.spriteId = 50047;
			   itemDef.name = "Triple xp (random skill)";
			   break;
		   case 11772:
			   itemDef.spriteId = 50048;
			   itemDef.name = "Double xp (all skills)";
			   break;
		   case 11773:
			   itemDef.spriteId = 50049;
			   itemDef.name = "Double blood money";
			   break;
		   case 11774:
			   itemDef.spriteId = 50050;
			   itemDef.name = "Double pest control points";
			   break;
		   case 11775:
			   itemDef.spriteId = 50051;
			   itemDef.name = "Double drops";
			   break;
			   
		   case 11670:
			   itemDef.spriteScale = 600;
			   break;
		   case 34278:
			   itemDef.name = "Salvage Points";
			
				break;
		   case 8296:
			   itemDef.name = "Vengeful blessing";
			   ItemDefinition edfdf1111 = ItemDefinition.forID(50232);
				itemDef.cloneFrom(edfdf1111);
			   itemDef.oldschool = true;
			   itemDef.osrs = true;
		//	   itemDef.spriteId = 6696; // what id is 32x32? let me make one reeal quickyyyy	
				itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
				itemDef.rdc2 = 100;
			   break;
		   case 8297:
			   itemDef.name = "Eternal blessing";
			   ItemDefinition bel4 = ItemDefinition.forID(50226);
			
				itemDef.cloneFrom(bel4);
			   itemDef.oldschool = true;
			   itemDef.osrs = true;
			   itemDef.rdc2 = 821; // what id is 32x32? let me make one reeal quickyyyy	
				itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
			   break;
		   case 8298:
			   itemDef.name = "Corrupted blessing";
			   ItemDefinition ble3 = ItemDefinition.forID(50220);
				itemDef.cloneFrom(ble3);
			   itemDef.oldschool = true;
			   itemDef.osrs = true;
			   itemDef.rdc2 = 4561; // what id is 32x32? let me make one reeal quickyyyy	
				itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
			   break;
		   case 8299:
			   itemDef.name = "Ascendant blessing";
			   ItemDefinition ble4 = ItemDefinition.forID(50232);
				itemDef.cloneFrom(ble4);
			   itemDef.oldschool = true;
			   itemDef.osrs = true;
			   ItemDefinition.recolorSplitHalf(itemDef, 3351, 3340);
 // what id is 32x32? let me make one reeal quickyyyy	
				itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
			   break;
		   case 8300:
			   itemDef.name = "Forsaken blessing";
			   ItemDefinition ble1 = ItemDefinition.forID(50235);
				itemDef.cloneFrom(ble1);
			   itemDef.oldschool = true;
			   itemDef.osrs = true;
			   ItemDefinition.recolorSplitHalf(itemDef, 3102, 40350);
	
				itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
			   break;
		   case 8301:
			   itemDef.name = "Valiant blessing";
			   ItemDefinition edfdf11111 = ItemDefinition.forID(50229);
				itemDef.cloneFrom(edfdf11111);
			   itemDef.oldschool = true;
			   itemDef.osrs = true;
			   itemDef.rdc2 = 585414; // what id is 32x32? let me make one reeal quickyyyy	
				itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
			   break;
		   case 8302:
			   itemDef.name = "Sacred blessing";
			   ItemDefinition ble98 = ItemDefinition.forID(50223);
				itemDef.cloneFrom(ble98);
			   itemDef.oldschool = true;
			   itemDef.osrs = true;
			   itemDef.rdc2 = 6778; // what id is 32x32? let me make one reeal quickyyyy	
				itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
			   break;
		   case 8303:
			   itemDef.name = "Ruinous blessing";
			   ItemDefinition edfdf111111 = ItemDefinition.forID(50232);
				itemDef.cloneFrom(edfdf111111);
			   itemDef.oldschool = true;
			   itemDef.osrs = true;
			   itemDef.rdc2 = 300; // what id is 32x32? let me make one reeal quickyyyy	
				itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
			   break;
		   case 8304:
			   itemDef.name = "Twilight blessing";
			   ItemDefinition edfdf1111111 = ItemDefinition.forID(50235);
				itemDef.cloneFrom(edfdf1111111);
			   itemDef.oldschool = true;
			   itemDef.osrs = true;
			   itemDef.rdc2 = 75751; // what id is 32x32? let me make one reeal quickyyyy	
				itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
			   break;
	
		   case 8306:
			   itemDef.name = "Blessing hatchling";
			   itemDef.modelId = 31976;
			   itemDef.oldschool = true;
			   itemDef.osrs = true;
			   itemDef.spriteId = 6706; // what id is 32x32? let me make one reeal quickyyyy	
				itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
			   break;
		   case 8307:
			   itemDef.name = "Bronze blessing";
			   itemDef.modelId = 31976;
			   itemDef.oldschool = true;
			   itemDef.osrs = true;
			   itemDef.spriteId = 6707; // what id is 32x32? let me make one reeal quickyyyy	
				itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
			   break;
		   case 8308:
			   itemDef.name = "Bronze blessing";
			   itemDef.modelId = 31976;
			   itemDef.oldschool = true;
			   itemDef.osrs = true;
			   itemDef.spriteId = 6708; // what id is 32x32? let me make one reeal quickyyyy	
				itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
			   break;
		   case 42955:
			   itemDef.name  = "PvM box";
			   break;
		   case 6022:
			   itemDef.modelId = 13898;
			
				itemDef.spriteScale = 2339;
				itemDef.spriteRoll = 2009;
				itemDef.spritePitch = 443;
			itemDef.spriteYaw = 0;
			itemDef.spriteTranslateX = -2;
			itemDef.spriteTranslateY = 9;
			itemDef.name = "Maxscape reward token";
			itemDef.stackable = true;
			break;
		   case 43190:
				itemDef.itemActions = new String[] {"Redeem",null, null, null, "Drop"};

			   itemDef.animateInventory = true;
			   break;
		   case 700:
			   itemDef.name = "$5.00 Maxscape Bond";
				ItemDefinition bond1 = ItemDefinition.forID(43190);
				itemDef.cloneFrom(bond1);
				itemDef.itemActions = new String[] {"Redeem",null, null, null, "Drop"};

				itemDef.osrs = true;
				itemDef.oldschool = true;
				break;
		   case	3080:
					ItemDefinition aura1 = ItemDefinition.forID(20051);
				itemDef.cloneFrom(aura1);
				itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
				itemDef.modifiedModelColors= new int[] {969,970,971,20287,20289,20288,949,948,950};
				itemDef.originalModelColors  = new int[] {30513,30515,30517,30513,30515,30517,30513,30515,30517};
				
				break;
		   case 15543:
				itemDef.name = "Sharpshooter aura";
				itemDef.itemActions = new String[] {null, null, "Summon", null, "Drop"};
				itemDef.spriteId = 2012; // what id is 32x32? let me make one reeal quickyyyy	
				break;
		   case 15544:
				itemDef.name = "Lil' zik";
				itemDef.itemActions = new String[] {null, null, "Summon", null, "Drop"};
				itemDef.spriteId = 6615; // what id is 32x32? let me make one reeal quickyyyy	
				break;
		   case 15545:
				itemDef.name = "Amascut nexling";
				itemDef.itemActions = new String[] {null, null, "Summon", null, "Drop"};
				itemDef.spriteId = 6616; // what id is 32x32? let me make one reeal quickyyyy	
				break;
		   case 15546:
				itemDef.name = "Undead king";
				itemDef.itemActions = new String[] {null, null, "Summon", null, "Drop"};
				itemDef.spriteId = 5085; // what id is 32x32? let me make one reeal quickyyyy	
				break;
		   case 15547:
				itemDef.name = "Dragonstone @pr8@Aura";
				   itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
				itemDef.spriteId = 6600; // what id is 32x32? let me make one reeal quickyyyy	
				break;
		   case 15548:
				itemDef.name = "Anti-poison @pr8@Aura";
				   itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
				itemDef.spriteId = 6601; // what id is 32x32? let me make one reeal quickyyyy	
				break;
		   case 15549:
				itemDef.name = "Obelisk fire @pr8@Aura";
				   itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
				itemDef.spriteId = 6602; // what id is 32x32? let me make one reeal quickyyyy	
				break;
		   case 15550:
				itemDef.name = "Veteran @pr8@Aura";
				   itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
				itemDef.spriteId = 6603; // what id is 32x32? let me make one reeal quickyyyy	
				break;
		   case 15551:
				itemDef.name = "Scroll @pr8@Aura";
				   itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
				itemDef.spriteId = 6604; // what id is 32x32? let me make one reeal quickyyyy	
				break;
		   case 15552:
				itemDef.name = "Tower @pr8@Aura";
				   itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
				itemDef.spriteId = 6605; // what id is 32x32? let me make one reeal quickyyyy	
				break;
		   case 15553:
				itemDef.name = "Crystal key @pr8@Aura";
				   itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
				itemDef.spriteId = 6606; // what id is 32x32? let me make one reeal quickyyyy	
				break;
		   case 15554:
				itemDef.name = "Autoloot @pr8@Aura";
				   itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
				itemDef.spriteId = 6607; // what id is 32x32? let me make one reeal quickyyyy	
				break;
		   case 15555:
				itemDef.name = "Slayer @pr8@Aura";
				   itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
				itemDef.spriteId = 6608; // what id is 32x32? let me make one reeal quickyyyy	
				break;
		   case 15556:
				itemDef.name = "Raid key @pr8@Aura";
				   itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
				itemDef.spriteId = 6609; // what id is 32x32? let me make one reeal quickyyyy	
				break;
		   case 15557:
				itemDef.name = "Speed @pr8@Aura";
				   itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
				itemDef.spriteId = 6610; // what id is 32x32? let me make one reeal quickyyyy	
				break;
		   case 15558:
				itemDef.name = "lightweight @pr8@Aura";
				   itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
				itemDef.spriteId = 6611; // what id is 32x32? let me make one reeal quickyyyy	
				break;
		   case 30989:
			   itemDef.name = "Golden crystal key";
			   itemDef.rdc2 = 248284;
			   break;
		   case 15559:
				itemDef.name = "Pet @pr8@Aura";
				   itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
				itemDef.spriteId = 6612; // what id is 32x32? let me make one reeal quickyyyy	
				break;
		   case 15560:
				itemDef.name = "AFK @pr8@Aura";
				   itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
				itemDef.spriteId = 6613; // what id is 32x32? let me make one reeal quickyyyy	
				break;
		   case 15561:
				itemDef.name = "Home @pr8@Aura";
				   itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
				itemDef.spriteId = 6614; // what id is 32x32? let me make one reeal quickyyyy	
				break;
			case 3898:
				itemDef.name = "Pet badger";
				itemDef.itemActions = new String[] {null, null, "Summon", null, "Drop"};
				itemDef.spriteId = 2000; // what id is 32x32? let me make one reeal quickyyyy	
				break;
			case 3897:
				itemDef.name = "Pet lizard";
				itemDef.itemActions = new String[] {null, null, "Summon", null, "Drop"};
				itemDef.spriteId = 2001; // what id is 32x32? let me make one reeal quickyyyy	
				break;
			case 3896:
				itemDef.name = "Pet crawling hand";
				itemDef.itemActions = new String[] {null, null, "Summon", null, "Drop"};
				itemDef.spriteId = 2002; // what id is 32x32? let me make one reeal quickyyyy	
				break;
			case 3895:
				itemDef.name = "Pet small frog";
				itemDef.itemActions = new String[] {null, null, "Summon", null, "Drop"};
				itemDef.spriteId = 2003; // what id is 32x32? let me make one reeal quickyyyy	
				break;
			case 3894:
				itemDef.name = "Pet piglet";
				itemDef.itemActions = new String[] {null, null, "Summon", null, "Drop"};
				itemDef.spriteId = 2004; // what id is 32x32? let me make one reeal quickyyyy	
				break;
			case 3893:
				itemDef.name = "Pet little lamb";
				itemDef.itemActions = new String[] {null, null, "Summon", null, "Drop"};
				itemDef.spriteId = 2005; // what id is 32x32? let me make one reeal quickyyyy	
				break;
			case 3892:
				itemDef.name = "Pet sheep";
				itemDef.itemActions = new String[] {null, null, "Summon", null, "Drop"};
				itemDef.spriteId = 2006; // what id is 32x32? let me make one reeal quickyyyy	
				break;
			case 3891:
				itemDef.name = "Pet monkey";
				itemDef.itemActions = new String[] {null, null, "Summon", null, "Drop"};
				itemDef.spriteId = 2007; // what id is 32x32? let me make one reeal quickyyyy	
				break;
			case 3890:
				itemDef.name = "Pet dog";
				itemDef.itemActions = new String[] {null, null, "Summon", null, "Drop"};
				itemDef.spriteId = 2008; // what id is 32x32? let me make one reeal quickyyyy	
				break;
			case 3889:
				itemDef.name = "Pet big frog";
				itemDef.itemActions = new String[] {null, null, "Summon", null, "Drop"};
				itemDef.spriteId = 2009; // what id is 32x32? let me make one reeal quickyyyy	
				break;
			case 3888:
				itemDef.name = "Pet swan";
				itemDef.itemActions = new String[] {null, null, "Summon", null, "Drop"};
				itemDef.spriteId = 2010; // what id is 32x32? let me make one reeal quickyyyy	
				break;
			case 3887:
				itemDef.name = "Pet yak";
				itemDef.itemActions = new String[] {null, null, "Summon", null, "Drop"};
				itemDef.spriteId = 2011; // what id is 32x32? let me make one reeal quickyyyy	
				break;
			case 3886:
				itemDef.name = "Pet fox";
				itemDef.itemActions = new String[] {null, null, "Summon", null, "Drop"};
				itemDef.spriteId = 2012; // what id is 32x32? let me make one reeal quickyyyy	
				break;
			case 3885:
				itemDef.name = "Pet wolf";
				itemDef.itemActions = new String[] {null, null, "Summon", null, "Drop"};
				itemDef.spriteId = 2013; // what id is 32x32? let me make one reeal quickyyyy	
				break;
			case 3884:
				itemDef.name = "Pet fluffie";
				itemDef.itemActions = new String[] {null, null, "Summon", null, "Drop"};
				itemDef.spriteId = 2014; // what id is 32x32? let me make one reeal quickyyyy	
				break;
			case 3883:
				itemDef.name = "Pet green dragon";
				itemDef.itemActions = new String[] {null, null, "Summon", null, "Drop"};
				itemDef.spriteId = 2017; // what id is 32x32? let me make one reeal quickyyyy	
				break;
			case 3882:
				itemDef.name = "Pet blue dragon";
				itemDef.itemActions = new String[] {null, null, "Summon", null, "Drop"};
				itemDef.spriteId = 2016; // what id is 32x32? let me make one reeal quickyyyy	
				break;
			case 3881:
				itemDef.name = "Pet red dragon";
				itemDef.itemActions = new String[] {null, null, "Summon", null, "Drop"};
				itemDef.spriteId = 2015; // what id is 32x32? let me make one reeal quickyyyy	
				break;
			case 3880:
				itemDef.name = "Pet flying book";
				itemDef.itemActions = new String[] {null, null, "Summon", null, "Drop"};
				itemDef.spriteId = 2018; // what id is 32x32? let me make one reeal quickyyyy	
				break;
			case 3879:
				itemDef.name = "Pet postie pete";
				itemDef.itemActions = new String[] {null, null, "Summon", null, "Drop"};
				itemDef.spriteId = 2019; // what id is 32x32? let me make one reeal quickyyyy	
				break;
			case 3878:
				itemDef.name = "Pet penguin";
				itemDef.itemActions = new String[] {null, null, "Summon", null, "Drop"};
				itemDef.spriteId = 2020; // what id is 32x32? let me make one reeal quickyyyy	
				break;
			case 3877:
				itemDef.name = "Pet mining cart";
				itemDef.itemActions = new String[] {null, null, "Summon", null, "Drop"};
				itemDef.spriteId = 2021; // what id is 32x32? let me make one reeal quickyyyy	
				break;
			case 3876:
				itemDef.name = "Pet purple unicorn";
				itemDef.itemActions = new String[] {null, null, "Summon", null, "Drop"};
				itemDef.spriteId = 2022; // what id is 32x32? let me make one reeal quickyyyy	
				break;
			case 3875:
				itemDef.name = "Pet eagle";
				itemDef.itemActions = new String[] {null, null, "Summon", null, "Drop"};
				itemDef.spriteId = 2024; // what id is 32x32? let me make one reeal quickyyyy	
				break;
			case 3874:
				itemDef.name = "Pet carpet cats";
				itemDef.itemActions = new String[] {null, null, "Summon", null, "Drop"};
				itemDef.spriteId = 2026; // what id is 32x32? let me make one reeal quickyyyy	
				break;
			case 3873:
				itemDef.name = "Pet camel";
				itemDef.itemActions = new String[] {null, null, "Summon", null, "Drop"};
				itemDef.spriteId = 2031; // what id is 32x32? let me make one reeal quickyyyy	
				break;	
			case 3872:
				itemDef.name = "Pet starlight";
				itemDef.itemActions = new String[] {null, null, "Summon", null, "Drop"};
				itemDef.spriteId = 2032; // what id is 32x32? let me make one reeal quickyyyy	
				break;
			case 3871:
				itemDef.name = "Pet growler";
				itemDef.itemActions = new String[] {null, null, "Summon", null, "Drop"};
				itemDef.spriteId = 3043; // what id is 32x32? let me make one reeal quickyyyy	
				break;
			case 3870:
				itemDef.name = "Pet night beast";
				itemDef.itemActions = new String[] {null, null, "Summon", null, "Drop"};
				itemDef.spriteId = 3035; // what id is 32x32? let me make one reeal quickyyyy	
				break;
			case 3869:
				itemDef.name = "Pet galvek";
				itemDef.itemActions = new String[] {null, null, "Summon", null, "Drop"};
				itemDef.spriteId = 2034; // what id is 32x32? let me make one reeal quickyyyy	
				break;
			case 4190:
				itemDef.name = "Pet growler";
				itemDef.itemActions = new String[] {null, null, "Summon", null, "Drop"};
				itemDef.spriteId = 	3043; // what id is 32x32? let me make one reeal quickyyyy	
				break;
			case 4191:
				itemDef.name = "Legendary Donator dusk";
				itemDef.itemActions = new String[] {null, null, "Summon", null, "Drop"};
				itemDef.spriteId = 	3037; // what id is 32x32? let me make one reeal quickyyyy	
				break;
			case 4192:
				itemDef.name = "Pet wyvern";
				itemDef.itemActions = new String[] {null, null, "Summon", null, "Drop"};
				itemDef.spriteId = 	3038; // what id is 32x32? let me make one reeal quickyyyy	
				break;
			case 4193:
				itemDef.name = "Pet shadow wyrm";
				itemDef.itemActions = new String[] {null, null, "Summon", null, "Drop"};
				itemDef.spriteId = 	3077; // what id is 32x32? let me make one reeal quickyyyy	
				break;
			case 4194:
				itemDef.name = "Pet drake";
				itemDef.itemActions = new String[] {null, null, "Summon", null, "Drop"};
				itemDef.spriteId = 	3087; // what id is 32x32? let me make one reeal quickyyyy	
				break;
			case 4195:
				itemDef.name = "Pet Jal-MejRah";
				itemDef.itemActions = new String[] {null, null, "Summon", null, "Drop"};
				itemDef.spriteId = 	3082; // what id is 32x32? let me make one reeal quickyyyy	
				break;
			case 4196:
				itemDef.name = "Pet Jal-Ak";
				itemDef.itemActions = new String[] {null, null, "Summon", null, "Drop"};
				itemDef.spriteId = 	3083; // what id is 32x32? let me make one reeal quickyyyy	
				break;
			case 4197:
				itemDef.name = "Pet Jal-zek";
				itemDef.itemActions = new String[] {null, null, "Summon", null, "Drop"};
				itemDef.spriteId = 	3084; // what id is 32x32? let me make one reeal quickyyyy	
				break;
			case 4198:
				itemDef.name = "Pet Lil' destructor";
				itemDef.itemActions = new String[] {null, null, "Summon", null, "Drop"};
				itemDef.spriteId = 	3085; // what id is 32x32? let me make one reeal quickyyyy	
				break;
			case 4199:
				itemDef.name = "Pet Lil' creator";
				itemDef.itemActions = new String[] {null, null, "Summon", null, "Drop"};
				itemDef.spriteId = 	3086; // what id is 32x32? let me make one reeal quickyyyy	
				break;
			case 4200:
				itemDef.name = "Pet balisk";
				itemDef.itemActions = new String[] {null, null, "Summon", null, "Drop"};
				itemDef.spriteId = 	3079; // what id is 32x32? let me make one reeal quickyyyy	
				break;
		   case 4129:

			   ItemDefinition boots1 = ItemDefinition.forID(34129);
				itemDef.cloneFrom(boots1);
				itemDef.osrs = true;
				itemDef.oldschool = true;
				break;
				  case 20000:
			
					  itemDef.modelId = 70898;
					   itemDef.primaryMaleModel = 70897;
					   itemDef.primaryFemaleModel = 70897;
					   itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
					   itemDef.spriteTranslateX=1;
							   itemDef.spriteTranslateY=-6;
							   itemDef.spriteScale=710;											   itemDef.spriteRoll=160;
													   itemDef.spritePitch=152;
													   itemDef.spriteYaw = 0;
													 //  itemDef.rdc2 = 295;
				
				   itemDef.name = "Steadfast boots";
				   ItemDefinition.recolorSplitFive(itemDef, 
							JagexColor.fromHex("#4B0808"), // icy white
							JagexColor.fromHex("#4B0808"), // dark crimson
							JagexColor.fromHex("#7A1515"), // blood red
							JagexColor.fromHex("#7d7d7d"), // dark navy
							JagexColor.fromHex("#090E22")  // void blue
						);
				
				break;
		 case 20001:
				

			  itemDef.modelId = 70898;
			   itemDef.primaryMaleModel = 70897;
			   itemDef.primaryFemaleModel = 70897;
			   itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
			   itemDef.spriteTranslateX=1;
					   itemDef.spriteTranslateY=-6;
					   itemDef.spriteScale=710;							   itemDef.spriteRoll=160;
											   itemDef.spritePitch=152;
											   itemDef.spriteYaw = 0;
											 //  itemDef.rdc2 = 295;
		
				   itemDef.name = "Glaiven boots";
				   ItemDefinition.recolorSplitFive(itemDef, 
							JagexColor.fromHex("#4B3D08"), // ice white// F2F6FA
							JagexColor.fromHex("#4B3D08"), // dark gold
							JagexColor.fromHex("#7A6816"), // olive gold
							JagexColor.fromHex("#7d7d7d"), // emerald green
							JagexColor.fromHex("#06311D")  // deep forest green
						);
				//   itemDef.spriteRoll = 90;
				//   itemDef.spriteScale = 850;
				break;
		 case 4302:
			 ItemDefinition goldenelder = ItemDefinition.forID(50595);
			itemDef.cloneFrom(goldenelder);
			itemDef.osrs = true;
			itemDef.oldschool = true;
			itemDef.modifiedModelColors = new int[] {94, -22087, -22097, -22308, -22421, -22196,929,127};
			itemDef.originalModelColors = new int[] {7114 , 7114 , 7114 , 7114 , 7114 , 7114 ,7114,7114};
			//itemDef.rdc2 =9017;
			itemDef.name = "High elder chaos hood";
			break;
		 case 1137:
			 ItemDefinition irons = ItemDefinition.forID(31137);
			itemDef.cloneFrom(irons);
			itemDef.osrs = true;
			itemDef.oldschool = true;
			break;
		 case 1115:
			 ItemDefinition iron1s = ItemDefinition.forID(31115);
			itemDef.cloneFrom(iron1s);
			itemDef.osrs = true;
			itemDef.oldschool = true;
			break;
		 case 1067:
			 ItemDefinition iron1s2 = ItemDefinition.forID(31067);
			itemDef.cloneFrom(iron1s2);
			itemDef.osrs = true;
			itemDef.oldschool = true;
			break;
		 case 1191:
			 ItemDefinition iron1s22 = ItemDefinition.forID(31191);
			itemDef.cloneFrom(iron1s22);
			itemDef.osrs = true;
			itemDef.oldschool = true;
			break;
		 case 3057:
			 ItemDefinition mine1mine1 = ItemDefinition.forID(33057);
			itemDef.cloneFrom(mine1mine1);
			itemDef.osrs = true;
			itemDef.oldschool = true;
			break;
		 case 3058:
			 ItemDefinition mine1mine2 = ItemDefinition.forID(33058);
			itemDef.cloneFrom(mine1mine2);
			itemDef.osrs = true;
			itemDef.oldschool = true;
			break;
		 case 3059:
			 ItemDefinition mine1mine3 = ItemDefinition.forID(33059);
			itemDef.cloneFrom(mine1mine3);
			itemDef.osrs = true;
			itemDef.oldschool = true;
			break;
		 case 3060:
			 ItemDefinition mine1mine4 = ItemDefinition.forID(33060);
			itemDef.cloneFrom(mine1mine4);
			itemDef.osrs = true;
			itemDef.oldschool = true;
			break;
		 case 3061:
			 ItemDefinition mine1mine5 = ItemDefinition.forID(33061);
			itemDef.cloneFrom(mine1mine5);
			itemDef.osrs = true;
			itemDef.oldschool = true;
			break;
		 case 18365:
			 itemDef.spriteScale = 1350;
			 break;
		 case 18371:
			 itemDef.spriteScale = 1700;
			 break;
		 case 18373:
			 itemDef.spriteScale = 1700;
			 break;
		 case 1169:
			 ItemDefinition coif2 = ItemDefinition.forID(31169);
				itemDef.cloneFrom(coif2);
				itemDef.osrs = true;
				itemDef.oldschool = true;
				break;
		 case 2890:
			 ItemDefinition elementashield = ItemDefinition.forID(32890);
				itemDef.cloneFrom(elementashield);
				itemDef.osrs = true;
				itemDef.oldschool = true;
				break;
		
		 case 2414:
			 ItemDefinition cape2 = ItemDefinition.forID(32414);
				itemDef.cloneFrom(cape2);
				itemDef.osrs = true;
				itemDef.oldschool = true;
				break;
		 case 6330:
			 ItemDefinition cvape2 = ItemDefinition.forID(36330);
				itemDef.cloneFrom(cvape2);
				itemDef.osrs = true;
				itemDef.oldschool = true;
				break;
		 case 1097:
			 ItemDefinition cvvape2 = ItemDefinition.forID(31097);
				itemDef.cloneFrom(cvvape2);
				itemDef.osrs = true;
				itemDef.oldschool = true;
				break;
		 case 10689:
			 ItemDefinition wziboot = ItemDefinition.forID(40689);
				itemDef.cloneFrom(wziboot);
				itemDef.osrs = true;
				itemDef.oldschool = true;
				break;
		 case 2762:
			 itemDef.name = "Dragon 3rd age full helm";
			 ItemDefinition blackelite1 = ItemDefinition.forID(19341);
				itemDef.cloneFrom(blackelite1);
				itemDef.rdc2 = 636987;
				itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
				
				break;
		 case 2763:
			 itemDef.name = "Dragon 3rd age platebody";
			 ItemDefinition blackelite2 = ItemDefinition.forID(19342);
				itemDef.cloneFrom(blackelite2);
				itemDef.rdc2 = 636987;
				itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
				break;
		 case 2764:
			 itemDef.name = "Dragon 3rd age platelegs";
			 ItemDefinition blackelite3 = ItemDefinition.forID(19343);
				itemDef.cloneFrom(blackelite3);
				itemDef.itemActions = blackelite3.itemActions;
			itemDef.rdc2 =636987;
			itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
				break;
				
		 case 2765:
			 itemDef.name = "Dragon 3rd age shield";
			 ItemDefinition blackelite4 = ItemDefinition.forID(19345);
				itemDef.cloneFrom(blackelite4);
			itemDef.rdc2 = 636987;
			itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
			
				break;
		 case 2766:
			 itemDef.name = "@cya@Blue Ankou mask";
			 ItemDefinition blakive = ItemDefinition.forID(50095);
				itemDef.cloneFrom(blakive);
			itemDef.rdc2 = 34642;
			itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
			itemDef.oldschool = true;
			itemDef.osrs = true;
				break;
		 case 2767:
			 itemDef.name = "@cya@Blue Ankou top";
			 ItemDefinition blackeltie = ItemDefinition.forID(50098);
				itemDef.cloneFrom(blackeltie);
			itemDef.rdc2 = 34642;
			itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
			itemDef.oldschool = true;
			itemDef.osrs = true;
				break;
		 case 2768:
			 itemDef.name = "@cya@Blue Ankou gloves";
			 ItemDefinition blackelite41 = ItemDefinition.forID(50101);
				itemDef.cloneFrom(blackelite41);
			itemDef.rdc2 = 34642;
			itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
			itemDef.oldschool = true;
			itemDef.osrs = true;
				break;
		 case 2769:
			 itemDef.name = "@cya@Blue Ankou leggings";
			 ItemDefinition blackelite411 = ItemDefinition.forID(50104);
				itemDef.cloneFrom(blackelite411);
			itemDef.rdc2 = 34642;
			itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
			itemDef.oldschool = true;
			itemDef.osrs = true;
				break;
		 case 2770:
			 itemDef.name = "@cya@Blue Ankou socks";
			 ItemDefinition blackelite4111 = ItemDefinition.forID(50107);
				itemDef.cloneFrom(blackelite4111);
			itemDef.rdc2 = 34642;
			itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
			itemDef.oldschool = true;
			itemDef.osrs = true;
				break;
		 case 3486:
			 ItemDefinition gildedhelm = ItemDefinition.forID(33486);
				itemDef.cloneFrom(gildedhelm);
				itemDef.osrs = true;
				itemDef.oldschool = true;
				break;
		 case 3481:
			 ItemDefinition gildbody = ItemDefinition.forID(33481);
				itemDef.cloneFrom(gildbody);
				itemDef.osrs = true;
				itemDef.oldschool = true;
				break;
		 case 3483:
			 ItemDefinition gildlegs = ItemDefinition.forID(33483);
				itemDef.cloneFrom(gildlegs);
				itemDef.osrs = true;
				itemDef.oldschool = true;
				break;
		 case 3485:
			 ItemDefinition gildskirt = ItemDefinition.forID(33485);
				itemDef.cloneFrom(gildskirt);
				itemDef.osrs = true;
				itemDef.oldschool = true;
				break;
		 case 3488:
			 ItemDefinition gildkite = ItemDefinition.forID(33488);
				itemDef.cloneFrom(gildkite);
				itemDef.osrs = true;
				itemDef.oldschool = true;
				break;
		 case 1133:
			 ItemDefinition cvvavpe2 = ItemDefinition.forID(31133);
				itemDef.cloneFrom(cvvavpe2);
				itemDef.osrs = true;
				itemDef.oldschool = true;
				break;
		 case 2412:
			 ItemDefinition cape3 = ItemDefinition.forID(32412);
				itemDef.cloneFrom(cape3);
				itemDef.osrs = true;
				itemDef.oldschool = true;
				break;
		 case 2413:
			 ItemDefinition cape4 = ItemDefinition.forID(32413);
				itemDef.cloneFrom(cape4);
				itemDef.osrs = true;
				itemDef.oldschool = true;
				break;
		 case 4121:
			 ItemDefinition ir2on1s22 = ItemDefinition.forID(34121);
			itemDef.cloneFrom(ir2on1s22);
			itemDef.osrs = true;
			itemDef.oldschool = true;
			break;
		 case 1052:
			 ItemDefinition legends1 = ItemDefinition.forID(31052);
			itemDef.cloneFrom(legends1);
			itemDef.osrs = true;
			itemDef.oldschool = true;
			break;
		 case 4123:
			 ItemDefinition legends11 = ItemDefinition.forID(34123);
			itemDef.cloneFrom(legends11);
			itemDef.osrs = true;
			itemDef.oldschool = true;
			break;
		 case 11118:
			 ItemDefinition combatbra = ItemDefinition.forID(41118);
			itemDef.cloneFrom(combatbra);
			itemDef.osrs = true;
			itemDef.oldschool = true;
			break;
		 case 4298:
			 ItemDefinition goldenelder1 = ItemDefinition.forID(50517);
			itemDef.cloneFrom(goldenelder1);
			itemDef.osrs = true;
			itemDef.oldschool = true;
			itemDef.modifiedModelColors = new int[] {94, -22087, -22097, -22308, -22421, -22196,929,127};
			itemDef.originalModelColors = new int[] {7114 , 7114 , 7114 , 7114 , 7114 , 7114 ,7114,7114};
			itemDef.name = "High elder chaos robe top";
			break;
		 case 4300:
			 ItemDefinition goldenelder2 = ItemDefinition.forID(50520);
			itemDef.cloneFrom(goldenelder2);
			itemDef.osrs = true;
			itemDef.oldschool = true;
			itemDef.modifiedModelColors = new int[] {94, -22087, -22097, -22308, -22421, -22196,929,127};
			itemDef.originalModelColors = new int[] {7114 , 7114 , 7114 , 7114 , 7114 , 7114 ,7114,7114};
			itemDef.name = "High elder chaos robe bottom";

			break;
		   case 20002:
				

				  itemDef.modelId = 70898;
				   itemDef.primaryMaleModel = 70897;
				   itemDef.primaryFemaleModel = 70897;
				   itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
				   itemDef.spriteTranslateX=1;
						   itemDef.spriteTranslateY=-6;
						   itemDef.spriteScale=710;	
										   itemDef.spriteRoll=160;
												   itemDef.spritePitch=152;
												   itemDef.spriteYaw = 0;
												 //  itemDef.rdc2 = 295;
				   itemDef.name = "Ragefire boots";
				   ItemDefinition.recolorSplitFive(itemDef, 
							JagexColor.fromHex("#0A0F1F"), // icy white
							JagexColor.fromHex("#0A0F1F"), // deep void navy
							JagexColor.fromHex("#151D36"), // dark midnight blue
							JagexColor.fromHex("#7d7d7d"), // indigo navy
							JagexColor.fromHex("#2B2752")  // shadow purple
						);

				 //  itemDef.spriteRoll = 90;
				//   itemDef.spriteScale = 850;
				break;
		   case	3081:
			   ItemDefinition aura2 = ItemDefinition.forID(20051);
				itemDef.cloneFrom(aura2);
				itemDef.name = "Zaros aura";
				itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
				  itemDef.spriteRoll = 90;
				  itemDef.spritePitch = 100;
				 itemDef.spriteScale = 2000;
				 itemDef.spriteTranslateX =0;
				 itemDef.spriteTranslateY =-100;
				itemDef.modifiedModelColors= new int[] {969,970,971,20287,20289,20288,949,948,950};
				itemDef.originalModelColors  = new int[] {49863,49863,49863,49863,49863,49863,49863,49863,49863};
				break;
		   case	3082:
			 //  ItemDefinition aura3 = ItemDefinition.forID(20051);
				//itemDef.cloneFrom(aura3);
				itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
				itemDef.modelId = 35626;
				itemDef.primaryMaleModel= 35626;
				itemDef.primaryFemaleModel= 35626;
			//	itemDef.rdc2 = 79215;
			break;
		   case	3083:
			   ItemDefinition aura4 = ItemDefinition.forID(20051);
				itemDef.cloneFrom(aura4);
				itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};

				itemDef.rdc2 = 6921;
			break;
		   case	3084:
			   ItemDefinition aura5 = ItemDefinition.forID(20051);
				itemDef.cloneFrom(aura5);
				itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};

				itemDef.rdc2 = 529362;
			break;
		   case	3085:
			   ItemDefinition aura6 = ItemDefinition.forID(20051);
				itemDef.cloneFrom(aura6);
				itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};

				itemDef.rdc2 = 478;
			break;
		   case	3086:
			   ItemDefinition aura7 = ItemDefinition.forID(20051);
				itemDef.cloneFrom(aura7);
				itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};

				itemDef.rdc2 = 3516;
			break;
		   case	3087:
			   ItemDefinition aura8 = ItemDefinition.forID(20051);
				itemDef.cloneFrom(aura8);
				itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};

				itemDef.rdc2 = 262472;
			break;
		   case	3088:
			   ItemDefinition aura9 = ItemDefinition.forID(20051);
				itemDef.cloneFrom(aura9);
				itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};

				itemDef.rdc2 = 13124;
			break;
		   case 701:
			   itemDef.name = "$10.00 Maxscape Bond";
				ItemDefinition bond2 = ItemDefinition.forID(43190);
				itemDef.cloneFrom(bond2);
				itemDef.itemActions = new String[] {"Redeem",null, null, null, "Drop"};

				itemDef.osrs = true;
				itemDef.oldschool = true;
				break;
		   case 702:
			   itemDef.name = "$20.00 Maxscape Bond";
				ItemDefinition bond3 = ItemDefinition.forID(43190);
				itemDef.cloneFrom(bond3);
			
				itemDef.itemActions = new String[] {"Redeem",null, null, null, "Drop"};

				itemDef.osrs = true;
				itemDef.oldschool = true;
				break;
		   case 703:
			   itemDef.name = "$30.00 Maxscape Bond";
				ItemDefinition bond4 = ItemDefinition.forID(43190);
				itemDef.cloneFrom(bond4);
				itemDef.itemActions = new String[] {"Redeem",null, null, null, "Drop"};

				itemDef.osrs = true;
				itemDef.oldschool = true;
				break;
		   case 704:
			   itemDef.name = "$45.00 Maxscape Bond";
				ItemDefinition bond5 = ItemDefinition.forID(43190);
				itemDef.cloneFrom(bond5);
				itemDef.itemActions = new String[] {"Redeem",null, null, null, "Drop"};

				itemDef.osrs = true;
				itemDef.oldschool = true;
				break;
		   case 705:
			   itemDef.name = "$75.00 Maxscape Bond";
				ItemDefinition bond6 = ItemDefinition.forID(43190);
				itemDef.cloneFrom(bond6);
				itemDef.itemActions = new String[] {"Redeem",null, null, null, "Drop"};

				itemDef.osrs = true;
				itemDef.oldschool = true;
				break;
		   case 6821:
			   itemDef.name = "Voting mystery box";
			   ItemDefinition pet4 = ItemDefinition.forID(36199);
				itemDef.cloneFrom(pet4);
		
				//itemDef.spriteScale = 1200;
				itemDef.rdc2 = 525;
				itemDef.spriteScale = 1200;
				itemDef.spriteRoll = 991;
				itemDef.itemActions = new String[] {"Open-box",null, null, null, "Drop"};
				break;	
		   case 36199:
			   itemDef.name = "Pet mystery box";
			   itemDef.itemActions = new String[5];
				itemDef.itemActions[1] = "Open";
				itemDef.itemActions = new String[] {"Open-box",null, null, null, "Drop"};
				itemDef.spriteScale = 1200;
				itemDef.rdc2 = 95;
				break;
		   
		   case 6823:
			   itemDef.name = "Celestial mystery box";
			   ItemDefinition pet2 = ItemDefinition.forID(36199);
				itemDef.cloneFrom(pet2);
				itemDef.originalModelColors= new int[] {7122,123};
				itemDef.modifiedModelColors  = new int[] {22410,2999};
				itemDef.spriteScale = 1200;
				itemDef.spriteRoll = 190;
				itemDef.itemActions = new String[] {"Open-box",null, null, null, "Drop"};
				break;	
		   case 6824:
			   itemDef.name = "Super mystery box";
			   ItemDefinition mbox1 = ItemDefinition.forID(36199);
				itemDef.cloneFrom(mbox1);
				itemDef.originalModelColors= new int[] {935,123};
				itemDef.modifiedModelColors  = new int[] {22410,2999};
				itemDef.spriteScale = 1200;
				itemDef.spriteRoll = 190;
				itemDef.itemActions = new String[] {"Open-box",null, null, null, "Drop"};
				break;	
		   case 6825:
			   itemDef.name = "Alpha mystery box";
			   ItemDefinition mbox2 = ItemDefinition.forID(36199);
				itemDef.cloneFrom(mbox2);
				itemDef.originalModelColors= new int[] {39870,124};
				itemDef.modifiedModelColors  = new int[] {22410,2999};
				itemDef.spriteScale = 1200;
				itemDef.spriteRoll = 190;
				itemDef.itemActions = new String[] {"Open-box",null, null, null, "Drop"};
				break;
		   case 6826:
			   itemDef.name = "Royal mystery box";
			   ItemDefinition mbox3 = ItemDefinition.forID(36199);
				itemDef.cloneFrom(mbox3);
				itemDef.originalModelColors= new int[] {25500,125};
				itemDef.modifiedModelColors  = new int[] {22410,2999};
				itemDef.spriteScale = 1200;
				itemDef.spriteRoll = 190;
				itemDef.itemActions = new String[] {"Open-box",null, null, null, "Drop"};
				break;
case 17768:
	   ItemDefinition slfm2 = ItemDefinition.forID(6199);
		itemDef.cloneFrom(slfm2);
itemDef.name = "Mystery pack @or2@($40 Donator)";
itemDef.spriteId = 60067;
itemDef.itemActions = new String[] {"Claim-box",null, null, null, null};
break;
case 17774:
	 ItemDefinition slfm21 = ItemDefinition.forID(6824);
		itemDef.cloneFrom(slfm21);
itemDef.name = "Mystery pack @pr3@($80 Donator)";
itemDef.spriteId = 60068;
itemDef.itemActions = new String[] {"Claim-box",null, null, null, null};
break;
case 17766:
	 ItemDefinition df = ItemDefinition.forID(6824);
		itemDef.cloneFrom(df);
itemDef.name = "Super mystery pack @whi@(x5)";
itemDef.spriteId = 60068;
itemDef.itemActions = new String[] {"Claim-box",null, null, null, null};
break;
case 17772:
	 ItemDefinition slfm211 = ItemDefinition.forID(6825);
		itemDef.cloneFrom(slfm211);
itemDef.name = "Mystery pack @cya@($160 Donator)";
itemDef.spriteId = 60069;
itemDef.itemActions = new String[] {"Claim-box",null, null, null, null};
break;
case 17770:
	 ItemDefinition slfm2111 = ItemDefinition.forID(6826);
		itemDef.cloneFrom(slfm2111);
itemDef.name = "Mystery pack @gre@($400 Donator)";
itemDef.spriteId = 60070;
itemDef.itemActions = new String[] {"Claim-box",null, null, null, null};
break;
		
		   case 6827:
			   itemDef.name = "Divine mystery box";
			   ItemDefinition mbox4 = ItemDefinition.forID(36199);
				itemDef.cloneFrom(mbox4);
				itemDef.originalModelColors= new int[] {47800,123};
				itemDef.modifiedModelColors  = new int[] {22410,2999};
				itemDef.spriteScale = 1200;
				itemDef.spriteRoll = 190;
				itemDef.itemActions = new String[] {"Open-box",null, null, null, "Drop"};
				break;
		   case 6840:
			   itemDef.name = "Global chest";
				  ItemDefinition chest1 = ItemDefinition.forID(8151);
					itemDef.cloneFrom(chest1);
					itemDef.originalModelColors= new int[] {6997,6997,4500,4500};
					itemDef.modifiedModelColors  = new int[] {8128,7093,4502,4510};
					itemDef.spriteScale = 2450;
					itemDef.spriteRoll = 100;
					break;
		   case 6841:
			   itemDef.name = "ToB chest";
				  ItemDefinition chest2 = ItemDefinition.forID(8151);
					itemDef.cloneFrom(chest2);
					itemDef.originalModelColors= new int[] {0,0,850,850};
					itemDef.modifiedModelColors  = new int[] {8128,7093,4502,4510};
					itemDef.spriteScale = 2450;
					break;
		   case 6842:
			   itemDef.name = "ZombiesX chest";
				  ItemDefinition chest3 = ItemDefinition.forID(8151);
					itemDef.cloneFrom(chest3);
					itemDef.originalModelColors= new int[] {0,0,23979,23979};
					itemDef.modifiedModelColors  = new int[] {8128,7093,4502,4510};
					itemDef.spriteScale = 2450;
					itemDef.spriteRoll = 800;
					break;
		   case 6843:
			   itemDef.name = "Slayer chest";
				  ItemDefinition chest4 = ItemDefinition.forID(8151);
					itemDef.cloneFrom(chest4);
					itemDef.originalModelColors= new int[] {100,127,0,10};
					itemDef.modifiedModelColors  = new int[] {8128,7093,4502,4510};
					itemDef.spriteScale = 2450;
					break;
		   case 711:
			   ItemDefinition don1 = ItemDefinition.forID(35021);
				itemDef.cloneFrom(don1);
				  itemDef.name = "@yel@Donator ticket";
				itemDef.itemActions = new String[] {null,null, null, null, "Drop"};
				break;
		   case 713:
			   ItemDefinition don11 = ItemDefinition.forID(35021);
				itemDef.cloneFrom(don11);
				  itemDef.name = "@cya@Custom ticket";
				itemDef.itemActions = new String[] {null,null, null, null, "Drop"};
				break;
		   case 706:
			   itemDef.name = "$100.00 Maxscape Bond";
				ItemDefinition bond7 = ItemDefinition.forID(43190);
				itemDef.cloneFrom(bond7);
				itemDef.itemActions = new String[] {"Redeem",null, null, null, "Drop"};
				itemDef.osrs = true;
				itemDef.oldschool = true;
				break;
		   case 707:
			   itemDef.name = "$200.00 Maxscape Bond";
				ItemDefinition bond8 = ItemDefinition.forID(43190);
				itemDef.cloneFrom(bond8);
				itemDef.itemActions = new String[] {"Redeem",null, null, null, "Drop"};
				itemDef.osrs = true;
				itemDef.oldschool = true;
				break;
		   case 708:
			   itemDef.name = "$500.00 Maxscape Bond";
				ItemDefinition bond9 = ItemDefinition.forID(43190);
				itemDef.cloneFrom(bond9);
				itemDef.itemActions = new String[] {"Redeem",null, null, null, "Drop"};
				itemDef.osrs = true;
				itemDef.oldschool = true;
				break;
		  
		
		  
		   case 20052:
				itemDef.name = "Saturn helm";
				ItemDefinition predator_helm1 = ItemDefinition.forID(4716);
				itemDef.cloneFrom(predator_helm1);
				itemDef.modelId = 42216;
				itemDef.primaryMaleModel = 42217;
				itemDef.primaryFemaleModel = 42217;
				itemDef.originalModelColors = new int[1];
				itemDef.originalModelColors[0] = 65;
				itemDef.modifiedModelColors = new int[1];
				itemDef.modifiedModelColors[0] = 62;
				itemDef.itemActions = new String[5];
				itemDef.itemActions[1] = "Wear";
				itemDef.itemActions[4] = "Drop";
				break;//arlo
			case 20053:
				itemDef.name = "Saturn body";
				ItemDefinition predator_body2 = ItemDefinition.forID(13911);
				itemDef.cloneFrom(predator_body2);
				itemDef.modelId = 42218;
				itemDef.primaryMaleModel = 42219;
				itemDef.primaryFemaleModel = 42219;
		itemDef.spriteTranslateY = -11;
		itemDef.itemActions = new String[5];
		itemDef.itemActions[1] = "Wear";
		itemDef.itemActions[4] = "Drop";
		itemDef.originalModelColors = new int[1];
		itemDef.originalModelColors[0] = 65;
		itemDef.modifiedModelColors = new int[1];
		itemDef.modifiedModelColors[0] = 62;
				break;
			case 20054:
				itemDef.name = "Saturn legs";
				ItemDefinition predator_legs2 = ItemDefinition.forID(13917);
				itemDef.cloneFrom(predator_legs2);
				itemDef.modelId = 42220;
				itemDef.primaryMaleModel = 42221;
				itemDef.primaryFemaleModel = 42221;
				itemDef.spriteTranslateY = -5;
				itemDef.itemActions = new String[5];
				itemDef.itemActions[1] = "Wear";
				itemDef.itemActions[4] = "Drop";
				itemDef.originalModelColors = new int[1];
				itemDef.originalModelColors[0] = 65;
				itemDef.modifiedModelColors = new int[1];
				itemDef.modifiedModelColors[0] = 62;
				break;
			case 20057:
				itemDef.name = "Double-blade execution";
				ItemDefinition blade1 = ItemDefinition.forID(20821);
				itemDef.cloneFrom(blade1);
				itemDef.modelId = 42222;
				itemDef.primaryMaleModel = 42223;
				itemDef.primaryFemaleModel = 42223;
				itemDef.spriteScale = 3200;
				itemDef.itemActions = new String[5];
				itemDef.itemActions[1] = "Wear";
				itemDef.itemActions[4] = "Drop";
				itemDef.originalModelColors = new int[1];
				itemDef.originalModelColors[0] = 66;
				itemDef.modifiedModelColors = new int[1];
				itemDef.modifiedModelColors[0] = 62;
				break;
			case 20058:
				itemDef.name = "Rivary katana";
				ItemDefinition katana = ItemDefinition.forID(20821);
				itemDef.cloneFrom(katana);
				itemDef.modelId = 42224;
				itemDef.primaryMaleModel = 42225;
				itemDef.primaryFemaleModel = 42225;
				itemDef.spriteScale = 2000;
				itemDef.itemActions = new String[5];
				itemDef.itemActions[1] = "Wear";
				itemDef.itemActions[4] = "Drop";
				itemDef.originalModelColors = new int[1];
				itemDef.originalModelColors[0] = 56;
				itemDef.modifiedModelColors = new int[1];
				itemDef.modifiedModelColors[0] = 62;
				break;
			case 20059:
				itemDef.name = "Ivy scythe";
				ItemDefinition scythe = ItemDefinition.forID(19780);
				itemDef.cloneFrom(scythe);
				itemDef.modelId = 42226;
				itemDef.primaryMaleModel = 42227;
				itemDef.primaryFemaleModel = 42227;
				itemDef.spriteScale = 2000;
				itemDef.itemActions = new String[5];
				itemDef.itemActions[1] = "Wear";
				itemDef.itemActions[4] = "Drop";
			
				break;
			case 20060:
				itemDef.name = "Demonic blade";
				ItemDefinition blade = ItemDefinition.forID(19780);
				itemDef.cloneFrom(blade);
				itemDef.modelId = 42228;
				itemDef.primaryMaleModel = 42229;
				itemDef.primaryFemaleModel = 42229;
				itemDef.spriteScale = 4000;
			
				itemDef.spriteRoll = 100;
				itemDef.itemActions = new String[5];
				itemDef.itemActions[1] = "Wear";
				itemDef.itemActions[4] = "Drop";
		
				break;
			case 40378:
				
				itemDef.name = "Goku torso";
				break;
			 case 20089:
					itemDef.name = "Sanctum frost (goku) helm";
					ItemDefinition goku_helm = ItemDefinition.forID(4716);
					itemDef.cloneFrom(goku_helm);
					itemDef.modelId = 42230;
					itemDef.primaryMaleModel = 42231;
					itemDef.primaryFemaleModel = 42231;
					itemDef.spriteRoll = 40;
					itemDef.spritePitch = 10;
					itemDef.spriteScale = 1000;
					itemDef.originalModelColors = new int[1];
					itemDef.originalModelColors[0] = 63;
					itemDef.modifiedModelColors = new int[1];
					itemDef.modifiedModelColors[0] = 62;
					itemDef.itemActions[1] = "Wear";
					itemDef.itemActions[4] = "Drop";
					break;//arlo
				case 20090:
					itemDef.name = "Goku body";
					ItemDefinition goku_body = ItemDefinition.forID(13911);
					itemDef.cloneFrom(goku_body);
					itemDef.modelId = 42232;
					itemDef.primaryMaleModel = 42233;
					itemDef.primaryFemaleModel = 42233;
			itemDef.spriteTranslateY = -11;
			itemDef.itemActions = new String[5];
			itemDef.itemActions[1] = "Wear";
			itemDef.itemActions[4] = "Drop";
			itemDef.originalModelColors = new int[1];
			itemDef.originalModelColors[0] = 63;
			itemDef.modifiedModelColors = new int[1];
			itemDef.modifiedModelColors[0] = 62;
					break;
				case 49560:
					itemDef.name = "Wealth Shard";
					ItemDefinition sharw = ItemDefinition.forID(49529);
					itemDef.cloneFrom(sharw);
					itemDef.rdc2 = 51155;
					break;
				case 40376:
					itemDef.name = "Goku bracers";
					break;
				case 20091:
					itemDef.name = "Goku legs";
					ItemDefinition goku_legs = ItemDefinition.forID(13917);
					itemDef.cloneFrom(goku_legs);
					itemDef.modelId = 42234;
					itemDef.primaryMaleModel = 42235;
					itemDef.primaryFemaleModel = 42235;
					itemDef.spriteTranslateY = -5;
					itemDef.itemActions = new String[5];
					itemDef.itemActions[1] = "Wear";
					itemDef.itemActions[4] = "Drop";
					itemDef.originalModelColors = new int[1];
					itemDef.originalModelColors[0] = 63;
					itemDef.modifiedModelColors = new int[1];
					itemDef.modifiedModelColors[0] = 62;
					break;
				
				case 20092:
					ItemDefinition goku_glove = ItemDefinition.forID(4716);
					itemDef.cloneFrom(goku_glove);
					itemDef.modelId = 42236;
					itemDef.primaryMaleModel = 42237;
					itemDef.primaryFemaleModel = 42237;
					itemDef.name = "Goku gloves";
					itemDef.itemActions = new String[5];
					itemDef.itemActions[1] = "Wear";
					itemDef.itemActions[4] = "Drop";
				break;
				case 20093:
					ItemDefinition goku_boots = ItemDefinition.forID(4716);
					itemDef.cloneFrom(goku_boots);
					itemDef.modelId = 42238;
					itemDef.primaryMaleModel = 42238;
					itemDef.primaryFemaleModel = 42238;
					itemDef.name = "Sanctum frost boots";
					itemDef.itemActions = new String[5];
					itemDef.itemActions[1] = "Wear";
					itemDef.itemActions[4] = "Drop";
				break;
				
				case 20096:
					itemDef.name = "Shikru helm";
					ItemDefinition shikru_helm = ItemDefinition.forID(4716);
					itemDef.cloneFrom(shikru_helm);
					itemDef.modelId = 42239;
					itemDef.primaryMaleModel = 42240;
					itemDef.primaryFemaleModel = 42240;
					itemDef.originalModelColors = new int[1];
					itemDef.originalModelColors[0] = 61;
					itemDef.modifiedModelColors = new int[1];
					itemDef.modifiedModelColors[0] = 53;
					itemDef.itemActions = new String[5];
					itemDef.itemActions[1] = "Wear";
					itemDef.itemActions[4] = "Drop";
					break;//arlo
				case 20098:
					itemDef.name = "Shikru body";
					ItemDefinition shikru_body = ItemDefinition.forID(13911);
					itemDef.cloneFrom(shikru_body);
					itemDef.modelId = 42241;
					itemDef.primaryMaleModel = 42242;
					itemDef.primaryFemaleModel = 42242;
			itemDef.spriteTranslateY = -11;
			itemDef.itemActions = new String[5];
			itemDef.itemActions[1] = "Wear";
			itemDef.itemActions[4] = "Drop";
			itemDef.originalModelColors = new int[1];
			itemDef.originalModelColors[0] = 61;
			itemDef.modifiedModelColors = new int[1];
			itemDef.modifiedModelColors[0] = 53;
					break;
				case 20099:
					itemDef.name = "Shikru legs";
					ItemDefinition shikru_legs = ItemDefinition.forID(13917);
					itemDef.cloneFrom(shikru_legs);
					itemDef.modelId = 42243;
					itemDef.primaryMaleModel = 42244;
					itemDef.primaryFemaleModel = 42244;
					itemDef.spriteTranslateY = -5;
					itemDef.itemActions = new String[5];
					itemDef.itemActions[1] = "Wear";
					itemDef.itemActions[4] = "Drop";
					itemDef.originalModelColors = new int[1];
					itemDef.originalModelColors[0] = 61;
					itemDef.modifiedModelColors = new int[1];
					itemDef.modifiedModelColors[0] = 53;
					break;
				case 20100:
					itemDef.name = "Shikru cape";
					ItemDefinition shikru_cape = ItemDefinition.forID(1052);
					itemDef.cloneFrom(shikru_cape);
					itemDef.modelId = 42245;
					itemDef.primaryMaleModel = 42246;
					itemDef.primaryFemaleModel = 42246;
					itemDef.spriteTranslateY = -5;
					itemDef.itemActions = new String[5];
					itemDef.itemActions[1] = "Wear";
					itemDef.itemActions[4] = "Drop";
					itemDef.originalModelColors = new int[1];
					itemDef.originalModelColors[0] = 61;
					itemDef.modifiedModelColors = new int[1];
					itemDef.modifiedModelColors[0] = 53;
					itemDef.spriteScale = 2000;
					break;
				 case 20101:
						itemDef.name = "Sorrow horn coif";
						ItemDefinition sorrow_helm = ItemDefinition.forID(4716);
						itemDef.cloneFrom(sorrow_helm);
						itemDef.modelId = 42247;
						itemDef.primaryMaleModel = 42248;
						itemDef.primaryFemaleModel = 42248;
						itemDef.originalModelColors = new int[1];
						itemDef.originalModelColors[0] = 74;
						itemDef.modifiedModelColors = new int[1];
						itemDef.modifiedModelColors[0] = 40;
						itemDef.itemActions = new String[5];
						itemDef.itemActions[1] = "Wear";
						itemDef.itemActions[4] = "Drop";
						break;//arlo
					case 20102:
						itemDef.name = "Sorrow body";
						ItemDefinition sorrow_body = ItemDefinition.forID(13911);
						itemDef.cloneFrom(sorrow_body);
						itemDef.modelId = 42249;
						itemDef.primaryMaleModel = 42250;
						itemDef.primaryFemaleModel = 42250;
				itemDef.spriteTranslateY = -11;
				itemDef.itemActions = new String[5];
				itemDef.itemActions[1] = "Wear";
				itemDef.itemActions[4] = "Drop";
				itemDef.originalModelColors = new int[1];
				itemDef.originalModelColors[0] = 74;
				itemDef.modifiedModelColors = new int[1];
				itemDef.modifiedModelColors[0] = 40;
						break;
					case 20103:
						itemDef.name = "Sorrow chaps";
						ItemDefinition sorrow_legs = ItemDefinition.forID(13917);
						itemDef.cloneFrom(sorrow_legs);
						itemDef.modelId = 42251;
						itemDef.primaryMaleModel = 42252;
						itemDef.primaryFemaleModel = 42252;
						itemDef.spriteTranslateY = -5;
						itemDef.itemActions = new String[5];
						itemDef.itemActions[1] = "Wear";
						itemDef.itemActions[4] = "Drop";
						itemDef.originalModelColors = new int[1];
						itemDef.originalModelColors[0] = 74;
						itemDef.modifiedModelColors = new int[1];
						itemDef.modifiedModelColors[0] = 40;
						break;
					case 20104:
						itemDef.name = "Wealth focus";
						itemDef.modelId = 42253;
						itemDef.primaryMaleModel = 42254;
						itemDef.primaryFemaleModel = 42255;
						itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
						itemDef.spriteTranslateX = 1;
						itemDef.spriteTranslateY = -5;
						itemDef.spritePitch = 78;
						itemDef.spriteRoll = 135;
						itemDef.spriteScale = 1180;
					break;
					case 20105:
					
						itemDef.name = "Wealth ring";
						itemDef.modelId = 42256;
						itemDef.primaryMaleModel = 42256;
						itemDef.primaryFemaleModel = 42256;
						itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
						//itemDef.spriteTranslateX = 1;
					//	itemDef.spriteTranslateY = -5;
						itemDef.spritePitch = 320;
						itemDef.spriteRoll = 191;
						itemDef.spriteScale = 600;
					break;
				
					case 20107:
						itemDef.name = "Brutal whip";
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
						itemDef.originalModelColors= new int[] {10,10,116,10,116};
					break;
				
					
					   case 20108:
							itemDef.name = "@red@Blood@lre@ Torva full helm";
							ItemDefinition btorvahelm = ItemDefinition.forID(14008);
							itemDef.cloneFrom(btorvahelm);
							itemDef.groundActions = new String[5];
							itemDef.groundActions[2] = "Take";
							itemDef.itemActions = new String[5];
							itemDef.itemActions[1] = "Wear";
							itemDef.itemActions[2] = "Check-charges";
							itemDef.itemActions[4] = "Drop";
							break;
					   case 20109:
							itemDef.name = "@red@Blood@lre@ Torva platebody";
							ItemDefinition btorvabody = ItemDefinition.forID(14009);
							itemDef.cloneFrom(btorvabody);
							itemDef.groundActions = new String[5];
							itemDef.groundActions[2] = "Take";
							itemDef.itemActions = new String[5];
							itemDef.itemActions[1] = "Wear";
							itemDef.itemActions[2] = "Check-charges";
							itemDef.itemActions[4] = "Drop";
							break;
					   case 20110:
							itemDef.name = "@red@Blood@lre@ Torva platelegs";
							ItemDefinition btorvalegs = ItemDefinition.forID(14010);
							itemDef.cloneFrom(btorvalegs);
							itemDef.groundActions = new String[5];
							itemDef.groundActions[2] = "Take";
							itemDef.itemActions = new String[5];
							itemDef.itemActions[1] = "Wear";
							itemDef.itemActions[2] = "Check-charges";
							itemDef.itemActions[4] = "Drop";
							break;
					   case 20111:
							itemDef.name = "Blaziken helm";
							ItemDefinition Blaze1 = ItemDefinition.forID(4716);
							itemDef.cloneFrom(Blaze1);
							itemDef.modelId = 42264;
							itemDef.primaryMaleModel = 42265;
							itemDef.primaryFemaleModel = 42265;
							itemDef.spriteRoll = 80;
							itemDef.spritePitch = 80;
							itemDef.spriteScale = 1200;
							itemDef.spriteTranslateX = -20;
							itemDef.originalModelColors = new int[1];
							itemDef.originalModelColors[0] = 63;
							itemDef.modifiedModelColors = new int[1];
							itemDef.modifiedModelColors[0] = 62;
							itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
							break;//arlo
					
						case 20112:
							ItemDefinition Blaze4 = ItemDefinition.forID(4716);
							itemDef.cloneFrom(Blaze4);
							itemDef.name = "Blaziken gaurds";
							itemDef.modelId = 42270;
							itemDef.primaryMaleModel = 42271;
							itemDef.primaryFemaleModel = 42271;
							itemDef.spriteScale = 1000;	
							itemDef.spriteTranslateX = -6;
							itemDef.spriteTranslateY = 0;
							itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
							break;
						 case 20113:
								itemDef.name = "Elixir helm";
								ItemDefinition helmd = ItemDefinition.forID(4716);
								itemDef.cloneFrom(helmd);
								itemDef.modelId = 42272;
								itemDef.itemActions = new String[5];
								itemDef.itemActions[1] = "Wear";
								itemDef.itemActions[4] = "Drop";
								itemDef.primaryMaleModel = 42273;
								itemDef.primaryFemaleModel = 42273;
								itemDef.originalModelColors = new int[1];
								itemDef.originalModelColors[0] = 97;
								itemDef.modifiedModelColors = new int[1];
								itemDef.modifiedModelColors[0] = 56;
								itemDef.spriteScale = 1000;
								break;//arlo
							case 20114:
								itemDef.name = "Elixir body";
								ItemDefinition helmd2 = ItemDefinition.forID(13911);
								itemDef.cloneFrom(helmd2);
								itemDef.modelId = 42274;
								itemDef.primaryMaleModel = 42275;
								itemDef.primaryFemaleModel = 42275;
						itemDef.spriteTranslateY = -11;
						itemDef.itemActions = new String[5];
						itemDef.itemActions[1] = "Wear";
						itemDef.itemActions[4] = "Drop";
						itemDef.originalModelColors = new int[1];
						itemDef.originalModelColors[0] = 97;
						itemDef.modifiedModelColors = new int[1];
						itemDef.modifiedModelColors[0] = 56;
						itemDef.spriteScale = 1700;

								break;
							case 20115:
								itemDef.name = "Elixir legs";
								ItemDefinition helmd3 = ItemDefinition.forID(13917);
								itemDef.cloneFrom(helmd3);
								itemDef.modelId = 42276;
								itemDef.primaryMaleModel = 42277;
								itemDef.primaryFemaleModel = 42277;
								itemDef.spriteTranslateY = -5;
								itemDef.itemActions = new String[5];
								itemDef.itemActions[1] = "Wear";
								itemDef.itemActions[4] = "Drop";
								itemDef.originalModelColors = new int[1];
								itemDef.originalModelColors[0] = 97;
								itemDef.modifiedModelColors = new int[1];
								itemDef.modifiedModelColors[0] = 56;
								itemDef.spriteScale = 2000;
								break;
							case 20116:
								ItemDefinition helmd4 = ItemDefinition.forID(4716);
								itemDef.cloneFrom(helmd4);
								itemDef.modelId = 42280;
								itemDef.primaryMaleModel = 42280;
								itemDef.primaryFemaleModel = 42280;
								itemDef.name = "Elixir boots";
								itemDef.originalModelColors = new int[1];
								itemDef.originalModelColors[0] = 97;
								itemDef.modifiedModelColors = new int[1];
								itemDef.modifiedModelColors[0] = 56;
								itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
							break;
							case 667:
								itemDef.originalModelColors = new int[] { /*stock bottom*/18310,  /*stock top*/18310, /*limbs*/6073,  /*back*/65466, /*stock top*/65466, /*limbs*/65466,  /*back*/65466,};
								itemDef.modifiedModelColors = new int[] {39818, 43321, 127, 43992, 43486, 43235, 42095};
								//itemDef.special = true;

								/*itemDef.originalModelColors = new int[] { stock bottom33935,  stock top32650, limbs28829,  back63423, stock top65440, limbs63423,  back65440,};
								itemDef.modifiedModelColors = new int[] {39818, 43321, 127, 43992, 43486, 43235, 42095};
								itemDef.special = true;*/
								break;
							case 20117:
								itemDef.name = "Elixir wings";
								ItemDefinition helmd5 = ItemDefinition.forID(1052);
								itemDef.cloneFrom(helmd5);
								itemDef.modelId = 37048;	
								itemDef.primaryMaleModel = 37048;
								itemDef.primaryFemaleModel = 37048;
								itemDef.spriteTranslateY = -5;
								itemDef.itemActions = new String[5];
								itemDef.itemActions[1] = "Wear";
								itemDef.itemActions[4] = "Drop";
								
								itemDef.spriteScale = 3000;
								break;
case 21440:
itemDef.name = "Death wings";
itemDef.modelId = 70992;	
itemDef.primaryMaleModel = 70992;
itemDef.primaryFemaleModel = 70992;
itemDef.spriteScale = 3100;
itemDef.spriteRoll = 130;
itemDef.spritePitch = 78;
itemDef.spriteYaw = 0;
itemDef.spriteTranslateX = -20;
itemDef.spriteTranslateY = 55;
itemDef.itemActions = new String[5];
itemDef.itemActions[1] = "Wear";
itemDef.itemActions[4] = "Drop";
itemDef.rdc2 = 2552221;
break;
case 21961:
itemDef.name = "Evergreen wings";
itemDef.modelId = 70992;	
itemDef.primaryMaleModel = 70992;
itemDef.primaryFemaleModel = 70992;
itemDef.spriteScale = 3100;
itemDef.spriteRoll = 130;
itemDef.spritePitch = 78;
itemDef.spriteYaw = 0;
itemDef.spriteTranslateX = -20;
itemDef.spriteTranslateY = 55;
itemDef.itemActions = new String[5];
itemDef.itemActions[1] = "Wear";
itemDef.itemActions[4] = "Drop";
itemDef.rdc2 = 2511532;
break;
case 21309:
itemDef.name = "Gaurdian wings";
itemDef.modelId = 70992;	
itemDef.primaryMaleModel = 70992;
itemDef.primaryFemaleModel = 70992;
itemDef.spriteScale = 3100;
itemDef.spriteRoll = 130;
itemDef.spritePitch = 78;
itemDef.spriteYaw = 0;
itemDef.spriteTranslateX = -20;
itemDef.spriteTranslateY = 55;
itemDef.itemActions = new String[5];
itemDef.itemActions[1] = "Wear";
itemDef.itemActions[4] = "Drop";
itemDef.rdc2 = 28122987;
break;
case 20813:
itemDef.name = "Shadow wings";
itemDef.modelId = 70992;	
itemDef.primaryMaleModel = 70992;
itemDef.primaryFemaleModel = 70992;
itemDef.spriteScale = 3100;
itemDef.spriteRoll = 130;
itemDef.spritePitch = 78;
itemDef.spriteYaw = 0;
itemDef.spriteTranslateX = -20;
itemDef.spriteTranslateY = 55;
itemDef.itemActions = new String[5];
itemDef.itemActions[1] = "Wear";
itemDef.itemActions[4] = "Drop";
itemDef.rdc2 = 2121514;
break;
case 18099:
itemDef.name = "Angelic wings";
itemDef.modelId = 70992;	
itemDef.primaryMaleModel = 70992;
itemDef.primaryFemaleModel = 70992;
itemDef.spriteScale = 3100;
itemDef.spriteRoll = 130;
itemDef.spritePitch = 78;
itemDef.spriteYaw = 0;
itemDef.spriteTranslateX = -20;
itemDef.spriteTranslateY = 55;
itemDef.itemActions = new String[5];
itemDef.itemActions[1] = "Wear";
itemDef.itemActions[4] = "Drop";
itemDef.rdc2 = 235511;
break;
case 14521:
itemDef.name = "Bikini wings";
itemDef.modelId = 70992;	
itemDef.primaryMaleModel = 70992;
itemDef.primaryFemaleModel = 70992;
itemDef.spriteScale = 3100;
itemDef.spriteRoll = 130;
itemDef.spritePitch = 78;
itemDef.spriteYaw = 0;
itemDef.spriteTranslateX = -20;
itemDef.spriteTranslateY = 55;
itemDef.itemActions = new String[5];
itemDef.itemActions[1] = "Wear";
itemDef.itemActions[4] = "Drop";
itemDef.rdc2 = 254442;
break;
case 3990:
itemDef.name = "Chambers of xeric prot";
itemDef.modelId = 70519;	
itemDef.primaryMaleModel = 70519;
itemDef.primaryFemaleModel = 70519;
itemDef.spriteScale = 3100;
itemDef.spriteRoll = 130;
itemDef.spritePitch = 78;
itemDef.spriteYaw = 0;
itemDef.spriteTranslateX = -20;
itemDef.spriteTranslateY = 55;
itemDef.itemActions = new String[5];
itemDef.itemActions[1] = "Wear";
itemDef.itemActions[4] = "Drop";
itemDef.modifiedModelColors = new int[] {40,60};
itemDef.originalModelColors = new int[] {50,50};


break;
case 15409:
itemDef.name = "Ancestral wings";
itemDef.modelId = 70516;	
itemDef.primaryMaleModel = 70516;
itemDef.primaryFemaleModel = 70516;
itemDef.spriteScale = 3100;
itemDef.spriteRoll = 150;
itemDef.spritePitch = 78;
itemDef.spriteYaw = 0;
itemDef.spriteTranslateX = -35;
itemDef.spriteTranslateY = 80;
itemDef.itemActions = new String[5];
itemDef.itemActions[1] = "Wear";
itemDef.itemActions[4] = "Drop";
itemDef.modifiedModelColors = new int[] {2114,5395,5402,4362};
itemDef.originalModelColors = new int[] {126,127,127,127};
break;
case 20380:
itemDef.name = "Metalic wings";
itemDef.modelId = 70992;	
itemDef.primaryMaleModel = 70992;
itemDef.primaryFemaleModel = 70992;
itemDef.spriteScale = 3100;
itemDef.spriteRoll = 130;
itemDef.spritePitch = 78;
itemDef.spriteYaw = 0;
itemDef.spriteTranslateX = -20;
itemDef.spriteTranslateY = 55;
itemDef.itemActions = new String[5];
itemDef.itemActions[1] = "Wear";
itemDef.itemActions[4] = "Drop";
itemDef.rdc2 = 1354960;
break;
case 3222:
itemDef.name = "Essence wings";
itemDef.modelId = 70992;	
itemDef.primaryMaleModel = 70992;
itemDef.primaryFemaleModel = 70992;
itemDef.spriteScale = 3100;
itemDef.spriteRoll = 130;
itemDef.spritePitch = 78;
itemDef.spriteYaw = 0;
itemDef.spriteTranslateX = -20;
itemDef.spriteTranslateY = 55;
itemDef.itemActions = new String[5];
itemDef.itemActions[1] = "Wear";
itemDef.itemActions[4] = "Drop";
//itemDef.rdc2 = 93818189;
break;
case 8328:
itemDef.name = "Platinum wings";
itemDef.modelId = 70992;	
itemDef.primaryMaleModel = 70992;
itemDef.primaryFemaleModel = 70992;
itemDef.spriteScale = 3100;
itemDef.spriteRoll = 130;
itemDef.spritePitch = 78;
itemDef.spriteYaw = 0;
itemDef.spriteTranslateX = -20;
itemDef.spriteTranslateY = 55;
itemDef.itemActions = new String[5];
itemDef.itemActions[1] = "Wear";
itemDef.itemActions[4] = "Drop";
itemDef.rdc2 = 28212948;
break;
case 21469:
itemDef.name = "Vortex wings";
itemDef.modelId = 70992;	
itemDef.primaryMaleModel = 70992;
itemDef.primaryFemaleModel = 70992;
itemDef.spriteScale = 3100;
itemDef.spriteRoll = 130;
itemDef.spritePitch = 78;
itemDef.spriteYaw = 0;
itemDef.spriteTranslateX = -20;
itemDef.spriteTranslateY = 55;
itemDef.itemActions = new String[5];
itemDef.itemActions[1] = "Wear";
itemDef.itemActions[4] = "Drop";
itemDef.rdc2 = 96412;
break;

case 8948:
itemDef.name = "Obsidian wings";
itemDef.modelId = 70992;	
itemDef.primaryMaleModel = 70992;
itemDef.primaryFemaleModel = 70992;
itemDef.spriteScale = 3100;
itemDef.spriteRoll = 130;
itemDef.spritePitch = 78;
itemDef.spriteYaw = 0;
itemDef.spriteTranslateX = -20;
itemDef.spriteTranslateY = 55;
itemDef.itemActions = new String[5];
itemDef.itemActions[1] = "Wear";
itemDef.itemActions[4] = "Drop";
itemDef.rdc2 = 80088900;
break;
case 7962:
itemDef.name = "Epicurus wings";
itemDef.modelId = 70992;	
itemDef.primaryMaleModel = 70992;
itemDef.primaryFemaleModel = 70992;
itemDef.spriteScale = 3100;
itemDef.spriteRoll = 130;
itemDef.spritePitch = 78;
itemDef.spriteYaw = 0;
itemDef.spriteTranslateX = -20;
itemDef.spriteTranslateY = 55;
itemDef.itemActions = new String[5];
itemDef.itemActions[1] = "Wear";
itemDef.itemActions[4] = "Drop";
itemDef.rdc2 = 50022;
break;

case 21550:
itemDef.name = "Vampyre wings";
itemDef.modelId = 70992;	
itemDef.primaryMaleModel = 70992;
itemDef.primaryFemaleModel = 70992;
itemDef.spriteScale = 3100;
itemDef.spriteRoll = 130;
itemDef.spritePitch = 78;
itemDef.spriteYaw = 0;
itemDef.spriteTranslateX = -20;
itemDef.spriteTranslateY = 55;
itemDef.itemActions = new String[5];
itemDef.itemActions[1] = "Wear";
itemDef.itemActions[4] = "Drop";
itemDef.rdc2 = 64554545;
break;
case 9970:
itemDef.name = "Church wings";
itemDef.modelId = 70992;	
itemDef.primaryMaleModel = 70992;
itemDef.primaryFemaleModel = 70992;
itemDef.spriteScale = 3100;
itemDef.spriteRoll = 130;
itemDef.spritePitch = 78;
itemDef.spriteYaw = 0;
itemDef.spriteTranslateX = -20;
itemDef.spriteTranslateY = 55;
itemDef.itemActions = new String[5];
itemDef.itemActions[1] = "Wear";
itemDef.itemActions[4] = "Drop";
itemDef.rdc2 = 24424;
break;
case 3347:
itemDef.name = "Pacific wings";
itemDef.modelId = 70992;	
itemDef.primaryMaleModel = 70992;
itemDef.primaryFemaleModel = 70992;
itemDef.spriteScale = 3100;
itemDef.spriteRoll = 130;
itemDef.spritePitch = 78;
itemDef.spriteYaw = 0;
itemDef.spriteTranslateX = -20;
itemDef.spriteTranslateY = 55;
itemDef.itemActions = new String[5];
itemDef.itemActions[1] = "Wear";
itemDef.itemActions[4] = "Drop";
itemDef.rdc2 = 2662273;
break;
case 9568:
itemDef.name = "Extinguish wings";
itemDef.modelId = 70992;	
itemDef.primaryMaleModel = 70992;
itemDef.primaryFemaleModel = 70992;
itemDef.spriteScale = 3100;
itemDef.spriteRoll = 130;
itemDef.spritePitch = 78;
itemDef.spriteYaw = 0;
itemDef.spriteTranslateX = -20;
itemDef.spriteTranslateY = 55;
itemDef.itemActions = new String[5];
itemDef.itemActions[1] = "Wear";
itemDef.itemActions[4] = "Drop";
itemDef.rdc2 = 24444444;
break;
							case 50609:
								itemDef.rdc2 = 1970000;
								break;
							case 20118:
								itemDef.name = "Elixir scythe";
								ItemDefinition helmd6 = ItemDefinition.forID(19780);
								itemDef.cloneFrom(helmd6);
								itemDef.modelId = 42278;
								itemDef.primaryMaleModel = 42279;
								itemDef.primaryFemaleModel = 42279;
								itemDef.spriteScale = 2000;
								itemDef.itemActions = new String[5];
								itemDef.itemActions[1] = "Wear";
								itemDef.originalModelColors = new int[1];
								itemDef.originalModelColors[0] = 97;
								itemDef.modifiedModelColors = new int[1];
								itemDef.modifiedModelColors[0] = 56;
								itemDef.itemActions[4] = "Drop";
							
								break;
							case 8147:
								itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
								itemDef.primaryMaleModel = 13198;;
								itemDef.primaryFemaleModel = 13198;
								itemDef.rdc2 = 294295;
								break;
							case 20119:
								ItemDefinition helmd7 = ItemDefinition.forID(4716);
								itemDef.cloneFrom(helmd7);
								itemDef.modelId = 42281;
								itemDef.primaryMaleModel = 42282;
								itemDef.primaryFemaleModel = 42282;
								itemDef.originalModelColors = new int[1];
								itemDef.originalModelColors[0] = 97;
								itemDef.modifiedModelColors = new int[1];
								itemDef.modifiedModelColors[0] = 56;
								itemDef.name = "Elixir gloves";
								itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
							break;
							case 20120:
			itemDef.name = "Baby king black dragon";
			itemDef.modelId = 42290;
			itemDef.spriteScale = 3000;//zoom
			itemDef.spriteRoll = 175;//rotationx
			itemDef.spritePitch = 158;//rotationy
			itemDef.spriteTranslateX = -35;//x
			itemDef.spriteTranslateY = -35;//yz
			itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
		
			
			break;
							case 789:
								itemDef.modelId = 3241;
								itemDef.primaryFemaleModel = 3241;
								itemDef.primaryMaleModel = 3241;
								itemDef.spriteScale = 2000;
								itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
								itemDef.modifiedModelColors= new int[] {40133,1813,1796};
						
								itemDef.originalModelColors  = new int[] {43206,43206,43206 };
								break;
							case 790:
								itemDef.modelId = 3240;
								itemDef.primaryFemaleModel = 3240;
								itemDef.primaryMaleModel = 3240;
								itemDef.spriteScale = 3240;
								itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
								itemDef.modifiedModelColors= new int[] {39986,39999,40038,39974,1821};
		
			itemDef.originalModelColors  = new int[] {43206,43206,43206,43206,43206};
								break;
							case 5494:
								itemDef.name = "Baby red dragon";
								ItemDefinition babydra11 = ItemDefinition.forID(8134);
			itemDef.cloneFrom(babydra11);
			itemDef.modifiedModelColors= new int[] {70, 61, 53, 41};
			itemDef.originalModelColors  = new int[] {2960, 2962, 3988, 2838 };
			itemDef.spriteScale = 3700;
			itemDef.spritePitch = 275;
			itemDef.spriteRoll = 600;break;
							case 5495:
								itemDef.name = "Baby gold dragon";
								ItemDefinition babydra1 = ItemDefinition.forID(8134);
			itemDef.cloneFrom(babydra1);
			itemDef.modifiedModelColors= new int[] {70, 61, 53, 41};
			itemDef.originalModelColors  = new int[] {9128,9128,9128,9128};
			itemDef.spriteScale = 3700;
			itemDef.spritePitch = 275;
			itemDef.spriteRoll = 600;break;
							case 5496:
								itemDef.name = "Baby blue dragon";
								ItemDefinition babydra113 = ItemDefinition.forID(8134);
			itemDef.cloneFrom(babydra113);
			itemDef.modifiedModelColors= new int[] {70, 61, 53, 41};
			itemDef.originalModelColors  = new int[] { -22242, -22242, -22242, -22242};
			itemDef.spriteScale = 3700;
			itemDef.spritePitch = 275;
			itemDef.spriteRoll = 600;break;
							case 5497:
								itemDef.name = "Baby green dragon";
								ItemDefinition babydra111 = ItemDefinition.forID(8134);
			itemDef.cloneFrom(babydra111);
			itemDef.modifiedModelColors= new int[] {70, 61, 53, 41};
			itemDef.originalModelColors  = new int[] { 17705, 18320, 18196, 18072};
			itemDef.spriteScale = 3700;
			itemDef.spritePitch = 275;
			itemDef.spriteRoll = 600;break;
							case 5498:
								itemDef.name = "Baby black dragon";
								ItemDefinition babydra1111 = ItemDefinition.forID(8134);
			itemDef.cloneFrom(babydra1111);
			itemDef.modifiedModelColors= new int[] {70, 61, 53, 41};
			itemDef.originalModelColors  = new int[] { 8, 13, 7, 11};
			itemDef.spriteScale = 3700;
			itemDef.spritePitch = 275;
			itemDef.spriteRoll = 600;
			
			break;
							case 243:
								itemDef.rdc2= 28515;
								itemDef.name = "Perfect gold dragon scale";
								break;
							case 20122:
								itemDef.name = "Developer's cape";
								ItemDefinition ownercape = ItemDefinition.forID(1007);
								itemDef.cloneFrom(ownercape);
								itemDef.modelId = 42293;
								itemDef.primaryMaleModel = 42292;
								itemDef.primaryFemaleModel = 42292;
								
								itemDef.itemActions = new String[5];
								itemDef.itemActions[1] = "Wear";
								itemDef.itemActions[4] = "Drop";
						//	itemDef.modifiedModelColors = new int[] {64403 , 64406 , 64409 , 934 , 959 , 913 ,23,102,0,6};

					        //	itemDef.originalModelColors = new int[] {1 , 1 , 1 , 1 , 1 , 1 ,1,1,1,1};
						
								itemDef.spriteScale = 2600;	
								break;
							case 20123:
								itemDef.name = "Christmas Aura";
								ItemDefinition santa = ItemDefinition.forID(1050);
								itemDef.cloneFrom(santa);
							itemDef.modelId = santa.modelId;
							itemDef.spriteRoll = 90;//200
								itemDef.spritePitch = 120;
								itemDef.spriteScale = 600;
								itemDef.primaryMaleModel = 42294;
								itemDef.primaryFemaleModel = 42294;
								itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
								break;
							
							case 20020:
								itemDef.name = "Spike mask";
								ItemDefinition spikeh = ItemDefinition.forID(74);
								itemDef.cloneFrom(spikeh);
								itemDef.spriteScale = 1000;
								itemDef.modelId = 42297;
								itemDef.primaryMaleModel = 42295;
								itemDef.primaryFemaleModel = 42295;
								itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
								break;
							case 20021:
								itemDef.name = "Buu helm";
								ItemDefinition buu = ItemDefinition.forID(4716);
								itemDef.cloneFrom(buu);
								itemDef.modelId = 70938;
								itemDef.primaryMaleModel = 70939;
								itemDef.primaryFemaleModel = 70939;
								itemDef.originalModelColors = new int[1];
								itemDef.originalModelColors[0] = 97;
								itemDef.modifiedModelColors = new int[1];
								itemDef.modifiedModelColors[0] = 56;
								itemDef.spriteScale = 1000;
								itemDef.itemActions = new String[5];
								itemDef.itemActions[1] = "Wear";
								itemDef.itemActions[4] = "Drop";
								break;//arlo
							case 20022:
								itemDef.name = "Buu body";
								ItemDefinition buu2 = ItemDefinition.forID(13911);
								itemDef.cloneFrom(buu2);
								itemDef.modelId = 70940;
								itemDef.primaryMaleModel = 70941;
								itemDef.primaryFemaleModel = 70941;
						itemDef.spriteTranslateY = -11;
						itemDef.itemActions = new String[5];
						itemDef.itemActions[1] = "Wear";
						itemDef.itemActions[4] = "Drop";
						itemDef.originalModelColors = new int[1];
						itemDef.originalModelColors[0] = 97;
						itemDef.modifiedModelColors = new int[1];
						itemDef.modifiedModelColors[0] = 56;
						itemDef.spriteScale = 1700;
								break;
							case 20023:
								itemDef.name = "Buu legs";
								ItemDefinition buu3 = ItemDefinition.forID(13917);
								itemDef.cloneFrom(buu3);
								itemDef.modelId = 70942;
								itemDef.primaryMaleModel = 70943;
								itemDef.primaryFemaleModel = 70943;
								itemDef.spriteTranslateY = -5;
								itemDef.itemActions = new String[5];
								itemDef.itemActions[1] = "Wear";
								itemDef.itemActions[4] = "Drop";
								itemDef.originalModelColors = new int[1];
								itemDef.originalModelColors[0] = 97;
								itemDef.modifiedModelColors = new int[1];
								itemDef.modifiedModelColors[0] = 56;
								itemDef.spriteScale = 2000;
								break;
							case 20024:
								itemDef.name = "Perfect cell helm";
								ItemDefinition cell = ItemDefinition.forID(4716);
								itemDef.cloneFrom(cell);
								itemDef.modelId = 70944;
								itemDef.primaryMaleModel = 70945;
								itemDef.primaryFemaleModel = 70945;
								itemDef.originalModelColors = new int[1];
								itemDef.originalModelColors[0] = 97;
								itemDef.modifiedModelColors = new int[1];
								itemDef.modifiedModelColors[0] = 56;
								itemDef.spriteScale = 1000;
								itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
							//	itemDef.rdc2 = 12512;
								break;//arlo
							case 20025:
								itemDef.name = "Perfect cell body";
								ItemDefinition cell2 = ItemDefinition.forID(13911);
								itemDef.cloneFrom(cell2);
								itemDef.modelId = 70946;
								itemDef.primaryMaleModel = 70947;
								itemDef.primaryFemaleModel = 70947;
						itemDef.spriteTranslateY = -11;
						itemDef.itemActions = new String[5];
						itemDef.itemActions[1] = "Wear";
						itemDef.itemActions[4] = "Drop";
						itemDef.originalModelColors = new int[1];
						itemDef.originalModelColors[0] = 97;
						itemDef.modifiedModelColors = new int[1];
						itemDef.modifiedModelColors[0] = 56;
						itemDef.spriteScale = 1700;
						//itemDef.rdc2 = 1251;
								break;
							case 20026:
								itemDef.name = "Perfect cell legs";
								ItemDefinition cell3 = ItemDefinition.forID(13917);
								itemDef.cloneFrom(cell3);
								itemDef.modelId = 70948;
								itemDef.primaryMaleModel = 70949;
								itemDef.primaryFemaleModel = 70949;
								itemDef.spriteTranslateY = -5;
								itemDef.itemActions = new String[5];
								itemDef.itemActions[1] = "Wear";
								itemDef.itemActions[4] = "Drop";
								itemDef.originalModelColors = new int[1];
								itemDef.originalModelColors[0] = 97;
								itemDef.modifiedModelColors = new int[1];
								itemDef.modifiedModelColors[0] = 56;
								itemDef.spriteScale = 2000;
							//	itemDef.rdc2 = 2421;
								break;
							 case 20027:
									itemDef.name = "Garfield helm";
									ItemDefinition Garfield = ItemDefinition.forID(4716);
									itemDef.cloneFrom(Garfield);
									itemDef.modelId = 70950;
									itemDef.primaryMaleModel = 70951;
									itemDef.primaryFemaleModel = 70951;
									itemDef.spriteRoll = 40;
									itemDef.spritePitch = 10;
									itemDef.spriteScale = 1000;
									itemDef.originalModelColors = new int[1];
									itemDef.originalModelColors[0] = 63;
									itemDef.modifiedModelColors = new int[1];
									itemDef.modifiedModelColors[0] = 62;
									itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
									break;//arlo
								case 20028:
									itemDef.name = "Furry top";
									ItemDefinition Garfiel2 = ItemDefinition.forID(13911);
									itemDef.cloneFrom(Garfiel2);
									itemDef.modelId = 70952;
									itemDef.primaryMaleModel = 70953;
									itemDef.primaryFemaleModel = 70953;
							itemDef.spriteTranslateY = -11;
							itemDef.itemActions = new String[5];
							itemDef.itemActions[1] = "Wear";
							itemDef.itemActions[4] = "Drop";
							itemDef.originalModelColors = new int[1];
							itemDef.originalModelColors[0] = 63;
							itemDef.modifiedModelColors = new int[1];
							itemDef.modifiedModelColors[0] = 62;
									break;
								
								
								case 20029:
									itemDef.name = "Furry legs";
									ItemDefinition Garfiel3 = ItemDefinition.forID(13917);
									itemDef.cloneFrom(Garfiel3);
									itemDef.modelId = 70954;
									itemDef.primaryMaleModel = 70955;
									itemDef.primaryFemaleModel = 70955;
									itemDef.spriteTranslateY = -5;
									itemDef.itemActions = new String[5];
									itemDef.itemActions[1] = "Wear";
									itemDef.itemActions[4] = "Drop";
									itemDef.originalModelColors = new int[1];
									itemDef.originalModelColors[0] = 63;
									itemDef.modifiedModelColors = new int[1];
									itemDef.modifiedModelColors[0] = 62;
									break;
								
								case 20030:
									ItemDefinition Garfiel4 = ItemDefinition.forID(4716);
									itemDef.cloneFrom(Garfiel4);
									itemDef.modelId = 70956;
									itemDef.primaryMaleModel = 70957;
									itemDef.spriteTranslateY = 0;
									itemDef.spriteTranslateX = 30;
									itemDef.spriteScale =500;
									itemDef.primaryFemaleModel = 70957;
									itemDef.name = "Furry gloves";
									itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
								break;
								case 20031:
									ItemDefinition Garfiel5 = ItemDefinition.forID(4716);
									itemDef.cloneFrom(Garfiel5);
									itemDef.modelId = 70958;
									itemDef.primaryMaleModel = 70958;
									itemDef.primaryFemaleModel = 70958;
									itemDef.name = "Furry boots";
									itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
								break;
								case 20032:
									ItemDefinition Garfiel6 = ItemDefinition.forID(4716);
									itemDef.cloneFrom(Garfiel6);
									itemDef.modelId = 70959;
									itemDef.spriteScale = 3000;
									itemDef.primaryMaleModel = 70960;
									itemDef.primaryFemaleModel = 70960;
									itemDef.name = "Silly jester";
									itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
								//	itemDef.oldschool = true;
									//itemDef.osrs = true;
									break;
								 case 15523:
										itemDef.name = "Justimon helm";
										ItemDefinition customhelm1 = ItemDefinition.forID(4716);
										itemDef.cloneFrom(customhelm1);
										itemDef.modelId = 13889;
										itemDef.primaryMaleModel = 13890;
										itemDef.primaryFemaleModel = 13890;
										itemDef.spriteRoll = 40;
										itemDef.spritePitch = 10;
										itemDef.spriteScale = 1000;
										itemDef.originalModelColors = new int[1];
										itemDef.originalModelColors[0] = 63;
										itemDef.modifiedModelColors = new int[1];
										itemDef.modifiedModelColors[0] = 62;
										itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
									//	itemDef.oldschool = true;
										break;//arlo
										
									case 15524:
										itemDef.name = "Justimon body";
										ItemDefinition custombody1 = ItemDefinition.forID(13911);
										itemDef.cloneFrom(custombody1);
										itemDef.modelId = 13891;
										itemDef.primaryMaleModel = 13892;
										itemDef.primaryFemaleModel = 13892;
								itemDef.spriteTranslateY = -11;
								itemDef.itemActions = new String[5];
								itemDef.itemActions[1] = "Wear";
								itemDef.itemActions[4] = "Drop";
								itemDef.originalModelColors = new int[1];
								itemDef.originalModelColors[0] = 63;
								itemDef.modifiedModelColors = new int[1];
								itemDef.modifiedModelColors[0] = 62;
							//	itemDef.oldschool = true;
										break;
									
									
									case 15525:
										itemDef.name = "Justimon legs";
										ItemDefinition customlegs1 = ItemDefinition.forID(13917);
										itemDef.cloneFrom(customlegs1);
										itemDef.modelId = 13893;
										itemDef.primaryMaleModel = 13894;
										itemDef.primaryFemaleModel = 13894;
										itemDef.spriteTranslateY = -5;
										itemDef.itemActions = new String[5];
										itemDef.itemActions[1] = "Wear";
										itemDef.itemActions[4] = "Drop";
										itemDef.originalModelColors = new int[1];
										itemDef.originalModelColors[0] = 63;
										itemDef.modifiedModelColors = new int[1];
										itemDef.modifiedModelColors[0] = 62;
									//	itemDef.oldschool = true;
										break;
									
									case 15526:
										itemDef.name = "Justimon gloves";
										ItemDefinition customgloves1 = ItemDefinition.forID(1850);
										itemDef.cloneFrom(customgloves1);
										itemDef.modelId = 13895;
										itemDef.primaryMaleModel = 13896;
										itemDef.primaryFemaleModel = 13896;
										//itemDef.spriteTranslateY = 0;
										//itemDef.spriteTranslateX = 25;
										itemDef.spriteScale = 800;
									
										itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
								//		itemDef.oldschool = true;
									break;
									case 15527:
										itemDef.name = "Justimon boots";
										ItemDefinition customboots1 = ItemDefinition.forID(4716);
										itemDef.cloneFrom(customboots1);
										itemDef.modelId = 13897;
										itemDef.primaryMaleModel = 13897;
										itemDef.primaryFemaleModel = 13897;
										itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
									//	itemDef.oldschool = true;
									break;
									
									 case 15528:
											itemDef.name = "MetalEtemon helm";
											ItemDefinition customhelm2 = ItemDefinition.forID(4716);
											itemDef.cloneFrom(customhelm2);
											itemDef.modelId = 8395;
											itemDef.primaryMaleModel = 8396;
											itemDef.primaryFemaleModel = 8396;
											itemDef.spriteRoll = 40;
											itemDef.spritePitch = 10;
											itemDef.spriteScale = 1000;
											itemDef.originalModelColors = new int[1];
											itemDef.originalModelColors[0] = 63;
											itemDef.modifiedModelColors = new int[1];
											itemDef.modifiedModelColors[0] = 62;
											itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
									//		itemDef.oldschool = true;
											break;//arlo
											
										case 15529:
											itemDef.name = "MetalEtemon body";
											ItemDefinition custombody2 = ItemDefinition.forID(13911);
											itemDef.cloneFrom(custombody2);
											itemDef.modelId = 8397;
											itemDef.primaryMaleModel = 8398;
											itemDef.primaryFemaleModel = 8398;
									itemDef.spriteTranslateY = -11;
									itemDef.itemActions = new String[5];
									itemDef.itemActions[1] = "Wear";
									itemDef.itemActions[4] = "Drop";
									itemDef.originalModelColors = new int[1];
									itemDef.originalModelColors[0] = 63;
									itemDef.modifiedModelColors = new int[1];
									itemDef.modifiedModelColors[0] = 62;
								//	itemDef.oldschool = true;
											break;
										
										
										case 15530:
											itemDef.name = "MetalEtemon legs";
											ItemDefinition customlegs2 = ItemDefinition.forID(13917);
											itemDef.cloneFrom(customlegs2);
											itemDef.modelId = 8399;
											itemDef.primaryMaleModel = 8400;
											itemDef.primaryFemaleModel = 8400;
											itemDef.spriteTranslateY = -5;
											itemDef.itemActions = new String[5];
											itemDef.itemActions[1] = "Wear";
											itemDef.itemActions[4] = "Drop";
											itemDef.originalModelColors = new int[1];
											itemDef.originalModelColors[0] = 63;
											itemDef.modifiedModelColors = new int[1];
											itemDef.modifiedModelColors[0] = 62;
									//		itemDef.oldschool = true;
											break;
										
										case 15531:
											itemDef.name = "MetalEtemon gloves";
											ItemDefinition customgloves2 = ItemDefinition.forID(1580);
											itemDef.cloneFrom(customgloves2);
											itemDef.modelId = 8401;
											itemDef.primaryMaleModel = 8402;
											itemDef.primaryFemaleModel = 8402;
										//	itemDef.spriteTranslateY = 0;
										//	itemDef.spriteTranslateX = 25;
											itemDef.spriteScale = 800;
										
											itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
									//		itemDef.oldschool = true;
										break;
										case 15532:
											itemDef.name = "MetalEtemon boots";
											ItemDefinition customboots2 = ItemDefinition.forID(4716);
											itemDef.cloneFrom(customboots2);
											itemDef.modelId = 8403;
											itemDef.primaryMaleModel = 8403;
											itemDef.primaryFemaleModel = 8403;
											itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
									//		itemDef.oldschool = true;
										break;
										case 6834:
											itemDef.name = "Bronze beta box";
											itemDef.itemActions = new String[] {"Open",null, null, null, "Drop"};

											break;
										case 6835:
											itemDef.name = "Gold beta box";
											itemDef.itemActions = new String[] {"Open",null, null, null, "Drop"};

											break;
										case 6836:
											itemDef.name = "Silver beta box";
											itemDef.rdc2 = 245556555;
											itemDef.itemActions = new String[] {"Open",null, null, null, "Drop"};

											break;
										case 6837:
											itemDef.name = "Santa's box";
											ItemDefinition capews11111 = ItemDefinition.forID(6199);
											itemDef.cloneFrom(capews11111);
										//	itemDef.spriteScale = 800;
											itemDef.rdc2 = 63444;
											itemDef.itemActions = new String[] {"Open",null, null, null, "Drop"};

											break;
										case 6838:
											itemDef.name = "Medium h'ween box";
											itemDef.spriteScale = 700;
											itemDef.rdc2 = 123451;
											itemDef.itemActions = new String[] {"Open",null, null, null, "Drop"};

											break;
										case 6839:
											itemDef.name = "Large h'ween box";
											itemDef.spriteScale = 600;
											itemDef.rdc2 = 123451;
											itemDef.itemActions = new String[] {"Open",null, null, null, "Drop"};

											break;
										 case 15533:
												itemDef.name = "Lazy cat helm";
												ItemDefinition cathelm = ItemDefinition.forID(4716);
												itemDef.cloneFrom(cathelm);
												itemDef.modelId = 8404;
												itemDef.primaryMaleModel = 8405;
												itemDef.primaryFemaleModel = 8405;
												itemDef.spriteRoll = 40;
												itemDef.spritePitch = 10;
												itemDef.spriteScale = 1000;
												itemDef.originalModelColors = new int[1];
												itemDef.originalModelColors[0] = 63;
												itemDef.modifiedModelColors = new int[1];
												itemDef.modifiedModelColors[0] = 62;
												itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
											
												break;//arlo
												
											case 15534:
												itemDef.name = "Lazy cat body";
												ItemDefinition catbody = ItemDefinition.forID(13911);
												itemDef.cloneFrom(catbody);
												itemDef.modelId = 8406;
												itemDef.primaryMaleModel = 8407;
												itemDef.primaryFemaleModel = 8407;
										itemDef.spriteTranslateY = -11;
										itemDef.itemActions = new String[5];
										itemDef.itemActions[1] = "Wear";
										itemDef.itemActions[4] = "Drop";
										itemDef.originalModelColors = new int[1];
										itemDef.originalModelColors[0] = 63;
										itemDef.modifiedModelColors = new int[1];
										itemDef.modifiedModelColors[0] = 62;
									
												break;
											
											
											case 15535:
												itemDef.name = "Lazy cat legs";
												ItemDefinition catlegs = ItemDefinition.forID(13917);
												itemDef.cloneFrom(catlegs);
												itemDef.modelId = 8408;
												itemDef.primaryMaleModel = 8409;
												itemDef.primaryFemaleModel = 8409;
												itemDef.spriteTranslateY = -5;
												itemDef.itemActions = new String[5];
												itemDef.itemActions[1] = "Wear";
												itemDef.itemActions[4] = "Drop";
												itemDef.originalModelColors = new int[1];
												itemDef.originalModelColors[0] = 63;
												itemDef.modifiedModelColors = new int[1];
												itemDef.modifiedModelColors[0] = 62;
										
												break;
											
											case 15536:
												itemDef.name = "Lazy cat gloves";
												ItemDefinition catgloves = ItemDefinition.forID(1580);
												itemDef.cloneFrom(catgloves);
												itemDef.modelId = 8411;
												itemDef.primaryMaleModel = 8412;
												itemDef.primaryFemaleModel = 8412;
											
												itemDef.spriteScale = 800;
											
												itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
										
											break;
											case 41942:
												ItemDefinition godwardskey = ItemDefinition.forID(76);
												itemDef.cloneFrom(godwardskey);
												itemDef.rdc2 =254259;
												itemDef.stackable = true;
												break;
											case 50703:
												ItemDefinition rchest = ItemDefinition.forID(6842);
												itemDef.cloneFrom(rchest);
												itemDef.name = "Supply chest";
												itemDef.rdc2 = 2502;
												itemDef.itemActions = new String[] {"Open",null, null, null, "Drop"};

												break;
											case 40594:
											case 13672:
												itemDef.name = "Votemaster hat";
												break;
											case 13673:
												itemDef.name = "Votemaster shirt";
												break;
											case 13674:
												itemDef.name = "Votemaster pants";
												break;
											
											case 15537:
												itemDef.name = "Lazy cat boots";
												ItemDefinition catboots = ItemDefinition.forID(4716);
												itemDef.cloneFrom(catboots);
												itemDef.modelId = 8410;
												itemDef.primaryMaleModel = 8410;
												itemDef.primaryFemaleModel = 8410;
												itemDef.spriteTranslateY = 0;
												itemDef.spriteRoll = 300;
												itemDef.spriteScale = 800;
												itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
										//	itemDef.oldschool = true;
												
											break;
											case 10356:
												ItemDefinition lazyscarf = ItemDefinition.forID(4716);
												itemDef.cloneFrom(lazyscarf);
												itemDef.modelId = 70959;
												itemDef.spriteScale = 3000;
												itemDef.primaryMaleModel = 70960;
												itemDef.primaryFemaleModel = 70960;
												itemDef.name = "Lazy cat scarf";
												itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
											//	itemDef.oldschool = true;
												itemDef.rdc2 = 284822541;
												//itemDef.osrs = true;
												break;
											case 18027:
												itemDef.name = "Moon helm";
												ItemDefinition moonhelm = ItemDefinition.forID(4716);
												itemDef.cloneFrom(moonhelm);
												itemDef.modelId = 8422;
												itemDef.primaryMaleModel = 8423;
												itemDef.primaryFemaleModel = 8423;
												itemDef.spriteRoll = 40;
												itemDef.spritePitch = 10;
												itemDef.spriteScale = 1000;
												itemDef.originalModelColors = new int[1];
												itemDef.originalModelColors[0] = 63;
												itemDef.modifiedModelColors = new int[1];
												itemDef.modifiedModelColors[0] = 62;
												itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
												itemDef.oldschool = false;
												itemDef.stackable = false;
												break;//arlo
												
											case 18028:
												itemDef.name = "Moon body";
												ItemDefinition moonbody = ItemDefinition.forID(13911);
												itemDef.cloneFrom(moonbody);
												itemDef.modelId = 8424;
												itemDef.primaryMaleModel = 8425;
												itemDef.primaryFemaleModel = 8425;
										itemDef.spriteTranslateY = -11;
										itemDef.itemActions = new String[5];
										itemDef.itemActions[1] = "Wear";
										itemDef.itemActions[4] = "Drop";
										itemDef.originalModelColors = new int[1];
										itemDef.originalModelColors[0] = 63;
										itemDef.modifiedModelColors = new int[1];
										itemDef.modifiedModelColors[0] = 62;
										itemDef.oldschool = false;
										itemDef.stackable = false;
												break;
											
											
											case 18029:
												itemDef.name = "Moon legs";
												ItemDefinition moonlegs = ItemDefinition.forID(13917);
												itemDef.cloneFrom(moonlegs);
												itemDef.modelId = 8426;
												itemDef.primaryMaleModel = 8427;
												itemDef.primaryFemaleModel = 8427;
												itemDef.spriteTranslateY = -5;
												itemDef.itemActions = new String[5];
												itemDef.itemActions[1] = "Wear";
												itemDef.itemActions[4] = "Drop";
												itemDef.originalModelColors = new int[1];
												itemDef.originalModelColors[0] = 63;
												itemDef.modifiedModelColors = new int[1];
												itemDef.modifiedModelColors[0] = 62;
												itemDef.oldschool = false;
												itemDef.stackable = false;
												break;
											
											case 18030:
												itemDef.name = "Moon gloves";
												ItemDefinition moongloves = ItemDefinition.forID(1580);
												itemDef.cloneFrom(moongloves);
												itemDef.modelId = 8428;
												itemDef.primaryMaleModel = 8429;
												itemDef.primaryFemaleModel = 8429;
											
												itemDef.spriteScale = 800;
											
												itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
												itemDef.oldschool = false;
												itemDef.stackable = false;
											break;
											case 18031:
												itemDef.name = "Moon boots";
												ItemDefinition moonboot = ItemDefinition.forID(4716);
												itemDef.cloneFrom(moonboot);
												itemDef.modelId = 8430;
												itemDef.primaryMaleModel = 8430;
												itemDef.primaryFemaleModel = 8430;
												itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
												itemDef.oldschool = false;
												itemDef.stackable = false;
												
											break;
											 case 15538:
													itemDef.name = "Unknown Thief helm";
													ItemDefinition unhelm = ItemDefinition.forID(4716);
													itemDef.cloneFrom(unhelm);
													itemDef.modelId = 8413;
													itemDef.primaryMaleModel = 8414;
													itemDef.primaryFemaleModel = 8414;
													itemDef.spriteRoll = 40;
													itemDef.spritePitch = 10;
													itemDef.spriteScale = 800;
													itemDef.originalModelColors = new int[1];
													itemDef.originalModelColors[0] = 63;
													itemDef.modifiedModelColors = new int[1];
													itemDef.modifiedModelColors[0] = 62;
													itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
			
			//	itemDef.oldschool = true;
													itemDef.rdc2 = 1841111;
													break;//arlo
													
												case 15539:
													itemDef.name = "Unknown Thief body";
													ItemDefinition unbody = ItemDefinition.forID(13911);
													itemDef.cloneFrom(unbody);
													itemDef.modelId = 8415;
													itemDef.primaryMaleModel = 8416;
													itemDef.primaryFemaleModel = 8416;
											itemDef.spriteTranslateY = -11;
											itemDef.itemActions = new String[5];
											itemDef.itemActions[1] = "Wear";
											itemDef.itemActions[4] = "Drop";
											itemDef.originalModelColors = new int[1];
											itemDef.originalModelColors[0] = 63;
											itemDef.modifiedModelColors = new int[1];
											itemDef.modifiedModelColors[0] = 62;
											itemDef.rdc2 = 7444411;
										//	itemDef.oldschool = true;
													break;
												
												
												case 15540:
													itemDef.name = "Unknown Thief legs";
													ItemDefinition unlegs = ItemDefinition.forID(13917);
													itemDef.cloneFrom(unlegs);
													itemDef.modelId = 8417;
													itemDef.primaryMaleModel = 8418;
													itemDef.primaryFemaleModel = 8418;
													itemDef.spriteTranslateY = -5;
													itemDef.itemActions = new String[5];
													itemDef.itemActions[1] = "Wear";
													itemDef.itemActions[4] = "Drop";
													itemDef.originalModelColors = new int[1];
													itemDef.originalModelColors[0] = 63;
													itemDef.modifiedModelColors = new int[1];
													itemDef.modifiedModelColors[0] = 62;
												//	itemDef.oldschool = true;+
													itemDef.rdc2 = 7444411;
													break;
												case 15562:
													itemDef.modelId = 130212;
													itemDef.spriteScale = 4000;
													break;
												case 15541:
													itemDef.name = "Unknown Thief gloves";
													ItemDefinition ungloves = ItemDefinition.forID(1850);
													itemDef.cloneFrom(ungloves);
													itemDef.modelId = 8419;
													itemDef.primaryMaleModel = 8420;
													itemDef.primaryFemaleModel = 8420;
												//	itemDef.spriteTranslateY = 0;
													//itemDef.spriteTranslateX = 25;
													itemDef.spriteScale = 800;
													itemDef.rdc2 = 1841111;
													itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
												//	itemDef.oldschool = true;
												break;
												case 15542:
													itemDef.name = "Unknown Thief boots";
													ItemDefinition unboots = ItemDefinition.forID(4716);
													itemDef.cloneFrom(unboots);
													itemDef.modelId = 8421;
													itemDef.primaryMaleModel = 8421;
													itemDef.rdc2 = 1741111;
													itemDef.primaryFemaleModel = 8421;
													itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
												//	itemDef.oldschool = true;
												break;
												 case 3063:
														itemDef.name = "Jack jack helm";
														ItemDefinition jacjack2 = ItemDefinition.forID(4716);
														itemDef.cloneFrom(jacjack2);
														itemDef.modelId = 12644;
														itemDef.primaryMaleModel = 12645;
														itemDef.primaryFemaleModel = 12645;
														itemDef.spriteRoll = 40;
														itemDef.spritePitch = 10;
														itemDef.spriteScale = 1000;
														itemDef.originalModelColors = new int[1];
														itemDef.originalModelColors[0] = 63;
														itemDef.modifiedModelColors = new int[1];
														itemDef.modifiedModelColors[0] = 62;
														itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
													//	itemDef.oldschool = true;
														break;//arlo
														
													case 3064:
														itemDef.name = "Jack jack body";
														ItemDefinition jacjack3 = ItemDefinition.forID(13911);
														itemDef.cloneFrom(jacjack3);
														itemDef.modelId = 12646;
														itemDef.primaryMaleModel = 12647;
														itemDef.primaryFemaleModel = 12647;
												itemDef.spriteTranslateY = -1;
												itemDef.itemActions = new String[5];
												itemDef.itemActions[1] = "Wear";
												itemDef.itemActions[4] = "Drop";
												itemDef.originalModelColors = new int[1];
												itemDef.originalModelColors[0] = 63;
												itemDef.modifiedModelColors = new int[1];
												itemDef.modifiedModelColors[0] = 62;
											//	itemDef.oldschool = true;
														break;
													
													
													case 3065:
														itemDef.name = "Jack jack legs";
														ItemDefinition jacjack4 = ItemDefinition.forID(13917);
														itemDef.cloneFrom(jacjack4);
														itemDef.modelId = 12648;
														itemDef.primaryMaleModel = 12649;
														itemDef.primaryFemaleModel = 12649;
														itemDef.spriteTranslateY = -5;
														itemDef.itemActions = new String[5];
														itemDef.itemActions[1] = "Wear";
														itemDef.itemActions[4] = "Drop";
														itemDef.originalModelColors = new int[1];
														itemDef.originalModelColors[0] = 63;
														itemDef.modifiedModelColors = new int[1];
														itemDef.modifiedModelColors[0] = 62;
													//	itemDef.oldschool = true;
														break;
													
												
													case 3066:
														itemDef.name = "Jack jack boots";
														ItemDefinition jacjack5 = ItemDefinition.forID(4716);
														itemDef.cloneFrom(jacjack5);
														itemDef.modelId = 12650;
														itemDef.primaryMaleModel = 12651;
														itemDef.primaryFemaleModel = 12651;
														itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
													//	itemDef.oldschool = true;
													break;
													 case 3067:
															itemDef.name = "Bork helmet (s)";
															ItemDefinition mewhelm = ItemDefinition.forID(4716);
															itemDef.cloneFrom(mewhelm);
															itemDef.modelId = 12655;
															itemDef.primaryMaleModel = 12656;
															itemDef.primaryFemaleModel = 12656;
															itemDef.spriteScale = 826;
															itemDef.spriteRoll = 130;
															itemDef.spritePitch = 78;
														itemDef.spriteYaw = 0;
														itemDef.spriteTranslateX = 0;
														itemDef.spriteTranslateY = 0;
															itemDef.originalModelColors = new int[1];
															itemDef.originalModelColors[0] = 63;
															itemDef.modifiedModelColors = new int[1];
															itemDef.modifiedModelColors[0] = 62;
															itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
													//		itemDef.oldschool = true;
														itemDef.rdc2 = 14225;
															break;//arlo
															
														case 3068:
															itemDef.name = "Dark shadow mewtwo body";
															ItemDefinition custombody21 = ItemDefinition.forID(13911);
															itemDef.cloneFrom(custombody21);
															itemDef.modelId = 12657;
															itemDef.primaryMaleModel = 12658;
															itemDef.primaryFemaleModel = 12658;
													itemDef.spriteScale = 1522;
													itemDef.spriteRoll = 43;
													itemDef.spritePitch = 391;
												itemDef.spriteYaw = 0;
												itemDef.spriteTranslateX = 0;
												itemDef.spriteTranslateY = 0;
													itemDef.itemActions = new String[5];
													itemDef.itemActions[1] = "Wear";
													itemDef.itemActions[4] = "Drop";
													itemDef.originalModelColors = new int[1];
													itemDef.originalModelColors[0] = 63;
													itemDef.modifiedModelColors = new int[1];
													itemDef.modifiedModelColors[0] = 62;
													itemDef.rdc2 = 14225;
												//	itemDef.oldschool = true;
												//	itemDef.rdc2 = 236554265;
														break;
														
														
														case 3069:
															itemDef.name = "Dark shadow mewtwo legs";
															ItemDefinition customlegs21 = ItemDefinition.forID(13917);
															itemDef.cloneFrom(customlegs21);
															itemDef.modelId = 12659;
															itemDef.primaryMaleModel = 12660;
															itemDef.primaryFemaleModel = 12660;
															itemDef.spriteScale = 2113;
															itemDef.spriteRoll = 9;
															itemDef.spritePitch = 583;
														itemDef.spriteYaw = 0;
														itemDef.spriteTranslateX = 0;
														itemDef.spriteTranslateY = 0;
															itemDef.itemActions = new String[5];
															itemDef.itemActions[1] = "Wear";
															itemDef.itemActions[4] = "Drop";
															itemDef.originalModelColors = new int[1];
															itemDef.originalModelColors[0] = 63;
															itemDef.modifiedModelColors = new int[1];
															itemDef.modifiedModelColors[0] = 62;
															itemDef.rdc2 = 14225;
													//		itemDef.oldschool = true;
													//		itemDef.rdc2 = 236554265;
															break;
														
														case 3070:
															itemDef.name = "Bork gloves (s)";
															ItemDefinition customgloves21 = ItemDefinition.forID(1580);
															itemDef.cloneFrom(customgloves21);
															itemDef.modelId = 12661;
															itemDef.primaryMaleModel = 12662;
															itemDef.primaryFemaleModel = 12662;
															itemDef.spriteScale = 930;
															itemDef.spriteRoll = 436;
															itemDef.spritePitch = 320;
														itemDef.spriteYaw = 0;
														itemDef.spriteTranslateX = 0;
														itemDef.spriteTranslateY = 0;
													//	itemDef.rdc2 = 236554265;
														itemDef.rdc2 = 14225;
															itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
													//		itemDef.oldschool = true;
														break;
														case 3071:
															itemDef.name = "Bork boots (s)";
															ItemDefinition customboots21 = ItemDefinition.forID(4716);
															itemDef.cloneFrom(customboots21);
															
															itemDef.modelId = 12663;
															itemDef.primaryMaleModel = 12664;
															itemDef.primaryFemaleModel = 12664;
															itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
													//		itemDef.oldschool = true;
															itemDef.spriteScale = 791;
															itemDef.spriteRoll = 1209;
															itemDef.rdc2 = 14225;
															itemDef.spritePitch = 1348;
														itemDef.spriteYaw = 0;
														itemDef.spriteTranslateX = 0;
														itemDef.spriteTranslateY = 0;
													//	itemDef.rdc2 = 236554265;
														break;
														 case 2042:
																itemDef.name = "Hellkid helm";
																ItemDefinition hellhelm = ItemDefinition.forID(4716);
																itemDef.cloneFrom(hellhelm);
																itemDef.modelId = 12676;
																itemDef.primaryMaleModel = 12677;
																itemDef.primaryFemaleModel = 12677;
															itemDef.spriteScale = 948;
															//	itemDef.spriteRoll = 252;
															//	itemDef.spritePitch = 162;
															//	itemDef.spriteYaw = 0;
														//	itemDef.spriteTranslateX =148;
														//	itemDef.spriteTranslateY = 9;
																itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
															itemDef.rdc2 = 36242;
																break;//arlo
																
															case 2044:
																itemDef.name = "Hellkid body";
																ItemDefinition hellbody = ItemDefinition.forID(13911);
																itemDef.cloneFrom(hellbody);
																itemDef.modelId = 12678;
																itemDef.primaryMaleModel = 12679;
																itemDef.primaryFemaleModel = 12679;
														itemDef.spriteTranslateY = -11;
														itemDef.itemActions = new String[5];
														itemDef.itemActions[1] = "Wear";
														itemDef.itemActions[4] = "Drop";
														itemDef.originalModelColors = new int[1];
														itemDef.originalModelColors[0] = 63;
														itemDef.modifiedModelColors = new int[1];
														itemDef.modifiedModelColors[0] = 62;
														itemDef.rdc2 = 36242;
																break;
															
															
															case 2046:
																itemDef.name = "Hellkid legs";
																ItemDefinition helllegs = ItemDefinition.forID(13917);
																itemDef.cloneFrom(helllegs);
																itemDef.modelId = 12680;
																itemDef.primaryMaleModel = 12681;
																itemDef.primaryFemaleModel = 12681;
																itemDef.spriteTranslateY = -5;
																itemDef.itemActions = new String[5];
																itemDef.itemActions[1] = "Wear";
																itemDef.itemActions[4] = "Drop";
																itemDef.originalModelColors = new int[1];
																itemDef.originalModelColors[0] = 63;
																itemDef.modifiedModelColors = new int[1];
																itemDef.modifiedModelColors[0] = 62;
																itemDef.rdc2 = 36242;
																break;
															
															case 2048:
																itemDef.name = "Hellkid gloves";
																ItemDefinition hellgloves = ItemDefinition.forID(1580);
																itemDef.cloneFrom(hellgloves);
																itemDef.modelId = 12682;
																itemDef.primaryMaleModel = 12683;
																itemDef.primaryFemaleModel = 12683;
															
																itemDef.spriteScale = 800;
															
																itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
																itemDef.rdc2 = 36242;
															break;
															case 2050:
																itemDef.name = "Hellkid boots";
																ItemDefinition hellboots = ItemDefinition.forID(4716);
																itemDef.cloneFrom(hellboots);
																itemDef.modelId = 12684;
																itemDef.primaryMaleModel = 12685;
																itemDef.primaryFemaleModel = 12685;
																itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
														//	itemDef.oldschool = true;
																itemDef.rdc2 = 36242;
															break;
															case 2052:
																itemDef.name = "Hellkid sword";
															ItemDefinition hellstaff = ItemDefinition.forID(1379);
															itemDef.cloneFrom(hellstaff);
															itemDef.modelId = 12686;
															itemDef.primaryMaleModel = 12687;
															itemDef.primaryFemaleModel = 12687;
															itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
													//
															itemDef.rdc2 = 36242;
															break;
															case 2054:
																itemDef.name = "Hellkid wings";
															ItemDefinition hellwings = ItemDefinition.forID(1007);
															itemDef.cloneFrom(hellwings);
															itemDef.modelId = 12688;
															itemDef.primaryMaleModel = 12689;
															itemDef.primaryFemaleModel = 12689;
															itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
													//
															itemDef.rdc2 = 36242;
															break;
															case 2056:
																itemDef.name = "Hellkid amulet";
															ItemDefinition hellamulet = ItemDefinition.forID(295);
															itemDef.cloneFrom(hellamulet);
															itemDef.modelId = 12690;
															itemDef.primaryMaleModel = 12691;
															itemDef.primaryFemaleModel = 12691;
															itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
													//
															itemDef.rdc2 = 36242;
															break;
															
															 case 2058:
																	itemDef.name = "Obby helm";
																	ItemDefinition Obbyset1 = ItemDefinition.forID(4716);
																	itemDef.cloneFrom(Obbyset1);
																	itemDef.modelId = 12692;
																	itemDef.primaryMaleModel = 12693;
																	itemDef.primaryFemaleModel = 12693;
																	itemDef.spriteRoll = 40;
																	itemDef.spritePitch = 10;
																	itemDef.spriteScale = 1000;
																itemDef.rdc2 = 24223;
																	itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
																	break;//arlo
																case 2060:
																	itemDef.name = "Obby body";
																	ItemDefinition Obbyset2 = ItemDefinition.forID(13911);
																	itemDef.cloneFrom(Obbyset2);
																	itemDef.modelId = 12694;
																	itemDef.primaryMaleModel = 12695;
																	itemDef.primaryFemaleModel = 12695;
															itemDef.spriteTranslateY = -11;
															itemDef.itemActions = new String[5];
															itemDef.itemActions[1] = "Wear";
															itemDef.itemActions[4] = "Drop";
															itemDef.rdc2 = 24223;
															itemDef.oldschool = false;
																	break;
																
																
																case 2062:
																	itemDef.name = "Obby legs";
																	ItemDefinition Obbyset3 = ItemDefinition.forID(13917);
																	itemDef.cloneFrom(Obbyset3);
																	itemDef.modelId = 12696;
																	itemDef.primaryMaleModel = 12697;
																	itemDef.primaryFemaleModel = 12697;
																	itemDef.spriteTranslateY = -5;
																	itemDef.itemActions = new String[5];
																	itemDef.itemActions[1] = "Wear";
																	itemDef.itemActions[4] = "Drop";
																	itemDef.rdc2 = 24223;
																	break;
																
																case 2064:
																	itemDef.name = "Obby gloves";
																	ItemDefinition Obbyset4 = ItemDefinition.forID(4716);
																	itemDef.cloneFrom(Obbyset4);
																	itemDef.modelId = 12698;
																	itemDef.primaryMaleModel = 12699;
																	itemDef.primaryFemaleModel = 12699;
																	itemDef.spriteTranslateY = 0;
																	itemDef.spriteTranslateX = 25;
																	itemDef.spriteScale =500;
																
																
																	itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
																break;
																case 2066:
																	itemDef.name = "Obby boots";
																	ItemDefinition Obbyset5 = ItemDefinition.forID(4716);
																	itemDef.cloneFrom(Obbyset5);
																	itemDef.modelId = 12700;
																	itemDef.primaryMaleModel = 12700;
																	itemDef.primaryFemaleModel = 12700;
																	
																	itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
																break;
																case 2068:
																	itemDef.name = "Obby crossbow";
																	ItemDefinition Obbyset6 = ItemDefinition.forID(767);
																	itemDef.cloneFrom(Obbyset6);
																	itemDef.modelId = 12701;
																	itemDef.primaryMaleModel = 12702;
																	itemDef.primaryFemaleModel = 12702;
																	itemDef.spriteScale = 3000;
																
																	
																	itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
																//	itemDef.oldschool = true;
																	//itemDef.osrs = true;
																	break;
																 case 2070:
																		itemDef.name = "Bork's full helm";
																		ItemDefinition Dino1 = ItemDefinition.forID(4716);
																		itemDef.cloneFrom(Dino1);
																		itemDef.modelId = 12703;
																		itemDef.primaryMaleModel = 12704;
																		itemDef.primaryFemaleModel = 12704;
																		itemDef.spriteRoll = 40;
																		itemDef.spritePitch = 10;
																		itemDef.spriteScale = 1000;
																		itemDef.originalModelColors = new int[1];
																		itemDef.originalModelColors[0] = 117;
																		itemDef.modifiedModelColors = new int[1];
																		itemDef.modifiedModelColors[0] = 80;
																		itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
																		break;//arlo
																	case 2072:
																		itemDef.name = "Bork's platebody";
																		ItemDefinition Dino2 = ItemDefinition.forID(13911);
																		itemDef.cloneFrom(Dino2);
																		itemDef.modelId = 12705;
																		itemDef.primaryMaleModel = 12706;
																		itemDef.primaryFemaleModel = 12706;
																itemDef.spriteTranslateY = -11;
																itemDef.itemActions = new String[5];
																itemDef.itemActions[1] = "Wear";
																itemDef.itemActions[4] = "Drop";
																itemDef.originalModelColors = new int[1];
																itemDef.originalModelColors[0] = 117;
																itemDef.modifiedModelColors = new int[1];
																itemDef.modifiedModelColors[0] = 80;
																itemDef.oldschool = false;
																		break;
																	
																	
																	case 2074:
																		itemDef.name = "Bork's platelegs";
																		ItemDefinition Dino3 = ItemDefinition.forID(13917);
																		itemDef.cloneFrom(Dino3);
																		itemDef.modelId = 12707;
																		itemDef.primaryMaleModel = 12708;
																		itemDef.primaryFemaleModel = 12708;
																		itemDef.spriteTranslateY = -5;
																		itemDef.itemActions = new String[5];
																		itemDef.itemActions[1] = "Wear";
																		itemDef.itemActions[4] = "Drop";
																		itemDef.originalModelColors = new int[1];
																		itemDef.originalModelColors[0] = 117;
																		itemDef.modifiedModelColors = new int[1];
																		itemDef.modifiedModelColors[0] = 80;
																		break;
																	
																	case 2076:
																		itemDef.name = "Obby gloves";
																		ItemDefinition Dino4 = ItemDefinition.forID(4716);
																		itemDef.cloneFrom(Dino4);
																		itemDef.modelId = 12709;
																		itemDef.primaryMaleModel = 12710;
																		itemDef.primaryFemaleModel = 12710;
																		itemDef.spriteTranslateY = 0;
																		itemDef.spriteTranslateX = 25;
																		itemDef.spriteScale =500;
																	
																	
																		itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
																	break;
																	case 2078:
																		itemDef.name = "Obby boots";
																		ItemDefinition Dino5 = ItemDefinition.forID(4716);
																		itemDef.cloneFrom(Dino5);
																		itemDef.modelId = 12711;
																		itemDef.primaryMaleModel = 12711;
																		itemDef.primaryFemaleModel = 12711;
																		
																		itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
																	break;
																	case 2080:
																		itemDef.name = "Chaos Elemental helmet";
																		ItemDefinition Weredragonhelm = ItemDefinition.forID(15497);
																		itemDef.cloneFrom(Weredragonhelm);
																		itemDef.modelId = 12712;
																		itemDef.primaryMaleModel = 12713;
																		itemDef.primaryFemaleModel = 12713;
																		itemDef.rdc2 = 9845540;
																		itemDef.spriteScale = 700;
																		itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
																		break;
																	case 2082:
																		itemDef.name = "Chaos Elemental body";
																		ItemDefinition Weredragonbody = ItemDefinition.forID(1129);
																		itemDef.cloneFrom(Weredragonbody);
																		itemDef.modelId = 12714;
																		itemDef.primaryMaleModel = 12715;
																		itemDef.primaryFemaleModel = 12715;
																		itemDef.spriteScale = 1200;
																		itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
																		itemDef.rdc2 = 9845540;
																		break;
																	case 2084:
																		itemDef.name = "Chaos Elemental legs";
																		ItemDefinition Weredragonlegs = ItemDefinition.forID(34722);
																		itemDef.cloneFrom(Weredragonlegs);
																		itemDef.modelId = 12716;
																		itemDef.primaryMaleModel = 12717;
																		itemDef.primaryFemaleModel = 12717;
																		itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
																		itemDef.rdc2 = 9845540;
																		break;
																	case 2086:
																		itemDef.name = "Chaos Elemental gloves";
																		ItemDefinition Weredragonglove = ItemDefinition.forID(50712);
																		itemDef.cloneFrom(Weredragonglove);
																		itemDef.modelId = 12718;
																		itemDef.primaryMaleModel = 12719;
																		itemDef.primaryFemaleModel = 12719;
																		itemDef.rdc2 = 9845540;
																		itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
																		break;
																	case 2088:
																		itemDef.name = "Chaos Elemental boots";
																		ItemDefinition weredragonboots = ItemDefinition.forID(50710);
																		itemDef.cloneFrom(weredragonboots);
																		itemDef.modelId = 12720;
																		itemDef.primaryMaleModel = 12720;
																		itemDef.primaryFemaleModel = 12720;
																		itemDef.rdc2 = 9845540;
																		itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
																		break;
																	
																	case 2090:
																		itemDef.name = "Chaos Elemental cape";
																		ItemDefinition weredragoncape = ItemDefinition.forID(43280);
																		itemDef.cloneFrom(weredragoncape);
																		itemDef.modelId = 12721;
																		itemDef.primaryMaleModel = 12722;
																		itemDef.primaryFemaleModel = 12722;
																		itemDef.spriteTranslateY = 10;
																		itemDef.rdc2 = 9845540;
																	
																		itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
																		break;
																
																	case 2094:
																		itemDef.name = "Kalphite Q. sword";
																		ItemDefinition weredragonsword = ItemDefinition.forID(4587);
																		itemDef.cloneFrom(weredragonsword);
																		itemDef.modelId = 12725;
																		itemDef.primaryMaleModel = 12726;
																		itemDef.primaryFemaleModel = 12726;
																	itemDef.rdc2 = 9845540;
																		itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
																		break;
																	
																	case 37960:
																		itemDef.name = "PVP event box";
																		itemDef.rdc2 = 2642;
																		itemDef.spriteRoll = 140;
																		itemDef.itemActions = new String[] {"Open",null, null, null, "Drop"};

																		break;
																	case 2096:
																		itemDef.name = "Chaos Elemental bow";
																		ItemDefinition weredragonstaff = ItemDefinition.forID(861);
																		itemDef.cloneFrom(weredragonstaff);
																		itemDef.modelId = 12727;
																		itemDef.primaryMaleModel = 12728;
																		itemDef.primaryFemaleModel = 12728;
																		itemDef.spriteScale = 2000;
																		itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
																		itemDef.rdc2 = 9845540;
																		break;
																	case 2098:
																		itemDef.name = "Kalphite Q. staff";
																		ItemDefinition Weredragonbow = ItemDefinition.forID(7465);
																		itemDef.cloneFrom(Weredragonbow);
																		itemDef.modelId = 12729;
																		itemDef.primaryMaleModel = 12730;
																		itemDef.primaryFemaleModel = 12730;
																		itemDef.spriteScale = 2600;
																		itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
																		itemDef.rdc2 = 9845540;
																		break;
																	case 2403:
																		itemDef.name = "Sharpshooter aura";
																		itemDef.spriteId = 52502;
																		itemDef.itemActions = new String[] {null, "Wear", null, null, "Destroy"};
																		break;
																	case 2404:
																		itemDef.name = "Berzerker aura";
																		itemDef.spriteId = 52503;
																		itemDef.itemActions = new String[] {null, "Wear", null, null, "Destroy"};
																		break;
																	case 2405:
																		itemDef.name = "Runic aura";
																		itemDef.spriteId = 52504;
																		itemDef.itemActions = new String[] {null, "Wear", null, null, "Destroy"};
																		break;
																	case 2406:
																		itemDef.name = "Greater sharpshooter aura";
																		itemDef.spriteId = 52505;
																		itemDef.itemActions = new String[] {null, "Wear", null, null, "Destroy"};
																		break;
																	case 2407:
																		itemDef.name = "Master sharpshooter aura";
																		itemDef.spriteId = 52506;
																		itemDef.itemActions = new String[] {null, "Wear", null, null, "Destroy"};
																		break;
																	case 2408:
																		itemDef.name = "Supreme sharpshooter aura";
																		itemDef.spriteId = 52507;
																		itemDef.itemActions = new String[] {null, "Wear", null, null, "Destroy"};
																		break;
																	case 2409:
																		itemDef.name = "Dedicated sharpshooter aura";
																		itemDef.spriteId = 52508;
																		itemDef.itemActions = new String[] {null, "Wear", null, null, "Destroy"};
																		break;
																	case 2410:
																		itemDef.name = "Prestige sharpshooter aura";
																		itemDef.spriteId = 52518;
																		itemDef.itemActions = new String[] {null, "Wear", null, null, "Destroy"};
																		break;
																	case 2419:
																		itemDef.name = "Greater berzerker aura";
																		itemDef.spriteId = 52509;
																		itemDef.itemActions = new String[] {null, "Wear", null, null, "Destroy"};
																		break;
																	case 2203:
																		itemDef.name = "Master berzerker aura";
																		itemDef.spriteId = 52510;
																		itemDef.itemActions = new String[] {null, "Wear", null, null, "Destroy"};
																		break;
																	case 2420:
																		itemDef.name = "Supreme berzerker aura";
																		itemDef.spriteId = 52511;
																		itemDef.itemActions = new String[] {null, "Wear", null, null, "Destroy"};
																		break;
																	case 2418:
																		itemDef.name = "Dedicated berzerker aura";
																		itemDef.spriteId = 52512;
																		itemDef.itemActions = new String[] {null, "Wear", null, null, "Destroy"};
																		break;
																	case 2202:
																		itemDef.name = "Prestige berzerker aura";
																		itemDef.spriteId = 52519;
																		itemDef.itemActions = new String[] {null, "Wear", null, null, "Destroy"};
																		break;
																	case 2480:
																		itemDef.name = "Greater runic aura";
																		itemDef.spriteId = 52513;
																		itemDef.itemActions = new String[] {null, "Wear", null, null, "Destroy"};
																		break;
																	case 2197:
																		itemDef.name = "Master runic aura";
																		itemDef.spriteId = 52514;
																		itemDef.itemActions = new String[] {null, "Wear", null, null, "Destroy"};
																		break;
																	case 2199:
																		itemDef.name = "Supreme runic aura";
																		itemDef.spriteId = 52516;
																		itemDef.itemActions = new String[] {null, "Wear", null, null, "Destroy"};
																		break;
																	case 2411:
																		itemDef.name = "Dedicated runic aura";
																		itemDef.spriteId = 52517;
																		itemDef.itemActions = new String[] {null, "Wear", null, null, "Destroy"};
																		break;
																	case 2207:
																		itemDef.name = "Prestige runic aura";
																		itemDef.spriteId = 52520;
																		itemDef.itemActions = new String[] {null, "Wear", null, null, "Destroy"};
																		break;
																	case 2179:
																		itemDef.name = "Overload aura";
																		itemDef.spriteId = 52521;
																		itemDef.itemActions = new String[] {null, "Wear", null, null, "Destroy"};
																		break;
																	case 2181:
																		itemDef.name = "Greater overload aura";
																		itemDef.spriteId = 52522;
																		itemDef.itemActions = new String[] {null, "Wear", null, null, "Destroy"};
																		break;
																	case 2183:
																		itemDef.name = "Master overload aura";
																		itemDef.spriteId = 52523;
																		itemDef.itemActions = new String[] {null, "Wear", null, null, "Destroy"};
																		break;
																	case 2185:
																		itemDef.name = "Supreme overload aura";
																		itemDef.spriteId = 52524;
																		itemDef.itemActions = new String[] {null, "Wear", null, null, "Destroy"};
																		break;
																	case 2187:
																		itemDef.name = "Dedicated overload aura";
																		itemDef.spriteId = 52525;
																		itemDef.itemActions = new String[] {null, "Wear", null, null, "Destroy"};
																		break;
																	case 2189:
																		itemDef.name = "Prestige overload aura";
																		itemDef.spriteId = 52526;
																		itemDef.itemActions = new String[] {null, "Wear", null, null, "Destroy"};
																		break;
																	case 2191:
																		itemDef.name = "Prestige illumination aura";
																		itemDef.spriteId = 52527;
																		itemDef.itemActions = new String[] {null, "Wear", null, null, "Destroy"};
																		break;
																	case 41739:
																		itemDef.name = "Small resource box";
																		itemDef.rdc2 = 1198;
																		itemDef.spriteScale = 1200;
																		itemDef.spriteRoll = 190;
																		break;
																	case 31800:
																		itemDef.name = "Resource box";
																		ItemDefinition rboxsmall = ItemDefinition.forID(30405);
																		itemDef.cloneFrom(rboxsmall);
																		itemDef.oldschool = true;
																		itemDef.osrs = true;
																		itemDef.rdc2 = 1581;
																	//	itemDef.spriteScale = 1200;
																	//	itemDef.spriteRoll = 190;
																		
																		itemDef.itemActions = new String[] {"Open",null, null, null, "Drop"};
																		break;
																	case 4083:
																		itemDef.name = "Loyalty sled (cosmetic)";
																		ItemDefinition sledloyalty = ItemDefinition.forID(4084);
																		itemDef.cloneFrom(sledloyalty);
																	
																		itemDef.rdc2 = 2541;
																	
																		break;
																	case 31801:
																		itemDef.name = "Artifact box";
																
																		ItemDefinition rmedsmall = ItemDefinition.forID(30405);
																		itemDef.cloneFrom(rmedsmall);
																		itemDef.oldschool = true;
																		itemDef.osrs = true;
																		itemDef.rdc2 = 124455;
																	//	itemDef.spriteScale = 1200;
																	//	itemDef.spriteRoll = 190;
																		itemDef.itemActions = new String[] {"Open",null, null, null, "Drop"};
																		break;
																	case 31802:
																		itemDef.name = "Wilderness crate";
																		ItemDefinition rlargesmall = ItemDefinition.forID(50703);
																		itemDef.cloneFrom(rlargesmall);
																		itemDef.oldschool = true;
																		itemDef.osrs = true;
																		itemDef.rdc2 = 299939;
																		itemDef.spriteScale = 2200;
																		itemDef.spriteRoll = 190;
																		itemDef.itemActions = new String[] {"Open",null, null, null, "Drop"};
																		break;
																	case 6722:
																		itemDef.name = "Zombie head";
																		itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};

																		break;
																
																	case 9921:
																		ItemDefinition skele1 = ItemDefinition.forID(39921);
																		itemDef.cloneFrom(skele1);
																		itemDef.oldschool = true;
																		itemDef.osrs = true;
																		break;
																	case 9922:
																		ItemDefinition zkele2 = ItemDefinition.forID(39922);
																		itemDef.cloneFrom(zkele2);
																		itemDef.oldschool = true;
																		itemDef.osrs = true;
																		break;
																	case 9923:
																		ItemDefinition zkele3 = ItemDefinition.forID(39923);
																		itemDef.cloneFrom(zkele3);
																		itemDef.oldschool = true;
																		itemDef.osrs = true;
																		break;
																	case 9924:
																		ItemDefinition zkele4 = ItemDefinition.forID(39924);
																		itemDef.cloneFrom(zkele4);
																		itemDef.oldschool = true;
																		itemDef.osrs = true;
																		break;
																	case 2577:
																		ItemDefinition ranerboto = ItemDefinition.forID(32577);
																		itemDef.cloneFrom(ranerboto);
																		itemDef.oldschool = true;
																		itemDef.osrs = true;
																		break;
																	case 10548:
																		ItemDefinition fighthat = ItemDefinition.forID(40548);
																		itemDef.cloneFrom(fighthat);
																		itemDef.oldschool = true;
																		itemDef.osrs = true;
																		break;
																	case 9925:
																		ItemDefinition zkele5 = ItemDefinition.forID(39925);
																		itemDef.cloneFrom(zkele5);
																		itemDef.oldschool = true;
																		itemDef.osrs = true;
																		break;
																	case 5000:
																		itemDef.name = "King zombie head";
																		ItemDefinition rgiantsmall = ItemDefinition.forID(6722);
																		itemDef.cloneFrom(rgiantsmall);
																		itemDef.rdc2 = 963;
																		break;
																	case 31803:
																		itemDef.name = "Upgrade crate";
																		ItemDefinition updatecrate2 = ItemDefinition.forID(50703);
																		itemDef.cloneFrom(updatecrate2);
																		itemDef.oldschool = true;
																		itemDef.osrs = true;
																		itemDef.rdc2 = 9899939;
																		itemDef.spriteScale = 2200;
																		itemDef.spriteRoll = 190;
																		itemDef.itemActions = new String[] {"Open",null, null, null, "Drop"};
																		break;
																	case 41738:
																		itemDef.modelId = 70355;																		itemDef.rdc2 = 8181555;
																		itemDef.spriteScale = 2000;
																		itemDef.oldschool = false;
																		itemDef.osrs = false;
																		itemDef.itemActions = new String[] {"Open",null, null, null, "Drop"};
																		
																		break;
																	
																	
																	
																	
														case 8441:
															itemDef.name = "VETERAN armour set";
															itemDef.spriteId = 10001; // what id is 32x32? let me make one reeal quickyyyy		
															break;
													
														case 8443:
															itemDef.name = "Custom Armour set request";
															itemDef.spriteId = 10006; // what id is 32x32? let me make one reeal quick											
															break;
															
														case 8445:
															itemDef.name = "Custom Weapon request";
															itemDef.spriteId = 10004; // what id is 32x32? let me make one reeal quick
															itemDef.rdc2 = 653;
															break;
														case 4761:
															itemDef.name = "Assaulter icon";
															ItemDefinition atk1 = ItemDefinition.forID(40556);
															itemDef.cloneFrom(atk1);
															itemDef.modifiedModelColors= new int[] {22439,947};
															itemDef.originalModelColors  = new int[] {54871,54871};
														itemDef.osrs = true;
														itemDef.oldschool = true;
															break;
														case 4762:
															itemDef.name = "Acquirer icon";
															ItemDefinition col1 = ItemDefinition.forID(40557);
															itemDef.cloneFrom(col1);
															itemDef.osrs = true;
															itemDef.oldschool = true;
															itemDef.modifiedModelColors= new int[] {22439,11200};
															itemDef.originalModelColors  = new int[] {5074,5074};
															break;
														case 4763:
															itemDef.name = "trustee icon";
															ItemDefinition def1 = ItemDefinition.forID(40558);
															itemDef.cloneFrom(def1);
															itemDef.osrs = true;
															itemDef.oldschool = true;
															itemDef.modifiedModelColors= new int[] {22439,43955};
															itemDef.originalModelColors  = new int[] {44616,44616};
															break;
														case 4764:
															itemDef.name = "Sorcerer icon";
															ItemDefinition heal1 = ItemDefinition.forID(40559);
															itemDef.cloneFrom(heal1);
															itemDef.osrs = true;
															itemDef.oldschool = true;
															itemDef.modifiedModelColors= new int[] {22451,22439};
															itemDef.originalModelColors  = new int[] {36431,36431};
															break;
														case 4765:
															itemDef.name = "Striker icon";
															ItemDefinition atk11 = ItemDefinition.forID(40556);
															itemDef.cloneFrom(atk11);
															itemDef.osrs = true;
															itemDef.oldschool = true;
															itemDef.modifiedModelColors= new int[] {22439,947};
															itemDef.originalModelColors  = new int[] {5119,5119};
															
															break;
														case 4766:
															itemDef.name = "Completist icon";
															ItemDefinition col11 = ItemDefinition.forID(40557);
															itemDef.cloneFrom(col11);
															itemDef.osrs = true;
															itemDef.oldschool = true;
															itemDef.modifiedModelColors= new int[] {22439,11200};
															itemDef.originalModelColors  = new int[] {55423,55423};
															
															break;
														case 4767:
															itemDef.name = "Keeper icon";
															ItemDefinition def11 = ItemDefinition.forID(40558);
															itemDef.cloneFrom(def11);
															itemDef.osrs = true;
															itemDef.oldschool = true;
															itemDef.modifiedModelColors= new int[] {22439,43955};
															itemDef.originalModelColors  = new int[] {0,0};
															
															break;
														case 4768:
															itemDef.name = "Doctor icon";
															ItemDefinition heal11 = ItemDefinition.forID(40559);
															itemDef.cloneFrom(heal11);
															itemDef.osrs = true;
															itemDef.oldschool = true;
															itemDef.modifiedModelColors= new int[] {22451,22439};
															itemDef.originalModelColors  = new int[] {60,60};
															
															break;
														case 4769:
															itemDef.name = "Void icon";
															ItemDefinition atk111 = ItemDefinition.forID(40556);
															itemDef.cloneFrom(atk111);
															itemDef.modifiedModelColors= new int[] {24437,947};
															itemDef.originalModelColors  = new int[] {927,927};
															itemDef.osrs = true;
															itemDef.oldschool = true;
															break;
														case 4770:
															itemDef.name = "Treasure icon";
															ItemDefinition col111 = ItemDefinition.forID(40557);
															itemDef.cloneFrom(col111);
															itemDef.osrs = true;
															itemDef.oldschool = true;
															itemDef.modifiedModelColors= new int[] {22439,11200};
															itemDef.originalModelColors  = new int[] {50,50};
															break;
														case 4771:
															itemDef.name = "Holy icon";
															ItemDefinition def111 = ItemDefinition.forID(40558);
															itemDef.cloneFrom(def111);
															itemDef.osrs = true;
															itemDef.oldschool = true;
															itemDef.modifiedModelColors= new int[] {22439,43955};
															itemDef.originalModelColors  = new int[] {10209,10209};
															
															break;
														case 4772:
															itemDef.name = "shamanist icon";
															ItemDefinition heal111 = ItemDefinition.forID(40559);
															itemDef.cloneFrom(heal111);
															itemDef.osrs = true;
															itemDef.oldschool = true;
															itemDef.modifiedModelColors= new int[] {22451,22439};
															itemDef.originalModelColors  = new int[] {37869,37869};
															
															break;
														case 3089:
															itemDef.name = "<img=5>Regular donator cape";
															itemDef.modelId = 42789;
															itemDef.primaryMaleModel = 42790;
															itemDef.primaryFemaleModel = 42790;
															  itemDef.spriteScale = 2000;
												                itemDef.spritePitch = 500;
												                itemDef.spriteRoll = 0;
																itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
																itemDef.modifiedModelColors  = new int[] {17711,90,46,43,92,91,22437,21580,
																		29795,20909,27748,25701,28719,1050,1059,47,61486,1049,1058,30766};
																itemDef.originalModelColors= new int[] {924,924,924,924,924,924,924,924
																		,80,80,80,80,924,924,50,924,924,924,924,50};

															break;
														
														case 2092:
															itemDef.name = "<img=5>Regular donator wings";
															itemDef.modelId = 100000;	
															itemDef.primaryMaleModel = 100001;
															itemDef.primaryFemaleModel = 100001;
															itemDef.spriteScale = 3000;
															itemDef.spriteRoll = 1035;
															itemDef.spritePitch = 320;
															itemDef.spriteYaw = 0;
															itemDef.spriteTranslateX = 0;
															itemDef.spriteTranslateY = 0;
															itemDef.itemActions = new String[5];
															itemDef.itemActions[1] = "Wear";
															   itemDef.itemActions[3] = "<col=C3C0B2>Swap-form";
															itemDef.itemActions[4] = "Drop";
															itemDef.modifiedModelColors = new int[] {
																    58945,36038,60981,44208,44227,44212,44193,44210,44200,
																    44204,44189,44198,44192,44238,44218,44228,44201,44197,
																    44177,44195,44188,44181,8777,8624,44183,44190,44203,
																    44224,44206,44243,44184,44196,35021,44185,45204,44179,44216
																};

																itemDef.originalModelColors = new int[] {
																    924,100,924,924,924,924,924,924,924,
																    924,924,924,924,924,924,924,924,924,
																    924,924,924,924,924,924,924,924,924,
																    924,924,924,924,924,100,924,924,924,924
																};/*itemDef.name = "<img=5>Regular donator wings";
															itemDef.modelId = 70516;	
															itemDef.primaryMaleModel = 70516;
															itemDef.primaryFemaleModel = 70516;
															itemDef.spriteScale = 3100;
															itemDef.spriteRoll = 150;
															itemDef.spritePitch = 78;
															itemDef.spriteYaw = 0;
															itemDef.spriteTranslateX = -35;
															itemDef.spriteTranslateY = 80;
															itemDef.itemActions = new String[5];
															itemDef.itemActions[1] = "Wear";
															itemDef.itemActions[4] = "Drop";
															itemDef.modifiedModelColors = new int[] {2114,5395,5402,4362};
															itemDef.originalModelColors = new int[] {924,90,100,90};*/
															
															break;
														case 20277:
															itemDef.name = "<img=5>Regular donator bank";
															itemDef.modelId = 100007;	
															itemDef.primaryMaleModel = 100007;
															itemDef.primaryFemaleModel = 100007;
															itemDef.spriteScale = 1500;
															itemDef.spriteRoll = 150;
															itemDef.spritePitch = 78;
															itemDef.spriteYaw = 0;
															itemDef.spriteTranslateX = -35;
															itemDef.spriteTranslateY = 80;
															itemDef.itemActions = new String[5];
															itemDef.itemActions[1] = "Wear";
															
															itemDef.itemActions[4] = "Drop";
															itemDef.modifiedModelColors = new int[] {8493,8644,8451,9164};
															itemDef.originalModelColors = new int[] {924,100,924,90};
															break;
														case 5078:
															itemDef.name = "<img=5>Regular donator wings+";
															itemDef.modelId = 70516;	
															itemDef.primaryMaleModel = 70516;
															itemDef.primaryFemaleModel = 70516;
															itemDef.spriteScale = 3100;
															itemDef.spriteRoll = 150;
															itemDef.spritePitch = 78;
															itemDef.spriteYaw = 0;
															itemDef.spriteTranslateX = -35;
															itemDef.spriteTranslateY = 80;
															itemDef.itemActions = new String[5];
															itemDef.itemActions[1] = "Wear";
															
															itemDef.itemActions[4] = "Drop";
															itemDef.modifiedModelColors = new int[] {2114,5395,5402,4362};
															itemDef.originalModelColors = new int[] {924,90,100,90};
															break;
														case 5090:
															itemDef.name = "<img=6>Super donator wings+";
															itemDef.modelId = 70516;	
															itemDef.primaryMaleModel = 70516;
															itemDef.primaryFemaleModel = 70516;
															itemDef.spriteScale = 3100;
															itemDef.spriteRoll = 150;
															itemDef.spritePitch = 78;
															itemDef.spriteYaw = 0;
															itemDef.spriteTranslateX = -35;
															itemDef.spriteTranslateY = 80;
															itemDef.itemActions = new String[5];
															itemDef.itemActions[1] = "Wear";
															itemDef.itemActions[4] = "Drop";
															itemDef.modifiedModelColors = new int[] {2114,5395,5402,4362};
															itemDef.originalModelColors = new int[] {40645,90,100,90};
															break;
														case 5079:
															
															itemDef.name = "<img=6>Super donator wings";
															itemDef.modelId = 100000;	
															itemDef.primaryMaleModel = 100001;
															itemDef.primaryFemaleModel = 100001;
															itemDef.spriteScale = 3000;
															itemDef.spriteRoll = 1035;
															itemDef.spritePitch = 320;
															itemDef.spriteYaw = 0;
															itemDef.spriteTranslateX = 0;
															itemDef.spriteTranslateY = 0;
															itemDef.itemActions = new String[5];
															itemDef.itemActions[1] = "Wear";
															   itemDef.itemActions[3] = "<col=C3C0B2>Swap-form";
															itemDef.itemActions[4] = "Drop";
															itemDef.modifiedModelColors = new int[] {
																    58945,36038,60981,44208,44227,44212,44193,44210,44200,
																    44204,44189,44198,44192,44238,44218,44228,44201,44197,
																    44177,44195,44188,44181,8777,8624,44183,44190,44203,
																    44224,44206,44243,44184,44196,35021,44185,45204,44179,44216
																};

																itemDef.originalModelColors = new int[] {
																		40645,100,40645,40645,40645,40645,40645,40645,40645,
																    40645,40645,40645,40645,40645,40645,40645,40645,40645,
																    40645,40645,40645,40645,40645,40645,40645,40645,40645,
																    40645,40645,40645,40645,40645,100,40645,40645,40645,40645
																};
															/**/
															break;
														case 5069:
															ItemDefinition dona2 = ItemDefinition.forID(3089);
															itemDef.cloneFrom(dona2);
															itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
															itemDef.name = "<img=6>Super donator cape";
															int sup1 = 40645;
															itemDef.modifiedModelColors  = new int[] {17711,90,46,43,92,91,22437,21580,
																	29795,20909,27748,25701,28719,1050,1059,47,61486,1049,1058,30766};
															itemDef.originalModelColors= new int[] {sup1,sup1,sup1,sup1,sup1,sup1,sup1,sup1
																	,80,80,80,80,924,sup1,50,39751,sup1,sup1,sup1,50};

															break;
														case 5091:
															itemDef.name = "<img=4>Extreme donator wings+";
															int superd = 24351;
															itemDef.modelId = 70516;	
															itemDef.primaryMaleModel = 70516;
															itemDef.primaryFemaleModel = 70516;
															itemDef.spriteScale = 3100;
															itemDef.spriteRoll = 150;
															itemDef.spritePitch = 78;
															itemDef.spriteYaw = 0;
															itemDef.spriteTranslateX = -35;
															itemDef.spriteTranslateY = 80;
															itemDef.itemActions = new String[5];
															itemDef.itemActions[1] = "Wear";
															itemDef.itemActions[4] = "Drop";
															itemDef.modifiedModelColors = new int[] {2114,5395,5402,4362};
															itemDef.originalModelColors = new int[] {24351,90,100,90};
															break;
														case 5080:
															
															itemDef.name = "<img=4>Extreme donator wings";
															itemDef.modelId = 100000;	
															itemDef.primaryMaleModel = 100001;
															itemDef.primaryFemaleModel = 100001;
															itemDef.spriteScale = 3000;
															itemDef.spriteRoll = 1035;
															itemDef.spritePitch = 320;
															itemDef.spriteYaw = 0;
															itemDef.spriteTranslateX = 0;
															itemDef.spriteTranslateY = 0;
															itemDef.itemActions = new String[5];
															itemDef.itemActions[1] = "Wear";
															   itemDef.itemActions[3] = "<col=C3C0B2>Swap-form";
															itemDef.itemActions[4] = "Drop";
															itemDef.modifiedModelColors = new int[] {
																    58945,36038,60981,44208,44227,44212,44193,44210,44200,
																    44204,44189,44198,44192,44238,44218,44228,44201,44197,
																    44177,44195,44188,44181,8777,8624,44183,44190,44203,
																    44224,44206,44243,44184,44196,35021,44185,45204,44179,44216
																};

																itemDef.originalModelColors = new int[] {
																		24351,100,24351,24351,24351,24351,24351,24351,24351,
																    24351,24351,24351,24351,24351,24351,24351,24351,24351,
																    24351,24351,24351,24351,24351,24351,24351,24351,24351,
																    24351,24351,24351,24351,24351,100,24351,24351,24351,24351
																};
															/*int superd = 24351;
															itemDef.modelId = 70516;	
															itemDef.primaryMaleModel = 70516;
															itemDef.primaryFemaleModel = 70516;
															itemDef.spriteScale = 3100;
															itemDef.spriteRoll = 150;
															itemDef.spritePitch = 78;
															itemDef.spriteYaw = 0;
															itemDef.spriteTranslateX = -35;
															itemDef.spriteTranslateY = 80;
															itemDef.itemActions = new String[5];
															itemDef.itemActions[1] = "Wear";
															itemDef.itemActions[4] = "Drop";
															itemDef.modifiedModelColors = new int[] {2114,5395,5402,4362};
															itemDef.originalModelColors = new int[] {24351,90,100,90};*/
															break;
														case 5081:
															ItemDefinition dona21 = ItemDefinition.forID(3089);
															itemDef.cloneFrom(dona21);
															itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
															itemDef.name = "<img=4>Extreme donator cape";
															int superc = 24351;
															itemDef.modifiedModelColors  = new int[] {17711,90,46,43,92,91,22437,21580,
																	29795,20909,27748,25701,28719,1050,1059,47,61486,1049,1058,30766};
															itemDef.originalModelColors= new int[] {superc,superc,superc,superc,superc,superc,superc,superc
																	,80,80,80,80,924,superc,50,39751,superc,superc,superc,50};

															break;
														case 5092:

															itemDef.name = "<img=22>Legendary donator wings+";
															int superd1 = 46768;
															itemDef.modelId = 70516;	
															itemDef.primaryMaleModel = 70516;
															itemDef.primaryFemaleModel = 70516;
															itemDef.spriteScale = 3100;
															itemDef.spriteRoll = 150;
															itemDef.spritePitch = 78;
															itemDef.spriteYaw = 0;
															itemDef.spriteTranslateX = -35;
															itemDef.spriteTranslateY = 80;
															itemDef.itemActions = new String[5];
															itemDef.itemActions[1] = "Wear";
															
															itemDef.itemActions[4] = "Drop";
															itemDef.modifiedModelColors = new int[] {2114,5395,5402,4362};
															itemDef.originalModelColors = new int[] {46768,90,100,90};
															break;
														case 5082:
														
															itemDef.name = "<img=22>Legendary donator wings";
														/*	*/
															itemDef.modelId = 100000;	
															itemDef.primaryMaleModel = 100001;
															itemDef.primaryFemaleModel = 100001;
															itemDef.spriteScale = 3000;
															itemDef.spriteRoll = 1035;
															itemDef.spritePitch = 320;
															itemDef.spriteYaw = 0;
															itemDef.spriteTranslateX = 0;
															itemDef.spriteTranslateY = 0;
															itemDef.itemActions = new String[5];
															itemDef.itemActions[1] = "Wear";
															   itemDef.itemActions[3] = "<col=C3C0B2>Swap-form";
															itemDef.itemActions[4] = "Drop";
															itemDef.modifiedModelColors = new int[] {
																    58945,36038,60981,44208,44227,44212,44193,44210,44200,
																    44204,44189,44198,44192,44238,44218,44228,44201,44197,
																    44177,44195,44188,44181,8777,8624,44183,44190,44203,
																    44224,44206,44243,44184,44196,35021,44185,45204,44179,44216
																};

																itemDef.originalModelColors = new int[] {
																		46768,100,46768,46768,46768,46768,46768,46768,46768,
																    46768,46768,46768,46768,46768,46768,46768,46768,46768,
																    46768,46768,46768,46768,46768,46768,46768,46768,46768,
																    46768,46768,46768,46768,46768,100,46768,46768,46768,46768
																};
															break;
														case 5083:
															ItemDefinition dona211 = ItemDefinition.forID(3089);
															itemDef.cloneFrom(dona211);
															itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
															itemDef.name = "<img=22>Legendary donator cape";
															int superc1 = 46768;
															itemDef.modifiedModelColors  = new int[] {17711,90,46,43,92,91,22437,21580,
																	29795,20909,27748,25701,28719,1050,1059,47,61486,1049,1058,30766};
															itemDef.originalModelColors= new int[] {superc1,superc1,superc1,superc1,superc1,superc1,superc1,superc1
																	,80,80,80,80,924,superc1,50,39751,superc1,superc1,superc1,50};

															break;
														case 5093:
															itemDef.name = "<img=24>Divine donator wings+";
															int superd11 = 53834;
															itemDef.modelId = 70516;	
															itemDef.primaryMaleModel = 70516;
															itemDef.primaryFemaleModel = 70516;
															itemDef.spriteScale = 3100;
															itemDef.spriteRoll = 150;
															itemDef.spritePitch = 78;
															itemDef.spriteYaw = 0; 	
															itemDef.spriteTranslateX = -35;
															itemDef.spriteTranslateY = 80;
															itemDef.itemActions = new String[5];
															itemDef.itemActions[1] = "Wear";
															itemDef.itemActions[4] = "Drop";
															itemDef.modifiedModelColors = new int[] {2114,5395,5402,4362};
															itemDef.originalModelColors = new int[] {53834,90,100,90};
															break;
														case 5084:
														
															itemDef.name = "<img=24>Divine donator wings";
															/*int superd11 = 53834;
															itemDef.modelId = 70516;	
															itemDef.primaryMaleModel = 70516;
															itemDef.primaryFemaleModel = 70516;
															itemDef.spriteScale = 3100;
															itemDef.spriteRoll = 150;
															itemDef.spritePitch = 78;
															itemDef.spriteYaw = 0;
															itemDef.spriteTranslateX = -35;
															itemDef.spriteTranslateY = 80;
															itemDef.itemActions = new String[5];
															itemDef.itemActions[1] = "Wear";
															itemDef.itemActions[4] = "Drop";
															itemDef.modifiedModelColors = new int[] {2114,5395,5402,4362};
															itemDef.originalModelColors = new int[] {53834,90,100,90};*/
															itemDef.modelId = 100000;	
															itemDef.primaryMaleModel = 100001;
															itemDef.primaryFemaleModel = 100001;
															itemDef.spriteScale = 3000;
															itemDef.spriteRoll = 1035;
															itemDef.spritePitch = 320;
															itemDef.spriteYaw = 0;
															itemDef.spriteTranslateX = 0;
															itemDef.spriteTranslateY = 0;
															itemDef.itemActions = new String[5];
															itemDef.itemActions[1] = "Wear";
															   itemDef.itemActions[3] = "<col=C3C0B2>Swap-form";
															itemDef.itemActions[4] = "Drop";
															itemDef.modifiedModelColors = new int[] {
																    58945,36038,60981,44208,44227,44212,44193,44210,44200,
																    44204,44189,44198,44192,44238,44218,44228,44201,44197,
																    44177,44195,44188,44181,8777,8624,44183,44190,44203,
																    44224,44206,44243,44184,44196,35021,44185,45204,44179,44216
																};

																itemDef.originalModelColors = new int[] {
																		53834,100,53834,53834,53834,53834,53834,53834,53834,
																    53834,53834,53834,53834,53834,53834,53834,53834,53834,
																    53834,53834,53834,53834,53834,53834,53834,53834,53834,
																    53834,53834,53834,53834,53834,100,53834,53834,53834,53834
																};
															
															break;
														case 5085:
															ItemDefinition dona2111 = ItemDefinition.forID(3089);
															itemDef.cloneFrom(dona2111);
															itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
															itemDef.name = "<img=24>Divine donator cape";
															int superc11 = 53834;
															itemDef.modifiedModelColors  = new int[] {17711,90,46,43,92,91,22437,21580,
																	29795,20909,27748,25701,28719,1050,1059,47,61486,1049,1058,30766};
															itemDef.originalModelColors= new int[] {superc11,superc11,superc11,superc11,superc11,superc11,superc11,superc11
																	,80,80,80,80,924,superc11,50,39751,superc11,superc11,superc11,50};

															break;
														case 5094:
															itemDef.name = "<img=23>Immortal donator wings+";
															int superd111 = 4926;
															itemDef.modelId = 70516;	
															itemDef.primaryMaleModel = 70516;
															itemDef.primaryFemaleModel = 70516;
															itemDef.spriteScale = 3100;
															itemDef.spriteRoll = 150;
															itemDef.spritePitch = 78;
															itemDef.spriteYaw = 0;
															itemDef.spriteTranslateX = -35;
															itemDef.spriteTranslateY = 80;
															itemDef.itemActions = new String[5];
															itemDef.itemActions[1] = "Wear";
															itemDef.itemActions[4] = "Drop";
															itemDef.modifiedModelColors = new int[] {2114,5395,5402,4362};
															itemDef.originalModelColors = new int[] {4926,90,100,90};
															break;
														case 5086:
														
															itemDef.name = "<img=23>Immortal donator wings";
															/*int superd111 = 4926;
															itemDef.modelId = 70516;	
															itemDef.primaryMaleModel = 70516;
															itemDef.primaryFemaleModel = 70516;
															itemDef.spriteScale = 3100;
															itemDef.spriteRoll = 150;
															itemDef.spritePitch = 78;
															itemDef.spriteYaw = 0;
															itemDef.spriteTranslateX = -35;
															itemDef.spriteTranslateY = 80;
															itemDef.itemActions = new String[5];
															itemDef.itemActions[1] = "Wear";
															itemDef.itemActions[4] = "Drop";
															itemDef.modifiedModelColors = new int[] {2114,5395,5402,4362};
															itemDef.originalModelColors = new int[] {4926,90,100,90};
															*/
															itemDef.modelId = 100000;	
															itemDef.primaryMaleModel = 100001;
															itemDef.primaryFemaleModel = 100001;
															itemDef.spriteScale = 3000;
															itemDef.spriteRoll = 1035;
															itemDef.spritePitch = 320;
															itemDef.spriteYaw = 0;
															itemDef.spriteTranslateX = 0;
															itemDef.spriteTranslateY = 0;
															itemDef.itemActions = new String[5];
															itemDef.itemActions[1] = "Wear";
															   itemDef.itemActions[3] = "<col=C3C0B2>Swap-form";
															itemDef.itemActions[4] = "Drop";
															itemDef.modifiedModelColors = new int[] {
																    58945,36038,60981,44208,44227,44212,44193,44210,44200,
																    44204,44189,44198,44192,44238,44218,44228,44201,44197,
																    44177,44195,44188,44181,8777,8624,44183,44190,44203,
																    44224,44206,44243,44184,44196,35021,44185,45204,44179,44216
																};

																itemDef.originalModelColors = new int[] {
																		4926,100,4926,4926,4926,4926,4926,4926,4926,
																		4926,4926,4926,4926,4926,4926,4926,4926,4926,
																		4926,4926,4926,4926,4926,4926,4926,4926,4926,
																    4926,4926,4926,4926,4926,100,4926,4926,4926,4926
																};
															break;
														case 5087:
															ItemDefinition dona21111 = ItemDefinition.forID(3089);
															itemDef.cloneFrom(dona21111);
															itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
															itemDef.name = "<img=23>Immortal donator cape";
															int superc111 = 4926;
															itemDef.modifiedModelColors  = new int[] {17711,90,46,43,92,91,22437,21580,
																	29795,20909,27748,25701,28719,1050,1059,47,61486,1049,1058,30766};
															itemDef.originalModelColors= new int[] {superc111,superc111,superc111,superc111,superc111,superc111,superc111,superc111
																	,80,80,80,80,924,superc111,50,39751,superc111,superc111,superc111,50};

															break;
															//
														case 757:
															itemDef.name = "Tutorial pursuit book";
															itemDef.rdc2 = 64572;
															break;	
														case 5095:
															ItemDefinition dona111111 = ItemDefinition.forID(5078);
															itemDef.cloneFrom(dona111111);
															itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
															itemDef.name = "<img=7>Master donator wings+";
														//	int superd1111 = 10183;
															itemDef.modifiedModelColors = new int[] {2114,5395,5402,4362};
															itemDef.originalModelColors = new int[] {10183,90,100,90};
															break;
														case 5088:
															itemDef.name = "<img=7>Master donator wings";
															/*ItemDefinition dona111111 = ItemDefinition.forID(2092);
															itemDef.cloneFrom(dona111111);
															itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
															itemDef.name = "<img=7>Master donator wings";
														//	int superd1111 = 10183;
															itemDef.modifiedModelColors = new int[] {2114,5395,5402,4362};
															itemDef.originalModelColors = new int[] {10183,90,100,90};*/
															itemDef.modelId = 100000;	
															itemDef.primaryMaleModel = 100001;
															itemDef.primaryFemaleModel = 100001;
															itemDef.spriteScale = 3000;
															itemDef.spriteRoll = 1035;
															itemDef.spritePitch = 320;
															itemDef.spriteYaw = 0;
															itemDef.spriteTranslateX = 0;
															itemDef.spriteTranslateY = 0;
															itemDef.itemActions = new String[5];
															itemDef.itemActions[1] = "Wear";
															   itemDef.itemActions[3] = "<col=C3C0B2>Swap-form";
															itemDef.itemActions[4] = "Drop";
															itemDef.modifiedModelColors = new int[] {
																    58945,36038,60981,44208,44227,44212,44193,44210,44200,
																    44204,44189,44198,44192,44238,44218,44228,44201,44197,
																    44177,44195,44188,44181,8777,8624,44183,44190,44203,
																    44224,44206,44243,44184,44196,35021,44185,45204,44179,44216
																};

																itemDef.originalModelColors = new int[] {
																		10183,100,10183,10183,10183,10183,10183,10183,10183,
																		10183,10183,10183,10183,10183,10183,10183,10183,10183,
																		10183,10183,10183,10183,10183,10183,10183,10183,10183,
																		10183,10183,10183,10183,10183,100,10183,10183,10183,10183
																};
															break;
															
														case 5089:
															ItemDefinition dona211111 = ItemDefinition.forID(3089);
															itemDef.cloneFrom(dona211111);
															itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
															itemDef.name = "<img=7>Master donator cape";
															int superc1111 = 10183;
															itemDef.modifiedModelColors  = new int[] {17711,90,46,43,92,91,22437,21580,
																	29795,20909,27748,25701,28719,1050,1059,47,61486,1049,1058,30766};
															itemDef.originalModelColors= new int[] {superc1111,superc1111,superc1111,superc1111,superc1111,superc1111,superc1111,superc1111
																	,80,80,80,80,superc1111,superc1111,50,superc1111,superc1111,superc1111,superc1111,50};

															break;
														//case 18237:
														case 18249:
														case 18261:
														case 18243:
														case 18237:
														case 18241:
														case 18233:
															ItemDefinition relicbos = ItemDefinition.forID(2784);
															itemDef.cloneFrom(relicbos);
															itemDef.itemActions = new String[] {null, "Equip", null, null, "Drop"};

															itemDef.itemActions[2] = "Open";
															itemDef.name = "Relic mystery box";
															itemDef.rdc2 =32551;
															break;
														case 4186:
															ItemDefinition rad10 = ItemDefinition.forID(2784);
															itemDef.cloneFrom(rad10);
															itemDef.modelId = 19040;
															itemDef.name = "Raids: SoF Chest";
														itemDef.spriteScale = 3500;

															break;
														case 4187:
															ItemDefinition rad1 = ItemDefinition.forID(2784);
															itemDef.cloneFrom(rad1);
															itemDef.modelId = 19039;
															itemDef.name = "Raids: ToB Chest";
														itemDef.spriteScale = 3200;

															break;
														case 52097:
															itemDef.rdc3= 35454;
															break;
														case 4188:
															ItemDefinition rad2 = ItemDefinition.forID(2784);
															itemDef.cloneFrom(rad2);
															itemDef.modelId = 19042;

															
															itemDef.name = "Raids: CoX Chest";
														itemDef.spriteScale = 3500;
															break;
														case 4189:
															ItemDefinition rad3 = ItemDefinition.forID(2784);
															itemDef.cloneFrom(rad3);
															itemDef.modelId = 19041;
															itemDef.name = "Raids: DoN Chest";
														itemDef.spriteScale = 3600;

															break;
	}
		return false;

}
}	
