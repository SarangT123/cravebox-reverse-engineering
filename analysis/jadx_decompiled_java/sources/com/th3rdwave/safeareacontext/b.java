package com.th3rdwave.safeareacontext;

import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.uimanager.events.Event;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class b extends Event {

    /* renamed from: c, reason: collision with root package name */
    public static final a f14332c = new a(null);

    /* renamed from: a, reason: collision with root package name */
    private final com.th3rdwave.safeareacontext.a f14333a;

    /* renamed from: b, reason: collision with root package name */
    private final c f14334b;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(int i6, int i7, com.th3rdwave.safeareacontext.a mInsets, c mFrame) {
        super(i6, i7);
        kotlin.jvm.internal.m.f(mInsets, "mInsets");
        kotlin.jvm.internal.m.f(mFrame, "mFrame");
        this.f14333a = mInsets;
        this.f14334b = mFrame;
    }

    @Override // com.facebook.react.uimanager.events.Event
    protected WritableMap getEventData() {
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putMap("insets", q.b(this.f14333a));
        writableMapCreateMap.putMap("frame", q.d(this.f14334b));
        return writableMapCreateMap;
    }

    @Override // com.facebook.react.uimanager.events.Event
    public String getEventName() {
        return "topInsetsChange";
    }
}
