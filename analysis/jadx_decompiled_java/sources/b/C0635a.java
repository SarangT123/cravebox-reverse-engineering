package b;

import android.content.Context;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.jvm.internal.m;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: b.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0635a {

    /* renamed from: a, reason: collision with root package name */
    private final Set f9378a = new CopyOnWriteArraySet();

    /* renamed from: b, reason: collision with root package name */
    private volatile Context f9379b;

    public final void a(InterfaceC0636b listener) {
        m.f(listener, "listener");
        Context context = this.f9379b;
        if (context != null) {
            listener.a(context);
        }
        this.f9378a.add(listener);
    }

    public final void b() {
        this.f9379b = null;
    }

    public final void c(Context context) {
        m.f(context, "context");
        this.f9379b = context;
        Iterator it = this.f9378a.iterator();
        while (it.hasNext()) {
            ((InterfaceC0636b) it.next()).a(context);
        }
    }

    public final Context d() {
        return this.f9379b;
    }

    public final void e(InterfaceC0636b listener) {
        m.f(listener, "listener");
        this.f9378a.remove(listener);
    }
}
