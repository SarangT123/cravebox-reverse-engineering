package com.th3rdwave.safeareacontext;

import S4.v;
import android.content.Context;
import android.util.Log;
import android.view.View;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.uimanager.StateWrapper;
import com.facebook.react.uimanager.UIManagerModule;
import com.facebook.react.views.view.ReactViewGroup;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.jvm.internal.x;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class k extends ReactViewGroup implements ViewTreeObserver.OnPreDrawListener {

    /* renamed from: m, reason: collision with root package name */
    private o f14347m;

    /* renamed from: n, reason: collision with root package name */
    private a f14348n;

    /* renamed from: o, reason: collision with root package name */
    private m f14349o;

    /* renamed from: p, reason: collision with root package name */
    private View f14350p;

    /* renamed from: q, reason: collision with root package name */
    private StateWrapper f14351q;

    public k(Context context) {
        super(context);
        this.f14347m = o.f14364m;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final View d() {
        for (ViewParent parent = getParent(); parent != 0; parent = parent.getParent()) {
            if (parent instanceof f) {
                return (View) parent;
            }
        }
        return this;
    }

    private final boolean e() {
        a aVarE;
        View view = this.f14350p;
        if (view == null || (aVarE = h.e(view)) == null || kotlin.jvm.internal.m.b(this.f14348n, aVarE)) {
            return false;
        }
        this.f14348n = aVarE;
        f();
        return true;
    }

    private final void f() {
        a aVar = this.f14348n;
        if (aVar != null) {
            m mVar = this.f14349o;
            if (mVar == null) {
                l lVar = l.f14353n;
                mVar = new m(lVar, lVar, lVar, lVar);
            }
            StateWrapper stateWrapper = getStateWrapper();
            if (stateWrapper != null) {
                WritableMap writableMapCreateMap = Arguments.createMap();
                writableMapCreateMap.putMap("insets", q.b(aVar));
                stateWrapper.updateState(writableMapCreateMap);
                return;
            }
            n nVar = new n(aVar, this.f14347m, mVar);
            ReactContext reactContextA = r.a(this);
            final UIManagerModule uIManagerModule = (UIManagerModule) reactContextA.getNativeModule(UIManagerModule.class);
            if (uIManagerModule != null) {
                uIManagerModule.setViewLocalData(getId(), nVar);
                reactContextA.runOnNativeModulesQueueThread(new Runnable() { // from class: com.th3rdwave.safeareacontext.i
                    @Override // java.lang.Runnable
                    public final void run() {
                        k.g(uIManagerModule);
                    }
                });
                h();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void g(UIManagerModule uIManagerModule) {
        uIManagerModule.getUIImplementation().dispatchViewUpdates(-1);
    }

    private final void h() {
        final x xVar = new x();
        final ReentrantLock reentrantLock = new ReentrantLock();
        final Condition conditionNewCondition = reentrantLock.newCondition();
        long jNanoTime = System.nanoTime();
        r.a(this).runOnNativeModulesQueueThread(new Runnable() { // from class: com.th3rdwave.safeareacontext.j
            @Override // java.lang.Runnable
            public final void run() {
                k.i(reentrantLock, xVar, conditionNewCondition);
            }
        });
        reentrantLock.lock();
        long jNanoTime2 = 0;
        while (!xVar.f16178m && jNanoTime2 < 500000000) {
            try {
                try {
                    conditionNewCondition.awaitNanos(500000000L);
                } catch (InterruptedException unused) {
                    xVar.f16178m = true;
                }
                jNanoTime2 += System.nanoTime() - jNanoTime;
            } catch (Throwable th) {
                reentrantLock.unlock();
                throw th;
            }
        }
        v vVar = v.f4429a;
        reentrantLock.unlock();
        if (jNanoTime2 >= 500000000) {
            Log.w("SafeAreaView", "Timed out waiting for layout.");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void i(ReentrantLock reentrantLock, x xVar, Condition condition) {
        reentrantLock.lock();
        try {
            if (!xVar.f16178m) {
                xVar.f16178m = true;
                condition.signal();
            }
            v vVar = v.f4429a;
            reentrantLock.unlock();
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    public final StateWrapper getStateWrapper() {
        return this.f14351q;
    }

    @Override // com.facebook.react.views.view.ReactViewGroup, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        ViewTreeObserver viewTreeObserver;
        super.onAttachedToWindow();
        View viewD = d();
        this.f14350p = viewD;
        if (viewD != null && (viewTreeObserver = viewD.getViewTreeObserver()) != null) {
            viewTreeObserver.addOnPreDrawListener(this);
        }
        e();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        ViewTreeObserver viewTreeObserver;
        super.onDetachedFromWindow();
        View view = this.f14350p;
        if (view != null && (viewTreeObserver = view.getViewTreeObserver()) != null) {
            viewTreeObserver.removeOnPreDrawListener(this);
        }
        this.f14350p = null;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public boolean onPreDraw() {
        boolean zE = e();
        if (zE) {
            requestLayout();
        }
        return !zE;
    }

    public final void setEdges(m edges) {
        kotlin.jvm.internal.m.f(edges, "edges");
        this.f14349o = edges;
        f();
    }

    public final void setMode(o mode) {
        kotlin.jvm.internal.m.f(mode, "mode");
        this.f14347m = mode;
        f();
    }

    public final void setStateWrapper(StateWrapper stateWrapper) {
        this.f14351q = stateWrapper;
    }
}
