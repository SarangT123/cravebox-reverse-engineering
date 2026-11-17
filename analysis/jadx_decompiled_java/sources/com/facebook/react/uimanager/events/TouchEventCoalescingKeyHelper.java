package com.facebook.react.uimanager.events;

import android.util.SparseIntArray;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class TouchEventCoalescingKeyHelper {
    private final SparseIntArray downTimeToCoalescingKey = new SparseIntArray();

    public final void addCoalescingKey(long j6) {
        this.downTimeToCoalescingKey.put((int) j6, 0);
    }

    public final short getCoalescingKey(long j6) {
        int i6 = this.downTimeToCoalescingKey.get((int) j6, -1);
        if (i6 != -1) {
            return (short) (i6 & 65535);
        }
        throw new RuntimeException("Tried to get non-existent cookie");
    }

    public final boolean hasCoalescingKey(long j6) {
        return this.downTimeToCoalescingKey.get((int) j6, -1) != -1;
    }

    public final void incrementCoalescingKey(long j6) {
        int i6 = (int) j6;
        int i7 = this.downTimeToCoalescingKey.get(i6, -1);
        if (i7 == -1) {
            throw new RuntimeException("Tried to increment non-existent cookie");
        }
        this.downTimeToCoalescingKey.put(i6, i7 + 1);
    }

    public final void removeCoalescingKey(long j6) {
        this.downTimeToCoalescingKey.delete((int) j6);
    }
}
