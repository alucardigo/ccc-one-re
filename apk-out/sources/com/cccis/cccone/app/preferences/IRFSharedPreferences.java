package com.cccis.cccone.app.preferences;

import com.cccis.cccone.xrfmobile.services.core.HttpInterceptorConfig;
import com.cccis.framework.core.android.caching.IAppSharedPreferences;
import kotlin.Metadata;

/* JADX INFO: compiled from: RFSharedPreferences.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\r\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0006\u001a\u00020\u0005H&J\b\u0010\t\u001a\u00020\u0005H&J\b\u0010\n\u001a\u00020\u0005H&J\u0010\u0010\u000b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\rH&J\b\u0010\u000e\u001a\u00020\rH&J\b\u0010\u000f\u001a\u00020\u0005H&J\u0010\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u0003H&J\b\u0010\u0012\u001a\u00020\u0003H&J\b\u0010\u0013\u001a\u00020\u0005H&J\b\u0010\u0014\u001a\u00020\u0003H&J\b\u0010\u0015\u001a\u00020\u0005H&J\b\u0010\u0016\u001a\u00020\u0003H&J\b\u0010\u0017\u001a\u00020\u0005H&J\b\u0010\u0018\u001a\u00020\u0005H&J\u0010\u0010\u0019\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u001bH&J\n\u0010\u001c\u001a\u0004\u0018\u00010\u001bH&J\b\u0010\u001d\u001a\u00020\u0005H&J\u0010\u0010\u001e\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u001bH&J\n\u0010\u001f\u001a\u0004\u0018\u00010\u001bH&J\b\u0010 \u001a\u00020\u0005H&J\u0012\u0010!\u001a\u00020\u00052\b\u0010\"\u001a\u0004\u0018\u00010#H&J\n\u0010$\u001a\u0004\u0018\u00010#H&R\u0012\u0010\u0007\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006%À\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/app/preferences/IRFSharedPreferences;", "Lcom/cccis/framework/core/android/caching/IAppSharedPreferences;", "isAddPhotoCancelled", "", "cancelAddPhoto", "", "clearCancelAddPhoto", "isRecentWorkfilesExpanded", "()Z", "clearRecentWorkfilesExpanded", "setRecentWorkfilesExpanded", "storeWorkfileIdForLaunch", "id", "", "getWorkfileIdForLaunch", "clearWorkfileIdForLaunch", "storeNotificationPermissionAfterStartup", "ask", "getNotificationPermissionAfterStartup", "clearNotificationPermissionAfterStartup", "hasAskedLocationPermission", "locationPermissionAsked", "isNewWorkFileJustCreated", "newWorkFileCreated", "clearNewWorkFileCreatedFlag", "setExistingPredictionMock", "value", "", "getExistingPredictionMock", "clearExistingPredictionMock", "setReturnPredictionMock", "getReturnPredictionMock", "clearReturnPredictionMock", "setHttpInterceptorConfig", "config", "Lcom/cccis/cccone/xrfmobile/services/core/HttpInterceptorConfig;", "getHttpInterceptorConfig", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface IRFSharedPreferences extends IAppSharedPreferences {
    void cancelAddPhoto();

    void clearCancelAddPhoto();

    void clearExistingPredictionMock();

    void clearNewWorkFileCreatedFlag();

    void clearNotificationPermissionAfterStartup();

    void clearRecentWorkfilesExpanded();

    void clearReturnPredictionMock();

    void clearWorkfileIdForLaunch();

    String getExistingPredictionMock();

    HttpInterceptorConfig getHttpInterceptorConfig();

    boolean getNotificationPermissionAfterStartup();

    String getReturnPredictionMock();

    long getWorkfileIdForLaunch();

    boolean hasAskedLocationPermission();

    boolean isAddPhotoCancelled();

    boolean isNewWorkFileJustCreated();

    boolean isRecentWorkfilesExpanded();

    void locationPermissionAsked();

    void newWorkFileCreated();

    void setExistingPredictionMock(String value);

    void setHttpInterceptorConfig(HttpInterceptorConfig config);

    void setRecentWorkfilesExpanded();

    void setReturnPredictionMock(String value);

    void storeNotificationPermissionAfterStartup(boolean ask);

    void storeWorkfileIdForLaunch(long id);
}
