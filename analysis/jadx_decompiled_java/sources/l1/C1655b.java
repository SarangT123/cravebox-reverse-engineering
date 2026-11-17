package l1;

import java.util.Arrays;
import kotlin.jvm.internal.D;
import kotlin.jvm.internal.m;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: l1.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1655b {

    /* renamed from: a, reason: collision with root package name */
    private final int f16279a;

    public C1655b(int i6) {
        this.f16279a = i6;
    }

    public final int a() {
        return this.f16279a;
    }

    public String toString() {
        D d6 = D.f16155a;
        String str = String.format(null, "Status: %d", Arrays.copyOf(new Object[]{Integer.valueOf(this.f16279a)}, 1));
        m.e(str, "format(...)");
        return str;
    }
}
