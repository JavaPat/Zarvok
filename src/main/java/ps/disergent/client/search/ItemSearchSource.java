package ps.disergent.client.search;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Supplier;

import ps.disergent.client.Signlink;

/**
 * Created by Ryley Kimmel on 6/22/2017.
 */
public enum ItemSearchSource {
	CACHE(() -> {
		Map<String, List<Integer>> definitions = new LinkedHashMap<>();
		// TODO:
		return definitions;
	}),

	NAME_MAPPING(() -> {
		Map<String, List<Integer>> definitions = new LinkedHashMap<>();
		Path path = Paths.get(Signlink.findcachedir(), "media", "names.txt");

		List<String> lines;
		try {
			lines = Files.readAllLines(path);
		} catch (IOException cause) {
			throw new UncheckedIOException(cause.getMessage(), cause);
		}

		for (String line : lines) {
			String[] parts = line.split(":");
			String name = parts[0];
			int id = Integer.valueOf(parts[1]);

			definitions.computeIfAbsent(name, __ -> new ArrayList<>()).add(id);
		}

		return definitions;
	});

	private final Map<String, List<Integer>> definitions;

	ItemSearchSource(Supplier<Map<String, List<Integer>>> definitions) {
		this.definitions = definitions.get();
	}

	public Map<String, List<Integer>> getDefinitions() {
		return definitions;
	}
}
