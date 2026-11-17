package d0;

import java.util.List;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: d0.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public interface InterfaceC1350b {
    void cancelDeviceConnection(String str, h0 h0Var, f0 f0Var);

    void cancelTransaction(String str);

    void connectToDevice(String str, b0 b0Var, h0 h0Var, g0 g0Var, f0 f0Var);

    void createClient(String str, g0 g0Var, g0 g0Var2);

    List descriptorsForCharacteristic(int i6);

    List descriptorsForDevice(String str, String str2, String str3);

    List descriptorsForService(int i6, String str);

    void destroyClient();

    void disable(String str, h0 h0Var, f0 f0Var);

    void discoverAllServicesAndCharacteristicsForDevice(String str, String str2, h0 h0Var, f0 f0Var);

    void enable(String str, h0 h0Var, f0 f0Var);

    List getCharacteristicsForDevice(String str, String str2);

    List getCharacteristicsForService(int i6);

    void getConnectedDevices(String[] strArr, h0 h0Var, f0 f0Var);

    String getCurrentState();

    void getKnownDevices(String[] strArr, h0 h0Var, f0 f0Var);

    String getLogLevel();

    List getServicesForDevice(String str);

    void isDeviceConnected(String str, h0 h0Var, f0 f0Var);

    void monitorCharacteristic(int i6, String str, String str2, g0 g0Var, f0 f0Var);

    void monitorCharacteristicForDevice(String str, String str2, String str3, String str4, String str5, g0 g0Var, f0 f0Var);

    void monitorCharacteristicForService(int i6, String str, String str2, String str3, g0 g0Var, f0 f0Var);

    void readCharacteristic(int i6, String str, h0 h0Var, f0 f0Var);

    void readCharacteristicForDevice(String str, String str2, String str3, String str4, h0 h0Var, f0 f0Var);

    void readCharacteristicForService(int i6, String str, String str2, h0 h0Var, f0 f0Var);

    void readDescriptor(int i6, String str, h0 h0Var, f0 f0Var);

    void readDescriptorForCharacteristic(int i6, String str, String str2, h0 h0Var, f0 f0Var);

    void readDescriptorForDevice(String str, String str2, String str3, String str4, String str5, h0 h0Var, f0 f0Var);

    void readDescriptorForService(int i6, String str, String str2, String str3, h0 h0Var, f0 f0Var);

    void readRSSIForDevice(String str, String str2, h0 h0Var, f0 f0Var);

    void requestConnectionPriorityForDevice(String str, int i6, String str2, h0 h0Var, f0 f0Var);

    void requestMTUForDevice(String str, int i6, String str2, h0 h0Var, f0 f0Var);

    void setLogLevel(String str);

    void startDeviceScan(String[] strArr, int i6, int i7, boolean z6, g0 g0Var, f0 f0Var);

    void stopDeviceScan();

    void writeCharacteristic(int i6, String str, boolean z6, String str2, h0 h0Var, f0 f0Var);

    void writeCharacteristicForDevice(String str, String str2, String str3, String str4, boolean z6, String str5, h0 h0Var, f0 f0Var);

    void writeCharacteristicForService(int i6, String str, String str2, boolean z6, String str3, h0 h0Var, f0 f0Var);

    void writeDescriptor(int i6, String str, String str2, h0 h0Var, f0 f0Var);

    void writeDescriptorForCharacteristic(int i6, String str, String str2, String str3, h0 h0Var, f0 f0Var);

    void writeDescriptorForDevice(String str, String str2, String str3, String str4, String str5, String str6, h0 h0Var, f0 f0Var);

    void writeDescriptorForService(int i6, String str, String str2, String str3, String str4, h0 h0Var, f0 f0Var);
}
