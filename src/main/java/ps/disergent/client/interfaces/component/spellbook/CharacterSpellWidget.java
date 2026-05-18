package ps.disergent.client.interfaces.component.spellbook;

public class CharacterSpellWidget extends SpellWidget {

    public CharacterSpellWidget(String description, int spriteId, int levelRequired, CastCost... costs) {
        this("", description,  spriteId,  levelRequired, costs);
    }

    public CharacterSpellWidget(String spellName, String description, int spriteId, int levelRequired, CastCost... costs) {
        super(spellName, description, spriteId, levelRequired, costs);
        this.spellUsableOn = 10;
        this.clickingChangesConfig = true;
    }
}