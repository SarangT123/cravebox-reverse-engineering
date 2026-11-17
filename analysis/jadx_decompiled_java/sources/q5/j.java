package q5;

import com.facebook.react.uimanager.ViewDefaults;
import kotlin.jvm.functions.Function1;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class j {
    public static final g a(int i6, EnumC1853a enumC1853a, Function1 function1) {
        if (i6 == -2) {
            return enumC1853a == EnumC1853a.f17010m ? new e(g.f17055l.a(), function1) : new q(1, enumC1853a, function1);
        }
        if (i6 != -1) {
            return i6 != 0 ? i6 != Integer.MAX_VALUE ? enumC1853a == EnumC1853a.f17010m ? new e(i6, function1) : new q(i6, enumC1853a, function1) : new e(ViewDefaults.NUMBER_OF_LINES, function1) : enumC1853a == EnumC1853a.f17010m ? new e(0, function1) : new q(1, enumC1853a, function1);
        }
        if (enumC1853a == EnumC1853a.f17010m) {
            return new q(1, EnumC1853a.f17011n, function1);
        }
        throw new IllegalArgumentException("CONFLATED capacity cannot be used with non-default onBufferOverflow");
    }

    public static /* synthetic */ g b(int i6, EnumC1853a enumC1853a, Function1 function1, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            i6 = 0;
        }
        if ((i7 & 2) != 0) {
            enumC1853a = EnumC1853a.f17010m;
        }
        if ((i7 & 4) != 0) {
            function1 = null;
        }
        return a(i6, enumC1853a, function1);
    }
}
