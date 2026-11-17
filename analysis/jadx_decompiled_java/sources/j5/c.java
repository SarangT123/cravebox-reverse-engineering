package j5;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class c extends C1615a {

    /* renamed from: q, reason: collision with root package name */
    public static final a f15987q = new a(null);

    /* renamed from: r, reason: collision with root package name */
    private static final c f15988r = new c(1, 0);

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final c a() {
            return c.f15988r;
        }

        private a() {
        }
    }

    public c(int i6, int i7) {
        super(i6, i7, 1);
    }

    @Override // j5.C1615a
    public boolean equals(Object obj) {
        if (!(obj instanceof c)) {
            return false;
        }
        if (isEmpty() && ((c) obj).isEmpty()) {
            return true;
        }
        c cVar = (c) obj;
        return c() == cVar.c() && d() == cVar.d();
    }

    @Override // j5.C1615a
    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (c() * 31) + d();
    }

    @Override // j5.C1615a
    public boolean isEmpty() {
        return c() > d();
    }

    public Integer l() {
        return Integer.valueOf(d());
    }

    public Integer m() {
        return Integer.valueOf(c());
    }

    @Override // j5.C1615a
    public String toString() {
        return c() + ".." + d();
    }
}
