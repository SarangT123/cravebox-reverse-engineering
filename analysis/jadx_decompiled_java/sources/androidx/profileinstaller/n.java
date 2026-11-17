package androidx.profileinstaller;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import com.microsoft.codepush.react.CodePushConstants;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Objects;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class n {

    /* renamed from: a, reason: collision with root package name */
    private static final androidx.concurrent.futures.d f9278a = androidx.concurrent.futures.d.B();

    /* renamed from: b, reason: collision with root package name */
    private static final Object f9279b = new Object();

    /* renamed from: c, reason: collision with root package name */
    private static c f9280c = null;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    private static class a {
        static PackageInfo a(PackageManager packageManager, Context context) {
            return packageManager.getPackageInfo(context.getPackageName(), PackageManager.PackageInfoFlags.of(0L));
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static class b {

        /* renamed from: a, reason: collision with root package name */
        final int f9281a;

        /* renamed from: b, reason: collision with root package name */
        final int f9282b;

        /* renamed from: c, reason: collision with root package name */
        final long f9283c;

        /* renamed from: d, reason: collision with root package name */
        final long f9284d;

        b(int i6, int i7, long j6, long j7) {
            this.f9281a = i6;
            this.f9282b = i7;
            this.f9283c = j6;
            this.f9284d = j7;
        }

        static b a(File file) throws IOException {
            DataInputStream dataInputStream = new DataInputStream(new FileInputStream(file));
            try {
                b bVar = new b(dataInputStream.readInt(), dataInputStream.readInt(), dataInputStream.readLong(), dataInputStream.readLong());
                dataInputStream.close();
                return bVar;
            } finally {
            }
        }

        void b(File file) throws IOException {
            file.delete();
            DataOutputStream dataOutputStream = new DataOutputStream(new FileOutputStream(file));
            try {
                dataOutputStream.writeInt(this.f9281a);
                dataOutputStream.writeInt(this.f9282b);
                dataOutputStream.writeLong(this.f9283c);
                dataOutputStream.writeLong(this.f9284d);
                dataOutputStream.close();
            } catch (Throwable th) {
                try {
                    dataOutputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && (obj instanceof b)) {
                b bVar = (b) obj;
                if (this.f9282b == bVar.f9282b && this.f9283c == bVar.f9283c && this.f9281a == bVar.f9281a && this.f9284d == bVar.f9284d) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return Objects.hash(Integer.valueOf(this.f9282b), Long.valueOf(this.f9283c), Integer.valueOf(this.f9281a), Long.valueOf(this.f9284d));
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static class c {

        /* renamed from: a, reason: collision with root package name */
        final int f9285a;

        /* renamed from: b, reason: collision with root package name */
        private final boolean f9286b;

        /* renamed from: c, reason: collision with root package name */
        private final boolean f9287c;

        c(int i6, boolean z6, boolean z7) {
            this.f9285a = i6;
            this.f9287c = z7;
            this.f9286b = z6;
        }
    }

    private static long a(Context context) {
        PackageManager packageManager = context.getApplicationContext().getPackageManager();
        return Build.VERSION.SDK_INT >= 33 ? a.a(packageManager, context).lastUpdateTime : packageManager.getPackageInfo(context.getPackageName(), 0).lastUpdateTime;
    }

    private static c b(int i6, boolean z6, boolean z7) {
        c cVar = new c(i6, z6, z7);
        f9280c = cVar;
        f9278a.x(cVar);
        return f9280c;
    }

    static c c(Context context, boolean z6) {
        b bVarA;
        int i6;
        c cVar;
        if (!z6 && (cVar = f9280c) != null) {
            return cVar;
        }
        synchronized (f9279b) {
            if (!z6) {
                try {
                    c cVar2 = f9280c;
                    if (cVar2 != null) {
                        return cVar2;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            int i7 = Build.VERSION.SDK_INT;
            int i8 = 0;
            if (i7 >= 28 && i7 != 30) {
                File file = new File(new File("/data/misc/profiles/ref/", context.getPackageName()), "primary.prof");
                long length = file.length();
                boolean z7 = file.exists() && length > 0;
                File file2 = new File(new File("/data/misc/profiles/cur/0/", context.getPackageName()), "primary.prof");
                long length2 = file2.length();
                boolean z8 = file2.exists() && length2 > 0;
                try {
                    long jA = a(context);
                    File file3 = new File(context.getFilesDir(), "profileInstalled");
                    if (file3.exists()) {
                        try {
                            bVarA = b.a(file3);
                        } catch (IOException unused) {
                            return b(131072, z7, z8);
                        }
                    } else {
                        bVarA = null;
                    }
                    if (bVarA != null && bVarA.f9283c == jA && (i6 = bVarA.f9282b) != 2) {
                        i8 = i6;
                    } else if (z7) {
                        i8 = 1;
                    } else if (z8) {
                        i8 = 2;
                    }
                    if (z6 && z8 && i8 != 1) {
                        i8 = 2;
                    }
                    if (bVarA != null && bVarA.f9282b == 2 && i8 == 1 && length < bVarA.f9284d) {
                        i8 = 3;
                    }
                    int i9 = i8;
                    b bVar = new b(1, i9, jA, length2);
                    if (bVarA == null || !bVarA.equals(bVar)) {
                        try {
                            bVar.b(file3);
                        } catch (IOException unused2) {
                            i9 = 196608;
                        }
                    }
                    return b(i9, z7, z8);
                } catch (PackageManager.NameNotFoundException unused3) {
                    return b(65536, z7, z8);
                }
            }
            return b(CodePushConstants.DOWNLOAD_BUFFER_SIZE, false, false);
        }
    }
}
