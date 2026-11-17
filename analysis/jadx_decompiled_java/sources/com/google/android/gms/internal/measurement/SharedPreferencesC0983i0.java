package com.google.android.gms.internal.measurement;

import android.content.SharedPreferences;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: com.google.android.gms.internal.measurement.i0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class SharedPreferencesC0983i0 implements SharedPreferences {

    /* renamed from: a, reason: collision with root package name */
    private final Map f11948a = new HashMap();

    /* renamed from: b, reason: collision with root package name */
    private final Set f11949b = new HashSet();

    private final Object c(String str, Object obj) {
        Object obj2 = this.f11948a.get(str);
        return obj2 != null ? obj2 : obj;
    }

    final /* synthetic */ Map a() {
        return this.f11948a;
    }

    final /* synthetic */ Set b() {
        return this.f11949b;
    }

    @Override // android.content.SharedPreferences
    public final boolean contains(String str) {
        return this.f11948a.containsKey(str);
    }

    @Override // android.content.SharedPreferences
    public final SharedPreferences.Editor edit() {
        return new SharedPreferencesEditorC0974h0(this, null);
    }

    @Override // android.content.SharedPreferences
    public final Map getAll() {
        return this.f11948a;
    }

    @Override // android.content.SharedPreferences
    public final boolean getBoolean(String str, boolean z6) {
        return ((Boolean) c(str, Boolean.valueOf(z6))).booleanValue();
    }

    @Override // android.content.SharedPreferences
    public final float getFloat(String str, float f6) {
        return ((Float) c(str, Float.valueOf(f6))).floatValue();
    }

    @Override // android.content.SharedPreferences
    public final int getInt(String str, int i6) {
        return ((Integer) c(str, Integer.valueOf(i6))).intValue();
    }

    @Override // android.content.SharedPreferences
    public final long getLong(String str, long j6) {
        return ((Long) c(str, Long.valueOf(j6))).longValue();
    }

    @Override // android.content.SharedPreferences
    public final String getString(String str, String str2) {
        return (String) c(str, str2);
    }

    @Override // android.content.SharedPreferences
    public final Set getStringSet(String str, Set set) {
        return (Set) c(str, set);
    }

    @Override // android.content.SharedPreferences
    public final void registerOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
        this.f11949b.add(onSharedPreferenceChangeListener);
    }

    @Override // android.content.SharedPreferences
    public final void unregisterOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
        this.f11949b.remove(onSharedPreferenceChangeListener);
    }
}
