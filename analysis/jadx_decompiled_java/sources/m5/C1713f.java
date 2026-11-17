package m5;

import h5.InterfaceC1569a;
import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: m5.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
final class C1713f implements Iterator, InterfaceC1569a {

    /* renamed from: r, reason: collision with root package name */
    private static final a f16522r = new a(null);

    /* renamed from: m, reason: collision with root package name */
    private final CharSequence f16523m;

    /* renamed from: n, reason: collision with root package name */
    private int f16524n;

    /* renamed from: o, reason: collision with root package name */
    private int f16525o;

    /* renamed from: p, reason: collision with root package name */
    private int f16526p;

    /* renamed from: q, reason: collision with root package name */
    private int f16527q;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: m5.f$a */
    private static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public C1713f(CharSequence string) {
        kotlin.jvm.internal.m.f(string, "string");
        this.f16523m = string;
    }

    @Override // java.util.Iterator
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public String next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        this.f16524n = 0;
        int i6 = this.f16526p;
        int i7 = this.f16525o;
        this.f16525o = this.f16527q + i6;
        return this.f16523m.subSequence(i7, i6).toString();
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        int i6;
        int i7;
        int i8 = this.f16524n;
        if (i8 != 0) {
            return i8 == 1;
        }
        if (this.f16527q < 0) {
            this.f16524n = 2;
            return false;
        }
        int length = this.f16523m.length();
        int length2 = this.f16523m.length();
        for (int i9 = this.f16525o; i9 < length2; i9++) {
            char cCharAt = this.f16523m.charAt(i9);
            if (cCharAt == '\n' || cCharAt == '\r') {
                i6 = (cCharAt == '\r' && (i7 = i9 + 1) < this.f16523m.length() && this.f16523m.charAt(i7) == '\n') ? 2 : 1;
                length = i9;
                this.f16524n = 1;
                this.f16527q = i6;
                this.f16526p = length;
                return true;
            }
        }
        i6 = -1;
        this.f16524n = 1;
        this.f16527q = i6;
        this.f16526p = length;
        return true;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
