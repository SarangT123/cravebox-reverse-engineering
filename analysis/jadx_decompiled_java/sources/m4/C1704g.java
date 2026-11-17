package m4;

import android.util.Pair;
import java.util.Arrays;
import java.util.UUID;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: m4.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C1704g extends C1705h {

    /* renamed from: a, reason: collision with root package name */
    public final byte[] f16448a;

    public C1704g(UUID uuid, Integer num, byte[] bArr) {
        super(uuid, num);
        this.f16448a = bArr;
    }

    @Override // android.util.Pair
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1704g)) {
            return (obj instanceof C1705h) && super.equals(obj);
        }
        if (super.equals(obj)) {
            return Arrays.equals(this.f16448a, ((C1704g) obj).f16448a);
        }
        return false;
    }

    @Override // android.util.Pair
    public int hashCode() {
        return (super.hashCode() * 31) + Arrays.hashCode(this.f16448a);
    }

    @Override // m4.C1705h, android.util.Pair
    public String toString() {
        return "CharacteristicChangedEvent{UUID=" + ((UUID) ((Pair) this).first).toString() + ", instanceId=" + ((Integer) ((Pair) this).second).toString() + ", data=" + Arrays.toString(this.f16448a) + '}';
    }
}
