package ps.disergent.client;

public class ItemDefDissolve {
	
	public static boolean get(ItemDefinition itemDef) {
		   switch (itemDef.id) {
		   //WEAPONS
		   case 11180:
		   case 681:
		   case 51547:
		 //  case 12484:
		   case 2373:
		   case 2374:
		   case 2375:
		 //  case 3325:
		   case 51549:
		  // case 11023:
		   case 10546:
		 //  case 12485:
		   case 51553:
		   case 9687:
		   case 9688:
		   case 9689:
		   case 11164:
		//   case 12486:
		 //  case 7650:
		   case 51551:
		   ///case 12483:
		   case 18656:
		//   case 15050:
		//   case 12487:
		   case 15585:
		   case 15586:
		   case 15587:
		   case 15588:
		   case 15589:
		   case 14700:
		   case 19851:
		   case 10174:
		   case 15061:
		   case 7677:
		  // case 11027:
		  // case 11028:
		//  // case 11029:
		 // 11030:
		   case 1488:
		   case 1489:
		   case 1490:
		   case 31488:
		   case 31489:
		   case 31490:
		   case 42746:
		   case 42748:
		   case 42749:
		   case 42750:
		   case 42751:
		   case 42752:
		   case 42753:
		   case 42754:
		   case 42755:
		   case 42756:
		   case 14892:
		   case 14891:
		   case 14890:
		   case 14889:
		   case 14888:
		 //  case 11031:
		   case 14887:
		   case 14886:
		   case 14885:
		   case 14884:
		   case 14883:
		   case 14882:
		   case 14881:
		   case 14880:
		   case 14879:
		   case 14878:
		   case 14877:
		   case 14876:
		   case 51799:
		   case 51797:
		   case 51798:
		   case 51800:
		   //case 522:
		  // case 6868:
		 //  case 6869:
		//   case 6870:
		////   case 6871:
		//   case 6872:
		//   case 6873:
	//	   case 6874:
		//   case 6875:
		//   case 6876:
		//   case 6877:
	//	   case 6878:
		  // case 11036:
		  // case 11035:
		 //  case 11034:
		//   case 11033:
			   itemDef.itemActions = new String[] { null, null, "Scatter", null, "Drop" };
				break;
		   case 3325:
			   itemDef.name = "Imbue Grime";
			   itemDef.rdc2 = 89285;
			   itemDef.itemActions = new String[] { null, null, "Scatter", null, "Drop" };

			   itemDef.itemActions = new String[] { null, null, "Scatter", null, "Drop" };

			   break;
		   case 7650:
			   itemDef.name = "Imbue Dust";
			   itemDef.rdc2 = 98745;
			   itemDef.itemActions = new String[] { null, null, "Scatter", null, "Drop" };

			   break;
		   
		   case 4151:
			   
			   itemDef.itemActions = new String[5];
   			
			   itemDef.itemActions = new String[] { null, "Wield", null, null, "Drop" };
			   itemDef.itemActions[3] = "<col=C3C0B2>Upgrade";
			 
               break;
               
		   case 11027:
			   ItemDefinition enrichedbone = ItemDefinition.forID(51547);
				itemDef.cloneFrom(enrichedbone);
				itemDef.osrs = true;
				itemDef.rdc2= 628235;
				   itemDef.itemActions = new String[] { null, null, "Scatter", null, "Drop" };

				itemDef.name = "Small blood bone";
				break;
		   case 11028:
			   ItemDefinition enrichedbone1 = ItemDefinition.forID(51549);
				itemDef.cloneFrom(enrichedbone1);
				itemDef.osrs = true;
				itemDef.rdc2= 628235;
				   itemDef.itemActions = new String[] { null, null, "Scatter", null, "Drop" };

				itemDef.name = "Medium blood bone";
				break;
		   case 11029:
			   ItemDefinition enchrichb = ItemDefinition.forID(51553);
				itemDef.cloneFrom(enchrichb);
				itemDef.osrs = true;
				itemDef.rdc2= 628235;
				   itemDef.itemActions = new String[] { null, null, "Scatter", null, "Drop" };

				itemDef.name = "Rare blood bone";
				break;
		   case 11030:
			   ItemDefinition enrichrda = ItemDefinition.forID(51551);
				itemDef.cloneFrom(enrichrda);
				itemDef.osrs = true;
				itemDef.rdc2= 628235;
				itemDef.name = "Large blood bone";
				break;
		   case 11031:
			   ItemDefinition rbronze2 = ItemDefinition.forID(15050);
				itemDef.cloneFrom(rbronze2);
				itemDef.rdc2= 552;
				   itemDef.itemActions = new String[] { null, null, "Scatter", null, "Drop" };

				itemDef.spriteId = 40015; //

				itemDef.name = "Vecna skull";
				break;
		   case 11032:
			   ItemDefinition rbronze3 = ItemDefinition.forID(15050);
				itemDef.cloneFrom(rbronze3);
				itemDef.rdc2= 552;
				itemDef.spriteId = 23046; //
				   itemDef.itemActions = new String[] { null, null, "Scatter", null, "Drop" };

				itemDef.name = "Large blood bone";
				break;
		   case 11033:
			   ItemDefinition god1 = ItemDefinition.forID(1714);
				itemDef.cloneFrom(god1);
				itemDef.rdc2= 103999;
				   itemDef.itemActions = new String[] { null, null, "Scatter", null, "Drop" };

			itemDef.spriteId = 5080; //
				itemDef.name = "Unstrung saradomin";
				break;
		   case 11034:
			   ItemDefinition god2 = ItemDefinition.forID(1714);
				itemDef.cloneFrom(god2);
				itemDef.rdc2= 20398772;
				   itemDef.itemActions = new String[] { null, null, "Scatter", null, "Drop" };

		itemDef.spriteId = 5081; //
				itemDef.name = "Unstrung guthix";
				break;
		   case 11035:
			   ItemDefinition god3 = ItemDefinition.forID(1714);
				itemDef.cloneFrom(god3);
				   itemDef.itemActions = new String[] { null, null, "Scatter", null, "Drop" };

				itemDef.rdc2= 524896;
			itemDef.spriteId = 5083; //
				itemDef.name = "Unstrung zamorak";
				break;
		   case 11036:
			   ItemDefinition god4 = ItemDefinition.forID(1714);
				itemDef.cloneFrom(god4);
				itemDef.rdc2= 49479;
				   itemDef.itemActions = new String[] { null, null, "Scatter", null, "Drop" };

				itemDef.spriteId = 5082; //
				itemDef.name = "Unstrung zaros";
				break;
		   case 522:
			   ItemDefinition ran1 = ItemDefinition.forID(51800);
				itemDef.cloneFrom(ran1);
				itemDef.rdc2= 2177818;
				   itemDef.itemActions = new String[] { null, null, "Scatter", null, "Drop" };

				itemDef.osrs = true;
				itemDef.name = "Enchanted symbol";
				break;
		   case 11964:
			   ItemDefinition ran3 = ItemDefinition.forID(18656);
				itemDef.cloneFrom(ran3);
				itemDef.rdc2= 9964812;
		//		itemDef.osrs = true;
				itemDef.name = "Darkness fragment";
				break;
		   case 7969:
			   ItemDefinition amount = ItemDefinition.forID(14700);
				itemDef.cloneFrom(amount);
				itemDef.rdc2= 899119;
		//		itemDef.osrs = true;
				itemDef.name = "<col=ff5fff>5,000 Burn Points (5K)";
				itemDef.itemActions = new String[] {"Redeem",null, null, null, "Drop"};
				break;
		   case 7930:
			   ItemDefinition knk2 = ItemDefinition.forID(14700);
				itemDef.cloneFrom(knk2);
				itemDef.rdc2= 899119;
		//		itemDef.osrs = true;
				itemDef.name = "<col=ff5fff>10,000 Burn Points (10K)";
				itemDef.itemActions = new String[] {"Redeem",null, null, null, "Drop"};
				break;
		 
		   case 4085:
			   ItemDefinition knk211 = ItemDefinition.forID(14700);
				itemDef.cloneFrom(knk211);
				itemDef.rdc2= 899119;
		//		itemDef.osrs = true;
				itemDef.name = "<col=ff5fff>100,000 Burn Points (100K)";
				itemDef.itemActions = new String[] {"Redeem",null, null, null, "Drop"};
				break;

		   case 4086:
			   ItemDefinition knk2111 = ItemDefinition.forID(14700);
				itemDef.cloneFrom(knk2111);
				itemDef.rdc2= 899119;
		//		itemDef.osrs = true;
				itemDef.name = "<col=ff5fff>1,000,000 Burn Points (1M)";
				itemDef.itemActions = new String[] {"Redeem",null, null, null, "Drop"};
				break;
		   case 18799:
			   ItemDefinition wnrk2 = ItemDefinition.forID(14700);
				itemDef.cloneFrom(wnrk2);
				itemDef.rdc2= 899119;
		//		itemDef.osrs = true;
				itemDef.name = "<col=ff5fff>50,000 burn Points (50K) ";
				itemDef.itemActions = new String[] {"Redeem",null, null, null, "Drop"};
				break;
		   case 7145:
			   ItemDefinition ran4 = ItemDefinition.forID(18656);
				itemDef.cloneFrom(ran4);
				itemDef.rdc2= 4825445;
		//		itemDef.osrs = true;
				itemDef.name = "Lightness fragment";
				break;
		   case 6868:
			   ItemDefinition emblem = ItemDefinition.forID(42746);
				itemDef.cloneFrom(emblem);
				itemDef.rdc2= 24928288;
				itemDef.osrs = true;
				   itemDef.itemActions = new String[] { null, null, "Scatter", null, "Drop" };

				itemDef.name = "Mysterious emblem (tier 1)";
				break;
		   case 6869:
			   ItemDefinition emble1 = ItemDefinition.forID(42748);
				itemDef.cloneFrom(emble1);
				itemDef.rdc2= 24928288;
				itemDef.osrs = true;
				   itemDef.itemActions = new String[] { null, null, "Scatter", null, "Drop" };

				itemDef.name = "Mysterious emblem (tier 2)";
				break;
		   case 6870:
			   ItemDefinition emblem2 = ItemDefinition.forID(42749);
				itemDef.cloneFrom(emblem2);
				itemDef.rdc2= 24928288;
				   itemDef.itemActions = new String[] { null, null, "Scatter", null, "Drop" };

				itemDef.osrs = true;
				itemDef.name = "Mysterious emblem (tier 2)";
				break;
		   case 6871:
			   ItemDefinition emblem3 = ItemDefinition.forID(42750);
				itemDef.cloneFrom(emblem3);
				itemDef.rdc2= 24928288;
				   itemDef.itemActions = new String[] { null, null, "Scatter", null, "Drop" };

				itemDef.osrs = true;
				itemDef.name = "Mysterious emblem (tier 3)";
				break;
		   case 6872:
			   ItemDefinition emblem4 = ItemDefinition.forID(42751);
				itemDef.cloneFrom(emblem4);
				itemDef.rdc2= 24928288;
				   itemDef.itemActions = new String[] { null, null, "Scatter", null, "Drop" };

				itemDef.osrs = true;
				itemDef.name = "Mysterious emblem (tier 4)";
				break;
		   case 6873:
			   ItemDefinition emblem5 = ItemDefinition.forID(42751);
				itemDef.cloneFrom(emblem5);
				itemDef.rdc2= 24928288;
				itemDef.osrs = true;
				   itemDef.itemActions = new String[] { null, null, "Scatter", null, "Drop" };

				itemDef.name = "Mysterious emblem (tier 5)";
				break;
		   case 6874:
			   ItemDefinition emblem6 = ItemDefinition.forID(42752);
				itemDef.cloneFrom(emblem6);
				itemDef.rdc2= 24928288;
				itemDef.osrs = true;
				   itemDef.itemActions = new String[] { null, null, "Scatter", null, "Drop" };

				itemDef.name = "Mysterious emblem (tier 6)";
				break;
		   case 6875:
			   ItemDefinition emblem7 = ItemDefinition.forID(42753);
				itemDef.cloneFrom(emblem7);
				itemDef.rdc2= 24928288;
				   itemDef.itemActions = new String[] { null, null, "Scatter", null, "Drop" };

				itemDef.osrs = true;
				itemDef.name = "Mysterious emblem (tier 7)";
				break;
		   case 6876:
			   ItemDefinition emblem8 = ItemDefinition.forID(42754);
				itemDef.cloneFrom(emblem8);
				itemDef.rdc2= 24928288;
				   itemDef.itemActions = new String[] { null, null, "Scatter", null, "Drop" };

				itemDef.osrs = true;
				itemDef.name = "Mysterious emblem (tier 8)";
				break;
		   case 6877:
			   ItemDefinition emblem9 = ItemDefinition.forID(42755);
				itemDef.cloneFrom(emblem9);
				itemDef.rdc2= 24928288;
				   itemDef.itemActions = new String[] { null, null, "Scatter", null, "Drop" };

				itemDef.osrs = true;
				itemDef.name = "Mysterious emblem (tier 9)";
				break;
		   case 6878:
			   ItemDefinition ebmel10 = ItemDefinition.forID(42756);
				itemDef.cloneFrom(ebmel10);
				   itemDef.itemActions = new String[] { null, null, "Scatter", null, "Drop" };

				itemDef.rdc2= 24928288;
				itemDef.osrs = true;
				itemDef.name = "Mysterious emblem (tier 10)";
				break;
		   case 12483:
				ItemDefinition toem1 = ItemDefinition.forID(11054);
				itemDef.cloneFrom(toem1);
				   itemDef.itemActions = new String[] { null, null, "Scatter", null, "Drop" };

	itemDef.spriteId = 40010; //
			   itemDef.name =  "Flame tablet";
			   break;
		   case 15050:
			   itemDef.name = "Flame skull";
			   itemDef.itemActions = null;
			   itemDef.itemActions = new String[] { null, null, "Scatter", null, "Drop" };

			   break;
		   case 15210:
			   ItemDefinition palda = ItemDefinition.forID(14876);
			itemDef.cloneFrom(palda);
			itemDef.rdc2 = 15255;
			itemDef.name = "Decapicated slepey head";
			break;
		   case 6065:
			   ItemDefinition palda1 = ItemDefinition.forID(14876);
			itemDef.cloneFrom(palda1);
			itemDef.rdc2 = 19875;
			itemDef.name = "Decapicated flame head";
			break;
		   case 12484:
				ItemDefinition toem2 = ItemDefinition.forID(11054);
				itemDef.cloneFrom(toem2);
	itemDef.spriteId = 40011; //
	   itemDef.itemActions = new String[] { null, null, "Scatter", null, "Drop" };

			   itemDef.name =  "Enrich tablet";
			   break;
		   case 12485:
				ItemDefinition toem3 = ItemDefinition.forID(11054);
				itemDef.cloneFrom(toem3);
	itemDef.spriteId = 40012; //
	   itemDef.itemActions = new String[] { null, null, "Scatter", null, "Drop" };

			   itemDef.name =  "Imbued tablet";
			   break;
		   case 12486:
				ItemDefinition toem4 = ItemDefinition.forID(11054);
				itemDef.cloneFrom(toem4);
	itemDef.spriteId = 40013; //
	   itemDef.itemActions = new String[] { null, null, "Scatter", null, "Drop" };

			   itemDef.name =  "Olden tablet";
			   break;
		   case 12487:
				ItemDefinition toem5 = ItemDefinition.forID(11054);
				itemDef.cloneFrom(toem5);
	itemDef.spriteId = 40014; //
	   itemDef.itemActions = new String[] { null, null, "Scatter", null, "Drop" };

			   itemDef.name =  "Slepey tablet";
			   break;
		   case 11023:
			   ItemDefinition ancient = ItemDefinition.forID(681);
				itemDef.cloneFrom(ancient);
				   itemDef.itemActions = new String[] { null, null, "Scatter", null, "Drop" };

				itemDef.name = "Arcenia talisman";
				itemDef.rdc2 = 757;
				
				break;
		   case 19806:
		   itemDef.name = "Vecna's bag";
			   break;
		   case 13654:
				ItemDefinition platetoke = ItemDefinition.forID(43204);
				itemDef.cloneFrom(platetoke);
			   itemDef.name = "PvM Token";
		//	   itemDef.rdc2 = 57732;
			   break;
		
	//WEAPONS
		//   case 4710:
		   case 4718:
		   case 10887:
		   case 4755:
		   case 4747:
		   case 4726:
		   case 4710:
		   case 4734:
               itemDef.itemActions = new String[5];
      			
			   itemDef.itemActions = new String[] { null, "Wear", null, null, "Drop" };
			 //  itemDef.itemActions[3] = "<img=180>Dissolve-to-fragments";
			 
               break;
               //ARMOURS
		  
		   case 4716:
		   case 4720:
		   case 4722:
		   case 4753:
		   case 4757:
		   case 4759:
		   case 4745:
		   case 4749:
		   case 4751:
		   case 4724:
		   case 4728:
		   case 4730:
		   case 4708:
		   case 4712:
		   case 4714:
		   case 4732:
		   case 4736:
		   case 4738:
		   case 4224:
		   case 13734:
		   case 2577:
		   case 2581:
		   case 3140:
	
               itemDef.itemActions = new String[5];
      			
			   itemDef.itemActions = new String[] { null, "Wear", null, null, "Drop" };
			//   itemDef.itemActions[3] = "<img=180>Dissolve-to-fragments";
			 
               break;
		  //ORB
		   case 35519:
			   itemDef.name = "Zoning orb";
			   itemDef.itemActions = new String[5];
	   			
			   itemDef.itemActions = new String[] { null, null, null, null, "Drop" };
			  itemDef.itemActions[3] = "<col=C3C0B2>Open Upgradables";
			  break;
			 
		   case 15259:
		   
		   case 13884://plate
			   itemDef.spritePitch = 200;
			itemDef.spriteRoll = 85;
		//	itemDef.spriteScale = 800;
			 //  itemDef.sprite
			break;
		  
		   case 14484:
				itemDef.spriteScale = 800;
			//   itemDef.spritePitch = 450;
				itemDef.spriteRoll = 1150;
				break;
		   case 13896://helm
		   case 13864:
			   
		//	   itemDef.spritePitch = 100;
				itemDef.spriteRoll = 100;
				itemDef.spriteScale = 700;
				break;
		   case 13890:
		  
		   case 13887:
			   
			  // itemDef.spritePitch = 300;
				itemDef.spriteRoll = 2010;
				break;  
		
		 
		   case 989:
				  // itemDef.spritePitch = 600;
				   //itemDef.spriteScale = 1650;
					itemDef.spriteRoll = 40;
					break;
		   case 13893:
			  // itemDef.spritePitch = 600;
			   itemDef.spriteScale = 1650;
				itemDef.spriteRoll = 100;
				break;
		   case 13876:
		   case 1149:
			  // itemDef.spritePitch = 600;
				itemDef.spriteRoll = 72;
				itemDef.spriteScale = 600;
				break;
		   case 11726:
			 //  itemDef.spritePitch = 700;
				itemDef.spriteRoll = 100;
				itemDef.spriteScale = 800;
				break;
		   case 11728:
					itemDef.spriteRoll = 00;
				itemDef.spriteScale = 700;
				itemDef.spriteYaw = 0;
				break;
		   case 11724:
				itemDef.spriteRoll = 00;
			itemDef.spriteScale = 900;
			itemDef.spriteTranslateX = 1;
			break;
		   case 11720:
			  // itemDef.spritePitch = 480;
			   itemDef.spriteRoll = 1850;
				itemDef.spriteScale = 820;
				itemDef.spriteTranslateX = 7;
				break;
		   case 11722:
				  // itemDef.spritePitch = 480;
				   itemDef.spriteRoll =50;
					itemDef.spriteScale = 1800;
					itemDef.spriteTranslateX = 0;
					break;
		   case 20117:
			   itemDef.spriteRoll =9;
				itemDef.spriteScale = 2300;
				itemDef.spriteTranslateX = 0;
				itemDef.spriteTranslateY = 300;
			   break;
			   //
		   case 554:
			   itemDef.spriteId = 5061;
			   break;
		   case 555:
			   itemDef.spriteId = 5066;
			   break;
		   case 556:
			   itemDef.spriteId = 5057;
			   break;
		   case 557:
			   itemDef.spriteId = 5060;
			   break;
		   case 558:
			   itemDef.spriteId = 5063;
			   break;
		   case 559:
			   itemDef.spriteId = 5067;
			   break;
		   case 560:
			   itemDef.spriteId = 5071;
			   break;
		   case 561:
			   itemDef.spriteId = 5064;
			   break;
		   case 562:
			   itemDef.spriteId = 5069;
			   break;
		   case 563:
			   itemDef.spriteId = 5062;
			   break;
		   case 564:
			   itemDef.spriteId = 5070;
			   break;
		   case 565:
			   itemDef.spriteId = 5055;
			   break;
		   case 566:
			   itemDef.spriteId = 5065;
			   break;
		   case 1540:
			   itemDef.spriteId = 5074;
			   break;
		   case 1925:
			   itemDef.spriteId = 5076;
			   break;
		   case 1929:
			   itemDef.spriteId = 5077;
			   break;
		
		
		   
		 
		   case 32042:
			   ItemDefinition rainbow1 = ItemDefinition.forID(41863);
				itemDef.cloneFrom(rainbow1);
				
				itemDef.rdc2= 24829999;
				   itemDef.itemActions = new String[] { null, "Wear", null, null, "Drop" };
itemDef.name = "Silver partyhat";
				break;
		   case 32044:
			   ItemDefinition rainbow2 = ItemDefinition.forID(41863);
				itemDef.cloneFrom(rainbow2);
				
				   itemDef.modifiedModelColors= new int[] {55186,55217,55196,947,6067,11187,17331,27571,38835,43955};
			int color1= 39706;
			int color2 = 39000;
			int color3 = 38692;
			itemDef.originalModelColors  = new int[] {color1,color1,color1,color2,color3 ,color1,color2,color3,color1,color2};
				   itemDef.itemActions = new String[] { null, "Wear", null, null, "Drop" };
itemDef.name = "Azure partyhat";
				break;
		   case 32046:
			   ItemDefinition rainbow3 = ItemDefinition.forID(41863);
				itemDef.cloneFrom(rainbow3);
				
				   itemDef.modifiedModelColors= new int[] {55186,55217,55196,947,6067,11187,17331,27571,38835,43955};
			int color11= 799;
			int color21 = 910;
			itemDef.originalModelColors  = new int[] {color11,color11,color11,color21,color11,color21,color11,color21,color11,color21};
				   itemDef.itemActions = new String[] { null, "Wear", null, null, "Drop" };
itemDef.name = "Azure partyhat";
				break;
				
case 32048:	
itemDef.name = "Jester partyhat";
ItemDefinition rainbow21 = ItemDefinition.forID(41863);
itemDef.cloneFrom(rainbow21);
itemDef.modifiedModelColors= new int[] {55186,55217,55196,947,6067,11187,17331,27571,38835,43955};
int nut1= 1123;
int nut2 = 2234;
int nut3 = 3345;
itemDef.originalModelColors  = new int[] {nut1,nut1,nut1,nut2,nut3 ,nut1,nut2,nut3,nut1,nut2};
itemDef.itemActions = new String[] { null, "Wear", null, null, "Drop" };
break;

case 32050:	
itemDef.name = "Barrow partyhat";
ItemDefinition brrow = ItemDefinition.forID(41863);
itemDef.cloneFrom(brrow);
itemDef.modifiedModelColors= new int[] {55186,55217,55196,947,6067,11187,17331,27571,38835,43955};
int barro1= 10394;
int barr2 = 10514;
int barr3 = 10762;
itemDef.originalModelColors  = new int[] {barro1,barro1,barro1,barr2,barr3 ,barro1,barr2,barr3,barro1,barr2};
itemDef.itemActions = new String[] { null, "Wear", null, null, "Drop" };
break;

case 32052:	
itemDef.name = "Bobble partyhat";
ItemDefinition pa = ItemDefinition.forID(41863);
itemDef.cloneFrom(pa);
itemDef.modifiedModelColors= new int[] {55186,55217,55196,947,6067,11187,17331,27571,38835,43955};
int pa1= 304127;
int pa2 = 15;
int pa3 = 20;
itemDef.originalModelColors  = new int[] {pa1,pa1,pa1,pa2,pa3 ,pa1,pa2,pa3,pa1,pa2};
itemDef.itemActions = new String[] { null, "Wear", null, null, "Drop" };
break;

case 32054:	
itemDef.name = "Jester partyhat";
ItemDefinition bo1 = ItemDefinition.forID(41863);
itemDef.cloneFrom(bo1);
itemDef.modifiedModelColors= new int[] {55186,55217,55196,947,6067,11187,17331,27571,38835,43955};
int bo122= 46016;
int bo2 = 46026;
int bo3 = 46036;
itemDef.originalModelColors  = new int[] {bo122,bo122,bo122,bo2,bo3 ,bo122,bo2,bo3,bo122,bo2};
itemDef.itemActions = new String[] { null, "Wear", null, null, "Drop" };
break;

case 32056:	
itemDef.name = "Tri-jester partyhat";
ItemDefinition tri0 = ItemDefinition.forID(41863);
itemDef.cloneFrom(tri0);
itemDef.modifiedModelColors= new int[] {55186,55217,55196,947,6067,11187,17331,27571,38835,43955};
int bo1221= 31540;
int bo21 = 31530;
int bo31 = 31550;
itemDef.originalModelColors  = new int[] {bo1221,bo1221,bo1221,bo21,bo31 ,bo1221,bo21,bo31,bo1221,bo21};
itemDef.itemActions = new String[] { null, "Wear", null, null, "Drop" };
break;

case 32058:	
itemDef.name = "Wolly partyhat";
ItemDefinition keg2 = ItemDefinition.forID(41863);
itemDef.cloneFrom(keg2);
itemDef.modifiedModelColors= new int[] {55186,55217,55196,947,6067,11187,17331,27571,38835,43955};
int keg1= 916;
int kgr21 = 127;
int keg3 = 906;
itemDef.originalModelColors  = new int[] {keg1,keg1,keg1,kgr21,keg3 ,keg1,kgr21,keg3,keg1,kgr21};
itemDef.itemActions = new String[] { null, "Wear", null, null, "Drop" };
break;

				
		  
	}
		return false;

}
}
