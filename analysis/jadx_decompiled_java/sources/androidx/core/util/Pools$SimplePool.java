package androidx.core.util;

import kotlin.jvm.internal.m;
import r.d;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class Pools$SimplePool implements d {

    /* renamed from: a, reason: collision with root package name */
    private final Object[] f8066a;

    /* renamed from: b, reason: collision with root package name */
    private int f8067b;

    public Pools$SimplePool(int i6) {
        if (i6 <= 0) {
            throw new IllegalArgumentException("The max pool size must be > 0");
        }
        this.f8066a = new Object[i6];
    }

    private final boolean a(Object obj) {
        int i6 = this.f8067b;
        for (int i7 = 0; i7 < i6; i7++) {
            if (this.f8066a[i7] == obj) {
                return true;
            }
        }
        return false;
    }

    @Override // r.d
    public Object acquire() {
        int i6 = this.f8067b;
        if (i6 <= 0) {
            return null;
        }
        int i7 = i6 - 1;
        Object obj = this.f8066a[i7];
        m.d(obj, "null cannot be cast to non-null type T of androidx.core.util.Pools.SimplePool");
        this.f8066a[i7] = null;
        this.f8067b--;
        return obj;
    }

    @Override // r.d
    public boolean release(Object instance) {
        m.f(instance, "instance");
        if (a(instance)) {
            throw new IllegalStateException("Already in the pool!");
        }
        int i6 = this.f8067b;
        Object[] objArr = this.f8066a;
        if (i6 >= objArr.length) {
            return false;
        }
        objArr[i6] = instance;
        this.f8067b = i6 + 1;
        return true;
    }
}
