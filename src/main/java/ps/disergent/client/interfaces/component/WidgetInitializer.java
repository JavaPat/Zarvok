package ps.disergent.client.interfaces.component;

import java.util.ArrayList;
import java.util.List;

import ps.disergent.client.interfaces.Widget;
import ps.disergent.client.interfaces.component.crafting.JewelryWidget;
import ps.disergent.client.interfaces.component.spellbook.StandardSpellbookWidget;

public class WidgetInitializer {

    private static List<WidgetComponent> widgets = new ArrayList<>();

    public static void add(WidgetComponent component) {
        widgets.add(component);
    }

    public static void init() {
        if (Widget.widgets == null) {
            return;
        }

        widgets.clear();
        add(new StandardSpellbookWidget());
        add(new JewelryWidget());
        widgets.forEach(WidgetComponent::init);
    }

}
