package com.cccis.framework.core.android.security;

import android.app.Activity;
import kotlin.Metadata;

/* JADX INFO: compiled from: PermissionService.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0010\u0015\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u0005H&J\u001b\u0010\b\u001a\u00020\u00072\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\nH&¢\u0006\u0002\u0010\u000bJ#\u0010\f\u001a\u00020\u00072\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\n2\u0006\u0010\r\u001a\u00020\u000eH&¢\u0006\u0002\u0010\u000fJ\u0018\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u0012H&¨\u0006\u0013À\u0006\u0003"}, d2 = {"Lcom/cccis/framework/core/android/security/IPermissionService;", "", "hasPermission", "", "permission", "", "setRejectedPermission", "", "setRejectedPermissions", "permissions", "", "([Ljava/lang/String;)V", "updatePermissions", "grantResults", "", "([Ljava/lang/String;[I)V", "isNeverAskAgainPermission", "activity", "Landroid/app/Activity;", "FrameworkCore"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface IPermissionService {
    boolean hasPermission(String permission);

    boolean isNeverAskAgainPermission(String permission, Activity activity);

    void setRejectedPermission(String permission);

    void setRejectedPermissions(String[] permissions);

    void updatePermissions(String[] permissions, int[] grantResults);
}
