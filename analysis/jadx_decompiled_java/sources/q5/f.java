package q5;

import k5.InterfaceC1645e;
import kotlin.jvm.functions.Function2;
import o5.InterfaceC1773l;
import t5.C;
import t5.F;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class f {

    /* renamed from: a, reason: collision with root package name */
    private static final m f17035a = new m(-1, null, null, 0);

    /* renamed from: b, reason: collision with root package name */
    public static final int f17036b = F.e("kotlinx.coroutines.bufferedChannel.segmentSize", 32, 0, 0, 12, null);

    /* renamed from: c, reason: collision with root package name */
    private static final int f17037c = F.e("kotlinx.coroutines.bufferedChannel.expandBufferCompletionWaitIterations", 10000, 0, 0, 12, null);

    /* renamed from: d, reason: collision with root package name */
    public static final C f17038d = new C("BUFFERED");

    /* renamed from: e, reason: collision with root package name */
    private static final C f17039e = new C("SHOULD_BUFFER");

    /* renamed from: f, reason: collision with root package name */
    private static final C f17040f = new C("S_RESUMING_BY_RCV");

    /* renamed from: g, reason: collision with root package name */
    private static final C f17041g = new C("RESUMING_BY_EB");

    /* renamed from: h, reason: collision with root package name */
    private static final C f17042h = new C("POISONED");

    /* renamed from: i, reason: collision with root package name */
    private static final C f17043i = new C("DONE_RCV");

    /* renamed from: j, reason: collision with root package name */
    private static final C f17044j = new C("INTERRUPTED_SEND");

    /* renamed from: k, reason: collision with root package name */
    private static final C f17045k = new C("INTERRUPTED_RCV");

    /* renamed from: l, reason: collision with root package name */
    private static final C f17046l = new C("CHANNEL_CLOSED");

    /* renamed from: m, reason: collision with root package name */
    private static final C f17047m = new C("SUSPEND");

    /* renamed from: n, reason: collision with root package name */
    private static final C f17048n = new C("SUSPEND_NO_WAITER");

    /* renamed from: o, reason: collision with root package name */
    private static final C f17049o = new C("FAILED");

    /* renamed from: p, reason: collision with root package name */
    private static final C f17050p = new C("NO_RECEIVE_RESULT");

    /* renamed from: q, reason: collision with root package name */
    private static final C f17051q = new C("CLOSE_HANDLER_CLOSED");

    /* renamed from: r, reason: collision with root package name */
    private static final C f17052r = new C("CLOSE_HANDLER_INVOKED");

    /* renamed from: s, reason: collision with root package name */
    private static final C f17053s = new C("NO_CLOSE_CAUSE");

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* synthetic */ class a extends kotlin.jvm.internal.k implements Function2 {

        /* renamed from: m, reason: collision with root package name */
        public static final a f17054m = new a();

        a() {
            super(2, f.class, "createSegment", "createSegment(JLkotlinx/coroutines/channels/ChannelSegment;)Lkotlinx/coroutines/channels/ChannelSegment;", 1);
        }

        public final m e(long j6, m mVar) {
            return f.x(j6, mVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return e(((Number) obj).longValue(), (m) obj2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long A(int i6) {
        if (i6 == 0) {
            return 0L;
        }
        if (i6 != Integer.MAX_VALUE) {
            return i6;
        }
        return Long.MAX_VALUE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean B(InterfaceC1773l interfaceC1773l, Object obj, g5.o oVar) {
        Object objL = interfaceC1773l.l(obj, null, oVar);
        if (objL == null) {
            return false;
        }
        interfaceC1773l.q(objL);
        return true;
    }

    static /* synthetic */ boolean C(InterfaceC1773l interfaceC1773l, Object obj, g5.o oVar, int i6, Object obj2) {
        if ((i6 & 2) != 0) {
            oVar = null;
        }
        return B(interfaceC1773l, obj, oVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long v(long j6, boolean z6) {
        return (z6 ? 4611686018427387904L : 0L) + j6;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long w(long j6, int i6) {
        return (i6 << 60) + j6;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final m x(long j6, m mVar) {
        return new m(j6, mVar, mVar.y(), 0);
    }

    public static final InterfaceC1645e y() {
        return a.f17054m;
    }

    public static final C z() {
        return f17046l;
    }
}
