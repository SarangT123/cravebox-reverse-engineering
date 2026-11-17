package y;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: y.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2069e extends H {

    /* renamed from: b, reason: collision with root package name */
    private final Object f17821b;

    /* renamed from: c, reason: collision with root package name */
    private final int f17822c;

    public C2069e(Object obj, int i6, int i7) {
        super(i7, null);
        this.f17821b = obj;
        this.f17822c = i6;
    }

    public final void b() {
        Object obj = this.f17821b;
        if ((obj != null ? obj.hashCode() : 0) != this.f17822c) {
            throw new IllegalStateException("Data in DataStore was mutated but DataStore is only compatible with Immutable types.");
        }
    }

    public final Object c() {
        return this.f17821b;
    }
}
