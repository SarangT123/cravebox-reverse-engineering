package E;

import android.text.Editable;
import android.text.Selection;
import android.text.Spannable;
import android.text.TextWatcher;
import android.widget.EditText;
import androidx.emoji2.text.f;
import com.facebook.react.uimanager.ViewDefaults;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
final class g implements TextWatcher {

    /* renamed from: m, reason: collision with root package name */
    private final EditText f581m;

    /* renamed from: n, reason: collision with root package name */
    private final boolean f582n;

    /* renamed from: o, reason: collision with root package name */
    private f.AbstractC0175f f583o;

    /* renamed from: p, reason: collision with root package name */
    private int f584p = ViewDefaults.NUMBER_OF_LINES;

    /* renamed from: q, reason: collision with root package name */
    private int f585q = 0;

    /* renamed from: r, reason: collision with root package name */
    private boolean f586r = true;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    private static class a extends f.AbstractC0175f {

        /* renamed from: a, reason: collision with root package name */
        private final Reference f587a;

        a(EditText editText) {
            this.f587a = new WeakReference(editText);
        }

        @Override // androidx.emoji2.text.f.AbstractC0175f
        public void b() {
            super.b();
            g.c((EditText) this.f587a.get(), 1);
        }
    }

    g(EditText editText, boolean z6) {
        this.f581m = editText;
        this.f582n = z6;
    }

    private f.AbstractC0175f a() {
        if (this.f583o == null) {
            this.f583o = new a(this.f581m);
        }
        return this.f583o;
    }

    static void c(EditText editText, int i6) {
        if (i6 == 1 && editText != null && editText.isAttachedToWindow()) {
            Editable editableText = editText.getEditableText();
            int selectionStart = Selection.getSelectionStart(editableText);
            int selectionEnd = Selection.getSelectionEnd(editableText);
            androidx.emoji2.text.f.c().p(editableText);
            d.b(editableText, selectionStart, selectionEnd);
        }
    }

    private boolean e() {
        if (this.f586r) {
            return (this.f582n || androidx.emoji2.text.f.i()) ? false : true;
        }
        return true;
    }

    public boolean b() {
        return this.f586r;
    }

    public void d(boolean z6) {
        if (this.f586r != z6) {
            if (this.f583o != null) {
                androidx.emoji2.text.f.c().u(this.f583o);
            }
            this.f586r = z6;
            if (z6) {
                c(this.f581m, androidx.emoji2.text.f.c().e());
            }
        }
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i6, int i7, int i8) {
        if (this.f581m.isInEditMode() || e() || i7 > i8 || !(charSequence instanceof Spannable)) {
            return;
        }
        int iE = androidx.emoji2.text.f.c().e();
        if (iE != 0) {
            if (iE == 1) {
                androidx.emoji2.text.f.c().s((Spannable) charSequence, i6, i6 + i8, this.f584p, this.f585q);
                return;
            } else if (iE != 3) {
                return;
            }
        }
        androidx.emoji2.text.f.c().t(a());
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i6, int i7, int i8) {
    }
}
