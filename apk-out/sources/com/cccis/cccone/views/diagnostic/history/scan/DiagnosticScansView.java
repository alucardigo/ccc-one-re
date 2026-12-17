package com.cccis.cccone.views.diagnostic.history.scan;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.cccis.cccone.databinding.DiagnosticReportsViewBinding;
import com.cccis.framework.ui.widget.CCCFrameLayout;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DiagnosticScansView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0006\u0010\u001a\u001a\u00020\u001bJ\u0006\u0010\u001c\u001a\u00020\u001bJ\u0006\u0010\u001d\u001a\u00020\u001bR\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0010\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0014\u001a\u00020\u0015¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lcom/cccis/cccone/views/diagnostic/history/scan/DiagnosticScansView;", "Lcom/cccis/framework/ui/widget/CCCFrameLayout;", "ctx", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyle", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "binding", "Lcom/cccis/cccone/databinding/DiagnosticReportsViewBinding;", "scansList", "Landroidx/recyclerview/widget/RecyclerView;", "getScansList", "()Landroidx/recyclerview/widget/RecyclerView;", "filterButton", "Lcom/google/android/material/floatingactionbutton/FloatingActionButton;", "getFilterButton", "()Lcom/google/android/material/floatingactionbutton/FloatingActionButton;", "filterGroup", "Lcom/cccis/cccone/views/diagnostic/history/scan/DiagnosticsFilterGroup;", "getFilterGroup", "()Lcom/cccis/cccone/views/diagnostic/history/scan/DiagnosticsFilterGroup;", "noResultsRoot", "Landroid/widget/LinearLayout;", "showNoResultsView", "", "showResultsView", "hideNoResultsView", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class DiagnosticScansView extends CCCFrameLayout {
    public static final int $stable = 8;
    private final DiagnosticReportsViewBinding binding;
    private final FloatingActionButton filterButton;
    private final DiagnosticsFilterGroup filterGroup;
    private final LinearLayout noResultsRoot;
    private final RecyclerView scansList;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DiagnosticScansView(Context ctx) {
        this(ctx, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DiagnosticScansView(Context ctx, AttributeSet attributeSet) {
        this(ctx, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DiagnosticScansView(Context ctx, AttributeSet attributeSet, int i) {
        super(ctx, attributeSet, i);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        DiagnosticReportsViewBinding diagnosticReportsViewBindingInflate = DiagnosticReportsViewBinding.inflate(LayoutInflater.from(ctx), this, true);
        Intrinsics.checkNotNullExpressionValue(diagnosticReportsViewBindingInflate, "inflate(...)");
        this.binding = diagnosticReportsViewBindingInflate;
        RecyclerView scanReportsRecyclerView = diagnosticReportsViewBindingInflate.scanReportsRecyclerView;
        Intrinsics.checkNotNullExpressionValue(scanReportsRecyclerView, "scanReportsRecyclerView");
        this.scansList = scanReportsRecyclerView;
        this.filterButton = diagnosticReportsViewBindingInflate.diagnosticChipFilters.getFabFilter();
        DiagnosticsFilterGroup diagnosticChipFilters = diagnosticReportsViewBindingInflate.diagnosticChipFilters;
        Intrinsics.checkNotNullExpressionValue(diagnosticChipFilters, "diagnosticChipFilters");
        this.filterGroup = diagnosticChipFilters;
        LinearLayout noScanResultsRoot = diagnosticReportsViewBindingInflate.noScanResultsRoot;
        Intrinsics.checkNotNullExpressionValue(noScanResultsRoot, "noScanResultsRoot");
        this.noResultsRoot = noScanResultsRoot;
    }

    public /* synthetic */ DiagnosticScansView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    public final RecyclerView getScansList() {
        return this.scansList;
    }

    public final FloatingActionButton getFilterButton() {
        return this.filterButton;
    }

    public final DiagnosticsFilterGroup getFilterGroup() {
        return this.filterGroup;
    }

    public final void showNoResultsView() {
        this.noResultsRoot.setVisibility(0);
        this.scansList.setVisibility(4);
    }

    public final void showResultsView() {
        this.scansList.setVisibility(0);
        this.noResultsRoot.setVisibility(4);
    }

    public final void hideNoResultsView() {
        this.noResultsRoot.setVisibility(4);
    }
}
