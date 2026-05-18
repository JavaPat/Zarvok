package ps.disergent.client;

final class NodeCache {

	private final int size;

	private final Linkable[] cache;

	public NodeCache() {
		int i = 1024;// was parameter
		size = i;
		cache = new Linkable[i];
		for (int k = 0; k < i; k++) {
			Linkable linkable = cache[k] = new Linkable();
			linkable.prev = linkable;
			linkable.next = linkable;
		}

	}

	public Linkable findNodeByID(long l) {
		Linkable linkable = cache[(int) (l & (long) (size - 1))];
		for (Linkable prev = linkable.prev; prev != linkable; prev = prev.prev)
			if (prev.key == l)
				return prev;

		return null;
	}

	public void removeFromCache(Linkable linkable, long l) {
		try {
			if (linkable.next != null)
				linkable.unlink();
			Linkable next = cache[(int) (l & (long) (size - 1))];
			linkable.next = next.next;
			linkable.prev = next;
			linkable.next.prev = linkable;
			linkable.prev.next = linkable;
			linkable.key = l;
			return;
		} catch (RuntimeException runtimeexception) {
			Signlink.reporterror("91499, " + linkable + ", " + l + ", " + (byte) 7 + ", " + runtimeexception.toString());
		}
		throw new RuntimeException();
	}
}
