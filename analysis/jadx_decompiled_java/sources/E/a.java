package E;

import android.text.method.KeyListener;
import android.text.method.NumberKeyListener;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.EditText;
import com.facebook.react.uimanager.ViewDefaults;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    private final b f560a;

    /* renamed from: b, reason: collision with root package name */
    private int f561b = ViewDefaults.NUMBER_OF_LINES;

    /* renamed from: c, reason: collision with root package name */
    private int f562c = 0;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: E.a$a, reason: collision with other inner class name */
    private static class C0017a extends b {

        /* renamed from: a, reason: collision with root package name */
        private final EditText f563a;

        /* renamed from: b, reason: collision with root package name */
        private final g f564b;

        C0017a(EditText editText, boolean z6) {
            this.f563a = editText;
            g gVar = new g(editText, z6);
            this.f564b = gVar;
            editText.addTextChangedListener(gVar);
            editText.setEditableFactory(E.b.getInstance());
        }

        @Override // E.a.b
        KeyListener a(KeyListener keyListener) {
            if (keyListener instanceof e) {
                return keyListener;
            }
            if (keyListener == null) {
                return null;
            }
            return keyListener instanceof NumberKeyListener ? keyListener : new e(keyListener);
        }

        @Override // E.a.b
        boolean b() {
            return this.f564b.b();
        }

        @Override // E.a.b
        InputConnection c(InputConnection inputConnection, EditorInfo editorInfo) {
            return inputConnection instanceof c ? inputConnection : new c(this.f563a, inputConnection, editorInfo);
        }

        @Override // E.a.b
        void d(boolean z6) {
            this.f564b.d(z6);
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static class b {
        b() {
        }

        abstract KeyListener a(KeyListener keyListener);

        abstract boolean b();

        abstract InputConnection c(InputConnection inputConnection, EditorInfo editorInfo);

        abstract void d(boolean z6);
    }

    public a(EditText editText, boolean z6) {
        r.f.g(editText, "editText cannot be null");
        this.f560a = new C0017a(editText, z6);
    }

    public KeyListener a(KeyListener keyListener) {
        return this.f560a.a(keyListener);
    }

    public boolean b() {
        return this.f560a.b();
    }

    public InputConnection c(InputConnection inputConnection, EditorInfo editorInfo) {
        if (inputConnection == null) {
            return null;
        }
        return this.f560a.c(inputConnection, editorInfo);
    }

    public void d(boolean z6) {
        this.f560a.d(z6);
    }
}
