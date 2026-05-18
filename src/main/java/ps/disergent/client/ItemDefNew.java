package ps.disergent.client;



public class ItemDefNew {
	static int t2 = 199;
	public static boolean get(ItemDefinition itemDef) {
		   switch (itemDef.id) {
		 
case 18202:
itemDef.name = "Excavator";
itemDef.spriteId = 16675;
itemDef.stackable = false;
itemDef.itemActions = new String[] {null, "Equip", null, null, "Drop"};
break;
case 299:
	itemDef.itemActions = null;
	break;

	
case 18203:
itemDef.name = "Divine Woodcutter";
itemDef.spriteId = 16676;
itemDef.stackable = false;
itemDef.itemActions = new String[] {null, "Equip", null, null, "Drop"};
break;
case 1555:
	itemDef.groundActions = new String[] {null, null, "Take", null, null};
	itemDef.rdc2 = 28141;
	itemDef.itemActions = new String[] {null, null, "Summon", null, "Drop"};
	break;
case 37959:
	itemDef.name = "Vote event box";
	itemDef.rdc2 = 1234;
	itemDef.spriteRoll = 140;
	itemDef.spriteScale = 2220;
	itemDef.itemActions = new String[] {"Open",null, null, null, "Drop"};

	break;
case 38038:
	ItemDefinition osrs = ItemDefinition.forID(37959);
	itemDef.cloneFrom(osrs);
	itemDef.oldschool = true;
	itemDef.osrs = true;
	itemDef.name = "<col=3aaf32>Vote Mystery box";
	//itemDef.spriteScale = 3000;
	itemDef.spriteScale = 2000;
	itemDef.itemActions = new String[] {"Open", null, null, null, "Drop"};
	
	itemDef.rdc2 = 87777797;
	break;
case 3708:
	itemDef.name = "Charming artifact imp";
	ItemDefinition osrs1 = ItemDefinition.forID(6500);
	itemDef.cloneFrom(osrs1);
	itemDef.rdc2 = 454445;
	break;

case 34073:

	itemDef.name = "<col=d83bc0>Easter Mystery box (2026)";
	
	itemDef.itemActions = new String[] {"Open", null, null, null, "Drop"};
	itemDef.spriteId = 23041;
	break;
case 20200:
	   ItemDefinition knk211 = ItemDefinition.forID(14700);
		itemDef.cloneFrom(knk211);
		itemDef.rdc2= 8484444;
//		itemDef.osrs = true;
		itemDef.name = "<col=1db8dc>5,000 Salvage Points (5K)";
		itemDef.itemActions = new String[] {"Redeem",null, null, null, "Drop"};
		break;
case 18204:
itemDef.name = "Animal Wrangler";
itemDef.spriteId = 16677;
itemDef.stackable = false;
itemDef.itemActions = new String[] {null, "Equip", null, null, "Drop"};
break;

case 18205:
itemDef.name = "Golden Footed";
itemDef.spriteId = 16678;
itemDef.stackable = false;
itemDef.itemActions = new String[] {null, "Equip", null, null, "Drop"};
break;

case 18206:
itemDef.name = "Five Finger Discount";
itemDef.spriteId = 16679;
itemDef.stackable = false;
itemDef.itemActions = new String[] {null, "Equip", null, null, "Drop"};
break;


case 18207:
itemDef.name = "Farming Frenzy";
itemDef.spriteId = 16680;
itemDef.stackable = false;
itemDef.itemActions = new String[] {null, "Equip", null, null, "Drop"};
break;

case 18208:
itemDef.name = "Fairy's Flight";
itemDef.spriteId = 16681;
itemDef.stackable = false;
itemDef.itemActions = new String[] {null, "Equip", null, null, "Drop"};
break;

case 18209:
itemDef.name = "Assassin's Insight";
itemDef.spriteId = 16682;
itemDef.stackable = false;
itemDef.itemActions = new String[] {null, "Equip", null, null, "Drop"};
break;

case 18210:
itemDef.name = "Voidwalker";
itemDef.spriteId = 16683;
itemDef.stackable = false;
itemDef.itemActions = new String[] {null, "Equip", null, null, "Drop"};
break;

case 18211:
itemDef.name = "Production Master";
itemDef.spriteId = 16684;
itemDef.stackable = false;
itemDef.itemActions = new String[] {null, "Equip", null, null, "Drop"};
break;

case 18212:
itemDef.name = "Rejuvenated";
itemDef.spriteId = 16685;
itemDef.stackable = false;
itemDef.itemActions = new String[] {null, "Equip", null, null, "Drop"};
break;

case 18213:
itemDef.name = "Clue Connoisseur";
itemDef.spriteId = 16686;
itemDef.stackable = false;
itemDef.itemActions = new String[] {null, "Equip", null, null, "Drop"};
break;

case 18214:
itemDef.name = "Barbarism";
itemDef.spriteId = 16687;
itemDef.stackable = false;
itemDef.itemActions = new String[] {null, "Equip", null, null, "Drop"};
break;



case 18215:
itemDef.name = "Crit Happens";
itemDef.spriteId = 16688;
itemDef.stackable = false;
itemDef.itemActions = new String[] {null, "Equip", null, null, "Drop"};
break;

case 18216:
itemDef.name = "Bombardment";
itemDef.spriteId = 16689;
itemDef.stackable = false;
itemDef.itemActions = new String[] {null, "Equip", null, null, "Drop"};
break;


case 18217:
itemDef.name = "Soulbourne";
itemDef.spriteId = 16690;
itemDef.stackable = false;
itemDef.itemActions = new String[] {null, "Equip", null, null, "Drop"};
break;

case 18218:
itemDef.name = "Banker's Note";
itemDef.spriteId = 16691;
itemDef.stackable = false;
itemDef.itemActions = new String[] {null, "Equip", null, null, "Drop"};
break;

case 18219:
itemDef.name = "Perkfection";
itemDef.spriteId = 16692;
itemDef.stackable = false;
itemDef.itemActions = new String[] {null, "Equip", null, null, "Drop"};
break;

case 18220:
itemDef.name = "Ascension";
itemDef.spriteId = 16693;
itemDef.stackable = false;
itemDef.itemActions = new String[] {null, "Equip", null, null, "Drop"};
break;

case 18221:
itemDef.name = "Specialist";
itemDef.spriteId = 16694;
itemDef.stackable = false;
itemDef.itemActions = new String[] {null, "Equip", null, null, "Drop"};
break;

case 18222:
itemDef.name = "Everlasting Faith";
itemDef.spriteId = 16695;
itemDef.stackable = false;
itemDef.itemActions = new String[] {null, "Equip", null, null, "Drop"};
break;

case 18223:
itemDef.name = "Pack-a-Punch Machine";
itemDef.spriteId = 5088;
itemDef.stackable = false;
itemDef.itemActions = new String[] {null, "Equip", null, null, "Drop"};
break;

case 18224:
itemDef.name = "Empty relic";
itemDef.spriteId = 16696;
itemDef.stackable = false;
itemDef.itemActions = new String[] {null, null, null, null, "Drop"};
break;
			   
	
		   case 17700:
			   itemDef.name = "Venator bow";
			   itemDef.modelId = 70910;
			   itemDef.primaryMaleModel = 70909;
			   itemDef.primaryFemaleModel = 70909;
				itemDef.itemActions = new String[] {null, "Wield", null, null, "Drop"};
				itemDef.spriteTranslateX=5;
				itemDef.spriteTranslateY=-3;
				itemDef.spriteRoll=1509;
				itemDef.spritePitch=720;
				itemDef.spriteScale=1382;
			   break;
		   case 17702:
			   itemDef.name = "Craw's bow";
			   itemDef.modelId = 70916;
			   itemDef.primaryMaleModel = 70915;
			   itemDef.primaryFemaleModel = 70915;
				itemDef.itemActions = new String[] {null, "Wield", null, null, "Drop"};
				itemDef.spriteTranslateX=-1;
						itemDef.spriteTranslateY=-3;
								itemDef.spriteScale=1979;
										itemDef.spriteRoll=510;
												itemDef.spriteYaw=835;
														itemDef.spritePitch=1463;
			   break;
		   case 17704:
			   itemDef.name = "Viggora's chainmace";
			   itemDef.modelId = 70914;
			   itemDef.primaryMaleModel = 70913;
			   itemDef.primaryFemaleModel = 70913;
				itemDef.itemActions = new String[] {null, "Wield", null, null, "Drop"};
				itemDef.spriteTranslateX=11;
				itemDef.spriteTranslateY=-8;
				itemDef.spriteScale=1488;
				itemDef.spriteRoll=256;
				itemDef.spritePitch=1495;
			   break;
		   case 17706:
			   itemDef.name = "Thammaron's sceptre";
			   itemDef.modelId = 70912;
			   itemDef.primaryMaleModel = 70911;
			   itemDef.primaryFemaleModel = 70911;
				itemDef.itemActions = new String[] {null, "Wield", null, null, "Drop"};
				itemDef.spriteScale=2105;
						itemDef.spriteRoll=1020;
								itemDef.spritePitch=400;
								itemDef.spriteTranslateX=0;
								itemDef.spriteTranslateY=0;
			   break;
		   case 17708:
			   itemDef.name = "Webweaver bow";
			   itemDef.modelId = 70908;
			   itemDef.primaryMaleModel = 70907;
			   itemDef.primaryFemaleModel = 70907;
				itemDef.itemActions = new String[] {null, "Wield", null, null, "Drop"};
				itemDef.spriteTranslateY=-3;
				itemDef.spriteScale=2107;
				itemDef.spriteRoll=510;
				itemDef.spriteYaw=835;
				itemDef.spritePitch=1463;

			   break;
		 
		   case 17710:
			   itemDef.name = "Ursine chainmace";
			   itemDef.modelId = 70906;
			   itemDef.primaryMaleModel = 70905;
			   itemDef.primaryFemaleModel = 70905;
				itemDef.itemActions = new String[] {null, "Wield", null, null, "Drop"};
				itemDef.spriteTranslateX=8;
						itemDef.spriteTranslateY=-14;
								itemDef.spriteScale=1351;
										itemDef.spriteRoll=256;
												itemDef.spritePitch=1495;
			   break;
		   case 17696:
			   itemDef.name = "Scorpia ursine chainmace";
			   itemDef.modelId = 70906;
			   itemDef.primaryMaleModel = 70905;
			   itemDef.primaryFemaleModel = 70905;
				itemDef.itemActions = new String[] {null, "Wield", null, null, "Drop"};
				itemDef.spriteTranslateX=8;
						itemDef.spriteTranslateY=-14;
								itemDef.spriteScale=1351;
										itemDef.spriteRoll=256;
												itemDef.spritePitch=1495;
												itemDef.rdc2 = 18415;
			   break;
		   case  13667:
		   case 13668:
		   case 13669:
		   case 13666:
			   itemDef.name = "Easter costume";
			   itemDef.rdc2 = 51141;
			   break;
		   case 17694:
			   itemDef.name = "Enraged webweaver bow";
			   itemDef.modelId = 70908;
			   itemDef.primaryMaleModel = 70907;
			   itemDef.primaryFemaleModel = 70907;
				itemDef.itemActions = new String[] {null, "Wield", null, null, "Drop"};
				itemDef.spriteTranslateY=-3;
				itemDef.spriteScale=2107;
				itemDef.spriteRoll=510;
				itemDef.spriteYaw=835;
				itemDef.spritePitch=1463;
				itemDef.rdc2 = 251412;

			   break;
		   case 17712:
			   itemDef.name = "Accursed sceptre";
			   itemDef.modelId = 70904;
			   itemDef.primaryMaleModel = 70903;
			   itemDef.primaryFemaleModel = 70903;
			   itemDef.itemActions = new String[] {null, "Wield", null, null, "Drop"};
			   itemDef.spriteScale=2105;
					   itemDef.spriteRoll=1020;
							   itemDef.spritePitch=400;

			   itemDef.spriteTranslateX=0;
			itemDef.spriteTranslateY=0;
			   break;
		   case 17714:
			   itemDef.name = "Blade of saeldor";
			   itemDef.modelId = 70902;
			   itemDef.primaryMaleModel = 70901;
			   itemDef.primaryFemaleModel = 70901;
			   itemDef.itemActions = new String[] {null, "Wield", null, null, "Drop"};
			   itemDef.spriteTranslateX=15;
					   itemDef.spriteTranslateY=-3;
							   itemDef.spriteScale=1876;
									   itemDef.spriteRoll=40;
											   itemDef.spriteYaw=84;
													   itemDef.spritePitch=438;
			   break;
		   case 17698:
			   itemDef.name = "Lucky blade of saeldor";
			   itemDef.modelId = 70902;
			   itemDef.primaryMaleModel = 70901;
			   itemDef.primaryFemaleModel = 70901;
			   itemDef.itemActions = new String[] {null, "Wield", null, null, "Drop"};
			   itemDef.spriteTranslateX=15;
					   itemDef.spriteTranslateY=-3;
							   itemDef.spriteScale=1876;
									   itemDef.spriteRoll=40;
											   itemDef.spriteYaw=84;
													   itemDef.spritePitch=438;
													   itemDef.rdc2 = 68144;
			   break;
		   case 17716:
			   itemDef.name = "Bow of faerdhinen";
			   itemDef.modelId = 70900;
			   itemDef.primaryMaleModel = 70899;
			   itemDef.primaryFemaleModel = 70899;
			   itemDef.itemActions = new String[] {null, "Wield", null, null, "Drop"};
			   itemDef.spriteTranslateX=-1;
					   itemDef.spriteRoll=15;
							   itemDef.spritePitch=561;
							   itemDef.spriteScale=1876;
									   itemDef.spriteTranslateY=4;
									   itemDef.spriteYaw=0;
									   itemDef.spriteTranslateY=0;
			   break;
		   case 17692:
			   itemDef.name = "Lucky bow of faerdhinen";
			   itemDef.modelId = 70900;
			   itemDef.primaryMaleModel = 70899;
			   itemDef.primaryFemaleModel = 70899;
			   itemDef.itemActions = new String[] {null, "Wield", null, null, "Drop"};
			   itemDef.spriteTranslateX=-1;
					   itemDef.spriteRoll=15;
							   itemDef.spritePitch=561;
							   itemDef.spriteScale=1876;
									   itemDef.spriteTranslateY=4;
									   itemDef.spriteYaw=0;
									   itemDef.spriteTranslateY=0;
									   itemDef.rdc2 = 68144;
			   break;
		   case 43224:
			   itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
			   break;
		   case 12537:
			   itemDef.name = "Perfect bow of faerdhinen";
			   itemDef.modelId = 70900;
			   itemDef.primaryMaleModel = 70899;
			   itemDef.primaryFemaleModel = 70899;
			   itemDef.itemActions = new String[] {null, "Wield", null, null, "Drop"};
			   itemDef.spriteTranslateX=-1;
					   itemDef.spriteRoll=15;
							   itemDef.spritePitch=561;
							   itemDef.spriteScale=1876;
									   itemDef.spriteTranslateY=4;
									   itemDef.spriteYaw=0;
									   itemDef.spriteTranslateY=0;
									   itemDef.rdc2 = 255514;
			   break;
		   case 16359:
			   itemDef.modelId = 70898;
			   itemDef.primaryMaleModel = 70897;
			   itemDef.primaryFemaleModel = 70897;
			   itemDef.rdc2 = 2461;
			   break;
		   case 16357:
			   itemDef.modelId = 70898;
			   itemDef.primaryMaleModel = 70897;
			   itemDef.primaryFemaleModel = 70897;
			   itemDef.rdc2 = 94828833;
			   break;
		   case 17722:
			   itemDef.name = "Venator greaves";
			   itemDef.modelId = 70898;
			   itemDef.primaryMaleModel = 70897;
			   itemDef.primaryFemaleModel = 70897;
			   itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
			   itemDef.spriteTranslateX=1;
					   itemDef.spriteTranslateY=-6;
							   itemDef.spriteScale=770;
									   itemDef.spriteRoll=160;
											   itemDef.spritePitch=152;
											   itemDef.spriteYaw = 0;
											   itemDef.rdc2 = 245135;
			   break;
case 17726:
itemDef.name = "Sunlight spear";
itemDef.modelId = 70896;
itemDef.primaryMaleModel = 70895;
itemDef.primaryFemaleModel = 70895;
itemDef.itemActions = new String[] {null, "Wield", null, null, "Drop"};
itemDef.spriteTranslateX=0;
itemDef.spriteTranslateY=10;
itemDef.spriteScale=1904;
itemDef.spriteRoll=2042;
itemDef.spritePitch=458;
break;
case 17724:
itemDef.name = "Armadyl godsword (deadman)";
itemDef.modelId = 70894;
itemDef.primaryMaleModel = 70893;
itemDef.primaryFemaleModel = 70893;
itemDef.itemActions = new String[] {null, "Wield", null, null, "Drop"};
itemDef.spriteTranslateX=-1;
itemDef.spriteTranslateY=-1;
itemDef.spriteScale=1957;
itemDef.spriteRoll=484;
itemDef.spritePitch=498;
itemDef.spriteYaw = 0;
break;
case 17734:
itemDef.name = "Voidwaker (deadman)";
itemDef.modelId = 70892;
itemDef.primaryMaleModel = 70891;
itemDef.primaryFemaleModel = 70891;
itemDef.itemActions = new String[] {null, "Wield", null, null, "Drop"};
itemDef.spriteTranslateY=-1;
itemDef.spriteScale=1723;
itemDef.spriteRoll=678;
itemDef.spritePitch=539;
itemDef.spriteYaw = 0;
break;
case 17718:
itemDef.name = "Purging staff";
itemDef.modelId = 70890;
itemDef.primaryMaleModel = 70889;
itemDef.primaryFemaleModel = 70889;
itemDef.itemActions = new String[] {null, "Wield", null, null, "Drop"};
itemDef.spriteTranslateX=-1;
itemDef.spriteTranslateY=1;
itemDef.spriteScale=2000;
itemDef.spriteRoll=0;
itemDef.spritePitch=646;
itemDef.spriteYaw = 100;
break;
case 17736:
itemDef.name = "Emberlight";
itemDef.modelId = 70888;
itemDef.primaryMaleModel = 70887;
itemDef.primaryFemaleModel = 70887;
itemDef.itemActions = new String[] {null, "Wield", null, null, "Drop"};
itemDef.spriteTranslateX=1;
itemDef.spriteTranslateY=2;
itemDef.spriteScale=1619;
itemDef.spriteRoll=2003;
itemDef.spriteYaw=1050;
itemDef.spritePitch=273;
break;
case 17738:
itemDef.name = "Burning claws";
itemDef.modelId = 70886;
itemDef.primaryMaleModel = 70885;
itemDef.primaryFemaleModel = 70885;
itemDef.itemActions = new String[] {null, "Wield", null, null, "Drop"};
itemDef.spriteTranslateX=-1;
itemDef.spriteTranslateY=19;
itemDef.spriteScale=987;
itemDef.spriteRoll=15;
itemDef.spritePitch=349;
itemDef.spriteYaw = 0;
break;
case 16026:
	ItemDefinition b34b4 = ItemDefinition.forID(50997);
	itemDef.cloneFrom(b34b4);
	itemDef.modelId = 70380;
	itemDef.primaryMaleModel = 70379;
	itemDef.secondaryMaleModel = 70379;
	itemDef.primaryFemaleModel = 70379;
	itemDef.secondaryFemaleModel = 70379;
	itemDef.modifiedModelColors = new int[] {149,98,96,133};
	itemDef.originalModelColors = new int[] {138,138,112,112};
itemDef.name = "@pr3@Corrupted twisted bow";
break;
case 17740:
itemDef.name = "@pr3@Corrupted dragon claws";
itemDef.modelId = 70884;
itemDef.primaryMaleModel = 70883;
itemDef.primaryFemaleModel = 70883;
itemDef.itemActions = new String[] {null, "Wield", null, null, "Drop"};
itemDef.spriteTranslateX=-1;
itemDef.spriteTranslateY=8;
itemDef.spriteScale=886;
itemDef.spriteRoll=15;
itemDef.spritePitch=349;
itemDef.spriteYaw = 0;
break;
case 17730:
itemDef.name = "Dragon 2h sword (cr)";
itemDef.modelId = 70882;
itemDef.primaryMaleModel = 70881;
itemDef.primaryFemaleModel = 70881;
itemDef.itemActions = new String[] {null, "Wield", null, null, "Drop"};
itemDef.spriteTranslateY=6;
itemDef.spriteScale=1941;
itemDef.spriteRoll=1065;
itemDef.spriteYaw=124;
itemDef.spritePitch=636;
itemDef.spriteTranslateX=-2;
itemDef.rdc2 =818111;
break;
case 17720:
itemDef.name = "Voidwaker";
itemDef.modelId = 70880;
itemDef.primaryMaleModel = 70879;
itemDef.primaryFemaleModel = 70879;
itemDef.itemActions = new String[] {null, "Wield", null, null, "Drop"};
itemDef.spriteTranslateY=-1;
itemDef.spriteScale=1723;
itemDef.spriteRoll=678;
itemDef.spritePitch=539;
itemDef.spriteTranslateX=1;
itemDef.spriteYaw = 0;
break;
case 17732:
itemDef.name = "Barrelchest anchor (bh)";
itemDef.modelId = 70878;
itemDef.primaryMaleModel = 70877;
itemDef.primaryFemaleModel = 70877;
itemDef.itemActions = new String[] {null, "Wield", null, null, "Drop"};
itemDef.spriteTranslateX=-3;
itemDef.spriteTranslateY=21;
itemDef.spriteScale=1382;
itemDef.spriteRoll=2000;
itemDef.spritePitch=294;
itemDef.spriteYaw = 0;
break;
case 15221:
itemDef.name = "Osmumten's fang (or)";
itemDef.modelId = 70876;
itemDef.primaryMaleModel = 70875;
itemDef.primaryFemaleModel = 70875;
itemDef.itemActions = new String[] {null, "Wield", null, null, "Drop"};
itemDef.spriteTranslateX=3;
itemDef.spriteTranslateY=-7;
itemDef.spriteScale=1888;
itemDef.spriteRoll=1603;
itemDef.spriteYaw=552;
break;
case 15222:
itemDef.name = "Bandos maul";
itemDef.modelId = 70874;
itemDef.primaryMaleModel = 70873;
itemDef.primaryFemaleModel = 70873;
itemDef.itemActions = new String[] {null, "Wield", null, null, "Drop"};
itemDef.spriteTranslateX=-3;
itemDef.spriteTranslateY=-99;
itemDef.spriteRoll=429;
itemDef.spritePitch=237;
itemDef.spriteScale = 1950;
itemDef.spriteYaw=0;
break;
case 15223:
itemDef.name = "Colossal blade";
itemDef.modelId = 70872;
itemDef.primaryMaleModel = 70871;
itemDef.primaryFemaleModel = 70871;
itemDef.itemActions = new String[] {null, "Wield", null, null, "Drop"};
itemDef.spriteTranslateX=2;
itemDef.spriteTranslateY=6;
itemDef.spriteRoll=3;
itemDef.spritePitch=492;
itemDef.spriteYaw=0;
itemDef.spriteScale = 1950;
break;
case 15224:
itemDef.name = "Abyssal tentacle (or)";
itemDef.modelId = 70870;
itemDef.primaryMaleModel = 70869;
itemDef.primaryFemaleModel = 70869;
itemDef.itemActions = new String[] {null, "Wield", null, null, "Drop"};
itemDef.spriteTranslateX=3;
itemDef.spriteTranslateY=-7;
itemDef.spriteScale=921;
itemDef.spritePitch=505;
itemDef.spriteRoll=2042;
itemDef.spriteYaw=0;
break;
case 15225:
itemDef.name = "Osmumten's fang";
itemDef.modelId = 70868;
itemDef.primaryMaleModel = 70867;
itemDef.primaryFemaleModel = 70867;
itemDef.itemActions = new String[] {null, "Wield", null, null, "Drop"};
itemDef.spriteScale=1750;
itemDef.spriteRoll=1500;
itemDef.spriteYaw=0;
itemDef.spritePitch=319;
itemDef.spriteTranslateX = 0;
itemDef.spriteTranslateY = 0;
break;
case 15226:
itemDef.name = "Inquisitor's mace";
itemDef.modelId = 70866;
itemDef.primaryMaleModel = 70865;
itemDef.primaryFemaleModel = 70865;
itemDef.itemActions = new String[] {null, "Wield", null, null, "Drop"};
itemDef.spriteTranslateX=1;
itemDef.spriteTranslateY=16;
itemDef.spriteScale=1642;
itemDef.spritePitch=348;
itemDef.spriteYaw = 0;
break;
case 15227:
itemDef.name = "Ferocious gloves";
itemDef.modelId = 70864;
itemDef.primaryMaleModel = 70863;
itemDef.primaryFemaleModel = 70863;
itemDef.itemActions = new String[] {null, "Wield", null, null, "Drop"};
itemDef.spriteTranslateY=-1;
itemDef.spriteScale=917;
itemDef.spriteRoll=1082;
itemDef.spritePitch=420;
itemDef.spriteYaw = 0;
break;
case 15228:
itemDef.name = "Dragon hunter lance";
itemDef.modelId = 70862;
itemDef.primaryMaleModel = 70861;
itemDef.primaryFemaleModel = 70861;
itemDef.itemActions = new String[] {null, "Wield", null, null, "Drop"};
itemDef.spriteTranslateX=2;
itemDef.spriteTranslateY=-2;
itemDef.spriteScale=1550;
itemDef.spriteRoll=54;
itemDef.spriteYaw=202;
itemDef.spritePitch=2007;
break;
case 15229:
itemDef.name = "Drygore blowpipe";
itemDef.modelId = 70860;
itemDef.primaryMaleModel = 70859;
itemDef.primaryFemaleModel = 70859;
itemDef.itemActions = new String[] {null, "Wield", null, null, "Drop"};
itemDef.spritePitch=795;
itemDef.spriteRoll=303;
itemDef.spriteYaw=1865;
itemDef.spriteTranslateX=-12;
itemDef.spriteTranslateY=1;
itemDef.spriteScale=1316;
break;





		   case 16052:
			   itemDef.name = "Masori mask (f)";
			   itemDef.modelId = 46466;
			   itemDef.primaryMaleModel = 45249;
			   itemDef.primaryFemaleModel = 45260;
			   itemDef.spriteTranslateX = 2;
			   itemDef.spriteScale = 1033;
			   itemDef.spriteRoll = 102;
			   itemDef.spritePitch = 41;
			   itemDef.spriteTranslateY = 0;
				ItemDefinition.recolorSplitFive(itemDef, 
						JagexColor.fromHex("#1a1818"), // dark charcoal
						JagexColor.fromHex("#000001"), // void black
						JagexColor.fromHex("#007036"), // blood crimson
						JagexColor.fromHex("#1a1818"), // shadow metal
						JagexColor.fromHex("#393434")  // ash gray
					);
			   break;
		   case 16074:
			   itemDef.name = "Masori body (f)";
			   itemDef.modelId = 46469;
			   itemDef.primaryMaleModel = 45258;
			   itemDef.primaryFemaleModel = 45271;	  
			 itemDef.spriteTranslateX = 0;
			   itemDef.spriteScale = 1240;
			   itemDef.spritePitch = 453;
			   itemDef.spriteRoll = 0;
			   itemDef.spriteTranslateY = 0;
			   ItemDefinition.recolorSplitFive(itemDef, 
						JagexColor.fromHex("#1a1818"), // dark charcoal
						JagexColor.fromHex("#000001"), // void black
						JagexColor.fromHex("#007036"), // blood crimson
						JagexColor.fromHex("#1a1818"), // shadow metal
						JagexColor.fromHex("#393434")  // ash gray
					);
			   break;
		   case 16063:
			   itemDef.name = "Masori chaps (f)";
			   itemDef.modelId = 46475;
			   itemDef.primaryMaleModel = 45255;
			   itemDef.primaryFemaleModel = 45268;	  
			   itemDef.spriteTranslateX = 0;
			   itemDef.spriteScale = 1850;
			   itemDef.spritePitch = 555;
			   itemDef.spriteRoll = 2036;
			   itemDef.spriteTranslateY = -5;
			   ItemDefinition.recolorSplitFive(itemDef, 
						JagexColor.fromHex("#1a1818"), // dark charcoal
						JagexColor.fromHex("#000001"), // void black
						JagexColor.fromHex("#007036"), // blood crimson
						JagexColor.fromHex("#1a1818"), // shadow metal
						JagexColor.fromHex("#393434")  // ash gray
					);
			   break;
		   case 16053:
			   itemDef.name = "Masori mask (or)";
			   itemDef.modelId = 46466;
			   itemDef.primaryMaleModel = 45249;
			   itemDef.primaryFemaleModel = 45260;
			   itemDef.spriteTranslateX = 2;
			   itemDef.spriteScale = 1033;
			   itemDef.spriteRoll = 102;
			   itemDef.spritePitch = 41;
			   itemDef.spriteTranslateY = 0;
			   itemDef.rdc2 = 994334;
			   break;
		   case 16075:
			   itemDef.name = "Masori body (or)";
			   itemDef.modelId = 46469;
			   itemDef.primaryMaleModel = 45258;
			   itemDef.primaryFemaleModel = 45271;	  
			 itemDef.spriteTranslateX = 0;
			   itemDef.spriteScale = 1240;
			   itemDef.spritePitch = 453;
			   itemDef.spriteRoll = 0;
			   itemDef.spriteTranslateY = 0;
			   itemDef.rdc2 = 994334;
			   break;
		   case 16064:
			   itemDef.name = "Masori chaps (or)";
			   itemDef.modelId = 46475;
			   itemDef.primaryMaleModel = 45255;
			   itemDef.primaryFemaleModel = 45268;	  
			   itemDef.spriteTranslateX = 0;
			   itemDef.spriteScale = 1850;
			   itemDef.spritePitch = 555;
			   itemDef.spriteRoll = 2036;
			   itemDef.spriteTranslateY = -5;
			   itemDef.rdc2 = 994334;
			   break;
		   case 15816:
			   itemDef.name = "Elidinis ward (f)";
			   itemDef.modelId = 46472;
			   itemDef.primaryMaleModel = 45274;
			   itemDef.primaryFemaleModel = 45276;	
			   itemDef.spriteTranslateY = 3;
			   itemDef.spriteScale = 1368;
			   itemDef.spriteRoll = 1825;
			   itemDef.spritePitch = 571;
			   break;
		   case 15815:
			   itemDef.name = "Elidinis ward (or)";
			   itemDef.modelId = 46472;
			   itemDef.primaryMaleModel = 45274;
			   itemDef.primaryFemaleModel = 45276;	
			   itemDef.spriteTranslateY = 3;
			   itemDef.spriteScale = 1368;
			   itemDef.spriteRoll = 1825;
			   itemDef.spritePitch = 571;
			   itemDef.rdc2 = 2525323;
			   break;
		   case 2379:
			   itemDef.modelId = 56767;
			   itemDef.spriteScale = 6000;
			   itemDef.rdc2 = 
					   32155;
			   break;
		   case 16153:
			   itemDef.name = "Tumeken's shadow";
			   itemDef.modelId = 46465;
			   itemDef.primaryMaleModel = 45281;
			   itemDef.primaryFemaleModel = 45282;	
			   itemDef.spriteTranslateX = -11;
			   itemDef.spriteTranslateY = 16;
			   itemDef.spriteScale = 1960;
			   itemDef.spriteRoll = 1481;
			   itemDef.spritePitch = 465;
			   itemDef.spriteYaw = 290;
			   break;
		   case 16154:
			   itemDef.name = "Gilded staff of collection";
			   itemDef.modelId = 70934;
			   itemDef.primaryMaleModel = 70933;
			   itemDef.primaryFemaleModel = 70932;	
			   itemDef.spriteTranslateX = -3;	//2dyox
			   itemDef.spriteTranslateY = -20;	//2dyof
			   itemDef.spriteScale = 1211;	//2dzoom
			   itemDef.spriteRoll = 134;	//2dyan
			   itemDef.spritePitch = 156;	//2dxan
			  //itemDef.spriteYaw = 424;
			
			   break;
		   case 4865:
			   itemDef.name = "Echo ahrim's staff";
			   itemDef.modelId = 70931;
			   itemDef.primaryMaleModel = 70930;
			   itemDef.primaryFemaleModel = 70929;	
			   itemDef.spriteTranslateX = -4;	//2dyox
			   itemDef.spriteTranslateY = -19;	//2dyof
			   itemDef.spriteScale = 1550;	//2dzoom
			   itemDef.spriteRoll = 116;	//2dyan
			   itemDef.spritePitch = 224;	//2dxan
			  //itemDef.spriteYaw = 424;
			
			   break;
		   case 4859:
			   itemDef.name = "Echo ahrim's hood";
			   itemDef.modelId = 70928;
			   itemDef.primaryMaleModel = 70927;
			   itemDef.primaryFemaleModel = 70926;	
		//	   itemDef.spriteTranslateX = -4;	//2dyox
			//   itemDef.spriteTranslateY = -19;	//2dyof
			//   itemDef.spriteScale = 1550;	//2dzoom
			//   itemDef.spriteRoll = 116;	//2dyan
			//   itemDef.spritePitch = 224;	//2dxan
			  //itemDef.spriteYaw = 424;
			
			   break;
		   case 4871:
			   itemDef.name = "Echo ahrim's top";
			   itemDef.modelId = 70925;
			   itemDef.primaryMaleModel = 70924;
			   itemDef.secondaryMaleModel = 70924;
			   itemDef.primaryFemaleModel = 70923;	
			//   itemDef.spriteTranslateX = -4;	//2dyox
			//   itemDef.spriteTranslateY = -19;	//2dyof
			//   itemDef.spriteScale = 1550;	//2dzoom
			//   itemDef.spriteRoll = 116;	//2dyan
			//   itemDef.spritePitch = 224;	//2dxan
			  //itemDef.spriteYaw = 424;
			
			   break;
		   case 4877:
			   itemDef.name = "Echo ahrim's skirt";
			   itemDef.modelId = 70922;
			   itemDef.primaryMaleModel = 70921;
			   itemDef.primaryFemaleModel = 70920;	
			//   itemDef.spriteTranslateX = -4;	//2dyox
			 //  itemDef.spriteTranslateY = -19;	//2dyof
			//   itemDef.spriteScale = 1550;	//2dzoom
			//   itemDef.spriteRoll = 116;	//2dyan
			//   itemDef.spritePitch = 224;	//2dxan
			  //itemDef.spriteYaw = 424;
			
			   break;
		   case 4864:
			   itemDef.name = "Tumeken ahrim's staff";
			   itemDef.modelId = 70931;
			   itemDef.primaryMaleModel = 70930;
			   itemDef.primaryFemaleModel = 70929;	
			   itemDef.spriteTranslateX = -4;	//2dyox
			   itemDef.spriteTranslateY = -19;	//2dyof
			   itemDef.spriteScale = 1550;	//2dzoom
			   itemDef.spriteRoll = 116;	//2dyan
			   itemDef.spritePitch = 224;	//2dxan
			   itemDef.rdc2 = 85525;
			  //itemDef.spriteYaw = 424;
			
			   break;
		   case 4858:
			   itemDef.name = "Tumeken ahrim's hood";
			   itemDef.modelId = 70928;
			   itemDef.primaryMaleModel = 70927;
			   itemDef.primaryFemaleModel = 70926;	
			   itemDef.rdc2 =85515;
		//	   itemDef.spriteTranslateX = -4;	//2dyox
			//   itemDef.spriteTranslateY = -19;	//2dyof
			//   itemDef.spriteScale = 1550;	//2dzoom
			//   itemDef.spriteRoll = 116;	//2dyan
			//   itemDef.spritePitch = 224;	//2dxan
			  //itemDef.spriteYaw = 424;
			
			   break;
		   case 4870:
			   itemDef.name = "Tumeken ahrim's top";
			   itemDef.modelId = 70925;
			   itemDef.primaryMaleModel = 70924;
			   itemDef.secondaryMaleModel = 70924;
			   itemDef.primaryFemaleModel = 70923;	
			   itemDef.rdc2= 85515;
			//   itemDef.spriteTranslateX = -4;	//2dyox
			//   itemDef.spriteTranslateY = -19;	//2dyof
			//   itemDef.spriteScale = 1550;	//2dzoom
			//   itemDef.spriteRoll = 116;	//2dyan
			//   itemDef.spritePitch = 224;	//2dxan
			  //itemDef.spriteYaw = 424;
			
			   break;
		   case 4876:
			   itemDef.name = "Tumeken ahrim's skirt";
			   itemDef.modelId = 70922;
			   itemDef.primaryMaleModel = 70921;
			   itemDef.primaryFemaleModel = 70920;	
			   itemDef.rdc2= 85515;
			//   itemDef.spriteTranslateX = -4;	//2dyox
			 //  itemDef.spriteTranslateY = -19;	//2dyof
			//   itemDef.spriteScale = 1550;	//2dzoom
			//   itemDef.spriteRoll = 116;	//2dyan
			//   itemDef.spritePitch = 224;	//2dxan
			  //itemDef.spriteYaw = 424;
			
			   break;
		   case 2749:
			   itemDef.name = "Giantsoul amulet";
			   itemDef.modelId = 70993;
			   itemDef.primaryMaleModel = 70994;
			   itemDef.primaryFemaleModel = 70995;	
			   //itemDef.spriteTranslateX = -11;
			   itemDef.spriteTranslateY = 3;
			   itemDef.spriteScale = 511;
			   itemDef.spriteRoll = 98;
			   itemDef.spritePitch = 436;
			//   itemDef.spriteYaw = 290;
				itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};

			   break;
		   case 4857:
			   itemDef.name = "Echo virtus mask";
			   itemDef.modelId = 70536;
			   itemDef.primaryMaleModel = 70537;
			   itemDef.primaryFemaleModel = 70538;	
			  // itemDef.rdc2 =85515;
		//	   itemDef.spriteTranslateX = -4;	//2dyox
			//   itemDef.spriteTranslateY = -19;	//2dyof
			   itemDef.spriteScale = 950;	//2dzoom
			//   itemDef.spriteRoll = 116;	//2dyan
			//   itemDef.spritePitch = 224;	//2dxan
			  //itemDef.spriteYaw = 424;
			
			   break;
		   case 4869:
			   itemDef.name = "Echo virtus robe top";
			   itemDef.modelId = 70533;
			   itemDef.primaryMaleModel = 70534;
			   itemDef.secondaryMaleModel = 70535;
			   itemDef.primaryFemaleModel = 70535;	
		//	   itemDef.rdc2= 85515;
			//   itemDef.spriteTranslateX = -4;	//2dyox
			//   itemDef.spriteTranslateY = -19;	//2dyof
			  itemDef.spriteScale = 1200	;	//2dzoom
			//   itemDef.spriteRoll = 116;	//2dyan
			//   itemDef.spritePitch = 224;	//2dxan
			  //itemDef.spriteYaw = 424;
			
			   break;
		   case 4875:
			   itemDef.name = "Echo virtus robe bottom";
			   itemDef.modelId = 70530;
			   itemDef.primaryMaleModel = 70531;
			   itemDef.primaryFemaleModel = 70532;	
			
			//   itemDef.spriteTranslateX = -4;	//2dyox
			 //  itemDef.spriteTranslateY = -19;	//2dyof
			   itemDef.spriteScale = 1850;	//2dzoom
			//   itemDef.spriteRoll = 116;	//2dyan
			//   itemDef.spritePitch = 224;	//2dxan
			  //itemDef.spriteYaw = 424;
			
			   break;
		   case 7462:
			   itemDef.name = "Barrow gloves";
				itemDef.itemActions = new String[] {null, "Wear", null, null, "Destory"};

			   break;
		   case 11136:
			   itemDef.name = "Archer barrow gloves (or)";
			   itemDef.modelId = 70539;
			   itemDef.primaryMaleModel = 70540;
			   itemDef.primaryFemaleModel = 70541;	
			   itemDef.rdc2 = 5515155;
				itemDef.itemActions = new String[] {null, "Wear", null, null, "Destory"};

			 //  itemDef.spriteScale = 1850;	//2dzoom
			   break;
		   case 11138:
			   itemDef.name = "Beserker barrow gloves (or)";
			   itemDef.modelId = 70539;
			   itemDef.primaryMaleModel = 70540;
			   itemDef.primaryFemaleModel = 70541;	
				itemDef.itemActions = new String[] {null, "Wear", null, null, "Destory"};

		   itemDef.rdc2 = 582425;
			 //  itemDef.spriteScale = 1850;	//2dzoom
			   break;
		   case 11140:
			   itemDef.name = "Seers barrow gloves (or)";
			   itemDef.modelId = 70539;
			   itemDef.primaryMaleModel = 70540;
			   itemDef.primaryFemaleModel = 70541;
			   itemDef.rdc2 = 8811551;
				itemDef.itemActions = new String[] {null, "Wear", null, null, "Destory"};


			 //  itemDef.spriteScale = 1850;	//2dzoom
			   break;
		   case 19754:
			   itemDef.name = "Barrow gloves (or)";
			   itemDef.modelId = 70539;
			   itemDef.primaryMaleModel = 70540;
			   itemDef.primaryFemaleModel = 70541;
			 //  itemDef.rdc2 = 582425;
				itemDef.itemActions = new String[] {null, "Wear", null, null, "Destory"};

			  itemDef.spriteScale = 900;	//2dzoom
			   break;
		   case 13616:
		   case 13614:
		   case 13617:
			   itemDef.rdc2 = 1939891;
			   break;
		   case 12915:
		 
			   itemDef.rdc2 = 2154112;
			   break;
		
		   case 12929:
			   itemDef.rdc2 = 27888895;
			   break;
		   case 12920:
				itemDef.name = "Skotizo kiteshield";
				ItemDefinition dbone4 = ItemDefinition.forID(13655);
				itemDef.cloneFrom(dbone4);
		itemDef.rdc2 = 1214741;
				break;
		   case 13458:
				 ItemDefinition goldenelder = ItemDefinition.forID(41832);
					itemDef.cloneFrom(goldenelder);
	//itemDef.oldschool = true;
				//	itemDef.osrs = true;
					  itemDef.name = "@pr2@Bandos chestplate (or)";
					   itemDef.modelId = 70852;
					   itemDef.primaryMaleModel = 70851;
					   itemDef.primaryFemaleModel = 70850;	
					   itemDef.secondaryMaleModel = 70851;
					   itemDef.secondaryFemaleModel = 70850;	
					   itemDef.spriteTranslateX=-4;
							   itemDef.spriteTranslateY=7;
									   itemDef.spriteScale=1480;
											   itemDef.spriteRoll=2045;
													   itemDef.spritePitch=495;
					break;
		   case 16081:
				 ItemDefinition goldenelder1 = ItemDefinition.forID(41832);
					itemDef.cloneFrom(goldenelder1);
	//itemDef.oldschool = true;
				//	itemDef.osrs = true;
					  itemDef.name = "@pr3@Lucky bandos chestplate";
					   itemDef.modelId = 70830;
					   itemDef.primaryMaleModel = 70829;
					   itemDef.secondaryFemaleModel = 70829;
					   itemDef.primaryFemaleModel = 70828;	
					   itemDef.secondaryFemaleModel = 70828;	
					   itemDef.spriteTranslateX=-4;
							   itemDef.spriteTranslateY=7;
									   itemDef.spriteScale=1480;
											   itemDef.spriteRoll=2045;
													   itemDef.spritePitch=495;
					break;
					
		   case 13459:
				 ItemDefinition bandos1 = ItemDefinition.forID(41834);
					itemDef.cloneFrom(bandos1);
				
			//itemDef.name = "Bandos tassets (or)";
					  itemDef.name = "@pr2@Bandos tassets (or)";
					   itemDef.modelId = 70855;
					   itemDef.primaryMaleModel = 70854;
					   itemDef.primaryFemaleModel = 70853;	
					   itemDef.spriteTranslateY=10;
							   itemDef.spriteScale=1678;
									   itemDef.spritePitch=540;
					break;
		   case 16197:
				 ItemDefinition rsvbanos = ItemDefinition.forID(41834);
					itemDef.cloneFrom(rsvbanos);
				
			//itemDef.name = "Bandos tassets (or)";
					  itemDef.name = "@pr3@Lucky bandos tassets";
					   itemDef.modelId = 70827;
					   itemDef.primaryMaleModel = 70826;
					   itemDef.primaryFemaleModel = 70825;	
					   itemDef.spriteTranslateY=0;
							   itemDef.spriteScale=1678;
									   itemDef.spritePitch=540;
					break;
case 14733:
itemDef.name = "@pr2@Dagon'hai hat (or)";
itemDef.modelId = 70849;
itemDef.primaryMaleModel = 70848;
itemDef.primaryFemaleModel = 70847;	
itemDef.spriteScale=1150;
itemDef.spriteRoll=56;
itemDef.spritePitch=28;
itemDef.spriteTranslateX=2;
break;
case 14732:
itemDef.name = "@pr2@Dagon'hai robe top (or)";
itemDef.modelId = 70843;
itemDef.primaryMaleModel = 70842;
itemDef.secondaryMaleModel = 70842;
itemDef.primaryFemaleModel = 70841;	
itemDef.secondaryFemaleModel = 70841;
itemDef.spriteScale=1508;
itemDef.spritePitch=500;
break;
case 14734:
itemDef.name = "@pr2@Dagon'hai robe bottom (or)";
itemDef.modelId = 70846;
itemDef.primaryMaleModel = 70845;
itemDef.primaryFemaleModel = 70844;	
itemDef.spriteTranslateY=2;
itemDef.spriteScale=2016;
itemDef.spritePitch=496;
itemDef.spriteRoll=6;
break;
case 13455:
	 ItemDefinition armahelm = ItemDefinition.forID(41826);
		itemDef.cloneFrom(armahelm);
		itemDef.oldschool = false;
	//itemDef.osrs = true;
	itemDef.name = "@pr2@Armadyl helmet (or)";
	itemDef.modelId = 70840;
	itemDef.primaryMaleModel = 70839;
	itemDef.primaryFemaleModel = 70838;	
	itemDef.secondaryMaleModel = 70839;
	itemDef.secondaryFemaleModel = 70838;	
	itemDef.spriteTranslateX=11;
			itemDef.spriteScale=789;
					itemDef.spriteRoll=330;
							itemDef.spritePitch=90;
		break;
case 15915:
	 ItemDefinition aramhelm2 = ItemDefinition.forID(41826);
		itemDef.cloneFrom(aramhelm2);
		itemDef.oldschool = false;
	//itemDef.osrs = true;
	itemDef.name = "@pr3@Lucky armadyl helmet";
	itemDef.modelId = 70823;
	itemDef.primaryMaleModel = 70824;
	itemDef.primaryFemaleModel = 70822;	
	itemDef.secondaryMaleModel = 70824;
	itemDef.secondaryFemaleModel = 70822;	
	itemDef.spriteTranslateX=0;
	itemDef.spriteTranslateY=-10;
			itemDef.spriteScale=789;
					itemDef.spriteRoll=330;
							itemDef.spritePitch=90;
							  // ItemDefinition.recolorSplitThirds(itemDef, 39783, 11111, 39015);

		break;
case 15914:
ItemDefinition sf = ItemDefinition.forID(14008);
itemDef.cloneFrom(sf);
		//itemDef.oldschool = false;
	//	itemDef.osrs = true;
		itemDef.name = "Bandos helmet";
		itemDef.modelId = 70785;
		itemDef.primaryMaleModel = 70784;
		itemDef.secondaryMaleModel = 70784;
		itemDef.primaryFemaleModel = 70783;	
		itemDef.secondaryFemaleModel = 70783;	
		itemDef.spriteScale = 900;
		//itemDef.spriteRoll =1670;
		//itemDef.spritePitch = 100;
	itemDef.spriteTranslateX = 0;
	itemDef.spriteTranslateY = -8;
//	itemDef.rdc2= 1441;
		break;
case 15918:
ItemDefinition sfkm = ItemDefinition.forID(14008);
itemDef.cloneFrom(sfkm);
		//itemDef.oldschool = false;
	//	itemDef.osrs = true;
		itemDef.name = "Lucky torva full helm";
		itemDef.modelId = 70814;
		itemDef.primaryMaleModel = 70815;
		itemDef.secondaryMaleModel = 70815;
		itemDef.primaryFemaleModel = 70813;	
		itemDef.secondaryFemaleModel = 70813;	
		itemDef.spriteScale = 724;
		//itemDef.spriteRoll =1670;
		//itemDef.spritePitch = 100;
	itemDef.spriteTranslateX = 0;
	itemDef.spriteTranslateY = -25;
	ItemDefinition.recolorSplitFive(itemDef, 
			JagexColor.fromHex("#1a1818"), // dark charcoal
			JagexColor.fromHex("#000001"), // void black
			JagexColor.fromHex("#512288"), // blood crimson
			JagexColor.fromHex("#1a1818"), // shadow metal
			JagexColor.fromHex("#393434")  // ash gray
		);
		break;
case 16017:
ItemDefinition sfkm1 = ItemDefinition.forID(14009);
itemDef.cloneFrom(sfkm1);
		//itemDef.oldschool = false;
	//	itemDef.osrs = true;
		itemDef.name = "Lucky torva platebody";
		itemDef.modelId = 70812;
		itemDef.primaryMaleModel = 70811;
		itemDef.secondaryMaleModel = 70811;
		itemDef.primaryFemaleModel = 70810;	
		itemDef.secondaryFemaleModel = 70810;	
		itemDef.spriteScale = 1513;
		//itemDef.spriteRoll =1670;
		//itemDef.spritePitch = 100;
	itemDef.spriteTranslateX = 1;
	itemDef.spriteTranslateY = -8;
	ItemDefinition.recolorSplitFive(itemDef, 
			JagexColor.fromHex("#1a1818"), // dark charcoal
			JagexColor.fromHex("#000001"), // void black
			JagexColor.fromHex("#512288"), // blood crimson
			JagexColor.fromHex("#1a1818"), // shadow metal
			JagexColor.fromHex("#393434")  // ash gray
		);
		break;
case 15929:
ItemDefinition toraleg = ItemDefinition.forID(14010);
itemDef.cloneFrom(toraleg);
		//itemDef.oldschool = false;
	//	itemDef.osrs = true;
		itemDef.name = "Lucky torva platelegs";
		itemDef.modelId = 70809;
		itemDef.primaryMaleModel = 70808;
		itemDef.secondaryMaleModel = 70808;
		itemDef.primaryFemaleModel = 70807;	
		itemDef.secondaryFemaleModel = 70807;	
		itemDef.spriteScale = 1700;
		//itemDef.spriteRoll =186;
//		itemDef.spritePitch = 344;
	itemDef.spriteTranslateX = 0;
	itemDef.spriteTranslateY = 0;
	ItemDefinition.recolorSplitFive(itemDef, 
			JagexColor.fromHex("#1a1818"), // dark charcoal
			JagexColor.fromHex("#000001"), // void black
			JagexColor.fromHex("#512288"), // blood crimson
			JagexColor.fromHex("#1a1818"), // shadow metal
			JagexColor.fromHex("#393434")  // ash gray
		);
		break;
		

case 4904:
ItemDefinition justihelm = ItemDefinition.forID(14008);
itemDef.cloneFrom(justihelm);
		//itemDef.oldschool = false;
	//	itemDef.osrs = true;
		itemDef.name = "Justiciar faceguard";
		itemDef.modelId = 70757;
		itemDef.primaryMaleModel = 70758;
		itemDef.secondaryMaleModel = 70758;
		itemDef.primaryFemaleModel = 70756;	
		itemDef.secondaryFemaleModel = 70756;	
		itemDef.spriteTranslateX=1;
				itemDef.spriteTranslateY=-1;
						itemDef.spriteScale=777;
								itemDef.spriteRoll=1972;
										itemDef.spritePitch=22;
										ItemDefinition.recolorSplitFive(itemDef, 
												JagexColor.fromHex("#1a1818"), // dark charcoal
												JagexColor.fromHex("#000001"), // void black
												JagexColor.fromHex("#70001a"), // blood crimson
												JagexColor.fromHex("#1a1818"), // shadow metal
												JagexColor.fromHex("#393434")  // ash gray
											);
		break;
case 15527:
	itemDef.name = "Justiciar boots";
	ItemDefinition customboots1 = ItemDefinition.forID(11732);
	itemDef.cloneFrom(customboots1);
	itemDef.modelId = 13897;
	itemDef.primaryMaleModel = 13897;
	itemDef.primaryFemaleModel = 13897;
	itemDef.spriteScale = 700;
	itemDef.spriteTranslateY=-5;
	ItemDefinition.recolorSplitFive(itemDef, 
			JagexColor.fromHex("#1a1818"), // dark charcoal
			JagexColor.fromHex("#000001"), // void black
			JagexColor.fromHex("#70001a"), // blood crimson
			JagexColor.fromHex("#1a1818"), // shadow metal
			JagexColor.fromHex("#393434")  // ash gray
		);
	itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
//	itemDef.oldschool = true;
	//itemDef.rdc2 = 3;
break;
case 4916:
ItemDefinition justibody = ItemDefinition.forID(14009);
itemDef.cloneFrom(justibody);
		//itemDef.oldschool = false;
	//	itemDef.osrs = true;
		itemDef.name = "Justiciar chestguard";
		itemDef.modelId = 70755;
		itemDef.primaryMaleModel = 70754;
		itemDef.secondaryMaleModel = 70754;
		itemDef.primaryFemaleModel = 70753;	
		itemDef.secondaryFemaleModel = 70753;	
		itemDef.spriteTranslateX=1;
				itemDef.spriteTranslateY=4;
						itemDef.spriteScale=1310;
								itemDef.spritePitch=432;
								ItemDefinition.recolorSplitFive(itemDef, 
										JagexColor.fromHex("#1a1818"), // dark charcoal
										JagexColor.fromHex("#000001"), // void black
										JagexColor.fromHex("#70001a"), // blood crimson
										JagexColor.fromHex("#1a1818"), // shadow metal
										JagexColor.fromHex("#393434")  // ash gray
									);
		break;
case 4922:
ItemDefinition justleg = ItemDefinition.forID(14010);
itemDef.cloneFrom(justleg);
		//itemDef.oldschool = false;
	//	itemDef.osrs = true;
		itemDef.name = "Justiciar legguards";
		itemDef.modelId = 70752;
		itemDef.primaryMaleModel = 70751;
		itemDef.secondaryMaleModel = 70751;
		itemDef.primaryFemaleModel = 70750;	
		itemDef.secondaryFemaleModel = 70750;	
		itemDef.spriteScale = 1700;
		//itemDef.spriteRoll =186;
//		itemDef.spritePitch = 344;
		ItemDefinition.recolorSplitFive(itemDef, 
				JagexColor.fromHex("#1a1818"), // dark charcoal
				JagexColor.fromHex("#000001"), // void black
				JagexColor.fromHex("#70001a"), // blood crimson
				JagexColor.fromHex("#1a1818"), // shadow metal
				JagexColor.fromHex("#393434")  // ash gray
			);
	itemDef.spriteTranslateX = 0;
	itemDef.spriteTranslateY = 0;
		break;
case 4910:

		itemDef.name = "Holy scythe of vitur";
		itemDef.modelId = 70749;
		itemDef.primaryMaleModel = 70748;
		itemDef.secondaryMaleModel = 70748;
		itemDef.primaryFemaleModel = 70747;	
		itemDef.secondaryFemaleModel = 70747;	
		itemDef.spriteScale = 1700;
		itemDef.spriteTranslateX=1;
				itemDef.spriteTranslateY=17;
						itemDef.spriteScale=2105;
								itemDef.spriteRoll=23;
										itemDef.spritePitch=327;
		break;
case 10846:
	ItemDefinition capews111 = ItemDefinition.forID(19640);
	itemDef.cloneFrom(capews111);
	itemDef.name = "Holy scythe of vitur ornament kit";

itemDef.rdc2 = 124;
	break;
case 10847:
	ItemDefinition capews1111 = ItemDefinition.forID(19640);
	itemDef.cloneFrom(capews1111);
	itemDef.name = "Holy ghrazi rapier ornament kit";

itemDef.rdc2 = 252925;
	break;
case 12301:
	ItemDefinition capews11111 = ItemDefinition.forID(42892);
	itemDef.cloneFrom(capews11111);
	itemDef.name = "Santa mask";
itemDef.oldschool = true;
itemDef.osrs = true;
itemDef.modifiedModelColors = new int[] {33030,28907,32906,32910,28787,14400,16433,15413,14395,10308};
itemDef.originalModelColors = new int[] {926,127,926,926,127,127,127,127,127,127};
itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
//itemDef.osrs = true;
break;
case 19791:
	itemDef.name = "<col=46B04A>Emperor brutal Whip";
	//itemDef.name = "Brutal whip";
	itemDef.modelId = 42260;
	itemDef.primaryMaleModel = 42261;
	itemDef.primaryFemaleModel = 42261;
	itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
	itemDef.spriteTranslateX = 0;//x
	itemDef.spriteTranslateY = -10;//yz
	itemDef.spritePitch = 1000;//rotationy
	itemDef.spriteRoll = 368;//rotationx
	itemDef.spriteScale = 1000;//zoom
	itemDef.originalModelColors = new int[1];
	itemDef.originalModelColors[0] = 78;
	itemDef.modifiedModelColors = new int[1];
	itemDef.modifiedModelColors[0] = 40;
	break;
case 19792:
	ItemDefinition empbattle1 = ItemDefinition.forID(7807);
	itemDef.cloneFrom(empbattle1);
itemDef.name = "<col=007BFF>Wealth avernic defender";
itemDef.modelId = 70387;
itemDef.primaryMaleModel = 70386;
itemDef.secondaryMaleModel = 70386;
itemDef.primaryFemaleModel = 70386;	
itemDef.secondaryFemaleModel = 70386;
itemDef.spriteScale = 1600;
itemDef.spriteTranslateX = 0;
itemDef.spriteTranslateY = 0;
itemDef.modifiedModelColors = new int[] {40};
itemDef.originalModelColors = new int[] {95};
itemDef.itemActions = new String[] {null, "Wield", null, null, "Drop"};
	break;
	//ARLO

case 9085:
itemDef.name = "<col=9662f4>Amethyst Vitur";
itemDef.modelId = 70385;
itemDef.primaryMaleModel = 70384;
itemDef.secondaryMaleModel = 70384;
itemDef.primaryFemaleModel = 70384;	
itemDef.secondaryFemaleModel = 70384;	
itemDef.spriteScale = 1700;
itemDef.spriteTranslateX=10;
itemDef.spriteTranslateY=0;
itemDef.spriteScale=3100;
itemDef.spriteRoll=500;
itemDef.spritePitch=300;
itemDef.modifiedModelColors = new int[] {40};
			
			itemDef.originalModelColors = new int[] {t2};
itemDef.itemActions = new String[] {null, "Wield", null, null, "Drop"};
	break;
case 9086:
	itemDef.name = "<col=9662f4>Amethyst brutal Whip";
	//itemDef.name = "Brutal whip";
	itemDef.modelId = 42260;
	itemDef.primaryMaleModel = 42261;
	itemDef.primaryFemaleModel = 42261;
	itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
	itemDef.spriteTranslateX = 0;//x
	itemDef.spriteTranslateY = -10;//yz
	itemDef.spritePitch = 1000;//rotationy
	itemDef.spriteRoll = 368;//rotationx
	itemDef.spriteScale = 1000;//zoom
	itemDef.originalModelColors = new int[1];
	itemDef.originalModelColors[0] = t2;
	itemDef.modifiedModelColors = new int[1];
	itemDef.modifiedModelColors[0] = 40;
	break;
case 9087:
	ItemDefinition vitur2 = ItemDefinition.forID(50997);
	itemDef.cloneFrom(vitur2);
	itemDef.modelId = 70380;
	itemDef.primaryMaleModel = 70379;
	itemDef.secondaryMaleModel = 70379;
	itemDef.primaryFemaleModel = 70379;
	itemDef.secondaryFemaleModel = 70379;
	itemDef.modifiedModelColors = new int[] {149,98,96,133};
	itemDef.originalModelColors = new int[] {t2,t2,t2,91};
	itemDef.name = "<col=9662f4>Amethyst Twisted bow";
	
itemDef.itemActions = new String[] {null, "Wield", null, null, "Drop"};
	break;
case 9088:
	   ItemDefinition nightmare2 = ItemDefinition.forID(50997);
		itemDef.cloneFrom(nightmare2);
		itemDef.name = "<col=9662f4>Amethyst nightmare staff";
		itemDef.modelId = 70377;
		itemDef.primaryMaleModel = 70378;
		itemDef.secondaryMaleModel = 70378;
		itemDef.primaryFemaleModel = 70378;
		itemDef.secondaryFemaleModel = 70378;
		itemDef.spriteScale = 1400;
		itemDef.modifiedModelColors = new int[] {160,139,141,10};
		itemDef.originalModelColors = new int[] {t2,t2,t2,t2};
	
		break;
		
case 9089:
itemDef.name = "<col=ff4d4d>M<col=ff944d>a<col=ffe44d>s<col=4dff4d>t<col=4da6ff>e<col=b84dff>r @whi@Scythe of vitur";
itemDef.modelId = 70385;
itemDef.primaryMaleModel = 70384;
itemDef.secondaryMaleModel = 70384;
itemDef.primaryFemaleModel = 70384;	
itemDef.secondaryFemaleModel = 70384;	
itemDef.spriteScale = 1700;
itemDef.spriteTranslateX=10;
itemDef.spriteTranslateY=0;
itemDef.spriteScale=3100;
itemDef.spriteRoll=500;
itemDef.spritePitch=300;
itemDef.modifiedModelColors = new int[] {40};
			
			itemDef.originalModelColors = new int[] {95};
itemDef.itemActions = new String[] {null, "Wield", null, null, "Drop"};
	break;
case 9090:
	itemDef.name = "<col=ff4d4d>M<col=ff944d>a<col=ffe44d>s<col=4dff4d>t<col=4da6ff>e<col=b84dff>r@whi@ brutal Whip";
	//itemDef.name = "Brutal whip";
	itemDef.modelId = 42260;
	itemDef.primaryMaleModel = 42261;
	itemDef.primaryFemaleModel = 42261;
	itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
	itemDef.spriteTranslateX = 0;//x
	itemDef.spriteTranslateY = -10;//yz
	itemDef.spritePitch = 1000;//rotationy
	itemDef.spriteRoll = 368;//rotationx
	itemDef.spriteScale = 1000;//zoom
	itemDef.originalModelColors = new int[1];
	itemDef.originalModelColors[0] = 95;
	itemDef.modifiedModelColors = new int[1];
	itemDef.modifiedModelColors[0] = 40;
	break;
case 9091:
	ItemDefinition vitur21 = ItemDefinition.forID(50997);
	itemDef.cloneFrom(vitur21);
	itemDef.modelId = 70380;
	itemDef.primaryMaleModel = 70379;
	itemDef.secondaryMaleModel = 70379;
	itemDef.primaryFemaleModel = 70379;
	itemDef.secondaryFemaleModel = 70379;
	itemDef.modifiedModelColors = new int[] {149,98,96,133};
	itemDef.originalModelColors = new int[] {95,95,95,91};
	itemDef.name = "<col=ff4d4d>M<col=ff944d>a<col=ffe44d>s<col=4dff4d>t<col=4da6ff>e<col=b84dff>r@whi@ Twisted bow";
	
itemDef.itemActions = new String[] {null, "Wield", null, null, "Drop"};
	break;
case 9092:
	   ItemDefinition nightmare21 = ItemDefinition.forID(50997);
		itemDef.cloneFrom(nightmare21);
		itemDef.name = "<col=ff4d4d>M<col=ff944d>a<col=ffe44d>s<col=4dff4d>t<col=4da6ff>e<col=b84dff>r@whi@ nightmare staff";
		itemDef.modelId = 70377;
		itemDef.primaryMaleModel = 70378;
		itemDef.secondaryMaleModel = 70378;
		itemDef.primaryFemaleModel = 70378;
		itemDef.secondaryFemaleModel = 70378;
		itemDef.spriteScale = 1400;
		itemDef.modifiedModelColors = new int[] {160,139,141,10};
		itemDef.originalModelColors = new int[] {95,95,95,95};
	
		break;
case 9076:
itemDef.name = "<col=3BC1FF>Azure Vitur";
itemDef.modelId = 70385;
itemDef.primaryMaleModel = 70384;
itemDef.secondaryMaleModel = 70384;
itemDef.primaryFemaleModel = 70384;	
itemDef.secondaryFemaleModel = 70384;	
itemDef.spriteScale = 1700;
itemDef.spriteTranslateX=10;
itemDef.spriteTranslateY=0;
itemDef.spriteScale=3100;
itemDef.spriteRoll=500;
itemDef.spritePitch=300;
itemDef.modifiedModelColors = new int[] {40};
			
			itemDef.originalModelColors = new int[] {116};
itemDef.itemActions = new String[] {null, "Wield", null, null, "Drop"};
	break;
case 9077:
	itemDef.name = "<col=3BC1FF>Azure brutal Whip";
	//itemDef.name = "Brutal whip";
	itemDef.modelId = 42260;
	itemDef.primaryMaleModel = 42261;
	itemDef.primaryFemaleModel = 42261;
	itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
	itemDef.spriteTranslateX = 0;//x
	itemDef.spriteTranslateY = -10;//yz
	itemDef.spritePitch = 1000;//rotationy
	itemDef.spriteRoll = 368;//rotationx
	itemDef.spriteScale = 1000;//zoom
	itemDef.originalModelColors = new int[1];
	itemDef.originalModelColors[0] = 116;
	itemDef.modifiedModelColors = new int[1];
	itemDef.modifiedModelColors[0] = 40;
	break;
case 9078:
	ItemDefinition vitur211 = ItemDefinition.forID(50997);
	itemDef.cloneFrom(vitur211);
	itemDef.modelId = 70380;
	itemDef.primaryMaleModel = 70379;
	itemDef.secondaryMaleModel = 70379;
	itemDef.primaryFemaleModel = 70379;
	itemDef.secondaryFemaleModel = 70379;
	itemDef.modifiedModelColors = new int[] {149,98,96,133};
	itemDef.originalModelColors = new int[] {116,116,116,91};
	itemDef.name = "<col=3BC1FF>Azure Twisted bow";
	
itemDef.itemActions = new String[] {null, "Wield", null, null, "Drop"};
	break;
case 9079:
	   ItemDefinition nightmare211 = ItemDefinition.forID(50997);
		itemDef.cloneFrom(nightmare211);
	itemDef.name = "<col=3BC1FF>Azure nightmare staff";
		itemDef.modelId = 70377;
		itemDef.primaryMaleModel = 70378;
		itemDef.secondaryMaleModel = 70378;
		itemDef.primaryFemaleModel = 70378;
		itemDef.secondaryFemaleModel = 70378;
		itemDef.spriteScale = 1400;
		itemDef.modifiedModelColors = new int[] {160,139,141,10};
		itemDef.originalModelColors = new int[] {116,116,116,116};
	
		break;
		
case 9060:
itemDef.name = "<col=E3498E>Heartpiercer Vitur";
itemDef.modelId = 70385;
itemDef.primaryMaleModel = 70384;
itemDef.secondaryMaleModel = 70384;
itemDef.primaryFemaleModel = 70384;	
itemDef.secondaryFemaleModel = 70384;	
itemDef.spriteScale = 1700;
itemDef.spriteTranslateX=10;
itemDef.spriteTranslateY=0;
itemDef.spriteScale=3100;
itemDef.spriteRoll=500;
itemDef.spritePitch=300;
itemDef.modifiedModelColors = new int[] {40};
			
			itemDef.originalModelColors = new int[] {157};
itemDef.itemActions = new String[] {null, "Wield", null, null, "Drop"};
	break;
case 9061:
	itemDef.name = "<col=E3498E>Heartpiercer brutal Whip";
	//itemDef.name = "Brutal whip";
	itemDef.modelId = 42260;
	itemDef.primaryMaleModel = 42261;
	itemDef.primaryFemaleModel = 42261;
	itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
	itemDef.spriteTranslateX = 0;//x
	itemDef.spriteTranslateY = -10;//yz
	itemDef.spritePitch = 1000;//rotationy
	itemDef.spriteRoll = 368;//rotationx
	itemDef.spriteScale = 1000;//zoom
	itemDef.originalModelColors = new int[1];
	itemDef.originalModelColors[0] = 157;
	itemDef.modifiedModelColors = new int[1];
	itemDef.modifiedModelColors[0] = 40;
	break;
case 9062:
	ItemDefinition scarvit = ItemDefinition.forID(50997);
	itemDef.cloneFrom(scarvit);
	itemDef.modelId = 70380;
	itemDef.primaryMaleModel = 70379;
	itemDef.secondaryMaleModel = 70379;
	itemDef.primaryFemaleModel = 70379;
	itemDef.secondaryFemaleModel = 70379;
	itemDef.modifiedModelColors = new int[] {149,98,96,133};
	itemDef.originalModelColors = new int[] {157,157,157,91};
	itemDef.name = "<col=E3498E>Heartpiercer Twisted bow";
	
itemDef.itemActions = new String[] {null, "Wield", null, null, "Drop"};
	break;
case 9063:
	   ItemDefinition scarletstaff = ItemDefinition.forID(50997);
		itemDef.cloneFrom(scarletstaff);
	itemDef.name = "<col=E3498E>Heartpiercer nightmare staff";
		itemDef.modelId = 70377;
		itemDef.primaryMaleModel = 70378;
		itemDef.secondaryMaleModel = 70378;
		itemDef.primaryFemaleModel = 70378;
		itemDef.secondaryFemaleModel = 70378;
		itemDef.spriteScale = 1400;
		itemDef.modifiedModelColors = new int[] {160,139,141,10};
		itemDef.originalModelColors = new int[] {157,157,157,157};
	
		break;
case 19793:
itemDef.name = "<col=46B04A>Emperor Vitur";
itemDef.modelId = 70385;
itemDef.primaryMaleModel = 70384;
itemDef.secondaryMaleModel = 70384;
itemDef.primaryFemaleModel = 70384;	
itemDef.secondaryFemaleModel = 70384;	
itemDef.spriteScale = 1700;
itemDef.spriteTranslateX=10;
itemDef.spriteTranslateY=0;
itemDef.spriteScale=3100;
itemDef.spriteRoll=500;
itemDef.spritePitch=300;
itemDef.modifiedModelColors = new int[] {40};
itemDef.originalModelColors = new int[] {78};
itemDef.itemActions = new String[] {null, "Wield", null, null, "Drop"};
	break;
case 19794:
	ItemDefinition empbattle11 = ItemDefinition.forID(50997);
	itemDef.cloneFrom(empbattle11);
	itemDef.modelId = 70380;
	itemDef.primaryMaleModel = 70379;
	itemDef.secondaryMaleModel = 70379;
	itemDef.primaryFemaleModel = 70379;
	itemDef.secondaryFemaleModel = 70379;
	itemDef.modifiedModelColors = new int[] {149,98,96,133};
	itemDef.originalModelColors = new int[] {78,78,78,91};
	itemDef.name = "<col=46B04A>Emperor Twisted bow";
	
itemDef.itemActions = new String[] {null, "Wield", null, null, "Drop"};
	break;
case 4908:
	itemDef.name = "Christmas Vitur (2025)";
	itemDef.modelId = 70385;
	itemDef.primaryMaleModel = 70384;
	itemDef.secondaryMaleModel = 70384;
	itemDef.primaryFemaleModel = 70384;	
	itemDef.secondaryFemaleModel = 70384;	
	itemDef.spriteScale = 1700;
	itemDef.spriteTranslateX=10;
	itemDef.spriteTranslateY=0;
	itemDef.spriteScale=3100;
	itemDef.spriteRoll=500;
	itemDef.spritePitch=300;
	itemDef.modifiedModelColors = new int[] {40};
	itemDef.originalModelColors = new int[] {126};
	itemDef.itemActions = new String[] {null, "Wield", null, null, "Drop"};
	break;
case 4909:
	itemDef.name = "X-mas ghrazi rapier";
	itemDef.modelId = 70737;
	itemDef.primaryMaleModel = 70736;
	itemDef.secondaryMaleModel = 70736;
	itemDef.primaryFemaleModel = 70735;	
	itemDef.secondaryFemaleModel = 70735;	
	itemDef.itemActions = new String[] {null, "Wield", null, null, "Drop"};
	itemDef.spriteTranslateX=5;
	itemDef.spriteTranslateY=-18;
	itemDef.spriteScale=2064;
	itemDef.spriteRoll=1603;
	itemDef.stackable = false;
	itemDef.notedTemplateId = -1;
	itemDef.spriteYaw=550;
	itemDef.spritePitch = 0;
	itemDef.rdc2 = 21544444;
	break;
case 4911:

	itemDef.name = "@pr3@Corrupted scythe of vitur";
	itemDef.modelId = 70746;
	itemDef.primaryMaleModel = 70745;
	itemDef.secondaryMaleModel = 70745;
	itemDef.primaryFemaleModel = 70744;	
	itemDef.secondaryFemaleModel = 70744;	
	itemDef.spriteTranslateX=1;
			itemDef.spriteTranslateY=17;
					itemDef.spriteScale=2105;
							itemDef.spriteRoll=23;
									itemDef.spritePitch=327;
	break;
case 4913:

	itemDef.name = "Scythe of vitur";
	itemDef.modelId = 70743;
	itemDef.primaryMaleModel = 70742;
	itemDef.secondaryMaleModel = 70742;
	itemDef.primaryFemaleModel = 70741;	
	itemDef.secondaryFemaleModel = 70741;	
	itemDef.spriteTranslateX=1;
			itemDef.spriteTranslateY=17;
					itemDef.spriteScale=2105;
							itemDef.spriteRoll=23;
									itemDef.spritePitch=327;
	break;
case 4912:

	itemDef.name = "Ghrazi rapier";
	itemDef.modelId = 70740;
	itemDef.primaryMaleModel = 70739;
	itemDef.secondaryMaleModel = 70739;
	itemDef.primaryFemaleModel = 70738;	
	itemDef.secondaryFemaleModel = 70738;	
	itemDef.spriteTranslateX=5;
			itemDef.spriteTranslateY=-18;
					itemDef.spriteScale=2064;
							itemDef.spriteRoll=1603;
									itemDef.spriteYaw=550;
									itemDef.spritePitch = 0;
									
	break;
	
case 4914:
itemDef.name = "Holy ghrazi rapier";
itemDef.modelId = 70737;
itemDef.primaryMaleModel = 70736;
itemDef.secondaryMaleModel = 70736;
itemDef.primaryFemaleModel = 70735;	
itemDef.secondaryFemaleModel = 70735;	
itemDef.itemActions = new String[] {null, "Wield", null, null, "Drop"};
itemDef.spriteTranslateX=5;
itemDef.spriteTranslateY=-18;
itemDef.spriteScale=2064;
itemDef.spriteRoll=1603;
itemDef.spriteYaw=550;
itemDef.spritePitch = 0;						
break;

case 4862:
itemDef.name = "Sanguinesti staff";
itemDef.modelId = 70734;
itemDef.primaryMaleModel = 70733;
itemDef.secondaryMaleModel = 70733;
itemDef.primaryFemaleModel = 70732;	
itemDef.secondaryFemaleModel = 70732;	
itemDef.itemActions = new String[] {null, "Wield", null, null, "Drop"};
itemDef.spriteTranslateX=-5;
itemDef.spriteTranslateY=3;
itemDef.spriteScale=2258;
itemDef.spriteRoll=1558;
itemDef.spritePitch=552;		
break;
case 4863:
itemDef.name = "Holy sanguinesti staff";
itemDef.modelId = 70731;
itemDef.primaryMaleModel = 70730;
itemDef.secondaryMaleModel = 70730;
itemDef.primaryFemaleModel = 70729;	
itemDef.secondaryFemaleModel = 70729;	
itemDef.itemActions = new String[] {null, "Wield", null, null, "Drop"};
itemDef.spriteTranslateX=-5;
itemDef.spriteTranslateY=3;
itemDef.spriteScale=2258;
itemDef.spriteRoll=1558;
itemDef.spritePitch=552;
break;

case 36245:
itemDef.name = "Avernic defender";
itemDef.modelId = 70725;
itemDef.primaryMaleModel = 70727;
itemDef.secondaryMaleModel = 70727;
itemDef.primaryFemaleModel = 70726;	
itemDef.secondaryFemaleModel = 70726;	
itemDef.itemActions = new String[] {null, "Wield", null, null, "Drop"};
itemDef.spriteTranslateX=8;
itemDef.spriteTranslateY=8;
itemDef.spriteScale=717;
itemDef.spriteRoll=256;
itemDef.spriteYaw=2047;
itemDef.spritePitch=498;
itemDef.oldschool = false;
itemDef.osrs = false;
break;
case 424:
	itemDef.name = "Super donator phoenix";
	//itemDef.name = "Pet Phoenix";
	//	itemDef2 = ItemDefinition.forID(12458);
		itemDef.modelId = 45412;
	
		itemDef.spriteScale = 6000;
		itemDef.groundActions = new String[] {null, null, "Take", null, null};
	itemDef.rdc2 = 456555555;
		itemDef.itemActions = new String[] {null, null, "Summon", null, "Drop"};
break;
case 12417:
	itemDef.name = "Extreme donator bulwark";
	//itemDef.name = "Pet Phoenix";
	//	itemDef2 = ItemDefinition.forID(12458);
		//itemDef.modelId = itemDef2.modelId;
	
	
		itemDef.groundActions = new String[] {null, null, "Take", null, null};
	//	itemDef.rdc2 = 25141;
		itemDef.itemActions = new String[] {null, null, "Summon", null, "Drop"};
break;
case 36246:
itemDef.name = "Ghommal's avernic defender";
itemDef.modelId = 70728;
itemDef.stackable = false;
itemDef.primaryMaleModel = 70724;
itemDef.secondaryMaleModel = 70724;
itemDef.primaryFemaleModel = 70723;	
itemDef.secondaryFemaleModel = 70723;	
itemDef.itemActions = new String[] {null, "Wield", null, null, "Drop"};
itemDef.spriteTranslateX=8;
itemDef.spriteTranslateY=8;
itemDef.spriteScale=717;
itemDef.spriteRoll=256;
itemDef.spriteYaw=2047;
itemDef.spritePitch=498;
itemDef.oldschool = false;
itemDef.osrs = false;
break;
	
case 16699:
		ItemDefinition virtus1 = ItemDefinition.forID(14014);
		itemDef.cloneFrom(virtus1);
				//itemDef.oldschool = false;
			//	itemDef.osrs = true;
				itemDef.name = "Lucky virtus mask";
				itemDef.modelId = 70806;
				itemDef.primaryMaleModel = 70805;
				itemDef.secondaryMaleModel = 70805;
				itemDef.primaryFemaleModel = 70804;	
				itemDef.secondaryFemaleModel = 70804;	
				
				itemDef.spriteScale = 800;
				itemDef.spriteRoll =0;
				itemDef.spritePitch = 15;
			itemDef.spriteTranslateX = 0;
			itemDef.spriteTranslateY = -5;
			ItemDefinition.recolorSplitFive(itemDef, 
					JagexColor.fromHex("#1a1818"), // dark charcoal
					JagexColor.fromHex("#000001"), // void black
					JagexColor.fromHex("#512288"), // blood crimson
					JagexColor.fromHex("#1a1818"), // shadow metal
					JagexColor.fromHex("#393434")  // ash gray
				);
				break;
		case 16084:
		ItemDefinition virtus2 = ItemDefinition.forID(14015);
		itemDef.cloneFrom(virtus2);
				//itemDef.oldschool = false;
			//	itemDef.osrs = true;
				itemDef.name = "Lucky virtus robe top";
				itemDef.modelId = 70803;
				itemDef.primaryMaleModel = 70802;
				itemDef.secondaryMaleModel = 70802;
				itemDef.primaryFemaleModel = 70801;	
				itemDef.secondaryFemaleModel = 70801;	
				itemDef.spriteScale = 1513;
				//itemDef.spriteRoll =1670;
				//itemDef.spritePitch = 100;
			itemDef.spriteTranslateX = 1;
			itemDef.spriteTranslateY = -8;
			ItemDefinition.recolorSplitFive(itemDef, 
					JagexColor.fromHex("#1a1818"), // dark charcoal
					JagexColor.fromHex("#000001"), // void black
					JagexColor.fromHex("#512288"), // blood crimson
					JagexColor.fromHex("#1a1818"), // shadow metal
					JagexColor.fromHex("#393434")  // ash gray
				);
				break;
		case 16200:
		ItemDefinition virtus3 = ItemDefinition.forID(14016);
		itemDef.cloneFrom(virtus3);
				//itemDef.oldschool = false;
			//	itemDef.osrs = true;
				itemDef.name = "Lucky virtus robe bottom";
				itemDef.modelId = 70800;
				itemDef.primaryMaleModel = 70799;
				itemDef.secondaryMaleModel = 70799;
				itemDef.primaryFemaleModel = 70798;	
				itemDef.secondaryFemaleModel = 70798;	
				itemDef.spriteScale = 1700;
				//itemDef.spriteRoll =186;
//				itemDef.spritePitch = 344;
			itemDef.spriteTranslateX = 0;
			itemDef.spriteTranslateY = 0;
			ItemDefinition.recolorSplitFive(itemDef, 
					JagexColor.fromHex("#1a1818"), // dark charcoal
					JagexColor.fromHex("#000001"), // void black
					JagexColor.fromHex("#512288"), // blood crimson
					JagexColor.fromHex("#1a1818"), // shadow metal
					JagexColor.fromHex("#393434")  // ash gray
				);
				break;
				
		case 15917:
			ItemDefinition pernix3 = ItemDefinition.forID(14014);
			itemDef.cloneFrom(pernix3);
					//itemDef.oldschool = false;
				//	itemDef.osrs = true;
					itemDef.name = "Lucky pernix cowl";
					itemDef.modelId = 70797;
					itemDef.primaryMaleModel = 70796;
					itemDef.secondaryMaleModel = 70796;
					itemDef.primaryFemaleModel = 70795;	
					itemDef.secondaryFemaleModel = 70795;	
					
					itemDef.spriteScale = 620;
					itemDef.spriteRoll =0;
					itemDef.spritePitch = 15;
				itemDef.spriteTranslateX = 0;
				itemDef.spriteTranslateY = 0;
				ItemDefinition.recolorSplitFive(itemDef, 
						JagexColor.fromHex("#1a1818"), // dark charcoal
						JagexColor.fromHex("#000001"), // void black
						JagexColor.fromHex("#512288"), // blood crimson
						JagexColor.fromHex("#1a1818"), // shadow metal
						JagexColor.fromHex("#393434")  // ash gray
					);
					break;
			case 16016:
			ItemDefinition pernix22 = ItemDefinition.forID(14015);
			itemDef.cloneFrom(pernix22);
					//itemDef.oldschool = false;
				//	itemDef.osrs = true;
					itemDef.name = "Lucky pernix body";
					itemDef.modelId = 70794;
					itemDef.primaryMaleModel = 70793;
					itemDef.secondaryMaleModel = 70793;
					itemDef.primaryFemaleModel = 70792;	
					itemDef.secondaryFemaleModel = 70792;	
					itemDef.spriteScale = 1513;
					//itemDef.spriteRoll =1670;
					//itemDef.spritePitch = 100;
				itemDef.spriteTranslateX = 1;
				itemDef.spriteTranslateY = -8;
				ItemDefinition.recolorSplitFive(itemDef, 
						JagexColor.fromHex("#1a1818"), // dark charcoal
						JagexColor.fromHex("#000001"), // void black
						JagexColor.fromHex("#512288"), // blood crimson
						JagexColor.fromHex("#1a1818"), // shadow metal
						JagexColor.fromHex("#393434")  // ash gray
					);
					break;
			case 15928:
			ItemDefinition pernox4 = ItemDefinition.forID(14016);
			itemDef.cloneFrom(pernox4);
					//itemDef.oldschool = false;
				//	itemDef.osrs = true;
					itemDef.name = "Lucky pernix chaps";
					itemDef.modelId = 70791;
					itemDef.primaryMaleModel = 70790;
					itemDef.secondaryMaleModel = 70790;
					itemDef.primaryFemaleModel = 70789;	
					itemDef.secondaryFemaleModel = 70789;	
					itemDef.spriteScale = 1700;
					//itemDef.spriteRoll =186;
//					itemDef.spritePitch = 344;
				itemDef.spriteTranslateX = 0;
				itemDef.spriteTranslateY = 10;
				ItemDefinition.recolorSplitFive(itemDef, 
						JagexColor.fromHex("#1a1818"), // dark charcoal
						JagexColor.fromHex("#000001"), // void black
						JagexColor.fromHex("#512288"), // blood crimson
						JagexColor.fromHex("#1a1818"), // shadow metal
						JagexColor.fromHex("#393434")  // ash gray
					);
					break;
		
			case 15808:
				ItemDefinition bandoshield = ItemDefinition.forID(4151);
				itemDef.cloneFrom(bandoshield);
				itemDef.name = "Bandos warshield";
				itemDef.modelId = 70782;
				itemDef.primaryMaleModel = 70781;
				itemDef.secondaryMaleModel = 70781;
				itemDef.primaryFemaleModel = 70781;	
				itemDef.secondaryFemaleModel = 70781;	
				itemDef.spriteScale = 1542;
				itemDef.spriteRoll = 187;
				itemDef.spritePitch = 249;
				
				itemDef.itemActions = new String[] {null, "Wield", null, null, "Drop"};

				   break;
			case 4880:
				ItemDefinition bandoshield1 = ItemDefinition.forID(34880);
				itemDef.cloneFrom(bandoshield1);
				itemDef.name = "Dharok's full helm (x)";
				itemDef.modelId = 70506;//70780;
				itemDef.primaryMaleModel = 70505;//70779;
				itemDef.secondaryMaleModel = 70505;
				itemDef.primaryFemaleModel = 70504;//70778;	
				itemDef.secondaryFemaleModel = 70504;
			//	itemDef.rdc2 = 51818;
				itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
//itemDef.osrs = true;
				break;
			case 4886:
				itemDef.name = "Dharok's greataxe (x)";
				itemDef.modelId = 70497;//70776;
				itemDef.primaryMaleModel = 70496;//70775;
				itemDef.secondaryMaleModel = 70496;
				itemDef.primaryFemaleModel = 70496;	
				itemDef.secondaryFemaleModel = 70496;	
				itemDef.itemActions = new String[] {null, "Wield", null, null, "Drop"};
			//	itemDef.rdc2 = 51818;
				break;
			case 4892:
				itemDef.name = "Dharok's platebody (x)";
				itemDef.modelId = 70503;//70774;
				itemDef.primaryMaleModel = 70502;//70773;
				itemDef.secondaryMaleModel = 70502;
				itemDef.primaryFemaleModel = 70501;//70772;	
				itemDef.secondaryFemaleModel = 70501;	
				itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
//itemDef.rdc2 = 51818;
				break;
			
			
			case 4898:
				itemDef.name = "Dharok's platelegs (x)";
				itemDef.modelId = 70500;//70771;
				itemDef.primaryMaleModel = 70499;//70770;
				itemDef.secondaryMaleModel = 70499;
				itemDef.primaryFemaleModel = 70498;//70769;	
				itemDef.secondaryFemaleModel = 70498;	
				itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
				//itemDef.rdc2 = 51818;
				break;
			case 32749:
				
				ItemDefinition zen1 = ItemDefinition.forID(49547);
				itemDef.cloneFrom(zen1);
				itemDef.name = zen1.name;
				itemDef.modelId = 70720;
				itemDef.primaryMaleModel = 70719;
				itemDef.secondaryMaleModel = 70719;
				itemDef.primaryFemaleModel = 70718;	
				itemDef.secondaryFemaleModel = 70718;	
				itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};

