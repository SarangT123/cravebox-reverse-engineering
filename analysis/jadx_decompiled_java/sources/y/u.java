package y;

import java.io.File;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class u {
    public static final s a(File file) {
        kotlin.jvm.internal.m.f(file, "file");
        String absolutePath = file.getCanonicalFile().getAbsolutePath();
        kotlin.jvm.internal.m.e(absolutePath, "file.canonicalFile.absolutePath");
        return t.a(absolutePath);
    }
}
