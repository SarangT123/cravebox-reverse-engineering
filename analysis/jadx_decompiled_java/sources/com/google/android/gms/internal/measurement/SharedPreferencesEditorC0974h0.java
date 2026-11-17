package com.google.android.gms.internal.measurement;

import android.content.SharedPreferences;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: com.google.android.gms.internal.measurement.h0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
final class SharedPreferencesEditorC0974h0 implements SharedPreferences.Editor {

    /* renamed from: a, reason: collision with root package name */
    boolean f11922a;

    /* renamed from: b, reason: collision with root package name */
    final Set f11923b;

    /* renamed from: c, reason: collision with root package name */
    final Map f11924c;

    /* renamed from: d, reason: collision with root package name */
    final /* synthetic */ SharedPreferencesC0983i0 f11925d;

    /* synthetic */ SharedPreferencesEditorC0974h0(SharedPreferencesC0983i0 sharedPreferencesC0983i0, byte[] bArr) {
        Objects.requireNonNull(sharedPreferencesC0983i0);
        this.f11925d = sharedPreferencesC0983i0;
        this.f11922a = false;
        this.f11923b = new HashSet();
        this.f11924c = new HashMap();
    }

    private final void a(String str, Object obj) {
        if (obj != null) {
            this.f11924c.put(str, obj);
        } else {
            remove(str);
        }
    }

    @Override // android.content.SharedPreferences.Editor
    public final void apply() {
        commit();
    }

    @Override // android.content.SharedPreferences.Editor
    public final SharedPreferences.Editor clear() {
        this.f11922a = true;
        return this;
    }

    @Override // android.content.SharedPreferences.Editor
    public final boolean commit() {
        if (this.f11922a) {
            this.f11925d.a().clear();
        }
        SharedPreferencesC0983i0 sharedPreferencesC0983i0 = this.f11925d;
        Set set = this.f11923b;
        sharedPreferencesC0983i0.a().keySet().removeAll(set);
        Map map = this.f11924c;
        for (Map.Entry entry : map.entrySet()) {
            sharedPreferencesC0983i0.a().put((String) entry.getKey(), entry.getValue());
        }
        for (SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener : sharedPreferencesC0983i0.b()) {
            D2.z it = D2.w.c(set, map.keySet()).iterator();
            while (it.hasNext()) {
                onSharedPreferenceChangeListener.onSharedPreferenceChanged(sharedPreferencesC0983i0, (String) it.next());
            }
        }
        return (!this.f11922a && set.isEmpty() && map.isEmpty()) ? false : true;
    }

    @Override // android.content.SharedPreferences.Editor
    public final SharedPreferences.Editor putBoolean(String str, boolean z6) {
        a(str, Boolean.valueOf(z6));
        return this;
    }

    @Override // android.content.SharedPreferences.Editor
    public final SharedPreferences.Editor putFloat(String str, float f6) {
        a(str, Float.valueOf(f6));
        return this;
    }

    @Override // android.content.SharedPreferences.Editor
    public final SharedPreferences.Editor putInt(String str, int i6) {
        a(str, Integer.valueOf(i6));
        return this;
    }

    @Override // android.content.SharedPreferences.Editor
    public final SharedPreferences.Editor putLong(String str, long j6) {
        a(str, Long.valueOf(j6));
        return this;
    }

    @Override // android.content.SharedPreferences.Editor
    public final SharedPreferences.Editor putString(String str, String str2) {
        a(str, str2);
        return this;
    }

    @Override // android.content.SharedPreferences.Editor
    public final SharedPreferences.Editor putStringSet(String str, Set set) {
        a(str, set);
        return this;
    }

    @Override // android.content.SharedPreferences.Editor
    public final SharedPreferences.Editor remove(String str) {
        this.f11923b.add(str);
        return this;
    }
}
