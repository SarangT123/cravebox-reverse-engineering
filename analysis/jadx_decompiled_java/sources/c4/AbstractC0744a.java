package c4;

import java.util.Date;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: c4.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0744a {
    public static Date a(long j6) {
        return new Date(j6 * 1000);
    }

    public static long b(Date date) {
        return date.getTime() / 1000;
    }
}
