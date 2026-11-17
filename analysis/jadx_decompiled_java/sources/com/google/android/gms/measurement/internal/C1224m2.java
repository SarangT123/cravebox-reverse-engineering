package com.google.android.gms.measurement.internal;

import android.content.Context;
import c2.AbstractC0737u;
import c2.C0730m;
import c2.C0736t;
import c2.C0739w;
import c2.InterfaceC0738v;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicLong;
import y2.InterfaceC2120f;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: com.google.android.gms.measurement.internal.m2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1224m2 {

    /* renamed from: d, reason: collision with root package name */
    private static C1224m2 f13057d;

    /* renamed from: a, reason: collision with root package name */
    private final X2 f13058a;

    /* renamed from: b, reason: collision with root package name */
    private final InterfaceC0738v f13059b;

    /* renamed from: c, reason: collision with root package name */
    private final AtomicLong f13060c = new AtomicLong(-1);

    private C1224m2(Context context, X2 x22) {
        this.f13059b = AbstractC0737u.b(context, C0739w.a().b("measurement:api").a());
        this.f13058a = x22;
    }

    static C1224m2 a(X2 x22) {
        if (f13057d == null) {
            f13057d = new C1224m2(x22.e(), x22);
        }
        return f13057d;
    }

    public final synchronized void b(int i6, int i7, long j6, long j7, int i8) {
        final long jC = this.f13058a.f().c();
        AtomicLong atomicLong = this.f13060c;
        if (atomicLong.get() != -1 && jC - atomicLong.get() <= 1800000) {
            return;
        }
        this.f13059b.a(new C0736t(0, Arrays.asList(new C0730m(36301, i7, 0, j6, j7, null, null, 0, i8)))).e(new InterfaceC2120f() { // from class: com.google.android.gms.measurement.internal.l2
            @Override // y2.InterfaceC2120f
            public final /* synthetic */ void onFailure(Exception exc) {
                this.f13043a.c(jC, exc);
            }
        });
    }

    final /* synthetic */ void c(long j6, Exception exc) {
        this.f13060c.set(j6);
    }
}
