package ps.disergent.client;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ItemDefHardcode {
	
	private static final Map<Integer, String> instanceNames = new HashMap<>();

	static {
		instanceNames.put(11526, "Bandos");
		instanceNames.put(11527, "Zamorak");
		instanceNames.put(11528, "Saradomin");
		instanceNames.put(11529, "Armadyl");
		instanceNames.put(11530, "Dagannoths");
		instanceNames.put(11531, "Bork");
		instanceNames.put(11532, "Kalphite");
		instanceNames.put(11533, "Glacors");
		instanceNames.put(11534, "Corporeal");
		instanceNames.put(11535, "Nex");
		instanceNames.put(11536, "KBD");
		instanceNames.put(11537, "Tormented");
		instanceNames.put(11538, "Ice Strykewyrms");
		instanceNames.put(11539, "Desert Strykewyrms");
		instanceNames.put(11540, "Jungle Strykewyrms");

		instanceNames.put(11541, "Fanatic");
		instanceNames.put(11542, "Scorpia");
		instanceNames.put(11543, "Archaeologist");
		instanceNames.put(11544, "Venenatis");
		instanceNames.put(11545, "Callisto");
		instanceNames.put(11546, "Vetion");
		instanceNames.put(11547, "Glod");
		instanceNames.put(11548, "Chaos elemental");
		instanceNames.put(11549, "Barrelchest");
		instanceNames.put(11550, "Kraken");

	}

	public static boolean get(ItemDefinition itemDef) {

		/*
		 * Instance bossing scrolls.
		 */
		if (itemDef.id >= 11526 && itemDef.id <= 11626) {
			itemDef.cloneFrom(ItemDefinition.forID(14796));
			itemDef.name = instanceNames.get(itemDef.id) + " scroll";
			itemDef.description = "Exchange this scroll for " + instanceNames.get(itemDef.id) + " bossing instance.";
			itemDef.itemActions = new String[] {null, null, null, null, "Drop"};
			return true;
		}
		if (itemDef.id >= 30000) {
			itemDef.oldschool = true;
			itemDef.osrs = true;
		
		}

		if (itemDef.nameContains("clue scroll")) {
			itemDef.itemActions = new String[] {"Read", null, "Steps-left", null, "Drop"};
		}

		if (itemDef.id == 20054) {
			itemDef.name = "Ring of Death's Bypass";
			itemDef.cloneFrom(ItemDefinition.forID(20054));
			itemDef.description = "Keeps your items after death.";
			itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
		}

        switch (itemDef.id) {
            case 607:
                itemDef.setName("Imbuement scroll");
                itemDef.itemActions = new String[]{null, null, null, null, "Drop"};
                break;
            case 1:
            	itemDef.modelId= 27660;
            	itemDef.rdc2 = 858888;
            	itemDef.spriteScale = 9000;
            	itemDef.oldschool = true;
            	itemDef.osrs = true;
            	break;
			case 49550:
			case 50655:
				itemDef.itemActions = new String[] {null, "Wear", "Check", "Recoil settings", "Drop"};
				break;
			case 18687:
				itemDef.setName("Lucky disergent Key");
				break;
			case 18688:
				itemDef.setName("Elite disergent Key");
				break;
			case 18689:
				itemDef.setName("Master disergent Key");
				break;

			case 5020:
				itemDef.name = "Bucket of goodwill";
				  itemDef.spriteId = 50052;
				itemDef.itemActions = new String[5];
				itemDef.itemActions[0] = "Empty";
				break;

			case 9477:
				itemDef.name = "Vengeance rune pack";
				itemDef.description = "Contains a set of vengeance runes.";
				itemDef.itemActions = new String[] {"Open", null, null, null, "Drop"};
				break;

			

			case 14484:
				ItemDefinition osrs = ItemDefinition.forID(43652);
				itemDef.cloneFrom(osrs);
				itemDef.oldschool = true;
				itemDef.osrs = true;
				break;
			case 199:
				ItemDefinition gguam = ItemDefinition.forID(30199);
				itemDef.cloneFrom(gguam);
				itemDef.oldschool = true;
				itemDef.osrs = true;
				break;
			case 201:
				ItemDefinition gmar = ItemDefinition.forID(30201);
				itemDef.cloneFrom(gmar);
				itemDef.oldschool = true;
				itemDef.osrs = true;
				break;
			case 203:
				ItemDefinition gtar = ItemDefinition.forID(30203);
				itemDef.cloneFrom(gtar);
				itemDef.oldschool = true;
				itemDef.osrs = true;
				break;
			case 205:
				ItemDefinition ghar = ItemDefinition.forID(30205);
				itemDef.cloneFrom(ghar);
				itemDef.oldschool = true;
				itemDef.osrs = true;
				break;
			case 207:
				ItemDefinition gran = ItemDefinition.forID(30207);
				itemDef.cloneFrom(gran);
				itemDef.oldschool = true;
				itemDef.osrs = true;
				break;
			case 209:
				ItemDefinition giri = ItemDefinition.forID(30209);
				itemDef.cloneFrom(giri);
				itemDef.oldschool = true;
				itemDef.osrs = true;
				break;
			case 211:
				ItemDefinition gavan = ItemDefinition.forID(30211);
				itemDef.cloneFrom(gavan);
				itemDef.oldschool = true;
				itemDef.osrs = true;
				break;
			case 213:
				ItemDefinition gkwa = ItemDefinition.forID(30213);
				itemDef.cloneFrom(gkwa);
				itemDef.oldschool = true;
				itemDef.osrs = true;
				break;
			case 215:
				ItemDefinition gcan = ItemDefinition.forID(30215);
				itemDef.cloneFrom(gcan);
				itemDef.oldschool = true;
				itemDef.osrs = true;
				break;
			case 217:
				ItemDefinition gdwa = ItemDefinition.forID(30217);
				itemDef.cloneFrom(gdwa);
				itemDef.oldschool = true;
				itemDef.osrs = true;
				break;
			case 219:
				ItemDefinition gtor = ItemDefinition.forID(30219);
				itemDef.cloneFrom(gtor);
				itemDef.oldschool = true;
				itemDef.osrs = true;
				break;
			case 3049:
				ItemDefinition gtoa = ItemDefinition.forID(33049);
				itemDef.cloneFrom(gtoa);
				itemDef.oldschool = true;
				itemDef.osrs = true;
				break;
			case 3051:
				ItemDefinition gsna = ItemDefinition.forID(33051);
				itemDef.cloneFrom(gsna);
				itemDef.oldschool = true;
				itemDef.osrs = true;
				break;
			case 2485:
				ItemDefinition glan = ItemDefinition.forID(32485);
				itemDef.cloneFrom(glan);
				itemDef.oldschool = true;
				itemDef.osrs = true;
				break;
			case 249:
				ItemDefinition cgua = ItemDefinition.forID(30249);
				itemDef.cloneFrom(cgua);
				itemDef.oldschool = true;
				itemDef.osrs = true;
				break;
			case 251:
				ItemDefinition cmar = ItemDefinition.forID(30251);
				itemDef.cloneFrom(cmar);
				itemDef.oldschool = true;
				itemDef.osrs = true;
				break;
			case 253:
				ItemDefinition ctar = ItemDefinition.forID(30253);
				itemDef.cloneFrom(ctar);
				itemDef.oldschool = true;
				itemDef.osrs = true;
				break;
			case 255:
				ItemDefinition chgar = ItemDefinition.forID(30255);
				itemDef.cloneFrom(chgar);
				itemDef.oldschool = true;
				itemDef.osrs = true;
				break;
			case 257:
				ItemDefinition cran = ItemDefinition.forID(30257);
				itemDef.cloneFrom(cran);
				itemDef.oldschool = true;
				itemDef.osrs = true;
				break;
			case 2998:
				ItemDefinition cto = ItemDefinition.forID(32998);
				itemDef.cloneFrom(cto);
				itemDef.oldschool = true;
				itemDef.osrs = true;
				break;
			case 259:
				ItemDefinition ciri = ItemDefinition.forID(30259);
				itemDef.cloneFrom(ciri);
				itemDef.oldschool = true;
				itemDef.osrs = true;
				break;
			case 261:
				ItemDefinition cava = ItemDefinition.forID(30261);
				itemDef.cloneFrom(cava);
				itemDef.oldschool = true;
				itemDef.osrs = true;
				break;
			case 263:
				ItemDefinition ckwa = ItemDefinition.forID(30263);
				itemDef.cloneFrom(ckwa);
				itemDef.oldschool = true;
				itemDef.osrs = true;
				break;
			case 3000:
				ItemDefinition csna = ItemDefinition.forID(33000);
				itemDef.cloneFrom(csna);
				itemDef.oldschool = true;
				itemDef.osrs = true;
				break;
			case 265:
				ItemDefinition ccan= ItemDefinition.forID(30265);
				itemDef.cloneFrom(ccan);
				itemDef.oldschool = true;
				itemDef.osrs = true;
				break;
			case 2481:
				ItemDefinition clan= ItemDefinition.forID(32481);
				itemDef.cloneFrom(clan);
				itemDef.oldschool = true;
				itemDef.osrs = true;
				break;
			case 267:
				ItemDefinition cdwa= ItemDefinition.forID(30267);
				itemDef.cloneFrom(cdwa);
				itemDef.oldschool = true;
				itemDef.osrs = true;
				break;
			case 269:
				ItemDefinition ctor= ItemDefinition.forID(30269);
				itemDef.cloneFrom(ctor);
				itemDef.oldschool = true;
				itemDef.osrs = true;
				break;
			case 14836:
				ItemDefinition gwer= ItemDefinition.forID(31527);
				itemDef.cloneFrom(gwer);
				itemDef.oldschool = true;
				itemDef.osrs = true;
				break;
			case 14854:
				ItemDefinition cwer= ItemDefinition.forID(31528);
				itemDef.cloneFrom(cwer);
				itemDef.oldschool = true;
				itemDef.osrs = true;
				break;
			case 2349:
				ItemDefinition bbr= ItemDefinition.forID(32349);
				itemDef.cloneFrom(bbr);
				itemDef.oldschool = true;
				itemDef.osrs = true;
				break;
			case 2351:
				ItemDefinition bir= ItemDefinition.forID(32351);
				itemDef.cloneFrom(bir);
				itemDef.oldschool = true;
				itemDef.osrs = true;
				break;
			case 2353:
				ItemDefinition bst = ItemDefinition.forID(32353);
				itemDef.cloneFrom(bst);
				itemDef.oldschool = true;
				itemDef.osrs = true;
				break;
			case 2355:
				ItemDefinition bsi = ItemDefinition.forID(32355);
				itemDef.cloneFrom(bsi);
				itemDef.oldschool = true;
				itemDef.osrs = true;
				break;
			case 2357:
				ItemDefinition bgo = ItemDefinition.forID(32357);
				itemDef.cloneFrom(bgo);
				itemDef.oldschool = true;
				itemDef.osrs = true;
				break;
			case 2359:
				ItemDefinition bmi = ItemDefinition.forID(32359);
				itemDef.cloneFrom(bmi);
				itemDef.oldschool = true;
				itemDef.osrs = true;
				break;
			case 2361:
				ItemDefinition bad = ItemDefinition.forID(32361);
				itemDef.cloneFrom(bad);
				itemDef.oldschool = true;
				itemDef.osrs = true;
				break;
			case 2363:
				ItemDefinition bru = ItemDefinition.forID(32363);
				itemDef.cloneFrom(bru);
				itemDef.oldschool = true;
				itemDef.osrs = true;
				break;
			case 1265:
				ItemDefinition bpick = ItemDefinition.forID(31265);
				itemDef.cloneFrom(bpick);
				itemDef.oldschool = true;
				itemDef.osrs = true;
				break;
			case 1267:
				ItemDefinition ipick = ItemDefinition.forID(31267);
				itemDef.cloneFrom(ipick);
				itemDef.oldschool = true;
				itemDef.osrs = true;
				break;
			case 1269:
				ItemDefinition spick = ItemDefinition.forID(31269);
				itemDef.cloneFrom(spick);
				itemDef.oldschool = true;
				itemDef.osrs = true;
				break;
			case 1273:
				ItemDefinition mpick = ItemDefinition.forID(31273);
				itemDef.cloneFrom(mpick);
				itemDef.oldschool = true;
				itemDef.osrs = true;
				break;
			case 1271:
				ItemDefinition apick = ItemDefinition.forID(31271);
				itemDef.cloneFrom(apick);
				itemDef.oldschool = true;
				itemDef.osrs = true;
				break;
			case 1275:
				ItemDefinition rpick = ItemDefinition.forID(31275);
				itemDef.cloneFrom(rpick);
				itemDef.oldschool = true;
				itemDef.osrs = true;
				break;
			case 15259:
				ItemDefinition dpick = ItemDefinition.forID(41920);
				itemDef.cloneFrom(dpick);
				itemDef.oldschool = true;
				itemDef.osrs = true;
				break;
			case 2550:
				ItemDefinition rrec = ItemDefinition.forID(32550);
				itemDef.cloneFrom(rrec);
				itemDef.oldschool = true;
				itemDef.osrs = true;
				break;
			
			case 1205:
				ItemDefinition bbd1 = ItemDefinition.forID(31205);
				itemDef.cloneFrom(bbd1);
				itemDef.oldschool = true;
				itemDef.osrs = true;
				break;
			case 1277:
				ItemDefinition bbd2 = ItemDefinition.forID(31277);
				itemDef.cloneFrom(bbd2);
				itemDef.oldschool = true;
				itemDef.osrs = true;
				break;
			case 1321:
				ItemDefinition bbd3 = ItemDefinition.forID(31321);
				itemDef.cloneFrom(bbd3);
				itemDef.oldschool = true;
				itemDef.osrs = true;
				break;
			case 1291:
				ItemDefinition bbd4 = ItemDefinition.forID(31291);
				itemDef.cloneFrom(bbd4);
				itemDef.oldschool = true;
				itemDef.osrs = true;
				break;
			case 1307:
				ItemDefinition bbd5 = ItemDefinition.forID(31307);
				itemDef.cloneFrom(bbd5);
				itemDef.oldschool = true;
				itemDef.osrs = true;
				break;
			case 1351:
				ItemDefinition bbd6 = ItemDefinition.forID(31351);
				itemDef.cloneFrom(bbd6);
				itemDef.oldschool = true;
				itemDef.osrs = true;
				break;
			case 1422:
				ItemDefinition bbd7 = ItemDefinition.forID(31422);
				itemDef.cloneFrom(bbd7);
				itemDef.oldschool = true;
				itemDef.osrs = true;
				break;
			case 1337:
				ItemDefinition bbd8 = ItemDefinition.forID(31337);
				itemDef.cloneFrom(bbd8);
				itemDef.oldschool = true;
				itemDef.osrs = true;
				break;
			case 1375:
				ItemDefinition bbd9 = ItemDefinition.forID(31375);
				itemDef.cloneFrom(bbd9);
				itemDef.oldschool = true;
				itemDef.osrs = true;
				break;
			case 1103:
				ItemDefinition bbd10 = ItemDefinition.forID(31103);
				itemDef.cloneFrom(bbd10);
				itemDef.oldschool = true;
				itemDef.osrs = true;
				break;
			case 1075:
				ItemDefinition bbd11 = ItemDefinition.forID(31075);
				itemDef.cloneFrom(bbd11);
				itemDef.oldschool = true;
				itemDef.osrs = true;
				break;
			case 1087:
				ItemDefinition bbd12 = ItemDefinition.forID(31087);
				itemDef.cloneFrom(bbd12);
				itemDef.oldschool = true;
				itemDef.osrs = true;
				break;
			case 1117:
				ItemDefinition bbd13 = ItemDefinition.forID(31117);
				itemDef.cloneFrom(bbd13);
				itemDef.oldschool = true;
				itemDef.osrs = true;
				break;
			case 1139:
				ItemDefinition bbd14 = ItemDefinition.forID(31139);
				itemDef.cloneFrom(bbd14);
				itemDef.oldschool = true;
				itemDef.osrs = true;
				break;
			case 1155:
				ItemDefinition bbd15 = ItemDefinition.forID(31155);
				itemDef.cloneFrom(bbd15);
				itemDef.oldschool = true;
				itemDef.osrs = true;
				break;
			case 1173:
				ItemDefinition bbd16 = ItemDefinition.forID(31173);
				itemDef.cloneFrom(bbd16);
				itemDef.oldschool = true;
				itemDef.osrs = true;
				break;
			case 1189:
				ItemDefinition bbd17 = ItemDefinition.forID(31189);
				itemDef.cloneFrom(bbd17);
				itemDef.oldschool = true;
				itemDef.osrs = true;
				break;
				//
			case 1203:
				ItemDefinition ibd1 = ItemDefinition.forID(31203);
				itemDef.cloneFrom(ibd1);
				itemDef.oldschool = true;
				itemDef.osrs = true;
				break;//dag
			case 1279:
				ItemDefinition ibd2 = ItemDefinition.forID(31279);
				itemDef.cloneFrom(ibd2);
				itemDef.oldschool = true;
				itemDef.osrs = true;
				break;//sword
			case 1323:
				ItemDefinition ibd3 = ItemDefinition.forID(31323);
				itemDef.cloneFrom(ibd3);
				itemDef.oldschool = true;
				itemDef.osrs = true;
				break;//scim
			case 1293:
				ItemDefinition ibd4 = ItemDefinition.forID(31293);
				itemDef.cloneFrom(ibd4);
				itemDef.oldschool = true;
				itemDef.osrs = true;
				break;//long
			case 1309:
				ItemDefinition ibd5 = ItemDefinition.forID(31309);
				itemDef.cloneFrom(ibd5);
				itemDef.oldschool = true;
				itemDef.osrs = true;
				break;//2h
			case 1349:
				ItemDefinition ibd6 = ItemDefinition.forID(31349);
				itemDef.cloneFrom(ibd6);
				itemDef.oldschool = true;
				itemDef.osrs = true;
				break;//axe
		
			case 1420:
				ItemDefinition ibd7 = ItemDefinition.forID(31420);
				itemDef.cloneFrom(ibd7);
				itemDef.oldschool = true;
				itemDef.osrs = true;
				break;//mace
			case 1335:
				ItemDefinition ibd8 = ItemDefinition.forID(31335);
				itemDef.cloneFrom(ibd8);
				itemDef.oldschool = true;
				itemDef.osrs = true;
				break;//ham
			case 1363:
				ItemDefinition ibd9 = ItemDefinition.forID(31363);
				itemDef.cloneFrom(ibd9);
				itemDef.oldschool = true;
				itemDef.osrs = true;
				break;//baxe
			case 1101:
				ItemDefinition ibd10 = ItemDefinition.forID(31101);
				itemDef.cloneFrom(ibd10);
				itemDef.oldschool = true;
				itemDef.osrs = true;
				break;//chain
			case 1067:
				ItemDefinition ibd11 = ItemDefinition.forID(31067);
				itemDef.cloneFrom(ibd11);
				itemDef.oldschool = true;
				itemDef.osrs = true;
				break;//legs
			case 1081:
				ItemDefinition ibd12 = ItemDefinition.forID(31081);
				itemDef.cloneFrom(ibd12);
				itemDef.oldschool = true;
				itemDef.osrs = true;
				break;//skirt
			case 1115:
				ItemDefinition ibd13 = ItemDefinition.forID(31115);
				itemDef.cloneFrom(ibd13);
				itemDef.oldschool = true;
				itemDef.osrs = true;
				break;//body
			case 1137:
				ItemDefinition ibd14 = ItemDefinition.forID(31137);
				itemDef.cloneFrom(ibd14);
				itemDef.oldschool = true;
				itemDef.osrs = true;
				break;//helm
			case 1153:
				ItemDefinition ibd15 = ItemDefinition.forID(31153);
				itemDef.cloneFrom(ibd15);
				itemDef.oldschool = true;
				itemDef.osrs = true;
				break;//full
			case 1175:
				ItemDefinition ibd16 = ItemDefinition.forID(31175);
				itemDef.cloneFrom(ibd16);
				itemDef.oldschool = true;
				itemDef.osrs = true;
				break;//sq s
			case 1191:
				ItemDefinition ibd17 = ItemDefinition.forID(31191);
				itemDef.cloneFrom(ibd17);
				itemDef.oldschool = true;
				itemDef.osrs = true;
				break;//kite
				//
				
				
			case 1207:
				ItemDefinition sbd1 = ItemDefinition.forID(31207);
				itemDef.cloneFrom(sbd1);
				itemDef.oldschool = true;
				itemDef.osrs = true;
				break;//dag
			case 1281:
				ItemDefinition sbd2 = ItemDefinition.forID(31281);
				itemDef.cloneFrom(sbd2);
				itemDef.oldschool = true;
				itemDef.osrs = true;
				break;//sword
			case 1325:
				ItemDefinition sbd3 = ItemDefinition.forID(31325);
				itemDef.cloneFrom(sbd3);
				itemDef.oldschool = true;
				itemDef.osrs = true;
				break;//scim
			case 1295:
				ItemDefinition sbd4 = ItemDefinition.forID(31295);
				itemDef.cloneFrom(sbd4);
				itemDef.oldschool = true;
				itemDef.osrs = true;
				break;//long
			case 1311:
				ItemDefinition sbd5 = ItemDefinition.forID(31311);
				itemDef.cloneFrom(sbd5);
				itemDef.oldschool = true;
				itemDef.osrs = true;
				break;//2h
			case 1353:
				ItemDefinition sbd6 = ItemDefinition.forID(31353);
				itemDef.cloneFrom(sbd6);
				itemDef.oldschool = true;
				itemDef.osrs = true;
				break;//axe
			case 1424:
				ItemDefinition sbd7 = ItemDefinition.forID(31424);
				itemDef.cloneFrom(sbd7);
				itemDef.oldschool = true;
				itemDef.osrs = true;
				break;//mace
			case 1339:
				ItemDefinition sbd8 = ItemDefinition.forID(31339);
				itemDef.cloneFrom(sbd8);
				itemDef.oldschool = true;
				itemDef.osrs = true;
				break;//ham
			case 1365:
				ItemDefinition sbd9 = ItemDefinition.forID(31365);
				itemDef.cloneFrom(sbd9);
				itemDef.oldschool = true;
				itemDef.osrs = true;
				break;//baxe
			case 1105:
				ItemDefinition sbd10 = ItemDefinition.forID(31105);
				itemDef.cloneFrom(sbd10);
				itemDef.oldschool = true;
				itemDef.osrs = true;
				break;//chain
			case 1069:
				ItemDefinition sbd11 = ItemDefinition.forID(31069);
				itemDef.cloneFrom(sbd11);
				itemDef.oldschool = true;
				itemDef.osrs = true;
				break;//legs
			case 1083:
				ItemDefinition sbd12 = ItemDefinition.forID(31083);
				itemDef.cloneFrom(sbd12);
				itemDef.oldschool = true;
				itemDef.osrs = true;
				break;//skirt
			case 1119:
				ItemDefinition sbd13 = ItemDefinition.forID(31119);
				itemDef.cloneFrom(sbd13);
				itemDef.oldschool = true;
				itemDef.osrs = true;
				break;//body
			case 1141:
				ItemDefinition sbd14 = ItemDefinition.forID(31141);
				itemDef.cloneFrom(sbd14);
				itemDef.oldschool = true;
				itemDef.osrs = true;
				break;//helm
			case 1157:
				ItemDefinition sbd15 = ItemDefinition.forID(31157);
				itemDef.cloneFrom(sbd15);
				itemDef.oldschool = true;
				itemDef.osrs = true;
				break;//full
			case 1177:
				ItemDefinition sbd16 = ItemDefinition.forID(31177);
				itemDef.cloneFrom(sbd16);
				itemDef.oldschool = true;
				itemDef.osrs = true;
				break;//sq s
			case 1193:
				ItemDefinition sbd17 = ItemDefinition.forID(31193);
				itemDef.cloneFrom(sbd17);
				itemDef.oldschool = true;
				itemDef.osrs = true;
				break;//kite
				
				//
				//
			case 1209:
				ItemDefinition mbd1 = ItemDefinition.forID(31209);
				itemDef.cloneFrom(mbd1);
				itemDef.oldschool = true;
				itemDef.osrs = true;
				break;//dag
			case 1285:
				ItemDefinition mbd2 = ItemDefinition.forID(31285);
				itemDef.cloneFrom(mbd2);
				itemDef.oldschool = true;
				itemDef.osrs = true;
				break;//sword
			case 1329:
				ItemDefinition mbd3 = ItemDefinition.forID(31329);
				itemDef.cloneFrom(mbd3);
				itemDef.oldschool = true;
				itemDef.osrs = true;
				break;//scim
			case 1299:
				ItemDefinition mbd4 = ItemDefinition.forID(31299);
				itemDef.cloneFrom(mbd4);
				itemDef.oldschool = true;
				itemDef.osrs = true;
				break;//long
			case 1315:
				ItemDefinition mbd5 = ItemDefinition.forID(31315);
				itemDef.cloneFrom(mbd5);
				itemDef.oldschool = true;
				itemDef.osrs = true;
				break;//2h
			case 1355:
				ItemDefinition mbd6 = ItemDefinition.forID(31355);
				itemDef.cloneFrom(mbd6);
				itemDef.oldschool = true;
				itemDef.osrs = true;
				break;//axe
			case 1428:
				ItemDefinition mbd7 = ItemDefinition.forID(31428);
				itemDef.cloneFrom(mbd7);
				itemDef.oldschool = true;
				itemDef.osrs = true;
				break;//mace
			case 1343:
				ItemDefinition mbd8 = ItemDefinition.forID(31343);
				itemDef.cloneFrom(mbd8);
				itemDef.oldschool = true;
				itemDef.osrs = true;
				break;//ham
			case 1369:
				ItemDefinition mbd9 = ItemDefinition.forID(31369);
				itemDef.cloneFrom(mbd9);
				itemDef.oldschool = true;
				itemDef.osrs = true;
				break;//baxe
			case 1109:
				ItemDefinition mbd10 = ItemDefinition.forID(31109);
				itemDef.cloneFrom(mbd10);
				itemDef.oldschool = true;
				itemDef.osrs = true;
				break;//chain
			case 1071:
				ItemDefinition mbd11 = ItemDefinition.forID(31071);
				itemDef.cloneFrom(mbd11);
				itemDef.oldschool = true;
				itemDef.osrs = true;
				break;//legs
			case 1085:
				ItemDefinition mbd12 = ItemDefinition.forID(31085);
				itemDef.cloneFrom(mbd12);
				itemDef.oldschool = true;
				itemDef.osrs = true;
				break;//skirt
			case 1121:
				ItemDefinition mbd13 = ItemDefinition.forID(31121);
				itemDef.cloneFrom(mbd13);
				itemDef.oldschool = true;
				itemDef.osrs = true;
				break;//body
			case 1143:
				ItemDefinition mbd14 = ItemDefinition.forID(31143);
				itemDef.cloneFrom(mbd14);
				itemDef.oldschool = true;
				itemDef.osrs = true;
				break;//helm
			case 1159:
				ItemDefinition mbd15 = ItemDefinition.forID(31159);
				itemDef.cloneFrom(mbd15);
				itemDef.oldschool = true;
				itemDef.osrs = true;
				break;//full
			case 1181:
				ItemDefinition mbd16 = ItemDefinition.forID(31181);
				itemDef.cloneFrom(mbd16);
				itemDef.oldschool = true;
				itemDef.osrs = true;
				break;//sq s
			case 1197:
				ItemDefinition mbd17 = ItemDefinition.forID(31197);
				itemDef.cloneFrom(mbd17);
				itemDef.oldschool = true;
				itemDef.osrs = true;
				break;//kite
			
		//
				
				
		
			case 1211:
				ItemDefinition abd1 = ItemDefinition.forID(31211);
				itemDef.cloneFrom(abd1);
				itemDef.oldschool = true;
				itemDef.osrs = true;
				break;//dag
			case 1287:
				ItemDefinition abd2 = ItemDefinition.forID(31287);
				itemDef.cloneFrom(abd2);
				itemDef.oldschool = true;
				itemDef.osrs = true;
				break;//sword
			case 1331:
				ItemDefinition abd3 = ItemDefinition.forID(31331);
				itemDef.cloneFrom(abd3);
				itemDef.oldschool = true;
				itemDef.osrs = true;
				break;//scim
			case 1301:
				ItemDefinition abd4 = ItemDefinition.forID(31301);
				itemDef.cloneFrom(abd4);
				itemDef.oldschool = true;
				itemDef.osrs = true;
				break;//long
			case 1317:
				ItemDefinition abd5 = ItemDefinition.forID(31317);
				itemDef.cloneFrom(abd5);
				itemDef.oldschool = true;
				itemDef.osrs = true;
				break;//2h
			case 1357:
				ItemDefinition abd6 = ItemDefinition.forID(31357);
				itemDef.cloneFrom(abd6);
				itemDef.oldschool = true;
				itemDef.osrs = true;
				break;//axe
			case 1430:
				ItemDefinition abd7 = ItemDefinition.forID(31430);
				itemDef.cloneFrom(abd7);
				itemDef.oldschool = true;
				itemDef.osrs = true;
				break;//mace
			case 1345:
				ItemDefinition abd8 = ItemDefinition.forID(31345);
				itemDef.cloneFrom(abd8);
				itemDef.oldschool = true;
				itemDef.osrs = true;
				break;//ham
			case 1371:
				ItemDefinition abd9 = ItemDefinition.forID(31371);
				itemDef.cloneFrom(abd9);
				itemDef.oldschool = true;
				itemDef.osrs = true;
				break;//baxe
			case 1111:
				ItemDefinition abd10 = ItemDefinition.forID(31111);
				itemDef.cloneFrom(abd10);
				itemDef.oldschool = true;
				itemDef.osrs = true;
				break;//chain
			case 1073:
				ItemDefinition abd11 = ItemDefinition.forID(31073);
				itemDef.cloneFrom(abd11);
				itemDef.oldschool = true;
				itemDef.osrs = true;
				break;//legs
			case 1091:
				ItemDefinition abd12 = ItemDefinition.forID(31091);
				itemDef.cloneFrom(abd12);
				itemDef.oldschool = true;
				itemDef.osrs = true;
				break;//skirt
			case 1123:
				ItemDefinition abd13 = ItemDefinition.forID(31123);
				itemDef.cloneFrom(abd13);
				itemDef.oldschool = true;
				itemDef.osrs = true;
				break;//body
			case 1145:
				ItemDefinition abd14 = ItemDefinition.forID(31145);
				itemDef.cloneFrom(abd14);
				itemDef.oldschool = true;
				itemDef.osrs = true;
				break;//helm
			case 1161:
				ItemDefinition abd15 = ItemDefinition.forID(31161);
				itemDef.cloneFrom(abd15);
				itemDef.oldschool = true;
				itemDef.osrs = true;
				break;//full
			case 1183:
				ItemDefinition abd16 = ItemDefinition.forID(31183);
				itemDef.cloneFrom(abd16);
				itemDef.oldschool = true;
				itemDef.osrs = true;
				break;//sq s
			case 1199:
				ItemDefinition abd17 = ItemDefinition.forID(31199);
				itemDef.cloneFrom(abd17);
				itemDef.oldschool = true;
				itemDef.osrs = true;
				break;//kite
			//
			case 1213:
				ItemDefinition rbd1 = ItemDefinition.forID(31213);
				itemDef.cloneFrom(rbd1);
				itemDef.oldschool = true;
				itemDef.osrs = true;
				break;//dag
			case 1289:
				ItemDefinition rbd2 = ItemDefinition.forID(31289);
				itemDef.cloneFrom(rbd2);
				itemDef.oldschool = true;
				itemDef.osrs = true;
				break;//sword
			case 1333:
				ItemDefinition rbd3 = ItemDefinition.forID(31333);
				itemDef.cloneFrom(rbd3);
				itemDef.oldschool = true;
				itemDef.osrs = true;
				break;//scim
			case 1303:
				ItemDefinition rbd4 = ItemDefinition.forID(31303);
				itemDef.cloneFrom(rbd4);
				itemDef.oldschool = true;
				itemDef.osrs = true;
				break;//long
			case 1319:
				ItemDefinition rbd5 = ItemDefinition.forID(31319);
				itemDef.cloneFrom(rbd5);
				itemDef.oldschool = true;
				itemDef.osrs = true;
				break;//2h
			case 1359:
				ItemDefinition rbd6 = ItemDefinition.forID(31359);
				itemDef.cloneFrom(rbd6);
				itemDef.oldschool = true;
				itemDef.osrs = true;
				break;//axe
			case 1432:
				ItemDefinition rbd7 = ItemDefinition.forID(31432);
				itemDef.cloneFrom(rbd7);
				itemDef.oldschool = true;
				itemDef.osrs = true;
				break;//mace
			case 1347:
				ItemDefinition rbd8 = ItemDefinition.forID(31347);
				itemDef.cloneFrom(rbd8);
				itemDef.oldschool = true;
				itemDef.osrs = true;
				break;//ham
			case 1373:
				ItemDefinition rbd9 = ItemDefinition.forID(31373);
				itemDef.cloneFrom(rbd9);
				itemDef.oldschool = true;
				itemDef.osrs = true;
				break;//baxe
			case 1113:
				ItemDefinition rbd10 = ItemDefinition.forID(31113);
				itemDef.cloneFrom(rbd10);
				itemDef.oldschool = true;
				itemDef.osrs = true;
				break;//chain
			case 1079:
				ItemDefinition rbd11 = ItemDefinition.forID(31079);
				itemDef.cloneFrom(rbd11);
				itemDef.oldschool = true;
				itemDef.osrs = true;
				break;//legs
			case 1093:
				ItemDefinition rbd12 = ItemDefinition.forID(31093);
				itemDef.cloneFrom(rbd12);
				itemDef.oldschool = true;
				itemDef.osrs = true;
				break;//skirt
			case 1127:
				ItemDefinition rbd13 = ItemDefinition.forID(31127);
				itemDef.cloneFrom(rbd13);
				itemDef.oldschool = true;
				itemDef.osrs = true;
				break;//body
			case 1147:
				ItemDefinition rbd14 = ItemDefinition.forID(31147);
				itemDef.cloneFrom(rbd14);
				itemDef.oldschool = true;
				itemDef.osrs = true;
				break;//helm
			case 1163:
				ItemDefinition rbd15 = ItemDefinition.forID(31163);
				itemDef.cloneFrom(rbd15);
				itemDef.oldschool = true;
				itemDef.osrs = true;
				break;//full
			case 1185:
				ItemDefinition rbd16 = ItemDefinition.forID(31185);
				itemDef.cloneFrom(rbd16);
				itemDef.oldschool = true;
				itemDef.osrs = true;
				break;//sq s
			case 1201:
				ItemDefinition rbd17 = ItemDefinition.forID(31201);
				itemDef.cloneFrom(rbd17);
				itemDef.oldschool = true;
				itemDef.osrs = true;
				break;//kite
			case 1215:
				ItemDefinition dbd1 = ItemDefinition.forID(31215);
				itemDef.cloneFrom(dbd1);
				itemDef.oldschool = true;
				itemDef.osrs = true;
				break;//ddag
			case 1305:
				ItemDefinition dbd2 = ItemDefinition.forID(31305);
				itemDef.cloneFrom(dbd2);
				itemDef.oldschool = true;
				itemDef.osrs = true;
				break;//dlong
			case 1249:
				ItemDefinition dbd3 = ItemDefinition.forID(31249);
				itemDef.cloneFrom(dbd3);
				itemDef.oldschool = true;
				itemDef.osrs = true;
				break;//dspear
			case 1377:
				ItemDefinition dbd4 = ItemDefinition.forID(31377);
				itemDef.cloneFrom(dbd4);
				itemDef.oldschool = true;
				itemDef.osrs = true;
				break;//dbaxe
			case 3140:
				ItemDefinition dbd5 = ItemDefinition.forID(33140);
				itemDef.cloneFrom(dbd5);
				itemDef.oldschool = true;
				itemDef.osrs = true;
				break;//chain
			case 1434:
				ItemDefinition dbd6 = ItemDefinition.forID(31434);
				itemDef.cloneFrom(dbd6);
				itemDef.oldschool = true;
				itemDef.osrs = true;
				break;//mace
			case 1187:
				ItemDefinition dbd7 = ItemDefinition.forID(31187);
				itemDef.cloneFrom(dbd7);
				itemDef.oldschool = true;
				itemDef.osrs = true;
				break;//sq
			case 4087:
				ItemDefinition dbd8 = ItemDefinition.forID(34087);
				itemDef.cloneFrom(dbd8);
				itemDef.oldschool = true;
				itemDef.osrs = true;
				break;//legs
			case 4585:
				ItemDefinition dbd9 = ItemDefinition.forID(34585);
				itemDef.cloneFrom(dbd9);
				itemDef.oldschool = true;
				itemDef.osrs = true;
				break;//skirt
			
			case 7462:
				ItemDefinition barrowglove = ItemDefinition.forID(37462);
				itemDef.cloneFrom(barrowglove);
				itemDef.oldschool = true;
				itemDef.osrs = true;
				break;//scim
			case 6809:
				ItemDefinition granitelegs = ItemDefinition.forID(36809);
				itemDef.cloneFrom(granitelegs);
				itemDef.oldschool = true;
				itemDef.osrs = true;
				break;//scim
			   case 3256:
				   ItemDefinition dscim = ItemDefinition.forID(34587);
					itemDef.cloneFrom(dscim);
					itemDef.oldschool = true;
					itemDef.osrs = true;
					   itemDef.name = "Crystal dragon scimitar";
						itemDef.rdc2= 231455;
						itemDef.itemActions = new String[5];
						itemDef.itemActions[1] = "Wield";
					   break;
			   case 3258:
				   ItemDefinition dscim1 = ItemDefinition.forID(41840);
					itemDef.cloneFrom(dscim1);
					itemDef.oldschool = true;
					itemDef.osrs = true;
					   itemDef.name = "Crystal dragon boots";
						itemDef.rdc2= 231455;
						itemDef.itemActions = new String[5];
						itemDef.itemActions[1] = "Wear";
					   break;
			   case 3254:
				   ItemDefinition crystaldragon = ItemDefinition.forID(42417);
					itemDef.cloneFrom(crystaldragon);
					itemDef.oldschool = true;
					itemDef.osrs = true;
					   itemDef.name = "Crystal dragon full helm";
						itemDef.rdc2= 284721;
						itemDef.itemActions = new String[5];
						itemDef.itemActions[1] = "Wear";
					   break;
			   case 3252:
				   ItemDefinition crystaldragon1 = ItemDefinition.forID(42414);
					itemDef.cloneFrom(crystaldragon1);
					itemDef.oldschool = true;
					itemDef.osrs = true;
					   itemDef.name = "Crystal dragon chainbody";
						itemDef.rdc2= 284721;//231455
						itemDef.itemActions = new String[5];
						itemDef.itemActions[1] = "Wear";
					   break;
					   
			   case 6920:
				   ItemDefinition infinityboots = ItemDefinition.forID(36920);
					itemDef.cloneFrom(infinityboots);
					itemDef.oldschool = true;
					itemDef.osrs = true;
					break;
			   case 6922:
				   ItemDefinition infinityboots1 = ItemDefinition.forID(36922);
					itemDef.cloneFrom(infinityboots1);
					itemDef.oldschool = true;
					itemDef.osrs = true;
					break;
			   case 3250:
				   ItemDefinition crystaldragon11 = ItemDefinition.forID(42415);
					itemDef.cloneFrom(crystaldragon11);
					itemDef.oldschool = true;
					itemDef.osrs = true;
					   itemDef.name = "Crystal dragon platelegs";
						itemDef.rdc2= 284721;
						itemDef.itemActions = new String[5];
						itemDef.itemActions[1] = "Wear";
					   break;
					   
			   case 3260:
				   ItemDefinition dscim11 = ItemDefinition.forID(31215);
					itemDef.cloneFrom(dscim11);
					itemDef.oldschool = true;
					itemDef.osrs = true;
					   itemDef.name = "Crystal dragon dagger";
						itemDef.rdc2= 231455;
						itemDef.itemActions = new String[5];
						itemDef.itemActions[1] = "Wield";
					   break;
			case 11732:
				ItemDefinition dbd11 = ItemDefinition.forID(41840);
				itemDef.cloneFrom(dbd11);
				itemDef.oldschool = true;
				itemDef.osrs = true;
				break;//dboot
			case 1149:
				ItemDefinition dbd12 = ItemDefinition.forID(31149);
				itemDef.cloneFrom(dbd12);
				itemDef.oldschool = true;
				itemDef.osrs = true;
				break;//med
			case 1131:
				ItemDefinition rl1 = ItemDefinition.forID(31131);
				itemDef.cloneFrom(rl1);
				itemDef.oldschool = true;
				itemDef.osrs = true;
				break;//hardl
			case 1133:
				ItemDefinition rl2 = ItemDefinition.forID(31133);
				itemDef.cloneFrom(rl2);
				itemDef.oldschool = true;
				itemDef.osrs = true;
				break;//
			case 1065:
				ItemDefinition rl3 = ItemDefinition.forID(31065);
				itemDef.cloneFrom(rl3);
				itemDef.oldschool = true;
				itemDef.osrs = true;
				break;//
			case 1099:
				ItemDefinition rl4 = ItemDefinition.forID(31099);
				itemDef.cloneFrom(rl4);
				itemDef.oldschool = true;
				itemDef.osrs = true;
				break;//
			case 1135:
				ItemDefinition rl5 = ItemDefinition.forID(31135);
				itemDef.cloneFrom(rl5);
				itemDef.oldschool = true;
				itemDef.osrs = true;
				break;//
			case 2487:
				ItemDefinition rl6 = ItemDefinition.forID(32487);
				itemDef.cloneFrom(rl6);
				itemDef.oldschool = true;
				itemDef.osrs = true;
				break;//
			case 2493:
				ItemDefinition rl7 = ItemDefinition.forID(32493);
				itemDef.cloneFrom(rl7);
				itemDef.oldschool = true;
				itemDef.osrs = true;
				break;//
			case 2499:
				ItemDefinition rl8 = ItemDefinition.forID(32499);
				itemDef.cloneFrom(rl8);
				itemDef.oldschool = true;
				itemDef.osrs = true;
				break;//
			case 2489:
				ItemDefinition rl9 = ItemDefinition.forID(32489);
				itemDef.cloneFrom(rl9);
				itemDef.oldschool = true;
				itemDef.osrs = true;
				break;//
			case 2495:
				ItemDefinition ra1 = ItemDefinition.forID(32495);
				itemDef.cloneFrom(ra1);
				itemDef.oldschool = true;
				itemDef.osrs = true;
				break;//
			case 2501:
				ItemDefinition ra2 = ItemDefinition.forID(32501);
				itemDef.cloneFrom(ra2);
				itemDef.oldschool = true;
				itemDef.osrs = true;
				break;//
			case 2491:
				ItemDefinition ra3 = ItemDefinition.forID(32491);
				itemDef.cloneFrom(ra3);
				itemDef.oldschool = true;
				itemDef.osrs = true;
				break;//
			case 2497:
				ItemDefinition ra4 = ItemDefinition.forID(32497);
				itemDef.cloneFrom(ra4);
				itemDef.oldschool = true;
				itemDef.osrs = true;
				break;//
			case 2503:
				ItemDefinition ra5 = ItemDefinition.forID(32503);
				itemDef.cloneFrom(ra5);
				itemDef.oldschool = true;
				itemDef.osrs = true;
				break;//
			
			case 3749:
				ItemDefinition ra6 = ItemDefinition.forID(33749);
				itemDef.cloneFrom(ra6);
				itemDef.oldschool = true;
				itemDef.osrs = true;
				break;//
			case 11818:
				ItemDefinition set1 = ItemDefinition.forID(42972);
				itemDef.cloneFrom(set1);
				itemDef.oldschool = true;
				itemDef.osrs = true;
				itemDef.itemActions = new String[5];
				itemDef.itemActions[0] = "Open";
				break;//
			case 11838:
				ItemDefinition set2 = ItemDefinition.forID(43024);
				itemDef.cloneFrom(set2);
				itemDef.oldschool = true;
				itemDef.osrs = true;
				itemDef.itemActions = new String[5];
				itemDef.itemActions[0] = "Open";
				break;//
				
			case 6326:
				ItemDefinition ra7 = ItemDefinition.forID(36326);
				itemDef.cloneFrom(ra7);
				itemDef.oldschool = true;
				itemDef.osrs = true;
				break;//
			case 3571:
				ItemDefinition set3 = ItemDefinition.forID(33571);
				itemDef.cloneFrom(set3);
				itemDef.oldschool = true;
				itemDef.osrs = true;
				break;//
			case 6568:
				ItemDefinition set5 = ItemDefinition.forID(36568);
				itemDef.cloneFrom(set5);
				itemDef.oldschool = true;
				itemDef.osrs = true;
				break;
			case 11283:
				ItemDefinition dfs = ItemDefinition.forID(41283);
				itemDef.cloneFrom(dfs);
				itemDef.oldschool = true;
				itemDef.osrs = true;
				break;
				case 13263:
				ItemDefinition set51 = ItemDefinition.forID(41864);
				itemDef.cloneFrom(set51);
				itemDef.oldschool = true;
				itemDef.osrs = true;
				break;//
				case 10551:
					ItemDefinition set52 = ItemDefinition.forID(40551);
					itemDef.cloneFrom(set52);
					itemDef.oldschool = true;
					itemDef.osrs = true;
					break;//
				case 2572:
					ItemDefinition set53 = ItemDefinition.forID(41980);
					itemDef.cloneFrom(set53);
					itemDef.oldschool = true;
					itemDef.osrs = true;
					break;//
			case 6129:
				ItemDefinition set4 = ItemDefinition.forID(36129);
				itemDef.cloneFrom(set4);
				itemDef.oldschool = true;
				itemDef.osrs = true;
				break;//
			case 6130:
				ItemDefinition set6 = ItemDefinition.forID(36130);
				itemDef.cloneFrom(set6);
				itemDef.oldschool = true;
				itemDef.osrs = true;
				break;//
			
			case 10828:
				ItemDefinition set13 = ItemDefinition.forID(40828);
				itemDef.cloneFrom(set13);
				itemDef.oldschool = true;
				itemDef.osrs = true;
				break;//
			case 2366:
				ItemDefinition shield1 = ItemDefinition.forID(32366);
				itemDef.cloneFrom(shield1);
				itemDef.oldschool = true;
				itemDef.osrs = true;
				break;//
			case 2368:
				ItemDefinition shield2 = ItemDefinition.forID(32368);
				itemDef.cloneFrom(shield2);
				itemDef.oldschool = true;
				itemDef.osrs = true;
				break;//
			case 3105:
				ItemDefinition set310 = ItemDefinition.forID(33105);
				itemDef.cloneFrom(set310);
				itemDef.oldschool = true;
				itemDef.osrs = true;
				break;//
			case 4131:
				ItemDefinition set7 = ItemDefinition.forID(34131);
				itemDef.cloneFrom(set7);
				itemDef.oldschool = true;
				itemDef.osrs = true;
				break;//
			case 1129:
				ItemDefinition w113 = ItemDefinition.forID(31129);
				itemDef.cloneFrom(w113);
				itemDef.oldschool = true;
				itemDef.osrs = true;
				break;//
			case 6328:
				ItemDefinition ra8 = ItemDefinition.forID(36328);
				itemDef.cloneFrom(ra8);
				itemDef.oldschool = true;
				itemDef.osrs = true;
				break;//
			case 577:
				ItemDefinition w1 = ItemDefinition.forID(30577);
				itemDef.cloneFrom(w1);
				itemDef.oldschool = true;
				itemDef.osrs = true;
				break;//
			case 1011:
				ItemDefinition w2 = ItemDefinition.forID(31011);
				itemDef.cloneFrom(w2);
				itemDef.oldschool = true;
				itemDef.osrs = true;
				break;//
			case 579:
				ItemDefinition w3 = ItemDefinition.forID(30579);
				itemDef.cloneFrom(w3);
				itemDef.oldschool = true;
				itemDef.osrs = true;
				break;//
			case 6109:
				ItemDefinition w4 = ItemDefinition.forID(36109);
				itemDef.cloneFrom(w4);
				itemDef.oldschool = true;
				itemDef.osrs = true;
				break;//
			case 6107:
				ItemDefinition w5 = ItemDefinition.forID(36107);
				itemDef.cloneFrom(w5);
				itemDef.oldschool = true;
				itemDef.osrs = true;
				break;//
			case 6108:
				ItemDefinition w6 = ItemDefinition.forID(36108);
				itemDef.cloneFrom(w6);
				itemDef.oldschool = true;
				itemDef.osrs = true;
				break;//
				
			case 4724:
				ItemDefinition barr1 = ItemDefinition.forID(34724);
				itemDef.cloneFrom(barr1);
				itemDef.oldschool = true;
				itemDef.osrs = true;
				break;//
			case 4726:
				ItemDefinition barr2 = ItemDefinition.forID(34726);
				itemDef.cloneFrom(barr2);
				itemDef.oldschool = true;
				itemDef.osrs = true;
				break;//
			case 4728:
				ItemDefinition barr3 = ItemDefinition.forID(34728);
				itemDef.cloneFrom(barr3);
				itemDef.oldschool = true;
				itemDef.osrs = true;
				break;//
			case 51037:
				itemDef.name = "Unlimited prayer scroll";
				ItemDefinition unl = ItemDefinition.forID(51079);
				itemDef.cloneFrom(unl);
				itemDef.oldschool = true;
				itemDef.osrs = true;
				itemDef.rdc2 = 885242;//885242	//765345//5858141
				break;
			case 30615:
				//itemDef.rdc2= 86168;
				itemDef.name = "Infinity prayer crystal";
				itemDef.itemActions = new String[] {"Read", null, null, null, "Drop"};
				itemDef.spriteRoll = 300;
				break;
			case 30613:
				ItemDefinition curse2 = ItemDefinition.forID(30615);
				itemDef.cloneFrom(curse2);
				itemDef.name = "Infinity prayer crystal (c)";
				itemDef.itemActions = new String[] {"Read", null, null, null, "Drop"};
				itemDef.rdc2= 2591241;
				itemDef.spriteRoll = 300;
				break;
			case 51036:
				itemDef.name = "Curse prayer scroll";
				ItemDefinition curse = ItemDefinition.forID(51079);
				itemDef.cloneFrom(curse);
				itemDef.modelId = 70508;
				itemDef.oldschool = false;
				itemDef.osrs = false;
				itemDef.rdc2 = 1531;//1000500	//3110515//8811451 black
				break;//
			case 20095:
				itemDef.name = "Unlock Raids portal";
				ItemDefinition raid = ItemDefinition.forID(34067);
				itemDef.cloneFrom(raid);
				itemDef.oldschool = true;
				itemDef.osrs = true;
				itemDef.itemActions = new String[] {"Read", null, null, null, "Drop"};
				itemDef.rdc2 = 2845;//1000500	//3110515//8811451 black
				break;//
			case 4730:
				ItemDefinition barr4 = ItemDefinition.forID(34730);
				itemDef.cloneFrom(barr4);
				itemDef.oldschool = true;
				itemDef.osrs = true;
				break;//
			case 4732:
				ItemDefinition barr5 = ItemDefinition.forID(34732);
				itemDef.cloneFrom(barr5);
				itemDef.oldschool = true;
				itemDef.osrs = true;
				break;//
			case 4734:
				ItemDefinition barr6 = ItemDefinition.forID(34734);
				itemDef.cloneFrom(barr6);
				itemDef.oldschool = true;
				itemDef.osrs = true;
				break;//
			case 4736:
				ItemDefinition barr7 = ItemDefinition.forID(34736);
				itemDef.cloneFrom(barr7);
				itemDef.oldschool = true;
				itemDef.osrs = true;
				break;//
			case 4738:
				ItemDefinition barr8 = ItemDefinition.forID(34738);
				itemDef.cloneFrom(barr8);
				itemDef.oldschool = true;
				itemDef.osrs = true;
				break;//
			case 4720:
				ItemDefinition barr9 = ItemDefinition.forID(34720);
				itemDef.cloneFrom(barr9);
				itemDef.oldschool = true;
				itemDef.osrs = true;
				break;//
			case 4716:
				ItemDefinition barr10 = ItemDefinition.forID(34716);
				itemDef.cloneFrom(barr10);
				itemDef.oldschool = true;
				itemDef.osrs = true;
				break;//
			case 4718:
				ItemDefinition barr11 = ItemDefinition.forID(34718);
				itemDef.cloneFrom(barr11);
				itemDef.oldschool = true;
				itemDef.osrs = true;
				break;//
			case 4722:
				ItemDefinition barr12 = ItemDefinition.forID(34722);
				itemDef.cloneFrom(barr12);
				itemDef.oldschool = true;
				itemDef.osrs = true;
				break;//
			case 4745:
				ItemDefinition barr13 = ItemDefinition.forID(34745);
				itemDef.cloneFrom(barr13);
				itemDef.oldschool = true;
				itemDef.osrs = true;
				break;//
			case 4747:
				ItemDefinition barr14 = ItemDefinition.forID(34747);
				itemDef.cloneFrom(barr14);
				itemDef.oldschool = true;
				itemDef.osrs = true;
				break;//
			case 4749:
				ItemDefinition barr15 = ItemDefinition.forID(34749);
				itemDef.cloneFrom(barr15);
				itemDef.oldschool = true;
				itemDef.osrs = true;
				break;//
			case 4751:
				ItemDefinition barr16 = ItemDefinition.forID(34751);
				itemDef.cloneFrom(barr16);
				itemDef.oldschool = true;
				itemDef.osrs = true;
				break;//
			case 4708:
				ItemDefinition barr17 = ItemDefinition.forID(34708);
				itemDef.cloneFrom(barr17);
				itemDef.oldschool = true;
				itemDef.osrs = true;
				break;//
			case 4710:
				ItemDefinition barr18 = ItemDefinition.forID(34710);
				itemDef.cloneFrom(barr18);
				itemDef.oldschool = true;
				itemDef.osrs = true;
				break;//
			case 4712:
				ItemDefinition barr19 = ItemDefinition.forID(34712);
				itemDef.cloneFrom(barr19);
				itemDef.oldschool = true;
				itemDef.osrs = true;
				break;//
			case 4714:
				ItemDefinition barr20 = ItemDefinition.forID(34714);
				itemDef.cloneFrom(barr20);
				itemDef.oldschool = true;
				itemDef.osrs = true;
				break;//
			case 4753:
				ItemDefinition barr21 = ItemDefinition.forID(34753);
				itemDef.cloneFrom(barr21);
				itemDef.oldschool = true;
				itemDef.osrs = true;
				break;//
			case 4755:
				ItemDefinition barr22 = ItemDefinition.forID(34755);
				itemDef.cloneFrom(barr22);
				itemDef.oldschool = true;
				itemDef.osrs = true;
				break;//
			case 4757:
				ItemDefinition barr23 = ItemDefinition.forID(34757);
				itemDef.cloneFrom(barr23);
				itemDef.oldschool = true;
				itemDef.osrs = true;
				break;//
			case 4759:
				ItemDefinition barr24 = ItemDefinition.forID(34759);
				itemDef.cloneFrom(barr24);
				itemDef.oldschool = true;
				itemDef.osrs = true;
				break;//
			case 20051:
				ItemDefinition don_aura = ItemDefinition.forID(4716);
				itemDef.cloneFrom(don_aura);
				itemDef.modelId = 43111;
				itemDef.primaryMaleModel = 43111;
				itemDef.primaryFemaleModel = 43111;
				itemDef.spriteScale = 3000;
				itemDef.spritePitch = 250;
				itemDef.spriteRoll = 100;
				itemDef.osrs = false;
				itemDef.oldschool = false;
				itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
				break;
			case 421://20106
				itemDef.name = "Wealth amulet";
				itemDef.modelId = 10140;
				itemDef.primaryMaleModel = 10141;
				itemDef.primaryFemaleModel = 10142;
				itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
				itemDef.spriteTranslateX = 3;
				itemDef.spriteTranslateY = 3;
				itemDef.spritePitch = 417;
				itemDef.spriteRoll = 128;
				itemDef.spriteScale = 1118;
				itemDef.oldschool = true;
				itemDef.osrs = true;
				//sweet
			//	itemDef.osrs = false
			break;
			case 9478:
				ItemDefinition old = ItemDefinition.forID(9477);
				itemDef.cloneFrom(old);
				itemDef.name = "Barrage rune pack";
				itemDef.description = "Contains a set of barrage runes.";
				itemDef.itemActions = new String[] {"Open", null, null, null, "Drop"};
				break;

			case 13663:
				itemDef.name = "Daily-Task Reset Certificate";
				itemDef.description = "Take this to daily task manager to reset your Daily Task.";
				break;
			case 19670:
				itemDef.name = "Voting expert scroll";
				itemDef.description = "Increases voting rewards by 15%.";
				break;
			case 2396:
				itemDef.name = "Custom title scroll";
				itemDef.description = "Changes your title.";
				break;

			case 9926:
			case 9927:
			case 9928:
			case 9929:
			case 9930:
				old = ItemDefinition.forID(itemDef.id - 5);
				itemDef.cloneFrom(old);
				itemDef.name = "Bone " + old.name.substring(old.name.indexOf("Skeleton") + 9);
				itemDef.oldschool = true;
				itemDef.osrs = false;
				break;

			case 19009:
				itemDef.name = "Crystal luck box";
				itemDef.description = "Increases your chance at rare loot by 30% when using the crystal chest.";
				itemDef.itemActions = new String[] {null, null, null, null, "Drop"};
				break;
			case 19890:
				itemDef.name = "Slayer reset scroll";
				itemDef.description = "Resets your current slayer task.";
				itemDef.itemActions = new String[] {"Activate", null, null, null, "Drop"};
				break;

			case 2714:
				itemDef.name = "Casket (easy)";
				break;
			case 2802:
				itemDef.name = "Casket (medium)";
				break;
			case 3521:
				itemDef.name = "Casket (hard)";
				break;
			case 2713:
				itemDef.name = "Clue scroll (easy)";
				break;
			case 2801:
				itemDef.name = "Clue scroll (medium)";
				break;
			case 3520:
				itemDef.name = "Clue scroll (hard)";
				break;
			case 15018:
			case 15019:
			case 15020:
				if (itemDef.name != null) {
					itemDef.name = itemDef.name.replace("(i)", "(kept on death)");
				}
				break;

			case 17937:
			case 18513: // Need to fix item name as it has an invalid character (supposed to be "Naïve bloodrager pouch")
				itemDef.name = "Naive bloodrager pouch";
				break;

			case 15220:
				itemDef.name = "Berserker ring (kept on death)";
				itemDef.spriteScale = 600;
				itemDef.spritePitch = 324;
				itemDef.spriteRoll = 1916;
				itemDef.spriteTranslateX = 3;
				itemDef.spriteTranslateY = -15;
				itemDef.groundActions = new String[5];
				itemDef.groundActions[2] = "Take";
				itemDef.itemActions = new String[5];
				itemDef.itemActions[1] = "Wear";
				itemDef.itemActions[4] = "Drop";
				itemDef.modelId = 7735; // if it doesn't work try 7735
				itemDef.primaryMaleModel = -1;
					// itemDefinition.maleArm = -1;
				itemDef.primaryFemaleModel = -1;
				// itemDefinition.femaleArm = -1;
				itemDef.value = 12_000;
				return true;
			case 4597:
				itemDef.name = "500m note";
				return true;
			case 19780: // Korasi sword female model is wrong
				itemDef.primaryFemaleModel = itemDef.primaryMaleModel;
				return true;

			case 22362:
				itemDef.name = "Swift gloves";
				itemDef.spriteScale = 592;
				itemDef.spritePitch = 512;
				itemDef.spriteRoll = 27;
				itemDef.spriteTranslateX = 1;
				itemDef.spriteTranslateY = 1;
				itemDef.groundActions = new String[5];
				itemDef.groundActions[2] = "take";
				itemDef.itemActions = new String[5];
				itemDef.itemActions[1] = "Wear";
				itemDef.itemActions[2] = "Check-state";
				itemDef.itemActions[4] = "Destroy";
				itemDef.modelId = 67827;
				itemDef.primaryMaleModel = 67302;
				// itemDef.maleArm = -1;
				itemDef.primaryFemaleModel = 67314;
				// itemDef.femaleArm = -1	;
				// itemDef.lightModifier = 30;
				// itemDef.shadowModifier = 75;
				itemDef.value = 1;
				break;
			case 22363:
				itemDef.name = "Swift gloves (white)";
				itemDef.spriteScale = 592;
				itemDef.spritePitch = 512;
				itemDef.spriteRoll = 27;
				itemDef.spriteTranslateX = 1;
				itemDef.spriteTranslateY = 1;
				itemDef.originalModelColors = new int[3];
				itemDef.originalModelColors[0] = 64585;
				itemDef.originalModelColors[1] = 64590;
				itemDef.originalModelColors[2] = 64595;
				itemDef.modifiedModelColors = new int[3];
				itemDef.modifiedModelColors[0] = 10;
				itemDef.modifiedModelColors[1] = 15;
				itemDef.modifiedModelColors[2] = 20;
				itemDef.groundActions = new String[5];
				itemDef.groundActions[2] = "take";
				itemDef.itemActions = new String[5];
				itemDef.itemActions[1] = "Wear";
				itemDef.itemActions[2] = "Check-state";
				itemDef.itemActions[4] = "Destroy";
				itemDef.modelId = 67827;
				itemDef.primaryMaleModel = 67302;
				// itemDef.maleArm = -1;
				itemDef.primaryFemaleModel = 67314;
				// itemDef.femaleArm = -1;
				// itemDef.lightModifier = 30;
				// itemDef.shadowModifier = 75;
				itemDef.value = 1;
				break;
			case 22364:
				itemDef.name = "Swift gloves (yellow)";
				itemDef.spriteScale = 592;
				itemDef.spritePitch = 512;
				itemDef.spriteRoll = 27;
				itemDef.spriteTranslateX = 1;
				itemDef.spriteTranslateY = 1;
				itemDef.originalModelColors = new int[3];
				itemDef.originalModelColors[0] = 9767;
				itemDef.originalModelColors[1] = 9772;
				itemDef.originalModelColors[2] = 9777;
				itemDef.modifiedModelColors = new int[3];
				itemDef.modifiedModelColors[0] = 10;
				itemDef.modifiedModelColors[1] = 15;
				itemDef.modifiedModelColors[2] = 20;
				itemDef.groundActions = new String[5];
				itemDef.groundActions[2] = "take";
				itemDef.itemActions = new String[5];
				itemDef.itemActions[1] = "Wear";
				itemDef.itemActions[2] = "Check-state";
				itemDef.itemActions[4] = "Destroy";
				itemDef.modelId = 67827;
				itemDef.primaryMaleModel = 67302;
				// itemDef.maleArm = -1;
				itemDef.primaryFemaleModel = 67314;
				// itemDef.femaleArm = -1;
				// itemDef.lightModifier = 30;
				// itemDef.shadowModifier = 75;
				itemDef.value = 1;
				break;
			case 22365:
				itemDef.name = "Swift gloves (red)";
				itemDef.spriteScale = 592;
				itemDef.spritePitch = 512;
				itemDef.spriteRoll = 27;
				itemDef.spriteTranslateX = 1;
				itemDef.spriteTranslateY = 1;
				itemDef.originalModelColors = new int[3];
				itemDef.originalModelColors[0] = 65046;
				itemDef.originalModelColors[1] = 65051;
				itemDef.originalModelColors[2] = 65056;
				itemDef.modifiedModelColors = new int[3];
				itemDef.modifiedModelColors[0] = 10;
				itemDef.modifiedModelColors[1] = 15;
				itemDef.modifiedModelColors[2] = 20;
				itemDef.groundActions = new String[5];
				itemDef.groundActions[2] = "take";
				itemDef.itemActions = new String[5];
				itemDef.itemActions[1] = "Wear";
				itemDef.itemActions[2] = "Check-state";
				itemDef.itemActions[4] = "Destroy";
				itemDef.modelId = 67827;
				itemDef.primaryMaleModel = 67302;
				// itemDef.maleArm = -1;
				itemDef.primaryFemaleModel = 67314;
				// itemDef.femaleArm = -1;
				// itemDef.lightModifier = 30;
				// itemDef.shadowModifier = 75;
				itemDef.value = 1;
				break;
			case 22366:
				itemDef.name = "Spellcaster gloves";
				itemDef.spriteScale = 592;
				itemDef.spritePitch = 539;
				itemDef.spriteRoll = 40;
				itemDef.spriteTranslateX = 1;
				itemDef.spriteTranslateY = -4;
				itemDef.originalModelColors = new int[1];
				itemDef.originalModelColors[0] = 9248;
				itemDef.modifiedModelColors = new int[1];
				itemDef.modifiedModelColors[0] = 10004;
				itemDef.groundActions = new String[5];
				itemDef.groundActions[2] = "take";
				itemDef.itemActions = new String[5];
				itemDef.itemActions[1] = "Wear";
				itemDef.itemActions[2] = "Check-state";
				itemDef.itemActions[4] = "Destroy";
				itemDef.modelId = 67828;
				itemDef.primaryMaleModel = 67300;
				// itemDef.maleArm = -1;
				itemDef.primaryFemaleModel = 67326;
				// itemDef.femaleArm = -1;
				// itemDef.lightModifier = 30;
				// itemDef.shadowModifier = 75;
				itemDef.value = 1;
				break;
			case 4151:
				itemDef.originalModelColors = new int[1];
				itemDef.originalModelColors[0] = 0;
				itemDef.modifiedModelColors = new int[1];
				itemDef.modifiedModelColors[0] = 1;
				break;
			case 22367:
				itemDef.name = "Spellcaster gloves (white)";
				itemDef.spriteScale = 592;
				itemDef.spritePitch = 539;
				itemDef.spriteRoll = 40;
				itemDef.spriteTranslateX = 1;
				itemDef.spriteTranslateY = -4;
				itemDef.originalModelColors = new int[3];
				itemDef.originalModelColors[0] = 64585;
				itemDef.originalModelColors[1] = 64590;
				itemDef.originalModelColors[2] = 64595;
				itemDef.modifiedModelColors = new int[3];
				itemDef.modifiedModelColors[0] = 10;
				itemDef.modifiedModelColors[1] = 15;
				itemDef.modifiedModelColors[2] = 20;
				itemDef.groundActions = new String[5];
				itemDef.groundActions[2] = "take";
				itemDef.itemActions = new String[5];
				itemDef.itemActions[1] = "Wear";
				itemDef.itemActions[2] = "Check-state";
				itemDef.itemActions[4] = "Destroy";
				itemDef.modelId = 67828;
				itemDef.primaryMaleModel = 67300;
				// itemDef.maleArm = -1;
				itemDef.primaryFemaleModel = 67326;
				// itemDef.femaleArm = -1;
				// itemDef.lightModifier = 30;
				// itemDef.shadowModifier = 75;
				itemDef.value = 1;
				break;
			case 22368:
				itemDef.name = "Spellcaster gloves (yellow)";
				itemDef.spriteScale = 592;
				itemDef.spritePitch = 539;
				itemDef.spriteRoll = 40;
				itemDef.spriteTranslateX = 1;
				itemDef.spriteTranslateY = -4;
				itemDef.originalModelColors = new int[3];
				itemDef.originalModelColors[0] = 9767;
				itemDef.originalModelColors[1] = 9772;
				itemDef.originalModelColors[2] = 9777;
				itemDef.modifiedModelColors = new int[3];
				itemDef.modifiedModelColors[0] = 10;
				itemDef.modifiedModelColors[1] = 15;
				itemDef.modifiedModelColors[2] = 20;
				itemDef.groundActions = new String[5];
				itemDef.groundActions[2] = "take";
				itemDef.itemActions = new String[5];
				itemDef.itemActions[1] = "Wear";
				itemDef.itemActions[2] = "Check-state";
				itemDef.itemActions[4] = "Destroy";
				itemDef.modelId = 67828;
				itemDef.primaryMaleModel = 67300;
				// itemDef.maleArm = -1;
				itemDef.primaryFemaleModel = 67326;
				// itemDef.femaleArm = -1;
				// itemDef.lightModifier = 30;
				// itemDef.shadowModifier = 75;
				itemDef.value = 1;
				break;
			case 22369:
				itemDef.name = "Spellcaster gloves (red)";
				itemDef.spriteScale = 592;
				itemDef.spritePitch = 539;
				itemDef.spriteRoll = 40;
				itemDef.spriteTranslateX = 1;
				itemDef.spriteTranslateY = -4;
				itemDef.originalModelColors = new int[3];
				itemDef.originalModelColors[0] = 65046;
				itemDef.originalModelColors[1] = 65051;
				itemDef.originalModelColors[2] = 65056;
				itemDef.modifiedModelColors = new int[3];
				itemDef.modifiedModelColors[0] = 10;
				itemDef.modifiedModelColors[1] = 15;
				itemDef.modifiedModelColors[2] = 20;
				itemDef.groundActions = new String[5];
				itemDef.groundActions[2] = "take";
				itemDef.itemActions = new String[5];
				itemDef.itemActions[1] = "Wear";
				itemDef.itemActions[2] = "Check-state";
				itemDef.itemActions[4] = "Destroy";
				itemDef.modelId = 67828;
				itemDef.primaryMaleModel = 67300;
				// itemDef.maleArm = -1;
				itemDef.primaryFemaleModel = 67326;
				// itemDef.femaleArm = -1;
				// itemDef.lightModifier = 30;
				// itemDef.shadowModifier = 75;
				itemDef.value = 1;
				break;
			case 22370:
				itemDef.name = "Dreadnip";
				itemDef.spriteScale = 1104;
				itemDef.spritePitch = 90;
				itemDef.spriteRoll = 1230;
				itemDef.spriteTranslateX = 26;
				itemDef.spriteTranslateY = -12;
				itemDef.originalModelColors = new int[3];
				itemDef.originalModelColors[0] = 65046;
				itemDef.originalModelColors[1] = 65051;
				itemDef.originalModelColors[2] = 65056;
				itemDef.modifiedModelColors = new int[3];
				itemDef.modifiedModelColors[0] = 10;
				itemDef.modifiedModelColors[1] = 15;
				itemDef.modifiedModelColors[2] = 20;
				itemDef.groundActions = new String[5];
				itemDef.groundActions[2] = "take";
				itemDef.itemActions = new String[5];
				itemDef.itemActions[0] = "Deploy";
				itemDef.itemActions[4] = "drop";
				itemDef.modelId = 3835;
				itemDef.primaryMaleModel = -1;
				// itemDef.maleArm = -1;
				itemDef.primaryFemaleModel = -1;
				// itemDef.femaleArm = -1;
				// itemDef.lightModifier = 30;
				// itemDef.shadowModifier = 75;
				itemDef.value = 1;
				break;

			case 22358:
				itemDef.modelId = 67831;
				itemDef.name = "Goliath gloves";
				itemDef.spriteScale = 592;
				itemDef.spritePitch = 539;
				itemDef.spriteRoll = 40;
				itemDef.spriteTranslateX = 1;
				itemDef.spriteTranslateY = -4;
				itemDef.value = 25000;
				itemDef.members = true;
				itemDef.primaryMaleModel = 67301;
				itemDef.primaryFemaleModel = 67323;
				itemDef.groundActions = new String[6];
				itemDef.groundActions[2] = "Take";
				itemDef.groundActions[5] = "Examine";
				itemDef.itemActions = new String[5];
				itemDef.itemActions[1] = "Wear";
				itemDef.itemActions[2] = "Check-state";
				itemDef.itemActions[4] = "Destroy";
				// itemDef.lightModifier = 30;
				break;

			case 22361:
				itemDef.modelId = 67831;
				itemDef.name = "Goliath gloves (red)";
				itemDef.spriteScale = 592;
				itemDef.spritePitch = 539;
				itemDef.spriteRoll = 40;
				itemDef.spriteTranslateX = 1;
				itemDef.spriteTranslateY = -4;
				itemDef.value = 25000;
				itemDef.members = true;
				itemDef.primaryMaleModel = 67301;
				itemDef.primaryFemaleModel = 67323;
				itemDef.groundActions = new String[6];
				itemDef.groundActions[2] = "Take";
				itemDef.groundActions[5] = "Examine";
				itemDef.itemActions = new String[5];
				itemDef.itemActions[1] = "Wear";
				itemDef.itemActions[2] = "Check-state";
				itemDef.itemActions[4] = "Destroy";
				itemDef.originalModelColors = new int[3];
				itemDef.originalModelColors[0] = 65046;
				itemDef.originalModelColors[1] = 65051;
				itemDef.originalModelColors[2] = 65056;
				itemDef.modifiedModelColors = new int[3];
				itemDef.modifiedModelColors[0] = 10;
				itemDef.modifiedModelColors[1] = 15;
				itemDef.modifiedModelColors[2] = 20;
				// itemDef.lightModifier = 30;
				break;

			case 22359:
				itemDef.modelId = 67831;
				itemDef.name = "Goliath gloves (white)";
				itemDef.spriteScale = 592;
				itemDef.spritePitch = 539;
				itemDef.spriteRoll = 40;
				itemDef.spriteTranslateX = 1;
				itemDef.spriteTranslateY = -4;
				itemDef.value = 25000;
				itemDef.members = true;
				itemDef.primaryMaleModel = 67301;
				itemDef.primaryFemaleModel = 67323;
				itemDef.groundActions = new String[6];
				itemDef.groundActions[2] = "Take";
				itemDef.groundActions[5] = "Examine";
				itemDef.itemActions = new String[5];
				itemDef.itemActions[1] = "Wear";
				itemDef.itemActions[2] = "Check-state";
				itemDef.itemActions[4] = "Destroy";
				itemDef.originalModelColors = new int[3];
				itemDef.originalModelColors[0] = 64585;
				itemDef.originalModelColors[1] = 64590;
				itemDef.originalModelColors[2] = 64595;
				itemDef.modifiedModelColors = new int[3];
				itemDef.modifiedModelColors[0] = 10;
				itemDef.modifiedModelColors[1] = 15;
				itemDef.modifiedModelColors[2] = 20;
				// itemDef.lightModifier = 30;
				break;

			case 22360:
				itemDef.modelId = 67831;
				itemDef.name = "Goliath gloves (yellow)";
				itemDef.spriteScale = 592;
				itemDef.spritePitch = 539;
				itemDef.spriteRoll = 40;
				itemDef.spriteTranslateX = 1;
				itemDef.spriteTranslateY = -4;
				itemDef.value = 25000;
				itemDef.members = true;
				itemDef.primaryMaleModel = 67301;
				itemDef.primaryFemaleModel = 67323;
				itemDef.groundActions = new String[6];
				itemDef.groundActions[2] = "Take";
				itemDef.groundActions[5] = "Examine";
				itemDef.itemActions = new String[5];
				itemDef.itemActions[1] = "Wear";
				itemDef.itemActions[2] = "Check-state";
				itemDef.itemActions[4] = "Destroy";
				itemDef.originalModelColors = new int[3];
				itemDef.originalModelColors[0] = 9767;
				itemDef.originalModelColors[1] = 9772;
				itemDef.originalModelColors[2] = 9777;
				itemDef.modifiedModelColors = new int[3];
				itemDef.modifiedModelColors[0] = 10;
				itemDef.modifiedModelColors[1] = 15;
				itemDef.modifiedModelColors[2] = 20;
				// itemDef.lightModifier = 30;
				break;

			case 6198:
				ItemDefinition reg = ItemDefinition.getWithOldMethod(6199);
				itemDef.modelId = reg.modelId;
				
				itemDef.description = reg.description;
				itemDef.spriteScale = reg.spriteScale;
				itemDef.spritePitch = reg.spritePitch;
				itemDef.spriteRoll = reg.spriteRoll;
				itemDef.spriteTranslateX = reg.spriteTranslateX;
				itemDef.spriteTranslateY = reg.spriteTranslateY;
				itemDef.spriteYaw = reg.spriteYaw;
				itemDef.stackable = false;
				itemDef.members = true;
				itemDef.primaryMaleModel = reg.primaryMaleModel;
				itemDef.primaryFemaleModel = reg.primaryFemaleModel;
				itemDef.itemActions = reg.itemActions;
				itemDef.setByte154(reg.getOrigByte154());
				itemDef.setByte205(reg.getOrigByte205());
				itemDef.modifiedModelColors = reg.modifiedModelColors;
				itemDef.originalModelColors = reg.originalModelColors;
				  itemDef.name = "Money mystery box";
				
			
				   itemDef.rdc2 =834212;
				return true;

			case 20821:
				reg = ItemDefinition.getWithOldMethod(16909);
				itemDef.modelId = reg.modelId;
				itemDef.name = "Thok's sword";
				itemDef.description = "Thokking nice bro.";
				itemDef.spriteScale = reg.spriteScale;
				itemDef.spritePitch = reg.spritePitch;
				itemDef.spriteRoll = reg.spriteRoll;
				itemDef.spriteTranslateX = reg.spriteTranslateX;
				itemDef.spriteTranslateY = reg.spriteTranslateY;
				itemDef.spriteYaw = reg.spriteYaw;
				itemDef.stackable = false;
				itemDef.members = true;
				itemDef.primaryMaleModel = reg.primaryMaleModel;
				itemDef.primaryFemaleModel = reg.primaryFemaleModel;
				itemDef.itemActions = reg.itemActions;
				itemDef.setByte154(reg.getOrigByte154());
				itemDef.setByte205(reg.getOrigByte205());
				itemDef.modifiedModelColors = reg.modifiedModelColors;
				itemDef.originalModelColors = reg.originalModelColors;
				return true;

			case 20073:
				reg = ItemDefinition.forID(1042);
				itemDef.modelId = 2635;
				itemDef.name = "Black partyhat";
				itemDef.description = "A nice hat from a cracker.";
				itemDef.spriteScale = 440;
				itemDef.spritePitch = 76;
				itemDef.spriteRoll = 1850;
				itemDef.spriteTranslateX = reg.spriteTranslateX;
				itemDef.spriteTranslateY = reg.spriteTranslateY;
				itemDef.stackable = false;
				itemDef.members = true;
				itemDef.primaryMaleModel = reg.primaryMaleModel;
				itemDef.primaryFemaleModel = reg.primaryFemaleModel;
				itemDef.itemActions = new String[5];
				itemDef.itemActions[1] = "Wear";
				itemDef.itemActions[4] = "Drop";
				itemDef.setByte154(reg.getOrigByte154());
				itemDef.setByte205(reg.getOrigByte205());
				itemDef.modifiedModelColors = new int[1];
				itemDef.originalModelColors = new int[1];
				itemDef.modifiedModelColors[0] = 926;
				itemDef.originalModelColors[0] = 1;
				break;
			case 20074:
				reg = ItemDefinition.forID(1042);
				itemDef.modelId = 2635;
				itemDef.name = "Pink partyhat";
				itemDef.description = "A nice hat from a cracker.";
				itemDef.spriteScale = 440;
				itemDef.spritePitch = 76;
				itemDef.spriteRoll = 1850;
				itemDef.spriteTranslateX = reg.spriteTranslateX;
				itemDef.spriteTranslateY = reg.spriteTranslateY;
				itemDef.stackable = false;
				itemDef.members = true;
				itemDef.primaryMaleModel = reg.primaryMaleModel;
				itemDef.primaryFemaleModel = reg.primaryFemaleModel;
				itemDef.itemActions = new String[5];
				itemDef.itemActions[1] = "Wear";
				itemDef.itemActions[4] = "Drop";
				itemDef.setByte154(reg.getOrigByte154());
				itemDef.setByte205(reg.getOrigByte205());
				itemDef.modifiedModelColors = new int[1];
				itemDef.originalModelColors = new int[1];
				itemDef.modifiedModelColors[0] = 926;
				itemDef.originalModelColors[0] = 350;
				break;
			case 20075:
				reg = ItemDefinition.forID(1042);
				itemDef.modelId = 2635;
				itemDef.name = "Lava partyhat";
				itemDef.description = "A nice hat from a cracker.";
				itemDef.spriteScale = 440;
				itemDef.spritePitch = 76;
				itemDef.spriteRoll = 1850;
				itemDef.spriteTranslateX = reg.spriteTranslateX;
				itemDef.spriteTranslateY = reg.spriteTranslateY;
				itemDef.stackable = false;
				itemDef.members = true;
				itemDef.primaryMaleModel = reg.primaryMaleModel;
				itemDef.primaryFemaleModel = reg.primaryFemaleModel;
				itemDef.itemActions = new String[5];
				itemDef.itemActions[1] = "Wear";
				itemDef.itemActions[4] = "Drop";
				itemDef.setByte154(reg.getOrigByte154());
				itemDef.setByte205(reg.getOrigByte205());
				itemDef.modifiedModelColors = new int[1];
				itemDef.originalModelColors = new int[1];
				itemDef.modifiedModelColors[0] = 926;
				itemDef.originalModelColors[0] = 6073;
				break;
			case 20076:
				reg = ItemDefinition.forID(1042);
				itemDef.modelId = 2635;
				itemDef.name = "Lime partyhat";
				itemDef.description = "A nice hat from a cracker.";
				itemDef.spriteScale = 440;
				itemDef.spritePitch = 76;
				itemDef.spriteRoll = 1850;
				itemDef.spriteTranslateX = reg.spriteTranslateX;
				itemDef.spriteTranslateY = reg.spriteTranslateY;
				itemDef.stackable = false;
				itemDef.members = true;
				itemDef.primaryMaleModel = reg.primaryMaleModel;
				itemDef.primaryFemaleModel = reg.primaryFemaleModel;
				itemDef.itemActions = new String[5];
				itemDef.itemActions[1] = "Wear";
				itemDef.itemActions[4] = "Drop";
				itemDef.setByte154(reg.getOrigByte154());
				itemDef.setByte205(reg.getOrigByte205());
				itemDef.modifiedModelColors = new int[1];
				itemDef.originalModelColors = new int[1];
				itemDef.modifiedModelColors[0] = 926;
				itemDef.originalModelColors[0] = 17350;
				break;
			case 20085:
				itemDef.name = "Black h'ween mask";
				itemDef.itemActions = new String[5];
				itemDef.itemActions[1] = "Wear";
				itemDef.modifiedModelColors = new int[1];
				itemDef.originalModelColors = new int[1];
				itemDef.originalModelColors[0] = 2;
				itemDef.modifiedModelColors[0] = 926;
				itemDef.modelId = 2438;
				itemDef.spriteScale = 730;
				itemDef.spritePitch = 516;
				itemDef.spriteRoll = 0;
				itemDef.spriteTranslateX = 0;
				itemDef.spriteTranslateY = -10;
				itemDef.primaryMaleModel = 3188;
				itemDef.primaryFemaleModel = 3192;
				itemDef.description = "Aaaarrrghhh ... I'm a monster.";
				break;
			case 20086:
				itemDef.name = "White h'ween mask";
				itemDef.itemActions = new String[5];
				itemDef.itemActions[1] = "Wear";
				itemDef.modifiedModelColors = new int[1];
				itemDef.originalModelColors = new int[1];
				itemDef.originalModelColors[0] = 100;
				itemDef.modifiedModelColors[0] = 926;
				itemDef.modelId = 2438;
				itemDef.spriteScale = 730;
				itemDef.spritePitch = 516;
				itemDef.spriteRoll = 0;
				itemDef.spriteTranslateX = 0;
				itemDef.spriteTranslateY = -10;
				itemDef.primaryMaleModel = 3188;
				itemDef.primaryFemaleModel = 3192;
				itemDef.description = "Aaaarrrghhh ... I'm a monster.";
				break;
			case 20087:
				itemDef.name = "Skyblue h'ween mask";
				itemDef.itemActions = new String[5];
				itemDef.itemActions[1] = "Wear";
				itemDef.modifiedModelColors = new int[1];
				itemDef.originalModelColors = new int[1];
				itemDef.originalModelColors[0] = 689484;
				itemDef.modifiedModelColors[0] = 926;
				itemDef.modelId = 2438;
				itemDef.spriteScale = 730;
				itemDef.spritePitch = 516;
				itemDef.spriteRoll = 0;
				itemDef.spriteTranslateX = 0;
				itemDef.spriteTranslateY = -10;
				itemDef.primaryMaleModel = 3188;
				itemDef.primaryFemaleModel = 3192;
				itemDef.description = "Aaaarrrghhh ... I'm a monster.";
				break;
			case 20088:
				itemDef.name = "Orange h'ween mask";
				itemDef.itemActions = new String[5];
				itemDef.itemActions[1] = "Wear";
				itemDef.modifiedModelColors = new int[1];
				itemDef.originalModelColors = new int[1];
				itemDef.originalModelColors[0] = 6073;
				itemDef.modifiedModelColors[0] = 926;
				itemDef.modelId = 2438;
				itemDef.spriteScale = 730;
				itemDef.spritePitch = 516;
				itemDef.spriteRoll = 0;
				itemDef.spriteTranslateX = 0;
				itemDef.spriteTranslateY = -10;
				itemDef.primaryMaleModel = 3188;
				itemDef.primaryFemaleModel = 3192;
				itemDef.description = "Aaaarrrghhh ... I'm a monster.";
				break;

			case 888: // Mithril arrow fix
				if (itemDef.stackIDs != null) {
					itemDef.stackIDs[0] = 917;
				}
				break;

			case 917: // Mithril arrow fix
				ItemDefinition itemDef11 = ItemDefinition.forID(888);
				itemDef.modelId = itemDef11.modelId;
				itemDef.spriteTranslateX = itemDef11.spriteTranslateX;
				itemDef.spriteYaw = itemDef11.spriteYaw;
				itemDef.spriteTranslateY = itemDef11.spriteTranslateY;
				itemDef.spriteScale = itemDef11.spriteScale;
				itemDef.spriteRoll = itemDef11.spriteRoll;
				itemDef.spritePitch = itemDef11.spritePitch;
				itemDef.modifiedModelColors = itemDef11.modifiedModelColors;
				itemDef.originalModelColors = itemDef11.originalModelColors;
				break;

			case 10033:
			case 10034:
				itemDef.itemActions = new String[5];
				itemDef.itemActions[1] = "Wield";
				break;

			case 42924: // Toxic blowpipe (empty)
				if (itemDef.itemActions != null) {
					itemDef.itemActions = new String[5];
				}
				return true;

			case 6183:
				return true;
			case 4255:
				itemDef.itemActions = new String[5];
				break;

			case 18768:
				ItemDefinition book1 = ItemDefinition.forID(3901);
				itemDef.name = "Vote book";
				itemDef.modelId = book1.modelId;
				itemDef.originalModelColors = book1.originalModelColors;
				itemDef.modifiedModelColors = book1.modifiedModelColors;
				itemDef.spriteRoll = book1.spriteRoll;
				itemDef.spritePitch = book1.spritePitch;
				itemDef.spriteTranslateX = book1.spriteTranslateX;
				itemDef.spriteTranslateY = book1.spriteTranslateY;
				itemDef.spriteScale = book1.spriteScale;
				itemDef.rdc2 = 299525;
				return true;

			case 920:
				itemDef.modelId = 70919;
				itemDef.name = "Ganodermic Poncho";
				itemDef.description = "It's a Ganodermic Poncho";
				itemDef.spriteScale = 1513;
				itemDef.spritePitch = 384;
				itemDef.spriteRoll = 0;
				itemDef.spriteTranslateX = 0;
				itemDef.spriteTranslateY = 0;
				itemDef.primaryMaleModel = 70490;
				itemDef.primaryFemaleModel = 70490;
				itemDef.groundActions = new String[5];
				itemDef.groundActions[2] = "Take";
				itemDef.itemActions = new String[5];
				itemDef.itemActions[1] = "Wear";
				itemDef.itemActions[4] = "Drop";
				itemDef.stackable = false;
				itemDef.noteInfoId = 921;
				return true;
			case 922:
				itemDef.modelId = 70937;
				itemDef.name = "Ganodermic Leggings";
				itemDef.description = "It's a Ganodermic Leggings";
				itemDef.spriteScale = 1200;
				itemDef.spritePitch = 377;
				itemDef.spriteRoll = 13;
				itemDef.spriteTranslateX = 0;
				itemDef.spriteTranslateY = -15;
				itemDef.primaryMaleModel = 70486;
				itemDef.primaryFemaleModel = 70486;
				itemDef.groundActions = new String[5];
				itemDef.groundActions[2] = "Take";
				itemDef.itemActions = new String[5];
				itemDef.itemActions[1] = "Wear";
				itemDef.itemActions[4] = "Drop";
				itemDef.stackable = false;
				itemDef.noteInfoId = 923;
				return true;
			case 924:
				itemDef.modelId = 70935;
				itemDef.name = "Ganodermic Visor";
				itemDef.description = "It's a Ganodermic Visor";
				itemDef.spriteScale = 789;
				itemDef.spritePitch = 67;
				itemDef.spriteRoll = 175;
				itemDef.spriteTranslateX = 0;
				itemDef.spriteTranslateY = 0;
				itemDef.primaryMaleModel = 70523;
				itemDef.primaryFemaleModel = 70523;
				itemDef.groundActions = new String[5];
				itemDef.groundActions[2] = "Take";
				itemDef.itemActions = new String[5];
				itemDef.itemActions[1] = "Wear";
				itemDef.itemActions[4] = "Drop";
				itemDef.stackable = false;
				itemDef.noteInfoId = 925;
				return true;

			case 10284:
				itemDef.itemActions = new String[5];
				itemDef.itemActions[1] = "Wear";
				itemDef.originalModelColors = new int[2];
				itemDef.modifiedModelColors = new int[2];
				itemDef.modifiedModelColors[0] = 933;
				itemDef.originalModelColors[0] = 6;
				itemDef.modelId = 2537;
				itemDef.spriteScale = 540;
				itemDef.spritePitch = 72;
				itemDef.spriteRoll = 136;
				itemDef.spriteYaw = 0;
				itemDef.spriteTranslateX = 0;
				itemDef.spriteTranslateY = -3;
				itemDef.primaryMaleModel = 189;
				itemDef.secondaryMaleModel = -1;
				itemDef.primaryFemaleModel = 366;
				itemDef.secondaryFemaleModel = -1;
				itemDef.primaryMaleHeadPiece = 69;
				itemDef.primaryFemaleHeadPiece = 127;
				itemDef.stackable = false;
				itemDef.name = "Black santa hat";
				itemDef.description = "Black santa hat.";
				return true;
			case 15787://boot
				itemDef.name = "<col=6ea262>Green Ankou socks";
				ItemDefinition ano1 = ItemDefinition.forID(50107);
				itemDef.cloneFrom(ano1);
				itemDef.oldschool = true;
				itemDef.osrs = true;
				itemDef.rdc2 = 675433232;
				break;
			case 15798://legs
				itemDef.name = "<col=6ea262>Green Ankou's leggings";
				ItemDefinition ano2 = ItemDefinition.forID(50104);
				itemDef.cloneFrom(ano2);
				itemDef.oldschool = true;
				itemDef.osrs = true;
				itemDef.rdc2 = 675433232;
				break;
			case 16186://glove
				itemDef.name = "<col=6ea262>Green Ankou gloves";
				ItemDefinition ano3 = ItemDefinition.forID(50101);
				itemDef.cloneFrom(ano3);
				itemDef.oldschool = true;
				itemDef.osrs = true;
				itemDef.rdc2 = 675433232;
				break;
			case 15838://body
				itemDef.name = "<col=6ea262>Green Ankou top";
				ItemDefinition ano4 = ItemDefinition.forID(50098);
				itemDef.cloneFrom(ano4);
				itemDef.oldschool = true;
				itemDef.osrs = true;
				itemDef.rdc2 = 675433232;
				break;
			case 15893://helm
				itemDef.name = "<col=6ea262>Green Ankou mask";
				ItemDefinition ano5 = ItemDefinition.forID(50095);
				itemDef.cloneFrom(ano5);
				itemDef.oldschool = true;
				itemDef.osrs = true;
				itemDef.rdc2 = 675433232;
				break;
			case 13655:
				itemDef.itemActions = new String[5];
				itemDef.itemActions[1] = "Wield";
				itemDef.name = "Dragon kiteshield";
				itemDef.description = "A rare, protective kiteshield.";
				itemDef.modelId = 13701;
				itemDef.spriteScale = 1560;
				itemDef.spritePitch = 344;
				itemDef.spriteRoll = 1104;
				itemDef.spriteYaw = 0;
				itemDef.spriteTranslateX = -6;
				itemDef.spriteTranslateY = -14;
				itemDef.primaryMaleModel = 13700;
				itemDef.primaryFemaleModel = 13700;
				itemDef.secondaryMaleModel = -1;
				itemDef.secondaryFemaleModel = -1;
				itemDef.primaryMaleHeadPiece = -1;
				itemDef.primaryFemaleHeadPiece = -1;
				itemDef.value = 79_000;
				return true;

			case 3275:
				ItemDefinition original = ItemDefinition.forID(6183);
				itemDef.name = "Voucher: Drop rate";
				itemDef.description = "Cash this in for a 15% drop rate increase!";
				itemDef.itemActions = new String[5];
				itemDef.itemActions[0] = "Cash in";
				itemDef.modelId = original.modelId;
				itemDef.spriteTranslateX = original.spriteTranslateX;
				itemDef.spriteTranslateY = original.spriteTranslateY;
				itemDef.spriteRoll = original.spriteRoll;
				itemDef.spritePitch = original.spritePitch;
				itemDef.spriteScale = original.spriteScale;
				   itemDef.spriteId = 6735; // what id is 32x
				return true;

			case 13727:
				itemDef.itemActions = new String[] {null, null, null, null, "Drop"};
				return true;
			case 6500:
				itemDef.modelId = 9123;
				itemDef.name = "Charming imp";
				// itemDef.spriteScale = 672;
				// itemDef.spritePitch = 85;
				// itemDef.spriteRoll = 1867;
				itemDef.itemActions = new String[] {null, null, "Check", "Config", "Drop"};
				return true;
			case 11996:
				itemDef.name = "Pet King black dragon";
				ItemDefinition itemDef2 = ItemDefinition.forID(12458);
				itemDef.modelId = itemDef2.modelId;
				itemDef.spriteTranslateX = itemDef2.spriteTranslateX;
				itemDef.spriteYaw = itemDef2.spriteYaw;
				itemDef.spriteTranslateY = itemDef2.spriteTranslateY;
				itemDef.spriteScale = itemDef2.spriteScale;
				itemDef.groundActions = new String[] {null, null, "Take", null, null};
				itemDef.itemActions = new String[] {null, null, "Summon", null, "Drop"};
				return true;
			case 11997:
				itemDef.name = "Pet General graardor";
				itemDef2 = ItemDefinition.forID(12458);
				itemDef.modelId = itemDef2.modelId;
				itemDef.spriteTranslateX = itemDef2.spriteTranslateX;
				itemDef.spriteYaw = itemDef2.spriteYaw;
				itemDef.spriteTranslateY = itemDef2.spriteTranslateY;
				itemDef.spriteScale = itemDef2.spriteScale;
				itemDef.groundActions = new String[] {null, null, "Take", null, null};
				itemDef.itemActions = new String[] {null, null, "Summon", null, "Drop"};
				return true;
			case 11978:
				itemDef.name = "Pet TzTok-Jad";
				itemDef2 = ItemDefinition.forID(12458);
				itemDef.modelId = itemDef2.modelId;
				itemDef.spriteTranslateX = itemDef2.spriteTranslateX;
				itemDef.spriteYaw = itemDef2.spriteYaw;
				itemDef.spriteTranslateY = itemDef2.spriteTranslateY;
				itemDef.spriteScale = itemDef2.spriteScale;
				itemDef.groundActions = new String[] {null, null, "Take", null, null};
				itemDef.itemActions = new String[] {null, null, "Summon", null, "Drop"};
				return true;
			case 12001:
				itemDef.name = "Pet Corporeal beast";
				itemDef2 = ItemDefinition.forID(12458);
				itemDef.modelId = itemDef2.modelId;
				itemDef.spriteTranslateX = itemDef2.spriteTranslateX;
				itemDef.spriteYaw = itemDef2.spriteYaw;
				itemDef.spriteTranslateY = itemDef2.spriteTranslateY;
				itemDef.spriteScale = itemDef2.spriteScale;
				itemDef.groundActions = new String[] {null, null, "Take", null, null};
				itemDef.itemActions = new String[] {null, null, "Summon", null, "Drop"};
				return true;
			case 12002:
				itemDef.name = "Pet Kree'arra";
				itemDef2 = ItemDefinition.forID(12458);
				itemDef.modelId = itemDef2.modelId;
				itemDef.spriteTranslateX = itemDef2.spriteTranslateX;
				itemDef.spriteYaw = itemDef2.spriteYaw;
				itemDef.spriteTranslateY = itemDef2.spriteTranslateY;
				itemDef.spriteScale = itemDef2.spriteScale;
				itemDef.groundActions = new String[] {null, null, "Take", null, null};
				itemDef.itemActions = new String[] {null, null, "Summon", null, "Drop"};
				return true;
			case 12003:
				itemDef.name = "Pet K'ril tsutsaroth";
				itemDef2 = ItemDefinition.forID(12458);
				itemDef.modelId = itemDef2.modelId;
				itemDef.spriteTranslateX = itemDef2.spriteTranslateX;
				itemDef.spriteYaw = itemDef2.spriteYaw;
				itemDef.spriteTranslateY = itemDef2.spriteTranslateY;
				itemDef.spriteScale = itemDef2.spriteScale;
				itemDef.groundActions = new String[] {null, null, "Take", null, null};
				itemDef.itemActions = new String[] {null, null, "Summon", null, "Drop"};
				return true;
			case 12004:
				itemDef.name = "Pet Commander zilyana";
				itemDef2 = ItemDefinition.forID(12458);
				itemDef.modelId = itemDef2.modelId;
				itemDef.spriteTranslateX = itemDef2.spriteTranslateX;
				itemDef.spriteYaw = itemDef2.spriteYaw;
				itemDef.spriteTranslateY = itemDef2.spriteTranslateY;
				itemDef.spriteScale = itemDef2.spriteScale;
				itemDef.groundActions = new String[] {null, null, "Take", null, null};
				itemDef.itemActions = new String[] {null, null, "Summon", null, "Drop"};
				return true;
			case 12005:
				itemDef.name = "Pet Dagannoth supreme";
				itemDef2 = ItemDefinition.forID(12458);
				itemDef.modelId = itemDef2.modelId;
				itemDef.spriteTranslateX = itemDef2.spriteTranslateX;
				itemDef.spriteYaw = itemDef2.spriteYaw;
				itemDef.spriteTranslateY = itemDef2.spriteTranslateY;
				itemDef.spriteScale = itemDef2.spriteScale;
				itemDef.groundActions = new String[] {null, null, "Take", null, null};
				itemDef.itemActions = new String[] {null, null, "Summon", null, "Drop"};
				return true;
			case 12006:
				itemDef.name = "Pet Dagannoth prime";
				itemDef2 = ItemDefinition.forID(12458);
				itemDef.modelId = itemDef2.modelId;
				itemDef.spriteTranslateX = itemDef2.spriteTranslateX;
				itemDef.spriteYaw = itemDef2.spriteYaw;
				itemDef.spriteTranslateY = itemDef2.spriteTranslateY;
				itemDef.spriteScale = itemDef2.spriteScale;
				itemDef.groundActions = new String[] {null, null, "Take", null, null};
				itemDef.itemActions = new String[] {null, null, "Summon", null, "Drop"};
				return true;
			case 11990:
				itemDef.name = "Pet Dagannoth rex";
				itemDef2 = ItemDefinition.forID(12458);
				itemDef.modelId = itemDef2.modelId;
				itemDef.spriteTranslateX = itemDef2.spriteTranslateX;
				itemDef.spriteYaw = itemDef2.spriteYaw;
				itemDef.spriteTranslateY = itemDef2.spriteTranslateY;
				itemDef.spriteScale = itemDef2.spriteScale;
				itemDef.groundActions = new String[] {null, null, "Take", null, null};
				itemDef.itemActions = new String[] {null, null, "Summon", null, "Drop"};
				return true;
			case 11991:
				itemDef.name = "Pet Frost dragon";
				itemDef2 = ItemDefinition.forID(12458);
				itemDef.modelId = itemDef2.modelId;
				itemDef.spriteTranslateX = itemDef2.spriteTranslateX;
				itemDef.spriteYaw = itemDef2.spriteYaw;
				itemDef.spriteTranslateY = itemDef2.spriteTranslateY;
				itemDef.spriteScale = itemDef2.spriteScale;
				itemDef.groundActions = new String[] {null, null, "Take", null, null};
				itemDef.itemActions = new String[] {null, null, "Summon", null, "Drop"};
				return true;
			case 11992:
				itemDef.name = "Pet Tormented demon";
				itemDef2 = ItemDefinition.forID(12458);
				itemDef.modelId = itemDef2.modelId;
				itemDef.spriteTranslateX = itemDef2.spriteTranslateX;
				itemDef.spriteYaw = itemDef2.spriteYaw;
				itemDef.spriteTranslateY = itemDef2.spriteTranslateY;
				itemDef.spriteScale = itemDef2.spriteScale;
				itemDef.groundActions = new String[] {null, null, "Take", null, null};
				itemDef.itemActions = new String[] {null, null, "Summon", null, "Drop"};
				return true;
			case 11993:
				itemDef.name = "Pet Kalphite queen";
				itemDef2 = ItemDefinition.forID(12458);
				itemDef.modelId = itemDef2.modelId;
				itemDef.spriteTranslateX = itemDef2.spriteTranslateX;
				itemDef.spriteYaw = itemDef2.spriteYaw;
				itemDef.spriteTranslateY = itemDef2.spriteTranslateY;
				itemDef.spriteScale = itemDef2.spriteScale;
				itemDef.groundActions = new String[] {null, null, "Take", null, null};
				itemDef.itemActions = new String[] {null, null, "Summon", null, "Drop"};
				return true;
			case 11994:
				itemDef.name = "Pet Slash bash";
				itemDef2 = ItemDefinition.forID(12458);
				itemDef.modelId = itemDef2.modelId;
				itemDef.spriteTranslateX = itemDef2.spriteTranslateX;
				itemDef.spriteYaw = itemDef2.spriteYaw;
				itemDef.spriteTranslateY = itemDef2.spriteTranslateY;
				itemDef.spriteScale = itemDef2.spriteScale;
				itemDef.groundActions = new String[] {null, null, "Take", null, null};
				itemDef.itemActions = new String[] {null, null, "Summon", null, "Drop"};
				return true;
			case 11989:
				itemDef.name = "Pet Phoenix";
				itemDef2 = ItemDefinition.forID(12458);
				itemDef.modelId = itemDef2.modelId;
				itemDef.spriteTranslateX = itemDef2.spriteTranslateX;
				itemDef.spriteYaw = itemDef2.spriteYaw;
				itemDef.spriteTranslateY = itemDef2.spriteTranslateY;
				itemDef.spriteScale = itemDef2.spriteScale;
				itemDef.groundActions = new String[] {null, null, "Take", null, null};
				itemDef.itemActions = new String[] {null, null, "Summon", null, "Drop"};
				return true;
			case 11988:
				itemDef.name = "Pet Bandos avatar";
				itemDef2 = ItemDefinition.forID(12458);
				itemDef.modelId = itemDef2.modelId;
				itemDef.spriteTranslateX = itemDef2.spriteTranslateX;
				itemDef.spriteYaw = itemDef2.spriteYaw;
				itemDef.spriteTranslateY = itemDef2.spriteTranslateY;
				itemDef.spriteScale = itemDef2.spriteScale;
				itemDef.groundActions = new String[] {null, null, "Take", null, null};
				itemDef.itemActions = new String[] {null, null, "Summon", null, "Drop"};
				return true;
			case 11987:
				itemDef.name = "Pet Nex";
				itemDef2 = ItemDefinition.forID(12458);
				itemDef.modelId = itemDef2.modelId;
				itemDef.spriteTranslateX = itemDef2.spriteTranslateX;
				itemDef.spriteYaw = itemDef2.spriteYaw;
				itemDef.spriteTranslateY = itemDef2.spriteTranslateY;
				itemDef.spriteScale = itemDef2.spriteScale;
				itemDef.groundActions = new String[] {null, null, "Take", null, null};
				itemDef.itemActions = new String[] {null, null, "Summon", null, "Drop"};
				return true;
			case 11986:
				itemDef.name = "Pet Jungle strykewyrm";
				itemDef2 = ItemDefinition.forID(12458);
				itemDef.modelId = itemDef2.modelId;
				itemDef.spriteTranslateX = itemDef2.spriteTranslateX;
				itemDef.spriteYaw = itemDef2.spriteYaw;
				itemDef.spriteTranslateY = itemDef2.spriteTranslateY;
				itemDef.spriteScale = itemDef2.spriteScale;
				itemDef.groundActions = new String[] {null, null, "Take", null, null};
				itemDef.itemActions = new String[] {null, null, "Summon", null, "Drop"};
				return true;
			case 11985:
				itemDef.name = "Pet Desert strykewyrm";
				itemDef2 = ItemDefinition.forID(12458);
				itemDef.modelId = itemDef2.modelId;
				itemDef.spriteTranslateX = itemDef2.spriteTranslateX;
				itemDef.spriteYaw = itemDef2.spriteYaw;
				itemDef.spriteTranslateY = itemDef2.spriteTranslateY;
				itemDef.spriteScale = itemDef2.spriteScale;
				itemDef.groundActions = new String[] {null, null, "Take", null, null};
				itemDef.itemActions = new String[] {null, null, "Summon", null, "Drop"};
				return true;
			case 11984:
				itemDef.name = "Pet Ice strykewyrm";
				itemDef2 = ItemDefinition.forID(12458);
				itemDef.modelId = itemDef2.modelId;
				itemDef.spriteTranslateX = itemDef2.spriteTranslateX;
				itemDef.spriteYaw = itemDef2.spriteYaw;
				itemDef.spriteTranslateY = itemDef2.spriteTranslateY;
				itemDef.spriteScale = itemDef2.spriteScale;
				itemDef.groundActions = new String[] {null, null, "Take", null, null};
				itemDef.itemActions = new String[] {null, null, "Summon", null, "Drop"};
				return true;
			case 11983:
				itemDef.name = "Pet Green dragon";
				itemDef2 = ItemDefinition.forID(12458);
				itemDef.modelId = itemDef2.modelId;
				itemDef.spriteTranslateX = itemDef2.spriteTranslateX;
				itemDef.spriteYaw = itemDef2.spriteYaw;
				itemDef.spriteTranslateY = itemDef2.spriteTranslateY;
				itemDef.spriteScale = itemDef2.spriteScale;
				itemDef.groundActions = new String[] {null, null, "Take", null, null};
				itemDef.itemActions = new String[] {null, null, "Summon", null, "Drop"};
				return true;
			case 11982:
				itemDef.name = "Pet Baby blue dragon";
				itemDef2 = ItemDefinition.forID(12458);
				itemDef.modelId = itemDef2.modelId;
				itemDef.spriteTranslateX = itemDef2.spriteTranslateX;
				itemDef.spriteYaw = itemDef2.spriteYaw;
				itemDef.spriteTranslateY = itemDef2.spriteTranslateY;
				itemDef.spriteScale = itemDef2.spriteScale;
				itemDef.groundActions = new String[] {null, null, "Take", null, null};
				itemDef.itemActions = new String[] {null, null, "Summon", null, "Drop"};
				return true;
			case 11981:
				itemDef.name = "Pet Blue dragon";
				itemDef2 = ItemDefinition.forID(12458);
				itemDef.modelId = itemDef2.modelId;
				itemDef.spriteTranslateX = itemDef2.spriteTranslateX;
				itemDef.spriteYaw = itemDef2.spriteYaw;
				itemDef.spriteTranslateY = itemDef2.spriteTranslateY;
				itemDef.spriteScale = itemDef2.spriteScale;
				itemDef.groundActions = new String[] {null, null, "Take", null, null};
				itemDef.itemActions = new String[] {null, null, "Summon", null, "Drop"};
				return true;
			case 11979:
				itemDef.name = "Pet Black dragon";
				itemDef2 = ItemDefinition.forID(12458);
				itemDef.modelId = itemDef2.modelId;
				itemDef.spriteTranslateX = itemDef2.spriteTranslateX;
				itemDef.spriteYaw = itemDef2.spriteYaw;
				itemDef.spriteTranslateY = itemDef2.spriteTranslateY;
				itemDef.spriteScale = itemDef2.spriteScale;
				itemDef.groundActions = new String[] {null, null, "Take", null, null};
				itemDef.itemActions = new String[] {null, null, "Summon", null, "Drop"};
				return true;
			case 14667:
				itemDef.name = "Zombie fragment";
				itemDef.modelId = ItemDefinition.forID(14639).modelId;
				return true;
			case 15182:
				itemDef.itemActions = new String[5];
				itemDef.itemActions[0] = "Bury";
				return true;
			case 15084:
				itemDef.itemActions = new String[5];
				itemDef.itemActions[0] = "Roll";
				itemDef.name = "Dice (up to 100)";
				itemDef2 = ItemDefinition.forID(15098);
				itemDef.modelId = itemDef2.modelId;
				itemDef.spriteTranslateX = itemDef2.spriteTranslateX;
				itemDef.spriteYaw = itemDef2.spriteYaw;
				itemDef.spriteTranslateY = itemDef2.spriteTranslateY;
				itemDef.spriteScale = itemDef2.spriteScale;
				return true;
			case 2996:
				itemDef.name = "Agility ticket";
				return true;
			case 5510:
			case 5512:
			case 5509:
				itemDef.itemActions = new String[] {"Fill", null, "Empty", "Check", null, null};
				return true;
			case 11998:
				itemDef.name = "Scimitar";
				itemDef.itemActions = new String[] {null, null, null, null, null, null};
				return true;
			case 11999:
				itemDef.name = "Scimitar";
				itemDef.itemActions = new String[] {null, null, null, null, null, null};
				itemDef.spriteScale = 700;
				itemDef.spriteRoll = 0;
				itemDef.spritePitch = 350;
				itemDef.modelId = 2429;
				itemDef.spriteYaw = itemDef.spriteTranslateX = 0;
				itemDef.stackable = true;
				itemDef.noteInfoId = 11998;
				itemDef.notedTemplateId = 799;
				return true;
			case 1389:
				itemDef.name = "Staff";
				itemDef.itemActions = new String[] {null, null, null, null, null, null};
				return true;
			case 1390:
				itemDef.name = "Staff";
				itemDef.itemActions = new String[] {null, null, null, null, null, null};
				return true;
			case 17401:
				itemDef.name = "Damaged Hammer";
				itemDef.itemActions = new String[] {null, null, null, null, null, null};
				return true;
			case 17402:
				itemDef.name = "Damaged Hammer";
				itemDef.itemActions = new String[] {null, null, null, null, null, null};
				itemDef.spriteScale = 760;
				itemDef.spriteRoll = 28;
				itemDef.spritePitch = 552;
				itemDef.modelId = 2429;
				itemDef.spriteYaw = itemDef.spriteTranslateX = 0;
				itemDef.stackable = true;
				itemDef.noteInfoId = 17401;
				itemDef.notedTemplateId = 799;
				return true;
			case 15009:
				itemDef.name = "Gold Ring";
				itemDef.itemActions = new String[] {null, null, null, null, null, null};
				return true;
			case 15010:
				itemDef.modelId = 2429;
				itemDef.name = "Gold Ring";
				itemDef.itemActions = new String[] {null, null, null, null, null, null};
				itemDef.spriteScale = 760;
				itemDef.spriteRoll = 28;
				itemDef.spritePitch = 552;
				itemDef.spriteYaw = itemDef.spriteTranslateX = 0;
				itemDef.stackable = true;
				itemDef.noteInfoId = 15009;
				itemDef.notedTemplateId = 799;
				return true;

			case 11884:
				itemDef.itemActions = new String[] {"Open", null, null, null, null, null};
				return true;
			case 15262:
				itemDef.itemActions = new String[5];
				itemDef.itemActions[0] = "Open";
				itemDef.itemActions[2] = "Open-All";
				return true;
			case 4155:
				itemDef.name = "Slayer gem";
				itemDef.itemActions = new String[] {"Activate", null, "Current-task", "Social-Slayer", "Destroy"};
				return true;
			case 43666:
				itemDef.name = "Slayer tablet";
				itemDef.stackable = true;
				break;
			case 13653:
				itemDef.name = "Energy fragment";
				return true;
			case 292:
				itemDef.name = "Ingredients book";
				return true;
			case 14501:
				itemDef.modelId = 44574;
				itemDef.primaryMaleModel = 43693;
				itemDef.primaryFemaleModel = 43693;
				return true;
			case 19111:
				itemDef.name = "TokHaar-Kal";
				itemDef.value = 60000;
				itemDef.primaryMaleModel = 62582;
				itemDef.primaryFemaleModel = 62582;
				itemDef.groundActions = new String[5];
				itemDef.groundActions[2] = "Take";
				itemDef.spriteTranslateX = -4;
				itemDef.modelId = 62592;
				itemDef.stackable = false;
				itemDef.description = "A cape made of ancient, enchanted rocks.";
				itemDef.spriteScale = 2086;
				itemDef.itemActions = new String[5];
				itemDef.itemActions[1] = "Wear";
				itemDef.itemActions[4] = "Drop";
				itemDef.spriteYaw = 0;
				itemDef.spritePitch = 533;
				itemDef.spriteRoll = 333;
				return true;
			case 13262:
				ItemDefinition d = ItemDefinition.forID(42954);
				itemDef.oldschool = true;
				itemDef.osrs = true;
				itemDef.itemActions = new String[5];
				itemDef.itemActions[1] = "Wear";
				itemDef.originalModelColors = d.originalModelColors;
				itemDef.modifiedModelColors = d.modifiedModelColors;
				itemDef.modelId = d.modelId;// inventory/drop model
				itemDef.primaryMaleModel = d.primaryMaleModel;
				itemDef.primaryFemaleModel = d.primaryFemaleModel;
				itemDef.spriteScale = d.spriteScale;// Model Zoom
				itemDef.spritePitch = d.spritePitch;// Model Rotation1
				itemDef.spriteRoll = d.spriteRoll;// Model Rotation2
				itemDef.spriteTranslateY = d.spriteTranslateY;// Model Offset 1
				itemDef.spriteTranslateX = d.spriteTranslateX;// model Offset 2
				itemDef.spriteYaw = d.spriteYaw;
				itemDef.setByte154(d.getOrigByte154());
				itemDef.setByte205(d.getOrigByte205());
				itemDef.name = "Dragon Defender";
				itemDef.description = "A pointy off-hand knife.";
				return true;
			case 995:
				itemDef.name = "Coins";
				itemDef.itemActions = new String[5];
				itemDef.itemActions[4] = "Drop";
				itemDef.itemActions[3] = "Add-to-pouch";
				return true;
			
			case 17291:
				itemDef.name = "Blood necklace";
				itemDef.itemActions = new String[] {null, "Wear", null, null, null, null};
				itemDef.value = 70_000;
				return true;

			case 6199:
				itemDef.name = "Mystery Box";
				itemDef.itemActions = new String[5];
				itemDef.itemActions[0] = "Open";
				return true;
			case 15501:
				itemDef.name = "Legendary Mystery Box";
				itemDef.itemActions = new String[5];
				itemDef.itemActions[0] = "Open";
				return true;
			case 996:
			case 997:
			case 998:
			case 999:
			case 1000:
			case 1001:
			case 1002:
			case 1003:
			case 1004:
				itemDef.name = "Coins";
				return true;

			case 14017:
				itemDef.name = "Brackish blade";
				itemDef.spriteScale = 1488;
				itemDef.spritePitch = 276;
				itemDef.spriteRoll = 1580;
				itemDef.spriteTranslateY = 1;
				itemDef.groundActions = new String[] {null, null, "Take", null, null};
				itemDef.itemActions = new String[] {null, "Wield", null, null, "Drop"};
				itemDef.modelId = 64593;
				itemDef.primaryMaleModel = 64704;
				itemDef.secondaryFemaleModel = 64704;
				return true;

			case 14019:
				itemDef.modelId = 65262;
				itemDef.name = "Max Cape";
				itemDef.description = "A cape worn by those who've achieved 99 in all skills.";
				itemDef.spriteScale = 1385;
				itemDef.spriteTranslateX = 0;
				itemDef.spriteTranslateY = 24;
				itemDef.spritePitch = 279;
				itemDef.spriteRoll = 948;
				itemDef.primaryMaleModel = 65300;
				itemDef.primaryFemaleModel = 65322;
				itemDef.groundActions = new String[5];
				itemDef.groundActions[2] = "Take";
				itemDef.itemActions = new String[5];
				itemDef.itemActions[1] = "Wear";
				return true;
			case 14020:
				itemDef.name = "Veteran hood";
				itemDef.description = "A hood worn by Chivalry's veterans.";
				itemDef.spriteScale = 760;
				itemDef.spritePitch = 11;
				itemDef.spriteRoll = 81;
				itemDef.spriteTranslateX = 1;
				itemDef.spriteTranslateY = -3;
				itemDef.groundActions = new String[] {null, null, "Take", null, null};
				itemDef.itemActions = new String[] {null, "Wear", null, null, "Drop"};
				itemDef.modelId = 65271;
				itemDef.primaryMaleModel = 65289;
				itemDef.primaryFemaleModel = 65314;
				return true;
			case 14021:
				itemDef.modelId = 65261;
				itemDef.name = "Veteran Cape";
				itemDef.description = "A cape worn by Chivalry's veterans.";
				itemDef.spriteScale = 760;
				itemDef.spriteTranslateX = 0;
				itemDef.spriteTranslateY = 24;
				itemDef.spritePitch = 279;
				itemDef.spriteRoll = 948;
				itemDef.primaryMaleModel = 65305;
				itemDef.primaryFemaleModel = 65318;
				itemDef.groundActions = new String[5];
				itemDef.groundActions[2] = "Take";
				itemDef.itemActions = new String[5];
				itemDef.itemActions[1] = "Wear";
				return true;
			case 14022:
				itemDef.modelId = 65270;
				itemDef.name = "Completionist Cape";
				itemDef.description = "We'd pat you on the back, but this cape would get in the way.";
				itemDef.spriteScale = 1385;
				itemDef.spriteTranslateX = 0;
				itemDef.spriteTranslateY = 24;
				itemDef.spritePitch = 279;
				itemDef.spriteRoll = 948;
				itemDef.primaryMaleModel = 65297;
				itemDef.primaryFemaleModel = 65297;
				itemDef.groundActions = new String[5];
				itemDef.groundActions[2] = "Take";
				itemDef.itemActions = new String[5];
				itemDef.itemActions[1] = "Wear";
				return true;
			case 9666:
			case 11814:
			case 11816:
		
			case 11820:
			case 11822:
			case 11824:
			case 11826:
			case 11828:
			case 11830:
			case 11832:
			case 11834:
			case 11836:
		
			case 11840:
			case 11842:
			case 11844:
			//case 11846:
	//		case 11848:
	//		case 11850:
		//	case 11852:
		//	case 11854:
		//	case 11856:
		case 11858:
			case 11860:
			case 11862:
			case 11864:
			case 11866:
			case 11868:
			case 11870:
			case 11874:
			case 11876:
			case 11878:
			case 11882:
			case 11886:
			case 11890:
			case 11894:
			case 11898:
			case 11902:
			case 11904:
			case 11906:
			case 11926:
			case 11928:
			case 11930:
			case 11938:
			case 11942:
			case 11944:
			case 11946:
			case 14525:
			case 14527:
			case 14529:
			case 14531:
			case 19588:
			case 19592:
			case 19596:
			case 11908:
			case 11910:
			case 11912:
			case 11914:
			case 11916:
			case 11618:
			case 11920:
			case 11922:
			case 11924:
			case 11960:
			case 11962:
			case 11967:
			case 19586:
			case 19584:
			case 19590:
			case 19594:
			case 19598:
				itemDef.itemActions = new String[5];
				itemDef.itemActions[0] = "Open";
				return true;
				//case 11846:
				//		case 11848:
				//		case 11850:
					//	case 11852:
					//	case 11854:
					//	case 11856:
			case 11846:
				  ItemDefinition gadder2 = ItemDefinition.forID(42881);
					itemDef.cloneFrom(gadder2);
					itemDef.oldschool = true;
					itemDef.osrs = true;
				itemDef.itemActions = new String[5];
				itemDef.itemActions[0] = "Open";
				return true;
			case 11848:
				  ItemDefinition set22 = ItemDefinition.forID(42877);
					itemDef.cloneFrom(set22);
					itemDef.oldschool = true;
					itemDef.osrs = true;
				itemDef.itemActions = new String[5];
				itemDef.itemActions[0] = "Open";
				return true;
			case 11850:
				  ItemDefinition set34 = ItemDefinition.forID(42873);
					itemDef.cloneFrom(set34);
					itemDef.oldschool = true;
					itemDef.osrs = true;
				itemDef.itemActions = new String[5];
				itemDef.itemActions[0] = "Open";
				return true;
			case 11852:
				  ItemDefinition set390 = ItemDefinition.forID(42883);
					itemDef.cloneFrom(set390);
					itemDef.oldschool = true;
					itemDef.osrs = true;
				itemDef.itemActions = new String[5];
				itemDef.itemActions[0] = "Open";
				return true;
			case 11854:
				  ItemDefinition set512 = ItemDefinition.forID(42879);
					itemDef.cloneFrom(set512);
					itemDef.oldschool = true;
					itemDef.osrs = true;
				itemDef.itemActions = new String[5];
				itemDef.itemActions[0] = "Open";
				return true;
			case 11856:
				  ItemDefinition se5t12 = ItemDefinition.forID(42875);
					itemDef.cloneFrom(se5t12);
					itemDef.oldschool = true;
					itemDef.osrs = true;
				itemDef.itemActions = new String[5];
				itemDef.itemActions[0] = "Open";
				return true;
			
			case 14003:
				itemDef.name = "Robin hood hat";
				itemDef.modelId = 3021;
				itemDef.originalModelColors = new int[3];
				itemDef.modifiedModelColors = new int[3];
				itemDef.originalModelColors[0] = 15009;
				itemDef.modifiedModelColors[0] = 30847;
				itemDef.originalModelColors[1] = 17294;
				itemDef.modifiedModelColors[1] = 32895;
				itemDef.originalModelColors[2] = 15252;
				itemDef.modifiedModelColors[2] = 30847;
				itemDef.spriteScale = 650;
				itemDef.spritePitch = 2044;
				itemDef.spriteRoll = 256;
				itemDef.spriteTranslateX = -3;
				itemDef.spriteTranslateY = -5;
				itemDef.primaryMaleModel = 3378;
				itemDef.primaryFemaleModel = 3382;
				itemDef.primaryMaleHeadPiece = 3378;
				itemDef.primaryFemaleHeadPiece = 3382;
				itemDef.groundActions = new String[5];
				itemDef.groundActions[2] = "Take";
				itemDef.itemActions = new String[5];
				itemDef.itemActions[1] = "Wear";
				itemDef.itemActions[4] = "Drop";
				return true;

			case 20000:
				itemDef.itemActions = new String[5];
				itemDef.itemActions[1] = "Wear";
				itemDef.itemActions[4] = "Drop";
				itemDef.modelId = 53835;
				itemDef.name = "Steadfast boots";
				itemDef.spriteScale = 900;
				itemDef.spritePitch = 165;
				itemDef.spriteRoll = 99;
				itemDef.spriteTranslateX = 3;
				itemDef.spriteTranslateY = -7;
				itemDef.primaryMaleModel = 53327;
				itemDef.primaryFemaleModel = 53643;
				itemDef.description = "A pair of Steadfast boots.";
				itemDef.value = 58_000;
				return true;

			case 20001:
				itemDef.itemActions = new String[5];
				itemDef.itemActions[1] = "Wear";
				itemDef.itemActions[4] = "Drop";
				itemDef.modelId = 53828;
				itemDef.name = "Glaiven boots";
				itemDef.spriteScale = 900;
				itemDef.spritePitch = 165;
				itemDef.spriteRoll = 99;
				itemDef.spriteTranslateX = 3;
				itemDef.spriteTranslateY = -7;
				itemDef.primaryFemaleModel = 53309;
				itemDef.primaryMaleModel = 53309;
				itemDef.description = "A pair of Glaiven boots.";
				itemDef.value = 58_000;
				return true;

			case 20002:
				itemDef.itemActions = new String[5];
				itemDef.itemActions[1] = "Wear";
				itemDef.itemActions[4] = "Drop";
				itemDef.description = "A pair of Ragefire boots.";
				itemDef.modelId = 53897;
				itemDef.name = "Ragefire boots";
				itemDef.spriteScale = 900;
				itemDef.spritePitch = 165;
				itemDef.spriteRoll = 99;
				itemDef.spriteTranslateX = 3;
				itemDef.spriteTranslateY = -7;
				itemDef.primaryMaleModel = 53330;
				itemDef.primaryFemaleModel = 53651;
				itemDef.value = 58_000;
				return true;

			case 14018:
				itemDef.modelId = 5324;
				itemDef.name = "Ornate katana";
				itemDef.spriteScale = 2025;
				itemDef.spriteRoll = 593;
				itemDef.spritePitch = 2040;
				itemDef.spriteTranslateX = 5;
				itemDef.spriteTranslateY = 1;
				itemDef.value = 50000;
				itemDef.members = true;
				itemDef.primaryMaleModel = 5324;
				itemDef.primaryFemaleModel = 5324;
				itemDef.itemActions = new String[5];
				itemDef.itemActions[1] = "Wield";
				itemDef.itemActions[4] = "Destroy";
				itemDef.value = 72_000;
				break;
			case 14008:
				itemDef.modelId = 62714;
				itemDef.name = "Torva full helm";
				itemDef.description = "Torva full helm";
				itemDef.spriteScale = 672;
				itemDef.spritePitch = 85;
				itemDef.spriteRoll = 1867;
				itemDef.spriteTranslateX = 0;
				itemDef.spriteTranslateY = -3;
				itemDef.primaryMaleModel = 62738;
				itemDef.primaryFemaleModel = 62754;
				itemDef.groundActions = new String[5];
				itemDef.groundActions[2] = "Take";
				itemDef.itemActions = new String[5];
				itemDef.itemActions[1] = "Wear";
				itemDef.itemActions[2] = "Check-charges";
				itemDef.itemActions[4] = "Drop";
				itemDef.primaryMaleHeadPiece = 62729;
				itemDef.primaryFemaleHeadPiece = 62729;
				itemDef.value = 75_000;
				break;
			case 14009:
				itemDef.modelId = 62699;
				itemDef.name = "Torva platebody";
				itemDef.description = "Torva platebody";
				itemDef.spriteScale = 1506;
				itemDef.spritePitch = 473;
				itemDef.spriteRoll = 2042;
				itemDef.spriteTranslateX = 0;
				itemDef.spriteTranslateY = 0;
				itemDef.primaryMaleModel = 62746;
				itemDef.primaryFemaleModel = 62762;
				itemDef.groundActions = new String[5];
				itemDef.groundActions[2] = "Take";
				itemDef.itemActions = new String[5];
				itemDef.itemActions[1] = "Wear";
				itemDef.itemActions[2] = "Check-charges";
				itemDef.itemActions[4] = "Drop";
				itemDef.value = 75_000;
				break;

			case 14010:
				itemDef.modelId = 62701;
				itemDef.name = "Torva platelegs";
				itemDef.description = "Torva platelegs";
				itemDef.spriteScale = 1740;
				itemDef.spritePitch = 474;
				itemDef.spriteRoll = 2045;
				itemDef.spriteTranslateX = 0;
				itemDef.spriteTranslateY = -5;
				itemDef.primaryMaleModel = 62743;
				itemDef.primaryFemaleModel = 62760;
				itemDef.groundActions = new String[5];
				itemDef.groundActions[2] = "Take";
				itemDef.itemActions = new String[5];
				itemDef.itemActions[1] = "Wear";
				itemDef.itemActions[2] = "Check-charges";
				itemDef.itemActions[4] = "Drop";
				itemDef.value = 75_000;
				return true;

			case 14011:
				itemDef.modelId = 62693;
				itemDef.name = "Pernix cowl";
				itemDef.description = "Pernix cowl";
				itemDef.spriteScale = 800;
				itemDef.spritePitch = 532;
				itemDef.spriteRoll = 14;
				itemDef.spriteTranslateX = -1;
				itemDef.spriteTranslateY = 1;
				itemDef.primaryMaleModel = 62739;
				itemDef.primaryFemaleModel = 62756;
				itemDef.groundActions = new String[5];
				itemDef.groundActions[2] = "Take";
				itemDef.itemActions = new String[5];
				itemDef.itemActions[1] = "Wear";
				itemDef.itemActions[2] = "Check-charges";
				itemDef.itemActions[4] = "Drop";
				itemDef.primaryMaleHeadPiece = 62731;
				itemDef.primaryFemaleHeadPiece = 62727;
				itemDef.originalModelColors = new int[2];
				itemDef.modifiedModelColors = new int[2];
				itemDef.originalModelColors[0] = 4550;
				itemDef.modifiedModelColors[0] = 1;
				itemDef.originalModelColors[1] = 4540;
				itemDef.modifiedModelColors[1] = 1;
				itemDef.value = 75_000;
				return true;

			case 14012:
				itemDef.modelId = 62709;
				itemDef.name = "Pernix body";
				itemDef.description = "Pernix body";
				itemDef.spriteScale = 1378;
				itemDef.spritePitch = 485;
				itemDef.spriteRoll = 2042;
				itemDef.spriteTranslateX = -1;
				itemDef.spriteTranslateY = 7;
				itemDef.primaryMaleModel = 62744;
				itemDef.primaryFemaleModel = 62765;
				itemDef.groundActions = new String[5];
				itemDef.groundActions[2] = "Take";
				itemDef.itemActions = new String[5];
				itemDef.itemActions[1] = "Wear";
				itemDef.itemActions[2] = "Check-charges";
				itemDef.itemActions[4] = "Drop";
				itemDef.value = 75_000;
				return true;

			case 14013:
				itemDef.modelId = 62695;
				itemDef.name = "Pernix chaps";
				itemDef.description = "Pernix chaps";
				itemDef.spriteScale = 1740;
				itemDef.spritePitch = 504;
				itemDef.spriteRoll = 0;
				itemDef.spriteTranslateX = 4;
				itemDef.spriteTranslateY = 3;
				itemDef.primaryMaleModel = 62741;
				itemDef.primaryFemaleModel = 62757;
				itemDef.groundActions = new String[5];
				itemDef.groundActions[2] = "Take";
				itemDef.itemActions = new String[5];
				itemDef.itemActions[1] = "Wear";
				itemDef.itemActions[2] = "Check-charges";
				itemDef.itemActions[4] = "Drop";
				itemDef.value = 75_000;
				return true;
			case 14014:
				itemDef.modelId = 62710;
				itemDef.name = "Virtus mask";
				itemDef.description = "Virtus mask";
				itemDef.spriteScale = 928;
				itemDef.spritePitch = 406;
				itemDef.spriteRoll = 2041;
				itemDef.spriteTranslateX = 1;
				itemDef.spriteTranslateY = -5;
				itemDef.primaryMaleModel = 62736;
				itemDef.primaryFemaleModel = 62755;
				itemDef.groundActions = new String[5];
				itemDef.groundActions[2] = "Take";
				itemDef.itemActions = new String[5];
				itemDef.itemActions[1] = "Wear";
				itemDef.itemActions[2] = "Check-charges";
				itemDef.itemActions[4] = "Drop";
				itemDef.primaryMaleHeadPiece = 62728;
				itemDef.primaryFemaleHeadPiece = 62728;
				itemDef.value = 75_000;
				return true;

			case 14015:
				itemDef.modelId = 62704;
				itemDef.name = "Virtus robe top";
				itemDef.description = "Virtus robe top";
				itemDef.spriteScale = 1122;
				itemDef.spritePitch = 488;
				itemDef.spriteRoll = 3;
				itemDef.spriteTranslateX = 1;
				itemDef.spriteTranslateY = 0;
				itemDef.primaryMaleModel = 62748;
				itemDef.primaryFemaleModel = 62764;
				itemDef.groundActions = new String[5];
				itemDef.groundActions[2] = "Take";
				itemDef.itemActions = new String[5];
				itemDef.itemActions[1] = "Wear";
				itemDef.itemActions[2] = "Check-charges";
				itemDef.itemActions[4] = "Drop";
				itemDef.value = 75_000;
				return true;

			case 14016:
				itemDef.modelId = 62700;
				itemDef.name = "Virtus robe legs";
				itemDef.description = "Virtus robe legs";
				itemDef.spriteScale = 1740;
				itemDef.spritePitch = 498;
				itemDef.spriteRoll = 2045;
				itemDef.spriteTranslateX = -1;
				itemDef.spriteTranslateY = 4;
				itemDef.primaryMaleModel = 62742;
				itemDef.primaryFemaleModel = 62758;
				itemDef.groundActions = new String[5];
				itemDef.groundActions[2] = "Take";
				itemDef.itemActions = new String[5];
				itemDef.itemActions[1] = "Wear";
				itemDef.itemActions[2] = "Check-charges";
				itemDef.itemActions[4] = "Drop";
				itemDef.value = 75_000;
				return true;

			case 26636: // Overload (4)
			case 26637: // Overload (3)
			case 26638: // Overload (2)
			case 26639: // Overload (1)
				int index = 26639 - itemDef.id;
				toNote(itemDef, 15335 - index);
				return true;

			case 26612: // Extreme attack (4)
			case 26613:
			case 26614:
			case 26615:
			case 26616: // Extreme strength (4)
			case 26617:
			case 26618:
			case 26619:
			case 26620: // Extreme defence (4)
			case 26621:
			case 26622:
			case 26623:
			case 26624: // Extreme magic (4)
			case 26625:
			case 26626:
			case 26627:
			case 26628: // Extreme ranging (4)
			case 26629:
			case 26630:
			case 26631:
				index = 26631 - itemDef.id;
				toNote(itemDef, 15327 - index);
				return true;

			case 26632: // Super prayer (4)
			case 26633:
			case 26634:
			case 26635:
				index = 26635 - itemDef.id;
				toNote(itemDef, 15331 - index);
				return true;

			case 26608: // Super antifire (4)
			case 26609:
			case 26610:
			case 26611:
				index = 26611 - itemDef.id;
				toNote(itemDef, 15307 - index);
				return true;

		}

		if (itemDef.primaryMaleModel == 5409 || itemDef.primaryFemaleModel == 5409) {
			return true;
		}
		return false;
	}

	private static void toNote(ItemDefinition itemDef, int origId) {
		itemDef.itemActions = null;
		itemDef.notedTemplateId = 799;
		itemDef.noteInfoId = origId;

		ItemDefinition definition = ItemDefinition.forID(origId);
		itemDef.name = definition.name;
		itemDef.description = "Swap this note at any bank for the equivalent item.";
		itemDef.value = definition.value;
	}

}
