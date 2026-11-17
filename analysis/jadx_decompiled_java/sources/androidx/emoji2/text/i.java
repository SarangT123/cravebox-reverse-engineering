package androidx.emoji2.text;

import android.text.Editable;
import android.text.Selection;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.method.MetaKeyKeyListener;
import android.view.KeyEvent;
import android.view.inputmethod.InputConnection;
import androidx.emoji2.text.f;
import androidx.emoji2.text.n;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
final class i {

    /* renamed from: a, reason: collision with root package name */
    private final f.j f8691a;

    /* renamed from: b, reason: collision with root package name */
    private final n f8692b;

    /* renamed from: c, reason: collision with root package name */
    private f.e f8693c;

    /* renamed from: d, reason: collision with root package name */
    private final boolean f8694d;

    /* renamed from: e, reason: collision with root package name */
    private final int[] f8695e;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    private static final class a {
        static int a(CharSequence charSequence, int i6, int i7) {
            int length = charSequence.length();
            if (i6 < 0 || length < i6 || i7 < 0) {
                return -1;
            }
            while (true) {
                boolean z6 = false;
                while (i7 != 0) {
                    i6--;
                    if (i6 < 0) {
                        return z6 ? -1 : 0;
                    }
                    char cCharAt = charSequence.charAt(i6);
                    if (z6) {
                        if (!Character.isHighSurrogate(cCharAt)) {
                            return -1;
                        }
                        i7--;
                    } else if (!Character.isSurrogate(cCharAt)) {
                        i7--;
                    } else {
                        if (Character.isHighSurrogate(cCharAt)) {
                            return -1;
                        }
                        z6 = true;
                    }
                }
                return i6;
            }
        }

        static int b(CharSequence charSequence, int i6, int i7) {
            int length = charSequence.length();
            if (i6 < 0 || length < i6 || i7 < 0) {
                return -1;
            }
            while (true) {
                boolean z6 = false;
                while (i7 != 0) {
                    if (i6 >= length) {
                        if (z6) {
                            return -1;
                        }
                        return length;
                    }
                    char cCharAt = charSequence.charAt(i6);
                    if (z6) {
                        if (!Character.isLowSurrogate(cCharAt)) {
                            return -1;
                        }
                        i7--;
                        i6++;
                    } else if (!Character.isSurrogate(cCharAt)) {
                        i7--;
                        i6++;
                    } else {
                        if (Character.isLowSurrogate(cCharAt)) {
                            return -1;
                        }
                        i6++;
                        z6 = true;
                    }
                }
                return i6;
            }
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    private static class b implements c {

        /* renamed from: a, reason: collision with root package name */
        public r f8696a;

        /* renamed from: b, reason: collision with root package name */
        private final f.j f8697b;

        b(r rVar, f.j jVar) {
            this.f8696a = rVar;
            this.f8697b = jVar;
        }

        @Override // androidx.emoji2.text.i.c
        public boolean a(CharSequence charSequence, int i6, int i7, p pVar) {
            if (pVar.k()) {
                return true;
            }
            if (this.f8696a == null) {
                this.f8696a = new r(charSequence instanceof Spannable ? (Spannable) charSequence : new SpannableString(charSequence));
            }
            this.f8696a.setSpan(this.f8697b.a(pVar), i6, i7, 33);
            return true;
        }

        @Override // androidx.emoji2.text.i.c
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public r getResult() {
            return this.f8696a;
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    private interface c {
        boolean a(CharSequence charSequence, int i6, int i7, p pVar);

        Object getResult();
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static final class e {

        /* renamed from: a, reason: collision with root package name */
        private int f8699a = 1;

        /* renamed from: b, reason: collision with root package name */
        private final n.a f8700b;

        /* renamed from: c, reason: collision with root package name */
        private n.a f8701c;

        /* renamed from: d, reason: collision with root package name */
        private n.a f8702d;

        /* renamed from: e, reason: collision with root package name */
        private int f8703e;

        /* renamed from: f, reason: collision with root package name */
        private int f8704f;

        /* renamed from: g, reason: collision with root package name */
        private final boolean f8705g;

        /* renamed from: h, reason: collision with root package name */
        private final int[] f8706h;

        e(n.a aVar, boolean z6, int[] iArr) {
            this.f8700b = aVar;
            this.f8701c = aVar;
            this.f8705g = z6;
            this.f8706h = iArr;
        }

        private static boolean d(int i6) {
            return i6 == 65039;
        }

        private static boolean f(int i6) {
            return i6 == 65038;
        }

        private int g() {
            this.f8699a = 1;
            this.f8701c = this.f8700b;
            this.f8704f = 0;
            return 1;
        }

        private boolean h() {
            if (this.f8701c.b().j() || d(this.f8703e)) {
                return true;
            }
            if (this.f8705g) {
                if (this.f8706h == null) {
                    return true;
                }
                if (Arrays.binarySearch(this.f8706h, this.f8701c.b().b(0)) < 0) {
                    return true;
                }
            }
            return false;
        }

        int a(int i6) {
            n.a aVarA = this.f8701c.a(i6);
            int iG = 2;
            if (this.f8699a != 2) {
                if (aVarA == null) {
                    iG = g();
                } else {
                    this.f8699a = 2;
                    this.f8701c = aVarA;
                    this.f8704f = 1;
                }
            } else if (aVarA != null) {
                this.f8701c = aVarA;
                this.f8704f++;
            } else if (f(i6)) {
                iG = g();
            } else if (!d(i6)) {
                if (this.f8701c.b() != null) {
                    iG = 3;
                    if (this.f8704f != 1 || h()) {
                        this.f8702d = this.f8701c;
                        g();
                    } else {
                        iG = g();
                    }
                } else {
                    iG = g();
                }
            }
            this.f8703e = i6;
            return iG;
        }

        p b() {
            return this.f8701c.b();
        }

        p c() {
            return this.f8702d.b();
        }

        boolean e() {
            if (this.f8699a != 2 || this.f8701c.b() == null) {
                return false;
            }
            return this.f8704f > 1 || h();
        }
    }

    i(n nVar, f.j jVar, f.e eVar, boolean z6, int[] iArr, Set set) {
        this.f8691a = jVar;
        this.f8692b = nVar;
        this.f8693c = eVar;
        this.f8694d = z6;
        this.f8695e = iArr;
        g(set);
    }

    private static boolean a(Editable editable, KeyEvent keyEvent, boolean z6) {
        j[] jVarArr;
        if (f(keyEvent)) {
            return false;
        }
        int selectionStart = Selection.getSelectionStart(editable);
        int selectionEnd = Selection.getSelectionEnd(editable);
        if (!e(selectionStart, selectionEnd) && (jVarArr = (j[]) editable.getSpans(selectionStart, selectionEnd, j.class)) != null && jVarArr.length > 0) {
            for (j jVar : jVarArr) {
                int spanStart = editable.getSpanStart(jVar);
                int spanEnd = editable.getSpanEnd(jVar);
                if ((z6 && spanStart == selectionStart) || ((!z6 && spanEnd == selectionStart) || (selectionStart > spanStart && selectionStart < spanEnd))) {
                    editable.delete(spanStart, spanEnd);
                    return true;
                }
            }
        }
        return false;
    }

    static boolean b(InputConnection inputConnection, Editable editable, int i6, int i7, boolean z6) {
        int iMax;
        int iMin;
        if (editable != null && inputConnection != null && i6 >= 0 && i7 >= 0) {
            int selectionStart = Selection.getSelectionStart(editable);
            int selectionEnd = Selection.getSelectionEnd(editable);
            if (e(selectionStart, selectionEnd)) {
                return false;
            }
            if (z6) {
                iMax = a.a(editable, selectionStart, Math.max(i6, 0));
                iMin = a.b(editable, selectionEnd, Math.max(i7, 0));
                if (iMax == -1 || iMin == -1) {
                    return false;
                }
            } else {
                iMax = Math.max(selectionStart - i6, 0);
                iMin = Math.min(selectionEnd + i7, editable.length());
            }
            j[] jVarArr = (j[]) editable.getSpans(iMax, iMin, j.class);
            if (jVarArr != null && jVarArr.length > 0) {
                for (j jVar : jVarArr) {
                    int spanStart = editable.getSpanStart(jVar);
                    int spanEnd = editable.getSpanEnd(jVar);
                    iMax = Math.min(spanStart, iMax);
                    iMin = Math.max(spanEnd, iMin);
                }
                int iMax2 = Math.max(iMax, 0);
                int iMin2 = Math.min(iMin, editable.length());
                inputConnection.beginBatchEdit();
                editable.delete(iMax2, iMin2);
                inputConnection.endBatchEdit();
                return true;
            }
        }
        return false;
    }

    static boolean c(Editable editable, int i6, KeyEvent keyEvent) {
        if (!(i6 != 67 ? i6 != 112 ? false : a(editable, keyEvent, true) : a(editable, keyEvent, false))) {
            return false;
        }
        MetaKeyKeyListener.adjustMetaAfterKeypress(editable);
        return true;
    }

    private boolean d(CharSequence charSequence, int i6, int i7, p pVar) {
        if (pVar.d() == 0) {
            pVar.m(this.f8693c.a(charSequence, i6, i7, pVar.h()));
        }
        return pVar.d() == 2;
    }

    private static boolean e(int i6, int i7) {
        return i6 == -1 || i7 == -1 || i6 != i7;
    }

    private static boolean f(KeyEvent keyEvent) {
        return !KeyEvent.metaStateHasNoModifiers(keyEvent.getMetaState());
    }

    private void g(Set set) {
        if (set.isEmpty()) {
            return;
        }
        Iterator it = set.iterator();
        while (it.hasNext()) {
            int[] iArr = (int[]) it.next();
            String str = new String(iArr, 0, iArr.length);
            i(str, 0, str.length(), 1, true, new d(str));
        }
    }

    private Object i(CharSequence charSequence, int i6, int i7, int i8, boolean z6, c cVar) {
        int iCharCount;
        e eVar = new e(this.f8692b.f(), this.f8694d, this.f8695e);
        int i9 = 0;
        boolean zA = true;
        int iCodePointAt = Character.codePointAt(charSequence, i6);
        loop0: while (true) {
            iCharCount = i6;
            while (i6 < i7 && i9 < i8 && zA) {
                int iA = eVar.a(iCodePointAt);
                if (iA == 1) {
                    iCharCount += Character.charCount(Character.codePointAt(charSequence, iCharCount));
                    if (iCharCount < i7) {
                        iCodePointAt = Character.codePointAt(charSequence, iCharCount);
                    }
                    i6 = iCharCount;
                } else if (iA == 2) {
                    i6 += Character.charCount(iCodePointAt);
                    if (i6 < i7) {
                        iCodePointAt = Character.codePointAt(charSequence, i6);
                    }
                } else if (iA == 3) {
                    if (z6 || !d(charSequence, iCharCount, i6, eVar.c())) {
                        zA = cVar.a(charSequence, iCharCount, i6, eVar.c());
                        i9++;
                    }
                }
            }
            break loop0;
        }
        if (eVar.e() && i9 < i8 && zA && (z6 || !d(charSequence, iCharCount, i6, eVar.b()))) {
            cVar.a(charSequence, iCharCount, i6, eVar.b());
        }
        return cVar.getResult();
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x003c A[Catch: all -> 0x002a, TRY_ENTER, TryCatch #2 {all -> 0x002a, blocks: (B:7:0x000e, B:10:0x0013, B:12:0x0017, B:14:0x0024, B:22:0x003c, B:24:0x0044, B:26:0x0047, B:28:0x004b, B:30:0x0057, B:31:0x005a, B:41:0x0078), top: B:70:0x000e }] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004b A[Catch: all -> 0x002a, TryCatch #2 {all -> 0x002a, blocks: (B:7:0x000e, B:10:0x0013, B:12:0x0017, B:14:0x0024, B:22:0x003c, B:24:0x0044, B:26:0x0047, B:28:0x004b, B:30:0x0057, B:31:0x005a, B:41:0x0078), top: B:70:0x000e }] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0069 A[Catch: all -> 0x00b0, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x00b0, blocks: (B:35:0x0069, B:44:0x0085, B:19:0x0031), top: B:66:0x0031 }] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00b9 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:73:? A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    java.lang.CharSequence h(java.lang.CharSequence r11, int r12, int r13, int r14, boolean r15) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 195
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.emoji2.text.i.h(java.lang.CharSequence, int, int, int, boolean):java.lang.CharSequence");
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    private static class d implements c {

        /* renamed from: a, reason: collision with root package name */
        private final String f8698a;

        d(String str) {
            this.f8698a = str;
        }

        @Override // androidx.emoji2.text.i.c
        public boolean a(CharSequence charSequence, int i6, int i7, p pVar) {
            if (!TextUtils.equals(charSequence.subSequence(i6, i7), this.f8698a)) {
                return true;
            }
            pVar.l(true);
            return false;
        }

        @Override // androidx.emoji2.text.i.c
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public d getResult() {
            return this;
        }
    }
}
