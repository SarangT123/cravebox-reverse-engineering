package h1;

import android.util.SparseIntArray;
import com.facebook.react.uimanager.ViewDefaults;
import q0.AbstractC1825k;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: h1.F, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C1502F {

    /* renamed from: a, reason: collision with root package name */
    public final int f15462a;

    /* renamed from: b, reason: collision with root package name */
    public final int f15463b;

    /* renamed from: c, reason: collision with root package name */
    public final SparseIntArray f15464c;

    /* renamed from: d, reason: collision with root package name */
    public final int f15465d;

    /* renamed from: e, reason: collision with root package name */
    public final int f15466e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f15467f;

    /* renamed from: g, reason: collision with root package name */
    public final int f15468g;

    public C1502F(int i6, int i7, SparseIntArray sparseIntArray) {
        this(i6, i7, sparseIntArray, 0, ViewDefaults.NUMBER_OF_LINES, -1);
    }

    public C1502F(int i6, int i7, SparseIntArray sparseIntArray, int i8, int i9, int i10) {
        AbstractC1825k.i(i6 >= 0 && i7 >= i6);
        this.f15463b = i6;
        this.f15462a = i7;
        this.f15464c = sparseIntArray;
        this.f15465d = i8;
        this.f15466e = i9;
        this.f15468g = i10;
    }
}
