package W2;

import Z2.F;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.zip.GZIPOutputStream;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
class K implements P {

    /* renamed from: a, reason: collision with root package name */
    private final File f5122a;

    /* renamed from: b, reason: collision with root package name */
    private final String f5123b;

    /* renamed from: c, reason: collision with root package name */
    private final String f5124c;

    K(String str, String str2, File file) {
        this.f5123b = str;
        this.f5124c = str2;
        this.f5122a = file;
    }

    private byte[] d() throws IOException {
        byte[] bArr = new byte[8192];
        try {
            InputStream inputStreamB = b();
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                try {
                    GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
                    if (inputStreamB == null) {
                        gZIPOutputStream.close();
                        byteArrayOutputStream.close();
                        if (inputStreamB != null) {
                            inputStreamB.close();
                        }
                        return null;
                    }
                    while (true) {
                        try {
                            int i6 = inputStreamB.read(bArr);
                            if (i6 <= 0) {
                                gZIPOutputStream.finish();
                                byte[] byteArray = byteArrayOutputStream.toByteArray();
                                gZIPOutputStream.close();
                                byteArrayOutputStream.close();
                                inputStreamB.close();
                                return byteArray;
                            }
                            gZIPOutputStream.write(bArr, 0, i6);
                        } finally {
                        }
                    }
                } finally {
                }
            } finally {
            }
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // W2.P
    public String a() {
        return this.f5124c;
    }

    @Override // W2.P
    public InputStream b() {
        if (this.f5122a.exists() && this.f5122a.isFile()) {
            try {
                return new FileInputStream(this.f5122a);
            } catch (FileNotFoundException unused) {
            }
        }
        return null;
    }

    @Override // W2.P
    public F.d.b c() throws IOException {
        byte[] bArrD = d();
        if (bArrD != null) {
            return F.d.b.a().b(bArrD).c(this.f5123b).a();
        }
        return null;
    }
}
