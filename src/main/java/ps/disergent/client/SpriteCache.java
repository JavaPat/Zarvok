package ps.disergent.client;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.Map;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;

/**
 * Created by Ryley Kimmel on 11/13/2016.
 */
public final class SpriteCache {

	private final Map<String, byte[]> spriteData = new HashMap<>();
	private final Map<String, Sprite> sprites = new HashMap<>();

	public void load(Path path) {
		try (ZipInputStream zipStream = new ZipInputStream(new ByteArrayInputStream(Files.readAllBytes(path)))) {
			ZipEntry entry;
			while ((entry = zipStream.getNextEntry()) != null) {
				byte[] data = extract(zipStream);
				Sprite sprite = new Sprite(data);
				String name = entry.getName().toLowerCase();

				if (!entry.isDirectory() && !name.contains("login")) {
					sprite.setTransparency(255, 255, 255);
				}

				if (!name.contains(".png")) {
					continue;
				}

				name = replaceLast(name, ".png", "");
				sprites.put(name, sprite);
				spriteData.put(name, data);
			}
		} catch (IOException cause) {
			throw new RuntimeException("Unable to load sprite cache!", cause);
		}
	}

	private byte[] extract(ZipInputStream is) throws IOException {
		ByteArrayOutputStream output = new ByteArrayOutputStream();
		byte[] buffer = new byte[1024];

		int total;
		while ((total = is.read(buffer)) != -1) {
			output.write(buffer, 0, total);
		}

		return output.toByteArray();
	}

	private String replaceLast(String string, String substring, String replacement) {
		int index = string.lastIndexOf(substring);
		if (index == -1) {
			return string;
		}
		return string.substring(0, index) + replacement + string.substring(index + substring.length());
	}

	public byte[] getData(String name) {
		byte[] data = spriteData.get(name);
		if (data == null) {
			throw new NullPointerException("Sprite for name: " + Signlink.findcachedir() + name + " does not exist!");
		}
		return data;
	}

	public Sprite get(int id) {
		return get(Integer.toString(id));
	}

	public Sprite get(String name) {
		Sprite sprite = sprites.get(name);
		if (sprite == null) {
			throw new NullPointerException("Sprite for name: " + Signlink.findcachedir() + name + " does not exist!");
		}
		return sprite;
	}

}
