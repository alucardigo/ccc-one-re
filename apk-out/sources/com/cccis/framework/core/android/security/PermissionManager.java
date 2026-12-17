package com.cccis.framework.core.android.security;

import android.app.Activity;
import androidx.core.app.ActivityCompat;
import androidx.core.app.NotificationCompat;
import com.cccis.framework.core.common.api.Tracer;
import io.ktor.http.LinkHeader;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PermissionManager.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0004\n\u0002\u0010\u0015\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J\u001b\u0010\u0012\u001a\u00020\u00132\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00110\u0015H\u0016¢\u0006\u0002\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J#\u0010\u0018\u001a\u00020\u00132\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00110\u00152\u0006\u0010\u0019\u001a\u00020\u001aH\u0016¢\u0006\u0002\u0010\u001bJ\u0018\u0010\u001c\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0002\u001a\u00020\u0003H\u0016J\u001e\u0010\u001d\u001a\u00020\u000f2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020 0\u001f2\u0006\u0010!\u001a\u00020\"H\u0016J(\u0010#\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010!\u001a\u00020\"2\u0006\u0010$\u001a\u00020\u00112\u0006\u0010%\u001a\u00020\u0011H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0004\u001a\u00020\u0005X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006&"}, d2 = {"Lcom/cccis/framework/core/android/security/PermissionManager;", "Lcom/cccis/framework/core/android/security/IPermissionManager;", "activity", "Landroid/app/Activity;", "delegate", "Lcom/cccis/framework/core/android/security/PermissionManagerDelegate;", NotificationCompat.CATEGORY_SERVICE, "Lcom/cccis/framework/core/android/security/IPermissionService;", "<init>", "(Landroid/app/Activity;Lcom/cccis/framework/core/android/security/PermissionManagerDelegate;Lcom/cccis/framework/core/android/security/IPermissionService;)V", "getDelegate", "()Lcom/cccis/framework/core/android/security/PermissionManagerDelegate;", "setDelegate", "(Lcom/cccis/framework/core/android/security/PermissionManagerDelegate;)V", "hasPermission", "", "permission", "", "setRejectedPermissions", "", "permissions", "", "([Ljava/lang/String;)V", "setRejectedPermission", "updatePermissions", "grantResults", "", "([Ljava/lang/String;[I)V", "isNeverAskAgainPermission", "requestPermissions", "permissionRequests", "", "Lcom/cccis/framework/core/android/security/PermissionRequestInfo;", "permissionRequestCode", "", "requestPermission", "reason", LinkHeader.Parameters.Title, "FrameworkCore"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class PermissionManager implements IPermissionManager {
    private final Activity activity;
    private PermissionManagerDelegate delegate;
    private final IPermissionService service;

    public PermissionManager(Activity activity, PermissionManagerDelegate delegate, IPermissionService service) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        Intrinsics.checkNotNullParameter(service, "service");
        this.activity = activity;
        this.delegate = delegate;
        this.service = service;
    }

    @Override // com.cccis.framework.core.android.security.IPermissionManager
    public PermissionManagerDelegate getDelegate() {
        return this.delegate;
    }

    @Override // com.cccis.framework.core.android.security.IPermissionManager
    public void setDelegate(PermissionManagerDelegate permissionManagerDelegate) {
        Intrinsics.checkNotNullParameter(permissionManagerDelegate, "<set-?>");
        this.delegate = permissionManagerDelegate;
    }

    @Override // com.cccis.framework.core.android.security.IPermissionManager
    public boolean hasPermission(String permission) {
        Intrinsics.checkNotNullParameter(permission, "permission");
        return this.service.hasPermission(permission);
    }

    @Override // com.cccis.framework.core.android.security.IPermissionManager
    public void setRejectedPermissions(String[] permissions) {
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        this.service.setRejectedPermissions(permissions);
    }

    @Override // com.cccis.framework.core.android.security.IPermissionManager
    public void setRejectedPermission(String permission) {
        Intrinsics.checkNotNullParameter(permission, "permission");
        this.service.setRejectedPermission(permission);
    }

    @Override // com.cccis.framework.core.android.security.IPermissionManager
    public void updatePermissions(String[] permissions, int[] grantResults) {
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        Intrinsics.checkNotNullParameter(grantResults, "grantResults");
        this.service.updatePermissions(permissions, grantResults);
    }

    @Override // com.cccis.framework.core.android.security.IPermissionManager
    public boolean isNeverAskAgainPermission(String permission, Activity activity) {
        Intrinsics.checkNotNullParameter(permission, "permission");
        Intrinsics.checkNotNullParameter(activity, "activity");
        return this.service.isNeverAskAgainPermission(permission, activity);
    }

    @Override // com.cccis.framework.core.android.security.IPermissionManager
    public boolean requestPermissions(List<PermissionRequestInfo> permissionRequests, int permissionRequestCode) {
        Intrinsics.checkNotNullParameter(permissionRequests, "permissionRequests");
        ArrayList arrayList = new ArrayList();
        for (PermissionRequestInfo permissionRequestInfo : permissionRequests) {
            if (!hasPermission(permissionRequestInfo.name)) {
                arrayList.add(permissionRequestInfo.name);
            }
        }
        arrayList.toArray(new String[0]);
        for (PermissionRequestInfo permissionRequestInfo2 : permissionRequests) {
            if (!requestPermission(permissionRequestInfo2.name, permissionRequestCode, permissionRequestInfo2.requestReason, permissionRequestInfo2.requestTitle)) {
                return false;
            }
        }
        return true;
    }

    @Override // com.cccis.framework.core.android.security.IPermissionManager
    public boolean requestPermission(String permission, final int permissionRequestCode, String reason, String title) {
        Intrinsics.checkNotNullParameter(permission, "permission");
        Intrinsics.checkNotNullParameter(reason, "reason");
        Intrinsics.checkNotNullParameter(title, "title");
        final String[] strArr = {permission};
        if (hasPermission(permission)) {
            return true;
        }
        if (ActivityCompat.shouldShowRequestPermissionRationale(this.activity, permission)) {
            getDelegate().showPermissionsErrorNotice(reason, title, new Function0() { // from class: com.cccis.framework.core.android.security.PermissionManager$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return PermissionManager.requestPermission$lambda$0(this.f$0, strArr, permissionRequestCode);
                }
            });
            return false;
        }
        ActivityCompat.requestPermissions(this.activity, strArr, permissionRequestCode);
        return false;
    }

    static final Unit requestPermission$lambda$0(PermissionManager permissionManager, String[] strArr, int i) {
        Tracer.traceDebug("Requesting permission again...", new Object[0]);
        ActivityCompat.requestPermissions(permissionManager.activity, strArr, i);
        return Unit.INSTANCE;
    }
}
