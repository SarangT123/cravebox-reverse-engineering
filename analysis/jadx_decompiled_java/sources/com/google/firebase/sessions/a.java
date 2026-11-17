package com.google.firebase.sessions;

import E3.C0298i;
import E3.C0301l;
import E3.C0309u;
import E3.D;
import E3.I;
import E3.O;
import E3.Q;
import E3.U;
import E3.V;
import E3.X;
import H3.k;
import H3.n;
import X4.i;
import android.content.Context;
import com.google.firebase.sessions.b;
import r3.InterfaceC1868b;
import s3.InterfaceC1894e;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class a {

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    private static final class b implements b.a {

        /* renamed from: a, reason: collision with root package name */
        private Context f14126a;

        /* renamed from: b, reason: collision with root package name */
        private i f14127b;

        /* renamed from: c, reason: collision with root package name */
        private i f14128c;

        /* renamed from: d, reason: collision with root package name */
        private com.google.firebase.f f14129d;

        /* renamed from: e, reason: collision with root package name */
        private InterfaceC1894e f14130e;

        /* renamed from: f, reason: collision with root package name */
        private InterfaceC1868b f14131f;

        private b() {
        }

        @Override // com.google.firebase.sessions.b.a
        public com.google.firebase.sessions.b build() {
            G3.d.a(this.f14126a, Context.class);
            G3.d.a(this.f14127b, i.class);
            G3.d.a(this.f14128c, i.class);
            G3.d.a(this.f14129d, com.google.firebase.f.class);
            G3.d.a(this.f14130e, InterfaceC1894e.class);
            G3.d.a(this.f14131f, InterfaceC1868b.class);
            return new c(this.f14126a, this.f14127b, this.f14128c, this.f14129d, this.f14130e, this.f14131f);
        }

        @Override // com.google.firebase.sessions.b.a
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public b f(Context context) {
            this.f14126a = (Context) G3.d.b(context);
            return this;
        }

        @Override // com.google.firebase.sessions.b.a
        /* renamed from: h, reason: merged with bridge method [inline-methods] */
        public b e(i iVar) {
            this.f14127b = (i) G3.d.b(iVar);
            return this;
        }

        @Override // com.google.firebase.sessions.b.a
        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public b a(i iVar) {
            this.f14128c = (i) G3.d.b(iVar);
            return this;
        }

        @Override // com.google.firebase.sessions.b.a
        /* renamed from: j, reason: merged with bridge method [inline-methods] */
        public b b(com.google.firebase.f fVar) {
            this.f14129d = (com.google.firebase.f) G3.d.b(fVar);
            return this;
        }

        @Override // com.google.firebase.sessions.b.a
        /* renamed from: k, reason: merged with bridge method [inline-methods] */
        public b c(InterfaceC1894e interfaceC1894e) {
            this.f14130e = (InterfaceC1894e) G3.d.b(interfaceC1894e);
            return this;
        }

        @Override // com.google.firebase.sessions.b.a
        /* renamed from: l, reason: merged with bridge method [inline-methods] */
        public b d(InterfaceC1868b interfaceC1868b) {
            this.f14131f = (InterfaceC1868b) G3.d.b(interfaceC1868b);
            return this;
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    private static final class c implements com.google.firebase.sessions.b {

        /* renamed from: a, reason: collision with root package name */
        private final c f14132a;

        /* renamed from: b, reason: collision with root package name */
        private G3.e f14133b;

        /* renamed from: c, reason: collision with root package name */
        private G3.e f14134c;

        /* renamed from: d, reason: collision with root package name */
        private G3.e f14135d;

        /* renamed from: e, reason: collision with root package name */
        private G3.e f14136e;

        /* renamed from: f, reason: collision with root package name */
        private G3.e f14137f;

        /* renamed from: g, reason: collision with root package name */
        private G3.e f14138g;

        /* renamed from: h, reason: collision with root package name */
        private G3.e f14139h;

        /* renamed from: i, reason: collision with root package name */
        private G3.e f14140i;

        /* renamed from: j, reason: collision with root package name */
        private G3.e f14141j;

        /* renamed from: k, reason: collision with root package name */
        private G3.e f14142k;

        /* renamed from: l, reason: collision with root package name */
        private G3.e f14143l;

        /* renamed from: m, reason: collision with root package name */
        private G3.e f14144m;

        /* renamed from: n, reason: collision with root package name */
        private G3.e f14145n;

        /* renamed from: o, reason: collision with root package name */
        private G3.e f14146o;

        /* renamed from: p, reason: collision with root package name */
        private G3.e f14147p;

        /* renamed from: q, reason: collision with root package name */
        private G3.e f14148q;

        /* renamed from: r, reason: collision with root package name */
        private G3.e f14149r;

        /* renamed from: s, reason: collision with root package name */
        private G3.e f14150s;

        /* renamed from: t, reason: collision with root package name */
        private G3.e f14151t;

        /* renamed from: u, reason: collision with root package name */
        private G3.e f14152u;

        /* renamed from: v, reason: collision with root package name */
        private G3.e f14153v;

        /* renamed from: w, reason: collision with root package name */
        private G3.e f14154w;

        /* renamed from: x, reason: collision with root package name */
        private G3.e f14155x;

        /* renamed from: y, reason: collision with root package name */
        private G3.e f14156y;

        private void c(Context context, i iVar, i iVar2, com.google.firebase.f fVar, InterfaceC1894e interfaceC1894e, InterfaceC1868b interfaceC1868b) {
            this.f14133b = G3.c.a(fVar);
            G3.b bVarA = G3.c.a(context);
            this.f14134c = bVarA;
            this.f14135d = G3.a.a(H3.c.a(bVarA));
            this.f14136e = G3.a.a(f.a());
            this.f14137f = G3.c.a(interfaceC1894e);
            this.f14138g = G3.a.a(com.google.firebase.sessions.c.b(this.f14133b));
            G3.b bVarA2 = G3.c.a(iVar2);
            this.f14139h = bVarA2;
            this.f14140i = G3.a.a(H3.f.a(this.f14138g, bVarA2));
            this.f14141j = G3.c.a(iVar);
            G3.e eVarA = G3.a.a(d.a(this.f14134c, this.f14139h));
            this.f14142k = eVarA;
            G3.e eVarA2 = G3.a.a(n.a(this.f14141j, this.f14136e, eVarA));
            this.f14143l = eVarA2;
            G3.e eVarA3 = G3.a.a(H3.g.a(this.f14136e, this.f14137f, this.f14138g, this.f14140i, eVarA2));
            this.f14144m = eVarA3;
            this.f14145n = G3.a.a(k.a(this.f14135d, eVarA3));
            G3.e eVarA4 = G3.a.a(g.a());
            this.f14146o = eVarA4;
            this.f14147p = G3.a.a(Q.a(this.f14136e, eVarA4));
            G3.b bVarA3 = G3.c.a(interfaceC1868b);
            this.f14148q = bVarA3;
            G3.e eVarA5 = G3.a.a(C0298i.a(bVarA3));
            this.f14149r = eVarA5;
            this.f14150s = G3.a.a(O.a(this.f14133b, this.f14137f, this.f14145n, eVarA5, this.f14141j));
            G3.e eVarA6 = G3.a.a(I.a(this.f14147p));
            this.f14151t = eVarA6;
            this.f14152u = G3.a.a(e.a(this.f14134c, this.f14139h, eVarA6));
            G3.e eVarA7 = G3.a.a(D.a(this.f14134c, this.f14146o));
            this.f14153v = eVarA7;
            G3.e eVarA8 = G3.a.a(X.a(this.f14145n, this.f14147p, this.f14150s, this.f14136e, this.f14152u, eVarA7, this.f14141j));
            this.f14154w = eVarA8;
            G3.e eVarA9 = G3.a.a(U.a(eVarA8));
            this.f14155x = eVarA9;
            this.f14156y = G3.a.a(C0309u.a(this.f14133b, this.f14145n, this.f14141j, eVarA9));
        }

        @Override // com.google.firebase.sessions.b
        public C0301l a() {
            return (C0301l) this.f14156y.get();
        }

        @Override // com.google.firebase.sessions.b
        public V b() {
            return (V) this.f14154w.get();
        }

        private c(Context context, i iVar, i iVar2, com.google.firebase.f fVar, InterfaceC1894e interfaceC1894e, InterfaceC1868b interfaceC1868b) {
            this.f14132a = this;
            c(context, iVar, iVar2, fVar, interfaceC1894e, interfaceC1868b);
        }
    }

    public static b.a a() {
        return new b();
    }
}
