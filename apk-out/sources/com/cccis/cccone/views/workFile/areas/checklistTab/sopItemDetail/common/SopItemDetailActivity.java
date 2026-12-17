package com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.common;

import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.activity.OnBackPressedCallback;
import androidx.appcompat.widget.Toolbar;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.fragment.app.Fragment;
import androidx.navigation.compose.DialogNavigator;
import com.cccis.cccone.R;
import com.cccis.cccone.app.CCCOneApplication;
import com.cccis.cccone.app.camera.fusionai.WorkfileFusionAICameraActivityKt;
import com.cccis.cccone.app.ui.edgeToEdge.EdgeToEdgeUtil;
import com.cccis.cccone.app.ui.viewControllers.PhotoCaptureController;
import com.cccis.cccone.app.ui.views.alerts.error.ErrorAlertType;
import com.cccis.cccone.databinding.ActivitySopItemDetailBinding;
import com.cccis.cccone.p002domainobjects.DashLight;
import com.cccis.cccone.p002domainobjects.PhotoCaptureSource;
import com.cccis.cccone.p002domainobjects.WorkFile;
import com.cccis.cccone.p002domainobjects.WorkFileSopItem;
import com.cccis.cccone.p002domainobjects.WorkFileSopItemStatusType;
import com.cccis.cccone.views.AuthenticatedActivityComponent;
import com.cccis.cccone.views.workFile.areas.checklistTab.photoCapture.ChecklistPhotoCaptureController;
import com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.SopItemDetailComponent;
import com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.SopItemDetailFactory;
import com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.dashLights.DashLightDto;
import com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.dashLights.DashLightViewModel;
import com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.dashLights.SopItemDashLightsModel;
import com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.history.SopItemHistoryFragment;
import com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.note.SopItemNoteDetailFragment;
import com.cccis.cccone.views.workFile.common.WorkfileActivityBase;
import com.cccis.cccone.views.workFile.photoCapture.PhotoCaptureSession;
import com.cccis.cccone.views.workFile.photoCapture.controller.WorkfilePhotoCaptureControllerKt;
import com.cccis.framework.camera.CameraActivityKt;
import com.cccis.framework.core.android.async.UIThreadExecutor;
import com.cccis.framework.core.android.net.DeviceOfflineException;
import com.cccis.framework.core.android.net.NetworkConnectivityService;
import com.cccis.framework.core.android.tools.KeyboardManager;
import com.cccis.framework.core.common.dependencyInjection.IDaggerComponent;
import com.cccis.framework.core.common.exceptions.CCCException;
import com.cccis.framework.core.common.extensions.Bundle_OptionalKt;
import com.cccis.framework.core.common.serialization.JsonSerializer;
import com.cccis.framework.ui.android.BaseActivityKt;
import com.cccis.framework.ui.widget.bottomSheet.CCCBottomSheetDialog;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.firebase.messaging.Constants;
import com.google.gson.reflect.TypeToken;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.hildan.krossbow.stomp.headers.HeaderNames;

