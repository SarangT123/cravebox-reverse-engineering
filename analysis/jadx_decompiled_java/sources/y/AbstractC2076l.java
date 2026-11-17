package y;

import android.os.Build;
import java.io.File;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: y.l, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC2076l {
    public static final boolean a(File file, File toFile) {
        kotlin.jvm.internal.m.f(file, "<this>");
        kotlin.jvm.internal.m.f(toFile, "toFile");
        return Build.VERSION.SDK_INT >= 26 ? C2065a.f17819a.a(file, toFile) : file.renameTo(toFile);
    }
}
