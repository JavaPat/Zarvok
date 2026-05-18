package ps.disergent.client;

public class CustomItems {
	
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
		   
		   case 30656:
		   case 30636:
		   case 30646:
		       if (itemDef.name != null) {
		           itemDef.name = itemDef.name.replace("Pink", "Starter");
		           itemDef.name = itemDef.name.replace("pink", "Starter");
		       }

		       itemDef.modifiedModelColors  = new int[] {0, 8741,38814,25238};
		       itemDef.originalModelColors= new int[] {brown, brown,brown,brown};
		       itemDef.osrs = true;
		       itemDef.oldschool = true;
		       break;
		   case 30084:
			   
			   ItemDefinition sdf = ItemDefinition.forID(36908);
			    itemDef.cloneFrom(sdf);
			    itemDef.rdc2= 854844;
			    
			    itemDef.name = "Starter wand";
			    break;
		   case 10280:
			 itemDef.name = "Starter composite bow";
			 
		       break;
		   case 2149:
			    ItemDefinition hat1231 = ItemDefinition.forID(123);
			    itemDef.cloneFrom(hat1231);
			    break;
		   case 10531:
				ItemDefinition shard1 = ItemDefinition.forID(49677);
				itemDef.cloneFrom(shard1);

				ItemDefinition.recolorByGroups(itemDef, new int[] {1, 58000}, green);
			

				itemDef.name = "Cracked Shard";
				itemDef.oldschool = true;
				itemDef.spriteScale = 600;
				itemDef.osrs = true;
				break;
		   case 767:
			   ItemDefinition.recolorSplitHalf(itemDef, green, olive);
			  ItemDefinition.recolorByGroups(itemDef, new int[] {0, 100000}, green);
			   break;
		   case 13672:
			   ItemDefinition.recolorSplitFive(itemDef, 
						JagexColor.fromHex("#cf4e08"), // bright copper
					   JagexColor.fromHex("#cf4e08"), // dark bronze
						JagexColor.fromHex("#512608"), // deepest shadow
						
						JagexColor.fromHex("#512608"), // olive cloth
				
					
						JagexColor.fromHex("#ac9f4b")  // horn/beige
					);
			   break;
		   case 51018:
		   case 51021:
		   case 51024:
				ItemDefinition.recolorSplitFive(itemDef, 
						JagexColor.fromHex("#1a1818"), // dark charcoal
						JagexColor.fromHex("#000001"), // void black
						JagexColor.fromHex("#0038ba"), // blood crimson
						JagexColor.fromHex("#1a1818"), // shadow metal
						JagexColor.fromHex("#393434")  // ash gray
					);
			break;

			}
			return false;

	}

	}	