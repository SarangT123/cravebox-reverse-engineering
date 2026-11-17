package G1;

import O1.InterfaceC0354d;
import android.content.Context;
import java.io.Closeable;
import java.io.IOException;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
abstract class v implements Closeable {

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    interface a {
        a a(Context context);

        v build();
    }

    v() {
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        f().close();
    }

    abstract InterfaceC0354d f();

    abstract u h();
}
