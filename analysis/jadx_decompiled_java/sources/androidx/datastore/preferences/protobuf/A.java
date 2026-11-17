package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.h0;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class A {

    /* renamed from: a, reason: collision with root package name */
    private final a f8305a;

    /* renamed from: b, reason: collision with root package name */
    private final Object f8306b;

    /* renamed from: c, reason: collision with root package name */
    private final Object f8307c;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static class a {

        /* renamed from: a, reason: collision with root package name */
        public final h0.b f8308a;

        /* renamed from: b, reason: collision with root package name */
        public final Object f8309b;

        /* renamed from: c, reason: collision with root package name */
        public final h0.b f8310c;

        /* renamed from: d, reason: collision with root package name */
        public final Object f8311d;

        public a(h0.b bVar, Object obj, h0.b bVar2, Object obj2) {
            this.f8308a = bVar;
            this.f8309b = obj;
            this.f8310c = bVar2;
            this.f8311d = obj2;
        }
    }

    private A(h0.b bVar, Object obj, h0.b bVar2, Object obj2) {
        this.f8305a = new a(bVar, obj, bVar2, obj2);
        this.f8306b = obj;
        this.f8307c = obj2;
    }

    static int b(a aVar, Object obj, Object obj2) {
        return C0601p.b(aVar.f8308a, 1, obj) + C0601p.b(aVar.f8310c, 2, obj2);
    }

    public static A d(h0.b bVar, Object obj, h0.b bVar2, Object obj2) {
        return new A(bVar, obj, bVar2, obj2);
    }

    static void e(CodedOutputStream codedOutputStream, a aVar, Object obj, Object obj2) {
        C0601p.u(codedOutputStream, aVar.f8308a, 1, obj);
        C0601p.u(codedOutputStream, aVar.f8310c, 2, obj2);
    }

    public int a(int i6, Object obj, Object obj2) {
        return CodedOutputStream.O(i6) + CodedOutputStream.y(b(this.f8305a, obj, obj2));
    }

    a c() {
        return this.f8305a;
    }
}
