package j5;

import T4.D;
import java.util.NoSuchElementException;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: j5.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1616b extends D {

    /* renamed from: m, reason: collision with root package name */
    private final int f15983m;

    /* renamed from: n, reason: collision with root package name */
    private final int f15984n;

    /* renamed from: o, reason: collision with root package name */
    private boolean f15985o;

    /* renamed from: p, reason: collision with root package name */
    private int f15986p;

    public C1616b(int i6, int i7, int i8) {
        this.f15983m = i8;
        this.f15984n = i7;
        boolean z6 = false;
        if (i8 <= 0 ? i6 >= i7 : i6 <= i7) {
            z6 = true;
        }
        this.f15985o = z6;
        this.f15986p = z6 ? i6 : i7;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f15985o;
    }

    @Override // T4.D
    public int nextInt() {
        int i6 = this.f15986p;
        if (i6 != this.f15984n) {
            this.f15986p = this.f15983m + i6;
            return i6;
        }
        if (!this.f15985o) {
            throw new NoSuchElementException();
        }
        this.f15985o = false;
        return i6;
    }
}
