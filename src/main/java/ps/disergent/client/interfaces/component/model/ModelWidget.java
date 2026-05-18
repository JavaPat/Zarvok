package ps.disergent.client.interfaces.component.model;

import ps.disergent.client.interfaces.component.WidgetComponent;

public class ModelWidget extends WidgetComponent {

    public ModelWidget(int width, int height, int modelId, int zoom, int rotationX, int rotationY) {
        this.type = 6;
        this.mediaType = 1;
        this.width = width;
        this.height = height;
        this.mediaID = modelId;
        this.modelZoom = zoom;
        this.modelRotation1 = rotationX;
        this.modelRotation2 = rotationY;
    }

}
