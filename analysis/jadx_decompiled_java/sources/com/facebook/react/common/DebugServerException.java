package com.facebook.react.common;

import T4.AbstractC0384i;
import T4.AbstractC0390o;
import android.net.Uri;
import com.facebook.react.uimanager.events.PointerEventHelper;
import java.util.List;
import java.util.ListIterator;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.m;
import m5.AbstractC1715h;
import m5.C1714g;
import org.json.JSONException;
import org.json.JSONObject;
import r0.AbstractC1855a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class DebugServerException extends RuntimeException {
    public static final Companion Companion = new Companion(null);
    private static final String GENERIC_ERROR_MESSAGE = "\n\nTry the following to fix the issue:\n\\u2022 Ensure that Metro is running\n\\u2022 Ensure that your device/emulator is connected to your machine and has USB debugging enabled - run 'adb devices' to see a list of connected devices\n\\u2022 Ensure Airplane Mode is disabled\n\\u2022 If you're on a physical device connected to the same machine, run 'adb reverse tcp:<PORT> tcp:<PORT> to forward requests from your device\n\\u2022 If your device is on the same Wi-Fi network, set 'Debug server host & port for device' in 'Dev settings' to your machine's IP address and the port of the local dev server - e.g. 10.0.1.1:<PORT>\n\n";
    private final String originalMessage;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final String shortenFileName(String str) {
            List listI;
            List listC = new C1714g("/").c(str, 0);
            if (listC.isEmpty()) {
                listI = AbstractC0390o.i();
            } else {
                ListIterator listIterator = listC.listIterator(listC.size());
                while (listIterator.hasPrevious()) {
                    if (((String) listIterator.previous()).length() != 0) {
                        listI = AbstractC0390o.c0(listC, listIterator.nextIndex() + 1);
                        break;
                    }
                }
                listI = AbstractC0390o.i();
            }
            return (String) AbstractC0384i.F((String[]) listI.toArray(new String[0]));
        }

        public final DebugServerException makeGeneric(String url, String reason, Throwable th) {
            m.f(url, "url");
            m.f(reason, "reason");
            return makeGeneric(url, reason, PointerEventHelper.POINTER_TYPE_UNKNOWN, th);
        }

        public final DebugServerException parse(String str, String str2) throws JSONException {
            if (str2 != null && str2.length() != 0) {
                try {
                    JSONObject jSONObject = new JSONObject(str2);
                    String string = jSONObject.getString("filename");
                    String string2 = jSONObject.getString("message");
                    m.e(string2, "getString(...)");
                    m.c(string);
                    return new DebugServerException(string2, shortenFileName(string), jSONObject.getInt("lineNumber"), jSONObject.getInt("column"), null);
                } catch (JSONException e6) {
                    AbstractC1855a.J("ReactNative", "Could not parse DebugServerException from: " + str2, e6);
                }
            }
            return null;
        }

        private Companion() {
        }

        public final DebugServerException makeGeneric(String url, String reason, String extra, Throwable th) {
            m.f(url, "url");
            m.f(reason, "reason");
            m.f(extra, "extra");
            return new DebugServerException(reason + AbstractC1715h.D(DebugServerException.GENERIC_ERROR_MESSAGE, "<PORT>", String.valueOf(Uri.parse(url).getPort()), false, 4, null) + extra, th);
        }
    }

    public /* synthetic */ DebugServerException(String str, String str2, int i6, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, i6, i7);
    }

    public static final DebugServerException makeGeneric(String str, String str2, String str3, Throwable th) {
        return Companion.makeGeneric(str, str2, str3, th);
    }

    public static final DebugServerException parse(String str, String str2) {
        return Companion.parse(str, str2);
    }

    public final String getOriginalMessage() {
        return this.originalMessage;
    }

    private DebugServerException(String str, String str2, int i6, int i7) {
        super(str + "\n  at " + str2 + ":" + i6 + ":" + i7);
        this.originalMessage = str;
    }

    public static final DebugServerException makeGeneric(String str, String str2, Throwable th) {
        return Companion.makeGeneric(str, str2, th);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DebugServerException(String description) {
        super(description);
        m.f(description, "description");
        this.originalMessage = description;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DebugServerException(String detailMessage, Throwable th) {
        super(detailMessage, th);
        m.f(detailMessage, "detailMessage");
        this.originalMessage = detailMessage;
    }
}
