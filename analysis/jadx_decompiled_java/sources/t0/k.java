package t0;

import java.io.InputStream;
import java.io.OutputStream;
import q0.AbstractC1825k;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class k {

    /* renamed from: a, reason: collision with root package name */
    private final int f17333a;

    /* renamed from: b, reason: collision with root package name */
    private final InterfaceC1925a f17334b;

    public k(InterfaceC1925a interfaceC1925a) {
        this(interfaceC1925a, 16384);
    }

    public long a(InputStream inputStream, OutputStream outputStream) {
        byte[] bArr = (byte[]) this.f17334b.get(this.f17333a);
        long j6 = 0;
        while (true) {
            try {
                int i6 = inputStream.read(bArr, 0, this.f17333a);
                if (i6 == -1) {
                    return j6;
                }
                outputStream.write(bArr, 0, i6);
                j6 += i6;
            } finally {
                this.f17334b.release(bArr);
            }
        }
    }

    public k(InterfaceC1925a interfaceC1925a, int i6) {
        AbstractC1825k.b(Boolean.valueOf(i6 > 0));
        this.f17333a = i6;
        this.f17334b = interfaceC1925a;
    }
}
