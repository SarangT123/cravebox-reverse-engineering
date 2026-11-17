package n2;

import android.util.Base64;
import java.security.SecureRandom;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class b {

    /* renamed from: a, reason: collision with root package name */
    private static final SecureRandom f16620a = new SecureRandom();

    public static String a() {
        byte[] bArr = new byte[16];
        f16620a.nextBytes(bArr);
        return Base64.encodeToString(bArr, 11);
    }
}
