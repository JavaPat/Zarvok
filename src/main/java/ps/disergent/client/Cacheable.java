package ps.disergent.client;

public class Cacheable extends Linkable {

	public Cacheable prevNodeSub;
	public Cacheable nextNodeSub;

	public final void unlinkSub() {
		if (nextNodeSub == null) {
			return;
		}
		nextNodeSub.prevNodeSub = prevNodeSub;
		prevNodeSub.nextNodeSub = nextNodeSub;
		prevNodeSub = null;
		nextNodeSub = null;
	}

}
