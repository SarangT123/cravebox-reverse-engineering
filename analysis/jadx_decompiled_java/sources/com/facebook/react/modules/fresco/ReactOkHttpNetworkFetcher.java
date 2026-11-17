package com.facebook.react.modules.fresco;

import H5.B;
import H5.C0345d;
import H5.t;
import H5.z;
import T4.E;
import android.net.Uri;
import android.os.SystemClock;
import com.facebook.imagepipeline.backends.okhttp3.b;
import com.facebook.imagepipeline.producers.W;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableMapKeySetIterator;
import com.facebook.react.uimanager.ViewDefaults;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.m;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class ReactOkHttpNetworkFetcher extends b {

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ImageCacheControl.values().length];
            try {
                iArr[ImageCacheControl.RELOAD.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ImageCacheControl.FORCE_CACHE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ImageCacheControl.ONLY_IF_CACHED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[ImageCacheControl.DEFAULT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReactOkHttpNetworkFetcher(z okHttpClient) {
        super(okHttpClient);
        m.f(okHttpClient, "okHttpClient");
    }

    private final Map<String, String> getHeaders(ReadableMap readableMap) {
        if (readableMap == null) {
            return null;
        }
        ReadableMapKeySetIterator readableMapKeySetIteratorKeySetIterator = readableMap.keySetIterator();
        HashMap map = new HashMap();
        while (readableMapKeySetIteratorKeySetIterator.hasNextKey()) {
            String strNextKey = readableMapKeySetIteratorKeySetIterator.nextKey();
            String string = readableMap.getString(strNextKey);
            if (string != null) {
                map.put(strNextKey, string);
            }
        }
        return map;
    }

    @Override // com.facebook.imagepipeline.backends.okhttp3.b, com.facebook.imagepipeline.producers.W
    public void fetch(b.C0202b fetchState, W.a callback) {
        Map<String, String> mapG;
        m.f(fetchState, "fetchState");
        m.f(callback, "callback");
        fetchState.f10240f = SystemClock.elapsedRealtime();
        Uri uriG = fetchState.g();
        m.e(uriG, "getUri(...)");
        C0345d.a aVar = new C0345d.a();
        if (fetchState.b().i() instanceof ReactNetworkImageRequest) {
            com.facebook.imagepipeline.request.b bVarI = fetchState.b().i();
            m.d(bVarI, "null cannot be cast to non-null type com.facebook.react.modules.fresco.ReactNetworkImageRequest");
            ReactNetworkImageRequest reactNetworkImageRequest = (ReactNetworkImageRequest) bVarI;
            mapG = getHeaders(reactNetworkImageRequest.getHeaders$ReactAndroid_release());
            int i6 = WhenMappings.$EnumSwitchMapping$0[reactNetworkImageRequest.getCacheControl$ReactAndroid_release().ordinal()];
            if (i6 == 1) {
                aVar.e().d();
            } else if (i6 == 2) {
                aVar.c(ViewDefaults.NUMBER_OF_LINES, TimeUnit.SECONDS);
            } else if (i6 == 3) {
                aVar.f().c(ViewDefaults.NUMBER_OF_LINES, TimeUnit.SECONDS);
            } else {
                if (i6 != 4) {
                    throw new NoWhenBranchMatchedException();
                }
                aVar.e();
            }
        } else {
            aVar.e();
            mapG = null;
        }
        t.b bVar = t.f2340n;
        if (mapG == null) {
            mapG = E.g();
        }
        B.a aVarC = new B.a().f(bVar.a(mapG)).c(aVar.a());
        String string = uriG.toString();
        m.e(string, "toString(...)");
        fetchWithRequest(fetchState, callback, aVarC.m(string).d().b());
    }
}
