package ps.disergent.client.interfaces;

import ps.disergent.client.TextDrawingArea;

/**
 * Created by Jason MacKeigan on 2017-03-15 at 7:31 PM
 */
public class InterfaceTopPker extends Interface {
    @Override
    public void load(TextDrawingArea[] fonts) {
        Widget parent = Widget.addInterface(50000);

        addSprite(50001, 1061);
        addHover(50002, 3, 0, 50003, 1068, 21, 21, "Close");
        addHovered(50003, 1069, 21, 21, 50004);
        Widget.addText(50006, "<img=20></img> Top Pker #7", fonts, 2, 0xFD851A, true);
        addSprite(50007, 1076);
        Widget.darken(50008, 476, 140, 0x000000, (byte) 128);
        Widget.addText(50009, "Last Event #6", fonts, 2, 0xFD851A, false);
        Widget.addText(50010, "Winner: DeveloperJay\\nKills: 1\\nDeaths: 0", fonts, 1, 0xFD851A, false);
        addSprite(50011, 1076);
        Widget.addText(50012, "Current Event #7", fonts, 2, 0xFD851A, false);
        Widget.addText(50013, "Rewards:", fonts, 1, 0xFD851A, false);
        Widget.addText(50014, "#", fonts, 1, 0xFD851A, false);
        Widget.addText(50015, "Username", fonts, 1, 0xFD851A, false);
        Widget.addText(50016, "Kills", fonts, 1, 0xFD851A, false);
        Widget.addText(50017, "Ends on:", fonts, 1, 0xFD851A, false);
        Widget.addText(50018, "Deaths", fonts, 1, 0xFD851A, false);
        Widget.setChildren(18, parent);
        Widget.setBounds(50001, 12, 14, 0, parent);
        Widget.setBounds(50002, 473, 20, 1, parent);
        Widget.setBounds(50003, 473, 20, 2, parent);
        Widget.setBounds(50006, 256, 23, 3, parent);
        Widget.setBounds(50008, 18, 49, 4, parent);
        Widget.setBounds(50025, 12, 69, 5, parent);
        Widget.setBounds(50007, 27, 203, 6, parent);
        Widget.setBounds(50009, 32, 210, 7, parent);
        Widget.setBounds(50010, 32, 225, 8, parent);
        Widget.setBounds(50011, 260, 203, 9, parent);
        Widget.setBounds(50012, 268, 210, 10, parent);
        Widget.setBounds(50013, 268, 240, 11, parent);
        Widget.setBounds(50014, 19, 50, 12, parent);
        Widget.setBounds(50015, 34, 50, 13, parent);
        Widget.setBounds(50016, 398, 50, 14, parent);
        Widget.setBounds(50020, 270, 260, 15, parent);
        Widget.setBounds(50017, 268, 225, 16, parent);
        Widget.setBounds(50018, 435, 50, 17, parent);

        Widget rewards = Widget.addInterface(50020);
        Widget.addToItemGroup(rewards, 5, 1, 8, 0, false, null, null, null);

        rewards.setChildren(1);
        Widget.addText(50022, "---", fonts, 1, 0xFD851A, false);
        Widget.setBounds(50022, 8, 1, 0, rewards);

        Widget scroll = Widget.addInterface(50025);

        scroll.setChildren(100);
        scroll.width = 466;
        scroll.height = 120;
        scroll.scrollMax = (scroll.children.length / 4) * 20;

        int components = 4;

        int y = 0;

        for (int child = 0; child < scroll.children.length; child += components) {
            Widget.darken(50026 + child, 466, 20, 0x000000, child % (components * 2) == 0 ? (byte) 40 : (byte) 25);
            Widget.addText(50026 + child + 1, (y / 20 + 1) + ".) Username.", fonts, 0, 0xFD851A, false);
            Widget.addText(50026 + child + 2, (25 - y / 20) + "", fonts, 0, 0xFD851A, false);
            Widget.addText(50026 + child + 3, (25 - y / 20) + "", fonts, 0, 0xFD851A, false);
            Widget.setBounds(50026 + child, 0, y, child, scroll);
            Widget.setBounds(50026 + child + 1, 8, y + 4, child + 1, scroll);
            Widget.setBounds(50026 + child + 2, 390, y + 4, child + 2, scroll);
            Widget.setBounds(50026 + child + 3, 435, y + 4, child + 3, scroll);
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
