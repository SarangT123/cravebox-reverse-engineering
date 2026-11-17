package q2;

import com.facebook.react.uimanager.ViewDefaults;
import java.util.Arrays;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: q2.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
abstract class AbstractC1831b extends AbstractC1832c {

    /* renamed from: a, reason: collision with root package name */
    Object[] f16990a = new Object[4];

    /* renamed from: b, reason: collision with root package name */
    int f16991b = 0;

    /* renamed from: c, reason: collision with root package name */
    boolean f16992c;

    AbstractC1831b(int i6) {
    }

    public final AbstractC1831b a(Object obj) {
        int i6;
        obj.getClass();
        int length = this.f16990a.length;
        int i7 = this.f16991b;
        int i8 = i7 + 1;
        if (i8 < 0) {
            throw new IllegalArgumentException("cannot store more than Integer.MAX_VALUE elements");
        }
        if (i8 <= length) {
            i6 = length;
        } else {
            i6 = (length >> 1) + length + 1;
            if (i6 < i8) {
                int iHighestOneBit = Integer.highestOneBit(i7);
                i6 = iHighestOneBit + iHighestOneBit;
            }
            if (i6 < 0) {
                i6 = ViewDefaults.NUMBER_OF_LINES;
            }
        }
        if (i6 > length || this.f16992c) {
            this.f16990a = Arrays.copyOf(this.f16990a, i6);
            this.f16992c = false;
        }
        Object[] objArr = this.f16990a;
        int i9 = this.f16991b;
        this.f16991b = i9 + 1;
        objArr[i9] = obj;
        return this;
    }
}
