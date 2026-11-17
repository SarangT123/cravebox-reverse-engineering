package i1;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    private final boolean f15775a;

    /* renamed from: b, reason: collision with root package name */
    private final boolean f15776b;

    public h(boolean z6, boolean z7) {
        this.f15775a = z6;
        this.f15776b = z7;
    }

    public final boolean a() {
        return this.f15775a;
    }

    public final boolean b() {
        return this.f15776b;
    }

    public /* synthetic */ h(boolean z6, boolean z7, int i6, DefaultConstructorMarker defaultConstructorMarker) {
        this((i6 & 1) != 0 ? false : z6, (i6 & 2) != 0 ? false : z7);
    }
}
