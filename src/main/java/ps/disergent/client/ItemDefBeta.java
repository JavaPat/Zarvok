package ps.disergent.client;


public class ItemDefBeta {
	
	//colours @written empo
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
	public static boolean get(ItemDefinition itemDef) {
		   switch (itemDef.id) {
		   case 51726:
			   itemDef.name = "Skilling dust";
			   itemDef.itemActions = new String[] {"convert", null, null, null, "Drop"};

			   break;
case 37511:
ItemDefinition Santa1 = ItemDefinition.forID(31050);
itemDef.cloneFrom(Santa1);
itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
itemDef.name = "Red Santa hat";
itemDef.modifiedModelColors  = new int[] {933, 10351};
itemDef.originalModelColors= new int[] {red, white};
break;
case 6500:
	itemDef.spriteScale = 1800;
	break;
case 34155:
	itemDef.spriteScale = 900;
	break;
case 37512:
ItemDefinition santa2 = ItemDefinition.forID(31050);
itemDef.cloneFrom(santa2);
itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
itemDef.name = "Green Santa hat";
itemDef.modifiedModelColors  = new int[] {933, 10351};
itemDef.originalModelColors= new int[] {green, white};
break;

	
case 37513:
ItemDefinition santa3 = ItemDefinition.forID(31050);
itemDef.cloneFrom(santa3);
itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
itemDef.name = "Royal blue Santa hat";
itemDef.modifiedModelColors  = new int[] {933, 10351};
itemDef.originalModelColors= new int[] {dblue, white};
break;

case 34184:
	itemDef.name = "ToN Common key";
	itemDef.rdc2 =25929;
	break;
	
case 37514:
ItemDefinition santa4 = ItemDefinition.forID(31050);
itemDef.cloneFrom(santa4);
itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
itemDef.name = "Blue santa hat";
itemDef.modifiedModelColors  = new int[] {933, 10351};
itemDef.originalModelColors= new int[] {lblue, white};
break;
case 50445:
ItemDefinition capes = ItemDefinition.forID(51295);
itemDef.cloneFrom(capes);
itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
itemDef.name = "Infernal cape (melee)";
itemDef.modifiedModelColors  = new int[] {59,5056,5066,924,3005,6635};
itemDef.originalModelColors= new int[] {80,black,black,red,black,black};
break;

case 50455:
ItemDefinition capes1 = ItemDefinition.forID(51295);
itemDef.cloneFrom(capes1);
itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
itemDef.name = "Infernal cape (ranged)";
itemDef.modifiedModelColors  = new int[] {59,5056,5066,924,3005,6635};
itemDef.originalModelColors= new int[] {81,black,black,green,black,black};
break;
case 2378:
ItemDefinition capes11 = ItemDefinition.forID(43302);
itemDef.cloneFrom(capes11);
itemDef.name = "Wildy key";
itemDef.oldschool = true;
itemDef.osrs = true;

itemDef.itemActions = new String[] {null, null, null, null, "Drop"};
break;
case 50459:
	ItemDefinition capews1 = ItemDefinition.forID(1052);
	itemDef.cloneFrom(capews1);
	itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
	itemDef.name = "Cape of Cataclysm";
	itemDef.modelId = 70404;
	itemDef.primaryMaleModel = 70403;
	itemDef.secondaryMaleModel = 70403;
	itemDef.primaryFemaleModel = 70403;	
	itemDef.secondaryFemaleModel = 70403;	
	itemDef.spriteScale = 1600;
	itemDef.spriteRoll = 900;
	itemDef.modifiedModelColors  = new int[] {40,5056,5066,924,3005,6635};
	itemDef.originalModelColors= new int[] {140,purple,black,purple,black,purple};
	itemDef.oldschool = false;
	itemDef.osrs = false;

	break;
case 50461:
	ItemDefinition dfk = ItemDefinition.forID(1052);
	itemDef.cloneFrom(dfk);
	itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
	itemDef.name = "Tokhaar-infernal cape";
	itemDef.modelId = 70402;
	itemDef.primaryMaleModel = 70401;
	itemDef.secondaryMaleModel = 70401;
	itemDef.primaryFemaleModel = 70401;	
	itemDef.secondaryFemaleModel = 70401;	
	itemDef.spriteScale = 1600;
	itemDef.spriteRoll = 900;
	itemDef.modifiedModelColors  = new int[] {52,5056,5066,924,920,916};
	itemDef.originalModelColors= new int[] {59,purple,black,purple,black,purple};
	itemDef.oldschool = false;
	itemDef.osrs = false;

	break;
case 1359:
	ItemDefinition axeee = ItemDefinition.forID(36739);
	itemDef.cloneFrom(axeee);
	itemDef.name = "Progressive axe";
	itemDef.modifiedModelColors  = new int[] {37,1467,924};
	itemDef.originalModelColors= new int[] {910,100,80};
	itemDef.oldschool = true;
	itemDef.osrs = true;
	break;
case 1275:
	ItemDefinition piockaxe = ItemDefinition.forID(41920);
	itemDef.cloneFrom(piockaxe);
	itemDef.name = "Progressive pickaxe";
	itemDef.modifiedModelColors  = new int[] {45,935,924};
	itemDef.originalModelColors= new int[] {910,100,80};
	itemDef.oldschool = true;
	itemDef.osrs = true;
	break;
case 9470:
	itemDef.modifiedModelColors  = new int[] {119,103,127,111};
	itemDef.originalModelColors= new int[] {10171,10171,10171,10171};
	break;
case 6666:
	ItemDefinition flipper = ItemDefinition.forID(36666);
	itemDef.cloneFrom(flipper);
	itemDef.modifiedModelColors  = new int[] {11171,11175,14102};
	itemDef.originalModelColors= new int[] {10171,10171,10131};
	itemDef.oldschool = true;
	itemDef.osrs = true;
	break;
case 6665:
	ItemDefinition flipper1 = ItemDefinition.forID(36665);
	itemDef.cloneFrom(flipper1);
	itemDef.modifiedModelColors  = new int[] {11169,11171,11175,11051,10142,10927};
	itemDef.originalModelColors= new int[] {10161,10171,10161,10171,10161,10171};
	itemDef.oldschool = true;
	itemDef.osrs = true;
	break;
case 6739:
	ItemDefinition axeee1 = ItemDefinition.forID(36739);
	itemDef.cloneFrom(axeee1);
	itemDef.name = "Advanced axe";
	itemDef.modifiedModelColors  = new int[] {37,1467,924};
	itemDef.originalModelColors= new int[] {80,10171,10171};
	itemDef.oldschool = true;
	itemDef.osrs = true;
	break;

case 15259:
	ItemDefinition piockaxe1 = ItemDefinition.forID(41920);
	itemDef.cloneFrom(piockaxe1);
	itemDef.name = "Advanced pickaxe";
	itemDef.modifiedModelColors  = new int[] {45,935,924};
	itemDef.originalModelColors= new int[] {80,10171,10171};
	itemDef.oldschool = true;
	itemDef.osrs = true;
	break;
case 4587:
	itemDef.name = "Starter scimitar";
	ItemDefinition dbd10 = ItemDefinition.forID(50000);
	itemDef.cloneFrom(dbd10);
	itemDef.oldschool = true;
	itemDef.osrs = true;
	itemDef.itemActions = new String[] {null, "Wield", null, null, "Drop"};
	itemDef.modifiedModelColors  = new int[] {37,935,933,7114};
	itemDef.originalModelColors= new int[] {910,100,80,50};
	break;//
case 4278:
case 4279:
case 4281:
	ItemDefinition capews11 = ItemDefinition.forID(31961);
	itemDef.cloneFrom(capews11);
	itemDef.name = "Holiday-token";
	
//	itemDef.modifiedModelColors  = new int[] {6453,5543,6457,6573};
	itemDef.itemActions = new String[] {null, null, null, null, "Drop"};
	itemDef.rdc2 = 142245;
	itemDef.spriteScale = 900;
//	itemDef.originalModelColors= new int[] {red,red,red,lblue};
	break;

case 9005:
	ItemDefinition fancybootsosrs = ItemDefinition.forID(39005);
	itemDef.cloneFrom(fancybootsosrs);
	itemDef.osrs  =true;
	break;
case 5359:
	itemDef.name = "Elite Serenic legs";
//	itemDef.inventoryOptions = new String[] { null, "Wear", null, null, "Drop" };
	itemDef.modelId = 39821;
	itemDef.primaryMaleModel = 39822;
	itemDef.primaryMaleModel = 39822;
//	itemDef.modelOffset1 = 0;
//	itemDef.modelOffset2 = 0;
//	itemDef.modelRotation1 = 500;
//	itemDef.modelRotation2 = 0;
//	itemDef.modelZoom = 1900;
//	itemDef.rdc2 = 98006;
	break;
case 8190:
ItemDefinition staffcape = ItemDefinition.forID(2054);
itemDef.cloneFrom(staffcape);
itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
itemDef.modelId = 70412;
itemDef.primaryMaleModel = 70411;
itemDef.primaryFemaleModel = 70411;
itemDef.modifiedModelColors  = new int[] {941,921,55};
itemDef.originalModelColors= new int[] {purple,black,140};
itemDef.name = "<img=12> Developer wings";
break;

case 8192:
ItemDefinition staffcape1 = ItemDefinition.forID(2054);
itemDef.cloneFrom(staffcape1);
itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
itemDef.modelId = 70412;
itemDef.primaryMaleModel = 70411;

itemDef.primaryFemaleModel = 70411;
itemDef.modifiedModelColors  = new int[] {941,921,55};
itemDef.originalModelColors= new int[] {green,black,135};
itemDef.name = "<img=17> Global moderator wings";
break;
case 8193:
ItemDefinition staffcape11 = ItemDefinition.forID(2054);
itemDef.cloneFrom(staffcape11);
itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
itemDef.modelId = 70412;
itemDef.primaryMaleModel = 70411;
itemDef.primaryFemaleModel = 70411;
itemDef.modifiedModelColors  = new int[] {941,921,55};
itemDef.originalModelColors= new int[] {yellow,black,128};
itemDef.name = "<img=10> Administrator wings";
break;
case 8194:
ItemDefinition staffcape111 = ItemDefinition.forID(2054);
itemDef.cloneFrom(staffcape111);
itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
itemDef.modelId = 70412;
itemDef.primaryMaleModel = 70411;
itemDef.primaryFemaleModel = 70411;
itemDef.modifiedModelColors  = new int[] {941,921,55};
itemDef.originalModelColors= new int[] {grey,black,138};
itemDef.name = "<img=9> Moderator wings";
break;
case 8195:
ItemDefinition staffcape1111 = ItemDefinition.forID(2054);
itemDef.cloneFrom(staffcape1111);
itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
itemDef.modelId = 70412;
itemDef.primaryMaleModel = 70411;
itemDef.primaryFemaleModel = 70411;
itemDef.modifiedModelColors  = new int[] {941,921,55};
itemDef.originalModelColors= new int[] {red,black,139};
itemDef.name = "<img=11> Owner wings";
break;
case 8196:
ItemDefinition staffcape11111 = ItemDefinition.forID(51295);
itemDef.cloneFrom(staffcape11111);
itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
itemDef.modelId = 70412;
itemDef.primaryMaleModel = 70411;
itemDef.primaryFemaleModel = 70411;
itemDef.modifiedModelColors  = new int[] {941,921,55};
itemDef.originalModelColors= new int[] {brown,black,177};
itemDef.name = "Trial wings";
break;

case 19331:
	 itemDef.modelId = 70493;
	 itemDef.primaryMaleModel = 70494;
	 itemDef.primaryFemaleModel = 70494;
	 break;
case 37510:
	itemDef.name = "Golden rock cake";
	itemDef.rdc2 = 2615;
	break;
case 4700:
	ItemDefinition caped = ItemDefinition.forID(14022);
	itemDef.cloneFrom(caped);
	 itemDef.modelId = 70492;
	 itemDef.primaryMaleModel = 70492;
	 itemDef.primaryFemaleModel = 70492;
	 itemDef.spriteScale = 1900;
	 itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
	 itemDef.modifiedModelColors  = new int[] {98};
	
	itemDef.originalModelColors= new int[] {60};
	 break;
case 50457:
ItemDefinition capews = ItemDefinition.forID(51295);
itemDef.cloneFrom(capews);
itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
itemDef.name = "Infernal cape (magic)";
itemDef.modifiedModelColors  = new int[] {59,5056,5066,924,3005,6635};
itemDef.originalModelColors= new int[] {82,black,black,dblue,black,black};
break;
case 6570:
	itemDef.name = "Fire cape";
ItemDefinition capwes1 = ItemDefinition.forID(36570);
itemDef.cloneFrom(capwes1);
itemDef.oldschool = true;
itemDef.osrs = true;
	  itemDef.itemActions[3] = "<col=C3C0B2>Swap-for-tokkul";
break;
case 50449:
	itemDef.name = "Fire cape (melee)";
ItemDefinition capes111 = ItemDefinition.forID(36570);
itemDef.cloneFrom(capes111);
itemDef.oldschool = true;
itemDef.osrs = true;
itemDef.modifiedModelColors  = new int[] {40,924};
itemDef.originalModelColors= new int[] {40,black};
break;
case 50451:
	itemDef.name = "Fire cape (ranged)";
ItemDefinition capes1111 = ItemDefinition.forID(36570);
itemDef.cloneFrom(capes1111);
itemDef.oldschool = true;
itemDef.osrs = true;
itemDef.modifiedModelColors  = new int[] {40,924};
itemDef.originalModelColors= new int[] {40,black};
break;
case 50453:
	itemDef.name = "Fire cape (magic)";
ItemDefinition capes11111 = ItemDefinition.forID(36570);
itemDef.cloneFrom(capes11111);
itemDef.oldschool = true;
itemDef.osrs = true;
itemDef.modifiedModelColors  = new int[] {40,924};
itemDef.originalModelColors= new int[] {40,black};
break;
case 37515:
ItemDefinition sant5 = ItemDefinition.forID(31050);
itemDef.cloneFrom(sant5);
itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
itemDef.name = "Indigo santa hat";
itemDef.modifiedModelColors  = new int[] {933, 10351};
itemDef.originalModelColors= new int[] {indigo, white};
break;

case 37516:
ItemDefinition ant5 = ItemDefinition.forID(31050);
itemDef.cloneFrom(ant5);
itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
itemDef.name = "Orange santa hat";
itemDef.modifiedModelColors  = new int[] {933, 10351};
itemDef.originalModelColors= new int[] {orange, white};
break;

case 37517:
ItemDefinition ant6 = ItemDefinition.forID(31050);
itemDef.cloneFrom(ant6);
itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
itemDef.name = "Yellow santa hat";
itemDef.modifiedModelColors  = new int[] {933, 10351};
itemDef.originalModelColors= new int[] {yellow, white};
break;

case 37518:
ItemDefinition nt7 = ItemDefinition.forID(31050);
itemDef.cloneFrom(nt7);
itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
itemDef.name = "Purple santa hat";
itemDef.modifiedModelColors  = new int[] {933, 10351};
itemDef.originalModelColors= new int[] {purple, white};
break;

case 37519:
ItemDefinition nt8 = ItemDefinition.forID(31050);
itemDef.cloneFrom(nt8);
itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
itemDef.name = "Grey santa hat";
itemDef.modifiedModelColors  = new int[] {933, 10351};
itemDef.originalModelColors= new int[] {grey, white};
break;

case 37520:
ItemDefinition nt9 = ItemDefinition.forID(31050);
itemDef.cloneFrom(nt9);
itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
itemDef.name = "Maroon santa hat";
itemDef.modifiedModelColors  = new int[] {933, 10351};
itemDef.originalModelColors= new int[] {maroon, white};
break;

case 37521:
ItemDefinition t10 = ItemDefinition.forID(31050);
itemDef.cloneFrom(t10);
itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
itemDef.name = "Black santa hat";
itemDef.modifiedModelColors  = new int[] {933, 10351};
itemDef.originalModelColors= new int[] {black, white};
break;

case 37522:
ItemDefinition t101 = ItemDefinition.forID(31050);
itemDef.cloneFrom(t101);
itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
itemDef.name = "Olive santa hat";
itemDef.modifiedModelColors  = new int[] {933, 10351};
itemDef.originalModelColors= new int[] {olive, white};
break;

case 37523:
ItemDefinition t11 = ItemDefinition.forID(31050);
itemDef.cloneFrom(t11);
itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
itemDef.name = "Cyan santa hat";
itemDef.modifiedModelColors  = new int[] {933, 10351};
itemDef.originalModelColors= new int[] {cyan, white};
break;

case 37524:
ItemDefinition t12 = ItemDefinition.forID(31050);
itemDef.cloneFrom(t12);
itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
itemDef.name = "Pink santa hat";
itemDef.modifiedModelColors  = new int[] {933, 10351};
itemDef.originalModelColors= new int[] {pink, white};
break;


case 37525:
ItemDefinition t13 = ItemDefinition.forID(31050);
itemDef.cloneFrom(t13);
itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
itemDef.name = "Lime santa hat";
itemDef.modifiedModelColors  = new int[] {933, 10351};
itemDef.originalModelColors= new int[] {lime, white};
break;

case 37526:
ItemDefinition t15 = ItemDefinition.forID(31050);
itemDef.cloneFrom(t15);
itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
itemDef.name = "White santa hat";
itemDef.modifiedModelColors  = new int[] {933, 10351};
itemDef.originalModelColors= new int[] {white, white};
break;

case 37527:
ItemDefinition t16 = ItemDefinition.forID(31050);
itemDef.cloneFrom(t16);
itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
itemDef.name = "brown santa hat";
itemDef.modifiedModelColors  = new int[] {933, 10351};
itemDef.originalModelColors= new int[] {brown, white};
break;
// hween mask
case 37528:
ItemDefinition hw1 = ItemDefinition.forID(31053);
itemDef.cloneFrom(hw1);
itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
itemDef.name = "Red h'ween mask";
itemDef.modifiedModelColors  = new int[] {926, 10351};
itemDef.originalModelColors= new int[] {red, white};
break;

case 37529:
ItemDefinition he2 = ItemDefinition.forID(31053);
itemDef.cloneFrom(he2);
itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
itemDef.name = "Green h'ween mask";
itemDef.modifiedModelColors  = new int[] {926, 10351};
itemDef.originalModelColors= new int[] {green, white};
break;

case 37530:
ItemDefinition he3 = ItemDefinition.forID(31053);
itemDef.cloneFrom(he3);
itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
itemDef.name = "Royal blue h'ween mask";
itemDef.modifiedModelColors  = new int[] {926, 10351};
itemDef.originalModelColors= new int[] {dblue, white};
break;


case 37531:
ItemDefinition h4 = ItemDefinition.forID(31053);
itemDef.cloneFrom(h4);
itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
itemDef.name = "Blue h'ween mask";
itemDef.modifiedModelColors  = new int[] {926, 10351};
itemDef.originalModelColors= new int[] {lblue, white};
break;

case 37532:
ItemDefinition h5h6 = ItemDefinition.forID(31053);
itemDef.cloneFrom(h5h6);
itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
itemDef.name = "Indigo h'ween mask";
itemDef.modifiedModelColors  = new int[] {926, 10351};
itemDef.originalModelColors= new int[] {indigo, white};
break;

case 37533:
ItemDefinition h6 = ItemDefinition.forID(31053);
itemDef.cloneFrom(h6);
itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
itemDef.name = "Orange h'ween mask";
itemDef.modifiedModelColors  = new int[] {926, 10351};
itemDef.originalModelColors= new int[] {orange, white};
break;

case 37534:
ItemDefinition h7 = ItemDefinition.forID(31053);
itemDef.cloneFrom(h7);
itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
itemDef.name = "Yellow h'ween mask";
itemDef.modifiedModelColors  = new int[] {926, 10351};
itemDef.originalModelColors= new int[] {yellow, white};
break;

case 37535:
ItemDefinition h8 = ItemDefinition.forID(31053);
itemDef.cloneFrom(h8);
itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
itemDef.name = "Purple h'ween mask";
itemDef.modifiedModelColors  = new int[] {926, 10351};
itemDef.originalModelColors= new int[] {purple, white};
break;

case 37536:
ItemDefinition h9 = ItemDefinition.forID(31053);
itemDef.cloneFrom(h9);
itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
itemDef.name = "Grey h'ween mask";
itemDef.modifiedModelColors  = new int[] {926, 10351};
itemDef.originalModelColors= new int[] {grey, white};
break;

case 37537:
ItemDefinition he1 = ItemDefinition.forID(31053);
itemDef.cloneFrom(he1);
itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
itemDef.name = "Maroon h'ween mask";
itemDef.modifiedModelColors  = new int[] {926, 10351};
itemDef.originalModelColors= new int[] {maroon, white};
break;

case 37538:
ItemDefinition jo1 = ItemDefinition.forID(31053);
itemDef.cloneFrom(jo1);
itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
itemDef.name = "Black h'ween mask";
itemDef.modifiedModelColors  = new int[] {926, 10351};
itemDef.originalModelColors= new int[] {black, white};
break;

case 37539:
ItemDefinition jo2 = ItemDefinition.forID(31053);
itemDef.cloneFrom(jo2);
itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
itemDef.name = "Olive h'ween mask";
itemDef.modifiedModelColors  = new int[] {926, 10351};
itemDef.originalModelColors= new int[] {olive, white};
break;

case 37540:
ItemDefinition jo3 = ItemDefinition.forID(31053);
itemDef.cloneFrom(jo3);
itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
itemDef.name = "Cyan h'ween mask";
itemDef.modifiedModelColors  = new int[] {926, 10351};
itemDef.originalModelColors= new int[] {cyan, white};
break;

case 37541:
ItemDefinition jo4 = ItemDefinition.forID(31053);
itemDef.cloneFrom(jo4);
itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
itemDef.name = "Pink h'ween mask";
itemDef.modifiedModelColors  = new int[] {926, 10351};
itemDef.originalModelColors= new int[] {pink, white};
break;


case 37542:
ItemDefinition jo5 = ItemDefinition.forID(31053);
itemDef.cloneFrom(jo5);
itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
itemDef.name = "Lime h'ween mask";
itemDef.modifiedModelColors  = new int[] {926, 10351};
itemDef.originalModelColors= new int[] {lime, white};
break;

case 37543:
ItemDefinition jo6 = ItemDefinition.forID(31053);
itemDef.cloneFrom(jo6);
itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
itemDef.name = "White h'ween mask";
itemDef.modifiedModelColors  = new int[] {926, 10351};
itemDef.originalModelColors= new int[] {white, white};
break;

case 37544:
ItemDefinition jo7 = ItemDefinition.forID(31053);
itemDef.cloneFrom(jo7);
itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
itemDef.name = "Brown h'ween mask";
itemDef.modifiedModelColors  = new int[] {926, 10351};
itemDef.originalModelColors= new int[] {brown, white};
break;

//party hat
case 37545:
ItemDefinition p1 = ItemDefinition.forID(31040);
itemDef.cloneFrom(p1);
itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
itemDef.name = "Red partyhat";
itemDef.modifiedModelColors  = new int[] {926, 10351};
itemDef.originalModelColors= new int[] {red, white};
break;

case 37546:
ItemDefinition p2 = ItemDefinition.forID(31040);
itemDef.cloneFrom(p2);
itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
itemDef.name = "Green partyhat";
itemDef.modifiedModelColors  = new int[] {926, 10351};
itemDef.originalModelColors= new int[] {green, white};
break;
case 49558:
	 ItemDefinition ringo1 = ItemDefinition.forID(49556);
		itemDef.cloneFrom(ringo1);
itemDef.name= "Monkey attachment";
	itemDef.modifiedModelColors = new int[] {16,8,12};
	itemDef.originalModelColors = new int[] {green,green,green};
	   itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};

	break;
case 37547:
ItemDefinition p3 = ItemDefinition.forID(31040);
itemDef.cloneFrom(p3);
itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
itemDef.name = "Royal blue partyhat";
itemDef.modifiedModelColors  = new int[] {926, 10351};
itemDef.originalModelColors= new int[] {dblue, white};
break;


case 37548:
ItemDefinition p4 = ItemDefinition.forID(31040);
itemDef.cloneFrom(p4);
itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
itemDef.name = "Blue partyhat";
itemDef.modifiedModelColors  = new int[] {926, 10351};
itemDef.originalModelColors= new int[] {lblue, white};
break;

case 37549:
ItemDefinition p5 = ItemDefinition.forID(31040);
itemDef.cloneFrom(p5);
itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
itemDef.name = "Indigo partyhat";
itemDef.modifiedModelColors  = new int[] {926, 10351};
itemDef.originalModelColors= new int[] {indigo, white};
break;

case 37550:
ItemDefinition p6 = ItemDefinition.forID(31040);
itemDef.cloneFrom(p6);
itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
itemDef.name = "Orange partyhat";
itemDef.modifiedModelColors  = new int[] {926, 10351};
itemDef.originalModelColors= new int[] {orange, white};
break;

case 37551:
ItemDefinition p7 = ItemDefinition.forID(31040);
itemDef.cloneFrom(p7);
itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
itemDef.name = "Yellow partyhat";
itemDef.modifiedModelColors  = new int[] {926, 10351};
itemDef.originalModelColors= new int[] {yellow, white};
break;

case 37552:
ItemDefinition p8 = ItemDefinition.forID(31040);
itemDef.cloneFrom(p8);
itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
itemDef.name = "Purple partyhat";
itemDef.modifiedModelColors  = new int[] {926, 10351};
itemDef.originalModelColors= new int[] {purple, white};
break;

case 37553:
ItemDefinition p10 = ItemDefinition.forID(31040);
itemDef.cloneFrom(p10);
itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
itemDef.name = "Grey partyhat";
itemDef.modifiedModelColors  = new int[] {926, 10351};
itemDef.originalModelColors= new int[] {grey, white};
break;

case 37554:
ItemDefinition p11 = ItemDefinition.forID(31040);
itemDef.cloneFrom(p11);
itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
itemDef.name = "Maroon partyhat";
itemDef.modifiedModelColors  = new int[] {926, 10351};
itemDef.originalModelColors= new int[] {maroon, white};
break;

case 37555:
ItemDefinition p12 = ItemDefinition.forID(31040);
itemDef.cloneFrom(p12);
itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
itemDef.name = "Black partyhat";
itemDef.modifiedModelColors  = new int[] {926, 10351};
itemDef.originalModelColors= new int[] {black, white};
break;

case 37556:
ItemDefinition p13 = ItemDefinition.forID(31040);
itemDef.cloneFrom(p13);
itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
itemDef.name = "Olive partyhat";
itemDef.modifiedModelColors  = new int[] {926, 10351};
itemDef.originalModelColors= new int[] {olive, white};
break;

case 37557:
ItemDefinition p14 = ItemDefinition.forID(31040);
itemDef.cloneFrom(p14);
itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
itemDef.name = "Cyan partyhat";
itemDef.modifiedModelColors  = new int[] {926, 10351};
itemDef.originalModelColors= new int[] {cyan, white};
break;

case 37558:
ItemDefinition p15 = ItemDefinition.forID(31040);
itemDef.cloneFrom(p15);
itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
itemDef.name = "Pink partyhat";
itemDef.modifiedModelColors  = new int[] {926, 10351};
itemDef.originalModelColors= new int[] {pink, white};
break;


case 37559:
ItemDefinition p16 = ItemDefinition.forID(31040);
itemDef.cloneFrom(p16);
itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
itemDef.name = "Lime partyhat";
itemDef.modifiedModelColors  = new int[] {926, 10351};
itemDef.originalModelColors= new int[] {lime, white};
break;

case 37560:
ItemDefinition p17 = ItemDefinition.forID(31040);
itemDef.cloneFrom(p17);
itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
itemDef.name = "White partyhat";
itemDef.modifiedModelColors  = new int[] {926, 10351};
itemDef.originalModelColors= new int[] {white, white};
break;

case 37561:
ItemDefinition p18 = ItemDefinition.forID(31040);
itemDef.cloneFrom(p18);
itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
itemDef.name = "Brown partyhat";
itemDef.modifiedModelColors  = new int[] {926, 10351};
itemDef.originalModelColors= new int[] {brown, white};
break;

// party hat & specss
case 37562:
ItemDefinition p111 = ItemDefinition.forID(42399);
itemDef.cloneFrom(p111);
itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
itemDef.name = "Red partyhat & specs";
itemDef.modifiedModelColors  = new int[] {43963};
itemDef.originalModelColors= new int[] {red};
break;



case 37563:
ItemDefinition p21 = ItemDefinition.forID(42399);
itemDef.cloneFrom(p21);
itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
itemDef.name = "Green partyhat & specs";
itemDef.modifiedModelColors  = new int[] {43963};
itemDef.originalModelColors= new int[] {green};
break;

case 37564:
ItemDefinition p31 = ItemDefinition.forID(42399);
itemDef.cloneFrom(p31);
itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
itemDef.name = "Royal blue partyhat & specs";
itemDef.modifiedModelColors  = new int[] {43963, 10351};
itemDef.originalModelColors= new int[] {dblue, white};
break;


case 37565:
ItemDefinition p41 = ItemDefinition.forID(42399);
itemDef.cloneFrom(p41);
itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
itemDef.name = "Blue partyhat & specs";
itemDef.modifiedModelColors  = new int[] {43963, 10351};
itemDef.originalModelColors= new int[] {lblue, white};
break;

case 37566:
ItemDefinition p51 = ItemDefinition.forID(42399);
itemDef.cloneFrom(p51);
itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
itemDef.name = "Indigo partyhat & specs";
itemDef.modifiedModelColors  = new int[] {43963, 10351};
itemDef.originalModelColors= new int[] {indigo, white};
break;

case 37567:
ItemDefinition p61 = ItemDefinition.forID(42399);
itemDef.cloneFrom(p61);
itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
itemDef.name = "Orange partyhat & specs";
itemDef.modifiedModelColors  = new int[] {43963, 10351};
itemDef.originalModelColors= new int[] {orange, white};
break;

case 37568:
ItemDefinition p71 = ItemDefinition.forID(42399);
itemDef.cloneFrom(p71);
itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
itemDef.name = "Yellow partyhat & specs";
itemDef.modifiedModelColors  = new int[] {43963, 10351};
itemDef.originalModelColors= new int[] {yellow, white};
break;

case 37569:
ItemDefinition p81 = ItemDefinition.forID(42399);
itemDef.cloneFrom(p81);
itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
itemDef.name = "Purple partyhat & specs";
itemDef.modifiedModelColors  = new int[] {43963, 10351};
itemDef.originalModelColors= new int[] {purple, white};
break;

case 37570:
ItemDefinition p101 = ItemDefinition.forID(42399);
itemDef.cloneFrom(p101);
itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
itemDef.name = "Grey partyhat & specs";
itemDef.modifiedModelColors  = new int[] {43963, 10351};
itemDef.originalModelColors= new int[] {grey, white};
break;

case 37571:
ItemDefinition p1111 = ItemDefinition.forID(42399);
itemDef.cloneFrom(p1111);
itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
itemDef.name = "Maroon partyhat & specs";
itemDef.modifiedModelColors  = new int[] {43963, 10351};
itemDef.originalModelColors= new int[] {maroon, white};
break;

case 37572:
ItemDefinition p121 = ItemDefinition.forID(42399);
itemDef.cloneFrom(p121);
itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
itemDef.name = "Black partyhat & specs";
itemDef.modifiedModelColors  = new int[] {43963, 10351};
itemDef.originalModelColors= new int[] {black, white};
break;

case 37573:
ItemDefinition p131 = ItemDefinition.forID(42399);
itemDef.cloneFrom(p131);
itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
itemDef.name = "Olive partyhat & specs";
itemDef.modifiedModelColors  = new int[] {43963, 10351};
itemDef.originalModelColors= new int[] {olive, white};
break;

case 37574:
ItemDefinition p141 = ItemDefinition.forID(42399);
itemDef.cloneFrom(p141);
itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
itemDef.name = "Cyan partyhat & specs";
itemDef.modifiedModelColors  = new int[] {43963, 10351};
itemDef.originalModelColors= new int[] {cyan, white};
break;

case 37575:
ItemDefinition p151 = ItemDefinition.forID(42399);
itemDef.cloneFrom(p151);
itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
itemDef.name = "Pink partyhat & specs";
itemDef.modifiedModelColors  = new int[] {43963, 10351};
itemDef.originalModelColors= new int[] {pink, white};
break;


case 37576:
ItemDefinition p161 = ItemDefinition.forID(42399);
itemDef.cloneFrom(p161);
itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
itemDef.name = "Lime partyhat & specs";
itemDef.modifiedModelColors  = new int[] {43963, 10351};
itemDef.originalModelColors= new int[] {lime, white};
break;

case 37577:
ItemDefinition p171 = ItemDefinition.forID(42399);
itemDef.cloneFrom(p171);
itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
itemDef.name = "White partyhat & specs";
itemDef.modifiedModelColors  = new int[] {43963, 10351};
itemDef.originalModelColors= new int[] {white, white};
break;

case 37578:
ItemDefinition p181 = ItemDefinition.forID(42399);
itemDef.cloneFrom(p181);
itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
itemDef.name = "Brown partyhat & specs";
itemDef.modifiedModelColors  = new int[] {43963, 10351};
itemDef.originalModelColors= new int[] {brown, white};
break;


//X cape
case 19948:
ItemDefinition wing1 = ItemDefinition.forID(20117);
itemDef.cloneFrom(wing1);


itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
itemDef.name = "Red angelic wings";
itemDef.modifiedModelColors  = new int[] {59609,51256,53274};
itemDef.originalModelColors= new int[] {40,red,20};
itemDef.spriteRoll = 1870;
itemDef.spriteTranslateX = 26;
itemDef.spriteTranslateY = 26;
itemDef.spriteScale = 3700;
itemDef.spritePitch = 0;


break;

case 6143:
	ItemDefinition boots = ItemDefinition.forID(36143);
	itemDef.cloneFrom(boots);
	break;
case 19949:
ItemDefinition wing2 = ItemDefinition.forID(20117);
itemDef.cloneFrom(wing2);
itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
itemDef.name = "Green angelic wings";
itemDef.modifiedModelColors  = new int[] {59609,51256,53274};
itemDef.originalModelColors= new int[] {40,green,20};
itemDef.spriteRoll = 1870;
itemDef.spriteTranslateX = 26;
itemDef.spriteTranslateY = 26;
itemDef.spriteScale = 3700;
itemDef.spritePitch = 0;
break;

case 19950:
ItemDefinition wing3 = ItemDefinition.forID(20117);
itemDef.cloneFrom(wing3);
itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
itemDef.name = "Royal blue partyhat";
itemDef.modifiedModelColors  = new int[] {59609,51256,53274};
itemDef.originalModelColors= new int[] {40,dblue,20};
itemDef.spriteRoll = 1870;
itemDef.spriteTranslateX = 26;
itemDef.spriteTranslateY = 26;
itemDef.spriteScale = 3700;
itemDef.spritePitch = 0;
break;


case 19951:
ItemDefinition wing4 = ItemDefinition.forID(20117);
itemDef.cloneFrom(wing4);
itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
itemDef.name = "Blue angelic wings";
itemDef.modifiedModelColors  = new int[] {59609,51256,53274};
itemDef.originalModelColors= new int[] {40,lblue,20};
itemDef.spriteRoll = 1870;
itemDef.spriteTranslateX = 26;
itemDef.spriteTranslateY = 26;
itemDef.spriteScale = 3700;
itemDef.spritePitch = 0;
break;

case 19952:
ItemDefinition wing5 = ItemDefinition.forID(20117);
itemDef.cloneFrom(wing5);
itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
itemDef.name = "Indigo angelic wings";
itemDef.modifiedModelColors  = new int[] {59609,51256,53274};
itemDef.originalModelColors= new int[] {40,indigo,20};itemDef.spriteRoll = 1870;
itemDef.spriteTranslateX = 26;
itemDef.spriteTranslateY = 26;
itemDef.spriteScale = 3700;
itemDef.spritePitch = 0;
break;

case 19953:
ItemDefinition wing6 = ItemDefinition.forID(20117);
itemDef.cloneFrom(wing6);
itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
itemDef.name = "Orange angelic wings";
itemDef.modifiedModelColors  = new int[] {59609,51256,53274};
itemDef.originalModelColors= new int[] {40,orange,20};itemDef.spriteRoll = 1870;
itemDef.spriteTranslateX = 26;
itemDef.spriteTranslateY = 26;
itemDef.spriteScale = 3700;
itemDef.spritePitch = 0;
break;

case 19954:
ItemDefinition wing7 = ItemDefinition.forID(20117);
itemDef.cloneFrom(wing7);
itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
itemDef.name = "Yellow angelic wings";
itemDef.modifiedModelColors  = new int[] {59609,51256,53274};
itemDef.originalModelColors= new int[] {40,yellow,20};itemDef.spriteRoll = 1870;
itemDef.spriteTranslateX = 26;
itemDef.spriteTranslateY = 26;
itemDef.spriteScale = 3700;
itemDef.spritePitch = 0;
break;

case 19955:
ItemDefinition wing8 = ItemDefinition.forID(20117);
itemDef.cloneFrom(wing8);
itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
itemDef.name = "Purple angelic wings";
itemDef.modifiedModelColors  = new int[] {59609,51256,53274};
itemDef.originalModelColors= new int[] {40,purple,20};itemDef.spriteRoll = 1870;
itemDef.spriteTranslateX = 26;
itemDef.spriteTranslateY = 26;
itemDef.spriteScale = 3700;
itemDef.spritePitch = 0;
break;

case 19956:
ItemDefinition wing9 = ItemDefinition.forID(20117);
itemDef.cloneFrom(wing9);
itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
itemDef.name = "Grey angelic wings";
itemDef.modifiedModelColors  = new int[] {59609,51256,53274};
itemDef.originalModelColors= new int[] {40,grey,20};itemDef.spriteRoll = 1870;
itemDef.spriteTranslateX = 26;
itemDef.spriteTranslateY = 26;
itemDef.spriteScale = 3700;
itemDef.spritePitch = 0;
break;

case 19957:
ItemDefinition wing10 = ItemDefinition.forID(20117);
itemDef.cloneFrom(wing10);
itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
itemDef.name = "Maroon angelic wings";
itemDef.modifiedModelColors  = new int[] {59609,51256,53274};
itemDef.originalModelColors= new int[] {40,maroon,20};itemDef.spriteRoll = 1870;
itemDef.spriteTranslateX = 26;
itemDef.spriteTranslateY = 26;
itemDef.spriteScale = 3700;
itemDef.spritePitch = 0;
break;

case 19958:
ItemDefinition wing11 = ItemDefinition.forID(20117);
itemDef.cloneFrom(wing11);
itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
itemDef.name = "Black angelic wings";
itemDef.modifiedModelColors  = new int[] {59609,51256,53274};
itemDef.originalModelColors= new int[] {40,black,20};itemDef.spriteRoll = 1870;
itemDef.spriteTranslateX = 26;
itemDef.spriteTranslateY = 26;
itemDef.spriteScale = 3700;
itemDef.spritePitch = 0;
break;

case 19959:
ItemDefinition wing12 = ItemDefinition.forID(20117);
itemDef.cloneFrom(wing12);
itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
itemDef.name = "Olive angelic wings";
itemDef.modifiedModelColors  = new int[] {59609,51256,53274};
itemDef.originalModelColors= new int[] {40,olive,20};itemDef.spriteRoll = 1870;
itemDef.spriteTranslateX = 26;
itemDef.spriteTranslateY = 26;
itemDef.spriteScale = 3700;
itemDef.spritePitch = 0;
break;

case 19960:
ItemDefinition wing13 = ItemDefinition.forID(20117);
itemDef.cloneFrom(wing13);
itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
itemDef.name = "Cyan angelic wings";
itemDef.modifiedModelColors  = new int[] {59609,51256,53274};
itemDef.originalModelColors= new int[] {40,cyan,20};itemDef.spriteRoll = 1870;
itemDef.spriteTranslateX = 26;
itemDef.spriteTranslateY = 26;
itemDef.spriteScale = 3700;
itemDef.spritePitch = 0;
break;

case 19961:
ItemDefinition wing14 = ItemDefinition.forID(20117);
itemDef.cloneFrom(wing14);
itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
itemDef.name = "Pink angelic wings";
itemDef.modifiedModelColors  = new int[] {59609,51256,53274};
itemDef.originalModelColors= new int[] {40,pink,20};itemDef.spriteRoll = 1870;
itemDef.spriteTranslateX = 26;
itemDef.spriteTranslateY = 26;
itemDef.spriteScale = 3700;
itemDef.spritePitch = 0;
break;


case 19962:
ItemDefinition wing15 = ItemDefinition.forID(20117);
itemDef.cloneFrom(wing15);
itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
itemDef.name = "Lime angelic wings";
itemDef.modifiedModelColors  = new int[] {59609,51256,53274};
itemDef.originalModelColors= new int[] {40,lime,20};itemDef.spriteRoll = 1870;
itemDef.spriteTranslateX = 26;
itemDef.spriteTranslateY = 26;
itemDef.spriteScale = 3700;
itemDef.spritePitch = 0;
break;

case 19963:
ItemDefinition wing16 = ItemDefinition.forID(20117);
itemDef.cloneFrom(wing16);
itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
itemDef.name = "White angelic wings";
itemDef.modifiedModelColors  = new int[] {59609,51256,53274};
itemDef.originalModelColors= new int[] {40,white,20};itemDef.spriteRoll = 1870;
itemDef.spriteTranslateX = 26;
itemDef.spriteTranslateY = 26;
itemDef.spriteScale = 3700;
itemDef.spritePitch = 0;
break;

case 19964:
ItemDefinition wing1u = ItemDefinition.forID(20117);
itemDef.cloneFrom(wing1u);
itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
itemDef.name = "brown angelic wings";
itemDef.modifiedModelColors  = new int[] {59609,51256,53274};
itemDef.originalModelColors= new int[] {40,brown,20};itemDef.spriteRoll = 1870;
itemDef.spriteTranslateX = 26;
itemDef.spriteTranslateY = 26;
itemDef.spriteScale = 3700;
itemDef.spritePitch = 0;
break;
//PAWS
case 37579:
ItemDefinition bunny2 = ItemDefinition.forID(43665);
itemDef.cloneFrom(bunny2);


itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
itemDef.name = "Red bunny paws";
itemDef.modifiedModelColors  = new int[] {2378,2382};
itemDef.originalModelColors= new int[] {red,red};


break;



case 37580:
ItemDefinition bunny22 = ItemDefinition.forID(43665);
itemDef.cloneFrom(bunny22);
itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
itemDef.name = "Green bunny paws";
itemDef.modifiedModelColors  = new int[] {2378,2382};
itemDef.originalModelColors= new int[] {green,green};

break;

case 37586:
ItemDefinition bun1 = ItemDefinition.forID(43665);
itemDef.cloneFrom(bun1);
itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
itemDef.name = "Royal blue bunny paws";
itemDef.modifiedModelColors  = new int[] {2378,2382};
itemDef.originalModelColors= new int[] {dblue,dblue};

break;


case 37587:
ItemDefinition wing41 = ItemDefinition.forID(43665);
itemDef.cloneFrom(wing41);
itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
itemDef.name = "Blue bunny paws";
itemDef.modifiedModelColors  = new int[] {2378,2382};
itemDef.originalModelColors= new int[] {lblue,lblue};

break;

case 37588:
ItemDefinition bun22 = ItemDefinition.forID(43665);
itemDef.cloneFrom(bun22);
itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
itemDef.name = "Indigo bunny paws";
itemDef.modifiedModelColors  = new int[] {2378,2382};
itemDef.originalModelColors= new int[] {indigo,indigo};
break;

case 37589:
ItemDefinition wing61 = ItemDefinition.forID(43665);
itemDef.cloneFrom(wing61);
itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
itemDef.name = "Orange bunny paws";
itemDef.modifiedModelColors  = new int[] {2378,2382};
itemDef.originalModelColors= new int[] {orange,orange};
break;

case 37590:
ItemDefinition wing71 = ItemDefinition.forID(43665);
itemDef.cloneFrom(wing71);
itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
itemDef.name = "Yellow bunny paws";
itemDef.modifiedModelColors  = new int[] {2378,2382};
itemDef.originalModelColors= new int[] {yellow,yellow};
break;

case 37591:
ItemDefinition bun222 = ItemDefinition.forID(43665);
itemDef.cloneFrom(bun222);
itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
itemDef.name = "Purple bunny paws";
itemDef.modifiedModelColors  = new int[] {2378,2382};
itemDef.originalModelColors= new int[] {purple,purple};
break;

case 37597:
ItemDefinition wing91 = ItemDefinition.forID(43665);
itemDef.cloneFrom(wing91);
itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
itemDef.name = "Grey bunny paws";
itemDef.modifiedModelColors  = new int[] {2378,2382};
itemDef.originalModelColors= new int[] {grey,grey};
break;

case 37598:
ItemDefinition wing101 = ItemDefinition.forID(43665);
itemDef.cloneFrom(wing101);
itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
itemDef.name = "Maroon bunny paws";
itemDef.modifiedModelColors  = new int[] {2378,2382};
itemDef.originalModelColors= new int[] {maroon,maroon};
break;

case 37599:
ItemDefinition wing111 = ItemDefinition.forID(43665);
itemDef.cloneFrom(wing111);
itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
itemDef.name = "Black bunny paws";
itemDef.modifiedModelColors  = new int[] {2378,2382};
itemDef.originalModelColors= new int[] {black,black};
break;

case 37600:
ItemDefinition wing121 = ItemDefinition.forID(43665);
itemDef.cloneFrom(wing121);
itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
itemDef.name = "Olive bunny paws";
itemDef.modifiedModelColors  = new int[] {2378,2382};
itemDef.originalModelColors= new int[] {olive,olive};
break;

case 37601:
ItemDefinition wing131 = ItemDefinition.forID(43665);
itemDef.cloneFrom(wing131);
itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
itemDef.name = "Cyan bunny paws";
itemDef.modifiedModelColors  = new int[] {2378,2382};
itemDef.originalModelColors= new int[] {cyan,cyan};
break;

case 37602:
ItemDefinition wing141 = ItemDefinition.forID(43665);
itemDef.cloneFrom(wing141);
itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
itemDef.name = "Pink bunny paws";
itemDef.modifiedModelColors  = new int[] {2378,2382};
itemDef.originalModelColors= new int[] {pink,pink};
break;


case 37603:
ItemDefinition wing151 = ItemDefinition.forID(43665);
itemDef.cloneFrom(wing151);
itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
itemDef.name = "Lime bunny paws";
itemDef.modifiedModelColors  = new int[] {2378,2382};
itemDef.originalModelColors= new int[] {lime,lime};
break;

case 37604:
ItemDefinition wing161 = ItemDefinition.forID(43665);
itemDef.cloneFrom(wing161);
itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
itemDef.name = "White bunny paws";
itemDef.modifiedModelColors  = new int[] {2378,2382};
itemDef.originalModelColors= new int[] {white,white};
break;

case 37605:
ItemDefinition wing1u1 = ItemDefinition.forID(43665);
itemDef.cloneFrom(wing1u1);
itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
itemDef.name = "Brown bunny paws";
itemDef.modifiedModelColors  = new int[] {2378,2382};
itemDef.originalModelColors= new int[] {brown,brown};
break;

//FEET
case 37606:
ItemDefinition fe1 = ItemDefinition.forID(43182);
itemDef.cloneFrom(fe1);


itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
itemDef.name = "Red bunny feet";
itemDef.modifiedModelColors  = new int[] {2378,2382,2361};
itemDef.originalModelColors= new int[] {red,red,red};


break;



case 37607:
ItemDefinition bunny221 = ItemDefinition.forID(43182);
itemDef.cloneFrom(bunny221);
itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
itemDef.name = "Green bunny feet";
itemDef.modifiedModelColors  = new int[] {2378,2382,2361};
itemDef.originalModelColors= new int[] {green,green,green};

break;

case 37608:
ItemDefinition bun11 = ItemDefinition.forID(43182);
itemDef.cloneFrom(bun11);
itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
itemDef.name = "Royal blue bunny feet";
itemDef.modifiedModelColors  = new int[] {2378,2382,2361};
itemDef.originalModelColors= new int[] {dblue,dblue,dblue};

break;


case 37609:
ItemDefinition f32 = ItemDefinition.forID(43182);
itemDef.cloneFrom(f32);
itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
itemDef.name = "Blue bunny feet";
itemDef.modifiedModelColors  = new int[] {2378,2382,2361};
itemDef.originalModelColors= new int[] {lblue,lblue,lblue};

break;

case 37610:
ItemDefinition bun221 = ItemDefinition.forID(43182);
itemDef.cloneFrom(bun221);
itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
itemDef.name = "Indigo bunny feet";
itemDef.modifiedModelColors  = new int[] {2378,2382,2361};
itemDef.originalModelColors= new int[] {indigo,indigo,indigo};
break;

case 37611:
ItemDefinition wing611 = ItemDefinition.forID(43182);
itemDef.cloneFrom(wing611);
itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
itemDef.name = "Orange bunny feet";
itemDef.modifiedModelColors  = new int[] {2378,2382,2361};
itemDef.originalModelColors= new int[] {orange,orange,orange};
break;

case 37612:
ItemDefinition wing711 = ItemDefinition.forID(43182);
itemDef.cloneFrom(wing711);
itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
itemDef.name = "Yellow bunny feet";
itemDef.modifiedModelColors  = new int[] {2378,2382,2361};
itemDef.originalModelColors= new int[] {yellow,yellow,yellow};
break;

case 37613:
ItemDefinition purple3 = ItemDefinition.forID(43182);
itemDef.cloneFrom(purple3);
itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
itemDef.name = "Purple bunny feet";
itemDef.modifiedModelColors  = new int[] {2378,2382,2361};
itemDef.originalModelColors= new int[] {purple,purple,purple};
break;

case 37614:
ItemDefinition wing911 = ItemDefinition.forID(43182);
itemDef.cloneFrom(wing911);
itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
itemDef.name = "Grey bunny feet";
itemDef.modifiedModelColors  = new int[] {2378,2382,2361};
itemDef.originalModelColors= new int[] {grey,grey,grey};
break;

case 37615:
ItemDefinition feet1 = ItemDefinition.forID(43182);
itemDef.cloneFrom(feet1);
itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
itemDef.name = "Maroon bunny feet";
itemDef.modifiedModelColors  = new int[] {2378,2382,2361};
itemDef.originalModelColors= new int[] {maroon,maroon,maroon};
break;

case 37616:
ItemDefinition feb1 = ItemDefinition.forID(43182);
itemDef.cloneFrom(feb1);
itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
itemDef.name = "Black bunny feet";
itemDef.modifiedModelColors  = new int[] {2378,2382,2361};
itemDef.originalModelColors= new int[] {black,black,black};
break;

case 37617:
ItemDefinition fe3 = ItemDefinition.forID(43182);
itemDef.cloneFrom(fe3);
itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
itemDef.name = "Olive bunny feet";
itemDef.modifiedModelColors  = new int[] {2378,2382,2361};
itemDef.originalModelColors= new int[] {olive,olive,olive};
break;

case 37618:
ItemDefinition wing1311 = ItemDefinition.forID(43182);
itemDef.cloneFrom(wing1311);
itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
itemDef.name = "Cyan bunny feet";
itemDef.modifiedModelColors  = new int[] {2378,2382,2361};
itemDef.originalModelColors= new int[] {cyan,cyan,cyan};
break;

case 37620:
ItemDefinition gef2 = ItemDefinition.forID(43182);
itemDef.cloneFrom(gef2);
itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
itemDef.name = "Pink bunny feet";
itemDef.modifiedModelColors  = new int[] {2378,2382,2361};
itemDef.originalModelColors= new int[] {pink,pink,pink};
break;


case 37622:
ItemDefinition wing1511 = ItemDefinition.forID(43182);
itemDef.cloneFrom(wing1511);
itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
itemDef.name = "Lime bunny feet";
itemDef.modifiedModelColors  = new int[] {2378,2382,2361};
itemDef.originalModelColors= new int[] {lime,lime,lime};
break;

case 37623:
ItemDefinition wing1611 = ItemDefinition.forID(43182);
itemDef.cloneFrom(wing1611);
itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
itemDef.name = "White bunny feet";
itemDef.modifiedModelColors  = new int[] {2378,2382,2361};
itemDef.originalModelColors= new int[] {white,white,white};
break;

case 37624:
ItemDefinition fe2gd = ItemDefinition.forID(43182);
itemDef.cloneFrom(fe2gd);
itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
itemDef.name = "Brown bunny feet";
itemDef.modifiedModelColors  = new int[] {2378,2382,2361};
itemDef.originalModelColors= new int[] {brown,brown,brown};
break;

case 37581:
ItemDefinition he21 = ItemDefinition.forID(34084);
itemDef.cloneFrom(he21);
itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
itemDef.name = "Green sled";
itemDef.modifiedModelColors  = new int[] {6594, 5524,5799,5559};
itemDef.originalModelColors= new int[] {green, green,100,green};
break;
case 37582:
ItemDefinition sled = ItemDefinition.forID(34084);
itemDef.cloneFrom(sled);
itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
itemDef.name = "Royal blue sled";
itemDef.modifiedModelColors  = new int[] {6594, 5524,5799,5559};
itemDef.originalModelColors= new int[] {dblue, dblue,100,dblue};
break;
case 37584:
ItemDefinition sled1 = ItemDefinition.forID(34084);
itemDef.cloneFrom(sled1);
itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
itemDef.name = "Red blue sled";
itemDef.modifiedModelColors  = new int[] {6594, 5524,5799,5559};
itemDef.originalModelColors= new int[] {red, red,100,red};
break;
case 41050:
	ItemDefinition valentinemystic = ItemDefinition.forID(41826);
	itemDef.cloneFrom(valentinemystic);
	itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
	itemDef.name = "Armadyl helmet (Valentine 2026)";
	itemDef.modifiedModelColors  = new int[] {8650,43088,43076,43080,43084};
	itemDef.originalModelColors= new int[] {red,white,white,white,red};
	break;
case 41051:
	ItemDefinition valentinemystic1 = ItemDefinition.forID(41828);
	itemDef.cloneFrom(valentinemystic1);
	itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
	itemDef.name = "Armadyl chestplate (Valentine 2026)";
	itemDef.modifiedModelColors  = new int[] {8650,8658,43088,43076,43080,43084,43096};
	itemDef.originalModelColors= new int[] {red,red,white,white,white,red,white};
	break;
case 41052:
	ItemDefinition valentinemystic11 = ItemDefinition.forID(41830);
	itemDef.cloneFrom(valentinemystic11);
	itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
	itemDef.name = "Armadyl chestplate (Valentine 2026)";
	itemDef.modifiedModelColors  = new int[] {8650,8658,43088,43076,43080,43084,43096};
	itemDef.originalModelColors= new int[] {red,red,white,red,red,red,white};
	break;
case 36773:
	ItemDefinition shanty = ItemDefinition.forID(20077);
	itemDef.cloneFrom(shanty);
	itemDef.itemActions = new String[] {null, "Wear", "Change-style", null, "Drop"};
	itemDef.name = "Easter egg hat (easter 2026)";
	itemDef.modelId = 70368;
	itemDef.primaryMaleModel = 70367;
	itemDef.secondaryMaleModel = 70367;
	itemDef.primaryFemaleModel = 70366;	
	itemDef.secondaryFemaleModel = 70366;	
	itemDef.spriteTranslateX=-2;
			itemDef.spriteTranslateY=-14;
			itemDef.spriteScale=1208;
			itemDef.spriteRoll=1756;
			itemDef.spritePitch=181;
	itemDef.modifiedModelColors  = new int[] {40,5056,5066,924,3005,6635};
	itemDef.originalModelColors= new int[] {140,purple,black,purple,black,purple};
	itemDef.oldschool = false;
	itemDef.osrs = false;
	break;
case 36766:
	ItemDefinition bunny = ItemDefinition.forID(43663);
	itemDef.cloneFrom(bunny);
	itemDef.rdc2 = 2955789;
	break;
case 36774:
	ItemDefinition shanty1 = ItemDefinition.forID(20077);
	itemDef.cloneFrom(shanty1);
	itemDef.itemActions = new String[] {null, "Wear", "Change-style", null, "Drop"};
	itemDef.name = "Easter check hat (easter 2026)";
	itemDef.modelId = 70365;
	itemDef.primaryMaleModel = 70364;
	itemDef.secondaryMaleModel = 70364;
	itemDef.primaryFemaleModel = 70363;	
	itemDef.secondaryFemaleModel = 70363;	
	itemDef.spriteTranslateX=-2;
			itemDef.spriteTranslateY=-14;
			itemDef.spriteScale=1208;
			itemDef.spriteRoll=1756;
			itemDef.spritePitch=181;
	itemDef.modifiedModelColors  = new int[] {40,5056,5066,924,3005,6635};
	itemDef.originalModelColors= new int[] {140,purple,black,purple,black,purple};
	itemDef.oldschool = false;
	itemDef.osrs = false;
	break;
case 17021:
	ItemDefinition easterwhip = ItemDefinition.forID(20077);
	itemDef.cloneFrom(easterwhip);
	itemDef.name = "Abyssal whip (easter 2026)";
	itemDef.modelId = 70361;
	itemDef.primaryMaleModel = 70360;
	itemDef.secondaryMaleModel = 70360;
	itemDef.primaryFemaleModel = 70360;	
	itemDef.secondaryFemaleModel = 70360;
	itemDef.spriteTranslateX=-2;
	itemDef.spriteTranslateY=0;
	itemDef.spriteScale=1000;
	itemDef.spriteRoll=56;
	itemDef.spritePitch=381;
	itemDef.oldschool = false;
	itemDef.osrs = false;
	break;
	
case 17022:
	ItemDefinition eastervitur = ItemDefinition.forID(4908);
	itemDef.cloneFrom(eastervitur);
	itemDef.name = "Scyhe of vitur (easter 2026)";
	itemDef.modelId = 70359;
	itemDef.primaryMaleModel = 70358;
	itemDef.secondaryMaleModel = 70358;
	itemDef.primaryFemaleModel = 70358;	
	itemDef.secondaryFemaleModel = 70358;
	itemDef.spriteTranslateX=0;
	itemDef.spriteTranslateY=0;
	itemDef.spriteScale=2000;
	itemDef.spriteRoll=0;
	itemDef.spritePitch=500;
	itemDef.oldschool = false;
	itemDef.osrs = false;
	itemDef.itemActions = new String[] {null, "Wield", null, null, "Drop"};
break;
case 17023:
	ItemDefinition Slayersigil = ItemDefinition.forID(13734);
	itemDef.cloneFrom(Slayersigil);
	itemDef.name = "<col=00>Slayer spirit shield";
	itemDef.modelId = 70357;
	itemDef.primaryMaleModel = 70356;
	itemDef.secondaryMaleModel = 70356;
	itemDef.primaryFemaleModel = 70356;	
	itemDef.secondaryFemaleModel = 70356;
	itemDef.spriteTranslateX=-2;
	itemDef.spriteTranslateY=0;
	itemDef.spriteScale=1600;
	itemDef.spriteRoll=56;
	itemDef.spritePitch=381;
	itemDef.oldschool = false;
	itemDef.osrs = false;
	itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
	break;
case 43280:
	itemDef.itemActions = new String[] {null, "Wear", "Transmorph", null, "Distory"};
	break;
case 51427:
	ItemDefinition maxcape1 = ItemDefinition.forID(43280);
	itemDef.cloneFrom(maxcape1);
	itemDef.spriteScale = 2100;
	itemDef.rdc2 = 8148;
	break;

case 42659:
	ItemDefinition maxcape11 = ItemDefinition.forID(43280);
	itemDef.cloneFrom(maxcape11);
	itemDef.name = "Max cape @pr1@1";
	itemDef.spriteScale = 2100;
	itemDef.rdc2 = 8148;//yellow 8148
	break;
case 42660:
	ItemDefinition max2 = ItemDefinition.forID(43280);
	itemDef.cloneFrom(max2);
	itemDef.name = "Max cape @pr2@2";
	itemDef.spriteScale = 2100;	
	itemDef.rdc2 = 7145421;//brownish
	break;
case 42661:
	ItemDefinition max3 = ItemDefinition.forID(43280);
	itemDef.cloneFrom(max3);
	itemDef.name = "Max cape @pr3@3";
	itemDef.spriteScale = 2100;
	itemDef.rdc2 = 468444444;//green//5007brown
	break;
case 42662:
	ItemDefinition max4 = ItemDefinition.forID(43280);
	itemDef.cloneFrom(max4);
	itemDef.name = "Max cape @pr4@4";
	itemDef.spriteScale = 2100;
	itemDef.rdc2 = 3428888;//brown
	break;
case 42663:
	ItemDefinition max03 = ItemDefinition.forID(43280);
	itemDef.cloneFrom(max03);
	itemDef.name = "Max cape @pr5@5";
	itemDef.spriteScale = 2100;
	itemDef.rdc2 = 544449444;//blue
	break;
case 42664:
	ItemDefinition max04 = ItemDefinition.forID(43280);
	itemDef.cloneFrom(max04);
	itemDef.name = "Max cape @pr6@6";
	itemDef.spriteScale = 2100;
	itemDef.rdc2 = 24555555;//purpl pink
	break;
case 42665:
	ItemDefinition max05 = ItemDefinition.forID(43280);
	itemDef.cloneFrom(max05);
	itemDef.name = "Max cape @pr7@7";
	itemDef.spriteScale = 2100;
	itemDef.rdc2 = 1542634555;//pink
	break;
case 42666:
	ItemDefinition max06 = ItemDefinition.forID(43280);
	itemDef.cloneFrom(max06);
	itemDef.name = "Max cape @pr8@8";
	itemDef.spriteScale = 2100;
	itemDef.rdc2 = 779500;
	break;
case 42667:
	ItemDefinition max07 = ItemDefinition.forID(43280);
	itemDef.cloneFrom(max07);
	itemDef.name = "Max cape @pr9@9";
	itemDef.spriteScale = 2100;
	itemDef.rdc2 = 544443444;
	break;
case 42668:
	ItemDefinition max08 = ItemDefinition.forID(43280);
	itemDef.cloneFrom(max08);
	itemDef.name = "Max cape @bla@10";
	itemDef.spriteScale = 2100;
	itemDef.itemActions = new String[] {null, "Wear", null, null, "Distory"};
	itemDef.rdc2 = 000555;
	break;
case 42669:
	ItemDefinition dfk1 = ItemDefinition.forID(1052);
	itemDef.cloneFrom(dfk1);
	itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
	itemDef.name = "<col=ff4d4d>M<col=ff944d>a<col=ffe44d>s<col=4dff4d>t<col=4da6ff>e<col=b84dff>r @whi@Owner cape";
	itemDef.modelId = 70402;
	itemDef.primaryMaleModel = 70401;
	itemDef.secondaryMaleModel = 70401;
	itemDef.primaryFemaleModel = 70401;	
	itemDef.secondaryFemaleModel = 70401;	
	itemDef.spriteScale = 1600;
	itemDef.spriteRoll = 900;
	itemDef.modifiedModelColors  = new int[] {52,5056,5066,924,920,916};
	itemDef.originalModelColors= new int[] {95,purple,black,purple,black,purple};
	itemDef.oldschool = false;
	itemDef.osrs = false;

	break;
case 6392:
	   itemDef.name = "Stripper face";
		itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};

