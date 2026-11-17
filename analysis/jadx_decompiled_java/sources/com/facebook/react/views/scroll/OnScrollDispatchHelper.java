package com.facebook.react.views.scroll;

import android.os.SystemClock;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class OnScrollDispatchHelper {
    private static final Companion Companion = new Companion(null);
    private static final int MIN_EVENT_SEPARATION_MS = 10;
    private float xFlingVelocity;
    private float yFlingVelocity;
    private int prevX = androidx.customview.widget.a.INVALID_ID;
    private int prevY = androidx.customview.widget.a.INVALID_ID;
    private long lastScrollEventTimeMs = -11;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public final float getXFlingVelocity() {
        return this.xFlingVelocity;
    }

    public final float getYFlingVelocity() {
        return this.yFlingVelocity;
    }

    public final boolean onScrollChanged(int i6, int i7) {
        long jUptimeMillis = SystemClock.uptimeMillis();
        long j6 = this.lastScrollEventTimeMs;
        boolean z6 = (jUptimeMillis - j6 <= 10 && this.prevX == i6 && this.prevY == i7) ? false : true;
        if (jUptimeMillis - j6 != 0) {
            this.xFlingVelocity = (i6 - this.prevX) / (jUptimeMillis - j6);
            this.yFlingVelocity = (i7 - this.prevY) / (jUptimeMillis - j6);
        }
        this.lastScrollEventTimeMs = jUptimeMillis;
        this.prevX = i6;
        this.prevY = i7;
        return z6;
    }
}
