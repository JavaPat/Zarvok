package ps.disergent.client.interfaces.component.spellbook;

public class CastCost {

    private final CastItem dependency;
    private final int amount;

    private CastCost(CastItem dependency, int amount) {
        this.dependency = dependency;
        this.amount = amount;
    }

    public CastItem getDependency() {
        return dependency;
    }

    public int getAmount() {
        return amount;
    }

    public static CastCost of(CastItem dependency) {
        return of(dependency, 1);
    }

    public static CastCost of(CastItem dependency, int amount) {
        return new CastCost(dependency, amount);
    }

    public static CastCost[] of(CastItem dependencyA, int amountA, CastItem dependencyB, int amountB) {
        return new CastCost[]{of(dependencyA, amountA), of(dependencyB, amountB)};
    }

    public static CastCost[] of(CastItem dependencyA, int amountA, CastItem dependencyB, int amountB, CastItem dependencyC, int amountC) {
        return new CastCost[]{of(dependencyA, amountA), of(dependencyB, amountB), of(dependencyC, amountC)};
    }

    public static CastCost[] of(CastItem dependencyA, int amountA, CastItem dependencyB, int amountB, CastItem dependencyC, int amountC, CastItem dependencyD, int amountD) {
        return new CastCost[]{of(dependencyA, amountA), of(dependencyB, amountB), of(dependencyC, amountC), of(dependencyD, amountD)};
    }

}