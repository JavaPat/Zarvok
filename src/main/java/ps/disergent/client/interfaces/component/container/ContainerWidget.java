package ps.disergent.client.interfaces.component.container;

import ps.disergent.client.interfaces.component.WidgetComponent;

public class ContainerWidget extends WidgetComponent {

    public ContainerWidget() {
        setSize(512, 700);
    }

    public ContainerWidget(int id) {
        super(id);
        setSize(512, 700);
    }

}