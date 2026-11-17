package com.facebook.react.modules.network;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.m;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class HeaderUtil {
    public static final Companion Companion = new Companion(null);

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final String stripHeaderName(String name) {
            m.f(name, "name");
            StringBuilder sb = new StringBuilder(name.length());
            int length = name.length();
            boolean z6 = false;
            for (int i6 = 0; i6 < length; i6++) {
                char cCharAt = name.charAt(i6);
                if (m.g(cCharAt, 32) <= 0 || m.g(cCharAt, 127) >= 0) {
                    z6 = true;
                } else {
                    sb.append(cCharAt);
                }
            }
            if (!z6) {
                return name;
            }
            String string = sb.toString();
            m.e(string, "toString(...)");
            return string;
        }

        private Companion() {
        }
    }

    public static final String stripHeaderName(String str) {
        return Companion.stripHeaderName(str);
    }
}
