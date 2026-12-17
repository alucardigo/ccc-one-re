package com.cccis.cccone.views.workFile.photoCapture;

import android.content.DialogInterface;
import com.cccis.cccone.constants.AppPermissions;
import com.cccis.framework.camera.core.ICameraPermissionDelegate;
import com.cccis.framework.core.android.security.IPermissionManager;
import com.cccis.framework.core.android.security.PermissionRequestInfo;
import com.cccis.framework.ui.android.ApplicationDialog;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CameraPermissionDelegate.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\b\u001a\u00020\tH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/cccis/cccone/views/workFile/photoCapture/CameraPermissionDelegate;", "Lcom/cccis/framework/camera/core/ICameraPermissionDelegate;", "permissionManager", "Lcom/cccis/framework/core/android/security/IPermissionManager;", "appDialog", "Lcom/cccis/framework/ui/android/ApplicationDialog;", "<init>", "(Lcom/cccis/framework/core/android/security/IPermissionManager;Lcom/cccis/framework/ui/android/ApplicationDialog;)V", "onMissingCameraPermission", "", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class CameraPermissionDelegate implements ICameraPermissionDelegate {
    public static final int $stable = 8;
    private final ApplicationDialog appDialog;
    private final IPermissionManager permissionManager;

    public CameraPermissionDelegate(IPermissionManager permissionManager, ApplicationDialog appDialog) {
        Intrinsics.checkNotNullParameter(permissionManager, "permissionManager");
        Intrinsics.checkNotNullParameter(appDialog, "appDialog");
        this.permissionManager = permissionManager;
        this.appDialog = appDialog;
    }

    @Override // com.cccis.framework.camera.core.ICameraPermissionDelegate
    public void onMissingCameraPermission() {
        this.appDialog.displayAlertBar(AppPermissions.Camera.PERMISSION_REQUEST_REASON, AppPermissions.PERMISSION_REQUEST_TITLE, new DialogInterface.OnDismissListener() { // from class: com.cccis.cccone.views.workFile.photoCapture.CameraPermissionDelegate$$ExternalSyntheticLambda0
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                this.f$0.permissionManager.requestPermissions(CollectionsKt.listOf(new PermissionRequestInfo("android.permission.CAMERA", AppPermissions.Camera.PERMISSION_REQUEST_REASON, AppPermissions.PERMISSION_REQUEST_TITLE)), 10);
            }
        });
    }
}
