package com.google.android.play.core.integrity;

import B2.C0287f;
import B2.G;
import B2.v;
import B2.z;
import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcelable;
import android.util.Base64;
import java.util.ArrayList;
import y2.AbstractC2124j;
import y2.AbstractC2127m;
import y2.C2125k;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
final class h {

    /* renamed from: a, reason: collision with root package name */
    private final z f13476a;

    /* renamed from: b, reason: collision with root package name */
    private final String f13477b;

    /* renamed from: c, reason: collision with root package name */
    private final Context f13478c;

    /* renamed from: d, reason: collision with root package name */
    private final o f13479d;

    /* renamed from: e, reason: collision with root package name */
    private final r f13480e;

    /* renamed from: f, reason: collision with root package name */
    final C0287f f13481f;

    h(Context context, z zVar, o oVar, r rVar) {
        this.f13477b = context.getPackageName();
        this.f13476a = zVar;
        this.f13479d = oVar;
        this.f13480e = rVar;
        this.f13478c = context;
        if (B2.i.b(context)) {
            this.f13481f = new C0287f(context, zVar, "IntegrityService", i.f13482a, new G() { // from class: z2.f
                @Override // B2.G
                public final Object a(IBinder iBinder) {
                    return v.g(iBinder);
                }
            }, null);
        } else {
            zVar.a("Phonesky is not installed.", new Object[0]);
            this.f13481f = null;
        }
    }

    static /* bridge */ /* synthetic */ Bundle a(h hVar, byte[] bArr, Long l6, Parcelable parcelable) {
        Bundle bundle = new Bundle();
        bundle.putString("package.name", hVar.f13477b);
        bundle.putByteArray("nonce", bArr);
        bundle.putInt("playcore.integrity.version.major", 1);
        bundle.putInt("playcore.integrity.version.minor", 4);
        bundle.putInt("playcore.integrity.version.patch", 0);
        if (l6 != null) {
            bundle.putLong("cloud.prj", l6.longValue());
        }
        if (parcelable != null) {
            bundle.putParcelable("network", parcelable);
        }
        ArrayList arrayList = new ArrayList();
        B2.r.b(3, arrayList);
        bundle.putParcelableArrayList("event_timestamps", new ArrayList<>(B2.r.a(arrayList)));
        return bundle;
    }

    public final AbstractC2124j b(a aVar) {
        if (this.f13481f == null) {
            return AbstractC2127m.d(new IntegrityServiceException(-2, null));
        }
        if (B2.i.a(this.f13478c) < 82380000) {
            return AbstractC2127m.d(new IntegrityServiceException(-14, null));
        }
        try {
            byte[] bArrDecode = Base64.decode(aVar.c(), 10);
            Long lB = aVar.b();
            if (aVar instanceof l) {
            }
            this.f13476a.c("requestIntegrityToken(%s)", aVar);
            C2125k c2125k = new C2125k();
            this.f13481f.t(new e(this, c2125k, bArrDecode, lB, null, c2125k, aVar), c2125k);
            return c2125k.a();
        } catch (IllegalArgumentException e6) {
            return AbstractC2127m.d(new IntegrityServiceException(-13, e6));
        }
    }
}
