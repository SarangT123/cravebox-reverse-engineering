package com.facebook.soloader;

import android.content.Context;
import com.facebook.soloader.F;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class m extends F {

    /* renamed from: f, reason: collision with root package name */
    protected final File f11079f;

    /* renamed from: g, reason: collision with root package name */
    protected final String f11080g;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    protected static final class a extends F.c implements Comparable {

        /* renamed from: o, reason: collision with root package name */
        final ZipEntry f11081o;

        /* renamed from: p, reason: collision with root package name */
        final int f11082p;

        a(String str, ZipEntry zipEntry, int i6) {
            super(str, String.valueOf(zipEntry.getCrc()));
            this.f11081o = zipEntry;
            this.f11082p = i6;
        }

        @Override // java.lang.Comparable
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public int compareTo(a aVar) {
            return this.f11034m.compareTo(aVar.f11034m);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && a.class == obj.getClass()) {
                a aVar = (a) obj;
                if (this.f11081o.equals(aVar.f11081o) && this.f11082p == aVar.f11082p) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return (this.f11082p * 31) + this.f11081o.hashCode();
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    protected class b extends F.e {

        /* renamed from: m, reason: collision with root package name */
        protected a[] f11083m;

        /* renamed from: n, reason: collision with root package name */
        private final ZipFile f11084n;

        /* renamed from: o, reason: collision with root package name */
        private final F f11085o;

        b(F f6) {
            this.f11084n = new ZipFile(m.this.f11079f);
            this.f11085o = f6;
        }

        @Override // com.facebook.soloader.F.e, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            this.f11084n.close();
        }

        @Override // com.facebook.soloader.F.e
        public final F.c[] h() {
            return t();
        }

        @Override // com.facebook.soloader.F.e
        public void i(File file) throws IOException {
            byte[] bArr = new byte[32768];
            for (a aVar : t()) {
                InputStream inputStream = this.f11084n.getInputStream(aVar.f11081o);
                try {
                    F.d dVar = new F.d(aVar, inputStream);
                    inputStream = null;
                    try {
                        f(dVar, bArr, file);
                        dVar.close();
                    } finally {
                    }
                } catch (Throwable th) {
                    if (inputStream != null) {
                        inputStream.close();
                    }
                    throw th;
                }
            }
        }

        a[] k() {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            HashMap map = new HashMap();
            Pattern patternCompile = Pattern.compile(m.this.f11080g);
            String[] strArrJ = SysUtil.j();
            Enumeration<? extends ZipEntry> enumerationEntries = this.f11084n.entries();
            while (enumerationEntries.hasMoreElements()) {
                ZipEntry zipEntryNextElement = enumerationEntries.nextElement();
                Matcher matcher = patternCompile.matcher(zipEntryNextElement.getName());
                if (matcher.matches()) {
                    int iGroupCount = matcher.groupCount();
                    String strGroup = matcher.group(iGroupCount - 1);
                    String strGroup2 = matcher.group(iGroupCount);
                    int iE = SysUtil.e(strArrJ, strGroup);
                    if (iE >= 0) {
                        linkedHashSet.add(strGroup);
                        a aVar = (a) map.get(strGroup2);
                        if (aVar == null || iE < aVar.f11082p) {
                            map.put(strGroup2, new a(strGroup2, zipEntryNextElement, iE));
                        }
                    }
                }
            }
            this.f11085o.t((String[]) linkedHashSet.toArray(new String[linkedHashSet.size()]));
            a[] aVarArr = (a[]) map.values().toArray(new a[map.size()]);
            Arrays.sort(aVarArr);
            return aVarArr;
        }

        a[] t() {
            a[] aVarArr = this.f11083m;
            if (aVarArr != null) {
                return aVarArr;
            }
            a[] aVarArrK = k();
            this.f11083m = aVarArrK;
            return aVarArrK;
        }
    }

    public m(Context context, String str, File file, String str2) {
        super(context, str);
        this.f11079f = file;
        this.f11080g = str2;
    }

    @Override // com.facebook.soloader.C0909f, com.facebook.soloader.D
    public String c() {
        return "ExtractFromZipSoSource";
    }

    @Override // com.facebook.soloader.F
    protected F.e q() {
        return new b(this);
    }

    @Override // com.facebook.soloader.C0909f, com.facebook.soloader.D
    public String toString() {
        try {
            return this.f11079f.getCanonicalPath();
        } catch (IOException unused) {
            return this.f11079f.getName();
        }
    }

    public boolean v() throws IOException {
        b bVar = new b(this);
        try {
            boolean z6 = bVar.k().length != 0;
            bVar.close();
            return z6;
        } catch (Throwable th) {
            try {
                bVar.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }
}
