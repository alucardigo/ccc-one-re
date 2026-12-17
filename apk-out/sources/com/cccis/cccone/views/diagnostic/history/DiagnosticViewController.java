package com.cccis.cccone.views.diagnostic.history;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import androidx.core.view.GravityCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.cccis.cccone.R;
import com.cccis.cccone.app.AppViewModel;
import com.cccis.cccone.app.ui.edgeToEdge.EdgeToEdgeUtil;
import com.cccis.cccone.app.ui.viewControllers.ActivityViewController;
import com.cccis.cccone.app.ui.views.alerts.loading.LoadingViewController;
import com.cccis.cccone.constants.EventNames;
import com.cccis.cccone.constants.ScreenNames;
import com.cccis.cccone.diagnostics.service.IDiagnosticsService;
import com.cccis.cccone.events.LocationChangedCompleted;
import com.cccis.cccone.services.location.LocationBasedDataBeginUpdateEvent;
import com.cccis.cccone.services.location.LocationBasedDataUpdatedEvent;
import com.cccis.cccone.views.diagnostic.history.report.DiagnosticScanReportActivityKt;
import com.cccis.cccone.views.diagnostic.history.scan.BottomSheetFiltersView;
import com.cccis.cccone.views.diagnostic.history.scan.DiagnosticScan;
import com.cccis.cccone.views.diagnostic.history.scan.DiagnosticScansAdapter;
import com.cccis.cccone.views.diagnostic.history.scan.DiagnosticScansView;
import com.cccis.cccone.views.diagnostic.history.scan.DiagnosticsFilterGroup;
import com.cccis.cccone.views.main.MainActivity;
import com.cccis.cccone.views.main.MainLayoutViewController;
import com.cccis.framework.core.android.imaging.BitmapProviderFactory;
import com.cccis.framework.core.android.net.NetworkConnectivityService;
import com.cccis.framework.core.android.tools.ITimeFormatProvider;
import com.cccis.framework.core.android.tools.KeyboardManager;
import com.cccis.framework.core.android.tools.ResourceResolver;
import com.cccis.framework.core.common.analytics.IAnalyticsService;
import com.cccis.framework.core.common.objectmodel.Action;
import com.cccis.framework.core.common.tools.ExceptionUtilExtensions;
import com.cccis.framework.ui.android.BaseActivity;
import com.cccis.framework.ui.android.INavigationController;
import com.cccis.framework.ui.widget.IDrawerController;
import com.cccis.framework.ui.widget.bottomSheet.CCCBottomSheetDialog;
import com.google.android.gms.analytics.ecommerce.Promotion;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.chip.ChipGroup;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.messaging.Constants;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import com.squareup.otto.Subscribe;
import external.sdk.pendo.io.mozilla.javascript.Token;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import org.koin.core.Koin;
import org.koin.core.component.KoinComponent;
import org.koin.core.component.KoinScopeComponent;
import org.koin.core.parameter.ParametersHolder;
import org.koin.core.qualifier.Qualifier;
import org.koin.core.scope.Scope;
import org.koin.mp.KoinPlatformTools;

