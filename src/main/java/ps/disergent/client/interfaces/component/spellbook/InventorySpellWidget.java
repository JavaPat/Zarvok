package ps.disergent.client.interfaces.component.spellbook;

public class InventorySpellWidget extends SpellWidget {

    public InventorySpellWidget(String description, int spriteId, int levelRequired, CastCost... costs) {
        this("", description,  spriteId,  levelRequired, costs);
    }

    public InventorySpellWidget(String spellName, String description, int spriteId, int levelRequired, CastCost... costs) {
        super(spellName, description, spriteId, levelRequired, costs);
        this.atActionType = 2;
        this.spellUsableOn = 16;
    }

}