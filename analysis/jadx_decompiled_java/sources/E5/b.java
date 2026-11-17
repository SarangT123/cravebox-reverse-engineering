package E5;

import F5.A;
import F5.k;
import F5.r;
import F5.s;
import F5.u;
import F5.w;
import F5.x;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.m;
import z5.InterfaceC2162a;
import z5.InterfaceC2164c;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class b {

    /* renamed from: d, reason: collision with root package name */
    public static final a f897d = new a(null);

    /* renamed from: a, reason: collision with root package name */
    private final d f898a;

    /* renamed from: b, reason: collision with root package name */
    private final G5.b f899b;

    /* renamed from: c, reason: collision with root package name */
    private final k f900c;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class a extends b {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
            super(new d(false, false, false, false, false, false, null, false, false, null, false, false, null, false, false, false, null, 131071, null), G5.c.a(), null);
        }
    }

    public /* synthetic */ b(d dVar, G5.b bVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(dVar, bVar);
    }

    public final Object a(InterfaceC2162a deserializer, String string) {
        m.f(deserializer, "deserializer");
        m.f(string, "string");
        w wVarA = x.a(this, string);
        Object objL = new u(this, A.f1197o, wVarA, deserializer.a(), null).l(deserializer);
        wVarA.t();
        return objL;
    }

    public final String b(InterfaceC2164c serializer, Object obj) {
        m.f(serializer, "serializer");
        s sVar = new s();
        try {
            r.a(this, sVar, serializer, obj);
            return sVar.toString();
        } finally {
            sVar.g();
        }
    }

    public final d c() {
        return this.f898a;
    }

    public G5.b d() {
        return this.f899b;
    }

    public final k e() {
        return this.f900c;
    }

    private b(d dVar, G5.b bVar) {
        this.f898a = dVar;
        this.f899b = bVar;
        this.f900c = new k();
    }
}
