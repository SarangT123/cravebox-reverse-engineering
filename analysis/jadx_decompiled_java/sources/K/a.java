package K;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.m;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    private final Map f2771a = new LinkedHashMap();

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: K.a$a, reason: collision with other inner class name */
    public static final class C0061a extends a {

        /* renamed from: b, reason: collision with root package name */
        public static final C0061a f2772b = new C0061a();

        private C0061a() {
        }

        @Override // K.a
        public Object a(b key) {
            m.f(key, "key");
            return null;
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public interface b {
    }

    public abstract Object a(b bVar);

    public final Map b() {
        return this.f2771a;
    }
}
