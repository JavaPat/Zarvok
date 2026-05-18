package ps.disergent.client;

import java.util.List;

public class HoverMenu {

	public int id;
	public String text;

	public List<Integer> items;

	public HoverMenu(String text, List<Integer> items) {
		this.text = text;
		this.items = items;
		
		if (ItemDefinition.forID(6199) != null) {
			this.text = "Mystery Box - Best Box in game";
			this.items = items;
		}
			
		
		
	}

	public HoverMenu(String text) {
		
		this(text, null);
		
	}

}
