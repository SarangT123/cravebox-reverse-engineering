package androidx.lifecycle;

import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class G {

    /* renamed from: a, reason: collision with root package name */
    private final Map f9118a = new LinkedHashMap();

    public final void a() {
        Iterator it = this.f9118a.values().iterator();
        while (it.hasNext()) {
            ((D) it.next()).a();
        }
        this.f9118a.clear();
    }

    public final D b(String key) {
        kotlin.jvm.internal.m.f(key, "key");
        return (D) this.f9118a.get(key);
    }

    public final Set c() {
        return new HashSet(this.f9118a.keySet());
    }

    public final void d(String key, D viewModel) {
        kotlin.jvm.internal.m.f(key, "key");
        kotlin.jvm.internal.m.f(viewModel, "viewModel");
        D d6 = (D) this.f9118a.put(key, viewModel);
        if (d6 != null) {
            d6.d();
        }
    }
}
