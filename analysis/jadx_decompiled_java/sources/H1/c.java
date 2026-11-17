package H1;

import android.content.Context;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
final class c extends h {

    /* renamed from: a, reason: collision with root package name */
    private final Context f1829a;

    /* renamed from: b, reason: collision with root package name */
    private final Q1.a f1830b;

    /* renamed from: c, reason: collision with root package name */
    private final Q1.a f1831c;

    /* renamed from: d, reason: collision with root package name */
    private final String f1832d;

    c(Context context, Q1.a aVar, Q1.a aVar2, String str) {
        if (context == null) {
            throw new NullPointerException("Null applicationContext");
        }
        this.f1829a = context;
        if (aVar == null) {
            throw new NullPointerException("Null wallClock");
        }
        this.f1830b = aVar;
        if (aVar2 == null) {
            throw new NullPointerException("Null monotonicClock");
        }
        this.f1831c = aVar2;
        if (str == null) {
            throw new NullPointerException("Null backendName");
        }
        this.f1832d = str;
    }

    @Override // H1.h
    public Context b() {
        return this.f1829a;
    }

    @Override // H1.h
    public String c() {
        return this.f1832d;
    }

    @Override // H1.h
    public Q1.a d() {
        return this.f1831c;
    }

    @Override // H1.h
    public Q1.a e() {
        return this.f1830b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof h) {
            h hVar = (h) obj;
            if (this.f1829a.equals(hVar.b()) && this.f1830b.equals(hVar.e()) && this.f1831c.equals(hVar.d()) && this.f1832d.equals(hVar.c())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((((this.f1829a.hashCode() ^ 1000003) * 1000003) ^ this.f1830b.hashCode()) * 1000003) ^ this.f1831c.hashCode()) * 1000003) ^ this.f1832d.hashCode();
    }

    public String toString() {
        return "CreationContext{applicationContext=" + this.f1829a + ", wallClock=" + this.f1830b + ", monotonicClock=" + this.f1831c + ", backendName=" + this.f1832d + "}";
    }
}
