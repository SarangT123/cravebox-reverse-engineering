package com.google.android.gms.internal.measurement;

import java.io.IOException;
import java.util.List;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: com.google.android.gms.internal.measurement.n4, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1029n4 implements InterfaceC1077t5 {
    protected int zza = 0;

    protected static void g(Iterable iterable, List list) {
        AbstractC1021m4.j(iterable, list);
    }

    public final byte[] e() {
        try {
            int iA = a();
            byte[] bArr = new byte[iA];
            int i6 = F4.f11486d;
            E4 e42 = new E4(bArr, 0, iA);
            c(e42);
            e42.e();
            return bArr;
        } catch (IOException e6) {
            String name = getClass().getName();
            StringBuilder sb = new StringBuilder(name.length() + 72);
            sb.append("Serializing ");
            sb.append(name);
            sb.append(" to a byte array threw an IOException (should never happen).");
            throw new RuntimeException(sb.toString(), e6);
        }
    }

    abstract int f(E5 e52);
}
