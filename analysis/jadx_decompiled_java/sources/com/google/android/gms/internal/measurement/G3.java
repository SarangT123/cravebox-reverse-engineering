package com.google.android.gms.internal.measurement;

import android.content.ContentProviderClient;
import android.content.ContentResolver;
import android.database.Cursor;
import android.net.Uri;
import android.os.RemoteException;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class G3 implements D3 {

    /* renamed from: a, reason: collision with root package name */
    private final AtomicBoolean f11492a = new AtomicBoolean();

    /* renamed from: b, reason: collision with root package name */
    private HashMap f11493b = null;

    /* renamed from: c, reason: collision with root package name */
    private final HashMap f11494c = new HashMap(16, 1.0f);

    /* renamed from: d, reason: collision with root package name */
    private final HashMap f11495d = new HashMap(16, 1.0f);

    /* renamed from: e, reason: collision with root package name */
    private final HashMap f11496e = new HashMap(16, 1.0f);

    /* renamed from: f, reason: collision with root package name */
    private final HashMap f11497f = new HashMap(16, 1.0f);

    /* renamed from: g, reason: collision with root package name */
    private Object f11498g = null;

    /* renamed from: h, reason: collision with root package name */
    private boolean f11499h = false;

    /* renamed from: i, reason: collision with root package name */
    private final String[] f11500i = new String[0];

    @Override // com.google.android.gms.internal.measurement.D3
    public final String a(ContentResolver contentResolver, String str, String str2) throws zzjk {
        String string;
        if (contentResolver == null) {
            throw new IllegalStateException("ContentResolver needed with GservicesDelegateSupplier.init()");
        }
        synchronized (this) {
            try {
                String str3 = null;
                if (this.f11493b == null) {
                    this.f11492a.set(false);
                    this.f11493b = new HashMap(16, 1.0f);
                    this.f11498g = new Object();
                    contentResolver.registerContentObserver(C3.f11451a, true, new F3(this, null));
                } else if (this.f11492a.getAndSet(false)) {
                    this.f11493b.clear();
                    this.f11494c.clear();
                    this.f11495d.clear();
                    this.f11496e.clear();
                    this.f11497f.clear();
                    this.f11498g = new Object();
                    this.f11499h = false;
                }
                Object obj = this.f11498g;
                if (this.f11493b.containsKey(str)) {
                    String str4 = (String) this.f11493b.get(str);
                    if (str4 != null) {
                        str3 = str4;
                    }
                    return str3;
                }
                try {
                    Uri uri = C3.f11451a;
                    ContentProviderClient contentProviderClientAcquireUnstableContentProviderClient = contentResolver.acquireUnstableContentProviderClient(uri);
                    try {
                        if (contentProviderClientAcquireUnstableContentProviderClient == null) {
                            throw new zzjk("Unable to acquire ContentProviderClient");
                        }
                        try {
                            Cursor cursorQuery = contentProviderClientAcquireUnstableContentProviderClient.query(uri, null, null, new String[]{str}, null);
                            try {
                                if (cursorQuery == null) {
                                    throw new zzjk("ContentProvider query returned null cursor");
                                }
                                if (cursorQuery.moveToFirst()) {
                                    string = cursorQuery.getString(1);
                                    cursorQuery.close();
                                    contentProviderClientAcquireUnstableContentProviderClient.release();
                                } else {
                                    cursorQuery.close();
                                    contentProviderClientAcquireUnstableContentProviderClient.release();
                                    string = null;
                                }
                                if (string != null && string.equals(null)) {
                                    string = null;
                                }
                                synchronized (this) {
                                    try {
                                        if (obj == this.f11498g) {
                                            this.f11493b.put(str, string);
                                        }
                                    } finally {
                                    }
                                }
                                if (string != null) {
                                    return string;
                                }
                                return null;
                            } finally {
                            }
                        } catch (RemoteException e6) {
                            throw new zzjk("ContentProvider query failed", e6);
                        }
                    } catch (Throwable th) {
                        contentProviderClientAcquireUnstableContentProviderClient.release();
                        throw th;
                    }
                } catch (zzjk unused) {
                    return null;
                }
            } finally {
            }
        }
    }

    final /* synthetic */ AtomicBoolean b() {
        return this.f11492a;
    }
}