		itemDef.modelId = 70354;
		itemDef.primaryMaleModel = 70353;
		itemDef.primaryFemaleModel = 70353;
	
		break;
case 6393:
	   itemDef.name = "Stripper body";
		itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};

		itemDef.modelId = 70352;
		itemDef.primaryMaleModel = 70351;
		itemDef.primaryFemaleModel = 70351;
		itemDef.stackable = false;
		break;
case 6394:
	   itemDef.name = "Stripper legs";
		itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};

		itemDef.modelId = 70350;
		itemDef.primaryMaleModel = 70349;
		itemDef.primaryFemaleModel = 70349;
		itemDef.stackable = false;
		itemDef.rdc2 =1115111;
		break;
case 6395:
	ItemDefinition dfk11 = ItemDefinition.forID(4095);
	itemDef.cloneFrom(dfk11);
	   itemDef.name = "Stripper glove";
		itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};

		itemDef.modelId = 70348;
		itemDef.primaryMaleModel = 70347;
		itemDef.primaryFemaleModel = 70347;
	itemDef.stackable = false;
		break;
case 6396:
	ItemDefinition f41 = ItemDefinition.forID(6619);
	itemDef.cloneFrom(f41);
	   itemDef.name = "Stripper glove";
		itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};

		itemDef.modelId = 70346;
		itemDef.primaryMaleModel = 70345;
		itemDef.primaryFemaleModel = 70345;
		itemDef.stackable = false;
		break;
