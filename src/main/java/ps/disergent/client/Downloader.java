package ps.disergent.client;

import java.io.*;
import java.net.HttpURLConnection;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.net.URL;
import java.nio.file.*;
import java.nio.file.attribute.BasicFileAttributes;
import java.util.Enumeration;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import java.util.zip.ZipInputStream;

import static java.nio.file.FileVisitResult.CONTINUE;
import static java.nio.file.FileVisitResult.TERMINATE;

public final class Downloader {
	private static final String CACHE_PATH = Signlink.findcachedir();

	private static final String VERSION_FILE = CACHE_PATH + "versions.dat";

	public static void init() {
		try {
			for(CACHE_DOWNLOAD_FILES cacheFile : CACHE_DOWNLOAD_FILES.values()) {
				long CacheLocal = getLocalVersion(CACHE_DOWNLOAD_FILES.CACHE.identifier);
				long CacheRemote = getRemoteVersion(CACHE_DOWNLOAD_FILES.CACHE.link);
				if(CacheLocal != CacheRemote && CacheRemote != -1){
					updateFiles(CACHE_DOWNLOAD_FILES.CACHE);
					writeVersions(CacheRemote);
				}
				boolean exists = getLocalVersion(cacheFile.identifier) != -1;
				if (!exists) {
					updateFiles(cacheFile);
				}
			}
		} catch(Exception e) {
			e.printStackTrace();
		}
	}

	public static void updateFiles(CACHE_DOWNLOAD_FILES cacheFile) throws Exception {
		int total = cacheFile.file.length;
		int current = 1;
		for (String file : cacheFile.file) {
			downloadFile(cacheFile, file, current, total);
			if (file.endsWith(".zip")) {
				unzip(new File(Signlink.findcachedir() + file));
			}
			current++;
		}
	}

	public static void downloadFile(CACHE_DOWNLOAD_FILES cacheFile, String file, int current, int total) throws IOException {
		String fileURL = cacheFile.link;
		String downloadingText = Client.optimizeText(cacheFile.toString().toLowerCase());
		URL url = new URL(fileURL);
		HttpURLConnection httpConn = (HttpURLConnection) url.openConnection();
		httpConn.addRequestProperty("User-Agent", "Mozilla/5.0 (Windows NT 6.1; WOW64; rv:25.0) Gecko/20100101 Firefox/25.0");
		int responseCode = httpConn.getResponseCode();

		// always check HTTP response code first
		if (responseCode == HttpURLConnection.HTTP_OK) {
			// opens input stream from the HTTP connection
			InputStream inputStream = httpConn.getInputStream();
			String saveFilePath = Signlink.findcachedir() + file;
			// opens an output stream to save into file
			FileOutputStream outputStream = new FileOutputStream(saveFilePath);

			int bytesRead = -1;
			byte[] buffer = new byte[4096];
			long startTime = System.currentTimeMillis();
			int downloaded = 0;
			long numWritten = 0;
			int length = httpConn.getContentLength();
			while ((bytesRead = inputStream.read(buffer)) != -1) {
				outputStream.write(buffer, 0, bytesRead);
				numWritten += bytesRead;
				downloaded += bytesRead;
				int percentage = (int)(((double)numWritten / (double)length) * 100D);
				int downloadSpeed = (int) ((downloaded / 1024) / (1 + ((System.currentTimeMillis() - startTime) / 1000)));
				String s = total > 1 ? "("+current+"/"+total+")" : "";
				drawLoadingText(percentage, "Downloading " + downloadingText + "" + s + ": " + percentage + "%");
			}

			//DebuggingRunnables.getMessageThread("cacheend").start();
			outputStream.close();
			inputStream.close();

		} else {
			System.out.println("download link replied HTTP code: " + responseCode);
		}
		httpConn.disconnect();
	}

	/**
	 * Gets the current version for the file.
	 *
	 * @param name
	 *            The file version string.
	 * @return The version.
	 */
	private static long getLocalVersion(String name) {
		BufferedReader br = null;

		try {
			File versionDir = new File(VERSION_FILE);

			if (!versionDir.exists()) {
				versionDir.createNewFile();
				return -1;
			}

			br = new BufferedReader(new FileReader(VERSION_FILE));

			String line;

			while ((line = br.readLine()) != null) {
				if (line.startsWith(name + " = ")) {
					long size = Long.parseLong(line.replace(name + " = ", ""));
					br.close();
					return size;
				}
			}
			br.close();
			return -1;
		} catch (Exception e) {
			return -1;
		}
	}

	/**
	 * Writes the versions into the version file.
	 *
	 * @param cacheVersion
	 *            The version of the cache.
	 */
	private static void writeVersions(long cacheVersion) {
		BufferedWriter writer = null;

		try {
			writer = new BufferedWriter(new FileWriter(VERSION_FILE));
			writer.write("CACHE_VER = " + cacheVersion);
			writer.close();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private static long getRemoteVersion(String url) {
		try {
			return ((HttpURLConnection) new URL(url).openConnection()).getContentLength();
		} catch (Exception e) {
			return -1;
		}
	}

	private static void drawLoadingText(int amount, String text) {
		Client.instance.drawLoadingText(amount, text);
	}

	private static void unzip(final File file) {
		try {
			InputStream in =  new BufferedInputStream(new FileInputStream(file));
			ZipInputStream zin = new ZipInputStream(in);
			ZipEntry e;
			while((e=zin.getNextEntry()) != null) {
				if(e.isDirectory()) {
					(new File(Signlink.findcachedir() + e.getName())).mkdir();
				} else {
					if (e.getName().equals(file.getName())) {
						unzipPartlyArchive(zin, file.getName());
						break;
					}
					File ff = new File(Signlink.findcachedir() + e.getName());
					ff.getParentFile().mkdirs();
					unzipPartlyArchive(zin, Signlink.findcachedir() + e.getName());
				}
			}
			zin.close();
			file.delete();
		} catch(Exception e) {
			e.printStackTrace();
		}
	}

	/**
	 * Unzips a partly archive
	 * @param zin	The zip inputstream
	 * @param s		The location of the zip file
	 * @throws IOException	The method can throw an IOException.
	 */
	private static void unzipPartlyArchive(ZipInputStream zin, String s) throws Exception {
		FileOutputStream out = new FileOutputStream(s);
		drawLoadingText(100, "Unpacking data..");
		byte [] b = new byte[1024];
		int len = 0;

		while ((len = zin.read(b)) != -1) {
			out.write(b,0,len);
		}
		out.close();
	}

	enum CACHE_DOWNLOAD_FILES {

		CACHE(new String[]{"maxcache1.zip"}, "CACHE_VER", "http://maxscape.net/maxcache1.zip"),
		;

		CACHE_DOWNLOAD_FILES(String[] file, String identifier, String link) {
			this.file = file;
			this.identifier = identifier;
			this.link = link;
		}

		private String[] file;
		private String identifier;
		private String link;
	}
}
