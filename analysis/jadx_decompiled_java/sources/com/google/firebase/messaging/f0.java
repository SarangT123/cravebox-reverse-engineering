package com.google.firebase.messaging;

import android.text.TextUtils;
import android.util.Log;
import c2.AbstractC0731n;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
final class f0 {

    /* renamed from: d, reason: collision with root package name */
    private static final Pattern f13841d = Pattern.compile("[a-zA-Z0-9-_.~%]{1,900}");

    /* renamed from: a, reason: collision with root package name */
    private final String f13842a;

    /* renamed from: b, reason: collision with root package name */
    private final String f13843b;

    /* renamed from: c, reason: collision with root package name */
    private final String f13844c;

    private f0(String str, String str2) {
        this.f13842a = d(str2, str);
        this.f13843b = str;
        this.f13844c = str + "!" + str2;
    }

    static f0 a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        String[] strArrSplit = str.split("!", -1);
        if (strArrSplit.length != 2) {
            return null;
        }
        return new f0(strArrSplit[0], strArrSplit[1]);
    }

    private static String d(String str, String str2) {
        if (str != null && str.startsWith("/topics/")) {
            Log.w("FirebaseMessaging", String.format("Format /topics/topic-name is deprecated. Only 'topic-name' should be used in %s.", str2));
            str = str.substring(8);
        }
        if (str == null || !f13841d.matcher(str).matches()) {
            throw new IllegalArgumentException(String.format("Invalid topic name: %s does not match the allowed format %s.", str, "[a-zA-Z0-9-_.~%]{1,900}"));
        }
        return str;
    }

    public static f0 f(String str) {
        return new f0("S", str);
    }

    public static f0 g(String str) {
        return new f0("U", str);
    }

    public String b() {
        return this.f13843b;
    }

    public String c() {
        return this.f13842a;
    }

    public String e() {
        return this.f13844c;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof f0)) {
            return false;
        }
        f0 f0Var = (f0) obj;
        return this.f13842a.equals(f0Var.f13842a) && this.f13843b.equals(f0Var.f13843b);
    }

    public int hashCode() {
        return AbstractC0731n.b(this.f13843b, this.f13842a);
    }
}
