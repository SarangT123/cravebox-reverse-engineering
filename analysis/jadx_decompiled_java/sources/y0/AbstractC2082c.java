package y0;

import java.io.IOException;
import java.io.InputStream;
import q0.AbstractC1825k;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: y0.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC2082c {
    public static long a(InputStream inputStream, long j6) throws IOException {
        AbstractC1825k.g(inputStream);
        AbstractC1825k.b(Boolean.valueOf(j6 >= 0));
        long j7 = j6;
        while (j7 > 0) {
            long jSkip = inputStream.skip(j7);
            if (jSkip <= 0) {
                if (inputStream.read() == -1) {
                    return j6 - j7;
                }
                jSkip = 1;
            }
            j7 -= jSkip;
        }
        return j6;
    }
}
