package s4;

import com.facebook.react.bridge.WritableMap;
import t4.InterfaceC1934a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: s4.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C1896b implements InterfaceC1934a {

    /* renamed from: a, reason: collision with root package name */
    private String f17253a;

    /* renamed from: b, reason: collision with root package name */
    private WritableMap f17254b;

    /* renamed from: c, reason: collision with root package name */
    private String f17255c;

    public C1896b(String str, WritableMap writableMap) {
        this.f17253a = str;
        this.f17254b = writableMap;
    }

    @Override // t4.InterfaceC1934a
    public WritableMap a() {
        return this.f17254b;
    }

    @Override // t4.InterfaceC1934a
    public String b() {
        return this.f17253a;
    }

    public C1896b(String str, WritableMap writableMap, String str2) {
        this.f17253a = str;
        this.f17254b = writableMap;
        this.f17255c = str2;
    }
}
