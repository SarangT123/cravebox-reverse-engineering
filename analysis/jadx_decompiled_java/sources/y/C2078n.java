package y;

import g5.InterfaceC1490a;
import java.io.File;
import java.io.IOException;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: y.n, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2078n implements I {

    /* renamed from: d, reason: collision with root package name */
    public static final b f18001d = new b(null);

    /* renamed from: e, reason: collision with root package name */
    private static final Set f18002e = new LinkedHashSet();

    /* renamed from: f, reason: collision with root package name */
    private static final Object f18003f = new Object();

    /* renamed from: a, reason: collision with root package name */
    private final InterfaceC2062D f18004a;

    /* renamed from: b, reason: collision with root package name */
    private final Function1 f18005b;

    /* renamed from: c, reason: collision with root package name */
    private final InterfaceC1490a f18006c;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: y.n$a */
    public static final class a extends kotlin.jvm.internal.n implements Function1 {

        /* renamed from: n, reason: collision with root package name */
        public static final a f18007n = new a();

        a() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final s d(File it) {
            kotlin.jvm.internal.m.f(it, "it");
            return u.a(it);
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: y.n$b */
    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Set a() {
            return C2078n.f18002e;
        }

        public final Object b() {
            return C2078n.f18003f;
        }

        private b() {
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: y.n$c */
    static final class c extends kotlin.jvm.internal.n implements InterfaceC1490a {

        /* renamed from: n, reason: collision with root package name */
        final /* synthetic */ File f18008n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(File file) {
            super(0);
            this.f18008n = file;
        }

        public final void b() {
            b bVar = C2078n.f18001d;
            Object objB = bVar.b();
            File file = this.f18008n;
            synchronized (objB) {
                bVar.a().remove(file.getAbsolutePath());
                S4.v vVar = S4.v.f4429a;
            }
        }

        @Override // g5.InterfaceC1490a
        public /* bridge */ /* synthetic */ Object invoke() {
            b();
            return S4.v.f4429a;
        }
    }

    public C2078n(InterfaceC2062D serializer, Function1 coordinatorProducer, InterfaceC1490a produceFile) {
        kotlin.jvm.internal.m.f(serializer, "serializer");
        kotlin.jvm.internal.m.f(coordinatorProducer, "coordinatorProducer");
        kotlin.jvm.internal.m.f(produceFile, "produceFile");
        this.f18004a = serializer;
        this.f18005b = coordinatorProducer;
        this.f18006c = produceFile;
    }

    @Override // y.I
    public J a() throws IOException {
        File file = ((File) this.f18006c.invoke()).getCanonicalFile();
        synchronized (f18003f) {
            String path = file.getAbsolutePath();
            Set set = f18002e;
            if (set.contains(path)) {
                throw new IllegalStateException(("There are multiple DataStores active for the same file: " + path + ". You should either maintain your DataStore as a singleton or confirm that there is no two DataStore's active on the same file (by confirming that the scope is cancelled).").toString());
            }
            kotlin.jvm.internal.m.e(path, "path");
            set.add(path);
        }
        kotlin.jvm.internal.m.e(file, "file");
        return new C2079o(file, this.f18004a, (s) this.f18005b.d(file), new c(file));
    }

    public /* synthetic */ C2078n(InterfaceC2062D interfaceC2062D, Function1 function1, InterfaceC1490a interfaceC1490a, int i6, DefaultConstructorMarker defaultConstructorMarker) {
        this(interfaceC2062D, (i6 & 2) != 0 ? a.f18007n : function1, interfaceC1490a);
    }
}
