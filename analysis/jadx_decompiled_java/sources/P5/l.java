package P5;

import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import com.facebook.react.uimanager.ViewDefaults;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.m;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class l {

    /* renamed from: c, reason: collision with root package name */
    public static final a f3868c = new a(null);

    /* renamed from: a, reason: collision with root package name */
    private int f3869a;

    /* renamed from: b, reason: collision with root package name */
    private final int[] f3870b = new int[10];

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public final int a(int i6) {
        return this.f3870b[i6];
    }

    public final int b() {
        if ((this.f3869a & 2) != 0) {
            return this.f3870b[1];
        }
        return -1;
    }

    public final int c() {
        if ((this.f3869a & IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT) != 0) {
            return this.f3870b[7];
        }
        return 65535;
    }

    public final int d() {
        return (this.f3869a & 16) != 0 ? this.f3870b[4] : ViewDefaults.NUMBER_OF_LINES;
    }

    public final int e(int i6) {
        return (this.f3869a & 32) != 0 ? this.f3870b[5] : i6;
    }

    public final boolean f(int i6) {
        return ((1 << i6) & this.f3869a) != 0;
    }

    public final void g(l other) {
        m.f(other, "other");
        for (int i6 = 0; i6 < 10; i6++) {
            if (other.f(i6)) {
                h(i6, other.a(i6));
            }
        }
    }

    public final l h(int i6, int i7) {
        if (i6 >= 0) {
            int[] iArr = this.f3870b;
            if (i6 < iArr.length) {
                this.f3869a = (1 << i6) | this.f3869a;
                iArr[i6] = i7;
            }
        }
        return this;
    }

    public final int i() {
        return Integer.bitCount(this.f3869a);
    }
}
