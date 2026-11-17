package Y0;

import android.graphics.Bitmap;
import android.graphics.ColorSpace;
import c1.InterfaceC0704b;
import q0.AbstractC1823i;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class d {

    /* renamed from: m, reason: collision with root package name */
    private static final d f5489m = b().a();

    /* renamed from: a, reason: collision with root package name */
    public final int f5490a;

    /* renamed from: b, reason: collision with root package name */
    public final int f5491b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f5492c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f5493d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f5494e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f5495f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f5496g;

    /* renamed from: h, reason: collision with root package name */
    public final Bitmap.Config f5497h;

    /* renamed from: i, reason: collision with root package name */
    public final Bitmap.Config f5498i;

    /* renamed from: j, reason: collision with root package name */
    public final InterfaceC0704b f5499j;

    /* renamed from: k, reason: collision with root package name */
    public final ColorSpace f5500k;

    /* renamed from: l, reason: collision with root package name */
    private final boolean f5501l;

    public d(e eVar) {
        this.f5490a = eVar.l();
        this.f5491b = eVar.k();
        this.f5492c = eVar.h();
        this.f5493d = eVar.n();
        this.f5494e = eVar.m();
        this.f5495f = eVar.g();
        this.f5496g = eVar.j();
        this.f5497h = eVar.c();
        this.f5498i = eVar.b();
        this.f5499j = eVar.f();
        eVar.d();
        this.f5500k = eVar.e();
        this.f5501l = eVar.i();
    }

    public static d a() {
        return f5489m;
    }

    public static e b() {
        return new e();
    }

    protected AbstractC1823i.a c() {
        return AbstractC1823i.b(this).a("minDecodeIntervalMs", this.f5490a).a("maxDimensionPx", this.f5491b).c("decodePreviewFrame", this.f5492c).c("useLastFrameForPreview", this.f5493d).c("useEncodedImageForPreview", this.f5494e).c("decodeAllFrames", this.f5495f).c("forceStaticImage", this.f5496g).b("bitmapConfigName", this.f5497h.name()).b("animatedBitmapConfigName", this.f5498i.name()).b("customImageDecoder", this.f5499j).b("bitmapTransformation", null).b("colorSpace", this.f5500k);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        d dVar = (d) obj;
        if (this.f5490a != dVar.f5490a || this.f5491b != dVar.f5491b || this.f5492c != dVar.f5492c || this.f5493d != dVar.f5493d || this.f5494e != dVar.f5494e || this.f5495f != dVar.f5495f || this.f5496g != dVar.f5496g) {
            return false;
        }
        boolean z6 = this.f5501l;
        if (z6 || this.f5497h == dVar.f5497h) {
            return (z6 || this.f5498i == dVar.f5498i) && this.f5499j == dVar.f5499j && this.f5500k == dVar.f5500k;
        }
        return false;
    }

    public int hashCode() {
        int iOrdinal = (((((((((((this.f5490a * 31) + this.f5491b) * 31) + (this.f5492c ? 1 : 0)) * 31) + (this.f5493d ? 1 : 0)) * 31) + (this.f5494e ? 1 : 0)) * 31) + (this.f5495f ? 1 : 0)) * 31) + (this.f5496g ? 1 : 0);
        if (!this.f5501l) {
            iOrdinal = (iOrdinal * 31) + this.f5497h.ordinal();
        }
        if (!this.f5501l) {
            int i6 = iOrdinal * 31;
            Bitmap.Config config = this.f5498i;
            iOrdinal = i6 + (config != null ? config.ordinal() : 0);
        }
        int i7 = iOrdinal * 31;
        InterfaceC0704b interfaceC0704b = this.f5499j;
        int iHashCode = (i7 + (interfaceC0704b != null ? interfaceC0704b.hashCode() : 0)) * 961;
        ColorSpace colorSpace = this.f5500k;
        return iHashCode + (colorSpace != null ? colorSpace.hashCode() : 0);
    }

    public String toString() {
        return "ImageDecodeOptions{" + c().toString() + "}";
    }
}
