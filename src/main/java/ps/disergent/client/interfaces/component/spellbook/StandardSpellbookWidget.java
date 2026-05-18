package ps.disergent.client.interfaces.component.spellbook;

import java.awt.Graphics;

import static ps.disergent.client.interfaces.component.spellbook.Spells.*;

import java.awt.Color;
import java.awt.image.BufferedImage;
import java.util.ArrayList;
import java.util.List;

import ps.disergent.client.Sprite;
import ps.disergent.client.interfaces.component.container.ContainerWidget;
import ps.disergent.client.interfaces.component.model.Font;
import ps.disergent.client.interfaces.component.model.ItemWidget;
import ps.disergent.client.interfaces.component.model.SpriteWidget;
import ps.disergent.client.interfaces.component.model.TextWidget;
import ps.disergent.client.interfaces.component.model.TextWidget.*;

public class StandardSpellbookWidget extends ContainerWidget {

    public static final int ID = 19301;

    private static final Spells[] spells = {
            HOME_TELEPORT, WIND_STRIKE, CONFUSE, ENCHANT_CROSSBOW_BOLT, WATER_STRIKE, LVL1_ENCHANT, EARTH_STRIKE,
            WEAKEN, FIRE_STRIKE, BONES_TO_BANANAS, WIND_BOLT, CURSE, BIND, LOW_LEVEL_ALCHEMY,
            WATER_BOLT, TRAINING_TELEPORT, LVL2_ENCHANT, EARTH_BOLT, MINIGAME_TELEPORT, TELEKINETIC_GRAB, FIRE_BOLT,
            WILDERNESS_TELEPORT, CRUMBLE_UNDEAD, TELEPORT_TO_HOUSE, WIND_BLAST, SUPERHEAT_ITEM, BOSS_TELEPORT, WATER_BLAST,
            LVL3_ENCHANT, IBAN_BLAST, SNARE, MAGIC_DART, SKILLING_TELEPORT, EARTH_BLAST, HIGH_LEVEL_ALCHEMY,
            CHARGE_WATER_ORB, LVL4_ENCHANT, CITY_TELEPORT, FIRE_BLAST, CHARGE_EARTH_ORGB, BONES_TO_PEACHES, SARADOMIN_STRIKE,
            CLAWS_OF_GUTHIX, FLAMES_OF_ZAMORAK, TROLLHEIM_TELEPORT, WIND_WAVE, CHARGE_FIRE_ORB, TELEPORT_TO_APE_ATOLL, WATER_WAVE,
            CHARGE_AIR_ORB, VULNERABILITY, LVL5_ENCHANT, TELEPORT_TO_KOUREND, EARTH_WAVE, ENFEEBLE, TELEOTHER_LUMBRIDGE,
            FIRE_WAVE, ENTANGLE, STUN, CHARGE, WIND_SURGE, TELEOTHER_FALADOR, WATER_SURGE,
            TELE_BLOCK, TELEPORT_TO_TARGET, LVL6_ENCHANT, TELEOTHER_CAMELOT, EARTH_SURGE, LVL7_ENCHANT, FIRE_SURGE
    };

    public static final Spells[] COMBAT_SPELLS = {
            WIND_STRIKE, CONFUSE, WATER_STRIKE, EARTH_STRIKE, WEAKEN, FIRE_STRIKE, WIND_BOLT, CURSE, BIND,
            WATER_BOLT, EARTH_BOLT, FIRE_BOLT, CRUMBLE_UNDEAD, WIND_BLAST, WATER_BLAST, IBAN_BLAST, SNARE,
            MAGIC_DART, EARTH_BLAST, FIRE_BLAST, SARADOMIN_STRIKE, CLAWS_OF_GUTHIX, FLAMES_OF_ZAMORAK,
            WIND_WAVE, WATER_WAVE, VULNERABILITY, EARTH_WAVE, ENFEEBLE, FIRE_WAVE, ENTANGLE, STUN,
            WIND_SURGE, WATER_SURGE, EARTH_SURGE, FIRE_SURGE
    };

    public StandardSpellbookWidget() {
        super(ID);
    }

