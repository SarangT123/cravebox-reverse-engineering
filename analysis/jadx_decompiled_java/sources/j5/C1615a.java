package j5;

import T4.D;
import h5.InterfaceC1569a;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: j5.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C1615a implements Iterable, InterfaceC1569a {

    /* renamed from: p, reason: collision with root package name */
    public static final C0237a f15979p = new C0237a(null);

    /* renamed from: m, reason: collision with root package name */
    private final int f15980m;

    /* renamed from: n, reason: collision with root package name */
    private final int f15981n;

    /* renamed from: o, reason: collision with root package name */
    private final int f15982o;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: j5.a$a, reason: collision with other inner class name */
    public static final class C0237a {
        public /* synthetic */ C0237a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final C1615a a(int i6, int i7, int i8) {
            return new C1615a(i6, i7, i8);
        }

        private C0237a() {
        }
    }

    public C1615a(int i6, int i7, int i8) {
        if (i8 == 0) {
            throw new IllegalArgumentException("Step must be non-zero.");
        }
        if (i8 == Integer.MIN_VALUE) {
            throw new IllegalArgumentException("Step must be greater than Int.MIN_VALUE to avoid overflow on negation.");
        }
        this.f15980m = i6;
        this.f15981n = a5.c.b(i6, i7, i8);
        this.f15982o = i8;
    }

    public final int c() {
        return this.f15980m;
    }

    public final int d() {
        return this.f15981n;
    }

    public final int e() {
        return this.f15982o;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C1615a)) {
            return false;
        }
        if (isEmpty() && ((C1615a) obj).isEmpty()) {
            return true;
        }
        C1615a c1615a = (C1615a) obj;
        return this.f15980m == c1615a.f15980m && this.f15981n == c1615a.f15981n && this.f15982o == c1615a.f15982o;
    }

    @Override // java.lang.Iterable
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public D iterator() {
        return new C1616b(this.f15980m, this.f15981n, this.f15982o);
    }

    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (((this.f15980m * 31) + this.f15981n) * 31) + this.f15982o;
    }

    public boolean isEmpty() {
        return this.f15982o > 0 ? this.f15980m > this.f15981n : this.f15980m < this.f15981n;
    }

    public String toString() {
        StringBuilder sb;
        int i6;
        if (this.f15982o > 0) {
            sb = new StringBuilder();
            sb.append(this.f15980m);
            sb.append("..");
            sb.append(this.f15981n);
            sb.append(" step ");
            i6 = this.f15982o;
        } else {
            sb = new StringBuilder();
            sb.append(this.f15980m);
            sb.append(" downTo ");
            sb.append(this.f15981n);
            sb.append(" step ");
            i6 = -this.f15982o;
        }
        sb.append(i6);
        return sb.toString();
    }
}
