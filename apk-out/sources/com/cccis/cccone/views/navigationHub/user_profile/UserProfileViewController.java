package com.cccis.cccone.views.navigationHub.user_profile;

import com.cccis.cccone.app.ui.viewControllers.ActivityViewController;
import com.cccis.cccone.services.attachment.AttachmentService;
import com.cccis.framework.core.android.async.CoroutineApplicationScope;
import com.cccis.framework.core.android.imaging.BitmapProviderFactory;
import com.cccis.framework.core.android.net.NetworkConnectivityService;
import com.cccis.framework.core.common.api.Tracer;
import com.cccis.framework.core.common.app.SharedStateManager;
import com.cccis.framework.ui.CloudImageView;
import com.cccis.framework.ui.android.BaseActivity;
import com.cccis.framework.ui.android.INavigationController;
import com.cccis.framework.ui.android.UINavigator;
import com.google.android.gms.analytics.ecommerce.Promotion;
import com.squareup.otto.Bus;
import com.squareup.otto.Subscribe;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: UserProfileViewController.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0001B!\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\b\u00104\u001a\u000205H\u0014J\b\u00106\u001a\u000205H\u0014J\b\u00107\u001a\u000205H\u0002J\u0010\u00108\u001a\u0002052\u0006\u00109\u001a\u00020:H\u0002J\b\u0010;\u001a\u000205H\u0002J\u0010\u0010<\u001a\u0002052\u0006\u0010=\u001a\u00020>H\u0007R\u001e\u0010\n\u001a\u00020\u000b8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001e\u0010\u0010\u001a\u00020\u00118\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001e\u0010\u0016\u001a\u00020\u00178\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u001e\u0010\u001c\u001a\u00020\u001d8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u001e\u0010\"\u001a\u00020#8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\u001e\u0010(\u001a\u00020)8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\u001e\u0010.\u001a\u00020/8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b0\u00101\"\u0004\b2\u00103¨\u0006?"}, d2 = {"Lcom/cccis/cccone/views/navigationHub/user_profile/UserProfileViewController;", "Lcom/cccis/cccone/app/ui/viewControllers/ActivityViewController;", "Lcom/cccis/framework/ui/android/BaseActivity;", "Lcom/cccis/cccone/views/navigationHub/user_profile/UserProfileView;", "activity", Promotion.ACTION_VIEW, "navigator", "Lcom/cccis/framework/ui/android/INavigationController;", "<init>", "(Lcom/cccis/framework/ui/android/BaseActivity;Lcom/cccis/cccone/views/navigationHub/user_profile/UserProfileView;Lcom/cccis/framework/ui/android/INavigationController;)V", "viewModel", "Lcom/cccis/cccone/views/navigationHub/user_profile/UserProfileViewModel;", "getViewModel", "()Lcom/cccis/cccone/views/navigationHub/user_profile/UserProfileViewModel;", "setViewModel", "(Lcom/cccis/cccone/views/navigationHub/user_profile/UserProfileViewModel;)V", "attachmentService", "Lcom/cccis/cccone/services/attachment/AttachmentService;", "getAttachmentService", "()Lcom/cccis/cccone/services/attachment/AttachmentService;", "setAttachmentService", "(Lcom/cccis/cccone/services/attachment/AttachmentService;)V", "bitmapProviderFactory", "Lcom/cccis/framework/core/android/imaging/BitmapProviderFactory;", "getBitmapProviderFactory", "()Lcom/cccis/framework/core/android/imaging/BitmapProviderFactory;", "setBitmapProviderFactory", "(Lcom/cccis/framework/core/android/imaging/BitmapProviderFactory;)V", "eventBus", "Lcom/squareup/otto/Bus;", "getEventBus", "()Lcom/squareup/otto/Bus;", "setEventBus", "(Lcom/squareup/otto/Bus;)V", "uiNavigator", "Lcom/cccis/framework/ui/android/UINavigator;", "getUiNavigator", "()Lcom/cccis/framework/ui/android/UINavigator;", "setUiNavigator", "(Lcom/cccis/framework/ui/android/UINavigator;)V", "sharedStateManager", "Lcom/cccis/framework/core/common/app/SharedStateManager;", "getSharedStateManager", "()Lcom/cccis/framework/core/common/app/SharedStateManager;", "setSharedStateManager", "(Lcom/cccis/framework/core/common/app/SharedStateManager;)V", "networkService", "Lcom/cccis/framework/core/android/net/NetworkConnectivityService;", "getNetworkService", "()Lcom/cccis/framework/core/android/net/NetworkConnectivityService;", "setNetworkService", "(Lcom/cccis/framework/core/android/net/NetworkConnectivityService;)V", "run", "", "onActivated", "configureAvatarView", "updateAvatarHeroImage", "guid", "", "clearAvatarHeroImage", "onMyAccountDataChanged", "event", "Lcom/cccis/cccone/views/navigationHub/user_profile/MyAccountDataChanged;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class UserProfileViewController extends ActivityViewController<BaseActivity, UserProfileView> {
    public static final int $stable = 8;

    @Inject
    public AttachmentService attachmentService;

    @Inject
    public BitmapProviderFactory bitmapProviderFactory;

    @Inject
    public Bus eventBus;

    @Inject
    public NetworkConnectivityService networkService;

    @Inject
    public SharedStateManager sharedStateManager;

    @Inject
    public UINavigator uiNavigator;

    @Inject
    public UserProfileViewModel viewModel;

    @Override // com.cccis.framework.ui.android.ViewController
    protected void run() throws Exception {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UserProfileViewController(BaseActivity activity, UserProfileView view, INavigationController iNavigationController) {
        super(activity, view, iNavigationController);
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(view, "view");
    }

    public final UserProfileViewModel getViewModel() {
        UserProfileViewModel userProfileViewModel = this.viewModel;
        if (userProfileViewModel != null) {
            return userProfileViewModel;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        return null;
    }

    public final void setViewModel(UserProfileViewModel userProfileViewModel) {
        Intrinsics.checkNotNullParameter(userProfileViewModel, "<set-?>");
        this.viewModel = userProfileViewModel;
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

    public final Bus getEventBus() {
        Bus bus = this.eventBus;
        if (bus != null) {
            return bus;
        }
        Intrinsics.throwUninitializedPropertyAccessException("eventBus");
        return null;
    }

    public final void setEventBus(Bus bus) {
        Intrinsics.checkNotNullParameter(bus, "<set-?>");
        this.eventBus = bus;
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

    @Override // com.cccis.cccone.app.ui.viewControllers.ActivityViewController, com.cccis.framework.ui.android.ViewController
    protected void onActivated() {
        super.onActivated();
        getViewModel().setRetake(false);
        configureAvatarView();
    }

    private final void configureAvatarView() {
        TView tview = this.view;
        Intrinsics.checkNotNull(tview);
        UserAvatarView userAvatarView = ((UserProfileView) tview).getUserAvatarView();
        userAvatarView.setDisplayName(getViewModel().getDisplayName());
        userAvatarView.setRepairerName(getViewModel().getRepairerName());
        String profileGuid = getViewModel().getProfileGuid();
        if (profileGuid != null) {
            updateAvatarHeroImage(profileGuid);
        } else {
            clearAvatarHeroImage();
        }
    }

    private final void updateAvatarHeroImage(String guid) {
        Tracer.traceDebug("update hero image with guid=%s", guid);
        TView tview = this.view;
        Intrinsics.checkNotNull(tview);
        CloudImageView userProfileView = ((UserProfileView) tview).getUserAvatarView().getAvatarHeroView().getUserProfileView();
        userProfileView.setImageProvider(getBitmapProviderFactory().create(guid, true));
        BuildersKt__Builders_commonKt.launch$default(CoroutineApplicationScope.INSTANCE.getDefaultThreadScope(), null, null, new AnonymousClass1(userProfileView, this, guid, null), 3, null);
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.navigationHub.user_profile.UserProfileViewController$updateAvatarHeroImage$1, reason: invalid class name */
    /* JADX INFO: compiled from: UserProfileViewController.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.navigationHub.user_profile.UserProfileViewController$updateAvatarHeroImage$1", f = "UserProfileViewController.kt", i = {}, l = {59}, m = "invokeSuspend", n = {}, nl = {60}, s = {}, v = 2)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $guid;
        final /* synthetic */ CloudImageView $heroImage;
        int label;
        final /* synthetic */ UserProfileViewController this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(CloudImageView cloudImageView, UserProfileViewController userProfileViewController, String str, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$heroImage = cloudImageView;
            this.this$0 = userProfileViewController;
            this.$guid = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$heroImage, this.this$0, this.$guid, continuation);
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
                    if (this.$heroImage.beginDownloadAsync(this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                this.this$0.getViewModel().setProfileImageSet(true);
            } catch (Exception e) {
                Tracer.traceError(e, "unable to get BitmapAttachment when loading attachment thumbnail for guid=" + this.$guid, new Object[0]);
            }
            return Unit.INSTANCE;
        }
    }

    private final void clearAvatarHeroImage() {
        TView tview = this.view;
        Intrinsics.checkNotNull(tview);
        ((UserProfileView) tview).getUserAvatarView().clearAvatarHeroView();
    }

    @Subscribe
    public final void onMyAccountDataChanged(MyAccountDataChanged event) {
        Intrinsics.checkNotNullParameter(event, "event");
        getViewModel().setProfileGuid(event.getWorker().getAttachmentGuid());
        String displayName = event.getWorker().getDisplayName();
        if (displayName != null) {
            getViewModel().setDisplayName(displayName);
        }
        configureAvatarView();
    }
}
