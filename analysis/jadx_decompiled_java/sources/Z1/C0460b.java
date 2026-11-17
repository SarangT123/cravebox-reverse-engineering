package Z1;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.IntentSender;
import android.os.Parcel;
import android.os.Parcelable;
import c2.AbstractC0731n;
import c2.AbstractC0733p;
import com.facebook.react.views.text.TextAttributeProps;
import d2.AbstractC1375a;
import d2.AbstractC1376b;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: Z1.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0460b extends AbstractC1375a {

    /* renamed from: m, reason: collision with root package name */
    final int f6024m;

    /* renamed from: n, reason: collision with root package name */
    private final int f6025n;

    /* renamed from: o, reason: collision with root package name */
    private final PendingIntent f6026o;

    /* renamed from: p, reason: collision with root package name */
    private final String f6027p;

    /* renamed from: q, reason: collision with root package name */
    private final Integer f6028q;

    /* renamed from: r, reason: collision with root package name */
    public static final C0460b f6023r = new C0460b(0);
    public static final Parcelable.Creator<C0460b> CREATOR = new C0478u();

    C0460b(int i6, int i7, PendingIntent pendingIntent, String str, Integer num) {
        this.f6024m = i6;
        this.f6025n = i7;
        this.f6026o = pendingIntent;
        this.f6027p = str;
        this.f6028q = num;
    }

    static String o(int i6) {
        if (i6 == 99) {
            return "UNFINISHED";
        }
        if (i6 == 1500) {
            return "DRIVE_EXTERNAL_STORAGE_REQUIRED";
        }
        switch (i6) {
            case -1:
                return "UNKNOWN";
            case 0:
                return "SUCCESS";
            case 1:
                return "SERVICE_MISSING";
            case 2:
                return "SERVICE_VERSION_UPDATE_REQUIRED";
            case 3:
                return "SERVICE_DISABLED";
            case 4:
                return "SIGN_IN_REQUIRED";
            case 5:
                return "INVALID_ACCOUNT";
            case 6:
                return "RESOLUTION_REQUIRED";
            case 7:
                return "NETWORK_ERROR";
            case 8:
                return "INTERNAL_ERROR";
            case 9:
                return "SERVICE_INVALID";
            case 10:
                return "DEVELOPER_ERROR";
            case 11:
                return "LICENSE_CHECK_FAILED";
            default:
                switch (i6) {
                    case TextAttributeProps.TA_KEY_BEST_WRITING_DIRECTION /* 13 */:
                        return "CANCELED";
                    case TextAttributeProps.TA_KEY_TEXT_DECORATION_COLOR /* 14 */:
                        return "TIMEOUT";
                    case TextAttributeProps.TA_KEY_TEXT_DECORATION_LINE /* 15 */:
                        return "INTERRUPTED";
                    case 16:
                        return "API_UNAVAILABLE";
                    case 17:
                        return "SIGN_IN_FAILED";
                    case TextAttributeProps.TA_KEY_TEXT_SHADOW_RADIUS /* 18 */:
                        return "SERVICE_UPDATING";
                    case TextAttributeProps.TA_KEY_TEXT_SHADOW_COLOR /* 19 */:
                        return "SERVICE_MISSING_PERMISSION";
                    case TextAttributeProps.TA_KEY_TEXT_SHADOW_OFFSET_DX /* 20 */:
                        return "RESTRICTED_PROFILE";
                    case TextAttributeProps.TA_KEY_TEXT_SHADOW_OFFSET_DY /* 21 */:
                        return "API_VERSION_UPDATE_REQUIRED";
                    case TextAttributeProps.TA_KEY_IS_HIGHLIGHTED /* 22 */:
                        return "RESOLUTION_ACTIVITY_NOT_FOUND";
                    case TextAttributeProps.TA_KEY_LAYOUT_DIRECTION /* 23 */:
                        return "API_DISABLED";
                    case TextAttributeProps.TA_KEY_ACCESSIBILITY_ROLE /* 24 */:
                        return "API_DISABLED_FOR_CONNECTION";
                    case TextAttributeProps.TA_KEY_LINE_BREAK_STRATEGY /* 25 */:
                        return "API_INSTALL_REQUIRED";
                    default:
                        StringBuilder sb = new StringBuilder(String.valueOf(i6).length() + 20);
                        sb.append("UNKNOWN_ERROR_CODE(");
                        sb.append(i6);
                        sb.append(")");
                        return sb.toString();
                }
        }
    }

    public Integer d() {
        return this.f6028q;
    }

    public int e() {
        return this.f6025n;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C0460b)) {
            return false;
        }
        C0460b c0460b = (C0460b) obj;
        return this.f6025n == c0460b.f6025n && AbstractC0731n.a(this.f6026o, c0460b.f6026o) && AbstractC0731n.a(this.f6027p, c0460b.f6027p) && AbstractC0731n.a(this.f6028q, c0460b.f6028q);
    }

    public String f() {
        return this.f6027p;
    }

    public int hashCode() {
        return AbstractC0731n.b(Integer.valueOf(this.f6025n), this.f6026o, this.f6027p, this.f6028q);
    }

    public PendingIntent i() {
        return this.f6026o;
    }

    public boolean l() {
        return (this.f6025n == 0 || this.f6026o == null) ? false : true;
    }

    public boolean m() {
        return this.f6025n == 0;
    }

    public void n(Activity activity, int i6) throws IntentSender.SendIntentException {
        if (l()) {
            PendingIntent pendingIntent = this.f6026o;
            AbstractC0733p.l(pendingIntent);
            activity.startIntentSenderForResult(pendingIntent.getIntentSender(), i6, null, 0, 0, 0);
        }
    }

    public String toString() {
        AbstractC0731n.a aVarC = AbstractC0731n.c(this);
        aVarC.a("statusCode", o(this.f6025n));
        aVarC.a("resolution", this.f6026o);
        aVarC.a("message", this.f6027p);
        aVarC.a("clientMethodKey", this.f6028q);
        return aVarC.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i6) {
        int i7 = this.f6024m;
        int iA = AbstractC1376b.a(parcel);
        AbstractC1376b.j(parcel, 1, i7);
        AbstractC1376b.j(parcel, 2, e());
        AbstractC1376b.p(parcel, 3, i(), i6, false);
        AbstractC1376b.q(parcel, 4, f(), false);
        AbstractC1376b.m(parcel, 5, d(), false);
        AbstractC1376b.b(parcel, iA);
    }

    public C0460b(int i6) {
        this(i6, null, null);
    }

    public C0460b(int i6, PendingIntent pendingIntent) {
        this(i6, pendingIntent, null);
    }

    public C0460b(int i6, PendingIntent pendingIntent, String str) {
        this(1, i6, pendingIntent, str, null);
    }
}
