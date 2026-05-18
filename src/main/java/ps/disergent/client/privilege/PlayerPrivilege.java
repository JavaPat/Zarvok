package ps.disergent.client.privilege;

public enum PlayerPrivilege implements Privilege {
	PLAYER(Crown.NONE),
	SPAWN_YOUTUBER(Crown.YOUTUBE),
	NORMAL_YOUTUBER(Crown.YOUTUBE),
	FORUM_MOD(Crown.NEON_GREEN_M),
	SUPPORT(Crown.INFORMATION),
	MODERATOR(Crown.SILVER_M),
	GLOBAL_MOD(Crown.PURPLE_M),
	ADMINISTRATOR(Crown.GOLD_A),
	COMMUNITY_MANAGER(Crown.ORANGE_M),
	DEVELOPER(Crown.JAVA),
	OWNER(Crown.RED_M);

	private final Crown crown;

	PlayerPrivilege(Crown crown) {
		this.crown = crown;
	}

	@Override
	public Crown getCrown() {
		return crown;
	}
}
