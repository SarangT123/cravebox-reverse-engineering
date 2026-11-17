package com.microsoft.codepush.react;

import android.content.Context;
import android.content.SharedPreferences;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.WritableMap;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class CodePushTelemetryManager {
    private final String APP_VERSION_KEY = "appVersion";
    private final String DEPLOYMENT_FAILED_STATUS = "DeploymentFailed";
    private final String DEPLOYMENT_KEY_KEY = "deploymentKey";
    private final String DEPLOYMENT_SUCCEEDED_STATUS = "DeploymentSucceeded";
    private final String LABEL_KEY = "label";
    private final String LAST_DEPLOYMENT_REPORT_KEY = "CODE_PUSH_LAST_DEPLOYMENT_REPORT";
    private final String PACKAGE_KEY = "package";
    private final String PREVIOUS_DEPLOYMENT_KEY_KEY = "previousDeploymentKey";
    private final String PREVIOUS_LABEL_OR_APP_VERSION_KEY = "previousLabelOrAppVersion";
    private final String RETRY_DEPLOYMENT_REPORT_KEY = "CODE_PUSH_RETRY_DEPLOYMENT_REPORT";
    private final String STATUS_KEY = "status";
    private SharedPreferences mSettings;

    public CodePushTelemetryManager(Context context) {
        this.mSettings = context.getSharedPreferences("CodePush", 0);
    }

    private void clearRetryStatusReport() {
        this.mSettings.edit().remove("CODE_PUSH_RETRY_DEPLOYMENT_REPORT").commit();
    }

    private String getDeploymentKeyFromStatusReportIdentifier(String str) {
        String[] strArrSplit = str.split(":");
        if (strArrSplit.length > 0) {
            return strArrSplit[0];
        }
        return null;
    }

    private String getPackageStatusReportIdentifier(ReadableMap readableMap) {
        String strTryGetString = CodePushUtils.tryGetString(readableMap, "deploymentKey");
        String strTryGetString2 = CodePushUtils.tryGetString(readableMap, "label");
        if (strTryGetString == null || strTryGetString2 == null) {
            return null;
        }
        return strTryGetString + ":" + strTryGetString2;
    }

    private String getPreviousStatusReportIdentifier() {
        return this.mSettings.getString("CODE_PUSH_LAST_DEPLOYMENT_REPORT", null);
    }

    private String getVersionLabelFromStatusReportIdentifier(String str) {
        String[] strArrSplit = str.split(":");
        if (strArrSplit.length > 1) {
            return strArrSplit[1];
        }
        return null;
    }

    private boolean isStatusReportIdentifierCodePushLabel(String str) {
        return str != null && str.contains(":");
    }

    private void saveStatusReportedForIdentifier(String str) {
        this.mSettings.edit().putString("CODE_PUSH_LAST_DEPLOYMENT_REPORT", str).commit();
    }

    public WritableMap getBinaryUpdateReport(String str) {
        String previousStatusReportIdentifier = getPreviousStatusReportIdentifier();
        if (previousStatusReportIdentifier == null) {
            clearRetryStatusReport();
            WritableMap writableMapCreateMap = Arguments.createMap();
            writableMapCreateMap.putString("appVersion", str);
            return writableMapCreateMap;
        }
        if (previousStatusReportIdentifier.equals(str)) {
            return null;
        }
        clearRetryStatusReport();
        WritableMap writableMapCreateMap2 = Arguments.createMap();
        if (!isStatusReportIdentifierCodePushLabel(previousStatusReportIdentifier)) {
            writableMapCreateMap2.putString("appVersion", str);
            writableMapCreateMap2.putString("previousLabelOrAppVersion", previousStatusReportIdentifier);
            return writableMapCreateMap2;
        }
        String deploymentKeyFromStatusReportIdentifier = getDeploymentKeyFromStatusReportIdentifier(previousStatusReportIdentifier);
        String versionLabelFromStatusReportIdentifier = getVersionLabelFromStatusReportIdentifier(previousStatusReportIdentifier);
        writableMapCreateMap2.putString("appVersion", str);
        writableMapCreateMap2.putString("previousDeploymentKey", deploymentKeyFromStatusReportIdentifier);
        writableMapCreateMap2.putString("previousLabelOrAppVersion", versionLabelFromStatusReportIdentifier);
        return writableMapCreateMap2;
    }

    public WritableMap getRetryStatusReport() {
        String string = this.mSettings.getString("CODE_PUSH_RETRY_DEPLOYMENT_REPORT", null);
        if (string != null) {
            clearRetryStatusReport();
            try {
                return CodePushUtils.convertJsonObjectToWritable(new JSONObject(string));
            } catch (JSONException e6) {
                e6.printStackTrace();
            }
        }
        return null;
    }

    public WritableMap getRollbackReport(WritableMap writableMap) {
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putMap("package", writableMap);
        writableMapCreateMap.putString("status", "DeploymentFailed");
        return writableMapCreateMap;
    }

    public WritableMap getUpdateReport(WritableMap writableMap) {
        String packageStatusReportIdentifier = getPackageStatusReportIdentifier(writableMap);
        String previousStatusReportIdentifier = getPreviousStatusReportIdentifier();
        if (packageStatusReportIdentifier == null) {
            return null;
        }
        if (previousStatusReportIdentifier == null) {
            clearRetryStatusReport();
            WritableMap writableMapCreateMap = Arguments.createMap();
            writableMapCreateMap.putMap("package", writableMap);
            writableMapCreateMap.putString("status", "DeploymentSucceeded");
            return writableMapCreateMap;
        }
        if (previousStatusReportIdentifier.equals(packageStatusReportIdentifier)) {
            return null;
        }
        clearRetryStatusReport();
        WritableMap writableMapCreateMap2 = Arguments.createMap();
        if (!isStatusReportIdentifierCodePushLabel(previousStatusReportIdentifier)) {
            writableMapCreateMap2.putMap("package", writableMap);
            writableMapCreateMap2.putString("status", "DeploymentSucceeded");
            writableMapCreateMap2.putString("previousLabelOrAppVersion", previousStatusReportIdentifier);
            return writableMapCreateMap2;
        }
        String deploymentKeyFromStatusReportIdentifier = getDeploymentKeyFromStatusReportIdentifier(previousStatusReportIdentifier);
        String versionLabelFromStatusReportIdentifier = getVersionLabelFromStatusReportIdentifier(previousStatusReportIdentifier);
        writableMapCreateMap2.putMap("package", writableMap);
        writableMapCreateMap2.putString("status", "DeploymentSucceeded");
        writableMapCreateMap2.putString("previousDeploymentKey", deploymentKeyFromStatusReportIdentifier);
        writableMapCreateMap2.putString("previousLabelOrAppVersion", versionLabelFromStatusReportIdentifier);
        return writableMapCreateMap2;
    }

    public void recordStatusReported(ReadableMap readableMap) {
        if (readableMap.hasKey("status") && "DeploymentFailed".equals(readableMap.getString("status"))) {
            return;
        }
        if (readableMap.hasKey("appVersion")) {
            saveStatusReportedForIdentifier(readableMap.getString("appVersion"));
        } else if (readableMap.hasKey("package")) {
            saveStatusReportedForIdentifier(getPackageStatusReportIdentifier(readableMap.getMap("package")));
        }
    }

    public void saveStatusReportForRetry(ReadableMap readableMap) throws JSONException {
        this.mSettings.edit().putString("CODE_PUSH_RETRY_DEPLOYMENT_REPORT", CodePushUtils.convertReadableToJsonObject(readableMap).toString()).commit();
    }
}
