package com.th3rdwave.safeareacontext;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class o {

    /* renamed from: m, reason: collision with root package name */
    public static final o f14364m = new o("PADDING", 0);

    /* renamed from: n, reason: collision with root package name */
    public static final o f14365n = new o("MARGIN", 1);

    /* renamed from: o, reason: collision with root package name */
    private static final /* synthetic */ o[] f14366o;

    /* renamed from: p, reason: collision with root package name */
    private static final /* synthetic */ EnumEntries f14367p;

    static {
        o[] oVarArrE = e();
        f14366o = oVarArrE;
        f14367p = Z4.a.a(oVarArrE);
    }

    private o(String str, int i6) {
    }

    private static final /* synthetic */ o[] e() {
        return new o[]{f14364m, f14365n};
    }

    public static o valueOf(String str) {
        return (o) Enum.valueOf(o.class, str);
    }

    public static o[] values() {
        return (o[]) f14366o.clone();
    }
}
