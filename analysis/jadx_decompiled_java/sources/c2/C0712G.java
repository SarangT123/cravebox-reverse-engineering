package c2;

import Z1.C0469k;
import android.content.Context;
import android.util.SparseIntArray;
import com.google.android.gms.common.api.a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: c2.G, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0712G {

    /* renamed from: a, reason: collision with root package name */
    private final SparseIntArray f9558a = new SparseIntArray();

    /* renamed from: b, reason: collision with root package name */
    private C0469k f9559b;

    public C0712G(C0469k c0469k) {
        AbstractC0733p.l(c0469k);
        this.f9559b = c0469k;
    }

    public final int a(Context context, int i6) {
        return this.f9558a.get(i6, -1);
    }

    public final int b(Context context, a.f fVar) {
        AbstractC0733p.l(context);
        AbstractC0733p.l(fVar);
        int iH = 0;
        if (!fVar.j()) {
            return 0;
        }
        int iL = fVar.l();
        int iA = a(context, iL);
        if (iA != -1) {
            return iA;
        }
        int i6 = 0;
        while (true) {
            if (i6 >= this.f9558a.size()) {
                iH = -1;
                break;
            }
            int iKeyAt = this.f9558a.keyAt(i6);
            if (iKeyAt > iL && this.f9558a.get(iKeyAt) == 0) {
                break;
            }
            i6++;
        }
        if (iH == -1) {
            iH = this.f9559b.h(context, iL);
        }
        this.f9558a.put(iL, iH);
        return iH;
    }

    public final void c() {
        this.f9558a.clear();
    }
}
