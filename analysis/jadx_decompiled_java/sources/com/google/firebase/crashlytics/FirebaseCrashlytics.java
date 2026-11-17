package com.google.firebase.crashlytics;

import F3.b;
import T2.d;
import T2.g;
import T2.l;
import W2.AbstractC0409j;
import W2.B;
import W2.C0401b;
import W2.C0406g;
import W2.C0413n;
import W2.H;
import W2.M;
import X2.i;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import b3.C0692b;
import com.google.firebase.f;
import e3.C1445g;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ExecutorService;
import r3.InterfaceC1867a;
import s3.InterfaceC1894e;
import y2.AbstractC2124j;
import y2.InterfaceC2120f;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class FirebaseCrashlytics {

    /* renamed from: a, reason: collision with root package name */
    final B f13595a;

    private FirebaseCrashlytics(B b6) {
        this.f13595a = b6;
    }

    static FirebaseCrashlytics b(f fVar, InterfaceC1894e interfaceC1894e, InterfaceC1867a interfaceC1867a, InterfaceC1867a interfaceC1867a2, InterfaceC1867a interfaceC1867a3, ExecutorService executorService, ExecutorService executorService2, ExecutorService executorService3) throws Resources.NotFoundException {
        Context contextM = fVar.m();
        String packageName = contextM.getPackageName();
        g.f().g("Initializing Firebase Crashlytics " + B.q() + " for " + packageName);
        i iVar = new i(executorService, executorService2);
        c3.g gVar = new c3.g(contextM);
        H h6 = new H(fVar);
        M m6 = new M(contextM, packageName, interfaceC1894e, h6);
        d dVar = new d(interfaceC1867a);
        S2.d dVar2 = new S2.d(interfaceC1867a2);
        C0413n c0413n = new C0413n(h6, gVar);
        b.e(c0413n);
        B b6 = new B(fVar, m6, dVar, h6, dVar2.e(), dVar2.d(), gVar, c0413n, new l(interfaceC1867a3), iVar);
        String strC = fVar.r().c();
        String strM = AbstractC0409j.m(contextM);
        List<C0406g> listJ = AbstractC0409j.j(contextM);
        g.f().b("Mapping file ID is: " + strM);
        for (C0406g c0406g : listJ) {
            g.f().b(String.format("Build id for %s on %s: %s", c0406g.c(), c0406g.a(), c0406g.b()));
        }
        try {
            C0401b c0401bA = C0401b.a(contextM, m6, strC, strM, listJ, new T2.f(contextM));
            g.f().i("Installer package name is: " + c0401bA.f5141d);
            C1445g c1445gL = C1445g.l(contextM, strC, m6, new C0692b(), c0401bA.f5143f, c0401bA.f5144g, gVar, h6);
            c1445gL.o(iVar).d(executorService3, new InterfaceC2120f() { // from class: S2.h
                @Override // y2.InterfaceC2120f
                public final void onFailure(Exception exc) {
                    T2.g.f().e("Error fetching settings.", exc);
                }
            });
            if (b6.x(c0401bA, c1445gL)) {
                b6.o(c1445gL);
            }
            return new FirebaseCrashlytics(b6);
        } catch (PackageManager.NameNotFoundException e6) {
            g.f().e("Error retrieving app package info.", e6);
            return null;
        }
    }

    public static FirebaseCrashlytics getInstance() {
        FirebaseCrashlytics firebaseCrashlytics = (FirebaseCrashlytics) f.o().k(FirebaseCrashlytics.class);
        if (firebaseCrashlytics != null) {
            return firebaseCrashlytics;
        }
        throw new NullPointerException("FirebaseCrashlytics component is not present.");
    }

    public AbstractC2124j checkForUnsentReports() {
        return this.f13595a.j();
    }

    public void deleteUnsentReports() {
        this.f13595a.k();
    }

    public boolean didCrashOnPreviousExecution() {
        return this.f13595a.l();
    }

    public boolean isCrashlyticsCollectionEnabled() {
        return this.f13595a.s();
    }

    public void log(String str) {
        this.f13595a.t(str);
    }

    public void recordException(Throwable th) {
        if (th == null) {
            g.f().k("A null value was passed to recordException. Ignoring.");
        } else {
            this.f13595a.u(th, Collections.EMPTY_MAP);
        }
    }

    public void sendUnsentReports() {
        this.f13595a.y();
    }

    public void setCrashlyticsCollectionEnabled(boolean z6) {
        this.f13595a.z(Boolean.valueOf(z6));
    }

    public void setCustomKey(String str, boolean z6) {
        this.f13595a.A(str, Boolean.toString(z6));
    }

    public void setCustomKeys(S2.g gVar) {
        throw null;
    }

    public void setUserId(String str) {
        this.f13595a.B(str);
    }

    public void setCrashlyticsCollectionEnabled(Boolean bool) {
        this.f13595a.z(bool);
    }

    public void setCustomKey(String str, double d6) {
        this.f13595a.A(str, Double.toString(d6));
    }

    public void setCustomKey(String str, float f6) {
        this.f13595a.A(str, Float.toString(f6));
    }

    public void setCustomKey(String str, int i6) {
        this.f13595a.A(str, Integer.toString(i6));
    }

    public void recordException(Throwable th, S2.g gVar) {
        if (th == null) {
            g.f().k("A null value was passed to recordException. Ignoring.");
            return;
        }
        throw null;
    }

    public void setCustomKey(String str, long j6) {
        this.f13595a.A(str, Long.toString(j6));
    }

    public void setCustomKey(String str, String str2) {
        this.f13595a.A(str, str2);
    }
}
