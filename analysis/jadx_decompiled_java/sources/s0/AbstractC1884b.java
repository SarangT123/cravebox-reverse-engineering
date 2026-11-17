package s0;

import android.webkit.MimeTypeMap;
import java.util.Map;
import q0.C1821g;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: s0.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1884b {

    /* renamed from: a, reason: collision with root package name */
    private static final MimeTypeMap f17242a = MimeTypeMap.getSingleton();

    /* renamed from: b, reason: collision with root package name */
    private static final Map f17243b = C1821g.of("image/heif", "heif", "image/heic", "heic");

    /* renamed from: c, reason: collision with root package name */
    private static final Map f17244c = C1821g.of("heif", "image/heif", "heic", "image/heic");

    public static String a(String str) {
        String str2 = (String) f17244c.get(str);
        return str2 != null ? str2 : f17242a.getMimeTypeFromExtension(str);
    }
}
