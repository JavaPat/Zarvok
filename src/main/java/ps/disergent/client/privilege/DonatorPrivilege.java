package ps.disergent.client.privilege;

public enum DonatorPrivilege implements Privilege {
	PLAYER(Crown.NONE),
	REGULAR(Crown.RED_DOLLAR_SIGN),//GREEN_DOLLAR_SIGN
	SUPER(Crown.BLUE_DOLLAR_SIGN),//
	EXTREME(Crown.GREEN_DOLLAR_SIGN),
	LEGENDARY(Crown.PURPLE_DOLLAR_SIGN),
	DIVINE(Crown.PINK_DOLLAR_SIGN),
	IMMORTAL(Crown.ORANGE_DOLLAR_SIGN),
	MASTER(Crown.GOLD_DOLLAR_SIGN);

	private final Crown crown;

	DonatorPrivilege(Crown crown) {
		this.crown = crown;
	}

	@Override
	public Crown getCrown() {
		return crown;
	}

}
