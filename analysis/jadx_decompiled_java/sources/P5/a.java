package P5;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public enum a {
    NO_ERROR(0),
    PROTOCOL_ERROR(1),
    INTERNAL_ERROR(2),
    FLOW_CONTROL_ERROR(3),
    SETTINGS_TIMEOUT(4),
    STREAM_CLOSED(5),
    FRAME_SIZE_ERROR(6),
    REFUSED_STREAM(7),
    CANCEL(8),
    COMPRESSION_ERROR(9),
    CONNECT_ERROR(10),
    ENHANCE_YOUR_CALM(11),
    INADEQUATE_SECURITY(12),
    HTTP_1_1_REQUIRED(13);


    /* renamed from: C, reason: collision with root package name */
    public static final C0076a f3643C = new C0076a(null);

    /* renamed from: m, reason: collision with root package name */
    private final int f3657m;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: P5.a$a, reason: collision with other inner class name */
    public static final class C0076a {
        private C0076a() {
        }

        public final a a(int i6) {
            for (a aVar : a.values()) {
                if (aVar.e() == i6) {
                    return aVar;
                }
            }
            return null;
        }

        public /* synthetic */ C0076a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    a(int i6) {
        this.f3657m = i6;
    }

    public final int e() {
        return this.f3657m;
    }
}
