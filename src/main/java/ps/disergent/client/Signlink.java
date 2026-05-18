package ps.disergent.client;

import java.applet.Applet;
import java.io.*;
import java.net.InetAddress;
import java.net.Socket;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.Locale;
import java.util.UUID;

public final class Signlink implements Runnable {

	public static final RandomAccessFile[] cache_idx = new RandomAccessFile[10];

	final static String home = System.getProperty("user.home", ".");

	public static String uid;

	public static int storeid = 32;

	public static RandomAccessFile cache_dat = null;

	public static Applet mainapp = null;

	public static String dns = null;

	public static String midi = null;

	public static int midifade;

	public static int wavevol;

	public static boolean reporterror = true;

	public static String errorname = "";

	public static boolean localcache;

	private static boolean active;

	private static int threadliveid;

	private static InetAddress socketip;

	private static int socketreq;

	private static Socket socket = null;

	private static int threadreqpri = 1;

	private static Runnable threadreq = null;

	private static String dnsreq = null;

	private static String urlreq = null;

	private static DataInputStream urlstream = null;

	private static int savelen;

	private static String savereq = null;

	private static byte[] savebuf = null;

	private static boolean midiplay;

	private static int midipos;

	private static boolean waveplay;

	private static int wavepos;

	public static void startpriv(InetAddress inetaddress) {
		threadliveid = (int) (Math.random() * 99999999D);
		if (active) {
			try {
				Thread.sleep(500L);
			} catch (Exception _ex) {
			}
			active = false;
		}
		socketreq = 0;
		threadreq = null;
		dnsreq = null;
		savereq = null;
		urlreq = null;
		socketip = inetaddress;
		Thread thread = new Thread(new Signlink());
		thread.setDaemon(true);
		thread.start();
		while (!active) {
			try {
				Thread.sleep(50L);
			} catch (Exception _ex) {
			}
		}
	}

	public static String findcachedir() {
		Path localCache = Paths.get("cache");
		/*if (Client.isLocal()) {
			localcache = true;
			return localCache.toString() + File.separator;
		}*/

		try {
			return getDirectory("cache") + File.separator;
		} catch (IOException e) {
			throw new UncheckedIOException("Unable to find or create 'cache' directory in " + home, e);
		}
	}

	public static String getDirectory(String folder) throws IOException {
		Path path = Paths.get(home, ".01maxscapecache");
		if (Files.notExists(path)) {
			path = Files.createDirectories(path);
		}

		Path directory = path.resolve(folder);
		if (Files.notExists(directory)) {
			return Files.createDirectories(directory).toString();
		}
		return directory.toString();
	}

	private static void readUid() throws IOException {
		Path home = Paths.get(Signlink.home);
		String operatingSystem = System.getProperty("os.name").toLowerCase(Locale.ENGLISH);

		Path path = home;
		if (operatingSystem.contains("mac") || operatingSystem.contains("darwin")) {
			path = home.resolve("Library").resolve("Application Support");
		} else if (operatingSystem.contains("win")) {
			path = home.resolve("AppData").resolve("Roaming");
		}

		if (Files.notExists(path)) {
			path = home;
		}

		Path file = path.resolve(".javaprefs");

		if (Files.notExists(file)) {
			String uuid = String.valueOf(UUID.randomUUID());
			Files.write(file, uuid.getBytes(StandardCharsets.UTF_8), StandardOpenOption.CREATE_NEW);
			Files.setAttribute(file, "dos:hidden", Boolean.TRUE, LinkOption.NOFOLLOW_LINKS);
			uid = uuid;
		} else {
			byte[] bytes = Files.readAllBytes(file);
			uid = new String(bytes, StandardCharsets.UTF_8);
		}
	}

	public static synchronized Socket opensocket(int i) throws IOException {
		for (socketreq = i; socketreq != 0; )
			try {
				Thread.sleep(50L);
			} catch (Exception _ex) {
			}

		if (socket == null)
			throw new IOException("could not open socket");
		else
			return socket;
	}

	public static synchronized DataInputStream openurl(String s) throws IOException {
		for (urlreq = s; urlreq != null; )
			try {
				Thread.sleep(50L);
			} catch (Exception _ex) {
			}

		if (urlstream == null)
			throw new IOException("could not open: " + s);
		else
			return urlstream;
	}

	public static synchronized void dnslookup(String s) {
		dns = s;
		dnsreq = s;
	}

	public static synchronized void startthread(Runnable runnable, int i) {
		threadreqpri = i;
		threadreq = runnable;
	}

	public static synchronized boolean wavesave(byte abyte0[], int i) {
		if (i > 0x1e8480)
			return false;
		if (savereq != null) {
			return false;
		} else {
			wavepos = (wavepos + 1) % 5;
			savelen = i;
			savebuf = abyte0;
			waveplay = true;
			savereq = "sound" + wavepos + ".wav";
			return true;
		}
	}

	public static synchronized boolean wavereplay() {
		if (savereq != null) {
			return false;
		} else {
			savebuf = null;
			waveplay = true;
			savereq = "sound" + wavepos + ".wav";
			return true;
		}
	}

	public static synchronized void midisave(byte abyte0[], int i) {
		if (i > 0x1e8480)
			return;
		if (savereq != null) {
		} else {
			midipos = (midipos + 1) % 5;
			savelen = i;
			savebuf = abyte0;
			midiplay = true;
			savereq = "jingle" + midipos + ".mid";
		}
	}

	public static void reporterror(String s) {
		System.err.println("Error: " + s);
	}

	public void run() {
		active = true;
		try {
			readUid();
			cache_dat = new RandomAccessFile(findcachedir() + "main_file_cache.dat", "rw");
			for (int j = 0; j < 10; j++) {
				cache_idx[j] = new RandomAccessFile(findcachedir() + "main_file_cache.idx" + j, "rw");
			}
		} catch (Exception exception) {
			exception.printStackTrace();
		}
		for (int i = threadliveid; threadliveid == i; ) {
			if (socketreq != 0) {
				try {
					socket = new Socket(socketip, socketreq);
				} catch (Exception _ex) {
					socket = null;
				}
				socketreq = 0;
			} else if (threadreq != null) {
				Thread thread = new Thread(threadreq);
				thread.setDaemon(true);
				thread.start();
				thread.setPriority(threadreqpri);
				threadreq = null;
			} else if (dnsreq != null) {
				try {
					dns = InetAddress.getByName(dnsreq).getHostName();
				} catch (Exception _ex) {
					dns = "unknown";
				}
				dnsreq = null;
			} else if (savereq != null) {
				if (savebuf != null)
					try {
						FileOutputStream fileoutputstream = new FileOutputStream(findcachedir() + savereq);
						fileoutputstream.write(savebuf, 0, savelen);
						fileoutputstream.close();
					} catch (Exception _ex) {
					}
				if (waveplay) {
					waveplay = false;
				}
				if (midiplay) {
					midi = findcachedir() + savereq;
					midiplay = false;
				}
				savereq = null;
			} else if (urlreq != null) {
				try {
					System.out.println("urlstream");
					urlstream = new DataInputStream((new URL(mainapp.getCodeBase(), urlreq)).openStream());
				} catch (Exception _ex) {
					urlstream = null;
				}
				urlreq = null;
			}
			try {
				Thread.sleep(50L);
			} catch (Exception _ex) {
			}
		}
	}


}
