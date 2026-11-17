package com.facebook.yoga;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class t extends YogaNodeJNIBase {
    public t(c cVar) {
        super(cVar);
    }

    protected void finalize() throws Throwable {
        try {
            w0();
        } finally {
            super.finalize();
        }
    }

    public void w0() {
        long j6 = this.f11120r;
        if (j6 != 0) {
            this.f11120r = 0L;
            YogaNative.jni_YGNodeFinalizeJNI(j6);
        }
    }
}
