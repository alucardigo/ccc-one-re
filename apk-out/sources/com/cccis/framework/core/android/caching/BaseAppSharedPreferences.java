package com.cccis.framework.core.android.caching;

import android.app.Application;
import android.content.SharedPreferences;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BaseAppSharedPreferences.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0016\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u0005H\u0002J\u0010\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0012\u001a\u00020\u0005H\u0016J\u0018\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u0014H\u0016R\u001a\u0010\b\u001a\u00020\u0005X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u00020\u000eX\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0018"}, d2 = {"Lcom/cccis/framework/core/android/caching/BaseAppSharedPreferences;", "Lcom/cccis/framework/core/android/caching/IAppSharedPreferences;", "app", "Landroid/app/Application;", "preferencesSystemName", "", "<init>", "(Landroid/app/Application;Ljava/lang/String;)V", "deniedPermissionPrefix", "getDeniedPermissionPrefix", "()Ljava/lang/String;", "setDeniedPermissionPrefix", "(Ljava/lang/String;)V", "preference", "Landroid/content/SharedPreferences;", "getPreference", "()Landroid/content/SharedPreferences;", "hasPermissionBeenRejectedKey", "permission", "hasPermissionBeenRejected", "", "setPermissionRejected", "", "rejected", "FrameworkCore"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class BaseAppSharedPreferences implements IAppSharedPreferences {
    private String deniedPermissionPrefix;
    private final SharedPreferences preference;

    public BaseAppSharedPreferences(Application app, String preferencesSystemName) {
        Intrinsics.checkNotNullParameter(app, "app");
        Intrinsics.checkNotNullParameter(preferencesSystemName, "preferencesSystemName");
        this.deniedPermissionPrefix = "denied_permission";
        SharedPreferences sharedPreferences = app.getSharedPreferences(preferencesSystemName, 0);
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
        this.preference = sharedPreferences;
    }

    @Override // com.cccis.framework.core.android.caching.IAppSharedPreferences
    public String getDeniedPermissionPrefix() {
        return this.deniedPermissionPrefix;
    }

    @Override // com.cccis.framework.core.android.caching.IAppSharedPreferences
    public void setDeniedPermissionPrefix(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.deniedPermissionPrefix = str;
    }

    protected final SharedPreferences getPreference() {
        return this.preference;
    }

    private final String hasPermissionBeenRejectedKey(String permission) {
        return getDeniedPermissionPrefix() + "_" + permission;
    }

    @Override // com.cccis.framework.core.android.caching.IAppSharedPreferences
    public boolean hasPermissionBeenRejected(String permission) {
        Intrinsics.checkNotNullParameter(permission, "permission");
        return this.preference.getBoolean(hasPermissionBeenRejectedKey(permission), false);
    }

    @Override // com.cccis.framework.core.android.caching.IAppSharedPreferences
    public void setPermissionRejected(String permission, boolean rejected) {
        Intrinsics.checkNotNullParameter(permission, "permission");
        this.preference.edit().putBoolean(hasPermissionBeenRejectedKey(permission), rejected).apply();
    }
}
