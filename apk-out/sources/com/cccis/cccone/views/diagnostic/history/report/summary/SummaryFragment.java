package com.cccis.cccone.views.diagnostic.history.report.summary;

import android.content.Context;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ScrollView;
import androidx.cardview.widget.CardView;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.Observable;
import androidx.databinding.ViewDataBinding;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProvider;
import com.cccis.cccone.R;
import com.cccis.cccone.databinding.DiagnosticDetailSummaryOverviewCellBinding;
import com.cccis.cccone.databinding.DiagnosticDetailSummaryRequestDetailsCellBinding;
import com.cccis.cccone.databinding.DiagnosticDetailSummaryScanCellBinding;
import com.cccis.cccone.databinding.DiagnosticDetailSummarySnapshotCellBinding;
import com.cccis.cccone.databinding.DiagnosticDetailSummaryTechCellBinding;
import com.cccis.cccone.databinding.FragmentDiagSummaryBinding;
import com.cccis.cccone.views.diagnostic.history.report.DiagnosticsScanReportListener;
import com.cccis.cccone.views.diagnostic.history.report.summary.overview.DiagnosticsReportSummaryOverviewViewModel;
import com.cccis.cccone.views.diagnostic.history.report.summary.requestDetails.DiagnosticsReportSummaryRequestDetailsViewModel;
import com.cccis.cccone.views.diagnostic.history.report.summary.scanInfo.DiagnosticsReportSummaryScanInfoViewModel;
import com.cccis.cccone.views.diagnostic.history.report.summary.snapshot.DiagnosticsReportSummarySnapShotViewModel;
import com.cccis.cccone.views.diagnostic.history.report.summary.techInfo.DiagnosticsReportSummaryTechViewModel;
import com.cccis.framework.core.android.tools.ScreenUtil;
import com.cccis.framework.core.android.tools.ViewUtil;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_concurrentKt;

