package q0;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: q0.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1815a {
    public static long a(InputStream inputStream, OutputStream outputStream) throws IOException {
        AbstractC1825k.g(inputStream);
        AbstractC1825k.g(outputStream);
        byte[] bArr = new byte[4096];
        long j6 = 0;
        while (true) {
            int i6 = inputStream.read(bArr);
            if (i6 == -1) {
                return j6;
            }
            outputStream.write(bArr, 0, i6);
            j6 += i6;
        }
    }

    public static int b(InputStream inputStream, byte[] bArr, int i6, int i7) throws IOException {
        AbstractC1825k.g(inputStream);
        AbstractC1825k.g(bArr);
        if (i7 < 0) {
            throw new IndexOutOfBoundsException("len is negative");
        }
        int i8 = 0;
        while (i8 < i7) {
            int i9 = inputStream.read(bArr, i6 + i8, i7 - i8);
            if (i9 == -1) {
                break;
            }
            i8 += i9;
        }
        return i8;
    }
}
