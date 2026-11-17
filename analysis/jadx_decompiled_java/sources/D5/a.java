package D5;

import java.util.Iterator;
import kotlin.jvm.internal.DefaultConstructorMarker;
import z5.InterfaceC2163b;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class a implements InterfaceC2163b {
    public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public static /* synthetic */ void n(a aVar, C5.c cVar, int i6, Object obj, boolean z6, int i7, Object obj2) {
        if (obj2 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: readElement");
        }
        if ((i7 & 8) != 0) {
            z6 = true;
        }
        aVar.m(cVar, i6, obj, z6);
    }

    private final int o(C5.c cVar, Object obj) {
        int iH = cVar.h(a());
        h(obj, iH);
        return iH;
    }

    @Override // z5.InterfaceC2162a
    public Object e(C5.e decoder) {
        kotlin.jvm.internal.m.f(decoder, "decoder");
        return k(decoder, null);
    }

    protected abstract Object f();

    protected abstract int g(Object obj);

    protected abstract void h(Object obj, int i6);

    protected abstract Iterator i(Object obj);

    protected abstract int j(Object obj);

    public final Object k(C5.e decoder, Object obj) {
        Object objF;
        kotlin.jvm.internal.m.f(decoder, "decoder");
        if (obj == null || (objF = p(obj)) == null) {
            objF = f();
        }
        Object obj2 = objF;
        int iG = g(obj2);
        C5.c cVarB = decoder.b(a());
        if (!cVarB.p()) {
            while (true) {
                int iD = cVarB.d(a());
                if (iD == -1) {
                    break;
                }
                n(this, cVarB, iG + iD, obj2, false, 8, null);
            }
        } else {
            l(cVarB, obj2, iG, o(cVarB, obj2));
        }
        cVarB.a(a());
        return q(obj2);
    }

    protected abstract void l(C5.c cVar, Object obj, int i6, int i7);

    protected abstract void m(C5.c cVar, int i6, Object obj, boolean z6);

    protected abstract Object p(Object obj);

    protected abstract Object q(Object obj);

    private a() {
    }
}
