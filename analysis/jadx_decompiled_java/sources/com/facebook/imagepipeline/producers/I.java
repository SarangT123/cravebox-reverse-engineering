package com.facebook.imagepipeline.producers;

import android.content.ContentResolver;
import android.database.Cursor;
import android.graphics.Rect;
import android.media.ExifInterface;
import android.net.Uri;
import android.provider.MediaStore;
import com.facebook.imageutils.JfifUtil;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import e1.C1435j;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.concurrent.Executor;
import q0.AbstractC1825k;
import r0.AbstractC1855a;
import y0.AbstractC2084e;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class I extends K implements t0 {

    /* renamed from: d, reason: collision with root package name */
    private static final Class f10338d = I.class;

    /* renamed from: e, reason: collision with root package name */
    private static final String[] f10339e = {"_id", "_data"};

    /* renamed from: f, reason: collision with root package name */
    private static final String[] f10340f = {"_data"};

    /* renamed from: g, reason: collision with root package name */
    private static final Rect f10341g = new Rect(0, 0, IntBufferBatchMountItem.INSTRUCTION_UPDATE_PADDING, 384);

    /* renamed from: h, reason: collision with root package name */
    private static final Rect f10342h = new Rect(0, 0, 96, 96);

    /* renamed from: c, reason: collision with root package name */
    private final ContentResolver f10343c;

    public I(Executor executor, t0.h hVar, ContentResolver contentResolver) {
        super(executor, hVar);
        this.f10343c = contentResolver;
    }

    private C1435j g(Uri uri, Y0.g gVar) {
        Cursor cursorQuery;
        C1435j c1435jJ;
        if (gVar == null || (cursorQuery = this.f10343c.query(uri, f10339e, null, null, null)) == null) {
            return null;
        }
        try {
            if (!cursorQuery.moveToFirst() || (c1435jJ = j(gVar, cursorQuery.getLong(cursorQuery.getColumnIndex("_id")))) == null) {
                cursorQuery.close();
                return null;
            }
            int columnIndex = cursorQuery.getColumnIndex("_data");
            if (columnIndex >= 0) {
                c1435jJ.B0(i(cursorQuery.getString(columnIndex)));
            }
            cursorQuery.close();
            return c1435jJ;
        } catch (Throwable th) {
            cursorQuery.close();
            throw th;
        }
    }

    private static int h(String str) {
        if (str == null) {
            return -1;
        }
        return (int) new File(str).length();
    }

    private static int i(String str) {
        if (str == null) {
            return 0;
        }
        try {
            return JfifUtil.getAutoRotateAngleFromOrientation(new ExifInterface(str).getAttributeInt("Orientation", 1));
        } catch (IOException e6) {
            AbstractC1855a.l(f10338d, e6, "Unable to retrieve thumbnail rotation for %s", str);
            return 0;
        }
    }

    private C1435j j(Y0.g gVar, long j6) {
        Cursor cursorQueryMiniThumbnail;
        int columnIndex;
        int iK = k(gVar);
        if (iK == 0 || (cursorQueryMiniThumbnail = MediaStore.Images.Thumbnails.queryMiniThumbnail(this.f10343c, j6, iK, f10340f)) == null) {
            return null;
        }
        try {
            if (cursorQueryMiniThumbnail.moveToFirst() && (columnIndex = cursorQueryMiniThumbnail.getColumnIndex("_data")) >= 0) {
                String str = (String) AbstractC1825k.g(cursorQueryMiniThumbnail.getString(columnIndex));
                if (new File(str).exists()) {
                    return e(new FileInputStream(str), h(str));
                }
            }
            return null;
        } finally {
            cursorQueryMiniThumbnail.close();
        }
    }

    private static int k(Y0.g gVar) {
        Rect rect = f10342h;
        if (u0.b(rect.width(), rect.height(), gVar)) {
            return 3;
        }
        Rect rect2 = f10341g;
        return u0.b(rect2.width(), rect2.height(), gVar) ? 1 : 0;
    }

    @Override // com.facebook.imagepipeline.producers.t0
    public boolean b(Y0.g gVar) {
        Rect rect = f10341g;
        return u0.b(rect.width(), rect.height(), gVar);
    }

    @Override // com.facebook.imagepipeline.producers.K
    protected C1435j d(com.facebook.imagepipeline.request.b bVar) {
        Uri sourceUri = bVar.getSourceUri();
        if (AbstractC2084e.j(sourceUri)) {
            return g(sourceUri, bVar.getResizeOptions());
        }
        return null;
    }

    @Override // com.facebook.imagepipeline.producers.K
    protected String f() {
        return "LocalContentUriThumbnailFetchProducer";
    }
}
