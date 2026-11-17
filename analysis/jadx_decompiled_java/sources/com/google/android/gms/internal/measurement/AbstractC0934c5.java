package com.google.android.gms.internal.measurement;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: com.google.android.gms.internal.measurement.c5, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0934c5 {

    /* renamed from: a, reason: collision with root package name */
    static final Charset f11868a;

    /* renamed from: b, reason: collision with root package name */
    public static final byte[] f11869b;

    static {
        Charset.forName("US-ASCII");
        f11868a = Charset.forName("UTF-8");
        Charset.forName("ISO-8859-1");
        byte[] bArr = new byte[0];
        f11869b = bArr;
        ByteBuffer.wrap(bArr);
        int i6 = D4.f11465a;
        try {
            new C4(bArr, 0, 0, false, null).c(0);
        } catch (zzmr e6) {
            throw new IllegalArgumentException(e6);
        }
    }

    static Object a(Object obj, String str) {
        if (obj != null) {
            return obj;
        }
        throw new NullPointerException("messageType");
    }

    public static int b(boolean z6) {
        return z6 ? 1231 : 1237;
    }

    static int c(int i6, byte[] bArr, int i7, int i8) {
        for (int i9 = 0; i9 < i8; i9++) {
            i6 = (i6 * 31) + bArr[i9];
        }
        return i6;
    }

    static boolean d(InterfaceC1077t5 interfaceC1077t5) {
        return false;
    }
}
