package f0;

import com.facebook.react.uimanager.ViewDefaults;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: f0.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1463g {
    public static String a(int i6) {
        return i6 != 2 ? i6 != 3 ? i6 != 4 ? i6 != 5 ? i6 != 6 ? "None" : "Error" : "Warning" : "Info" : "Debug" : "Verbose";
    }

    public static int b(String str) {
        switch (str.hashCode()) {
            case -1505867908:
                if (str.equals("Warning")) {
                    return 5;
                }
                return ViewDefaults.NUMBER_OF_LINES;
            case 2283726:
                if (str.equals("Info")) {
                    return 4;
                }
                return ViewDefaults.NUMBER_OF_LINES;
            case 2433880:
                str.equals("None");
                return ViewDefaults.NUMBER_OF_LINES;
            case 65906227:
                if (str.equals("Debug")) {
                    return 3;
                }
                return ViewDefaults.NUMBER_OF_LINES;
            case 67232232:
                if (str.equals("Error")) {
                    return 6;
                }
                return ViewDefaults.NUMBER_OF_LINES;
            case 2015760738:
                if (str.equals("Verbose")) {
                    return 2;
                }
                return ViewDefaults.NUMBER_OF_LINES;
            default:
                return ViewDefaults.NUMBER_OF_LINES;
        }
    }
}
