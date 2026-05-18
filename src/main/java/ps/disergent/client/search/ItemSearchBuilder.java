package ps.disergent.client.search;

import java.util.function.Predicate;

import ps.disergent.client.ItemDefinition;

public final class ItemSearchBuilder {
	private ItemSearchSource source = ItemSearchSource.CACHE;

	private String term;

	private int capacity = 30;

	private Predicate<ItemDefinition> filter = __ -> true;

	public ItemSearchBuilder source(ItemSearchSource source) {
		this.source = source;
		return this;
	}

	public ItemSearchBuilder term(String term) {
		this.term = term;
		return this;
	}

	public ItemSearchBuilder capacity(int capacity) {
		this.capacity = capacity;
		return this;
	}

	public ItemSearchBuilder filter(Predicate<ItemDefinition> filter) {
		this.filter = filter;
		return this;
	}

	public ItemSearch build() {
		if (term == null) {
			throw new NullPointerException("search term may not be null");
		}
		if (capacity < 1) {
			throw new IllegalArgumentException("capacity must be > 0");
		}
		if (filter == null) {
			throw new NullPointerException("filter may not be null");
		}
		if (source == null) {
			throw new NullPointerException("source may not be null");
		}
		return new ItemSearch(source, term, capacity, filter);
	}
}
