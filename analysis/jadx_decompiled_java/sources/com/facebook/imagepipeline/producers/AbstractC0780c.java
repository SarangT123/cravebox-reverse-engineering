package com.facebook.imagepipeline.producers;

import r0.AbstractC1855a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: com.facebook.imagepipeline.producers.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0780c implements InterfaceC0791n {

    /* renamed from: a, reason: collision with root package name */
    private boolean f10443a = false;

    public static boolean a(int i6) {
        return (i6 & 1) == 1;
    }

    public static boolean f(int i6) {
        return !a(i6);
    }

    public static boolean m(int i6, int i7) {
        return (i6 & i7) != 0;
    }

    public static boolean n(int i6, int i7) {
        return (i6 & i7) == i7;
    }

    public static int o(int i6, int i7) {
        return i6 & (~i7);
    }

    @Override // com.facebook.imagepipeline.producers.InterfaceC0791n
    public synchronized void b(Throwable th) {
        if (this.f10443a) {
            return;
        }
        this.f10443a = true;
        try {
            h(th);
        } catch (Exception e6) {
            k(e6);
        }
    }

    @Override // com.facebook.imagepipeline.producers.InterfaceC0791n
    public synchronized void c() {
        if (this.f10443a) {
            return;
        }
        this.f10443a = true;
        try {
            g();
        } catch (Exception e6) {
            k(e6);
        }
    }

    @Override // com.facebook.imagepipeline.producers.InterfaceC0791n
    public synchronized void d(float f6) {
        if (this.f10443a) {
            return;
        }
        try {
            j(f6);
        } catch (Exception e6) {
            k(e6);
        }
    }

    @Override // com.facebook.imagepipeline.producers.InterfaceC0791n
    public synchronized void e(Object obj, int i6) {
        if (this.f10443a) {
            return;
        }
        this.f10443a = a(i6);
        try {
            i(obj, i6);
        } catch (Exception e6) {
            k(e6);
        }
    }

    protected abstract void g();

    protected abstract void h(Throwable th);

    protected abstract void i(Object obj, int i6);

    protected abstract void j(float f6);

    protected void k(Exception exc) {
        AbstractC1855a.M(getClass(), "unhandled exception", exc);
    }

    public static int l(boolean z6) {
        return z6 ? 1 : 0;
    }
}
