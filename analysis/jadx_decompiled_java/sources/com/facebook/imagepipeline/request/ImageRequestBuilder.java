package com.facebook.imagepipeline.request;

import Y0.d;
import Y0.f;
import Y0.g;
import Y0.h;
import Z0.C0456u;
import Z0.EnumC0450n;
import android.net.Uri;
import com.facebook.imagepipeline.request.b;
import g1.InterfaceC1480e;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import q0.AbstractC1825k;
import y0.AbstractC2084e;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class ImageRequestBuilder {

    /* renamed from: t, reason: collision with root package name */
    private static final Set f10610t = new HashSet();

    /* renamed from: n, reason: collision with root package name */
    private InterfaceC1480e f10624n;

    /* renamed from: r, reason: collision with root package name */
    private int f10628r;

    /* renamed from: a, reason: collision with root package name */
    private Uri f10611a = null;

    /* renamed from: b, reason: collision with root package name */
    private b.c f10612b = b.c.FULL_FETCH;

    /* renamed from: c, reason: collision with root package name */
    private int f10613c = 0;

    /* renamed from: d, reason: collision with root package name */
    private g f10614d = null;

    /* renamed from: e, reason: collision with root package name */
    private h f10615e = null;

    /* renamed from: f, reason: collision with root package name */
    private d f10616f = d.a();

    /* renamed from: g, reason: collision with root package name */
    private b.EnumC0208b f10617g = b.EnumC0208b.DEFAULT;

    /* renamed from: h, reason: collision with root package name */
    private boolean f10618h = C0456u.J().a();

    /* renamed from: i, reason: collision with root package name */
    private boolean f10619i = false;

    /* renamed from: j, reason: collision with root package name */
    private boolean f10620j = false;

    /* renamed from: k, reason: collision with root package name */
    private f f10621k = f.f5517p;

    /* renamed from: l, reason: collision with root package name */
    private c f10622l = null;

    /* renamed from: m, reason: collision with root package name */
    private Boolean f10623m = null;

    /* renamed from: o, reason: collision with root package name */
    private Y0.b f10625o = null;

    /* renamed from: p, reason: collision with root package name */
    private Boolean f10626p = null;

    /* renamed from: q, reason: collision with root package name */
    private EnumC0450n f10627q = null;

    /* renamed from: s, reason: collision with root package name */
    private String f10629s = null;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static class BuilderException extends RuntimeException {
        public BuilderException(String str) {
            super("Invalid request builder: " + str);
        }
    }

    private ImageRequestBuilder() {
    }

    private ImageRequestBuilder B(int i6) {
        this.f10613c = i6;
        if (this.f10617g != b.EnumC0208b.DYNAMIC) {
            this.f10629s = null;
        }
        return this;
    }

    public static ImageRequestBuilder b(b bVar) {
        return x(bVar.getSourceUri()).F(bVar.getImageDecodeOptions()).z(bVar.getBytesRange()).A(bVar.getCacheChoice()).H(bVar.getLocalThumbnailPreviewsEnabled()).G(bVar.getLoadThumbnailOnlyForAndroidSdkAboveQ()).I(bVar.getLowestPermittedRequestLevel()).B(bVar.getCachesDisabled()).J(bVar.getPostprocessor()).K(bVar.getProgressiveRenderingEnabled()).M(bVar.getPriority()).N(bVar.getResizeOptions()).L(bVar.getRequestListener()).P(bVar.getRotationOptions()).Q(bVar.shouldDecodePrefetches()).C(bVar.getDelayMs()).D(bVar.getDiskCacheId()).E(bVar.getDownsampleOverride()).O(bVar.getResizingAllowedOverride());
    }

    public static boolean s(Uri uri) {
        Set set = f10610t;
        if (set != null && uri != null) {
            Iterator it = set.iterator();
            while (it.hasNext()) {
                if (((String) it.next()).equals(uri.getScheme())) {
                    return true;
                }
            }
        }
        return false;
    }

    public static ImageRequestBuilder x(Uri uri) {
        return new ImageRequestBuilder().R(uri);
    }

    public ImageRequestBuilder A(b.EnumC0208b enumC0208b) {
        this.f10617g = enumC0208b;
        return this;
    }

    public ImageRequestBuilder C(int i6) {
        this.f10628r = i6;
        return this;
    }

    public ImageRequestBuilder D(String str) {
        this.f10629s = str;
        return this;
    }

    public ImageRequestBuilder E(EnumC0450n enumC0450n) {
        this.f10627q = enumC0450n;
        return this;
    }

    public ImageRequestBuilder F(d dVar) {
        this.f10616f = dVar;
        return this;
    }

    public ImageRequestBuilder G(boolean z6) {
        this.f10620j = z6;
        return this;
    }

    public ImageRequestBuilder H(boolean z6) {
        this.f10619i = z6;
        return this;
    }

    public ImageRequestBuilder I(b.c cVar) {
        this.f10612b = cVar;
        return this;
    }

    public ImageRequestBuilder J(c cVar) {
        this.f10622l = cVar;
        return this;
    }

    public ImageRequestBuilder K(boolean z6) {
        this.f10618h = z6;
        return this;
    }

    public ImageRequestBuilder L(InterfaceC1480e interfaceC1480e) {
        this.f10624n = interfaceC1480e;
        return this;
    }

    public ImageRequestBuilder M(f fVar) {
        this.f10621k = fVar;
        return this;
    }

    public ImageRequestBuilder N(g gVar) {
        this.f10614d = gVar;
        return this;
    }

    public ImageRequestBuilder O(Boolean bool) {
        this.f10626p = bool;
        return this;
    }

    public ImageRequestBuilder P(h hVar) {
        this.f10615e = hVar;
        return this;
    }

    public ImageRequestBuilder Q(Boolean bool) {
        this.f10623m = bool;
        return this;
    }

    public ImageRequestBuilder R(Uri uri) {
        AbstractC1825k.g(uri);
        this.f10611a = uri;
        return this;
    }

    public Boolean S() {
        return this.f10623m;
    }

    protected void T() throws NumberFormatException {
        Uri uri = this.f10611a;
        if (uri == null) {
            throw new BuilderException("Source must be set!");
        }
        if (AbstractC2084e.n(uri)) {
            if (!this.f10611a.isAbsolute()) {
                throw new BuilderException("Resource URI path must be absolute.");
            }
            if (this.f10611a.getPath().isEmpty()) {
                throw new BuilderException("Resource URI must not be empty");
            }
            try {
                Integer.parseInt(this.f10611a.getPath().substring(1));
            } catch (NumberFormatException unused) {
                throw new BuilderException("Resource URI path must be a resource id.");
            }
        }
        if (AbstractC2084e.i(this.f10611a) && !this.f10611a.isAbsolute()) {
            throw new BuilderException("Asset URI path must be absolute.");
        }
    }

    public b a() throws NumberFormatException {
        T();
        return new b(this);
    }

    public Y0.b c() {
        return this.f10625o;
    }

    public b.EnumC0208b d() {
        return this.f10617g;
    }

    public int e() {
        return this.f10613c;
    }

    public int f() {
        return this.f10628r;
    }

    public String g() {
        return this.f10629s;
    }

    public EnumC0450n h() {
        return this.f10627q;
    }

    public d i() {
        return this.f10616f;
    }

    public boolean j() {
        return this.f10620j;
    }

    public b.c k() {
        return this.f10612b;
    }

    public c l() {
        return this.f10622l;
    }

    public InterfaceC1480e m() {
        return this.f10624n;
    }

    public f n() {
        return this.f10621k;
    }

    public g o() {
        return this.f10614d;
    }

    public Boolean p() {
        return this.f10626p;
    }

    public h q() {
        return this.f10615e;
    }

    public Uri r() {
        return this.f10611a;
    }

    public boolean t() {
        if ((this.f10613c & 48) == 0) {
            return AbstractC2084e.o(this.f10611a) || s(this.f10611a);
        }
        return false;
    }

    public boolean u() {
        return this.f10619i;
    }

    public boolean v() {
        return (this.f10613c & 15) == 0;
    }

    public boolean w() {
        return this.f10618h;
    }

    public ImageRequestBuilder y(boolean z6) {
        return z6 ? P(h.c()) : P(h.e());
    }

    public ImageRequestBuilder z(Y0.b bVar) {
        this.f10625o = bVar;
        return this;
    }
}
