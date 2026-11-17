package F0;

import J0.b;
import X0.k;
import Z0.C0455t;
import android.content.Context;
import com.facebook.imagepipeline.request.b;
import g1.InterfaceC1480e;
import java.util.Set;
import q0.C1820f;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class f extends J0.b {

    /* renamed from: t, reason: collision with root package name */
    private final C0455t f959t;

    /* renamed from: u, reason: collision with root package name */
    private final h f960u;

    /* renamed from: v, reason: collision with root package name */
    private C1820f f961v;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f962a;

        static {
            int[] iArr = new int[b.c.values().length];
            f962a = iArr;
            try {
                iArr[b.c.FULL_FETCH.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f962a[b.c.DISK_CACHE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f962a[b.c.BITMAP_MEMORY_CACHE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public f(Context context, h hVar, C0455t c0455t, Set set, Set set2) {
        super(context, set, set2);
        this.f959t = c0455t;
        this.f960u = hVar;
    }

    public static b.c F(b.c cVar) {
        int i6 = a.f962a[cVar.ordinal()];
        if (i6 == 1) {
            return b.c.FULL_FETCH;
        }
        if (i6 == 2) {
            return b.c.DISK_CACHE;
        }
        if (i6 == 3) {
            return b.c.BITMAP_MEMORY_CACHE;
        }
        throw new RuntimeException("Cache level" + cVar + "is not supported. ");
    }

    private k0.d G() {
        com.facebook.imagepipeline.request.b bVar = (com.facebook.imagepipeline.request.b) l();
        k kVarP = this.f959t.p();
        if (kVarP == null || bVar == null) {
            return null;
        }
        return bVar.getPostprocessor() != null ? kVarP.c(bVar, d()) : kVarP.a(bVar, d());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // J0.b
    /* renamed from: H, reason: merged with bridge method [inline-methods] */
    public A0.c g(O0.a aVar, String str, com.facebook.imagepipeline.request.b bVar, Object obj, b.c cVar) {
        return this.f959t.l(bVar, obj, F(cVar), I(aVar), str);
    }

    protected InterfaceC1480e I(O0.a aVar) {
        if (aVar instanceof e) {
            return ((e) aVar).q0();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // J0.b
    /* renamed from: J, reason: merged with bridge method [inline-methods] */
    public e v() {
        if (k1.b.d()) {
            k1.b.a("PipelineDraweeControllerBuilder#obtainController");
        }
        try {
            O0.a aVarN = n();
            String strC = J0.b.c();
            e eVarC = aVarN instanceof e ? (e) aVarN : this.f960u.c();
            eVarC.s0(w(eVarC, strC), strC, G(), d(), this.f961v);
            eVarC.t0(null, this);
            if (k1.b.d()) {
                k1.b.b();
            }
            return eVarC;
        } catch (Throwable th) {
            if (k1.b.d()) {
                k1.b.b();
            }
            throw th;
        }
    }

    public f K(Q0.g gVar) {
        return (f) p();
    }
}
