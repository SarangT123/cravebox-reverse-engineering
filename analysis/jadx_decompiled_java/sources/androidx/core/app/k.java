package androidx.core.app;

import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.Icon;
import android.media.AudioAttributes;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.widget.RemoteViews;
import androidx.core.graphics.drawable.IconCompat;
import com.facebook.react.uimanager.events.PointerEventHelper;
import java.util.ArrayList;
import n.AbstractC1719b;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class k {

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static class a {

        /* renamed from: a, reason: collision with root package name */
        final Bundle f7847a;

        /* renamed from: b, reason: collision with root package name */
        private IconCompat f7848b;

        /* renamed from: c, reason: collision with root package name */
        private final s[] f7849c;

        /* renamed from: d, reason: collision with root package name */
        private final s[] f7850d;

        /* renamed from: e, reason: collision with root package name */
        private boolean f7851e;

        /* renamed from: f, reason: collision with root package name */
        boolean f7852f;

        /* renamed from: g, reason: collision with root package name */
        private final int f7853g;

        /* renamed from: h, reason: collision with root package name */
        private final boolean f7854h;

        /* renamed from: i, reason: collision with root package name */
        public int f7855i;

        /* renamed from: j, reason: collision with root package name */
        public CharSequence f7856j;

        /* renamed from: k, reason: collision with root package name */
        public PendingIntent f7857k;

        /* renamed from: l, reason: collision with root package name */
        private boolean f7858l;

        public a(int i6, CharSequence charSequence, PendingIntent pendingIntent) {
            this(i6 != 0 ? IconCompat.c(null, PointerEventHelper.POINTER_TYPE_UNKNOWN, i6) : null, charSequence, pendingIntent);
        }

        public PendingIntent a() {
            return this.f7857k;
        }

        public boolean b() {
            return this.f7851e;
        }

        public Bundle c() {
            return this.f7847a;
        }

        public IconCompat d() {
            int i6;
            if (this.f7848b == null && (i6 = this.f7855i) != 0) {
                this.f7848b = IconCompat.c(null, PointerEventHelper.POINTER_TYPE_UNKNOWN, i6);
            }
            return this.f7848b;
        }

        public s[] e() {
            return this.f7849c;
        }

        public int f() {
            return this.f7853g;
        }

        public boolean g() {
            return this.f7852f;
        }

        public CharSequence h() {
            return this.f7856j;
        }

        public boolean i() {
            return this.f7858l;
        }

        public boolean j() {
            return this.f7854h;
        }

        public a(IconCompat iconCompat, CharSequence charSequence, PendingIntent pendingIntent) {
            this(iconCompat, charSequence, pendingIntent, new Bundle(), null, null, true, 0, true, false, false);
        }

        a(IconCompat iconCompat, CharSequence charSequence, PendingIntent pendingIntent, Bundle bundle, s[] sVarArr, s[] sVarArr2, boolean z6, int i6, boolean z7, boolean z8, boolean z9) {
            this.f7852f = true;
            this.f7848b = iconCompat;
            if (iconCompat != null && iconCompat.g() == 2) {
                this.f7855i = iconCompat.e();
            }
            this.f7856j = e.d(charSequence);
            this.f7857k = pendingIntent;
            this.f7847a = bundle == null ? new Bundle() : bundle;
            this.f7849c = sVarArr;
            this.f7850d = sVarArr2;
            this.f7851e = z6;
            this.f7853g = i6;
            this.f7852f = z7;
            this.f7854h = z8;
            this.f7858l = z9;
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static class b extends f {

        /* renamed from: e, reason: collision with root package name */
        private IconCompat f7859e;

        /* renamed from: f, reason: collision with root package name */
        private IconCompat f7860f;

        /* renamed from: g, reason: collision with root package name */
        private boolean f7861g;

        /* renamed from: h, reason: collision with root package name */
        private CharSequence f7862h;

        /* renamed from: i, reason: collision with root package name */
        private boolean f7863i;

        /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
        private static class a {
            static void a(Notification.BigPictureStyle bigPictureStyle, Icon icon) {
                bigPictureStyle.bigLargeIcon(icon);
            }
        }

        /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
        /* renamed from: androidx.core.app.k$b$b, reason: collision with other inner class name */
        private static class C0150b {
            static void a(Notification.BigPictureStyle bigPictureStyle, Icon icon) {
                bigPictureStyle.bigPicture(icon);
            }

            static void b(Notification.BigPictureStyle bigPictureStyle, CharSequence charSequence) {
                bigPictureStyle.setContentDescription(charSequence);
            }

            static void c(Notification.BigPictureStyle bigPictureStyle, boolean z6) {
                bigPictureStyle.showBigPictureWhenCollapsed(z6);
            }
        }

        @Override // androidx.core.app.k.f
        public void b(j jVar) {
            Notification.BigPictureStyle bigContentTitle = new Notification.BigPictureStyle(jVar.a()).setBigContentTitle(this.f7913b);
            IconCompat iconCompat = this.f7859e;
            if (iconCompat != null) {
                if (Build.VERSION.SDK_INT >= 31) {
                    C0150b.a(bigContentTitle, this.f7859e.m(jVar instanceof l ? ((l) jVar).f() : null));
                } else if (iconCompat.g() == 1) {
                    bigContentTitle = bigContentTitle.bigPicture(this.f7859e.d());
                }
            }
            if (this.f7861g) {
                if (this.f7860f == null) {
                    bigContentTitle.bigLargeIcon((Bitmap) null);
                } else {
                    a.a(bigContentTitle, this.f7860f.m(jVar instanceof l ? ((l) jVar).f() : null));
                }
            }
            if (this.f7915d) {
                bigContentTitle.setSummaryText(this.f7914c);
            }
            if (Build.VERSION.SDK_INT >= 31) {
                C0150b.c(bigContentTitle, this.f7863i);
                C0150b.b(bigContentTitle, this.f7862h);
            }
        }

        @Override // androidx.core.app.k.f
        protected String c() {
            return "androidx.core.app.NotificationCompat$BigPictureStyle";
        }

        public b h(Bitmap bitmap) {
            this.f7860f = bitmap == null ? null : IconCompat.b(bitmap);
            this.f7861g = true;
            return this;
        }

        public b i(Bitmap bitmap) {
            this.f7859e = bitmap == null ? null : IconCompat.b(bitmap);
            return this;
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static class c extends f {

        /* renamed from: e, reason: collision with root package name */
        private CharSequence f7864e;

        @Override // androidx.core.app.k.f
        public void a(Bundle bundle) {
            super.a(bundle);
        }

        @Override // androidx.core.app.k.f
        public void b(j jVar) {
            Notification.BigTextStyle bigTextStyleBigText = new Notification.BigTextStyle(jVar.a()).setBigContentTitle(this.f7913b).bigText(this.f7864e);
            if (this.f7915d) {
                bigTextStyleBigText.setSummaryText(this.f7914c);
            }
        }

        @Override // androidx.core.app.k.f
        protected String c() {
            return "androidx.core.app.NotificationCompat$BigTextStyle";
        }

        public c h(CharSequence charSequence) {
            this.f7864e = e.d(charSequence);
            return this;
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class d {
        public static Notification.BubbleMetadata a(d dVar) {
            return null;
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static abstract class f {

        /* renamed from: a, reason: collision with root package name */
        protected e f7912a;

        /* renamed from: b, reason: collision with root package name */
        CharSequence f7913b;

        /* renamed from: c, reason: collision with root package name */
        CharSequence f7914c;

        /* renamed from: d, reason: collision with root package name */
        boolean f7915d = false;

        public void a(Bundle bundle) {
            if (this.f7915d) {
                bundle.putCharSequence("android.summaryText", this.f7914c);
            }
            CharSequence charSequence = this.f7913b;
            if (charSequence != null) {
                bundle.putCharSequence("android.title.big", charSequence);
            }
            String strC = c();
            if (strC != null) {
                bundle.putString("androidx.core.app.extra.COMPAT_TEMPLATE", strC);
            }
        }

        public abstract void b(j jVar);

        protected abstract String c();

        public RemoteViews d(j jVar) {
            return null;
        }

        public RemoteViews e(j jVar) {
            return null;
        }

        public RemoteViews f(j jVar) {
            return null;
        }

        public void g(e eVar) {
            if (this.f7912a != eVar) {
                this.f7912a = eVar;
                if (eVar != null) {
                    eVar.v(this);
                }
            }
        }
    }

    public static Bundle a(Notification notification) {
        return notification.extras;
    }

    public static Bitmap b(Context context, Bitmap bitmap) throws Resources.NotFoundException {
        if (bitmap == null || Build.VERSION.SDK_INT >= 27) {
            return bitmap;
        }
        Resources resources = context.getResources();
        int dimensionPixelSize = resources.getDimensionPixelSize(AbstractC1719b.f16540b);
        int dimensionPixelSize2 = resources.getDimensionPixelSize(AbstractC1719b.f16539a);
        if (bitmap.getWidth() <= dimensionPixelSize && bitmap.getHeight() <= dimensionPixelSize2) {
            return bitmap;
        }
        double dMin = Math.min(dimensionPixelSize / Math.max(1, bitmap.getWidth()), dimensionPixelSize2 / Math.max(1, bitmap.getHeight()));
        return Bitmap.createScaledBitmap(bitmap, (int) Math.ceil(bitmap.getWidth() * dMin), (int) Math.ceil(bitmap.getHeight() * dMin), true);
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static class e {

        /* renamed from: A, reason: collision with root package name */
        boolean f7865A;

        /* renamed from: B, reason: collision with root package name */
        boolean f7866B;

        /* renamed from: C, reason: collision with root package name */
        String f7867C;

        /* renamed from: D, reason: collision with root package name */
        Bundle f7868D;

        /* renamed from: E, reason: collision with root package name */
        int f7869E;

        /* renamed from: F, reason: collision with root package name */
        int f7870F;

        /* renamed from: G, reason: collision with root package name */
        Notification f7871G;

        /* renamed from: H, reason: collision with root package name */
        RemoteViews f7872H;

        /* renamed from: I, reason: collision with root package name */
        RemoteViews f7873I;

        /* renamed from: J, reason: collision with root package name */
        RemoteViews f7874J;

        /* renamed from: K, reason: collision with root package name */
        String f7875K;

        /* renamed from: L, reason: collision with root package name */
        int f7876L;

        /* renamed from: M, reason: collision with root package name */
        String f7877M;

        /* renamed from: N, reason: collision with root package name */
        long f7878N;

        /* renamed from: O, reason: collision with root package name */
        int f7879O;

        /* renamed from: P, reason: collision with root package name */
        int f7880P;

        /* renamed from: Q, reason: collision with root package name */
        boolean f7881Q;

        /* renamed from: R, reason: collision with root package name */
        Notification f7882R;

        /* renamed from: S, reason: collision with root package name */
        boolean f7883S;

        /* renamed from: T, reason: collision with root package name */
        Object f7884T;

        /* renamed from: U, reason: collision with root package name */
        public ArrayList f7885U;

        /* renamed from: a, reason: collision with root package name */
        public Context f7886a;

        /* renamed from: b, reason: collision with root package name */
        public ArrayList f7887b;

        /* renamed from: c, reason: collision with root package name */
        public ArrayList f7888c;

        /* renamed from: d, reason: collision with root package name */
        ArrayList f7889d;

        /* renamed from: e, reason: collision with root package name */
        CharSequence f7890e;

        /* renamed from: f, reason: collision with root package name */
        CharSequence f7891f;

        /* renamed from: g, reason: collision with root package name */
        PendingIntent f7892g;

        /* renamed from: h, reason: collision with root package name */
        PendingIntent f7893h;

        /* renamed from: i, reason: collision with root package name */
        RemoteViews f7894i;

        /* renamed from: j, reason: collision with root package name */
        IconCompat f7895j;

        /* renamed from: k, reason: collision with root package name */
        CharSequence f7896k;

        /* renamed from: l, reason: collision with root package name */
        int f7897l;

        /* renamed from: m, reason: collision with root package name */
        int f7898m;

        /* renamed from: n, reason: collision with root package name */
        boolean f7899n;

        /* renamed from: o, reason: collision with root package name */
        boolean f7900o;

        /* renamed from: p, reason: collision with root package name */
        f f7901p;

        /* renamed from: q, reason: collision with root package name */
        CharSequence f7902q;

        /* renamed from: r, reason: collision with root package name */
        CharSequence f7903r;

        /* renamed from: s, reason: collision with root package name */
        CharSequence[] f7904s;

        /* renamed from: t, reason: collision with root package name */
        int f7905t;

        /* renamed from: u, reason: collision with root package name */
        int f7906u;

        /* renamed from: v, reason: collision with root package name */
        boolean f7907v;

        /* renamed from: w, reason: collision with root package name */
        String f7908w;

        /* renamed from: x, reason: collision with root package name */
        boolean f7909x;

        /* renamed from: y, reason: collision with root package name */
        String f7910y;

        /* renamed from: z, reason: collision with root package name */
        boolean f7911z;

        /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
        static class a {
            static AudioAttributes a(AudioAttributes.Builder builder) {
                return builder.build();
            }

            static AudioAttributes.Builder b() {
                return new AudioAttributes.Builder();
            }

            static AudioAttributes.Builder c(AudioAttributes.Builder builder, int i6) {
                return builder.setContentType(i6);
            }

            static AudioAttributes.Builder d(AudioAttributes.Builder builder, int i6) {
                return builder.setLegacyStreamType(i6);
            }

            static AudioAttributes.Builder e(AudioAttributes.Builder builder, int i6) {
                return builder.setUsage(i6);
            }
        }

        public e(Context context, String str) {
            this.f7887b = new ArrayList();
            this.f7888c = new ArrayList();
            this.f7889d = new ArrayList();
            this.f7899n = true;
            this.f7911z = false;
            this.f7869E = 0;
            this.f7870F = 0;
            this.f7876L = 0;
            this.f7879O = 0;
            this.f7880P = 0;
            Notification notification = new Notification();
            this.f7882R = notification;
            this.f7886a = context;
            this.f7875K = str;
            notification.when = System.currentTimeMillis();
            this.f7882R.audioStreamType = -1;
            this.f7898m = 0;
            this.f7885U = new ArrayList();
            this.f7881Q = true;
        }

        protected static CharSequence d(CharSequence charSequence) {
            return (charSequence != null && charSequence.length() > 5120) ? charSequence.subSequence(0, 5120) : charSequence;
        }

        private void m(int i6, boolean z6) {
            if (z6) {
                Notification notification = this.f7882R;
                notification.flags = i6 | notification.flags;
            } else {
                Notification notification2 = this.f7882R;
                notification2.flags = (~i6) & notification2.flags;
            }
        }

        public e a(int i6, CharSequence charSequence, PendingIntent pendingIntent) {
            this.f7887b.add(new a(i6, charSequence, pendingIntent));
            return this;
        }

        public Notification b() {
            return new l(this).c();
        }

        public Bundle c() {
            if (this.f7868D == null) {
                this.f7868D = new Bundle();
            }
            return this.f7868D;
        }

        public e e(boolean z6) {
            m(16, z6);
            return this;
        }

        public e f(String str) {
            this.f7875K = str;
            return this;
        }

        public e g(int i6) {
            this.f7869E = i6;
            return this;
        }

        public e h(PendingIntent pendingIntent) {
            this.f7892g = pendingIntent;
            return this;
        }

        public e i(CharSequence charSequence) {
            this.f7891f = d(charSequence);
            return this;
        }

        public e j(CharSequence charSequence) {
            this.f7890e = d(charSequence);
            return this;
        }

        public e k(int i6) {
            Notification notification = this.f7882R;
            notification.defaults = i6;
            if ((i6 & 4) != 0) {
                notification.flags |= 1;
            }
            return this;
        }

        public e l(PendingIntent pendingIntent) {
            this.f7882R.deleteIntent = pendingIntent;
            return this;
        }

        public e n(Bitmap bitmap) {
            this.f7895j = bitmap == null ? null : IconCompat.b(k.b(this.f7886a, bitmap));
            return this;
        }

        public e o(int i6, int i7, int i8) {
            Notification notification = this.f7882R;
            notification.ledARGB = i6;
            notification.ledOnMS = i7;
            notification.ledOffMS = i8;
            notification.flags = ((i7 == 0 || i8 == 0) ? 0 : 1) | (notification.flags & (-2));
            return this;
        }

        public e p(boolean z6) {
            this.f7911z = z6;
            return this;
        }

        public e q(int i6) {
            this.f7897l = i6;
            return this;
        }

        public e r(int i6) {
            this.f7898m = i6;
            return this;
        }

        public e s(boolean z6) {
            this.f7899n = z6;
            return this;
        }

        public e t(int i6) {
            this.f7882R.icon = i6;
            return this;
        }

        public e u(Uri uri) {
            Notification notification = this.f7882R;
            notification.sound = uri;
            notification.audioStreamType = -1;
            AudioAttributes.Builder builderE = a.e(a.c(a.b(), 4), 5);
            this.f7882R.audioAttributes = a.a(builderE);
            return this;
        }

        public e v(f fVar) {
            if (this.f7901p != fVar) {
                this.f7901p = fVar;
                if (fVar != null) {
                    fVar.g(this);
                }
            }
            return this;
        }

        public e w(CharSequence charSequence) {
            this.f7882R.tickerText = d(charSequence);
            return this;
        }

        public e x(long[] jArr) {
            this.f7882R.vibrate = jArr;
            return this;
        }

        public e y(int i6) {
            this.f7870F = i6;
            return this;
        }

        public e z(long j6) {
            this.f7882R.when = j6;
            return this;
        }

        public e(Context context) {
            this(context, null);
        }
    }
}
