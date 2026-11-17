package com.bleplx;

import c0.EnumC0702c;
import com.bleplx.BlePlxModule;
import com.bleplx.adapter.a;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableType;
import com.facebook.react.bridge.WritableArray;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.devsupport.StackTraceHelper;
import com.facebook.react.module.annotations.ReactModule;
import com.facebook.react.modules.core.DeviceEventManagerModule;
import com.facebook.react.uimanager.events.PointerEventHelper;
import d0.AbstractC1352d;
import d0.InterfaceC1350b;
import d0.j0;
import d0.k0;
import e0.C1425a;
import e0.b;
import f4.p;
import h0.C1495a;
import h0.C1496b;
import h0.c;
import h0.d;
import h0.f;
import h0.g;
import i0.AbstractC1572a;
import i0.C1573b;
import io.reactivex.exceptions.UndeliverableException;
import java.lang.Thread;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import x4.InterfaceC2052d;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
@ReactModule(name = BlePlxModule.NAME)
/* loaded from: classes.dex */
public class BlePlxModule extends ReactContextBaseJavaModule {
    public static final String NAME = "BlePlx";
    private InterfaceC1350b bleAdapter;
    private final C1496b characteristicConverter;
    private final c descriptorConverter;
    private final d deviceConverter;
    private final C1495a errorConverter;
    private final ReactApplicationContext reactContext;
    private final f scanResultConverter;
    private final g serviceConverter;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class A implements d0.h0 {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ C1573b f9745a;

        A(C1573b c1573b) {
            this.f9745a = c1573b;
        }

        @Override // d0.h0
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(a aVar) {
            this.f9745a.b(BlePlxModule.this.characteristicConverter.b(aVar));
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class B implements d0.f0 {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ C1573b f9747a;

        B(C1573b c1573b) {
            this.f9747a = c1573b;
        }

        @Override // d0.f0
        public void a(C1425a c1425a) {
            this.f9747a.a(BlePlxModule.this.getErrorCode(c1425a), BlePlxModule.this.errorConverter.c(c1425a));
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class C implements d0.h0 {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ C1573b f9749a;

        C(C1573b c1573b) {
            this.f9749a = c1573b;
        }

        @Override // d0.h0
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(a aVar) {
            this.f9749a.b(BlePlxModule.this.characteristicConverter.b(aVar));
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class D implements d0.f0 {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ C1573b f9751a;

        D(C1573b c1573b) {
            this.f9751a = c1573b;
        }

        @Override // d0.f0
        public void a(C1425a c1425a) {
            this.f9751a.a(BlePlxModule.this.getErrorCode(c1425a), BlePlxModule.this.errorConverter.c(c1425a));
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class E implements d0.h0 {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ C1573b f9753a;

        E(C1573b c1573b) {
            this.f9753a = c1573b;
        }

        @Override // d0.h0
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(a aVar) {
            this.f9753a.b(BlePlxModule.this.characteristicConverter.b(aVar));
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class F implements d0.f0 {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ C1573b f9755a;

        F(C1573b c1573b) {
            this.f9755a = c1573b;
        }

        @Override // d0.f0
        public void a(C1425a c1425a) {
            this.f9755a.a(BlePlxModule.this.getErrorCode(c1425a), BlePlxModule.this.errorConverter.c(c1425a));
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class G implements d0.h0 {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ C1573b f9757a;

        G(C1573b c1573b) {
            this.f9757a = c1573b;
        }

        @Override // d0.h0
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(Void r22) {
            this.f9757a.b(null);
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class H implements d0.g0 {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f9759a;

        H(String str) {
            this.f9759a = str;
        }

        @Override // d0.g0
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(a aVar) {
            WritableArray writableArrayCreateArray = Arguments.createArray();
            writableArrayCreateArray.pushNull();
            writableArrayCreateArray.pushMap(BlePlxModule.this.characteristicConverter.b(aVar));
            writableArrayCreateArray.pushString(this.f9759a);
            BlePlxModule.this.sendEvent(EnumC0702c.ReadEvent, writableArrayCreateArray);
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class I implements d0.f0 {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ C1573b f9761a;

        I(C1573b c1573b) {
            this.f9761a = c1573b;
        }

        @Override // d0.f0
        public void a(C1425a c1425a) {
            this.f9761a.a(BlePlxModule.this.getErrorCode(c1425a), BlePlxModule.this.errorConverter.c(c1425a));
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class J implements d0.g0 {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f9763a;

        J(String str) {
            this.f9763a = str;
        }

        @Override // d0.g0
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(a aVar) {
            WritableArray writableArrayCreateArray = Arguments.createArray();
            writableArrayCreateArray.pushNull();
            writableArrayCreateArray.pushMap(BlePlxModule.this.characteristicConverter.b(aVar));
            writableArrayCreateArray.pushString(this.f9763a);
            BlePlxModule.this.sendEvent(EnumC0702c.ReadEvent, writableArrayCreateArray);
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class K implements d0.f0 {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ C1573b f9765a;

        K(C1573b c1573b) {
            this.f9765a = c1573b;
        }

        @Override // d0.f0
        public void a(C1425a c1425a) {
            this.f9765a.a(BlePlxModule.this.getErrorCode(c1425a), BlePlxModule.this.errorConverter.c(c1425a));
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class L implements d0.g0 {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f9767a;

        L(String str) {
            this.f9767a = str;
        }

        @Override // d0.g0
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(a aVar) {
            WritableArray writableArrayCreateArray = Arguments.createArray();
            writableArrayCreateArray.pushNull();
            writableArrayCreateArray.pushMap(BlePlxModule.this.characteristicConverter.b(aVar));
            writableArrayCreateArray.pushString(this.f9767a);
            BlePlxModule.this.sendEvent(EnumC0702c.ReadEvent, writableArrayCreateArray);
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class M implements d0.f0 {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ C1573b f9769a;

        M(C1573b c1573b) {
            this.f9769a = c1573b;
        }

        @Override // d0.f0
        public void a(C1425a c1425a) {
            this.f9769a.a(BlePlxModule.this.getErrorCode(c1425a), BlePlxModule.this.errorConverter.c(c1425a));
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class N implements d0.h0 {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Promise f9771a;

        N(Promise promise) {
            this.f9771a = promise;
        }

        @Override // d0.h0
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(d0.d0 d0Var) {
            this.f9771a.resolve(BlePlxModule.this.descriptorConverter.b(d0Var));
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class O implements d0.f0 {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Promise f9773a;

        O(Promise promise) {
            this.f9773a = promise;
        }

        @Override // d0.f0
        public void a(C1425a c1425a) {
            BlePlxModule.this.rejectWithBleError(this.f9773a, c1425a);
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class P implements d0.h0 {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Promise f9775a;

        P(Promise promise) {
            this.f9775a = promise;
        }

        @Override // d0.h0
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(d0.d0 d0Var) {
            this.f9775a.resolve(BlePlxModule.this.descriptorConverter.b(d0Var));
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class Q implements d0.f0 {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Promise f9777a;

        Q(Promise promise) {
            this.f9777a = promise;
        }

        @Override // d0.f0
        public void a(C1425a c1425a) {
            BlePlxModule.this.rejectWithBleError(this.f9777a, c1425a);
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class R implements d0.f0 {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ C1573b f9779a;

        R(C1573b c1573b) {
            this.f9779a = c1573b;
        }

        @Override // d0.f0
        public void a(C1425a c1425a) {
            this.f9779a.a(BlePlxModule.this.getErrorCode(c1425a), BlePlxModule.this.errorConverter.c(c1425a));
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class S implements d0.h0 {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Promise f9781a;

        S(Promise promise) {
            this.f9781a = promise;
        }

        @Override // d0.h0
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(d0.d0 d0Var) {
            this.f9781a.resolve(BlePlxModule.this.descriptorConverter.b(d0Var));
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class T implements d0.f0 {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Promise f9783a;

        T(Promise promise) {
            this.f9783a = promise;
        }

        @Override // d0.f0
        public void a(C1425a c1425a) {
            BlePlxModule.this.rejectWithBleError(this.f9783a, c1425a);
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class U implements d0.h0 {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Promise f9785a;

        U(Promise promise) {
            this.f9785a = promise;
        }

        @Override // d0.h0
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(d0.d0 d0Var) {
            this.f9785a.resolve(BlePlxModule.this.descriptorConverter.b(d0Var));
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class V implements d0.f0 {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Promise f9787a;

        V(Promise promise) {
            this.f9787a = promise;
        }

        @Override // d0.f0
        public void a(C1425a c1425a) {
            BlePlxModule.this.rejectWithBleError(this.f9787a, c1425a);
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class W implements d0.h0 {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Promise f9789a;

        W(Promise promise) {
            this.f9789a = promise;
        }

        @Override // d0.h0
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(d0.d0 d0Var) {
            this.f9789a.resolve(BlePlxModule.this.descriptorConverter.b(d0Var));
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class X implements d0.f0 {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Promise f9791a;

        X(Promise promise) {
            this.f9791a = promise;
        }

        @Override // d0.f0
        public void a(C1425a c1425a) {
            BlePlxModule.this.rejectWithBleError(this.f9791a, c1425a);
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class Y implements d0.h0 {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Promise f9793a;

        Y(Promise promise) {
            this.f9793a = promise;
        }

        @Override // d0.h0
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(d0.d0 d0Var) {
            this.f9793a.resolve(BlePlxModule.this.descriptorConverter.b(d0Var));
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class Z implements d0.f0 {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Promise f9795a;

        Z(Promise promise) {
            this.f9795a = promise;
        }

        @Override // d0.f0
        public void a(C1425a c1425a) {
            BlePlxModule.this.rejectWithBleError(this.f9795a, c1425a);
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: com.bleplx.BlePlxModule$a, reason: case insensitive filesystem */
    class C0746a implements d0.f0 {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Promise f9797a;

        C0746a(Promise promise) {
            this.f9797a = promise;
        }

        @Override // d0.f0
        public void a(C1425a c1425a) {
            BlePlxModule.this.rejectWithBleError(this.f9797a, c1425a);
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class a0 implements d0.h0 {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Promise f9799a;

        a0(Promise promise) {
            this.f9799a = promise;
        }

        @Override // d0.h0
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(d0.d0 d0Var) {
            this.f9799a.resolve(BlePlxModule.this.descriptorConverter.b(d0Var));
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: com.bleplx.BlePlxModule$b, reason: case insensitive filesystem */
    class C0747b implements d0.h0 {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Promise f9801a;

        C0747b(Promise promise) {
            this.f9801a = promise;
        }

        @Override // d0.h0
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(d0.e0[] e0VarArr) {
            WritableArray writableArrayCreateArray = Arguments.createArray();
            for (d0.e0 e0Var : e0VarArr) {
                writableArrayCreateArray.pushMap(BlePlxModule.this.deviceConverter.b(e0Var));
            }
            this.f9801a.resolve(writableArrayCreateArray);
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class b0 implements d0.f0 {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Promise f9803a;

        b0(Promise promise) {
            this.f9803a = promise;
        }

        @Override // d0.f0
        public void a(C1425a c1425a) {
            BlePlxModule.this.rejectWithBleError(this.f9803a, c1425a);
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: com.bleplx.BlePlxModule$c, reason: case insensitive filesystem */
    class C0748c implements d0.f0 {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Promise f9805a;

        C0748c(Promise promise) {
            this.f9805a = promise;
        }

        @Override // d0.f0
        public void a(C1425a c1425a) {
            BlePlxModule.this.rejectWithBleError(this.f9805a, c1425a);
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class c0 implements d0.h0 {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ C1573b f9807a;

        c0(C1573b c1573b) {
            this.f9807a = c1573b;
        }

        @Override // d0.h0
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(Void r22) {
            this.f9807a.b(null);
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: com.bleplx.BlePlxModule$d, reason: case insensitive filesystem */
    class C0749d implements d0.h0 {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ C1573b f9809a;

        C0749d(C1573b c1573b) {
            this.f9809a = c1573b;
        }

        @Override // d0.h0
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(d0.e0 e0Var) {
            this.f9809a.b(BlePlxModule.this.deviceConverter.b(e0Var));
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class d0 implements d0.h0 {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Promise f9811a;

        d0(Promise promise) {
            this.f9811a = promise;
        }

        @Override // d0.h0
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(d0.d0 d0Var) {
            this.f9811a.resolve(BlePlxModule.this.descriptorConverter.b(d0Var));
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: com.bleplx.BlePlxModule$e, reason: case insensitive filesystem */
    class C0750e implements d0.f0 {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ C1573b f9813a;

        C0750e(C1573b c1573b) {
            this.f9813a = c1573b;
        }

        @Override // d0.f0
        public void a(C1425a c1425a) {
            this.f9813a.a(BlePlxModule.this.getErrorCode(c1425a), BlePlxModule.this.errorConverter.c(c1425a));
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class e0 implements d0.f0 {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Promise f9815a;

        e0(Promise promise) {
            this.f9815a = promise;
        }

        @Override // d0.f0
        public void a(C1425a c1425a) {
            BlePlxModule.this.rejectWithBleError(this.f9815a, c1425a);
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: com.bleplx.BlePlxModule$f, reason: case insensitive filesystem */
    class C0751f implements d0.h0 {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ C1573b f9817a;

        C0751f(C1573b c1573b) {
            this.f9817a = c1573b;
        }

        @Override // d0.h0
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(d0.e0 e0Var) {
            this.f9817a.b(BlePlxModule.this.deviceConverter.b(e0Var));
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class f0 implements d0.f0 {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ C1573b f9819a;

        f0(C1573b c1573b) {
            this.f9819a = c1573b;
        }

        @Override // d0.f0
        public void a(C1425a c1425a) {
            this.f9819a.a(BlePlxModule.this.getErrorCode(c1425a), BlePlxModule.this.errorConverter.c(c1425a));
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: com.bleplx.BlePlxModule$g, reason: case insensitive filesystem */
    class C0752g implements d0.f0 {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ C1573b f9821a;

        C0752g(C1573b c1573b) {
            this.f9821a = c1573b;
        }

        @Override // d0.f0
        public void a(C1425a c1425a) {
            this.f9821a.a(BlePlxModule.this.getErrorCode(c1425a), BlePlxModule.this.errorConverter.c(c1425a));
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class g0 implements d0.g0 {
        g0() {
        }

        @Override // d0.g0
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(j0 j0Var) {
            BlePlxModule blePlxModule = BlePlxModule.this;
            blePlxModule.sendEvent(EnumC0702c.ScanEvent, blePlxModule.scanResultConverter.a(j0Var));
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: com.bleplx.BlePlxModule$h, reason: case insensitive filesystem */
    class C0753h implements d0.h0 {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ C1573b f9824a;

        C0753h(C1573b c1573b) {
            this.f9824a = c1573b;
        }

        @Override // d0.h0
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(d0.e0 e0Var) {
            this.f9824a.b(BlePlxModule.this.deviceConverter.b(e0Var));
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class h0 implements d0.f0 {
        h0() {
        }

        @Override // d0.f0
        public void a(C1425a c1425a) {
            BlePlxModule blePlxModule = BlePlxModule.this;
            blePlxModule.sendEvent(EnumC0702c.ScanEvent, blePlxModule.errorConverter.b(c1425a));
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: com.bleplx.BlePlxModule$i, reason: case insensitive filesystem */
    class C0754i implements d0.f0 {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ C1573b f9827a;

        C0754i(C1573b c1573b) {
            this.f9827a = c1573b;
        }

        @Override // d0.f0
        public void a(C1425a c1425a) {
            this.f9827a.a(BlePlxModule.this.getErrorCode(c1425a), BlePlxModule.this.errorConverter.c(c1425a));
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class i0 implements d0.h0 {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Promise f9829a;

        i0(Promise promise) {
            this.f9829a = promise;
        }

        @Override // d0.h0
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(d0.e0[] e0VarArr) {
            WritableArray writableArrayCreateArray = Arguments.createArray();
            for (d0.e0 e0Var : e0VarArr) {
                writableArrayCreateArray.pushMap(BlePlxModule.this.deviceConverter.b(e0Var));
            }
            this.f9829a.resolve(writableArrayCreateArray);
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: com.bleplx.BlePlxModule$j, reason: case insensitive filesystem */
    class C0755j implements d0.h0 {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ C1573b f9831a;

        C0755j(C1573b c1573b) {
            this.f9831a = c1573b;
        }

        @Override // d0.h0
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(d0.e0 e0Var) {
            this.f9831a.b(BlePlxModule.this.deviceConverter.b(e0Var));
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: com.bleplx.BlePlxModule$k, reason: case insensitive filesystem */
    class C0756k implements d0.g0 {
        C0756k() {
        }

        @Override // d0.g0
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(String str) {
            BlePlxModule.this.sendEvent(EnumC0702c.StateChangeEvent, str);
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: com.bleplx.BlePlxModule$l, reason: case insensitive filesystem */
    class C0757l implements d0.g0 {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f9834a;

        C0757l(String str) {
            this.f9834a = str;
        }

        @Override // d0.g0
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(d0.c0 c0Var) {
            if (c0Var == d0.c0.DISCONNECTED) {
                WritableArray writableArrayCreateArray = Arguments.createArray();
                writableArrayCreateArray.pushNull();
                WritableMap writableMapCreateMap = Arguments.createMap();
                writableMapCreateMap.putString(StackTraceHelper.ID_KEY, this.f9834a);
                writableArrayCreateArray.pushMap(writableMapCreateMap);
                BlePlxModule.this.sendEvent(EnumC0702c.DisconnectionEvent, writableArrayCreateArray);
            }
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: com.bleplx.BlePlxModule$m, reason: case insensitive filesystem */
    class C0758m implements d0.f0 {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ C1573b f9836a;

        C0758m(C1573b c1573b) {
            this.f9836a = c1573b;
        }

        @Override // d0.f0
        public void a(C1425a c1425a) {
            this.f9836a.a(BlePlxModule.this.getErrorCode(c1425a), BlePlxModule.this.errorConverter.c(c1425a));
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: com.bleplx.BlePlxModule$n, reason: case insensitive filesystem */
    class C0759n implements d0.h0 {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ C1573b f9838a;

        C0759n(C1573b c1573b) {
            this.f9838a = c1573b;
        }

        @Override // d0.h0
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(d0.e0 e0Var) {
            this.f9838a.b(BlePlxModule.this.deviceConverter.b(e0Var));
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: com.bleplx.BlePlxModule$o, reason: case insensitive filesystem */
    class C0760o implements d0.f0 {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ C1573b f9840a;

        C0760o(C1573b c1573b) {
            this.f9840a = c1573b;
        }

        @Override // d0.f0
        public void a(C1425a c1425a) {
            this.f9840a.a(BlePlxModule.this.getErrorCode(c1425a), BlePlxModule.this.errorConverter.c(c1425a));
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: com.bleplx.BlePlxModule$p, reason: case insensitive filesystem */
    class C0761p implements d0.h0 {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Promise f9842a;

        C0761p(Promise promise) {
            this.f9842a = promise;
        }

        @Override // d0.h0
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(Boolean bool) {
            this.f9842a.resolve(bool);
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: com.bleplx.BlePlxModule$q, reason: case insensitive filesystem */
    class C0762q implements d0.f0 {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Promise f9844a;

        C0762q(Promise promise) {
            this.f9844a = promise;
        }

        @Override // d0.f0
        public void a(C1425a c1425a) {
            BlePlxModule.this.rejectWithBleError(this.f9844a, c1425a);
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: com.bleplx.BlePlxModule$r, reason: case insensitive filesystem */
    class C0763r implements d0.h0 {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ C1573b f9846a;

        C0763r(C1573b c1573b) {
            this.f9846a = c1573b;
        }

        @Override // d0.h0
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(d0.e0 e0Var) {
            this.f9846a.b(BlePlxModule.this.deviceConverter.b(e0Var));
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: com.bleplx.BlePlxModule$s, reason: case insensitive filesystem */
    class C0764s implements d0.f0 {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ C1573b f9848a;

        C0764s(C1573b c1573b) {
            this.f9848a = c1573b;
        }

        @Override // d0.f0
        public void a(C1425a c1425a) {
            this.f9848a.a(BlePlxModule.this.getErrorCode(c1425a), BlePlxModule.this.errorConverter.c(c1425a));
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: com.bleplx.BlePlxModule$t, reason: case insensitive filesystem */
    class C0765t implements d0.h0 {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ C1573b f9850a;

        C0765t(C1573b c1573b) {
            this.f9850a = c1573b;
        }

        @Override // d0.h0
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(a aVar) {
            this.f9850a.b(BlePlxModule.this.characteristicConverter.b(aVar));
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: com.bleplx.BlePlxModule$u, reason: case insensitive filesystem */
    class C0766u implements d0.f0 {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ C1573b f9852a;

        C0766u(C1573b c1573b) {
            this.f9852a = c1573b;
        }

        @Override // d0.f0
        public void a(C1425a c1425a) {
            this.f9852a.a(BlePlxModule.this.getErrorCode(c1425a), BlePlxModule.this.errorConverter.c(c1425a));
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: com.bleplx.BlePlxModule$v, reason: case insensitive filesystem */
    class C0767v implements d0.g0 {
        C0767v() {
        }

        @Override // d0.g0
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(Integer num) {
            BlePlxModule.this.sendEvent(EnumC0702c.RestoreStateEvent, null);
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: com.bleplx.BlePlxModule$w, reason: case insensitive filesystem */
    class C0768w implements d0.h0 {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ C1573b f9855a;

        C0768w(C1573b c1573b) {
            this.f9855a = c1573b;
        }

        @Override // d0.h0
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(a aVar) {
            this.f9855a.b(BlePlxModule.this.characteristicConverter.b(aVar));
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: com.bleplx.BlePlxModule$x, reason: case insensitive filesystem */
    class C0769x implements d0.f0 {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ C1573b f9857a;

        C0769x(C1573b c1573b) {
            this.f9857a = c1573b;
        }

        @Override // d0.f0
        public void a(C1425a c1425a) {
            this.f9857a.a(BlePlxModule.this.getErrorCode(c1425a), BlePlxModule.this.errorConverter.c(c1425a));
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: com.bleplx.BlePlxModule$y, reason: case insensitive filesystem */
    class C0770y implements d0.h0 {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ C1573b f9859a;

        C0770y(C1573b c1573b) {
            this.f9859a = c1573b;
        }

        @Override // d0.h0
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(a aVar) {
            this.f9859a.b(BlePlxModule.this.characteristicConverter.b(aVar));
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: com.bleplx.BlePlxModule$z, reason: case insensitive filesystem */
    class C0771z implements d0.f0 {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ C1573b f9861a;

        C0771z(C1573b c1573b) {
            this.f9861a = c1573b;
        }

        @Override // d0.f0
        public void a(C1425a c1425a) {
            this.f9861a.a(BlePlxModule.this.getErrorCode(c1425a), BlePlxModule.this.errorConverter.c(c1425a));
        }
    }

    public BlePlxModule(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
        this.errorConverter = new C1495a();
        this.scanResultConverter = new f();
        this.deviceConverter = new d();
        this.characteristicConverter = new C1496b();
        this.descriptorConverter = new c();
        this.serviceConverter = new g();
        this.reactContext = reactApplicationContext;
        P4.a.y(new InterfaceC2052d() { // from class: c0.a
            @Override // x4.InterfaceC2052d
            public final void accept(Object obj) {
                BlePlxModule.a((Throwable) obj);
            }
        });
    }

    public static /* synthetic */ void a(Throwable th) {
        if (th instanceof UndeliverableException) {
            p.d("Handle all unhandled exceptions from RxJava: " + th.getMessage(), new Object[0]);
            return;
        }
        Thread threadCurrentThread = Thread.currentThread();
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler = threadCurrentThread.getUncaughtExceptionHandler();
        if (uncaughtExceptionHandler != null) {
            uncaughtExceptionHandler.uncaughtException(threadCurrentThread, th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String getErrorCode(C1425a c1425a) {
        b bVar;
        return (c1425a == null || (bVar = c1425a.f15203m) == null) ? "UNKNOWN_ERROR" : bVar.name();
    }

    private boolean isRequestPossibleHandler(String str, Promise promise) {
        if (this.bleAdapter != null) {
            return true;
        }
        rejectWithBleError(promise, new C1425a(b.BluetoothManagerDestroyed, String.format("BleManager cannot call the %s function because BleManager has been destroyed", str), null));
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void rejectWithBleError(Promise promise, C1425a c1425a) {
        String strC = this.errorConverter.c(c1425a);
        String errorCode = getErrorCode(c1425a);
        if (strC == null) {
            strC = PointerEventHelper.POINTER_TYPE_UNKNOWN;
        }
        promise.reject(errorCode, strC);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sendEvent(EnumC0702c enumC0702c, Object obj) {
        ((DeviceEventManagerModule.RCTDeviceEventEmitter) getReactApplicationContext().getJSModule(DeviceEventManagerModule.RCTDeviceEventEmitter.class)).emit(enumC0702c.f9531m, obj);
    }

    @ReactMethod
    public void cancelDeviceConnection(String str, Promise promise) {
        if (isRequestPossibleHandler("cancelDeviceConnection", promise)) {
            C1573b c1573b = new C1573b(promise);
            this.bleAdapter.cancelDeviceConnection(str, new C0759n(c1573b), new C0760o(c1573b));
        }
    }

    @ReactMethod
    public void cancelTransaction(String str, Promise promise) {
        if (isRequestPossibleHandler("cancelTransaction", promise)) {
            this.bleAdapter.cancelTransaction(str);
            promise.resolve(null);
        }
    }

    @ReactMethod
    public void characteristicsForDevice(String str, String str2, Promise promise) {
        if (isRequestPossibleHandler("characteristicsForDevice", promise)) {
            try {
                List characteristicsForDevice = this.bleAdapter.getCharacteristicsForDevice(str, str2);
                WritableArray writableArrayCreateArray = Arguments.createArray();
                Iterator it = characteristicsForDevice.iterator();
                while (it.hasNext()) {
                    writableArrayCreateArray.pushMap(this.characteristicConverter.b((a) it.next()));
                }
                promise.resolve(writableArrayCreateArray);
            } catch (C1425a e6) {
                rejectWithBleError(promise, e6);
            }
        }
    }

    @ReactMethod
    public void characteristicsForService(int i6, Promise promise) {
        if (isRequestPossibleHandler("characteristicsForService", promise)) {
            try {
                List characteristicsForService = this.bleAdapter.getCharacteristicsForService(i6);
                WritableArray writableArrayCreateArray = Arguments.createArray();
                Iterator it = characteristicsForService.iterator();
                while (it.hasNext()) {
                    writableArrayCreateArray.pushMap(this.characteristicConverter.b((a) it.next()));
                }
                promise.resolve(writableArrayCreateArray);
            } catch (C1425a e6) {
                rejectWithBleError(promise, e6);
            }
        }
    }

    @ReactMethod
    public void connectToDevice(String str, ReadableMap readableMap, Promise promise) {
        Integer num;
        d0.i0 i0Var;
        int i6;
        int i7;
        if (isRequestPossibleHandler("connectToDevice", promise)) {
            C1573b c1573b = new C1573b(promise);
            boolean z6 = false;
            i = 0;
            int i8 = 0;
            if (readableMap != null) {
                boolean z7 = (readableMap.hasKey("autoConnect") && readableMap.getType("autoConnect") == ReadableType.Boolean) ? readableMap.getBoolean("autoConnect") : false;
                int i9 = (readableMap.hasKey("requestMTU") && readableMap.getType("requestMTU") == ReadableType.Number) ? readableMap.getInt("requestMTU") : 0;
                d0.i0 i0VarI = (readableMap.hasKey("refreshGatt") && readableMap.getType("refreshGatt") == ReadableType.String) ? d0.i0.i(readableMap.getString("refreshGatt")) : null;
                Integer numValueOf = (readableMap.hasKey("timeout") && readableMap.getType("timeout") == ReadableType.Number) ? Integer.valueOf(readableMap.getInt("timeout")) : null;
                if (readableMap.hasKey("connectionPriority") && readableMap.getType("connectionPriority") == ReadableType.Number) {
                    i8 = readableMap.getInt("connectionPriority");
                }
                i7 = i8;
                z6 = z7;
                num = numValueOf;
                i0Var = i0VarI;
                i6 = i9;
            } else {
                num = null;
                i0Var = null;
                i6 = 0;
                i7 = 0;
            }
            this.bleAdapter.connectToDevice(str, new d0.b0(Boolean.valueOf(z6), i6, i0Var, num != null ? Long.valueOf(num.longValue()) : null, i7), new C0755j(c1573b), new C0757l(str), new C0758m(c1573b));
        }
    }

    @ReactMethod
    public void connectedDevices(ReadableArray readableArray, Promise promise) {
        if (isRequestPossibleHandler("connectedDevices", promise)) {
            this.bleAdapter.getConnectedDevices(AbstractC1572a.b(readableArray), new C0747b(promise), new C0748c(promise));
        }
    }

    @ReactMethod
    public void createClient(String str) {
        InterfaceC1350b interfaceC1350bA = AbstractC1352d.a(this.reactContext);
        this.bleAdapter = interfaceC1350bA;
        interfaceC1350bA.createClient(str, new C0756k(), new C0767v());
    }

    @ReactMethod
    public void descriptorsForCharacteristic(int i6, Promise promise) {
        if (isRequestPossibleHandler("descriptorsForCharacteristic", promise)) {
            try {
                List listDescriptorsForCharacteristic = this.bleAdapter.descriptorsForCharacteristic(i6);
                WritableArray writableArrayCreateArray = Arguments.createArray();
                Iterator it = listDescriptorsForCharacteristic.iterator();
                while (it.hasNext()) {
                    writableArrayCreateArray.pushMap(this.descriptorConverter.b((d0.d0) it.next()));
                }
                promise.resolve(writableArrayCreateArray);
            } catch (C1425a e6) {
                rejectWithBleError(promise, e6);
            }
        }
    }

    @ReactMethod
    public void descriptorsForDevice(String str, String str2, String str3, Promise promise) {
        if (isRequestPossibleHandler("descriptorsForDevice", promise)) {
            try {
                List listDescriptorsForDevice = this.bleAdapter.descriptorsForDevice(str, str2, str3);
                WritableArray writableArrayCreateArray = Arguments.createArray();
                Iterator it = listDescriptorsForDevice.iterator();
                while (it.hasNext()) {
                    writableArrayCreateArray.pushMap(this.descriptorConverter.b((d0.d0) it.next()));
                }
                promise.resolve(writableArrayCreateArray);
            } catch (C1425a e6) {
                rejectWithBleError(promise, e6);
            }
        }
    }

    @ReactMethod
    public void descriptorsForService(int i6, String str, Promise promise) {
        if (isRequestPossibleHandler("descriptorsForService", promise)) {
            try {
                List listDescriptorsForService = this.bleAdapter.descriptorsForService(i6, str);
                WritableArray writableArrayCreateArray = Arguments.createArray();
                Iterator it = listDescriptorsForService.iterator();
                while (it.hasNext()) {
                    writableArrayCreateArray.pushMap(this.descriptorConverter.b((d0.d0) it.next()));
                }
                promise.resolve(writableArrayCreateArray);
            } catch (C1425a e6) {
                rejectWithBleError(promise, e6);
            }
        }
    }

    @ReactMethod
    public void destroyClient(Promise promise) {
        if (isRequestPossibleHandler("destroyClient", promise)) {
            this.bleAdapter.destroyClient();
            this.bleAdapter = null;
            promise.resolve(null);
        }
    }

    @ReactMethod
    public void devices(ReadableArray readableArray, Promise promise) {
        if (isRequestPossibleHandler("devices", promise)) {
            this.bleAdapter.getKnownDevices(AbstractC1572a.b(readableArray), new i0(promise), new C0746a(promise));
        }
    }

    @ReactMethod
    public void disable(String str, Promise promise) {
        if (isRequestPossibleHandler("disable", promise)) {
            C1573b c1573b = new C1573b(promise);
            this.bleAdapter.disable(str, new c0(c1573b), new f0(c1573b));
        }
    }

    @ReactMethod
    public void discoverAllServicesAndCharacteristicsForDevice(String str, String str2, Promise promise) {
        if (isRequestPossibleHandler("discoverAllServicesAndCharacteristicsForDevice", promise)) {
            C1573b c1573b = new C1573b(promise);
            this.bleAdapter.discoverAllServicesAndCharacteristicsForDevice(str, str2, new C0763r(c1573b), new C0764s(c1573b));
        }
    }

    @ReactMethod
    public void enable(String str, Promise promise) {
        if (isRequestPossibleHandler("enable", promise)) {
            C1573b c1573b = new C1573b(promise);
            this.bleAdapter.enable(str, new G(c1573b), new R(c1573b));
        }
    }

    @Override // com.facebook.react.bridge.BaseJavaModule
    public Map<String, Object> getConstants() {
        HashMap map = new HashMap();
        for (EnumC0702c enumC0702c : EnumC0702c.values()) {
            String str = enumC0702c.f9531m;
            map.put(str, str);
        }
        return map;
    }

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return NAME;
    }

    @ReactMethod
    public void isDeviceConnected(String str, Promise promise) {
        if (isRequestPossibleHandler("isDeviceConnected", promise)) {
            this.bleAdapter.isDeviceConnected(str, new C0761p(promise), new C0762q(promise));
        }
    }

    @ReactMethod
    public void logLevel(Promise promise) {
        if (isRequestPossibleHandler("logLevel", promise)) {
            promise.resolve(this.bleAdapter.getLogLevel());
        }
    }

    @ReactMethod
    public void monitorCharacteristic(int i6, String str, String str2, Promise promise) {
        if (isRequestPossibleHandler("monitorCharacteristic", promise)) {
            this.bleAdapter.monitorCharacteristic(i6, str, str2, new L(str), new M(new C1573b(promise)));
        }
    }

    @ReactMethod
    public void monitorCharacteristicForDevice(String str, String str2, String str3, String str4, String str5, Promise promise) {
        if (isRequestPossibleHandler("monitorCharacteristicForDevice", promise)) {
            this.bleAdapter.monitorCharacteristicForDevice(str, str2, str3, str4, str5, new H(str4), new I(new C1573b(promise)));
        }
    }

    @ReactMethod
    public void monitorCharacteristicForService(int i6, String str, String str2, String str3, Promise promise) {
        if (isRequestPossibleHandler("monitorCharacteristicForService", promise)) {
            this.bleAdapter.monitorCharacteristicForService(i6, str, str2, str3, new J(str2), new K(new C1573b(promise)));
        }
    }

    @ReactMethod
    public void readCharacteristic(int i6, String str, Promise promise) {
        if (isRequestPossibleHandler("readCharacteristic", promise)) {
            C1573b c1573b = new C1573b(promise);
            this.bleAdapter.readCharacteristic(i6, str, new E(c1573b), new F(c1573b));
        }
    }

    @ReactMethod
    public void readCharacteristicForDevice(String str, String str2, String str3, String str4, Promise promise) {
        if (isRequestPossibleHandler("readCharacteristicForDevice", promise)) {
            C1573b c1573b = new C1573b(promise);
            this.bleAdapter.readCharacteristicForDevice(str, str2, str3, str4, new A(c1573b), new B(c1573b));
        }
    }

    @ReactMethod
    public void readCharacteristicForService(int i6, String str, String str2, Promise promise) {
        if (isRequestPossibleHandler("readCharacteristicForService", promise)) {
            C1573b c1573b = new C1573b(promise);
            this.bleAdapter.readCharacteristicForService(i6, str, str2, new C(c1573b), new D(c1573b));
        }
    }

    @ReactMethod
    public void readDescriptor(int i6, String str, Promise promise) {
        if (isRequestPossibleHandler("readDescriptor", promise)) {
            this.bleAdapter.readDescriptor(i6, str, new U(promise), new V(promise));
        }
    }

    @ReactMethod
    public void readDescriptorForCharacteristic(int i6, String str, String str2, Promise promise) {
        if (isRequestPossibleHandler("readDescriptorForCharacteristic", promise)) {
            this.bleAdapter.readDescriptorForCharacteristic(i6, str, str2, new S(promise), new T(promise));
        }
    }

    @ReactMethod
    public void readDescriptorForDevice(String str, String str2, String str3, String str4, String str5, Promise promise) {
        if (isRequestPossibleHandler("readDescriptorForDevice", promise)) {
            this.bleAdapter.readDescriptorForDevice(str, str2, str3, str4, str5, new N(promise), new O(promise));
        }
    }

    @ReactMethod
    public void readDescriptorForService(int i6, String str, String str2, String str3, Promise promise) {
        if (isRequestPossibleHandler("readDescriptorForService", promise)) {
            this.bleAdapter.readDescriptorForService(i6, str, str2, str3, new P(promise), new Q(promise));
        }
    }

    @ReactMethod
    public void readRSSIForDevice(String str, String str2, Promise promise) {
        if (isRequestPossibleHandler("readRSSIForDevice", promise)) {
            C1573b c1573b = new C1573b(promise);
            this.bleAdapter.readRSSIForDevice(str, str2, new C0753h(c1573b), new C0754i(c1573b));
        }
    }

    @ReactMethod
    public void requestConnectionPriorityForDevice(String str, int i6, String str2, Promise promise) {
        if (isRequestPossibleHandler("requestConnectionPriorityForDevice", promise)) {
            C1573b c1573b = new C1573b(promise);
            this.bleAdapter.requestConnectionPriorityForDevice(str, i6, str2, new C0749d(c1573b), new C0750e(c1573b));
        }
    }

    @ReactMethod
    public void requestMTUForDevice(String str, int i6, String str2, Promise promise) {
        if (isRequestPossibleHandler("requestMTUForDevice", promise)) {
            C1573b c1573b = new C1573b(promise);
            this.bleAdapter.requestMTUForDevice(str, i6, str2, new C0751f(c1573b), new C0752g(c1573b));
        }
    }

    @ReactMethod
    public void servicesForDevice(String str, Promise promise) {
        if (isRequestPossibleHandler("servicesForDevice", promise)) {
            try {
                List servicesForDevice = this.bleAdapter.getServicesForDevice(str);
                WritableArray writableArrayCreateArray = Arguments.createArray();
                Iterator it = servicesForDevice.iterator();
                while (it.hasNext()) {
                    writableArrayCreateArray.pushMap(this.serviceConverter.b((k0) it.next()));
                }
                promise.resolve(writableArrayCreateArray);
            } catch (C1425a e6) {
                rejectWithBleError(promise, e6);
            }
        }
    }

    @ReactMethod
    public void setLogLevel(String str, Promise promise) {
        if (isRequestPossibleHandler("setLogLevel", promise)) {
            this.bleAdapter.setLogLevel(str);
            promise.resolve(this.bleAdapter.getLogLevel());
        }
    }

    @ReactMethod
    public void startDeviceScan(ReadableArray readableArray, ReadableMap readableMap, Promise promise) {
        int i6;
        boolean z6;
        int i7;
        if (isRequestPossibleHandler("startDeviceScan", promise)) {
            boolean z7 = true;
            int i8 = 0;
            if (readableMap != null) {
                if (readableMap.hasKey("scanMode") && readableMap.getType("scanMode") == ReadableType.Number) {
                    i8 = readableMap.getInt("scanMode");
                }
                int i9 = (readableMap.hasKey("callbackType") && readableMap.getType("callbackType") == ReadableType.Number) ? readableMap.getInt("callbackType") : 1;
                if (readableMap.hasKey("legacyScan") && readableMap.getType("legacyScan") == ReadableType.Boolean) {
                    z7 = readableMap.getBoolean("legacyScan");
                }
                z6 = z7;
                i7 = i8;
                i6 = i9;
            } else {
                i6 = 1;
                z6 = true;
                i7 = 0;
            }
            this.bleAdapter.startDeviceScan(readableArray != null ? AbstractC1572a.b(readableArray) : null, i7, i6, z6, new g0(), new h0());
            promise.resolve(null);
        }
    }

    @ReactMethod
    public void state(Promise promise) {
        if (isRequestPossibleHandler("state", promise)) {
            promise.resolve(this.bleAdapter.getCurrentState());
        }
    }

    @ReactMethod
    public void stopDeviceScan(Promise promise) {
        if (isRequestPossibleHandler("stopDeviceScan", promise)) {
            this.bleAdapter.stopDeviceScan();
            promise.resolve(null);
        }
    }

    @ReactMethod
    public void writeCharacteristic(int i6, String str, Boolean bool, String str2, Promise promise) {
        if (isRequestPossibleHandler("writeCharacteristic", promise)) {
            C1573b c1573b = new C1573b(promise);
            this.bleAdapter.writeCharacteristic(i6, str, bool.booleanValue(), str2, new C0770y(c1573b), new C0771z(c1573b));
        }
    }

    @ReactMethod
    public void writeCharacteristicForDevice(String str, String str2, String str3, String str4, Boolean bool, String str5, Promise promise) {
        if (isRequestPossibleHandler("writeCharacteristicForDevice", promise)) {
            C1573b c1573b = new C1573b(promise);
            this.bleAdapter.writeCharacteristicForDevice(str, str2, str3, str4, bool.booleanValue(), str5, new C0765t(c1573b), new C0766u(c1573b));
        }
    }

    @ReactMethod
    public void writeCharacteristicForService(int i6, String str, String str2, Boolean bool, String str3, Promise promise) {
        if (isRequestPossibleHandler("writeCharacteristicForService", promise)) {
            C1573b c1573b = new C1573b(promise);
            this.bleAdapter.writeCharacteristicForService(i6, str, str2, bool.booleanValue(), str3, new C0768w(c1573b), new C0769x(c1573b));
        }
    }

    @ReactMethod
    public void writeDescriptor(int i6, String str, String str2, Promise promise) {
        if (isRequestPossibleHandler("writeDescriptor", promise)) {
            this.bleAdapter.writeDescriptor(i6, str, str2, new d0(promise), new e0(promise));
        }
    }

    @ReactMethod
    public void writeDescriptorForCharacteristic(int i6, String str, String str2, String str3, Promise promise) {
        if (isRequestPossibleHandler("writeDescriptorForCharacteristic", promise)) {
            this.bleAdapter.writeDescriptorForCharacteristic(i6, str, str2, str3, new a0(promise), new b0(promise));
        }
    }

    @ReactMethod
    public void writeDescriptorForDevice(String str, String str2, String str3, String str4, String str5, String str6, Promise promise) {
        if (isRequestPossibleHandler("writeDescriptorForDevice", promise)) {
            this.bleAdapter.writeDescriptorForDevice(str, str2, str3, str4, str5, str6, new W(promise), new X(promise));
        }
    }

    @ReactMethod
    public void writeDescriptorForService(int i6, String str, String str2, String str3, String str4, Promise promise) {
        if (isRequestPossibleHandler("writeDescriptorForService", promise)) {
            this.bleAdapter.writeDescriptorForService(i6, str, str2, str3, str4, new Y(promise), new Z(promise));
        }
    }

    @ReactMethod
    public void addListener(String str) {
    }

    @ReactMethod
    public void removeListeners(int i6) {
    }
}
