package com.cccis.cccone.app.preferences;

import android.app.Application;
import com.cccis.cccone.xrfmobile.services.core.HttpInterceptorConfig;
import com.cccis.framework.core.android.caching.BaseAppSharedPreferences;
import com.cccis.framework.core.common.serialization.JsonSerializer;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RFSharedPreferences.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 +2\u00020\u00012\u00020\u0002:\u0002+,B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\b\u0010\t\u001a\u00020\nH\u0016J\b\u0010\u000b\u001a\u00020\fH\u0016J\b\u0010\r\u001a\u00020\fH\u0016J\b\u0010\u000e\u001a\u00020\fH\u0016J\b\u0010\u0011\u001a\u00020\fH\u0016J\u0010\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u0014H\u0016J\b\u0010\u0015\u001a\u00020\u0014H\u0016J\b\u0010\u0016\u001a\u00020\fH\u0016J\u0010\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\nH\u0016J\b\u0010\u0019\u001a\u00020\nH\u0016J\b\u0010\u001a\u001a\u00020\fH\u0016J\b\u0010\u001b\u001a\u00020\nH\u0016J\b\u0010\u001c\u001a\u00020\fH\u0016J\b\u0010\u001d\u001a\u00020\nH\u0016J\b\u0010\u001e\u001a\u00020\fH\u0016J\b\u0010\u001f\u001a\u00020\fH\u0016J\u0010\u0010 \u001a\u00020\f2\u0006\u0010!\u001a\u00020\u0006H\u0016J\n\u0010\"\u001a\u0004\u0018\u00010\u0006H\u0016J\b\u0010#\u001a\u00020\fH\u0016J\u0010\u0010$\u001a\u00020\f2\u0006\u0010!\u001a\u00020\u0006H\u0016J\n\u0010%\u001a\u0004\u0018\u00010\u0006H\u0016J\b\u0010&\u001a\u00020\fH\u0016J\u0012\u0010'\u001a\u00020\f2\b\u0010(\u001a\u0004\u0018\u00010)H\u0016J\n\u0010*\u001a\u0004\u0018\u00010)H\u0016R\u0014\u0010\u000f\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010¨\u0006-"}, d2 = {"Lcom/cccis/cccone/app/preferences/RFSharedPreferences;", "Lcom/cccis/framework/core/android/caching/BaseAppSharedPreferences;", "Lcom/cccis/cccone/app/preferences/IRFSharedPreferences;", "app", "Landroid/app/Application;", "preferencesSystemName", "", "<init>", "(Landroid/app/Application;Ljava/lang/String;)V", "isAddPhotoCancelled", "", "cancelAddPhoto", "", "clearCancelAddPhoto", "clearRecentWorkfilesExpanded", "isRecentWorkfilesExpanded", "()Z", "setRecentWorkfilesExpanded", "storeWorkfileIdForLaunch", "id", "", "getWorkfileIdForLaunch", "clearWorkfileIdForLaunch", "storeNotificationPermissionAfterStartup", "ask", "getNotificationPermissionAfterStartup", "clearNotificationPermissionAfterStartup", "hasAskedLocationPermission", "locationPermissionAsked", "isNewWorkFileJustCreated", "newWorkFileCreated", "clearNewWorkFileCreatedFlag", "setExistingPredictionMock", "value", "getExistingPredictionMock", "clearExistingPredictionMock", "setReturnPredictionMock", "getReturnPredictionMock", "clearReturnPredictionMock", "setHttpInterceptorConfig", "config", "Lcom/cccis/cccone/xrfmobile/services/core/HttpInterceptorConfig;", "getHttpInterceptorConfig", "Keys", "Factory", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class RFSharedPreferences extends BaseAppSharedPreferences implements IRFSharedPreferences {
    public static final String CancelAddPhotoKey = "CANCEL_ADD_PHOTO";
    public static final String ExistingPredictionMock = "EXISTING_PREDICTION_MOCK";
    public static final String HttpInterceptorSettingConfig = "HTTP_INTERCEPTOR_SETTINGS_CONFIG";
    public static final String LaunchWorkfileID = "LAUNCH_WORKFILE_ID";
    public static final String LocationPermissionAsked = "LOCATION_PERMISSION_ASKED";
    public static final String NewWorkFileCreated = "NEW_WORKFILE_CREATED";
    public static final String NotificationPermission = "ASK_NOTIFICATION_PERMISSION";
    public static final String RecentWorkfilesExpanded = "RECENT_WORKFILES_EXPANDED";
    public static final String ReturnPredictionMock = "RETURN_PREDICTION_MOCK";
    public static final int $stable = 8;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RFSharedPreferences(Application app, String preferencesSystemName) {
        super(app, preferencesSystemName);
        Intrinsics.checkNotNullParameter(app, "app");
        Intrinsics.checkNotNullParameter(preferencesSystemName, "preferencesSystemName");
    }

    @Override // com.cccis.cccone.app.preferences.IRFSharedPreferences
    public boolean isAddPhotoCancelled() {
        return getPreference().getBoolean(CancelAddPhotoKey, false);
    }

    @Override // com.cccis.cccone.app.preferences.IRFSharedPreferences
    public void cancelAddPhoto() {
        getPreference().edit().putBoolean(CancelAddPhotoKey, true).apply();
    }

    @Override // com.cccis.cccone.app.preferences.IRFSharedPreferences
    public void clearCancelAddPhoto() {
        getPreference().edit().remove(CancelAddPhotoKey).apply();
    }

    @Override // com.cccis.cccone.app.preferences.IRFSharedPreferences
    public void clearRecentWorkfilesExpanded() {
        getPreference().edit().remove(RecentWorkfilesExpanded).apply();
    }

    @Override // com.cccis.cccone.app.preferences.IRFSharedPreferences
    public boolean isRecentWorkfilesExpanded() {
        return getPreference().getBoolean(RecentWorkfilesExpanded, false);
    }

    @Override // com.cccis.cccone.app.preferences.IRFSharedPreferences
    public void setRecentWorkfilesExpanded() {
        getPreference().edit().putBoolean(RecentWorkfilesExpanded, true).apply();
    }

    @Override // com.cccis.cccone.app.preferences.IRFSharedPreferences
    public void storeWorkfileIdForLaunch(long id) {
        getPreference().edit().putLong(LaunchWorkfileID, id).apply();
    }

    @Override // com.cccis.cccone.app.preferences.IRFSharedPreferences
    public long getWorkfileIdForLaunch() {
        return getPreference().getLong(LaunchWorkfileID, 0L);
    }

    @Override // com.cccis.cccone.app.preferences.IRFSharedPreferences
    public void clearWorkfileIdForLaunch() {
        getPreference().edit().remove(LaunchWorkfileID).apply();
    }

    @Override // com.cccis.cccone.app.preferences.IRFSharedPreferences
    public void storeNotificationPermissionAfterStartup(boolean ask) {
        getPreference().edit().putBoolean(NotificationPermission, ask).apply();
    }

    @Override // com.cccis.cccone.app.preferences.IRFSharedPreferences
    public boolean getNotificationPermissionAfterStartup() {
        return getPreference().getBoolean(NotificationPermission, false);
    }

    @Override // com.cccis.cccone.app.preferences.IRFSharedPreferences
    public void clearNotificationPermissionAfterStartup() {
        getPreference().edit().remove(NotificationPermission).apply();
    }

    @Override // com.cccis.cccone.app.preferences.IRFSharedPreferences
    public boolean hasAskedLocationPermission() {
        return getPreference().getBoolean(LocationPermissionAsked, false);
    }

    @Override // com.cccis.cccone.app.preferences.IRFSharedPreferences
    public void locationPermissionAsked() {
        getPreference().edit().putBoolean(LocationPermissionAsked, true).apply();
    }

    @Override // com.cccis.cccone.app.preferences.IRFSharedPreferences
    public boolean isNewWorkFileJustCreated() {
        return getPreference().getBoolean(NewWorkFileCreated, false);
    }

    @Override // com.cccis.cccone.app.preferences.IRFSharedPreferences
    public void newWorkFileCreated() {
        getPreference().edit().putBoolean(NewWorkFileCreated, true).apply();
    }

    @Override // com.cccis.cccone.app.preferences.IRFSharedPreferences
    public void clearNewWorkFileCreatedFlag() {
        getPreference().edit().remove(NewWorkFileCreated).apply();
    }

    @Override // com.cccis.cccone.app.preferences.IRFSharedPreferences
    public void setExistingPredictionMock(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        getPreference().edit().putString(ExistingPredictionMock, value).apply();
    }

    @Override // com.cccis.cccone.app.preferences.IRFSharedPreferences
    public String getExistingPredictionMock() {
        return getPreference().getString(ExistingPredictionMock, "");
    }

    @Override // com.cccis.cccone.app.preferences.IRFSharedPreferences
    public void clearExistingPredictionMock() {
        getPreference().edit().remove(ExistingPredictionMock).apply();
    }

    @Override // com.cccis.cccone.app.preferences.IRFSharedPreferences
    public void setReturnPredictionMock(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        getPreference().edit().putString(ReturnPredictionMock, value).apply();
    }

    @Override // com.cccis.cccone.app.preferences.IRFSharedPreferences
    public String getReturnPredictionMock() {
        return getPreference().getString(ReturnPredictionMock, "");
    }

    @Override // com.cccis.cccone.app.preferences.IRFSharedPreferences
    public void clearReturnPredictionMock() {
        getPreference().edit().remove(ReturnPredictionMock).apply();
    }

    @Override // com.cccis.cccone.app.preferences.IRFSharedPreferences
    public void setHttpInterceptorConfig(HttpInterceptorConfig config) {
        if (config == null) {
            getPreference().edit().remove(HttpInterceptorSettingConfig).apply();
        } else {
            getPreference().edit().putString(HttpInterceptorSettingConfig, new JsonSerializer().serialize(config)).apply();
        }
    }

    @Override // com.cccis.cccone.app.preferences.IRFSharedPreferences
    public HttpInterceptorConfig getHttpInterceptorConfig() {
        String string = getPreference().getString(HttpInterceptorSettingConfig, null);
        String str = string;
        if (str == null || str.length() == 0) {
            return null;
        }
        return (HttpInterceptorConfig) new JsonSerializer().deserialize(string, HttpInterceptorConfig.class);
    }

    /* JADX INFO: compiled from: RFSharedPreferences.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/cccis/cccone/app/preferences/RFSharedPreferences$Factory;", "", "preferencesSystemName", "", "<init>", "(Ljava/lang/String;)V", "create", "Lcom/cccis/cccone/app/preferences/RFSharedPreferences;", "app", "Landroid/app/Application;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Factory {
        public static final int $stable = 0;
        private final String preferencesSystemName;

        public Factory(String preferencesSystemName) {
            Intrinsics.checkNotNullParameter(preferencesSystemName, "preferencesSystemName");
            this.preferencesSystemName = preferencesSystemName;
        }

        public final RFSharedPreferences create(Application app) {
            Intrinsics.checkNotNullParameter(app, "app");
            return new RFSharedPreferences(app, this.preferencesSystemName);
        }
    }
}
