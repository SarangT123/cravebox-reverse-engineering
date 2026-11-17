package com.facebook.react.uimanager;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class MatrixMathHelper {
    private static final double EPSILON = 1.0E-5d;
    public static final MatrixMathHelper INSTANCE = new MatrixMathHelper();

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static class MatrixDecompositionContext {
        private static final Companion Companion = new Companion(null);
        public double[] perspective = new double[4];
        public double[] scale = new double[3];
        public double[] skew = new double[3];
        public double[] translation = new double[3];
        public double[] rotationDegrees = new double[3];

        /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
        private static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public final void resetArray(double[] dArr) {
                int length = dArr.length;
                for (int i6 = 0; i6 < length; i6++) {
                    dArr[i6] = 0.0d;
                }
            }

            private Companion() {
            }
        }

        public final void reset() {
            Companion companion = Companion;
            companion.resetArray(this.perspective);
            companion.resetArray(this.scale);
            companion.resetArray(this.skew);
            companion.resetArray(this.translation);
            companion.resetArray(this.rotationDegrees);
        }
    }

    private MatrixMathHelper() {
    }

    public static final void applyPerspective(double[] m6, double d6) {
        kotlin.jvm.internal.m.f(m6, "m");
        m6[11] = (-1) / d6;
    }

    public static final void applyRotateX(double[] m6, double d6) {
        kotlin.jvm.internal.m.f(m6, "m");
        m6[5] = Math.cos(d6);
        m6[6] = Math.sin(d6);
        m6[9] = -Math.sin(d6);
        m6[10] = Math.cos(d6);
    }

    public static final void applyRotateY(double[] m6, double d6) {
        kotlin.jvm.internal.m.f(m6, "m");
        m6[0] = Math.cos(d6);
        m6[2] = -Math.sin(d6);
        m6[8] = Math.sin(d6);
        m6[10] = Math.cos(d6);
    }

    public static final void applyRotateZ(double[] m6, double d6) {
        kotlin.jvm.internal.m.f(m6, "m");
        m6[0] = Math.cos(d6);
        m6[1] = Math.sin(d6);
        m6[4] = -Math.sin(d6);
        m6[5] = Math.cos(d6);
    }

    public static final void applyScaleX(double[] m6, double d6) {
        kotlin.jvm.internal.m.f(m6, "m");
        m6[0] = d6;
    }

    public static final void applyScaleY(double[] m6, double d6) {
        kotlin.jvm.internal.m.f(m6, "m");
        m6[5] = d6;
    }

    public static final void applySkewX(double[] m6, double d6) {
        kotlin.jvm.internal.m.f(m6, "m");
        m6[4] = Math.tan(d6);
    }

    public static final void applySkewY(double[] m6, double d6) {
        kotlin.jvm.internal.m.f(m6, "m");
        m6[1] = Math.tan(d6);
    }

    public static final void applyTranslate2D(double[] m6, double d6, double d7) {
        kotlin.jvm.internal.m.f(m6, "m");
        m6[12] = d6;
        m6[13] = d7;
    }

    public static final void applyTranslate3D(double[] m6, double d6, double d7, double d8) {
        kotlin.jvm.internal.m.f(m6, "m");
        m6[12] = d6;
        m6[13] = d7;
        m6[14] = d8;
    }

    public static final double[] createIdentityMatrix() {
        double[] dArr = new double[16];
        resetIdentityMatrix(dArr);
        return dArr;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x00d0 A[LOOP:3: B:36:0x00ce->B:37:0x00d0, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00df A[LOOP:4: B:39:0x00dd->B:40:0x00df, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00ea A[LOOP:5: B:42:0x00e8->B:43:0x00ea, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x018f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void decomposeMatrix(double[] r23, com.facebook.react.uimanager.MatrixMathHelper.MatrixDecompositionContext r24) {
        /*
            Method dump skipped, instructions count: 502
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.react.uimanager.MatrixMathHelper.decomposeMatrix(double[], com.facebook.react.uimanager.MatrixMathHelper$MatrixDecompositionContext):void");
    }

    public static final double degreesToRadians(double d6) {
        return (d6 * 3.141592653589793d) / 180;
    }

    public static final double determinant(double[] matrix) {
        kotlin.jvm.internal.m.f(matrix, "matrix");
        double d6 = matrix[0];
        double d7 = matrix[1];
        double d8 = matrix[2];
        double d9 = matrix[3];
        double d10 = matrix[4];
        double d11 = matrix[5];
        double d12 = matrix[6];
        double d13 = matrix[7];
        double d14 = matrix[8];
        double d15 = matrix[9];
        double d16 = matrix[10];
        double d17 = matrix[11];
        double d18 = matrix[12];
        double d19 = matrix[13];
        double d20 = matrix[14];
        double d21 = matrix[15];
        double d22 = d9 * d12;
        double d23 = d8 * d13;
        double d24 = d9 * d11;
        double d25 = d7 * d13;
        double d26 = d8 * d11;
        double d27 = d7 * d12;
        double d28 = d9 * d10;
        double d29 = d13 * d6;
        double d30 = d8 * d10;
        double d31 = d12 * d6;
        double d32 = d7 * d10;
        double d33 = d6 * d11;
        return ((((((((((((((((((((((((d22 * d15) * d18) - ((d23 * d15) * d18)) - ((d24 * d16) * d18)) + ((d25 * d16) * d18)) + ((d26 * d17) * d18)) - ((d27 * d17) * d18)) - ((d22 * d14) * d19)) + ((d23 * d14) * d19)) + ((d28 * d16) * d19)) - ((d29 * d16) * d19)) - ((d30 * d17) * d19)) + ((d31 * d17) * d19)) + ((d24 * d14) * d20)) - ((d25 * d14) * d20)) - ((d28 * d15) * d20)) + ((d29 * d15) * d20)) + ((d32 * d17) * d20)) - ((d17 * d33) * d20)) - ((d26 * d14) * d21)) + ((d27 * d14) * d21)) + ((d30 * d15) * d21)) - ((d31 * d15) * d21)) - ((d32 * d16) * d21)) + (d33 * d16 * d21);
    }

    public static final double[] inverse(double[] matrix) {
        kotlin.jvm.internal.m.f(matrix, "matrix");
        double dDeterminant = determinant(matrix);
        if (INSTANCE.isZero(dDeterminant)) {
            return matrix;
        }
        double d6 = matrix[0];
        double d7 = matrix[1];
        double d8 = matrix[2];
        double d9 = matrix[3];
        double d10 = matrix[4];
        double d11 = matrix[5];
        double d12 = matrix[6];
        double d13 = matrix[7];
        double d14 = matrix[8];
        double d15 = matrix[9];
        double d16 = matrix[10];
        double d17 = matrix[11];
        double d18 = matrix[12];
        double d19 = matrix[13];
        double d20 = matrix[14];
        double d21 = matrix[15];
        double d22 = d12 * d17;
        double d23 = d13 * d16;
        double d24 = d13 * d15;
        double d25 = d11 * d17;
        double d26 = d12 * d15;
        double d27 = d11 * d16;
        double d28 = d9 * d16;
        double d29 = d8 * d17;
        double d30 = d9 * d15;
        double d31 = d7 * d17;
        double d32 = d8 * d15;
        double d33 = d7 * d16;
        double d34 = d8 * d13;
        double d35 = d9 * d12;
        double d36 = d9 * d11;
        double d37 = d7 * d13;
        double d38 = d8 * d11;
        double d39 = d7 * d12;
        double d40 = (d23 * d18) - (d22 * d18);
        double d41 = d13 * d14;
        double d42 = d10 * d17;
        double d43 = d12 * d14;
        double d44 = d10 * d16;
        double d45 = (d29 * d18) - (d28 * d18);
        double d46 = d9 * d14;
        double d47 = d6 * d17;
        double d48 = d8 * d14;
        double d49 = d6 * d16;
        double d50 = d9 * d10;
        double d51 = d13 * d6;
        double d52 = d8 * d10;
        double d53 = d12 * d6;
        double d54 = (((d25 * d18) - (d24 * d18)) + (d41 * d19)) - (d42 * d19);
        double d55 = d11 * d14;
        double d56 = d10 * d15;
        double d57 = (((d30 * d18) - (d31 * d18)) - (d46 * d19)) + (d47 * d19);
        double d58 = d7 * d14;
        double d59 = d6 * d15;
        double d60 = d7 * d10;
        double d61 = d6 * d11;
        return new double[]{((((((d22 * d19) - (d23 * d19)) + (d24 * d20)) - (d25 * d20)) - (d26 * d21)) + (d27 * d21)) / dDeterminant, ((((((d28 * d19) - (d29 * d19)) - (d30 * d20)) + (d31 * d20)) + (d32 * d21)) - (d33 * d21)) / dDeterminant, ((((((d34 * d19) - (d35 * d19)) + (d36 * d20)) - (d37 * d20)) - (d38 * d21)) + (d39 * d21)) / dDeterminant, ((((((d35 * d15) - (d34 * d15)) - (d36 * d16)) + (d37 * d16)) + (d38 * d17)) - (d39 * d17)) / dDeterminant, ((((d40 - (d41 * d20)) + (d42 * d20)) + (d43 * d21)) - (d44 * d21)) / dDeterminant, ((((d45 + (d46 * d20)) - (d47 * d20)) - (d48 * d21)) + (d49 * d21)) / dDeterminant, ((((((d35 * d18) - (d34 * d18)) - (d50 * d20)) + (d51 * d20)) + (d52 * d21)) - (d53 * d21)) / dDeterminant, ((((((d34 * d14) - (d35 * d14)) + (d50 * d16)) - (d51 * d16)) - (d52 * d17)) + (d53 * d17)) / dDeterminant, ((d54 - (d55 * d21)) + (d56 * d21)) / dDeterminant, ((d57 + (d58 * d21)) - (d59 * d21)) / dDeterminant, ((((((d37 * d18) - (d36 * d18)) + (d50 * d19)) - (d51 * d19)) - (d60 * d21)) + (d21 * d61)) / dDeterminant, ((((((d36 * d14) - (d37 * d14)) - (d50 * d15)) + (d51 * d15)) + (d60 * d17)) - (d17 * d61)) / dDeterminant, ((((((d26 * d18) - (d27 * d18)) - (d43 * d19)) + (d44 * d19)) + (d55 * d20)) - (d56 * d20)) / dDeterminant, ((((((d33 * d18) - (d32 * d18)) + (d48 * d19)) - (d49 * d19)) - (d58 * d20)) + (d59 * d20)) / dDeterminant, ((((((d38 * d18) - (d18 * d39)) - (d52 * d19)) + (d19 * d53)) + (d60 * d20)) - (d20 * d61)) / dDeterminant, ((((((d39 * d14) - (d38 * d14)) + (d52 * d15)) - (d53 * d15)) - (d60 * d16)) + (d61 * d16)) / dDeterminant};
    }

    private final boolean isZero(double d6) {
        return !Double.isNaN(d6) && Math.abs(d6) < EPSILON;
    }

    public static final void multiplyInto(double[] out, double[] a6, double[] b6) {
        kotlin.jvm.internal.m.f(out, "out");
        kotlin.jvm.internal.m.f(a6, "a");
        kotlin.jvm.internal.m.f(b6, "b");
        double d6 = a6[0];
        double d7 = a6[1];
        double d8 = a6[2];
        double d9 = a6[3];
        double d10 = a6[4];
        double d11 = a6[5];
        double d12 = a6[6];
        double d13 = a6[7];
        double d14 = a6[8];
        double d15 = a6[9];
        double d16 = a6[10];
        double d17 = a6[11];
        double d18 = a6[12];
        double d19 = a6[13];
        double d20 = a6[14];
        double d21 = a6[15];
        double d22 = b6[0];
        double d23 = b6[1];
        double d24 = b6[2];
        double d25 = b6[3];
        out[0] = (d22 * d6) + (d23 * d10) + (d24 * d14) + (d25 * d18);
        out[1] = (d22 * d7) + (d23 * d11) + (d24 * d15) + (d25 * d19);
        out[2] = (d22 * d8) + (d23 * d12) + (d24 * d16) + (d25 * d20);
        out[3] = (d22 * d9) + (d23 * d13) + (d24 * d17) + (d25 * d21);
        double d26 = b6[4];
        double d27 = b6[5];
        double d28 = b6[6];
        double d29 = b6[7];
        out[4] = (d26 * d6) + (d27 * d10) + (d28 * d14) + (d29 * d18);
        out[5] = (d26 * d7) + (d27 * d11) + (d28 * d15) + (d29 * d19);
        out[6] = (d26 * d8) + (d27 * d12) + (d28 * d16) + (d29 * d20);
        out[7] = (d26 * d9) + (d27 * d13) + (d28 * d17) + (d29 * d21);
        double d30 = b6[8];
        double d31 = b6[9];
        double d32 = b6[10];
        double d33 = b6[11];
        out[8] = (d30 * d6) + (d31 * d10) + (d32 * d14) + (d33 * d18);
        out[9] = (d30 * d7) + (d31 * d11) + (d32 * d15) + (d33 * d19);
        out[10] = (d30 * d8) + (d31 * d12) + (d32 * d16) + (d33 * d20);
        out[11] = (d30 * d9) + (d31 * d13) + (d32 * d17) + (d33 * d21);
        double d34 = b6[12];
        double d35 = b6[13];
        double d36 = b6[14];
        double d37 = b6[15];
        out[12] = (d6 * d34) + (d10 * d35) + (d14 * d36) + (d18 * d37);
        out[13] = (d7 * d34) + (d11 * d35) + (d15 * d36) + (d19 * d37);
        out[14] = (d8 * d34) + (d12 * d35) + (d16 * d36) + (d20 * d37);
        out[15] = (d34 * d9) + (d35 * d13) + (d36 * d17) + (d37 * d21);
    }

    public static final void multiplyVectorByMatrix(double[] v6, double[] m6, double[] result) {
        kotlin.jvm.internal.m.f(v6, "v");
        kotlin.jvm.internal.m.f(m6, "m");
        kotlin.jvm.internal.m.f(result, "result");
        double d6 = v6[0];
        double d7 = v6[1];
        double d8 = v6[2];
        double d9 = v6[3];
        result[0] = (m6[0] * d6) + (m6[4] * d7) + (m6[8] * d8) + (m6[12] * d9);
        result[1] = (m6[1] * d6) + (m6[5] * d7) + (m6[9] * d8) + (m6[13] * d9);
        result[2] = (m6[2] * d6) + (m6[6] * d7) + (m6[10] * d8) + (m6[14] * d9);
        result[3] = (d6 * m6[3]) + (d7 * m6[7]) + (d8 * m6[11]) + (d9 * m6[15]);
    }

    public static final void resetIdentityMatrix(double[] matrix) {
        kotlin.jvm.internal.m.f(matrix, "matrix");
        matrix[14] = 0.0d;
        matrix[13] = 0.0d;
        matrix[12] = 0.0d;
        matrix[11] = 0.0d;
        matrix[9] = 0.0d;
        matrix[8] = 0.0d;
        matrix[7] = 0.0d;
        matrix[6] = 0.0d;
        matrix[4] = 0.0d;
        matrix[3] = 0.0d;
        matrix[2] = 0.0d;
        matrix[1] = 0.0d;
        matrix[15] = 1.0d;
        matrix[10] = 1.0d;
        matrix[5] = 1.0d;
        matrix[0] = 1.0d;
    }

    public static final double roundTo3Places(double d6) {
        return Math.round(d6 * 1000.0d) * 0.001d;
    }

    public static final double[] transpose(double[] m6) {
        kotlin.jvm.internal.m.f(m6, "m");
        return new double[]{m6[0], m6[4], m6[8], m6[12], m6[1], m6[5], m6[9], m6[13], m6[2], m6[6], m6[10], m6[14], m6[3], m6[7], m6[11], m6[15]};
    }

    public static final double[] v3Combine(double[] a6, double[] b6, double d6, double d7) {
        kotlin.jvm.internal.m.f(a6, "a");
        kotlin.jvm.internal.m.f(b6, "b");
        return new double[]{(a6[0] * d6) + (b6[0] * d7), (a6[1] * d6) + (b6[1] * d7), (d6 * a6[2]) + (d7 * b6[2])};
    }

    public static final double[] v3Cross(double[] a6, double[] b6) {
        kotlin.jvm.internal.m.f(a6, "a");
        kotlin.jvm.internal.m.f(b6, "b");
        double d6 = a6[1];
        double d7 = b6[2];
        double d8 = a6[2];
        double d9 = b6[1];
        double d10 = b6[0];
        double d11 = a6[0];
        return new double[]{(d6 * d7) - (d8 * d9), (d8 * d10) - (d7 * d11), (d11 * d9) - (d6 * d10)};
    }

    public static final double v3Dot(double[] a6, double[] b6) {
        kotlin.jvm.internal.m.f(a6, "a");
        kotlin.jvm.internal.m.f(b6, "b");
        return (a6[0] * b6[0]) + (a6[1] * b6[1]) + (a6[2] * b6[2]);
    }

    public static final double v3Length(double[] a6) {
        kotlin.jvm.internal.m.f(a6, "a");
        double d6 = a6[0];
        double d7 = a6[1];
        double d8 = (d6 * d6) + (d7 * d7);
        double d9 = a6[2];
        return Math.sqrt(d8 + (d9 * d9));
    }

    public static final double[] v3Normalize(double[] vector, double d6) {
        kotlin.jvm.internal.m.f(vector, "vector");
        double d7 = 1;
        if (INSTANCE.isZero(d6)) {
            d6 = v3Length(vector);
        }
        double d8 = d7 / d6;
        return new double[]{vector[0] * d8, vector[1] * d8, vector[2] * d8};
    }

    public final void applyScaleZ(double[] m6, double d6) {
        kotlin.jvm.internal.m.f(m6, "m");
        m6[10] = d6;
    }
}
