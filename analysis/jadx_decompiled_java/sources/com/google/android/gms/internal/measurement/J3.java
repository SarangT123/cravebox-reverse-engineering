package com.google.android.gms.internal.measurement;

import android.database.ContentObserver;
import android.os.Handler;
import java.util.Objects;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
final class J3 extends ContentObserver {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ M3 f11526a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    J3(M3 m32, Handler handler) {
        super(null);
        Objects.requireNonNull(m32);
        this.f11526a = m32;
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z6) {
        this.f11526a.e();
    }
}
