package ps.disergent.client;

public class ItemDefPets {
	
	public static boolean get(ItemDefinition itemDef) {
		   switch (itemDef.id) {
		   //WEAPONS
		   case 20121:
			   itemDef.name = "Chicken";
			   itemDef.modelId = 23905;
				itemDef.spriteScale = 2200;//zoom
				itemDef.spriteRoll = 175;//rotationx
				itemDef.spritePitch = 160;//rotationy
				itemDef.spriteTranslateX =10;//x / left right
				itemDef.spriteTranslateY = 5;//yz / up down
				itemDef.itemActions = new String[] {null,null, null, null, "Summon"};
itemDef.oldschool = true;
itemDef.osrs = true;
itemDef.modifiedModelColors = new int[] { 6474,
	    6470,
	    6466,
	    8896};
itemDef.originalModelColors = new int[] {  5660,
	    6932,
	    7056,
	    8121};

				break;
		   case 20124:
			   itemDef.name = "Duck";
				
				itemDef.modelId = 26873 ;
				itemDef.primaryFemaleModel = 26873;
				itemDef.primaryMaleModel = 26873;
				itemDef.spriteScale = 800;
				itemDef.spriteRoll = 50;
				itemDef.spriteTranslateX = 1;
				itemDef.spriteTranslateY = 0;
				itemDef.spriteYaw = 1;
				itemDef.spritePitch = 50;
			
		itemDef.oldschool = true;
		itemDef.osrs = true;
				itemDef.itemActions = new String[] {null, null, "Summon", null, "Drop"};break;
		   case 20125:
			   itemDef.name = "Stray dog";
			   itemDef.modelId = 18168;
				itemDef.spriteScale = 700;//zoom
				itemDef.spriteRoll = 175;//rotationx
				itemDef.spritePitch = 160;//rotationy
				itemDef.spriteTranslateX = 15;//x / left right
				itemDef.spriteTranslateY = 30;//yz / up down
				itemDef.itemActions = new String[] {null,null, null, null, "Summon"};
				itemDef.oldschool = true;
				itemDef.osrs = true;
				//itemDef.originalModelColors = new int[] {40, 40, 40, 40, 40, 40, 40};
				//itemDef.modifiedModelColors = new int[] {8637, 8631, 8646, 8650, 8654, 8658, 10401};
				break;
		   case 20126:
			   itemDef.name = "Wolf";
			   itemDef.modelId = 26264;
				itemDef.spriteScale = 2800;//zoom
				itemDef.spriteRoll = 100;//rotationx
				itemDef.spritePitch = 0;//rotationy
				itemDef.spriteTranslateX = 5;//x / left right
				itemDef.spriteTranslateY = 0;//yz / up down
				itemDef.itemActions = new String[] {null,null, null, null, "Summon"};
				itemDef.originalModelColors = new int[] {262};
				itemDef.modifiedModelColors = new int[] {16};
				itemDef.oldschool = true;
				itemDef.osrs = true;
				break;
		   case 20127:
			   itemDef.name = "Angry bear";
			   itemDef.modelId = 18882;
				itemDef.spriteScale = 3300;//zoom
				itemDef.spriteRoll = 100;//rotationx
				itemDef.spritePitch = 0;//rotationy
				itemDef.spriteTranslateX = 5;//x / left right
				itemDef.spriteTranslateY = 0;//yz / up down
				itemDef.oldschool = true;
				itemDef.osrs = true;
				itemDef.itemActions = new String[] {null,null, null, null, "Summon"};
				itemDef.modifiedModelColors = new int[] { 0,
					    10262,
					    10266,
					    10258,
					    49,
					    41};
				itemDef.originalModelColors = new int[] { 654,
					    4785,
					    5027,
					    3870,
					    4672,
					    4808};
				break;
		   case 20128:
			   itemDef.name = "Tarantula ";
			   itemDef.modelId = 31098;
				itemDef.spriteScale = 2500;//zoom
				itemDef.spriteRoll = 175;//rotationx
				itemDef.spritePitch = 160;//rotationy
				itemDef.spriteTranslateX = 5;//x / left right
				itemDef.spriteTranslateY = -15;//yz / up down
				itemDef.itemActions = new String[] {null,null, null, null, "Summon"};
				//	itemDef.originalModelColors = new int[] {20, 20, 20, 20, 20, 20, 20, 20, 20, 20, 20, 20, 20};
				//	itemDef.modifiedModelColors = new int[] {65451, 933, 926, 3889, 1957, 4015, 2888, 685, 945, 929, 710, 565, 6088};
				break;
		   case 20129:
			   itemDef.name = "Saberwolf";
			   itemDef.modelId = 37362;
				itemDef.spriteScale = 2800;//zoom
				itemDef.spriteRoll = 100;//rotationx
				itemDef.spritePitch = 0;//rotationy
				itemDef.spriteTranslateX = 5;//x / left right
				itemDef.spriteTranslateY = 0;//yz / up down
				itemDef.itemActions = new String[] {null,null, null, null, "Summon"};
				//itemDef.originalModelColors = new int[] {262};
			//	itemDef.modifiedModelColors = new int[] {16};
				itemDef.oldschool = true;
				itemDef.osrs = true;
				break;
		   case 20130:
			   itemDef.name = "Shadow bat";
			   itemDef.modelId = 30503;
				itemDef.spriteScale = 2300;//zoom
				itemDef.spriteRoll = 175;//rotationx
				itemDef.spritePitch = 160;//rotationy
				itemDef.spriteTranslateX = 5;//x / left right
				itemDef.spriteTranslateY = 80;//yz / up down
				itemDef.itemActions = new String[] {null,null, null, null, "Summon"};
				itemDef.originalModelColors = new int[] {21, 21, 21 ,21,20,20,21,21};
				itemDef.modifiedModelColors = new int[] {5958, 2989, 3008, 59303, 1994, 3016, 3012, 1988};
				break;
		   case 20131:
			   itemDef.name = "Shadow lobster";
			   itemDef.modelId = 30537;
				itemDef.spriteScale = 2200;//zoom
				itemDef.spriteRoll = 175;//rotationx
				itemDef.spritePitch = 160;//rotationy
				itemDef.spriteTranslateX = 5;//x / left right
				itemDef.spriteTranslateY = -10;//yz / up down
				itemDef.itemActions = new String[] {null,null, null, null, "Summon"};
					itemDef.originalModelColors = new int[] {20, 20, 20 ,20,20,20,20,21,21};
					itemDef.modifiedModelColors = new int[] {32910, 32906, 33030, 32794, 32786, 33666, 32790, 10471, 10475};
				break;
		   case 20132:
			   itemDef.name = "Frogeel";
			   itemDef.modelId = 22770;
			   itemDef.spriteScale = 2200;//zoom
				itemDef.spriteRoll = 100;//rotationx
				itemDef.spritePitch = 0;//rotationy
				itemDef.spriteTranslateX = 5;//x / left right
				itemDef.spriteTranslateY = 0;//yz / up down
			
				itemDef.itemActions = new String[] {null,null, null, null, "Summon"};
				itemDef.oldschool = true;
				itemDef.osrs = true;
			//	itemDef.originalModelColors = new int[]{20, 21, 21,20,21,21,22};
			//	itemDef.modifiedModelColors = new int[] {6439, 12510, 12519,6319, 55184, 60312, 52176};
				break;
		   case 20133:
			   itemDef.name = "Hellhound";
			
			
				itemDef.modelId = 26252 ;
				   itemDef.spriteScale = 3850;//zoom
					itemDef.spriteRoll = 100;//rotationx
					itemDef.spritePitch = 0;//rotationy
					itemDef.spriteTranslateX = 5;//x / left right
					itemDef.spriteTranslateY = 0;//yz / up down
			   itemDef.oldschool = true;
			   itemDef.osrs = true;
				itemDef.itemActions = new String[] {null, null, "Summon", null, "Drop"};break;
		   case 20134:
			   itemDef.name = "Void";
			   itemDef.modelId = 30436;
				itemDef.spriteScale = 3200;//zoom
				itemDef.spriteRoll = 175;//rotationx
				itemDef.spritePitch = 160;//rotationy
				itemDef.spriteTranslateX = 1;//x / left right
				itemDef.spriteTranslateY = -40;//yz / up down
				itemDef.itemActions = new String[] {null,null, null, null, "Summon"};
				itemDef.originalModelColors = new int[]{11520, 11520, 11520,11520,11520,11520,11520};
				itemDef.modifiedModelColors = new int[] {10772, 21902, 21778,21784, 21782, 10421, 21578};
				break;
		   case 19475:
			   itemDef.name = "Energy spirit";
			   itemDef.modelId = 172;
				itemDef.spriteScale = 2300;//zoom
				itemDef.spriteRoll = 175;//rotationx
				itemDef.spritePitch = 160;//rotationy
			//	itemDef.spriteTranslateX = 1;//x / left right
				itemDef.spriteTranslateY = 70;//yz / up down
				itemDef.itemActions = new String[] {null,null, null, null, "Summon"};
	itemDef.oldschool = true;
	itemDef.osrs = true;
	itemDef.modifiedModelColors = new int[]{ 111,
		    107,
		    103,
		    115,
		    99,
		    94};
	itemDef.originalModelColors = new int[] { 
			24976,
		    24973,
		    24971,
		    25106,
		    24726,
		    24606};
	
				break;
		   case 19476:
			   itemDef.name = "Terror bird";
			   itemDef.modelId = 31096;
				itemDef.spriteScale = 3400;//zoom
				itemDef.spriteRoll = 175;//rotationx
				itemDef.spritePitch = 160;//rotationy
				itemDef.spriteTranslateX = 1;//x / left right
				itemDef.spriteTranslateY = -40;//yz / up down
				itemDef.itemActions = new String[] {null,null, null, null, "Summon"};
				//	itemDef.originalModelColors = new int[]{20, 20, 20,20,20,20,20,20,20};
				//	itemDef.modifiedModelColors = new int[] {6437, 6957, 6837,6841, 6717, 43352, 7370, 43200, 43183};
				break;
		   case 19477:
			   itemDef.name = "Bloodreaver";
			   itemDef.modelId = 27823;
				itemDef.spriteScale = 4000;//zoom
				itemDef.spriteRoll = 175;//rotationx
				itemDef.spritePitch = 160;//rotationy
				itemDef.spriteTranslateX = 1;//x / left right
				itemDef.spriteTranslateY = -40;//yz / up down
				itemDef.itemActions = new String[] {null,null, null, null, "Summon"};
				break;
				
		   case 19478:
			   itemDef.name = "Giant ent";
			   itemDef.modelId = 11979;
				itemDef.spriteScale = 4000;//zoom
				itemDef.spriteRoll = 175;//rotationx
				itemDef.spritePitch = 160;//rotationy
				itemDef.spriteTranslateX = -10;//x / left right
				itemDef.spriteTranslateY = -60;//yz / up down
				itemDef.itemActions = new String[] {null,null, null, null, "Summon"};
				itemDef.oldschool = true;
				itemDef.osrs = true;
				itemDef.modifiedModelColors = new int[]{6600,
			    7473,
			    7469,
			    7461};
			itemDef.originalModelColors = new int[] { 3484,
				    3608,
				    3604,
				    3856};
				break;
		   case 19479:
			   itemDef.name = "Giant skull";
			   itemDef.modelId = 21189;
			   itemDef.spriteScale = 4000;//zoom
				itemDef.spriteRoll = 175;//rotationx
	itemDef.spritePitch = 160;//rotationy
			//	itemDef.spriteTranslateX = -10;//x / left right
				itemDef.spriteTranslateY = -30;//yz / up down
				itemDef.itemActions = new String[] {null,null, null, null, "Summon"};
				itemDef.oldschool = true;
				itemDef.osrs = true;
				break;
		   case 19480:
			   itemDef.name = "Minotaur";
			//   itemDef.modelId = 30520;
			   itemDef.modelId = 37293;
			   itemDef.spriteScale = 6200;
				itemDef.spriteRoll = 100;//rotationx
				itemDef.spritePitch = 0;//rotationy
				itemDef.spriteTranslateX = 5;//x / left right
				itemDef.spriteTranslateY = 0;//yz / up down
			
				itemDef.oldschool = true;
				itemDef.osrs = true;
				itemDef.itemActions = new String[] {null,null, null, null, "Summon"};
				break;
		   case 19481:
			   itemDef.name = "Unicorn stallion";
			   itemDef.modelId = 31101;
				itemDef.spriteScale = 3600;//zoom
				itemDef.spriteRoll = 175;//rotationx
				itemDef.spritePitch = 160;//rotationy
				itemDef.spriteTranslateX = 0;//x / left right
				itemDef.spriteTranslateY = -80;//yz / up down
				itemDef.itemActions = new String[] {null,null, null, null, "Summon"};
				itemDef.originalModelColors = new int[]{20, 20,20,20,20,20,20};
				itemDef.modifiedModelColors = new int[] {5576, 6602, 5572,6352, 6356, 6348, 11224};
				break;
		   case 19482:
			   itemDef.name = "Tortoise";
			   itemDef.modelId = 17273;
				itemDef.spriteScale = 2100;//zoom
				itemDef.spriteRoll = 100;//rotationx
				itemDef.spritePitch = 0;//rotationy
				itemDef.spriteTranslateX = 40;//x / left right
				itemDef.spriteTranslateY = 60;//yz / up down
				itemDef.itemActions = new String[] {null,null, null, null, "Summon"};
				itemDef.oldschool = true;
				itemDef.osrs = true;
			//	itemDef.originalModelColors = new int[]{0, 20,20,21,21,21,21,21,21};
			//	itemDef.modifiedModelColors = new int[] {4003, 4007, 4005,5392, 5388, 5268, 22, 5318, 5309};
				break;
		   case 19483:
			   itemDef.name = "Vulture";
			   itemDef.modelId = 6458;
				itemDef.spriteScale = 3100;//zoom
				itemDef.spriteRoll = 175;//rotationx
				itemDef.spritePitch = 200;//rotationy
				itemDef.spriteTranslateX = 0;//x / left right
				itemDef.spriteTranslateY = -20;//yz / up down
				itemDef.itemActions = new String[] {null,null, null, null, "Summon"};
				//itemDef.originalModelColors = new int[] {20, 20,20,20,21,21};
				//itemDef.modifiedModelColors = new int[]  {2735, 2615, 2611,654, 2712,2836};
				itemDef.oldschool = true;
				itemDef.osrs = true;
				break;
		   case 19484:
			   itemDef.name = "Ganorunt pet";
			   itemDef.modelId = 13895;
				itemDef.spriteScale = 2000;//zoom
				itemDef.spriteRoll = 175;//rotationx
				itemDef.spritePitch = 160;//rotationy
				itemDef.spriteTranslateX = 10;//x / left right
				itemDef.spriteTranslateY = -40;//yz / up down
				itemDef.itemActions = new String[] {null,null, null, null, "Summon"};
				//itemDef.originalModelColors = new int[]  {20,20,20,20,20,20,20,20};
				//itemDef.modifiedModelColors = new int[] {10450, 10454, 26706,10330, 26690,26698,26702,26694};
				break;
		   case 19485:
			   itemDef.name = "Air troll";
			   itemDef.modelId = 3752;
				itemDef.spriteScale = 2500;//zoom
				itemDef.spriteRoll = 175;//rotationx
				itemDef.spritePitch = 300;//rotationy
				itemDef.spriteTranslateX = 0;//x / left right
				itemDef.spriteTranslateY = 20;//yz / up down
				itemDef.itemActions = new String[] {null,null, null, null, "Summon"};
			itemDef.originalModelColors = new int[]{29784};
				itemDef.modifiedModelColors = new int[]{61};
				itemDef.oldschool = true;
				break;
		   case 19486:
			   itemDef.name = "Water titan";
			   itemDef.modelId = 30474;
				itemDef.spriteScale = 5500;//zoom
				itemDef.spriteRoll = 175;//rotationx
				itemDef.spritePitch = 160;//rotationy
				itemDef.spriteTranslateX = -10;//x / left right
				itemDef.spriteTranslateY = -60;//yz / up down
				itemDef.itemActions = new String[] {null,null, null, null, "Summon"};
			
				itemDef.originalModelColors = new int[]{20,20,20,20,20,20,21,21};
			itemDef.modifiedModelColors = new int[]{2601, 2716, 2481,3484, 3604,2964,3365,3489};
				
				break;
		   case 19487:
			   itemDef.name = "Earth titan";
			   itemDef.modelId = 30472;
				itemDef.spriteScale = 6000;//zoom
				itemDef.spriteRoll = 175;//rotationx
				itemDef.spritePitch = 160;//rotationy
				itemDef.spriteTranslateX = -10;//x / left right
				itemDef.spriteTranslateY = -60;//yz / up down
				itemDef.itemActions = new String[] {null,null, null, null, "Summon"};
				itemDef.originalModelColors  = new int[] {10,11,10,10,10,11,10,10,11,10,10,11,11};
				itemDef.modifiedModelColors = new int[] {15774, 17686, 15779,5272,17709, 17713,14872,17587,21665,16557,17575,11191,11181};
				
				break;
		   case 19488:
			   itemDef.name = "Pak yak";
			   itemDef.modelId = 23892;
				itemDef.spriteScale = 3800;//zoom
				itemDef.spriteRoll = 230;//rotationx
				itemDef.spritePitch = 160;//rotationy
				itemDef.spriteTranslateX = 20;//x / left right
				itemDef.spriteTranslateY = 10;//yz / up down
				itemDef.itemActions = new String[] {null,null, null, null, "Summon"};
				itemDef.originalModelColors  = new int[] {10,10,10,10,10,11,11,11,11,11,12};
				itemDef.modifiedModelColors = new int[] {8530, 10462, 5425,8770,10456, 8410,7366,10469,7566,8633,5413};
				
				break;
		   case 19489:
			   itemDef.name = "Geyser titan";
			   itemDef.modelId = 30538;
				itemDef.spriteScale = 6400;//zoom
				itemDef.spriteRoll = 230;//rotationx
				itemDef.spritePitch = 160;//rotationy
				itemDef.spriteTranslateX = 20;//x / left right
				itemDef.spriteTranslateY = -50;//yz / up down
				itemDef.itemActions = new String[] {null,null, null, null, "Summon"};
		//	itemDef.originalModelColors = new int[] {10,10,10,10,11,11,11,11,11};
		//	itemDef.modifiedModelColors = new int[] {10324, 10332, 37999,37072,36048, 36042,39132,41077,38102};
				
				break;
		   case 19490:
			   itemDef.name = "Bloodtinger";
			   itemDef.modelId = 30475;
				itemDef.spriteScale = 1100;//zoom
				itemDef.spriteRoll = 230;//rotationx
				itemDef.spritePitch = 160;//rotationy
				itemDef.spriteTranslateX = 0;//x / left right
				itemDef.spriteTranslateY = 0;//yz / up down
				itemDef.itemActions = new String[] {null,null, null, null, "Summon"};
					itemDef.originalModelColors= new int[] {10,10,10,10};
			itemDef.modifiedModelColors  = new int[] {3501, 3625, 8410,8414};
				
				
				break;
		   case 13300:
			   itemDef.name = "Baby appa";
			   itemDef.modelId = 37050;
			   itemDef.primaryFemaleModel = 37050;
			   itemDef.primaryMaleModel = 37050;
			   itemDef.spriteScale = 6800;
			   itemDef.spriteRoll = 140;
			   itemDef.spritePitch = 50;
			   
			// itemDef.rdc2 = 25922;
				itemDef.itemActions = new String[] {null, null, "Summon", null, "Drop"};
					   break;

		   case 13301:
			   itemDef.name = "Spooky";
			   itemDef.modelId = 37051;
			   itemDef.primaryFemaleModel = 37051;
			   itemDef.primaryMaleModel = 37051;
			   itemDef.spriteScale = 2220;
			   itemDef.spriteRoll = 250;
			   itemDef.spritePitch = 50;
			   itemDef.rdc2 = 66351491;//611341491
				itemDef.itemActions = new String[] {null, null, "Summon", null, "Drop"};
					   break;
		   case 13302:
			   itemDef.name = "Blood spider";
			   itemDef.modelId = 37052;
			   itemDef.primaryFemaleModel = 37052;
			   itemDef.primaryMaleModel = 37052;
			   itemDef.spriteScale = 8700;
			   itemDef.spriteRoll = 400;
			   itemDef.spritePitch = 50;
			   itemDef.rdc2 =1039999;
				itemDef.itemActions = new String[] {null, null, "Summon", null, "Drop"};
					   break;
		   case 13303:
			   itemDef.name = "Falcon";
			   itemDef.modelId = 37054;
			   itemDef.primaryFemaleModel = 37054;
			   itemDef.primaryMaleModel = 37054;
			   itemDef.spriteScale = 5000;
			   itemDef.spriteRoll = 120;
			   itemDef.spritePitch = 50;
			 itemDef.rdc2 = 300000000;
				itemDef.itemActions = new String[] {null, null, "Summon", null, "Drop"};
					   break;
		   case 13304:
			   itemDef.name = "Pet Bebot (legendary)";
			   itemDef.modelId = 37055;
			   itemDef.primaryFemaleModel = 37055;
			   itemDef.primaryMaleModel = 37055;
			   itemDef.spriteScale = 3500;
			   itemDef.spriteRoll = 50;
			   itemDef.spritePitch = 50;
				itemDef.itemActions = new String[] {null, null, "Summon", null, "Drop"};
					   break;
		   case 13305:
			   itemDef.name = "Pet Dracula (legendary)";
			   itemDef.modelId = 37056;
			   itemDef.primaryFemaleModel = 37056;
			   itemDef.primaryMaleModel = 37056;
			   itemDef.spriteScale = 2300;
			   itemDef.spriteRoll = 50;
			   itemDef.spritePitch = 50;
				itemDef.itemActions = new String[] {null, null, "Summon", null, "Drop"};
					   break;
		   case 13306:
			   itemDef.name = "Pet blox-goblin (uncommon)";
			   int goblinz = 37057;
			itemDef.modelId = goblinz ;
			   itemDef.primaryFemaleModel = goblinz;
			   itemDef.primaryMaleModel = goblinz;
			   itemDef.spriteScale = 4500;
			   itemDef.spriteRoll = 50;
			   itemDef.spritePitch = 50;
				itemDef.itemActions = new String[] {null, null, "Summon", null, "Drop"};
					   break;	
		   case 13307:
			   itemDef.name = "Pet blox-skeleton (uncommon)";
			   int boxling = 37058;
			itemDef.modelId = boxling ;
			   itemDef.primaryFemaleModel = boxling;
			   itemDef.primaryMaleModel = boxling;
			   itemDef.spriteScale = 4500;
			   itemDef.spriteRoll = 50;
			   itemDef.spritePitch = 50;
				itemDef.itemActions = new String[] {null, null, "Summon", null, "Drop"};
					   break;
	case 13308:
	itemDef.name = "Pet blox-witch (uncommon)";
	int bloxwitch = 37059;
	itemDef.modelId = bloxwitch ;
	itemDef.primaryFemaleModel = bloxwitch;
	itemDef.primaryMaleModel = bloxwitch;
	itemDef.spriteScale = 4500;
	itemDef.spriteRoll = 50;
	itemDef.spritePitch = 50;
	itemDef.itemActions = new String[] {null, null, "Summon", null, "Drop"};
	break;		
	case 989:
		itemDef.itemActions = new String[] {null, null,"Enchant-keys", null, "Drop"};
		break;
	case 13309:
		itemDef.name = "Pet blox-wizard (uncommon)";
		int bloxwiz = 37060;
		itemDef.modelId = bloxwiz ;
		itemDef.primaryFemaleModel = bloxwiz;
		itemDef.primaryMaleModel = bloxwiz;
		itemDef.spriteScale = 4500;
		itemDef.spriteRoll = 50;
		itemDef.spritePitch = 50;
		itemDef.itemActions = new String[] {null, null, "Summon", null, "Drop"};
		break; 
	case 13310:
		itemDef.name = "Pet blox-zombie (uncommon)";
		int bloxzombie = 37061;
		itemDef.modelId = bloxzombie ;
		itemDef.primaryFemaleModel = bloxzombie;
		itemDef.primaryMaleModel = bloxzombie;
		itemDef.spriteScale = 4500;
		itemDef.spriteRoll = 50;
		itemDef.spriteTranslateX = 1;
		itemDef.spriteTranslateY = 1;
		itemDef.spriteYaw = 1;
		itemDef.spritePitch = 50;
		itemDef.itemActions = new String[] {null, null, "Summon", null, "Drop"};
		break; 		 
	case 13311:
		itemDef.name = "Pet Botcrab (rare)";
		int botcrab = 37062;
		itemDef.modelId = botcrab ;
		itemDef.primaryFemaleModel = botcrab;
		itemDef.primaryMaleModel = botcrab;
		itemDef.spriteScale = 3800;
		itemDef.spriteRoll = 400;
		itemDef.spriteTranslateX = 1;
		itemDef.spriteTranslateY = 1;
		itemDef.spriteYaw = 1;
		itemDef.spritePitch = 50;
		itemDef.itemActions = new String[] {null, null, "Summon", null, "Drop"};
		break;	 
	case 13312:
		itemDef.name = "Pet Clown (premium)";
		int clown = 37063;
		itemDef.modelId = clown ;
		itemDef.primaryFemaleModel = clown;
		itemDef.primaryMaleModel = clown;
		itemDef.spriteScale = 9500;
		itemDef.spriteRoll = 50;
		itemDef.spriteTranslateX = 1;
		itemDef.spriteTranslateY = 1;
		itemDef.spriteYaw = 1;
		itemDef.spritePitch = 50;
		itemDef.itemActions = new String[] {null, null, "Summon", null, "Drop"};
		break; 			 
	case 13313:
		itemDef.name = "Pet Sunbird (rare)";
		int sunbird = 37064;
		itemDef.modelId = sunbird ;
		itemDef.primaryFemaleModel = sunbird;
		itemDef.primaryMaleModel = sunbird;
		itemDef.spriteScale = 13000;
		itemDef.spriteRoll = 50;
		itemDef.spriteTranslateX = 1;
		itemDef.spriteTranslateY = 1;
		itemDef.spriteYaw = 1;
		itemDef.spritePitch = 50;
		itemDef.itemActions = new String[] {null, null, "Summon", null, "Drop"};
		break; 			 
	case 13314:
		itemDef.name = "Pet Ooze (diamond)";
		int draflame = 37065;
		itemDef.modelId = draflame ;
		itemDef.primaryFemaleModel = draflame;
		itemDef.primaryMaleModel = draflame;
		itemDef.spriteScale = 3000;
		itemDef.spriteRoll = 50;
		itemDef.spriteTranslateX = 1;
		itemDef.spriteTranslateY = 1;
		itemDef.spriteYaw = 1;
		itemDef.spritePitch = 50;
		itemDef.itemActions = new String[] {null, null, "Summon", null, "Drop"};
		break; 	
	case 13315:
		itemDef.name = "Pet Fuzz (uncommon)";
		int beetle = 37066;
		itemDef.modelId = beetle ;
		itemDef.primaryFemaleModel = beetle;
		itemDef.primaryMaleModel = beetle;
		itemDef.spriteScale = 3200;
		itemDef.spriteRoll = 50;
		itemDef.spriteTranslateX = 1;
		itemDef.spriteTranslateY = 1;
		itemDef.spriteYaw = 1;
		itemDef.spritePitch = 50;
		itemDef.itemActions = new String[] {null, null, "Summon", null, "Drop"};
		break; 	
	case 13316:
		itemDef.name = "Pet Viri (common)";
		int foxy = 37067;
		itemDef.modelId = foxy ;
		itemDef.primaryFemaleModel = foxy;
		itemDef.primaryMaleModel = foxy;
		itemDef.spriteScale = 3000;
		itemDef.spriteRoll = 50;
		itemDef.spriteTranslateX = 1;
		itemDef.spriteTranslateY = 1;
		itemDef.spriteYaw = 1;
		itemDef.spritePitch = 50;
		itemDef.itemActions = new String[] {null, null, "Summon", null, "Drop"};
		break; 	
	case 13317:
		itemDef.name = "Pet Apetron (rare)";
		int apebot = 37068;
		itemDef.modelId = apebot ;
		itemDef.primaryFemaleModel = apebot;
		itemDef.primaryMaleModel = apebot;
		itemDef.spriteScale = 3500;
		itemDef.spriteRoll = 50;
		itemDef.spriteTranslateX = 1;
		itemDef.spriteTranslateY = 1;
		itemDef.spriteYaw = 1;
		itemDef.spritePitch = 50;
		itemDef.itemActions = new String[] {null, null, "Summon", null, "Drop"};
		break; 	
	case 13318:
		itemDef.name = "Pet Drillbot (rare)";
		int Drillbot = 37069;
		itemDef.modelId = Drillbot ;
		itemDef.primaryFemaleModel = Drillbot;
		itemDef.primaryMaleModel = Drillbot;
		itemDef.spriteScale = 3000;
		itemDef.spriteRoll = 50;
		itemDef.spriteTranslateX = 1;
		itemDef.spriteTranslateY = 1;
		itemDef.spriteYaw = 1;
		itemDef.spritePitch = 50;
		itemDef.itemActions = new String[] {null, null, "Summon", null, "Drop"};
		break; 	
	case 13319:
		itemDef.name = "Pet Shiny (rare)";
		int Shiny = 37070;
		itemDef.modelId = Shiny ;
		itemDef.primaryFemaleModel = Shiny;
		itemDef.primaryMaleModel = Shiny;
		itemDef.spriteScale = 3500;
		itemDef.spriteRoll = 50;
		itemDef.spriteTranslateX = 1;
		itemDef.spriteTranslateY = 1;
		itemDef.spriteYaw = 1;
		itemDef.spritePitch = 50;
		itemDef.itemActions = new String[] {null, null, "Summon", null, "Drop"};
		break; 	
	case 13320:
		itemDef.name = "Pet Cactus (common)";
		int cactus = 37071;
		itemDef.modelId = cactus ;
		itemDef.primaryFemaleModel = cactus;
		itemDef.primaryMaleModel = cactus;
		itemDef.spriteScale = 3000;
		itemDef.spriteRoll = 50;
		itemDef.spriteTranslateX = 1;
		itemDef.spriteTranslateY = 1;
		itemDef.spriteYaw = 1;
		itemDef.spritePitch = 50;
		itemDef.itemActions = new String[] {null, null, "Summon", null, "Drop"};
		break; 		 
	case 13321:
		itemDef.name = "Pet Roger (rare)";
		int Roger = 37072;
		itemDef.modelId = Roger ;
		itemDef.primaryFemaleModel = Roger;
		itemDef.primaryMaleModel = Roger;
		itemDef.spriteScale = 2400;
		itemDef.spriteRoll = 50;
		itemDef.spriteTranslateX = 1;
		itemDef.spriteTranslateY = 1;
		itemDef.spriteYaw = 1;
		itemDef.spritePitch = 50;
		itemDef.itemActions = new String[] {null, null, "Summon", null, "Drop"};
		break; 		 
	case 13322:
		itemDef.name = "Pet Cyan (rare)";
		int cyan = 37073;
		itemDef.modelId = cyan ;
		itemDef.primaryFemaleModel = cyan;
		itemDef.primaryMaleModel = cyan;
		itemDef.spriteScale = 2500;
		itemDef.spriteRoll = 50;
		itemDef.spriteTranslateX = 1;
		itemDef.spriteTranslateY = 1;
		itemDef.spriteYaw = 1;
		itemDef.spritePitch = 50;
		itemDef.itemActions = new String[] {null, null, "Summon", null, "Drop"};
		break;		 
	case 13323:
		itemDef.name = "Pet Dizzy (rare)";
		int dizzy = 37074;
		itemDef.modelId = dizzy ;
		itemDef.primaryFemaleModel = dizzy;
		itemDef.primaryMaleModel = dizzy;
		itemDef.spriteScale = 3000;
		itemDef.spriteRoll = 50;
		itemDef.spriteTranslateX = 1;
		itemDef.spriteTranslateY = 1;
		itemDef.spriteYaw = 1;
		itemDef.spritePitch = 50;
		itemDef.originalModelColors = new int[] {1, 1, 1, 1, 127, 1, 1,1};
		itemDef.modifiedModelColors = new int[] {36663, -28873, -26828, -31935, 0, 126, -6731,-8369};
		
		itemDef.itemActions = new String[] {null, null, "Summon", null, "Drop"};
		break;
	case 13324:
		itemDef.name = "Pet Mush (rare)";
		int mush1 = 37075;
		itemDef.modelId = mush1 ;
		itemDef.primaryFemaleModel = mush1;
		itemDef.primaryMaleModel = mush1;
		itemDef.spriteScale = 2200;
		itemDef.spriteRoll = 50;
		itemDef.spriteTranslateX = 1;
		itemDef.spriteTranslateY = 1;
		itemDef.spriteYaw = 1;
		itemDef.spritePitch = 50;
		itemDef.itemActions = new String[] {null, null, "Summon", null, "Drop"};
		break;		 
	case 13325:
		   itemDef.name = "Pet Rage (rare)";
		   int rage = 37076;
			itemDef.modelId = rage ;
			itemDef.primaryFemaleModel = rage;
			itemDef.primaryMaleModel = rage;
		   itemDef.spriteScale = 11750;
		   itemDef.spriteRoll = 50;
		   itemDef.spritePitch = 50;
		   itemDef.spriteScale = 15000;
			itemDef.itemActions = new String[] {null, null, "Summon", null, "Drop"};
				   break;				
	case 13326:
		   itemDef.name = "Pet Happy (rare)";
		   int happy = 37077;
			itemDef.modelId = happy ;
			itemDef.primaryFemaleModel = happy;
			itemDef.primaryMaleModel = happy;
		   itemDef.spriteScale = 6000;
		   itemDef.spriteRoll = 50;
		   itemDef.spritePitch = 50;
			itemDef.itemActions = new String[] {null, null, "Summon", null, "Drop"};
				   break;	
	case 13327:
		   itemDef.name = "Pet Hoot (rare)";
		   int hoot = 37078;
			itemDef.modelId = hoot ;
			itemDef.primaryFemaleModel = hoot;
			itemDef.primaryMaleModel = hoot;
		   itemDef.spriteScale = 3000;
		   itemDef.spriteRoll = 50;
		   itemDef.spritePitch = 50;
			itemDef.itemActions = new String[] {null, null, "Summon", null, "Drop"};
				   break;	
	case 13328:
		   itemDef.name = "Pet Chic (rare)";
		   int chic = 37079;
			itemDef.modelId = chic ;
			itemDef.primaryFemaleModel = chic;
			itemDef.primaryMaleModel = chic;
		   itemDef.spriteScale = 3000;
		   itemDef.spriteRoll = 50;
		   itemDef.spritePitch = 50;
		   itemDef.rdc2 = 28520;
			itemDef.itemActions = new String[] {null, null, "Summon", null, "Drop"};
				   break;	
	case 13329:
		   itemDef.name = "Slayer pet";
		   int happy11 = 37080;
			itemDef.modelId = happy11 ;
			itemDef.primaryFemaleModel = happy11;
			itemDef.primaryMaleModel = happy11;
		   itemDef.spriteScale = 3000;
		   itemDef.spriteRoll = 50;
		   itemDef.spritePitch = 50;
			itemDef.itemActions = new String[] {null, null, "Summon", null, "Drop"};
				   break;
	case 13330:
		itemDef.name = "Pet Tig (rare)";
		int ponkey = 37081;
		itemDef.modelId = ponkey ;
		itemDef.primaryFemaleModel = ponkey;
		itemDef.primaryMaleModel = ponkey;
		itemDef.spriteScale = 4800;
		itemDef.spriteRoll = 50;
		itemDef.spriteTranslateX = 1;
		itemDef.spriteTranslateY = 1;
		itemDef.spriteYaw = 1;
		itemDef.spritePitch = 50;
		itemDef.rdc2 = 3221;
		itemDef.itemActions = new String[] {null, null, "Summon", null, "Drop"};
		break; 	
	case 13331:
		   itemDef.name = "Pet Lych (common)";
		   int lych = 37082;
			itemDef.modelId = lych ;
			itemDef.primaryFemaleModel = lych;
			itemDef.primaryMaleModel = lych;
		   itemDef.spriteScale = 2500;
		   itemDef.spriteRoll = 50;
		   itemDef.spritePitch = 50;
		   itemDef.spriteTranslateY= - 10;
			itemDef.itemActions = new String[] {null, null, "Summon", null, "Drop"};
				   break;
	case 13332:
		   itemDef.name = "Dwarfs rino";
		   int rino = 37083;
			itemDef.modelId = rino ;
			itemDef.primaryFemaleModel = rino;
			itemDef.primaryMaleModel = rino;
		   itemDef.spriteScale = 2500;
		   itemDef.spriteRoll = 50;
		   itemDef.spritePitch = 50;
			itemDef.itemActions = new String[] {null, null, "Summon", null, "Drop"};
				   break;
	case 13333:
		   itemDef.name = "Pet Pika (common)";
		   int pika = 70963;
			itemDef.modelId = pika ;
			itemDef.primaryFemaleModel = pika;
			itemDef.primaryMaleModel = pika;
		   itemDef.spriteScale = 3000;
		   itemDef.spriteRoll = 50;
		   itemDef.spritePitch = 50;
			itemDef.itemActions = new String[] {null, null, "Summon", null, "Drop"};
				   break;
	case 13334:
		   itemDef.name = "Pet Poly (common)";
		   int petpoly = 70964;
			itemDef.modelId = petpoly ;
			itemDef.primaryFemaleModel = petpoly;
			itemDef.primaryMaleModel = petpoly;
		   itemDef.spriteScale = 2500;
		   itemDef.spriteRoll = 50;
		   itemDef.spritePitch = 50;
			itemDef.itemActions = new String[] {null, null, "Summon", null, "Drop"};
				   break;
	case 13335:
		   itemDef.name = "Pet Poo (common)";
		   int petpoo = 70965;
			itemDef.modelId = petpoo ;
			itemDef.primaryFemaleModel = petpoo;
			itemDef.primaryMaleModel = petpoo;
		   itemDef.spriteScale = 2000;
		   itemDef.spriteRoll = 50;
		   itemDef.spritePitch = 50;
			itemDef.itemActions = new String[] {null, null, "Summon", null, "Drop"};
				   break;
		   case 13336:
			   itemDef.name = "Pet penny (common)";
			   int petpoly1 = 70966;
				itemDef.modelId = petpoly1 ;
				itemDef.primaryFemaleModel = petpoly1;
				itemDef.primaryMaleModel = petpoly1;
			   itemDef.spriteScale = 3000;
			   itemDef.spriteRoll = 50;
			   itemDef.spritePitch = 50;
			   itemDef.spriteTranslateX =1;
			   itemDef.spriteTranslateY = 1;
				itemDef.itemActions = new String[] {null, null, "Summon", null, "Drop"};
					   break;
		   case 13337:
			   itemDef.name = "Pet puffin (common)";
			   int petpurp = 70967;
				itemDef.modelId = petpurp ;
				itemDef.primaryFemaleModel = petpurp;
				itemDef.primaryMaleModel = petpurp;
			   itemDef.spriteScale = 1200;
			   itemDef.spriteRoll = 50;
			   itemDef.spritePitch = 50;
			   itemDef.spriteTranslateX =1;
			   itemDef.spriteTranslateY = 1;
			   itemDef.spriteYaw = 1;
				itemDef.itemActions = new String[] {null, null, "Summon", null, "Drop"};
					   break;
		   case 13380:
			   itemDef.name = "Pet purp (common)";
			   int petpuf = 70968;
				itemDef.modelId = petpuf ;
				itemDef.primaryFemaleModel = petpuf;
				itemDef.primaryMaleModel = petpuf;
			   itemDef.spriteScale = 2500;
			   itemDef.spriteRoll = 50;
			   itemDef.spritePitch = 50;
				itemDef.itemActions = new String[] {null, null, "Summon", null, "Drop"};
					   break;
		   case 13339:
			   itemDef.name = "Pet Toad (common)";
			   int petpuff = 70969;
				itemDef.modelId = petpuff ;
				itemDef.primaryFemaleModel = petpuff;
				itemDef.primaryMaleModel = petpuff;
			   itemDef.spriteScale = 5000;
			   itemDef.spriteRoll = 50;
			   itemDef.spritePitch = 50;
			   itemDef.spriteTranslateX =1;
			   itemDef.spriteTranslateY = 1;
			   itemDef.spriteYaw = 1;
				itemDef.itemActions = new String[] {null, null, "Summon", null, "Drop"};
					   break;
		   case 13340:
			   itemDef.name = "Pet ribbit (common)";
			   int petribbit = 70970;
				itemDef.modelId = petribbit ;
				itemDef.primaryFemaleModel = petribbit;
				itemDef.primaryMaleModel = petribbit;
			   itemDef.spriteScale = 4800;
			   itemDef.spriteRoll = 50;
			   itemDef.spritePitch = 50;
				itemDef.itemActions = new String[] {null, null, "Summon", null, "Drop"};
					   break;
		   case 13341:
			   itemDef.name = "Pet skoll (common)";
			   int petskoll = 70971;
				itemDef.modelId = petskoll ;
				itemDef.primaryFemaleModel = petskoll;
				itemDef.primaryMaleModel = petskoll;
			   itemDef.spriteScale = 2900;
			   itemDef.spriteRoll = 50;
			   itemDef.spritePitch = 50;
			//   itemDef.rdc2 = 99873813;
				itemDef.itemActions = new String[] {null, null, "Summon", null, "Drop"};
					   break;
		   case 13342:
			   itemDef.name = "Pet skip (common)";
			   int petskyi = 70972;
				itemDef.modelId = petskyi ;
				itemDef.primaryFemaleModel =petskyi;
				itemDef.primaryMaleModel = petskyi;
			   itemDef.spriteScale = 2900;
			   itemDef.spriteRoll = 50;
			   itemDef.spritePitch = 50;
				itemDef.itemActions = new String[] {null, null, "Summon", null, "Drop"};
					   break;
		   case 13343:
			   itemDef.name = "Law (Shank's Custom NPC)";
			   int petpurtoad = 70973;
				itemDef.modelId = petpurtoad ;
				itemDef.primaryFemaleModel =petpurtoad;
				itemDef.primaryMaleModel = petpurtoad;
			   itemDef.spriteScale = 3000;
			   itemDef.spriteRoll = 50;
			   itemDef.spritePitch = 50;
			
				itemDef.itemActions = new String[] {null, null, "Summon", null, "Drop"};
					   break;
		   case 13344:
			   itemDef.name = "Pet tusk (common)";
			   int petrusk = 70974;
				itemDef.modelId = petrusk ;
				itemDef.primaryFemaleModel =petrusk;
				itemDef.primaryMaleModel = petrusk;
			   itemDef.spriteScale = 2200;
			   itemDef.spriteRoll = 50;
			   itemDef.spritePitch = 50;
				itemDef.itemActions = new String[] {null, null, "Summon", null, "Drop"};
					   break;
		   case 13345:
			   itemDef.name = "Pet volt (common)";
			   int petvolt = 70975;
				itemDef.modelId = petvolt ;
				itemDef.primaryFemaleModel =petvolt;
				itemDef.primaryMaleModel = petvolt;
			   itemDef.spriteScale = 2500;
			   itemDef.spriteRoll = 50;
			   itemDef.spritePitch = 50;
				itemDef.itemActions = new String[] {null, null, "Summon", null, "Drop"};
					   break;	
		   case 13346:
			   itemDef.name = "Pet phob (common)";
			   int petamph = 70976;
				itemDef.modelId = petamph ;
				itemDef.primaryFemaleModel =petamph;
				itemDef.primaryMaleModel = petamph;
			   itemDef.spriteScale = 2200;
			   itemDef.spriteRoll = 50;
			   itemDef.spritePitch = 50;
			   itemDef.rdc2= 28934;
				itemDef.itemActions = new String[] {null, null, "Summon", null, "Drop"};
					   break;
		   case 13347:
			   itemDef.name = "Pet erak (common)";
			   int petdark = 70977;
				itemDef.modelId = petdark ;
				itemDef.primaryFemaleModel =petdark;
				itemDef.primaryMaleModel = petdark;
			   itemDef.spriteScale = 3500;
			   itemDef.spriteRoll = 50;
			   itemDef.spritePitch = 50;
				itemDef.itemActions = new String[] {null, null, "Summon", null, "Drop"};
					   break;
		   case 13348:
			   itemDef.name = "Pet elf (common)";
			   int petdiamondpet = 70978;
				itemDef.modelId = petdiamondpet ;
				itemDef.primaryFemaleModel =petdiamondpet;
				itemDef.primaryMaleModel = petdiamondpet;
			   itemDef.spriteScale = 15000;
			   itemDef.spriteRoll = 50;
			   itemDef.spritePitch = 50;
			   itemDef.rdc2 = 10220;
				itemDef.itemActions = new String[] {null, null, "Summon", null, "Drop"};
					   break;
		   case 13349:
			   itemDef.name = "Pet bane (common)";
			   int petbane = 70979;
				itemDef.modelId = petbane ;
				itemDef.primaryFemaleModel =petbane;
				itemDef.primaryMaleModel = petbane;
			   itemDef.spriteScale = 15000;
			   itemDef.spriteRoll = 50;
			   itemDef.spritePitch = 50;
				itemDef.itemActions = new String[] {null, null, "Summon", null, "Drop"};
					   break;
		   case 13350:
			   itemDef.name = "Pet dogo (common)";
			   int cerbpet = 70980;
				itemDef.modelId = cerbpet ;
				itemDef.primaryFemaleModel =cerbpet;
				itemDef.primaryMaleModel = cerbpet;
			   itemDef.spriteScale = 6500;
			   itemDef.spriteRoll = 100;
			   itemDef.spritePitch = 50;
			   itemDef.spriteTranslateY = -35;
				itemDef.itemActions = new String[] {null, null, "Summon", null, "Drop"};
					   break;
		   case 13351:
			   itemDef.name = "Pet doon (common)";
			   int dragonfly = 70981;
				itemDef.modelId = dragonfly ;
				itemDef.primaryFemaleModel =dragonfly;
				itemDef.primaryMaleModel = dragonfly;
			   itemDef.spriteScale = 3500;
			   itemDef.spriteRoll = 50;
			   itemDef.spritePitch = 50;
			   itemDef.spriteTranslateY = 30;
				itemDef.itemActions = new String[] {null, null, "Summon", null, "Drop"};
					   break;
		   case 13352:
			   itemDef.name = "Pet zaros (common)";
			   int zaro = 70982;
				itemDef.modelId = zaro ;
				itemDef.primaryFemaleModel =zaro;
				itemDef.primaryMaleModel = zaro;
			   itemDef.spriteScale = 2200;
			   itemDef.spriteRoll = 50;
			   itemDef.spritePitch = 50;
				itemDef.itemActions = new String[] {null, null, "Summon", null, "Drop"};
					   break;
		   case 13353:
			   itemDef.name = "Sovereign";
			   int blackdoon = 70983;
				itemDef.modelId = blackdoon ;
				itemDef.primaryFemaleModel =blackdoon;
				itemDef.primaryMaleModel = blackdoon;
			   itemDef.spriteScale = 6500;
			   itemDef.spriteRoll = 100;
			   itemDef.spritePitch = 100;
			   itemDef.spriteYaw = 1;
				itemDef.itemActions = new String[] {null, null, "Summon", null, "Drop"};
					   break;
		   case 13354:
			   itemDef.name = "Pet sonar (common)";
			   int cutenespet = 70984;
				itemDef.modelId = cutenespet ;
				itemDef.primaryFemaleModel =cutenespet;
				itemDef.primaryMaleModel = cutenespet;
				 itemDef.spriteScale = 6000;
				   itemDef.spriteRoll = 100;
				   itemDef.spritePitch = 100;
				   itemDef.spriteYaw = 1;
				itemDef.itemActions = new String[] {null, null, "Summon", null, "Drop"};
					   break;
		   case 13355:
			   itemDef.name = "Pet jonar (common)";
			   int cutenespet1 = 70985;
				itemDef.modelId = cutenespet1 ;
				itemDef.primaryFemaleModel =cutenespet1;
				itemDef.primaryMaleModel = cutenespet1;
				 itemDef.spriteScale = 6000;
				   itemDef.spriteRoll = 100;
				   itemDef.spritePitch = 100;
				   itemDef.spriteYaw = 1;
				itemDef.itemActions = new String[] {null, null, "Summon", null, "Drop"};
					   break;
		   case 13381:
			   itemDef.name = "Pet tonar (common)";
			   int petcuretdra = 70986;
				itemDef.modelId = petcuretdra ;
				itemDef.primaryFemaleModel =petcuretdra;
				itemDef.primaryMaleModel = petcuretdra;
				 itemDef.spriteScale = 5000;
				   itemDef.spriteRoll = 100;
				   itemDef.spriteYaw = 1;
				   itemDef.spritePitch = 100;
				itemDef.itemActions = new String[] {null, null, "Summon", null, "Drop"};
					   break;
		   case 13357:
			 
			   itemDef.name = "Seren";
			   int petgenie = 38606;
				itemDef.modelId = petgenie ;
				itemDef.primaryFemaleModel =petgenie;
				itemDef.primaryMaleModel = petgenie;
				 itemDef.spriteScale = 8000;
				 itemDef.oldschool = true;
				 itemDef.osrs = true;
				 itemDef.spriteScale = 3900;//zoom
					itemDef.spriteRoll = 600;//rotationx
					itemDef.spritePitch = 0;//rotationy
					itemDef.spriteTranslateX = -55;//x / left right
					itemDef.spriteTranslateY = -20;//yz / up down
				itemDef.itemActions = new String[] {null, null, "Summon", null, "Drop"};
					   break;
		   case 13358:
			   itemDef.name = "Pet mew (common)";
			   int petmew = 70988;
				itemDef.modelId = petmew ;
				itemDef.primaryFemaleModel =petmew;
				itemDef.primaryMaleModel = petmew;
			   itemDef.spriteScale = 2600;
			   itemDef.spriteRoll = 50;
			   itemDef.spritePitch = 50;
			   itemDef.spriteTranslateY = 60;
			   itemDef.originalModelColors = new int[] {56666, 127, 35535};
				itemDef.modifiedModelColors = new int[] {52133,-13403,10040};
				
			
			 // itemDef.rdc2 = 2821860;
				itemDef.itemActions = new String[] {null, null, "Summon", null, "Drop"};
					   break;
		   case 13383:
			   itemDef.name = "Pet Tiffy (common)";
			   int gear2 = 70989;
				itemDef.modelId = gear2 ;
				itemDef.primaryFemaleModel =gear2;
				itemDef.primaryMaleModel = gear2;
			   itemDef.spriteScale = 2400;
			   itemDef.spriteRoll = 50;
			   itemDef.spritePitch = 50;
			   itemDef.spriteYaw = 1;
				itemDef.spriteTranslateX = 1;
				itemDef.itemActions = new String[] {null, null, "Summon", null, "Drop"};
					   break;
		   case 13384:
			   itemDef.name = "Pet demo (common)";
			   int demon = 70990;
				itemDef.modelId = demon ;
				itemDef.primaryFemaleModel =demon;
				itemDef.primaryMaleModel = demon;
			   itemDef.spriteScale = 2600;
			   itemDef.spriteRoll = 50;
			   itemDef.spritePitch = 50;
				itemDef.spriteTranslateX = 1;
			   itemDef.spriteYaw = 1;
				itemDef.itemActions = new String[] {null, null, "Summon", null, "Drop"};
					   break;
		   case 13385:
			   itemDef.name = "Guardian";
			   int grif = 28913;
				itemDef.modelId = grif ;
				itemDef.primaryFemaleModel =grif;
				itemDef.primaryMaleModel = grif;
			   itemDef.spriteScale = 7500;
			   itemDef.spriteRoll = 300;
			   itemDef.spritePitch = 200;
			itemDef.spriteTranslateX = 1;
			itemDef.spriteTranslateY = -70;
			   itemDef.spriteYaw = 0;
			   itemDef.oldschool =true;
			   itemDef.osrs = true;
				itemDef.itemActions = new String[] {null, null, "Summon", null, "Drop"};
					   break;
		  
						
	}
		return false;

}
}
