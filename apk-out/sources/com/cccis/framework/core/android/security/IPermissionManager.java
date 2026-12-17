package com.cccis.framework.core.android.security;

import android.app.Activity;
import io.ktor.http.LinkHeader;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: PermissionManager.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0010\u0015\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J(\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u0005H&J\u001e\u0010\n\u001a\u00020\u00032\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u0006\u001a\u00020\u0007H&J\u0010\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0004\u001a\u00020\u0005H&J\u001b\u0010\u0017\u001a\u00020\u00162\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00050\u0019H&¢\u0006\u0002\u0010\u001aJ#\u0010\u001b\u001a\u00020\u00162\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00050\u00192\u0006\u0010\u001c\u001a\u00020\u001dH&¢\u0006\u0002\u0010\u001eJ\u0018\u0010\u001f\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010 \u001a\u00020!H&R\u0018\u0010\u000e\u001a\u00020\u000fX¦\u000e¢\u0006\f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013¨\u0006\"À\u0006\u0003"}, d2 = {"Lcom/cccis/framework/core/android/security/IPermissionManager;", "", "requestPermission", "", "permission", "", "permissionRequestCode", "", "reason", LinkHeader.Parameters.Title, "requestPermissions", "permissionRequests", "", "Lcom/cccis/framework/core/android/security/PermissionRequestInfo;", "delegate", "Lcom/cccis/framework/core/android/security/PermissionManagerDelegate;", "getDelegate", "()Lcom/cccis/framework/core/android/security/PermissionManagerDelegate;", "setDelegate", "(Lcom/cccis/framework/core/android/security/PermissionManagerDelegate;)V", "hasPermission", "setRejectedPermission", "", "setRejectedPermissions", "permissions", "", "([Ljava/lang/String;)V", "updatePermissions", "grantResults", "", "([Ljava/lang/String;[I)V", "isNeverAskAgainPermission", "activity", "Landroid/app/Activity;", "FrameworkCore"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface IPermissionManager {
    PermissionManagerDelegate getDelegate();

    boolean hasPermission(String permission);

    boolean isNeverAskAgainPermission(String permission, Activity activity);

    boolean requestPermission(String permission, int permissionRequestCode, String reason, String title);

    boolean requestPermissions(List<PermissionRequestInfo> permissionRequests, int permissionRequestCode);

    void setDelegate(PermissionManagerDelegate permissionManagerDelegate);

    void setRejectedPermission(String permission);

    void setRejectedPermissions(String[] permissions);

    void updatePermissions(String[] permissions, int[] grantResults);
}
