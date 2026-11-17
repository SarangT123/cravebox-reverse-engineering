package com.facebook.imagepipeline.request;

import Y0.d;
import Y0.f;
import Y0.g;
import Y0.h;
import Z0.EnumC0450n;
import android.net.Uri;
import android.os.Build;
import g1.InterfaceC1480e;
import java.io.File;
import java.util.HashMap;
import q0.AbstractC1823i;
import q0.AbstractC1825k;
import q0.InterfaceC1819e;
import q1.C1829a;
import s0.C1883a;
import y0.AbstractC2084e;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class b {
    public static final InterfaceC1819e REQUEST_TO_URI_FN = new a();
    private static boolean sCacheHashcode;
    private static boolean sUseCachedHashcodeInEquals;
    private final Y0.b mBytesRange;
    private final EnumC0208b mCacheChoice;
    protected int mCachesDisabled;
    private final Boolean mDecodePrefetches;
    private final int mDelayMs;
    private final String mDiskCacheId;
    private final EnumC0450n mDownsampleOverride;
    private int mHashcode;
    private final d mImageDecodeOptions;
    private final boolean mIsDiskCacheEnabled;
    private final boolean mIsMemoryCacheEnabled;
    private final boolean mLoadThumbnailOnly;
    private final boolean mLocalThumbnailPreviewsEnabled;
    private final c mLowestPermittedRequestLevel;
    private final com.facebook.imagepipeline.request.c mPostprocessor;
    private final boolean mProgressiveRenderingEnabled;
    private final InterfaceC1480e mRequestListener;
    private final f mRequestPriority;
    private final g mResizeOptions;
    private final Boolean mResizingAllowedOverride;
    private final h mRotationOptions;
    private File mSourceFile;
    private final Uri mSourceUri;
    private final int mSourceUriType;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class a implements InterfaceC1819e {
        a() {
        }

        @Override // q0.InterfaceC1819e
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Uri apply(b bVar) {
            if (bVar != null) {
                return bVar.getSourceUri();
            }
            return null;
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: com.facebook.imagepipeline.request.b$b, reason: collision with other inner class name */
    public enum EnumC0208b {
        SMALL,
        DEFAULT,
        DYNAMIC
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public enum c {
        FULL_FETCH(1),
        DISK_CACHE(2),
        ENCODED_MEMORY_CACHE(3),
        BITMAP_MEMORY_CACHE(4);


        /* renamed from: m, reason: collision with root package name */
        private int f10639m;

        c(int i6) {
            this.f10639m = i6;
        }

        public static c e(c cVar, c cVar2) {
            return cVar.i() > cVar2.i() ? cVar : cVar2;
        }

        public int i() {
            return this.f10639m;
        }
    }

    protected b(ImageRequestBuilder imageRequestBuilder) {
        this.mCacheChoice = imageRequestBuilder.d();
        Uri uriR = imageRequestBuilder.r();
        this.mSourceUri = uriR;
        this.mSourceUriType = b(uriR);
        this.mProgressiveRenderingEnabled = imageRequestBuilder.w();
        this.mLocalThumbnailPreviewsEnabled = imageRequestBuilder.u();
        this.mLoadThumbnailOnly = imageRequestBuilder.j();
        this.mImageDecodeOptions = imageRequestBuilder.i();
        this.mResizeOptions = imageRequestBuilder.o();
        this.mRotationOptions = imageRequestBuilder.q() == null ? h.c() : imageRequestBuilder.q();
        this.mBytesRange = imageRequestBuilder.c();
        this.mRequestPriority = imageRequestBuilder.n();
        this.mLowestPermittedRequestLevel = imageRequestBuilder.k();
        boolean zT = imageRequestBuilder.t();
        this.mIsDiskCacheEnabled = zT;
        int iE = imageRequestBuilder.e();
        this.mCachesDisabled = zT ? iE : iE | 48;
        this.mIsMemoryCacheEnabled = imageRequestBuilder.v();
        this.mDecodePrefetches = imageRequestBuilder.S();
        this.mPostprocessor = imageRequestBuilder.l();
        this.mRequestListener = imageRequestBuilder.m();
        this.mResizingAllowedOverride = imageRequestBuilder.p();
        this.mDownsampleOverride = imageRequestBuilder.h();
        this.mDelayMs = imageRequestBuilder.f();
        this.mDiskCacheId = imageRequestBuilder.g();
    }

    private static int a(Object obj) {
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    private static int b(Uri uri) {
        if (uri == null) {
            return -1;
        }
        if (AbstractC2084e.o(uri)) {
            return 0;
        }
        if (uri.getPath() != null && AbstractC2084e.m(uri)) {
            return C1883a.c(C1883a.b(uri.getPath())) ? 2 : 3;
        }
        if (AbstractC2084e.l(uri)) {
            return 4;
        }
        if (AbstractC2084e.i(uri)) {
            return 5;
        }
        if (AbstractC2084e.n(uri)) {
            return 6;
        }
        if (AbstractC2084e.h(uri)) {
            return 7;
        }
        return AbstractC2084e.p(uri) ? 8 : -1;
    }

    public static b fromFile(File file) {
        if (file == null) {
            return null;
        }
        return fromUri(AbstractC2084e.g(file));
    }

    public static b fromUri(Uri uri) {
        if (uri == null) {
            return null;
        }
        return ImageRequestBuilder.x(uri).a();
    }

    public static void setCacheHashcode(boolean z6) {
        sCacheHashcode = z6;
    }

    public static void setUseCachedHashcodeInEquals(boolean z6) {
        sUseCachedHashcodeInEquals = z6;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        if (sUseCachedHashcodeInEquals) {
            int i6 = this.mHashcode;
            int i7 = bVar.mHashcode;
            if (i6 != 0 && i7 != 0 && i6 != i7) {
                return false;
            }
        }
        if (this.mLocalThumbnailPreviewsEnabled == bVar.mLocalThumbnailPreviewsEnabled && this.mIsDiskCacheEnabled == bVar.mIsDiskCacheEnabled && this.mIsMemoryCacheEnabled == bVar.mIsMemoryCacheEnabled && AbstractC1823i.a(this.mSourceUri, bVar.mSourceUri) && AbstractC1823i.a(this.mCacheChoice, bVar.mCacheChoice) && AbstractC1823i.a(this.mDiskCacheId, bVar.mDiskCacheId) && AbstractC1823i.a(this.mSourceFile, bVar.mSourceFile) && AbstractC1823i.a(this.mBytesRange, bVar.mBytesRange) && AbstractC1823i.a(this.mImageDecodeOptions, bVar.mImageDecodeOptions) && AbstractC1823i.a(this.mResizeOptions, bVar.mResizeOptions) && AbstractC1823i.a(this.mRequestPriority, bVar.mRequestPriority) && AbstractC1823i.a(this.mLowestPermittedRequestLevel, bVar.mLowestPermittedRequestLevel) && AbstractC1823i.a(Integer.valueOf(this.mCachesDisabled), Integer.valueOf(bVar.mCachesDisabled)) && AbstractC1823i.a(this.mDecodePrefetches, bVar.mDecodePrefetches) && AbstractC1823i.a(this.mResizingAllowedOverride, bVar.mResizingAllowedOverride) && AbstractC1823i.a(this.mDownsampleOverride, bVar.mDownsampleOverride) && AbstractC1823i.a(this.mRotationOptions, bVar.mRotationOptions) && this.mLoadThumbnailOnly == bVar.mLoadThumbnailOnly) {
            com.facebook.imagepipeline.request.c cVar = this.mPostprocessor;
            k0.d postprocessorCacheKey = cVar != null ? cVar.getPostprocessorCacheKey() : null;
            com.facebook.imagepipeline.request.c cVar2 = bVar.mPostprocessor;
            if (AbstractC1823i.a(postprocessorCacheKey, cVar2 != null ? cVar2.getPostprocessorCacheKey() : null) && this.mDelayMs == bVar.mDelayMs) {
                return true;
            }
        }
        return false;
    }

    @Deprecated
    public boolean getAutoRotateEnabled() {
        return this.mRotationOptions.h();
    }

    public Y0.b getBytesRange() {
        return this.mBytesRange;
    }

    public EnumC0208b getCacheChoice() {
        return this.mCacheChoice;
    }

    public int getCachesDisabled() {
        return this.mCachesDisabled;
    }

    public int getDelayMs() {
        return this.mDelayMs;
    }

    public String getDiskCacheId() {
        return this.mDiskCacheId;
    }

    public EnumC0450n getDownsampleOverride() {
        return this.mDownsampleOverride;
    }

    public d getImageDecodeOptions() {
        return this.mImageDecodeOptions;
    }

    public boolean getLoadThumbnailOnlyForAndroidSdkAboveQ() {
        return Build.VERSION.SDK_INT >= 29 && this.mLoadThumbnailOnly;
    }

    public boolean getLocalThumbnailPreviewsEnabled() {
        return this.mLocalThumbnailPreviewsEnabled;
    }

    public c getLowestPermittedRequestLevel() {
        return this.mLowestPermittedRequestLevel;
    }

    public com.facebook.imagepipeline.request.c getPostprocessor() {
        return this.mPostprocessor;
    }

    public int getPreferredHeight() {
        g gVar = this.mResizeOptions;
        if (gVar != null) {
            return gVar.f5522b;
        }
        return 2048;
    }

    public int getPreferredWidth() {
        g gVar = this.mResizeOptions;
        if (gVar != null) {
            return gVar.f5521a;
        }
        return 2048;
    }

    public f getPriority() {
        return this.mRequestPriority;
    }

    public boolean getProgressiveRenderingEnabled() {
        return this.mProgressiveRenderingEnabled;
    }

    public InterfaceC1480e getRequestListener() {
        return this.mRequestListener;
    }

    public g getResizeOptions() {
        return this.mResizeOptions;
    }

    public Boolean getResizingAllowedOverride() {
        return this.mResizingAllowedOverride;
    }

    public h getRotationOptions() {
        return this.mRotationOptions;
    }

    public synchronized File getSourceFile() {
        try {
            if (this.mSourceFile == null) {
                AbstractC1825k.g(this.mSourceUri.getPath());
                this.mSourceFile = new File(this.mSourceUri.getPath());
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.mSourceFile;
    }

    public Uri getSourceUri() {
        return this.mSourceUri;
    }

    public int getSourceUriType() {
        return this.mSourceUriType;
    }

    public int hashCode() {
        boolean z6 = sCacheHashcode;
        int i6 = z6 ? this.mHashcode : 0;
        if (i6 != 0) {
            return i6;
        }
        com.facebook.imagepipeline.request.c cVar = this.mPostprocessor;
        int iA = C1829a.a(C1829a.a(C1829a.a(C1829a.a(C1829a.a(C1829a.a(C1829a.a(C1829a.a(C1829a.a(C1829a.a(C1829a.a(C1829a.a(C1829a.a(C1829a.a(C1829a.a(C1829a.a(C1829a.a(C1829a.a(0, this.mCacheChoice), this.mSourceUri), Boolean.valueOf(this.mLocalThumbnailPreviewsEnabled)), this.mBytesRange), this.mRequestPriority), this.mLowestPermittedRequestLevel), Integer.valueOf(this.mCachesDisabled)), Boolean.valueOf(this.mIsDiskCacheEnabled)), Boolean.valueOf(this.mIsMemoryCacheEnabled)), this.mImageDecodeOptions), this.mDecodePrefetches), this.mResizeOptions), this.mRotationOptions), cVar != null ? cVar.getPostprocessorCacheKey() : null), this.mResizingAllowedOverride), this.mDownsampleOverride), Integer.valueOf(this.mDelayMs)), Boolean.valueOf(this.mLoadThumbnailOnly));
        if (z6) {
            this.mHashcode = iA;
        }
        return iA;
    }

    public boolean isCacheEnabled(int i6) {
        return (i6 & getCachesDisabled()) == 0;
    }

    public boolean isDiskCacheEnabled() {
        return this.mIsDiskCacheEnabled;
    }

    public boolean isMemoryCacheEnabled() {
        return this.mIsMemoryCacheEnabled;
    }

    public void recordHashCode(HashMap<String, Integer> map) {
        com.facebook.imagepipeline.request.c cVar = this.mPostprocessor;
        k0.d postprocessorCacheKey = cVar != null ? cVar.getPostprocessorCacheKey() : null;
        map.put("ImageRequest", Integer.valueOf(hashCode()));
        map.put("ImageRequest.mSourceUri", Integer.valueOf(a(this.mSourceUri)));
        map.put("ImageRequest.mLocalThumbnailPreviewsEnabled", Integer.valueOf(a(Boolean.valueOf(this.mLocalThumbnailPreviewsEnabled))));
        map.put("ImageRequest.mBytesRange", Integer.valueOf(a(this.mBytesRange)));
        map.put("ImageRequest.mRequestPriority", Integer.valueOf(a(this.mRequestPriority)));
        map.put("ImageRequest.mLowestPermittedRequestLevel", Integer.valueOf(a(this.mLowestPermittedRequestLevel)));
        map.put("ImageRequest.mCachesDisabled", Integer.valueOf(a(Integer.valueOf(this.mCachesDisabled))));
        map.put("ImageRequest.mIsDiskCacheEnabled", Integer.valueOf(a(Boolean.valueOf(this.mIsDiskCacheEnabled))));
        map.put("ImageRequest.mIsMemoryCacheEnabled", Integer.valueOf(a(Boolean.valueOf(this.mIsMemoryCacheEnabled))));
        map.put("ImageRequest.mImageDecodeOptions", Integer.valueOf(a(this.mImageDecodeOptions)));
        map.put("ImageRequest.mDecodePrefetches", Integer.valueOf(a(this.mDecodePrefetches)));
        map.put("ImageRequest.mSoumResizeOptionsrceUri", Integer.valueOf(a(this.mResizeOptions)));
        map.put("ImageRequest.mRotationOptions", Integer.valueOf(a(this.mRotationOptions)));
        map.put("ImageRequest.postprocessorCacheKey", Integer.valueOf(a(postprocessorCacheKey)));
        map.put("ImageRequest.mResizingAllowedOverride", Integer.valueOf(a(this.mResizingAllowedOverride)));
        map.put("ImageRequest.mDownsampleOverride", Integer.valueOf(a(this.mDownsampleOverride)));
        map.put("ImageRequest.mDelayMs", Integer.valueOf(a(Integer.valueOf(this.mDelayMs))));
        map.put("ImageRequest.mLoadThumbnailOnly", Integer.valueOf(a(Boolean.valueOf(this.mLoadThumbnailOnly))));
    }

    public Boolean shouldDecodePrefetches() {
        return this.mDecodePrefetches;
    }

    public String toString() {
        return AbstractC1823i.b(this).b("uri", this.mSourceUri).b("cacheChoice", this.mCacheChoice).b("decodeOptions", this.mImageDecodeOptions).b("postprocessor", this.mPostprocessor).b("priority", this.mRequestPriority).b("resizeOptions", this.mResizeOptions).b("rotationOptions", this.mRotationOptions).b("bytesRange", this.mBytesRange).b("resizingAllowedOverride", this.mResizingAllowedOverride).b("downsampleOverride", this.mDownsampleOverride).c("progressiveRenderingEnabled", this.mProgressiveRenderingEnabled).c("localThumbnailPreviewsEnabled", this.mLocalThumbnailPreviewsEnabled).c("loadThumbnailOnly", this.mLoadThumbnailOnly).b("lowestPermittedRequestLevel", this.mLowestPermittedRequestLevel).a("cachesDisabled", this.mCachesDisabled).c("isDiskCacheEnabled", this.mIsDiskCacheEnabled).c("isMemoryCacheEnabled", this.mIsMemoryCacheEnabled).b("decodePrefetches", this.mDecodePrefetches).a("delayMs", this.mDelayMs).toString();
    }

    public static b fromUri(String str) {
        if (str == null || str.length() == 0) {
            return null;
        }
        return fromUri(Uri.parse(str));
    }
}
