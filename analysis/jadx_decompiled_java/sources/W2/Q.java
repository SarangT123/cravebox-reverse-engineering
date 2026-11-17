package W2;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Iterator;
import java.util.List;
import java.util.zip.GZIPOutputStream;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
abstract class Q {
    private static void a(InputStream inputStream, File file) throws Throwable {
        if (inputStream == null) {
            return;
        }
        byte[] bArr = new byte[8192];
        GZIPOutputStream gZIPOutputStream = null;
        try {
            GZIPOutputStream gZIPOutputStream2 = new GZIPOutputStream(new FileOutputStream(file));
            while (true) {
                try {
                    int i6 = inputStream.read(bArr);
                    if (i6 <= 0) {
                        gZIPOutputStream2.finish();
                        AbstractC0409j.g(gZIPOutputStream2);
                        return;
                    }
                    gZIPOutputStream2.write(bArr, 0, i6);
                } catch (Throwable th) {
                    th = th;
                    gZIPOutputStream = gZIPOutputStream2;
                    AbstractC0409j.g(gZIPOutputStream);
                    throw th;
                }
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    static void b(File file, List list) throws IOException {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            P p6 = (P) it.next();
            InputStream inputStreamB = null;
            try {
                inputStreamB = p6.b();
                if (inputStreamB != null) {
                    a(inputStreamB, new File(file, p6.a()));
                }
            } catch (IOException unused) {
            } catch (Throwable th) {
                AbstractC0409j.g(null);
                throw th;
            }
            AbstractC0409j.g(inputStreamB);
        }
    }
}
