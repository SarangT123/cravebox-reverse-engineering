package com.facebook.soloader;

import android.content.Context;
import android.os.Parcel;
import android.os.StrictMode;
import com.facebook.soloader.F;
import com.facebook.soloader.m;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: com.facebook.soloader.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C0906c extends F implements v {

    /* renamed from: f, reason: collision with root package name */
    private final ArrayList f11055f;

    /* renamed from: g, reason: collision with root package name */
    protected boolean f11056g;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: com.facebook.soloader.c$a */
    protected class a extends F.e {
        protected a() {
        }

        @Override // com.facebook.soloader.F.e
        public F.c[] h() {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = C0906c.this.f11055f;
            int size = arrayList2.size();
            int i6 = 0;
            while (i6 < size) {
                Object obj = arrayList2.get(i6);
                i6++;
                F.e eVarQ = ((m) obj).q();
                try {
                    arrayList.addAll(Arrays.asList(eVarQ.h()));
                    eVarQ.close();
                } catch (Throwable th) {
                    if (eVarQ != null) {
                        try {
                            eVarQ.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                    }
                    throw th;
                }
            }
            return (F.c[]) arrayList.toArray(new F.c[arrayList.size()]);
        }

        @Override // com.facebook.soloader.F.e
        public void i(File file) throws IOException {
            ArrayList arrayList = C0906c.this.f11055f;
            int size = arrayList.size();
            int i6 = 0;
            while (i6 < size) {
                Object obj = arrayList.get(i6);
                i6++;
                m.b bVar = (m.b) ((m) obj).q();
                try {
                    bVar.i(file);
                    bVar.close();
                } catch (Throwable th) {
                    if (bVar != null) {
                        try {
                            bVar.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                    }
                    throw th;
                }
            }
        }
    }

    public C0906c(Context context, String str, boolean z6) {
        super(context, str, z6);
        ArrayList arrayList = new ArrayList();
        this.f11055f = arrayList;
        this.f11056g = false;
        arrayList.add(new m(context, str, new File(context.getApplicationInfo().sourceDir), "^lib/([^/]+)/([^/]+\\.so)$"));
        w(context, str);
    }

    private void w(Context context, String str) {
        if (context.getApplicationInfo().splitSourceDirs == null) {
            return;
        }
        try {
            for (String str2 : context.getApplicationInfo().splitSourceDirs) {
                m mVar = new m(context, str, new File(str2), "^lib/([^/]+)/([^/]+\\.so)$");
                if (mVar.v()) {
                    p.g("BackupSoSource", "adding backup source from split: " + mVar.toString());
                    this.f11055f.add(mVar);
                }
            }
        } catch (IOException e6) {
            p.h("BackupSoSource", "failed to read split apks", e6);
        }
    }

    @Override // com.facebook.soloader.v
    public D b(Context context) {
        C0906c c0906c = new C0906c(context, this.f11064a.getName());
        try {
            c0906c.e(0);
            return c0906c;
        } catch (IOException e6) {
            throw new RuntimeException(e6);
        }
    }

    @Override // com.facebook.soloader.C0909f, com.facebook.soloader.D
    public String c() {
        return "BackupSoSource";
    }

    @Override // com.facebook.soloader.C0909f, com.facebook.soloader.D
    public int d(String str, int i6, StrictMode.ThreadPolicy threadPolicy) {
        if (this.f11056g) {
            return super.d(str, i6, threadPolicy);
        }
        return 0;
    }

    @Override // com.facebook.soloader.F, com.facebook.soloader.D
    public void e(int i6) throws IOException {
        if ((i6 & 8) != 0) {
            return;
        }
        super.e(i6);
        this.f11056g = true;
    }

    @Override // com.facebook.soloader.F
    protected byte[] n() {
        Parcel parcelObtain = Parcel.obtain();
        try {
            parcelObtain.writeByte((byte) 3);
            parcelObtain.writeInt(SysUtil.g(this.f11027d));
            parcelObtain.writeInt(this.f11055f.size());
            ArrayList arrayList = this.f11055f;
            int size = arrayList.size();
            int i6 = 0;
            while (i6 < size) {
                Object obj = arrayList.get(i6);
                i6++;
                parcelObtain.writeByteArray(((m) obj).n());
            }
            String str = this.f11027d.getApplicationInfo().sourceDir;
            if (str == null) {
                parcelObtain.writeByte((byte) 1);
                byte[] bArrMarshall = parcelObtain.marshall();
                parcelObtain.recycle();
                return bArrMarshall;
            }
            File canonicalFile = new File(str).getCanonicalFile();
            if (!canonicalFile.exists()) {
                parcelObtain.writeByte((byte) 1);
                byte[] bArrMarshall2 = parcelObtain.marshall();
                parcelObtain.recycle();
                return bArrMarshall2;
            }
            parcelObtain.writeByte((byte) 2);
            parcelObtain.writeString(canonicalFile.getPath());
            parcelObtain.writeLong(canonicalFile.lastModified());
            byte[] bArrMarshall3 = parcelObtain.marshall();
            parcelObtain.recycle();
            return bArrMarshall3;
        } catch (Throwable th) {
            parcelObtain.recycle();
            throw th;
        }
    }

    @Override // com.facebook.soloader.F
    public F.c[] o() {
        F.e eVarQ = ((m) this.f11055f.get(0)).q();
        try {
            F.c[] cVarArrH = eVarQ.h();
            eVarQ.close();
            return cVarArrH;
        } catch (Throwable th) {
            if (eVarQ != null) {
                try {
                    eVarQ.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    @Override // com.facebook.soloader.F
    protected F.e q() {
        return new a();
    }

    @Override // com.facebook.soloader.C0909f, com.facebook.soloader.D
    public String toString() {
        String name;
        try {
            name = String.valueOf(this.f11064a.getCanonicalPath());
        } catch (IOException unused) {
            name = this.f11064a.getName();
        }
        return c() + "[root = " + name + " flags = " + this.f11065b + " apks = " + this.f11055f.toString() + "]";
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x003a, code lost:
    
        r9 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x001a, code lost:
    
        com.facebook.soloader.p.b("SoLoader", "Found " + r9 + " in " + c());
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean x(java.lang.String r9, int r10) throws java.io.IOException {
        /*
            r8 = this;
            com.facebook.soloader.F$e r0 = r8.q()
            com.facebook.soloader.F$c[] r1 = r0.h()     // Catch: java.lang.Throwable -> L3c
            int r2 = r1.length     // Catch: java.lang.Throwable -> L3c
            r3 = 0
            r4 = r3
        Lb:
            java.lang.String r5 = "SoLoader"
            r6 = 1
            if (r4 >= r2) goto L41
            r7 = r1[r4]     // Catch: java.lang.Throwable -> L3c
            java.lang.String r7 = r7.f11034m     // Catch: java.lang.Throwable -> L3c
            boolean r7 = r7.equals(r9)     // Catch: java.lang.Throwable -> L3c
            if (r7 == 0) goto L3e
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L3c
            r1.<init>()     // Catch: java.lang.Throwable -> L3c
            java.lang.String r2 = "Found "
            r1.append(r2)     // Catch: java.lang.Throwable -> L3c
            r1.append(r9)     // Catch: java.lang.Throwable -> L3c
            java.lang.String r9 = " in "
            r1.append(r9)     // Catch: java.lang.Throwable -> L3c
            java.lang.String r9 = r8.c()     // Catch: java.lang.Throwable -> L3c
            r1.append(r9)     // Catch: java.lang.Throwable -> L3c
            java.lang.String r9 = r1.toString()     // Catch: java.lang.Throwable -> L3c
            com.facebook.soloader.p.b(r5, r9)     // Catch: java.lang.Throwable -> L3c
            r9 = r6
            goto L42
        L3c:
            r9 = move-exception
            goto L64
        L3e:
            int r4 = r4 + 1
            goto Lb
        L41:
            r9 = r3
        L42:
            r0.close()
            if (r9 != 0) goto L48
            return r3
        L48:
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>()
            java.lang.String r0 = "Preparing "
            r9.append(r0)
            java.lang.String r0 = r8.c()
            r9.append(r0)
            java.lang.String r9 = r9.toString()
            com.facebook.soloader.p.b(r5, r9)
            r8.e(r10)
            return r6
        L64:
            if (r0 == 0) goto L6e
            r0.close()     // Catch: java.lang.Throwable -> L6a
            goto L6e
        L6a:
            r10 = move-exception
            r9.addSuppressed(r10)
        L6e:
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.soloader.C0906c.x(java.lang.String, int):boolean");
    }

    public C0906c(Context context, String str) {
        this(context, str, true);
    }
}
