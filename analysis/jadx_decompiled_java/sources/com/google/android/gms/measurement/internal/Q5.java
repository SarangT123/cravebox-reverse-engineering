package com.google.android.gms.measurement.internal;

import android.content.SharedPreferences;
import android.text.TextUtils;
import com.facebook.react.uimanager.events.PointerEventHelper;
import com.google.android.gms.internal.measurement.EnumC1005k4;
import com.google.android.gms.internal.measurement.EnumC1013l4;
import java.util.Map;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class Q5 {

    /* renamed from: a, reason: collision with root package name */
    static final D2.i f12559a = D2.i.x("Version", "GoogleConsent", "VendorConsent", "VendorLegitimateInterest", "gdprApplies", "EnableAdvertiserConsentMode", "PolicyVersion", "PurposeConsents", "PurposeOneTreatment", "Purpose1", "Purpose3", "Purpose4", "Purpose7", "CmpSdkID", "PublisherCC", "PublisherRestrictions1", "PublisherRestrictions3", "PublisherRestrictions4", "PublisherRestrictions7", "AuthorizePurpose1", "AuthorizePurpose3", "AuthorizePurpose4", "AuthorizePurpose7", "PurposeDiagnostics");

    static String a(SharedPreferences sharedPreferences, String str) {
        try {
            return sharedPreferences.getString(str, PointerEventHelper.POINTER_TYPE_UNKNOWN);
        } catch (ClassCastException unused) {
            return PointerEventHelper.POINTER_TYPE_UNKNOWN;
        }
    }

    static int b(SharedPreferences sharedPreferences, String str) {
        try {
            return sharedPreferences.getInt(str, -1);
        } catch (ClassCastException unused) {
            return -1;
        }
    }

    static final boolean c(EnumC1005k4 enumC1005k4, D2.j jVar, D2.j jVar2, D2.k kVar, char[] cArr, int i6, int i7, int i8, int i9, int i10, String str, String str2, String str3, boolean z6, boolean z7, boolean z8) {
        int i11;
        int i12;
        D2.k kVar2;
        String str4;
        P5 p52;
        char c6;
        int iE = e(enumC1005k4, jVar, jVar2, kVar, cArr, i6, i7, i8, i9, i10, str, str2, str3, z6, z7, true);
        if (iE > 0) {
            i12 = i8;
            if (i12 == 1) {
                i11 = i7;
                if (i11 != 1) {
                    i12 = 1;
                } else {
                    i11 = 1;
                    i12 = 1;
                }
            } else {
                i11 = i7;
            }
            cArr[iE] = '2';
        } else {
            i11 = i7;
            i12 = i8;
        }
        if (i(enumC1005k4, jVar, jVar2, kVar, cArr, i6, i11, i12, i9, i10, str, str2, str3, z6, z7, true) == EnumC1013l4.PURPOSE_RESTRICTION_NOT_ALLOWED) {
            c6 = '3';
        } else {
            int i13 = i10;
            if (enumC1005k4 == EnumC1005k4.IAB_TCF_PURPOSE_STORE_AND_ACCESS_INFORMATION_ON_A_DEVICE) {
                kVar2 = kVar;
                str4 = str;
                if (i13 == 1) {
                    if (kVar2.contains(str4)) {
                        if (iE > 0 && cArr[iE] != '2') {
                            cArr[iE] = '1';
                        }
                        return true;
                    }
                    i13 = 1;
                }
            } else {
                kVar2 = kVar;
                str4 = str;
            }
            if (jVar.containsKey(enumC1005k4) && (p52 = (P5) jVar.get(enumC1005k4)) != null) {
                int iOrdinal = p52.ordinal();
                if (iOrdinal != 0) {
                    if (iOrdinal != 1) {
                        if (iOrdinal == 2) {
                            return i(enumC1005k4, jVar, jVar2, kVar, cArr, i6, i11, i12, i9, i13, str, str2, str3, z6, z7, true) == EnumC1013l4.PURPOSE_RESTRICTION_REQUIRE_LEGITIMATE_INTEREST ? h(enumC1005k4, jVar, jVar2, kVar, cArr, i6, i11, i12, i9, i13, str, str2, str3, z6, z7, true) : g(enumC1005k4, jVar, jVar2, kVar, cArr, i6, i11, i12, i9, i13, str, str2, str3, z6, z7, true);
                        }
                        if (iOrdinal == 3) {
                            return i(enumC1005k4, jVar, jVar2, kVar2, cArr, i6, i11, i12, i9, i13, str4, str2, str3, z6, z7, true) == EnumC1013l4.PURPOSE_RESTRICTION_REQUIRE_CONSENT ? g(enumC1005k4, jVar, jVar2, kVar, cArr, i6, i11, i12, i9, i13, str, str2, str3, z6, z7, true) : h(enumC1005k4, jVar, jVar2, kVar, cArr, i6, i11, i12, i9, i13, str, str2, str3, z6, z7, true);
                        }
                        c6 = '0';
                    } else if (i(enumC1005k4, jVar, jVar2, kVar, cArr, i6, i11, i12, i9, i13, str, str2, str3, z6, z7, true) != EnumC1013l4.PURPOSE_RESTRICTION_REQUIRE_CONSENT) {
                        return h(enumC1005k4, jVar, jVar2, kVar, cArr, i6, i11, i12, i9, i13, str, str2, str3, z6, z7, true);
                    }
                } else if (i(enumC1005k4, jVar, jVar2, kVar, cArr, i6, i11, i12, i9, i13, str, str2, str3, z6, z7, true) != EnumC1013l4.PURPOSE_RESTRICTION_REQUIRE_LEGITIMATE_INTEREST) {
                    return g(enumC1005k4, jVar, jVar2, kVar, cArr, i6, i11, i12, i9, i13, str, str2, str3, z6, z7, true);
                }
                c6 = '8';
            } else {
                c6 = '0';
            }
        }
        if (iE <= 0 || cArr[iE] == '2') {
            return false;
        }
        cArr[iE] = c6;
        return false;
    }

    public static final Map d(D2.j jVar, D2.j jVar2, D2.k kVar, char[] cArr, int i6, int i7, int i8, int i9, int i10, String str, String str2, String str3, boolean z6, boolean z7, boolean z8) {
        if (!z8) {
            return D2.j.h();
        }
        EnumC1005k4 enumC1005k4 = EnumC1005k4.IAB_TCF_PURPOSE_STORE_AND_ACCESS_INFORMATION_ON_A_DEVICE;
        EnumC1013l4 enumC1013l4 = (EnumC1013l4) jVar2.get(enumC1005k4);
        EnumC1005k4 enumC1005k42 = EnumC1005k4.IAB_TCF_PURPOSE_CREATE_A_PERSONALISED_ADS_PROFILE;
        EnumC1013l4 enumC1013l42 = (EnumC1013l4) jVar2.get(enumC1005k42);
        EnumC1005k4 enumC1005k43 = EnumC1005k4.IAB_TCF_PURPOSE_SELECT_PERSONALISED_ADS;
        EnumC1013l4 enumC1013l43 = (EnumC1013l4) jVar2.get(enumC1005k43);
        EnumC1005k4 enumC1005k44 = EnumC1005k4.IAB_TCF_PURPOSE_MEASURE_AD_PERFORMANCE;
        EnumC1013l4 enumC1013l44 = (EnumC1013l4) jVar2.get(enumC1005k44);
        return D2.j.a().f("Version", "2").f("VendorConsent", true != z6 ? "0" : "1").f("VendorLegitimateInterest", true != z7 ? "0" : "1").f("gdprApplies", i8 != 1 ? "0" : "1").f("EnableAdvertiserConsentMode", i7 != 1 ? "0" : "1").f("PolicyVersion", String.valueOf(i9)).f("CmpSdkID", String.valueOf(i6)).f("PurposeOneTreatment", i10 != 1 ? "0" : "1").f("PublisherCC", str).f("PublisherRestrictions1", String.valueOf(enumC1013l4 != null ? enumC1013l4.a() : EnumC1013l4.PURPOSE_RESTRICTION_UNDEFINED.a())).f("PublisherRestrictions3", String.valueOf(enumC1013l42 != null ? enumC1013l42.a() : EnumC1013l4.PURPOSE_RESTRICTION_UNDEFINED.a())).f("PublisherRestrictions4", String.valueOf(enumC1013l43 != null ? enumC1013l43.a() : EnumC1013l4.PURPOSE_RESTRICTION_UNDEFINED.a())).f("PublisherRestrictions7", String.valueOf(enumC1013l44 != null ? enumC1013l44.a() : EnumC1013l4.PURPOSE_RESTRICTION_UNDEFINED.a())).i(D2.j.i("Purpose1", f(enumC1005k4, jVar, jVar2, kVar, cArr, i6, i7, i8, i9, i10, str, str2, str3, z6, z7, true), "Purpose3", f(enumC1005k42, jVar, jVar2, kVar, cArr, i6, i7, i8, i9, i10, str, str2, str3, z6, z7, true), "Purpose4", f(enumC1005k43, jVar, jVar2, kVar, cArr, i6, i7, i8, i9, i10, str, str2, str3, z6, z7, true), "Purpose7", f(enumC1005k44, jVar, jVar2, kVar, cArr, i6, i7, i8, i9, i10, str, str2, str3, z6, z7, true))).i(D2.j.j("AuthorizePurpose1", true != c(enumC1005k4, jVar, jVar2, kVar, cArr, i6, i7, i8, i9, i10, str, str2, str3, z6, z7, true) ? "0" : "1", "AuthorizePurpose3", true != c(enumC1005k42, jVar, jVar2, kVar, cArr, i6, i7, i8, i9, i10, str, str2, str3, z6, z7, true) ? "0" : "1", "AuthorizePurpose4", true != c(enumC1005k43, jVar, jVar2, kVar, cArr, i6, i7, i8, i9, i10, str, str2, str3, z6, z7, true) ? "0" : "1", "AuthorizePurpose7", true != c(enumC1005k44, jVar, jVar2, kVar, cArr, i6, i7, i8, i9, i10, str, str2, str3, z6, z7, true) ? "0" : "1", "PurposeDiagnostics", new String(cArr))).c();
    }

    private static final int e(EnumC1005k4 enumC1005k4, D2.j jVar, D2.j jVar2, D2.k kVar, char[] cArr, int i6, int i7, int i8, int i9, int i10, String str, String str2, String str3, boolean z6, boolean z7, boolean z8) {
        if (enumC1005k4 == EnumC1005k4.IAB_TCF_PURPOSE_STORE_AND_ACCESS_INFORMATION_ON_A_DEVICE) {
            return 1;
        }
        if (enumC1005k4 == EnumC1005k4.IAB_TCF_PURPOSE_CREATE_A_PERSONALISED_ADS_PROFILE) {
            return 2;
        }
        if (enumC1005k4 == EnumC1005k4.IAB_TCF_PURPOSE_SELECT_PERSONALISED_ADS) {
            return 3;
        }
        return enumC1005k4 == EnumC1005k4.IAB_TCF_PURPOSE_MEASURE_AD_PERFORMANCE ? 4 : -1;
    }

    private static final String f(EnumC1005k4 enumC1005k4, D2.j jVar, D2.j jVar2, D2.k kVar, char[] cArr, int i6, int i7, int i8, int i9, int i10, String str, String str2, String str3, boolean z6, boolean z7, boolean z8) {
        String strValueOf = "0";
        String strValueOf2 = (TextUtils.isEmpty(str2) || str2.length() < enumC1005k4.a()) ? "0" : String.valueOf(str2.charAt(enumC1005k4.a() - 1));
        if (!TextUtils.isEmpty(str3) && str3.length() >= enumC1005k4.a()) {
            strValueOf = String.valueOf(str3.charAt(enumC1005k4.a() - 1));
        }
        return String.valueOf(strValueOf2).concat(String.valueOf(strValueOf));
    }

    private static final boolean g(EnumC1005k4 enumC1005k4, D2.j jVar, D2.j jVar2, D2.k kVar, char[] cArr, int i6, int i7, int i8, int i9, int i10, String str, String str2, String str3, boolean z6, boolean z7, boolean z8) {
        char c6;
        int iE = e(enumC1005k4, jVar, jVar2, kVar, cArr, i6, i7, i8, i9, i10, str, str2, str3, z6, z7, true);
        if (!z6) {
            c6 = '4';
        } else {
            if (str2.length() >= enumC1005k4.a()) {
                char cCharAt = str2.charAt(enumC1005k4.a() - 1);
                boolean z9 = cCharAt == '1';
                if (iE > 0 && cArr[iE] != '2') {
                    cArr[iE] = cCharAt != '1' ? '6' : '1';
                }
                return z9;
            }
            c6 = '0';
        }
        if (iE > 0 && cArr[iE] != '2') {
            cArr[iE] = c6;
        }
        return false;
    }

    private static final boolean h(EnumC1005k4 enumC1005k4, D2.j jVar, D2.j jVar2, D2.k kVar, char[] cArr, int i6, int i7, int i8, int i9, int i10, String str, String str2, String str3, boolean z6, boolean z7, boolean z8) {
        char c6;
        int iE = e(enumC1005k4, jVar, jVar2, kVar, cArr, i6, i7, i8, i9, i10, str, str2, str3, z6, z7, true);
        if (!z7) {
            c6 = '5';
        } else {
            if (str3.length() >= enumC1005k4.a()) {
                char cCharAt = str3.charAt(enumC1005k4.a() - 1);
                boolean z9 = cCharAt == '1';
                if (iE > 0 && cArr[iE] != '2') {
                    cArr[iE] = cCharAt != '1' ? '7' : '1';
                }
                return z9;
            }
            c6 = '0';
        }
        if (iE > 0 && cArr[iE] != '2') {
            cArr[iE] = c6;
        }
        return false;
    }

    private static final EnumC1013l4 i(EnumC1005k4 enumC1005k4, D2.j jVar, D2.j jVar2, D2.k kVar, char[] cArr, int i6, int i7, int i8, int i9, int i10, String str, String str2, String str3, boolean z6, boolean z7, boolean z8) {
        return (EnumC1013l4) jVar2.getOrDefault(enumC1005k4, EnumC1013l4.PURPOSE_RESTRICTION_UNDEFINED);
    }
}
