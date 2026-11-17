package y;

import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import o5.InterfaceC1790v;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class v {

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class a extends v {

        /* renamed from: a, reason: collision with root package name */
        private final Function2 f18034a;

        /* renamed from: b, reason: collision with root package name */
        private final InterfaceC1790v f18035b;

        /* renamed from: c, reason: collision with root package name */
        private final H f18036c;

        /* renamed from: d, reason: collision with root package name */
        private final X4.i f18037d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Function2 transform, InterfaceC1790v ack, H h6, X4.i callerContext) {
            super(null);
            kotlin.jvm.internal.m.f(transform, "transform");
            kotlin.jvm.internal.m.f(ack, "ack");
            kotlin.jvm.internal.m.f(callerContext, "callerContext");
            this.f18034a = transform;
            this.f18035b = ack;
            this.f18036c = h6;
            this.f18037d = callerContext;
        }

        public final InterfaceC1790v a() {
            return this.f18035b;
        }

        public final X4.i b() {
            return this.f18037d;
        }

        public H c() {
            return this.f18036c;
        }

        public final Function2 d() {
            return this.f18034a;
        }
    }

    public /* synthetic */ v(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private v() {
    }
}
