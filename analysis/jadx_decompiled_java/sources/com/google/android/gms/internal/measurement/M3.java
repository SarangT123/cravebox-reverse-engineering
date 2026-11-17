package com.google.android.gms.internal.measurement;

import android.content.ContentProviderClient;
import android.content.ContentResolver;
import android.database.ContentObserver;
import android.database.Cursor;
import android.database.sqlite.SQLiteException;
import android.net.Uri;
import android.os.RemoteException;
import android.os.StrictMode;
import android.util.Log;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.function.Function;
import m.C1679a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class M3 implements P3 {

    /* renamed from: i, reason: collision with root package name */
    private static final ConcurrentMap f11554i = new ConcurrentHashMap();

    /* renamed from: j, reason: collision with root package name */
    public static final String[] f11555j = {"key", "value"};

    /* renamed from: a, reason: collision with root package name */
    private final ContentResolver f11556a;

    /* renamed from: b, reason: collision with root package name */
    private final Uri f11557b;

    /* renamed from: c, reason: collision with root package name */
    private final Runnable f11558c;

    /* renamed from: g, reason: collision with root package name */
    private volatile Map f11562g;

    /* renamed from: d, reason: collision with root package name */
    private ContentObserver f11559d = null;

    /* renamed from: e, reason: collision with root package name */
    private volatile boolean f11560e = true;

    /* renamed from: f, reason: collision with root package name */
    private final Object f11561f = new Object();

    /* renamed from: h, reason: collision with root package name */
    private final List f11563h = new ArrayList();

    private M3(ContentResolver contentResolver, Uri uri, Runnable runnable) {
        C2.h.h(contentResolver);
        C2.h.h(uri);
        this.f11556a = contentResolver;
        this.f11557b = uri;
        this.f11558c = runnable;
    }

    public static M3 c(final ContentResolver contentResolver, final Uri uri, final Runnable runnable) {
        M3 m32 = (M3) f11554i.computeIfAbsent(uri, new Function() { // from class: com.google.android.gms.internal.measurement.L3
            @Override // java.util.function.Function
            public final /* synthetic */ Object apply(Object obj) {
                return M3.g(contentResolver, uri, runnable, (Uri) obj);
            }
        });
        try {
            if (!m32.f11560e) {
                return m32;
            }
            synchronized (m32) {
                try {
                    if (m32.f11560e) {
                        J3 j32 = new J3(m32, null);
                        m32.f11556a.registerContentObserver(m32.f11557b, false, j32);
                        m32.f11559d = j32;
                        m32.f11560e = false;
                    }
                } finally {
                }
            }
            return m32;
        } catch (SecurityException unused) {
            return null;
        }
    }

    static void f() {
        Iterator it = f11554i.values().iterator();
        while (it.hasNext()) {
            M3 m32 = (M3) it.next();
            synchronized (m32) {
                try {
                    if (m32.f11560e) {
                        m32.f11560e = false;
                    } else {
                        ContentObserver contentObserver = m32.f11559d;
                        if (contentObserver != null) {
                            m32.f11556a.unregisterContentObserver(contentObserver);
                            m32.f11559d = null;
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            it.remove();
        }
    }

    static /* synthetic */ M3 g(ContentResolver contentResolver, Uri uri, Runnable runnable, Uri uri2) {
        return new M3(contentResolver, uri, runnable);
    }

    @Override // com.google.android.gms.internal.measurement.P3
    public final /* bridge */ /* synthetic */ Object a(String str) {
        return (String) d().get(str);
    }

    public final Map d() {
        Map map;
        Map map2 = this.f11562g;
        if (map2 == null) {
            synchronized (this.f11561f) {
                map2 = this.f11562g;
                if (map2 == null) {
                    StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads = StrictMode.allowThreadDiskReads();
                    try {
                        try {
                            map = (Map) P3.b(new O3() { // from class: com.google.android.gms.internal.measurement.K3
                                @Override // com.google.android.gms.internal.measurement.O3
                                public final /* synthetic */ Object a() {
                                    return this.f11535a.h();
                                }
                            });
                        } finally {
                            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                        }
                    } catch (SQLiteException | IllegalStateException | SecurityException e6) {
                        Log.w("ConfigurationContentLdr", "Unable to query ContentProvider, using default values", e6);
                        map = Collections.EMPTY_MAP;
                    }
                    this.f11562g = map;
                    map2 = map;
                }
            }
        }
        return map2 != null ? map2 : Collections.EMPTY_MAP;
    }

    public final void e() {
        synchronized (this.f11561f) {
            this.f11562g = null;
            this.f11558c.run();
        }
        synchronized (this) {
            try {
                Iterator it = this.f11563h.iterator();
                if (it.hasNext()) {
                    androidx.appcompat.app.y.a(it.next());
                    throw null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    final /* synthetic */ Map h() {
        ContentResolver contentResolver = this.f11556a;
        Uri uri = this.f11557b;
        ContentProviderClient contentProviderClientAcquireUnstableContentProviderClient = contentResolver.acquireUnstableContentProviderClient(uri);
        try {
            if (contentProviderClientAcquireUnstableContentProviderClient == null) {
                Log.w("ConfigurationContentLdr", "Unable to acquire ContentProviderClient, using default values");
                return Collections.EMPTY_MAP;
            }
            Cursor cursorQuery = contentProviderClientAcquireUnstableContentProviderClient.query(uri, f11555j, null, null, null);
            try {
                if (cursorQuery == null) {
                    Log.w("ConfigurationContentLdr", "ContentProvider query returned null cursor, using default values");
                    return Collections.EMPTY_MAP;
                }
                int count = cursorQuery.getCount();
                if (count == 0) {
                    Map map = Collections.EMPTY_MAP;
                    cursorQuery.close();
                    return map;
                }
                Map c1679a = count <= 256 ? new C1679a(count) : new HashMap(count, 1.0f);
                while (cursorQuery.moveToNext()) {
                    c1679a.put(cursorQuery.getString(0), cursorQuery.getString(1));
                }
                if (cursorQuery.isAfterLast()) {
                    cursorQuery.close();
                    return c1679a;
                }
                Log.w("ConfigurationContentLdr", "Cursor read incomplete (ContentProvider dead?), using default values");
                Map map2 = Collections.EMPTY_MAP;
                cursorQuery.close();
                return map2;
            } finally {
            }
        } catch (RemoteException e6) {
            Log.w("ConfigurationContentLdr", "ContentProvider query failed, using default values", e6);
            return Collections.EMPTY_MAP;
        } finally {
            contentProviderClientAcquireUnstableContentProviderClient.release();
        }
    }
}
