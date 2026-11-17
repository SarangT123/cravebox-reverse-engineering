package c2;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: c2.i, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0726i {

    /* renamed from: a, reason: collision with root package name */
    private final String f9675a;

    /* renamed from: b, reason: collision with root package name */
    private final String f9676b;

    public C0726i(String str) {
        this(str, null);
    }

    public C0726i(String str, String str2) {
        AbstractC0733p.m(str, "log tag cannot be null");
        AbstractC0733p.c(str.length() <= 23, "tag \"%s\" is longer than the %d character maximum", str, 23);
        this.f9675a = str;
        this.f9676b = (str2 == null || str2.length() <= 0) ? null : str2;
    }
}
