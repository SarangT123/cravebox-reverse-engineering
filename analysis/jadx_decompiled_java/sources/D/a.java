package D;

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class a extends c {
    public a f(int i6, ByteBuffer byteBuffer) {
        g(i6, byteBuffer);
        return this;
    }

    public void g(int i6, ByteBuffer byteBuffer) {
        c(i6, byteBuffer);
    }

    public int h(int i6) {
        int iB = b(16);
        if (iB != 0) {
            return this.f287b.getInt(d(iB) + (i6 * 4));
        }
        return 0;
    }

    public int i() {
        int iB = b(16);
        if (iB != 0) {
            return e(iB);
        }
        return 0;
    }

    public boolean j() {
        int iB = b(6);
        return (iB == 0 || this.f287b.get(iB + this.f286a) == 0) ? false : true;
    }

    public short k() {
        int iB = b(14);
        if (iB != 0) {
            return this.f287b.getShort(iB + this.f286a);
        }
        return (short) 0;
    }

    public int l() {
        int iB = b(4);
        if (iB != 0) {
            return this.f287b.getInt(iB + this.f286a);
        }
        return 0;
    }

    public short m() {
        int iB = b(8);
        if (iB != 0) {
            return this.f287b.getShort(iB + this.f286a);
        }
        return (short) 0;
    }

    public short n() {
        int iB = b(12);
        if (iB != 0) {
            return this.f287b.getShort(iB + this.f286a);
        }
        return (short) 0;
    }
}
