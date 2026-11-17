package Z1;

import java.util.Arrays;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
final class E extends D {

    /* renamed from: b, reason: collision with root package name */
    private final byte[] f5975b;

    E(byte[] bArr) {
        super(Arrays.copyOfRange(bArr, 0, 25));
        this.f5975b = bArr;
    }

    @Override // Z1.D
    final byte[] h() {
        return this.f5975b;
    }
}
