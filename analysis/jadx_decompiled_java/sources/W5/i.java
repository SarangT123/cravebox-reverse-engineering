package W5;

import java.io.OutputStream;
import java.nio.channels.WritableByteChannel;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public interface i extends C, WritableByteChannel {
    long C(E e6);

    i E(k kVar);

    i H(String str);

    i O(long j6);

    C0432h c();

    @Override // W5.C, java.io.Flushable
    void flush();

    i n();

    i q0(long j6);

    OutputStream r0();

    i u();

    i write(byte[] bArr);

    i write(byte[] bArr, int i6, int i7);

    i writeByte(int i6);

    i writeInt(int i6);

    i writeShort(int i6);
}
