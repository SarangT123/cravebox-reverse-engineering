package com.google.android.gms.internal.measurement;

import com.facebook.react.uimanager.events.PointerEventHelper;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'o' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:451)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:395)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:324)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:262)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:151)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: com.google.android.gms.internal.measurement.d5, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC0943d5 {

    /* renamed from: n, reason: collision with root package name */
    public static final EnumC0943d5 f11877n;

    /* renamed from: o, reason: collision with root package name */
    public static final EnumC0943d5 f11878o;

    /* renamed from: p, reason: collision with root package name */
    public static final EnumC0943d5 f11879p;

    /* renamed from: q, reason: collision with root package name */
    public static final EnumC0943d5 f11880q;

    /* renamed from: r, reason: collision with root package name */
    public static final EnumC0943d5 f11881r;

    /* renamed from: s, reason: collision with root package name */
    public static final EnumC0943d5 f11882s;

    /* renamed from: t, reason: collision with root package name */
    public static final EnumC0943d5 f11883t;

    /* renamed from: u, reason: collision with root package name */
    public static final EnumC0943d5 f11884u;

    /* renamed from: v, reason: collision with root package name */
    public static final EnumC0943d5 f11885v;

    /* renamed from: w, reason: collision with root package name */
    public static final EnumC0943d5 f11886w;

    /* renamed from: x, reason: collision with root package name */
    private static final /* synthetic */ EnumC0943d5[] f11887x;

    /* renamed from: m, reason: collision with root package name */
    private final Class f11888m;

    static {
        EnumC0943d5 enumC0943d5 = new EnumC0943d5("VOID", 0, Void.class, Void.class, null);
        f11877n = enumC0943d5;
        Class cls = Integer.TYPE;
        EnumC0943d5 enumC0943d52 = new EnumC0943d5("INT", 1, cls, Integer.class, 0);
        f11878o = enumC0943d52;
        EnumC0943d5 enumC0943d53 = new EnumC0943d5("LONG", 2, Long.TYPE, Long.class, 0L);
        f11879p = enumC0943d53;
        EnumC0943d5 enumC0943d54 = new EnumC0943d5("FLOAT", 3, Float.TYPE, Float.class, Float.valueOf(0.0f));
        f11880q = enumC0943d54;
        EnumC0943d5 enumC0943d55 = new EnumC0943d5("DOUBLE", 4, Double.TYPE, Double.class, Double.valueOf(0.0d));
        f11881r = enumC0943d55;
        EnumC0943d5 enumC0943d56 = new EnumC0943d5("BOOLEAN", 5, Boolean.TYPE, Boolean.class, Boolean.FALSE);
        f11882s = enumC0943d56;
        EnumC0943d5 enumC0943d57 = new EnumC0943d5("STRING", 6, String.class, String.class, PointerEventHelper.POINTER_TYPE_UNKNOWN);
        f11883t = enumC0943d57;
        EnumC0943d5 enumC0943d58 = new EnumC0943d5("BYTE_STRING", 7, B4.class, B4.class, B4.f11440n);
        f11884u = enumC0943d58;
        EnumC0943d5 enumC0943d59 = new EnumC0943d5("ENUM", 8, cls, Integer.class, null);
        f11885v = enumC0943d59;
        EnumC0943d5 enumC0943d510 = new EnumC0943d5("MESSAGE", 9, Object.class, Object.class, null);
        f11886w = enumC0943d510;
        f11887x = new EnumC0943d5[]{enumC0943d5, enumC0943d52, enumC0943d53, enumC0943d54, enumC0943d55, enumC0943d56, enumC0943d57, enumC0943d58, enumC0943d59, enumC0943d510};
    }

    private EnumC0943d5(String str, int i6, Class cls, Class cls2, Object obj) {
        this.f11888m = cls2;
    }

    public static EnumC0943d5[] values() {
        return (EnumC0943d5[]) f11887x.clone();
    }

    public final Class e() {
        return this.f11888m;
    }
}
