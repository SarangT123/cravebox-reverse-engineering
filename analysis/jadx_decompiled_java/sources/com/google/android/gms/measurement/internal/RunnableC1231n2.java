package com.google.android.gms.measurement.internal;

import android.util.Log;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import java.util.Objects;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: com.google.android.gms.measurement.internal.n2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
final class RunnableC1231n2 implements Runnable {

    /* renamed from: m, reason: collision with root package name */
    final /* synthetic */ int f13087m;

    /* renamed from: n, reason: collision with root package name */
    final /* synthetic */ String f13088n;

    /* renamed from: o, reason: collision with root package name */
    final /* synthetic */ Object f13089o;

    /* renamed from: p, reason: collision with root package name */
    final /* synthetic */ Object f13090p;

    /* renamed from: q, reason: collision with root package name */
    final /* synthetic */ Object f13091q;

    /* renamed from: r, reason: collision with root package name */
    final /* synthetic */ C1252q2 f13092r;

    RunnableC1231n2(C1252q2 c1252q2, int i6, String str, Object obj, Object obj2, Object obj3) {
        this.f13087m = i6;
        this.f13088n = str;
        this.f13089o = obj;
        this.f13090p = obj2;
        this.f13091q = obj3;
        Objects.requireNonNull(c1252q2);
        this.f13092r = c1252q2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C1252q2 c1252q2 = this.f13092r;
        E2 e2X = c1252q2.f12243a.x();
        if (!e2X.k()) {
            Log.println(6, c1252q2.z(), "Persisted config not initialized. Not logging error/warn");
            return;
        }
        if (c1252q2.D() == 0) {
            X2 x22 = c1252q2.f12243a;
            if (x22.w().B()) {
                x22.c();
                c1252q2.E('C');
            } else {
                x22.c();
                c1252q2.E('c');
            }
        }
        if (c1252q2.F() < 0) {
            c1252q2.f12243a.w().A();
            c1252q2.G(133005L);
        }
        int i6 = this.f13087m;
        char cD = c1252q2.D();
        long jF = c1252q2.F();
        String str = this.f13088n;
        Object obj = this.f13089o;
        Object obj2 = this.f13090p;
        Object obj3 = this.f13091q;
        char cCharAt = "01VDIWEA?".charAt(i6);
        String strA = C1252q2.A(true, str, obj, obj2, obj3);
        int length = String.valueOf(cCharAt).length();
        StringBuilder sb = new StringBuilder(length + 1 + String.valueOf(cD).length() + String.valueOf(jF).length() + 1 + strA.length());
        sb.append("2");
        sb.append(cCharAt);
        sb.append(cD);
        sb.append(jF);
        sb.append(":");
        sb.append(strA);
        String string = sb.toString();
        if (string.length() > 1024) {
            string = str.substring(0, IntBufferBatchMountItem.INSTRUCTION_UPDATE_OVERFLOW_INSET);
        }
        C2 c22 = e2X.f12348e;
        if (c22 != null) {
            c22.a(string, 1L);
        }
    }
}
