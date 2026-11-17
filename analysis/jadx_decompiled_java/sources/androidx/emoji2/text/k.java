package androidx.emoji2.text;

import android.content.Context;
import android.content.pm.PackageManager;
import android.database.ContentObserver;
import android.graphics.Typeface;
import android.os.Handler;
import androidx.emoji2.text.f;
import java.nio.ByteBuffer;
import java.util.concurrent.Executor;
import java.util.concurrent.ThreadPoolExecutor;
import q.g;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class k extends f.c {

    /* renamed from: k, reason: collision with root package name */
    private static final a f8712k = new a();

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static class a {
        public Typeface a(Context context, g.b bVar) {
            return q.g.a(context, null, new g.b[]{bVar});
        }

        public g.a b(Context context, q.e eVar) {
            return q.g.b(context, null, eVar);
        }

        public void c(Context context, ContentObserver contentObserver) {
            context.getContentResolver().unregisterContentObserver(contentObserver);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static class b implements f.h {

        /* renamed from: a, reason: collision with root package name */
        private final Context f8713a;

        /* renamed from: b, reason: collision with root package name */
        private final q.e f8714b;

        /* renamed from: c, reason: collision with root package name */
        private final a f8715c;

        /* renamed from: d, reason: collision with root package name */
        private final Object f8716d = new Object();

        /* renamed from: e, reason: collision with root package name */
        private Handler f8717e;

        /* renamed from: f, reason: collision with root package name */
        private Executor f8718f;

        /* renamed from: g, reason: collision with root package name */
        private ThreadPoolExecutor f8719g;

        /* renamed from: h, reason: collision with root package name */
        f.i f8720h;

        /* renamed from: i, reason: collision with root package name */
        private ContentObserver f8721i;

        /* renamed from: j, reason: collision with root package name */
        private Runnable f8722j;

        b(Context context, q.e eVar, a aVar) {
            r.f.g(context, "Context cannot be null");
            r.f.g(eVar, "FontRequest cannot be null");
            this.f8713a = context.getApplicationContext();
            this.f8714b = eVar;
            this.f8715c = aVar;
        }

        private void b() {
            synchronized (this.f8716d) {
                try {
                    this.f8720h = null;
                    ContentObserver contentObserver = this.f8721i;
                    if (contentObserver != null) {
                        this.f8715c.c(this.f8713a, contentObserver);
                        this.f8721i = null;
                    }
                    Handler handler = this.f8717e;
                    if (handler != null) {
                        handler.removeCallbacks(this.f8722j);
                    }
                    this.f8717e = null;
                    ThreadPoolExecutor threadPoolExecutor = this.f8719g;
                    if (threadPoolExecutor != null) {
                        threadPoolExecutor.shutdown();
                    }
                    this.f8718f = null;
                    this.f8719g = null;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        private g.b e() {
            try {
                g.a aVarB = this.f8715c.b(this.f8713a, this.f8714b);
                if (aVarB.c() == 0) {
                    g.b[] bVarArrB = aVarB.b();
                    if (bVarArrB == null || bVarArrB.length == 0) {
                        throw new RuntimeException("fetchFonts failed (empty result)");
                    }
                    return bVarArrB[0];
                }
                throw new RuntimeException("fetchFonts failed (" + aVarB.c() + ")");
            } catch (PackageManager.NameNotFoundException e6) {
                throw new RuntimeException("provider not found", e6);
            }
        }

        @Override // androidx.emoji2.text.f.h
        public void a(f.i iVar) {
            r.f.g(iVar, "LoaderCallback cannot be null");
            synchronized (this.f8716d) {
                this.f8720h = iVar;
            }
            d();
        }

        void c() {
            synchronized (this.f8716d) {
                try {
                    if (this.f8720h == null) {
                        return;
                    }
                    try {
                        g.b bVarE = e();
                        int iB = bVarE.b();
                        if (iB == 2) {
                            synchronized (this.f8716d) {
                            }
                        }
                        if (iB != 0) {
                            throw new RuntimeException("fetchFonts result is not OK. (" + iB + ")");
                        }
                        try {
                            androidx.core.os.l.a("EmojiCompat.FontRequestEmojiCompatConfig.buildTypeface");
                            Typeface typefaceA = this.f8715c.a(this.f8713a, bVarE);
                            ByteBuffer byteBufferF = androidx.core.graphics.k.f(this.f8713a, null, bVarE.d());
                            if (byteBufferF == null || typefaceA == null) {
                                throw new RuntimeException("Unable to open file.");
                            }
                            n nVarB = n.b(typefaceA, byteBufferF);
                            androidx.core.os.l.b();
                            synchronized (this.f8716d) {
                                try {
                                    f.i iVar = this.f8720h;
                                    if (iVar != null) {
                                        iVar.b(nVarB);
                                    }
                                } finally {
                                }
                            }
                            b();
                        } catch (Throwable th) {
                            androidx.core.os.l.b();
                            throw th;
                        }
                    } catch (Throwable th2) {
                        synchronized (this.f8716d) {
                            try {
                                f.i iVar2 = this.f8720h;
                                if (iVar2 != null) {
                                    iVar2.a(th2);
                                }
                                b();
                            } finally {
                            }
                        }
                    }
                } finally {
                }
            }
        }

        void d() {
            synchronized (this.f8716d) {
                try {
                    if (this.f8720h == null) {
                        return;
                    }
                    if (this.f8718f == null) {
                        ThreadPoolExecutor threadPoolExecutorB = c.b("emojiCompat");
                        this.f8719g = threadPoolExecutorB;
                        this.f8718f = threadPoolExecutorB;
                    }
                    this.f8718f.execute(new Runnable() { // from class: androidx.emoji2.text.l
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f8723m.c();
                        }
                    });
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public void f(Executor executor) {
            synchronized (this.f8716d) {
                this.f8718f = executor;
            }
        }
    }

    public k(Context context, q.e eVar) {
        super(new b(context, eVar, f8712k));
    }

    public k c(Executor executor) {
        ((b) a()).f(executor);
        return this;
    }
}
