package W5;

import T4.AbstractC0384i;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class B extends k {

    /* renamed from: r, reason: collision with root package name */
    private final transient byte[][] f5264r;

    /* renamed from: s, reason: collision with root package name */
    private final transient int[] f5265s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public B(byte[][] segments, int[] directory) {
        super(k.f5305q.o());
        kotlin.jvm.internal.m.f(segments, "segments");
        kotlin.jvm.internal.m.f(directory, "directory");
        this.f5264r = segments;
        this.f5265s = directory;
    }

    private final k K() {
        return new k(F());
    }

    @Override // W5.k
    public k E() {
        return K().E();
    }

    @Override // W5.k
    public byte[] F() {
        byte[] bArr = new byte[C()];
        int length = J().length;
        int i6 = 0;
        int i7 = 0;
        int i8 = 0;
        while (i6 < length) {
            int i9 = I()[length + i6];
            int i10 = I()[i6];
            int i11 = i10 - i7;
            AbstractC0384i.e(J()[i6], bArr, i8, i9, i9 + i11);
            i8 += i11;
            i6++;
            i7 = i10;
        }
        return bArr;
    }

    @Override // W5.k
    public void H(C0432h buffer, int i6, int i7) {
        kotlin.jvm.internal.m.f(buffer, "buffer");
        int i8 = i6 + i7;
        int iB = X5.c.b(this, i6);
        while (i6 < i8) {
            int i9 = iB == 0 ? 0 : I()[iB - 1];
            int i10 = I()[iB] - i9;
            int i11 = I()[J().length + iB];
            int iMin = Math.min(i8, i10 + i9) - i6;
            int i12 = i11 + (i6 - i9);
            z zVar = new z(J()[iB], i12, i12 + iMin, true, false);
            z zVar2 = buffer.f5293m;
            if (zVar2 == null) {
                zVar.f5346g = zVar;
                zVar.f5345f = zVar;
                buffer.f5293m = zVar;
            } else {
                kotlin.jvm.internal.m.c(zVar2);
                z zVar3 = zVar2.f5346g;
                kotlin.jvm.internal.m.c(zVar3);
                zVar3.c(zVar);
            }
            i6 += iMin;
            iB++;
        }
        buffer.C0(buffer.size() + i7);
    }

    public final int[] I() {
        return this.f5265s;
    }

    public final byte[][] J() {
        return this.f5264r;
    }

    @Override // W5.k
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof k) {
            k kVar = (k) obj;
            if (kVar.C() == C() && w(0, kVar, 0, C())) {
                return true;
            }
        }
        return false;
    }

    @Override // W5.k
    public int hashCode() {
        int iP = p();
        if (iP != 0) {
            return iP;
        }
        int length = J().length;
        int i6 = 0;
        int i7 = 1;
        int i8 = 0;
        while (i6 < length) {
            int i9 = I()[length + i6];
            int i10 = I()[i6];
            byte[] bArr = J()[i6];
            int i11 = (i10 - i8) + i9;
            while (i9 < i11) {
                i7 = (i7 * 31) + bArr[i9];
                i9++;
            }
            i6++;
            i8 = i10;
        }
        y(i7);
        return i7;
    }

    @Override // W5.k
    public String i() {
        return K().i();
    }

    @Override // W5.k
    public k m(String algorithm) throws NoSuchAlgorithmException {
        kotlin.jvm.internal.m.f(algorithm, "algorithm");
        MessageDigest messageDigest = MessageDigest.getInstance(algorithm);
        int length = J().length;
        int i6 = 0;
        int i7 = 0;
        while (i6 < length) {
            int i8 = I()[length + i6];
            int i9 = I()[i6];
            messageDigest.update(J()[i6], i8, i9 - i7);
            i6++;
            i7 = i9;
        }
        byte[] digestBytes = messageDigest.digest();
        kotlin.jvm.internal.m.e(digestBytes, "digestBytes");
        return new k(digestBytes);
    }

    @Override // W5.k
    public int q() {
        return I()[J().length - 1];
    }

    @Override // W5.k
    public String s() {
        return K().s();
    }

    @Override // W5.k
    public byte[] t() {
        return F();
    }

    @Override // W5.k
    public String toString() {
        return K().toString();
    }

    @Override // W5.k
    public byte u(int i6) {
        AbstractC0429e.b(I()[J().length - 1], i6, 1L);
        int iB = X5.c.b(this, i6);
        return J()[iB][(i6 - (iB == 0 ? 0 : I()[iB - 1])) + I()[J().length + iB]];
    }

    @Override // W5.k
    public boolean w(int i6, k other, int i7, int i8) {
        kotlin.jvm.internal.m.f(other, "other");
        if (i6 < 0 || i6 > C() - i8) {
            return false;
        }
        int i9 = i8 + i6;
        int iB = X5.c.b(this, i6);
        while (i6 < i9) {
            int i10 = iB == 0 ? 0 : I()[iB - 1];
            int i11 = I()[iB] - i10;
            int i12 = I()[J().length + iB];
            int iMin = Math.min(i9, i11 + i10) - i6;
            if (!other.x(i7, J()[iB], i12 + (i6 - i10), iMin)) {
                return false;
            }
            i7 += iMin;
            i6 += iMin;
            iB++;
        }
        return true;
    }

    @Override // W5.k
    public boolean x(int i6, byte[] other, int i7, int i8) {
        kotlin.jvm.internal.m.f(other, "other");
        if (i6 < 0 || i6 > C() - i8 || i7 < 0 || i7 > other.length - i8) {
            return false;
        }
        int i9 = i8 + i6;
        int iB = X5.c.b(this, i6);
        while (i6 < i9) {
            int i10 = iB == 0 ? 0 : I()[iB - 1];
            int i11 = I()[iB] - i10;
            int i12 = I()[J().length + iB];
            int iMin = Math.min(i9, i11 + i10) - i6;
            if (!AbstractC0429e.a(J()[iB], i12 + (i6 - i10), other, i7, iMin)) {
                return false;
            }
            i7 += iMin;
            i6 += iMin;
            iB++;
        }
        return true;
    }
}
