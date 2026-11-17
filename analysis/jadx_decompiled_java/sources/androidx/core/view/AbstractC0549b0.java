package androidx.core.view;

import android.content.Context;
import android.content.res.Resources;
import android.os.Build;
import android.util.Log;
import android.view.InputDevice;
import android.view.ViewConfiguration;
import com.facebook.react.uimanager.ViewDefaults;
import java.lang.reflect.Method;
import java.util.Objects;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: androidx.core.view.b0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0549b0 {

    /* renamed from: a, reason: collision with root package name */
    private static Method f8123a;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: androidx.core.view.b0$a */
    static class a {
        static int a(ViewConfiguration viewConfiguration) {
            return viewConfiguration.getScaledHoverSlop();
        }

        static boolean b(ViewConfiguration viewConfiguration) {
            return viewConfiguration.shouldShowMenuShortcutsWhenKeyboardPresent();
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: androidx.core.view.b0$b */
    static class b {
        static int a(ViewConfiguration viewConfiguration, int i6, int i7, int i8) {
            return viewConfiguration.getScaledMaximumFlingVelocity(i6, i7, i8);
        }

        static int b(ViewConfiguration viewConfiguration, int i6, int i7, int i8) {
            return viewConfiguration.getScaledMinimumFlingVelocity(i6, i7, i8);
        }
    }

    static {
        if (Build.VERSION.SDK_INT == 25) {
            try {
                f8123a = ViewConfiguration.class.getDeclaredMethod("getScaledScrollFactor", null);
            } catch (Exception unused) {
                Log.i("ViewConfigCompat", "Could not find method getScaledScrollFactor() on ViewConfiguration");
            }
        }
    }

    private static int a(Resources resources, int i6, r.h hVar, int i7) {
        int dimensionPixelSize;
        return i6 != -1 ? (i6 == 0 || (dimensionPixelSize = resources.getDimensionPixelSize(i6)) < 0) ? i7 : dimensionPixelSize : ((Integer) hVar.get()).intValue();
    }

    private static int b(Resources resources, String str, String str2) {
        return resources.getIdentifier(str, str2, "android");
    }

    private static int c(Resources resources, int i6, int i7) {
        if (i6 == 4194304 && i7 == 26) {
            return b(resources, "config_viewMaxRotaryEncoderFlingVelocity", "dimen");
        }
        return -1;
    }

    private static int d(Resources resources, int i6, int i7) {
        if (i6 == 4194304 && i7 == 26) {
            return b(resources, "config_viewMinRotaryEncoderFlingVelocity", "dimen");
        }
        return -1;
    }

    public static int e(ViewConfiguration viewConfiguration) {
        return Build.VERSION.SDK_INT >= 28 ? a.a(viewConfiguration) : viewConfiguration.getScaledTouchSlop() / 2;
    }

    public static int f(Context context, final ViewConfiguration viewConfiguration, int i6, int i7, int i8) {
        if (Build.VERSION.SDK_INT >= 34) {
            return b.a(viewConfiguration, i6, i7, i8);
        }
        if (!h(i6, i7, i8)) {
            return androidx.customview.widget.a.INVALID_ID;
        }
        Resources resources = context.getResources();
        int iC = c(resources, i8, i7);
        Objects.requireNonNull(viewConfiguration);
        return a(resources, iC, new r.h() { // from class: androidx.core.view.Z
            @Override // r.h
            public final Object get() {
                return Integer.valueOf(viewConfiguration.getScaledMaximumFlingVelocity());
            }
        }, androidx.customview.widget.a.INVALID_ID);
    }

    public static int g(Context context, final ViewConfiguration viewConfiguration, int i6, int i7, int i8) {
        if (Build.VERSION.SDK_INT >= 34) {
            return b.b(viewConfiguration, i6, i7, i8);
        }
        if (!h(i6, i7, i8)) {
            return ViewDefaults.NUMBER_OF_LINES;
        }
        Resources resources = context.getResources();
        int iD = d(resources, i8, i7);
        Objects.requireNonNull(viewConfiguration);
        return a(resources, iD, new r.h() { // from class: androidx.core.view.a0
            @Override // r.h
            public final Object get() {
                return Integer.valueOf(viewConfiguration.getScaledMinimumFlingVelocity());
            }
        }, ViewDefaults.NUMBER_OF_LINES);
    }

    private static boolean h(int i6, int i7, int i8) {
        InputDevice device = InputDevice.getDevice(i6);
        return (device == null || device.getMotionRange(i7, i8) == null) ? false : true;
    }

    public static boolean i(ViewConfiguration viewConfiguration, Context context) {
        if (Build.VERSION.SDK_INT >= 28) {
            return a.b(viewConfiguration);
        }
        Resources resources = context.getResources();
        int iB = b(resources, "config_showMenuShortcutsWhenKeyboardPresent", "bool");
        return iB != 0 && resources.getBoolean(iB);
    }
}
