package ps.disergent.client;
// Decompiled by Jad v1.5.8f. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 


final class Item extends Renderable {

	public int ID;

	public int x;

	public int y;

	public int itemAmount;

	public Item() {
	}

	public final Model getRotatedModel() {
		ItemDefinition itemDef = ItemDefinition.forID(ID);
		return itemDef.method201(itemAmount);
	}
}
