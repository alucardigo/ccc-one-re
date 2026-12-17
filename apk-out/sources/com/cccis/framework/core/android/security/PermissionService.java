package com.cccis.framework.core.android.security;

import android.app.Activity;
import android.app.Application;
import androidx.core.content.ContextCompat;
import com.cccis.framework.core.android.caching.IAppSharedPreferences;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PermissionService.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0004\n\u0002\u0010\u0015\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\u001b\u0010\f\u001a\u00020\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000b0\u000fH\u0016¢\u0006\u0002\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u000bH\u0016J#\u0010\u0012\u001a\u00020\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000b0\u000f2\u0006\u0010\u0013\u001a\u00020\u0014H\u0016¢\u0006\u0002\u0010\u0015J\u0018\u0010\u0016\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0017\u001a\u00020\u0018H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/cccis/framework/core/android/security/PermissionService;", "Lcom/cccis/framework/core/android/security/IPermissionService;", "app", "Landroid/app/Application;", "sharedPreferences", "Lcom/cccis/framework/core/android/caching/IAppSharedPreferences;", "<init>", "(Landroid/app/Application;Lcom/cccis/framework/core/android/caching/IAppSharedPreferences;)V", "hasPermission", "", "permission", "", "setRejectedPermissions", "", "permissions", "", "([Ljava/lang/String;)V", "setRejectedPermission", "updatePermissions", "grantResults", "", "([Ljava/lang/String;[I)V", "isNeverAskAgainPermission", "activity", "Landroid/app/Activity;", "FrameworkCore"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class PermissionService implements IPermissionService {
    private final Application app;
    private final IAppSharedPreferences sharedPreferences;

    public PermissionService(Application app, IAppSharedPreferences sharedPreferences) {
        Intrinsics.checkNotNullParameter(app, "app");
        Intrinsics.checkNotNullParameter(sharedPreferences, "sharedPreferences");
        this.app = app;
        this.sharedPreferences = sharedPreferences;
    }

    @Override // com.cccis.framework.core.android.security.IPermissionService
    public boolean hasPermission(String permission) {
        Intrinsics.checkNotNullParameter(permission, "permission");
        return ContextCompat.checkSelfPermission(this.app, permission) == 0;
    }

    @Override // com.cccis.framework.core.android.security.IPermissionService
    public void setRejectedPermission(String permission) {
        Intrinsics.checkNotNullParameter(permission, "permission");
        this.sharedPreferences.setPermissionRejected(permission, true);
    }

    @Override // com.cccis.framework.core.android.security.IPermissionService
    public boolean isNeverAskAgainPermission(String permission, Activity activity) {
        Intrinsics.checkNotNullParameter(permission, "permission");
        Intrinsics.checkNotNullParameter(activity, "activity");
        boolean zHasPermission = hasPermission(permission);
        IAppSharedPreferences iAppSharedPreferences = this.sharedPreferences;
        if (!zHasPermission) {
            return iAppSharedPreferences.hasPermissionBeenRejected(permission) && !activity.shouldShowRequestPermissionRationale(permission);
        }
        iAppSharedPreferences.setPermissionRejected(permission, false);
        return false;
    }

    @Override // com.cccis.framework.core.android.security.IPermissionService
    public void setRejectedPermissions(String[] permissions) {
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        for (String str : permissions) {
            this.sharedPreferences.setPermissionRejected(str, true);
        }
    }

    @Override // com.cccis.framework.core.android.security.IPermissionService
    public void updatePermissions(String[] permissions, int[] grantResults) {
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        Intrinsics.checkNotNullParameter(grantResults, "grantResults");
        int length = permissions.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            String str = permissions[i];
            int i3 = i2 + 1;
            Integer orNull = ArraysKt.getOrNull(grantResults, i2);
            if (orNull != null && orNull.intValue() == -1) {
                setRejectedPermission(str);
            }
            i++;
            i2 = i3;
        }
    }
}
