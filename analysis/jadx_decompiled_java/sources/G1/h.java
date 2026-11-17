package G1;

import java.util.Arrays;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    private final E1.c f1355a;

    /* renamed from: b, reason: collision with root package name */
    private final byte[] f1356b;

    public h(E1.c cVar, byte[] bArr) {
        if (cVar == null) {
            throw new NullPointerException("encoding is null");
        }
        if (bArr == null) {
            throw new NullPointerException("bytes is null");
        }
        this.f1355a = cVar;
        this.f1356b = bArr;
    }

    public byte[] a() {
        return this.f1356b;
    }

    public E1.c b() {
        return this.f1355a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        if (this.f1355a.equals(hVar.f1355a)) {
            return Arrays.equals(this.f1356b, hVar.f1356b);
        }
        return false;
    }

    public int hashCode() {
        return ((this.f1355a.hashCode() ^ 1000003) * 1000003) ^ Arrays.hashCode(this.f1356b);
    }

    public String toString() {
        return "EncodedPayload{encoding=" + this.f1355a + ", bytes=[...]}";
    }
}
