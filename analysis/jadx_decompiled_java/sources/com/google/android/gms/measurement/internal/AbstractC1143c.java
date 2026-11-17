package com.google.android.gms.measurement.internal;

import c2.AbstractC0733p;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.regex.PatternSyntaxException;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: com.google.android.gms.measurement.internal.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
abstract class AbstractC1143c {

    /* renamed from: a, reason: collision with root package name */
    final String f12743a;

    /* renamed from: b, reason: collision with root package name */
    final int f12744b;

    /* renamed from: c, reason: collision with root package name */
    Boolean f12745c;

    /* renamed from: d, reason: collision with root package name */
    Boolean f12746d;

    /* renamed from: e, reason: collision with root package name */
    Long f12747e;

    /* renamed from: f, reason: collision with root package name */
    Long f12748f;

    AbstractC1143c(String str, int i6) {
        this.f12743a = str;
        this.f12744b = i6;
    }

    private static Boolean d(String str, int i6, boolean z6, String str2, List list, String str3, C1252q2 c1252q2) {
        if (i6 == 7) {
            if (list == null || list.isEmpty()) {
                return null;
            }
        } else if (str2 == null) {
            return null;
        }
        if (!z6 && i6 != 2) {
            str = str.toUpperCase(Locale.ENGLISH);
        }
        switch (i6 - 1) {
            case 1:
                if (str3 != null) {
                    try {
                        break;
                    } catch (PatternSyntaxException unused) {
                        if (c1252q2 != null) {
                            c1252q2.r().b("Invalid regular expression in REGEXP audience filter. expression", str3);
                        }
                        return null;
                    }
                }
                break;
            case 6:
                if (list != null) {
                    break;
                }
                break;
        }
        return null;
    }

    static Boolean e(Boolean bool, boolean z6) {
        if (bool == null) {
            return null;
        }
        return Boolean.valueOf(bool.booleanValue() != z6);
    }

    static Boolean f(String str, com.google.android.gms.internal.measurement.J1 j12, C1252q2 c1252q2) {
        List list;
        AbstractC0733p.l(j12);
        if (str == null || !j12.E() || j12.O() == 1 || (j12.O() != 7 ? !j12.G() : j12.L() == 0)) {
            return null;
        }
        int iO = j12.O();
        boolean zJ = j12.J();
        String strH = (zJ || iO == 2 || iO == 7) ? j12.H() : j12.H().toUpperCase(Locale.ENGLISH);
        if (j12.L() == 0) {
            list = null;
        } else {
            List listK = j12.K();
            if (!zJ) {
                ArrayList arrayList = new ArrayList(listK.size());
                Iterator it = listK.iterator();
                while (it.hasNext()) {
                    arrayList.add(((String) it.next()).toUpperCase(Locale.ENGLISH));
                }
                listK = Collections.unmodifiableList(arrayList);
            }
            list = listK;
        }
        return d(str, iO, zJ, strH, list, iO == 2 ? strH : null, c1252q2);
    }

    static Boolean g(long j6, com.google.android.gms.internal.measurement.D1 d12) {
        try {
            return j(new BigDecimal(j6), d12, 0.0d);
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    static Boolean h(double d6, com.google.android.gms.internal.measurement.D1 d12) {
        try {
            return j(new BigDecimal(d6), d12, Math.ulp(d6));
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    static Boolean i(String str, com.google.android.gms.internal.measurement.D1 d12) {
        if (!u6.O(str)) {
            return null;
        }
        try {
            return j(new BigDecimal(str), d12, 0.0d);
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    static Boolean j(BigDecimal bigDecimal, com.google.android.gms.internal.measurement.D1 d12, double d6) {
        BigDecimal bigDecimal2;
        BigDecimal bigDecimal3;
        BigDecimal bigDecimal4;
        AbstractC0733p.l(d12);
        if (d12.E()) {
            if (d12.Q() != 1) {
                if (d12.Q() == 5) {
                    if (!d12.K() || !d12.M()) {
                        return null;
                    }
                } else if (!d12.I()) {
                    return null;
                }
                int iQ = d12.Q();
                if (d12.Q() == 5) {
                    if (u6.O(d12.L()) && u6.O(d12.N())) {
                        try {
                            BigDecimal bigDecimal5 = new BigDecimal(d12.L());
                            bigDecimal4 = new BigDecimal(d12.N());
                            bigDecimal3 = bigDecimal5;
                            bigDecimal2 = null;
                        } catch (NumberFormatException unused) {
                        }
                    }
                    return null;
                }
                if (!u6.O(d12.J())) {
                    return null;
                }
                try {
                    bigDecimal2 = new BigDecimal(d12.J());
                    bigDecimal3 = null;
                    bigDecimal4 = null;
                } catch (NumberFormatException unused2) {
                }
                if (iQ == 5) {
                    if (bigDecimal3 == null) {
                        return null;
                    }
                } else if (bigDecimal2 == null) {
                    return null;
                }
                int i6 = iQ - 1;
                if (i6 == 1) {
                    if (bigDecimal2 == null) {
                        return null;
                    }
                    return Boolean.valueOf(bigDecimal.compareTo(bigDecimal2) < 0);
                }
                if (i6 == 2) {
                    if (bigDecimal2 == null) {
                        return null;
                    }
                    return Boolean.valueOf(bigDecimal.compareTo(bigDecimal2) > 0);
                }
                if (i6 != 3) {
                    if (i6 == 4 && bigDecimal3 != null) {
                        return Boolean.valueOf(bigDecimal.compareTo(bigDecimal3) >= 0 && bigDecimal.compareTo(bigDecimal4) <= 0);
                    }
                    return null;
                }
                if (bigDecimal2 == null) {
                    return null;
                }
                if (d6 != 0.0d) {
                    return Boolean.valueOf(bigDecimal.compareTo(bigDecimal2.subtract(new BigDecimal(d6).multiply(new BigDecimal(2)))) > 0 && bigDecimal.compareTo(bigDecimal2.add(new BigDecimal(d6).multiply(new BigDecimal(2)))) < 0);
                }
                return Boolean.valueOf(bigDecimal.compareTo(bigDecimal2) == 0);
            }
        }
        return null;
    }

    abstract int a();

    abstract boolean b();

    abstract boolean c();
}
