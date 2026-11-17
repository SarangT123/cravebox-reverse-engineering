package com.google.android.gms.measurement.internal;

import java.util.Calendar;
import java.util.Locale;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class A extends B3 {

    /* renamed from: c, reason: collision with root package name */
    private long f12235c;

    /* renamed from: d, reason: collision with root package name */
    private String f12236d;

    A(X2 x22) {
        super(x22);
    }

    @Override // com.google.android.gms.measurement.internal.B3
    protected final boolean i() {
        Calendar calendar = Calendar.getInstance();
        this.f12235c = TimeUnit.MINUTES.convert(calendar.get(15) + calendar.get(16), TimeUnit.MILLISECONDS);
        Locale locale = Locale.getDefault();
        String language = locale.getLanguage();
        Locale locale2 = Locale.ENGLISH;
        String lowerCase = language.toLowerCase(locale2);
        String lowerCase2 = locale.getCountry().toLowerCase(locale2);
        StringBuilder sb = new StringBuilder(String.valueOf(lowerCase).length() + 1 + String.valueOf(lowerCase2).length());
        sb.append(lowerCase);
        sb.append("-");
        sb.append(lowerCase2);
        this.f12236d = sb.toString();
        return false;
    }

    public final long o() {
        l();
        return this.f12235c;
    }

    public final String p() {
        l();
        return this.f12236d;
    }
}
