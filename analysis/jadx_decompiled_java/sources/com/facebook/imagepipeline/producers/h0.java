package com.facebook.imagepipeline.producers;

import android.content.ContentResolver;
import e1.C1435j;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.util.concurrent.Executor;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class h0 extends K {

    /* renamed from: d, reason: collision with root package name */
    public static final a f10461d = new a(null);

    /* renamed from: c, reason: collision with root package name */
    private final ContentResolver f10462c;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h0(Executor executor, t0.h pooledByteBufferFactory, ContentResolver contentResolver) {
        super(executor, pooledByteBufferFactory);
        kotlin.jvm.internal.m.f(executor, "executor");
        kotlin.jvm.internal.m.f(pooledByteBufferFactory, "pooledByteBufferFactory");
        kotlin.jvm.internal.m.f(contentResolver, "contentResolver");
        this.f10462c = contentResolver;
    }

    @Override // com.facebook.imagepipeline.producers.K
    protected C1435j d(com.facebook.imagepipeline.request.b imageRequest) throws FileNotFoundException {
        kotlin.jvm.internal.m.f(imageRequest, "imageRequest");
        InputStream inputStreamOpenInputStream = this.f10462c.openInputStream(imageRequest.getSourceUri());
        if (inputStreamOpenInputStream == null) {
            throw new IllegalStateException("ContentResolver returned null InputStream");
        }
        C1435j c1435jE = e(inputStreamOpenInputStream, -1);
        kotlin.jvm.internal.m.e(c1435jE, "getEncodedImage(...)");
        return c1435jE;
    }

    @Override // com.facebook.imagepipeline.producers.K
    protected String f() {
        return "QualifiedResourceFetchProducer";
    }
}
