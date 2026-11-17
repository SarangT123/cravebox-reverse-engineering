package com.google.firebase.remoteconfig;

import android.app.Application;
import android.content.Context;
import b2.ComponentCallbacks2C0667c;
import com.google.android.gms.common.util.e;
import com.google.android.gms.common.util.h;
import com.google.firebase.f;
import com.google.firebase.remoteconfig.internal.ConfigFetchHttpClient;
import com.google.firebase.remoteconfig.internal.m;
import com.google.firebase.remoteconfig.internal.o;
import com.google.firebase.remoteconfig.internal.p;
import com.google.firebase.remoteconfig.internal.t;
import com.google.firebase.remoteconfig.internal.u;
import com.google.firebase.remoteconfig.internal.y;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.atomic.AtomicReference;
import r3.InterfaceC1868b;
import s3.InterfaceC1894e;
import y2.AbstractC2127m;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class d implements C3.a {

    /* renamed from: j, reason: collision with root package name */
    private static final e f13955j = h.d();

    /* renamed from: k, reason: collision with root package name */
    private static final Random f13956k = new Random();

    /* renamed from: l, reason: collision with root package name */
    private static final Map f13957l = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    private final Map f13958a;

    /* renamed from: b, reason: collision with root package name */
    private final Context f13959b;

    /* renamed from: c, reason: collision with root package name */
    private final ScheduledExecutorService f13960c;

    /* renamed from: d, reason: collision with root package name */
    private final f f13961d;

    /* renamed from: e, reason: collision with root package name */
    private final InterfaceC1894e f13962e;

    /* renamed from: f, reason: collision with root package name */
    private final E2.b f13963f;

    /* renamed from: g, reason: collision with root package name */
    private final InterfaceC1868b f13964g;

    /* renamed from: h, reason: collision with root package name */
    private final String f13965h;

    /* renamed from: i, reason: collision with root package name */
    private Map f13966i;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    private static class a implements ComponentCallbacks2C0667c.a {

        /* renamed from: a, reason: collision with root package name */
        private static final AtomicReference f13967a = new AtomicReference();

        private a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static void c(Context context) {
            Application application = (Application) context.getApplicationContext();
            AtomicReference atomicReference = f13967a;
            if (atomicReference.get() == null) {
                a aVar = new a();
                if (com.facebook.jni.a.a(atomicReference, null, aVar)) {
                    ComponentCallbacks2C0667c.c(application);
                    ComponentCallbacks2C0667c.b().a(aVar);
                }
            }
        }

        @Override // b2.ComponentCallbacks2C0667c.a
        public void a(boolean z6) {
            d.q(z6);
        }
    }

    d(Context context, ScheduledExecutorService scheduledExecutorService, f fVar, InterfaceC1894e interfaceC1894e, E2.b bVar, InterfaceC1868b interfaceC1868b) {
        this(context, scheduledExecutorService, fVar, interfaceC1894e, bVar, interfaceC1868b, true);
    }

    public static /* synthetic */ G2.a b() {
        return null;
    }

    private com.google.firebase.remoteconfig.internal.f f(String str, String str2) {
        return com.google.firebase.remoteconfig.internal.f.h(this.f13960c, u.c(this.f13959b, String.format("%s_%s_%s_%s.json", "frc", this.f13965h, str, str2)));
    }

    private o j(com.google.firebase.remoteconfig.internal.f fVar, com.google.firebase.remoteconfig.internal.f fVar2) {
        return new o(this.f13960c, fVar, fVar2);
    }

    private static y k(f fVar, String str, InterfaceC1868b interfaceC1868b) {
        if (p(fVar) && str.equals("firebase")) {
            return new y(interfaceC1868b);
        }
        return null;
    }

    private B3.e m(com.google.firebase.remoteconfig.internal.f fVar, com.google.firebase.remoteconfig.internal.f fVar2) {
        return new B3.e(fVar, B3.a.a(fVar, fVar2), this.f13960c);
    }

    static t n(Context context, String str, String str2) {
        return new t(context.getSharedPreferences(String.format("%s_%s_%s_%s", "frc", str, str2, "settings"), 0));
    }

    private static boolean o(f fVar, String str) {
        return str.equals("firebase") && p(fVar);
    }

    private static boolean p(f fVar) {
        return fVar.q().equals("[DEFAULT]");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static synchronized void q(boolean z6) {
        Iterator it = f13957l.values().iterator();
        while (it.hasNext()) {
            ((b) it.next()).y(z6);
        }
    }

    @Override // C3.a
    public void a(String str, D3.f fVar) {
        e(str).t().e(fVar);
    }

    synchronized b d(f fVar, String str, InterfaceC1894e interfaceC1894e, E2.b bVar, Executor executor, com.google.firebase.remoteconfig.internal.f fVar2, com.google.firebase.remoteconfig.internal.f fVar3, com.google.firebase.remoteconfig.internal.f fVar4, m mVar, o oVar, t tVar, B3.e eVar) throws Throwable {
        d dVar;
        String str2;
        try {
            try {
                if (this.f13958a.containsKey(str)) {
                    dVar = this;
                    str2 = str;
                } else {
                    dVar = this;
                    str2 = str;
                    b bVar2 = new b(this.f13959b, fVar, interfaceC1894e, o(fVar, str) ? bVar : null, executor, fVar2, fVar3, fVar4, mVar, oVar, tVar, l(fVar, interfaceC1894e, mVar, fVar3, this.f13959b, str, tVar), eVar);
                    bVar2.D();
                    dVar.f13958a.put(str2, bVar2);
                    f13957l.put(str2, bVar2);
                }
                return (b) dVar.f13958a.get(str2);
            } catch (Throwable th) {
                th = th;
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            throw th;
        }
    }

    public synchronized b e(String str) throws Throwable {
        Throwable th;
        try {
            try {
                com.google.firebase.remoteconfig.internal.f fVarF = f(str, "fetch");
                com.google.firebase.remoteconfig.internal.f fVarF2 = f(str, "activate");
                com.google.firebase.remoteconfig.internal.f fVarF3 = f(str, "defaults");
                t tVarN = n(this.f13959b, this.f13965h, str);
                o oVarJ = j(fVarF2, fVarF3);
                final y yVarK = k(this.f13961d, str, this.f13964g);
                if (yVarK != null) {
                    try {
                        oVarJ.b(new com.google.android.gms.common.util.d() { // from class: A3.s
                            @Override // com.google.android.gms.common.util.d
                            public final void accept(Object obj, Object obj2) {
                                yVarK.a((String) obj, (com.google.firebase.remoteconfig.internal.g) obj2);
                            }
                        });
                    } catch (Throwable th2) {
                        th = th2;
                        throw th;
                    }
                }
                return d(this.f13961d, str, this.f13962e, this.f13963f, this.f13960c, fVarF, fVarF2, fVarF3, h(str, fVarF, tVarN), oVarJ, tVarN, m(fVarF2, fVarF3));
            } catch (Throwable th3) {
                th = th3;
                th = th;
                throw th;
            }
        } catch (Throwable th4) {
            th = th4;
        }
    }

    b g() {
        return e("firebase");
    }

    synchronized m h(String str, com.google.firebase.remoteconfig.internal.f fVar, t tVar) {
        try {
        } catch (Throwable th) {
            throw th;
        }
        return new m(this.f13962e, p(this.f13961d) ? this.f13964g : new InterfaceC1868b() { // from class: A3.t
            @Override // r3.InterfaceC1868b
            public final Object get() {
                return com.google.firebase.remoteconfig.d.b();
            }
        }, this.f13960c, f13955j, f13956k, fVar, i(this.f13961d.r().b(), str, tVar), tVar, this.f13966i);
    }

    ConfigFetchHttpClient i(String str, String str2, t tVar) {
        return new ConfigFetchHttpClient(this.f13959b, this.f13961d.r().c(), str, str2, tVar.d(), tVar.d());
    }

    synchronized p l(f fVar, InterfaceC1894e interfaceC1894e, m mVar, com.google.firebase.remoteconfig.internal.f fVar2, Context context, String str, t tVar) {
        return new p(fVar, interfaceC1894e, mVar, fVar2, context, str, tVar, this.f13960c);
    }

    protected d(Context context, ScheduledExecutorService scheduledExecutorService, f fVar, InterfaceC1894e interfaceC1894e, E2.b bVar, InterfaceC1868b interfaceC1868b, boolean z6) {
        this.f13958a = new HashMap();
        this.f13966i = new HashMap();
        this.f13959b = context;
        this.f13960c = scheduledExecutorService;
        this.f13961d = fVar;
        this.f13962e = interfaceC1894e;
        this.f13963f = bVar;
        this.f13964g = interfaceC1868b;
        this.f13965h = fVar.r().c();
        a.c(context);
        if (z6) {
            AbstractC2127m.c(scheduledExecutorService, new Callable() { // from class: com.google.firebase.remoteconfig.c
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return this.f13954m.g();
                }
            });
        }
    }
}
