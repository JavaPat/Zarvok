package ps.disergent.client.interfaces.component.spellbook;

public class ItemSpellWidget extends SpellWidget {

    public ItemSpellWidget(String description, int spriteId, int levelRequired, CastCost... costs) {
        this("", description,  spriteId,  levelRequired, costs);
    }

    public ItemSpellWidget(String spellName, String description, int spriteId, int levelRequired, CastCost... costs) {
        super(spellName, description, spriteId, levelRequired, costs);
        this.spellUsableOn = 1;
        this.clickingChangesConfig = true;
    }

}
