package com.cccis.cccone.views.diagnostic.history.report;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.cccis.cccone.R;
import com.cccis.cccone.databinding.FragmentDiagModulesBinding;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_concurrentKt;

/* JADX INFO: compiled from: ModulesFragment.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u0000 42\u00020\u00012\u00020\u0002:\u00014B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020$H\u0016J$\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020(2\b\u0010)\u001a\u0004\u0018\u00010*2\b\u0010+\u001a\u0004\u0018\u00010,H\u0016J\u0012\u0010-\u001a\u00020\"2\b\u0010+\u001a\u0004\u0018\u00010,H\u0016J\b\u0010.\u001a\u00020\"H\u0016J\b\u0010/\u001a\u00020\"H\u0016J\u0010\u00100\u001a\u00020\"2\u0006\u00101\u001a\u000202H\u0016J\b\u00103\u001a\u00020\"H\u0016R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\u00020\u00068BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u001b\u0010\n\u001a\u00020\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\f\u0010\rR\u001b\u0010\u0010\u001a\u00020\u00118BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u000f\u001a\u0004\b\u0012\u0010\u0013R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001c\u0010\u001b\u001a\u0004\u0018\u00010\u001cX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 ¨\u00065"}, d2 = {"Lcom/cccis/cccone/views/diagnostic/history/report/ModulesFragment;", "Landroidx/fragment/app/Fragment;", "Lcom/cccis/cccone/views/diagnostic/history/report/ModulesAdapter$ModulesTabListener;", "<init>", "()V", "_binding", "Lcom/cccis/cccone/databinding/FragmentDiagModulesBinding;", "binding", "getBinding", "()Lcom/cccis/cccone/databinding/FragmentDiagModulesBinding;", "vmFactory", "Lcom/cccis/cccone/views/diagnostic/history/report/DiagnosticsModulesViewModelFactory;", "getVmFactory", "()Lcom/cccis/cccone/views/diagnostic/history/report/DiagnosticsModulesViewModelFactory;", "vmFactory$delegate", "Lkotlin/Lazy;", "viewModel", "Lcom/cccis/cccone/views/diagnostic/history/report/DiagnosticsScanReportModulesViewModel;", "getViewModel", "()Lcom/cccis/cccone/views/diagnostic/history/report/DiagnosticsScanReportModulesViewModel;", "viewModel$delegate", "adapter", "Lcom/cccis/cccone/views/diagnostic/history/report/ModulesAdapter;", "getAdapter", "()Lcom/cccis/cccone/views/diagnostic/history/report/ModulesAdapter;", "setAdapter", "(Lcom/cccis/cccone/views/diagnostic/history/report/ModulesAdapter;)V", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/cccis/cccone/views/diagnostic/history/report/DiagnosticsScanReportListener;", "getListener", "()Lcom/cccis/cccone/views/diagnostic/history/report/DiagnosticsScanReportListener;", "setListener", "(Lcom/cccis/cccone/views/diagnostic/history/report/DiagnosticsScanReportListener;)V", "onAttach", "", "context", "Landroid/content/Context;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onActivityCreated", "onDetach", "onExpandClicked", "onModuleWithDtcClicked", "moduleName", "", "onDestroyView", "Companion", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ModulesFragment extends Fragment implements ModulesAdapter.ModulesTabListener {
    private FragmentDiagModulesBinding _binding;
    private ModulesAdapter adapter;
    private DiagnosticsScanReportListener listener;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: vmFactory$delegate, reason: from kotlin metadata */
    private final Lazy vmFactory = LazyKt.lazy(new Function0() { // from class: com.cccis.cccone.views.diagnostic.history.report.ModulesFragment$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return ModulesFragment.vmFactory_delegate$lambda$0(this.f$0);
        }
    });

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    private final Lazy viewModel = LazyKt.lazy(new Function0() { // from class: com.cccis.cccone.views.diagnostic.history.report.ModulesFragment$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return ModulesFragment.viewModel_delegate$lambda$0(this.f$0);
        }
    });

    private final FragmentDiagModulesBinding getBinding() {
        FragmentDiagModulesBinding fragmentDiagModulesBinding = this._binding;
        Intrinsics.checkNotNull(fragmentDiagModulesBinding);
        return fragmentDiagModulesBinding;
    }

    private final DiagnosticsModulesViewModelFactory getVmFactory() {
        return (DiagnosticsModulesViewModelFactory) this.vmFactory.getValue();
    }

    static final DiagnosticsModulesViewModelFactory vmFactory_delegate$lambda$0(ModulesFragment modulesFragment) {
        return (DiagnosticsModulesViewModelFactory) BuildersKt__Builders_concurrentKt.runBlockingK$default(null, new ModulesFragment$vmFactory$2$1(modulesFragment, null), 1, null);
    }

    private final DiagnosticsScanReportModulesViewModel getViewModel() {
        return (DiagnosticsScanReportModulesViewModel) this.viewModel.getValue();
    }

    static final DiagnosticsScanReportModulesViewModel viewModel_delegate$lambda$0(ModulesFragment modulesFragment) {
        FragmentActivity fragmentActivityRequireActivity = modulesFragment.requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        return (DiagnosticsScanReportModulesViewModel) new ViewModelProvider(fragmentActivityRequireActivity, modulesFragment.getVmFactory()).get(DiagnosticsScanReportModulesViewModel.class);
    }

    public final ModulesAdapter getAdapter() {
        return this.adapter;
    }

    public final void setAdapter(ModulesAdapter modulesAdapter) {
        this.adapter = modulesAdapter;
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
        View viewInflate = inflater.inflate(R.layout.fragment_diag_modules, container, false);
        this._binding = FragmentDiagModulesBinding.bind(viewInflate);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "also(...)");
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        this.adapter = new ModulesAdapter(getViewModel(), this, fragmentActivityRequireActivity);
        RecyclerView recyclerView = getBinding().listModules;
        recyclerView.setLayoutManager(new LinearLayoutManager(getActivity()));
        recyclerView.setAdapter(this.adapter);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDetach() {
        this.listener = null;
        super.onDetach();
    }

    @Override // com.cccis.cccone.views.diagnostic.history.report.ModulesAdapter.ModulesTabListener
    public void onExpandClicked() {
        ModulesAdapter modulesAdapter = this.adapter;
        if (modulesAdapter != null) {
            modulesAdapter.updateExpandState();
        }
    }

    @Override // com.cccis.cccone.views.diagnostic.history.report.ModulesAdapter.ModulesTabListener
    public void onModuleWithDtcClicked(String moduleName) {
        Intrinsics.checkNotNullParameter(moduleName, "moduleName");
        DiagnosticsScanReportListener diagnosticsScanReportListener = this.listener;
        if (diagnosticsScanReportListener != null) {
            DiagnosticsScanReportListener.navToCodesTab$default(diagnosticsScanReportListener, moduleName, false, 2, null);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this._binding = null;
    }

    /* JADX INFO: compiled from: ModulesFragment.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005¨\u0006\u0006"}, d2 = {"Lcom/cccis/cccone/views/diagnostic/history/report/ModulesFragment$Companion;", "", "<init>", "()V", "newInstance", "Lcom/cccis/cccone/views/diagnostic/history/report/ModulesFragment;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final ModulesFragment newInstance() {
            return new ModulesFragment();
        }
    }
}
