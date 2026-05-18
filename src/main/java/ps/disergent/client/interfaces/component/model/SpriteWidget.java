package ps.disergent.client.interfaces.component.model;

import ps.disergent.client.Client;
import ps.disergent.client.Sprite;
import ps.disergent.client.interfaces.component.WidgetComponent;

public class SpriteWidget extends WidgetComponent {

    public SpriteWidget(String sprite) {
        this(Client.getSprite(sprite));
    }

    public SpriteWidget(Sprite sprite) {
        this(sprite, false);
    }

    public SpriteWidget(Sprite sprite, boolean transparent) {
        type = 5;
        hoverType = 52;
        atActionType = 0;
        contentType = 0;
        opacity = (byte) 0;
        enabledSprite = sprite;
        disabledSprite = sprite;
        width = sprite.myWidth;
        height = sprite.myHeight;
        advancedSprite = transparent;
    }

}
