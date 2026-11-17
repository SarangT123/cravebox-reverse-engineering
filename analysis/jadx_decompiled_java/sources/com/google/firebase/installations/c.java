package com.google.firebase.installations;

import Q2.t;
import android.text.TextUtils;
import androidx.appcompat.app.y;
import c2.AbstractC0733p;
import com.google.firebase.installations.FirebaseInstallationsException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;
import r3.InterfaceC1868b;
import s3.InterfaceC1894e;
import t3.AbstractC1933d;
import t3.C1931b;
import t3.C1932c;
import u3.AbstractC1979d;
import u3.AbstractC1981f;
import u3.C1978c;
import y2.AbstractC2124j;
import y2.AbstractC2127m;
import y2.C2125k;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class c implements InterfaceC1894e {

    /* renamed from: m, reason: collision with root package name */
    private static final Object f13661m = new Object();

    /* renamed from: n, reason: collision with root package name */
    private static final ThreadFactory f13662n = new a();

    /* renamed from: a, reason: collision with root package name */
    private final com.google.firebase.f f13663a;

    /* renamed from: b, reason: collision with root package name */
    private final C1978c f13664b;

    /* renamed from: c, reason: collision with root package name */
    private final C1932c f13665c;

    /* renamed from: d, reason: collision with root package name */
    private final h f13666d;

    /* renamed from: e, reason: collision with root package name */
    private final t f13667e;

    /* renamed from: f, reason: collision with root package name */
    private final s3.g f13668f;

    /* renamed from: g, reason: collision with root package name */
    private final Object f13669g;

    /* renamed from: h, reason: collision with root package name */
    private final ExecutorService f13670h;

    /* renamed from: i, reason: collision with root package name */
    private final Executor f13671i;

    /* renamed from: j, reason: collision with root package name */
    private String f13672j;

    /* renamed from: k, reason: collision with root package name */
    private Set f13673k;

    /* renamed from: l, reason: collision with root package name */
    private final List f13674l;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class a implements ThreadFactory {

        /* renamed from: m, reason: collision with root package name */
        private final AtomicInteger f13675m = new AtomicInteger(1);

        a() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return new Thread(runnable, String.format("firebase-installations-executor-%d", Integer.valueOf(this.f13675m.getAndIncrement())));
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static /* synthetic */ class b {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f13676a;

        /* renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f13677b;

        static {
            int[] iArr = new int[AbstractC1981f.b.values().length];
            f13677b = iArr;
            try {
                iArr[AbstractC1981f.b.OK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f13677b[AbstractC1981f.b.BAD_CONFIG.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f13677b[AbstractC1981f.b.AUTH_ERROR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            int[] iArr2 = new int[AbstractC1979d.b.values().length];
            f13676a = iArr2;
            try {
                iArr2[AbstractC1979d.b.OK.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f13676a[AbstractC1979d.b.BAD_CONFIG.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    c(final com.google.firebase.f fVar, InterfaceC1868b interfaceC1868b, ExecutorService executorService, Executor executor) {
        this(executorService, executor, fVar, new C1978c(fVar.m(), interfaceC1868b), new C1932c(fVar), h.c(), new t(new InterfaceC1868b() { // from class: s3.a
            @Override // r3.InterfaceC1868b
            public final Object get() {
                return com.google.firebase.installations.c.e(fVar);
            }
        }), new s3.g());
    }

    private synchronized void A(String str) {
        this.f13672j = str;
    }

    private synchronized void B(AbstractC1933d abstractC1933d, AbstractC1933d abstractC1933d2) {
        if (this.f13673k.size() != 0 && !TextUtils.equals(abstractC1933d.d(), abstractC1933d2.d())) {
            Iterator it = this.f13673k.iterator();
            if (it.hasNext()) {
                y.a(it.next());
                abstractC1933d2.d();
                throw null;
            }
        }
    }

    public static /* synthetic */ C1931b e(com.google.firebase.f fVar) {
        return new C1931b(fVar);
    }

    private AbstractC2124j f() {
        C2125k c2125k = new C2125k();
        h(new d(this.f13666d, c2125k));
        return c2125k.a();
    }

    private AbstractC2124j g() {
        C2125k c2125k = new C2125k();
        h(new e(c2125k));
        return c2125k.a();
    }

    private void h(g gVar) {
        synchronized (this.f13669g) {
            this.f13674l.add(gVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i(boolean z6) {
        AbstractC1933d abstractC1933dX;
        AbstractC1933d abstractC1933dR = r();
        try {
            if (abstractC1933dR.i() || abstractC1933dR.l()) {
                abstractC1933dX = x(abstractC1933dR);
            } else {
                if (!z6 && !this.f13666d.f(abstractC1933dR)) {
                    return;
                }
                abstractC1933dX = k(abstractC1933dR);
            }
            u(abstractC1933dX);
            B(abstractC1933dR, abstractC1933dX);
            if (abstractC1933dX.k()) {
                A(abstractC1933dX.d());
            }
            if (abstractC1933dX.i()) {
                y(new FirebaseInstallationsException(FirebaseInstallationsException.a.BAD_CONFIG));
            } else if (abstractC1933dX.j()) {
                y(new IOException("Installation ID could not be validated with the Firebase servers (maybe it was deleted). Firebase Installations will need to create a new Installation ID and auth token. Please retry your last request."));
            } else {
                z(abstractC1933dX);
            }
        } catch (FirebaseInstallationsException e6) {
            y(e6);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void j(final boolean z6) {
        AbstractC1933d abstractC1933dS = s();
        if (z6) {
            abstractC1933dS = abstractC1933dS.p();
        }
        z(abstractC1933dS);
        this.f13671i.execute(new Runnable() { // from class: s3.d
            @Override // java.lang.Runnable
            public final void run() {
                this.f17249m.i(z6);
            }
        });
    }

    private AbstractC1933d k(AbstractC1933d abstractC1933d) throws FirebaseInstallationsException {
        AbstractC1981f abstractC1981fE = this.f13664b.e(l(), abstractC1933d.d(), t(), abstractC1933d.f());
        int i6 = b.f13677b[abstractC1981fE.b().ordinal()];
        if (i6 == 1) {
            return abstractC1933d.o(abstractC1981fE.c(), abstractC1981fE.d(), this.f13666d.b());
        }
        if (i6 == 2) {
            return abstractC1933d.q("BAD CONFIG");
        }
        if (i6 != 3) {
            throw new FirebaseInstallationsException("Firebase Installations Service is unavailable. Please try again later.", FirebaseInstallationsException.a.UNAVAILABLE);
        }
        A(null);
        return abstractC1933d.r();
    }

    private synchronized String n() {
        return this.f13672j;
    }

    private C1931b o() {
        return (C1931b) this.f13667e.get();
    }

    public static c p() {
        return q(com.google.firebase.f.o());
    }

    public static c q(com.google.firebase.f fVar) {
        AbstractC0733p.b(fVar != null, "Null is not a valid value of FirebaseApp.");
        return (c) fVar.k(InterfaceC1894e.class);
    }

    /* JADX WARN: Finally extract failed */
    private AbstractC1933d r() {
        AbstractC1933d abstractC1933dD;
        synchronized (f13661m) {
            try {
                com.google.firebase.installations.b bVarA = com.google.firebase.installations.b.a(this.f13663a.m(), "generatefid.lock");
                try {
                    abstractC1933dD = this.f13665c.d();
                    if (bVarA != null) {
                        bVarA.b();
                    }
                } catch (Throwable th) {
                    if (bVarA != null) {
                        bVarA.b();
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return abstractC1933dD;
    }

    /* JADX WARN: Finally extract failed */
    private AbstractC1933d s() {
        AbstractC1933d abstractC1933dD;
        synchronized (f13661m) {
            try {
                com.google.firebase.installations.b bVarA = com.google.firebase.installations.b.a(this.f13663a.m(), "generatefid.lock");
                try {
                    abstractC1933dD = this.f13665c.d();
                    if (abstractC1933dD.j()) {
                        abstractC1933dD = this.f13665c.b(abstractC1933dD.t(w(abstractC1933dD)));
                    }
                    if (bVarA != null) {
                        bVarA.b();
                    }
                } catch (Throwable th) {
                    if (bVarA != null) {
                        bVarA.b();
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return abstractC1933dD;
    }

    /* JADX WARN: Finally extract failed */
    private void u(AbstractC1933d abstractC1933d) {
        synchronized (f13661m) {
            try {
                com.google.firebase.installations.b bVarA = com.google.firebase.installations.b.a(this.f13663a.m(), "generatefid.lock");
                try {
                    this.f13665c.b(abstractC1933d);
                    if (bVarA != null) {
                        bVarA.b();
                    }
                } catch (Throwable th) {
                    if (bVarA != null) {
                        bVarA.b();
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    private void v() {
        AbstractC0733p.g(m(), "Please set your Application ID. A valid Firebase App ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.");
        AbstractC0733p.g(t(), "Please set your Project ID. A valid Firebase Project ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.");
        AbstractC0733p.g(l(), "Please set a valid API key. A Firebase API key is required to communicate with Firebase server APIs: It authenticates your project with Google.Please refer to https://firebase.google.com/support/privacy/init-options.");
        AbstractC0733p.b(h.h(m()), "Please set your Application ID. A valid Firebase App ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.");
        AbstractC0733p.b(h.g(l()), "Please set a valid API key. A Firebase API key is required to communicate with Firebase server APIs: It authenticates your project with Google.Please refer to https://firebase.google.com/support/privacy/init-options.");
    }

    private String w(AbstractC1933d abstractC1933d) {
        if ((!this.f13663a.q().equals("CHIME_ANDROID_SDK") && !this.f13663a.y()) || !abstractC1933d.m()) {
            return this.f13668f.a();
        }
        String strF = o().f();
        return TextUtils.isEmpty(strF) ? this.f13668f.a() : strF;
    }

    private AbstractC1933d x(AbstractC1933d abstractC1933d) throws FirebaseInstallationsException {
        AbstractC1979d abstractC1979dD = this.f13664b.d(l(), abstractC1933d.d(), t(), m(), (abstractC1933d.d() == null || abstractC1933d.d().length() != 11) ? null : o().i());
        int i6 = b.f13676a[abstractC1979dD.e().ordinal()];
        if (i6 == 1) {
            return abstractC1933d.s(abstractC1979dD.c(), abstractC1979dD.d(), this.f13666d.b(), abstractC1979dD.b().c(), abstractC1979dD.b().d());
        }
        if (i6 == 2) {
            return abstractC1933d.q("BAD CONFIG");
        }
        throw new FirebaseInstallationsException("Firebase Installations Service is unavailable. Please try again later.", FirebaseInstallationsException.a.UNAVAILABLE);
    }

    private void y(Exception exc) {
        synchronized (this.f13669g) {
            try {
                Iterator it = this.f13674l.iterator();
                while (it.hasNext()) {
                    if (((g) it.next()).a(exc)) {
                        it.remove();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void z(AbstractC1933d abstractC1933d) {
        synchronized (this.f13669g) {
            try {
                Iterator it = this.f13674l.iterator();
                while (it.hasNext()) {
                    if (((g) it.next()).b(abstractC1933d)) {
                        it.remove();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // s3.InterfaceC1894e
    public AbstractC2124j a(final boolean z6) {
        v();
        AbstractC2124j abstractC2124jF = f();
        this.f13670h.execute(new Runnable() { // from class: s3.c
            @Override // java.lang.Runnable
            public final void run() {
                this.f17247m.j(z6);
            }
        });
        return abstractC2124jF;
    }

    @Override // s3.InterfaceC1894e
    public AbstractC2124j getId() {
        v();
        String strN = n();
        if (strN != null) {
            return AbstractC2127m.e(strN);
        }
        AbstractC2124j abstractC2124jG = g();
        this.f13670h.execute(new Runnable() { // from class: s3.b
            @Override // java.lang.Runnable
            public final void run() {
                this.f17246m.j(false);
            }
        });
        return abstractC2124jG;
    }

    String l() {
        return this.f13663a.r().b();
    }

    String m() {
        return this.f13663a.r().c();
    }

    String t() {
        return this.f13663a.r().g();
    }

    c(ExecutorService executorService, Executor executor, com.google.firebase.f fVar, C1978c c1978c, C1932c c1932c, h hVar, t tVar, s3.g gVar) {
        this.f13669g = new Object();
        this.f13673k = new HashSet();
        this.f13674l = new ArrayList();
        this.f13663a = fVar;
        this.f13664b = c1978c;
        this.f13665c = c1932c;
        this.f13666d = hVar;
        this.f13667e = tVar;
        this.f13668f = gVar;
        this.f13670h = executorService;
        this.f13671i = executor;
    }
}
