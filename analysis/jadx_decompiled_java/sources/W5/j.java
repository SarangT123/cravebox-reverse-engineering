package W5;

import java.io.InputStream;
import java.nio.channels.ReadableByteChannel;
import java.nio.charset.Charset;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public interface j extends E, ReadableByteChannel {
    String J(Charset charset);

    long K(C c6);

    int N(v vVar);

    k P();

    String U();

    byte[] a0(long j6);

    C0432h c();

    String c0();

    void k0(C0432h c0432h, long j6);

    k m(long j6);

    byte[] o();

    void o0(long j6);

    boolean p();

    byte readByte();

    void readFully(byte[] bArr);

    int readInt();

    long readLong();

    short readShort();

    void skip(long j6);

    long t0();

    InputStream u0();

    long w();

    String z(long j6);
}
