package ps.disergent.client.interfaces;

import java.util.Arrays;
import java.util.LinkedList;

import ps.disergent.client.*;

public abstract class Interface {

    public static final LinkedList<Interface> interfaces = new LinkedList<Interface>();


    static {
        interfaces.add(new InterfaceSettings());
        interfaces.add(new playersOnline());
        interfaces.add(new InterfaceTeleports());
        interfaces.add(new InterfaceLunar());
        interfaces.add(new InterfaceDropTables());
        interfaces.add(new InterfaceSkillMenu());
        interfaces.add(new InterfaceKeyBinding());
        interfaces.add(new InterfaceBank());
        interfaces.add(new InterfaceMagicStrings());
        interfaces.add(new InterfaceItemsKeptOnDeath());
        interfaces.add(new InterfaceHardCodedConfigs());
        interfaces.add(new InterfaceDeathReclaim());
        interfaces.add(new InterfaceTele());
        interfaces.add(new InterfaceTele());
        interfaces.add(new InterfaceRunePouch());
        interfaces.add(new InterfaceExperienceLamp());
        interfaces.add(new StarterInterface());
        interfaces.add(new InterfaceItemSearch());
        interfaces.add(new InterfaceInstanceShop());
        interfaces.add(new InterfaceInstanceStatus());
        interfaces.add(new InterfaceInspection());
        interfaces.add(new starterTaskInterface());
        interfaces.add(new customUpg());
      
        interfaces.add(new InterfaceSlayer());
      //  interfaces.add(new InterfaceTopPker());
        interfaces.add(new InterfaceStarter());
        interfaces.add(new InterfaceSlayerProgression1());
        interfaces.add(new InterfaceSlayerProgression2());
        interfaces.add(new InterfaceSlayerProgression3());
        interfaces.add(new InterfaceSlayerProgression4());
        interfaces.add(new InterfaceIconChanger());
        interfaces.add(new InterfaceLootingBag());
        interfaces.add(new InterfaceVotingPoll());
        interfaces.add(new InterfacePresetEquipment());
        interfaces.add(new InterfacePlayerOwendShop());
        interfaces.add(new InterfaceEnterItemInput());
        interfaces.add(new ItemSpawnAssistant());
        interfaces.add(new InterfaceKotsTimeLeft());
    }

    public static boolean inputFieldEdited(int child) {
        for (Interface i : interfaces) {
            if (i.onInputFieldEdited(child)) {
                return true;
            }
        }

        return false;
    }

    public static boolean containerUpdated(int interfaceId) {
        for (Interface i : interfaces) {
            if (i.containerUpdate(interfaceId)) {
                return true;
            }
        }

        return false;
    }

    public static boolean buttonClicked(int button) {
        for (Interface i : interfaces) {
            if (i.button(button)) {
                return true;
            }
        }

        return false;
    }

    public static boolean configPacket(int config, int value) {
        for (Interface i : interfaces) {
            if (i.configPacketReceived(config, value)) {
                return true;
            }
        }

        return false;
    }

    public static boolean configButton(int config, int value) {
        for (Interface i : interfaces) {
            if (i.configButtonClicked(config, value)) {
                return true;
            }
        }

        return false;
    }

