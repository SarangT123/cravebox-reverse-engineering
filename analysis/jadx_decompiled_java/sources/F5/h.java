package F5;

import com.facebook.react.views.textinput.ReactEditTextInputConnectionWrapper;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class h extends g {

    /* renamed from: c, reason: collision with root package name */
    private final E5.b f1218c;

    /* renamed from: d, reason: collision with root package name */
    private int f1219d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(l writer, E5.b json) {
        super(writer);
        kotlin.jvm.internal.m.f(writer, "writer");
        kotlin.jvm.internal.m.f(json, "json");
        this.f1218c = json;
    }

    @Override // F5.g
    public void b() {
        l(true);
        this.f1219d++;
    }

    @Override // F5.g
    public void c() {
        l(false);
        i(ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE);
        int i6 = this.f1219d;
        for (int i7 = 0; i7 < i6; i7++) {
            i(this.f1218c.c().n());
        }
    }

    @Override // F5.g
    public void d() {
        if (a()) {
            l(false);
        } else {
            c();
        }
    }

    @Override // F5.g
    public void m() {
        e(' ');
    }

    @Override // F5.g
    public void n() {
        this.f1219d--;
    }
}
