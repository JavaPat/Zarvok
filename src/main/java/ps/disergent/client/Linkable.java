package ps.disergent.client;

public class Linkable {

	public long key;
	public Linkable prev;
	public Linkable next;

	public final void unlink() {
		if (next == null) {
			return;
		}

		next.prev = prev;
		prev.next = next;
		prev = null;
		next = null;
	}

}
