package ps.disergent.client.interfaces;

/**
 * Created by Ryley Kimmel on 2/12/2017.
 */
public class MenuAction {
	private final String name;

	private final int id;

	public MenuAction(String name, int id) {
		this.name = name;
		this.id = id;
	}

	public int getId() {
		return id;
	}

	public String getName() {
		return name;
	}
}