case 3610:
	ItemDefinition f411 = ItemDefinition.forID(16711);
	itemDef.cloneFrom(f411);
	   itemDef.name = "Demonic full helm";
		itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
		itemDef.modelId = 139931;
		itemDef.primaryMaleModel = 139932;
		itemDef.primaryFemaleModel = 139932;
		itemDef.stackable = false;
		break;
case 3611:
	ItemDefinition demonc2 = ItemDefinition.forID(17259);
	itemDef.cloneFrom(demonc2);
	   itemDef.name = "Demonic platebody";
		itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
		itemDef.modelId = 139933;
		itemDef.primaryMaleModel = 139934;
		itemDef.primaryFemaleModel = 139934;
		itemDef.stackable = false;
		break;
case 3612:
	ItemDefinition demonc21 = ItemDefinition.forID(16689);
	itemDef.cloneFrom(demonc21);
	   itemDef.name = "Demonic platelegs";
		itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
		itemDef.modelId = 139935;
		itemDef.primaryMaleModel = 139936;
		itemDef.primaryFemaleModel = 139936;
		itemDef.stackable = false;
		break;
case 3613:
	ItemDefinition demonc211 = ItemDefinition.forID(16293);
	itemDef.cloneFrom(demonc211);
	   itemDef.name = "Demonic gloves";
		itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
		itemDef.modelId = 139937;
		itemDef.primaryMaleModel = 139938;
		itemDef.primaryFemaleModel = 139938;
		itemDef.stackable = false;
		break;
