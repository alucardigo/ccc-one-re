package com.cccis.cccone.views.diagnostic.history.report;

import android.content.Context;
import android.content.Intent;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.RecyclerView;
import com.cccis.cccone.R;
import com.cccis.cccone.app.AppViewModel;
import com.cccis.cccone.constants.EventNames;
import com.cccis.cccone.databinding.FragmentDiagCodesBinding;
import com.cccis.cccone.domainObjects.rfcloud.vehicle.Vehicle;
import com.cccis.cccone.p002domainobjects.Vehicle_ExtKt;
import com.cccis.cccone.services.clientFeature.IClientFeatureService;
import com.cccis.cccone.services.referenceData.ReferenceDataService;
import com.cccis.cccone.views.diagnostic.DiagnosticsRepairMethodsValidator;
import com.cccis.cccone.views.repairMethods.IRepairMethodsService;
import com.cccis.cccone.views.repairMethods.RepairMethodsActivityKt;
import com.cccis.framework.core.common.analytics.IAnalyticsService;
import com.cccis.framework.core.common.api.Tracer;
import com.cccis.framework.ui.widget.CCCSnapLinearLayoutManager;
import com.google.android.gms.analytics.ecommerce.Promotion;
import com.google.android.gms.common.internal.ImagesContract;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.firebase.analytics.FirebaseAnalytics;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_concurrentKt;

