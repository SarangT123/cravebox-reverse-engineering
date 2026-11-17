package h1;

import android.graphics.Bitmap;
import com.facebook.imageutils.BitmapUtil;
import q0.AbstractC1825k;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: h1.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C1510g {

    /* renamed from: a, reason: collision with root package name */
    private int f15472a;

    /* renamed from: b, reason: collision with root package name */
    private long f15473b;

    /* renamed from: c, reason: collision with root package name */
    private final int f15474c;

    /* renamed from: d, reason: collision with root package name */
    private final int f15475d;

    /* renamed from: e, reason: collision with root package name */
    private final u0.g f15476e;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: h1.g$a */
    class a implements u0.g {
        a() {
        }

        @Override // u0.g
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void release(Bitmap bitmap) {
            try {
                C1510g.this.a(bitmap);
            } finally {
                bitmap.recycle();
            }
        }
    }

    public C1510g(int i6, int i7) {
        AbstractC1825k.b(Boolean.valueOf(i6 > 0));
        AbstractC1825k.b(Boolean.valueOf(i7 > 0));
        this.f15474c = i6;
        this.f15475d = i7;
        this.f15476e = new a();
    }

    public synchronized void a(Bitmap bitmap) {
        int sizeInBytes = BitmapUtil.getSizeInBytes(bitmap);
        AbstractC1825k.c(this.f15472a > 0, "No bitmaps registered.");
        long j6 = sizeInBytes;
        AbstractC1825k.d(j6 <= this.f15473b, "Bitmap size bigger than the total registered size: %d, %d", Integer.valueOf(sizeInBytes), Long.valueOf(this.f15473b));
        this.f15473b -= j6;
        this.f15472a--;
    }

    public synchronized int b() {
        return this.f15472a;
    }

    public synchronized int c() {
        return this.f15474c;
    }

    public synchronized int d() {
        return this.f15475d;
    }

    public u0.g e() {
        return this.f15476e;
    }

    public synchronized long f() {
        return this.f15473b;
    }

    public synchronized boolean g(Bitmap bitmap) {
        int sizeInBytes = BitmapUtil.getSizeInBytes(bitmap);
        int i6 = this.f15472a;
        if (i6 < this.f15474c) {
            long j6 = this.f15473b;
            long j7 = sizeInBytes;
            if (j6 + j7 <= this.f15475d) {
                this.f15472a = i6 + 1;
                this.f15473b = j6 + j7;
                return true;
            }
        }
        return false;
    }
}
