package com.google.android.gms.common.api;

import android.accounts.Account;
import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import androidx.appcompat.app.y;
import b2.AbstractC0680p;
import b2.AbstractServiceConnectionC0674j;
import b2.BinderC0657S;
import b2.C0641B;
import b2.C0646G;
import b2.C0665a;
import b2.C0666b;
import b2.C0669e;
import b2.C0684t;
import b2.InterfaceC0678n;
import c2.AbstractC0720c;
import c2.AbstractC0733p;
import c2.C0721d;
import com.google.android.gms.common.api.a;
import java.util.Collections;
import y2.AbstractC2124j;
import y2.C2125k;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class b {

    /* renamed from: a, reason: collision with root package name */
    private final Context f11353a;

    /* renamed from: b, reason: collision with root package name */
    private final String f11354b;

    /* renamed from: c, reason: collision with root package name */
    private final com.google.android.gms.common.api.a f11355c;

    /* renamed from: d, reason: collision with root package name */
    private final a.d f11356d;

    /* renamed from: e, reason: collision with root package name */
    private final C0666b f11357e;

    /* renamed from: f, reason: collision with root package name */
    private final Looper f11358f;

    /* renamed from: g, reason: collision with root package name */
    private final int f11359g;

    /* renamed from: h, reason: collision with root package name */
    private final c f11360h;

    /* renamed from: i, reason: collision with root package name */
    private final InterfaceC0678n f11361i;

    /* renamed from: j, reason: collision with root package name */
    protected final C0669e f11362j;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static class a {

        /* renamed from: c, reason: collision with root package name */
        public static final a f11363c = new C0210a().a();

        /* renamed from: a, reason: collision with root package name */
        public final InterfaceC0678n f11364a;

        /* renamed from: b, reason: collision with root package name */
        public final Looper f11365b;

        /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
        /* renamed from: com.google.android.gms.common.api.b$a$a, reason: collision with other inner class name */
        public static class C0210a {

            /* renamed from: a, reason: collision with root package name */
            private InterfaceC0678n f11366a;

            /* renamed from: b, reason: collision with root package name */
            private Looper f11367b;

            /* JADX WARN: Multi-variable type inference failed */
            public a a() {
                if (this.f11366a == null) {
                    this.f11366a = new C0665a();
                }
                if (this.f11367b == null) {
                    this.f11367b = Looper.getMainLooper();
                }
                return new a(this.f11366a, this.f11367b);
            }

            public C0210a b(InterfaceC0678n interfaceC0678n) {
                AbstractC0733p.m(interfaceC0678n, "StatusExceptionMapper must not be null.");
                this.f11366a = interfaceC0678n;
                return this;
            }
        }

        private a(InterfaceC0678n interfaceC0678n, Account account, Looper looper) {
            this.f11364a = interfaceC0678n;
            this.f11365b = looper;
        }
    }

    private b(Context context, Activity activity, com.google.android.gms.common.api.a aVar, a.d dVar, a aVar2) {
        AbstractC0733p.m(context, "Null context is not permitted.");
        AbstractC0733p.m(aVar, "Api must not be null.");
        AbstractC0733p.m(aVar2, "Settings must not be null; use Settings.DEFAULT_SETTINGS instead.");
        Context context2 = (Context) AbstractC0733p.m(context.getApplicationContext(), "The provided context did not have an application context.");
        this.f11353a = context2;
        String attributionTag = Build.VERSION.SDK_INT >= 30 ? context.getAttributionTag() : f(context);
        this.f11354b = attributionTag;
        this.f11355c = aVar;
        this.f11356d = dVar;
        this.f11358f = aVar2.f11365b;
        C0666b c0666bA = C0666b.a(aVar, dVar, attributionTag);
        this.f11357e = c0666bA;
        this.f11360h = new C0646G(this);
        C0669e c0669eU = C0669e.u(context2);
        this.f11362j = c0669eU;
        this.f11359g = c0669eU.l();
        this.f11361i = aVar2.f11364a;
        if (activity != null && !(activity instanceof GoogleApiActivity) && Looper.myLooper() == Looper.getMainLooper()) {
            C0684t.u(activity, c0669eU, c0666bA);
        }
        c0669eU.F(this);
    }

    private final com.google.android.gms.common.api.internal.a n(int i6, com.google.android.gms.common.api.internal.a aVar) {
        aVar.i();
        this.f11362j.A(this, i6, aVar);
        return aVar;
    }

    private final AbstractC2124j o(int i6, AbstractC0680p abstractC0680p) {
        C2125k c2125k = new C2125k();
        this.f11362j.B(this, i6, abstractC0680p, c2125k, this.f11361i);
        return c2125k.a();
    }

    public c b() {
        return this.f11360h;
    }

    protected C0721d.a c() {
        C0721d.a aVar = new C0721d.a();
        aVar.d(null);
        aVar.c(Collections.EMPTY_SET);
        aVar.e(this.f11353a.getClass().getName());
        aVar.b(this.f11353a.getPackageName());
        return aVar;
    }

    public AbstractC2124j d(AbstractC0680p abstractC0680p) {
        return o(2, abstractC0680p);
    }

    public com.google.android.gms.common.api.internal.a e(com.google.android.gms.common.api.internal.a aVar) {
        n(1, aVar);
        return aVar;
    }

    protected String f(Context context) {
        return null;
    }

    public final C0666b g() {
        return this.f11357e;
    }

    public Context h() {
        return this.f11353a;
    }

    protected String i() {
        return this.f11354b;
    }

    public Looper j() {
        return this.f11358f;
    }

    public final int k() {
        return this.f11359g;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final a.f l(Looper looper, C0641B c0641b) {
        C0721d c0721dA = c().a();
        a.f fVarB = ((a.AbstractC0209a) AbstractC0733p.l(this.f11355c.a())).b(this.f11353a, looper, c0721dA, this.f11356d, c0641b, c0641b);
        String strI = i();
        if (strI != null && (fVarB instanceof AbstractC0720c)) {
            ((AbstractC0720c) fVarB).P(strI);
        }
        if (strI == null || !(fVarB instanceof AbstractServiceConnectionC0674j)) {
            return fVarB;
        }
        y.a(fVarB);
        throw null;
    }

    public final BinderC0657S m(Context context, Handler handler) {
        return new BinderC0657S(context, handler, c().a());
    }

    public b(Context context, com.google.android.gms.common.api.a aVar, a.d dVar, a aVar2) {
        this(context, null, aVar, dVar, aVar2);
    }
}
