package ps.disergent.client.interfaces.component.model;

public class ItemWidget extends ItemContainerWidget {

    public ItemWidget(int itemId) {
        super(1, 1, 0, 0);
        this.inv[0] = itemId + 1;
        this.stacks[0] = 1;
        this.hideInvStackSizes = true;
    }

}