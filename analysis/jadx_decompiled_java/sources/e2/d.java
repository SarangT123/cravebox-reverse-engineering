package e2;

import android.content.Context;
import b2.AbstractC0680p;
import b2.InterfaceC0676l;
import c2.C0736t;
import c2.C0739w;
import c2.InterfaceC0738v;
import com.google.android.gms.common.api.a;
import com.google.android.gms.common.api.b;
import y2.AbstractC2124j;
import y2.C2125k;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class d extends com.google.android.gms.common.api.b implements InterfaceC0738v {

    /* renamed from: k, reason: collision with root package name */
    private static final a.g f15287k;

    /* renamed from: l, reason: collision with root package name */
    private static final a.AbstractC0209a f15288l;

    /* renamed from: m, reason: collision with root package name */
    private static final com.google.android.gms.common.api.a f15289m;

    /* renamed from: n, reason: collision with root package name */
    public static final /* synthetic */ int f15290n = 0;

    static {
        a.g gVar = new a.g();
        f15287k = gVar;
        c cVar = new c();
        f15288l = cVar;
        f15289m = new com.google.android.gms.common.api.a("ClientTelemetry.API", cVar, gVar);
    }

    public d(Context context, C0739w c0739w) {
        super(context, f15289m, c0739w, b.a.f11363c);
    }

    @Override // c2.InterfaceC0738v
    public final AbstractC2124j a(final C0736t c0736t) {
        AbstractC0680p.a aVarA = AbstractC0680p.a();
        aVarA.d(o2.d.f16735a);
        aVarA.c(false);
        aVarA.b(new InterfaceC0676l() { // from class: e2.b
            @Override // b2.InterfaceC0676l
            public final void accept(Object obj, Object obj2) {
                int i6 = d.f15290n;
                ((C1437a) ((e) obj).D()).e0(c0736t);
                ((C2125k) obj2).c(null);
            }
        });
        return d(aVarA.a());
    }
}