case 3614:
	ItemDefinition demonc2111 = ItemDefinition.forID(16359);
	itemDef.cloneFrom(demonc2111);
	   itemDef.name = "Demonic boots";
		itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
		itemDef.modelId = 139939;
		itemDef.primaryMaleModel = 139939;
		itemDef.primaryFemaleModel = 139939;
		itemDef.stackable = false;
		break;
case 3615:
	ItemDefinition demonc21111 = ItemDefinition.forID(17361);
	itemDef.cloneFrom(demonc21111);
	   itemDef.name = "Demonic shield";
		itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
		itemDef.modelId = 139940;
		itemDef.primaryMaleModel = 139941;
		itemDef.primaryFemaleModel = 139941;
		itemDef.stackable = false;
		break;
case 13869:

	itemDef.name = "Staff of Sanctum (pokemon)";
	itemDef.modelId = 130182;
	itemDef.primaryMaleModel = 130183;
	itemDef.secondaryMaleModel = 130183;
	itemDef.primaryFemaleModel = 130183;	
	itemDef.secondaryFemaleModel = 130183;
itemDef.spriteScale = 2900;
	itemDef.oldschool = false;
	itemDef.osrs = false;
//	itemDef.rdc2 = 81511;
	break;
case 13866:

	itemDef.name = "Pokem cap";
	itemDef.modelId = 130184;
	itemDef.primaryMaleModel = 130185;
	itemDef.secondaryMaleModel = 130185;
	itemDef.primaryFemaleModel = 130185;	
	itemDef.secondaryFemaleModel = 130185;
