package e3;

import W2.AbstractC0409j;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileWriter;
import org.json.JSONObject;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: e3.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C1439a {

    /* renamed from: a, reason: collision with root package name */
    private final File f15292a;

    public C1439a(c3.g gVar) {
        this.f15292a = gVar.g("com.crashlytics.settings.json");
    }

    private File a() {
        return this.f15292a;
    }

    public JSONObject b() throws Throwable {
        Throwable th;
        FileInputStream fileInputStream;
        JSONObject jSONObject;
        T2.g.f().b("Checking for cached settings...");
        FileInputStream fileInputStream2 = null;
        try {
            try {
                File fileA = a();
                if (fileA.exists()) {
                    fileInputStream = new FileInputStream(fileA);
                    try {
                        jSONObject = new JSONObject(AbstractC0409j.B(fileInputStream));
                        fileInputStream2 = fileInputStream;
                    } catch (Exception e6) {
                        e = e6;
                        T2.g.f().e("Failed to fetch cached settings", e);
                        AbstractC0409j.f(fileInputStream, "Error while closing settings cache file.");
                        return null;
                    }
                } else {
                    T2.g.f().i("Settings file does not exist.");
                    jSONObject = null;
                }
                AbstractC0409j.f(fileInputStream2, "Error while closing settings cache file.");
                return jSONObject;
            } catch (Throwable th2) {
                th = th2;
                AbstractC0409j.f(null, "Error while closing settings cache file.");
                throw th;
            }
        } catch (Exception e7) {
            e = e7;
            fileInputStream = null;
        } catch (Throwable th3) {
            th = th3;
            AbstractC0409j.f(null, "Error while closing settings cache file.");
            throw th;
        }
    }

    public void c(long j6, JSONObject jSONObject) throws Throwable {
        FileWriter fileWriter;
        T2.g.f().i("Writing settings to cache file...");
        if (jSONObject != null) {
            FileWriter fileWriter2 = null;
            try {
                try {
                    jSONObject.put("expires_at", j6);
                    fileWriter = new FileWriter(a());
                } catch (Throwable th) {
                    th = th;
                }
            } catch (Exception e6) {
                e = e6;
            }
            try {
                fileWriter.write(jSONObject.toString());
                fileWriter.flush();
                AbstractC0409j.f(fileWriter, "Failed to close settings writer.");
            } catch (Exception e7) {
                e = e7;
                fileWriter2 = fileWriter;
                T2.g.f().e("Failed to cache settings", e);
                AbstractC0409j.f(fileWriter2, "Failed to close settings writer.");
            } catch (Throwable th2) {
                th = th2;
                fileWriter2 = fileWriter;
                AbstractC0409j.f(fileWriter2, "Failed to close settings writer.");
                throw th;
            }
        }
    }
}