/* JADX INFO: compiled from: SummaryFragment.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0011\b\u0007\u0018\u0000 22\u00020\u0001:\u00012B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0015\u001a\u00020\u0016H\u0002J\u0010\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001eH\u0016J$\u0010(\u001a\u00020\u00142\u0006\u0010)\u001a\u00020*2\b\u0010+\u001a\u0004\u0018\u00010,2\b\u0010-\u001a\u0004\u0018\u00010.H\u0016J\u0012\u0010/\u001a\u00020\u001c2\b\u0010-\u001a\u0004\u0018\u00010.H\u0016J\b\u00100\u001a\u00020\u001cH\u0016J\b\u00101\u001a\u00020\u001cH\u0016R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001b\u0010\n\u001a\u00020\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\f\u0010\rR\u0010\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0012R\u001b\u0010\u0015\u001a\u00020\u00178BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010\u000f\u001a\u0004\b\u0018\u0010\u0019R\u0010\u0010\u001f\u001a\u0004\u0018\u00010 X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010!\u001a\u00020 8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\"\u0010#R\u0014\u0010$\u001a\u00020%8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b&\u0010'¨\u00063"}, d2 = {"Lcom/cccis/cccone/views/diagnostic/history/report/summary/SummaryFragment;", "Landroidx/fragment/app/Fragment;", "<init>", "()V", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/cccis/cccone/views/diagnostic/history/report/DiagnosticsScanReportListener;", "getListener", "()Lcom/cccis/cccone/views/diagnostic/history/report/DiagnosticsScanReportListener;", "setListener", "(Lcom/cccis/cccone/views/diagnostic/history/report/DiagnosticsScanReportListener;)V", "vmFactory", "Lcom/cccis/cccone/views/diagnostic/history/report/summary/DiagnosticsScanReportSummaryViewModel$Factory;", "getVmFactory", "()Lcom/cccis/cccone/views/diagnostic/history/report/summary/DiagnosticsScanReportSummaryViewModel$Factory;", "vmFactory$delegate", "Lkotlin/Lazy;", "propertyChangedCallback", "com/cccis/cccone/views/diagnostic/history/report/summary/SummaryFragment$propertyChangedCallback$1", "Lcom/cccis/cccone/views/diagnostic/history/report/summary/SummaryFragment$propertyChangedCallback$1;", "getChildViewForViewModel", "Landroid/view/View;", "viewModel", "Lcom/cccis/cccone/views/diagnostic/history/report/summary/DiagnosticExpandableCardViewModel;", "Lcom/cccis/cccone/views/diagnostic/history/report/summary/DiagnosticsScanReportSummaryViewModel;", "getViewModel", "()Lcom/cccis/cccone/views/diagnostic/history/report/summary/DiagnosticsScanReportSummaryViewModel;", "viewModel$delegate", "onAttach", "", "context", "Landroid/content/Context;", "_viewBinding", "Lcom/cccis/cccone/databinding/FragmentDiagSummaryBinding;", "viewBinding", "getViewBinding", "()Lcom/cccis/cccone/databinding/FragmentDiagSummaryBinding;", "scrollView", "Landroid/widget/ScrollView;", "getScrollView", "()Landroid/widget/ScrollView;", "onCreateView", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onActivityCreated", "onDetach", "onDestroyView", "Companion", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class SummaryFragment extends Fragment {
    private FragmentDiagSummaryBinding _viewBinding;
    private DiagnosticsScanReportListener listener;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: vmFactory$delegate, reason: from kotlin metadata */
    private final Lazy vmFactory = LazyKt.lazy(new Function0() { // from class: com.cccis.cccone.views.diagnostic.history.report.summary.SummaryFragment$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return SummaryFragment.vmFactory_delegate$lambda$0(this.f$0);
        }
    });
    private final SummaryFragment$propertyChangedCallback$1 propertyChangedCallback = new Observable.OnPropertyChangedCallback() { // from class: com.cccis.cccone.views.diagnostic.history.report.summary.SummaryFragment$propertyChangedCallback$1
        @Override // androidx.databinding.Observable.OnPropertyChangedCallback
        public void onPropertyChanged(Observable sender, int propertyId) {
            final View childViewForViewModel;
            if (propertyId == 16) {
                DiagnosticExpandableCardViewModel diagnosticExpandableCardViewModel = sender instanceof DiagnosticExpandableCardViewModel ? (DiagnosticExpandableCardViewModel) sender : null;
                if (diagnosticExpandableCardViewModel == null || !diagnosticExpandableCardViewModel.getIsExpanded() || (childViewForViewModel = this.this$0.getChildViewForViewModel((DiagnosticExpandableCardViewModel) sender)) == null) {
                    return;
                }
                final SummaryFragment summaryFragment = this.this$0;
                summaryFragment.getScrollView().postDelayed(new Runnable() { // from class: com.cccis.cccone.views.diagnostic.history.report.summary.SummaryFragment$propertyChangedCallback$1$onPropertyChanged$lambda$0$$inlined$postDelayed$1
                    @Override // java.lang.Runnable
                    public final void run() {
                        Rect rect = new Rect();
                        int iConvertDipToPixel = (int) ScreenUtil.convertDipToPixel(summaryFragment.requireContext(), 10.0f);
                        childViewForViewModel.getDrawingRect(rect);
                        summaryFragment.getScrollView().offsetDescendantRectToMyCoords(childViewForViewModel, rect);
                        if (rect.top + rect.height() > summaryFragment.getScrollView().getHeight() + summaryFragment.getScrollView().getScrollY()) {
                            summaryFragment.getScrollView().smoothScrollTo(0, ((rect.top + rect.height()) + iConvertDipToPixel) - summaryFragment.getScrollView().getHeight());
                        }
                    }
                }, 100L);
            }
        }
    };

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    private final Lazy viewModel = LazyKt.lazy(new Function0() { // from class: com.cccis.cccone.views.diagnostic.history.report.summary.SummaryFragment$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return SummaryFragment.viewModel_delegate$lambda$0(this.f$0);
        }
    });

    public final DiagnosticsScanReportListener getListener() {
        return this.listener;
    }

    public final void setListener(DiagnosticsScanReportListener diagnosticsScanReportListener) {
        this.listener = diagnosticsScanReportListener;
    }

    private final DiagnosticsScanReportSummaryViewModel.Factory getVmFactory() {
        return (DiagnosticsScanReportSummaryViewModel.Factory) this.vmFactory.getValue();
    }

    static final DiagnosticsScanReportSummaryViewModel.Factory vmFactory_delegate$lambda$0(SummaryFragment summaryFragment) {
        return (DiagnosticsScanReportSummaryViewModel.Factory) BuildersKt__Builders_concurrentKt.runBlockingK$default(null, new SummaryFragment$vmFactory$2$1(summaryFragment, null), 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final View getChildViewForViewModel(DiagnosticExpandableCardViewModel viewModel) {
        List<View> subViewByClass = ViewUtil.getSubViewByClass(getScrollView(), CardView.class);
        Intrinsics.checkNotNullExpressionValue(subViewByClass, "getSubViewByClass(...)");
        for (View view : subViewByClass) {
            ViewDataBinding binding = DataBindingUtil.getBinding(view);
            if (((binding instanceof DiagnosticDetailSummaryOverviewCellBinding) && (viewModel instanceof DiagnosticsReportSummaryOverviewViewModel)) || (((binding instanceof DiagnosticDetailSummaryScanCellBinding) && (viewModel instanceof DiagnosticsReportSummaryScanInfoViewModel)) || (((binding instanceof DiagnosticDetailSummaryTechCellBinding) && (viewModel instanceof DiagnosticsReportSummaryTechViewModel)) || (((binding instanceof DiagnosticDetailSummaryRequestDetailsCellBinding) && (viewModel instanceof DiagnosticsReportSummaryRequestDetailsViewModel)) || ((binding instanceof DiagnosticDetailSummarySnapshotCellBinding) && (viewModel instanceof DiagnosticsReportSummarySnapShotViewModel)))))) {
                return view;
            }
        }
        return null;
    }

    private final DiagnosticsScanReportSummaryViewModel getViewModel() {
        return (DiagnosticsScanReportSummaryViewModel) this.viewModel.getValue();
    }

    static final DiagnosticsScanReportSummaryViewModel viewModel_delegate$lambda$0(SummaryFragment summaryFragment) {
        FragmentActivity fragmentActivityRequireActivity = summaryFragment.requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        DiagnosticsScanReportSummaryViewModel diagnosticsScanReportSummaryViewModel = (DiagnosticsScanReportSummaryViewModel) new ViewModelProvider(fragmentActivityRequireActivity, summaryFragment.getVmFactory()).get(DiagnosticsScanReportSummaryViewModel.class);
        diagnosticsScanReportSummaryViewModel.getOverviewViewModel().addOnPropertyChangedCallback(summaryFragment.propertyChangedCallback);
        diagnosticsScanReportSummaryViewModel.getRequestDetailsViewModel().addOnPropertyChangedCallback(summaryFragment.propertyChangedCallback);
        diagnosticsScanReportSummaryViewModel.getScanViewModel().addOnPropertyChangedCallback(summaryFragment.propertyChangedCallback);
        diagnosticsScanReportSummaryViewModel.getSnapShotViewModel().addOnPropertyChangedCallback(summaryFragment.propertyChangedCallback);
        diagnosticsScanReportSummaryViewModel.getTechViewModel().addOnPropertyChangedCallback(summaryFragment.propertyChangedCallback);
        return diagnosticsScanReportSummaryViewModel;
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

    private final FragmentDiagSummaryBinding getViewBinding() {
        FragmentDiagSummaryBinding fragmentDiagSummaryBinding = this._viewBinding;
        Intrinsics.checkNotNull(fragmentDiagSummaryBinding);
        return fragmentDiagSummaryBinding;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ScrollView getScrollView() {
        ScrollView scrollView = getViewBinding().scrollView;
        Intrinsics.checkNotNullExpressionValue(scrollView, "scrollView");
        return scrollView;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        this._viewBinding = (FragmentDiagSummaryBinding) DataBindingUtil.inflate(inflater, R.layout.fragment_diag_summary, container, false);
        View root = getViewBinding().getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        getViewBinding().setViewModel(getViewModel());
        getViewBinding().setListener(this.listener);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDetach() {
        this.listener = null;
        super.onDetach();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this._viewBinding = null;
    }

    /* JADX INFO: compiled from: SummaryFragment.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005¨\u0006\u0006"}, d2 = {"Lcom/cccis/cccone/views/diagnostic/history/report/summary/SummaryFragment$Companion;", "", "<init>", "()V", "newInstance", "Lcom/cccis/cccone/views/diagnostic/history/report/summary/SummaryFragment;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final SummaryFragment newInstance() {
            return new SummaryFragment();
        }
    }
}