//itemDef.spriteScale = 2900;
	itemDef.oldschool = false;
	itemDef.osrs = false;
	break;
case 13963:

	itemDef.name = "Sanctum frost helmet";
	itemDef.modelId = 100016;
	itemDef.primaryMaleModel = 100017;
	itemDef.secondaryMaleModel = 100017;
	itemDef.primaryFemaleModel = 100017;	
	itemDef.secondaryFemaleModel = 100017;
//itemDef.spriteScale = 2900;
	itemDef.spriteScale = 1100;	
	itemDef.oldschool = false;
	itemDef.osrs = false;
	itemDef.modifiedModelColors  = new int[] {7506, 39993,399981,7355, 101};
	itemDef.originalModelColors= new int[] {lblue, lblue,lblue,lblue, 82};
	break;
case 13960:

	itemDef.name = "Sanctum frost body";
	itemDef.modelId = 100018;
	itemDef.primaryMaleModel = 100019;
	itemDef.secondaryMaleModel = 100019;
	itemDef.primaryFemaleModel = 100019;	
	itemDef.secondaryFemaleModel = 100019;
	itemDef.spriteScale = 1500;
	itemDef.spriteTranslateY = -10;
	itemDef.oldschool = false;
	itemDef.osrs = false;
	itemDef.modifiedModelColors  = new int[] {7506, 25,21,39993,39981,7355, 7636,7508,39872,7630,38978,38984,	38986,40012,38954,7369,7363,101};
	itemDef.originalModelColors= new int[] {lblue, lblue,lblue,lblue,lblue,lblue, lblue,lblue,lblue,lblue,lblue,lblue,	lblue,lblue,lblue,lblue,lblue, 82};
	break;
