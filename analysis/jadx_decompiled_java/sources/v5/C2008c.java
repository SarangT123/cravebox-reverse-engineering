package v5;

import o5.H;
import t5.AbstractC1946k;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: v5.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2008c extends AbstractC2011f {

    /* renamed from: u, reason: collision with root package name */
    public static final C2008c f17614u = new C2008c();

    private C2008c() {
        super(j.f17626c, j.f17627d, j.f17628e, j.f17624a);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        throw new UnsupportedOperationException("Dispatchers.Default cannot be closed");
    }

    @Override // o5.H
    public String toString() {
        return "Dispatchers.Default";
    }

    @Override // o5.H
    public H y0(int i6, String str) {
        AbstractC1946k.a(i6);
        return i6 >= j.f17626c ? AbstractC1946k.b(this, str) : super.y0(i6, str);
    }
}
