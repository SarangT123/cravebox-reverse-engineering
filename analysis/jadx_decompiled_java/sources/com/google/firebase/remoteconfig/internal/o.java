package com.google.firebase.remoteconfig.internal;

import android.util.Log;
import com.facebook.react.uimanager.events.PointerEventHelper;
import java.nio.charset.Charset;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.regex.Pattern;
import org.json.JSONException;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class o {

    /* renamed from: e, reason: collision with root package name */
    public static final Charset f14055e = Charset.forName("UTF-8");

    /* renamed from: f, reason: collision with root package name */
    static final Pattern f14056f = Pattern.compile("^(1|true|t|yes|y|on)$", 2);

    /* renamed from: g, reason: collision with root package name */
    static final Pattern f14057g = Pattern.compile("^(0|false|f|no|n|off|)$", 2);

    /* renamed from: a, reason: collision with root package name */
    private final Set f14058a = new HashSet();

    /* renamed from: b, reason: collision with root package name */
    private final Executor f14059b;

    /* renamed from: c, reason: collision with root package name */
    private final f f14060c;

    /* renamed from: d, reason: collision with root package name */
    private final f f14061d;

    public o(Executor executor, f fVar, f fVar2) {
        this.f14059b = executor;
        this.f14060c = fVar;
        this.f14061d = fVar2;
    }

    private void c(final String str, final g gVar) {
        if (gVar == null) {
            return;
        }
        synchronized (this.f14058a) {
            try {
                for (final com.google.android.gms.common.util.d dVar : this.f14058a) {
                    this.f14059b.execute(new Runnable() { // from class: com.google.firebase.remoteconfig.internal.n
                        @Override // java.lang.Runnable
                        public final void run() {
                            dVar.accept(str, gVar);
                        }
                    });
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private static g e(f fVar) {
        return fVar.f();
    }

    private static Set f(f fVar) {
        HashSet hashSet = new HashSet();
        g gVarE = e(fVar);
        if (gVarE != null) {
            Iterator<String> itKeys = gVarE.g().keys();
            while (itKeys.hasNext()) {
                hashSet.add(itKeys.next());
            }
        }
        return hashSet;
    }

    private static String g(f fVar, String str) {
        g gVarE = e(fVar);
        if (gVarE == null) {
            return null;
        }
        try {
            return gVarE.g().getString(str);
        } catch (JSONException unused) {
            return null;
        }
    }

    private static void i(String str, String str2) {
        Log.w("FirebaseRemoteConfig", String.format("No value of type '%s' exists for parameter key '%s'.", str2, str));
    }

    public void b(com.google.android.gms.common.util.d dVar) {
        synchronized (this.f14058a) {
            this.f14058a.add(dVar);
        }
    }

    public Map d() {
        HashSet<String> hashSet = new HashSet();
        hashSet.addAll(f(this.f14060c));
        hashSet.addAll(f(this.f14061d));
        HashMap map = new HashMap();
        for (String str : hashSet) {
            map.put(str, h(str));
        }
        return map;
    }

    public A3.r h(String str) {
        String strG = g(this.f14060c, str);
        if (strG != null) {
            c(str, e(this.f14060c));
            return new x(strG, 2);
        }
        String strG2 = g(this.f14061d, str);
        if (strG2 != null) {
            return new x(strG2, 1);
        }
        i(str, "FirebaseRemoteConfigValue");
        return new x(PointerEventHelper.POINTER_TYPE_UNKNOWN, 0);
    }
}
