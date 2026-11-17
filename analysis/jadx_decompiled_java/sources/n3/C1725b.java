package n3;

import java.io.OutputStream;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: n3.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
final class C1725b extends OutputStream {

    /* renamed from: m, reason: collision with root package name */
    private long f16627m = 0;

    C1725b() {
    }

    long f() {
        return this.f16627m;
    }

    @Override // java.io.OutputStream
    public void write(int i6) {
        this.f16627m++;
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr) {
        this.f16627m += bArr.length;
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i6, int i7) {
        int i8;
        if (i6 >= 0 && i6 <= bArr.length && i7 >= 0 && (i8 = i6 + i7) <= bArr.length && i8 >= 0) {
            this.f16627m += i7;
            return;
        }
        throw new IndexOutOfBoundsException();
    }
}
