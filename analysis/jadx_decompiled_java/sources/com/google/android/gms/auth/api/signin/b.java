package com.google.android.gms.auth.api.signin;

import W1.o;
import Z1.C0468j;
import android.content.Context;
import b2.C0665a;
import c2.AbstractC0732o;
import com.google.android.gms.common.api.b;
import com.google.android.gms.dynamite.DynamiteModule;
import y2.AbstractC2124j;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class b extends com.google.android.gms.common.api.b {

    /* renamed from: k, reason: collision with root package name */
    private static final f f11294k = new f(null);

    /* renamed from: l, reason: collision with root package name */
    static int f11295l = 1;

    b(Context context, GoogleSignInOptions googleSignInOptions) {
        super(context, T1.a.f4464b, googleSignInOptions, new b.a.C0210a().b(new C0665a()).a());
    }

    private final synchronized int r() {
        int i6;
        try {
            i6 = f11295l;
            if (i6 == 1) {
                Context contextH = h();
                C0468j c0468jN = C0468j.n();
                int iH = c0468jN.h(contextH, 12451000);
                if (iH == 0) {
                    i6 = 4;
                    f11295l = 4;
                } else if (c0468jN.b(contextH, iH, null) != null || DynamiteModule.a(contextH, "com.google.android.gms.auth.api.fallback") == 0) {
                    i6 = 2;
                    f11295l = 2;
                } else {
                    i6 = 3;
                    f11295l = 3;
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return i6;
    }

    public AbstractC2124j p() {
        return AbstractC0732o.b(o.b(b(), h(), r() == 3));
    }

    public AbstractC2124j q() {
        return AbstractC0732o.b(o.a(b(), h(), r() == 3));
    }
}
