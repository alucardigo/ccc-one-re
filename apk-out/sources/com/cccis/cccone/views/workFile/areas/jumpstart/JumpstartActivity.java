package com.cccis.cccone.views.workFile.areas.jumpstart;

import android.R;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.AssetManager;
import android.os.Bundle;
import androidx.activity.compose.ComponentActivityKt;
import androidx.compose.animation.AnimatedContentScope;
import androidx.compose.animation.AnimatedVisibilityKt;
import androidx.compose.animation.AnimatedVisibilityScope;
import androidx.compose.animation.EnterExitTransitionKt;
import androidx.compose.animation.EnterTransition;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.EasingKt;
import androidx.compose.animation.core.TweenSpec;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.core.content.ContextCompat;
import androidx.core.view.PointerIconCompat;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.compose.LifecycleEffectKt;
import androidx.lifecycle.compose.LifecyclePauseOrDisposeEffectResult;
import androidx.lifecycle.compose.LifecycleResumePauseEffectScope;
import androidx.navigation.NavBackStackEntry;
import androidx.navigation.NavController;
import androidx.navigation.NavGraphBuilder;
import androidx.navigation.NavHostController;
import androidx.navigation.Navigator;
import androidx.navigation.compose.NavGraphBuilderKt;
import androidx.navigation.compose.NavHostControllerKt;
import androidx.navigation.compose.NavHostKt;
import com.cccis.cccone.app.AppViewModel;
import com.cccis.cccone.app.ui.compose.NavController_ExtKt;
import com.cccis.cccone.app.ui.compose.theme.ThemeKt;
import com.cccis.cccone.businessLogic.WorkfileBusinessLogic;
import com.cccis.cccone.p002domainobjects.WorkFile;
import com.cccis.cccone.p002domainobjects.jumpstart.DisambiguationResponseDto;
import com.cccis.cccone.p002domainobjects.jumpstart.JumpStartBeginResponseDto;
import com.cccis.cccone.services.jumpstart.JumpStartValidationError;
import com.cccis.cccone.services.sso.IOktaService;
import com.cccis.cccone.tools.BundleTooLargeHelper;
import com.cccis.cccone.views.AuthenticatedActivityComponent;
import com.cccis.cccone.views.workFile.AcquireWorkfileViewModelEvent;
import com.cccis.cccone.views.workFile.WorkfileController;
import com.cccis.cccone.views.workFile.areas.common.bottomSheet.BottomSheetPickerView;
import com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.graphics.SVGRestApi;
import com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.graphics.svg.SVGCache;
import com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.graphics.viewmodels.DisambiguationGraphicsViewModel;
import com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.graphics.viewmodels.GraphicsGroupSelectViewModel;
import com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.graphics.viewmodels.IGraphicsGroupSelectViewModel;
import com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.graphics.viewmodels.JumpstartGroupingModel;
import com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.graphics.viewmodels.JumpstartSubgroupModel;
import com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.graphics.views.DisambiguationGraphicsViewKt;
import com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.graphics.views.GraphicsGroupBottomSheetPickerAdapter;
import com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.graphics.views.GraphicsGroupSelectListener;
import com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.graphics.views.GraphicsGroupingUpdateListener;
import com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.viewmodels.DisambiguationViewModel;
import com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.views.DisambiguationViewKt;
import com.cccis.cccone.views.workFile.areas.jumpstart.loading.JumpstartLoadingViewKt;
import com.cccis.cccone.views.workFile.areas.jumpstart.navigation.NavPathKt;
import com.cccis.cccone.views.workFile.areas.jumpstart.partUK.viewmodels.PartUkListViewModel;
import com.cccis.cccone.views.workFile.areas.jumpstart.partUK.views.PartUkExpandableListViewKt;
import com.cccis.cccone.views.workFile.areas.vehicle.claimOffice.ClaimOfficeImpactPointRepository;
import com.cccis.cccone.views.workFile.common.WorkfileActivityBase;
import com.cccis.cccone.views.workFile.common.WorkfileLockPromptProvider;
import com.cccis.cccone.views.workFile.viewModels.WorkfileViewModel;
import com.cccis.framework.core.android.async.CoroutineApplicationScope;
import com.cccis.framework.core.android.configuration.UserSettingsService;
import com.cccis.framework.core.android.net.NetworkConnectivityService;
import com.cccis.framework.core.common.api.Tracer;
import com.cccis.framework.core.common.dependencyInjection.IDaggerComponent;
import com.cccis.framework.core.common.tools.ExceptionUtilExtensions;
import com.cccis.framework.ui.widget.bottomSheet.CCCBottomSheetDialog;
import com.google.accompanist.insets.WindowInsetsKt;
import com.google.accompanist.systemuicontroller.SystemUiController;
import com.google.accompanist.systemuicontroller.SystemUiControllerKt;
import com.google.firebase.messaging.Constants;
import com.squareup.otto.Bus;
import java.util.Collection;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.StateFlow;
import sdk.pendo.io.Pendo;

