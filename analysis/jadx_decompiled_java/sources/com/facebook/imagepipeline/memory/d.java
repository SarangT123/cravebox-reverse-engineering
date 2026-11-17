package com.facebook.imagepipeline.memory;

import android.util.SparseIntArray;
import com.facebook.imagepipeline.memory.BasePool;
import h1.C1502F;
import h1.InterfaceC1503G;
import h1.w;
import q0.AbstractC1825k;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class d extends BasePool {

    /* renamed from: k, reason: collision with root package name */
    private final int[] f10274k;

    d(t0.d dVar, C1502F c1502f, InterfaceC1503G interfaceC1503G) {
        super(dVar, c1502f, interfaceC1503G);
        SparseIntArray sparseIntArray = (SparseIntArray) AbstractC1825k.g(c1502f.f15464c);
        this.f10274k = new int[sparseIntArray.size()];
        int i6 = 0;
        while (true) {
            int[] iArr = this.f10274k;
            if (i6 >= iArr.length) {
                q();
                return;
            } else {
                iArr[i6] = sparseIntArray.keyAt(i6);
                i6++;
            }
        }
    }

    int A() {
        return this.f10274k[0];
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.facebook.imagepipeline.memory.BasePool
    /* renamed from: B, reason: merged with bridge method [inline-methods] */
    public boolean s(w wVar) {
        AbstractC1825k.g(wVar);
        return !wVar.isClosed();
    }

    @Override // com.facebook.imagepipeline.memory.BasePool
    protected int l(int i6) {
        if (i6 <= 0) {
            throw new BasePool.InvalidSizeException(Integer.valueOf(i6));
        }
        for (int i7 : this.f10274k) {
            if (i7 >= i6) {
                return i7;
            }
        }
        return i6;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.facebook.imagepipeline.memory.BasePool
    /* renamed from: y, reason: merged with bridge method [inline-methods] */
    public void i(w wVar) {
        AbstractC1825k.g(wVar);
        wVar.close();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.facebook.imagepipeline.memory.BasePool
    /* renamed from: z, reason: merged with bridge method [inline-methods] */
    public int m(w wVar) {
        AbstractC1825k.g(wVar);
        return wVar.f();
    }

    @Override // com.facebook.imagepipeline.memory.BasePool
    protected int n(int i6) {
        return i6;
    }
}
