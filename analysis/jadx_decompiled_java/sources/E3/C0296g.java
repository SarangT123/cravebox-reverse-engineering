package E3;

import android.util.Log;
import kotlin.jvm.internal.DefaultConstructorMarker;
import m5.C1711d;
import r3.InterfaceC1868b;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: E3.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0296g implements InterfaceC0297h {

    /* renamed from: b, reason: collision with root package name */
    public static final a f828b = new a(null);

    /* renamed from: a, reason: collision with root package name */
    private final InterfaceC1868b f829a;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: E3.g$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public C0296g(InterfaceC1868b transportFactoryProvider) {
        kotlin.jvm.internal.m.f(transportFactoryProvider, "transportFactoryProvider");
        this.f829a = transportFactoryProvider;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final byte[] c(K k6) {
        String strB = L.f671a.c().b(k6);
        kotlin.jvm.internal.m.e(strB, "encode(...)");
        Log.d("FirebaseSessions", "Session Event Type: " + k6.b().name());
        byte[] bytes = strB.getBytes(C1711d.f16504b);
        kotlin.jvm.internal.m.e(bytes, "getBytes(...)");
        return bytes;
    }

    @Override // E3.InterfaceC0297h
    public void a(K sessionEvent) {
        kotlin.jvm.internal.m.f(sessionEvent, "sessionEvent");
        ((E1.j) this.f829a.get()).a("FIREBASE_APPQUALITY_SESSION", K.class, E1.c.b("json"), new E1.h() { // from class: E3.f
            @Override // E1.h
            public final Object apply(Object obj) {
                return this.f827a.c((K) obj);
            }
        }).b(E1.d.f(sessionEvent));
    }
}
