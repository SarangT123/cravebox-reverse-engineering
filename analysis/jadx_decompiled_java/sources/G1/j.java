package G1;

import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
abstract class j {
    static Executor a() {
        return new n(Executors.newSingleThreadExecutor());
    }
}
