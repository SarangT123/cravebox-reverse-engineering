package r5;

import q5.EnumC1853a;
import s5.AbstractC1921l;
import t5.C;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class t {

    /* renamed from: a, reason: collision with root package name */
    private static final C f17177a = new C("NONE");

    /* renamed from: b, reason: collision with root package name */
    private static final C f17178b = new C("PENDING");

    public static final n a(Object obj) {
        if (obj == null) {
            obj = AbstractC1921l.f17300a;
        }
        return new s(obj);
    }

    public static final InterfaceC1872c d(r rVar, X4.i iVar, int i6, EnumC1853a enumC1853a) {
        return (((i6 < 0 || i6 >= 2) && i6 != -2) || enumC1853a != EnumC1853a.f17011n) ? q.a(rVar, iVar, i6, enumC1853a) : rVar;
    }
}
