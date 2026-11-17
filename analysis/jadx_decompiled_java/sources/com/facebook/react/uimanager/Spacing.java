package com.facebook.react.uimanager;

import T4.AbstractC0384i;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import java.util.Arrays;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class Spacing {
    public static final int ALL = 8;
    public static final int BLOCK = 9;
    public static final int BLOCK_END = 10;
    public static final int BLOCK_START = 11;
    public static final int BOTTOM = 3;
    public static final int END = 5;
    public static final int HORIZONTAL = 6;
    public static final int LEFT = 0;
    public static final int RIGHT = 2;
    public static final int START = 4;
    public static final int TOP = 1;
    public static final int VERTICAL = 7;
    private final float defaultValue;
    private boolean hasAliasesSet;
    private final float[] spacing;
    private int valueFlags;
    public static final Companion Companion = new Companion(null);
    private static final int[] flagsMap = {1, 2, 4, 8, 16, 32, 64, IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT, IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER, IntBufferBatchMountItem.INSTRUCTION_UPDATE_PADDING, IntBufferBatchMountItem.INSTRUCTION_UPDATE_OVERFLOW_INSET, 2048};

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final float[] newFullSpacingArray() {
            float f6 = com.facebook.yoga.g.f11147b;
            return new float[]{f6, f6, f6, f6, f6, f6, f6, f6, f6, f6, f6, f6};
        }

        private Companion() {
        }
    }

    public Spacing(float f6, float[] spacing) {
        kotlin.jvm.internal.m.f(spacing, "spacing");
        this.defaultValue = f6;
        this.spacing = spacing;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x000c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final float get(int r5) {
        /*
            r4 = this;
            r0 = 4
            if (r5 == r0) goto Lc
            r0 = 5
            if (r5 == r0) goto Lc
            switch(r5) {
                case 9: goto Lc;
                case 10: goto Lc;
                case 11: goto Lc;
                default: goto L9;
            }
        L9:
            float r0 = r4.defaultValue
            goto Le
        Lc:
            float r0 = com.facebook.yoga.g.f11147b
        Le:
            int r1 = r4.valueFlags
            if (r1 != 0) goto L13
            goto L42
        L13:
            int[] r2 = com.facebook.react.uimanager.Spacing.flagsMap
            r3 = r2[r5]
            r3 = r3 & r1
            if (r3 == 0) goto L1f
            float[] r0 = r4.spacing
            r5 = r0[r5]
            return r5
        L1f:
            boolean r3 = r4.hasAliasesSet
            if (r3 == 0) goto L42
            r3 = 1
            if (r5 == r3) goto L2b
            r3 = 3
            if (r5 == r3) goto L2b
            r5 = 6
            goto L2c
        L2b:
            r5 = 7
        L2c:
            r3 = r2[r5]
            r3 = r3 & r1
            if (r3 == 0) goto L36
            float[] r0 = r4.spacing
            r5 = r0[r5]
            return r5
        L36:
            r5 = 8
            r2 = r2[r5]
            r1 = r1 & r2
            if (r1 == 0) goto L42
            float[] r0 = r4.spacing
            r5 = r0[r5]
            return r5
        L42:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.react.uimanager.Spacing.get(int):float");
    }

    public final float getRaw(int i6) {
        return this.spacing[i6];
    }

    public final float getWithFallback(int i6, int i7) {
        return (this.valueFlags & flagsMap[i6]) != 0 ? this.spacing[i6] : get(i7);
    }

    public final void reset() {
        AbstractC0384i.m(this.spacing, com.facebook.yoga.g.f11147b, 0, 0, 6, null);
        this.hasAliasesSet = false;
        this.valueFlags = 0;
    }

    public final boolean set(int i6, float f6) {
        if (FloatUtil.floatsEqual(this.spacing[i6], f6)) {
            return false;
        }
        this.spacing[i6] = f6;
        int i7 = com.facebook.yoga.g.a(f6) ? (~flagsMap[i6]) & this.valueFlags : flagsMap[i6] | this.valueFlags;
        this.valueFlags = i7;
        int[] iArr = flagsMap;
        this.hasAliasesSet = ((iArr[8] & i7) == 0 && (iArr[7] & i7) == 0 && (iArr[6] & i7) == 0 && (i7 & iArr[9]) == 0) ? false : true;
        return true;
    }

    public Spacing() {
        this(0.0f, Companion.newFullSpacingArray());
    }

    public Spacing(float f6) {
        this(f6, Companion.newFullSpacingArray());
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public Spacing(Spacing original) {
        kotlin.jvm.internal.m.f(original, "original");
        float f6 = original.defaultValue;
        float[] fArr = original.spacing;
        float[] fArrCopyOf = Arrays.copyOf(fArr, fArr.length);
        kotlin.jvm.internal.m.e(fArrCopyOf, "copyOf(...)");
        this(f6, fArrCopyOf);
        this.valueFlags = original.valueFlags;
        this.hasAliasesSet = original.hasAliasesSet;
    }
}
