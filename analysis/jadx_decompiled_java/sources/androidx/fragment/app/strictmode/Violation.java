package androidx.fragment.app.strictmode;

import androidx.fragment.app.Fragment;
import kotlin.jvm.internal.m;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class Violation extends RuntimeException {

    /* renamed from: m, reason: collision with root package name */
    private final Fragment f9014m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Violation(Fragment fragment, String str) {
        super(str);
        m.f(fragment, "fragment");
        this.f9014m = fragment;
    }

    public final Fragment a() {
        return this.f9014m;
    }
}
