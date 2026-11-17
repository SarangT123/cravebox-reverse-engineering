package com.google.android.gms.internal.measurement;

import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: com.google.android.gms.internal.measurement.e0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0947e0 {

    /* renamed from: a, reason: collision with root package name */
    final C1057r1 f11893a;

    /* renamed from: b, reason: collision with root package name */
    S1 f11894b;

    /* renamed from: c, reason: collision with root package name */
    final C0928c f11895c;

    /* renamed from: d, reason: collision with root package name */
    private final J7 f11896d;

    public C0947e0() {
        C1057r1 c1057r1 = new C1057r1();
        this.f11893a = c1057r1;
        this.f11894b = c1057r1.f12153b.c();
        this.f11895c = new C0928c();
        this.f11896d = new J7();
        c1057r1.f12155d.a("internal.registerCallback", new Callable() { // from class: com.google.android.gms.internal.measurement.C
            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() {
                return this.f11449m.g();
            }
        });
        c1057r1.f12155d.a("internal.eventLogger", new Callable() { // from class: com.google.android.gms.internal.measurement.a
            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() {
                return new U3(this.f11832m.f11895c);
            }
        });
    }

    public final void a(String str, Callable callable) {
        this.f11893a.f12155d.a(str, callable);
    }

    public final boolean b(C0919b c0919b) throws zzd {
        try {
            C0928c c0928c = this.f11895c;
            c0928c.b(c0919b);
            this.f11893a.f12154c.e("runtime.counter", new C0991j(Double.valueOf(0.0d)));
            this.f11896d.b(this.f11894b.c(), c0928c);
            if (c()) {
                return true;
            }
            return d();
        } catch (Throwable th) {
            throw new zzd(th);
        }
    }

    public final boolean c() {
        C0928c c0928c = this.f11895c;
        return !c0928c.c().equals(c0928c.a());
    }

    public final boolean d() {
        return !this.f11895c.f().isEmpty();
    }

    public final C0928c e() {
        return this.f11895c;
    }

    public final void f(C1099w3 c1099w3) throws zzd {
        AbstractC1000k abstractC1000k;
        try {
            C1057r1 c1057r1 = this.f11893a;
            this.f11894b = c1057r1.f12153b.c();
            if (c1057r1.a(this.f11894b, (A3[]) c1099w3.E().toArray(new A3[0])) instanceof C0973h) {
                throw new IllegalStateException("Program loading failed");
            }
            for (C1075t3 c1075t3 : c1099w3.G().E()) {
                List listG = c1075t3.G();
                String strE = c1075t3.E();
                Iterator it = listG.iterator();
                while (it.hasNext()) {
                    InterfaceC1048q interfaceC1048qA = c1057r1.a(this.f11894b, (A3) it.next());
                    if (!(interfaceC1048qA instanceof C1024n)) {
                        throw new IllegalArgumentException("Invalid rule definition");
                    }
                    S1 s12 = this.f11894b;
                    if (s12.d(strE)) {
                        InterfaceC1048q interfaceC1048qH = s12.h(strE);
                        if (!(interfaceC1048qH instanceof AbstractC1000k)) {
                            throw new IllegalStateException("Invalid function name: ".concat(String.valueOf(strE)));
                        }
                        abstractC1000k = (AbstractC1000k) interfaceC1048qH;
                    } else {
                        abstractC1000k = null;
                    }
                    if (abstractC1000k == null) {
                        throw new IllegalStateException("Rule function is undefined: ".concat(String.valueOf(strE)));
                    }
                    abstractC1000k.a(this.f11894b, Collections.singletonList(interfaceC1048qA));
                }
            }
        } catch (Throwable th) {
            throw new zzd(th);
        }
    }

    final /* synthetic */ AbstractC1000k g() {
        return new F7(this.f11896d);
    }
}
