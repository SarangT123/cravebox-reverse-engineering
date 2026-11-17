package androidx.lifecycle;

import java.io.Closeable;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class D {

    /* renamed from: a, reason: collision with root package name */
    private final Map f9098a = new HashMap();

    /* renamed from: b, reason: collision with root package name */
    private final Set f9099b = new LinkedHashSet();

    /* renamed from: c, reason: collision with root package name */
    private volatile boolean f9100c = false;

    private static void b(Object obj) throws IOException {
        if (obj instanceof Closeable) {
            try {
                ((Closeable) obj).close();
            } catch (IOException e6) {
                throw new RuntimeException(e6);
            }
        }
    }

    final void a() {
        this.f9100c = true;
        Map map = this.f9098a;
        if (map != null) {
            synchronized (map) {
                try {
                    Iterator it = this.f9098a.values().iterator();
                    while (it.hasNext()) {
                        b(it.next());
                    }
                } finally {
                }
            }
        }
        Set set = this.f9099b;
        if (set != null) {
            synchronized (set) {
                try {
                    Iterator it2 = this.f9099b.iterator();
                    while (it2.hasNext()) {
                        b((Closeable) it2.next());
                    }
                } finally {
                }
            }
        }
        d();
    }

    Object c(String str) {
        Object obj;
        Map map = this.f9098a;
        if (map == null) {
            return null;
        }
        synchronized (map) {
            obj = this.f9098a.get(str);
        }
        return obj;
    }

    Object e(String str, Object obj) throws IOException {
        Object obj2;
        synchronized (this.f9098a) {
            try {
                obj2 = this.f9098a.get(str);
                if (obj2 == null) {
                    this.f9098a.put(str, obj);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (obj2 != null) {
            obj = obj2;
        }
        if (this.f9100c) {
            b(obj);
        }
        return obj;
    }

    protected void d() {
    }
}
