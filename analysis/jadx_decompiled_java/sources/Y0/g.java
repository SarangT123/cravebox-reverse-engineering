package Y0;

import java.util.Arrays;
import kotlin.jvm.internal.D;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.m;
import y0.AbstractC2080a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class g {

    /* renamed from: e, reason: collision with root package name */
    public static final a f5520e = new a(null);

    /* renamed from: a, reason: collision with root package name */
    public final int f5521a;

    /* renamed from: b, reason: collision with root package name */
    public final int f5522b;

    /* renamed from: c, reason: collision with root package name */
    public final float f5523c;

    /* renamed from: d, reason: collision with root package name */
    public final float f5524d;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public g(int i6, int i7, float f6, float f7) {
        this.f5521a = i6;
        this.f5522b = i7;
        this.f5523c = f6;
        this.f5524d = f7;
        if (i6 <= 0) {
            throw new IllegalStateException("Check failed.");
        }
        if (i7 <= 0) {
            throw new IllegalStateException("Check failed.");
        }
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return this.f5521a == gVar.f5521a && this.f5522b == gVar.f5522b;
    }

    public int hashCode() {
        return AbstractC2080a.a(this.f5521a, this.f5522b);
    }

    public String toString() {
        D d6 = D.f16155a;
        String str = String.format(null, "%dx%d", Arrays.copyOf(new Object[]{Integer.valueOf(this.f5521a), Integer.valueOf(this.f5522b)}, 2));
        m.e(str, "format(...)");
        return str;
    }

    public /* synthetic */ g(int i6, int i7, float f6, float f7, int i8, DefaultConstructorMarker defaultConstructorMarker) {
        this(i6, i7, (i8 & 4) != 0 ? 2048.0f : f6, (i8 & 8) != 0 ? 0.6666667f : f7);
    }
}
