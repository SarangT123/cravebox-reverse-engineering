package androidx.activity;

import g5.InterfaceC1490a;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class m {
    private final CopyOnWriteArrayList<a> cancellables = new CopyOnWriteArrayList<>();
    private InterfaceC1490a enabledChangedCallback;
    private boolean isEnabled;

    public m(boolean z6) {
        this.isEnabled = z6;
    }

    public final void addCancellable(a cancellable) {
        kotlin.jvm.internal.m.f(cancellable, "cancellable");
        this.cancellables.add(cancellable);
    }

    public final InterfaceC1490a getEnabledChangedCallback$activity_release() {
        return this.enabledChangedCallback;
    }

    public abstract void handleOnBackPressed();

    public final boolean isEnabled() {
        return this.isEnabled;
    }

    public final void remove() {
        Iterator<T> it = this.cancellables.iterator();
        while (it.hasNext()) {
            ((a) it.next()).cancel();
        }
    }

    public final void removeCancellable(a cancellable) {
        kotlin.jvm.internal.m.f(cancellable, "cancellable");
        this.cancellables.remove(cancellable);
    }

    public final void setEnabled(boolean z6) {
        this.isEnabled = z6;
        InterfaceC1490a interfaceC1490a = this.enabledChangedCallback;
        if (interfaceC1490a != null) {
            interfaceC1490a.invoke();
        }
    }

    public final void setEnabledChangedCallback$activity_release(InterfaceC1490a interfaceC1490a) {
        this.enabledChangedCallback = interfaceC1490a;
    }
}
