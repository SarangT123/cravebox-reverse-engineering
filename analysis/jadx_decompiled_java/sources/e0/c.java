package e0;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class c {
    public static C1425a a() {
        return new C1425a(b.OperationCancelled, null, null);
    }

    public static C1425a b(String str, String str2, String str3, String str4) {
        C1425a c1425a = new C1425a(b.CharacteristicNotifyChangeFailed, str, null);
        c1425a.f15206p = str2;
        c1425a.f15207q = str3;
        c1425a.f15208r = str4;
        return c1425a;
    }

    public static C1425a c(String str) {
        C1425a c1425a = new C1425a(b.CharacteristicNotFound, null, null);
        c1425a.f15208r = str;
        return c1425a;
    }

    public static C1425a d(String str) {
        C1425a c1425a = new C1425a(b.DescriptorNotFound, null, null);
        c1425a.f15209s = str;
        return c1425a;
    }

    public static C1425a e(String str) {
        C1425a c1425a = new C1425a(b.DescriptorWriteNotAllowed, null, null);
        c1425a.f15209s = str;
        return c1425a;
    }

    public static C1425a f(String str) {
        C1425a c1425a = new C1425a(b.DeviceNotConnected, null, null);
        c1425a.f15206p = str;
        return c1425a;
    }

    public static C1425a g(String str) {
        C1425a c1425a = new C1425a(b.DeviceNotFound, null, null);
        c1425a.f15206p = str;
        return c1425a;
    }

    public static C1425a h(String str) {
        C1425a c1425a = new C1425a(b.ServicesNotDiscovered, null, null);
        c1425a.f15206p = str;
        return c1425a;
    }

    public static C1425a i(String... strArr) {
        StringBuilder sb = new StringBuilder();
        for (String str : strArr) {
            sb.append(str);
            sb.append(", ");
        }
        C1425a c1425a = new C1425a(b.InvalidIdentifiers, null, null);
        c1425a.f15210t = sb.toString();
        return c1425a;
    }

    public static C1425a j(String str, String str2) {
        C1425a c1425a = new C1425a(b.CharacteristicInvalidDataFormat, null, null);
        c1425a.f15208r = str2;
        c1425a.f15210t = str;
        return c1425a;
    }

    public static C1425a k(String str, String str2) {
        C1425a c1425a = new C1425a(b.DescriptorInvalidDataFormat, null, null);
        c1425a.f15209s = str2;
        c1425a.f15210t = str;
        return c1425a;
    }

    public static C1425a l(String str) {
        C1425a c1425a = new C1425a(b.ServiceNotFound, null, null);
        c1425a.f15207q = str;
        return c1425a;
    }
}
