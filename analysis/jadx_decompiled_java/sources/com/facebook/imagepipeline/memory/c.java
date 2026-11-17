package com.facebook.imagepipeline.memory;

import android.util.SparseIntArray;
import com.facebook.imagepipeline.memory.BasePool;
import h1.C1502F;
import h1.InterfaceC1503G;
import kotlin.jvm.internal.m;
import t0.InterfaceC1925a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class c extends BasePool implements InterfaceC1925a {

    /* renamed from: k, reason: collision with root package name */
    private final int[] f10273k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(t0.d memoryTrimmableRegistry, C1502F poolParams, InterfaceC1503G poolStatsTracker) {
        super(memoryTrimmableRegistry, poolParams, poolStatsTracker);
        m.f(memoryTrimmableRegistry, "memoryTrimmableRegistry");
        m.f(poolParams, "poolParams");
        m.f(poolStatsTracker, "poolStatsTracker");
        SparseIntArray sparseIntArray = poolParams.f15464c;
        if (sparseIntArray != null) {
            this.f10273k = new int[sparseIntArray.size()];
            int size = sparseIntArray.size();
            for (int i6 = 0; i6 < size; i6++) {
                this.f10273k[i6] = sparseIntArray.keyAt(i6);
            }
        } else {
            this.f10273k = new int[0];
        }
        q();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.facebook.imagepipeline.memory.BasePool
    /* renamed from: A, reason: merged with bridge method [inline-methods] */
    public int m(byte[] value) {
        m.f(value, "value");
        return value.length;
    }

    @Override // com.facebook.imagepipeline.memory.BasePool
    protected int l(int i6) {
        if (i6 <= 0) {
            throw new BasePool.InvalidSizeException(Integer.valueOf(i6));
        }
        for (int i7 : this.f10273k) {
            if (i7 >= i6) {
                return i7;
            }
        }
        return i6;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.facebook.imagepipeline.memory.BasePool
    /* renamed from: y, reason: merged with bridge method [inline-methods] */
    public byte[] e(int i6) {
        return new byte[i6];
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.facebook.imagepipeline.memory.BasePool
    /* renamed from: z, reason: merged with bridge method [inline-methods] */
    public void i(byte[] value) {
        m.f(value, "value");
    }

    @Override // com.facebook.imagepipeline.memory.BasePool
    protected int n(int i6) {
        return i6;
    }
}
