package androidx.datastore.preferences.protobuf;

import com.facebook.react.uimanager.events.PointerEventHelper;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'q' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:451)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:395)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:324)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:262)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:151)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: androidx.datastore.preferences.protobuf.u, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC0605u {

    /* renamed from: p, reason: collision with root package name */
    public static final EnumC0605u f8606p;

    /* renamed from: q, reason: collision with root package name */
    public static final EnumC0605u f8607q;

    /* renamed from: r, reason: collision with root package name */
    public static final EnumC0605u f8608r;

    /* renamed from: s, reason: collision with root package name */
    public static final EnumC0605u f8609s;

    /* renamed from: t, reason: collision with root package name */
    public static final EnumC0605u f8610t;

    /* renamed from: u, reason: collision with root package name */
    public static final EnumC0605u f8611u;

    /* renamed from: v, reason: collision with root package name */
    public static final EnumC0605u f8612v;

    /* renamed from: w, reason: collision with root package name */
    public static final EnumC0605u f8613w;

    /* renamed from: x, reason: collision with root package name */
    public static final EnumC0605u f8614x;

    /* renamed from: y, reason: collision with root package name */
    public static final EnumC0605u f8615y;

    /* renamed from: z, reason: collision with root package name */
    private static final /* synthetic */ EnumC0605u[] f8616z;

    /* renamed from: m, reason: collision with root package name */
    private final Class f8617m;

    /* renamed from: n, reason: collision with root package name */
    private final Class f8618n;

    /* renamed from: o, reason: collision with root package name */
    private final Object f8619o;

    static {
        EnumC0605u enumC0605u = new EnumC0605u("VOID", 0, Void.class, Void.class, null);
        f8606p = enumC0605u;
        Class cls = Integer.TYPE;
        EnumC0605u enumC0605u2 = new EnumC0605u("INT", 1, cls, Integer.class, 0);
        f8607q = enumC0605u2;
        EnumC0605u enumC0605u3 = new EnumC0605u("LONG", 2, Long.TYPE, Long.class, 0L);
        f8608r = enumC0605u3;
        EnumC0605u enumC0605u4 = new EnumC0605u("FLOAT", 3, Float.TYPE, Float.class, Float.valueOf(0.0f));
        f8609s = enumC0605u4;
        EnumC0605u enumC0605u5 = new EnumC0605u("DOUBLE", 4, Double.TYPE, Double.class, Double.valueOf(0.0d));
        f8610t = enumC0605u5;
        EnumC0605u enumC0605u6 = new EnumC0605u("BOOLEAN", 5, Boolean.TYPE, Boolean.class, Boolean.FALSE);
        f8611u = enumC0605u6;
        EnumC0605u enumC0605u7 = new EnumC0605u("STRING", 6, String.class, String.class, PointerEventHelper.POINTER_TYPE_UNKNOWN);
        f8612v = enumC0605u7;
        EnumC0605u enumC0605u8 = new EnumC0605u("BYTE_STRING", 7, AbstractC0591f.class, AbstractC0591f.class, AbstractC0591f.f8403n);
        f8613w = enumC0605u8;
        EnumC0605u enumC0605u9 = new EnumC0605u("ENUM", 8, cls, Integer.class, null);
        f8614x = enumC0605u9;
        EnumC0605u enumC0605u10 = new EnumC0605u("MESSAGE", 9, Object.class, Object.class, null);
        f8615y = enumC0605u10;
        f8616z = new EnumC0605u[]{enumC0605u, enumC0605u2, enumC0605u3, enumC0605u4, enumC0605u5, enumC0605u6, enumC0605u7, enumC0605u8, enumC0605u9, enumC0605u10};
    }

    private EnumC0605u(String str, int i6, Class cls, Class cls2, Object obj) {
        this.f8617m = cls;
        this.f8618n = cls2;
        this.f8619o = obj;
    }

    public static EnumC0605u valueOf(String str) {
        return (EnumC0605u) Enum.valueOf(EnumC0605u.class, str);
    }

    public static EnumC0605u[] values() {
        return (EnumC0605u[]) f8616z.clone();
    }

    public Class e() {
        return this.f8618n;
    }
}
