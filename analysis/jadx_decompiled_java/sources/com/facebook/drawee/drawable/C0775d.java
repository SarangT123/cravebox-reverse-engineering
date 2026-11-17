package com.facebook.drawee.drawable;

import android.graphics.ColorFilter;
import android.graphics.drawable.Drawable;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: com.facebook.drawee.drawable.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0775d {

    /* renamed from: f, reason: collision with root package name */
    public static final a f9891f = new a(null);

    /* renamed from: b, reason: collision with root package name */
    private boolean f9893b;

    /* renamed from: c, reason: collision with root package name */
    private ColorFilter f9894c;

    /* renamed from: a, reason: collision with root package name */
    private int f9892a = -1;

    /* renamed from: d, reason: collision with root package name */
    private int f9895d = -1;

    /* renamed from: e, reason: collision with root package name */
    private int f9896e = -1;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: com.facebook.drawee.drawable.d$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public final void a(Drawable drawable) {
        if (drawable == null) {
            return;
        }
        int i6 = this.f9892a;
        if (i6 != -1) {
            drawable.setAlpha(i6);
        }
        if (this.f9893b) {
            drawable.setColorFilter(this.f9894c);
        }
        int i7 = this.f9895d;
        if (i7 != -1) {
            drawable.setDither(i7 != 0);
        }
        int i8 = this.f9896e;
        if (i8 != -1) {
            drawable.setFilterBitmap(i8 != 0);
        }
    }

    public final void b(int i6) {
        this.f9892a = i6;
    }

    public final void c(ColorFilter colorFilter) {
        this.f9894c = colorFilter;
        this.f9893b = colorFilter != null;
    }

    public final void d(boolean z6) {
        this.f9895d = z6 ? 1 : 0;
    }

    public final void e(boolean z6) {
        this.f9896e = z6 ? 1 : 0;
    }
}
