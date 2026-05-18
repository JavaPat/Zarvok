package ps.disergent.client.interfaces.clanchat;

public final class ClanChatMember {
    private final String username;
    private final int rank;

    public ClanChatMember(String username, int rank) {
        this.username = username;
        this.rank = rank;
    }

    public int getRank() {
        return rank;
    }

    public String getUsername() {
        return username;
    }
}
