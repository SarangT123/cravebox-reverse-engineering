package k4;

import android.os.ParcelUuid;
import android.util.SparseArray;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class x implements n4.e {

    /* renamed from: a, reason: collision with root package name */
    private final int f16129a;

    /* renamed from: b, reason: collision with root package name */
    private final List f16130b;

    /* renamed from: c, reason: collision with root package name */
    private final List f16131c;

    /* renamed from: d, reason: collision with root package name */
    private final SparseArray f16132d;

    /* renamed from: e, reason: collision with root package name */
    private final Map f16133e;

    /* renamed from: f, reason: collision with root package name */
    private final int f16134f;

    /* renamed from: g, reason: collision with root package name */
    private final String f16135g;

    /* renamed from: h, reason: collision with root package name */
    private final byte[] f16136h;

    public x(List list, List list2, SparseArray sparseArray, Map map, int i6, int i7, String str, byte[] bArr) {
        this.f16130b = list;
        this.f16131c = list2;
        this.f16132d = sparseArray;
        this.f16133e = map;
        this.f16135g = str;
        this.f16129a = i6;
        this.f16134f = i7;
        this.f16136h = bArr;
    }

    @Override // n4.e
    public String a() {
        return this.f16135g;
    }

    @Override // n4.e
    public byte[] b() {
        return this.f16136h;
    }

    @Override // n4.e
    public byte[] c(int i6) {
        return (byte[]) this.f16132d.get(i6);
    }

    @Override // n4.e
    public List d() {
        return this.f16131c;
    }

    @Override // n4.e
    public List e() {
        return this.f16130b;
    }

    @Override // n4.e
    public byte[] f(ParcelUuid parcelUuid) {
        if (parcelUuid == null) {
            return null;
        }
        return (byte[]) this.f16133e.get(parcelUuid);
    }
}
