package q0;

import com.facebook.react.uimanager.events.PointerEventHelper;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class o {

    /* renamed from: a, reason: collision with root package name */
    public static final InterfaceC1828n f16983a = new b();

    /* renamed from: b, reason: collision with root package name */
    public static final InterfaceC1828n f16984b = new c();

    /* renamed from: c, reason: collision with root package name */
    public static final InterfaceC1828n f16985c = new d();

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class a implements InterfaceC1828n {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Object f16986a;

        a(Object obj) {
            this.f16986a = obj;
        }

        @Override // q0.InterfaceC1828n
        public Object get() {
            return this.f16986a;
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class b implements InterfaceC1828n {
        b() {
        }

        @Override // q0.InterfaceC1828n
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Boolean get() {
            return Boolean.TRUE;
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class c implements InterfaceC1828n {
        c() {
        }

        @Override // q0.InterfaceC1828n
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Boolean get() {
            return Boolean.FALSE;
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class d implements InterfaceC1828n {
        d() {
        }

        @Override // q0.InterfaceC1828n
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public String get() {
            return PointerEventHelper.POINTER_TYPE_UNKNOWN;
        }
    }

    public static InterfaceC1828n a(Object obj) {
        return new a(obj);
    }
}
