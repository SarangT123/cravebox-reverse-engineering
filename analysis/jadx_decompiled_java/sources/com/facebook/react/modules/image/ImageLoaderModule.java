package com.facebook.react.modules.image;

import A0.c;
import F0.d;
import S4.v;
import Z0.C0455t;
import android.net.Uri;
import android.util.SparseArray;
import com.facebook.fbreact.specs.NativeImageLoaderAndroidSpec;
import com.facebook.imagepipeline.request.ImageRequestBuilder;
import com.facebook.imagepipeline.request.b;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.GuardedAsyncTask;
import com.facebook.react.bridge.LifecycleEventListener;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableMapBuilder;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.module.annotations.ReactModule;
import com.facebook.react.modules.fresco.ReactNetworkImageRequest;
import com.facebook.react.uimanager.events.PointerEventHelper;
import com.facebook.react.views.image.ReactCallerContextFactory;
import com.facebook.react.views.imagehelper.ImageSource;
import e1.InterfaceC1429d;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.m;
import o0.C1738b;
import u0.AbstractC1951a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
@ReactModule(name = "ImageLoader")
/* loaded from: classes.dex */
public final class ImageLoaderModule extends NativeImageLoaderAndroidSpec implements LifecycleEventListener {
    public static final Companion Companion = new Companion(null);
    private static final String ERROR_GET_SIZE_FAILURE = "E_GET_SIZE_FAILURE";
    private static final String ERROR_INVALID_URI = "E_INVALID_URI";
    private static final String ERROR_PREFETCH_FAILURE = "E_PREFETCH_FAILURE";
    public static final String NAME = "ImageLoader";
    private C0455t _imagePipeline;
    private final Object callerContext;
    private ReactCallerContextFactory callerContextFactory;
    private final Object enqueuedRequestMonitor;
    private final SparseArray<c> enqueuedRequests;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImageLoaderModule(ReactApplicationContext reactContext) {
        super(reactContext);
        m.f(reactContext, "reactContext");
        this.enqueuedRequestMonitor = new Object();
        this.enqueuedRequests = new SparseArray<>();
        this.callerContext = this;
    }

