package com.google.android.gms.measurement.internal;

import S1.a;
import android.content.pm.PackageManager;
import android.util.Pair;
import com.facebook.react.uimanager.events.PointerEventHelper;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: com.google.android.gms.measurement.internal.y5, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1310y5 extends AbstractC1142b6 {

    /* renamed from: d, reason: collision with root package name */
    private final Map f13423d;

    /* renamed from: e, reason: collision with root package name */
    public final B2 f13424e;

    /* renamed from: f, reason: collision with root package name */
    public final B2 f13425f;

    /* renamed from: g, reason: collision with root package name */
    public final B2 f13426g;

    /* renamed from: h, reason: collision with root package name */
    public final B2 f13427h;

    /* renamed from: i, reason: collision with root package name */
    public final B2 f13428i;

    /* renamed from: j, reason: collision with root package name */
    public final B2 f13429j;

    C1310y5(q6 q6Var) {
        super(q6Var);
        this.f13423d = new HashMap();
        E2 e2X = this.f12243a.x();
        Objects.requireNonNull(e2X);
        this.f13424e = new B2(e2X, "last_delete_stale", 0L);
        E2 e2X2 = this.f12243a.x();
        Objects.requireNonNull(e2X2);
        this.f13425f = new B2(e2X2, "last_delete_stale_batch", 0L);
        E2 e2X3 = this.f12243a.x();
        Objects.requireNonNull(e2X3);
        this.f13426g = new B2(e2X3, "backoff", 0L);
        E2 e2X4 = this.f12243a.x();
        Objects.requireNonNull(e2X4);
        this.f13427h = new B2(e2X4, "last_upload", 0L);
        E2 e2X5 = this.f12243a.x();
        Objects.requireNonNull(e2X5);
        this.f13428i = new B2(e2X5, "last_upload_attempt", 0L);
        E2 e2X6 = this.f12243a.x();
        Objects.requireNonNull(e2X6);
        this.f13429j = new B2(e2X6, "midnight_offset", 0L);
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC1142b6
    protected final boolean l() {
        return false;
    }

    final Pair m(String str, E3 e32) {
        return e32.o(u2.v.AD_STORAGE) ? n(str) : new Pair(PointerEventHelper.POINTER_TYPE_UNKNOWN, Boolean.FALSE);
    }

    final Pair n(String str) {
        C1303x5 c1303x5;
        a.C0089a c0089aA;
        h();
        X2 x22 = this.f12243a;
        long jC = x22.f().c();
        C1303x5 c1303x52 = (C1303x5) this.f13423d.get(str);
        if (c1303x52 != null && jC < c1303x52.f13404c) {
            return new Pair(c1303x52.f13402a, Boolean.valueOf(c1303x52.f13403b));
        }
        S1.a.b(true);
        long jD = x22.w().D(str, AbstractC1154d2.f12828b) + jC;
        try {
            try {
                c0089aA = S1.a.a(x22.e());
            } catch (PackageManager.NameNotFoundException unused) {
                c0089aA = null;
                if (c1303x52 != null && jC < c1303x52.f13404c + this.f12243a.w().D(str, AbstractC1154d2.f12831c)) {
                    return new Pair(c1303x52.f13402a, Boolean.valueOf(c1303x52.f13403b));
                }
            }
        } catch (Exception e6) {
            this.f12243a.a().v().b("Unable to get advertising id", e6);
            c1303x5 = new C1303x5(PointerEventHelper.POINTER_TYPE_UNKNOWN, false, jD);
        }
        if (c0089aA == null) {
            return new Pair("00000000-0000-0000-0000-000000000000", Boolean.FALSE);
        }
        String strA = c0089aA.a();
        c1303x5 = strA != null ? new C1303x5(strA, c0089aA.b(), jD) : new C1303x5(PointerEventHelper.POINTER_TYPE_UNKNOWN, c0089aA.b(), jD);
        this.f13423d.put(str, c1303x5);
        S1.a.b(false);
        return new Pair(c1303x5.f13402a, Boolean.valueOf(c1303x5.f13403b));
    }

    final String o(String str, boolean z6) throws NoSuchAlgorithmException {
        h();
        String str2 = z6 ? (String) n(str).first : "00000000-0000-0000-0000-000000000000";
        MessageDigest messageDigestC = z6.C();
        if (messageDigestC == null) {
            return null;
        }
        return String.format(Locale.US, "%032X", new BigInteger(1, messageDigestC.digest(str2.getBytes())));
    }
}
