package j2;

import android.os.IBinder;
import c2.AbstractC0733p;
import j2.InterfaceC1596a;
import java.lang.reflect.Field;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: j2.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class BinderC1597b extends InterfaceC1596a.AbstractBinderC0234a {

    /* renamed from: a, reason: collision with root package name */
    private final Object f15890a;

    private BinderC1597b(Object obj) {
        this.f15890a = obj;
    }

    public static InterfaceC1596a e0(Object obj) {
        return new BinderC1597b(obj);
    }

    public static Object h(InterfaceC1596a interfaceC1596a) throws SecurityException {
        if (interfaceC1596a instanceof BinderC1597b) {
            return ((BinderC1597b) interfaceC1596a).f15890a;
        }
        IBinder iBinderAsBinder = interfaceC1596a.asBinder();
        Field[] declaredFields = iBinderAsBinder.getClass().getDeclaredFields();
        Field field = null;
        int i6 = 0;
        for (Field field2 : declaredFields) {
            if (!field2.isSynthetic()) {
                i6++;
                field = field2;
            }
        }
        if (i6 != 1) {
            int length = declaredFields.length;
            StringBuilder sb = new StringBuilder(String.valueOf(length).length() + 53);
            sb.append("Unexpected number of IObjectWrapper declared fields: ");
            sb.append(length);
            throw new IllegalArgumentException(sb.toString());
        }
        AbstractC0733p.l(field);
        if (field.isAccessible()) {
            throw new IllegalArgumentException("IObjectWrapper declared field not private!");
        }
        field.setAccessible(true);
        try {
            return field.get(iBinderAsBinder);
        } catch (IllegalAccessException e6) {
            throw new IllegalArgumentException("Could not access the field in remoteBinder.", e6);
        } catch (NullPointerException e7) {
            throw new IllegalArgumentException("Binder object is null.", e7);
        }
    }
}
