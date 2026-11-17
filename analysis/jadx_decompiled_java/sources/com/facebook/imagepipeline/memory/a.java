package com.facebook.imagepipeline.memory;

import java.util.LinkedList;
import java.util.Queue;
import q0.AbstractC1825k;
import r0.AbstractC1855a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
class a {

    /* renamed from: a, reason: collision with root package name */
    public final int f10268a;

    /* renamed from: b, reason: collision with root package name */
    public final int f10269b;

    /* renamed from: c, reason: collision with root package name */
    final Queue f10270c;

    /* renamed from: d, reason: collision with root package name */
    private final boolean f10271d;

    /* renamed from: e, reason: collision with root package name */
    private int f10272e;

    public a(int i6, int i7, int i8, boolean z6) {
        AbstractC1825k.i(i6 > 0);
        AbstractC1825k.i(i7 >= 0);
        AbstractC1825k.i(i8 >= 0);
        this.f10268a = i6;
        this.f10269b = i7;
        this.f10270c = new LinkedList();
        this.f10272e = i8;
        this.f10271d = z6;
    }

    void a(Object obj) {
        this.f10270c.add(obj);
    }

    public void b() {
        AbstractC1825k.i(this.f10272e > 0);
        this.f10272e--;
    }

    public Object c() {
        Object objG = g();
        if (objG != null) {
            this.f10272e++;
        }
        return objG;
    }

    int d() {
        return this.f10270c.size();
    }

    public void e() {
        this.f10272e++;
    }

    public boolean f() {
        return this.f10272e + d() > this.f10269b;
    }

    public Object g() {
        return this.f10270c.poll();
    }

    public void h(Object obj) {
        AbstractC1825k.g(obj);
        if (this.f10271d) {
            AbstractC1825k.i(this.f10272e > 0);
            this.f10272e--;
            a(obj);
        } else {
            int i6 = this.f10272e;
            if (i6 <= 0) {
                AbstractC1855a.o("BUCKET", "Tried to release value %s from an empty bucket!", obj);
            } else {
                this.f10272e = i6 - 1;
                a(obj);
            }
        }
    }
}