/* JADX INFO: compiled from: CodesFragment.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000´\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0007\u0018\u0000 g2\u00020\u00012\u00020\u0002:\u0001gB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010G\u001a\u00020H2\u0006\u0010I\u001a\u00020JH\u0016J&\u0010K\u001a\u0004\u0018\u00010L2\u0006\u0010M\u001a\u00020N2\b\u0010O\u001a\u0004\u0018\u00010P2\b\u0010Q\u001a\u0004\u0018\u00010RH\u0016J\u0012\u0010S\u001a\u00020H2\b\u0010Q\u001a\u0004\u0018\u00010RH\u0016J\b\u0010T\u001a\u00020HH\u0016J\b\u0010U\u001a\u00020HH\u0016J\u0010\u0010V\u001a\u00020H2\u0006\u0010W\u001a\u00020XH\u0016J\u0018\u0010Y\u001a\u00020H2\u0006\u0010W\u001a\u00020X2\u0006\u0010Z\u001a\u00020[H\u0002J\u0010\u0010\\\u001a\u00020H2\u0006\u0010]\u001a\u00020LH\u0002J\"\u0010^\u001a\u00020H2\b\u0010_\u001a\u0004\u0018\u00010`2\u0006\u0010a\u001a\u00020b2\u0006\u0010c\u001a\u00020bH\u0016J\u000e\u0010d\u001a\u00020H2\u0006\u0010e\u001a\u00020bJ\b\u0010f\u001a\u00020HH\u0016R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\u00020\u00068BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u000b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u000f8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u001e\u0010\u0012\u001a\u00020\u00138\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001e\u0010\u0018\u001a\u00020\u00198\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u001e\u0010\u001e\u001a\u00020\u001f8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u001e\u0010$\u001a\u00020%8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\u001e\u0010*\u001a\u00020+8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R\u001b\u00100\u001a\u0002018BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b4\u00105\u001a\u0004\b2\u00103R\u001b\u00106\u001a\u0002078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b:\u00105\u001a\u0004\b8\u00109R\u001c\u0010;\u001a\u0004\u0018\u00010<X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R\u001c\u0010A\u001a\u0004\u0018\u00010BX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bC\u0010D\"\u0004\bE\u0010F¨\u0006h"}, d2 = {"Lcom/cccis/cccone/views/diagnostic/history/report/CodesFragment;", "Landroidx/fragment/app/Fragment;", "Lcom/cccis/cccone/views/diagnostic/history/report/CodesAdapter$CodesTabListener;", "<init>", "()V", "_binding", "Lcom/cccis/cccone/databinding/FragmentDiagCodesBinding;", "binding", "getBinding", "()Lcom/cccis/cccone/databinding/FragmentDiagCodesBinding;", "listCodes", "Landroidx/recyclerview/widget/RecyclerView;", "getListCodes", "()Landroidx/recyclerview/widget/RecyclerView;", "noDtcCodesView", "Landroid/widget/LinearLayout;", "getNoDtcCodesView", "()Landroid/widget/LinearLayout;", "analyticsService", "Lcom/cccis/framework/core/common/analytics/IAnalyticsService;", "getAnalyticsService", "()Lcom/cccis/framework/core/common/analytics/IAnalyticsService;", "setAnalyticsService", "(Lcom/cccis/framework/core/common/analytics/IAnalyticsService;)V", "clientFeatureService", "Lcom/cccis/cccone/services/clientFeature/IClientFeatureService;", "getClientFeatureService", "()Lcom/cccis/cccone/services/clientFeature/IClientFeatureService;", "setClientFeatureService", "(Lcom/cccis/cccone/services/clientFeature/IClientFeatureService;)V", "appViewModel", "Lcom/cccis/cccone/app/AppViewModel;", "getAppViewModel", "()Lcom/cccis/cccone/app/AppViewModel;", "setAppViewModel", "(Lcom/cccis/cccone/app/AppViewModel;)V", "repairMethodsService", "Lcom/cccis/cccone/views/repairMethods/IRepairMethodsService;", "getRepairMethodsService", "()Lcom/cccis/cccone/views/repairMethods/IRepairMethodsService;", "setRepairMethodsService", "(Lcom/cccis/cccone/views/repairMethods/IRepairMethodsService;)V", "referenceDataService", "Lcom/cccis/cccone/services/referenceData/ReferenceDataService;", "getReferenceDataService", "()Lcom/cccis/cccone/services/referenceData/ReferenceDataService;", "setReferenceDataService", "(Lcom/cccis/cccone/services/referenceData/ReferenceDataService;)V", "vmFactory", "Lcom/cccis/cccone/views/diagnostic/history/report/DiagnosticsCodesViewModelFactory;", "getVmFactory", "()Lcom/cccis/cccone/views/diagnostic/history/report/DiagnosticsCodesViewModelFactory;", "vmFactory$delegate", "Lkotlin/Lazy;", "viewModel", "Lcom/cccis/cccone/views/diagnostic/history/report/DiagnosticsScanReportCodesViewModel;", "getViewModel", "()Lcom/cccis/cccone/views/diagnostic/history/report/DiagnosticsScanReportCodesViewModel;", "viewModel$delegate", "adapter", "Lcom/cccis/cccone/views/diagnostic/history/report/CodesAdapter;", "getAdapter", "()Lcom/cccis/cccone/views/diagnostic/history/report/CodesAdapter;", "setAdapter", "(Lcom/cccis/cccone/views/diagnostic/history/report/CodesAdapter;)V", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/cccis/cccone/views/diagnostic/history/report/DiagnosticsScanReportListener;", "getListener", "()Lcom/cccis/cccone/views/diagnostic/history/report/DiagnosticsScanReportListener;", "setListener", "(Lcom/cccis/cccone/views/diagnostic/history/report/DiagnosticsScanReportListener;)V", "onAttach", "", "context", "Landroid/content/Context;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onActivityCreated", "onResume", "onDetach", "onExpandClicked", FirebaseAnalytics.Param.INDEX, "", "scrollToBottomOfView", "firstTimeExpanded", "", "scrollToBottomOfViewImpl", Promotion.ACTION_VIEW, "onDTCLinkClicked", "vehicle", "Lcom/cccis/cccone/domainObjects/rfcloud/vehicle/Vehicle;", "code", "", ImagesContract.URL, "scrollToSelectedModule", "moduleName", "onDestroyView", "Companion", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class CodesFragment extends Fragment implements CodesAdapter.CodesTabListener {
    private FragmentDiagCodesBinding _binding;
    private CodesAdapter adapter;

    @Inject
    public IAnalyticsService analyticsService;

    @Inject
    public AppViewModel appViewModel;

    @Inject
    public IClientFeatureService clientFeatureService;
    private DiagnosticsScanReportListener listener;

    @Inject
    public ReferenceDataService referenceDataService;

    @Inject
    public IRepairMethodsService repairMethodsService;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: vmFactory$delegate, reason: from kotlin metadata */
    private final Lazy vmFactory = LazyKt.lazy(new Function0() { // from class: com.cccis.cccone.views.diagnostic.history.report.CodesFragment$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return CodesFragment.vmFactory_delegate$lambda$0(this.f$0);
        }
    });

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    private final Lazy viewModel = LazyKt.lazy(new Function0() { // from class: com.cccis.cccone.views.diagnostic.history.report.CodesFragment$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return CodesFragment.viewModel_delegate$lambda$0(this.f$0);
        }
    });

    private final FragmentDiagCodesBinding getBinding() {
        FragmentDiagCodesBinding fragmentDiagCodesBinding = this._binding;
        Intrinsics.checkNotNull(fragmentDiagCodesBinding);
        return fragmentDiagCodesBinding;
    }

    private final RecyclerView getListCodes() {
        RecyclerView listCodes = getBinding().listCodes;
        Intrinsics.checkNotNullExpressionValue(listCodes, "listCodes");
        return listCodes;
    }

    private final LinearLayout getNoDtcCodesView() {
        LinearLayout noDtcCodesView = getBinding().noDtcCodesView;
        Intrinsics.checkNotNullExpressionValue(noDtcCodesView, "noDtcCodesView");
        return noDtcCodesView;
    }

    public final IAnalyticsService getAnalyticsService() {
        IAnalyticsService iAnalyticsService = this.analyticsService;
        if (iAnalyticsService != null) {
            return iAnalyticsService;
        }
        Intrinsics.throwUninitializedPropertyAccessException("analyticsService");
        return null;
    }

    public final void setAnalyticsService(IAnalyticsService iAnalyticsService) {
        Intrinsics.checkNotNullParameter(iAnalyticsService, "<set-?>");
        this.analyticsService = iAnalyticsService;
    }

    public final IClientFeatureService getClientFeatureService() {
        IClientFeatureService iClientFeatureService = this.clientFeatureService;
        if (iClientFeatureService != null) {
            return iClientFeatureService;
        }
        Intrinsics.throwUninitializedPropertyAccessException("clientFeatureService");
        return null;
    }

    public final void setClientFeatureService(IClientFeatureService iClientFeatureService) {
        Intrinsics.checkNotNullParameter(iClientFeatureService, "<set-?>");
        this.clientFeatureService = iClientFeatureService;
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

    public final IRepairMethodsService getRepairMethodsService() {
        IRepairMethodsService iRepairMethodsService = this.repairMethodsService;
        if (iRepairMethodsService != null) {
            return iRepairMethodsService;
        }
        Intrinsics.throwUninitializedPropertyAccessException("repairMethodsService");
        return null;
    }

    public final void setRepairMethodsService(IRepairMethodsService iRepairMethodsService) {
        Intrinsics.checkNotNullParameter(iRepairMethodsService, "<set-?>");
        this.repairMethodsService = iRepairMethodsService;
    }

    public final ReferenceDataService getReferenceDataService() {
        ReferenceDataService referenceDataService = this.referenceDataService;
        if (referenceDataService != null) {
            return referenceDataService;
        }
        Intrinsics.throwUninitializedPropertyAccessException("referenceDataService");
        return null;
    }

    public final void setReferenceDataService(ReferenceDataService referenceDataService) {
        Intrinsics.checkNotNullParameter(referenceDataService, "<set-?>");
        this.referenceDataService = referenceDataService;
    }

    private final DiagnosticsCodesViewModelFactory getVmFactory() {
        return (DiagnosticsCodesViewModelFactory) this.vmFactory.getValue();
    }

    static final DiagnosticsCodesViewModelFactory vmFactory_delegate$lambda$0(CodesFragment codesFragment) {
        return (DiagnosticsCodesViewModelFactory) BuildersKt__Builders_concurrentKt.runBlockingK$default(null, new CodesFragment$vmFactory$2$1(codesFragment, null), 1, null);
    }

    private final DiagnosticsScanReportCodesViewModel getViewModel() {
        return (DiagnosticsScanReportCodesViewModel) this.viewModel.getValue();
    }

    static final DiagnosticsScanReportCodesViewModel viewModel_delegate$lambda$0(CodesFragment codesFragment) {
        FragmentActivity fragmentActivityRequireActivity = codesFragment.requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        return (DiagnosticsScanReportCodesViewModel) new ViewModelProvider(fragmentActivityRequireActivity, codesFragment.getVmFactory()).get(DiagnosticsScanReportCodesViewModel.class);
    }

    public final CodesAdapter getAdapter() {
        return this.adapter;
    }

    public final void setAdapter(CodesAdapter codesAdapter) {
        this.adapter = codesAdapter;
    }

    public final DiagnosticsScanReportListener getListener() {
        return this.listener;
    }

    public final void setListener(DiagnosticsScanReportListener diagnosticsScanReportListener) {
        this.listener = diagnosticsScanReportListener;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        if (context instanceof DiagnosticsScanReportListener) {
            this.listener = (DiagnosticsScanReportListener) context;
            return;
        }
        throw new IllegalArgumentException(context + " must implement DiagnosticsScanReportListener");
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewInflate = inflater.inflate(R.layout.fragment_diag_codes, container, false);
        this._binding = FragmentDiagCodesBinding.bind(viewInflate);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        this.adapter = new CodesAdapter(getViewModel(), this, fragmentActivityRequireActivity);
        RecyclerView listCodes = getListCodes();
        Context context = listCodes.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        listCodes.setLayoutManager(new CCCSnapLinearLayoutManager(context, 0, 0, false, 14, null));
        listCodes.setAdapter(this.adapter);
        getListCodes().addOnChildAttachStateChangeListener(new RecyclerView.OnChildAttachStateChangeListener() { // from class: com.cccis.cccone.views.diagnostic.history.report.CodesFragment.onActivityCreated.2
            @Override // androidx.recyclerview.widget.RecyclerView.OnChildAttachStateChangeListener
            public void onChildViewDetachedFromWindow(View view) {
                Intrinsics.checkNotNullParameter(view, "view");
            }

            @Override // androidx.recyclerview.widget.RecyclerView.OnChildAttachStateChangeListener
            public void onChildViewAttachedToWindow(View view) {
                Intrinsics.checkNotNullParameter(view, "view");
                if (view instanceof DiagnosticsCodeCellView) {
                    ((DiagnosticsCodeCellView) view).checkEllipsized();
                }
            }
        });
        if (getViewModel().getShouldDisplayEmptyState()) {
            getNoDtcCodesView().setVisibility(0);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        CodesAdapter codesAdapter = this.adapter;
        if (codesAdapter != null) {
            codesAdapter.notifyDataSetChanged();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onDetach() {
        this.listener = null;
        super.onDetach();
    }

    @Override // com.cccis.cccone.views.diagnostic.history.report.CodesAdapter.CodesTabListener
    public void onExpandClicked(int index) {
        DTCViewModel dTCViewModel = getViewModel().getDtcViewModels().get(index);
        Boolean savedExpandedState = dTCViewModel.getSavedExpandedState();
        CodesAdapter codesAdapter = this.adapter;
        if (codesAdapter != null) {
            codesAdapter.updateExpandState(index);
        }
        if (dTCViewModel.getExpanded()) {
            scrollToBottomOfView(index, savedExpandedState == null);
        }
    }

    private final void scrollToBottomOfView(final int index, final boolean firstTimeExpanded) {
        CodesFragmentKt.postOnLayout(getListCodes(), new Function0() { // from class: com.cccis.cccone.views.diagnostic.history.report.CodesFragment$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return CodesFragment.scrollToBottomOfView$lambda$0(this.f$0, index, firstTimeExpanded);
            }
        });
    }

    static final Unit scrollToBottomOfView$lambda$0(final CodesFragment codesFragment, final int i, final boolean z) {
        codesFragment.getListCodes().postOnAnimation(new Runnable() { // from class: com.cccis.cccone.views.diagnostic.history.report.CodesFragment$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                CodesFragment.scrollToBottomOfView$lambda$0$0(this.f$0, i, z);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void scrollToBottomOfView$lambda$0$0(final CodesFragment codesFragment, int i, boolean z) {
        final View childAt = codesFragment.getListCodes().getChildAt(i);
        if (childAt != null) {
            codesFragment.scrollToBottomOfViewImpl(childAt);
            if (z) {
                codesFragment.getListCodes().postOnAnimation(new Runnable() { // from class: com.cccis.cccone.views.diagnostic.history.report.CodesFragment$$ExternalSyntheticLambda3
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.scrollToBottomOfViewImpl(childAt);
                    }
                });
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void scrollToBottomOfViewImpl(View view) {
        Rect rect = new Rect();
        view.getDrawingRect(rect);
        getListCodes().offsetDescendantRectToMyCoords(view, rect);
        if (rect.top + rect.height() > getListCodes().getHeight() + getListCodes().getScrollY()) {
            getListCodes().smoothScrollBy(0, ((rect.top + rect.height()) - getListCodes().getHeight()) - getListCodes().getScrollY());
        }
    }

    @Override // com.cccis.cccone.views.diagnostic.history.report.CodesAdapter.CodesTabListener
    public void onDTCLinkClicked(Vehicle vehicle, String code, String url) {
        Intrinsics.checkNotNullParameter(code, "code");
        Intrinsics.checkNotNullParameter(url, "url");
        final com.cccis.cccone.p002domainobjects.Vehicle vehicleFromSharedVehicle = Vehicle_ExtKt.fromSharedVehicle(new com.cccis.cccone.p002domainobjects.Vehicle(), vehicle);
        if (getRepairMethodsService().isFeatureEnabled(vehicleFromSharedVehicle, getAppViewModel().hasRepairMethodsFeature(), getClientFeatureService(), new Function1() { // from class: com.cccis.cccone.views.diagnostic.history.report.CodesFragment$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(new DiagnosticsRepairMethodsValidator(this.f$0.getReferenceDataService()).validate(vehicleFromSharedVehicle));
            }
        })) {
            getAnalyticsService().mo11317trackEvent(EventNames.Categories.EVENT_CATEGORY_REPAIR_METHODS, EventNames.EVENT_NAME_REPAIR_METHODS_START, "Diag Dash");
            String str = code + " DTC";
            Tracer.traceInfo("launch RepairMethods from " + CodesFragment.class.getName(), new Object[0]);
            Context context = getContext();
            if (context != null) {
                Intrinsics.checkNotNull(vehicle);
                String cccRefID = vehicle.getCccRefID();
                String str2 = cccRefID == null ? "" : cccRefID;
                String vin = vehicle.getVin();
                Intrinsics.checkNotNull(vin);
                Integer year = vehicle.getYear();
                int iIntValue = year != null ? year.intValue() : 0;
                String makeCode = vehicle.getMakeCode();
                Intrinsics.checkNotNull(makeCode);
                RepairMethodsActivityKt.startRepairMethodsActivity(context, str2, vin, iIntValue, makeCode, vehicle.getModelName(), vehicle.getEngineName(), 0L, str);
                return;
            }
            return;
        }
        Context context2 = getContext();
        if (context2 != null) {
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.setData(Uri.parse(url));
            context2.startActivity(intent);
        }
        getAnalyticsService().mo11318trackEvent(EventNames.Categories.EVENT_CATEGORY_DIAGNOSTICS, EventNames.EVENT_NAME_DIAGNOSTIC_DTC_LINK_SELECTED, "", (Long) 1L);
    }

    public final void scrollToSelectedModule(String moduleName) {
        Intrinsics.checkNotNullParameter(moduleName, "moduleName");
        getListCodes().smoothScrollToPosition(getViewModel().indexOfModuleName(moduleName));
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this._binding = null;
    }

    /* JADX INFO: compiled from: CodesFragment.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005¨\u0006\u0006"}, d2 = {"Lcom/cccis/cccone/views/diagnostic/history/report/CodesFragment$Companion;", "", "<init>", "()V", "newInstance", "Lcom/cccis/cccone/views/diagnostic/history/report/CodesFragment;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final CodesFragment newInstance() {
            return new CodesFragment();
        }
    }
}
