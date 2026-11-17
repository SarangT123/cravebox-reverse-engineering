package com.facebook.imagepipeline.producers;

import Z0.InterfaceC0457v;
import com.facebook.imagepipeline.request.b;
import com.facebook.react.devsupport.StackTraceHelper;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import q0.C1822h;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: com.facebook.imagepipeline.producers.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C0782e implements d0 {

    /* renamed from: m, reason: collision with root package name */
    private final com.facebook.imagepipeline.request.b f10446m;

    /* renamed from: n, reason: collision with root package name */
    private final String f10447n;

    /* renamed from: o, reason: collision with root package name */
    private final String f10448o;

    /* renamed from: p, reason: collision with root package name */
    private final f0 f10449p;

    /* renamed from: q, reason: collision with root package name */
    private final Object f10450q;

    /* renamed from: r, reason: collision with root package name */
    private final b.c f10451r;

    /* renamed from: s, reason: collision with root package name */
    private final Map f10452s;

    /* renamed from: t, reason: collision with root package name */
    private boolean f10453t;

    /* renamed from: u, reason: collision with root package name */
    private Y0.f f10454u;

    /* renamed from: v, reason: collision with root package name */
    private boolean f10455v;

    /* renamed from: w, reason: collision with root package name */
    private boolean f10456w;

    /* renamed from: x, reason: collision with root package name */
    private final List f10457x;

    /* renamed from: y, reason: collision with root package name */
    private final InterfaceC0457v f10458y;

    /* renamed from: z, reason: collision with root package name */
    public static final Set f10445z = C1822h.c(StackTraceHelper.ID_KEY, "uri_source");

    /* renamed from: A, reason: collision with root package name */
    public static final Object f10444A = new Object();

    public C0782e(com.facebook.imagepipeline.request.b bVar, String str, f0 f0Var, Object obj, b.c cVar, boolean z6, boolean z7, Y0.f fVar, InterfaceC0457v interfaceC0457v) {
        this(bVar, str, null, null, f0Var, obj, cVar, z6, z7, fVar, interfaceC0457v);
    }

    public static void a(List list) {
        if (list == null) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((e0) it.next()).a();
        }
    }

    public static void c(List list) {
        if (list == null) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((e0) it.next()).b();
        }
    }

    public static void d(List list) {
        if (list == null) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((e0) it.next()).d();
        }
    }

    public static void g(List list) {
        if (list == null) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((e0) it.next()).c();
        }
    }

    @Override // com.facebook.imagepipeline.producers.d0
    public synchronized boolean D() {
        return this.f10453t;
    }

    @Override // P0.a
    public Object F(String str) {
        return this.f10452s.get(str);
    }

    @Override // com.facebook.imagepipeline.producers.d0
    public String M() {
        return this.f10448o;
    }

    @Override // P0.a
    public void R(String str, Object obj) {
        if (f10445z.contains(str)) {
            return;
        }
        this.f10452s.put(str, obj);
    }

    @Override // com.facebook.imagepipeline.producers.d0
    public void T(String str) {
        x(str, "default");
    }

    @Override // com.facebook.imagepipeline.producers.d0
    public f0 V() {
        return this.f10449p;
    }

    @Override // com.facebook.imagepipeline.producers.d0
    public synchronized boolean W() {
        return this.f10455v;
    }

    @Override // com.facebook.imagepipeline.producers.d0
    public b.c Y() {
        return this.f10451r;
    }

    @Override // com.facebook.imagepipeline.producers.d0
    public Object f() {
        return this.f10450q;
    }

    @Override // P0.a
    public Map getExtras() {
        return this.f10452s;
    }

    @Override // com.facebook.imagepipeline.producers.d0
    public String getId() {
        return this.f10447n;
    }

    @Override // com.facebook.imagepipeline.producers.d0
    public synchronized Y0.f h() {
        return this.f10454u;
    }

    @Override // com.facebook.imagepipeline.producers.d0
    public com.facebook.imagepipeline.request.b i() {
        return this.f10446m;
    }

    public void j() {
        a(m());
    }

    @Override // com.facebook.imagepipeline.producers.d0
    public void k(e0 e0Var) {
        boolean z6;
        synchronized (this) {
            this.f10457x.add(e0Var);
            z6 = this.f10456w;
        }
        if (z6) {
            e0Var.a();
        }
    }

    public synchronized List m() {
        if (this.f10456w) {
            return null;
        }
        this.f10456w = true;
        return new ArrayList(this.f10457x);
    }

    public synchronized List n(boolean z6) {
        if (z6 == this.f10455v) {
            return null;
        }
        this.f10455v = z6;
        return new ArrayList(this.f10457x);
    }

    public synchronized List o(boolean z6) {
        if (z6 == this.f10453t) {
            return null;
        }
        this.f10453t = z6;
        return new ArrayList(this.f10457x);
    }

    public synchronized List p(Y0.f fVar) {
        if (fVar == this.f10454u) {
            return null;
        }
        this.f10454u = fVar;
        return new ArrayList(this.f10457x);
    }

    @Override // com.facebook.imagepipeline.producers.d0
    public InterfaceC0457v t() {
        return this.f10458y;
    }

    @Override // com.facebook.imagepipeline.producers.d0
    public void x(String str, String str2) {
        this.f10452s.put("origin", str);
        this.f10452s.put("origin_sub", str2);
    }

    @Override // P0.a
    public void y(Map map) {
        if (map == null) {
            return;
        }
        for (Map.Entry entry : map.entrySet()) {
            R((String) entry.getKey(), entry.getValue());
        }
    }

    public C0782e(com.facebook.imagepipeline.request.b bVar, String str, String str2, Map map, f0 f0Var, Object obj, b.c cVar, boolean z6, boolean z7, Y0.f fVar, InterfaceC0457v interfaceC0457v) {
        this.f10446m = bVar;
        this.f10447n = str;
        HashMap map2 = new HashMap();
        this.f10452s = map2;
        map2.put(StackTraceHelper.ID_KEY, str);
        map2.put("uri_source", bVar == null ? "null-request" : bVar.getSourceUri());
        y(map);
        this.f10448o = str2;
        this.f10449p = f0Var;
        this.f10450q = obj == null ? f10444A : obj;
        this.f10451r = cVar;
        this.f10453t = z6;
        this.f10454u = fVar;
        this.f10455v = z7;
        this.f10456w = false;
        this.f10457x = new ArrayList();
        this.f10458y = interfaceC0457v;
    }
}
