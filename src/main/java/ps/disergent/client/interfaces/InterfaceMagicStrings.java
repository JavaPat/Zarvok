package ps.disergent.client.interfaces;

import ps.disergent.client.TextDrawingArea;

public class InterfaceMagicStrings extends Interface {

	@Override
	public void load(TextDrawingArea[] fonts) {
		// Normals
		s(1300, 1301, "Training");
		s(1325, 1326, "Area");
		s(1350, 1351, "Pking");
		s(1382, 1383, "Boss");
		s(1415, 1416, "Skilling");
		s(1454, 1455, "City");
		//		s(18472, 18473, "PvP");
		//		s(7457, 7458, "Ice Plateau");

		// Ancients
		s(13037, 13038, "Training");
		s(13047, 13048, "Area");
		s(13055, 13056, "Pking");
		s(13063, 13064, "Boss");
		s(13071, 13072, "Skilling");
		s(13081, 13082, "City");
		//		s(13089, 13090, "Ardougne");
		//		s(13097, 13098, "Ice Plateau");

		// Lunars
		s(30067, 30068, "Training");
		s(30078, 30079, "Area");
		s(30086, 30087, "Pking");
		s(30109, 30110, "Boss");
		s(30117, 30118, "Skilling");
		s(30141, 30142, "City");
		/*s(30149, 30150, "Ardougne");
		s(30165, 30166, "Yanille");
		s(30229, 30230, "Fishing Guild");
		s(30253, 30254, "Catherby");
		s(30261, 30262, "Taverly");
		s(30269, 30270, "Ice Plateau");
//		s(30117, 30118, "Falador");
		s(30173, 30174, "PvP");
		s(30237, 30238, "Canifis");*/
	}

	private void s(int id, int id2, String s) {
		Widget.get(id).message = s + " Teleport";
		Widget.get(id2).message = "Teleports you to " + s;
	}

	@Override
	public boolean button(int button) {
		return false;
	}

	@Override
	public boolean configPacketReceived(int config, int value) {
		return false;
	}

	@Override
	public boolean configButtonClicked(int config, int value) {
		return false;
	}


}
