package W2;

import Z2.F;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.zip.GZIPOutputStream;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: W2.h, reason: case insensitive filesystem */
/* loaded from: classes.dex */
class C0407h implements P {

    /* renamed from: a, reason: collision with root package name */
    private final byte[] f5169a;

    /* renamed from: b, reason: collision with root package name */
    private final String f5170b;

    /* renamed from: c, reason: collision with root package name */
    private final String f5171c;

    C0407h(String str, String str2, byte[] bArr) {
        this.f5170b = str;
        this.f5171c = str2;
        this.f5169a = bArr;
    }

    private byte[] d() throws IOException {
        if (e()) {
            return null;
        }
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
                try {
                    gZIPOutputStream.write(this.f5169a);
                    gZIPOutputStream.finish();
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    gZIPOutputStream.close();
                    byteArrayOutputStream.close();
                    return byteArray;
                } finally {
                }
            } finally {
            }
        } catch (IOException unused) {
            return null;
        }
    }

    private boolean e() {
        byte[] bArr = this.f5169a;
        return bArr == null || bArr.length == 0;
    }

    @Override // W2.P
    public String a() {
        return this.f5171c;
    }

    @Override // W2.P
    public InputStream b() {
        if (e()) {
            return null;
        }
        return new ByteArrayInputStream(this.f5169a);
    }

    @Override // W2.P
    public F.d.b c() throws IOException {
        byte[] bArrD = d();
        if (bArrD == null) {
            return null;
        }
        return F.d.b.a().b(bArrD).c(this.f5170b).a();
    }
}
