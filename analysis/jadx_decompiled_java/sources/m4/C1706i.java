package m4;

import com.facebook.react.uimanager.events.PointerEventHelper;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: m4.i, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C1706i {

    /* renamed from: a, reason: collision with root package name */
    private final int f16449a;

    /* renamed from: b, reason: collision with root package name */
    private final int f16450b;

    /* renamed from: c, reason: collision with root package name */
    private final int f16451c;

    /* renamed from: d, reason: collision with root package name */
    private final int f16452d;

    /* renamed from: e, reason: collision with root package name */
    private final int f16453e;

    /* renamed from: f, reason: collision with root package name */
    private final int f16454f;

    /* renamed from: g, reason: collision with root package name */
    private final int f16455g;

    /* renamed from: h, reason: collision with root package name */
    private final int[] f16456h = a();

    public C1706i(int i6, int i7, int i8, int i9, int i10, int i11, int i12) {
        this.f16449a = i6;
        this.f16450b = i7;
        this.f16451c = i8;
        this.f16452d = i9;
        this.f16453e = i10;
        this.f16454f = i11;
        this.f16455g = i12;
    }

    private int[] a() {
        return new int[]{this.f16449a, this.f16450b, this.f16451c, this.f16452d, this.f16453e, this.f16454f, this.f16455g};
    }

    private static boolean b(int i6, int i7) {
        return (i6 & i7) != 0;
    }

    private String d(int i6) {
        if (i6 == this.f16450b) {
            return "READ";
        }
        if (i6 == this.f16452d) {
            return "WRITE";
        }
        if (i6 == this.f16451c) {
            return "WRITE_NO_RESPONSE";
        }
        if (i6 == this.f16455g) {
            return "SIGNED_WRITE";
        }
        if (i6 == this.f16454f) {
            return "INDICATE";
        }
        if (i6 == this.f16449a) {
            return "BROADCAST";
        }
        if (i6 == this.f16453e) {
            return "NOTIFY";
        }
        if (i6 == 0) {
            return PointerEventHelper.POINTER_TYPE_UNKNOWN;
        }
        f4.p.d("Unknown property specified (%d)", Integer.valueOf(i6));
        return "UNKNOWN (" + i6 + " -> check android.bluetooth.BluetoothGattCharacteristic)";
    }

    public String c(int i6) {
        StringBuilder sb = new StringBuilder();
        sb.append("[ ");
        for (int i7 : this.f16456h) {
            if (b(i6, i7)) {
                sb.append(d(i7));
                sb.append(" ");
            }
        }
        sb.append("]");
        return sb.toString();
    }
}
