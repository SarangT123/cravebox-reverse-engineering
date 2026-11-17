package k4;

import android.bluetooth.le.ScanFilter;
import android.bluetooth.le.ScanSettings;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: k4.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C1632b {

    /* renamed from: a, reason: collision with root package name */
    private final int f16093a;

    public C1632b(int i6) {
        this.f16093a = i6;
    }

    private static void a(n4.g gVar, ScanSettings.Builder builder) {
        builder.setCallbackType(gVar.b()).setMatchMode(gVar.d()).setNumOfMatches(gVar.e());
    }

    private static ScanFilter b(n4.d dVar) {
        ScanFilter.Builder builder = new ScanFilter.Builder();
        if (dVar.l() != null) {
            builder.setServiceData(dVar.l(), dVar.j(), dVar.k());
        }
        if (dVar.e() != null) {
            builder.setDeviceAddress(dVar.e());
        }
        return builder.setDeviceName(dVar.f()).setManufacturerData(dVar.i(), dVar.g(), dVar.h()).setServiceUuid(dVar.m(), dVar.n()).build();
    }

    public List c(n4.d... dVarArr) {
        if (dVarArr == null || dVarArr.length <= 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList(dVarArr.length);
        for (n4.d dVar : dVarArr) {
            arrayList.add(b(dVar));
        }
        return arrayList;
    }

    public ScanSettings d(n4.g gVar) {
        ScanSettings.Builder builder = new ScanSettings.Builder();
        if (this.f16093a >= 23) {
            a(gVar, builder);
            if (this.f16093a >= 26) {
                builder.setLegacy(gVar.c());
            }
        }
        return builder.setReportDelay(gVar.f()).setScanMode(gVar.g()).build();
    }
}
