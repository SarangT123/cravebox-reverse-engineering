package t0;

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class b implements r.d {

    /* renamed from: a, reason: collision with root package name */
    public static final b f17320a = new b();

    /* renamed from: b, reason: collision with root package name */
    private static int f17321b = 16384;

    /* renamed from: c, reason: collision with root package name */
    private static final ThreadLocal f17322c = new a();

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class a extends ThreadLocal {
        a() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // java.lang.ThreadLocal
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ByteBuffer initialValue() {
            return ByteBuffer.allocate(b.f17321b);
        }
    }

    public static int c() {
        return f17321b;
    }

    @Override // r.d
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public ByteBuffer acquire() {
        return (ByteBuffer) f17322c.get();
    }

    @Override // r.d
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean release(ByteBuffer byteBuffer) {
        return true;
    }
}