				itemDef.oldschool = false;
				itemDef.osrs = false;
				break;
			case 32750:
				ItemDefinition zen2 = ItemDefinition.forID(49544);
				itemDef.cloneFrom(zen2);
				itemDef.name = zen2.name;
				itemDef.modelId = 70717;
				itemDef.notedTemplateId = zen2.notedTemplateId;
				itemDef.noteInfoId = zen2.noteInfoId;
				itemDef.primaryMaleModel = 70716;
				itemDef.secondaryMaleModel = 70716;
				itemDef.primaryFemaleModel = 70715;	
				itemDef.secondaryFemaleModel = 70715;
				
				itemDef.spriteScale = 990;
				itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};

				itemDef.oldschool = false;
				itemDef.osrs = false;
				break;
			case 32751:
				
				ItemDefinition zen3 = ItemDefinition.forID(49553);
				itemDef.cloneFrom(zen3);
				itemDef.name = zen3.name;
				itemDef.rdc2 = 6594712;
				itemDef.name = "Amulet of torture (collector)";
				break;
			case 607:
				itemDef.rdc2 = 295555;
				break;
		
case 32752:

itemDef.name = "Void ranger helm (or)";
itemDef.modelId = 70437;
itemDef.primaryMaleModel = 70436;
itemDef.secondaryMaleModel = 70436;
itemDef.primaryFemaleModel = 70435;	
itemDef.secondaryFemaleModel = 70435;	
itemDef.spriteTranslateX=1;
itemDef.spriteTranslateY=-1;
itemDef.spriteScale=620;
itemDef.spriteRoll=188;
itemDef.spritePitch=88;
itemDef.oldschool = false;
itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
itemDef.osrs = false;
break;

