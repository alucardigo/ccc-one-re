package com.cccis.cccone.views.navigationHub.user_profile;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Bitmap;
import android.view.View;
import com.cccis.cccone.app.camera.IPhotoCaptureContext;
import com.cccis.cccone.app.camera.PhotoCaptureContext;
import com.cccis.cccone.app.ui.viewControllers.ActivityViewController;
import com.cccis.cccone.app.ui.viewControllers.PhotoCaptureController;
import com.cccis.cccone.app.ui.viewControllers.PhotoCaptureDelegate;
import com.cccis.cccone.p002domainobjects.PhotoCaptureSource;
import com.cccis.cccone.services.attachment.AttachmentService;
import com.cccis.cccone.views.navigationHub.user_profile.cameraPreview.MyAccountPreviewPhotoActivity;
import com.cccis.framework.core.common.api.Tracer;
import com.cccis.framework.core.common.app.SharedStateManager;
import com.cccis.framework.core.common.caching.BitmapCache;
import com.cccis.framework.core.common.exceptions.CCCException;
import com.cccis.framework.ui.R;
import com.cccis.framework.ui.android.UINavigator;
import com.google.firebase.messaging.Constants;
import io.ktor.http.ContentType;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: UserProfilePhotoCaptureController.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u009a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 P2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u0004:\u0002OPB'\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0001\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\b\u0010+\u001a\u00020,H\u0014J\u0018\u0010-\u001a\u00020,2\u0006\u0010.\u001a\u00020/2\b\b\u0002\u00100\u001a\u000201J\b\u00102\u001a\u00020,H\u0016J\u0010\u00103\u001a\u00020,2\u0006\u00104\u001a\u000205H\u0016J \u00106\u001a\u00020,2\u0006\u00104\u001a\u0002052\u0006\u00107\u001a\u0002082\u0006\u00109\u001a\u000208H\u0016J\u0016\u0010:\u001a\u00020,2\f\u0010;\u001a\b\u0012\u0004\u0012\u0002050<H\u0016J\u0010\u0010=\u001a\u00020,2\u0006\u00104\u001a\u000205H\u0002J\u0010\u0010>\u001a\u00020,2\u0006\u0010?\u001a\u00020@H\u0016J\u0017\u0010A\u001a\u00020B2\b\u0010C\u001a\u0004\u0018\u000101H\u0016¢\u0006\u0002\u0010DJ\b\u0010E\u001a\u00020,H\u0002J\u0012\u0010F\u001a\u00020,2\b\b\u0002\u00100\u001a\u000201H\u0002J\u0012\u0010G\u001a\u00020,2\b\u00104\u001a\u0004\u0018\u000105H\u0002J\u0012\u0010H\u001a\u00020,2\b\u00104\u001a\u0004\u0018\u000105H\u0002J\"\u0010I\u001a\u00020,2\u0006\u0010J\u001a\u00020K2\u0006\u0010L\u001a\u00020K2\b\u0010M\u001a\u0004\u0018\u00010NH\u0016R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u000b\u001a\u00020\f8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001e\u0010\u0011\u001a\u00020\u00128\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001e\u0010\u0017\u001a\u00020\u00188\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u001e\u0010\u001d\u001a\u00020\u001e8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u001e\u0010#\u001a\u00020$8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\u000e\u0010)\u001a\u00020*X\u0082.¢\u0006\u0002\n\u0000¨\u0006Q"}, d2 = {"Lcom/cccis/cccone/views/navigationHub/user_profile/UserProfilePhotoCaptureController;", "Lcom/cccis/cccone/app/ui/viewControllers/ActivityViewController;", "Landroid/app/Activity;", "Landroid/view/View;", "Lcom/cccis/cccone/app/ui/viewControllers/PhotoCaptureDelegate;", "activity", "parent", "delegate", "Lcom/cccis/cccone/views/navigationHub/user_profile/UserProfilePhotoCaptureController$UserProfilePhotoCaptureDelegate;", "<init>", "(Landroid/app/Activity;Lcom/cccis/cccone/app/ui/viewControllers/ActivityViewController;Lcom/cccis/cccone/views/navigationHub/user_profile/UserProfilePhotoCaptureController$UserProfilePhotoCaptureDelegate;)V", "sharedStateManager", "Lcom/cccis/framework/core/common/app/SharedStateManager;", "getSharedStateManager", "()Lcom/cccis/framework/core/common/app/SharedStateManager;", "setSharedStateManager", "(Lcom/cccis/framework/core/common/app/SharedStateManager;)V", "userProfileViewModel", "Lcom/cccis/cccone/views/navigationHub/user_profile/UserProfileViewModel;", "getUserProfileViewModel", "()Lcom/cccis/cccone/views/navigationHub/user_profile/UserProfileViewModel;", "setUserProfileViewModel", "(Lcom/cccis/cccone/views/navigationHub/user_profile/UserProfileViewModel;)V", "attachmentService", "Lcom/cccis/cccone/services/attachment/AttachmentService;", "getAttachmentService", "()Lcom/cccis/cccone/services/attachment/AttachmentService;", "setAttachmentService", "(Lcom/cccis/cccone/services/attachment/AttachmentService;)V", "navigator", "Lcom/cccis/framework/ui/android/UINavigator;", "getNavigator", "()Lcom/cccis/framework/ui/android/UINavigator;", "setNavigator", "(Lcom/cccis/framework/ui/android/UINavigator;)V", "bitmapCache", "Lcom/cccis/framework/core/common/caching/BitmapCache;", "getBitmapCache", "()Lcom/cccis/framework/core/common/caching/BitmapCache;", "setBitmapCache", "(Lcom/cccis/framework/core/common/caching/BitmapCache;)V", "photoCaptureController", "Lcom/cccis/cccone/app/ui/viewControllers/PhotoCaptureController;", "run", "", "capturePhoto", "photoCaptureSource", "Lcom/cccis/cccone/domainobjects/PhotoCaptureSource;", "useFrontCamera", "", "onPhotoCaptureDismissed", "onPhotoProcessing", "guid", "", "onPhotoProcessed", ContentType.Image.TYPE, "Landroid/graphics/Bitmap;", "thumbnail", "onPhotosCaptured", "imageUris", "", "launchEulaDialog", "onPhotoError", "throwable", "", "createDefaultPhotoCaptureContext", "Lcom/cccis/cccone/app/camera/IPhotoCaptureContext;", "isRetake", "(Ljava/lang/Boolean;)Lcom/cccis/cccone/app/camera/IPhotoCaptureContext;", "onCapturePhotoFromLibrary", "onCapturePhotoFromCamera", "onCancel", "onUsePhoto", "onActivityResult", "requestCode", "", "resultCode", Constants.ScionAnalytics.MessageType.DATA_MESSAGE, "Landroid/content/Intent;", "UserProfilePhotoCaptureDelegate", "Companion", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class UserProfilePhotoCaptureController extends ActivityViewController<Activity, View> implements PhotoCaptureDelegate {
    public static final String GUID_NULL_AFTER_AGREEMENT_ERROR = "user-profile-image guid null after agreement";

    @Inject
    public AttachmentService attachmentService;

    @Inject
    public BitmapCache bitmapCache;
    private final UserProfilePhotoCaptureDelegate delegate;

    @Inject
    public UINavigator navigator;
    private PhotoCaptureController photoCaptureController;

    @Inject
    public SharedStateManager sharedStateManager;

    @Inject
    public UserProfileViewModel userProfileViewModel;
    public static final int $stable = 8;

    /* JADX INFO: compiled from: UserProfilePhotoCaptureController.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0012\u0010\u0006\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\tH&¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/views/navigationHub/user_profile/UserProfilePhotoCaptureController$UserProfilePhotoCaptureDelegate;", "", "onUserProfilePhotoSaved", "", "guid", "", "onUserProfilePhotoCancelled", "onUserProfilePhotoError", "throwable", "", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public interface UserProfilePhotoCaptureDelegate {
        void onUserProfilePhotoCancelled(String guid);

        void onUserProfilePhotoError(Throwable throwable);

        void onUserProfilePhotoSaved(String guid);
    }

    /* JADX INFO: compiled from: UserProfilePhotoCaptureController.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[PhotoCaptureSource.values().length];
            try {
                iArr[PhotoCaptureSource.Camera.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PhotoCaptureSource.Library.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Override // com.cccis.cccone.app.ui.viewControllers.PhotoCaptureDelegate
    public void onPhotoCaptureDismissed() {
    }

    @Override // com.cccis.cccone.app.ui.viewControllers.PhotoCaptureDelegate
    public void onPhotoProcessing(String guid) {
        Intrinsics.checkNotNullParameter(guid, "guid");
    }

    @Override // com.cccis.cccone.app.ui.viewControllers.PhotoCaptureDelegate
    public void onPhotosCaptured(List<String> imageUris) {
        Intrinsics.checkNotNullParameter(imageUris, "imageUris");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UserProfilePhotoCaptureController(Activity activity, ActivityViewController<?, ?> parent, UserProfilePhotoCaptureDelegate delegate) {
        super(activity, new View(activity), parent);
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.delegate = delegate;
    }

    public final SharedStateManager getSharedStateManager() {
        SharedStateManager sharedStateManager = this.sharedStateManager;
        if (sharedStateManager != null) {
            return sharedStateManager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("sharedStateManager");
        return null;
    }

    public final void setSharedStateManager(SharedStateManager sharedStateManager) {
        Intrinsics.checkNotNullParameter(sharedStateManager, "<set-?>");
        this.sharedStateManager = sharedStateManager;
    }

    public final UserProfileViewModel getUserProfileViewModel() {
        UserProfileViewModel userProfileViewModel = this.userProfileViewModel;
        if (userProfileViewModel != null) {
            return userProfileViewModel;
        }
        Intrinsics.throwUninitializedPropertyAccessException("userProfileViewModel");
        return null;
    }

    public final void setUserProfileViewModel(UserProfileViewModel userProfileViewModel) {
        Intrinsics.checkNotNullParameter(userProfileViewModel, "<set-?>");
        this.userProfileViewModel = userProfileViewModel;
    }

    public final AttachmentService getAttachmentService() {
        AttachmentService attachmentService = this.attachmentService;
        if (attachmentService != null) {
            return attachmentService;
        }
        Intrinsics.throwUninitializedPropertyAccessException("attachmentService");
        return null;
    }

    public final void setAttachmentService(AttachmentService attachmentService) {
        Intrinsics.checkNotNullParameter(attachmentService, "<set-?>");
        this.attachmentService = attachmentService;
    }

    public final UINavigator getNavigator() {
        UINavigator uINavigator = this.navigator;
        if (uINavigator != null) {
            return uINavigator;
        }
        Intrinsics.throwUninitializedPropertyAccessException("navigator");
        return null;
    }

    public final void setNavigator(UINavigator uINavigator) {
        Intrinsics.checkNotNullParameter(uINavigator, "<set-?>");
        this.navigator = uINavigator;
    }

    public final BitmapCache getBitmapCache() {
        BitmapCache bitmapCache = this.bitmapCache;
        if (bitmapCache != null) {
            return bitmapCache;
        }
        Intrinsics.throwUninitializedPropertyAccessException("bitmapCache");
        return null;
    }

    public final void setBitmapCache(BitmapCache bitmapCache) {
        Intrinsics.checkNotNullParameter(bitmapCache, "<set-?>");
        this.bitmapCache = bitmapCache;
    }

    @Override // com.cccis.framework.ui.android.ViewController
    protected void run() {
        TActivity activity = this.activity;
        Intrinsics.checkNotNullExpressionValue(activity, "activity");
        PhotoCaptureController photoCaptureController = new PhotoCaptureController(activity, this, this);
        this.photoCaptureController = photoCaptureController;
        photoCaptureController.setShouldTimeStampPhoto(false);
        PhotoCaptureController photoCaptureController2 = this.photoCaptureController;
        PhotoCaptureController photoCaptureController3 = null;
        if (photoCaptureController2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("photoCaptureController");
            photoCaptureController2 = null;
        }
        addViewController(photoCaptureController2);
        PhotoCaptureController photoCaptureController4 = this.photoCaptureController;
        if (photoCaptureController4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("photoCaptureController");
        } else {
            photoCaptureController3 = photoCaptureController4;
        }
        photoCaptureController3.execute();
    }

    public static /* synthetic */ void capturePhoto$default(UserProfilePhotoCaptureController userProfilePhotoCaptureController, PhotoCaptureSource photoCaptureSource, boolean z, int i, Object obj) throws CCCException {
        if ((i & 2) != 0) {
            z = false;
        }
        userProfilePhotoCaptureController.capturePhoto(photoCaptureSource, z);
    }

    public final void capturePhoto(PhotoCaptureSource photoCaptureSource, boolean useFrontCamera) throws CCCException {
        Intrinsics.checkNotNullParameter(photoCaptureSource, "photoCaptureSource");
        int i = WhenMappings.$EnumSwitchMapping$0[photoCaptureSource.ordinal()];
        if (i == 1) {
            onCapturePhotoFromCamera(useFrontCamera);
        } else {
            if (i == 2) {
                onCapturePhotoFromLibrary();
                return;
            }
            throw new CCCException("Camera and Photo Library are only supported for photo capturing.", null, 2, null);
        }
    }

    @Override // com.cccis.cccone.app.ui.viewControllers.PhotoCaptureDelegate
    public void onPhotoProcessed(String guid, Bitmap image, Bitmap thumbnail) {
        Intrinsics.checkNotNullParameter(guid, "guid");
        Intrinsics.checkNotNullParameter(image, "image");
        Intrinsics.checkNotNullParameter(thumbnail, "thumbnail");
        PhotoCaptureController photoCaptureController = this.photoCaptureController;
        if (photoCaptureController == null) {
            Intrinsics.throwUninitializedPropertyAccessException("photoCaptureController");
            photoCaptureController = null;
        }
        photoCaptureController.deactivate();
        launchEulaDialog(guid);
    }

    private final void launchEulaDialog(String guid) {
        getSharedStateManager().setItem(UserProfileViewModel.USER_PROFILE_VM_KEY, getUserProfileViewModel());
        try {
            getNavigator().setNextUI(MyAccountPreviewPhotoActivity.class).setEnterTransitionResourceId(R.anim.slide_in_bottom).setExitTransitionResourceId(R.anim.hold).setSubsequentTransitions(R.anim.hold, R.anim.slide_out_bottom).showNextUI(Integer.valueOf(MyAccountPreviewPhotoActivity.USER_PROFILE_AGREEMENT_REQUEST), MyAccountPreviewPhotoActivity.INSTANCE.createGuidBundle(guid));
        } catch (Exception e) {
            Tracer.traceError(e, "Unable to launch MyAccountPreviewPhotoActivity", new Object[0]);
        }
    }

    @Override // com.cccis.cccone.app.ui.viewControllers.PhotoCaptureDelegate
    public void onPhotoError(Throwable throwable) {
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        this.delegate.onUserProfilePhotoError(throwable);
    }

    @Override // com.cccis.cccone.app.ui.viewControllers.PhotoCaptureDelegate
    public IPhotoCaptureContext createDefaultPhotoCaptureContext(Boolean isRetake) {
        if (isRetake != null) {
            return new PhotoCaptureContext(isRetake.booleanValue(), false, 2, null);
        }
        return new PhotoCaptureContext(false, false, 2, null);
    }

    private final void onCapturePhotoFromLibrary() {
        PhotoCaptureController photoCaptureController = this.photoCaptureController;
        if (photoCaptureController == null) {
            Intrinsics.throwUninitializedPropertyAccessException("photoCaptureController");
            photoCaptureController = null;
        }
        photoCaptureController.showImagePickerForLibrary();
    }

    static /* synthetic */ void onCapturePhotoFromCamera$default(UserProfilePhotoCaptureController userProfilePhotoCaptureController, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        userProfilePhotoCaptureController.onCapturePhotoFromCamera(z);
    }

    private final void onCapturePhotoFromCamera(boolean useFrontCamera) {
        PhotoCaptureController photoCaptureController = this.photoCaptureController;
        if (photoCaptureController == null) {
            Intrinsics.throwUninitializedPropertyAccessException("photoCaptureController");
            photoCaptureController = null;
        }
        PhotoCaptureController.showImagePickerForCamera$default(photoCaptureController, new PhotoCaptureContext(false, useFrontCamera, 1, null), 0, 2, null);
    }

    private final void onCancel(String guid) {
        if (guid != null) {
            getBitmapCache().remove(guid);
        }
        this.delegate.onUserProfilePhotoCancelled(guid);
    }

    private final void onUsePhoto(String guid) {
        if (guid != null) {
            this.delegate.onUserProfilePhotoSaved(guid);
        } else {
            Tracer.traceError(new CCCException(GUID_NULL_AFTER_AGREEMENT_ERROR, null, 2, null), GUID_NULL_AFTER_AGREEMENT_ERROR, new Object[0]);
        }
    }

    @Override // com.cccis.cccone.app.ui.viewControllers.ActivityViewController
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        if (requestCode == 7000) {
            if (resultCode == -1) {
                onUsePhoto(MyAccountPreviewPhotoActivity.INSTANCE.getGuid(data));
            } else if (resultCode == 0) {
                onCancel(MyAccountPreviewPhotoActivity.INSTANCE.getGuid(data));
            }
        }
        super.onActivityResult(requestCode, resultCode, data);
    }
}
