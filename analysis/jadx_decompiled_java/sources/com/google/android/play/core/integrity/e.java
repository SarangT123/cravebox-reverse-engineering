package com.google.android.play.core.integrity;

import B2.A;
import B2.w;
import android.os.Parcelable;
import android.os.RemoteException;
import com.google.android.play.integrity.internal.af;
import y2.C2125k;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
final class e extends A {

    /* renamed from: n, reason: collision with root package name */
    final /* synthetic */ byte[] f13466n;

    /* renamed from: o, reason: collision with root package name */
    final /* synthetic */ Long f13467o;

    /* renamed from: p, reason: collision with root package name */
    final /* synthetic */ Parcelable f13468p;

    /* renamed from: q, reason: collision with root package name */
    final /* synthetic */ C2125k f13469q;

    /* renamed from: r, reason: collision with root package name */
    final /* synthetic */ a f13470r;

    /* renamed from: s, reason: collision with root package name */
    final /* synthetic */ h f13471s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    e(h hVar, C2125k c2125k, byte[] bArr, Long l6, Parcelable parcelable, C2125k c2125k2, a aVar) {
        super(c2125k);
        this.f13466n = bArr;
        this.f13467o = l6;
        this.f13468p = parcelable;
        this.f13469q = c2125k2;
        this.f13470r = aVar;
        this.f13471s = hVar;
    }

    @Override // B2.A
    public final void a(Exception exc) {
        if (exc instanceof af) {
            super.a(new IntegrityServiceException(-9, exc));
        } else {
            super.a(exc);
        }
    }

    @Override // B2.A
    protected final void b() {
        try {
            ((w) this.f13471s.f13481f.e()).u(h.a(this.f13471s, this.f13466n, this.f13467o, this.f13468p), new g(this.f13471s, this.f13469q));
        } catch (RemoteException e6) {
            this.f13471s.f13476a.b(e6, "requestIntegrityToken(%s)", this.f13470r);
            this.f13469q.d(new IntegrityServiceException(-100, e6));
        }
    }
}
