package O1;

import O1.AbstractC0355e;
import com.facebook.react.uimanager.events.PointerEventHelper;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: O1.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
final class C0351a extends AbstractC0355e {

    /* renamed from: b, reason: collision with root package name */
    private final long f3523b;

    /* renamed from: c, reason: collision with root package name */
    private final int f3524c;

    /* renamed from: d, reason: collision with root package name */
    private final int f3525d;

    /* renamed from: e, reason: collision with root package name */
    private final long f3526e;

    /* renamed from: f, reason: collision with root package name */
    private final int f3527f;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: O1.a$b */
    static final class b extends AbstractC0355e.a {

        /* renamed from: a, reason: collision with root package name */
        private Long f3528a;

        /* renamed from: b, reason: collision with root package name */
        private Integer f3529b;

        /* renamed from: c, reason: collision with root package name */
        private Integer f3530c;

        /* renamed from: d, reason: collision with root package name */
        private Long f3531d;

        /* renamed from: e, reason: collision with root package name */
        private Integer f3532e;

        b() {
        }

        @Override // O1.AbstractC0355e.a
        AbstractC0355e a() {
            Long l6 = this.f3528a;
            String str = PointerEventHelper.POINTER_TYPE_UNKNOWN;
            if (l6 == null) {
                str = PointerEventHelper.POINTER_TYPE_UNKNOWN + " maxStorageSizeInBytes";
            }
            if (this.f3529b == null) {
                str = str + " loadBatchSize";
            }
            if (this.f3530c == null) {
                str = str + " criticalSectionEnterTimeoutMs";
            }
            if (this.f3531d == null) {
                str = str + " eventCleanUpAge";
            }
            if (this.f3532e == null) {
                str = str + " maxBlobByteSizePerRow";
            }
            if (str.isEmpty()) {
                return new C0351a(this.f3528a.longValue(), this.f3529b.intValue(), this.f3530c.intValue(), this.f3531d.longValue(), this.f3532e.intValue());
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // O1.AbstractC0355e.a
        AbstractC0355e.a b(int i6) {
            this.f3530c = Integer.valueOf(i6);
            return this;
        }

        @Override // O1.AbstractC0355e.a
        AbstractC0355e.a c(long j6) {
            this.f3531d = Long.valueOf(j6);
            return this;
        }

        @Override // O1.AbstractC0355e.a
        AbstractC0355e.a d(int i6) {
            this.f3529b = Integer.valueOf(i6);
            return this;
        }

        @Override // O1.AbstractC0355e.a
        AbstractC0355e.a e(int i6) {
            this.f3532e = Integer.valueOf(i6);
            return this;
        }

        @Override // O1.AbstractC0355e.a
        AbstractC0355e.a f(long j6) {
            this.f3528a = Long.valueOf(j6);
            return this;
        }
    }

    @Override // O1.AbstractC0355e
    int b() {
        return this.f3525d;
    }

    @Override // O1.AbstractC0355e
    long c() {
        return this.f3526e;
    }

    @Override // O1.AbstractC0355e
    int d() {
        return this.f3524c;
    }

    @Override // O1.AbstractC0355e
    int e() {
        return this.f3527f;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC0355e) {
            AbstractC0355e abstractC0355e = (AbstractC0355e) obj;
            if (this.f3523b == abstractC0355e.f() && this.f3524c == abstractC0355e.d() && this.f3525d == abstractC0355e.b() && this.f3526e == abstractC0355e.c() && this.f3527f == abstractC0355e.e()) {
                return true;
            }
        }
        return false;
    }

    @Override // O1.AbstractC0355e
    long f() {
        return this.f3523b;
    }

    public int hashCode() {
        long j6 = this.f3523b;
        int i6 = (((((((int) (j6 ^ (j6 >>> 32))) ^ 1000003) * 1000003) ^ this.f3524c) * 1000003) ^ this.f3525d) * 1000003;
        long j7 = this.f3526e;
        return ((i6 ^ ((int) ((j7 >>> 32) ^ j7))) * 1000003) ^ this.f3527f;
    }

    public String toString() {
        return "EventStoreConfig{maxStorageSizeInBytes=" + this.f3523b + ", loadBatchSize=" + this.f3524c + ", criticalSectionEnterTimeoutMs=" + this.f3525d + ", eventCleanUpAge=" + this.f3526e + ", maxBlobByteSizePerRow=" + this.f3527f + "}";
    }

    private C0351a(long j6, int i6, int i7, long j7, int i8) {
        this.f3523b = j6;
        this.f3524c = i6;
        this.f3525d = i7;
        this.f3526e = j7;
        this.f3527f = i8;
    }
}
