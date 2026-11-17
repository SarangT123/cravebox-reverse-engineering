package com.google.android.gms.measurement.internal;

import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import c2.AbstractC0733p;
import com.facebook.react.devsupport.StackTraceHelper;
import com.facebook.react.uimanager.events.PointerEventHelper;
import com.facebook.react.views.textinput.ReactEditTextInputConnectionWrapper;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.internal.measurement.C0919b;
import com.google.android.gms.internal.measurement.C0941d3;
import com.google.android.gms.internal.measurement.C0959f3;
import com.google.android.gms.internal.measurement.C1028n3;
import com.google.android.gms.internal.measurement.C1036o3;
import com.google.android.gms.internal.measurement.C1044p3;
import com.google.android.gms.internal.measurement.C1082u2;
import com.google.android.gms.internal.measurement.C1105x1;
import com.google.android.gms.internal.measurement.C1114y2;
import com.google.android.gms.internal.measurement.C1121z1;
import com.google.android.gms.internal.measurement.InterfaceC1069s5;
import com.google.android.gms.internal.measurement.X6;
import com.google.android.gms.internal.measurement.k7;
import com.microsoft.codepush.react.CodePushConstants;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.zip.GZIPOutputStream;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class u6 extends AbstractC1142b6 {
    u6(q6 q6Var) {
        super(q6Var);
    }

    private static final String A(boolean z6, boolean z7, boolean z8) {
        StringBuilder sb = new StringBuilder();
        if (z6) {
            sb.append("Dynamic ");
        }
        if (z7) {
            sb.append("Sequence ");
        }
        if (z8) {
            sb.append("Session-Scoped ");
        }
        return sb.toString();
    }

    private static final Object B(com.google.android.gms.internal.measurement.Q2 q22) {
        if (q22.H()) {
            return q22.I();
        }
        if (q22.J()) {
            return Long.valueOf(q22.K());
        }
        if (q22.N()) {
            return Double.valueOf(q22.O());
        }
        if (q22.Q() > 0) {
            return Y(q22.P());
        }
        return null;
    }

    private static final void C(Uri.Builder builder, String[] strArr, Bundle bundle, Set set) {
        for (String str : strArr) {
            String[] strArrSplit = str.split(",");
            String str2 = strArrSplit[0];
            String str3 = strArrSplit[strArrSplit.length - 1];
            String string = bundle.getString(str2);
            if (string != null) {
                z(builder, str3, string, set);
            }
        }
    }

    private static final void D(StringBuilder sb, int i6, String str, C0941d3 c0941d3) {
        if (c0941d3 == null) {
            return;
        }
        y(sb, 3);
        sb.append(str);
        sb.append(" {\n");
        if (c0941d3.I() != 0) {
            y(sb, 4);
            sb.append("results: ");
            int i7 = 0;
            for (Long l6 : c0941d3.H()) {
                int i8 = i7 + 1;
                if (i7 != 0) {
                    sb.append(", ");
                }
                sb.append(l6);
                i7 = i8;
            }
            sb.append('\n');
        }
        if (c0941d3.G() != 0) {
            y(sb, 4);
            sb.append("status: ");
            int i9 = 0;
            for (Long l7 : c0941d3.E()) {
                int i10 = i9 + 1;
                if (i9 != 0) {
                    sb.append(", ");
                }
                sb.append(l7);
                i9 = i10;
            }
            sb.append('\n');
        }
        if (c0941d3.K() != 0) {
            y(sb, 4);
            sb.append("dynamic_filter_timestamps: {");
            int i11 = 0;
            for (com.google.android.gms.internal.measurement.K2 k22 : c0941d3.J()) {
                int i12 = i11 + 1;
                if (i11 != 0) {
                    sb.append(", ");
                }
                sb.append(k22.E() ? Integer.valueOf(k22.G()) : null);
                sb.append(":");
                sb.append(k22.H() ? Long.valueOf(k22.I()) : null);
                i11 = i12;
            }
            sb.append("}\n");
        }
        if (c0941d3.M() != 0) {
            y(sb, 4);
            sb.append("sequence_filter_timestamps: {");
            int i13 = 0;
            for (C0959f3 c0959f3 : c0941d3.L()) {
                int i14 = i13 + 1;
                if (i13 != 0) {
                    sb.append(", ");
                }
                sb.append(c0959f3.E() ? Integer.valueOf(c0959f3.G()) : null);
                sb.append(": [");
                Iterator it = c0959f3.H().iterator();
                int i15 = 0;
                while (it.hasNext()) {
                    long jLongValue = ((Long) it.next()).longValue();
                    int i16 = i15 + 1;
                    if (i15 != 0) {
                        sb.append(", ");
                    }
                    sb.append(jLongValue);
                    i15 = i16;
                }
                sb.append("]");
                i13 = i14;
            }
            sb.append("}\n");
        }
        y(sb, 3);
        sb.append("}\n");
    }

    private static final void E(StringBuilder sb, int i6, String str, Object obj) {
        if (obj == null) {
            return;
        }
        y(sb, i6 + 1);
        sb.append(str);
        sb.append(": ");
        sb.append(obj);
        sb.append('\n');
    }

    private static final void F(StringBuilder sb, int i6, String str, com.google.android.gms.internal.measurement.D1 d12) {
        if (d12 == null) {
            return;
        }
        y(sb, i6);
        sb.append(str);
        sb.append(" {\n");
        if (d12.E()) {
            int iQ = d12.Q();
            E(sb, i6, "comparison_type", iQ != 1 ? iQ != 2 ? iQ != 3 ? iQ != 4 ? "BETWEEN" : "EQUAL" : "GREATER_THAN" : "LESS_THAN" : "UNKNOWN_COMPARISON_TYPE");
        }
        if (d12.G()) {
            E(sb, i6, "match_as_float", Boolean.valueOf(d12.H()));
        }
        if (d12.I()) {
            E(sb, i6, "comparison_value", d12.J());
        }
        if (d12.K()) {
            E(sb, i6, "min_comparison_value", d12.L());
        }
        if (d12.M()) {
            E(sb, i6, "max_comparison_value", d12.N());
        }
        y(sb, i6);
        sb.append("}\n");
    }

    static boolean O(String str) {
        return str != null && str.matches("([+-])?([0-9]+\\.?[0-9]*|[0-9]*\\.?[0-9]+)") && str.length() <= 310;
    }

    static boolean P(List list, int i6) {
        if (i6 < list.size() * 64) {
            return ((1 << (i6 % 64)) & ((Long) list.get(i6 / 64)).longValue()) != 0;
        }
        return false;
    }

    static List Q(BitSet bitSet) {
        int length = (bitSet.length() + 63) / 64;
        ArrayList arrayList = new ArrayList(length);
        for (int i6 = 0; i6 < length; i6++) {
            long j6 = 0;
            for (int i7 = 0; i7 < 64; i7++) {
                int i8 = (i6 * 64) + i7;
                if (i8 >= bitSet.length()) {
                    break;
                }
                if (bitSet.get(i8)) {
                    j6 |= 1 << i7;
                }
            }
            arrayList.add(Long.valueOf(j6));
        }
        return arrayList;
    }

    static InterfaceC1069s5 W(InterfaceC1069s5 interfaceC1069s5, byte[] bArr) {
        com.google.android.gms.internal.measurement.J4 j4A = com.google.android.gms.internal.measurement.J4.a();
        return j4A != null ? interfaceC1069s5.x(bArr, j4A) : interfaceC1069s5.F(bArr);
    }

    static int X(com.google.android.gms.internal.measurement.X2 x22, String str) {
        for (int i6 = 0; i6 < x22.Z0(); i6++) {
            if (str.equals(x22.a1(i6).H())) {
                return i6;
            }
        }
        return -1;
    }

    static Bundle[] Y(List list) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            com.google.android.gms.internal.measurement.Q2 q22 = (com.google.android.gms.internal.measurement.Q2) it.next();
            if (q22 != null) {
                Bundle bundle = new Bundle();
                for (com.google.android.gms.internal.measurement.Q2 q23 : q22.P()) {
                    if (q23.H()) {
                        bundle.putString(q23.G(), q23.I());
                    } else if (q23.J()) {
                        bundle.putLong(q23.G(), q23.K());
                    } else if (q23.N()) {
                        bundle.putDouble(q23.G(), q23.O());
                    }
                }
                if (!bundle.isEmpty()) {
                    arrayList.add(bundle);
                }
            }
        }
        return (Bundle[]) arrayList.toArray(new Bundle[arrayList.size()]);
    }

    static final void o(com.google.android.gms.internal.measurement.L2 l22, String str, Object obj) {
        List listS = l22.s();
        int i6 = 0;
        while (true) {
            if (i6 >= listS.size()) {
                i6 = -1;
                break;
            } else if (str.equals(((com.google.android.gms.internal.measurement.Q2) listS.get(i6)).G())) {
                break;
            } else {
                i6++;
            }
        }
        com.google.android.gms.internal.measurement.P2 p2R = com.google.android.gms.internal.measurement.Q2.R();
        p2R.u(str);
        p2R.A(((Long) obj).longValue());
        if (i6 >= 0) {
            l22.z(i6, p2R);
        } else {
            l22.B(p2R);
        }
    }

    static final boolean p(G g6, B6 b6) {
        AbstractC0733p.l(g6);
        AbstractC0733p.l(b6);
        return !TextUtils.isEmpty(b6.f12291n);
    }

    static final Bundle q(List list) {
        Bundle bundle = new Bundle();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            com.google.android.gms.internal.measurement.Q2 q22 = (com.google.android.gms.internal.measurement.Q2) it.next();
            String strG = q22.G();
            if (q22.N()) {
                bundle.putDouble(strG, q22.O());
            } else if (q22.L()) {
                bundle.putFloat(strG, q22.M());
            } else if (q22.H()) {
                bundle.putString(strG, q22.I());
            } else if (q22.J()) {
                bundle.putLong(strG, q22.K());
            }
        }
        return bundle;
    }

    static final com.google.android.gms.internal.measurement.Q2 r(com.google.android.gms.internal.measurement.M2 m22, String str) {
        for (com.google.android.gms.internal.measurement.Q2 q22 : m22.E()) {
            if (q22.G().equals(str)) {
                return q22;
            }
        }
        return null;
    }

    static final Map s(com.google.android.gms.internal.measurement.M2 m22, String... strArr) {
        Object objB;
        HashMap map = new HashMap();
        for (com.google.android.gms.internal.measurement.Q2 q22 : m22.E()) {
            if (Arrays.asList(strArr).contains(q22.G()) && (objB = B(q22)) != null) {
                map.put(q22.G(), objB);
            }
        }
        return map;
    }

    static final Map t(com.google.android.gms.internal.measurement.M2 m22, String str) {
        Object objB;
        HashMap map = new HashMap();
        for (com.google.android.gms.internal.measurement.Q2 q22 : m22.E()) {
            if (q22.G().startsWith("gad_") && (objB = B(q22)) != null) {
                map.put(q22.G(), objB);
            }
        }
        return map;
    }

    static final Object u(com.google.android.gms.internal.measurement.M2 m22, String str) {
        com.google.android.gms.internal.measurement.Q2 q2R = r(m22, str);
        if (q2R == null) {
            return null;
        }
        return B(q2R);
    }

    static final Object v(com.google.android.gms.internal.measurement.M2 m22, String str, Object obj) {
        Object objU = u(m22, str);
        return objU == null ? obj : objU;
    }

    private final void w(StringBuilder sb, int i6, List list) {
        if (list == null) {
            return;
        }
        int i7 = i6 + 1;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            com.google.android.gms.internal.measurement.Q2 q22 = (com.google.android.gms.internal.measurement.Q2) it.next();
            if (q22 != null) {
                y(sb, i7);
                sb.append("param {\n");
                E(sb, i7, StackTraceHelper.NAME_KEY, q22.E() ? this.f12243a.D().b(q22.G()) : null);
                E(sb, i7, "string_value", q22.H() ? q22.I() : null);
                E(sb, i7, "int_value", q22.J() ? Long.valueOf(q22.K()) : null);
                E(sb, i7, "double_value", q22.N() ? Double.valueOf(q22.O()) : null);
                if (q22.Q() > 0) {
                    w(sb, i7, q22.P());
                }
                y(sb, i7);
                sb.append("}\n");
            }
        }
    }

    private final void x(StringBuilder sb, int i6, C1121z1 c1121z1) {
        String str;
        if (c1121z1 == null) {
            return;
        }
        y(sb, i6);
        sb.append("filter {\n");
        if (c1121z1.J()) {
            E(sb, i6, "complement", Boolean.valueOf(c1121z1.K()));
        }
        if (c1121z1.L()) {
            E(sb, i6, "param_name", this.f12243a.D().b(c1121z1.M()));
        }
        if (c1121z1.E()) {
            int i7 = i6 + 1;
            com.google.android.gms.internal.measurement.J1 j1G = c1121z1.G();
            if (j1G != null) {
                y(sb, i7);
                sb.append("string_filter {\n");
                if (j1G.E()) {
                    switch (j1G.O()) {
                        case 1:
                            str = "UNKNOWN_MATCH_TYPE";
                            break;
                        case 2:
                            str = "REGEXP";
                            break;
                        case 3:
                            str = "BEGINS_WITH";
                            break;
                        case 4:
                            str = "ENDS_WITH";
                            break;
                        case 5:
                            str = "PARTIAL";
                            break;
                        case 6:
                            str = "EXACT";
                            break;
                        default:
                            str = "IN_LIST";
                            break;
                    }
                    E(sb, i7, "match_type", str);
                }
                if (j1G.G()) {
                    E(sb, i7, "expression", j1G.H());
                }
                if (j1G.I()) {
                    E(sb, i7, "case_sensitive", Boolean.valueOf(j1G.J()));
                }
                if (j1G.L() > 0) {
                    y(sb, i6 + 2);
                    sb.append("expression_list {\n");
                    for (String str2 : j1G.K()) {
                        y(sb, i6 + 3);
                        sb.append(str2);
                        sb.append(ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE);
                    }
                    sb.append("}\n");
                }
                y(sb, i7);
                sb.append("}\n");
            }
        }
        if (c1121z1.H()) {
            F(sb, i6 + 1, "number_filter", c1121z1.I());
        }
        y(sb, i6);
        sb.append("}\n");
    }

    private static final void y(StringBuilder sb, int i6) {
        for (int i7 = 0; i7 < i6; i7++) {
            sb.append("  ");
        }
    }

    private static final void z(Uri.Builder builder, String str, String str2, Set set) {
        if (set.contains(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        builder.appendQueryParameter(str, str2);
    }

    final void G(C1036o3 c1036o3, Object obj) {
        AbstractC0733p.l(obj);
        c1036o3.w();
        c1036o3.A();
        c1036o3.C();
        if (obj instanceof String) {
            c1036o3.v((String) obj);
            return;
        }
        if (obj instanceof Long) {
            c1036o3.z(((Long) obj).longValue());
        } else if (obj instanceof Double) {
            c1036o3.B(((Double) obj).doubleValue());
        } else {
            this.f12243a.a().o().b("Ignoring invalid (type) user attribute value", obj);
        }
    }

    final void H(com.google.android.gms.internal.measurement.P2 p22, Object obj) {
        AbstractC0733p.l(obj);
        p22.z();
        p22.B();
        p22.E();
        p22.J();
        if (obj instanceof String) {
            p22.w((String) obj);
            return;
        }
        if (obj instanceof Long) {
            p22.A(((Long) obj).longValue());
            return;
        }
        if (obj instanceof Double) {
            p22.C(((Double) obj).doubleValue());
            return;
        }
        if (!(obj instanceof Bundle[])) {
            this.f12243a.a().o().b("Ignoring invalid (type) event param value", obj);
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (Bundle bundle : (Bundle[]) obj) {
            if (bundle != null) {
                com.google.android.gms.internal.measurement.P2 p2R = com.google.android.gms.internal.measurement.Q2.R();
                for (String str : bundle.keySet()) {
                    com.google.android.gms.internal.measurement.P2 p2R2 = com.google.android.gms.internal.measurement.Q2.R();
                    p2R2.u(str);
                    Object obj2 = bundle.get(str);
                    if (obj2 instanceof Long) {
                        p2R2.A(((Long) obj2).longValue());
                    } else if (obj2 instanceof String) {
                        p2R2.w((String) obj2);
                    } else if (obj2 instanceof Double) {
                        p2R2.C(((Double) obj2).doubleValue());
                    }
                    p2R.H(p2R2);
                }
                if (p2R.G() > 0) {
                    arrayList.add((com.google.android.gms.internal.measurement.Q2) p2R.p());
                }
            }
        }
        p22.I(arrayList);
    }

    final S5 I(String str, com.google.android.gms.internal.measurement.X2 x22, com.google.android.gms.internal.measurement.L2 l22, String str2) {
        int iIndexOf;
        X6.a();
        X2 x23 = this.f12243a;
        if (!x23.w().H(str, AbstractC1154d2.f12806Q0)) {
            return null;
        }
        long jA = x23.f().a();
        Set setA = u2.L.a(x23.w().C(str, AbstractC1154d2.f12880v0).split(","));
        q6 q6Var = this.f12642b;
        C1158d6 c1158d6C0 = q6Var.C0();
        String strX = c1158d6C0.f12642b.D0().x(str);
        Uri.Builder builder = new Uri.Builder();
        X2 x24 = c1158d6C0.f12243a;
        builder.scheme(x24.w().C(str, AbstractC1154d2.f12866o0));
        if (TextUtils.isEmpty(strX)) {
            builder.authority(x24.w().C(str, AbstractC1154d2.f12868p0));
        } else {
            String strC = x24.w().C(str, AbstractC1154d2.f12868p0);
            StringBuilder sb = new StringBuilder(String.valueOf(strX).length() + 1 + String.valueOf(strC).length());
            sb.append(strX);
            sb.append(".");
            sb.append(strC);
            builder.authority(sb.toString());
        }
        builder.path(x24.w().C(str, AbstractC1154d2.f12870q0));
        z(builder, "gmp_app_id", x22.r0(), setA);
        x23.w().A();
        z(builder, "gmp_version", String.valueOf(133005L), setA);
        String strS = x22.S();
        C1221m c1221mW = x23.w();
        C1146c2 c1146c2 = AbstractC1154d2.f12812T0;
        if (c1221mW.H(str, c1146c2) && q6Var.D0().N(str)) {
            strS = PointerEventHelper.POINTER_TYPE_UNKNOWN;
        }
        z(builder, "app_instance_id", strS, setA);
        z(builder, "rdid", x22.M(), setA);
        z(builder, "bundle_id", x22.H(), setA);
        String strH = l22.H();
        String strA = u2.w.a(strH);
        if (true != TextUtils.isEmpty(strA)) {
            strH = strA;
        }
        z(builder, "app_event_name", strH, setA);
        z(builder, "app_version", String.valueOf(x22.x0()), setA);
        String strW = x22.w();
        if (x23.w().H(str, c1146c2) && q6Var.D0().K(str) && !TextUtils.isEmpty(strW) && (iIndexOf = strW.indexOf(".")) != -1) {
            strW = strW.substring(0, iIndexOf);
        }
        z(builder, "os_version", strW, setA);
        z(builder, "timestamp", String.valueOf(l22.K()), setA);
        if (x22.P()) {
            z(builder, "lat", "1", setA);
        }
        z(builder, "privacy_sandbox_version", String.valueOf(x22.e0()), setA);
        z(builder, "trigger_uri_source", "1", setA);
        z(builder, "trigger_uri_timestamp", String.valueOf(jA), setA);
        z(builder, "request_uuid", str2, setA);
        List<com.google.android.gms.internal.measurement.Q2> listS = l22.s();
        Bundle bundle = new Bundle();
        for (com.google.android.gms.internal.measurement.Q2 q22 : listS) {
            String strG = q22.G();
            if (q22.N()) {
                bundle.putString(strG, String.valueOf(q22.O()));
            } else if (q22.L()) {
                bundle.putString(strG, String.valueOf(q22.M()));
            } else if (q22.H()) {
                bundle.putString(strG, q22.I());
            } else if (q22.J()) {
                bundle.putString(strG, String.valueOf(q22.K()));
            }
        }
        C(builder, x23.w().C(str, AbstractC1154d2.f12878u0).split("\\|"), bundle, setA);
        List<C1044p3> listY0 = x22.Y0();
        Bundle bundle2 = new Bundle();
        for (C1044p3 c1044p3 : listY0) {
            String strH2 = c1044p3.H();
            if (c1044p3.O()) {
                bundle2.putString(strH2, String.valueOf(c1044p3.P()));
            } else if (c1044p3.M()) {
                bundle2.putString(strH2, String.valueOf(c1044p3.N()));
            } else if (c1044p3.I()) {
                bundle2.putString(strH2, c1044p3.J());
            } else if (c1044p3.K()) {
                bundle2.putString(strH2, String.valueOf(c1044p3.L()));
            }
        }
        C(builder, x23.w().C(str, AbstractC1154d2.f12876t0).split("\\|"), bundle2, setA);
        z(builder, "dma", true != x22.a0() ? "0" : "1", setA);
        if (!x22.c0().isEmpty()) {
            z(builder, "dma_cps", x22.c0(), setA);
        }
        if (x22.i0()) {
            C1082u2 c1082u2J0 = x22.j0();
            if (!c1082u2J0.Q().isEmpty()) {
                z(builder, "dl_gclid", c1082u2J0.Q(), setA);
            }
            if (!c1082u2J0.S().isEmpty()) {
                z(builder, "dl_gbraid", c1082u2J0.S(), setA);
            }
            if (!c1082u2J0.U().isEmpty()) {
                z(builder, "dl_gs", c1082u2J0.U(), setA);
            }
            if (c1082u2J0.W() > 0) {
                z(builder, "dl_ss_ts", String.valueOf(c1082u2J0.W()), setA);
            }
            if (!c1082u2J0.Y().isEmpty()) {
                z(builder, "mr_gclid", c1082u2J0.Y(), setA);
            }
            if (!c1082u2J0.a0().isEmpty()) {
                z(builder, "mr_gbraid", c1082u2J0.a0(), setA);
            }
            if (!c1082u2J0.c0().isEmpty()) {
                z(builder, "mr_gs", c1082u2J0.c0(), setA);
            }
            if (c1082u2J0.e0() > 0) {
                z(builder, "mr_click_ts", String.valueOf(c1082u2J0.e0()), setA);
            }
        }
        return new S5(builder.build().toString(), jA, 1);
    }

    final com.google.android.gms.internal.measurement.M2 J(B b6) {
        com.google.android.gms.internal.measurement.L2 l2P = com.google.android.gms.internal.measurement.M2.P();
        l2P.N(b6.f12261e);
        E e6 = b6.f12262f;
        D d6 = new D(e6);
        while (d6.hasNext()) {
            String next = d6.next();
            com.google.android.gms.internal.measurement.P2 p2R = com.google.android.gms.internal.measurement.Q2.R();
            p2R.u(next);
            Object objD = e6.d(next);
            AbstractC0733p.l(objD);
            H(p2R, objD);
            l2P.B(p2R);
        }
        String str = b6.f12259c;
        if (!TextUtils.isEmpty(str) && e6.d("_o") == null) {
            com.google.android.gms.internal.measurement.P2 p2R2 = com.google.android.gms.internal.measurement.Q2.R();
            p2R2.u("_o");
            p2R2.w(str);
            l2P.A((com.google.android.gms.internal.measurement.Q2) p2R2.p());
        }
        return (com.google.android.gms.internal.measurement.M2) l2P.p();
    }

    final String K(com.google.android.gms.internal.measurement.W2 w22) {
        C1114y2 c1114y2Z0;
        if (w22 == null) {
            return PointerEventHelper.POINTER_TYPE_UNKNOWN;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("\nbatch {\n");
        if (w22.K()) {
            E(sb, 0, "upload_subdomain", w22.L());
        }
        if (w22.I()) {
            E(sb, 0, "sgtm_join_id", w22.J());
        }
        for (com.google.android.gms.internal.measurement.Y2 y22 : w22.E()) {
            if (y22 != null) {
                y(sb, 1);
                sb.append("bundle {\n");
                if (y22.f0()) {
                    E(sb, 1, "protocol_version", Integer.valueOf(y22.g1()));
                }
                k7.a();
                X2 x22 = this.f12243a;
                if (x22.w().H(y22.E(), AbstractC1154d2.f12800N0) && y22.M0()) {
                    E(sb, 1, "session_stitching_token", y22.N0());
                }
                E(sb, 1, "platform", y22.A2());
                if (y22.H()) {
                    E(sb, 1, "gmp_version", Long.valueOf(y22.I()));
                }
                if (y22.J()) {
                    E(sb, 1, "uploading_gmp_version", Long.valueOf(y22.K()));
                }
                if (y22.I0()) {
                    E(sb, 1, "dynamite_version", Long.valueOf(y22.J0()));
                }
                if (y22.b0()) {
                    E(sb, 1, "config_version", Long.valueOf(y22.c0()));
                }
                E(sb, 1, "gmp_app_id", y22.U());
                E(sb, 1, "app_id", y22.E());
                E(sb, 1, "app_version", y22.G());
                if (y22.Z()) {
                    E(sb, 1, "app_version_major", Integer.valueOf(y22.a0()));
                }
                E(sb, 1, "firebase_instance_id", y22.Y());
                if (y22.P()) {
                    E(sb, 1, "dev_cert_hash", Long.valueOf(y22.Q()));
                }
                E(sb, 1, "app_store", y22.G2());
                if (y22.q2()) {
                    E(sb, 1, "upload_timestamp_millis", Long.valueOf(y22.r2()));
                }
                if (y22.s2()) {
                    E(sb, 1, "start_timestamp_millis", Long.valueOf(y22.t2()));
                }
                if (y22.u2()) {
                    E(sb, 1, "end_timestamp_millis", Long.valueOf(y22.v2()));
                }
                if (y22.w2()) {
                    E(sb, 1, "previous_bundle_start_timestamp_millis", Long.valueOf(y22.x2()));
                }
                if (y22.y2()) {
                    E(sb, 1, "previous_bundle_end_timestamp_millis", Long.valueOf(y22.z2()));
                }
                E(sb, 1, "app_instance_id", y22.O());
                E(sb, 1, "resettable_device_id", y22.L());
                E(sb, 1, "ds_id", y22.e0());
                if (y22.M()) {
                    E(sb, 1, "limited_ad_tracking", Boolean.valueOf(y22.N()));
                }
                E(sb, 1, "os_version", y22.B2());
                E(sb, 1, "device_model", y22.C2());
                E(sb, 1, "user_default_language", y22.D2());
                if (y22.E2()) {
                    E(sb, 1, "time_zone_offset_minutes", Integer.valueOf(y22.F2()));
                }
                if (y22.R()) {
                    E(sb, 1, "bundle_sequential_index", Integer.valueOf(y22.S()));
                }
                if (y22.a1()) {
                    E(sb, 1, "delivery_index", Integer.valueOf(y22.b1()));
                }
                if (y22.V()) {
                    E(sb, 1, "service_upload", Boolean.valueOf(y22.W()));
                }
                E(sb, 1, "health_monitor", y22.T());
                if (y22.G0()) {
                    E(sb, 1, "retry_counter", Integer.valueOf(y22.H0()));
                }
                if (y22.K0()) {
                    E(sb, 1, "consent_signals", y22.L0());
                }
                if (y22.T0()) {
                    E(sb, 1, "is_dma_region", Boolean.valueOf(y22.U0()));
                }
                if (y22.V0()) {
                    E(sb, 1, "core_platform_services", y22.W0());
                }
                if (y22.R0()) {
                    E(sb, 1, "consent_diagnostics", y22.S0());
                }
                if (y22.O0()) {
                    E(sb, 1, "target_os_version", Long.valueOf(y22.P0()));
                }
                X6.a();
                if (x22.w().H(y22.E(), AbstractC1154d2.f12806Q0)) {
                    E(sb, 1, "ad_services_version", Integer.valueOf(y22.X0()));
                    if (y22.Y0() && (c1114y2Z0 = y22.Z0()) != null) {
                        y(sb, 2);
                        sb.append("attribution_eligibility_status {\n");
                        E(sb, 2, "eligible", Boolean.valueOf(c1114y2Z0.E()));
                        E(sb, 2, "no_access_adservices_attribution_permission", Boolean.valueOf(c1114y2Z0.G()));
                        E(sb, 2, "pre_r", Boolean.valueOf(c1114y2Z0.H()));
                        E(sb, 2, "r_extensions_too_old", Boolean.valueOf(c1114y2Z0.I()));
                        E(sb, 2, "adservices_extension_too_old", Boolean.valueOf(c1114y2Z0.J()));
                        E(sb, 2, "ad_storage_not_allowed", Boolean.valueOf(c1114y2Z0.K()));
                        E(sb, 2, "measurement_manager_disabled", Boolean.valueOf(c1114y2Z0.L()));
                        y(sb, 2);
                        sb.append("}\n");
                    }
                }
                if (y22.c1()) {
                    C1082u2 c1082u2D1 = y22.d1();
                    y(sb, 2);
                    sb.append("ad_campaign_info {\n");
                    if (c1082u2D1.P()) {
                        E(sb, 2, "deep_link_gclid", c1082u2D1.Q());
                    }
                    if (c1082u2D1.R()) {
                        E(sb, 2, "deep_link_gbraid", c1082u2D1.S());
                    }
                    if (c1082u2D1.T()) {
                        E(sb, 2, "deep_link_gad_source", c1082u2D1.U());
                    }
                    if (c1082u2D1.V()) {
                        E(sb, 2, "deep_link_session_millis", Long.valueOf(c1082u2D1.W()));
                    }
                    if (c1082u2D1.X()) {
                        E(sb, 2, "market_referrer_gclid", c1082u2D1.Y());
                    }
                    if (c1082u2D1.Z()) {
                        E(sb, 2, "market_referrer_gbraid", c1082u2D1.a0());
                    }
                    if (c1082u2D1.b0()) {
                        E(sb, 2, "market_referrer_gad_source", c1082u2D1.c0());
                    }
                    if (c1082u2D1.d0()) {
                        E(sb, 2, "market_referrer_click_millis", Long.valueOf(c1082u2D1.e0()));
                    }
                    y(sb, 2);
                    sb.append("}\n");
                }
                if (y22.g0()) {
                    E(sb, 1, "batching_timestamp_millis", Long.valueOf(y22.h0()));
                }
                if (y22.e1()) {
                    C1028n3 c1028n3F1 = y22.f1();
                    y(sb, 2);
                    sb.append("sgtm_diagnostics {\n");
                    int iK = c1028n3F1.K();
                    E(sb, 2, "upload_type", iK != 1 ? iK != 2 ? iK != 3 ? iK != 4 ? "SDK_SERVICE_UPLOAD" : "PACKAGE_SERVICE_UPLOAD" : "SDK_CLIENT_UPLOAD" : "GA_UPLOAD" : "UPLOAD_TYPE_UNKNOWN");
                    E(sb, 2, "client_upload_eligibility", c1028n3F1.E().name());
                    int iL = c1028n3F1.L();
                    E(sb, 2, "service_upload_eligibility", iL != 1 ? iL != 2 ? iL != 3 ? iL != 4 ? iL != 5 ? "NON_PLAY_MISSING_SGTM_SERVER_URL" : "MISSING_SGTM_PROXY_INFO" : "MISSING_SGTM_SETTINGS" : "NOT_IN_ROLLOUT" : "SERVICE_UPLOAD_ELIGIBLE" : "SERVICE_UPLOAD_ELIGIBILITY_UNKNOWN");
                    y(sb, 2);
                    sb.append("}\n");
                }
                if (y22.i0()) {
                    com.google.android.gms.internal.measurement.I2 i2J0 = y22.j0();
                    y(sb, 2);
                    sb.append("consent_info_extra {\n");
                    for (com.google.android.gms.internal.measurement.F2 f22 : i2J0.E()) {
                        y(sb, 3);
                        sb.append("limited_data_modes {\n");
                        int iH = f22.H();
                        E(sb, 3, "type", iH != 1 ? iH != 2 ? iH != 3 ? iH != 4 ? "AD_PERSONALIZATION" : "AD_USER_DATA" : "ANALYTICS_STORAGE" : "AD_STORAGE" : "CONSENT_TYPE_UNSPECIFIED");
                        int I6 = f22.I();
                        E(sb, 3, "mode", I6 != 1 ? I6 != 2 ? "NO_DATA_MODE" : "LIMITED_MODE" : "NOT_LIMITED");
                        y(sb, 3);
                        sb.append("}\n");
                    }
                    y(sb, 2);
                    sb.append("}\n");
                }
                List<C1044p3> listN2 = y22.n2();
                if (listN2 != null) {
                    for (C1044p3 c1044p3 : listN2) {
                        if (c1044p3 != null) {
                            y(sb, 2);
                            sb.append("user_property {\n");
                            E(sb, 2, "set_timestamp_millis", c1044p3.E() ? Long.valueOf(c1044p3.G()) : null);
                            E(sb, 2, StackTraceHelper.NAME_KEY, x22.D().c(c1044p3.H()));
                            E(sb, 2, "string_value", c1044p3.J());
                            E(sb, 2, "int_value", c1044p3.K() ? Long.valueOf(c1044p3.L()) : null);
                            E(sb, 2, "double_value", c1044p3.O() ? Double.valueOf(c1044p3.P()) : null);
                            y(sb, 2);
                            sb.append("}\n");
                        }
                    }
                }
                List<com.google.android.gms.internal.measurement.A2> listX = y22.X();
                if (listX != null) {
                    for (com.google.android.gms.internal.measurement.A2 a22 : listX) {
                        if (a22 != null) {
                            y(sb, 2);
                            sb.append("audience_membership {\n");
                            if (a22.E()) {
                                E(sb, 2, "audience_id", Integer.valueOf(a22.G()));
                            }
                            if (a22.K()) {
                                E(sb, 2, "new_audience", Boolean.valueOf(a22.L()));
                            }
                            D(sb, 2, "current_data", a22.H());
                            if (a22.I()) {
                                D(sb, 2, "previous_data", a22.J());
                            }
                            y(sb, 2);
                            sb.append("}\n");
                        }
                    }
                }
                List<com.google.android.gms.internal.measurement.M2> listH2 = y22.h2();
                if (listH2 != null) {
                    for (com.google.android.gms.internal.measurement.M2 m22 : listH2) {
                        if (m22 != null) {
                            y(sb, 2);
                            sb.append("event {\n");
                            E(sb, 2, StackTraceHelper.NAME_KEY, x22.D().a(m22.I()));
                            if (m22.J()) {
                                E(sb, 2, "timestamp_millis", Long.valueOf(m22.K()));
                            }
                            if (m22.L()) {
                                E(sb, 2, "previous_timestamp_millis", Long.valueOf(m22.M()));
                            }
                            if (m22.N()) {
                                E(sb, 2, CodePushConstants.LATEST_ROLLBACK_COUNT_KEY, Integer.valueOf(m22.O()));
                            }
                            if (m22.G() != 0) {
                                w(sb, 2, m22.E());
                            }
                            y(sb, 2);
                            sb.append("}\n");
                        }
                    }
                }
                y(sb, 1);
                sb.append("}\n");
            }
        }
        sb.append("} // End-of-batch\n");
        return sb.toString();
    }

    final String L(C1105x1 c1105x1) {
        if (c1105x1 == null) {
            return "null";
        }
        StringBuilder sb = new StringBuilder();
        sb.append("\nevent_filter {\n");
        if (c1105x1.E()) {
            E(sb, 0, "filter_id", Integer.valueOf(c1105x1.G()));
        }
        E(sb, 0, "event_name", this.f12243a.D().a(c1105x1.H()));
        String strA = A(c1105x1.N(), c1105x1.O(), c1105x1.Q());
        if (!strA.isEmpty()) {
            E(sb, 0, "filter_type", strA);
        }
        if (c1105x1.L()) {
            F(sb, 1, "event_count_filter", c1105x1.M());
        }
        if (c1105x1.J() > 0) {
            sb.append("  filters {\n");
            Iterator it = c1105x1.I().iterator();
            while (it.hasNext()) {
                x(sb, 2, (C1121z1) it.next());
            }
        }
        y(sb, 1);
        sb.append("}\n}\n");
        return sb.toString();
    }

    final String M(com.google.android.gms.internal.measurement.F1 f12) {
        if (f12 == null) {
            return "null";
        }
        StringBuilder sb = new StringBuilder();
        sb.append("\nproperty_filter {\n");
        if (f12.E()) {
            E(sb, 0, "filter_id", Integer.valueOf(f12.G()));
        }
        E(sb, 0, "property_name", this.f12243a.D().c(f12.H()));
        String strA = A(f12.J(), f12.K(), f12.M());
        if (!strA.isEmpty()) {
            E(sb, 0, "filter_type", strA);
        }
        x(sb, 1, f12.I());
        sb.append("}\n");
        return sb.toString();
    }

    final Parcelable N(byte[] bArr, Parcelable.Creator creator) {
        Parcelable parcelable = null;
        if (bArr == null) {
            return null;
        }
        Parcel parcelObtain = Parcel.obtain();
        try {
            try {
                parcelObtain.unmarshall(bArr, 0, bArr.length);
                parcelObtain.setDataPosition(0);
                parcelable = (Parcelable) creator.createFromParcel(parcelObtain);
            } catch (SafeParcelReader.ParseException unused) {
                this.f12243a.a().o().a("Failed to load parcelable from buffer");
            }
            return parcelable;
        } finally {
            parcelObtain.recycle();
        }
    }

    final List R(List list, List list2) {
        int i6;
        ArrayList arrayList = new ArrayList(list);
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            Integer num = (Integer) it.next();
            if (num.intValue() < 0) {
                this.f12243a.a().r().b("Ignoring negative bit index to be cleared", num);
            } else {
                int iIntValue = num.intValue() / 64;
                if (iIntValue >= arrayList.size()) {
                    this.f12243a.a().r().c("Ignoring bit index greater than bitSet size", num, Integer.valueOf(arrayList.size()));
                } else {
                    arrayList.set(iIntValue, Long.valueOf(((Long) arrayList.get(iIntValue)).longValue() & (~(1 << (num.intValue() % 64)))));
                }
            }
        }
        int size = arrayList.size();
        int size2 = arrayList.size() - 1;
        while (true) {
            int i7 = size2;
            i6 = size;
            size = i7;
            if (size < 0 || ((Long) arrayList.get(size)).longValue() != 0) {
                break;
            }
            size2 = size - 1;
        }
        return arrayList.subList(0, i6);
    }

    final boolean S(long j6, long j7) {
        return j6 == 0 || j7 <= 0 || Math.abs(this.f12243a.f().a() - j6) > j7;
    }

    final long T(byte[] bArr) throws NoSuchAlgorithmException {
        AbstractC0733p.l(bArr);
        X2 x22 = this.f12243a;
        x22.C().h();
        MessageDigest messageDigestC = z6.C();
        if (messageDigestC != null) {
            return z6.D(messageDigestC.digest(bArr));
        }
        x22.a().o().a("Failed to get MD5");
        return 0L;
    }

    final long U(String str) {
        if (TextUtils.isEmpty(str)) {
            return 0L;
        }
        return T(str.getBytes(Charset.forName("UTF-8")));
    }

    final byte[] V(byte[] bArr) {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
            gZIPOutputStream.write(bArr);
            gZIPOutputStream.close();
            byteArrayOutputStream.close();
            return byteArrayOutputStream.toByteArray();
        } catch (IOException e6) {
            this.f12243a.a().o().b("Failed to gzip content", e6);
            throw e6;
        }
    }

    final Map Z(Bundle bundle, boolean z6) {
        HashMap map = new HashMap();
        for (String str : bundle.keySet()) {
            Object obj = bundle.get(str);
            boolean z7 = obj instanceof Parcelable[];
            if (z7 || (obj instanceof ArrayList) || (obj instanceof Bundle)) {
                if (z6) {
                    ArrayList arrayList = new ArrayList();
                    if (z7) {
                        for (Parcelable parcelable : (Parcelable[]) obj) {
                            if (parcelable instanceof Bundle) {
                                arrayList.add(Z((Bundle) parcelable, false));
                            }
                        }
                    } else if (obj instanceof ArrayList) {
                        ArrayList arrayList2 = (ArrayList) obj;
                        int size = arrayList2.size();
                        for (int i6 = 0; i6 < size; i6++) {
                            Object obj2 = arrayList2.get(i6);
                            if (obj2 instanceof Bundle) {
                                arrayList.add(Z((Bundle) obj2, false));
                            }
                        }
                    } else if (obj instanceof Bundle) {
                        arrayList.add(Z((Bundle) obj, false));
                    }
                    map.put(str, arrayList);
                }
            } else if (obj != null) {
                map.put(str, obj);
            }
        }
        return map;
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC1142b6
    protected final boolean l() {
        return false;
    }

    final G m(C0919b c0919b) {
        Object obj;
        Bundle bundleN = n(c0919b.f(), true);
        String string = (!bundleN.containsKey("_o") || (obj = bundleN.get("_o")) == null) ? "app" : obj.toString();
        String strB = u2.w.b(c0919b.b());
        if (strB == null) {
            strB = c0919b.b();
        }
        return new G(strB, new E(bundleN), string, c0919b.a());
    }

    final Bundle n(Map map, boolean z6) {
        Bundle bundle = new Bundle();
        for (String str : map.keySet()) {
            Object obj = map.get(str);
            if (obj == null) {
                bundle.putString(str, null);
            } else if (obj instanceof Long) {
                bundle.putLong(str, ((Long) obj).longValue());
            } else if (obj instanceof Double) {
                bundle.putDouble(str, ((Double) obj).doubleValue());
            } else if (!(obj instanceof ArrayList)) {
                bundle.putString(str, obj.toString());
            } else if (z6) {
                ArrayList arrayList = (ArrayList) obj;
                ArrayList arrayList2 = new ArrayList();
                int size = arrayList.size();
                for (int i6 = 0; i6 < size; i6++) {
                    arrayList2.add(n((Map) arrayList.get(i6), false));
                }
                bundle.putParcelableArray(str, (Parcelable[]) arrayList2.toArray(new Parcelable[0]));
            }
        }
        return bundle;
    }
}
