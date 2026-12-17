package com.cccis.cccone.views.workFile.areas.estimate;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.view.View;
import android.widget.LinearLayout;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.platform.ComposeView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.res.ResourcesCompat;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.recyclerview.widget.AsyncDifferConfig;
import androidx.recyclerview.widget.RecyclerView;
import com.cccis.cccone.R;
import com.cccis.cccone.app.AppViewModel;
import com.cccis.cccone.app.pendo.IAndroidPendoService;
import com.cccis.cccone.app.ui.ViewModelDiffCallback;
import com.cccis.cccone.app.ui.compose.theme.ThemeKt;
import com.cccis.cccone.app.ui.viewControllers.ActivityViewController;
import com.cccis.cccone.app.ui.views.alerts.loading.LoadingViewController;
import com.cccis.cccone.businessLogic.IWorkfileBusinessLogic;
import com.cccis.cccone.constants.EventNames;
import com.cccis.cccone.constants.ScreenNames;
import com.cccis.cccone.databinding.WorkfileEstimateGrandTotalViewBinding;
import com.cccis.cccone.databinding.WorkfileTabEstimateBinding;
import com.cccis.cccone.p002domainobjects.CustomerVisitStageType;
import com.cccis.cccone.p002domainobjects.Estimate;
import com.cccis.cccone.p002domainobjects.EstimateInfo;
import com.cccis.cccone.p002domainobjects.EstimateLineItem;
import com.cccis.cccone.p002domainobjects.EstimateTotals;
import com.cccis.cccone.p002domainobjects.InsuranceCompany;
import com.cccis.cccone.p002domainobjects.PointOfImpact;
import com.cccis.cccone.p002domainobjects.WorkFile;
import com.cccis.cccone.services.authentication.LifecycleAwareReauthRetryManager;
import com.cccis.cccone.services.authentication.ReauthRetryManager;
import com.cccis.cccone.services.clientFeature.ClientFeatureService;
import com.cccis.cccone.services.workfile.EstimateError;
import com.cccis.cccone.services.workfile.EstimateErrorType;
import com.cccis.cccone.services.workfile.EstimateResult;
import com.cccis.cccone.services.workfile.EstimateState;
import com.cccis.cccone.services.workfile.GlobalErrors;
import com.cccis.cccone.services.workfile.WorkfileErrorType;
import com.cccis.cccone.views.vinScan.VinScanUtil;
import com.cccis.cccone.views.workFile.IWorkfileAreaViewController;
import com.cccis.cccone.views.workFile.WorkfileTabItemIdentifier;
import com.cccis.cccone.views.workFile.WorkfileViewController;
import com.cccis.cccone.views.workFile.areas.common.estimate.EstimateViewAdapter;
import com.cccis.cccone.views.workFile.areas.common.estimate.EstimateViewDataTemplateSelector;
import com.cccis.cccone.views.workFile.areas.common.tab.WorkfileTabMaterialSheetViewController;
import com.cccis.cccone.views.workFile.areas.common.widget.swipe.ElasticCoordinatorLayout;
import com.cccis.cccone.views.workFile.areas.common.widget.swipe.SwipeLayoutEx;
import com.cccis.cccone.views.workFile.areas.estimate.lines.EstimateLineViewModel;
import com.cccis.cccone.views.workFile.areas.estimate.notes.EstimateLineNoteViewModel;
import com.cccis.cccone.views.workFile.areas.estimate.notes.EstimateNoteViewControllerFragmentKt;
import com.cccis.cccone.views.workFile.areas.jumpstart.JumpStartValidationMessage;
import com.cccis.cccone.views.workFile.areas.jumpstart.JumpStartValidator;
import com.cccis.cccone.views.workFile.areas.jumpstart.JumpStartValidatorKt;
import com.cccis.cccone.views.workFile.areas.jumpstart.JumpstartActivityKt;
import com.cccis.cccone.views.workFile.areas.jumpstart.loading.JumpStartPOIDialog;
import com.cccis.cccone.views.workFile.areas.jumpstart.loading.JumpstartStartViewKt;
import com.cccis.cccone.views.workFile.areas.jumpstart.loading.POIDialogResult;
import com.cccis.cccone.views.workFile.areas.totalLoss.navigation.PredictionStartSource;
import com.cccis.cccone.views.workFile.areas.vehicle.claimOffice.ClaimOfficeImpactPointRepository;
import com.cccis.cccone.views.workFile.areas.vehicle.viewModels.PointOfImpactOrdinal;
import com.cccis.cccone.views.workFile.areas.vehicle.viewModels.WorkfileVehicleTabViewModel;
import com.cccis.cccone.views.workFile.events.EstimateCreated;
import com.cccis.cccone.views.workFile.models.WorkFileModel;
import com.cccis.cccone.views.workFile.viewModels.WorkfileViewModel;
import com.cccis.framework.core.android.async.CoroutineApplicationScope;
import com.cccis.framework.core.android.async.Dispatcher;
import com.cccis.framework.core.android.imaging.ImageLoader;
import com.cccis.framework.core.android.net.NetworkConnectivityService;
import com.cccis.framework.core.android.objectModel.IDisposable;
import com.cccis.framework.core.common.analytics.IAnalyticsService;
import com.cccis.framework.core.common.analytics.IPerfTrace;
import com.cccis.framework.core.common.api.Tracer;
import com.cccis.framework.core.common.objectmodel.Action;
import com.cccis.framework.ui.android.ApplicationDialog;
import com.cccis.framework.ui.android.BaseActivity;
import com.cccis.framework.ui.android.INavigationController;
import com.google.firebase.messaging.Constants;
import com.squareup.otto.Bus;
import external.sdk.pendo.io.mozilla.javascript.Token;
import java.util.List;
import java.util.Locale;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: EstimateViewController.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0094\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 \u009f\u00012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u00042\u00020\u0005:\u0002\u009f\u0001B7\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u000e\u0010\r\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\b\u0010_\u001a\u00020`H\u0014J\b\u0010a\u001a\u00020`H\u0002J\"\u0010b\u001a\u00020`2\u0006\u0010c\u001a\u00020d2\u0006\u0010e\u001a\u00020d2\b\u0010f\u001a\u0004\u0018\u00010gH\u0016J\b\u0010h\u001a\u00020`H\u0002J\b\u0010i\u001a\u00020`H\u0002J\b\u0010j\u001a\u00020TH\u0002J\u0010\u0010k\u001a\u00020`2\u0006\u0010l\u001a\u00020mH\u0002J\u0010\u0010n\u001a\u00020`2\u0006\u0010o\u001a\u00020pH\u0002J\b\u0010q\u001a\u00020`H\u0016J\b\u0010r\u001a\u00020`H\u0002J\b\u0010s\u001a\u00020`H\u0016J\b\u0010t\u001a\u00020TH\u0002J\b\u0010u\u001a\u00020`H\u0016J\u0010\u0010v\u001a\u00020`2\u0006\u0010t\u001a\u00020TH\u0002J\n\u0010{\u001a\u0004\u0018\u00010|H\u0016J\n\u0010}\u001a\u0004\u0018\u00010~H\u0016J\u000b\u0010\u007f\u001a\u0005\u0018\u00010\u0080\u0001H\u0016J\f\u0010\u0081\u0001\u001a\u0005\u0018\u00010\u0082\u0001H\u0016J\u0013\u0010\u0083\u0001\u001a\f\u0012\u0007\b\u0001\u0012\u00030\u0085\u00010\u0084\u0001H\u0016J\u0013\u0010\u0086\u0001\u001a\u00020`2\b\u0010\u0087\u0001\u001a\u00030\u0088\u0001H\u0016J\u0013\u0010\u0089\u0001\u001a\u00020`2\b\u0010\u0087\u0001\u001a\u00030\u0088\u0001H\u0002J\t\u0010\u008a\u0001\u001a\u00020`H\u0016J\u0014\u0010\u008b\u0001\u001a\u00020`2\t\b\u0002\u0010\u008c\u0001\u001a\u00020TH\u0002J\u0010\u0010\u008d\u0001\u001a\u00020`H\u0082@¢\u0006\u0003\u0010\u008e\u0001J\u0015\u0010\u008f\u0001\u001a\u00020`2\n\u0010\u0090\u0001\u001a\u0005\u0018\u00010\u0091\u0001H\u0002J\u0015\u0010\u0092\u0001\u001a\u00020`2\n\u0010\u0090\u0001\u001a\u0005\u0018\u00010\u0091\u0001H\u0002J\u0013\u0010\u0093\u0001\u001a\u00020`2\b\u0010\u0094\u0001\u001a\u00030\u0095\u0001H\u0002J\t\u0010\u0098\u0001\u001a\u00020`H\u0002J\t\u0010\u0099\u0001\u001a\u00020`H\u0014J\t\u0010\u009a\u0001\u001a\u00020`H\u0014J\t\u0010\u009b\u0001\u001a\u00020`H\u0014J\t\u0010\u009c\u0001\u001a\u00020`H\u0014J\t\u0010\u009d\u0001\u001a\u00020`H\u0003J\u0011\u0010\u009e\u0001\u001a\u00020`2\u0006\u0010\u0006\u001a\u00020\u0002H\u0016R\u0014\u0010\u0006\u001a\u00020\u0002X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u0013\u001a\u00020\u00148\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001e\u0010\u0019\u001a\u00020\u001a8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u001e\u0010\u001f\u001a\u00020 8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u001e\u0010%\u001a\u00020&8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\u001e\u0010+\u001a\u00020,8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R\u001e\u00101\u001a\u0002028\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b3\u00104\"\u0004\b5\u00106R\u001e\u00107\u001a\u0002088\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R\u001e\u0010=\u001a\u00020>8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b?\u0010@\"\u0004\bA\u0010BR$\u0010C\u001a\u00020D8\u0006@\u0006X\u0087.¢\u0006\u0014\n\u0000\u0012\u0004\bE\u0010F\u001a\u0004\bG\u0010H\"\u0004\bI\u0010JR\u001e\u0010K\u001a\u00020L8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\bM\u0010N\"\u0004\bO\u0010PR\u000e\u0010Q\u001a\u00020RX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010S\u001a\u00020TX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010U\u001a\u00020VX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\bW\u0010XR\u001b\u0010Y\u001a\u00020Z8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b]\u0010^\u001a\u0004\b[\u0010\\R\u0016\u0010w\u001a\u0004\u0018\u00010x8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\by\u0010zR\u0012\u0010\u0096\u0001\u001a\u0005\u0018\u00010\u0097\u0001X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006 \u0001"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/estimate/EstimateViewController;", "Lcom/cccis/cccone/views/workFile/areas/common/tab/WorkfileTabMaterialSheetViewController;", "Lcom/cccis/cccone/views/workFile/areas/estimate/EstimateViewModel;", "Lcom/cccis/cccone/databinding/WorkfileTabEstimateBinding;", "Lcom/cccis/cccone/views/workFile/IWorkfileAreaViewController;", "Lcom/cccis/cccone/views/workFile/areas/estimate/IEstimateCommandHandler;", "viewModel", "vehicleViewModel", "Lcom/cccis/cccone/views/workFile/areas/vehicle/viewModels/WorkfileVehicleTabViewModel;", "activity", "Lcom/cccis/framework/ui/android/BaseActivity;", "navigator", "Lcom/cccis/framework/ui/android/INavigationController;", "parent", "Lcom/cccis/cccone/app/ui/viewControllers/ActivityViewController;", "<init>", "(Lcom/cccis/cccone/views/workFile/areas/estimate/EstimateViewModel;Lcom/cccis/cccone/views/workFile/areas/vehicle/viewModels/WorkfileVehicleTabViewModel;Lcom/cccis/framework/ui/android/BaseActivity;Lcom/cccis/framework/ui/android/INavigationController;Lcom/cccis/cccone/app/ui/viewControllers/ActivityViewController;)V", "getViewModel", "()Lcom/cccis/cccone/views/workFile/areas/estimate/EstimateViewModel;", "workfileViewModel", "Lcom/cccis/cccone/views/workFile/viewModels/WorkfileViewModel;", "getWorkfileViewModel", "()Lcom/cccis/cccone/views/workFile/viewModels/WorkfileViewModel;", "setWorkfileViewModel", "(Lcom/cccis/cccone/views/workFile/viewModels/WorkfileViewModel;)V", "dispatcher", "Lcom/cccis/framework/core/android/async/Dispatcher;", "getDispatcher", "()Lcom/cccis/framework/core/android/async/Dispatcher;", "setDispatcher", "(Lcom/cccis/framework/core/android/async/Dispatcher;)V", "imageLoader", "Lcom/cccis/framework/core/android/imaging/ImageLoader;", "getImageLoader", "()Lcom/cccis/framework/core/android/imaging/ImageLoader;", "setImageLoader", "(Lcom/cccis/framework/core/android/imaging/ImageLoader;)V", "appViewModel", "Lcom/cccis/cccone/app/AppViewModel;", "getAppViewModel", "()Lcom/cccis/cccone/app/AppViewModel;", "setAppViewModel", "(Lcom/cccis/cccone/app/AppViewModel;)V", "clientFeatureService", "Lcom/cccis/cccone/services/clientFeature/ClientFeatureService;", "getClientFeatureService", "()Lcom/cccis/cccone/services/clientFeature/ClientFeatureService;", "setClientFeatureService", "(Lcom/cccis/cccone/services/clientFeature/ClientFeatureService;)V", "workfileBusinessLogic", "Lcom/cccis/cccone/businessLogic/IWorkfileBusinessLogic;", "getWorkfileBusinessLogic", "()Lcom/cccis/cccone/businessLogic/IWorkfileBusinessLogic;", "setWorkfileBusinessLogic", "(Lcom/cccis/cccone/businessLogic/IWorkfileBusinessLogic;)V", "connectivityService", "Lcom/cccis/framework/core/android/net/NetworkConnectivityService;", "getConnectivityService", "()Lcom/cccis/framework/core/android/net/NetworkConnectivityService;", "setConnectivityService", "(Lcom/cccis/framework/core/android/net/NetworkConnectivityService;)V", "pendoService", "Lcom/cccis/cccone/app/pendo/IAndroidPendoService;", "getPendoService", "()Lcom/cccis/cccone/app/pendo/IAndroidPendoService;", "setPendoService", "(Lcom/cccis/cccone/app/pendo/IAndroidPendoService;)V", "jsPerfTracer", "Lcom/cccis/framework/core/common/analytics/IPerfTrace;", "getJsPerfTracer$annotations", "()V", "getJsPerfTracer", "()Lcom/cccis/framework/core/common/analytics/IPerfTrace;", "setJsPerfTracer", "(Lcom/cccis/framework/core/common/analytics/IPerfTrace;)V", "claimOfficeImpactPoints", "Lcom/cccis/cccone/views/workFile/areas/vehicle/claimOffice/ClaimOfficeImpactPointRepository;", "getClaimOfficeImpactPoints", "()Lcom/cccis/cccone/views/workFile/areas/vehicle/claimOffice/ClaimOfficeImpactPointRepository;", "setClaimOfficeImpactPoints", "(Lcom/cccis/cccone/views/workFile/areas/vehicle/claimOffice/ClaimOfficeImpactPointRepository;)V", "poiDialog", "Lcom/cccis/cccone/views/workFile/areas/jumpstart/loading/JumpStartPOIDialog;", "isEstimateFromJumpstart", "", "tabId", "Lcom/cccis/cccone/views/workFile/WorkfileTabItemIdentifier;", "getTabId", "()Lcom/cccis/cccone/views/workFile/WorkfileTabItemIdentifier;", "validator", "Lcom/cccis/cccone/views/workFile/areas/jumpstart/JumpStartValidator;", "getValidator", "()Lcom/cccis/cccone/views/workFile/areas/jumpstart/JumpStartValidator;", "validator$delegate", "Lkotlin/Lazy;", "run", "", "configureViewModel", "onActivityResult", "requestCode", "", "resultCode", Constants.ScionAnalytics.MessageType.DATA_MESSAGE, "Landroid/content/Intent;", "onJumpStartReady", "launchJumpstart", "validateForJumpstart", "onValidationError", "validationError", "Lcom/cccis/cccone/views/workFile/areas/jumpstart/JumpStartValidationMessage;", "execJumpstartAfterValidation", "poi", "Lcom/cccis/cccone/domainobjects/PointOfImpact;", "trackAnalyticsScreenView", "trackEstimateTabClickedPendoEventIfEligible", "loadContent", "isJumpStartPermitted", "shouldReloadContent", "renderJumpStart", "workfileViewController", "Lcom/cccis/cccone/views/workFile/WorkfileViewController;", "getWorkfileViewController", "()Lcom/cccis/cccone/views/workFile/WorkfileViewController;", "getSwipeIndicatorView", "Landroid/view/View;", "getElasticRecyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "getElasticCoordinatorLayout", "Lcom/cccis/cccone/views/workFile/areas/common/widget/swipe/ElasticCoordinatorLayout;", "getSwipeLayout", "Lcom/cccis/cccone/views/workFile/areas/common/widget/swipe/SwipeLayoutEx;", "getAdapter", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "onLineItemSelected", "estimateLineViewModel", "Lcom/cccis/cccone/views/workFile/areas/estimate/lines/EstimateLineViewModel;", "launchNoteView", "onGrandTotalClicked", "launchEstimateRequest", "fromJumpstart", "requestEstimate", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onEstimateLoadSuccess", "estimate", "Lcom/cccis/cccone/domainobjects/Estimate;", "updateWorkfile", "onEstimateLoadError", Constants.IPC_BUNDLE_KEY_SEND_ERROR, "", "retryManager", "Lcom/cccis/cccone/services/authentication/ReauthRetryManager;", "setupReauthRetry", "onDeactivated", "onDispose", "renderEmptyState", "renderContentReadyState", "renderEstimateUI", "bindViewModel", "Companion", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class EstimateViewController extends WorkfileTabMaterialSheetViewController<EstimateViewModel, WorkfileTabEstimateBinding> implements IWorkfileAreaViewController, IEstimateCommandHandler {

    @Deprecated
    public static final String PENDO_ESTIMATE_TAB_CLICKED_EVENT = "Estimate tab clicked within a workfile";

    @Inject
    public AppViewModel appViewModel;

    @Inject
    public ClaimOfficeImpactPointRepository claimOfficeImpactPoints;

    @Inject
    public ClientFeatureService clientFeatureService;

    @Inject
    public NetworkConnectivityService connectivityService;

    @Inject
    public Dispatcher dispatcher;

    @Inject
    public ImageLoader imageLoader;
    private boolean isEstimateFromJumpstart;

    @Inject
    public IPerfTrace jsPerfTracer;

    @Inject
    public IAndroidPendoService pendoService;
    private JumpStartPOIDialog poiDialog;
    private ReauthRetryManager retryManager;
    private final WorkfileTabItemIdentifier tabId;

    /* JADX INFO: renamed from: validator$delegate, reason: from kotlin metadata */
    private final Lazy validator;
    private final WorkfileVehicleTabViewModel vehicleViewModel;
    private final EstimateViewModel viewModel;

    @Inject
    public IWorkfileBusinessLogic workfileBusinessLogic;

    @Inject
    public WorkfileViewModel workfileViewModel;
    private static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.cccis.cccone.views.workFile.areas.estimate.EstimateViewController$requestEstimate$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: EstimateViewController.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.workFile.areas.estimate.EstimateViewController", f = "EstimateViewController.kt", i = {0, 0, 0, 0, 0, 0, 0}, l = {379}, m = "requestEstimate", n = {"estInitialState", "$this$applyUsing$iv", "disposable$iv$iv", "$this$requestEstimate_u24lambda_u240", "$i$f$applyUsing", "$i$f$usingThis", "$i$a$-applyUsing-EstimateViewController$requestEstimate$2"}, nl = {381}, s = {"L$0", "L$1", "L$2", "L$3", "I$0", "I$1", "I$2"}, v = 2)
    static final class C11541 extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$2;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        C11541(Continuation<? super C11541> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return EstimateViewController.this.requestEstimate(this);
        }
    }

    @Named("jumpstart")
    public static /* synthetic */ void getJsPerfTracer$annotations() {
    }

    @Override // com.cccis.cccone.views.workFile.areas.common.controller.MaterialSheetViewController, com.cccis.cccone.app.ui.viewControllers.BindingActivityViewController
    public EstimateViewModel getViewModel() {
        return this.viewModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EstimateViewController(EstimateViewModel viewModel, WorkfileVehicleTabViewModel vehicleViewModel, BaseActivity activity, INavigationController navigator, ActivityViewController<?, ?> parent) {
        super(viewModel, activity, navigator, parent, R.layout.workfile_tab_estimate);
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(vehicleViewModel, "vehicleViewModel");
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(navigator, "navigator");
        Intrinsics.checkNotNullParameter(parent, "parent");
        this.viewModel = viewModel;
        this.vehicleViewModel = vehicleViewModel;
        this.tabId = WorkfileTabItemIdentifier.Estimate;
        this.validator = LazyKt.lazy(new Function0() { // from class: com.cccis.cccone.views.workFile.areas.estimate.EstimateViewController$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return EstimateViewController.validator_delegate$lambda$0(this.f$0);
            }
        });
        this.title = getTabId().title();
        setScreenName(ScreenNames.SCREEN_NAME_WORKFILE_ESTIMATE);
        setIconResourceId(Integer.valueOf(R.drawable.vehicle_tab_icon));
    }

    /* JADX INFO: compiled from: EstimateViewController.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/estimate/EstimateViewController$Companion;", "", "<init>", "()V", "PENDO_ESTIMATE_TAB_CLICKED_EVENT", "", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public final WorkfileViewModel getWorkfileViewModel() {
        WorkfileViewModel workfileViewModel = this.workfileViewModel;
        if (workfileViewModel != null) {
            return workfileViewModel;
        }
        Intrinsics.throwUninitializedPropertyAccessException("workfileViewModel");
        return null;
    }

    public final void setWorkfileViewModel(WorkfileViewModel workfileViewModel) {
        Intrinsics.checkNotNullParameter(workfileViewModel, "<set-?>");
        this.workfileViewModel = workfileViewModel;
    }

    public final Dispatcher getDispatcher() {
        Dispatcher dispatcher = this.dispatcher;
        if (dispatcher != null) {
            return dispatcher;
        }
        Intrinsics.throwUninitializedPropertyAccessException("dispatcher");
        return null;
    }

    public final void setDispatcher(Dispatcher dispatcher) {
        Intrinsics.checkNotNullParameter(dispatcher, "<set-?>");
        this.dispatcher = dispatcher;
    }

    public final ImageLoader getImageLoader() {
        ImageLoader imageLoader = this.imageLoader;
        if (imageLoader != null) {
            return imageLoader;
        }
        Intrinsics.throwUninitializedPropertyAccessException("imageLoader");
        return null;
    }

    public final void setImageLoader(ImageLoader imageLoader) {
        Intrinsics.checkNotNullParameter(imageLoader, "<set-?>");
        this.imageLoader = imageLoader;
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

    public final ClientFeatureService getClientFeatureService() {
        ClientFeatureService clientFeatureService = this.clientFeatureService;
        if (clientFeatureService != null) {
            return clientFeatureService;
        }
        Intrinsics.throwUninitializedPropertyAccessException("clientFeatureService");
        return null;
    }

    public final void setClientFeatureService(ClientFeatureService clientFeatureService) {
        Intrinsics.checkNotNullParameter(clientFeatureService, "<set-?>");
        this.clientFeatureService = clientFeatureService;
    }

    public final IWorkfileBusinessLogic getWorkfileBusinessLogic() {
        IWorkfileBusinessLogic iWorkfileBusinessLogic = this.workfileBusinessLogic;
        if (iWorkfileBusinessLogic != null) {
            return iWorkfileBusinessLogic;
        }
        Intrinsics.throwUninitializedPropertyAccessException("workfileBusinessLogic");
        return null;
    }

    public final void setWorkfileBusinessLogic(IWorkfileBusinessLogic iWorkfileBusinessLogic) {
        Intrinsics.checkNotNullParameter(iWorkfileBusinessLogic, "<set-?>");
        this.workfileBusinessLogic = iWorkfileBusinessLogic;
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

    public final IAndroidPendoService getPendoService() {
        IAndroidPendoService iAndroidPendoService = this.pendoService;
        if (iAndroidPendoService != null) {
            return iAndroidPendoService;
        }
        Intrinsics.throwUninitializedPropertyAccessException("pendoService");
        return null;
    }

    public final void setPendoService(IAndroidPendoService iAndroidPendoService) {
        Intrinsics.checkNotNullParameter(iAndroidPendoService, "<set-?>");
        this.pendoService = iAndroidPendoService;
    }

    public final IPerfTrace getJsPerfTracer() {
        IPerfTrace iPerfTrace = this.jsPerfTracer;
        if (iPerfTrace != null) {
            return iPerfTrace;
        }
        Intrinsics.throwUninitializedPropertyAccessException("jsPerfTracer");
        return null;
    }

    public final void setJsPerfTracer(IPerfTrace iPerfTrace) {
        Intrinsics.checkNotNullParameter(iPerfTrace, "<set-?>");
        this.jsPerfTracer = iPerfTrace;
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

    @Override // com.cccis.cccone.views.workFile.IWorkfileAreaViewController
    public WorkfileTabItemIdentifier getTabId() {
        return this.tabId;
    }

    private final JumpStartValidator getValidator() {
        return (JumpStartValidator) this.validator.getValue();
    }

    static final JumpStartValidator validator_delegate$lambda$0(EstimateViewController estimateViewController) {
        IWorkfileBusinessLogic workfileBusinessLogic = estimateViewController.getWorkfileBusinessLogic();
        IAnalyticsService analyticsService = estimateViewController.analyticsService;
        Intrinsics.checkNotNullExpressionValue(analyticsService, "analyticsService");
        return new JumpStartValidator(workfileBusinessLogic, analyticsService, estimateViewController.getClaimOfficeImpactPoints());
    }

    @Override // com.cccis.cccone.views.workFile.areas.common.controller.MaterialSheetViewController, com.cccis.framework.ui.android.ViewController
    protected void run() {
        super.run();
        setBackIndicatorDrawable(ResourcesCompat.getDrawable(((BaseActivity) this.activity).getResources(), com.cccis.framework.ui.R.drawable.ic_close_white_22dp, null));
        Context activity = this.activity;
        Intrinsics.checkNotNullExpressionValue(activity, "activity");
        WorkfileViewModel workfileViewModel = getWorkfileViewModel();
        NetworkConnectivityService connectivityService = getConnectivityService();
        IAnalyticsService analyticsService = this.analyticsService;
        Intrinsics.checkNotNullExpressionValue(analyticsService, "analyticsService");
        ApplicationDialog appDialog = this.appDialog;
        Intrinsics.checkNotNullExpressionValue(appDialog, "appDialog");
        this.poiDialog = new JumpStartPOIDialog(activity, workfileViewModel, connectivityService, analyticsService, appDialog);
        getViewModel().getEstimate().observe((LifecycleOwner) this.activity, new EstimateViewControllerKt$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.cccis.cccone.views.workFile.areas.estimate.EstimateViewController$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return EstimateViewController.run$lambda$0(this.f$0, (Estimate) obj);
            }
        }));
    }

    static final Unit run$lambda$0(EstimateViewController estimateViewController, Estimate estimate) {
        estimateViewController.bindViewModel(estimateViewController.getViewModel());
        estimateViewController.configureViewModel();
        estimateViewController.renderEstimateUI();
        return Unit.INSTANCE;
    }

    private final void configureViewModel() {
        getViewModel().setTotalLossAvailable(getWorkfileViewModel().isTotalLossAvailable());
    }

    @Override // com.cccis.cccone.app.ui.viewControllers.ActivityViewController
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (resultCode == -1) {
            if (requestCode == 9001 || requestCode == 9002) {
                Boolean boolValueOf = data != null ? Boolean.valueOf(data.getBooleanExtra(JumpstartActivityKt.JUMPSTART_IS_ESTIMATE_READY_EXTRA_KEY, false)) : null;
                Boolean boolValueOf2 = data != null ? Boolean.valueOf(data.getBooleanExtra(JumpstartActivityKt.JUMPSTART_IS_UNSUPPORTED_EXTRA_KEY, false)) : null;
                String stringExtra = data != null ? data.getStringExtra(JumpstartActivityKt.JUMPSTART_VALIDATION_ERROR_TITLE_EXTRA_KEY) : null;
                String stringExtra2 = data != null ? data.getStringExtra(JumpstartActivityKt.JUMPSTART_VALIDATION_ERROR_MESSAGE_EXTRA_KEY) : null;
                BuildersKt__Builders_commonKt.launch$default(CoroutineApplicationScope.INSTANCE.getUiThreadScope(), null, null, new C11521(null), 3, null);
                Tracer.traceDebug("Jumpstart Activity has finished.  IsEstimateReady = " + boolValueOf, new Object[0]);
                if (Intrinsics.areEqual((Object) boolValueOf, (Object) true)) {
                    onJumpStartReady();
                    return;
                }
                if (Intrinsics.areEqual((Object) boolValueOf2, (Object) true)) {
                    this.appDialog.displayOkAlert("Detailed data does not exist for the selected vehicle.", "Unsupported vehicle", (DialogInterface.OnClickListener) null);
                } else {
                    if (stringExtra == null || stringExtra2 == null) {
                        return;
                    }
                    onValidationError(new JumpStartValidationMessage(stringExtra, stringExtra2));
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.workFile.areas.estimate.EstimateViewController$onActivityResult$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: EstimateViewController.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.workFile.areas.estimate.EstimateViewController$onActivityResult$1", f = "EstimateViewController.kt", i = {}, l = {Token.DEBUGGER}, m = "invokeSuspend", n = {}, nl = {Token.COMMENT}, s = {}, v = 2)
    static final class C11521 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        C11521(Continuation<? super C11521> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return EstimateViewController.this.new C11521(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C11521) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (DelayKt.delay(150L, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            JumpStartPOIDialog jumpStartPOIDialog = EstimateViewController.this.poiDialog;
            if (jumpStartPOIDialog == null) {
                Intrinsics.throwUninitializedPropertyAccessException("poiDialog");
                jumpStartPOIDialog = null;
            }
            jumpStartPOIDialog.reset();
            return Unit.INSTANCE;
        }
    }

    private final void onJumpStartReady() {
        this.eventBus.post(EstimateCreated.INSTANCE);
        getWorkfileViewModel().onJumpStartReady();
        launchEstimateRequest(true);
    }

    private final void launchJumpstart() {
        if (validateForJumpstart()) {
            TActivity activity = this.activity;
            Intrinsics.checkNotNullExpressionValue(activity, "activity");
            EstimateViewControllerKt.startJumpstartActivity(activity, getWorkfileViewModel().getId());
        }
    }

    private final boolean validateForJumpstart() {
        JumpStartValidationMessage jumpStartValidationMessageValidate = getValidator().validate();
        if (jumpStartValidationMessageValidate == null) {
            return true;
        }
        onValidationError(jumpStartValidationMessageValidate);
        return false;
    }

    private final void onValidationError(JumpStartValidationMessage validationError) {
        if (Intrinsics.areEqual(validationError.getTitle(), JumpStartValidatorKt.PRIMARY_IMPACT_REQUIRED)) {
            BuildersKt__Builders_commonKt.launch$default(this, null, null, new C11531(validationError, null), 3, null);
        } else {
            this.appDialog.displayOkAlert(validationError.getMessage(), validationError.getTitle(), (DialogInterface.OnClickListener) null);
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.workFile.areas.estimate.EstimateViewController$onValidationError$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: EstimateViewController.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.workFile.areas.estimate.EstimateViewController$onValidationError$1", f = "EstimateViewController.kt", i = {}, l = {216}, m = "invokeSuspend", n = {}, nl = {217}, s = {}, v = 2)
    static final class C11531 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ JumpStartValidationMessage $validationError;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C11531(JumpStartValidationMessage jumpStartValidationMessage, Continuation<? super C11531> continuation) {
            super(2, continuation);
            this.$validationError = jumpStartValidationMessage;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return EstimateViewController.this.new C11531(this.$validationError, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C11531) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                JumpStartPOIDialog jumpStartPOIDialog = EstimateViewController.this.poiDialog;
                if (jumpStartPOIDialog == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("poiDialog");
                    jumpStartPOIDialog = null;
                }
                this.label = 1;
                obj = jumpStartPOIDialog.show(this.$validationError, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            POIDialogResult pOIDialogResult = (POIDialogResult) obj;
            if (pOIDialogResult instanceof POIDialogResult.PrimaryPOISelected) {
                POIDialogResult.PrimaryPOISelected primaryPOISelected = (POIDialogResult.PrimaryPOISelected) pOIDialogResult;
                EstimateViewController.this.vehicleViewModel.onChangePoi(primaryPOISelected.getPrimaryPOI(), PointOfImpactOrdinal.Primary);
                EstimateViewController.this.execJumpstartAfterValidation(primaryPOISelected.getPrimaryPOI());
            } else if (!(pOIDialogResult instanceof POIDialogResult.Cancelled)) {
                throw new NoWhenBranchMatchedException();
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void execJumpstartAfterValidation(PointOfImpact poi) {
        this.vehicleViewModel.onChangePoi(poi, PointOfImpactOrdinal.Primary);
        TActivity activity = this.activity;
        Intrinsics.checkNotNullExpressionValue(activity, "activity");
        EstimateViewControllerKt.startJumpstartActivity(activity, getWorkfileViewModel().getId());
    }

    @Override // com.cccis.cccone.views.workFile.areas.common.tab.WorkfileTabMaterialSheetViewController, com.cccis.cccone.views.workFile.areas.common.tab.ITrackScreenAnalyticsDelegate
    public void trackAnalyticsScreenView() {
        super.trackAnalyticsScreenView();
        trackEstimateTabClickedPendoEventIfEligible();
    }

    private final void trackEstimateTabClickedPendoEventIfEligible() {
        WorkFileModel value = getWorkfileBusinessLogic().getWorkfileState().getValue();
        if (value == null) {
            return;
        }
        boolean z = getWorkfileViewModel().getWorkfile().initialStage == CustomerVisitStageType.CUSTOMER_VISIT_STAGE_ASSIGNMENT;
        InsuranceCompany insuranceCompany = value.getClaimInfo().getInsuranceCompany();
        boolean zAreEqual = Intrinsics.areEqual(insuranceCompany != null ? insuranceCompany.carrierCode : null, "AL");
        boolean linesExist = value.getLinesExist();
        boolean zIsEmpty = value.getAttachments().isEmpty();
        if (!z || !zAreEqual || linesExist || zIsEmpty) {
            return;
        }
        IAndroidPendoService.track$default(getPendoService(), PENDO_ESTIMATE_TAB_CLICKED_EVENT, null, 2, null);
    }

    @Override // com.cccis.cccone.views.workFile.areas.common.controller.MaterialSheetViewController
    public void loadContent() {
        if (Workfile_EstimateKt.estimateExists(getWorkfileViewModel().getWorkfile())) {
            launchEstimateRequest(false);
            return;
        }
        boolean zIsJumpStartPermitted = isJumpStartPermitted();
        if (zIsJumpStartPermitted || getWorkfileViewModel().shouldShowPTLButton()) {
            if (VinScanUtil.INSTANCE.isVinScanAllowed(getWorkfileViewModel().getWorkfile(), getAppViewModel().isUserTechnician(), getClientFeatureService())) {
                getViewModel().setNoEstimateSubText(getViewModel().getNoEstJumpstartMsg());
                getViewModel().setNoEstimateViewVisible(true);
                renderEmptyState();
                return;
            }
            renderJumpStart(zIsJumpStartPermitted);
            return;
        }
        getViewModel().setNoEstimateText(getViewModel().getNoEstErrMsg());
        getViewModel().setNoEstimateSubText("");
        getViewModel().setNoEstimateViewVisible(true);
        renderEmptyState();
    }

    private final boolean isJumpStartPermitted() {
        WorkfileViewController workfileViewController = getWorkfileViewController();
        return workfileViewController != null && workfileViewController.isJumpStartPermitted();
    }

    @Override // com.cccis.cccone.views.workFile.areas.common.controller.MaterialSheetViewController
    public void shouldReloadContent() {
        setDidLoadContent(false);
        getViewModel().getEstimateController().resetState();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void renderJumpStart(final boolean isJumpStartPermitted) {
        ComposeView composeView;
        WorkfileEstimateGrandTotalViewBinding workfileEstimateGrandTotalViewBinding;
        LinearLayout linearLayout;
        ConstraintLayout constraintLayout;
        ComposeView composeView2;
        if (getViewModel().getEstimate().getValue() == null) {
            WorkfileTabEstimateBinding workfileTabEstimateBinding = (WorkfileTabEstimateBinding) getBinding();
            if (workfileTabEstimateBinding != null && (composeView2 = workfileTabEstimateBinding.viewComposable) != null) {
                composeView2.setVisibility(0);
            }
            WorkfileTabEstimateBinding workfileTabEstimateBinding2 = (WorkfileTabEstimateBinding) getBinding();
            if (workfileTabEstimateBinding2 != null && (constraintLayout = workfileTabEstimateBinding2.constraintLayout) != null) {
                constraintLayout.setVisibility(8);
            }
            WorkfileTabEstimateBinding workfileTabEstimateBinding3 = (WorkfileTabEstimateBinding) getBinding();
            if (workfileTabEstimateBinding3 != null && (workfileEstimateGrandTotalViewBinding = workfileTabEstimateBinding3.grandTotalView) != null && (linearLayout = workfileEstimateGrandTotalViewBinding.containerTopShadow) != null) {
                linearLayout.setVisibility(8);
            }
            getViewModel().startAnimation(true);
            WorkfileTabEstimateBinding workfileTabEstimateBinding4 = (WorkfileTabEstimateBinding) getBinding();
            if (workfileTabEstimateBinding4 == null || (composeView = workfileTabEstimateBinding4.viewComposable) == null) {
                return;
            }
            composeView.setContent(ComposableLambdaKt.composableLambdaInstance(-365803855, true, new Function2() { // from class: com.cccis.cccone.views.workFile.areas.estimate.EstimateViewController$$ExternalSyntheticLambda7
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return EstimateViewController.renderJumpStart$lambda$0(isJumpStartPermitted, this, (Composer) obj, ((Integer) obj2).intValue());
                }
            }));
        }
    }

    static final Unit renderJumpStart$lambda$0(final boolean z, final EstimateViewController estimateViewController, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C311@12155L605,311@12143L617:EstimateViewController.kt#ebot70");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-365803855, i, -1, "com.cccis.cccone.views.workFile.areas.estimate.EstimateViewController.renderJumpStart.<anonymous> (EstimateViewController.kt:311)");
            }
            ThemeKt.CCCOneTheme(false, ComposableLambdaKt.rememberComposableLambda(909428043, true, new Function2() { // from class: com.cccis.cccone.views.workFile.areas.estimate.EstimateViewController$$ExternalSyntheticLambda8
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return EstimateViewController.renderJumpStart$lambda$0$0(z, estimateViewController, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composer, 54), composer, 48, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit renderJumpStart$lambda$0$0(boolean z, final EstimateViewController estimateViewController, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C317@12345L98,320@12477L270,312@12162L592:EstimateViewController.kt#ebot70");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(909428043, i, -1, "com.cccis.cccone.views.workFile.areas.estimate.EstimateViewController.renderJumpStart.<anonymous>.<anonymous> (EstimateViewController.kt:312)");
            }
            String firstName = estimateViewController.getAppViewModel().getUser().getFirstName();
            StateFlow<Boolean> showAnimation = estimateViewController.getViewModel().getShowAnimation();
            StateFlow<Boolean> shouldShowPTLButton = estimateViewController.getViewModel().getShouldShowPTLButton();
            ComposerKt.sourceInformationMarkerStart(composer, 2081994413, "CC(remember):EstimateViewController.kt#9igjgp");
            boolean zChangedInstance = composer.changedInstance(estimateViewController);
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.cccis.cccone.views.workFile.areas.estimate.EstimateViewController$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return EstimateViewController.renderJumpStart$lambda$0$0$0$0(this.f$0);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            Function0 function0 = (Function0) objRememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, 2081998809, "CC(remember):EstimateViewController.kt#9igjgp");
            boolean zChangedInstance2 = composer.changedInstance(estimateViewController);
            Object objRememberedValue2 = composer.rememberedValue();
            if (zChangedInstance2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function0() { // from class: com.cccis.cccone.views.workFile.areas.estimate.EstimateViewController$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return EstimateViewController.renderJumpStart$lambda$0$0$1$0(this.f$0);
                    }
                };
                composer.updateRememberedValue(objRememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            JumpstartStartViewKt.JumpstartStartView(z, firstName, showAnimation, shouldShowPTLButton, function0, (Function0) objRememberedValue2, composer, 0, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit renderJumpStart$lambda$0$0$0$0(EstimateViewController estimateViewController) {
        WorkfileViewController workfileViewController = estimateViewController.getWorkfileViewController();
        if (workfileViewController != null) {
            workfileViewController.beginPredictTotalLoss(PredictionStartSource.FromEstimate);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit renderJumpStart$lambda$0$0$1$0(EstimateViewController estimateViewController) {
        estimateViewController.analyticsService.mo11317trackEvent(EventNames.Categories.EVENT_CATEGORY_ESTIMATE, EventNames.EVENT_NAME_JUMPSTART_STARTED, null);
        IAndroidPendoService.track$default(estimateViewController.getPendoService(), "Jumpstart-button", null, 2, null);
        estimateViewController.getJsPerfTracer().start();
        estimateViewController.launchJumpstart();
        return Unit.INSTANCE;
    }

    private final WorkfileViewController getWorkfileViewController() {
        return (WorkfileViewController) this.parentViewController;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.cccis.cccone.views.workFile.areas.common.controller.MaterialSheetViewController
    public View getSwipeIndicatorView() {
        WorkfileTabEstimateBinding workfileTabEstimateBinding = (WorkfileTabEstimateBinding) getBinding();
        return workfileTabEstimateBinding != null ? workfileTabEstimateBinding.swipeIndicatorView : null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.cccis.cccone.views.workFile.areas.common.controller.MaterialSheetViewController
    public RecyclerView getElasticRecyclerView() {
        WorkfileTabEstimateBinding workfileTabEstimateBinding = (WorkfileTabEstimateBinding) getBinding();
        if (workfileTabEstimateBinding != null) {
            return workfileTabEstimateBinding.recyclerView;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.cccis.cccone.views.workFile.areas.common.controller.MaterialSheetViewController
    public ElasticCoordinatorLayout getElasticCoordinatorLayout() {
        WorkfileTabEstimateBinding workfileTabEstimateBinding = (WorkfileTabEstimateBinding) getBinding();
        if (workfileTabEstimateBinding != null) {
            return workfileTabEstimateBinding.coordinatorLayout;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.cccis.cccone.views.workFile.areas.common.controller.MaterialSheetViewController
    public SwipeLayoutEx getSwipeLayout() {
        WorkfileTabEstimateBinding workfileTabEstimateBinding = (WorkfileTabEstimateBinding) getBinding();
        if (workfileTabEstimateBinding != null) {
            return workfileTabEstimateBinding.foregroundView;
        }
        return null;
    }

    @Override // com.cccis.cccone.views.workFile.areas.common.controller.MaterialSheetViewController
    public RecyclerView.Adapter<? extends RecyclerView.ViewHolder> getAdapter() {
        List<EstimateLineViewModel> value = getViewModel().getLines().getValue();
        if (value == null) {
            value = CollectionsKt.emptyList();
        }
        List<EstimateLineViewModel> list = value;
        TActivity activity = this.activity;
        Intrinsics.checkNotNullExpressionValue(activity, "activity");
        LiveData<List<EstimateLineViewModel>> lines = getViewModel().getLines();
        Context context = this.context;
        Intrinsics.checkNotNull(context);
        EstimateViewDataTemplateSelector estimateViewDataTemplateSelector = new EstimateViewDataTemplateSelector(context);
        AsyncDifferConfig asyncDifferConfigBuild = new AsyncDifferConfig.Builder(new ViewModelDiffCallback()).build();
        Intrinsics.checkNotNullExpressionValue(asyncDifferConfigBuild, "build(...)");
        return new EstimateViewAdapter(list, (BaseActivity) activity, lines, estimateViewDataTemplateSelector, this, getImageLoader(), asyncDifferConfigBuild);
    }

    @Override // com.cccis.cccone.views.workFile.areas.estimate.IEstimateCommandHandler
    public void onLineItemSelected(EstimateLineViewModel estimateLineViewModel) {
        Intrinsics.checkNotNullParameter(estimateLineViewModel, "estimateLineViewModel");
        if (estimateLineViewModel.getIsLineClickable()) {
            launchNoteView(estimateLineViewModel);
        }
    }

    private final void launchNoteView(EstimateLineViewModel estimateLineViewModel) {
        String note = estimateLineViewModel.getNote();
        if (note != null) {
            TActivity activity = this.activity;
            Intrinsics.checkNotNullExpressionValue(activity, "activity");
            EstimateNoteViewControllerFragmentKt.startEstimateNoteActivity(activity, new EstimateLineNoteViewModel(note, estimateLineViewModel.getOriginalDescription()));
        }
    }

    @Override // com.cccis.cccone.views.workFile.areas.estimate.IEstimateCommandHandler
    public void onGrandTotalClicked() {
        scrollToEnd();
    }

    static /* synthetic */ void launchEstimateRequest$default(EstimateViewController estimateViewController, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = estimateViewController.isEstimateFromJumpstart;
        }
        estimateViewController.launchEstimateRequest(z);
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.workFile.areas.estimate.EstimateViewController$launchEstimateRequest$1, reason: invalid class name */
    /* JADX INFO: compiled from: EstimateViewController.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.workFile.areas.estimate.EstimateViewController$launchEstimateRequest$1", f = "EstimateViewController.kt", i = {}, l = {370}, m = "invokeSuspend", n = {}, nl = {-1}, s = {}, v = 2)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return EstimateViewController.this.new AnonymousClass1(continuation);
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
                if (EstimateViewController.this.requestEstimate(this) == coroutine_suspended) {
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

    private final void launchEstimateRequest(boolean fromJumpstart) {
        this.isEstimateFromJumpstart = fromJumpstart;
        BuildersKt__Builders_commonKt.launch$default(this, getDispatcher().main(), null, new AnonymousClass1(null), 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX WARN: Type inference failed for: r2v1, types: [com.cccis.framework.core.android.objectModel.IDisposable] */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v7, types: [com.cccis.framework.core.android.objectModel.IDisposable] */
    public final Object requestEstimate(Continuation<? super Unit> continuation) {
        C11541 c11541;
        IDisposable iDisposableCreate;
        LoadingViewController loadingViewController;
        EstimateState estimateState;
        if (continuation instanceof C11541) {
            c11541 = (C11541) continuation;
            if ((c11541.label & Integer.MIN_VALUE) != 0) {
                c11541.label -= Integer.MIN_VALUE;
            } else {
                c11541 = new C11541(continuation);
            }
        } else {
            c11541 = new C11541(continuation);
        }
        Object obj = c11541.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ?? r2 = c11541.label;
        try {
            if (r2 == 0) {
                ResultKt.throwOnFailure(obj);
                EstimateState estimateStateCurrentEstimateState = getViewModel().getEstimateController().currentEstimateState();
                LoadingViewController.Companion companion = LoadingViewController.INSTANCE;
                Activity activity = this.activity;
                Intrinsics.checkNotNullExpressionValue(activity, "activity");
                iDisposableCreate = companion.create(activity, "Loading Estimate");
                LoadingViewController loadingViewController2 = (LoadingViewController) iDisposableCreate;
                loadingViewController2.show();
                try {
                    EstimateViewModel viewModel = getViewModel();
                    c11541.L$0 = estimateStateCurrentEstimateState;
                    c11541.L$1 = SpillingKt.nullOutSpilledVariable(iDisposableCreate);
                    c11541.L$2 = iDisposableCreate;
                    c11541.L$3 = loadingViewController2;
                    c11541.I$0 = 0;
                    c11541.I$1 = 0;
                    c11541.I$2 = 0;
                    c11541.label = 1;
                    Object estimateAsync = viewModel.getEstimateAsync(c11541);
                    if (estimateAsync == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    estimateState = estimateStateCurrentEstimateState;
                    obj = estimateAsync;
                    loadingViewController = loadingViewController2;
                    iDisposableCreate = iDisposableCreate;
                } catch (Exception e) {
                    e = e;
                    loadingViewController = loadingViewController2;
                    loadingViewController.hide(new Action() { // from class: com.cccis.cccone.views.workFile.areas.estimate.EstimateViewController$$ExternalSyntheticLambda1
                        @Override // com.cccis.framework.core.common.objectmodel.Action
                        public final void invoke() {
                            EstimateViewController.requestEstimate$lambda$0$1(this.f$0, e);
                        }
                    });
                    r2 = iDisposableCreate;
                }
            } else {
                if (r2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                int i = c11541.I$2;
                int i2 = c11541.I$1;
                int i3 = c11541.I$0;
                loadingViewController = (LoadingViewController) c11541.L$3;
                iDisposableCreate = (IDisposable) c11541.L$2;
                estimateState = (EstimateState) c11541.L$0;
                try {
                    ResultKt.throwOnFailure(obj);
                    iDisposableCreate = iDisposableCreate;
                } catch (Exception e2) {
                    e = e2;
                    loadingViewController.hide(new Action() { // from class: com.cccis.cccone.views.workFile.areas.estimate.EstimateViewController$$ExternalSyntheticLambda1
                        @Override // com.cccis.framework.core.common.objectmodel.Action
                        public final void invoke() {
                            EstimateViewController.requestEstimate$lambda$0$1(this.f$0, e);
                        }
                    });
                    r2 = iDisposableCreate;
                }
            }
            final EstimateResult estimateResult = (EstimateResult) obj;
            loadingViewController.hide(Intrinsics.areEqual(estimateState, EstimateState.NotLoaded.INSTANCE), new Action() { // from class: com.cccis.cccone.views.workFile.areas.estimate.EstimateViewController$$ExternalSyntheticLambda0
                @Override // com.cccis.framework.core.common.objectmodel.Action
                public final void invoke() {
                    EstimateViewController.requestEstimate$lambda$0$0(estimateResult, this);
                }
            });
            r2 = iDisposableCreate;
            Unit unit = Unit.INSTANCE;
            r2.dispose();
            return Unit.INSTANCE;
        } catch (Throwable th) {
            r2.dispose();
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void requestEstimate$lambda$0$0(EstimateResult estimateResult, EstimateViewController estimateViewController) {
        if (estimateResult.getError() != null) {
            estimateViewController.onEstimateLoadError(estimateResult.getError());
        } else {
            estimateViewController.onEstimateLoadSuccess(estimateResult.getResult());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void requestEstimate$lambda$0$1(EstimateViewController estimateViewController, Exception exc) {
        estimateViewController.onEstimateLoadError(exc);
    }

    private final void onEstimateLoadSuccess(Estimate estimate) {
        String lowerCase;
        String estimatingPlatform;
        updateWorkfile(estimate);
        if (estimate == null || (estimatingPlatform = estimate.getEstimatingPlatform()) == null) {
            lowerCase = null;
        } else {
            Locale locale = Locale.getDefault();
            Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
            lowerCase = estimatingPlatform.toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        }
        if (!Intrinsics.areEqual(lowerCase, "n")) {
            renderEmptyState();
        } else {
            renderEstimateUI();
            renderContentReadyState();
        }
    }

    private final void updateWorkfile(Estimate estimate) {
        if (estimate != null) {
            if (getWorkfileViewModel().getWorkfile().estimateInfo == null) {
                EstimateInfo estimateInfo = new EstimateInfo();
                EstimateTotals totals = estimate.getTotals();
                estimateInfo.setEstimateGrossAmount(totals != null ? totals.getGrandTotal() : null);
                getWorkfileViewModel().getWorkfile().estimateInfo = estimateInfo;
            }
            getWorkfileViewModel().getWorkfile().estimateSupplementNumber = estimate.getLatestSupplementNumber();
            WorkFile workfile = getWorkfileViewModel().getWorkfile();
            List<EstimateLineItem> estimateLineItems = estimate.getEstimateLineItems();
            boolean z = false;
            if (estimateLineItems != null && (!estimateLineItems.isEmpty())) {
                z = true;
            }
            workfile.linesExist = z;
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x004c  */
    private final void onEstimateLoadError(Throwable error) {
        EstimateError estimateError = error instanceof EstimateError ? (EstimateError) error : null;
        WorkfileErrorType type = estimateError != null ? estimateError.getType() : null;
        boolean z = true;
        if (type == EstimateErrorType.NoEstimate || type == EstimateErrorType.TotalLoss) {
            if (type == EstimateErrorType.NoEstimate && this.isEstimateFromJumpstart) {
                this.analyticsService.mo11317trackEvent(EventNames.Categories.EVENT_CATEGORY_ESTIMATE, EventNames.EVENT_NAME_JUMPSTART_NO_ESTIMATE_LINES, null);
            }
        } else if (type == GlobalErrors.NetworkError) {
            Throwable throwable = ((EstimateError) error).getThrowable();
            if (throwable != null) {
                this.appDialog.displayError(throwable, "Unable to load estimate, network error");
            } else {
                z = false;
            }
        } else if (type == GlobalErrors.Unauthed) {
            Throwable throwable2 = ((EstimateError) error).getThrowable();
            if (throwable2 != null) {
                this.appDialog.displayError(throwable2, "Unable to load estimate, invalid session");
            } else {
                z = false;
            }
            setupReauthRetry();
        } else {
            z = false;
        }
        if (!z) {
            this.appDialog.displayError(error, "Unable to load estimate");
        }
        renderEmptyState();
    }

    private final void setupReauthRetry() {
        if (this.retryManager == null) {
            Bus eventBus = this.eventBus;
            Intrinsics.checkNotNullExpressionValue(eventBus, "eventBus");
            this.retryManager = new LifecycleAwareReauthRetryManager(eventBus, ((BaseActivity) this.activity).getLifecycle(), new Function0() { // from class: com.cccis.cccone.views.workFile.areas.estimate.EstimateViewController$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return EstimateViewController.setupReauthRetry$lambda$0(this.f$0);
                }
            });
        }
        ReauthRetryManager reauthRetryManager = this.retryManager;
        if (reauthRetryManager == null) {
            throw new IllegalArgumentException("Required value was null.".toString());
        }
        reauthRetryManager.authFailed();
    }

    static final Unit setupReauthRetry$lambda$0(EstimateViewController estimateViewController) {
        launchEstimateRequest$default(estimateViewController, false, 1, null);
        return Unit.INSTANCE;
    }

    @Override // com.cccis.cccone.app.ui.viewControllers.ActivityViewController, com.cccis.framework.ui.android.ViewController
    protected void onDeactivated() {
        getViewModel().startAnimation(false);
        super.onDeactivated();
        this.retryManager = null;
    }

    @Override // com.cccis.cccone.app.ui.viewControllers.BindingActivityViewController, com.cccis.cccone.app.ui.viewControllers.ActivityViewController, com.cccis.framework.ui.android.ViewController
    protected void onDispose() {
        getViewModel().getEstimate().removeObservers((LifecycleOwner) this.activity);
        getViewModel().dispose();
        super.onDispose();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.cccis.cccone.views.workFile.areas.common.controller.MaterialSheetViewController
    protected void renderEmptyState() {
        WorkfileEstimateGrandTotalViewBinding workfileEstimateGrandTotalViewBinding;
        LinearLayout linearLayout;
        ConstraintLayout constraintLayout;
        ComposeView composeView;
        super.renderEmptyState();
        WorkfileTabEstimateBinding workfileTabEstimateBinding = (WorkfileTabEstimateBinding) getBinding();
        if (workfileTabEstimateBinding != null && (composeView = workfileTabEstimateBinding.viewComposable) != null) {
            composeView.setVisibility(8);
        }
        WorkfileTabEstimateBinding workfileTabEstimateBinding2 = (WorkfileTabEstimateBinding) getBinding();
        if (workfileTabEstimateBinding2 != null && (constraintLayout = workfileTabEstimateBinding2.constraintLayout) != null) {
            constraintLayout.setVisibility(0);
        }
        WorkfileTabEstimateBinding workfileTabEstimateBinding3 = (WorkfileTabEstimateBinding) getBinding();
        if (workfileTabEstimateBinding3 != null && (workfileEstimateGrandTotalViewBinding = workfileTabEstimateBinding3.grandTotalView) != null && (linearLayout = workfileEstimateGrandTotalViewBinding.containerTopShadow) != null) {
            linearLayout.setVisibility(8);
        }
        boolean zIsJumpStartPermitted = isJumpStartPermitted();
        if (zIsJumpStartPermitted) {
            if (VinScanUtil.INSTANCE.isVinScanAllowed(getWorkfileViewModel().getWorkfile(), getAppViewModel().isUserTechnician(), getClientFeatureService())) {
                getViewModel().setNoEstimateSubText(getViewModel().getNoEstJumpstartMsg());
                getViewModel().setNoEstimateViewVisible(true);
            } else {
                renderJumpStart(zIsJumpStartPermitted);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.cccis.cccone.views.workFile.areas.common.controller.MaterialSheetViewController
    protected void renderContentReadyState() {
        WorkfileEstimateGrandTotalViewBinding workfileEstimateGrandTotalViewBinding;
        LinearLayout linearLayout;
        ConstraintLayout constraintLayout;
        super.renderContentReadyState();
        WorkfileTabEstimateBinding workfileTabEstimateBinding = (WorkfileTabEstimateBinding) getBinding();
        if (workfileTabEstimateBinding != null && (constraintLayout = workfileTabEstimateBinding.constraintLayout) != null) {
            constraintLayout.setVisibility(0);
        }
        WorkfileTabEstimateBinding workfileTabEstimateBinding2 = (WorkfileTabEstimateBinding) getBinding();
        if (workfileTabEstimateBinding2 == null || (workfileEstimateGrandTotalViewBinding = workfileTabEstimateBinding2.grandTotalView) == null || (linearLayout = workfileEstimateGrandTotalViewBinding.containerTopShadow) == null) {
            return;
        }
        linearLayout.setVisibility(0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void renderEstimateUI() {
        RecyclerView recyclerView;
        ConstraintLayout constraintLayout;
        ComposeView composeView;
        WorkfileTabEstimateBinding workfileTabEstimateBinding = (WorkfileTabEstimateBinding) getBinding();
        if (workfileTabEstimateBinding != null && (composeView = workfileTabEstimateBinding.viewComposable) != null) {
            composeView.setVisibility(8);
        }
        WorkfileTabEstimateBinding workfileTabEstimateBinding2 = (WorkfileTabEstimateBinding) getBinding();
        if (workfileTabEstimateBinding2 != null && (constraintLayout = workfileTabEstimateBinding2.constraintLayout) != null) {
            constraintLayout.setVisibility(0);
        }
        List<EstimateLineViewModel> value = getViewModel().getLines().getValue();
        if (value == null) {
            value = CollectionsKt.emptyList();
        }
        WorkfileTabEstimateBinding workfileTabEstimateBinding3 = (WorkfileTabEstimateBinding) getBinding();
        RecyclerView.Adapter adapter = (workfileTabEstimateBinding3 == null || (recyclerView = workfileTabEstimateBinding3.recyclerView) == null) ? null : recyclerView.getAdapter();
        Intrinsics.checkNotNull(adapter, "null cannot be cast to non-null type com.cccis.cccone.views.workFile.areas.common.estimate.EstimateViewAdapter");
        EstimateViewAdapter estimateViewAdapter = (EstimateViewAdapter) adapter;
        estimateViewAdapter.submitList(value);
        estimateViewAdapter.notifyDataSetChanged();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.cccis.cccone.app.ui.viewControllers.BindingActivityViewController
    public void bindViewModel(EstimateViewModel viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        WorkfileTabEstimateBinding workfileTabEstimateBinding = (WorkfileTabEstimateBinding) getBinding();
        if (workfileTabEstimateBinding != null) {
            workfileTabEstimateBinding.setViewModel(viewModel);
        }
        WorkfileTabEstimateBinding workfileTabEstimateBinding2 = (WorkfileTabEstimateBinding) getBinding();
        if (workfileTabEstimateBinding2 != null) {
            workfileTabEstimateBinding2.setCommandHandler(this);
        }
    }
}
