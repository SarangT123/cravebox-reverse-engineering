package s;

import android.view.View;
import android.view.accessibility.AccessibilityRecord;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class y {
    public static void a(AccessibilityRecord accessibilityRecord, int i6) {
        accessibilityRecord.setMaxScrollX(i6);
    }

    public static void b(AccessibilityRecord accessibilityRecord, int i6) {
        accessibilityRecord.setMaxScrollY(i6);
    }

    public static void c(AccessibilityRecord accessibilityRecord, View view, int i6) {
        accessibilityRecord.setSource(view, i6);
    }
}
