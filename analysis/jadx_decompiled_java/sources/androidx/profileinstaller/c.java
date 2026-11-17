package androidx.profileinstaller;

import android.content.res.AssetManager;
import android.os.Build;
import androidx.profileinstaller.h;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class c {

    /* renamed from: a, reason: collision with root package name */
    private final AssetManager f9239a;

    /* renamed from: b, reason: collision with root package name */
    private final Executor f9240b;

    /* renamed from: c, reason: collision with root package name */
    private final h.c f9241c;

    /* renamed from: e, reason: collision with root package name */
    private final File f9243e;

    /* renamed from: f, reason: collision with root package name */
    private final String f9244f;

    /* renamed from: g, reason: collision with root package name */
    private final String f9245g;

    /* renamed from: h, reason: collision with root package name */
    private final String f9246h;

    /* renamed from: j, reason: collision with root package name */
    private d[] f9248j;

    /* renamed from: k, reason: collision with root package name */
    private byte[] f9249k;

    /* renamed from: i, reason: collision with root package name */
    private boolean f9247i = false;

    /* renamed from: d, reason: collision with root package name */
    private final byte[] f9242d = d();

    public c(AssetManager assetManager, Executor executor, h.c cVar, String str, String str2, String str3, File file) {
        this.f9239a = assetManager;
        this.f9240b = executor;
        this.f9241c = cVar;
        this.f9244f = str;
        this.f9245g = str2;
        this.f9246h = str3;
        this.f9243e = file;
    }

    private c b(d[] dVarArr, byte[] bArr) throws IOException {
        InputStream inputStreamG;
        try {
            inputStreamG = g(this.f9239a, this.f9246h);
        } catch (FileNotFoundException e6) {
            this.f9241c.b(9, e6);
        } catch (IOException e7) {
            this.f9241c.b(7, e7);
        } catch (IllegalStateException e8) {
            this.f9248j = null;
            this.f9241c.b(8, e8);
        }
        if (inputStreamG == null) {
            if (inputStreamG != null) {
                inputStreamG.close();
            }
            return null;
        }
        try {
            this.f9248j = m.q(inputStreamG, m.o(inputStreamG, m.f9277b), bArr, dVarArr);
            inputStreamG.close();
            return this;
        } catch (Throwable th) {
            try {
                inputStreamG.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    private void c() {
        if (!this.f9247i) {
            throw new IllegalStateException("This device doesn't support aot. Did you call deviceSupportsAotProfile()?");
        }
    }

    private static byte[] d() {
        int i6 = Build.VERSION.SDK_INT;
        if (i6 > 34) {
            return null;
        }
        switch (i6) {
        }
        return null;
    }

    private InputStream f(AssetManager assetManager) {
        try {
            return g(assetManager, this.f9245g);
        } catch (FileNotFoundException e6) {
            this.f9241c.b(6, e6);
            return null;
        } catch (IOException e7) {
            this.f9241c.b(7, e7);
            return null;
        }
    }

    private InputStream g(AssetManager assetManager, String str) {
        try {
            return assetManager.openFd(str).createInputStream();
        } catch (FileNotFoundException e6) {
            String message = e6.getMessage();
            if (message != null && message.contains("compressed")) {
                this.f9241c.a(5, null);
            }
            return null;
        }
    }

    private d[] i(InputStream inputStream) throws IOException {
        try {
            try {
                try {
                    d[] dVarArrW = m.w(inputStream, m.o(inputStream, m.f9276a), this.f9244f);
                    try {
                        inputStream.close();
                        return dVarArrW;
                    } catch (IOException e6) {
                        this.f9241c.b(7, e6);
                        return dVarArrW;
                    }
                } catch (IllegalStateException e7) {
                    this.f9241c.b(8, e7);
                    return null;
                }
            } catch (IOException e8) {
                this.f9241c.b(7, e8);
                return null;
            }
        } finally {
            try {
                inputStream.close();
            } catch (IOException e9) {
                this.f9241c.b(7, e9);
            }
        }
    }

    private static boolean j() {
        int i6 = Build.VERSION.SDK_INT;
        if (i6 > 34) {
            return false;
        }
        if (i6 != 24 && i6 != 25) {
            switch (i6) {
            }
            return false;
        }
        return true;
    }

    private void k(final int i6, final Object obj) {
        this.f9240b.execute(new Runnable() { // from class: androidx.profileinstaller.b
            @Override // java.lang.Runnable
            public final void run() {
                this.f9236m.f9241c.b(i6, obj);
            }
        });
    }

    public boolean e() throws IOException {
        if (this.f9242d == null) {
            k(3, Integer.valueOf(Build.VERSION.SDK_INT));
            return false;
        }
        if (!this.f9243e.exists()) {
            try {
                this.f9243e.createNewFile();
            } catch (IOException unused) {
                k(4, null);
                return false;
            }
        } else if (!this.f9243e.canWrite()) {
            k(4, null);
            return false;
        }
        this.f9247i = true;
        return true;
    }

    public c h() {
        c cVarB;
        c();
        if (this.f9242d != null) {
            InputStream inputStreamF = f(this.f9239a);
            if (inputStreamF != null) {
                this.f9248j = i(inputStreamF);
            }
            d[] dVarArr = this.f9248j;
            if (dVarArr != null && j() && (cVarB = b(dVarArr, this.f9242d)) != null) {
                return cVarB;
            }
        }
        return this;
    }

    public c l() throws IOException {
        ByteArrayOutputStream byteArrayOutputStream;
        d[] dVarArr = this.f9248j;
        byte[] bArr = this.f9242d;
        if (dVarArr != null && bArr != null) {
            c();
            try {
                byteArrayOutputStream = new ByteArrayOutputStream();
                try {
                    m.E(byteArrayOutputStream, bArr);
                } catch (Throwable th) {
                    try {
                        byteArrayOutputStream.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            } catch (IOException e6) {
                this.f9241c.b(7, e6);
            } catch (IllegalStateException e7) {
                this.f9241c.b(8, e7);
            }
            if (!m.B(byteArrayOutputStream, bArr, dVarArr)) {
                this.f9241c.b(5, null);
                this.f9248j = null;
                byteArrayOutputStream.close();
                return this;
            }
            this.f9249k = byteArrayOutputStream.toByteArray();
            byteArrayOutputStream.close();
            this.f9248j = null;
        }
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean m() {
        byte[] bArr = this.f9249k;
        if (bArr == null) {
            return false;
        }
        c();
        try {
            try {
                ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(this.f9243e);
                    try {
                        e.l(byteArrayInputStream, fileOutputStream);
                        k(1, null);
                        fileOutputStream.close();
                        byteArrayInputStream.close();
                        return true;
                    } finally {
                    }
                } catch (Throwable th) {
                    try {
                        byteArrayInputStream.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            } finally {
                this.f9249k = null;
                this.f9248j = null;
            }
        } catch (FileNotFoundException e6) {
            k(6, e6);
            return false;
        } catch (IOException e7) {
            k(7, e7);
            return false;
        }
    }
}
