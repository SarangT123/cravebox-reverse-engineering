package com.facebook.react.modules.debug;

import T4.AbstractC0390o;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.m;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class DidJSUpdateUiDuringFrameDetectorKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final void cleanUp(ArrayList<Long> arrayList, long j6) {
        int size = arrayList.size();
        int i6 = 0;
        for (int i7 = 0; i7 < size; i7++) {
            if (arrayList.get(i7).longValue() < j6) {
                i6++;
            }
        }
        if (i6 > 0) {
            int i8 = size - i6;
            for (int i9 = 0; i9 < i8; i9++) {
                arrayList.set(i9, arrayList.get(i9 + i6));
            }
            AbstractC0390o.I(arrayList, i6);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long getLastEventBetweenTimestamps(ArrayList<Long> arrayList, long j6, long j7) {
        Iterator<Long> it = arrayList.iterator();
        m.e(it, "iterator(...)");
        long j8 = -1;
        while (it.hasNext()) {
            Long next = it.next();
            m.e(next, "next(...)");
            long jLongValue = next.longValue();
            if (j6 <= jLongValue && jLongValue < j7) {
                j8 = jLongValue;
            } else if (jLongValue >= j7) {
                break;
            }
        }
        return j8;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean hasEventBetweenTimestamps(ArrayList<Long> arrayList, long j6, long j7) {
        if (arrayList != null && arrayList.isEmpty()) {
            return false;
        }
        int size = arrayList.size();
        int i6 = 0;
        while (i6 < size) {
            Long l6 = arrayList.get(i6);
            i6++;
            long jLongValue = l6.longValue();
            if (j6 <= jLongValue && jLongValue < j7) {
                return true;
            }
        }
        return false;
    }
}
