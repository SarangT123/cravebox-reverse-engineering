package g1;

import com.facebook.imagepipeline.producers.g0;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: g1.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public interface InterfaceC1480e extends g0 {
    void onRequestCancellation(String str);

    void onRequestFailure(com.facebook.imagepipeline.request.b bVar, String str, Throwable th, boolean z6);

    void onRequestStart(com.facebook.imagepipeline.request.b bVar, Object obj, String str, boolean z6);

    void onRequestSuccess(com.facebook.imagepipeline.request.b bVar, String str, boolean z6);
}
