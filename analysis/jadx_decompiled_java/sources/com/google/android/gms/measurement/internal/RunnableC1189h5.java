package com.google.android.gms.measurement.internal;

import android.os.RemoteException;
import android.text.TextUtils;
import c2.AbstractC0733p;
import java.util.Collections;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;
import u2.InterfaceC1967d;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: com.google.android.gms.measurement.internal.h5, reason: case insensitive filesystem */
/* loaded from: classes.dex */
final class RunnableC1189h5 implements Runnable {

    /* renamed from: m, reason: collision with root package name */
    final /* synthetic */ AtomicReference f12976m;

    /* renamed from: n, reason: collision with root package name */
    final /* synthetic */ String f12977n;

    /* renamed from: o, reason: collision with root package name */
    final /* synthetic */ String f12978o;

    /* renamed from: p, reason: collision with root package name */
    final /* synthetic */ B6 f12979p;

    /* renamed from: q, reason: collision with root package name */
    final /* synthetic */ boolean f12980q;

    /* renamed from: r, reason: collision with root package name */
    final /* synthetic */ C1296w5 f12981r;

    RunnableC1189h5(C1296w5 c1296w5, AtomicReference atomicReference, String str, String str2, String str3, B6 b6, boolean z6) {
        this.f12976m = atomicReference;
        this.f12977n = str2;
        this.f12978o = str3;
        this.f12979p = b6;
        this.f12980q = z6;
        Objects.requireNonNull(c1296w5);
        this.f12981r = c1296w5;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AtomicReference atomicReference;
        C1296w5 c1296w5;
        InterfaceC1967d interfaceC1967dN;
        AtomicReference atomicReference2 = this.f12976m;
        synchronized (atomicReference2) {
            try {
                try {
                    c1296w5 = this.f12981r;
                    interfaceC1967dN = c1296w5.N();
                } catch (RemoteException e6) {
                    this.f12981r.f12243a.a().o().d("(legacy) Failed to get user properties; remote exception", null, this.f12977n, e6);
                    this.f12976m.set(Collections.EMPTY_LIST);
                    atomicReference = this.f12976m;
                }
                if (interfaceC1967dN == null) {
                    c1296w5.f12243a.a().o().d("(legacy) Failed to get user properties; not connected to service", null, this.f12977n, this.f12978o);
                    atomicReference2.set(Collections.EMPTY_LIST);
                    atomicReference2.notify();
                    return;
                }
                if (TextUtils.isEmpty(null)) {
                    B6 b6 = this.f12979p;
                    AbstractC0733p.l(b6);
                    atomicReference2.set(interfaceC1967dN.Z(this.f12977n, this.f12978o, this.f12980q, b6));
                } else {
                    atomicReference2.set(interfaceC1967dN.j(null, this.f12977n, this.f12978o, this.f12980q));
                }
                c1296w5.J();
                atomicReference = this.f12976m;
                atomicReference.notify();
            } catch (Throwable th) {
                this.f12976m.notify();
                throw th;
            }
        }
    }
}
