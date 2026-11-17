package androidx.core.view;

import android.content.ClipData;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.view.ContentInfo;
import com.facebook.react.uimanager.events.PointerEventHelper;
import java.util.Objects;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: androidx.core.view.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0552d {

    /* renamed from: a, reason: collision with root package name */
    private final f f8124a;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: androidx.core.view.d$a */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        private final c f8125a;

        public a(ClipData clipData, int i6) {
            if (Build.VERSION.SDK_INT >= 31) {
                this.f8125a = new b(clipData, i6);
            } else {
                this.f8125a = new C0162d(clipData, i6);
            }
        }

        public C0552d a() {
            return this.f8125a.build();
        }

        public a b(Bundle bundle) {
            this.f8125a.setExtras(bundle);
            return this;
        }

        public a c(int i6) {
            this.f8125a.b(i6);
            return this;
        }

        public a d(Uri uri) {
            this.f8125a.a(uri);
            return this;
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: androidx.core.view.d$b */
    private static final class b implements c {

        /* renamed from: a, reason: collision with root package name */
        private final ContentInfo.Builder f8126a;

        b(ClipData clipData, int i6) {
            this.f8126a = AbstractC0558g.a(clipData, i6);
        }

        @Override // androidx.core.view.C0552d.c
        public void a(Uri uri) {
            this.f8126a.setLinkUri(uri);
        }

        @Override // androidx.core.view.C0552d.c
        public void b(int i6) {
            this.f8126a.setFlags(i6);
        }

        @Override // androidx.core.view.C0552d.c
        public C0552d build() {
            return new C0552d(new e(this.f8126a.build()));
        }

        @Override // androidx.core.view.C0552d.c
        public void setExtras(Bundle bundle) {
            this.f8126a.setExtras(bundle);
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: androidx.core.view.d$c */
    private interface c {
        void a(Uri uri);

        void b(int i6);

        C0552d build();

        void setExtras(Bundle bundle);
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: androidx.core.view.d$d, reason: collision with other inner class name */
    private static final class C0162d implements c {

        /* renamed from: a, reason: collision with root package name */
        ClipData f8127a;

        /* renamed from: b, reason: collision with root package name */
        int f8128b;

        /* renamed from: c, reason: collision with root package name */
        int f8129c;

        /* renamed from: d, reason: collision with root package name */
        Uri f8130d;

        /* renamed from: e, reason: collision with root package name */
        Bundle f8131e;

        C0162d(ClipData clipData, int i6) {
            this.f8127a = clipData;
            this.f8128b = i6;
        }

        @Override // androidx.core.view.C0552d.c
        public void a(Uri uri) {
            this.f8130d = uri;
        }

        @Override // androidx.core.view.C0552d.c
        public void b(int i6) {
            this.f8129c = i6;
        }

        @Override // androidx.core.view.C0552d.c
        public C0552d build() {
            return new C0552d(new g(this));
        }

        @Override // androidx.core.view.C0552d.c
        public void setExtras(Bundle bundle) {
            this.f8131e = bundle;
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: androidx.core.view.d$e */
    private static final class e implements f {

        /* renamed from: a, reason: collision with root package name */
        private final ContentInfo f8132a;

        e(ContentInfo contentInfo) {
            this.f8132a = AbstractC0550c.a(r.f.f(contentInfo));
        }

        @Override // androidx.core.view.C0552d.f
        public int a() {
            return this.f8132a.getSource();
        }

        @Override // androidx.core.view.C0552d.f
        public ClipData b() {
            return this.f8132a.getClip();
        }

        @Override // androidx.core.view.C0552d.f
        public int c() {
            return this.f8132a.getFlags();
        }

        @Override // androidx.core.view.C0552d.f
        public ContentInfo d() {
            return this.f8132a;
        }

        public String toString() {
            return "ContentInfoCompat{" + this.f8132a + "}";
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: androidx.core.view.d$f */
    private interface f {
        int a();

        ClipData b();

        int c();

        ContentInfo d();
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: androidx.core.view.d$g */
    private static final class g implements f {

        /* renamed from: a, reason: collision with root package name */
        private final ClipData f8133a;

        /* renamed from: b, reason: collision with root package name */
        private final int f8134b;

        /* renamed from: c, reason: collision with root package name */
        private final int f8135c;

        /* renamed from: d, reason: collision with root package name */
        private final Uri f8136d;

        /* renamed from: e, reason: collision with root package name */
        private final Bundle f8137e;

        g(C0162d c0162d) {
            this.f8133a = (ClipData) r.f.f(c0162d.f8127a);
            this.f8134b = r.f.b(c0162d.f8128b, 0, 5, "source");
            this.f8135c = r.f.e(c0162d.f8129c, 1);
            this.f8136d = c0162d.f8130d;
            this.f8137e = c0162d.f8131e;
        }

        @Override // androidx.core.view.C0552d.f
        public int a() {
            return this.f8134b;
        }

        @Override // androidx.core.view.C0552d.f
        public ClipData b() {
            return this.f8133a;
        }

        @Override // androidx.core.view.C0552d.f
        public int c() {
            return this.f8135c;
        }

        @Override // androidx.core.view.C0552d.f
        public ContentInfo d() {
            return null;
        }

        public String toString() {
            String str;
            StringBuilder sb = new StringBuilder();
            sb.append("ContentInfoCompat{clip=");
            sb.append(this.f8133a.getDescription());
            sb.append(", source=");
            sb.append(C0552d.e(this.f8134b));
            sb.append(", flags=");
            sb.append(C0552d.a(this.f8135c));
            Uri uri = this.f8136d;
            String str2 = PointerEventHelper.POINTER_TYPE_UNKNOWN;
            if (uri == null) {
                str = PointerEventHelper.POINTER_TYPE_UNKNOWN;
            } else {
                str = ", hasLinkUri(" + this.f8136d.toString().length() + ")";
            }
            sb.append(str);
            if (this.f8137e != null) {
                str2 = ", hasExtras";
            }
            sb.append(str2);
            sb.append("}");
            return sb.toString();
        }
    }

    C0552d(f fVar) {
        this.f8124a = fVar;
    }

    static String a(int i6) {
        return (i6 & 1) != 0 ? "FLAG_CONVERT_TO_PLAIN_TEXT" : String.valueOf(i6);
    }

    static String e(int i6) {
        return i6 != 0 ? i6 != 1 ? i6 != 2 ? i6 != 3 ? i6 != 4 ? i6 != 5 ? String.valueOf(i6) : "SOURCE_PROCESS_TEXT" : "SOURCE_AUTOFILL" : "SOURCE_DRAG_AND_DROP" : "SOURCE_INPUT_METHOD" : "SOURCE_CLIPBOARD" : "SOURCE_APP";
    }

    public static C0552d g(ContentInfo contentInfo) {
        return new C0552d(new e(contentInfo));
    }

    public ClipData b() {
        return this.f8124a.b();
    }

    public int c() {
        return this.f8124a.c();
    }

    public int d() {
        return this.f8124a.a();
    }

    public ContentInfo f() {
        ContentInfo contentInfoD = this.f8124a.d();
        Objects.requireNonNull(contentInfoD);
        return AbstractC0550c.a(contentInfoD);
    }

    public String toString() {
        return this.f8124a.toString();
    }
}