case 32753:
itemDef.name = "Void melee helm (or)";
itemDef.modelId = 70434;
itemDef.primaryMaleModel = 70433;
itemDef.secondaryMaleModel = 70433;
itemDef.primaryFemaleModel = 70432;	
itemDef.secondaryFemaleModel = 70432;	
itemDef.spriteTranslateX=4;
itemDef.spriteTranslateY=-5;
itemDef.spriteScale=720;
itemDef.spriteRoll=201;
itemDef.spritePitch=69;
itemDef.oldschool = false;
itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
itemDef.osrs = false;
break;

case 32754:
itemDef.name = "Void mage helm (or)";
itemDef.modelId = 70431;
itemDef.primaryMaleModel = 70430;
itemDef.secondaryMaleModel = 70430;
itemDef.primaryFemaleModel = 70429;	
itemDef.secondaryFemaleModel = 70429;	
itemDef.spriteTranslateX=1;
itemDef.spriteTranslateY=5;
itemDef.spriteScale=919;
itemDef.spriteRoll=1660;
itemDef.spritePitch=429;
itemDef.oldschool = false;
itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
itemDef.osrs = false;
break;
case 16127:
			itemDef.name = "Lucky @pr3@Zamorak godsword";
			itemDef.modelId = 70762;
			itemDef.primaryMaleModel = 70761;
			itemDef.secondaryMaleModel = 70761;
			itemDef.primaryFemaleModel = 70761;	
			itemDef.secondaryFemaleModel = 70761;	
			itemDef.itemActions = new String[] {null, "Wield", null, null, "Drop"};
			   //ItemDefinition.recolorSplitHalf(itemDef, green, olive);
			//   ItemDefinition.recolorSplitThirds(itemDef, red, black, maroon);
			  itemDef.spritePitch = 1161;
			 itemDef.spriteRoll = 192;
