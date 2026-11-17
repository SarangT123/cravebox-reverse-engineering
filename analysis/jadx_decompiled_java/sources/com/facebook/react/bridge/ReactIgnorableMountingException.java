package com.facebook.react.bridge;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class ReactIgnorableMountingException extends RuntimeException {
    public static final Companion Companion = new Companion(null);

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final boolean isIgnorable(Throwable e6) {
            kotlin.jvm.internal.m.f(e6, "e");
            while (e6 != null) {
                if (e6 instanceof ReactIgnorableMountingException) {
                    return true;
                }
                e6 = e6.getCause();
            }
            return false;
        }

        private Companion() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReactIgnorableMountingException(String m6) {
        super(m6);
        kotlin.jvm.internal.m.f(m6, "m");
    }

    public static final boolean isIgnorable(Throwable th) {
        return Companion.isIgnorable(th);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReactIgnorableMountingException(Throwable e6) {
        super(e6);
        kotlin.jvm.internal.m.f(e6, "e");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReactIgnorableMountingException(String m6, Throwable e6) {
        super(m6, e6);
        kotlin.jvm.internal.m.f(m6, "m");
        kotlin.jvm.internal.m.f(e6, "e");
    }
}
