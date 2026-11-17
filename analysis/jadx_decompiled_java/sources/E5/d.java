package E5;

import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.m;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    private final boolean f901a;

    /* renamed from: b, reason: collision with root package name */
    private final boolean f902b;

    /* renamed from: c, reason: collision with root package name */
    private final boolean f903c;

    /* renamed from: d, reason: collision with root package name */
    private final boolean f904d;

    /* renamed from: e, reason: collision with root package name */
    private final boolean f905e;

    /* renamed from: f, reason: collision with root package name */
    private final boolean f906f;

    /* renamed from: g, reason: collision with root package name */
    private final String f907g;

    /* renamed from: h, reason: collision with root package name */
    private final boolean f908h;

    /* renamed from: i, reason: collision with root package name */
    private final boolean f909i;

    /* renamed from: j, reason: collision with root package name */
    private final String f910j;

    /* renamed from: k, reason: collision with root package name */
    private final boolean f911k;

    /* renamed from: l, reason: collision with root package name */
    private final boolean f912l;

    /* renamed from: m, reason: collision with root package name */
    private final boolean f913m;

    /* renamed from: n, reason: collision with root package name */
    private final boolean f914n;

    /* renamed from: o, reason: collision with root package name */
    private final boolean f915o;

    /* renamed from: p, reason: collision with root package name */
    private a f916p;

    public d(boolean z6, boolean z7, boolean z8, boolean z9, boolean z10, boolean z11, String prettyPrintIndent, boolean z12, boolean z13, String classDiscriminator, boolean z14, boolean z15, g gVar, boolean z16, boolean z17, boolean z18, a classDiscriminatorMode) {
        m.f(prettyPrintIndent, "prettyPrintIndent");
        m.f(classDiscriminator, "classDiscriminator");
        m.f(classDiscriminatorMode, "classDiscriminatorMode");
        this.f901a = z6;
        this.f902b = z7;
        this.f903c = z8;
        this.f904d = z9;
        this.f905e = z10;
        this.f906f = z11;
        this.f907g = prettyPrintIndent;
        this.f908h = z12;
        this.f909i = z13;
        this.f910j = classDiscriminator;
        this.f911k = z14;
        this.f912l = z15;
        this.f913m = z16;
        this.f914n = z17;
        this.f915o = z18;
        this.f916p = classDiscriminatorMode;
    }

    public final boolean a() {
        return this.f915o;
    }

    public final boolean b() {
        return this.f911k;
    }

    public final boolean c() {
        return this.f904d;
    }

    public final boolean d() {
        return this.f914n;
    }

    public final String e() {
        return this.f910j;
    }

    public final a f() {
        return this.f916p;
    }

    public final boolean g() {
        return this.f908h;
    }

    public final boolean h() {
        return this.f913m;
    }

    public final boolean i() {
        return this.f901a;
    }

    public final boolean j() {
        return this.f906f;
    }

    public final boolean k() {
        return this.f902b;
    }

    public final g l() {
        return null;
    }

    public final boolean m() {
        return this.f905e;
    }

    public final String n() {
        return this.f907g;
    }

    public final boolean o() {
        return this.f912l;
    }

    public final boolean p() {
        return this.f909i;
    }

    public final boolean q() {
        return this.f903c;
    }

    public String toString() {
        return "JsonConfiguration(encodeDefaults=" + this.f901a + ", ignoreUnknownKeys=" + this.f902b + ", isLenient=" + this.f903c + ", allowStructuredMapKeys=" + this.f904d + ", prettyPrint=" + this.f905e + ", explicitNulls=" + this.f906f + ", prettyPrintIndent='" + this.f907g + "', coerceInputValues=" + this.f908h + ", useArrayPolymorphism=" + this.f909i + ", classDiscriminator='" + this.f910j + "', allowSpecialFloatingPointValues=" + this.f911k + ", useAlternativeNames=" + this.f912l + ", namingStrategy=" + ((Object) null) + ", decodeEnumsCaseInsensitive=" + this.f913m + ", allowTrailingComma=" + this.f914n + ", allowComments=" + this.f915o + ", classDiscriminatorMode=" + this.f916p + ')';
    }

    public /* synthetic */ d(boolean z6, boolean z7, boolean z8, boolean z9, boolean z10, boolean z11, String str, boolean z12, boolean z13, String str2, boolean z14, boolean z15, g gVar, boolean z16, boolean z17, boolean z18, a aVar, int i6, DefaultConstructorMarker defaultConstructorMarker) {
        this((i6 & 1) != 0 ? false : z6, (i6 & 2) != 0 ? false : z7, (i6 & 4) != 0 ? false : z8, (i6 & 8) != 0 ? false : z9, (i6 & 16) != 0 ? false : z10, (i6 & 32) != 0 ? true : z11, (i6 & 64) != 0 ? "    " : str, (i6 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT) != 0 ? false : z12, (i6 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER) != 0 ? false : z13, (i6 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_PADDING) != 0 ? "type" : str2, (i6 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_OVERFLOW_INSET) != 0 ? false : z14, (i6 & 2048) == 0 ? z15 : true, (i6 & 4096) != 0 ? null : gVar, (i6 & 8192) != 0 ? false : z16, (i6 & 16384) != 0 ? false : z17, (i6 & 32768) != 0 ? false : z18, (i6 & 65536) != 0 ? a.f894o : aVar);
    }
}
