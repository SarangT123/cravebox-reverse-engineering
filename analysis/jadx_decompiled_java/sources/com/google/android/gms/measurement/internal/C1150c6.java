package com.google.android.gms.measurement.internal;

import com.google.android.gms.internal.measurement.C1028n3;
import java.util.Collections;
import java.util.Map;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: com.google.android.gms.measurement.internal.c6, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1150c6 {

    /* renamed from: a, reason: collision with root package name */
    private final String f12765a;

    /* renamed from: b, reason: collision with root package name */
    private final Map f12766b;

    /* renamed from: c, reason: collision with root package name */
    private final u2.G f12767c;

    /* renamed from: d, reason: collision with root package name */
    private final C1028n3 f12768d;

    C1150c6(String str, Map map, u2.G g6, C1028n3 c1028n3) {
        this.f12765a = str;
        this.f12766b = map;
        this.f12767c = g6;
        this.f12768d = c1028n3;
    }

    public final String a() {
        return this.f12765a;
    }

    public final Map b() {
        Map map = this.f12766b;
        return map == null ? Collections.EMPTY_MAP : map;
    }

    public final u2.G c() {
        return this.f12767c;
    }

    public final C1028n3 d() {
        return this.f12768d;
    }
}
