package com.cccis.cccone.views.workFile.menu.addPhoto;

import android.content.DialogInterface;
import android.view.View;
import androidx.core.app.NotificationCompat;
import com.cccis.cccone.app.ui.viewControllers.ActivityViewController;
import com.cccis.cccone.app.ui.views.alerts.error.ErrorAlertType;
import com.cccis.cccone.views.workFile.photoCapture.IPhotoCaptureControllerFactory;
import com.cccis.cccone.views.workFile.photoCapture.PhotoCaptureStatus;
import com.cccis.cccone.views.workFile.photoCapture.WorkfilePhotoCaptureContext;
import com.cccis.cccone.views.workFile.photoCapture.controller.IPhotoCaptureDelegate;
import com.cccis.cccone.views.workFile.photoCapture.controller.WorkfilePhotoCaptureController;
import com.cccis.cccone.views.workFile.photoCapture.controller.WorkfilePhotoCaptureControllerKt;
import com.cccis.framework.core.android.net.DeviceOfflineException;
import com.cccis.framework.core.android.net.NetworkConnectivityService;
import com.cccis.framework.ui.android.BaseActivity;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MenuPhotoCaptureViewController.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u0004B?\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u000e\u0010\b\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0001\u0012\u0016\b\u0002\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nj\u0004\u0018\u0001`\f¢\u0006\u0004\b\r\u0010\u000eJ\b\u0010#\u001a\u00020\u000bH\u0014J\u0010\u0010$\u001a\u00020\u000b2\u0006\u0010%\u001a\u00020&H\u0016J\u000e\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020*J\u000e\u0010+\u001a\u00020(2\u0006\u0010)\u001a\u00020*R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u001c\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nj\u0004\u0018\u0001`\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u0011\u001a\u00020\u00128\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001e\u0010\u0017\u001a\u00020\u00188\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u001a\u0010\u001d\u001a\u00020\u001eX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"¨\u0006,"}, d2 = {"Lcom/cccis/cccone/views/workFile/menu/addPhoto/MenuPhotoCaptureViewController;", "Lcom/cccis/cccone/app/ui/viewControllers/ActivityViewController;", "Lcom/cccis/framework/ui/android/BaseActivity;", "Landroid/view/View;", "Lcom/cccis/cccone/views/workFile/photoCapture/controller/IPhotoCaptureDelegate;", "act", "delegate", "Lcom/cccis/cccone/views/workFile/menu/addPhoto/AddPhotoFromMenuDelegate;", "parent", "completion", "Lkotlin/Function0;", "", "Lcom/cccis/cccone/views/workFile/menu/addPhoto/CompletionBlock;", "<init>", "(Lcom/cccis/framework/ui/android/BaseActivity;Lcom/cccis/cccone/views/workFile/menu/addPhoto/AddPhotoFromMenuDelegate;Lcom/cccis/cccone/app/ui/viewControllers/ActivityViewController;Lkotlin/jvm/functions/Function0;)V", "getDelegate", "()Lcom/cccis/cccone/views/workFile/menu/addPhoto/AddPhotoFromMenuDelegate;", "networkService", "Lcom/cccis/framework/core/android/net/NetworkConnectivityService;", "getNetworkService", "()Lcom/cccis/framework/core/android/net/NetworkConnectivityService;", "setNetworkService", "(Lcom/cccis/framework/core/android/net/NetworkConnectivityService;)V", "photoCaptureControllerFactory", "Lcom/cccis/cccone/views/workFile/photoCapture/IPhotoCaptureControllerFactory;", "getPhotoCaptureControllerFactory", "()Lcom/cccis/cccone/views/workFile/photoCapture/IPhotoCaptureControllerFactory;", "setPhotoCaptureControllerFactory", "(Lcom/cccis/cccone/views/workFile/photoCapture/IPhotoCaptureControllerFactory;)V", "photoCaptureController", "Lcom/cccis/cccone/views/workFile/photoCapture/controller/WorkfilePhotoCaptureController;", "getPhotoCaptureController", "()Lcom/cccis/cccone/views/workFile/photoCapture/controller/WorkfilePhotoCaptureController;", "setPhotoCaptureController", "(Lcom/cccis/cccone/views/workFile/photoCapture/controller/WorkfilePhotoCaptureController;)V", "run", "onPhotoCaptureSessionEnded", NotificationCompat.CATEGORY_STATUS, "Lcom/cccis/cccone/views/workFile/photoCapture/PhotoCaptureStatus;", "addPhotoFromCameraFromMenu", "", "captureContext", "Lcom/cccis/cccone/views/workFile/photoCapture/WorkfilePhotoCaptureContext;", "addPhotoFromLibraryFromMenu", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class MenuPhotoCaptureViewController extends ActivityViewController<BaseActivity, View> implements IPhotoCaptureDelegate {
    public static final int $stable = 8;
    private final Function0<Unit> completion;
    private final AddPhotoFromMenuDelegate delegate;

    @Inject
    public NetworkConnectivityService networkService;
    public WorkfilePhotoCaptureController photoCaptureController;

    @Inject
    public IPhotoCaptureControllerFactory photoCaptureControllerFactory;

    public /* synthetic */ MenuPhotoCaptureViewController(BaseActivity baseActivity, AddPhotoFromMenuDelegate addPhotoFromMenuDelegate, ActivityViewController activityViewController, Function0 function0, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(baseActivity, addPhotoFromMenuDelegate, activityViewController, (i & 8) != 0 ? null : function0);
    }

    public final AddPhotoFromMenuDelegate getDelegate() {
        return this.delegate;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MenuPhotoCaptureViewController(BaseActivity act, AddPhotoFromMenuDelegate delegate, ActivityViewController<?, ?> parent, Function0<Unit> function0) {
        super(act, new View(act), parent);
        Intrinsics.checkNotNullParameter(act, "act");
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        Intrinsics.checkNotNullParameter(parent, "parent");
        this.delegate = delegate;
        this.completion = function0;
    }

    public final NetworkConnectivityService getNetworkService() {
        NetworkConnectivityService networkConnectivityService = this.networkService;
        if (networkConnectivityService != null) {
            return networkConnectivityService;
        }
        Intrinsics.throwUninitializedPropertyAccessException("networkService");
        return null;
    }

    public final void setNetworkService(NetworkConnectivityService networkConnectivityService) {
        Intrinsics.checkNotNullParameter(networkConnectivityService, "<set-?>");
        this.networkService = networkConnectivityService;
    }

    public final IPhotoCaptureControllerFactory getPhotoCaptureControllerFactory() {
        IPhotoCaptureControllerFactory iPhotoCaptureControllerFactory = this.photoCaptureControllerFactory;
        if (iPhotoCaptureControllerFactory != null) {
            return iPhotoCaptureControllerFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("photoCaptureControllerFactory");
        return null;
    }

    public final void setPhotoCaptureControllerFactory(IPhotoCaptureControllerFactory iPhotoCaptureControllerFactory) {
        Intrinsics.checkNotNullParameter(iPhotoCaptureControllerFactory, "<set-?>");
        this.photoCaptureControllerFactory = iPhotoCaptureControllerFactory;
    }

    public final WorkfilePhotoCaptureController getPhotoCaptureController() {
        WorkfilePhotoCaptureController workfilePhotoCaptureController = this.photoCaptureController;
        if (workfilePhotoCaptureController != null) {
            return workfilePhotoCaptureController;
        }
        Intrinsics.throwUninitializedPropertyAccessException("photoCaptureController");
        return null;
    }

    public final void setPhotoCaptureController(WorkfilePhotoCaptureController workfilePhotoCaptureController) {
        Intrinsics.checkNotNullParameter(workfilePhotoCaptureController, "<set-?>");
        this.photoCaptureController = workfilePhotoCaptureController;
    }

    @Override // com.cccis.framework.ui.android.ViewController
    protected void run() {
        setPhotoCaptureController(getPhotoCaptureControllerFactory().createInstance(this, this));
        getPhotoCaptureController().execute();
        addViewController(getPhotoCaptureController());
    }

    @Override // com.cccis.cccone.views.workFile.photoCapture.controller.IPhotoCaptureDelegate
    public void onPhotoCaptureSessionEnded(PhotoCaptureStatus status) {
        Intrinsics.checkNotNullParameter(status, "status");
        Function0<Unit> function0 = this.completion;
        if (function0 != null) {
            function0.invoke();
        }
    }

    public final boolean addPhotoFromCameraFromMenu(WorkfilePhotoCaptureContext captureContext) {
        Intrinsics.checkNotNullParameter(captureContext, "captureContext");
        try {
            return getPhotoCaptureController().startSession(captureContext);
        } catch (Exception e) {
            this.appDialog.displayError(e, "Failed to add photo from camera", null, new DialogInterface.OnDismissListener() { // from class: com.cccis.cccone.views.workFile.menu.addPhoto.MenuPhotoCaptureViewController$$ExternalSyntheticLambda0
                @Override // android.content.DialogInterface.OnDismissListener
                public final void onDismiss(DialogInterface dialogInterface) {
                    this.f$0.getPhotoCaptureController().endSessionByCancellation();
                }
            });
            return false;
        }
    }

    public final boolean addPhotoFromLibraryFromMenu(WorkfilePhotoCaptureContext captureContext) {
        Intrinsics.checkNotNullParameter(captureContext, "captureContext");
        try {
            if (getNetworkService().isDeviceOnline()) {
                return getPhotoCaptureController().startSession(captureContext);
            }
            throw new DeviceOfflineException();
        } catch (Exception e) {
            if (e instanceof DeviceOfflineException) {
                this.appDialog.displayAlertBar(WorkfilePhotoCaptureControllerKt.IMPORT_PHOTO_OFFLINE_ERROR_MESSAGE, ErrorAlertType.InternetConnection.toString());
                return false;
            }
            this.appDialog.displayError(e, "Failed to add photo from library");
            return false;
        }
    }
}
