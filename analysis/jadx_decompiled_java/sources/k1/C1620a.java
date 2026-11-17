package k1;

import android.os.Trace;
import k1.b;
import kotlin.jvm.internal.m;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: k1.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1620a implements b.c {
    @Override // k1.b.c
    public void a(String name) {
        m.f(name, "name");
        if (isTracing()) {
            Trace.beginSection(name);
        }
    }

    @Override // k1.b.c
    public void b() {
        if (isTracing()) {
            Trace.endSection();
        }
    }

    @Override // k1.b.c
    public boolean isTracing() {
        return false;
    }
}
