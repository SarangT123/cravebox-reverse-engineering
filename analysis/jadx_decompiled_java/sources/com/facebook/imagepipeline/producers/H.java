package com.facebook.imagepipeline.producers;

import android.content.ContentResolver;
import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.provider.ContactsContract;
import e1.C1435j;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.concurrent.Executor;
import kotlin.jvm.internal.DefaultConstructorMarker;
import m5.AbstractC1715h;
import y0.AbstractC2084e;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class H extends K {

    /* renamed from: d, reason: collision with root package name */
    public static final a f10335d = new a(null);

    /* renamed from: e, reason: collision with root package name */
    private static final String[] f10336e = {"_id", "_data"};

    /* renamed from: c, reason: collision with root package name */
    private final ContentResolver f10337c;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public H(Executor executor, t0.h pooledByteBufferFactory, ContentResolver contentResolver) {
        super(executor, pooledByteBufferFactory);
        kotlin.jvm.internal.m.f(executor, "executor");
        kotlin.jvm.internal.m.f(pooledByteBufferFactory, "pooledByteBufferFactory");
        kotlin.jvm.internal.m.f(contentResolver, "contentResolver");
        this.f10337c = contentResolver;
    }

    private final C1435j g(Uri uri) throws IOException {
        try {
            ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = this.f10337c.openFileDescriptor(uri, "r");
            if (parcelFileDescriptorOpenFileDescriptor == null) {
                throw new IllegalStateException("Required value was null.");
            }
            C1435j c1435jE = e(new FileInputStream(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor()), (int) parcelFileDescriptorOpenFileDescriptor.getStatSize());
            kotlin.jvm.internal.m.e(c1435jE, "getEncodedImage(...)");
            parcelFileDescriptorOpenFileDescriptor.close();
            return c1435jE;
        } catch (FileNotFoundException unused) {
            return null;
        }
    }

    @Override // com.facebook.imagepipeline.producers.K
    protected C1435j d(com.facebook.imagepipeline.request.b imageRequest) throws IOException {
        C1435j c1435jG;
        InputStream inputStreamCreateInputStream;
        kotlin.jvm.internal.m.f(imageRequest, "imageRequest");
        Uri sourceUri = imageRequest.getSourceUri();
        kotlin.jvm.internal.m.e(sourceUri, "getSourceUri(...)");
        if (!AbstractC2084e.k(sourceUri)) {
            if (AbstractC2084e.j(sourceUri) && (c1435jG = g(sourceUri)) != null) {
                return c1435jG;
            }
            InputStream inputStreamOpenInputStream = this.f10337c.openInputStream(sourceUri);
            if (inputStreamOpenInputStream != null) {
                return e(inputStreamOpenInputStream, -1);
            }
            throw new IllegalStateException("Required value was null.");
        }
        String string = sourceUri.toString();
        kotlin.jvm.internal.m.e(string, "toString(...)");
        if (AbstractC1715h.v(string, "/photo", false, 2, null)) {
            inputStreamCreateInputStream = this.f10337c.openInputStream(sourceUri);
        } else {
            String string2 = sourceUri.toString();
            kotlin.jvm.internal.m.e(string2, "toString(...)");
            if (AbstractC1715h.v(string2, "/display_photo", false, 2, null)) {
                try {
                    AssetFileDescriptor assetFileDescriptorOpenAssetFileDescriptor = this.f10337c.openAssetFileDescriptor(sourceUri, "r");
                    if (assetFileDescriptorOpenAssetFileDescriptor == null) {
                        throw new IllegalStateException("Required value was null.");
                    }
                    inputStreamCreateInputStream = assetFileDescriptorOpenAssetFileDescriptor.createInputStream();
                } catch (IOException unused) {
                    throw new IOException("Contact photo does not exist: " + sourceUri);
                }
            } else {
                InputStream inputStreamOpenContactPhotoInputStream = ContactsContract.Contacts.openContactPhotoInputStream(this.f10337c, sourceUri);
                if (inputStreamOpenContactPhotoInputStream == null) {
                    throw new IOException("Contact photo does not exist: " + sourceUri);
                }
                inputStreamCreateInputStream = inputStreamOpenContactPhotoInputStream;
            }
        }
        if (inputStreamCreateInputStream != null) {
            return e(inputStreamCreateInputStream, -1);
        }
        throw new IllegalStateException("Required value was null.");
    }

    @Override // com.facebook.imagepipeline.producers.K
    protected String f() {
        return "LocalContentUriFetchProducer";
    }
}
