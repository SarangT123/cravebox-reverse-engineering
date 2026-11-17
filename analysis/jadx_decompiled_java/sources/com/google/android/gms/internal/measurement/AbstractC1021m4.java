package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.RandomAccess;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: com.google.android.gms.internal.measurement.m4, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1021m4 implements InterfaceC1069s5 {
    private static void e(List list, int i6) {
        int size = list.size() - i6;
        StringBuilder sb = new StringBuilder(String.valueOf(size).length() + 26);
        sb.append("Element at index ");
        sb.append(size);
        sb.append(" is null.");
        String string = sb.toString();
        int size2 = list.size();
        while (true) {
            size2--;
            if (size2 < i6) {
                throw new NullPointerException(string);
            }
            list.remove(size2);
        }
    }

    protected static void j(Iterable iterable, List list) {
        byte[] bArr = AbstractC0934c5.f11869b;
        iterable.getClass();
        if (iterable instanceof A5) {
            list.addAll((Collection) iterable);
            return;
        }
        if (iterable instanceof Collection) {
            int size = ((Collection) iterable).size();
            if (list instanceof ArrayList) {
                ((ArrayList) list).ensureCapacity(list.size() + size);
            } else if (list instanceof C5) {
                ((C5) list).e(list.size() + size);
            }
        }
        int size2 = list.size();
        if (!(iterable instanceof List) || !(iterable instanceof RandomAccess)) {
            for (Object obj : iterable) {
                if (obj == null) {
                    e(list, size2);
                }
                list.add(obj);
            }
            return;
        }
        List list2 = (List) iterable;
        int size3 = list2.size();
        for (int i6 = 0; i6 < size3; i6++) {
            Object obj2 = list2.get(i6);
            if (obj2 == null) {
                e(list, size2);
            }
            list.add(obj2);
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1069s5
    public final /* synthetic */ InterfaceC1069s5 F(byte[] bArr) {
        return g(bArr, 0, bArr.length);
    }

    public abstract AbstractC1021m4 g(byte[] bArr, int i6, int i7);

    public abstract AbstractC1021m4 h(byte[] bArr, int i6, int i7, J4 j42);

    @Override // com.google.android.gms.internal.measurement.InterfaceC1069s5
    public final /* synthetic */ InterfaceC1069s5 x(byte[] bArr, J4 j42) {
        return h(bArr, 0, bArr.length, j42);
    }
}
