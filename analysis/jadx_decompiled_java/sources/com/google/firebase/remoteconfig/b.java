package com.google.firebase.remoteconfig;

import A3.q;
import B3.e;
import R2.j;
import android.content.Context;
import android.util.Log;
import com.google.firebase.abt.AbtException;
import com.google.firebase.f;
import com.google.firebase.remoteconfig.internal.g;
import com.google.firebase.remoteconfig.internal.m;
import com.google.firebase.remoteconfig.internal.o;
import com.google.firebase.remoteconfig.internal.p;
import com.google.firebase.remoteconfig.internal.t;
import com.google.firebase.remoteconfig.internal.v;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import s3.InterfaceC1894e;
import y2.AbstractC2124j;
import y2.AbstractC2127m;
import y2.InterfaceC2117c;
import y2.InterfaceC2123i;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class b {

    /* renamed from: n, reason: collision with root package name */
    public static final byte[] f13940n = new byte[0];

    /* renamed from: a, reason: collision with root package name */
    private final Context f13941a;

    /* renamed from: b, reason: collision with root package name */
    private final f f13942b;

    /* renamed from: c, reason: collision with root package name */
    private final E2.b f13943c;

    /* renamed from: d, reason: collision with root package name */
    private final Executor f13944d;

    /* renamed from: e, reason: collision with root package name */
    private final com.google.firebase.remoteconfig.internal.f f13945e;

    /* renamed from: f, reason: collision with root package name */
    private final com.google.firebase.remoteconfig.internal.f f13946f;

    /* renamed from: g, reason: collision with root package name */
    private final com.google.firebase.remoteconfig.internal.f f13947g;

    /* renamed from: h, reason: collision with root package name */
    private final m f13948h;

    /* renamed from: i, reason: collision with root package name */
    private final o f13949i;

    /* renamed from: j, reason: collision with root package name */
    private final t f13950j;

    /* renamed from: k, reason: collision with root package name */
    private final InterfaceC1894e f13951k;

    /* renamed from: l, reason: collision with root package name */
    private final p f13952l;

    /* renamed from: m, reason: collision with root package name */
    private final e f13953m;

    b(Context context, f fVar, InterfaceC1894e interfaceC1894e, E2.b bVar, Executor executor, com.google.firebase.remoteconfig.internal.f fVar2, com.google.firebase.remoteconfig.internal.f fVar3, com.google.firebase.remoteconfig.internal.f fVar4, m mVar, o oVar, t tVar, p pVar, e eVar) {
        this.f13941a = context;
        this.f13942b = fVar;
        this.f13951k = interfaceC1894e;
        this.f13943c = bVar;
        this.f13944d = executor;
        this.f13945e = fVar2;
        this.f13946f = fVar3;
        this.f13947g = fVar4;
        this.f13948h = mVar;
        this.f13949i = oVar;
        this.f13950j = tVar;
        this.f13952l = pVar;
        this.f13953m = eVar;
    }

    private AbstractC2124j C(Map map) {
        try {
            return this.f13947g.i(g.l().b(map).a()).o(j.a(), new InterfaceC2123i() { // from class: A3.g
                @Override // y2.InterfaceC2123i
                public final AbstractC2124j a(Object obj) {
                    return AbstractC2127m.e(null);
                }
            });
        } catch (JSONException e6) {
            Log.e("FirebaseRemoteConfig", "The provided defaults map could not be processed.", e6);
            return AbstractC2127m.e(null);
        }
    }

    static List E(JSONArray jSONArray) throws JSONException {
        ArrayList arrayList = new ArrayList();
        for (int i6 = 0; i6 < jSONArray.length(); i6++) {
            HashMap map = new HashMap();
            JSONObject jSONObject = jSONArray.getJSONObject(i6);
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                map.put(next, jSONObject.getString(next));
            }
            arrayList.add(map);
        }
        return arrayList;
    }

    public static /* synthetic */ Void a(b bVar, q qVar) {
        bVar.f13950j.n(qVar);
        return null;
    }

    public static /* synthetic */ Void c(b bVar, a aVar) {
        bVar.f13950j.o(aVar.f13938a);
        return null;
    }

    public static /* synthetic */ A3.p e(AbstractC2124j abstractC2124j, AbstractC2124j abstractC2124j2) {
        return (A3.p) abstractC2124j.j();
    }

    public static /* synthetic */ AbstractC2124j i(final b bVar, AbstractC2124j abstractC2124j, AbstractC2124j abstractC2124j2, AbstractC2124j abstractC2124j3) {
        bVar.getClass();
        if (!abstractC2124j.n() || abstractC2124j.j() == null) {
            return AbstractC2127m.e(Boolean.FALSE);
        }
        g gVar = (g) abstractC2124j.j();
        return (!abstractC2124j2.n() || u(gVar, (g) abstractC2124j2.j())) ? bVar.f13946f.i(gVar).g(bVar.f13944d, new InterfaceC2117c() { // from class: A3.l
            @Override // y2.InterfaceC2117c
            public final Object a(AbstractC2124j abstractC2124j4) {
                return Boolean.valueOf(this.f63a.v(abstractC2124j4));
            }
        }) : AbstractC2127m.e(Boolean.FALSE);
    }

    public static /* synthetic */ Void j(b bVar) {
        bVar.f13946f.d();
        bVar.f13945e.d();
        bVar.f13947g.d();
        bVar.f13950j.a();
        return null;
    }

    public static b s(f fVar) {
        return ((d) fVar.k(d.class)).g();
    }

    private static boolean u(g gVar, g gVar2) {
        return gVar2 == null || !gVar.h().equals(gVar2.h());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean v(AbstractC2124j abstractC2124j) throws JSONException {
        if (!abstractC2124j.n()) {
            return false;
        }
        this.f13945e.d();
        g gVar = (g) abstractC2124j.j();
        if (gVar == null) {
            Log.e("FirebaseRemoteConfig", "Activated configs written to disk are null.");
            return true;
        }
        F(gVar.e());
        this.f13953m.d(gVar);
        return true;
    }

    public AbstractC2124j A(int i6) {
        return C(v.a(this.f13941a, i6));
    }

    public AbstractC2124j B(Map map) {
        HashMap map2 = new HashMap();
        for (Map.Entry entry : map.entrySet()) {
            Object value = entry.getValue();
            if (value instanceof byte[]) {
                map2.put((String) entry.getKey(), new String((byte[]) value));
            } else {
                map2.put((String) entry.getKey(), value.toString());
            }
        }
        return C(map2);
    }

    void D() {
        this.f13946f.e();
        this.f13947g.e();
        this.f13945e.e();
    }

    void F(JSONArray jSONArray) {
        if (this.f13943c == null) {
            return;
        }
        try {
            this.f13943c.m(E(jSONArray));
        } catch (AbtException e6) {
            Log.w("FirebaseRemoteConfig", "Could not update ABT experiments.", e6);
        } catch (JSONException e7) {
            Log.e("FirebaseRemoteConfig", "Could not parse ABT experiments from the JSON response.", e7);
        }
    }

    public AbstractC2124j k() {
        final AbstractC2124j abstractC2124jE = this.f13945e.e();
        final AbstractC2124j abstractC2124jE2 = this.f13946f.e();
        return AbstractC2127m.j(abstractC2124jE, abstractC2124jE2).h(this.f13944d, new InterfaceC2117c() { // from class: A3.e
            @Override // y2.InterfaceC2117c
            public final Object a(AbstractC2124j abstractC2124j) {
                return com.google.firebase.remoteconfig.b.i(this.f56a, abstractC2124jE, abstractC2124jE2, abstractC2124j);
            }
        });
    }

    public A3.d l(A3.c cVar) {
        return this.f13952l.b(cVar);
    }

    public AbstractC2124j m() {
        AbstractC2124j abstractC2124jE = this.f13946f.e();
        AbstractC2124j abstractC2124jE2 = this.f13947g.e();
        AbstractC2124j abstractC2124jE3 = this.f13945e.e();
        final AbstractC2124j abstractC2124jC = AbstractC2127m.c(this.f13944d, new Callable() { // from class: A3.i
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.f60m.r();
            }
        });
        return AbstractC2127m.j(abstractC2124jE, abstractC2124jE2, abstractC2124jE3, abstractC2124jC, this.f13951k.getId(), this.f13951k.a(false)).g(this.f13944d, new InterfaceC2117c() { // from class: A3.j
            @Override // y2.InterfaceC2117c
            public final Object a(AbstractC2124j abstractC2124j) {
                return com.google.firebase.remoteconfig.b.e(abstractC2124jC, abstractC2124j);
            }
        });
    }

    public AbstractC2124j n() {
        return this.f13948h.i().o(j.a(), new InterfaceC2123i() { // from class: A3.f
            @Override // y2.InterfaceC2123i
            public final AbstractC2124j a(Object obj) {
                return AbstractC2127m.e(null);
            }
        });
    }

    public AbstractC2124j o(long j6) {
        return this.f13948h.j(j6).o(j.a(), new InterfaceC2123i() { // from class: A3.m
            @Override // y2.InterfaceC2123i
            public final AbstractC2124j a(Object obj) {
                return AbstractC2127m.e(null);
            }
        });
    }

    public AbstractC2124j p() {
        return n().o(this.f13944d, new InterfaceC2123i() { // from class: A3.k
            @Override // y2.InterfaceC2123i
            public final AbstractC2124j a(Object obj) {
                return this.f62a.k();
            }
        });
    }

    public Map q() {
        return this.f13949i.d();
    }

    public A3.p r() {
        return this.f13950j.e();
    }

    e t() {
        return this.f13953m;
    }

    public AbstractC2124j w() {
        return AbstractC2127m.c(this.f13944d, new Callable() { // from class: A3.h
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return com.google.firebase.remoteconfig.b.j(this.f59m);
            }
        });
    }

    public AbstractC2124j x(final q qVar) {
        return AbstractC2127m.c(this.f13944d, new Callable() { // from class: A3.o
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return com.google.firebase.remoteconfig.b.a(this.f66m, qVar);
            }
        });
    }

    void y(boolean z6) {
        this.f13952l.e(z6);
    }

    public AbstractC2124j z(final a aVar) {
        return AbstractC2127m.c(this.f13944d, new Callable() { // from class: A3.n
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return com.google.firebase.remoteconfig.b.c(this.f64m, aVar);
            }
        });
    }
}