itemDef.spriteScale = 1628;
itemDef.spriteTranslateX = 0;
itemDef.spriteTranslateY = 0;
			break;
		case 16129:
			itemDef.name = "Lucky @pr3@Bandos godsword";
			itemDef.modelId = 70766;
			itemDef.primaryMaleModel = 70765;
			itemDef.secondaryMaleModel = 70765;
			itemDef.primaryFemaleModel = 70765;	
			itemDef.secondaryFemaleModel = 70765;	
		//	   ItemDefinition.recolorSplitThirds(itemDef, brown, black, olive);

			itemDef.itemActions = new String[] {null, "Wield", null, null, "Drop"};
		
			  itemDef.spritePitch = 1161;
			 itemDef.spriteRoll = 192;
itemDef.spriteScale = 1628;
itemDef.spriteTranslateX = 25;
itemDef.spriteTranslateY = -10;
			break;
		case 16128:
			itemDef.name = "Lucky @pr3@Saradomin godsword";
			itemDef.modelId = 70764;
			itemDef.primaryMaleModel = 70763;
			itemDef.secondaryMaleModel = 70763;
			itemDef.primaryFemaleModel = 70763;	
			itemDef.secondaryFemaleModel = 70763;	
			 //  ItemDefinition.recolorSplitThirds(itemDef, yellow, black, orange);

			itemDef.itemActions = new String[] {null, "Wield", null, null, "Drop"};
		
			  itemDef.spritePitch = 1161;
			 itemDef.spriteRoll = 192;
