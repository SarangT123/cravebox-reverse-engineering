package com.google.android.gms.measurement.internal;

import c2.AbstractC0733p;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
final class C {

    /* renamed from: a, reason: collision with root package name */
    final String f12304a;

    /* renamed from: b, reason: collision with root package name */
    final String f12305b;

    /* renamed from: c, reason: collision with root package name */
    final long f12306c;

    /* renamed from: d, reason: collision with root package name */
    final long f12307d;

    /* renamed from: e, reason: collision with root package name */
    final long f12308e;

    /* renamed from: f, reason: collision with root package name */
    final long f12309f;

    /* renamed from: g, reason: collision with root package name */
    final long f12310g;

    /* renamed from: h, reason: collision with root package name */
    final Long f12311h;

    /* renamed from: i, reason: collision with root package name */
    final Long f12312i;

    /* renamed from: j, reason: collision with root package name */
    final Long f12313j;

    /* renamed from: k, reason: collision with root package name */
    final Boolean f12314k;

    C(String str, String str2, long j6, long j7, long j8, long j9, long j10, Long l6, Long l7, Long l8, Boolean bool) {
        AbstractC0733p.f(str);
        AbstractC0733p.f(str2);
        AbstractC0733p.a(j6 >= 0);
        AbstractC0733p.a(j7 >= 0);
        AbstractC0733p.a(j8 >= 0);
        AbstractC0733p.a(j10 >= 0);
        this.f12304a = str;
        this.f12305b = str2;
        this.f12306c = j6;
        this.f12307d = j7;
        this.f12308e = j8;
        this.f12309f = j9;
        this.f12310g = j10;
        this.f12311h = l6;
        this.f12312i = l7;
        this.f12313j = l8;
        this.f12314k = bool;
    }

    final C a(long j6) {
        return new C(this.f12304a, this.f12305b, this.f12306c, this.f12307d, this.f12308e, j6, this.f12310g, this.f12311h, this.f12312i, this.f12313j, this.f12314k);
    }

    final C b(long j6, long j7) {
        return new C(this.f12304a, this.f12305b, this.f12306c, this.f12307d, this.f12308e, this.f12309f, j6, Long.valueOf(j7), this.f12312i, this.f12313j, this.f12314k);
    }

    final C c(Long l6, Long l7, Boolean bool) {
        return new C(this.f12304a, this.f12305b, this.f12306c, this.f12307d, this.f12308e, this.f12309f, this.f12310g, this.f12311h, l6, l7, bool);
    }
}
