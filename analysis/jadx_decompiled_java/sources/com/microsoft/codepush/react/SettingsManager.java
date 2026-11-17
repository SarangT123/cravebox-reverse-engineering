package com.microsoft.codepush.react;

import android.content.Context;
import android.content.SharedPreferences;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class SettingsManager {
    private SharedPreferences mSettings;

    public SettingsManager(Context context) {
        this.mSettings = context.getSharedPreferences("CodePush", 0);
    }

    public JSONArray getFailedUpdates() {
        String string = this.mSettings.getString(CodePushConstants.FAILED_UPDATES_KEY, null);
        if (string == null) {
            return new JSONArray();
        }
        try {
            return new JSONArray(string);
        } catch (JSONException unused) {
            JSONArray jSONArray = new JSONArray();
            this.mSettings.edit().putString(CodePushConstants.FAILED_UPDATES_KEY, jSONArray.toString()).commit();
            return jSONArray;
        }
    }

    public JSONObject getLatestRollbackInfo() {
        String string = this.mSettings.getString(CodePushConstants.LATEST_ROLLBACK_INFO_KEY, null);
        if (string == null) {
            return null;
        }
        try {
            return new JSONObject(string);
        } catch (JSONException unused) {
            CodePushUtils.log("Unable to parse latest rollback metadata " + string + " stored in SharedPreferences");
            return null;
        }
    }

    public JSONObject getPendingUpdate() {
        String string = this.mSettings.getString(CodePushConstants.PENDING_UPDATE_KEY, null);
        if (string == null) {
            return null;
        }
        try {
            return new JSONObject(string);
        } catch (JSONException unused) {
            CodePushUtils.log("Unable to parse pending update metadata " + string + " stored in SharedPreferences");
            return null;
        }
    }

    public boolean isFailedHash(String str) {
        JSONArray failedUpdates = getFailedUpdates();
        if (str != null) {
            for (int i6 = 0; i6 < failedUpdates.length(); i6++) {
                try {
                    if (str.equals(failedUpdates.getJSONObject(i6).getString("packageHash"))) {
                        return true;
                    }
                } catch (JSONException e6) {
                    throw new CodePushUnknownException("Unable to read failedUpdates data stored in SharedPreferences.", e6);
                }
            }
        }
        return false;
    }

    public boolean isPendingUpdate(String str) {
        JSONObject pendingUpdate = getPendingUpdate();
        if (pendingUpdate == null) {
            return false;
        }
        try {
            if (pendingUpdate.getBoolean(CodePushConstants.PENDING_UPDATE_IS_LOADING_KEY)) {
                return false;
            }
            if (str != null) {
                return pendingUpdate.getString(CodePushConstants.PENDING_UPDATE_HASH_KEY).equals(str);
            }
            return true;
        } catch (JSONException e6) {
            throw new CodePushUnknownException("Unable to read pending update metadata in isPendingUpdate.", e6);
        }
    }

    public void removeFailedUpdates() {
        this.mSettings.edit().remove(CodePushConstants.FAILED_UPDATES_KEY).commit();
    }

    public void removePendingUpdate() {
        this.mSettings.edit().remove(CodePushConstants.PENDING_UPDATE_KEY).commit();
    }

    public void saveFailedUpdate(JSONObject jSONObject) {
        JSONArray jSONArray;
        try {
            if (isFailedHash(jSONObject.getString("packageHash"))) {
                return;
            }
            String string = this.mSettings.getString(CodePushConstants.FAILED_UPDATES_KEY, null);
            if (string == null) {
                jSONArray = new JSONArray();
            } else {
                try {
                    jSONArray = new JSONArray(string);
                } catch (JSONException e6) {
                    throw new CodePushMalformedDataException("Unable to parse failed updates information " + string + " stored in SharedPreferences", e6);
                }
            }
            jSONArray.put(jSONObject);
            this.mSettings.edit().putString(CodePushConstants.FAILED_UPDATES_KEY, jSONArray.toString()).commit();
        } catch (JSONException e7) {
            throw new CodePushUnknownException("Unable to read package hash from package.", e7);
        }
    }

    public void savePendingUpdate(String str, boolean z6) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(CodePushConstants.PENDING_UPDATE_HASH_KEY, str);
            jSONObject.put(CodePushConstants.PENDING_UPDATE_IS_LOADING_KEY, z6);
            this.mSettings.edit().putString(CodePushConstants.PENDING_UPDATE_KEY, jSONObject.toString()).commit();
        } catch (JSONException e6) {
            throw new CodePushUnknownException("Unable to save pending update.", e6);
        }
    }

    public void setLatestRollbackInfo(String str) throws JSONException {
        JSONObject latestRollbackInfo = getLatestRollbackInfo();
        int i6 = 0;
        if (latestRollbackInfo != null) {
            try {
                if (latestRollbackInfo.getString("packageHash").equals(str)) {
                    i6 = latestRollbackInfo.getInt(CodePushConstants.LATEST_ROLLBACK_COUNT_KEY);
                }
            } catch (JSONException unused) {
                CodePushUtils.log("Unable to parse latest rollback info.");
            }
        } else {
            latestRollbackInfo = new JSONObject();
        }
        try {
            latestRollbackInfo.put("packageHash", str);
            latestRollbackInfo.put(CodePushConstants.LATEST_ROLLBACK_TIME_KEY, System.currentTimeMillis());
            latestRollbackInfo.put(CodePushConstants.LATEST_ROLLBACK_COUNT_KEY, i6 + 1);
            this.mSettings.edit().putString(CodePushConstants.LATEST_ROLLBACK_INFO_KEY, latestRollbackInfo.toString()).commit();
        } catch (JSONException e6) {
            throw new CodePushUnknownException("Unable to save latest rollback info.", e6);
        }
    }
}
