package com.google.android.gms.internal.measurement;

import java.io.Serializable;
import java.util.Iterator;
import java.util.Locale;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class B4 implements Iterable, Serializable {

    /* renamed from: n, reason: collision with root package name */
    public static final B4 f11440n = new A4(AbstractC0934c5.f11869b);

    /* renamed from: m, reason: collision with root package name */
    private int f11441m = 0;

    static {
        int i6 = AbstractC1045p4.f12126a;
    }

    B4() {
    }

    public static B4 m(byte[] bArr, int i6, int i7) {
        o(i6, i6 + i7, bArr.length);
        byte[] bArr2 = new byte[i7];
        System.arraycopy(bArr, i6, bArr2, 0, i7);
        return new A4(bArr2);
    }

    static int o(int i6, int i7, int i8) {
        int i9 = i7 - i6;
        if ((i6 | i7 | i9 | (i8 - i7)) >= 0) {
            return i9;
        }
        if (i6 < 0) {
            StringBuilder sb = new StringBuilder(String.valueOf(i6).length() + 21);
            sb.append("Beginning index: ");
            sb.append(i6);
            sb.append(" < 0");
            throw new IndexOutOfBoundsException(sb.toString());
        }
        if (i7 < i6) {
            StringBuilder sb2 = new StringBuilder(String.valueOf(i6).length() + 44 + String.valueOf(i7).length());
            sb2.append("Beginning index larger than ending index: ");
            sb2.append(i6);
            sb2.append(", ");
            sb2.append(i7);
            throw new IndexOutOfBoundsException(sb2.toString());
        }
        StringBuilder sb3 = new StringBuilder(String.valueOf(i7).length() + 15 + String.valueOf(i8).length());
        sb3.append("End index: ");
        sb3.append(i7);
        sb3.append(" >= ");
        sb3.append(i8);
        throw new IndexOutOfBoundsException(sb3.toString());
    }

    public abstract byte c(int i6);

    abstract byte d(int i6);

    public abstract int e();

    public abstract boolean equals(Object obj);

    public abstract B4 f(int i6, int i7);

    public final int hashCode() {
        int iL = this.f11441m;
        if (iL == 0) {
            int iE = e();
            iL = l(iE, 0, iE);
            if (iL == 0) {
                iL = 1;
            }
            this.f11441m = iL;
        }
        return iL;
    }

    abstract void i(AbstractC1068s4 abstractC1068s4);

    @Override // java.lang.Iterable
    public final /* synthetic */ Iterator iterator() {
        return new C1084u4(this);
    }

    protected abstract int l(int i6, int i7, int i8);

    protected final int n() {
        return this.f11441m;
    }

    public final String toString() {
        return String.format(Locale.ROOT, "<ByteString@%s size=%d contents=\"%s\">", Integer.toHexString(System.identityHashCode(this)), Integer.valueOf(e()), e() <= 50 ? N5.a(this) : N5.a(f(0, 47)).concat("..."));
    }
}
