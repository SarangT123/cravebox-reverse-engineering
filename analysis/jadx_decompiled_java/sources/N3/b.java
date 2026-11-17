package N3;

import java.util.Collections;
import java.util.Set;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class b {

    /* renamed from: a, reason: collision with root package name */
    private final Set f3431a;

    /* renamed from: b, reason: collision with root package name */
    private final P3.a f3432b = new P3.a();

    public b(Set set) {
        if (set == null) {
            throw new IllegalArgumentException("The supported JWS algorithm set must not be null");
        }
        this.f3431a = Collections.unmodifiableSet(set);
    }

    public P3.a b() {
        return this.f3432b;
    }
}
