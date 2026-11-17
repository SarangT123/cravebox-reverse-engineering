package q0;

import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.util.logging.Level;
import java.util.logging.Logger;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: q0.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1816b {

    /* renamed from: a, reason: collision with root package name */
    static final Logger f16974a = Logger.getLogger(AbstractC1816b.class.getName());

    public static void a(Closeable closeable, boolean z6) throws IOException {
        if (closeable == null) {
            return;
        }
        try {
            closeable.close();
        } catch (IOException e6) {
            if (!z6) {
                throw e6;
            }
            f16974a.log(Level.WARNING, "IOException thrown while closing Closeable.", (Throwable) e6);
        }
    }

    public static void b(InputStream inputStream) {
        try {
            a(inputStream, true);
        } catch (IOException e6) {
            throw new AssertionError(e6);
        }
    }
}
