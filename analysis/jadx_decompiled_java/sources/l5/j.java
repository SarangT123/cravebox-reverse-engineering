package l5;

import T4.AbstractC0390o;
import com.facebook.react.uimanager.events.PointerEventHelper;
import h5.InterfaceC1569a;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.m;
import m5.AbstractC1715h;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class j extends i {

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class a implements Iterable, InterfaceC1569a {

        /* renamed from: m, reason: collision with root package name */
        final /* synthetic */ InterfaceC1677d f16339m;

        public a(InterfaceC1677d interfaceC1677d) {
            this.f16339m = interfaceC1677d;
        }

        @Override // java.lang.Iterable
        public Iterator iterator() {
            return this.f16339m.iterator();
        }
    }

    public static Iterable c(InterfaceC1677d interfaceC1677d) {
        m.f(interfaceC1677d, "<this>");
        return new a(interfaceC1677d);
    }

    public static InterfaceC1677d d(InterfaceC1677d interfaceC1677d, int i6) {
        m.f(interfaceC1677d, "<this>");
        if (i6 >= 0) {
            return i6 == 0 ? interfaceC1677d : interfaceC1677d instanceof InterfaceC1676c ? ((InterfaceC1676c) interfaceC1677d).a(i6) : new C1675b(interfaceC1677d, i6);
        }
        throw new IllegalArgumentException(("Requested element count " + i6 + " is less than zero.").toString());
    }

    public static final Appendable e(InterfaceC1677d interfaceC1677d, Appendable buffer, CharSequence separator, CharSequence prefix, CharSequence postfix, int i6, CharSequence truncated, Function1 function1) throws IOException {
        m.f(interfaceC1677d, "<this>");
        m.f(buffer, "buffer");
        m.f(separator, "separator");
        m.f(prefix, "prefix");
        m.f(postfix, "postfix");
        m.f(truncated, "truncated");
        buffer.append(prefix);
        int i7 = 0;
        for (Object obj : interfaceC1677d) {
            i7++;
            if (i7 > 1) {
                buffer.append(separator);
            }
            if (i6 >= 0 && i7 > i6) {
                break;
            }
            AbstractC1715h.a(buffer, obj, function1);
        }
        if (i6 >= 0 && i7 > i6) {
            buffer.append(truncated);
        }
        buffer.append(postfix);
        return buffer;
    }

    public static final String f(InterfaceC1677d interfaceC1677d, CharSequence separator, CharSequence prefix, CharSequence postfix, int i6, CharSequence truncated, Function1 function1) {
        m.f(interfaceC1677d, "<this>");
        m.f(separator, "separator");
        m.f(prefix, "prefix");
        m.f(postfix, "postfix");
        m.f(truncated, "truncated");
        return ((StringBuilder) e(interfaceC1677d, new StringBuilder(), separator, prefix, postfix, i6, truncated, function1)).toString();
    }

    public static /* synthetic */ String g(InterfaceC1677d interfaceC1677d, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i6, CharSequence charSequence4, Function1 function1, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            charSequence = ", ";
        }
        if ((i7 & 2) != 0) {
            charSequence2 = PointerEventHelper.POINTER_TYPE_UNKNOWN;
        }
        if ((i7 & 4) != 0) {
            charSequence3 = PointerEventHelper.POINTER_TYPE_UNKNOWN;
        }
        if ((i7 & 8) != 0) {
            i6 = -1;
        }
        if ((i7 & 16) != 0) {
            charSequence4 = "...";
        }
        if ((i7 & 32) != 0) {
            function1 = null;
        }
        CharSequence charSequence5 = charSequence4;
        Function1 function12 = function1;
        return f(interfaceC1677d, charSequence, charSequence2, charSequence3, i6, charSequence5, function12);
    }

    public static List h(InterfaceC1677d interfaceC1677d) {
        m.f(interfaceC1677d, "<this>");
        Iterator it = interfaceC1677d.iterator();
        if (!it.hasNext()) {
            return AbstractC0390o.i();
        }
        Object next = it.next();
        if (!it.hasNext()) {
            return AbstractC0390o.d(next);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(next);
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        return arrayList;
    }
}
