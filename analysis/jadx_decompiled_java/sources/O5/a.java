package O5;

import H5.t;
import W5.j;
import com.microsoft.codepush.react.CodePushConstants;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.m;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class a {

    /* renamed from: c, reason: collision with root package name */
    public static final C0073a f3574c = new C0073a(null);

    /* renamed from: a, reason: collision with root package name */
    private long f3575a;

    /* renamed from: b, reason: collision with root package name */
    private final j f3576b;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: O5.a$a, reason: collision with other inner class name */
    public static final class C0073a {
        private C0073a() {
        }

        public /* synthetic */ C0073a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public a(j source) {
        m.f(source, "source");
        this.f3576b = source;
        this.f3575a = CodePushConstants.DOWNLOAD_BUFFER_SIZE;
    }

    public final t a() {
        t.a aVar = new t.a();
        while (true) {
            String strB = b();
            if (strB.length() == 0) {
                return aVar.e();
            }
            aVar.b(strB);
        }
    }

    public final String b() {
        String strZ = this.f3576b.z(this.f3575a);
        this.f3575a -= strZ.length();
        return strZ;
    }
}
