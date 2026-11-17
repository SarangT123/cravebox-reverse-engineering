package com.facebook.react.runtime;

import android.annotation.SuppressLint;
import com.facebook.react.uimanager.events.PointerEventHelper;
import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class BridgelessAtomicRef<T> {
    private volatile String failureMessage;
    private T initialValue;
    private volatile State state;
    private volatile T value;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public interface Provider<T> {
        T get();
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class State {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ State[] $VALUES;
        public static final State Init = new State("Init", 0);
        public static final State Creating = new State("Creating", 1);
        public static final State Success = new State("Success", 2);
        public static final State Failure = new State("Failure", 3);

        private static final /* synthetic */ State[] $values() {
            return new State[]{Init, Creating, Success, Failure};
        }

        static {
            State[] stateArr$values = $values();
            $VALUES = stateArr$values;
            $ENTRIES = Z4.a.a(stateArr$values);
        }

        private State(String str, int i6) {
        }

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public static State valueOf(String str) {
            return (State) Enum.valueOf(State.class, str);
        }

        public static State[] values() {
            return (State[]) $VALUES.clone();
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public BridgelessAtomicRef() {
        DefaultConstructorMarker defaultConstructorMarker = null;
        this(defaultConstructorMarker, 1, defaultConstructorMarker);
    }

    public final synchronized T get() {
        T t6;
        t6 = this.value;
        if (t6 == null) {
            throw new IllegalStateException("Required value was null.");
        }
        return t6;
    }

    public final synchronized T getAndReset() {
        T t6;
        t6 = get();
        reset();
        return t6;
    }

    public final T getInitialValue() {
        return this.initialValue;
    }

    public final synchronized T getNullable() {
        return this.value;
    }

    @SuppressLint({"CatchGeneralException"})
    public final T getOrCreate(Provider<T> provider) {
        boolean z6;
        T t6;
        T t7;
        kotlin.jvm.internal.m.f(provider, "provider");
        synchronized (this) {
            State state = this.state;
            State state2 = State.Success;
            if (state == state2) {
                return get();
            }
            if (this.state == State.Failure) {
                throw new RuntimeException("BridgelessAtomicRef: Failed to create object. Reason: " + this.failureMessage);
            }
            State state3 = this.state;
            State state4 = State.Creating;
            boolean z7 = false;
            if (state3 != state4) {
                this.state = state4;
                z6 = true;
            } else {
                z6 = false;
            }
            S4.v vVar = S4.v.f4429a;
            if (z6) {
                try {
                    this.value = provider.get();
                    synchronized (this) {
                        this.state = state2;
                        kotlin.jvm.internal.m.d(this, "null cannot be cast to non-null type java.lang.Object");
                        notifyAll();
                        t6 = get();
                    }
                    return t6;
                } catch (RuntimeException e6) {
                    synchronized (this) {
                        this.state = State.Failure;
                        this.failureMessage = String.valueOf(e6.getMessage());
                        kotlin.jvm.internal.m.d(this, "null cannot be cast to non-null type java.lang.Object");
                        notifyAll();
                        S4.v vVar2 = S4.v.f4429a;
                        throw new RuntimeException("BridgelessAtomicRef: Failed to create object.", e6);
                    }
                }
            }
            synchronized (this) {
                while (this.state == State.Creating) {
                    try {
                        kotlin.jvm.internal.m.d(this, "null cannot be cast to non-null type java.lang.Object");
                        wait();
                    } catch (InterruptedException unused) {
                        z7 = true;
                    }
                }
                if (z7) {
                    Thread.currentThread().interrupt();
                }
                if (this.state == State.Failure) {
                    throw new RuntimeException("BridgelessAtomicRef: Failed to create object. Reason: " + this.failureMessage);
                }
                t7 = get();
            }
            return t7;
        }
    }

    public final synchronized void reset() {
        this.value = this.initialValue;
        this.state = State.Init;
        this.failureMessage = PointerEventHelper.POINTER_TYPE_UNKNOWN;
    }

    public final void setInitialValue(T t6) {
        this.initialValue = t6;
    }

    public final void setValue(T t6) {
        this.value = t6;
    }

    public BridgelessAtomicRef(T t6) {
        this.value = t6;
        this.initialValue = this.value;
        this.state = State.Init;
        this.failureMessage = PointerEventHelper.POINTER_TYPE_UNKNOWN;
    }

    public /* synthetic */ BridgelessAtomicRef(Object obj, int i6, DefaultConstructorMarker defaultConstructorMarker) {
        this((i6 & 1) != 0 ? null : obj);
    }
}
