package q;

import android.util.Base64;
import java.util.List;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    private final String f16936a;

    /* renamed from: b, reason: collision with root package name */
    private final String f16937b;

    /* renamed from: c, reason: collision with root package name */
    private final String f16938c;

    /* renamed from: d, reason: collision with root package name */
    private final List f16939d;

    /* renamed from: e, reason: collision with root package name */
    private final int f16940e = 0;

    /* renamed from: f, reason: collision with root package name */
    private final String f16941f;

    public e(String str, String str2, String str3, List list) {
        this.f16936a = (String) r.f.f(str);
        this.f16937b = (String) r.f.f(str2);
        this.f16938c = (String) r.f.f(str3);
        this.f16939d = (List) r.f.f(list);
        this.f16941f = a(str, str2, str3);
    }

    private String a(String str, String str2, String str3) {
        return str + "-" + str2 + "-" + str3;
    }

    public List b() {
        return this.f16939d;
    }

    public int c() {
        return this.f16940e;
    }

    String d() {
        return this.f16941f;
    }

    public String e() {
        return this.f16936a;
    }

    public String f() {
        return this.f16937b;
    }

    public String g() {
        return this.f16938c;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("FontRequest {mProviderAuthority: " + this.f16936a + ", mProviderPackage: " + this.f16937b + ", mQuery: " + this.f16938c + ", mCertificates:");
        for (int i6 = 0; i6 < this.f16939d.size(); i6++) {
            sb.append(" [");
            List list = (List) this.f16939d.get(i6);
            for (int i7 = 0; i7 < list.size(); i7++) {
                sb.append(" \"");
                sb.append(Base64.encodeToString((byte[]) list.get(i7), 0));
                sb.append("\"");
            }
            sb.append(" ]");
        }
        sb.append("}");
        sb.append("mCertificatesArray: " + this.f16940e);
        return sb.toString();
    }
}
