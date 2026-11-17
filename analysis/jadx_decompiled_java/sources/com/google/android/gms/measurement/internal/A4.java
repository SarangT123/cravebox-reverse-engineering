package com.google.android.gms.measurement.internal;

import c2.AbstractC0733p;
import java.net.URL;
import java.util.Map;
import java.util.Objects;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
final class A4 implements Runnable {

    /* renamed from: m, reason: collision with root package name */
    private final URL f12244m;

    /* renamed from: n, reason: collision with root package name */
    private final byte[] f12245n;

    /* renamed from: o, reason: collision with root package name */
    private final InterfaceC1309y4 f12246o;

    /* renamed from: p, reason: collision with root package name */
    private final String f12247p;

    /* renamed from: q, reason: collision with root package name */
    private final Map f12248q;

    /* renamed from: r, reason: collision with root package name */
    final /* synthetic */ B4 f12249r;

    public A4(B4 b42, String str, URL url, byte[] bArr, Map map, InterfaceC1309y4 interfaceC1309y4) {
        Objects.requireNonNull(b42);
        this.f12249r = b42;
        AbstractC0733p.f(str);
        AbstractC0733p.l(url);
        AbstractC0733p.l(interfaceC1309y4);
        this.f12244m = url;
        this.f12245n = bArr;
        this.f12246o = interfaceC1309y4;
        this.f12247p = str;
        this.f12248q = map;
    }

    private final void b(final int i6, final Exception exc, final byte[] bArr, final Map map) {
        this.f12249r.f12243a.b().t(new Runnable() { // from class: com.google.android.gms.measurement.internal.z4
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f13443m.a(i6, exc, bArr, map);
            }
        });
    }

    final /* synthetic */ void a(int i6, Exception exc, byte[] bArr, Map map) {
        this.f12246o.a(this.f12247p, i6, exc, bArr, map);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0135 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:96:0x015d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r5v21 */
    /* JADX WARN: Type inference failed for: r5v22 */
    /* JADX WARN: Type inference failed for: r5v23 */
    /* JADX WARN: Type inference failed for: r5v27 */
    /* JADX WARN: Type inference failed for: r5v28 */
    /* JADX WARN: Type inference failed for: r5v29 */
    /* JADX WARN: Type inference failed for: r5v30 */
    /* JADX WARN: Type inference failed for: r5v31 */
    /* JADX WARN: Type inference failed for: r5v5, types: [java.io.OutputStream] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void run() throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 384
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.A4.run():void");
    }
}
