package W5;

import java.io.File;
import java.io.InputStream;
import java.io.OutputStream;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: W5.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0426b {

    /* renamed from: a, reason: collision with root package name */
    public static final C0426b f5274a = new C0426b();

    private C0426b() {
    }

    public final i a(C sink) {
        kotlin.jvm.internal.m.f(sink, "sink");
        return s.c(sink);
    }

    public final j b(E source) {
        kotlin.jvm.internal.m.f(source, "source");
        return s.d(source);
    }

    public final C c(File file) {
        kotlin.jvm.internal.m.f(file, "file");
        return t.g(file, false, 1, null);
    }

    public final C d(OutputStream outputStream) {
        kotlin.jvm.internal.m.f(outputStream, "outputStream");
        return s.g(outputStream);
    }

    public final E e(InputStream inputStream) {
        kotlin.jvm.internal.m.f(inputStream, "inputStream");
        return s.k(inputStream);
    }
}