/* JADX INFO: compiled from: DiagnosticViewController.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000ä\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0018\b\u0007\u0018\u0000 \u0089\u00012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u00042\u00020\u00052\u00020\u00062\u00020\u00072\u00020\b:\u0002\u0089\u0001BA\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u000e\u0010\r\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0001\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0012\u0010\u0013J\b\u0010R\u001a\u00020SH\u0014J\u0010\u0010T\u001a\u00020S2\u0006\u0010U\u001a\u00020\u0011H\u0002J\b\u0010Y\u001a\u00020SH\u0014J\u0010\u0010Z\u001a\u00020S2\u0006\u0010\t\u001a\u00020[H\u0016J\u0010\u0010\\\u001a\u00020S2\u0006\u0010\t\u001a\u00020[H\u0016J\u0010\u0010]\u001a\u00020S2\u0006\u0010^\u001a\u00020_H\u0007J\u0010\u0010`\u001a\u00020S2\u0006\u0010^\u001a\u00020aH\u0007J\b\u0010b\u001a\u00020SH\u0002JC\u0010c\u001a\u00020S2\b\b\u0002\u0010d\u001a\u00020N2\n\b\u0002\u0010e\u001a\u0004\u0018\u00010f2\n\b\u0002\u0010g\u001a\u0004\u0018\u00010X2\b\b\u0002\u0010h\u001a\u00020N2\b\b\u0002\u0010i\u001a\u00020NH\u0002¢\u0006\u0002\u0010jJ\b\u0010k\u001a\u00020SH\u0002J\u0010\u0010l\u001a\u00020S2\u0006\u0010m\u001a\u00020nH\u0002J\u001e\u0010o\u001a\u00020S2\n\b\u0002\u0010g\u001a\u0004\u0018\u00010X2\b\b\u0002\u0010h\u001a\u00020NH\u0002J\u0016\u0010p\u001a\u00020S2\f\u0010q\u001a\b\u0012\u0004\u0012\u00020r0PH\u0002J\b\u0010s\u001a\u00020SH\u0002J\b\u0010u\u001a\u00020SH\u0014J\b\u0010v\u001a\u00020SH\u0017J\b\u0010w\u001a\u00020SH\u0016J\u0010\u0010x\u001a\u00020S2\u0006\u0010y\u001a\u00020rH\u0016J\u0018\u0010z\u001a\u00020S2\u0006\u0010{\u001a\u00020Q2\u0006\u0010|\u001a\u00020NH\u0016J\u0010\u0010}\u001a\u00020S2\u0006\u0010~\u001a\u00020QH\u0016J\b\u0010\u007f\u001a\u00020SH\u0016J\u001b\u0010\u0080\u0001\u001a\u00020S2\u0007\u0010\u0081\u0001\u001a\u00020Q2\u0007\u0010\u0082\u0001\u001a\u00020NH\u0002J\u0011\u0010\u0083\u0001\u001a\u00020S2\u0006\u0010~\u001a\u00020QH\u0002J\t\u0010\u0084\u0001\u001a\u00020SH\u0002J\u0012\u0010\u0085\u0001\u001a\u00020S2\u0007\u0010\u0086\u0001\u001a\u00020QH\u0016J\u0012\u0010\u0087\u0001\u001a\u00020S2\u0007\u0010\u0088\u0001\u001a\u00020\u0011H\u0016R\u0014\u0010\u000e\u001a\u00020\u000fX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u001c\u001a\u00020\u001d8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\u001e\u0010\u001fR\u001e\u0010\"\u001a\u00020#8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\u001e\u0010(\u001a\u00020)8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\u001e\u0010.\u001a\u00020/8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b0\u00101\"\u0004\b2\u00103R\u001e\u00104\u001a\u0002058\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b6\u00107\"\u0004\b8\u00109R\u001e\u0010:\u001a\u00020;8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R\u001e\u0010@\u001a\u00020A8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\bB\u0010C\"\u0004\bD\u0010ER\u000e\u0010F\u001a\u00020GX\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010H\u001a\u00020I8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bL\u0010!\u001a\u0004\bJ\u0010KR\u000e\u0010M\u001a\u00020NX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010O\u001a\b\u0012\u0004\u0012\u00020Q0PX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010V\u001a\u00020NX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010W\u001a\u0004\u0018\u00010XX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010t\u001a\u00020NX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u008a\u0001"}, d2 = {"Lcom/cccis/cccone/views/diagnostic/history/DiagnosticViewController;", "Lcom/cccis/cccone/app/ui/viewControllers/ActivityViewController;", "Lcom/cccis/framework/ui/android/BaseActivity;", "Lcom/cccis/cccone/views/diagnostic/history/DiagnosticView;", "Lcom/cccis/cccone/views/diagnostic/history/scan/BottomSheetFiltersView$Delegate;", "Lcom/cccis/cccone/views/diagnostic/history/scan/DiagnosticsFilterGroup$Delegate;", "Lcom/cccis/cccone/views/diagnostic/history/DiagnosticView$Delegate;", "Lkotlinx/coroutines/CoroutineScope;", "Lorg/koin/core/component/KoinComponent;", "activity", Promotion.ACTION_VIEW, "navigator", "Lcom/cccis/framework/ui/android/INavigationController;", "parent", "coroutineContext", "Lkotlin/coroutines/CoroutineContext;", "restoreState", "Landroid/os/Bundle;", "<init>", "(Lcom/cccis/framework/ui/android/BaseActivity;Lcom/cccis/cccone/views/diagnostic/history/DiagnosticView;Lcom/cccis/framework/ui/android/INavigationController;Lcom/cccis/cccone/app/ui/viewControllers/ActivityViewController;Lkotlin/coroutines/CoroutineContext;Landroid/os/Bundle;)V", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "filtersBottomSheet", "Lcom/google/android/material/bottomsheet/BottomSheetDialog;", "filtersView", "Lcom/cccis/cccone/views/diagnostic/history/scan/BottomSheetFiltersView;", "scansAdapter", "Lcom/cccis/cccone/views/diagnostic/history/scan/DiagnosticScansAdapter;", "diagnosticsService", "Lcom/cccis/cccone/diagnostics/service/IDiagnosticsService;", "getDiagnosticsService", "()Lcom/cccis/cccone/diagnostics/service/IDiagnosticsService;", "diagnosticsService$delegate", "Lkotlin/Lazy;", "appViewModel", "Lcom/cccis/cccone/app/AppViewModel;", "getAppViewModel", "()Lcom/cccis/cccone/app/AppViewModel;", "setAppViewModel", "(Lcom/cccis/cccone/app/AppViewModel;)V", "resources", "Lcom/cccis/framework/core/android/tools/ResourceResolver;", "getResources", "()Lcom/cccis/framework/core/android/tools/ResourceResolver;", "setResources", "(Lcom/cccis/framework/core/android/tools/ResourceResolver;)V", "bitmapProviderFactory", "Lcom/cccis/framework/core/android/imaging/BitmapProviderFactory;", "getBitmapProviderFactory", "()Lcom/cccis/framework/core/android/imaging/BitmapProviderFactory;", "setBitmapProviderFactory", "(Lcom/cccis/framework/core/android/imaging/BitmapProviderFactory;)V", "diagnosticsCache", "Lcom/cccis/cccone/views/diagnostic/history/DiagnosticsCache;", "getDiagnosticsCache", "()Lcom/cccis/cccone/views/diagnostic/history/DiagnosticsCache;", "setDiagnosticsCache", "(Lcom/cccis/cccone/views/diagnostic/history/DiagnosticsCache;)V", "timeFormatProvider", "Lcom/cccis/framework/core/android/tools/ITimeFormatProvider;", "getTimeFormatProvider", "()Lcom/cccis/framework/core/android/tools/ITimeFormatProvider;", "setTimeFormatProvider", "(Lcom/cccis/framework/core/android/tools/ITimeFormatProvider;)V", "connectivityService", "Lcom/cccis/framework/core/android/net/NetworkConnectivityService;", "getConnectivityService", "()Lcom/cccis/framework/core/android/net/NetworkConnectivityService;", "setConnectivityService", "(Lcom/cccis/framework/core/android/net/NetworkConnectivityService;)V", "loadingVC", "Lcom/cccis/cccone/app/ui/views/alerts/loading/LoadingViewController;", "viewModel", "Lcom/cccis/cccone/views/diagnostic/history/IDiagnosticViewModel;", "getViewModel", "()Lcom/cccis/cccone/views/diagnostic/history/IDiagnosticViewModel;", "viewModel$delegate", "isFiltersBottomSheetPaused", "", "filtersBefore", "", "", "run", "", "restoreViewState", RemoteConfigConstants.ResponseFieldKey.STATE, "isRestoringState", "onLoadCallback", "Lcom/cccis/framework/core/common/objectmodel/Action;", "onActivated", "onActivityResumed", "Landroid/app/Activity;", "onActivityPaused", "onLocationBasedDataBeginUpdate", "event", "Lcom/cccis/cccone/services/location/LocationBasedDataBeginUpdateEvent;", "onLocationBasedDataUpdated", "Lcom/cccis/cccone/services/location/LocationBasedDataUpdatedEvent;", "setupStatusBar", "loadData", "isDirty", "locationId", "", "onLoaded", "isRestore", "shouldDisplayLoadingPrompt", "(ZLjava/lang/Integer;Lcom/cccis/framework/core/common/objectmodel/Action;ZZ)V", "refreshData", "onLoadDataError", Constants.IPC_BUNDLE_KEY_SEND_ERROR, "", "initializeScansUI", "loadItems", FirebaseAnalytics.Param.ITEMS, "Lcom/cccis/cccone/views/diagnostic/history/scan/DiagnosticScan;", "initFiltersBottomSheet", "isKeyboardShown", "onKeyboardHidden", "onSideMenuButtonClicked", "onLaunchFiltersBottomSheet", "onDiagnosticScanSelected", "scan", "onFilterChecked", "text", "checked", "onKeywordEntered", "keyword", "onResetClicked", "refreshFilterList", "filterTxt", "isChecked", "refreshFilterListWithKeyword", "renderFilters", "onRemoveFromFilterGroup", "txt", "onSaveInstanceState", "outBundle", "Companion", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class DiagnosticViewController extends ActivityViewController<BaseActivity, DiagnosticView> implements BottomSheetFiltersView.Delegate, DiagnosticsFilterGroup.Delegate, DiagnosticView.Delegate, CoroutineScope, KoinComponent {
    public static final String KEYBOARD_VISIBLE_KEY = "IS_KEYBOARD_VISIBLE";
    public static final String SAVED_FILTERS_KEY = "SAVED_FILTERS_KEY";
    public static final String loadingTitle = "Loading Diagnostic Results";

    @Inject
    public AppViewModel appViewModel;

    @Inject
    public BitmapProviderFactory bitmapProviderFactory;

    @Inject
    public NetworkConnectivityService connectivityService;
    private final CoroutineContext coroutineContext;

    @Inject
    public DiagnosticsCache diagnosticsCache;

    /* JADX INFO: renamed from: diagnosticsService$delegate, reason: from kotlin metadata */
    private final Lazy diagnosticsService;
    private List<String> filtersBefore;
    private BottomSheetDialog filtersBottomSheet;
    private BottomSheetFiltersView filtersView;
    private boolean isFiltersBottomSheetPaused;
    private boolean isKeyboardShown;
    private boolean isRestoringState;
    private final LoadingViewController loadingVC;
    private Action onLoadCallback;

    @Inject
    public ResourceResolver resources;
    private Bundle restoreState;
    private DiagnosticScansAdapter scansAdapter;

    @Inject
    public ITimeFormatProvider timeFormatProvider;

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    private final Lazy viewModel;
    public static final int $stable = 8;

    @Override // org.koin.core.component.KoinComponent
    public /* bridge */ Koin getKoin() {
        return super.getKoin();
    }

    @Override // kotlinx.coroutines.CoroutineScope
    public CoroutineContext getCoroutineContext() {
        return this.coroutineContext;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    public DiagnosticViewController(BaseActivity activity, DiagnosticView view, INavigationController navigator, ActivityViewController<?, ?> parent, CoroutineContext coroutineContext, Bundle bundle) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(navigator, "navigator");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(coroutineContext, "coroutineContext");
        BaseActivity baseActivity = activity;
        super(baseActivity, view, navigator, parent);
        this.coroutineContext = coroutineContext;
        this.restoreState = bundle;
        final DiagnosticViewController diagnosticViewController = this;
        LazyThreadSafetyMode lazyThreadSafetyModeDefaultLazyMode = KoinPlatformTools.INSTANCE.defaultLazyMode();
        final Qualifier qualifier = null;
        final Object[] objArr = 0 == true ? 1 : 0;
        this.diagnosticsService = LazyKt.lazy(lazyThreadSafetyModeDefaultLazyMode, (Function0) new Function0<IDiagnosticsService>() { // from class: com.cccis.cccone.views.diagnostic.history.DiagnosticViewController$special$$inlined$inject$default$1
            /* JADX WARN: Type inference failed for: r3v2, types: [com.cccis.cccone.diagnostics.service.IDiagnosticsService, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function0
            public final IDiagnosticsService invoke() {
                Scope rootScope;
                KoinComponent koinComponent = diagnosticViewController;
                Qualifier qualifier2 = qualifier;
                Function0<? extends ParametersHolder> function0 = objArr;
                if (koinComponent instanceof KoinScopeComponent) {
                    rootScope = ((KoinScopeComponent) koinComponent).getScope();
                } else {
                    rootScope = koinComponent.getKoin().getScopeRegistry().getRootScope();
                }
                return rootScope.get(Reflection.getOrCreateKotlinClass(IDiagnosticsService.class), qualifier2, function0);
            }
        });
        this.loadingVC = LoadingViewController.INSTANCE.create(baseActivity, loadingTitle);
        this.viewModel = LazyKt.lazy(new Function0() { // from class: com.cccis.cccone.views.diagnostic.history.DiagnosticViewController$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return DiagnosticViewController.viewModel_delegate$lambda$0(this.f$0);
            }
        });
        this.filtersBefore = CollectionsKt.emptyList();
    }

    private final IDiagnosticsService getDiagnosticsService() {
        return (IDiagnosticsService) this.diagnosticsService.getValue();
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

    public final DiagnosticsCache getDiagnosticsCache() {
        DiagnosticsCache diagnosticsCache = this.diagnosticsCache;
        if (diagnosticsCache != null) {
            return diagnosticsCache;
        }
        Intrinsics.throwUninitializedPropertyAccessException("diagnosticsCache");
        return null;
    }

    public final void setDiagnosticsCache(DiagnosticsCache diagnosticsCache) {
        Intrinsics.checkNotNullParameter(diagnosticsCache, "<set-?>");
        this.diagnosticsCache = diagnosticsCache;
    }

    public final ITimeFormatProvider getTimeFormatProvider() {
        ITimeFormatProvider iTimeFormatProvider = this.timeFormatProvider;
        if (iTimeFormatProvider != null) {
            return iTimeFormatProvider;
        }
        Intrinsics.throwUninitializedPropertyAccessException("timeFormatProvider");
        return null;
    }

    public final void setTimeFormatProvider(ITimeFormatProvider iTimeFormatProvider) {
        Intrinsics.checkNotNullParameter(iTimeFormatProvider, "<set-?>");
        this.timeFormatProvider = iTimeFormatProvider;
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

    /* JADX INFO: Access modifiers changed from: private */
    public final IDiagnosticViewModel getViewModel() {
        return (IDiagnosticViewModel) this.viewModel.getValue();
    }

    static final DiagnosticViewModel viewModel_delegate$lambda$0(DiagnosticViewController diagnosticViewController) {
        return new DiagnosticViewModel(diagnosticViewController.getDiagnosticsService(), diagnosticViewController.getAppViewModel(), diagnosticViewController.getResources(), diagnosticViewController.getDiagnosticsCache(), diagnosticViewController.getConnectivityService(), diagnosticViewController.getTimeFormatProvider());
    }

    @Override // com.cccis.framework.ui.android.ViewController
    protected void run() {
        setupStatusBar();
        setScreenName(ScreenNames.SCREEN_NAME_DIAGNOSTIC);
        initFiltersBottomSheet();
        ((DiagnosticView) this.view).setBitmapProviderFactory(getBitmapProviderFactory());
        ((DiagnosticView) this.view).getSwipeRefreshLayout().setOnRefreshListener(new SwipeRefreshLayout.OnRefreshListener() { // from class: com.cccis.cccone.views.diagnostic.history.DiagnosticViewController$$ExternalSyntheticLambda1
            @Override // androidx.swiperefreshlayout.widget.SwipeRefreshLayout.OnRefreshListener
            public final void onRefresh() {
                this.f$0.refreshData();
            }
        });
        Bundle bundle = this.restoreState;
        if (bundle != null) {
            restoreViewState(bundle);
            this.restoreState = null;
        }
        addViewController(this.loadingVC);
    }

    private final void restoreViewState(Bundle state) {
        final ArrayList parcelableArrayList = state.getParcelableArrayList(SAVED_FILTERS_KEY);
        final boolean z = state.getBoolean(KEYBOARD_VISIBLE_KEY, false);
        ArrayList arrayList = parcelableArrayList;
        if (arrayList != null && !arrayList.isEmpty()) {
            getViewModel().initWithFilters(parcelableArrayList);
        }
        this.isRestoringState = true;
        this.onLoadCallback = new Action() { // from class: com.cccis.cccone.views.diagnostic.history.DiagnosticViewController$$ExternalSyntheticLambda0
            @Override // com.cccis.framework.core.common.objectmodel.Action
            public final void invoke() {
                DiagnosticViewController.restoreViewState$lambda$0(parcelableArrayList, this, z);
            }
        };
    }

    static final void restoreViewState$lambda$0(ArrayList arrayList, DiagnosticViewController diagnosticViewController, boolean z) {
        ArrayList arrayList2 = arrayList;
        if (arrayList2 != null && !arrayList2.isEmpty()) {
            diagnosticViewController.renderFilters();
        }
        if (z) {
            diagnosticViewController.onLaunchFiltersBottomSheet();
        }
    }

    @Override // com.cccis.cccone.app.ui.viewControllers.ActivityViewController, com.cccis.framework.ui.android.ViewController
    protected void onActivated() {
        super.onActivated();
        if (!this.isRestoringState) {
            onResetClicked();
        }
        ((DiagnosticView) this.view).setDelegate(this);
        ((DiagnosticView) this.view).setVisibility(0);
        setupStatusBar();
        loadData$default(this, false, null, this.onLoadCallback, this.isRestoringState, false, 19, null);
        this.isRestoringState = false;
        this.onLoadCallback = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.cccis.cccone.app.ui.viewControllers.ActivityViewController, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (activity instanceof MainActivity) {
            BottomSheetDialog bottomSheetDialog = this.filtersBottomSheet;
            if (bottomSheetDialog == null) {
                Intrinsics.throwUninitializedPropertyAccessException("filtersBottomSheet");
                bottomSheetDialog = null;
            }
            if (bottomSheetDialog.isShowing()) {
                KeyboardManager keyboardManager = this.keyboardManager;
                BottomSheetFiltersView bottomSheetFiltersView = this.filtersView;
                if (bottomSheetFiltersView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("filtersView");
                    bottomSheetFiltersView = null;
                }
                keyboardManager.showKeyboard(bottomSheetFiltersView.getSearchBox());
            }
            BuildersKt__Builders_commonKt.launch$default((CoroutineScope) activity, null, null, new C10511(null), 3, null);
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.diagnostic.history.DiagnosticViewController$onActivityResumed$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: DiagnosticViewController.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.diagnostic.history.DiagnosticViewController$onActivityResumed$1", f = "DiagnosticViewController.kt", i = {}, l = {149}, m = "invokeSuspend", n = {}, nl = {150}, s = {}, v = 2)
    static final class C10511 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        C10511(Continuation<? super C10511> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return DiagnosticViewController.this.new C10511(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C10511) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (DelayKt.delay(1000L, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            DiagnosticViewController.this.isFiltersBottomSheetPaused = false;
            return Unit.INSTANCE;
        }
    }

    @Override // com.cccis.cccone.app.ui.viewControllers.ActivityViewController, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.isFiltersBottomSheetPaused = true;
    }

    @Subscribe
    public final void onLocationBasedDataBeginUpdate(LocationBasedDataBeginUpdateEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (this.isActivated) {
            BuildersKt__Builders_commonKt.launch$default(this, null, null, new C10531(event.getRequest().getRepairFacility().id, null), 3, null);
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.diagnostic.history.DiagnosticViewController$onLocationBasedDataBeginUpdate$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: DiagnosticViewController.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.diagnostic.history.DiagnosticViewController$onLocationBasedDataBeginUpdate$1", f = "DiagnosticViewController.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class C10531 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ int $tempRepairerId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C10531(int i, Continuation<? super C10531> continuation) {
            super(2, continuation);
            this.$tempRepairerId = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return DiagnosticViewController.this.new C10531(this.$tempRepairerId, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C10531) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            DiagnosticViewController.loadData$default(DiagnosticViewController.this, false, Boxing.boxInt(this.$tempRepairerId), null, false, false, 13, null);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.diagnostic.history.DiagnosticViewController$onLocationBasedDataUpdated$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: DiagnosticViewController.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.diagnostic.history.DiagnosticViewController$onLocationBasedDataUpdated$1", f = "DiagnosticViewController.kt", i = {}, l = {Token.TEMPLATE_LITERAL_SUBST}, m = "invokeSuspend", n = {}, nl = {174}, s = {}, v = 2)
    static final class C10541 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ LocationBasedDataUpdatedEvent $event;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C10541(LocationBasedDataUpdatedEvent locationBasedDataUpdatedEvent, Continuation<? super C10541> continuation) {
            super(2, continuation);
            this.$event = locationBasedDataUpdatedEvent;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return DiagnosticViewController.this.new C10541(this.$event, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C10541) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (DelayKt.delay(10L, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            IDrawerController drawerNavigator = DiagnosticViewController.this.getDrawerNavigator();
            if (drawerNavigator != null) {
                drawerNavigator.closeDrawer(GravityCompat.START);
            }
            DiagnosticViewController.this.eventBus.post(new LocationChangedCompleted(this.$event.getRepairFacility(), this.$event.getOldLocationId()));
            return Unit.INSTANCE;
        }
    }

    @Subscribe
    public final void onLocationBasedDataUpdated(LocationBasedDataUpdatedEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        BuildersKt__Builders_commonKt.launch$default(this, null, null, new C10541(event, null), 3, null);
    }

    private final void setupStatusBar() {
        EdgeToEdgeUtil edgeToEdgeUtil = EdgeToEdgeUtil.INSTANCE;
        Activity activity = this.activity;
        Intrinsics.checkNotNullExpressionValue(activity, "activity");
        edgeToEdgeUtil.configureSystemBarsColor(activity, R.color.white, false);
    }

    static /* synthetic */ void loadData$default(DiagnosticViewController diagnosticViewController, boolean z, Integer num, Action action, boolean z2, boolean z3, int i, Object obj) {
        if ((i & 1) != 0) {
            z = true;
        }
        if ((i & 2) != 0) {
            num = null;
        }
        if ((i & 4) != 0) {
            action = null;
        }
        if ((i & 8) != 0) {
            z2 = false;
        }
        if ((i & 16) != 0) {
            z3 = true;
        }
        diagnosticViewController.loadData(z, num, action, z2, z3);
    }

    private final void loadData(boolean isDirty, Integer locationId, Action onLoaded, boolean isRestore, boolean shouldDisplayLoadingPrompt) {
        if (isDirty) {
            if (shouldDisplayLoadingPrompt) {
                this.loadingVC.setTitle(loadingTitle);
                this.loadingVC.show();
            }
            BuildersKt__Builders_commonKt.launch$default(this, null, null, new C10501(locationId, onLoaded, isRestore, null), 3, null);
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.diagnostic.history.DiagnosticViewController$loadData$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: DiagnosticViewController.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.diagnostic.history.DiagnosticViewController$loadData$1", f = "DiagnosticViewController.kt", i = {}, l = {198}, m = "invokeSuspend", n = {}, nl = {199}, s = {}, v = 2)
    static final class C10501 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ boolean $isRestore;
        final /* synthetic */ Integer $locationId;
        final /* synthetic */ Action $onLoaded;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C10501(Integer num, Action action, boolean z, Continuation<? super C10501> continuation) {
            super(2, continuation);
            this.$locationId = num;
            this.$onLoaded = action;
            this.$isRestore = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return DiagnosticViewController.this.new C10501(this.$locationId, this.$onLoaded, this.$isRestore, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C10501) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.label = 1;
                    if (DiagnosticViewController.this.getViewModel().loadScansAsync(this.$locationId, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                LoadingViewController.hide$default(DiagnosticViewController.this.loadingVC, false, null, 3, null);
                DiagnosticViewController.this.initializeScansUI(this.$onLoaded, this.$isRestore);
            } catch (Exception e) {
                LoadingViewController loadingViewController = DiagnosticViewController.this.loadingVC;
                final DiagnosticViewController diagnosticViewController = DiagnosticViewController.this;
                loadingViewController.hide(new Action() { // from class: com.cccis.cccone.views.diagnostic.history.DiagnosticViewController$loadData$1$$ExternalSyntheticLambda0
                    @Override // com.cccis.framework.core.common.objectmodel.Action
                    public final void invoke() {
                        DiagnosticViewController.C10501.invokeSuspend$lambda$0(diagnosticViewController, e);
                    }
                });
            }
            return Unit.INSTANCE;
        }

        static final void invokeSuspend$lambda$0(DiagnosticViewController diagnosticViewController, Exception exc) {
            Exception exc2 = exc;
            diagnosticViewController.appDialog.displayError(exc2, "Unable to load diagnostic scans");
            diagnosticViewController.onLoadDataError(exc2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void refreshData() {
        ((DiagnosticView) this.view).getSwipeRefreshLayout().setRefreshing(false);
        this.loadingVC.setTitle(loadingTitle);
        this.loadingVC.show();
        BuildersKt__Builders_commonKt.launch$default(this, null, null, new C10551(null), 3, null);
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.diagnostic.history.DiagnosticViewController$refreshData$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: DiagnosticViewController.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.diagnostic.history.DiagnosticViewController$refreshData$1", f = "DiagnosticViewController.kt", i = {}, l = {217}, m = "invokeSuspend", n = {}, nl = {218}, s = {}, v = 2)
    static final class C10551 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        C10551(Continuation<? super C10551> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return DiagnosticViewController.this.new C10551(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C10551) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.label = 1;
                    if (IDiagnosticViewModel.loadScansAsync$default(DiagnosticViewController.this.getViewModel(), null, this, 1, null) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                LoadingViewController.hide$default(DiagnosticViewController.this.loadingVC, false, null, 3, null);
                DiagnosticViewController.initializeScansUI$default(DiagnosticViewController.this, null, false, 3, null);
            } catch (Exception e) {
                LoadingViewController loadingViewController = DiagnosticViewController.this.loadingVC;
                final DiagnosticViewController diagnosticViewController = DiagnosticViewController.this;
                loadingViewController.hide(new Action() { // from class: com.cccis.cccone.views.diagnostic.history.DiagnosticViewController$refreshData$1$$ExternalSyntheticLambda0
                    @Override // com.cccis.framework.core.common.objectmodel.Action
                    public final void invoke() {
                        DiagnosticViewController.C10551.invokeSuspend$lambda$0(diagnosticViewController, e);
                    }
                });
            }
            return Unit.INSTANCE;
        }

        static final void invokeSuspend$lambda$0(DiagnosticViewController diagnosticViewController, Exception exc) {
            Exception exc2 = exc;
            diagnosticViewController.appDialog.displayError(exc2, "Unable to load diagnostic scans");
            diagnosticViewController.onLoadDataError(exc2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onLoadDataError(Throwable error) {
        DiagnosticScansView scansView = ((DiagnosticView) this.view).getScansView();
        if (scansView != null) {
            scansView.hideNoResultsView();
        }
        if (ExceptionUtilExtensions.INSTANCE.isUnauthorizedError(error)) {
            return;
        }
        onResetClicked();
        boolean zIsDeviceOfflineNetworkError = ExceptionUtilExtensions.INSTANCE.isDeviceOfflineNetworkError(error);
        ((DiagnosticView) this.view).showNoRecentScans(zIsDeviceOfflineNetworkError, Boolean.valueOf(zIsDeviceOfflineNetworkError));
    }

    static /* synthetic */ void initializeScansUI$default(DiagnosticViewController diagnosticViewController, Action action, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            action = null;
        }
        if ((i & 2) != 0) {
            z = false;
        }
        diagnosticViewController.initializeScansUI(action, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void initializeScansUI(Action onLoaded, boolean isRestore) {
        List<DiagnosticScan> items = getViewModel().getItems();
        Context context = this.context;
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type com.cccis.cccone.views.main.MainActivity");
        BuildersKt__Builders_commonKt.launch$default((MainActivity) context, null, null, new AnonymousClass1(items, this, onLoaded, isRestore, null), 3, null);
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.diagnostic.history.DiagnosticViewController$initializeScansUI$1, reason: invalid class name */
    /* JADX INFO: compiled from: DiagnosticViewController.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.diagnostic.history.DiagnosticViewController$initializeScansUI$1", f = "DiagnosticViewController.kt", i = {}, l = {245}, m = "invokeSuspend", n = {}, nl = {247}, s = {}, v = 2)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ boolean $isRestore;
        final /* synthetic */ List<DiagnosticScan> $items;
        final /* synthetic */ Action $onLoaded;
        int label;
        final /* synthetic */ DiagnosticViewController this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(List<DiagnosticScan> list, DiagnosticViewController diagnosticViewController, Action action, boolean z, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$items = list;
            this.this$0 = diagnosticViewController;
            this.$onLoaded = action;
            this.$isRestore = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$items, this.this$0, this.$onLoaded, this.$isRestore, continuation);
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
                if (DelayKt.delay(1L, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            if (this.$items.isEmpty()) {
                if (!this.$isRestore && this.this$0.getViewModel().getFilterList().isEmpty()) {
                    View view = this.this$0.view;
                    Intrinsics.checkNotNullExpressionValue(view, "access$getView$p$s-855176248(...)");
                    DiagnosticView.showNoRecentScans$default((DiagnosticView) view, false, null, 3, null);
                } else {
                    if (((DiagnosticView) this.this$0.view).getDiagnosticSubtitle().getVisibility() != 0) {
                        ((DiagnosticView) this.this$0.view).showDiagnosticReports(this.this$0);
                    }
                    this.this$0.loadItems(this.$items);
                    DiagnosticScansView scansView = ((DiagnosticView) this.this$0.view).getScansView();
                    if (scansView != null) {
                        scansView.showNoResultsView();
                    }
                    Action action = this.$onLoaded;
                    if (action != null) {
                        action.invoke();
                    }
                }
            } else {
                if (((DiagnosticView) this.this$0.view).getDiagnosticSubtitle().getVisibility() != 0) {
                    ((DiagnosticView) this.this$0.view).showDiagnosticReports(this.this$0);
                }
                this.this$0.loadItems(this.$items);
                Action action2 = this.$onLoaded;
                if (action2 != null) {
                    action2.invoke();
                }
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void loadItems(List<DiagnosticScan> items) {
        this.scansAdapter = new DiagnosticScansAdapter(items, getBitmapProviderFactory(), this);
        DiagnosticScansView scansView = ((DiagnosticView) this.view).getScansView();
        if (scansView != null) {
            scansView.showResultsView();
            scansView.getScansList().setFocusable(false);
            scansView.getScansList().setLayoutManager(new LinearLayoutManager(scansView.getContext()));
            scansView.getScansList().setAdapter(this.scansAdapter);
        }
    }

    private final void initFiltersBottomSheet() {
        Context context = this.context;
        Intrinsics.checkNotNullExpressionValue(context, "context");
        BottomSheetFiltersView bottomSheetFiltersView = new BottomSheetFiltersView(context, null, 0, 6, null);
        bottomSheetFiltersView.hideAssignToMeFilter(getViewModel().isUserTechnician());
        bottomSheetFiltersView.setDelegate(this);
        this.filtersView = bottomSheetFiltersView;
        Context context2 = this.context;
        Intrinsics.checkNotNullExpressionValue(context2, "context");
        CCCBottomSheetDialog cCCBottomSheetDialog = new CCCBottomSheetDialog(context2, R.style.RoundTopBottomSheetDialogTheme);
        BottomSheetFiltersView bottomSheetFiltersView2 = this.filtersView;
        if (bottomSheetFiltersView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("filtersView");
            bottomSheetFiltersView2 = null;
        }
        final CCCBottomSheetDialog cCCBottomSheetDialogInitContentView = cCCBottomSheetDialog.initContentView(bottomSheetFiltersView2);
        cCCBottomSheetDialogInitContentView.setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.cccis.cccone.views.diagnostic.history.DiagnosticViewController$$ExternalSyntheticLambda3
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                DiagnosticViewController.initFiltersBottomSheet$lambda$1$0(this.f$0, cCCBottomSheetDialogInitContentView, dialogInterface);
            }
        });
        cCCBottomSheetDialogInitContentView.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.cccis.cccone.views.diagnostic.history.DiagnosticViewController$$ExternalSyntheticLambda4
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                DiagnosticViewController.initFiltersBottomSheet$lambda$1$1(this.f$0, dialogInterface);
            }
        });
        this.filtersBottomSheet = cCCBottomSheetDialogInitContentView;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initFiltersBottomSheet$lambda$1$0(DiagnosticViewController diagnosticViewController, final CCCBottomSheetDialog cCCBottomSheetDialog, DialogInterface dialogInterface) {
        Intrinsics.checkNotNull(dialogInterface, "null cannot be cast to non-null type com.google.android.material.bottomsheet.BottomSheetDialog");
        View viewFindViewById = ((BottomSheetDialog) dialogInterface).findViewById(com.google.android.material.R.id.design_bottom_sheet);
        if (viewFindViewById != null) {
            BottomSheetBehavior.from(viewFindViewById).setState(3);
            BottomSheetBehavior.from(viewFindViewById).addBottomSheetCallback(new BottomSheetBehavior.BottomSheetCallback() { // from class: com.cccis.cccone.views.diagnostic.history.DiagnosticViewController$initFiltersBottomSheet$2$1$1$1
                @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
                public void onSlide(View bottomSheet, float slideOffset) {
                    Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                }

                @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
                public void onStateChanged(View bottomSheet, int newState) {
                    Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                    if (newState == 1) {
                        cCCBottomSheetDialog.getBehavior().setState(3);
                    }
                }
            });
        }
        diagnosticViewController.isKeyboardShown = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initFiltersBottomSheet$lambda$1$1(DiagnosticViewController diagnosticViewController, DialogInterface dialogInterface) {
        loadData$default(diagnosticViewController, diagnosticViewController.getViewModel().isDirty(diagnosticViewController.filtersBefore), null, null, false, false, 30, null);
        diagnosticViewController.isKeyboardShown = false;
    }

    @Override // com.cccis.cccone.app.ui.viewControllers.ActivityViewController
    protected void onKeyboardHidden() {
        BottomSheetDialog bottomSheetDialog = this.filtersBottomSheet;
        BottomSheetDialog bottomSheetDialog2 = null;
        if (bottomSheetDialog == null) {
            Intrinsics.throwUninitializedPropertyAccessException("filtersBottomSheet");
            bottomSheetDialog = null;
        }
        if (bottomSheetDialog.isShowing() && !this.isFiltersBottomSheetPaused) {
            BottomSheetDialog bottomSheetDialog3 = this.filtersBottomSheet;
            if (bottomSheetDialog3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("filtersBottomSheet");
            } else {
                bottomSheetDialog2 = bottomSheetDialog3;
            }
            bottomSheetDialog2.dismiss();
        }
        this.isKeyboardShown = false;
    }

    @Override // com.cccis.cccone.views.diagnostic.history.DiagnosticView.Delegate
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

    @Override // com.cccis.cccone.views.diagnostic.history.DiagnosticView.Delegate
    public void onLaunchFiltersBottomSheet() {
        BottomSheetFiltersView bottomSheetFiltersView = this.filtersView;
        BottomSheetDialog bottomSheetDialog = null;
        if (bottomSheetFiltersView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("filtersView");
            bottomSheetFiltersView = null;
        }
        bottomSheetFiltersView.updateStates(getViewModel().getFilterList(), getViewModel().getCurrentKeyword());
        BottomSheetFiltersView bottomSheetFiltersView2 = this.filtersView;
        if (bottomSheetFiltersView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("filtersView");
            bottomSheetFiltersView2 = null;
        }
        bottomSheetFiltersView2.getSearchBox().requestFocus();
        BottomSheetDialog bottomSheetDialog2 = this.filtersBottomSheet;
        if (bottomSheetDialog2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("filtersBottomSheet");
        } else {
            bottomSheetDialog = bottomSheetDialog2;
        }
        bottomSheetDialog.show();
        this.filtersBefore = CollectionsKt.toList(getViewModel().getFilterList());
    }

    @Override // com.cccis.cccone.views.diagnostic.history.DiagnosticView.Delegate
    public void onDiagnosticScanSelected(DiagnosticScan scan) {
        Intrinsics.checkNotNullParameter(scan, "scan");
        this.loadingVC.setTitle(loadingTitle);
        this.loadingVC.show();
        BuildersKt__Builders_commonKt.launch$default(this, null, null, new C10521(scan, null), 3, null);
        this.analyticsService.mo11318trackEvent(EventNames.Categories.EVENT_CATEGORY_DIAGNOSTICS, EventNames.EVENT_NAME_DIAGNOSTIC_REPORT_SELECTED, "", (Long) 1L);
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.diagnostic.history.DiagnosticViewController$onDiagnosticScanSelected$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: DiagnosticViewController.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.diagnostic.history.DiagnosticViewController$onDiagnosticScanSelected$1", f = "DiagnosticViewController.kt", i = {}, l = {351}, m = "invokeSuspend", n = {}, nl = {352}, s = {}, v = 2)
    static final class C10521 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ DiagnosticScan $scan;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C10521(DiagnosticScan diagnosticScan, Continuation<? super C10521> continuation) {
            super(2, continuation);
            this.$scan = diagnosticScan;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return DiagnosticViewController.this.new C10521(this.$scan, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C10521) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.label = 1;
                    if (DiagnosticViewController.this.getViewModel().loadScanDetailsAsync(this.$scan, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                LoadingViewController loadingViewController = DiagnosticViewController.this.loadingVC;
                final DiagnosticScan diagnosticScan = this.$scan;
                final DiagnosticViewController diagnosticViewController = DiagnosticViewController.this;
                loadingViewController.hide(new Action() { // from class: com.cccis.cccone.views.diagnostic.history.DiagnosticViewController$onDiagnosticScanSelected$1$$ExternalSyntheticLambda0
                    @Override // com.cccis.framework.core.common.objectmodel.Action
                    public final void invoke() {
                        DiagnosticViewController.C10521.invokeSuspend$lambda$0(diagnosticScan, diagnosticViewController);
                    }
                });
            } catch (Exception e) {
                LoadingViewController loadingViewController2 = DiagnosticViewController.this.loadingVC;
                final DiagnosticViewController diagnosticViewController2 = DiagnosticViewController.this;
                loadingViewController2.hide(new Action() { // from class: com.cccis.cccone.views.diagnostic.history.DiagnosticViewController$onDiagnosticScanSelected$1$$ExternalSyntheticLambda1
                    @Override // com.cccis.framework.core.common.objectmodel.Action
                    public final void invoke() {
                        diagnosticViewController2.appDialog.displayError(e, "Failed to display Diagnostics Report");
                    }
                });
            }
            return Unit.INSTANCE;
        }

        static final void invokeSuspend$lambda$0(DiagnosticScan diagnosticScan, DiagnosticViewController diagnosticViewController) {
            Integer scanId = diagnosticScan.getScanId();
            if (scanId != null) {
                int iIntValue = scanId.intValue();
                Activity activity = diagnosticViewController.activity;
                Intrinsics.checkNotNullExpressionValue(activity, "access$getActivity$p$s-855176248(...)");
                DiagnosticScanReportActivityKt.startScanReportActivity(activity, iIntValue);
            }
        }
    }

    @Override // com.cccis.cccone.views.diagnostic.history.scan.BottomSheetFiltersView.Delegate
    public void onFilterChecked(String text, boolean checked) {
        Intrinsics.checkNotNullParameter(text, "text");
        refreshFilterList(text, checked);
    }

    @Override // com.cccis.cccone.views.diagnostic.history.scan.BottomSheetFiltersView.Delegate
    public void onKeywordEntered(String keyword) {
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        refreshFilterListWithKeyword(keyword);
    }

    @Override // com.cccis.cccone.views.diagnostic.history.scan.BottomSheetFiltersView.Delegate
    public void onResetClicked() {
        ChipGroup filterGroup;
        getViewModel().resetFilters();
        DiagnosticsFilterGroup diagnosticsFilterGroup = ((DiagnosticView) this.view).getDiagnosticsFilterGroup();
        if (diagnosticsFilterGroup != null && (filterGroup = diagnosticsFilterGroup.getFilterGroup()) != null) {
            filterGroup.removeAllViews();
        }
        BottomSheetFiltersView bottomSheetFiltersView = this.filtersView;
        BottomSheetDialog bottomSheetDialog = null;
        if (bottomSheetFiltersView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("filtersView");
            bottomSheetFiltersView = null;
        }
        bottomSheetFiltersView.clearOnCheckedChangeListeners();
        BottomSheetDialog bottomSheetDialog2 = this.filtersBottomSheet;
        if (bottomSheetDialog2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("filtersBottomSheet");
        } else {
            bottomSheetDialog = bottomSheetDialog2;
        }
        bottomSheetDialog.dismiss();
    }

    private final void refreshFilterList(String filterTxt, boolean isChecked) {
        IDiagnosticViewModel viewModel = getViewModel();
        if (isChecked) {
            viewModel.addFilter(filterTxt);
        } else {
            viewModel.removeFilter(filterTxt);
        }
        renderFilters();
        if (isChecked) {
            BottomSheetFiltersView bottomSheetFiltersView = this.filtersView;
            BottomSheetDialog bottomSheetDialog = null;
            if (bottomSheetFiltersView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("filtersView");
                bottomSheetFiltersView = null;
            }
            bottomSheetFiltersView.clearOnCheckedChangeListeners();
            BottomSheetDialog bottomSheetDialog2 = this.filtersBottomSheet;
            if (bottomSheetDialog2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("filtersBottomSheet");
            } else {
                bottomSheetDialog = bottomSheetDialog2;
            }
            bottomSheetDialog.dismiss();
        }
    }

    private final void refreshFilterListWithKeyword(String keyword) {
        String str = "\"" + keyword + "\"";
        if (StringsKt.isBlank(keyword)) {
            getViewModel().updateKeyword("");
        } else {
            getViewModel().updateKeyword(str);
        }
        renderFilters();
        BottomSheetFiltersView bottomSheetFiltersView = this.filtersView;
        BottomSheetDialog bottomSheetDialog = null;
        if (bottomSheetFiltersView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("filtersView");
            bottomSheetFiltersView = null;
        }
        bottomSheetFiltersView.clearOnCheckedChangeListeners();
        BottomSheetDialog bottomSheetDialog2 = this.filtersBottomSheet;
        if (bottomSheetDialog2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("filtersBottomSheet");
        } else {
            bottomSheetDialog = bottomSheetDialog2;
        }
        bottomSheetDialog.dismiss();
    }

    private final void renderFilters() {
        DiagnosticsFilterGroup diagnosticsFilterGroup = ((DiagnosticView) this.view).getDiagnosticsFilterGroup();
        if (diagnosticsFilterGroup != null) {
            diagnosticsFilterGroup.getFilterGroup().removeAllViews();
            diagnosticsFilterGroup.addFilters(getViewModel().getFilterList());
        }
    }

    @Override // com.cccis.cccone.views.diagnostic.history.scan.DiagnosticsFilterGroup.Delegate
    public void onRemoveFromFilterGroup(String txt) {
        Intrinsics.checkNotNullParameter(txt, "txt");
        if (StringsKt.contains$default((CharSequence) txt, (CharSequence) "\"", false, 2, (Object) null)) {
            getViewModel().setCurrentKeyword("");
        }
        getViewModel().removeFilter(txt);
        loadData$default(this, false, null, null, false, false, 31, null);
    }

    @Override // com.cccis.cccone.app.ui.viewControllers.ActivityViewController
    public void onSaveInstanceState(Bundle outBundle) {
        Intrinsics.checkNotNullParameter(outBundle, "outBundle");
        super.onSaveInstanceState(outBundle);
        outBundle.putBoolean(MainLayoutViewController.DIAGNOSTIC_KEY, true);
        outBundle.putBoolean(KEYBOARD_VISIBLE_KEY, this.isKeyboardShown);
        ArrayList<ScanFilter> scanFilters = getViewModel().getScanFilters();
        if (scanFilters.size() > 0) {
            outBundle.putParcelableArrayList(SAVED_FILTERS_KEY, scanFilters);
        }
    }
}
