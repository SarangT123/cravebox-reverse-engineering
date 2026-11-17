package com.google.firebase.analytics.connector.internal;

import D2.i;
import D2.k;
import android.os.Bundle;
import u2.y;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class b {

    /* renamed from: a, reason: collision with root package name */
    private static final k f13520a = k.w("_in", "_xa", "_xu", "_aq", "_aa", "_ai", "_ac", "campaign_details", "_ug", "_iapx", "_exp_set", "_exp_clear", "_exp_activate", "_exp_timeout", "_exp_expire");

    /* renamed from: b, reason: collision with root package name */
    private static final i f13521b = i.w("_e", "_f", "_iap", "_s", "_au", "_ui", "_cd");

    /* renamed from: c, reason: collision with root package name */
    private static final i f13522c = i.v("auto", "app", "am");

    /* renamed from: d, reason: collision with root package name */
    private static final i f13523d = i.t("_r", "_dbg");

    /* renamed from: e, reason: collision with root package name */
    private static final i f13524e = new i.a().e(y.f17478a).e(y.f17479b).f();

    /* renamed from: f, reason: collision with root package name */
    private static final i f13525f = i.t("^_ltv_[A-Z]{3}$", "^_cc[1-5]{1}$");

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ int f13526g = 0;

    public static boolean a(String str) {
        return !f13522c.contains(str);
    }

    public static boolean b(String str, Bundle bundle) {
        if (f13521b.contains(str)) {
            return false;
        }
        if (bundle == null) {
            return true;
        }
        i iVar = f13523d;
        int size = iVar.size();
        int i6 = 0;
        while (i6 < size) {
            boolean zContainsKey = bundle.containsKey((String) iVar.get(i6));
            i6++;
            if (zContainsKey) {
                return false;
            }
        }
        return true;
    }

    public static boolean c(String str) {
        return !f13520a.contains(str);
    }

    public static boolean d(String str, String str2) {
        if ("_ce1".equals(str2) || "_ce2".equals(str2)) {
            return str.equals("fcm") || str.equals("frc");
        }
        if ("_ln".equals(str2)) {
            return str.equals("fcm") || str.equals("fiam");
        }
        if (f13524e.contains(str2)) {
            return false;
        }
        i iVar = f13525f;
        int size = iVar.size();
        int i6 = 0;
        while (i6 < size) {
            boolean zMatches = str2.matches((String) iVar.get(i6));
            i6++;
            if (zMatches) {
                return false;
            }
        }
        return true;
    }

    public static boolean e(String str, String str2, Bundle bundle) {
        if (!"_cmp".equals(str2)) {
            return true;
        }
        if (!a(str) || bundle == null) {
            return false;
        }
        i iVar = f13523d;
        int size = iVar.size();
        int i6 = 0;
        while (i6 < size) {
            boolean zContainsKey = bundle.containsKey((String) iVar.get(i6));
            i6++;
            if (zContainsKey) {
                return false;
            }
        }
        int iHashCode = str.hashCode();
        if (iHashCode != 101200) {
            if (iHashCode != 101230) {
                if (iHashCode == 3142703 && str.equals("fiam")) {
                    bundle.putString("_cis", "fiam_integration");
                    return true;
                }
            } else if (str.equals("fdl")) {
                bundle.putString("_cis", "fdl_integration");
                return true;
            }
        } else if (str.equals("fcm")) {
            bundle.putString("_cis", "fcm_integration");
            return true;
        }
        return false;
    }
}
