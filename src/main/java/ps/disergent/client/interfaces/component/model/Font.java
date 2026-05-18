package ps.disergent.client.interfaces.component.model;

import ps.disergent.client.Client;
import ps.disergent.client.TextDrawingArea;

public enum Font {
    SMALL(Client.instance.smallText), REGULAR(Client.instance.regularText), BOLD(Client.instance.boldText);

    private TextDrawingArea font;

    Font(TextDrawingArea font) {
        this.font = font;
    }

    public TextDrawingArea getFontStyle() {
        return font;
    }

    public enum Alignment {
        LEFT,
        CENTER
    }

    public enum Decoration {
        NONE,
        SHADOW
    }

}