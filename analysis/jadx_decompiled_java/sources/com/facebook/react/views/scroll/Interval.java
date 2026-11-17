package com.facebook.react.views.scroll;

import com.facebook.react.internal.featureflags.ReactNativeFeatureFlags;
import kotlin.jvm.internal.m;
import r0.AbstractC1855a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
final class Interval {
    private final int end;
    private final String id;
    private final int start;

    public Interval(int i6, int i7, String id) {
        m.f(id, "id");
        this.start = i6;
        this.end = i7;
        this.id = id;
    }

    public static /* synthetic */ Interval copy$default(Interval interval, int i6, int i7, String str, int i8, Object obj) {
        if ((i8 & 1) != 0) {
            i6 = interval.start;
        }
        if ((i8 & 2) != 0) {
            i7 = interval.end;
        }
        if ((i8 & 4) != 0) {
            str = interval.id;
        }
        return interval.copy(i6, i7, str);
    }

    public final int component1() {
        return this.start;
    }

    public final int component2() {
        return this.end;
    }

    public final String component3() {
        return this.id;
    }

    public final Interval copy(int i6, int i7, String id) {
        m.f(id, "id");
        return new Interval(i6, i7, id);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Interval)) {
            return false;
        }
        Interval interval = (Interval) obj;
        return this.start == interval.start && this.end == interval.end && m.b(this.id, interval.id);
    }

    public final int getEnd() {
        return this.end;
    }

    public final String getId() {
        return this.id;
    }

    public final int getStart() {
        return this.start;
    }

    public int hashCode() {
        return (((Integer.hashCode(this.start) * 31) + Integer.hashCode(this.end)) * 31) + this.id.hashCode();
    }

    public final boolean intersects(Interval other) {
        m.f(other, "other");
        if (VirtualViewContainerKt.getIS_DEBUG_BUILD() && ReactNativeFeatureFlags.enableVirtualViewDebugFeatures()) {
            AbstractC1855a.b("VirtualViewContainerStateExperimental:Interval: intersect", this.id + ":(" + this.start + ", " + this.end + ") vs " + other.id + ":(" + other.start + ", " + other.end + ")");
        }
        return this.start < other.end && other.start < this.end;
    }

    public String toString() {
        return "Interval(start=" + this.start + ", end=" + this.end + ", id=" + this.id + ")";
    }
}
