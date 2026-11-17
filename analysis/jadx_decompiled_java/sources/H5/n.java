package H5;

import T4.AbstractC0390o;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public interface n {

    /* renamed from: b, reason: collision with root package name */
    public static final a f2319b = new a(null);

    /* renamed from: a, reason: collision with root package name */
    public static final n f2318a = new a.C0049a();

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class a {

        /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
        /* renamed from: H5.n$a$a, reason: collision with other inner class name */
        private static final class C0049a implements n {
            @Override // H5.n
            public List loadForRequest(u url) {
                kotlin.jvm.internal.m.f(url, "url");
                return AbstractC0390o.i();
            }

            @Override // H5.n
            public void saveFromResponse(u url, List cookies) {
                kotlin.jvm.internal.m.f(url, "url");
                kotlin.jvm.internal.m.f(cookies, "cookies");
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    List loadForRequest(u uVar);

    void saveFromResponse(u uVar, List list);
}
