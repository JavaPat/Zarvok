package ps.disergent.client.interfaces;

import ps.disergent.client.TextDrawingArea;

/**
 * Created by Jason MacKeigan on 2017-06-20 at 2:17 PM
 */
public class InterfaceEnterItemInput extends Interface {

    public static final String NO_MATCHES_FOUND = "No matches found.";

    public static final String EMPTY_CONTAINER_STRING = "Start typing the name of an item to search for it.";

    @Override
    public void load(TextDrawingArea[] fonts) {
        Widget parent = Widget.addInterface(37499);

        Widget.addText(37496, EMPTY_CONTAINER_STRING, fonts, 1, 0x000000, true, false);
        Widget.darken(37498, 504, 109, 0x000000, (byte) (Byte.MAX_VALUE / 2));
        Widget.setChildren(3, parent);
        Widget.setBounds(37496, 245, 45, 0, parent);
        Widget.setBounds(37498, 0, 5, 1, parent);
        Widget.setBounds(37500, 1, 6, 2, parent);

        Widget child = Widget.addInterface(37500);
        child.width = 487;
        child.height = 107;

        int components = 3;

        int results = 255;

        Widget.setChildren(components * results, child);

        sendScrollPosition(child, 0);

        int x = 0;
        int y = 0;

        for (int index = 0; index < child.children.length; index += components) {
            Widget.addColorHover(37501 + index, 162, 32, 0xFFFFFF, (byte) (Byte.MAX_VALUE / 2));

            Widget.addClickableText(37501 + index + 1, "", "Select", fonts, 1, 0x000000, 100, 20);
            Widget.widgets[37501 + index + 1].textShadow = false;

            Widget container = addItemContainer(37501 + index + 2, 1, 1, new String[] { "Select" }, 162, 32);
            container.hideInvStackSizes = true;
            container.hideExamine = true;
            container.hoverType = 37501 + index;

            Widget.setBounds(37501 + index, x, y, index, child); // Hover
            Widget.setBounds(37501 + index + 1, x + 32, y + 5, index + 1, child); // Text
            Widget.setBounds(37501 + index + 2, x, y, index + 2, child); // Container

            x += 162;

            if (x == 486) {
                x = 0;
                y += 33;
            }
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

    public static void sendScrollPosition(Widget child, int size) {
        child.scrollPosition = 0;
        if (size == 0) {
            child.scrollMax = child.height + 1;
        } else {
            boolean divisible = size % 3 == 0;
            int rows = (int) Math.ceil(size / 3);
            if (!divisible) {
                rows += 1;
            }
            child.scrollMax = 33 * rows;
        }
    }

}