/* JADX INFO: compiled from: JumpstartActivity.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000î\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\r\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010Y\u001a\u00020Z2\u0006\u0010[\u001a\u00020\\2\b\u0010]\u001a\u0004\u0018\u00010^H\u0016J\u0014\u0010_\u001a\u0004\u0018\u00010^2\b\u0010`\u001a\u0004\u0018\u00010^H\u0016J\u0012\u0010a\u001a\u00020Z2\b\u0010b\u001a\u0004\u0018\u00010cH\u0014J.\u0010d\u001a\u00020Z2\n\u0010e\u001a\u00060fj\u0002`g2\u0006\u0010h\u001a\u00020i2\b\b\u0002\u0010j\u001a\u00020k2\u0006\u0010l\u001a\u00020mH\u0002J\u0014\u0010n\u001a\u00020Z2\n\u0010e\u001a\u00060fj\u0002`gH\u0002J\u001a\u0010o\u001a\u00020Z2\n\u0010e\u001a\u00060fj\u0002`gH\u0082@¢\u0006\u0002\u0010pJ&\u0010q\u001a\u00020Z2\n\u0010r\u001a\u00060fj\u0002`g2\u0006\u0010s\u001a\u00020k2\b\b\u0002\u0010t\u001a\u00020kH\u0002J\u0010\u0010u\u001a\u00020Z2\u0006\u0010l\u001a\u00020vH\u0002J8\u0010w\u001a\u00020Z2\b\b\u0002\u0010x\u001a\u00020k2\b\b\u0002\u0010y\u001a\u00020k2\n\b\u0002\u0010z\u001a\u0004\u0018\u00010{2\b\b\u0002\u0010j\u001a\u00020kH\u0082@¢\u0006\u0002\u0010|J\b\u0010}\u001a\u00020ZH\u0002J\b\u0010~\u001a\u00020ZH\u0002J\b\u0010\u007f\u001a\u00020ZH\u0016J'\u0010\u0080\u0001\u001a\u00020Z2\b\u0010\u0081\u0001\u001a\u00030\u0082\u00012\b\u0010\u0083\u0001\u001a\u00030\u0084\u00012\b\u0010\u0085\u0001\u001a\u00030\u0086\u0001H\u0016J\u0014\u0010\u0087\u0001\u001a\u00030\u0088\u00012\b\u0010\u0081\u0001\u001a\u00030\u0082\u0001H\u0016J&\u0010\u0089\u0001\u001a\u00020Z2\u0007\u0010\u008a\u0001\u001a\u00020\u00072\b\u0010\u008b\u0001\u001a\u00030\u0082\u00012\b\u0010\u0085\u0001\u001a\u00030\u0086\u0001H\u0016J&\u0010\u008c\u0001\u001a\u00020Z2\u0007\u0010\u008a\u0001\u001a\u00020\u00072\b\u0010\u008d\u0001\u001a\u00030\u0084\u00012\b\u0010\u0085\u0001\u001a\u00030\u0086\u0001H\u0016J&\u0010\u008e\u0001\u001a\u00020Z2\u0007\u0010\u008a\u0001\u001a\u00020\u00072\b\u0010\u008b\u0001\u001a\u00030\u0082\u00012\b\u0010\u0085\u0001\u001a\u00030\u0086\u0001H\u0016J&\u0010\u008f\u0001\u001a\u00020Z2\u0007\u0010\u008a\u0001\u001a\u00020\u00072\b\u0010\u008d\u0001\u001a\u00030\u0084\u00012\b\u0010\u0085\u0001\u001a\u00030\u0086\u0001H\u0016J\t\u0010\u0090\u0001\u001a\u00020ZH\u0014J\u0012\u0010\u0091\u0001\u001a\u00020Z2\u0007\u0010\u0092\u0001\u001a\u00020cH\u0014J\u0011\u0010\u0093\u0001\u001a\u00020Z2\u0006\u0010b\u001a\u00020cH\u0014R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082D¢\u0006\u0002\n\u0000R\u001a\u0010\t\u001a\u00020\nX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001e\u0010\u000f\u001a\u00020\u00108\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001e\u0010\u0015\u001a\u00020\u00168\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001e\u0010\u001b\u001a\u00020\u001c8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u001e\u0010!\u001a\u00020\"8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\u001e\u0010'\u001a\u00020(8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R\u001e\u0010-\u001a\u00020.8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b/\u00100\"\u0004\b1\u00102R\u001e\u00103\u001a\u0002048\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b5\u00106\"\u0004\b7\u00108R\u001e\u00109\u001a\u00020:8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>R\u001e\u0010?\u001a\u00020@8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\bA\u0010B\"\u0004\bC\u0010DR\u001e\u0010E\u001a\u00020F8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\bG\u0010H\"\u0004\bI\u0010JR\u001a\u0010K\u001a\u00020LX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\bM\u0010N\"\u0004\bO\u0010PR\u000e\u0010Q\u001a\u00020\u0007X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010R\u001a\u00020\u0007X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010S\u001a\u00020TX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010U\u001a\u00020VX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010W\u001a\u00020TX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010X\u001a\u00020VX\u0082.¢\u0006\u0002\n\u0000¨\u0006\u0094\u0001²\u0006\u000b\u0010\u0095\u0001\u001a\u00020kX\u008a\u008e\u0002"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/jumpstart/JumpstartActivity;", "Lcom/cccis/cccone/views/workFile/common/WorkfileActivityBase;", "Lcom/cccis/cccone/views/workFile/areas/jumpstart/disambiguation/graphics/views/GraphicsGroupSelectListener;", "Lcom/cccis/cccone/views/workFile/areas/jumpstart/disambiguation/graphics/views/GraphicsGroupingUpdateListener;", "<init>", "()V", "jumpstartErrorTitle", "", "jumpstartErrorMessage", "viewModel", "Lcom/cccis/cccone/views/workFile/areas/jumpstart/JumpStartViewModel;", "getViewModel", "()Lcom/cccis/cccone/views/workFile/areas/jumpstart/JumpStartViewModel;", "setViewModel", "(Lcom/cccis/cccone/views/workFile/areas/jumpstart/JumpStartViewModel;)V", "appViewModel", "Lcom/cccis/cccone/app/AppViewModel;", "getAppViewModel", "()Lcom/cccis/cccone/app/AppViewModel;", "setAppViewModel", "(Lcom/cccis/cccone/app/AppViewModel;)V", "eventBus", "Lcom/squareup/otto/Bus;", "getEventBus", "()Lcom/squareup/otto/Bus;", "setEventBus", "(Lcom/squareup/otto/Bus;)V", "userSettingsService", "Lcom/cccis/framework/core/android/configuration/UserSettingsService;", "getUserSettingsService", "()Lcom/cccis/framework/core/android/configuration/UserSettingsService;", "setUserSettingsService", "(Lcom/cccis/framework/core/android/configuration/UserSettingsService;)V", "oktaService", "Lcom/cccis/cccone/services/sso/IOktaService;", "getOktaService", "()Lcom/cccis/cccone/services/sso/IOktaService;", "setOktaService", "(Lcom/cccis/cccone/services/sso/IOktaService;)V", "networkConnectivityService", "Lcom/cccis/framework/core/android/net/NetworkConnectivityService;", "getNetworkConnectivityService", "()Lcom/cccis/framework/core/android/net/NetworkConnectivityService;", "setNetworkConnectivityService", "(Lcom/cccis/framework/core/android/net/NetworkConnectivityService;)V", "assetManager", "Landroid/content/res/AssetManager;", "getAssetManager", "()Landroid/content/res/AssetManager;", "setAssetManager", "(Landroid/content/res/AssetManager;)V", "claimOfficeImpactPoints", "Lcom/cccis/cccone/views/workFile/areas/vehicle/claimOffice/ClaimOfficeImpactPointRepository;", "getClaimOfficeImpactPoints", "()Lcom/cccis/cccone/views/workFile/areas/vehicle/claimOffice/ClaimOfficeImpactPointRepository;", "setClaimOfficeImpactPoints", "(Lcom/cccis/cccone/views/workFile/areas/vehicle/claimOffice/ClaimOfficeImpactPointRepository;)V", "svgCache", "Lcom/cccis/cccone/views/workFile/areas/jumpstart/disambiguation/graphics/svg/SVGCache;", "getSvgCache", "()Lcom/cccis/cccone/views/workFile/areas/jumpstart/disambiguation/graphics/svg/SVGCache;", "setSvgCache", "(Lcom/cccis/cccone/views/workFile/areas/jumpstart/disambiguation/graphics/svg/SVGCache;)V", "svgRestApi", "Lcom/cccis/cccone/views/workFile/areas/jumpstart/disambiguation/graphics/SVGRestApi;", "getSvgRestApi", "()Lcom/cccis/cccone/views/workFile/areas/jumpstart/disambiguation/graphics/SVGRestApi;", "setSvgRestApi", "(Lcom/cccis/cccone/views/workFile/areas/jumpstart/disambiguation/graphics/SVGRestApi;)V", "workfileLockPromptProvider", "Lcom/cccis/cccone/views/workFile/common/WorkfileLockPromptProvider;", "getWorkfileLockPromptProvider", "()Lcom/cccis/cccone/views/workFile/common/WorkfileLockPromptProvider;", "setWorkfileLockPromptProvider", "(Lcom/cccis/cccone/views/workFile/common/WorkfileLockPromptProvider;)V", "workfileBusinessLogic", "Lcom/cccis/cccone/businessLogic/WorkfileBusinessLogic;", "getWorkfileBusinessLogic", "()Lcom/cccis/cccone/businessLogic/WorkfileBusinessLogic;", "setWorkfileBusinessLogic", "(Lcom/cccis/cccone/businessLogic/WorkfileBusinessLogic;)V", "partUkListParcelKey", "disambiguationParcelKey", "groupBottomSheetAdapter", "Lcom/cccis/cccone/views/workFile/areas/jumpstart/disambiguation/graphics/views/GraphicsGroupBottomSheetPickerAdapter;", "groupDialog", "Lcom/cccis/framework/ui/widget/bottomSheet/CCCBottomSheetDialog;", "subgroupBottomSheetAdapter", "subgroupDialog", "inject", "", "instance", "", "component", "Lcom/cccis/framework/core/common/dependencyInjection/IDaggerComponent;", "createComponent", "parentComponent", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onBuildEstimateFailed", "ex", "Ljava/lang/Exception;", "Lkotlin/Exception;", "cancelScope", "Lkotlinx/coroutines/CoroutineScope;", "closeSession", "", "navController", "Landroidx/navigation/NavHostController;", "displayErrorAndDismiss", "onWorkfileLocked", "(Ljava/lang/Exception;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onSaveSessionError", Constants.IPC_BUNDLE_KEY_SEND_ERROR, "estimateReady", "overrideLock", "onPartsViewBackPressed", "Landroidx/navigation/NavController;", "dismissJumpstart", "isEstimateReady", "isUnsupported", "validationError", "Lcom/cccis/cccone/services/jumpstart/JumpStartValidationError;", "(ZZLcom/cccis/cccone/services/jumpstart/JumpStartValidationError;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "showGroupBottomSheet", "showSubgroupBottomSheet", "initGroupingBottomSheetAdapters", "updateGroupingSubgroupFromSwipe", "group", "Lcom/cccis/cccone/views/workFile/areas/jumpstart/disambiguation/graphics/viewmodels/JumpstartGroupingModel;", "sub", "Lcom/cccis/cccone/views/workFile/areas/jumpstart/disambiguation/graphics/viewmodels/JumpstartSubgroupModel;", "vm", "Lcom/cccis/cccone/views/workFile/areas/jumpstart/disambiguation/graphics/viewmodels/IGraphicsGroupSelectViewModel;", "updateSubgroupFromClickedGroup", "", "onGroupItemClicked", "newName", "newGroup", "onSubgroupItemClicked", "newSubGroup", "onGroupItemUpdated", "onSubgroupItemUpdated", "onDestroy", "onSaveInstanceState", "outState", "onRestoreInstanceState", "androidApp", "shouldShowCloud"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class JumpstartActivity extends WorkfileActivityBase implements GraphicsGroupSelectListener, GraphicsGroupingUpdateListener {
    public static final int $stable = 8;

    @Inject
    public AppViewModel appViewModel;

    @Inject
    public AssetManager assetManager;

    @Inject
    public ClaimOfficeImpactPointRepository claimOfficeImpactPoints;

    @Inject
    public Bus eventBus;
    private GraphicsGroupBottomSheetPickerAdapter groupBottomSheetAdapter;
    private CCCBottomSheetDialog groupDialog;

    @Inject
    public NetworkConnectivityService networkConnectivityService;

    @Inject
    public IOktaService oktaService;
    private GraphicsGroupBottomSheetPickerAdapter subgroupBottomSheetAdapter;
    private CCCBottomSheetDialog subgroupDialog;

    @Inject
    public SVGCache svgCache;

    @Inject
    public SVGRestApi svgRestApi;

    @Inject
    public UserSettingsService userSettingsService;
    public JumpStartViewModel viewModel;
    public WorkfileBusinessLogic workfileBusinessLogic;

    @Inject
    public WorkfileLockPromptProvider workfileLockPromptProvider;
    private final String jumpstartErrorTitle = "An error occurred";
    private final String jumpstartErrorMessage = "Please try again";
    private final String partUkListParcelKey = "WORKFILE_JUMPSTART.partUkList";
    private final String disambiguationParcelKey = "WORKFILE_JUMPSTART.disambiguation";

    /* JADX INFO: renamed from: com.cccis.cccone.views.workFile.areas.jumpstart.JumpstartActivity$onWorkfileLocked$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: JumpstartActivity.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.workFile.areas.jumpstart.JumpstartActivity", f = "JumpstartActivity.kt", i = {0, 1, 1, 2, 2, 3, 3}, l = {529, 533, 535, 536}, m = "onWorkfileLocked", n = {"ex", "ex", "result", "ex", "result", "ex", "result"}, nl = {531, 539, 536, 539}, s = {"L$0", "L$0", "L$1", "L$0", "L$1", "L$0", "L$1"}, v = 2)
    static final class C11601 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C11601(Continuation<? super C11601> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return JumpstartActivity.this.onWorkfileLocked(null, this);
        }
    }

    public final JumpStartViewModel getViewModel() {
        JumpStartViewModel jumpStartViewModel = this.viewModel;
        if (jumpStartViewModel != null) {
            return jumpStartViewModel;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        return null;
    }

    public final void setViewModel(JumpStartViewModel jumpStartViewModel) {
        Intrinsics.checkNotNullParameter(jumpStartViewModel, "<set-?>");
        this.viewModel = jumpStartViewModel;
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

    public final UserSettingsService getUserSettingsService() {
        UserSettingsService userSettingsService = this.userSettingsService;
        if (userSettingsService != null) {
            return userSettingsService;
        }
        Intrinsics.throwUninitializedPropertyAccessException("userSettingsService");
        return null;
    }

    public final void setUserSettingsService(UserSettingsService userSettingsService) {
        Intrinsics.checkNotNullParameter(userSettingsService, "<set-?>");
        this.userSettingsService = userSettingsService;
    }

    public final IOktaService getOktaService() {
        IOktaService iOktaService = this.oktaService;
        if (iOktaService != null) {
            return iOktaService;
        }
        Intrinsics.throwUninitializedPropertyAccessException("oktaService");
        return null;
    }

    public final void setOktaService(IOktaService iOktaService) {
        Intrinsics.checkNotNullParameter(iOktaService, "<set-?>");
        this.oktaService = iOktaService;
    }

    public final NetworkConnectivityService getNetworkConnectivityService() {
        NetworkConnectivityService networkConnectivityService = this.networkConnectivityService;
        if (networkConnectivityService != null) {
            return networkConnectivityService;
        }
        Intrinsics.throwUninitializedPropertyAccessException("networkConnectivityService");
        return null;
    }

    public final void setNetworkConnectivityService(NetworkConnectivityService networkConnectivityService) {
        Intrinsics.checkNotNullParameter(networkConnectivityService, "<set-?>");
        this.networkConnectivityService = networkConnectivityService;
    }

    public final AssetManager getAssetManager() {
        AssetManager assetManager = this.assetManager;
        if (assetManager != null) {
            return assetManager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("assetManager");
        return null;
    }

    public final void setAssetManager(AssetManager assetManager) {
        Intrinsics.checkNotNullParameter(assetManager, "<set-?>");
        this.assetManager = assetManager;
    }

    public final ClaimOfficeImpactPointRepository getClaimOfficeImpactPoints() {
        ClaimOfficeImpactPointRepository claimOfficeImpactPointRepository = this.claimOfficeImpactPoints;
        if (claimOfficeImpactPointRepository != null) {
            return claimOfficeImpactPointRepository;
        }
        Intrinsics.throwUninitializedPropertyAccessException("claimOfficeImpactPoints");
        return null;
    }

    public final void setClaimOfficeImpactPoints(ClaimOfficeImpactPointRepository claimOfficeImpactPointRepository) {
        Intrinsics.checkNotNullParameter(claimOfficeImpactPointRepository, "<set-?>");
        this.claimOfficeImpactPoints = claimOfficeImpactPointRepository;
    }

    public final SVGCache getSvgCache() {
        SVGCache sVGCache = this.svgCache;
        if (sVGCache != null) {
            return sVGCache;
        }
        Intrinsics.throwUninitializedPropertyAccessException("svgCache");
        return null;
    }

    public final void setSvgCache(SVGCache sVGCache) {
        Intrinsics.checkNotNullParameter(sVGCache, "<set-?>");
        this.svgCache = sVGCache;
    }

    public final SVGRestApi getSvgRestApi() {
        SVGRestApi sVGRestApi = this.svgRestApi;
        if (sVGRestApi != null) {
            return sVGRestApi;
        }
        Intrinsics.throwUninitializedPropertyAccessException("svgRestApi");
        return null;
    }

    public final void setSvgRestApi(SVGRestApi sVGRestApi) {
        Intrinsics.checkNotNullParameter(sVGRestApi, "<set-?>");
        this.svgRestApi = sVGRestApi;
    }

    public final WorkfileLockPromptProvider getWorkfileLockPromptProvider() {
        WorkfileLockPromptProvider workfileLockPromptProvider = this.workfileLockPromptProvider;
        if (workfileLockPromptProvider != null) {
            return workfileLockPromptProvider;
        }
        Intrinsics.throwUninitializedPropertyAccessException("workfileLockPromptProvider");
        return null;
    }

    public final void setWorkfileLockPromptProvider(WorkfileLockPromptProvider workfileLockPromptProvider) {
        Intrinsics.checkNotNullParameter(workfileLockPromptProvider, "<set-?>");
        this.workfileLockPromptProvider = workfileLockPromptProvider;
    }

    public final WorkfileBusinessLogic getWorkfileBusinessLogic() {
        WorkfileBusinessLogic workfileBusinessLogic = this.workfileBusinessLogic;
        if (workfileBusinessLogic != null) {
            return workfileBusinessLogic;
        }
        Intrinsics.throwUninitializedPropertyAccessException("workfileBusinessLogic");
        return null;
    }

    public final void setWorkfileBusinessLogic(WorkfileBusinessLogic workfileBusinessLogic) {
        Intrinsics.checkNotNullParameter(workfileBusinessLogic, "<set-?>");
        this.workfileBusinessLogic = workfileBusinessLogic;
    }

    @Override // com.cccis.framework.ui.android.BaseActivity, com.cccis.framework.core.common.dependencyInjection.IInjector
    public void inject(Object instance, IDaggerComponent component) {
        Intrinsics.checkNotNullParameter(instance, "instance");
        super.inject(instance, component);
        if (component instanceof JumpStartComponent) {
            JumpStartComponent.INSTANCE.inject(instance, (JumpStartComponent) component);
        }
    }

    @Override // com.cccis.framework.ui.android.BaseActivity, com.cccis.framework.core.common.dependencyInjection.IInjector
    public IDaggerComponent createComponent(IDaggerComponent parentComponent) {
        if ((parentComponent instanceof AuthenticatedActivityComponent) && getWorkfile() != null) {
            WorkFile workfile = getWorkfile();
            Intrinsics.checkNotNull(workfile);
            JumpStartComponent jumpStartComponentCreate = ((AuthenticatedActivityComponent) parentComponent).getJumpStartComponentFactory().create(this, workfile);
            WorkfileController workfileController = jumpStartComponentCreate.getWorkfileController();
            WorkFile workfile2 = getWorkfile();
            Intrinsics.checkNotNull(workfile2);
            setViewModel(new JumpStartViewModel(workfileController, workfile2, jumpStartComponentCreate.getWorkfileBusinessLogic(), jumpStartComponentCreate.getJumpStartService(), getOktaService(), this, getAppViewModel(), getAnalyticsService(), getUserSettingsService(), getAssetManager(), getClaimOfficeImpactPoints(), getSvgCache(), getSvgRestApi()));
            return jumpStartComponentCreate;
        }
        return super.createComponent(parentComponent);
    }

    @Override // com.cccis.cccone.app.BaseRFActivity, com.cccis.framework.ui.android.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (savedInstanceState != null) {
            finish();
            return;
        }
        AcquireWorkfileViewModelEvent acquireWorkfileViewModelEvent = new AcquireWorkfileViewModelEvent();
        getEventBus().post(acquireWorkfileViewModelEvent);
        WorkfileViewModel currentState = acquireWorkfileViewModelEvent.getCurrentState();
        if (currentState != null) {
            WorkfileController workfileController = getViewModel().getWorkfileController();
            workfileController.getViewModel().getVehicleViewModel().copyDirtyState(currentState.getVehicleViewModel());
            workfileController.getViewModel().getVehicleViewModel().setStandardVehicle(currentState.getVehicleViewModel().getStandardVehicle());
        }
        getWindow().getDecorView().setBackgroundColor(ContextCompat.getColor(this, R.color.white));
        ComponentActivityKt.setContent$default(this, null, ComposableLambdaKt.composableLambdaInstance(1369069268, true, new Function2() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.JumpstartActivity$$ExternalSyntheticLambda21
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return JumpstartActivity.onCreate$lambda$1(this.f$0, (Composer) obj, ((Integer) obj2).intValue());
            }
        }), 1, null);
    }

    static final Unit onCreate$lambda$1(final JumpstartActivity jumpstartActivity, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C196@10762L16940,196@10750L16952:JumpstartActivity.kt#42i2qw");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1369069268, i, -1, "com.cccis.cccone.views.workFile.areas.jumpstart.JumpstartActivity.onCreate.<anonymous> (JumpstartActivity.kt:196)");
            }
            ThemeKt.CCCOneTheme(false, ComposableLambdaKt.rememberComposableLambda(1776667002, true, new Function2() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.JumpstartActivity$$ExternalSyntheticLambda20
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return JumpstartActivity.onCreate$lambda$1$0(this.f$0, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composer, 54), composer, 48, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$1$0(final JumpstartActivity jumpstartActivity, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C197@10805L28,199@10942L23,200@11005L34,204@11154L220,204@11126L248,212@11412L16276,212@11392L16296:JumpstartActivity.kt#42i2qw");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1776667002, i, -1, "com.cccis.cccone.views.workFile.areas.jumpstart.JumpstartActivity.onCreate.<anonymous>.<anonymous> (JumpstartActivity.kt:197)");
            }
            SystemUiController.m11583setStatusBarColorek8zF_U$default(SystemUiControllerKt.rememberSystemUiController(composer, 0), Color.INSTANCE.m6624getWhite0d7_KjU(), true, null, 4, null);
            final NavHostController navHostControllerRememberNavController = NavHostControllerKt.rememberNavController(new Navigator[0], composer, 0);
            ComposerKt.sourceInformationMarkerStart(composer, -2019987076, "CC(remember):JumpstartActivity.kt#9igjgp");
            Object objRememberedValue = composer.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composer.updateRememberedValue(objRememberedValue);
            }
            final MutableState mutableState = (MutableState) objRememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composer);
            Pendo.setComposeNavigationController(navHostControllerRememberNavController);
            ComposerKt.sourceInformationMarkerStart(composer, -2019982122, "CC(remember):JumpstartActivity.kt#9igjgp");
            boolean zChangedInstance = composer.changedInstance(navHostControllerRememberNavController);
            Object objRememberedValue2 = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function1() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.JumpstartActivity$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return JumpstartActivity.onCreate$lambda$1$0$3$0(navHostControllerRememberNavController, (LifecycleResumePauseEffectScope) obj);
                    }
                };
                composer.updateRememberedValue(objRememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            LifecycleEffectKt.LifecycleResumeEffect((Object) null, (LifecycleOwner) null, (Function1<? super LifecycleResumePauseEffectScope, ? extends LifecyclePauseOrDisposeEffectResult>) objRememberedValue2, composer, 6, 2);
            WindowInsetsKt.ProvideWindowInsets(false, false, ComposableLambdaKt.rememberComposableLambda(559368404, true, new Function2() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.JumpstartActivity$$ExternalSyntheticLambda11
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return JumpstartActivity.onCreate$lambda$1$0$4(navHostControllerRememberNavController, jumpstartActivity, mutableState, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composer, 54), composer, 384, 3);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    private static final boolean onCreate$lambda$1$0$1(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$1$0$2(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LifecyclePauseOrDisposeEffectResult onCreate$lambda$1$0$3$0(NavHostController navHostController, final LifecycleResumePauseEffectScope LifecycleResumeEffect) {
        Intrinsics.checkNotNullParameter(LifecycleResumeEffect, "$this$LifecycleResumeEffect");
        Pendo.setComposeNavigationController(navHostController);
        return new LifecyclePauseOrDisposeEffectResult() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.JumpstartActivity$onCreate$lambda$1$0$3$0$$inlined$onPauseOrDispose$1
            @Override // androidx.lifecycle.compose.LifecyclePauseOrDisposeEffectResult
            public void runPauseOrOnDisposeEffect() {
                LifecycleResumePauseEffectScope lifecycleResumePauseEffectScope = LifecycleResumeEffect;
                Pendo.setComposeNavigationController(null);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$1$0$4(final NavHostController navHostController, final JumpstartActivity jumpstartActivity, final MutableState mutableState, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C213@11489L16181,213@11434L16236:JumpstartActivity.kt#42i2qw");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(559368404, i, -1, "com.cccis.cccone.views.workFile.areas.jumpstart.JumpstartActivity.onCreate.<anonymous>.<anonymous>.<anonymous> (JumpstartActivity.kt:213)");
            }
            ComposerKt.sourceInformationMarkerStart(composer, 682142889, "CC(remember):JumpstartActivity.kt#9igjgp");
            boolean zChangedInstance = composer.changedInstance(jumpstartActivity) | composer.changedInstance(navHostController);
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.JumpstartActivity$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return JumpstartActivity.onCreate$lambda$1$0$4$0$0(this.f$0, navHostController, mutableState, (NavGraphBuilder) obj);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            NavHostKt.NavHost(navHostController, NavPathKt.InitLoading, null, null, null, null, null, null, null, null, (Function1) objRememberedValue, composer, 48, 0, PointerIconCompat.TYPE_GRAB);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$1$0$4$0$0(final JumpstartActivity jumpstartActivity, final NavHostController navHostController, final MutableState mutableState, NavGraphBuilder NavHost) {
        Intrinsics.checkNotNullParameter(NavHost, "$this$NavHost");
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        final Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        final Ref.ObjectRef objectRef3 = new Ref.ObjectRef();
        NavGraphBuilderKt.composable$default(NavHost, NavPathKt.InitLoading, (List) null, (List) null, (Function1) null, (Function1) null, (Function1) null, (Function1) null, (Function1) null, ComposableLambdaKt.composableLambdaInstance(1323995217, true, new Function4() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.JumpstartActivity$$ExternalSyntheticLambda9
            @Override // kotlin.jvm.functions.Function4
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                return JumpstartActivity.onCreate$lambda$1$0$4$0$0$0(this.f$0, objectRef, navHostController, (AnimatedContentScope) obj, (NavBackStackEntry) obj2, (Composer) obj3, ((Integer) obj4).intValue());
            }
        }), 254, (Object) null);
        NavGraphBuilderKt.composable$default(NavHost, NavPathKt.SelectParts, (List) null, (List) null, (Function1) null, (Function1) null, (Function1) null, (Function1) null, (Function1) null, ComposableLambdaKt.composableLambdaInstance(-512498950, true, new Function4() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.JumpstartActivity$$ExternalSyntheticLambda10
            @Override // kotlin.jvm.functions.Function4
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                return JumpstartActivity.onCreate$lambda$1$0$4$0$0$1(this.f$0, navHostController, mutableState, objectRef2, (AnimatedContentScope) obj, (NavBackStackEntry) obj2, (Composer) obj3, ((Integer) obj4).intValue());
            }
        }), 254, (Object) null);
        NavGraphBuilderKt.composable$default(NavHost, NavPathKt.SelectQuestions, (List) null, (List) null, (Function1) null, (Function1) null, (Function1) null, (Function1) null, (Function1) null, ComposableLambdaKt.composableLambdaInstance(719632345, true, new Function4() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.JumpstartActivity$$ExternalSyntheticLambda12
            @Override // kotlin.jvm.functions.Function4
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                return JumpstartActivity.onCreate$lambda$1$0$4$0$0$2(this.f$0, navHostController, mutableState, (AnimatedContentScope) obj, (NavBackStackEntry) obj2, (Composer) obj3, ((Integer) obj4).intValue());
            }
        }), 254, (Object) null);
        NavGraphBuilderKt.composable$default(NavHost, NavPathKt.BuildEstimate, (List) null, (List) null, (Function1) null, (Function1) null, (Function1) null, (Function1) null, (Function1) null, ComposableLambdaKt.composableLambdaInstance(1951763640, true, new Function4() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.JumpstartActivity$$ExternalSyntheticLambda13
            @Override // kotlin.jvm.functions.Function4
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                return JumpstartActivity.onCreate$lambda$1$0$4$0$0$3(this.f$0, objectRef3, navHostController, (AnimatedContentScope) obj, (NavBackStackEntry) obj2, (Composer) obj3, ((Integer) obj4).intValue());
            }
        }), 254, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$1$0$4$0$0$0(final JumpstartActivity jumpstartActivity, final Ref.ObjectRef objectRef, NavHostController navHostController, AnimatedContentScope composable, NavBackStackEntry it, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(composable, "$this$composable");
        Intrinsics.checkNotNullParameter(it, "it");
        ComposerKt.sourceInformation(composer, "CN(it)219@11789L24,220@11877L16,222@11923L316,230@12269L4459:JumpstartActivity.kt#42i2qw");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1323995217, i, -1, "com.cccis.cccone.views.workFile.areas.jumpstart.JumpstartActivity.onCreate.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (JumpstartActivity.kt:219)");
        }
        ComposerKt.sourceInformationMarkerStart(composer, 773894976, "CC(rememberCoroutineScope)N(getContext)616@28039L68:Effects.kt#9igjgp");
        ComposerKt.sourceInformationMarkerStart(composer, 683736516, "CC(remember):Effects.kt#9igjgp");
        Object objRememberedValue = composer.rememberedValue();
        if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
            objRememberedValue = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composer);
            composer.updateRememberedValue(objRememberedValue);
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        ComposerKt.sourceInformationMarkerEnd(composer);
        JumpstartLoadingViewKt.JumpstartLoadingView((String) SnapshotStateKt.collectAsState(jumpstartActivity.getViewModel().getLoadingTitle(), null, composer, 0, 1).getValue(), null, new Function0() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.JumpstartActivity$$ExternalSyntheticLambda22
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return JumpstartActivity.onCreate$lambda$1$0$4$0$0$0$0(this.f$0, objectRef);
            }
        }, composer, 0, 2);
        EffectsKt.LaunchedEffect(NavPathKt.InitLoading, new JumpstartActivity$onCreate$2$1$2$1$1$1$2(objectRef, jumpstartActivity, navHostController, (CoroutineScope) objRememberedValue, null), composer, 6);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$1$0$4$0$0$0$0(JumpstartActivity jumpstartActivity, Ref.ObjectRef objectRef) {
        jumpstartActivity.getViewModel().trackCloseLoadingPartsEvent();
        CoroutineScope coroutineScope = (CoroutineScope) objectRef.element;
        if (coroutineScope != null) {
            CoroutineScopeKt.cancel$default(coroutineScope, null, 1, null);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$1$0$4$0$0$1(final JumpstartActivity jumpstartActivity, final NavHostController navHostController, final MutableState mutableState, final Ref.ObjectRef objectRef, AnimatedContentScope composable, NavBackStackEntry it, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(composable, "$this$composable");
        Intrinsics.checkNotNullParameter(it, "it");
        ComposerKt.sourceInformation(composer, "CN(it)301@16852L24,306@17087L185,303@16906L3512:JumpstartActivity.kt#42i2qw");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-512498950, i, -1, "com.cccis.cccone.views.workFile.areas.jumpstart.JumpstartActivity.onCreate.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (JumpstartActivity.kt:301)");
        }
        ComposerKt.sourceInformationMarkerStart(composer, 773894976, "CC(rememberCoroutineScope)N(getContext)616@28039L68:Effects.kt#9igjgp");
        ComposerKt.sourceInformationMarkerStart(composer, 683736516, "CC(remember):Effects.kt#9igjgp");
        Object objRememberedValue = composer.rememberedValue();
        if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
            objRememberedValue = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composer);
            composer.updateRememberedValue(objRememberedValue);
        }
        final CoroutineScope coroutineScope = (CoroutineScope) objRememberedValue;
        ComposerKt.sourceInformationMarkerEnd(composer);
        ComposerKt.sourceInformationMarkerEnd(composer);
        PartUkListViewModel partUkListViewModel = jumpstartActivity.getViewModel().getPartUkListViewModel();
        Intrinsics.checkNotNull(partUkListViewModel);
        boolean zOnCreate$lambda$1$0$1 = onCreate$lambda$1$0$1(mutableState);
        ComposerKt.sourceInformationMarkerStart(composer, 1409757331, "CC(remember):JumpstartActivity.kt#9igjgp");
        boolean zChangedInstance = composer.changedInstance(jumpstartActivity) | composer.changedInstance(navHostController);
        Object objRememberedValue2 = composer.rememberedValue();
        if (zChangedInstance || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
            objRememberedValue2 = new Function0() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.JumpstartActivity$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return JumpstartActivity.onCreate$lambda$1$0$4$0$0$1$0$0(this.f$0, navHostController);
                }
            };
            composer.updateRememberedValue(objRememberedValue2);
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        PartUkExpandableListViewKt.PartUkExpandableListView(partUkListViewModel, zOnCreate$lambda$1$0$1, (Function0) objRememberedValue2, new Function0() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.JumpstartActivity$$ExternalSyntheticLambda7
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return JumpstartActivity.onCreate$lambda$1$0$4$0$0$1$1(this.f$0, objectRef);
            }
        }, new Function0() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.JumpstartActivity$$ExternalSyntheticLambda8
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return JumpstartActivity.onCreate$lambda$1$0$4$0$0$1$2(this.f$0, mutableState, objectRef, navHostController, coroutineScope);
            }
        }, composer, 0, 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$1$0$4$0$0$1$0$0(JumpstartActivity jumpstartActivity, NavHostController navHostController) {
        jumpstartActivity.getViewModel().trackCloseViewingPartsEvent();
        jumpstartActivity.onPartsViewBackPressed(navHostController);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$1$0$4$0$0$1$1(JumpstartActivity jumpstartActivity, Ref.ObjectRef objectRef) {
        jumpstartActivity.getViewModel().trackCloseLoadingQuestionsEvent();
        CoroutineScope coroutineScope = (CoroutineScope) objectRef.element;
        if (coroutineScope != null) {
            CoroutineScopeKt.cancel$default(coroutineScope, null, 1, null);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$1$0$4$0$0$1$2(JumpstartActivity jumpstartActivity, MutableState mutableState, Ref.ObjectRef objectRef, NavHostController navHostController, CoroutineScope coroutineScope) {
        PartUkListViewModel partUkListViewModel = jumpstartActivity.getViewModel().getPartUkListViewModel();
        Intrinsics.checkNotNull(partUkListViewModel);
        if (partUkListViewModel.validate()) {
            onCreate$lambda$1$0$2(mutableState, true);
            BuildersKt__Builders_commonKt.launch$default(jumpstartActivity, null, null, new JumpstartActivity$onCreate$2$1$2$1$1$2$3$1(objectRef, jumpstartActivity, navHostController, coroutineScope, mutableState, null), 3, null);
        } else {
            jumpstartActivity.getAppDialog().displayOkAlert("At least one part must be selected.", "Unable to continue", (DialogInterface.OnClickListener) null);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$1$0$4$0$0$2(final JumpstartActivity jumpstartActivity, final NavHostController navHostController, MutableState mutableState, AnimatedContentScope composable, NavBackStackEntry it, Composer composer, int i) {
        State stateCollectAsState;
        Intrinsics.checkNotNullParameter(composable, "$this$composable");
        Intrinsics.checkNotNullParameter(it, "it");
        ComposerKt.sourceInformation(composer, "CN(it)363@20663L130,363@20642L151,370@20953L274,374@21270L595,368@20823L1072:JumpstartActivity.kt#42i2qw");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(719632345, i, -1, "com.cccis.cccone.views.workFile.areas.jumpstart.JumpstartActivity.onCreate.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (JumpstartActivity.kt:361)");
        }
        DisambiguationViewModel disambiguationViewModel = jumpstartActivity.getViewModel().getDisambiguationViewModel();
        StateFlow<Boolean> shouldShowPagerFlow = disambiguationViewModel != null ? disambiguationViewModel.getShouldShowPagerFlow() : null;
        if (shouldShowPagerFlow == null) {
            composer.startReplaceGroup(-1909454024);
            composer.endReplaceGroup();
            stateCollectAsState = null;
        } else {
            composer.startReplaceGroup(76952041);
            ComposerKt.sourceInformation(composer, "361@20596L16");
            stateCollectAsState = SnapshotStateKt.collectAsState(shouldShowPagerFlow, null, composer, 0, 1);
            composer.endReplaceGroup();
        }
        Unit unit = Unit.INSTANCE;
        ComposerKt.sourceInformationMarkerStart(composer, 76954299, "CC(remember):JumpstartActivity.kt#9igjgp");
        JumpstartActivity$onCreate$2$1$2$1$1$3$1$1 jumpstartActivity$onCreate$2$1$2$1$1$3$1$1RememberedValue = composer.rememberedValue();
        if (jumpstartActivity$onCreate$2$1$2$1$1$3$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
            jumpstartActivity$onCreate$2$1$2$1$1$3$1$1RememberedValue = new JumpstartActivity$onCreate$2$1$2$1$1$3$1$1(mutableState, null);
            composer.updateRememberedValue(jumpstartActivity$onCreate$2$1$2$1$1$3$1$1RememberedValue);
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        EffectsKt.LaunchedEffect(unit, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) jumpstartActivity$onCreate$2$1$2$1$1$3$1$1RememberedValue, composer, 6);
        DisambiguationViewModel disambiguationViewModel2 = jumpstartActivity.getViewModel().getDisambiguationViewModel();
        Intrinsics.checkNotNull(disambiguationViewModel2);
        ComposerKt.sourceInformationMarkerStart(composer, 76963723, "CC(remember):JumpstartActivity.kt#9igjgp");
        boolean zChangedInstance = composer.changedInstance(navHostController) | composer.changedInstance(jumpstartActivity);
        Object objRememberedValue = composer.rememberedValue();
        if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
            objRememberedValue = new Function0() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.JumpstartActivity$$ExternalSyntheticLambda23
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return JumpstartActivity.onCreate$lambda$1$0$4$0$0$2$1$0(navHostController, jumpstartActivity);
                }
            };
            composer.updateRememberedValue(objRememberedValue);
        }
        Function0 function0 = (Function0) objRememberedValue;
        ComposerKt.sourceInformationMarkerEnd(composer);
        ComposerKt.sourceInformationMarkerStart(composer, 76974188, "CC(remember):JumpstartActivity.kt#9igjgp");
        boolean zChangedInstance2 = composer.changedInstance(jumpstartActivity) | composer.changedInstance(navHostController);
        Object objRememberedValue2 = composer.rememberedValue();
        if (zChangedInstance2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
            objRememberedValue2 = new Function0() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.JumpstartActivity$$ExternalSyntheticLambda24
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return JumpstartActivity.onCreate$lambda$1$0$4$0$0$2$2$0(this.f$0, navHostController);
                }
            };
            composer.updateRememberedValue(objRememberedValue2);
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        DisambiguationViewKt.DisambiguationView(disambiguationViewModel2, function0, (Function0) objRememberedValue2, composer, 0, 0);
        if (stateCollectAsState != null && ((Boolean) stateCollectAsState.getValue()).booleanValue()) {
            composer.startReplaceGroup(-1908030131);
            ComposerKt.sourceInformation(composer, "392@22249L8,399@22655L8,405@22975L1534,388@21985L2524");
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            TweenSpec tweenSpecTween$default = AnimationSpecKt.tween$default(1000, 0, EasingKt.getLinearEasing(), 2, null);
            ComposerKt.sourceInformationMarkerStart(composer, 77004929, "CC(remember):JumpstartActivity.kt#9igjgp");
            Object objRememberedValue3 = composer.rememberedValue();
            if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = new Function1() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.JumpstartActivity$$ExternalSyntheticLambda25
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Integer.valueOf(JumpstartActivity.onCreate$lambda$1$0$4$0$0$2$3$0(((Integer) obj).intValue()));
                    }
                };
                composer.updateRememberedValue(objRememberedValue3);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            EnterTransition enterTransitionSlideInVertically = EnterExitTransitionKt.slideInVertically(tweenSpecTween$default, (Function1) objRememberedValue3);
            TweenSpec tweenSpecTween$default2 = AnimationSpecKt.tween$default(1000, 0, EasingKt.getLinearEasing(), 2, null);
            ComposerKt.sourceInformationMarkerStart(composer, 77017921, "CC(remember):JumpstartActivity.kt#9igjgp");
            Object objRememberedValue4 = composer.rememberedValue();
            if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue4 = new Function1() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.JumpstartActivity$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Integer.valueOf(JumpstartActivity.onCreate$lambda$1$0$4$0$0$2$4$0(((Integer) obj).intValue()));
                    }
                };
                composer.updateRememberedValue(objRememberedValue4);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            AnimatedVisibilityKt.AnimatedVisibility(true, modifierFillMaxWidth$default, enterTransitionSlideInVertically, EnterExitTransitionKt.slideOutVertically(tweenSpecTween$default2, (Function1) objRememberedValue4), (String) null, (Function3<? super AnimatedVisibilityScope, ? super Composer, ? super Integer, Unit>) ComposableLambdaKt.rememberComposableLambda(-111013754, true, new Function3() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.JumpstartActivity$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return JumpstartActivity.onCreate$lambda$1$0$4$0$0$2$5(this.f$0, (AnimatedVisibilityScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composer, 54), composer, 196662, 16);
            composer.endReplaceGroup();
        } else {
            composer.startReplaceGroup(-1905543063);
            composer.endReplaceGroup();
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$1$0$4$0$0$2$1$0(NavHostController navHostController, JumpstartActivity jumpstartActivity) {
        if (!navHostController.popBackStack()) {
            jumpstartActivity.finish();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$1$0$4$0$0$2$2$0(JumpstartActivity jumpstartActivity, NavHostController navHostController) {
        DisambiguationViewModel disambiguationViewModel = jumpstartActivity.getViewModel().getDisambiguationViewModel();
        Intrinsics.checkNotNull(disambiguationViewModel);
        if (disambiguationViewModel.validate()) {
            NavController_ExtKt.navigateOnce(navHostController, NavPathKt.BuildEstimate);
        } else {
            jumpstartActivity.getAppDialog().displayOkAlert("Please answer all questions first.", "Unable to continue", (DialogInterface.OnClickListener) null);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int onCreate$lambda$1$0$4$0$0$2$3$0(int i) {
        return i / 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int onCreate$lambda$1$0$4$0$0$2$4$0(int i) {
        return i / 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$1$0$4$0$0$2$5(final JumpstartActivity jumpstartActivity, AnimatedVisibilityScope AnimatedVisibility, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
        ComposerKt.sourceInformation(composer, "C:JumpstartActivity.kt#42i2qw");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-111013754, i, -1, "com.cccis.cccone.views.workFile.areas.jumpstart.JumpstartActivity.onCreate.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (JumpstartActivity.kt:406)");
        }
        DisambiguationGraphicsViewModel disambiguationGraphicsViewModel = jumpstartActivity.getViewModel().getDisambiguationGraphicsViewModel();
        if (disambiguationGraphicsViewModel != null) {
            composer.startReplaceGroup(-85798346);
            ComposerKt.sourceInformation(composer, "*409@23266L118,412@23460L121,415@23638L154,418@23835L602,407@23107L1330");
            ComposerKt.sourceInformationMarkerStart(composer, -193815346, "CC(remember):JumpstartActivity.kt#9igjgp");
            boolean zChangedInstance = composer.changedInstance(jumpstartActivity);
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.JumpstartActivity$$ExternalSyntheticLambda14
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return JumpstartActivity.onCreate$lambda$1$0$4$0$0$2$5$0$0$0(this.f$0);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            Function0 function0 = (Function0) objRememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, -193809135, "CC(remember):JumpstartActivity.kt#9igjgp");
            boolean zChangedInstance2 = composer.changedInstance(jumpstartActivity);
            Object objRememberedValue2 = composer.rememberedValue();
            if (zChangedInstance2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function0() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.JumpstartActivity$$ExternalSyntheticLambda15
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return JumpstartActivity.onCreate$lambda$1$0$4$0$0$2$5$0$1$0(this.f$0);
                    }
                };
                composer.updateRememberedValue(objRememberedValue2);
            }
            Function0 function1 = (Function0) objRememberedValue2;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, -193803406, "CC(remember):JumpstartActivity.kt#9igjgp");
            boolean zChangedInstance3 = composer.changedInstance(jumpstartActivity);
            Object objRememberedValue3 = composer.rememberedValue();
            if (zChangedInstance3 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = new Function0() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.JumpstartActivity$$ExternalSyntheticLambda16
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return JumpstartActivity.onCreate$lambda$1$0$4$0$0$2$5$0$2$0(this.f$0);
                    }
                };
                composer.updateRememberedValue(objRememberedValue3);
            }
            Function0 function2 = (Function0) objRememberedValue3;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, -193796654, "CC(remember):JumpstartActivity.kt#9igjgp");
            boolean zChangedInstance4 = composer.changedInstance(jumpstartActivity);
            Object objRememberedValue4 = composer.rememberedValue();
            if (zChangedInstance4 || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue4 = new Function1() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.JumpstartActivity$$ExternalSyntheticLambda17
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return JumpstartActivity.onCreate$lambda$1$0$4$0$0$2$5$0$3$0(this.f$0, (Exception) obj);
                    }
                };
                composer.updateRememberedValue(objRememberedValue4);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            DisambiguationGraphicsViewKt.DisambiguationGraphicsView(disambiguationGraphicsViewModel, function0, function1, function2, (Function1) objRememberedValue4, composer, 0, 0);
            composer.endReplaceGroup();
        } else {
            composer.startReplaceGroup(-85798347);
            composer.endReplaceGroup();
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$1$0$4$0$0$2$5$0$0$0(JumpstartActivity jumpstartActivity) {
        jumpstartActivity.showGroupBottomSheet();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$1$0$4$0$0$2$5$0$1$0(JumpstartActivity jumpstartActivity) {
        jumpstartActivity.showSubgroupBottomSheet();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$1$0$4$0$0$2$5$0$2$0(JumpstartActivity jumpstartActivity) {
        DisambiguationViewModel disambiguationViewModel = jumpstartActivity.getViewModel().getDisambiguationViewModel();
        if (disambiguationViewModel != null) {
            disambiguationViewModel.setShouldShowPager(false);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$1$0$4$0$0$2$5$0$3$0(JumpstartActivity jumpstartActivity, Exception err) {
        Intrinsics.checkNotNullParameter(err, "err");
        Exception exc = err;
        if (ExceptionUtilExtensions.INSTANCE.isDeviceOfflineNetworkError(exc)) {
            jumpstartActivity.getAppDialog().displayError(exc, jumpstartActivity.jumpstartErrorTitle);
        } else {
            Tracer.traceError(exc, "An error occurred while showing JS Graphics", new Object[0]);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$1$0$4$0$0$3(final JumpstartActivity jumpstartActivity, final Ref.ObjectRef objectRef, NavHostController navHostController, AnimatedContentScope composable, NavBackStackEntry it, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(composable, "$this$composable");
        Intrinsics.checkNotNullParameter(it, "it");
        ComposerKt.sourceInformation(composer, "CN(it)435@24665L24,437@24719L498,448@25247L2375:JumpstartActivity.kt#42i2qw");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1951763640, i, -1, "com.cccis.cccone.views.workFile.areas.jumpstart.JumpstartActivity.onCreate.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (JumpstartActivity.kt:435)");
        }
        ComposerKt.sourceInformationMarkerStart(composer, 773894976, "CC(rememberCoroutineScope)N(getContext)616@28039L68:Effects.kt#9igjgp");
        ComposerKt.sourceInformationMarkerStart(composer, 683736516, "CC(remember):Effects.kt#9igjgp");
        Object objRememberedValue = composer.rememberedValue();
        if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
            objRememberedValue = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composer);
            composer.updateRememberedValue(objRememberedValue);
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        ComposerKt.sourceInformationMarkerEnd(composer);
        JumpstartLoadingViewKt.JumpstartLoadingView("Building estimate.", "This may take a minute.", new Function0() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.JumpstartActivity$$ExternalSyntheticLambda19
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return JumpstartActivity.onCreate$lambda$1$0$4$0$0$3$0(this.f$0, objectRef);
            }
        }, composer, 54, 0);
        EffectsKt.LaunchedEffect(NavPathKt.BuildEstimate, new JumpstartActivity$onCreate$2$1$2$1$1$4$2(objectRef, jumpstartActivity, (CoroutineScope) objRememberedValue, navHostController, null), composer, 6);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$1$0$4$0$0$3$0(JumpstartActivity jumpstartActivity, Ref.ObjectRef objectRef) {
        BuildersKt__Builders_commonKt.launch$default(jumpstartActivity, null, null, new JumpstartActivity$onCreate$2$1$2$1$1$4$1$1(jumpstartActivity, objectRef, null), 3, null);
        return Unit.INSTANCE;
    }

    static /* synthetic */ void onBuildEstimateFailed$default(JumpstartActivity jumpstartActivity, Exception exc, CoroutineScope coroutineScope, boolean z, NavHostController navHostController, int i, Object obj) {
        if ((i & 4) != 0) {
            z = false;
        }
        jumpstartActivity.onBuildEstimateFailed(exc, coroutineScope, z, navHostController);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onBuildEstimateFailed(final Exception ex, final CoroutineScope cancelScope, final boolean closeSession, final NavHostController navController) {
        getAppDialog().displayError(ex, this.jumpstartErrorMessage, this.jumpstartErrorTitle, new DialogInterface.OnDismissListener() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.JumpstartActivity$$ExternalSyntheticLambda5
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                BuildersKt__Builders_commonKt.launch$default(cancelScope, null, null, new JumpstartActivity$onBuildEstimateFailed$1$1(ex, navController, this, closeSession, null), 3, null);
            }
        });
    }

    private final void displayErrorAndDismiss(Exception ex) {
        getAppDialog().displayError(ex, this.jumpstartErrorMessage, this.jumpstartErrorTitle, new DialogInterface.OnDismissListener() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.JumpstartActivity$$ExternalSyntheticLambda18
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                BuildersKt__Builders_commonKt.launch$default(CoroutineApplicationScope.INSTANCE.getUiThreadScope(), null, null, new JumpstartActivity$displayErrorAndDismiss$1$1(this.f$0, null), 3, null);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00b3, code lost:
    
        if (dismissJumpstart$default(r10, false, false, null, true, r6, 6, null) == r0) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00f2, code lost:
    
        if (dismissJumpstart$default(r1, true, false, null, false, r6, 14, null) == r0) goto L42;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object onWorkfileLocked(java.lang.Exception r11, kotlin.coroutines.Continuation<? super kotlin.Unit> r12) throws com.cccis.cccone.xrfmobile.core.exceptions.CCCException {
        /*
            Method dump skipped, instruction units count: 254
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cccis.cccone.views.workFile.areas.jumpstart.JumpstartActivity.onWorkfileLocked(java.lang.Exception, kotlin.coroutines.Continuation):java.lang.Object");
    }

    static /* synthetic */ void onSaveSessionError$default(JumpstartActivity jumpstartActivity, Exception exc, boolean z, boolean z2, int i, Object obj) {
        if ((i & 4) != 0) {
            z2 = false;
        }
        jumpstartActivity.onSaveSessionError(exc, z, z2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onSaveSessionError(Exception error, final boolean estimateReady, final boolean overrideLock) {
        Tracer.traceError(error, "Save EaaS Session error", new Object[0]);
        getAppDialog().displayNegativePositivePickerDialog(com.cccis.cccone.R.string.jumpstart_session_save_estimate_failed, (CharSequence) null, com.cccis.cccone.R.string.discardButton, com.cccis.cccone.R.string.retry_all_caps, new DialogInterface.OnClickListener() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.JumpstartActivity$$ExternalSyntheticLambda4
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                JumpstartActivity.onSaveSessionError$lambda$0(this.f$0, estimateReady, overrideLock, dialogInterface, i);
            }
        });
    }

    static final void onSaveSessionError$lambda$0(JumpstartActivity jumpstartActivity, boolean z, boolean z2, DialogInterface dialogInterface, int i) {
        if (i == -2) {
            dialogInterface.dismiss();
            BuildersKt__Builders_commonKt.launch$default(jumpstartActivity, null, null, new JumpstartActivity$onSaveSessionError$1$1(jumpstartActivity, z, null), 3, null);
        } else {
            if (i != -1) {
                return;
            }
            BuildersKt__Builders_commonKt.launch$default(jumpstartActivity, null, null, new JumpstartActivity$onSaveSessionError$1$2(jumpstartActivity, z2, z, null), 3, null);
        }
    }

    private final void onPartsViewBackPressed(NavController navController) {
        navController.popBackStack();
        BuildersKt__Builders_commonKt.launch$default(this, null, null, new AnonymousClass1(null), 3, null);
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.workFile.areas.jumpstart.JumpstartActivity$onPartsViewBackPressed$1, reason: invalid class name */
    /* JADX INFO: compiled from: JumpstartActivity.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.workFile.areas.jumpstart.JumpstartActivity$onPartsViewBackPressed$1", f = "JumpstartActivity.kt", i = {}, l = {579}, m = "invokeSuspend", n = {}, nl = {580}, s = {}, v = 2)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return JumpstartActivity.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (JumpstartActivity.dismissJumpstart$default(JumpstartActivity.this, false, false, null, false, this, 14, null) == coroutine_suspended) {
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

    static /* synthetic */ Object dismissJumpstart$default(JumpstartActivity jumpstartActivity, boolean z, boolean z2, JumpStartValidationError jumpStartValidationError, boolean z3, Continuation continuation, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        if ((i & 2) != 0) {
            z2 = false;
        }
        if ((i & 4) != 0) {
            jumpStartValidationError = null;
        }
        if ((i & 8) != 0) {
            z3 = false;
        }
        return jumpstartActivity.dismissJumpstart(z, z2, jumpStartValidationError, z3, continuation);
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.workFile.areas.jumpstart.JumpstartActivity$dismissJumpstart$2, reason: invalid class name */
    /* JADX INFO: compiled from: JumpstartActivity.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.workFile.areas.jumpstart.JumpstartActivity$dismissJumpstart$2", f = "JumpstartActivity.kt", i = {}, l = {591}, m = "invokeSuspend", n = {}, nl = {594}, s = {}, v = 2)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ boolean $closeSession;
        final /* synthetic */ boolean $isEstimateReady;
        final /* synthetic */ boolean $isUnsupported;
        final /* synthetic */ JumpStartValidationError $validationError;
        int label;
        final /* synthetic */ JumpstartActivity this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(boolean z, JumpstartActivity jumpstartActivity, boolean z2, boolean z3, JumpStartValidationError jumpStartValidationError, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$closeSession = z;
            this.this$0 = jumpstartActivity;
            this.$isEstimateReady = z2;
            this.$isUnsupported = z3;
            this.$validationError = jumpStartValidationError;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$closeSession, this.this$0, this.$isEstimateReady, this.$isUnsupported, this.$validationError, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                if (this.$closeSession) {
                    this.label = 1;
                    if (this.this$0.getViewModel().closeSession(this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            JumpstartActivity jumpstartActivity = this.this$0;
            Intent intentPutExtra = new Intent().putExtra(JumpstartActivityKt.JUMPSTART_IS_ESTIMATE_READY_EXTRA_KEY, this.$isEstimateReady).putExtra(JumpstartActivityKt.JUMPSTART_IS_UNSUPPORTED_EXTRA_KEY, this.$isUnsupported);
            JumpStartValidationError jumpStartValidationError = this.$validationError;
            Intent intentPutExtra2 = intentPutExtra.putExtra(JumpstartActivityKt.JUMPSTART_VALIDATION_ERROR_TITLE_EXTRA_KEY, jumpStartValidationError != null ? jumpStartValidationError.getTitle() : null);
            JumpStartValidationError jumpStartValidationError2 = this.$validationError;
            jumpstartActivity.setResult(-1, intentPutExtra2.putExtra(JumpstartActivityKt.JUMPSTART_VALIDATION_ERROR_MESSAGE_EXTRA_KEY, jumpStartValidationError2 != null ? jumpStartValidationError2.getMessage() : null));
            this.this$0.finishActivity(JumpstartActivityKt.JUMPSTART_REQUEST_CODE);
            this.this$0.finishAfterTransition();
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object dismissJumpstart(boolean z, boolean z2, JumpStartValidationError jumpStartValidationError, boolean z3, Continuation<? super Unit> continuation) {
        Object objWithContext = BuildersKt.withContext(Dispatchers.getMain(), new AnonymousClass2(z3, this, z, z2, jumpStartValidationError, null), continuation);
        return objWithContext == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    private final void showGroupBottomSheet() {
        if (this.groupBottomSheetAdapter != null) {
            BottomSheetPickerView bottomSheetPickerView = new BottomSheetPickerView(getActivity(), com.cccis.cccone.R.string.group);
            GraphicsGroupBottomSheetPickerAdapter graphicsGroupBottomSheetPickerAdapter = this.groupBottomSheetAdapter;
            CCCBottomSheetDialog cCCBottomSheetDialog = null;
            if (graphicsGroupBottomSheetPickerAdapter == null) {
                Intrinsics.throwUninitializedPropertyAccessException("groupBottomSheetAdapter");
                graphicsGroupBottomSheetPickerAdapter = null;
            }
            CCCBottomSheetDialog cCCBottomSheetDialogInitContentView = new CCCBottomSheetDialog(getActivity(), com.cccis.cccone.R.style.BottomSheetDialogTheme).initContentView(bottomSheetPickerView.initBottomSheetPickerAdapter(graphicsGroupBottomSheetPickerAdapter));
            this.groupDialog = cCCBottomSheetDialogInitContentView;
            if (cCCBottomSheetDialogInitContentView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("groupDialog");
            } else {
                cCCBottomSheetDialog = cCCBottomSheetDialogInitContentView;
            }
            cCCBottomSheetDialog.show();
        }
    }

    private final void showSubgroupBottomSheet() {
        if (this.subgroupBottomSheetAdapter != null) {
            BottomSheetPickerView bottomSheetPickerView = new BottomSheetPickerView(getActivity(), com.cccis.cccone.R.string.subgroup);
            GraphicsGroupBottomSheetPickerAdapter graphicsGroupBottomSheetPickerAdapter = this.subgroupBottomSheetAdapter;
            CCCBottomSheetDialog cCCBottomSheetDialog = null;
            if (graphicsGroupBottomSheetPickerAdapter == null) {
                Intrinsics.throwUninitializedPropertyAccessException("subgroupBottomSheetAdapter");
                graphicsGroupBottomSheetPickerAdapter = null;
            }
            CCCBottomSheetDialog cCCBottomSheetDialogInitContentView = new CCCBottomSheetDialog(getActivity(), com.cccis.cccone.R.style.BottomSheetDialogTheme).initContentView(bottomSheetPickerView.initBottomSheetPickerAdapter(graphicsGroupBottomSheetPickerAdapter));
            this.subgroupDialog = cCCBottomSheetDialogInitContentView;
            if (cCCBottomSheetDialogInitContentView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("subgroupDialog");
            } else {
                cCCBottomSheetDialog = cCCBottomSheetDialogInitContentView;
            }
            cCCBottomSheetDialog.show();
        }
    }

    @Override // com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.graphics.views.GraphicsGroupingUpdateListener
    public void initGroupingBottomSheetAdapters() {
        GraphicsGroupSelectViewModel disambiguationSelectionViewModel = getViewModel().getDisambiguationSelectionViewModel();
        if (disambiguationSelectionViewModel != null) {
            JumpstartActivity jumpstartActivity = this;
            GraphicsGroupSelectViewModel graphicsGroupSelectViewModel = disambiguationSelectionViewModel;
            this.groupBottomSheetAdapter = new GraphicsGroupBottomSheetPickerAdapter(CollectionsKt.toMutableList((Collection) disambiguationSelectionViewModel.toGroupBottomSheetPickerItem()), jumpstartActivity, graphicsGroupSelectViewModel, false, 0, 24, null);
            this.subgroupBottomSheetAdapter = new GraphicsGroupBottomSheetPickerAdapter(CollectionsKt.toMutableList((Collection) disambiguationSelectionViewModel.toSubgroupBottomSheetPickerItem()), jumpstartActivity, graphicsGroupSelectViewModel, true, 0, 16, null);
        }
    }

    @Override // com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.graphics.views.GraphicsGroupingUpdateListener
    public void updateGroupingSubgroupFromSwipe(JumpstartGroupingModel group, JumpstartSubgroupModel sub, IGraphicsGroupSelectViewModel vm) {
        Intrinsics.checkNotNullParameter(group, "group");
        Intrinsics.checkNotNullParameter(sub, "sub");
        Intrinsics.checkNotNullParameter(vm, "vm");
        GraphicsGroupBottomSheetPickerAdapter graphicsGroupBottomSheetPickerAdapter = this.groupBottomSheetAdapter;
        GraphicsGroupBottomSheetPickerAdapter graphicsGroupBottomSheetPickerAdapter2 = null;
        if (graphicsGroupBottomSheetPickerAdapter != null) {
            if (graphicsGroupBottomSheetPickerAdapter == null) {
                Intrinsics.throwUninitializedPropertyAccessException("groupBottomSheetAdapter");
                graphicsGroupBottomSheetPickerAdapter = null;
            }
            graphicsGroupBottomSheetPickerAdapter.updateGroupSelection(group);
        }
        onGroupItemUpdated(group.getName(), group, vm);
        GraphicsGroupBottomSheetPickerAdapter graphicsGroupBottomSheetPickerAdapter3 = this.subgroupBottomSheetAdapter;
        if (graphicsGroupBottomSheetPickerAdapter3 != null) {
            if (graphicsGroupBottomSheetPickerAdapter3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("subgroupBottomSheetAdapter");
            } else {
                graphicsGroupBottomSheetPickerAdapter2 = graphicsGroupBottomSheetPickerAdapter3;
            }
            graphicsGroupBottomSheetPickerAdapter2.updateSubgroupSelection(sub);
        }
        onSubgroupItemUpdated(sub.getName(), sub, vm);
    }

    @Override // com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.graphics.views.GraphicsGroupingUpdateListener
    public int updateSubgroupFromClickedGroup(JumpstartGroupingModel group) {
        Intrinsics.checkNotNullParameter(group, "group");
        GraphicsGroupBottomSheetPickerAdapter graphicsGroupBottomSheetPickerAdapter = this.subgroupBottomSheetAdapter;
        if (graphicsGroupBottomSheetPickerAdapter == null) {
            return -1;
        }
        if (graphicsGroupBottomSheetPickerAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("subgroupBottomSheetAdapter");
            graphicsGroupBottomSheetPickerAdapter = null;
        }
        return graphicsGroupBottomSheetPickerAdapter.updateItems(group.toSubgroupBottomSheetPickerItem(), group.getSelectedSubgroup());
    }

    @Override // com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.graphics.views.GraphicsGroupSelectListener
    public void onGroupItemClicked(String newName, JumpstartGroupingModel newGroup, IGraphicsGroupSelectViewModel vm) {
        Intrinsics.checkNotNullParameter(newName, "newName");
        Intrinsics.checkNotNullParameter(newGroup, "newGroup");
        Intrinsics.checkNotNullParameter(vm, "vm");
        CCCBottomSheetDialog cCCBottomSheetDialog = this.groupDialog;
        if (cCCBottomSheetDialog != null) {
            if (cCCBottomSheetDialog == null) {
                Intrinsics.throwUninitializedPropertyAccessException("groupDialog");
                cCCBottomSheetDialog = null;
            }
            cCCBottomSheetDialog.dismiss();
        }
        IGraphicsGroupSelectViewModel.onGroupNameSelected$default(vm, newName, newGroup, false, 4, null);
    }

    @Override // com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.graphics.views.GraphicsGroupSelectListener
    public void onSubgroupItemClicked(String newName, JumpstartSubgroupModel newSubGroup, IGraphicsGroupSelectViewModel vm) {
        Intrinsics.checkNotNullParameter(newName, "newName");
        Intrinsics.checkNotNullParameter(newSubGroup, "newSubGroup");
        Intrinsics.checkNotNullParameter(vm, "vm");
        CCCBottomSheetDialog cCCBottomSheetDialog = this.subgroupDialog;
        if (cCCBottomSheetDialog != null) {
            if (cCCBottomSheetDialog == null) {
                Intrinsics.throwUninitializedPropertyAccessException("subgroupDialog");
                cCCBottomSheetDialog = null;
            }
            cCCBottomSheetDialog.dismiss();
        }
        IGraphicsGroupSelectViewModel.onSubgroupNameSelected$default(vm, newName, newSubGroup, false, 4, null);
    }

    @Override // com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.graphics.views.GraphicsGroupSelectListener
    public void onGroupItemUpdated(String newName, JumpstartGroupingModel newGroup, IGraphicsGroupSelectViewModel vm) {
        Intrinsics.checkNotNullParameter(newName, "newName");
        Intrinsics.checkNotNullParameter(newGroup, "newGroup");
        Intrinsics.checkNotNullParameter(vm, "vm");
        vm.onGroupNameSelected(newName, newGroup, false);
    }

    @Override // com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.graphics.views.GraphicsGroupSelectListener
    public void onSubgroupItemUpdated(String newName, JumpstartSubgroupModel newSubGroup, IGraphicsGroupSelectViewModel vm) {
        Intrinsics.checkNotNullParameter(newName, "newName");
        Intrinsics.checkNotNullParameter(newSubGroup, "newSubGroup");
        Intrinsics.checkNotNullParameter(vm, "vm");
        vm.onSubgroupNameSelected(newName, newSubGroup, false);
    }

    @Override // com.cccis.cccone.views.workFile.common.WorkfileActivityBase, com.cccis.cccone.app.BaseRFActivity, com.cccis.framework.ui.android.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        IDaggerComponent daggerComponent = getDaggerComponent();
        Intrinsics.checkNotNull(daggerComponent, "null cannot be cast to non-null type com.cccis.cccone.views.workFile.areas.jumpstart.JumpStartComponent");
        ((JumpStartComponent) daggerComponent).getWorkfileViewModel().dispose();
        super.onDestroy();
    }

    @Override // com.cccis.cccone.views.workFile.common.WorkfileActivityBase, com.cccis.framework.ui.android.BaseActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
        PartUkListViewModel partUkListViewModel = getViewModel().getPartUkListViewModel();
        if (partUkListViewModel != null) {
            outState.putParcelable(this.partUkListParcelKey, partUkListViewModel.getResponse().toDto());
        }
        DisambiguationViewModel disambiguationViewModel = getViewModel().getDisambiguationViewModel();
        if (disambiguationViewModel != null) {
            outState.putParcelable(this.disambiguationParcelKey, disambiguationViewModel.getResponse().toDto());
        }
        if (BundleTooLargeHelper.INSTANCE.isTooLarge(outState)) {
            outState.clear();
        }
    }

    @Override // android.app.Activity
    protected void onRestoreInstanceState(Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(savedInstanceState, "savedInstanceState");
        super.onRestoreInstanceState(savedInstanceState);
        JumpStartBeginResponseDto jumpStartBeginResponseDto = (JumpStartBeginResponseDto) savedInstanceState.getParcelable(this.partUkListParcelKey);
        if (jumpStartBeginResponseDto != null) {
            getViewModel().restoreUkListViewModel(jumpStartBeginResponseDto.toDomainObject());
        }
        DisambiguationResponseDto disambiguationResponseDto = (DisambiguationResponseDto) savedInstanceState.getParcelable(this.disambiguationParcelKey);
        if (disambiguationResponseDto != null) {
            getViewModel().restoreDisambiguationViewModel(disambiguationResponseDto.toDomainObject());
        }
    }
}
