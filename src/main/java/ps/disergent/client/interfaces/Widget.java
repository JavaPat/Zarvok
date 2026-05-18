package ps.disergent.client.interfaces;

import java.util.Arrays;



import ps.disergent.client.*;
import ps.disergent.client.interfaces.clanchat.ClanChatMember;
import ps.disergent.client.widgets.BoxViewerInterface;
import ps.disergent.client.widgets.RaidInterface;
import ps.disergent.client.widgets.TradingPostInterface;

public class Widget {
	   public boolean drawItemManually = false;
	    public int manualItemSource = -1;
	    public int manualDrawWidth = 32;
	    public int manualDrawHeight = 32;
	/*
	 * Quest tab: QUEST KITS (scrollable kit cards with reqs + cost + spawn button)
	 * - Fits inside the quest tab area (174x~224)
dona	 */
	// ================================
	// CLIENT: WellOfGoodWillInterface.java
	// ================================
	public static final class WellOfGoodWillInterface {

	    public static final int START  = 12500;
	    public static final int PARENT = START;

	    private static final int SPR_BG     = 6708;
	    private static final int SPR_CLOSE  = 6004;
	    private static final int SPR_BUTTON = 389;

	    private static final int BG_W = 488;
	    private static final int BG_H = 303;

	    private static final int BG_ID     = START + 1;
	    private static final int TITLE_ID  = START + 2;
	    private static final int SUB_ID    = START + 3;

	    private static final int CLOSE_ID  = START + 4;
	    private static final int CLOSE_HOV = START + 5;

	    private static final int ROWS = 6;

	    public static final int ROW_TEXT_START = START + 50;
	    public static final int ROW_AMT_START  = START + 60;
	    public static final int ROW_BAR_BG_START = START + 70;

	    public static final int ROW_BAR_FILL_GREEN_START  = START + 80;
	    public static final int ROW_BAR_FILL_YELLOW_START = START + 90;
	    public static final int ROW_BAR_FILL_RED_START    = START + 100;

	    public static final int ROW_ITEM_START = START + 110;
	    public static final int ROW_TIME_START = START + 120;

	    public static final int ROW_DONATE_BTN_START = START + 130;
	    public static final int ROW_DONATE_TXT_START = START + 140;

	    private static final int RECENT_TITLE_ID = START + 160;
	    public static final int RECENT_1_ID = START + 161;
	    public static final int RECENT_2_ID = START + 162;
	    public static final int RECENT_3_ID = START + 163;
	    public static final int RECENT_4_ID = START + 164;
	    public static final int RECENT_5_ID = START + 165;
	    public static final int RECENT_6_ID = START + 166;

	    public static void load(TextDrawingArea[] tda) {
	        create(tda);
	    }

	    private static void create(TextDrawingArea[] tda) {
	        Widget w = addInterface(PARENT);
	        int child = 0;

	        w.totalChildren(72);

	        addSpriteLoader(BG_ID, SPR_BG);
	        setBounds(BG_ID, 10, 6, child++, w);

	        addText(TITLE_ID, "WELL OF GOOD WILL", tda, 2, ColorConstants.RS_ORANGE, true, true);
	        setBounds(TITLE_ID, 100, 17, child++, w);

	        addText(SUB_ID, "Donate coins to fill event pools & trigger bonuses.", tda, 0, 0xFFFFFF, true, true);
	        setBounds(SUB_ID, 50 + BG_W / 2, 18, child++, w);

	        addHoverButtonWSpriteLoader(CLOSE_ID, SPR_CLOSE, 16, 16, "Close", -1, CLOSE_HOV, 1);
	        addHoveredImageWSpriteLoader(CLOSE_HOV, SPR_CLOSE, 16, 16, CLOSE_HOV + 1);
	        setBounds(CLOSE_ID, 10 + BG_W - 22, 12, child++, w);
	        setBounds(CLOSE_HOV, 10 + BG_W - 22, 12, child++, w);

	        int groupTopY = 32;
	        int rowH = 34;
	        int nameW = 150;

	        int barW = 240;
	        int barH = 32;
	        int iconAreaW = 36;

	        int gap = 10;
	        int btnW = 70;
	        int btnH = 20;

	        int groupW = nameW + barW + gap + btnW;
	        int groupX = 10 + (BG_W - groupW) / 2;

	        for (int i = 0; i < ROWS; i++) {
	            int y = groupTopY + (i * rowH);

	            int nameX = groupX;
	            int nameY = 10 + y + 10;

	            int barX = groupX + nameW;
	            int barY = 10 + y + 2;

	            int btnX = barX + barW + gap;
	            int btnY = barY + 6;

	            addText(ROW_TEXT_START + i, "Event " + (i + 1) + " @red@(INACTIVE)", tda, 2, ColorConstants.RS_ORANGE, false, true);
	            setBounds(ROW_TEXT_START + i, nameX, nameY, child++, w);

	            // Background bar
	            addProgressBar(ROW_BAR_BG_START + i, barW, barH, 100, 0xD6C200, 0x3c342a);
	            setBounds(ROW_BAR_BG_START + i, barX, barY, child++, w);

	            int fillW = (barW - iconAreaW);

	            // IMPORTANT: add fills in this order (bottom -> top)
	            // RED (bottom)
	            addProgressBar(ROW_BAR_FILL_RED_START + i, fillW, barH, 0, 0x000000, 0xAA0000);
	            setBounds(ROW_BAR_FILL_RED_START + i, barX + iconAreaW, barY, child++, w);

	            // YELLOW (middle)
	            addProgressBar(ROW_BAR_FILL_YELLOW_START + i, fillW, barH, 0, 0x000000, 0xD6C200);
	            setBounds(ROW_BAR_FILL_YELLOW_START + i, barX + iconAreaW, barY, child++, w);

	            // GREEN (top)
	            addProgressBar(ROW_BAR_FILL_GREEN_START + i, fillW, barH, 0, 0x1e1e1e, 0x00AA00);
	            setBounds(ROW_BAR_FILL_GREEN_START + i, barX + iconAreaW, barY, child++, w);

	            addItemOnInterface(ROW_ITEM_START + i, PARENT, new String[] { null, null, null, null, null });
	            setBounds(ROW_ITEM_START + i, barX + 6, barY + 7, child++, w);

	            addText(ROW_AMT_START + i, "0/2b", tda, 0, 0xFFFFFF, true, true);
	            setBounds(ROW_AMT_START + i, barX + barW - 18, barY + 8, child++, w);

	            addText(ROW_TIME_START + i, "", tda, 0, 0xFFFFFF, true, true);
	            setBounds(ROW_TIME_START + i, barX + (barW / 2) + 10, barY + 18, child++, w);

	            addButtonWSpriteLoader(ROW_DONATE_BTN_START + i, SPR_BUTTON, "Donate", btnW, btnH);
	            setBounds(ROW_DONATE_BTN_START + i, btnX, btnY, child++, w);

	            addText(ROW_DONATE_TXT_START + i, "Donate", tda, 2, 0xFFFFFF, true, true);
	            setBounds(ROW_DONATE_TXT_START + i, btnX + (btnW / 2) - 6, btnY + 4, child++, w);
	        }

	        int bottomY = 10 + BG_H - 62;

	        addText(RECENT_TITLE_ID, "RECENT DONATORS", tda, 2, ColorConstants.RS_ORANGE, true, true);
	        setBounds(RECENT_TITLE_ID, 10 + BG_W / 2, bottomY, child++, w);

	        int leftColX  = 10 + 40;
	        int rightColX = 10 + (BG_W / 2) + 40;

	        addText(RECENT_1_ID, "1) -", tda, 0, 0xFFFFFF, false, true);
	        setBounds(RECENT_1_ID, leftColX, bottomY + 16, child++, w);

	        addText(RECENT_2_ID, "2) -", tda, 0, 0xFFFFFF, false, true);
	        setBounds(RECENT_2_ID, leftColX, bottomY + 30, child++, w);

	        addText(RECENT_3_ID, "3) -", tda, 0, 0xFFFFFF, false, true);
	        setBounds(RECENT_3_ID, leftColX, bottomY + 44, child++, w);

	        addText(RECENT_4_ID, "4) -", tda, 0, 0xFFFFFF, false, true);
	        setBounds(RECENT_4_ID, rightColX, bottomY + 16, child++, w);

	        addText(RECENT_5_ID, "5) -", tda, 0, 0xFFFFFF, false, true);
	        setBounds(RECENT_5_ID, rightColX, bottomY + 30, child++, w);

	        addText(RECENT_6_ID, "6) -", tda, 0, 0xFFFFFF, false, true);
	        setBounds(RECENT_6_ID, rightColX, bottomY + 44, child++, w);
	    }
	}


	public static final class ChristmasEventInterface {

	    // ==== PARENT ====
	    public static final int PARENT = 53000;

	    // ==== SPRITES (sizes) ====
	    // SPR_BG         : 488x303 (full interface background)
	    // SPR_ORNAMENT   : 16x16  (small bauble icon)
	    // SPR_REALM_PREV : 72x72  (zone preview box)
	    // SPR_BOSS_PREV  : 96x96  (corrupted Santa/Krampus preview)
	    // SPR_SLOT_BG    : 32x32  (shop item slot)
	    // SPR_FOOTER_BAR : 488x20 (skinny footer strip)
	    // SPR_CLOSE      : 16x16  (close X)
	    // SPR_BUTTON     : 110x24 (OSRS-style button)
	    private static final int SPR_BG            = 6708;
	    private static final int SPR_ORNAMENT_ICON = 6717;
	    private static final int SPR_REALM_PREVIEW = 5089;
	    private static final int SPR_BOSS_PREVIEW  = 5085;
	    private static final int SPR_SLOT_BG       = 6720;
	    private static final int SPR_FOOTER_BAR    = 6721;
	    private static final int SPR_CLOSE         = 6004;
	    private static final int SPR_BUTTON        = 6722;

	    private static final int BG_W = 488;
	    private static final int BG_H = 303;

	    // ==== MAIN COMPONENT IDS ====
	    private static final int BG_ID             = 53001;
	    private static final int TITLE_ID          = 53002;
	    private static final int ORNAMENT_ICON_ID  = 53003;
	    private static final int ORNAMENT_TEXT_ID  = 53004;
	    private static final int CLOSE_ID          = 53005;
	    private static final int CLOSE_HOV_ID      = 53006;

	    // scroll container (for the SHOP ONLY)
	    private static final int SCROLL_ID         = 53007;

	    // ==== REALM PANEL (fixed, not scrolling) ====
	    private static final int REALM_LABEL_ID    = 53010;
	    private static final int REALM_TIER_ID     = 53011;
	    private static final int REALM_COST_ID     = 53012;
	    private static final int REALM_DESC1_ID    = 53013;
	    private static final int REALM_DESC2_ID    = 53014;
	    private static final int REALM_PREVIEW_ID  = 53015;
	    private static final int REALM_UPGRADE_BTN_ID   = 53016;
	    private static final int REALM_UPGRADE_TEXT_ID  = 53017;

	    // NEW: Claim progress reward button
	    private static final int REALM_REWARD_BTN_ID   = 53033;
	    private static final int REALM_REWARD_TEXT_ID  = 53034;

	    // 3 realm progress bars: (bg, fill, label)
	    private static final int REALM_BAR_BG_START   = 53040; // 53040, 53041, 53042
	    private static final int REALM_BAR_FILL_START = 53043; // 53043, 53044, 53045
	    private static final int REALM_BAR_TEXT_START = 53046; // 53046, 53047, 53048

	    // ==== RAID PANEL (fixed, not scrolling) ====
	    private static final int RAID_LABEL_ID        = 53020;
	    private static final int RAID_STATUS_ID       = 53021;
	    private static final int RAID_KEYS_ID         = 53022;
	    private static final int RAID_BOSS_PREVIEW_ID = 53023;
	    private static final int RAID_ENTER_BTN_ID    = 53024;
	    private static final int RAID_ENTER_TEXT_ID   = 53025;

	    // ==== SHOP & FOOTER ====
	    private static final int SHOP_TITLE_ID        = 53030;
	    private static final int FOOTER_BAR_ID        = 53031;
	    private static final int FOOTER_TEXT_ID       = 53032;

	    // ==== SHOP GRID (15 slots × 3 child elements each) ====
	    private static final int SHOP_SLOT_BG_START    = 53100; // 53100–53114
	    private static final int SHOP_SLOT_ITEM_START  = 53120; // 53120–53134
	    private static final int SHOP_SLOT_PRICE_START = 53140; // 53140–53154

	    // ===============================
	    //           LOAD INTERFACE
	    // ===============================

	    public static void load(TextDrawingArea[] tda) {
	        create(tda);
	    }

	    private static void create(TextDrawingArea[] tda) {

	        Widget w = addInterface(PARENT);
	        int child = 0;

	     
	        w.totalChildren(34);

	        // ==== BACKGROUND ====
	        addSpriteLoader(BG_ID, SPR_BG);
	        setBounds(BG_ID, 10, 10, child++, w);

	        // ==== HEADER ====
	        int headerY = 16;

	        addText(TITLE_ID, "CHRISTMAS ASCENSION EVENT", tda, 2, ColorConstants.RS_ORANGE, true, true);
	        setBounds(TITLE_ID, 10 + BG_W / 2, headerY, child++, w);

	        addSpriteLoader(ORNAMENT_ICON_ID, SPR_ORNAMENT_ICON);
	        setBounds(ORNAMENT_ICON_ID, 20, headerY - 5+6, child++, w);

	        addText(ORNAMENT_TEXT_ID, "Ornaments: 0", tda, 1, 0xFFFF00, false, true);
	        setBounds(ORNAMENT_TEXT_ID,39, headerY+2, child++, w);

	        addHoverButtonWSpriteLoader(CLOSE_ID, SPR_CLOSE, 16, 16, "Close", -1, CLOSE_HOV_ID, 1);
	        addHoveredImageWSpriteLoader(CLOSE_HOV_ID, SPR_CLOSE, 16, 16, CLOSE_HOV_ID + 1);
	        setBounds(CLOSE_ID, 10 + BG_W - 22, 12, child++, w);
	        setBounds(CLOSE_HOV_ID, 10 + BG_W - 22, 12, child++, w);

	        // ==== REALM PANEL (fixed) ====
	        int leftX = 20;
	        int leftY = 50; // under header

	        addText(REALM_LABEL_ID, "Realm Progression", tda, 2, ColorConstants.RS_ORANGE, false, true);
	        setBounds(REALM_LABEL_ID, 10 + leftX, 10 + leftY - 10, child++, w);

	        addText(REALM_TIER_ID, "Current Tier: Tier 1 - Snowy Grounds", tda, 0, 0xFFFFFF, false, true);
	        setBounds(REALM_TIER_ID, 10 + leftX, 10 + leftY + 8, child++, w);

	        addText(REALM_COST_ID, "Next Upgrade Cost: 500 Ornaments", tda, 0, 0xFFE76B, false, true);
	        setBounds(REALM_COST_ID, 10 + leftX, 10 + leftY + 22, child++, w);

	        addText(REALM_DESC1_ID, "Unlocks stronger mobs and higher ornament", tda, 0, 0xFFFFFF, false, true);
	        setBounds(REALM_DESC1_ID, 10 + leftX, 10 + leftY + 36, child++, w);

	        addText(REALM_DESC2_ID, "drops plus new zone visuals.", tda, 0, 0xFFFFFF, false, true);
	        setBounds(REALM_DESC2_ID, 10 + leftX, 10 + leftY + 48, child++, w);

	        // 72x72 preview, left side
	        addText(REALM_PREVIEW_ID, "", tda, 1, 0xFFFFFF, true, true);
	     //   addSpriteLoader(REALM_PREVIEW_ID, SPR_REALM_PREVIEW);
	        setBounds(REALM_PREVIEW_ID, 10 + leftX+280, 10 + leftY + 64-24, child++, w);

	        // Upgrade button (right of preview)
	        int upgradeBtnX = leftX + 100+200;
	        int upgradeBtnY = leftY + 64-25;
	        addButtonWSpriteLoader(REALM_UPGRADE_BTN_ID, SPR_BUTTON, "Enter Realm", 110, 24);
	        setBounds(REALM_UPGRADE_BTN_ID, 10 + upgradeBtnX, 10 + upgradeBtnY, child++, w);

	        addText(REALM_UPGRADE_TEXT_ID, "Enter Realm", tda, 2, 0xFFFFFF, true, true);
	        setBounds(REALM_UPGRADE_TEXT_ID, 10 + upgradeBtnX + 55, 10 + upgradeBtnY + 5, child++, w);

	        // ==== REALM PROGRESS BARS (fixed, fully left) ====
	        int barWidth   = 150;
	        int barHeight  = 12;
	        int barX       = leftX + 100-40;      // starts under the button, well before raid panel
	        int barLabelX  = leftX+50;           // labels aligned to left column
	        int barStartY  = leftY + 95-25;   // below preview + button

	        String[] labels = {
	            "Realm 1: 0/500",
	            "Realm 2: 0/500",
	            "Realm 3: 0/500"
	        };

	        for (int i = 0; i < 3; i++) {
	            int y = barStartY + i * 18;

	            addProgressBar(REALM_BAR_BG_START + i, barWidth, barHeight, 100, 0x373737, 0x000000);
	            setBounds(REALM_BAR_BG_START + i, 10 + barX-40, 10 + y, child++, w);

	            addProgressBar(REALM_BAR_FILL_START + i, barWidth, barHeight, 0, 0x373737, 0x009900);
	            setBounds(REALM_BAR_FILL_START + i, 10 + barX-40, 10 + y, child++, w);

	            addText(REALM_BAR_TEXT_START + i, labels[i], tda, 0, 0xFFFFFF, false, true);
	            setBounds(REALM_BAR_TEXT_START + i, 10 + barLabelX, 10 + y + 1, child++, w);
	        }

	        // ==== NEW: CLAIM PROGRESS REWARD BUTTON (under bars) ====
	        int rewardBtnX = leftX + 100+200;
	        int rewardBtnY = barStartY + (3 * 18) + 8-31;

	        addButtonWSpriteLoader(REALM_REWARD_BTN_ID, SPR_BUTTON, "Claim Reward", 110, 24);
	        setBounds(REALM_REWARD_BTN_ID, 10 + rewardBtnX, 10 + rewardBtnY, child++, w);

	        addText(REALM_REWARD_TEXT_ID, "Claim", tda, 2, 0xFFFFFF, true, true);
	        setBounds(REALM_REWARD_TEXT_ID, 10 + rewardBtnX + 55, 10 + rewardBtnY + 5, child++, w);

	        // ==== RAID PANEL (fixed, right side) ====
	        int rightPanelX = 300;
	        int rightPanelY = 50;

	        addText(RAID_LABEL_ID, "Santa's Challenge", tda, 2, ColorConstants.RS_ORANGE, false, true);
	        setBounds(RAID_LABEL_ID, 10 + rightPanelX, 10 + rightPanelY - 10, child++, w);

	        addText(RAID_STATUS_ID, "Status: Locked", tda, 0, 0xFF0000, false, true);
	        setBounds(RAID_STATUS_ID, 10 + rightPanelX, 10 + rightPanelY + 8, child++, w);

	        addText(RAID_KEYS_ID, "Your Boss Keys: 0", tda, 0, 0xFFFFFF, false, true);
	        setBounds(RAID_KEYS_ID, 10 + rightPanelX, 10 + rightPanelY + 22, child++, w);

	        // 96x96 boss preview box under the texts
	        addText(RAID_BOSS_PREVIEW_ID, "", tda, 1, 0xFFFFFF, true, true);
	       // addSpriteLoader(RAID_BOSS_PREVIEW_ID, SPR_BOSS_PREVIEW);
	        setBounds(RAID_BOSS_PREVIEW_ID, 10 + rightPanelX, 10 + rightPanelY + 40+25, child++, w);

	        // ENTER RAID button centered under the preview box
	        int raidBtnY = rightPanelY + 40 + 96 + 4-20-50; // bottom of box + 4px
	        int raidBtnX = rightPanelX + (96 - 110) / 2+27; // center 110px button under 96px box
	        addButtonWSpriteLoader(RAID_ENTER_BTN_ID, SPR_BUTTON, "Enter Boss", 110, 24);
	        setBounds(RAID_ENTER_BTN_ID, 10 + raidBtnX, 10 + raidBtnY, child++, w);

	        addText(RAID_ENTER_TEXT_ID, "Fight Boss", tda, 2, 0xFFFFFF, true, true);
	        setBounds(RAID_ENTER_TEXT_ID, 10 + raidBtnX + 55, 10 + raidBtnY + 5, child++, w);

	        // ==== FOOTER (fixed) ====
	        int footerY = 10 + BG_H - 22;
	        addSpriteLoader(FOOTER_BAR_ID, SPR_FOOTER_BAR);
	        setBounds(FOOTER_BAR_ID, 10 + 1, footerY, child++, w);

	        addText(FOOTER_TEXT_ID, "Tip: Earn Holiday-tokens by defeating Christmas mobs.", tda,
	                0, 0xFFFFFF, true, true);
	        setBounds(FOOTER_TEXT_ID, 10 + BG_W / 2, footerY + 4, child++, w);

	        // ==== SHOP SCROLL (full-width bottom, below everything) ====
	        Widget scroll = addInterface(SCROLL_ID);

	        // visible window for shop: full width, safely below bars & ENTER RAID, above footer
	        scroll.width  = 448;     // full-width between left/right margins
	        scroll.height = 100;      // small strip; scroll to see all rows
	        scroll.scrollMax = 180;  // enough to scroll all 3 rows + prices

	        // bars bottom y ≈ 203, raid button bottom ≈ 224 --> start scroll lower
	        int scrollX = 10 + 20;   // 30
	        int scrollY = 10 + 230;  // starts below bars & raid button (no overlap)
	        setBounds(SCROLL_ID, scrollX, scrollY-50, child++, w);

	        // Shop title + 3x5 grid (15 slots, 3 children each) = 1 + 45 = 46
	        scroll.totalChildren(46);
	        int c = 0;

	        // ----- SHOP TITLE (inside scroll) -----
	        int shopTitleY = 0;
	        addText(SHOP_TITLE_ID, "Santa's Holiday Shop", tda, 2, ColorConstants.RS_ORANGE, true, true);
	        setBounds(SHOP_TITLE_ID, scroll.width / 2, shopTitleY, c++, scroll);

	        // ----- SHOP GRID (3x5, 32x32) -----
	        int slotSize = 32;
	        int gapX     = 10;
	        int gapY     = 20;  // more vertical space so prices never overlap

	        int gridWidth = 5 * slotSize + 4 * gapX;       // 5 columns
	        int gridX = (scroll.width - gridWidth) / 2;    // center within scroll width
	        int gridY = shopTitleY + 18;                   // under title

	        String[] defaultPrices = {
	                "200","500","500","250","250",
	                "200","500","1000","2500","3500",
	                "1000","1250","1500","2000","4000"
	        };

	        for (int i = 0; i < 15; i++) {
	            int col = i % 5;
	            int row = i / 5;

	            int x = gridX + col * (slotSize + gapX);
	            int y = gridY + row * (slotSize + gapY);

	            // Background (32x32)
	            addSpriteLoader(SHOP_SLOT_BG_START + i, SPR_SLOT_BG);
	            setBounds(SHOP_SLOT_BG_START + i, x, y, c++, scroll);

	            // Item (uses scroll as parent so it scrolls)
	            addItemOnInterface(SHOP_SLOT_ITEM_START + i, SCROLL_ID,
	                    new String[] { "Buy", "Value", null, null, null });
	            setBounds(SHOP_SLOT_ITEM_START + i, x + 2, y + 2, c++, scroll);

	            // Price under each slot – spaced so rows never clash
	            addText(SHOP_SLOT_PRICE_START + i, defaultPrices[i], tda, 0, 0xFFE76B, true, true);
	            setBounds(SHOP_SLOT_PRICE_START + i,
	                    x + slotSize / 2,
	                    y + slotSize + 12-5,
	                    c++, scroll);
	        }
	    }


	}
	public static final class PetUnlockInterface {

	    // ==== PARENT / CORE ====
	    public static final int PARENT = 49500;

	    // Background sprite (488x303)
	    private static final int SPR_BG_PETS = 6708;

	    // 8 different 82x78 card sprites
	    private static final int[] SPR_CARD_BG = {
	            6709, 6710, 6711, 6712,
	            6713, 6714, 6715, 6716
	    };

	    // Button sprites
	    private static final int SPR_CLOSE   = 1068;
	    private static final int SPR_BACK    = 6001; // your “tab” style blank button

	    // Background size
	    private static final int BG_W = 488;
	    private static final int BG_H = 303;

	    private static final int OFFSET_X = 10;
	    private static final int OFFSET_Y = 10;

	    // ==== GRID / SCROLL ====
	    private static final int CARDS   = 30;
	    private static final int COLS    = 5;
	    private static final int CARD_W  = 82;
	    private static final int CARD_H  = 78;

	    private static final int SCROLL_ID      = 49520;
	    private static final int SCROLL_VIEW_W  = 448;
	    private static final int SCROLL_VIEW_H  = 210;

	    private static final int GRID_START_X = 4;
	    private static final int GRID_START_Y = 4;
	    private static final int COL_GAP      = 4;
	    private static final int ROW_GAP      = 6;

	    // ==== ID ranges ====
	    public static final int CARD_BG_START         = 49600;
	    public static final int CARD_ITEM_START       = 49700;
	    public static final int CARD_RANK_TEXT_START  = 49800;
	    public static final int CARD_COST_TEXT_START  = 49900;
	    public static final int CARD_TIER_TEXT_START  = 50000; // NEW: extra text above rank

	    // ==== Misc components ====
	    private static final int BG_ID              = 49501;
	    private static final int TITLE_ID           = 49502;
	    private static final int CLOSE_ID           = 49503;
	    private static final int CLOSE_HOV          = 49504;
	    private static final int BURN_POINTS_ID     = 49509;

	    private static final int BACK_BTN_ID        = 49512;
	    private static final int BACK_BTN_HOV       = 49513;
	    private static final int BACK_BTN_TEXT_ID   = 49514; // not used directly below, but reserved

	    public static void load(TextDrawingArea[] tda) {
	        create(tda);
	    }

	    private static void create(TextDrawingArea[] tda) {
	        Widget w = addInterface(PARENT);
	        int child = 0;

	        /*
	         * Parent children:
	         * 0  - background
	         * 1  - title
	         * 2  - close
	         * 3  - close hover
	         * 4  - burn points text
	         * 5  - Go Back btn
	         * 6  - Go Back text
	         * 7  - scroll
	         */
	        w.totalChildren(8);

	        // ==== Background ====
	        addSpriteLoader(BG_ID, SPR_BG_PETS);
	        setBounds(BG_ID, OFFSET_X, OFFSET_Y, child++, w);

	        // ==== Title ====
	        addText(TITLE_ID, "Pet Unlocks", tda, 2, 0xFFFF00, true, true);
	        setBounds(TITLE_ID, OFFSET_X + BG_W / 2, OFFSET_Y + 9, child++, w);

	        // ==== Close button (top-right) ====
	        int closeX = OFFSET_X + BG_W - 28;
	        int closeY = OFFSET_Y + 4;
	        addHoverButtonWSpriteLoader(CLOSE_ID, SPR_CLOSE, 21, 21, "Close", -1, CLOSE_HOV, 1);
	        addHoveredImageWSpriteLoader(CLOSE_HOV, SPR_CLOSE, 21, 21, CLOSE_HOV + 1);
	        setBounds(CLOSE_ID, closeX, closeY, child++, w);
	        setBounds(CLOSE_HOV, closeX, closeY, child++, w);

	        // ==== Burn Points text (bottom-ish right) ====
	        addText(BURN_POINTS_ID, "Total Burn points: 0", tda, 2, 0xFFFF00, false, true);
	        setBounds(BURN_POINTS_ID, OFFSET_X + 166, OFFSET_Y + 264, child++, w);

	        // ==== GO BACK BUTTON (bottom-left) ====
	        int backX = OFFSET_X + 8;
	        int backY = OFFSET_Y + BG_H - 296;
	        addButtonWSpriteLoader(BACK_BTN_ID, 389, "Go back", 55, 20);
	        addText(BACK_BTN_HOV, "Back", ColorConstants.RED1, true, true, 100, tda, 2);
	        setBounds(BACK_BTN_ID, backX, backY, child++, w);
	        setBounds(BACK_BTN_HOV, backX + 25, backY + 2, child++, w);

	        // ==== SCROLL (pet cards) ====
	        Widget scroll = addInterface(SCROLL_ID);

	        int scrollX = OFFSET_X + 20;
	        int scrollY = OFFSET_Y + 40;
	        setBounds(SCROLL_ID, scrollX, scrollY, child++, w);

	        scroll.width  = SCROLL_VIEW_W;
	        scroll.height = SCROLL_VIEW_H;

	        int rows = (int) Math.ceil(CARDS / (double) COLS);
	        scroll.scrollMax = rows * CARD_H + (rows - 1) * ROW_GAP + 10;

	        // 5 children per card now:
	        //  - bg
	        //  - item
	        //  - tier text (NEW)
	        //  - rank text
	        //  - cost text
	        scroll.totalChildren(CARDS * 5);

	        int childIndex = 0;

	        for (int i = 0; i < CARDS; i++) {

	            int row = i / COLS;
	            int col = i % COLS;

	            int x = GRID_START_X + col * (CARD_W + COL_GAP);
	            int y = GRID_START_Y + row * (CARD_H + ROW_GAP);

	            int bgId   = CARD_BG_START        + i;
	            int itemId = CARD_ITEM_START      + i;
	            int tierId = CARD_TIER_TEXT_START + i; // NEW
	            int rankId = CARD_RANK_TEXT_START + i;
	            int costId = CARD_COST_TEXT_START + i;

	            int spriteIndex = Math.min(i / 4, SPR_CARD_BG.length - 1);

	            addSpriteLoader(bgId, SPR_CARD_BG[spriteIndex]);
	            setBounds(bgId, x, y, childIndex++, scroll);

	            // Item icon
	            int itemX = x + (CARD_W / 2) - 16;
	            int itemY = y + 6;

	            addItemOnInterface(itemId, SCROLL_ID, new String[] { "Unlock", null, null, null, null });
	            setBounds(itemId, itemX, itemY, childIndex++, scroll);

	            // NEW: Tier text (top of text block)
	            addText(tierId, "C", tda, 2, ColorConstants.WHITE, false, true);
	            setBounds(tierId, x + 6, y + 38-1, childIndex++, scroll);

	            // Rank text (middle line)
	            addText(rankId, "+50 Damage", tda, 0, ColorConstants.SNOW_WHITE, false, true);
	            setBounds(rankId, x + 6, y + 50, childIndex++, scroll);

	            // Cost text (bottom line)
	            addText(costId, "220K BURN", tda, 2, ColorConstants.YELLOW, false, true);
	            setBounds(costId, x + 6, y + 62, childIndex++, scroll);
	        }
	    }
	}



	public static final class BingoInterface {

	    // Parent interface ID
	    public static final int PARENT = 49270;

	    // Your 311x312 bingo board sprite (this exact image)
	    private static final int SPR_BG_BINGO = 60073;

	    // Background size
	    private static final int BG_W = 311;
	    private static final int BG_H = 312;

	    // Offset where the board is drawn in the game window
	    private static final int OFFSET_X = 12 + 65;
	    private static final int OFFSET_Y = 10;

	    // ---- EXACT GRID CENTERS (from your image) ----

	    // Grey tile centers: 5 columns
	    private static final int[] GREY_CENTER_X = { 78, 123, 168, 214, 260 };

	    // Grey tile centers: 5 rows
	    private static final int[] GREY_CENTER_Y = { 54, 99, 144, 189, 234 };

	    // Black row rewards (left column)
	    private static final int BLACK_LEFT_CENTER_X = 28;

	    // Black column rewards (bottom row)
	    private static final int BLACK_BOTTOM_CENTER_Y = 284;

	    // ---- ID ranges ----
	    // 25 grey tiles (task items)
	    public static final int GREY_ITEM_START   = 49300; // 49300..49324

	    // 5 row rewards + 5 column rewards (item icons)
	    public static final int REWARD_ITEM_START = 49330; // 49330..49339

	    // Labels for each reward tile
	    public static final int REWARD_TEXT_START = 49340; // 49340..49349

	    // Progress bars (background + fill) under each grey tile
	    public static final int PROGRESS_BG_START   = 49360; // 49360..49384 (25 backgrounds)
	    public static final int PROGRESS_FILL_START = 49385; // 49385..49409 (25 fills)

	    // Misc components
	    private static final int BG_ID     = 49271;
	    private static final int TITLE_ID  = 49272;
	    private static final int LEGEND_ID = 49273;
	    private static final int CLOSE_ID  = 49274;
	    private static final int CLOSE_HOV = 49275;

	    public static void load(TextDrawingArea[] tda) {
	        create(tda);
	    }

	    private static void create(TextDrawingArea[] tda) {
	        Widget w = addInterface(PARENT);
	        int child = 0;

	        /*
	         * Children:
	         *  0       - background
	         *  1       - title
	         *  2       - legend
	         *  3       - close
	         *  4       - close hover
	         *
	         *  5..79   - 25 grey tiles, each:
	         *              item slot
	         *              progress bar background
	         *              progress bar fill
	         *            (25 * 3 = 75 children)
	         *
	         * 80..89   - 5 row rewards: item + text (10)
	         * 90..99   - 5 column rewards: item + text (10)
	         *
	         * Total = 100 children
	         */
	        w.totalChildren(100);

	        // ========================
	        // Background & header
	        // ========================

	        // Background board image (311x312) at (12,10)
	        addSpriteLoader(BG_ID, SPR_BG_BINGO);
	        setBounds(BG_ID, OFFSET_X, OFFSET_Y, child++, w);

	        // Title
	        addText(TITLE_ID, "Maxscape Bingo Board", tda, 2, 0xFF981F, true, true);
	        setBounds(TITLE_ID, OFFSET_X + BG_W / 2, OFFSET_Y + 4, child++, w);

	        // Legend
	        addText(LEGEND_ID, "Complete any 5 in a line to claim its reward.", tda, 0, 0xFFFFFF, true, true);
	        setBounds(LEGEND_ID, OFFSET_X + BG_W / 2, OFFSET_Y + 18, child++, w);

	        // Close button (top-right of board)
	        addHoverButtonWSpriteLoader(CLOSE_ID,   1068, 21, 21, "Close", -1, CLOSE_HOV, 1);
	        addHoveredImageWSpriteLoader(CLOSE_HOV, 1068, 21, 21, CLOSE_HOV + 1);

	        int closeX = OFFSET_X + BG_W - 24;
	        int closeY = OFFSET_Y + 5;
	        setBounds(CLOSE_ID,  closeX, closeY, child++, w);
	        setBounds(CLOSE_HOV, closeX, closeY, child++, w);

	        // ========================
	        // GREY TILES – 25 task slots + progress bars
	        // ========================

	        int greyIndex = 0;
	        for (int r = 0; r < 5; r++) {
	            int centerY = GREY_CENTER_Y[r];
	            for (int c = 0; c < 5; c++) {
	                int centerX = GREY_CENTER_X[c];

	                int itemId       = GREY_ITEM_START     + greyIndex;
	                int barBgId      = PROGRESS_BG_START   + greyIndex;
	                int barFillId    = PROGRESS_FILL_START + greyIndex;

	                // Items are 32x32, center them on the tile
	                int x = OFFSET_X + centerX - 16;
	                int y = OFFSET_Y + centerY - 16;

	                // Item slot
	                addItemOnInterface(itemId, PARENT,
	                        new String[] { "View tile", null, null, null, null });
	                setBounds(itemId, x, y, child++, w);

	                // Progress bar just below the item
	                int barWidth  = 28+8;
	                int barHeight = 4+1;
	                int barX = OFFSET_X + centerX - (barWidth / 2-1);
	                int barY = y + 32 + 2-2; // a few pixels under the icon

	                // Background bar
	                addProgressBar(barBgId, barWidth, barHeight, 0, 0xFF0000, 0x00FF00); // like your example
	                setBounds(barBgId, barX, barY, child++, w);

	                // Fill bar (this is the one you’ll update from server to show completion)
	                addProgressBar(barFillId, barWidth, barHeight, 0, 0xFF0000, 0x00FF00);
	                setBounds(barFillId, barX, barY, child++, w);

	                greyIndex++;
	            }
	        }

	        // ========================
	        // ROW REWARDS – left side (5)
	        // ========================
	        for (int r = 0; r < 5; r++) {
	            int centerY = GREY_CENTER_Y[r];
	            int centerX = BLACK_LEFT_CENTER_X;

	            int itemId = REWARD_ITEM_START + r;      // 49330..49334
	            int textId = REWARD_TEXT_START + r;      // 49340..49344

	            int x = OFFSET_X + centerX - 16;
	            int y = OFFSET_Y + centerY - 16;

	            addItemOnInterface(itemId, PARENT,
	                    new String[] { "Claim reward", null, null, null, null });
	            setBounds(itemId, x, y, child++, w);

	            addText(textId, "", tda, 0, 0xFFFF00, true, true);
	            setBounds(textId, x + 16, y + 32 + 8, child++, w);
	        }

	        // ========================
	        // COLUMN REWARDS – bottom (5)
	        // ========================
	        for (int c = 0; c < 5; c++) {
	            int centerX = GREY_CENTER_X[c];
	            int centerY = BLACK_BOTTOM_CENTER_Y;

	            int itemId = REWARD_ITEM_START + 5 + c;  // 49335..49339
	            int textId = REWARD_TEXT_START + 5 + c;  // 49345..49349

	            int x = OFFSET_X + centerX - 16;
	            int y = OFFSET_Y + centerY - 16;

	            addItemOnInterface(itemId, PARENT,
	                    new String[] { "Claim reward", null, null, null, null });
	            setBounds(itemId, x, y, child++, w);

	            addText(textId, "", tda, 0, 0xFFFF00, true, true);
	            setBounds(textId, x + 16, y + 32 + 8, child++, w);
	        }
	    }
	}


	public static final class SacrificeExchange {

	    // === ROOT / TABS ===
	    public static final int PARENT_ID = 59100;   // (optional, not used here)
	    public static final int BLACK_ID  = 59160;   // Black Market (SELL / 5h)
	    public static final int SHOP_ID   = 59200;   // Exclusive Shop (BUY / 24h)

	    // Layout
	    private static final int BG_W = 488, BG_H = 300;
	    private static final int PAD_X = 14,  PAD_Y = 8;
	    private static final int CONTENT_W = BG_W - PAD_X * 2;

	    // Counts
	    private static final int BLACK_ROWS = 10; // 10 sellables per 5h cycle
	    private static final int SHOP_ROWS  = 5;  // 5 buyables per 24h cycle

	    // Sprites (ensure these exist in your cache)
	    private static final int SPR_BG        = 1061;   // 488x300 (known good)
	    private static final int SPR_TAB_BLACK = 52000;  // "Black Market" tab
	    private static final int SPR_TAB_SHOP  = 52000;  // "Exclusive Shop" tab
	    private static final int SPR_BUY       = 52003;
	    private static final int SPR_SELL      = 52004;

	    // ===== PUBLIC ENTRY =====
	    public static void load(TextDrawingArea[] tda) {
	        blackMarketScreen(tda);
	        exclusiveShopScreen(tda);
	    }

	    // =========================
	    // BLACK MARKET (SELL / 10)
	    // =========================
	    private static void blackMarketScreen(TextDrawingArea[] tda) {
	        Widget w = addInterface(BLACK_ID);
	        int child = 0;

	        final int LEFT_X = PAD_X;
	        final int LEFT_Y = PAD_Y + 84;
	        final int LEFT_W = 300;
	        final int LEFT_H = 214;

	        final int RIGHT_X = LEFT_X + LEFT_W + 8;
	        final int RIGHT_Y = LEFT_Y;
	        final int RIGHT_W = CONTENT_W - LEFT_W - 8;
	        final int RIGHT_H = LEFT_H;

	        // children:
	        // bg, title, sp = 3
	        // tabs: (btn+hover+text)*2 = 6  -> 9
	        // timer line                = 1  -> 10
	        // left scroll               = 1  -> 11
	        // right panel               = 1  -> 12
	        w.totalChildren(14);

	        // --- Background + header (title + SP)
	        addSpriteLoader(BLACK_ID + 1, SPR_BG);                        setBounds(BLACK_ID + 1, 12, 10, child++, w);
	        addText       (BLACK_ID + 2, "(SP) Black Market", tda, 2, ColorConstants.BRIGHTER_ORANGE, true, true);
	                                                                     setBounds(BLACK_ID + 2, BG_W/2+12, PAD_Y + 6-3+8, child++, w);
	        addText       (BLACK_ID + 3, "SP: 0", tda, 2, ColorConstants.YELLOW1, false, true);
	                                                                     setBounds(BLACK_ID + 3, BG_W/2 -220+12, PAD_Y + 4+8, child++, w);
	                                                                     final int CLOSE_BTN   = BLACK_ID + 20;
	                                                                     final int CLOSE_HOVER = BLACK_ID + 21;
	                                                                     addHoverButtonWSpriteLoader(CLOSE_BTN,   1068, 21, 21, "Close", -1, CLOSE_HOVER, 1);
	                                                                     addHoveredImageWSpriteLoader(CLOSE_HOVER, 1068, 21, 21, CLOSE_HOVER + 1);
	                                                                     int closeX = BG_W - PAD_X - 10; // snug to right edge
	                                                                     int closeY = PAD_Y + 8;
	                                                                     setBounds(CLOSE_BTN,   closeX, closeY, child++, w);
	                                                                     setBounds(CLOSE_HOVER, closeX, closeY, child++, w);

	        // --- Tabs row
	        final int tabsY = PAD_Y + 30+10;
	        // Left tab (Black Market)
	        addHoverButtonWSpriteLoader(BLACK_ID + 5, SPR_TAB_BLACK, 120, 32, "Black Market", -1, BLACK_ID + 6, 1);
	        addHoveredImageWSpriteLoader(BLACK_ID + 6, SPR_TAB_BLACK, 120, 32, BLACK_ID + 7);
	        addText(BLACK_ID + 15, "Black Market", tda, 2, ColorConstants.PALE_ORANGE, true, true);

	        // Right tab (Exclusive Shop)
	        addHoverButtonWSpriteLoader(BLACK_ID + 8, SPR_TAB_SHOP, 120, 32, "Exclusive Shop", -1, BLACK_ID + 9, 1);
	        addHoveredImageWSpriteLoader(BLACK_ID + 9, SPR_TAB_SHOP, 120, 32, BLACK_ID + 10);
	        addText(BLACK_ID + 16, "Exclusive Shop", tda, 2, ColorConstants.PALE_ORANGE, true, true);

	        int tabsTotalW = 120 * 2 + 16;
	        int tabsStartX = (BG_W - tabsTotalW) / 2;

	        // Left tab (button + hover + text)
	        setBounds(BLACK_ID + 5,  tabsStartX,             tabsY, child++, w);
	        setBounds(BLACK_ID + 6,  tabsStartX,             tabsY, child++, w);
	        setBounds(BLACK_ID + 15, tabsStartX + 60,        tabsY + 9, child++, w);

	        // Right tab (button + hover + text)
	        int rightTabX = tabsStartX + 120 + 16;
	        setBounds(BLACK_ID + 8,  rightTabX,              tabsY, child++, w);
	        setBounds(BLACK_ID + 9,  rightTabX,              tabsY, child++, w);
	        setBounds(BLACK_ID + 16, rightTabX + 60,         tabsY + 9, child++, w);

	        // --- Timer (5h cycle) directly under tabs
	        addText(BLACK_ID + 4, "5h cycle ends in: 00:00:00", tda, 0, 0x00FFFF, true, true);
	        setBounds(BLACK_ID + 4, BG_W / 2, tabsY + 36, child++, w);

	        // --- LEFT: grid 4x3 (we use 10)
	        final int COLS   = 4;
	        final int TILE_W = 66, TILE_H = 70, GAP = 8;
	        final int GRID_LEFT_PAD = (LEFT_W - (COLS * TILE_W + (COLS - 1) * GAP)) / 2;

	        final int BLACK_SCROLL = BLACK_ID + 300;
	        Widget scroll = addInterface(BLACK_SCROLL);
	        scroll.width = LEFT_W;
	        scroll.height = LEFT_H-13;
	        scroll.scrollMax = 250;

	        // per tile: name, icon, value, sold = 4 children
	        scroll.totalChildren(BLACK_ROWS * 4);

	        int scIdx = 0, placed = 0, rows = 3, yTop = 6;
	        for (int r = 0; r < rows; r++) {
	            int yRow = yTop + r * (TILE_H + GAP);
	            for (int c = 0; c < COLS; c++) {
	                if (placed >= BLACK_ROWS) break;

	                int xCol = GRID_LEFT_PAD + c * (TILE_W + GAP);
	                int base = BLACK_ID + 100 + placed * 16;

	                // Name (top)
	                addText(base + 1, "-", tda, 0, 0xFFFFFF, true, true);
	                scroll.child(scIdx++, base + 1, xCol + TILE_W / 2, yRow);

	                // Icon (center)
	        	//	addToItemGroup((base + 0, BLACK_SCROLL, 10, 17, 3, true, new String[] { "Select", null, null, null, null }); // try now.

	                addItemOnInterface(base + 0, BLACK_SCROLL, new String[] { "Select", null, null, null, null });
	                scroll.child(scIdx++, base + 0, xCol + (TILE_W - 32) / 2, yRow + 14);
	                makeClickable(base + 0, "Select"); // << interface-only selection

	                // Value (SP)
	                addText(base + 2, "Value: 0 SP", tda, 0, 0xFFFF00, true, true);
	                scroll.child(scIdx++, base + 2, xCol + TILE_W / 2, yRow + 14 + 34 + 2);

	                // Sold this cycle
	                addText(base + 3, "Sold: 0", tda, 0, 0xAAAAAA, true, true);
	                scroll.child(scIdx++, base + 3, xCol + TILE_W / 2, yRow + 14 + 34 + 2 + 12);

	                // // (Optional dev preview) show item id 1:
	                // setInvItem(base + 0, 0, 1, 1);

	                placed++;
	            }
	        }
	        setBounds(BLACK_SCROLL, LEFT_X, LEFT_Y+11, child++, w);

	        // --- RIGHT PANEL (details + SELL x1 / SELL ALL)
	        final int PANEL = BLACK_ID + 400;
	        Widget panel = addInterface(PANEL);
	        // title, icon, value, sold, hot,
	        // sell1Btn, sell1Hover, sell1Caption,
	        // sellAllBtn, sellAllHover, sellAllCaption
	        panel.totalChildren(11);

	        addText(PANEL + 1, "Select an item", tda, 1, 0xFF981F, true, true);
	        panel.child(0, PANEL + 1, RIGHT_W / 2, 6);

	        addToItemGroup(PANEL + 2, 1, 1, 0, 0, false);
	        panel.child(1, PANEL + 2, (RIGHT_W - 32) / 2, 26);
	        makeClickable(PANEL + 2, "Select"); // allow selecting from the big icon too

	        addText(PANEL + 3, "Value: 0 SP", tda, 0, 0xFFFF00, true, true);
	        panel.child(2, PANEL + 3, RIGHT_W / 2, 26 + 36 + 8);

	        addText(PANEL + 4, "Sold this cycle: 0", tda, 0, 0xAAAAAA, true, true);
	        panel.child(3, PANEL + 4, RIGHT_W / 2, 26 + 36 + 8 + 14);

	        addText(PANEL + 5, "", tda, 0, 0x00FF00, true, true); // "HOT +10% SP"
	        panel.child(4, PANEL + 5, RIGHT_W / 2, 26 + 36 + 8 + 28);

	        // --- Buttons row (center both)
	        int gap = 16;
	        int totalW = 55 + gap + 55;
	        int startX = (RIGHT_W - totalW) / 2;
	        int yBtn  = RIGHT_H - 40;

	        // Sell x1
	        addHoverButtonWSpriteLoader(PANEL + 6,  SPR_SELL, 55, 32, "Sell x1", -1, PANEL + 7, 1);
	        addHoveredImageWSpriteLoader(PANEL + 7,  SPR_SELL, 55, 32, PANEL + 8);
	        addText(PANEL + 9, "Sell x1", tda, 0, 0xFFFFFF, true, true);
	        panel.child(5, PANEL + 6, startX+10,       yBtn-15);
	        panel.child(6, PANEL + 7, startX+10,       yBtn-15);
	        panel.child(7, PANEL + 9, startX + 27+10,  yBtn + 10-15);

	        // Sell ALL
	        addHoverButtonWSpriteLoader(PANEL + 16, SPR_SELL, 55, 32, "Sell ALL", -1, PANEL + 17, 1);
	        addHoveredImageWSpriteLoader(PANEL + 17, SPR_SELL, 55, 32, PANEL + 18);
	        addText(PANEL + 19, "Sell ALL", tda, 0, 0xFFFFFF, true, true);
	        panel.child(8, PANEL + 16, startX + 55 + gap,      yBtn-15);
	        panel.child(9, PANEL + 17, startX + 55 + gap,      yBtn-15);
	        panel.child(10, PANEL + 19, startX + 55 + gap + 27, yBtn + 10-15);

	        // // (Optional dev preview)
	        // setInvItem(PANEL + 2, 0, 1, 1);

	        setBounds(PANEL, RIGHT_X, RIGHT_Y, child++, w);
	    }

	    // =========================
	    // EXCLUSIVE SHOP (BUY / 5)
	    // =========================
	    private static void exclusiveShopScreen(TextDrawingArea[] tda) {
	        Widget w = addInterface(SHOP_ID);
	        int child = 0;

	        final int LEFT_X = PAD_X;
	        final int LEFT_Y = PAD_Y + 84;
	        final int LEFT_W = 180; // narrow list
	        final int LEFT_H = 214;

	        final int RIGHT_X = LEFT_X + LEFT_W + 8;
	        final int RIGHT_Y = LEFT_Y;
	        final int RIGHT_W = CONTENT_W - LEFT_W - 8;
	        final int RIGHT_H = LEFT_H;

	        // children:
	        // bg, title, sp = 3
	        // tabs: (btn+hover+text)*2 = 6  -> 9
	        // timer line                = 1  -> 10
	        // left scroll               = 1  -> 11
	        // right panel               = 1  -> 12
	        w.totalChildren(14);

	        // --- Background + header (title + SP)
	        addSpriteLoader(SHOP_ID + 1, SPR_BG);                         setBounds(SHOP_ID + 1,12, 10, child++, w);
	        addText       (SHOP_ID + 2, "(SP) Exclusive Shop", tda, 2, ColorConstants.BRIGHTER_ORANGE, true, true);
	                                                                     setBounds(SHOP_ID + 2, BG_W/2+12, PAD_Y + 6-3+8, child++, w);
	        addText       (SHOP_ID + 3, "SP: 0", tda, 2, ColorConstants.YELLOW1, false, true);
	                                                                     setBounds(SHOP_ID + 3, BG_W/2 -220+12, PAD_Y + 4+8, child++, w);
	                                                                     // --- Close button (top-right)
	                                                                     final int CLOSE_BTN   = SHOP_ID + 20;
	                                                                     final int CLOSE_HOVER = SHOP_ID + 21;
	                                                                     addHoverButtonWSpriteLoader(CLOSE_BTN,   1068, 21, 21, "Close", -1, CLOSE_HOVER, 1);
	                                                                     addHoveredImageWSpriteLoader(CLOSE_HOVER, 1068, 21, 21, CLOSE_HOVER + 1);
	                                                                     int closeX = BG_W - PAD_X - 10;
	                                                                     int closeY = PAD_Y + 8;
	                                                                     setBounds(CLOSE_BTN,   closeX, closeY, child++, w);
	                                                                     setBounds(CLOSE_HOVER, closeX, closeY, child++, w);
	        // --- Tabs row
	        int tabsY = PAD_Y + 30+10;
	        // Left tab (Black Market)
	        addHoverButtonWSpriteLoader(SHOP_ID + 5, SPR_TAB_BLACK, 120, 32, "Black Market", -1, SHOP_ID + 6, 1);
	        addHoveredImageWSpriteLoader(SHOP_ID + 6, SPR_TAB_BLACK, 120, 32, SHOP_ID + 7);
	        addText(SHOP_ID + 15, "Black Market", tda, 2, ColorConstants.PALE_ORANGE, true, true);

	        // Right tab (Exclusive Shop)
	        addHoverButtonWSpriteLoader(SHOP_ID + 8, SPR_TAB_SHOP, 120, 32, "Exclusive Shop", -1, SHOP_ID + 9, 1);
	        addHoveredImageWSpriteLoader(SHOP_ID + 9, SPR_TAB_SHOP, 120, 32, SHOP_ID + 10);
	        addText(SHOP_ID + 16, "Exclusive Shop", tda, 2, ColorConstants.PALE_ORANGE, true, true);

	        int tabsTotalW = 120 * 2 + 16;
	        int tabsStartX = (BG_W - tabsTotalW) / 2;

	        setBounds(SHOP_ID + 5,  tabsStartX,             tabsY, child++, w);
	        setBounds(SHOP_ID + 6,  tabsStartX,             tabsY, child++, w);
	        setBounds(SHOP_ID + 15, tabsStartX + 60,        tabsY + 9, child++, w);

	        int rightTabX = tabsStartX + 120 + 16;
	        setBounds(SHOP_ID + 8,  rightTabX,              tabsY, child++, w);
	        setBounds(SHOP_ID + 9,  rightTabX,              tabsY, child++, w);
	        setBounds(SHOP_ID + 16, rightTabX + 60,         tabsY + 9, child++, w);

	        // --- Timer (24h cycle) directly under tabs
	        addText(SHOP_ID + 4, "24h cycle ends in: 00:00:00", tda, 0, 0x00FFFF, true, true);
	        setBounds(SHOP_ID + 4, BG_W / 2, tabsY + 36, child++, w);

	        // --- LEFT: list of 5 rows (icon + name + hot-line)
	        final int ROW_H = 38, GAP = 6, ROWS = SHOP_ROWS;

	        final int SHOP_SCROLL = SHOP_ID + 300;
	        Widget scroll = addInterface(SHOP_SCROLL);
	        scroll.width = LEFT_W+50;
	        //scroll.height = LEFT_H-13;
	        //scroll.scrollMax = 250;
	        scroll.height = LEFT_H-13;
	        scroll.scrollMax = 5 * (ROW_H + GAP) + 12 + 10;
	        scroll.totalChildren(ROWS * 3);

	        int scIdx = 0;
	        for (int i = 0; i < ROWS; i++) {
	            int y = 6 + i * (ROW_H + GAP);
	            int row = SHOP_ID + 100 + i * 16;

	            addItemOnInterface(row + 0, SHOP_SCROLL, new String[] { "Select", null, null, null, null});
	            scroll.child(scIdx++, row + 0, 6, y + 2);
	            makeClickable(row + 0, "Select"); // << interface-only selection

	            addText(row + 1, "-", tda, 0, 0xFFFFFF, false, true);     // name (left aligned)
	            scroll.child(scIdx++, row + 1, 6 + 32 + 6, y + 4);

	            addText(row + 2, "", tda, 0, 0x00FFFF, false, true);      // "HOT BUY -10%"
	            scroll.child(scIdx++, row + 2, 6 + 32 + 6, y + 4 + 14);

	            // // (Optional dev preview)
	            // setInvItem(row + 0, 0, 1, 1);
	        }
	        setBounds(SHOP_SCROLL, LEFT_X, LEFT_Y+11, child++, w);

	        // --- RIGHT PANEL (details + BUY)
	        final int PANEL = SHOP_ID + 400;
	        Widget panel = addInterface(PANEL);
	        // title, bigIcon, cost, bought, desc1, desc2, hot, buyBtn, buyHover, buyCaption = 10
	        panel.totalChildren(10);

	        addText(PANEL + 1, "Select an item", tda, 1, 0xFF981F, true, true);
	        panel.child(0, PANEL + 1, RIGHT_W / 2, 6);

	        addToItemGroup(PANEL + 2, 1, 1, 0, 0, false);
	        panel.child(1, PANEL + 2, (RIGHT_W - 32) / 2, 26);
	        makeClickable(PANEL + 2, "Select");

	        addText(PANEL + 3, "Cost: 0 SP", tda, 0, 0xFFFF00, true, true);
	        panel.child(2, PANEL + 3, RIGHT_W / 2, 26 + 36 + 8);

	        addText(PANEL + 4, "Bought this cycle: 0", tda, 0, 0xAAAAAA, true, true);
	        panel.child(3, PANEL + 4, RIGHT_W / 2, 26 + 36 + 8 + 14);

	        addText(PANEL + 5, "", tda, 0, 0xFFFFFF, true, true); // desc line 1
	        panel.child(4, PANEL + 5, RIGHT_W / 2, 26 + 36 + 8 + 28);

	        addText(PANEL + 6, "", tda, 0, 0xFFFFFF, true, true); // desc line 2
	        panel.child(5, PANEL + 6, RIGHT_W / 2, 26 + 36 + 8 + 42);

	        addText(PANEL + 7, "", tda, 0, 0x00FF00, true, true); // HOT BUY -10%
	        panel.child(6, PANEL + 7, RIGHT_W / 2, 26 + 36 + 8 + 56);

	        addHoverButtonWSpriteLoader(PANEL + 8, SPR_BUY, 55, 32, "Buy x1", -1, PANEL + 9, 1);
	        addHoveredImageWSpriteLoader(PANEL + 9, SPR_BUY, 55, 32, PANEL + 10);
	        addText(PANEL + 11, "Buy x1", tda, 0, 0xFFFFFF, true, true);

	        int btnX = (RIGHT_W - 55) / 2, btnY = RIGHT_H - 40;
	        panel.child(7, PANEL + 8,  btnX, btnY-15);
	        panel.child(8, PANEL + 9,  btnX, btnY-15);
	        panel.child(9, PANEL + 11, btnX + 27, btnY + 10-15);

	        // // (Optional dev preview)
	        // setInvItem(PANEL + 2, 0, 1, 1);

	        setBounds(PANEL, RIGHT_X, RIGHT_Y, child++, w);
	    }

	    // =========================
	    // Helpers (interface-only selection + optional test seeding)
	    // =========================

	    // Make an item-group widget behave like a clickable interface button.
	    // (No inventory actions; left-click sends the normal button opcode.)
	    private static void makeClickable(int childId, String tooltip) {
	        try {
	            Widget r = Widget.widgets[childId];
	            if (r == null) return;
	            r.atActionType = 1;     // treat as a button click
	            r.tooltip = (tooltip == null ? "Select" : tooltip);
	            // keep actions[] null so there are NO inventory actions/right-click entries
	            r.isInventoryInterface = false;
	            r.usableItemInterface  = false;
	            r.replaceItems         = false;
	        } catch (Throwable ignored) {}
	    }

	    // Optional: seed an item so you can see it on the interface while testing.
	    private static void setInvItem(int childId, int slot, int itemId, int amount) {
	        try {
	            Widget r = Widget.widgets[childId];
	            if (r == null || r.inv == null) return;
	            // Your client may use invStackSizes instead of stacks; adjust if needed:
	            if (r.stacks != null) {
	                r.inv[slot]   = itemId;
	                r.stacks[slot]= Math.max(1, amount);
	            } else if (r.invStackSizes != null) {
	                r.inv[slot]   = itemId;
	                r.invStackSizes[slot]= Math.max(1, amount);
	            }
	        } catch (Throwable ignored) {}
	    }

	    // === shims to your existing helpers (as you already use them) ===
	    private static Widget addInterface(int id) { return Widget.addInterface(id); }
	    private static void addSpriteLoader(int id, int sprite) { Widget.addSpriteLoader(id, sprite); }
	    private static void addText(int id, String text, TextDrawingArea[] tda, int size, int color, boolean centered, boolean shadow) {
	        Widget.addText(id, text, tda, size, color, centered, shadow);
	    }
	    private static void addHoverButtonWSpriteLoader(int id, int sprite, int w, int h, String tooltip, int contentType, int hoverId, int actionType) {
	        Widget.addHoverButtonWSpriteLoader(id, sprite, w, h, tooltip, contentType, hoverId, actionType);
	    }
	    private static void addHoveredImageWSpriteLoader(int id, int sprite, int w, int h, int dummyId) {
	        Widget.addHoveredImageWSpriteLoader(id, sprite, w, h, dummyId);
	    }
	    private static void addToItemGroup(int id, int w, int h, int xPad, int yPad, boolean dropDown) {
	        // keep your simplest overload to avoid null-array NPEs
	        Widget.addToItemGroup(id, w, h, xPad, yPad, dropDown, null, null, null);
	    }
	    private static void setBounds(int id, int x, int y, int index, Widget parent) { parent.child(index, id, x, y); }
	}

	        // Minimal, null-safe signature used here:
	        static void addToItemGroup(int id, int w, int h, int xPad, int yPad, boolean dropDown) {
	            // Call your simplest overload to avoid NPE on null arrays
	            Widget.addToItemGroup(id, w, h, xPad, yPad, dropDown, null, null, null);
	        }
	    // ====== Small helper to create centered text over a button ======
	    private static void addCenteredButtonText(int buttonId, String text, TextDrawingArea[] tda) {
	        addText(buttonId + 1000, text, tda, 0, 0xFFFFFF, true, true);
	        // setBounds is done by the caller right after placing the button
	    }

	 

	public static void BossEventInterfaceTracker(TextDrawingArea[] tda) {
		Widget tab = Widget.addInterface(37400);
	  //  Widget.addSprite(37401, 1083);
	    addSpriteLoader(37401, 6625); // background image
	    Widget.addText(37402, "The Monster Hunt Race", tda, 2, ColorConstant.GOLD, false, true);
	    Widget.addText(37403, "", tda, 1, ColorConstant.GOLD, false, true);
	    Widget.addText(37404, "", tda, 0, ColorConstant.ORANGE, false, true);

	    Widget.addText(37405, "Rewards", tda, 1, ColorConstant.GOLD, false, true);
	    Widget.addText(37406, "Rare Drop Scroll", tda, 0, ColorConstant.ORANGE, false, true);

	    Widget.addText(37407, "Monster Target", tda, 2, ColorConstant.GOLD, false, true);
	    Widget.addText(37408, "NPC Information", tda, 1, ColorConstant.GOLD, false, true);

	    Widget.addText(37409, "- N/A", tda, 0, ColorConstant.ORANGE, false, true);
	    Widget.addText(37410, "- Combat Lvl: N/A", tda, 0, ColorConstant.ORANGE, false, true);
	    Widget.addText(37411, "- Health: N/A", tda, 0, ColorConstant.ORANGE, false, true);
	    Widget.addText(37412, "- Max Hit: N/A", tda, 0, ColorConstant.ORANGE, false, true);
	    Widget.addText(37413, "- Weakness: Melee, Stab", tda, 0, ColorConstant.ORANGE, false, true);
	    Widget.addText(37415, "- Task Amount: N/A", tda, 0, ColorConstant.ORANGE, false, true);

	    // Ensure your RSInterface has this method or replace it with modelViewer
	 //   Widget.drawNpcOnInterface(37416, 1691, 500);
        Interface.addNPC(37416, 37416, 1691, 500, false);

	    Widget.addText(37417, "", tda, 0, ColorConstant.ORANGE, false, true);
	   // Widget.itemGroup(37418, 1, 1, 1, 1);
		addToItemGroup(37418, 1, 1, 1, 1, true, new String[] { "Select", null, null, null, null }); 

	    Widget.addText(37420, "Note: First three to\\nComplete Task wins", tda, 0, ColorConstant.CYAN, false, true);
       // addHoverButton(37421, "Teleport", 6001, 72, 32, "Teleport", -1, 37422, 1);
        addHoverButtonWSpriteLoader(37421, 6001, 72, 32, "Teleport", -1, 37422, 1);
      
	    //Widget.addHoverButton(37421, 1265, 88, 36, "Teleport", -1, 37422, 1);
	//    Widget.addHoveredButton(37422, 1266, 88, 36, 37423);
        addHoveredImageWSpriteLoader(37422, 6002, 72, 32, 37423);
     //  addHoveredSpriteLoaderButton(37422, 6002, 72, 37423, 727);

	    Widget.addText(37424, "Teleport", tda, 2, ColorConstant.GOLD, false, true);
	    Widget.addText(37425, "- Amount Left: N/A", tda, 0, ColorConstant.ORANGE, false, true);
        addHoverButtonWSpriteLoader(37426, 1068, 21, 21, "close", -1, 37427, 1);

       // addHoverButton(37426, "Teleport", 6001, 72, 32, "Teleport", -1, 37427, 1);

       // addHoveredSpriteLoaderButton(37427, 6002, 72, 37428, 727);
        addHoveredImageWSpriteLoader(37427, 1069, 21, 21, 37428);

	   // Widget.addHoveredButton(37427, 1239, 16, 16, 37428);

	    Widget.setChildren(24, tab);
	    tab.child(0, 37401, 52, 20);
	    tab.child(1, 37402, 178-15, 37-5);
	    tab.child(2, 37403, 130, 217);
	    tab.child(3, 37404, 117, 233);
	    tab.child(4, 37405, 337, 217);
	    tab.child(5, 37406, 324, 233);

	    tab.child(6, 37407, 103, 65+10);
	    tab.child(7, 37408, 282, 65);
	    tab.child(8, 37416, 95-25, 92);

	    tab.child(9, 37409, 260+20, 82);
	    tab.child(10, 37410, 260+20, 97);
	    tab.child(11, 37411, 260+20, 112);
	    tab.child(12, 37412, 260+20, 127);
	    tab.child(13, 37413, 260+20, 142);
	    tab.child(14, 37415, 260+20, 157);
	    tab.child(15, 37417, 260+20, 177);
	    tab.child(16, 37418, 255+20+60, 256);
	    tab.child(17, 37420, 260+20, 187);

	    tab.child(18, 37421, 209-25-60, 256);
	    tab.child(19, 37422, 209-25-60, 256);
	    tab.child(20, 37424, 227-30-60, 267);
	    tab.child(21, 37425, 260+20, 172);

	    tab.child(22, 37426, 409, 37-10);
	    tab.child(23, 37427, 409, 37-10);
	}

	public static void skillPrestigeInterface(TextDrawingArea[] fonts) {
	    final int STARTING_POINT = 22000;
	    Widget main = addInterface(STARTING_POINT);

	    addSpriteLoader(STARTING_POINT + 1, 1430); // background image
	    main.totalChildren(27); // 1 background, 1 title, 2 close, 24 skill lines
	    main.child(0, STARTING_POINT + 1, 10, 10); // background

	    // Title text
	    addTextComponent(STARTING_POINT + 2, "Select a skill to prestige", fonts, 2, 0xFF981F, true, true, 0, 0);
	    main.child(1, STARTING_POINT + 2, 254, 20);

	    // Close button
	    addHoverableSprite(STARTING_POINT + 3, 1071, 1072, true, "Close");
	    main.child(2, STARTING_POINT + 3, 465-68, 18); // standard top-right corner
	    addTextComponent(STARTING_POINT + 4, "Close", fonts, 1, ColorConstants.WHITE, false, true, 0, 0);
	    main.child(3, STARTING_POINT + 4, 443-18, 20);

	    String[] skills = {
	        "<img=65> Attack", "<img=67> Defence", "<img=66> Strength", "<img=40> Constitution", "<img=81> Ranged", "<img=142> Prayer", "<img=74> Magic",
	        "<img=76> Cooking", "<img=78> Woodcutting", "<img=146> Fletching", "<img=144> Fishing", "<img=77> Firemaking", "<img=136> Crafting",
	        "<img=145> Smithing", "<img=143> Mining", "<img=135> Herblore", "<img=148> Agility", "<img=149> Thieving", "<img=80> Slayer", "<img=75> Farming",
	        "<img=101> Runecrafting", "<img=111> Zoning", "<img=71> Hunter"
	    };

	    int skillChildOffset = 4;
	    int xLeft = 20+20;
	    int xRight = 280-10;
	    int yStart = 55;
	    int colBreak = skills.length / 2 + 1;

	    for (int i = 0; i < skills.length; i++) {
	        int id = STARTING_POINT + 5 + i;
	        int x = i < colBreak ? xLeft : xRight;
	        int y = yStart + (i < colBreak ? i : i - colBreak) * 17;

	        Interface.addClickableText(id, skills[i] + ": Rank", "Click to prestige " + skills[i], fonts, 1, 0xFF9900, false, true, 200, 13);
	        main.child(skillChildOffset + i, id, x, y+5);
	    }
	}


    public static void addWheel(int id, int width, int height, int strokeWidth, int color,
                                int alpha, int closure, boolean fill, int segments, int spriteId) {
        Widget widget = addInterface(id);
        widget.wheel = new WheelOfFortune(width,
                height,
                strokeWidth,
                color,
                alpha,
                closure,
                fill,
                segments,
                Client.getSprite(spriteId));
        widget.type = 150;
    }
    public static void upgradeInterface(TextDrawingArea[] tda) {
    	Widget tab = addInterface(62200);
    	addSpriteLoader(62201, 1341);
    	Widget.addText(62211, "", tda, 1, 0xFFA500);

    	addButtonWSpriteLoader(62202, 1340, "Upgrade Items", 241, 30);
    	addButtonWSpriteLoader(62241, 2610, "Select 0", 80, 42);
    	addButtonWSpriteLoader(62235, 2610, "Select 1", 80, 42);
    	addButtonWSpriteLoader(62236, 2610, "Select 2", 80, 42);
    	addButtonWSpriteLoader(62240, 2610, "Select 3", 80, 42);
    	addButtonWSpriteLoader(62243, 2610, "Select 4", 80, 42);
    	addButtonWSpriteLoader(62244, 2610, "Select 5", 80, 42);

    	Widget.addText(62204, "", tda, 2, 0xFFA500);
    	Widget.addText(62205, "select the item you want to upgrade", tda, 1, 0xFFA500);
    	Widget.addText(62206, "UPGRADE ITEM", tda, 2, 0xFFA500);
    	Widget.addText(62203, "", tda, 2, 0xFFA500);
    	Widget.addText(62231, "", tda, 1, ColorConstants.WHITE);
    	Widget.addText(62234, "success rate: ", tda, 1, ColorConstants.WHITE);
    	Widget.addText(62232, "You will be upgrading into this item", tda, 0, 0xe6e5e6);
    	Widget.addText(62233, "<img=8>@whi@PLEASE READ: @or1@If you fail to upgrade you will @pr3@LOSE@or1@ all the items", tda, 0, 0xe6e5e6);
    	Widget.addText(62242, "Weapon", tda, 2, ColorConstants.BRIGHTER_ORANGE);
    	Widget.addText(62237, "Armour", tda, 2, ColorConstants.BRIGHTER_ORANGE);
    	Widget.addText(62238, "Jewelry", tda, 2, ColorConstants.BRIGHTER_ORANGE);
    	Widget.addText(62239, "Tokkul", tda, 2, ColorConstants.BRIGHTER_ORANGE);
    	Widget.addText(62245, "Relic+", tda, 2, ColorConstants.BRIGHTER_ORANGE);
    	Widget.addText(62246, "Extra", tda, 2, ColorConstants.BRIGHTER_ORANGE);

    	addToItemGroup(62209, 4, 10, 17, 4, true, new String[] { "Select", null, null, null, null });
    	addToItemGroup(62210, 3, 10, 17, 3, true, new String[] { "Select", null, null, null, null });

    	addToItemGroup(62212, 1, 1, 0, 0, false, null); // Required item 1
    	addToItemGroup(62213, 1, 1, 0, 0, false, null); // Required item 2
    	addToItemGroup(62214, 1, 1, 0, 0, false, null); // Required item 3

    	// Keep this as the real result-item holder (server sends the actual item here)
   	addItemOnInterface(62215, 62200, new String[] { null, null, null, null, null }); // real result holder
    	addManualItemDisplay(62216, 62215, 50, 50); // custom visual display

    	

    	addButtonWSpriteLoader(62230, 1457, "Close", 16, 16);

    	tab.totalChildren(31);
    	tab.child(0, 62201, 10, 10);
    	tab.child(1, 62202, 319, 221);
    	tab.child(2, 62203, 345, 138);
    	tab.child(3, 62204, 195, 15);
    	tab.child(4, 62205, 57, 80);
    	tab.child(5, 62206, 348, 228);
    	tab.child(6, 62208, 25, 104);
    	tab.child(7, 62210, 378, 126);
    	tab.child(8, 62211, 199, 286);
    	tab.child(9, 62230, 492, 10);
    	tab.child(10, 62231, 330, 178);
    	tab.child(11, 62232, 70, 93);
    	tab.child(12, 62233, 120, 296);
    	tab.child(13, 62234, 330, 260);

    	tab.child(14, 62241, 17, 32);
    	tab.child(15, 62235, 98, 32);
    	tab.child(16, 62236, 179, 32);
    	tab.child(17, 62240, 260, 32);
    	tab.child(18, 62243, 341, 32);
    	tab.child(19, 62244, 422, 32);

    	tab.child(20, 62242, 31, 43);
    	tab.child(21, 62237, 112, 43);
    	tab.child(22, 62238, 189, 43);
    	tab.child(23, 62239, 280, 43);
    	tab.child(24, 62245, 358, 43);
    	tab.child(25, 62246, 442, 43);

    	tab.child(26, 62212, 330, 93);   // Req item 1
    	tab.child(27, 62213, 385, 93);   // Req item 2
    	tab.child(28, 62214, 436, 93);   // Req item 3
    	tab.child(29, 62215, 382, 162);  // Hidden/default result holder
    	tab.child(30, 62216, 373, 153);  // Custom 50x50 drawn result item

    	Widget scrollInterface = addTabInterface(62208);
    	scrollInterface.parentID = 62200;
    	scrollInterface.width = 225;
    	scrollInterface.height = 172;
    	scrollInterface.scrollMax = 1000;
    	scrollInterface.totalChildren(1);
    	scrollInterface.child(0, 62209, 30, 10);
    }
    public static void addManualItemDisplay(int id, int sourceWidgetId, int width, int height) {
        Widget rsi = addInterface(id);
        rsi.type = 0;
        rsi.width = width;
        rsi.height = height;
        rsi.drawItemManually = true;
        rsi.manualItemSource = sourceWidgetId;
        rsi.manualDrawWidth = width;
        rsi.manualDrawHeight = height;
    }
    private static void PlayersOnlineRetro(TextDrawingArea[] font) {
        final int STARTING_POINT = 21250;
        Widget main = addInterface(STARTING_POINT);
        addTextComponent(STARTING_POINT + 1,
                "Players Online",
                fonts,
                3,
                ColorConstants.SNOW_WHITE,
                true,
                true,
                0,
                0);
        addTextComponent(STARTING_POINT + 2,
                "",
                fonts,
                3,
                ColorConstants.SNOW_WHITE,
                true,
                true,
                0,
                0);
        main.totalChildren(2);
        main.child(0, STARTING_POINT + 1, 230, 2);
        main.child(1, STARTING_POINT + 2, 230, 25);
    }

    public WheelOfFortune wheel;

    private static void wheelOfFortune(TextDrawingArea[] font) {
        final int STARTING_POINT = 21350;
        Widget main = addInterface(STARTING_POINT);

        addSpriteLoader(STARTING_POINT + 1, 1544); // 1184 -> 1544
        addWheel(STARTING_POINT + 2, 210, 210, 2, 0x3f372c, 255, 2, true, 10, 1545);
        main.totalChildren(13);
        main.child(0, STARTING_POINT + 1, 50, 10);
        main.child(1, STARTING_POINT + 2, 80, 65);
        addHoverableSprite(STARTING_POINT + 3, 1396, 1397, true, "Pull cracker");
        main.child(2, STARTING_POINT + 3, 170+100+50, 283-150);
        addTextComponent(STARTING_POINT + 4,
                "SPIN WHEEL",
                fonts,
                2,
                ColorConstants.YELLOW,
                false,
                true,
                0,
                0);
        main.child(3, STARTING_POINT + 4, 178+100+50, 293-150);

        Interface.addNPC(STARTING_POINT + 5, STARTING_POINT + 5, 31863, 2400, false);
        main.child(4, STARTING_POINT + 5, 335 - 10, 180);
        Interface.addNPC(STARTING_POINT + 6, STARTING_POINT + 6, 35792, 2400, false);

        //  addSpriteLoader(STARTING_POINT + 6, 1546);
        main.child(5, STARTING_POINT + 6, 301 - 50, 180);
        addSpriteLoader(STARTING_POINT + 7, 1550);
        main.child(6, STARTING_POINT + 7, 282, 62);
        addTextComponent(STARTING_POINT + 8,
                "Pull wheel",
                fonts,
                0,
                ColorConstants.YELLOW,
                false,
                true,
                0,
                0);
        main.child(7, STARTING_POINT + 8, 291, 72);
        addTextComponent(STARTING_POINT + 9,
                "for a new item!",
                fonts,
                0,
                ColorConstants.YELLOW,
                false,
                true,
                0,
                0);
        main.child(8, STARTING_POINT + 9, 296, 84);
        addCloseButton(STARTING_POINT + 10);
        main.child(9, STARTING_POINT + 10, 441, 19);

        addTextComponent(STARTING_POINT + 11,
                "@mon@Maxscape Mystery spinner",
                fonts,
                2,
                ColorConstants.YELLOW,
                true,
                true,
                0,
                0);
        main.child(10, STARTING_POINT + 11, 268, 19);
        addTransparentLayer(STARTING_POINT + 12, 0, 120);
        main.child(11, STARTING_POINT + 12, 50, 10);
        main.child(12, STARTING_POINT + 20, 173, 48);

        Widget rewardInterface = addInterface(STARTING_POINT + 20);
        rewardInterface.setVisible(false);
        rewardInterface.totalChildren(7);
        addSpriteLoader(STARTING_POINT + 21, 1549);
        rewardInterface.child(0, STARTING_POINT + 21, 0, 0);
        addCloseButton(STARTING_POINT + 22);
        rewardInterface.child(1, STARTING_POINT + 22, 164, 9);
        addTextComponent(STARTING_POINT + 23,
                "Reward",
                fonts,
                2,
                ColorConstants.RS_ORANGE,
                true,
                true,
                0,
                0);
        rewardInterface.child(2, STARTING_POINT + 23, 94, 10);
        addTextComponent(STARTING_POINT + 24,
                "You've won:",
                fonts,
                2,
                ColorConstants.RS_ORANGE,
                false,
                true,
                0,
                0);
        rewardInterface.child(3, STARTING_POINT + 24, 57, 43);
        addHoverableSprite(STARTING_POINT + 25, 1396, 1397, true, "Pull Again!");
        rewardInterface.child(4, STARTING_POINT + 25, 51, 198);
        addTextComponent(STARTING_POINT + 26,
                "SPIN AGAIN",
                fonts,
                0,
                ColorConstants.RS_ORANGE,
                false,
                true,
                0,
                0);
        rewardInterface.child(5, STARTING_POINT + 26, 69, 205);

        addModel(STARTING_POINT + 27, 75, 50, 4447, 800, 3500);
        rewardInterface.child(6, STARTING_POINT + 27, 63, 105);


    }

    public static void addModel(int interfaceId, int width, int height, int itemId, int zoom, int contentType) {
        Widget rsi = addInterface(interfaceId);
        rsi.type = 6;
        rsi.mediaType = Widget.DRAW_ITEM_MODEL;
        ItemDefinition def = ItemDefinition.forID(itemId);
        rsi.mediaID = itemId;
        rsi.modelZoom = zoom;
        rsi.modelRotation1 = def.spritePitch;
        rsi.modelRotation2 = def.spriteYaw;
        rsi.width = width;
        rsi.height = height;
        rsi.contentType = contentType;
    }

    public static void addTransparentLayer(int id, int layerColor, int layerTransparency) {
        Widget transparentLayer = addInterface(id);
        transparentLayer.layerColor = layerColor;
        transparentLayer.layerTransparency = layerTransparency;
        transparentLayer.type = 130;
        transparentLayer.setVisible(false);
    }

    public static void addTransparentLayer(int id, int layerColor, int layerTransparency, int width, int height) {
        Widget transparentLayer = addInterface(id);
        transparentLayer.layerColor = layerColor;
        transparentLayer.layerTransparency = layerTransparency;
        transparentLayer.type = 130;
        transparentLayer.width = width;
        transparentLayer.height = height;
    }

    public int layerColor = -1;
    public int layerTransparency = -1;

    private boolean visible = true;

    public boolean isVisible() {
        return visible;
    }

    public void setVisible(boolean visible) {
        this.visible = visible;
    }

    public boolean hideActionsWhenHidden;

    private InterfaceMenuItem defaultMenuItem;
    private InterfaceMenuItem menuItem;

    private boolean menuVisible;

    private static final MRUNodes modelCache = new MRUNodes(30);

    private static final int CLOSE_BUTTON = 141, CLOSE_BUTTON_HOVER = 142;

    private static final int DRAW_REGULAR_MODEL = 1, DRAW_NPC_MODEL = 2, DRAW_PLAYER_MODEL = 3, DRAW_ITEM_MODEL = 4;

    private static final int START_POINT = 26000;
	

    public static boolean loadedCustom = false;

    public static StreamLoader cacheArchive;

    public static StreamLoader cacheArchive2;

    public static Widget widgets[];

    public static TextDrawingArea[] fonts;

    private static MRUNodes spriteCache;

    private static void boxSpinner() {
        final int STARTING_POINT = 30735;
        Widget main = addInterface(STARTING_POINT); // i forgot main sprite sec
        Widget.addTransparentSpriteWSpriteLoader(STARTING_POINT + 1, 1430, 250);
        //	addSpriteLoader(STARTING_POINT + 1, 1267);
        addText(STARTING_POINT + 2,
                "Common Rewards",
                fonts,
                0,
                ColorConstant.RS_YELLOW,
                true,
                true);
        addText(STARTING_POINT + 3,
                "Uncommon Rewards",
                fonts,
                0,
                ColorConstant.RS_YELLOW,
                true,
                true);
        addText(STARTING_POINT + 4, "Rare Rewards", fonts, 0, ColorConstant.RS_YELLOW, true, true);
        Interface.addClickableText(STARTING_POINT + 9,
                "Close",
                "close",
                fonts,
                0,
                0xFE972F,
                true,
                true,
                50,
                10);
        addText(STARTING_POINT + 14,
                "Mystery box Interface",
                fonts,
                2,
                ColorConstant.RS_YELLOW,
                true,
                true);
        main.totalChildren(13); // what id is it
        main.child(0, STARTING_POINT + 1, 10, 10);
        main.child(1, STARTING_POINT + 20, 5, 151);
        main.child(2, STARTING_POINT + 30, 162, 151);
        main.child(3, STARTING_POINT + 40, 322, 151);
        main.child(4, STARTING_POINT + 2, 90, 132);
        main.child(5, STARTING_POINT + 3, 250, 132);
        main.child(6, STARTING_POINT + 4, 410, 132);

        main.child(7, STARTING_POINT + 14, 263, 19);
        main.child(8, STARTING_POINT + 60, 17, 0);
        addHoverableSprite(STARTING_POINT + 10, 810, 811, true, "Spin");
        main.child(9, STARTING_POINT + 10, 211, 97);
        addTextComponent(STARTING_POINT + 11,
                "Spin",
                fonts,
                2,
                ColorConstants.RS_ORANGE,
                false,
                true,
                0,
                0);
        main.child(10, STARTING_POINT + 11, 242, 100);
        addSpriteLoader(STARTING_POINT + 12, 1262);
        main.child(11, STARTING_POINT + 12, 259, 49);
        main.child(12, STARTING_POINT + 9, 450, 20);
        Widget boxes = addInterface(STARTING_POINT + 60);
        boxes.width = 474;
        boxes.totalChildren(22);

        addSpriteLoader(STARTING_POINT + 61, 1263);
        boxes.child(0, STARTING_POINT + 61, 0, 47);

        int x = 0;
        for (int i = 0; i < 20; i++) {
            addSpriteLoader(STARTING_POINT + 62 + i, 1264);
            boxes.child(1 + i, STARTING_POINT + 62 + i, x, 49);
            x += 2880;
        }

        addToItemGroup(STARTING_POINT + 90, 64 * 20, 1, 13, 0, false, null, null, null);
        boxes.child(21, STARTING_POINT + 90, 7, 55);

        Widget commonScroll = addInterface(STARTING_POINT + 20);
        commonScroll.width = 150;
        commonScroll.height = 144-20;
        commonScroll.scrollMax = 500;
        addToItemGroup(STARTING_POINT + 21, 3, 100, 16, 4, false, null, null, null);
        commonScroll.totalChildren(1);
        commonScroll.child(0, STARTING_POINT + 21, 18, 3);
        Widget mediumScroll = addInterface(STARTING_POINT + 30);
        mediumScroll.width = 150;
        mediumScroll.height = 144-20;
        mediumScroll.scrollMax = 500;
        mediumScroll.totalChildren(1);
        mediumScroll.child(0, STARTING_POINT + 31, 18, 3);
        addToItemGroup(STARTING_POINT + 31, 3, 50, 16, 4, false, null, null, null);
        Widget rareScroll = addInterface(STARTING_POINT + 40);
        rareScroll.width = 150;
        rareScroll.height = 144-20;
        rareScroll.scrollMax = 500;
        rareScroll.totalChildren(1);
        rareScroll.child(0, STARTING_POINT + 41, 18, 3);
        addToItemGroup(STARTING_POINT + 41, 3, 50, 16, 4, false, null, null, null);
    }

    public static Widget addHoverableSprite(int id, int mainSprite, int hoverSprite, boolean clickable,
                                            String tooltip) {
        Widget tab = widgets[id] = new Widget();
        tab.id = id;
        tab.parentID = id;
        tab.type = 111;
        tab.atActionType = clickable ? 1 : 0;
        tab.contentType = 0;
        tab.opacity = (byte) 0;
        tab.hoverable = true;
        tab.disabledSprite = Client.getSprite(mainSprite);
        tab.enabledSprite = Client.getSprite(hoverSprite);
        tab.width = tab.disabledSprite.myWidth;
        tab.height = tab.disabledSprite.myHeight;
        tab.tooltip = tooltip;
        return tab;
    }

    public boolean hoverable;
    public boolean selected;

    public final Sprite[] savedSprite = new Sprite[10];

    public long lastModifiableXRender;

    public boolean shiftInvLeft;

    public int invWhiteSpaceSeperatorCutoff;

    public Sprite invItemSprite;

    public Sprite invNoItemSprite;

    public Sprite invClearWhiteSpaceSeperator;

    public int invStartIndex;

    public boolean invClearWhiteSpace;

    public boolean itemSearch;

    public boolean hideInvStackSizes;

    public boolean inputField;

    public String defaultInputFieldString;

    public boolean inputFieldInteractsWithServer;

    public int inputFieldStringX;

    public int inputFieldStringY;

    public int defaultX;

    public int defaultY;

    public boolean rotateNPC;

    public int npcAnimation;

    public Npc npcDisplay;

    public int imageTrans;

    public int disabledSpriteId, enabledSpriteId;

    public boolean drawsTransparent;

    public boolean hideExamine;

    public Sprite disabledSprite;

    public byte transparancy;

    public int anInt208;

    public Sprite sprites[];

    public int anIntArray212[];

    public int contentType;

    public int spritesX[];

    public int anInt216;

    public int atActionType;

    public String spellName;

    public int anInt219;

    public int width;

    public int hoverType;

    public int itemSpriteId1;

    public int itemSpriteId2;

    public int itemSpriteZoom1;

    public int itemSpriteZoom2;

    public int itemSpriteIndex;

    public String tooltip;

    public String selectedActionName;

    public boolean centerText;

    public int scrollPosition;

    public String actions[];

    public int valueIndexArray[][];

    public boolean aBoolean227;

    public String aString228;

    public int invSpritePadX;

    public int textColor;

    public int mediaType;

    public int mediaID;
    public boolean osrsMedia;

    public boolean replaceItems;

    public int parentID;

    public int spellUsableOn;

    public int anInt239;

    public int children[];

    public int childX[];

    public boolean usableItemInterface;

    public TextDrawingArea textDrawingAreas;

    public int invSpritePadY;

    public int anIntArray245[];

    public int anInt246;

    public int spritesY[];

    public String message;

    public boolean isInventoryInterface;

    public int id;

    public int invDefaultScrollMax;

    public boolean invDynamicScrollbar;

    public int stacks[];

    public int inv[];

    public int[] itemOpacity;

    public int opacity;

    public int customOpacity = 0;

    public int anInt257;

    public int anInt258;

    public boolean aBoolean259;

    public Sprite enabledSprite;

    public int scrollMax;

    public int type;

    public int xOffset;

    public int yOffset;

    public boolean isMouseoverTriggered;

    public boolean hidden;

    public int height;

    public boolean textShadow;

    public int modelZoom;

    public int modelRotation1;

    public int modelRotation2;

    public int childY[];

    public boolean inventoryHover;

    public boolean greyScale;

    public boolean clickingChangesConfig = true;

    public String popupString;

    public boolean advancedSprite = false;

    public String hoverText;

    public boolean drawInfinity;

    private int secondaryMediaType;

    private int secondaryMedia;

    private int fillColor;

    public int invStackSizes[];
	private int color;

    public Widget() {
        enabledSpriteId = disabledSpriteId = -1;
    }

    public Widget(int id) {
        this();

        this.id = id;
        this.parentID = id;

        if (id >= 0) {
            widgets[id] = this;
        }
    }

    public static Widget get(int i) {
        return widgets[i];
    }

    public static Widget replaceInterface(int id) {
        Widget rsi = widgets[id] = new Widget();
        rsi.id = id;
        rsi.parentID = id;
        rsi.width = 512;
        rsi.height = 334;
        return rsi;
    }

    public static void addSprite(int id, Sprite sprite, int width, int height) {
        Widget tab = addInterface(id);
        tab.id = id;
        tab.parentID = id;
        tab.type = 5;
        tab.atActionType = 0;
        tab.contentType = 0;
        tab.opacity = (byte) 0;
        tab.hoverType = 52;
        tab.enabledSprite = sprite;
        tab.disabledSprite = sprite;
        tab.width = width;
        tab.height = height;
    }

    public static void setHideActionsWhenHidden(int parentId, boolean hideActionsWhenHidden) {
        widgets[parentId].hideActionsWhenHidden = true;
    }

    /**
     * This function creates a new drop down menu. It should be noted that use of
     * this occupies additional space in the underlying {@link Widget#widgets}
     * array. The total space occupied is equal to the following;
     *
     * <pre>
     *     total children = 1 + menuItems.length
     * </pre>
     */
    public static void addDropMenu(int id, int width, int height, int color, TextDrawingArea tda,
                                   InterfaceMenuItem... menuItems) {
        Widget component = addInterface(id);
        setChildren(1 + menuItems.length, component);
        setBounds(id + 1, 0, 0, 0, component);
        for (int i = 0; i < menuItems.length; i++) {
            setBounds(id + 2 + i, 0, -1 + height + (i * height), 1 + i, component);
        }

        Widget menu = addInterface(id + 1);
        menu.parentID = id;
        menu.type = 12;
        menu.opacity = Byte.MAX_VALUE;
        menu.atActionType = 9;
        menu.width = width;
        menu.height = height;
        menu.tooltip = "Open";
        menu.textColor = color;
        menu.textDrawingAreas = tda;
        menu.message = menuItems[0].getText();
        menu.defaultMenuItem = menuItems[0];

        for (int i = 0; i < menuItems.length; i++) {
            Widget menuItem = addInterface(id + 2 + i);
            menuItem.type = 13;
            menuItem.parentID = id + 1;
            menuItem.width = width;
            menuItem.height = height;
            menuItem.opacity = 255;
            menuItem.atActionType = 10;
            menuItem.hoverType = id + 1;
            menuItem.textColor = color;
            Sprite sprite = menuItems[i].getSprite();

            if (sprite != null) {
                if (menuItems[i].getSprite().myHeight > menuItem.height - 2) {
                    sprite = menuItems[i].getSprite().scale(width, height);
                }
                menuItem.enabledSprite = sprite;
            }
            menuItem.menuItem = menuItems[i];
            menuItem.textDrawingAreas = tda;
        }
    }

    public static Sprite unpackCacheSprite(StreamLoader streamLoader, String s, int i) {
        Sprite sprite = new Sprite(streamLoader, s, i);
        sprite.setTransparency(255, 0, 255);
        return sprite;
    }

    public static void opacityInterface() {
        Widget rsi = addTabInterface(35555);
        setChildren(1, rsi);
        addRectangle(35556, 128, 0x000000, true, 30, 34);
        setBounds(35556, 0, 0, 0, rsi);
    }

    public static void godWars(TextDrawingArea[] tda) {
        Widget rsinterface = addTabInterface(16210);
        addText(16211, " Your killcount", tda, 0, 0xff9040, true, true);
        addText(16212, "Armadyl kills", tda, 0, 0xff9040, true, true);
        addText(16213, "Bandos kills", tda, 0, 0xff9040, true, true);
        addText(16214, "     Saradomin kills", tda, 0, 0xff9040, true, true);
        addText(16215, "  Zamorak kills", tda, 0, 0xff9040, true, true);
        addText(16220, "Zaros kills", tda, 0, 0xff9040, true, true);
        addText(16216, "0", tda, 0, 0x66FFFF, true, true);// armadyl
        addText(16217, "0", tda, 0, 0x66FFFF, true, true);// bandos
        addText(16218, "0", tda, 0, 0x66FFFF, true, true);// saradomin
        addText(16219, "0", tda, 0, 0x66FFFF, true, true);// zamorak
        addText(16221, "0", tda, 0, 0x66FFFF, true, true);// zaros
        rsinterface.scrollMax = 0;
        rsinterface.children = new int[9];
        rsinterface.childX = new int[9];
        rsinterface.childY = new int[9];
        rsinterface.children[0] = 16211;
        rsinterface.childX[0] = -52 + 375 + 30;
        rsinterface.childY[0] = 12;
        rsinterface.children[1] = 16212;
        rsinterface.childX[1] = -52 + 375 + 30;
        rsinterface.childY[1] = 30;
        rsinterface.children[2] = 16213;
        rsinterface.childX[2] = -52 + 375 + 30;
        rsinterface.childY[2] = 44;
        rsinterface.children[3] = 16214;
        rsinterface.childX[3] = -52 + 375 + 30;
        rsinterface.childY[3] = 58;
        rsinterface.children[4] = 16215;
        rsinterface.childX[4] = -52 + 375 + 30;
        rsinterface.childY[4] = 73;
        rsinterface.children[5] = 16216;
        rsinterface.childX[5] = -52 + 460 + 60;
        rsinterface.childY[5] = 31;
        rsinterface.children[6] = 16217;
        rsinterface.childX[6] = -52 + 460 + 60;
        rsinterface.childY[6] = 45;
        rsinterface.children[7] = 16218;
        rsinterface.childX[7] = -52 + 460 + 60;
        rsinterface.childY[7] = 59;
        rsinterface.children[8] = 16219;
        rsinterface.childX[8] = -52 + 460 + 60;
        rsinterface.childY[8] = 74;
    }

    public static void addHoverSpriteLoaderButton(int i, int spriteId, int width, int height, String text,
                                                  int contentType, int hoverOver, int aT) {
        Widget tab = addTabInterface(i);
        tab.id = i;
        tab.parentID = i;
        tab.type = 5;
        tab.atActionType = aT;
        tab.contentType = contentType;
        tab.opacity = 0;
        tab.hoverType = hoverOver;
        tab.disabledSprite = Client.getSprite(spriteId);
        tab.enabledSprite = Client.getSprite(spriteId);
        tab.width = width;
        tab.height = height;
        tab.tooltip = text;
    }

    public static void addHoveredImageWSpriteLoader2(int i, int spriteId, int w, int h, int imgInterface) {
        Widget tab = addTabInterface(i);
        tab.id = i;
        tab.parentID = i;
        tab.type = 0;
        tab.atActionType = 0;
        tab.contentType = 0;
        tab.opacity = 0;
        tab.hoverType = -1;
        tab.scrollMax = 0;
        // tab.interfaceShown = true;
        tab.width = w;
        tab.height = h;
        addHoverImageWSpriteLoader(imgInterface, spriteId);
        tab.totalChildren(1);
        tab.child(0, imgInterface, 0, 0);
    }

    public static void addHoveredSpriteLoaderButton(int i, int w, int h, int IMAGEID, int spriteId) {
        Widget tab = addTabInterface(i);
        tab.parentID = i;
        tab.id = i;
        tab.type = 0;
        tab.atActionType = 0;
        tab.width = w;
        tab.height = h;
        // tab.interfaceShown = true;
        tab.opacity = 0;
        tab.hoverType = -1;
        tab.scrollMax = 0;
        tab.disabledSprite = Client.getSprite(spriteId);
        tab.enabledSprite = Client.getSprite(spriteId);
        tab.totalChildren(1);
        tab.child(0, IMAGEID, 0, 0);
    }

    public static void editClan(TextDrawingArea[] tda) {
        Widget tab = addTabInterface(40172);
        addSpriteLoader(47251, 736);
        addHoverSpriteLoaderButton(47252, 726, 150, 35, "Set name", -1, 47253, 1);
        addHoveredSpriteLoaderButton(47253, 150, 35, 47254, 727);
        addHoverSpriteLoaderButton(47255, 726, 150, 35, "Anyone", -1, 47256, 1);
        addHoveredSpriteLoaderButton(47256, 150, 35, 47257, 727);

        addHoverButton(48000, "b", 1, 150, 35, "Only me", -1, 47999, 1);
        addHoverButton(48001, "b", 1, 150, 35, "General+", -1, 47999, 1);
        addHoverButton(48002, "b", 1, 150, 35, "Captain+", -1, 47999, 1);
        addHoverButton(48003, "b", 1, 150, 35, "Lieutenant+", -1, 47999, 1);
        addHoverButton(48004, "b", 1, 150, 35, "Sergeant+", -1, 47999, 1);
        addHoverButton(48005, "b", 1, 150, 35, "Corporal+", -1, 47999, 1);
        addHoverButton(48006, "b", 1, 150, 35, "Recruit+", -1, 47999, 1);
        addHoverButton(48007, "b", 1, 150, 35, "Any friends", -1, 47999, 1);

        addHoverSpriteLoaderButton(47258, 726, 150, 35, "Anyone", -1, 47259, 1);
        addHoveredSpriteLoaderButton(47259, 150, 35, 17260, 727);

        addHoverButton(48010, "b", 1, 150, 35, "Only me", -1, 47999, 1);
        addHoverButton(48011, "b", 1, 150, 35, "General+", -1, 47999, 1);
        addHoverButton(48012, "b", 1, 150, 35, "Captain+", -1, 47999, 1);
        addHoverButton(48013, "b", 1, 150, 35, "Lieutenant+", -1, 47999, 1);
        addHoverButton(48014, "b", 1, 150, 35, "Sergeant+", -1, 47999, 1);
        addHoverButton(48015, "b", 1, 150, 35, "Corporal+", -1, 47999, 1);
        addHoverButton(48016, "b", 1, 150, 35, "Recruit+", -1, 47999, 1);
        addHoverButton(48017, "b", 1, 150, 35, "Any friends", -1, 47999, 1);

        addHoverSpriteLoaderButton(47261, 726, 150, 35, "Only me", -1, 47262, 1);
        addHoveredSpriteLoaderButton(47262, 150, 35, 47263, 727);

        // addHoverButton(48020, "b", 1, 150, 35, "Only me", -1, 47999, 1);
        addHoverButton(48021, "b", 1, 150, 35, "General+", -1, 47999, 1);
        addHoverButton(48022, "b", 1, 150, 35, "Captain+", -1, 47999, 1);
        addHoverButton(48023, "b", 1, 150, 35, "Lieutenant+", -1, 47999, 1);
        addHoverButton(48024, "b", 1, 150, 35, "Sergeant+", -1, 47999, 1);
        addHoverButton(48025, "b", 1, 150, 35, "Corporal+", -1, 47999, 1);
        addHoverButton(48026, "b", 1, 150, 35, "Recruit+", -1, 47999, 1);

        addHoverSpriteLoaderButton(47267, 737, 16, 16, "Close", -1, 47268, 1);
        addHoveredSpriteLoaderButton(47268, 16, 16, 47269, 738);

        addText(47800, "Clan name:", tda, 0, 0xff981f, false, true);
        addText(47801, "Who can enter chat?", tda, 0, 0xff981f, false, true);
        addText(47812, "Who can talk in chat?", tda, 0, 0xff981f, false, true);
        addText(47813, "Who can kick from chat?", tda, 0, 0xff981f, false, true);
        addText(47814, "Name", tda, 0, 0xffffff, true, true);
        addText(47815, "Anyone", tda, 0, 0xffffff, true, true);
        addText(47816, "Anyone", tda, 0, 0xffffff, true, true);
        addText(47817, "Only me", tda, 0, 0xffffff, true, true);
        tab.totalChildren(40);
        tab.child(0, 47251, 180, 15);
        tab.child(1, 47252, 190, 47 + 20);
        tab.child(2, 47253, 190, 47 + 20);
        tab.child(3, 47267, 327, 22);
        tab.child(4, 47268, 327, 22);
        tab.child(5, 48000, 190, 87 + 25);
        tab.child(6, 48001, 190, 87 + 25);
        tab.child(7, 48002, 190, 87 + 25);
        tab.child(8, 48003, 190, 87 + 25);
        tab.child(9, 48004, 190, 87 + 25);
        tab.child(10, 48005, 190, 87 + 25);
        tab.child(11, 48006, 190, 87 + 25);
        tab.child(12, 48007, 190, 87 + 25);
        tab.child(13, 47255, 190, 87 + 25);
        tab.child(14, 47256, 190, 87 + 25);
        tab.child(15, 48010, 190, 128 + 30);
        tab.child(16, 48011, 190, 128 + 30);
        tab.child(17, 48012, 190, 128 + 30);
        tab.child(18, 48013, 190, 128 + 30);
        tab.child(19, 48014, 190, 128 + 30);
        tab.child(20, 48015, 190, 128 + 30);
        tab.child(21, 48016, 190, 128 + 30);
        tab.child(22, 48017, 190, 128 + 30);
        tab.child(23, 47258, 190, 128 + 30);
        // tab.child(24, 47259, 190, 128 + 30);
        // tab.child(25, 48020, 25, 168+35);
        tab.child(24, 48021, 190, 168 + 35);
        tab.child(25, 48022, 190, 168 + 35);
        tab.child(26, 48023, 190, 168 + 35);
        tab.child(27, 48024, 190, 168 + 35);
        tab.child(28, 48025, 190, 168 + 35);
        tab.child(29, 48026, 190, 168 + 35);
        tab.child(30, 47261, 190, 168 + 35);
        tab.child(31, 47262, 190, 168 + 35);
        tab.child(32, 47800, 238, 54 + 20);
        tab.child(33, 47801, 215, 95 + 25);
        tab.child(34, 47812, 215, 136 + 30);
        tab.child(35, 47813, 215, 177 + 35);
        tab.child(36, 47814, 265, 54 + 20 + 12);
        tab.child(37, 47815, 265, 95 + 25 + 12);
        tab.child(38, 47816, 265, 136 + 30 + 12);
        tab.child(39, 47817, 265, 177 + 35 + 12);

    }

    public static void addRectangle(int id, int opacity, int color, boolean filled, int width, int height) {
        Widget tab = widgets[id] = new Widget();
        tab.textColor = color;
        tab.aBoolean227 = filled;
        tab.id = id;
        tab.parentID = id;
        tab.type = 3;
        tab.atActionType = 0;
        tab.contentType = 0;
        tab.opacity = (byte) opacity;
        tab.width = width;
        tab.height = height;
    }
 // === Daily Races UI (matches server IDs) =====================================
 // Uses your helpers: Widget.addTransparentSpriteWSpriteLoader,
 // Interface.addClickableText, addText, addTabInterface, addToItemGroup, etc.
 // === Daily Races UI (492 x 300) =============================================
 // Call this during client startup (where you build other UIs).
    public static void dailyRacesInterface(TextDrawingArea[] tda) {
        Widget main = addInterface(64000);

        // Main background
        Widget.addTransparentSpriteWSpriteLoader(64003, 2609, 255);

        // Header
        addText(64002, "Daily Races", 0xFFBE3F, true, true, 200, tda, 2);
        Interface.addClickableText(64005, "Close", "close", tda, 0, 0xFFB83F, true, true, 50, 12);

        // =========================================================
        // Left race list
        // =========================================================
        Widget list = addTabInterface(64001);
        list.totalChildren(25);
        list.width = 150;
        list.height = 247;
        list.scrollMax = 25 * 16;

        int lineId = 64010;
        int lx = 8;
        int ly = 2;

        for (int i = 0; i < 25; i++) {
            Interface.addClickableText(
                    lineId,
                    "",
                    "Select",
                    tda,
                    0,
                    0xE6E6E6,
                    false,
                    true,
                    140,
                    13
            );
            list.child(i, lineId, lx, ly);
            ly += 16;
            lineId++;
        }

        // =========================================================
        // Right-side details
        // =========================================================
        addText(64061, "Selected Race", 0xFFBE3F, false, true, 290, tda, 2);
        addText(64062, "Choose a race from the list to view details.", 0xB8B8B8, false, true, 290, tda, 1);
        addText(64063, "Time Remaining: --:--:--", 0xD0D0D0, false, true, 290, tda, 1);
        addText(64064, "Your Score: 0", 0xD0D0D0, false, true, 290, tda, 1);

        // =========================================================
        // Leaderboard
        // =========================================================
        Widget lb = addTabInterface(64065);
        lb.totalChildren(10);
        lb.width = 280;
        lb.height = 110;
        lb.scrollMax = 10 * 14;

        for (int i = 0; i < 10; i++) {
            addText(64070 + i, "", 0xFFFFFF, false, true, 275, tda, 1);
            lb.child(i, 64070 + i, 0, i * 14);
        }

        // =========================================================
        // Prize labels
        // =========================================================
        addText(64099, "<img=200> First Place", 0xFFD54A, false, true, 85, tda, 0);
        addText(64100, "<img=229> Second Place", 0xC9D4DF, false, true, 90, tda, 0);
        addText(64101, "<img=229> Third Place", 0xD9A066, false, true, 85, tda, 0);

        // =========================================================
        // Prize item groups
        // =========================================================
        addToItemGroup(64090, 3, 1, 8, 2, true, null, null, null);
        addToItemGroup(64093, 3, 1, 8, 2, true, null, null, null);
        addToItemGroup(64096, 3, 1, 8, 2, true, null, null, null);

        // =========================================================
        // Main layout
        // =========================================================
        main.totalChildren(15);
        int c = 0;

        main.child(c++, 64003, 15, 5);      // background
        main.child(c++, 64002, 256, 18);    // title
        main.child(c++, 64005, 452, 20);    // close

        main.child(c++, 64001, 20, 54);     // left list

        int rx = 202;
        int ry = 48;

        main.child(c++, 64061, rx, ry);         // selected race
        main.child(c++, 64062, rx, ry + 22);    // description
        main.child(c++, 64063, rx, ry + 44);    // time left
        main.child(c++, 64064, rx, ry + 62);    // your score
        main.child(c++, 64065, rx, ry + 80);    // leaderboard

        int gYLabel = 228+50;
        int gY = 246;

        int g1X = rx;
        int g2X = g1X + 106;
        int g3X = g2X + 106;

        main.child(c++, 64099, g1X, gYLabel);
        main.child(c++, 64090, g1X, gY);

        main.child(c++, 64100, g2X, gYLabel);
        main.child(c++, 64093, g2X, gY);

        main.child(c++, 64101, g3X, gYLabel);
        main.child(c++, 64096, g3X, gY);
    }


    public static void goodiebagInterface(TextDrawingArea[] tda) {
        final int STARTING_POINT = 11500;

        final int ROWS = 5;
        final int COLUMNS = 4;
        final int GRID_SIZE = ROWS * COLUMNS; // 20

        Widget main = addInterface(STARTING_POINT);

        addSpriteLoader(STARTING_POINT + 1, 6625);
        addText(STARTING_POINT + 2, "GOODIEBAG - COST 150 DONATOR TICKET(S)", tda, 2, ColorConstants.ORANGE, false, true);
        addText(STARTING_POINT + 3, "Select a number\\nand then click\\n on @whi@Claim prize!", tda, 2, ColorConstants.ORANGE, false, true);

        addHoverButtonWSpriteLoader(STARTING_POINT + 4, 1396, 88, 36, "Claim Prize!", -1, STARTING_POINT + 5, 1);
        addHoveredImageWSpriteLoader(STARTING_POINT + 5, 1397, 88, 36, STARTING_POINT + 6);

        addText(STARTING_POINT + 7, "CLAIM NOW", tda, 2, ColorConstants.GREEN, false, true);
        addText(STARTING_POINT + 8, "20 TOTAL PRIZE(S)", tda, 2, ColorConstants.ORANGE, false, true);

        Widget line = addInterface(STARTING_POINT + 9);
        line.type = 3;
        line.width = 105;
        line.height = 1;
        line.color = ColorConstants.YELLOW;

        addText(STARTING_POINT + 10,
                "3 TOP PRIZE(S)\\n17 NORMAL PRIZE(S)\\n\\n\\n@whi@TOP PRIZES BELOW",
                tda, 2, ColorConstants.ORANGE, true, true);

        addCloseButtonSmall(STARTING_POINT + 71, STARTING_POINT + 72, STARTING_POINT + 73);

        // item group
        addToItemGroup(STARTING_POINT + 70, 4, 5, 22, 18, true, new String[]{null, null, null, null, null});
     // Top 3 prize slots (single items)
        addToItemGroup(STARTING_POINT + 74, 1, 1, 0, 0, false, new String[]{null}); // top #1
        addToItemGroup(STARTING_POINT + 75, 1, 1, 0, 0, false, new String[]{null}); // top #2
        addToItemGroup(STARTING_POINT + 76, 1, 1, 0, 0, false, new String[]{null}); // top #3

        // children count:
        // 0..8 base (9 children) + grid buttons (20) + grid numbers (20) + item group (1) + close(2) = 52
        // We'll build them sequentially so it's always correct.
        int child = 0;
        main.totalChildren(55);

        main.child(child++, STARTING_POINT + 1, 75, 10);
        main.child(child++, STARTING_POINT + 2, 145-40, 20);
        main.child(child++, STARTING_POINT + 3, 315, 65);
        main.child(child++, STARTING_POINT + 4, 320, 115);
        main.child(child++, STARTING_POINT + 5, 320, 115);
        main.child(child++, STARTING_POINT + 7, 330, 119+5);
        main.child(child++, STARTING_POINT + 8, 315, 165);
        main.child(child++, STARTING_POINT + 9, 315, 180);
        main.child(child++, STARTING_POINT + 10, 367, 185);
        main.child(child++, STARTING_POINT + 74, 330, 35+230);
        main.child(child++, STARTING_POINT + 75, 360, 35+230);
        main.child(child++, STARTING_POINT + 76, 390, 35+230);
        // GRID BUTTONS (11511..11530)
        int yPos = 60;
        for (int y = 0; y < ROWS; y++) {
            int xPos = 85;
            for (int x = 0; x < COLUMNS; x++) {
                int id = x + y * COLUMNS; // 0..19
                int btnId = STARTING_POINT + 11 + id;
                addButtonWSpriteLoader(btnId, 1392, "Choose", 50, 50);
                main.child(child++, btnId, xPos, yPos);
                xPos += 54;
            }
            yPos += 50;
        }

        // GRID NUMBERS (11533..11552) using ids STARTING_POINT+32+i (same as you had)
        int xPos1 = 107;
        int yPos1 = 74;
        for (int i = 1; i <= GRID_SIZE; i++) {
            int txtId = STARTING_POINT + 32 + i; // 11533..11552
            addText(txtId, String.valueOf(i), tda, 2, ColorConstants.ORANGE, true, false);
            main.child(child++, txtId, xPos1, yPos1);

            xPos1 += 54;
            if (i % 4 == 0) {
                xPos1 = 105;
                yPos1 += 50;
            }
        }

        // item group + close
        main.child(child++, STARTING_POINT + 70, 94, 65);
        main.child(child++, STARTING_POINT + 71, 425, 19);
        main.child(child++, STARTING_POINT + 72, 425, 19);
    }

    /**
	 * @author empo
	 */

	public static void dailyRewards(TextDrawingArea[] tda) {

		Widget main = addInterface(57210);

		addSpriteLoader(57211, 1334);

		addSpriteLoader(57212, 1335);
		addSpriteLoader(57213, 1335);
		addSpriteLoader(57214, 1335);
		addSpriteLoader(57215, 1335);
		addSpriteLoader(57216, 1335);
		addSpriteLoader(57217, 1335);
		addText(57218, "Reedem a vote scroll to\\nget a vote reward", 0xff9933, false, true, 52, tda, 1);
		addSpriteLoader(57219, 1336);
		addText(57220, "Claim all login and vote rewards for 7 days for:", 0xff9933, false, true, 52, tda, 0);
		addText(57221, "Time until next login reward:", 0xff9933, false, true, 52, tda, 1);
		addText(57222, "24:00:00", ColorConstants.WHITE, false, true, 52, tda, 1);

		addToItemGroup(57223, 5, 10, 7, 4, true, new String[] { null, null, null, null, null });

		addHoverText(57224, "Claim Day 1", "Claim", tda, 1, ColorConstants.ORANGE, false, true, 100, 14);

		addHoverText(57225, "Claim Day 2", "Claim", tda, 1, ColorConstants.ORANGE, false, true, 100, 14);

		addHoverText(57226, "Claim Day 3", "Claim", tda, 1, ColorConstants.ORANGE, false, true, 100, 14);

		addHoverText(57227, "Claim Day 4", "Claim", tda, 1, ColorConstants.ORANGE, false, true, 100, 14);

		addHoverText(57228, "Claim Day 5", "Claim", tda, 1, ColorConstants.ORANGE, false, true, 100, 14);

		addHoverText(57229, "Claim Day 6", "Claim", tda, 1, ColorConstants.ORANGE, false, true, 100, 14);

		addText(57230, "Daily Reward", ColorConstants.ORANGE, false, true, 52, tda, 2);

		addHoverText(57231, "Close Window", "Close", tda, 1, 0xACACAC, false, true, 100, 14);

		addToItemGroup(57232, 4, 10, 6, 4, true, new String[] { null, null, null, null, null });
		addToItemGroup(57233, 4, 10, 6, 4, true, new String[] { null, null, null, null, null });
		addToItemGroup(57234, 4, 10, 6, 4, true, new String[] { null, null, null, null, null });
		addToItemGroup(57235, 4, 10, 6, 4, true, new String[] { null, null, null, null, null });
		addToItemGroup(57236, 4, 10, 6, 4, true, new String[] { null, null, null, null, null });
		addToItemGroup(57237, 4, 10, 6, 4, true, new String[] { null, null, null, null, null });

		addText(57238, "Login", ColorConstants.ORANGE, false, true, 52, tda, 0);
		addConfigButtonWSpriteLoader(57239, 57210, 1337, 1338, 119, 21, "", 1, 0, 1810);
		addText(57240, "Vote", ColorConstants.ORANGE, false, true, 52, tda, 0);
		addConfigButtonWSpriteLoader(57241, 57210, 1337, 1338, 119, 21, "", 1, 0, 1811);

		addText(57242, "Login", ColorConstants.ORANGE, false, true, 52, tda, 0);
		addConfigButtonWSpriteLoader(57243, 57210, 1337, 1338, 119, 21, "", 1, 0, 1812);
		addText(57244, "Vote", ColorConstants.ORANGE, false, true, 52, tda, 0);
		addConfigButtonWSpriteLoader(57245, 57210, 1337, 1338, 119, 21, "", 1, 0, 1813);

		addText(57246, "Login", ColorConstants.ORANGE, false, true, 52, tda, 0);
		addConfigButtonWSpriteLoader(57247, 57210, 1337, 1338, 119, 21, "", 1, 0, 1814);
		addText(57248, "Vote", ColorConstants.ORANGE, false, true, 52, tda, 0);
		addConfigButtonWSpriteLoader(57249, 57210, 1337, 1338, 119, 21, "", 1, 0, 1815);

		addText(57250, "Login", ColorConstants.ORANGE, false, true, 52, tda, 0);
		addConfigButtonWSpriteLoader(57251, 57210, 1337, 1338, 119, 21, "", 1, 0, 1816);
		addText(57252, "Vote", ColorConstants.ORANGE, false, true, 52, tda, 0);
		addConfigButtonWSpriteLoader(57253, 57210, 1337, 1338, 119, 21, "", 1, 0, 1817);

		addText(57254, "Login", ColorConstants.ORANGE, false, true, 52, tda, 0);
		addConfigButtonWSpriteLoader(57255, 57210, 1337, 1338, 119, 21, "", 1, 0, 1818);
		addText(57256, "Vote", ColorConstants.ORANGE, false, true, 52, tda, 0);
		addConfigButtonWSpriteLoader(57257, 57210, 1337, 1338, 119, 21, "", 1, 0, 1819);

		addText(57258, "Login", ColorConstants.ORANGE, false, true, 52, tda, 0);
		addConfigButtonWSpriteLoader(57259, 57210, 1337, 1338, 119, 21, "", 1, 0, 1820);
		addText(57260, "Vote", ColorConstants.ORANGE, false, true, 52, tda, 0);
		addConfigButtonWSpriteLoader(57261, 57210, 1337, 1338, 119, 21, "", 1, 0, 1821);

		addHoverText(57262, "Claim Day 7", "Claim", tda, 0, ColorConstants.GREEN, false, true, 100, 14);

		main.totalChildren(52);
		main.child(0, 57211, 10, 10);

		main.child(1, 57212, 45, 48);
		main.child(2, 57213, 195, 48);
		main.child(3, 57214, 345, 48);
		main.child(4, 57215, 45, 145);
		main.child(5, 57216, 195, 145);
		main.child(6, 57217, 345, 145);
		main.child(7, 57218, 45, 245);
		main.child(8, 57219, 195, 245);
		main.child(9, 57220, 210, 255);
		main.child(10, 57221, 25, 275);
		main.child(11, 57222, 77, 290);
		main.child(12, 57223, 225, 265);

		main.child(13, 57224, 75, 63);
		main.child(14, 57225, 225, 63);
		main.child(15, 57226, 375, 63);
		main.child(16, 57227, 75, 155);
		main.child(17, 57228, 225, 155);
		main.child(18, 57229, 375, 155);
		main.child(19, 57230, 220, 20);
		main.child(20, 57231, 420, 20);

		main.child(21, 57232, 70, 83);
		main.child(22, 57233, 220, 83);
		main.child(23, 57234, 370, 83);
		main.child(24, 57235, 70, 175);
		main.child(25, 57236, 220, 175);
		main.child(26, 57237, 370, 175);

		main.child(27, 57238, 55, 117);
		main.child(28, 57239, 85, 117);
		main.child(29, 57240, 105, 117);
		main.child(30, 57241, 130, 117);

		main.child(31, 57242, 205, 117);
		main.child(32, 57243, 235, 117);
		main.child(33, 57244, 255, 117);
		main.child(34, 57245, 280, 117);

		main.child(35, 57246, 355, 117);
		main.child(36, 57247, 385, 117);
		main.child(37, 57248, 405, 117);
		main.child(38, 57249, 430, 117);

		main.child(39, 57250, 55, 213);
		main.child(40, 57251, 85, 213);
		main.child(41, 57252, 105, 213);
		main.child(42, 57253, 130, 213);

		main.child(43, 57254, 205, 213);
		main.child(44, 57255, 235, 213);
		main.child(45, 57256, 255, 213);
		main.child(46, 57257, 280, 213);

		main.child(47, 57258, 355, 213);
		main.child(48, 57259, 385, 213);
		main.child(49, 57260, 405, 213);
		main.child(50, 57261, 430, 213);
		main.child(51, 57262, 285, 245);
	}
    private static void balloonDropParty() {
        final int STARTING_POINT = 21380;
        Widget main = addInterface(STARTING_POINT);
        addSpriteLoader(STARTING_POINT + 1, 1430);
        main.totalChildren(6);
        main.child(0, STARTING_POINT + 1, 10, 10);

        addTextComponent(STARTING_POINT + 2,
                "Balloon drop party thing",
                fonts,
                2,
                16777215,
                true,
                true,
                0,
                0);
        main.child(1, STARTING_POINT + 2, 254, 20);
        addHoverableSprite(STARTING_POINT + 3, 1431, 1432, true, "Accept");
        main.child(2, STARTING_POINT + 3, 398, 245);
        addTextComponent(STARTING_POINT + 4, "Accept", fonts, 1, 3362227, false, true, 0, 0);
        main.child(3, STARTING_POINT + 4, 421, 248);

        main.child(4, STARTING_POINT + 10, 15, 45);

        addTextComponent(STARTING_POINT + 6,
                "Hey there!",
                fonts,
                1,
                16777215,
                true,
                true,
                0,
                0);
        main.child(5, STARTING_POINT + 6, 252, 283);


        Widget scroll = addInterface(STARTING_POINT + 10);
        scroll.width = 455;
        scroll.height = 196;
        scroll.scrollMax = 300;

        addToItemGroup(STARTING_POINT + 11, 10, 5, 5, 7, false, null, null, null);
        scroll.totalChildren(1);
        scroll.child(0, STARTING_POINT + 11, 3, 5);
        Arrays.fill(Widget.widgets[STARTING_POINT + 11].inv, 6200);
        Arrays.fill(Widget.widgets[STARTING_POINT + 11].stacks, 1);

    }
 
    	

	private static void mysteryBoxViewer(TextDrawingArea[] tda) { // lol nice sprites xD
        Widget main = addInterface(48030);
    	//RSInterface main = addInterface(48030);
		addSpriteLoader(48031, 1267);
		addText(48032, "<img=163> Common (55%)", tda, 1, ColorConstants.ORANGE, true, true);
		addText(48033, "<img=162> Uncommon (35%)", tda, 1, ColorConstants.ORANGE, true, true);
		addText(48034, "<img=157> Rare (5%)", tda, 1, ColorConstants.ORANGE, true, true);
		addText(48035, "Mbox Name", tda, 2, 0xff8624, false, true);
		
		addHoverButtonWSpriteLoader(48036, 97, 72, 32, "Open", -1, 48037, 1);
		addHoveredImageWSpriteLoader(48037, 98, 72, 32, 48038);
		
		addHoverButtonWSpriteLoader(48039, 97, 72, 32, "Open All", -1, 48040, 1);
		addHoveredImageWSpriteLoader(48040, 98, 72, 32, 48041);
		
		addText(48042, "OPEN-1", tda, 2, 0xff8624, true, true);
		addText(48043, "OPEN-ALL", tda, 2, 0xff8624, true, true);
		addButtonWSpriteLoader(48044, 737, "Close Window", 16, 16);
        addClickableText(48046, "<img=31> Buy-more-boxes", "Buy-more", tda, 1, ColorConstants.ORANGE, 140, 20);

	//	addText(48044, "Mystery Box Interface", tda, 1, ColorConstants.YELLOW, true, true);
		addToItemGroup(48045, 1, 1, 1, 1, true, new String[] {null, null, null, null, null});
		main.totalChildren(17);
		main.child(0, 48031, 10, 10);
		main.child(1, 48050, 5, 151-2);
		main.child(2, 48060, 162+15, 151-2);
		main.child(3, 48070, 322+10, 151-2);
		main.child(4, 48032, 90, 132-3);
		main.child(5, 48033, 250, 132-3);
		main.child(6, 48034, 410, 132-3);
		main.child(7, 48035, 107, 69);
		main.child(8, 48036, 286, 65);
		main.child(9, 48037, 286, 65);
		main.child(10, 48039, 386, 65);
		main.child(11, 48040, 386, 65);
		main.child(12, 48042, 330-10, 72);
		main.child(13, 48043, 431-10, 72);
		main.child(14, 48044, 263+210, 19);
		main.child(15, 48045, 31, 61);
		main.child(16, 48046, 31, 20);
		
		Widget commonScroll = addInterface(48050);
		commonScroll.width = 150+15;
		commonScroll.height = 144;
		commonScroll.scrollMax = 500+200;
		addToItemGroup(48051, 4, 100, 5, 6, true, new String[] {null, null, null, null, null});
		commonScroll.totalChildren(1);
		commonScroll.child(0, 48051, 18, 3);
		Widget mediumScroll = addInterface(48060);
		mediumScroll.width = 150-10;
		mediumScroll.height = 144;
		mediumScroll.scrollMax = 500+200;
		mediumScroll.totalChildren(1);
		mediumScroll.child(0, 48061, 18, 3);
		addToItemGroup(48061, 3, 50, 5, 6, true, new String[] {null, null, null, null, null});
		Widget rareScroll = addInterface(48070);
		rareScroll.width = 150-10;
		rareScroll.height = 144;
		rareScroll.scrollMax = 500+200;
		rareScroll.totalChildren(1);
		rareScroll.child(0, 48071, 18, 3);
		addToItemGroup(48071, 3, 50, 5, 6, true, new String[] {null, null, null, null, null});
	}
	
    public static void gamblingInterface(TextDrawingArea[] tda) {

        Widget main = addInterface(57150);

        // main sprite
        addSpriteLoader(57151, 1433);
        main.totalChildren(21);
        main.child(0, 57151, 10, 10);//background
        main.child(1, 57152, 235, 63);//accept
        main.child(2, 57153, 235, 113);//decline
        main.child(3, 57154, 17, 20);//gambling with
        main.child(4, 57155, 320, 177);//select game type
        main.child(5, 57156, 20, 177);//rules for game name

        main.child(6, 57157, 20, 200+10);//first line description
        main.child(7, 57158, 20, 235);//second line description
        main.child(8, 57159, 20, 270-10);//third line description
        // scroll(right side item scroll)
        main.child(9, 57170, 0, 45);
        // scroll (left side item scroll)
        main.child(10, 57180, 0, 45);
        main.child(11, 57175, 191, 150);

        // game types
        main.child(12, 57190, 205, 229);//fp select
        main.child(14, 57192, 225, 231);//fp text
        
        main.child(13, 57191, 320+35, 229);//dice duel select
        main.child(15, 57193, 343+35, 231);//dice duel text

        main.child(16, 57194,  320+35, 266);//black select
        main.child(17, 57195,  343+35, 268);//blackjack text

        main.child(18, 57196, 205, 266);//55x2 select
        main.child(19, 57197, 225, 268);//55x2 text

        main.child(20, 57198, 230, 295);//note text

        // accept, deciline clickable text
        addClickableText(57152, "Accept", "Select", tda, 1, 0x00C000, 45, 13);
        addClickableText(57153, "Deciline", "Select", tda, 1, 0xC00000, 45, 13);

        // gambling with child
        addText(57154,
                "Gambling with: name",
                0xff9933,
                false,
                true,
                52,
                tda,
                2); // first true to false TODO: ->

        // Select a game type child
        addText(57155, "Select a automatic gambling mode", 0xff9933, true, true, 52, tda, 2);
        // -Player name has accepted-
        addText(57175, "---", ColorConstants.WHITE, false, true, 52, tda, 0);

        // rules for "game"
        final String rules = " \"Game Name\" ";
        addText(57156, "Rules for" + rules, 0xff9933, false, true, 52, tda, 2);
        // description fields(under rules)
        addText(57157,
                "Select a mode to view rules",
                ColorConstants.WHITE,
                false,
                true,
                52,
                tda,
                0);
        addText(57158,
                "---",
                ColorConstants.WHITE,
                false,
                true,
                52,
                tda,
                0);
        addText(57159,
                "---",
                ColorConstants.WHITE,
                false,
                true,
                52,
                tda,
                0);

        // right side item scroll
        Widget rightScroll = addInterface(57170);
        rightScroll.width = 154;
        rightScroll.height = 121;
        rightScroll.scrollMax = 250;
        rightScroll.totalChildren(1);
        rightScroll.child(0, 57171, 18, 0);
        addToItemGroup(57171, 3, 10, 14, 16, true,
                new String[]{"Remove 1", "Remove 5", "Remove 10", "Remove All", "Remove X"});

        // left side item scroll
        Widget leftScroll = addInterface(57180);
        leftScroll.width = 475;
        leftScroll.height = 121;
        leftScroll.scrollMax = 250;
        leftScroll.totalChildren(1);
        leftScroll.child(0, 57181, 340, 0);
        addToItemGroup(57181, 3, 10, 14, 16, true,
                new String[]{"Remove 1", "Remove 5", "Remove 10", "Remove All", "Remove X"});

        // game types
        // addConfigButtonWSpriteLoader(57190, 57150, 1077, 1078, 119, 15, "Select
        // 55x2(U host)", 1700, 1, 1430);
        // addConfigButtonWSpriteLoader(57191, 57150, 1077, 1078, 119, 15, "Select
        // 55x2(Other player hosts)", 1701, 1, 1430);
        // int id, int sprite, int setconfig, int width, int height, String s
        addToggleButton1(57190, 1434, 1700, 119, 15, "Flower Poker");
        addToggleButton1(57191, 1434, 1701, 119, 15, "Dice Duel");

        // game type descriptions
        addText(57192, "Flower poker", ColorConstants.WHITE, false, true, 52, tda, 0);
        addText(57193, "Dice Duel", ColorConstants.WHITE, false, true, 52, tda, 0);

        addToggleButton1(57194, 1434, 1702, 119, 15, "BJ");
        addText(57195,
                "Blackjack (hosts)",
                ColorConstants.WHITE,
                false,
                true,
                52,
                tda,
                0);
        addToggleButton1(57196, 1434, 1703, 119, 15, "55x2");
        addText(57197, "55x2 (hosts)", ColorConstants.WHITE, false, true, 52, tda, 0);

        addText(57198,
                "NOTE: Who hosts depends on who accepts first",
                ColorConstants.LIME,
                false,
                true,
                52,
                tda,
                0);

    }

    public static void raidOverlay() {
        final int STARTING_POINT = 28291;
        Widget main = addInterface(STARTING_POINT);
        main.totalChildren(3);
        addRectangle(STARTING_POINT + 1, 75, ColorConstants.SLATE_BLUE, true, 140, 35);
        main.child(0, STARTING_POINT + 1, 1, 25-2);
        addTextComponent(STARTING_POINT + 2, "Wave: 0", fonts, 0,  ColorConstants.SKY_BLUE, false, false, 100, 13);
        main.child(1, STARTING_POINT + 2, 2+5, 27+2-2);
        addTextComponent(STARTING_POINT + 3, "Points earned: 0", fonts, 0, ColorConstant.SKY_BLUE, false, false, 100, 13);
        main.child(2, STARTING_POINT + 3, 2+5, 42+2-2);
    }

    public static void addToggleButton1(int id, int sprite, int setconfig, int width,
                                        int height, String s) {
        Widget rsi = addInterface(id);
        rsi.disabledSprite = Client.getSprite(sprite);
        rsi.enabledSprite = Client.getSprite(sprite + 1);
        rsi.anIntArray245 = new int[1];
        rsi.anIntArray245[0] = 1;
        rsi.anIntArray212 = new int[1];
        rsi.anIntArray212[0] = 1;
        rsi.valueIndexArray = new int[1][3];
        rsi.valueIndexArray[0][0] = 5;
        rsi.valueIndexArray[0][1] = setconfig;
        rsi.valueIndexArray[0][2] = 0;
        rsi.atActionType = 4;
        rsi.width = width;
        rsi.hoverType = -1;
        rsi.parentID = id;
        rsi.id = id;
        rsi.type = 5;
        rsi.height = height;
        rsi.tooltip = s;
    }

    private static void bestInSlot() { // u got sprite packer?
        //check discord i sent u the sprites


        final int STARTING_POINT = 27245;
        String[] data = {"Attack bonus", "Stab: +0", "Slash: +0", "Crush: +0", "Magic: +0", "Range: +0", "Defence bonus", "Stab: +0", "Slash: +0", "Crush: +0", "Magic: +0", "Range: +0", "Other bonus", "Melee strength: +0", "Ranged strength: +0", "Magic damage: +0.0%", "Prayer: +0", "@yel@Attack speed: FAST"};
        Widget main = addInterface(STARTING_POINT);
        main.totalChildren(18 + data.length);
        main.child(0, STARTING_POINT + 1, 20, 10); // 1294 -> 1532
        addSpriteLoader(STARTING_POINT + 1, 1532);

        int xPos = 30;
        int yPos = 49;
        for (int i = 0; i < 10; i++) {
            if (i == 5) {
                xPos += 53;
                yPos = 49;
            }
            addHoverableConfigSprite(STARTING_POINT + 2 + i, 1536, 1535, true, "Select", i, 3000);
            main.child(i + 1, STARTING_POINT + 2 + i, xPos, yPos);
            yPos += 53;
        }
        addToItemGroup(STARTING_POINT + 12, 2, 5, 22, 21, false, null, null, null);
        main.child(11, STARTING_POINT + 12, 36, 56);

        Widget scroll = addInterface(STARTING_POINT + 13);
        main.child(12, STARTING_POINT + 13, 136, 50);
        scroll.width = 164;
        scroll.height = 257;
        scroll.scrollMax = 42 * 40;

        scroll.totalChildren(301);
        yPos = 2;
        for (int i = 0; i < 150; i++) {
            addHoverableConfigSprite(STARTING_POINT + 14 + i, 1533, 1534, true, "Select", i, 3200);
            scroll.child(i, STARTING_POINT + 14 + i, 4, yPos);
            yPos += 42;
        }

        yPos = 12;
        for (int i = 0; i < 150; i++) {
            addTextComponent(STARTING_POINT + 164 + i,
                    "Some random text",
                    fonts,
                    1,
                    ColorConstants.RS_ORANGE,
                    false,
                    true,
                    0,
                    0);
            scroll.child(150 + i, STARTING_POINT + 164 + i, 46, yPos);
            yPos += 42;
        }

        addToItemGroup(STARTING_POINT + 314, 1, 150, 0, 10, false, null, null, null);
        scroll.child(300, STARTING_POINT + 314, 9, 7);


        xPos = 332;
        yPos = 55;
        for (int i = 0; i < data.length; i++) {
            String str = data[i];
            boolean title = str.endsWith("bonus");
            boolean last = i == data.length - 1;
            int fontIndex = title ? 2 : 1;
            int xOffset = title ? 0 : 11;
            addTextComponent(STARTING_POINT + 315 + i,
                    str,
                    fonts,
                    fontIndex,
                    ColorConstants.RS_ORANGE,
                    false,
                    true,
                    0,
                    0);
            main.child(13 + i, STARTING_POINT + 315 + i, xPos + xOffset, last ? yPos + 4 : yPos);
            yPos += title ? 15 : 13;
        }

        addTextComponent(STARTING_POINT + 335,
                "Best in Slot Items",
                fonts,
                2,
                ColorConstants.RS_ORANGE,
                false,
                true,
                0,
                0);
        main.child(31, STARTING_POINT + 335, 208, 20);
        addCloseButton(STARTING_POINT + 336);
        main.child(32, STARTING_POINT + 336, 471, 19);

        xPos = 28;
        int index = 0;
        for (int i = 0; i < 6; i += 2) {
            addHoverableConfigSprite(STARTING_POINT + 337 + index,
                    1538 + i,
                    1539 + i,
                    true,
                    "Select",
                    i,
                    3300);
            main.child(33 + index, STARTING_POINT + 337 + index, xPos, 19 - 3);
            xPos += 25;
            index++;
        }

    }

    public static void addCloseButton(int id) {
        Widget component = addHoverableSprite(id, 737, 738, true, "Close");
        component.atActionType = 3;
    }

    public static Widget addHoverableConfigSprite(int id, int mainSprite,
                                                  int hoverSprite, boolean clickable, String tooltip, int configId, int configFrame) {
        //  System.out.println("Added hoverable sprite with param: " + clickable);
        Widget tab = widgets[id] = new Widget();
        tab.id = id;
        tab.parentID = id;
        tab.type = 111;
        tab.atActionType = 5;
        //   System.out.println(tab.atActionType + " ->");
        tab.contentType = 0;
        tab.opacity = (byte) 0;
        tab.hoverable = true;
        tab.disabledSprite = Client.getSprite(mainSprite);
        tab.enabledSprite = Client.getSprite(hoverSprite);
        tab.width = tab.disabledSprite.myWidth;
        tab.height = tab.disabledSprite.myHeight;
        tab.tooltip = tooltip;
        tab.anIntArray245 = new int[1];
        tab.anIntArray212 = new int[1];
        tab.anIntArray245[0] = 1;
        tab.anIntArray212[0] = configId;
        tab.valueIndexArray = new int[1][3];
        tab.valueIndexArray[0][0] = 5;
        tab.valueIndexArray[0][1] = configFrame;
        tab.valueIndexArray[0][2] = 0;
        return tab;
    }

    public static void setSelectableValues(int frame, int configId, int requiredValue) {
        Widget rsi = widgets[frame];
        rsi.anIntArray245 = new int[]{5};
        rsi.anIntArray212 = new int[]{requiredValue};
        rsi.valueIndexArray = new int[1][3];
        rsi.valueIndexArray[0][0] = 5;
        rsi.valueIndexArray[0][1] = configId;
        rsi.valueIndexArray[0][2] = 0;
    }

    public static void kcInterface(TextDrawingArea[] TDA) {
        Widget inter = addInterface(62_870);
        inter.centerText = true;

        addSprite(62_871, 0, "kc");
        addSprite(62_872, 1, "quest");
        addText(62_873, "Boss Kill Log", 0x000000, true, false, 52, TDA, 3);// 249 18
        addHover(62_874, 3, 0, 62_875, 0, "close", 26, 23, "Close");
        addHovered(62_875, 1, "close", 26, 23, 62_876);

        setChildren(6, inter);
        setBounds(62_872, 18, 4, 0, inter);
        setBounds(62_871, 18, 62, 1, inter);
        setBounds(62_873, 260, 15, 2, inter);
        setBounds(62_877, 50, 88, 3, inter);
        setBounds(62_874, 452, 63, 4, inter);
        setBounds(62_875, 452, 63, 5, inter);

        inter = addInterface(62_877);
        inter.height = 213;
        inter.width = 404;

        int children = 240 + 20;
        inter.setChildren(children);
        inter.scrollMax = children * 8;

        int child1 = 62_878;
        int child2 = 0;

        addSprite(child1, 1, "kc");
        for (int i = 0; i < 20; i++) {
            inter.child(child2++, child1, 225 + 4, 25 + (i * 84));
        }
        child1++;

        for (int i = 0; i < (children - 20) >> 1; i++) {
            addText(child1, "", 0x000000, true, false, 52, TDA, 1);
            inter.child(child2++, child1, 150, 25 + i * 20);
            child1++;

            addText(child1, "", 0x000000, true, false, 52, TDA, 1);
            inter.child(child2++, child1, 300, 25 + i * 20);
            child1++;
        }

    }

    public static void skillCountInterface(TextDrawingArea[] TDA) {
        Widget inter = addInterface(63_870);
        inter.centerText = true;

        addSprite(63_871, 0, "sc");
        addSprite(63_872, 1, "quest");
        addText(63_873, "Skill action log", 0x000000, true, false, 52, TDA, 3);// 249 18
        addHover(63_874, 3, 0, 62_875, 0, "close", 26, 23, "Close");
        addHovered(63_875, 1, "close", 26, 23, 62_876);

        setChildren(6, inter);
        setBounds(63_872, 18, 4, 0, inter);
        setBounds(63_871, 18, 62, 1, inter);
        setBounds(63_873, 260, 15, 2, inter);
        setBounds(63_877, 50, 88, 3, inter);
        setBounds(63_874, 452, 63, 4, inter);
        setBounds(63_875, 452, 63, 5, inter);

        inter = addInterface(63_877);
        inter.height = 213;
        inter.width = 404;

        int children = 240 + 20;
        inter.setChildren(children);
        inter.scrollMax = children * 8;

        int child1 = 63_878;
        int child2 = 0;

        addSprite(child1, 1, "sc");
        for (int i = 0; i < 20; i++) {
            inter.child(child2++, child1, 225 + 4, 25 + (i * 84));
        }
        child1++;

        for (int i = 0; i < (children - 20) >> 1; i++) {
            addText(child1, "", 0x000000, true, false, 52, TDA, 1);
            inter.child(child2++, child1, 150, 25 + i * 20);
            child1++;

            addText(child1, "", 0x000000, true, false, 52, TDA, 1);
            inter.child(child2++, child1, 300, 25 + i * 20);
            child1++;
        }

    }

    /*
     * Pest control
     */
    private static void pestControlInterfaces() {
        Widget rsinterface = addTabInterface(21100);
        addSpriteLoader(21101, 895);
        addSpriteLoader(21102, 896);
        addSpriteLoader(21103, 897);
        addSpriteLoader(21104, 898);
        addSpriteLoader(21105, 899);
        addSpriteLoader(21106, 900);
        addText(21107, "W", 0xcc00cc, false, true, 52, fonts, 0);
        addText(21108, "E", 0x0000FF, false, true, 52, fonts, 0);
        addText(21109, "SE", 0xffff44, false, true, 52, fonts, 0);
        addText(21110, "SW", 0xcc0000, false, true, 52, fonts, 0);
        addText(21111, "250", 0x99ff33, false, true, 52, fonts, 0);
        addText(21112, "250", 0x99ff33, false, true, 52, fonts, 0);
        addText(21113, "250", 0x99ff33, false, true, 52, fonts, 0);
        addText(21114, "250", 0x99ff33, false, true, 52, fonts, 0);
        addText(21115, "***", 0x99ff33, false, true, 52, fonts, 0);
        addText(21116, "***", 0x99ff33, false, true, 52, fonts, 0);
        addText(21117, "Time Remaining:", 0xffffff, false, true, 52, fonts, 0);
        addText(21118, "", 0xffffff, false, true, 52, fonts, 0);
        byte byte0 = 18;
        rsinterface.children = new int[byte0];
        rsinterface.childX = new int[byte0];
        rsinterface.childY = new int[byte0];
        setBounds(21101, 361, 26, 0, rsinterface);
        setBounds(21102, 396, 26, 1, rsinterface);
        setBounds(21103, 436, 26, 2, rsinterface);
        setBounds(21104, 474, 26, 3, rsinterface);
        setBounds(21105, 3, 21, 4, rsinterface);
        setBounds(21106, 3, 50, 5, rsinterface);
        setBounds(21107, 371 - 2, 60, 6, rsinterface);
        setBounds(21108, 409 - 4, 60, 7, rsinterface);
        setBounds(21109, 443 - 1, 60, 8, rsinterface);
        setBounds(21110, 479 - 1, 60, 9, rsinterface);
        setBounds(21111, 362 + 2, 10, 10, rsinterface);
        setBounds(21112, 398 + 2, 10, 11, rsinterface);
        setBounds(21113, 436 + 2, 10, 12, rsinterface);
        setBounds(21114, 475 + 2, 10, 13, rsinterface);
        setBounds(21115, 32, 28, 14, rsinterface);
        setBounds(21116, 32, 56, 15, rsinterface);
        setBounds(21117, 8, 88, 16, rsinterface);
        setBounds(21118, 87, 88, 17, rsinterface);
        Widget rsinterface2 = addTabInterface(21005);
        addText(21006, "Next Departure:", 0xCCCBCB, false, true, 52, fonts, 1);
        addText(21007, "Players Ready:", 0x5BD230, false, true, 52, fonts, 1);
        addText(21008, "(Need 5 to 25 players)", 0xDED36A, false, true, 52, fonts, 1);
        addText(21009, "Commendations:", 0x99FFFF, false, true, 52, fonts, 1);
        byte0 = 4;
        rsinterface2.children = new int[byte0];
        rsinterface2.childX = new int[byte0];
        rsinterface2.childY = new int[byte0];
        setBounds(21006, 15, 13 + 6, 0, rsinterface2);
        setBounds(21007, 15, 33 + 6, 1, rsinterface2);
        setBounds(21008, 15, 51 + 6, 2, rsinterface2);
        setBounds(21009, 15, 69 + 6, 3, rsinterface2);
    }

    private static void pestRaidInterfaces() {
        Widget rsinterface = addTabInterface(START_POINT + 100);
        // addSpriteLoader(START_POINT + 101, 1051);
        // addSpriteLoader(START_POINT + 102, 1051);
        // addSpriteLoader(START_POINT + 103, 1051);
        // addSpriteLoader(START_POINT + 104, 1051);
        addSpriteLoader(START_POINT + 105, 1398);
        addSpriteLoader(START_POINT + 106, 1399);
        // addText(START_POINT + 107, "HP:", 0xffffff, false, true, 52, fonts, 0);
        // addText(START_POINT + 108, "HP:", 0xffffff, false, true, 52, fonts, 0);
        addText(START_POINT + 109, "Boss 1: @gre@2500", 0xffffff, false, true, 52, fonts, 0);
        addText(START_POINT + 110, "Boss 2: @gre@2500", 0xffffff, false, true, 52, fonts, 0);
        addText(START_POINT + 111, "Boss 3: @gre@2500", 0xffffff, false, true, 52, fonts, 0);
        addText(START_POINT + 112, "Boss 4: @gre@2500", 0xffffff, false, true, 52, fonts, 0);
        addText(START_POINT + 113, "Boss 5: @gre@2500", 0xffffff, false, true, 52, fonts, 0);
        addText(START_POINT + 114, "Boss 6: @gre@2500", 0xffffff, false, true, 52, fonts, 0);
        addText(START_POINT + 115, "***Chambers of Xeric***", 0x99ff33, false, true, 52, fonts, 0);
        addText(START_POINT + 116, "***Damage : 100/100***", 0x99ff33, false, true, 52, fonts, 0);
        addText(START_POINT + 117, "Xeric Boss Floors:", 0xffffff, false, true, 52, fonts, 0);
        addText(START_POINT + 118, "", 0xffffff, false, true, 52, fonts, 0);
        byte byte0 = 12;
        rsinterface.children = new int[byte0];
        rsinterface.childX = new int[byte0];
        rsinterface.childY = new int[byte0];

        setBounds(START_POINT + 105, 3, 21 - 20, 0, rsinterface);
        setBounds(START_POINT + 106, 3, 45 - 20, 1, rsinterface);
        setBounds(START_POINT + 109, 10, 100, 2, rsinterface);
        setBounds(START_POINT + 110, 10, 110, 3, rsinterface);
        setBounds(START_POINT + 111, 10, 120, 4, rsinterface);
        setBounds(START_POINT + 112, 10, 130, 5, rsinterface);
        setBounds(START_POINT + 113, 10, 140, 6, rsinterface);
        setBounds(START_POINT + 114, 10, 150, 7, rsinterface);
        setBounds(START_POINT + 115, 32, 28 - 20, 8, rsinterface);
        setBounds(START_POINT + 116, 32, 56 - 20, 9, rsinterface);
        setBounds(START_POINT + 117, 8, 88, 10, rsinterface);
        setBounds(START_POINT + 118, 87, 88, 11, rsinterface);
        Widget rsinterface2 = addTabInterface(START_POINT + 5);
        addText(START_POINT + 6, "***Chambers of Xeric***", 0x99ff33, false, true, 52, fonts, 0);
        addText(START_POINT + 7, "***Players in Lobby***", 0x99ff33, false, true, 52, fonts, 0);
        addSpriteLoader(START_POINT + 8, 1398);
        addSpriteLoader(START_POINT + 9, 1400);
        byte0 = 4;
        rsinterface2.children = new int[byte0];
        rsinterface2.childX = new int[byte0];
        rsinterface2.childY = new int[byte0];
        setBounds(START_POINT + 6, 32, 28 - 20, 0, rsinterface2);
        setBounds(START_POINT + 7, 32, 56 - 20, 1, rsinterface2);
        setBounds(START_POINT + 8, 3, 21 - 20, 2, rsinterface2);
        setBounds(START_POINT + 9, 3, 45 - 20, 3, rsinterface2);

    }

    public static void questInterface(TextDrawingArea[] TDA) {
        Widget Interface = addInterface(8134);
        Interface.centerText = true;
        addSprite(8135, 0, "quest");
        addSprite(8136, 1, "quest");
        addText(8144, "Quest Name", 0x000000, true, false, 52, TDA, 3);// 249 18
        addHover(8137, 3, 0, 8138, 0, "close", 26, 23, "Close");
        addHovered(8138, 1, "close", 26, 23, 8139);
        setChildren(6, Interface);
        setBounds(8136, 18, 4, 0, Interface);
        setBounds(8135, 18, 62, 1, Interface);
        setBounds(8144, 260, 15, 2, Interface);
        setBounds(8140, 50, 86, 3, Interface);
        setBounds(8137, 452, 63, 4, Interface);
        setBounds(8138, 452, 63, 5, Interface);
        Interface = addInterface(8140);
        Interface.height = 217;
        Interface.width = 404;
        Interface.scrollMax = 1300;
        setChildren(49, Interface);
        int Ypos = 18;
        int frameID = 0;
        for (int iD = 8147; iD < 8196; iD++) {
            addText(iD, "j", 0x000080, true, false, 52, TDA, 1);
            setBounds(iD, 202, Ypos, frameID, Interface);
            frameID++;
            Ypos += 19;
            Ypos++;
        }

    }

    public static void printInterfaceIndexGaps() {
        int startIndex = 0;
        System.out.println("Detecting interface index gaps...");
        for (int i = 0; i < widgets.length; i++) {
            Widget widget = widgets[i];

            if (startIndex != 0 && widget != null) {
                int gapSize = i - startIndex;
                if (gapSize > 50) {
                    System.out.println("Gap: " + startIndex + " - " + (startIndex + gapSize));
                }
                startIndex = 0;
            }

            if (startIndex == 0 && widget == null) {
                startIndex = i;
            }
        }
    }

    public static void unpack(StreamLoader streamLoader, TextDrawingArea textDrawingAreas[],
                              StreamLoader streamLoader_1) {
        fonts = textDrawingAreas;
        spriteCache = new MRUNodes(50000);
        Stream stream = new Stream(streamLoader.getDataForName("data"));
        int parentId = -1;
        stream.readUShort();
        widgets = new Widget[100000];
        while (stream.position < stream.buffer.length) {
            int opcode = stream.readUShort();
            if (opcode == 65535) {
                parentId = stream.readUShort();
                opcode = stream.readUShort();
            }
            Widget rsInterface = widgets[opcode] = new Widget();
            rsInterface.id = opcode;
            rsInterface.parentID = parentId;
            rsInterface.type = stream.readUnsignedByte();
            rsInterface.atActionType = stream.readUnsignedByte();
            rsInterface.contentType = stream.readUShort();
            rsInterface.width = stream.readUShort();
            rsInterface.height = stream.readUShort();
            rsInterface.opacity = (byte) stream.readUnsignedByte();
            rsInterface.hoverType = stream.readUnsignedByte();
            if (rsInterface.hoverType != 0)
                rsInterface.hoverType = (rsInterface.hoverType - 1 << 8) + stream.readUnsignedByte();
            else
                rsInterface.hoverType = -1;
            int valueCompareAmt = stream.readUnsignedByte();
            if (valueCompareAmt > 0) {
                rsInterface.anIntArray245 = new int[valueCompareAmt];
                rsInterface.anIntArray212 = new int[valueCompareAmt];
                for (int idx = 0; idx < valueCompareAmt; idx++) {
                    rsInterface.anIntArray245[idx] = stream.readUnsignedByte();
                    rsInterface.anIntArray212[idx] = stream.readUShort();
                }

            }
            int indexAmt = stream.readUnsignedByte();
            if (indexAmt > 0) {
                rsInterface.valueIndexArray = new int[indexAmt][];
                for (int idx = 0; idx < indexAmt; idx++) {
                    int value = stream.readUShort();
                    rsInterface.valueIndexArray[idx] = new int[value];
                    for (int idx1 = 0; idx1 < value; idx1++)
                        rsInterface.valueIndexArray[idx][idx1] = stream.readUShort();

                }

            }
            if (rsInterface.type == 0) {
                rsInterface.drawsTransparent = false;
                rsInterface.scrollMax = stream.readUShort();
                rsInterface.isMouseoverTriggered = stream.readUnsignedByte() == 1;
                int i2 = stream.readUShort();
                rsInterface.children = new int[i2];
                rsInterface.childX = new int[i2];
                rsInterface.childY = new int[i2];
                for (int j3 = 0; j3 < i2; j3++) {
                    rsInterface.children[j3] = stream.readUShort();
                    rsInterface.childX[j3] = stream.readSignedWord();
                    rsInterface.childY[j3] = stream.readSignedWord();
                }
            }
            if (rsInterface.type == 1) {
                stream.readUShort();
                stream.readUnsignedByte();
            }
            if (rsInterface.type == 2) {
                rsInterface.inv = new int[rsInterface.width * rsInterface.height];
                rsInterface.stacks = new int[rsInterface.width * rsInterface.height];
                rsInterface.itemOpacity = new int[rsInterface.width * rsInterface.height];
                Arrays.fill(rsInterface.itemOpacity, -1);
                rsInterface.aBoolean259 = stream.readUnsignedByte() == 1;
                rsInterface.isInventoryInterface = stream.readUnsignedByte() == 1;
                rsInterface.usableItemInterface = stream.readUnsignedByte() == 1;
                rsInterface.replaceItems = stream.readUnsignedByte() == 1;
                rsInterface.invSpritePadX = stream.readUnsignedByte();
                rsInterface.invSpritePadY = stream.readUnsignedByte();
                rsInterface.spritesX = new int[20];
                rsInterface.spritesY = new int[20];
                rsInterface.sprites = new Sprite[20];
                for (int j2 = 0; j2 < 20; j2++) {
                    int k3 = stream.readUnsignedByte();
                    if (k3 == 1) {
                        rsInterface.spritesX[j2] = stream.readSignedWord();
                        rsInterface.spritesY[j2] = stream.readSignedWord();
                        String s1 = stream.readString();
                        if (streamLoader_1 != null && s1.length() > 0) {
                            int i5 = s1.lastIndexOf(",");
                            rsInterface.sprites[j2] = getSprite(Integer.parseInt(s1.substring(i5 + 1)),
                                    streamLoader_1,
                                    s1.substring(0, i5));
                        }
                    }
                }
                rsInterface.actions = new String[5];
                for (int l3 = 0; l3 < 5; l3++) {
                    rsInterface.actions[l3] = stream.readString();
                    if (rsInterface.actions[l3].length() == 0)
                        rsInterface.actions[l3] = null;
                    if (rsInterface.parentID == 3824)
                        rsInterface.actions[4] = "Buy X";
                    if (rsInterface.parentID == 3822) {
                        rsInterface.actions[4] = "Sell X";
                    }
                    if (rsInterface.parentID == 1644)
                        rsInterface.actions[2] = "Operate";
                }
            }
            if (rsInterface.type == 3)
                rsInterface.aBoolean227 = stream.readUnsignedByte() == 1;
            if (rsInterface.type == 4 || rsInterface.type == 1) {
                rsInterface.centerText = stream.readUnsignedByte() == 1;
                int k2 = stream.readUnsignedByte();
                if (textDrawingAreas != null)
                    rsInterface.textDrawingAreas = textDrawingAreas[k2];
                rsInterface.textShadow = stream.readUnsignedByte() == 1;
            }
            if (rsInterface.type == 4) {
                rsInterface.message = stream.readString()
                        .replaceAll("RuneScape", Configuration.SERVER_NAME);
                if (rsInterface.message.toLowerCase().equals("the bank of ruse")) {
                    rsInterface.message = "        The Bank of " + Configuration.SERVER_NAME;
                }
                rsInterface.aString228 = stream.readString();
            }
            if (rsInterface.type == 1 || rsInterface.type == 3 || rsInterface.type == 4)
                rsInterface.textColor = stream.readInt();
            if (rsInterface.type == 3 || rsInterface.type == 4) {
                rsInterface.anInt219 = stream.readInt();
                rsInterface.anInt216 = stream.readInt();
                rsInterface.anInt239 = stream.readInt();
            }
            if (rsInterface.type == 5) {
                rsInterface.drawsTransparent = false;
                String s = stream.readString();
                if (streamLoader_1 != null && s.length() > 0) {
                    int i4 = s.lastIndexOf(",");
                    rsInterface.disabledSprite = getSprite(Integer.parseInt(s.substring(i4 + 1)),
                            streamLoader_1,
                            s.substring(0, i4));
                }
                s = stream.readString();
                if (streamLoader_1 != null && s.length() > 0) {
                    int j4 = s.lastIndexOf(",");
                    rsInterface.enabledSprite = getSprite(Integer.parseInt(s.substring(j4 + 1)),
                            streamLoader_1,
                            s.substring(0, j4));
                }
            }
            if (rsInterface.type == 6) {
                int l = stream.readUnsignedByte();
                if (l != 0) {
                    rsInterface.mediaType = 1;
                    rsInterface.mediaID = (l - 1 << 8) + stream.readUnsignedByte();
                }
                l = stream.readUnsignedByte();
                if (l != 0) {
                    rsInterface.secondaryMediaType = 1;
                    rsInterface.secondaryMedia = (l - 1 << 8) + stream.readUnsignedByte();
                }
                l = stream.readUnsignedByte();
                if (l != 0) {
                    rsInterface.anInt257 = (l - 1 << 8) + stream.readUnsignedByte();
                } else
                    rsInterface.anInt257 = -1;
                l = stream.readUnsignedByte();
                if (l != 0)
                    rsInterface.anInt258 = (l - 1 << 8) + stream.readUnsignedByte();
                else
                    rsInterface.anInt258 = -1;
                rsInterface.modelZoom = stream.readUShort();
                rsInterface.modelRotation1 = stream.readUShort();
                rsInterface.modelRotation2 = stream.readUShort();
            }
            if (rsInterface.type == 7) {
                rsInterface.inv = new int[rsInterface.width * rsInterface.height];
                rsInterface.stacks = new int[rsInterface.width * rsInterface.height];
                rsInterface.itemOpacity = new int[rsInterface.width * rsInterface.height];
                Arrays.fill(rsInterface.itemOpacity, -1);
                rsInterface.centerText = stream.readUnsignedByte() == 1;
                int l2 = stream.readUnsignedByte();
                if (textDrawingAreas != null)
                    rsInterface.textDrawingAreas = textDrawingAreas[l2];
                rsInterface.textShadow = stream.readUnsignedByte() == 1;
                rsInterface.textColor = stream.readInt();
                rsInterface.invSpritePadX = stream.readSignedWord();
                rsInterface.invSpritePadY = stream.readSignedWord();
                rsInterface.isInventoryInterface = stream.readUnsignedByte() == 1;
                rsInterface.actions = new String[5];
                for (int k4 = 0; k4 < 5; k4++) {
                    rsInterface.actions[k4] = stream.readString();
                    if (rsInterface.actions[k4].length() == 0)
                        rsInterface.actions[k4] = null;
                }

            }
            if (rsInterface.atActionType == 2 || rsInterface.type == 2) {
                rsInterface.selectedActionName = stream.readString();
                rsInterface.spellName = stream.readString();
                rsInterface.spellUsableOn = stream.readUShort();
            }

            if (rsInterface.type == 8)
                rsInterface.message = stream.readString();

            if (rsInterface.atActionType == 1 || rsInterface.atActionType == 4 || rsInterface.atActionType == 5
                    || rsInterface.atActionType == 6) {
                rsInterface.tooltip = stream.readString();
                if (rsInterface.tooltip.length() == 0) {
                    if (rsInterface.atActionType == 1)
                        rsInterface.tooltip = "Ok";
                    if (rsInterface.atActionType == 4)
                        rsInterface.tooltip = "Select";
                    if (rsInterface.atActionType == 5)
                        rsInterface.tooltip = "Select";
                    if (rsInterface.atActionType == 6)
                        rsInterface.tooltip = "Continue";
                }
            }
        }
        cacheArchive = streamLoader;
        cacheArchive2 = streamLoader_1;
        loadCustom(textDrawingAreas);
        //printFreeInterfaceIds(25000, 32767);
        starterProgression();
        spriteCache = null;
    }

    public static void addEPToWildInter(TextDrawingArea[] textDrawingAreas) {
        Widget wild = get(197);
        if (!loadedCustom) {
            for (int i = 0; i < wild.childY.length; i++) {
                wild.childY[i] -= 12;
                wild.childX[i] -= 1;
            }
            wild.expandChildren(1);
        }

        Widget.addText(45897, "EP: 100%", textDrawingAreas, 1, 0xffff00, true, true);
        wild.child(wild.children.length - 1, 45897, 484, 284);
    }

    public static void loadCustom(TextDrawingArea[] textDrawingAreas) {
        try {
            get(8260).message = "No Forfeit";
            shopInterface();
            addEPToWildInter(textDrawingAreas);
            EquipmentTab(textDrawingAreas);
            wildernessInterface();
            questTabInterface();
            questTabInterface2();
            questTabInterface3();
            questTabInterface4();
            questTabInterface5();
            skillTabInterface2();
            upgradeInterface(textDrawingAreas);
            magicTab(textDrawingAreas);
            skillPrestigeInterface(textDrawingAreas);
            BossEventInterfaceTracker(textDrawingAreas);
            achievementsInterface();
            
            questInterface(textDrawingAreas);
            levelUpInterfaces();
            
            equipmentScreenInterface(textDrawingAreas);
            kcInterface(textDrawingAreas);
            skillCountInterface(textDrawingAreas);
            clanChatTabInterface();
            dailyRacesInterface(textDrawingAreas);
            loyaltyShop2(textDrawingAreas);
            pestControlInterfaces();
            pestRaidInterfaces();
            customCollectionLog(textDrawingAreas);
            customCombiner(textDrawingAreas);
           // customUpg(textDrawingAreas);
            npcTasksInterface(textDrawingAreas);
            exchangeShopInterface(textDrawingAreas);
            exchangeBurnInterface(textDrawingAreas);
            viewdropsinterface(textDrawingAreas);
            donationDealsInterface(textDrawingAreas);
            mysteryBoxViewer(textDrawingAreas);
            wheelOfFortune(textDrawingAreas);
            dailyRewards(textDrawingAreas);
            SacrificeExchange.load(textDrawingAreas);
          WellOfGoodWillInterface.load(textDrawingAreas);

            goodiebagInterface(textDrawingAreas);
           
            boxSpinner();
            PetUnlockInterface.load(textDrawingAreas);
            BoxViewerInterface.create();
          
            printFreeInterfaceIds(20000, 65000);
            balloonDropParty();
            ChristmasEventInterface.load(textDrawingAreas);
         
            gamblingInterface(fonts);
            raidOverlay();
            get(6401).message = "Close Window";
           if (!loadedCustom) {
                editClan(textDrawingAreas);
                friendsTabInterface(textDrawingAreas);
                ignoreTabInterface(textDrawingAreas);
                prayerTabInterface();
                quickPrayersInterface();
                curseTabInterface();
                quickCursesInterface();
                priceCheckerInterface();
                Sidebar0(textDrawingAreas);
                optionTab(textDrawingAreas);
                emoteTab();
                vidOptions(textDrawingAreas);
                opacityInterface();
                godWars(fonts);
                bountyHunterWidget(textDrawingAreas);
                hoverMenu();
                bestInSlot();          
                PlayersOnlineRetro(textDrawingAreas);
                TradingPostInterface.load();
                RaidInterface.create();
              
                BingoInterface.load(textDrawingAreas);
            }
        
        
          printFreeInterfaceIds(30000, 70000);
        } catch (Exception e) {
            e.printStackTrace();
        }


        loadedCustom = true;
    }

    private static void printFreeInterfaceIds(int start, int end) {
        int currentCount = 0;
        int longestCount = 0;
        int longestStartingIndex = 0;
        for (int i = start; i < end; i++) {
            if (widgets[i] != null) {
                if (currentCount > longestCount) {
                    longestCount = currentCount;
                    longestStartingIndex = i - longestCount;
                }
                currentCount = 0;
            } else {
                currentCount++;
            }
        }
        System.out.printf("longest count was %d (%d-%d)",
                longestCount,
                longestStartingIndex,
                longestCount + longestStartingIndex);
    }

    /**
     * @Author Suic
     */

    public static void customCollectionLog(TextDrawingArea[] tda) {
        final int STARTING_POINT = 30360;
        Widget main = addInterface(STARTING_POINT);
        addTransparentSpriteWSpriteLoader(STARTING_POINT + 1, 1261, 250);
        // addSpriteLoader(STARTING_POINT + 1, 1261);
        addHoverButtonWSpriteLoader(STARTING_POINT + 2,
                1396,
                91,
                35,
                "Search NPC",
                -1,
                STARTING_POINT + 3,
                1);
        addHoveredImageWSpriteLoader(STARTING_POINT + 3, 1397, 91, 35, STARTING_POINT + 4);
        addText(STARTING_POINT + 5, "List of npcs", tda, 1, ColorConstant.RS_YELLOW, false, true);
        addText(STARTING_POINT + 6, "Search NPC", tda, 2, ColorConstants.ORANGE, false, true);
        Interface.addNPC(STARTING_POINT + 7, STARTING_POINT + 7, 131, 2400, false);
        addText(STARTING_POINT + 8,
                "Total killcount",
                tda,
                1,
                ColorConstant.RS_YELLOW,
                false,
                true);
        addText(STARTING_POINT + 9, "Killcount: 159", tda, 0, ColorConstants.ORANGE, false, true);
        addText(STARTING_POINT + 10,
                "Collection Log",
                tda,
                1,
                ColorConstant.RS_YELLOW,
                false,
                true);
        addCloseButtonSmall(STARTING_POINT + 11, STARTING_POINT + 12, STARTING_POINT + 13);
        addText(STARTING_POINT + 14, "Collection Log", tda, 2, ColorConstants.ORANGE, false, true);
        addToItemGroup(STARTING_POINT + 15, 4, 5, 6, 6, true, null, null, null);
        main.totalChildren(14);
        main.child(0, STARTING_POINT + 1, 14, 22);
        main.child(1, STARTING_POINT + 2, 205, 255);
        main.child(2, STARTING_POINT + 3, 205, 255);
        main.child(3, STARTING_POINT + 5, 65, 65);
        main.child(4, STARTING_POINT + 6, 210, 265);
        main.child(5, STARTING_POINT + 7, 158, 60);
        main.child(6, STARTING_POINT + 8, 215, 200);
        main.child(7, STARTING_POINT + 9, 220, 215);
        main.child(8, STARTING_POINT + 10, 367, 65);
        main.child(9, STARTING_POINT + 11, 468, 32);
        main.child(10, STARTING_POINT + 12, 468, 32);
        main.child(11, STARTING_POINT + 14, 214, 32);
        main.child(12, STARTING_POINT + 30, 5, 85);
        main.child(13, STARTING_POINT + 15, 335, 90);

        Widget scroll = addInterface(STARTING_POINT + 30);
        scroll.totalChildren(300);
        scroll.width = 152;
        scroll.height = 206;
        scroll.scrollMax = 3000;

        int spriteY = 0;
        for (int i = 0; i < 150; i++) {
            addSpriteLoader(STARTING_POINT + 31 + i, i % 2 != 0 ? 1259 : 1260);
            scroll.child(i, STARTING_POINT + 31 + i, 19, spriteY);
            spriteY += 22;
        }
        int textY = 4;
        for (int i = 0; i < 150; i++) {
            Interface.addHoverableText(STARTING_POINT + 200 + i,
                    "",
                    "Select",
                    tda,
                    1,
                    false,
                    true,
                    110,
                    ColorConstants.ORANGE,
                    ColorConstants.WHITE);
            scroll.child(150 + i, STARTING_POINT + 200 + i, 23, textY);
            textY += 22;
        }

    }

    private static void hoverMenu() {
        final int STARTING_POINT = 30730;
        Widget main = addInterface(STARTING_POINT);
        main.totalChildren(3);
        addOutlinedColorBox(STARTING_POINT + 1, 0x1a1714, 155, 100, 165);
        main.child(0, STARTING_POINT + 1, 0, 0);
        addTextComponent(STARTING_POINT + 2,
                "Prize key",
                fonts,
                0,
                ColorConstants.RS_ORANGE,
                false,
                true,
                0,
                0);
        main.child(1, STARTING_POINT + 2, 4, 2);
        addTextComponent(STARTING_POINT + 3,
                "@whi@Use on a @gre@mystery chest@whi@ for a\\n\\n@whi@guaranteed rare reward.\\n\\n@whi@Also increases chance of a\\n\\n @whi@'very rare' items!",
                fonts,
                0,
                ColorConstants.RS_ORANGE,
                false,
                true,
                0,
                0);
        main.child(2, STARTING_POINT + 3, 4, 16);
    }

    public static void addOutlinedColorBox(int id, int color, int width, int height, int transparency) {
        Widget tab = addInterface(id);
        tab.width = width;
        tab.height = height;
        tab.fillColor = color;
        tab.type = 19;
        tab.opacity = transparency;
        tab.contentType = 0;
    }

    public static Widget addTextComponent(int id, String text, TextDrawingArea tda[], int idx, int color,
                                          boolean center, boolean shadow, int width, int height) {
        Widget tab = addTabInterface(id);
        tab.parentID = id;
        tab.id = id;
        tab.type = 4;
        tab.atActionType = 0;
        tab.width = width;
        tab.height = height;
        tab.contentType = 0;
        tab.opacity = 0;
        tab.hoverType = -1;
        tab.centerText = center;
        tab.textShadow = shadow;
        tab.textDrawingAreas = tda[idx];
        tab.message = text;
        tab.aString228 = "";
        tab.textColor = color;
        // tab.textColor = 0;
        // tab.disabledMouseOverColor = 0;
        // tab.enabledMouseOverColor = 0;
        return tab;
    }
   /* public static void BossEventInterfaceTracker(TextDrawingArea[] tda) {
    	Widget tab = Widget.addInterface(37400);
    	Widget.addSprite(37401, 1264);
    	Widget.addText(37402, "Daily Boss Event Task", tda, 2, ColorConstants.GOLD, false, true);
    	Widget.addText(37403, "Information", tda, 1, ColorConstants.GOLD, false, true);
    	Widget.addText(37404, "kill-count: 4", tda, 0, ColorConstants.ORANGE, false, true);

    	Widget.addText(37405, "Rewards", tda, 1, ColorConstants.GOLD, false, true);
    	Widget.addText(37406, "Rare Drop Scroll", tda, 0, ColorConstants.ORANGE, false, true);

    	Widget.addText(37407, "Boss", tda, 1, ColorConstants.GOLD, false, true);
    	Widget.addText(37408, "NPC Information", tda, 1, ColorConstants.GOLD, false, true);

    	Widget.addText(37409, "- N/A", tda, 0, ColorConstants.ORANGE, false, true);
    	Widget.addText(37410, "- Combat Lvl: N/A", tda, 0, ColorConstants.ORANGE, false, true);
    	Widget.addText(37411, "- Health: N/A", tda, 0, ColorConstants.ORANGE, false, true);
    	Widget.addText(37412, "- Max Hit: N/A", tda, 0, ColorConstants.ORANGE, false, true);
    	Widget.addText(37413, "- Weakness: Melee, Stab", tda, 0, ColorConstants.ORANGE, false, true);
		// RSInterface.addText(37414, "- Attack: 10", tda, 0, ClientConstants.ORANGE,
		// false, true);
    	Widget.addText(37415, "- Task Amount: N/A", tda, 0, ColorConstants.ORANGE, false, true);
    	Widget.npc(37416, 37400, 1691, 500, true); // interfaceId, parentId, npcId, zoom, rotate
		Widget.drawNpcOnInterface(37416, 1691, 500); // it should show npc 100 regardless you using packet or not.
															// when you open interface npc 100 should pop up..
	
		Widget.addText(37417, "", tda, 0, ColorConstants.ORANGE, false, true);
		Widget.itemGroup(37418, 1, 1, 1, 1);
		Widget.addText(37420, "Note: First three to\\nComplete Task wins", tda, 0, ColorConstants.RED, false,
				true);
		Widget.addHoverButton(37421, 1265, 88, 36, "Teleport", -1, 37422, 1);
		Widget.addHoveredButton(37422, 1266, 88, 36, 37423);
		Widget.addText(37424, "Teleport", tda, 2, ColorConstants.GOLD, false, true);
		Widget.addText(37425, "- Amount Left: N/A", tda, 0, ColorConstants.ORANGE, false, true);

		Widget.addHoverButton(37426, 1238, 16, 16, "Close", 250, 37427, 3);
		Widget.addHoveredButton(37427, 1239, 16, 16, 37428);

		Widget.setChildren(24, tab);
		tab.child(0, 37401, 68, 25);
		tab.child(1, 37402, 178, 50 - 13);
		tab.child(2, 37403, 130, 230 - 13);
		tab.child(3, 37404, 117, 246 - 13);
		tab.child(4, 37405, 337, 230 - 13);
		tab.child(5, 37406, 337 - 13, 246 - 13);

		tab.child(6, 37407, 103, 78 - 13);
		tab.child(7, 37408, 282, 78 - 13);
		tab.child(8, 37416, 95, 105 - 13);

		tab.child(9, 37409, 260, 95 - 13);
		tab.child(10, 37410, 260, 110 - 13);
		tab.child(11, 37411, 260, 125 - 13);
		tab.child(12, 37412, 260, 140 - 13);
		tab.child(13, 37413, 260, 155 - 13);
		tab.child(14, 37415, 260, 170 - 13);
		tab.child(15, 37417, 260, 190 - 13);
		tab.child(16, 37418, 255, 230 - 13);
		tab.child(17, 37420, 260, 200 - 13);

		tab.child(18, 37421, 209, 269 - 13);
		tab.child(19, 37422, 209, 269 - 13);
		tab.child(20, 37424, 227, 280 - 13);
		tab.child(21, 37425, 260, 185 - 13);

		tab.child(22, 37426, 409, 37);
		tab.child(23, 37427, 409, 37);

	}
  

*/
	public static void loyaltyShop2(TextDrawingArea[] tda) {
        Widget rsi = addTabInterface(43950);
        int child1 = 43_951;

        Interface.addSprite(child1++, 357);
        Interface.addText(child1++, "Loyalty Titles", 0xFE972F, true, true, 0, tda, 3, 0, 1, 1);
        Widget.addCloseButton(child1++, child1++, child1++);

        // Scroll
        Widget scroll = addInterface(child1++);
        scroll.width = 336;
        scroll.height = 230 - 8;

        int child4 = child1;

        int titles = 50;
        int columns = 4;
        for (int i = 0; i < titles; i++) {
            Interface.addText(child1++,
                    "LoyaltyTitle" + i,
                    0xFE972F,
                    false,
                    true,
                    0,
                    tda,
                    2,
                    0,
                    1,
                    1);
            Interface.addText(child1++, "1,000,000", 0xFE972F, true, true, 0, tda, 0, 0, 1, 1);
            Interface.addText(child1++, "@red@Locked", 0xFE972F, true, true, 0, tda, 0, 0, 1, 1);

            Interface.addClickableText(child1++,
                    "Purchase",
                    "Purchase Title",
                    tda,
                    0,
                    0xFE972F,
                    true,
                    true,
                    50,
                    12);
        }

        int child5 = child4;
        int child6 = 0;
        scroll.setChildren(titles * columns);

        for (int i = 0; i < titles; i++) {
            scroll.child(child6++, child5++, 12, 4 + (i * 26));
            scroll.child(child6++, child5++, 12 + 140, 4 + 2 + (i * 26));
            scroll.child(child6++, child5++, 12 + 140 + 68, 4 + 2 + (i * 26));

            scroll.child(child6++, child5++, 12 + 252, 4 + 2 + (i * 26));
        }

        int child7 = child1;
        Interface.addText(child1++, "Title", 0xFE972F, true, true, 0, tda, 0, 0, 1, 1);
        Interface.addText(child1++, "Cost", 0xFE972F, true, true, 0, tda, 0, 0, 1, 1);
        Interface.addText(child1++, "Status", 0xFE972F, true, true, 0, tda, 0, 0, 1, 1);

        rsi.setChildren(5 + 3);
        int child2 = 43_951;
        int child3 = 0;
        int x = 71;
        int y = 25;

        rsi.child(child3++, child2++, x, y);
        rsi.child(child3++, child2++, x + 184, y + 6);
        rsi.child(child3++, child2++, x + 340, y + 6);
        rsi.child(child3++, child2++, x + 340, y + 6);
        child2++;
        rsi.child(child3++, child2++, x + 6, y + 36 + 8 + 8);

        rsi.child(child3++, child7++, x + 30, y + 38);
        rsi.child(child3++, child7++, x + 160, y + 38);
        rsi.child(child3++, child7++, x + 226, y + 38);
    }

    public static void achievementsInterface() {
    	
        Widget tab = addTabInterface(37000);
        Widget scroll = addTabInterface(36999);
        addText(37001, "Achievements", fonts, 0, ColorConstants.WHITE, false, true);
        addSpriteLoader(37002, 722);//
        addText(37003, "", fonts, 0, ColorConstants.SNOW_WHITE, false, true);
  addSpriteLoader(37003, 29108);
        addSpriteLoader(37004, 722);
        tab.totalChildren(10);
        tab.child(0, 37001, 20, 35+216);
        tab.child(1, 37002, 0, 23+3);
        tab.child(2, 37003,4, 25+4);
        tab.child(3, 37004, 0, 249);
        tab.child(4, 36999, 0, 25+7);
    //    Interface.addButton(39154, 1611, "Achievement tab");
        addHoverableSprite(39154, 1611, 1617, true, "Achievement tab");

        tab.child(5, 39154, 110, 6);

     //   Interface.addButton(45017, 1614, "Donator tab");
        addHoverableSprite(45017, 1614, 1620, true, "Donator tab");
        tab.child(6, 45017, 80,6);
  //      Interface.addButton(45018, 1616, "Tools tab");
        addHoverableSprite(45018, 1616, 1618, true, "Tools tab");
        tab.child(7, 45018, 50, 6);
   //     Interface.addButton(45019, 1610, "Retro tab");
        addHoverableSprite(45019, 1610, 1619, true, "Maxscape tab");

        tab.child(8, 45019, 20, 6);
        addHoverableSprite(45020, 1623, 1624, true, "Spawn tab");
        tab.child(9, 45020, 110+30, 6);
       

       // Interface.addButton(36998, 444, "Swap to Quests");
        //tab.child(5, 36998, 155, 3);

        scroll.totalChildren(111);
        scroll.width = 174;
        scroll.height = 224-7;
        scroll.scrollMax = 1900-250;

        /** TEXT **/
        int k = 0;
        int y = 6+5;
        for (int i = 37005; i < 37116; i++) {
            scroll.child(k, i, 6, y);
            y += 16;
            k++;
            addClickableText(i, "test", "Select", fonts, 0, 0xFF8900, 130, 13);
        }
    }

    public static void addTooltip(int id, String text) {
        Widget rsinterface = addTabInterface(id);
        rsinterface.parentID = id;
        rsinterface.type = 0;
        rsinterface.isMouseoverTriggered = true;
        rsinterface.hoverType = -1;
        addTooltipBox(id + 1, text);
        rsinterface.totalChildren(1);
        rsinterface.child(0, id + 1, 0, 0);
    }

    /*
     * Wilderness interface
     */
    private static void wildernessInterface() {
        Widget tab = Widget.addTabInterface(25347);
        tab.totalChildren(/* 8 */1);
        /*
         * addTransparentSpriteWSpriteLoader(25348, 742, 150); addText(25349, "Target:",
         * fonts, 0, 0xCCCBCB, true, true); addText(25350, "None", fonts, 0, 0xCCCBCB,
         * true, true); addText(25351, "Wilderness Level:", fonts, 0, 0xCCCBCB, false,
         * true); addText(25352, "18", fonts, 0, 0xCCCBCB, true, true); addText(25353,
         * "Target Percentage:", fonts, 0, 0xCCCBCB, false, true); addText(25354, "99%",
         * fonts, 0, 0xCCCBCB, true, true);
         */
        addText(25355, "Levels: 114 - 126", fonts, 1, 0xff9040, false, true);
        /*
         * tab.child(0, 25348, 334, 2); tab.child(1, 25349, 356, 10); tab.child(2,
         * 25350, 445, 10); tab.child(3, 25351, 340, 28); tab.child(4, 25352, 492, 28);
         * tab.child(5, 25353, 340, 46); tab.child(6, 25354, 492, 46);
         */
        tab.child(/* 7 */0, 25355, 411, 315);
    }

    public static void addClickableText(int id, String text, String tooltip, TextDrawingArea tda[], int idx, int color,
                                        int width, int height) {
        Widget Tab = addTabInterface(id);
        Tab.parentID = id;
        Tab.id = id;
        Tab.type = 4;
        Tab.atActionType = 1;
        Tab.width = width;
        Tab.height = height;
        Tab.contentType = 0;
        Tab.hoverType = 0;
        // Tab.mOverInterToTrigger = -1;
        Tab.centerText = false;
        Tab.textShadow = true;
        // Tab.enabledText = true;
        Tab.textDrawingAreas = tda[idx];
        Tab.message = text;
        Tab.tooltip = tooltip;
        // Tab.aString228 = "";
        Widget.textColor(id, color);
    }

    public static void addClanChatListTextWithOptions(int id, String text, TextDrawingArea tda[], int idx, int color,
                                                      int width, int height, int memberOptions) {
        Widget clanChatMember = addTabInterface(id);
        clanChatMember.parentID = id;
        clanChatMember.id = id;
        clanChatMember.type = 4;
        clanChatMember.atActionType = 1;
        clanChatMember.width = width;
        clanChatMember.height = height;
        clanChatMember.contentType = 0;
        clanChatMember.hoverType = 0;
        clanChatMember.centerText = false;
        clanChatMember.textDrawingAreas = tda[idx];
        clanChatMember.message = text;
        Widget.textColor(id, color);

        String s = clanChatMember.message;
        if (memberOptions == 2) {
            clanChatMember.actions = new String[]{"Promote to Recruit @or1@" + s, "Promote to Corporal @or1@" + s,
                    "Promote to Sergeant @or1@" + s, "Promote to Lieutenant @or1@" + s, "Promote to Captain @or1@" + s,
                    "Promote to General @or1@" + s, "Demote @or1@" + s, "Kick @or1@" + s};
        } else if (memberOptions == 1) {
            clanChatMember.actions = new String[]{"Kick @or1@" + s};
        }

    }

    public static void bountyHunterWidget(TextDrawingArea[] tda) {
        Widget widget = addInterface(28000);
        Interface.addHDSprite(28001, "bh_1");
        addText(28003, "Target:", tda, 0, 0xFFFF00, false, true);
        addText(28004, "Jason", tda, 1, 0xFFFFFF, true, true);
        addText(28005, "Lvl 1-4, Cmb 70", tda, 0, 0xCC0000, true, true);
        addText(28006, "Wealth: V. Low", tda, 0, 0xFFFF00, true, true);
        addButtonWSpriteLoader(28007, 1027, "Next Target", 20, 20);
        addText(28008, "---", tda, 0, 0xFFFF00, true, true);
        setChildren(17, widget);
        setBounds(28001, 320, 45, 0, widget);
        setBounds(28090, 321, 46, 1, widget);
        setBounds(28003, 440, 48, 2, widget);
        setBounds(28004, 458, 61, 3, widget);
        setBounds(28005, 458, 77, 4, widget);
        setBounds(28006, 365, 77, 5, widget);
        setBounds(28030, 355, 55, 6, widget);
        setBounds(28032, 355, 55, 7, widget);
        setBounds(28034, 355, 55, 8, widget);
        setBounds(28036, 355, 55, 9, widget);
        setBounds(28038, 355, 55, 10, widget);
        setBounds(28040, 355, 55, 11, widget);
        setBounds(28020, 0, 35, 12, widget);
        setBounds(28070, 0, 35, 13, widget);
        setBounds(28007, 483, 44, 14, widget);
        setBounds(28095, 400, 63, 15, widget);
        setBounds(28008, 336, 70, 16, widget);

        Widget sprite;
        int imageId = 2;
        for (int i = 0; i < 12; i += 2) {
            sprite = addInterface(28030 + i);
            Interface.addHDSprite(28031 + i, "bh_" + imageId++);
            setChildren(1, sprite);
            setBounds(28031 + i, 0, 0, 0, sprite);
        }

        Widget statistics = addInterface(28020);
        setChildren(9, statistics);
        Interface.addHDSprite(28021, "bh_0");
        addText(28022, "Current  Record", tda, 0, 0xFFFF00, false, true);
        addText(28023, "Rogue:", tda, 0, 0xFFFF00, false, true);
        addText(28024, "Hunter:", tda, 0, 0xFFFF00, false, true);
        addText(28025, "1", tda, 0, 0xFFFF00, true, true);
        addText(28026, "2", tda, 0, 0xFFFF00, true, true);
        addText(28027, "3", tda, 0, 0xFFFF00, true, true);
        addText(28028, "4", tda, 0, 0xFFFF00, true, true);
        Interface.addHDSprite(28029, "bh_8");

        setBounds(28021, 340, 58, 0, statistics);
        setBounds(28022, 420, 60, 1, statistics);
        setBounds(28023, 375, 73, 2, statistics);
        setBounds(28024, 375, 87, 3, statistics);
        setBounds(28025, 440, 73, 4, statistics);
        setBounds(28026, 440, 87, 5, statistics);
        setBounds(28027, 481, 73, 6, statistics);
        setBounds(28028, 481, 87, 7, statistics);
        setBounds(28029, 347, 74, 8, statistics);

        Widget timerWidget = addInterface(28070);
        Interface.addHDSprite(28071, "bh_10");
        addText(28072, "0:59", tda, 0, 0xff9040, true, true);
        setChildren(2, timerWidget);
        setBounds(28071, 293, 10, 0, timerWidget);
        setBounds(28072, 307, 27, 1, timerWidget);

        Widget tierWidget = addInterface(28090);
        Interface.addSingleItemContainer(28091, null, 42747, 1, 75);
        setChildren(1, tierWidget);
        setBounds(28091, 0, 0, 0, tierWidget);

        Widget skullWidget = addInterface(28095);
        addSpriteLoader(28096, 1024);
        setChildren(1, skullWidget);
        setBounds(28096, 0, 0, 0, skullWidget);

    }

    public static void populateItemContainer(int id, int itemId, int itemAmount) {
        Widget parent = widgets[id];

        for (int index = 0; index < parent.inv.length; index++) {
            parent.inv[index] = itemId;
            parent.stacks[index] = itemAmount;
        }
    }

    public static void vidOptions(TextDrawingArea tda[]) {
        Widget tab = addTabInterface(40030);
        int i = 0;
        byte byte0 = 2;
        addOptionSprite(40042, 375, 375);
        addHoverButton(40039, CLOSE_BUTTON, CLOSE_BUTTON, 16, 16, "Close Window", 0, 40040, 1);
        addHoveredButton(40040, CLOSE_BUTTON_HOVER, CLOSE_BUTTON_HOVER, 16, 16, 40027);
        addText(40041, "Game Settings", tda, 2, 0xff9b00, true, true);

        addConfigButton(906, 904, 387, 388, 32, 16, "Dark", 1, 5, 166);
        addConfigButton(908, 904, 389, 390, 32, 16, "Normal", 2, 5, 166);
        addConfigButton(910, 904, 391, 392, 32, 16, "Bright", 3, 5, 166);
        addConfigButton(912, 904, 393, 394, 32, 16, "Very Bright", 4, 5, 166);

        addConfigButton(941, 904, 395, 396, 26, 16, "Volume: 0", 4, 5, 169);
        addConfigButton(942, 904, 397, 398, 26, 16, "Volume: 1", 3, 5, 169);
        addConfigButton(943, 904, 399, 400, 26, 16, "Volume: 2", 2, 5, 169);
        addConfigButton(944, 904, 401, 402, 26, 16, "Volume: 3", 1, 5, 169);
        addConfigButton(945, 904, 403, 404, 24, 16, "Volume: 4", 0, 5, 169);

        addOptionSprite(40036, 377, 377);
        addOptionSprite(40037, 379, 379);

        addHoverButton(40043, 405, 405, 50, 39, "Fixed", 0, 40044, 1);
        addHoveredButton(40044, 406, 406, 50, 39, 40045);
        addHoverButton(40046, 407, 407, 50, 39, "Resizable", 0, 40047, 1);
        addHoveredButton(40047, 408, 408, 50, 39, 40048);
        addHoverButton(40049, 409, 409, 50, 39, "Fullscreen", 0, 40050, 1);
        addHoveredButton(40050, 410, 410, 50, 39, 40051);

        tab.totalChildren(25);
        tab.child(0, 40042, 25, 75 + byte0);
        tab.child(1, 906, 35, 140 + byte0);
        tab.child(2, 908, 61, 140 + byte0);
        tab.child(3, 910, 87, 140 + byte0);
        tab.child(4, 912, 113, 140 + byte0);

        tab.child(5, 40036, 75, 105);

        tab.child(6, 40039, 450, 80);
        tab.child(7, 40040, 450, 80);
        tab.child(8, 40041, 250, 80);

        tab.child(9, 40043, 165, 115);
        tab.child(10, 40044, 165, 115);
        tab.child(11, 40046, 220, 115);
        tab.child(12, 40047, 220, 115);
        tab.child(13, 40049, 275, 115);
        tab.child(14, 40050, 275, 115);

        tab.child(15, 40037, 390, 105);

        tab.child(16, 941, 340, 140 + byte0);
        tab.child(17, 942, 366, 140 + byte0);
        tab.child(18, 943, 392, 140 + byte0);
        tab.child(19, 944, 418, 140 + byte0);
        tab.child(20, 945, 444, 140 + byte0);

        tab.child(21, 35560, 40, 180);
        tab.child(22, 35580, 105, 180);
        tab.child(23, 35610, 208, 180);
        tab.child(24, 35640, 310, 180);
    }

    private static void priceCheckerInterface() {
        Widget rsi = addTabInterface(42000);
        final String[] options = {"Remove 1", "Remove 5", "Remove 10", "Remove All", "Remove X"};
        addSpriteLoader(18245, 871);
        addCloseButton(18247, 18535, 18536);
        addItemOnInterface(18246, 4393, options);
        rsi.totalChildren(88);
        rsi.child(0, 18245, 10, 20);// was 10 so + 10
        rsi.child(1, 18246, 100, 50);
        rsi.child(2, 18247, 472, 21);
        addText(18248, "", fonts, 0, 0xFFFFFF, true, true);
        rsi.child(3, 18248, 472, 23);
        addText(18350, "Total value:", fonts, 0, 0xFFFFFF, false, true);
        rsi.child(4, 18350, 225, 295); // Open Text
        addText(18351, "0", fonts, 0, 0xFFFFFF, true, true);
        rsi.child(5, 18351, 251, 306);
        addText(18352, "", fonts, 0, 0xFFFFFF, false, true);
        rsi.child(6, 18352, 120, 150);
        addText(18353, "", fonts, 0, 0xFFFFFF, true, true);
        rsi.child(7, 18353, 120, 85);
        addText(18354, "", fonts, 0, 0xFFFFFF, true, true);
        rsi.child(8, 18354, 120, 95);
        addText(18355, "", fonts, 0, 0xFFFFFF, true, true);
        rsi.child(9, 18355, 120, 105);
        addText(18356, "", fonts, 0, 0xFFFFFF, true, true);
        rsi.child(10, 18356, 190, 85);
        addText(18357, "", fonts, 0, 0xFFFFFF, true, true);
        rsi.child(11, 18357, 190, 95);
        addText(18358, "", fonts, 0, 0xFFFFFF, true, true);
        rsi.child(12, 18358, 190, 105);
        addText(18359, "", fonts, 0, 0xFFFFFF, true, true);
        rsi.child(13, 18359, 260, 85);
        addText(18360, "", fonts, 0, 0xFFFFFF, true, true);
        rsi.child(14, 18360, 260, 95);
        addText(18361, "", fonts, 0, 0xFFFFFF, true, true);
        rsi.child(15, 18361, 260, 105);
        addText(18362, "", fonts, 0, 0xFFFFFF, true, true);
        rsi.child(16, 18362, 330, 85);
        addText(18363, "", fonts, 0, 0xFFFFFF, true, true);
        rsi.child(17, 18363, 330, 95);
        addText(18364, "", fonts, 0, 0xFFFFFF, true, true);
        rsi.child(18, 18364, 330, 105);
        addText(18365, "", fonts, 0, 0xFFFFFF, true, true);
        rsi.child(19, 18365, 400, 85);
        addText(18366, "", fonts, 0, 0xFFFFFF, true, true);
        rsi.child(20, 18366, 400, 95);
        addText(18367, "", fonts, 0, 0xFFFFFF, true, true);
        rsi.child(21, 18367, 400, 105);
        addText(18368, "", fonts, 0, 0xFFFFFF, true, true);
        rsi.child(22, 18368, 120, 145);
        addText(18369, "", fonts, 0, 0xFFFFFF, true, true);
        rsi.child(23, 18369, 120, 155);
        addText(18370, "", fonts, 0, 0xFFFFFF, true, true);
        rsi.child(24, 18370, 120, 165);
        addText(18371, "", fonts, 0, 0xFFFFFF, true, true);
        rsi.child(25, 18371, 190, 145);
        addText(18372, "", fonts, 0, 0xFFFFFF, true, true);
        rsi.child(26, 18372, 190, 155);
        addText(18373, "", fonts, 0, 0xFFFFFF, true, true);
        rsi.child(27, 18373, 190, 165);
        addText(18374, "", fonts, 0, 0xFFFFFF, true, true);
        rsi.child(28, 18374, 260, 145);
        addText(18375, "", fonts, 0, 0xFFFFFF, true, true);
        rsi.child(29, 18375, 260, 155);
        addText(18376, "", fonts, 0, 0xFFFFFF, true, true);
        rsi.child(30, 18376, 260, 165);
        addText(18377, "", fonts, 0, 0xFFFFFF, true, true);
        rsi.child(31, 18377, 330, 145);
        addText(18378, "", fonts, 0, 0xFFFFFF, true, true);
        rsi.child(32, 18378, 330, 155);
        addText(18379, "", fonts, 0, 0xFFFFFF, true, true);
        rsi.child(33, 18379, 330, 165);
        addText(18380, "", fonts, 0, 0xFFFFFF, true, true);
        rsi.child(34, 18380, 400, 145);
        addText(18381, "", fonts, 0, 0xFFFFFF, true, true);
        rsi.child(35, 18381, 400, 155);
        addText(18382, "", fonts, 0, 0xFFFFFF, true, true);
        rsi.child(36, 18382, 400, 165);
        addText(18383, "", fonts, 0, 0xFFFFFF, true, true);
        rsi.child(37, 18383, 120, 205);
        addText(18384, "", fonts, 0, 0xFFFFFF, true, true);
        rsi.child(38, 18384, 120, 215);
        addText(18385, "", fonts, 0, 0xFFFFFF, true, true);
        rsi.child(39, 18385, 120, 225);
        addText(18386, "", fonts, 0, 0xFFFFFF, true, true);
        rsi.child(40, 18386, 190, 205);
        addText(18387, "", fonts, 0, 0xFFFFFF, true, true);
        rsi.child(41, 18387, 190, 215);
        addText(18388, "", fonts, 0, 0xFFFFFF, true, true);
        rsi.child(42, 18388, 190, 225);
        addText(18389, "", fonts, 0, 0xFFFFFF, true, true);
        rsi.child(43, 18389, 260, 205);
        addText(18390, "", fonts, 0, 0xFFFFFF, true, true);
        rsi.child(44, 18390, 260, 215);
        addText(18391, "", fonts, 0, 0xFFFFFF, true, true);
        rsi.child(45, 18391, 260, 225);
        addText(18392, "", fonts, 0, 0xFFFFFF, true, true);
        rsi.child(46, 18392, 330, 205);
        addText(18393, "", fonts, 0, 0xFFFFFF, true, true);
        rsi.child(47, 18393, 330, 215);
        addText(18394, "", fonts, 0, 0xFFFFFF, true, true);
        rsi.child(48, 18394, 330, 225);
        addText(18395, "", fonts, 0, 0xFFFFFF, true, true);
        rsi.child(49, 18395, 400, 205);
        addText(18396, "", fonts, 0, 0xFFFFFF, true, true);
        rsi.child(50, 18396, 400, 215);
        addText(18397, "", fonts, 0, 0xFFFFFF, true, true);
        rsi.child(51, 18397, 400, 225);
        addText(18398, "", fonts, 0, 0xFFFFFF, true, true);
        rsi.child(52, 18398, 120, 260);
        addText(18399, "", fonts, 0, 0xFFFFFF, true, true);
        rsi.child(53, 18399, 120, 270);
        addText(18400, "", fonts, 0, 0xFFFFFF, true, true);
        rsi.child(54, 18400, 120, 280);
        addText(18401, "", fonts, 0, 0xFFFFFF, true, true);
        rsi.child(55, 18401, 190, 260);
        addText(18402, "", fonts, 0, 0xFFFFFF, true, true);
        rsi.child(56, 18402, 190, 270);
        addText(18403, "", fonts, 0, 0xFFFFFF, true, true);
        rsi.child(57, 18403, 190, 280);
        addText(18404, "", fonts, 0, 0xFFFFFF, true, true);
        rsi.child(58, 18404, 260, 260);
        addText(18405, "", fonts, 0, 0xFFFFFF, true, true);
        rsi.child(59, 18405, 260, 270);
        addText(18406, "", fonts, 0, 0xFFFFFF, true, true);
        rsi.child(60, 18406, 260, 280);
        addText(18407, "", fonts, 0, 0xFFFFFF, true, true);
        rsi.child(61, 18407, 330, 260);
        addText(18408, "", fonts, 0, 0xFFFFFF, true, true);
        rsi.child(62, 18408, 330, 270);
        addText(18409, "", fonts, 0, 0xFFFFFF, true, true);
        rsi.child(63, 18409, 330, 280);
        addText(18410, "", fonts, 0, 0xFFFFFF, true, true);
        rsi.child(64, 18410, 400, 260);
        addText(18411, "", fonts, 0, 0xFFFFFF, true, true);
        rsi.child(65, 18411, 400, 270);
        addText(18412, "", fonts, 0, 0xFFFFFF, true, true);
        rsi.child(66, 18412, 400, 280);
        addText(18413, "", fonts, 0, 0xFFFFFF, true, true);
        rsi.child(67, 18413, 260, 155);
        /**
         * First row of items
         */
        int child = 68;
        int x = 170;
        for (int i = 18500; i <= 18503; i++) {
            addItemOnInterface(i, 4393, options);
            rsi.child(child, i, x, 50);
            child++;
            x += 70;
        }
        /**
         * Second row of items
         */
        child = 72;
        x = 100;
        for (int i = 0; i <= 4; i++) {
            addItemOnInterface(18504 + i, 4393, options);
            rsi.child(child, 18504 + i, x, 110);
            child++;
            x += 70;
        }
        /*
         * Third row of items
         */
        child = 77;
        x = 100;
        for (int i = 0; i <= 4; i++) {
            addItemOnInterface(18509 + i, 4393, options);
            rsi.child(child, 18509 + i, x, 170);
            child++;
            x += 70;
        }
        /**
         * Fourth row of items
         */
        child = 82;
        x = 100;
        for (int i = 0; i <= 4; i++) {
            addItemOnInterface(18514 + i, 4393, options);
            rsi.child(child, 18514 + i, x, 230);
            child++;
            x += 70;
        }
        rsi.child(87, 18535, 472, 21);
    }

    private static void starterProgression() { // can u open sprite packer and load ur cache
        //System.out.println("Loading Starter progression");
        final int STARTING_POINT = 27000;
        Widget main = addInterface(STARTING_POINT);
        main.totalChildren(6);
        addTransparentSpriteWSpriteLoader(STARTING_POINT + 1, 1271, 190);
        //addSpriteLoader(STARTING_POINT + 1, 1444);
        main.child(0, STARTING_POINT + 1, 120, 275 - 20);
        addTextComponent(STARTING_POINT + 2,
                "Completion rewards",
                fonts,
                0,
                ColorConstants.ORANGE,
                true,
                false,
                1,
                1);
        main.child(1, STARTING_POINT + 2, 340, 281 - 20);
        addTextComponent(STARTING_POINT + 3,
                "NpcName",
                fonts,
                2,
                ColorConstants.ORANGE,
                true,
                true,
                1,
                1);
        main.child(2, STARTING_POINT + 3, 204, 281 - 20);
        addToItemGroup(STARTING_POINT + 4, 3, 2, 4, 0, false, null, null, null);
        main.child(3, STARTING_POINT + 4, 285, 297 - 20);
        addProgressBar(STARTING_POINT + 5, 155, 25, 35, 0xFF0000, 0x276b23);
        main.child(4, STARTING_POINT + 5, 127, 299 - 20);
        addTextComponent(STARTING_POINT + 6, "4% (1/25)", fonts, 0, 16777215, false, true, 0, 0);
        main.child(5, STARTING_POINT + 6, 190, 306 - 20);

    }

    public static void addProgressBar(int id, int width, int height, int currentPercent, int firstColor, int secondColor) {
        Widget rsi = addInterface(id);
        rsi.type = 287;
        rsi.width = width;
        rsi.height = height;
        rsi.progress = currentPercent;
        rsi.firstColor = firstColor;
        rsi.secondColor = secondColor;
    }
   
    public int progress;
    public int firstColor;
    public int secondColor;

    private static void customCombiner(TextDrawingArea[] tda) {
        final int STARTING_POINT = 30330;
        Widget main = addInterface(STARTING_POINT);
        Widget.addTransparentSpriteWSpriteLoader(STARTING_POINT + 1, 1268, 250);
        //	addSpriteLoader(STARTING_POINT + 1, 1268);
        addHoverButtonWSpriteLoader(STARTING_POINT + 2,
                1402,
                127,
                34,
                "Combine item",
                -1,
                STARTING_POINT + 3,
                1);
        addHoveredImageWSpriteLoader(STARTING_POINT + 3, 1403, 127, 34, STARTING_POINT + 4);
        addText(STARTING_POINT + 5, "COMBINE", tda, 2, ColorConstants.ORANGE);
        addToItemGroup(STARTING_POINT + 6, 1, 1, 1, 1, true, null, null, null);
        addText(STARTING_POINT + 7, "Select item to Combine", tda, 2, ColorConstants.RS_ORANGE);
        addText(STARTING_POINT + 8, "Combining requirements", tda, 2, ColorConstants.RS_ORANGE);
  

        addToItemGroup(STARTING_POINT + 10, 6, 4, 7, 7, true, null, null, null);
        addCloseButtonSmall(STARTING_POINT + 11, STARTING_POINT + 12, STARTING_POINT + 13);
      
        addText(STARTING_POINT + 372, "Slayer combining interface", tda, 2, ColorConstants.ORANGE);
        addText(STARTING_POINT + 373, "<img=220>  Success rate is @whi@100%", tda, 0, ColorConstants.RS_ORANGE);
        Interface.addNPC(STARTING_POINT + 374, STARTING_POINT + 5, 7780, 2400, false);

        main.totalChildren(14);
        main.child(0, STARTING_POINT + 1, 10, 10);
        main.child(1, STARTING_POINT + 374, 160, 200);
    
        main.child(2, STARTING_POINT + 2, 280 + 5, 273);
        main.child(3, STARTING_POINT + 3, 280 + 5, 273);
        main.child(4, STARTING_POINT + 5, 319 + 3, 282);
        main.child(5, STARTING_POINT + 6, 333, 213);
        main.child(6, STARTING_POINT + 20, 11, 75);
        main.child(7, STARTING_POINT + 7, 30, 52);
        main.child(8, STARTING_POINT + 8, 260, 52);

        main.child(9, STARTING_POINT + 10, 230, 80);
        main.child(10, STARTING_POINT + 11, 460, 22);
        main.child(11, STARTING_POINT + 12, 460, 22);
   
        main.child(12, STARTING_POINT + 372, 130+60+5, 18);
        main.child(13, STARTING_POINT + 373, 50-5, 21);
        Widget scroll = addInterface(STARTING_POINT + 20);
        scroll.width = 158;
        scroll.height = 231;
        scroll.scrollMax = 50 * 17;

        scroll.totalChildren(50);
        //scroll.child(0, STARTING_POINT + 21, 20, 0 + 10);

        //addToItemGroup(STARTING_POINT + 21, 4, 7, 1, 4, true, "Select", null, null);

        final int TEXT_ID_START = 26245;
        int y = 0;
        for (int i = 0; i < 50; i++) {
            Interface.addHoverableText(TEXT_ID_START + i,
                    "Upgradeable item name",
                    "Select",
                    fonts,
                    1,
                    false,
                    true,
                    110,
                    ColorConstants.ORANGE,
                    ColorConstants.WHITE);
            scroll.child(i, TEXT_ID_START + i, 20, y);
            y += 17;
        }
    }

    public static void addCloseButtonSmall(int child, int hoverChild, int hoverImageChild) {
        addHoverButtonWSpriteLoader(child, 737, 16, 16, "Close", 250, hoverChild, 3);
        addHoveredImageWSpriteLoader(hoverChild, 738, 16, 16, hoverImageChild);
    }

    public static void darken(int identity, int width, int height, int color, byte transparency) {
        Widget component = addInterface(identity);
        component.id = identity;
        component.type = 11;
        component.width = width;
        component.height = height;
        component.fillColor = color;
        component.opacity = transparency;
    }

    /*
     * Quest tab [PLAYER PANEL]
     */
    private static void questTabInterface() {
        Widget tab = addTabInterface(639);
        Widget scroll = addTabInterface(45016);
        addText(39155, "", fonts, 0, 16750623, false, true);
        addSpriteLoader(39155, 29109);
        addSpriteLoader(39156, 722);
        addText(39157, "", fonts, 0, ColorConstants.SNOW_WHITE, false, true);
        addSpriteLoader(39158, 722);

        scroll.totalChildren(55);
        scroll.width = 174;
        scroll.height = 224+8;
        scroll.scrollMax = 500;
        tab.totalChildren(10);

      
        tab.child(1, 39156, 0, 23+3);
        tab.child(0, 39157, 12, 6);
        tab.child(2, 39155, 4, 15+13);
        tab.child(3, 39158, 0, 249+8);
        tab.child(4, 45016, 0, 25);

        Interface.addButton(39154, 1611, "Achievement tab");
        tab.child(5, 39154, 110, 6);

        Interface.addButton(45017, 1614, "Donator tab");
        tab.child(6, 45017, 80,6);
        Interface.addButton(45018, 1616, "Tools tab");
        tab.child(7, 45018, 50, 6);
        Interface.addButton(45019, 1610, "Maxscape tab");
        tab.child(8, 45019, 20, 6);
      //  tab.child(3, 37003,4, 25+4);
        Interface.addButton(4520, 1623, "Spawn tab");
        tab.child(9, 45020, 110+30, 6);
       

        int k = 0;
        int y = 20;
        for (int i = 39159; i < 39214; i++) {
            scroll.child(k, i, 15, y);
            y += 10+5;
            k++;
            addClickableText(i, "", "View", fonts, 0, ColorConstants.ORANGE, 167, 13);
        }
    }

    private static void questTabInterface2() {
        Widget tab = addTabInterface(55000);
        Widget scroll = addTabInterface(55010);
        addText(55001, "Mob Info:", fonts, 2, 16750623, false, true);
        addSpriteLoader(55002, 722);
        addSpriteLoader(55003, 723);
        addSpriteLoader(55004, 722);
        addButtonWSpriteLoader(55005, 725, "Go Back", 26, 26);

        scroll.totalChildren(44);
        scroll.width = 174;
        scroll.height = 224;
        scroll.scrollMax = 710;
        tab.totalChildren(6);

        tab.child(0, 55001, 5, 3);
        tab.child(1, 55002, 0, 22);
        tab.child(2, 55003, 0, 25);
        tab.child(3, 55004, 0, 249);
        tab.child(4, 55005, 164, 0);
        tab.child(5, 55010, 0, 25);

        int k = 0;
        int y = 0;
        for (int i = 55020; i < 55064; i++) {
            scroll.child(k, i, 6, y);
            y += 16;
            k++;
            addClickableText(i, "", "View", fonts, 1, 0xCC9900, 167, 13);
        }
    }
    private static void questTabInterface4() {
        // ─── Setup the outer tab & scroll ──────────────────────────────────────────
        Widget tab    = addTabInterface(65100);
        Widget scroll = addTabInterface(65110);

        // Header texts & sprites
        addText(65101, "", fonts, 2, 0xFF9933, false, true);
        addSpriteLoader(65102, 722);
        addText(65103, "", fonts, 2, 0xFF9933, false, true);
        addSpriteLoader(65104, 722);

        // Place header children on the main tab
        tab.totalChildren(10);
        tab.child(0, 65101,    5,  3);
        tab.child(1, 65102,    0, 26);
        tab.child(2, 65103,    0, 25);
        tab.child(3, 65104,    0,250);
        tab.child(4, 65110,    0, 35);      // scroll goes here
        Interface.addButton(39154, 1611, "Achievement tab");
        Interface.addButton(45017, 1614, "Donator tab");
        Interface.addButton(45018, 1616, "Tools tab");
        Interface.addButton(45019, 1610, "Maxscape tab");
        Interface.addButton(45020, 1623, "Spawn tab");
      
        tab.child(5, 39154, 110, 6);
        tab.child(6, 45017,     80, 6);
        tab.child(7, 45018,   50, 6);
        tab.child(8, 45019,   20, 6);
        tab.child(9, 45020,   140, 6);

        // ─── Define your 20 labels ───────────────────────────────────────────────
        String[] labels = {
            "Challenge",  "Drop tables",  "Commands",  "Box rewards",  "NPC tasks",
            "Miniquests",  "Collection log",  "Item database",  "Upgradables",  "Progression",
            "Prestige", "Hiscores", "Marketplace", "Burn rates", "Gambling",
            "Benefits", "@or1@B@yel@i@gre@n@cya@g@mag@o @whi@B@or1@o@yel@a@gre@r@cya@d", "Staff list", "@red@Perks", "Raids 2"
        };

        // ─── Configure the scrollable area ────────────────────────────────────────
        int entryCount   = labels.length;
        int childrenCount= entryCount * 2;  // one button + one text per entry
        scroll.totalChildren(childrenCount);
        scroll.width     = 174;
        scroll.height    = 224 - 9;
        scroll.scrollMax = entryCount * (16 + 23) - 28;

        // ─── Layout constants ────────────────────────────────────────────────────
        int x0        = 17;    // 6+11
        int y         = 10;
        int rowHeight = 16 + 23;
        int spriteId  = 5012;
        int btnBase   = 65121; // 65121–65140
        int txtBase   = 65300; // now using 65300–65319

        // ─── Create each row: button + overlaid text ────────────────────────────
        for (int i = 0; i < entryCount; i++) {
            int btnId = btnBase + i;
            int txtId = txtBase + i;

            // 1) add the button
           // Widget.addButton(spriteId + (i + 1), "open", 140, 31);

            Widget.addButtonWSpriteLoader(btnId, spriteId + (i + 1), "Open-button", 140, 31);

            // 2) add the clickable text on top of it
            addClickableText(txtId, labels[i], labels[i], fonts, 2, 0xFFFFFF, 140, 31);

            // 3) register them both as scroll children
            scroll.child(i * 2,     btnId, x0,      y);
            scroll.child(i * 2 + 1, txtId, x0+35,      y+7);

            y += rowHeight;
        }
    }

    private static void questTabInterface3() {
        Widget tab    = addTabInterface(65000);
        Widget scroll = addTabInterface(65010);

        // ─── Header setup ───────────────────────────────────────────────────────
        addText(65001, "", fonts, 2, 0xFF9933, false, true);
        addSpriteLoader(65002, 722);
        addText(65003, "", fonts, 2, 0xFF9933, false, true);
        addSpriteLoader(65004, 722);

        tab.totalChildren(10);
        tab.child(0, 65001, 5,  3);
        tab.child(1, 65002, 0, 26);
        tab.child(2, 65003, 0, 25);
        tab.child(3, 65004, 0,250);
        tab.child(4, 65010, 0, 35);
        Interface.addButton(39154, 1611, "Achievement tab");
        tab.child(5, 39154, 110, 6);
        Interface.addButton(45017, 1614, "Donator tab");
        tab.child(6, 45017, 80, 6);
        Interface.addButton(45018, 1616, "Tools tab");
        tab.child(7, 45018,  50, 6);
        Interface.addButton(45019, 1610, "Retro tab");
        tab.child(8, 45019,  20, 6);
        Interface.addButton(4520, 1623, "Spawn tab");
        tab.child(9, 45020, 140, 6);
        // ─── Scroll config ──────────────────────────────────────────────────────
        // 4 static lines + 43 buttons = 47 children
        scroll.totalChildren(47);
        scroll.width     = 174;
        scroll.height    = 224 - 9;
        // raise scrollMax so you can see everything
        scroll.scrollMax = 4 * 15 + 400-37;

        // ─── Static text at top of scroll ───────────────────────────────────────
        int y        = 15;    // start inside scroll
        int x        = 6;     // left padding
        int lineH    = 15;    // vertical spacing between static lines

        // 1) Intro message
        addText(65005,
            "Donator custom Panel",
            fonts, 2, 0xFF9933, false, true
        );
        scroll.child(0, 65005, x, y-5);

        // 2) Total prestiges
        addText(65006,
            "access your donator tools" ,  // replace with your actual call/variable
            fonts, 0, 0xFFFFFF, false, true
        );
        y += lineH;
        scroll.child(1, 65006, x, y-3);

        // 3) Total prestige points
        addText(65007,
            "Donator Rank: " , // replace accordingly
            fonts, 0, 0xFF9933, false, true
        );
        y += lineH;
        scroll.child(2, 65007, x, y-3);

        // 4) Prestige title
        addText(65008,
            "Total Donated:",  // replace accordingly
            fonts, 0, 0xFF9933, false, true
        );
     
        scroll.child(3, 65008, x, y+10);
        y += lineH+10;
        // ─── Dynamic “Open-button” entries ──────────────────────────────────────
        int k      = 4;       // start placing dynamic entries at child index 4
        int sprite = 5031;    // base sprite
        int baseId = 65021 + 10; // yields 65031
        int maxId  = 65064 + 10; // yields 65074 (exclusive upper bound)

        for (int id = baseId; id < maxId; id++) {
            // place the button
            scroll.child(k, id, -2, y);
            // create the button itself
            Widget.addButtonWSpriteLoader(id, sprite + (k - 4 + 1), "Open-button", 180, 46);

            y += 16 + 29+5;
            k++;
        }
    
    }
    private static void questTabInterface5() {
        // ===============================
        //             BASE IDS
        // ===============================
        final int BASE      = 41500;
        final int PARENT    = BASE;        // 41500
        final int SCROLL    = BASE + 10;   // 41510

        // Header/frame
        final int TITLE     = BASE + 1;    // 41501
        final int TOP_BG    = BASE + 2;    // 41502
        final int MID_TXT   = BASE + 3;    // 41503
        final int BOT_BG    = BASE + 4;    // 41504

        // Static texts in scroll
        final int SCROLL_TXT_1 = BASE + 5; // 41505
        final int SCROLL_TXT_2 = BASE + 6; // 41506

        // ===============================
        //         TOP BUTTON IDS (yours)
        // ===============================
        final int BTN_ACH   = 39154;
        final int BTN_DON   = 45017;
        final int BTN_TOOL  = 45018;
        final int BTN_RETRO = 45019;
        final int BTN_SPAWN = 45020;

        // ===============================
        //             SPRITES
        // ===============================
        final int SPR_FRAME       = 722;

        // REQUIRED SIZES (IMPORTANT):
        // 7724: 160x60  (CARD BACKGROUND)
        // 7728/7729: 40x16 (spawn)
        // kit icons: 26x26
        // req icons: 12x12
        final int SPR_CARD_BG     = 7724; // 160x60
        final int SPR_SPAWN_BTN   = 7728; // 40x16
        final int SPR_SPAWN_BTN_H = 7729; // 40x16

        // ===============================
        //          CREATE PARENT
        // ===============================
        Widget tab    = addTabInterface(PARENT);
        Widget scroll = addTabInterface(SCROLL);

        addText(TITLE, "", fonts, 2, 0xFF9933, false, true);
        addSpriteLoader(TOP_BG, SPR_FRAME);
        addText(MID_TXT, "", fonts, 2, 0xFF9933, false, true);
        addSpriteLoader(BOT_BG, SPR_FRAME);

        tab.totalChildren(10);
        tab.child(0, TITLE, 5,  3);
        tab.child(1, TOP_BG, 0, 26);
        tab.child(2, MID_TXT, 0, 25);
        tab.child(3, BOT_BG, 0, 250);
        tab.child(4, SCROLL, 0, 35);

        Interface.addButton(BTN_ACH, 1611, "Achievement tab");
        tab.child(5, BTN_ACH, 110, 6);

        Interface.addButton(BTN_DON, 1614, "Donator tab");
        tab.child(6, BTN_DON, 80, 6);

        Interface.addButton(BTN_TOOL, 1616, "Tools tab");
        tab.child(7, BTN_TOOL, 50, 6);

        Interface.addButton(BTN_RETRO, 1610, "Retro tab");
        tab.child(8, BTN_RETRO, 20, 6);
        Interface.addButton(BTN_SPAWN, 1610, "Spawn tab");
        tab.child(9, BTN_SPAWN, 140, 6);

        // ===============================
        //          SCROLL CONFIG
        // ===============================
        scroll.width  = 174;
        scroll.height = 224 - 9;

        // ===============================
        //          KIT DATA (EDIT)
        // ===============================
        final int KIT_COUNT = 8;

        String[] kitNames = {
                "Main Melee", "Hybrid", "Zerker", "Tribrid",
                "Main Ranged", "N/A", "N/A", "N/A"
        };

        // IMPORTANT: make these kit sprites 26x26
        int[] kitIconSprites = {
                7734, 7735, 7736, 7737, 7738, 7732, 7731, 7730
        };

        // IMPORTANT: make req icons 12x12
        int[][] reqIconSprites = {
                { 106, 107, 108, 112, 110, 111 },
                { 106, 107, 108, 112, 110, 111 },
                { 106, 107, 108, 112, 110, 111 },
                { 106, 107, 108, 112, 110, 111 },
                { 106, 107, 108, 112, 110, 111 },
                { 106, 107, 108, 112, 110, 111 },
                { 106, 107, 108, 112, 110, 111 },
                { 106, 107, 108, 112, 110, 111 }
        };

        String[][] reqValues = {
        		   // Main Melee
                { "75", "70", "99", "94", "90", "77" },

                // Hybrid
                { "75", "70", "99", "94", "70", "77" },

                // Zerker
                { "60", "45", "99", "94", "90", "52" },

                // Tribrid
                { "75", "70", "99", "99", "99", "77" },

                // Main Ranged
                { "75", "70", "90", "94", "99", "77" },
                { "-", "-", "-", "-", "-", "-" },
                // Pure Melee
               // { "60", "1", "99", "94", "1", "52" },
                { "-", "-", "-", "-", "-", "-" },
                // Pure Ranged
           //     { "1", "1", "1", "94", "99", "52" },
                { "-", "-", "-", "-", "-", "-" }
                // Pure NH
             //   { "1", "1", "1", "99", "99", "52" }
        };

        String[] kitCosts = {
                "Cost: 1.5M", "Cost: 2.7M", "Cost: 950K", "Cost: 3.4M",
                "Cost: 3M", "", "", ""
        };

        // ===============================
        //          ID BLOCKS
        // ===============================
        final int CARD_BG_START    = BASE + 20;   // 41520+
        final int KIT_ICON_START   = BASE + 120;  // 41620+
        final int KIT_NAME_START   = BASE + 220;  // 41720+
        final int REQ_ICON_START   = BASE + 420;  // 41920+
        final int REQ_TEXT_START   = BASE + 620;  // 42120+
        final int COST_TEXT_START  = BASE + 820;  // 42320+
        final int SPAWN_BTN_START  = BASE + 920;  // 42420+
        final int SPAWN_HOV_START  = BASE + 960;  // 42460+

        // ===============================
        //        CHILD COUNT MATH
        // ===============================
        // Static 2 lines + per kit:
        // bg(1) + kitIcon(1) + name(1) + req icons(6) + req texts(6) + cost(1) + spawn(btn+hover)(2) = 18
        final int PER_KIT_CHILDREN = 18;
        final int STATIC_CHILDREN  = 2;

        scroll.totalChildren(STATIC_CHILDREN + (KIT_COUNT * PER_KIT_CHILDREN));

        // ===============================
        //       STATIC SCROLL TEXT
        // ===============================
        int childIndex = 0;
        int y = 8;
        int x = 6;

        addText(SCROLL_TXT_1, "Retro PK kits", fonts, 2, 0xFF9933, false, true);
        scroll.child(childIndex++, SCROLL_TXT_1, x, y);

        y += 14;
        addText(SCROLL_TXT_2, "Spawn a kit after meeting reqs.", fonts, 0, 0xFFFFFF, false, true);
        scroll.child(childIndex++, SCROLL_TXT_2, x, y);

        y += 16;

        // ===============================
        //       FIT-SAFE CARD LAYOUT
        // ===============================
        // Card background: MUST match sprite 7724 (160x60)
        final int CARD_X = 2;
        final int CARD_W = 160;
        final int CARD_H = 60;
        final int GAP    = 4;

        // Icon (26x26)
        final int ICON_X = CARD_X + 6;
        final int ICON_Y_OFF = 8;

        // Name (top-left)
        final int NAME_X = CARD_X + 36;
        final int NAME_Y_OFF = 3;

        // Requirements grid (kept UP so bottom row is free)
        final int REQ_START_X = CARD_X + 36;
        final int REQ_START_Y_OFF = 16;
        final int REQ_COL_W = 34;
        final int REQ_ROW_H = 11;

        // Bottom row (locked at bottom)
        final int COST_X = CARD_X + 36;
        final int COST_Y_OFF = 48;

        final int SPAWN_W = 40;
        final int SPAWN_H = 16;
        final int SPAWN_X = CARD_X + CARD_W - SPAWN_W - 4;
        final int SPAWN_Y_OFF = 44;

        for (int k = 0; k < KIT_COUNT; k++) {
            int cardY = y;

            // bg
            int bgId = CARD_BG_START + k;
            addSpriteLoader(bgId, SPR_CARD_BG);
            scroll.child(childIndex++, bgId, CARD_X, cardY);

            // icon
            int iconId = KIT_ICON_START + k;
            addSpriteLoader(iconId, kitIconSprites[k]);
            scroll.child(childIndex++, iconId, ICON_X, cardY + ICON_Y_OFF);

            // name
            int nameId = KIT_NAME_START + k;
            addText(nameId, kitNames[k], fonts, 2, 0xFFCC66, false, true);
            scroll.child(childIndex++, nameId, NAME_X, cardY + NAME_Y_OFF);

            // req slots (6)
            for (int s = 0; s < 6; s++) {
                int row = (s / 3);
                int col = (s % 3);

                int sx = REQ_START_X + (col * REQ_COL_W);
                int sy = cardY + REQ_START_Y_OFF + (row * REQ_ROW_H);

                int reqIconId = REQ_ICON_START + (k * 6) + s;
                int reqTextId = REQ_TEXT_START + (k * 6) + s;

                int spr = reqIconSprites[k][s];

                addSpriteLoader(reqIconId, spr == 0 ? SPR_FRAME : spr);
                scroll.child(childIndex++, reqIconId, sx, sy);

                addText(reqTextId, reqValues[k][s], fonts, 0, 0xFFFFFF, false, false);
                // IMPORTANT: no negative Y offset (prevents overlap)
                scroll.child(childIndex++, reqTextId, sx + 13+5, sy+4);
            }

            // cost bottom-left (UNDER EVERYTHING)
            int costId = COST_TEXT_START + k;
            addText(costId, kitCosts[k], fonts, 1, ColorConstants.PALE_GREEN, false, true);
            scroll.child(childIndex++, costId, COST_X, cardY + COST_Y_OFF-2);

            // spawn bottom-right (UNDER EVERYTHING)
            int btnId = SPAWN_BTN_START + k;
            int hovId = SPAWN_HOV_START + k;

            addHoverButtonWSpriteLoader(btnId, SPR_SPAWN_BTN, SPAWN_W, SPAWN_H, "Spawn", -1, hovId, 1);
            addHoveredImageWSpriteLoader(hovId, SPR_SPAWN_BTN_H, SPAWN_W, SPAWN_H, hovId + 1000);

            scroll.child(childIndex++, btnId, SPAWN_X, cardY + SPAWN_Y_OFF);
            scroll.child(childIndex++, hovId, SPAWN_X, cardY + SPAWN_Y_OFF);

            y += CARD_H + GAP;
        }

        scroll.scrollMax = y + 10;
    }


    public static void setChildren(int total, Widget rsinterface) {
        rsinterface.children = new int[total];
        rsinterface.childX = new int[total];
        rsinterface.childY = new int[total];
    }

    public static void addTooltipBox(int id, String text) {
        Widget rsi = addInterface(id);
        rsi.id = id;
        rsi.parentID = id;
        rsi.type = 8;
        rsi.popupString = text;
    }

    public static void addText(int i, String disabledText, String enabledText, int disabledColor, int enabledColor,
                               boolean centered, boolean shadow, int hoverType, int fontId) {
        try {
            Widget rsinterface = addTabInterface(i);
            rsinterface.parentID = i;
            rsinterface.id = i;
            rsinterface.type = 4;
            rsinterface.atActionType = 0;
            rsinterface.width = 0;
            rsinterface.height = 0;
            rsinterface.contentType = 0;
            rsinterface.transparancy = 0;
            rsinterface.hoverType = hoverType;
            rsinterface.centerText = centered;
            rsinterface.textShadow = shadow;
            rsinterface.textDrawingAreas = Widget.fonts[fontId];
            rsinterface.message = disabledText;
            rsinterface.aString228 = enabledText;
            rsinterface.textColor = disabledColor;
            rsinterface.anInt219 = enabledColor;
        } catch (Exception e) {
        }
    }

    public static void addText(int i, String s, int color, boolean center, boolean shadow, int hoverType,
                               int fontIndex) {
        try {
            Widget rsinterface = addTabInterface(i);
            rsinterface.parentID = i;
            rsinterface.id = i;
            rsinterface.type = 4;
            rsinterface.atActionType = 0;
            rsinterface.width = 0;
            rsinterface.height = 0;
            rsinterface.contentType = 0;
            rsinterface.transparancy = 0;
            rsinterface.hoverType = hoverType;
            rsinterface.centerText = center;
            rsinterface.textShadow = shadow;
            rsinterface.textDrawingAreas = Widget.fonts[fontIndex];
            rsinterface.message = s;
            rsinterface.textColor = color;
        } catch (Exception e) {
        }
    }

    public static void skillTabInterface2() {
        Widget skill = addTabInterface(3917);

        int[] buttons = {8654, 8655, 8656, 8657, 8658, 8659, 8660, 28290, 8662, 8663, 8664, 8665, 8666, 8667, 8668,
                8669, 8670, 8671, 8672, 12162, 13928, 28177, 28178};
        int[] hovers = {4040, 4076, 4112, 4046, 4082, 4118, 4052, 4088, 4124, 4058, 4094, 4130, 4064, 4100, 4136, 4070,
                4106, 4142, 4160, 2832, 13917, 28173, 28174};
        int[][] text = {{4004, 4005}, {4016, 4017}, {4028, 4029}, {4006, 4007}, {4018, 4019}, {4030, 4031},
                {4008, 4009}, {4020, 4021}, {4032, 4033}, {4010, 4011}, {4022, 4023}, {4034, 4035},
                {4012, 4013}, {4024, 4025}, {4036, 4037}, {4014, 4015}, {4026, 4027}, {4038, 4039},
                {4152, 4153}, {12166, 12167}, {13926, 13927}, {28165, 28169}, {28166, 28170},};

        int[] icons = {3965, 3966, 3967, 3968, 3969, 3970, 3971, 3972, 3973, 3974, 3975, 3976, 3977, 3978, 3979, 3980,
                3981, 3982, 4151, 12165, 13925, 28181, 28182};

        int[][] buttonCoords = {{2, 1}, {64, 1}, {126, 1}, {2, 33}, {64, 33}, {126, 33}, {2, 65},
                {64, 65}, {126, 65}, {2, 97}, {64, 97}, {126, 97}, {2, 129}, {64, 129}, {126, 129},
                {2, 161}, {64, 161}, {126, 161}, {2, 193}, {64, 193}, {126, 193}, {2, 225}, {64, 225}};

        int[][] iconCoords = {{5, 4}, {68, 6}, {130, 4}, {8, 36}, {72, 36}, {130, 36}, {8, 71},
                {67, 73}, {130, 68}, {6, 102}, {67, 107}, {132, 102}, {5, 133}, {69, 133}, {129, 133},
                {5, 164}, {68, 164}, {131, 165}, {5, 197}, {68, 197}, {129, 197}, {7, 230}, {68, 230}};

        int[][] textCoords = {{33, 5, 44, 19}, {96, 5, 106, 19}, {160, 5, 170, 19}, {33, 37, 44, 50},
                {96, 37, 106, 50}, {160, 37, 170, 50}, {33, 69, 44, 83}, {96, 69, 106, 83},
                {160, 69, 170, 83}, {33, 102, 44, 116}, {96, 102, 106, 116}, {160, 102, 170, 116},
                {33, 132, 44, 147}, {96, 132, 106, 147}, {160, 132, 170, 147}, {33, 165, 44, 178},
                {96, 165, 106, 178}, {160, 165, 170, 179}, {33, 197, 44, 211}, {96, 197, 106, 211},
                {160, 197, 170, 211}, {33, 229, 44, 244}, {96, 229, 106, 244}};

        int[][] newText = {{28165, 28166, 28167, 28168}, {28169, 28170, 28171, 28172}};
        int[] spriteIds = {43, 46, 57, 45, 59, 56, 44, 58, 53, 47, 60, 50, 48, 55, 54, 49, 52, 51, 63, 61, 62, 65,
                64};
        int frame = 0;

        for (int i = 0; i < hovers.length; i++) {
            addSkillButton(buttons[i], Skills.skillNames[i]);
            createSkillHover(hovers[i], 205 + i, i);
            addSprite(80000 + i, Client.getSprite("skills/42"));
            addSprite(icons[i], Client.getSprite("skills/" + spriteIds[i]));
        }

        for (int i = 0; i < 4; i++) {
            addSkillText(newText[0][i], false, i + 21);
            addSkillText(newText[1][i], true, i + 21);
        }

        skill.children(icons.length + (text.length * 2) + hovers.length + buttons.length * 2 + 1);

        Widget totalLevel = addInterface(3984);
        addSprite(31196, Client.getSprite("skills/66"));
        createHover(31192, 126, 30);
        addText(31200, "%1", ColorConstants.SNOW_WHITE, true, true, 52, fonts, 2);
        Widget totalLevelChild = get(31200);
        totalLevelChild.valueIndexArray = new int[1][3];
        totalLevelChild.valueIndexArray[0][0] = 25;
        totalLevelChild.valueIndexArray[0][1] = 0;
        totalLevelChild.valueIndexArray[0][2] = 0;

        totalExperienceHover(31201);

        totalLevel.totalChildren(4);
        totalLevel.child(0, 31196, 126, 228);
        totalLevel.child(1, 31200, 156, 245);
        totalLevel.child(2, 31192, 126, 225);
        totalLevel.child(3, 31201, 126, 225);

        skill.child(frame, 3984, 0, 0);
        frame++;

        for (int i = 0; i < buttons.length; i++) {
            int x = buttonCoords[i][0], y = buttonCoords[i][1] + 3;
            skill.child(frame++, 80000 + i, x, y);
            skill.child(frame, buttons[i], x, y);
            frame++;
        }
        for (int i = 0; i < icons.length; i++) {
            int x = iconCoords[i][0];
            int y = iconCoords[i][1] + 3;
            skill.child(frame, icons[i], x, y);
            frame++;
        }
        for (int i = 0; i < text.length; i++) {
            int x = textCoords[i][0], y = textCoords[i][1] + 3;
            skill.child(frame, text[i][0], x, y);
            frame++;
        }
        for (int i = 0; i < text.length; i++) {
            int x = textCoords[i][2], y = textCoords[i][3] + 3;
            skill.child(frame, text[i][1], x, y);
            frame++;
        }
        for (int i = 0; i < hovers.length; i++) {
            int x = buttonCoords[i][0], y = buttonCoords[i][1] + 3;
            skill.child(frame, hovers[i], x, y);
            frame++;
        }
    }

    public static void addSkillButton(int id, String skillGuide) {
        Widget button = addTabInterface(id);
        button.type = 5;
        button.atActionType = 5;
        button.contentType = 0;
        button.width = 60;
        button.height = 27;
        switch (skillGuide) {
            case "Attack":
            case "Defence":
            case "Strength":
            case "Prayer":
            case "Hitpoints":
            case "Magic":
            case "Ranged":
                button.tooltip = "Set " + skillGuide + " level";
                break;
            default:
                button.tooltip = "View " + skillGuide + " guide";
                break;
        }
    }

    public static Widget addSprite(int id, Sprite sprite) {
        Widget component = widgets[id] = new Widget();
        component.id = id;
        component.parentID = id;
        component.type = 5;
        component.atActionType = 0;
        component.contentType = 0;
        component.opacity = (byte) 0;
        component.hoverType = 52;
        component.disabledSprite = sprite;
        component.enabledSprite = sprite;
        component.width = 512;
        component.height = 334;
        return component;
    }

    public static void totalExperienceHover(int id) {
        Widget hover = addInterface(id);
        hover.type = 8;
        hover.width = 120;
        hover.height = 28;
        hover.message = "Total XP: %1";

        hover.valueIndexArray = new int[1][3];

        hover.valueIndexArray[0][0] = 22;
        hover.valueIndexArray[0][1] = 0;
        hover.valueIndexArray[0][2] = 0;
    }

    public static void createSkillHover(int id, int x, int skillId) {
        Widget hover = addInterface(id);
        hover.type = 8;
        hover.contentType = x;
        hover.width = 60;
        hover.height = 28;
        hover.inventoryHover = true;
        hover.message = Skills.skillNames[skillId] + " XP: %1" + "\\nNext Level at: %2" + "\\nRemaining XP: %3";

        hover.valueIndexArray = new int[3][3];

        hover.valueIndexArray[0][0] = 3;
        hover.valueIndexArray[0][1] = Skills.skillIdsMatchSkillNames[skillId];
        hover.valueIndexArray[0][2] = 0;

        hover.valueIndexArray[1][0] = 6;
        hover.valueIndexArray[1][1] = Skills.skillIdsMatchSkillNames[skillId];
        hover.valueIndexArray[1][2] = 0;

        hover.valueIndexArray[2][0] = 21;
        hover.valueIndexArray[2][1] = Skills.skillIdsMatchSkillNames[skillId];
        hover.valueIndexArray[2][2] = 0;
    }

    public static void createHover(int id, int x, int width) {
        Widget hover = addInterface(id);
        hover.type = 10;
        hover.contentType = x;
        hover.width = width;
        hover.height = 28;
        hover.inventoryHover = true;
    }

    public static void addSkillText(int id, boolean max, int skill) {
        Widget text = addInterface(id);
        text.id = id;
        text.parentID = id;
        text.type = 4;
        text.atActionType = 0;
        text.width = 15;
        text.height = 12;
        text.textDrawingAreas = fonts[0];
        text.textShadow = true;
        text.centerText = true;
        text.textColor = 16776960;
        if (!max) {
            text.valueIndexArray = new int[1][];
            text.valueIndexArray[0] = new int[3];
            text.valueIndexArray[0][0] = 1;
            text.valueIndexArray[0][1] = skill;
            text.valueIndexArray[0][2] = 0;
        } else {
            text.valueIndexArray = new int[2][];
            text.valueIndexArray[0] = new int[3];
            text.valueIndexArray[0][0] = 1;
            text.valueIndexArray[0][1] = skill;
            text.valueIndexArray[0][2] = 0;
            text.valueIndexArray[1] = new int[1];
            text.valueIndexArray[1][0] = 0;
        }
        text.message = "%1";
    }

    public static void magicTab(TextDrawingArea[] tda) {
        Widget tab = addTabInterface(1151);
        Widget homeHover = addTabInterface(1196);
        Widget spellButtons = widgets[12424];
        spellButtons.scrollMax = 0;
        spellButtons.height = 260;
        spellButtons.width = 190;
        int[] spellButton = {1196, 1199, 1206, 1215, 1224, 1231, 1240, 1249, 1258, 1267, 1274, 1283, 1573, 1290, 1299,
                1308, 1315, 1324, 1333, 1340, 1349, 1358, 1367, 1374, 1381, 1388, 1397, 1404, 1583, 12038, 1414, 1421,
                1430, 1437, 1446, 1453, 1460, 1469, 15878, 1602, 1613, 1624, 7456, 1478, 1485, 1494, 1503, 1512, 1521,
                1530, 1544, 1553, 1563, 1593, 1635, 12426, 12436, 12446, 12456, 6004, 18471};
        tab.totalChildren(63);
        tab.child(0, 12424, 13, 24);
        for (int i1 = 0; i1 < spellButton.length; i1++) {
            int yPos = i1 > 34 ? 8 : 183;
            tab.child(1, 1195, 13, 24);
            tab.child(i1 + 2, spellButton[i1], 5, yPos);
            Interface.addButton(1195, 190, "Cast @gre@Home Teleport");
            Widget homeButton = widgets[1195];
            homeButton.disabledSprite = Client.getSprite(190);
            homeButton.hoverType = 1196;
        }

        int[] xs = {24, 48, 72, 96, 120, 144, 168, 24, 48, 72, 120, 144, 168, 24, 48, 72, 96, 120, 144, 168, 24, 48,
                72, 96, 120, 72, 96, 120, 144, 24, 48, 24, 48, 95, 119, 168, 24, 96, 96, 120, 144, 168, 144, 48, 168,
                142, 49, 144, 96, 168, 120, 168, 24, 72, 25, 48, 96, 72, 72, 72,};

        for (int i2 = 0; i2 < spellButton.length; i2++) {
            if (i2 < 60) {
                spellButtons.childX[i2] = xs[i2];
            }
            if (i2 == 6 || i2 == 12 || i2 == 19 || i2 == 35 || i2 == 41 || i2 == 44 || i2 == 49 || i2 == 51)
                spellButtons.childX[i2] = 0;
            spellButtons.childY[6] = 24;
            spellButtons.childY[12] = 48;
            spellButtons.childY[19] = 72;
            spellButtons.childY[49] = 96;
            spellButtons.childY[44] = 120;
            spellButtons.childY[51] = 144;
            spellButtons.childY[35] = 170;
            spellButtons.childY[41] = 192;
        }
        homeHover.isMouseoverTriggered = true;
        addText(1197, "Level 0 : Home Teleport", tda, 1, 0xFE981F, true, true);
        Widget homeLevel = widgets[1197];
        homeLevel.width = 174;
        homeLevel.height = 68;
        addText(1198, "A teleport which requires no", tda, 0, 0xAF6A1A, true, true);
        addText(18998, "runes and no required level that", tda, 0, 0xAF6A1A, true, true);
        addText(18999, "teleports you to the main land.", tda, 0, 0xAF6A1A, true, true);
        homeHover.totalChildren(4);
        homeHover.child(0, 1197, 3, 4);
        homeHover.child(1, 1198, 91, 23);
        homeHover.child(2, 18998, 91, 34);
        homeHover.child(3, 18999, 91, 45);

        /*
         * Ancients
         */
        tab = addTabInterface(12855);
        Interface.addButton(12856, 190, "Cast @gre@Home Teleport");
        Widget homeButton = widgets[12856];
        homeButton.hoverType = 1196;
        int[] itfChildren = {
                // Spells
                12856, 12939, 12987, 13035, 12901, 12861, 13045, 12963, 13011, 13053, 12919, 12881, 13061, 12951, 12999,
                13069, 12911, 12871, 13079, 12975, 13023, 13087, 12929, 13095, 12891,

                // Hovers
                1196, 12940, 12988, 13036, 12902, 12862, 13046, 12964, 13012, 13054, 12920, 12882, 13062, 12952, 13000,
                13070, 12912, 12872, 13080, 12976, 13024, 13088, 12930, 12892, 13096};

        // InterfaceLunar.addLunar3RunesSmallBox(30017, 9075, 554, 555, 0, 4, 3, 30003,
        // 30004, 64, "Bake Pie", "Bake pies without a stove", fonts, 0, 16, 2);

        tab.totalChildren(itfChildren.length);
        int xPos = 18;
        int yPos = 8;

        widgets[widgets[13096].children[0]].message = "Level 93 : Ghorrock Teleport";

        for (int i1 = 0; i1 < itfChildren.length; i1++) {
            if (xPos > 175) {
                xPos = 18;
                yPos += 28;
            }

            if (i1 < 25) {
                tab.child(i1, itfChildren[i1], xPos, yPos);
            } else {
                yPos = i1 < 41 ? 181 : 1;
                tab.child(i1, itfChildren[i1], 4, yPos);
            }

            xPos += 45;
        }

        widgets[1153].disabledSprite = Client.getSprite(1025);
        widgets[1153].enabledSprite = Client.getSprite(1026);
        widgets[1153].spellUsableOn = 16;
        widgets[1153].anIntArray212[0] = -1;
        widgets[1153].anIntArray212[1] = -1;
        widgets[1153].anIntArray212[2] = -1;
        widgets[1153].anIntArray212[3] = 4;
        widgets[1153].spellName = "Enchant Crossbow Bolt";
        widgets[1207].message = "Level 4 : Enchant Crossbow Bolt";
        widgets[1208].message = "For use on tipped crossbow bolts";
        widgets[1209].hidden = true;
        widgets[1210].hidden = true;
        widgets[1211].hidden = true;
        widgets[1212].hidden = true;
        widgets[1213].hidden = true;
        widgets[1214].hidden = true;

    }

    public static void godwars(TextDrawingArea[] tda) {
        Widget tab = addTabInterface(14500);
        addText(14501, "NPC Killcount", tda, 1, 0xff9040, false, true);
        addText(14502, "Armadyl kills", tda, 1, 0xff9040, false, true);
        addText(14503, "Bandos kills", tda, 1, 0xff9040, false, true);
        addText(14504, "Saradomin kills", tda, 1, 0xff9040, false, true);
        addText(14505, "Zamorak kills", tda, 1, 0xff9040, false, true);
        addText(14510, "Zaros kills", tda, 1, 0xff9040, false, true);
        addText(14506, "", tda, 1, 0x66FFFF, true, true);
        addText(14507, "", tda, 1, 0x66FFFF, true, true);
        addText(14508, "", tda, 1, 0x66FFFF, true, true);
        addText(14509, "", tda, 1, 0x66FFFF, true, true);
        addText(14511, "1", tda, 1, 0x66FFFF, true, true);
        int[][] configs = {{14501, 381, 9}, {14502, 381, 33}, {14503, 381, 47}, {14504, 381, 61},
                {14505, 381, 75}, {14506, 482, 33}, {14507, 482, 47}, {14508, 482, 61}, {14509, 482, 75},
                {14510, 381, 90}, {14511, 482, 90}};
        tab.totalChildren(11);
        for (int i = 0; i < configs.length; i++) {
            tab.child(i, configs[i][0], configs[i][1], configs[i][2]);
        }
    }

    public static void addPrayerWithTooltip(int i, int configId, int configFrame, int requiredValues,
                                            int prayerSpriteID, int Hover, String tooltip) {
        Widget Interface = addTabInterface(i);
        Interface.id = i;
        Interface.parentID = 5608;
        Interface.type = 5;
        Interface.atActionType = 4;
        Interface.contentType = 0;
        Interface.opacity = 0;
        Interface.hoverType = Hover;
        Interface.disabledSpriteId = 480;
        Interface.enabledSpriteId = -1;
        Interface.width = 34;
        Interface.height = 34;
        Interface.anIntArray245 = new int[1];
        Interface.anIntArray212 = new int[1];
        Interface.anIntArray245[0] = 1;
        Interface.anIntArray212[0] = configId;
        Interface.valueIndexArray = new int[1][3];
        Interface.valueIndexArray[0][0] = 5;
        Interface.valueIndexArray[0][1] = configFrame;
        Interface.valueIndexArray[0][2] = 0;
        Interface.tooltip = tooltip;
        Interface = addTabInterface(i + 1);
        Interface.id = i + 1;
        Interface.parentID = 5608;
        Interface.type = 5;
        Interface.atActionType = 0;
        Interface.contentType = 0;
        Interface.opacity = 0;
        Interface.disabledSpriteId = 548 + prayerSpriteID;
        Interface.enabledSpriteId = 522 + prayerSpriteID;
        Interface.width = 34;
        Interface.height = 34;
        Interface.anIntArray245 = new int[1];
        Interface.anIntArray212 = new int[1];
        Interface.anIntArray245[0] = 2;
        Interface.anIntArray212[0] = requiredValues + 1;
        Interface.valueIndexArray = new int[1][3];
        Interface.valueIndexArray[0][0] = 2;
        Interface.valueIndexArray[0][1] = 5;
        Interface.valueIndexArray[0][2] = 0;
    }

    public static void addPrayerWithTooltip(int i, int configId, int configFrame, int requiredValues, Sprite sprite,
                                            Sprite hoverSprite, int hover, String tooltip) {
        Widget Interface = addTabInterface(i);
        Interface.id = i;
        Interface.parentID = 5608;
        Interface.type = 5;
        Interface.atActionType = 4;
        Interface.contentType = 0;
        Interface.opacity = 0;
        Interface.hoverType = hover;
        Interface.disabledSpriteId = 480;
        Interface.enabledSpriteId = -1;
        Interface.width = 34;
        Interface.height = 34;
        Interface.anIntArray245 = new int[1];
        Interface.anIntArray212 = new int[1];
        Interface.anIntArray245[0] = 1;
        Interface.anIntArray212[0] = configId;
        Interface.valueIndexArray = new int[1][3];
        Interface.valueIndexArray[0][0] = 5;
        Interface.valueIndexArray[0][1] = configFrame;
        Interface.valueIndexArray[0][2] = 0;
        Interface.tooltip = tooltip;
        Interface = addTabInterface(i + 1);
        Interface.id = i + 1;
        Interface.parentID = 5608;
        Interface.type = 5;
        Interface.atActionType = 0;
        Interface.contentType = 0;
        Interface.opacity = 0;
        Interface.disabledSprite = sprite;
        Interface.enabledSprite = hoverSprite;
        Interface.width = 34;
        Interface.height = 34;
        Interface.anIntArray245 = new int[1];
        Interface.anIntArray212 = new int[1];
        Interface.anIntArray245[0] = 2;
        Interface.anIntArray212[0] = requiredValues + 1;
        Interface.valueIndexArray = new int[1][3];
        Interface.valueIndexArray[0][0] = 2;
        Interface.valueIndexArray[0][1] = 5;
        Interface.valueIndexArray[0][2] = 0;
    }

    public static void setBoundry(int frame, int ID, int X, int Y, Widget RSInterface) {
        RSInterface.children[frame] = ID;
        RSInterface.childX[frame] = X;
        RSInterface.childY[frame] = Y;
    }

    public static void addText(int id, String text, TextDrawingArea tda[], int idx, int color, boolean center,
                               boolean shadow, int contentType, int actionType) {
        Widget tab = addTabInterface(id);
        tab.parentID = id;
        tab.id = id;
        tab.type = 4;
        tab.atActionType = actionType;
        tab.width = 0;
        tab.height = 11;
        tab.contentType = contentType;
        tab.centerText = center;
        tab.textShadow = shadow;
        tab.textDrawingAreas = tda[idx];
        tab.message = text;
        tab.aString228 = "";
        tab.textColor = color;
        tab.anInt219 = 0;
        tab.anInt216 = 0;
        tab.anInt239 = 0;
    }

    public static Widget addInterface(int id) {
        Widget rsi = widgets[id] = new Widget();
        rsi.id = id;
        rsi.parentID = id;
        rsi.width = 512;
        rsi.height = 334;
        return rsi;
    }

    public static void addText(int id, String text, TextDrawingArea tda[], int idx, int color, boolean centered) {
        Widget rsi = widgets[id] = new Widget();
        if (centered)
            rsi.centerText = true;
        rsi.textShadow = true;
        rsi.textDrawingAreas = tda[idx];
        rsi.message = text;
        rsi.textColor = color;
        rsi.id = id;
        rsi.type = 4;
    }

    public static void textColor(int id, int color) {
        Widget rsi = widgets[id];
        rsi.textColor = color;
    }

    public static void textSize(int id, TextDrawingArea tda[], int idx) {
        Widget rsi = widgets[id];
        rsi.textDrawingAreas = tda[idx];
    }

    public static void addCacheSprite(int id, int sprite1, int sprite2, String sprites) {
        Widget rsi = widgets[id] = new Widget();
        rsi.disabledSprite = getSprite(sprite1, cacheArchive, sprites);
        rsi.enabledSprite = getSprite(sprite2, cacheArchive, sprites);
        rsi.parentID = id;
        rsi.id = id;
        rsi.type = 5;
    }

    public static void sprite1(int id, int sprite, int dum) {
        Widget class9 = widgets[id];
        class9.disabledSprite = Client.getSprite(sprite + ".a");
    }

    public static void addActionButton(int id, int sprite, int sprite2, int width, int height, String s, int dum) {
        Widget rsi = widgets[id] = new Widget();
        rsi.disabledSprite = Client.getSprite(sprite + ".a");
        if (sprite2 == sprite)
            rsi.enabledSprite = Client.getSprite(sprite + 1 + ".a");
        else {
            if (sprite2 != -1) {
                rsi.enabledSprite = Client.getSprite(sprite2 + ".a");
            }
        }
        rsi.tooltip = s;
        rsi.contentType = 0;
        rsi.atActionType = 1;
        rsi.width = width;
        rsi.hoverType = 52;
        rsi.parentID = id;
        rsi.id = id;
        rsi.type = 5;
        rsi.height = height;
    }

    public static void addToggleButton(int id, int sprite, int setconfig, int width, int height, String s) {
        Widget rsi = addInterface(id);
        rsi.disabledSprite = Client.getSprite(id + ".a");
        rsi.enabledSprite = Client.getSprite(sprite + 1 + ".a");
        rsi.anIntArray212 = new int[1];
        rsi.anIntArray212[0] = 1;
        rsi.anIntArray245 = new int[1];
        rsi.anIntArray245[0] = 1;
        rsi.valueIndexArray = new int[1][3];
        rsi.valueIndexArray[0][0] = 5;
        rsi.valueIndexArray[0][1] = setconfig;
        rsi.valueIndexArray[0][2] = 0;
        rsi.atActionType = 4;
        rsi.width = width;
        rsi.hoverType = -1;
        rsi.parentID = id;
        rsi.id = id;
        rsi.type = 5;
        rsi.height = height;
        rsi.tooltip = s;
    }

    public static void removeSomething(int id) {
        widgets[id] = new Widget();
    }

    public static void Sidebar0(TextDrawingArea[] tda) {
        /*
         * Sidebar0a(key, id2, id3, "text1", "text2", "text3", "text4", str1x, str1y,
         * str2x, str2y, str3x, str3y, str4x, str4y, img1x, img1y, img2x, img2y, img3x,
         * img3y, img4x, img4y, tda);
         */
        Sidebar0a(1698,
                1701,
                7499,
                "Chop",
                "Hack",
                "Smash",
                "Block",
                42,
                75,
                127,
                75,
                39,
                128,
                125,
                128,
                122,
                103,
                40,
                50,
                122,
                50,
                40,
                103,
                tda);
        Sidebar0a(2276,
                2279,
                7574,
                "Stab",
                "Lunge",
                "Slash",
                "Block",
                43,
                75,
                124,
                75,
                41,
                128,
                125,
                128,
                122,
                103,
                40,
                50,
                122,
                50,
                40,
                103,
                tda);
        Sidebar0a(2423,
                2426,
                7599,
                "Chop",
                "Slash",
                "Lunge",
                "Block",
                42,
                75,
                125,
                75,
                40,
                128,
                125,
                128,
                122,
                103,
                40,
                50,
                122,
                50,
                40,
                103,
                tda);
        Sidebar0a(3796,
                3799,
                7624,
                "Pound",
                "Pummel",
                "Spike",
                "Block",
                39,
                75,
                121,
                75,
                41,
                128,
                125,
                128,
                122,
                103,
                40,
                50,
                122,
                50,
                40,
                103,
                tda);
        Sidebar0a(4679,
                4682,
                7674,
                "Lunge",
                "Swipe",
                "Pound",
                "Block",
                40,
                75,
                124,
                75,
                39,
                128,
                125,
                128,
                122,
                103,
                40,
                50,
                122,
                50,
                40,
                103,
                tda);
        Sidebar0a(4705,
                4708,
                7699,
                "Chop",
                "Slash",
                "Smash",
                "Block",
                42,
                75,
                125,
                75,
                39,
                128,
                125,
                128,
                122,
                103,
                40,
                50,
                122,
                50,
                40,
                103,
                tda);
        Sidebar0a(5570,
                5573,
                7724,
                "Spike",
                "Impale",
                "Smash",
                "Block",
                41,
                75,
                123,
                75,
                39,
                128,
                125,
                128,
                122,
                103,
                40,
                50,
                122,
                50,
                40,
                103,
                tda);
        Sidebar0a(7762,
                7765,
                7800,
                "Chop",
                "Slash",
                "Lunge",
                "Block",
                42,
                75,
                125,
                75,
                40,
                128,
                125,
                128,
                122,
                103,
                40,
                50,
                122,
                50,
                40,
                103,
                tda);
        /*
         * Sidebar0b(key, id2, "text1", "text2", "text3", "text4", str1x, str1y, str2x,
         * str2y, str3x, str3y, str4x, str4y, img1x, img1y, img2x, img2y, img3x, img3y,
         * img4x, img4y, tda);
         */
        Sidebar0b(776,
                779,
                "Reap",
                "Chop",
                "Jab",
                "Block",
                42,
                75,
                126,
                75,
                46,
                128,
                125,
                128,
                122,
                103,
                122,
                50,
                40,
                103,
                40,
                50,
                tda);
        /*
         * Sidebar0c(key, id2, id3, "text1", "text2", "text3", str1x, str1y, str2x,
         * str2y, str3x, str3y, img1x, img1y, img2x, img2y, img3x, img3y, tda);
         */
        Sidebar0c(425,
                428,
                7474,
                "Pound",
                "Pummel",
                "Block",
                39,
                75,
                121,
                75,
                42,
                128,
                40,
                103,
                40,
                50,
                122,
                50,
                tda);
        Sidebar0c(1749,
                1752,
                7524,
                "Accurate",
                "Rapid",
                "Longrange",
                33,
                75,
                125,
                75,
                29,
                128,
                40,
                103,
                40,
                50,
                122,
                50,
                tda);
        Sidebar0c(1764,
                1767,
                7549,
                "Accurate",
                "Rapid",
                "Longrange",
                33,
                75,
                125,
                75,
                29,
                128,
                40,
                103,
                40,
                50,
                122,
                50,
                tda);
        Sidebar0c(4446,
                4449,
                7649,
                "Accurate",
                "Rapid",
                "Longrange",
                33,
                75,
                125,
                75,
                29,
                128,
                40,
                103,
                40,
                50,
                122,
                50,
                tda);
        Sidebar0c(5855,
                5857,
                7749,
                "Punch",
                "Kick",
                "Block",
                40,
                75,
                129,
                75,
                42,
                128,
                40,
                50,
                122,
                50,
                40,
                103,
                tda);
        Sidebar0c(6103,
                6132,
                6117,
                "Bash",
                "Pound",
                "Block",
                43,
                75,
                124,
                75,
                42,
                128,
                40,
                103,
                40,
                50,
                122,
                50,
                tda);
        Sidebar0c(8460,
                8463,
                8493,
                "Jab",
                "Swipe",
                "Fend",
                46,
                75,
                124,
                75,
                43,
                128,
                40,
                103,
                40,
                50,
                122,
                50,
                tda);
        Sidebar0c(12290,
                12293,
                12323,
                "Flick",
                "Lash",
                "Deflect",
                44,
                75,
                127,
                75,
                36,
                128,
                40,
                50,
                40,
                103,
                122,
                50,
                tda);
        /*
         * Sidebar0d(key, id2, "text1", "text2", "text3", str1x, str1y, str2x, str2y,
         * str3x, str3y, img1x, img1y, img2x, img2y, img3x, img3y, tda);
         */
        Sidebar0d(328,
                331,
                "Bash",
                "Pound",
                "Focus",
                42,
                66,
                39,
                101,
                41,
                136,
                40,
                120,
                40,
                50,
                40,
                85,
                tda);

        Widget rsi = addInterface(19300);
        addToggleButton(150, 312, 172, 150, 44, "Auto Retaliate");
        rsi.totalChildren(22, 22, 22);
        rsi.child(0, 19000, 92, 26); // Combat level
        rsi.child(2, 19001, 500, 500); // Constitution updating
        rsi.child(1, 150, 21, 153); // auto retaliate
        rsi.child(3, 34555, 500, 500);
        rsi.child(4, 34556, 500, 500);
        rsi.child(4, 19001, 500, 500);
        rsi.child(5, 32002, 500, 500);
        rsi.child(6, 32003, 500, 500);
        rsi.child(7, 32004, 500, 500);
        rsi.child(8, 32005, 500, 500);
        rsi.child(9, 32006, 500, 500);
        rsi.child(10, 33001, 500, 500);
        rsi.child(11, 33002, 500, 500);
        rsi.child(12, 33003, 500, 500);
        rsi.child(13, 33004, 500, 500);
        rsi.child(14, 33005, 500, 500);
        rsi.child(15, 33006, 500, 500);
        rsi.child(16, 33101, 500, 500);
        rsi.child(17, 33102, 500, 500);
        rsi.child(18, 33103, 500, 500);
        rsi.child(19, 33104, 500, 500);
        rsi.child(20, 33105, 500, 500);
        rsi.child(21, 33106, 500, 500);

        addText(34555, "", tda, 0, 0xffffff, true, false);
        addText(34556, "", tda, 0, 0xffffff, true, false);
        addText(19000, "Combat level: %1", tda, 0, ColorConstants.SNOW_WHITE, true, true);

        Widget.get(19000).valueIndexArray = new int[3][3];
        Widget.get(19000).valueIndexArray[0][0] = 24;
        Widget.get(19000).valueIndexArray[0][1] = 0;
        Widget.get(19000).valueIndexArray[0][2] = 0;

        addText(19001, "lolquoi", tda, 0, 0xff981f, true, false);
        addText(32001, "", tda, 0, 0xff981f, true, false);
        addText(32002, "", tda, 0, 0xff981f, true, false);
        addText(32003, "", tda, 0, 0xff981f, true, false);
        addText(32004, "", tda, 0, 0xff981f, true, false);
        addText(32005, "", tda, 0, 0xff981f, true, false);
        addText(32006, "", tda, 0, 0xff981f, true, false);
        addText(33001, "", tda, 0, 0xff981f, true, false);
        addText(33002, "", tda, 0, 0xff981f, true, false);
        addText(33003, "", tda, 0, 0xff981f, true, false);
        addText(33004, "", tda, 0, 0xff981f, true, false);
        addText(33005, "", tda, 0, 0xff981f, true, false);
        addText(33006, "", tda, 0, 0xff981f, true, false);
        addText(33101, "", tda, 0, 0xff981f, true, false);
        addText(33102, "", tda, 0, 0xff981f, true, false);
        addText(33103, "", tda, 0, 0xff981f, true, false);
        addText(33104, "", tda, 0, 0xff981f, true, false);
        addText(33105, "", tda, 0, 0xff981f, true, false);
        addText(33106, "", tda, 0, 0xff981f, true, false);
    }

    public static void Sidebar0a(int id, int id2, int id3, String text1, String text2, String text3, String text4,
                                 int str1x, int str1y, int str2x, int str2y, int str3x, int str3y, int str4x, int str4y, int img1x,
                                 int img1y, int img2x, int img2y, int img3x, int img3y, int img4x, int img4y, TextDrawingArea[] tda) // 4button
    // spec
    {
        Widget rsi = addInterface(id); // 2423
        /* addText(ID, "Text", tda, Size, Colour, Centered); */
        addText(id2, "-2", tda, 3, 0xff981f, true); // 2426
        addText(id2 + 11, text1, tda, 0, 0xff981f, false);
        addText(id2 + 12, text2, tda, 0, 0xff981f, false);
        addText(id2 + 13, text3, tda, 0, 0xff981f, false);
        addText(id2 + 14, text4, tda, 0, 0xff981f, false);
        /* specialBar(ID); */
        rsi.specialBar(id3); // 7599

        rsi.width = 190;
        rsi.height = 261;

        int last = 15;
        int frame = 0;
        rsi.totalChildren(last, last, last);

        rsi.child(frame, id2 + 3, 21, 46);
        frame++; // 2429
        rsi.child(frame, id2 + 4, 104, 99);
        frame++; // 2430
        rsi.child(frame, id2 + 5, 21, 99);
        frame++; // 2431
        rsi.child(frame, id2 + 6, 105, 46);
        frame++; // 2432

        rsi.child(frame, id2 + 7, img1x, img1y);
        frame++; // bottomright 2433
        rsi.child(frame, id2 + 8, img2x, img2y);
        frame++; // topleft 2434
        rsi.child(frame, id2 + 9, img3x, img3y);
        frame++; // bottomleft 2435
        rsi.child(frame, id2 + 10, img4x, img4y);
        frame++; // topright 2436

        rsi.child(frame, id2 + 11, str1x, str1y);
        frame++; // chop 2437
        rsi.child(frame, id2 + 12, str2x, str2y);
        frame++; // slash 2438
        rsi.child(frame, id2 + 13, str3x, str3y);
        frame++; // lunge 2439
        rsi.child(frame, id2 + 14, str4x, str4y);
        frame++; // block 2440

        rsi.child(frame, 19300, 0, 0);
        frame++; // stuffs
        rsi.child(frame, id2, 94, 4);
        frame++; // weapon 2426
        rsi.child(frame, id3, 21, 205);
        frame++; // special attack 7599

        for (int i = id2 + 3; i < id2 + 7; i++) { // 2429 - 2433
            rsi = widgets[i];
            rsi.disabledSprite = Client.getSprite("299.a");
            rsi.enabledSprite = Client.getSprite("300.a");
            rsi.width = 68;
            rsi.height = 44;
        }
    }

    public static void Sidebar0b(int id, int id2, String text1, String text2, String text3, String text4, int str1x,
                                 int str1y, int str2x, int str2y, int str3x, int str3y, int str4x, int str4y, int img1x, int img1y,
                                 int img2x, int img2y, int img3x, int img3y, int img4x, int img4y, TextDrawingArea[] tda) // 4button
    // nospec
    {
        Widget rsi = addInterface(id); // 2423
        /* addText(ID, "Text", tda, Size, Colour, Centered); */
        addText(id2, "-2", tda, 3, 0xff981f, true); // 2426
        addText(id2 + 11, text1, tda, 0, 0xff981f, false);
        addText(id2 + 12, text2, tda, 0, 0xff981f, false);
        addText(id2 + 13, text3, tda, 0, 0xff981f, false);
        addText(id2 + 14, text4, tda, 0, 0xff981f, false);

        rsi.width = 190;
        rsi.height = 261;

        int last = 14;
        int frame = 0;
        rsi.totalChildren(last, last, last);

        rsi.child(frame, id2 + 3, 21, 46);
        frame++; // 2429
        rsi.child(frame, id2 + 4, 104, 99);
        frame++; // 2430
        rsi.child(frame, id2 + 5, 21, 99);
        frame++; // 2431
        rsi.child(frame, id2 + 6, 105, 46);
        frame++; // 2432

        rsi.child(frame, id2 + 7, img1x, img1y);
        frame++; // bottomright 2433
        rsi.child(frame, id2 + 8, img2x, img2y);
        frame++; // topleft 2434
        rsi.child(frame, id2 + 9, img3x, img3y);
        frame++; // bottomleft 2435
        rsi.child(frame, id2 + 10, img4x, img4y);
        frame++; // topright 2436

        rsi.child(frame, id2 + 11, str1x, str1y);
        frame++; // chop 2437
        rsi.child(frame, id2 + 12, str2x, str2y);
        frame++; // slash 2438
        rsi.child(frame, id2 + 13, str3x, str3y);
        frame++; // lunge 2439
        rsi.child(frame, id2 + 14, str4x, str4y);
        frame++; // block 2440

        rsi.child(frame, 19300, 0, 0);
        frame++; // stuffs
        rsi.child(frame, id2, 94, 4);
        frame++; // weapon 2426

        for (int i = id2 + 3; i < id2 + 7; i++) { // 2429 - 2433
            rsi = widgets[i];
            rsi.disabledSprite = Client.getSprite("299.a");
            rsi.enabledSprite = Client.getSprite("300.a");
            rsi.width = 68;
            rsi.height = 44;
        }
    }

    public static void Sidebar0c(int id, int id2, int id3, String text1, String text2, String text3, int str1x,
                                 int str1y, int str2x, int str2y, int str3x, int str3y, int img1x, int img1y, int img2x, int img2y,
                                 int img3x, int img3y, TextDrawingArea[] tda) // 3button
    // spec
    {
        Widget rsi = addInterface(id); // 2423
        /* addText(ID, "Text", tda, Size, Colour, Centered); */
        addText(id2, "-2", tda, 3, 0xff981f, true); // 2426
        addText(id2 + 9, text1, tda, 0, 0xff981f, false);
        addText(id2 + 10, text2, tda, 0, 0xff981f, false);
        addText(id2 + 11, text3, tda, 0, 0xff981f, false);
        /* specialBar(ID); */
        rsi.specialBar(id3); // 7599

        rsi.width = 190;
        rsi.height = 261;

        int last = 12;
        int frame = 0;
        rsi.totalChildren(last, last, last);

        rsi.child(frame, id2 + 3, 21, 99);
        frame++;
        rsi.child(frame, id2 + 4, 105, 46);
        frame++;
        rsi.child(frame, id2 + 5, 21, 46);
        frame++;

        rsi.child(frame, id2 + 6, img1x, img1y);
        frame++; // topleft
        rsi.child(frame, id2 + 7, img2x, img2y);
        frame++; // bottomleft
        rsi.child(frame, id2 + 8, img3x, img3y);
        frame++; // topright

        rsi.child(frame, id2 + 9, str1x, str1y);
        frame++; // chop
        rsi.child(frame, id2 + 10, str2x, str2y);
        frame++; // slash
        rsi.child(frame, id2 + 11, str3x, str3y);
        frame++; // lunge

        rsi.child(frame, 19300, 0, 0);
        frame++; // stuffs
        rsi.child(frame, id2, 94, 4);
        frame++; // weapon
        rsi.child(frame, id3, 21, 205);
        frame++; // special attack 7599

        for (int i = id2 + 3; i < id2 + 6; i++) {
            rsi = widgets[i];
            rsi.disabledSprite = Client.getSprite("299.a");
            rsi.enabledSprite = Client.getSprite("300.a");
            rsi.width = 68;
            rsi.height = 44;
        }
    }

    public static void Sidebar0d(int id, int id2, String text1, String text2, String text3, int str1x, int str1y,
                                 int str2x, int str2y, int str3x, int str3y, int img1x, int img1y, int img2x, int img2y, int img3x,
                                 int img3y, TextDrawingArea[] tda) // 3button
    // nospec
    // (magic intf)
    {
        Widget rsi = addInterface(id); // 2423
        /* addText(ID, "Text", tda, Size, Colour, Centered); */
        addText(id2, "-2", tda, 3, 0xff981f, true); // 2426
        addText(id2 + 9, text1, tda, 0, 0xff981f, false);
        addText(id2 + 10, text2, tda, 0, 0xff981f, false);
        addText(id2 + 11, text3, tda, 0, 0xff981f, false);

        // addText(353, "Spells", tda, 0, 0xff981f, false);
        removeSomething(353);
        addText(354, "Spells", tda, 0, 0xff981f, false);

        addCacheSprite(337, 19, 0, "combaticons");
        addCacheSprite(338, 13, 0, "combaticons2");
        addCacheSprite(339, 14, 0, "combaticons2");

        removeSomething(349);
        addToggleButton(350, 314, 108, 68, 44, "Select");

        rsi.width = 190;
        rsi.height = 261;

        int last = 15;
        int frame = 0;
        rsi.totalChildren(last, last, last);

        rsi.child(frame, id2 + 3, 20, 115);
        frame++;
        rsi.child(frame, id2 + 4, 20, 80);
        frame++;
        rsi.child(frame, id2 + 5, 20, 45);
        frame++;

        rsi.child(frame, id2 + 6, img1x, img1y);
        frame++; // topleft
        rsi.child(frame, id2 + 7, img2x, img2y);
        frame++; // bottomleft
        rsi.child(frame, id2 + 8, img3x, img3y);
        frame++; // topright

        rsi.child(frame, id2 + 9, str1x, str1y);
        frame++; // bash
        rsi.child(frame, id2 + 10, str2x, str2y);
        frame++; // pound
        rsi.child(frame, id2 + 11, str3x, str3y);
        frame++; // focus

        rsi.child(frame, 349, 105, 46);
        frame++; // spell1
        rsi.child(frame, 350, 104, 106);
        frame++; // spell2

        rsi.child(frame, 353, 125, 74);
        frame++; // spell
        rsi.child(frame, 354, 125, 134);
        frame++; // spell

        rsi.child(frame, 19300, 0, 0);
        frame++; // stuffs
        rsi.child(frame, id2, 94, 4);
        frame++; // weapon
    }

    public static void EquipmentTab(TextDrawingArea[] tda) {
        Widget tab = widgets[1644];

        addHoverButton(15201, 574, 574, 40, 40, "Show Equipment Screen", 0, 15202, 1);
        addHoveredButton(15202, 577, 577, 40, 40, 15203);
        addHoverButton(15204, 575, 575, 40, 40, "Items Kept on Death", 0, 15205, 1);
        addHoveredButton(15205, 576, 576, 40, 40, 15206);

        tab.child(23, 15201, 21, 210);
        // tab.child(1, 15226, 95, 250);
        tab.child(24, 15202, 21, 210);
        tab.child(25, 15204, 129, 210);
        tab.child(26, 15205, 129, 210);
        Widget Interface = addTabInterface(27650);
        removeSomething(15201);
        removeSomething(15202);
        removeSomething(15203);
        removeSomething(15204);
        removeSomething(15205);
        removeSomething(15206);
        addButtonWSpriteLoader(27651, 944, "Show Equipment Stats", 41, 40);
        addButtonWSpriteLoader(27654, 944, "Open Items kept on Death", 41, 40);
        addButtonWSpriteLoader(27658, 944, "Toggle Combat Experience", 41, 40);

        Widget.addSpriteLoader(47696, 945);
        Widget.addSpriteLoader(47698, 947);
        Widget.addSpriteLoader(47699, 948);

        addTabInterface(21341);
        addTabInterface(23032);
        setChildren(10, Interface);

        setBounds(27651, 8 + 12, 205, 0, Interface);
        setBounds(47696, 8 + 12, 205, 3, Interface);

        setBounds(27654, 98 - 22, 205, 1, Interface);
        setBounds(47698, 98 - 22, 205, 4, Interface);

        setBounds(27658, 143 - 10, 205, 2, Interface);
        setBounds(47699, 143 - 10, 205, 5, Interface);

        setBounds(1644, 0, 0, 6, Interface);

        addSpriteLoader(27670, 1429);
        addSpriteLoader(27671, 1428);
        setBounds(27670, 37, 4, 7, Interface);
        setBounds(27671, 119, 4, 8, Interface);
        addToItemGroup(27672, 2, 1, 50, 0, true, "Remove", null, null);
        setBounds(27672, 41, 5, 9, Interface);
    }

    public static void addSprite(int ID, int i, int i2, int configId, int configFrame) {
        Widget Tab = addTabInterface(ID);
        Tab.id = ID;
        Tab.parentID = ID;
        Tab.type = 5;
        Tab.atActionType = 0;
        Tab.contentType = 0;
        Tab.width = 512;
        Tab.height = 334;
        Tab.opacity = 0;
        Tab.hoverType = -1;
        Tab.anIntArray245 = new int[1];
        Tab.anIntArray212 = new int[1];
        Tab.anIntArray245[0] = 1;
        Tab.anIntArray212[0] = configId;
        Tab.valueIndexArray = new int[1][3];
        Tab.valueIndexArray[0][0] = 5;
        Tab.valueIndexArray[0][1] = configFrame;
        Tab.valueIndexArray[0][2] = 0;
        Tab.disabledSpriteId = i;
        Tab.enabledSpriteId = i2;

    }

    public static void addHDSprite2(int id, int spriteId, int sprite2) {
        Widget tab = widgets[id] = new Widget();
        tab.id = id;
        tab.parentID = id;
        tab.type = 5;
        tab.advancedSprite = true;
        tab.atActionType = 0;
        tab.contentType = 0;
        tab.opacity = (byte) 0;
        tab.hoverType = 52;
        tab.disabledSpriteId = spriteId;
        tab.enabledSpriteId = sprite2;
        tab.width = 512;
        tab.height = 1024;
    }

    public static void addOptionSprite(int id, int spriteId, int sprite2) {
        Widget tab = widgets[id] = new Widget();
        tab.id = id;
        tab.parentID = id;
        tab.type = 5;
        tab.atActionType = 0;
        tab.contentType = 0;
        tab.opacity = (byte) 0;
        tab.hoverType = 52;
        tab.disabledSprite = Client.getSprite(spriteId + ".s");
        tab.enabledSprite = Client.getSprite(sprite2 + ".s");
        tab.width = 512;
        tab.height = 1024;
    }

    public static void addText(int i, String s, int k, boolean l, boolean m, int a, TextDrawingArea[] TDA, int j,
                               int dsc) {
        Widget rsinterface = addTabInterface(i);
        rsinterface.parentID = i;
        rsinterface.id = i;
        rsinterface.type = 4;
        rsinterface.atActionType = 1;
        rsinterface.width = 174;
        rsinterface.height = 11;
        rsinterface.contentType = 0;
        rsinterface.centerText = l;
        rsinterface.textShadow = m;
        rsinterface.textDrawingAreas = TDA[j];
        rsinterface.message = s;
        rsinterface.aString228 = "";
        rsinterface.anInt219 = 0;
        rsinterface.textColor = k;
        rsinterface.anInt216 = dsc;
        rsinterface.tooltip = s;
    }

    public static void addHovered(int i, int j, String imageName, int w, int h, int IMAGEID) {
        addHoveredButton(i, imageName, j, w, h, IMAGEID);
    }

    public static void addHover(int i, int aT, int contentType, int hoverOver, int sId, String imageName, int width,
                                int height, String text) {
        addHoverButton(i, imageName, sId, width, height, text, contentType, hoverOver, aT);
    }

    public static void addPrayer(int i, int configId, int configFrame, int requiredValues, int spriteOn, int spriteOff,
                                 String tooltip) {
        Widget tab = addTabInterface(i);
        tab.id = i;
        tab.parentID = 5608;
        tab.type = 5;
        tab.atActionType = 4;
        tab.contentType = 0;
        tab.opacity = 0;
        tab.hoverType = -1;
        tab.disabledSprite = Client.getSprite(941);
        tab.enabledSprite = new Sprite("");
        tab.width = 34;
        tab.height = 34;
        tab.anIntArray245 = new int[1];
        tab.anIntArray212 = new int[1];
        tab.anIntArray245[0] = 1;
        tab.anIntArray212[0] = configId;
        tab.valueIndexArray = new int[1][3];
        tab.valueIndexArray[0][0] = 5;
        tab.valueIndexArray[0][1] = configFrame;
        tab.valueIndexArray[0][2] = 0;
        tab.tooltip = tooltip;
        Widget tab2 = addTabInterface(i + 1);
        tab2.id = i + 1;
        tab2.parentID = 5608;
        tab2.type = 5;
        tab2.atActionType = 0;
        tab2.contentType = 0;
        tab2.opacity = 0;
        tab2.hoverType = -1;
        tab2.disabledSprite = Client.getSprite(spriteOn);
        if (spriteOff != -1)
            tab2.enabledSprite = Client.getSprite(spriteOff);
        tab2.width = 34;
        tab2.height = 34;
        tab2.anIntArray245 = new int[1];
        tab2.anIntArray212 = new int[1];
        tab2.anIntArray245[0] = 2;
        tab2.anIntArray212[0] = requiredValues + 1;
        tab2.valueIndexArray = new int[1][3];
        tab2.valueIndexArray[0][0] = 2;
        tab2.valueIndexArray[0][1] = 5;
        tab2.valueIndexArray[0][2] = 0;
        // RSInterface tab3 = addTabInterface(i + 50);
    }

    public static void addCurseWithTooltip(int i, int configId, int configFrame, int requiredValues, int prayerSpriteID,
                                           int Hover, String PrayerName) {

        Widget Interface = addTabInterface(i);
        Interface.parentID = 22500;
        Interface.type = 5;
        Interface.atActionType = 4;
        Interface.contentType = 0;
        Interface.opacity = 0;
        Interface.hoverType = Hover;
        Interface.disabledSpriteId = 480;
        Interface.enabledSpriteId = -1;
        Interface.width = 34;
        Interface.height = 34;
        Interface.anIntArray245 = new int[1];
        Interface.anIntArray212 = new int[1];
        Interface.anIntArray245[0] = 1;
        Interface.anIntArray212[0] = configId;
        Interface.valueIndexArray = new int[1][3];
        Interface.valueIndexArray[0][0] = 5;
        Interface.valueIndexArray[0][1] = configFrame;
        Interface.valueIndexArray[0][2] = 0;
        Interface.tooltip = "Activate@lre@ " + PrayerName;
        Interface = addTabInterface(i + 1);
        Interface.id = i + 1;
        Interface.parentID = 22500;
        Interface.type = 5;
        Interface.atActionType = 0;
        Interface.contentType = 0;
        Interface.opacity = 0;
        Interface.disabledSpriteId = 501 + prayerSpriteID;
        Interface.enabledSpriteId = 481 + prayerSpriteID;
        Interface.width = 34;
        Interface.height = 34;
        Interface.anIntArray245 = new int[1];
        Interface.anIntArray212 = new int[1];
        Interface.anIntArray245[0] = 2;
        Interface.anIntArray212[0] = requiredValues + 1;
        Interface.valueIndexArray = new int[1][3];
        Interface.valueIndexArray[0][0] = 2;
        Interface.valueIndexArray[0][1] = 5;
        Interface.valueIndexArray[0][2] = 0;
    }
    public static void exchangeShopInterface(TextDrawingArea[] tda) {
		Widget tab = addInterface(52300);
		addSpriteLoader(52301, 873);
		addToItemGroup(52302, 13, 10, 4, 4, true, new String[] { "Value", null, null, null, null });
		addButtonWSpriteLoader(52303, 1068, "Close Window", 21, 21);
		addText(52304, "Artifacts exchange burn rates", 0xf9f909, true, true, 100, tda, 2);
		addButtonWSpriteLoader(52305, 389, "Go back", 55, 20);
		addText(52306, "Back", ColorConstants.RED1, true, true, 100, tda, 2);
		
		
		tab.totalChildren(6);
		tab.child(0, 52301, 10, 12);
		tab.child(1, 52302, 20, 50);
		tab.child(2, 52303, 478-10, 10+10);
		tab.child(3, 52304, 251, 20);
		tab.child(4, 52305, 15, 20);
		tab.child(5, 52306, 41, 23);
	}
    public static void viewdropsinterface(TextDrawingArea[] tda) {
        Widget tab = addInterface(28300);
        addSpriteLoader(28301, 291); // Background
        addButtonWSpriteLoader(28302, 1068, "Close Window", 21, 21); // Close Button
        addText(28303, "Artifact Burn Rates", 0xf9f909, true, true, 100, tda, 2);

        // Scroll Container
        int scrollId = 28304;
        int scrollChild = 28305;
        Widget scroll = addInterface(scrollId);
        scroll.width = 400+55;
        scroll.height = 210;
        scroll.scrollMax = 900;

        int index = 0;

        scroll.totalChildren(8); // 4 labels + 4 item groups

        // Common
        addText(28306, "Common (1/3)", ColorConstants.WHITE, false, true, 100, tda, 2);
        scroll.child(index++, 28306, 10, 10);
        addToItemGroup(28307, 12, 4, 5, 5, true, new String[] { "Value", null, null, null, null });
        scroll.child(index++, 28307, 10, 30);

        // Uncommon
        addText(28308, "Uncommon (1/20)", ColorConstants.WHITE, false, true, 100, tda, 2);
        scroll.child(index++, 28308, 10, 110-20);
        addToItemGroup(28309, 12, 4, 5, 5, true, new String[] { "Value", null, null, null, null });
        scroll.child(index++, 28309, 10, 130-20);

        // Rare
        addText(28310, "Rare (1/120)", ColorConstants.WHITE, false, true, 100, tda, 2);
        scroll.child(index++, 28310, 10, 210-20);
        addToItemGroup(28311, 12, 4, 5, 5, true, new String[] { "Value", null, null, null, null });
        scroll.child(index++, 28311, 10, 230-20);

        // Ultra Rare
        addText(28312, "Ultra Rare (1/1000)", ColorConstants.WHITE, false, true, 100, tda, 2);
        scroll.child(index++, 28312, 10, 310+50-10);
        addToItemGroup(28313, 12, 4, 5, 5, true, new String[] { "Value", null, null, null, null });
        scroll.child(index++, 28313, 10, 330+50-10);

        // Main Container
        tab.totalChildren(5);
        tab.child(0, 28301, 10, 12);           // background
        tab.child(1, 28302, 478-10, 10+10);    // close
        tab.child(2, 28303, 251, 20);          // title
        tab.child(3, scrollId, 20, 55);        // scroll container
        tab.child(4, scrollChild, 20, 50);     // content scroll overlay
    }
    public static void donationDealsInterface(TextDrawingArea[] tda) {
        Widget tab = addTabInterface(28320);
        tab.width = 512;
        tab.height = 334;
        tab.totalChildren(7); // Background, Title, Total Donated, 2 Bars, Progress Text, Scroll

        addSpriteLoader(28321, 1544); // Background
        addText(28322, "Donation Deals Progress - ESC to close", 0xffcc00, true, true, 100, tda, 2);
        addText(28323, "Total Donated: $0", 0xffffff, true, true, 100, tda, 1);
        addText(28350, "0 / 5000", 0xffffff, true, true, 100, tda, 1);
        addProgressBar(28324, 400, 25, 0, 0xFF0000, 0x00FF00); // background
        addProgressBar(28325, 400, 25, 0, 0xFF0000, 0x00FF00); // fill

        tab.child(0, 28321, 50, 10);
        tab.child(1, 28322, 250, 20);
        tab.child(2, 28323, 250, 50);
        tab.child(3, 28324, 60, 80);
        tab.child(4, 28325, 60, 80);
        tab.child(5, 28350, 260, 86);
        tab.child(6, 28351, 60, 120); // Scroll container position

        // === Scrollable child ===
        int scrollId = 28351;
        Widget scroll = addInterface(scrollId);
        scroll.width = 380;
        scroll.height = 180; // Visible area
        scroll.scrollMax = 640; // enough to scroll through all ranks

        String[] labels = new String[]{
            "$10 - Bronze box", "$25 - Iron box", "$50 - Steel box", "$100 - Mithril box", "$150 - Adamant box", "$200 - Rune box",
            "$300 - Dragon box", "$400 - Barrows box", "$500 - Crystal box", "$600 - Onyx box", "$800 - Zenyte box", "$1000 - Elite box",
            "$1250 - Master box", "$1500 - Grandmaster box", "$2000 - Legend box"
        };

        int baseY = 0;
        int spacingY = 40;
        int labelX = 20;
        int buttonX = 250;
        int idStart = 28400;

        scroll.totalChildren(labels.length * 2);

        for (int i = 0; i < labels.length; i++) {
            int labelId = idStart + (i * 2);
            int buttonId = labelId + 1;
            int yOffset2 = baseY +7+ (i * spacingY);
            int yOffset = baseY+ (i * spacingY);

            addText(labelId, labels[i], 0xffffff, false, true, 100, tda, 0);
            addButtonWSpriteLoader(buttonId, 1438, "Claim", 364, 29);

            scroll.child(i * 2+1, labelId, labelX, yOffset2);
            scroll.child(i * 2 , buttonId, buttonX-245, yOffset);
        }
    }

    public static void exchangeBurnInterface(TextDrawingArea[] tda) {
        Widget tab = addInterface(52400);
        addSpriteLoader(52401, 5659);
        addButtonWSpriteLoader(52402, 1068, "Close Window", 21, 21);
        addButtonWSpriteLoader(52403, 2602, "Exchange Store", 143, 35);
        addButtonWSpriteLoader(52404, 2602, "View-burn rates", 143, 35);
        addButtonWSpriteLoader(52405, 2602, "Unlock Pets", 143, 35);

        // NEW BUTTON: Withdraw
        addButtonWSpriteLoader(52415, 2603, "Burn artifacts", 143, 35);

        addText(52406, "0", ColorConstants.GREEN, true, true, 100, tda, 2);
        addText(52407, "Burn Artifacts Interface", ColorConstants.ORANGE, true, true, 100, tda, 2);
        addText(52408, "Total Exchange points", ColorConstants.ORANGE, true, true, 100, tda, 2);
        addText(52409, "Exchange store", ColorConstants.ORANGE, true, true, 100, tda, 2);
        addText(52410, "View-Burn Rates", ColorConstants.ORANGE, true, true, 100, tda, 2);
        addText(52411, "Unlock Pets", ColorConstants.ORANGE, true, true, 100, tda, 2);
        addText(52412, "@cya@Tip: @yel@Burn your rare artifacts", 0xf9f909, true, true, 100, tda, 0);
        addText(52413, "for exclusive pets", 0xf9f909, true, true, 100, tda, 0);
        addText(52414, "<img=60>.", ColorConstants.BRIGHTER_ORANGE, true, true, 100, tda, 2);

        // NEW TEXT for Withdraw button
        addText(52416, "Burn Artifacts", ColorConstants.RED, true, true, 100, tda, 2);
        addText(52417, "<img=107>.", ColorConstants.BRIGHTER_ORANGE, true, true, 100, tda, 2);
        addText(52418, "<img=100>.", ColorConstants.BRIGHTER_ORANGE, true, true, 100, tda, 2);
        tab.totalChildren(18);

        tab.child(0, 52401, 50, 75);
        tab.child(1, 52402, 430, 80);
        tab.child(2, 52403, 140-33, 200-20+20);
        tab.child(3, 52404, 340-33, 150-20);
        tab.child(4, 52405, 140-33, 175-25);
        tab.child(5, 52406, 180, 135);
        tab.child(6, 52407, 250, 85);
        tab.child(7, 52408, 180, 115);
        tab.child(8, 52409, 181, 210-20+20);
        tab.child(9, 52410, 378, 160-20);
        tab.child(10, 52411, 176, 183-25);
        tab.child(11, 52412, 376, 170);
        tab.child(12, 52413, 377, 180+2);
      
        tab.child(13, 52417, 120, 212);
        tab.child(15, 52418, 120+5, 161);

        // NEW WITHDRAW BUTTON POSITION (modify as needed)
        tab.child(14, 52415, 340-33, 200);  // button position
        tab.child(16, 52416, 380, 210);     // text above/below button
        tab.child(17, 52414, 120+30+170, 212);
    }

    public static void emoteTab() {
        Widget tab = addTabInterface(147);
        Widget scroll = addTabInterface(148);
        tab.totalChildren(1);
        tab.child(0, 148, 0, 1);
        addEmoteButton(168, 337, "Yes", 41, 47);
        addEmoteButton(169, 338, "No", 41, 47);
        addEmoteButton(164, 339, "Bow", 41, 47);
        addEmoteButton(165, 340, "Angry", 41, 47);
        addEmoteButton(162, 341, "Think", 41, 47);
        addEmoteButton(163, 342, "Wave", 41, 47);
        addEmoteButton(13370, 343, "Shrug", 41, 47);
        addEmoteButton(171, 344, "Cheer", 41, 47);
        addEmoteButton(167, 345, "Beckon", 41, 47);
        addEmoteButton(170, 346, "Laugh", 41, 47);
        addEmoteButton(13366, 347, "Jump for Joy", 41, 47);
        addEmoteButton(13368, 374, "Yawn", 41, 47);
        addEmoteButton(166, 348, "Dance", 41, 47);
        addEmoteButton(13363, 349, "Jig", 41, 47);
        addEmoteButton(13364, 350, "Spin", 41, 47);
        addEmoteButton(13365, 351, "Headbang", 41, 47);
        addEmoteButton(161, 352, "Cry", 41, 47);
        addEmoteButton(11100, 353, "Blow kiss", 41, 47);
        addEmoteButton(13362, 354, "Panic", 41, 47);
        addEmoteButton(13367, 355, "Raspberry", 41, 47);
        addEmoteButton(172, 356, "Clap", 41, 47);
        addEmoteButton(13369, 357, "Salute", 41, 47);
        addEmoteButton(13383, 358, "Goblin Bow", 41, 47);
        addEmoteButton(13384, 359, "Goblin Salute", 41, 47);
        addEmoteButton(667, 360, "Glass Box", 41, 47);
        addEmoteButton(6503, 361, "Climb Rope", 41, 47);
        addEmoteButton(6506, 362, "Lean On Air", 41, 47);
        addEmoteButton(666, 363, "Glass Wall", 41, 47);
        addEmoteButton(18464, 364, "Zombie Walk", 41, 47);
        addEmoteButton(18465, 365, "Zombie Dance", 41, 47);
        addEmoteButton(15166, 366, "Scared", 41, 47);
        addEmoteButton(18686, 367, "Rabbit Hop", 41, 47);
        addEmoteButton(154, 368, "Skillcape Emote", 41, 47);
        scroll.totalChildren(33);
        scroll.child(0, 168, 10, 7);
        scroll.child(1, 169, 54, 7);
        scroll.child(2, 164, 98, 14);
        scroll.child(3, 165, 137, 7);
        scroll.child(4, 162, 9, 56);
        scroll.child(5, 163, 48, 56);
        scroll.child(6, 13370, 95, 56);
        scroll.child(7, 171, 137, 56);
        scroll.child(8, 167, 7, 105);
        scroll.child(9, 170, 51, 105);
        scroll.child(10, 13366, 95, 104);
        scroll.child(11, 13368, 139, 105);
        scroll.child(12, 166, 6, 154);
        scroll.child(13, 13363, 50, 154);
        scroll.child(14, 13364, 90, 154);
        scroll.child(15, 13365, 135, 154);
        scroll.child(16, 161, 8, 204);
        scroll.child(17, 11100, 51, 203);
        scroll.child(18, 13362, 99, 204);
        scroll.child(19, 13367, 137, 203);
        scroll.child(20, 172, 10, 253);
        scroll.child(21, 13369, 53, 253);
        scroll.child(22, 13383, 88, 258);
        scroll.child(23, 13384, 138, 252);
        scroll.child(24, 667, 2, 303);
        scroll.child(25, 6503, 49, 302);
        scroll.child(26, 6506, 93, 302);
        scroll.child(27, 666, 137, 302);
        scroll.child(28, 18464, 9, 352);
        scroll.child(29, 18465, 50, 352);
        scroll.child(30, 15166, 94, 356);
        scroll.child(31, 18686, 141, 353);
        scroll.child(32, 154, 5, 401);
        scroll.width = 173;
        scroll.height = 258;
        scroll.scrollMax = 460;
    }

    public static void addEmoteButton(int id, int sid, String tooltip, int w, int h) {
        Widget tab = widgets[id] = new Widget();
        tab.id = id;
        tab.parentID = id;
        tab.type = 5;
        tab.atActionType = 1;
        tab.contentType = 0;
        tab.opacity = (byte) 0;
        tab.hoverType = 52;
        tab.disabledSprite = Client.getSprite(sid + ".png_e");
        tab.enabledSprite = Client.getSprite(sid + ".png_e");
        tab.width = w;
        tab.height = h;
        tab.tooltip = tooltip;
    }

    public static void optionTab(TextDrawingArea[] tda) {
        Widget tab = addTabInterface(904);
        Widget energy = widgets[149];
        energy.textColor = 0xff9933;
        addOptionSprite(905, 377, 377);
        addOptionSprite(907, 378, 378);
        addOptionSprite(909, 379, 379);
        addOptionSprite(951, 380, 380);
        addOptionSprite(953, 381, 381);
        addOptionSprite(955, 382, 382);
        addOptionSprite(947, 383, 383);
        addOptionSprite(949, 384, 384);
        // run button here
        addButton(950, 376, 376, 40, 39, "Graphic Options", 5);
        addConfigButton(152, 904, 385, 386, 40, 40, "Toggle-run", 1, 5, 173);
        addConfigButton(906, 904, 387, 388, 32, 16, "Dark", 1, 5, 166);
        addConfigButton(908, 904, 389, 390, 32, 16, "Normal", 2, 5, 166);
        addConfigButton(910, 904, 391, 392, 32, 16, "Bright", 3, 5, 166);
        addConfigButton(912, 904, 393, 394, 32, 16, "Very Bright", 4, 5, 166);
        addConfigButton(930, 904, 395, 396, 26, 16, "Music Off", 4, 5, 168);
        addConfigButton(931, 904, 397, 398, 26, 16, "Music Level-1", 3, 5, 168);
        addConfigButton(932, 904, 399, 400, 26, 16, "Music Level-2", 2, 5, 168);
        addConfigButton(933, 904, 401, 402, 26, 16, "Music Level-3", 1, 5, 168);
        addConfigButton(934, 904, 403, 404, 24, 16, "Music Level-4", 0, 5, 168);
        addConfigButton(941, 904, 395, 396, 26, 16, "Sound Effects Off", 4, 5, 169);
        addConfigButton(942, 904, 397, 398, 26, 16, "Sound Effects Level-1", 3, 5, 169);
        addConfigButton(943, 904, 399, 400, 26, 16, "Sound Effects Level-2", 2, 5, 169);
        addConfigButton(944, 904, 401, 402, 26, 16, "Sound Effects Level-3", 1, 5, 169);
        addConfigButton(945, 904, 403, 404, 24, 16, "Sound Effects Level-4", 0, 5, 169);
        addConfigButton(913, 904, 385, 386, 40, 40, "Toggle-Mouse Buttons", 0, 5, 170);
        addConfigButton(915, 904, 385, 386, 40, 40, "Toggle-Chat Effects", 0, 5, 171);
        addConfigButton(957, 904, 385, 386, 40, 40, "Toggle-Split Private Chat", 1, 5, 287);
        addConfigButton(12464, 904, 385, 386, 40, 40, "Toggle-Accept Aid", 0, 5, 427);
        tab.totalChildren(29);
        int x = 0;
        int y = 2;
        tab.child(0, 905, 13 + x, 10 + y);
        tab.child(1, 906, 48 + x, 18 + y);
        tab.child(2, 908, 80 + x, 18 + y);
        tab.child(3, 910, 112 + x, 18 + y);
        tab.child(4, 912, 144 + x, 18 + y);
        tab.child(5, 907, 14 + x, 55 + y);
        tab.child(6, 930, 49 + x, 61 + y);
        tab.child(7, 931, 75 + x, 61 + y);
        tab.child(8, 932, 101 + x, 61 + y);
        tab.child(9, 933, 127 + x, 61 + y);
        tab.child(10, 934, 151 + x, 61 + y);
        tab.child(11, 909, 13 + x, 99 + y);
        tab.child(12, 941, 49 + x, 104 + y);
        tab.child(13, 942, 75 + x, 104 + y);
        tab.child(14, 943, 101 + x, 104 + y);
        tab.child(15, 944, 127 + x, 104 + y);
        tab.child(16, 945, 151 + x, 104 + y);
        tab.child(17, 913, 15, 153);
        tab.child(18, 955, 19, 159);
        tab.child(19, 915, 75, 153);
        tab.child(20, 953, 79, 160);
        tab.child(21, 957, 135, 153);
        tab.child(22, 951, 139, 159);
        tab.child(23, 12464, 15, 208);
        tab.child(24, 949, 20, 213);
        tab.child(25, 152, 75, 208);
        tab.child(26, 947, 87, 212);
        tab.child(27, 149, 80, 231);
        tab.child(28, 950, 135, 208);
    }

    /*
     * Clan chat tab interface
     */
    private static void clanChatTabInterface() {
        Widget tab = addInterface(29328);

        Interface.addHover(29329, 29330, 97, "Edit Clan");
        Interface.addHovered(29330, 98, 29331);

        Interface.addHover(29332, 29333, 97, "Join/Leave Clan");
        Interface.addHovered(29333, 98, 29334);

        addText(29335, "Join Chat", fonts, 0, 0xFE9A22, true, true);
        addText(29336, "Clan Setup", fonts, 0, 0xFE9A22, true, true);

        addText(29338, "Clan Chat", 0xff9b00, true, true, fonts[1]);
        addText(29340, "Talking in: @whi@Not in chat", 0xff9b00, false, true, fonts[0]);

        addText(29450, "Owner: @yel@None", 0xff9b00, false, true, fonts[0]);
        addText(29454, "Clan Chat", 0xff9b00, true, true, 52, fonts, 2);

        Interface.addSprite(29339, 99);

        tab.totalChildren(12);
        int childId = 0;
        tab.child(childId++, 29339, 5, 62 - 7);
        tab.child(childId++, 29343, 0, 68 - 7);
        tab.child(childId++, 29329, 96, 226);
        tab.child(childId++, 29330, 96, 226);
        tab.child(childId++, 29332, 16 - 6, 226);
        tab.child(childId++, 29333, 16 - 6, 226);
        tab.child(childId++, 29335, 52 - 6, 236);
        tab.child(childId++, 29336, 132, 236);
        tab.child(childId++, 29338, 95, 1);
        tab.child(childId++, 29340, 10, 15 + 10);
        tab.child(childId++, 29450, 10, 28 + 10);
        tab.child(childId++, 29454, 93, 6);

        rebuildClanChatList(0, new ClanChatMember[500]);
    }

    public static void rebuildClanChatList(int memberOptions, ClanChatMember[] members) {
        int maximumMembers = 500;
        int totalMembers = 0;

        int memberChildId = 23100;
        int iconChildId = memberChildId + maximumMembers;
        int statusChildId = 24100;

        if (Widget.widgets[memberChildId] == null) {
            /*
             * Initialize widgets.
             */
            for (int i = 0; i < maximumMembers; i++) {
                addText(memberChildId + i, "", fonts, 0, 0xffffff, false, true);
                addText(iconChildId + i, "", fonts, 0, 0xffffff, false, true);
                addText(statusChildId + i, "", fonts, 0, 0x44D04B, false, true);
            }
        } else {
            for (int i = 0; i < maximumMembers; i++) {
                ClanChatMember member = members[i];
                if (member == null) {
                    addText(memberChildId + i, "", fonts, 0, 0xffffff, false, true);
                    addText(iconChildId + i, "", fonts, 0, 0xffffff, false, true);
                    addText(statusChildId + i, "", fonts, 0, 0x44D04B, false, true);
                    continue;
                }

                int rankId = member.getRank();
                if (rankId == -1) {
                    addText(iconChildId + i, "", fonts, 0, 0xffffff, false, true);
                } else {
                    addSprite(iconChildId + i, Client.getSprite(713 + rankId));
                }

                addClanChatListTextWithOptions(memberChildId + i,
                        member.getUsername(),
                        Widget.fonts,
                        0,
                        0xffffff,
                        200,
                        11,
                        memberOptions);
                addText(statusChildId + i, "World 1", fonts, 0, 0x44D04B, false, true);
                totalMembers++;
            }
        }

        Widget list = addInterface(29343);
        list.totalChildren(maximumMembers * 3);

        for (int i = 0; i < maximumMembers; i++) {
            list.child(i, memberChildId + i, 27, 1 + (i * 12));
            list.child(i + maximumMembers, iconChildId + i, 15, 2 + (i * 12));
            list.child(i + maximumMembers * 2, statusChildId + i, 124, 1 + (i * 12));
        }

        get(29454).message = "Clan Chat" + (totalMembers > 0 ? " (" + totalMembers + "/" + maximumMembers + ")" : "");
        get(29335).message = totalMembers == 0 ? "Join Chat" : "Leave Chat";
        list.height = 154;
        list.width = 172;

        list.scrollMax = 12 * totalMembers + 3;
        if (list.scrollMax < list.height) {
            list.scrollMax = list.height + 1;
        }
    }

    public static void addText(int childId, String text, int color, boolean center, boolean shadow,
                               TextDrawingArea rsFont) {
        Widget rsi = Widget.addInterface(childId);
        rsi.parentID = childId;
        rsi.id = childId;
        rsi.type = 4;
        rsi.atActionType = 0;
        rsi.width = 0;
        rsi.height = 11;
        rsi.contentType = 0;
        rsi.opacity = 0;
        rsi.hoverType = -1;
        rsi.centerText = center;
        rsi.textShadow = shadow;
        rsi.textDrawingAreas = rsFont;
        rsi.message = "";
        rsi.textColor = color;
    }

    public static void addText(int id, String text, TextDrawingArea tda[], int idx, int color, boolean center,
                               boolean shadow, boolean cc) {
        Widget tab = addTabInterface(id);
        tab.parentID = id;
        tab.id = id;
        tab.type = 4;
        tab.atActionType = 0;
        tab.width = 0;
        tab.height = 11;
        tab.contentType = 0;
        tab.opacity = 0;
        tab.hoverType = -1;
        tab.centerText = center;
        tab.textShadow = shadow;
        tab.textDrawingAreas = tda[idx];
        tab.message = text;
        tab.aString228 = "";
        tab.textColor = color;
        tab.anInt219 = 0;
        tab.anInt216 = 0;
        tab.anInt239 = 0;
    }

    public static void addText(int i, String s, int k, boolean l, boolean m, int a, TextDrawingArea[] TDA, int j) {
        Widget RSInterface = addInterface(i);
        RSInterface.parentID = i;
        RSInterface.id = i;
        RSInterface.type = 4;
        RSInterface.atActionType = 0;
        RSInterface.width = 0;
        RSInterface.height = 0;
        RSInterface.contentType = 0;
        RSInterface.opacity = 0;
        RSInterface.hoverType = a;
        RSInterface.centerText = l;
        RSInterface.textShadow = m;
        RSInterface.textDrawingAreas = TDA[j];
        RSInterface.message = s;
        RSInterface.aString228 = "";
        RSInterface.textColor = k;
    }

    public static Widget addText(int id, String text, TextDrawingArea tda[], int idx, int color, boolean center,
                                 boolean shadow) {
        Widget tab = addTabInterface(id);
        tab.parentID = id;
        tab.id = id;
        tab.type = 4;
        tab.atActionType = 0;
        tab.width = 0;
        tab.height = 11;
        tab.contentType = 0;
        tab.opacity = 0;
        tab.hoverType = -1;
        tab.centerText = center;
        tab.textShadow = shadow;
        tab.textDrawingAreas = tda[idx];
        tab.message = text;
        tab.aString228 = "";
        tab.textColor = color;
        tab.anInt219 = 0;
        tab.anInt216 = 0;
        tab.anInt239 = 0;
        return tab;
    }

    public static void addHoverText(int id, String text, String tooltip, TextDrawingArea tda[], int idx, int color,
                                    boolean center, boolean aBoolean268, int width) {
        Widget rsinterface = addInterface(id);
        rsinterface.id = id;
        rsinterface.parentID = id;
        rsinterface.type = 4;
        rsinterface.atActionType = 1;
        rsinterface.width = width;
        rsinterface.height = 11;
        rsinterface.contentType = 0;
        rsinterface.opacity = 0;
        rsinterface.hoverType = -1;
        rsinterface.centerText = center;
        rsinterface.textShadow = aBoolean268;
        rsinterface.textDrawingAreas = tda[idx];
        rsinterface.message = text;
        rsinterface.aString228 = "";
        rsinterface.textColor = color;
        rsinterface.anInt219 = 0;
        rsinterface.textColor = 0xffffff;
        rsinterface.anInt239 = 0;
        rsinterface.tooltip = tooltip;
    }

    public static void addButton(int id, String tooltip, int w, int h) {
        Widget tab = widgets[id] = new Widget();
        tab.id = id;
        tab.parentID = id;
        tab.type = 5;
        tab.atActionType = 1;
        tab.contentType = 0;
        tab.opacity = (byte) 0;
        tab.hoverType = 52;
        tab.disabledSprite = null;
        tab.enabledSprite = null;
        tab.enabledSpriteId = -1;
        tab.disabledSpriteId = -1;
        tab.itemSpriteId1 = -1;
        tab.itemSpriteId2 = -1;
        tab.width = w;
        tab.height = h;
        tab.tooltip = tooltip;
    }

    public static Widget addColorHover(int id, int width, int height, int color, byte opacity) {
        Widget component = addInterface(id);

        component.id = id;
        component.type = 14;
        component.width = width;
        component.height = height;
        component.fillColor = color;
        component.opacity = opacity;

        return component;

    }

    public static void addButtonWSpriteLoader(int id, int sprite, String tooltip, int w, int h) {
        Widget tab = widgets[id] = new Widget();
        tab.id = id;
        tab.parentID = id;
        tab.type = 5;
        tab.atActionType = 1;
        tab.contentType = 0;
        tab.opacity = (byte) 0;
        tab.hoverType = 52;
        if (sprite != -1) {
            tab.disabledSprite = Client.getSprite(sprite);
            tab.enabledSprite = Client.getSprite(sprite);
        }
        tab.width = w;
        tab.height = h;
        tab.tooltip = tooltip;
    }

    public static void addConfigButton(int ID, int pID, int bID, int bID2, int width, int height, String tT,
                                       int configID, int aT, int configFrame) {
        Widget Tab = addTabInterface(ID);
        Tab.parentID = pID;
        Tab.id = ID;
        Tab.type = 5;
        Tab.atActionType = aT;
        Tab.contentType = 0;
        Tab.width = width;
        Tab.height = height;
        Tab.opacity = 0;
        Tab.hoverType = -1;
        Tab.anIntArray245 = new int[1];
        Tab.anIntArray212 = new int[1];
        Tab.anIntArray245[0] = 1;
        Tab.anIntArray212[0] = configID;
        Tab.valueIndexArray = new int[1][3];
        Tab.valueIndexArray[0][0] = 5;
        Tab.valueIndexArray[0][1] = configFrame;
        Tab.valueIndexArray[0][2] = 0;
        Tab.disabledSprite = Client.getSprite(bID + ".s");
        Tab.enabledSprite = Client.getSprite(bID2 + ".s");
        Tab.tooltip = tT;
    }

    public static void addSprite(int id, int spriteId, String spriteName) {
        Widget rsi = Widget.widgets[id] = new Widget();
        rsi.id = id;
        rsi.parentID = id;
        rsi.type = 5;
        rsi.atActionType = 0;
        rsi.contentType = 0;
        rsi.disabledSprite = Client.getSprite(spriteName + " " + spriteId);
        rsi.enabledSprite = Client.getSprite(spriteName + " " + spriteId);
        rsi.width = rsi.disabledSprite.myWidth;
        rsi.height = rsi.disabledSprite.myHeight - 2;
        rsi.disabledSpriteId = -1;
        rsi.enabledSpriteId = -1;
    }

    public static void addSkillChatSprite(int id, int skill) {
        addSpriteLoader(id, 779 + skill);
    }

    public static void addHoverButton(int i, int disabledSprite, int enabledSprite, int width, int height, String text,
                                      int contentType, int hoverOver, int aT) {// hoverable
        // button
        Widget tab = addTabInterface(i);
        tab.id = i;
        tab.parentID = i;
        tab.type = 5;
        tab.atActionType = aT;
        tab.contentType = contentType;
        tab.opacity = 0;
        tab.hoverType = hoverOver;
        tab.disabledSpriteId = disabledSprite;
        tab.enabledSpriteId = enabledSprite;
        tab.width = width;
        tab.height = height;
        tab.tooltip = text;
    }

    public static void addHoveredButton(int i, int disabledSprite, int enabledSprite, int w, int h, int IMAGEID) {
        Widget tab = addTabInterface(i);
        tab.parentID = i;
        tab.id = i;
        tab.type = 0;
        tab.atActionType = 0;
        tab.width = w;
        tab.height = h;
        tab.isMouseoverTriggered = true;
        tab.opacity = 0;
        tab.hoverType = -1;
        tab.scrollMax = 0;
        addHoverImage(IMAGEID, disabledSprite, enabledSprite);
        tab.totalChildren(1);
        tab.child(0, IMAGEID, 0, 0);
    }

    public static void addHoverButton(int i, String imageName, int j, int width, int height, String text,
                                      int contentType, int hoverOver, int aT) {// hoverable
        // button
        Widget tab = addTabInterface(i);
        tab.id = i;
        tab.parentID = i;
        tab.type = 5;
        tab.atActionType = aT;
        tab.contentType = contentType;
        tab.opacity = 0;
        tab.hoverType = hoverOver;
        if (!imageName.equals("b")) {
            tab.disabledSprite = imageLoader(j, imageName);
            tab.enabledSprite = imageLoader(j, imageName);
        }
        tab.width = width;
        tab.height = height;
        tab.tooltip = text;
    }

    public static void addTransparentSpriteWSpriteLoader(int id, int spriteId, int opacity) {
        Widget tab = widgets[id] = new Widget();
        tab.id = id;
        tab.parentID = id;
        tab.type = 9;
        tab.atActionType = 0;
        tab.contentType = 0;
        tab.opacity = (byte) opacity;
        tab.customOpacity = opacity;
        tab.hoverType = 52;
        tab.disabledSprite = Client.getSprite(spriteId);
        tab.enabledSprite = Client.getSprite(spriteId);
        tab.width = 512;
        tab.height = 334;
        tab.drawsTransparent = true;
    }

    public static void addHoverButtonWSpriteLoader(int i, int spriteId, int width, int height, String text,
                                                   int contentType, int hoverOver, int aT) {// hoverable
        // button
        Widget tab = addTabInterface(i);
        tab.id = i;
        tab.parentID = i;
        tab.type = 5;
        tab.atActionType = aT;
        tab.contentType = contentType;
        tab.opacity = 0;
        tab.hoverType = hoverOver;
        tab.disabledSprite = Client.getSprite(spriteId);
        tab.enabledSprite = Client.getSprite(spriteId);
        tab.width = width;
        tab.height = height;
        tab.tooltip = text;
    }

    public static void addHoverButtonWSpriteLoader(int i, String spriteId, int width, int height, String text,
                                                   int contentType, int hoverOver, int aT) {// hoverable
        // button
        Widget tab = addTabInterface(i);
        tab.id = i;
        tab.parentID = i;
        tab.type = 5;
        tab.atActionType = aT;
        tab.contentType = contentType;
        tab.opacity = 0;
        tab.hoverType = hoverOver;
        tab.disabledSprite = Client.getSprite(spriteId);
        tab.enabledSprite = Client.getSprite(spriteId);
        tab.width = width;
        tab.height = height;
        tab.tooltip = text;
    }

    public static void addHoveredImageWSpriteLoader(int i, String spriteId, int w, int h, int imgInterface) {
        Widget tab = addTabInterface(i);
        tab.id = i;
        tab.parentID = i;
        tab.type = 0;
        tab.atActionType = 0;
        tab.contentType = 0;
        tab.opacity = 0;
        tab.hoverType = -1;
        tab.scrollMax = 0;
        tab.isMouseoverTriggered = true;
        tab.width = w;
        tab.height = h;
        addHoverImageWSpriteLoader(imgInterface, spriteId);
        tab.totalChildren(1);
        tab.child(0, imgInterface, 0, 0);
    }

    public static void addHoveredImageWSpriteLoader(int i, int spriteId, int w, int h, int imgInterface) {
        Widget tab = addTabInterface(i);
        tab.id = i;
        tab.parentID = i;
        tab.type = 0;
        tab.atActionType = 0;
        tab.contentType = 0;
        tab.opacity = 0;
        tab.hoverType = -1;
        tab.scrollMax = 0;
        tab.isMouseoverTriggered = true;
        tab.width = w;
        tab.height = h;
        addHoverImageWSpriteLoader(imgInterface, spriteId);
        tab.totalChildren(1);
        tab.child(0, imgInterface, 0, 0);
    }

    public static void addHoverImageWSpriteLoader(int i, String spriteId) {
        Widget tab = addTabInterface(i);
        tab.id = i;
        tab.parentID = i;
        tab.type = 5;
        tab.atActionType = 0;
        tab.contentType = 0;
        tab.width = 512;
        tab.height = 334;
        tab.opacity = 0;
        tab.hoverType = 52;
        tab.disabledSprite = Client.getSprite(spriteId);
        tab.enabledSprite = Client.getSprite(spriteId);
    }

    public static void addHoverImageWSpriteLoader(int i, int spriteId) {
        Widget tab = addTabInterface(i);
        tab.id = i;
        tab.parentID = i;
        tab.type = 5;
        tab.atActionType = 0;
        tab.contentType = 0;
        tab.width = 512;
        tab.height = 334;
        tab.opacity = 0;
        tab.hoverType = 52;
        tab.disabledSprite = Client.getSprite(spriteId);
        tab.enabledSprite = Client.getSprite(spriteId);
    }

    public static void addHoveredButton(int i, String imageName, int j, int w, int h, int IMAGEID) {
        Widget tab = addTabInterface(i);
        tab.parentID = i;
        tab.id = i;
        tab.type = 0;
        tab.atActionType = 0;
        tab.width = w;
        tab.height = h;
        tab.isMouseoverTriggered = true;
        tab.opacity = 0;
        tab.hoverType = -1;
        tab.scrollMax = 0;
        if (i != 24655) {
            addHoverImage(IMAGEID, j, j, imageName);
        } else {
            addHoverImage(1, IMAGEID, j, j, imageName);
        }
        tab.totalChildren(1);
        tab.child(0, IMAGEID, 0, 0);
    }

    public static void addHoverImage(int i, int j, int k) {
        Widget tab = addTabInterface(i);
        tab.id = i;
        tab.parentID = i;
        tab.type = 5;
        tab.atActionType = 0;
        tab.contentType = 0;
        tab.width = 512;
        tab.height = 334;
        tab.opacity = 0;
        tab.hoverType = 52;
        tab.disabledSpriteId = j;
        tab.enabledSpriteId = k;
    }

    public static void addHoverImage(int i, int j, int k, String name) {
        Widget tab = addTabInterface(i);
        tab.id = i;
        tab.parentID = i;
        tab.type = 5;
        tab.atActionType = 0;
        tab.contentType = 0;
        tab.width = 512;
        tab.height = 334;
        tab.opacity = 0;
        tab.hoverType = 52;
        tab.disabledSprite = imageLoader(j, name);
        tab.enabledSprite = imageLoader(k, name);
    }

    public static void addHoverImage(int a, int i, int j, int k, String name) {
        Widget tab = addTabInterface(i);
        tab.id = i;
        tab.parentID = i;
        tab.type = 5;
        tab.atActionType = 0;
        tab.contentType = 0;
        tab.width = 512;
        tab.height = 334;
        tab.opacity = 0;
        tab.hoverType = 52;
        tab.disabledSpriteId = j;
        tab.enabledSpriteId = k;
    }

    public static Widget addTabInterface(int id) {
        Widget tab = widgets[id] = new Widget();
        tab.id = id;// 250
        tab.parentID = id;// 236
        tab.type = 0;// 262
        tab.atActionType = 0;// 217
        tab.contentType = 0;
        tab.width = 512;// 220
        tab.height = 700;// 267
        tab.opacity = (byte) 0;
        tab.hoverType = -1;// Int 230
        return tab;
    }

    public static void method208(boolean flag, Model model) {
        int i = 0;// was parameter
        int j = 5;// was parameter
        if (flag)
            return;
        modelCache.unlinkAll();
        if (model != null && j != 4)
            modelCache.removeFromCache(model, (j << 16) + i);
    }

    public static Sprite imageLoader(int i, String s) {
        return Client.getSprite(s + " " + i);
    }

    private static Sprite getSprite(int spriteId, StreamLoader streamLoader, String spriteName) {
        if (spriteName.equals("headicons") && spriteId == 0)
            return null;
        long l = (TextClass.method585(spriteName) << 8) + (long) spriteId;
        Sprite sprite = (Sprite) spriteCache.insertFromCache(l);
        if (sprite != null)
            return sprite;
        try {
            sprite = new Sprite(streamLoader, spriteName, spriteId);
            spriteCache.removeFromCache(sprite, l);
        } catch (Exception _ex) {
            System.out.println("Unable to load sprite: " + spriteName + " " + spriteId);
            return null;
        }
        return sprite;
    }

    public static void clearModelCache(boolean flag, Model model) {
        int i = 0;// was parameter
        int j = 5;// was parameter
        if (flag)
            return;
        modelCache.unlinkAll();
        if (model != null && j != 4)
            modelCache.removeFromCache(model, (j << 16) + i);
    }

    public static void addChar(int ID) {
        Widget t = widgets[ID] = new Widget();
        t.id = ID;
        t.parentID = ID;
        t.type = 6;
        t.atActionType = 0;
        t.contentType = 328;
        t.width = 180;
        t.height = 190;
        t.transparancy = 0;
        t.hoverType = 0;
        t.modelZoom = 560;
        t.modelRotation1 = 30;
        t.modelRotation2 = 0;
        t.anInt257 = -1;
        t.anInt258 = -1;
    }

    public static void setBounds(int ID, int X, int Y, int frame, Widget RSinterface) {
        RSinterface.children[frame] = ID;
        RSinterface.childX[frame] = X;
        RSinterface.childY[frame] = Y;
    }

    public static void addButton(int i, int j, int enabled, int W, int H, String S, int AT) {
        Widget RSInterface = addInterface(i);
        RSInterface.id = i;
        RSInterface.parentID = i;
        RSInterface.type = 5;
        RSInterface.atActionType = AT;
        RSInterface.contentType = 0;
        RSInterface.opacity = 0;
        RSInterface.hoverType = 52;
        RSInterface.disabledSpriteId = j;
        RSInterface.enabledSpriteId = enabled;
        RSInterface.width = W;
        RSInterface.height = H;
        RSInterface.tooltip = S;
    }

    public static void addSmallCloseButton(int child, int hoverChild, int hoverImageChild) {
        addHoverButtonWSpriteLoader(child, 737, 16, 16, "Close", 250, hoverChild, 3);
        addHoveredImageWSpriteLoader(hoverChild, 738, 16, 16, hoverImageChild);
    }

    public static void addCloseButton(int child, int hoverChild, int hoverImageChild) {
        addHoverButtonWSpriteLoader(child, 740, 21, 21, "Close", 250, hoverChild, 3);
        addHoveredImageWSpriteLoader(hoverChild, 741, 21, 21, hoverImageChild);
    }

    public static void addToItemGroup(Widget rsi, int w, int h, int x, int y, boolean actions, String action1,
                                      String action2, String action3) {
        rsi.width = w;
        rsi.height = h;
        rsi.inv = new int[w * h];
        rsi.stacks = new int[w * h];
        rsi.itemOpacity = new int[w * h];
        Arrays.fill(rsi.itemOpacity, -1);
        rsi.usableItemInterface = false;
        rsi.isInventoryInterface = false;
        rsi.invSpritePadX = x;
        rsi.invSpritePadY = y;
        rsi.spritesX = new int[20];
        rsi.spritesY = new int[20];
        rsi.sprites = new Sprite[20];
        rsi.actions = new String[5];
        if (actions) {
            rsi.actions[0] = action1;
            rsi.actions[1] = action2;
            rsi.actions[2] = action3;
        }
        rsi.type = 2;
    }

    public static void addToItemGroup(int id, int w, int h, int x, int y, boolean hasActions, String[] actions) {
        Widget rsi = addInterface(id);
        rsi.width = w;
        rsi.height = h;
        rsi.inv = new int[w * h];
        rsi.stacks = new int[w * h];
        rsi.itemOpacity = new int[w * h];
        Arrays.fill(rsi.itemOpacity, -1);
        rsi.usableItemInterface = false;
        rsi.isInventoryInterface = false;
        rsi.invSpritePadX = x;
        rsi.invSpritePadY = y;
        rsi.spritesX = new int[20];
        rsi.spritesY = new int[20];
        rsi.sprites = new Sprite[20];
        rsi.actions = new String[5];
        if (hasActions) {
            rsi.actions = actions;
        }
        rsi.type = 2;
    }

    private static void equipmentScreenInterface(TextDrawingArea[] wid) {
        Widget tab = addTabInterface(15106);
        addSpriteLoader(45107, 857);
        addSmallCloseButton(45210, 45211, 45212);

        addText(45111, "", wid, 2, 0xe4a146, false, true);
        addText(45112, "Attack bonuses", wid, 2, 0xFF8900, false, true);
        addText(45113, "Defence bonuses", wid, 2, 0xFF8900, false, true);
        addText(45114, "Other bonuses", wid, 2, 0xFF8900, false, true);

        addText(35834, "Ranged Strength: 0", wid, 1, 0xFF8900, false, true);
        addText(35835, "Magic Damage: 100%", wid, 1, 0xFF8900, false, true);
        addText(35836, "Weight: ", wid, 1, 0xFF8900, false, true);
        addText(35837, "0", wid, 1, 0xFF8900, false, true);
        addText(35838, "Drop Rate:", wid, 1, 0xFE9A22, false, true);
        addText(35839, "", wid, 1, 0xFE9A22, false, true);
        // addText(35840, "Double Drop Rate Bonus", wid, 1, 0xFE9A22, true, true);
        for (int i = 1675; i <= 1686; i++) {
            textSize(i, wid, 1);
        }
        addChar(15125);
        tab.totalChildren(53);
        tab.child(0, 45107, 15, 5);
        tab.child(1, 45210, 476, 8);
        tab.child(2, 45211, 476, 8);
        tab.child(3, 45111, 14, 30);
        int Child = 4;
        int Y = 45;
        for (int i = 1675; i <= 1679; i++) {
            tab.child(Child, i, 29, Y);
            Child++;
            Y += 14;
        }
        tab.child(9, 1680, 29, 137); // 161
        tab.child(10, 1681, 29, 153);
        tab.child(11, 1682, 29, 168);
        tab.child(12, 1683, 29, 183);
        tab.child(13, 1684, 29, 197);
        tab.child(14, 1685, 29, 262 - 24);
        tab.child(17, 1686, 29, 276 - 24);
        tab.child(15, 15125, 170, 200);
        tab.child(16, 45112, 24, 30);
        tab.child(18, 45113, 24, 122); // 147
        tab.child(19, 45114, 24, 223);
        tab.child(20, 1645, 104 + 295, 149 - 52);
        tab.child(21, 1646, 399, 163);
        tab.child(22, 1647, 399, 163);
        tab.child(23, 1648, 399, 58 + 146);
        tab.child(24, 1649, 26 + 22 + 297 - 2, 110 - 44 + 118 - 13 + 5);
        tab.child(25, 1650, 321 + 22, 58 + 154);
        tab.child(26, 1651, 321 + 134, 58 + 118);
        tab.child(27, 1652, 321 + 134, 58 + 154);
        tab.child(28, 1653, 321 + 48, 58 + 81);
        tab.child(29, 1654, 321 + 107, 58 + 81);
        tab.child(30, 1655, 321 + 58, 58 + 42);
        tab.child(31, 1656, 321 + 112, 58 + 41);
        tab.child(32, 1657, 321 + 78, 58 + 4);
        tab.child(33, 1658, 321 + 37, 58 + 43);
        tab.child(34, 1659, 321 + 78, 58 + 43);
        tab.child(35, 1660, 321 + 119, 58 + 43);
        tab.child(36, 1661, 321 + 22, 58 + 82);
        tab.child(37, 1662, 321 + 78, 58 + 82);
        tab.child(38, 1663, 321 + 134, 58 + 82);
        tab.child(39, 1664, 321 + 78, 58 + 122);
        tab.child(40, 1665, 321 + 78, 58 + 162);
        tab.child(41, 1666, 321 + 22, 58 + 162);
        tab.child(42, 1667, 321 + 134, 58 + 162);
        tab.child(43, 1688, 50 + 297 - 2, 110 - 13 + 5);

        tab.child(44, 35834, 29, 262 + 4);
        tab.child(45, 35835, 29, 276 + 4);
        tab.child(46, 35836, 29, 290 + 4);
        tab.child(47, 35837, 29 + wid[1].getTextWidth("Weight:") + 1, 290 + 4);
        tab.child(48, 35838, 350, 260 + 4);
        tab.child(49, 35839, 350, 280 + 4);

        for (int i = 1675; i <= 1686; i++) {
            Widget rsi = widgets[i];
            rsi.textColor = 0xFF9200;
            rsi.centerText = false;
        }///u can do ::rsi dw, it was the last change
        addSpriteLoader(27673, 1429);
        tab.child(50, 27673, 358, 62);
        addSpriteLoader(27674, 1428);
        tab.child(51, 27674, 440, 62);
        addToItemGroup(27675, 2, 1, 50, 0, true, "Unequip", null, null);
        tab.child(52, 27675, 361, 64);
    }

    public static void addSpriteLoader(int childId, int spriteId) {
        Widget rsi = Widget.widgets[childId] = new Widget();
        rsi.id = childId;
        rsi.parentID = childId;
        rsi.type = 5;
        rsi.atActionType = 0;
        rsi.contentType = 0;
        rsi.disabledSprite = Client.getSprite(spriteId);
        rsi.enabledSprite = Client.getSprite(spriteId);
        rsi.width = rsi.disabledSprite.myWidth;
        rsi.height = rsi.enabledSprite.myHeight - 2;
    }

    public static Widget addToItemGroup(int id, int w, int h, int x, int y, boolean actions, String action1,
                                        String action2, String action3) {
        Widget rsi = addInterface(id);

        rsi.width = w;
        rsi.height = h;
        rsi.inv = new int[w * h];
        rsi.stacks = new int[w * h];
        rsi.usableItemInterface = false;
        rsi.isInventoryInterface = false;
        // rsi.interfaceShown = false;
        rsi.invSpritePadX = x;
        rsi.invSpritePadY = y;
        rsi.spritesX = new int[20];
        rsi.spritesY = new int[20];
        rsi.sprites = new Sprite[20];
        rsi.actions = new String[5];
        rsi.itemOpacity = new int[w * h];
        Arrays.fill(rsi.itemOpacity, -1);
        if (actions) {
            rsi.actions[0] = action1;
            rsi.actions[1] = action2;
            rsi.actions[2] = action3;
        }
        rsi.type = 2;
        return rsi;
    }

    public static void npcTasksInterface(TextDrawingArea[] tda) {
        Widget main = addInterface(65400);

        Widget.addTransparentSpriteWSpriteLoader(65401, 1411, 250);
        // addSpriteLoader(65401, 1411);
        Interface.addClickableText(65260, "Close", "close", tda, 0, 0xFE972F, true, true, 50, 12);
        // addClickableText(65250, "Close", "close", fonts, 0, 0xFE972F, true, true, 50,
        // 10);
        // Interface.addClickableText(65250, "Close", "close", fonts, 0, 0xFE972F, true,
        // true, 50, 10);

        // Interface.addButton(65250, 737, "Close Interface");
        addText(65202, "Retro tasks portal", ColorConstant.RS_YELLOW, true, true, 100, tda, 2);
        addText(65203, "Task list", ColorConstant.SNOW_WHITE, true, true, 100, tda, 2);
        addText(65220, "Click on a task", 0xffa256, false, true, 100, tda, 0);
        addText(65221, "To see it's description", 0xffa256, false, true, 100, tda, 0);
        addText(65222, "note: you get the reward", 0xffa256, false, true, 100, tda, 0);
        addText(65223, "once you complete a task", 0xffa256, false, true, 100, tda, 0);
        addText(65224,
                "task information",
                ColorConstant.SNOW_WHITE,
                false,
                true,
                100,
                tda,
                2);
        addText(65225, "", 0xffa256, false, true, 100, tda, 0);
        addText(65226, "", 0xffa256, false, true, 100, tda, 0);
        addText(65227, "Task rewards", ColorConstant.SNOW_WHITE, false, true, 100, tda, 2);

        addHoverButtonWSpriteLoader(65231, 1394, 339, 33, "Teleport", -1, 65232, 1);
        addHoveredImageWSpriteLoader(65232, 1395, 339, 331, 65233);

        addText(65234, "Click to Teleport<img=8>", tda, 2, ColorConstants.ORANGE, false, true);

        addHoverButtonWSpriteLoader(65235, 1413, 43, 32, "Collect rewards", -1, 65236, 1);
        addHoveredImageWSpriteLoader(65236, 1414, 43, 32, 65237);
        addText(65230, "", ColorConstant.RS_YELLOW, false, true, 100, tda, 2);

     

        main.totalChildren(17);
        main.child(0, 65401, 18, 5);
        main.child(1, 65202, 270-12, 11+5+12);
        main.child(2, 65203, 80+50, 73);
        main.child(3, 65204, 182+50, 210-6);
        main.child(4, 65206, 60-5, 93);

        /**
         * Text childs for description
         */
        main.child(5, 65220, 220+30, 70 + 23+5);
        main.child(6, 65221, 220+30, 85 + 23+5-3);
        main.child(7, 65222, 220+30, 85 + 15 + 23+5-6);
        main.child(8, 65223, 220+30, 85 + 15 + 15 + 23+5-9);
        main.child(9, 65224, 270, 73);
        main.child(10, 65225, 220+30, 85 + 15 + 15 + 15 + 15 + 23);
        main.child(11, 65226, 220+30, 85 + 15 + 15 + 15 + 23);
        main.child(12, 65227, 280, 188);
        main.child(13, 65235, 390 + 13, 179); // button claim reward
        main.child(14, 65236, 390 + 13, 179);// button hover
        main.child(15, 65260, 450-55, 15+16);
        // main.child(16, 65231, 174, 292-5-12);//173, 302 //264, 303
        // main.child(17, 65232, 174, 292-5-12);
        // main.child(18, 65234, 264+3, 293-11);
        main.child(16, 65230, 288 + 10, 185 + 24); // text claim reward

     
        Widget scroll = addTabInterface(65204); // item scroll
        scroll.totalChildren(1);
        scroll.child(0, 65205, 8, 10);
        addToItemGroup(65205, 6, 6, 10, 15, true, null, null, null);
        scroll.height = 70;
        scroll.width = 250-40;
        scroll.scrollMax = 70;

        Widget tasks = addTabInterface(65206); // task scroll
        tasks.totalChildren(40);
        tasks.height = 215-55;
        tasks.width = 157;
        tasks.scrollMax = 700;
        int id = 65607;
        int index = 0;
        int child = 0;
        int x = 29;
        int y = 0;
        for (int i = 0; i < 40; i++) {
            Interface.addClickableText(id,
                    "" + id,
                    "Select",
                    tda,
                    0,
                    0xeb981f,
                    false,
                    true,
                    632,
                    13);
            tasks.child(child++, id++, x, y + 2);

            y += 15;
        }
    }

    public static void addItemOnInterface(int childId, int interfaceId, String[] options) {
        Widget rsi = widgets[childId] = new Widget();
        rsi.actions = new String[10];
        rsi.spritesX = new int[20];
        rsi.inv = new int[30];
        rsi.stacks = new int[30];
        rsi.itemOpacity = new int[30];
        Arrays.fill(rsi.itemOpacity, -1);
        rsi.spritesY = new int[20];
        rsi.children = new int[0];
        rsi.childX = new int[0];
        rsi.childY = new int[0];
        for (int i = 0; i < rsi.actions.length; i++) {
            if (i < options.length) {
                if (options[i] != null) {
                    rsi.actions[i] = options[i];
                }
            }
        }
        rsi.centerText = true;
        rsi.aBoolean227 = false;
        rsi.replaceItems = false;
        rsi.usableItemInterface = false;
        rsi.isInventoryInterface = false;
        rsi.aBoolean259 = true;
        rsi.invSpritePadX = 23;
        rsi.invSpritePadY = 22;
        rsi.height = 5;
        rsi.width = 6;
        rsi.parentID = interfaceId;
        rsi.id = childId;
        rsi.type = 2;
    }

    private static void shopInterface() {
        Widget rsinterface = widgets[3900];
        rsinterface.inv = new int[50];
        rsinterface.stacks = new int[50];
        rsinterface.itemOpacity = new int[50];
        Arrays.fill(rsinterface.itemOpacity, -1);
        rsinterface.drawInfinity = true;
        rsinterface.width = 10;
        rsinterface.height = 5;
        rsinterface.xOffset = -40;
        rsinterface.invSpritePadX = 14;
        rsinterface.invSpritePadY = 14;
    }

    /*
     * Friends list tab interface
     */
    private static void friendsTabInterface(TextDrawingArea[] tda) {
        Widget tab = addTabInterface(5065);
        Widget list = widgets[5066];
        addText(5067, "Friends List", tda, 1, 0xff9933, true, true);
        addText(5070, "Add Friend", tda, 0, 0xff9933, false, true);
        addText(5071, "Delete Friend", tda, 0, 0xff9933, false, true);
        addSpriteLoader(16126, 808);
        addSpriteLoader(16127, 812);
        addHoverButtonWSpriteLoader(5068, 810, 72, 32, "Add Friend", 201, 5072, 1);
        addHoveredImageWSpriteLoader(5072, 811, 72, 32, 5073);
        addHoverButtonWSpriteLoader(5069, 810, 72, 32, "Delete Friend", 202, 5074, 1);
        addHoveredImageWSpriteLoader(5074, 811, 72, 32, 5075);
        tab.totalChildren(11);
        tab.child(0, 5067, 95, 4);
        tab.child(1, 16127, 0, 25);
        tab.child(2, 16126, 0, 221);
        tab.child(3, 5066, 0, 24);
        tab.child(4, 16126, 0, 22);
        tab.child(5, 5068, 15, 226);
        tab.child(6, 5072, 15, 226);
        tab.child(7, 5069, 103, 226);
        tab.child(8, 5074, 103, 226);
        tab.child(9, 5070, 25, 237);
        tab.child(10, 5071, 106, 237);
        list.height = 196;
        list.width = 174;
        int id = 5092;
        for (int i = 0; id <= 5191 && i <= 99; i++) {
            list.children[i] = id;
            list.childX[i] = 3;
            list.childY[i] = list.childY[i] - 7;
            id++;
        }

        id = 5192;
        for (int i = 100; id <= 5291 && i <= 199; i++) {
            list.children[i] = id;
            list.childX[i] = 131;
            list.childY[i] = list.childY[i] - 7;
            id++;
        }
    }

    /**
     * Level up interfaces
     */
    public static void levelUpInterfaces() {
        Widget attack = widgets[6247];
        Widget defence = widgets[6253];
        Widget str = widgets[6206];
        Widget hits = widgets[6216];
        Widget rng = widgets[4443];
        Widget pray = widgets[6242];
        Widget mage = widgets[6211];
        Widget cook = widgets[6226];
        Widget wood = widgets[4272];
        Widget flet = widgets[6231];
        Widget fish = widgets[6258];
        Widget fire = widgets[4282];
        Widget craf = widgets[6263];
        Widget smit = widgets[6221];
        Widget mine = widgets[4416];
        Widget herb = widgets[6237];
        Widget agil = widgets[4277];
        Widget thie = widgets[4261];
        Widget slay = widgets[12122];
        Widget farm = addTabInterface(52_789);
        Widget rune = widgets[4267];
        Widget cons = widgets[7267];
        Widget hunt = addTabInterface(8267);
        Widget summ = addTabInterface(9267);
        Widget dung = addTabInterface(10267);
        addSkillChatSprite(29578, 0);
        addSkillChatSprite(29579, 1);
        addSkillChatSprite(29580, 2);
        addSkillChatSprite(29581, 3);
        addSkillChatSprite(29582, 4);
        addSkillChatSprite(29583, 5);
        addSkillChatSprite(29584, 6);
        addSkillChatSprite(29585, 7);
        addSkillChatSprite(29586, 8);
        addSkillChatSprite(29587, 9);
        addSkillChatSprite(29588, 10);
        addSkillChatSprite(29589, 11);
        addSkillChatSprite(29590, 12);
        addSkillChatSprite(29591, 13);
        addSkillChatSprite(29592, 14);
        addSkillChatSprite(29593, 15);
        addSkillChatSprite(29594, 16);
        addSkillChatSprite(29595, 17);
        addSkillChatSprite(29596, 18);
        addSkillChatSprite(29603, 19);
        addSkillChatSprite(29598, 20);
        addSkillChatSprite(29599, 21);
        addSkillChatSprite(29600, 22);
        addSkillChatSprite(29601, 23);
        addSkillChatSprite(29602, 24);
        setChildren(4, attack);
        setBounds(29578, 20, 30, 0, attack);
        setBounds(4268, 80, 15, 1, attack);
        setBounds(4269, 80, 45, 2, attack);
        setBounds(358, 95, 75, 3, attack);
        setChildren(4, defence);
        setBounds(29579, 20, 30, 0, defence);
        setBounds(4268, 80, 15, 1, defence);
        setBounds(4269, 80, 45, 2, defence);
        setBounds(358, 95, 75, 3, defence);
        setChildren(4, str);
        setBounds(29580, 20, 30, 0, str);
        setBounds(4268, 80, 15, 1, str);
        setBounds(4269, 80, 45, 2, str);
        setBounds(358, 95, 75, 3, str);
        setChildren(4, hits);
        setBounds(29581, 20, 30, 0, hits);
        setBounds(4268, 80, 15, 1, hits);
        setBounds(4269, 80, 45, 2, hits);
        setBounds(358, 95, 75, 3, hits);
        setChildren(4, rng);
        setBounds(29582, 20, 30, 0, rng);
        setBounds(4268, 80, 15, 1, rng);
        setBounds(4269, 80, 45, 2, rng);
        setBounds(358, 95, 75, 3, rng);
        setChildren(4, pray);
        setBounds(29583, 20, 30, 0, pray);
        setBounds(4268, 80, 15, 1, pray);
        setBounds(4269, 80, 45, 2, pray);
        setBounds(358, 95, 75, 3, pray);
        setChildren(4, mage);
        setBounds(29584, 20, 30, 0, mage);
        setBounds(4268, 80, 15, 1, mage);
        setBounds(4269, 80, 45, 2, mage);
        setBounds(358, 95, 75, 3, mage);
        setChildren(4, cook);
        setBounds(29585, 20, 30, 0, cook);
        setBounds(4268, 80, 15, 1, cook);
        setBounds(4269, 80, 45, 2, cook);
        setBounds(358, 95, 75, 3, cook);
        setChildren(4, wood);
        setBounds(29586, 20, 30, 0, wood);
        setBounds(4268, 80, 15, 1, wood);
        setBounds(4269, 80, 45, 2, wood);
        setBounds(358, 95, 75, 3, wood);
        setChildren(4, flet);
        setBounds(29587, 20, 30, 0, flet);
        setBounds(4268, 80, 15, 1, flet);
        setBounds(4269, 80, 45, 2, flet);
        setBounds(358, 95, 75, 3, flet);
        setChildren(4, fish);
        setBounds(29588, 20, 30, 0, fish);
        setBounds(4268, 80, 15, 1, fish);
        setBounds(4269, 80, 45, 2, fish);
        setBounds(358, 95, 75, 3, fish);
        setChildren(4, fire);
        setBounds(29589, 20, 30, 0, fire);
        setBounds(4268, 80, 15, 1, fire);
        setBounds(4269, 80, 45, 2, fire);
        setBounds(358, 95, 75, 3, fire);
        setChildren(4, craf);
        setBounds(29590, 20, 30, 0, craf);
        setBounds(4268, 80, 15, 1, craf);
        setBounds(4269, 80, 45, 2, craf);
        setBounds(358, 95, 75, 3, craf);
        setChildren(4, smit);
        setBounds(29591, 20, 30, 0, smit);
        setBounds(4268, 80, 15, 1, smit);
        setBounds(4269, 80, 45, 2, smit);
        setBounds(358, 95, 75, 3, smit);
        setChildren(4, mine);
        setBounds(29592, 20, 30, 0, mine);
        setBounds(4268, 80, 15, 1, mine);
        setBounds(4269, 80, 45, 2, mine);
        setBounds(358, 95, 75, 3, mine);
        setChildren(4, herb);
        setBounds(29593, 20, 30, 0, herb);
        setBounds(4268, 80, 15, 1, herb);
        setBounds(4269, 80, 45, 2, herb);
        setBounds(358, 95, 75, 3, herb);
        setChildren(4, agil);
        setBounds(29594, 20, 30, 0, agil);
        setBounds(4268, 80, 15, 1, agil);
        setBounds(4269, 80, 45, 2, agil);
        setBounds(358, 95, 75, 3, agil);
        setChildren(4, thie);
        setBounds(29595, 20, 30, 0, thie);
        setBounds(4268, 80, 15, 1, thie);
        setBounds(4269, 80, 45, 2, thie);
        setBounds(358, 95, 75, 3, thie);
        setChildren(4, slay);
        setBounds(29596, 20, 30, 0, slay);
        setBounds(4268, 80, 15, 1, slay);
        setBounds(4269, 80, 45, 2, slay);
        setBounds(358, 95, 75, 3, slay);
        setChildren(4, farm);
        setBounds(29603, 20, 30, 0, farm);
        setBounds(4268, 80, 15, 1, farm);
        setBounds(4269, 80, 45, 2, farm);
        setBounds(358, 95, 75, 3, farm);
        setChildren(4, rune);
        setBounds(29598, 20, 30, 0, rune);
        setBounds(4268, 80, 15, 1, rune);
        setBounds(4269, 80, 45, 2, rune);
        setBounds(358, 95, 75, 3, rune);
        setChildren(3, cons);
        setBounds(4268, 80, 15, 0, cons);
        setBounds(4269, 80, 45, 1, cons);
        setBounds(358, 95, 75, 2, cons);
        setChildren(4, hunt);
        setBounds(29600, 20, 30, 0, hunt);
        setBounds(4268, 80, 15, 1, hunt);
        setBounds(4269, 80, 45, 2, hunt);
        setBounds(358, 95, 75, 3, hunt);
        setChildren(4, summ);
        setBounds(29601, 20, 30, 0, summ);
        setBounds(4268, 80, 15, 1, summ);
        setBounds(4269, 80, 45, 2, summ);
        setBounds(358, 95, 75, 3, summ);
        setChildren(4, dung);
        setBounds(29602, 20, 30, 0, dung);
        setBounds(4268, 80, 15, 1, dung);
        setBounds(4269, 80, 45, 2, dung);
        setBounds(358, 95, 75, 3, dung);
    }

    /*
     * Ignore list tab interface
     */
    private static void ignoreTabInterface(TextDrawingArea[] tda) {
        Widget tab = addTabInterface(5715);
        Widget list = widgets[5716];
        addText(5717, "Ignore List", tda, 1, 0xff9933, true, true);
        addText(5720, "Add Name", tda, 0, 0xff9933, false, true);
        addText(5721, "Delete Name", tda, 0, 0xff9933, false, true);
        addHoverButtonWSpriteLoader(5718, 810, 72, 32, "Add Name", 501, 5722, 1);
        addHoveredImageWSpriteLoader(5722, 811, 72, 32, 5723);
        addHoverButtonWSpriteLoader(5719, 810, 72, 32, "Delete Name", 502, 5724, 1);
        addHoveredImageWSpriteLoader(5724, 811, 72, 32, 5725);
        tab.totalChildren(11);
        tab.child(0, 5717, 95, 4);
        tab.child(1, 16127, 0, 25);
        tab.child(2, 16126, 0, 221);
        tab.child(3, 5716, 0, 24);
        tab.child(4, 16126, 0, 22);
        tab.child(5, 5718, 15, 226);
        tab.child(6, 5722, 15, 226);
        tab.child(7, 5719, 103, 226);
        tab.child(8, 5724, 103, 226);
        tab.child(9, 5720, 27, 237);
        tab.child(10, 5721, 108, 237);
        list.height = 196;
        list.width = 174;
        int id = 5742;
        for (int i = 0; id <= 5841 && i <= 99; i++) {
            list.children[i] = id;
            list.childX[i] = 3;
            list.childY[i] = list.childY[i] - 7;
            id++;
        }
    }

    private static void prayerTabInterface() {
        Widget prayerMenu = addTabInterface(5608);
        int index = 0;
        int prayIndex = 0;
        addText(687, "", 0xff981f, false, true, -1, fonts, 1);
        addSpriteLoader(25105, 813);
        addPrayerWithTooltip(25000, 0, 83, 0, prayIndex, 25052, "Activate @lre@Thick Skin");
        prayIndex++;
        addPrayerWithTooltip(25002, 0, 84, 3, prayIndex, 25054, "Activate @lre@Burst of Strength");
        prayIndex++;
        addPrayerWithTooltip(25004, 0, 85, 6, prayIndex, 25056, "Activate @lre@Clarity of Thought");
        prayIndex++;
        addPrayerWithTooltip(25006, 0, 601, 7, prayIndex, 25058, "Activate @lre@Sharp Eye");
        prayIndex++;
        addPrayerWithTooltip(25008, 0, 602, 8, prayIndex, 25060, "Activate @lre@Mystic Will");
        prayIndex++;
        addPrayerWithTooltip(25010, 0, 86, 9, prayIndex, 25062, "Activate @lre@Rock Skin");
        prayIndex++;
        addPrayerWithTooltip(25012,
                0,
                87,
                12,
                prayIndex,
                25064,
                "Activate @lre@Superhuman Strength");
        prayIndex++;
        addPrayerWithTooltip(25014, 0, 88, 15, prayIndex, 25066, "Activate @lre@Improved Reflexes");
        prayIndex++;
        addPrayerWithTooltip(25016, 0, 89, 18, prayIndex, 25068, "Activate @lre@Rapid Restore");
        prayIndex++;
        addPrayerWithTooltip(25018, 0, 90, 21, prayIndex, 25070, "Activate @lre@Rapid Heal");
        prayIndex++;
        addPrayerWithTooltip(25020, 0, 91, 24, prayIndex, 25072, "Activate @lre@Protect Item");
        prayIndex++;
        addPrayerWithTooltip(25022, 0, 603, 25, prayIndex, 25074, "Activate @lre@Hawk Eye");
        prayIndex++;
        addPrayerWithTooltip(25024, 0, 604, 26, prayIndex, 25076, "Activate @lre@Mystic Lore");
        prayIndex++;
        addPrayerWithTooltip(25026, 0, 92, 27, prayIndex, 25078, "Activate @lre@Steel Skin");
        prayIndex++;
        addPrayerWithTooltip(25028, 0, 93, 30, prayIndex, 25080, "Activate @lre@Ultimate Strength");
        prayIndex++;
        addPrayerWithTooltip(25030,
                0,
                94,
                33,
                prayIndex,
                25082,
                "Activate @lre@Incredible Reflexes");
        prayIndex++;
        addPrayerWithTooltip(25032,
                0,
                95,
                36,
                prayIndex,
                25084,
                "Activate @lre@Protect from Magic");
        prayIndex++;
        addPrayerWithTooltip(25034,
                0,
                96,
                39,
                prayIndex,
                25086,
                "Activate @lre@Protect from Missles");
        prayIndex++;
        addPrayerWithTooltip(25036,
                0,
                97,
                42,
                prayIndex,
                25088,
                "Activate @lre@Protect from Melee");
        prayIndex++;
        addPrayerWithTooltip(25038, 0, 605, 43, prayIndex, 25090, "Activate @lre@Eagle Eye");
        prayIndex++;
        addPrayerWithTooltip(25040, 0, 606, 44, prayIndex, 25092, "Activate @lre@Mystic Might");
        prayIndex++;
        addPrayerWithTooltip(25042, 0, 98, 45, prayIndex, 25094, "Activate @lre@Retribution");
        prayIndex++;
        addPrayerWithTooltip(25044, 0, 99, 48, prayIndex, 25096, "Activate @lre@Redemption");
        prayIndex++;
        addPrayerWithTooltip(25046, 0, 100, 51, prayIndex, 25098, "Activate @lre@Smite");
        prayIndex++;
        addPrayerWithTooltip(25048, 0, 607, 59, prayIndex, 25100, "Activate @lre@Chivalry");
        prayIndex++;
        addPrayerWithTooltip(25050, 0, 608, 69, prayIndex, 25102, "Activate @lre@Piety");
        prayIndex++;
        //
        addPrayerWithTooltip(25052, 0, 708, 71, Client.getSprite(942), Client.getSprite(950), 25104,
                "Activate @lre@Rigour");
        prayIndex++;
        addPrayerWithTooltip(25054, 0, 709, 72, Client.getSprite(943), Client.getSprite(949), 25106,
                "Activate @lre@Augury");
        prayIndex++;

        int w = 60, h = 28;
        int i1 = 25054;
        addTooltip(i1 += 2, "Level 01\\nThick Skin\\nIncreases your Defence by 5%", w, h);
        addTooltip(i1 += 2, "Level 04\\nBurst of Strength\\nIncreases your Strength by 5%", w, h);
        addTooltip(i1 += 2, "Level 07\\nClarity of Thought\\nIncreases your Attack by 5%", w, h);
        addTooltip(i1 += 2, "Level 08\\nSharp Eye\\nIncreases your Ranged by 5%", w, h);
        addTooltip(i1 += 2, "Level 09\\nMystic Will\\nIncreases your Magic by 5%", w, h);
        addTooltip(i1 += 2, "Level 10\\nRock Skin\\nIncreases your Defence by 10%", w, h);
        addTooltip(i1 += 2,
                "Level 13\\nSuperhuman Strength\\nIncreases your Strength by 10%",
                w,
                h);
        addTooltip(i1 += 2, "Level 16\\nImproved Reflexes\\nIncreases your Attack by 10%", w, h);
        addTooltip(i1 += 2,
                "Level 19\\nRapid Restore\\n2x restore rate for all stats\\nexcept Hitpoints, Summoning\\nand Prayer",
                w,
                h);
        addTooltip(i1 += 2,
                "Level 22\\nRapid Heal\\n2x restore rate for the\\nHitpoints stat",
                w,
                h);
        addTooltip(i1 += 2, "Level 25\\nProtect Item\\nKeep 1 extra item if you die", w, h);
        addTooltip(i1 += 2, "Level 26\\nHawk Eye\\nIncreases your Ranged by 10%", w, h);
        addTooltip(i1 += 2, "Level 27\\nMystic Lore\\nIncreases your Magic by 10%", w, h);
        addTooltip(i1 += 2, "Level 28\\nSteel Skin\\nIncreases your Defence by 15%", w, h);
        addTooltip(i1 += 2, "Level 31\\nUltimate Strength\\nIncreases your Strength by 15%", w, h);
        addTooltip(i1 += 2, "Level 34\\nIncredible Reflexes\\nIncreases your Attack by 15%", w, h);
        addTooltip(i1 += 2,
                "Level 37\\nProtect from Magic\\nProtection from magical attacks",
                w,
                h);
        addTooltip(i1 += 2,
                "Level 40\\nProtect from Missles\\nProtection from ranged attacks",
                w,
                h);
        addTooltip(i1 += 2, "Level 43\\nProtect from Melee\\nProtection from melee attacks", w, h);
        addTooltip(i1 += 2, "Level 44\\nEagle Eye\\nIncreases your Ranged by 15%", w, h);
        addTooltip(i1 += 2, "Level 45\\nMystic Might\\nIncreases your Magic by 15%", w, h);
        addTooltip(i1 += 2,
                "Level 46\\nRetribution\\nInflicts damage to nearby\\ntargets if you die",
                w,
                h);
        addTooltip(i1 += 2,
                "Level 49\\nRedemption\\nHeals you when damaged\\nand Hitpoints falls\\nbelow 10%",
                w,
                h);
        addTooltip(i1 += 2,
                "Level 52\\nSmite\\n1/4 of damage dealt is\\nalso removed from\\nopponent's Prayer",
                w,
                h);
        addTooltip(i1 += 2,
                "Level 60\\nChivalry\\nIncreases your Defence by 20%,\\nStrength by 18%, and Attack by\\n15%",
                w,
                h);
        addTooltip(i1 += 2,
                "Level 70\\nPiety\\nIncreases your Defence by 25%,\\nStrength by 23%, and Attack by\\n20%",
                w,
                h);
        addTooltip(i1 += 2,
                "Level 80\\nRigour\\nIncreases your Defence by 25%,\\nRanged Strength by 23%,\\nand Ranged by 22%",
                w,
                h);
        addTooltip(i1 += 2,
                "Level 80\\nAugury\\nIncreases your Defence by 25%,\\nand Magic by 22%",
                w,
                h);

        setChildren(86, prayerMenu);
        setBounds(687, 85, 241, index, prayerMenu);
        index++;
        setBounds(25105, 65, 241, index, prayerMenu);
        index++;
        setBounds(25000, 2, 5, index, prayerMenu);
        index++;
        setBounds(25001, 5, 8, index, prayerMenu);
        index++;
        setBounds(25002, 40, 5, index, prayerMenu);
        index++;
        setBounds(25003, 44, 8, index, prayerMenu);
        index++;
        setBounds(25004, 76, 5, index, prayerMenu);
        index++;
        setBounds(25005, 79, 11, index, prayerMenu);

        index++;
        setBounds(25006, 113, 5, index, prayerMenu);
        index++;
        setBounds(25007, 116, 10, index, prayerMenu);
        index++;
        setBounds(25008, 150, 5, index, prayerMenu);
        index++;
        setBounds(25009, 153, 9, index, prayerMenu);
        index++;
        setBounds(25010, 2, 45, index, prayerMenu);
        index++;
        setBounds(25011, 5, 48, index, prayerMenu);
        index++;
        setBounds(25012, 39, 45, index, prayerMenu);
        index++;
        setBounds(25013, 44, 47, index, prayerMenu);
        index++;
        setBounds(25014, 76, 45, index, prayerMenu);
        index++;
        setBounds(25015, 79, 49, index, prayerMenu);
        index++;
        setBounds(25016, 113, 45, index, prayerMenu);
        index++;
        setBounds(25017, 116, 50, index, prayerMenu);
        index++;
        setBounds(25018, 151, 45, index, prayerMenu);
        index++;
        setBounds(25019, 154, 50, index, prayerMenu);
        index++;
        setBounds(25020, 2, 82, index, prayerMenu);
        index++;
        setBounds(25021, 4, 84, index, prayerMenu);
        index++;
        setBounds(25022, 40, 82, index, prayerMenu);
        index++;
        setBounds(25023, 44, 87, index, prayerMenu);
        index++;
        setBounds(25024, 77, 82, index, prayerMenu);
        index++;
        setBounds(25025, 81, 85, index, prayerMenu);
        index++;
        setBounds(25026, 114, 83, index, prayerMenu);
        index++;
        setBounds(25027, 117, 85, index, prayerMenu);
        index++;
        setBounds(25028, 153, 83, index, prayerMenu);
        index++;
        setBounds(25029, 156, 87, index, prayerMenu);
        index++;
        setBounds(25030, 2, 120, index, prayerMenu);
        index++;
        setBounds(25031, 5, 125, index, prayerMenu);
        index++;
        setBounds(25032, 40, 120, index, prayerMenu);
        index++;
        setBounds(25033, 43, 124, index, prayerMenu);
        index++;
        setBounds(25034, 78, 120, index, prayerMenu);
        index++;
        setBounds(25035, 83, 124, index, prayerMenu);
        index++;
        setBounds(25036, 114, 120, index, prayerMenu);
        index++;
        setBounds(25037, 115, 121, index, prayerMenu);
        index++;
        setBounds(25038, 151, 120, index, prayerMenu);
        index++;
        setBounds(25039, 154, 124, index, prayerMenu);
        index++;
        setBounds(25040, 2, 158, index, prayerMenu);
        index++;
        setBounds(25041, 5, 160, index, prayerMenu);
        index++;
        setBounds(25042, 39, 158, index, prayerMenu);
        index++;
        setBounds(25043, 41, 158, index, prayerMenu);
        index++;
        setBounds(25044, 76, 158, index, prayerMenu);
        index++;
        setBounds(25045, 79, 163, index, prayerMenu);
        index++;
        setBounds(25046, 114, 158, index, prayerMenu);
        index++;
        setBounds(25047, 116, 158, index, prayerMenu);
        index++;
        setBounds(25048, 153, 158, index, prayerMenu);
        index++;
        setBounds(25049, 161, 160, index, prayerMenu);
        index++;
        setBounds(25050, 2, 196, index, prayerMenu);
        index++;
        setBounds(25051, 4, 207, index, prayerMenu);
        index++;

        setBounds(25052, 39, 197, index, prayerMenu);
        index++;
        setBounds(25053, 42, 201, index, prayerMenu);
        index++;

        setBounds(25054, 77, 197, index, prayerMenu);
        index++;
        setBounds(25055, 80, 201, index, prayerMenu);
        index++;

        for (int i = 0; i < 28; i++) {
            setBounds(25056 + (i * 2),
                    prayerMenu.childX[2 + (i * 2)],
                    prayerMenu.childY[2 + (i * 2)],
                    index++,
                    prayerMenu);
        }
    }

    public static void addTooltip(int id, String text, int w, int h) {
        Widget hover = addInterface(id);
        hover.type = 8;
        hover.contentType = 0;
        hover.width = w;
        hover.height = h;
        hover.inventoryHover = true;
        hover.message = text;
    }

    /**
     * Quick prayers interface
     */
    private static void quickPrayersInterface() {
        int frame = 0;
        Widget tab = addTabInterface(17200);

        addPrayer(18018, 0, 708, 71, 942, 950, "Toggle@or2@ Rigour");
        addPrayer(18025, 0, 709, 72, 943, 949, "Toggle@or2@ Augury");

        addSpriteLoader(17201, 935);
        addText(17230, "Select your quick prayers:", fonts, 0, 0xff981f, false, true);
        addTransparentSpriteWSpriteLoader(17229, 936, 50);
        int i = 17202;
        for (int j = 630; j <= 659; j++) {
            addConfigButtonWSpriteLoader(i, 17200, 938, 937, 14, 20, "Select", 0, 1, j);
            i += i == 17229 ? 50 : 1;
        }

        addHoverButtonWSpriteLoader(17231, 939, 190, 24, "Confirm Selection", -1, 17232, 1);
        addHoveredImageWSpriteLoader(17232, 940, 190, 24, 17233);

        setChildren(62, tab);
        setBounds(25001, 5, 28, frame++, tab);
        setBounds(25003, 44, 28, frame++, tab);
        setBounds(25005, 79, 31, frame++, tab);
        setBounds(25007, 116, 30, frame++, tab);
        setBounds(25009, 153, 29, frame++, tab);
        setBounds(25011, 5, 68, frame++, tab);
        setBounds(25013, 44, 67, frame++, tab);
        setBounds(25015, 79, 69, frame++, tab);
        setBounds(25017, 116, 70, frame++, tab);
        setBounds(25019, 154, 70, frame++, tab);
        setBounds(25021, 4, 104, frame++, tab);
        setBounds(25023, 44, 107, frame++, tab);
        setBounds(25025, 81, 105, frame++, tab);
        setBounds(25027, 117, 105, frame++, tab);
        setBounds(25029, 156, 107, frame++, tab);
        setBounds(25031, 5, 145, frame++, tab);
        setBounds(25033, 43, 144, frame++, tab);
        setBounds(25035, 83, 144, frame++, tab);
        setBounds(25037, 115, 141, frame++, tab);
        setBounds(25039, 154, 144, frame++, tab);
        setBounds(25041, 5, 180, frame++, tab);
        setBounds(25043, 41, 178, frame++, tab);
        setBounds(25045, 79, 183, frame++, tab);
        setBounds(25047, 116, 178, frame++, tab);
        setBounds(25049, 161, 180, frame++, tab);
        setBounds(25051, 4, 219, frame++, tab);
        setBounds(18019, 44, 214, frame++, tab);
        setBounds(18026, 80, 214, frame++, tab);
        setBounds(17229, 0, 25, frame++, tab);
        setBounds(17201, 0, 22, frame++, tab);
        setBounds(17201, 0, 237, frame++, tab);
        setBounds(17202, 2, 25, frame++, tab);
        setBounds(17203, 41, 25, frame++, tab);
        setBounds(17204, 76, 25, frame++, tab);
        setBounds(17205, 113, 25, frame++, tab);
        setBounds(17206, 150, 25, frame++, tab);
        setBounds(17207, 2, 65, frame++, tab);
        setBounds(17208, 41, 65, frame++, tab);
        setBounds(17209, 76, 65, frame++, tab);
        setBounds(17210, 113, 65, frame++, tab);
        setBounds(17211, 150, 65, frame++, tab);
        setBounds(17212, 2, 102, frame++, tab);
        setBounds(17213, 41, 102, frame++, tab);
        setBounds(17214, 76, 102, frame++, tab);
        setBounds(17215, 113, 102, frame++, tab);
        setBounds(17216, 150, 102, frame++, tab);
        setBounds(17217, 2, 141, frame++, tab);
        setBounds(17218, 41, 141, frame++, tab);
        setBounds(17219, 76, 141, frame++, tab);
        setBounds(17220, 113, 141, frame++, tab);
        setBounds(17221, 150, 141, frame++, tab);
        setBounds(17222, 2, 177, frame++, tab);
        setBounds(17223, 41, 177, frame++, tab);
        setBounds(17224, 76, 177, frame++, tab);
        setBounds(17225, 113, 177, frame++, tab);
        setBounds(17226, 150, 177, frame++, tab);
        setBounds(17227, 1, 211, frame++, tab);
        setBounds(17230, 5, 5, frame++, tab);
        setBounds(17231, 0, 237, frame++, tab);
        setBounds(17232, 0, 237, frame++, tab);
        setBounds(17279, 41, 211, frame++, tab);
        setBounds(17280, 76, 211, frame++, tab);
    }

    /*
     * Curse tab
     */
    private static void curseTabInterface() {
        Widget rsi = addTabInterface(32500);
        int index = 0;
        addSpriteLoader(688, 814);
        // addTooltip(19021, "This is the effect that prayers\nand curses have during
        // combat.\nIt includes curses that have\nbeen used against you. The\nadjustment
        // has no effect\noutside of combat. The\npercentage shown is relative to\n your
        // skill level, and may vary\ndepending on the enemy you are\nfighting, and the
        // prayers or\n curses used. Partial\npercentages are not shown.");
        addSpriteLoader(689, 815);
        addText(19025, "  Stat Adjustments", 0xFFCC00, false, true, 52, fonts, 0);
        addText(690, "690", 0xFF981F, false, false, -1, fonts, 0);
        addText(691, "691", 0xFF981F, false, false, -1, fonts, 0);
        addText(692, "692", 0xFF981F, false, false, -1, fonts, 0);
        addText(693, "693", 0xFF981F, false, false, -1, fonts, 0);
        addText(694, "694", 0xFF981F, false, false, -1, fonts, 0);
        addText(687, "99/99", 0xFF981F, false, false, -1, fonts, 1);
        addSpriteLoader(32502, 813);

        int hoverStart = 32541;
        addCurseWithTooltip(32503, 0, 610, 49, 7, hoverStart += 2, "Protect Item");
        addCurseWithTooltip(32505, 0, 611, 49, 4, hoverStart += 2, "Sap Warrior");
        addCurseWithTooltip(32507, 0, 612, 51, 5, hoverStart += 2, "Sap Ranger");
        addCurseWithTooltip(32509, 0, 613, 53, 3, hoverStart += 2, "Sap Mage");
        addCurseWithTooltip(32511, 0, 614, 55, 2, hoverStart += 2, "Sap Spirit");
        addCurseWithTooltip(32513, 0, 615, 58, 18, hoverStart += 2, "Berserker");
        addCurseWithTooltip(32515, 0, 616, 61, 15, hoverStart += 2, "Deflect Summoning");
        addCurseWithTooltip(32517, 0, 617, 64, 17, hoverStart += 2, "Deflect Magic");
        addCurseWithTooltip(32519, 0, 618, 67, 16, hoverStart += 2, "Deflect Missiles");
        addCurseWithTooltip(32521, 0, 619, 70, 6, hoverStart += 2, "Deflect Melee");
        addCurseWithTooltip(32523, 0, 620, 73, 9, hoverStart += 2, "Leech Attack");
        addCurseWithTooltip(32525, 0, 621, 75, 10, hoverStart += 2, "Leech Ranged");
        addCurseWithTooltip(32527, 0, 622, 77, 11, hoverStart += 2, "Leech Magic");
        addCurseWithTooltip(32529, 0, 623, 79, 12, hoverStart += 2, "Leech Defence");
        addCurseWithTooltip(32531, 0, 624, 81, 13, hoverStart += 2, "Leech Strength");
        addCurseWithTooltip(32533, 0, 625, 83, 14, hoverStart += 2, "Leech Energy");
        addCurseWithTooltip(32535, 0, 626, 85, 19, hoverStart += 2, "Leech Special Attack");
        addCurseWithTooltip(32537, 0, 627, 88, 1, hoverStart += 2, "Wrath");
        addCurseWithTooltip(32539, 0, 628, 91, 8, hoverStart += 2, "Soul Split");
        addCurseWithTooltip(32541, 0, 629, 94, 20, hoverStart += 2, "Turmoil");

        int w = 68, h = 28;
        hoverStart = 32541;
        addTooltip(hoverStart += 2, "Level 50\\nProtect Item\\nKeep 1 extra item if you die", w, h);
        addTooltip(hoverStart += 2,
                "Level 50\\nSap Warrior\\nDrains 10% of enemy Attack,\\nStrength and Defence,\\nincreasing to 20% over time",
                w,
                h);
        addTooltip(hoverStart += 2,
                "Level 52\\nSap Ranger\\nDrains 10% of enemy Ranged\\nand Defence, increasing to 20%\\nover time",
                w,
                h);
        addTooltip(hoverStart += 2,
                "Level 54\\nSap Mage\\nDrains 10% of enemy Magic\\nand Defence, increasing to 20%\\nover time",
                w,
                h);
        addTooltip(hoverStart += 2,
                "Level 56\\nSap Spirit\\nDrains enenmy special attack\\nenergy",
                w,
                h);
        addTooltip(hoverStart += 2, "Level 59\\nBerserker\\nBoosted stats last 15% longer", w, h);
        addTooltip(hoverStart += 2,
                "Level 62\\nDeflect Summoning\\nReduces damage dealt from\\nSummoning scrolls, prevents the\\nuse of a familiar's special\\nattack, and can deflect some of\\ndamage back to the attacker",
                w,
                h);
        addTooltip(hoverStart += 2,
                "Level 65\\nDeflect Magic\\nProtects against magical attacks\\nand can deflect some of the\\ndamage back to the attacker",
                w,
                h);
        addTooltip(hoverStart += 2,
                "Level 68\\nDeflect Missiles\\nProtects against ranged attacks\\nand can deflect some of the\\ndamage back to the attacker",
                w,
                h);
        addTooltip(hoverStart += 2,
                "Level 71\\nDeflect Melee\\nProtects against melee attacks\\nand can deflect some of the\\ndamage back to the attacker",
                w,
                h);
        addTooltip(hoverStart += 2,
                "Level 74\\nLeech Attack\\nBoosts Attack by 5%, increasing\\nto 10% over time, while draining\\nenemy Attack by 10%, increasing\\nto 25% over time",
                w,
                h);
        addTooltip(hoverStart += 2,
                "Level 76\\nLeech Ranged\\nBoosts Ranged by 5%, increasing\\nto 10% over time, while draining\\nenemy Ranged by 10%,\\nincreasing to 25% over time",
                w,
                h);
        addTooltip(hoverStart += 2,
                "Level 78\\nLeech Magic\\nBoosts Magic by 5%, increasing\\nto 10% over time, while draining\\nenemy Magic by 10%, increasing\\nto 25% over time",
                w,
                h);
        addTooltip(hoverStart += 2,
                "Level 80\\nLeech Defence\\nBoosts Defence by 5%, increasing\\nto 10% over time, while draining\\nenemy Defence by 10%,\\nincreasing to 25% over time",
                w,
                h);
        addTooltip(hoverStart += 2,
                "Level 82\\nLeech Strength\\nBoosts Strength by 5%, increasing\\nto 10% over time, while draining\\nenemy Strength by 10%, increasing\\nto 25% over time",
                w,
                h);
        addTooltip(hoverStart += 2,
                "Level 84\\nLeech Energy\\nDrains enemy run energy, while\\nincreasing your own",
                w,
                h);
        addTooltip(hoverStart += 2,
                "Level 86\\nLeech Special Attack\\nDrains enemy special attack\\nenergy, while increasing your\\nown",
                w,
                h);
        addTooltip(hoverStart += 2,
                "Level 89\\nWrath\\nInflicts damage to nearby\\ntargets if you die",
                w,
                h);
        addTooltip(hoverStart += 2,
                "Level 92\\nSoul Split\\n1/4 of damage dealt is also removed\\nfrom opponent's Prayer and\\nadded to your Hitpoints",
                w,
                h);
        addTooltip(hoverStart += 2,
                "Level 95\\nTurmoil\\nIncreases Attack and Defence\\nby 15%, plus 15% of enemy's\\nlevel, and Strength by 23% plus\\n10% of enemy's level",
                w,
                h);

        setChildren(70, rsi);
        setBounds(32503, 2, 5, index, rsi);
        index++;
        setBounds(32504, 8, 8, index, rsi);
        index++;
        setBounds(32505, 40, 5, index, rsi);
        index++;
        setBounds(32506, 47, 12, index, rsi);
        index++;
        setBounds(32507, 76, 5, index, rsi);
        index++;
        setBounds(32508, 82, 11, index, rsi);
        index++;
        setBounds(32509, 113, 5, index, rsi);
        index++;
        setBounds(32510, 116, 8, index, rsi);
        index++;
        setBounds(32511, 150, 5, index, rsi);
        index++;
        setBounds(32512, 155, 10, index, rsi);
        index++;
        setBounds(32513, 2, 45, index, rsi);
        index++;
        setBounds(32514, 9, 48, index, rsi);
        index++;
        setBounds(32515, 39, 45, index, rsi);
        index++;
        setBounds(32516, 42, 47, index, rsi);
        index++;
        setBounds(32517, 76, 45, index, rsi);
        index++;
        setBounds(32518, 79, 48, index, rsi);
        index++;
        setBounds(32519, 113, 45, index, rsi);
        index++;
        setBounds(32520, 116, 48, index, rsi);
        index++;
        setBounds(32521, 151, 45, index, rsi);
        index++;
        setBounds(32522, 154, 48, index, rsi);
        index++;
        setBounds(32523, 2, 82, index, rsi);
        index++;
        setBounds(32524, 6, 86, index, rsi);
        index++;
        setBounds(32525, 40, 82, index, rsi);
        index++;
        setBounds(32526, 42, 86, index, rsi);
        index++;
        setBounds(32527, 77, 82, index, rsi);
        index++;
        setBounds(32528, 79, 86, index, rsi);
        index++;
        setBounds(32529, 114, 83, index, rsi);
        index++;
        setBounds(32530, 119, 87, index, rsi);
        index++;
        setBounds(32531, 153, 83, index, rsi);
        index++;
        setBounds(32532, 156, 86, index, rsi);
        index++;
        setBounds(32533, 2, 120, index, rsi);
        index++;
        setBounds(32534, 7, 125, index, rsi);
        index++;
        setBounds(32535, 40, 120, index, rsi);
        index++;
        setBounds(32536, 45, 124, index, rsi);
        index++;
        setBounds(32537, 78, 120, index, rsi);
        index++;
        setBounds(32538, 86, 124, index, rsi);
        index++;
        setBounds(32539, 114, 120, index, rsi);
        index++;
        setBounds(32540, 120, 125, index, rsi);
        index++;
        setBounds(32541, 151, 120, index, rsi);
        index++;
        setBounds(32542, 153, 127, index, rsi);
        index++;

        setBounds(689, 0, 217, index, rsi);
        index++;
        setBounds(687, 85, 241, index, rsi);
        index++;
        setBounds(688, 0, 170, index, rsi);
        index++;
        setBounds(690, 2, 200, index, rsi);
        index++;
        setBounds(691, 41, 200, index, rsi);
        index++;
        setBounds(692, 79, 200, index, rsi);
        index++;
        setBounds(693, 117, 200, index, rsi);
        index++;
        setBounds(694, 160, 200, index, rsi);
        index++;
        setBounds(19025, 47, 218, index, rsi);
        index++;
        setBounds(32502, 65, 241, index, rsi);
        index++;

        for (int i = 0; i < 20; i++) {
            setBounds(32543 + (i * 2),
                    rsi.childX[1 + (i * 2)],
                    rsi.childY[1 + (i * 2)],
                    index++,
                    rsi);
        }
    }

    private static void quickCursesInterface() {
        int frame = 0;
        Widget tab = addTabInterface(17234);
        addText(17235, "Select your quick curses:", fonts, 0, 0xff981f, false, true);
        int i = 17202;
        for (int j = 630; i <= 17222 || j <= 656; j++) {
            addConfigButtonWSpriteLoader(i, 17200, 938, 937, 14, 15, "Select", 0, 1, j);
            i++;
        }

        addHoverButtonWSpriteLoader(17231, 939, 190, 24, "Confirm Selection", -1, 17232, 1);
        addHoveredImageWSpriteLoader(17232, 940, 190, 24, 17233);

        setChildren(46, tab);
        setBounds(32504, 5, 8 + 17, frame++, tab);
        setBounds(32506, 44, 8 + 20, frame++, tab);
        setBounds(32508, 79, 11 + 19, frame++, tab);
        setBounds(32510, 116, 10 + 18, frame++, tab);
        setBounds(32512, 153, 9 + 20, frame++, tab);
        setBounds(32514, 5, 48 + 18, frame++, tab);
        setBounds(32516, 44, 47 + 21, frame++, tab);
        setBounds(32518, 79, 49 + 20, frame++, tab);
        setBounds(32520, 116, 50 + 19, frame++, tab);
        setBounds(32522, 154, 50 + 20, frame++, tab);
        setBounds(32524, 4, 84 + 21, frame++, tab);
        setBounds(32526, 44, 87 + 19, frame++, tab);
        setBounds(32528, 81, 85 + 20, frame++, tab);
        setBounds(32530, 117, 85 + 20, frame++, tab);
        setBounds(32532, 156, 87 + 18, frame++, tab);
        setBounds(32534, 5, 125 + 19, frame++, tab);
        setBounds(32536, 43, 124 + 19, frame++, tab);
        setBounds(32538, 83, 124 + 20, frame++, tab);
        setBounds(32540, 115, 125 + 21, frame++, tab);
        setBounds(32542, 154, 126 + 22, frame++, tab);
        setBounds(17229, 0, 25, frame++, tab);
        setBounds(17201, 0, 22, frame++, tab);
        setBounds(17201, 0, 237, frame++, tab);
        setBounds(17202, 2, 25, frame++, tab);
        setBounds(17203, 41, 25, frame++, tab);
        setBounds(17204, 76, 25, frame++, tab);
        setBounds(17205, 113, 25, frame++, tab);
        setBounds(17206, 150, 25, frame++, tab);
        setBounds(17207, 2, 65, frame++, tab);
        setBounds(17208, 41, 65, frame++, tab);
        setBounds(17209, 76, 65, frame++, tab);
        setBounds(17210, 113, 65, frame++, tab);
        setBounds(17211, 150, 65, frame++, tab);
        setBounds(17212, 2, 102, frame++, tab);
        setBounds(17213, 41, 102, frame++, tab);
        setBounds(17214, 76, 102, frame++, tab);
        setBounds(17215, 113, 102, frame++, tab);
        setBounds(17216, 150, 102, frame++, tab);
        setBounds(17217, 2, 141, frame++, tab);
        setBounds(17218, 41, 141, frame++, tab);
        setBounds(17219, 76, 141, frame++, tab);
        setBounds(17220, 113, 141, frame++, tab);
        setBounds(17221, 150, 141, frame++, tab);
        setBounds(17235, 5, 5, frame++, tab);
        setBounds(17231, 0, 237, frame++, tab);
        setBounds(17232, 0, 237, frame++, tab);
    }

    public static void addConfigButtonWSpriteLoader(int ID, int pID, int bID, int bID2, int width, int height,
                                                    String tT, int configID, int aT, int configFrame) {
        Widget Tab = addTabInterface(ID);
        Tab.parentID = pID;
        Tab.id = ID;
        Tab.type = 5;
        Tab.atActionType = aT;
        Tab.contentType = 0;
        Tab.width = width;
        Tab.height = height;
        Tab.hoverType = -1;
        Tab.anIntArray245 = new int[1];
        Tab.anIntArray212 = new int[1];
        Tab.anIntArray245[0] = 1;
        Tab.anIntArray212[0] = configID;
        Tab.valueIndexArray = new int[1][3];
        Tab.valueIndexArray[0][0] = 5;
        Tab.valueIndexArray[0][1] = configFrame;
        Tab.valueIndexArray[0][2] = 0;
        Tab.disabledSprite = Client.getSprite(bID);
        Tab.enabledSprite = Client.getSprite(bID2);
        Tab.tooltip = tT;
    }

    public static void addText(int id, String text, TextDrawingArea wid[], int idx, int color) {
        Widget rsinterface = addTabInterface(id);
        rsinterface.id = id;
        rsinterface.parentID = id;
        rsinterface.type = 4;
        rsinterface.atActionType = 0;
        rsinterface.width = 174;
        rsinterface.height = 11;
        rsinterface.contentType = 0;
        rsinterface.hoverType = -1;
        rsinterface.centerText = false;
        rsinterface.textShadow = true;
        rsinterface.textDrawingAreas = wid[idx];
        rsinterface.message = text;
        Widget.textColor(id, color);
    }

    public void setChildren(int total) {
        children = new int[total];
        childX = new int[total];
        childY = new int[total];
    }

    public void resizeItemContainer(int size, int width, int height) {
        inv = Arrays.copyOf(inv, size);
        stacks = Arrays.copyOf(stacks, size);
        spritesY = Arrays.copyOf(spritesY, size);
        spritesX = Arrays.copyOf(spritesX, size);

        int oldSize = itemOpacity.length;
        itemOpacity = Arrays.copyOf(itemOpacity, size);
        for (int i = oldSize; i < itemOpacity.length; i++) {
            itemOpacity[i] = -1;
        }

        this.width = width;
        this.height = height;
    }

    /**
     * Expands the amount of children this interface uses while maintaining the
     * current children
     *
     * @param amount amount of children to add
     */
    public void expandChildren(int amount) {
        int[] children2 = children;
        int[] childX2 = childX;
        int[] childY2 = childY;

        children = new int[children2.length + amount];
        childX = new int[childX.length + amount];
        childY = new int[childY.length + amount];

        for (int i = 0; i < children2.length; i++) {
            children[i] = children2[i];
            childX[i] = childX2[i];
            childY[i] = childY2[i];
        }
    }

    public void shift(int start, int length) {
        int[] old = inv.clone();
        int[] oldSizes = stacks.clone();

        for (int i = start; i < start + length; i++) {
            inv[i] = -1;
            stacks[i] = 0;
        }

        int newIndex = start;
        for (int i = start; i < start + length; i++) {
            if (old[i] > 0) {
                inv[newIndex] = old[i];
                stacks[newIndex] = oldSizes[i];
                newIndex++;
            }
        }
    }

    public int freeSlot(int start, int length) {
        for (int i = start; i < start + length; i++) {
            if (inv[i] <= 0) {
                return i;
            }
        }
        return -1;
    }

    public void swapInventoryItems(int i, int j) {
        int k = inv[i];
        inv[i] = inv[j];

        inv[j] = k;
        k = stacks[i];
        stacks[i] = stacks[j];
        stacks[j] = k;
    }

    public void children(int total) {
        children = new int[total];
        childX = new int[total];
        childY = new int[total];
    }

    public void totalChildren(int id, int x, int y) {
        children = new int[id];
        childX = new int[x];
        childY = new int[y];
    }

    public void specialBar(int id) {
        addActionButton(id - 12, 316, -1, 150, 26, "Use @gre@Special Attack", 0);
        for (int i = id - 11; i < id; i++)
            removeSomething(i);

        Widget rsi = widgets[id - 12];
        rsi.width = 150;
        rsi.height = 26;

        rsi = widgets[id];
        rsi.width = 150;
        rsi.height = 26;

        rsi.child(0, id - 12, 0, 0);

        rsi.child(12, id + 1, 3, 7);

        rsi.child(23, id + 12, 16, 8);

        for (int i = 13; i < 23; i++) {
            rsi.childY[i] -= 1;
        }

        rsi = widgets[id + 1];
        rsi.type = 5;
        rsi.disabledSprite = Client.getSprite("301.a");

        for (int i = id + 2; i < id + 12; i++) {
            rsi = widgets[i];
            rsi.type = 5;
        }

        sprite1(id + 2, 302, 0);
        sprite1(id + 3, 303, 0);
        sprite1(id + 4, 304, 0);
        sprite1(id + 5, 305, 0);
        sprite1(id + 6, 306, 0);
        sprite1(id + 7, 307, 0);
        sprite1(id + 8, 308, 0);
        sprite1(id + 9, 309, 0);
        sprite1(id + 10, 310, 0);
        sprite1(id + 11, 311, 0);
    }

    public void child(int id, int interID, int x, int y) {
        children[id] = interID;
        childX[id] = x;
        childY[id] = y;
    }

    public void totalChildren(int t) {
        children = new int[t];
        childX = new int[t];
        childY = new int[t];
    }

    private Model getMediaModel(int drawType, int mediaId) {
        Model model = (Model) modelCache.insertFromCache((drawType << 16) + mediaId);
        if (model != null)
            return model;
        if (drawType == DRAW_REGULAR_MODEL)
            model = Model.getModel(mediaId);
        if (drawType == DRAW_NPC_MODEL)
            model = NpcDefinition.forID(mediaId).model();
        if (drawType == DRAW_PLAYER_MODEL)
            model = Client.myPlayer.getRotatedModel();
        if (drawType == DRAW_ITEM_MODEL)
            model = ItemDefinition.forID(mediaId).method202(50);
        if (drawType == 5)
            model = null;
        int plrJaw = 0;
        int gender = 0;
        if (drawType == 10) {
            Player p = new Player();
            p.visible = true;
            p.equipment[0] = mediaId + 256;
            if (p.gender == 0)
                p.equipment[1] = plrJaw + 256;
            p.gender = gender;
            model = p.getRotatedModel();
        }
        if (drawType == 11) {
            Player p = new Player();
            p.visible = true;
            p.equipment[0] = mediaId + 512;
            if (p.gender == 0)
                p.equipment[1] = plrJaw + 256;
            p.gender = gender;
            model = p.getRotatedModel();
        }
        if (model != null)
            modelCache.removeFromCache(model, (drawType << 16) + mediaId);
        return model;
    }

    public Model getAnimatedModel(int primaryFrame, int secondaryFrame, boolean secondary) {
        Model model;
        if (secondary) {
            model = getMediaModel(secondaryMediaType, secondaryMedia);
        } else {
            model = getMediaModel(mediaType, mediaID);
        }

        if (model == null) {
            return null;
        }

        if (secondaryFrame == -1 && primaryFrame == -1 && model.colors == null) {
            return model;
        }

        Model animated = new Model(true,
                Frame.isInvalid(secondaryFrame) & Frame.isInvalid(primaryFrame),
                false,
                model);
        if (secondaryFrame != -1 || primaryFrame != -1) {
            animated.skin();
        }

        if (secondaryFrame != -1) {
            animated.apply_602(secondaryFrame);
        }

        if (primaryFrame != -1) {
            animated.apply_602(primaryFrame);
        }

        animated.light(64, 768, -50, -10, -50, true);
        return animated;
    }

    /**
     * Retrieves the {@link InterfaceMenuItem} object that is currently in focus by
     * this component
     *
     * @return the item in focus
     */
    public InterfaceMenuItem getMenuItem() {
        return menuItem;
    }

    /**
     * Modifies the current {@link InterfaceMenuItem} for this component
     *
     * @param menuItem the new item that will be replacing the previous item
     */
    public void setMenuItem(InterfaceMenuItem menuItem) {
        this.menuItem = menuItem;
    }

    /**
     * Determines if the menu of items is visible.
     *
     * @return will return true if the player has triggered the drop down button.
     */
    public boolean isMenuVisible() {
        return menuVisible;
    }

    /**
     * Sets the menu to either a visible or invisible state.
     *
     * @param menuVisible true if the menu is to be visible, otherwise invisible.
     */
    public void setMenuVisible(boolean menuVisible) {
        this.menuVisible = menuVisible;
    }

    public void translateChild(int child, int transX, int transY) {
        for (int i = 0; i < children.length; i++) {
            if (children[i] == child) {
                childX[i] += transX;
                childY[i] += transY;
            }
        }
    }

    public void resetChildCoordinates(int child) {
        for (int i = 0; i < children.length; i++) {
            if (children[i] == child) {
                childX[i] = get(child).defaultX;
                childY[i] = get(child).defaultY;
            }
        }
    }

    public int getFillColor() {
        return fillColor;
    }

    public InterfaceMenuItem getDefaultMenuItem() {
        return defaultMenuItem;
    }

    public void setDefaultMenuItem(InterfaceMenuItem defaultMenuItem) {
        this.defaultMenuItem = defaultMenuItem;
    }

	public static void addHoverText(int id, String text, String tooltip, TextDrawingArea tda[], int idx, int color,
			boolean center, boolean textShadowed, int width, int height) {
		Widget rsinterface = addInterface(id);
		rsinterface.id = id;
		rsinterface.parentID = id;
		rsinterface.type = 4;
		rsinterface.atActionType = 1;
		rsinterface.width = width;
		rsinterface.height = height;
		rsinterface.contentType = 0;
		rsinterface.opacity = 0;
		rsinterface.hoverType = -1;
		rsinterface.centerText = center;
		rsinterface.textShadow = textShadowed;
		rsinterface.textDrawingAreas = tda[idx];
		rsinterface.message = text;
		rsinterface.textColor = color;
		rsinterface.tooltip = tooltip;
	}


}
