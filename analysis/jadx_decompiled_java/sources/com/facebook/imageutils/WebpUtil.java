package com.facebook.imageutils;

import S4.j;
import S4.t;
import T4.AbstractC0384i;
import T4.D;
import java.io.IOException;
import java.io.InputStream;
import java.util.Collection;
import java.util.Iterator;
import kotlin.jvm.internal.m;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class WebpUtil {
    public static final WebpUtil INSTANCE = new WebpUtil();

    private WebpUtil() {
    }

    private final boolean a(byte[] bArr, String str) {
        if (bArr.length != str.length()) {
            return false;
        }
        Iterable iterableS = AbstractC0384i.s(bArr);
        if ((iterableS instanceof Collection) && ((Collection) iterableS).isEmpty()) {
            return true;
        }
        Iterator it = iterableS.iterator();
        while (it.hasNext()) {
            int iNextInt = ((D) it).nextInt();
            if (((byte) str.charAt(iNextInt)) != bArr[iNextInt]) {
                return false;
            }
        }
        return true;
    }

    private final String b(byte[] bArr) {
        StringBuilder sb = new StringBuilder();
        for (byte b6 : bArr) {
            sb.append((char) (t.e(b6) & 65535));
        }
        String string = sb.toString();
        m.e(string, "toString(...)");
        return string;
    }

    private final int c(InputStream inputStream) {
        int iD = d(inputStream);
        int iD2 = d(inputStream);
        return (d(inputStream) << 24) | (d(inputStream) << 16) | (iD2 << 8) | iD;
    }

    private final int d(InputStream inputStream) {
        return inputStream.read() & 255;
    }

    private final j e(InputStream inputStream) throws IOException {
        inputStream.skip(7L);
        int iD = d(inputStream);
        int iD2 = d(inputStream);
        int iD3 = d(inputStream);
        if (iD == 157 && iD2 == 1 && iD3 == 42) {
            return new j(Integer.valueOf(get2BytesAsInt(inputStream)), Integer.valueOf(get2BytesAsInt(inputStream)));
        }
        return null;
    }

    private final j f(InputStream inputStream) throws IOException {
        c(inputStream);
        if (d(inputStream) != 47) {
            return null;
        }
        int i6 = inputStream.read() & 255;
        int i7 = inputStream.read();
        return new j(Integer.valueOf((i6 | ((i7 & 63) << 8)) + 1), Integer.valueOf((((inputStream.read() & 15) << 10) | ((inputStream.read() & 255) << 2) | ((i7 & JfifUtil.MARKER_SOFn) >> 6)) + 1));
    }

    private final j g(InputStream inputStream) throws IOException {
        inputStream.skip(8L);
        return new j(Integer.valueOf(h(inputStream) + 1), Integer.valueOf(h(inputStream) + 1));
    }

    public static final int get2BytesAsInt(InputStream stream) {
        m.f(stream, "stream");
        WebpUtil webpUtil = INSTANCE;
        return (webpUtil.d(stream) << 8) | webpUtil.d(stream);
    }

    public static final j getSize(InputStream stream) {
        WebpUtil webpUtil;
        j jVarE;
        m.f(stream, "stream");
        byte[] bArr = new byte[4];
        try {
            try {
                stream.read(bArr);
                webpUtil = INSTANCE;
            } catch (IOException e6) {
                e6.printStackTrace();
            }
            if (webpUtil.a(bArr, "RIFF")) {
                webpUtil.c(stream);
                stream.read(bArr);
                if (webpUtil.a(bArr, "WEBP")) {
                    stream.read(bArr);
                    String strB = webpUtil.b(bArr);
                    int iHashCode = strB.hashCode();
                    if (iHashCode == 2640674) {
                        if (strB.equals("VP8 ")) {
                            jVarE = webpUtil.e(stream);
                            stream.close();
                            return jVarE;
                        }
                        stream.close();
                        return null;
                    }
                    if (iHashCode == 2640718) {
                        if (!strB.equals("VP8L")) {
                            stream.close();
                            return null;
                        }
                        jVarE = webpUtil.f(stream);
                        stream.close();
                        return jVarE;
                    }
                    if (iHashCode != 2640730 || !strB.equals("VP8X")) {
                        try {
                            stream.close();
                        } catch (IOException e7) {
                            e7.printStackTrace();
                        }
                        return null;
                    }
                    jVarE = webpUtil.g(stream);
                    try {
                        stream.close();
                        return jVarE;
                    } catch (IOException e8) {
                        e8.printStackTrace();
                        return jVarE;
                    }
                }
            }
            try {
                return null;
            } catch (IOException e9) {
                return null;
            }
        } finally {
            try {
                stream.close();
            } catch (IOException e92) {
                e92.printStackTrace();
            }
        }
    }

    private final int h(InputStream inputStream) {
        return (d(inputStream) << 16) | (d(inputStream) << 8) | d(inputStream);
    }
}
