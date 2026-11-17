package Y;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    private final List f5484a;

    private f(int i6) {
        this.f5484a = new ArrayList(i6);
    }

    public static f c(int i6) {
        return new f(i6);
    }

    public f a(Object obj) {
        this.f5484a.add(e.c(obj, "Set contributions cannot be null"));
        return this;
    }

    public Set b() {
        return this.f5484a.isEmpty() ? Collections.EMPTY_SET : this.f5484a.size() == 1 ? Collections.singleton(this.f5484a.get(0)) : Collections.unmodifiableSet(new HashSet(this.f5484a));
    }
}
