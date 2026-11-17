package N5;

import H5.A;
import com.facebook.react.uimanager.events.PointerEventHelper;
import java.net.ProtocolException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.m;
import m5.AbstractC1715h;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class k {

    /* renamed from: d, reason: collision with root package name */
    public static final a f3459d = new a(null);

    /* renamed from: a, reason: collision with root package name */
    public final A f3460a;

    /* renamed from: b, reason: collision with root package name */
    public final int f3461b;

    /* renamed from: c, reason: collision with root package name */
    public final String f3462c;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class a {
        private a() {
        }

        public final k a(String statusLine) throws ProtocolException, NumberFormatException {
            A a6;
            int i6;
            String strSubstring;
            m.f(statusLine, "statusLine");
            if (AbstractC1715h.H(statusLine, "HTTP/1.", false, 2, null)) {
                i6 = 9;
                if (statusLine.length() < 9 || statusLine.charAt(8) != ' ') {
                    throw new ProtocolException("Unexpected status line: " + statusLine);
                }
                int iCharAt = statusLine.charAt(7) - '0';
                if (iCharAt == 0) {
                    a6 = A.HTTP_1_0;
                } else {
                    if (iCharAt != 1) {
                        throw new ProtocolException("Unexpected status line: " + statusLine);
                    }
                    a6 = A.HTTP_1_1;
                }
            } else {
                if (!AbstractC1715h.H(statusLine, "ICY ", false, 2, null)) {
                    throw new ProtocolException("Unexpected status line: " + statusLine);
                }
                a6 = A.HTTP_1_0;
                i6 = 4;
            }
            int i7 = i6 + 3;
            if (statusLine.length() < i7) {
                throw new ProtocolException("Unexpected status line: " + statusLine);
            }
            try {
                String strSubstring2 = statusLine.substring(i6, i7);
                m.e(strSubstring2, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                int i8 = Integer.parseInt(strSubstring2);
                if (statusLine.length() <= i7) {
                    strSubstring = PointerEventHelper.POINTER_TYPE_UNKNOWN;
                } else {
                    if (statusLine.charAt(i7) != ' ') {
                        throw new ProtocolException("Unexpected status line: " + statusLine);
                    }
                    strSubstring = statusLine.substring(i6 + 4);
                    m.e(strSubstring, "(this as java.lang.String).substring(startIndex)");
                }
                return new k(a6, i8, strSubstring);
            } catch (NumberFormatException unused) {
                throw new ProtocolException("Unexpected status line: " + statusLine);
            }
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public k(A protocol, int i6, String message) {
        m.f(protocol, "protocol");
        m.f(message, "message");
        this.f3460a = protocol;
        this.f3461b = i6;
        this.f3462c = message;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.f3460a == A.HTTP_1_0) {
            sb.append("HTTP/1.0");
        } else {
            sb.append("HTTP/1.1");
        }
        sb.append(' ');
        sb.append(this.f3461b);
        sb.append(' ');
        sb.append(this.f3462c);
        String string = sb.toString();
        m.e(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }
}
