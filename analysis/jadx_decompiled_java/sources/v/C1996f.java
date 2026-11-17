package v;

import android.content.ClipDescription;
import android.net.Uri;
import android.os.Build;
import android.view.inputmethod.InputContentInfo;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: v.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1996f {

    /* renamed from: a, reason: collision with root package name */
    private final c f17540a;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: v.f$c */
    private interface c {
        Uri a();

        void b();

        Uri c();

        Object d();

        ClipDescription getDescription();
    }

    public C1996f(Uri uri, ClipDescription clipDescription, Uri uri2) {
        if (Build.VERSION.SDK_INT >= 25) {
            this.f17540a = new a(uri, clipDescription, uri2);
        } else {
            this.f17540a = new b(uri, clipDescription, uri2);
        }
    }

    public static C1996f f(Object obj) {
        if (obj != null && Build.VERSION.SDK_INT >= 25) {
            return new C1996f(new a(obj));
        }
        return null;
    }

    public Uri a() {
        return this.f17540a.a();
    }

    public ClipDescription b() {
        return this.f17540a.getDescription();
    }

    public Uri c() {
        return this.f17540a.c();
    }

    public void d() {
        this.f17540a.b();
    }

    public Object e() {
        return this.f17540a.d();
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: v.f$a */
    private static final class a implements c {

        /* renamed from: a, reason: collision with root package name */
        final InputContentInfo f17541a;

        a(Object obj) {
            this.f17541a = (InputContentInfo) obj;
        }

        @Override // v.C1996f.c
        public Uri a() {
            return this.f17541a.getContentUri();
        }

        @Override // v.C1996f.c
        public void b() {
            this.f17541a.requestPermission();
        }

        @Override // v.C1996f.c
        public Uri c() {
            return this.f17541a.getLinkUri();
        }

        @Override // v.C1996f.c
        public Object d() {
            return this.f17541a;
        }

        @Override // v.C1996f.c
        public ClipDescription getDescription() {
            return this.f17541a.getDescription();
        }

        a(Uri uri, ClipDescription clipDescription, Uri uri2) {
            this.f17541a = new InputContentInfo(uri, clipDescription, uri2);
        }
    }

    private C1996f(c cVar) {
        this.f17540a = cVar;
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: v.f$b */
    private static final class b implements c {

        /* renamed from: a, reason: collision with root package name */
        private final Uri f17542a;

        /* renamed from: b, reason: collision with root package name */
        private final ClipDescription f17543b;

        /* renamed from: c, reason: collision with root package name */
        private final Uri f17544c;

        b(Uri uri, ClipDescription clipDescription, Uri uri2) {
            this.f17542a = uri;
            this.f17543b = clipDescription;
            this.f17544c = uri2;
        }

        @Override // v.C1996f.c
        public Uri a() {
            return this.f17542a;
        }

        @Override // v.C1996f.c
        public Uri c() {
            return this.f17544c;
        }

        @Override // v.C1996f.c
        public Object d() {
            return null;
        }

        @Override // v.C1996f.c
        public ClipDescription getDescription() {
            return this.f17543b;
        }

        @Override // v.C1996f.c
        public void b() {
        }
    }
}
