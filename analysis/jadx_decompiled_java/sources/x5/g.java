package x5;

import t5.C;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class g {

    /* renamed from: a, reason: collision with root package name */
    private static final C f17754a = new C("NO_OWNER");

    /* renamed from: b, reason: collision with root package name */
    private static final C f17755b = new C("ALREADY_LOCKED_BY_OWNER");

    public static final InterfaceC2056a a(boolean z6) {
        return new f(z6);
    }

    public static /* synthetic */ InterfaceC2056a b(boolean z6, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            z6 = false;
        }
        return a(z6);
    }
}
