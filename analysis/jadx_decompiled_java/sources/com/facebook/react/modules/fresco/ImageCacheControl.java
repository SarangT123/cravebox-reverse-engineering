package com.facebook.react.modules.fresco;

import Z4.a;
import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class ImageCacheControl {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ ImageCacheControl[] $VALUES;
    public static final ImageCacheControl DEFAULT = new ImageCacheControl("DEFAULT", 0);
    public static final ImageCacheControl RELOAD = new ImageCacheControl("RELOAD", 1);
    public static final ImageCacheControl FORCE_CACHE = new ImageCacheControl("FORCE_CACHE", 2);
    public static final ImageCacheControl ONLY_IF_CACHED = new ImageCacheControl("ONLY_IF_CACHED", 3);

    private static final /* synthetic */ ImageCacheControl[] $values() {
        return new ImageCacheControl[]{DEFAULT, RELOAD, FORCE_CACHE, ONLY_IF_CACHED};
    }

    static {
        ImageCacheControl[] imageCacheControlArr$values = $values();
        $VALUES = imageCacheControlArr$values;
        $ENTRIES = a.a(imageCacheControlArr$values);
    }

    private ImageCacheControl(String str, int i6) {
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static ImageCacheControl valueOf(String str) {
        return (ImageCacheControl) Enum.valueOf(ImageCacheControl.class, str);
    }

    public static ImageCacheControl[] values() {
        return (ImageCacheControl[]) $VALUES.clone();
    }
}
