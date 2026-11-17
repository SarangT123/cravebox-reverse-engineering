package C2;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
final class i extends g {

    /* renamed from: m, reason: collision with root package name */
    private final Object f247m;

    i(Object obj) {
        this.f247m = obj;
    }

    @Override // C2.g
    public Object b() {
        return this.f247m;
    }

    @Override // C2.g
    public boolean c() {
        return true;
    }

    public boolean equals(Object obj) {
        if (obj instanceof i) {
            return this.f247m.equals(((i) obj).f247m);
        }
        return false;
    }

    public int hashCode() {
        return this.f247m.hashCode() + 1502476572;
    }

    public String toString() {
        String strValueOf = String.valueOf(this.f247m);
        StringBuilder sb = new StringBuilder(strValueOf.length() + 13);
        sb.append("Optional.of(");
        sb.append(strValueOf);
        sb.append(")");
        return sb.toString();
    }
}
