package com.facebook.react.uimanager;

import com.facebook.react.bridge.NativeArray;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableType;
import m5.AbstractC1715h;
import r0.AbstractC1855a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class TransformHelper {
    public static final TransformHelper INSTANCE = new TransformHelper();
    private static final ThreadLocal<double[]> helperMatrix = new ThreadLocal<double[]>() { // from class: com.facebook.react.uimanager.TransformHelper$helperMatrix$1
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // java.lang.ThreadLocal
        public double[] initialValue() {
            return new double[16];
        }
    };

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ReadableType.values().length];
            try {
                iArr[ReadableType.Number.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ReadableType.String.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private TransformHelper() {
    }

    private final double convertToRadians(ReadableMap readableMap, String str) throws NumberFormatException {
        double d6;
        boolean z6 = true;
        if (readableMap.getType(str) == ReadableType.String) {
            String string = readableMap.getString(str);
            kotlin.jvm.internal.m.c(string);
            if (AbstractC1715h.v(string, "rad", false, 2, null)) {
                string = AbstractC1715h.L0(string, 3);
            } else if (AbstractC1715h.v(string, "deg", false, 2, null)) {
                string = AbstractC1715h.L0(string, 3);
                z6 = false;
            }
            d6 = Double.parseDouble(string);
        } else {
            d6 = readableMap.getDouble(str);
        }
        return z6 ? d6 : MatrixMathHelper.degreesToRadians(d6);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0043  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final double[] getTranslateForTransformOrigin(float r21, float r22, com.facebook.react.bridge.ReadableArray r23, boolean r24) throws java.lang.NumberFormatException {
        /*
            r20 = this;
            r0 = r21
            r1 = r22
            r2 = r23
            r3 = 0
            if (r2 == 0) goto L9a
            r4 = 0
            int r5 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
            if (r5 != 0) goto L14
            int r4 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r4 != 0) goto L14
            goto L9a
        L14:
            double r4 = (double) r0
            r6 = 4611686018427387904(0x4000000000000000, double:2.0)
            double r4 = r4 / r6
            double r8 = (double) r1
            double r8 = r8 / r6
            r6 = 3
            double[] r7 = new double[r6]
            r10 = 0
            r7[r10] = r4
            r11 = 1
            r7[r11] = r8
            r12 = 0
            r14 = 2
            r7[r14] = r12
            int r12 = r2.size()
            int r12 = java.lang.Math.min(r12, r6)
            r13 = r10
        L31:
            if (r13 >= r12) goto L83
            com.facebook.react.bridge.ReadableType r15 = r2.getType(r13)
            int[] r16 = com.facebook.react.uimanager.TransformHelper.WhenMappings.$EnumSwitchMapping$0
            int r15 = r15.ordinal()
            r15 = r16[r15]
            if (r15 == r11) goto L73
            if (r15 == r14) goto L47
        L43:
            r15 = r10
            r19 = r11
            goto L7c
        L47:
            if (r24 == 0) goto L43
            java.lang.String r15 = r2.getString(r13)
            kotlin.jvm.internal.m.c(r15)
            java.lang.String r6 = "%"
            boolean r6 = m5.AbstractC1715h.v(r15, r6, r10, r14, r3)
            if (r6 == 0) goto L43
            java.lang.String r6 = m5.AbstractC1715h.L0(r15, r11)
            double r17 = java.lang.Double.parseDouble(r6)
            if (r13 != 0) goto L67
            r6 = r0
        L63:
            r15 = r10
            r19 = r11
            goto L69
        L67:
            r6 = r1
            goto L63
        L69:
            double r10 = (double) r6
            double r10 = r10 * r17
            r17 = 4636737291354636288(0x4059000000000000, double:100.0)
            double r10 = r10 / r17
            r7[r13] = r10
            goto L7c
        L73:
            r15 = r10
            r19 = r11
            double r10 = r2.getDouble(r13)
            r7[r13] = r10
        L7c:
            int r13 = r13 + 1
            r10 = r15
            r11 = r19
            r6 = 3
            goto L31
        L83:
            r15 = r10
            r19 = r11
            double r0 = -r4
            r2 = r7[r15]
            double r0 = r0 + r2
            double r2 = -r8
            r4 = r7[r19]
            double r2 = r2 + r4
            r4 = r7[r14]
            r6 = 3
            double[] r6 = new double[r6]
            r6[r15] = r0
            r6[r19] = r2
            r6[r14] = r4
            return r6
        L9a:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.react.uimanager.TransformHelper.getTranslateForTransformOrigin(float, float, com.facebook.react.bridge.ReadableArray, boolean):double[]");
    }

    private static final native void nativeProcessTransform(NativeArray nativeArray, double[] dArr, float f6, float f7, NativeArray nativeArray2);

    private final double parseTranslateValue(String str, double d6) {
        try {
            return AbstractC1715h.v(str, "%", false, 2, null) ? (Double.parseDouble(AbstractC1715h.L0(str, 1)) * d6) / 100.0d : Double.parseDouble(str);
        } catch (NumberFormatException unused) {
            AbstractC1855a.I("ReactNative", "Invalid translate value: " + str);
            return 0.0d;
        }
    }

    public static final void processTransform(ReadableArray transforms, double[] result) {
        kotlin.jvm.internal.m.f(transforms, "transforms");
        kotlin.jvm.internal.m.f(result, "result");
        processTransform(transforms, result, 0.0f, 0.0f, null, false);
    }

    public static final void processTransform(ReadableArray transforms, double[] result, float f6, float f7, ReadableArray readableArray) {
        kotlin.jvm.internal.m.f(transforms, "transforms");
        kotlin.jvm.internal.m.f(result, "result");
        processTransform(transforms, result, f6, f7, readableArray, false);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:108:0x024a A[PHI: r6 r7
      0x024a: PHI (r6v24 int) = 
      (r6v4 int)
      (r6v5 int)
      (r6v6 int)
      (r6v7 int)
      (r6v8 int)
      (r6v9 int)
      (r6v10 int)
      (r6v11 int)
      (r6v12 int)
      (r6v13 int)
      (r6v25 int)
     binds: [B:107:0x0248, B:97:0x0218, B:91:0x01f9, B:87:0x01e1, B:83:0x01cb, B:79:0x01b5, B:75:0x019c, B:71:0x0184, B:67:0x016c, B:63:0x0156, B:29:0x00a5] A[DONT_GENERATE, DONT_INLINE]
      0x024a: PHI (r7v25 char) = 
      (r7v4 char)
      (r7v5 char)
      (r7v6 char)
      (r7v7 char)
      (r7v8 char)
      (r7v9 char)
      (r7v10 char)
      (r7v11 char)
      (r7v12 char)
      (r7v13 char)
      (r7v26 char)
     binds: [B:107:0x0248, B:97:0x0218, B:91:0x01f9, B:87:0x01e1, B:83:0x01cb, B:79:0x01b5, B:75:0x019c, B:71:0x0184, B:67:0x016c, B:63:0x0156, B:29:0x00a5] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void processTransform(com.facebook.react.bridge.ReadableArray r21, double[] r22, float r23, float r24, com.facebook.react.bridge.ReadableArray r25, boolean r26) {
        /*
            Method dump skipped, instructions count: 738
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.react.uimanager.TransformHelper.processTransform(com.facebook.react.bridge.ReadableArray, double[], float, float, com.facebook.react.bridge.ReadableArray, boolean):void");
    }
}
