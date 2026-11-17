package d4;

import android.content.Context;
import d4.InterfaceC1399a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: d4.q, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1415q implements Y.c {

    /* renamed from: a, reason: collision with root package name */
    private final Z.a f15176a;

    public C1415q(Z.a aVar) {
        this.f15176a = aVar;
    }

    public static C1415q a(Z.a aVar) {
        return new C1415q(aVar);
    }

    public static boolean c(Context context) {
        return InterfaceC1399a.c.p(context);
    }

    @Override // Z.a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public Boolean get() {
        return Boolean.valueOf(c((Context) this.f15176a.get()));
    }
}