case 13972:

	itemDef.name = "Sanctum frost legs";
	itemDef.modelId = 100020;
	itemDef.primaryMaleModel = 100021;
	itemDef.secondaryMaleModel = 100021;
	itemDef.primaryFemaleModel = 100021;	
	itemDef.secondaryFemaleModel = 100021;
	itemDef.spriteTranslateY = 10;
	itemDef.spriteScale = 2000;	
	itemDef.oldschool = false;
	itemDef.osrs = false;
	itemDef.modifiedModelColors  = new int[] {7506, 39996,21,7355, 101};
	itemDef.originalModelColors= new int[] {lblue, lblue,lblue,lblue, 82};
	break;
case 13860:

	itemDef.name = "Pokem platebody";
	itemDef.modelId = 130186;
	itemDef.primaryMaleModel = 130187;
	itemDef.secondaryMaleModel = 130187;
	itemDef.primaryFemaleModel = 130187;	
	itemDef.secondaryFemaleModel = 130187;
//itemDef.spriteScale = 2900;
	itemDef.oldschool = false;
	itemDef.osrs = false;
	break;
case 13863:

	itemDef.name = "Pokem platelegs";
	itemDef.modelId = 130188;
	itemDef.primaryMaleModel = 130189;
	itemDef.secondaryMaleModel = 130189;
	itemDef.primaryFemaleModel = 130189;	
	itemDef.secondaryFemaleModel = 130189;
