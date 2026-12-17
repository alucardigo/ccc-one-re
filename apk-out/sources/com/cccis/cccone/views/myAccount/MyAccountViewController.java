package com.cccis.cccone.views.myAccount;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.compose.animation.AnimatedContentScope;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.platform.ComposeView;
import androidx.core.view.GravityCompat;
import androidx.core.view.PointerIconCompat;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.compose.LifecycleEffectKt;
import androidx.lifecycle.compose.LifecyclePauseOrDisposeEffectResult;
import androidx.lifecycle.compose.LifecycleResumePauseEffectScope;
import androidx.navigation.NavBackStackEntry;
import androidx.navigation.NavGraphBuilder;
import androidx.navigation.NavHostController;
import androidx.navigation.Navigator;
import androidx.navigation.compose.DialogNavigator;
import androidx.navigation.compose.NavGraphBuilderKt;
import androidx.navigation.compose.NavHostControllerKt;
import androidx.navigation.compose.NavHostKt;
import com.cccis.cccone.R;
import com.cccis.cccone.app.AppViewModel;
import com.cccis.cccone.app.ui.NavigationTarget;
import com.cccis.cccone.app.ui.compose.theme.ThemeKt;
import com.cccis.cccone.app.ui.edgeToEdge.EdgeToEdgeUtil;
import com.cccis.cccone.app.ui.viewControllers.ActivityViewController;
import com.cccis.cccone.app.ui.views.alerts.error.ErrorAlertType;
import com.cccis.cccone.app.ui.views.alerts.loading.LoadingViewController;
import com.cccis.cccone.constants.AppPermissions;
import com.cccis.cccone.constants.EventNames;
import com.cccis.cccone.constants.ScreenNames;
import com.cccis.cccone.modules.authentication.AuthenticationResponseProvider;
import com.cccis.cccone.p002domainobjects.PhotoCaptureSource;
import com.cccis.cccone.p002domainobjects.worker.Worker;
import com.cccis.cccone.services.attachment.AttachmentService;
import com.cccis.cccone.services.worker.IWorkerService;
import com.cccis.cccone.services.worker.WorkerServiceError;
import com.cccis.cccone.views.AuthenticatedViewControllerComponent;
import com.cccis.cccone.views.main.MainActivity;
import com.cccis.cccone.views.main.MainLayoutViewController;
import com.cccis.cccone.views.main.navigation.RootNavigator;
import com.cccis.cccone.views.myAccount.view.MyAccountViewDelegate;
import com.cccis.cccone.views.myAccount.view.MyAccountViewKt;
import com.cccis.cccone.views.myAccount.view.edit.EditMyAccountActivity;
import com.cccis.cccone.views.myAccount.view.edit.EditMyAccountActivityKt;
import com.cccis.cccone.views.myAccount.viewmodel.IMyAccountViewModel;
import com.cccis.cccone.views.myAccount.viewmodel.MyAccountError;
import com.cccis.cccone.views.myAccount.viewmodel.MyAccountViewModel;
import com.cccis.cccone.views.navigationHub.NavigationHubComponent;
import com.cccis.cccone.views.navigationHub.user_profile.MyAccountDataChanged;
import com.cccis.cccone.views.navigationHub.user_profile.UserProfilePhotoCaptureController;
import com.cccis.cccone.views.navigationHub.user_profile.UserProfileViewModel;
import com.cccis.cccone.views.navigationHub.user_profile.userProfilePhoto.MyAccountPhotoActivity;
import com.cccis.cccone.views.workFile.photoCapture.controller.WorkfilePhotoCaptureControllerKt;
import com.cccis.framework.core.android.imaging.BitmapProviderFactory;
import com.cccis.framework.core.android.net.DeviceOfflineException;
import com.cccis.framework.core.android.net.NetworkConnectivityService;
import com.cccis.framework.core.android.security.IPermissionManager;
import com.cccis.framework.core.android.tools.AndroidUtilKt;
import com.cccis.framework.core.android.tools.ResourceResolver;
import com.cccis.framework.core.common.analytics.IAnalyticsService;
import com.cccis.framework.core.common.app.SharedStateManager;
import com.cccis.framework.core.common.dependencyInjection.IDaggerComponent;
import com.cccis.framework.core.common.exceptions.CCCException;
import com.cccis.framework.core.common.objectmodel.Action;
import com.cccis.framework.core.common.tools.ExceptionUtilExtensions;
import com.cccis.framework.ui.android.BaseActivity;
import com.cccis.framework.ui.android.INavigationController;
import com.cccis.framework.ui.android.IViewController;
import com.cccis.framework.ui.android.UINavigator;
import com.cccis.framework.ui.widget.IDrawerController;
import com.cccis.framework.ui.widget.bottomSheet.CCCBottomSheetDialog;
import com.google.accompanist.insets.WindowInsetsKt;
import com.google.firebase.messaging.Constants;
import java.util.List;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import sdk.pendo.io.Pendo;

