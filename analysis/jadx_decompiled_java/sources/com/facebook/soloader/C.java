package com.facebook.soloader;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class C {
    private static boolean a(String str) {
        Matcher matcher = Pattern.compile("\\P{ASCII}+").matcher(str);
        if (!matcher.find()) {
            return false;
        }
        p.g("SoLoader", "Library name is corrupted, contains non-ASCII characters " + matcher.group());
        return true;
    }

    public static B b(String str, UnsatisfiedLinkError unsatisfiedLinkError) {
        B b6;
        if (unsatisfiedLinkError.getMessage() != null && unsatisfiedLinkError.getMessage().contains("ELF")) {
            p.a("SoLoader", "Corrupted lib file detected");
            b6 = new y(str, unsatisfiedLinkError.toString());
        } else if (a(str)) {
            p.a("SoLoader", "Corrupted lib name detected");
            b6 = new z(str, "corrupted lib name: " + unsatisfiedLinkError.toString());
        } else {
            b6 = new B(str, unsatisfiedLinkError.toString());
        }
        b6.initCause(unsatisfiedLinkError);
        return b6;
    }
}
