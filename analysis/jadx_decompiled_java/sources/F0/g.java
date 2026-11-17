package F0;

import Z0.C0455t;
import Z0.y;
import android.content.Context;
import java.util.Set;
import q0.InterfaceC1828n;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class g implements InterfaceC1828n {

    /* renamed from: a, reason: collision with root package name */
    private final Context f963a;

    /* renamed from: b, reason: collision with root package name */
    private final C0455t f964b;

    /* renamed from: c, reason: collision with root package name */
    private final h f965c;

    /* renamed from: d, reason: collision with root package name */
    private final Set f966d;

    /* renamed from: e, reason: collision with root package name */
    private final Set f967e;

    public g(Context context, b bVar) {
        this(context, y.l(), bVar);
    }

    @Override // q0.InterfaceC1828n
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public f get() {
        return new f(this.f963a, this.f965c, this.f964b, this.f966d, this.f967e).K(null);
    }

    public g(Context context, y yVar, b bVar) {
        this(context, yVar, null, null, bVar);
    }

    public g(Context context, y yVar, Set set, Set set2, b bVar) {
        this.f963a = context;
        C0455t c0455tJ = yVar.j();
        this.f964b = c0455tJ;
        if (bVar != null && bVar.d() != null) {
            this.f965c = bVar.d();
        } else {
            this.f965c = new h();
        }
        this.f965c.a(context.getResources(), I0.a.b(), yVar.b(context), yVar.q(), o0.g.y(), c0455tJ.o(), bVar != null ? bVar.a() : null, bVar != null ? bVar.b() : null);
        this.f966d = set;
        this.f967e = set2;
        if (bVar != null) {
            bVar.c();
        }
    }
}
