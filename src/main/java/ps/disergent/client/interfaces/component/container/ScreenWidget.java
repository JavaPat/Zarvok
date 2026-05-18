package ps.disergent.client.interfaces.component.container;

import ps.disergent.client.Client;
import ps.disergent.client.interfaces.component.WidgetComponent;

public class ScreenWidget extends WidgetComponent {

    public ScreenWidget(int id) {
        super(id);
        setSize(Client.instance.frameWidth - 253, 334);
    }

    public int getScreenWidth() {
        return Client.instance.frameWidth - 241;
    }

    public int getScreenHeight() {
        return Client.instance.frameHeight - 165;
    }

}