package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.H;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: androidx.datastore.preferences.protobuf.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0586a implements H {
    protected int memoizedHashCode = 0;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: androidx.datastore.preferences.protobuf.a$a, reason: collision with other inner class name */
    public static abstract class AbstractC0167a implements H.a {
        protected static void e(Iterable iterable, List list) {
            AbstractC0604t.a(iterable);
            g(iterable, list);
        }

        private static void g(Iterable iterable, List list) {
            if ((list instanceof ArrayList) && (iterable instanceof Collection)) {
                ((ArrayList) list).ensureCapacity(list.size() + ((Collection) iterable).size());
            }
            int size = list.size();
            for (Object obj : iterable) {
                if (obj == null) {
                    String str = "Element at index " + (list.size() - size) + " is null.";
                    for (int size2 = list.size() - 1; size2 >= size; size2--) {
                        list.remove(size2);
                    }
                    throw new NullPointerException(str);
                }
                list.add(obj);
            }
        }

        protected static UninitializedMessageException h(H h6) {
            return new UninitializedMessageException(h6);
        }
    }

    protected static void e(Iterable iterable, List list) {
        AbstractC0167a.e(iterable, list);
    }

    abstract int f(W w6);

    UninitializedMessageException g() {
        return new UninitializedMessageException(this);
    }

    public void h(OutputStream outputStream) {
        CodedOutputStream codedOutputStreamY = CodedOutputStream.Y(outputStream, CodedOutputStream.C(b()));
        c(codedOutputStreamY);
        codedOutputStreamY.V();
    }
}
