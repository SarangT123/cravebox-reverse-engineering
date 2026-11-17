package Y2;

import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.nio.channels.FileChannel;
import java.util.NoSuchElementException;
import java.util.logging.Level;
import java.util.logging.Logger;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
class h implements Closeable {

    /* renamed from: s, reason: collision with root package name */
    private static final Logger f5594s = Logger.getLogger(h.class.getName());

    /* renamed from: m, reason: collision with root package name */
    private final RandomAccessFile f5595m;

    /* renamed from: n, reason: collision with root package name */
    int f5596n;

    /* renamed from: o, reason: collision with root package name */
    private int f5597o;

    /* renamed from: p, reason: collision with root package name */
    private b f5598p;

    /* renamed from: q, reason: collision with root package name */
    private b f5599q;

    /* renamed from: r, reason: collision with root package name */
    private final byte[] f5600r = new byte[16];

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class a implements d {

        /* renamed from: a, reason: collision with root package name */
        boolean f5601a = true;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ StringBuilder f5602b;

        a(StringBuilder sb) {
            this.f5602b = sb;
        }

        @Override // Y2.h.d
        public void a(InputStream inputStream, int i6) {
            if (this.f5601a) {
                this.f5601a = false;
            } else {
                this.f5602b.append(", ");
            }
            this.f5602b.append(i6);
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static class b {

        /* renamed from: c, reason: collision with root package name */
        static final b f5604c = new b(0, 0);

        /* renamed from: a, reason: collision with root package name */
        final int f5605a;

        /* renamed from: b, reason: collision with root package name */
        final int f5606b;

        b(int i6, int i7) {
            this.f5605a = i6;
            this.f5606b = i7;
        }

        public String toString() {
            return getClass().getSimpleName() + "[position = " + this.f5605a + ", length = " + this.f5606b + "]";
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    private final class c extends InputStream {

        /* renamed from: m, reason: collision with root package name */
        private int f5607m;

        /* renamed from: n, reason: collision with root package name */
        private int f5608n;

        /* synthetic */ c(h hVar, b bVar, a aVar) {
            this(bVar);
        }

        @Override // java.io.InputStream
        public int read(byte[] bArr, int i6, int i7) throws IOException {
            h.T(bArr, "buffer");
            if ((i6 | i7) < 0 || i7 > bArr.length - i6) {
                throw new ArrayIndexOutOfBoundsException();
            }
            int i8 = this.f5608n;
            if (i8 <= 0) {
                return -1;
            }
            if (i7 > i8) {
                i7 = i8;
            }
            h.this.h0(this.f5607m, bArr, i6, i7);
            this.f5607m = h.this.p0(this.f5607m + i7);
            this.f5608n -= i7;
            return i7;
        }

        private c(b bVar) {
            this.f5607m = h.this.p0(bVar.f5605a + 4);
            this.f5608n = bVar.f5606b;
        }

        @Override // java.io.InputStream
        public int read() throws IOException {
            if (this.f5608n == 0) {
                return -1;
            }
            h.this.f5595m.seek(this.f5607m);
            int i6 = h.this.f5595m.read();
            this.f5607m = h.this.p0(this.f5607m + 1);
            this.f5608n--;
            return i6;
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public interface d {
        void a(InputStream inputStream, int i6);
    }

    public h(File file) throws IOException {
        if (!file.exists()) {
            M(file);
        }
        this.f5595m = V(file);
        Y();
    }

    private void D(int i6) throws IOException {
        int i7 = i6 + 4;
        int iE0 = e0();
        if (iE0 >= i7) {
            return;
        }
        int i8 = this.f5596n;
        do {
            iE0 += i8;
            i8 <<= 1;
        } while (iE0 < i7);
        j0(i8);
        b bVar = this.f5599q;
        int iP0 = p0(bVar.f5605a + 4 + bVar.f5606b);
        if (iP0 < this.f5598p.f5605a) {
            FileChannel channel = this.f5595m.getChannel();
            channel.position(this.f5596n);
            long j6 = iP0 - 4;
            if (channel.transferTo(16L, j6, channel) != j6) {
                throw new AssertionError("Copied insufficient number of bytes!");
            }
        }
        int i9 = this.f5599q.f5605a;
        int i10 = this.f5598p.f5605a;
        if (i9 < i10) {
            int i11 = (this.f5596n + i9) - 16;
            w0(i8, this.f5597o, i10, i11);
            this.f5599q = new b(i11, this.f5599q.f5606b);
        } else {
            w0(i8, this.f5597o, i10, i9);
        }
        this.f5596n = i8;
    }

    private static void M(File file) throws IOException {
        File file2 = new File(file.getPath() + ".tmp");
        RandomAccessFile randomAccessFileV = V(file2);
        try {
            randomAccessFileV.setLength(4096L);
            randomAccessFileV.seek(0L);
            byte[] bArr = new byte[16];
            y0(bArr, 4096, 0, 0, 0);
            randomAccessFileV.write(bArr);
            randomAccessFileV.close();
            if (!file2.renameTo(file)) {
                throw new IOException("Rename failed!");
            }
        } catch (Throwable th) {
            randomAccessFileV.close();
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Object T(Object obj, String str) {
        if (obj != null) {
            return obj;
        }
        throw new NullPointerException(str);
    }

    private static RandomAccessFile V(File file) {
        return new RandomAccessFile(file, "rwd");
    }

    private b W(int i6) throws IOException {
        if (i6 == 0) {
            return b.f5604c;
        }
        this.f5595m.seek(i6);
        return new b(i6, this.f5595m.readInt());
    }

    private void Y() throws IOException {
        this.f5595m.seek(0L);
        this.f5595m.readFully(this.f5600r);
        int iZ = Z(this.f5600r, 0);
        this.f5596n = iZ;
        if (iZ <= this.f5595m.length()) {
            this.f5597o = Z(this.f5600r, 4);
            int iZ2 = Z(this.f5600r, 8);
            int iZ3 = Z(this.f5600r, 12);
            this.f5598p = W(iZ2);
            this.f5599q = W(iZ3);
            return;
        }
        throw new IOException("File is truncated. Expected length: " + this.f5596n + ", Actual length: " + this.f5595m.length());
    }

    private static int Z(byte[] bArr, int i6) {
        return ((bArr[i6] & 255) << 24) + ((bArr[i6 + 1] & 255) << 16) + ((bArr[i6 + 2] & 255) << 8) + (bArr[i6 + 3] & 255);
    }

    private int e0() {
        return this.f5596n - n0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h0(int i6, byte[] bArr, int i7, int i8) throws IOException {
        int iP0 = p0(i6);
        int i9 = iP0 + i8;
        int i10 = this.f5596n;
        if (i9 <= i10) {
            this.f5595m.seek(iP0);
            this.f5595m.readFully(bArr, i7, i8);
            return;
        }
        int i11 = i10 - iP0;
        this.f5595m.seek(iP0);
        this.f5595m.readFully(bArr, i7, i11);
        this.f5595m.seek(16L);
        this.f5595m.readFully(bArr, i7 + i11, i8 - i11);
    }

    private void i0(int i6, byte[] bArr, int i7, int i8) throws IOException {
        int iP0 = p0(i6);
        int i9 = iP0 + i8;
        int i10 = this.f5596n;
        if (i9 <= i10) {
            this.f5595m.seek(iP0);
            this.f5595m.write(bArr, i7, i8);
            return;
        }
        int i11 = i10 - iP0;
        this.f5595m.seek(iP0);
        this.f5595m.write(bArr, i7, i11);
        this.f5595m.seek(16L);
        this.f5595m.write(bArr, i7 + i11, i8 - i11);
    }

    private void j0(int i6) throws IOException {
        this.f5595m.setLength(i6);
        this.f5595m.getChannel().force(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int p0(int i6) {
        int i7 = this.f5596n;
        return i6 < i7 ? i6 : (i6 + 16) - i7;
    }

    private void w0(int i6, int i7, int i8, int i9) throws IOException {
        y0(this.f5600r, i6, i7, i8, i9);
        this.f5595m.seek(0L);
        this.f5595m.write(this.f5600r);
    }

    private static void x0(byte[] bArr, int i6, int i7) {
        bArr[i6] = (byte) (i7 >> 24);
        bArr[i6 + 1] = (byte) (i7 >> 16);
        bArr[i6 + 2] = (byte) (i7 >> 8);
        bArr[i6 + 3] = (byte) i7;
    }

    private static void y0(byte[] bArr, int... iArr) {
        int i6 = 0;
        for (int i7 : iArr) {
            x0(bArr, i6, i7);
            i6 += 4;
        }
    }

    public synchronized void F(d dVar) {
        int iP0 = this.f5598p.f5605a;
        for (int i6 = 0; i6 < this.f5597o; i6++) {
            b bVarW = W(iP0);
            dVar.a(new c(this, bVarW, null), bVarW.f5606b);
            iP0 = p0(bVarW.f5605a + 4 + bVarW.f5606b);
        }
    }

    public synchronized boolean R() {
        return this.f5597o == 0;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        this.f5595m.close();
    }

    public synchronized void g0() {
        try {
            if (R()) {
                throw new NoSuchElementException();
            }
            if (this.f5597o == 1) {
                y();
            } else {
                b bVar = this.f5598p;
                int iP0 = p0(bVar.f5605a + 4 + bVar.f5606b);
                h0(iP0, this.f5600r, 0, 4);
                int iZ = Z(this.f5600r, 0);
                w0(this.f5596n, this.f5597o - 1, iP0, this.f5599q.f5605a);
                this.f5597o--;
                this.f5598p = new b(iP0, iZ);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public int n0() {
        if (this.f5597o == 0) {
            return 16;
        }
        b bVar = this.f5599q;
        int i6 = bVar.f5605a;
        int i7 = this.f5598p.f5605a;
        return i6 >= i7 ? (i6 - i7) + 4 + bVar.f5606b + 16 : (((i6 + 4) + bVar.f5606b) + this.f5596n) - i7;
    }

    public void t(byte[] bArr) {
        x(bArr, 0, bArr.length);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append('[');
        sb.append("fileLength=");
        sb.append(this.f5596n);
        sb.append(", size=");
        sb.append(this.f5597o);
        sb.append(", first=");
        sb.append(this.f5598p);
        sb.append(", last=");
        sb.append(this.f5599q);
        sb.append(", element lengths=[");
        try {
            F(new a(sb));
        } catch (IOException e6) {
            f5594s.log(Level.WARNING, "read error", (Throwable) e6);
        }
        sb.append("]]");
        return sb.toString();
    }

    public synchronized void x(byte[] bArr, int i6, int i7) {
        int iP0;
        try {
            T(bArr, "buffer");
            if ((i6 | i7) < 0 || i7 > bArr.length - i6) {
                throw new IndexOutOfBoundsException();
            }
            D(i7);
            boolean zR = R();
            if (zR) {
                iP0 = 16;
            } else {
                b bVar = this.f5599q;
                iP0 = p0(bVar.f5605a + 4 + bVar.f5606b);
            }
            b bVar2 = new b(iP0, i7);
            x0(this.f5600r, 0, i7);
            i0(bVar2.f5605a, this.f5600r, 0, 4);
            i0(bVar2.f5605a + 4, bArr, i6, i7);
            w0(this.f5596n, this.f5597o + 1, zR ? bVar2.f5605a : this.f5598p.f5605a, bVar2.f5605a);
            this.f5599q = bVar2;
            this.f5597o++;
            if (zR) {
                this.f5598p = bVar2;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void y() {
        try {
            w0(4096, 0, 0, 0);
            this.f5597o = 0;
            b bVar = b.f5604c;
            this.f5598p = bVar;
            this.f5599q = bVar;
            if (this.f5596n > 4096) {
                j0(4096);
            }
            this.f5596n = 4096;
        } catch (Throwable th) {
            throw th;
        }
    }
}
