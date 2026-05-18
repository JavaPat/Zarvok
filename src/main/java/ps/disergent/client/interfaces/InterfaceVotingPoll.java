package ps.disergent.client.interfaces;

import ps.disergent.client.Client;
import ps.disergent.client.TextDrawingArea;

/**
 * Created by Jason MacKeigan on 2017-06-05 at 11:11 AM
 */
public class InterfaceVotingPoll extends Interface {

    @Override
    public void load(TextDrawingArea[] fonts) {
        Widget parent = Widget.addInterface(54000);

        addSprite(54001, 1061);
        Widget.addCloseButton(54002, 54003, 54004);
        Widget.setChildren(7, parent);
        int index = 0;

        Widget.setBounds(54001, 12, 15, index++, parent);
        Widget.setBounds(54002, 471, 22, index++, parent);
        Widget.setBounds(54003, 471, 22, index++, parent);
        Widget.setBounds(54100, 20, 50, index++, parent);
        Widget.setBounds(54300, 12, 15, index++, parent);
        Widget.setBounds(54400, 12, 15, index++, parent);
        Widget.setBounds(54500, 12, 15, index++, parent);

        Widget scrollpane = Widget.addInterface(54100);
        scrollpane.height = 255;
        scrollpane.scrollMax = 105 * 5;
        scrollpane.width = 456;

        int components = 16;

        Widget.setChildren(components * 5, scrollpane);
        for (int childId = 0; childId < scrollpane.children.length; childId += components) {
            int childIndex = (childId / components);

            int y = childIndex * 105;

            Widget.addSprite(54101 + childId, Client.getSprite(1076).scale(454, 104));
            Widget.addText(54101 + childId + 1, "Question", fonts, 2, 0xFD851A, false, true);
            addConfigButton(54101 + childId + 2, 54100, 1066, 1067, 20, 20, "Select Option", 1, 1, 2750 + childIndex);
            addConfigButton(54101 + childId + 3, 54100, 1066, 1067, 20, 20, "Select Option", 2, 1, 2750 + childIndex);
            addConfigButton(54101 + childId + 4, 54100, 1066, 1067, 20, 20, "Select Option", 3, 1, 2750 + childIndex);
            addConfigButton(54101 + childId + 5, 54100, 1066, 1067, 20, 20, "Select Option", 4, 1, 2750 + childIndex);
            Widget.widgets[54101 + childId + 2].hideActionsWhenHidden = true;
            Widget.widgets[54101 + childId + 3].hideActionsWhenHidden = true;
            Widget.widgets[54101 + childId + 4].hideActionsWhenHidden = true;
            Widget.widgets[54101 + childId + 5].hideActionsWhenHidden = true;
            Widget.addText(54101 + childId + 6, "Example text for option.", fonts, 1, 0xFD851A, false, true);
            Widget.addText(54101 + childId + 7, "Example text for option.", fonts, 1, 0xFD851A, false, true);
            Widget.addText(54101 + childId + 8, "Example text for option.", fonts, 1, 0xFD851A, false, true);
            Widget.addText(54101 + childId + 9, "Example text for option.", fonts, 1, 0xFD851A, false, true);
            Widget.addText(54101 + childId + 10, "25%", fonts, 1, 0xFD851A, false, true);
            Widget.addText(54101 + childId + 11, "40%", fonts, 1, 0xFD851A, false, true);
            Widget.addText(54101 + childId + 12, "15%", fonts, 1, 0xFD851A, false, true);
            Widget.addText(54101 + childId + 13, "20%", fonts, 1, 0xFD851A, false, true);
            Widget.addText(54101 + childId + 14, "Closes on 2017-06-05", fonts, 0, 0xFD851A, false, true);
            addButton(54101 + childId + 15, 1014, "Details");

            Widget.setBounds(54101 + childId, 0, y, childId, scrollpane);
            Widget.setBounds(54101 + childId + 1, 23, y + 7, childId + 1, scrollpane);
            Widget.setBounds(54101 + childId + 2, 5, y + 25, childId + 2, scrollpane);
            Widget.setBounds(54101 + childId + 3, 5, y + 45, childId + 3, scrollpane);
            Widget.setBounds(54101 + childId + 4, 5, y + 65, childId + 4, scrollpane);
            Widget.setBounds(54101 + childId + 5, 5, y + 85, childId + 5, scrollpane);
            Widget.setBounds(54101 + childId + 6, 30, y + 25, childId + 6, scrollpane);
            Widget.setBounds(54101 + childId + 7, 30, y + 45, childId + 7, scrollpane);
            Widget.setBounds(54101 + childId + 8, 30, y + 65, childId + 8, scrollpane);
            Widget.setBounds(54101 + childId + 9, 30, y + 85, childId + 9, scrollpane);
            Widget.setBounds(54101 + childId + 10, 400, y + 25, childId + 10, scrollpane);
            Widget.setBounds(54101 + childId + 11, 400, y + 45, childId + 11, scrollpane);
            Widget.setBounds(54101 + childId + 12, 400, y + 65, childId + 12, scrollpane);
            Widget.setBounds(54101 + childId + 13, 400, y + 85, childId + 13, scrollpane);
            Widget.setBounds(54101 + childId + 14, 335, y + 3, childId + 14, scrollpane);
            Widget.setBounds(54101 + childId + 15, 5, y + 7, childId + 15, scrollpane);
        }

        Widget description = Widget.addInterface(54300);

        Widget.darken(54301, 488, 300, 0x000000, (byte) Byte.MAX_VALUE);
        Widget.addSprite(54302, Client.getSprite(1076).scale(336, 156));
        Widget.addText(54303, "Question", fonts, 2, 0xFD851A, true, true);
        Widget.addText(54304,
                "Question information lorem something\\n" +
                "something else after that, then\\n" +
                "something else as well. even more\\n" +
                "information, not useful though.", fonts, 1, 0xFD851A, true, true);
        Widget.addCloseButton(54305, 54306, 54307);
        Widget.widgets[54305].atActionType = 5;
        Widget.widgets[54306].atActionType = 5;
        Widget.setChildren(6, description);
        Widget.setBounds(54301, 0, 0, 0, description);
        Widget.setBounds(54302, 70, 70, 1, description);
        Widget.setBounds(54303, 240, 105, 2, description);
        Widget.setBounds(54304, 240, 125, 3, description);
        Widget.setBounds(54305, 380, 75, 4, description);
        Widget.setBounds(54306, 380, 75, 5, description);

        Widget confirmation = Widget.addInterface(54400);

        Widget.darken(54401, 488, 300, 0x000000, (byte) Byte.MAX_VALUE);
        Widget.addSprite(54402, Client.getSprite(1076).scale(336, 104));
        Widget.addText(54403, "Question", fonts, 2, 0xFD851A, true, true);
        Widget.addText(54404, "Option information lorem something\\n" +
                        "something else after that, then", fonts, 1, 0xFD851A, true, true);
        Widget.addCloseButton(54405, 54406, 54407);
        Widget.widgets[54405].atActionType = 5;
        Widget.widgets[54406].atActionType = 5;
        Widget.widgets[54407].atActionType = 5;
        addButton(54408, 1071, "Vote");
        Widget.addText(54409, "Vote", fonts, 2, 0xFD851A, true, true);

        Widget.setChildren(8, confirmation);
        Widget.setBounds(54401, 0, 0, 0, confirmation);
        Widget.setBounds(54402, 70, 90, 1, confirmation);
        Widget.setBounds(54403, 240, 115, 2, confirmation);
        Widget.setBounds(54404, 240, 135, 3, confirmation);
        Widget.setBounds(54405, 380, 95, 4, confirmation);
        Widget.setBounds(54406, 380, 95, 5, confirmation);
        Widget.setBounds(54408, 200, 165, 6, confirmation);
        Widget.setBounds(54409, 242, 167, 7, confirmation);

        Widget closePoll = Widget.addInterface(54500);

        Widget.darken(54501, 488, 300, 0x000000, Byte.MAX_VALUE);
        Widget.addSprite(54502, Client.getSprite(1076).scale(336, 104));
        Widget.addCloseButton(54503, 54504, 54505);
        Widget.widgets[54503].atActionType = 5;
        Widget.widgets[54504].atActionType = 5;
        Widget.widgets[54505].atActionType = 5;
        Widget.addDropMenu(54506, 300, 22,0xFD851A, fonts[1],
                new InterfaceMenuItem("First Poll"),
                new InterfaceMenuItem("Second Poll"),
                new InterfaceMenuItem("Third Poll"),
                new InterfaceMenuItem("Fourth Poll"),
                new InterfaceMenuItem("Fifth Poll"));
        addButton(54513, 1071, "Close Poll");
        Widget.addText(54514, "Close Poll", fonts, 2, 0xFD851A, true, true);
        Widget.setChildren(7, closePoll);
        Widget.setBounds(54501, 0, 0, 0, closePoll);
        Widget.setBounds(54502, 70, 90, 1, closePoll);
        Widget.setBounds(54503, 380, 95, 2, closePoll);
        Widget.setBounds(54504, 380, 95, 3, closePoll);
        Widget.setBounds(54513, 200, 140, 4, closePoll);
        Widget.setBounds(54514, 240, 142, 5, closePoll);
        Widget.setBounds(54506, 80, 95, 6, closePoll);

        Widget.widgets[54300].hidden = true;
        Widget.widgets[54400].hidden = true;
        Widget.widgets[54500].hidden = true;
    }

    @Override
    public boolean button(int button) {
        return false;
    }

    @Override
    public boolean configPacketReceived(int config, int value) {
        return false;
    }

    @Override
    public boolean configButtonClicked(int config, int value) {
        return false;
    }
}
