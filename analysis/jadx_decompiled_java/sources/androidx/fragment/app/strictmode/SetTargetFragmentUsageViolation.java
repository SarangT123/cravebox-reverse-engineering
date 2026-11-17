package androidx.fragment.app.strictmode;

import androidx.fragment.app.Fragment;
import kotlin.jvm.internal.m;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class SetTargetFragmentUsageViolation extends TargetFragmentUsageViolation {

    /* renamed from: n, reason: collision with root package name */
    private final Fragment f9011n;

    /* renamed from: o, reason: collision with root package name */
    private final int f9012o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SetTargetFragmentUsageViolation(Fragment fragment, Fragment targetFragment, int i6) {
        super(fragment, "Attempting to set target fragment " + targetFragment + " with request code " + i6 + " for fragment " + fragment);
        m.f(fragment, "fragment");
        m.f(targetFragment, "targetFragment");
        this.f9011n = targetFragment;
        this.f9012o = i6;
    }
}