/* JADX INFO: compiled from: SopItemDetailActivity.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000Ï\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007*\u0001;\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010=\u001a\u00020>2\u0006\u0010?\u001a\u00020@2\b\u0010A\u001a\u0004\u0018\u00010BH\u0016J\u0014\u0010C\u001a\u0004\u0018\u00010B2\b\u0010D\u001a\u0004\u0018\u00010BH\u0016J\u0012\u0010K\u001a\u00020>2\b\u0010L\u001a\u0004\u0018\u00010MH\u0014J\b\u0010R\u001a\u00020>H\u0002J\b\u0010S\u001a\u00020>H\u0002J\b\u0010T\u001a\u00020>H\u0002J\f\u0010U\u001a\u0006\u0012\u0002\b\u00030\u000bH\u0002J\u0006\u0010V\u001a\u00020>J\u0006\u0010W\u001a\u00020>J\u000e\u0010X\u001a\u00020>2\u0006\u0010Y\u001a\u00020ZJ\u000e\u0010[\u001a\u00020>2\u0006\u0010Y\u001a\u00020ZJ\u0010\u0010\\\u001a\u00020>2\u0006\u0010\u0010\u001a\u00020\u0015H\u0007J\b\u0010]\u001a\u00020>H\u0016J\b\u0010^\u001a\u00020>H\u0014J\b\u0010_\u001a\u00020>H\u0014J\u0010\u0010`\u001a\u00020>2\u0006\u0010a\u001a\u00020MH\u0014J\u0012\u0010b\u001a\u00020>2\b\u0010L\u001a\u0004\u0018\u00010MH\u0002J\b\u0010c\u001a\u00020>H\u0002J\u0014\u0010d\u001a\u0004\u0018\u00010e2\b\u0010L\u001a\u0004\u0018\u00010MH\u0002J\u001a\u0010f\u001a\n\u0012\u0004\u0012\u000205\u0018\u0001042\b\u0010L\u001a\u0004\u0018\u00010MH\u0002J+\u0010g\u001a\u00020>2\u0006\u0010'\u001a\u00020(2\f\u0010h\u001a\b\u0012\u0004\u0012\u0002010i2\u0006\u0010j\u001a\u00020kH\u0016¢\u0006\u0002\u0010lJ\"\u0010m\u001a\u00020>2\u0006\u0010'\u001a\u00020(2\u0006\u0010n\u001a\u00020(2\b\u0010o\u001a\u0004\u0018\u00010pH\u0014J\u0006\u0010q\u001a\u00020>J\u0010\u0010r\u001a\u00020>2\u0006\u0010s\u001a\u00020%H\u0002J\b\u0010t\u001a\u00020>H\u0002J\u0012\u0010u\u001a\u00020>2\b\u0010o\u001a\u0004\u0018\u00010pH\u0002J\b\u0010v\u001a\u00020>H\u0002R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001e\u0010\n\u001a\u0006\u0012\u0002\b\u00030\u000bX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0010\u001a\u0004\u0018\u00010\u00118BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0014\u001a\u0004\u0018\u00010\u00158BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017R\u001e\u0010\u0018\u001a\u00020\u00198\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u001e\u0010\u001e\u001a\u00020\u001f8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u0012\u0010$\u001a\u0004\u0018\u00010%X\u0082\u000e¢\u0006\u0004\n\u0002\u0010&R\u0012\u0010'\u001a\u0004\u0018\u00010(X\u0082\u000e¢\u0006\u0004\n\u0002\u0010)R\u0010\u0010*\u001a\u0004\u0018\u00010+X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010,\u001a\u0004\u0018\u00010-X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010.\u001a\u0004\u0018\u00010/X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00100\u001a\u0004\u0018\u000101X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00102\u001a\u0004\u0018\u000101X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u00103\u001a\n\u0012\u0004\u0012\u000205\u0018\u000104X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00106\u001a\u0004\u0018\u000107X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00108\u001a\u00020%X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00109\u001a\u00020%X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010:\u001a\u00020;X\u0082\u0004¢\u0006\u0004\n\u0002\u0010<R\u001a\u0010E\u001a\u00020FX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\bG\u0010H\"\u0004\bI\u0010JR\u0014\u0010N\u001a\u00020O8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bP\u0010Q¨\u0006w"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/checklistTab/sopItemDetail/common/SopItemDetailActivity;", "Lcom/cccis/cccone/views/workFile/common/WorkfileActivityBase;", "<init>", "()V", "fragment", "Lcom/cccis/cccone/views/workFile/areas/checklistTab/sopItemDetail/common/SopItemBaseFragment;", "getFragment", "()Lcom/cccis/cccone/views/workFile/areas/checklistTab/sopItemDetail/common/SopItemBaseFragment;", "setFragment", "(Lcom/cccis/cccone/views/workFile/areas/checklistTab/sopItemDetail/common/SopItemBaseFragment;)V", "viewModel", "Lcom/cccis/cccone/views/workFile/areas/checklistTab/sopItemDetail/common/SopItemBaseModel;", "getViewModel", "()Lcom/cccis/cccone/views/workFile/areas/checklistTab/sopItemDetail/common/SopItemBaseModel;", "setViewModel", "(Lcom/cccis/cccone/views/workFile/areas/checklistTab/sopItemDetail/common/SopItemBaseModel;)V", "photoCaptureController", "Lcom/cccis/cccone/app/ui/viewControllers/PhotoCaptureController;", "getPhotoCaptureController", "()Lcom/cccis/cccone/app/ui/viewControllers/PhotoCaptureController;", "checklistPhotoCaptureController", "Lcom/cccis/cccone/views/workFile/areas/checklistTab/photoCapture/ChecklistPhotoCaptureController;", "getChecklistPhotoCaptureController", "()Lcom/cccis/cccone/views/workFile/areas/checklistTab/photoCapture/ChecklistPhotoCaptureController;", "factory", "Lcom/cccis/cccone/views/workFile/areas/checklistTab/sopItemDetail/SopItemDetailFactory;", "getFactory", "()Lcom/cccis/cccone/views/workFile/areas/checklistTab/sopItemDetail/SopItemDetailFactory;", "setFactory", "(Lcom/cccis/cccone/views/workFile/areas/checklistTab/sopItemDetail/SopItemDetailFactory;)V", "networkService", "Lcom/cccis/framework/core/android/net/NetworkConnectivityService;", "getNetworkService", "()Lcom/cccis/framework/core/android/net/NetworkConnectivityService;", "setNetworkService", "(Lcom/cccis/framework/core/android/net/NetworkConnectivityService;)V", "landscapeMode", "", "Ljava/lang/Boolean;", "requestCode", "", "Ljava/lang/Integer;", "sopItem", "Lcom/cccis/cccone/domainobjects/WorkFileSopItem;", "statusOverride", "Lcom/cccis/cccone/domainobjects/WorkFileSopItemStatusType;", HeaderNames.SESSION, "Lcom/cccis/cccone/views/workFile/photoCapture/PhotoCaptureSession;", "note", "", "photoGuid", "dashLightDtoList", "", "Lcom/cccis/cccone/views/workFile/areas/checklistTab/sopItemDetail/dashLights/DashLightDto;", DialogNavigator.NAME, "Lcom/cccis/framework/ui/widget/bottomSheet/CCCBottomSheetDialog;", "isKeypadVisible", "shouldResumeKeypad", "backPressedCallback", "com/cccis/cccone/views/workFile/areas/checklistTab/sopItemDetail/common/SopItemDetailActivity$backPressedCallback$1", "Lcom/cccis/cccone/views/workFile/areas/checklistTab/sopItemDetail/common/SopItemDetailActivity$backPressedCallback$1;", "inject", "", "instance", "", "component", "Lcom/cccis/framework/core/common/dependencyInjection/IDaggerComponent;", "createComponent", "parentComponent", "binding", "Lcom/cccis/cccone/databinding/ActivitySopItemDetailBinding;", "getBinding", "()Lcom/cccis/cccone/databinding/ActivitySopItemDetailBinding;", "setBinding", "(Lcom/cccis/cccone/databinding/ActivitySopItemDetailBinding;)V", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "rootLayout", "Landroidx/coordinatorlayout/widget/CoordinatorLayout;", "getRootLayout", "()Landroidx/coordinatorlayout/widget/CoordinatorLayout;", "setKeyboardListener", "restoreDetailValues", "addInjections", "createViewModel", "configureTitle", "resumeKeyboardForNotes", "configureCompleteBtn", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Landroid/view/View$OnClickListener;", "configureTrainingBtn", "onCapturePhoto", "finishAfterTransition", "onStop", "onDestroy", "onSaveInstanceState", "outState", "restoreSavedState", "grabIntentExtras", "restorePhotoCaptureSession", "Lcom/cccis/cccone/views/workFile/photoCapture/PhotoCaptureSession$SavedState;", "restoreDashLightDtoList", "onRequestPermissionsResult", "permissions", "", "grantResults", "", "(I[Ljava/lang/String;[I)V", "onActivityResult", "resultCode", Constants.ScionAnalytics.MessageType.DATA_MESSAGE, "Landroid/content/Intent;", "endImmediately", "onPhotoCapturedResult", "isCustomCamera", "onPhotoCaptureCancelledResult", "onGalleryPhotosSelectedResult", "showDiscardEditsDialog", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class SopItemDetailActivity extends WorkfileActivityBase {
    public static final int $stable = 8;
    private final SopItemDetailActivity$backPressedCallback$1 backPressedCallback = new OnBackPressedCallback() { // from class: com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.common.SopItemDetailActivity$backPressedCallback$1
        {
            super(true);
        }

        @Override // androidx.activity.OnBackPressedCallback
        public void handleOnBackPressed() {
            boolean isDirty = this.this$0.getViewModel().getIsDirty();
            SopItemDetailActivity sopItemDetailActivity = this.this$0;
            if (isDirty) {
                sopItemDetailActivity.showDiscardEditsDialog();
            } else {
                sopItemDetailActivity.endImmediately();
            }
        }
    };
    public ActivitySopItemDetailBinding binding;
    private List<DashLightDto> dashLightDtoList;
    private CCCBottomSheetDialog dialog;

    @Inject
    public SopItemDetailFactory factory;
    public SopItemBaseFragment fragment;
    private boolean isKeypadVisible;
    private Boolean landscapeMode;

    @Inject
    public NetworkConnectivityService networkService;
    private String note;
    private String photoGuid;
    private Integer requestCode;
    private PhotoCaptureSession session;
    private boolean shouldResumeKeypad;
    private WorkFileSopItem sopItem;
    private WorkFileSopItemStatusType statusOverride;
    public SopItemBaseModel<?> viewModel;

    public final SopItemBaseFragment getFragment() {
        SopItemBaseFragment sopItemBaseFragment = this.fragment;
        if (sopItemBaseFragment != null) {
            return sopItemBaseFragment;
        }
        Intrinsics.throwUninitializedPropertyAccessException("fragment");
        return null;
    }

    public final void setFragment(SopItemBaseFragment sopItemBaseFragment) {
        Intrinsics.checkNotNullParameter(sopItemBaseFragment, "<set-?>");
        this.fragment = sopItemBaseFragment;
    }

    public final SopItemBaseModel<?> getViewModel() {
        SopItemBaseModel<?> sopItemBaseModel = this.viewModel;
        if (sopItemBaseModel != null) {
            return sopItemBaseModel;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        return null;
    }

    public final void setViewModel(SopItemBaseModel<?> sopItemBaseModel) {
        Intrinsics.checkNotNullParameter(sopItemBaseModel, "<set-?>");
        this.viewModel = sopItemBaseModel;
    }

    private final PhotoCaptureController getPhotoCaptureController() {
        ChecklistPhotoCaptureController itemPhotoCaptureController;
        SopItemBaseFragment fragment = getFragment();
        SopItemDetailBaseFragment sopItemDetailBaseFragment = fragment instanceof SopItemDetailBaseFragment ? (SopItemDetailBaseFragment) fragment : null;
        if (sopItemDetailBaseFragment == null || (itemPhotoCaptureController = sopItemDetailBaseFragment.getItemPhotoCaptureController()) == null) {
            return null;
        }
        return itemPhotoCaptureController.getPhotoCaptureController();
    }

    private final ChecklistPhotoCaptureController getChecklistPhotoCaptureController() {
        SopItemBaseFragment fragment = getFragment();
        SopItemDetailBaseFragment sopItemDetailBaseFragment = fragment instanceof SopItemDetailBaseFragment ? (SopItemDetailBaseFragment) fragment : null;
        if (sopItemDetailBaseFragment != null) {
            return sopItemDetailBaseFragment.getItemPhotoCaptureController();
        }
        return null;
    }

    public final SopItemDetailFactory getFactory() {
        SopItemDetailFactory sopItemDetailFactory = this.factory;
        if (sopItemDetailFactory != null) {
            return sopItemDetailFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("factory");
        return null;
    }

    public final void setFactory(SopItemDetailFactory sopItemDetailFactory) {
        Intrinsics.checkNotNullParameter(sopItemDetailFactory, "<set-?>");
        this.factory = sopItemDetailFactory;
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

    @Override // com.cccis.framework.ui.android.BaseActivity, com.cccis.framework.core.common.dependencyInjection.IInjector
    public void inject(Object instance, IDaggerComponent component) {
        Intrinsics.checkNotNullParameter(instance, "instance");
        super.inject(instance, component);
        if (component instanceof SopItemDetailComponent) {
            SopItemDetailComponent.INSTANCE.inject(instance, (SopItemDetailComponent) component);
        }
    }

    @Override // com.cccis.framework.ui.android.BaseActivity, com.cccis.framework.core.common.dependencyInjection.IInjector
    public IDaggerComponent createComponent(IDaggerComponent parentComponent) {
        if ((parentComponent instanceof AuthenticatedActivityComponent) && getWorkfile() != null) {
            WorkFile workfile = getWorkfile();
            Intrinsics.checkNotNull(workfile);
            return ((AuthenticatedActivityComponent) parentComponent).getChecklistDetailComponentFactory().create(this, workfile, getJob());
        }
        return super.createComponent(parentComponent);
    }

    public final ActivitySopItemDetailBinding getBinding() {
        ActivitySopItemDetailBinding activitySopItemDetailBinding = this.binding;
        if (activitySopItemDetailBinding != null) {
            return activitySopItemDetailBinding;
        }
        Intrinsics.throwUninitializedPropertyAccessException("binding");
        return null;
    }

    public final void setBinding(ActivitySopItemDetailBinding activitySopItemDetailBinding) {
        Intrinsics.checkNotNullParameter(activitySopItemDetailBinding, "<set-?>");
        this.binding = activitySopItemDetailBinding;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.cccis.cccone.app.BaseRFActivity, com.cccis.framework.ui.android.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        getOnBackPressedDispatcher().addCallback(this, this.backPressedCallback);
        grabIntentExtras();
        restoreSavedState(savedInstanceState);
        if (Intrinsics.areEqual((Object) this.landscapeMode, (Object) true)) {
            setRequestedOrientation(0);
        }
        SopItemDetailActivity sopItemDetailActivity = this;
        ActivitySopItemDetailBinding activitySopItemDetailBindingInflate = ActivitySopItemDetailBinding.inflate(LayoutInflater.from(sopItemDetailActivity));
        Intrinsics.checkNotNullExpressionValue(activitySopItemDetailBindingInflate, "inflate(...)");
        setBinding(activitySopItemDetailBindingInflate);
        setContentView(getBinding().getRoot());
        EdgeToEdgeUtil.configureSystemBarsColor$default(EdgeToEdgeUtil.INSTANCE, this, R.color.white, false, 4, null);
        overridePendingTransition(com.cccis.framework.ui.R.anim.slide_in_right, com.cccis.framework.ui.R.anim.hold);
        setViewModel(createViewModel());
        Fragment fragmentFindFragmentByTag = getSupportFragmentManager().findFragmentByTag(getViewModel().getTypeName());
        SopItemBaseFragment sopItemBaseFragmentCreateFragmentFor = fragmentFindFragmentByTag instanceof SopItemBaseFragment ? (SopItemBaseFragment) fragmentFindFragmentByTag : null;
        if (sopItemBaseFragmentCreateFragmentFor == null) {
            sopItemBaseFragmentCreateFragmentFor = getFactory().createFragmentFor(getViewModel());
        }
        setFragment(sopItemBaseFragmentCreateFragmentFor);
        if (savedInstanceState == null) {
            getSupportFragmentManager().beginTransaction().replace(R.id.sopItemDetailContainer, getFragment(), getViewModel().getTypeName()).commitNow();
        }
        addInjections();
        restoreDetailValues();
        setKeyboardListener();
        CCCOneApplication.INSTANCE.getCCCOneApplication(sopItemDetailActivity).registerPhotoCaptureActivityType(getClass());
    }

    private final CoordinatorLayout getRootLayout() {
        CoordinatorLayout rootLayout = getBinding().rootLayout;
        Intrinsics.checkNotNullExpressionValue(rootLayout, "rootLayout");
        return rootLayout;
    }

    private final void setKeyboardListener() {
        getRootLayout().getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.common.SopItemDetailActivity$$ExternalSyntheticLambda2
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                SopItemDetailActivity.setKeyboardListener$lambda$0(this.f$0);
            }
        });
    }

    static final void setKeyboardListener$lambda$0(SopItemDetailActivity sopItemDetailActivity) {
        Rect rect = new Rect();
        sopItemDetailActivity.getRootLayout().getWindowVisibleDisplayFrame(rect);
        int height = sopItemDetailActivity.getRootLayout().getRootView().getHeight();
        int i = height - rect.bottom;
        boolean z = sopItemDetailActivity.isKeypadVisible;
        boolean z2 = ((double) i) > ((double) height) * 0.15d;
        sopItemDetailActivity.isKeypadVisible = z2;
        if (z != z2) {
            sopItemDetailActivity.getFragment().onKeyboardVisibilityChanged(sopItemDetailActivity.isKeypadVisible);
        }
    }

    private final void restoreDetailValues() {
        PhotoCaptureController photoCaptureController;
        if (this.session != null && (photoCaptureController = getPhotoCaptureController()) != null) {
            photoCaptureController.setSession(this.session);
        }
        if (this.photoGuid != null) {
            SopItemBaseModel<?> viewModel = getViewModel();
            SopItemDetailBaseModel sopItemDetailBaseModel = viewModel instanceof SopItemDetailBaseModel ? (SopItemDetailBaseModel) viewModel : null;
            if (sopItemDetailBaseModel != null) {
                sopItemDetailBaseModel.setAttachmentGuid(this.photoGuid);
            }
            SopItemBaseModel<?> viewModel2 = getViewModel();
            SopItemDetailBaseModel sopItemDetailBaseModel2 = viewModel2 instanceof SopItemDetailBaseModel ? (SopItemDetailBaseModel) viewModel2 : null;
            if (sopItemDetailBaseModel2 != null) {
                String str = this.photoGuid;
                Intrinsics.checkNotNull(str);
                sopItemDetailBaseModel2.updateGuidObservable(str);
            }
        }
        if (this.note != null) {
            SopItemBaseModel<?> viewModel3 = getViewModel();
            SopItemDetailBaseModel sopItemDetailBaseModel3 = viewModel3 instanceof SopItemDetailBaseModel ? (SopItemDetailBaseModel) viewModel3 : null;
            if (sopItemDetailBaseModel3 != null) {
                sopItemDetailBaseModel3.setNote(this.note);
            }
        }
        if (this.dashLightDtoList != null) {
            SopItemBaseModel<?> viewModel4 = getViewModel();
            SopItemDashLightsModel sopItemDashLightsModel = viewModel4 instanceof SopItemDashLightsModel ? (SopItemDashLightsModel) viewModel4 : null;
            if (sopItemDashLightsModel != null) {
                List<DashLightDto> list = this.dashLightDtoList;
                Intrinsics.checkNotNull(list);
                List<DashLightDto> list2 = list;
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
                for (DashLightDto dashLightDto : list2) {
                    arrayList.add(new DashLightViewModel(dashLightDto.getDashLight(), dashLightDto.isSelected()));
                }
                sopItemDashLightsModel.setDashLights(CollectionsKt.toMutableList((Collection) arrayList));
            }
        }
    }

    private final void addInjections() {
        inject(getViewModel(), getDaggerComponent());
        inject(getFragment(), getDaggerComponent());
        Unit unit = Unit.INSTANCE;
        if (this.viewModel != null) {
            getFragment().setBaseModel(getViewModel());
            getFragment().onFragmentInjected();
        }
    }

    private final SopItemBaseModel<?> createViewModel() {
        Integer num = this.requestCode;
        if (num != null && num.intValue() == 59662) {
            SopItemDetailFactory factory = getFactory();
            WorkFileSopItem workFileSopItem = this.sopItem;
            Intrinsics.checkNotNull(workFileSopItem);
            WorkFile workfile = getWorkfile();
            Intrinsics.checkNotNull(workfile);
            return factory.createViewModelFor(workFileSopItem, workfile);
        }
        if (num != null && num.intValue() == 59663) {
            SopItemDetailFactory factory2 = getFactory();
            WorkFileSopItem workFileSopItem2 = this.sopItem;
            Intrinsics.checkNotNull(workFileSopItem2);
            WorkFile workfile2 = getWorkfile();
            Intrinsics.checkNotNull(workfile2);
            return factory2.createHistoryModelFor(workFileSopItem2, workfile2);
        }
        if (num == null || num.intValue() != 59664) {
            throw new UnsupportedOperationException("unknown request code: " + this.requestCode);
        }
        SopItemDetailFactory factory3 = getFactory();
        WorkFileSopItem workFileSopItem3 = this.sopItem;
        Intrinsics.checkNotNull(workFileSopItem3);
        WorkFile workfile3 = getWorkfile();
        Intrinsics.checkNotNull(workfile3);
        return factory3.createNoteDetailModelFor(workFileSopItem3, workfile3, this.statusOverride);
    }

    public final void configureTitle() {
        Toolbar toolbar = getToolbar();
        if (toolbar == null) {
            throw new IllegalArgumentException("Required value was null.".toString());
        }
        TextView textView = (TextView) toolbar.findViewById(R.id.tb_title);
        textView.setText(getViewModel().getNameLabel());
        if ((getFragment() instanceof SopItemHistoryFragment) || (getFragment() instanceof SopItemNoteDetailFragment)) {
            return;
        }
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.common.SopItemDetailActivity$$ExternalSyntheticLambda5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SopItemDetailActivity.configureTitle$lambda$0$0(this.f$0, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureTitle$lambda$0$0(final SopItemDetailActivity sopItemDetailActivity, View view) {
        if (sopItemDetailActivity.isKeypadVisible) {
            sopItemDetailActivity.shouldResumeKeypad = true;
        }
        sopItemDetailActivity.getAppDialog().displayLongTitleBar(sopItemDetailActivity.getViewModel().getNameLabel(), new DialogInterface.OnDismissListener() { // from class: com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.common.SopItemDetailActivity$$ExternalSyntheticLambda0
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                SopItemDetailActivity.configureTitle$lambda$0$0$0(this.f$0, dialogInterface);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureTitle$lambda$0$0$0(SopItemDetailActivity sopItemDetailActivity, DialogInterface dialogInterface) {
        if (sopItemDetailActivity.shouldResumeKeypad) {
            sopItemDetailActivity.shouldResumeKeypad = false;
            sopItemDetailActivity.resumeKeyboardForNotes();
        }
    }

    public final void resumeKeyboardForNotes() {
        UIThreadExecutor.execute(new Runnable() { // from class: com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.common.SopItemDetailActivity$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                SopItemDetailActivity.resumeKeyboardForNotes$lambda$0(this.f$0);
            }
        }, 100L);
    }

    static final void resumeKeyboardForNotes$lambda$0(SopItemDetailActivity sopItemDetailActivity) {
        KeyboardManager keyboardManager = sopItemDetailActivity.getKeyboardManager();
        SopItemBaseFragment fragment = sopItemDetailActivity.getFragment();
        SopItemDetailBaseFragment sopItemDetailBaseFragment = fragment instanceof SopItemDetailBaseFragment ? (SopItemDetailBaseFragment) fragment : null;
        EditText requireNotesEdit = sopItemDetailBaseFragment != null ? sopItemDetailBaseFragment.getRequireNotesEdit() : null;
        Intrinsics.checkNotNull(requireNotesEdit);
        keyboardManager.showKeyboard(requireNotesEdit);
    }

    public final void configureCompleteBtn(View.OnClickListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        Toolbar toolbar = getToolbar();
        if (toolbar == null) {
            throw new IllegalArgumentException("Required value was null.".toString());
        }
        Button button = (Button) toolbar.findViewById(R.id.tb_button);
        button.setVisibility(0);
        button.setOnClickListener(listener);
    }

    public final void configureTrainingBtn(View.OnClickListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        Toolbar toolbar = getToolbar();
        if (toolbar == null) {
            throw new IllegalArgumentException("Required value was null.".toString());
        }
        ImageView imageView = (ImageView) toolbar.findViewById(R.id.tb_training_btn);
        imageView.setClickable(true);
        imageView.setVisibility(0);
        imageView.setOnClickListener(listener);
    }

    public final void onCapturePhoto(final ChecklistPhotoCaptureController photoCaptureController) {
        Intrinsics.checkNotNullParameter(photoCaptureController, "photoCaptureController");
        View viewInflate = getLayoutInflater().inflate(R.layout.workfile_menu_add_photo, (ViewGroup) null);
        CCCBottomSheetDialog cCCBottomSheetDialog = new CCCBottomSheetDialog(this, R.style.BottomSheetDialogTheme);
        Intrinsics.checkNotNull(viewInflate);
        this.dialog = cCCBottomSheetDialog.initContentView(viewInflate);
        LinearLayout linearLayout = (LinearLayout) viewInflate.findViewById(R.id.camera);
        if (linearLayout != null) {
            linearLayout.setOnClickListener(new View.OnClickListener() { // from class: com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.common.SopItemDetailActivity$$ExternalSyntheticLambda3
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    SopItemDetailActivity.onCapturePhoto$lambda$0(photoCaptureController, this, view);
                }
            });
        }
        LinearLayout linearLayout2 = (LinearLayout) viewInflate.findViewById(R.id.library);
        if (linearLayout2 != null) {
            linearLayout2.setOnClickListener(new View.OnClickListener() { // from class: com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.common.SopItemDetailActivity$$ExternalSyntheticLambda4
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    SopItemDetailActivity.onCapturePhoto$lambda$1(this.f$0, photoCaptureController, view);
                }
            });
        }
        CCCBottomSheetDialog cCCBottomSheetDialog2 = this.dialog;
        if (cCCBottomSheetDialog2 != null) {
            cCCBottomSheetDialog2.show();
        }
    }

    static final void onCapturePhoto$lambda$0(ChecklistPhotoCaptureController checklistPhotoCaptureController, SopItemDetailActivity sopItemDetailActivity, View view) {
        try {
            checklistPhotoCaptureController.capturePhoto(PhotoCaptureSource.Camera);
        } catch (CCCException e) {
            sopItemDetailActivity.getAppDialog().displayError(e, e.getMessage());
        } finally {
            CCCBottomSheetDialog cCCBottomSheetDialog = sopItemDetailActivity.dialog;
            if (cCCBottomSheetDialog != null) {
                cCCBottomSheetDialog.dismiss();
            }
        }
    }

    static final void onCapturePhoto$lambda$1(SopItemDetailActivity sopItemDetailActivity, ChecklistPhotoCaptureController checklistPhotoCaptureController, View view) {
        CCCBottomSheetDialog cCCBottomSheetDialog;
        try {
            try {
                if (!sopItemDetailActivity.getNetworkService().isDeviceOnline()) {
                    throw new DeviceOfflineException();
                }
                checklistPhotoCaptureController.capturePhoto(PhotoCaptureSource.Library);
                CCCBottomSheetDialog cCCBottomSheetDialog2 = sopItemDetailActivity.dialog;
                if (cCCBottomSheetDialog2 != null) {
                    cCCBottomSheetDialog2.dismiss();
                }
            } catch (DeviceOfflineException unused) {
                sopItemDetailActivity.getAppDialog().displayAlertBar(WorkfilePhotoCaptureControllerKt.IMPORT_PHOTO_OFFLINE_ERROR_MESSAGE, ErrorAlertType.InternetConnection.toString());
                cCCBottomSheetDialog = sopItemDetailActivity.dialog;
                if (cCCBottomSheetDialog == null) {
                    return;
                }
                cCCBottomSheetDialog.dismiss();
            } catch (CCCException e) {
                sopItemDetailActivity.getAppDialog().displayError(e, e.getMessage());
                cCCBottomSheetDialog = sopItemDetailActivity.dialog;
                if (cCCBottomSheetDialog == null) {
                    return;
                }
                cCCBottomSheetDialog.dismiss();
            }
        } catch (Throwable th) {
            CCCBottomSheetDialog cCCBottomSheetDialog3 = sopItemDetailActivity.dialog;
            if (cCCBottomSheetDialog3 != null) {
                cCCBottomSheetDialog3.dismiss();
            }
            throw th;
        }
    }

    @Override // android.app.Activity
    public void finishAfterTransition() {
        super.finishAfterTransition();
        overridePendingTransition(com.cccis.framework.ui.R.anim.hold, com.cccis.framework.ui.R.anim.slide_out_right);
    }

    @Override // com.cccis.framework.ui.android.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onStop() {
        CCCBottomSheetDialog cCCBottomSheetDialog = this.dialog;
        if (cCCBottomSheetDialog != null) {
            cCCBottomSheetDialog.dismiss();
        }
        super.onStop();
    }

    @Override // com.cccis.cccone.views.workFile.common.WorkfileActivityBase, com.cccis.cccone.app.BaseRFActivity, com.cccis.framework.ui.android.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        IDaggerComponent daggerComponent = getDaggerComponent();
        Intrinsics.checkNotNull(daggerComponent, "null cannot be cast to non-null type com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.SopItemDetailComponent");
        ((SopItemDetailComponent) daggerComponent).getWorkfileViewModel().dispose();
        super.onDestroy();
    }

    @Override // com.cccis.cccone.views.workFile.common.WorkfileActivityBase, com.cccis.framework.ui.android.BaseActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onSaveInstanceState(Bundle outState) {
        List<DashLightViewModel> dashLights;
        PhotoCaptureSession session;
        Intrinsics.checkNotNullParameter(outState, "outState");
        SopItemBaseModel<?> viewModel = getViewModel();
        SopItemDetailBaseModel sopItemDetailBaseModel = viewModel instanceof SopItemDetailBaseModel ? (SopItemDetailBaseModel) viewModel : null;
        String note = sopItemDetailBaseModel != null ? sopItemDetailBaseModel.getNote() : null;
        if (note != null && !StringsKt.isBlank(note)) {
            Intrinsics.checkNotNull(sopItemDetailBaseModel);
            outState.putString(SopItemDetailActivityKt.SAVED_STATE_NOTE, sopItemDetailBaseModel.getNote());
        }
        String attachmentGuid = sopItemDetailBaseModel != null ? sopItemDetailBaseModel.getAttachmentGuid() : null;
        if (attachmentGuid != null && !StringsKt.isBlank(attachmentGuid)) {
            Intrinsics.checkNotNull(sopItemDetailBaseModel);
            outState.putString(SopItemDetailActivityKt.SAVED_STATE_PHOTO_GUID, sopItemDetailBaseModel.getAttachmentGuid());
        }
        PhotoCaptureController photoCaptureController = getPhotoCaptureController();
        if (photoCaptureController != null && (session = photoCaptureController.getSession()) != null) {
            outState.putString(WorkfilePhotoCaptureControllerKt.PHOTO_CAPTURE_SESSION_SAVED_STATE_KEY, new JsonSerializer().serialize(session.getSaveState()));
        }
        SopItemBaseModel<?> viewModel2 = getViewModel();
        SopItemDashLightsModel sopItemDashLightsModel = viewModel2 instanceof SopItemDashLightsModel ? (SopItemDashLightsModel) viewModel2 : null;
        if (sopItemDashLightsModel != null && (dashLights = sopItemDashLightsModel.getDashLights()) != null && !dashLights.isEmpty()) {
            List<DashLightViewModel> dashLights2 = sopItemDashLightsModel.getDashLights();
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(dashLights2, 10));
            for (DashLightViewModel dashLightViewModel : dashLights2) {
                DashLight dashLight = dashLightViewModel.getDashLight();
                Intrinsics.checkNotNullExpressionValue(dashLight, "getDashLight(...)");
                arrayList.add(new DashLightDto(dashLight, dashLightViewModel.isSelected()));
            }
            this.dashLightDtoList = arrayList;
            outState.putString(SopItemDetailActivityKt.SAVED_STATE_DASH_LIGHTS_DTO, new JsonSerializer().serialize(this.dashLightDtoList));
        }
        getSupportFragmentManager().putFragment(outState, getViewModel().getTypeName(), getFragment());
        super.onSaveInstanceState(outState);
    }

    private final void restoreSavedState(Bundle savedInstanceState) {
        if (savedInstanceState != null) {
            PhotoCaptureSession.SavedState savedStateRestorePhotoCaptureSession = restorePhotoCaptureSession(savedInstanceState);
            if (savedStateRestorePhotoCaptureSession != null) {
                PhotoCaptureSession photoCaptureSession = new PhotoCaptureSession(savedStateRestorePhotoCaptureSession);
                photoCaptureSession.restoreUriSavedState(savedStateRestorePhotoCaptureSession, this);
                this.session = photoCaptureSession;
            }
            this.photoGuid = savedInstanceState.getString(SopItemDetailActivityKt.SAVED_STATE_PHOTO_GUID);
            this.note = savedInstanceState.getString(SopItemDetailActivityKt.SAVED_STATE_NOTE);
            this.dashLightDtoList = restoreDashLightDtoList(savedInstanceState);
        }
    }

    private final void grabIntentExtras() {
        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            this.landscapeMode = Boolean.valueOf(extras.getBoolean(BaseActivityKt.LANDSCAPE_KEY, false));
            Integer numValueOf = Integer.valueOf(extras.getInt(BaseActivityKt.REQUEST_CODE_KEY, -1));
            if (numValueOf.intValue() == -1) {
                throw new IllegalStateException("no request code intent-extra".toString());
            }
            this.requestCode = numValueOf;
            Parcelable parcelable = extras.getParcelable(SopItemDetailActivityKt.SOP_ITEM_DETAIL_KEY);
            Intrinsics.checkNotNull(parcelable);
            this.sopItem = SopItemDetailDtoKt.toDomainObject((WorkfileSopItemDto) parcelable);
            Integer optionalInt = Bundle_OptionalKt.getOptionalInt(extras, SopItemDetailActivityKt.SOP_ITEM_DETAIL_NEW_STATUS_KEY);
            this.statusOverride = optionalInt != null ? WorkFileSopItemStatusType.fromId(Integer.valueOf(optionalInt.intValue())) : null;
        }
    }

    private final PhotoCaptureSession.SavedState restorePhotoCaptureSession(Bundle savedInstanceState) {
        String string;
        if (savedInstanceState == null || (string = savedInstanceState.getString(WorkfilePhotoCaptureControllerKt.PHOTO_CAPTURE_SESSION_SAVED_STATE_KEY)) == null) {
            return null;
        }
        return (PhotoCaptureSession.SavedState) new JsonSerializer().deserialize(string, PhotoCaptureSession.SavedState.class);
    }

    private final List<DashLightDto> restoreDashLightDtoList(Bundle savedInstanceState) {
        String string;
        if (savedInstanceState == null || (string = savedInstanceState.getString(SopItemDetailActivityKt.SAVED_STATE_DASH_LIGHTS_DTO)) == null) {
            return null;
        }
        return (List) new JsonSerializer().deserialize(string, new TypeToken<List<? extends DashLightDto>>() { // from class: com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.common.SopItemDetailActivity$restoreDashLightDtoList$1$1
        }.getType());
    }

    @Override // com.cccis.framework.ui.android.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults) {
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        Intrinsics.checkNotNullParameter(grantResults, "grantResults");
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        PhotoCaptureController photoCaptureController = getPhotoCaptureController();
        if (photoCaptureController != null) {
            photoCaptureController.onRequestPermissionsResult(requestCode, permissions, grantResults);
        }
    }

    @Override // com.cccis.framework.ui.android.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        Bundle extras;
        if (requestCode != 3001) {
            if (requestCode != 3002) {
                super.onActivityResult(requestCode, resultCode, data);
                return;
            } else {
                if (resultCode == -1) {
                    onGalleryPhotosSelectedResult(data);
                    return;
                }
                return;
            }
        }
        if (resultCode != -1) {
            if (resultCode != 0) {
                return;
            }
            onPhotoCaptureCancelledResult();
            return;
        }
        String stringExtra = data != null ? data.getStringExtra(WorkfileFusionAICameraActivityKt.EXTRA_FUSION_AI_CAPTURED_PHOTO_GUID) : null;
        if (stringExtra != null) {
            ChecklistPhotoCaptureController checklistPhotoCaptureController = getChecklistPhotoCaptureController();
            if (checklistPhotoCaptureController != null) {
                checklistPhotoCaptureController.onFusionAIPhotoCaptured(stringExtra);
                return;
            }
            return;
        }
        boolean z = false;
        if (data != null && (extras = data.getExtras()) != null && extras.getBoolean(CameraActivityKt.EXTRA_CUSTOM_CAMERA_FLAG)) {
            z = true;
        }
        onPhotoCapturedResult(z);
    }

    public final void endImmediately() {
        setEnabled(false);
        getOnBackPressedDispatcher().onBackPressed();
        setEnabled(true);
    }

    private final void onPhotoCapturedResult(boolean isCustomCamera) {
        PhotoCaptureController photoCaptureController = getPhotoCaptureController();
        if (photoCaptureController != null) {
            photoCaptureController.onPhotoCaptured(isCustomCamera);
        }
    }

    private final void onPhotoCaptureCancelledResult() {
        PhotoCaptureController photoCaptureController = getPhotoCaptureController();
        if (photoCaptureController != null) {
            photoCaptureController.onPhotoCaptureCancelled();
        }
    }

    private final void onGalleryPhotosSelectedResult(Intent data) {
        PhotoCaptureController photoCaptureController = getPhotoCaptureController();
        if (photoCaptureController != null) {
            photoCaptureController.onGalleryPhotosSelected(data);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showDiscardEditsDialog() {
        getAppDialog().displayNegativePositivePickerDialog(R.string.discardChanges, (CharSequence) null, R.string.discardButton, R.string.cancel_all_caps, new DialogInterface.OnClickListener() { // from class: com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.common.SopItemDetailActivity$$ExternalSyntheticLambda6
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                SopItemDetailActivity.showDiscardEditsDialog$lambda$0(this.f$0, dialogInterface, i);
            }
        });
    }

    static final void showDiscardEditsDialog$lambda$0(SopItemDetailActivity sopItemDetailActivity, DialogInterface dialogInterface, int i) {
        if (i != -2) {
            return;
        }
        dialogInterface.dismiss();
        sopItemDetailActivity.endImmediately();
    }
}
