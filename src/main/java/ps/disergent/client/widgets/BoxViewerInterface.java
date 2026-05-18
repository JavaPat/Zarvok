package ps.disergent.client.widgets;

import ps.disergent.client.interfaces.ColorConstants;
import ps.disergent.client.interfaces.Interface;
import ps.disergent.client.interfaces.Widget;

import java.util.Arrays;

public class BoxViewerInterface extends Widget {

    public static void create() {
        final int ID = 17000;
        Widget main = addInterface(ID);
        main.totalChildren(6);
        addSpriteLoader(ID + 1, 2609);
        main.child(0, ID + 1, 15, 5);
        addTextComponent(ID + 2, "Mystery box rewards", fonts, 2, ColorConstants.BRIGHTER_ORANGE, false, true, 0, 0);
        main.child(1, ID + 2, 230, 19);
        main.child(2, ID + 10, 19, 45);
        main.child(3, ID + 120, 189, 45);
        Interface.addHoverableText(ID + 3, "Buy more boxes", "Buy", fonts, 3, false, true, 110,
                ColorConstants.ORANGE, ColorConstants.WHITE);
        main.child(4, ID + 3, 298, 286);
        Interface.addHoverableText(ID + 4, "Close", "Close", fonts, 3, false, true, 110,
                ColorConstants.ORANGE, ColorConstants.YELLOW);
        main.child(5, ID + 4, 460, 17);
        Widget boxesScroll = addInterface(ID + 10);
        boxesScroll.width = 146;
        boxesScroll.height = 257;
        boxesScroll.scrollMax = 1000;

        boxesScroll.totalChildren(101);
        int y = 5;
        for (int i = 0; i < 50; i++) {
            addSpriteLoader(ID + 11 + i, i % 2 == 0 ? 1394 : 1394);
            boxesScroll.child(i, ID + 11 + i, 0, y);
            Interface.addHoverableText(ID + 61 + i, "Mystery Box", "Select", fonts, 2, false, true, 110,
                    ColorConstants.ORANGE, ColorConstants.WHITE);
            boxesScroll.child(50 + i, ID + 61 + i, 45, y + 20-10);
            y += 52-16;
        }

        addToItemGroup(ID + 111, 1, 50, 0, 20-16, true, "Select", null, null);
        boxesScroll.child(100, ID + 111, 5, 12-5);
        /*Widget boxes = widgets[ID + 111];
        Arrays.fill(boxes.inv, 6200);
        Arrays.fill(boxes.stacks, 1);*/

        Widget rewardsScroll = addInterface(ID + 120);
        rewardsScroll.totalChildren(1);
        rewardsScroll.width = 292;
        rewardsScroll.height = 237;
        rewardsScroll.scrollMax = 1000;

        addToItemGroup(ID + 121, 7, 20, 10, 8, false, null);
        rewardsScroll.child(0,ID + 121,0,10);
        /*Widget rewards = widgets[ID + 121];
        Arrays.fill(rewards.inv, 6200);
        Arrays.fill(rewards.stacks, 1);*/
    }

}
