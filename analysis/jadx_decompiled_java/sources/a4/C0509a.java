package a4;

import java.io.Serializable;
import java.math.BigInteger;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: a4.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C0509a implements Serializable {

    /* renamed from: m, reason: collision with root package name */
    private final String f6558m;

    public C0509a(String str) {
        if (str == null) {
            throw new IllegalArgumentException("The Base64 value must not be null");
        }
        this.f6558m = str;
    }

    public byte[] a() {
        return AbstractC0510b.c(this.f6558m);
    }

    public BigInteger b() {
        return new BigInteger(1, a());
    }

    public String c() {
        return new String(a(), AbstractC0514f.f6560a);
    }

    public boolean equals(Object obj) {
        return (obj instanceof C0509a) && toString().equals(obj.toString());
    }

    public int hashCode() {
        return this.f6558m.hashCode();
    }

    public String toString() {
        return this.f6558m;
    }
}
