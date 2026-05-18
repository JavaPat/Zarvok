package ps.disergent.client.interfaces.component.spellbook;

public class ObjectSpellWidget extends SpellWidget {

    public ObjectSpellWidget(String description, int spriteId, int levelRequired, CastCost... costs) {
        this("", description,  spriteId,  levelRequired, costs);
    }

    public ObjectSpellWidget(String spellName, String description, int spriteId, int levelRequired, CastCost... costs) {
        super(spellName, description, spriteId, levelRequired, costs);
        this.spellUsableOn = 4;
        this.clickingChangesConfig = true;
    }
}
