package androidx.core.app;

import android.app.Notification;
import android.app.PendingIntent;
import android.app.Person;
import android.app.RemoteInput;
import android.content.Context;
import android.content.LocusId;
import android.graphics.drawable.Icon;
import android.media.AudioAttributes;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.RemoteViews;
import androidx.appcompat.app.y;
import androidx.core.app.k;
import androidx.core.graphics.drawable.IconCompat;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import m.C1680b;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
class l implements j {

    /* renamed from: a, reason: collision with root package name */
    private final Context f7916a;

    /* renamed from: b, reason: collision with root package name */
    private final Notification.Builder f7917b;

    /* renamed from: c, reason: collision with root package name */
    private final k.e f7918c;

    /* renamed from: d, reason: collision with root package name */
    private RemoteViews f7919d;

    /* renamed from: e, reason: collision with root package name */
    private RemoteViews f7920e;

    /* renamed from: f, reason: collision with root package name */
    private final List f7921f = new ArrayList();

    /* renamed from: g, reason: collision with root package name */
    private final Bundle f7922g = new Bundle();

    /* renamed from: h, reason: collision with root package name */
    private int f7923h;

    /* renamed from: i, reason: collision with root package name */
    private RemoteViews f7924i;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static class a {
        static Notification.Builder a(Notification.Builder builder, Notification.Action action) {
            return builder.addAction(action);
        }

        static Notification.Action.Builder b(Notification.Action.Builder builder, Bundle bundle) {
            return builder.addExtras(bundle);
        }

        static Notification.Action.Builder c(Notification.Action.Builder builder, RemoteInput remoteInput) {
            return builder.addRemoteInput(remoteInput);
        }

        static Notification.Action d(Notification.Action.Builder builder) {
            return builder.build();
        }

        static Notification.Action.Builder e(int i6, CharSequence charSequence, PendingIntent pendingIntent) {
            return new Notification.Action.Builder(i6, charSequence, pendingIntent);
        }

        static String f(Notification notification) {
            return notification.getGroup();
        }

        static Notification.Builder g(Notification.Builder builder, String str) {
            return builder.setGroup(str);
        }

        static Notification.Builder h(Notification.Builder builder, boolean z6) {
            return builder.setGroupSummary(z6);
        }

        static Notification.Builder i(Notification.Builder builder, boolean z6) {
            return builder.setLocalOnly(z6);
        }

        static Notification.Builder j(Notification.Builder builder, String str) {
            return builder.setSortKey(str);
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static class b {
        static Notification.Builder a(Notification.Builder builder, String str) {
            return builder.addPerson(str);
        }

        static Notification.Builder b(Notification.Builder builder, String str) {
            return builder.setCategory(str);
        }

        static Notification.Builder c(Notification.Builder builder, int i6) {
            return builder.setColor(i6);
        }

        static Notification.Builder d(Notification.Builder builder, Notification notification) {
            return builder.setPublicVersion(notification);
        }

        static Notification.Builder e(Notification.Builder builder, Uri uri, Object obj) {
            return builder.setSound(uri, (AudioAttributes) obj);
        }

        static Notification.Builder f(Notification.Builder builder, int i6) {
            return builder.setVisibility(i6);
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static class c {
        static Notification.Action.Builder a(Icon icon, CharSequence charSequence, PendingIntent pendingIntent) {
            return new Notification.Action.Builder(icon, charSequence, pendingIntent);
        }

        static Notification.Builder b(Notification.Builder builder, Icon icon) {
            return builder.setLargeIcon(icon);
        }

        static Notification.Builder c(Notification.Builder builder, Object obj) {
            return builder.setSmallIcon((Icon) obj);
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static class d {
        static Notification.Action.Builder a(Notification.Action.Builder builder, boolean z6) {
            return builder.setAllowGeneratedReplies(z6);
        }

        static Notification.Builder b(Notification.Builder builder, RemoteViews remoteViews) {
            return builder.setCustomBigContentView(remoteViews);
        }

        static Notification.Builder c(Notification.Builder builder, RemoteViews remoteViews) {
            return builder.setCustomContentView(remoteViews);
        }

        static Notification.Builder d(Notification.Builder builder, RemoteViews remoteViews) {
            return builder.setCustomHeadsUpContentView(remoteViews);
        }

        static Notification.Builder e(Notification.Builder builder, CharSequence[] charSequenceArr) {
            return builder.setRemoteInputHistory(charSequenceArr);
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static class e {
        static Notification.Builder a(Context context, String str) {
            return new Notification.Builder(context, str);
        }

        static Notification.Builder b(Notification.Builder builder, int i6) {
            return builder.setBadgeIconType(i6);
        }

        static Notification.Builder c(Notification.Builder builder, boolean z6) {
            return builder.setColorized(z6);
        }

        static Notification.Builder d(Notification.Builder builder, int i6) {
            return builder.setGroupAlertBehavior(i6);
        }

        static Notification.Builder e(Notification.Builder builder, CharSequence charSequence) {
            return builder.setSettingsText(charSequence);
        }

        static Notification.Builder f(Notification.Builder builder, String str) {
            return builder.setShortcutId(str);
        }

        static Notification.Builder g(Notification.Builder builder, long j6) {
            return builder.setTimeoutAfter(j6);
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static class f {
        static Notification.Builder a(Notification.Builder builder, Person person) {
            return builder.addPerson(person);
        }

        static Notification.Action.Builder b(Notification.Action.Builder builder, int i6) {
            return builder.setSemanticAction(i6);
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static class g {
        static Notification.Builder a(Notification.Builder builder, boolean z6) {
            return builder.setAllowSystemGeneratedContextualActions(z6);
        }

        static Notification.Builder b(Notification.Builder builder, Notification.BubbleMetadata bubbleMetadata) {
            return builder.setBubbleMetadata(bubbleMetadata);
        }

        static Notification.Action.Builder c(Notification.Action.Builder builder, boolean z6) {
            return builder.setContextual(z6);
        }

        static Notification.Builder d(Notification.Builder builder, Object obj) {
            return builder.setLocusId((LocusId) obj);
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static class h {
        static Notification.Action.Builder a(Notification.Action.Builder builder, boolean z6) {
            return builder.setAuthenticationRequired(z6);
        }

        static Notification.Builder b(Notification.Builder builder, int i6) {
            return builder.setForegroundServiceBehavior(i6);
        }
    }

    l(k.e eVar) {
        int i6;
        this.f7918c = eVar;
        Context context = eVar.f7886a;
        this.f7916a = context;
        if (Build.VERSION.SDK_INT >= 26) {
            this.f7917b = e.a(context, eVar.f7875K);
        } else {
            this.f7917b = new Notification.Builder(eVar.f7886a);
        }
        Notification notification = eVar.f7882R;
        this.f7917b.setWhen(notification.when).setSmallIcon(notification.icon, notification.iconLevel).setContent(notification.contentView).setTicker(notification.tickerText, eVar.f7894i).setVibrate(notification.vibrate).setLights(notification.ledARGB, notification.ledOnMS, notification.ledOffMS).setOngoing((notification.flags & 2) != 0).setOnlyAlertOnce((notification.flags & 8) != 0).setAutoCancel((notification.flags & 16) != 0).setDefaults(notification.defaults).setContentTitle(eVar.f7890e).setContentText(eVar.f7891f).setContentInfo(eVar.f7896k).setContentIntent(eVar.f7892g).setDeleteIntent(notification.deleteIntent).setFullScreenIntent(eVar.f7893h, (notification.flags & IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT) != 0).setNumber(eVar.f7897l).setProgress(eVar.f7905t, eVar.f7906u, eVar.f7907v);
        Notification.Builder builder = this.f7917b;
        IconCompat iconCompat = eVar.f7895j;
        c.b(builder, iconCompat == null ? null : iconCompat.m(context));
        this.f7917b.setSubText(eVar.f7902q).setUsesChronometer(eVar.f7900o).setPriority(eVar.f7898m);
        ArrayList arrayList = eVar.f7887b;
        int size = arrayList.size();
        int i7 = 0;
        while (i7 < size) {
            Object obj = arrayList.get(i7);
            i7++;
            b((k.a) obj);
        }
        Bundle bundle = eVar.f7868D;
        if (bundle != null) {
            this.f7922g.putAll(bundle);
        }
        int i8 = Build.VERSION.SDK_INT;
        this.f7919d = eVar.f7872H;
        this.f7920e = eVar.f7873I;
        this.f7917b.setShowWhen(eVar.f7899n);
        a.i(this.f7917b, eVar.f7911z);
        a.g(this.f7917b, eVar.f7908w);
        a.j(this.f7917b, eVar.f7910y);
        a.h(this.f7917b, eVar.f7909x);
        this.f7923h = eVar.f7879O;
        b.b(this.f7917b, eVar.f7867C);
        b.c(this.f7917b, eVar.f7869E);
        b.f(this.f7917b, eVar.f7870F);
        b.d(this.f7917b, eVar.f7871G);
        b.e(this.f7917b, notification.sound, notification.audioAttributes);
        List listE = i8 < 28 ? e(g(eVar.f7888c), eVar.f7885U) : eVar.f7885U;
        if (listE != null && !listE.isEmpty()) {
            Iterator it = listE.iterator();
            while (it.hasNext()) {
                b.a(this.f7917b, (String) it.next());
            }
        }
        this.f7924i = eVar.f7874J;
        if (eVar.f7889d.size() > 0) {
            Bundle bundle2 = eVar.c().getBundle("android.car.EXTENSIONS");
            bundle2 = bundle2 == null ? new Bundle() : bundle2;
            Bundle bundle3 = new Bundle(bundle2);
            Bundle bundle4 = new Bundle();
            for (int i9 = 0; i9 < eVar.f7889d.size(); i9++) {
                bundle4.putBundle(Integer.toString(i9), m.a((k.a) eVar.f7889d.get(i9)));
            }
            bundle2.putBundle("invisible_actions", bundle4);
            bundle3.putBundle("invisible_actions", bundle4);
            eVar.c().putBundle("android.car.EXTENSIONS", bundle2);
            this.f7922g.putBundle("android.car.EXTENSIONS", bundle3);
        }
        int i10 = Build.VERSION.SDK_INT;
        Object obj2 = eVar.f7884T;
        if (obj2 != null) {
            c.c(this.f7917b, obj2);
        }
        this.f7917b.setExtras(eVar.f7868D);
        d.e(this.f7917b, eVar.f7904s);
        RemoteViews remoteViews = eVar.f7872H;
        if (remoteViews != null) {
            d.c(this.f7917b, remoteViews);
        }
        RemoteViews remoteViews2 = eVar.f7873I;
        if (remoteViews2 != null) {
            d.b(this.f7917b, remoteViews2);
        }
        RemoteViews remoteViews3 = eVar.f7874J;
        if (remoteViews3 != null) {
            d.d(this.f7917b, remoteViews3);
        }
        if (i10 >= 26) {
            e.b(this.f7917b, eVar.f7876L);
            e.e(this.f7917b, eVar.f7903r);
            e.f(this.f7917b, eVar.f7877M);
            e.g(this.f7917b, eVar.f7878N);
            e.d(this.f7917b, eVar.f7879O);
            if (eVar.f7866B) {
                e.c(this.f7917b, eVar.f7865A);
            }
            if (!TextUtils.isEmpty(eVar.f7875K)) {
                this.f7917b.setSound(null).setDefaults(0).setLights(0, 0, 0).setVibrate(null);
            }
        }
        if (i10 >= 28) {
            Iterator it2 = eVar.f7888c.iterator();
            if (it2.hasNext()) {
                y.a(it2.next());
                throw null;
            }
        }
        if (i10 >= 29) {
            g.a(this.f7917b, eVar.f7881Q);
            g.b(this.f7917b, k.d.a(null));
        }
        if (i10 >= 31 && (i6 = eVar.f7880P) != 0) {
            h.b(this.f7917b, i6);
        }
        if (eVar.f7883S) {
            if (this.f7918c.f7909x) {
                this.f7923h = 2;
            } else {
                this.f7923h = 1;
            }
            this.f7917b.setVibrate(null);
            this.f7917b.setSound(null);
            int i11 = notification.defaults & (-4);
            notification.defaults = i11;
            this.f7917b.setDefaults(i11);
            if (i10 >= 26) {
                if (TextUtils.isEmpty(this.f7918c.f7908w)) {
                    a.g(this.f7917b, "silent");
                }
                e.d(this.f7917b, this.f7923h);
            }
        }
    }

    private void b(k.a aVar) {
        IconCompat iconCompatD = aVar.d();
        Notification.Action.Builder builderA = c.a(iconCompatD != null ? iconCompatD.l() : null, aVar.h(), aVar.a());
        if (aVar.e() != null) {
            for (RemoteInput remoteInput : s.b(aVar.e())) {
                a.c(builderA, remoteInput);
            }
        }
        Bundle bundle = aVar.c() != null ? new Bundle(aVar.c()) : new Bundle();
        bundle.putBoolean("android.support.allowGeneratedReplies", aVar.b());
        int i6 = Build.VERSION.SDK_INT;
        d.a(builderA, aVar.b());
        bundle.putInt("android.support.action.semanticAction", aVar.f());
        if (i6 >= 28) {
            f.b(builderA, aVar.f());
        }
        if (i6 >= 29) {
            g.c(builderA, aVar.j());
        }
        if (i6 >= 31) {
            h.a(builderA, aVar.i());
        }
        bundle.putBoolean("android.support.action.showsUserInterface", aVar.g());
        a.b(builderA, bundle);
        a.a(this.f7917b, a.d(builderA));
    }

    private static List e(List list, List list2) {
        if (list == null) {
            return list2;
        }
        if (list2 == null) {
            return list;
        }
        C1680b c1680b = new C1680b(list.size() + list2.size());
        c1680b.addAll(list);
        c1680b.addAll(list2);
        return new ArrayList(c1680b);
    }

    private static List g(List list) {
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        if (!it.hasNext()) {
            return arrayList;
        }
        y.a(it.next());
        throw null;
    }

    private void h(Notification notification) {
        notification.sound = null;
        notification.vibrate = null;
        notification.defaults &= -4;
    }

    @Override // androidx.core.app.j
    public Notification.Builder a() {
        return this.f7917b;
    }

    public Notification c() {
        Bundle bundleA;
        RemoteViews remoteViewsF;
        RemoteViews remoteViewsD;
        k.f fVar = this.f7918c.f7901p;
        if (fVar != null) {
            fVar.b(this);
        }
        RemoteViews remoteViewsE = fVar != null ? fVar.e(this) : null;
        Notification notificationD = d();
        if (remoteViewsE != null) {
            notificationD.contentView = remoteViewsE;
        } else {
            RemoteViews remoteViews = this.f7918c.f7872H;
            if (remoteViews != null) {
                notificationD.contentView = remoteViews;
            }
        }
        if (fVar != null && (remoteViewsD = fVar.d(this)) != null) {
            notificationD.bigContentView = remoteViewsD;
        }
        if (fVar != null && (remoteViewsF = this.f7918c.f7901p.f(this)) != null) {
            notificationD.headsUpContentView = remoteViewsF;
        }
        if (fVar != null && (bundleA = k.a(notificationD)) != null) {
            fVar.a(bundleA);
        }
        return notificationD;
    }

    protected Notification d() {
        if (Build.VERSION.SDK_INT >= 26) {
            return this.f7917b.build();
        }
        Notification notificationBuild = this.f7917b.build();
        if (this.f7923h != 0) {
            if (a.f(notificationBuild) != null && (notificationBuild.flags & IntBufferBatchMountItem.INSTRUCTION_UPDATE_PADDING) != 0 && this.f7923h == 2) {
                h(notificationBuild);
            }
            if (a.f(notificationBuild) != null && (notificationBuild.flags & IntBufferBatchMountItem.INSTRUCTION_UPDATE_PADDING) == 0 && this.f7923h == 1) {
                h(notificationBuild);
            }
        }
        return notificationBuild;
    }

    Context f() {
        return this.f7916a;
    }
}
