package V;

import java.util.Objects;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class b {

    /* renamed from: a, reason: collision with root package name */
    private final c[] f4834a;

    /* renamed from: b, reason: collision with root package name */
    private final String f4835b;

    /* renamed from: c, reason: collision with root package name */
    private final byte[] f4836c;

    /* renamed from: d, reason: collision with root package name */
    private final int f4837d;

    public b(String str, c[] cVarArr) {
        this.f4835b = str;
        this.f4836c = null;
        this.f4834a = cVarArr;
        this.f4837d = 0;
    }

    private void a(int i6) {
        if (i6 == this.f4837d) {
            return;
        }
        throw new IllegalStateException("Wrong data accessor type detected. " + c(this.f4837d) + " expected, but got " + c(i6));
    }

    private String c(int i6) {
        return i6 != 0 ? i6 != 1 ? "Unknown" : "ArrayBuffer" : "String";
    }

    public String b() {
        a(0);
        return this.f4835b;
    }

    public b(byte[] bArr, c[] cVarArr) {
        Objects.requireNonNull(bArr);
        this.f4836c = bArr;
        this.f4835b = null;
        this.f4834a = cVarArr;
        this.f4837d = 1;
    }
}