    public static void loadInterfaces(TextDrawingArea[] fonts) {
        for (Interface i : interfaces) {
            try {
                i.load(fonts);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public static void addConfigSprite(int interfaceID, int spriteId, int spriteId2, int configFrame, int configId) {
        Widget hover = Widget.addInterface(interfaceID);
        hover.id = interfaceID;
        hover.parentID = interfaceID;
        hover.type = 5;
        hover.atActionType = 0;
        hover.contentType = 0;
        hover.opacity = 0;
        hover.hoverType = 0;
        hover.disabledSprite = Client.getSprite(spriteId);
        hover.enabledSprite = spriteId2 == -1 ? null : Client.getSprite(spriteId2);
        hover.width = Client.getSprite(spriteId).myWidth;
        hover.height = Client.getSprite(spriteId).myHeight;
        hover.anIntArray245 = new int[1];
        hover.anIntArray212 = new int[1];
        hover.anIntArray245[0] = 1;
        hover.anIntArray212[0] = configId;
        hover.valueIndexArray = new int[1][3];
        hover.valueIndexArray[0][0] = 5;
        hover.valueIndexArray[0][1] = configFrame;
        hover.valueIndexArray[0][2] = 0;
    }

    public static void addButton(int id, int width, int height, String tooltip) {
        Widget tab = Widget.addInterface(id);
        tab.id = id;
        tab.parentID = id;
        tab.type = 5;
        tab.atActionType = 1;
        tab.contentType = 0;
        tab.opacity = (byte) 0;
        tab.hoverType = 52;
        tab.enabledSprite = null;
        tab.disabledSprite = null;
        tab.width = width;
        tab.height = height;
        tab.tooltip = tooltip;
    }

    public static void addHDSprite(int parentId, String name) {
        Widget rsInterface = addSprite(parentId, name);

        rsInterface.advancedSprite = true;
    }

    public static Widget addSprite(int id, String sprite) {
        Widget tab = Widget.addInterface(id);
        tab.id = id;
        tab.parentID = id;
        tab.type = 5;
        tab.atActionType = 0;
        tab.contentType = 0;
        tab.opacity = (byte) 0;
        tab.hoverType = 52;
        tab.enabledSprite = Client.getSprite(sprite);
        tab.disabledSprite = Client.getSprite(sprite);
        tab.width = tab.enabledSprite.myWidth;
        tab.height = tab.enabledSprite.myHeight;
        return tab;
    }

    public static void addSprite(int id, int sprite) {
        addSprite(id, Integer.toString(sprite));
    }

    public static void addButton(int id, Sprite enabled, Sprite disabled, String tooltip) {
        Widget tab = Widget.addInterface(id);
        tab.id = id;
        tab.parentID = id;
        tab.type = 5;
        tab.atActionType = 1;
        tab.contentType = 0;
        tab.opacity = (byte) 0;
        tab.hoverType = 52;
        tab.enabledSprite = enabled;
        tab.disabledSprite = disabled;
        tab.width = tab.enabledSprite.myWidth;
        tab.height = tab.enabledSprite.myHeight;
        tab.tooltip = tooltip;
    }

    public static void addButton(int id, Sprite sprite, String tooltip) {
        addButton(id, sprite, sprite, tooltip);
    }

    public static void addButton(int id, int spriteId, String tooltip) {
        Widget tab = Widget.addInterface(id);
        tab.id = id;
        tab.parentID = id;
        tab.type = 5;
        tab.atActionType = 1;
        tab.contentType = 0;
        tab.opacity = (byte) 0;
        tab.hoverType = 52;
        tab.enabledSprite = Client.getSprite(spriteId);
        tab.disabledSprite = Client.getSprite(spriteId);
        tab.width = tab.enabledSprite.myWidth;
        tab.height = tab.enabledSprite.myHeight;
        tab.tooltip = tooltip;
    }

    public static Widget addItemContainer(int id, int width, int height, String[] actions, int spritePadX, int spritePadY) {
        Widget Tab = Widget.addInterface(id);
        Tab.inv = new int[width * height];
        Tab.stacks = new int[width * height];
        Tab.itemOpacity = new int[width * height];
        Arrays.fill(Tab.itemOpacity, -1);
        Tab.spritesY = new int[width * height];
        Tab.spritesX = new int[width * height];
        Tab.invSpritePadX = spritePadX;
        Tab.invSpritePadY = spritePadY;
        Tab.actions = actions;
        Tab.width = width;
        Tab.hoverType = -1;
        Tab.parentID = id;
        Tab.id = id;
        Tab.scrollMax = 0;
        Tab.type = 2;
        Tab.height = height;
        return Tab;
    }
	
    public static void addSingleItemContainer(int id, String[] actions, int defaultId, int defaultAmount, int defaultOpacity) {
        Widget Tab = Widget.addInterface(id);
        Tab.inv = new int[]{defaultId};
        Tab.stacks = new int[]{defaultAmount};
        Tab.itemOpacity = new int[]{defaultOpacity};
        Arrays.fill(Tab.itemOpacity, -1);
        Tab.spritesY = new int[1];
        Tab.spritesX = new int[1];
        Tab.invSpritePadX = 0;
        Tab.invSpritePadY = 0;
        Tab.actions = actions;
        Tab.width = 1;
        Tab.hoverType = -1;
        Tab.parentID = id;
        Tab.id = id;
        Tab.scrollMax = 0;
        Tab.type = 2;
        Tab.height = 1;
    }
    public static void addManualItemDisplay(int id, int sourceWidgetId, int width, int height) {
        Widget tab = Widget.addInterface(id);
        tab.id = id;
        tab.parentID = id;
        tab.type = 0;
        tab.width = width;
        tab.height = height;
        tab.drawItemManually = true;
        tab.manualItemSource = sourceWidgetId;
        tab.manualDrawWidth = width;
        tab.manualDrawHeight = height;
    }
    public static void addText(int id, String s, int color, boolean centerText, boolean textShadow, int hoverType, TextDrawingArea[] fonts, int fontIndex, int unknown, int width,
            int height) {
        Widget rsinterface = Widget.addInterface(id);
        rsinterface.parentID = id;
        rsinterface.id = id;
        rsinterface.type = 4;
        rsinterface.atActionType = 1;
        rsinterface.width = width;
        rsinterface.height = height;
        rsinterface.contentType = 0;
        rsinterface.opacity = 0;
        rsinterface.hoverType = hoverType;
        rsinterface.centerText = centerText;
        rsinterface.textShadow = textShadow;
        rsinterface.textDrawingAreas = fonts[fontIndex];
        rsinterface.message = s;
        rsinterface.aString228 = "";
        rsinterface.anInt219 = 0;
        rsinterface.textColor = color;
        rsinterface.anInt216 = unknown;
        rsinterface.tooltip = s;
    }

    public static void addConfigButton(int ID, int pID, int bID, int bID2, int width, int height, String tT, int configID, int aT, int configFrame) {
        Widget Tab = Widget.addTabInterface(ID);
        Tab.parentID = pID;
        Tab.id = ID;
        Tab.type = 5;
        Tab.atActionType = aT;
        Tab.contentType = 0;
        Tab.width = width;
        Tab.height = height;
        Tab.opacity = 0;
        Tab.hoverType = -1;
        Tab.anIntArray245 = new int[1];
        Tab.anIntArray212 = new int[1];
        Tab.anIntArray245[0] = 1;
        Tab.anIntArray212[0] = configID;
        Tab.valueIndexArray = new int[1][3];
        Tab.valueIndexArray[0][0] = 5;
        Tab.valueIndexArray[0][1] = configFrame;
        Tab.valueIndexArray[0][2] = 0;
        Tab.disabledSprite = Client.getSprite(bID);
        Tab.enabledSprite = Client.getSprite(bID2);
        Tab.tooltip = tT;
    }

    public static void addConfigButton(int id, int parentId, String enabledSprite, String disabledSprite, int width, int height, String tooltip, int configId, int actionType,
            int configFrame) {
        Widget Tab = Widget.addTabInterface(id);
        Tab.parentID = parentId;
        Tab.id = id;
        Tab.type = 5;
        Tab.atActionType = actionType;
        Tab.contentType = 0;
        Tab.width = width;
        Tab.height = height;
        Tab.opacity = 0;
        Tab.hoverType = -1;
        Tab.anIntArray245 = new int[1];
        Tab.anIntArray212 = new int[1];
        Tab.anIntArray245[0] = 1;
        Tab.anIntArray212[0] = configId;
        Tab.valueIndexArray = new int[1][3];
        Tab.valueIndexArray[0][0] = 5;
        Tab.valueIndexArray[0][1] = configFrame;
        Tab.valueIndexArray[0][2] = 0;
        Tab.disabledSprite = Client.getSprite(enabledSprite);
        Tab.enabledSprite = Client.getSprite(disabledSprite);
        Tab.tooltip = tooltip;
    }

    public static void addClickableText(int id, String text, String tooltip, TextDrawingArea tda[], int idx, int color, boolean center, boolean shadow, int width, int height) {
        Widget tab = Widget.addInterface(id);
        tab.parentID = id;
        tab.id = id;
        tab.type = 4;
        tab.atActionType = 1;
        tab.width = width;
        tab.height = height;
        tab.contentType = 0;
        tab.opacity = 0;
        tab.hoverType = -1;
        tab.centerText = center;
        tab.textShadow = shadow;
        tab.textDrawingAreas = tda[idx];
        tab.message = text;
        tab.aString228 = "";
        tab.textColor = color;
        tab.anInt219 = 0;
        tab.anInt216 = 0xffffff;
        tab.anInt239 = 0;
        tab.tooltip = tooltip;
    }


    public static void addHover(int i, int aT, int cT, int hoverid, int spriteId, int W, int H, String tip) {
        Widget hover = Widget.addInterface(i);
        hover.id = i;
        hover.parentID = i;
        hover.type = 5;
        hover.atActionType = aT;
        hover.contentType = cT;
        hover.hoverType = hoverid;
        hover.enabledSprite = Client.getSprite(spriteId);
        hover.disabledSprite = Client.getSprite(spriteId);
        hover.width = W;
        hover.height = H;
        hover.tooltip = tip;
    }

    public static void addHover(int i, int hoverid, int spriteId, String tip) {
        addHover(i, hoverid, Integer.toString(spriteId), tip);
    }

    public static void addHover(int i, int hoverid, String spriteId, String tip) {
        Widget hover = Widget.addInterface(i);
        hover.id = i;
        hover.parentID = i;
        hover.type = 5;
        hover.atActionType = 4;
        hover.contentType = 0;
        hover.hoverType = hoverid;
        hover.enabledSprite = Client.getSprite(spriteId);
        hover.disabledSprite = Client.getSprite(spriteId);
        hover.width = Client.getSprite(spriteId).myWidth;
        hover.height = Client.getSprite(spriteId).myHeight;
        hover.tooltip = tip;
    }

    public static void addHovered(int i, String sprite, int w, int h, int image) {
        Widget hover = Widget.addInterface(i);
        hover.parentID = i;
        hover.id = i;
        hover.type = 0;
        hover.atActionType = 0;
        hover.width = w;
        hover.height = h;
        hover.isMouseoverTriggered = true;
        hover.hoverType = -1;
        addSprite(image, sprite);
        Widget.setChildren(1, hover);
        Widget.setBounds(image, 0, 0, 0, hover);
    }

    public static void addHovered(int i, int spriteId, int w, int h, int IMAGEID) {
        Widget hover = Widget.addInterface(i);
        hover.parentID = i;
        hover.id = i;
        hover.type = 0;
        hover.atActionType = 0;
        hover.width = w;
        hover.height = h;
        hover.isMouseoverTriggered = true;
        hover.hoverType = -1;
        addSprite(IMAGEID, spriteId);
        Widget.setChildren(1, hover);
        Widget.setBounds(IMAGEID, 0, 0, 0, hover);
    }

    public static void addHoverableText(int id, String text, String tooltip, TextDrawingArea[] fonts, int idx,
            boolean center, boolean textShadowed, int width, int disabledColor, int enabledColor) {
        Widget hover = Widget.addInterface(id);
        hover.id = id;
        hover.parentID = id;
        hover.type = 4;
        hover.atActionType = 1;
        hover.width = width;
        hover.height = 13;
        hover.contentType = 0;
        hover.opacity = 0;
        hover.hoverType = -1;
        hover.centerText = center;
        hover.textShadow = textShadowed;
        hover.textDrawingAreas = fonts[idx];
        hover.message = text;

        hover.textColor = disabledColor;
        hover.anInt216 = enabledColor;
        hover.tooltip = tooltip;
    }

    public static void addHovered(int i, int spriteId, int IMAGEID) {
        Sprite sprite = Client.getSprite(spriteId);
        addHovered(i, spriteId, sprite.myWidth, sprite.myHeight, IMAGEID);
    }

    public static void addHovered(int i, String spriteId, int id) {
        Sprite sprite = Client.getSprite(spriteId);
        addHovered(i, spriteId, sprite.myWidth, sprite.myHeight, id);
    }

    public static void addProperNPC(int interfaceId, int npcId) {
        Widget t = Widget.addInterface(interfaceId);
        NpcDefinition npcDef = NpcDefinition.forID(npcId);
        t.type = 6;

        //	t.disabledAnimationId = -1;
        //t.enabledAnimationId = -1;

        t.modelZoom = 580;
        t.modelRotation1 = 160;
        t.modelRotation2 = 150;
        t.width = 150;
        t.height = 150;
        t.npcDisplay = new Npc();
        t.npcDisplay.definition = npcDef;
        t.contentType = 3500;

    }

    public static void addNPC(int interfaceId, int parentId, int npcId, int modelZoom, boolean rotateNPC) {
        Widget t = Widget.addInterface(interfaceId);
        t.id = interfaceId;
        t.parentID = parentId;
        t.type = 6;
        t.atActionType = 0;
        t.contentType = 7_500;
        t.width = 180;
        t.height = 190;
        t.opacity = 0;
        t.hoverType = 0;
        t.modelZoom = modelZoom;
        t.modelRotation1 = 30;
        t.modelRotation2 = 0;
        t.anInt257 = -1;
        t.anInt258 = -1;
        t.npcDisplay = new Npc();
        t.npcDisplay.definition = NpcDefinition.forID(npcId);
        t.rotateNPC = rotateNPC;
    }

    public abstract void load(TextDrawingArea[] fonts);

    public abstract boolean button(int button);

    public abstract boolean configPacketReceived(int config, int value);

    public abstract boolean configButtonClicked(int config, int value);

    public boolean onInputFieldEdited(int child) {
        return false;
    }

    public boolean containerUpdate(int interfaceId) {
        return false;
    }
}
