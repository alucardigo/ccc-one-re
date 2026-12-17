package com.cccis.cccone.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.Bindable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.cccis.cccone.R;
import com.cccis.cccone.views.diagnostic.history.report.summary.snapshot.DiagnosticsReportSummarySnapShotViewModel;

/* JADX INFO: loaded from: classes6.dex */
public abstract class DiagnosticDetailSummarySnapshotCellBinding extends ViewDataBinding {
    public final ImageView codeExpandArrow;
    public final LinearLayout expandFooter;

    @Bindable
    protected DiagnosticsReportSummarySnapShotViewModel mViewModel;
    public final View snapCardDivider;
    public final LinearLayout snapShotView;
    public final Guideline snapTitleGuideline;

    public abstract void setViewModel(DiagnosticsReportSummarySnapShotViewModel diagnosticsReportSummarySnapShotViewModel);

    protected DiagnosticDetailSummarySnapshotCellBinding(Object obj, View view, int i, ImageView imageView, LinearLayout linearLayout, View view2, LinearLayout linearLayout2, Guideline guideline) {
        super(obj, view, i);
        this.codeExpandArrow = imageView;
        this.expandFooter = linearLayout;
        this.snapCardDivider = view2;
        this.snapShotView = linearLayout2;
        this.snapTitleGuideline = guideline;
    }

    public DiagnosticsReportSummarySnapShotViewModel getViewModel() {
        return this.mViewModel;
    }

    public static DiagnosticDetailSummarySnapshotCellBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static DiagnosticDetailSummarySnapshotCellBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (DiagnosticDetailSummarySnapshotCellBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.diagnostic_detail_summary_snapshot_cell, viewGroup, z, obj);
    }

    public static DiagnosticDetailSummarySnapshotCellBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static DiagnosticDetailSummarySnapshotCellBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (DiagnosticDetailSummarySnapshotCellBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.diagnostic_detail_summary_snapshot_cell, null, false, obj);
    }

    public static DiagnosticDetailSummarySnapshotCellBinding bind(View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static DiagnosticDetailSummarySnapshotCellBinding bind(View view, Object obj) {
        return (DiagnosticDetailSummarySnapshotCellBinding) bind(obj, view, R.layout.diagnostic_detail_summary_snapshot_cell);
    }
}
