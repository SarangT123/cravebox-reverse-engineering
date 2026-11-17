package com.google.android.gms.common.util;

import android.app.Application;
import android.os.Build;
import android.os.Process;
import android.os.StrictMode;
import c2.AbstractC0733p;
import com.google.android.gms.internal.common.zzy;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import q2.AbstractC1846q;
import q2.AbstractC1847r;
import q2.AbstractC1849t;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class o {

    /* renamed from: a, reason: collision with root package name */
    private static String f11395a;

    /* renamed from: b, reason: collision with root package name */
    private static int f11396b;

    /* renamed from: c, reason: collision with root package name */
    private static Boolean f11397c;

    public static String a() throws Throwable {
        BufferedReader bufferedReader;
        if (f11395a == null) {
            if (Build.VERSION.SDK_INT >= 28) {
                f11395a = Application.getProcessName();
            } else {
                int iMyPid = f11396b;
                if (iMyPid == 0) {
                    iMyPid = Process.myPid();
                    f11396b = iMyPid;
                }
                String strTrim = null;
                strTrim = null;
                strTrim = null;
                BufferedReader bufferedReader2 = null;
                if (iMyPid > 0) {
                    try {
                        StringBuilder sb = new StringBuilder(String.valueOf(iMyPid).length() + 14);
                        sb.append("/proc/");
                        sb.append(iMyPid);
                        sb.append("/cmdline");
                        String string = sb.toString();
                        StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads = StrictMode.allowThreadDiskReads();
                        try {
                            bufferedReader = new BufferedReader(new FileReader(string));
                        } finally {
                            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                        }
                    } catch (IOException unused) {
                        bufferedReader = null;
                    } catch (Throwable th) {
                        th = th;
                    }
                    try {
                        String line = bufferedReader.readLine();
                        AbstractC0733p.l(line);
                        strTrim = line.trim();
                    } catch (IOException unused2) {
                    } catch (Throwable th2) {
                        th = th2;
                        bufferedReader2 = bufferedReader;
                        k.a(bufferedReader2);
                        throw th;
                    }
                    k.a(bufferedReader);
                }
                f11395a = strTrim;
            }
        }
        return f11395a;
    }

    public static boolean b() {
        Boolean boolValueOf = f11397c;
        if (boolValueOf == null) {
            if (l.f()) {
                boolValueOf = Boolean.valueOf(Process.isIsolated());
            } else {
                try {
                    Object objA = AbstractC1847r.a(Process.class, "isIsolated", new AbstractC1846q[0]);
                    Object[] objArr = new Object[0];
                    if (objA == null) {
                        throw new zzy(AbstractC1849t.a("expected a non-null reference", objArr));
                    }
                    boolValueOf = (Boolean) objA;
                } catch (ReflectiveOperationException unused) {
                    boolValueOf = Boolean.FALSE;
                }
            }
            f11397c = boolValueOf;
        }
        return boolValueOf.booleanValue();
    }
}
