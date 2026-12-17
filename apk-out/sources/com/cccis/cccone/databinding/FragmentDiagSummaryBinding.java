package com.cccis.cccone.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ScrollView;
import androidx.databinding.Bindable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.cccis.cccone.R;
import com.cccis.cccone.views.diagnostic.history.report.DiagnosticsScanReportListener;
import com.cccis.cccone.views.diagnostic.history.report.summary.DiagnosticsScanReportSummaryViewModel;

/* JADX INFO: loaded from: classes6.dex */
public abstract class FragmentDiagSummaryBinding extends ViewDataBinding {

    @Bindable
    protected DiagnosticsScanReportListener mListener;

    @Bindable
    protected DiagnosticsScanReportSummaryViewModel mViewModel;
    public final ScrollView scrollView;

    public abstract void setListener(DiagnosticsScanReportListener diagnosticsScanReportListener);

    public abstract void setViewModel(DiagnosticsScanReportSummaryViewModel diagnosticsScanReportSummaryViewModel);

    protected FragmentDiagSummaryBinding(Object obj, View view, int i, ScrollView scrollView) {
        super(obj, view, i);
        this.scrollView = scrollView;
    }

    public DiagnosticsScanReportListener getListener() {
        return this.mListener;
    }

    public DiagnosticsScanReportSummaryViewModel getViewModel() {
        return this.mViewModel;
    }

    public static FragmentDiagSummaryBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static FragmentDiagSummaryBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (FragmentDiagSummaryBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.fragment_diag_summary, viewGroup, z, obj);
    }

    public static FragmentDiagSummaryBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static FragmentDiagSummaryBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (FragmentDiagSummaryBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.fragment_diag_summary, null, false, obj);
    }

    public static FragmentDiagSummaryBinding bind(View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static FragmentDiagSummaryBinding bind(View view, Object obj) {
        return (FragmentDiagSummaryBinding) bind(obj, view, R.layout.fragment_diag_summary);
    }
}
