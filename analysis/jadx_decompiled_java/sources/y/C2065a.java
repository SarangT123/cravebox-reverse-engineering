package y;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: y.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
final class C2065a {

    /* renamed from: a, reason: collision with root package name */
    public static final C2065a f17819a = new C2065a();

    private C2065a() {
    }

    public final boolean a(File srcFile, File dstFile) throws IOException {
        kotlin.jvm.internal.m.f(srcFile, "srcFile");
        kotlin.jvm.internal.m.f(dstFile, "dstFile");
        try {
            Files.move(srcFile.toPath(), dstFile.toPath(), StandardCopyOption.REPLACE_EXISTING);
            return true;
        } catch (IOException unused) {
            return false;
        }
    }
}
