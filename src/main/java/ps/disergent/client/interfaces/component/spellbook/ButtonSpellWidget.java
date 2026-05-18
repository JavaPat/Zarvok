package ps.disergent.client.interfaces.component.spellbook;

public class ButtonSpellWidget extends SpellWidget {

    public ButtonSpellWidget(String description, int spriteId, int levelRequired, CastCost... costs) {
        this("", description,  spriteId,  levelRequired, costs);
    }

    public ButtonSpellWidget(String spellName, String description, int spriteId, int levelRequired, CastCost... costs) {
        super(spellName, description, spriteId, levelRequired, costs);
        this.atActionType = 1;
        setSpellName(spellName);
    }

    @Override
    public void setSpellName(String spellName) {
        super.setSpellName(spellName);
        this.tooltip = "Cast @gre@" + spellName;
    }

}