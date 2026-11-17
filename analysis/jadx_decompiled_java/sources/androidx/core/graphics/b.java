package androidx.core.graphics;

import android.graphics.Insets;
import android.graphics.Rect;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class b {

    /* renamed from: e, reason: collision with root package name */
    public static final b f7998e = new b(0, 0, 0, 0);

    /* renamed from: a, reason: collision with root package name */
    public final int f7999a;

    /* renamed from: b, reason: collision with root package name */
    public final int f8000b;

    /* renamed from: c, reason: collision with root package name */
    public final int f8001c;

    /* renamed from: d, reason: collision with root package name */
    public final int f8002d;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static class a {
        static Insets a(int i6, int i7, int i8, int i9) {
            return Insets.of(i6, i7, i8, i9);
        }
    }

    private b(int i6, int i7, int i8, int i9) {
        this.f7999a = i6;
        this.f8000b = i7;
        this.f8001c = i8;
        this.f8002d = i9;
    }

    public static b a(b bVar, b bVar2) {
        return b(Math.max(bVar.f7999a, bVar2.f7999a), Math.max(bVar.f8000b, bVar2.f8000b), Math.max(bVar.f8001c, bVar2.f8001c), Math.max(bVar.f8002d, bVar2.f8002d));
    }

    public static b b(int i6, int i7, int i8, int i9) {
        return (i6 == 0 && i7 == 0 && i8 == 0 && i9 == 0) ? f7998e : new b(i6, i7, i8, i9);
    }

    public static b c(Rect rect) {
        return b(rect.left, rect.top, rect.right, rect.bottom);
    }

    public static b d(Insets insets) {
        return b(insets.left, insets.top, insets.right, insets.bottom);
    }

    public Insets e() {
        return a.a(this.f7999a, this.f8000b, this.f8001c, this.f8002d);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || b.class != obj.getClass()) {
            return false;
        }
        b bVar = (b) obj;
        return this.f8002d == bVar.f8002d && this.f7999a == bVar.f7999a && this.f8001c == bVar.f8001c && this.f8000b == bVar.f8000b;
    }

    public int hashCode() {
        return (((((this.f7999a * 31) + this.f8000b) * 31) + this.f8001c) * 31) + this.f8002d;
    }

    public String toString() {
        return "Insets{left=" + this.f7999a + ", top=" + this.f8000b + ", right=" + this.f8001c + ", bottom=" + this.f8002d + '}';
    }
}
