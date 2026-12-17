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
import com.cccis.cccone.views.diagnostic.history.report.summary.techInfo.DiagnosticsReportSummaryTechViewModel;

/* JADX INFO: loaded from: classes6.dex */
public abstract class DiagnosticDetailSummaryTechCellBinding extends ViewDataBinding {
    public final ImageView codeExpandArrow;
    public final LinearLayout contactNumberView;
    public final LinearLayout expandFooter;

    @Bindable
    protected DiagnosticsReportSummaryTechViewModel mViewModel;
    public final View techCardDivider;
    public final LinearLayout techLicenseView;
    public final LinearLayout techNameView;
    public final LinearLayout techNotesView;
    public final Guideline techTitleGuideline;

    public abstract void setViewModel(DiagnosticsReportSummaryTechViewModel diagnosticsReportSummaryTechViewModel);

    protected DiagnosticDetailSummaryTechCellBinding(Object obj, View view, int i, ImageView imageView, LinearLayout linearLayout, LinearLayout linearLayout2, View view2, LinearLayout linearLayout3, LinearLayout linearLayout4, LinearLayout linearLayout5, Guideline guideline) {
        super(obj, view, i);
        this.codeExpandArrow = imageView;
        this.contactNumberView = linearLayout;
        this.expandFooter = linearLayout2;
        this.techCardDivider = view2;
        this.techLicenseView = linearLayout3;
        this.techNameView = linearLayout4;
        this.techNotesView = linearLayout5;
        this.techTitleGuideline = guideline;
    }

    public DiagnosticsReportSummaryTechViewModel getViewModel() {
        return this.mViewModel;
    }

    public static DiagnosticDetailSummaryTechCellBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static DiagnosticDetailSummaryTechCellBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (DiagnosticDetailSummaryTechCellBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.diagnostic_detail_summary_tech_cell, viewGroup, z, obj);
    }

    public static DiagnosticDetailSummaryTechCellBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static DiagnosticDetailSummaryTechCellBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (DiagnosticDetailSummaryTechCellBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.diagnostic_detail_summary_tech_cell, null, false, obj);
    }

    public static DiagnosticDetailSummaryTechCellBinding bind(View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static DiagnosticDetailSummaryTechCellBinding bind(View view, Object obj) {
        return (DiagnosticDetailSummaryTechCellBinding) bind(obj, view, R.layout.diagnostic_detail_summary_tech_cell);
    }
}
