package N3;

import L3.g;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.Set;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class e extends b {

    /* renamed from: c, reason: collision with root package name */
    public static final Set f3434c;

    static {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        linkedHashSet.add(g.f3069s);
        linkedHashSet.add(g.f3070t);
        linkedHashSet.add(g.f3071u);
        linkedHashSet.add(g.f3076z);
        linkedHashSet.add(g.f3063A);
        linkedHashSet.add(g.f3064B);
        f3434c = Collections.unmodifiableSet(linkedHashSet);
    }

    protected e() {
        super(f3434c);
    }
}
