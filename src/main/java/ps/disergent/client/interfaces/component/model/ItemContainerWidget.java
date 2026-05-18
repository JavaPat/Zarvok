package ps.disergent.client.interfaces.component.model;

import java.util.Arrays;

import ps.disergent.client.interfaces.component.WidgetComponent;

public class ItemContainerWidget extends WidgetComponent {

    private boolean decorated;

    public ItemContainerWidget(int width, int height, int padX, int padY) {
        this.type = 2;
        this.width = width;
        this.height = height;

        int size = width * height;
        this.inv = new int[size];
        this.stacks = new int[size];
        this.itemOpacity = new int[size];
        this.spritesY = new int[size];
        this.spritesX = new int[size];

        this.invSpritePadX = padX;
        this.invSpritePadY = padY;

        Arrays.fill(this.itemOpacity, -1);

        this.decorated = true;
    }

    public void setDecorated(boolean decorated) {
        this.decorated = decorated;
    }

    public boolean isDecorated() {
        return decorated;
    }

}