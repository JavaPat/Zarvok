package ps.disergent.client.interfaces.component.crafting;

import static ps.disergent.client.interfaces.component.model.Font.*;

import ps.disergent.client.interfaces.Widget;
import ps.disergent.client.interfaces.component.WidgetComponent;
import ps.disergent.client.interfaces.component.button.CloseButtonWidget;
import ps.disergent.client.interfaces.component.container.ScreenWidget;
import ps.disergent.client.interfaces.component.model.*;

public class JewelryWidget extends ScreenWidget {

    public static final int ID = 18786;

    public JewelryWidget() {
        super(ID);
    }

    @Override
    public void init() {
        WidgetComponent background = new SpriteWidget("291");
        WidgetComponent closeButton = new CloseButtonWidget();
        WidgetComponent title = new TextWidget("What would you like to make?", BOLD, 0xFE981F, Alignment.CENTER, Decoration.SHADOW);

        WidgetComponent ringTitle = new TextWidget("Rings", BOLD, 0xFE981F, Alignment.CENTER, Decoration.SHADOW);
        WidgetComponent necklaceTitle = new TextWidget("Necklaces", BOLD, 0xFE981F, Alignment.CENTER, Decoration.SHADOW);
        WidgetComponent amuletTitle = new TextWidget("Amulets", BOLD, 0xFE981F, Alignment.CENTER, Decoration.SHADOW);
        WidgetComponent braceletTitle = new TextWidget("Bracelets", BOLD, 0xFE981F, Alignment.CENTER, Decoration.SHADOW);

        Widget ringContainer = Widget.get(4233);
        Widget necklaceContainer = Widget.get(4239);
        Widget amuletContainer = Widget.get(4245);
        WidgetComponent braceletContainer = new ItemContainerWidget(8, 1, 8, 0);
        braceletContainer.actions = ringContainer.actions;

        ringContainer.resizeItemContainer(8, 8, 1);
        necklaceContainer.resizeItemContainer(8, 8, 1);
        amuletContainer.resizeItemContainer(8, 8, 1);

        Widget ringMouldModel = Widget.get(4229);
        Widget necklaceMouldModel = Widget.get(4235);
        Widget amuletMouldModel = Widget.get(4241);
        WidgetComponent braceletMouldModel = new ModelWidget(32, 32, 24565, 442, 340, 96);

        WidgetComponent ringMouldText = new TextWidget("You need a ring mould to craft rings.", REGULAR, 0xFE981F, Alignment.CENTER, Decoration.SHADOW);
        WidgetComponent necklaceMouldText = new TextWidget("You need a necklace mould to craft necklaces.", REGULAR, 0xFE981F, Alignment.CENTER, Decoration.SHADOW);
        WidgetComponent amuletMouldText = new TextWidget("You need an amulet mould to craft amulets.", REGULAR, 0xFE981F, Alignment.CENTER, Decoration.SHADOW);
        WidgetComponent braceletMouldText = new TextWidget("You need a bracelet mould to craft bracelets.", REGULAR, 0xFE981F, Alignment.CENTER, Decoration.SHADOW);

        int x = 10;
        int y = 10;

        add(background, x, y);
        add(closeButton, x + 460, y + 7);
        add(title, x + 244, y + 10);

        add(ringTitle, x + 244, y + 47);
        child(ringContainer, x + 88, y + 70);
        child(ringMouldModel, x + 55, y + 69);
        add(ringMouldText, x + 244, y + 75);

        add(necklaceTitle, x + 244, y + 107);
        child(necklaceContainer, x + 88, y + 130);
        child(necklaceMouldModel, x + 55, y + 129);
        add(necklaceMouldText, x + 244, y + 135);

        add(amuletTitle, x + 244, y + 167);
        child(amuletContainer, x + 88, y + 190);
        child(amuletMouldModel, x + 62, y + 189);
        add(amuletMouldText, x + 244, y + 195);

        add(braceletTitle, x + 244, y + 227);
        add(braceletContainer, x + 88, y + 250);
        add(braceletMouldModel, x + 58, y + 249);
        add(braceletMouldText, x + 244, y + 255);
    }

}