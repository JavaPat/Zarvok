package ps.disergent.client.interfaces.component.button;

import ps.disergent.client.Client;

public class CloseButtonWidget extends HoverButtonWidget {

    public CloseButtonWidget() {
        super(Client.getSprite("289"), Client.getSprite("290"), "Close");
    }

}