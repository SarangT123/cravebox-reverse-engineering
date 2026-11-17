package j1;

import android.graphics.Bitmap;
import com.facebook.imagepipeline.nativecode.NativeBlurFilter;
import k0.d;
import k0.i;
import q0.AbstractC1825k;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: j1.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C1595a extends com.facebook.imagepipeline.request.a {

    /* renamed from: a, reason: collision with root package name */
    private final int f15887a;

    /* renamed from: b, reason: collision with root package name */
    private final int f15888b;

    /* renamed from: c, reason: collision with root package name */
    private d f15889c;

    public C1595a(int i6, int i7) {
        AbstractC1825k.b(Boolean.valueOf(i6 > 0));
        AbstractC1825k.b(Boolean.valueOf(i7 > 0));
        this.f15887a = i6;
        this.f15888b = i7;
    }

    @Override // com.facebook.imagepipeline.request.a, com.facebook.imagepipeline.request.c
    public d getPostprocessorCacheKey() {
        if (this.f15889c == null) {
            this.f15889c = new i(String.format(null, "i%dr%d", Integer.valueOf(this.f15887a), Integer.valueOf(this.f15888b)));
        }
        return this.f15889c;
    }

    @Override // com.facebook.imagepipeline.request.a
    public void process(Bitmap bitmap) {
        NativeBlurFilter.a(bitmap, this.f15887a, this.f15888b);
    }
}
