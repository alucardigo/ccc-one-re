package com.cccis.cccone.views.navigationHub.user_profile.cameraPreview;

import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.cccis.cccone.app.ui.viewControllers.NavigationViewController;
import com.cccis.cccone.databinding.ActivityUserProfileCameraPreviewBinding;
import com.cccis.cccone.views.navigationHub.user_profile.UserProfileViewModel;
import com.cccis.framework.core.common.api.Tracer;
import com.cccis.framework.core.common.app.SharedStateManager;
import com.cccis.framework.core.common.exceptions.CCCException;
import com.cccis.framework.ui.android.BaseActivity;
import com.google.android.gms.analytics.ecommerce.Promotion;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: UserProfileCameraPreviewNavigationController.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \u00182\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0018B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\b\u0010\u0016\u001a\u00020\u0017H\u0014R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\f\u001a\u00020\r8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0012\u001a\u00020\u00138VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0019"}, d2 = {"Lcom/cccis/cccone/views/navigationHub/user_profile/cameraPreview/UserProfileCameraPreviewNavigationController;", "Lcom/cccis/cccone/app/ui/viewControllers/NavigationViewController;", "Lcom/cccis/framework/ui/android/BaseActivity;", "Landroid/view/View;", "activity", Promotion.ACTION_VIEW, "userProfileGuid", "", "<init>", "(Lcom/cccis/framework/ui/android/BaseActivity;Landroid/view/View;Ljava/lang/String;)V", "binding", "Lcom/cccis/cccone/databinding/ActivityUserProfileCameraPreviewBinding;", "sharedStateManager", "Lcom/cccis/framework/core/common/app/SharedStateManager;", "getSharedStateManager", "()Lcom/cccis/framework/core/common/app/SharedStateManager;", "setSharedStateManager", "(Lcom/cccis/framework/core/common/app/SharedStateManager;)V", "contentFrame", "Landroid/widget/FrameLayout;", "getContentFrame", "()Landroid/widget/FrameLayout;", "onActivated", "", "Companion", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class UserProfileCameraPreviewNavigationController extends NavigationViewController<BaseActivity, View> {
    public static final String VIEW_MODEL_ERROR = "could not retrieve UserProfileViewModel from SharedState";
    private final ActivityUserProfileCameraPreviewBinding binding;

    @Inject
    public SharedStateManager sharedStateManager;
    private final String userProfileGuid;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UserProfileCameraPreviewNavigationController(BaseActivity activity, View view, String userProfileGuid) {
        super(activity, view);
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(userProfileGuid, "userProfileGuid");
        this.userProfileGuid = userProfileGuid;
        ActivityUserProfileCameraPreviewBinding activityUserProfileCameraPreviewBindingBind = ActivityUserProfileCameraPreviewBinding.bind(view);
        Intrinsics.checkNotNullExpressionValue(activityUserProfileCameraPreviewBindingBind, "bind(...)");
        this.binding = activityUserProfileCameraPreviewBindingBind;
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

    @Override // com.cccis.cccone.app.ui.viewControllers.NavigationViewController
    public FrameLayout getContentFrame() {
        FrameLayout contentFrame = this.binding.contentFrame;
        Intrinsics.checkNotNullExpressionValue(contentFrame, "contentFrame");
        return contentFrame;
    }

    @Override // com.cccis.cccone.app.ui.viewControllers.ActivityViewController, com.cccis.framework.ui.android.ViewController
    protected void onActivated() {
        super.onActivated();
        if (((UserProfileViewModel) getSharedStateManager().getItem(UserProfileViewModel.USER_PROFILE_VM_KEY)) == null) {
            Tracer.traceError(new CCCException(VIEW_MODEL_ERROR, null, 2, null), VIEW_MODEL_ERROR, new Object[0]);
            ((BaseActivity) this.activity).finish();
        }
    }

    /* JADX INFO: compiled from: UserProfileCameraPreviewNavigationController.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/cccis/cccone/views/navigationHub/user_profile/cameraPreview/UserProfileCameraPreviewNavigationController$Companion;", "", "<init>", "()V", "VIEW_MODEL_ERROR", "", "create", "Lcom/cccis/cccone/views/navigationHub/user_profile/cameraPreview/UserProfileCameraPreviewNavigationController;", "activity", "Lcom/cccis/framework/ui/android/BaseActivity;", "userProfileGuid", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final UserProfileCameraPreviewNavigationController create(BaseActivity activity, String userProfileGuid) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(userProfileGuid, "userProfileGuid");
            ActivityUserProfileCameraPreviewBinding activityUserProfileCameraPreviewBindingInflate = ActivityUserProfileCameraPreviewBinding.inflate(LayoutInflater.from(activity));
            Intrinsics.checkNotNullExpressionValue(activityUserProfileCameraPreviewBindingInflate, "inflate(...)");
            LinearLayout root = activityUserProfileCameraPreviewBindingInflate.getRoot();
            Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
            return new UserProfileCameraPreviewNavigationController(activity, root, userProfileGuid);
        }
    }
}
