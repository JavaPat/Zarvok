package ps.disergent.client.interfaces;

import ps.disergent.client.TextDrawingArea;

public class playersOnline extends Interface {

	@Override
	public void load(TextDrawingArea[] fonts) {
		  Widget inter = Widget.addInterface(58000);
	
		  Widget.addSpriteLoader(58001, 5658);
		  Widget.addText(58002, "Players Scoreboard List", 0xff9933, false, true, -1, fonts, 2);
		  Widget.addText(58003, "", 0xff9933, true, true, -1, fonts,2);
			Widget.addCloseButton(58004, 57005, 57006);	
		  Widget.addText(58007, "", 0xff9933, true, true, -1, fonts, 0);
		  Widget.addText(58008, "<img=36>Name: @whi@xxxxxxxxxxxx", 0xff9933, false, true, -1, fonts, 0);
		  Widget.addText(58009, "rank", ColorConstants.AQUA, false, true, -1, fonts, 0);
		  Widget.addText(58010, "achievement", ColorConstants.AQUA, false, true, -1, fonts, 0);
		  Widget.addText(58011, "claimed", ColorConstants.AQUA, false, true, -1, fonts, 0);
		Widget.addText(58012, "<img=86>Game mode", 0xff9933, false, true, -1, fonts, 0);
		Widget.addText(58013, "<img=62>combat level: @whi@0", 0xff9933, false, true, -1, fonts, 0);
		Widget.addText(58014, "<img=132>Total Level: @whi@3000", 0xff9933, false, true, -1, fonts, 2);
		Widget.addText(58015, "<img=1>slayer", ColorConstants.AQUA, false, true, -1, fonts, 0);
		Widget.addText(58016, "vote", ColorConstants.AQUA, false, true, -1, fonts, 0);
		Widget.addText(58017, "star", ColorConstants.AQUA, false, true, -1, fonts, 0);
		Widget.addText(58018, "donation", ColorConstants.AQUA, false, true, -1, fonts, 0);
		Widget.addText(58019, "prestige", ColorConstants.AQUA, false, true, -1, fonts, 0);
		Widget.addText(58020, "pest", ColorConstants.AQUA, false, true, -1, fonts, 0);
		Widget.addText(58021, "kill", ColorConstants.AQUA, false, true, -1, fonts, 0);
		Widget.addText(58022, "death", ColorConstants.AQUA, false, true, -1, fonts, 0);		
		Widget.addText(58023, "win", ColorConstants.AQUA, false, true, -1, fonts, 0);
		Widget.addText(58024, "lose", ColorConstants.AQUA, false, true, -1, fonts, 0);
		//
		Widget.addText(58025, "<img=65>Attack: @whi@n/a", 0xff9933, false, true, -1, fonts, 2);
		Widget.addText(58026, "<img=66>Strength: @whi@n/a", 0xff9933, false, true, -1, fonts, 2);
		Widget.addText(58027, "<img=67>Defence: @whi@n/a", 0xff9933, false, true, -1, fonts, 2);
		Widget.addText(58028, "<img=81>Ranged: @whi@n/a", 0xff9933, false, true, -1, fonts, 2);		
		Widget.addText(58029, "<img=142>Prayer: @whi@n/a", 0xff9933, false, true, -1, fonts, 2);
		Widget.addText(58030, "<img=74>Magic: @whi@n/a", 0xff9933, false, true, -1, fonts, 2);
		Widget.addText(58031, "<img=79>Runecrafting: @whi@n/a", 0xff9933, false, true, -1, fonts, 2);
		Widget.addText(58032, "<img=130>Zoning: @whi@n/a", 0xff9933, false, true, -1, fonts, 2);
		//
		Widget.addText(58033, "<img=40>Hitpoints: @whi@n/a", 0xff9933, false, true, -1, fonts, 2);
		Widget.addText(58034, "<img=148>Agility: @whi@n/a", 0xff9933, false, true, -1, fonts, 2);
		Widget.addText(58035, "<img=135>Herblore: @whi@n/a", 0xff9933, false, true, -1, fonts, 2);		
		Widget.addText(58036, "<img=149>Theiving: @whi@n/a", 0xff9933, false, true, -1, fonts, 2);
		Widget.addText(58037, "<img=136>Crafting: @whi@n/a", 0xff9933, false, true, -1, fonts, 2);
		Widget.addText(58038, "<img=146>Fletching: @whi@n/a", 0xff9933, false, true, -1, fonts, 2);
		Widget.addText(58039, "<img=80>Slayer: @whi@n/a", 0xff9933, false, true, -1, fonts, 2);
		Widget.addText(58040, "<img=100>Hunter: @whi@n/a", 0xff9933, false, true, -1, fonts, 2);
		//
		Widget.addText(58041, "<img=143>Mining: @whi@n/a", 0xff9933, false, true, -1, fonts, 2);
		Widget.addText(58042, "<img=145>Smithing: @whi@n/a", 0xff9933, false, true, -1, fonts, 2);
		Widget.addText(58043, "<img=144>Fishing: @whi@n/a", 0xff9933, false, true, -1, fonts, 2);
		Widget.addText(58044, "<img=76>Cooking: @whi@n/a", 0xff9933, false, true, -1, fonts, 2);		
		Widget.addText(58045, "<img=77>Firemaking: @whi@n/a", 0xff9933, false, true, -1, fonts, 2);
		Widget.addText(58046, "<img=112>Woodcutting: @whi@n/a", 0xff9933, false, true, -1, fonts, 2);
		Widget.addText(58047, "<img=75>Farming: @whi@n/a", 0xff9933, false, true, -1, fonts, 2);
		
		
		//   inter.totalChildren(16);
		inter.totalChildren(45);
		inter.child(0, 58001, 45, 10);
		inter.child(1, 58080, 133, 80);
		inter.child(2, 58002, 55, 20);//title
		inter.child(3, 58003, 365, 20);
		inter.child(4, 58004, 428, 16);
		inter.child(5, 58005, 428, 16);
		inter.child(6, 58007, 428, 16);
		inter.child(7, 58008, 250,  22);//nme
		inter.child(8, 58009, 60, 240);
		inter.child(9, 58010, 60, 250);
		inter.child(10,58011, 60, 260);
		inter.child(11, 58012,170, 52);
		inter.child(12, 58013, 60, 52);//combat
		inter.child(13, 58014, 175, 80+90+15+45-3);
		inter.child(14, 58015, 60, 270);
		inter.child(15, 58016, 60, 280);
		inter.child(16, 58017, 60, 290);
		inter.child(17, 58018, 60, 300);
		inter.child(18, 58019, 180, 240);
		inter.child(19, 58020, 180, 250);
		inter.child(20, 58021, 180, 260);
		inter.child(21, 58022, 180, 270);
		inter.child(22, 58023, 180, 280);
		inter.child(23, 58024, 180, 290);		
		inter.child(24, 58025, 55, 80-3);
		inter.child(25, 58026, 55, 80+15-3);	
		inter.child(26, 58028, 55, 80+30-3);
		inter.child(27, 58029, 55, 80+45-3);
		inter.child(28, 58031, 55, 80+60-3);
		inter.child(29, 58032, 55, 80+75-3);	
		//
		inter.child(30, 58033, 55, 80+90-3);
		inter.child(31, 58034, 55, 80+90+15-3);
		inter.child(32, 58035, 175, 80-3);
		inter.child(33, 58036, 175,  80+15-3);
		inter.child(34, 58037, 175, 80+30-3);
		inter.child(35, 58038, 175, 80+45-3);		
		inter.child(36, 58039, 175, 80+60-3);
		inter.child(37, 58040, 175, 80+75-3);	
		inter.child(38, 58041, 175, 80+90-3);
		inter.child(39, 58042, 175, 80+90+15-3);
		inter.child(40, 58043, 55, 80+90+15+15-3);
		inter.child(41, 58044, 55, 80+90+15+30-3);	
		//
		inter.child(42, 58045, 55,  80+90+15+45-3);
		inter.child(43, 58046, 175, 80+90+15+15-3);
		inter.child(44, 58047, 175, 80+90+30+15-3);	
		//
		
		Widget scroll = Widget.addInterface(58080);
	//	RSInterface scrollInterface = addTabInterface(57040);
		scroll.width = 300;
		scroll.height = 231;
		scroll.scrollMax = 1330;
		  Widget.setChildren(100, scroll);
	   //   scroll.totalChildren(100,scroll);
		//setChildren(100, scroll);
		/**
		 * just need to remove that last line 
		 */


		int y = -4;
		for (int i = 0; i < 100; i++) {
			Widget.addHoverText(58081 + i, "", "Select", fonts, 3, 0xff9633, false, true, 100, 14);
			Widget.setBounds(58081 + i, 178, y, i, scroll);
			y += 15;
		}
	

	}

	@Override
	public boolean button(int button) {
		// TODO Auto-generated method stub
		return false;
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
