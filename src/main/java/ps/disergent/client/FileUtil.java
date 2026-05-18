package ps.disergent.client;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public final class FileUtil {

	public static byte[] readAllBytes(String start, String... more) {
		Path path = Paths.get(start, more);

		try {
			if (Files.notExists(path)) {
				throw new IOException("Unable to find path at " + path);
			}

			return Files.readAllBytes(path);
		} catch (IOException cause) {
			throw new UncheckedIOException("Unable to read bytes from file: " + path, cause);
		}
	}

}
