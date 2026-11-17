package T3;

import java.math.BigDecimal;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class g extends Number {

    /* renamed from: m, reason: collision with root package name */
    private final String f4539m;

    public g(String str) {
        this.f4539m = str;
    }

    @Override // java.lang.Number
    public double doubleValue() {
        return Double.parseDouble(this.f4539m);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        String str = this.f4539m;
        String str2 = ((g) obj).f4539m;
        return str == str2 || str.equals(str2);
    }

    @Override // java.lang.Number
    public float floatValue() {
        return Float.parseFloat(this.f4539m);
    }

    public int hashCode() {
        return this.f4539m.hashCode();
    }

    @Override // java.lang.Number
    public int intValue() {
        try {
            try {
                return Integer.parseInt(this.f4539m);
            } catch (NumberFormatException unused) {
                return (int) Long.parseLong(this.f4539m);
            }
        } catch (NumberFormatException unused2) {
            return new BigDecimal(this.f4539m).intValue();
        }
    }

    @Override // java.lang.Number
    public long longValue() {
        try {
            return Long.parseLong(this.f4539m);
        } catch (NumberFormatException unused) {
            return new BigDecimal(this.f4539m).longValue();
        }
    }

    public String toString() {
        return this.f4539m;
    }
}
