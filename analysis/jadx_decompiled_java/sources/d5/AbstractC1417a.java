package d5;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import kotlin.jvm.internal.m;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: d5.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1417a {
    public static final long a(InputStream inputStream, OutputStream out, int i6) throws IOException {
        m.f(inputStream, "<this>");
        m.f(out, "out");
        byte[] bArr = new byte[i6];
        int i7 = inputStream.read(bArr);
        long j6 = 0;
        while (i7 >= 0) {
            out.write(bArr, 0, i7);
            j6 += i7;
            i7 = inputStream.read(bArr);
        }
        return j6;
    }

    public static /* synthetic */ long b(InputStream inputStream, OutputStream outputStream, int i6, int i7, Object obj) {
        if ((i7 & 2) != 0) {
            i6 = 8192;
        }
        return a(inputStream, outputStream, i6);
    }

    public static final byte[] c(InputStream inputStream) {
        m.f(inputStream, "<this>");
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(Math.max(8192, inputStream.available()));
        b(inputStream, byteArrayOutputStream, 0, 2, null);
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        m.e(byteArray, "toByteArray(...)");
        return byteArray;
    }
}
