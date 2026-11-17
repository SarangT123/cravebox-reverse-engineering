package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import com.facebook.react.uimanager.events.PointerEventHelper;
import java.util.Map;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class t6 {

    /* renamed from: a, reason: collision with root package name */
    private final long f13253a;

    /* renamed from: b, reason: collision with root package name */
    private final com.google.android.gms.internal.measurement.W2 f13254b;

    /* renamed from: c, reason: collision with root package name */
    private final String f13255c;

    /* renamed from: d, reason: collision with root package name */
    private final Map f13256d;

    /* renamed from: e, reason: collision with root package name */
    private final u2.G f13257e;

    /* renamed from: f, reason: collision with root package name */
    private final long f13258f;

    /* renamed from: g, reason: collision with root package name */
    private final long f13259g;

    /* renamed from: h, reason: collision with root package name */
    private final long f13260h;

    /* renamed from: i, reason: collision with root package name */
    private final int f13261i;

    /* synthetic */ t6(long j6, com.google.android.gms.internal.measurement.W2 w22, String str, Map map, u2.G g6, long j7, long j8, long j9, int i6, byte[] bArr) {
        this.f13253a = j6;
        this.f13254b = w22;
        this.f13255c = str;
        this.f13256d = map;
        this.f13257e = g6;
        this.f13258f = j7;
        this.f13259g = j8;
        this.f13260h = j9;
        this.f13261i = i6;
    }

    public final C1150c6 a() {
        return new C1150c6(this.f13255c, this.f13256d, this.f13257e, null);
    }

    public final X5 b() {
        Bundle bundle = new Bundle();
        for (Map.Entry entry : this.f13256d.entrySet()) {
            bundle.putString((String) entry.getKey(), (String) entry.getValue());
        }
        long j6 = this.f13253a;
        com.google.android.gms.internal.measurement.W2 w22 = this.f13254b;
        String str = this.f13255c;
        u2.G g6 = this.f13257e;
        return new X5(j6, w22.e(), str, bundle, g6.a(), this.f13259g, PointerEventHelper.POINTER_TYPE_UNKNOWN);
    }

    public final long c() {
        return this.f13253a;
    }

    public final com.google.android.gms.internal.measurement.W2 d() {
        return this.f13254b;
    }

    public final String e() {
        return this.f13255c;
    }

    public final u2.G f() {
        return this.f13257e;
    }

    public final long g() {
        return this.f13258f;
    }

    public final long h() {
        return this.f13260h;
    }

    public final int i() {
        return this.f13261i;
    }
}
