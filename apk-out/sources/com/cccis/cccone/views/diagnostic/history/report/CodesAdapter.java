package com.cccis.cccone.views.diagnostic.history.report;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.cccis.cccone.domainObjects.rfcloud.vehicle.Vehicle;
import com.google.android.gms.common.internal.ImagesContract;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CodesFragment.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u001eB\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0012H\u0016J\u0018\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0012H\u0016J\u0018\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u0012H\u0016J\b\u0010\u001b\u001a\u00020\u0012H\u0016J\u000e\u0010\u001c\u001a\u00020\u00192\u0006\u0010\u001d\u001a\u00020\u0012R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\b0\u0010X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001f"}, d2 = {"Lcom/cccis/cccone/views/diagnostic/history/report/CodesAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/cccis/cccone/views/diagnostic/history/report/CodesViewHolder;", "vm", "Lcom/cccis/cccone/views/diagnostic/history/report/DiagnosticsScanReportCodesViewModel;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/cccis/cccone/views/diagnostic/history/report/CodesAdapter$CodesTabListener;", "context", "Landroid/content/Context;", "<init>", "(Lcom/cccis/cccone/views/diagnostic/history/report/DiagnosticsScanReportCodesViewModel;Lcom/cccis/cccone/views/diagnostic/history/report/CodesAdapter$CodesTabListener;Landroid/content/Context;)V", "getVm", "()Lcom/cccis/cccone/views/diagnostic/history/report/DiagnosticsScanReportCodesViewModel;", "getListener", "()Lcom/cccis/cccone/views/diagnostic/history/report/CodesAdapter$CodesTabListener;", "contextRef", "Ljava/lang/ref/WeakReference;", "getItemViewType", "", "position", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "onBindViewHolder", "", "holder", "getItemCount", "updateExpandState", FirebaseAnalytics.Param.INDEX, "CodesTabListener", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class CodesAdapter extends RecyclerView.Adapter<CodesViewHolder> {
    public static final int $stable = 8;
    private WeakReference<Context> contextRef;
    private final CodesTabListener listener;
    private final DiagnosticsScanReportCodesViewModel vm;

    /* JADX INFO: compiled from: CodesFragment.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\"\u0010\u0006\u001a\u00020\u00032\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH&¨\u0006\fÀ\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/views/diagnostic/history/report/CodesAdapter$CodesTabListener;", "", "onExpandClicked", "", FirebaseAnalytics.Param.INDEX, "", "onDTCLinkClicked", "vehicle", "Lcom/cccis/cccone/domainObjects/rfcloud/vehicle/Vehicle;", "code", "", ImagesContract.URL, "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public interface CodesTabListener {
        void onDTCLinkClicked(Vehicle vehicle, String code, String url);

        void onExpandClicked(int index);
    }

    public CodesAdapter(DiagnosticsScanReportCodesViewModel vm, CodesTabListener listener, Context context) {
        Intrinsics.checkNotNullParameter(vm, "vm");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(context, "context");
        this.vm = vm;
        this.listener = listener;
        this.contextRef = new WeakReference<>(context);
    }

    public final DiagnosticsScanReportCodesViewModel getVm() {
        return this.vm;
    }

    public final CodesTabListener getListener() {
        return this.listener;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        return this.vm.getDtcViewModels().get(position).getViewType();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public CodesViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Context context = this.contextRef.get();
        if (context == null) {
            throw new IllegalArgumentException("Required value was null.".toString());
        }
        Context context2 = context;
        if (viewType == DiagnosticDetailViewType.CodesGroupHeader.ordinal()) {
            return new CodesViewHolder(new DiagnosticsCodeGroupHeader(context2, null, 0, 6, null));
        }
        if (viewType == DiagnosticDetailViewType.CodesCell.ordinal()) {
            return new CodesViewHolder(new DiagnosticsCodeCellView(context2, null, 0, 6, null));
        }
        if (viewType == DiagnosticDetailViewType.CodesGroupFooter.ordinal()) {
            return new CodesViewHolder(new DiagnosticsCodeGroupFooter(context2, null, 0, 6, null));
        }
        if (viewType == DiagnosticDetailViewType.ScanDataCellType.ordinal()) {
            return new CodesViewHolder(new ScanDataCell(context2, null, 0, 6, null));
        }
        throw new IllegalArgumentException("unknown diagnostic-detail view type: " + viewType);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(CodesViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        DTCViewModel dTCViewModel = this.vm.getDtcViewModels().get(position);
        if (holder.getView() instanceof DiagnosticsCodeGroupHeader) {
            View view = holder.getView();
            Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.cccis.cccone.views.diagnostic.history.report.DiagnosticsCodeGroupHeader");
            ((DiagnosticsCodeGroupHeader) view).bind(dTCViewModel.getHeaderTitle());
        }
        if (holder.getView() instanceof DiagnosticsCodeCellView) {
            View view2 = holder.getView();
            Intrinsics.checkNotNull(view2, "null cannot be cast to non-null type com.cccis.cccone.views.diagnostic.history.report.DiagnosticsCodeCellView");
            ((DiagnosticsCodeCellView) view2).bind(dTCViewModel, this.listener, position);
        }
        if (holder.getView() instanceof DiagnosticsCodeGroupFooter) {
            View view3 = holder.getView();
            Intrinsics.checkNotNull(view3, "null cannot be cast to non-null type com.cccis.cccone.views.diagnostic.history.report.DiagnosticsCodeGroupFooter");
            ((DiagnosticsCodeGroupFooter) view3).bind(position == this.vm.getDtcViewModels().size() - 1);
        }
        if (holder.getView() instanceof ScanDataCell) {
            View view4 = holder.getView();
            Intrinsics.checkNotNull(view4, "null cannot be cast to non-null type com.cccis.cccone.views.diagnostic.history.report.ScanDataCell");
            ((ScanDataCell) view4).bind(dTCViewModel, this.listener, position);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.vm.getDtcViewModels().size();
    }

    public final void updateExpandState(int index) {
        DTCViewModel dTCViewModel = this.vm.getDtcViewModels().get(index);
        dTCViewModel.setExpandable(true);
        dTCViewModel.setExpanded(true ^ dTCViewModel.getExpanded());
        notifyItemChanged(index);
    }
}
