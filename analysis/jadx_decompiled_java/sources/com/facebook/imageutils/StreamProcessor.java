package com.facebook.imageutils;

import java.io.IOException;
import java.io.InputStream;
import kotlin.jvm.internal.m;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class StreamProcessor {
    public static final StreamProcessor INSTANCE = new StreamProcessor();

    private StreamProcessor() {
    }

    public static final int readPackedInt(InputStream stream, int i6, boolean z6) throws IOException {
        int i7;
        m.f(stream, "stream");
        int i8 = 0;
        for (int i9 = 0; i9 < i6; i9++) {
            int i10 = stream.read();
            if (i10 == -1) {
                throw new IOException("no more bytes");
            }
            if (z6) {
                i7 = (i10 & 255) << (i9 * 8);
            } else {
                i8 <<= 8;
                i7 = i10 & 255;
            }
            i8 |= i7;
        }
        return i8;
    }
}
