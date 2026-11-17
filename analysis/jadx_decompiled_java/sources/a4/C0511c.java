package a4;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: a4.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C0511c extends C0509a {
    public C0511c(String str) {
        super(str);
    }

    public static C0511c d(String str) {
        return e(str.getBytes(AbstractC0514f.f6560a));
    }

    public static C0511c e(byte[] bArr) {
        return new C0511c(AbstractC0510b.g(bArr, true));
    }

    public static C0511c f(String str) {
        if (str == null) {
            return null;
        }
        return new C0511c(str);
    }

    @Override // a4.C0509a
    public boolean equals(Object obj) {
        return (obj instanceof C0511c) && toString().equals(obj.toString());
    }
}
