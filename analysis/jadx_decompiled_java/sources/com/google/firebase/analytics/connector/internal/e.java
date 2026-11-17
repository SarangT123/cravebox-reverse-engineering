package com.google.firebase.analytics.connector.internal;

import android.os.Bundle;
import com.facebook.react.devsupport.StackTraceHelper;
import java.util.Objects;
import t2.C1929a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
final class e implements C1929a.InterfaceC0258a {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ f f13532a;

    public e(f fVar) {
        Objects.requireNonNull(fVar);
        this.f13532a = fVar;
    }

    @Override // u2.InterfaceC1958A
    public final void a(String str, String str2, Bundle bundle, long j6) {
        if (str == null || !b.c(str2)) {
            return;
        }
        Bundle bundle2 = new Bundle();
        bundle2.putString(StackTraceHelper.NAME_KEY, str2);
        bundle2.putLong("timestampInMillis", j6);
        bundle2.putBundle("params", bundle);
        this.f13532a.a().a(3, bundle2);
    }
}
