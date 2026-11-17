package androidx.core.os;

import android.os.LocaleList;
import java.util.Locale;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
final class i implements h {

    /* renamed from: a, reason: collision with root package name */
    private final LocaleList f8051a;

    i(Object obj) {
        this.f8051a = (LocaleList) obj;
    }

    @Override // androidx.core.os.h
    public String a() {
        return this.f8051a.toLanguageTags();
    }

    @Override // androidx.core.os.h
    public Object b() {
        return this.f8051a;
    }

    public boolean equals(Object obj) {
        return this.f8051a.equals(((h) obj).b());
    }

    @Override // androidx.core.os.h
    public Locale get(int i6) {
        return this.f8051a.get(i6);
    }

    public int hashCode() {
        return this.f8051a.hashCode();
    }

    @Override // androidx.core.os.h
    public boolean isEmpty() {
        return this.f8051a.isEmpty();
    }

    @Override // androidx.core.os.h
    public int size() {
        return this.f8051a.size();
    }

    public String toString() {
        return this.f8051a.toString();
    }
}
