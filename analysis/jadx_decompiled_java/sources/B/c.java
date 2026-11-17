package B;

import android.content.Context;
import g5.InterfaceC1490a;
import java.io.File;
import java.util.List;
import k5.j;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.m;
import kotlin.jvm.internal.n;
import o5.K;
import y.InterfaceC2072h;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class c implements kotlin.properties.b {

    /* renamed from: a, reason: collision with root package name */
    private final String f75a;

    /* renamed from: b, reason: collision with root package name */
    private final z.b f76b;

    /* renamed from: c, reason: collision with root package name */
    private final Function1 f77c;

    /* renamed from: d, reason: collision with root package name */
    private final K f78d;

    /* renamed from: e, reason: collision with root package name */
    private final Object f79e;

    /* renamed from: f, reason: collision with root package name */
    private volatile InterfaceC2072h f80f;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static final class a extends n implements InterfaceC1490a {

        /* renamed from: n, reason: collision with root package name */
        final /* synthetic */ Context f81n;

        /* renamed from: o, reason: collision with root package name */
        final /* synthetic */ c f82o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(Context context, c cVar) {
            super(0);
            this.f81n = context;
            this.f82o = cVar;
        }

        @Override // g5.InterfaceC1490a
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final File invoke() {
            Context applicationContext = this.f81n;
            m.e(applicationContext, "applicationContext");
            return b.a(applicationContext, this.f82o.f75a);
        }
    }

    public c(String name, z.b bVar, Function1 produceMigrations, K scope) {
        m.f(name, "name");
        m.f(produceMigrations, "produceMigrations");
        m.f(scope, "scope");
        this.f75a = name;
        this.f76b = bVar;
        this.f77c = produceMigrations;
        this.f78d = scope;
        this.f79e = new Object();
    }

    @Override // kotlin.properties.b
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public InterfaceC2072h getValue(Context thisRef, j property) {
        InterfaceC2072h interfaceC2072h;
        m.f(thisRef, "thisRef");
        m.f(property, "property");
        InterfaceC2072h interfaceC2072h2 = this.f80f;
        if (interfaceC2072h2 != null) {
            return interfaceC2072h2;
        }
        synchronized (this.f79e) {
            try {
                if (this.f80f == null) {
                    Context applicationContext = thisRef.getApplicationContext();
                    C.e eVar = C.e.f214a;
                    z.b bVar = this.f76b;
                    Function1 function1 = this.f77c;
                    m.e(applicationContext, "applicationContext");
                    this.f80f = eVar.b(bVar, (List) function1.d(applicationContext), this.f78d, new a(applicationContext, this));
                }
                interfaceC2072h = this.f80f;
                m.c(interfaceC2072h);
            } catch (Throwable th) {
                throw th;
            }
        }
        return interfaceC2072h;
    }
}
