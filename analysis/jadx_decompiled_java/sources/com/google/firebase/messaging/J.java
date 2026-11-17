package com.google.firebase.messaging;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.text.TextUtils;
import android.util.Log;
import c2.AbstractC0733p;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLConnection;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import y2.AbstractC2124j;
import y2.C2125k;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class J implements Closeable {

    /* renamed from: m, reason: collision with root package name */
    private final URL f13736m;

    /* renamed from: n, reason: collision with root package name */
    private volatile Future f13737n;

    /* renamed from: o, reason: collision with root package name */
    private AbstractC2124j f13738o;

    private J(URL url) {
        this.f13736m = url;
    }

    public static /* synthetic */ void f(J j6, C2125k c2125k) {
        j6.getClass();
        try {
            c2125k.c(j6.h());
        } catch (Exception e6) {
            c2125k.b(e6);
        }
    }

    private byte[] i() throws IOException {
        URLConnection uRLConnectionOpenConnection = this.f13736m.openConnection();
        if (uRLConnectionOpenConnection.getContentLength() > 1048576) {
            throw new IOException("Content-Length exceeds max size of 1048576");
        }
        InputStream inputStream = uRLConnectionOpenConnection.getInputStream();
        try {
            byte[] bArrD = AbstractC1319b.d(AbstractC1319b.b(inputStream, 1048577L));
            if (inputStream != null) {
                inputStream.close();
            }
            if (Log.isLoggable("FirebaseMessaging", 2)) {
                Log.v("FirebaseMessaging", "Downloaded " + bArrD.length + " bytes from " + this.f13736m);
            }
            if (bArrD.length <= 1048576) {
                return bArrD;
            }
            throw new IOException("Image exceeds max size of 1048576");
        } catch (Throwable th) {
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    public static J k(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            return new J(new URL(str));
        } catch (MalformedURLException unused) {
            Log.w("FirebaseMessaging", "Not downloading image, bad URL: " + str);
            return null;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f13737n.cancel(true);
    }

    public Bitmap h() throws IOException {
        if (Log.isLoggable("FirebaseMessaging", 4)) {
            Log.i("FirebaseMessaging", "Starting download of: " + this.f13736m);
        }
        byte[] bArrI = i();
        Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArrI, 0, bArrI.length);
        if (bitmapDecodeByteArray == null) {
            throw new IOException("Failed to decode image: " + this.f13736m);
        }
        if (Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "Successfully downloaded image: " + this.f13736m);
        }
        return bitmapDecodeByteArray;
    }

    public AbstractC2124j t() {
        return (AbstractC2124j) AbstractC0733p.l(this.f13738o);
    }

    public void x(ExecutorService executorService) {
        final C2125k c2125k = new C2125k();
        this.f13737n = executorService.submit(new Runnable() { // from class: com.google.firebase.messaging.I
            @Override // java.lang.Runnable
            public final void run() {
                J.f(this.f13734m, c2125k);
            }
        });
        this.f13738o = c2125k.a();
    }
}
