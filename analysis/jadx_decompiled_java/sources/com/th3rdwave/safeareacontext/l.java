package com.th3rdwave.safeareacontext;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class l {

    /* renamed from: m, reason: collision with root package name */
    public static final l f14352m = new l("OFF", 0);

    /* renamed from: n, reason: collision with root package name */
    public static final l f14353n = new l("ADDITIVE", 1);

    /* renamed from: o, reason: collision with root package name */
    public static final l f14354o = new l("MAXIMUM", 2);

    /* renamed from: p, reason: collision with root package name */
    private static final /* synthetic */ l[] f14355p;

    /* renamed from: q, reason: collision with root package name */
    private static final /* synthetic */ EnumEntries f14356q;

    static {
        l[] lVarArrE = e();
        f14355p = lVarArrE;
        f14356q = Z4.a.a(lVarArrE);
    }

    private l(String str, int i6) {
    }

    private static final /* synthetic */ l[] e() {
        return new l[]{f14352m, f14353n, f14354o};
    }

    public static l valueOf(String str) {
        return (l) Enum.valueOf(l.class, str);
    }

    public static l[] values() {
        return (l[]) f14355p.clone();
    }
}
