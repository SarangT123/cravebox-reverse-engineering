package H5;

import java.io.IOException;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public enum A {
    HTTP_1_0("http/1.0"),
    HTTP_1_1("http/1.1"),
    SPDY_3("spdy/3.1"),
    HTTP_2("h2"),
    H2_PRIOR_KNOWLEDGE("h2_prior_knowledge"),
    QUIC("quic");


    /* renamed from: u, reason: collision with root package name */
    public static final a f2010u = new a(null);

    /* renamed from: m, reason: collision with root package name */
    private final String f2011m;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class a {
        private a() {
        }

        public final A a(String protocol) throws IOException {
            kotlin.jvm.internal.m.f(protocol, "protocol");
            A a6 = A.HTTP_1_0;
            if (kotlin.jvm.internal.m.b(protocol, a6.f2011m)) {
                return a6;
            }
            A a7 = A.HTTP_1_1;
            if (kotlin.jvm.internal.m.b(protocol, a7.f2011m)) {
                return a7;
            }
            A a8 = A.H2_PRIOR_KNOWLEDGE;
            if (kotlin.jvm.internal.m.b(protocol, a8.f2011m)) {
                return a8;
            }
            A a9 = A.HTTP_2;
            if (kotlin.jvm.internal.m.b(protocol, a9.f2011m)) {
                return a9;
            }
            A a10 = A.SPDY_3;
            if (kotlin.jvm.internal.m.b(protocol, a10.f2011m)) {
                return a10;
            }
            A a11 = A.QUIC;
            if (kotlin.jvm.internal.m.b(protocol, a11.f2011m)) {
                return a11;
            }
            throw new IOException("Unexpected protocol: " + protocol);
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    A(String str) {
        this.f2011m = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.f2011m;
    }
}
