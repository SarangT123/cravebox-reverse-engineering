package com.facebook.react.modules.network;

import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.CharacterCodingException;
import java.nio.charset.Charset;
import java.nio.charset.CharsetDecoder;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.m;
import r0.AbstractC1855a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class ProgressiveStringDecoder {
    public static final Companion Companion = new Companion(null);
    private static final String EMPTY_STRING = "";
    private final CharsetDecoder decoder;
    private byte[] remainder;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public ProgressiveStringDecoder(Charset charset) {
        m.f(charset, "charset");
        CharsetDecoder charsetDecoderNewDecoder = charset.newDecoder();
        m.e(charsetDecoderNewDecoder, "newDecoder(...)");
        this.decoder = charsetDecoderNewDecoder;
    }

    public final String decodeNext(byte[] data, int i6) throws CharacterCodingException {
        m.f(data, "data");
        byte[] bArr = this.remainder;
        if (bArr != null) {
            byte[] bArr2 = new byte[bArr.length + i6];
            System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
            System.arraycopy(data, 0, bArr2, bArr.length, i6);
            i6 += bArr.length;
            data = bArr2;
        }
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(data, 0, i6);
        byte[] bArr3 = null;
        boolean z6 = false;
        int i7 = 0;
        CharBuffer charBufferDecode = null;
        while (!z6 && i7 < 4) {
            try {
                charBufferDecode = this.decoder.decode(byteBufferWrap);
                z6 = true;
            } catch (CharacterCodingException unused) {
                i7++;
                byteBufferWrap = ByteBuffer.wrap(data, 0, i6 - i7);
            }
        }
        if (z6 && i7 > 0) {
            bArr3 = new byte[i7];
            System.arraycopy(data, i6 - i7, bArr3, 0, i7);
        }
        this.remainder = bArr3;
        if (!z6) {
            AbstractC1855a.I("ReactNative", "failed to decode string from byte array");
            return "";
        }
        if (charBufferDecode == null) {
            return "";
        }
        char[] cArrArray = charBufferDecode.array();
        m.e(cArrArray, "array(...)");
        return new String(cArrArray, 0, charBufferDecode.length());
    }
}