itemDef.spriteScale = 1628;
itemDef.spriteTranslateX = 0;
itemDef.spriteTranslateY = 0;
			break;
		case 16130:
			itemDef.name = "Lucky @pr3@Armadyl godsword";
			itemDef.modelId = 70768;
			itemDef.primaryMaleModel = 70767;
			itemDef.secondaryMaleModel = 70767;
			itemDef.primaryFemaleModel = 70767;	
			itemDef.secondaryFemaleModel = 70767;	
		///	   ItemDefinition.recolorSplitThirds(itemDef, lblue, black, dblue);

			itemDef.itemActions = new String[] {null, "Wield", null, null, "Drop"};
			  itemDef.spritePitch = 1161;
				 itemDef.spriteRoll = 192;
itemDef.spriteScale = 1628;
itemDef.spriteTranslateX = 0;
itemDef.spriteTranslateY = 0;
			break;
case 32755:
itemDef.name = "Void knight top (or)";
itemDef.modelId = 70428;
itemDef.primaryMaleModel = 70427;
itemDef.secondaryMaleModel = 70426;
itemDef.primaryFemaleModel = 70425;	
itemDef.secondaryFemaleModel = 70424;	
itemDef.spriteTranslateY=3;
itemDef.spriteScale=919;
itemDef.spritePitch=459;
itemDef.oldschool = false;
itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
itemDef.osrs = false;
break;