//itemDef.spriteScale = 2900;
	itemDef.oldschool = false;
	itemDef.osrs = false;
	break;
/*case 10531:	
ItemDefinition shard1 = ItemDefinition.forID(49677);
itemDef.cloneFrom(shard1);
itemDef.modifiedModelColors = new int[] {49088,49046,47382,49946,49707,45534};
itemDef.originalModelColors = new int[] {green,olive,green,olive,green,green};
itemDef.name = "Cracked Shard";
itemDef.oldschool = true;
itemDef.spriteScale = 600;	
itemDef.osrs = true;
break;*/
case 10533:	
ItemDefinition shard2 = ItemDefinition.forID(49677);
itemDef.cloneFrom(shard2);
itemDef.modifiedModelColors = new int[] {49088,49046,47382,49946,49707,45534};
itemDef.originalModelColors = new int[] {brown,orange,brown,orange,brown,brown};
itemDef.name = "Astral Shard";
itemDef.oldschool = true;
itemDef.spriteScale = 600;	
itemDef.osrs = true;
break;
case 10534:	
ItemDefinition shard3 = ItemDefinition.forID(49677);
itemDef.cloneFrom(shard3);
itemDef.modifiedModelColors = new int[] {49088,49046,47382,49946,49707,45534};
itemDef.originalModelColors = new int[] {lblue,dblue,lblue,dblue,lblue,lblue};
itemDef.name = "Enchanted Shard";
itemDef.spriteScale = 600;	
itemDef.oldschool = true;
itemDef.osrs = true;
break;

