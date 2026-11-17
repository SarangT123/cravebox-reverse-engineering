package f5;

import k5.InterfaceC1643c;
import kotlin.jvm.internal.InterfaceC1650e;
import kotlin.jvm.internal.m;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: f5.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1472a {
    public static final Class a(InterfaceC1643c interfaceC1643c) {
        m.f(interfaceC1643c, "<this>");
        Class clsC = ((InterfaceC1650e) interfaceC1643c).c();
        m.d(clsC, "null cannot be cast to non-null type java.lang.Class<T of kotlin.jvm.JvmClassMappingKt.<get-java>>");
        return clsC;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    public static final Class b(InterfaceC1643c interfaceC1643c) {
        m.f(interfaceC1643c, "<this>");
        Class clsC = ((InterfaceC1650e) interfaceC1643c).c();
        if (!clsC.isPrimitive()) {
            m.d(clsC, "null cannot be cast to non-null type java.lang.Class<T of kotlin.jvm.JvmClassMappingKt.<get-javaObjectType>>");
            return clsC;
        }
        String name = clsC.getName();
        switch (name.hashCode()) {
            case -1325958191:
                if (name.equals("double")) {
                    clsC = Double.class;
                    break;
                }
                break;
            case 104431:
                if (name.equals("int")) {
                    clsC = Integer.class;
                    break;
                }
                break;
            case 3039496:
                if (name.equals("byte")) {
                    clsC = Byte.class;
                    break;
                }
                break;
            case 3052374:
                if (name.equals("char")) {
                    clsC = Character.class;
                    break;
                }
                break;
            case 3327612:
                if (name.equals("long")) {
                    clsC = Long.class;
                    break;
                }
                break;
            case 3625364:
                if (name.equals("void")) {
                    clsC = Void.class;
                    break;
                }
                break;
            case 64711720:
                if (name.equals("boolean")) {
                    clsC = Boolean.class;
                    break;
                }
                break;
            case 97526364:
                if (name.equals("float")) {
                    clsC = Float.class;
                    break;
                }
                break;
            case 109413500:
                if (name.equals("short")) {
                    clsC = Short.class;
                    break;
                }
                break;
        }
        m.d(clsC, "null cannot be cast to non-null type java.lang.Class<T of kotlin.jvm.JvmClassMappingKt.<get-javaObjectType>>");
        return clsC;
    }
}
