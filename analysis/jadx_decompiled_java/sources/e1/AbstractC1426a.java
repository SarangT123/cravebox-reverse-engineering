package e1;

import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: e1.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1426a implements InterfaceC1429d {

    /* renamed from: o, reason: collision with root package name */
    private static final Set f15252o = new HashSet(Arrays.asList("encoded_size", "encoded_width", "encoded_height", "uri_source", "image_format", "bitmap_config", "is_rounded", "non_fatal_decode_error", "original_url", "modified_url", "image_color_space"));

    /* renamed from: m, reason: collision with root package name */
    private Map f15253m = new HashMap();

    /* renamed from: n, reason: collision with root package name */
    private l f15254n;

    @Override // e1.InterfaceC1429d
    public o L() {
        return n.f15282d;
    }

    @Override // e1.InterfaceC1429d
    public l Q() {
        if (this.f15254n == null) {
            this.f15254n = new m(e(), b(), l0(), L(), getExtras());
        }
        return this.f15254n;
    }

    @Override // P0.a
    public void R(String str, Object obj) {
        if (f15252o.contains(str)) {
            this.f15253m.put(str, obj);
        }
    }

    @Override // e1.InterfaceC1436k, P0.a
    public Map getExtras() {
        return this.f15253m;
    }

    @Override // e1.InterfaceC1429d
    public boolean s0() {
        return false;
    }

    @Override // P0.a
    public void y(Map map) {
        if (map == null) {
            return;
        }
        for (String str : f15252o) {
            Object obj = map.get(str);
            if (obj != null) {
                this.f15253m.put(str, obj);
            }
        }
    }
}
