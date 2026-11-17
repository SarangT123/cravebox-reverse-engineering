package androidx.datastore.preferences.protobuf;

import com.facebook.react.uimanager.ViewDefaults;
import com.facebook.react.uimanager.events.PointerEventHelper;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: androidx.datastore.preferences.protobuf.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0592g {

    /* renamed from: f, reason: collision with root package name */
    private static volatile int f8437f = 100;

    /* renamed from: a, reason: collision with root package name */
    int f8438a;

    /* renamed from: b, reason: collision with root package name */
    int f8439b;

    /* renamed from: c, reason: collision with root package name */
    int f8440c;

    /* renamed from: d, reason: collision with root package name */
    C0593h f8441d;

    /* renamed from: e, reason: collision with root package name */
    private boolean f8442e;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: androidx.datastore.preferences.protobuf.g$b */
    private static final class b extends AbstractC0592g {

        /* renamed from: g, reason: collision with root package name */
        private final byte[] f8443g;

        /* renamed from: h, reason: collision with root package name */
        private final boolean f8444h;

        /* renamed from: i, reason: collision with root package name */
        private int f8445i;

        /* renamed from: j, reason: collision with root package name */
        private int f8446j;

        /* renamed from: k, reason: collision with root package name */
        private int f8447k;

        /* renamed from: l, reason: collision with root package name */
        private int f8448l;

        /* renamed from: m, reason: collision with root package name */
        private int f8449m;

        /* renamed from: n, reason: collision with root package name */
        private boolean f8450n;

        /* renamed from: o, reason: collision with root package name */
        private int f8451o;

        private void O() {
            int i6 = this.f8445i + this.f8446j;
            this.f8445i = i6;
            int i7 = i6 - this.f8448l;
            int i8 = this.f8451o;
            if (i7 <= i8) {
                this.f8446j = 0;
                return;
            }
            int i9 = i7 - i8;
            this.f8446j = i9;
            this.f8445i = i6 - i9;
        }

        private void Q() throws InvalidProtocolBufferException {
            if (this.f8445i - this.f8447k >= 10) {
                R();
            } else {
                S();
            }
        }

        private void R() throws InvalidProtocolBufferException {
            for (int i6 = 0; i6 < 10; i6++) {
                byte[] bArr = this.f8443g;
                int i7 = this.f8447k;
                this.f8447k = i7 + 1;
                if (bArr[i7] >= 0) {
                    return;
                }
            }
            throw InvalidProtocolBufferException.f();
        }

        private void S() throws InvalidProtocolBufferException {
            for (int i6 = 0; i6 < 10; i6++) {
                if (H() >= 0) {
                    return;
                }
            }
            throw InvalidProtocolBufferException.f();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0592g
        public String A() throws InvalidProtocolBufferException {
            int iL = L();
            if (iL > 0) {
                int i6 = this.f8445i;
                int i7 = this.f8447k;
                if (iL <= i6 - i7) {
                    String str = new String(this.f8443g, i7, iL, AbstractC0604t.f8601b);
                    this.f8447k += iL;
                    return str;
                }
            }
            if (iL == 0) {
                return PointerEventHelper.POINTER_TYPE_UNKNOWN;
            }
            if (iL < 0) {
                throw InvalidProtocolBufferException.g();
            }
            throw InvalidProtocolBufferException.m();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0592g
        public String B() throws InvalidProtocolBufferException {
            int iL = L();
            if (iL > 0) {
                int i6 = this.f8445i;
                int i7 = this.f8447k;
                if (iL <= i6 - i7) {
                    String strA = g0.a(this.f8443g, i7, iL);
                    this.f8447k += iL;
                    return strA;
                }
            }
            if (iL == 0) {
                return PointerEventHelper.POINTER_TYPE_UNKNOWN;
            }
            if (iL <= 0) {
                throw InvalidProtocolBufferException.g();
            }
            throw InvalidProtocolBufferException.m();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0592g
        public int C() throws InvalidProtocolBufferException {
            if (f()) {
                this.f8449m = 0;
                return 0;
            }
            int iL = L();
            this.f8449m = iL;
            if (h0.a(iL) != 0) {
                return this.f8449m;
            }
            throw InvalidProtocolBufferException.c();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0592g
        public int D() {
            return L();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0592g
        public long E() {
            return M();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0592g
        public boolean F(int i6) throws InvalidProtocolBufferException {
            int iB = h0.b(i6);
            if (iB == 0) {
                Q();
                return true;
            }
            if (iB == 1) {
                P(8);
                return true;
            }
            if (iB == 2) {
                P(L());
                return true;
            }
            if (iB == 3) {
                G();
                a(h0.c(h0.a(i6), 4));
                return true;
            }
            if (iB == 4) {
                return false;
            }
            if (iB != 5) {
                throw InvalidProtocolBufferException.e();
            }
            P(4);
            return true;
        }

        public byte H() throws InvalidProtocolBufferException {
            int i6 = this.f8447k;
            if (i6 == this.f8445i) {
                throw InvalidProtocolBufferException.m();
            }
            byte[] bArr = this.f8443g;
            this.f8447k = i6 + 1;
            return bArr[i6];
        }

        public byte[] I(int i6) throws InvalidProtocolBufferException {
            if (i6 > 0) {
                int i7 = this.f8445i;
                int i8 = this.f8447k;
                if (i6 <= i7 - i8) {
                    int i9 = i6 + i8;
                    this.f8447k = i9;
                    return Arrays.copyOfRange(this.f8443g, i8, i9);
                }
            }
            if (i6 > 0) {
                throw InvalidProtocolBufferException.m();
            }
            if (i6 == 0) {
                return AbstractC0604t.f8603d;
            }
            throw InvalidProtocolBufferException.g();
        }

        public int J() throws InvalidProtocolBufferException {
            int i6 = this.f8447k;
            if (this.f8445i - i6 < 4) {
                throw InvalidProtocolBufferException.m();
            }
            byte[] bArr = this.f8443g;
            this.f8447k = i6 + 4;
            return ((bArr[i6 + 3] & 255) << 24) | (bArr[i6] & 255) | ((bArr[i6 + 1] & 255) << 8) | ((bArr[i6 + 2] & 255) << 16);
        }

        public long K() throws InvalidProtocolBufferException {
            int i6 = this.f8447k;
            if (this.f8445i - i6 < 8) {
                throw InvalidProtocolBufferException.m();
            }
            byte[] bArr = this.f8443g;
            this.f8447k = i6 + 8;
            return ((bArr[i6 + 7] & 255) << 56) | (bArr[i6] & 255) | ((bArr[i6 + 1] & 255) << 8) | ((bArr[i6 + 2] & 255) << 16) | ((bArr[i6 + 3] & 255) << 24) | ((bArr[i6 + 4] & 255) << 32) | ((bArr[i6 + 5] & 255) << 40) | ((bArr[i6 + 6] & 255) << 48);
        }

        public int L() {
            int i6;
            int i7 = this.f8447k;
            int i8 = this.f8445i;
            if (i8 != i7) {
                byte[] bArr = this.f8443g;
                int i9 = i7 + 1;
                byte b6 = bArr[i7];
                if (b6 >= 0) {
                    this.f8447k = i9;
                    return b6;
                }
                if (i8 - i9 >= 9) {
                    int i10 = i7 + 2;
                    int i11 = (bArr[i9] << 7) ^ b6;
                    if (i11 < 0) {
                        i6 = i11 ^ (-128);
                    } else {
                        int i12 = i7 + 3;
                        int i13 = (bArr[i10] << 14) ^ i11;
                        if (i13 >= 0) {
                            i6 = i13 ^ 16256;
                        } else {
                            int i14 = i7 + 4;
                            int i15 = i13 ^ (bArr[i12] << 21);
                            if (i15 < 0) {
                                i6 = (-2080896) ^ i15;
                            } else {
                                i12 = i7 + 5;
                                byte b7 = bArr[i14];
                                int i16 = (i15 ^ (b7 << 28)) ^ 266354560;
                                if (b7 < 0) {
                                    i14 = i7 + 6;
                                    if (bArr[i12] < 0) {
                                        i12 = i7 + 7;
                                        if (bArr[i14] < 0) {
                                            i14 = i7 + 8;
                                            if (bArr[i12] < 0) {
                                                i12 = i7 + 9;
                                                if (bArr[i14] < 0) {
                                                    int i17 = i7 + 10;
                                                    if (bArr[i12] >= 0) {
                                                        i10 = i17;
                                                        i6 = i16;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    i6 = i16;
                                }
                                i6 = i16;
                            }
                            i10 = i14;
                        }
                        i10 = i12;
                    }
                    this.f8447k = i10;
                    return i6;
                }
            }
            return (int) N();
        }

        public long M() {
            long j6;
            long j7;
            long j8;
            int i6 = this.f8447k;
            int i7 = this.f8445i;
            if (i7 != i6) {
                byte[] bArr = this.f8443g;
                int i8 = i6 + 1;
                byte b6 = bArr[i6];
                if (b6 >= 0) {
                    this.f8447k = i8;
                    return b6;
                }
                if (i7 - i8 >= 9) {
                    int i9 = i6 + 2;
                    int i10 = (bArr[i8] << 7) ^ b6;
                    if (i10 < 0) {
                        j6 = i10 ^ (-128);
                    } else {
                        int i11 = i6 + 3;
                        int i12 = (bArr[i9] << 14) ^ i10;
                        if (i12 >= 0) {
                            j6 = i12 ^ 16256;
                            i9 = i11;
                        } else {
                            int i13 = i6 + 4;
                            int i14 = i12 ^ (bArr[i11] << 21);
                            if (i14 < 0) {
                                long j9 = (-2080896) ^ i14;
                                i9 = i13;
                                j6 = j9;
                            } else {
                                long j10 = i14;
                                i9 = i6 + 5;
                                long j11 = j10 ^ (bArr[i13] << 28);
                                if (j11 >= 0) {
                                    j8 = 266354560;
                                } else {
                                    int i15 = i6 + 6;
                                    long j12 = j11 ^ (bArr[i9] << 35);
                                    if (j12 < 0) {
                                        j7 = -34093383808L;
                                    } else {
                                        i9 = i6 + 7;
                                        j11 = j12 ^ (bArr[i15] << 42);
                                        if (j11 >= 0) {
                                            j8 = 4363953127296L;
                                        } else {
                                            i15 = i6 + 8;
                                            j12 = j11 ^ (bArr[i9] << 49);
                                            if (j12 < 0) {
                                                j7 = -558586000294016L;
                                            } else {
                                                i9 = i6 + 9;
                                                long j13 = (j12 ^ (bArr[i15] << 56)) ^ 71499008037633920L;
                                                if (j13 < 0) {
                                                    int i16 = i6 + 10;
                                                    if (bArr[i9] >= 0) {
                                                        i9 = i16;
                                                    }
                                                }
                                                j6 = j13;
                                            }
                                        }
                                    }
                                    j6 = j12 ^ j7;
                                    i9 = i15;
                                }
                                j6 = j11 ^ j8;
                            }
                        }
                    }
                    this.f8447k = i9;
                    return j6;
                }
            }
            return N();
        }

        long N() throws InvalidProtocolBufferException {
            long j6 = 0;
            for (int i6 = 0; i6 < 64; i6 += 7) {
                j6 |= (r3 & 127) << i6;
                if ((H() & 128) == 0) {
                    return j6;
                }
            }
            throw InvalidProtocolBufferException.f();
        }

        public void P(int i6) throws InvalidProtocolBufferException {
            if (i6 >= 0) {
                int i7 = this.f8445i;
                int i8 = this.f8447k;
                if (i6 <= i7 - i8) {
                    this.f8447k = i8 + i6;
                    return;
                }
            }
            if (i6 >= 0) {
                throw InvalidProtocolBufferException.m();
            }
            throw InvalidProtocolBufferException.g();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0592g
        public void a(int i6) throws InvalidProtocolBufferException {
            if (this.f8449m != i6) {
                throw InvalidProtocolBufferException.b();
            }
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0592g
        public int e() {
            return this.f8447k - this.f8448l;
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0592g
        public boolean f() {
            return this.f8447k == this.f8445i;
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0592g
        public void l(int i6) {
            this.f8451o = i6;
            O();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0592g
        public int m(int i6) throws InvalidProtocolBufferException {
            if (i6 < 0) {
                throw InvalidProtocolBufferException.g();
            }
            int iE = i6 + e();
            if (iE < 0) {
                throw InvalidProtocolBufferException.h();
            }
            int i7 = this.f8451o;
            if (iE > i7) {
                throw InvalidProtocolBufferException.m();
            }
            this.f8451o = iE;
            O();
            return i7;
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0592g
        public boolean n() {
            return M() != 0;
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0592g
        public AbstractC0591f o() {
            int iL = L();
            if (iL > 0) {
                int i6 = this.f8445i;
                int i7 = this.f8447k;
                if (iL <= i6 - i7) {
                    AbstractC0591f abstractC0591fA = (this.f8444h && this.f8450n) ? AbstractC0591f.A(this.f8443g, i7, iL) : AbstractC0591f.l(this.f8443g, i7, iL);
                    this.f8447k += iL;
                    return abstractC0591fA;
                }
            }
            return iL == 0 ? AbstractC0591f.f8403n : AbstractC0591f.z(I(iL));
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0592g
        public double p() {
            return Double.longBitsToDouble(K());
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0592g
        public int q() {
            return L();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0592g
        public int r() {
            return J();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0592g
        public long s() {
            return K();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0592g
        public float t() {
            return Float.intBitsToFloat(J());
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0592g
        public int u() {
            return L();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0592g
        public long v() {
            return M();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0592g
        public int w() {
            return J();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0592g
        public long x() {
            return K();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0592g
        public int y() {
            return AbstractC0592g.c(L());
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0592g
        public long z() {
            return AbstractC0592g.d(M());
        }

        private b(byte[] bArr, int i6, int i7, boolean z6) {
            super();
            this.f8451o = ViewDefaults.NUMBER_OF_LINES;
            this.f8443g = bArr;
            this.f8445i = i7 + i6;
            this.f8447k = i6;
            this.f8448l = i6;
            this.f8444h = z6;
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: androidx.datastore.preferences.protobuf.g$c */
    private static final class c extends AbstractC0592g {

        /* renamed from: g, reason: collision with root package name */
        private final InputStream f8452g;

        /* renamed from: h, reason: collision with root package name */
        private final byte[] f8453h;

        /* renamed from: i, reason: collision with root package name */
        private int f8454i;

        /* renamed from: j, reason: collision with root package name */
        private int f8455j;

        /* renamed from: k, reason: collision with root package name */
        private int f8456k;

        /* renamed from: l, reason: collision with root package name */
        private int f8457l;

        /* renamed from: m, reason: collision with root package name */
        private int f8458m;

        /* renamed from: n, reason: collision with root package name */
        private int f8459n;

        private static int H(InputStream inputStream) throws InvalidProtocolBufferException {
            try {
                return inputStream.available();
            } catch (InvalidProtocolBufferException e6) {
                e6.j();
                throw e6;
            }
        }

        private static int I(InputStream inputStream, byte[] bArr, int i6, int i7) throws InvalidProtocolBufferException {
            try {
                return inputStream.read(bArr, i6, i7);
            } catch (InvalidProtocolBufferException e6) {
                e6.j();
                throw e6;
            }
        }

        private AbstractC0591f J(int i6) throws IOException {
            byte[] bArrM = M(i6);
            if (bArrM != null) {
                return AbstractC0591f.i(bArrM);
            }
            int i7 = this.f8456k;
            int i8 = this.f8454i;
            int length = i8 - i7;
            this.f8458m += i8;
            this.f8456k = 0;
            this.f8454i = 0;
            List<byte[]> listN = N(i6 - length);
            byte[] bArr = new byte[i6];
            System.arraycopy(this.f8453h, i7, bArr, 0, length);
            for (byte[] bArr2 : listN) {
                System.arraycopy(bArr2, 0, bArr, length, bArr2.length);
                length += bArr2.length;
            }
            return AbstractC0591f.z(bArr);
        }

        private byte[] L(int i6, boolean z6) throws IOException {
            byte[] bArrM = M(i6);
            if (bArrM != null) {
                return z6 ? (byte[]) bArrM.clone() : bArrM;
            }
            int i7 = this.f8456k;
            int i8 = this.f8454i;
            int length = i8 - i7;
            this.f8458m += i8;
            this.f8456k = 0;
            this.f8454i = 0;
            List<byte[]> listN = N(i6 - length);
            byte[] bArr = new byte[i6];
            System.arraycopy(this.f8453h, i7, bArr, 0, length);
            for (byte[] bArr2 : listN) {
                System.arraycopy(bArr2, 0, bArr, length, bArr2.length);
                length += bArr2.length;
            }
            return bArr;
        }

        private byte[] M(int i6) throws InvalidProtocolBufferException {
            if (i6 == 0) {
                return AbstractC0604t.f8603d;
            }
            if (i6 < 0) {
                throw InvalidProtocolBufferException.g();
            }
            int i7 = this.f8458m;
            int i8 = this.f8456k;
            int i9 = i7 + i8 + i6;
            if (i9 - this.f8440c > 0) {
                throw InvalidProtocolBufferException.l();
            }
            int i10 = this.f8459n;
            if (i9 > i10) {
                W((i10 - i7) - i8);
                throw InvalidProtocolBufferException.m();
            }
            int i11 = this.f8454i - i8;
            int i12 = i6 - i11;
            if (i12 >= 4096 && i12 > H(this.f8452g)) {
                return null;
            }
            byte[] bArr = new byte[i6];
            System.arraycopy(this.f8453h, this.f8456k, bArr, 0, i11);
            this.f8458m += this.f8454i;
            this.f8456k = 0;
            this.f8454i = 0;
            while (i11 < i6) {
                int I6 = I(this.f8452g, bArr, i11, i6 - i11);
                if (I6 == -1) {
                    throw InvalidProtocolBufferException.m();
                }
                this.f8458m += I6;
                i11 += I6;
            }
            return bArr;
        }

        private List N(int i6) throws IOException {
            ArrayList arrayList = new ArrayList();
            while (i6 > 0) {
                int iMin = Math.min(i6, 4096);
                byte[] bArr = new byte[iMin];
                int i7 = 0;
                while (i7 < iMin) {
                    int i8 = this.f8452g.read(bArr, i7, iMin - i7);
                    if (i8 == -1) {
                        throw InvalidProtocolBufferException.m();
                    }
                    this.f8458m += i8;
                    i7 += i8;
                }
                i6 -= iMin;
                arrayList.add(bArr);
            }
            return arrayList;
        }

        private void T() {
            int i6 = this.f8454i + this.f8455j;
            this.f8454i = i6;
            int i7 = this.f8458m + i6;
            int i8 = this.f8459n;
            if (i7 <= i8) {
                this.f8455j = 0;
                return;
            }
            int i9 = i7 - i8;
            this.f8455j = i9;
            this.f8454i = i6 - i9;
        }

        private void U(int i6) throws InvalidProtocolBufferException {
            if (b0(i6)) {
                return;
            }
            if (i6 <= (this.f8440c - this.f8458m) - this.f8456k) {
                throw InvalidProtocolBufferException.m();
            }
            throw InvalidProtocolBufferException.l();
        }

        private static long V(InputStream inputStream, long j6) throws InvalidProtocolBufferException {
            try {
                return inputStream.skip(j6);
            } catch (InvalidProtocolBufferException e6) {
                e6.j();
                throw e6;
            }
        }

        private void X(int i6) throws InvalidProtocolBufferException {
            if (i6 < 0) {
                throw InvalidProtocolBufferException.g();
            }
            int i7 = this.f8458m;
            int i8 = this.f8456k;
            int i9 = i7 + i8 + i6;
            int i10 = this.f8459n;
            if (i9 > i10) {
                W((i10 - i7) - i8);
                throw InvalidProtocolBufferException.m();
            }
            this.f8458m = i7 + i8;
            int i11 = this.f8454i - i8;
            this.f8454i = 0;
            this.f8456k = 0;
            while (i11 < i6) {
                try {
                    long j6 = i6 - i11;
                    long jV = V(this.f8452g, j6);
                    if (jV < 0 || jV > j6) {
                        throw new IllegalStateException(this.f8452g.getClass() + "#skip returned invalid result: " + jV + "\nThe InputStream implementation is buggy.");
                    }
                    if (jV == 0) {
                        break;
                    } else {
                        i11 += (int) jV;
                    }
                } finally {
                    this.f8458m += i11;
                    T();
                }
            }
            if (i11 >= i6) {
                return;
            }
            int i12 = this.f8454i;
            int i13 = i12 - this.f8456k;
            this.f8456k = i12;
            U(1);
            while (true) {
                int i14 = i6 - i13;
                int i15 = this.f8454i;
                if (i14 <= i15) {
                    this.f8456k = i14;
                    return;
                } else {
                    i13 += i15;
                    this.f8456k = i15;
                    U(1);
                }
            }
        }

        private void Y() throws InvalidProtocolBufferException {
            if (this.f8454i - this.f8456k >= 10) {
                Z();
            } else {
                a0();
            }
        }

        private void Z() throws InvalidProtocolBufferException {
            for (int i6 = 0; i6 < 10; i6++) {
                byte[] bArr = this.f8453h;
                int i7 = this.f8456k;
                this.f8456k = i7 + 1;
                if (bArr[i7] >= 0) {
                    return;
                }
            }
            throw InvalidProtocolBufferException.f();
        }

        private void a0() throws InvalidProtocolBufferException {
            for (int i6 = 0; i6 < 10; i6++) {
                if (K() >= 0) {
                    return;
                }
            }
            throw InvalidProtocolBufferException.f();
        }

        private boolean b0(int i6) throws InvalidProtocolBufferException {
            int i7 = this.f8456k;
            int i8 = i7 + i6;
            int i9 = this.f8454i;
            if (i8 <= i9) {
                throw new IllegalStateException("refillBuffer() called when " + i6 + " bytes were already available in buffer");
            }
            int i10 = this.f8440c;
            int i11 = this.f8458m;
            if (i6 > (i10 - i11) - i7 || i11 + i7 + i6 > this.f8459n) {
                return false;
            }
            if (i7 > 0) {
                if (i9 > i7) {
                    byte[] bArr = this.f8453h;
                    System.arraycopy(bArr, i7, bArr, 0, i9 - i7);
                }
                this.f8458m += i7;
                this.f8454i -= i7;
                this.f8456k = 0;
            }
            InputStream inputStream = this.f8452g;
            byte[] bArr2 = this.f8453h;
            int i12 = this.f8454i;
            int I6 = I(inputStream, bArr2, i12, Math.min(bArr2.length - i12, (this.f8440c - this.f8458m) - i12));
            if (I6 == 0 || I6 < -1 || I6 > this.f8453h.length) {
                throw new IllegalStateException(this.f8452g.getClass() + "#read(byte[]) returned invalid result: " + I6 + "\nThe InputStream implementation is buggy.");
            }
            if (I6 <= 0) {
                return false;
            }
            this.f8454i += I6;
            T();
            if (this.f8454i >= i6) {
                return true;
            }
            return b0(i6);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0592g
        public String A() throws InvalidProtocolBufferException {
            int iQ = Q();
            if (iQ > 0) {
                int i6 = this.f8454i;
                int i7 = this.f8456k;
                if (iQ <= i6 - i7) {
                    String str = new String(this.f8453h, i7, iQ, AbstractC0604t.f8601b);
                    this.f8456k += iQ;
                    return str;
                }
            }
            if (iQ == 0) {
                return PointerEventHelper.POINTER_TYPE_UNKNOWN;
            }
            if (iQ < 0) {
                throw InvalidProtocolBufferException.g();
            }
            if (iQ > this.f8454i) {
                return new String(L(iQ, false), AbstractC0604t.f8601b);
            }
            U(iQ);
            String str2 = new String(this.f8453h, this.f8456k, iQ, AbstractC0604t.f8601b);
            this.f8456k += iQ;
            return str2;
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0592g
        public String B() throws IOException {
            byte[] bArrL;
            int iQ = Q();
            int i6 = this.f8456k;
            int i7 = this.f8454i;
            if (iQ <= i7 - i6 && iQ > 0) {
                bArrL = this.f8453h;
                this.f8456k = i6 + iQ;
            } else {
                if (iQ == 0) {
                    return PointerEventHelper.POINTER_TYPE_UNKNOWN;
                }
                if (iQ < 0) {
                    throw InvalidProtocolBufferException.g();
                }
                i6 = 0;
                if (iQ <= i7) {
                    U(iQ);
                    bArrL = this.f8453h;
                    this.f8456k = iQ;
                } else {
                    bArrL = L(iQ, false);
                }
            }
            return g0.a(bArrL, i6, iQ);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0592g
        public int C() throws InvalidProtocolBufferException {
            if (f()) {
                this.f8457l = 0;
                return 0;
            }
            int iQ = Q();
            this.f8457l = iQ;
            if (h0.a(iQ) != 0) {
                return this.f8457l;
            }
            throw InvalidProtocolBufferException.c();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0592g
        public int D() {
            return Q();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0592g
        public long E() {
            return R();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0592g
        public boolean F(int i6) throws InvalidProtocolBufferException {
            int iB = h0.b(i6);
            if (iB == 0) {
                Y();
                return true;
            }
            if (iB == 1) {
                W(8);
                return true;
            }
            if (iB == 2) {
                W(Q());
                return true;
            }
            if (iB == 3) {
                G();
                a(h0.c(h0.a(i6), 4));
                return true;
            }
            if (iB == 4) {
                return false;
            }
            if (iB != 5) {
                throw InvalidProtocolBufferException.e();
            }
            W(4);
            return true;
        }

        public byte K() throws InvalidProtocolBufferException {
            if (this.f8456k == this.f8454i) {
                U(1);
            }
            byte[] bArr = this.f8453h;
            int i6 = this.f8456k;
            this.f8456k = i6 + 1;
            return bArr[i6];
        }

        public int O() throws InvalidProtocolBufferException {
            int i6 = this.f8456k;
            if (this.f8454i - i6 < 4) {
                U(4);
                i6 = this.f8456k;
            }
            byte[] bArr = this.f8453h;
            this.f8456k = i6 + 4;
            return ((bArr[i6 + 3] & 255) << 24) | (bArr[i6] & 255) | ((bArr[i6 + 1] & 255) << 8) | ((bArr[i6 + 2] & 255) << 16);
        }

        public long P() throws InvalidProtocolBufferException {
            int i6 = this.f8456k;
            if (this.f8454i - i6 < 8) {
                U(8);
                i6 = this.f8456k;
            }
            byte[] bArr = this.f8453h;
            this.f8456k = i6 + 8;
            return ((bArr[i6 + 7] & 255) << 56) | (bArr[i6] & 255) | ((bArr[i6 + 1] & 255) << 8) | ((bArr[i6 + 2] & 255) << 16) | ((bArr[i6 + 3] & 255) << 24) | ((bArr[i6 + 4] & 255) << 32) | ((bArr[i6 + 5] & 255) << 40) | ((bArr[i6 + 6] & 255) << 48);
        }

        public int Q() {
            int i6;
            int i7 = this.f8456k;
            int i8 = this.f8454i;
            if (i8 != i7) {
                byte[] bArr = this.f8453h;
                int i9 = i7 + 1;
                byte b6 = bArr[i7];
                if (b6 >= 0) {
                    this.f8456k = i9;
                    return b6;
                }
                if (i8 - i9 >= 9) {
                    int i10 = i7 + 2;
                    int i11 = (bArr[i9] << 7) ^ b6;
                    if (i11 < 0) {
                        i6 = i11 ^ (-128);
                    } else {
                        int i12 = i7 + 3;
                        int i13 = (bArr[i10] << 14) ^ i11;
                        if (i13 >= 0) {
                            i6 = i13 ^ 16256;
                        } else {
                            int i14 = i7 + 4;
                            int i15 = i13 ^ (bArr[i12] << 21);
                            if (i15 < 0) {
                                i6 = (-2080896) ^ i15;
                            } else {
                                i12 = i7 + 5;
                                byte b7 = bArr[i14];
                                int i16 = (i15 ^ (b7 << 28)) ^ 266354560;
                                if (b7 < 0) {
                                    i14 = i7 + 6;
                                    if (bArr[i12] < 0) {
                                        i12 = i7 + 7;
                                        if (bArr[i14] < 0) {
                                            i14 = i7 + 8;
                                            if (bArr[i12] < 0) {
                                                i12 = i7 + 9;
                                                if (bArr[i14] < 0) {
                                                    int i17 = i7 + 10;
                                                    if (bArr[i12] >= 0) {
                                                        i10 = i17;
                                                        i6 = i16;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    i6 = i16;
                                }
                                i6 = i16;
                            }
                            i10 = i14;
                        }
                        i10 = i12;
                    }
                    this.f8456k = i10;
                    return i6;
                }
            }
            return (int) S();
        }

        public long R() {
            long j6;
            long j7;
            long j8;
            int i6 = this.f8456k;
            int i7 = this.f8454i;
            if (i7 != i6) {
                byte[] bArr = this.f8453h;
                int i8 = i6 + 1;
                byte b6 = bArr[i6];
                if (b6 >= 0) {
                    this.f8456k = i8;
                    return b6;
                }
                if (i7 - i8 >= 9) {
                    int i9 = i6 + 2;
                    int i10 = (bArr[i8] << 7) ^ b6;
                    if (i10 < 0) {
                        j6 = i10 ^ (-128);
                    } else {
                        int i11 = i6 + 3;
                        int i12 = (bArr[i9] << 14) ^ i10;
                        if (i12 >= 0) {
                            j6 = i12 ^ 16256;
                            i9 = i11;
                        } else {
                            int i13 = i6 + 4;
                            int i14 = i12 ^ (bArr[i11] << 21);
                            if (i14 < 0) {
                                long j9 = (-2080896) ^ i14;
                                i9 = i13;
                                j6 = j9;
                            } else {
                                long j10 = i14;
                                i9 = i6 + 5;
                                long j11 = j10 ^ (bArr[i13] << 28);
                                if (j11 >= 0) {
                                    j8 = 266354560;
                                } else {
                                    int i15 = i6 + 6;
                                    long j12 = j11 ^ (bArr[i9] << 35);
                                    if (j12 < 0) {
                                        j7 = -34093383808L;
                                    } else {
                                        i9 = i6 + 7;
                                        j11 = j12 ^ (bArr[i15] << 42);
                                        if (j11 >= 0) {
                                            j8 = 4363953127296L;
                                        } else {
                                            i15 = i6 + 8;
                                            j12 = j11 ^ (bArr[i9] << 49);
                                            if (j12 < 0) {
                                                j7 = -558586000294016L;
                                            } else {
                                                i9 = i6 + 9;
                                                long j13 = (j12 ^ (bArr[i15] << 56)) ^ 71499008037633920L;
                                                if (j13 < 0) {
                                                    int i16 = i6 + 10;
                                                    if (bArr[i9] >= 0) {
                                                        i9 = i16;
                                                    }
                                                }
                                                j6 = j13;
                                            }
                                        }
                                    }
                                    j6 = j12 ^ j7;
                                    i9 = i15;
                                }
                                j6 = j11 ^ j8;
                            }
                        }
                    }
                    this.f8456k = i9;
                    return j6;
                }
            }
            return S();
        }

        long S() throws InvalidProtocolBufferException {
            long j6 = 0;
            for (int i6 = 0; i6 < 64; i6 += 7) {
                j6 |= (r3 & 127) << i6;
                if ((K() & 128) == 0) {
                    return j6;
                }
            }
            throw InvalidProtocolBufferException.f();
        }

        public void W(int i6) throws InvalidProtocolBufferException {
            int i7 = this.f8454i;
            int i8 = this.f8456k;
            if (i6 > i7 - i8 || i6 < 0) {
                X(i6);
            } else {
                this.f8456k = i8 + i6;
            }
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0592g
        public void a(int i6) throws InvalidProtocolBufferException {
            if (this.f8457l != i6) {
                throw InvalidProtocolBufferException.b();
            }
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0592g
        public int e() {
            return this.f8458m + this.f8456k;
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0592g
        public boolean f() {
            return this.f8456k == this.f8454i && !b0(1);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0592g
        public void l(int i6) {
            this.f8459n = i6;
            T();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0592g
        public int m(int i6) throws InvalidProtocolBufferException {
            if (i6 < 0) {
                throw InvalidProtocolBufferException.g();
            }
            int i7 = i6 + this.f8458m + this.f8456k;
            if (i7 < 0) {
                throw InvalidProtocolBufferException.h();
            }
            int i8 = this.f8459n;
            if (i7 > i8) {
                throw InvalidProtocolBufferException.m();
            }
            this.f8459n = i7;
            T();
            return i8;
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0592g
        public boolean n() {
            return R() != 0;
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0592g
        public AbstractC0591f o() throws InvalidProtocolBufferException {
            int iQ = Q();
            int i6 = this.f8454i;
            int i7 = this.f8456k;
            if (iQ <= i6 - i7 && iQ > 0) {
                AbstractC0591f abstractC0591fL = AbstractC0591f.l(this.f8453h, i7, iQ);
                this.f8456k += iQ;
                return abstractC0591fL;
            }
            if (iQ == 0) {
                return AbstractC0591f.f8403n;
            }
            if (iQ >= 0) {
                return J(iQ);
            }
            throw InvalidProtocolBufferException.g();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0592g
        public double p() {
            return Double.longBitsToDouble(P());
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0592g
        public int q() {
            return Q();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0592g
        public int r() {
            return O();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0592g
        public long s() {
            return P();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0592g
        public float t() {
            return Float.intBitsToFloat(O());
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0592g
        public int u() {
            return Q();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0592g
        public long v() {
            return R();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0592g
        public int w() {
            return O();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0592g
        public long x() {
            return P();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0592g
        public int y() {
            return AbstractC0592g.c(Q());
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0592g
        public long z() {
            return AbstractC0592g.d(R());
        }

        private c(InputStream inputStream, int i6) {
            super();
            this.f8459n = ViewDefaults.NUMBER_OF_LINES;
            AbstractC0604t.b(inputStream, "input");
            this.f8452g = inputStream;
            this.f8453h = new byte[i6];
            this.f8454i = 0;
            this.f8456k = 0;
            this.f8458m = 0;
        }
    }

    public static int c(int i6) {
        return (-(i6 & 1)) ^ (i6 >>> 1);
    }

    public static long d(long j6) {
        return (-(j6 & 1)) ^ (j6 >>> 1);
    }

    public static AbstractC0592g g(InputStream inputStream) {
        return h(inputStream, 4096);
    }

    public static AbstractC0592g h(InputStream inputStream, int i6) {
        if (i6 > 0) {
            return inputStream == null ? i(AbstractC0604t.f8603d) : new c(inputStream, i6);
        }
        throw new IllegalArgumentException("bufferSize must be > 0");
    }

    public static AbstractC0592g i(byte[] bArr) {
        return j(bArr, 0, bArr.length);
    }

    public static AbstractC0592g j(byte[] bArr, int i6, int i7) {
        return k(bArr, i6, i7, false);
    }

    static AbstractC0592g k(byte[] bArr, int i6, int i7, boolean z6) {
        b bVar = new b(bArr, i6, i7, z6);
        try {
            bVar.m(i7);
            return bVar;
        } catch (InvalidProtocolBufferException e6) {
            throw new IllegalArgumentException(e6);
        }
    }

    public abstract String A();

    public abstract String B();

    public abstract int C();

    public abstract int D();

    public abstract long E();

    public abstract boolean F(int i6);

    public void G() throws InvalidProtocolBufferException {
        int iC;
        do {
            iC = C();
            if (iC == 0) {
                return;
            }
            b();
            this.f8438a++;
            this.f8438a--;
        } while (F(iC));
    }

    public abstract void a(int i6);

    public void b() throws InvalidProtocolBufferException {
        if (this.f8438a >= this.f8439b) {
            throw InvalidProtocolBufferException.i();
        }
    }

    public abstract int e();

    public abstract boolean f();

    public abstract void l(int i6);

    public abstract int m(int i6);

    public abstract boolean n();

    public abstract AbstractC0591f o();

    public abstract double p();

    public abstract int q();

    public abstract int r();

    public abstract long s();

    public abstract float t();

    public abstract int u();

    public abstract long v();

    public abstract int w();

    public abstract long x();

    public abstract int y();

    public abstract long z();

    private AbstractC0592g() {
        this.f8439b = f8437f;
        this.f8440c = ViewDefaults.NUMBER_OF_LINES;
        this.f8442e = false;
    }
}
