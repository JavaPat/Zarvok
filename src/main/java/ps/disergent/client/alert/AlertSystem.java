package ps.disergent.client.alert;

import ps.disergent.client.Client;
import ps.disergent.client.DrawingArea;
import ps.disergent.client.ItemDefinition;
import ps.disergent.client.Sprite;

public class AlertSystem {

    private static final int DEFAULT_ITEM_ID = 6199;

    private boolean closed = true;
    private boolean hovered;

    private String title;
    private String line1;
    private String line2;

    private int leftItemId = DEFAULT_ITEM_ID;
    private int rightItemId = DEFAULT_ITEM_ID;

    private final int alertColor = 0x000000;
    private final int titleColor = 0xFFC300;
    private final int line1Color = 0xFFFFFF;
    private final int line2Color = 0xF70039;

    public void render() {
        if (closed) {
            return;
        }

        Client client = Client.instance;
        int xPos = getX();
        int yPos = getY() + 20;

        int boxWidth = 484;
        int boxHeight = 70;

        DrawingArea.drawAlphaFilledPixels(xPos, yPos, boxWidth, boxHeight, alertColor, hovered ? 115 : 90);

        int spriteScale = 50;

        // left item
        int leftItemX = xPos + 12;
        int leftItemY = yPos + 2;
        drawItem(leftItemId <= 0 ? DEFAULT_ITEM_ID : leftItemId, leftItemX, leftItemY, spriteScale);

        // right item
        int rightItemX = xPos + boxWidth - spriteScale - 12;
        int rightItemY = yPos + 2;
        drawItem(rightItemId <= 0 ? DEFAULT_ITEM_ID : rightItemId, rightItemX, rightItemY, spriteScale);

        // center text area between both items
        int textCenterX = xPos + (boxWidth / 2);

        String formattedTitle = formatFirst(title);
        String formattedLine1 = formatFirst(line1);
        String formattedLine2 = formatEach(line2);

        client.boldText.drawText(0, formattedTitle, yPos + 16, textCenterX + 1);
        client.boldText.drawText(titleColor, formattedTitle, yPos + 15, textCenterX);

        client.smallText.drawText(0, formattedLine1, yPos + 36, textCenterX + 1);
        client.smallText.drawText(line1Color, formattedLine1, yPos + 35, textCenterX);

        client.smallText.drawText(0, formattedLine2, yPos + 56, textCenterX + 1);
        client.smallText.drawText(line2Color, formattedLine2, yPos + 55, textCenterX);
    }

    private void drawItem(int itemId, int x, int y, int scale) {
        try {
            Sprite sprite = ItemDefinition.getSprite(itemId, 1, 0);
            if (sprite != null) {
                sprite.drawSpriteScaled(x, y, scale, scale);
            }
        } catch (Exception e) {
            // fail silently
        }
    }

    private String formatFirst(String text) {
        if (text == null || text.isEmpty()) {
            return "";
        }
        return Client.capitalizeFirstChar(text).replace("_", " ");
    }

    private String formatEach(String text) {
        if (text == null || text.isEmpty()) {
            return "";
        }
        return Client.capitalizeEachFirstLetter(text).replace("_", " ");
    }

    public int getX() {
        Client client = Client.instance;
        int xPos = 14;
        if (Client.frameMode != Client.ScreenMode.FIXED) {
            xPos = client.frameWidth - 750;
        }
        return xPos;
    }

    public int getY() {
        Client client = Client.instance;
        int yPos = 250;
        if (Client.frameMode != Client.ScreenMode.FIXED) {
            yPos = Client.frameMode == Client.ScreenMode.RESIZABLE ? client.frameHeight - 150 : client.frameHeight - 250;
        }
        return yPos;
    }

    public void processMouse(int x, int y) {
        Client client = Client.instance;
        if (!closed) {
            hovered = (x >= getX() && x <= getX() + 484 && y >= getY() && y <= getY() + 79);
            if (hovered) {
                client.menuActionName[1] = "Dismiss";
                client.menuActionID[1] = 476;
                client.menuActionRow = 2;
            }
        }
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getLine1() {
        return line1;
    }

    public void setLine1(String line1) {
        this.line1 = line1;
    }

    public String getLine2() {
        return line2;
    }

    public void setLine2(String line2) {
        this.line2 = line2;
    }

    public int getLeftItemId() {
        return leftItemId <= 0 ? DEFAULT_ITEM_ID : leftItemId;
    }

    public void setLeftItemId(int leftItemId) {
        this.leftItemId = leftItemId <= 0 ? DEFAULT_ITEM_ID : leftItemId;
    }

    public int getRightItemId() {
        return rightItemId <= 0 ? DEFAULT_ITEM_ID : rightItemId;
    }

    public void setRightItemId(int rightItemId) {
        this.rightItemId = rightItemId <= 0 ? DEFAULT_ITEM_ID : rightItemId;
    }

    public void setItems(int leftItemId, int rightItemId) {
        this.leftItemId = leftItemId <= 0 ? DEFAULT_ITEM_ID : leftItemId;
        this.rightItemId = rightItemId <= 0 ? DEFAULT_ITEM_ID : rightItemId;
    }

    public boolean isClosed() {
        return closed;
    }

    public void setClosed(boolean closed) {
        this.closed = closed;
    }
}