    private final Object getCallerContext() {
        Object orCreateCallerContext;
        ReactCallerContextFactory reactCallerContextFactory = this.callerContextFactory;
        return (reactCallerContextFactory == null || (orCreateCallerContext = reactCallerContextFactory.getOrCreateCallerContext(PointerEventHelper.POINTER_TYPE_UNKNOWN, PointerEventHelper.POINTER_TYPE_UNKNOWN)) == null) ? this.callerContext : orCreateCallerContext;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final C0455t getImagePipeline() {
        C0455t c0455t = this._imagePipeline;
        if (c0455t != null) {
            return c0455t;
        }
        C0455t c0455tA = d.a();
        m.e(c0455tA, "getImagePipeline(...)");
        return c0455tA;
    }

    private final void registerRequest(int i6, c cVar) {
        synchronized (this.enqueuedRequestMonitor) {
            this.enqueuedRequests.put(i6, cVar);
            v vVar = v.f4429a;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final c removeRequest(int i6) {
        c cVar;
        synchronized (this.enqueuedRequestMonitor) {
            cVar = this.enqueuedRequests.get(i6);
            this.enqueuedRequests.remove(i6);
        }
        return cVar;
    }

    private final void setImagePipeline(C0455t c0455t) {
        this._imagePipeline = c0455t;
    }

    @Override // com.facebook.fbreact.specs.NativeImageLoaderAndroidSpec
    public void abortRequest(double d6) {
        c cVarRemoveRequest = removeRequest((int) d6);
        if (cVarRemoveRequest != null) {
            cVarRemoveRequest.close();
        }
    }

    @Override // com.facebook.fbreact.specs.NativeImageLoaderAndroidSpec
    @ReactMethod
    public void getSize(String str, final Promise promise) throws NumberFormatException {
        m.f(promise, "promise");
        if (str == null || str.length() == 0) {
            promise.reject(ERROR_INVALID_URI, "Cannot get the size of an image for an empty URI");
            return;
        }
        ReactApplicationContext reactApplicationContext = getReactApplicationContext();
        m.e(reactApplicationContext, "getReactApplicationContext(...)");
        b bVarA = ImageRequestBuilder.x(new ImageSource(reactApplicationContext, str, 0.0d, 0.0d, null, 28, null).getUri()).a();
        m.e(bVarA, "build(...)");
        getImagePipeline().k(bVarA, getCallerContext()).f(new A0.b() { // from class: com.facebook.react.modules.image.ImageLoaderModule$getSize$dataSubscriber$1
            @Override // A0.b
            protected void onFailureImpl(c dataSource) {
                m.f(dataSource, "dataSource");
                promise.reject("E_GET_SIZE_FAILURE", dataSource.c());
            }

            @Override // A0.b
            protected void onNewResultImpl(c dataSource) {
                m.f(dataSource, "dataSource");
                if (dataSource.b()) {
                    AbstractC1951a abstractC1951a = (AbstractC1951a) dataSource.getResult();
                    try {
                        if (abstractC1951a == null) {
                            promise.reject("E_GET_SIZE_FAILURE", "Failed to get the size of the image");
                            return;
                        }
                        Object objV = abstractC1951a.V();
                        m.e(objV, "get(...)");
                        InterfaceC1429d interfaceC1429d = (InterfaceC1429d) objV;
                        WritableMap writableMapCreateMap = Arguments.createMap();
                        ReadableMapBuilder readableMapBuilder = new ReadableMapBuilder(writableMapCreateMap);
                        readableMapBuilder.put("width", interfaceC1429d.e());
                        readableMapBuilder.put("height", interfaceC1429d.b());
                        promise.resolve(writableMapCreateMap);
                    } catch (Exception e6) {
                        promise.reject("E_GET_SIZE_FAILURE", e6);
                    } finally {
                        AbstractC1951a.T(abstractC1951a);
                    }
                }
            }
        }, C1738b.f());
    }

    @Override // com.facebook.fbreact.specs.NativeImageLoaderAndroidSpec
    @ReactMethod
    public void getSizeWithHeaders(String str, ReadableMap readableMap, final Promise promise) {
        m.f(promise, "promise");
        if (str == null || str.length() == 0) {
            promise.reject(ERROR_INVALID_URI, "Cannot get the size of an image for an empty URI");
            return;
        }
        ReactApplicationContext reactApplicationContext = getReactApplicationContext();
        m.e(reactApplicationContext, "getReactApplicationContext(...)");
        ImageRequestBuilder imageRequestBuilderX = ImageRequestBuilder.x(new ImageSource(reactApplicationContext, str, 0.0d, 0.0d, null, 28, null).getUri());
        m.e(imageRequestBuilderX, "newBuilderWithSource(...)");
        getImagePipeline().k(ReactNetworkImageRequest.Companion.fromBuilderWithHeaders$default(ReactNetworkImageRequest.Companion, imageRequestBuilderX, readableMap, null, 4, null), getCallerContext()).f(new A0.b() { // from class: com.facebook.react.modules.image.ImageLoaderModule$getSizeWithHeaders$dataSubscriber$1
            @Override // A0.b
            protected void onFailureImpl(c dataSource) {
                m.f(dataSource, "dataSource");
                promise.reject("E_GET_SIZE_FAILURE", dataSource.c());
            }

            @Override // A0.b
            protected void onNewResultImpl(c dataSource) {
                m.f(dataSource, "dataSource");
                if (dataSource.b()) {
                    AbstractC1951a abstractC1951a = (AbstractC1951a) dataSource.getResult();
                    try {
                        if (abstractC1951a == null) {
                            promise.reject("E_GET_SIZE_FAILURE", "Failed to get the size of the image");
                            return;
                        }
                        Object objV = abstractC1951a.V();
                        m.e(objV, "get(...)");
                        InterfaceC1429d interfaceC1429d = (InterfaceC1429d) objV;
                        WritableMap writableMapCreateMap = Arguments.createMap();
                        ReadableMapBuilder readableMapBuilder = new ReadableMapBuilder(writableMapCreateMap);
                        readableMapBuilder.put("width", interfaceC1429d.e());
                        readableMapBuilder.put("height", interfaceC1429d.b());
                        promise.resolve(writableMapCreateMap);
                    } catch (Exception e6) {
                        promise.reject("E_GET_SIZE_FAILURE", e6);
                    } finally {
                        AbstractC1951a.T(abstractC1951a);
                    }
                }
            }
        }, C1738b.f());
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public void onHostDestroy() {
        synchronized (this.enqueuedRequestMonitor) {
            try {
                int size = this.enqueuedRequests.size();
                for (int i6 = 0; i6 < size; i6++) {
                    c cVarValueAt = this.enqueuedRequests.valueAt(i6);
                    m.e(cVarValueAt, "valueAt(...)");
                    cVarValueAt.close();
                }
                this.enqueuedRequests.clear();
                v vVar = v.f4429a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.facebook.fbreact.specs.NativeImageLoaderAndroidSpec
    public void prefetchImage(String str, double d6, final Promise promise) throws NumberFormatException {
        m.f(promise, "promise");
        final int i6 = (int) d6;
        if (str == null || str.length() == 0) {
            promise.reject(ERROR_INVALID_URI, "Cannot prefetch an image for an empty URI");
            return;
        }
        b bVarA = ImageRequestBuilder.x(Uri.parse(str)).a();
        m.e(bVarA, "build(...)");
        c cVarY = getImagePipeline().y(bVarA, getCallerContext());
        A0.b bVar = new A0.b() { // from class: com.facebook.react.modules.image.ImageLoaderModule$prefetchImage$prefetchSubscriber$1
            @Override // A0.b
            protected void onFailureImpl(c dataSource) {
                m.f(dataSource, "dataSource");
                try {
                    this.this$0.removeRequest(i6);
                    promise.reject("E_PREFETCH_FAILURE", dataSource.c());
                } finally {
                    dataSource.close();
                }
            }

            @Override // A0.b
            protected void onNewResultImpl(c dataSource) {
                m.f(dataSource, "dataSource");
                if (dataSource.b()) {
                    try {
                        this.this$0.removeRequest(i6);
                        promise.resolve(Boolean.TRUE);
                    } catch (Exception e6) {
                        promise.reject("E_PREFETCH_FAILURE", e6);
                    } finally {
                        dataSource.close();
                    }
                }
            }
        };
        registerRequest(i6, cVarY);
        cVarY.f(bVar, C1738b.f());
    }

    @Override // com.facebook.fbreact.specs.NativeImageLoaderAndroidSpec
    @ReactMethod
    public void queryCache(ReadableArray uris, Promise promise) {
        m.f(uris, "uris");
        m.f(promise, "promise");
        new GuardedAsyncTask<Void, Void>(this, uris, getReactApplicationContext()) { // from class: com.facebook.react.modules.image.ImageLoaderModule.queryCache.1
            final /* synthetic */ ReadableArray $uris;
            final /* synthetic */ ImageLoaderModule this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(reactApplicationContext);
                m.c(reactApplicationContext);
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.facebook.react.bridge.GuardedAsyncTask
            public void doInBackgroundGuarded(Void... params) {
                m.f(params, "params");
                ImageLoaderModule imageLoaderModule = this.this$0;
                ReadableArray readableArray = this.$uris;
                WritableMap writableMapCreateMap = Arguments.createMap();
                ReadableMapBuilder readableMapBuilder = new ReadableMapBuilder(writableMapCreateMap);
                C0455t imagePipeline = imageLoaderModule.getImagePipeline();
                int size = readableArray.size();
                for (int i6 = 0; i6 < size; i6++) {
                    String string = readableArray.getString(i6);
                    if (string != null && string.length() != 0) {
                        Uri uri = Uri.parse(string);
                        if (imagePipeline.r(uri)) {
                            readableMapBuilder.put(string, "memory");
                        } else if (imagePipeline.s(uri)) {
                            readableMapBuilder.put(string, "disk");
                        }
                    }
                }
                this.$promise.resolve(writableMapCreateMap);
            }
        }.executeOnExecutor(GuardedAsyncTask.THREAD_POOL_EXECUTOR, new Void[0]);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImageLoaderModule(ReactApplicationContext reactContext, Object obj) {
        super(reactContext);
        m.f(reactContext, "reactContext");
        this.enqueuedRequestMonitor = new Object();
        this.enqueuedRequests = new SparseArray<>();
        this.callerContext = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImageLoaderModule(ReactApplicationContext reactContext, C0455t imagePipeline, ReactCallerContextFactory callerContextFactory) {
        super(reactContext);
        m.f(reactContext, "reactContext");
        m.f(imagePipeline, "imagePipeline");
        m.f(callerContextFactory, "callerContextFactory");
        this.enqueuedRequestMonitor = new Object();
        this.enqueuedRequests = new SparseArray<>();
        this.callerContextFactory = callerContextFactory;
        setImagePipeline(imagePipeline);
        this.callerContext = null;
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public void onHostPause() {
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public void onHostResume() {
    }
}
