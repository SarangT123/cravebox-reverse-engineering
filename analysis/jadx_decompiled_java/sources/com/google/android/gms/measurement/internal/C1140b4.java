package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.text.TextUtils;
import java.util.Objects;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: com.google.android.gms.measurement.internal.b4, reason: case insensitive filesystem */
/* loaded from: classes.dex */
final class C1140b4 implements y6 {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ C1302x4 f12739a;

    C1140b4(C1302x4 c1302x4) {
        Objects.requireNonNull(c1302x4);
        this.f12739a = c1302x4;
    }

    @Override // com.google.android.gms.measurement.internal.y6
    public final void a(String str, String str2, Bundle bundle) {
        if (TextUtils.isEmpty(str)) {
            this.f12739a.p("auto", "_err", bundle);
        } else {
            this.f12739a.w("auto", "_err", bundle, str);
        }
    }
}
