package androidx.appcompat.app;

import android.content.res.Resources;
import android.os.Build;
import android.util.Log;
import android.util.LongSparseArray;
import java.lang.reflect.Field;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
abstract class x {

    /* renamed from: a, reason: collision with root package name */
    private static Field f6947a;

    /* renamed from: b, reason: collision with root package name */
    private static boolean f6948b;

    /* renamed from: c, reason: collision with root package name */
    private static Class f6949c;

    /* renamed from: d, reason: collision with root package name */
    private static boolean f6950d;

    /* renamed from: e, reason: collision with root package name */
    private static Field f6951e;

    /* renamed from: f, reason: collision with root package name */
    private static boolean f6952f;

    /* renamed from: g, reason: collision with root package name */
    private static Field f6953g;

    /* renamed from: h, reason: collision with root package name */
    private static boolean f6954h;

    static void a(Resources resources) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        if (Build.VERSION.SDK_INT >= 28) {
            return;
        }
        b(resources);
    }

    private static void b(Resources resources) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        Object obj;
        if (!f6954h) {
            try {
                Field declaredField = Resources.class.getDeclaredField("mResourcesImpl");
                f6953g = declaredField;
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException e6) {
                Log.e("ResourcesFlusher", "Could not retrieve Resources#mResourcesImpl field", e6);
            }
            f6954h = true;
        }
        Field field = f6953g;
        if (field == null) {
            return;
        }
        Object obj2 = null;
        try {
            obj = field.get(resources);
        } catch (IllegalAccessException e7) {
            Log.e("ResourcesFlusher", "Could not retrieve value from Resources#mResourcesImpl", e7);
            obj = null;
        }
        if (obj == null) {
            return;
        }
        if (!f6948b) {
            try {
                Field declaredField2 = obj.getClass().getDeclaredField("mDrawableCache");
                f6947a = declaredField2;
                declaredField2.setAccessible(true);
            } catch (NoSuchFieldException e8) {
                Log.e("ResourcesFlusher", "Could not retrieve ResourcesImpl#mDrawableCache field", e8);
            }
            f6948b = true;
        }
        Field field2 = f6947a;
        if (field2 != null) {
            try {
                obj2 = field2.get(obj);
            } catch (IllegalAccessException e9) {
                Log.e("ResourcesFlusher", "Could not retrieve value from ResourcesImpl#mDrawableCache", e9);
            }
        }
        if (obj2 != null) {
            c(obj2);
        }
    }

    private static void c(Object obj) throws NoSuchFieldException, SecurityException {
        LongSparseArray longSparseArray;
        if (!f6950d) {
            try {
                f6949c = Class.forName("android.content.res.ThemedResourceCache");
            } catch (ClassNotFoundException e6) {
                Log.e("ResourcesFlusher", "Could not find ThemedResourceCache class", e6);
            }
            f6950d = true;
        }
        Class cls = f6949c;
        if (cls == null) {
            return;
        }
        if (!f6952f) {
            try {
                Field declaredField = cls.getDeclaredField("mUnthemedEntries");
                f6951e = declaredField;
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException e7) {
                Log.e("ResourcesFlusher", "Could not retrieve ThemedResourceCache#mUnthemedEntries field", e7);
            }
            f6952f = true;
        }
        Field field = f6951e;
        if (field == null) {
            return;
        }
        try {
            longSparseArray = (LongSparseArray) field.get(obj);
        } catch (IllegalAccessException e8) {
            Log.e("ResourcesFlusher", "Could not retrieve value from ThemedResourceCache#mUnthemedEntries", e8);
            longSparseArray = null;
        }
        if (longSparseArray != null) {
            longSparseArray.clear();
        }
    }
}