case 10535:	
ItemDefinition shard4 = ItemDefinition.forID(49677);
itemDef.cloneFrom(shard4);
itemDef.modifiedModelColors = new int[] {49088,49046,47382,49946,49707,45534};
itemDef.originalModelColors = new int[] {maroon,red,maroon,red,maroon,indigo};
itemDef.name = "Corrupted Shard";
itemDef.oldschool = true;

itemDef.spriteScale = 600;	
itemDef.osrs = true;
break;
case 10536:	
ItemDefinition shard5 = ItemDefinition.forID(49677);
itemDef.cloneFrom(shard5);
itemDef.modifiedModelColors = new int[] {49088,49046,47382,49946,49707,45534};
itemDef.originalModelColors = new int[] {purple,magenta,purple,purple,magenta,magenta};
itemDef.name = "Celestial Shard";
itemDef.oldschool = true;
itemDef.spriteScale = 600;	
itemDef.osrs = true;
break;
case 10537:	
ItemDefinition shard6 = ItemDefinition.forID(49677);
itemDef.cloneFrom(shard6);
itemDef.modifiedModelColors = new int[] {49088,49046,47382,49946,49707,45534};
itemDef.originalModelColors = new int[] {yellow,32718,32718,yellow,32718,32718};
itemDef.name = "Omega Shard";
itemDef.spriteScale = 600;	
itemDef.oldschool = true;
itemDef.osrs = true;
break;
case 13981:

	itemDef.name = "Frosty blade (off-hand)";
	itemDef.modelId = 130195;
	itemDef.primaryMaleModel = 130196;
	itemDef.secondaryMaleModel = 130196;
	itemDef.primaryFemaleModel = 130196;	
	itemDef.secondaryFemaleModel = 130196;
itemDef.spriteScale = 2500;
itemDef.spriteRoll = 900;
	itemDef.oldschool = false;
	itemDef.osrs = false;
	break;
case 13979:

	itemDef.name = "Frosty blade (main-hand)";
	itemDef.modelId = 130195;
	itemDef.primaryMaleModel = 130198;
	itemDef.secondaryMaleModel = 130198;
	itemDef.primaryFemaleModel = 130198;	
	itemDef.secondaryFemaleModel = 130198;
//itemDef.spriteScale = 2900;
	itemDef.spriteRoll = 200;
	itemDef.spriteScale = 2500;
	itemDef.oldschool = false;
	itemDef.osrs = false;
	break;
case 15246:
	ItemDefinition bfb = ItemDefinition.forID(6020);
	itemDef.cloneFrom(bfb);
	itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
	itemDef.name = "<col=4CAF50>Collector wealth ring";
	itemDef.rdc3 = 9921144;
	break;
	
case 40510:
	ItemDefinition jno511 = ItemDefinition.forID(4129);
	itemDef.cloneFrom(jno511);
			itemDef.name = "Sanctum frost boots";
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
		itemDef.originalModelColors = new int[] {93};
		itemDef.oldschool = false;
		itemDef.osrs = false;
			break;

case 13920:
	itemDef.name = "Universal Master helm";
	ItemDefinition predator_helm = ItemDefinition.forID(4716);
	itemDef.cloneFrom(predator_helm);
	itemDef.modelId = 42208;
	itemDef.itemActions = new String[5];
	itemDef.itemActions[1] = "Wear";
	itemDef.itemActions[4] = "Drop";
	itemDef.primaryMaleModel = 42209;
	itemDef.primaryFemaleModel = 42209;
	itemDef.originalModelColors = new int[1];
	itemDef.originalModelColors[0] = 95;
	itemDef.modifiedModelColors = new int[1];
	itemDef.modifiedModelColors[0] = 51;
	
	break;//arlo	
case 13908:
	itemDef.name = "Universal Master body";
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
itemDef.originalModelColors[0] = 95;
itemDef.modifiedModelColors = new int[1];
itemDef.modifiedModelColors[0] = 51;
//		itemDef.spriteScale = 150;
	break;
case 13914:
	itemDef.name = "Universal Master legs";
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
	itemDef.originalModelColors[0] = 95;
	itemDef.modifiedModelColors = new int[1];
	itemDef.modifiedModelColors[0] = 51;
	break;
//has to be my way or no way.
	}
		return false;

}
}	
