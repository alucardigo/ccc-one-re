package com.cccis.cccone.views.diagnostic.history.scan;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.cccis.cccone.views.diagnostic.history.DiagnosticView;
import com.cccis.framework.core.android.imaging.BitmapProviderFactory;
import com.google.android.gms.analytics.ecommerce.Promotion;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DiagnosticScansAdapter.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J.\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0015R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/cccis/cccone/views/diagnostic/history/scan/DiagnosticScanViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "viewType", "", Promotion.ACTION_VIEW, "Landroid/view/View;", "<init>", "(ILandroid/view/View;)V", "getViewType", "()I", "getView", "()Landroid/view/View;", "bind", "", "scan", "Lcom/cccis/cccone/views/diagnostic/history/scan/IDiagnosticScanModel;", "bitmapProviderFactory", "Lcom/cccis/framework/core/android/imaging/BitmapProviderFactory;", "delegate", "Lcom/cccis/cccone/views/diagnostic/history/DiagnosticView$Delegate;", "showItemsWarning", "", "isLastTwo", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class DiagnosticScanViewHolder extends RecyclerView.ViewHolder {
    public static final int $stable = 8;
    private final View view;
    private final int viewType;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DiagnosticScanViewHolder(int i, View view) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        this.viewType = i;
        this.view = view;
    }

    public final View getView() {
        return this.view;
    }

    public final int getViewType() {
        return this.viewType;
    }

    public final void bind(IDiagnosticScanModel scan, BitmapProviderFactory bitmapProviderFactory, DiagnosticView.Delegate delegate, boolean showItemsWarning, boolean isLastTwo) {
        DiagnosticScan scan2;
        Intrinsics.checkNotNullParameter(scan, "scan");
        Intrinsics.checkNotNullParameter(bitmapProviderFactory, "bitmapProviderFactory");
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        int i = this.viewType;
        if (i == 0) {
            View view = this.view;
            Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.cccis.cccone.views.diagnostic.history.scan.DiagnosticScansHeader");
            ((DiagnosticScansHeader) view).setItemCount(((HeaderDiagnosticScanModel) scan).getItemCount());
            return;
        }
        if (i == 1) {
            View view2 = this.view;
            Intrinsics.checkNotNull(view2, "null cannot be cast to non-null type com.cccis.cccone.views.diagnostic.history.scan.DiagnosticScansFooter");
            ((DiagnosticScansFooter) view2).showWarning(showItemsWarning);
        } else if (i == 2 && (scan2 = scan.getScan()) != null) {
            View view3 = this.view;
            Intrinsics.checkNotNull(view3, "null cannot be cast to non-null type com.cccis.cccone.views.diagnostic.history.scan.DiagnosticScanItemView");
            ((DiagnosticScanItemView) view3).bind(scan2, isLastTwo && !showItemsWarning, bitmapProviderFactory, delegate);
        }
    }
}
