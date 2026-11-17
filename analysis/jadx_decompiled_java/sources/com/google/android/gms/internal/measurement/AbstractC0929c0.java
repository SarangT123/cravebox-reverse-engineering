package com.google.android.gms.internal.measurement;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import com.facebook.react.uimanager.events.PointerEventHelper;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: com.google.android.gms.internal.measurement.c0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0929c0 extends SQLiteOpenHelper {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC0929c0(Context context, String str, SQLiteDatabase.CursorFactory cursorFactory, int i6) {
        super(context, true == str.equals(PointerEventHelper.POINTER_TYPE_UNKNOWN) ? null : str, (SQLiteDatabase.CursorFactory) null, 1);
        int i7 = AbstractC0956f0.f11905b;
        Z.a();
    }
}
