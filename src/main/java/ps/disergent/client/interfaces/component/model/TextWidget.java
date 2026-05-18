package ps.disergent.client.interfaces.component.model;

import static ps.disergent.client.interfaces.component.model.Font.*;

import ps.disergent.client.interfaces.component.WidgetComponent;

public class TextWidget extends WidgetComponent {

    public TextWidget(String text) {
        this(text, 0xffffff);
    }

    public TextWidget(String text, int color) {
        this(text, REGULAR, color);
    }

    public TextWidget(String text, Font font, int color) {
        this(text, font, color, Alignment.LEFT);
    }

    public TextWidget(String text, int color, Decoration decoration) {
        this(text, REGULAR, color, decoration);
    }

    public TextWidget(String text, Font font, int color, Alignment alignment) {
        this(text, font, color, alignment, Decoration.NONE);
    }

    public TextWidget(String text, Font font, int color, Decoration decoration) {
        this(text, font, color, Alignment.LEFT, decoration);
    }

    public TextWidget(String text, Font font, int color, Alignment alignment, Decoration decoration) {
        type = 4;
        height = 11;
        hoverType = -1;
        centerText = alignment == Alignment.CENTER;
        textShadow = decoration == Decoration.SHADOW;
        textDrawingAreas = font.getFontStyle();
        message = text;
        aString228 = "";
        textColor = color;
    }

}