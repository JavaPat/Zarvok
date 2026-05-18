package ps.disergent.client;

/**
 * Created by Ryley Kimmel on 3/12/2017.
 */
public enum World {
LIVE("127.0.0.1"),

//LIVE("5.249.165.210"),
	LOCAL("127.0.0.1"),
	TEST("127.0.0.1");	

	private final String address;
	private final int port;

	World(String address) {
		this(address, 43595);
	}

	World(String address, int port) {
		this.address = address;
		this.port = port;
	}

	public String getAddress() {
		return address;
	}

	public int getPort() {
		return port;
	}

	public World next() {
		World[] worlds = values();
		int index = ordinal() + 1;
		if (index >= worlds.length) {
			return worlds[0];
		}
		return worlds[index];
	}
}
