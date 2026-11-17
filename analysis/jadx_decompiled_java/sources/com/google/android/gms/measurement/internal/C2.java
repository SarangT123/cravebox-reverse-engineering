package com.google.android.gms.measurement.internal;

import android.content.SharedPreferences;
import android.util.Pair;
import c2.AbstractC0733p;
import com.facebook.react.uimanager.events.PointerEventHelper;
import java.util.Objects;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class C2 {

    /* renamed from: a, reason: collision with root package name */
    final String f12319a;

    /* renamed from: b, reason: collision with root package name */
    private final String f12320b;

    /* renamed from: c, reason: collision with root package name */
    private final String f12321c;

    /* renamed from: d, reason: collision with root package name */
    private final long f12322d;

    /* renamed from: e, reason: collision with root package name */
    final /* synthetic */ E2 f12323e;

    /* synthetic */ C2(E2 e22, String str, long j6, byte[] bArr) {
        Objects.requireNonNull(e22);
        this.f12323e = e22;
        AbstractC0733p.f("health_monitor");
        AbstractC0733p.a(j6 > 0);
        this.f12319a = "health_monitor:start";
        this.f12320b = "health_monitor:count";
        this.f12321c = "health_monitor:value";
        this.f12322d = j6;
    }

    private final void c() {
        E2 e22 = this.f12323e;
        e22.h();
        long jA = e22.f12243a.f().a();
        SharedPreferences.Editor editorEdit = e22.p().edit();
        editorEdit.remove(this.f12320b);
        editorEdit.remove(this.f12321c);
        editorEdit.putLong(this.f12319a, jA);
        editorEdit.apply();
    }

    private final long d() {
        return this.f12323e.p().getLong(this.f12319a, 0L);
    }

    public final void a(String str, long j6) {
        E2 e22 = this.f12323e;
        e22.h();
        if (d() == 0) {
            c();
        }
        if (str == null) {
            str = PointerEventHelper.POINTER_TYPE_UNKNOWN;
        }
        SharedPreferences sharedPreferencesP = e22.p();
        String str2 = this.f12320b;
        long j7 = sharedPreferencesP.getLong(str2, 0L);
        if (j7 <= 0) {
            SharedPreferences.Editor editorEdit = e22.p().edit();
            editorEdit.putString(this.f12321c, str);
            editorEdit.putLong(str2, 1L);
            editorEdit.apply();
            return;
        }
        long jNextLong = e22.f12243a.C().q0().nextLong() & Long.MAX_VALUE;
        long j8 = j7 + 1;
        long j9 = Long.MAX_VALUE / j8;
        SharedPreferences.Editor editorEdit2 = e22.p().edit();
        if (jNextLong < j9) {
            editorEdit2.putString(this.f12321c, str);
        }
        editorEdit2.putLong(str2, j8);
        editorEdit2.apply();
    }

    public final Pair b() {
        long jAbs;
        E2 e22 = this.f12323e;
        e22.h();
        e22.h();
        long jD = d();
        if (jD == 0) {
            c();
            jAbs = 0;
        } else {
            jAbs = Math.abs(jD - e22.f12243a.f().a());
        }
        long j6 = this.f12322d;
        if (jAbs < j6) {
            return null;
        }
        if (jAbs > j6 + j6) {
            c();
            return null;
        }
        String string = e22.p().getString(this.f12321c, null);
        long j7 = e22.p().getLong(this.f12320b, 0L);
        c();
        return (string == null || j7 <= 0) ? E2.f12345A : new Pair(string, Long.valueOf(j7));
    }
}
