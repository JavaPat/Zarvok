package ps.disergent.client.interfaces;

import ps.disergent.client.Client;
import ps.disergent.client.TextDrawingArea;

public class InterfaceInstanceShop extends Interface {

	@Override
	public void load(TextDrawingArea[] fonts) {
		int startIndex = 57751;
		int widgetIndex = startIndex;

		Widget widget = Widget.addInterface(widgetIndex++);
		
		/*
		 * Main frame.
		 */
		Widget.addSprite(widgetIndex++, Client.getSprite("instanceshop_bg"));
		addText(widgetIndex++, "Instance Enranged Bossing", 0xFE972F, true, true, 0, fonts, 2, 0, 1, 1);
		
		/*
		 * Section titles.
		 */
		addText(widgetIndex++, "Current Party", 0xFE972F, true, true, 0, fonts, 2, 0, 1, 1);
		addText(widgetIndex++, "Monster Name", 0xFE972F, true, true, 0, fonts, 2, 0, 1, 1);
		addText(widgetIndex++, "Boss Selection", 0xFE972F, true, true, 0, fonts, 2, 0, 1, 1);	
		
		/*
		 * Party list.
		 */
		int partyWidgetIndex = startIndex + 1000;
		int maxParticipants = 50;
		Widget partyList = Widget.addInterface(widgetIndex++);
		partyList.width = 100;
		partyList.height = 160;
		partyList.scrollMax = maxParticipants * 16;
		partyList.children(maxParticipants * 2);
		for (int i = 0; i < maxParticipants; i++) {
			Widget.addSprite(partyWidgetIndex + i, Client.getSprite("instanceshop_lobby_" + (i % 2 == 0 ? "d" : "l")));
			addText(partyWidgetIndex + maxParticipants + i, "Player" + i, 0xfec02f, false, false, 0, fonts, 0, 0, 1, 1);
			partyList.child(i, partyWidgetIndex + i, 0, 0 + (i * 16));
			partyList.child(i + maxParticipants, partyWidgetIndex + maxParticipants + i, 20,  (i * 16));
		}

	    /*
	     * Spinning NPC model.
	     */
		addNPC(widgetIndex++, startIndex, 3031, 800, true);
	    
	    /*
	     * Monster selection list.
	     */
		int selectionWidgetIndex = startIndex + 2000;
		int maxMonsters = 50;
		Widget monsterList = Widget.addInterface(widgetIndex++);
		monsterList.width = 153;
		monsterList.height = 121;
		monsterList.scrollMax = maxMonsters * 20;
		monsterList.children(maxMonsters * 4);
		for (int i = 0; i < maxMonsters; i++) {
			Widget.addSprite(selectionWidgetIndex + i, Client.getSprite("instanceshop_monster_" + (i % 2 == 0 ? "d" : "l")));
			addText(selectionWidgetIndex + maxMonsters + i, "Monster Name " + i, 0xfec02f, false, false, 0, fonts, 1, 0, 1, 1);
			Widget highlight = Widget.addSprite(selectionWidgetIndex + (maxMonsters * 2) + i, Client.getSprite("instanceshop_monster_h"));
			if (i > 0) {
				highlight.hidden = true;
			}
			addButton(selectionWidgetIndex + (maxMonsters * 3) + i, 153, 20, "Select");

			monsterList.child(i, selectionWidgetIndex + i, 0, 0 + (i * 20));
			monsterList.child(i + maxMonsters, selectionWidgetIndex + maxMonsters + i, 5, 3 + (i * 20));
			monsterList.child(i + (maxMonsters * 2), selectionWidgetIndex + (maxMonsters * 2) + i, 0, 0 + (i * 20));
			monsterList.child(i + (maxMonsters * 3), selectionWidgetIndex + (maxMonsters * 3) + i, 0, 0 + (i * 20));
		}
	    
	    /*
	     * Party buttons.
	     */
		addHover(widgetIndex++, widgetIndex, "button_small_d", "Invite");
		addHovered(widgetIndex++, "button_small_l", widgetIndex++);
		addText(widgetIndex++, "Invite", 0xFE972F, true, true, 0, fonts, 2, 0, 1, 1);

		addHover(widgetIndex++, widgetIndex, "button_small_d", "Kick");
		addHovered(widgetIndex++, "button_small_l", widgetIndex++);
		addText(widgetIndex++, "Kick", 0xFE972F, true, true, 0, fonts, 2, 0, 1, 1);
	    
	    /*
	     * Create button.
	     */
		addHover(widgetIndex++, widgetIndex, "button_medium_d", "Create Instance");
		addHovered(widgetIndex++, "button_medium_l", widgetIndex++);
		addText(widgetIndex++, "Create Instance", 0xFE972F, true, true, 0, fonts, 2, 0, 1, 1);
	    
	    /*
	     * Pricing.
	     */
		addText(widgetIndex++, "Duration:", 0xFE972F, false, true, 0, fonts, 0, 0, 1, 1);
		addText(widgetIndex++, "50 kills", 0xfec02f, true, true, 0, fonts, 0, 0, 1, 1);
		addButton(widgetIndex++, 307, "Decrease");
		addButton(widgetIndex++, 309, "Increase");
		addText(widgetIndex++, "Party size:", 0xFE972F, false, true, 0, fonts, 0, 0, 1, 1);
		addText(widgetIndex++, "1", 0xfec02f, true, true, 0, fonts, 0, 0, 1, 1);
		addButton(widgetIndex++, 307, "Decrease");
		addButton(widgetIndex++, 309, "Increase");
		addText(widgetIndex++, "Drop increase:", 0xFE972F, false, true, 0, fonts, 0, 0, 1, 1);
		addText(widgetIndex++, "0%", 0xfec02f, true, true, 0, fonts, 0, 0, 1, 1);
		addButton(widgetIndex++, 307, "Decrease");
		addButton(widgetIndex++, 309, "Increase");
		addText(widgetIndex++, "Price total:", 0xFE972F, false, true, 0, fonts, 0, 0, 1, 1);
		addText(widgetIndex++, "0M", 0xfec02f, true, true, 0, fonts, 0, 0, 1, 1);

	    /*
	     * Close button.
	     */
		Widget.addCloseButton(widgetIndex++, widgetIndex++, widgetIndex++);

		widget.setChildren(widgetIndex - startIndex - 5);
		widgetIndex = startIndex + 1;
		int childIndex = 0;
		int startX = 12;
		int startY = 14;

		widget.child(childIndex++, widgetIndex++, startX, startY); // background
		widget.child(childIndex++, widgetIndex++, startX + 232, startY + 11); // title

		widget.child(childIndex++, widgetIndex++, startX + 82, startY + 50); // current party title
		widget.child(childIndex++, widgetIndex++, startX + 217, startY + 50); // monster name title
		widget.child(childIndex++, widgetIndex++, startX + 378, startY + 50); // boss selection title

		widget.child(childIndex++, widgetIndex++, startX + 24, startY + 82); // party list
		widget.child(childIndex++, widgetIndex++, startX + 128, startY + 115); // spinning NPC
		widget.child(childIndex++, widgetIndex++, startX + 294, startY + 82); // monster selection list

		widget.child(childIndex++, widgetIndex++, startX + 23, startY + 254); // invite button
		widget.child(childIndex++, widgetIndex++, startX + 23, startY + 254); // invite button hover
		widgetIndex++;
		widget.child(childIndex++, widgetIndex++, startX + 50, startY + 263); // invite button text

		widget.child(childIndex++, widgetIndex++, startX + 86, startY + 254); // kick button
		widget.child(childIndex++, widgetIndex++, startX + 86, startY + 254); // kick button hover
		widgetIndex++;
		widget.child(childIndex++, widgetIndex++, startX + 113, startY + 263); // kick button text


		widget.child(childIndex++, widgetIndex++, startX + 157, startY + 254); // create button
		widget.child(childIndex++, widgetIndex++, startX + 157, startY + 254); // create button hover
		widgetIndex++;
		widget.child(childIndex++, widgetIndex++, startX + 216, startY + 263); // create button text

		widget.child(childIndex++, widgetIndex++, startX + 292, startY + 212); // duration text
		widget.child(childIndex++, widgetIndex++, startX + 416, startY + 212); // duration value text
		widget.child(childIndex++, widgetIndex++, startX + 370, startY + 211); // duration decrease button
		widget.child(childIndex++, widgetIndex++, startX + 451, startY + 211); // duration increase button

		widget.child(childIndex++, widgetIndex++, startX + 292, startY + 232); // party size text
		widget.child(childIndex++, widgetIndex++, startX + 416, startY + 232); // party size value text
		widget.child(childIndex++, widgetIndex++, startX + 370, startY + 231); // party size decrease button
		widget.child(childIndex++, widgetIndex++, startX + 451, startY + 231); // party size increase button

		widget.child(childIndex++, widgetIndex++, startX + 292, startY + 252); // drop increase text
		widget.child(childIndex++, widgetIndex++, startX + 416, startY + 252); // drop increase value text
		widget.child(childIndex++, widgetIndex++, startX + 370, startY + 251); // drop decrease button
		widget.child(childIndex++, widgetIndex++, startX + 451, startY + 251); // drop increase button

		widget.child(childIndex++, widgetIndex++, startX + 292, startY + 272); // price text
		widget.child(childIndex++, widgetIndex++, startX + 416, startY + 272); // price value text

		widget.child(childIndex++, widgetIndex++, startX + 458, startY + 7); // close button
		widget.child(childIndex++, widgetIndex++, startX + 458, startY + 7); // close button hover
	}

	@Override
	public boolean button(int button) {
		return true;
	}

	@Override
	public boolean configPacketReceived(int config, int value) {
		return true;
	}

	@Override
	public boolean configButtonClicked(int config, int value) {
		return true;
	}

}
