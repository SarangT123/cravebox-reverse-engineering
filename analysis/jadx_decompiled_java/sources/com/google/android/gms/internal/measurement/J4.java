package com.google.android.gms.internal.measurement;

import java.util.Collections;
import java.util.Map;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class J4 {

    /* renamed from: b, reason: collision with root package name */
    private static volatile J4 f11527b;

    /* renamed from: c, reason: collision with root package name */
    static final J4 f11528c = new J4(true);

    /* renamed from: a, reason: collision with root package name */
    private final Map f11529a = Collections.EMPTY_MAP;

    J4(boolean z6) {
    }

    public static J4 a() {
        J4 j42 = f11527b;
        if (j42 != null) {
            return j42;
        }
        synchronized (J4.class) {
            try {
                J4 j43 = f11527b;
                if (j43 != null) {
                    return j43;
                }
                int i6 = B5.f11443d;
                J4 j4A = Q4.a(J4.class);
                f11527b = j4A;
                return j4A;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final U4 b(InterfaceC1077t5 interfaceC1077t5, int i6) {
        androidx.appcompat.app.y.a(this.f11529a.get(new I4(interfaceC1077t5, i6)));
        return null;
    }
}
