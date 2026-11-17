package H3;

import E3.C0291b;
import E3.Z;
import S4.v;
import android.util.Log;
import com.facebook.react.uimanager.events.PointerEventHelper;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import m5.C1714g;
import n5.AbstractC1733c;
import n5.C1731a;
import n5.EnumC1734d;
import org.json.JSONObject;
import s3.InterfaceC1894e;
import x5.InterfaceC2056a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class d implements o {

    /* renamed from: g, reason: collision with root package name */
    private static final a f1854g = new a(null);

    /* renamed from: h, reason: collision with root package name */
    private static final int f1855h;

    /* renamed from: i, reason: collision with root package name */
    private static final C1714g f1856i;

    /* renamed from: a, reason: collision with root package name */
    private final Z f1857a;

    /* renamed from: b, reason: collision with root package name */
    private final InterfaceC1894e f1858b;

    /* renamed from: c, reason: collision with root package name */
    private final C0291b f1859c;

    /* renamed from: d, reason: collision with root package name */
    private final H3.a f1860d;

    /* renamed from: e, reason: collision with root package name */
    private final l f1861e;

    /* renamed from: f, reason: collision with root package name */
    private final InterfaceC2056a f1862f;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    private static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final int a() {
            return d.f1855h;
        }

        private a() {
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static final class b extends kotlin.coroutines.jvm.internal.d {

        /* renamed from: m, reason: collision with root package name */
        Object f1863m;

        /* renamed from: n, reason: collision with root package name */
        Object f1864n;

        /* renamed from: o, reason: collision with root package name */
        /* synthetic */ Object f1865o;

        /* renamed from: q, reason: collision with root package name */
        int f1867q;

        b(X4.e eVar) {
            super(eVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f1865o = obj;
            this.f1867q |= androidx.customview.widget.a.INVALID_ID;
            return d.this.c(this);
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static final class c extends kotlin.coroutines.jvm.internal.k implements Function2 {

        /* renamed from: m, reason: collision with root package name */
        int f1868m;

        /* renamed from: n, reason: collision with root package name */
        /* synthetic */ Object f1869n;

        c(X4.e eVar) {
            super(2, eVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final X4.e create(Object obj, X4.e eVar) {
            c cVar = d.this.new c(eVar);
            cVar.f1869n = obj;
            return cVar;
        }

        @Override // kotlin.jvm.functions.Function2
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final Object invoke(JSONObject jSONObject, X4.e eVar) {
            return ((c) create(jSONObject, eVar)).invokeSuspend(v.f4429a);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:44:0x00c0  */
        /* JADX WARN: Removed duplicated region for block: B:45:0x00c5  */
        /* JADX WARN: Removed duplicated region for block: B:48:0x00f0 A[RETURN] */
        /* JADX WARN: Type inference failed for: r13v0 */
        /* JADX WARN: Type inference failed for: r13v1, types: [java.lang.Boolean] */
        /* JADX WARN: Type inference failed for: r13v2 */
        /* JADX WARN: Type inference failed for: r13v3 */
        /* JADX WARN: Type inference failed for: r14v0 */
        /* JADX WARN: Type inference failed for: r14v1, types: [java.lang.Double] */
        /* JADX WARN: Type inference failed for: r14v2 */
        /* JADX WARN: Type inference failed for: r14v3 */
        /* JADX WARN: Type inference failed for: r4v8, types: [java.lang.Boolean] */
        @Override // kotlin.coroutines.jvm.internal.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r20) throws org.json.JSONException {
            /*
                Method dump skipped, instructions count: 244
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: H3.d.c.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: H3.d$d, reason: collision with other inner class name */
    static final class C0040d extends kotlin.coroutines.jvm.internal.k implements Function2 {

        /* renamed from: m, reason: collision with root package name */
        int f1871m;

        /* renamed from: n, reason: collision with root package name */
        /* synthetic */ Object f1872n;

        C0040d(X4.e eVar) {
            super(2, eVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final X4.e create(Object obj, X4.e eVar) {
            C0040d c0040d = new C0040d(eVar);
            c0040d.f1872n = obj;
            return c0040d;
        }

        @Override // kotlin.jvm.functions.Function2
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final Object invoke(String str, X4.e eVar) {
            return ((C0040d) create(str, eVar)).invokeSuspend(v.f4429a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Y4.b.e();
            if (this.f1871m != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            S4.l.b(obj);
            Log.e("FirebaseSessions", "Error failed to fetch the remote configs: " + ((String) this.f1872n));
            return v.f4429a;
        }
    }

    static {
        C1731a.C0249a c0249a = C1731a.f16709n;
        f1855h = (int) C1731a.u(AbstractC1733c.h(24, EnumC1734d.f16721s));
        f1856i = new C1714g("/");
    }

    public d(Z timeProvider, InterfaceC1894e firebaseInstallationsApi, C0291b appInfo, H3.a configsFetcher, l settingsCache) {
        kotlin.jvm.internal.m.f(timeProvider, "timeProvider");
        kotlin.jvm.internal.m.f(firebaseInstallationsApi, "firebaseInstallationsApi");
        kotlin.jvm.internal.m.f(appInfo, "appInfo");
        kotlin.jvm.internal.m.f(configsFetcher, "configsFetcher");
        kotlin.jvm.internal.m.f(settingsCache, "settingsCache");
        this.f1857a = timeProvider;
        this.f1858b = firebaseInstallationsApi;
        this.f1859c = appInfo;
        this.f1860d = configsFetcher;
        this.f1861e = settingsCache;
        this.f1862f = x5.g.b(false, 1, null);
    }

    private final String i(String str) {
        return f1856i.b(str, PointerEventHelper.POINTER_TYPE_UNKNOWN);
    }

    @Override // H3.o
    public Boolean a() {
        return this.f1861e.e();
    }

    @Override // H3.o
    public C1731a b() {
        Integer numC = this.f1861e.c();
        if (numC == null) {
            return null;
        }
        C1731a.C0249a c0249a = C1731a.f16709n;
        return C1731a.i(AbstractC1733c.h(numC.intValue(), EnumC1734d.f16719q));
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x00c4 A[Catch: all -> 0x004f, TRY_LEAVE, TryCatch #2 {all -> 0x004f, blocks: (B:21:0x004a, B:47:0x00b6, B:49:0x00c4, B:52:0x00cf), top: B:64:0x004a }] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00cf A[Catch: all -> 0x004f, TRY_ENTER, TRY_LEAVE, TryCatch #2 {all -> 0x004f, blocks: (B:21:0x004a, B:47:0x00b6, B:49:0x00c4, B:52:0x00cf), top: B:64:0x004a }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // H3.o
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object c(X4.e r14) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 339
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: H3.d.c(X4.e):java.lang.Object");
    }

    @Override // H3.o
    public Double d() {
        return this.f1861e.a();
    }
}
