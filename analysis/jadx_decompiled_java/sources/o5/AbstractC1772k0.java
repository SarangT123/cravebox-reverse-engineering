package o5;

import X4.i;
import java.io.Closeable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import o5.AbstractC1772k0;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: o5.k0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1772k0 extends H implements Closeable, AutoCloseable {

    /* renamed from: o, reason: collision with root package name */
    public static final a f16802o = new a(null);

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: o5.k0$a */
    public static final class a extends X4.b {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final AbstractC1772k0 d(i.b bVar) {
            if (bVar instanceof AbstractC1772k0) {
                return (AbstractC1772k0) bVar;
            }
            return null;
        }

        private a() {
            super(H.f16752n, new Function1() { // from class: o5.j0
                @Override // kotlin.jvm.functions.Function1
                public final Object d(Object obj) {
                    return AbstractC1772k0.a.d((i.b) obj);
                }
            });
        }
    }
}
