package n3;

import com.google.firebase.encoders.EncodingException;
import java.io.IOException;
import k3.C1626b;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
class i implements k3.f {

    /* renamed from: a, reason: collision with root package name */
    private boolean f16649a = false;

    /* renamed from: b, reason: collision with root package name */
    private boolean f16650b = false;

    /* renamed from: c, reason: collision with root package name */
    private C1626b f16651c;

    /* renamed from: d, reason: collision with root package name */
    private final f f16652d;

    i(f fVar) {
        this.f16652d = fVar;
    }

    private void a() {
        if (this.f16649a) {
            throw new EncodingException("Cannot encode a second value in the ValueEncoderContext");
        }
        this.f16649a = true;
    }

    void b(C1626b c1626b, boolean z6) {
        this.f16649a = false;
        this.f16651c = c1626b;
        this.f16650b = z6;
    }

    @Override // k3.f
    public k3.f d(String str) throws IOException {
        a();
        this.f16652d.i(this.f16651c, str, this.f16650b);
        return this;
    }

    @Override // k3.f
    public k3.f e(boolean z6) {
        a();
        this.f16652d.o(this.f16651c, z6, this.f16650b);
        return this;
    }
}
