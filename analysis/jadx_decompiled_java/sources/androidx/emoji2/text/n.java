package androidx.emoji2.text;

import android.graphics.Typeface;
import android.util.SparseArray;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import java.nio.ByteBuffer;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class n {

    /* renamed from: a, reason: collision with root package name */
    private final D.b f8727a;

    /* renamed from: b, reason: collision with root package name */
    private final char[] f8728b;

    /* renamed from: c, reason: collision with root package name */
    private final a f8729c = new a(IntBufferBatchMountItem.INSTRUCTION_UPDATE_OVERFLOW_INSET);

    /* renamed from: d, reason: collision with root package name */
    private final Typeface f8730d;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static class a {

        /* renamed from: a, reason: collision with root package name */
        private final SparseArray f8731a;

        /* renamed from: b, reason: collision with root package name */
        private p f8732b;

        private a() {
            this(1);
        }

        a a(int i6) {
            SparseArray sparseArray = this.f8731a;
            if (sparseArray == null) {
                return null;
            }
            return (a) sparseArray.get(i6);
        }

        final p b() {
            return this.f8732b;
        }

        void c(p pVar, int i6, int i7) {
            a aVarA = a(pVar.b(i6));
            if (aVarA == null) {
                aVarA = new a();
                this.f8731a.put(pVar.b(i6), aVarA);
            }
            if (i7 > i6) {
                aVarA.c(pVar, i6 + 1, i7);
            } else {
                aVarA.f8732b = pVar;
            }
        }

        a(int i6) {
            this.f8731a = new SparseArray(i6);
        }
    }

    private n(Typeface typeface, D.b bVar) {
        this.f8730d = typeface;
        this.f8727a = bVar;
        this.f8728b = new char[bVar.k() * 2];
        a(bVar);
    }

    private void a(D.b bVar) {
        int iK = bVar.k();
        for (int i6 = 0; i6 < iK; i6++) {
            p pVar = new p(this, i6);
            Character.toChars(pVar.f(), this.f8728b, i6 * 2);
            h(pVar);
        }
    }

    public static n b(Typeface typeface, ByteBuffer byteBuffer) {
        try {
            androidx.core.os.l.a("EmojiCompat.MetadataRepo.create");
            return new n(typeface, m.b(byteBuffer));
        } finally {
            androidx.core.os.l.b();
        }
    }

    public char[] c() {
        return this.f8728b;
    }

    public D.b d() {
        return this.f8727a;
    }

    int e() {
        return this.f8727a.l();
    }

    a f() {
        return this.f8729c;
    }

    Typeface g() {
        return this.f8730d;
    }

    void h(p pVar) {
        r.f.g(pVar, "emoji metadata cannot be null");
        r.f.a(pVar.c() > 0, "invalid metadata codepoint length");
        this.f8729c.c(pVar, 0, pVar.c() - 1);
    }
}