case 32756:
itemDef.name = "Void knight robe (or)";
itemDef.modelId = 70423;
itemDef.primaryMaleModel = 70422;
itemDef.secondaryMaleModel = 70422;
itemDef.primaryFemaleModel = 70421;	
itemDef.secondaryFemaleModel = 70421;	
itemDef.spriteScale=2022;
itemDef.spritePitch=408;
itemDef.spriteTranslateY=9;
itemDef.oldschool = false;
itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
itemDef.osrs = false;
break;

case 32757:
	ItemDefinition voidd = ItemDefinition.forID(38842);
	itemDef.cloneFrom(voidd);
itemDef.name = "Void knight gloves (or)";
itemDef.oldschool = true;
itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
itemDef.osrs = true;
itemDef.rdc2 = 561;
break;
case 19785:
	ItemDefinition voidd1 = ItemDefinition.forID(43072);
	itemDef.cloneFrom(voidd1);
	itemDef.oldschool = true;
	itemDef.osrs = true;
	break;
case 8842:
	ItemDefinition voidd11 = ItemDefinition.forID(38842);
	itemDef.cloneFrom(voidd11);
	itemDef.oldschool = true;
	itemDef.osrs = true;
	break;
case 19786:
	ItemDefinition voidd2 = ItemDefinition.forID(43073);
	itemDef.cloneFrom(voidd2);
	itemDef.oldschool = true;
	itemDef.osrs = true;
	break;
	
case 32758:
itemDef.name = "Elite void top (or)";
itemDef.modelId = 70420;
itemDef.primaryMaleModel = 70419;
itemDef.secondaryMaleModel = 70418;
itemDef.primaryFemaleModel = 70417;	
itemDef.secondaryFemaleModel = 70416;	
itemDef.spriteScale=1221;
itemDef.spritePitch=459;
itemDef.oldschool = false;
itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
itemDef.osrs = false;
break;

