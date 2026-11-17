package com.facebook.imagepipeline.backends.okhttp3;

import H5.z;
import Z0.C0456u;
import android.content.Context;
import kotlin.jvm.internal.m;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public static final a f10239a = new a();

    private a() {
    }

    public static final C0456u.a a(Context context, z okHttpClient) {
        m.f(context, "context");
        m.f(okHttpClient, "okHttpClient");
        return C0456u.f5801K.h(context).S(new b(okHttpClient));
    }
}
