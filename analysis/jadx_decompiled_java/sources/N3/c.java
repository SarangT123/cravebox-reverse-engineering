package N3;

import java.util.Collections;
import java.util.Set;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class c {

    /* renamed from: a, reason: collision with root package name */
    private Set f3433a = Collections.EMPTY_SET;

    public Set a() {
        return Collections.unmodifiableSet(this.f3433a);
    }

    public Set b() {
        return Collections.singleton("b64");
    }

    public boolean c(L3.c cVar) {
        if (cVar.b() == null) {
            return true;
        }
        for (String str : cVar.b()) {
            if (!b().contains(str) && !a().contains(str)) {
                return false;
            }
        }
        return true;
    }

    public void d(Set set) {
        if (set == null) {
            this.f3433a = Collections.EMPTY_SET;
        } else {
            this.f3433a = set;
        }
    }
}
