package ps.disergent.client.privilege;

/**
 * Created by Jason MacKeigan on 2017-05-02 at 2:08 PM
 */
public enum SpecialPrivilege implements Privilege {
    PLAYER(Crown.NONE),
    TOP_PKER(Crown.TOP_PKER),
    IRONMAN(Crown.IRONMAN),
    HARDCORE_IRONMAN(Crown.HARDCORE_IRONMAN),
    ULTIMATE_IRONMAN(Crown.ULTIMATE_IRONMAN),
    KOTS_IRONMAN(Crown.KOTS_IRONMAN),
    PK_MODE(Crown.SKULL),
    VETERAN(Crown.VETERAN)
    ;

    private final Crown crown;

    SpecialPrivilege(Crown crown) {
        this.crown = crown;
    }

    @Override
    public Crown getCrown() {
        return crown;
    }
}