/* JADX INFO: compiled from: MyAccountViewController.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000ü\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0003\n\u0002\b\u0007\b\u0007\u0018\u0000 \u0099\u00012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u00042\u00020\u00052\u00020\u0006:\u0002\u0099\u0001BA\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u000e\u0010\u000b\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0001\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010i\u001a\u00020j2\u0006\u0010k\u001a\u00020l2\b\u0010m\u001a\u0004\u0018\u00010nH\u0016J\u0014\u0010o\u001a\u0004\u0018\u00010n2\b\u0010p\u001a\u0004\u0018\u00010nH\u0016J\b\u0010q\u001a\u00020jH\u0014J\b\u0010r\u001a\u00020jH\u0014J\u0010\u0010s\u001a\u00020j2\u0006\u0010\u0007\u001a\u00020\u0002H\u0016J\u0010\u0010t\u001a\u00020j2\u0006\u0010\u0007\u001a\u00020\u0002H\u0016J\b\u0010u\u001a\u00020jH\u0002J\u001a\u0010v\u001a\u00020j2\b\b\u0002\u0010w\u001a\u00020x2\b\b\u0002\u0010y\u001a\u00020xJ\u001e\u0010z\u001a\u00020j2\n\u0010{\u001a\u00060|j\u0002`}2\b\b\u0002\u0010w\u001a\u00020xH\u0002J\b\u0010~\u001a\u00020jH\u0016J\b\u0010\u007f\u001a\u00020jH\u0016J\u0012\u0010\u0080\u0001\u001a\u00020j2\u0007\u0010\u0081\u0001\u001a\u00020xH\u0002J\u0015\u0010\u0082\u0001\u001a\u00020j2\n\u0010\u0083\u0001\u001a\u0005\u0018\u00010\u0084\u0001H\u0002J\t\u0010\u0085\u0001\u001a\u00020jH\u0002J\t\u0010\u0086\u0001\u001a\u00020jH\u0003J)\u0010\u0087\u0001\u001a\u00020j2\b\u0010\u0088\u0001\u001a\u00030\u0089\u00012\b\u0010\u008a\u0001\u001a\u00030\u0089\u00012\n\u0010\u008b\u0001\u001a\u0005\u0018\u00010\u008c\u0001H\u0016J\t\u0010\u008d\u0001\u001a\u00020jH\u0002J\t\u0010\u008e\u0001\u001a\u00020jH\u0002J\u0013\u0010\u008f\u0001\u001a\u00020j2\b\u0010\u0090\u0001\u001a\u00030\u0084\u0001H\u0016J\u0013\u0010\u0091\u0001\u001a\u00020j2\b\u0010\u0092\u0001\u001a\u00030\u0093\u0001H\u0016J\u0015\u0010\u0094\u0001\u001a\u00020j2\n\u0010\u0090\u0001\u001a\u0005\u0018\u00010\u0084\u0001H\u0016J\t\u0010\u0095\u0001\u001a\u00020jH\u0014J\t\u0010\u0096\u0001\u001a\u00020jH\u0016J\u0012\u0010\u0097\u0001\u001a\u00020j2\u0007\u0010\u0098\u0001\u001a\u00020\u0011H\u0016R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0014\u0010\u000e\u001a\u00020\u000fX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\u0018\u001a\u00020\u00198\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u001e\u0010\u001e\u001a\u00020\u001f8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u001e\u0010$\u001a\u00020%8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\u001e\u0010*\u001a\u00020+8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R\u001e\u00100\u001a\u0002018\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b2\u00103\"\u0004\b4\u00105R\u001e\u00106\u001a\u0002078\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b8\u00109\"\u0004\b:\u0010;R\u001e\u0010<\u001a\u00020=8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b>\u0010?\"\u0004\b@\u0010AR\u001e\u0010B\u001a\u00020C8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\bD\u0010E\"\u0004\bF\u0010GR\u001e\u0010H\u001a\u00020I8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\bJ\u0010K\"\u0004\bL\u0010MR\u001e\u0010N\u001a\u00020O8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\bP\u0010Q\"\u0004\bR\u0010SR\u001e\u0010T\u001a\u00020U8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\bV\u0010W\"\u0004\bX\u0010YR\u001b\u0010Z\u001a\u00020[8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b^\u0010_\u001a\u0004\b\\\u0010]R\u000e\u0010`\u001a\u00020aX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010b\u001a\u0004\u0018\u00010cX\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010d\u001a\u00020e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bh\u0010_\u001a\u0004\bf\u0010g¨\u0006\u009a\u0001"}, d2 = {"Lcom/cccis/cccone/views/myAccount/MyAccountViewController;", "Lcom/cccis/cccone/app/ui/viewControllers/ActivityViewController;", "Landroid/app/Activity;", "Landroid/view/View;", "Lkotlinx/coroutines/CoroutineScope;", "Lcom/cccis/cccone/views/myAccount/view/MyAccountViewDelegate;", "Lcom/cccis/cccone/views/navigationHub/user_profile/UserProfilePhotoCaptureController$UserProfilePhotoCaptureDelegate;", "activity", "Lcom/cccis/framework/ui/android/BaseActivity;", "navigator", "Lcom/cccis/framework/ui/android/INavigationController;", "parent", "rootNavigator", "Lcom/cccis/cccone/views/main/navigation/RootNavigator;", "coroutineContext", "Lkotlin/coroutines/CoroutineContext;", "restoreState", "Landroid/os/Bundle;", "<init>", "(Lcom/cccis/framework/ui/android/BaseActivity;Lcom/cccis/framework/ui/android/INavigationController;Lcom/cccis/cccone/app/ui/viewControllers/ActivityViewController;Lcom/cccis/cccone/views/main/navigation/RootNavigator;Lkotlin/coroutines/CoroutineContext;Landroid/os/Bundle;)V", "getRootNavigator", "()Lcom/cccis/cccone/views/main/navigation/RootNavigator;", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "workerService", "Lcom/cccis/cccone/services/worker/IWorkerService;", "getWorkerService", "()Lcom/cccis/cccone/services/worker/IWorkerService;", "setWorkerService", "(Lcom/cccis/cccone/services/worker/IWorkerService;)V", "appViewModel", "Lcom/cccis/cccone/app/AppViewModel;", "getAppViewModel", "()Lcom/cccis/cccone/app/AppViewModel;", "setAppViewModel", "(Lcom/cccis/cccone/app/AppViewModel;)V", "resources", "Lcom/cccis/framework/core/android/tools/ResourceResolver;", "getResources", "()Lcom/cccis/framework/core/android/tools/ResourceResolver;", "setResources", "(Lcom/cccis/framework/core/android/tools/ResourceResolver;)V", "bitmapProviderFactory", "Lcom/cccis/framework/core/android/imaging/BitmapProviderFactory;", "getBitmapProviderFactory", "()Lcom/cccis/framework/core/android/imaging/BitmapProviderFactory;", "setBitmapProviderFactory", "(Lcom/cccis/framework/core/android/imaging/BitmapProviderFactory;)V", "connectivityService", "Lcom/cccis/framework/core/android/net/NetworkConnectivityService;", "getConnectivityService", "()Lcom/cccis/framework/core/android/net/NetworkConnectivityService;", "setConnectivityService", "(Lcom/cccis/framework/core/android/net/NetworkConnectivityService;)V", "cache", "Lcom/cccis/cccone/views/myAccount/MyAccountCache;", "getCache", "()Lcom/cccis/cccone/views/myAccount/MyAccountCache;", "setCache", "(Lcom/cccis/cccone/views/myAccount/MyAccountCache;)V", "attachmentService", "Lcom/cccis/cccone/services/attachment/AttachmentService;", "getAttachmentService", "()Lcom/cccis/cccone/services/attachment/AttachmentService;", "setAttachmentService", "(Lcom/cccis/cccone/services/attachment/AttachmentService;)V", "authenticationResponseProvider", "Lcom/cccis/cccone/modules/authentication/AuthenticationResponseProvider;", "getAuthenticationResponseProvider", "()Lcom/cccis/cccone/modules/authentication/AuthenticationResponseProvider;", "setAuthenticationResponseProvider", "(Lcom/cccis/cccone/modules/authentication/AuthenticationResponseProvider;)V", "sharedStateManager", "Lcom/cccis/framework/core/common/app/SharedStateManager;", "getSharedStateManager", "()Lcom/cccis/framework/core/common/app/SharedStateManager;", "setSharedStateManager", "(Lcom/cccis/framework/core/common/app/SharedStateManager;)V", "uiNavigator", "Lcom/cccis/framework/ui/android/UINavigator;", "getUiNavigator", "()Lcom/cccis/framework/ui/android/UINavigator;", "setUiNavigator", "(Lcom/cccis/framework/ui/android/UINavigator;)V", "userProfileViewModel", "Lcom/cccis/cccone/views/navigationHub/user_profile/UserProfileViewModel;", "getUserProfileViewModel", "()Lcom/cccis/cccone/views/navigationHub/user_profile/UserProfileViewModel;", "setUserProfileViewModel", "(Lcom/cccis/cccone/views/navigationHub/user_profile/UserProfileViewModel;)V", "photoCaptureController", "Lcom/cccis/cccone/views/navigationHub/user_profile/UserProfilePhotoCaptureController;", "getPhotoCaptureController", "()Lcom/cccis/cccone/views/navigationHub/user_profile/UserProfilePhotoCaptureController;", "photoCaptureController$delegate", "Lkotlin/Lazy;", "loadingVC", "Lcom/cccis/cccone/app/ui/views/alerts/loading/LoadingViewController;", DialogNavigator.NAME, "Lcom/cccis/framework/ui/widget/bottomSheet/CCCBottomSheetDialog;", "viewModel", "Lcom/cccis/cccone/views/myAccount/viewmodel/IMyAccountViewModel;", "getViewModel", "()Lcom/cccis/cccone/views/myAccount/viewmodel/IMyAccountViewModel;", "viewModel$delegate", "inject", "", "instance", "", "component", "Lcom/cccis/framework/core/common/dependencyInjection/IDaggerComponent;", "createComponent", "parentComponent", "run", "onActivated", "onActivityResumed", "onActivityStopped", "setupStatusBar", "launchMyAccount", "retry", "", "showLoading", "onLoadMyAccountError", Constants.IPC_BUNDLE_KEY_SEND_ERROR, "Ljava/lang/Exception;", "Lkotlin/Exception;", "onSideMenuButtonClicked", "onCameraClicked", "onMyAccountUpdated", "didSave", "updateUserProfileGuid", "newGuid", "", "displayUserProfileImage", "captureOrSelectProfileImage", "onActivityResult", "requestCode", "", "resultCode", Constants.ScionAnalytics.MessageType.DATA_MESSAGE, "Landroid/content/Intent;", "onRetakePhotoResult", "onDeletePhotoResult", "onUserProfilePhotoSaved", "guid", "onUserProfilePhotoError", "throwable", "", "onUserProfilePhotoCancelled", "onDispose", "onEditClicked", "onSaveInstanceState", "outBundle", "Companion", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class MyAccountViewController extends ActivityViewController<Activity, View> implements CoroutineScope, MyAccountViewDelegate, UserProfilePhotoCaptureController.UserProfilePhotoCaptureDelegate {
    public static final String loadingTitle = "Loading...";

    @Inject
    public AppViewModel appViewModel;

    @Inject
    public AttachmentService attachmentService;

    @Inject
    public AuthenticationResponseProvider authenticationResponseProvider;

    @Inject
    public BitmapProviderFactory bitmapProviderFactory;

    @Inject
    public MyAccountCache cache;

    @Inject
    public NetworkConnectivityService connectivityService;
    private final CoroutineContext coroutineContext;
    private CCCBottomSheetDialog dialog;
    private final LoadingViewController loadingVC;

    /* JADX INFO: renamed from: photoCaptureController$delegate, reason: from kotlin metadata */
    private final Lazy photoCaptureController;

    @Inject
    public ResourceResolver resources;
    private Bundle restoreState;
    private final RootNavigator rootNavigator;

    @Inject
    public SharedStateManager sharedStateManager;

    @Inject
    public UINavigator uiNavigator;

    @Inject
    public UserProfileViewModel userProfileViewModel;

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    private final Lazy viewModel;

    @Inject
    public IWorkerService workerService;
    public static final int $stable = 8;

    @Override // com.cccis.cccone.views.navigationHub.user_profile.UserProfilePhotoCaptureController.UserProfilePhotoCaptureDelegate
    public void onUserProfilePhotoCancelled(String guid) {
    }

    public final RootNavigator getRootNavigator() {
        return this.rootNavigator;
    }

    @Override // kotlinx.coroutines.CoroutineScope
    /* JADX INFO: renamed from: getCoroutineContext, reason: from getter */
    public CoroutineContext getJob() {
        return this.coroutineContext;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public MyAccountViewController(final BaseActivity activity, INavigationController navigator, ActivityViewController<?, ?> parent, RootNavigator rootNavigator, CoroutineContext coroutineContext, Bundle bundle) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(navigator, "navigator");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(rootNavigator, "rootNavigator");
        Intrinsics.checkNotNullParameter(coroutineContext, "coroutineContext");
        BaseActivity baseActivity = activity;
        super(baseActivity, R.layout.base_compose, navigator, parent);
        this.rootNavigator = rootNavigator;
        this.coroutineContext = coroutineContext;
        this.restoreState = bundle;
        this.photoCaptureController = LazyKt.lazy(new Function0() { // from class: com.cccis.cccone.views.myAccount.MyAccountViewController$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return MyAccountViewController.photoCaptureController_delegate$lambda$0(activity, this);
            }
        });
        this.loadingVC = LoadingViewController.INSTANCE.create(baseActivity, loadingTitle);
        this.viewModel = LazyKt.lazy(new Function0() { // from class: com.cccis.cccone.views.myAccount.MyAccountViewController$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return MyAccountViewController.viewModel_delegate$lambda$0(this.f$0);
            }
        });
    }

    public final IWorkerService getWorkerService() {
        IWorkerService iWorkerService = this.workerService;
        if (iWorkerService != null) {
            return iWorkerService;
        }
        Intrinsics.throwUninitializedPropertyAccessException("workerService");
        return null;
    }

    public final void setWorkerService(IWorkerService iWorkerService) {
        Intrinsics.checkNotNullParameter(iWorkerService, "<set-?>");
        this.workerService = iWorkerService;
    }

    public final AppViewModel getAppViewModel() {
        AppViewModel appViewModel = this.appViewModel;
        if (appViewModel != null) {
            return appViewModel;
        }
        Intrinsics.throwUninitializedPropertyAccessException("appViewModel");
        return null;
    }

    public final void setAppViewModel(AppViewModel appViewModel) {
        Intrinsics.checkNotNullParameter(appViewModel, "<set-?>");
        this.appViewModel = appViewModel;
    }

    public final ResourceResolver getResources() {
        ResourceResolver resourceResolver = this.resources;
        if (resourceResolver != null) {
            return resourceResolver;
        }
        Intrinsics.throwUninitializedPropertyAccessException("resources");
        return null;
    }

    public final void setResources(ResourceResolver resourceResolver) {
        Intrinsics.checkNotNullParameter(resourceResolver, "<set-?>");
        this.resources = resourceResolver;
    }

    public final BitmapProviderFactory getBitmapProviderFactory() {
        BitmapProviderFactory bitmapProviderFactory = this.bitmapProviderFactory;
        if (bitmapProviderFactory != null) {
            return bitmapProviderFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("bitmapProviderFactory");
        return null;
    }

    public final void setBitmapProviderFactory(BitmapProviderFactory bitmapProviderFactory) {
        Intrinsics.checkNotNullParameter(bitmapProviderFactory, "<set-?>");
        this.bitmapProviderFactory = bitmapProviderFactory;
    }

    public final NetworkConnectivityService getConnectivityService() {
        NetworkConnectivityService networkConnectivityService = this.connectivityService;
        if (networkConnectivityService != null) {
            return networkConnectivityService;
        }
        Intrinsics.throwUninitializedPropertyAccessException("connectivityService");
        return null;
    }

    public final void setConnectivityService(NetworkConnectivityService networkConnectivityService) {
        Intrinsics.checkNotNullParameter(networkConnectivityService, "<set-?>");
        this.connectivityService = networkConnectivityService;
    }

    public final MyAccountCache getCache() {
        MyAccountCache myAccountCache = this.cache;
        if (myAccountCache != null) {
            return myAccountCache;
        }
        Intrinsics.throwUninitializedPropertyAccessException("cache");
        return null;
    }

    public final void setCache(MyAccountCache myAccountCache) {
        Intrinsics.checkNotNullParameter(myAccountCache, "<set-?>");
        this.cache = myAccountCache;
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

    public final AuthenticationResponseProvider getAuthenticationResponseProvider() {
        AuthenticationResponseProvider authenticationResponseProvider = this.authenticationResponseProvider;
        if (authenticationResponseProvider != null) {
            return authenticationResponseProvider;
        }
        Intrinsics.throwUninitializedPropertyAccessException("authenticationResponseProvider");
        return null;
    }

    public final void setAuthenticationResponseProvider(AuthenticationResponseProvider authenticationResponseProvider) {
        Intrinsics.checkNotNullParameter(authenticationResponseProvider, "<set-?>");
        this.authenticationResponseProvider = authenticationResponseProvider;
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

    public final UINavigator getUiNavigator() {
        UINavigator uINavigator = this.uiNavigator;
        if (uINavigator != null) {
            return uINavigator;
        }
        Intrinsics.throwUninitializedPropertyAccessException("uiNavigator");
        return null;
    }

    public final void setUiNavigator(UINavigator uINavigator) {
        Intrinsics.checkNotNullParameter(uINavigator, "<set-?>");
        this.uiNavigator = uINavigator;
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

    private final UserProfilePhotoCaptureController getPhotoCaptureController() {
        return (UserProfilePhotoCaptureController) this.photoCaptureController.getValue();
    }

    static final UserProfilePhotoCaptureController photoCaptureController_delegate$lambda$0(BaseActivity baseActivity, MyAccountViewController myAccountViewController) {
        UserProfilePhotoCaptureController userProfilePhotoCaptureController = new UserProfilePhotoCaptureController(baseActivity, myAccountViewController, myAccountViewController);
        myAccountViewController.addViewController(userProfilePhotoCaptureController);
        userProfilePhotoCaptureController.execute();
        return userProfilePhotoCaptureController;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final IMyAccountViewModel getViewModel() {
        return (IMyAccountViewModel) this.viewModel.getValue();
    }

    static final MyAccountViewModel viewModel_delegate$lambda$0(MyAccountViewController myAccountViewController) {
        return new MyAccountViewModel(myAccountViewController.getWorkerService(), myAccountViewController.getAppViewModel(), myAccountViewController.getAttachmentService(), myAccountViewController.getCache());
    }

    @Override // com.cccis.cccone.app.ui.viewControllers.ActivityViewController, com.cccis.framework.core.common.dependencyInjection.IInjector
    public void inject(Object instance, IDaggerComponent component) {
        Intrinsics.checkNotNullParameter(instance, "instance");
        super.inject(instance, component);
        if (component instanceof NavigationHubComponent) {
            NavigationHubComponent.INSTANCE.inject(instance, (NavigationHubComponent) component);
        }
    }

    @Override // com.cccis.cccone.app.ui.viewControllers.ActivityViewController, com.cccis.framework.core.common.dependencyInjection.IInjector
    public IDaggerComponent createComponent(IDaggerComponent parentComponent) {
        if (parentComponent instanceof AuthenticatedViewControllerComponent) {
            return ((AuthenticatedViewControllerComponent) parentComponent).getNavHubComponentFactory().create();
        }
        return super.createComponent(parentComponent);
    }

    @Override // com.cccis.framework.ui.android.ViewController
    protected void run() {
        setupStatusBar();
        setScreenName(ScreenNames.SCREEN_NAME_MYACCOUNT);
        addViewController(this.loadingVC);
        ((ComposeView) this.view.findViewById(R.id.view_composable)).setContent(ComposableLambdaKt.composableLambdaInstance(197995527, true, new Function2() { // from class: com.cccis.cccone.views.myAccount.MyAccountViewController$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return MyAccountViewController.run$lambda$0(this.f$0, (Composer) obj, ((Integer) obj2).intValue());
            }
        }));
    }

    static final Unit run$lambda$0(final MyAccountViewController myAccountViewController, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C139@7246L740,139@7234L752:MyAccountViewController.kt#x7t0yk");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(197995527, i, -1, "com.cccis.cccone.views.myAccount.MyAccountViewController.run.<anonymous> (MyAccountViewController.kt:139)");
            }
            ThemeKt.CCCOneTheme(false, ComposableLambdaKt.rememberComposableLambda(1783208237, true, new Function2() { // from class: com.cccis.cccone.views.myAccount.MyAccountViewController$$ExternalSyntheticLambda10
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return MyAccountViewController.run$lambda$0$0(this.f$0, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composer, 54), composer, 48, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit run$lambda$0$0(final MyAccountViewController myAccountViewController, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C140@7288L23,143@7429L223,143@7401L251,150@7690L282,150@7670L302:MyAccountViewController.kt#x7t0yk");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1783208237, i, -1, "com.cccis.cccone.views.myAccount.MyAccountViewController.run.<anonymous>.<anonymous> (MyAccountViewController.kt:140)");
            }
            final NavHostController navHostControllerRememberNavController = NavHostControllerKt.rememberNavController(new Navigator[0], composer, 0);
            Pendo.setComposeNavigationController(navHostControllerRememberNavController);
            ComposerKt.sourceInformationMarkerStart(composer, -28829268, "CC(remember):MyAccountViewController.kt#9igjgp");
            boolean zChangedInstance = composer.changedInstance(navHostControllerRememberNavController);
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.cccis.cccone.views.myAccount.MyAccountViewController$$ExternalSyntheticLambda7
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return MyAccountViewController.run$lambda$0$0$0$0(navHostControllerRememberNavController, (LifecycleResumePauseEffectScope) obj);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            LifecycleEffectKt.LifecycleResumeEffect((Object) null, (LifecycleOwner) null, (Function1<? super LifecycleResumePauseEffectScope, ? extends LifecyclePauseOrDisposeEffectResult>) objRememberedValue, composer, 6, 2);
            WindowInsetsKt.ProvideWindowInsets(false, false, ComposableLambdaKt.rememberComposableLambda(-1824940537, true, new Function2() { // from class: com.cccis.cccone.views.myAccount.MyAccountViewController$$ExternalSyntheticLambda8
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return MyAccountViewController.run$lambda$0$0$1(navHostControllerRememberNavController, myAccountViewController, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composer, 54), composer, 384, 3);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LifecyclePauseOrDisposeEffectResult run$lambda$0$0$0$0(NavHostController navHostController, final LifecycleResumePauseEffectScope LifecycleResumeEffect) {
        Intrinsics.checkNotNullParameter(LifecycleResumeEffect, "$this$LifecycleResumeEffect");
        Pendo.setComposeNavigationController(navHostController);
        return new LifecyclePauseOrDisposeEffectResult() { // from class: com.cccis.cccone.views.myAccount.MyAccountViewController$run$lambda$0$0$0$0$$inlined$onPauseOrDispose$1
            @Override // androidx.lifecycle.compose.LifecyclePauseOrDisposeEffectResult
            public void runPauseOrOnDisposeEffect() {
                LifecycleResumePauseEffectScope lifecycleResumePauseEffectScope = LifecycleResumeEffect;
                Pendo.setComposeNavigationController(null);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit run$lambda$0$0$1(NavHostController navHostController, final MyAccountViewController myAccountViewController, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C151@7772L182,151@7712L242:MyAccountViewController.kt#x7t0yk");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1824940537, i, -1, "com.cccis.cccone.views.myAccount.MyAccountViewController.run.<anonymous>.<anonymous>.<anonymous> (MyAccountViewController.kt:151)");
            }
            ComposerKt.sourceInformationMarkerStart(composer, -1421196483, "CC(remember):MyAccountViewController.kt#9igjgp");
            boolean zChangedInstance = composer.changedInstance(myAccountViewController);
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.cccis.cccone.views.myAccount.MyAccountViewController$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return MyAccountViewController.run$lambda$0$0$1$0$0(this.f$0, (NavGraphBuilder) obj);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            NavHostKt.NavHost(navHostController, "MyAccount", null, null, null, null, null, null, null, null, (Function1) objRememberedValue, composer, 48, 0, PointerIconCompat.TYPE_GRAB);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit run$lambda$0$0$1$0$0(final MyAccountViewController myAccountViewController, NavGraphBuilder NavHost) {
        Intrinsics.checkNotNullParameter(NavHost, "$this$NavHost");
        NavGraphBuilderKt.composable$default(NavHost, "MyAccount", (List) null, (List) null, (Function1) null, (Function1) null, (Function1) null, (Function1) null, (Function1) null, ComposableLambdaKt.composableLambdaInstance(1716196420, true, new Function4() { // from class: com.cccis.cccone.views.myAccount.MyAccountViewController$$ExternalSyntheticLambda9
            @Override // kotlin.jvm.functions.Function4
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                return MyAccountViewController.run$lambda$0$0$1$0$0$0(this.f$0, (AnimatedContentScope) obj, (NavBackStackEntry) obj2, (Composer) obj3, ((Integer) obj4).intValue());
            }
        }), 254, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit run$lambda$0$0$1$0$0$0(MyAccountViewController myAccountViewController, AnimatedContentScope composable, NavBackStackEntry it, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(composable, "$this$composable");
        Intrinsics.checkNotNullParameter(it, "it");
        ComposerKt.sourceInformation(composer, "CN(it)153@7852L54:MyAccountViewController.kt#x7t0yk");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1716196420, i, -1, "com.cccis.cccone.views.myAccount.MyAccountViewController.run.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (MyAccountViewController.kt:153)");
        }
        MyAccountViewKt.MyAccountView(myAccountViewController.getViewModel(), myAccountViewController, composer, 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }

    @Override // com.cccis.cccone.app.ui.viewControllers.ActivityViewController, com.cccis.framework.ui.android.ViewController
    protected void onActivated() {
        super.onActivated();
        this.view.setVisibility(0);
        setupStatusBar();
    }

    @Override // com.cccis.cccone.app.ui.viewControllers.ActivityViewController, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (activity instanceof MainActivity) {
            IViewController iViewController = this.parentViewController;
            MainLayoutViewController mainLayoutViewController = iViewController instanceof MainLayoutViewController ? (MainLayoutViewController) iViewController : null;
            if (mainLayoutViewController == null || !mainLayoutViewController.isActiveAsCenter(this)) {
                return;
            }
            this.view.setVisibility(0);
            setupStatusBar();
        }
    }

    @Override // com.cccis.cccone.app.ui.viewControllers.ActivityViewController, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        CCCBottomSheetDialog cCCBottomSheetDialog;
        Intrinsics.checkNotNullParameter(activity, "activity");
        if ((activity instanceof MainActivity) && (cCCBottomSheetDialog = this.dialog) != null) {
            Intrinsics.checkNotNull(cCCBottomSheetDialog);
            cCCBottomSheetDialog.dismiss();
        }
        super.onActivityStopped(activity);
    }

    private final void setupStatusBar() {
        EdgeToEdgeUtil edgeToEdgeUtil = EdgeToEdgeUtil.INSTANCE;
        TActivity activity = this.activity;
        Intrinsics.checkNotNullExpressionValue(activity, "activity");
        EdgeToEdgeUtil.configureSystemBarsColor$default(edgeToEdgeUtil, activity, R.color.white, false, 4, null);
        AndroidUtilKt androidUtilKt = AndroidUtilKt.INSTANCE;
        Activity activity2 = this.activity;
        Intrinsics.checkNotNullExpressionValue(activity2, "activity");
        androidUtilKt.setSystemBarTheme(activity2, false);
    }

    public static /* synthetic */ void launchMyAccount$default(MyAccountViewController myAccountViewController, boolean z, boolean z2, int i, Object obj) {
        if ((i & 1) != 0) {
            z = true;
        }
        if ((i & 2) != 0) {
            z2 = true;
        }
        myAccountViewController.launchMyAccount(z, z2);
    }

    public final void launchMyAccount(boolean retry, boolean showLoading) {
        this.loadingVC.setTitle(loadingTitle);
        if (showLoading) {
            this.loadingVC.show();
        }
        BuildersKt__Builders_commonKt.launch$default(this, null, null, new AnonymousClass1(retry, null), 3, null);
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.myAccount.MyAccountViewController$launchMyAccount$1, reason: invalid class name */
    /* JADX INFO: compiled from: MyAccountViewController.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.myAccount.MyAccountViewController$launchMyAccount$1", f = "MyAccountViewController.kt", i = {}, l = {196}, m = "invokeSuspend", n = {}, nl = {197}, s = {}, v = 2)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ boolean $retry;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(boolean z, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$retry = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MyAccountViewController.this.new AnonymousClass1(this.$retry, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.label = 1;
                    if (MyAccountViewController.this.getViewModel().load(this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                LoadingViewController.hide$default(MyAccountViewController.this.loadingVC, false, null, 3, null);
            } catch (Exception e) {
                LoadingViewController loadingViewController = MyAccountViewController.this.loadingVC;
                final MyAccountViewController myAccountViewController = MyAccountViewController.this;
                final boolean z = this.$retry;
                loadingViewController.hide(new Action() { // from class: com.cccis.cccone.views.myAccount.MyAccountViewController$launchMyAccount$1$$ExternalSyntheticLambda0
                    @Override // com.cccis.framework.core.common.objectmodel.Action
                    public final void invoke() {
                        myAccountViewController.onLoadMyAccountError(e, z);
                    }
                });
            }
            return Unit.INSTANCE;
        }
    }

    static /* synthetic */ void onLoadMyAccountError$default(MyAccountViewController myAccountViewController, Exception exc, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = true;
        }
        myAccountViewController.onLoadMyAccountError(exc, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onLoadMyAccountError(final Exception error, final boolean retry) {
        if (error instanceof WorkerServiceError) {
            this.appDialog.displayError(error, "Failed to get service writer photo.", "Failed to download photo", new DialogInterface.OnDismissListener() { // from class: com.cccis.cccone.views.myAccount.MyAccountViewController$$ExternalSyntheticLambda11
                @Override // android.content.DialogInterface.OnDismissListener
                public final void onDismiss(DialogInterface dialogInterface) {
                    MyAccountViewController.onLoadMyAccountError$lambda$0(error, retry, this, dialogInterface);
                }
            });
        } else if (error instanceof MyAccountError.DownloadPhotoError) {
            this.appDialog.displayError(error, "An error occurred loading employee data", "Failed to load employee data", new DialogInterface.OnDismissListener() { // from class: com.cccis.cccone.views.myAccount.MyAccountViewController$$ExternalSyntheticLambda1
                @Override // android.content.DialogInterface.OnDismissListener
                public final void onDismiss(DialogInterface dialogInterface) {
                    MyAccountViewController.onLoadMyAccountError$lambda$1(error, retry, this, dialogInterface);
                }
            });
        } else {
            this.appDialog.displayError(error, "An unknown error occurred loading employee data", "Failed to load employee data");
        }
    }

    static final void onLoadMyAccountError$lambda$0(Exception exc, boolean z, MyAccountViewController myAccountViewController, DialogInterface dialogInterface) {
        Throwable cause = exc.getCause();
        if (cause != null && ExceptionUtilExtensions.INSTANCE.isUnauthorizedError(cause) && z) {
            launchMyAccount$default(myAccountViewController, false, false, 2, null);
            return;
        }
        Throwable cause2 = exc.getCause();
        if (cause2 == null || !ExceptionUtilExtensions.INSTANCE.isDeviceOfflineNetworkError(cause2)) {
            return;
        }
        myAccountViewController.rootNavigator.navTo(NavigationTarget.HOME);
    }

    static final void onLoadMyAccountError$lambda$1(Exception exc, boolean z, MyAccountViewController myAccountViewController, DialogInterface dialogInterface) {
        Throwable cause = exc.getCause();
        if (cause != null && ExceptionUtilExtensions.INSTANCE.isUnauthorizedError(cause) && z) {
            launchMyAccount$default(myAccountViewController, false, false, 2, null);
        }
    }

    @Override // com.cccis.cccone.views.myAccount.view.MyAccountViewDelegate
    public void onSideMenuButtonClicked() {
        IDrawerController drawerNavigator = getDrawerNavigator();
        if (drawerNavigator != null) {
            drawerNavigator.openDrawer(GravityCompat.START);
            IAnalyticsService iAnalyticsService = this.analyticsService;
            Activity activity = this.activity;
            Intrinsics.checkNotNullExpressionValue(activity, "activity");
            iAnalyticsService.mo11322trackScreen(ScreenNames.SCREEN_NAME_NAVIGATION_MENU, activity);
        }
    }

    @Override // com.cccis.cccone.views.myAccount.view.MyAccountViewDelegate
    public void onCameraClicked() {
        if (getViewModel().isProfileImageSet()) {
            displayUserProfileImage();
        } else {
            captureOrSelectProfileImage();
        }
    }

    private final void onMyAccountUpdated(boolean didSave) {
        if (didSave) {
            launchMyAccount$default(this, false, false, 1, null);
        }
    }

    private final void updateUserProfileGuid(String newGuid) {
        getUserProfileViewModel().setProfileGuid(newGuid);
        BuildersKt__Builders_commonKt.launch$default(this, Dispatchers.getMain(), null, new C10941(newGuid, null), 2, null);
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.myAccount.MyAccountViewController$updateUserProfileGuid$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MyAccountViewController.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.myAccount.MyAccountViewController$updateUserProfileGuid$1", f = "MyAccountViewController.kt", i = {}, l = {256}, m = "invokeSuspend", n = {}, nl = {257}, s = {}, v = 2)
    static final class C10941 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $newGuid;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C10941(String str, Continuation<? super C10941> continuation) {
            super(2, continuation);
            this.$newGuid = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MyAccountViewController.this.new C10941(this.$newGuid, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C10941) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (MyAccountViewController.this.getViewModel().updatePhoto(this.$newGuid, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    private final void displayUserProfileImage() {
        getSharedStateManager().setItem(UserProfileViewModel.USER_PROFILE_VM_KEY, getViewModel());
        getUiNavigator().setNextUI(MyAccountPhotoActivity.class).showNextUI(Integer.valueOf(UserProfileViewModel.PHOTO_VIEWER_REQUEST));
    }

    private final void captureOrSelectProfileImage() {
        View viewInflate = this.activity.getLayoutInflater().inflate(R.layout.workfile_menu_add_photo, (ViewGroup) null);
        Context activity = this.activity;
        Intrinsics.checkNotNullExpressionValue(activity, "activity");
        CCCBottomSheetDialog cCCBottomSheetDialog = new CCCBottomSheetDialog(activity, R.style.BottomSheetDialogTheme);
        Intrinsics.checkNotNull(viewInflate);
        this.dialog = cCCBottomSheetDialog.initContentView(viewInflate);
        viewInflate.findViewById(R.id.camera).setOnClickListener(new View.OnClickListener() { // from class: com.cccis.cccone.views.myAccount.MyAccountViewController$$ExternalSyntheticLambda3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MyAccountViewController.captureOrSelectProfileImage$lambda$0(this.f$0, view);
            }
        });
        viewInflate.findViewById(R.id.library).setOnClickListener(new View.OnClickListener() { // from class: com.cccis.cccone.views.myAccount.MyAccountViewController$$ExternalSyntheticLambda4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MyAccountViewController.captureOrSelectProfileImage$lambda$1(this.f$0, view);
            }
        });
        ((TextView) viewInflate.findViewById(R.id.wf_menu_title)).setText(getViewModel().isProfileImageSet() ? "EDIT PHOTO" : "ADD PHOTO");
        CCCBottomSheetDialog cCCBottomSheetDialog2 = this.dialog;
        Intrinsics.checkNotNull(cCCBottomSheetDialog2);
        cCCBottomSheetDialog2.show();
    }

    static final void captureOrSelectProfileImage$lambda$0(MyAccountViewController myAccountViewController, View view) {
        IPermissionManager iPermissionManager = myAccountViewController.permissionManager;
        Activity activity = myAccountViewController.activity;
        Intrinsics.checkNotNullExpressionValue(activity, "activity");
        if (iPermissionManager.isNeverAskAgainPermission("android.permission.CAMERA", activity)) {
            myAccountViewController.appDialog.displayAlertBar(AppPermissions.Camera.CAMERA_PERMISSION_ERROR, AppPermissions.Camera.CAMERA_PERMISSION_ERROR_TITLE);
            return;
        }
        try {
            myAccountViewController.getPhotoCaptureController().capturePhoto(PhotoCaptureSource.Camera, true);
        } catch (CCCException e) {
            myAccountViewController.appDialog.displayError(e, e.getMessage());
        } finally {
            CCCBottomSheetDialog cCCBottomSheetDialog = myAccountViewController.dialog;
            if (cCCBottomSheetDialog != null) {
                cCCBottomSheetDialog.dismiss();
            }
            myAccountViewController.dialog = null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0039 A[PHI: r0
  0x0039: PHI (r0v3 com.cccis.framework.ui.widget.bottomSheet.CCCBottomSheetDialog) = 
  (r0v2 com.cccis.framework.ui.widget.bottomSheet.CCCBottomSheetDialog)
  (r0v5 com.cccis.framework.ui.widget.bottomSheet.CCCBottomSheetDialog)
 binds: [B:18:0x0037, B:23:0x004e] A[DONT_GENERATE, DONT_INLINE]] */
    static final void captureOrSelectProfileImage$lambda$1(MyAccountViewController myAccountViewController, View view) {
        CCCBottomSheetDialog cCCBottomSheetDialog;
        try {
            try {
                if (myAccountViewController.getConnectivityService().isDeviceOnline()) {
                    UserProfilePhotoCaptureController.capturePhoto$default(myAccountViewController.getPhotoCaptureController(), PhotoCaptureSource.Library, false, 2, null);
                    CCCBottomSheetDialog cCCBottomSheetDialog2 = myAccountViewController.dialog;
                    if (cCCBottomSheetDialog2 != null) {
                        cCCBottomSheetDialog2.dismiss();
                    }
                    myAccountViewController.dialog = null;
                    return;
                }
                throw new DeviceOfflineException();
            } catch (DeviceOfflineException unused) {
                myAccountViewController.appDialog.displayAlertBar(WorkfilePhotoCaptureControllerKt.IMPORT_PHOTO_OFFLINE_ERROR_MESSAGE, ErrorAlertType.InternetConnection.toString());
                cCCBottomSheetDialog = myAccountViewController.dialog;
                if (cCCBottomSheetDialog != null) {
                    cCCBottomSheetDialog.dismiss();
                }
                myAccountViewController.dialog = null;
            } catch (CCCException e) {
                myAccountViewController.appDialog.displayError(e, e.getMessage());
                cCCBottomSheetDialog = myAccountViewController.dialog;
                if (cCCBottomSheetDialog != null) {
                    cCCBottomSheetDialog.dismiss();
                }
                myAccountViewController.dialog = null;
            }
        } catch (Throwable th) {
            CCCBottomSheetDialog cCCBottomSheetDialog3 = myAccountViewController.dialog;
            if (cCCBottomSheetDialog3 != null) {
                cCCBottomSheetDialog3.dismiss();
            }
            myAccountViewController.dialog = null;
            throw th;
        }
    }

    @Override // com.cccis.cccone.app.ui.viewControllers.ActivityViewController
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        if (requestCode == 909) {
            if (resultCode == 911) {
                onRetakePhotoResult();
                return;
            } else if (resultCode == 913) {
                onDeletePhotoResult();
                return;
            } else {
                onMyAccountUpdated(false);
                return;
            }
        }
        if (requestCode != 7373) {
            super.onActivityResult(requestCode, resultCode, data);
        } else if (resultCode == 74) {
            onMyAccountUpdated(true);
        } else {
            if (resultCode != 75) {
                return;
            }
            onMyAccountUpdated(false);
        }
    }

    private final void onRetakePhotoResult() {
        getUserProfileViewModel().setRetake(true);
        captureOrSelectProfileImage();
    }

    private final void onDeletePhotoResult() {
        updateUserProfileGuid(null);
        Worker worker = getViewModel().getWorker();
        if (worker != null) {
            worker.setAttachmentGuid(null);
            this.eventBus.post(new MyAccountDataChanged(worker));
        }
    }

    @Override // com.cccis.cccone.views.navigationHub.user_profile.UserProfilePhotoCaptureController.UserProfilePhotoCaptureDelegate
    public void onUserProfilePhotoSaved(String guid) {
        Intrinsics.checkNotNullParameter(guid, "guid");
        Worker worker = getViewModel().getWorker();
        if (worker != null) {
            worker.setAttachmentGuid(guid);
            this.eventBus.post(new MyAccountDataChanged(worker));
        }
        updateUserProfileGuid(guid);
    }

    @Override // com.cccis.cccone.views.navigationHub.user_profile.UserProfilePhotoCaptureController.UserProfilePhotoCaptureDelegate
    public void onUserProfilePhotoError(Throwable throwable) {
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        this.appDialog.displayError(throwable, "Setting Profile Image Failed");
    }

    @Override // com.cccis.cccone.app.ui.viewControllers.ActivityViewController, com.cccis.framework.ui.android.ViewController
    protected void onDispose() {
        super.onDispose();
        getSharedStateManager().removeItem(UserProfileViewModel.USER_PROFILE_VM_KEY);
        getViewModel().dispose();
    }

    @Override // com.cccis.cccone.views.myAccount.view.MyAccountViewDelegate
    public void onEditClicked() {
        this.analyticsService.mo11317trackEvent(EventNames.Categories.EVENT_CATEGORY_ACCOUNT, EventNames.EVENT_NAME_EDIT_MY_ACCOUNT, null);
        TActivity tactivity = this.activity;
        Intent intent = new Intent(this.context, (Class<?>) EditMyAccountActivity.class);
        intent.putExtra(EditMyAccountActivityKt.EXTRA_DISPLAY_NAME, getViewModel().getDisplayNameFlow().getValue());
        tactivity.startActivityForResult(intent, EditMyAccountActivityKt.EDIT_ACCOUNT_REQUEST_CODE);
    }

    @Override // com.cccis.cccone.app.ui.viewControllers.ActivityViewController
    public void onSaveInstanceState(Bundle outBundle) {
        Intrinsics.checkNotNullParameter(outBundle, "outBundle");
        super.onSaveInstanceState(outBundle);
        outBundle.putBoolean(MainLayoutViewController.MY_ACCOUNT_KEY, true);
    }
}
