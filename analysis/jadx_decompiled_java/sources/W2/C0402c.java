package W2;

import java.io.File;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: W2.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
final class C0402c extends E {

    /* renamed from: a, reason: collision with root package name */
    private final Z2.F f5146a;

    /* renamed from: b, reason: collision with root package name */
    private final String f5147b;

    /* renamed from: c, reason: collision with root package name */
    private final File f5148c;

    C0402c(Z2.F f6, String str, File file) {
        if (f6 == null) {
            throw new NullPointerException("Null report");
        }
        this.f5146a = f6;
        if (str == null) {
            throw new NullPointerException("Null sessionId");
        }
        this.f5147b = str;
        if (file == null) {
            throw new NullPointerException("Null reportFile");
        }
        this.f5148c = file;
    }

    @Override // W2.E
    public Z2.F b() {
        return this.f5146a;
    }

    @Override // W2.E
    public File c() {
        return this.f5148c;
    }

    @Override // W2.E
    public String d() {
        return this.f5147b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof E) {
            E e6 = (E) obj;
            if (this.f5146a.equals(e6.b()) && this.f5147b.equals(e6.d()) && this.f5148c.equals(e6.c())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((this.f5146a.hashCode() ^ 1000003) * 1000003) ^ this.f5147b.hashCode()) * 1000003) ^ this.f5148c.hashCode();
    }

    public String toString() {
        return "CrashlyticsReportWithSessionId{report=" + this.f5146a + ", sessionId=" + this.f5147b + ", reportFile=" + this.f5148c + "}";
    }
}
