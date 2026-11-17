package E;

import android.text.Editable;
import androidx.emoji2.text.o;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
final class b extends Editable.Factory {

    /* renamed from: a, reason: collision with root package name */
    private static final Object f565a = new Object();

    /* renamed from: b, reason: collision with root package name */
    private static volatile Editable.Factory f566b;

    /* renamed from: c, reason: collision with root package name */
    private static Class f567c;

    private b() {
        try {
            f567c = Class.forName("android.text.DynamicLayout$ChangeWatcher", false, b.class.getClassLoader());
        } catch (Throwable unused) {
        }
    }

    public static Editable.Factory getInstance() {
        if (f566b == null) {
            synchronized (f565a) {
                try {
                    if (f566b == null) {
                        f566b = new b();
                    }
                } finally {
                }
            }
        }
        return f566b;
    }

    @Override // android.text.Editable.Factory
    public Editable newEditable(CharSequence charSequence) {
        Class cls = f567c;
        return cls != null ? o.c(cls, charSequence) : super.newEditable(charSequence);
    }
}
