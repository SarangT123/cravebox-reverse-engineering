package m5;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: m5.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1709b {
    public static int a(int i6) {
        if (2 <= i6 && i6 < 37) {
            return i6;
        }
        throw new IllegalArgumentException("radix " + i6 + " was not in valid range " + new j5.c(2, 36));
    }

    public static final int b(char c6, int i6) {
        return Character.digit((int) c6, i6);
    }

    public static final boolean c(char c6) {
        return Character.isWhitespace(c6) || Character.isSpaceChar(c6);
    }
}
