package ps.disergent.client.interfaces.component;

import java.awt.*;
import java.util.Arrays;

import ps.disergent.client.Client;
import ps.disergent.client.interfaces.Widget;

public class WidgetComponent extends Widget {

    private int indexOffset;

    public WidgetComponent() {
        super();
    }

    public WidgetComponent(int id) {
        super(id);
    }

    public void init() {

    }

    public void add(WidgetComponent component, Point point) {
        add(component, point.x, point.y);
    }

    public void add(WidgetComponent component, int x, int y) {
        assignIndex(component);
        child(component, x, y);
    }

    public void child(Widget widget, Point point) {
        child(widget, point.x, point.y);
    }

    public void child(Widget widget, int x, int y) {
        if (children != null) {
            children = Arrays.copyOf(children, children.length + 1);
            childX = Arrays.copyOf(childX, childX.length + 1);
            childY = Arrays.copyOf(childY, childY.length + 1);
        } else {
            children = new int[1];
            childX = new int[1];
            childY = new int[1];
        }

        int index = children.length - 1;
        widget.parentID = id;

        children[index] = widget.id;
        childX[index] = x;
        childY[index] = y;
    }

    public void assignIndex(Widget widget) {
        if (widget.id > 0) {
            return;
        }

        Widget child = Widget.widgets[id + indexOffset];
        if (child.children != null) {
            indexOffset += child.children.length;
        }

        widget.id = this.id + ++indexOffset;
        Widget.widgets[widget.id] = widget;
    }

    public void appendConfig(int operator, int comparison, int[] values) {
        if (anIntArray245 == null) {
            anIntArray245 = new int[1];
            anIntArray212 = new int[1];
            valueIndexArray = new int[1][];
        } else {
            anIntArray245 = Arrays.copyOf(anIntArray245, anIntArray245.length + 1);
            anIntArray212 = Arrays.copyOf(anIntArray212, anIntArray212.length + 1);
            valueIndexArray = Arrays.copyOf(valueIndexArray, valueIndexArray.length + 1);
        }

        int index = anIntArray245.length - 1;
        anIntArray245[index] = operator;
        anIntArray212[index] = comparison;
        valueIndexArray[index] = values;
    }

    public void setSize(int width, int height) {
        this.width = width;
        this.height = height;
    }

    public Point center() {
        int centerX = Client.instance.screenAreaWidth - width >> 1;
        int centerY = Client.instance.screenAreaHeight - height >> 1;
        return new Point(centerX, centerY);
    }

    public int getWidth() {
        return width;
    }

    public int getHeight() {
        return height;
    }

}