package ps.disergent.client.interfaces;

import ps.disergent.client.Client;
import ps.disergent.client.TextDrawingArea;
import ps.disergent.client.privilege.*;

/**
 * Created by Jason MacKeigan on 2017-05-02 at 12:53 PM
 */
public class InterfaceIconChanger extends Interface {

    @Override
    public void load(TextDrawingArea[] fonts) {
        Widget parent = Widget.addInterface(35_000);

        Interface.addSprite(35006, 1061);
        addButton(35007, 1068, "Close");
        Widget.addText(35008, "Crown Changer", fonts, 2, 0xFD851A, true);
        Interface.addConfigButton(35009, 51500, 1071, 1072, 83, 20, "Unlock the ability to display two or more crowns", 1, 1, 2931);
        Widget.addText(35010, "Unlock Two", fonts, 0, 0xFD851A, false);
        Interface.addConfigButton(35001, 35000, 1066, 1067, 14, 15, "Prioritize this crown and it will be drawn first", 1, 5, 2930);
        Interface.addConfigButton(35002, 35000, 1066, 1067, 14, 15, "Prioritize this crown and it will be drawn first", 2, 5, 2930);
        Interface.addConfigButton(35003, 35000, 1066, 1067, 14, 15, "Prioritize this crown and it will be drawn first", 3, 5, 2930);
        Interface.addSprite(35004, 1070);
        Widget.addText(35005,
                "@or1@Click any @gre@green@or1@ crown name from any list to enable\\n" +
                "@or1@that crown in your chat. Any crown that is @red@striked\\n" +
                        "@or1@out is unavailable to you and cannot be selected.", fonts, 0, 0xFD851A, false);

        Widget.setChildren(13, parent);

        int x = 52;

        int y = 50;

        Widget.setBounds(35006, 12, 12, 0, parent);
        Widget.setBounds(35_100, x, y, 1, parent);
        Widget.setBounds(35_200, x + 136, y, 2, parent);
        Widget.setBounds(35_300, x + 272, y, 3, parent);
        Widget.setBounds(35001, x + 60, y + 165, 4, parent);
        Widget.setBounds(35002, x + 136 + 60, y + 165, 5, parent);
        Widget.setBounds(35003, x + 272 + 60, y + 165, 6, parent);
        Widget.setBounds(35004, x + 74, y + 195, 7, parent);
        Widget.setBounds(35005, x + 74 + 4, y + 200, 8, parent);
        Widget.setBounds(35007, 468, 18, 9, parent);
        Widget.setBounds(35008, 256, 21, 10, parent);
        Widget.setBounds(35009, 400, 264, 11, parent);
        Widget.setBounds(35010, 415, 268, 12, parent);

        Widget playerPriviligeScroll = Widget.addInterface(35100);
        playerPriviligeScroll.width = 120;
        playerPriviligeScroll.height = 160;

        Widget donatorPriviligeScroll = Widget.addInterface(35200);
        donatorPriviligeScroll.width = 120;
        donatorPriviligeScroll.height = 160;

        Widget otherPriviligeScroll = Widget.addInterface(35300);
        otherPriviligeScroll.width = 120;
        otherPriviligeScroll.height = 160;

        createScroll(fonts, playerPriviligeScroll, PlayerPrivilege.values());
        createScroll(fonts, donatorPriviligeScroll, DonatorPrivilege.values());
        createScroll(fonts, otherPriviligeScroll, SpecialPrivilege.values());
    }

    private void createScroll(TextDrawingArea[] fonts, Widget scroll, Privilege... privileges) {
        int child = 0;

        int childIndex = 0;

        int x = 0;

        int y = 0;

        int components = 3;

        scroll.scrollMax = scroll.height + 1;
        if (privileges.length > 7) {
            scroll.scrollMax = 20 * privileges.length;
        }

        Widget.setChildren(privileges.length * components, scroll);
        for (Privilege privilege : privileges) {
            String text = (privilege.getCrown() == Crown.NONE ? "@or1@None" : Client.capitalizeFirstChar(privilege.toString().replaceAll("_", " ")));

            Widget.darken(scroll.id + 1 + child, scroll.width, 20, 0x000000, y % 40 == 0 ? Byte.MAX_VALUE : (byte) (Byte.MAX_VALUE / 2));
            addSprite(scroll.id + 1 + child + 1, String.format("m_%s", privilege.getCrown().getId()));
            Interface.addClickableText(scroll.id + 1 + child + 2, text, privilege.getCrown() == Crown.NONE ? "No longer display crown" : "Select crown", fonts, 0, 0xffffff, true, true, fonts[0].getTextWidth(text), 12);
            Widget.setBounds(scroll.id + 1 + child, x, y, childIndex, scroll);
            Widget.setBounds(scroll.id + 1 + child + 1, x + 4, y + 4, childIndex + 1, scroll);
            Widget.setBounds(scroll.id + 1 + child + 2, x + 20, y + 4, childIndex + 2, scroll);

            childIndex += components;
            child += components;
            y += 20;
        }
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
