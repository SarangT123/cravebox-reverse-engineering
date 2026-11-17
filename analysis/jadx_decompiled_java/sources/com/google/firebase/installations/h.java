package com.google.firebase.installations;

import android.text.TextUtils;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import t3.AbstractC1933d;
import v3.InterfaceC2002a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class h {

    /* renamed from: b, reason: collision with root package name */
    public static final long f13681b = TimeUnit.HOURS.toSeconds(1);

    /* renamed from: c, reason: collision with root package name */
    private static final Pattern f13682c = Pattern.compile("\\AA[\\w-]{38}\\z");

    /* renamed from: d, reason: collision with root package name */
    private static h f13683d;

    /* renamed from: a, reason: collision with root package name */
    private final InterfaceC2002a f13684a;

    private h(InterfaceC2002a interfaceC2002a) {
        this.f13684a = interfaceC2002a;
    }

    public static h c() {
        return d(v3.b.b());
    }

    public static h d(InterfaceC2002a interfaceC2002a) {
        if (f13683d == null) {
            f13683d = new h(interfaceC2002a);
        }
        return f13683d;
    }

    static boolean g(String str) {
        return f13682c.matcher(str).matches();
    }

    static boolean h(String str) {
        return str.contains(":");
    }

    public long a() {
        return this.f13684a.a();
    }

    public long b() {
        return TimeUnit.MILLISECONDS.toSeconds(a());
    }

    public long e() {
        return (long) (Math.random() * 1000.0d);
    }

    public boolean f(AbstractC1933d abstractC1933d) {
        return TextUtils.isEmpty(abstractC1933d.b()) || abstractC1933d.h() + abstractC1933d.c() < b() + f13681b;
    }
}
