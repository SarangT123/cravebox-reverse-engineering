package androidx.lifecycle;

import androidx.lifecycle.AbstractC0631g;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class DefaultLifecycleObserverAdapter implements InterfaceC0634j {

    /* renamed from: m, reason: collision with root package name */
    private final InterfaceC0627c f9101m;

    /* renamed from: n, reason: collision with root package name */
    private final InterfaceC0634j f9102n;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f9103a;

        static {
            int[] iArr = new int[AbstractC0631g.a.values().length];
            try {
                iArr[AbstractC0631g.a.ON_CREATE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AbstractC0631g.a.ON_START.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AbstractC0631g.a.ON_RESUME.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[AbstractC0631g.a.ON_PAUSE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[AbstractC0631g.a.ON_STOP.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[AbstractC0631g.a.ON_DESTROY.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[AbstractC0631g.a.ON_ANY.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            f9103a = iArr;
        }
    }

    public DefaultLifecycleObserverAdapter(InterfaceC0627c defaultLifecycleObserver, InterfaceC0634j interfaceC0634j) {
        kotlin.jvm.internal.m.f(defaultLifecycleObserver, "defaultLifecycleObserver");
        this.f9101m = defaultLifecycleObserver;
        this.f9102n = interfaceC0634j;
    }

    @Override // androidx.lifecycle.InterfaceC0634j
    public void c(l source, AbstractC0631g.a event) {
        kotlin.jvm.internal.m.f(source, "source");
        kotlin.jvm.internal.m.f(event, "event");
        switch (a.f9103a[event.ordinal()]) {
            case 1:
                this.f9101m.b(source);
                break;
            case 2:
                this.f9101m.h(source);
                break;
            case 3:
                this.f9101m.a(source);
                break;
            case 4:
                this.f9101m.d(source);
                break;
            case 5:
                this.f9101m.e(source);
                break;
            case 6:
                this.f9101m.f(source);
                break;
            case 7:
                throw new IllegalArgumentException("ON_ANY must not been send by anybody");
        }
        InterfaceC0634j interfaceC0634j = this.f9102n;
        if (interfaceC0634j != null) {
            interfaceC0634j.c(source, event);
        }
    }
}
