package androidx.emoji2.text;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.Editable;
import android.view.KeyEvent;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import com.facebook.react.uimanager.ViewDefaults;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import m.C1680b;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class f {

    /* renamed from: o, reason: collision with root package name */
    private static final Object f8654o = new Object();

    /* renamed from: p, reason: collision with root package name */
    private static final Object f8655p = new Object();

    /* renamed from: q, reason: collision with root package name */
    private static volatile f f8656q;

    /* renamed from: b, reason: collision with root package name */
    private final Set f8658b;

    /* renamed from: e, reason: collision with root package name */
    private final b f8661e;

    /* renamed from: f, reason: collision with root package name */
    final h f8662f;

    /* renamed from: g, reason: collision with root package name */
    private final j f8663g;

    /* renamed from: h, reason: collision with root package name */
    final boolean f8664h;

    /* renamed from: i, reason: collision with root package name */
    final boolean f8665i;

    /* renamed from: j, reason: collision with root package name */
    final int[] f8666j;

    /* renamed from: k, reason: collision with root package name */
    private final boolean f8667k;

    /* renamed from: l, reason: collision with root package name */
    private final int f8668l;

    /* renamed from: m, reason: collision with root package name */
    private final int f8669m;

    /* renamed from: n, reason: collision with root package name */
    private final e f8670n;

    /* renamed from: a, reason: collision with root package name */
    private final ReadWriteLock f8657a = new ReentrantReadWriteLock();

    /* renamed from: c, reason: collision with root package name */
    private volatile int f8659c = 3;

    /* renamed from: d, reason: collision with root package name */
    private final Handler f8660d = new Handler(Looper.getMainLooper());

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    private static final class a extends b {

        /* renamed from: b, reason: collision with root package name */
        private volatile androidx.emoji2.text.i f8671b;

        /* renamed from: c, reason: collision with root package name */
        private volatile n f8672c;

        /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
        /* renamed from: androidx.emoji2.text.f$a$a, reason: collision with other inner class name */
        class C0174a extends i {
            C0174a() {
            }

            @Override // androidx.emoji2.text.f.i
            public void a(Throwable th) {
                a.this.f8674a.n(th);
            }

            @Override // androidx.emoji2.text.f.i
            public void b(n nVar) {
                a.this.d(nVar);
            }
        }

        a(f fVar) {
            super(fVar);
        }

        @Override // androidx.emoji2.text.f.b
        void a() {
            try {
                this.f8674a.f8662f.a(new C0174a());
            } catch (Throwable th) {
                this.f8674a.n(th);
            }
        }

        @Override // androidx.emoji2.text.f.b
        CharSequence b(CharSequence charSequence, int i6, int i7, int i8, boolean z6) {
            return this.f8671b.h(charSequence, i6, i7, i8, z6);
        }

        @Override // androidx.emoji2.text.f.b
        void c(EditorInfo editorInfo) {
            editorInfo.extras.putInt("android.support.text.emoji.emojiCompat_metadataVersion", this.f8672c.e());
            editorInfo.extras.putBoolean("android.support.text.emoji.emojiCompat_replaceAll", this.f8674a.f8664h);
        }

        void d(n nVar) {
            if (nVar == null) {
                this.f8674a.n(new IllegalArgumentException("metadataRepo cannot be null"));
                return;
            }
            this.f8672c = nVar;
            n nVar2 = this.f8672c;
            j jVar = this.f8674a.f8663g;
            e eVar = this.f8674a.f8670n;
            f fVar = this.f8674a;
            this.f8671b = new androidx.emoji2.text.i(nVar2, jVar, eVar, fVar.f8665i, fVar.f8666j, androidx.emoji2.text.h.a());
            this.f8674a.o();
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    private static class b {

        /* renamed from: a, reason: collision with root package name */
        final f f8674a;

        b(f fVar) {
            this.f8674a = fVar;
        }

        abstract void a();

        abstract CharSequence b(CharSequence charSequence, int i6, int i7, int i8, boolean z6);

        abstract void c(EditorInfo editorInfo);
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static abstract class c {

        /* renamed from: a, reason: collision with root package name */
        final h f8675a;

        /* renamed from: b, reason: collision with root package name */
        j f8676b;

        /* renamed from: c, reason: collision with root package name */
        boolean f8677c;

        /* renamed from: d, reason: collision with root package name */
        boolean f8678d;

        /* renamed from: e, reason: collision with root package name */
        int[] f8679e;

        /* renamed from: f, reason: collision with root package name */
        Set f8680f;

        /* renamed from: g, reason: collision with root package name */
        boolean f8681g;

        /* renamed from: h, reason: collision with root package name */
        int f8682h = -16711936;

        /* renamed from: i, reason: collision with root package name */
        int f8683i = 0;

        /* renamed from: j, reason: collision with root package name */
        e f8684j = new androidx.emoji2.text.e();

        protected c(h hVar) {
            r.f.g(hVar, "metadataLoader cannot be null.");
            this.f8675a = hVar;
        }

        protected final h a() {
            return this.f8675a;
        }

        public c b(int i6) {
            this.f8683i = i6;
            return this;
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static class d implements j {
        @Override // androidx.emoji2.text.f.j
        public androidx.emoji2.text.j a(p pVar) {
            return new q(pVar);
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public interface e {
        boolean a(CharSequence charSequence, int i6, int i7, int i8);
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    private static class g implements Runnable {

        /* renamed from: m, reason: collision with root package name */
        private final List f8685m;

        /* renamed from: n, reason: collision with root package name */
        private final Throwable f8686n;

        /* renamed from: o, reason: collision with root package name */
        private final int f8687o;

        g(AbstractC0175f abstractC0175f, int i6) {
            this(Arrays.asList((AbstractC0175f) r.f.g(abstractC0175f, "initCallback cannot be null")), i6, null);
        }

        @Override // java.lang.Runnable
        public void run() {
            int size = this.f8685m.size();
            int i6 = 0;
            if (this.f8687o != 1) {
                while (i6 < size) {
                    ((AbstractC0175f) this.f8685m.get(i6)).a(this.f8686n);
                    i6++;
                }
            } else {
                while (i6 < size) {
                    ((AbstractC0175f) this.f8685m.get(i6)).b();
                    i6++;
                }
            }
        }

        g(Collection collection, int i6) {
            this(collection, i6, null);
        }

        g(Collection collection, int i6, Throwable th) {
            r.f.g(collection, "initCallbacks cannot be null");
            this.f8685m = new ArrayList(collection);
            this.f8687o = i6;
            this.f8686n = th;
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public interface h {
        void a(i iVar);
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static abstract class i {
        public abstract void a(Throwable th);

        public abstract void b(n nVar);
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public interface j {
        androidx.emoji2.text.j a(p pVar);
    }

    private f(c cVar) {
        this.f8664h = cVar.f8677c;
        this.f8665i = cVar.f8678d;
        this.f8666j = cVar.f8679e;
        this.f8667k = cVar.f8681g;
        this.f8668l = cVar.f8682h;
        this.f8662f = cVar.f8675a;
        this.f8669m = cVar.f8683i;
        this.f8670n = cVar.f8684j;
        C1680b c1680b = new C1680b();
        this.f8658b = c1680b;
        j jVar = cVar.f8676b;
        this.f8663g = jVar == null ? new d() : jVar;
        Set set = cVar.f8680f;
        if (set != null && !set.isEmpty()) {
            c1680b.addAll(cVar.f8680f);
        }
        this.f8661e = new a(this);
        m();
    }

    public static f c() {
        f fVar;
        synchronized (f8654o) {
            fVar = f8656q;
            r.f.h(fVar != null, "EmojiCompat is not initialized.\n\nYou must initialize EmojiCompat prior to referencing the EmojiCompat instance.\n\nThe most likely cause of this error is disabling the EmojiCompatInitializer\neither explicitly in AndroidManifest.xml, or by including\nandroidx.emoji2:emoji2-bundled.\n\nAutomatic initialization is typically performed by EmojiCompatInitializer. If\nyou are not expecting to initialize EmojiCompat manually in your application,\nplease check to ensure it has not been removed from your APK's manifest. You can\ndo this in Android Studio using Build > Analyze APK.\n\nIn the APK Analyzer, ensure that the startup entry for\nEmojiCompatInitializer and InitializationProvider is present in\n AndroidManifest.xml. If it is missing or contains tools:node=\"remove\", and you\nintend to use automatic configuration, verify:\n\n  1. Your application does not include emoji2-bundled\n  2. All modules do not contain an exclusion manifest rule for\n     EmojiCompatInitializer or InitializationProvider. For more information\n     about manifest exclusions see the documentation for the androidx startup\n     library.\n\nIf you intend to use emoji2-bundled, please call EmojiCompat.init. You can\nlearn more in the documentation for BundledEmojiCompatConfig.\n\nIf you intended to perform manual configuration, it is recommended that you call\nEmojiCompat.init immediately on application startup.\n\nIf you still cannot resolve this issue, please open a bug with your specific\nconfiguration to help improve error message.");
        }
        return fVar;
    }

    public static boolean f(InputConnection inputConnection, Editable editable, int i6, int i7, boolean z6) {
        return androidx.emoji2.text.i.b(inputConnection, editable, i6, i7, z6);
    }

    public static boolean g(Editable editable, int i6, KeyEvent keyEvent) {
        return androidx.emoji2.text.i.c(editable, i6, keyEvent);
    }

    public static f h(c cVar) {
        f fVar;
        f fVar2 = f8656q;
        if (fVar2 != null) {
            return fVar2;
        }
        synchronized (f8654o) {
            try {
                fVar = f8656q;
                if (fVar == null) {
                    fVar = new f(cVar);
                    f8656q = fVar;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return fVar;
    }

    public static boolean i() {
        return f8656q != null;
    }

    private boolean k() {
        return e() == 1;
    }

    private void m() {
        this.f8657a.writeLock().lock();
        try {
            if (this.f8669m == 0) {
                this.f8659c = 0;
            }
            this.f8657a.writeLock().unlock();
            if (e() == 0) {
                this.f8661e.a();
            }
        } catch (Throwable th) {
            this.f8657a.writeLock().unlock();
            throw th;
        }
    }

    public int d() {
        return this.f8668l;
    }

    public int e() {
        this.f8657a.readLock().lock();
        try {
            return this.f8659c;
        } finally {
            this.f8657a.readLock().unlock();
        }
    }

    public boolean j() {
        return this.f8667k;
    }

    public void l() {
        r.f.h(this.f8669m == 1, "Set metadataLoadStrategy to LOAD_STRATEGY_MANUAL to execute manual loading");
        if (k()) {
            return;
        }
        this.f8657a.writeLock().lock();
        try {
            if (this.f8659c == 0) {
                return;
            }
            this.f8659c = 0;
            this.f8657a.writeLock().unlock();
            this.f8661e.a();
        } finally {
            this.f8657a.writeLock().unlock();
        }
    }

    void n(Throwable th) {
        ArrayList arrayList = new ArrayList();
        this.f8657a.writeLock().lock();
        try {
            this.f8659c = 2;
            arrayList.addAll(this.f8658b);
            this.f8658b.clear();
            this.f8657a.writeLock().unlock();
            this.f8660d.post(new g(arrayList, this.f8659c, th));
        } catch (Throwable th2) {
            this.f8657a.writeLock().unlock();
            throw th2;
        }
    }

    void o() {
        ArrayList arrayList = new ArrayList();
        this.f8657a.writeLock().lock();
        try {
            this.f8659c = 1;
            arrayList.addAll(this.f8658b);
            this.f8658b.clear();
            this.f8657a.writeLock().unlock();
            this.f8660d.post(new g(arrayList, this.f8659c));
        } catch (Throwable th) {
            this.f8657a.writeLock().unlock();
            throw th;
        }
    }

    public CharSequence p(CharSequence charSequence) {
        return q(charSequence, 0, charSequence == null ? 0 : charSequence.length());
    }

    public CharSequence q(CharSequence charSequence, int i6, int i7) {
        return r(charSequence, i6, i7, ViewDefaults.NUMBER_OF_LINES);
    }

    public CharSequence r(CharSequence charSequence, int i6, int i7, int i8) {
        return s(charSequence, i6, i7, i8, 0);
    }

    public CharSequence s(CharSequence charSequence, int i6, int i7, int i8, int i9) {
        boolean z6;
        r.f.h(k(), "Not initialized yet");
        r.f.d(i6, "start cannot be negative");
        r.f.d(i7, "end cannot be negative");
        r.f.d(i8, "maxEmojiCount cannot be negative");
        r.f.a(i6 <= i7, "start should be <= than end");
        if (charSequence == null) {
            return null;
        }
        r.f.a(i6 <= charSequence.length(), "start should be < than charSequence length");
        r.f.a(i7 <= charSequence.length(), "end should be < than charSequence length");
        if (charSequence.length() == 0 || i6 == i7) {
            return charSequence;
        }
        if (i9 != 1) {
            z6 = i9 != 2 ? this.f8664h : false;
        } else {
            z6 = true;
        }
        return this.f8661e.b(charSequence, i6, i7, i8, z6);
    }

    public void t(AbstractC0175f abstractC0175f) {
        r.f.g(abstractC0175f, "initCallback cannot be null");
        this.f8657a.writeLock().lock();
        try {
            if (this.f8659c == 1 || this.f8659c == 2) {
                this.f8660d.post(new g(abstractC0175f, this.f8659c));
            } else {
                this.f8658b.add(abstractC0175f);
            }
            this.f8657a.writeLock().unlock();
        } catch (Throwable th) {
            this.f8657a.writeLock().unlock();
            throw th;
        }
    }

    public void u(AbstractC0175f abstractC0175f) {
        r.f.g(abstractC0175f, "initCallback cannot be null");
        this.f8657a.writeLock().lock();
        try {
            this.f8658b.remove(abstractC0175f);
        } finally {
            this.f8657a.writeLock().unlock();
        }
    }

    public void v(EditorInfo editorInfo) {
        if (!k() || editorInfo == null) {
            return;
        }
        if (editorInfo.extras == null) {
            editorInfo.extras = new Bundle();
        }
        this.f8661e.c(editorInfo);
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: androidx.emoji2.text.f$f, reason: collision with other inner class name */
    public static abstract class AbstractC0175f {
        public void b() {
        }

        public void a(Throwable th) {
        }
    }
}
