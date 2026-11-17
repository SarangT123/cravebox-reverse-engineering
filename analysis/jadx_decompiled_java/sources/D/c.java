package D;

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class c {

    /* renamed from: a, reason: collision with root package name */
    protected int f286a;

    /* renamed from: b, reason: collision with root package name */
    protected ByteBuffer f287b;

    /* renamed from: c, reason: collision with root package name */
    private int f288c;

    /* renamed from: d, reason: collision with root package name */
    private int f289d;

    /* renamed from: e, reason: collision with root package name */
    d f290e = d.a();

    protected int a(int i6) {
        return i6 + this.f287b.getInt(i6);
    }

    protected int b(int i6) {
        if (i6 < this.f289d) {
            return this.f287b.getShort(this.f288c + i6);
        }
        return 0;
    }

    protected void c(int i6, ByteBuffer byteBuffer) {
        this.f287b = byteBuffer;
        if (byteBuffer == null) {
            this.f286a = 0;
            this.f288c = 0;
            this.f289d = 0;
        } else {
            this.f286a = i6;
            int i7 = i6 - byteBuffer.getInt(i6);
            this.f288c = i7;
            this.f289d = this.f287b.getShort(i7);
        }
    }

    protected int d(int i6) {
        int i7 = i6 + this.f286a;
        return i7 + this.f287b.getInt(i7) + 4;
    }

    protected int e(int i6) {
        int i7 = i6 + this.f286a;
        return this.f287b.getInt(i7 + this.f287b.getInt(i7));
    }
}
