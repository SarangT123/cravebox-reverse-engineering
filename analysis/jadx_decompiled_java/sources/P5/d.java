package P5;

import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import com.facebook.react.uimanager.events.PointerEventHelper;
import kotlin.jvm.internal.m;
import m5.AbstractC1715h;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class d {

    /* renamed from: d, reason: collision with root package name */
    private static final String[] f3692d;

    /* renamed from: e, reason: collision with root package name */
    public static final d f3693e = new d();

    /* renamed from: a, reason: collision with root package name */
    public static final W5.k f3689a = W5.k.f5304p.g("PRI * HTTP/2.0\r\n\r\nSM\r\n\r\n");

    /* renamed from: b, reason: collision with root package name */
    private static final String[] f3690b = {"DATA", "HEADERS", "PRIORITY", "RST_STREAM", "SETTINGS", "PUSH_PROMISE", "PING", "GOAWAY", "WINDOW_UPDATE", "CONTINUATION"};

    /* renamed from: c, reason: collision with root package name */
    private static final String[] f3691c = new String[64];

    static {
        String[] strArr = new String[IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER];
        for (int i6 = 0; i6 < 256; i6++) {
            String binaryString = Integer.toBinaryString(i6);
            m.e(binaryString, "Integer.toBinaryString(it)");
            strArr[i6] = AbstractC1715h.C(I5.c.q("%8s", binaryString), ' ', '0', false, 4, null);
        }
        f3692d = strArr;
        String[] strArr2 = f3691c;
        strArr2[0] = PointerEventHelper.POINTER_TYPE_UNKNOWN;
        strArr2[1] = "END_STREAM";
        int[] iArr = {1};
        strArr2[8] = "PADDED";
        int i7 = iArr[0];
        strArr2[i7 | 8] = m.m(strArr2[i7], "|PADDED");
        strArr2[4] = "END_HEADERS";
        strArr2[32] = "PRIORITY";
        strArr2[36] = "END_HEADERS|PRIORITY";
        int[] iArr2 = {4, 32, 36};
        for (int i8 = 0; i8 < 3; i8++) {
            int i9 = iArr2[i8];
            int i10 = iArr[0];
            String[] strArr3 = f3691c;
            int i11 = i10 | i9;
            strArr3[i11] = strArr3[i10] + "|" + strArr3[i9];
            strArr3[i11 | 8] = strArr3[i10] + "|" + strArr3[i9] + "|PADDED";
        }
        int length = f3691c.length;
        for (int i12 = 0; i12 < length; i12++) {
            String[] strArr4 = f3691c;
            if (strArr4[i12] == null) {
                strArr4[i12] = f3692d[i12];
            }
        }
    }

    private d() {
    }

    public final String a(int i6, int i7) {
        String str;
        if (i7 == 0) {
            return PointerEventHelper.POINTER_TYPE_UNKNOWN;
        }
        if (i6 != 2 && i6 != 3) {
            if (i6 == 4 || i6 == 6) {
                return i7 == 1 ? "ACK" : f3692d[i7];
            }
            if (i6 != 7 && i6 != 8) {
                String[] strArr = f3691c;
                if (i7 < strArr.length) {
                    str = strArr[i7];
                    m.c(str);
                } else {
                    str = f3692d[i7];
                }
                String str2 = str;
                return (i6 != 5 || (i7 & 4) == 0) ? (i6 != 0 || (i7 & 32) == 0) ? str2 : AbstractC1715h.D(str2, "PRIORITY", "COMPRESSED", false, 4, null) : AbstractC1715h.D(str2, "HEADERS", "PUSH_PROMISE", false, 4, null);
            }
        }
        return f3692d[i7];
    }

    public final String b(int i6) {
        String[] strArr = f3690b;
        return i6 < strArr.length ? strArr[i6] : I5.c.q("0x%02x", Integer.valueOf(i6));
    }

    public final String c(boolean z6, int i6, int i7, int i8, int i9) {
        return I5.c.q("%s 0x%08x %5d %-13s %s", z6 ? "<<" : ">>", Integer.valueOf(i6), Integer.valueOf(i7), b(i8), a(i8, i9));
    }
}
