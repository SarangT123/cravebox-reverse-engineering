package com.facebook.soloader;

import android.content.Context;
import com.facebook.soloader.F;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class k extends F {

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    private final class a extends F.e {

        /* renamed from: m, reason: collision with root package name */
        private final b[] f11076m;

        /* JADX WARN: Code restructure failed: missing block: B:29:0x00f7, code lost:
        
            throw new java.lang.RuntimeException("illegal line in exopackage metadata: [" + r12 + "]");
         */
        /* JADX WARN: Removed duplicated region for block: B:6:0x004c  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        a(com.facebook.soloader.F r20) throws java.io.IOException {
            /*
                Method dump skipped, instructions count: 316
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.facebook.soloader.k.a.<init>(com.facebook.soloader.k, com.facebook.soloader.F):void");
        }

        @Override // com.facebook.soloader.F.e
        public F.c[] h() {
            return this.f11076m;
        }

        @Override // com.facebook.soloader.F.e
        public void i(File file) throws IOException {
            byte[] bArr = new byte[32768];
            for (b bVar : this.f11076m) {
                FileInputStream fileInputStream = new FileInputStream(bVar.f11078o);
                try {
                    F.d dVar = new F.d(bVar, fileInputStream);
                    fileInputStream = null;
                    try {
                        f(dVar, bArr, file);
                        dVar.close();
                    } finally {
                    }
                } catch (Throwable th) {
                    if (fileInputStream != null) {
                        fileInputStream.close();
                    }
                    throw th;
                }
            }
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    private static final class b extends F.c {

        /* renamed from: o, reason: collision with root package name */
        final File f11078o;

        b(String str, String str2, File file) {
            super(str, str2);
            this.f11078o = file;
        }
    }

    public k(Context context, String str) {
        super(context, str);
    }

    @Override // com.facebook.soloader.C0909f, com.facebook.soloader.D
    public String c() {
        return "ExoSoSource";
    }

    @Override // com.facebook.soloader.F
    protected F.e q() {
        return new a(this, this);
    }
}
