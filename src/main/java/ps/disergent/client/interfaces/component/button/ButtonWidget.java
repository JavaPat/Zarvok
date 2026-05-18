package ps.disergent.client.interfaces.component.button;

import ps.disergent.client.Sprite;
import ps.disergent.client.interfaces.component.model.SpriteWidget;

public class ButtonWidget extends SpriteWidget {

    private final Sprite disabled;
    private final Sprite enabled;

    public ButtonWidget(Sprite sprite, String description) {
        this(sprite, sprite, description);
    }

    public ButtonWidget(Sprite disabledSprite, Sprite enabledSprite, String description) {
        super(disabledSprite);
        this.enabledSprite = enabledSprite;
        this.atActionType = 5;
        this.tooltip = description;

        this.disabled = disabledSprite;
        this.enabled = enabledSprite;
    }

    public Sprite getDisabled() {
        return disabled;
    }

    public Sprite getEnabled() {
        return enabled;
    }

}