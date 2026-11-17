package com.google.android.gms.internal.measurement;

import java.util.logging.Level;
import java.util.logging.Logger;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class F4 extends AbstractC1068s4 {

    /* renamed from: b, reason: collision with root package name */
    private static final Logger f11484b = Logger.getLogger(F4.class.getName());

    /* renamed from: c, reason: collision with root package name */
    private static final boolean f11485c = V5.f();

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ int f11486d = 0;

    /* renamed from: a, reason: collision with root package name */
    G4 f11487a;

    /* synthetic */ F4(byte[] bArr) {
    }

    public static int E(int i6) {
        return (352 - (Integer.numberOfLeadingZeros(i6) * 9)) >>> 6;
    }

    public static int a(long j6) {
        return (640 - (Long.numberOfLeadingZeros(j6) * 9)) >>> 6;
    }

    public static int b(String str) {
        int length;
        try {
            length = Y5.b(str);
        } catch (X5 unused) {
            length = str.getBytes(AbstractC0934c5.f11868a).length;
        }
        return E(length) + length;
    }

    public static int c(InterfaceC1077t5 interfaceC1077t5) {
        int iA = interfaceC1077t5.a();
        return E(iA) + iA;
    }

    static int d(InterfaceC1077t5 interfaceC1077t5, E5 e52) {
        int iF = ((AbstractC1029n4) interfaceC1077t5).f(e52);
        return E(iF) + iF;
    }

    static int g(int i6, InterfaceC1077t5 interfaceC1077t5, E5 e52) {
        int iE = E(i6 << 3);
        return iE + iE + ((AbstractC1029n4) interfaceC1077t5).f(e52);
    }

    public abstract void A(long j6);

    public abstract void B(byte[] bArr, int i6, int i7);

    public abstract void C(String str);

    public abstract int D();

    public final void e() {
        if (D() != 0) {
            throw new IllegalStateException("Did not write as much data as expected.");
        }
    }

    final void f(String str, X5 x52) throws zzll {
        f11484b.logp(Level.WARNING, "com.google.protobuf.CodedOutputStream", "inefficientWriteStringNoTag", "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) x52);
        byte[] bytes = str.getBytes(AbstractC0934c5.f11868a);
        try {
            int length = bytes.length;
            x(length);
            B(bytes, 0, length);
        } catch (IndexOutOfBoundsException e6) {
            throw new zzll(e6);
        }
    }

    public abstract void i(int i6, int i7);

    public abstract void j(int i6, int i7);

    public abstract void k(int i6, int i7);

    public abstract void l(int i6, int i7);

    public abstract void m(int i6, long j6);

    public abstract void n(int i6, long j6);

    public abstract void o(int i6, boolean z6);

    public abstract void p(int i6, String str);

    public abstract void q(int i6, B4 b42);

    public abstract void r(B4 b42);

    abstract void s(byte[] bArr, int i6, int i7);

    abstract void t(int i6, InterfaceC1077t5 interfaceC1077t5, E5 e52);

    public abstract void u(InterfaceC1077t5 interfaceC1077t5);

    public abstract void v(byte b6);

    public abstract void w(int i6);

    public abstract void x(int i6);

    public abstract void y(int i6);

    public abstract void z(long j6);
}
