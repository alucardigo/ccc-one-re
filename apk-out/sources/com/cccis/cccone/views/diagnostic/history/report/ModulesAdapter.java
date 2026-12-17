package com.cccis.cccone.views.diagnostic.history.report;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.cccis.cccone.domainObjects.rfcloud.diagnostics.DiagnosticsScanModule;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ModulesFragment.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u001dB\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0012H\u0016J\u0018\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0012H\u0016J\u0018\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u0012H\u0016J\b\u0010\u001b\u001a\u00020\u0012H\u0016J\u0006\u0010\u001c\u001a\u00020\u0019R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\b0\u0010X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lcom/cccis/cccone/views/diagnostic/history/report/ModulesAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/cccis/cccone/views/diagnostic/history/report/ModulesViewHolder;", "vm", "Lcom/cccis/cccone/views/diagnostic/history/report/DiagnosticsScanReportModulesViewModel;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/cccis/cccone/views/diagnostic/history/report/ModulesAdapter$ModulesTabListener;", "context", "Landroid/content/Context;", "<init>", "(Lcom/cccis/cccone/views/diagnostic/history/report/DiagnosticsScanReportModulesViewModel;Lcom/cccis/cccone/views/diagnostic/history/report/ModulesAdapter$ModulesTabListener;Landroid/content/Context;)V", "getVm", "()Lcom/cccis/cccone/views/diagnostic/history/report/DiagnosticsScanReportModulesViewModel;", "getListener", "()Lcom/cccis/cccone/views/diagnostic/history/report/ModulesAdapter$ModulesTabListener;", "contextRef", "Ljava/lang/ref/WeakReference;", "getItemViewType", "", "position", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "onBindViewHolder", "", "holder", "getItemCount", "updateExpandState", "ModulesTabListener", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ModulesAdapter extends RecyclerView.Adapter<ModulesViewHolder> {
    public static final int $stable = 8;
    private WeakReference<Context> contextRef;
    private final ModulesTabListener listener;
    private final DiagnosticsScanReportModulesViewModel vm;

    /* JADX INFO: compiled from: ModulesFragment.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H&¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/views/diagnostic/history/report/ModulesAdapter$ModulesTabListener;", "", "onExpandClicked", "", "onModuleWithDtcClicked", "moduleName", "", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public interface ModulesTabListener {
        void onExpandClicked();

        void onModuleWithDtcClicked(String moduleName);
    }

    public ModulesAdapter(DiagnosticsScanReportModulesViewModel vm, ModulesTabListener listener, Context context) {
        Intrinsics.checkNotNullParameter(vm, "vm");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(context, "context");
        this.vm = vm;
        this.listener = listener;
        this.contextRef = new WeakReference<>(context);
    }

    public final DiagnosticsScanReportModulesViewModel getVm() {
        return this.vm;
    }

    public final ModulesTabListener getListener() {
        return this.listener;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        if (position == 0) {
            return DiagnosticDetailViewType.ModulesHeader.ordinal();
        }
        return position == this.vm.getScanModulesForDisplay().size() + (-1) ? DiagnosticDetailViewType.ModulesArrowFooter.ordinal() : DiagnosticDetailViewType.ModulesCell.ordinal();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public ModulesViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (viewType == DiagnosticDetailViewType.ModulesHeader.ordinal()) {
            Context context = this.contextRef.get();
            Intrinsics.checkNotNull(context);
            return new ModulesViewHolder(new DiagnosticsModuleHeader(context, null, 0, 6, null));
        }
        if (viewType == DiagnosticDetailViewType.ModulesArrowFooter.ordinal()) {
            Context context2 = this.contextRef.get();
            Intrinsics.checkNotNull(context2);
            return new ModulesViewHolder(new DiagnosticsModuleArrowFooter(context2, null, 0, 6, null));
        }
        Context context3 = this.contextRef.get();
        Intrinsics.checkNotNull(context3);
        return new ModulesViewHolder(new DiagnosticsModuleCellView(context3, null, 0, 6, null));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(ModulesViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (holder.getView() instanceof DiagnosticsModuleHeader) {
            View view = holder.getView();
            Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.cccis.cccone.views.diagnostic.history.report.DiagnosticsModuleHeader");
            DiagnosticsModuleHeader diagnosticsModuleHeader = (DiagnosticsModuleHeader) view;
            List<DiagnosticsScanModule> scanModules = this.vm.getScanModules();
            diagnosticsModuleHeader.bind((scanModules == null || scanModules.isEmpty()) ? 0 : this.vm.getScanModules().size() - 2);
        }
        if (holder.getView() instanceof DiagnosticsModuleCellView) {
            View view2 = holder.getView();
            Intrinsics.checkNotNull(view2, "null cannot be cast to non-null type com.cccis.cccone.views.diagnostic.history.report.DiagnosticsModuleCellView");
            ((DiagnosticsModuleCellView) view2).bind(this.vm, this.listener, position);
        }
        if (holder.getView() instanceof DiagnosticsModuleArrowFooter) {
            View view3 = holder.getView();
            Intrinsics.checkNotNull(view3, "null cannot be cast to non-null type com.cccis.cccone.views.diagnostic.history.report.DiagnosticsModuleArrowFooter");
            ((DiagnosticsModuleArrowFooter) view3).bind(this.vm, this.listener);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.vm.getScanModulesForDisplay().size();
    }

    public final void updateExpandState() {
        if (this.vm.getIsExpandable()) {
            DiagnosticsScanReportModulesViewModel diagnosticsScanReportModulesViewModel = this.vm;
            diagnosticsScanReportModulesViewModel.setExpanded(!diagnosticsScanReportModulesViewModel.getExpanded());
            notifyDataSetChanged();
        }
    }
}
