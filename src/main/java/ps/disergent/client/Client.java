package ps.disergent.client;

import javax.imageio.ImageIO;

import ps.disergent.client.alert.AlertSystem;
import ps.disergent.client.gameframes.Gameframe;
import ps.disergent.client.gameframes.Gameframe317;
import ps.disergent.client.interfaces.*;
import ps.disergent.client.interfaces.clanchat.ClanChatMember;
import ps.disergent.client.interfaces.component.WidgetInitializer;
import ps.disergent.client.interfaces.component.button.ButtonWidget;
import ps.disergent.client.interfaces.component.button.CloseButtonWidget;
import ps.disergent.client.interfaces.component.button.HoverButtonWidget;
import ps.disergent.client.interfaces.component.model.ItemContainerWidget;
import ps.disergent.client.interfaces.component.spellbook.StandardSpellbookWidget;
import ps.disergent.client.search.ItemSearch;
import ps.disergent.client.search.ItemSearchBuilder;
import ps.disergent.client.search.ItemSearchSource;

import static ps.disergent.client.gameframes.Gameframe.CROWN_PATTERN;

import java.applet.AppletContext;
import java.awt.*;
import java.awt.datatransfer.DataFlavor;
import java.awt.event.KeyEvent;
import java.awt.image.BufferedImage;
import java.awt.image.DataBufferInt;
import java.io.*;
import java.net.InetAddress;
import java.net.Socket;
import java.net.URL;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.util.*;
import java.util.List;
import java.util.regex.Matcher;

public class Client extends RSApplet {

    public static AnimatedSprite animatedIcon1 = new AnimatedSprite(
            Signlink.findcachedir() + "icongif.gif"
    );

    // this assumes that u have icongif.gif in ur cache folder
    // then

    public static final int MESSAGE_FRIEND_ACTION = 639;

    public boolean debug;

    private static World world;

    private final ScreenFade screenFade = new ScreenFade();

    public static final int[] experienceForLevels;
 
    static final int[][] VALID_COLORS = {{6798, 107, 10283, 16, 4797, 7744, 5799, 4634, 33697, 22433, 2983, 54193},
            {8741, 12, 64030, 43162, 7735, 8404, 1701, 38430, 24094, 10153, 56621, 4783, 1341, 16578, 35003, 25239},
            {25238, 8742, 12, 64030, 43162, 7735, 8404, 1701, 38430, 24094, 10153, 56621, 4783, 1341, 16578, 35003},
            {4626, 11146, 6439, 12, 4758, 10270}, {4550, 4537, 5681, 5673, 5790, 6806, 8076, 4574}};

    static final int[] anIntArray1204 = {9104, 10275, 7595, 3610, 7975, 8526, 918, 38802, 24466, 10145, 58654, 5027,
            1457, 16565, 34991, 25486};

    private static final long serialVersionUID = 5707517957054703648L;

    private final static int SHADOW_SPEED = 1;

    private static final SpriteCache sprites = new SpriteCache();

    private static final String validUserPassChars = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789!\"\243$%^&*()-_=+[{]};:'@#~,<.>/?\\| ";

    public static int npcBits = 18;

    public static Client instance;

    public static int spellID = 0;

    public static Player myPlayer;

    public static boolean loggedIn;

    public static int loopCycle;

    public static int BIT_MASKS[];

    public static int anInt1290;

    public static int[] fullScreenTextureArray;

    public static long lastLogin = System.currentTimeMillis();

    static int portOff;

    static boolean clientData;

    private static int anInt849;

    private static int anInt854;

    private static int anInt924;

    private static int nodeID = 10;

    private static boolean membersServer = true;

    private static boolean lowMem;

    private static int anInt986;

    private static int anInt1005;

    private static int anInt1051;

    private static int anInt1097;

    private static boolean tabAreaAltered;

    private static ImageProducer aRSImageProducer_1109;

    private static int anInt1117;

    private static int anInt1134;

    private static int anInt1142;

    private static int anInt1155;

    private static boolean fpsOn;

    private static int anInt1175;

    private static int anInt1188;

    private static boolean newPlayer;

    private static int anInt1226;

    private static int anInt1288;

    static {
        experienceForLevels = new int[99];
        int i = 0;
        for (int j = 0; j < 99; j++) {
            int l = j + 1;
            int i1 = (int) ((double) l + 300D * Math.pow(2D, (double) l / 7D));
            i += i1;
            experienceForLevels[j] = i / 4;
        }
        BIT_MASKS = new int[32];
        i = 2;
        for (int k = 0; k < 32; k++) {
            BIT_MASKS[k] = i - 1;
            i += i;
        }
    }

    public final int[] currentStats;

    public final int[] chatTypes;

    public final String[] chatNames;

    public final String[] chatMessages;

    public final int[] anIntArray968;

    public final Decompressor[] decompressors;

    public final int[] maxStats;

    public final int[] anIntArray1045;

    public final int[] anIntArray1052;

    public final int[] anIntArray1057;

    public final Widget aClass9_1059;

    public final int[] tabInterfaceIDs = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1};

    public final Sprite[] modIcons;

    public final int[] anIntArray1229;

    public final int anInt1239 = 100;

    public final int[] currentExp;

    final int myPlayerIndex;

    private final int[] sideIconsX = {17, 49, 83, 114, 146, 180, 214, 16, 49, 82, 116, 148, 184, 216},
            sideIconsY = {9, 7, 7, 5, 2, 3, 7, 303, 306, 306, 302, 305, 303, 303, 303},
            sideIconsId = {0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13},
            sideIconsTab = {0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13};

    private final int[] chatRights;

    private final int[] anIntArray873;

    private final boolean[] aBooleanArray876;

    private final int maxPlayers;

    private final int[] anIntArray928;

    private final int[] anIntArray965 = {0xffff00, 0xff0000, 65280, 65535, 0xff00ff, 0xffffff};

    private final int[] anIntArray969;

    private final int anInt975;

    private final int[] anIntArray976;

    private final int[] anIntArray977;

    private final int[] anIntArray978;

    private final int[] anIntArray979;

    private final int[] anIntArray980;

    private final int[] anIntArray981;

    private final int[] anIntArray982;

    private final String[] aStringArray983;

    private final int[] anIntArray990;

    private final boolean aBoolean994;

    private final int[] anIntArray1030;

    private final int barFillColor;

    private final int[] anIntArray1065;

    private final int[] expectedCRCs;

    private final String[] atPlayerActions;

    private final boolean[] atPlayerArray;

    private final int[][][] anIntArrayArrayArray1129;

    private final int[] OBJECT_GROUPS = {0, 0, 0, 0, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 3};

    private final int[] anIntArray1203;

    private final int[] anIntArray1207;

    private final int[] anIntArray1241;

    private final int[] anIntArray1250;

    private final boolean rsAlreadyLoaded;

    public static ScreenMode frameMode = ScreenMode.FIXED;

    public int frameWidth = 765;

    public int frameHeight = 503;

    public int screenAreaWidth = 512;

    public int screenAreaHeight = 334;

    public boolean showChatComponents = true;

    public boolean showTabComponents = true;

    public boolean changeTabArea = frameMode != ScreenMode.FIXED;

    public boolean changeChatArea = frameMode != ScreenMode.FIXED;

    private int tabCount = 0;

    public boolean transparentTabArea = false;

    public MidiPlayer midiPlayer;

    public int midiVolume = 64;

    public StreamLoader mediaStreamLoader;

    public int rights;

    public String name;

    public String message;

    public String clanname;

    public int chatTypeView;

    public int clanChatMode;

    public int[] friendsNodeIDs;

    public NodeList[][][] groundArray;

    public Npc[] npcArray;

    public int npcCount;

    public int[] npcIndices;

    public String aString844;

    public String prayerBook;

    public int privateChatMode;

    public int gameChatMode;

    public int anInt855;

    public int openInterfaceID;

    public int myPrivilege;

    public Sprite mapFlag;

    public Sprite mapMarker;

    public static Sprite background;
    public static Sprite background2;

    public String reportAbuseInput;

    public boolean menuOpen;

    public String inputString;

    public Player[] playerArray;

    public int playerCount;

    public int[] playerIndices;

    public int anInt897;

    public int friendsCount;

    public int plane;

    public int anInt933;

    public int anInt934;

    public int anInt935;

    public long[] friendsListAsLongs;

    public int settings[];

    public int anInt988;

    public String amountOrNameInput;

    public List<Integer> walkableInterfaces = new ArrayList<>();

    public int anInt1021;

    public int loadingStage;

    public Sprite[] mapFunctions;

    public int baseX;

    public int baseY;

    public int dialogID;

    public int anInt1054;

    public OnDemandFetcher onDemandFetcher;

    public int anInt1071;

    public int[] anIntArray1072;

    public int[] anIntArray1073;

    public Sprite mapDotItem;

    public Sprite mapDotNPC;

    public Sprite mapDotPlayer;

    public Sprite mapDotFriend;

    public Sprite mapDotTeam;

    public Sprite mapDotClan;

    public Stream inStream;

    public int anInt1089;

    public int[] menuActionCmd2;

    public int[] menuActionCmd3;

    public int[] menuActionCmd4;

    public int[] menuActionID;

    public int[] menuActionCmd1;

    public String aString1121;

    public String inputTitle;

    public Sprite compass;

    public int anInt1132;

    public int menuActionRow;

    public Sprite[] aClass30_Sub2_Sub1_Sub1Array1140;

    public int energy;

    public ImageProducer tabAreaImageProducer;

    public ImageProducer aRSImageProducer_1164;

    public ImageProducer titleScreenImageProducer;

    public ImageProducer chatAreaImageProducer;

    public int minimapInt3;

    public int anInt1171;

    public String myUsername = "";

    public int reportAbuseInterfaceID;

    public int[] chatAreaPixels;

    public int[] tabAreaPixels;

    public int[] gameAreaOffsets;

    public int minimapInt1;

    public int invOverlayInterfaceID;

    public static Stream stream;

    public int splitPrivateChat;

    public Sprite mapBack;

    public String[] menuActionName;

    public int minimapInt2;

    public int anInt1210;

    public int anInt1211;

    public String promptInput;

    public int tabID;

    public int anInt1222;

    public boolean inputTaken;

    public int inputDialogState;

    public int tradeMode;

    public int anInt1254;

    public boolean messagePromptRaised;

    public int destX;

    public int destY;

    public Sprite minimapImage;

    public TextDrawingArea aTextDrawingArea_1273;

    public TextDrawingArea smallText;

    public TextDrawingArea regularText;

    public TextDrawingArea boldText;

    public TextDrawingArea aTextDrawingArea_1273_2;

    public TextDrawingArea smallText_2;

    public TextDrawingArea regularText_2;

    public TextDrawingArea boldText_2;

    public RSFont newSmallFont, newRegularFont, newBoldFont, newFancyFont;

    public RSFont newSmallFont_2, newRegularFont_2, newBoldFont_2, newFancyFont_2;

    public int backDialogID;

    public int anInt1279;

    public int publicChatMode;

    public int drawCount;

    public int fullscreenInterfaceID;

    public int anInt1044;// 377

    public int anInt1129;// 377

    public int anInt1315;// 377

    public int anInt1500;// 377

    public int anInt1501;// 377

    public int mapX;

    public int mapY;

    public Gameframe gameframe;

    public String Recruits = "";

    public String Corporals = "";

    public String Sergeants = "";

    public String Lieutenants = "";

    public String Captains = "";

    public String Generals = "";

    public String clanName = "";

    public long coinsInPouch = 0;

    public long lastCoinsInPouchChange = System.currentTimeMillis();

    public int tooltipHoverChildId;

    public int tooltipHoverX;

    public int tooltipHoverY;

    public int tooltipHoverLoopCycle;

    public int[] keybinds = new int[16];

    public boolean interfaceStrings;

    public boolean interfaceIds;

    public int currentActionMenu;

    public int gameframeHint;

    float LP = 0.0f;

    boolean canMute;

    boolean autoCast;

    int autocastId;

    int[] IDs = {1196, 1199, 1206, 1215, 1224, 1231, 1240, 1249, 1258, 1267, 1274, 1283, 1573, 1290, 1299, 1308, 1315,
            1324, 1333, 1340, 1349, 1358, 1367, 1374, 1381, 1388, 1397, 1404, 1583, 12038, 1414, 1421, 1430, 1437, 1446,
            1453, 1460, 1469, 15878, 1602, 1613, 1624, 7456, 1478, 1485, 1494, 1503, 1512, 1521, 1530, 1544, 1553, 1563,
            1593, 1635, 12426, 12436, 12446, 12456, 6004, 18471,
            /* Ancients */
            12940, 12988, 13036, 12902, 12862, 13046, 12964, 13012, 13054, 12920, 12882, 13062, 12952, 13000, 13070,
            12912, 12872, 13080, 12976, 13024, 13088, 12930, 12892, 13096,};

    int[] runeChildren = {1202, 1203, 1209, 1210, 1211, 1218, 1219, 1220, 1227, 1228, 1234, 1235, 1236, 1243, 1244,
            1245, 1252, 1253, 1254, 1261, 1262, 1263, 1270, 1271, 1277, 1278, 1279, 1286, 1287, 1293, 1294, 1295, 1302,
            1303, 1304, 1311, 1312, 1318, 1319, 1320, 1327, 1328, 1329, 1336, 1337, 1343, 1344, 1345, 1352, 1353, 1354,
            1361, 1362, 1363, 1370, 1371, 1377, 1378, 1384, 1385, 1391, 1392, 1393, 1400, 1401, 1407, 1408, 1410, 1417,
            1418, 1424, 1425, 1426, 1433, 1434, 1440, 1441, 1442, 1449, 1450, 1456, 1457, 1463, 1464, 1465, 1472, 1473,
            1474, 1481, 1482, 1488, 1489, 1490, 1497, 1498, 1499, 1506, 1507, 1508, 1515, 1516, 1517, 1524, 1525, 1526,
            1533, 1534, 1535, 1547, 1548, 1549, 1556, 1557, 1558, 1566, 1567, 1568, 1576, 1577, 1578, 1586, 1587, 1588,
            1596, 1597, 1598, 1605, 1606, 1607, 1616, 1617, 1618, 1627, 1628, 1629, 1638, 1639, 1640, 6007, 6008, 6011,
            8673, 8674, 12041, 12042, 12429, 12430, 12431, 12439, 12440, 12441, 12449, 12450, 12451, 12459, 12460,
            15881, 15882, 15885, 18474, 18475, 18478};

    private boolean clientCommandsEnabled = true;

    private int screenOpacity = 250;

    private int shadowDestination = 250;

    private int cameraZoom = 512;

    private ImageProducer leftFrame;

    private ImageProducer topFrame;

    private int ignoreCount;

    private long aLong824;

    private int[][] anIntArrayArray825;

    private int[] anIntArray828 = new int[32768];
    private int[] anIntArray829 = new int[32768];

    private volatile boolean aBoolean831;

    private Socket aSocket832;

    private int loginScreenState;

    private Stream aStream_834;

    private int anInt839;

    private int[] anIntArray840;

    private int anInt841;

    private int anInt842;

    private int anInt843;

    private Stream aStream_847;

    private boolean aBoolean848;

    private int[] anIntArray850;

    private int[] anIntArray851;

    private int[] anIntArray852;

    private int[] anIntArray853;

    private int xCameraPos;

    private int zCameraPos;

    private int yCameraPos;

	    private int yCameraCurve;
	
	    private int xCameraCurve;

    private boolean aBoolean872;

    private int weight;

    private volatile boolean drawFlames;

    private int unknownInt10;

    private int anInt886;

    private int anInt893;

    private int[] anIntArray894;

    private Stream[] aStreamArray895s;

    private int anInt896;

    private int anInt900;

    private int[][] anIntArrayArray901;

    private byte[] aByteArray912;

    private int anInt913;

    private int crossX;

    private int crossY;

    private int crossIndex;

    private int crossType;

    private long[] ignoreListAsLongs;

    private boolean loadingError;

    private int[][] anIntArrayArray929;

    private Sprite aClass30_Sub2_Sub1_Sub1_931;

    private Sprite aClass30_Sub2_Sub1_Sub1_932;

    private int anInt936;

    private int anInt937;

    private int anInt938;

    private int anInt945;

    private WorldController worldController;

    private Sprite[] sideIcons;

    private int menuScreenArea;

    private int menuOffsetX;

    private int menuOffsetY;

    private int menuWidth;

    private int menuHeight;

    private long aLong953;

    private boolean aBoolean954;

    private int currentSong;

    private volatile boolean drawingFlames;

    private int spriteDrawX;

    private int spriteDrawY;

    private boolean aBoolean972;

    private int anInt984;

    private int anInt985;

    private Sprite[] hitMarks;

    private int anInt989;

    private int localCameraX;

    private int localCameraY;

    private int anInt997;

    private int anInt998;

    private int anInt999;

    private ISAACRandomGen encryption;

    private Sprite multiOverlay;

    private int daysSinceLastLogin;

    private int pktSize;

    private int opCode;

    private int anInt1009;

    private int anInt1010;

    private int anInt1011;

    private NodeList aClass19_1013;

    private int anInt1014;

    private int anInt1015;

    private int anInt1016;

    private boolean aBoolean1017;

    private int anInt1022;

    private Sprite scrollBar1;

    private Sprite scrollBar2;

    private int anInt1026;

    private boolean aBoolean1031;

    private int anInt1036;

    private int anInt1037;

    private int loginFailures;

    private int anInt1039;

    private int anInt1040;

    private int anInt1041;

    private int anInt1046;

    private boolean aBoolean1047;

    private int anInt1048;

    private StreamLoader titleStreamLoader;

    private int anInt1055;

    private NodeList incompleteAnimables;

    private Sprite[] mapScenes;

    private int anInt1062;

    private int friendsListAction;

    private int mouseInvInterfaceIndex;

    private int lastActiveInvInterface;

    private int anInt1069;

    private int anInt1070;

    private boolean aBoolean1080;

    private String[] friendsList;

    private int modifiedInterfaceId;

    private int anInt1085;

    public int activeInterfaceType;

    private int anInt1087;

    private int anInt1088;

    private Sprite[] headIcons;

    private Sprite[] skullIcons;

    private Sprite[] headIconsHint;

    private int anInt1098;

    private int anInt1099;

    private int anInt1100;

    private int anInt1101;

    private int anInt1102;

    private int anInt1104;

    private ImageProducer aRSImageProducer_1107;

    private ImageProducer aRSImageProducer_1108;

    private ImageProducer aRSImageProducer_1110;

    private ImageProducer aRSImageProducer_1111;

    private ImageProducer aRSImageProducer_1112;

    private ImageProducer aRSImageProducer_1113;

    private ImageProducer aRSImageProducer_1114;

    private ImageProducer aRSImageProducer_1115;

    private int membersInt;

    private ImageProducer aRSImageProducer_1125;

    private int anInt1131;

    private int spellSelected;

    private int anInt1137;

    private int spellUsableOn;

    private String spellTooltip;

    private boolean aBoolean1141;

    private boolean dialogueOptionSelected;

    private Sprite[] crosses;

    private boolean musicEnabled;

    private int unreadMessages;

    private boolean dynamicMap;

    public boolean oriented;

    private int daysSinceRecovChange;

    private RSSocket socketStream;

    private int anInt1169;

    private String myPassword;

    private String myAuth = "";

    private boolean genericLoadingError;

    private NodeList aClass19_1179;

    private byte[][] aByteArrayArray1183;

    private int anInt1184;

    private int anInt1186;

    private int anInt1187;

    private int[] anIntArray1190 = new int[32768];

    private int[] anIntArray1191 = new int[32768];

    private int anInt1193;

    private Sprite mapBack2;

    private int anInt1213;

    private int[][][] tileHeights;

    private long aLong1215;

    private int loginScreenCursorPos;

    private boolean canEnterAuth;

    private long aLong1220;

    private int nextSong;

    private boolean songChanging;

    private CollisionMap[] aClass11Array1230;

    private int[] anIntArray1234;

    private int[] anIntArray1235;

    private int[] anIntArray1236;

    private int anInt1237;

    private int anInt1238;

    private boolean aBoolean1242;

    private int atInventoryLoopCycle;

    private int atInventoryInterface;

    private int atInventoryIndex;

    private int atInventoryInterfaceType;

    private byte[][] aByteArrayArray1247;

    private int anInt1249;

    private int anInt1251;

    private int anInt1253;

    private boolean welcomeScreenRaised;

    private byte[][][] tileFlags;

    private int prevSong;

    private int anInt1264;

    private int anInt1265;

    private String loginMessage1 = "";
    private String loginMessage2 = "";

    private int localX;

    private int localY;

    private int anInt1275;

    private int anInt1278;

    private int[] bigX;

    private int[] bigY;

    private int itemSelected;

    private int anInt1283;

    private int anInt1284;

    private int anInt1285;

    private String selectedItemName;

    private String clanchatOwner = "";

    private int dropIndex = -1;

    private BoxSpinner boxSpinner;

    private AlertSystem alertSystem;

    public Client() {
        boxSpinner = new BoxSpinner();
        alertSystem = new AlertSystem();
        fullscreenInterfaceID = -1;
        chatRights = new int[500];
        chatTypeView = 0;
        clanChatMode = 0;
        anIntArrayArray825 = new int[104][104];
        friendsNodeIDs = new int[200];
        groundArray = new NodeList[4][104][104];
        aBoolean831 = false;
        aStream_834 = new Stream(new byte[5000]);
        npcArray = new Npc[16384];
        npcIndices = new int[16384];
        anIntArray840 = new int[1000];
        aStream_847 = Stream.create();
        aBoolean848 = true;
        openInterfaceID = -1;
        currentExp = new int[Skills.skillsCount];
        aBoolean872 = false;
        anIntArray873 = new int[5];
        aBooleanArray876 = new boolean[5];
        drawFlames = false;
        reportAbuseInput = "";
        unknownInt10 = -1;
        menuOpen = false;
        inputString = "";
        maxPlayers = 2048;
        myPlayerIndex = 2047;
        playerArray = new Player[maxPlayers];
        playerIndices = new int[maxPlayers];
        anIntArray894 = new int[maxPlayers];
        aStreamArray895s = new Stream[maxPlayers];
        anInt897 = 1;
        anIntArrayArray901 = new int[104][104];
        aByteArray912 = new byte[16384];
        currentStats = new int[Skills.skillsCount];
        ignoreListAsLongs = new long[100];
        loadingError = false;
        anIntArray928 = new int[5];
        anIntArrayArray929 = new int[104][104];
        chatTypes = new int[500];
        chatNames = new String[500];
        chatMessages = new String[500];
        sideIcons = new Sprite[15];
        aBoolean954 = true;
        friendsListAsLongs = new long[200];
        currentSong = -1;
        drawingFlames = false;
        spriteDrawX = -1;
        spriteDrawY = -1;
        anIntArray968 = new int[33];
        anIntArray969 = new int[256];
        decompressors = new Decompressor[10];
        settings = new int[4000];
        aBoolean972 = false;
        anInt975 = 50;
        anIntArray976 = new int[anInt975];
        anIntArray977 = new int[anInt975];
        anIntArray978 = new int[anInt975];
        anIntArray979 = new int[anInt975];
        anIntArray980 = new int[anInt975];
        anIntArray981 = new int[anInt975];
        anIntArray982 = new int[anInt975];
        aStringArray983 = new String[anInt975];
        anInt985 = -1;
        hitMarks = new Sprite[21];
        anIntArray990 = new int[5];
        aBoolean994 = false;
        amountOrNameInput = "";
        aClass19_1013 = new NodeList();
        aBoolean1017 = false;
        walkableInterfaces.clear();
        anIntArray1030 = new int[5];
        aBoolean1031 = false;
        mapFunctions = new Sprite[700];
        dialogID = -1;
        maxStats = new int[Skills.skillsCount];
        anIntArray1045 = new int[4000];
        aBoolean1047 = true;
        anIntArray1052 = new int[256];
        anIntArray1229 = new int[256];
        anInt1054 = -1;
        incompleteAnimables = new NodeList();
        anIntArray1057 = new int[33];
        aClass9_1059 = new Widget();
        mapScenes = new Sprite[103];
        barFillColor = 0x4d4233;
        anIntArray1065 = new int[7];
        anIntArray1072 = new int[1000];
        anIntArray1073 = new int[1000];
        aBoolean1080 = false;
        friendsList = new String[200];
        inStream = Stream.create();
        expectedCRCs = new int[9];
        menuActionCmd2 = new int[500];
        menuActionCmd3 = new int[500];
        menuActionCmd4 = new int[500];
        menuActionID = new int[500];
        menuActionCmd1 = new int[500];
        headIcons = new Sprite[20];
        skullIcons = new Sprite[20];
        headIconsHint = new Sprite[20];
        tabAreaAltered = false;
        aString1121 = "";
        atPlayerActions = new String[6];
        atPlayerArray = new boolean[6];
        anIntArrayArrayArray1129 = new int[4][13][13];
        anInt1132 = 2;
        aClass30_Sub2_Sub1_Sub1Array1140 = new Sprite[1000];
        aBoolean1141 = false;
        dialogueOptionSelected = false;
        crosses = new Sprite[8];
        musicEnabled = true;
        loggedIn = false;
        canMute = false;
        dynamicMap = false;
        oriented = false;
        anInt1171 = 1;
        // myUsername = "";
        myPassword = "";
        myAuth = "";
        genericLoadingError = false;
        reportAbuseInterfaceID = -1;
        aClass19_1179 = new NodeList();
        anInt1184 = 128;
        invOverlayInterfaceID = -1;
        stream = Stream.create();
        menuActionName = new String[500];
        anIntArray1203 = new int[5];
        anIntArray1207 = new int[50];
        anInt1210 = 2;
        anInt1211 = 78;
        promptInput = "";
        modIcons = new Sprite[230];
        tabID = 3;
        inputTaken = false;
        tabCount = 0;
        songChanging = true;
        aClass11Array1230 = new CollisionMap[4];
        anIntArray1241 = new int[50];
        aBoolean1242 = false;
        anIntArray1250 = new int[50];
        rsAlreadyLoaded = false;
        welcomeScreenRaised = false;
        messagePromptRaised = false;
        backDialogID = -1;
        anInt1279 = 2;
        bigX = new int[4000];
        bigY = new int[4000];

        world = isLocal() ? World.LOCAL : World.LIVE;
    }

    public static int playery() {
        return instance.baseY + (Client.myPlayer.y - 6 >> 7);
    }

    public static int playerx() {
        return instance.baseX + (Client.myPlayer.x - 6 >> 7);
    }

    @Override
    public void onKeyPress(int keyCode) {
        if (!loggedIn) {
            return;
        }

        switch (keyCode) {
        case KeyEvent.VK_H:
            if (isPressed(KeyEvent.VK_CONTROL)) {
                inputString = "::home";
                sendPacket(103);
                return; // prevent further handling
            }
            break;
        case KeyEvent.VK_T:
            if (isPressed(KeyEvent.VK_CONTROL)) {
                inputString = "::xopenteleports";
                sendPacket(103);
                return; // prevent further handling
            }
            break;
        case KeyEvent.VK_B:
            if (isPressed(KeyEvent.VK_CONTROL)) {
                inputString = "::bank";
                sendPacket(103);
                return; // prevent further handling
            }
        case KeyEvent.VK_R:
            if (isPressed(KeyEvent.VK_CONTROL)) {
                inputString = "::restore";
                sendPacket(103);
                return; // prevent further handling
            }
            break;
        case KeyEvent.VK_U:
            if (isPressed(KeyEvent.VK_CONTROL)) {
                inputString = "::en2";
                sendPacket(103);
                return; // prevent further handling
            }
            break;
            case KeyEvent.VK_V:
                if (!isPressed(KeyEvent.VK_CONTROL)) {
                    return;
                }

                String contents = "";
                try {
                    contents = (String) Toolkit.getDefaultToolkit().getSystemClipboard().getData(
                            DataFlavor.stringFlavor);
                } catch (Exception e) {
                }

                if (friendsListAction > 0 && messagePromptRaised) {
                    promptInput += contents;
                } else {
                    inputString += contents;
                }
                break;
            case KeyEvent.VK_TAB:
                tabToReplyPm();
                break;
        }
        fkey(keyCode);
    }

    public static boolean fkey(int key) {
        int[][] keys = {{1, KeyEvent.VK_F1}, {2, KeyEvent.VK_F2}, {3, KeyEvent.VK_F3}, {4, KeyEvent.VK_F4},
                {5, KeyEvent.VK_F5}, {6, KeyEvent.VK_F6}, {7, KeyEvent.VK_F7}, {8, KeyEvent.VK_F8},
                {64, KeyEvent.VK_ESCAPE},};

        for (int i = 0; i < keys.length; i++) {
            if (key == keys[i][1]) {
                for (int k = 0; k < instance.keybinds.length; k++) {
                    if (instance.keybinds[k] == keys[i][0]) {
                        instance.openTab(k);
                        return true;
                    }
                }

                if (key == KeyEvent.VK_ESCAPE && ClientSettings.getInt("esc closes interface") == 0) {
                    if (newPlayer) {
                        instance.pushMessage(
                                "You must complete the tutorial before being able to do this!",
                                0,
                                "");
                        return true;
                    }

                    instance.clearTopLevelWidgets();
                    return true;
                }

                instance.pushMessage(
                        "This f-key is not bound, navigate to your settings tab to set it.",
                        0,
                        "");
                return true;
            }
        }

        return false;
    }

    @Override
    void onMouseClick(int clickType) {
    }

    public void closeOpenMenus(int interfaceId) {
        Widget widget = Widget.widgets[interfaceId];
        if (widget == null) {
            return;
        }
        widget.setMenuVisible(false);
        if (widget.children != null) {
            for (int childId : widget.children) {
                if (childId > 0) {
                    closeOpenMenus(childId);
                }
            }
        }
    }

    public void closeAllOpenMenus() {
        if (openInterfaceID != -1) {
            closeOpenMenus(openInterfaceID);
        }
        if (fullscreenInterfaceID != -1) {
            closeOpenMenus(fullscreenInterfaceID);
        }
    }

    public void resetMenuItem(int interfaceId) {
        Widget widget = Widget.widgets[interfaceId];
        if (widget == null) {
            return;
        }

        InterfaceMenuItem defaultMenuItem = widget.getDefaultMenuItem();
        if (defaultMenuItem != null) {
            widget.message = defaultMenuItem.getText();
            if (widget.getMenuItem() != null) {
                widget.setMenuItem(null);
            }
        }

        if (widget.children != null) {
            for (int childId : widget.children) {
                if (childId > 0) {
                    resetMenuItem(childId);
                }
            }
        }
    }

    public void clearOverlayWidgets() {
        if (invOverlayInterfaceID != -1) {
            invOverlayInterfaceID = -1;
            tabAreaAltered = true;
        }
    }

    public void clearChatboxWidgets() {
        if (instance.backDialogID != -1) {
            instance.backDialogID = -1;
            instance.inputTaken = true;
        }
        tabCount = 0;
        dialogueOptionSelected = false;
    }

    public void resetInputDialogueState() {
        if (instance.inputDialogState != 0) {
            instance.inputDialogState = 0;
            instance.inputTaken = true;
        }
    }

    public void clearTopLevelWidgets() {
        if (openInterfaceID != -1) {
            resetMenuItem(openInterfaceID);
            openInterfaceID = -1;
        }
        clearOverlayWidgets();
    }

    public void clearFullscreenWidgets() {
        if (fullscreenInterfaceID != -1) {
            resetMenuItem(fullscreenInterfaceID);
            fullscreenInterfaceID = -1;
        }
    }

    public void closeInterfaces() {
        stream.createFrame(130);
        clearOverlayWidgets();
        clearChatboxWidgets();
        resetInputDialogueState();
        clearTopLevelWidgets();
        clearFullscreenWidgets();
    }

    private static String intToKOrMilLongName(int i) {
        String s = String.valueOf(i);
        for (int k = s.length() - 3; k > 0; k -= 3)
            s = s.substring(0, k) + "," + s.substring(k);
        if (s.length() > 8)
            s = "@gre@" + s.substring(0, s.length() - 8) + " million @whi@(" + s + ")";
        else if (s.length() > 4)
            s = "@cya@" + s.substring(0, s.length() - 4) + "K @whi@(" + s + ")";
        return " " + s;
    }

    public static final byte[] ReadFile(String s) {
        try {
            byte abyte0[];
            File file = new File(s);
            int i = (int) file.length();
            abyte0 = new byte[i];
            DataInputStream datainputstream = new DataInputStream(new BufferedInputStream(new FileInputStream(
                    s)));
            datainputstream.readFully(abyte0, 0, i);
            datainputstream.close();
            return abyte0;
        } catch (Exception e) {
            System.out.println((new StringBuilder()).append("Read Error: ").append(s).toString());
            return null;
        }
    }

    public static String capitalizeFirstChar(String s) {
        try {
            if (s != "")
                return (s.substring(0, 1).toUpperCase() + s.substring(1).toLowerCase()).trim();
        } catch (Exception e) {
        }
        return s;
    }

    public static String capitalizeEachFirstLetter(String str) {

        String[] words = str.split(": ");

        for (int i = 0; i < words.length; i++) {
            words[i] = words[i].substring(0, 1).toUpperCase() + words[i].substring(1).toLowerCase();
        }
        return str = String.join(": ", words);
    }

    public static String optimizeText(String s) {
        for (int i = 0; i < s.length(); i++) {
            if (i == 0) {
                s = String.format("%s%s", Character.toUpperCase(s.charAt(0)), s.substring(1));
            }
            if (!Character.isLetterOrDigit(s.charAt(i))) {
                if (i + 1 < s.length()) {
                    s = String.format("%s%s%s",
                            s.subSequence(0, i + 1),
                            Character.toUpperCase(s.charAt(i + 1)),
                            s.substring(i + 2));
                }
            }
        }
        return s.replace("_", " ");
    }

    public static String getFileNameWithoutExtension(String fileName) {
        File tmpFile = new File(fileName);
        tmpFile.getName();
        int whereDot = tmpFile.getName().lastIndexOf('.');
        if (0 < whereDot && whereDot <= tmpFile.getName().length() - 2) {
            return tmpFile.getName().substring(0, whereDot);
        }
        return "";
    }

    public static AbstractMap.SimpleEntry<Integer, Integer> getNextInteger(ArrayList<Integer> values) {
        ArrayList<AbstractMap.SimpleEntry<Integer, Integer>> frequencies = new ArrayList<>();
        int maxIndex = 0;
        main:
        for (int i = 0; i < values.size(); ++i) {
            int value = values.get(i);
            for (int j = 0; j < frequencies.size(); ++j) {
                if (frequencies.get(j).getKey() == value) {
                    frequencies.get(j).setValue(frequencies.get(j).getValue() + 1);
                    if (frequencies.get(maxIndex).getValue() < frequencies.get(j).getValue()) {
                        maxIndex = j;
                    }
                    continue main;
                }
            }
            frequencies.add(new AbstractMap.SimpleEntry<Integer, Integer>(value, 1));
        }
        return frequencies.get(maxIndex);
    }

    private static String intToKOrMil(int j) {
        if (j < 0x186a0)
            return String.valueOf(j);
        if (j < 0x989680)
            return j / 1000 + "K";
        else
            return j / 0xf4240 + "M";
    }

    private static boolean local;

    public static boolean isLocal() {
        return local;
    }

    public static void setLocal(boolean local) {
        Client.local = local;
    }


    public static void main(String[] args) {
        List<String> arguments = Arrays.asList(args);
        try {
            if (arguments.contains("-local")) {
                local = true;
            } /*
             * else if (!arguments.contains("-launcher")) { JFrame frame = new JFrame();
             * frame.setUndecorated(true); frame.setVisible(true);
             * frame.setLocationRelativeTo(null); String[] options = new
             * String[]{"Load client anyway", "Cancel"}; int response =
             * JOptionPane.showOptionDialog(frame,
             * "We have detected that you are not using the official Disergent launcher." +
             * "\nYour client may be out-of-date or no longer compatible with the game." +
             * "\nPlease use the Disergent launcher to keep your client up-to-date.",
             * "Continue without using Disergent launcher?", JOptionPane.DEFAULT_OPTION,
             * JOptionPane.PLAIN_MESSAGE, null, options, options[0]); if (response != 0) {
             * System.exit(0); return; } frame.dispose(); }
             */

            if (arguments.contains("--force-update")) {
                ClientSettings.set("force-update", true);
                System.out.println(
                        "Last shutdown resulted in an error - forcing update to resolve...");
            }
            System.setProperty("java.net.preferIPv4Stack", "true");
            nodeID = 10;
            portOff = 0;
            setHighMemAndReadUUID();
            membersServer = true;
            Signlink.storeid = 32;
            Signlink.startpriv(InetAddress.getLocalHost());
            instance = new Client();
            instance.frameMode(ScreenMode.FIXED);
            instance.createClientFrame(instance.frameWidth, instance.frameHeight);
            instance.setGameframe(new Gameframe317());
            Path path = Paths.get(Signlink.findcachedir(), "client.log");
            TeeOutputStream outputStream = new TeeOutputStream(System.err,
                    new FileOutputStream(path.toString(), true));
            System.setErr(new PrintStream(outputStream));
            instance.midiPlayer = new MidiPlayer();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static String combatDiffColor(int i, int j) {
        int k = i - j;
        if (k < -9)
            return "@red@";
        if (k < -6)
            return "@or3@";
        if (k < -3)
            return "@or2@";
        if (k < 0)
            return "@or1@";
        if (k > 9)
            return "@gre@";
        if (k > 6)
            return "@gr3@";
        if (k > 3)
            return "@gr2@";
        if (k > 0)
            return "@gr1@";
        else
            return "@yel@";
    }

    private static void setHighMemAndReadUUID() {
        WorldController.lowMem = false;
        lowMem = false;
        ObjectManager.lowMem = false;
        ObjectDefinition.lowMem = false;
    }

    public static Sprite getSprite(String name) {
        return sprites.get(name);
    }

    public static Sprite getSprite(int id) {
        return sprites.get(id);
    }

    public void stopMidi() {
        if (midiPlayer != null) {
            midiPlayer.stop();
        } else {
            System.out.println("Midi player is null!");
        }
    }

    public void setMidiVolume(int vol) {
        midiVolume = vol;
        if (midiPlayer == null) {
            return;
        }
        if (midiPlayer.playing()) {
            midiPlayer.setVolume(0, midiVolume);
        }
    }

    public void playMidi(byte abyte0[]) {
        boolean quickSong = (prevSong > 0 ? true : false);

        if (midiPlayer == null) {
            System.out.println("Midi player is null");
            return;
        }

        if (midiPlayer.playing() && !quickSong) {
            midiPlayer.play(abyte0, false, midiVolume);// add fading to this one
        } else {
            midiPlayer.play(abyte0, false, midiVolume);
        }
    }

    public void preloadModels(String directory, int index) {
        try {
            recursiveLoadModels(new File(Signlink.findcachedir() + directory), index);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void recursiveLoadModels(File directory, int index) {
        if (!directory.exists())
            return;
        File[] fileArray = directory.listFiles();
        for (int i = 0; i < fileArray.length; i++) {
            if (fileArray[i].isDirectory()) {
                recursiveLoadModels(fileArray[i], index);
            } else {
                File model = fileArray[i];
                System.out.println("Loading model file to index: " + index + ", " + model.getName());
                byte[] buffer = ReadFile(model.getPath());
                Model.method460(buffer,
                        Integer.parseInt(getFileNameWithoutExtension(model.getName())),
                        index);
            }
        }
    }

    public void preloadMaps() {
        try {
            recursiveLoadMaps(new File(Signlink.findcachedir() + "/raw/maps/"));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void recursiveLoadMaps(File directory) {
        if (!directory.exists())
            return;
        File[] fileArray = directory.listFiles();
        for (int i = 0; i < fileArray.length; i++) {
            if (fileArray[i].isDirectory()) {
                recursiveLoadAnims(fileArray[i]);
            } else {
                File model = fileArray[i];
                System.out.println("Loading map file " + model.getName());
                byte[] buffer = ReadFile(model.getPath());
                decompressors[4].method234(buffer.length, buffer,
                        Integer.parseInt(getFileNameWithoutExtension(model.toString())));
            }
        }
    }

    public void preloadAnims() {
        try {
            recursiveLoadAnims(new File(Signlink.findcachedir() + "/raw/anims/"));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void recursiveLoadAnims(File directory) {
        if (!directory.exists())
            return;
        File[] fileArray = directory.listFiles();
        for (int i = 0; i < fileArray.length; i++) {
            if (fileArray[i].isDirectory()) {
                recursiveLoadAnims(fileArray[i]);
            } else {
                File model = fileArray[i];
                System.out.println("Loading animation file " + model.getName());
                byte[] buffer = ReadFile(model.getPath());
                ps.disergent.client.Frame.load(Integer.parseInt(getFileNameWithoutExtension(model.getName())),
                        buffer,
                        0);
            }
        }
    }

    public void openPromptForInput(String message) {
        promptInput = "";
        aString1121 = message;
        messagePromptRaised = true;
        inputTaken = true;
        friendsListAction = -1;
    }

    private void processShadow() {
        if (screenOpacity < shadowDestination) {
            screenOpacity += SHADOW_SPEED;
        } else if (screenOpacity > shadowDestination) {
            screenOpacity -= SHADOW_SPEED;
        }
    }

    private void setAutoCastOff() {
        autoCast = false;
        autocastId = 0;
        sendPacket185(6667);
    }

    public void sendPacket185(int buttonID) {
        Interface.buttonClicked(buttonID);
        stream.createFrame(185);
        stream.writeWord(buttonID);
        Widget rsi = Widget.widgets[buttonID];
        if (rsi == null)
            return;
        if (rsi.valueIndexArray != null && rsi.valueIndexArray[0][0] == 5) {
            int configID = rsi.valueIndexArray[0][1];
            settings[configID] = 1 - settings[configID];
            method33(configID);
        }
    }

    public boolean packModel(int modelId, int index) {
        byte[] abyte0 = getModel(modelId);
        if (abyte0 != null && abyte0.length > 0) {
            decompressors[index].method234(abyte0.length, abyte0, modelId);
            return true;
        } else {
            System.err.println("Could not pack model: " + modelId);
        }

        return false;
    }

    public byte[] getModel(int index) {
        try {
            File model = new File(Signlink.findcachedir() + "models/" + index + ".gz");
            byte[] aByte = new byte[(int) model.length()];
            FileInputStream Fis = new FileInputStream(model);
            Fis.read(aByte);
            Fis.close();
            return aByte;
        } catch (Exception e) {
            return null;
        }
    }

    public int getCameraZoom() {
        return cameraZoom;
    }

    public void setCameraZoom(int cameraZoom) {
        this.cameraZoom = cameraZoom;
        ClientSettings.set("cameraZoom", cameraZoom);
    }

    public boolean fixed() {
        return frameMode == ScreenMode.FIXED;
    }

    public void resizable(int width, int height) {
        if (this.frameMode != ScreenMode.RESIZABLE) {
            this.frameMode = ScreenMode.RESIZABLE;
            frameWidth = width;
            frameHeight = height;
            rebuildFrameSize(frameMode, frameWidth, frameHeight);
            setBounds();
        }
    }

    public void frameMode(ScreenMode screenMode) {
        if (frameMode != screenMode) {
            frameMode = screenMode;
            if (screenMode == ScreenMode.FIXED) {
                frameWidth = 765;
                frameHeight = 503;
                changeTabArea = false;
            } else if (screenMode == ScreenMode.RESIZABLE) {
                frameWidth = 766;
                frameHeight = 529;
            } else if (screenMode == ScreenMode.FULLSCREEN) {
                frameWidth = (int) Toolkit.getDefaultToolkit().getScreenSize().getWidth();
                frameHeight = (int) Toolkit.getDefaultToolkit().getScreenSize().getHeight();
            }
            rebuildFrameSize(screenMode, frameWidth, frameHeight);
            setBounds();
        }
        showChatComponents = screenMode == ScreenMode.FIXED || showChatComponents;
        showTabComponents = screenMode == ScreenMode.FIXED || showTabComponents;
    }

    public void rebuildFrameSize(ScreenMode screenMode, int screenWidth, int screenHeight) {
        screenAreaWidth = (screenMode == ScreenMode.FIXED) ? 512 : screenWidth;
        screenAreaHeight = (screenMode == ScreenMode.FIXED) ? 334 : screenHeight;
        frameWidth = screenWidth;
        frameHeight = screenHeight;
        instance.refreshFrameSize(screenMode == ScreenMode.FULLSCREEN, screenWidth, screenHeight,
                screenMode == ScreenMode.RESIZABLE, screenMode != ScreenMode.FIXED);
        setBounds();
    }

    public void refreshFrameSize() {
        if (frameMode == ScreenMode.RESIZABLE) {
            if (frameWidth != gameFrame.getFrameWidth()) {
                frameWidth = gameFrame.getFrameWidth();
                screenAreaWidth = frameWidth;
                ClientSettings.set("screen_width", frameWidth);
                setBounds();
                graphics = super.getGameComponent().getGraphics();
            }
            if (frameHeight != (gameFrame.getFrameHeight())) {
                frameHeight = gameFrame.getFrameHeight();
                screenAreaHeight = frameHeight;
                ClientSettings.set("screen_height", frameHeight);
                setBounds();
                graphics = super.getGameComponent().getGraphics();
            }
        }
    }

    private void setBounds() {
        Texture.setBounds(frameWidth, frameHeight);
        fullScreenTextureArray = Texture.lineOffsets;

        boolean fixed = frameMode == ScreenMode.FIXED;

        int chatAreaWidth = fixed ? chatAreaImageProducer != null ? chatAreaImageProducer.canvasWidth : 519
                : frameWidth;
        int chatAreaHeight = fixed ? chatAreaImageProducer != null ? chatAreaImageProducer.canvasHeight : 165
                : frameHeight;
        Texture.setBounds(chatAreaWidth, chatAreaHeight);
        chatAreaPixels = Texture.lineOffsets;

        int tabAreaWidth = fixed ? tabAreaImageProducer != null ? tabAreaImageProducer.canvasWidth : 249 : frameWidth;
        int tabAreaHeight = fixed ? tabAreaImageProducer != null ? tabAreaImageProducer.canvasHeight : 335
                : frameHeight;
        Texture.setBounds(tabAreaWidth, tabAreaHeight);
        tabAreaPixels = Texture.lineOffsets;

        Texture.setBounds(screenAreaWidth, screenAreaHeight);
        gameAreaOffsets = Texture.lineOffsets;

        int[] ai = new int[9];
        for (int i8 = 0; i8 < ai.length; i8++) {
            int k8 = 128 + i8 * 32 + 15;
            int l8 = 600 + k8 * 3;
            int i9 = Texture.anIntArray1470[k8];
            ai[i8] = l8 * i9 >> 16;
        }

        WorldController.fov = screenAreaWidth * screenAreaHeight / 85504 << 1;
        WorldController.setupViewport(500, 800, screenAreaWidth, screenAreaHeight, ai);

        if (loggedIn) {
            titleScreenImageProducer = new ImageProducer(screenAreaWidth, screenAreaHeight);
        }
    }

    public void setTabInterfaceId(int index, int interfaceId) {
        this.tabInterfaceIDs[index] = interfaceId;
        if (this.tabID == index) {
            tabAreaAltered = true;
            this.inputTaken = true;
        }
    }

    public void openTab(int tab) {
        tabID = tab;
        tabAreaAltered = true;
        inputTaken = true;
    }

    private void drawLoadingMessages(int used, String s, String s1) {
        int width = regularText.getTextWidth(used == 1 ? s : s1);
        int height = s1 == null ? 25 : 38;
        DrawingArea.drawPixels(1, 1, width + 6, height, 0);
        DrawingArea.drawPixels(1, 1, width + 6, 1, 0xffffff);
        DrawingArea.drawPixels(1, 1, 1, height, 0xffffff);
        DrawingArea.drawPixels(1, height, width + 6, 1, 0xffffff);
        DrawingArea.drawPixels(width + 6, 1, 1, height, 0xffffff);
        regularText.drawText(0xffffff, s, 18, width / 2 + 5);
        if (s1 != null) {
            regularText.drawText(0xffffff, s1, 31, width / 2 + 5);
        }
    }

    public final String methodR(long j) {
        if (j >= 0 && j < 10000)
            return String.valueOf(j);
        if (j >= 10000 && j < 10000000)
            return j / 1000 + "K";
        if (j >= 10000000 && j < 999999999)
            return j / 1000000 + "M";
        if (j >= 999999999)
            return "*";
        else
            return "?";
    }

    public void faceNorth() {
        minimapInt1 = 0;
        anInt1184 = 120;
    }

    public void faceSouth() {
        minimapInt1 = 1010;
        anInt1184 = 120;
    }

    private boolean menuHasAddFriend(int j) {
        if (j < 0)
            return false;
        int k = menuActionID[j];
        if (k >= 2000)
            k -= 2000;
        return k == 337;
    }

    public boolean isRecruit(String name) {
        name = name.toLowerCase();
        if (Recruits.contains(" " + name + ",")) {
            return true;
        }
        if (Recruits.contains(", " + name + "]")) {
            return true;
        }
        if (Recruits.contains("[" + name + ",")) {
            return true;
        }
        if (Recruits.contains("[" + name + "]")) {
            return true;
        }
        return false;
    }

    public boolean isCorporal(String name) {
        name = name.toLowerCase();
        if (Corporals.contains(" " + name + ",")) {
            return true;
        }
        if (Corporals.contains(", " + name + "]")) {
            return true;
        }
        if (Corporals.contains("[" + name + ",")) {
            return true;
        }
        if (Corporals.contains("[" + name + "]")) {
            return true;
        }
        return false;
    }

    public boolean isSergeant(String name) {
        name = name.toLowerCase();
        if (Sergeants.contains(" " + name + ",")) {
            return true;
        }
        if (Sergeants.contains(", " + name + "]")) {
            return true;
        }
        if (Sergeants.contains("[" + name + ",")) {
            return true;
        }
        if (Sergeants.contains("[" + name + "]")) {
            return true;
        }
        return false;
    }

    public boolean isLieutenant(String name) {
        name = name.toLowerCase();
        if (Lieutenants.contains(" " + name + ",")) {
            return true;
        }
        if (Lieutenants.contains(", " + name + "]")) {
            return true;
        }
        if (Lieutenants.contains("[" + name + ",")) {
            return true;
        }
        if (Lieutenants.contains("[" + name + "]")) {
            return true;
        }
        return false;
    }

    public boolean isCaptain(String name) {
        name = name.toLowerCase();
        if (Captains.contains(" " + name + ",")) {
            return true;
        }
        if (Captains.contains(", " + name + "]")) {
            return true;
        }
        if (Captains.contains("[" + name + ",")) {
            return true;
        }
        if (Captains.contains("[" + name + "]")) {
            return true;
        }
        return false;
    }

    public boolean isGeneral(String name) {
        name = name.toLowerCase();
        if (Generals.contains(" " + name + ",")) {
            return true;
        }
        if (Generals.contains(", " + name + "]")) {
            return true;
        }
        if (Generals.contains("[" + name + ",")) {
            return true;
        }
        if (Generals.contains("[" + name + "]")) {
            return true;
        }
        return false;
    }

    void sendPacket(int packet) {
        if (packet == 103) {
            stream.createFrame(103);
            stream.writeByte(inputString.length() - 1);
            stream.writeString(inputString.substring(2));
            inputString = "";
            promptInput = "";
        }
        if (packet == 1003) {
            stream.createFrame(103);
            inputString = "::" + inputString;
            stream.writeByte(inputString.length() - 1);
            stream.writeString(inputString.substring(2));
            inputString = "";
            promptInput = "";
        }
        if (packet == 1003) {
            stream.createFrame(103);
            inputString = ";;" + inputString;
            stream.writeByte(inputString.length() - 1);
            stream.writeString(inputString.substring(2));
            inputString = "";
            promptInput = "";
        }
    }

    public void init() {
        try {
            nodeID = 10;
            portOff = 0;
            setHighMemAndReadUUID();
            membersServer = true;
            Signlink.storeid = 32;
            Signlink.startpriv(InetAddress.getLocalHost());
            initClientFrame(frameWidth, frameHeight);
            instance = this;
        } catch (Exception exception) {
            return;
        }
    }

    public void startRunnable(Runnable runnable, int i) {
        if (i > 10)
            i = 10;
        if (Signlink.mainapp != null) {
            Signlink.startthread(runnable, i);
        } else {
            super.startRunnable(runnable, i);
        }
    }

    public Socket openSocket() throws IOException {
        return new Socket(InetAddress.getByName(world.getAddress()), world.getPort());
    }

    private void processMenuClick() {
        if (activeInterfaceType != 0)
            return;
        int j = super.clickMode3;
        if (spellSelected == 1 && super.saveClickX >= 516 && super.saveClickY >= 160 && super.saveClickX <= 765
                && super.saveClickY <= 205)
            j = 0;
        if (menuOpen) {
            if (j != 1) {
                int k = super.mouseX;
                int j1 = super.mouseY;
                if (menuScreenArea == 0) {
                    k -= 4;
                    j1 -= 4;
                }
                if (menuScreenArea == 1) {
                    k -= 519;
                    j1 -= 168;
                }
                if (menuScreenArea == 2) {
                    k -= 17;
                    j1 -= 338;
                }
                if (menuScreenArea == 3) {
                    k -= 519;
                    j1 -= 0;
                }
                if (k < menuOffsetX - 10 || k > menuOffsetX + menuWidth + 10 || j1 < menuOffsetY - 10
                        || j1 > menuOffsetY + menuHeight + 10) {
                    menuOpen = false;
                    if (menuScreenArea == 1) {
                    }
                    if (menuScreenArea == 2)
                        inputTaken = true;
                }
            }
            if (j == 1) {
                int l = menuOffsetX;
                int k1 = menuOffsetY;
                int i2 = menuWidth;
                int k2 = super.saveClickX;
                int l2 = super.saveClickY;
                switch (menuScreenArea) {
                    case 0:
                        k2 -= 4;
                        l2 -= 4;
                        break;
                    case 1:
                        k2 -= 519;
                        l2 -= 168;
                        break;
                    case 2:
                        k2 -= 5;
                        l2 -= 338;
                        break;
                    case 3:
                        k2 -= 519;
                        l2 -= 0;
                        break;
                }
                int i3 = -1;
                for (int j3 = 0; j3 < menuActionRow; j3++) {
                    int k3 = k1 + 31 + (menuActionRow - 1 - j3) * 15;
                    if (k2 > l && k2 < l + i2 && l2 > k3 - 13 && l2 < k3 + 3)
                        i3 = j3;
                }
                if (i3 != -1)
                    doAction(i3);
                menuOpen = false;
                if (menuScreenArea == 1) {
                }
                if (menuScreenArea == 2) {
                    inputTaken = true;
                }
            }
        } else {
            if (j == 1 && menuActionRow > 0) {
                int index = dropIndex != -1 ? dropIndex : menuActionRow - 1;
                int i1 = menuActionID[index];
                if (i1 == 632 || i1 == 78 || i1 == 868 || i1 == 867 || i1 == 866 || i1 == 431 || i1 == 53 || i1 == 74
                        || i1 == 454 || i1 == 539 || i1 == 493 || i1 == 847 || i1 == 447 || i1 == 1125) {
                    int l1 = menuActionCmd2[index];
                    int j2 = menuActionCmd3[index];
                    Widget class9 = Widget.widgets[j2];
                    if (class9.aBoolean259 || class9.replaceItems) {
                        aBoolean1242 = false;
                        anInt989 = 0;
                        modifiedInterfaceId = j2;
                        anInt1085 = l1;
                        activeInterfaceType = 2;
                        anInt1087 = super.saveClickX;
                        anInt1088 = super.saveClickY;
                        if (Widget.widgets[j2].parentID == openInterfaceID)
                            activeInterfaceType = 1;
                        if (Widget.widgets[j2].parentID == backDialogID)
                            activeInterfaceType = 3;
                        return;
                    }
                }
            }
            if (j == 1 && (anInt1253 == 1 || menuHasAddFriend(menuActionRow - 1)) && menuActionRow > 2)
                j = 2;
            if (j == 1 && menuActionRow > 0) {
                int index = dropIndex != -1 ? dropIndex : menuActionRow - 1;
                doAction(index);
            }
            if (j == 2 && menuActionRow > 0)
                determineMenuSize();
            processMainScreenClick();
            gameframe.processTabAreaClick();
        }
    }

    private void saveMidi(boolean flag, byte abyte0[]) {
        Signlink.midifade = flag ? 1 : 0;
        Signlink.midisave(abyte0, abyte0.length);
    }

    public void addObject(int x, int y, int objectId, int face, int type, int height) {
        int mX = mapX - 6;
        int mY = mapY - 6;
        int x2 = x - (mX * 8);
        int y2 = y - (mY * 8);
        int i15 = 40 >> 2;
        int l17 = OBJECT_GROUPS[i15];
        if (y2 > 0 && y2 < 103 && x2 > 0 && x2 < 103) {
            spawnObject(-1, objectId, face, l17, y2, type, height, x2, 0);
        }
    }

    private void method22() {
        try {
            anInt985 = -1;
            incompleteAnimables.removeAll();
            aClass19_1013.removeAll();
            Texture.method366();
            unlinkMRUNodes();
            worldController.initToNull();
            System.gc();
            for (int i = 0; i < 4; i++)
                aClass11Array1230[i].method210();
            for (int l = 0; l < 4; l++) {
                for (int k1 = 0; k1 < 104; k1++) {
                    for (int j2 = 0; j2 < 104; j2++)
                        tileFlags[l][k1][j2] = 0;
                }
            }

            ObjectManager objectManager = new ObjectManager(tileFlags, tileHeights);
            int k2 = aByteArrayArray1183.length;
            stream.createFrame(0);
            if (!dynamicMap) {
                for (int i3 = 0; i3 < k2; i3++) {
                    int i4 = (anIntArray1234[i3] >> 8) * 64 - baseX;
                    int k5 = (anIntArray1234[i3] & 0xff) * 64 - baseY;
                    byte abyte0[] = aByteArrayArray1183[i3];
                    if (abyte0 != null)
                        objectManager.method180(abyte0,
                                k5,
                                i4,
                                (anInt1069 - 6) * 8,
                                (anInt1070 - 6) * 8,
                                aClass11Array1230);
                }
                for (int j4 = 0; j4 < k2; j4++) {
                    int l5 = (anIntArray1234[j4] >> 8) * 64 - baseX;
                    int k7 = (anIntArray1234[j4] & 0xff) * 64 - baseY;
                    byte abyte2[] = aByteArrayArray1183[j4];
                    if (abyte2 == null && anInt1070 < 800)
                        objectManager.method174(k7, 64, 64, l5);
                }
                anInt1097++;
                if (anInt1097 > 160) {
                    anInt1097 = 0;
                    stream.createFrame(238);
                    stream.writeByte(96);
                }
                stream.createFrame(0);
                for (int i6 = 0; i6 < k2; i6++) {
                    byte abyte1[] = aByteArrayArray1247[i6];
                    if (abyte1 != null) {
                        int x = (anIntArray1234[i6] >> 8) * 64 - baseX;
                        int y = (anIntArray1234[i6] & 0xff) * 64 - baseY;
                        objectManager.method190(x, aClass11Array1230, y, worldController, abyte1);
                    }
                }

                CustomObjects.spawn();
            }
            if (dynamicMap) {
                for (int j3 = 0; j3 < 4; j3++) {
                    for (int k4 = 0; k4 < 13; k4++) {
                        for (int j6 = 0; j6 < 13; j6++) {
                            int l7 = anIntArrayArrayArray1129[j3][k4][j6];
                            if (l7 != -1) {
                                int i9 = l7 >> 24 & 3;
                                int l9 = l7 >> 1 & 3;
                                int j10 = l7 >> 14 & 0x3ff;
                                int l10 = l7 >> 3 & 0x7ff;
                                int j11 = (j10 / 8 << 8) + l10 / 8;
                                for (int l11 = 0; l11 < anIntArray1234.length; l11++) {
                                    if (anIntArray1234[l11] != j11 || aByteArrayArray1183[l11] == null)
                                        continue;
                                    objectManager.method179(i9,
                                            l9,
                                            aClass11Array1230,
                                            k4 * 8,
                                            (j10 & 7) * 8,
                                            aByteArrayArray1183[l11],
                                            (l10 & 7) * 8,
                                            j3,
                                            j6 * 8);
                                    break;
                                }

                            }
                        }
                    }
                }
                for (int l4 = 0; l4 < 13; l4++) {
                    for (int k6 = 0; k6 < 13; k6++) {
                        int i8 = anIntArrayArrayArray1129[0][l4][k6];
                        if (i8 == -1)
                            objectManager.method174(k6 * 8, 8, 8, l4 * 8);
                    }
                }

                stream.createFrame(0);
                for (int l6 = 0; l6 < 4; l6++) {
                    for (int j8 = 0; j8 < 13; j8++) {
                        for (int j9 = 0; j9 < 13; j9++) {
                            int i10 = anIntArrayArrayArray1129[l6][j8][j9];
                            if (i10 != -1) {
                                int k10 = i10 >> 24 & 3;
                                int i11 = i10 >> 1 & 3;
                                int k11 = i10 >> 14 & 0x3ff;
                                int i12 = i10 >> 3 & 0x7ff;
                                int j12 = (k11 / 8 << 8) + i12 / 8;
                                for (int k12 = 0; k12 < anIntArray1234.length; k12++) {
                                    if (anIntArray1234[k12] != j12 || aByteArrayArray1247[k12] == null)
                                        continue;
                                    objectManager.method183(aClass11Array1230,
                                            worldController,
                                            k10,
                                            j8 * 8,
                                            (i12 & 7) * 8,
                                            l6,
                                            aByteArrayArray1247[k12],
                                            (k11 & 7) * 8,
                                            i11,
                                            j9 * 8);
                                    break;
                                }

                            }
                        }

                    }

                }

            }
            stream.createFrame(0);
            objectManager.method171(aClass11Array1230, worldController);
            titleScreenImageProducer.initDrawingArea();
            stream.createFrame(0);
            int k3 = ObjectManager.anInt145;
            if (k3 > plane)
                k3 = plane;
            if (k3 < plane - 1)
                k3 = plane - 1;
            if (lowMem)
                worldController.method275(ObjectManager.anInt145);
            else
                worldController.method275(0);
            for (int i5 = 0; i5 < 104; i5++) {
                for (int i7 = 0; i7 < 104; i7++)
                    spawnGroundItem(i5, i7);

            }

            anInt1051++;
            if (anInt1051 > 98) {
                anInt1051 = 0;
                stream.createFrame(150);
            }
            method63();
            ObjectDefinition.baseModels.unlinkAll();
            if (super.gameFrame != null) {
                stream.createFrame(210);
                stream.writeDWord(0x3f008edd);
            }
            if (lowMem && Signlink.cache_dat != null) {
                int j = onDemandFetcher.getVersionCount(0);
                for (int i1 = 0; i1 < j; i1++) {
                    int l1 = onDemandFetcher.getModelIndex(i1);
                    if ((l1 & 0x79) == 0)
                        Model.method461(i1);
                }

            }
            System.gc();
            Texture.method367(20);
            onDemandFetcher.method566();
            int k = (anInt1069 - 6) / 8 - 1;
            int j1 = (anInt1069 + 6) / 8 + 1;
            int i2 = (anInt1070 - 6) / 8 - 1;
            int l2 = (anInt1070 + 6) / 8 + 1;
            if (aBoolean1141) {
                k = 49;
                j1 = 50;
                i2 = 49;
                l2 = 50;
            }
            for (int l3 = k; l3 <= j1; l3++) {
                for (int j5 = i2; j5 <= l2; j5++)
                    if (l3 == k || l3 == j1 || j5 == i2 || j5 == l2) {
                        int j7 = onDemandFetcher.method562(0, j5, l3);
                        if (j7 != -1)
                            onDemandFetcher.method560(j7,
                                    onDemandFetcher.isOsrsMap(j5, l3) ? 8 : 3);
                        int k8 = onDemandFetcher.method562(1, j5, l3);
                        if (k8 != -1)
                            onDemandFetcher.method560(k8,
                                    onDemandFetcher.isOsrsMap(j5, l3) ? 8 : 3);
                    }

            }
        } catch (Exception exception) {
            exception.printStackTrace();
        }
    }

    private void unlinkMRUNodes() {
        ObjectDefinition.baseModels.unlinkAll();
        ObjectDefinition.models.unlinkAll();
        NpcDefinition.mruNodes.unlinkAll();
        ItemDefinition.mruNodes2.unlinkAll();
        ItemDefinition.mruNodes1.unlinkAll();
        Player.mruNodes.unlinkAll();
        Graphic.aMRUNodes_415.unlinkAll();
    }

    private void method24(int i) {
        int ai[] = minimapImage.myPixels;
        int j = ai.length;
        for (int k = 0; k < j; k++)
            ai[k] = 0;

        for (int l = 1; l < 103; l++) {
            int i1 = 24628 + (103 - l) * 512 * 4;
            for (int k1 = 1; k1 < 103; k1++) {
                if ((tileFlags[i][k1][l] & 0x18) == 0)
                    worldController.method309(ai, i1, i, k1, l);
                if (i < 3 && (tileFlags[i + 1][k1][l] & 8) != 0)
                    worldController.method309(ai, i1, i + 1, k1, l);
                i1 += 4;
            }

        }

        int j1 = 0xFFFFFF;
        int l1 = 0xEE0000;
        minimapImage.method343();
        for (int i2 = 1; i2 < 103; i2++) {
            for (int j2 = 1; j2 < 103; j2++) {
                if ((tileFlags[i][j2][i2] & 0x18) == 0)
                    method50(i2, j1, j2, l1, i);
                if (i < 3 && (tileFlags[i + 1][j2][i2] & 8) != 0)
                    method50(i2, j1, j2, l1, i + 1);
            }
        }

        titleScreenImageProducer.initDrawingArea();
        anInt1071 = 0;
        for (int k2 = 0; k2 < 104; k2++) {
            for (int l2 = 0; l2 < 104; l2++) {
                int i3 = worldController.method303(plane, k2, l2);
                if (i3 != 0) {
                    i3 = worldController.fetchGroundDecorationNewUID(plane, k2, l2);
                    ObjectDefinition definition = ObjectDefinition.forID(i3);
                    if (definition != null) {
                        int id = definition.anInt746;
                        if (id >= 0) {
                            if (definition.oldschool) {
                                if (id >= 15 && id <= 67) {
                                    id -= 2;
                                } else if (id >= 68 && id <= 84) {
                                    id -= 1;
                                }
                            }
                            aClass30_Sub2_Sub1_Sub1Array1140[anInt1071] = mapFunctions[id];
                            anIntArray1072[anInt1071] = k2;
                            anIntArray1073[anInt1071] = l2;
                            anInt1071++;
                        }
                    }
                }
            }

        }

    }

    private void spawnGroundItem(int i, int j) {
        NodeList class19 = groundArray[plane][i][j];
        if (class19 == null) {
            worldController.method295(plane, i, j);
            return;
        }
        int k = 0xfa0a1f01;
        Object obj = null;
        for (Item item = (Item) class19.reverseGetFirst(); item != null; item = (Item) class19.reverseGetNext()) {
            ItemDefinition itemDef = ItemDefinition.forID(item.ID);
            int l = itemDef.value;
            if (itemDef.stackable)
                l *= item.itemAmount + 1;
            // notifyItemSpawn(item, i + baseX, j + baseY);

            if (l > k) {
                k = l;
                obj = item;
            }
        }

        class19.insertTail(((Linkable) (obj)));
        Object obj1 = null;
        Object obj2 = null;
        for (Item class30_sub2_sub4_sub2_1 = (Item) class19
                .reverseGetFirst(); class30_sub2_sub4_sub2_1 != null; class30_sub2_sub4_sub2_1 = (Item) class19
                .reverseGetNext()) {
            if (class30_sub2_sub4_sub2_1.ID != ((Item) (obj)).ID && obj1 == null)
                obj1 = class30_sub2_sub4_sub2_1;
            if (class30_sub2_sub4_sub2_1.ID != ((Item) (obj)).ID && class30_sub2_sub4_sub2_1.ID != ((Item) (obj1)).ID
                    && obj2 == null)
                obj2 = class30_sub2_sub4_sub2_1;
        }

        int i1 = i + (j << 7) + 0x60000000;
        worldController.method281(i,
                i1,
                ((Renderable) (obj1)),
                method42(plane, j * 128 + 64, i * 128 + 64),
                ((Renderable) (obj2)),
                ((Renderable) (obj)),
                plane,
                j);
    }

    private void method26(boolean flag) {
        for (int j = 0; j < npcCount; j++) {
            Npc npc = npcArray[npcIndices[j]];
            int k = 0x20000000 + (npcIndices[j] << 14);
            if (npc == null || !npc.isVisible() || npc.definition.aBoolean93 != flag)
                continue;
            int l = npc.x >> 7;
            int i1 = npc.y >> 7;
            if (l < 0 || l >= 104 || i1 < 0 || i1 >= 104)
                continue;
            if (npc.anInt1540 == 1 && (npc.x & 0x7f) == 64 && (npc.y & 0x7f) == 64) {
                if (anIntArrayArray929[l][i1] == anInt1265)
                    continue;
                anIntArrayArray929[l][i1] = anInt1265;
            }
            if (!npc.definition.containsActions)
                k += 0x80000000;
            worldController.method285(plane, npc.anInt1552, method42(plane, npc.y, npc.x), k, npc.y,
                    (npc.anInt1540 - 1) * 64 + 60, npc.x, npc, npc.aBoolean1541);
        }
    }

    public void drawHoverBox(int xPos, int yPos, String text) {
        String[] results = text.split("\n");
        int height = (results.length * 16) + 6;
        int width;
        width = smallText.getTextWidth(results[0]) + 6;
        for (int i = 1; i < results.length; i++)
            if (width <= smallText.getTextWidth(results[i]) + 6)
                width = smallText.getTextWidth(results[i]) + 6;
        DrawingArea.drawPixels(xPos, yPos, width, height, 0xFFFFA0);
        DrawingArea.fillPixels(xPos, width, height, 0, yPos);
        yPos += 14;
        for (int i = 0; i < results.length; i++) {
            smallText.method389(false, xPos + 3, 0, results[i], yPos);
            yPos += 16;
        }
    }

    private void buildInterfaceMenu(int i, Widget class9, int k, int l, int i1, int j1) {
        if (class9 == null)
            class9 = Widget.widgets[0];
        if (class9.type != 0 || class9.children == null || class9.isMouseoverTriggered)
            return;
        if (k < i || i1 < l || k > i + class9.width || i1 > l + class9.height)
            return;
        if (class9.hidden && class9.hideActionsWhenHidden) {
            return;
        }
        int k1 = class9.children.length;
        for (int l1 = 0; l1 < k1; l1++) {
            int i2 = class9.childX[l1] + i;
            int j2 = (class9.childY[l1] + l) - j1;
            Widget child = Widget.widgets[class9.children[l1]];
            if (child == null)
                continue;
            if (child.hidden && child.hideActionsWhenHidden) {
                continue;
            }

            i2 += child.xOffset;
            j2 += child.yOffset;

            if (child.type == 8 && k >= i2 && i1 >= j2 && k <= i2 + child.width && i1 <= j2 + child.height) {
                tooltipHoverChildId = child.id;
                tooltipHoverX = i2;
                tooltipHoverY = j2;
            }
            boolean withinBounds = k >= i2 && i1 >= j2 && k < i2 + child.width && i1 < j2 + child.height;

            if (child.type == 2) {
                withinBounds = k >= i2 && i1 >= j2 && k < i2 + (child.width * 32 + (child.width * child.invSpritePadX))
                        && i1 < j2 + (child.height * 32 + (child.height * child.invSpritePadY));
            }
            if ((child.hoverType >= 0 || child.anInt216 != 0) && withinBounds && child.type != 14
                    && !child.isMouseoverTriggered) {
                if (child.hoverType >= 0)
                    anInt886 = child.hoverType;
                else
                    anInt886 = child.id;
            }

            if (child.type == 8 && k >= i2 && i1 >= j2 && k < i2 + child.width && i1 < j2 + child.height) {
                anInt1315 = child.id;
            }
            child.selected = false;

            if (child.hoverable && mouseX >= i2 && mouseY >= j2 && mouseX < i2 + child.width
                    && mouseY < j2 + child.height) {
                child.selected = true;

                if (child.atActionType == 0) {
                    String tooltip = child.tooltip;
                    if (tooltip != null) {
                        menuActionName[menuActionRow] = tooltip;
                        menuActionID[menuActionRow] = 777;
                        menuActionCmd3[menuActionRow] = child.id;
                        menuActionRow++;
                    }
                }

            }
            if (child.type == 0) {
                buildInterfaceMenu(i2, child, k, j2, i1, child.scrollPosition);
                if (child.scrollMax > child.height) {
                    method65(i2 + child.width,
                            child.height,
                            k,
                            i1,
                            child,
                            j2,
                            true,
                            child.scrollMax);
                }

            } else {
                if (child.atActionType == 1 && mouseX >= i2 && mouseY >= j2 && mouseX < i2 + child.width
                        && mouseY < j2 + child.height) {
                    boolean flag = false;
                    boolean flag1 = false;
                    if (child.contentType != 0)
                        flag = buildFriendsListMenu(child);
                    if (!flag && !flag1) {
                        if (child.actions != null) {
                            for (int jj = child.actions.length - 1; jj >= 0; jj--) {
                                String s = child.actions[jj];
                                if (s != null) {
                                    menuActionName[menuActionRow] = s;
                                    menuActionID[menuActionRow] = 222;
                                    menuActionCmd3[menuActionRow] = child.id;
                                    currentActionMenu = menuActionRow;
                                    menuActionRow++;
                                }
                            }
                        }
                        String tooltip = child.tooltip;
                        if (tooltip != null) {
                            menuActionName[menuActionRow] = tooltip;
                            menuActionID[menuActionRow] = 315;
                            menuActionCmd3[menuActionRow] = child.id;
                            menuActionRow++;
                        }
                    }
                }
                if (child.atActionType == 2 && spellSelected == 0 && k >= i2 && i1 >= j2 && k < i2 + child.width
                        && i1 < j2 + child.height) {
                    String s = child.selectedActionName;
                    if (s.indexOf(" ") != -1)
                        s = s.substring(0, s.indexOf(" "));
                    String spellName = child.spellName.toLowerCase();

                    boolean autocastable = spellName.endsWith("rush") || spellName.endsWith("burst")
                            || spellName.endsWith("blitz") || spellName.endsWith("barrage");

                    if (child.parentID == StandardSpellbookWidget.ID) {
                        autocastable = Arrays.stream(StandardSpellbookWidget.COMBAT_SPELLS)
                                .filter(spell -> spell.getWidget() == child).findAny().isPresent();
                    }

                    if (autocastable) {
                        menuActionName[menuActionRow] = "Autocast @gre@" + child.spellName;
                        menuActionID[menuActionRow] = 104;
                        menuActionCmd3[menuActionRow] = child.id;
                        menuActionRow++;
                    }

                    menuActionName[menuActionRow] = s + " @gre@" + child.spellName;
                    menuActionID[menuActionRow] = 626;
                    menuActionCmd3[menuActionRow] = child.id;
                    menuActionRow++;
                }
                if (child.atActionType == 3 && k >= i2 && i1 >= j2 && k < i2 + child.width && i1 < j2 + child.height) {
                    menuActionName[menuActionRow] = "Close";
                    menuActionID[menuActionRow] = 200;
                    menuActionCmd3[menuActionRow] = child.id;
                    menuActionRow++;
                }

                if (child.atActionType == 4 && k >= i2 && i1 >= j2 && k < i2 + child.width && i1 < j2 + child.height) {
                    menuActionName[menuActionRow] = child.tooltip;
                    menuActionID[menuActionRow] = 169;
                    menuActionCmd3[menuActionRow] = child.id;
                    menuActionRow++;
                }
                if (child.atActionType == 5 && k >= i2 && i1 >= j2 && k < i2 + child.width && i1 < j2 + child.height) {
                    menuActionName[menuActionRow] = child.tooltip;
                    menuActionID[menuActionRow] = 646;
                    menuActionCmd3[menuActionRow] = child.id;
                    menuActionRow++;
                }
                if (child.atActionType == 6 && !dialogueOptionSelected && k >= i2 && i1 >= j2 && k < i2 + child.width
                        && i1 < j2 + child.height) {
                    menuActionName[menuActionRow] = child.tooltip;
                    menuActionID[menuActionRow] = 679;
                    menuActionCmd3[menuActionRow] = child.id;
                    menuActionRow++;
                }
                if (child.atActionType == 9 && !dialogueOptionSelected && k >= i2 && i1 >= j2 && k < i2 + child.width
                        && i1 < j2 + child.height) {
                    menuActionName[menuActionRow] = child.tooltip;
                    menuActionID[menuActionRow] = 1100;
                    menuActionCmd3[menuActionRow] = child.id;
                    menuActionRow++;
                }
                if (child.atActionType == 10) {
                    if (!dialogueOptionSelected && k >= i2 && i1 >= j2 && k < i2 + child.width + 1
                            && i1 < j2 + child.height + 1) {
                        Widget parent = Widget.get(child.parentID);

                        if (parent != null && parent.isMenuVisible()) {
                            menuActionName[menuActionRow] = child.getMenuItem().getText();
                            menuActionID[menuActionRow] = 1200;
                            menuActionCmd3[menuActionRow] = child.id;
                            menuActionRow++;
                        }
                    }
                }
                if (child.type == 2) {
                    boolean search = child.itemSearch && friendsListAction == -1 && promptInput != null
                            && promptInput.length() > 0;
                    if (!messagePromptRaised && search)
                        search = false;
                    boolean clearWhiteSpace = !search && child.invClearWhiteSpace;
                    int results = -1;
                    int k2 = search ? 0 : class9.invStartIndex;
                    int yoffset = 0;

                    for (int l2 = 0; l2 < child.height; l2++) {

                        if (clearWhiteSpace && child.invClearWhiteSpaceSeperator != null) {
                            if (l2 != 0 && l2 != child.height - 1
                                    && l2 * child.width % child.invWhiteSpaceSeperatorCutoff == 0) {
                                for (int i7 = l2 * child.width; i7 < (l2 * child.width) + 100; i7++) {
                                    if (child.inv[i7] > 0) {
                                        yoffset += 20;
                                        break;
                                    }
                                }
                            }
                        }

                        if (clearWhiteSpace) {
                            int items = 0;

                            for (int l4 = 0; l4 < child.width; l4++) {
                                if (k2 >= child.inv.length)
                                    continue;
                                if (child.inv[k2 + l4] > 0) {
                                    items++;
                                }
                            }

                            if (items == 0) {
                                k2 += child.width;
                                continue;
                            }
                        }

                        for (int i3 = 0; i3 < child.width; i3++) {
                            if (k2 >= child.inv.length)
                                continue;

                            if (search && child.inv[k2] > 0) {
                                ItemDefinition itemdef = ItemDefinition.forID(child.inv[k2] - 1);

                                if (itemdef == null || itemdef.name == null) {
                                    k2++;
                                    continue;
                                }
                                if (!itemdef.name.toLowerCase().contains(promptInput.toLowerCase())) {
                                    k2++;
                                    continue;
                                }

                                results++;
                            }

                            if (clearWhiteSpace) {
                                results++;
                            }

                            int j3 = i2 + (search || clearWhiteSpace ? (results % child.width) : i3)
                                    * (32 + child.invSpritePadX);
                            int k3 = (j2 + (search || clearWhiteSpace ? (results / child.width) : l2)
                                    * (32 + child.invSpritePadY)) + yoffset;
                            if (k2 < 20) {
                                j3 += child.spritesX[k2];
                                k3 += child.spritesY[k2];
                            }
                            if (k >= j3 && i1 >= k3 && k < j3 + 32 && i1 < k3 + 32) {
                                mouseInvInterfaceIndex = k2;
                                lastActiveInvInterface = child.id;
                                if (child.inv[k2] > 0) {
                                    ItemDefinition itemDef = ItemDefinition.forID(child.inv[k2] - 1);
                                    itemHover = child.inv[k2] - 1;

                                    if (itemHover != lastItemHover) {
                                        updateDescriptionInterface(child.id, itemDef);
                                        lastItemHover = child.inv[k2] - 1;
                                    }
                                    if (itemSelected == 1 && child.isInventoryInterface) {
                                        if (child.id != anInt1284 || k2 != anInt1283) {
                                            menuActionName[menuActionRow] = "Use " + selectedItemName + " with @lre@"
                                                    + itemDef.name;
                                            menuActionID[menuActionRow] = 870;
                                            menuActionCmd1[menuActionRow] = itemDef.id;
                                            menuActionCmd2[menuActionRow] = k2;
                                            menuActionCmd3[menuActionRow] = child.id;
                                            menuActionRow++;
                                        }
                                    } else if (spellSelected == 1 && child.isInventoryInterface) {
                                        if ((spellUsableOn & 0x10) == 16) {
                                            menuActionName[menuActionRow] = spellTooltip + " @lre@" + itemDef.name;
                                            menuActionID[menuActionRow] = 543;
                                            menuActionCmd1[menuActionRow] = itemDef.id;
                                            menuActionCmd2[menuActionRow] = k2;
                                            menuActionCmd3[menuActionRow] = child.id;
                                            menuActionRow++;
                                        }
                                    } else {
                                        if (child.isInventoryInterface) {
                                            for (int l3 = 4; l3 >= 3; l3--) {
                                                if (itemDef.itemActions != null && itemDef.itemActions[l3] != null) {
                                                    String name = itemDef.name;
                                                    String action = itemDef.itemActions[l3];
                                                    menuActionName[menuActionRow] = action + " @lre@" + name;
                                                    if (l3 == 3)
                                                        menuActionID[menuActionRow] = 493;
                                                    if (l3 == 4) {
                                                        menuActionID[menuActionRow] = 847;
                                                        if (isPressed(KeyEvent.VK_SHIFT) && action.equals(
                                                                "Drop")) {
                                                            dropIndex = menuActionRow + 1;
                                                        }

                                                    }
                                                    menuActionCmd1[menuActionRow] = itemDef.id;
                                                    menuActionCmd2[menuActionRow] = k2;
                                                    menuActionCmd3[menuActionRow] = child.id;
                                                    menuActionRow++;
                                                } else if (l3 == 4) {
                                                    menuActionName[menuActionRow] = "Drop @lre@" + itemDef.name;
                                                    menuActionID[menuActionRow] = 847;
                                                    menuActionCmd1[menuActionRow] = itemDef.id;
                                                    menuActionCmd2[menuActionRow] = k2;
                                                    menuActionCmd3[menuActionRow] = child.id;
                                                    menuActionRow++;
                                                    if (isPressed(KeyEvent.VK_SHIFT)) {
                                                        dropIndex = menuActionRow;
                                                    }
                                                }
                                            }
                                        }
                                        if (child.usableItemInterface) {
                                            menuActionName[menuActionRow] = "Use @lre@" + itemDef.name;
                                            menuActionID[menuActionRow] = 447;
                                            menuActionCmd1[menuActionRow] = itemDef.id;
                                            menuActionCmd2[menuActionRow] = k2;
                                            menuActionCmd3[menuActionRow] = child.id;
                                            menuActionRow++;
                                        }
                                        if (child.isInventoryInterface && itemDef.itemActions != null) {
                                            for (int i4 = 2; i4 >= 0; i4--)
                                                if (itemDef.itemActions[i4] != null) {
                                                    menuActionName[menuActionRow] = itemDef.itemActions[i4] + " @lre@"
                                                            + itemDef.name;
                                                    if (i4 == 0)
                                                        menuActionID[menuActionRow] = 74;
                                                    if (i4 == 1)
                                                        menuActionID[menuActionRow] = 454;
                                                    if (i4 == 2)
                                                        menuActionID[menuActionRow] = 539;
                                                    menuActionCmd1[menuActionRow] = itemDef.id;
                                                    menuActionCmd2[menuActionRow] = k2;
                                                    menuActionCmd3[menuActionRow] = child.id;
                                                    menuActionRow++;
                                                }
                                        }

                                        if (child.parentID == 5063) {
                                            Map<Integer, MenuAction> options = new HashMap<>();

                                            options.put(0, new MenuAction("Store-1", 632));
                                            options.put(1, new MenuAction("Store-5", 78));
                                            options.put(2, new MenuAction("Store-10", 867));
                                            options.put(3, new MenuAction("Store-All", 431));
                                            options.put(4, new MenuAction("Store-X", 53));
                                            /**
                                             * The following was initially implemented to allow for wearing items while
                                             * the bank interface was open, however this is not feasible because it
                                             * would be difficult to implement support for drawing multiple tab
                                             * interfaces.
                                             */
                                            // options.put(5, new MenuAction("Wear", 454));

                                            if (itemDef.id == 41941 && child.inv[0] != -1) {
                                                options.put(options.containsKey(5) ? 6 : 5,
                                                        new MenuAction("View", 868));
                                            }
                                            for (int j = options.size(); j >= 0; j--) {
                                                MenuAction action = options.get(j);

                                                if (action == null)
                                                    continue;
                                                menuActionName[menuActionRow] = action.getName() + " @lre@"
                                                        + itemDef.name;
                                                menuActionID[menuActionRow] = action.getId();
                                                menuActionCmd1[menuActionRow] = itemDef.id;
                                                menuActionCmd2[menuActionRow] = k2;
                                                menuActionCmd3[menuActionRow] = child.id;
                                                menuActionRow++;
                                            }

                                        } else if (child.parentID == 5385) {
                                            Map<Integer, MenuAction> options = new HashMap<>();

                                            options.put(0, new MenuAction("Withdraw-1", 632));
                                            options.put(1, new MenuAction("Withdraw-5", 78));
                                            options.put(2, new MenuAction("Withdraw-10", 867));
                                            options.put(4, new MenuAction("Withdraw-X", 54));
                                            options.put(5, new MenuAction("Withdraw-All", 431));
                                            options.put(6,
                                                    new MenuAction("Withdraw-All-but-1", 53));

                                            if (child.stacks[k2] == 0) {
                                                options.clear();
                                                options.put(0, new MenuAction("Release", 632));
                                            } else {
                                                if (ClientSettings.getInt("withdraw-x") > 0) {
                                                    options.put(3, new MenuAction(
                                                            "Withdraw-" + ClientSettings.getInt(
                                                                    "withdraw-x"), 868));
                                                }
                                                boolean alwaysSetPlaceHolders = settings[2020] == 0;
                                                if (!alwaysSetPlaceHolders) {
                                                    options.put(7,
                                                            new MenuAction("Placeholder", 866));
                                                }
                                            }

                                            for (int j = 10; j >= 0; j--) {
                                                MenuAction action = options.get(j);

                                                if (action == null)
                                                    continue;
                                                menuActionName[menuActionRow] = action.getName() + " @lre@"
                                                        + itemDef.name;
                                                menuActionID[menuActionRow] = action.getId();
                                                menuActionCmd1[menuActionRow] = itemDef.id;
                                                menuActionCmd2[menuActionRow] = k2;
                                                menuActionCmd3[menuActionRow] = child.id;
                                                menuActionRow++;
                                            }
                                        } else if (child.parentID == 33500) {
                                            Map<Integer, MenuAction> options = new HashMap<>();

                                            if (openInterfaceID == 5292) {
                                                options.put(0, new MenuAction("Deposit-1", 632));
                                                options.put(1, new MenuAction("Deposit-5", 78));
                                                options.put(2, new MenuAction("Deposit-All", 867));
                                                options.put(3, new MenuAction("Deposit-X", 431));
                                            } else {
                                                options.put(0, new MenuAction("Store-1", 632));
                                                options.put(1, new MenuAction("Store-5", 78));
                                                options.put(2, new MenuAction("Store-All", 867));
                                                options.put(3, new MenuAction("Store-X", 431));
                                            }

                                            for (int j = 10; j >= 0; j--) {
                                                MenuAction action = options.get(j);
                                                if (action == null)
                                                    continue;
                                                menuActionName[menuActionRow] = action.getName() + " @lre@"
                                                        + itemDef.name;
                                                menuActionID[menuActionRow] = action.getId();
                                                menuActionCmd1[menuActionRow] = itemDef.id;
                                                menuActionCmd2[menuActionRow] = k2;
                                                menuActionCmd3[menuActionRow] = child.id;
                                                menuActionRow++;
                                            }
                                        } else {
                                            if (child.actions != null) {
                                                for (int j4 = child.actions.length - 1; j4 >= 0; j4--) {

                                                    if (child.actions[j4] != null) {
                                                        menuActionName[menuActionRow] = child.actions[j4] + " @lre@"
                                                                + itemDef.name;
                                                        if (j4 == 0)
                                                            menuActionID[menuActionRow] = 632;
                                                        if (j4 == 1)
                                                            menuActionID[menuActionRow] = 78;
                                                        if (j4 == 2)
                                                            menuActionID[menuActionRow] = 867;
                                                        if (j4 == 3)
                                                            menuActionID[menuActionRow] = 431;
                                                        if (j4 == 4)
                                                            menuActionID[menuActionRow] = 53;
                                                        if (j4 == 5)
                                                            menuActionID[menuActionRow] = 54;
                                                        if (j4 == 6) {
                                                            menuActionID[menuActionRow] = 868;
                                                        }

                                                        menuActionCmd1[menuActionRow] = itemDef.id;
                                                        menuActionCmd2[menuActionRow] = k2;
                                                        menuActionCmd3[menuActionRow] = child.id;
                                                        menuActionRow++;
                                                    }
                                                }
                                            }
                                        }

                                        if (!child.hideExamine) {
                                            menuActionName[menuActionRow] = "Examine @lre@" + itemDef.name
                                                    + (clientData ? (", ID: @whi@" + itemDef.id
        + "@lre@ I: @or3@" + itemDef.modelId
        + "@lre@ M: @or3@" + itemDef.primaryMaleModel
        + "@lre@ F: @or3@" + itemDef.primaryFemaleModel) : "");
                                            menuActionID[menuActionRow] = 1125;
                                            menuActionCmd1[menuActionRow] = itemDef.id;
                                            menuActionCmd2[menuActionRow] = k2;
                                            menuActionCmd3[menuActionRow] = child.id;
                                            menuActionRow++;
                                        }
                                    }
                                }
                            }
                            k2++;
                        }
                    }
                }
            }
        }
    }

    public void drawScrollbar(int barHeight, int scrollPos, int yPos, int xPos, int contentHeight,
                              boolean isTransparent) {
        int backingAmount = (barHeight - 32) / (isTransparent ? 2 : 5);
        int scrollPartHeight = ((barHeight - 32) * barHeight) / contentHeight;

        if (scrollPartHeight < 10)
            scrollPartHeight = 10;
        int scrollPartAmount = (scrollPartHeight / (isTransparent ? 1 : 5)) - 2;
        int scrollPartPos = ((barHeight - 32 - scrollPartHeight) * scrollPos) / (contentHeight - barHeight) + 16 + yPos;
        for (int i = 0, yyPos = yPos + 16; i <= (isTransparent ? backingAmount / 2 + 6
                : backingAmount); i++, yyPos += (isTransparent ? 3 : 5)) {
            if (isTransparent) {
                sprites.get(126 + 7).drawAdvancedSprite(xPos, yyPos);
            } else {
                sprites.get(133 + 7).drawSprite(xPos, yyPos);
            }
        }
        if (isTransparent) {
            sprites.get(127 + 7).drawAdvancedSprite(xPos, scrollPartPos);
        } else
            sprites.get(134 + 7).drawSprite(xPos, scrollPartPos); // above part,
        // not it
        scrollPartPos += 5;
        for (int i = 0; i <= (isTransparent ? scrollPartAmount - 9 : scrollPartAmount); i++) {
            if (isTransparent) {
                sprites.get(128 + 7).drawAdvancedSprite(xPos, scrollPartPos);
            } else
                sprites.get(135 + 7).drawSprite(xPos, scrollPartPos);
            scrollPartPos += isTransparent ? 1 : 5;
        }
        scrollPartPos = ((barHeight - 32 - scrollPartHeight) * scrollPos) / (contentHeight - barHeight) + 16 + yPos
                + (scrollPartHeight - 5);
        if (isTransparent) {
            sprites.get(129 + 7).drawAdvancedSprite(xPos, scrollPartPos);
        } else
            sprites.get(132 + 7).drawSprite(xPos, scrollPartPos);
        if (isTransparent) {
            sprites.get(124 + 7).drawAdvancedSprite(xPos, yPos);
            sprites.get(125 + 7).drawAdvancedSprite(xPos, (yPos + barHeight) - 16);
        } else {
            sprites.get(144 + 7).drawSprite(xPos, yPos);
            sprites.get(145 + 7).drawSprite(xPos, (yPos + barHeight) - 16);
        }
    }

    private void updateNPCs(Stream stream, int i) {
        anInt839 = 0;
        anInt893 = 0;
        method139(stream);
        method46(i, stream);
        method86(stream);
        for (int k = 0; k < anInt839; k++) {
            int l = anIntArray840[k];
            if (npcArray[l].anInt1537 != loopCycle) {
                npcArray[l].definition = null;
                npcArray[l] = null;
            }
        }

        if (stream.position != i) {
            Signlink.reporterror(myUsername + " size mismatch in getnpcpos - pos:" + stream.position + " psize:" + i);
            throw new RuntimeException("eek");
        }
        for (int i1 = 0; i1 < npcCount; i1++)
            if (npcArray[npcIndices[i1]] == null) {
                Signlink.reporterror(myUsername + " null entry in npc list - pos:" + i1 + " size:" + npcCount);
                throw new RuntimeException("eek");
            }

    }

    private void method33(int i) {
        try {
            if (i >= Varp.cache.length)
                return;
            int j = Varp.cache[i].anInt709;
            if (j == 0)
                return;
            int k = settings[i];
            if (j == 1) {
                if (k == 1)
                    Texture.method372(0.90000000000000002D);
                if (k == 2)
                    Texture.method372(0.80000000000000004D);
                if (k == 3)
                    Texture.method372(0.69999999999999996D);
                if (k == 4)
                    Texture.method372(0.59999999999999998D);
                ItemDefinition.mruNodes1.unlinkAll();
                welcomeScreenRaised = true;
            }
            if (j == 3) {
                boolean flag1 = musicEnabled;
                if (k == 0) {
                    setMidiVolume(192);
                    musicEnabled = true;
                }
                if (k == 1) {
                    setMidiVolume(128);
                    musicEnabled = true;
                }
                if (k == 2) {
                    setMidiVolume(64);
                    musicEnabled = true;
                }
                if (k == 3) {
                    setMidiVolume(32);
                    musicEnabled = true;
                }
                if (k == 4)
                    musicEnabled = false;
                if (musicEnabled != flag1 && !lowMem) {
                    if (musicEnabled) {
                        nextSong = currentSong;
                        // songChanging = true;
                        onDemandFetcher.method558(2, nextSong);
                    } else {
                        stopMidi();
                    }
                    prevSong = 0;
                }
            }
            if (j == 4) {
                if (k == 0) {
                    aBoolean848 = true;
                    setWaveVolume(0);
                }
                if (k == 1) {
                    aBoolean848 = true;
                    setWaveVolume(-400);
                }
                if (k == 2) {
                    aBoolean848 = true;
                    setWaveVolume(-800);
                }
                if (k == 3) {
                    aBoolean848 = true;
                    setWaveVolume(-1200);
                }
                if (k == 4)
                    aBoolean848 = false;
            }
            if (j == 5)
                anInt1253 = k;
            if (j == 6)
                anInt1249 = k;
            if (j == 8) {
                splitPrivateChat = k;
                inputTaken = true;
            }
            if (j == 9)
                anInt913 = k;
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void updateEntities() {
        try {
            int anInt974 = 0;
            for (int j = -1; j < playerCount + npcCount; j++) {
                Object obj;
                if (j == -1)
                    obj = myPlayer;
                else if (j < playerCount)
                    obj = playerArray[playerIndices[j]];
                else
                    obj = npcArray[npcIndices[j - playerCount]];

                Entity entity = (Entity) obj;

                if (obj == null || !entity.isVisible())
                    continue;
                if (obj instanceof Npc) {
                    NpcDefinition entityDef = ((Npc) obj).definition;
                    if (entityDef.morphisms != null)
                        entityDef = entityDef.morph();
                    if (entityDef == null)
                        continue;
                }
                if (j < playerCount) {
                    int l = 30;
                    Player player = (Player) obj;
                    if (player.headIcon >= 0) {
                        npcScreenPos(entity, entity.height + 15);
                        if (spriteDrawX > -1) {
                            if (player.skulled) {
                                skullIcons[0].drawSprite(spriteDrawX - 12, spriteDrawY - l);
                                l += skullIcons[0].myHeight + 5;
                            }
                            if (player.headIcon < 18) {
                                headIcons[player.headIcon].drawSprite(spriteDrawX - 12,
                                        spriteDrawY - l);
                                l += headIcons[player.headIcon].myHeight;
                            }
                            if (player.bountyHunterIcon >= 0 && player.bountyHunterIcon <= 4) {
                                int id = 3 + player.bountyHunterIcon;
                                Sprite sprite = sprites.get("bh_" + id);
                                sprite.drawSprite(spriteDrawX - (player.skulled ? 8 : 10),
                                        spriteDrawY - l);
                                l += sprite.myHeight + 15;
                            }
                        }
                    }
                    if (j >= 0 && anInt855 == 10 && anInt933 == playerIndices[j]) {
                        npcScreenPos(entity, entity.height + 15);
                        if (spriteDrawX > -1) {
                            headIconsHint[player.hintIcon].drawSprite(spriteDrawX - 12,
                                    spriteDrawY - l);
                        }
                    }
                    if (ClientSettings.getBoolean("names_above_head")) {
                    	 
newSmallFont.drawCenteredString("@or2@" + player.title+" @gre@" +player.name,
                        		
                                spriteDrawX,
                                spriteDrawY - l + 8,
                                Integer.MAX_VALUE,
                                0);

                        // skullIcons[0].drawSprite(spriteDrawX - 12,
                        // spriteDrawY - l);
                        l += 3;
                    }	
                } else {
                    NpcDefinition entityDef_1 = ((Npc) obj).definition;
                    if (entityDef_1.overheadIcon >= 0 && entityDef_1.overheadIcon < headIcons.length) {
                        npcScreenPos(entity, entity.height + 15);
                        if (spriteDrawX > -1) {
                            if (entityDef_1.overheadIcon == 19) // Soul-Split hard
                                // code
                                entityDef_1.overheadIcon = 17;

                            if (headIcons[entityDef_1.overheadIcon] == null) {
                                System.err.println("Null headicon: " + entityDef_1.overheadIcon);
                            } else {
                                headIcons[entityDef_1.overheadIcon].drawSprite(spriteDrawX - 12,
                                        spriteDrawY - 30);
                            }
                        }
                    }
                    if (anInt855 == 1 && anInt1222 == npcIndices[j - playerCount] && loopCycle % 20 < 10) {
                        npcScreenPos(entity, entity.height + 15);
                        if (spriteDrawX > -1)
                            headIconsHint[0].drawSprite(spriteDrawX - 12, spriteDrawY - 28);
                    }
                }
                if (entity.textSpoken != null && (j >= playerCount || publicChatMode == 0 || publicChatMode == 3
                        || publicChatMode == 1 && isFriendOrSelf(((Player) obj).name))) {
                    npcScreenPos(entity, entity.height);
                    if (spriteDrawX > -1 && anInt974 < anInt975) {
                        anIntArray979[anInt974] = boldText.method384(entity.textSpoken) / 2;
                        anIntArray978[anInt974] = boldText.anInt1497;
                        anIntArray976[anInt974] = spriteDrawX;
                        anIntArray977[anInt974] = spriteDrawY;
                        anIntArray980[anInt974] = entity.anInt1513;
                        anIntArray981[anInt974] = entity.anInt1531;
                        anIntArray982[anInt974] = entity.textCycle;
                        aStringArray983[anInt974++] = entity.textSpoken;
                        if (anInt1249 == 0 && entity.anInt1531 >= 1 && entity.anInt1531 <= 3) {
                            anIntArray978[anInt974] += 10;
                            anIntArray977[anInt974] += 5;
                        }
                        if (anInt1249 == 0 && entity.anInt1531 == 4)
                            anIntArray979[anInt974] = 60;
                        if (anInt1249 == 0 && entity.anInt1531 == 5)
                            anIntArray978[anInt974] += 5;
                    }
                }
                if (entity.loopCycleStatus > loopCycle) {
                    npcScreenPos(entity, entity.height + 15);
                    if (ClientSettings.getBoolean("hp_above_head")) {
                    	newBoldFont.drawCenteredString(
								(entity.currentHealth / 10) + "/" + (entity.maxHealth / 10), spriteDrawX,
								spriteDrawY - 35, 0xff0000, 0);
					}
                    if (spriteDrawX > -1) {
                        if (!ClientSettings.getBoolean("new_hitbar")) {
                            int drawingWidth = 30;
                            if (obj instanceof Npc) {
                                Npc npc = (Npc) obj;
                                if (npc.definition != null && npc.definition.size >= 5) {
                                    drawingWidth = npc.definition.size * 30;
                                }
                            }

                            int filledPixels = (int) Math.max(1,
                                    Math.ceil((entity.currentHealth * drawingWidth) / entity.maxHealth));
                            if (filledPixels > drawingWidth) {
                                filledPixels = drawingWidth;
                            }
                            if (entity.currentHealth == 0) {
                                filledPixels = 0;
                            }

                            DrawingArea.drawPixels(spriteDrawX - drawingWidth / 2,
                                    spriteDrawY - 3,
                                    filledPixels,
                                    5,
                                    65280);
                            DrawingArea.drawPixels((spriteDrawX - drawingWidth / 2) + filledPixels,
                                    spriteDrawY - 3,
                                    drawingWidth - filledPixels,
                                    5,
                                    0xff0000);
                        } else {
                            int barWidth = 56;
                            int percent = (entity.currentHealth * barWidth) / entity.maxHealth;
                            if (percent > barWidth)
                                percent = barWidth;

                            sprites.get(173).drawSprite(spriteDrawX - 28, spriteDrawY - 5);
                            sprites.get(172).getSubImage(sprites.get(172).copy(), 0, 0, percent, 7)
                                    .drawSprite(spriteDrawX - 28, spriteDrawY - 5);
                        }
                    }
                }

                for (int j1 = 0; j1 < 4; j1++) {
                    if (entity.hitsLoopCycle[j1] > loopCycle) {
                        npcScreenPos(entity, entity.height / 2);
                        if (spriteDrawX > -1) {
                            if (ClientSettings.getInt("hitmarks") == 602) {
                                if (j1 == 1)
                                    spriteDrawY += 20;
                                if (j1 == 2) {
                                    spriteDrawY += 40;
                                }
                                if (j1 == 3) {
                                    spriteDrawY += 60;
                                }
                            } else {
                                if (j1 == 1)
                                    spriteDrawY -= 20;
                                if (j1 == 2) {
                                    spriteDrawX -= 15;
                                    spriteDrawY -= 10;
                                }
                                if (j1 == 3) {
                                    spriteDrawX += 15;
                                    spriteDrawY -= 10;
                                }
                            }

                            /**
                             * Draw hitmark
                             */
                            int hitMarkType = entity.hitMarkTypes[j1];

                            int hit = entity.hitArray[j1];

                            if (!ClientSettings.getBoolean("constitution")) {
                                hit = (int) Math.ceil(((double) hit) / 10d);
                            }

                            if (hitMarkType == 0 || hitMarkType == 1
                                    || hitMarkType == 2 && ClientSettings.getInt("hitmarks") == 602) {
                                /**
                                 * Hit/block
                                 */
                                if (ClientSettings.getInt("hitmarks") == 562) {
                                    /**
                                     * 562
                                     */
                                    if (hitMarkType == 0) {
                                        sprites.get(165).drawAdvancedSprite(spriteDrawX - 9,
                                                spriteDrawY - 12);
                                    } else {
                                        if (hit >= 100) {
                                            sprites.get(167).drawAdvancedSprite(spriteDrawX - 18,
                                                    spriteDrawY - 13);
                                        } else {
                                            sprites.get(166).drawAdvancedSprite(spriteDrawX - 12,
                                                    spriteDrawY - 12);
                                        }
                                    }
                                } else if (ClientSettings.getInt("hitmarks") == 602) {

                                    int opacity = 256 - entity.hitsOpacityCycle[j1];
                                    int icon = entity.hitsIcon[j1];
                                    int offset = entity.hitsOpacityCycle[j1] / 3;
                                    if (offset > 28)
                                        offset = 28;
                                    if (hitMarkType == 0) {
                                        spriteDrawY -= 10;
                                        sprites.get(168).drawTransparentSprite(spriteDrawX - 12,
                                                spriteDrawY - 12 - offset, opacity);
                                    } else if (hitMarkType == 2) {
                                        int hitSprite = hit <= 9 ? 470 : hit <= 99 ? 471 : 472;
                                        sprites.get(hitSprite).drawTransparentSprite(
                                                spriteDrawX - (sprites.get(hitSprite).myWidth / 2),
                                                spriteDrawY - 16 - offset, opacity);
                                    } else {
                                        int hitSprite = hit <= 9 ? 169 : hit <= 99 ? 170 : 171;
                                        sprites.get(hitSprite).drawTransparentSprite(
                                                spriteDrawX - (sprites.get(hitSprite).myWidth / 2),
                                                spriteDrawY - 16 - offset, opacity);

                                        int sprite = icon == 0 ? 1001 : icon == 1 ? 1002 : icon == 2 ? 1003 : -1;
                                        if (sprite != -1) {
                                            sprites.get(sprite).drawTransparentSprite(
                                                    spriteDrawX - (sprites.get(hitSprite).myWidth / 2)
                                                            - sprites.get(sprite).myWidth - 2,
                                                    spriteDrawY - 16 - offset - 2, opacity);
                                        }
                                    }

                                    entity.hitsOpacityCycle[j1] += 2;

                                    if (entity.hitsOpacityCycle[j1] > 256) {
                                        entity.hitsOpacityCycle[j1] = 256;
                                    }
                                } else {
                                    /**
                                     * 317
                                     */
                                    hitMarks[hitMarkType].drawSprite(spriteDrawX - 12,
                                            spriteDrawY - 12);
                                }
                            } else {
                                /**
                                 * Other hitmarks
                                 */
                                hitMarks[hitMarkType].drawSprite(spriteDrawX - 12,
                                        spriteDrawY - 12);
                            }

                            if (!(ClientSettings.getInt("hitmarks") == 602 && hitMarkType == 0)) {
                                if (!(ClientSettings.getInt("hitmarks") == 562
                                        || ClientSettings.getInt("hitmarks") == 602)
                                        || (ClientSettings.getInt("hitmarks") == 562
                                        || ClientSettings.getInt("hitmarks") == 602)) {

                                    if (ClientSettings.getInt("hitmarks") == 602) {
                                        int opacity = 256 - entity.hitsOpacityCycle[j1];
                                        int offset = entity.hitsOpacityCycle[j1] / 3;

                                        if (offset > 28)
                                            offset = 28;

                                        if (opacity < 0) {
                                            opacity = 0;
                                        }

                                        int xOffset = -8;

                                        if (hit > 99) {
                                            xOffset = -8;
                                        } else if (hit > 9) {
                                            xOffset = -8;
                                        }

                                        newBoldFont.drawCenteredString("<trans=" + opacity + ">" + String.valueOf(
                                                        hit),
                                                spriteDrawX + xOffset + 8,
                                                spriteDrawY + 4 + -6 - offset,
                                                0xffffff,
                                                0);
                                    } else if (ClientSettings.getInt("hitmarks") == 562) {
                                    	newBoldFont.drawCenteredString(String.valueOf(hit),
                                                spriteDrawX - 1,
                                                spriteDrawY + 4,
                                                0xffffff,
                                                0);
                                    } else {
                                    	  int opacity = 256 - entity.hitsOpacityCycle[j1];
      									newSmallFont.drawCenteredString("<trans=" + opacity + ">" + String.valueOf(hit),
                                                    spriteDrawX - 1,
                                                spriteDrawY + 4,
                                                0xffffff,
                                                0);
                                    }
                                } else {
                                	  int opacity = 256 - entity.hitsOpacityCycle[j1];
									newSmallFont.drawCenteredString("<trans=" + opacity + ">" + String.valueOf(hit),
                                            spriteDrawX - 1,
                                            spriteDrawY + 4,
                                            0xffffff,
                                            0);
                                }
                            }
                        }
                    }
                }
            }

            for (int k = 0; k < anInt974; k++) {
                int k1 = anIntArray976[k];
                int l1 = anIntArray977[k];
                int j2 = anIntArray979[k];
                int k2 = anIntArray978[k];
                boolean flag = true;
                while (flag) {
                    flag = false;
                    for (int l2 = 0; l2 < k; l2++)
                        if (l1 + 2 > anIntArray977[l2] - anIntArray978[l2] && l1 - k2 < anIntArray977[l2] + 2
                                && k1 - j2 < anIntArray976[l2] + anIntArray979[l2]
                                && k1 + j2 > anIntArray976[l2] - anIntArray979[l2]
                                && anIntArray977[l2] - anIntArray978[l2] < l1) {
                            l1 = anIntArray977[l2] - anIntArray978[l2];
                            flag = true;
                        }

                }
                spriteDrawX = anIntArray976[k];
                spriteDrawY = anIntArray977[k] = l1;
                String s = aStringArray983[k];
                if (anInt1249 == 0) {
                    int i3 = 0xffff00;
                    if (anIntArray980[k] < 6)
                        i3 = anIntArray965[anIntArray980[k]];
                    if (anIntArray980[k] == 6)
                        i3 = anInt1265 % 20 >= 10 ? 0xffff00 : 0xff0000;
                    if (anIntArray980[k] == 7)
                        i3 = anInt1265 % 20 >= 10 ? 65535 : 255;
                    if (anIntArray980[k] == 8)
                        i3 = anInt1265 % 20 >= 10 ? 0x80ff80 : 45056;
                    if (anIntArray980[k] == 9) {
                        int j3 = 150 - anIntArray982[k];
                        if (j3 < 50)
                            i3 = 0xff0000 + 1280 * j3;
                        else if (j3 < 100)
                            i3 = 0xffff00 - 0x50000 * (j3 - 50);
                        else if (j3 < 150)
                            i3 = 65280 + 5 * (j3 - 100);
                    }
                    if (anIntArray980[k] == 10) {
                        int k3 = 150 - anIntArray982[k];
                        if (k3 < 50)
                            i3 = 0xff0000 + 5 * k3;
                        else if (k3 < 100)
                            i3 = 0xff00ff - 0x50000 * (k3 - 50);
                        else if (k3 < 150)
                            i3 = (255 + 0x50000 * (k3 - 100)) - 5 * (k3 - 100);
                    }
                    if (anIntArray980[k] == 11) {
                        int l3 = 150 - anIntArray982[k];
                        if (l3 < 50)
                            i3 = 0xffffff - 0x50005 * l3;
                        else if (l3 < 100)
                            i3 = 65280 + 0x50005 * (l3 - 50);
                        else if (l3 < 150)
                            i3 = 0xffffff - 0x50000 * (l3 - 100);
                    }
                    if (anIntArray981[k] == 0) {
                        boldText.drawText(0, s, spriteDrawY + 1, spriteDrawX);
                        boldText.drawText(i3, s, spriteDrawY, spriteDrawX);
                    }
                    if (anIntArray981[k] == 1) {
                        boldText.method386(0, s, spriteDrawX, anInt1265, spriteDrawY + 1);
                        boldText.method386(i3, s, spriteDrawX, anInt1265, spriteDrawY);
                    }
                    if (anIntArray981[k] == 2) {
                        boldText.method387(spriteDrawX, s, anInt1265, spriteDrawY + 1, 0);
                        boldText.method387(spriteDrawX, s, anInt1265, spriteDrawY, i3);
                    }
                    if (anIntArray981[k] == 3) {
                        boldText.method388(150 - anIntArray982[k],
                                s,
                                anInt1265,
                                spriteDrawY + 1,
                                spriteDrawX,
                                0);
                        boldText.method388(150 - anIntArray982[k],
                                s,
                                anInt1265,
                                spriteDrawY,
                                spriteDrawX,
                                i3);
                    }
                    if (anIntArray981[k] == 4) {
                        int i4 = boldText.method384(s);
                        int k4 = ((150 - anIntArray982[k]) * (i4 + 100)) / 150;
                        DrawingArea.setDrawingArea(334, spriteDrawX - 50, spriteDrawX + 50, 0);
                        boldText.method385(0, s, spriteDrawY + 1, (spriteDrawX + 50) - k4);
                        boldText.method385(i3, s, spriteDrawY, (spriteDrawX + 50) - k4);
                        DrawingArea.defaultDrawingAreaSize();
                    }
                    if (anIntArray981[k] == 5) {
                        int j4 = 150 - anIntArray982[k];
                        int l4 = 0;
                        if (j4 < 25)
                            l4 = j4 - 25;
                        else if (j4 > 125)
                            l4 = j4 - 125;
                        DrawingArea.setDrawingArea(spriteDrawY + 5,
                                0,
                                512,
                                spriteDrawY - boldText.anInt1497 - 1);
                        boldText.drawText(0, s, spriteDrawY + 1 + l4, spriteDrawX);
                        boldText.drawText(i3, s, spriteDrawY + l4, spriteDrawX);
                        DrawingArea.defaultDrawingAreaSize();
                    }
                } else {
                    boldText.drawText(0, s, spriteDrawY + 1, spriteDrawX);
                    boldText.drawText(0xffff00, s, spriteDrawY, spriteDrawX);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void delFriend(long l) {
        try {
            if (l == 0L)
                return;
            for (int i = 0; i < friendsCount; i++) {
                if (friendsListAsLongs[i] != l)
                    continue;
                friendsCount--;
                for (int j = i; j < friendsCount; j++) {
                    friendsList[j] = friendsList[j + 1];
                    friendsNodeIDs[j] = friendsNodeIDs[j + 1];
                    friendsListAsLongs[j] = friendsListAsLongs[j + 1];
                }

                stream.createFrame(215);
                stream.writeQWord(l);
                break;
            }
        } catch (RuntimeException runtimeexception) {
            Signlink.reporterror("18622, " + false + ", " + l + ", " + runtimeexception.toString());
            throw new RuntimeException();
        }
    }

    public void drawSideIcons() {
        int xOffset = frameMode == ScreenMode.FIXED ? 0 : frameWidth - 247;
        int yOffset = frameMode == ScreenMode.FIXED ? 0 : frameHeight - 336;
        if (frameMode == ScreenMode.FIXED || frameMode != ScreenMode.FIXED && !changeTabArea) {
            for (int i = 0; i < sideIconsTab.length; i++) {
                if (tabInterfaceIDs[sideIconsTab[i]] != -1) {
                    if (sideIconsId[i] != -1) {
                        sideIcons[sideIconsId[i]].drawSprite(sideIconsX[i] + xOffset,
                                sideIconsY[i] + yOffset);
                    }
                }
            }
        } else if (changeTabArea && frameWidth < 1000) {
            int[] iconId = {0, 1, 2, 3, 4, 5, 6, -1, 8, 9, 7, 11, 12, 13};
            int[] iconX = {219, 189, 156, 126, 93, 62, 30, 219, 189, 156, 124, 92, 59, 28};
            int[] iconY = {67, 69, 67, 69, 72, 72, 69, 32, 29, 29, 32, 30, 33, 31, 32};
            for (int i = 0; i < sideIconsTab.length; i++) {
                if (tabInterfaceIDs[sideIconsTab[i]] != -1) {
                    if (iconId[i] != -1) {
                        sideIcons[iconId[i]].drawSprite(frameWidth - iconX[i],
                                frameHeight - iconY[i]);
                    }
                }
            }
        } else if (changeTabArea && frameWidth >= 1000) {
            int[] iconId = {0, 1, 2, 3, 4, 5, 6, -1, 8, 9, 7, 11, 12, 13};
            int[] iconX = {50, 80, 114, 143, 176, 208, 240, 242, 273, 306, 338, 370, 404, 433};
            int[] iconY = {30, 32, 30, 32, 34, 34, 32, 32, 29, 29, 32, 31, 32, 32, 32};
            for (int i = 0; i < sideIconsTab.length; i++) {
                if (tabInterfaceIDs[sideIconsTab[i]] != -1) {
                    if (iconId[i] != -1) {
                        sideIcons[iconId[i]].drawSprite(frameWidth - 461 + iconX[i],
                                frameHeight - iconY[i]);
                    }
                }
            }
        }
    }

    private void method37(int j) {
        if (!lowMem) {
            if (Texture.anIntArray1480[17] >= j) {
                Background background = Texture.aBackgroundArray1474s[17];
                int k = background.anInt1452 * background.anInt1453 - 1;
                int j1 = background.anInt1452 * anInt945 * 2;
                byte abyte0[] = background.aByteArray1450;
                byte abyte3[] = aByteArray912;
                for (int i2 = 0; i2 <= k; i2++)
                    abyte3[i2] = abyte0[i2 - j1 & k];

                background.aByteArray1450 = abyte3;
                aByteArray912 = abyte0;
                Texture.method370(17);
                anInt854++;
                if (anInt854 > 1235) {
                    anInt854 = 0;
                }
            }
            if (Texture.anIntArray1480[24] >= j) {
                Background background_1 = Texture.aBackgroundArray1474s[24];
                int l = background_1.anInt1452 * background_1.anInt1453 - 1;
                int k1 = background_1.anInt1452 * anInt945 * 2;
                byte abyte1[] = background_1.aByteArray1450;
                byte abyte4[] = aByteArray912;
                for (int j2 = 0; j2 <= l; j2++)
                    abyte4[j2] = abyte1[j2 - k1 & l];

                background_1.aByteArray1450 = abyte4;
                aByteArray912 = abyte1;
                Texture.method370(24);
            }
            if (Texture.anIntArray1480[34] >= j) {
                Background background_2 = Texture.aBackgroundArray1474s[34];
                int i1 = background_2.anInt1452 * background_2.anInt1453 - 1;
                int l1 = background_2.anInt1452 * anInt945 * 2;
                byte abyte2[] = background_2.aByteArray1450;
                byte abyte5[] = aByteArray912;
                for (int k2 = 0; k2 <= i1; k2++)
                    abyte5[k2] = abyte2[k2 - l1 & i1];

                background_2.aByteArray1450 = abyte5;
                aByteArray912 = abyte2;
                Texture.method370(34);
            }
            if (Texture.anIntArray1480[40] >= j) {
                Background background_2 = Texture.aBackgroundArray1474s[40];
                int i1 = background_2.anInt1452 * background_2.anInt1453 - 1;
                int l1 = background_2.anInt1452 * anInt945 * 2;
                byte abyte2[] = background_2.aByteArray1450;
                byte abyte5[] = aByteArray912;
                for (int k2 = 0; k2 <= i1; k2++)
                    abyte5[k2] = abyte2[k2 - l1 & i1];

                background_2.aByteArray1450 = abyte5;
                aByteArray912 = abyte2;
                Texture.method370(40);
            }
            if (Texture.anIntArray1480[59] >= j) {
                Background background_2 = Texture.aBackgroundArray1474s[59];
                int i1 = background_2.anInt1452 * background_2.anInt1453 - 1;
                int l1 = background_2.anInt1452 * anInt945 * 2;
                byte abyte2[] = background_2.aByteArray1450;
                byte abyte5[] = aByteArray912;
                for (int k2 = 0; k2 <= i1; k2++)
                    abyte5[k2] = abyte2[k2 - l1 & i1];

                background_2.aByteArray1450 = abyte5;
                aByteArray912 = abyte2;
                Texture.method370(59);
            }
            if (Texture.anIntArray1480[116] >= j) {
                Background background_2 = Texture.aBackgroundArray1474s[116];
                int i1 = background_2.anInt1452 * background_2.anInt1453 - 1;
                int l1 = background_2.anInt1452 * anInt945 * 2;
                byte abyte2[] = background_2.aByteArray1450;
                byte abyte5[] = aByteArray912;
                for (int k2 = 0; k2 <= i1; k2++)
                    abyte5[k2] = abyte2[k2 - l1 & i1];

                background_2.aByteArray1450 = abyte5;
                aByteArray912 = abyte2;
                Texture.method370(116);
            }
            if (Texture.anIntArray1480[98] >= j) {
                Background background_2 = Texture.aBackgroundArray1474s[98];
                int i1 = background_2.anInt1452 * background_2.anInt1453 - 1;
                int l1 = background_2.anInt1452 * anInt945 * 2;
                byte abyte2[] = background_2.aByteArray1450;
                byte abyte5[] = aByteArray912;
                for (int k2 = 0; k2 <= i1; k2++)
                    abyte5[k2] = abyte2[k2 - l1 & i1];

                background_2.aByteArray1450 = abyte5;
                aByteArray912 = abyte2;
                Texture.method370(98);
            }
            if (Texture.anIntArray1480[157] >= j) {
                Background background_2 = Texture.aBackgroundArray1474s[157];
                int i1 = background_2.anInt1452 * background_2.anInt1453 - 1;
                int l1 = background_2.anInt1452 * anInt945 * 2;
                byte abyte2[] = background_2.aByteArray1450;
                byte abyte5[] = aByteArray912;
                for (int k2 = 0; k2 <= i1; k2++)
                    abyte5[k2] = abyte2[k2 - l1 & i1];

                background_2.aByteArray1450 = abyte5;
                aByteArray912 = abyte2;
                Texture.method370(157);
            }
            if (Texture.anIntArray1480[107] >= j) {
                Background background_2 = Texture.aBackgroundArray1474s[107];
                int i1 = background_2.anInt1452 * background_2.anInt1453 - 1;
                int l1 = background_2.anInt1452 * anInt945 * 2;
                byte abyte2[] = background_2.aByteArray1450;
                byte abyte5[] = aByteArray912;
                for (int k2 = 0; k2 <= i1; k2++)
                    abyte5[k2] = abyte2[k2 - l1 & i1];

                background_2.aByteArray1450 = abyte5;
                aByteArray912 = abyte2;
                Texture.method370(107);
            }

            if (Texture.anIntArray1480[91] >= j) {
                Background background_2 = Texture.aBackgroundArray1474s[91];
                int i1 = background_2.anInt1452 * background_2.anInt1453 - 1;
                int l1 = background_2.anInt1452 * anInt945 * 2;
                byte abyte2[] = background_2.aByteArray1450;
                byte abyte5[] = aByteArray912;
                for (int k2 = 0; k2 <= i1; k2++)
                    abyte5[k2] = abyte2[k2 - l1 & i1];

                background_2.aByteArray1450 = abyte5;
                aByteArray912 = abyte2;
                Texture.method370(91);
            } // arlo
            if (Texture.anIntArray1480[92] >= j) {
                Background background_2 = Texture.aBackgroundArray1474s[92];
                int i1 = background_2.anInt1452 * background_2.anInt1453 - 1;
                int l1 = background_2.anInt1452 * anInt945 * 2;
                byte abyte2[] = background_2.aByteArray1450;
                byte abyte5[] = aByteArray912;
                for (int k2 = 0; k2 <= i1; k2++)
                    abyte5[k2] = abyte2[k2 - l1 & i1];

                background_2.aByteArray1450 = abyte5;
                aByteArray912 = abyte2;
                Texture.method370(92);
            }
            if (Texture.anIntArray1480[208] >= j) {
                Background background_2 = Texture.aBackgroundArray1474s[208];
                int i1 = background_2.anInt1452 * background_2.anInt1453 - 1;
                int l1 = background_2.anInt1452 * anInt945 * 2;
                byte abyte2[] = background_2.aByteArray1450;
                byte abyte5[] = aByteArray912;
                for (int k2 = 0; k2 <= i1; k2++)
                    abyte5[k2] = abyte2[k2 - l1 & i1];

                background_2.aByteArray1450 = abyte5;
                aByteArray912 = abyte2;
                Texture.method370(208);
            }
            if (Texture.anIntArray1480[191] >= j) {
                Background background_2 = Texture.aBackgroundArray1474s[191];
                int i1 = background_2.anInt1452 * background_2.anInt1453 - 1;
                int l1 = background_2.anInt1452 * anInt945 * 2;
                byte abyte2[] = background_2.aByteArray1450;
                byte abyte5[] = aByteArray912;
                for (int k2 = 0; k2 <= i1; k2++)
                    abyte5[k2] = abyte2[k2 - l1 & i1];

                background_2.aByteArray1450 = abyte5;
                aByteArray912 = abyte2;
                Texture.method370(191);
            }
            if (Texture.anIntArray1480[153] >= j) {
                Background background_2 = Texture.aBackgroundArray1474s[153];
                int i1 = background_2.anInt1452 * background_2.anInt1453 - 1;
                int l1 = background_2.anInt1452 * anInt945 * 2;
                byte abyte2[] = background_2.aByteArray1450;
                byte abyte5[] = aByteArray912;
                for (int k2 = 0; k2 <= i1; k2++)
                    abyte5[k2] = abyte2[k2 - l1 & i1];

                background_2.aByteArray1450 = abyte5;
                aByteArray912 = abyte2;
                Texture.method370(153);
            }
            if (Texture.anIntArray1480[95] >= j) {
                Background background_2 = Texture.aBackgroundArray1474s[95];
                int i1 = background_2.anInt1452 * background_2.anInt1453 - 1;
                int l1 = background_2.anInt1452 * anInt945 * 2;
                byte abyte2[] = background_2.aByteArray1450;
                byte abyte5[] = aByteArray912;
                for (int k2 = 0; k2 <= i1; k2++)
                    abyte5[k2] = abyte2[k2 - l1 & i1];

                background_2.aByteArray1450 = abyte5;
                aByteArray912 = abyte2;
                Texture.method370(95);
            }
          
            if (Texture.anIntArray1480[177] >= j) {
                Background background_2 = Texture.aBackgroundArray1474s[177];
                int i1 = background_2.anInt1452 * background_2.anInt1453 - 1;
                int l1 = background_2.anInt1452 * anInt945 * 2;
                byte abyte2[] = background_2.aByteArray1450;
                byte abyte5[] = aByteArray912;
                for (int k2 = 0; k2 <= i1; k2++)
                    abyte5[k2] = abyte2[k2 - l1 & i1];

                background_2.aByteArray1450 = abyte5;
                aByteArray912 = abyte2;
                Texture.method370(177);
            }
            if (Texture.anIntArray1480[180] >= j) {
                Background background_2 = Texture.aBackgroundArray1474s[180];
                int i1 = background_2.anInt1452 * background_2.anInt1453 - 1;
                int l1 = background_2.anInt1452 * anInt945 * 2;
                byte abyte2[] = background_2.aByteArray1450;
                byte abyte5[] = aByteArray912;
                for (int k2 = 0; k2 <= i1; k2++)
                    abyte5[k2] = abyte2[k2 - l1 & i1];

                background_2.aByteArray1450 = abyte5;
                aByteArray912 = abyte2;
                Texture.method370(180);
            }
            if (Texture.anIntArray1480[172] >= j) {
                Background background_2 = Texture.aBackgroundArray1474s[172];
                int i1 = background_2.anInt1452 * background_2.anInt1453 - 1;
                int l1 = background_2.anInt1452 * anInt945 * 2;
                byte abyte2[] = background_2.aByteArray1450;
                byte abyte5[] = aByteArray912;
                for (int k2 = 0; k2 <= i1; k2++)
                    abyte5[k2] = abyte2[k2 - l1 & i1];

                background_2.aByteArray1450 = abyte5;
                aByteArray912 = abyte2;
                Texture.method370(172);
            }
            if (Texture.anIntArray1480[171] >= j) {
                Background background_2 = Texture.aBackgroundArray1474s[171];
                int i1 = background_2.anInt1452 * background_2.anInt1453 - 1;
                int l1 = background_2.anInt1452 * anInt945 * 2;
                byte abyte2[] = background_2.aByteArray1450;
                byte abyte5[] = aByteArray912;
                for (int k2 = 0; k2 <= i1; k2++)
                    abyte5[k2] = abyte2[k2 - l1 & i1];

                background_2.aByteArray1450 = abyte5;
                aByteArray912 = abyte2;
                Texture.method370(171);
            }
            if (Texture.anIntArray1480[185] >= j) {
                Background background_2 = Texture.aBackgroundArray1474s[185];
                int i1 = background_2.anInt1452 * background_2.anInt1453 - 1;
                int l1 = background_2.anInt1452 * anInt945 * 2;
                byte abyte2[] = background_2.aByteArray1450;
                byte abyte5[] = aByteArray912;
                for (int k2 = 0; k2 <= i1; k2++)
                    abyte5[k2] = abyte2[k2 - l1 & i1];

                background_2.aByteArray1450 = abyte5;
                aByteArray912 = abyte2;
                Texture.method370(185);
            }
            if (Texture.anIntArray1480[183] >= j) {
                Background background_2 = Texture.aBackgroundArray1474s[183];
                int i1 = background_2.anInt1452 * background_2.anInt1453 - 1;
                int l1 = background_2.anInt1452 * anInt945 * 2;
                byte abyte2[] = background_2.aByteArray1450;
                byte abyte5[] = aByteArray912;
                for (int k2 = 0; k2 <= i1; k2++)
                    abyte5[k2] = abyte2[k2 - l1 & i1];

                background_2.aByteArray1450 = abyte5;
                aByteArray912 = abyte2;
                Texture.method370(183);
            }
            if (Texture.anIntArray1480[169] >= j) {
                Background background_2 = Texture.aBackgroundArray1474s[169];
                int i1 = background_2.anInt1452 * background_2.anInt1453 - 1;
                int l1 = background_2.anInt1452 * anInt945 * 2;
                byte abyte2[] = background_2.aByteArray1450;
                byte abyte5[] = aByteArray912;
                for (int k2 = 0; k2 <= i1; k2++)
                    abyte5[k2] = abyte2[k2 - l1 & i1];

                background_2.aByteArray1450 = abyte5;
                aByteArray912 = abyte2;
                Texture.method370(169);
            }
            if (Texture.anIntArray1480[167] >= j) {
                Background background_2 = Texture.aBackgroundArray1474s[167];
                int i1 = background_2.anInt1452 * background_2.anInt1453 - 1;
                int l1 = background_2.anInt1452 * anInt945 * 2;
                byte abyte2[] = background_2.aByteArray1450;
                byte abyte5[] = aByteArray912;
                for (int k2 = 0; k2 <= i1; k2++)
                    abyte5[k2] = abyte2[k2 - l1 & i1];

                background_2.aByteArray1450 = abyte5;
                aByteArray912 = abyte2;
                Texture.method370(167);
            }
            if (Texture.anIntArray1480[161] >= j) {
                Background background_2 = Texture.aBackgroundArray1474s[161];
                int i1 = background_2.anInt1452 * background_2.anInt1453 - 1;
                int l1 = background_2.anInt1452 * anInt945 * 2;
                byte abyte2[] = background_2.aByteArray1450;
                byte abyte5[] = aByteArray912;
                for (int k2 = 0; k2 <= i1; k2++)
                    abyte5[k2] = abyte2[k2 - l1 & i1];

                background_2.aByteArray1450 = abyte5;
                aByteArray912 = abyte2;
                Texture.method370(161);
            }
            if (Texture.anIntArray1480[154] >= j) {
                Background background_2 = Texture.aBackgroundArray1474s[154];
                int i1 = background_2.anInt1452 * background_2.anInt1453 - 1;
                int l1 = background_2.anInt1452 * anInt945 * 2;
                byte abyte2[] = background_2.aByteArray1450;
                byte abyte5[] = aByteArray912;
                for (int k2 = 0; k2 <= i1; k2++)
                    abyte5[k2] = abyte2[k2 - l1 & i1];

                background_2.aByteArray1450 = abyte5;
                aByteArray912 = abyte2;
                Texture.method370(154);
            }
            if (Texture.anIntArray1480[134] >= j) {
                Background background_2 = Texture.aBackgroundArray1474s[134];
                int i1 = background_2.anInt1452 * background_2.anInt1453 - 1;
                int l1 = background_2.anInt1452 * anInt945 * 2;
                byte abyte2[] = background_2.aByteArray1450;
                byte abyte5[] = aByteArray912;
                for (int k2 = 0; k2 <= i1; k2++)
                    abyte5[k2] = abyte2[k2 - l1 & i1];

                background_2.aByteArray1450 = abyte5;
                aByteArray912 = abyte2;
                Texture.method370(134);
            }
            if (Texture.anIntArray1480[77] >= j) {
                Background background_2 = Texture.aBackgroundArray1474s[77];
                int i1 = background_2.anInt1452 * background_2.anInt1453 - 1;
                int l1 = background_2.anInt1452 * anInt945 * 2;
                byte abyte2[] = background_2.aByteArray1450;
                byte abyte5[] = aByteArray912;
                for (int k2 = 0; k2 <= i1; k2++)
                    abyte5[k2] = abyte2[k2 - l1 & i1];

                background_2.aByteArray1450 = abyte5;
                aByteArray912 = abyte2;
                Texture.method370(77);
            }
            if (Texture.anIntArray1480[159] >= j) {
                Background background_2 = Texture.aBackgroundArray1474s[159];
                int i1 = background_2.anInt1452 * background_2.anInt1453 - 1;
                int l1 = background_2.anInt1452 * anInt945 * 2;
                byte abyte2[] = background_2.aByteArray1450;
                byte abyte5[] = aByteArray912;
                for (int k2 = 0; k2 <= i1; k2++)
                    abyte5[k2] = abyte2[k2 - l1 & i1];

                background_2.aByteArray1450 = abyte5;
                aByteArray912 = abyte2;
                Texture.method370(159);
            }
          
            if (Texture.anIntArray1480[85] >= j) {
                Background background_2 = Texture.aBackgroundArray1474s[85];
                int i1 = background_2.anInt1452 * background_2.anInt1453 - 1;
                int l1 = background_2.anInt1452 * anInt945 * 2;
                byte abyte2[] = background_2.aByteArray1450;
                byte abyte5[] = aByteArray912;
                for (int k2 = 0; k2 <= i1; k2++)
                    abyte5[k2] = abyte2[k2 - l1 & i1];

                background_2.aByteArray1450 = abyte5;
                aByteArray912 = abyte2;
                Texture.method370(85);
            }
            if (Texture.anIntArray1480[89] >= j) {
                Background background_2 = Texture.aBackgroundArray1474s[89];
                int i1 = background_2.anInt1452 * background_2.anInt1453 - 1;
                int l1 = background_2.anInt1452 * anInt945 * 2;
                byte abyte2[] = background_2.aByteArray1450;
                byte abyte5[] = aByteArray912;
                for (int k2 = 0; k2 <= i1; k2++)
                    abyte5[k2] = abyte2[k2 - l1 & i1];

                background_2.aByteArray1450 = abyte5;
                aByteArray912 = abyte2;
                Texture.method370(89);
            }
            if (Texture.anIntArray1480[26] >= j) {
                Background background_2 = Texture.aBackgroundArray1474s[26];
                int i1 = background_2.anInt1452 * background_2.anInt1453 - 1;
                int l1 = background_2.anInt1452 * anInt945 * 2;
                byte abyte2[] = background_2.aByteArray1450;
                byte abyte5[] = aByteArray912;
                for (int k2 = 0; k2 <= i1; k2++)
                    abyte5[k2] = abyte2[k2 - l1 & i1];

                background_2.aByteArray1450 = abyte5;
                aByteArray912 = abyte2;
                Texture.method370(26);
            }
            if (Texture.anIntArray1480[86] >= j) {
                Background background_2 = Texture.aBackgroundArray1474s[86];
                int i1 = background_2.anInt1452 * background_2.anInt1453 - 1;
                int l1 = background_2.anInt1452 * anInt945 * 2;
                byte abyte2[] = background_2.aByteArray1450;
                byte abyte5[] = aByteArray912;
                for (int k2 = 0; k2 <= i1; k2++)
                    abyte5[k2] = abyte2[k2 - l1 & i1];

                background_2.aByteArray1450 = abyte5;
                aByteArray912 = abyte2;
                Texture.method370(86);
            }
            if (Texture.anIntArray1480[129] >= j) {
                Background background_2 = Texture.aBackgroundArray1474s[129];
                int i1 = background_2.anInt1452 * background_2.anInt1453 - 1;
                int l1 = background_2.anInt1452 * anInt945 * 2;
                byte abyte2[] = background_2.aByteArray1450;
                byte abyte5[] = aByteArray912;
                for (int k2 = 0; k2 <= i1; k2++)
                    abyte5[k2] = abyte2[k2 - l1 & i1];

                background_2.aByteArray1450 = abyte5;
                aByteArray912 = abyte2;
                Texture.method370(129);
            }
            if (Texture.anIntArray1480[81] >= j) {
                Background background_2 = Texture.aBackgroundArray1474s[81];
                int i1 = background_2.anInt1452 * background_2.anInt1453 - 1;
                int l1 = background_2.anInt1452 * anInt945 * 2;
                byte abyte2[] = background_2.aByteArray1450;
                byte abyte5[] = aByteArray912;
                for (int k2 = 0; k2 <= i1; k2++)
                    abyte5[k2] = abyte2[k2 - l1 & i1];

                background_2.aByteArray1450 = abyte5;
                aByteArray912 = abyte2;
                Texture.method370(81);
            }
            if (Texture.anIntArray1480[141] >= j) {
                Background background_2 = Texture.aBackgroundArray1474s[141];
                int i1 = background_2.anInt1452 * background_2.anInt1453 - 1;
                int l1 = background_2.anInt1452 * anInt945 * 2;
                byte abyte2[] = background_2.aByteArray1450;
                byte abyte5[] = aByteArray912;
                for (int k2 = 0; k2 <= i1; k2++)
                    abyte5[k2] = abyte2[k2 - l1 & i1];

                background_2.aByteArray1450 = abyte5;
                aByteArray912 = abyte2;
                Texture.method370(141);
            }
            if (Texture.anIntArray1480[149] >= j) {
                Background background_2 = Texture.aBackgroundArray1474s[149];
                int i1 = background_2.anInt1452 * background_2.anInt1453 - 1;
                int l1 = background_2.anInt1452 * anInt945 * 2;
                byte abyte2[] = background_2.aByteArray1450;
                byte abyte5[] = aByteArray912;
                for (int k2 = 0; k2 <= i1; k2++)
                    abyte5[k2] = abyte2[k2 - l1 & i1];

                background_2.aByteArray1450 = abyte5;
                aByteArray912 = abyte2;
                Texture.method370(149);
            }
            if (Texture.anIntArray1480[93] >= j) {
                Background background_2 = Texture.aBackgroundArray1474s[93];
                int i1 = background_2.anInt1452 * background_2.anInt1453 - 1;
                int l1 = background_2.anInt1452 * anInt945 * 2;
                byte abyte2[] = background_2.aByteArray1450;
                byte abyte5[] = aByteArray912;
                for (int k2 = 0; k2 <= i1; k2++)
                    abyte5[k2] = abyte2[k2 - l1 & i1];

                background_2.aByteArray1450 = abyte5;
                aByteArray912 = abyte2;
                Texture.method370(93);
            }
            if (Texture.anIntArray1480[108] >= j) {
                Background background_2 = Texture.aBackgroundArray1474s[108];
                int i1 = background_2.anInt1452 * background_2.anInt1453 - 1;
                int l1 = background_2.anInt1452 * anInt945 * 2;
                byte abyte2[] = background_2.aByteArray1450;
                byte abyte5[] = aByteArray912;
                for (int k2 = 0; k2 <= i1; k2++)
                    abyte5[k2] = abyte2[k2 - l1 & i1];

                background_2.aByteArray1450 = abyte5;
                aByteArray912 = abyte2;
                Texture.method370(108);
            }
            if (Texture.anIntArray1480[122] >= j) {
                Background background_2 = Texture.aBackgroundArray1474s[122];
                int i1 = background_2.anInt1452 * background_2.anInt1453 - 1;
                int l1 = background_2.anInt1452 * anInt945 * 2;
                byte abyte2[] = background_2.aByteArray1450;
                byte abyte5[] = aByteArray912;
                for (int k2 = 0; k2 <= i1; k2++)
                    abyte5[k2] = abyte2[k2 - l1 & i1];

                background_2.aByteArray1450 = abyte5;
                aByteArray912 = abyte2;
                Texture.method370(122);
            }
            if (Texture.anIntArray1480[145] >= j) {
                Background background_2 = Texture.aBackgroundArray1474s[145];
                int i1 = background_2.anInt1452 * background_2.anInt1453 - 1;
                int l1 = background_2.anInt1452 * anInt945 * 2;
                byte abyte2[] = background_2.aByteArray1450;
                byte abyte5[] = aByteArray912;
                for (int k2 = 0; k2 <= i1; k2++)
                    abyte5[k2] = abyte2[k2 - l1 & i1];

                background_2.aByteArray1450 = abyte5;
                aByteArray912 = abyte2;
                Texture.method370(145);
            }
            if (Texture.anIntArray1480[113] >= j) {
                Background background_2 = Texture.aBackgroundArray1474s[113];
                int i1 = background_2.anInt1452 * background_2.anInt1453 - 1;
                int l1 = background_2.anInt1452 * anInt945 * 2;
                byte abyte2[] = background_2.aByteArray1450;
                byte abyte5[] = aByteArray912;
                for (int k2 = 0; k2 <= i1; k2++)
                    abyte5[k2] = abyte2[k2 - l1 & i1];

                background_2.aByteArray1450 = abyte5;
                aByteArray912 = abyte2;
                Texture.method370(113);
            }
            if (Texture.anIntArray1480[114] >= j) {
                Background background_2 = Texture.aBackgroundArray1474s[114];
                int i1 = background_2.anInt1452 * background_2.anInt1453 - 1;
                int l1 = background_2.anInt1452 * anInt945 * 2;
                byte abyte2[] = background_2.aByteArray1450;
                byte abyte5[] = aByteArray912;
                for (int k2 = 0; k2 <= i1; k2++)
                    abyte5[k2] = abyte2[k2 - l1 & i1];

                background_2.aByteArray1450 = abyte5;
                aByteArray912 = abyte2;
                Texture.method370(114);
            }
            if (Texture.anIntArray1480[104] >= j) {
                Background background_2 = Texture.aBackgroundArray1474s[104];
                int i1 = background_2.anInt1452 * background_2.anInt1453 - 1;
                int l1 = background_2.anInt1452 * anInt945 * 2;
                byte abyte2[] = background_2.aByteArray1450;
                byte abyte5[] = aByteArray912;
                for (int k2 = 0; k2 <= i1; k2++)
                    abyte5[k2] = abyte2[k2 - l1 & i1];

                background_2.aByteArray1450 = abyte5;
                aByteArray912 = abyte2;
                Texture.method370(104);
            }
            if (Texture.anIntArray1480[140] >= j) {
                Background background_2 = Texture.aBackgroundArray1474s[140];
                int i1 = background_2.anInt1452 * background_2.anInt1453 - 1;
                int l1 = background_2.anInt1452 * anInt945 * 2;
                byte abyte2[] = background_2.aByteArray1450;
                byte abyte5[] = aByteArray912;
                for (int k2 = 0; k2 <= i1; k2++)
                    abyte5[k2] = abyte2[k2 - l1 & i1];

                background_2.aByteArray1450 = abyte5;
                aByteArray912 = abyte2;
                Texture.method370(140);
            }
            if (Texture.anIntArray1480[97] >= j) {
                Background background_2 = Texture.aBackgroundArray1474s[97];
                int i1 = background_2.anInt1452 * background_2.anInt1453 - 1;
                int l1 = background_2.anInt1452 * anInt945 * 2;
                byte abyte2[] = background_2.aByteArray1450;
                byte abyte5[] = aByteArray912;
                for (int k2 = 0; k2 <= i1; k2++)
                    abyte5[k2] = abyte2[k2 - l1 & i1];

                background_2.aByteArray1450 = abyte5;
                aByteArray912 = abyte2;
                Texture.method370(97);
            }

            if (Texture.anIntArray1480[146] >= j) {
                Background background_2 = Texture.aBackgroundArray1474s[146];
                int i1 = background_2.anInt1452 * background_2.anInt1453 - 1;
                int l1 = background_2.anInt1452 * anInt945 * 2;
                byte abyte2[] = background_2.aByteArray1450;
                byte abyte5[] = aByteArray912;
                for (int k2 = 0; k2 <= i1; k2++)
                    abyte5[k2] = abyte2[k2 - l1 & i1];

                background_2.aByteArray1450 = abyte5;
                aByteArray912 = abyte2;
                Texture.method370(146);
            }

            if (Texture.anIntArray1480[199] >= j) {
                Background background_2 = Texture.aBackgroundArray1474s[199];
                int i1 = background_2.anInt1452 * background_2.anInt1453 - 1;
                int l1 = background_2.anInt1452 * anInt945 * 2;
                byte abyte2[] = background_2.aByteArray1450;
                byte abyte5[] = aByteArray912;
                for (int k2 = 0; k2 <= i1; k2++)
                    abyte5[k2] = abyte2[k2 - l1 & i1];

                background_2.aByteArray1450 = abyte5;
                aByteArray912 = abyte2;
                Texture.method370(199);
            }
            if (Texture.anIntArray1480[162] >= j) {
                Background background_2 = Texture.aBackgroundArray1474s[162];
                int i1 = background_2.anInt1452 * background_2.anInt1453 - 1;
                int l1 = background_2.anInt1452 * anInt945 * 2;
                byte abyte2[] = background_2.aByteArray1450;
                byte abyte5[] = aByteArray912;
                for (int k2 = 0; k2 <= i1; k2++)
                    abyte5[k2] = abyte2[k2 - l1 & i1];

                background_2.aByteArray1450 = abyte5;
                aByteArray912 = abyte2;
                Texture.method370(162);
            }
            if (Texture.anIntArray1480[142] >= j) {
                Background background_2 = Texture.aBackgroundArray1474s[142];
                int i1 = background_2.anInt1452 * background_2.anInt1453 - 1;
                int l1 = background_2.anInt1452 * anInt945 * 2;
                byte abyte2[] = background_2.aByteArray1450;
                byte abyte5[] = aByteArray912;
                for (int k2 = 0; k2 <= i1; k2++)
                    abyte5[k2] = abyte2[k2 - l1 & i1];

                background_2.aByteArray1450 = abyte5;
                aByteArray912 = abyte2;
                Texture.method370(142);
            }
            if (Texture.anIntArray1480[105] >= j) {
                Background background_2 = Texture.aBackgroundArray1474s[105];
                int i1 = background_2.anInt1452 * background_2.anInt1453 - 1;
                int l1 = background_2.anInt1452 * anInt945 * 2;
                byte abyte2[] = background_2.aByteArray1450;
                byte abyte5[] = aByteArray912;
                for (int k2 = 0; k2 <= i1; k2++)
                    abyte5[k2] = abyte2[k2 - l1 & i1];

                background_2.aByteArray1450 = abyte5;
                aByteArray912 = abyte2;
                Texture.method370(105);
            }
            if (Texture.anIntArray1480[83] >= j) {
                Background background_2 = Texture.aBackgroundArray1474s[83];
                int i1 = background_2.anInt1452 * background_2.anInt1453 - 1;
                int l1 = background_2.anInt1452 * anInt945 * 2;
                byte abyte2[] = background_2.aByteArray1450;
                byte abyte5[] = aByteArray912;
                for (int k2 = 0; k2 <= i1; k2++)
                    abyte5[k2] = abyte2[k2 - l1 & i1];

                background_2.aByteArray1450 = abyte5;
                aByteArray912 = abyte2;
                Texture.method370(83);
            }
            if (Texture.anIntArray1480[75] >= j) {
                Background background_2 = Texture.aBackgroundArray1474s[75];
                int i1 = background_2.anInt1452 * background_2.anInt1453 - 1;
                int l1 = background_2.anInt1452 * anInt945 * 2;
                byte abyte2[] = background_2.aByteArray1450;
                byte abyte5[] = aByteArray912;
                for (int k2 = 0; k2 <= i1; k2++)
                    abyte5[k2] = abyte2[k2 - l1 & i1];

                background_2.aByteArray1450 = abyte5;
                aByteArray912 = abyte2;
                Texture.method370(75);
            }
            if (Texture.anIntArray1480[115] >= j) {
                Background background_2 = Texture.aBackgroundArray1474s[115];
                int i1 = background_2.anInt1452 * background_2.anInt1453 - 1;
                int l1 = background_2.anInt1452 * anInt945 * 2;
                byte abyte2[] = background_2.aByteArray1450;
                byte abyte5[] = aByteArray912;
                for (int k2 = 0; k2 <= i1; k2++)
                    abyte5[k2] = abyte2[k2 - l1 & i1];

                background_2.aByteArray1450 = abyte5;
                aByteArray912 = abyte2;
                Texture.method370(115);
            }

            if (Texture.anIntArray1480[106] >= j) {
                Background background_2 = Texture.aBackgroundArray1474s[106];
                int i1 = background_2.anInt1452 * background_2.anInt1453 - 1;
                int l1 = background_2.anInt1452 * anInt945 * 2;
                byte abyte2[] = background_2.aByteArray1450;
                byte abyte5[] = aByteArray912;
                for (int k2 = 0; k2 <= i1; k2++)
                    abyte5[k2] = abyte2[k2 - l1 & i1];

                background_2.aByteArray1450 = abyte5;
                aByteArray912 = abyte2;
                Texture.method370(106);
            }
            if (Texture.anIntArray1480[84] >= j) {
                Background background_2 = Texture.aBackgroundArray1474s[84];
                int i1 = background_2.anInt1452 * background_2.anInt1453 - 1;
                int l1 = background_2.anInt1452 * anInt945 * 2;
                byte abyte2[] = background_2.aByteArray1450;
                byte abyte5[] = aByteArray912;
                for (int k2 = 0; k2 <= i1; k2++)
                    abyte5[k2] = abyte2[k2 - l1 & i1];

                background_2.aByteArray1450 = abyte5;
                aByteArray912 = abyte2;
                Texture.method370(84);
            }
            if (Texture.anIntArray1480[76] >= j) {
                Background background_2 = Texture.aBackgroundArray1474s[76];
                int i1 = background_2.anInt1452 * background_2.anInt1453 - 1;
                int l1 = background_2.anInt1452 * anInt945 * 2;
                byte abyte2[] = background_2.aByteArray1450;
                byte abyte5[] = aByteArray912;
                for (int k2 = 0; k2 <= i1; k2++)
                    abyte5[k2] = abyte2[k2 - l1 & i1];

                background_2.aByteArray1450 = abyte5;
                aByteArray912 = abyte2;
                Texture.method370(76);
            }
        }
    }

    private void method38() {
        for (int i = -1; i < playerCount; i++) {
            int j;
            if (i == -1)
                j = myPlayerIndex;
            else
                j = playerIndices[i];
            Player player = playerArray[j];
            if (player != null && player.textCycle > 0) {
                player.textCycle--;
                if (player.textCycle == 0)
                    player.textSpoken = null;
            }
        }
        for (int k = 0; k < npcCount; k++) {
            int l = npcIndices[k];
            Npc npc = npcArray[l];
            if (npc != null && npc.textCycle > 0) {
                npc.textCycle--;
                if (npc.textCycle == 0)
                    npc.textSpoken = null;
            }
        }
    }

    private void calcCameraPos() {
        int i = anInt1098 * 128 + 64;
        int j = anInt1099 * 128 + 64;
        int k = method42(plane, j, i) - anInt1100;
        if (xCameraPos < i) {
            xCameraPos += anInt1101 + ((i - xCameraPos) * anInt1102) / 1000;
            if (xCameraPos > i)
                xCameraPos = i;
        }
        if (xCameraPos > i) {
            xCameraPos -= anInt1101 + ((xCameraPos - i) * anInt1102) / 1000;
            if (xCameraPos < i)
                xCameraPos = i;
        }
        if (zCameraPos < k) {
            zCameraPos += anInt1101 + ((k - zCameraPos) * anInt1102) / 1000;
            if (zCameraPos > k)
                zCameraPos = k;
        }
        if (zCameraPos > k) {
            zCameraPos -= anInt1101 + ((zCameraPos - k) * anInt1102) / 1000;
            if (zCameraPos < k)
                zCameraPos = k;
        }
        if (yCameraPos < j) {
            yCameraPos += anInt1101 + ((j - yCameraPos) * anInt1102) / 1000;
            if (yCameraPos > j)
                yCameraPos = j;
        }
        if (yCameraPos > j) {
            yCameraPos -= anInt1101 + ((yCameraPos - j) * anInt1102) / 1000;
            if (yCameraPos < j)
                yCameraPos = j;
        }
        i = localCameraX * 128 + 64;
        j = localCameraY * 128 + 64;
        k = method42(plane, j, i) - anInt997;
        int l = i - xCameraPos;
        int i1 = k - zCameraPos;
        int j1 = j - yCameraPos;
        int k1 = (int) Math.sqrt(l * l + j1 * j1);
        int l1 = (int) (Math.atan2(i1, k1) * 325.94900000000001D) & 0x7ff;
        int i2 = (int) (Math.atan2(l, j1) * -325.94900000000001D) & 0x7ff;
        if (l1 < 128)
            l1 = 128;
        if (l1 > 383)
            l1 = 383;

        if (yCameraCurve < l1) {
            yCameraCurve += anInt998 + ((l1 - yCameraCurve) * anInt999) / 1000;
            if (yCameraCurve > l1)
                yCameraCurve = l1;
        }
        if (yCameraCurve > l1) {
            yCameraCurve -= anInt998 + ((yCameraCurve - l1) * anInt999) / 1000;
            if (yCameraCurve < l1)
                yCameraCurve = l1;
        }
        int j2 = i2 - xCameraCurve;
        if (j2 > 1024)
            j2 -= 2048;
        if (j2 < -1024)
            j2 += 2048;
        if (j2 > 0) {
            xCameraCurve += anInt998 + (j2 * anInt999) / 1000;
            xCameraCurve &= 0x7ff;
        }
        if (j2 < 0) {
            xCameraCurve -= anInt998 + (-j2 * anInt999) / 1000;
            xCameraCurve &= 0x7ff;
        }
        int k2 = i2 - xCameraCurve;
        if (k2 > 1024)
            k2 -= 2048;
        if (k2 < -1024)
            k2 += 2048;
        if (k2 < 0 && j2 > 0 || k2 > 0 && j2 < 0)
            xCameraCurve = i2;
    }

    public void drawSceneHover(int xOffset, int yOffset) {
        if (frameMode != ScreenMode.FIXED) {
            xOffset = yOffset = 0;
        }

        if (ClientSettings.getBoolean("menu_scene_hovers")) {
            if (menuActionRow < 2 && itemSelected == 0 && spellSelected == 0) {
                if (!ClientSettings.getBoolean("clear_scene_hover")) {
                    ClientSettings.set("clear_scene_hover", true);
                    inputTaken = true;
                    tabAreaAltered = true;
                }
                return;
            }
            String s;

            if (itemSelected == 1 && menuActionRow < 2)
                s = "Use " + selectedItemName + " with...";
            else if (spellSelected == 1 && menuActionRow < 2)
                s = spellTooltip + "...";
            else
                s = menuActionName[menuActionRow - 1];
            // if(menuActionRow > 2)
            // s = s + "@whi@ / " + (menuActionRow - 2) + " more options";

            if (!s.contains("Walk here")) {
                inputTaken = true;
                tabAreaAltered = true;
                int textWidth = smallText.getTextWidth("@whi@" + s) + 4;
                int x = mouseX - 2 + 16 - xOffset;
                int y = mouseY - 12 + 24 - yOffset;
                int x2 = mouseX + 16 - xOffset;
                int y2 = mouseY + 24 - yOffset;
                if (x + textWidth + 1 + xOffset > frameWidth) {
                    int difference = x + textWidth + 1 + xOffset - frameWidth;
                    x -= difference;
                    x2 -= difference;
                }

                // Draw background
                DrawingArea.drawTransparentPixels(x, y, textWidth, 16, 0, 200);

                // Draw Border
                DrawingArea.drawPixels(textWidth + 1, y - 1, 0, x, 1);
                // DrawingArea.drawPixels(1, mouseY - 12 + 24 - yOffset, mouseX
                // - 2 + 16 - xOffset - 1, 0, textWidth + 7 - 4);
                DrawingArea.drawPixels(textWidth, y + 16, 0, x, 1);
                // DrawingArea.drawPixels(1, mouseY - 12 + 24 - yOffset + 16 +
                // 1, mouseX - 2 + 16 - xOffset, 0, textWidth);
                DrawingArea.drawPixels(1, y, 0, x, 17);
                // DrawingArea.drawPixels(18, mouseY - 12 + 24 - yOffset, mouseX
                // - 2 + 16 - xOffset - 1, 0, 1);
                DrawingArea.drawPixels(1, y, 0, x + textWidth, 17);
                // DrawingArea.drawPixels(18, mouseY - 12 + 24 - yOffset, mouseX
                // - 2 + 16 - xOffset + textWidth + 1, 0, 1);

                RSFont font = newSmallFont;

                font.drawBasicString("@whi@" + s, x2, y2, 0xFFFFFFFF, 0);
                // aTextDrawingArea_1270.method389(true, x2, 0, "@whi@" + s,
                // y2);
                if (ClientSettings.getBoolean("clear_scene_hover")) {
                    ClientSettings.set("clear_scene_hover", false);
                }
            } else {
                if (!ClientSettings.getBoolean("clear_scene_hover")) {
                    ClientSettings.set("clear_scene_hover", true);
                    inputTaken = true;
                    tabAreaAltered = true;
                }
            }
        }
    }

    public void drawMenu(int xOffset, int yOffset) {
        if (frameMode != ScreenMode.FIXED) {
            xOffset = yOffset = 0;
        }
        inputTaken = true;
        tabAreaAltered = true;
        int i = menuOffsetX - (xOffset - 4);
        int j = (-yOffset + 4) + menuOffsetY;
        int k = menuWidth;
        int l = menuHeight + 1;

        if (ClientSettings.getInt("menu") == 562) {
            RSFont font = newBoldFont;
            int trans = 180;
            DrawingArea.drawPixelsAlpha(i, j + 2, k, l - 4, 0x706a5e, trans);
            DrawingArea.drawPixelsAlpha(i + 1, j + 1, k - 2, l - 2, 0x706a5e, trans);
            DrawingArea.drawPixelsAlpha(i + 2, j, k - 4, l, 0x706a5e, trans);
            DrawingArea.drawPixelsAlpha(i + 3, j + 1, k - 6, l - 2, 0x2d2822, trans);
            DrawingArea.drawPixelsAlpha(i + 2, j + 2, k - 4, l - 4, 0x2d2822, trans);
            DrawingArea.drawPixelsAlpha(i + 1, j + 3, k - 2, l - 6, 0x2d2822, trans);
            DrawingArea.drawPixelsAlpha(i + 2, j + 19, k - 4, l - 22, 0x524a3d, trans);
            DrawingArea.drawPixelsAlpha(i + 3, j + 20, k - 6, l - 22, 0x524a3d, trans);
            DrawingArea.drawPixelsAlpha(i + 3, j + 20, k - 6, l - 23, 0x2b271c, trans);
            DrawingArea.fillPixels(i + 3, k - 6, 1, 0x2a291b, j + 2);
            DrawingArea.fillPixels(i + 2, k - 4, 1, 0x2a261b, j + 3);
            DrawingArea.fillPixels(i + 2, k - 4, 1, 0x252116, j + 4);
            DrawingArea.fillPixels(i + 2, k - 4, 1, 0x211e15, j + 5);
            DrawingArea.fillPixels(i + 2, k - 4, 1, 0x1e1b12, j + 6);
            DrawingArea.fillPixels(i + 2, k - 4, 1, 0x1a170e, j + 7);
            DrawingArea.fillPixels(i + 2, k - 4, 2, 0x15120b, j + 8);
            DrawingArea.fillPixels(i + 2, k - 4, 1, 0x100d08, j + 10);
            DrawingArea.fillPixels(i + 2, k - 4, 1, 0x090a04, j + 11);
            DrawingArea.fillPixels(i + 2, k - 4, 1, 0x080703, j + 12);
            DrawingArea.fillPixels(i + 2, k - 4, 1, 0x090a04, j + 13);
            DrawingArea.fillPixels(i + 2, k - 4, 1, 0x070802, j + 14);
            DrawingArea.fillPixels(i + 2, k - 4, 1, 0x090a04, j + 15);
            DrawingArea.fillPixels(i + 2, k - 4, 1, 0x070802, j + 16);
            DrawingArea.fillPixels(i + 2, k - 4, 1, 0x090a04, j + 17);
            DrawingArea.fillPixels(i + 2, k - 4, 1, 0x2a291b, j + 18);
            DrawingArea.fillPixels(i + 3, k - 6, 1, 0x564943, j + 19);
            font.drawBasicString("Choose Option", i + 3, j + 14, 0xc6b895, -1);
            int j1 = super.mouseX - xOffset;
            int k1 = -yOffset + super.mouseY;
            for (int l1 = 0; l1 < menuActionRow; l1++) {
                int i2 = j + 31 + (menuActionRow - 1 - l1) * 15;
                int j2 = 0xc6b895;
                if (j1 > i && j1 < i + k && k1 > i2 - 13 && k1 < i2 + 3) {
                    DrawingArea.drawPixels(i + 3, i2 - 11, menuWidth - 6, 15, 0x6f695d);
                    j2 = 0xeee5c6;
                    currentActionMenu = l1;
                }
                font.drawBasicString(menuActionName[l1], i + 4, i2 + 1, j2, -1);
            }
        } else if (ClientSettings.getInt("menu") == 602) {
            RSFont font = newBoldFont;
            int trans = 200;
            DrawingArea.drawPixelsAlpha(i, j + 2, k, l - 4, 0x706a5e, trans);
            DrawingArea.drawPixelsAlpha(i + 1, j + 1, k - 2, l - 2, 0x706a5e, trans);
            DrawingArea.drawPixelsAlpha(i + 2, j, k - 4, l, 0x706a5e, trans);
            DrawingArea.drawPixelsAlpha(i + 3, j + 1, k - 6, l - 2, 0x2d2822, trans);
            DrawingArea.drawPixelsAlpha(i + 2, j + 2, k - 4, l - 4, 0x2d2822, trans);
            DrawingArea.drawPixelsAlpha(i + 1, j + 3, k - 2, l - 6, 0x2d2822, trans);
            DrawingArea.drawPixelsAlpha(i + 2, j + 19, k - 4, l - 22, 0x524a3d, trans);
            DrawingArea.drawPixelsAlpha(i + 3, j + 20, k - 6, l - 22, 0x524a3d, trans);
            DrawingArea.drawPixelsAlpha(i + 3, j + 20, k - 6, l - 23, 0x112329, trans);
            DrawingArea.fillPixels(i + 3, k - 6, 1, 0x2a291b, j + 2);
            DrawingArea.fillPixels(i + 2, k - 4, 1, 0x2a261b, j + 3);
            DrawingArea.fillPixels(i + 2, k - 4, 1, 0x252116, j + 4);
            DrawingArea.fillPixels(i + 2, k - 4, 1, 0x211e15, j + 5);
            DrawingArea.fillPixels(i + 2, k - 4, 1, 0x1e1b12, j + 6);
            DrawingArea.fillPixels(i + 2, k - 4, 1, 0x1a170e, j + 7);
            DrawingArea.fillPixels(i + 2, k - 4, 2, 0x15120b, j + 8);
            DrawingArea.fillPixels(i + 2, k - 4, 1, 0x100d08, j + 10);
            DrawingArea.fillPixels(i + 2, k - 4, 1, 0x090a04, j + 11);
            DrawingArea.fillPixels(i + 2, k - 4, 1, 0x080703, j + 12);
            DrawingArea.fillPixels(i + 2, k - 4, 1, 0x090a04, j + 13);
            DrawingArea.fillPixels(i + 2, k - 4, 1, 0x070802, j + 14);
            DrawingArea.fillPixels(i + 2, k - 4, 1, 0x090a04, j + 15);
            DrawingArea.fillPixels(i + 2, k - 4, 1, 0x070802, j + 16);
            DrawingArea.fillPixels(i + 2, k - 4, 1, 0x090a04, j + 17);
            DrawingArea.fillPixels(i + 2, k - 4, 1, 0x2a291b, j + 18);
            DrawingArea.fillPixels(i + 3, k - 6, 1, 0x564943, j + 19);
            font.drawBasicString("Choose Option", i + 3, j + 14, 0xc6b895, -1);
            // aTextDrawingArea_1271.method385(0xc6b895, "Choose Option", j +
            // 14, i + 3);
            int j1 = super.mouseX - xOffset;
            int k1 = -yOffset + super.mouseY;
            for (int l1 = 0; l1 < menuActionRow; l1++) {
                int i2 = j + 31 + (menuActionRow - 1 - l1) * 15;
                if (j1 > i && j1 < i + k && k1 > i2 - 13 && k1 < i2 + 3) {
                    DrawingArea.drawPixels(i + 3, i2 - 11, menuWidth - 6, 15, 0x26566C);
                    currentActionMenu = l1;
                }
                font.drawBasicString(menuActionName[l1], i + 4, i2 + 1, 0xAAA184, -1);
                // aTextDrawingArea_1271.method389(true, i + 4, 0xAAA184,
                // menuActionName[l1], i2 + 1);
            }
        } else {
            RSFont font = newBoldFont;
            int i1 = 0x5d5447;
            DrawingArea.drawPixelsAlpha(i, j, k, l, i1, 210);
          //  DrawingArea.drawPixelsAlpha(i + 2, j, k - 4, l, 0x706a5e, 190);
            DrawingArea.drawPixelsAlpha(i + 1, j + 1, k - 2, 16, 0,300);
            DrawingArea.fillPixels(i + 1, k - 2, l - 19, 0, j + 18);
            font.drawBasicString("Choose Option", i + 3, j + 14, i1, 0);
            // chatTextDrawingArea.method385(i1, "Choose Option", j + 14, i +
            // 3);
            int j1 = super.mouseX - xOffset;
            int k1 = -yOffset + super.mouseY;
            for (int l1 = 0; l1 < menuActionRow; l1++) {
                int i2 = j + 31 + (menuActionRow - 1 - l1) * 15;
                int j2 = 0xffffff;
                if (j1 > i && j1 < i + k && k1 > i2 - 13 && k1 < i2 + 3) {
                    j2 = 0xffff00;
                    DrawingArea.drawPixels(i + 3, i2 - 11, menuWidth - 6, 15, 0x706a5e);
                    currentActionMenu = l1;
                }
                font.drawBasicString(menuActionName[l1], i + 4, i2 + 1, j2, 0);
                // chatTextDrawingArea.method389(true, i + 3, j2,
                // menuActionName[l1], i2);
            }
        }
    }

    private void addFriend(long l) {
        try {
            if (l == 0L)
                return;
            if (friendsCount >= 100 && anInt1046 != 1) {
                pushMessage(
                        "Your friendlist is full. Max of 100 for free users, and 200 for members",
                        0,
                        "");
                return;
            }
            if (friendsCount >= 200) {
                pushMessage(
                        "Your friendlist is full. Max of 100 for free users, and 200 for members",
                        0,
                        "");
                return;
            }
            String s = TextClass.fixName(TextClass.nameForLong(l));
            for (int i = 0; i < friendsCount; i++)
                if (friendsListAsLongs[i] == l) {
                    pushMessage(s + " is already on your friend list", 0, "");
                    return;
                }
            for (int j = 0; j < ignoreCount; j++)
                if (ignoreListAsLongs[j] == l) {
                    pushMessage("Please remove " + s + " from your ignore list first", 0, "");
                    return;
                }

            if (s.equals(myPlayer.name)) {
                return;
            } else {
                friendsList[friendsCount] = s;
                friendsListAsLongs[friendsCount] = l;
                friendsNodeIDs[friendsCount] = 0;
                friendsCount++;
                stream.createFrame(188);
                stream.writeQWord(l);
                return;
            }
        } catch (RuntimeException runtimeexception) {
            Signlink.reporterror("15283, " + (byte) 68 + ", " + l + ", " + runtimeexception.toString());
        }
        throw new RuntimeException();
    }

    private int method42(int z, int y, int x) {
        int worldX = x >> 7;
        int worldY = y >> 7;
        if (worldX < 0 || worldY < 0 || worldX > 103 || worldY > 103) {
            return 0;
        }
        int plane = z;
        if (plane < 3 && (tileFlags[1][worldX][worldY] & 2) == 2) {
            plane++;
        }
        int sizeX = x & 0x7f | 1;
        int sizeY = y & 0x7f | 1;
        int i2 = tileHeights[plane][worldX][worldY] * (128 - sizeX)
                + tileHeights[plane][worldX + 1][worldY] * sizeX >> 7;
        int j2 = tileHeights[plane][worldX][worldY + 1] * (128 - sizeX)
                + tileHeights[plane][worldX + 1][worldY + 1] * sizeX >> 7;
        return i2 * (128 - sizeY) + j2 * sizeY >> 7;
    }

    private void resetLogout() {
        try {
            if (socketStream != null)
                socketStream.close();
        } catch (Exception _ex) {
        }
        socketStream = null;
        loggedIn = false;
        loginScreenState = 0;
        canEnterAuth = false;
        myAuth = "";
        loginMessage1 = "";
        loginMessage2 = "";
        unlinkMRUNodes();
        worldController.initToNull();
        for (int i = 0; i < 4; i++)
            aClass11Array1230[i].method210();
        System.gc();
        stopMidi();
        CombatOverlays.clearOverlays();
        nextSong = -1;
        prevSong = 0;
        gameframeHint = 0;
        unknownInt10 = -1;
        ClientSettings.save();
        frameMode(ScreenMode.FIXED);
    }

    private void method45() {
        aBoolean1031 = true;
        for (int j = 0; j < 7; j++) {
            anIntArray1065[j] = -1;
            for (int k = 0; k < IdentityKit.length; k++) {
                if (IdentityKit.cache[k].aBoolean662 || IdentityKit.cache[k].anInt657 != j + (aBoolean1047 ? 0 : 7))
                    continue;
                anIntArray1065[j] = k;
                break;
            }
        }
    }

    private void method46(int i, Stream stream) {
        while (stream.bitPosition + 21 < i * 8) {
            int k = stream.readBits(14);
            if (k == 16383)
                break;
            if (npcArray[k] == null)
                npcArray[k] = new Npc();
            Npc npc = npcArray[k];
            npcIndices[npcCount++] = k;
            npc.anInt1537 = loopCycle;
            int l = stream.readBits(5);
            if (l > 15)
                l -= 32;
            int i1 = stream.readBits(5);
            if (i1 > 15)
                i1 -= 32;
            int j1 = stream.readBits(1);
            npc.definition = NpcDefinition.forID(stream.readBits(npcBits));
            int k1 = stream.readBits(1);
            if (k1 == 1)
                anIntArray894[anInt893++] = k;
            npc.anInt1540 = npc.definition.size;
            npc.anInt1504 = npc.definition.anInt79;
            npc.walkingAnimation = npc.definition.walkingAnimation;
            npc.halfTurnAnimation = npc.definition.halfTurnAnimation;
            npc.quarterClockwiseTurnAnimation = npc.definition.rotateClockwiseAnimation;
            npc.quarterAntiClockwiseTurnAnimation = npc.definition.rotateAnticlockwiseAnimation;
            npc.idleAnimation = npc.definition.standAnimation;
            npc.setPos(myPlayer.smallX[0] + i1, myPlayer.smallY[0] + l, j1 == 1);
        }
        stream.finishBitAccess();
    }

    public void processGameLoop() {
        if (rsAlreadyLoaded || loadingError || genericLoadingError)
            return;
        loopCycle++;
        if (!loggedIn)
            processLoginScreenInput();
        else
            mainGameProcessor();
        processOnDemandQueue();
    }

    private void method47(boolean flag) {
        if (myPlayer.x >> 7 == destX && myPlayer.y >> 7 == destY)
            destX = 0;
        int j = playerCount;
        if (flag)
            j = 1;
        for (int l = 0; l < j; l++) {
            Player player;
            int i1;
            if (flag) {
                player = myPlayer;
                i1 = myPlayerIndex << 14;
            } else {
                player = playerArray[playerIndices[l]];
                i1 = playerIndices[l] << 14;
            }
            if (player == null || !player.isVisible())
                continue;
            player.aBoolean1699 = (lowMem && playerCount > 50 || playerCount > 200) && !flag
                    && player.idleAnimationId == player.idleAnimation;
            int j1 = player.x >> 7;
            int k1 = player.y >> 7;
            if (j1 < 0 || j1 >= 104 || k1 < 0 || k1 >= 104)
                continue;
            if (player.aModel_1714 != null && loopCycle >= player.anInt1707 && loopCycle < player.anInt1708) {
                player.aBoolean1699 = false;
                player.anInt1709 = method42(plane, player.y, player.x);
                worldController.method286(plane,
                        player.y,
                        player,
                        player.anInt1552,
                        player.anInt1722,
                        player.x,
                        player.anInt1709,
                        player.anInt1719,
                        player.anInt1721,
                        i1,
                        player.anInt1720);
                continue;
            }
            if ((player.x & 0x7f) == 64 && (player.y & 0x7f) == 64) {
                if (anIntArrayArray929[j1][k1] == anInt1265)
                    continue;
                anIntArrayArray929[j1][k1] = anInt1265;
            }
            player.anInt1709 = method42(plane, player.y, player.x);
            worldController.method285(plane,
                    player.anInt1552,
                    player.anInt1709,
                    i1,
                    player.y,
                    60,
                    player.x,
                    player,
                    player.aBoolean1541);
        }
    }

    private boolean promptUserForInput(Widget class9) {
        int j = class9.contentType;
        if (anInt900 == 2) {
            if (j == 201) {
                inputTaken = true;
                inputDialogState = 0;
                messagePromptRaised = true;
                promptInput = "";
                friendsListAction = 1;
                aString1121 = "Enter name of friend to add to list";
            }
            if (j == 202) {
                inputTaken = true;
                inputDialogState = 0;
                messagePromptRaised = true;
                promptInput = "";
                friendsListAction = 2;
                aString1121 = "Enter name of friend to delete from list";
            }
        }
        if (j == 205) {
            anInt1011 = 250;
            return true;
        }
        if (j == 501) {
            inputTaken = true;
            inputDialogState = 0;
            messagePromptRaised = true;
            promptInput = "";
            friendsListAction = 4;
            aString1121 = "Enter name of player to add to list";
        }
        if (j == 502) {
            inputTaken = true;
            inputDialogState = 0;
            messagePromptRaised = true;
            promptInput = "";
            friendsListAction = 5;
            aString1121 = "Enter name of player to delete from list";
        }
        if (j == 550) {
            inputTaken = true;
            inputDialogState = 0;
            messagePromptRaised = true;
            promptInput = "";
            friendsListAction = 6;
            aString1121 = "Enter the name of the chat you wish to join";
        }
        if (j >= 300 && j <= 313) {
            int k = (j - 300) / 2;
            int j1 = j & 1;
            int i2 = anIntArray1065[k];
            if (i2 != -1) {
                do {
                    if (j1 == 0 && --i2 < 0)
                        i2 = IdentityKit.length - 1;
                    if (j1 == 1 && ++i2 >= IdentityKit.length)
                        i2 = 0;
                } while (IdentityKit.cache[i2].aBoolean662
                        || IdentityKit.cache[i2].anInt657 != k + (aBoolean1047 ? 0 : 7));
                anIntArray1065[k] = i2;
                aBoolean1031 = true;
            }
        }
        if (j >= 314 && j <= 323) {
            int l = (j - 314) / 2;
            int k1 = j & 1;
            int j2 = anIntArray990[l];
            if (k1 == 0 && --j2 < 0)
                j2 = VALID_COLORS[l].length - 1;
            if (k1 == 1 && ++j2 >= VALID_COLORS[l].length)
                j2 = 0;
            anIntArray990[l] = j2;
            aBoolean1031 = true;
        }
        if (j == 324 && !aBoolean1047) {
            aBoolean1047 = true;
            method45();
        }
        if (j == 325 && aBoolean1047) {
            aBoolean1047 = false;
            method45();
        }
        if (j == 326) {
            stream.createFrame(11);
            stream.writeByte(aBoolean1047 ? 0 : 1);
            for (int i = 0; i < anIntArray1065.length; i++) {
                stream.writeByte(anIntArray1065[i]);
            }
            for (int i = 0; i < anIntArray990.length; i++) {
                stream.writeByte(anIntArray990[i]);
            }
            return true;
        }
        if (j == 613)
            canMute = !canMute;
        if (j >= 601 && j <= 612) {
            closeInterfaces();
            if (reportAbuseInput.length() > 0) {
                stream.createFrame(218);
                stream.writeQWord(TextClass.longForName(reportAbuseInput));
                stream.writeByte(j - 601);
                stream.writeByte(canMute ? 1 : 0);
            }
        }
        return false;
    }

    private void method49(Stream stream) {
        for (int j = 0; j < anInt893; j++) {
            int k = anIntArray894[j];
            Player player = playerArray[k];
            int l = stream.readUnsignedByte();
            if ((l & 0x40) != 0)
                l += stream.readUnsignedByte() << 8;
            method107(l, k, stream, player);
        }
    }

    private void method50(int y, int primaryColor, int x, int secondaryColor, int z) {
        int k1 = worldController.method300(z, x, y);
        if (k1 != 0) {
            int l1 = worldController.method304(z, x, y, k1);
            int k2 = l1 >> 6 & 3;
            int i3 = l1 & 0x1f;
            int k3 = primaryColor;
            if (k1 > 0)
                k3 = secondaryColor;
            int ai[] = minimapImage.myPixels;
            int k4 = 24624 + x * 4 + (103 - y) * 512 * 4;
            int i5 = worldController.fetchWallObjectNewUID(z, x, y);
            ObjectDefinition class46_2 = ObjectDefinition.forID(i5);
            if (class46_2.anInt758 != -1) {
                Sprite background_2 = mapScenes[class46_2.anInt758];
                if (background_2 != null) {
                    int i6 = (class46_2.width * 4 - background_2.myWidth) / 2;
                    int j6 = (class46_2.length * 4 - background_2.myHeight) / 2;
                    background_2.drawSprite(48 + x * 4 + i6,
                            48 + (104 - y - class46_2.length) * 4 + j6);
                }
            } else {
                if (i3 == 0 || i3 == 2)
                    if (k2 == 0) {
                        ai[k4] = k3;
                        ai[k4 + 512] = k3;
                        ai[k4 + 1024] = k3;
                        ai[k4 + 1536] = k3;
                    } else if (k2 == 1) {
                        ai[k4] = k3;
                        ai[k4 + 1] = k3;
                        ai[k4 + 2] = k3;
                        ai[k4 + 3] = k3;
                    } else if (k2 == 2) {
                        ai[k4 + 3] = k3;
                        ai[k4 + 3 + 512] = k3;
                        ai[k4 + 3 + 1024] = k3;
                        ai[k4 + 3 + 1536] = k3;
                    } else if (k2 == 3) {
                        ai[k4 + 1536] = k3;
                        ai[k4 + 1536 + 1] = k3;
                        ai[k4 + 1536 + 2] = k3;
                        ai[k4 + 1536 + 3] = k3;
                    }
                if (i3 == 3)
                    if (k2 == 0)
                        ai[k4] = k3;
                    else if (k2 == 1)
                        ai[k4 + 3] = k3;
                    else if (k2 == 2)
                        ai[k4 + 3 + 1536] = k3;
                    else if (k2 == 3)
                        ai[k4 + 1536] = k3;
                if (i3 == 2)
                    if (k2 == 3) {
                        ai[k4] = k3;
                        ai[k4 + 512] = k3;
                        ai[k4 + 1024] = k3;
                        ai[k4 + 1536] = k3;
                    } else if (k2 == 0) {
                        ai[k4] = k3;
                        ai[k4 + 1] = k3;
                        ai[k4 + 2] = k3;
                        ai[k4 + 3] = k3;
                    } else if (k2 == 1) {
                        ai[k4 + 3] = k3;
                        ai[k4 + 3 + 512] = k3;
                        ai[k4 + 3 + 1024] = k3;
                        ai[k4 + 3 + 1536] = k3;
                    } else if (k2 == 2) {
                        ai[k4 + 1536] = k3;
                        ai[k4 + 1536 + 1] = k3;
                        ai[k4 + 1536 + 2] = k3;
                        ai[k4 + 1536 + 3] = k3;
                    }
            }
        }
        k1 = worldController.method302(z, x, y);
        if (k1 != 0) {
            int i2 = worldController.method304(z, x, y, k1);
            int l2 = i2 >> 6 & 3;
            int j3 = i2 & 0x1f;
            int l3 = worldController.fetchObjectMeshNewUID(z, x, y);
            ObjectDefinition class46_1 = ObjectDefinition.forID(l3);
            if (class46_1.anInt758 != -1) {
                Sprite background_1 = mapScenes[class46_1.anInt758];
                if (background_1 != null) {
                    int j5 = (class46_1.width * 4 - background_1.myWidth) / 2;
                    int k5 = (class46_1.length * 4 - background_1.myHeight) / 2;
                    background_1.drawSprite(48 + x * 4 + j5,
                            48 + (104 - y - class46_1.length) * 4 + k5);
                }
            } else if (j3 == 9) {
                int l4 = 0xeeeeee;
                if (k1 > 0)
                    l4 = 0xee0000;
                int ai1[] = minimapImage.myPixels;
                int l5 = 24624 + x * 4 + (103 - y) * 512 * 4;
                if (l2 == 0 || l2 == 2) {
                    ai1[l5 + 1536] = l4;
                    ai1[l5 + 1024 + 1] = l4;
                    ai1[l5 + 512 + 2] = l4;
                    ai1[l5 + 3] = l4;
                } else {
                    ai1[l5] = l4;
                    ai1[l5 + 512 + 1] = l4;
                    ai1[l5 + 1024 + 2] = l4;
                    ai1[l5 + 1536 + 3] = l4;
                }
            }
        }
        // k1 = worldController.method303(z, x, y);
        k1 = worldController.fetchGroundDecorationNewUID(z, x, y);
        if (k1 > 0 || k1 != 0) {
            ObjectDefinition class46 = ObjectDefinition.forID(k1);
            if (class46.anInt758 != -1) {
                Sprite background = mapScenes[class46.anInt758];
                if (background != null) {
                    int i4 = (class46.width * 4 - background.myWidth) / 2;
                    int j4 = (class46.length * 4 - background.myHeight) / 2;
                    background.drawSprite(48 + x * 4 + i4,
                            48 + (104 - y - class46.length) * 4 + j4);
                }
            }
        }
    }

    private void loadingStages() {
        if (lowMem && loadingStage == 2 && ObjectManager.anInt131 != plane) {
            titleScreenImageProducer.initDrawingArea();
            background.drawSprite(0, 0);
            drawLoadingMessages(1, "Loading - please wait.", null);
            titleScreenImageProducer.drawGraphics(frameMode == ScreenMode.FIXED ? 4 : 0,
                    super.graphics,
                    frameMode == ScreenMode.FIXED ? 4 : 0);
            loadingStage = 1;
            aLong824 = System.currentTimeMillis();
        }
        if (loadingStage == 1) {
            int j = method54();
            if (j != 0 && System.currentTimeMillis() - aLong824 > 0x57e40L) {
                Signlink.reporterror(
                        myUsername + " glcfb " + aLong1215 + "," + j + "," + lowMem + "," + decompressors[0] + ","
                                + onDemandFetcher.getNodeCount() + "," + plane + "," + anInt1069 + "," + anInt1070);
                aLong824 = System.currentTimeMillis();
            }
        }
        if (loadingStage == 2 && plane != anInt985) {
            anInt985 = plane;
            method24(plane);
        }
    }

    private int method54() {
        for (int i = 0; i < aByteArrayArray1183.length; i++) {
            if (aByteArrayArray1183[i] == null && anIntArray1235[i] != -1)
                return -1;
            if (aByteArrayArray1247[i] == null && anIntArray1236[i] != -1)
                return -2;
        }
        boolean flag = true;
        for (int j = 0; j < aByteArrayArray1183.length; j++) {
            byte abyte0[] = aByteArrayArray1247[j];
            if (abyte0 != null) {
                int k = (anIntArray1234[j] >> 8) * 64 - baseX;
                int l = (anIntArray1234[j] & 0xff) * 64 - baseY;
                if (dynamicMap) {
                    k = 10;
                    l = 10;
                }
                try {
                    flag &= ObjectManager.method189(k, abyte0, l);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }
        if (!flag)
            return -3;
        if (aBoolean1080) {
            return -4;
        } else {
            loadingStage = 2;
            ObjectManager.anInt131 = plane;
            method22();
            stream.createFrame(121);
            return 0;
        }
    }

    private void method55() {
        for (Projectile class30_sub2_sub4_sub4 = (Projectile) aClass19_1013
                .reverseGetFirst(); class30_sub2_sub4_sub4 != null; class30_sub2_sub4_sub4 = (Projectile) aClass19_1013
                .reverseGetNext())
            if (class30_sub2_sub4_sub4.plane != plane || loopCycle > class30_sub2_sub4_sub4.startTick)
                class30_sub2_sub4_sub4.unlink();
            else if (loopCycle >= class30_sub2_sub4_sub4.endTick) {
                if (class30_sub2_sub4_sub4.target > 0) {
                    Npc npc = npcArray[class30_sub2_sub4_sub4.target - 1];
                    if (npc != null && npc.x >= 0 && npc.x < 13312 && npc.y >= 0 && npc.y < 13312)
                        class30_sub2_sub4_sub4.target(loopCycle, npc.y,
                                method42(class30_sub2_sub4_sub4.plane, npc.y, npc.x)
                                        - class30_sub2_sub4_sub4.destinationElevation,
                                npc.x);
                }
                if (class30_sub2_sub4_sub4.target < 0) {
                    int j = -class30_sub2_sub4_sub4.target - 1;
                    Player player;
                    if (j == unknownInt10)
                        player = myPlayer;
                    else
                        player = playerArray[j];
                    if (player != null && player.x >= 0 && player.x < 13312 && player.y >= 0 && player.y < 13312)
                        class30_sub2_sub4_sub4.target(loopCycle, player.y,
                                method42(class30_sub2_sub4_sub4.plane, player.y, player.x)
                                        - class30_sub2_sub4_sub4.destinationElevation,
                                player.x);
                }
                class30_sub2_sub4_sub4.update(anInt945);
                worldController.method285(plane,
                        class30_sub2_sub4_sub4.yaw,
                        (int) class30_sub2_sub4_sub4.z,
                        -1,
                        (int) class30_sub2_sub4_sub4.y,
                        60,
                        (int) class30_sub2_sub4_sub4.x,
                        class30_sub2_sub4_sub4,
                        false);
            }

    }

    public AppletContext getAppletContext() {
        if (Signlink.mainapp != null)
            return Signlink.mainapp.getAppletContext();
        else
            return super.getAppletContext();
    }

    private void processOnDemandQueue() {
        do {
            OnDemandData onDemandData;
            do {
                onDemandData = onDemandFetcher.getNextNode();
                if (onDemandData == null)
                    return;
                if (onDemandData.dataType == 0) {
                    Model.method460(onDemandData.buffer, onDemandData.ID, 0);
                    if (backDialogID != -1)
                        inputTaken = true;
                }
                if (onDemandData.dataType == 1) {
                    ps.disergent.client.Frame.load(onDemandData.ID, onDemandData.buffer, 0);
                }
                if (onDemandData.dataType == 2 && onDemandData.ID == nextSong && onDemandData.buffer != null) {
                    playMidi(onDemandData.buffer);
                    currentSong = nextSong;
                }
                if (onDemandData.dataType == 3 && loadingStage == 1) {
                    for (int i = 0; i < aByteArrayArray1183.length; i++) {

                        if (anIntArray1235[i] == onDemandData.ID) {
                            byte[] preload = checkMapPreload(onDemandData.ID);
                            if (preload != null) {
                                onDemandData.buffer = preload;
                            }

                            aByteArrayArray1183[i] = onDemandData.buffer;
                            if (onDemandData.buffer == null)
                                anIntArray1235[i] = -1;
                            break;
                        }
                        if (anIntArray1236[i] != onDemandData.ID)
                            continue;

                        if (onDemandData.buffer == null) {
                            anIntArray1236[i] = -1;
                            break;
                        }

                        byte[] preload = checkMapPreload(onDemandData.ID);
                        if (preload != null) {
                            onDemandData.buffer = preload;
                        }

                        aByteArrayArray1247[i] = new byte[onDemandData.buffer.length + 1];
                        aByteArrayArray1247[i][aByteArrayArray1247[i].length - 1] = 0;
                        for (int k = 0; k < onDemandData.buffer.length; k++) {
                            aByteArrayArray1247[i][k] = onDemandData.buffer[k];
                        }

                        break;
                    }
                }
                if (onDemandData.dataType == 4) {
                    Model.method460(onDemandData.buffer, onDemandData.ID, 1);
                    if (backDialogID != -1)
                        inputTaken = true;
                }
                if (onDemandData.dataType == 5) {
                    ps.disergent.client.Frame.load(onDemandData.ID, onDemandData.buffer, 1);
                }
                if (onDemandData.dataType == 6) {
                    ps.disergent.client.Frame.load(onDemandData.ID, onDemandData.buffer, 2);
                }
                if (onDemandData.dataType == 7) {
                    Model.method460(onDemandData.buffer, onDemandData.ID, 2);
                    if (backDialogID != -1)
                        inputTaken = true;
                }
                if (onDemandData.dataType == 8 && loadingStage == 1) {
                    for (int i = 0; i < aByteArrayArray1183.length; i++) {

                        if (anIntArray1235[i] == onDemandData.ID) {
                            byte[] preload = checkMapPreload(onDemandData.ID);
                            if (preload != null) {
                                onDemandData.buffer = preload;
                            }

                            aByteArrayArray1183[i] = onDemandData.buffer;
                            if (onDemandData.buffer == null)
                                anIntArray1235[i] = -1;
                            break;
                        }
                        if (anIntArray1236[i] != onDemandData.ID)
                            continue;

                        if (onDemandData.buffer == null) {
                            anIntArray1236[i] = -1;
                            break;
                        }

                        byte[] preload = checkMapPreload(onDemandData.ID);
                        if (preload != null) {
                            onDemandData.buffer = preload;
                        }

                        aByteArrayArray1247[i] = new byte[onDemandData.buffer.length + 1];
                        aByteArrayArray1247[i][aByteArrayArray1247[i].length - 1] = 1;
                        for (int k = 0; k < onDemandData.buffer.length; k++) {
                            aByteArrayArray1247[i][k] = onDemandData.buffer[k];
                        }

                        break;
                    }
                }
            } while (onDemandData.dataType != 93 || !onDemandFetcher.method564(onDemandData.ID));
            ObjectManager.method173(new Stream(onDemandData.buffer), onDemandFetcher);
        } while (true);
    }

    public byte[] checkMapPreload(int file) {
        try {
            return FileUtil.readAllBytes(Signlink.findcachedir(), "raw", "maps", file + ".dat");
        } catch (UncheckedIOException cause) {
            return null; // File not found
        }
    }

    private void method60(int i) {
        Widget class9 = Widget.widgets[i];
        if (class9 == null || class9.children == null)
            return;
        for (int j = 0; j < class9.children.length; j++) {
            if (class9.children[j] == -1)
                break;
            Widget class9_1 = Widget.widgets[class9.children[j]];
            if (class9_1 == null)
                continue;
            if (class9_1.type == 1)
                method60(class9_1.id);
            class9_1.anInt246 = 0;
            class9_1.anInt208 = 0;
        }
    }

    private void drawHeadIcon() {
        if (anInt855 != 2)
            return;
        calcEntityScreenPos((anInt934 - baseX << 7) + anInt937,
                anInt936 * 2,
                (anInt935 - baseY << 7) + anInt938);
        if (spriteDrawX > -1 && loopCycle % 20 < 10)
            headIconsHint[0].drawSprite(spriteDrawX - 12, spriteDrawY - 28);
    }

    private void mainGameProcessor() {
        refreshFrameSize();
        if (anInt1104 > 1)
            anInt1104--;
        if (anInt1011 > 0)
            anInt1011--;
        for (int j = 0; j < 100; j++) {
            if (!parsePacket()) {
                break;
            }
        }

        if (!loggedIn)
            return;

        boxSpinner.shift();

        if (super.clickMode3 != 0) {
            long l = (super.aLong29 - aLong1220) / 50L;
            if (l > 4095L)
                l = 4095L;
            aLong1220 = super.aLong29;
            int k2 = super.saveClickY;
            if (k2 < 0)
                k2 = 0;
            else if (k2 > 502)
                k2 = 502;
            int k3 = super.saveClickX;
            if (k3 < 0)
                k3 = 0;
            else if (k3 > 764)
                k3 = 764;
            int k4 = k2 * 765 + k3;
            int j5 = 0;
            if (super.clickMode3 == 2)
                j5 = 1;
            int l5 = (int) l;
            stream.createFrame(241);
            stream.writeDWord((l5 << 20) + (j5 << 19) + k4);
        }
        processShadow();
        if (anInt1016 > 0)
            anInt1016--;
        if (super.keyArray[1] == 1 || super.keyArray[2] == 1 || super.keyArray[3] == 1 || super.keyArray[4] == 1)
            aBoolean1017 = true;
        if (aBoolean1017 && anInt1016 <= 0) {
            anInt1016 = 20;
            aBoolean1017 = false;
            stream.createFrame(86);
            stream.writeWord(anInt1184);
            stream.method432(minimapInt1);
        }
        if (super.awtFocus && !aBoolean954) {
            aBoolean954 = true;
            stream.createFrame(3);
            stream.writeByte(1);
        }
        if (!super.awtFocus && aBoolean954) {
            aBoolean954 = false;
            stream.createFrame(3);
            stream.writeByte(0);
        }
        loadingStages();
        method115();
        anInt1009++;
        if (anInt1009 > 750)
            dropClient();
        method114();
        processNpcInterfaceDisplayAnimation();
        method95();
        method38();
        anInt945++;
        if (crossType != 0) {
            crossIndex += 20;
            if (crossIndex >= 400)
                crossType = 0;
        }
        if (atInventoryInterfaceType != 0) {
            atInventoryLoopCycle++;
            if (atInventoryLoopCycle >= 15) {
                if (atInventoryInterfaceType == 2) {
                }
                if (atInventoryInterfaceType == 3)
                    inputTaken = true;
                atInventoryInterfaceType = 0;
            }
        }

        if (activeInterfaceType != 0) {
            anInt989++;
            if (super.mouseX > anInt1087 + 5 || super.mouseX < anInt1087 - 5 || super.mouseY > anInt1088 + 5
                    || super.mouseY < anInt1088 - 5)
                aBoolean1242 = true;
            if (super.clickMode2 == 0) {
                if (activeInterfaceType == 2) {

                }
                if (activeInterfaceType == 3)
                    inputTaken = true;
                activeInterfaceType = 0;
                if (aBoolean1242 && anInt989 >= ClientSettings.getInt("dragging_threshold")) {
                    lastActiveInvInterface = -1;
                    processRightClick();

                    if (lastActiveInvInterface != modifiedInterfaceId) {
                        stream.createFrame(240);
                        stream.method433(lastActiveInvInterface);
                        stream.method433(modifiedInterfaceId);
                        stream.method433(mouseInvInterfaceIndex);
                        stream.method433(anInt1085);
                    } else if (lastActiveInvInterface == modifiedInterfaceId && mouseInvInterfaceIndex != anInt1085) {
                        Widget inter = Widget.widgets[modifiedInterfaceId];

                        int insertionMode = 0;
                        if (anInt913 == 1 && inter.contentType == 206)
                            insertionMode = 1;
                        if (inter.inv[mouseInvInterfaceIndex] <= 0)
                            insertionMode = 0;

                        if (inter.replaceItems) {
                            int l2 = anInt1085;
                            int l3 = mouseInvInterfaceIndex;
                            inter.inv[l3] = inter.inv[l2];
                            inter.stacks[l3] = inter.stacks[l2];
                            inter.inv[l2] = -1;
                            inter.stacks[l2] = 0;
                        } else if (insertionMode == 1) {
                            boolean bankMainTab = inter.id == 5382 && settings[456] == 1;
                            int l2 = anInt1085;
                            int l3 = mouseInvInterfaceIndex;

                            if (bankMainTab && (l2 / InterfaceBank.TAB_CAPACITY) != (l3 / InterfaceBank.TAB_CAPACITY)) {
                                int tab1 = (l2 / InterfaceBank.TAB_CAPACITY);
                                int tab2 = (l3 / InterfaceBank.TAB_CAPACITY);
                                int slot1 = l2;
                                int slot2 = l3;
                                int startSlot = inter.freeSlot(tab2 * InterfaceBank.TAB_CAPACITY,
                                        InterfaceBank.TAB_CAPACITY) - 1;

                                if (startSlot != -2) {
                                    for (int i = startSlot; i >= slot2; i--) {
                                        inter.inv[i + 1] = inter.inv[i];
                                        inter.stacks[i + 1] = inter.stacks[i];

                                        inter.inv[i] = -1;
                                        inter.stacks[i] = 0;
                                    }

                                    inter.inv[slot2] = inter.inv[slot1];
                                    inter.stacks[slot2] = inter.stacks[slot1];

                                    inter.inv[slot1] = -1;
                                    inter.stacks[slot1] = -1;

                                    inter.shift(tab1 * InterfaceBank.TAB_CAPACITY,
                                            InterfaceBank.TAB_CAPACITY);
                                }
                            } else {
                                int i3 = anInt1085;
                                for (int i4 = mouseInvInterfaceIndex; i3 != i4; ) {
                                    if (i3 > i4) {
                                        inter.swapInventoryItems(i3, i3 - 1);
                                        i3--;
                                    } else if (i3 < i4) {
                                        inter.swapInventoryItems(i3, i3 + 1);
                                        i3++;
                                    }
                                }
                            }

                        } else {
                            inter.swapInventoryItems(anInt1085, mouseInvInterfaceIndex);

                            if (inter.shiftInvLeft) {
                                main:
                                for (int i = 0; i < inter.inv.length; i++) {
                                    if (inter.inv[i] <= 0) {
                                        for (int k = i + 1; k < inter.inv.length; k++) {
                                            if (inter.inv[k] > 0) {
                                                inter.swapInventoryItems(k, i);
                                                continue main;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        stream.createFrame(214);
                        stream.method433(modifiedInterfaceId);
                        stream.method424(insertionMode);
                        stream.method433(anInt1085);
                        stream.writeShort(mouseInvInterfaceIndex);
                    }
                } else if ((anInt1253 == 1 || menuHasAddFriend(menuActionRow - 1)) && menuActionRow > 2)
                    determineMenuSize();
                else if (menuActionRow > 0) {
                    int index = dropIndex != -1 ? dropIndex : menuActionRow - 1;
                    doAction(index);
                }
                atInventoryLoopCycle = 10;
                super.clickMode3 = 0;
            }
        }
        if (WorldController.anInt470 != -1) {
            int k = WorldController.anInt470;
            int k1 = WorldController.anInt471;
            boolean flag = doWalkTo(0,
                    0,
                    0,
                    0,
                    myPlayer.smallY[0],
                    0,
                    0,
                    k1,
                    myPlayer.smallX[0],
                    true,
                    k);
            WorldController.anInt470 = -1;
            if (flag) {
                crossX = super.saveClickX;
                crossY = super.saveClickY;
                crossType = 1;
                crossIndex = 0;
            }
        }
        if (super.clickMode3 == 1 && aString844 != null) {
            aString844 = null;
            inputTaken = true;
            super.clickMode3 = 0;
        }
        processMenuClick();
        if (super.clickMode2 == 1 || super.clickMode3 == 1)
            anInt1213++;

        if (tooltipHoverChildId != 0) {
            Widget hoverInter = Widget.get(tooltipHoverChildId);
            if (hoverInter != null) {
                if (super.mouseX < tooltipHoverX || super.mouseY < tooltipHoverY
                        || super.mouseX > tooltipHoverX + hoverInter.width
                        || super.mouseY > tooltipHoverY + hoverInter.height) {
                    tooltipHoverChildId = 0;
                    inputTaken = true;
                    // needDrawTabArea = true;
                }
            } else {
                tooltipHoverChildId = 0;
                inputTaken = true;
                // needDrawTabArea = true;
            }
            if (tooltipHoverLoopCycle < 25 && !menuOpen) {
                tooltipHoverLoopCycle++;
                if (tooltipHoverLoopCycle == 25) {
                    inputTaken = true;
                    // needDrawTabArea = true;
                }
            }
        } else if (tooltipHoverLoopCycle > 0) {
            tooltipHoverLoopCycle--;
        }

        if (anInt1500 != 0 || anInt1044 != 0 || anInt1129 != 0) {
            if (anInt1501 < 0 && !menuOpen) {
                anInt1501++;
                if (anInt1501 == 0) {
                    if (anInt1500 != 0) {
                        inputTaken = true;
                    }
                    if (anInt1044 != 0) {
                    }
                }
            }
        } else if (anInt1501 > 0) {
            anInt1501--;
        }
        if (loadingStage == 2)
            method108();
        if (loadingStage == 2 && oriented)
            calcCameraPos();
        for (int i1 = 0; i1 < 5; i1++)
            anIntArray1030[i1]++;

        method73();
        super.idleTime++;
        if (super.idleTime > 4500) {
            anInt1011 = 250;
            super.idleTime -= 500;
            stream.createFrame(202);
        }
        anInt1010++;
        if (anInt1010 > 50)
            stream.createFrame(0);
        try {
            if (socketStream != null && stream.position > 0) {
                socketStream.queueBytes(stream.position, stream.buffer);
                stream.position = 0;
                anInt1010 = 0;
            }
        } catch (IOException _ex) {
            dropClient();
        } catch (Exception exception) {
            resetLogout();
        }
    }

    private void method63() {
        TemporaryObject temporaryObject = (TemporaryObject) aClass19_1179.reverseGetFirst();
        for (; temporaryObject != null; temporaryObject = (TemporaryObject) aClass19_1179.reverseGetNext())
            if (temporaryObject.anInt1294 == -1) {
                temporaryObject.anInt1302 = 0;
                method89(temporaryObject);
            } else {
                temporaryObject.unlink();
            }

    }

    private void resetImageProducers() {
        if (aRSImageProducer_1107 != null)
            return;
        super.fullGameScreen = null;
        chatAreaImageProducer = null;
        aRSImageProducer_1164 = null;
        tabAreaImageProducer = null;
        titleScreenImageProducer = null;
        aRSImageProducer_1125 = null;
        aRSImageProducer_1110 = new ImageProducer(128, 265);
        DrawingArea.setAllPixelsToZero();
        aRSImageProducer_1111 = new ImageProducer(128, 265);
        DrawingArea.setAllPixelsToZero();
        aRSImageProducer_1107 = new ImageProducer(509, 171);
        DrawingArea.setAllPixelsToZero();
        aRSImageProducer_1108 = new ImageProducer(360, 132);
        DrawingArea.setAllPixelsToZero();
        aRSImageProducer_1109 = new ImageProducer(765, 503);
        DrawingArea.setAllPixelsToZero();
        aRSImageProducer_1112 = new ImageProducer(202, 238);
        DrawingArea.setAllPixelsToZero();
        aRSImageProducer_1113 = new ImageProducer(203, 238);
        DrawingArea.setAllPixelsToZero();
        aRSImageProducer_1114 = new ImageProducer(74, 94);
        DrawingArea.setAllPixelsToZero();
        aRSImageProducer_1115 = new ImageProducer(75, 94);
        DrawingArea.setAllPixelsToZero();
        if (titleStreamLoader != null) {
            // drawLogo();
            // loadTitleScreen();
        }
        welcomeScreenRaised = true;
    }

    public void drawSmoothLoadingText(int i, String s) {
        for (float f = LP; f < (float) i; f = (float) ((double) f + 0.29999999999999999D)) {
            drawLoadingText((int) f + 1, s);
            LP = i;
        }
    }

    @Override
    public void drawLoadingText(int i, String s) {
        resetImageProducers();
        if (newBoldFont == null) {
            super.drawLoadingText(i == -1 ? 100 : i, s + (i != -1 ? (" - " + i + "%") : ""));
            return;
        }
        final int percentage = i == -1 ? 100 : i;
        final int centerX = 765 / 2, centerY = (503 / 2) - 15;
        aRSImageProducer_1109.initDrawingArea();
        DrawingArea.setAllPixelsToZero();
        DrawingArea.fillPixels(centerX - 152, 304, 34, 0xFF0000, centerY);
        DrawingArea.fillPixels(centerX - 151, 302, 32, 0, centerY + 1);
        DrawingArea.drawPixels(centerX - 150, centerY + 2, percentage * 3, 30, 0xFF0000);
        DrawingArea.drawPixels((centerX - 150) + percentage * 3,
                centerY + 2,
                300 - percentage * 3,
                30,
                0);
        newBoldFont.drawCenteredString(s + (i != -1 ? " - " + i + "%" : ""),
                centerX,
                (centerY + 22),
                0xffffff,
                -1);
        aRSImageProducer_1109.drawGraphics(0, super.graphics, 0);
        if (welcomeScreenRaised) {
            welcomeScreenRaised = false;
        }
    }

    private void method65(int i, int j, int k, int l, Widget class9, int i1, boolean flag, int j1) {
        int anInt992;
        if (aBoolean972)
            anInt992 = 32;
        else
            anInt992 = 0;
        aBoolean972 = false;
        if (k >= i && k < i + 16 && l >= i1 && l < i1 + 16) {
            class9.scrollPosition -= anInt1213 * 4;
            if (flag) {
            }
        } else if (k >= i && k < i + 16 && l >= (i1 + j) - 16 && l < i1 + j) {
            class9.scrollPosition += anInt1213 * 4;
            if (flag) {
            }
        } else if (k >= i - anInt992 && k < i + 16 + anInt992 && l >= i1 + 16 && l < (i1 + j) - 16 && anInt1213 > 0) {
            int l1 = ((j - 32) * j) / j1;
            if (l1 < 8)
                l1 = 8;
            int i2 = l - i1 - 16 - l1 / 2;
            int j2 = j - 32 - l1;
            class9.scrollPosition = ((j1 - j) * i2) / j2;
            if (flag) {
            }
            aBoolean972 = true;
        }
    }

    private boolean method66(int i, int j, int k, int id) {
        crossX = super.saveClickX;
        crossY = super.saveClickY;
        crossType = 2;
        crossIndex = 0;
        return true;
    }

    private StreamLoader streamLoaderForName(int i, String s, String s1, int j, int k) {
        byte abyte0[] = null;
        int l = 5;
        try {
            if (decompressors[0] != null)
                abyte0 = decompressors[0].decompress(i);
        } catch (Exception _ex) {
        }
        if (abyte0 != null) {
            // aCRC32_930.reset();
            // aCRC32_930.update(abyte0);
            // int i1 = (int)aCRC32_930.getValue();
            // if(i1 != j)
        }
        if (abyte0 != null) {
            StreamLoader streamLoader = new StreamLoader(abyte0);
            return streamLoader;
        }
        if (abyte0 == null) {
            Downloader.init();
            return streamLoaderForName(i, s, s1, j, k);
        }
        int j1 = 0;
        while (abyte0 == null) {
            String s2 = "Unknown error";
            String request = "Requesting " + s;
            drawSmoothLoadingText(k, request);
            try {
                int k1 = 0;
                DataInputStream datainputstream = openJagGrabInputStream(s1 + j);
                byte abyte1[] = new byte[6];
                datainputstream.readFully(abyte1, 0, 6);
                Stream stream = new Stream(abyte1);
                stream.position = 3;
                int i2 = stream.read3Bytes() + 6;
                int j2 = 6;
                abyte0 = new byte[i2];
                System.arraycopy(abyte1, 0, abyte0, 0, 6);

                while (j2 < i2) {
                    int l2 = i2 - j2;
                    if (l2 > 1000)
                        l2 = 1000;
                    int j3 = datainputstream.read(abyte0, j2, l2);
                    if (j3 < 0) {
                        s2 = "Length error: " + j2 + "/" + i2;
                        throw new IOException("EOF");
                    }
                    j2 += j3;
                    int k3 = (j2 * 100) / i2;
                    if (k3 != k1)
                        drawSmoothLoadingText(k, "Loading " + s + " - " + k3 + "%");
                    k1 = k3;
                }
                datainputstream.close();
                try {
                    if (decompressors[0] != null)
                        decompressors[0].method234(abyte0.length, abyte0, i);
                } catch (Exception _ex) {
                    decompressors[0] = null;
                }
                /*
                 * if(abyte0 != null) { aCRC32_930.reset(); aCRC32_930.update(abyte0); int i3 =
                 * (int)aCRC32_930.getValue(); if(i3 != j) { abyte0 = null; j1++; s2 =
                 * "Checksum error: " + i3; } }
                 */
            } catch (IOException ioexception) {
                if (s2.equals("Unknown error"))
                    s2 = "Connection error";
                abyte0 = null;
            } catch (NullPointerException _ex) {
                s2 = "Null error";
                abyte0 = null;
                if (!Signlink.reporterror)
                    return null;
            } catch (ArrayIndexOutOfBoundsException _ex) {
                s2 = "Bounds error";
                abyte0 = null;
                if (!Signlink.reporterror)
                    return null;
            } catch (Exception _ex) {
                s2 = "Unexpected error";
                abyte0 = null;
                if (!Signlink.reporterror)
                    return null;
            }
            if (abyte0 == null) {
                for (int l1 = l; l1 > 0; l1--) {
                    if (j1 >= 3) {
                        drawSmoothLoadingText(k, "Game updated - please reload page");
                        l1 = 10;
                    } else {
                        drawSmoothLoadingText(k, s2 + " - Retrying in " + l1);
                    }
                    try {
                        Thread.sleep(1000L);
                    } catch (Exception _ex) {
                    }
                }

                l *= 2;
                if (l > 60)
                    l = 60;
                aBoolean872 = !aBoolean872;
            }

        }

        StreamLoader streamLoader_1 = new StreamLoader(abyte0);
        return streamLoader_1;
    }

    private StreamLoader streamLoaderFromFile(String file, String s, String s1, int j, int k) {
        byte abyte0[] = null;
        int l = 5;
        try {
            abyte0 = java.nio.file.Files.readAllBytes(Paths.get(file));
        } catch (IOException _ex) {
            throw new UncheckedIOException(_ex);
        }
        if (abyte0 != null) {
            // aCRC32_930.reset();
            // aCRC32_930.update(abyte0);
            // int i1 = (int)aCRC32_930.getValue();
            // if(i1 != j)
        }
        if (abyte0 != null) {
            StreamLoader streamLoader = new StreamLoader(abyte0);
            return streamLoader;
        }
        int j1 = 0;
        while (abyte0 == null) {
            String s2 = "Unknown error";
            String request = "Requesting " + s;
            drawSmoothLoadingText(k, request);
            try {
                int k1 = 0;
                DataInputStream datainputstream = openJagGrabInputStream(s1 + j);
                byte abyte1[] = new byte[6];
                datainputstream.readFully(abyte1, 0, 6);
                Stream stream = new Stream(abyte1);
                stream.position = 3;
                int i2 = stream.read3Bytes() + 6;
                int j2 = 6;
                abyte0 = new byte[i2];
                System.arraycopy(abyte1, 0, abyte0, 0, 6);

                while (j2 < i2) {
                    int l2 = i2 - j2;
                    if (l2 > 1000)
                        l2 = 1000;
                    int j3 = datainputstream.read(abyte0, j2, l2);
                    if (j3 < 0) {
                        s2 = "Length error: " + j2 + "/" + i2;
                        throw new IOException("EOF");
                    }
                    j2 += j3;
                    int k3 = (j2 * 100) / i2;
                    if (k3 != k1)
                        drawSmoothLoadingText(k, "Loading " + s + " - " + k3 + "%");
                    k1 = k3;
                }
                datainputstream.close();
                try {
                    // if (decompressors[0] != null)
                    // decompressors[0].method234(abyte0.length, abyte0, i);
                } catch (Exception _ex) {
                    decompressors[0] = null;
                }
                /*
                 * if(abyte0 != null) { aCRC32_930.reset(); aCRC32_930.update(abyte0); int i3 =
                 * (int)aCRC32_930.getValue(); if(i3 != j) { abyte0 = null; j1++; s2 =
                 * "Checksum error: " + i3; } }
                 */
            } catch (IOException ioexception) {
                if (s2.equals("Unknown error"))
                    s2 = "Connection error";
                abyte0 = null;
            } catch (NullPointerException _ex) {
                s2 = "Null error";
                abyte0 = null;
                if (!Signlink.reporterror)
                    return null;
            } catch (ArrayIndexOutOfBoundsException _ex) {
                s2 = "Bounds error";
                abyte0 = null;
                if (!Signlink.reporterror)
                    return null;
            } catch (Exception _ex) {
                s2 = "Unexpected error";
                abyte0 = null;
                if (!Signlink.reporterror)
                    return null;
            }
            if (abyte0 == null) {
                for (int l1 = l; l1 > 0; l1--) {
                    if (j1 >= 3) {
                        drawSmoothLoadingText(k, "Game updated - please reload page");
                        l1 = 10;
                    } else {
                        drawSmoothLoadingText(k, s2 + " - Retrying in " + l1);
                    }
                    try {
                        Thread.sleep(1000L);
                    } catch (Exception _ex) {
                    }
                }

                l *= 2;
                if (l > 60)
                    l = 60;
                aBoolean872 = !aBoolean872;
            }

        }

        StreamLoader streamLoader_1 = new StreamLoader(abyte0);
        return streamLoader_1;
    }

    private void dropClient() {
        if (anInt1011 > 0) {
            resetLogout();
            return;
        }
        DrawingArea.fillPixels(2, 229, 39, 0xffffff, 2); // white box around
        DrawingArea.drawPixels(3, 3, 227, 37, 0); // black fill
        regularText.drawText(0, "Connection lost.", 19, 120);
        regularText.drawText(0xffffff, "Connection lost.", 18, 119);
        regularText.drawText(0, "Please wait - attempting to reestablish.", 34, 117);
        regularText.drawText(0xffffff, "Please wait - attempting to reestablish.", 34, 116);
        titleScreenImageProducer.drawGraphics(frameMode == ScreenMode.FIXED ? 4 : 0, super.graphics,
                frameMode == ScreenMode.FIXED ? 4 : 0);
        anInt1021 = 0;
        destX = 0;
        RSSocket rsSocket = socketStream;
        loggedIn = false;
        loginFailures = 0;
        login(myUsername, myPassword, myAuth, true);
        if (!loggedIn)
            resetLogout();
        try {
            rsSocket.close();
        } catch (Exception _ex) {
        }
    }

    public void setNorth() {
        anInt1278 = 0;
        anInt1131 = 0;
        anInt896 = 0;
        minimapInt1 = 0;
        minimapInt2 = 0;
        minimapInt3 = 0;
    }

    private int itemHover = -1;
    private int lastItemHover = -1;

    private final List<Integer> DESCRIPTION_IDS = Arrays.asList(3823, 3214, 5064, 3900, 3322,49500);

    private void updateDescriptionInterface(int id, ItemDefinition def) {
        if (DESCRIPTION_IDS.stream().noneMatch(i -> i == id)) {
            return;
        }

        String[] description = ItemDescription.getDescription(def.id);
        if (description == null) {
            return;
        }

        String str = String.join("\\n@whi@", description);

        int maxWidth = 0;
        for (String line : description) {
            int textWidth = boldText.getTextWidth(line) + 7;
            if (textWidth > maxWidth) {
                maxWidth = textWidth;
            }
        }

        int height = (description.length * 19);

        String name = def.name;
        int nameWidth = boldText.getTextWidth(name) + 7;
        if (nameWidth > maxWidth) {
            maxWidth = nameWidth;
        }

        Widget.widgets[30731].width = maxWidth;
        Widget.widgets[30731].height = height;
        Widget.widgets[30732].message = name;
        Widget.widgets[30733].message = "@whi@" + str;
    }

    public int getDescriptionHoverX(boolean inventory, int dx, boolean check) {
        // System.out.println("Mouse x = " + mouseX + " | Dx = " + super.mouseX + " | "
        // + (super.mouseX - dx));
        return super.mouseX - dx > 90 ? 96 : (super.mouseX - dx) - 15;
    }

    public int getDescriptionHoverY(boolean inventory, int dy, boolean check) {
        // System.out.println("Mouse y = " + mouseY + " | Dy = " + super.mouseY + " | "
        // + (super.mouseY - dy));
        return super.mouseY - dy > 215 ? 190 : (super.mouseY - dy) + 25;
    }

    private void doAction(int i) {
        if (i < 0)
            return;
        /*
         * if (inputDialogState != 0) { inputDialogState = 0; inputTaken = true; }
         */
        int inventorySlot = menuActionCmd2[i];
        int interfaceId = menuActionCmd3[i];
        int cmd4 = menuActionCmd4[i];
        int l = menuActionID[i];
        int clicked = menuActionCmd1[i];
        int id = (clicked > 0x7fff ? cmd4 : clicked >> 14 & 0x7fff);

        if (l >= 2000)
            l -= 2000;

        if (l == 476) {
            alertSystem.setClosed(true);
        }

        if (debug) {
            debug(String.format(
                    "inventorySlot=%s, interfaceId=%s, cmd4=%s, l=%s, clicked=%s, id=%s\n",
                    inventorySlot,
                    interfaceId,
                    cmd4,
                    l,
                    clicked,
                    id));
            if (interfaceId > 0) {
                Widget rsi = Widget.get(interfaceId);

                if (rsi != null && rsi.valueIndexArray != null) {
                    debug(String.format("RSI Values: %s, %s",
                            Arrays.toString(rsi.valueIndexArray[0]),
                            settings[rsi.valueIndexArray[0][1]]));
                }
            }
        }
        gameframe.handleGameframeAction(l);
        CombatOverlays.menuClick(l, inventorySlot);
        if (l == 1075) {
            stream.createFrame(21);
            stream.writeWord(clicked);
        }
        if (l == 866) {
            stream.createFrame(44);
            stream.writeWord(interfaceId);
            stream.writeWord(clicked);
            stream.writeWord(inventorySlot);
            atInventoryLoopCycle = 0;
            atInventoryInterface = interfaceId;
            atInventoryIndex = inventorySlot;
            atInventoryInterfaceType = 2;
            if (Widget.widgets[interfaceId].parentID == openInterfaceID)
                atInventoryInterfaceType = 1;
            if (Widget.widgets[interfaceId].parentID == backDialogID)
                atInventoryInterfaceType = 3;
        }

        if (l == 1315) {
            inputString = "[NOT]" + clanName;
            sendPacket(1003);
        }
        if (l == 1316) {
            inputString = "[REC]" + clanName;
            sendPacket(1003);
        }
        if (l == 1317) {
            inputString = "[COR]" + clanName;
            sendPacket(1003);
        }
        if (l == 1318) {
            inputString = "[SER]" + clanName;
            sendPacket(1003);
        }
        if (l == 1319) {
            inputString = "[LIE]" + clanName;
            sendPacket(1003);
        }
        if (l == 1320) {
            inputString = "[CAP]" + clanName;
            sendPacket(1003);
        }
        if (l == 1321) {
            inputString = "[GEN]" + clanName;
            sendPacket(1003);
        }

        if (l == 851) {
            stream.createFrame(185);
            stream.writeWord(155);
        }
        if (l == 700) {
            if (tabInterfaceIDs[10] != -1) {
                if (tabID == 10) {
                    showTabComponents = !showTabComponents;
                } else {
                    showTabComponents = true;
                }
                tabID = 10;
                tabAreaAltered = true;
            }
        }
        if (l == 696) {
            setNorth();
        }
        if (l == 1506) { // Select quick prayers
            stream.createFrame(185);
            stream.writeWord(5001);
        }
        if (l == 104) {
            spellID = interfaceId;
            if (!autoCast || (autocastId != spellID)) {
                autoCast = true;
                autocastId = spellID;
                sendPacket185(autocastId, -1, 135);
                // pushMessage("Autocast spell selected.", 0, "");
            } else if (autocastId == spellID) {
                setAutoCastOff();
            }
        }
        if (l == 582) {
            Npc npc = npcArray[clicked];
            if (npc != null) {
                doWalkTo(2,
                        0,
                        1,
                        0,
                        myPlayer.smallY[0],
                        1,
                        0,
                        npc.smallY[0],
                        myPlayer.smallX[0],
                        false,
                        npc.smallX[0]);
                crossX = super.saveClickX;
                crossY = super.saveClickY;
                crossType = 2;
                crossIndex = 0;
                stream.createFrame(57);
                stream.method432(anInt1285);
                stream.method432(clicked);
                stream.writeShort(anInt1283);
                stream.method432(anInt1284);
            }
        }
        if (l == 234) {
            boolean flag1 = doWalkTo(2,
                    0,
                    0,
                    0,
                    myPlayer.smallY[0],
                    0,
                    0,
                    interfaceId,
                    myPlayer.smallX[0],
                    false,
                    inventorySlot);
            if (!flag1)
                flag1 = doWalkTo(2,
                        0,
                        1,
                        0,
                        myPlayer.smallY[0],
                        1,
                        0,
                        interfaceId,
                        myPlayer.smallX[0],
                        false,
                        inventorySlot);
            crossX = super.saveClickX;
            crossY = super.saveClickY;
            crossType = 2;
            crossIndex = 0;
            stream.createFrame(236);
            stream.writeShort(interfaceId + baseY);
            stream.method432(clicked);
            stream.writeShort(inventorySlot + baseX);
        }
        if (l == 62 && method66(clicked, interfaceId, inventorySlot, id)) {
            stream.createFrame(192);
            stream.writeWord(anInt1284);
            stream.writeDWord(id);
            stream.method433(interfaceId + baseY);
            stream.writeShort(anInt1283);
            stream.method433(inventorySlot + baseX);
            stream.writeWord(anInt1285);
        }
        if (l == 511) {
            boolean flag2 = doWalkTo(2,
                    0,
                    0,
                    0,
                    myPlayer.smallY[0],
                    0,
                    0,
                    interfaceId,
                    myPlayer.smallX[0],
                    false,
                    inventorySlot);
            if (!flag2)
                flag2 = doWalkTo(2,
                        0,
                        1,
                        0,
                        myPlayer.smallY[0],
                        1,
                        0,
                        interfaceId,
                        myPlayer.smallX[0],
                        false,
                        inventorySlot);
            crossX = super.saveClickX;
            crossY = super.saveClickY;
            crossType = 2;
            crossIndex = 0;
            stream.createFrame(25);
            stream.writeShort(anInt1284);
            stream.method432(anInt1285);
            stream.writeWord(clicked);
            stream.method432(interfaceId + baseY);
            stream.method433(anInt1283);
            stream.writeWord(inventorySlot + baseX);
        }
        if (l == 74) {
            stream.createFrame(122);
            stream.writeWord(interfaceId);
            stream.writeWord(inventorySlot);
            stream.method432(clicked);
            atInventoryLoopCycle = 0;
            atInventoryInterface = interfaceId;
            atInventoryIndex = inventorySlot;
            atInventoryInterfaceType = 2;
            if (Widget.widgets[interfaceId].parentID == openInterfaceID)
                atInventoryInterfaceType = 1;
            if (Widget.widgets[interfaceId].parentID == backDialogID)
                atInventoryInterfaceType = 3;
        }
        if (l == 222) {
            stream.createFrame(222);
            stream.writeWord(interfaceId);
            stream.writeByte(currentActionMenu);
        }
        if (l == 315) {
            Widget class9 = Widget.widgets[interfaceId];
            boolean flag8 = true;
            if (class9.contentType > 0)
                flag8 = promptUserForInput(class9);
            if (flag8) {
                switch (interfaceId) {
                    case 19144:
                        sendFrame248(15106, 3213);
                        method60(15106);
                        inputTaken = true;
                        break;
                    default:
                        Interface.buttonClicked(interfaceId);
                        stream.createFrame(185);
                        stream.writeWord(interfaceId);
                        break;
                }
            }
        }
        if (l == 561) {
            Player player = playerArray[clicked];
            if (player != null) {
                doWalkTo(2,
                        0,
                        1,
                        0,
                        myPlayer.smallY[0],
                        1,
                        0,
                        player.smallY[0],
                        myPlayer.smallX[0],
                        false,
                        player.smallX[0]);
                crossX = super.saveClickX;
                crossY = super.saveClickY;
                crossType = 2;
                crossIndex = 0;
                anInt1188 += clicked;
                if (anInt1188 >= 90) {
                    stream.createFrame(136);
                    anInt1188 = 0;
                }
                stream.createFrame(128);
                stream.writeWord(clicked);
            }
        }
        if (l == 20) {
            Npc class30_sub2_sub4_sub1_sub1_1 = npcArray[clicked];
            if (class30_sub2_sub4_sub1_sub1_1 != null) {
                doWalkTo(2,
                        0,
                        1,
                        0,
                        myPlayer.smallY[0],
                        1,
                        0,
                        class30_sub2_sub4_sub1_sub1_1.smallY[0],
                        myPlayer.smallX[0],
                        false,
                        class30_sub2_sub4_sub1_sub1_1.smallX[0]);
                crossX = super.saveClickX;
                crossY = super.saveClickY;
                crossType = 2;
                crossIndex = 0;
                stream.createFrame(155);
                stream.writeShort(clicked);
            }
        }
        if (l == 779) {
            Player class30_sub2_sub4_sub1_sub2_1 = playerArray[clicked];
            if (class30_sub2_sub4_sub1_sub2_1 != null) {
                doWalkTo(2,
                        0,
                        1,
                        0,
                        myPlayer.smallY[0],
                        1,
                        0,
                        class30_sub2_sub4_sub1_sub2_1.smallY[0],
                        myPlayer.smallX[0],
                        false,
                        class30_sub2_sub4_sub1_sub2_1.smallX[0]);
                crossX = super.saveClickX;
                crossY = super.saveClickY;
                crossType = 2;
                crossIndex = 0;
                stream.createFrame(153);
                stream.writeShort(clicked);
            }
        }
        if (l == 519) {
            if (!menuOpen)
                worldController.method312(super.saveClickY - 4, super.saveClickX - 4);
            else
                worldController.method312(interfaceId - 4, inventorySlot - 4);
        }
        if (l == 1062) {
            anInt924 += baseX;
            if (anInt924 >= 113) {
                stream.createFrame(183);
                stream.writeDWordBigEndian(0xe63271);
                anInt924 = 0;
            }
            method66(clicked, interfaceId, inventorySlot, id);
            stream.createFrame(228);
            stream.writeDWord(id);
            stream.method432(interfaceId + baseY);
            stream.writeWord(inventorySlot + baseX);
        }
        if (l == 679 && !dialogueOptionSelected) {
            stream.createFrame(40);
            stream.writeWord(interfaceId);
            dialogueOptionSelected = true;
        }
        if (l == 431) {
            stream.createFrame(129);
            stream.method432(inventorySlot);
            stream.writeWord(interfaceId);
            stream.method432(clicked);
            atInventoryLoopCycle = 0;
            atInventoryInterface = interfaceId;
            atInventoryIndex = inventorySlot;
            atInventoryInterfaceType = 2;
            if (Widget.widgets[interfaceId].parentID == openInterfaceID)
                atInventoryInterfaceType = 1;
            if (Widget.widgets[interfaceId].parentID == backDialogID)
                atInventoryInterfaceType = 3;
        }
        if (l == 337 || l == 42 || l == 792 || l == 322) {
            String s = menuActionName[i];
            int k1 = s.indexOf("@whi@");
            if (k1 != -1) {
                long l3 = TextClass.longForName(s.substring(k1 + 5).trim());
                if (l == 337)
                    addFriend(l3);
                if (l == 42)
                    addIgnore(l3);
                if (l == 792)
                    delFriend(l3);
                if (l == 322)
                    delIgnore(l3);
            }
        }
        if (l == 53) {
            stream.createFrame(135);
            stream.writeShort(inventorySlot);
            stream.method432(interfaceId);
            stream.method432(clicked);
            atInventoryLoopCycle = 0;
            atInventoryInterface = interfaceId;
            atInventoryIndex = inventorySlot;
            atInventoryInterfaceType = 2;
            if (Widget.widgets[interfaceId].parentID == openInterfaceID)
                atInventoryInterfaceType = 1;
            if (Widget.widgets[interfaceId].parentID == backDialogID)
                atInventoryInterfaceType = 3;
        }
        if (l == 54) {
            stream.createFrame(138);
            stream.method432(interfaceId);
            stream.method432(inventorySlot);
            stream.method432(clicked);
            atInventoryLoopCycle = 0;
            atInventoryInterface = interfaceId;
            atInventoryIndex = inventorySlot;
            atInventoryInterfaceType = 2;
            if (Widget.widgets[interfaceId].parentID == openInterfaceID)
                atInventoryInterfaceType = 1;
            if (Widget.widgets[interfaceId].parentID == backDialogID)
                atInventoryInterfaceType = 3;
        }
        if (l == 539) {
            stream.createFrame(16);
            stream.method432(clicked);
            stream.method433(inventorySlot);
            stream.method433(interfaceId);
            atInventoryLoopCycle = 0;
            atInventoryInterface = interfaceId;
            atInventoryIndex = inventorySlot;
            atInventoryInterfaceType = 2;
            if (Widget.widgets[interfaceId].parentID == openInterfaceID)
                atInventoryInterfaceType = 1;
            if (Widget.widgets[interfaceId].parentID == backDialogID)
                atInventoryInterfaceType = 3;
        }
        if (l == 484 || l == 6) {
            String s1 = menuActionName[i];
            int l1 = s1.indexOf("@whi@");
            if (l1 != -1) {
                s1 = s1.substring(l1 + 5).trim();
                String s7 = TextClass.fixName(TextClass.nameForLong(TextClass.longForName(s1)));
                boolean flag9 = false;
                for (int j3 = 0; j3 < playerCount; j3++) {
                    Player class30_sub2_sub4_sub1_sub2_7 = playerArray[playerIndices[j3]];
                    if (class30_sub2_sub4_sub1_sub2_7 == null || class30_sub2_sub4_sub1_sub2_7.name == null
                            || !class30_sub2_sub4_sub1_sub2_7.name.equalsIgnoreCase(s7))
                        continue;
                    doWalkTo(2,
                            0,
                            1,
                            0,
                            myPlayer.smallY[0],
                            1,
                            0,
                            class30_sub2_sub4_sub1_sub2_7.smallY[0],
                            myPlayer.smallX[0],
                            false,
                            class30_sub2_sub4_sub1_sub2_7.smallX[0]);
                    if (l == 484) {
                        stream.createFrame(139);
                        stream.writeShort(playerIndices[j3]);
                    }
                    if (l == 6) {
                        anInt1188 += clicked;
                        if (anInt1188 >= 90) {
                            stream.createFrame(136);
                            anInt1188 = 0;
                        }
                        stream.createFrame(128);
                        stream.writeWord(playerIndices[j3]);
                    }
                    flag9 = true;
                    break;
                }

                if (!flag9)
                    pushMessage("Unable to find " + s7, 0, "");
            }
        }

        if (l == 1673) {
            System.out.println("called gamble one " + l);
            String s1 = menuActionName[i];
            System.out.println("s1(name) is: " + s1);
            int l1 = s1.indexOf("@whi@");
            if (l1 != -1) {
                s1 = s1.substring(l1 + 5).trim();
                String s7 = TextClass.fixName(TextClass.nameForLong(TextClass.longForName(s1)));
                boolean flag9 = false;
                for (int j3 = 0; j3 < playerCount; j3++) {
                    Player class30_sub2_sub4_sub1_sub2_7 = playerArray[playerIndices[j3]];
                    if (class30_sub2_sub4_sub1_sub2_7 == null || class30_sub2_sub4_sub1_sub2_7.name == null
                            || !class30_sub2_sub4_sub1_sub2_7.name.equalsIgnoreCase(s7)) {
                        continue;
                    }
                    doWalkTo(2, 0, 1, 0, myPlayer.smallY[0], 1, 0, class30_sub2_sub4_sub1_sub2_7.smallY[0],
                            myPlayer.smallX[0], false, class30_sub2_sub4_sub1_sub2_7.smallX[0]);
                    stream.createFrame(193);
                    stream.method400(playerIndices[j3]);
                    flag9 = true;
                    break;
                }

                if (!flag9) {
                    pushMessage("Unable to find " + s7 + ".", 0, "");
                }
            } else {
                System.out.println("l1 was: " + l1);
            }
        }

        if (l == 870) {
            stream.createFrame(53);
            stream.writeWord(inventorySlot);
            stream.method432(anInt1283);
            stream.method433(clicked);
            stream.writeWord(anInt1284);
            stream.writeShort(anInt1285);
            stream.writeWord(interfaceId);
            atInventoryLoopCycle = 0;
            atInventoryInterface = interfaceId;
            atInventoryIndex = inventorySlot;
            atInventoryInterfaceType = 2;
            if (Widget.widgets[interfaceId].parentID == openInterfaceID)
                atInventoryInterfaceType = 1;
            if (Widget.widgets[interfaceId].parentID == backDialogID)
                atInventoryInterfaceType = 3;
        }
        if (l == 847) {
            stream.createFrame(87);
            stream.method432(clicked);
            stream.writeWord(interfaceId);
            stream.method432(inventorySlot);
            atInventoryLoopCycle = 0;
            atInventoryInterface = interfaceId;
            atInventoryIndex = inventorySlot;
            atInventoryInterfaceType = 2;
            if (Widget.widgets[interfaceId].parentID == openInterfaceID)
                atInventoryInterfaceType = 1;
            if (Widget.widgets[interfaceId].parentID == backDialogID)
                atInventoryInterfaceType = 3;
        }
        if (l == 626) {
            Widget class9_1 = Widget.widgets[interfaceId];
            spellSelected = 1;
            spellID = class9_1.id;
            anInt1137 = interfaceId;
            spellUsableOn = class9_1.spellUsableOn;
            itemSelected = 0;
            String s4 = class9_1.selectedActionName;
            if (s4.indexOf(" ") != -1)
                s4 = s4.substring(0, s4.indexOf(" "));
            String s8 = class9_1.selectedActionName;
            if (s8.indexOf(" ") != -1)
                s8 = s8.substring(s8.indexOf(" ") + 1);
            spellTooltip = s4 + " " + class9_1.spellName + " " + s8;
            if (spellUsableOn == 16) {
                tabID = 3;
                tabAreaAltered = true;
            }
            return;
        }
        if (l == 78) {
            stream.createFrame(117);
            stream.method433(interfaceId);
            stream.method432(clicked);
            stream.writeShort(inventorySlot);
            atInventoryLoopCycle = 0;
            atInventoryInterface = interfaceId;
            atInventoryIndex = inventorySlot;
            atInventoryInterfaceType = 2;
            if (Widget.widgets[interfaceId].parentID == openInterfaceID)
                atInventoryInterfaceType = 1;
            if (Widget.widgets[interfaceId].parentID == backDialogID)
                atInventoryInterfaceType = 3;
        }
        if (l == 27) {
            Player class30_sub2_sub4_sub1_sub2_2 = playerArray[clicked];
            if (class30_sub2_sub4_sub1_sub2_2 != null) {
                doWalkTo(2,
                        0,
                        1,
                        0,
                        myPlayer.smallY[0],
                        1,
                        0,
                        class30_sub2_sub4_sub1_sub2_2.smallY[0],
                        myPlayer.smallX[0],
                        false,
                        class30_sub2_sub4_sub1_sub2_2.smallX[0]);
                crossX = super.saveClickX;
                crossY = super.saveClickY;
                crossType = 2;
                crossIndex = 0;
                anInt986 += clicked;
                if (anInt986 >= 54) {
                    stream.createFrame(189);
                    stream.writeByte(234);
                    anInt986 = 0;
                }
                stream.createFrame(73);
                stream.writeShort(clicked);
            }
        }
        if (l == 213) {
            boolean flag3 = doWalkTo(2,
                    0,
                    0,
                    0,
                    myPlayer.smallY[0],
                    0,
                    0,
                    interfaceId,
                    myPlayer.smallX[0],
                    false,
                    inventorySlot);
            if (!flag3)
                flag3 = doWalkTo(2,
                        0,
                        1,
                        0,
                        myPlayer.smallY[0],
                        1,
                        0,
                        interfaceId,
                        myPlayer.smallX[0],
                        false,
                        inventorySlot);
            crossX = super.saveClickX;
            crossY = super.saveClickY;
            crossType = 2;
            crossIndex = 0;
            stream.createFrame(79);
            stream.writeShort(interfaceId + baseY);
            stream.writeWord(clicked);
            stream.method432(inventorySlot + baseX);
        }

        if ((l == 632 || l == 315) && inputDialogState == 3) {
            stream.createFrame(190);
            stream.writeDWord(clicked);
            inputDialogState = 0;
            inputTaken = true;
            return;
        }
        if (l == 632) {
            stream.createFrame(145);
            stream.method432(interfaceId);
            stream.method432(inventorySlot);
            stream.method432(clicked);
            atInventoryLoopCycle = 0;
            atInventoryInterface = interfaceId;
            atInventoryIndex = inventorySlot;
            atInventoryInterfaceType = 2;
            if (Widget.widgets[interfaceId].parentID == openInterfaceID)
                atInventoryInterfaceType = 1;
            if (Widget.widgets[interfaceId].parentID == backDialogID)
                atInventoryInterfaceType = 3;
        }
        if (l == 868) {
            stream.createFrame(137);
            stream.writeWord(interfaceId);
            stream.writeWord(inventorySlot);
            stream.writeWord(clicked);
            stream.writeDWord(ClientSettings.getInt("withdraw-x"));
            atInventoryLoopCycle = 0;
            atInventoryInterface = interfaceId;
            atInventoryIndex = inventorySlot;
            atInventoryInterfaceType = 2;
            if (Widget.widgets[interfaceId].parentID == openInterfaceID)
                atInventoryInterfaceType = 1;
            if (Widget.widgets[interfaceId].parentID == backDialogID)
                atInventoryInterfaceType = 3;
        }
        if (l == 1004) {
            if (tabInterfaceIDs[10] != -1) {
                tabID = 10;
                tabAreaAltered = true;
            }
        }
        if (l == 1003) {
            clanChatMode = 2;
            inputTaken = true;
        }
        if (l == 1002) {
            clanChatMode = 1;
            inputTaken = true;
        }
        if (l == 1001) {
            clanChatMode = 0;
            inputTaken = true;
        }
        if (l == 997) {
            publicChatMode = 3;
            inputTaken = true;
        }
        if (l == 996) {
            publicChatMode = 2;
            inputTaken = true;
        }
        if (l == 995) {
            publicChatMode = 1;
            inputTaken = true;
        }
        if (l == 994) {
            publicChatMode = 0;
            inputTaken = true;
        }
        if (l == 992) {
            privateChatMode = 2;
            inputTaken = true;
        }
        if (l == 991) {
            privateChatMode = 1;
            inputTaken = true;
        }
        if (l == 990) {
            privateChatMode = 0;
            inputTaken = true;
        }
        if (l == 987) {
            tradeMode = 2;
            inputTaken = true;
        }
        if (l == 986) {
            tradeMode = 1;
            inputTaken = true;
        }
        if (l == 985) {
            tradeMode = 0;
            inputTaken = true;
        }
        if (l == 493) {
            stream.createFrame(75);
            stream.method433(interfaceId);
            stream.writeShort(inventorySlot);
            stream.method432(clicked);
            atInventoryLoopCycle = 0;
            atInventoryInterface = interfaceId;
            atInventoryIndex = inventorySlot;
            atInventoryInterfaceType = 2;
            if (Widget.widgets[interfaceId].parentID == openInterfaceID)
                atInventoryInterfaceType = 1;
            if (Widget.widgets[interfaceId].parentID == backDialogID)
                atInventoryInterfaceType = 3;
        }
        if (l == 652) {
            boolean flag4 = doWalkTo(2,
                    0,
                    0,
                    0,
                    myPlayer.smallY[0],
                    0,
                    0,
                    interfaceId,
                    myPlayer.smallX[0],
                    false,
                    inventorySlot);
            if (!flag4)
                flag4 = doWalkTo(2,
                        0,
                        1,
                        0,
                        myPlayer.smallY[0],
                        1,
                        0,
                        interfaceId,
                        myPlayer.smallX[0],
                        false,
                        inventorySlot);
            crossX = super.saveClickX;
            crossY = super.saveClickY;
            crossType = 2;
            crossIndex = 0;
            stream.createFrame(156);
            stream.method432(inventorySlot + baseX);
            stream.writeShort(interfaceId + baseY);
            stream.method433(clicked);
        }
        if (l == 94) {
            boolean flag5 = doWalkTo(2,
                    0,
                    0,
                    0,
                    myPlayer.smallY[0],
                    0,
                    0,
                    interfaceId,
                    myPlayer.smallX[0],
                    false,
                    inventorySlot);
            if (!flag5)
                flag5 = doWalkTo(2,
                        0,
                        1,
                        0,
                        myPlayer.smallY[0],
                        1,
                        0,
                        interfaceId,
                        myPlayer.smallX[0],
                        false,
                        inventorySlot);
            crossX = super.saveClickX;
            crossY = super.saveClickY;
            crossType = 2;
            crossIndex = 0;
            stream.createFrame(181);
            stream.writeShort(interfaceId + baseY);
            stream.writeDWord(clicked);
            stream.writeShort(inventorySlot + baseX);
            stream.method432(anInt1137);
        }
        if (l == 646) {
            Interface.buttonClicked(interfaceId);
            stream.createFrame(185);
            stream.writeWord(interfaceId);
            Widget class9_2 = Widget.widgets[interfaceId];
            if (class9_2 instanceof CloseButtonWidget) {
                closeInterfaces();
            }
            if (class9_2.clickingChangesConfig) {
                if (class9_2.valueIndexArray != null && class9_2.valueIndexArray[0][0] == 5) {
                    int i2 = class9_2.valueIndexArray[0][1];
                    if (settings[i2] != class9_2.anIntArray212[0]) {
                        settings[i2] = class9_2.anIntArray212[0];
                        method33(i2);
                    }
                }
            }
        }
        if (l == 225) {
            Npc class30_sub2_sub4_sub1_sub1_2 = npcArray[clicked];
            if (class30_sub2_sub4_sub1_sub1_2 != null) {
                doWalkTo(2,
                        0,
                        1,
                        0,
                        myPlayer.smallY[0],
                        1,
                        0,
                        class30_sub2_sub4_sub1_sub1_2.smallY[0],
                        myPlayer.smallX[0],
                        false,
                        class30_sub2_sub4_sub1_sub1_2.smallX[0]);
                crossX = super.saveClickX;
                crossY = super.saveClickY;
                crossType = 2;
                crossIndex = 0;
                anInt1226 += clicked;
                if (anInt1226 >= 85) {
                    stream.createFrame(230);
                    stream.writeByte(239);
                    anInt1226 = 0;
                }
                stream.createFrame(17);
                stream.method433(clicked);
            }
        }
        if (l == 965) {
            Npc class30_sub2_sub4_sub1_sub1_3 = npcArray[clicked];
            if (class30_sub2_sub4_sub1_sub1_3 != null) {
                doWalkTo(2,
                        0,
                        1,
                        0,
                        myPlayer.smallY[0],
                        1,
                        0,
                        class30_sub2_sub4_sub1_sub1_3.smallY[0],
                        myPlayer.smallX[0],
                        false,
                        class30_sub2_sub4_sub1_sub1_3.smallX[0]);
                crossX = super.saveClickX;
                crossY = super.saveClickY;
                crossType = 2;
                crossIndex = 0;
                anInt1134++;
                if (anInt1134 >= 96) {
                    stream.createFrame(152);
                    stream.writeByte(88);
                    anInt1134 = 0;
                }
                stream.createFrame(21);
                stream.writeWord(clicked);
            }
        }
        if (l == 413) {
            Npc class30_sub2_sub4_sub1_sub1_4 = npcArray[clicked];
            if (class30_sub2_sub4_sub1_sub1_4 != null) {
                doWalkTo(2,
                        0,
                        1,
                        0,
                        myPlayer.smallY[0],
                        1,
                        0,
                        class30_sub2_sub4_sub1_sub1_4.smallY[0],
                        myPlayer.smallX[0],
                        false,
                        class30_sub2_sub4_sub1_sub1_4.smallX[0]);
                crossX = super.saveClickX;
                crossY = super.saveClickY;
                crossType = 2;
                crossIndex = 0;
                stream.createFrame(131);
                stream.method433(clicked);
                stream.method432(anInt1137);
            }
        }
        if (l == 200) {
            if (Widget.widgets[21370].isVisible()) {
                Widget.widgets[21370].setVisible(false);
                Widget.widgets[21362].setVisible(false);
            } else {
                closeInterfaces();
            }
        }
        if (l == 1025) {
            Npc npc = npcArray[clicked];
            if (npc != null) {
                NpcDefinition entityDef = npc.definition;
                if (entityDef.morphisms != null)
                    entityDef = entityDef.morph();
                if (entityDef != null) {
                    stream.createFrame(6); // examine npc
                    int hash = entityDef.id | (clicked << 16);
                    stream.writeDWord(hash);
                }
            }
        }

        if (l == 900) {
            method66(clicked, interfaceId, inventorySlot, id);
            stream.createFrame(252);
            stream.writeDWord(id);
            stream.writeShort(interfaceId + baseY);
            stream.method432(inventorySlot + baseX);
        }
        if (l == 412) {
            Npc class30_sub2_sub4_sub1_sub1_6 = npcArray[clicked];
            if (class30_sub2_sub4_sub1_sub1_6 != null) {
                doWalkTo(2,
                        0,
                        1,
                        0,
                        myPlayer.smallY[0],
                        1,
                        0,
                        class30_sub2_sub4_sub1_sub1_6.smallY[0],
                        myPlayer.smallX[0],
                        false,
                        class30_sub2_sub4_sub1_sub1_6.smallX[0]);
                crossX = super.saveClickX;
                crossY = super.saveClickY;
                crossType = 2;
                crossIndex = 0;
                stream.createFrame(72);
                stream.method432(clicked);
            }
        }
        if (l == 365) {
            Player class30_sub2_sub4_sub1_sub2_3 = playerArray[clicked];
            if (class30_sub2_sub4_sub1_sub2_3 != null) {
                doWalkTo(2,
                        0,
                        1,
                        0,
                        myPlayer.smallY[0],
                        1,
                        0,
                        class30_sub2_sub4_sub1_sub2_3.smallY[0],
                        myPlayer.smallX[0],
                        false,
                        class30_sub2_sub4_sub1_sub2_3.smallX[0]);
                crossX = super.saveClickX;
                crossY = super.saveClickY;
                crossType = 2;
                crossIndex = 0;
                stream.createFrame(249);
                stream.method432(clicked);
                stream.writeShort(anInt1137);
            }
        }
        if (l == 729) {
            Player class30_sub2_sub4_sub1_sub2_4 = playerArray[clicked];
            if (class30_sub2_sub4_sub1_sub2_4 != null) {
                doWalkTo(2,
                        0,
                        1,
                        0,
                        myPlayer.smallY[0],
                        1,
                        0,
                        class30_sub2_sub4_sub1_sub2_4.smallY[0],
                        myPlayer.smallX[0],
                        false,
                        class30_sub2_sub4_sub1_sub2_4.smallX[0]);
                crossX = super.saveClickX;
                crossY = super.saveClickY;
                crossType = 2;
                crossIndex = 0;
                stream.createFrame(39);
                stream.writeShort(clicked);
            }
        }

        if (l == 6300) {
            Player player = playerArray[clicked]; // player index in the player array
            if (player != null) {
                doWalkTo(2, 0, 1, 0, myPlayer.smallY[0], 1, 0, player.smallY[0], myPlayer.smallX[0], false,
                        player.smallX[0]);
                crossX = super.saveClickX;
                crossY = super.saveClickY;
                crossType = 2;
                crossIndex = 0;
                stream.createFrame(191);
                stream.writeShort1(clicked);

                System.out.println("player index there: " + clicked);
            }
        }

        if (l == 577) {
            Player class30_sub2_sub4_sub1_sub2_5 = playerArray[clicked];
            if (class30_sub2_sub4_sub1_sub2_5 != null) {
                doWalkTo(2,
                        0,
                        1,
                        0,
                        myPlayer.smallY[0],
                        1,
                        0,
                        class30_sub2_sub4_sub1_sub2_5.smallY[0],
                        myPlayer.smallX[0],
                        false,
                        class30_sub2_sub4_sub1_sub2_5.smallX[0]);
                crossX = super.saveClickX;
                crossY = super.saveClickY;
                crossType = 2;
                crossIndex = 0;
                stream.createFrame(139);
                stream.writeShort(clicked);
            }
        }
        if (l == 956 && method66(clicked, interfaceId, inventorySlot, id)) {
            stream.createFrame(35);
            stream.writeShort(inventorySlot + baseX);
            stream.method432(anInt1137);
            stream.method432(interfaceId + baseY);
            stream.writeShort(id);
        }
        if (l == 567) {
            boolean flag6 = doWalkTo(2,
                    0,
                    0,
                    0,
                    myPlayer.smallY[0],
                    0,
                    0,
                    interfaceId,
                    myPlayer.smallX[0],
                    false,
                    inventorySlot);
            if (!flag6)
                flag6 = doWalkTo(2,
                        0,
                        1,
                        0,
                        myPlayer.smallY[0],
                        1,
                        0,
                        interfaceId,
                        myPlayer.smallX[0],
                        false,
                        inventorySlot);
            crossX = super.saveClickX;
            crossY = super.saveClickY;
            crossType = 2;
            crossIndex = 0;
            stream.createFrame(23);
            stream.writeShort(interfaceId + baseY);
            stream.writeShort(clicked);
            stream.writeShort(inventorySlot + baseX);
        }
        if (l == 867) {
            stream.createFrame(43);
            stream.writeShort(interfaceId);
            stream.method432(clicked);
            stream.method432(inventorySlot);
            atInventoryLoopCycle = 0;
            atInventoryInterface = interfaceId;
            atInventoryIndex = inventorySlot;
            atInventoryInterfaceType = 2;
            if (Widget.widgets[interfaceId].parentID == openInterfaceID)
                atInventoryInterfaceType = 1;
            if (Widget.widgets[interfaceId].parentID == backDialogID)
                atInventoryInterfaceType = 3;
        }

        if (l == 543) {
            stream.createFrame(237);
            stream.writeWord(inventorySlot);
            stream.writeDWord(clicked);
            stream.writeWord(interfaceId);
            stream.method432(anInt1137);
            atInventoryLoopCycle = 0;
            atInventoryInterface = interfaceId;
            atInventoryIndex = inventorySlot;
            atInventoryInterfaceType = 2;
            if (Widget.widgets[interfaceId].parentID == openInterfaceID)
                atInventoryInterfaceType = 1;
            if (Widget.widgets[interfaceId].parentID == backDialogID)
                atInventoryInterfaceType = 3;
        }
        if (l == 606) {
            String s2 = menuActionName[i];
            int j2 = s2.indexOf("@whi@");
            if (j2 != -1)
                if (openInterfaceID == -1) {
                    closeInterfaces();
                    reportAbuseInput = s2.substring(j2 + 5).trim();
                    canMute = false;
                    for (int i3 = 0; i3 < Widget.widgets.length; i3++) {
                        if (Widget.widgets[i3] == null || Widget.widgets[i3].contentType != 600)
                            continue;
                        reportAbuseInterfaceID = openInterfaceID = Widget.widgets[i3].parentID;
                        break;
                    }

                } else {
                    pushMessage(
                            "Please close the interface you have open before using 'report abuse'",
                            0,
                            "");
                }
        }
        if (l == 491) {
            Player class30_sub2_sub4_sub1_sub2_6 = playerArray[clicked];
            if (class30_sub2_sub4_sub1_sub2_6 != null) {
                doWalkTo(2,
                        0,
                        1,
                        0,
                        myPlayer.smallY[0],
                        1,
                        0,
                        class30_sub2_sub4_sub1_sub2_6.smallY[0],
                        myPlayer.smallX[0],
                        false,
                        class30_sub2_sub4_sub1_sub2_6.smallX[0]);
                crossX = super.saveClickX;
                crossY = super.saveClickY;
                crossType = 2;
                crossIndex = 0;
                stream.createFrame(14);
                stream.method432(anInt1284);
                stream.writeWord(clicked);
                stream.writeWord(anInt1285);
                stream.writeShort(anInt1283);
            }
        }
        if (l == 639) {
            String s3 = menuActionName[i];
            int k2 = s3.indexOf("@whi@");
            if (k2 != -1) {
                long l4 = TextClass.longForName(s3.substring(k2 + 5).trim());
                int k3 = -1;
                for (int i4 = 0; i4 < friendsCount; i4++) {
                    if (friendsListAsLongs[i4] != l4)
                        continue;
                    k3 = i4;
                    break;
                }

                if (k3 != -1 && friendsNodeIDs[k3] > 0) {
                    inputTaken = true;
                    inputDialogState = 0;
                    messagePromptRaised = true;
                    promptInput = "";
                    friendsListAction = 3;
                    aLong953 = friendsListAsLongs[k3];
                    aString1121 = "Enter message to send to " + friendsList[k3];
                }
            }
        }
        if (l == 454) {
            stream.createFrame(41);
            stream.method432(clicked);
            stream.method432(inventorySlot);
            stream.method432(interfaceId);
            atInventoryLoopCycle = 0;
            atInventoryInterface = interfaceId;
            atInventoryIndex = inventorySlot;
            atInventoryInterfaceType = 2;
            if (Widget.widgets[interfaceId].parentID == openInterfaceID)
                atInventoryInterfaceType = 1;
            if (Widget.widgets[interfaceId].parentID == backDialogID)
                atInventoryInterfaceType = 3;
        }
        if (l == 478) {
            Npc class30_sub2_sub4_sub1_sub1_7 = npcArray[clicked];
            if (class30_sub2_sub4_sub1_sub1_7 != null) {
                doWalkTo(2,
                        0,
                        1,
                        0,
                        myPlayer.smallY[0],
                        1,
                        0,
                        class30_sub2_sub4_sub1_sub1_7.smallY[0],
                        myPlayer.smallX[0],
                        false,
                        class30_sub2_sub4_sub1_sub1_7.smallX[0]);
                crossX = super.saveClickX;
                crossY = super.saveClickY;
                crossType = 2;
                crossIndex = 0;
                if ((clicked & 3) == 0)
                    anInt1155++;
                if (anInt1155 >= 53) {
                    stream.createFrame(85);
                    stream.writeByte(66);
                    anInt1155 = 0;
                }
                stream.createFrame(18);
                stream.writeShort(clicked);
            }
        }
        if (l == 113) {
            method66(clicked, interfaceId, inventorySlot, id);
            stream.createFrame(70);
            stream.writeShort(inventorySlot + baseX);
            stream.writeWord(interfaceId + baseY);
            stream.writeDWord(id);
        }
        if (l == 872) {
            method66(clicked, interfaceId, inventorySlot, id);
            stream.createFrame(234);
            stream.method433(inventorySlot + baseX);
            stream.writeDWord(id);
            stream.method433(interfaceId + baseY);
        }
        if (l == 502) {
            method66(clicked, interfaceId, inventorySlot, id);
            stream.createFrame(132);
            stream.method433(inventorySlot + baseX);
            stream.writeDWord(id);
            stream.method432(interfaceId + baseY);
        }
        if (l == 1125) {
            ItemDefinition itemDef = ItemDefinition.forID(clicked);
            Widget class9_4 = Widget.widgets[interfaceId];
            stream.createFrame(2); // examine item
            stream.method432(itemDef.id);
            stream.writeDWord(class9_4.stacks[inventorySlot]);
        }
        if (l == 169) {
            Interface.buttonClicked(interfaceId);
            stream.createFrame(185);
            stream.writeWord(interfaceId);
            Widget class9_3 = Widget.widgets[interfaceId];
            if (class9_3.clickingChangesConfig) {
                if (class9_3.valueIndexArray != null && class9_3.valueIndexArray[0][0] == 5) {
                    int l2 = class9_3.valueIndexArray[0][1];
                    settings[l2] = 1 - settings[l2];
                    method33(l2);
                    Interface.configButton(l2, settings[l2]);
                }
            }
        }
        if (l == 1100) {
            Widget button = Widget.widgets[interfaceId];
            button.setMenuVisible(!button.isMenuVisible());
            boolean open = button.isMenuVisible();
            button.tooltip = open ? "Close" : "Open";
        }
        if (l == 1200) {
            stream.createFrame(185);
            stream.writeWord(interfaceId);
            Widget item = Widget.widgets[interfaceId];
            Widget menu = Widget.widgets[item.hoverType];
            menu.setMenuItem(item.getMenuItem());
            menu.setMenuVisible(false);
        }
        if (l == 447) {
            itemSelected = 1;
            anInt1283 = inventorySlot;
            anInt1284 = interfaceId;
            anInt1285 = clicked;
            selectedItemName = ItemDefinition.forID(clicked).name;
            spellSelected = 0;
            return;
        }
        if (l == 1226) {
            int j1 = id;
            ObjectDefinition class46 = ObjectDefinition.forID(j1);
            String s10;
            if (class46.description != null)
                s10 = new String(class46.description);
            else
                s10 = "It's a " + class46.name + ".";
            pushMessage(s10, 0, "");
        }
        if (l == 244) {
            boolean flag7 = doWalkTo(2,
                    0,
                    0,
                    0,
                    myPlayer.smallY[0],
                    0,
                    0,
                    interfaceId,
                    myPlayer.smallX[0],
                    false,
                    inventorySlot);
            if (!flag7)
                flag7 = doWalkTo(2,
                        0,
                        1,
                        0,
                        myPlayer.smallY[0],
                        1,
                        0,
                        interfaceId,
                        myPlayer.smallX[0],
                        false,
                        inventorySlot);
            crossX = super.saveClickX;
            crossY = super.saveClickY;
            crossType = 2;
            crossIndex = 0;
            stream.createFrame(253);
            stream.writeShort(inventorySlot + baseX);
            stream.method433(interfaceId + baseY);
            stream.method432(clicked);
        }
        if (l == 1448) {
            ItemDefinition itemDef_1 = ItemDefinition.forID(clicked);
            String s6;
            stream.createFrame(2); // examine item
            stream.method432(itemDef_1.id);
            stream.writeDWord(cmd4);
            /*
             * if (itemDef_1.description != null) s6 = new String(itemDef_1.description);
             * else s6 = "It's a " + itemDef_1.name + "."; pushMessage(s6, 0, "");
             */
        }
        itemSelected = 0;
        spellSelected = 0;

    }

    @SuppressWarnings("unused")
    private void method70() {
        anInt1251 = 0;
        int j = (myPlayer.x >> 7) + baseX;
        int k = (myPlayer.y >> 7) + baseY;
        if (j >= 3053 && j <= 3156 && k >= 3056 && k <= 3136)
            anInt1251 = 1;
        if (j >= 3072 && j <= 3118 && k >= 9492 && k <= 9535)
            anInt1251 = 1;
        if (anInt1251 == 1 && j >= 3139 && j <= 3199 && k >= 3008 && k <= 3062)
            anInt1251 = 0;
    }

    public void run() {
        /*
         * if (drawFlames) { drawFlames(); } else {
         */
        super.run();
        // }
    }

    private void build3dScreenMenu() {
        if (itemSelected == 0 && spellSelected == 0) {
            menuActionName[menuActionRow] = "Walk here";
            menuActionID[menuActionRow] = 519;
            menuActionCmd2[menuActionRow] = super.mouseX;
            menuActionCmd3[menuActionRow] = super.mouseY;
            menuActionRow++;
        }
        int j = -1;
        for (int k = 0; k < Model.anInt1687; k++) {
            int l = Model.anIntArray1688[k];// data
            int i1 = l & 0x7f;// x
            int j1 = l >> 7 & 0x7f;// y
            int k1 = l >> 29 & 3;// face
            int l1 = l >> 14 & 0x7fff;
            if (l == j)
                continue;
            j = l;
            if (k1 == 2 && worldController.method304(plane, i1, j1, l) >= 0) {
                l1 = Model.anIntArray1689[k];
                ObjectDefinition class46 = ObjectDefinition.forID(l1);
                if (class46 == null) {
                    continue;
                }
                if (class46.morphisms != null) {
                    class46 = class46.method580();
                }
                if (class46 == null) {
                    continue;
                }
                if (class46.name == null && !clientData) {
                    continue;
                }

                if (itemSelected == 1) {
                    menuActionName[menuActionRow] = "Use " + selectedItemName + " with @cya@" + class46.name;
                    menuActionID[menuActionRow] = 62;
                    menuActionCmd1[menuActionRow] = l;
                    menuActionCmd2[menuActionRow] = i1;
                    menuActionCmd3[menuActionRow] = j1;
                    menuActionCmd4[menuActionRow] = l1;
                    menuActionRow++;
                } else if (spellSelected == 1) {
                    if ((spellUsableOn & 4) == 4) {
                        menuActionName[menuActionRow] = spellTooltip + " @cya@" + class46.name;
                        menuActionID[menuActionRow] = 956;
                        menuActionCmd1[menuActionRow] = l;
                        menuActionCmd2[menuActionRow] = i1;
                        menuActionCmd3[menuActionRow] = j1;
                        menuActionCmd4[menuActionRow] = l1;
                        menuActionRow++;
                    }
                } else {
                    if (class46.actions != null) {
                        for (int i2 = 4; i2 >= 0; i2--)
                            if (class46.actions[i2] != null) {
                                menuActionName[menuActionRow] = class46.actions[i2] + " @cya@" + class46.name;
                                if (i2 == 0)
                                    menuActionID[menuActionRow] = 502;
                                if (i2 == 1)
                                    menuActionID[menuActionRow] = 900;
                                if (i2 == 2)
                                    menuActionID[menuActionRow] = 113;
                                if (i2 == 3)
                                    menuActionID[menuActionRow] = 872;
                                if (i2 == 4)
                                    menuActionID[menuActionRow] = 1062;
                                menuActionCmd1[menuActionRow] = l;
                                menuActionCmd2[menuActionRow] = i1;
                                menuActionCmd3[menuActionRow] = j1;
                                menuActionCmd4[menuActionRow] = l1;
                                menuActionRow++;
                            }

                    }
                    menuActionName[menuActionRow] = "Examine @cya@" + class46.name
                    	    + (clientData ? " @whi@(@yel@ID:@whi@" + class46.type + ")"
                    	    + "@or2@ (M: " + class46.modelIds[0] + ")"
                    	    + "@whi@ (" + (i1 + baseX) + ", " + (j1 + baseY) + ")"
                    	    : "");
                    menuActionID[menuActionRow] = 1226;
                    menuActionCmd1[menuActionRow] = class46.type << 14;
                    menuActionCmd2[menuActionRow] = i1;
                    menuActionCmd3[menuActionRow] = j1;
                    menuActionCmd4[menuActionRow] = l1;
                    menuActionRow++;
                }
            }
            if (k1 == 1) {
                Npc npc = npcArray[l1];
                try {
                    if (npc.definition.size == 1 && (npc.x & 0x7f) == 64 && (npc.y & 0x7f) == 64) {
                        for (int j2 = 0; j2 < npcCount; j2++) {
                            Npc npc2 = npcArray[npcIndices[j2]];
                            if (npc2 != null && npc2 != npc && npc2.definition.size == 1 && npc2.x == npc.x
                                    && npc2.y == npc.y)
                                buildAtNPCMenu(npc2.definition, npcIndices[j2], j1, i1);
                        }
                        for (int l2 = 0; l2 < playerCount; l2++) {
                            Player player = playerArray[playerIndices[l2]];
                            if (player != null && player.x == npc.x && player.y == npc.y)
                                buildAtPlayerMenu(i1, playerIndices[l2], player, j1);
                        }
                    }
                    buildAtNPCMenu(npc.definition, l1, j1, i1);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
            if (k1 == 0) {
                Player player = playerArray[l1];
                if ((player.x & 0x7f) == 64 && (player.y & 0x7f) == 64) {
                    for (int k2 = 0; k2 < npcCount; k2++) {
                        Npc class30_sub2_sub4_sub1_sub1_2 = npcArray[npcIndices[k2]];
                        if (class30_sub2_sub4_sub1_sub1_2 != null && class30_sub2_sub4_sub1_sub1_2.definition.size == 1
                                && class30_sub2_sub4_sub1_sub1_2.x == player.x
                                && class30_sub2_sub4_sub1_sub1_2.y == player.y)
                            buildAtNPCMenu(class30_sub2_sub4_sub1_sub1_2.definition,
                                    npcIndices[k2],
                                    j1,
                                    i1);
                    }

                    for (int i3 = 0; i3 < playerCount; i3++) {
                        Player class30_sub2_sub4_sub1_sub2_2 = playerArray[playerIndices[i3]];
                        if (class30_sub2_sub4_sub1_sub2_2 != null && class30_sub2_sub4_sub1_sub2_2 != player
                                && class30_sub2_sub4_sub1_sub2_2.x == player.x
                                && class30_sub2_sub4_sub1_sub2_2.y == player.y)
                            buildAtPlayerMenu(i1,
                                    playerIndices[i3],
                                    class30_sub2_sub4_sub1_sub2_2,
                                    j1);
                    }

                }
                buildAtPlayerMenu(i1, l1, player, j1);
            }
            if (k1 == 3) {
                NodeList class19 = groundArray[plane][i1][j1];
                if (class19 != null) {
                    for (Item item = (Item) class19.getFirst(); item != null; item = (Item) class19.getNext()) {
                        ItemDefinition itemDef = ItemDefinition.forID(item.ID);

                        if (itemSelected == 1) {
                            menuActionName[menuActionRow] = "Use " + selectedItemName + " with @lre@" + itemDef.name;
                            menuActionID[menuActionRow] = 511;
                            menuActionCmd1[menuActionRow] = item.ID;
                            menuActionCmd2[menuActionRow] = i1;
                            menuActionCmd3[menuActionRow] = j1;
                            menuActionRow++;
                        } else if (spellSelected == 1) {
                            if ((spellUsableOn & 1) == 1) {
                                menuActionName[menuActionRow] = spellTooltip + " @lre@" + itemDef.name;
                                menuActionID[menuActionRow] = 94;
                                menuActionCmd1[menuActionRow] = item.ID;
                                menuActionCmd2[menuActionRow] = i1;
                                menuActionCmd3[menuActionRow] = j1;
                                menuActionRow++;
                            }
                        } else {
                            for (int j3 = 4; j3 >= 0; j3--)

                                if (itemDef.groundActions != null && itemDef.groundActions[j3] != null) {
                                    menuActionName[menuActionRow] = itemDef.groundActions[j3] + " @lre@" + itemDef.name;
                                    if (j3 == 0)
                                        menuActionID[menuActionRow] = 652;
                                    if (j3 == 1)
                                        menuActionID[menuActionRow] = 567;
                                    if (j3 == 2)
                                        menuActionID[menuActionRow] = 234;
                                    if (j3 == 3)
                                        menuActionID[menuActionRow] = 244;
                                    if (j3 == 4)
                                        menuActionID[menuActionRow] = 213;
                                    menuActionCmd1[menuActionRow] = item.ID;
                                    menuActionCmd2[menuActionRow] = i1;
                                    menuActionCmd3[menuActionRow] = j1;
                                    menuActionRow++;
                                } else if (j3 == 2) {
                                    menuActionName[menuActionRow] = "Take @lre@" + itemDef.name;
                                    menuActionID[menuActionRow] = 234;
                                    menuActionCmd1[menuActionRow] = item.ID;
                                    menuActionCmd2[menuActionRow] = i1;
                                    menuActionCmd3[menuActionRow] = j1;
                                    menuActionRow++;
                                }

                            menuActionName[menuActionRow] = "Examine @lre@" + itemDef.name;
                            menuActionID[menuActionRow] = 1448;
                            menuActionCmd1[menuActionRow] = item.ID;
                            menuActionCmd2[menuActionRow] = i1;
                            menuActionCmd3[menuActionRow] = j1;
                            menuActionCmd4[menuActionRow] = item.itemAmount;
                            menuActionRow++;
                        }
                    }

                }
            }
        }
    }

    public void cleanUpForQuit() {
        Signlink.reporterror = false;
        try {
            if (socketStream != null) {
                socketStream.close();
            }
        } catch (Exception _ex) {
        }
        socketStream = null;
        stopMidi();
        onDemandFetcher.disable();
        onDemandFetcher = null;
        aStream_834 = null;
        stream = null;
        aStream_847 = null;
        inStream = null;
        anIntArray1234 = null;
        aByteArrayArray1183 = null;
        aByteArrayArray1247 = null;
        anIntArray1235 = null;
        anIntArray1236 = null;
        tileHeights = null;
        tileFlags = null;
        worldController = null;
        aClass11Array1230 = null;
        anIntArrayArray901 = null;
        anIntArrayArray825 = null;
        bigX = null;
        bigY = null;
        aByteArray912 = null;
        tabAreaImageProducer = null;
        leftFrame = null;
        topFrame = null;
        aRSImageProducer_1164 = null;
        titleScreenImageProducer = null;
        chatAreaImageProducer = null;
        aRSImageProducer_1125 = null;
        /* Null pointers for custom sprites */
        mapBack = null;
        mapBack2 = null;
        sideIcons = null;
        compass = null;
        hitMarks = null;
        headIcons = null;
        skullIcons = null;
        headIconsHint = null;
        crosses = null;
        mapDotItem = null;
        mapDotNPC = null;
        mapDotPlayer = null;
        mapDotFriend = null;
        mapDotTeam = null;
        mapScenes = null;
        mapFunctions = null;
        anIntArrayArray929 = null;
        playerArray = null;
        playerIndices = null;
        anIntArray894 = null;
        aStreamArray895s = null;
        anIntArray840 = null;
        npcArray = null;
        npcIndices = null;
        groundArray = null;
        aClass19_1179 = null;
        aClass19_1013 = null;
        incompleteAnimables = null;
        menuActionCmd2 = null;
        menuActionCmd3 = null;
        menuActionCmd4 = null;
        menuActionID = null;
        menuActionCmd1 = null;
        menuActionName = null;
        settings = null;
        anIntArray1072 = null;
        anIntArray1073 = null;
        aClass30_Sub2_Sub1_Sub1Array1140 = null;
        minimapImage = null;
        friendsList = null;
        friendsListAsLongs = null;
        friendsNodeIDs = null;
        aRSImageProducer_1110 = null;
        aRSImageProducer_1111 = null;
        aRSImageProducer_1107 = null;
        aRSImageProducer_1108 = null;
        aRSImageProducer_1109 = null;
        aRSImageProducer_1112 = null;
        aRSImageProducer_1113 = null;
        aRSImageProducer_1114 = null;
        aRSImageProducer_1115 = null;
        multiOverlay = null;
        ObjectDefinition.nullLoader();
        NpcDefinition.nullLoader();
        ItemDefinition.nullLoader();
        Floor.cache = null;
        Floors.OSRSFloor.underlays = null;
        Floors.OverLayFlo317.overLayFlo317s = null;
        Floors.OSRSFloor.overlays = null;
        IdentityKit.cache = null;
        Widget.widgets = null;
        Animation.nullLoader();
        Graphic.nullLoader();
        Graphic.aMRUNodes_415 = null;
        Varp.cache = null;
        super.fullGameScreen = null;
        Player.mruNodes = null;
        Texture.nullLoader();
        WorldController.nullLoader();
        Model.nullLoader();
        ps.disergent.client.Frame.nullLoader();
        System.gc();
    }

    public Component getGameComponent() {
        if (Signlink.mainapp != null)
            return Signlink.mainapp;
        if (super.gameFrame != null)
            return super.gameFrame;
        else
            return this;
    }

    public void tabToReplyPm() {
        List<String> validNames = new ArrayList<>();

        for (int j = 0; j < 100; j++) {
            if (chatMessages[j] != null) {
                int chatType = chatTypes[j];
                if (chatType == 3 || chatType == 7) {
                    validNames.add(chatNames[j]);
                }
            }
        }

        if (validNames.isEmpty()) {
            pushMessage("You have not received any messages.", 0, "");
            return;
        }

        if (tabCount >= validNames.size()) {
            tabCount = 0;
        }

        String name = validNames.get(tabCount);

        if (name != null) {
            Matcher matcher = CROWN_PATTERN.matcher(name);

            while (matcher.find()) {
                String group = matcher.group();
                name = name.substring(group.length());
            }
        }

        long namel = TextClass.longForName(name.trim());

        int node = -1;
        for (int count = 0; count < friendsListAsLongs.length; count++) {
            if (friendsListAsLongs[count] != namel)
                continue;
            node = count;
            break;
        }

        if (privateChatMode != 0 && node == -1) {
            pushMessage("Turn your private chat to on or add this player to message them.", 0, "");
            return;
        }

        inputTaken = true;
        inputDialogState = 0;
        messagePromptRaised = true;
        promptInput = "";
        friendsListAction = 3;
        aLong953 = namel;
        aString1121 = "Enter message to send to " + TextClass.fixName(TextClass.nameForLong(namel));
        tabCount++;
    }

    private void reloadInterfaces() {
        TextDrawingArea aclass30_sub2_sub1_sub4s[] = {smallText, regularText, boldText, aTextDrawingArea_1273};
        Widget.loadCustom(aclass30_sub2_sub1_sub4s);
        Interface.loadInterfaces(aclass30_sub2_sub1_sub4s);
        WidgetInitializer.init();

        RSFont[] newFonts = {newSmallFont, newRegularFont, newBoldFont};
        // Interface.unpack(streamLoader_1, aclass30_sub2_sub1_sub4s, mediaArchive,
        // newFonts);
        tabAreaAltered = true;
        pushMessage("Interfaces reloaded.", 0, "");
    }

    private void method73() {
        do {
            int j = readChar(-796);
            if (j == -1)
                break;
            if (backDialogID != -1 && !dialogueOptionSelected) {
                if (j == 32) {
                    int[] dialogues = {4885, 4890, 4896, 4903, 971, 976, 982, 989, 356 + 3, 356 + 3, 359 + 3, 363 + 3,
                            368 + 3, 374 + 3,
                            // Levelups
                            6247 + 3, 6253 + 3, 6206 + 3, 6216 + 3, 4443 + 3, 6242 + 3, 6211 + 3, 6226 + 3, 4272 + 3,
                            6231 + 3, 6258 + 3, 4282 + 3, 6263 + 3, 6221 + 3, 4416 + 3, 6237 + 3, 4277 + 3, 4261 + 3,
                            4261 + 3, 12122 + 3, 52_789 + 3, 4267 + 3, 7267 + 3, 8267 + 3, 9267 + 3, 10267 + 3,
                            306 + 3};
                    int[] continueComponents = {4907, 4899, 4892, 4886};

                    for (int component : continueComponents) {
                        if (Widget.get(component).xOffset != 0 || Widget.get(component).yOffset != 0) {
                            return;
                        }
                    }

                    for (int dialogue : dialogues) {
                        if (backDialogID == dialogue - 3) {
                            stream.createFrame(40);
                            stream.writeWord(0);
                            dialogueOptionSelected = true;
                            return;
                        }
                    }
                } else {
                    int option = j - 49;
                    int interfaceId = 0;
                    if (backDialogID == 2480) {
                        interfaceId = 2482;
                    } else if (backDialogID == 2469) {
                        interfaceId = 2471;
                    } else if (backDialogID == 2459) {
                        interfaceId = 2461;
                    } else if (backDialogID == 2492) {
                        interfaceId = 2494;
                    }
                    if (interfaceId != 0) {
                        Client.instance.stream.createFrame(185);
                        Client.instance.stream.writeWord(interfaceId + option);
                    }
                }
            }

            if (openInterfaceID != -1) {
                if (openInterfaceID == reportAbuseInterfaceID) {
                    if (j == 8 && reportAbuseInput.length() > 0)
                        reportAbuseInput = reportAbuseInput.substring(0,
                                reportAbuseInput.length() - 1);
                    if ((j >= 97 && j <= 122 || j >= 65 && j <= 90 || j >= 48 && j <= 57 || j == 32)
                            && reportAbuseInput.length() < 12)
                        reportAbuseInput += (char) j;
                    return;
                }

                try {
                    Widget open = Widget.get(openInterfaceID);
                    if (open.children != null) {
                        for (int i = 0; i < open.children.length; i++) {
                            Widget child = Widget.get(open.children[i]);
                            if (child == null)
                                continue;
                            if (child.inputField) {
                                if (j == 8) {
                                    if (child.message.length() > 0) {
                                        if (child.message.equalsIgnoreCase(child.defaultInputFieldString))
                                            return;
                                        child.message = child.message.substring(0,
                                                child.message.length() - 1);
                                        if (child.message.length() == 0) {
                                            child.message = child.defaultInputFieldString;
                                        }
                                        Interface.inputFieldEdited(open.children[i]);
                                        if (child.inputFieldInteractsWithServer) {
                                            sendInputFieldToServer(child);
                                        }
                                        if (child.message.equals("::inter")) {
                                            reloadInterfaces();
                                        }
                                    }
                                } else {
                                    if (j >= 32 && j <= 122) {
                                        if (child.message.equalsIgnoreCase(child.defaultInputFieldString))
                                            child.message = "";
                                        if (child.message.length() < 21) {
                                            child.message += (char) j;
                                            Interface.inputFieldEdited(open.children[i]);
                                            if (child.inputFieldInteractsWithServer) {
                                                sendInputFieldToServer(child);
                                            }
                                            if (child.message.equals("::inter")) {
                                                reloadInterfaces();
                                            }
                                        }
                                    }
                                }
                                return;
                            }
                        }
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }

            if (messagePromptRaised) {
                if (j >= 32 && j <= 122 && promptInput.length() < 80) {
                    promptInput += (char) j;
                    inputTaken = true;
                }
                if (j == 8 && promptInput.length() > 0) {
                    promptInput = promptInput.substring(0, promptInput.length() - 1);
                    inputTaken = true;
                }
                if (j == 13 || j == 10) {
                    messagePromptRaised = false;
                    inputTaken = true;
                    if (friendsListAction == 1) {
                        long l = TextClass.longForName(promptInput);
                        addFriend(l);
                    }
                    if (friendsListAction == 2 && friendsCount > 0) {
                        long l1 = TextClass.longForName(promptInput);
                        delFriend(l1);
                    }
                    if (friendsListAction == 3) {
                        tabCount = 0;
                        if (!promptInput.isEmpty()) {
                            stream.createFrame(126);
                            stream.writeByte(0);
                            int k = stream.position;
                            stream.writeQWord(aLong953);
                            TextInput.method526(promptInput, stream);
                            stream.writeBytes(stream.position - k);
                            promptInput = TextInput.processText(promptInput);
                            // promptInput = Censor.doCensor(promptInput);
                            pushMessage(promptInput,
                                    6,
                                    TextClass.fixName(TextClass.nameForLong(aLong953)));
                            if (privateChatMode == 2) {
                                privateChatMode = 1;
                                stream.createFrame(95);
                                stream.writeByte(publicChatMode);
                                stream.writeByte(privateChatMode);
                                stream.writeByte(tradeMode);
                            }
                        }
                    }
                    if (friendsListAction == 4 && ignoreCount < 100) {
                        long l2 = TextClass.longForName(promptInput);
                        addIgnore(l2);
                    }
                    if (friendsListAction == 5 && ignoreCount > 0) {
                        long l3 = TextClass.longForName(promptInput);
                        delIgnore(l3);
                    }
                    if (friendsListAction == 6) {
                        long l3 = TextClass.longForName(promptInput);
                        chatJoin(l3);
                    }
                }
            } else if (inputDialogState == 1) {
                if (j >= 48 && j <= 57 && amountOrNameInput.length() < 10) {
                    amountOrNameInput += (char) j;
                    inputTaken = true;
                }
                if ((!amountOrNameInput.toLowerCase().contains("k") && !amountOrNameInput.toLowerCase().contains(
                        "m")
                        && !amountOrNameInput.toLowerCase().contains("b")) && (j == 107 || j == 109 || j == 98)) {
                    amountOrNameInput += (char) j;
                    inputTaken = true;
                }
                if (j == 8 && amountOrNameInput.length() > 0) {
                    amountOrNameInput = amountOrNameInput.substring(0,
                            amountOrNameInput.length() - 1);
                    inputTaken = true;
                }
                if (j == 13 || j == 10) {
                    if (amountOrNameInput.length() > 0) {
                        if (amountOrNameInput.toLowerCase().contains("k")) {
                            amountOrNameInput = amountOrNameInput.replaceAll("k", "000");
                        } else if (amountOrNameInput.toLowerCase().contains("m")) {
                            amountOrNameInput = amountOrNameInput.replaceAll("m", "000000");
                        } else if (amountOrNameInput.toLowerCase().contains("b")) {
                            amountOrNameInput = amountOrNameInput.replaceAll("b", "000000000");
                        }
                        long amount = 0;
                        try {
                            amount = Long.parseLong(amountOrNameInput);
                            if (amount > Integer.MAX_VALUE)
                                amount = Integer.MAX_VALUE;
                            stream.createFrame(208);
                            stream.writeDWord((int) amount);
                            ClientSettings.set("withdraw-x", amount);
                        } catch (NumberFormatException e) {
                        }
                    }
                    inputDialogState = 0;
                    inputTaken = true;
                }
            } else if (inputDialogState == 2) {
                if (j >= 32 && j <= 122 && amountOrNameInput.length() < 60) {
                    amountOrNameInput += (char) j;
                    inputTaken = true;
                }
                if (j == 8 && amountOrNameInput.length() > 0) {
                    amountOrNameInput = amountOrNameInput.substring(0,
                            amountOrNameInput.length() - 1);
                    inputTaken = true;
                }
                if (j == 13 || j == 10) {
                    if (amountOrNameInput.length() > 0) {
                        stream.createFrame(60);
                        stream.writeByte(amountOrNameInput.length() + 1);/// XXX:
                        /// changed
                        /// in
                        /// ruse
                        stream.writeString(amountOrNameInput);
                    }
                    inputDialogState = 0;
                    inputTaken = true;
                }
            } else if (inputDialogState == 3) {
                boolean update = false;

                if (j >= 32 && j <= 122 && amountOrNameInput.length() < 60) {
                    amountOrNameInput += (char) j;
                    inputTaken = true;
                    update = true;
                }
                if (j == 8 && amountOrNameInput.length() > 0) {
                    amountOrNameInput = amountOrNameInput.substring(0,
                            amountOrNameInput.length() - 1);
                    inputTaken = true;
                    update = true;
                }
                if (update) {
                    ItemSearch search = new ItemSearchBuilder().source(ItemSearchSource.NAME_MAPPING)
                            .term(amountOrNameInput).capacity(250).filter(definition -> {
                                if (definition.lentItemID != -1) {
                                    return true;
                                }
                                if (definition.notedTemplateId != -1) {
                                    return true;
                                }
                                for (String end : new String[]{"(broken)", "(b)"}) {
                                    if (definition.name.toLowerCase().endsWith(end)) {
                                        return true;
                                    }
                                }
                                if (definition.name.equalsIgnoreCase("abyssal whip") && definition.id != 4151) {
                                    return true;
                                }
                                if (definition.osrs && !definition.grandexchange) {
                                    return true;
                                }
                                return false;
                            }).build();

                    Set<Integer> items = search.results();

                    // Send or remove the string informing the user of how the interface works =^]
                    if (amountOrNameInput.isEmpty()) {
                        Widget.get(37496).message = InterfaceEnterItemInput.EMPTY_CONTAINER_STRING;
                    } else if (items.isEmpty()) {
                        Widget.get(37496).message = InterfaceEnterItemInput.NO_MATCHES_FOUND;
                    } else {
                        Widget.get(37496).message = "";
                    }

                    Widget scroll = Widget.get(37500);
                    if (amountOrNameInput.isEmpty() || items.size() < 10) { // 3 by 3 columns
                        InterfaceEnterItemInput.sendScrollPosition(scroll, 0);
                    } else {
                        InterfaceEnterItemInput.sendScrollPosition(scroll, items.size());
                    }

                    // RS also has this: http://i.imgur.com/N6RWqBh.png for when too many results
                    // are parsed

                    int index = 0;
                    for (; index < search.getCapacity(); index++) {
                        Widget container = Widget.widgets[37501 + (index * 3) + 2];

                        container.inv[0] = 0;
                        container.stacks[0] = 0;

                        Widget.widgets[37501 + (index * 3) + 1].message = "";
                    }

                    index = 0;
                    for (int id : items) {
                        Widget container = Widget.widgets[37501 + (index * 3) + 2];
                        if (container == null) {
                            continue;
                        }

                        container.inv[0] = 0;
                        container.stacks[0] = 0;

                        ItemDefinition definition = ItemDefinition.forID(id);
                        if (definition == null) {
                            continue;
                        }
                        container.inv[0] = definition.id + 1;
                        container.stacks[0] = 1;
                        Widget.widgets[37501 + (index * 3) + 1].message = definition.name;
                        index++;
                    }
                }
                if (j == 13 || j == 10) {
                    inputDialogState = 0;
                    inputTaken = true;
                }
            } else if (backDialogID == -1) {
                if (j >= 32 && j <= 122 && inputString.length() < 80) {
                    inputString += (char) j;
                    inputTaken = true;
                }
                if (j == 8 && inputString.length() > 0) {
                    inputString = inputString.substring(0, inputString.length() - 1);
                    inputTaken = true;
                }

                if ((j == 13 || j == 10) && inputString.length() > 0) {
                    if (inputString.startsWith("::drag")) {
                        try {
                            int dragThreshold = Integer
                                    .parseInt(inputString.substring("::drag ".length(),
                                            inputString.length()));
                            if (dragThreshold < 5 || dragThreshold > 50) {
                                pushMessage("Your threshold must be between 5 and 50.", 0, "");
                            } else {
                                ClientSettings.set("dragging_threshold", dragThreshold);
                                pushMessage("Dragging threshold set to " + dragThreshold + ".",
                                        0,
                                        "");
                            }
                        } catch (Exception e) {
                            e.printStackTrace();
                            pushMessage("Error reading your threshold setting, try again.", 0, "");
                        }
                    }

                    if (inputString.equals("::fps")) {
                        fpsOn = !fpsOn;
                    }

                    if (inputString.equals("::toggle-debug-client")) {
                        debug = !debug;
                        clientCommandsEnabled = true;
                        pushMessage("Client debug toggled to " + debug + ".", 0, "");
                    }

                    if (clientCommandsEnabled || Signlink.localcache) {
                        if (inputString.startsWith("::reloadobj")) {
                            CustomObjects.spawn();
                        }
                        if (inputString.equals("::strings"))
                            interfaceStrings = !interfaceStrings;
                        if (inputString.equals("::ids"))
                            interfaceIds = !interfaceIds;

                        if (inputString.equals("::buttons"))
                            ClientSettings.flip("display_buttons");
                        if (inputString.equals("::inter")) {
                            reloadInterfaces();
                        }
                      /*  if (inputString.startsWith("dumpmodelcolors")) {
                            try {
                                String[] parts = inputString.split(" ");
                                if (parts.length != 2) {
                                    pushMessage("Usage: ::dumpmodelcolors <modelId>", 0, "");
                                    return;
                                }

                                int modelId = Integer.parseInt(parts[1]);

                                // 🔁 Adjust this to your client's model loading method
                                Model model = Model.getModel(modelId);

                                if (model == null) {
                                    pushMessage("Model not found: " + modelId, 0, "");
                                    return;
                                }

                                // Collect all triangle colors from the model
                                Set<Integer> uniqueColors = new HashSet<>();
                                for (int i = 0; i < model.triangleA.length; i++) {
                                    uniqueColors.add(model.triangleA[i]);
                                    uniqueColors.add(model.triangleB[i]);
                                    uniqueColors.add(model.triangleC[i]);
                                }

                                if (uniqueColors.isEmpty()) {
                                    pushMessage("No triangle colors found in model " + modelId + ".", 0, "");
                                } else {
                                    pushMessage("Original colors in model " + modelId + ":", 0, "");
                                    for (int color : uniqueColors) {
                                        pushMessage("  Color ID: " + color, 0, "");
                                    }
                                }

                            } catch (NumberFormatException e) {
                                pushMessage("Invalid model ID. Use a number.", 0, "");
                            } catch (Exception e) {
                                pushMessage("Error loading model: " + e.getMessage(), 0, "");
                            }
                        }

*/
                        if (inputString.startsWith("::settings")) {
                            String[] split = inputString.split(" ");

                            if (split.length == 1) {
                                debug("Incorrect arguments; ::settings 0 5 where 0 is starting id and 5 is range.");
                            }
                            final int id = Integer.parseInt(split[1]);

                            final int range = split.length == 3 ? Integer.parseInt(split[2]) : 1;

                            debug(String.format("Starting search for settings from %s to %s.",
                                    id,
                                    id + range));
                            for (Widget rsi : Widget.widgets) {
                                if (rsi == null) {
                                    continue;
                                }
                                for (int start = id; start < id + range; start++) {
                                    if (rsi.valueIndexArray != null && rsi.valueIndexArray[0][1] == start) {
                                        debug("Settings exists for=" + start + ", interface=" + rsi.id + ", parent="
                                                + rsi.parentID);
                                    }
                                }
                            }
                            debug("Finished search for settings.");
                        }
                        if (inputString.equals("::dataon"))
                        	clientData = true;
                       
                        if (inputString.equals("::dataoff"))
                            clientData = false;

                        if (inputString.startsWith("::rsi")) {
                            reloadInterfaces();
                        }

                        if (inputString.startsWith("::ri")) {
                            reloadInterfaces();
                        }
                        if (inputString.equals("::noclip")) {
                            for (int k1 = 0; k1 < 4; k1++) {
                                for (int i2 = 1; i2 < 103; i2++) {
                                    for (int k2 = 1; k2 < 103; k2++) {
                                        aClass11Array1230[k1].anIntArrayArray294[i2][k2] = 0;
                                    }
                                }
                            }
                        }
                        if (inputString.startsWith("::npcanim")) {
                            int id = Integer.parseInt(inputString.split(" ")[1]);

                            NpcDefinition def = NpcDefinition.forID(id);

                            if (def == null) {
                                pushMessage("Definition is null.", 0, "");
                            } else {
                                pushMessage(String.format("Definition for %s; stand=%s, walk=%s",
                                        def.id,
                                        def.standAnimation,
                                        def.walkingAnimation), 0, "");
                            }
                        }
                        if (inputString.startsWith("::configs")) {
                            List<Integer> entries = new ArrayList<>();

                            List<String> fileEntries = new ArrayList<>();

                            for (int index = 0; index < Widget.widgets.length; index++) {
                                Widget rsi = Widget.widgets[index];

                                if (rsi != null) {
                                    if (rsi.valueIndexArray != null && rsi.valueIndexArray.length > 0) {
                                        int configButton = rsi.valueIndexArray[0][1];

                                        if (configButton > 0) {
                                            entries.add(configButton);
                                            fileEntries
                                                    .add(String.format("widget=%s, config=%s",
                                                            rsi.id,
                                                            configButton));
                                        }
                                    }
                                }
                            }
                            int id = 0;
                            int offset = 0;
                            String[] data = null;
                            try {
                                data = inputString.split(" ");
                                id = Integer.parseInt(data[1]);
                                offset = Integer.parseInt(data[2]);
                                if (id <= 0 || offset <= 0) {
                                    pushMessage("Identification value and or offset is negative.",
                                            0,
                                            "");
                                } else if (id + offset > 3000) {
                                    pushMessage(
                                            "The total sum of the key and offset are greater than 3000.",
                                            0,
                                            "");
                                } else {
                                    List<Integer> configList = new ArrayList<>(offset);

                                    for (int configId = id; configId < id + offset; configId++) {
                                        if (entries.contains(configId)) {
                                            configList.add(configId);
                                        }
                                    }
                                    pushMessage("There are a total of " + configList.size() + "/" + offset + " "
                                                    + "existing button configs used from " + id + " to " + (id + offset) + ".",
                                            0, "");
                                    configList.forEach(config -> pushMessage("Config exists: " + config,
                                            0,
                                            ""));
                                }
                            } catch (ArrayIndexOutOfBoundsException |
                                     NumberFormatException exception) {

                            }
                            try {
                                Files.write(Paths.get("configs.txt"),
                                        fileEntries,
                                        StandardOpenOption.CREATE,
                                        StandardOpenOption.WRITE);
                            } catch (IOException e) {
                                e.printStackTrace();
                            }
                        }
                        if (inputString.startsWith("::nullrsi")) {
                            int id = 0;
                            int offset = 0;
                            String[] data = null;
                            try {
                                data = inputString.split(" ");
                                id = Integer.parseInt(data[1]);
                                offset = Integer.parseInt(data[2]);
                                if (id <= 0 || offset <= 0) {
                                    pushMessage("Identification value and or offset is negative.",
                                            0,
                                            "");
                                } else if (id + offset > Widget.widgets.length - 1) {
                                    pushMessage(
                                            "The total sum of the key and offset are greater than the size of the cache.",
                                            0,
                                            "");
                                } else {
                                    Collection<Integer> nullList = new ArrayList<>(offset);

                                    Collection<Integer> nonNull = new ArrayList<>(offset);
                                    for (int interfaceId = id; interfaceId < id + offset; interfaceId++) {
                                        Widget rsi = Widget.widgets[interfaceId];
                                        if (rsi == null) {
                                            nullList.add(interfaceId);
                                        } else {
                                            nonNull.add(interfaceId);
                                        }
                                    }
                                    pushMessage(
                                            "There are a total of " + nullList.size() + "/" + offset
                                                    + " null interfaces from " + id + " to " + (id + offset) + ".",
                                            0, "");
                                    if (nonNull.size() <= 25) {
                                        for (int nonNullRSI : nonNull) {
                                            pushMessage("NotNull: " + nonNullRSI + ", Parent: "
                                                    + Widget.widgets[nonNullRSI].parentID, 0, "");
                                        }
                                    } else {
                                        pushMessage(
                                                "NonNull list is greater than 25, cannot output results.",
                                                0,
                                                "");
                                    }
                                }
                            } catch (ArrayIndexOutOfBoundsException |
                                     NumberFormatException exception) {

                            }
                        }
                    }
                    if (inputString.startsWith("/")) {
                        stream.createFrame(5);
                        stream.writeByte(inputString.substring(1).length() + 1);
                        stream.writeString(inputString.substring(1));
                        inputString = "";
                        return;
                    } else if (inputString.startsWith("::")) {
                        stream.createFrame(103);
                        stream.writeByte(inputString.length() - 1);
                        stream.writeString(inputString.substring(2));
                    } else if (inputString.startsWith(";;")) {
                        stream.createFrame(103);
                        stream.writeByte(inputString.length() - 1);
                        stream.writeString(inputString.substring(2));
                    } 
                    else {
                        String s = inputString.toLowerCase();
                        int j2 = 0;
                        if (s.startsWith("yellow:")) {
                            j2 = 0;
                            inputString = inputString.substring(7);
                        } else if (s.startsWith("red:")) {
                            j2 = 1;
                            inputString = inputString.substring(4);
                        } else if (s.startsWith("green:")) {
                            j2 = 2;
                            inputString = inputString.substring(6);
                        } else if (s.startsWith("cyan:")) {
                            j2 = 3;
                            inputString = inputString.substring(5);
                        } else if (s.startsWith("purple:")) {
                            j2 = 4;
                            inputString = inputString.substring(7);
                        } else if (s.startsWith("white:")) {
                            j2 = 5;
                            inputString = inputString.substring(6);
                        } else if (s.startsWith("flash1:")) {
                            j2 = 6;
                            inputString = inputString.substring(7);
                        } else if (s.startsWith("flash2:")) {
                            j2 = 7;
                            inputString = inputString.substring(7);
                        } else if (s.startsWith("flash3:")) {
                            j2 = 8;
                            inputString = inputString.substring(7);
                        } else if (s.startsWith("glow1:")) {
                            j2 = 9;
                            inputString = inputString.substring(6);
                        } else if (s.startsWith("glow2:")) {
                            j2 = 10;
                            inputString = inputString.substring(6);
                        } else if (s.startsWith("glow3:")) {
                            j2 = 11;
                            inputString = inputString.substring(6);
                        }
                        s = inputString.toLowerCase();
                        int i3 = 0;
                        if (s.startsWith("wave:")) {
                            i3 = 1;
                            inputString = inputString.substring(5);
                        } else if (s.startsWith("wave2:")) {
                            i3 = 2;
                            inputString = inputString.substring(6);
                        } else if (s.startsWith("shake:")) {
                            i3 = 3;
                            inputString = inputString.substring(6);
                        } else if (s.startsWith("scroll:")) {
                            i3 = 4;
                            inputString = inputString.substring(7);
                        } else if (s.startsWith("slide:")) {
                            i3 = 5;
                            inputString = inputString.substring(6);
                        }
                        stream.createFrame(4);
                        stream.writeByte(0);
                        int j3 = stream.position;
                        stream.method425(i3);
                        stream.method425(j2);
                        aStream_834.position = 0;
                        TextInput.method526(inputString, aStream_834);
                        stream.method441(0, aStream_834.buffer, aStream_834.position);
                        stream.writeBytes(stream.position - j3);
                        inputString = TextInput.processText(inputString);
                        // inputString = Censor.doCensor(inputString);
                        myPlayer.textSpoken = inputString;
                        myPlayer.anInt1513 = j2;
                        myPlayer.anInt1531 = i3;
                        myPlayer.textCycle = 150;
                        if (myPrivilege > 0) {
                            StringBuilder sb = new StringBuilder();

                            myPlayer.getCrowns()
                                    .forEach(crown -> sb.append(String.format("@cr%s@",
                                            crown.getId() + 1)));
                            pushMessage(myPlayer.textSpoken, 2, sb.toString() + myPlayer.name);
                        } else
                            pushMessage(myPlayer.textSpoken, 2, myPlayer.name);
                        if (publicChatMode == 2) {
                            publicChatMode = 3;
                            stream.createFrame(95);
                            stream.writeByte(publicChatMode);
                            stream.writeByte(privateChatMode);
                            stream.writeByte(tradeMode);
                        }
                    }
                    inputString = "";
                    inputTaken = true;
                }
            }
        } while (true);
    }

    private void sendInputFieldToServer(Widget child) {
        stream.createFrame(110);
        stream.writeByte(child.message.length() + 1 + 4);
        stream.writeString(child.message);
        stream.writeDWord(child.id);
    }

    private void drawFriendsListOrWelcomeScreen(Widget class9) {
        int j = class9.contentType;
        if (j >= 1 && j <= 100 || j >= 701 && j <= 800) {
            if (j == 1 && anInt900 == 0) {
                class9.message = "Loading friend list";
                class9.atActionType = 0;
                return;
            }
            if (j == 1 && anInt900 == 1) {
                class9.message = "Connecting to friendserver";
                class9.atActionType = 0;
                return;
            }
            if (j == 2 && anInt900 != 2) {
                class9.message = "Please wait...";
                class9.atActionType = 0;
                return;
            }
            int k = friendsCount;
            if (anInt900 != 2)
                k = 0;
            if (j > 700)
                j -= 601;
            else
                j--;
            if (j >= k) {
                class9.message = "";
                class9.atActionType = 0;
                return;
            } else {
                class9.message = friendsList[j];
                class9.atActionType = 1;
                return;
            }
        }

        if (j == 3500) {
            class9.modelRotation2 = (int) (double) (loopCycle / 100D * 1024D) & 2047;
        }

        if (j >= 205 && j <= 205 + 25) {
            j -= 205;
            class9.tooltip = "test";
            return;
        }

        if (j >= 101 && j <= 200 || j >= 801 && j <= 900) {
            int l = friendsCount;
            if (anInt900 != 2)
                l = 0;
            if (j > 800)
                j -= 701;
            else
                j -= 101;
            if (j >= l) {
                class9.message = "";
                class9.atActionType = 0;
                return;
            }
            if (friendsNodeIDs[j] == 0)
                class9.message = "@red@Offline";
            else if (friendsNodeIDs[j] == nodeID)
                class9.message = "@gre@Online"/* + (friendsNodeIDs[j] - 9) */;
            else
                class9.message = "@red@Offline"/* + (friendsNodeIDs[j] - 9) */;
            class9.atActionType = 1;
            return;
        }
        if (j == 203) {
            int i1 = friendsCount;
            if (anInt900 != 2)
                i1 = 0;
            class9.scrollMax = i1 * 15 + 20;
            if (class9.scrollMax <= class9.height)
                class9.scrollMax = class9.height + 1;
            return;
        }
        if (j >= 401 && j <= 500) {
            if ((j -= 401) == 0 && anInt900 == 0) {
                class9.message = "Loading ignore list";
                class9.atActionType = 0;
                return;
            }
            if (j == 1 && anInt900 == 0) {
                class9.message = "Please wait...";
                class9.atActionType = 0;
                return;
            }
            int j1 = ignoreCount;
            if (anInt900 == 0)
                j1 = 0;
            if (j >= j1) {
                class9.message = "";
                class9.atActionType = 0;
                return;
            } else {
                class9.message = TextClass.fixName(TextClass.nameForLong(ignoreListAsLongs[j]));
                class9.atActionType = 1;
                return;
            }
        }
        if (j == 503) {
            class9.scrollMax = ignoreCount * 15 + 20;
            if (class9.scrollMax <= class9.height)
                class9.scrollMax = class9.height + 1;
            return;
        }
        if (j == 327) {
            class9.modelRotation1 = 150;
            class9.modelRotation2 = (int) (Math.sin((double) loopCycle / 40D) * 256D) & 0x7ff;
            if (aBoolean1031) {
                for (int k1 = 0; k1 < 7; k1++) {
                    int l1 = anIntArray1065[k1];
                    if (l1 >= 0 && !IdentityKit.cache[l1].bodyModelExists(false))
                        return;
                }

                aBoolean1031 = false;
                Model aclass30_sub2_sub4_sub6s[] = new Model[7];
                int i2 = 0;
                for (int j2 = 0; j2 < 7; j2++) {
                    int k2 = anIntArray1065[j2];
                    if (k2 >= 0)
                        aclass30_sub2_sub4_sub6s[i2++] = IdentityKit.cache[k2].getModel(false);
                }

                Model model = new Model(i2, aclass30_sub2_sub4_sub6s);
                for (int l2 = 0; l2 < 5; l2++)
                    if (anIntArray990[l2] != 0) {
                        model.setColors(VALID_COLORS[l2][0], VALID_COLORS[l2][anIntArray990[l2]]);
                        if (l2 == 1)
                            model.setColors(anIntArray1204[0], anIntArray1204[anIntArray990[l2]]);
                        if (l2 == 4) {
                            model.setColors(Player.skinColor2[0],
                                    Player.skinColor2[anIntArray990[l2]]);
                        }
                    }

                Animation animation = Animation.getAnim(myPlayer, myPlayer.idleAnimation);
                int frame = animation.primaryFrames[0];

                model.skin();

                if (animation.isOSRS) {
                    model.apply_osrs(frame);
                } else if (animation.is474) {
                    model.apply_474(frame);
                } else {
                    model.apply_602(frame);
                }

                model.light(64, 850, -30, -50, -30, true);
                class9.mediaType = 5;
                class9.mediaID = 0;
                Widget.method208(aBoolean994, model);
            }
            return;
        }
        if (j == 328) {
            Widget rsInterface = class9;

            int verticleTilt = 150;
            rsInterface.modelRotation1 = verticleTilt;
            rsInterface.modelZoom = 550;

            if (rsInterface.modelRotation2 >= 0)
                rsInterface.modelRotation2 -= 10;
            if (rsInterface.modelRotation2 < 0)
                rsInterface.modelRotation2 = 2047;

            Model characterDisplay = myPlayer.getAnimatedModel();

            if (characterDisplay != null) {
                for (int l2 = 0; l2 < 5; l2++) {
                    if (anIntArray990[l2] != 0) {
                        characterDisplay.setColors(VALID_COLORS[l2][0],
                                VALID_COLORS[l2][anIntArray990[l2]]);
                        if (l2 == 1)
                            characterDisplay.setColors(anIntArray1204[0],
                                    anIntArray1204[anIntArray990[l2]]);
                        if (l2 == 4) {
                            characterDisplay.setColors(Player.skinColor2[0],
                                    Player.skinColor2[anIntArray990[l2]]);
                        }
                    }
                }
                int staticFrame = myPlayer.idleAnimation;
                characterDisplay.skin();
                characterDisplay.apply_602(Animation.getAnim(myPlayer,
                        staticFrame).primaryFrames[0]);

                rsInterface.mediaType = 5;
                rsInterface.mediaID = 0;
                Widget.method208(aBoolean994, characterDisplay);
                aBoolean1031 = true;
            }
            return;
        }
        if (j == 7_500) {
            Widget rsInterface = class9;
            int verticleTilt = 150;
            int animationSpeed = (int) (Math.sin((double) loopCycle / 100D) * 256D) & 0x7ff;
            rsInterface.modelRotation1 = verticleTilt;
            rsInterface.modelRotation2 = rsInterface.rotateNPC ? animationSpeed : 0;
            if (class9.npcDisplay.definition != null) {
                /*
                 * if (class9.npcAnimation <= 0) { if (class9.npcDisplay.idleAnimationId !=
                 * class9.npcDisplay.npcDefinition.standAnimation) {
                 * class9.npcDisplay.idleAnimationId =
                 * class9.npcDisplay.npcDefinition.standAnimation; } } else { if
                 * (class9.npcDisplay.idleAnimationId != class9.npcAnimation) {
                 * class9.npcDisplay.idleAnimationId = class9.npcAnimation; } }
                 *
                 * method101(class9.npcDisplay);
                 */
                Model model = rsInterface.npcDisplay.getRotatedModel();

                if (model == null) {
                    Widget.method208(aBoolean994, null);
                    return;
                }
                rsInterface.modelZoom = (int) model.anInt1653 * 6; // boundingCylinderRadius
                rsInterface.mediaType = 5;
                rsInterface.mediaID = 0;
                Widget.method208(aBoolean994, model);
            } else {
                Widget.method208(aBoolean994, null);
            }
        }
        if (j == 324) {
            if (aClass30_Sub2_Sub1_Sub1_931 == null) {
                aClass30_Sub2_Sub1_Sub1_931 = class9.disabledSprite;
                aClass30_Sub2_Sub1_Sub1_932 = class9.enabledSprite;
            }
            if (aBoolean1047) {
                class9.disabledSprite = aClass30_Sub2_Sub1_Sub1_932;
                return;
            } else {
                class9.disabledSprite = aClass30_Sub2_Sub1_Sub1_931;
                return;
            }
        }
        if (j == 325) {
            if (aClass30_Sub2_Sub1_Sub1_931 == null) {
                aClass30_Sub2_Sub1_Sub1_931 = class9.disabledSprite;
                aClass30_Sub2_Sub1_Sub1_932 = class9.enabledSprite;
            }
            if (aBoolean1047) {
                class9.disabledSprite = aClass30_Sub2_Sub1_Sub1_931;
                return;
            } else {
                class9.enabledSprite = aClass30_Sub2_Sub1_Sub1_932;
                return;
            }
        }
        if (j == 600) {
            class9.message = reportAbuseInput;
            if (loopCycle % 20 < 10) {
                class9.message += "|";
                return;
            } else {
                class9.message += " ";
                return;
            }
        }
        if (j == 613)
            if (myPrivilege >= 1) {
                if (canMute) {
                    class9.textColor = 0xff0000;
                    class9.message = "Moderator option: Mute player for 48 hours: <ON>";
                } else {
                    class9.textColor = 0xffffff;
                    class9.message = "Moderator option: Mute player for 48 hours: <OFF>";
                }
            } else {
                class9.message = "";
            }
        if (j == 650 || j == 655)
            if (anInt1193 != 0) {
                String s;
                if (daysSinceLastLogin == 0)
                    s = "earlier today";
                else if (daysSinceLastLogin == 1)
                    s = "yesterday";
                else
                    s = daysSinceLastLogin + " days ago";
                class9.message = "You last logged in " + s + " from: " + Signlink.dns;
            } else {
                class9.message = "";
            }
        if (j == 651) {
            if (unreadMessages == 0) {
                class9.message = "0 unread messages";
                class9.textColor = 0xffff00;
            }
            if (unreadMessages == 1) {
                class9.message = "1 unread message";
                class9.textColor = 65280;
            }
            if (unreadMessages > 1) {
                class9.message = unreadMessages + " unread messages";
                class9.textColor = 65280;
            }
        }
        if (j == 652)
            if (daysSinceRecovChange == 201) {
                if (membersInt == 1)
                    class9.message = "@yel@This is a non-members world: @whi@Since you are a member we";
                else
                    class9.message = "";
            } else if (daysSinceRecovChange == 200) {
                class9.message = "You have not yet set any password recovery questions.";
            } else {
                String s1;
                if (daysSinceRecovChange == 0)
                    s1 = "Earlier today";
                else if (daysSinceRecovChange == 1)
                    s1 = "Yesterday";
                else
                    s1 = daysSinceRecovChange + " days ago";
                class9.message = s1 + " you changed your recovery questions";
            }
        if (j == 653)
            if (daysSinceRecovChange == 201) {
                if (membersInt == 1)
                    class9.message = "@whi@recommend you use a members world instead. You may use";
                else
                    class9.message = "";
            } else if (daysSinceRecovChange == 200)
                class9.message = "We strongly recommend you do so now to secure your account.";
            else
                class9.message = "If you do not remember making this change then cancel it immediately";
        if (j == 654) {
            if (daysSinceRecovChange == 201)
                if (membersInt == 1) {
                    class9.message = "@whi@this world but member benefits are unavailable whilst here.";
                    return;
                } else {
                    class9.message = "";
                    return;
                }
            if (daysSinceRecovChange == 200) {
                class9.message = "Do this from the 'account management' area on our front webpage";
                return;
            }
            class9.message = "Do this from the 'account management' area on our front webpage";
        }
    }

    private void processNpcInterfaceDisplayAnimation() {
        Widget[] inters = new Widget[2];
        if (this.openInterfaceID != -1)
            inters[0] = Widget.get(this.openInterfaceID);
        if (this.tabInterfaceIDs[this.tabID] != -1)
            inters[1] = Widget.get(this.tabInterfaceIDs[this.tabID]);

        for (Widget inter : inters) {
            if (inter != null && inter.children != null) {
                for (int i = 0; i < inter.children.length; i++) {
                    Widget class9 = Widget.get(inter.children[i]);
                    if (class9 != null && class9.npcDisplay != null) {
                        if (class9.npcDisplay.definition != null) {
                            if (class9.npcAnimation <= 0) {
                                if (class9.npcDisplay.idleAnimationId != class9.npcDisplay.definition.standAnimation) {
                                    class9.npcDisplay.idleAnimationId = class9.npcDisplay.definition.standAnimation;
                                }
                            } else {
                                if (class9.npcDisplay.idleAnimationId != class9.npcAnimation) {
                                    class9.npcDisplay.idleAnimationId = class9.npcAnimation;
                                }
                            }

                            method101(class9.npcDisplay);
                        }
                    }
                }
            }
        }
    }

    private void drawSplitPrivateChat() {
        if (splitPrivateChat == 0) {
            return;
        }
        TextDrawingArea textDrawingArea = regularText;
        int i = 0;
        if (anInt1104 != 0) {
            i = 1;
        }
        List<Integer> crowns = new ArrayList<>();

        for (int j = 0; j < 100; j++) {
            if (chatMessages[j] != null) {
                int k = chatTypes[j];
                String s = chatNames[j];
                crowns.clear();
                if (s != null) {
                    Matcher matcher = CROWN_PATTERN.matcher(s);

                    while (matcher.find()) {
                        String group = matcher.group();

                        int crownId = Integer.parseInt(group.replace("@", "").replace("cr", ""));

                        s = s.substring(group.length());

                        crowns.add(crownId);
                    }
                }

                if ((k == 3 || k == 7)
                        && (k == 7 || privateChatMode == 0 || privateChatMode == 1 && isFriendOrSelf(
                        s))) {
                    int l = 329 - i * 13;
                    if (frameMode != ScreenMode.FIXED) {
                        l = frameHeight - 170 - i * 13;
                    }
                    int k1 = 4;
                    textDrawingArea.method385(0, "From", l, k1);
                    textDrawingArea.method385(65535, "From", l - 1, k1);
                    k1 += textDrawingArea.getTextWidth("From ");

                    if (crowns.size() > 0) {
                        for (Integer crown : crowns) {
                            modIcons[crown - 1].drawSprite(k1, l - 12);
                            k1 += modIcons[crown - 1].myWidth;
                            if (modIcons[crown - 1].myWidth < 14) {
                                k1 += 1;
                            }
                        }
                    }
                    textDrawingArea.method385(0, s + ": " + chatMessages[j], l, k1);
                    textDrawingArea.method385(65535, s + ": " + chatMessages[j], l - 1, k1);
                    if (++i >= 5) {
                        return;
                    }
                }
                if (k == 5 && privateChatMode < 2) {
                    int i1 = 329 - i * 13;
                    if (frameMode != ScreenMode.FIXED) {
                        i1 = frameHeight - 170 - i * 13;
                    }
                    textDrawingArea.method385(0, chatMessages[j], i1, 4);
                    textDrawingArea.method385(65535, chatMessages[j], i1 - 1, 4);
                    if (++i >= 5) {
                        return;
                    }
                }
                if (k == 6 && privateChatMode < 2) {
                    int j1 = 329 - i * 13;
                    if (frameMode != ScreenMode.FIXED) {
                        j1 = frameHeight - 170 - i * 13;
                    }
                    textDrawingArea.method385(0, "To " + s + ": " + chatMessages[j], j1, 4);
                    textDrawingArea.method385(65535, "To " + s + ": " + chatMessages[j], j1 - 1, 4);
                    if (++i >= 5) {
                        return;
                    }
                }
            }
        }
    }

    public void pushMessage(String s, int i, String s1) {
        if (i == 0 && dialogID != -1) {
            aString844 = s;
            super.clickMode3 = 0;
        }
        if (backDialogID == -1)
            inputTaken = true;
        for (int j = 499; j > 0; j--) {
            chatTypes[j] = chatTypes[j - 1];
            chatNames[j] = chatNames[j - 1];
            chatMessages[j] = chatMessages[j - 1];
            chatRights[j] = chatRights[j - 1];
        }
        chatTypes[0] = i;
        chatNames[0] = s1;
        chatMessages[0] = s;
        chatRights[0] = rights;
    }

    void debug(String message) {
        pushMessage(message, 0, "debug");
    }

    public void setTab(int id) {
        tabID = id;
        tabAreaAltered = true;
    }

    private void resetImageProducers2() {
        if (chatAreaImageProducer != null)
            return;
        super.fullGameScreen = null;
        aRSImageProducer_1107 = null;
        aRSImageProducer_1108 = null;
        aRSImageProducer_1109 = null;
        aRSImageProducer_1110 = null;
        aRSImageProducer_1111 = null;
        aRSImageProducer_1112 = null;
        aRSImageProducer_1113 = null;
        aRSImageProducer_1114 = null;
        aRSImageProducer_1115 = null;
        chatAreaImageProducer = new ImageProducer(519, 165);// chatback
        aRSImageProducer_1164 = new ImageProducer(249, 168);// mapback
        DrawingArea.setAllPixelsToZero();
        tabAreaImageProducer = new ImageProducer(249, 335);// inventory
        titleScreenImageProducer = new ImageProducer(512, 334);// gamescreen
        DrawingArea.setAllPixelsToZero();
        aRSImageProducer_1125 = new ImageProducer(249, 45);
        welcomeScreenRaised = true;
    }

    public void processRightClick() {
        if (activeInterfaceType != 0) {
            return;
        }
        menuActionName[0] = "Cancel";
        menuActionID[0] = 1107;
        menuActionRow = 1;
        dropIndex = -1;
        if (showChatComponents) {
            buildSplitPrivateChatMenu();
        }
        itemHover = -1;
        lastItemHover = -1;
        anInt886 = 0;
        anInt1315 = 0;

        if (frameMode == ScreenMode.FIXED) {
            if (super.mouseX > 4 && super.mouseY > 4 && super.mouseX < 516 && super.mouseY < 338) {
                if (openInterfaceID != -1) {
                    buildInterfaceMenu(4,
                            Widget.get(openInterfaceID),
                            super.mouseX,
                            4,
                            super.mouseY,
                            0);
                } else if (!walkableInterfaces.isEmpty()) {
                    for (int walkableInterfaceId : walkableInterfaces) {
                        int y1 = 4;
                        if (walkableInterfaceId == 28000) {
                            y1 = -15;
                        }
                        buildInterfaceMenu(4,
                                Widget.get(walkableInterfaceId),
                                super.mouseX,
                                y1,
                                super.mouseY,
                                0);
                    }

                    if (!CombatOverlays.isOverlayHover()) {
                        build3dScreenMenu();
                    }

                } else {
                    if (!CombatOverlays.isOverlayHover()) {
                        build3dScreenMenu();
                    }
                }
            } else {
                if (super.mouseX > 4 && super.mouseX <= 512 && super.mouseY > 350 && super.mouseY <= 480) {
                    if (inputDialogState == 3) {
                        buildInterfaceMenu(8,
                                Widget.get(37499),
                                super.mouseX,
                                350,
                                super.mouseY,
                                -8);
                    }
                }
            }
        } else {
            if (!gameframe.isMouseInsideTabArea() && !gameframe.isMouseInsideMinimap()
                    && !gameframe.isMouseInsideChatArea()) {
                int x1 = frameWidth / 2 - 378 - 4;
                int y1 = frameHeight / 2 - 244 - 4;
                int x2 = x1 + 512;
                int y2 = y1 + 334;

                if (super.mouseX >= x1 && super.mouseY >= y1 && super.mouseX <= x2 && super.mouseY <= y2
                        && openInterfaceID != -1) {
                    buildInterfaceMenu(frameWidth / 2 - 378,
                            Widget.get(openInterfaceID),
                            super.mouseX,
                            frameHeight / 2 - 244,
                            super.mouseY,
                            0);
                } else if (!walkableInterfaces.isEmpty()) {
                    for (int walkableInterfaceId : walkableInterfaces) {
                        if (walkableInterfaceId == 28000) {
                            x1 = frameWidth - 750;
                            y1 = 0;
                        }
                        buildInterfaceMenu(x1,
                                Widget.get(walkableInterfaceId),
                                super.mouseX,
                                y1,
                                super.mouseY,
                                0);
                    }

                    if (!CombatOverlays.isOverlayHover()) {
                        build3dScreenMenu();
                    }
                } else {
                    if (!CombatOverlays.isOverlayHover()) {
                        build3dScreenMenu();
                    }
                }
            }
        }

        if (anInt886 != anInt1026)
            anInt1026 = anInt886;
        if (anInt886 != anInt1026) {
            anInt1026 = anInt886;
        }

        if (anInt1315 != anInt1129) {
            anInt1129 = anInt1315;
        }
        anInt886 = 0;
        anInt1315 = 0;

        if (frameMode == ScreenMode.FIXED) {
            if (super.mouseX > 540 && super.mouseY > 205 && super.mouseX < 743 && super.mouseY < 466)
                if (invOverlayInterfaceID != -1)
                    buildInterfaceMenu(553 + gameframe.getTabInterfaceXOffset(),
                            Widget.get(invOverlayInterfaceID),
                            super.mouseX,
                            205,
                            super.mouseY,
                            0);
                else if (tabInterfaceIDs[tabID] != -1)
                    buildInterfaceMenu(553 + gameframe.getTabInterfaceXOffset(),
                            Widget.get(tabInterfaceIDs[tabID]),
                            super.mouseX,
                            205,
                            super.mouseY,
                            0);
        } else {
            /*
             * Build menu for resized tab area
             */
            Point tabInterPoint = gameframe.getTabInterfacePoint();
            if (gameframe.isMouseInsideTabArea()) {
                if (invOverlayInterfaceID != -1)
                    buildInterfaceMenu(tabInterPoint.x,
                            Widget.get(invOverlayInterfaceID),
                            super.mouseX,
                            tabInterPoint.y,
                            super.mouseY,
                            0);
                else if (tabInterfaceIDs[tabID] != -1)
                    buildInterfaceMenu(tabInterPoint.x,
                            Widget.get(tabInterfaceIDs[tabID]),
                            super.mouseX,
                            tabInterPoint.y,
                            super.mouseY,
                            0);
            }
        }

        if (anInt886 != anInt1048) {
            tabAreaAltered = true;
            anInt1048 = anInt886;
        }
        if (anInt1315 != anInt1044) {
            tabAreaAltered = true;
            anInt1044 = anInt1315;
        }

        anInt886 = 0;
        anInt1315 = 0;

        if (frameMode == ScreenMode.FIXED) {
            if (super.mouseX > 17 && super.mouseY > 357 && super.mouseX < 496 && super.mouseY < 453) {
                if (backDialogID != -1) {
                    buildInterfaceMenu(17,
                            Widget.get(backDialogID),
                            super.mouseX,
                            357,
                            super.mouseY,
                            0);
                } else if (super.mouseY < 453 && super.mouseX < 426) {
                    gameframe.buildChatAreaMenu(super.mouseY - 357);
                }
            }
        } else {
            if (gameframe.isMouseInsideChatArea()) {
                if (backDialogID != -1) {
                    buildInterfaceMenu(17,
                            Widget.get(backDialogID),
                            super.mouseX,
                            frameHeight - 146,
                            super.mouseY,
                            0);
                } else if (super.mouseY < frameHeight - 69 && super.mouseX < 426) {
                    gameframe.buildChatAreaMenu(super.mouseY - (frameHeight - 146));
                }
            }
        }

        if (backDialogID != -1 && anInt886 != anInt1039) {
            inputTaken = true;
            anInt1039 = anInt886;
        }
        if (backDialogID != -1 && anInt1315 != anInt1500) {
            inputTaken = true;
            anInt1500 = anInt1315;
        }
        /*
         * if(super.mouseX > 4 && super.mouseY > 480 && super.mouseX < 516 &&
         * super.mouseY < frameHeight) { rightClickChatButtons(); }
         */

        alertSystem.processMouse(super.mouseX, super.mouseY);

        gameframe.buildGameframeMenu();
        gameframe.processChatModeClick();
        boolean flag = false;
        while (!flag) {
            flag = true;
            for (int j = 0; j < menuActionRow - 1; j++) {
                if (menuActionID[j] < 1000 && menuActionID[j + 1] > 1000) {
                    String s = menuActionName[j];
                    menuActionName[j] = menuActionName[j + 1];
                    menuActionName[j + 1] = s;
                    int k = menuActionID[j];
                    menuActionID[j] = menuActionID[j + 1];
                    menuActionID[j + 1] = k;
                    k = menuActionCmd2[j];
                    menuActionCmd2[j] = menuActionCmd2[j + 1];
                    menuActionCmd2[j + 1] = k;
                    k = menuActionCmd3[j];
                    menuActionCmd3[j] = menuActionCmd3[j + 1];
                    menuActionCmd3[j + 1] = k;
                    k = menuActionCmd1[j];
                    menuActionCmd1[j] = menuActionCmd1[j + 1];
                    menuActionCmd1[j + 1] = k;
                    k = menuActionCmd4[j];
                    menuActionCmd4[j] = menuActionCmd4[j + 1];
                    menuActionCmd4[j + 1] = k;
                    flag = false;
                }
            }
        }
    }

    private void login(String s, String s1, String s2, boolean flag) {
        Signlink.errorname = s;
        try {
            if (!flag) {
                loginMessage1 = "Connecting to server...";
                loginMessage2 = "";
                drawLoginScreen(true);
            }
            socketStream = new RSSocket(this, openSocket());
            long l = TextClass.longForName(s);
            int i = (int) (l >> 16 & 31L);
            stream.position = 0;
            stream.writeByte(14);
            stream.writeByte(i);
            socketStream.queueBytes(2, stream.buffer);
            for (int j = 0; j < 8; j++)
                socketStream.read();

            int k = socketStream.read();
            int i1 = k;
            if (k == 0) {
                socketStream.flushInputStream(inStream.buffer, 8);
                inStream.position = 0;
                aLong1215 = inStream.readQWord();
                int ai[] = new int[4];
                ai[0] = (int) (Math.random() * 99999999D);
                ai[1] = (int) (Math.random() * 99999999D);
                ai[2] = (int) (aLong1215 >> 32);
                ai[3] = (int) aLong1215;
                stream.position = 0;
                stream.writeByte(10);
                stream.writeDWord(ai[0]);
                stream.writeDWord(ai[1]);
                stream.writeDWord(ai[2]);
                stream.writeDWord(ai[3]);
                stream.writeDWord(350 >> 2240);
                stream.writeString(s);
                stream.writeString(s1);
                stream.writeString(myAuth);
                stream.writeString(Signlink.uid);
                stream.doKeys();
                aStream_847.position = 0;
                if (flag)
                    aStream_847.writeByte(18);
                else
                    aStream_847.writeByte(16);
                aStream_847.writeByte(stream.position + 36 + 1 + 1 + 2);
                aStream_847.writeByte(255);
                aStream_847.writeWord(Configuration.VERSION);
                aStream_847.writeByte(lowMem ? 1 : 0);
                for (int l1 = 0; l1 < 9; l1++)
                    aStream_847.writeDWord(expectedCRCs[l1]);

                aStream_847.writeBytes(stream.buffer, stream.position, 0);
                stream.encryption = new ISAACRandomGen(ai);
                for (int j2 = 0; j2 < 4; j2++)
                    ai[j2] += 50;

                encryption = new ISAACRandomGen(ai);
                socketStream.queueBytes(aStream_847.position, aStream_847.buffer);
                k = socketStream.read();
            }
            if (k == 1) {
                try {
                    Thread.sleep(2000L);
                } catch (Exception _ex) {
                }
                login(s, s1, s2, flag);
                return;
            }
            if (k == 2) {
                InterfaceSettings.updateConfigs();
                ClientSettings.set("username", TextClass.longForName(myUsername));
                myPrivilege = socketStream.read();
                newPlayer = socketStream.read() == 1;
                screenFade.setStage(-1);
                aLong1220 = 0L;
                anInt1022 = 0;
                super.awtFocus = true;
                aBoolean954 = true;
                loggedIn = true;
                stream.position = 0;
                inStream.position = 0;
                opCode = -1;
                anInt841 = -1;
                anInt842 = -1;
                anInt843 = -1;
                pktSize = 0;
                anInt1009 = 0;
                anInt1104 = 0;
                anInt1011 = 0;
                anInt855 = 0;
                menuActionRow = 0;
                dropIndex = -1;
                menuOpen = false;
                super.idleTime = 0;
                for (int j1 = 0; j1 < 100; j1++)
                    chatMessages[j1] = null;
                itemSelected = 0;
                spellSelected = 0;
                loadingStage = 0;
                anInt1062 = 0;
                setNorth();
                anInt1021 = 0;
                anInt985 = -1;
                destX = 0;
                destY = 0;
                playerCount = 0;
                npcCount = 0;
                for (int i2 = 0; i2 < maxPlayers; i2++) {
                    playerArray[i2] = null;
                    aStreamArray895s[i2] = null;
                }
                for (int k2 = 0; k2 < 16384; k2++)
                    npcArray[k2] = null;
                myPlayer = playerArray[myPlayerIndex] = new Player();
                aClass19_1013.removeAll();
                incompleteAnimables.removeAll();
                for (int l2 = 0; l2 < 4; l2++) {
                    for (int i3 = 0; i3 < 104; i3++) {
                        for (int k3 = 0; k3 < 104; k3++)
                            groundArray[l2][i3][k3] = null;
                    }
                }
                aClass19_1179 = new NodeList();
                anInt900 = 0;
                friendsCount = 0;

                clearOverlayWidgets();
                clearTopLevelWidgets();
                clearChatboxWidgets();
                walkableInterfaces.clear();

                tabID = 3;
                menuOpen = false;
                messagePromptRaised = false;
                aString844 = null;
                anInt1055 = 0;
                anInt1054 = -1;
                aBoolean1047 = true;
                method45();
                for (int j3 = 0; j3 < 5; j3++)
                    anIntArray990[j3] = 0;
                for (int l3 = 0; l3 < 6; l3++) {
                    atPlayerActions[l3] = null;
                    atPlayerArray[l3] = false;
                }
                anInt1175 = 0;
                anInt1134 = 0;
                anInt986 = 0;
                anInt1288 = 0;
                anInt924 = 0;
                anInt1188 = 0;
                anInt1155 = 0;
                anInt1226 = 0;
                coinsInPouch = 0;
                screenOpacity = 250;
                shadowDestination = 250;
                sendFrame36(429, 1);
                lastLogin = System.currentTimeMillis();
                CombatOverlays.lastChange = System.currentTimeMillis() - 2_000;
                resetImageProducers2();
                return;
            }
            if (k == 3) {
                loginMessage1 = "";
                loginMessage2 = "Invalid username or password.";
                return;
            }
            if (k == 4) {
                loginMessage1 = "Your account has been disabled.";
                loginMessage2 = "Please check your message-center for details.";
                return;
            }
            if (k == 5) {
                loginMessage1 = "Your account is already logged in.";
                loginMessage2 = "Try again in 60 secs...";
                return;
            }
            if (k == 6) {
                loginMessage1 = Configuration.SERVER_NAME + " is being updated.";
                loginMessage2 = "Please wait one minute and try again.";
                return;
            }
            if (k == 7) {
                loginMessage1 = "This world is full.";
                loginMessage2 = "Please use a different world.";
                return;
            }
            if (k == 8) {
                loginMessage1 = "Unable to connect.";
                loginMessage2 = "Login server offline.";
                return;
            }
            if (k == 9) {
                loginMessage1 = "Login limit exceeded.";
                loginMessage2 = "Too many connections from your address.";
                return;
            }
            if (k == 10) {
                loginMessage1 = "Unable to connect.";
                loginMessage2 = "Bad session id.";
                return;
            }
            if (k == 11) {
                loginMessage2 = "Login server rejected session.";
                loginMessage2 = "Please try again.";
                return;
            }
            if (k == 12) {
                loginMessage1 = "You need a members account to login to this world.";
                loginMessage2 = "Please subscribe, or use a different world.";
                return;
            }
            if (k == 13) {
                loginMessage1 = "Could not complete login.";
                loginMessage2 = "Please try using a different world.";
                return;
            }
            if (k == 14) {
                loginMessage1 = "The server is being updated.";
                loginMessage2 = "Please wait 1 minute and try again.";
                return;
            }
            if (k == 15) {
                loggedIn = true;
                stream.position = 0;
                inStream.position = 0;
                opCode = -1;
                anInt841 = -1;
                anInt842 = -1;
                anInt843 = -1;
                pktSize = 0;
                anInt1009 = 0;
                anInt1104 = 0;
                menuActionRow = 0;
                dropIndex = -1;
                menuOpen = false;
                aLong824 = System.currentTimeMillis();
                return;
            }
            if (k == 16) {
                loginMessage1 = "Login attempts exceeded.";
                loginMessage2 = "Please wait 1 minute and try again.";
                return;
            }
            if (k == 17) {
                loginMessage1 = "You are standing in a members-only area.";
                loginMessage2 = "To play on this world move to a free area first";
                return;
            }
            if (k == 20) {
                loginMessage1 = "Invalid loginserver requested";
                loginMessage2 = "Please try using a different world.";
                return;
            }
            if (k == 21) {
                for (int k1 = socketStream.read(); k1 >= 0; k1--) {
                    loginMessage1 = "You have only just left another world";
                    loginMessage2 = "Your profile will be transferred in: " + k1 + " seconds";
                    drawLoginScreen(true);
                    try {
                        Thread.sleep(1000L);
                    } catch (Exception _ex) {
                    }
                }
                login(s, s1, s2, flag);
                return;
            }
            if (k == 28) {
                loginMessage1 = "Your password needs to be longer";
                loginMessage2 = "please put a 5 letter word or more.";
                return;
            }
            if (k == 30) {
                loginMessage1 = "Your client is out of date.";
                loginMessage2 = "Please reload the launcher to play.";
                return;
            }
            if (k == 31) {
                loginMessage1 = "Invalid username entered.";
                loginMessage2 = "";
                return;
            }
            if (k == 32) {
                loginMessage1 = "This admin account has not been set up.";
                loginMessage2 = "You must manually create this account to use it.";
                return;
            }
            if (k == 33) {
                loginMessage1 = "Your account could not be loaded.";
                loginMessage2 = "Please contact an administrator.";
                return;
            }
            if (k == 34) {
                loginMessage2 = "";
                canEnterAuth = true;
                loginScreenCursorPos = -1;
                return;
            }
            if (k == 35) {
                loginMessage2 = "Invalid 6-digit code.";
                canEnterAuth = true;
                loginScreenCursorPos = -1;
                return;
            }
            if (k == 36) {
                loginMessage1 = "";
                loginMessage2 = "You have exceeded 24 hours playtime.";
                return;
            }

            if (k == -1) {
                if (i1 == 0) {
                    if (loginFailures < 2) {
                        try {
                            Thread.sleep(2000L);
                        } catch (Exception _ex) {
                        }
                        loginFailures++;
                        login(s, s1, s2, flag);
                        return;
                    } else {
                        loginMessage1 = "No response from loginserver";
                        loginMessage2 = "Please wait 1 minute and try again.";
                        return;
                    }
                } else {
                    loginMessage1 = "No response from server";
                    loginMessage2 = "Please try using a different world.";
                    return;
                }
            } else {
                System.out.println("response:" + k);
                loginMessage1 = "Unexpected server response";
                loginMessage2 = "Please try using a different world.";
                return;
            }
        } catch (IOException _ex) {
            loginMessage1 = "";
        }
        loginMessage2 = "Error connecting to server.";
    }

    private boolean doWalkTo(int movementType, int orientation, int height, int type, int initialY, int width,
                             int surroundings, int finalY, int initialX, boolean flag, int finalX) {
        try {
            byte byte0 = 104;
            byte byte1 = 104;
            for (int l2 = 0; l2 < byte0; l2++) {
                for (int i3 = 0; i3 < byte1; i3++) {
                    anIntArrayArray901[l2][i3] = 0;
                    anIntArrayArray825[l2][i3] = 0x5f5e0ff;
                }
            }
            int j3 = initialX;
            int k3 = initialY;
            anIntArrayArray901[initialX][initialY] = 99;
            anIntArrayArray825[initialX][initialY] = 0;
            int l3 = 0;
            int i4 = 0;
            bigX[l3] = initialX;
            bigY[l3++] = initialY;
            boolean flag1 = false;
            int j4 = bigX.length;
            int ai[][] = aClass11Array1230[plane].anIntArrayArray294;
            while (i4 != l3) {
                j3 = bigX[i4];
                k3 = bigY[i4];
                i4 = (i4 + 1) % j4;
                if (j3 == finalX && k3 == finalY) {
                    flag1 = true;
                    break;
                }
                if (type != 0) {
                    if ((type < 5 || type == 10)
                            && aClass11Array1230[plane].method219(finalX,
                            j3,
                            k3,
                            orientation,
                            type - 1,
                            finalY)) {
                        flag1 = true;
                        break;
                    }
                    if (type < 10
                            && aClass11Array1230[plane].method220(finalX,
                            finalY,
                            k3,
                            type - 1,
                            orientation,
                            j3)) {
                        flag1 = true;
                        break;
                    }
                }
                if (width != 0 && height != 0
                        && aClass11Array1230[plane].method221(finalY,
                        finalX,
                        j3,
                        height,
                        surroundings,
                        width,
                        k3)) {
                    flag1 = true;
                    break;
                }
                int l4 = anIntArrayArray825[j3][k3] + 1;
                if (j3 > 0 && anIntArrayArray901[j3 - 1][k3] == 0 && (ai[j3 - 1][k3] & 0x1280108) == 0) {
                    bigX[l3] = j3 - 1;
                    bigY[l3] = k3;
                    l3 = (l3 + 1) % j4;
                    anIntArrayArray901[j3 - 1][k3] = 2;
                    anIntArrayArray825[j3 - 1][k3] = l4;
                }
                if (j3 < byte0 - 1 && anIntArrayArray901[j3 + 1][k3] == 0 && (ai[j3 + 1][k3] & 0x1280180) == 0) {
                    bigX[l3] = j3 + 1;
                    bigY[l3] = k3;
                    l3 = (l3 + 1) % j4;
                    anIntArrayArray901[j3 + 1][k3] = 8;
                    anIntArrayArray825[j3 + 1][k3] = l4;
                }
                if (k3 > 0 && anIntArrayArray901[j3][k3 - 1] == 0 && (ai[j3][k3 - 1] & 0x1280102) == 0) {
                    bigX[l3] = j3;
                    bigY[l3] = k3 - 1;
                    l3 = (l3 + 1) % j4;
                    anIntArrayArray901[j3][k3 - 1] = 1;
                    anIntArrayArray825[j3][k3 - 1] = l4;
                }
                if (k3 < byte1 - 1 && anIntArrayArray901[j3][k3 + 1] == 0 && (ai[j3][k3 + 1] & 0x1280120) == 0) {
                    bigX[l3] = j3;
                    bigY[l3] = k3 + 1;
                    l3 = (l3 + 1) % j4;
                    anIntArrayArray901[j3][k3 + 1] = 4;
                    anIntArrayArray825[j3][k3 + 1] = l4;
                }
                if (j3 > 0 && k3 > 0 && anIntArrayArray901[j3 - 1][k3 - 1] == 0 && (ai[j3 - 1][k3 - 1] & 0x128010e) == 0
                        && (ai[j3 - 1][k3] & 0x1280108) == 0 && (ai[j3][k3 - 1] & 0x1280102) == 0) {
                    bigX[l3] = j3 - 1;
                    bigY[l3] = k3 - 1;
                    l3 = (l3 + 1) % j4;
                    anIntArrayArray901[j3 - 1][k3 - 1] = 3;
                    anIntArrayArray825[j3 - 1][k3 - 1] = l4;
                }
                if (j3 < byte0 - 1 && k3 > 0 && anIntArrayArray901[j3 + 1][k3 - 1] == 0
                        && (ai[j3 + 1][k3 - 1] & 0x1280183) == 0 && (ai[j3 + 1][k3] & 0x1280180) == 0
                        && (ai[j3][k3 - 1] & 0x1280102) == 0) {
                    bigX[l3] = j3 + 1;
                    bigY[l3] = k3 - 1;
                    l3 = (l3 + 1) % j4;
                    anIntArrayArray901[j3 + 1][k3 - 1] = 9;
                    anIntArrayArray825[j3 + 1][k3 - 1] = l4;
                }
                if (j3 > 0 && k3 < byte1 - 1 && anIntArrayArray901[j3 - 1][k3 + 1] == 0
                        && (ai[j3 - 1][k3 + 1] & 0x1280138) == 0 && (ai[j3 - 1][k3] & 0x1280108) == 0
                        && (ai[j3][k3 + 1] & 0x1280120) == 0) {
                    bigX[l3] = j3 - 1;
                    bigY[l3] = k3 + 1;
                    l3 = (l3 + 1) % j4;
                    anIntArrayArray901[j3 - 1][k3 + 1] = 6;
                    anIntArrayArray825[j3 - 1][k3 + 1] = l4;
                }
                if (j3 < byte0 - 1 && k3 < byte1 - 1 && anIntArrayArray901[j3 + 1][k3 + 1] == 0
                        && (ai[j3 + 1][k3 + 1] & 0x12801e0) == 0 && (ai[j3 + 1][k3] & 0x1280180) == 0
                        && (ai[j3][k3 + 1] & 0x1280120) == 0) {
                    bigX[l3] = j3 + 1;
                    bigY[l3] = k3 + 1;
                    l3 = (l3 + 1) % j4;
                    anIntArrayArray901[j3 + 1][k3 + 1] = 12;
                    anIntArrayArray825[j3 + 1][k3 + 1] = l4;
                }
            }
            anInt1264 = 0;
            if (!flag1) {
                if (flag) {
                    int i5 = 100;
                    for (int k5 = 1; k5 < 2; k5++) {
                        for (int i6 = finalX - k5; i6 <= finalX + k5; i6++) {
                            for (int l6 = finalY - k5; l6 <= finalY + k5; l6++) {
                                if (i6 >= 0 && l6 >= 0 && i6 < 104 && l6 < 104 && anIntArrayArray825[i6][l6] < i5) {
                                    i5 = anIntArrayArray825[i6][l6];
                                    j3 = i6;
                                    k3 = l6;
                                    anInt1264 = 1;
                                    flag1 = true;
                                }
                            }
                        }
                        if (flag1)
                            break;
                    }
                }
                if (!flag1)
                    return false;
            }
            i4 = 0;
            bigX[i4] = j3;
            bigY[i4++] = k3;
            int l5;
            for (int j5 = l5 = anIntArrayArray901[j3][k3]; j3 != initialX
                    || k3 != initialY; j5 = anIntArrayArray901[j3][k3]) {
                if (j5 != l5) {
                    l5 = j5;
                    bigX[i4] = j3;
                    bigY[i4++] = k3;
                }
                if ((j5 & 2) != 0)
                    j3++;
                else if ((j5 & 8) != 0)
                    j3--;
                if ((j5 & 1) != 0)
                    k3++;
                else if ((j5 & 4) != 0)
                    k3--;
            }
            if (i4 > 0) {
                int k4 = i4;
                if (k4 > 25)
                    k4 = 25;
                i4--;
                int k6 = bigX[i4];
                int i7 = bigY[i4];
                anInt1288 += k4;
                if (anInt1288 >= 92) {
                    stream.createFrame(36);
                    stream.writeDWord(0);
                    anInt1288 = 0;
                }
                if (movementType == 0) {
                    stream.createFrame(164);
                    stream.writeByte(k4 + k4 + 3);
                }
                if (movementType == 1) {
                    stream.createFrame(248);
                    stream.writeByte(k4 + k4 + 3 + 14);
                }
                if (movementType == 2) {
                    stream.createFrame(98);
                    stream.writeByte(k4 + k4 + 3);
                }
                stream.method433(k6 + baseX);
                destX = bigX[0];
                destY = bigY[0];
                for (int j7 = 1; j7 < k4; j7++) {
                    i4--;
                    stream.writeByte(bigX[i4] - k6);
                    stream.writeByte(bigY[i4] - i7);
                }
                stream.writeShort(i7 + baseY);
                stream.writeByte(super.keyArray[5] != 1 ? 0 : 1);
                return true;
            }
            return movementType != 1;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    private void method86(Stream stream) {
        for (int j = 0; j < anInt893; j++) {
            int k = anIntArray894[j];
            Npc npc = npcArray[k];

            int l = stream.readUnsignedByte();

            if ((l & 0x40) != 0) {
                l += stream.readUnsignedByte() << 8;
            }
            if ((l & 0x10) != 0) {
                int i1 = stream.readLEUShort();
                if (i1 == 65535)
                    i1 = -1;
                int i2 = stream.readUnsignedByte();
                if (i1 == npc.forcedAnimationId && i1 != -1) {
                    int l2 = Animation.getAnim(npc, i1).replayMode;
                    if (l2 == 1) {
                        npc.forcedAnimFrame = 0;
                        npc.anInt1528 = 0;
                        npc.animationDelay = i2;
                        npc.anInt1530 = 0;
                    }
                    if (l2 == 2)
                        npc.anInt1530 = 0;
                } else if (i1 == -1 || npc.forcedAnimationId == -1 || Animation.getAnim(npc,
                        i1).priority >= Animation
                        .getAnim(npc, npc.forcedAnimationId).priority) {
                    npc.forcedAnimationId = i1;
                    npc.forcedAnimFrame = 0;
                    npc.anInt1528 = 0;
                    npc.animationDelay = i2;
                    npc.anInt1530 = 0;
                    npc.anInt1542 = npc.smallXYIndex;
                }
            }
            if ((l & 8) != 0) {
                int j1 = inStream.readRuseShortA();
                int j2 = stream.nglb();
                int icon = stream.readUnsignedByte();
                npc.updateHitData(j2, j1, loopCycle, icon);
                npc.loopCycleStatus = loopCycle + 300;
                npc.currentHealth = stream.readInt();
                npc.maxHealth = stream.readInt();
            }
            if ((l & 0x80) != 0) {
                npc.graphic = stream.readUShort();
                int k1 = stream.readInt();
                npc.graphicHeight = k1 >> 16;
                npc.graphicDelay = loopCycle + (k1 & 0xffff);
                npc.currentAnimation = 0;
                npc.anInt1522 = 0;
                if (npc.graphicDelay > loopCycle)
                    npc.currentAnimation = -1;
                if (npc.graphic == 65535)
                    npc.graphic = -1;
            }
            if ((l & 0x20) != 0) {
                npc.interactingEntity = stream.readUShort();
                if (npc.interactingEntity == 65535)
                    npc.interactingEntity = -1;
            }
            if ((l & 1) != 0) {
                npc.textSpoken = stream.readString();
                npc.textCycle = 100;
            }
            if ((l & 0x200) != 0) {
                int l1 = inStream.readRuseShortA();
                int k2 = stream.readByteS();
                int icon = stream.readUnsignedByte();
                npc.updateHitData(k2, l1, loopCycle, icon);
                npc.loopCycleStatus = loopCycle + 300;
                npc.currentHealth = stream.readInt();
                npc.maxHealth = stream.readInt();
            }
            if ((l & 2) != 0) {
                npc.definition = NpcDefinition.forID(stream.method436());
                npc.anInt1540 = npc.definition.size;
                npc.anInt1504 = npc.definition.anInt79;
                npc.walkingAnimation = npc.definition.walkingAnimation;
                npc.halfTurnAnimation = npc.definition.halfTurnAnimation;
                npc.quarterClockwiseTurnAnimation = npc.definition.rotateClockwiseAnimation;
                npc.quarterAntiClockwiseTurnAnimation = npc.definition.rotateAnticlockwiseAnimation;
                npc.idleAnimation = npc.definition.standAnimation;
            }
            if ((l & 4) != 0) {
                npc.anInt1538 = stream.readLEUShort();
                npc.anInt1539 = stream.readLEUShort();
            }
            if ((l & 0x100) != 0) {
                npc.idleAnimation = stream.readInt();
                npc.definition.standAnimation = npc.idleAnimation;
            }
        }
    }

    private void buildAtNPCMenu(NpcDefinition entityDef, int i, int j, int k) {
        if (menuActionRow >= 400)
            return;
        if (entityDef.morphisms != null)
            entityDef = entityDef.morph();
        if (entityDef == null)
            return;
        if (!entityDef.containsActions)
            return;
        String s = entityDef.name;
        if (entityDef.combatLevel != 0)
            s = s + combatDiffColor(myPlayer.combatLevel,
                    entityDef.combatLevel) + " (level-" + entityDef.combatLevel
                    + ")";
        if (itemSelected == 1) {
            menuActionName[menuActionRow] = "Use " + selectedItemName + " with @yel@" + s;
            menuActionID[menuActionRow] = 582;
            menuActionCmd1[menuActionRow] = i;
            menuActionCmd2[menuActionRow] = k;
            menuActionCmd3[menuActionRow] = j;
            menuActionRow++;
            return;
        }
        if (spellSelected == 1) {
            if ((spellUsableOn & 2) == 2) {
                menuActionName[menuActionRow] = spellTooltip + " @yel@" + s;
                menuActionID[menuActionRow] = 413;
                menuActionCmd1[menuActionRow] = i;
                menuActionCmd2[menuActionRow] = k;
                menuActionCmd3[menuActionRow] = j;
                menuActionRow++;
            }
        } else {
            if (entityDef.actions != null) {
                for (int l = 4; l >= 0; l--)
                    if (entityDef.actions[l] != null && !entityDef.actions[l].equalsIgnoreCase(
                            "attack")) {
                        menuActionName[menuActionRow] = entityDef.actions[l] + " @yel@" + s;
                        if (l == 0)
                            menuActionID[menuActionRow] = 20;
                        if (l == 1)
                            menuActionID[menuActionRow] = 412;
                        if (l == 2)
                            menuActionID[menuActionRow] = 225;
                        if (l == 3)
                            menuActionID[menuActionRow] = 965;
                        if (l == 4)
                            menuActionID[menuActionRow] = 478;
                        menuActionCmd1[menuActionRow] = i;
                        menuActionCmd2[menuActionRow] = k;
                        menuActionCmd3[menuActionRow] = j;
                        menuActionRow++;
                    }
            }
            if (entityDef.actions != null) {
                for (int i1 = 4; i1 >= 0; i1--)
                    if (entityDef.actions[i1] != null && entityDef.actions[i1].equalsIgnoreCase(
                            "attack")) {
                        char c = '\0';
                        int type = ClientSettings.getInt("attack_option_type");
                        if (type != 2)
                            if (type == 1 || entityDef.combatLevel > myPlayer.combatLevel && type == 0)
                                c = '\u07D0';
                        menuActionName[menuActionRow] = entityDef.actions[i1] + " @yel@" + s;
                        if (i1 == 0)
                            menuActionID[menuActionRow] = 20 + c;
                        if (i1 == 1)
                            menuActionID[menuActionRow] = 412 + c;
                        if (i1 == 2)
                            menuActionID[menuActionRow] = 225 + c;
                        if (i1 == 3)
                            menuActionID[menuActionRow] = 965 + c;
                        if (i1 == 4)
                            menuActionID[menuActionRow] = 478 + c;
                        menuActionCmd1[menuActionRow] = i;
                        menuActionCmd2[menuActionRow] = k;
                        menuActionCmd3[menuActionRow] = j;
                        menuActionRow++;

                    }
            } // BOSSPETS
            if (
            		// TYCOON PETS
            		entityDef.id == 340 ||entityDef.id == 341 ||entityDef.id == 342 ||entityDef.id == 343 ||entityDef.id == 344 ||
            		entityDef.id == 345 ||entityDef.id == 346 ||entityDef.id == 347 ||entityDef.id == 348 ||entityDef.id == 349 ||
            		entityDef.id == 350 ||entityDef.id == 351 ||entityDef.id == 352 ||entityDef.id == 353 ||entityDef.id == 354 ||
            		entityDef.id == 355 ||entityDef.id == 356 ||entityDef.id == 357 ||entityDef.id == 358 ||entityDef.id == 359 ||
            		entityDef.id == 360 ||entityDef.id == 361 ||entityDef.id == 362 ||entityDef.id == 363 ||entityDef.id == 364 ||
            		entityDef.id == 365 ||entityDef.id == 366 ||entityDef.id == 367 ||entityDef.id == 368 ||entityDef.id == 369 ||
            		entityDef.id == 370 ||entityDef.id == 371 ||entityDef.id == 372 ||entityDef.id == 375 ||entityDef.id == 379 ||
            		entityDef.id == 380 ||entityDef.id == 381 ||entityDef.id == 382 ||entityDef.id == 383 ||entityDef.id == 384 ||
            		entityDef.id == 381 ||entityDef.id == 385 ||entityDef.id == 386 ||entityDef.id == 387 ||entityDef.id == 388 ||
            		entityDef.id == 389 ||entityDef.id == 390 ||entityDef.id == 397 ||entityDef.id == 398 ||entityDef.id == 399 ||
            		entityDef.id == 406 ||entityDef.id == 407 ||entityDef.id == 408 ||entityDef.id == 406 ||entityDef.id == 410 ||
            		entityDef.id == 413 ||entityDef.id == 406 ||entityDef.id == 414 ||entityDef.id == 485 ||entityDef.id == 432 ||
            		entityDef.id == 433 ||entityDef.id == 445 ||entityDef.id == 435 ||entityDef.id == 436 ||entityDef.id == 438 ||
            		entityDef.id == 440 ||entityDef.id == 406 ||entityDef.id == 442 ||entityDef.id == 444 ||entityDef.id == 422 ||
            		entityDef.id == 406 ||
            		entityDef.id == 1300 ||entityDef.id == 1301 ||entityDef.id == 1302 ||entityDef.id == 1303 ||entityDef.id == 1303 ||entityDef.id == 1304 ||
            		entityDef.id == 1305 ||entityDef.id == 1306 ||entityDef.id == 1307 ||entityDef.id == 1308 ||entityDef.id == 1309 ||entityDef.id == 1310 ||
            				entityDef.id == 1310 ||entityDef.id == 1311 ||entityDef.id == 1312 ||entityDef.id == 1313 ||entityDef.id == 1313 ||entityDef.id == 1301 ||
                    		entityDef.id == 1315 ||entityDef.id == 1316 ||entityDef.id == 1317 ||entityDef.id == 1318 ||entityDef.id == 1319 ||entityDef.id == 1320 ||  
                    				entityDef.id == 1320 ||entityDef.id == 1321 ||entityDef.id == 1322 ||entityDef.id == 1323 ||entityDef.id == 1323 ||entityDef.id == 1324 ||
                            		entityDef.id == 1325 ||entityDef.id == 1326 ||entityDef.id == 1327 ||entityDef.id == 1328 ||entityDef.id == 1329 ||entityDef.id == 1320 ||
                            				entityDef.id == 1330 ||entityDef.id == 1331 ||entityDef.id == 1332 ||entityDef.id == 1333 ||entityDef.id == 1333 ||entityDef.id == 1334 ||entityDef.id == 1362 ||
                                    		entityDef.id == 1335 ||entityDef.id == 1336 ||entityDef.id == 1337 ||entityDef.id == 1338 ||entityDef.id == 1339 ||entityDef.id == 1340 ||
                    		entityDef.id == 1200 || entityDef.id == 3341 || entityDef.id == 11 || entityDef.id == 1201 || entityDef.id == 1202 || entityDef.id == 1203
                    || entityDef.id == 1788 || entityDef.id == 1789 || entityDef.id == 1790 || entityDef.id == 1791 || entityDef.id == 1792 //PET DRAGOS
                    		|| entityDef.id == 10138
                    		 || entityDef.id == 3030 || entityDef.id == 3031 || entityDef.id == 3032 || entityDef.id == 3034 || entityDef.id == 3035 || entityDef.id == 3036 || entityDef.id == 3037 || entityDef.id == 3038 || entityDef.id == 3039 || entityDef.id == 3040 || entityDef.id == 3047 || entityDef.id == 3048 || entityDef.id == 3050 || entityDef.id == 3051 || entityDef.id == 516|| entityDef.id == 3052 || entityDef.id == 3053 || entityDef.id == 3054 || entityDef.id == 3055 || entityDef.id == 3056 || entityDef.id == 3057 || entityDef.id == 3058 || entityDef.id == 3059 || entityDef.id == 3060 || entityDef.id == 3061 || entityDef.id == 3059 || entityDef.id == 3060 || entityDef.id == 3061 || entityDef.id == 33099 || entityDef.id == 3504 || entityDef.id == 1788 || entityDef.id == 1790 || entityDef.id == 1789 || entityDef.id == 1791 || entityDef.id == 1792
                    || entityDef.id == 1204 || entityDef.id == 1205 || entityDef.id == 1205 || entityDef.id == 1206
                    || entityDef.id == 1207 || entityDef.id == 1208 || entityDef.id == 1209 || entityDef.id == 1210
                    || entityDef.id == 1211 || entityDef.id == 1212 || entityDef.id == 1213 || entityDef.id == 1214
                    || entityDef.id == 1215 || entityDef.id == 1216 || entityDef.id == 1217 || entityDef.id == 1218
                    || entityDef.id == 1219 || entityDef.id == 1220 || entityDef.id == 1221 || entityDef.id == 1222
                    || entityDef.id == 1223 || entityDef.id == 1224
                    		|| entityDef.id == 4371
                    || entityDef.id == 1225 || entityDef.id == 1226 || entityDef.id == 1227
                    		|| entityDef.id == 35883|| entityDef.id == 36640|| entityDef.id == 35536 || entityDef.id == 35907 || entityDef.id == 3341 || entityDef.id == 30497 || entityDef.id == 36616 || entityDef.id == 35557 || entityDef.id == 35907 || entityDef.id == 32127
                    || entityDef.id == 409 
                    || entityDef.id == 51) {

               
                menuActionName[menuActionRow] = "Pick-up @yel@" + s
                        + (clientData ? (", ID: " + entityDef.id + ", IDX: " + i) : "");
                menuActionID[menuActionRow] = 1075;
                menuActionCmd1[menuActionRow] = i;
                menuActionCmd2[menuActionRow] = k;
                menuActionCmd3[menuActionRow] = j;
                menuActionRow += 1;
                
            }
            if (
            		// TYCOON PETS
            		entityDef.id == 525 || entityDef.id == 526) {

               
                menuActionName[menuActionRow] = "Pay-for-lap-dance @yel@" + s
                        + (clientData ? (", ID: " + entityDef.id + ", IDX: " + i) : "");
                menuActionID[menuActionRow] = 1075;
                menuActionCmd1[menuActionRow] = i;
                menuActionCmd2[menuActionRow] = k;
                menuActionCmd3[menuActionRow] = j;
                menuActionRow += 1;
                
            }
        }
        menuActionName[menuActionRow] = "Examine @yel@" + s
                + (clientData ? (", ID: " + entityDef.id + ", IDX: " + i) : "");
        menuActionID[menuActionRow] = 1025;
        menuActionCmd1[menuActionRow] = i;
        menuActionCmd2[menuActionRow] = k;
        menuActionCmd3[menuActionRow] = j;
        menuActionRow++;

    }
    

    private void buildAtPlayerMenu(int i, int j, Player player, int k) {
        if (player == myPlayer)
            return;
        if (menuActionRow >= 400)
            return;
        String s;
        if (player.skill == 0) {
            boolean hasTitle = player.title != null && player.title.length() > 0;
            if (hasTitle) {
                String title = "<col=C96300>" + player.title + "</col>";
                if (player.titleBehindName) {
                    s = title + " " + player.name;
                } else {
                    s = player.name + " " + title;
                }
            } else {
                s = player.name;
            }
            s += combatDiffColor(myPlayer.combatLevel,
                    player.combatLevel) + " (level-" + player.combatLevel + ")";
        } else {
            s = player.name + " (skill-" + player.skill + ")";
        }

        if (itemSelected == 1) {
            menuActionName[menuActionRow] = "Use " + selectedItemName + " with @whi@" + s;
            menuActionID[menuActionRow] = 491;
            menuActionCmd1[menuActionRow] = j;
            menuActionCmd2[menuActionRow] = i;
            menuActionCmd3[menuActionRow] = k;
            menuActionRow++;
        } else if (spellSelected == 1) {
            if ((spellUsableOn & 8) == 8) {
                menuActionName[menuActionRow] = spellTooltip + " @whi@" + s;
                menuActionID[menuActionRow] = 365;
                menuActionCmd1[menuActionRow] = j;
                menuActionCmd2[menuActionRow] = i;
                menuActionCmd3[menuActionRow] = k;
                menuActionRow++;
            }
        } else {
            for (int l = 5; l >= 0; l--)
                if (atPlayerActions[l] != null) {
                    menuActionName[menuActionRow] = atPlayerActions[l] + " @whi@" + s;
                    char c = '\0';
                    if (atPlayerActions[l].equalsIgnoreCase("attack")) {
                        int type = ClientSettings.getInt("attack_option_type");
                        if (type != 2)
                            if (type == 1 || player.combatLevel > myPlayer.combatLevel && type == 0)
                                c = '\u07D0';
                        if (myPlayer.team != 0 && player.team != 0)
                            if (myPlayer.team == player.team)
                                c = '\u07D0';
                            else
                                c = '\0';
                    } else if (atPlayerArray[l])
                        c = '\u07D0';
                    if (l == 0)
                        menuActionID[menuActionRow] = 561 + c;
                    if (l == 1)
                        menuActionID[menuActionRow] = 779 + c;
                    if (l == 2)
                        menuActionID[menuActionRow] = 27 + c;
                    if (l == 3)
                        menuActionID[menuActionRow] = 577 + c;
                    if (l == 4)
                        menuActionID[menuActionRow] = 729 + c;

                    if (l == 5) {
                        menuActionID[menuActionRow] = 8300;
                    }

                    menuActionCmd1[menuActionRow] = j;
                    menuActionCmd2[menuActionRow] = i;
                    menuActionCmd3[menuActionRow] = k;
                    menuActionRow++;
                }

        }
        for (int i1 = 0; i1 < menuActionRow; i1++) {
            if (menuActionID[i1] == 519) {
                menuActionName[i1] = "Walk here @whi@" + s;
                return;
            }
        }
    }

    private void method89(TemporaryObject temporaryObject) {
        int i = 0;
        int j = -1;
        int k = 0;
        int l = 0;
        int objectId = 0;

        if (temporaryObject.anInt1296 == 0) {
            i = worldController.method300(temporaryObject.anInt1295, temporaryObject.anInt1297,
                    temporaryObject.anInt1298);
            objectId = worldController.fetchWallObjectNewUID(temporaryObject.anInt1295,
                    temporaryObject.anInt1297,
                    temporaryObject.anInt1298);
        }

        if (temporaryObject.anInt1296 == 1) {
            i = worldController.method301(temporaryObject.anInt1295, temporaryObject.anInt1297,
                    temporaryObject.anInt1298);
            objectId = worldController.fetchWallDecorationNewUID(temporaryObject.anInt1295,
                    temporaryObject.anInt1297,
                    temporaryObject.anInt1298);
        }

        if (temporaryObject.anInt1296 == 2) {
            i = worldController.method302(temporaryObject.anInt1295, temporaryObject.anInt1297,
                    temporaryObject.anInt1298);
            objectId = worldController.fetchObjectMeshNewUID(temporaryObject.anInt1295,
                    temporaryObject.anInt1297,
                    temporaryObject.anInt1298);
        }

        if (temporaryObject.anInt1296 == 3) {
            i = worldController.method303(temporaryObject.anInt1295, temporaryObject.anInt1297,
                    temporaryObject.anInt1298);
            objectId = worldController.fetchGroundDecorationNewUID(temporaryObject.anInt1295,
                    temporaryObject.anInt1297,
                    temporaryObject.anInt1298);
        }

        if (i != 0) {
            int i1 = worldController.method304(temporaryObject.anInt1295, temporaryObject.anInt1297,
                    temporaryObject.anInt1298, i);
            j = objectId;
            k = i1 & 0x1f;
            l = i1 >> 6;
        }

        temporaryObject.anInt1299 = j;
        temporaryObject.anInt1301 = k;
        temporaryObject.anInt1300 = l;
    }

    public void switchFonts() {
        TextDrawingArea c1 = smallText;
        TextDrawingArea c2 = regularText;
        TextDrawingArea c3 = boldText;
        TextDrawingArea c4 = aTextDrawingArea_1273;

        smallText = smallText_2;
        // regularText = regularText_2;
        // boldText = boldText_2;
        // aTextDrawingArea_1273 = aTextDrawingArea_1273_2;

        if (Widget.widgets != null) {
            for (Widget inter : Widget.widgets) {
                if (inter == null)
                    continue;
                if (inter.textDrawingAreas == c1)
                    inter.textDrawingAreas = smallText_2;
                if (inter.textDrawingAreas == c2)
                    inter.textDrawingAreas = regularText_2;
                if (inter.textDrawingAreas == c3)
                    inter.textDrawingAreas = boldText_2;
                if (inter.textDrawingAreas == c4)
                    inter.textDrawingAreas = aTextDrawingArea_1273_2;
            }
        }

        smallText_2 = c1;
        regularText_2 = c2;
        boldText_2 = c3;
        aTextDrawingArea_1273_2 = c4;
    }

    void startUp() {
        try {

            Downloader.init();

            drawSmoothLoadingText(20, "Starting up");

            if (Signlink.localcache) {
                // did u zip it? yes
                sprites.load(Paths.get("cache/media/sprites.zip"));
            } else {
                sprites.load(Paths.get(Signlink.findcachedir() + "/media/sprites.zip"));
            }

            if (Signlink.cache_dat != null) {
                for (int i = 0; i < 10; i++)
                    decompressors[i] = new Decompressor(Signlink.cache_dat,
                            Signlink.cache_idx[i],
                            i + 1);
            } else {
                throw new IllegalStateException("No signlink cache dat!");
            }

            ClientSettings.setUnsaved("minimap_config");
            ClientSettings.load();
            titleStreamLoader = streamLoaderFromFile(Signlink.findcachedir() + "media/fonts.dat",
                    "title screen",
                    "title",
                    expectedCRCs[1],
                    25);
            background = new AnimatedSprite(Signlink.findcachedir() + "media/bg6.png");
          //  background2 = new AnimatedSprite(Signlink.findcachedir() + "media/2iiH.gif");
            background2 = new AnimatedSprite(Signlink.findcachedir() + "media/cw.gif");
            aBackground_966 = new Background(titleStreamLoader, "titlebox", 0);
            aBackground_967 = new Background(titleStreamLoader, "titlebutton", 0);

            smallText = new TextDrawingArea(false, "p11_full", titleStreamLoader);
            regularText = new TextDrawingArea(false, "p12_full", titleStreamLoader);
            boldText = new TextDrawingArea(false, "b12_full", titleStreamLoader);
            aTextDrawingArea_1273 = new TextDrawingArea(true, "q8_full", titleStreamLoader);

            smallText_2 = new TextDrawingArea(false, "font9", titleStreamLoader);
            regularText_2 = new TextDrawingArea(false, "font7", titleStreamLoader);
            boldText_2 = new TextDrawingArea(false, "font8", titleStreamLoader);
            aTextDrawingArea_1273_2 = new TextDrawingArea(true, "font4", titleStreamLoader);

            newSmallFont = new RSFont(false, "p11_full", titleStreamLoader);
            newRegularFont = new RSFont(false, "p12_full", titleStreamLoader);
            newBoldFont = new RSFont(false, "b12_full", titleStreamLoader);
            newFancyFont = new RSFont(true, "q8_full", titleStreamLoader);

            newSmallFont_2 = new RSFont(false, "font9", titleStreamLoader);
            newRegularFont_2 = new RSFont(false, "font7", titleStreamLoader);
            newBoldFont_2 = new RSFont(false, "font8", titleStreamLoader);
            newFancyFont_2 = new RSFont(true, "font4", titleStreamLoader);

            Object[][] newFontOffsets = {{smallText_2, newSmallFont_2, 0, -2},
                    {aTextDrawingArea_1273_2, newFancyFont_2, 0, 1}, {boldText_2, newBoldFont_2, 0, -4},
                    {regularText_2, newRegularFont_2, 0, -4},};

            for (Object[] newFontOffset : newFontOffsets) {
                TextDrawingArea font1 = (TextDrawingArea) newFontOffset[0];
                for (int i = 0; i < font1.anIntArray1495.length; i++) {
                    font1.anIntArray1495[i] += (int) newFontOffset[3];
                }

                RSFont font2 = (RSFont) newFontOffset[1];
                for (int i = 0; i < font2.characterDrawYOffsets.length; i++) {
                    font2.characterDrawYOffsets[i] += (int) newFontOffset[3];
                }
            }

            CustomObjects.init();
            InterfaceDropTables.load();

            StreamLoader streamLoader = streamLoaderForName(2,
                    "config",
                    "config",
                    expectedCRCs[2],
                    30);
            StreamLoader streamLoader_1 = streamLoaderForName(3,
                    "interface",
                    "interface",
                    expectedCRCs[3],
                    35);
            StreamLoader streamLoader_2 = streamLoaderForName(4,
                    "2d graphics",
                    "media",
                    expectedCRCs[4],
                    40);
            this.mediaStreamLoader = streamLoader_2;
            StreamLoader streamLoader_3 = streamLoaderForName(6,
                    "textures",
                    "textures",
                    expectedCRCs[6],
                    45);
            StreamLoader streamLoader_4 = streamLoaderForName(7,
                    "chat system",
                    "wordenc",
                    expectedCRCs[7],
                    50);
            StreamLoader soundLoader = streamLoaderForName(8, "sound effects", "sounds", expectedCRCs[8], 55);

            byte[] soundData = soundLoader.getDataForName("sounds.dat");
            if (soundData == null) {
                soundData = soundLoader.getDataForName("sounds");
            }

            if (soundData == null) {
                throw new IllegalStateException("Could not find sound data in sound archive.");
            }

            Sounds.unpack(new Stream(soundData));
          //  System.out.println("Sounds unpacked successfully. length=" + soundData.length);

            int loadedSounds = 0;
            for (int i = 0; i < Sounds.anIntArray326.length; i++) {
                if (Sounds.anIntArray326[i] != 0) {
                 //   System.out.println("Loaded sound id: " + i + ", offset=" + Sounds.anIntArray326[i]);
                }
            
            }
            
            System.out.println("Loaded sound entries: " + loadedSounds);
            tileFlags = new byte[4][104][104];
            tileHeights = new int[4][105][105];
            worldController = new WorldController(tileHeights);
            for (int j = 0; j < 4; j++)
                aClass11Array1230[j] = new CollisionMap();

            minimapImage = new Sprite(512, 512);
            StreamLoader streamLoader_6 = streamLoaderForName(5,
                    "update list",
                    "versionlist",
                    expectedCRCs[5],
                    60);
            drawSmoothLoadingText(60, "Connecting to update server");
            onDemandFetcher = new OnDemandFetcher();
            onDemandFetcher.start(streamLoader_6, this);
            Model.method459(onDemandFetcher.getModelCount(), onDemandFetcher);
            drawSmoothLoadingText(80, "Unpacking media");

            multiOverlay = new Sprite(streamLoader_2, "overlay_multiway", 0);
            mapBack = new Sprite(streamLoader_2, "mapback", 0);
            mapBack2 = new Sprite(streamLoader_2, "mapback", 1);
            for (int j3 = 0; j3 <= 14; j3++)
                sideIcons[j3] = new Sprite(streamLoader_2, "sideicons", j3);
            compass = new Sprite(streamLoader_2, "compass", 0);
            try {
                for (int k3 = 0; k3 < 100; k3++)
                    mapScenes[k3] = getSprite("mapscene/317_" + k3);
            } catch (Exception _ex) {
            }
            try {
                for (int l3 = 0; l3 < 100; l3++)
                    mapFunctions[l3] = getSprite("mapfunction/" + (1448 + l3) + "_0");
            } catch (Exception _ex) {
            }
            try {
                for (int i4 = 0; i4 < 20; i4++)
                    hitMarks[i4] = new Sprite(streamLoader_2, "hitmarks", i4);
                hitMarks[20] = getSprite(1081);
            } catch (Exception _ex) {
            }
            try {
                for (int h1 = 0; h1 < 6; h1++)
                    headIconsHint[h1] = new Sprite(streamLoader_2, "headicons_hint", h1);
            } catch (Exception _ex) {
            }
            try {
                for (int j4 = 0; j4 < 18; j4++)
                    headIcons[j4] = new Sprite(streamLoader_2, "headicons_prayer", j4);
                for (int j45 = 0; j45 < 3; j45++)
                    skullIcons[j45] = new Sprite(streamLoader_2, "headicons_pk", j45);
            } catch (Exception _ex) {
            }
            mapFlag = new Sprite(streamLoader_2, "mapmarker", 0);
            mapMarker = new Sprite(streamLoader_2, "mapmarker", 1);
            for (int k4 = 0; k4 < 8; k4++)
                crosses[k4] = new Sprite(streamLoader_2, "cross", k4);
            mapDotItem = new Sprite(streamLoader_2, "mapdots", 0);
            mapDotNPC = new Sprite(streamLoader_2, "mapdots", 1);
            mapDotPlayer = new Sprite(streamLoader_2, "mapdots", 2);
            mapDotFriend = new Sprite(streamLoader_2, "mapdots", 3);
            mapDotTeam = new Sprite(streamLoader_2, "mapdots", 4);
            mapDotClan = new Sprite(streamLoader_2, "mapdots", 5);
            scrollBar1 = new Sprite(streamLoader_2, "scrollbar", 0);
            scrollBar2 = new Sprite(streamLoader_2, "scrollbar", 1);
            for (int l4 = 0; l4 < modIcons.length; l4++) {
                modIcons[l4] = getSprite("m_" + l4);
            }

            Sprite sprite = new Sprite(streamLoader_2, "screenframe", 0);
            leftFrame = new ImageProducer(sprite.myWidth, sprite.myHeight);
            sprite.method346(0, 0);
            sprite = new Sprite(streamLoader_2, "screenframe", 1);
            topFrame = new ImageProducer(sprite.myWidth, sprite.myHeight);
            sprite.method346(0, 0);
            drawSmoothLoadingText(83, "Unpacking textures");
            Texture.method368(streamLoader_3);
            Texture.method372(0.80000000000000004D);
            Texture.method367(20);
            drawSmoothLoadingText(86, "Unpacking config");

       //   repackCacheIndex(1); // MODELS
            // repackCacheIndex(2); // ANIMATIONS
            // repackCacheIndex(3); // MUSIC
            // repackCacheIndex(4); // MAP
            // repackCacheIndex(5); // 474 MODEL
            // repackCacheIndex(6); // 474 ANIM
            // repackCacheIndex(7); // OSRS ANIM
             //repackCacheIndex(8); // OSRS MODEL
            //	repackCacheIndex(9); // OSRS MAP

            preloadModels("/raw/mapobjects/", 0);

            //	preloadModels("/raw/mapobjects2/", 1);
            //	preloadModels("/raw/mapobjects-osrs/", 2);
            preloadAnims();
            preloadMaps();
            HighlightItems.put(4151, 0xFFFF33);   // whip → yellow
            HighlightItems.put(6570, 0xFFEF6C00); // fire cape → orange
            HighlightItems.put(11283, 0xFFFF1744);// dfs → red
            HighlightItems.put(1323, 0xFF00E5FF); // iron scim → cyan
            Animation.unpackConfig(streamLoader);
            ObjectDefinition.unpackConfig(streamLoader);
            Floors.OSRSFloor.unpackConfig();
            Floor.unpackConfig(streamLoader);
            Floors.OverLayFlo317.unpackConfig(streamLoader);
            ItemDefinition.unpackConfig(streamLoader);
            NpcDefinition.unpackConfig(streamLoader);
            IdentityKit.unpackConfig(streamLoader);
            Graphic.unpackConfig(streamLoader);
            Varp.unpackConfig(streamLoader);
            VarBit.unpackConfig(streamLoader);
            
            ItemDefinition.isMembers = membersServer;
            drawSmoothLoadingText(95, "Unpacking interfaces");
            TextDrawingArea aclass30_sub2_sub1_sub4s[] = {smallText, regularText, boldText, aTextDrawingArea_1273};
            Widget.unpack(streamLoader_1, aclass30_sub2_sub1_sub4s, streamLoader_2);
            Interface.loadInterfaces(aclass30_sub2_sub1_sub4s);
            WidgetInitializer.init();
            drawSmoothLoadingText(100, "Preparing game engine");
            configureMinimap(1);
            setBounds();
            RenderableObject.clientInstance = this;
            ObjectDefinition.clientInstance = this;
            NpcDefinition.clientInstance = this;
            RSFont.unpackChatImages();
            ItemDescription.init();
            HighlightItems.put(4151, 0xFFFF33);   // whip → yellow
            HighlightItems.put(6570, 0xFFEF6C00); // fire cape → orange
            HighlightItems.put(11283, 0xFFFF1744);// dfs → red
            HighlightItems.put(1323, 0xFF00E5FF); // iron scim → cyan
            // EntityDef.searchListFor();
            System.gc();
        } catch (Exception exception) {
            exception.printStackTrace();
            loadingError = true;
        }
    }

    public void dumpCacheIndex(int cacheIndex, int length) {
        System.out.println("Unpacking index" + cacheIndex);
        try {
            for (int i = 0; i < length; i++) {
                try {
                    byte[] indexByteArray = decompressors[cacheIndex].decompress(i);
                    if (indexByteArray == null || indexByteArray.length == 0) {
                        continue;
                    }

                    File file = new File("./cache/index" + cacheIndex + "/" + i + ".gz");
                    FileOutputStream fos = new FileOutputStream(file);
                    fos.write(indexByteArray);
                    fos.close();
                } catch (IOException io) {
                    throw new IOException(
                            "Error writing to folder. Ensure you have this directory created: '"
                                    + Signlink.findcachedir() + "dump" + cacheIndex + "'");
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void method91(Stream stream, int i) {
        while (stream.bitPosition + 10 < i * 8) {
            int j = stream.readBits(11);
            if (j == 2047)
                break;
            if (playerArray[j] == null) {
                playerArray[j] = new Player();
                if (aStreamArray895s[j] != null)
                    playerArray[j].updatePlayer(aStreamArray895s[j]);
            }
            playerIndices[playerCount++] = j;
            Player player = playerArray[j];
            player.anInt1537 = loopCycle;
            int k = stream.readBits(1);
            if (k == 1)
                anIntArray894[anInt893++] = j;
            int l = stream.readBits(1);
            int i1 = stream.readBits(5);
            if (i1 > 15)
                i1 -= 32;
            int j1 = stream.readBits(5);
            if (j1 > 15)
                j1 -= 32;
            player.setPos(myPlayer.smallX[0] + j1, myPlayer.smallY[0] + i1, l == 1);
        }
        stream.finishBitAccess();
    }

    public String indexLocation(int cacheIndex, int index) {
        return Signlink.findcachedir() + "index" + cacheIndex + "/" + (index != -1 ? index + ".gz" : "");
    }

    public void repackCacheIndex(int cacheIndex) {
        System.out.println("Started repacking index " + cacheIndex + ".");
        File root = new File(indexLocation(cacheIndex, -1));
        File[] files = root.listFiles();
        int indexLength = files.length;
        try {
            for (int index = 0; index < indexLength; index++) {
                int fileIndex = Integer.parseInt(getFileNameWithoutExtension(files[index].toString()));
                byte[] data = fileToByteArray(cacheIndex, fileIndex);
                if (data != null && data.length > 0) {
                    decompressors[cacheIndex].method234(data.length, data, fileIndex);
                    System.out.println("Repacked " + fileIndex + ".");
                } else {
                    System.out.println("Unable to locate index " + fileIndex + ".");
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
            System.out.println("Error packing cache index " + cacheIndex + ".");
        }
        System.out.println("Finished repacking " + cacheIndex + ".");
    }

    public byte[] fileToByteArray(int cacheIndex, int index) {
        try {
            if (indexLocation(cacheIndex, index).length() <= 0 || indexLocation(cacheIndex,
                    index) == null) {
                return null;
            }
            File file = new File(indexLocation(cacheIndex, index));
            byte[] fileData = new byte[(int) file.length()];
            FileInputStream fis = new FileInputStream(file);
            fis.read(fileData);
            fis.close();
            return fileData;
        } catch (Exception e) {
            return null;
        }
    }

    public boolean inCircle(int circleX, int circleY, int clickX, int clickY, int radius) {
        return java.lang.Math.pow((circleX + radius - clickX), 2)
                + java.lang.Math.pow((circleY + radius - clickY), 2) < java.lang.Math.pow(radius,
                2);
    }

    private void processMainScreenClick() {
        if (anInt1021 != 0)
            return;
        if (!this.menuOpen && menuActionRow == 1 && super.clickMode3 == 1) {
            Point minimapPoint = gameframe.getMinimapPoint();
            int i = super.saveClickX - 25 - 550;
            int j = super.saveClickY - 5 - 4;
            if (frameMode != ScreenMode.FIXED) {
                i = super.saveClickX - 59 - (frameWidth - gameframe.getFixedMapArea().myWidth + 26) - minimapPoint.x;
                j -= minimapPoint.y;
            } else {
                i -= minimapPoint.x;
                j -= minimapPoint.y;
            }

            if (i >= 0 && j >= 0 && i < 146 && j < 151) {
                i -= 73;
                j -= 75;
                int k = minimapInt1 + minimapInt2 & 0x7ff;
                int i1 = Texture.anIntArray1470[k];
                int j1 = Texture.anIntArray1471[k];
                i1 = i1 * (minimapInt3 + 256) >> 8;
                j1 = j1 * (minimapInt3 + 256) >> 8;
                int k1 = j * i1 + i * j1 >> 11;
                int l1 = j * j1 - i * i1 >> 11;
                int i2 = myPlayer.x + k1 >> 7;
                int j2 = myPlayer.y - l1 >> 7;
                if ((clientCommandsEnabled || Signlink.localcache) && isPressed(KeyEvent.VK_SHIFT)) {
                    inputString = String.format("::tele %d %d %d", baseX + i2, baseY + j2, plane);
                    sendPacket(103);
                } else {
                    boolean flag1 = doWalkTo(1,
                            0,
                            0,
                            0,
                            myPlayer.smallY[0],
                            0,
                            0,
                            j2,
                            myPlayer.smallX[0],
                            true,
                            i2);
                    if (flag1) {
                        stream.writeByte(i);
                        stream.writeByte(j);
                        stream.writeWord(minimapInt1);
                        stream.writeByte(57);
                        stream.writeByte(minimapInt2);
                        stream.writeByte(minimapInt3);
                        stream.writeByte(89);
                        stream.writeWord(myPlayer.x);
                        stream.writeWord(myPlayer.y);
                        stream.writeByte(anInt1264);
                        stream.writeByte(63);
                    }
                }
            }
        }
    }

    private String interfaceIntToString(long j) {
        if (j < Long.MAX_VALUE) {
            return TextClass.putCommasInNumber(j);
        } else {
            return "*";
        }
    }

    private void showErrorScreen() {
        Graphics g = getGameComponent().getGraphics();
        g.setColor(Color.black);
        g.fillRect(0, 0, 765, 503);
        method4(1);
        if (loadingError) {
            Runtime.getRuntime().addShutdownHook(new Thread() {
                @Override
                public void run() {
                    Path path = Paths.get(System.getProperty("user.home"),
                            ".Disergent",
                            "data",
                            "gamepack.jar");
                    Path env = Paths.get(System.getProperty("java.home"), "bin", "java");
                    ProcessBuilder builder = new ProcessBuilder(env.toString(),
                            "-jar",
                            "-Xms512m",
                            "-Xmx1g",
                            path.toString(),
                            "-launcher",
                            "--force-update");
                    try {
                        builder.start();
                    } catch (IOException ignored) {
                        // We can't recover from this nor can we notify the user
                        // that this failed...
                    }
                }
            });

            long time = System.currentTimeMillis();

            while (true) {
                long seconds = 10 - ((System.currentTimeMillis() - time) / 1_000);

                aBoolean831 = false;

                g.setColor(Color.black);
                g.fillRect(0, 0, 765, 503);

                g.setFont(new Font("Helvetica", 1, 16));
                g.setColor(Color.yellow);
                int k = 35;

                g.drawString("A fatal error has occurred.", 30, k);
                k += 50;
                g.setColor(Color.white);

                g.drawString("The client will automatically try to resolve it.", 30, k);
                k += 50;
                g.drawString("Please do not close the client window.", 30, k);
                k += 50;
                g.drawString("The client will automatically restart when the error is resolved.",
                        30,
                        k);
                k += 50;
                g.drawString("Restarting in " + seconds + "...", 30, k);
                k += 50;

                if (seconds == 0) {
                    System.exit(0);
                }

                try {
                    Thread.sleep(50);
                } catch (Exception e) {
                }
            }

        }
        if (genericLoadingError) {
            aBoolean831 = false;
            g.setFont(new Font("Helvetica", 1, 20));
            g.setColor(Color.white);
            g.drawString("Error - unable to load game!", 50, 50);
            g.drawString("To play " + Configuration.SERVER_NAME + " make sure you play from",
                    50,
                    100);
            g.drawString("http://www.UrlHere.com", 50, 150);
        }
        if (rsAlreadyLoaded) {
            aBoolean831 = false;
            g.setColor(Color.yellow);
            int l = 35;
            g.drawString("Error a copy of " + Configuration.SERVER_NAME + " already appears to be loaded",
                    30,
                    l);
            l += 50;
            g.setColor(Color.white);
            g.drawString("To fix this try the following (in order):", 30, l);
            l += 50;
            g.setColor(Color.white);
            g.setFont(new Font("Helvetica", 1, 12));
            g.drawString("1: Try closing ALL open web-browser windows, and reloading", 30, l);
            l += 30;
            g.drawString("2: Try rebooting your computer, and reloading", 30, l);
            l += 30;
        }
    }

    public URL getCodeBase() {
        try {
            return new URL(world.getAddress() + ":" + (80 + portOff));
        } catch (Exception _ex) {
        }
        return null;
    }

    private void method95() {
        for (int j = 0; j < npcCount; j++) {
            int k = npcIndices[j];
            Npc npc = npcArray[k];
            if (npc != null)
                method96(npc);
        }
    }

    private void method96(Entity entity) {
        if (entity.x < 128 || entity.y < 128 || entity.x >= 13184 || entity.y >= 13184) {
            entity.forcedAnimationId = -1;
            entity.graphic = -1;
            entity.firstForcedCycle = 0;
            entity.secondForcedCycle = 0;
            entity.x = entity.smallX[0] * 128 + entity.anInt1540 * 64;
            entity.y = entity.smallY[0] * 128 + entity.anInt1540 * 64;
            entity.method446();
        }
        if (entity == myPlayer && (entity.x < 1536 || entity.y < 1536 || entity.x >= 11776 || entity.y >= 11776)) {
            entity.forcedAnimationId = -1;
            entity.graphic = -1;
            entity.firstForcedCycle = 0;
            entity.secondForcedCycle = 0;
            entity.x = entity.smallX[0] * 128 + entity.anInt1540 * 64;
            entity.y = entity.smallY[0] * 128 + entity.anInt1540 * 64;
            entity.method446();
        }
        if (entity.firstForcedCycle > loopCycle)
            method97(entity);
        else if (entity.secondForcedCycle >= loopCycle)
            method98(entity);
        else
            method99(entity);
        method100(entity);
        method101(entity);
    }

    private void method97(Entity entity) {
        int i = entity.firstForcedCycle - loopCycle;
        int j = entity.firstForcedX * 128 + entity.anInt1540 * 64;
        int k = entity.firstForcedY * 128 + entity.anInt1540 * 64;
        entity.x += (j - entity.x) / i;
        entity.y += (k - entity.y) / i;
        entity.anInt1503 = 0;
        if (entity.forcedFace == 0)
            entity.turnDirection = 1024;
        if (entity.forcedFace == 1)
            entity.turnDirection = 1536;
        if (entity.forcedFace == 2)
            entity.turnDirection = 0;
        if (entity.forcedFace == 3)
            entity.turnDirection = 512;

        entity.forcedAnimationId = -1;
        entity.idleAnimationId = entity.walkingAnimation;
    }

    private void method98(Entity entity) {
        if (entity.secondForcedCycle == loopCycle || entity.forcedAnimationId == -1 || entity.animationDelay != 0
                || entity.anInt1528 + 1 > Animation.getAnim(entity, entity.forcedAnimationId)
                .getDelay(entity.forcedAnimFrame)) {
            int i = entity.secondForcedCycle - entity.firstForcedCycle;
            int j = loopCycle - entity.firstForcedCycle;
            int k = entity.firstForcedX * 128 + entity.anInt1540 * 64;
            int l = entity.firstForcedY * 128 + entity.anInt1540 * 64;
            int i1 = entity.secondForcedX * 128 + entity.anInt1540 * 64;
            int j1 = entity.secondForcedY * 128 + entity.anInt1540 * 64;
            entity.x = (k * (i - j) + i1 * j) / i;
            entity.y = (l * (i - j) + j1 * j) / i;
        }
        entity.anInt1503 = 0;
        if (entity.forcedFace == 0)
            entity.turnDirection = 1024;
        if (entity.forcedFace == 1)
            entity.turnDirection = 1536;
        if (entity.forcedFace == 2)
            entity.turnDirection = 0;
        if (entity.forcedFace == 3)
            entity.turnDirection = 512;
        entity.anInt1552 = entity.turnDirection;

        entity.forcedAnimationId = -1;
        entity.idleAnimationId = entity.walkingAnimation;
    }

    private void method99(Entity entity) {
        entity.idleAnimationId = entity.idleAnimation;
        if (entity.smallXYIndex == 0) {
            entity.anInt1503 = 0;
            return;
        }
        if (entity.forcedAnimationId != -1 && entity.animationDelay == 0) {
            Animation animation = Animation.getAnim(entity, entity.forcedAnimationId);
            if (entity.anInt1542 > 0 && animation.animatingPrecedence == 0) {
                entity.anInt1503++;
                return;
            }
            if (entity.anInt1542 <= 0 && animation.anInt364 == 0) {
                entity.anInt1503++;
                return;
            }
        }
        int i = entity.x;
        int j = entity.y;
        int k = entity.smallX[entity.smallXYIndex - 1] * 128 + entity.anInt1540 * 64;
        int l = entity.smallY[entity.smallXYIndex - 1] * 128 + entity.anInt1540 * 64;
        if (k - i > 256 || k - i < -256 || l - j > 256 || l - j < -256) {
            entity.x = k;
            entity.y = l;
            return;
        }
        if (i < k) {
            if (j < l)
                entity.turnDirection = 1280;
            else if (j > l)
                entity.turnDirection = 1792;
            else
                entity.turnDirection = 1536;
        } else if (i > k) {
            if (j < l)
                entity.turnDirection = 768;
            else if (j > l)
                entity.turnDirection = 256;
            else
                entity.turnDirection = 512;
        } else if (j < l)
            entity.turnDirection = 1024;
        else
            entity.turnDirection = 0;
        int i1 = entity.turnDirection - entity.anInt1552 & 0x7ff;
        if (i1 > 1024)
            i1 -= 2048;
        int j1 = entity.halfTurnAnimation;
        if (i1 >= -256 && i1 <= 256)
            j1 = entity.walkingAnimation;
        else if (i1 >= 256 && i1 < 768)
            j1 = entity.quarterAntiClockwiseTurnAnimation;
        else if (i1 >= -768 && i1 <= -256)
            j1 = entity.quarterClockwiseTurnAnimation;
        if (j1 == -1 || j1 == 65535)
            j1 = entity.walkingAnimation;
        entity.idleAnimationId = j1;
        int k1 = 4;
        if (entity.anInt1552 != entity.turnDirection && entity.interactingEntity == -1 && entity.anInt1504 != 0)
            k1 = 2;
        if (entity.smallXYIndex > 2)
            k1 = 6;
        if (entity.smallXYIndex > 3)
            k1 = 8;
        if (entity.anInt1503 > 0 && entity.smallXYIndex > 1) {
            k1 = 8;
            entity.anInt1503--;
        }
        if (entity.aBooleanArray1553[entity.smallXYIndex - 1])
            k1 <<= 1;
        if (k1 >= 8 && entity.idleAnimationId == entity.walkingAnimation && entity.runAnimation != -1)
            entity.idleAnimationId = entity.runAnimation;
        if (i < k) {
            entity.x += k1;
            if (entity.x > k)
                entity.x = k;
        } else if (i > k) {
            entity.x -= k1;
            if (entity.x < k)
                entity.x = k;
        }
        if (j < l) {
            entity.y += k1;
            if (entity.y > l)
                entity.y = l;
        } else if (j > l) {
            entity.y -= k1;
            if (entity.y < l)
                entity.y = l;
        }
        if (entity.x == k && entity.y == l) {
            entity.smallXYIndex--;
            if (entity.anInt1542 > 0)
                entity.anInt1542--;
        }
    }

    private void method100(Entity entity) {
        if (entity.anInt1504 == 0)
            return;
        if (entity.interactingEntity != -1 && entity.interactingEntity < 32768) {
            Npc npc = npcArray[entity.interactingEntity];
            if (npc != null) {
                int i1 = entity.x - npc.x;
                int k1 = entity.y - npc.y;
                if (i1 != 0 || k1 != 0)
                    entity.turnDirection = (int) (Math.atan2(i1, k1) * 325.94900000000001D) & 0x7ff;
            }
        }
        if (entity.interactingEntity >= 32768) {
            int j = entity.interactingEntity - 32768;
            if (j == unknownInt10)
                j = myPlayerIndex;
            Player player = playerArray[j];
            if (player != null) {
                int l1 = entity.x - player.x;
                int i2 = entity.y - player.y;
                if (l1 != 0 || i2 != 0)
                    entity.turnDirection = (int) (Math.atan2(l1, i2) * 325.94900000000001D) & 0x7ff;
            }
        }
        if ((entity.anInt1538 != 0 || entity.anInt1539 != 0) && (entity.smallXYIndex == 0 || entity.anInt1503 > 0)) {
            int k = entity.x - (entity.anInt1538 - baseX - baseX) * 64;
            int j1 = entity.y - (entity.anInt1539 - baseY - baseY) * 64;
            if (k != 0 || j1 != 0)
                entity.turnDirection = (int) (Math.atan2(k, j1) * 325.94900000000001D) & 0x7ff;
            entity.anInt1538 = 0;
            entity.anInt1539 = 0;
        }
        int l = entity.turnDirection - entity.anInt1552 & 0x7ff;
        if (l != 0) {
            if (l < entity.anInt1504 || l > 2048 - entity.anInt1504)
                entity.anInt1552 = entity.turnDirection;
            else if (l > 1024)
                entity.anInt1552 -= entity.anInt1504;
            else
                entity.anInt1552 += entity.anInt1504;
            entity.anInt1552 &= 0x7ff;
            if (entity.idleAnimationId == entity.idleAnimation && entity.anInt1552 != entity.turnDirection) {
                if (entity.turnAnimation != -1) {
                    entity.idleAnimationId = entity.turnAnimation;
                    return;
                }
                entity.idleAnimationId = entity.walkingAnimation;
            }
        }
    }

    public void method101(Entity entity) {
        entity.aBoolean1541 = false;
        if (entity.idleAnimationId != -1) {
            Animation animation = Animation.getAnim(entity, entity.idleAnimationId);
            entity.anInt1519++;
            if (entity.anInt1518 < animation.frameCount && entity.anInt1519 > animation.getDelay(
                    entity.anInt1518)) {
                entity.anInt1519 = 1;
                entity.anInt1518++;
                entity.nextIdleAnimationFrame++;// Tweening code added
            }
            // XXX: Tweening code
            entity.nextIdleAnimationFrame = entity.anInt1518 + 1;
            if (entity.nextIdleAnimationFrame >= animation.frameCount) {
                if (entity.nextIdleAnimationFrame >= animation.frameCount)
                    entity.nextIdleAnimationFrame = 0;
            }
            // End tweening code
            if (entity.anInt1518 >= animation.frameCount) {
                entity.anInt1519 = 1;
                entity.anInt1518 = 0;
            }
        }
        if (entity.graphic != -1 && loopCycle >= entity.graphicDelay) {
            if (entity.currentAnimation < 0)
                entity.currentAnimation = 0;
            Graphic gfx = Graphic.lookup(entity, entity.graphic);
            Animation animation = gfx.animation;
            if (animation != null) {
                for (entity.anInt1522++; entity.currentAnimation < animation.frameCount
                        && entity.anInt1522 > animation.getDelay(entity.currentAnimation); entity.currentAnimation++) {
                    entity.anInt1522 -= animation.getDelay(entity.currentAnimation);
                }
                if (entity.currentAnimation >= animation.frameCount
                        && (entity.currentAnimation < 0 || entity.currentAnimation >= animation.frameCount))
                    entity.graphic = -1;
            }
        }
        if (entity.forcedAnimationId != -1 && entity.animationDelay <= 1) {
            Animation animation_2 = Animation.getAnim(entity, entity.forcedAnimationId);
            if (animation_2.animatingPrecedence == 1 && entity.anInt1542 > 0 && entity.firstForcedCycle <= loopCycle
                    && entity.secondForcedCycle < loopCycle) {
                entity.animationDelay = 1;
                return;
            }
        }
        if (entity.forcedAnimationId != -1 && entity.animationDelay == 0) {
            Animation animation_3 = Animation.getAnim(entity, entity.forcedAnimationId);
            for (entity.anInt1528++; entity.forcedAnimFrame < animation_3.frameCount
                    && entity.anInt1528 > animation_3.getDelay(entity.forcedAnimFrame); entity.forcedAnimFrame++)
                entity.anInt1528 -= animation_3.getDelay(entity.forcedAnimFrame);

            if (entity.forcedAnimFrame >= animation_3.frameCount) {
                entity.forcedAnimFrame -= animation_3.loopOffset;
                entity.anInt1530++;
                if (entity.anInt1530 >= animation_3.maximumLoops)
                    entity.forcedAnimationId = -1;
                if (entity.forcedAnimFrame < 0 || entity.forcedAnimFrame >= animation_3.frameCount)
                    entity.forcedAnimationId = -1;
            }

            // XXX: Tweening code
            entity.nextAnimationFrame = entity.forcedAnimFrame + 1;
            if (entity.nextAnimationFrame >= animation_3.frameCount) {
                if (entity.anInt1530 >= animation_3.maximumLoops)
                    entity.nextAnimationFrame = entity.forcedAnimFrame + 1;
                if (entity.nextAnimationFrame < 0 || entity.nextAnimationFrame >= animation_3.frameCount)
                    entity.nextAnimationFrame = entity.forcedAnimFrame;
            }
            // End tweening code

            entity.aBoolean1541 = animation_3.stretches;
        }
        if (entity.animationDelay > 0)
            entity.animationDelay--;
    }

    private void drawGameScreen() {
        if (fullscreenInterfaceID != -1 && (loadingStage == 2 || super.fullGameScreen != null)) {
            if (loadingStage == 2) {
                method119(anInt945, fullscreenInterfaceID);
                if (openInterfaceID != -1) {
                    method119(anInt945, openInterfaceID);
                }
                anInt945 = 0;
                resetAllImageProducers();
                super.fullGameScreen.initDrawingArea();
                Texture.lineOffsets = fullScreenTextureArray;
                DrawingArea.setAllPixelsToZero();
                welcomeScreenRaised = true;
                if (openInterfaceID != -1) {
                    Widget rsInterface_1 = Widget.widgets[openInterfaceID];
                    if (rsInterface_1.width == 512 && rsInterface_1.height == 334 && rsInterface_1.type == 0) {
                        rsInterface_1.width = 765;
                        rsInterface_1.height = 503;
                    }
                    drawInterface(0, 0, rsInterface_1, 8);
                }
                Widget rsInterface = Widget.widgets[fullscreenInterfaceID];
                if (rsInterface.width == 512 && rsInterface.height == 334 && rsInterface.type == 0) {
                    rsInterface.width = 765;
                    rsInterface.height = 503;
                }
                drawInterface(0, 0, rsInterface, 8);
                if (!menuOpen) {
                    processRightClick();
                    drawTooltip();
                } else {
                    drawMenu(frameMode == ScreenMode.FIXED ? 4 : 0,
                            frameMode == ScreenMode.FIXED ? 4 : 0);
                }
            }
            drawCount++;
            super.fullGameScreen.drawGraphics(0, super.graphics, 0);
            return;
        } else {
            if (drawCount != 0) {
                resetImageProducers2();
            }
        }

        if (welcomeScreenRaised) {
            welcomeScreenRaised = false;
            if (frameMode == ScreenMode.FIXED) {
                topFrame.drawGraphics(0, super.graphics, 0);
                leftFrame.drawGraphics(4, super.graphics, 0);

                aRSImageProducer_1164.initDrawingArea();
                gameframe.getFixedMapArea().drawSprite(0, 0);
                if (ClientSettings.getBoolean("orbs_enabled")) {
                    gameframe.drawOrbs(0);
                }
                if (frameMode == ScreenMode.FIXED) {
                    gameframe.drawCoinsInPouch();
                }
                gameframe.onMinimapDraw();

                Point compassPoint = gameframe.getCompassPoint();
                int offsetX = frameMode == ScreenMode.FIXED ? 0
                        : (frameWidth - gameframe.getFixedMapArea().myWidth + 26);
                compass.method352(33,
                        minimapInt1,
                        anIntArray1057,
                        256,
                        anIntArray968,
                        25,
                        4 + compassPoint.y,
                        34 + offsetX + compassPoint.x,
                        33,
                        25);

                tabAreaImageProducer.initDrawingArea();
                gameframe.drawTabArea();
            }

            titleScreenImageProducer.initDrawingArea();
            int offset = frameMode == ScreenMode.FIXED ? 4 : 0;
            titleScreenImageProducer.drawGraphics(offset, super.graphics, offset);

            if (frameMode == ScreenMode.FIXED) {
                aRSImageProducer_1164.drawGraphics(0, super.graphics, 516);
                tabAreaImageProducer.drawGraphics(168, super.graphics, 516);
            }

            inputTaken = true;
            tabAreaAltered = true;
        }

        if (invOverlayInterfaceID != -1) {
            method119(anInt945, invOverlayInterfaceID);
        }

        gameframe.drawTabArea();

        if (backDialogID == -1) {
            boolean fixed = frameMode == ScreenMode.FIXED;
            int mouseYOffset = fixed ? 332 + 24 : frameHeight - 148;
            aClass9_1059.scrollPosition = anInt1211 - anInt1089 - (77 + gameframe.getScrollbarLengthOffset());
            method65(463 + gameframe.getScrollbarXOffset(),
                    (77 + gameframe.getScrollbarLengthOffset()),
                    super.mouseX - 17,
                    super.mouseY - mouseYOffset,
                    aClass9_1059,
                    0 + gameframe.getScrollbarYOffset(),
                    false,
                    anInt1211);
            int i = anInt1211 - (77 + gameframe.getScrollbarLengthOffset()) - aClass9_1059.scrollPosition;
            if (i < 0)
                i = 0;
            if (i > anInt1211 - (77 + gameframe.getScrollbarLengthOffset()))
                i = anInt1211 - (77 + gameframe.getScrollbarLengthOffset());
            if (anInt1089 != i) {
                anInt1089 = i;
                inputTaken = true;
            }
        }
        if (backDialogID != -1) {
            boolean flag2 = method119(anInt945, backDialogID);
            if (flag2)
                inputTaken = true;
        }
        if (atInventoryInterfaceType == 3)
            inputTaken = true;
        if (activeInterfaceType == 3)
            inputTaken = true;
        if (aString844 != null)
            inputTaken = true;
        if (menuOpen && menuScreenArea == 2)
            inputTaken = true;

        gameframe.drawChatArea();
        if (inputTaken) {
            inputTaken = false;
        }
        if (loadingStage == 2)
            method146();
        if (loadingStage == 2) {
            if (frameMode == ScreenMode.FIXED) {
                gameframe.drawMinimap();
                aRSImageProducer_1164.drawGraphics(0, super.graphics, 516);
            }
        }
        if (anInt1054 != -1)
            tabAreaAltered = true;
        if (tabAreaAltered) {
            if (anInt1054 != -1 && anInt1054 == tabID) {
                anInt1054 = -1;
                stream.createFrame(120);
                stream.writeByte(tabID);
            }
            tabAreaAltered = false;
            aRSImageProducer_1125.initDrawingArea();
            titleScreenImageProducer.initDrawingArea();
        }
        anInt945 = 0;
    }

    public void drawDescriptionInterface(Point offset) {

        if (itemHover > -1 && super.mouseX > this.frameWidth - 300) {
            String[] itemDescription = ItemDescription.getDescription(itemHover);
            if (itemDescription != null && tabID == 3) { // Oh
                if (frameMode == ScreenMode.FIXED) {
                    offset.x = 516;
                    offset.y = 169;
                    if (super.mouseX > offset.x && super.mouseY > offset.y) {
                        if (itemDescription != null) {
                            drawInterface(0,
                                    getDescriptionHoverX(true, offset.x, false),
                                    Widget.widgets[30730],
                                    getDescriptionHoverY(true, offset.y, false));
                        }
                    }
                }
            }
        }
    }

    private boolean buildFriendsListMenu(Widget class9) {
        int i = class9.contentType;
        if (i >= 1 && i <= 200 || i >= 701 && i <= 900) {
            if (i >= 801)
                i -= 701;
            else if (i >= 701)
                i -= 601;
            else if (i >= 101)
                i -= 101;
            else
                i--;
            menuActionName[menuActionRow] = "Remove @whi@" + friendsList[i];
            menuActionID[menuActionRow] = 792;
            menuActionRow++;
            menuActionName[menuActionRow] = "Message @whi@" + friendsList[i];
            menuActionID[menuActionRow] = 639;
            menuActionRow++;
            return true;
        }
        if (i >= 401 && i <= 500) {
            menuActionName[menuActionRow] = "Remove @whi@" + class9.message;
            menuActionID[menuActionRow] = 322;
            menuActionRow++;
            return true;
        } else {
            return false;
        }
    }

    private void method104() {
        AnimableGraphic graphic = (AnimableGraphic) incompleteAnimables.reverseGetFirst();
        for (; graphic != null; graphic = (AnimableGraphic) incompleteAnimables.reverseGetNext())
            if (graphic.plane != plane || graphic.finishedAnimating)
                graphic.unlink();
            else if (loopCycle >= graphic.tick) {
                graphic.animationStep(anInt945);
                if (graphic.finishedAnimating)
                    graphic.unlink();
                else
                    worldController.method285(graphic.plane,
                            0,
                            graphic.renderHeight,
                            -1,
                            graphic.y,
                            60,
                            graphic.x,
                            graphic,
                            false);
            }
    }

    public void drawBlackBox(int xPos, int yPos) {
        DrawingArea.drawPixels(xPos - 2, yPos - 1, 1, 71, 0x726451);
        DrawingArea.drawPixels(xPos + 174, yPos, 1, 69, 0x726451);
        DrawingArea.drawPixels(xPos - 2, yPos - 2, 178, 1, 0x726451);
        DrawingArea.drawPixels(xPos, yPos + 68, 174, 1, 0x726451);
        DrawingArea.drawPixels(xPos - 1, yPos - 1, 1, 71, 0x2E2B23);
        DrawingArea.drawPixels(xPos + 175, yPos - 1, 1, 71, 0x2E2B23);
        DrawingArea.drawPixels(xPos, yPos - 1, 175, 1, 0x2E2B23);
        DrawingArea.drawPixels(xPos, yPos + 69, 175, 1, 0x2E2B23);
        DrawingArea.method335(0, yPos, 174, 68, 220, xPos);
    }

    public void drawInterface(int j, int k, Widget class9, int l) {
        if (!class9.isVisible()) {
            return;
        }
        if (class9 == null)
            class9 = Widget.widgets[0];
        if (class9.type != 0 || class9.children == null)
            return;
        if (class9.isMouseoverTriggered && anInt1026 != class9.id && anInt1048 != class9.id && anInt1039 != class9.id) {
            return;
        }

        int i1 = DrawingArea.topX;
        int j1 = DrawingArea.topY;
        int k1 = DrawingArea.bottomX;
        int l1 = DrawingArea.bottomY;
        DrawingArea.setDrawingArea(l + class9.height, k, k + class9.width, l);
        int i2 = class9.children.length;
        boolean drawnNoitemSprite = false;
        for (int j2 = 0; j2 < i2; j2++) {
            int childX = class9.childX[j2] + k;
            int childY = (class9.childY[j2] + l) - j;
            
            Widget child = Widget.widgets[class9.children[j2]];
            
            if (child == null || child.hidden || !child.isVisible()) {
                // System.err.println("Null child: " + class9.children[j2]);
                continue;
            }
            
          //  this.regularText.drawTextUncentered("ID: " + child.id, 0xFFFFFF, childX, childY);

            if ((child instanceof HoverButtonWidget)) {
                ButtonWidget widget = (ButtonWidget) child;
                widget.hoverType = widget.id;
                widget.disabledSprite = anInt1026 == child.id ? widget.getEnabled() : widget.getDisabled();
            }

            if (interfaceIds) {
                newSmallFont.drawBasicString("" + child.id, childX, childY, Integer.MAX_VALUE, 0);
            }

            childX += child.xOffset;
            childY += child.yOffset;
            if (child.contentType > 0)
                drawFriendsListOrWelcomeScreen(child);
            
            if (child.drawItemManually) {
                Widget source = Widget.widgets[child.manualItemSource];
                if (source != null && source.inv != null && source.inv.length > 0) {
                    int itemId = source.inv[0] - 1;
                    if (itemId >= 0) {
                        drawItem(itemId, childX, childY, child.manualDrawWidth);
                    }
                }
                continue;
            }
            //
            for (int m5 = 0; m5 < IDs.length; m5++) {
                if (child.id == IDs[m5] + 1) {
                    if (m5 > 61)
                        drawBlackBox(childX + 1, childY);
                    else
                        drawBlackBox(childX, childY + 1);
                }
            } /// XXX: ruse hardcode shit between //'s
            for (int r = 0; r < runeChildren.length; r++)
                if (child.id == runeChildren[r])
                    child.modelZoom = 775;

            // if(child.key == 1194 || child.key == 12856) //Removes black boxes
            // when not hovering in spellbook
            // continue;
            //


            if (child.type == 287) {
                drawProgressBar(childX,
                        childY,
                        child.width,
                        child.height,
                        child.progress,
                        child.firstColor,
                        child.secondColor,
                        1);
                // System.out.println("Drawing: " + this.hueShift(particleTick).getRGB());
            }

            if (child.type == 0) {
                if (child.scrollPosition > child.scrollMax - child.height)
                    child.scrollPosition = child.scrollMax - child.height;
                if (child.scrollPosition < 0)
                    child.scrollPosition = 0;
                drawInterface(child.scrollPosition, childX, child, childY);
                if (child.scrollMax > child.height)
                    drawScrollbar(child.height,
                            child.scrollPosition,
                            childY,
                            childX + child.width,
                            child.scrollMax,
                            false);
            } else if (child.type != 1)
                if (child.type == 2) {
                    boolean search = child.itemSearch && friendsListAction == -1 && promptInput != null
                            && promptInput.length() > 0;
                    if (!messagePromptRaised && search)
                        search = false;
                    boolean clearWhiteSpace = !search && child.invClearWhiteSpace;
                    int i3 = search ? 0 : class9.invStartIndex;
                    int results = -1;
                    int yoffset = 0;

                    if (child.invDynamicScrollbar) {
                        int invScrollMax = child.invDefaultScrollMax;
                        int items = 0;
                        for (int l6 = 0; l6 < child.height; l6++) {
                            if (clearWhiteSpace && child.invClearWhiteSpaceSeperator != null) {
                                if (l6 != 0 && l6 != child.height - 1
                                        && l6 * child.width % child.invWhiteSpaceSeperatorCutoff == 0) {
                                    for (int i7 = l6 * child.width; i7 < (l6 * child.width) + 100; i7++) {
                                        if (child.inv[i7] > 0) {
                                            invScrollMax += 20;
                                            break;
                                        }
                                    }
                                }
                            }

                            int spritePadY = child.invSpritePadY;

                            for (int l8 = 0; l8 < child.width; l8++) {
                                if (child.inv[(l6 * child.width) + l8] > 0) {
                                    items++;
                                    if (items * (32 + spritePadY) >= Widget.get(child.parentID).height) {
                                        invScrollMax += (32 + spritePadY);
                                    }
                                    break;
                                }
                            }
                        }

                        class9.scrollMax = invScrollMax;
                    }

                    for (int l3 = 0; l3 < child.height; l3++) {
                        if (clearWhiteSpace && child.invClearWhiteSpaceSeperator != null) {
                            if (l3 != 0 && l3 != child.height - 1
                                    && l3 * child.width % child.invWhiteSpaceSeperatorCutoff == 0) {
                                int j6 = childY + (results / child.width) * (32 + child.invSpritePadY);
                                if (results == -1)
                                    j6 -= 38;

                                for (int i7 = l3 * child.width; i7 < (l3 * child.width) + 100; i7++) {
                                    if (child.inv[i7] > 0) {
                                        yoffset += 20;
                                        child.invClearWhiteSpaceSeperator.drawSprite(childX - 8,
                                                j6 - 4 + 38 + yoffset - 8);
                                        break;
                                    }
                                }
                            }
                        }

                        if (clearWhiteSpace) {
                            int items = 0;

                            for (int l4 = 0; l4 < child.width; l4++) {
                                if (i3 >= child.inv.length)
                                    continue;
                                if (child.inv[i3 + l4] > 0) {
                                    items++;
                                }
                            }

                            if (items == 0) {
                                i3 += child.width;
                                continue;
                            }
                        }

                        for (int l4 = 0; l4 < child.width; l4++) {
                            if (i3 >= child.inv.length)
                                continue;
                            if (search && child.inv[i3] > 0) {
                                ItemDefinition itemdef = ItemDefinition.forID(child.inv[i3] - 1);

                                if (itemdef == null || itemdef.name == null
                                        || !itemdef.name.toLowerCase().contains(promptInput.toLowerCase())) {
                                    i3++;
                                    continue;
                                }

                                results++;
                            }

                            if (clearWhiteSpace) {
                                results++;
                            }

                            int k5 = childX + (search || clearWhiteSpace ? (results % child.width) : l4)
                                    * (32 + child.invSpritePadX);
                            int j6 = (childY + ((search || clearWhiteSpace ? (results / child.width) : l3))
                                    * (32 + child.invSpritePadY)) + yoffset;

                            if (i3 < 20) {
                                k5 += child.spritesX[i3];
                                j6 += child.spritesY[i3];
                            }
                            if (child.inv[i3] > 0) {
                                if (child.invItemSprite != null) {
                                    child.invItemSprite.drawSprite(k5, j6);
                                }
                                int k6 = 0;
                                int j7 = 0;
                                int j9 = child.inv[i3] - 1;
                                if (k5 > DrawingArea.topX - 32 && k5 < DrawingArea.bottomX && j6 > DrawingArea.topY - 32
                                        && j6 < DrawingArea.bottomY || activeInterfaceType != 0 && anInt1085 == i3) {
                                    int l9 = 0;

                                    if (itemSelected == 1 && anInt1283 == i3 && anInt1284 == child.id)
                                        l9 = 0xffffff;
                                    Sprite item_sprite = ItemDefinition.getSprite(j9,
                                            child.stacks[i3],
                                            l9);

                                    if ((child instanceof ItemContainerWidget)) {
                                        ItemContainerWidget widget = (ItemContainerWidget) child;
                                        if (!widget.isDecorated()) {
                                            item_sprite = ItemDefinition.getSpriteNoDecorations(j9,
                                                    child.stacks[i3],
                                                    l9);
                                        }
                                    }

                                    if (item_sprite != null) {

                                        int opacity = child.itemOpacity[i3];

                                        // System.out.println("id: " + child.id + " | " + child.invStackSizes);
                                        if (child.id == 30375 && child.stacks[i3] == 1) {
                                            opacity = 90;
                                        }

                                        if (activeInterfaceType != 0 && anInt1085 == i3
                                                && modifiedInterfaceId == child.id) {
                                            k6 = super.mouseX - anInt1087;
                                            j7 = super.mouseY - anInt1088;
                                            if (k6 < 5 && k6 > -5)
                                                k6 = 0;
                                            if (j7 < 5 && j7 > -5)
                                                j7 = 0;
                                            if (anInt989 < ClientSettings.getInt(
                                                    "dragging_threshold")) {
                                                k6 = 0;
                                                j7 = 0;
                                            }

                                            if (opacity == -1) {
                                                item_sprite.drawSprite1(k5 + k6, j6 + j7);
                                            } else {
                                                item_sprite.drawTransparentSprite(k5 + k6,
                                                        j6 + j7,
                                                        opacity);
                                            }

                                            if (j6 + j7 < DrawingArea.topY && class9.scrollPosition > 0) {
                                                int i10 = (anInt945 * (DrawingArea.topY - j6 - j7)) / 3;
                                                if (i10 > anInt945 * 10)
                                                    i10 = anInt945 * 10;
                                                if (i10 > class9.scrollPosition)
                                                    i10 = class9.scrollPosition;
                                                class9.scrollPosition -= i10;
                                                anInt1088 += i10;
                                            }
                                            if (j6 + j7 + 32 > DrawingArea.bottomY
                                                    && class9.scrollPosition < class9.scrollMax - class9.height) {
                                                int j10 = (anInt945 * ((j6 + j7 + 32) - DrawingArea.bottomY)) / 3;
                                                if (j10 > anInt945 * 10)
                                                    j10 = anInt945 * 10;
                                                if (j10 > class9.scrollMax - class9.height - class9.scrollPosition)
                                                    j10 = class9.scrollMax - class9.height - class9.scrollPosition;
                                                class9.scrollPosition += j10;
                                                anInt1088 -= j10;
                                            }
                                        } else if (atInventoryInterfaceType != 0 && atInventoryIndex == i3
                                                && atInventoryInterface == child.id) {
                                            if (opacity == -1) {
                                                item_sprite.drawSprite1(k5, j6);
                                            } else {
                                                item_sprite.drawTransparentSprite(k5, j6, opacity);
                                            }
                                        } else {
                                            if (child.parentID == 5063 && openInterfaceID == 5292
                                                    && child.inv[i3] == 41942 && Widget.widgets[33507].inv[0] != 0) {
                                                getSprite(480).drawTransparentSprite(k5 + k6,
                                                        j6 + j7,
                                                        Byte.MAX_VALUE / 2);
                                            }

                                            if (opacity == -1) {
                                                item_sprite.drawSprite(k5, j6);
                                            } else {
                                                item_sprite.drawTransparentSprite(k5, j6, opacity);
                                            }
                                        }
                                        if (item_sprite.anInt1444 == 33 || child.stacks[i3] != 1) {
                                            int k10 = child.stacks[i3];

                                            if (!child.hideInvStackSizes) {
                                                if (k10 >= 1500000000 && child.drawInfinity) {
                                                    sprites.get(653).drawSprite(k5, j6);
                                                } else {
                                                    smallText.method385(0,
                                                            intToKOrMil(k10),
                                                            j6 + 10 + j7,
                                                            k5 + 1 + k6);
                                                    if (child.id == InterfaceBank.BANK_INTERFACE && k10 == 0) {
                                                        smallText.method385(0xFFFF00,
                                                                intToKOrMil(k10),
                                                                j6 + 10 + j7,
                                                                k5 + 1 + k6);
                                                    }
                                                    if (k10 >= 1)
                                                        smallText.method385(0xFFFF00,
                                                                intToKOrMil(k10),
                                                                j6 + 9 + j7,
                                                                k5 + k6);
                                                    if (k10 >= 100000)
                                                        smallText.method385(0xFFFFFF,
                                                                intToKOrMil(k10),
                                                                j6 + 9 + j7,
                                                                k5 + k6);
                                                    if (k10 >= 10000000)
                                                        smallText.method385(0x00FF00,
                                                                intToKOrMil(k10),
                                                                j6 + 9 + j7,
                                                                k5 + k6);
                                                }
                                            }
                                        }
                                    }
                                }
                            } else if (child.sprites != null && i3 < 20) {
                                Sprite sprite = child.sprites[i3];
                                if (sprite != null) {
                                    sprite.drawSprite(k5, j6);
                                }
                            } else {
                                if (!drawnNoitemSprite) {
                                    if (child.invNoItemSprite != null) {
                                        child.invNoItemSprite.drawSprite(k5, j6);
                                        drawnNoitemSprite = true;
                                    }
                                }
                            }
                            i3++;
                        }
                    }
                } else if (child.type == 3) {
                    boolean flag = false;
                    if (anInt1039 == child.id || anInt1048 == child.id || anInt1026 == child.id)
                        flag = true;
                    int j3;
                    if (interfaceIsSelected(child)) {
                        j3 = child.anInt219;
                        if (flag && child.anInt239 != 0)
                            j3 = child.anInt239;
                    } else {
                        j3 = child.textColor;
                        if (flag && child.anInt216 != 0)
                            j3 = child.anInt216;
                    }
                    if (child.opacity == 0) {
                        if (child.aBoolean227)
                            DrawingArea.drawPixels(childX, childY, child.width, child.height, j3);
                        else
                            DrawingArea.fillPixels(childX, child.width, child.height, j3, childY);
                    } else if (child.aBoolean227)
                        DrawingArea.method335(j3,
                                childY,
                                child.width,
                                child.height,
                                256 - (child.opacity & 0xff),
                                childX);
                    else
                        DrawingArea.method338(childY,
                                child.height,
                                256 - (child.opacity & 0xff),
                                j3,
                                child.width,
                                childX);
                } else if (child.type == 19) {
                    DrawingArea.drawRectangle(childX - 1,
                            childY - 1,
                            child.width + 2,
                            child.height + 2,
                            0x383023);
                    DrawingArea.drawTransparentBox(childX,
                            childY,
                            child.width,
                            child.height,
                            child.getFillColor(),
                            child.opacity);
                } else if (child.type == 4) {
                    TextDrawingArea textDrawingArea = child.textDrawingAreas;
                    String s = interfaceStrings ? "" + child.id : child.message;
                    boolean flag1 = false;

                    int xOffset = 0;
                    int imageDraw = 0;
                    if (s.contains("<img=")) {
                        int prefix = s.indexOf("<img=");
                        int suffix = s.indexOf(">");
                        String imageId = s.substring(prefix + 5, suffix);
                        s = s.replace("<img=" + imageId + ">", "");
                        s = s.replace("</img>", "");
                        if (imageId.matches("[-+]?\\d*\\.?\\d+")) {
                            imageDraw = Integer.parseInt(imageId);
                            if (imageDraw < 1 || imageDraw >= modIcons.length) {
                                imageDraw = 0;
                            }
                        }
                        if (imageDraw > 0) {
                            xOffset += 14;
                        }
                    }

                    if (child.id == 2458)
                        s = "Click here to logout";

                    if (anInt1039 == child.id || anInt1048 == child.id || anInt1026 == child.id)
                        flag1 = true;

                    int i4;
                    if (child.id != 199) {//// XXX: idfk...
                        if (interfaceIsSelected(child)) {
                            i4 = child.anInt219;
                            if (flag1 && child.anInt239 != 0)
                                i4 = child.anInt239;
                            if (child.aString228.length() > 0)
                                s = child.aString228;
                        } else {
                            i4 = child.textColor;
                            if (flag1 && child.anInt216 != 0)
                                i4 = child.anInt216;
                        }
                    } else {
                        i4 = child.textColor;
                    }

                    if (child.atActionType == 6 && dialogueOptionSelected) {
                        s = "Please wait...";
                        i4 = child.textColor;
                    }
                    if (DrawingArea.width == 516) {
                        if (i4 == 0xffff00)
                            i4 = 255;
                        if (i4 == 49152)
                            i4 = 0xffffff;
                    }
                    // if (frameMode != ScreenMode.FIXED) {
                    if ((backDialogID != -1 || dialogID != -1 || child.message.contains(
                            "Click here to continue"))
                            && (class9.id == backDialogID || class9.id == dialogID)) {
                        if (i4 == 0xffff00) {
                            i4 = 255;
                        }
                        if (i4 == 49152) {
                            i4 = 0xffffff;
                        }
                    }
                    // }
                    if ((child.parentID == 1151) || (child.parentID == 12855)) {
                        switch (i4) {
                            case 16773120:
                                i4 = 0xFE981F;
                                break;
                            case 7040819:
                                i4 = 0xAF6A1A;
                                break;
                        }
                    }

                    for (int l6 = childY + textDrawingArea.anInt1497; s.length() > 0; l6 += textDrawingArea.anInt1497) {
                        if (s.indexOf("%") != -1) {
                            do {
                                int k7 = s.indexOf("%1");
                                if (k7 == -1)
                                    break;
                                if ((child.id < 4000 || child.id > 5000) && child.id != 13921 && child.id != 13922
                                        && child.id != 12171 && child.id != 12172)
                                    s = s.substring(0, k7) + methodR(extractInterfaceValues(child,
                                            0))
                                            + s.substring(k7 + 2);
                                else
                                    s = s.substring(0, k7) + interfaceIntToString(
                                            extractInterfaceValues(child, 0))
                                            + s.substring(k7 + 2);
                            } while (true);
                            do {
                                int l7 = s.indexOf("%2");
                                if (l7 == -1)
                                    break;
                                s = s.substring(0,
                                        l7) + interfaceIntToString(extractInterfaceValues(child, 1))
                                        + s.substring(l7 + 2);
                            } while (true);
                            do {
                                int i8 = s.indexOf("%3");
                                if (i8 == -1)
                                    break;
                                s = s.substring(0,
                                        i8) + interfaceIntToString(extractInterfaceValues(child, 2))
                                        + s.substring(i8 + 2);
                            } while (true);
                            do {
                                int j8 = s.indexOf("%4");
                                if (j8 == -1)
                                    break;
                                s = s.substring(0,
                                        j8) + interfaceIntToString(extractInterfaceValues(child, 3))
                                        + s.substring(j8 + 2);
                            } while (true);
                            do {
                                int k8 = s.indexOf("%5");
                                if (k8 == -1)
                                    break;
                                s = s.substring(0,
                                        k8) + interfaceIntToString(extractInterfaceValues(child, 4))
                                        + s.substring(k8 + 2);
                            } while (true);
                        }

                        int l8 = s.indexOf("\\n");
                        String s1;
                        if (l8 != -1) {
                            s1 = s.substring(0, l8);
                            s = s.substring(l8 + 2);
                        } else {
                            s1 = s;
                            s = "";
                        }

                        // XXX: hardcoded ruse shit
                        if (child.centerText) {
                            if (imageDraw > 0 && xOffset > 0) {
                                if (imageDraw >= 34) { // Clan chat images
                                    xOffset -= 5;
                                }

                                newRegularFont.drawCenteredString("<img=" + imageDraw + ">" + s1,
                                        childX + child.width / 2,
                                        l6,
                                        i4,
                                        child.textShadow ? 0 : -1);
                            } else {
                                textDrawingArea.method382(i4,
                                        childX + child.width / 2,
                                        s1,
                                        l6,
                                        child.textShadow);
                            }
                        } else {
                            if (imageDraw > 0 && xOffset > 0) {
                                if (imageDraw >= 14) { // Clan chat images
                                    xOffset -= 5;
                                }

                                newRegularFont.drawString("<img=" + imageDraw + ">", childX, l6);
                            }
                            textDrawingArea.method389(child.textShadow,
                                    childX + xOffset,
                                    i4,
                                    s1,
                                    l6);
                        }
                        ////
                    }
                } else if (child.type == 5) {
                    Sprite sprite;
                    if (interfaceIsSelected(child)) {
                        if (child.enabledSpriteId != -1) {
                            sprite = sprites.get(child.enabledSpriteId);
                        } else {
                            sprite = child.enabledSprite;
                        }
                    } else if (child.disabledSpriteId != -1) {
                        sprite = sprites.get(child.disabledSpriteId);
                    } else {
                        sprite = child.disabledSprite;
                    }
                    //
                    /// XXX: hardcoded ruse shit between //'s
                    if (child.id == 1164 || child.id == 1167 || child.id == 1170 || child.id == 1174 || child.id == 1540
                            || child.id == 1541 || child.id == 7455 || child.id == 18470 || child.id == 13035
                            || child.id == 13045 || child.id == 13053 || child.id == 13061 || child.id == 13069
                            || child.id == 13079 || child.id == 30064 || child.id == 30075 || child.id == 30083
                            || child.id == 30106 || child.id == 30114 || child.id == 30106 || child.id == 30170
                            || child.id == 13087 || child.id == 30162 || child.id == 13095) {
                        if (child.enabledSpriteId != -1) {
                            sprite = sprites.get(child.enabledSpriteId);
                        } else {
                            sprite = child.enabledSprite;
                        }
                    }
                    //

                    if (spellSelected == 1 && child.id == spellID && spellID != 0 && sprite != null) {
                        sprite.drawSprite(childX, childY, 0xffffff);
                    } else {
                        if (sprite != null) {
                            if (child.type == 5) {
                                if (child.advancedSprite) {
                                    sprite.drawAdvancedSprite(childX, childY);
                                } else {
                                    sprite.drawSprite(childX, childY);
                                }
                            } else {
                                sprite.drawSprite1(childX, childY, child.opacity);
                            }
                        }
                    }

                    if (sprite != null)
                        if (child.advancedSprite) {
                            sprite.drawAdvancedSprite(childX, childY);
                        } else if (child.drawsTransparent) {
                            sprite.drawSprite1(childX, childY);
                        } else {
                            sprite.drawSprite(childX, childY);
                        }

                    // XXX: autocast
                    if (autoCast && child.id == autocastId) {
                        if (child.parentID == 19301) {
                            sprites.get(1000).drawSprite(childX - 1, childY - 2);
                        } else {
                            sprites.get(1000).drawSprite(childX - 3, childY - 2);
                        }
                    }
                    //

                    if (child.inputField) {
                        newSmallFont.drawCenteredString(child.message,
                                childX + child.inputFieldStringX,
                                childY + child.inputFieldStringY,
                                0xFE972F,
                                0);
                    }
                } else if (child.type == 6) {
                    int k3 = Texture.textureInt1;
                    int j4 = Texture.textureInt2;
                    Texture.textureInt1 = childX + child.width / 2;
                    Texture.textureInt2 = childY + child.height / 2;
                    int i5 = Texture.anIntArray1470[child.modelRotation1] * child.modelZoom >> 16;
                    int l5 = Texture.anIntArray1471[child.modelRotation1] * child.modelZoom >> 16;
                    boolean flag2 = interfaceIsSelected(child);
                    int i7;
                    if (flag2)
                        i7 = child.anInt258;
                    else
                        i7 = child.anInt257;
                    Model model = null;
                    if (i7 == -1) {
                        model = child.getAnimatedModel(-1, -1, flag2);
                    } else {
                        Animation animation = Animation.getAnim(null, i7);
                        if (animation != null) {
                            model = child.getAnimatedModel(animation.secondaryFrames[child.anInt246],
                                    animation.primaryFrames[child.anInt246], flag2);
                        }
                    }
                    if (model != null) {
                        Texture.clearDepthBuffer();
                        model.method482(child.modelRotation2, 0, child.modelRotation1, 0, i5, l5);
                    }
                    Texture.textureInt1 = k3;
                    Texture.textureInt2 = j4;
                } else if (child.type == 150) {
                    child.wheel.render(childX, childY);
                } else if (child.type == 7) {
                    TextDrawingArea textDrawingArea_1 = child.textDrawingAreas;
                    int k4 = 0;
                    for (int j5 = 0; j5 < child.height; j5++) {
                        for (int i6 = 0; i6 < child.width; i6++) {
                            if (child.inv[k4] > 0) {
                                ItemDefinition itemDef = ItemDefinition.forID(child.inv[k4] - 1);
                                String s2 = itemDef.name;
                                if (itemDef.stackable || child.stacks[k4] != 1)
                                    s2 = s2 + " x" + intToKOrMilLongName(child.stacks[k4]);
                                int i9 = childX + i6 * (115 + child.invSpritePadX);
                                int k9 = childY + j5 * (12 + child.invSpritePadY);
                                if (child.centerText)
                                    textDrawingArea_1.method382(child.textColor,
                                            i9 + child.width / 2,
                                            s2,
                                            k9,
                                            child.textShadow);
                                else
                                    textDrawingArea_1.method389(child.textShadow,
                                            i9,
                                            child.textColor,
                                            s2,
                                            k9);
                            }
                            k4++;
                        }
                    }
                } else if (child.type == 8 && tooltipHoverChildId == child.id && tooltipHoverLoopCycle == 25
                        && !menuOpen) {
                    int boxWidth = 0;
                    int boxHeight = 0;
                    TextDrawingArea textDrawingArea_2 = regularText;

                    String string = interfaceStrings ? "" + child.id : child.message;
                    for (String s1 = string; s1.length() > 0; ) {
                        if (s1.indexOf("%") != -1) {
                            do {
                                int k7 = s1.indexOf("%1");
                                if (k7 == -1)
                                    break;
                                s1 = s1.substring(0, k7) + interfaceIntToString(
                                        extractInterfaceValues(child, 0))
                                        + s1.substring(k7 + 2);
                            } while (true);
                            do {
                                int l7 = s1.indexOf("%2");
                                if (l7 == -1)
                                    break;
                                s1 = s1.substring(0, l7) + interfaceIntToString(
                                        extractInterfaceValues(child, 1))
                                        + s1.substring(l7 + 2);
                            } while (true);
                            do {
                                int i8 = s1.indexOf("%3");
                                if (i8 == -1)
                                    break;
                                s1 = s1.substring(0, i8) + interfaceIntToString(
                                        extractInterfaceValues(child, 2))
                                        + s1.substring(i8 + 2);
                            } while (true);
                            do {
                                int j8 = s1.indexOf("%4");
                                if (j8 == -1)
                                    break;
                                s1 = s1.substring(0, j8) + interfaceIntToString(
                                        extractInterfaceValues(child, 3))
                                        + s1.substring(j8 + 2);
                            } while (true);
                            do {
                                int k8 = s1.indexOf("%5");
                                if (k8 == -1)
                                    break;
                                s1 = s1.substring(0, k8) + interfaceIntToString(
                                        extractInterfaceValues(child, 4))
                                        + s1.substring(k8 + 2);
                            } while (true);
                        }
                        int l7 = s1.indexOf("\\n");
                        String s4;
                        if (l7 != -1) {
                            s4 = s1.substring(0, l7);
                            s1 = s1.substring(l7 + 2);
                        } else {
                            s4 = s1;
                            s1 = "";
                        }
                        int j10 = textDrawingArea_2.getTextWidth(s4);
                        if (j10 > boxWidth) {
                            boxWidth = j10;
                        }
                        boxHeight += textDrawingArea_2.anInt1497 + 1;
                    }
                    boxWidth += 6;
                    boxHeight += 7;
                    int xPos = (childX + child.width) - 5 - boxWidth;
                    int yPos = childY + child.height + 5;
                    if (xPos < childX + 5)
                        xPos = childX + 5;
                    if (xPos + boxWidth > k + class9.width)
                        xPos = (k + class9.width) - boxWidth;
                    if (yPos + boxHeight > l + class9.height)
                        yPos = (childY - boxHeight);

                    int xOffset = fixed() ? 516 : 0;
                    if (xPos + boxWidth + xOffset > frameWidth) {
                        xPos -= xPos + boxWidth + xOffset - frameWidth + 7;
                    }

                    DrawingArea.drawPixels(xPos, yPos, boxWidth, boxHeight, 0xFFFFA0);
                    DrawingArea.fillPixels(xPos, boxWidth, boxHeight, 0, yPos);
                    String s2 = interfaceStrings ? "" + child.id : child.message;
                    for (int j11 = yPos + textDrawingArea_2.anInt1497 + 2; s2
                            .length() > 0; j11 += textDrawingArea_2.anInt1497 + 1) {// anInt1497
                        if (s2.indexOf("%") != -1) {
                            do {
                                int k7 = s2.indexOf("%1");
                                if (k7 == -1)
                                    break;
                                s2 = s2.substring(0, k7) + interfaceIntToString(
                                        extractInterfaceValues(child, 0))
                                        + s2.substring(k7 + 2);
                            } while (true);
                            do {
                                int l7 = s2.indexOf("%2");
                                if (l7 == -1)
                                    break;
                                s2 = s2.substring(0, l7) + interfaceIntToString(
                                        extractInterfaceValues(child, 1))
                                        + s2.substring(l7 + 2);
                            } while (true);
                            do {
                                int i8 = s2.indexOf("%3");
                                if (i8 == -1)
                                    break;
                                s2 = s2.substring(0, i8) + interfaceIntToString(
                                        extractInterfaceValues(child, 2))
                                        + s2.substring(i8 + 2);
                            } while (true);
                            do {
                                int j8 = s2.indexOf("%4");
                                if (j8 == -1)
                                    break;
                                s2 = s2.substring(0, j8) + interfaceIntToString(
                                        extractInterfaceValues(child, 3))
                                        + s2.substring(j8 + 2);
                            } while (true);
                            do {
                                int k8 = s2.indexOf("%5");
                                if (k8 == -1)
                                    break;
                                s2 = s2.substring(0, k8) + interfaceIntToString(
                                        extractInterfaceValues(child, 4))
                                        + s2.substring(k8 + 2);
                            } while (true);
                        }
                        int l11 = s2.indexOf("\\n");
                        String s5;
                        if (l11 != -1) {
                            s5 = s2.substring(0, l11);
                            s2 = s2.substring(l11 + 2);
                        } else {
                            s5 = s2;
                            s2 = "";
                        }

                        if (child.centerText) {
                            newRegularFont.drawCenteredString(s5, xPos, j11, 0, -1);
                            // textDrawingArea_2.method382(yPos, xPos + class9_1.width / 2, s5, j11, false);
                        } else {
                            if (s5.contains("\\r")) {
                                String text = s5.substring(0, s5.indexOf("\\r"));
                                String text2 = s5.substring(s5.indexOf("\\r") + 2);
                                newRegularFont.drawBasicString(text, xPos + 3, j11, 0, -1);
                                // textDrawingArea_2.method389(false, xPos + 3, 0, text, j11);
                                int rightX = boxWidth + xPos - textDrawingArea_2.getTextWidth(text2) - 2;
                                // textDrawingArea_2.method389(false, rightX, 0, text2, j11);
                                newRegularFont.drawBasicString(text2, rightX, j11, 0, -1);
                            } else {
                                newRegularFont.drawBasicString(s5, xPos + 3, j11, 0, -1);
                                // textDrawingArea_2.method389(false, xPos + 3, 0, s5, j11);
                            }
                        }
                    }
                } else if (child.type == 9) {
                    Sprite sprite;/// XXX: type 9 was different in ruse, not
                    /// sure why
                    if (interfaceIsSelected(child)) {
                        sprite = child.enabledSprite;
                    } else {
                        sprite = child.disabledSprite;
                    }
                    if (sprite != null) {
                        if (child.drawsTransparent)
                            sprite.drawTransparentSprite(childX, childY, child.customOpacity);
                        else
                            sprite.drawSprite(childX, childY);
                    }
                } else if (child.type == 11) {
                    DrawingArea.setDrawingArea(l + class9.height, k, k + class9.width, l);
                    DrawingArea.drawAlphaPixels(childX,
                            childY,
                            child.width,
                            child.height,
                            child.getFillColor(),
                            child.opacity);
                    DrawingArea.setDrawingArea(l + class9.height, k, k + class9.width, l);
                } else if (child.type == 12) {
                    Sprite close = getSprite(child.isMenuVisible() ? 151 : 152);
                    boolean hover = mouseX >= childX && mouseY >= childY && mouseX <= childX + child.width - 2
                            && mouseY <= childY + child.height - 1 && !child.isMenuVisible();

                    DrawingArea.drawAlphaPixels(childX + 1,
                            childY + 1,
                            child.width - (close.myWidth + 4),
                            child.height - 2,
                            hover ? 0x483E33 : 0x362E25,
                            255);
                    DrawingArea.drawRectangle(childX,
                            childY,
                            child.width,
                            child.height,
                            0,
                            child.opacity);
                    DrawingArea.drawRectangle(childX + 1,
                            childY + 1,
                            child.width - 2,
                            child.height - 2,
                            0x403B2B,
                            child.opacity);

                    if (child.isMenuVisible()) {
                        DrawingArea.drawHorizontalLine(childX,
                                childY + child.height - 1,
                                child.width,
                                0,
                                255);
                    }

                    String text = child.getMenuItem() == null ? child.message : child.getMenuItem().getText();

                    int x = 4;

                    if (child.getMenuItem() != null) {
                        Sprite sprite = child.getMenuItem().getSprite();

                        if (sprite != null) {
                            sprite.drawAdvancedSprite(childX + x, childY + sprite.myHeight / 2);
                            x += sprite.myWidth + 2; // + 2 for padding
                        }

                    }

                    child.textDrawingAreas.drawTextUncentered(text,
                            child.textColor,
                            childX + x,
                            childY + 14);
                    close.drawTransparentSprite(childX + child.width - close.myWidth - 2,
                            childY + 2,
                            155);
                } else if (child.type == 13) {
                    Widget menu = Widget.widgets[child.hoverType];
                    if (menu != null && menu.isMenuVisible()) {
                        InterfaceMenuItem item = child.getMenuItem();
                        if (item != null) {
                            boolean hover = mouseX >= childX && mouseY >= childY && mouseX <= childX + child.width - 2
                                    && mouseY <= childY + child.height - 1;
                            DrawingArea.drawHorizontalLine(childX,
                                    childY + 1 + child.height,
                                    child.width - 1,
                                    0,
                                    255);
                            DrawingArea.drawAlphaPixels(childX,
                                    childY + 1,
                                    child.width - 1,
                                    child.height,
                                    hover ? 0x483E33 : 0x362E25,
                                    255);
                            DrawingArea.drawVerticalLine(childX, childY + 1, child.height, 0, 255);
                            DrawingArea.drawVerticalLine(childX + child.width - 1,
                                    childY + 1,
                                    child.height,
                                    0,
                                    255);

                            Sprite sprite = child.getMenuItem().getSprite();
                            int x = 4;
                            if (sprite != null) {
                                sprite.drawAdvancedSprite(childX + x,
                                        childY + 1 + sprite.myHeight / 2);
                                x += sprite.myWidth + 1;
                            }
                            child.textDrawingAreas.drawTextUncentered(child.getMenuItem().getText(),
                                    child.textColor,
                                    childX + x,
                                    childY + 15);
                        }
                    }
                } else if (child.type == 14) {
                    if (child.id == anInt1026) {
                        // Enter item input
                        boolean hover = true;
                        if (inputDialogState == 3) {
                            Widget container = Widget.get(child.id + 2);
                            if (container.inv == null || container.inv[0] <= 0) {
                                hover = false;
                            }
                        }

                        if (hover) {
                            DrawingArea.drawAlphaPixels(childX,
                                    childY,
                                    child.width,
                                    child.height,
                                    child.getFillColor(),
                                    child.opacity);
                            DrawingArea.drawRectangle(childX,
                                    childY,
                                    child.width,
                                    child.height,
                                    0x403B2B,
                                    child.opacity);
                            DrawingArea.drawRectangle(childX + 1,
                                    childY + 1,
                                    child.width - 2,
                                    child.height - 2,
                                    0xABAE83,
                                    child.opacity);
                        }
                    }
                }

            if (child.type == 111) {
                //  System.out.println("Type ->");
                boolean hovered = child.selected;
                Sprite sprite = child.disabledSprite;
                if (interfaceIsSelected(child) || hovered) {
                    sprite = child.enabledSprite;
                }

                sprite.drawSprite(childX, childY);
            } // brb

            if (child.type == 130) {
                Widget mainSprite = Widget.widgets[class9.children[0]];
                DrawingArea.drawAlphaFilledPixels(childX,
                        childY,
                        mainSprite.width,
                        mainSprite.height + 2,
                        child.layerColor,
                        child.layerTransparency);
            }
        }
        DrawingArea.setDrawingArea(l1, i1, k1, j1);
    }
    private void drawItem(int itemId, int x, int y, int scale) {
        try {
            Sprite sprite = ItemDefinition.getSprite(itemId, 1, 0);
            if (sprite != null) {
                sprite.drawSpriteScaled(x, y, scale, scale);
            }
        } catch (Exception e) {
            // fail silently
        }
    }
    private void method107(int mask, int j, Stream stream, Player player) {
        if ((mask & 0x100) != 0) {
            player.graphic = stream.readLEUShort();
            int info = stream.readInt();
            player.graphicHeight = info >> 16;
            player.graphicDelay = loopCycle + (info & 0xffff);
            player.currentAnimation = 0;
            player.anInt1522 = 0;
            if (player.graphicDelay > loopCycle)
                player.currentAnimation = -1;
            if (player.graphic == 65535)
                player.graphic = -1;
        }
        if ((mask & 8) != 0) {
            int l = stream.readLEUShort();
            if (l == 65535)
                l = -1;
            int i2 = stream.method427();
            if (l == player.forcedAnimationId && l != -1) {
                int i3 = Animation.getAnim(player, l).replayMode;
                if (i3 == 1) {
                    player.forcedAnimFrame = 0;
                    player.anInt1528 = 0;
                    player.animationDelay = i2;
                    player.anInt1530 = 0;
                }
                if (i3 == 2)
                    player.anInt1530 = 0;
            } else if (l == -1 || player.forcedAnimationId == -1 || Animation.getAnim(player,
                    l).priority >= Animation
                    .getAnim(player, player.forcedAnimationId).priority) {
                player.forcedAnimationId = l;
                player.forcedAnimFrame = 0;
                player.anInt1528 = 0;
                player.animationDelay = i2;
                player.anInt1530 = 0;
                player.anInt1542 = player.smallXYIndex;
            }
        }
        if ((mask & 4) != 0) {
            player.textSpoken = stream.readString();
            if (player.textSpoken.charAt(0) == '~') {
                player.textSpoken = player.textSpoken.substring(1);
                pushMessage(player.textSpoken, 2, player.name);
            } else if (player == myPlayer)
                pushMessage(player.textSpoken, 2, player.name);
            player.anInt1513 = 0;
            player.anInt1531 = 0;
            player.textCycle = 150;
        }
        if ((mask & 0x80) != 0) {
            int i1 = stream.ig2();
            int j2 = stream.readUnsignedByte();
            int crowns = stream.readUnsignedByte();
            List<Integer> crownIds = new ArrayList<>();
            if (crowns > 0) {
                for (; crowns > 0; crowns--) {
                    crownIds.add(stream.readUnsignedByte());
                }
            }
            int j3 = stream.nglb();
            int k3 = stream.position;
            if (player.name != null && player.visible) {
                long l3 = TextClass.longForName(player.name);
                boolean flag = false;
                if (j2 <= 1) {
                    for (int i4 = 0; i4 < ignoreCount; i4++) {
                        if (ignoreListAsLongs[i4] != l3)
                            continue;
                        flag = true;
                        break;
                    }

                }
                if (!flag && anInt1251 == 0)
                    try {
                        aStream_834.position = 0;
                        stream.method442(j3, 0, aStream_834.buffer);
                        aStream_834.position = 0;
                        String s = TextInput.method525(j3, aStream_834);
                        // s = Censor.doCensor(s);
                        player.textSpoken = s;
                        player.anInt1513 = i1 >> 8;
                        StringBuilder crownPrefix = new StringBuilder();

                        for (int crown : crownIds) {
                            crownPrefix.append(String.format("@cr%s@", crown));
                        }
                        player.anInt1531 = i1 & 0xff;
                        player.textCycle = 150;
                        if (!crownIds.isEmpty()) {
                            pushMessage(s, 1, crownPrefix.toString() + player.name);
                        } else {
                            pushMessage(s, 2, player.name);
                        }
                    } catch (Exception exception) {
                        Signlink.reporterror("cde2");
                    }
            }
            stream.position = k3 + j3;
        }
        if ((mask & 1) != 0) {
            player.interactingEntity = stream.readLEUShort();
            if (player.interactingEntity == 65535)
                player.interactingEntity = -1;
        }
        if ((mask & 0x10) != 0) {
            int j1 = stream.method427();
            byte abyte0[] = new byte[j1];
            Stream stream_1 = new Stream(abyte0);
            stream.readBytes(j1, 0, abyte0);
            aStreamArray895s[j] = stream_1;
            player.updatePlayer(stream_1);
        }

        if ((mask & 2) != 0) {
            player.anInt1538 = stream.method436();
            player.anInt1539 = stream.readLEUShort();
        }
        if ((mask & 0x20) != 0) {
            int k1 = inStream.readRuseShortA();
            int k2 = stream.readUnsignedByte();
            int icon = stream.readUnsignedByte();
            int soakDamage = inStream.readRuseShortA();
            player.updateHitData(k2, k1, loopCycle, icon);
            player.loopCycleStatus = loopCycle + 300;
            player.currentHealth = stream.readRuseShortA();
            player.maxHealth = stream.readRuseShortA();
        }
        if ((mask & 0x200) != 0) {
            int l1 = inStream.readRuseShortA();
            int l2 = stream.readUnsignedByte();
            int icon = stream.readUnsignedByte();
            int soakDamage = inStream.readRuseShortA();
            player.updateHitData(l2, l1, loopCycle, icon);
            player.loopCycleStatus = loopCycle + 300;
            player.currentHealth = stream.readRuseShortA();
            player.maxHealth = stream.readRuseShortA();
        }
        if ((mask & 0x400) != 0) {
            player.firstForcedX = stream.readUByteS();
            player.firstForcedY = stream.readUByteS();
            player.secondForcedX = stream.readUByteS();
            player.secondForcedY = stream.readUByteS();
            player.firstForcedCycle = stream.method436() + loopCycle;
            player.secondForcedCycle = stream.method435() + loopCycle;
            player.forcedFace = stream.readUByteS();
            player.method446();
        }
    }

    private void method108() {
        try {
            int j = myPlayer.x + anInt1278;
            int k = myPlayer.y + anInt1131;
            if (anInt1014 - j < -500 || anInt1014 - j > 500 || anInt1015 - k < -500 || anInt1015 - k > 500) {
                anInt1014 = j;
                anInt1015 = k;
            }
            if (anInt1014 != j)
                anInt1014 += (j - anInt1014) / 16;
            if (anInt1015 != k)
                anInt1015 += (k - anInt1015) / 16;
            if (super.keyArray[1] == 1)
                anInt1186 += (-24 - anInt1186) / 2;
            else if (super.keyArray[2] == 1)
                anInt1186 += (24 - anInt1186) / 2;
            else
                anInt1186 /= 2;
            if (super.keyArray[3] == 1)
                anInt1187 += (12 - anInt1187) / 2;
            else if (super.keyArray[4] == 1)
                anInt1187 += (-12 - anInt1187) / 2;
            else
                anInt1187 /= 2;
            minimapInt1 = minimapInt1 + anInt1186 / 2 & 0x7ff;
            anInt1184 += anInt1187 / 2;
            if (anInt1184 < 128)
                anInt1184 = 128;
            if (anInt1184 > 383)
                anInt1184 = 383;
            int l = anInt1014 >> 7;
            int i1 = anInt1015 >> 7;
            int j1 = method42(plane, anInt1015, anInt1014);
            int k1 = 0;
            if (l > 3 && i1 > 3 && l < 100 && i1 < 100) {
                for (int l1 = l - 4; l1 <= l + 4; l1++) {
                    for (int k2 = i1 - 4; k2 <= i1 + 4; k2++) {
                        int l2 = plane;
                        if (l2 < 3 && (tileFlags[1][l1][k2] & 2) == 2)
                            l2++;
                        int i3 = j1 - tileHeights[l2][l1][k2];
                        if (i3 > k1)
                            k1 = i3;
                    }

                }

            }
            anInt1005++;
            if (anInt1005 > 1512) {
                anInt1005 = 0;
            }
            int j2 = k1 * 192;
            if (j2 > 0x17f00)
                j2 = 0x17f00;
            if (j2 < 32768)
                j2 = 32768;
            if (j2 > anInt984) {
                anInt984 += (j2 - anInt984) / 24;
                return;
            }
            if (j2 < anInt984) {
                anInt984 += (j2 - anInt984) / 80;
            }
        } catch (Exception _ex) {
            Signlink.reporterror("glfc_ex " + myPlayer.x + "," + myPlayer.y + "," + anInt1014 + "," + anInt1015 + ","
                    + anInt1069 + "," + anInt1070 + "," + baseX + "," + baseY);
            throw new RuntimeException("eek");
        }
    }

    public void processDrawing() {
        if (rsAlreadyLoaded || loadingError || genericLoadingError) {
            showErrorScreen();
            return;
        }
        if (!loggedIn)
            drawLoginScreen(false);
        else
            drawGameScreen();
     // Frame limiter: cap FPS to 50
        long frameStart = System.nanoTime();

     // draw logic
     if (rsAlreadyLoaded || loadingError || genericLoadingError) {
         showErrorScreen();
         return;
     }
     if (!loggedIn)
         drawLoginScreen(false);
     else
         drawGameScreen();

     anInt1213 = 0;

     // Frame limiter to ~50 FPS
     long frameTime = System.nanoTime() - frameStart;
     long targetFrameTime = 1_000_000_000 / 50; // 20ms in nanoseconds
     long sleepTime = (targetFrameTime - frameTime) / 1_000_000;

     if (sleepTime > 0) {
         try {
             Thread.sleep(sleepTime);
         } catch (InterruptedException e) {
             e.printStackTrace();
         }
     } else {
         Thread.yield(); // draw took too long, skip sleep
     }
        anInt1213 = 0;
        
    }
    
    

    public boolean isFriendOrSelf(String s) {
        if (s == null)
            return false;
        for (int i = 0; i < friendsCount; i++)
            if (s.equalsIgnoreCase(friendsList[i]))
                return true;
        return s.equalsIgnoreCase(myPlayer.name);
    }

    private void setWaveVolume(int i) {
        Signlink.wavevol = i;
    }

    private void draw3dScreen() {
        if (showChatComponents) {
            drawSplitPrivateChat();
        }

        alertSystem.render();

        if (crossType == 1) {
            int offSet = frameMode == ScreenMode.FIXED ? 4 : 0;
            crosses[crossIndex / 100].drawSprite(crossX - 8 - offSet, crossY - 8 - offSet);
        }
        if (crossType == 2) {
            int offSet = frameMode == ScreenMode.FIXED ? 4 : 0;
            crosses[4 + crossIndex / 100].drawSprite(crossX - 8 - offSet, crossY - 8 - offSet);
        }

        if (!walkableInterfaces.isEmpty()) {
            for (int walkableInterfaceId : walkableInterfaces) {
                method119(anInt945, walkableInterfaceId);
                Widget widget = Widget.widgets[walkableInterfaceId];

                int x = 0;
                int y = 0;

                switch (walkableInterfaceId) {
                    case 28000:
                        if (frameMode != ScreenMode.FIXED) {
                            x = frameWidth - 750;
                        } else {
                            y = -15;
                        }
                        break;

                    case 201:
                        if (frameMode != ScreenMode.FIXED) {
                            x = frameWidth - 510;
                            y = -128;
                        }
                        break;

                    case 197:
                        if (frameMode != ScreenMode.FIXED) {
                            x = frameWidth - 510;
                            y = -75;
                        }
                        break;
                }

                drawInterface(0, x, widget, y);
            }
        }

        if (openInterfaceID != -1) {
            method119(anInt945, openInterfaceID);
            drawInterface(0, fixed() ? 0 : frameWidth / 2 - 378, Widget.get(openInterfaceID),
                    fixed() ? 0 : frameHeight / 2 - 244);
        }
        if (frameMode == ScreenMode.FIXED) {
            gameframe.drawCoinsInPouch();
        }

        if (!menuOpen) {
            processRightClick();
            drawTooltip();
            drawSceneHover(4, 4);
        } else if (menuScreenArea == 0) {
            drawMenu(frameMode == ScreenMode.FIXED ? 4 : 0, frameMode == ScreenMode.FIXED ? 4 : 0);
        }

        if (anInt1055 == 1) {
            multiOverlay.drawSprite(frameMode == ScreenMode.FIXED ? 473 : frameWidth - 35,
                    frameMode == ScreenMode.FIXED ? 311 : 225);
        }
        /// XXX: some things are added here
        try {
            ExperienceCounter.draw();
            CombatOverlays.drawBoostedStats();
            CombatOverlays.drawCombatant();
            CombatOverlays.drawOverlays();
        } catch (Exception e) {
            e.printStackTrace();
        }

        if (clientData) {
            int x = baseX + (myPlayer.x - 6 >> 7);
            int y = baseY + (myPlayer.y - 6 >> 7);
            final String screenMode = frameMode == ScreenMode.FIXED ? "Fixed" : "Resizable";

            int textColour = 0xffff00;
            int coordinateColour = 0x00FFE7;
            int fpsColour = 0xffff00;
            if (super.fps < 15) {
                fpsColour = 0xff0000;
            }

            int regionX = x >> 3;
            int regionY = y >> 3;
            int regionId = ((regionX / 8) << 8) + (regionY / 8);

            regularText.method385(textColour,
                    "Mapdata: " + anIntArray1235[0] + ".dat",
                    frameHeight - 285,
                    5);
            regularText.method385(textColour,
                    "Frame width: " + (mouseX - frameWidth) + ", Frame height: " + (mouseY - frameHeight),
                    frameHeight - 271, 5);
            regularText.method385(textColour, "Client Zoom: " + cameraZoom, frameHeight - 257, 5);
            regularText.method385(fpsColour, "Fps: " + super.fps, frameHeight - 243, 5);
            Runtime runtime = Runtime.getRuntime();
            int clientMemory = (int) ((runtime.totalMemory() - runtime.freeMemory()) / 1024L);
            regularText.method385(textColour,
                    "Memory Usage: " + clientMemory + "k",
                    frameHeight - 229,
                    5);
            regularText.method385(textColour,
                    "Mouse X: " + mouseX + ", Mouse Y: " + mouseY,
                    frameHeight - 215,
                    5);

            regularText.method385(coordinateColour, "Coords: " + x + ", " + y, frameHeight - 201, 5);
            regularText.method385(textColour,
                    "Client Mode: " + screenMode + "",
                    frameHeight - 187,
                    5);
            regularText.method385(textColour,
                    "Client Resolution: " + frameWidth + "x" + frameHeight,
                    frameHeight - 173,
                    5);
        }

        if (fpsOn) {
            int textColour = 0xffff00;
            if (super.fps < 15) {
                textColour = 0xff0000;
            }
            boldText.method385(textColour, "Fps: " + super.fps, 45,
                    frameMode == ScreenMode.FIXED ? 430 : frameWidth - 300);
        }

        if (openInterfaceID == 3824 || openInterfaceID == 51500) {//ITEM DECS INTERFACE
            int x = super.mouseX + 7;
            int y = super.mouseY - 7;
            if (itemHover > -1) {
                String[] itemDescription = ItemDescription.getDescription(itemHover);
                if (itemDescription != null) {
                    if (frameMode == ScreenMode.FIXED) {
                        if (itemDescription != null) {
                            drawInterface(0, x, Widget.widgets[30730], y);
                        }
                    }
                }
            }
        }

        if (anInt1104 != 0) {
            int j = anInt1104 / 50;
            int l = j / 60;
            int yOffset = frameMode == ScreenMode.FIXED ? 0 : frameHeight - 498;
            j %= 60;
            if (j < 10)
                regularText.method385(0xffff00,
                        "System update in: " + l + ":0" + j,
                        329 + yOffset,
                        4);
            else
                regularText.method385(0xffff00,
                        "System update in: " + l + ":" + j,
                        329 + yOffset,
                        4);
            anInt849++;
            if (anInt849 > 75) {
                anInt849 = 0;
                stream.createFrame(148);
            }
        }
    }

    private void addIgnore(long l) {
        try {
            if (l == 0L)
                return;
            if (ignoreCount >= 100) {
                pushMessage("Your ignore list is full. Max of 100 hit", 0, "");
                return;
            }
            String s = TextClass.fixName(TextClass.nameForLong(l));
            for (int j = 0; j < ignoreCount; j++)
                if (ignoreListAsLongs[j] == l) {
                    pushMessage(s + " is already on your ignore list", 0, "");
                    return;
                }
            for (int k = 0; k < friendsCount; k++)
                if (friendsListAsLongs[k] == l) {
                    pushMessage("Please remove " + s + " from your friend list first", 0, "");
                    return;
                }

            ignoreListAsLongs[ignoreCount++] = l;
            stream.createFrame(133);
            stream.writeQWord(l);
            return;
        } catch (RuntimeException runtimeexception) {
            Signlink.reporterror("45688, " + l + ", " + 4 + ", " + runtimeexception.toString());
        }
        throw new RuntimeException();
    }

    private void method114() {
        for (int i = -1; i < playerCount; i++) {
            int j;
            if (i == -1)
                j = myPlayerIndex;
            else
                j = playerIndices[i];
            Player player = playerArray[j];
            if (player != null)
                method96(player);
        }

    }

    private void method115() {
        if (loadingStage == 2) {
            for (TemporaryObject temporaryObject = (TemporaryObject) aClass19_1179
                    .reverseGetFirst(); temporaryObject != null; temporaryObject = (TemporaryObject) aClass19_1179
                    .reverseGetNext()) {
                if (temporaryObject.anInt1294 > 0)
                    temporaryObject.anInt1294--;
                if (temporaryObject.anInt1294 == 0) {
                    if (temporaryObject.anInt1299 < 0
                            || ObjectManager.method178(temporaryObject.anInt1299,
                            temporaryObject.anInt1301)) {
                        method142(temporaryObject.anInt1298,
                                temporaryObject.anInt1295,
                                temporaryObject.anInt1300,
                                temporaryObject.anInt1301,
                                temporaryObject.anInt1297,
                                temporaryObject.anInt1296,
                                temporaryObject.anInt1299);
                        temporaryObject.unlink();
                    }
                } else {
                    if (temporaryObject.anInt1302 > 0)
                        temporaryObject.anInt1302--;
                    if (temporaryObject.anInt1302 == 0 && temporaryObject.anInt1297 >= 1
                            && temporaryObject.anInt1298 >= 1 && temporaryObject.anInt1297 <= 102
                            && temporaryObject.anInt1298 <= 102 && (temporaryObject.anInt1291 < 0
                            || ObjectManager.method178(temporaryObject.anInt1291,
                            temporaryObject.anInt1293))) {
                        method142(temporaryObject.anInt1298,
                                temporaryObject.anInt1295,
                                temporaryObject.anInt1292,
                                temporaryObject.anInt1293,
                                temporaryObject.anInt1297,
                                temporaryObject.anInt1296,
                                temporaryObject.anInt1291);
                        temporaryObject.anInt1302 = -1;
                        if (temporaryObject.anInt1291 == temporaryObject.anInt1299 && temporaryObject.anInt1299 == -1)
                            temporaryObject.unlink();
                        else if (temporaryObject.anInt1291 == temporaryObject.anInt1299
                                && temporaryObject.anInt1292 == temporaryObject.anInt1300
                                && temporaryObject.anInt1293 == temporaryObject.anInt1301)
                            temporaryObject.unlink();
                    }
                }
            }

        }
    }

    private void determineMenuSize() {
        int boxLength = boldText.getTextWidth("Choose option");
        for (int row = 0; row < menuActionRow; row++) {
            String text = menuActionName[row];
            text = text.replaceAll("</col>", "");
            int i = 0;
            while (text.contains("<col=") && i++ < 10) {
                int colorIndex = text.indexOf("<col=");
                int colorEndIndex = text.indexOf(">");
                String color = text.substring(colorIndex, colorEndIndex + 1);
                text = text.replace(color, "");
            }
            int actionLength = boldText.getTextWidth(text);
            if (actionLength > boxLength)
                boxLength = actionLength;
        }
        boxLength += 8;
        int offset = 15 * menuActionRow + 21;
        if (super.saveClickX > 0 && super.saveClickY > 0 && super.saveClickX < frameWidth
                && super.saveClickY < frameHeight) {
            int xClick = super.saveClickX - boxLength / 2;
            if (xClick + boxLength > frameWidth - 4) {
                xClick = frameWidth - 4 - boxLength;
            }
            if (xClick < 0) {
                xClick = 0;
            }
            int yClick = super.saveClickY - 0;
            if (yClick + offset > frameHeight - 6) {
                yClick = frameHeight - 6 - offset;
            }
            if (yClick < 0) {
                yClick = 0;
            }
            menuOpen = true;
            menuOffsetX = xClick;
            menuOffsetY = yClick;
            menuWidth = boxLength;
            menuHeight = 15 * menuActionRow + 22;
        }
    }

    private void method117(Stream stream) {
        stream.initBitAccess();
        int j = stream.readBits(1);
        if (j == 0)
            return;
        int k = stream.readBits(2);
        if (k == 0) {
            anIntArray894[anInt893++] = myPlayerIndex;
            return;
        }
        if (k == 1) {
            int l = stream.readBits(3);
            myPlayer.moveInDir(false, l);
            int k1 = stream.readBits(1);
            if (k1 == 1)
                anIntArray894[anInt893++] = myPlayerIndex;
            return;
        }
        if (k == 2) {
            int i1 = stream.readBits(3);
            myPlayer.moveInDir(true, i1);
            int l1 = stream.readBits(3);
            myPlayer.moveInDir(true, l1);
            int j2 = stream.readBits(1);
            if (j2 == 1)
                anIntArray894[anInt893++] = myPlayerIndex;
            return;
        }
        if (k == 3) {
            plane = stream.readBits(2);
            int j1 = stream.readBits(1);
            int i2 = stream.readBits(1);
            if (i2 == 1)
                anIntArray894[anInt893++] = myPlayerIndex;
            int k2 = stream.readBits(7);
            int l2 = stream.readBits(7);
            myPlayer.setPos(l2, k2, j1 == 1);
        }
    }

    private void nullLoader() {
        aBoolean831 = false;
        while (drawingFlames) {
            aBoolean831 = false;
            try {
                Thread.sleep(50L);
            } catch (Exception _ex) {
            }
        }
        aBackground_966 = null;
        aBackground_967 = null;
        anIntArray850 = null;
        anIntArray851 = null;
        anIntArray852 = null;
        anIntArray853 = null;
        anIntArray1190 = null;
        anIntArray1191 = null;
        anIntArray828 = null;
        anIntArray829 = null;
    }

    private boolean method119(int i, int j) {
        boolean flag1 = false;
        Widget class9 = Widget.widgets[j];
        if (class9 == null) {
            System.out.println("interface: " + j + " does not exist.");
            return false;
        }
        if (class9.children == null)
            return flag1;
        for (int k = 0; k < class9.children.length; k++) {
            if (class9.children[k] == -1)
                break;
            Widget class9_1 = Widget.widgets[class9.children[k]];
            if (class9_1 == null)
                continue;
            if (class9_1.type == 1)
                flag1 |= method119(i, class9_1.id);
            if (class9_1.type == 6 && (class9_1.anInt257 != -1 || class9_1.anInt258 != -1)) {
                boolean flag2 = interfaceIsSelected(class9_1);
                int l;
                if (flag2)
                    l = class9_1.anInt258;
                else
                    l = class9_1.anInt257;
                if (l != -1) {
                    Animation animation = Animation.getAnim(null, l);
                    if (animation != null) {
                        for (class9_1.anInt208 += i; class9_1.anInt208 > animation.getDelay(class9_1.anInt246); ) {
                            class9_1.anInt208 -= animation.getDelay(class9_1.anInt246) + 1;
                            class9_1.anInt246++;
                            if (class9_1.anInt246 >= animation.frameCount) {
                                class9_1.anInt246 -= animation.loopOffset;
                                if (class9_1.anInt246 < 0 || class9_1.anInt246 >= animation.frameCount)
                                    class9_1.anInt246 = 0;
                            }
                            flag1 = true;
                        }
                    }

                }
            }
        }

        return flag1;
    }

    private int method120() {
        if (ClientSettings.getBoolean("roofs_disabled")) {
            return plane;
        }
        int j = 3;
        if (yCameraCurve < 310) {
            int k = xCameraPos >> 7;
            int l = yCameraPos >> 7;
            int i1 = myPlayer.x >> 7;
            int j1 = myPlayer.y >> 7;
            if ((tileFlags[plane][k][l] & 4) != 0)
                j = plane;
            int k1;
            if (i1 > k)
                k1 = i1 - k;
            else
                k1 = k - i1;
            int l1;
            if (j1 > l)
                l1 = j1 - l;
            else
                l1 = l - j1;
            if (k1 > l1) {
                int i2 = (l1 * 0x10000) / k1;
                int k2 = 32768;
                while (k != i1) {
                    if (k < i1)
                        k++;
                    else if (k > i1)
                        k--;
                    if ((tileFlags[plane][k][l] & 4) != 0)
                        j = plane;
                    k2 += i2;
                    if (k2 >= 0x10000) {
                        k2 -= 0x10000;
                        if (l < j1)
                            l++;
                        else if (l > j1)
                            l--;
                        if ((tileFlags[plane][k][l] & 4) != 0)
                            j = plane;
                    }
                }
            } else {
                int j2 = (k1 * 0x10000) / l1;
                int l2 = 32768;
                while (l != j1) {
                    if (l < j1)
                        l++;
                    else if (l > j1)
                        l--;
                    if ((tileFlags[plane][k][l] & 4) != 0)
                        j = plane;
                    l2 += j2;
                    if (l2 >= 0x10000) {
                        l2 -= 0x10000;
                        if (k < i1)
                            k++;
                        else if (k > i1)
                            k--;
                        if ((tileFlags[plane][k][l] & 4) != 0)
                            j = plane;
                    }
                }
            }
        }
        if ((tileFlags[plane][myPlayer.x >> 7][myPlayer.y >> 7] & 4) != 0)
            j = plane;
        return j;
    }

    private void drawProgressBar(int xPos, int yPos, int width, int height, int currentPercent, int firstColor,
                                 int secondColor, int strokeWidth) {
        DrawingArea.drawAlphaFilledPixels(xPos, yPos, width, height, firstColor, 255);
        DrawingArea.drawAlphaFilledPixels(xPos,
                yPos,
                (int) (width * (currentPercent / 100.0f)),
                height,
                secondColor,
                255);
        DrawingArea.drawStroke(xPos - strokeWidth,
                yPos,
                width + strokeWidth,
                height,
                0x141414,
                strokeWidth);
    }

    private int method121() {
        if (ClientSettings.getBoolean("roofs_disabled")) {
            return plane;
        }
        int j = method42(plane, yCameraPos, xCameraPos);
        if (j - zCameraPos < 800 && (tileFlags[plane][xCameraPos >> 7][yCameraPos >> 7] & 4) != 0)
            return plane;
        else
            return 3;
    }

    private void delIgnore(long l) {
        try {
            if (l == 0L)
                return;
            for (int j = 0; j < ignoreCount; j++)
                if (ignoreListAsLongs[j] == l) {
                    ignoreCount--;
                    System.arraycopy(ignoreListAsLongs,
                            j + 1,
                            ignoreListAsLongs,
                            j,
                            ignoreCount - j);

                    stream.createFrame(74);
                    stream.writeQWord(l);
                    return;
                }

            return;
        } catch (RuntimeException runtimeexception) {
            Signlink.reporterror("47229, " + 3 + ", " + l + ", " + runtimeexception.toString());
        }
        throw new RuntimeException();
    }

    private void chatJoin(long l) {
        try {
            if (l == 0L)
                return;
            stream.createFrame(60);
            stream.writeQWord(l);
            return;
        } catch (RuntimeException runtimeexception) {
            Signlink.reporterror("47229, " + 3 + ", " + l + ", " + runtimeexception.toString());
        }
        throw new RuntimeException();

    }

    public String getParameter(String s) {
        if (Signlink.mainapp != null)
            return Signlink.mainapp.getParameter(s);
        else
            return super.getParameter(s);
    }

    private long extractInterfaceValues(Widget class9, int j) {
        if (class9.valueIndexArray == null || j >= class9.valueIndexArray.length)
            return -2;

        try {

            int ai[] = class9.valueIndexArray[j];
            long k = 0;
            int l = 0;
            int i1 = 0;
            do {
                int opcode = ai[l++];
                long k1 = 0;
                byte byte0 = 0;
                if (opcode == 0) {
                    return k;
                }

                if (opcode == 1) {
                    int index = ai[l++];
                    k1 = currentStats[index];

                    if (index == 3) {
                        k1 = (int) Math.ceil(((double) k1) / 10d);
                    }
                }
                if (opcode == 2) {
                    int index = ai[l++];
                    k1 = maxStats[index];
                }
                if (opcode == 3)
                    k1 = currentExp[ai[l++]];
                if (opcode == 4) {
                    Widget widget = Widget.widgets[ai[l++]];

                    int itemId = ai[l++];

                    if (itemId >= 0 && (!ItemDefinition.forID(itemId).members || membersServer)) {
                        for (int slot = 0; slot < widget.inv.length; slot++) {
                            if (widget.inv[slot] == itemId + 1) {
                                k1 += widget.stacks[slot];
                            }

                            // CastItem pouch lighting up spells
                            if (widget.inv[slot] == 42792) {
                                Widget pouch = Widget.widgets[41702];
                                for (int next = 0; next < pouch.inv.length; next++) {
                                    if (pouch.inv[next] == itemId + 1) {
                                        k1 += pouch.stacks[next];
                                    }
                                }
                            }

                        }
                    }
                }
                if (opcode == 5 || opcode == 111)
                    k1 = settings[ai[l++]];
                if (opcode == 6)
                    k1 = experienceForLevels[maxStats[ai[l++]] - 1];
                if (opcode == 7)
                    k1 = (settings[ai[l++]] * 100) / 46875;
                if (opcode == 8)
                    k1 = myPlayer.combatLevel;
                if (opcode == 9) {
                    for (int l1 = 0; l1 < Skills.skillsCount; l1++)
                        if (Skills.skillEnabled[l1])
                            k1 += maxStats[l1];

                }
                if (opcode == 10) {
                    Widget rsi = Widget.widgets[ai[l++]];
                    int itemSource = ai[l++] + 1;
                    if (itemSource >= 0 && itemSource < ItemDefinition.TOTAL_ITEMS && membersServer) {
                        for (int slot = 0; slot < rsi.inv.length; slot++) {
                            if (itemSource == 1384 && rsi.inv[slot] == 18347 // tome of frost
                                    || itemSource == 1384 && (rsi.inv[slot] == 17000 || rsi.inv[slot] == 17016) // empowered
                                    // water
                                    // staff
                                    || itemSource == 1382 && (rsi.inv[slot] == 17012 || rsi.inv[slot] == 17016) // empowered
                                    // air
                                    // staff
                                    || itemSource == 1386 && (rsi.inv[slot] == 17004 || rsi.inv[slot] == 17016) // empowered
                                    // earth
                                    // staff
                                    || itemSource == 1388 && (rsi.inv[slot] == 17008 || rsi.inv[slot] == 17016)) { // empowered
                                // fire
                                // staff
                                k1 = 0x3b9ac9ff;
                                break;
                            }

                            if (rsi.inv[slot] != itemSource) {
                                continue;
                            }

                            k1 = 0x3b9ac9ff;
                            break;
                        }
                    }
                }
                if (opcode == 11)
                    k1 = energy;
                if (opcode == 12)
                    k1 = weight;
                if (opcode == 13) {
                    int i2 = settings[ai[l++]];
                    int i3 = ai[l++];
                    k1 = (i2 & 1 << i3) == 0 ? 0 : 1;
                }
                if (opcode == 14) {
                    int j2 = ai[l++];
                    VarBit varBit = VarBit.cache[j2];
                    int l3 = varBit.setting;
                    int i4 = varBit.low;
                    int j4 = varBit.high;
                    int k4 = BIT_MASKS[j4 - i4];
                    k1 = settings[l3] >> i4 & k4;
                }
                if (opcode == 15)
                    byte0 = 1;
                if (opcode == 16)
                    byte0 = 2;
                if (opcode == 17)
                    byte0 = 3;
                if (opcode == 18)
                    k1 = (myPlayer.x >> 7) + baseX;
                if (opcode == 19)
                    k1 = (myPlayer.y >> 7) + baseY;
                if (opcode == 20) {
                    k1 = ai[l++];
                }
                if (opcode == 21) {
                    int skill = ai[l++];
                    int experience = currentExp[skill];
                    int expIndex = 0;
                    for (int it = 0; it < experienceForLevels.length; it++) {
                        if (experience < experienceForLevels[it]) {
                            expIndex = it;
                            break;
                        }
                    }

                    int expUntil = maxStats[skill] == 99 ? 0 : experienceForLevels[expIndex] - experience;
                    k1 = expUntil;
                }
                if (opcode == 22) {
                    l++;
                    long total = 0;
                    for (int exp : currentExp) {
                        total += exp;
                    }
                    k1 = total;
                }
                if (opcode == 23) {
                    Widget class9_2 = Widget.get(ai[l++]);
                    int items = 0;
                    for (int k3 = 0; k3 < class9_2.inv.length; k3++) {
                        if (class9_2.inv[k3] > 0)
                            items++;
                    }
                    k1 = items;
                }
                if (opcode == 24) {
                    l++;

                    int attack = maxStats[Skills.SkillData.ATTACK.ordinal()];
                    int defence = maxStats[Skills.SkillData.DEFENCE.ordinal()];
                    int strength = maxStats[Skills.SkillData.STRENGTH.ordinal()];
                    int hp = (int) (maxStats[Skills.SkillData.CONSTITUTION.ordinal()]);
                    int prayer = (int) (maxStats[Skills.SkillData.PRAYER.ordinal()]);
                    int ranged = maxStats[Skills.SkillData.RANGED.ordinal()];
                    int magic = maxStats[Skills.SkillData.MAGIC.ordinal()];
                    int combatLevel = 3;
                    combatLevel = (int) ((defence + hp + Math.floor(prayer / 2)) * 0.2535) + 1;
                    double melee = (attack + strength) * 0.325;
                    double ranger = Math.floor(ranged * 1.5) * 0.325;
                    double mage = Math.floor(magic * 1.5) * 0.325;
                    if (melee >= ranger && melee >= mage) {
                        combatLevel += melee;
                    } else if (ranger >= melee && ranger >= mage) {
                        combatLevel += ranger;
                    } else if (mage >= melee && mage >= ranger) {
                        combatLevel += mage;
                    }
                    if (combatLevel > 126) {
                        combatLevel = 126;
                    } else if (combatLevel < 3) {
                        combatLevel = 3;
                    }
                    k1 = combatLevel;
                }
                if (opcode == 25) {
                    l++;
                    int total = 0;
                    for (int i = 0; i < maxStats.length; i++) {
                        total += maxStats[i];
                    }
                    k1 = total;
                }
                if (byte0 == 0) {
                    if (i1 == 0)
                        k += k1;
                    if (i1 == 1)
                        k -= k1;
                    if (i1 == 2 && k1 != 0)
                        k /= k1;
                    if (i1 == 3)
                        k *= k1;
                    i1 = 0;
                } else {
                    i1 = byte0;
                }
            } while (true);
        } catch (Exception _ex) {
            return -1;
        }
    }

    private void drawTooltip() {
        if (menuActionRow < 2 && itemSelected == 0 && spellSelected == 0)
            return;
        String s;

        if (itemSelected == 1 && menuActionRow < 2)
            s = "Use " + selectedItemName + " with...";
        else if (spellSelected == 1 && menuActionRow < 2)
            s = spellTooltip + "...";
        else {
            int index = dropIndex != -1 ? dropIndex : menuActionRow - 1;
            s = menuActionName[index];
        }
        if (menuActionRow > 2)
            s = s + "@whi@ / " + (menuActionRow - 2) + " more options";
        if (!ClientSettings.getBoolean("menu_scene_hovers")) {
            newBoldFont.drawBasicString(s, 4, 15, 0xffffff, 0);
        }
    }

    public void configureMinimap(int mapbackSpriteIndex) {
        if (ClientSettings.getInt("minimap_config") == mapbackSpriteIndex)
            return;
        ClientSettings.set("minimap_config", mapbackSpriteIndex);

        for (int j6 = 0; j6 < 33; j6++) {
            int k6 = 999;
            int i7 = 0;
            for (int k7 = 0; k7 < 34; k7++) {
                if (mapBack2.myPixels[k7 + j6 * mapBack2.myWidth] == 0) {
                    if (k6 == 999)
                        k6 = k7;
                    continue;
                }
                if (k6 == 999)
                    continue;
                i7 = k7;
                break;
            }
            anIntArray968[j6] = k6;
            anIntArray1057[j6] = i7 - k6;
        }

        if (mapbackSpriteIndex == 0) {
            for (int l6 = 1; l6 < 154; l6++) {
                int j7 = 999;
                int l7 = 0;
                for (int j8 = 1; j8 < 177; j8++) {
                    if (mapBack.myPixels[j8 + l6 * mapBack.myWidth] == 0/*
                     * && (j8 > 34 || l6 > 34)
                     */) {
                        if (j7 == 999) {
                            j7 = j8;
                        }
                        continue;
                    }
                    if (j7 == 999) {
                        continue;
                    }
                    l7 = j8;
                    break;
                }
                anIntArray1052[l6 - 1] = j7 - 24;
                anIntArray1229[l6 - 1] = l7 - j7;
            }
        } else if (mapbackSpriteIndex == 1) {
            for (int l6 = 5; l6 < 156; l6++) {
                int j7 = 999;
                int l7 = 0;
                for (int j8 = 25; j8 < 172; j8++) {
                    if (mapBack2.myPixels[j8 + l6 * mapBack2.myWidth] == 0 && (j8 > 34 || l6 > 34)) {
                        if (j7 == 999)
                            j7 = j8;
                        continue;
                    }
                    if (j7 == 999)
                        continue;
                    l7 = j8;
                    break;
                }

                anIntArray1052[l6 - 5] = j7 - 25;
                anIntArray1229[l6 - 5] = l7 - j7;
            }
        }
    }

    private void npcScreenPos(Entity entity, int i) {
        calcEntityScreenPos(entity.x, i, entity.y);
    }

    private void calcEntityScreenPos(int i, int j, int l) {
        if (i < 128 || l < 128 || i > 13056 || l > 13056) {
            spriteDrawX = -1;
            spriteDrawY = -1;
            return;
        }
        int i1 = method42(plane, l, i) - j;
        i -= xCameraPos;
        i1 -= zCameraPos;
        l -= yCameraPos;
        int j1 = Model.modelIntArray1[yCameraCurve];
        int k1 = Model.modelIntArray2[yCameraCurve];
        int l1 = Model.modelIntArray1[xCameraCurve];
        int i2 = Model.modelIntArray2[xCameraCurve];
        int j2 = l * l1 + i * i2 >> 16;
        l = l * i2 - i * l1 >> 16;
        i = j2;
        j2 = i1 * k1 - l * j1 >> 16;
        l = i1 * j1 + l * k1 >> 16;
        i1 = j2;
        if (l >= 50) {
            spriteDrawX = Texture.textureInt1 + i * WorldController.fov / l;
            spriteDrawY = Texture.textureInt2 + i1 * WorldController.fov / l;
        } else {
            spriteDrawX = -1;
            spriteDrawY = -1;
        }
    }

    private void buildSplitPrivateChatMenu() {
        if (splitPrivateChat == 0)
            return;
        int i = 0;
        if (anInt1104 != 0)
            i = 1;
        for (int j = 0; j < 100; j++)
            if (chatMessages[j] != null) {
                int k = chatTypes[j];
                String s = chatNames[j];

                if (s != null) {
                    Matcher matcher = CROWN_PATTERN.matcher(s);

                    while (matcher.find()) {
                        String group = matcher.group();

                        s = s.substring(group.length());
                    }
                }

                if ((k == 3 || k == 7)
                        && (k == 7 || privateChatMode == 0 || privateChatMode == 1 && isFriendOrSelf(
                        s))) {
                    int offSet = frameMode == ScreenMode.FIXED ? 4 : 0;
                    int l = 329 - i * 13;
                    if (frameMode != ScreenMode.FIXED) {
                        l = frameHeight - 170 - i * 13;
                    }
                    if (super.mouseX > 4 && super.mouseY - offSet > l - 10 && super.mouseY - offSet <= l + 3) {
                        int i1 = regularText.getTextWidth("From:  " + s + chatMessages[j]) + 25;
                        if (i1 > 450)
                            i1 = 450;
                        if (super.mouseX < 4 + i1) {
                            if (isFriendOrSelf(s)) {
                                menuActionName[menuActionRow] = "Message @whi@" + s;
                                menuActionID[menuActionRow] = MESSAGE_FRIEND_ACTION;
                                menuActionRow++;
                            } else {
                                menuActionName[menuActionRow] = "Add ignore @whi@" + s;
                                menuActionID[menuActionRow] = 2042;
                                menuActionRow++;
                                menuActionName[menuActionRow] = "Add friend @whi@" + s;
                                menuActionID[menuActionRow] = 2337;
                                menuActionRow++;
                            }
                        }
                    }
                    if (++i >= 5)
                        return;
                }
                if ((k == 5 || k == 6) && privateChatMode < 2 && ++i >= 5)
                    return;
            }

    }

    private void spawnObject(int j, int k, int l, int i1, int j1, int k1, int l1, int i2, int j2) {
        TemporaryObject object = null;
        for (TemporaryObject temporaryObject = (TemporaryObject) aClass19_1179
                .reverseGetFirst(); temporaryObject != null; temporaryObject = (TemporaryObject) aClass19_1179
                .reverseGetNext()) {
            if (temporaryObject.anInt1295 != l1 || temporaryObject.anInt1297 != i2 || temporaryObject.anInt1298 != j1
                    || temporaryObject.anInt1296 != i1)
                continue;
            object = temporaryObject;
            break;
        }

        if (object == null) {
            object = new TemporaryObject();
            object.anInt1295 = l1;
            object.anInt1296 = i1;
            object.anInt1297 = i2;
            object.anInt1298 = j1;
            method89(object);
            aClass19_1179.insertHead(object);
        }
        object.anInt1291 = k;
        object.anInt1293 = k1;
        object.anInt1292 = l;
        object.anInt1302 = j2;
        object.anInt1294 = j;
    }

    private boolean interfaceIsSelected(Widget class9) {
        if (class9.anIntArray245 == null)
            return false;

        for (int i = 0; i < class9.anIntArray245.length; i++) {
            long j = extractInterfaceValues(class9, i);
            int k = class9.anIntArray212[i];
            if (class9.anIntArray245[i] == 2) {
                if (j >= k)
                    return false;
            } else if (class9.anIntArray245[i] == 3) {
                if (j <= k)
                    return false;
            } else if (class9.anIntArray245[i] == 4) {
                if (j == k)
                    return false;
            } else if (j != k)
                return false;
        }

        return true;
    }

    private DataInputStream openJagGrabInputStream(String s) throws IOException {
        // if(!aBoolean872)
        // if(signlink.mainapp != null)
        // return signlink.openurl(s);
        // else
        // return new DataInputStream((new URL(getCodeBase(), s)).openStream());
        if (aSocket832 != null) {
            try {
                aSocket832.close();
            } catch (Exception _ex) {
            }
            aSocket832 = null;
        }
        aSocket832 = openSocket();
        aSocket832.setSoTimeout(10000);
        java.io.InputStream inputstream = aSocket832.getInputStream();
        OutputStream outputstream = aSocket832.getOutputStream();
        outputstream.write(("JAGGRAB /" + s + "\n\n").getBytes());
        return new DataInputStream(inputstream);
    }

    private void method134(Stream stream) {
        int j = stream.readBits(8);
        if (j < playerCount) {
            for (int k = j; k < playerCount; k++)
                anIntArray840[anInt839++] = playerIndices[k];

        }
        if (j > playerCount) {
            Signlink.reporterror(myUsername + " Too many players");
            throw new RuntimeException("eek");
        }
        playerCount = 0;
        for (int l = 0; l < j; l++) {
            int i1 = playerIndices[l];
            Player player = playerArray[i1];
            int j1 = stream.readBits(1);
            if (j1 == 0) {
                playerIndices[playerCount++] = i1;
                player.anInt1537 = loopCycle;
            } else {
                int k1 = stream.readBits(2);
                if (k1 == 0) {
                    playerIndices[playerCount++] = i1;
                    player.anInt1537 = loopCycle;
                    anIntArray894[anInt893++] = i1;
                } else if (k1 == 1) {
                    playerIndices[playerCount++] = i1;
                    player.anInt1537 = loopCycle;
                    int l1 = stream.readBits(3);
                    player.moveInDir(false, l1);
                    int j2 = stream.readBits(1);
                    if (j2 == 1)
                        anIntArray894[anInt893++] = i1;
                } else if (k1 == 2) {
                    playerIndices[playerCount++] = i1;
                    player.anInt1537 = loopCycle;
                    int i2 = stream.readBits(3);
                    player.moveInDir(true, i2);
                    int k2 = stream.readBits(3);
                    player.moveInDir(true, k2);
                    int l2 = stream.readBits(1);
                    if (l2 == 1)
                        anIntArray894[anInt893++] = i1;
                } else if (k1 == 3)
                    anIntArray840[anInt839++] = i1;
            }
        }
    }

    public boolean inSprite(boolean Click, Sprite sprite, int xCoord, int yCoord) {
        if (Click && super.clickMode3 != 1) {
            return false;
        }

        return (Click ? saveClickX : mouseX) >= xCoord && (Click ? saveClickX : mouseX) <= xCoord + sprite.myWidth
                && (Click ? saveClickY : mouseY) >= yCoord && (Click ? saveClickY : mouseY) <= yCoord + sprite.myHeight;
    }

    public boolean mouseClicked(int x, int y, int width, int height) {
        if (super.clickMode3 != 1) {
            return false;
        }

        return saveClickX >= x && saveClickX <= x + width && saveClickY >= y && saveClickY <= y + height;
    }

    private Background aBackground_966;
    private Background aBackground_967;

    private void calcFlamesPosition() {
        char c = '\u0100';
        for (int j = 10; j < 117; j++) {
            int k = (int) (Math.random() * 100D);
            if (k < 50)
                anIntArray828[j + (c - 2 << 7)] = 255;
        }
        for (int l = 0; l < 100; l++) {
            int i1 = (int) (Math.random() * 124D) + 2;
            int k1 = (int) (Math.random() * 128D) + 128;
            int k2 = i1 + (k1 << 7);
            anIntArray828[k2] = 192;
        }

        for (int j1 = 1; j1 < c - 1; j1++) {
            for (int l1 = 1; l1 < 127; l1++) {
                int l2 = l1 + (j1 << 7);
                anIntArray829[l2] = (anIntArray828[l2 - 1] + anIntArray828[l2 + 1] + anIntArray828[l2 - 128]
                        + anIntArray828[l2 + 128]) / 4;
            }

        }

        anInt1275 += 128;
        if (anInt1275 > anIntArray1190.length) {
            anInt1275 -= anIntArray1190.length;
            int i2 = (int) (Math.random() * 12D);
            randomizeBackground(new Background(titleStreamLoader, "runes", 10));
        }
        for (int j2 = 1; j2 < c - 1; j2++) {
            for (int i3 = 1; i3 < 127; i3++) {
                int k3 = i3 + (j2 << 7);
                int i4 = anIntArray829[k3 + 128] - anIntArray1190[k3 + anInt1275 & anIntArray1190.length - 1] / 5;
                if (i4 < 0)
                    i4 = 0;
                anIntArray828[k3] = i4;
            }

        }

        System.arraycopy(anIntArray969, 1, anIntArray969, 0, c - 1);

        anIntArray969[c - 1] = (int) (Math.sin((double) loopCycle / 14D) * 16D
                + Math.sin((double) loopCycle / 15D) * 14D + Math.sin((double) loopCycle / 16D) * 12D);
        if (anInt1040 > 0)
            anInt1040 -= 4;
        if (anInt1041 > 0)
            anInt1041 -= 4;
        if (anInt1040 == 0 && anInt1041 == 0) {
            int l3 = (int) (Math.random() * 2000D);
            if (l3 == 0)
                anInt1040 = 1024;
            if (l3 == 1)
                anInt1041 = 1024;
        }
    }

    private void randomizeBackground(Background background) {
        int j = 256;
        for (int k = 0; k < anIntArray1190.length; k++)
            anIntArray1190[k] = 0;

        for (int l = 0; l < 5000; l++) {
            int i1 = (int) (Math.random() * 128D * (double) j);
            anIntArray1190[i1] = (int) (Math.random() * 256D);
        }
        for (int j1 = 0; j1 < 20; j1++) {
            for (int k1 = 1; k1 < j - 1; k1++) {
                for (int i2 = 1; i2 < 127; i2++) {
                    int k2 = i2 + (k1 << 7);
                    anIntArray1191[k2] = (anIntArray1190[k2 - 1] + anIntArray1190[k2 + 1] + anIntArray1190[k2 - 128]
                            + anIntArray1190[k2 + 128]) / 4;
                }

            }
            int ai[] = anIntArray1190;
            anIntArray1190 = anIntArray1191;
            anIntArray1191 = ai;
        }
        if (background != null) {
            int l1 = 0;
            for (int j2 = 0; j2 < background.anInt1453; j2++) {
                for (int l2 = 0; l2 < background.anInt1452; l2++)
                    if (background.aByteArray1450[l1++] != 0) {
                        int i3 = l2 + 16 + background.anInt1454;
                        int j3 = j2 + 16 + background.anInt1455;
                        int k3 = i3 + (j3 << 7);
                        anIntArray1190[k3] = 0;
                    }
            }
        }
       
    }

    private BufferedImage flamesImage;

    private void doFlamesDrawing() {
        if (flamesImage == null) {
            anIntArray851 = new int[256];

            for (int k1 = 0; k1 < 64; k1++)
                anIntArray851[k1] = k1 * 262144;

            for (int l1 = 0; l1 < 64; l1++)
                anIntArray851[l1 + 64] = 16711680 + (l1 * 1024);

            for (int i2 = 0; i2 < 64; i2++)
                anIntArray851[i2 + 128] = (i2 * 4) + 16776960;

            for (int j2 = 0; j2 < 64; j2++)
                anIntArray851[j2 + 192] = 16777215;

            anIntArray852 = new int[256];
            for (int k2 = 0; k2 < 64; k2++)
                anIntArray852[k2] = k2 * 1024;

            for (int l2 = 0; l2 < 64; l2++)
                anIntArray852[l2 + 64] = 65280 + 4 * l2;

            for (int i3 = 0; i3 < 64; i3++)
                anIntArray852[i3 + 128] = 65535 + 0x40000 * i3;

            for (int j3 = 0; j3 < 64; j3++)
                anIntArray852[j3 + 192] = 0xffffff;

            anIntArray853 = new int[256];
            for (int k3 = 0; k3 < 64; k3++)
                anIntArray853[k3] = k3 * 4;

            for (int l3 = 0; l3 < 64; l3++)
                anIntArray853[l3 + 64] = 255 + 0x40000 * l3;

            for (int i4 = 0; i4 < 64; i4++)
                anIntArray853[i4 + 128] = 0xff00ff + 1024 * i4;

            for (int j4 = 0; j4 < 64; j4++)
                anIntArray853[j4 + 192] = 0xffffff;

            anIntArray850 = new int[256];
            anIntArray1190 = new int[32768];
            anIntArray1191 = new int[32768];
            randomizeBackground(null);
            anIntArray828 = new int[32768];
            anIntArray829 = new int[32768];
        }

        flamesImage = new BufferedImage(765, 503, BufferedImage.TYPE_INT_ARGB);
        Graphics2D graphics = (Graphics2D) flamesImage.getGraphics();

        BufferedImage leftFlame = new BufferedImage(128, 265, BufferedImage.TYPE_INT_ARGB);
        int[] leftFlamePixels = ((DataBufferInt) leftFlame.getRaster().getDataBuffer()).getData();

        BufferedImage rightFlame = new BufferedImage(128, 265, BufferedImage.TYPE_INT_ARGB);
        int[] rightFlamePixels = ((DataBufferInt) rightFlame.getRaster().getDataBuffer()).getData();

        char c = '\u0100';

        for (int k1 = 0; k1 < 64; k1++)
            anIntArray850[k1] = k1 * 0x40000;

        for (int l1 = 0; l1 < 64; l1++)
            anIntArray850[l1 + 64] = 0xff0000;// + 10 * l1;

        for (int i2 = 0; i2 < 64; i2++)
            anIntArray850[i2 + 128] = 0xff8800 + 1 * i2;

        for (int j2 = 0; j2 < 64; j2++)
            anIntArray850[j2 + 192] = 0xffcc00;

        for (int k1 = 0; k1 < 64; k1++)
            anIntArray850[k1] = k1 * 262144;

        for (int l1 = 0; l1 < 64; l1++)
            anIntArray850[l1 + 64] = 16711680 + (l1 * 1024);

        for (int i2 = 0; i2 < 64; i2++)
            anIntArray850[i2 + 128] = (i2 * 4) + 16776960;

        for (int j2 = 0; j2 < 64; j2++)
            anIntArray850[j2 + 192] = 16777215;

        int i1 = 0;
        int j1 = 1152;
        for (int height = 1; height < c - 1; height++) {
            int l1 = (anIntArray969[height] * (c - height)) / c;
            int j2 = 22 + l1;
            if (j2 < 0)
                j2 = 0;
            i1 += j2;
            for (int width = j2; width < 128; width++) {
                int j3 = anIntArray828[i1++];
                if (j3 != 0) {
                    int l3 = j3;
                    int j4 = 256 - j3;
                    j3 = anIntArray850[j3];
                    int l4 = leftFlamePixels[j1];
                    l4 = 0x7c514a;
                    l4 = 0x440000;
                    leftFlamePixels[j1++] = ((j3 & 0xff00ff) * l3 + (l4 & 0xff00ff) * j4 & 0xff00ff00)
                            + ((j3 & 0xff00) * l3 + (l4 & 0xff00) * j4 & 0xff0000) >> 8;
                } else {
                    j1++;
                }
            }

            j1 += j2;
        }

        i1 = 0;
        j1 = 1176;
        for (int k2 = 1; k2 < c - 1; k2++) {
            int i3 = (anIntArray969[k2] * (c - k2)) / c;
            int k3 = 103 - i3;
            j1 += i3;
            for (int i4 = 0; i4 < k3; i4++) {
                int k4 = anIntArray828[i1++];
                if (k4 != 0) {
                    int i5 = k4;
                    int j5 = 256 - k4;
                    k4 = anIntArray850[k4];
                    int k5 = rightFlamePixels[j1];
                    k5 = 0x7c514a;
                    k5 = 0x440000;
                    rightFlamePixels[j1++] = ((k4 & 0xff00ff) * i5 + (k5 & 0xff00ff) * j5 & 0xff00ff00)
                            + ((k4 & 0xff00) * i5 + (k5 & 0xff00) * j5 & 0xff0000) >> 8;
                } else {
                    j1++;
                }
            }

            i1 += 128 - k3;
            j1 += 128 - k3 - i3;
        }

        graphics.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, 0.6f));
        graphics.drawImage(leftFlame, -5, 3, null);
        graphics.drawImage(rightFlame, 642, 3, null);
    }

    private int flameCycle;

    private void renderFlames() {
        drawingFlames = true;
        try {
            long l = System.currentTimeMillis();
            int i = 0;
            int j = 20;

            flameCycle++;
            calcFlamesPosition();
            calcFlamesPosition();
            doFlamesDrawing();
            if (++i > 10) {
                long l1 = System.currentTimeMillis();
                int k = (int) (l1 - l) / 10 - j;
                j = 40 - k;
                if (j < 5)
                    j = 5;
                i = 0;
                l = l1;
            }
            try {
                Thread.sleep(j);
            } catch (Exception _ex) {
            }

        } catch (Exception _ex) {
            _ex.printStackTrace();
        }
        drawingFlames = false;
    }

    private BufferedImage loginBackground;

    public String toolTip;

    private void drawLogo() {
        // logout
        if (aRSImageProducer_1107 == null)
            resetImageProducers();

        // renderFlames();

        byte[] bg = sprites.getData("login/0");
        if (loginBackground == null) {
            try {
                BufferedImage image = ImageIO.read(new ByteArrayInputStream(bg));
                loginBackground = new BufferedImage(765, 503, BufferedImage.TYPE_INT_RGB);
                loginBackground.getGraphics().drawImage(image, 0, 0, null);
            } catch (IOException e) {
                e.printStackTrace();
            }
        }

        BufferedImage image = new BufferedImage(765, 503, BufferedImage.TYPE_INT_ARGB);
        image.getGraphics().drawImage(loginBackground, 0, 0, null);
        Sprite sprite = new Sprite(image);

        aRSImageProducer_1107.initDrawingArea();
        sprite.drawAdvancedSprite(-100, 0);
        aRSImageProducer_1108.initDrawingArea();
        sprite.drawAdvancedSprite(-202, 0);
        aRSImageProducer_1109.initDrawingArea();
        sprite.drawAdvancedSprite(-202, -171);
        aRSImageProducer_1110.initDrawingArea();
        sprite.drawAdvancedSprite(0, 0);
        aRSImageProducer_1111.initDrawingArea();
        sprite.drawAdvancedSprite(-562, 0);
        aRSImageProducer_1112.initDrawingArea();
        sprite.drawAdvancedSprite(0, -265);
        aRSImageProducer_1113.initDrawingArea();
        sprite.drawAdvancedSprite(-562, 0);
        aRSImageProducer_1114.initDrawingArea();
        sprite.drawAdvancedSprite(-128, -171);
        aRSImageProducer_1115.initDrawingArea();
        sprite.drawAdvancedSprite(-562, -171);
    }

    // private boolean rememberMe, rememberMeButtonHover;

    public void drawLoginScreen(boolean flag) {
        resetImageProducers();
        background.drawSprite(0, 0);
      
   
      //  getSprite(5050).drawSprite1(160+35, 20-20);
//getSprite(5048).drawSprite1(135, 10,230);
     //  background2.drawSprite1(-300+50, -100,200);
        background2.drawSpriteScaled(0, 0, 765, 503, 200);
      //  getSprite(5050).drawSprite1(160+35, 20-20);
       
        aRSImageProducer_1109.initDrawingArea();
        getSprite(1563).drawSprite1(193, 180,250);
        getSprite(60071).drawSprite1(115+100-15, 10,250);
      
        char c = '\u0168';
        char c1 = '\310';
        if (loginScreenState == 0 || loginScreenState == 2) {
            int i = 100;
            regularText_2.method382(0x75a9a9, c / 190, onDemandFetcher.statusString, i, true);

            //regularText_2.method385(0xffff00, "World 1 (Main World)", 500, 5);

          // smallText_2.method385(0xffff00, "Mouse X: " + super.mouseX + " , Mouse Y: " + super.mouseY, 500, 5);
           
          //  smallText_2.method385(0x00ed64, "Be sure to ::vote daily to claim your rewards and support the server.", 400, 200);
            boldText_2.method385(0x28c068, "Welcome to Maxscape", 210, 300);
//
            //smallText_2;

            //	regularText_2;

            // boldText_2;
            /* Username */
            //getSprite(1238).drawAdvancedSprite(245, 240);
            /* Password */
            //	getSprite(1237).drawAdvancedSprite(245, 295);
            /* Remember me */
            //	getSprite(1239).drawAdvancedSprite(245, 346);
            /*
             * if (rememberMe) { getSprite(1241).drawAdvancedSprite(245, 346); } else if
             * (rememberMeButtonHover) { getSprite(1242).drawAdvancedSprite(245, 346); }
             * else { getSprite(1239).drawAdvancedSprite(245, 346); }
             */
            /* Play Now */
            getSprite(1564).drawAdvancedSprite(220 + 10, 370 - 50);
            /* Cancel */
           // getSprite(1567).drawAdvancedSprite(370 + 10, 370 - 50);
            /* Username hover */
            if ((this.mouseX >= 260) && (this.mouseX <= 517) && (this.mouseY >= 220) && (this.mouseY <= 245)) {
                getSprite(713).drawAdvancedSprite(255, 236);
                /* Password hover */
            } else if ((this.mouseX >= 260) && (this.mouseX <= 517) && (this.mouseY >= 250) && (this.mouseY <= 265)) {
                getSprite(720).drawAdvancedSprite(255, 250);
            }
            /* Remember me hover */
            ///	if ((this.mouseX >= 250) && (this.mouseX <= 271) && (this.mouseY >= 346) && (this.mouseY <= 365)) {
            //		getSprite(1242).drawAdvancedSprite(245, 346);
            //	}
            boldText_2.method382(0x75a9a9, c / 2, onDemandFetcher.statusString, i, true);
            if (loginMessage1.length() > 0) {
                boldText_2.method382(0xffff00, 375, loginMessage1, 380, true);
                if (!canEnterAuth) {
                    boldText_2.method382(0xffff00, 375, loginMessage2, 395, true);
                }//test
            } else {
                if (!canEnterAuth) {
                    boldText_2.method382(0xffff00, 375, loginMessage2, 395, true);
                }
            }

            if (canEnterAuth) {
                loginScreenCursorPos = 2;
                loginMessage1 = "Authenticator";
                if (loginMessage2.isEmpty()) {
                    regularText_2.method382(0xffffFF,
                            375,
                            "Enter the 6-digit code generated by your",
                            395,
                            true);
                    regularText_2.method382(0xffffFF, 375, "authenticator app.", 395, true);
                } else {
                    regularText_2.method382(0xffffFF, 375, loginMessage2, 395, true);
                }
                regularText_2.method389(true,
                        375,
                        0xffffff,
                        "PIN: " + TextClass.fixName(myAuth)
                                + ((loginScreenCursorPos == 2) & (loopCycle % 40 < 20) ? "@yel@|" : ""),
                        395);
            } else {
                this.boldText_2.method389(false, 348, 16777215,
                        new StringBuilder().append("").append((myUsername))
                                .append(((this.loginScreenCursorPos == 0 ? 1 : 0) & (loopCycle % 40 < 20 ? 1 : 0)) != 0
                                        ? "@gre@|"
                                        : "")
                                .toString(),//username
                        250);
                this.boldText_2.method389(true, 348, 16777215,
                        new StringBuilder().append("").append(TextClass.passwordAsterisks(myPassword))
                                .append(((this.loginScreenCursorPos == 1 ? 1 : 0) & (loopCycle % 40 < 20 ? 1 : 0)) != 0
                                        ? "@gre@|"
                                        : "")//password
                                .toString(),
                        250 + 17);
                boldText_2.method385(ColorConstants.WHITE, "Username : ", 250, 270);
                boldText_2.method385(ColorConstants.WHITE, "Password : ", 265, 270);
             //   boldText_2.method385(ColorConstants.WHITE,
            //            "Server IP : retro@no-ip.biz",
            //            265 + 15,
            //            270);
            //    boldText_2.method385(ColorConstants.WHITE, "Port : 5555", 265 + 15 + 15, 270);


                //if (ClientSettings.getBoolean("remember_me")) {
                //	getSprite(1241).drawAdvancedSprite(345, 295);
                //}
                if ((this.mouseX >= 230) && (this.mouseX <= 375) && (this.mouseY >= 320) && (this.mouseY <= 360))
                    getSprite(1566).drawAdvancedSprite(220 + 10, 370 - 50);
            }
           // boldText_2.method385(ColorConstants.GREEN, "--World 1--", 350, 418);
      //    boldText_2.method385(ColorConstants.SKY_BLUE, "::REF USERNAME - to claim your referal", 350+50, 285-50);
            boldText_2.method385(ColorConstants.WHITE, "Login", 350, 285);
            aRSImageProducer_1109.drawGraphics(0, super.graphics, 0);
            if (welcomeScreenRaised) {
            }
        }
    }

    public void raiseWelcomeScreen() {
        welcomeScreenRaised = true;
    }

    private void method137(Stream stream, int j) {
        if (j == 84) {
            int k = stream.readUnsignedByte();
            int j3 = localX + (k >> 4 & 7);
            int i6 = localY + (k & 7);
            int l8 = stream.readUShort();
            int k11 = stream.readUShort();
            int l13 = stream.readUShort();
            if (j3 >= 0 && i6 >= 0 && j3 < 104 && i6 < 104) {
                NodeList class19_1 = groundArray[plane][j3][i6];
                if (class19_1 != null) {
                    for (Item class30_sub2_sub4_sub2_3 = (Item) class19_1
                            .reverseGetFirst(); class30_sub2_sub4_sub2_3 != null; class30_sub2_sub4_sub2_3 = (Item) class19_1
                            .reverseGetNext()) {
                        if (class30_sub2_sub4_sub2_3.ID != (l8 & 0x7fff) || class30_sub2_sub4_sub2_3.itemAmount != k11)
                            continue;
                        class30_sub2_sub4_sub2_3.itemAmount = l13;
                        break;
                    }

                    spawnGroundItem(j3, i6);
                }
            }
            return;
        }
        if (j == 105) {
            int l = stream.readUnsignedByte();
            int k3 = localX + (l >> 4 & 7);
            int j6 = localY + (l & 7);
            int i9 = stream.readUShort();
            int l11 = stream.readUnsignedByte();
            int i14 = l11 >> 4 & 0xf;
            int i16 = l11 & 7;
            if (myPlayer.smallX[0] >= k3 - i14 && myPlayer.smallX[0] <= k3 + i14 && myPlayer.smallY[0] >= j6 - i14
                    && myPlayer.smallY[0] <= j6 + i14 && aBoolean848 && !lowMem && anInt1062 < 50) {
                anIntArray1207[anInt1062] = i9;
                anIntArray1241[anInt1062] = i16;
                anIntArray1250[anInt1062] = Sounds.anIntArray326[i9];
                anInt1062++;
            }
        }
        if (j == 215) {
            int i1 = stream.method435();
            int l3 = stream.readUByteS();
            int k6 = localX + (l3 >> 4 & 7);
            int j9 = localY + (l3 & 7);
            int i12 = stream.method435();
            int j14 = stream.readUShort();
            if (k6 >= 0 && j9 >= 0 && k6 < 104 && j9 < 104 && i12 != unknownInt10) {
                Item class30_sub2_sub4_sub2_2 = new Item();
                class30_sub2_sub4_sub2_2.ID = i1;
                class30_sub2_sub4_sub2_2.itemAmount = j14;
                if (groundArray[plane][k6][j9] == null)
                    groundArray[plane][k6][j9] = new NodeList();
                groundArray[plane][k6][j9].insertHead(class30_sub2_sub4_sub2_2);
                spawnGroundItem(k6, j9);
            }
            return;
        }
        if (j == 156) {
            int j1 = stream.readUByteA();
            int i4 = localX + (j1 >> 4 & 7);
            int l6 = localY + (j1 & 7);
            int k9 = stream.readInt();
            if (i4 >= 0 && l6 >= 0 && i4 < 104 && l6 < 104) {
                NodeList class19 = groundArray[plane][i4][l6];
                if (class19 != null) {
                    for (Item item = (Item) class19.reverseGetFirst(); item != null; item = (Item) class19
                            .reverseGetNext()) {
                        if (item.ID != k9/* (k9 & 0x7fff) */)/// XXX: changed to
                            /// fix osrs
                            /// items not
                            /// dissapearing
                            continue;
                        item.unlink();
                        break;
                    }

                    if (class19.reverseGetFirst() == null)
                        groundArray[plane][i4][l6] = null;
                    spawnGroundItem(i4, l6);
                }
            }
            return;
        }
        if (j == 160) {
            int k1 = stream.readUByteS();
            int j4 = localX + (k1 >> 4 & 7);
            int i7 = localY + (k1 & 7);
            int l9 = stream.readUByteS();
            int j12 = l9 >> 2;
            int k14 = l9 & 3;
            int j16 = OBJECT_GROUPS[j12];
            int j17 = stream.method435();
            if (j4 >= 0 && i7 >= 0 && j4 < 103 && i7 < 103) {
                int j18 = tileHeights[plane][j4][i7];
                int i19 = tileHeights[plane][j4 + 1][i7];
                int l19 = tileHeights[plane][j4 + 1][i7 + 1];
                int k20 = tileHeights[plane][j4][i7 + 1];
                if (j16 == 0) {
                    Wall class10 = worldController.method296(plane, j4, i7);
                    if (class10 != null) {
                        int k21 = class10.getNewUID();
                        if (j12 == 2) {
                            class10.aClass30_Sub2_Sub4_278 = new RenderableObject(k21,
                                    4 + k14,
                                    2,
                                    i19,
                                    l19,
                                    j18,
                                    k20,
                                    j17,
                                    false);
                            class10.aClass30_Sub2_Sub4_279 = new RenderableObject(k21,
                                    k14 + 1 & 3,
                                    2,
                                    i19,
                                    l19,
                                    j18,
                                    k20,
                                    j17,
                                    false);
                        } else {
                            class10.aClass30_Sub2_Sub4_278 = new RenderableObject(k21,
                                    k14,
                                    j12,
                                    i19,
                                    l19,
                                    j18,
                                    k20,
                                    j17,
                                    false);
                        }
                    }
                }
                if (j16 == 1) {
                    WallDecoration decoration = worldController.method297(j4, i7, plane);
                    if (decoration != null)
                        decoration.aClass30_Sub2_Sub4_504 = new RenderableObject(decoration.getNewUID(),
                                0,
                                4,
                                i19,
                                l19,
                                j18,
                                k20,
                                j17,
                                false);
                }
                if (j16 == 2) {
                    GameObject object = worldController.method298(j4, i7, plane);
                    if (j12 == 11)
                        j12 = 10;
                    if (object != null)
                        object.aClass30_Sub2_Sub4_521 = new RenderableObject(object.getNewUID(),
                                k14,
                                j12,
                                i19,
                                l19,
                                j18,
                                k20,
                                j17,
                                false);
                }
                if (j16 == 3) {
                    GroundDecoration decoration = worldController.method299(i7, j4, plane);
                    if (decoration != null)
                        decoration.aClass30_Sub2_Sub4_814 = new RenderableObject(decoration.getNewUID(),
                                k14,
                                22,
                                i19,
                                l19,
                                j18,
                                k20,
                                j17,
                                false);
                }
            }
            return;
        }
        if (j == 147) {
            int l1 = stream.readUByteS();
            int k4 = localX + (l1 >> 4 & 7);
            int j7 = localY + (l1 & 7);
            int i10 = stream.readUShort();
            byte byte0 = stream.method430();
            int l14 = stream.readLEUShort();
            byte byte1 = stream.method429();
            int k17 = stream.readUShort();
            int k18 = stream.readUByteS();
            int j19 = k18 >> 2;
            int i20 = k18 & 3;
            int l20 = OBJECT_GROUPS[j19];
            byte byte2 = stream.readSignedByte();
            int l21 = stream.readUShort();
            byte byte3 = stream.method429();
            Player player;
            if (i10 == unknownInt10)
                player = myPlayer;
            else
                player = playerArray[i10];
            if (player != null) {
                ObjectDefinition class46 = ObjectDefinition.forID(l21);
                int i22 = tileHeights[plane][k4][j7];
                int j22 = tileHeights[plane][k4 + 1][j7];
                int k22 = tileHeights[plane][k4 + 1][j7 + 1];
                int l22 = tileHeights[plane][k4][j7 + 1];
                Model model = class46.modelAt(j19, i20, i22, j22, k22, l22, -1);
                if (model != null) {
                    spawnObject(k17 + 1, -1, 0, l20, j7, 0, plane, k4, l14 + 1);
                    player.anInt1707 = l14 + loopCycle;
                    player.anInt1708 = k17 + loopCycle;
                    player.aModel_1714 = model;
                    int i23 = class46.width;
                    int j23 = class46.length;
                    if (i20 == 1 || i20 == 3) {
                        i23 = class46.length;
                        j23 = class46.width;
                    }
                    player.anInt1711 = k4 * 128 + i23 * 64;
                    player.anInt1713 = j7 * 128 + j23 * 64;
                    player.anInt1712 = method42(plane, player.anInt1713, player.anInt1711);
                    if (byte2 > byte0) {
                        byte byte4 = byte2;
                        byte2 = byte0;
                        byte0 = byte4;
                    }
                    if (byte3 > byte1) {
                        byte byte5 = byte3;
                        byte3 = byte1;
                        byte1 = byte5;
                    }
                    player.anInt1719 = k4 + byte2;
                    player.anInt1721 = k4 + byte0;
                    player.anInt1720 = j7 + byte3;
                    player.anInt1722 = j7 + byte1;
                }
            }
        }
        if (j == 151) {
            int positionOffset = stream.readUByteA();
            int x = localX + (positionOffset >> 4 & 7);
            int y = localY + (positionOffset & 7);
            int id = stream.readInt();
            int info = stream.readUByteS();
            int type = info >> 2;
            int orientation = info & 3;
            int group = OBJECT_GROUPS[type];
            if (x >= 0 && y >= 0 && x < 104 && y < 104) {
                spawnObject(-1, id, orientation, group, y, type, plane, x, 0);
            }
            return;
        }
        if (j == 4) {
            int positionOFfset = stream.readUnsignedByte();
            int x = localX + (positionOFfset >> 4 & 7);
            int y = localY + (positionOFfset & 7);
            int graphicId = stream.readUShort();
            int renderOffset = stream.readUnsignedByte();
            int delay = stream.readUShort();
            if (x >= 0 && y >= 0 && x < 104 && y < 104) {
                x = x * 128 + 64;
                y = y * 128 + 64;
                AnimableGraphic graphic = new AnimableGraphic(plane, loopCycle, delay, graphicId,
                        method42(plane, y, x) - renderOffset, y, x);
                incompleteAnimables.insertHead(graphic);
            }
            return;
        }
        if (j == 44) {
            int k2 = stream.method436();
            int j5 = stream.readUShort();
            int i8 = stream.readUnsignedByte();
            int l10 = localX + (i8 >> 4 & 7);
            int i13 = localY + (i8 & 7);
            if (l10 >= 0 && i13 >= 0 && l10 < 104 && i13 < 104) {
                Item class30_sub2_sub4_sub2_1 = new Item();
                class30_sub2_sub4_sub2_1.ID = k2;
                class30_sub2_sub4_sub2_1.itemAmount = j5;
                if (groundArray[plane][l10][i13] == null)
                    groundArray[plane][l10][i13] = new NodeList();
                groundArray[plane][l10][i13].insertHead(class30_sub2_sub4_sub2_1);
                spawnGroundItem(l10, i13);
            }
            return;
        }
        if (j == 101) {
            int l2 = stream.method427();
            int k5 = l2 >> 2;
            int j8 = l2 & 3;
            int i11 = OBJECT_GROUPS[k5];
            int j13 = stream.readUnsignedByte();
            int k15 = localX + (j13 >> 4 & 7);
            int l16 = localY + (j13 & 7);
            if (k15 >= 0 && l16 >= 0 && k15 < 104 && l16 < 104)
                spawnObject(-1, -1, j8, i11, l16, k5, plane, k15, 0);
            return;
        }
        if (j == 117) {
            int i3 = stream.readUnsignedByte();
            int l5 = localX + (i3 >> 4 & 7);
            int k8 = localY + (i3 & 7);
            int j11 = l5 + stream.readSignedByte();
            int k13 = k8 + stream.readSignedByte();
            int l15 = stream.readSignedWord();
            int i17 = stream.readUShort();
            int i18 = stream.readUnsignedByte() * 4;
            int l18 = stream.readUnsignedByte() * 4;
            int k19 = stream.readUShort();
            int j20 = stream.readUShort();
            int i21 = stream.readUnsignedByte();
            int j21 = stream.readUnsignedByte();
            if (l5 >= 0 && k8 >= 0 && l5 < 104 && k8 < 104 && j11 >= 0 && k13 >= 0 && j11 < 104 && k13 < 104
                    && i17 != 65535) {
                l5 = l5 * 128 + 64;
                k8 = k8 * 128 + 64;
                j11 = j11 * 128 + 64;
                k13 = k13 * 128 + 64;
                Projectile class30_sub2_sub4_sub4 = new Projectile(i21,
                        l18,
                        k19 + loopCycle,
                        j20 + loopCycle,
                        j21,
                        plane,
                        method42(plane, k8, l5) - i18,
                        k8,
                        l5,
                        l15,
                        i17);
                class30_sub2_sub4_sub4.target(k19 + loopCycle,
                        k13,
                        method42(plane, k13, j11) - l18,
                        j11);
                aClass19_1013.insertHead(class30_sub2_sub4_sub4);
            }
        }
    }

    private void method139(Stream stream) {
        stream.initBitAccess();
        int k = stream.readBits(8);
        if (k < npcCount) {
            for (int l = k; l < npcCount; l++)
                anIntArray840[anInt839++] = npcIndices[l];

        }
        if (k > npcCount) {
            Signlink.reporterror(myUsername + " Too many npcs");
            throw new RuntimeException("eek");
        }
        npcCount = 0;
        for (int i1 = 0; i1 < k; i1++) {
            int j1 = npcIndices[i1];
            Npc npc = npcArray[j1];
            int k1 = stream.readBits(1);
            if (k1 == 0) {
                npcIndices[npcCount++] = j1;
                npc.anInt1537 = loopCycle;
            } else {
                int l1 = stream.readBits(2);
                if (l1 == 0) {
                    npcIndices[npcCount++] = j1;
                    npc.anInt1537 = loopCycle;
                    anIntArray894[anInt893++] = j1;
                } else if (l1 == 1) {
                    npcIndices[npcCount++] = j1;
                    npc.anInt1537 = loopCycle;
                    int i2 = stream.readBits(3);
                    npc.moveInDir(false, i2);
                    int k2 = stream.readBits(1);
                    if (k2 == 1)
                        anIntArray894[anInt893++] = j1;
                } else if (l1 == 2) {
                    npcIndices[npcCount++] = j1;
                    npc.anInt1537 = loopCycle;
                    int j2 = stream.readBits(3);
                    npc.moveInDir(true, j2);
                    int l2 = stream.readBits(3);
                    npc.moveInDir(true, l2);
                    int i3 = stream.readBits(1);
                    if (i3 == 1)
                        anIntArray894[anInt893++] = j1;
                } else if (l1 == 3)
                    anIntArray840[anInt839++] = j1;
            }
        }

    }

    private void resetImage() {
        DrawingArea.setAllPixelsToZero();
    }

    private void processLoginScreenInput() {
        if (this.loginScreenState == 0 || this.loginScreenState == 2) {
            resetImage();
            /* Username Click */
            if (super.clickMode3 == 1 && super.saveClickX >= 247 && super.saveClickX <= 512 && super.saveClickY >= 230
                    && super.saveClickY <= 250)
                loginScreenCursorPos = 0;
            /* Password Click */
            if (super.clickMode3 == 1 && super.mouseX >= 247 && super.mouseX <= 514 && super.mouseY >= 251
                    && super.mouseY <= 266)
                loginScreenCursorPos = 1;
            /* Remember me */
            if (super.clickMode3 == 1 && super.saveClickX >= 248 && super.saveClickX <= 265 && super.saveClickY >= 346
                    && super.saveClickY <= 365) {
                ClientSettings.set("remember_me", !ClientSettings.getBoolean("remember_me"));
                ClientSettings.save();
                super.clickMode3 = 0;
            }
            /* Play Now Click */
            if (super.clickMode3 == 1 && super.saveClickX >= 230 && super.saveClickX <= 372 && super.saveClickY >= 320
                    && super.saveClickY <= 360) {
                int loginFailures = 0;
                if ((myUsername.length() > 0) && (myPassword.length() > 0)) {
                    login(myUsername, myPassword, myAuth, false);
                } else {
                    this.loginScreenCursorPos = 0;
                }
                if (this.loggedIn)
                    return;
            }
            do {
                int l1 = readChar(-796);
                if (l1 == -1)
                    break;
                boolean flag1 = false;
                for (int i2 = 0; i2 < validUserPassChars.length(); i2++) {
                    if (l1 != validUserPassChars.charAt(i2))
                        continue;
                    flag1 = true;
                    break;
                }
                if (loginScreenCursorPos == 0) {
                    if (l1 == 8 && myUsername.length() > 0)
                        myUsername = myUsername.substring(0, myUsername.length() - 1);
                    if (l1 == 9 || l1 == 10 || l1 == 13)
                        loginScreenCursorPos = 1;
                    if (flag1)
                        myUsername += (char) l1;
                    if (myUsername.length() > 12)
                        myUsername = myUsername.substring(0, 12);
                } else if (loginScreenCursorPos == 1) {
                    if (l1 == 8 && myPassword.length() > 0)
                        myPassword = myPassword.substring(0, myPassword.length() - 1);
                    if (l1 == 9 || l1 == 10 || l1 == 13)
                        login(myUsername, myPassword, myAuth, false);
                    if (flag1)
                        myPassword += (char) l1;
                    if (myPassword.length() > 20)
                        myPassword = myPassword.substring(0, 20);
                }
            } while (true);
            return;
        }
        if (loginScreenState == 3) {
            int k = super.myWidth / 2;
            int j1 = super.myHeight / 2 + 50;
            j1 += 20;
            if (super.clickMode3 == 1 && super.saveClickX >= k - 75 && super.saveClickX <= k + 75
                    && super.saveClickY >= j1 - 20 && super.saveClickY <= j1 + 20)
                loginScreenState = 0;
        }
    }

    private void method142(int i, int j, int k, int l, int i1, int j1, int k1) {
        if (i1 >= 1 && i >= 1 && i1 <= 102 && i <= 102) {
            if (lowMem && j != plane)
                return;
            int i2 = 0;
            int id = 0;
            if (j1 == 0) {
                i2 = worldController.method300(j, i1, i);
                id = worldController.fetchWallObjectNewUID(j, i1, i);
            }
            if (j1 == 1) {
                i2 = worldController.method301(j, i1, i);
                id = worldController.fetchWallDecorationNewUID(j, i1, i);
            }
            if (j1 == 2) {
                i2 = worldController.method302(j, i1, i);
                id = worldController.fetchObjectMeshNewUID(j, i1, i);
            }
            if (j1 == 3) {
                i2 = worldController.method303(j, i1, i);
                id = worldController.fetchGroundDecorationNewUID(j, i1, i);
            }
            if (i2 != 0) {
                int i3 = worldController.method304(j, i1, i, i2);
                int k2 = i3 & 0x1f;
                int l2 = i3 >> 6;
                if (j1 == 0) {
                    worldController.method291(i1, j, i, (byte) -119);
                    ObjectDefinition class46 = ObjectDefinition.forID(id);
                    if (class46.solid)
                        aClass11Array1230[j].method215(l2, k2, class46.impenetrable, i1, i);
                }
                if (j1 == 1)
                    worldController.method292(i, j, i1);
                if (j1 == 2) {
                    worldController.method293(j, i1, i);
                    ObjectDefinition class46_1 = ObjectDefinition.forID(id);
                    if (i1 + class46_1.width > 103 || i + class46_1.width > 103 || i1 + class46_1.length > 103
                            || i + class46_1.length > 103)
                        return;
                    if (class46_1.solid)
                        aClass11Array1230[j].method216(l2, class46_1.width, i1, i, class46_1.length,
                                class46_1.impenetrable);
                }
                if (j1 == 3) {
                    worldController.method294(j, i, i1);
                    ObjectDefinition class46_2 = ObjectDefinition.forID(id);
                    if (class46_2.solid && class46_2.hasActions)
                        aClass11Array1230[j].method218(i, i1);
                }
            }
            if (k1 >= 0) {
                int j3 = j;
                if (j3 < 3 && (tileFlags[1][i1][i] & 2) == 2)
                    j3++;
                ObjectManager.method188(worldController,
                        k,
                        i,
                        l,
                        j3,
                        aClass11Array1230[j],
                        tileHeights,
                        i1,
                        k1,
                        j);
            }
        }
    }

    private void updatePlayers(int i, Stream stream) {
        anInt839 = 0;
        anInt893 = 0;
        method117(stream);
        method134(stream);
        method91(stream, i);
        method49(stream);
        for (int k = 0; k < anInt839; k++) {
            int l = anIntArray840[k];
            if (playerArray[l].anInt1537 != loopCycle)
                playerArray[l] = null;
        }

        if (stream.position != i) {
            Signlink.reporterror("Error packet size mismatch in getplayer pos:" + stream.position + " psize:" + i);
            throw new RuntimeException("eek");
        }
        for (int i1 = 0; i1 < playerCount; i1++)
            if (playerArray[playerIndices[i1]] == null) {
                Signlink.reporterror(myUsername + " null entry in pl list - pos:" + i1 + " size:" + playerCount);
                throw new RuntimeException("eek");
            }

    }

    private void setCameraPos(int j, int k, int l, int i1, int j1, int k1) {
        int l1 = 2048 - k & 0x7ff;
        int i2 = 2048 - j1 & 0x7ff;
        int j2 = 0;
        int k2 = 0;
        int l2 = j;
        if (l1 != 0) {
            int i3 = Model.modelIntArray1[l1];
            int k3 = Model.modelIntArray2[l1];
            int i4 = k2 * k3 - l2 * i3 >> 16;
            l2 = k2 * i3 + l2 * k3 >> 16;
            k2 = i4;
        }
        if (i2 != 0) {
            int j3 = Model.modelIntArray1[i2];
            int l3 = Model.modelIntArray2[i2];
            int j4 = l2 * j3 + j2 * l3 >> 16;
            l2 = l2 * l3 - j2 * j3 >> 16;
            j2 = j4;
        }
        xCameraPos = l - j2;
        zCameraPos = i1 - k2;
        yCameraPos = k1 - l2;
        yCameraCurve = k;
        xCameraCurve = j1;
    }

    public void updateStrings(String str, int i) {
        switch (i) {
            case 1675:
                sendFrame126(str, 17508);
                break;// Stab
            case 1676:
                sendFrame126(str, 17509);
                break;// Slash
            case 1677:
                sendFrame126(str, 17510);
                break;// Cursh
            case 1678:
                sendFrame126(str, 17511);
                break;// Magic
            case 1679:
                sendFrame126(str, 17512);
                break;// Range
            case 1680:
                sendFrame126(str, 17513);
                break;// Stab
            case 1681:
                sendFrame126(str, 17514);
                break;// Slash
            case 1682:
                sendFrame126(str, 17515);
                break;// Crush
            case 1683:
                sendFrame126(str, 17516);
                break;// Magic
            case 1684:
                sendFrame126(str, 17517);
                break;// Range
            case 1686:
                sendFrame126(str, 17518);
                break;// Strength
            case 1687:
                sendFrame126(str, 17519);
                break;// Prayer
        }
    }

    public void sendFrame126(String str, int i) {
        if (i < 0 || i > Widget.widgets.length) {
            return;
        }
        Widget inter = Widget.widgets[i];
        if (inter == null) {
            System.err.println("Null interface message update: " + i);
            return;
        }
        inter.message = str;
        if (inter.getMenuItem() != null) {
            inter.getMenuItem().setText(str);
        }
        if (Widget.widgets[i].parentID == tabInterfaceIDs[tabID]) {
        }
    }

    public void sendPacket185(int button, int toggle, int type) {
        switch (type) {
            case 135:
                Widget class9 = Widget.widgets[button];
                boolean flag8 = true;
                if (class9.contentType > 0)
                    flag8 = promptUserForInput(class9);
                if (flag8) {
                    Interface.buttonClicked(button);
                    stream.createFrame(185);
                    stream.writeWord(button);
                }
                break;
            case 646:
                Interface.buttonClicked(button);
                stream.createFrame(185);
                stream.writeWord(button);
                Widget class9_2 = Widget.widgets[button];
                if (class9_2.valueIndexArray != null && class9_2.valueIndexArray[0][0] == 5) {
                    if (settings[toggle] != class9_2.anIntArray212[0]) {
                        settings[toggle] = class9_2.anIntArray212[0];
                        method33(toggle);
                    }
                }
                break;
            case 169:
                Interface.buttonClicked(button);
                stream.createFrame(185);
                stream.writeWord(button);
                Widget class9_3 = Widget.widgets[button];
                if (class9_3.valueIndexArray != null && class9_3.valueIndexArray[0][0] == 5) {
                    settings[toggle] = 1 - settings[toggle];
                    method33(toggle);
                }
                switch (button) {
                    case 74214:
                        if (toggle == 0)
                            sendFrame36(173, toggle);
                        if (toggle == 1)
                            sendPacket185(153, 173, 646);
                        break;
                }
                break;
        }
    }

    public void sendFrame36(int id, int state) {
        anIntArray1045[id] = state;
        if (settings[id] != state) {
            settings[id] = state;
            method33(id);
            if (dialogID != -1)
                inputTaken = true;
        }
    }

    public void sendFrame248(int interfaceID, int sideInterfaceID) {
        clearChatboxWidgets();
        resetInputDialogueState();
        clearOverlayWidgets();
        clearTopLevelWidgets();
        openInterfaceID = interfaceID;
        invOverlayInterfaceID = sideInterfaceID;
        tabAreaAltered = true;
    }

    private boolean parsePacket() {
        if (socketStream == null)
            return false;
        try {
            int i = socketStream.available();
            if (i == 0)
                return false;
            if (opCode == -1) {
                socketStream.flushInputStream(inStream.buffer, 1);
                opCode = inStream.buffer[0] & 0xff;
                if (encryption != null)
                    opCode = opCode - encryption.getNextKey() & 0xff;
                pktSize = SizeConstants.packetSizes[opCode];
                i--;
            }
            if (pktSize == -1)
                if (i > 0) {
                    socketStream.flushInputStream(inStream.buffer, 1);
                    pktSize = inStream.buffer[0] & 0xff;
                    i--;
                } else {
                    return false;
                }
            if (pktSize == -2)
                if (i > 1) {
                    socketStream.flushInputStream(inStream.buffer, 2);
                    inStream.position = 0;
                    pktSize = inStream.readUShort();
                    i -= 2;
                } else {
                    return false;
                }
            if (i < pktSize)
                return false;
            inStream.position = 0;
            socketStream.flushInputStream(inStream.buffer, pktSize);
            anInt1009 = 0;
            anInt843 = anInt842;
            anInt842 = anInt841;
            anInt841 = opCode;

            // if (pktType != 81 && pktType != 65 && pktType != 126)
            // System.out.println(pktType);
            if (debug) {
                System.out.println(String.format("id=%s, size=%s", opCode, pktSize));
            }
            switch (opCode) {

            case 238:
                String alertTitle = inStream.readString();
                String alertLine1 = inStream.readString();
                String alertLine2 = inStream.readString();

                int leftItemId = 6199;
                int rightItemId = 6199;

                if (inStream.position < pktSize) {
                    leftItemId = inStream.readUShort();
                }

                if (inStream.position < pktSize) {
                    rightItemId = inStream.readUShort();
                }

                alertSystem.setTitle(alertTitle);
                alertSystem.setLine1(alertLine1);
                alertSystem.setLine2(alertLine2);
                alertSystem.setItems(leftItemId, rightItemId);
                alertSystem.setClosed(false);

                opCode = -1;
                return true;

                case 236:
                    int idToUpdate = inStream.readInt();
                    int childId = inStream.readShort() & 0xFFFF;
                    int newIntId = inStream.readInt();
                    if (Widget.widgets[idToUpdate] == null) {
                        System.out.println(idToUpdate + " doesn't exist");
                    }
                    Widget.widgets[idToUpdate].children[childId] = newIntId;
                    opCode = -1;
                    return true;

                case 3:
                    gameframeHint = inStream.readUnsignedByte();
                    System.out.println("gameframe hint: " + gameframeHint);
                    opCode = -1;
                    return true;

                case 5:
                    int opcode = inStream.readUnsignedByte();
                    int time = inStream.readUShort();
                    CombatOverlays.add(opcode, time);
                    opCode = -1;
                    return true;

                case 150:
                    int rsinterfaceId = inStream.readInt();
                    int npcId = inStream.readInt();
                    int modelZoom = inStream.readInt();
                    int animation = inStream.readInt();
                    if (npcId != -1) {
                        Widget.get(rsinterfaceId).npcDisplay.definition = NpcDefinition.forID(npcId);
                    } else {
                        Widget.get(rsinterfaceId).npcDisplay.definition = null;
                    }
                    Widget.get(rsinterfaceId).modelZoom = modelZoom;
                    Widget.get(rsinterfaceId).npcAnimation = animation;

                    opCode = -1;
                    return true;

                case 152:
                    int rsinterfaceId2 = inStream.readInt();
                    int translateX = inStream.readSignedByte();
                    int translateY = inStream.readSignedByte();
                    Widget parent = Widget.get(Widget.get(rsinterfaceId2).parentID);
                    parent.resetChildCoordinates(rsinterfaceId2);
                    parent.translateChild(rsinterfaceId2, translateX, translateY);
                    opCode = -1;
                    return true;

                case 81:
                    updatePlayers(pktSize, inStream);
                    aBoolean1080 = false;
                    opCode = -1;
                    return true;

                case 176:
                    daysSinceRecovChange = inStream.method427();
                    unreadMessages = inStream.method435();
                    membersInt = inStream.readUnsignedByte();
                    anInt1193 = inStream.method440();
                    daysSinceLastLogin = inStream.readUShort();
                    if (anInt1193 != 0 && openInterfaceID == -1) {
                        Signlink.dnslookup(TextClass.method586(anInt1193));
                        closeInterfaces();
                        char c = '\u028A';
                        if (daysSinceRecovChange != 201 || membersInt == 1)
                            c = '\u028F';
                        reportAbuseInput = "";
                        canMute = false;
                        for (int k9 = 0; k9 < Widget.widgets.length; k9++) {
                            if (Widget.widgets[k9] == null || Widget.widgets[k9].contentType != c)
                                continue;
                            openInterfaceID = Widget.widgets[k9].parentID;

                        }
                    }
                    opCode = -1;
                    return true;

                case 64:
                    localX = inStream.method427();
                    localY = inStream.readUByteS();
                    for (int j = localX; j < localX + 8; j++) {
                        for (int l9 = localY; l9 < localY + 8; l9++)
                            if (groundArray[plane][j][l9] != null) {
                                groundArray[plane][j][l9] = null;
                                spawnGroundItem(j, l9);
                            }
                    }
                    for (TemporaryObject temporaryObject = (TemporaryObject) aClass19_1179
                            .reverseGetFirst(); temporaryObject != null; temporaryObject = (TemporaryObject) aClass19_1179
                            .reverseGetNext())
                        if (temporaryObject.anInt1297 >= localX && temporaryObject.anInt1297 < localX + 8
                                && temporaryObject.anInt1298 >= localY && temporaryObject.anInt1298 < localY + 8
                                && temporaryObject.anInt1295 == plane)
                            temporaryObject.anInt1294 = 0;
                    opCode = -1;
                    return true;

                case 185:
                    int k = inStream.method436();
                    Widget.widgets[k].mediaType = 3;
                    if (myPlayer.npcDefinition == null)
                        Widget.widgets[k].mediaID = (myPlayer.appearanceColor[0] << 25)
                                + (myPlayer.appearanceColor[4] << 20) + (myPlayer.equipment[0] << 15)
                                + (myPlayer.equipment[8] << 10) + (myPlayer.equipment[11] << 5) + myPlayer.equipment[1];
                    else
                        Widget.widgets[k].mediaID = (int) (0x12345678L + myPlayer.npcDefinition.id);
                    opCode = -1;
                    return true;

                /* Clan chat packet */
                case 217:
                    try {
                        name = inStream.readString();
                        message = inStream.readString();
                        clanname = inStream.readString();
                        rights = inStream.readUShort();
                        String crown = "";
                        if (rights > 0) {
                            crown = "@cr" + rights + "@";
                        }
                        pushMessage(message, 16, crown + name);
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                    opCode = -1;
                    return true;

                case 107:
                    faceNorth();
                    oriented = false;
                    for (int l = 0; l < 5; l++)
                        aBooleanArray876[l] = false;
                    opCode = -1;
                    return true;

                case 72:
                    int i1 = inStream.readLEUShort();
                    Widget class9 = Widget.widgets[i1];
                    for (int k15 = 0; k15 < class9.inv.length; k15++) {
                        class9.inv[k15] = -1;
                        class9.inv[k15] = 0;
                    }
                    Interface.containerUpdated(i1);
                    opCode = -1;
                    return true;

                case 214:
                    ignoreCount = pktSize / Long.BYTES;
                    for (int i2 = 0; i2 < ignoreCount; i2++) {
                        ignoreListAsLongs[i2] = inStream.readQWord();
                    }
                    opCode = -1;
                    return true;

                case 134:
                    int k1 = inStream.readUnsignedByte();
                    int i10 = inStream.method439();
                    int l15 = inStream.readUShort();
                    inStream.readUShort();
                    currentExp[k1] = i10;
                    currentStats[k1] = l15;
                    maxStats[k1] = 1;
                    for (int k20 = 0; k20 < 98; k20++)
                        if (i10 >= experienceForLevels[k20])
                            maxStats[k1] = k20 + 2;
                    opCode = -1;
                    return true;

                case 71:
                    int l1 = inStream.readUShort();
                    int j10 = inStream.readUByteA();
                    if (l1 == 65535)
                        l1 = -1;
                    tabInterfaceIDs[j10] = l1;
                    tabAreaAltered = true;
                    opCode = -1;
                    return true;

                case 74:
                    int i2 = inStream.readLEUShort();
                    if (i2 == 65535)
                        i2 = -1;
                    if (i2 != currentSong && musicEnabled && !lowMem && prevSong == 0) {
                        nextSong = i2;
                        songChanging = true;
                        onDemandFetcher.method558(2, nextSong);
                    }
                    currentSong = i2;
                    opCode = -1;
                    return true;

                case 121:
                    int j2 = inStream.method436();
                    int k10 = inStream.method435();
                    if (musicEnabled && !lowMem) {
                        nextSong = j2;
                        songChanging = false;
                        onDemandFetcher.method558(2, nextSong);
                        prevSong = k10;
                    }
                    opCode = -1;
                    return true;

                case 109:
                    resetLogout();
                    opCode = -1;
                    return false;

                case 70:
                    int k2 = inStream.readSignedWord();
                    int l10 = inStream.method437();
                    int i16 = inStream.readLEUShort();
                    Widget class9_5 = Widget.widgets[i16];
                    class9_5.xOffset = k2;
                    class9_5.yOffset = l10;
                    opCode = -1;
                    return true;

                case 190:// XXX custom special bar packet
                    int specialAmount = inStream.readUnsignedByte();
                    int barId = inStream.readUShort();
                    int specialBarString = inStream.readUShort();
                    boolean activated = inStream.readUnsignedByte() == 1;

                    //	 gameframe.specialOrb = specialAmount;

                    Widget.widgets[specialBarString].message = (activated ? "@yel@" : "@bla@") + "Special Attack ("
                            + specialAmount + "%)";

                    int specialCheck = 10;
                    int specialCheckAmount = specialAmount / 10;
                    for (int i23 = 0; i23 < 10; i23++) {
                        Widget class9_78 = Widget.widgets[--barId];
                        class9_78.xOffset = specialCheckAmount >= specialCheck ? 500 : 0;
                        class9_78.yOffset = 0;
                        specialCheck--;
                    }

                    opCode = -1;
                    return true;

                case 191:
                    int[] bonuses = new int[18];
                    for (int i23 = 0; i23 < bonuses.length; i23++) {
                        bonuses[i23] = inStream.readUnsignedByte();
                    }

                    String[][] bonusStrings = {{"1675", "Stab"}, {"1676", "Slash"}, {"1677", "Crush"},
                            {"1678", "Magic"}, {"1679", "Range"}, {"1680", "Stab"}, {"1681", "Slash"},
                            {"1682", "Crush"}, {"1683", "Magic"}, {"1684", "Range"}, {"16522", "Summoning"},
                            {"16523", "Absorb Melee"}, {"16524", "Absorb Magic"}, {"16525", "Absorb Ranged"},
                            {"1686", "Strength"}, {"16526", "Ranged Strength"}, {"1687", "Prayer"},
                            {"16527", "Magic Damage"}};

                    for (int i23 = 0; i23 < bonuses.length; i23++) {
                        Widget.widgets[Integer.parseInt(bonusStrings[i23][0])].message = bonusStrings[i23][1] + ": "
                                + (bonuses[i23] > 0 ? "+" : "") + bonuses[i23];
                    }
                    opCode = -1;
                    return true;

                case 192:
                    int intId = inStream.readShort();
                    int npcOnInterfaceId = inStream.readShort();
                    int adjustedZoom = inStream.readShort();
                    Widget npcOnInterface = Widget.widgets[intId];
                    System.out.println("Npc on int: " + npcOnInterface + " | " + intId);

                    npcOnInterface.npcDisplay = new Npc();
                    npcOnInterface.npcDisplay.definition = NpcDefinition.forID(npcOnInterfaceId);
                    if (adjustedZoom > 999) {
                        npcOnInterface.modelZoom = adjustedZoom;
                    } else {
                        npcOnInterface.modelZoom = 1400;
                    }
                    opCode = -1;
                    return true;

                case 73:
                case 241:
                    int localX = anInt1069;
                    int localY = anInt1070;
                    if (opCode == 73) {
                        localX = mapX = inStream.method435();
                        localY = mapY = inStream.readUShort();
                        dynamicMap = false;
                    }
                    if (opCode == 241) {
                        localY = inStream.readUShort();
                        for (int z = 0; z < 4; z++) {
                            for (int x = 0; x < 13; x++) {
                                for (int y = 0; y < 13; y++) {
                                    boolean active = inStream.readUnsignedByte() == 1;
                                    if (active)
                                        anIntArrayArrayArray1129[z][x][y] = inStream.readInt();
                                    else
                                        anIntArrayArrayArray1129[z][x][y] = -1;
                                }
                            }
                        }
                        localX = inStream.readUShort();
                        dynamicMap = true;
                    }
                    if (opCode != 241 && anInt1069 == localX && anInt1070 == localY && loadingStage == 2) {
                        opCode = -1;
                        return true;
                    }
                    anInt1069 = localX;
                    anInt1070 = localY;
                    baseX = (anInt1069 - 6) * 8;
                    baseY = (anInt1070 - 6) * 8;
                    aBoolean1141 = (anInt1069 / 8 == 48 || anInt1069 / 8 == 49) && anInt1070 / 8 == 48;
                    if (anInt1069 / 8 == 48 && anInt1070 / 8 == 148)
                        aBoolean1141 = true;
                    loadingStage = 1;
                    aLong824 = System.currentTimeMillis();
                    titleScreenImageProducer.initDrawingArea();
                    drawLoadingMessages(1, "Loading - please wait.", null);
                    titleScreenImageProducer.drawGraphics(frameMode == ScreenMode.FIXED ? 4 : 0,
                            super.graphics,
                            frameMode == ScreenMode.FIXED ? 4 : 0);
                    if (opCode == 73) {
                        int k16 = 0;
                        for (int i21 = (anInt1069 - 6) / 8; i21 <= (anInt1069 + 6) / 8; i21++) {
                            for (int k23 = (anInt1070 - 6) / 8; k23 <= (anInt1070 + 6) / 8; k23++)
                                k16++;
                        }
                        aByteArrayArray1183 = new byte[k16][];
                        aByteArrayArray1247 = new byte[k16][];
                        anIntArray1234 = new int[k16];
                        anIntArray1235 = new int[k16];
                        anIntArray1236 = new int[k16];
                        k16 = 0;
                        for (int l23 = (anInt1069 - 6) / 8; l23 <= (anInt1069 + 6) / 8; l23++) {
                            for (int j26 = (anInt1070 - 6) / 8; j26 <= (anInt1070 + 6) / 8; j26++) {
                                anIntArray1234[k16] = (l23 << 8) + j26;
                                if (aBoolean1141
                                        && (j26 == 49 || j26 == 149 || j26 == 147 || l23 == 50 || l23 == 49 && j26 == 47)) {
                                    anIntArray1235[k16] = -1;
                                    anIntArray1236[k16] = -1;
                                    k16++;
                                } else {
                                    int k28 = anIntArray1235[k16] = onDemandFetcher.method562(0,
                                            j26,
                                            l23);
                                    if (k28 != -1) {
                                        onDemandFetcher.method558(onDemandFetcher.isOsrsMap(j26,
                                                l23) ? 8 : 3, k28);
                                    }

                                    int j30 = anIntArray1236[k16] = onDemandFetcher.method562(1,
                                            j26,
                                            l23);
                                    if (j30 != -1) {
                                        onDemandFetcher.method558(onDemandFetcher.isOsrsMap(j26,
                                                l23) ? 8 : 3, j30);
                                    }
                                    k16++;
                                }
                            }
                        }
                    }
                    if (opCode == 241) {
                        int l16 = 0;
                        int ai[] = new int[676];
                        for (int i24 = 0; i24 < 4; i24++) {
                            for (int k26 = 0; k26 < 13; k26++) {
                                for (int l28 = 0; l28 < 13; l28++) {
                                    int k30 = anIntArrayArrayArray1129[i24][k26][l28];
                                    if (k30 != -1) {
                                        int k31 = k30 >> 14 & 0x3ff;
                                        int i32 = k30 >> 3 & 0x7ff;
                                        int k32 = (k31 / 8 << 8) + i32 / 8;
                                        for (int j33 = 0; j33 < l16; j33++) {
                                            if (ai[j33] != k32)
                                                continue;
                                            k32 = -1;

                                        }
                                        if (k32 != -1)
                                            ai[l16++] = k32;
                                    }
                                }
                            }
                        }
                        aByteArrayArray1183 = new byte[l16][];
                        aByteArrayArray1247 = new byte[l16][];
                        anIntArray1234 = new int[l16];
                        anIntArray1235 = new int[l16];
                        anIntArray1236 = new int[l16];
                        for (int l26 = 0; l26 < l16; l26++) {
                            int i29 = anIntArray1234[l26] = ai[l26];
                            int l30 = i29 >> 8 & 0xff;
                            int l31 = i29 & 0xff;
                            int j32 = anIntArray1235[l26] = onDemandFetcher.method562(0, l31, l30);
                            if (j32 != -1)
                                onDemandFetcher.method558(onDemandFetcher.isOsrsMap(l31,
                                        l30) ? 8 : 3, j32);
                            int i33 = anIntArray1236[l26] = onDemandFetcher.method562(1, l31, l30);
                            if (i33 != -1)
                                onDemandFetcher.method558(onDemandFetcher.isOsrsMap(l31,
                                        l30) ? 8 : 3, i33);
                        }
                    }
                    int i17 = baseX - anInt1036;
                    int j21 = baseY - anInt1037;
                    anInt1036 = baseX;
                    anInt1037 = baseY;
                    for (int j24 = 0; j24 < 16384; j24++) {
                        Npc npc = npcArray[j24];
                        if (npc != null) {
                            for (int j29 = 0; j29 < 10; j29++) {
                                npc.smallX[j29] -= i17;
                                npc.smallY[j29] -= j21;
                            }
                            npc.x -= i17 * 128;
                            npc.y -= j21 * 128;
                        }
                    }
                    for (int i27 = 0; i27 < maxPlayers; i27++) {
                        Player player = playerArray[i27];
                        if (player != null) {
                            for (int i31 = 0; i31 < 10; i31++) {
                                player.smallX[i31] -= i17;
                                player.smallY[i31] -= j21;
                            }
                            player.x -= i17 * 128;
                            player.y -= j21 * 128;
                        }
                    }
                    aBoolean1080 = true;
                    byte byte1 = 0;
                    byte byte2 = 104;
                    byte byte3 = 1;
                    if (i17 < 0) {
                        byte1 = 103;
                        byte2 = -1;
                        byte3 = -1;
                    }
                    byte byte4 = 0;
                    byte byte5 = 104;
                    byte byte6 = 1;
                    if (j21 < 0) {
                        byte4 = 103;
                        byte5 = -1;
                        byte6 = -1;
                    }
                    for (int k33 = byte1; k33 != byte2; k33 += byte3) {
                        for (int l33 = byte4; l33 != byte5; l33 += byte6) {
                            int i34 = k33 + i17;
                            int j34 = l33 + j21;
                            for (int k34 = 0; k34 < 4; k34++)
                                if (i34 >= 0 && j34 >= 0 && i34 < 104 && j34 < 104)
                                    groundArray[k34][k33][l33] = groundArray[k34][i34][j34];
                                else
                                    groundArray[k34][k33][l33] = null;
                        }
                    }
                    for (TemporaryObject temporaryObject = (TemporaryObject) aClass19_1179
                            .reverseGetFirst(); temporaryObject != null; temporaryObject = (TemporaryObject) aClass19_1179
                            .reverseGetNext()) {
                        temporaryObject.anInt1297 -= i17;
                        temporaryObject.anInt1298 -= j21;
                        if (temporaryObject.anInt1297 < 0 || temporaryObject.anInt1298 < 0
                                || temporaryObject.anInt1297 >= 104 || temporaryObject.anInt1298 >= 104)
                            temporaryObject.unlink();
                    }
                    if (destX != 0) {
                        destX -= i17;
                        destY -= j21;
                    }
                    oriented = false;
                    opCode = -1;
                    return true;

                case 203:
                    int progressBarIntId = inStream.readShort();
                    int progress = inStream.readUnsignedByte();
                    Widget.widgets[progressBarIntId].progress = progress;
                    
                    opCode = -1;
                    return true;

                case 225:
                    int widgetId = inStream.readShort();
                    WheelOfFortune wheel = Widget.widgets[widgetId].wheel;
                    byte idx = inStream.readSignedByte();
                    byte len = inStream.readSignedByte();
                    int[] items = new int[len];
                    for (int j = 0; j < len; j++) {
                        items[j] = inStream.readShort();
                    }
                    // System.out.println("Received items: " + Arrays.toString(items) + " | " + index);
                    wheel.setItems(items);
                    wheel.setIndex(idx);
                    wheel.init();
                    opCode = -1;
                    return true;

                case 231:
                    int modelComponentId = inStream.readShort();
                    int itm = inStream.readShort();
                    Widget.widgets[modelComponentId].mediaID = itm;
                    opCode = -1;
                    return true;

                case 232:
                    int componentId = inStream.readShort();
                    boolean visible = inStream.readSignedByte() == 1;
                    Widget.widgets[componentId].setVisible(visible);
                    opCode = -1;
                    return true;

                case 208:
                    int interfaceId = inStream.readUShort();
                    boolean open = inStream.readUnsignedByte() == 1;

                    // We're closing the interface
                    if (!open) {
                        if (walkableInterfaces.contains(interfaceId)) {
                            walkableInterfaces.remove(walkableInterfaces.indexOf(interfaceId));
                        }
                        opCode = -1;
                        return true;
                    }

                    // We're opening the interface
                    Widget inter = Widget.widgets[interfaceId];
                    if (inter == null || inter.children == null) {
                        System.err.println("method60 (packet 208) null interface: " + interfaceId);
                    } else {
                        if (interfaceId >= 0) {
                            method60(interfaceId);
                        }
                        if (!walkableInterfaces.contains(interfaceId)) {
                            walkableInterfaces.add(interfaceId);
                        }
                    }

                    opCode = -1;
                    return true;

                case 209:
                    walkableInterfaces.clear();
                    opCode = -1;
                    return true;

                case 99:
                    // 0 = default, no minimap changes
                    // 1 = disable clicking on the minimap
                    // 2 = black out minimap and disable clicking
                    // 3 = black out minimap in fixed, if in resize, minimap and orbs are removed
                    // (clicking is also disabled)
                    anInt1021 = inStream.readUnsignedByte();
                    opCode = -1;
                    return true;

                case 51:/// XXX: custom packet for coin pouch - Michael
                    coinsInPouch = inStream.readQWord();
                    lastCoinsInPouchChange = System.currentTimeMillis();
                    opCode = -1;
                    return true;

                case 175:
                    int soundId175 = inStream.readWordBigEndian();
                    int loop175 = inStream.readSignedByte();
                    int delay175 = inStream.readShort();

                 //   System.out.println("Sound packet 175 received: id=" + soundId175 + ", loop=" + loop175 + ", delay=" + delay175);

                    if (aBoolean848 && !lowMem && anInt1062 < 50) {
                        if (soundId175 >= 0 && soundId175 < Sounds.anIntArray326.length) {
                            anIntArray1207[anInt1062] = soundId175;
                            anIntArray1241[anInt1062] = loop175;
                            anIntArray1250[anInt1062] = delay175 + Sounds.anIntArray326[soundId175];
                            anInt1062++;
                        } else {
                        //    System.out.println("Invalid sound id on 175: " + soundId175);
                        }
                    }

                    opCode = -1;
                    return true;

                case 127:/// XXX: ruse packet
                    myPrivilege = inStream.readUnsignedByte();
                    opCode = -1;
                    return true;

                case 29:/// XXX: ruse packet
                    shadowDestination = inStream.readUnsignedByte();
                    opCode = -1;
                    return true;

                case 27:/// XXX: ruse packet
                    /*
                     * inputTitle = new String(inStream.readString()); showInput = false;
                     * inputDialogState = 1; if(!getOption("save_input")) { amountOrNameInput = "";
                     * }
                     */

                    /*
                     *
                     *
                     * amountOrNameInput = "";
                     *
                     * pktType = -1;
                     */
                    inputTitle = new String(inStream.readString());
                    messagePromptRaised = false;
                    inputDialogState = 1;
                    amountOrNameInput = "";
                    inputTaken = true;
                    opCode = -1;
                    return true;

                case 88:/// XXX: ruse packet
                    int xface = inStream.readSignedWord();
                    int yface = inStream.readSignedWord();
                    int npcindex = inStream.ig2();
                    if (npcindex < npcArray.length) {
                        Npc npc = npcArray[npcindex];
                        if (npc != null) {
                            npc.anInt1538 = xface;
                            npc.anInt1539 = yface;
                        }
                    }
                    opCode = -1;
                    return true;

                case 123:/// XXX: ruse packet
                    /* sendConsoleMessage( */
                    inStream.readString()/* , false) */;
                    opCode = -1;
                    return true;

                case 75:
                    int j3 = inStream.method436();
                    int j11 = inStream.method436();
                    Widget inter2 = Widget.widgets[j11];
                    if (inter2 != null) {
                        inter2.mediaType = 2;
                        inter2.mediaID = j3;
                        inter2.osrsMedia = NpcDefinition.forID(j3).oldschool;
                    } else {
                        System.err.println("Null media container (packet 75): " + j11);
                    }
                    opCode = -1;
                    return true;

                case 114:
                    anInt1104 = inStream.readLEUShort() * 30;
                    opCode = -1;
                    return true;

                case 60:
                    this.localY = inStream.readUnsignedByte();
                    this.localX = inStream.method427();
                    while (inStream.position < pktSize) {
                        int k3 = inStream.readUnsignedByte();
                        method137(inStream, k3);
                    }
                    opCode = -1;
                    return true;

                case 35:
                    int l3 = inStream.readUnsignedByte();
                    int k11 = inStream.readUnsignedByte();
                    int j17 = inStream.readUnsignedByte();
                    int k21 = inStream.readUnsignedByte();
                    aBooleanArray876[l3] = true;
                    anIntArray873[l3] = k11;
                    anIntArray1203[l3] = j17;
                    anIntArray928[l3] = k21;
                    anIntArray1030[l3] = 0;
                    opCode = -1;
                    return true;

                case 174:
                    int soundId = inStream.readUShort();
                    int loop = inStream.readUnsignedByte();
                    int delay = inStream.readUShort();

                 //   System.out.println("Sound packet received: id=" + soundId + ", loop=" + loop + ", delay=" + delay
                    //        + ", soundEnabled=" + aBoolean848 + ", lowMem=" + lowMem + ", queue=" + anInt1062);

                    if (aBoolean848 && !lowMem && anInt1062 < 50) {
                        if (soundId >= 0 && soundId < Sounds.anIntArray326.length) {
                        //    System.out.println("Sound offset for " + soundId + " = " + Sounds.anIntArray326[soundId]);

                            anIntArray1207[anInt1062] = soundId;
                            anIntArray1241[anInt1062] = loop;
                            anIntArray1250[anInt1062] = delay + Sounds.anIntArray326[soundId];
                            anInt1062++;

                         //   System.out.println("Queued sound " + soundId + ", new queue size=" + anInt1062);
                        } else {
                         //   System.out.println("Invalid sound id received: " + soundId);
                        }
                    } else {
                       // System.out.println("Sound packet blocked by settings.");
                    }

                    opCode = -1;
                    return true;

                case 104:
                    int j4 = inStream.method427();
                    int i12 = inStream.readUByteA();
                    String s6 = inStream.readString();
                    if (j4 >= 1 && j4 <= 6) {
                        if (s6.equalsIgnoreCase("null"))
                            s6 = null;
                        atPlayerActions[j4 - 1] = s6;
                        atPlayerArray[j4 - 1] = i12 == 0;
                    }
                    opCode = -1;
                    return true;

                case 78:
                    destX = 0;
                    opCode = -1;
                    return true;

                case 253:
                    String s = inStream.readString();
                    if (s.endsWith(":tradereq:")) {
                        String s3 = s.substring(0, s.indexOf(":"));
                        long l17 = TextClass.longForName(s3);
                        boolean flag2 = false;
                        for (int j27 = 0; j27 < ignoreCount; j27++) {
                            if (ignoreListAsLongs[j27] != l17)
                                continue;
                            flag2 = true;

                        }
                        if (!flag2 && anInt1251 == 0)
                            pushMessage("wishes to trade with you.", 4, s3);
                    } else if (s.endsWith(":gamblereq:")) {
                        String s21 = s.substring(0, s.indexOf(":"));
                        long l21 = TextClass.longForName(s21);
                        boolean flag2 = false;
                        for (int j27 = 0; j27 < ignoreCount; j27++) {
                            if (ignoreListAsLongs[j27] != l21) {
                                continue;
                            }
                            flag2 = true;

                        }
                        if (!flag2 && s21.length() >= 2) {
                            pushMessage("wishes to gamble with you. Click here to accept the invitation.", 21, s21);
                        }
                    } else if (s.endsWith(":clan:")) {
                        String s4 = s.substring(0, s.indexOf(":"));
                        TextClass.longForName(s4);
                        pushMessage("Clan: ", 8, s4);
                    } else if (s.endsWith("#url#")) {
                        String link = s.substring(0, s.indexOf("#"));
                        pushMessage("Join us at: ", 9, link);
                    } else if (s.endsWith(":duelreq:")) {
                        String s4 = s.substring(0, s.indexOf(":"));
                        long l18 = TextClass.longForName(s4);
                        boolean flag3 = false;
                        for (int k27 = 0; k27 < ignoreCount; k27++) {
                            if (ignoreListAsLongs[k27] != l18)
                                continue;
                            flag3 = true;

                        }
                        if (!flag3 && anInt1251 == 0)
                            pushMessage("wishes to duel with you.", 8, s4);
                    } else if (s.endsWith(":chalreq:")) {
                        String s5 = s.substring(0, s.indexOf(":"));
                        long l19 = TextClass.longForName(s5);
                        boolean flag4 = false;
                        for (int l27 = 0; l27 < ignoreCount; l27++) {
                            if (ignoreListAsLongs[l27] != l19)
                                continue;
                            flag4 = true;

                        }
                        if (!flag4 && anInt1251 == 0) {
                            String s8 = s.substring(s.indexOf(":") + 1, s.length() - 9);
                            pushMessage(s8, 8, s5);
                        }
                    } else if (s.equalsIgnoreCase("@autocastoff")) {
                        setAutoCastOff();
                    } else {
                        boolean clan = s.startsWith("@clan:A@");
                        if (clan) {
                            s = s.substring(8, s.length());
                        }
                        pushMessage(s, clan ? 16 : 0, "");
                    }
                    opCode = -1;
                    return true;

                case 1:
                    for (int k4 = 0; k4 < playerArray.length; k4++)
                        if (playerArray[k4] != null)
                            playerArray[k4].forcedAnimationId = -1;
                    for (int j12 = 0; j12 < npcArray.length; j12++)
                        if (npcArray[j12] != null)
                            npcArray[j12].forcedAnimationId = -1;
                    opCode = -1;
                    return true;

                case 2:
                    newPlayer = inStream.readUnsignedByte() == 1;
                    opCode = -1;
                    return true;

                case 7:
                    int stage = inStream.readUnsignedByte();
                    screenFade.setStage(stage);
                    opCode = -1;
                    return true;

                case 9:
                    CombatOverlays.forcedCombatantIndex = inStream.readUShort();
                    CombatOverlays.forcedCurrentHealth = inStream.readInt();
                    CombatOverlays.forcedMaxHealth = inStream.readInt();
                    CombatOverlays.updateRequired = true;
                    opCode = -1;
                    return true;

                case 6:
                    clientCommandsEnabled = !clientCommandsEnabled;
                    pushMessage("Client commands have been " + (clientCommandsEnabled ? "enabled" : "disabled") + ".",
                            0,
                            "");
                    opCode = -1;
                    return true;

                case 50:
                    long l4 = inStream.readQWord();
                    int i18 = inStream.readUnsignedByte();
                    String s7 = TextClass.fixName(TextClass.nameForLong(l4));
                    for (int k24 = 0; k24 < friendsCount; k24++) {
                        if (l4 != friendsListAsLongs[k24])
                            continue;
                        if (friendsNodeIDs[k24] != i18) {
                            friendsNodeIDs[k24] = i18;
                            if (unknownInt10 != -1) {
                                if (i18 >= 2) {
                                    pushMessage(s7 + " has logged in.", 5, "");
                                }
                                if (i18 <= 1) {
                                    pushMessage(s7 + " has logged out.", 5, "");
                                }
                            }
                        }
                        s7 = null;

                    }
                    if (s7 != null && friendsCount < 200) {
                        friendsListAsLongs[friendsCount] = l4;
                        friendsList[friendsCount] = s7;
                        friendsNodeIDs[friendsCount] = i18;
                        friendsCount++;
                    }
                    for (boolean flag6 = false; !flag6; ) {
                        flag6 = true;
                        for (int k29 = 0; k29 < friendsCount - 1; k29++)
                            if (friendsNodeIDs[k29] != nodeID && friendsNodeIDs[k29 + 1] == nodeID
                                    || friendsNodeIDs[k29] == 0 && friendsNodeIDs[k29 + 1] != 0) {
                                int j31 = friendsNodeIDs[k29];
                                friendsNodeIDs[k29] = friendsNodeIDs[k29 + 1];
                                friendsNodeIDs[k29 + 1] = j31;
                                String s10 = friendsList[k29];
                                friendsList[k29] = friendsList[k29 + 1];
                                friendsList[k29 + 1] = s10;
                                long l32 = friendsListAsLongs[k29];
                                friendsListAsLongs[k29] = friendsListAsLongs[k29 + 1];
                                friendsListAsLongs[k29 + 1] = l32;
                                flag6 = false;
                            }
                    }
                    opCode = -1;
                    return true;

                case 110:
                    if (tabID == 12) {
                    }
                    energy = inStream.readUnsignedByte();
                    opCode = -1;
                    return true;

                case 254:
                    anInt855 = inStream.readUnsignedByte();
                    if (anInt855 == 1)
                        anInt1222 = inStream.readUShort();
                    if (anInt855 >= 2 && anInt855 <= 6) {
                        if (anInt855 == 2) {
                            anInt937 = 64;
                            anInt938 = 64;
                        }
                        if (anInt855 == 3) {
                            anInt937 = 0;
                            anInt938 = 64;
                        }
                        if (anInt855 == 4) {
                            anInt937 = 128;
                            anInt938 = 64;
                        }
                        if (anInt855 == 5) {
                            anInt937 = 64;
                            anInt938 = 0;
                        }
                        if (anInt855 == 6) {
                            anInt937 = 64;
                            anInt938 = 128;
                        }
                        anInt855 = 2;
                        anInt934 = inStream.readUShort();
                        anInt935 = inStream.readUShort();
                        anInt936 = inStream.readUnsignedByte();
                    }
                    if (anInt855 == 10)
                        anInt933 = inStream.readUShort();
                    opCode = -1;
                    return true;

                case 248:
                    int i5 = inStream.method435();
                    int k12 = inStream.readUShort();
                    clearChatboxWidgets();
                    resetInputDialogueState();
                    openInterfaceID = i5;
                    invOverlayInterfaceID = k12;
                    tabAreaAltered = true;
                    opCode = -1;
                    return true;

                case 79:
                    int j5 = inStream.readLEUShort();
                    int l12 = inStream.method435();
                    Widget class9_3 = Widget.widgets[j5];
                    if (class9_3 != null && class9_3.type == 0) {
                        if (l12 < 0)
                            l12 = 0;
                        if (l12 > class9_3.scrollMax - class9_3.height)
                            l12 = class9_3.scrollMax - class9_3.height;
                        class9_3.scrollPosition = l12;
                    }
                    opCode = -1;
                    return true;

                case 68:
                    for (int k5 = 0; k5 < settings.length; k5++)
                        if (settings[k5] != anIntArray1045[k5]) {
                            settings[k5] = anIntArray1045[k5];
                            method33(k5);
                        }
                    opCode = -1;
                    return true;

                case 196:
                    long l5 = inStream.readQWord();
                    int l21 = inStream.readUnsignedByte();
                    final int amountOfCrowns = inStream.readUnsignedByte();

                    List<Integer> crowns = new ArrayList<>();

                    if (amountOfCrowns > 0) {
                        for (int crownCounter = 0; crownCounter < amountOfCrowns; crownCounter++) {
                            crowns.add(inStream.readUnsignedByte());
                        }
                    }
                    boolean flag5 = false;
                    if (l21 <= 1) {
                        for (int l29 = 0; l29 < ignoreCount; l29++) {
                            if (ignoreListAsLongs[l29] != l5)
                                continue;
                            flag5 = true;

                        }
                    }
                    if (!flag5 && anInt1251 == 0)
                        try {
                            anInt1169 = (anInt1169 + 1) % 100;

                            String s9 = TextInput.method525(pktSize - (10 + amountOfCrowns),
                                    inStream);

                            if (l21 > 0) {
                                StringBuilder sb = new StringBuilder();

                                crowns.forEach(crown -> sb.append(String.format("@cr%s@",
                                        crown + 1)));
                                pushMessage(s9,
                                        7,
                                        sb.toString() + TextClass.fixName(TextClass.nameForLong(l5)));
                            } else {
                                pushMessage(s9, 3, TextClass.fixName(TextClass.nameForLong(l5)));
                            }
                        } catch (Exception exception1) {
                            Signlink.reporterror("cde1");
                        }
                    opCode = -1;
                    return true;

                case 85:
                    this.localY = inStream.method427();
                    this.localX = inStream.method427();
                    opCode = -1;
                    return true;

                case 24:
                    anInt1054 = inStream.readUByteS();
                    if (anInt1054 == tabID) {
                        if (anInt1054 == 3)
                            tabID = 1;
                        else
                            tabID = 3;
                    }
                    opCode = -1;
                    return true;

                case 246:
                    int i6 = inStream.readLEUShort();
                    int i13 = inStream.readUShort();
                    int k18 = inStream.readUShort();
                    if (k18 == 65535) {
                        Widget.widgets[i6].mediaType = 0;
                        opCode = -1;
                        return true;
                    } else {
                        ItemDefinition itemDef = ItemDefinition.forID(k18);
                        Widget.widgets[i6].mediaType = 4;
                        Widget.widgets[i6].mediaID = k18;
                        Widget.widgets[i6].modelRotation1 = itemDef.spritePitch;
                        Widget.widgets[i6].modelRotation2 = itemDef.spriteRoll;
                        Widget.widgets[i6].modelZoom = (itemDef.spriteScale * 100) / i13;
                        opCode = -1;
                        return true;
                    }

                case 172:
                    interfaceId = inStream.readInt();
                    int scrollSize = inStream.readUShort();
                    if (interfaceId < 0 || interfaceId >= Widget.widgets.length) {
                        opCode = -1;
                        return true;
                    }
                    Widget.widgets[interfaceId].scrollMax = scrollSize;
                    opCode = -1;
                    return true;

                case 171:
                    int abyte01 = inStream.readUnsignedByte();
                    boolean flag1 = abyte01 == 1;
                    int j13 = inStream.readUShort();
                    try {
                        Widget.widgets[j13].isMouseoverTriggered = flag1;
                        Widget.widgets[j13].hidden = flag1;
                    } catch (Exception cause) {
                        System.out.println("Unable to toggle state for interface: " + j13);
                    }
                    opCode = -1;
                    return true;

                case 142:
                    int j6 = inStream.readLEUShort();
                    method60(j6);
                    clearChatboxWidgets();
                    resetInputDialogueState();
                    clearTopLevelWidgets();
                    invOverlayInterfaceID = j6;
                    tabAreaAltered = true;
                    opCode = -1;
                    return true;

                case 126:
                    String text = inStream.readString();
                    int frame = inStream.readInt();
                    // System.out.println("Frame = " + frame);
                    if (frame == 5385 && text.equals("scrollreset")) {
                        Widget.widgets[5385].scrollPosition = 0;
                        opCode = -1;
                        return true;
                    }
                    if (frame == 29450) {
                        if (text.contains("Owner:")) {
                            try {
                                clanchatOwner = text.substring(7);
                                if (clanchatOwner == "N/A") {
                                    clanchatOwner = null;
                                }
                            } catch (Exception e) {
                                clanchatOwner = null;
                            }
                        }
                    }
                    if (text.startsWith("<font=")) {
                        int font = Integer.parseInt(text.substring(6, 7));
                        TextDrawingArea fonts[] = {smallText, regularText, boldText, aTextDrawingArea_1273};
                        Widget.widgets[frame].textDrawingAreas = fonts[font];
                        text = text.substring(8);
                    } else if (text.startsWith("[SUMMO")) {
                        // hasFamiliar = Boolean.parseBoolean(text.substring(6));
                        opCode = -1;
                        return true;
                    } else if (text.startsWith("[UPDATEEREPORT")) {
                        // reportBox2Selected =
                        // text.equalsIgnoreCase("[UPDATEEREPORT 2]");
                        opCode = -1;
                        return true;
                    } else if (text.equals("[BUGREPORT]")) {
                        closeInterfaces();
                        reportAbuseInput = "";
                        // reasonForReport = "";
                        // playerReporting = "Bug";
                        canMute = false;
                        sendPacket185(9999);
                        // reportBox2Selected = true;
                        opCode = -1;
                        return true;
                    } else if (text.equals("[CLOSEMENU]") && frame == 0) {
                        menuOpen = false;
                        opCode = -1;
                        return true;
                    }
                    if (frame == 1 || text.startsWith("https://") || text.startsWith("http://")
                            || text.startsWith("www.")) {
                        launchURL(text);
                        opCode = -1;
                        return true;
                    }
                    if (text.startsWith("[REG]")) {
                        text = text.substring(4);
                        Widget.widgets[frame + 20000].disabledSprite = Widget.widgets[frame + 20000].savedSprite[0];
                        updateStrings(text, frame);
                        sendFrame126(text, frame);
                        opCode = -1;
                        return true;
                    }
                    if (text.startsWith("[OWN]")) {
                        text = text.substring(4);
                        Widget.widgets[frame + 20000].disabledSprite = Widget.widgets[frame + 20000].savedSprite[1];
                        updateStrings(text, frame);
                        sendFrame126(text, frame);
                        opCode = -1;
                        return true;
                    }
                    if (text.startsWith("[MOD]")) {
                        text = text.substring(4);
                        Widget.widgets[frame + 20000].disabledSprite = Widget.widgets[frame + 20000].savedSprite[2];
                        updateStrings(text, frame);
                        sendFrame126(text, frame);
                        opCode = -1;
                        return true;
                    }
                    if (text.startsWith("[REC]")) {
                        text = text.substring(4);
                        Widget.widgets[frame + 20000].disabledSprite = Widget.widgets[frame + 20000].savedSprite[3];
                        updateStrings(text, frame);
                        sendFrame126(text, frame);
                        opCode = -1;
                        return true;
                    }
                    if (text.startsWith("[COR]")) {
                        text = text.substring(4);
                        Widget.widgets[frame + 20000].disabledSprite = Widget.widgets[frame + 20000].savedSprite[4];
                        updateStrings(text, frame);
                        sendFrame126(text, frame);
                        opCode = -1;
                        return true;
                    }
                    if (text.startsWith("[SER]")) {
                        text = text.substring(4);
                        Widget.widgets[frame + 20000].disabledSprite = Widget.widgets[frame + 20000].savedSprite[5];
                        updateStrings(text, frame);
                        sendFrame126(text, frame);
                        opCode = -1;
                        return true;
                    }
                    if (text.startsWith("[LIE]")) {
                        text = text.substring(4);
                        Widget.widgets[frame + 20000].disabledSprite = Widget.widgets[frame + 20000].savedSprite[6];
                        updateStrings(text, frame);
                        sendFrame126(text, frame);
                        opCode = -1;
                        return true;
                    }
                    if (text.startsWith("[BER]")) {
                        text = text.substring(4);
                        Widget.widgets[frame + 20000].disabledSprite = Widget.widgets[frame + 20000].savedSprite[7];
                        updateStrings(text, frame);
                        sendFrame126(text, frame);
                        opCode = -1;
                        return true;
                    }
                    if (text.startsWith("[VR]")) {
                        text = text.substring(3);
                        Widget.widgets[frame + 20000].disabledSprite = Widget.widgets[frame + 20000].savedSprite[8];
                        updateStrings(text, frame);
                        sendFrame126(text, frame);
                        opCode = -1;
                        return true;
                    }
                    if (text.startsWith("[FRI]")) {
                        text = text.substring(4);
                        Widget.widgets[frame + 20000].disabledSprite = Widget.widgets[frame + 20000].savedSprite[9];
                        updateStrings(text, frame);
                        sendFrame126(text, frame);
                        opCode = -1;
                        return true;
                    }
                    if (frame == 47997) {
                        Recruits = "";
                        Recruits = text;
                        opCode = -1;
                        return true;
                    }
                    if (frame == 47996) {
                        Corporals = "";
                        Corporals = text;
                        opCode = -1;
                        return true;
                    }
                    if (frame == 47995) {
                        Sergeants = "";
                        Sergeants = text;
                        opCode = -1;
                        return true;
                    }
                    if (frame == 47994) {
                        Lieutenants = "";
                        Lieutenants = text;
                        opCode = -1;
                        return true;
                    }
                    if (frame == 47993) {
                        Captains = "";
                        Captains = text;
                        opCode = -1;
                        return true;
                    }
                    if (frame == 47992) {
                        Generals = "";
                        Generals = text;
                        opCode = -1;
                        return true;
                    }
                    if (text.startsWith("[UPDATE]")) {
                        int slot = 44001;
                        for (int a = 0; a < friendsCount; a++) {
                            if (isRecruit("" + friendsList[a] + ""))
                                sendFrame126("Recruit", slot + 800);
                            else if (isCorporal("" + friendsList[a] + ""))
                                sendFrame126("Corporal", slot + 800);
                            else if (isSergeant("" + friendsList[a] + ""))
                                sendFrame126("Sergeant", slot + 800);
                            else if (isLieutenant("" + friendsList[a] + ""))
                                sendFrame126("Lieutenant", slot + 800);
                            else if (isCaptain("" + friendsList[a] + ""))
                                sendFrame126("Captain", slot + 800);
                            else if (isGeneral("" + friendsList[a] + ""))
                                sendFrame126("General", slot + 800);
                            else
                                sendFrame126("Not ranked", slot + 800);
                            sendFrame126(friendsList[a], slot);
                            slot++;
                        }
                        opCode = -1;
                        return true;
                    }
                    if (text.startsWith("[FI]")) {
                        // text = text.substring(4);
                        // otherPlayerId = Integer.parseInt(text);
                        opCode = -1;
                        return true;
                    }
                  /*  if (frame == 57025) {
                        inputTaken = true;
                        inputDialogState = 0;
                        messagePromptRaised = true;
                        promptInput = text;
                        friendsListAction = 1;
                        aString1121 = "Enter name of player to add to friends list";
                        opCode = -1;
                        return true;
                    } else if (frame == 57028) {
                        inputTaken = true;
                        inputDialogState = 0;
                        messagePromptRaised = true;
                        promptInput = text;
                        friendsListAction = 4;
                        aString1121 = "Enter name of player to add to ignore list";
                    }*/
                    updateStrings(text, frame);
                    sendFrame126(text, frame);
                    opCode = -1;
                    return true;

                case 206:
                    publicChatMode = inStream.readUnsignedByte();
                    privateChatMode = inStream.readUnsignedByte();
                    tradeMode = inStream.readUnsignedByte();
                    inputTaken = true;
                    opCode = -1;
                    return true;

                case 240:
                    if (tabID == 12) {
                    }
                    weight = inStream.readSignedWord();
                    opCode = -1;
                    return true;

                case 8:
                    int k6 = inStream.method436();
                    int l13 = inStream.readUShort();
                    Widget.widgets[k6].mediaType = 1;
                    Widget.widgets[k6].mediaID = l13;
                    opCode = -1;
                    return true;

                case 122:
                    int l6 = inStream.method436();
                    int i14 = inStream.method436();
                    int i19 = i14 >> 10 & 0x1f;
                    int i22 = i14 >> 5 & 0x1f;
                    int l24 = i14 & 0x1f;
                    System.out.printf("updating color %s on interface %s.\n", i14, l6);
                    Widget.widgets[l6].textColor = (i19 << 19) + (i22 << 11) + (l24 << 3);
                    opCode = -1;
                    return true;

                case 54:
                    interfaceId = inStream.readUShort();
                    Widget rsi = Widget.widgets[interfaceId];
                    int slot = inStream.readUShort();
                    int opacity = inStream.readUnsignedByte();
                    rsi.itemOpacity[slot] = opacity;
                    opCode = -1;
                    return true;

                case 53:
                    interfaceId = inStream.readUShort();
                    rsi = Widget.widgets[interfaceId];
                    int j19 = inStream.readUShort();

                    if (rsi == null || rsi.inv == null) {
                        Signlink.reporterror("Null item container - key - " + interfaceId + " last two packets - "
                                + anInt842 + "," + anInt843);

                        for (int j22 = 0; j22 < j19; j22++) {
                            int i25 = inStream.readUnsignedByte();
                            if (i25 == 255)
                                i25 = inStream.method440();
                            inStream.method436();
                        }

                        opCode = -1;
                        return true;
                    }

                    if (rsi.inv.length < j19 || rsi.stacks.length < j19) {
                        System.err.println("Item container out of bounds: " + interfaceId + " max length:"
                                + rsi.stacks.length + ", sent length: " + j19);

                        for (int j22 = 0; j22 < j19; j22++) {
                            int i25 = inStream.readUnsignedByte();
                            if (i25 == 255)
                                i25 = inStream.method440();
                            inStream.method436();
                        }

                        opCode = -1;
                        return true;
                    }

                    if (rsi.inv.length != rsi.stacks.length) {
                        System.err.println("Mismatched inventory and stack size for interface: " + interfaceId);

                        for (int j22 = 0; j22 < j19; j22++) {
                            int i25 = inStream.readUnsignedByte();
                            if (i25 == 255)
                                i25 = inStream.method440();
                            inStream.method436();
                        }

                        opCode = -1;
                        return true;
                    }

                    int item = -1;
                    for (int j22 = 0; j22 < j19; j22++) {
                        int i25 = inStream.readUnsignedByte();
                        if (i25 == 255)
                            i25 = inStream.method440();
                        item = inStream.method436();
                        rsi.inv[j22] = item;
                        rsi.stacks[j22] = i25;
                        if (interfaceId == InterfaceBank.BANK_INTERFACE) {
                            rsi.itemOpacity[j22] = i25 == 0 ? 75 : -1;
                        }
                    }

                    for (int j25 = j19; j25 < rsi.inv.length && j25 < rsi.stacks.length; j25++) {
                        rsi.inv[j25] = 0;
                        rsi.stacks[j25] = 0;
                    }

                    Interface.containerUpdated(interfaceId);
                    opCode = -1;
                    return true;

                case 230:
                    int j7 = inStream.method435();
                    int j14 = inStream.readUShort();
                    int k19 = inStream.readUShort();
                    int k22 = inStream.method436();
                    Widget.widgets[j14].modelRotation1 = k19;
                    Widget.widgets[j14].modelRotation2 = k22;
                    Widget.widgets[j14].modelZoom = j7;
                    opCode = -1;
                    return true;

                case 221:
                    anInt900 = inStream.readUnsignedByte();
                    opCode = -1;
                    return true;

                case 166:
                    oriented = true;
                    faceNorth();
                    anInt1098 = inStream.readUnsignedByte(); // local X
                    anInt1099 = inStream.readUnsignedByte(); // local Y
                    anInt1100 = inStream.readUShort(); // height offset
                    anInt1101 = inStream.readUnsignedByte();
                    anInt1102 = inStream.readUnsignedByte();

                    if (anInt1102 >= 100) {
                        xCameraPos = anInt1098 * 128 + 64; // absolute x
                        yCameraPos = anInt1099 * 128 + 64; // absolute y
                        zCameraPos = method42(plane, yCameraPos, xCameraPos) - anInt1100; // height
                    }
                    opCode = -1;
                    return true;

                case 177:
                    oriented = true;
                    faceNorth();
                    localCameraX = inStream.readUnsignedByte();
                    localCameraY = inStream.readUnsignedByte();
                    anInt997 = inStream.readUShort();
                    anInt998 = inStream.readUnsignedByte();
                    anInt999 = inStream.readUnsignedByte();
                    if (anInt999 >= 100) {
                        int x = localCameraX * 128 + 64;
                        int y = localCameraY * 128 + 64;
                        int height = method42(plane, y, x) - anInt997;
                        int l22 = x - xCameraPos;
                        int k25 = height - zCameraPos;
                        int j28 = y - yCameraPos;
                        int i30 = (int) Math.sqrt(l22 * l22 + j28 * j28);
                        yCameraCurve = (int) (Math.atan2(k25, i30) * 325.94900000000001D) & 0x7ff;
                        xCameraCurve = (int) (Math.atan2(l22, j28) * -325.94900000000001D) & 0x7ff;
                        if (yCameraCurve < 128)
                            yCameraCurve = 128;
                        if (yCameraCurve > 383)
                            yCameraCurve = 383;
                    }
                    opCode = -1;
                    return true;

                case 249:
                    anInt1046 = inStream.readUByteA();
                    unknownInt10 = inStream.method436();
                    opCode = -1;
                    return true;

                case 65:
                    updateNPCs(inStream, pktSize);
                    opCode = -1;
                    return true;

                case 187:
                    inputTitle = inStream.readString();
                    messagePromptRaised = false;
                    inputDialogState = 2;
                    amountOrNameInput = "";
                    inputTaken = true;
                    opCode = -1;
                    return true;

                case 170:
                    inputTitle = inStream.readString();
                    messagePromptRaised = false;
                    inputDialogState = 3;
                    amountOrNameInput = "";
                    inputTaken = true;
                    opCode = -1;
                    return true;

                case 97:
                    int l7 = inStream.readUShort();
                    method60(l7);
                    clearOverlayWidgets();
                    clearChatboxWidgets();
                    resetInputDialogueState();
                    openInterfaceID = l7;
                    opCode = -1;
                    return true;

                case 218:
                    int i8 = inStream.method438();
                    dialogID = i8;
                    inputTaken = true;
                    opCode = -1;
                    return true;

                case 87:
                    int j8 = inStream.readLEUShort();
                    int l14 = inStream.method439();
                    anIntArray1045[j8] = l14;
                    if (settings[j8] != l14) {
                        settings[j8] = l14;
                        method33(j8);
                        if (dialogID != -1)
                            inputTaken = true;
                    }
                    Interface.configPacket(j8, l14);
                    opCode = -1;
                    return true;

                case 36:
                    int k8 = inStream.ig2();
                    byte byte0 = inStream.readSignedByte();
                    anIntArray1045[k8] = byte0;
                    if (settings[k8] != byte0) {
                        settings[k8] = byte0;
                        method33(k8);
                        if (dialogID != -1)
                            inputTaken = true;
                    }
                    Interface.configPacket(k8, byte0);
                    opCode = -1;
                    return true;

                case 37:/// XXX: new packet for key binds
                    for (int j12 = 0; j12 < 14; j12++) {
                        int bind = inStream.readUnsignedByte();
                        keybinds[j12] = bind;
                        int index = 64_437 + (j12 * 3);

                        Widget.widgets[index].message = bind == 0 ? "Click to set" : bind == 64 ? "Escape" : "F" + bind;
                        if (bind == 64) {
                            ClientSettings.set("esc closes interface", 1);
                            Client.instance.settings[1199] = 1;
                        }
                    }
                    opCode = -1;
                    return true;

                case 38:/// XXX: ruse packet
                    int auto = inStream.readUShort();
                    if (auto == -1) {
                        autoCast = false;
                        autocastId = 0;
                    } else {
                        autoCast = true;
                        autocastId = auto;
                    }
                    opCode = -1;
                    return true;

                case 108:/// XXX: ruse packet
                    /* specActivated = */
                    inStream.readUnsignedByte()/* == 1 */;
                    opCode = -1;
                    return true;

                case 103:/// XXX: ruse packet
                    /* doingDung = */
                    inStream.readUnsignedByte()/* == 1 */;
                    opCode = -1;
                    return true;

                case 111:/// XXX: ruse packet
                    /* currentSpec = */
                    inStream.readUnsignedByte();
                    opCode = -1;
                    return true;

                case 112:/// XXX: ruse packet
                    /* ironman = */
                    inStream.readUnsignedByte();
                    opCode = -1;
                    return true;

                case 115:
                    int showClanOptions = inStream.readUnsignedByte();
                    int totalMembers = inStream.readUShort();
                    ClanChatMember[] members = new ClanChatMember[500];
                    for (int index = 0; index < totalMembers; index++) {
                        int rank = inStream.readSignedByte();
                        String username = inStream.readString();
                        members[index] = new ClanChatMember(username, rank);
                    }
                    Widget.rebuildClanChatList(showClanOptions, members);
                    opCode = -1;
                    return true;

                case 45:/// XXX: ruse packet
                    /* long totalxp = */
                    inStream.readQWord();
                    // int totalXP = totalxp;
                    // blockXPGain = false;
                    opCode = -1;
                    return true;

                case 124:/// XXX: ruse packet
                    int skillID = inStream.readUnsignedByte();
                    int gainedXP = inStream.readInt();
                    ExperienceCounter.skillUpdated(skillID, gainedXP);
                    opCode = -1;
                    return true;

                case 113:/// XXX: ruse packet
                    inStream.readUnsignedByte();
                    opCode = -1;
                    return true;

                case 61:
                    anInt1055 = inStream.readUnsignedByte();
                    opCode = -1;
                    return true;

                case 200:
                    interfaceId = inStream.readUShort();
                    int i15 = inStream.readSignedWord();
                    Widget chatboxInterface = Widget.widgets[interfaceId];
                    chatboxInterface.anInt257 = i15;
                    if (!chatboxInterface.osrsMedia) {
                        chatboxInterface.modelZoom = 2000;
                    }
                    opCode = -1;
                    return true;

                case 219:
                    clearOverlayWidgets();
                    clearChatboxWidgets();
                    resetInputDialogueState();
                    clearTopLevelWidgets();
                    opCode = -1;
                    return true;

                case 34:
                    int frameId = inStream.readUShort();
                    Widget itemWidget = Widget.widgets[frameId];
                    // System.out.println("Interface id = " + frameId);
                    while (inStream.position < pktSize) {
                        int itemSlot = inStream.readSmart();
                        int itemId1 = inStream.readUShort();
                        int itemAmount = inStream.readUnsignedByte();
                        if (itemAmount == 255)
                            itemAmount = inStream.readInt();

                        // System.out.println("Item slot = " + itemSlot + " - item id = " + itemId + " -
                        // Amount = " + itemAmount);
                        if (itemSlot >= 0 && itemSlot < itemWidget.inv.length) {
                            itemWidget.inv[itemSlot] = itemId1;
                            itemWidget.stacks[itemSlot] = itemAmount;
                        }
                    }
                    Interface.containerUpdated(frameId);
                    opCode = -1;
                    return true;

                case 4:
                case 44:
                case 84:
                case 101:
                case 105:
                case 117:
                case 147:
                case 151:
                case 156:
                case 160:
                case 215:
                    method137(inStream, opCode);
                    opCode = -1;
                    return true;

                case 106:
                    tabID = inStream.method427();
                    tabAreaAltered = true;
                    opCode = -1;
                    return true;

                case 164:
                    int j9 = inStream.readLEUShort();
                    method60(j9);
                    clearOverlayWidgets();
                    clearTopLevelWidgets();
                    clearChatboxWidgets();
                    resetInputDialogueState();
                    backDialogID = j9;
                    inputTaken = true;
                    opCode = -1;
                    return true;

            }
            Signlink.reporterror("T1 - " + opCode + "," + pktSize + " - " + anInt842 + "," + anInt843);
            // resetLogout();
        } catch (IOException _ex) {
            dropClient();
        } catch (Exception exception) {
            String s2 = "T2 - " + opCode + "," + anInt842 + "," + anInt843 + " - " + pktSize + ","
                    + (baseX + myPlayer.smallX[0]) + "," + (baseY + myPlayer.smallY[0]) + " - ";
            for (int j15 = 0; j15 < pktSize && j15 < 50; j15++)
                s2 = s2 + inStream.buffer[j15] + ",";
            Signlink.reporterror(s2);
            exception.printStackTrace();
            resetLogout();
        }
        opCode = -1;
        return true;
    }

    private void method146() {
        anInt1265++;
        method47(true);
        method26(true);
        method47(false);
        method26(false);
        method55();
        method104();
        if (!oriented) {
            int i = anInt1184;
            if (anInt984 / 256 > i)
                i = anInt984 / 256;
            if (aBooleanArray876[4] && anIntArray1203[4] + 128 > i)
                i = anIntArray1203[4] + 128;
            int k = minimapInt1 + anInt896 & 0x7ff;
            setCameraPos(600 + i * 3,
                    i,
                    anInt1014,
                    method42(plane, myPlayer.y, myPlayer.x) - 50,
                    k,
                    anInt1015);
        }
        int j;
        if (!oriented)
            j = method120();
        else
            j = method121();
        int l = xCameraPos;
        int i1 = zCameraPos;
        int j1 = yCameraPos;
        int k1 = yCameraCurve;
        int l1 = xCameraCurve;
        int k2 = Texture.anInt1481;
        Model.aBoolean1684 = true;
        Model.anInt1687 = 0;
        Model.anInt1685 = super.mouseX - (frameMode == ScreenMode.FIXED ? 4 : 0);
        Model.anInt1686 = super.mouseY - (frameMode == ScreenMode.FIXED ? 4 : 0);
        DrawingArea.setAllPixelsToZero();
        if (getCameraZoom() != 0) {
            if (getCameraZoom() > maxFov()) {
                setCameraZoom(maxFov());
            }
            if (getCameraZoom() < minFov()) {
                setCameraZoom(minFov());
            }
            WorldController.fov = getCameraZoom();
        }
        worldController.method313(xCameraPos,
                yCameraPos,
                xCameraCurve,
                zCameraPos,
                j,
                yCameraCurve);
        worldController.clearObj5Cache();
        if (ClientSettings.getBoolean("fog")) {
            Texture.drawFog(0xc6bfa6, 3000, 5000);
        }
        updateEntities();
        drawHeadIcon();
        method37(k2);
        draw3dScreen();
        screenFade.pulse(this);
        if (frameMode != ScreenMode.FIXED) {
            gameframe.drawChatArea();
            if (anInt1021 != 3) {
                gameframe.drawMinimap();
            }
            gameframe.drawTabArea();
            gameframe.drawCoinsInPouch();
        }
        titleScreenImageProducer.drawGraphics(frameMode == ScreenMode.FIXED ? 4 : 0, super.graphics,
                frameMode == ScreenMode.FIXED ? 4 : 0);
        xCameraPos = l;
        zCameraPos = i1;
        yCameraPos = j1;
        yCameraCurve = k1;
        xCameraCurve = l1;
    }

    public void setGameframe(Gameframe gameframe) {
        this.gameframe = gameframe;
        Gameframe.c = this;
        this.inputTaken = true;
        if (gameframe.getVersion() <= 459) {
            this.chatTypeView = 0;
        }
    }

    public void resetAllImageProducers() {
        if (super.fullGameScreen != null) {
            return;
        }
        chatAreaImageProducer = null;
        aRSImageProducer_1164 = null;
        tabAreaImageProducer = null;
        titleScreenImageProducer = null;
        aRSImageProducer_1125 = null;
        aRSImageProducer_1107 = null;
        aRSImageProducer_1108 = null;
        aRSImageProducer_1109 = null;
        aRSImageProducer_1110 = null;
        aRSImageProducer_1111 = null;
        aRSImageProducer_1112 = null;
        aRSImageProducer_1113 = null;
        aRSImageProducer_1114 = null;
        aRSImageProducer_1115 = null;
        super.fullGameScreen = new ImageProducer(765, 503);
        welcomeScreenRaised = true;
    }

    public void mouseWheelDragged(int i, int j) {
        if (!mouseWheelDown) {
            return;
        }
        this.anInt1186 += i * 3;
        this.anInt1187 += (j << 1);
    }

    public void launchURL(String url) {
        String osName = System.getProperty("os.name").toLowerCase();
        try {
            if (osName.startsWith("mac")) {
                Runtime runtime = Runtime.getRuntime();
                String[] args = {"osascript", "-e", "open location \"" + url + "\""};
                try {
                    runtime.exec(args);
                } catch (IOException e) {
                    pushMessage("Web page could not be opened.", 0, "");
                    pushMessage("Visit: " + url, 0, "");
                }
            } else if (osName.startsWith("windows")) {
                Runtime.getRuntime().exec("rundll32 url.dll,FileProtocolHandler " + url);
            } else { // assume Unix or Linux
                String[] browsers = {"firefox", "opera", "konqueror", "epiphany", "mozilla", "netscape", "safari"};
                String browser = null;
                for (int count = 0; count < browsers.length && browser == null; count++) {
                    if (Runtime.getRuntime().exec(new String[]{"which", browsers[count]}).waitFor() == 0) {
                        browser = browsers[count];
                    }
                }
                if (browser == null) {
                    throw new Exception("Could not find web browser");
                } else {
                    Runtime.getRuntime().exec(new String[]{browser, url});
                }
            }
        } catch (Exception e) {
            pushMessage("Failed to open URL.", 0, "");
        }
    }

    public enum ScreenMode {
        FIXED, RESIZABLE, FULLSCREEN;
    }

    public static World getWorld() {
        return world;
    }
}