case 32759:
itemDef.name = "Elite void robe (or)";
itemDef.modelId = 70415;
itemDef.primaryMaleModel = 70414;
itemDef.secondaryMaleModel = 70414;
itemDef.primaryFemaleModel = 70413;	
itemDef.secondaryFemaleModel = 70413;	
itemDef.spriteScale=2105;
itemDef.spriteTranslateY=-1;
itemDef.spritePitch=525;
itemDef.oldschool = false;
itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
itemDef.osrs = false;
break;
case 18581:
itemDef.name = "Valentine crossbow (2026)";
itemDef.modelId = 70370;
itemDef.primaryMaleModel = 70371;
itemDef.secondaryMaleModel = 70371;
itemDef.primaryFemaleModel = 70369;	
itemDef.secondaryFemaleModel = 70369;	
itemDef.spriteScale=926;
itemDef.spriteTranslateY=3;
itemDef.spritePitch=432;
itemDef.spriteRoll = 258;
itemDef.oldschool = false;
itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
itemDef.osrs = false;
break;


		
case 13456:
ItemDefinition armahelm1 = ItemDefinition.forID(41828);
itemDef.cloneFrom(armahelm1);
		//itemDef.oldschool = false;
	//	itemDef.osrs = true;
		itemDef.name = "@pr2@Armadyl chestplate (or)";
		itemDef.modelId = 70837;
		itemDef.primaryMaleModel = 70836;
		itemDef.secondaryMaleModel = 70836;
		itemDef.primaryFemaleModel = 70835;	
		itemDef.spriteTranslateX=-3;
				itemDef.spriteTranslateY=6;
						itemDef.spriteScale=1494;
								itemDef.spritePitch=453;
		break;
case 16014:
ItemDefinition aramchest2 = ItemDefinition.forID(41828);
itemDef.cloneFrom(aramchest2);
		//itemDef.oldschool = false;
	//	itemDef.osrs = true;
		itemDef.name = "@pr3@Lucky armadyl chestplate";
		itemDef.modelId = 70821;
		itemDef.primaryMaleModel = 70820;
		itemDef.secondaryMaleModel = 70820;
		itemDef.primaryFemaleModel = 70819;	
		itemDef.secondaryFemaleModel = 70819;	
		itemDef.spriteTranslateX=-3;
				itemDef.spriteTranslateY=6;
						itemDef.spriteScale=1494;
								itemDef.spritePitch=453;
		break;
case 13457:
	 ItemDefinition armahelm11 = ItemDefinition.forID(41830);
		itemDef.cloneFrom(armahelm11);
	////	itemDef.oldschool = false;
	//	itemDef.osrs = true;
		itemDef.name = "@pr2@Armadyl chainskirt (or)";
		itemDef.modelId = 70834;
		itemDef.primaryMaleModel = 70833;
		itemDef.secondaryMaleModel = 70833;
		itemDef.primaryFemaleModel = 70832;	
		itemDef.spriteTranslateX=-1;
				itemDef.spriteTranslateY=0;
						itemDef.spriteScale=1829;
								itemDef.spriteRoll=2036;
										itemDef.spritePitch=555;
		break;
case 15926:
	 ItemDefinition armjo2 = ItemDefinition.forID(41830);
		itemDef.cloneFrom(armjo2);
	////	itemDef.oldschool = false;
	//	itemDef.osrs = true;
		itemDef.name = "@pr3@Lucky armadyl chainskirt";
		itemDef.modelId = 70818;
		itemDef.primaryMaleModel = 70817;
		itemDef.secondaryMaleModel = 70817;
		itemDef.primaryFemaleModel = 70816;	
		itemDef.secondaryFemaleModel = 70816;	
		itemDef.spriteTranslateX=0;
				itemDef.spriteTranslateY=0;
						itemDef.spriteScale=1829;
								itemDef.spriteRoll=2036;
										itemDef.spritePitch=555;
		break;
		   case 13460:
				 ItemDefinition bandos2 = ItemDefinition.forID(41836);
					itemDef.cloneFrom(bandos2);
					//itemDef.oldschool = false;
					//itemDef.osrs = true;
				//	itemDef.name = "Enraged Bandos boots";
					   itemDef.name = "@pr2@Bandos boots (or)";
					   itemDef.modelId = 70858;
					   itemDef.primaryMaleModel = 70857;
					   itemDef.primaryFemaleModel = 70856;	  
					
					break;
		   case 16263:
				 ItemDefinition bootband = ItemDefinition.forID(41836);
					itemDef.cloneFrom(bootband);
					//itemDef.oldschool = false;
					//itemDef.osrs = true;
				//	itemDef.name = "Enraged Bandos boots";
					   itemDef.name = "@pr3@Lucky bandos boots";
					   itemDef.modelId = 70858;
					   itemDef.primaryMaleModel = 70857;
					   itemDef.primaryFemaleModel = 70856;	 
					   itemDef.spriteRoll = 75;
					   itemDef.rdc2 = 255121;
					
					break;
		   case 13451:
				 ItemDefinition godsword = ItemDefinition.forID(50370);
					itemDef.cloneFrom(godsword);
					itemDef.oldschool = false;
					itemDef.osrs = true;
					 itemDef.name = "@pr2@Bandos godsword (or)";
					break;
		   case 13453:
				 ItemDefinition kril1 = ItemDefinition.forID(50374);
					itemDef.cloneFrom(kril1);
					itemDef.oldschool = false;
					itemDef.osrs = true;
					itemDef.name = "@pr2@Zamorak godsword (or)";
					
					break;
		   case 13454:
				 ItemDefinition krilspea = ItemDefinition.forID(41824);
					itemDef.cloneFrom(krilspea);
					itemDef.oldschool = false;
					itemDef.osrs = true;
				itemDef.name = "@pr2@K'ril spear";
					itemDef.modifiedModelColors = new int[] {86,78};
					itemDef.originalModelColors = new int[] {10,10};
					break;
		   case 13449:
				 ItemDefinition krilstaff = ItemDefinition.forID(41791);
					itemDef.cloneFrom(krilstaff);
					itemDef.oldschool = false;
					itemDef.osrs = true;
			itemDef.name = "@pr2@Staff of k'ril";
					itemDef.modifiedModelColors = new int[] {16582,16578,61,43117};
					itemDef.originalModelColors = new int[] {10,10,10,10};
					break;
		   case 13452:
				 ItemDefinition sargs = ItemDefinition.forID(50372);
					itemDef.cloneFrom(sargs);
					itemDef.oldschool = false;
					itemDef.osrs = true;
					itemDef.name = "@pr2@Saradomin godsword (or)";
				//	itemDef.modifiedModelColors = new int[] {7393,8788,8650};
				//	itemDef.originalModelColors = new int[] {10,10,10};
					break;
		   case 13461:
				 ItemDefinition sarasword = ItemDefinition.forID(41838);
					itemDef.cloneFrom(sarasword);
					itemDef.oldschool = false;
					itemDef.osrs = true;
				itemDef.name = "@pr2@Zilyana sword";
					itemDef.modifiedModelColors = new int[] {8514,8788,8650,43086};
					itemDef.originalModelColors = new int[] {10,10,10,10};
					break;
		   case 14363:
		 ItemDefinition zilyana = ItemDefinition.forID(837);
				itemDef.cloneFrom(zilyana);
			//		itemDef.oldschool = false;
			//		itemDef.osrs = true;
				itemDef.spriteScale = 1500;
					itemDef.name = "@pr2@Zilyana crossbow";
					itemDef.modelId = 67833;
					itemDef.primaryMaleModel = 67832;
					itemDef.secondaryMaleModel = 67832;
					itemDef.primaryFemaleModel = 67832;
					itemDef.secondaryFemaleModel = 67832;
					itemDef.rdc2 = 9955;
				
					break;
		   case 16329:
			   ItemDefinition saracross1 = ItemDefinition.forID(50997);
				itemDef.cloneFrom(saracross1);
				itemDef.name = "Party twisted bow";
				itemDef.modelId = 70380;
				itemDef.primaryMaleModel = 70379;
				itemDef.secondaryMaleModel = 70379;
				itemDef.primaryFemaleModel = 70379;
				itemDef.secondaryFemaleModel = 70379;
				itemDef.modifiedModelColors = new int[] {149,98,96,43086};
				itemDef.originalModelColors = new int[] {95,95,95,10};
				break;
		   case 84:
			   ItemDefinition saracross11 = ItemDefinition.forID(50997);
				itemDef.cloneFrom(saracross11);
				itemDef.name = "@pr3@Corrupt nightmare staff";
				itemDef.modelId = 70377;
				itemDef.primaryMaleModel = 70378;
				itemDef.secondaryMaleModel = 70378;
				itemDef.primaryFemaleModel = 70378;
				itemDef.secondaryFemaleModel = 70378;
				itemDef.spriteScale = 1400;
				itemDef.modifiedModelColors = new int[] {160,139,141,43086};
				itemDef.originalModelColors = new int[] {40,40,40,10};
			
				break;
		   case 85:
			   ItemDefinition ermpnightmare = ItemDefinition.forID(50997);
				itemDef.cloneFrom(ermpnightmare);
				itemDef.name = "<col=46B04A>Emperor nightmare staff";
				itemDef.modelId = 70377;
				itemDef.primaryMaleModel = 70378;
				itemDef.secondaryMaleModel = 70378;
				itemDef.primaryFemaleModel = 70378;
				itemDef.secondaryFemaleModel = 70378;
				itemDef.spriteScale = 1400;
				itemDef.modifiedModelColors = new int[] {160,139,141,10};
				itemDef.originalModelColors = new int[] {78,78,78,78};
			
				break;
		   case 8090:
			   ItemDefinition saracross111 = ItemDefinition.forID(1419);
				itemDef.cloneFrom(saracross111);
				itemDef.name = "Party s'cion scythe";
				itemDef.modelId = 70376;
				itemDef.primaryMaleModel = 70375;
				itemDef.secondaryMaleModel = 70375;
				itemDef.primaryFemaleModel = 70375;
				itemDef.secondaryFemaleModel = 70375;
				itemDef.spriteScale = 2300;
				itemDef.modifiedModelColors = new int[] {121,112,44,43086};
				itemDef.originalModelColors = new int[] {59,209,209,209};
			
				break;
		   case 8091:
			   ItemDefinition dfdscion = ItemDefinition.forID(1419);
				itemDef.cloneFrom(dfdscion);
				itemDef.name = "Party s'cion scythe";
				itemDef.modelId = 70376;
				itemDef.primaryMaleModel = 70375;
				itemDef.secondaryMaleModel = 70375;
				itemDef.primaryFemaleModel = 70375;
				itemDef.secondaryFemaleModel = 70375;
				itemDef.spriteScale = 2300;
				itemDef.modifiedModelColors = new int[] {121,112,44,43086};
				itemDef.originalModelColors = new int[] {86,209,209,209};
			
				break;
		   case 13450:
				 ItemDefinition aramdylgs = ItemDefinition.forID(41802);
					itemDef.cloneFrom(aramdylgs);
					itemDef.oldschool = false;
					itemDef.osrs = true;
				itemDef.name = "@pr2@Armadyl godsword (or)";
					itemDef.modifiedModelColors = new int[] {43328,41265,41257,43072,43059};
					itemDef.originalModelColors = new int[] {10,10,10,10,10};
					break;
		
		   case 13898:
		   case 13886:
		   case 13892:
			   itemDef.rdc2 = 32546575;
			break;
			
case 18095:
itemDef.name = "@pr2@Claws of callisto";
itemDef.modelId = 70522;
itemDef.itemActions = new String[] {null, null, null, null, "Drop"};
itemDef.spriteTranslateX=-1;
itemDef.spriteTranslateY=-5;
itemDef.spriteScale=1067;
itemDef.spriteRoll=1269;
itemDef.spritePitch=416;
break;
case 18097:
itemDef.name = "@pr2@Skull of vet'ion";
itemDef.modelId = 70521;
itemDef.itemActions = new String[] {null, null, null, null, "Drop"};
itemDef.spriteTranslateX=3;
itemDef.spriteTranslateY=-93;
itemDef.spriteScale=1151;
itemDef.spriteRoll=114;
itemDef.spritePitch=240;
break;
case 18093:
itemDef.name = "@pr2@Fangs of venenatis";
itemDef.modelId = 70520;
itemDef.itemActions = new String[] {null, null, null, null, "Drop"};
itemDef.spriteTranslateX=-1;
itemDef.spriteTranslateY=-3;
itemDef.spriteScale=1014;
itemDef.spriteRoll=1269;
itemDef.spritePitch=416;
break;
case 19639:
	itemDef.name ="Upgrade fragments (SWAP TO GP)";
	 itemDef.itemActions = new String[5];
		
	   itemDef.itemActions = new String[] { null, null, null, null, "Drop" };
	  itemDef.itemActions[3] = "SWAP-INTO-GOLD";

	itemDef.rdc2 = 218154555;
break;
case 2572:
case 42785:
	   itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
break;
case 50790:
	 ItemDefinition ringo = ItemDefinition.forID(49538);
		itemDef.cloneFrom(ringo);
	itemDef.name= "Ring of wealth (x)";
	itemDef.spriteScale = 780;
	itemDef.modifiedModelColors = new int[] {3008,5056};
	itemDef.originalModelColors = new int[] {48088,49829};
	   itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};

	break;
case 49556:
itemDef.name= "Monkey attachment";
	itemDef.modifiedModelColors = new int[] {16,8,12};
	itemDef.originalModelColors = new int[] {0,0,0};
	   itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};

	break;

case 20427:
	 ItemDefinition cox1 = ItemDefinition.forID(34850);
		itemDef.cloneFrom(cox1);
	
itemDef.name = "Chambers of Xeric key - <col=a59468>Common";
itemDef.rdc2 = 10;
		break;
case 34075:
	itemDef.name = "Holiday wish";
	 ItemDefinition spo = ItemDefinition.forID(36199);
		itemDef.cloneFrom(spo);
		itemDef.rdc2= 2244;
		itemDef.spriteId = 23043; // what id is 32x32? let me make one reeal quickyyyy	
		break;
case 20428:
	 ItemDefinition cox2 = ItemDefinition.forID(34850);
		itemDef.cloneFrom(cox2);
	
itemDef.name = "Chambers of Xeric key - <col=d4cbaa>Uncommon";
itemDef.rdc2 = 950;
		break;
case 20429:
	 ItemDefinition cox3 = ItemDefinition.forID(34850);
		itemDef.cloneFrom(cox3);
	
itemDef.name = "Chambers of Xeric key - <col=fceb58>Rare";
itemDef.rdc2 = 324;
		break;
		
case 11797:

	
itemDef.name = "Sanctum of Permafrost key - <col=a59468>Common";
itemDef.rdc2 = 32214;
		break;
case 11798:
	
	
itemDef.name = "Sanctum of Permafrost key - <col=d4cbaa>Uncommon";
itemDef.rdc2 = 32214;
		break;
case 11796:
	
itemDef.name = "Sanctum of Permafrost - <col=fceb58>Rare";
itemDef.rdc2 = 32214;
		break;
		//
case 20430:
	 ItemDefinition cox111 = ItemDefinition.forID(38867);
		itemDef.cloneFrom(cox111);
	
itemDef.name = "Theatre of Blood key - <col=a59468>Common";
itemDef.rdc2 = 10;
		break;
case 20431:
	 ItemDefinition cox211 = ItemDefinition.forID(38867);
		itemDef.cloneFrom(cox211);
	
itemDef.name = "Theatre of Blood key - <col=d4cbaa>Uncommon";
itemDef.rdc2 = 950;
		break;
case 20432:
	 ItemDefinition cox311 = ItemDefinition.forID(38867);
		itemDef.cloneFrom(cox311);
	
itemDef.name = "Theatre of Blood key - <col=fceb58>Rare";
itemDef.rdc2 = 324;
		break;
case 50724:
	itemDef.spriteId = 6618; //
	   itemDef.itemActions = new String[] { "Invigorate", null, null, null, "Drop" };

	break;
