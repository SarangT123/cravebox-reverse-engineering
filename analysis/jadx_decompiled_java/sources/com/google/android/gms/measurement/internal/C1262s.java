package com.google.android.gms.measurement.internal;

import android.database.Cursor;
import android.database.sqlite.SQLiteException;
import c2.AbstractC0733p;
import com.facebook.react.devsupport.StackTraceHelper;
import com.facebook.react.uimanager.events.PointerEventHelper;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: com.google.android.gms.measurement.internal.s, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1262s {

    /* renamed from: a, reason: collision with root package name */
    private final String f13212a;

    /* renamed from: b, reason: collision with root package name */
    private long f13213b;

    /* renamed from: c, reason: collision with root package name */
    final /* synthetic */ C1276u f13214c;

    public C1262s(C1276u c1276u, String str) {
        Objects.requireNonNull(c1276u);
        this.f13214c = c1276u;
        AbstractC0733p.f(str);
        this.f13212a = str;
        this.f13213b = -1L;
    }

    public final List a() {
        List arrayList = new ArrayList();
        Cursor cursorQuery = null;
        try {
            try {
                cursorQuery = this.f13214c.u0().query("raw_events", new String[]{"rowid", StackTraceHelper.NAME_KEY, "timestamp", "metadata_fingerprint", "data", "realtime"}, "app_id = ? and rowid > ?", new String[]{this.f13212a, String.valueOf(this.f13213b)}, null, null, "rowid", "1000");
                if (cursorQuery.moveToFirst()) {
                    do {
                        long j6 = cursorQuery.getLong(0);
                        long j7 = cursorQuery.getLong(3);
                        boolean z6 = cursorQuery.getLong(5) == 1;
                        byte[] blob = cursorQuery.getBlob(4);
                        if (j6 > this.f13213b) {
                            this.f13213b = j6;
                        }
                        try {
                            com.google.android.gms.internal.measurement.L2 l22 = (com.google.android.gms.internal.measurement.L2) u6.W(com.google.android.gms.internal.measurement.M2.P(), blob);
                            String string = cursorQuery.getString(1);
                            if (string == null) {
                                string = PointerEventHelper.POINTER_TYPE_UNKNOWN;
                            }
                            l22.I(string);
                            l22.L(cursorQuery.getLong(2));
                            arrayList.add(new r(j6, j7, z6, (com.google.android.gms.internal.measurement.M2) l22.p()));
                        } catch (IOException e6) {
                            this.f13214c.f12243a.a().o().c("Data loss. Failed to merge raw event. appId", C1252q2.x(this.f13212a), e6);
                        }
                    } while (cursorQuery.moveToNext());
                } else {
                    arrayList = Collections.EMPTY_LIST;
                }
            } catch (SQLiteException e7) {
                this.f13214c.f12243a.a().o().c("Data loss. Error querying raw events batch. appId", C1252q2.x(this.f13212a), e7);
            }
            return arrayList;
        } finally {
            if (0 != 0) {
                cursorQuery.close();
            }
        }
    }

    public C1262s(C1276u c1276u, String str, long j6) {
        Objects.requireNonNull(c1276u);
        this.f13214c = c1276u;
        AbstractC0733p.f(str);
        this.f13212a = str;
        this.f13213b = c1276u.b0("select rowid from raw_events where app_id = ? and timestamp < ? order by rowid desc limit 1", new String[]{str, String.valueOf(j6)}, -1L);
    }
}
