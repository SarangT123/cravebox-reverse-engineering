package com.facebook.soloader;

import android.content.Context;
import android.os.Parcel;
import com.facebook.react.uimanager.ViewDefaults;
import java.io.Closeable;
import java.io.File;
import java.io.FilenameFilter;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.io.SyncFailedException;
import java.util.Arrays;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class F extends C0909f implements InterfaceC0905b {

    /* renamed from: d, reason: collision with root package name */
    protected final Context f11027d;

    /* renamed from: e, reason: collision with root package name */
    private String[] f11028e;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class a implements FilenameFilter {
        a() {
        }

        @Override // java.io.FilenameFilter
        public boolean accept(File file, String str) {
            return (str.equals("dso_state") || str.equals("dso_lock") || str.equals("dso_deps")) ? false : true;
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class b implements Runnable {

        /* renamed from: m, reason: collision with root package name */
        final /* synthetic */ boolean f11030m;

        /* renamed from: n, reason: collision with root package name */
        final /* synthetic */ File f11031n;

        /* renamed from: o, reason: collision with root package name */
        final /* synthetic */ n f11032o;

        b(boolean z6, File file, n nVar) {
            this.f11030m = z6;
            this.f11031n = file;
            this.f11032o = nVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            p.f("fb-UnpackingSoSource", "starting syncer worker");
            try {
                try {
                    if (this.f11030m) {
                        SysUtil.f(F.this.f11064a);
                    }
                    F.u(this.f11031n, (byte) 1, this.f11030m);
                    p.f("fb-UnpackingSoSource", "releasing dso store lock for " + F.this.f11064a + " (from syncer thread)");
                    this.f11032o.close();
                } catch (Throwable th) {
                    p.f("fb-UnpackingSoSource", "releasing dso store lock for " + F.this.f11064a + " (from syncer thread)");
                    this.f11032o.close();
                    throw th;
                }
            } catch (IOException e6) {
                throw new RuntimeException(e6);
            }
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static class c {

        /* renamed from: m, reason: collision with root package name */
        public final String f11034m;

        /* renamed from: n, reason: collision with root package name */
        public final String f11035n;

        public c(String str, String str2) {
            this.f11034m = str;
            this.f11035n = str2;
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    protected static final class d implements Closeable {

        /* renamed from: m, reason: collision with root package name */
        private final c f11036m;

        /* renamed from: n, reason: collision with root package name */
        private final InputStream f11037n;

        public d(c cVar, InputStream inputStream) {
            this.f11036m = cVar;
            this.f11037n = inputStream;
        }

        public int available() {
            return this.f11037n.available();
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            this.f11037n.close();
        }

        public c h() {
            return this.f11036m;
        }
    }

    protected F(Context context, String str, boolean z6) {
        super(p(context, str), z6 ? 1 : 0);
        this.f11027d = context;
    }

    private void j() throws IOException {
        File[] fileArrListFiles = this.f11064a.listFiles(new a());
        if (fileArrListFiles == null) {
            throw new IOException("unable to list directory " + this.f11064a);
        }
        for (File file : fileArrListFiles) {
            p.f("fb-UnpackingSoSource", "Deleting " + file);
            SysUtil.c(file);
        }
    }

    private static boolean m(int i6) {
        return (i6 & 2) != 0;
    }

    public static File p(Context context, String str) {
        return new File(context.getApplicationInfo().dataDir + "/" + str);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0073  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private boolean r(com.facebook.soloader.n r13, int r14) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 259
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.soloader.F.r(com.facebook.soloader.n, int):boolean");
    }

    private static boolean s(int i6) {
        return (i6 & 1) != 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void u(File file, byte b6, boolean z6) throws IOException {
        try {
            RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
            try {
                randomAccessFile.seek(0L);
                randomAccessFile.write(b6);
                randomAccessFile.setLength(randomAccessFile.getFilePointer());
                if (z6) {
                    randomAccessFile.getFD().sync();
                }
                randomAccessFile.close();
            } finally {
            }
        } catch (SyncFailedException e6) {
            p.h("fb-UnpackingSoSource", "state file sync failed", e6);
        }
    }

    @Override // com.facebook.soloader.InterfaceC0905b
    public void a() throws Throwable {
        try {
            n nVarI = SysUtil.i(this.f11064a, new File(this.f11064a, "dso_lock"));
            if (nVarI != null) {
                nVarI.close();
            }
        } catch (Exception e6) {
            p.c("fb-UnpackingSoSource", "Encountered exception during wait for unpacking trying to acquire file lock for " + getClass().getName() + " (" + this.f11064a + "): ", e6);
        }
    }

    @Override // com.facebook.soloader.D
    public void e(int i6) throws IOException {
        SysUtil.m(this.f11064a);
        if (!this.f11064a.canWrite() && !this.f11064a.setWritable(true)) {
            throw new IOException("error adding " + this.f11064a.getCanonicalPath() + " write permission");
        }
        n nVar = null;
        try {
            try {
                n nVarI = SysUtil.i(this.f11064a, new File(this.f11064a, "dso_lock"));
                try {
                    p.f("fb-UnpackingSoSource", "locked dso store " + this.f11064a);
                    if (!this.f11064a.canWrite() && !this.f11064a.setWritable(true)) {
                        throw new IOException("error adding " + this.f11064a.getCanonicalPath() + " write permission");
                    }
                    if (!r(nVarI, i6)) {
                        p.d("fb-UnpackingSoSource", "dso store is up-to-date: " + this.f11064a);
                        nVar = nVarI;
                    }
                    if (nVar != null) {
                        p.f("fb-UnpackingSoSource", "releasing dso store lock for " + this.f11064a);
                        nVar.close();
                    } else {
                        p.f("fb-UnpackingSoSource", "not releasing dso store lock for " + this.f11064a + " (syncer thread started)");
                    }
                    if (!this.f11064a.canWrite() || this.f11064a.setWritable(false)) {
                        return;
                    }
                    throw new IOException("error removing " + this.f11064a.getCanonicalPath() + " write permission");
                } catch (Throwable th) {
                    th = th;
                    nVar = nVarI;
                    if (nVar != null) {
                        p.f("fb-UnpackingSoSource", "releasing dso store lock for " + this.f11064a);
                        nVar.close();
                    } else {
                        p.f("fb-UnpackingSoSource", "not releasing dso store lock for " + this.f11064a + " (syncer thread started)");
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                if (!this.f11064a.canWrite() || this.f11064a.setWritable(false)) {
                    throw th2;
                }
                throw new IOException("error removing " + this.f11064a.getCanonicalPath() + " write permission");
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    protected boolean k(byte[] bArr) throws IOException {
        try {
            RandomAccessFile randomAccessFile = new RandomAccessFile(new File(this.f11064a, "dso_deps"), "rw");
            try {
                if (randomAccessFile.length() != 0) {
                    int length = (int) randomAccessFile.length();
                    byte[] bArr2 = new byte[length];
                    if (randomAccessFile.read(bArr2) == length) {
                        boolean zL = l(bArr2, bArr);
                        randomAccessFile.close();
                        return zL;
                    }
                    p.f("fb-UnpackingSoSource", "short read of so store deps file: marking unclean");
                }
                randomAccessFile.close();
                return true;
            } finally {
            }
        } catch (IOException e6) {
            p.h("fb-UnpackingSoSource", "failed to compare whether deps changed", e6);
            return true;
        }
    }

    protected boolean l(byte[] bArr, byte[] bArr2) {
        return !Arrays.equals(bArr, bArr2);
    }

    protected byte[] n() {
        Parcel parcelObtain = Parcel.obtain();
        e eVarQ = q();
        try {
            c[] cVarArrH = eVarQ.h();
            parcelObtain.writeInt(cVarArrH.length);
            for (c cVar : cVarArrH) {
                parcelObtain.writeString(cVar.f11034m);
                parcelObtain.writeString(cVar.f11035n);
            }
            eVarQ.close();
            byte[] bArrMarshall = parcelObtain.marshall();
            parcelObtain.recycle();
            return bArrMarshall;
        } catch (Throwable th) {
            if (eVarQ != null) {
                try {
                    eVarQ.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    public c[] o() {
        e eVarQ = q();
        try {
            c[] cVarArrH = eVarQ.h();
            eVarQ.close();
            return cVarArrH;
        } catch (Throwable th) {
            if (eVarQ != null) {
                try {
                    eVarQ.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    protected abstract e q();

    public void t(String[] strArr) {
        this.f11028e = strArr;
    }

    protected F(Context context, String str) {
        this(context, str, true);
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    protected static abstract class e implements Closeable {
        protected e() {
        }

        public void f(d dVar, byte[] bArr, File file) {
            p.d("fb-UnpackingSoSource", "extracting DSO " + dVar.h().f11034m);
            File file2 = new File(file, dVar.h().f11034m);
            try {
                try {
                    RandomAccessFile randomAccessFile = new RandomAccessFile(file2, "rw");
                    try {
                        int iAvailable = dVar.available();
                        if (iAvailable > 1) {
                            SysUtil.d(randomAccessFile.getFD(), iAvailable);
                        }
                        SysUtil.a(randomAccessFile, dVar.f11037n, ViewDefaults.NUMBER_OF_LINES, bArr);
                        randomAccessFile.setLength(randomAccessFile.getFilePointer());
                        if (file2.setExecutable(true, false)) {
                            randomAccessFile.close();
                        } else {
                            throw new IOException("cannot make file executable: " + file2);
                        }
                    } finally {
                    }
                } catch (IOException e6) {
                    p.b("fb-UnpackingSoSource", "error extracting dso  " + file2 + " due to: " + e6);
                    SysUtil.c(file2);
                    throw e6;
                }
            } finally {
                if (file2.exists() && !file2.setWritable(false)) {
                    p.b("SoLoader", "Error removing " + file2 + " write permission from directory " + file + " (writable: " + file.canWrite() + ")");
                }
            }
        }

        public abstract c[] h();

        public abstract void i(File file);

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }
    }
}
