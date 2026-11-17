package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.Map;
import java.util.Objects;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
final class K5 implements Iterator {

    /* renamed from: m, reason: collision with root package name */
    private int f11536m;

    /* renamed from: n, reason: collision with root package name */
    private boolean f11537n;

    /* renamed from: o, reason: collision with root package name */
    private Iterator f11538o;

    /* renamed from: p, reason: collision with root package name */
    final /* synthetic */ M5 f11539p;

    /* synthetic */ K5(M5 m52, byte[] bArr) {
        Objects.requireNonNull(m52);
        this.f11539p = m52;
        this.f11536m = -1;
    }

    private final Iterator c() {
        if (this.f11538o == null) {
            this.f11538o = this.f11539p.k().entrySet().iterator();
        }
        return this.f11538o;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i6 = this.f11536m + 1;
        M5 m52 = this.f11539p;
        if (i6 >= m52.j()) {
            return !m52.k().isEmpty() && c().hasNext();
        }
        return true;
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        this.f11537n = true;
        int i6 = this.f11536m + 1;
        this.f11536m = i6;
        M5 m52 = this.f11539p;
        return i6 < m52.j() ? (J5) m52.i()[i6] : (Map.Entry) c().next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.f11537n) {
            throw new IllegalStateException("remove() was called before next()");
        }
        this.f11537n = false;
        M5 m52 = this.f11539p;
        m52.h();
        int i6 = this.f11536m;
        if (i6 >= m52.j()) {
            c().remove();
        } else {
            this.f11536m = i6 - 1;
            m52.g(i6);
        }
    }
}
