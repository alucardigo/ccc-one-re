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
import com.cccis.cccone.views.diagnostic.history.report.summary.scanInfo.DiagnosticsReportSummaryScanInfoViewModel;

/* JADX INFO: loaded from: classes6.dex */
public abstract class DiagnosticDetailSummaryScanCellBinding extends ViewDataBinding {
    public final ImageView codeExpandArrow;
    public final LinearLayout deviceIdView;
    public final LinearLayout deviceNameView;
    public final LinearLayout deviceVersionView;
    public final LinearLayout expandFooter;
    public final LinearLayout firmwareView;

    @Bindable
    protected DiagnosticsReportSummaryScanInfoViewModel mViewModel;
    public final LinearLayout providerNameView;
    public final View scanCardDivider;
    public final LinearLayout scanPhaseView;
    public final Guideline scanTitleGuideline;
    public final LinearLayout vehicleInfoView;
    public final LinearLayout vinView;

    public abstract void setViewModel(DiagnosticsReportSummaryScanInfoViewModel diagnosticsReportSummaryScanInfoViewModel);

    protected DiagnosticDetailSummaryScanCellBinding(Object obj, View view, int i, ImageView imageView, LinearLayout linearLayout, LinearLayout linearLayout2, LinearLayout linearLayout3, LinearLayout linearLayout4, LinearLayout linearLayout5, LinearLayout linearLayout6, View view2, LinearLayout linearLayout7, Guideline guideline, LinearLayout linearLayout8, LinearLayout linearLayout9) {
        super(obj, view, i);
        this.codeExpandArrow = imageView;
        this.deviceIdView = linearLayout;
        this.deviceNameView = linearLayout2;
        this.deviceVersionView = linearLayout3;
        this.expandFooter = linearLayout4;
        this.firmwareView = linearLayout5;
        this.providerNameView = linearLayout6;
        this.scanCardDivider = view2;
        this.scanPhaseView = linearLayout7;
        this.scanTitleGuideline = guideline;
        this.vehicleInfoView = linearLayout8;
        this.vinView = linearLayout9;
    }

    public DiagnosticsReportSummaryScanInfoViewModel getViewModel() {
        return this.mViewModel;
    }

    public static DiagnosticDetailSummaryScanCellBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static DiagnosticDetailSummaryScanCellBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (DiagnosticDetailSummaryScanCellBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.diagnostic_detail_summary_scan_cell, viewGroup, z, obj);
    }

    public static DiagnosticDetailSummaryScanCellBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static DiagnosticDetailSummaryScanCellBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (DiagnosticDetailSummaryScanCellBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.diagnostic_detail_summary_scan_cell, null, false, obj);
    }

    public static DiagnosticDetailSummaryScanCellBinding bind(View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static DiagnosticDetailSummaryScanCellBinding bind(View view, Object obj) {
        return (DiagnosticDetailSummaryScanCellBinding) bind(obj, view, R.layout.diagnostic_detail_summary_scan_cell);
    }
}
