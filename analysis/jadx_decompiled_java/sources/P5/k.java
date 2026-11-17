package P5;

import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.m;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public interface k {

    /* renamed from: b, reason: collision with root package name */
    public static final a f3867b = new a(null);

    /* renamed from: a, reason: collision with root package name */
    public static final k f3866a = new a.C0078a();

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class a {

        /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
        /* renamed from: P5.k$a$a, reason: collision with other inner class name */
        private static final class C0078a implements k {
            @Override // P5.k
            public void a(int i6, P5.a errorCode) {
                m.f(errorCode, "errorCode");
            }

            @Override // P5.k
            public boolean b(int i6, W5.j source, int i7, boolean z6) {
                m.f(source, "source");
                source.skip(i7);
                return true;
            }

            @Override // P5.k
            public boolean c(int i6, List requestHeaders) {
                m.f(requestHeaders, "requestHeaders");
                return true;
            }

            @Override // P5.k
            public boolean d(int i6, List responseHeaders, boolean z6) {
                m.f(responseHeaders, "responseHeaders");
                return true;
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    void a(int i6, P5.a aVar);

    boolean b(int i6, W5.j jVar, int i7, boolean z6);

    boolean c(int i6, List list);

    boolean d(int i6, List list, boolean z6);
}
