package S4;

import g5.InterfaceC1490a;
import kotlin.Lazy;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class g {

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f4409a;

        static {
            int[] iArr = new int[i.values().length];
            try {
                iArr[i.f4410m.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[i.f4411n.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[i.f4412o.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f4409a = iArr;
        }
    }

    public static Lazy a(i mode, InterfaceC1490a initializer) {
        kotlin.jvm.internal.m.f(mode, "mode");
        kotlin.jvm.internal.m.f(initializer, "initializer");
        int i6 = a.f4409a[mode.ordinal()];
        int i7 = 2;
        if (i6 == 1) {
            DefaultConstructorMarker defaultConstructorMarker = null;
            return new n(initializer, defaultConstructorMarker, i7, defaultConstructorMarker);
        }
        if (i6 == 2) {
            return new m(initializer);
        }
        if (i6 == 3) {
            return new w(initializer);
        }
        throw new NoWhenBranchMatchedException();
    }

    public static Lazy b(InterfaceC1490a initializer) {
        kotlin.jvm.internal.m.f(initializer, "initializer");
        DefaultConstructorMarker defaultConstructorMarker = null;
        return new n(initializer, defaultConstructorMarker, 2, defaultConstructorMarker);
    }
}
