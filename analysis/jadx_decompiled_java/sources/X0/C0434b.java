package X0;

import android.net.Uri;
import com.facebook.common.time.RealtimeSinceBootClock;
import m5.AbstractC1715h;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: X0.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0434b implements k0.d {

    /* renamed from: a, reason: collision with root package name */
    private final String f5350a;

    /* renamed from: b, reason: collision with root package name */
    private final Y0.g f5351b;

    /* renamed from: c, reason: collision with root package name */
    private final Y0.h f5352c;

    /* renamed from: d, reason: collision with root package name */
    private final Y0.d f5353d;

    /* renamed from: e, reason: collision with root package name */
    private final k0.d f5354e;

    /* renamed from: f, reason: collision with root package name */
    private final String f5355f;

    /* renamed from: g, reason: collision with root package name */
    private Object f5356g;

    /* renamed from: h, reason: collision with root package name */
    private final int f5357h;

    /* renamed from: i, reason: collision with root package name */
    private final long f5358i;

    public C0434b(String sourceString, Y0.g gVar, Y0.h rotationOptions, Y0.d imageDecodeOptions, k0.d dVar, String str) {
        kotlin.jvm.internal.m.f(sourceString, "sourceString");
        kotlin.jvm.internal.m.f(rotationOptions, "rotationOptions");
        kotlin.jvm.internal.m.f(imageDecodeOptions, "imageDecodeOptions");
        this.f5350a = sourceString;
        this.f5351b = gVar;
        this.f5352c = rotationOptions;
        this.f5353d = imageDecodeOptions;
        this.f5354e = dVar;
        this.f5355f = str;
        this.f5357h = (((((((((sourceString.hashCode() * 31) + (gVar != null ? gVar.hashCode() : 0)) * 31) + rotationOptions.hashCode()) * 31) + imageDecodeOptions.hashCode()) * 31) + (dVar != null ? dVar.hashCode() : 0)) * 31) + (str != null ? str.hashCode() : 0);
        this.f5358i = RealtimeSinceBootClock.get().now();
    }

    @Override // k0.d
    public boolean a(Uri uri) {
        kotlin.jvm.internal.m.f(uri, "uri");
        String strC = c();
        String string = uri.toString();
        kotlin.jvm.internal.m.e(string, "toString(...)");
        return AbstractC1715h.N(strC, string, false, 2, null);
    }

    @Override // k0.d
    public boolean b() {
        return false;
    }

    @Override // k0.d
    public String c() {
        return this.f5350a;
    }

    public final void d(Object obj) {
        this.f5356g = obj;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!kotlin.jvm.internal.m.b(C0434b.class, obj != null ? obj.getClass() : null)) {
            return false;
        }
        kotlin.jvm.internal.m.d(obj, "null cannot be cast to non-null type com.facebook.imagepipeline.cache.BitmapMemoryCacheKey");
        C0434b c0434b = (C0434b) obj;
        return kotlin.jvm.internal.m.b(this.f5350a, c0434b.f5350a) && kotlin.jvm.internal.m.b(this.f5351b, c0434b.f5351b) && kotlin.jvm.internal.m.b(this.f5352c, c0434b.f5352c) && kotlin.jvm.internal.m.b(this.f5353d, c0434b.f5353d) && kotlin.jvm.internal.m.b(this.f5354e, c0434b.f5354e) && kotlin.jvm.internal.m.b(this.f5355f, c0434b.f5355f);
    }

    public int hashCode() {
        return this.f5357h;
    }

    public String toString() {
        return "BitmapMemoryCacheKey(sourceString=" + this.f5350a + ", resizeOptions=" + this.f5351b + ", rotationOptions=" + this.f5352c + ", imageDecodeOptions=" + this.f5353d + ", postprocessorCacheKey=" + this.f5354e + ", postprocessorName=" + this.f5355f + ")";
    }
}
