package ps.disergent.client.search;

import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Predicate;

import ps.disergent.client.ItemDefinition;

public final class ItemSearch {

	private final ItemSearchSource source;

	private final String term;

	private final int capacity;

	private final Predicate<ItemDefinition> filter;

	private int size;

	public ItemSearch(ItemSearchSource source, String term, int capacity, Predicate<ItemDefinition> filter) {
		this.source = source;
		this.term = term;
		this.capacity = capacity;
		this.filter = filter;
	}

	public Set<Integer> results() {
		Set<Integer> items = new HashSet<>();
		if (term.isEmpty()) { // No search term, no results.
			return items;
		}

		main:
		for (Map.Entry<String, List<Integer>> entry : source.getDefinitions().entrySet()) {
			String name = entry.getKey();
			List<Integer> definitions = entry.getValue();

			if (name.toLowerCase().contains(term.toLowerCase())) {
				for (int id : definitions) {
					ItemDefinition definition = ItemDefinition.forID(id);
					if (definition == null) {
						continue;
					}

					if (definition.name == null) {
						continue;
					}

					if (filter.test(definition)) {
						continue;
					}

					items.add(id);
					size = items.size();

					if (size == capacity) {
						break main;
					}
				}
			}
		}

		return items;
	}

	public int getCapacity() {
		return capacity;
	}

	public int getSize() {
		return size;
	}

}
