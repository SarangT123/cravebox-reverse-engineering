package com.facebook.soloader;

import android.content.Context;
import android.os.StrictMode;
import java.io.File;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: com.facebook.soloader.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C0904a extends D implements v {

    /* renamed from: a, reason: collision with root package name */
    private final int f11053a;

    /* renamed from: b, reason: collision with root package name */
    private C0909f f11054b;

    public C0904a(Context context, int i6) {
        this.f11053a = i6;
        this.f11054b = new C0909f(f(context), i6);
    }

    private static File f(Context context) {
        return new File(context.getApplicationInfo().nativeLibraryDir);
    }

    @Override // com.facebook.soloader.v
    public D b(Context context) {
        this.f11054b = new C0909f(f(context), this.f11053a | 1);
        return this;
    }

    @Override // com.facebook.soloader.D
    public String c() {
        return "ApplicationSoSource";
    }

    @Override // com.facebook.soloader.D
    public int d(String str, int i6, StrictMode.ThreadPolicy threadPolicy) {
        return this.f11054b.d(str, i6, threadPolicy);
    }

    @Override // com.facebook.soloader.D
    protected void e(int i6) {
        this.f11054b.e(i6);
    }

    @Override // com.facebook.soloader.D
    public String toString() {
        return c() + "[" + this.f11054b.toString() + "]";
    }
}
