package com.google.android.gms.internal.measurement;

import android.database.ContentObserver;
import android.os.Handler;
import java.util.Objects;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
final class Q3 extends ContentObserver {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    Q3(S3 s32, Handler handler) {
        super(null);
        Objects.requireNonNull(s32);
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z6) {
        AbstractC0978h4.c();
    }
}
