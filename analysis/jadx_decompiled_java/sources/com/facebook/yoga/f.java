package com.facebook.yoga;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class f extends e {
    public void c() {
        long j6 = this.f11145c;
        if (j6 != 0) {
            this.f11145c = 0L;
            YogaNative.jni_YGConfigFreeJNI(j6);
        }
    }

    protected void finalize() throws Throwable {
        try {
            c();
        } finally {
            super.finalize();
        }
    }
}
