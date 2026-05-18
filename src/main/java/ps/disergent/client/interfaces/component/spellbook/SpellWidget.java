package ps.disergent.client.interfaces.component.spellbook;

import java.util.ArrayList;
import java.util.List;

import ps.disergent.client.Client;
import ps.disergent.client.interfaces.component.button.ButtonWidget;

public class SpellWidget extends ButtonWidget {

    private final String description;
    private final int levelRequired;
    private final CastCost[] costs;

    public SpellWidget(String spellName, String description, int spriteId, int levelRequired, CastCost... costs) {
        super(Client.getSprite("spells/" + spriteId + "_0"), Client.getSprite("spells/" + spriteId + "_1"), description);
        this.spellName = spellName;
        this.atActionType = 2;
        this.selectedActionName = "Cast on";

        this.description = description;
        this.levelRequired = levelRequired;
        this.costs = costs;
        setRequirementConfigurations();
    }

    private void setRequirementConfigurations() {
        for (CastCost cost : costs) {
            appendConfig(3, cost.getAmount() - 1, cost.getDependency().getInterfaceConfig());
        }

        List<Integer> values = new ArrayList<>();
        values.add(1);
        values.add(6);
        values.add(0);

        int[] valueArray = values.stream().mapToInt(i -> i).toArray();
        appendConfig(3, levelRequired - 1, valueArray);
    }

    public String getDescription() {
        return description;
    }

    public int getLevelRequired() {
        return levelRequired;
    }

    public CastCost[] getCosts() {
        return costs;
    }

    public void setSpellName(String spellName) {
        this.spellName = spellName;
    }

}