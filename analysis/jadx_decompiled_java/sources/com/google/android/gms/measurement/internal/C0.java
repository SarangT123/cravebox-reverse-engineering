package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import c2.AbstractC0733p;
import java.util.Iterator;
import java.util.Map;
import m.C1679a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class C0 extends E1 {

    /* renamed from: b, reason: collision with root package name */
    private final Map f12315b;

    /* renamed from: c, reason: collision with root package name */
    private final Map f12316c;

    /* renamed from: d, reason: collision with root package name */
    private long f12317d;

    public C0(X2 x22) {
        super(x22);
        this.f12316c = new C1679a();
        this.f12315b = new C1679a();
    }

    private final void o(long j6, E4 e42) {
        if (e42 == null) {
            this.f12243a.a().w().a("Not logging ad exposure. No active activity");
            return;
        }
        if (j6 < 1000) {
            this.f12243a.a().w().b("Not logging ad exposure. Less than 1000 ms. exposure", Long.valueOf(j6));
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putLong("_xt", j6);
        z6.k0(e42, bundle, true);
        this.f12243a.B().t("am", "_xa", bundle);
    }

    private final void p(String str, long j6, E4 e42) {
        if (e42 == null) {
            this.f12243a.a().w().a("Not logging ad unit exposure. No active activity");
            return;
        }
        if (j6 < 1000) {
            this.f12243a.a().w().b("Not logging ad unit exposure. Less than 1000 ms. exposure", Long.valueOf(j6));
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putString("_ai", str);
        bundle.putLong("_xt", j6);
        z6.k0(e42, bundle, true);
        this.f12243a.B().t("am", "_xu", bundle);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: q, reason: merged with bridge method [inline-methods] */
    public final void n(long j6) {
        Map map = this.f12315b;
        Iterator it = map.keySet().iterator();
        while (it.hasNext()) {
            map.put((String) it.next(), Long.valueOf(j6));
        }
        if (map.isEmpty()) {
            return;
        }
        this.f12317d = j6;
    }

    public final void i(String str, long j6) {
        if (str == null || str.length() == 0) {
            this.f12243a.a().o().a("Ad unit id must be a non-empty string");
        } else {
            this.f12243a.b().t(new RunnableC1127a(this, str, j6));
        }
    }

    public final void j(String str, long j6) {
        if (str == null || str.length() == 0) {
            this.f12243a.a().o().a("Ad unit id must be a non-empty string");
        } else {
            this.f12243a.b().t(new RunnableC1311z(this, str, j6));
        }
    }

    public final void k(long j6) {
        E4 e4Q = this.f12243a.I().q(false);
        Map map = this.f12315b;
        for (String str : map.keySet()) {
            p(str, j6 - ((Long) map.get(str)).longValue(), e4Q);
        }
        if (!map.isEmpty()) {
            o(j6 - this.f12317d, e4Q);
        }
        n(j6);
    }

    final /* synthetic */ void l(String str, long j6) {
        h();
        AbstractC0733p.f(str);
        Map map = this.f12316c;
        if (map.isEmpty()) {
            this.f12317d = j6;
        }
        Integer num = (Integer) map.get(str);
        if (num != null) {
            map.put(str, Integer.valueOf(num.intValue() + 1));
        } else if (map.size() >= 100) {
            this.f12243a.a().r().a("Too many ads visible");
        } else {
            map.put(str, 1);
            this.f12315b.put(str, Long.valueOf(j6));
        }
    }

    final /* synthetic */ void m(String str, long j6) {
        h();
        AbstractC0733p.f(str);
        Map map = this.f12316c;
        Integer num = (Integer) map.get(str);
        if (num == null) {
            this.f12243a.a().o().b("Call to endAdUnitExposure for unknown ad unit id", str);
            return;
        }
        E4 e4Q = this.f12243a.I().q(false);
        int iIntValue = num.intValue() - 1;
        if (iIntValue != 0) {
            map.put(str, Integer.valueOf(iIntValue));
            return;
        }
        map.remove(str);
        Map map2 = this.f12315b;
        Long l6 = (Long) map2.get(str);
        if (l6 == null) {
            this.f12243a.a().o().a("First ad unit exposure time was never set");
        } else {
            long jLongValue = j6 - l6.longValue();
            map2.remove(str);
            p(str, jLongValue, e4Q);
        }
        if (map.isEmpty()) {
            long j7 = this.f12317d;
            if (j7 == 0) {
                this.f12243a.a().o().a("First ad exposure time was never set");
            } else {
                o(j6 - j7, e4Q);
                this.f12317d = 0L;
            }
        }
    }
}