case 17993:
	itemDef.modelId = 70722;
	itemDef.name = "Blighted vengeance sack (i)";
	   itemDef.itemActions = new String[] { "Cast-spell", null, null, null, "Drop" };
	   itemDef.spriteId = 6624;
			   break; //
case 6057:
itemDef.name = "Blighted vengeance sack";
itemDef.itemActions = new String[] { "Cast-spell", null, null, null, "Drop" };

itemDef.modelId = 70722;
itemDef.spriteTranslateX=3;
itemDef.spritePitch=61;
itemDef.spriteRoll=400;
itemDef.spriteScale=650;
itemDef.spriteTranslateY = 0;
itemDef.spriteYaw = 0;
itemDef.modifiedModelColors = new int[] {30784,25664};
itemDef.originalModelColors = new int[] {20677,17572};
	   break;
	   
case 35010:
	ItemDefinition imbuedh = ItemDefinition.forID(50724);
	itemDef.cloneFrom(imbuedh);
		
			itemDef.name = "Sharpened Heart";
			itemDef.rdc2 = 29592;
			itemDef.spriteId = 6619; //
			   itemDef.itemActions = new String[] { "Invigorate", null, null, null, "Drop" };
			break;
case 13654:
	itemDef.itemActions = new String[] {"Convert-all",null, null, null, "Drop"};
break;
case 13166:
ItemDefinition Ttoph = ItemDefinition.forID(13101);
itemDef.cloneFrom(Ttoph);
itemDef.rdc2 = 8218;
break;
case 13794:
ItemDefinition Ttoph1 = ItemDefinition.forID(13101);
itemDef.cloneFrom(Ttoph1);
itemDef.rdc2 = 681888;
break;
case 6345:
ItemDefinition topg3 = ItemDefinition.forID(13101);
itemDef.cloneFrom(topg3);
itemDef.rdc2 = 525252525;
break;
case 6375:
ItemDefinition Ttoph11 = ItemDefinition.forID(13101);
itemDef.cloneFrom(Ttoph11);
itemDef.rdc2 = 21841;
break;
case 6355:
ItemDefinition topg32 = ItemDefinition.forID(13101);
itemDef.cloneFrom(topg32);
itemDef.name = "Gilded top hat";
itemDef.rdc2 = 8905;
break;
case 3751:
	ItemDefinition topg321 = ItemDefinition.forID(33751);
	itemDef.cloneFrom(topg321);
	itemDef.oldschool = true;
	break;
case 35011:
	ItemDefinition imbuedh1 = ItemDefinition.forID(50724);
	itemDef.cloneFrom(imbuedh1);
		
			itemDef.name = "Ferocious Heart";
			itemDef.spriteId = 6620; //

			itemDef.rdc2 = 7462;
			   itemDef.itemActions = new String[] { "Invigorate", null, null, null, "Drop" };

			break;
case 35008:
	ItemDefinition imbuedh11 = ItemDefinition.forID(50724);
	itemDef.cloneFrom(imbuedh11);
		
			itemDef.name = "Imbued Heart (i)";
			itemDef.spriteId = 6621; //
			   itemDef.itemActions = new String[] { "Invigorate", null, null, null, "Drop" };

		//	itemDef.rdc2 = 373463;
			break;
case 35009:
	ItemDefinition imbueeg = ItemDefinition.forID(50724);
	itemDef.cloneFrom(imbueeg);
		
			itemDef.name = "Sharpened Heart (i)";
			itemDef.spriteId = 6622; //
			   itemDef.itemActions = new String[] { "Invigorate", null, null, null, "Drop" };

			itemDef.rdc2 = 29592;
			break;
case 35012:
	ItemDefinition imbueg = ItemDefinition.forID(50724);
	itemDef.cloneFrom(imbueg);
		
			itemDef.name = "Ferocious Heart (i)";
			itemDef.spriteId = 6623; //
			   itemDef.itemActions = new String[] { "Invigorate", null, null, null, "Drop" };

			itemDef.rdc2 = 7462;
			break;
case 35402: // Imbued Heart ID
	ItemDefinition imbueg1 = ItemDefinition.forID(50724);
	itemDef.cloneFrom(imbueg1);
		
			itemDef.name = "Black Heart (i)";
			itemDef.spriteId = 6630; //
			   itemDef.itemActions = new String[] { "Invigorate", null, null, null, "Drop" };

			itemDef.rdc2 = 7462;
    break;
case 34952:
itemDef.name = "Eclipse moon helm";
itemDef.modelId = 70485;
itemDef.primaryMaleModel = 70484;
itemDef.secondaryMaleModel = 70484;
itemDef.primaryFemaleModel = 70483;	
itemDef.secondaryFemaleModel = 70483;	
itemDef.spriteTranslateX=-3;
itemDef.spriteScale=757;
itemDef.spriteRoll=263;
itemDef.spriteTranslateY=20;
itemDef.spritePitch=264;
itemDef.oldschool = false;
itemDef.osrs = false;
break;
case 34964:
itemDef.name = "Eclipse moon chestplate";
itemDef.modelId = 70482;
itemDef.primaryMaleModel = 70481;
itemDef.secondaryMaleModel = 70481;
itemDef.primaryFemaleModel = 70480;	
itemDef.secondaryFemaleModel = 70480;	
itemDef.spriteTranslateX=-1;
itemDef.spriteScale=1104;
itemDef.spritePitch=552;
itemDef.oldschool = false;
itemDef.osrs = false;
break;
case 34970:
itemDef.name = "Eclipse moon tassets";
itemDef.modelId = 70479;
itemDef.primaryMaleModel = 70478;
itemDef.secondaryMaleModel = 70478;
itemDef.primaryFemaleModel = 70477;	
itemDef.secondaryFemaleModel = 70477;	
itemDef.spriteTranslateY=9;
itemDef.spriteScale=1622;
itemDef.spritePitch=539;
itemDef.spriteYaw=2027;
itemDef.oldschool = false;
itemDef.osrs = false;
break;
case 34958:
itemDef.name = "Eclipse atlatl";
itemDef.modelId = 70476;
itemDef.primaryMaleModel = 70475;
itemDef.secondaryMaleModel = 70475;
itemDef.primaryFemaleModel = 70475;	
itemDef.secondaryFemaleModel = 70475;	
itemDef.spriteTranslateX=6;
itemDef.spriteTranslateY=2;
itemDef.spriteScale=1283;
itemDef.spriteRoll=180;
itemDef.spritePitch=288;
itemDef.oldschool = false;
itemDef.osrs = false;
break;
case 35628: // base
    itemDef.name = "Atlatl dart";
    itemDef.modelId = 70473;
    itemDef.spriteTranslateX = 1;
    itemDef.spriteTranslateY = 12;
    itemDef.spriteScale = 1732;
    itemDef.spriteRoll = 2001;
    itemDef.spritePitch = 342;
    itemDef.oldschool = false;
    itemDef.osrs = false;

    itemDef.stackable = true;
    itemDef.stackAmounts = new int[] { 1, 2, 3, 4, 5 };
    itemDef.stackIDs    = new int[] { 35628, 35629, 35630, 35631, 35632 };
    break;

case 35629:
    itemDef.name = "Atlatl dart";
    itemDef.modelId = 70472;
    itemDef.spriteTranslateX = 1;
    itemDef.spriteTranslateY = 12;
    itemDef.spriteScale = 1732;
    itemDef.spriteRoll = 2001;
    itemDef.spritePitch = 342;
    itemDef.oldschool = false;
    itemDef.osrs = false;
    itemDef.stackable = true; // keep true on variants too
    break;

case 35630:
    itemDef.name = "Atlatl dart";
    itemDef.modelId = 70471;
    itemDef.spriteTranslateX = 1;
    itemDef.spriteTranslateY = 12;
    itemDef.spriteScale = 1732;
    itemDef.spriteRoll = 2001;
    itemDef.spritePitch = 342;
    itemDef.oldschool = false;
    itemDef.osrs = false;
    itemDef.stackable = true;
    break;

case 35631:
    itemDef.name = "Atlatl dart";
    itemDef.modelId = 70470;
    itemDef.spriteTranslateX = 1;
    itemDef.spriteTranslateY = 12;
    itemDef.spriteScale = 1732;
    itemDef.spriteRoll = 2001;
    itemDef.spritePitch = 342;
    itemDef.oldschool = false;
    itemDef.osrs = false;
    itemDef.stackable = true;
    break;

case 35632:
    itemDef.name = "Atlatl dart";
    itemDef.modelId = 70469;
    itemDef.spriteTranslateX = 1;
    itemDef.spriteTranslateY = 12;
    itemDef.spriteScale = 1732;
    itemDef.spriteRoll = 2001;
    itemDef.spritePitch = 342;
    itemDef.oldschool = false;
    itemDef.osrs = false;
    itemDef.stackable = true;
    break;
case 34856:
itemDef.name = "Blue moon helm";
itemDef.modelId = 70468;
itemDef.primaryMaleModel = 70467;
itemDef.secondaryMaleModel = 70467;
itemDef.primaryFemaleModel = 70466;	
itemDef.secondaryFemaleModel = 70466;	
itemDef.spriteTranslateX=-3;
itemDef.spriteScale=757;
itemDef.spriteRoll=263;
itemDef.spriteTranslateY=20;
itemDef.spritePitch=264;
itemDef.oldschool = false;
itemDef.osrs = false;
break;
case 34868:
itemDef.name = "Blue moon chestplate";
itemDef.modelId = 70465;
itemDef.primaryMaleModel = 70464;
itemDef.secondaryMaleModel = 70464;
itemDef.primaryFemaleModel = 70463;	
itemDef.secondaryFemaleModel = 70463;	
itemDef.spriteTranslateX=1;
itemDef.spriteTranslateY=3;
itemDef.spriteScale=1232;
itemDef.spritePitch=518;
itemDef.oldschool = false;
itemDef.osrs = false;
break;
case 34874:
itemDef.name = "Blue moon tassets";
itemDef.modelId = 70462;
itemDef.primaryMaleModel = 70461;
itemDef.secondaryMaleModel = 70461;
itemDef.primaryFemaleModel = 70460;	
itemDef.secondaryFemaleModel = 70460;	
itemDef.spriteScale=1480;
itemDef.spritePitch=498;
itemDef.oldschool = false;
itemDef.osrs = false;
break;
case 34862:
itemDef.name = "Blue moon spear";
itemDef.modelId = 70459;
itemDef.primaryMaleModel = 70458;
itemDef.secondaryMaleModel = 70458;
itemDef.primaryFemaleModel = 70457;	
itemDef.secondaryFemaleModel = 70457;	
itemDef.spriteTranslateX=3;
itemDef.spriteTranslateY=5;
itemDef.spriteScale=1941;
itemDef.spriteRoll=1569;
itemDef.spritePitch=542;
itemDef.oldschool = false;
itemDef.osrs = false;
break;
case 34976:
itemDef.name = "Blood moon helm";
itemDef.modelId = 70456;
itemDef.primaryMaleModel = 70455;
itemDef.secondaryMaleModel = 70455;
itemDef.primaryFemaleModel = 70454;	
itemDef.secondaryFemaleModel = 70454;	
itemDef.spriteTranslateX=6;
itemDef.spriteScale=724;
itemDef.spriteRoll=186;
itemDef.spritePitch=198;
itemDef.spriteTranslateY=-32;
itemDef.oldschool = false;
itemDef.osrs = false;
break;
case 34988:
itemDef.name = "Blood moon chestplate";
itemDef.modelId = 70450;
itemDef.primaryMaleModel = 70449;
itemDef.secondaryMaleModel = 70449;
itemDef.primaryFemaleModel = 70448;	
itemDef.secondaryFemaleModel = 70448;	
itemDef.spriteTranslateX=1;
itemDef.spriteTranslateY=3;
itemDef.spriteScale=1232;
itemDef.spritePitch=518;
itemDef.oldschool = false;
itemDef.osrs = false;
break;
case 34994:
itemDef.name = "Blood moon tassets";
itemDef.modelId = 70453;
itemDef.primaryMaleModel = 70452;
itemDef.secondaryMaleModel = 70452;
itemDef.primaryFemaleModel = 70451;	
itemDef.secondaryFemaleModel = 70451;	
itemDef.spriteTranslateX=0;
itemDef.spriteTranslateY=3;
itemDef.spriteScale=1678;
itemDef.spriteRoll=0;
itemDef.spritePitch=559;
itemDef.oldschool = false;
itemDef.osrs = false;
break;
case 34982:
itemDef.name = "Dual macuahuitl";
itemDef.modelId = 70447;
itemDef.primaryMaleModel = 70446;
itemDef.secondaryMaleModel = 70446;
itemDef.primaryFemaleModel = 70445;	
itemDef.secondaryFemaleModel = 70445;	
itemDef.spriteTranslateX=3;
itemDef.spriteTranslateY=5;
itemDef.spriteScale=1941;
itemDef.spriteRoll=1569;
itemDef.spritePitch=542;
itemDef.oldschool = false;
itemDef.osrs = false;
break;

case 43126:
itemDef.name = "Lightbearer";
itemDef.modelId = 70444;
itemDef.primaryMaleModel = 70444;
itemDef.secondaryMaleModel = 70444;
itemDef.primaryFemaleModel = 70444;	
itemDef.secondaryFemaleModel = 70444;	
itemDef.spriteTranslateX=2;
itemDef.spriteTranslateY=-3;
itemDef.spriteScale=830;
itemDef.spriteRoll=135;
itemDef.spriteYaw=2024;
itemDef.spritePitch=322;
itemDef.oldschool = false;
itemDef.osrs = false;
break;
case 43127:
itemDef.name = "Frostbearer";
itemDef.modelId = 70444;
itemDef.primaryMaleModel = 70444;
itemDef.secondaryMaleModel = 70444;
itemDef.primaryFemaleModel = 70444;	
itemDef.secondaryFemaleModel = 70444;	
itemDef.spriteTranslateX=2;
itemDef.spriteTranslateY=-3;
itemDef.spriteScale=830;
itemDef.spriteRoll=135;
itemDef.spriteYaw=2024;
itemDef.spritePitch=322;
itemDef.oldschool = false;
itemDef.rdc2 = 5465412;
itemDef.osrs = false;
break;
case 36605:
itemDef.name = "Osmumten's fang (or)";
itemDef.modelId = 70443;
itemDef.primaryMaleModel = 70442;
itemDef.secondaryMaleModel = 70442;
itemDef.primaryFemaleModel = 70441;	
itemDef.secondaryFemaleModel = 70441;	
itemDef.spriteTranslateX=3;
itemDef.spriteTranslateY=-7;
itemDef.spriteScale=1888;
itemDef.spriteRoll=1603;
itemDef.spriteYaw=552;
itemDef.spritePitch = 0;
itemDef.oldschool = false;
itemDef.osrs = false;
break;
case 36607:
itemDef.name = "Osmumten's fang";
itemDef.modelId = 70440;
itemDef.primaryMaleModel = 70439;
itemDef.secondaryMaleModel = 70439;
itemDef.primaryFemaleModel = 70438;	
itemDef.secondaryFemaleModel = 70438;	
itemDef.spriteTranslateX=2;
itemDef.spriteTranslateY=20;
itemDef.spriteScale=1598;
itemDef.spriteRoll=1500;
itemDef.spriteYaw=0;
itemDef.spritePitch=319;
itemDef.oldschool = false;
itemDef.osrs = false;
break;

case 4494:
    itemDef.name = "Polypore staff";
    itemDef.modelId = 13426; // <-- replace with correct polypore model
    itemDef.primaryMaleModel = 13417;
    itemDef.secondaryMaleModel = 13417;
    itemDef.primaryFemaleModel = 13417;
    itemDef.secondaryFemaleModel = 13417;

    itemDef.spriteTranslateX = 0;
    itemDef.spriteTranslateY = 8;
    itemDef.spriteScale = 3750;
    itemDef.spriteRoll = 1454;
    itemDef.spriteYaw = 0;
    itemDef.spritePitch = 997;

  

    itemDef.oldschool = false;
    itemDef.osrs = false;
break;


	}
		return false;

}
}
