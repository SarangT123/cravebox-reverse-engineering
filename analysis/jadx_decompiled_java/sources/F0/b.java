package F0;

import java.util.List;
import q0.C1820f;
import q0.InterfaceC1828n;
import q0.o;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class b {

    /* renamed from: a, reason: collision with root package name */
    private final C1820f f936a;

    /* renamed from: b, reason: collision with root package name */
    private final h f937b;

    /* renamed from: c, reason: collision with root package name */
    private final InterfaceC1828n f938c;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        private List f939a;

        /* renamed from: b, reason: collision with root package name */
        private InterfaceC1828n f940b;

        /* renamed from: c, reason: collision with root package name */
        private h f941c;

        static /* bridge */ /* synthetic */ Q0.g c(a aVar) {
            aVar.getClass();
            return null;
        }

        public b e() {
            return new b(this);
        }
    }

    public static a e() {
        return new a();
    }

    public C1820f a() {
        return this.f936a;
    }

    public InterfaceC1828n b() {
        return this.f938c;
    }

    public Q0.g c() {
        return null;
    }

    public h d() {
        return this.f937b;
    }

    private b(a aVar) {
        this.f936a = aVar.f939a != null ? C1820f.c(aVar.f939a) : null;
        this.f938c = aVar.f940b != null ? aVar.f940b : o.a(Boolean.FALSE);
        this.f937b = aVar.f941c;
        a.c(aVar);
    }
}
