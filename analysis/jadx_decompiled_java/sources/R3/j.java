package R3;

import java.math.BigInteger;
import java.util.Objects;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class j extends g {

    /* renamed from: m, reason: collision with root package name */
    private final Object f4258m;

    public j(Boolean bool) {
        Objects.requireNonNull(bool);
        this.f4258m = bool;
    }

    private static boolean t(j jVar) {
        Object obj = jVar.f4258m;
        if (!(obj instanceof Number)) {
            return false;
        }
        Number number = (Number) obj;
        return (number instanceof BigInteger) || (number instanceof Long) || (number instanceof Integer) || (number instanceof Short) || (number instanceof Byte);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || j.class != obj.getClass()) {
            return false;
        }
        j jVar = (j) obj;
        if (this.f4258m == null) {
            return jVar.f4258m == null;
        }
        if (t(this) && t(jVar)) {
            return o().longValue() == jVar.o().longValue();
        }
        Object obj2 = this.f4258m;
        if (!(obj2 instanceof Number) || !(jVar.f4258m instanceof Number)) {
            return obj2.equals(jVar.f4258m);
        }
        double dDoubleValue = o().doubleValue();
        double dDoubleValue2 = jVar.o().doubleValue();
        return dDoubleValue == dDoubleValue2 || (Double.isNaN(dDoubleValue) && Double.isNaN(dDoubleValue2));
    }

    public int hashCode() {
        long jDoubleToLongBits;
        if (this.f4258m == null) {
            return 31;
        }
        if (t(this)) {
            jDoubleToLongBits = o().longValue();
        } else {
            Object obj = this.f4258m;
            if (!(obj instanceof Number)) {
                return obj.hashCode();
            }
            jDoubleToLongBits = Double.doubleToLongBits(o().doubleValue());
        }
        return (int) ((jDoubleToLongBits >>> 32) ^ jDoubleToLongBits);
    }

    public boolean n() {
        return r() ? ((Boolean) this.f4258m).booleanValue() : Boolean.parseBoolean(q());
    }

    public Number o() {
        Object obj = this.f4258m;
        if (obj instanceof Number) {
            return (Number) obj;
        }
        if (obj instanceof String) {
            return new T3.g((String) obj);
        }
        throw new UnsupportedOperationException("Primitive is neither a number nor a string");
    }

    public String q() {
        Object obj = this.f4258m;
        if (obj instanceof String) {
            return (String) obj;
        }
        if (v()) {
            return o().toString();
        }
        if (r()) {
            return ((Boolean) this.f4258m).toString();
        }
        throw new AssertionError("Unexpected value type: " + this.f4258m.getClass());
    }

    public boolean r() {
        return this.f4258m instanceof Boolean;
    }

    public boolean v() {
        return this.f4258m instanceof Number;
    }

    public boolean w() {
        return this.f4258m instanceof String;
    }

    public j(Number number) {
        Objects.requireNonNull(number);
        this.f4258m = number;
    }

    public j(String str) {
        Objects.requireNonNull(str);
        this.f4258m = str;
    }
}