    @Override
    public void init() {
        int startX = 11;
        int startY = 13;

        for (int i = 0; i < spells.length; i++) {
            int row = (i / 7);
            int column = i - (row * 7);

            int x = startX + (column * 24);
            int y = startY + (row * 24);

            SpellWidget spellWidget = spells[i].getWidget();
            add(spellWidget, x, y);
        }

        for (int i = 0; i < spells.length; i++) {
            createDescriptionBox(i);
        }
    }

    private void createDescriptionBox(int spellIndex) {
        SpellWidget spell = spells[spellIndex].getWidget();
        String title = "Level " + spell.getLevelRequired() + " : " + spell.spellName;
        String[] description = splitToLines(spell.getDescription()); // 175
        CastCost[] costs = spell.getCosts();

        int width = 179;
        int height = 24 + (description.length * 10) + (costs.length > 0 ? 46 : 0);

        int descriptionX = 5;
        int descriptionY = spellIndex + 1 > spells.length / 2 ? 8 : 258 - height;

        ContainerWidget container = new ContainerWidget();
        add(container, descriptionX, descriptionY);

        SpriteWidget background = new SpriteWidget(createBoxSprite(width, height), true);
        container.add(background, 0, 0);

        container.add(new TextWidget(title, Font.REGULAR, 0xFE981F, Font.Alignment.CENTER, Font.Decoration.NONE), 89, 2);
        for (int i = 0; i < description.length; i++) {
            container.add(new TextWidget(description[i], Font.SMALL, 0xAF6A1A, Font.Alignment.CENTER, Font.Decoration.NONE), 89, 16 + (i * 10));
        }

        int costWidth = costs.length == 0 ? 175 : 175 / costs.length;
        int costX = 2;
        int costY = height - 49;
        for (int i = 0; i < costs.length; i++) {
            int[] runes = costs[i].getDependency().getRuneIds();
            int[] staffs = costs[i].getDependency().getStaffIds();
            int itemId = runes.length > 0 ? runes[0] : staffs.length > 0 ? staffs[0] : -1;
            if (itemId == -1) {
                continue;
            }

            ItemWidget itemWidget = new ItemWidget(itemId);
            itemWidget.setDecorated(false);

            int itemX = (costWidth - 28) / 2;
            container.add(itemWidget, costX + itemX + (costWidth * i), costY);

            TextWidget costText = new TextWidget("%1/" + costs[i].getAmount(), Font.SMALL, 0xFF0000, Font.Alignment.CENTER, Font.Decoration.NONE);
            costText.appendConfig(3, costs[i].getAmount() - 1, costs[i].getDependency().getInterfaceConfig());
            costText.anInt219 = 0x00FF00;
            costText.clickingChangesConfig = true;

            int textX = costWidth / 2 + 2;
            container.add(costText, costX + textX + (costWidth * i), costY + 35);
        }

        container.isMouseoverTriggered = true;
        spell.hoverType = container.id;
    }

    private String[] splitToLines(String string) {
        List<String> lines = new ArrayList<>();

        String line = "";
        for (String word : string.split(" ")) {
            int width = Font.SMALL.getFontStyle().getTextWidth(line + " " + word);
            if (width > 175) {
                lines.add(line);
                line = word;
                continue;
            }

            if (!line.isEmpty()) {
                line += " ";
            }

            line += word;
        }

        if (!line.isEmpty()) {
            lines.add(line);
        }

        return lines.toArray(new String[lines.size()]);
    }

    private Sprite createBoxSprite(int width, int height) {
        BufferedImage image = new BufferedImage(width, height, BufferedImage.TYPE_INT_ARGB);

        Graphics graphics = image.getGraphics();
        graphics.setColor(new Color(0, 0, 0, 160));
        graphics.fillRect(0, 0, width, height);
        graphics.setColor(new Color(0x2E2B23));
        graphics.drawRect(1, 1, width - 3, height - 3);
        graphics.setColor(new Color(0x726451));
        graphics.drawRect(0, 0, width - 1, height - 1);
        graphics.dispose();

        return new Sprite(image);
    }

}