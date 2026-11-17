package androidx.datastore.preferences.protobuf;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
final class U implements F {

    /* renamed from: a, reason: collision with root package name */
    private final H f8364a;

    /* renamed from: b, reason: collision with root package name */
    private final String f8365b;

    /* renamed from: c, reason: collision with root package name */
    private final Object[] f8366c;

    /* renamed from: d, reason: collision with root package name */
    private final int f8367d;

    U(H h6, String str, Object[] objArr) {
        this.f8364a = h6;
        this.f8365b = str;
        this.f8366c = objArr;
        char cCharAt = str.charAt(0);
        if (cCharAt < 55296) {
            this.f8367d = cCharAt;
            return;
        }
        int i6 = cCharAt & 8191;
        int i7 = 13;
        int i8 = 1;
        while (true) {
            int i9 = i8 + 1;
            char cCharAt2 = str.charAt(i8);
            if (cCharAt2 < 55296) {
                this.f8367d = i6 | (cCharAt2 << i7);
                return;
            } else {
                i6 |= (cCharAt2 & 8191) << i7;
                i7 += 13;
                i8 = i9;
            }
        }
    }

    @Override // androidx.datastore.preferences.protobuf.F
    public boolean a() {
        return (this.f8367d & 2) == 2;
    }

    @Override // androidx.datastore.preferences.protobuf.F
    public H b() {
        return this.f8364a;
    }

    @Override // androidx.datastore.preferences.protobuf.F
    public Q c() {
        int i6 = this.f8367d;
        return (i6 & 1) != 0 ? Q.PROTO2 : (i6 & 4) == 4 ? Q.EDITIONS : Q.PROTO3;
    }

    Object[] d() {
        return this.f8366c;
    }

    String e() {
        return this.f8365b;
    }
}
