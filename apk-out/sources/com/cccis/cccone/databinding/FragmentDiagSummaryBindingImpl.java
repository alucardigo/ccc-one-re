package com.cccis.cccone.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.LifecycleOwner;
import com.cccis.cccone.R;
import com.cccis.cccone.views.diagnostic.history.report.DiagnosticsScanReportListener;
import com.cccis.cccone.views.diagnostic.history.report.summary.DiagnosticsScanReportSummaryViewModel;
import com.cccis.cccone.views.diagnostic.history.report.summary.overview.DiagnosticsReportSummaryOverviewViewModel;
import com.cccis.cccone.views.diagnostic.history.report.summary.requestDetails.DiagnosticsReportSummaryRequestDetailsViewModel;
import com.cccis.cccone.views.diagnostic.history.report.summary.scanInfo.DiagnosticsReportSummaryScanInfoViewModel;
import com.cccis.cccone.views.diagnostic.history.report.summary.snapshot.DiagnosticsReportSummarySnapShotViewModel;
import com.cccis.cccone.views.diagnostic.history.report.summary.techInfo.DiagnosticsReportSummaryTechViewModel;
import com.cccis.framework.ui.databinding.JavaBindingAdapters;

/* JADX INFO: loaded from: classes6.dex */
public class FragmentDiagSummaryBindingImpl extends FragmentDiagSummaryBinding {
    private static final ViewDataBinding.IncludedLayouts sIncludes;
    private static final SparseIntArray sViewsWithIds;
    private long mDirtyFlags;
    private final LinearLayout mboundView1;
    private final DiagnosticDetailSummaryOverviewCellBinding mboundView11;
    private final DiagnosticDetailSummaryScanCellBinding mboundView12;
    private final DiagnosticDetailSummaryTechCellBinding mboundView13;
    private final DiagnosticDetailSummarySnapshotCellBinding mboundView14;
    private final DiagnosticDetailSummaryRequestDetailsCellBinding mboundView15;

    static {
        ViewDataBinding.IncludedLayouts includedLayouts = new ViewDataBinding.IncludedLayouts(7);
        sIncludes = includedLayouts;
        includedLayouts.setIncludes(1, new String[]{"diagnostic_detail_summary_overview_cell", "diagnostic_detail_summary_scan_cell", "diagnostic_detail_summary_tech_cell", "diagnostic_detail_summary_snapshot_cell", "diagnostic_detail_summary_request_details_cell"}, new int[]{2, 3, 4, 5, 6}, new int[]{R.layout.diagnostic_detail_summary_overview_cell, R.layout.diagnostic_detail_summary_scan_cell, R.layout.diagnostic_detail_summary_tech_cell, R.layout.diagnostic_detail_summary_snapshot_cell, R.layout.diagnostic_detail_summary_request_details_cell});
        sViewsWithIds = null;
    }

    public FragmentDiagSummaryBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 7, sIncludes, sViewsWithIds));
    }

    private FragmentDiagSummaryBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 5, (ScrollView) objArr[0]);
        this.mDirtyFlags = -1L;
        LinearLayout linearLayout = (LinearLayout) objArr[1];
        this.mboundView1 = linearLayout;
        linearLayout.setTag(null);
        DiagnosticDetailSummaryOverviewCellBinding diagnosticDetailSummaryOverviewCellBinding = (DiagnosticDetailSummaryOverviewCellBinding) objArr[2];
        this.mboundView11 = diagnosticDetailSummaryOverviewCellBinding;
        setContainedBinding(diagnosticDetailSummaryOverviewCellBinding);
        DiagnosticDetailSummaryScanCellBinding diagnosticDetailSummaryScanCellBinding = (DiagnosticDetailSummaryScanCellBinding) objArr[3];
        this.mboundView12 = diagnosticDetailSummaryScanCellBinding;
        setContainedBinding(diagnosticDetailSummaryScanCellBinding);
        DiagnosticDetailSummaryTechCellBinding diagnosticDetailSummaryTechCellBinding = (DiagnosticDetailSummaryTechCellBinding) objArr[4];
        this.mboundView13 = diagnosticDetailSummaryTechCellBinding;
        setContainedBinding(diagnosticDetailSummaryTechCellBinding);
        DiagnosticDetailSummarySnapshotCellBinding diagnosticDetailSummarySnapshotCellBinding = (DiagnosticDetailSummarySnapshotCellBinding) objArr[5];
        this.mboundView14 = diagnosticDetailSummarySnapshotCellBinding;
        setContainedBinding(diagnosticDetailSummarySnapshotCellBinding);
        DiagnosticDetailSummaryRequestDetailsCellBinding diagnosticDetailSummaryRequestDetailsCellBinding = (DiagnosticDetailSummaryRequestDetailsCellBinding) objArr[6];
        this.mboundView15 = diagnosticDetailSummaryRequestDetailsCellBinding;
        setContainedBinding(diagnosticDetailSummaryRequestDetailsCellBinding);
        this.scrollView.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.mDirtyFlags = 128L;
        }
        this.mboundView11.invalidateAll();
        this.mboundView12.invalidateAll();
        this.mboundView13.invalidateAll();
        this.mboundView14.invalidateAll();
        this.mboundView15.invalidateAll();
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            if (this.mDirtyFlags != 0) {
                return true;
            }
            return this.mboundView11.hasPendingBindings() || this.mboundView12.hasPendingBindings() || this.mboundView13.hasPendingBindings() || this.mboundView14.hasPendingBindings() || this.mboundView15.hasPendingBindings();
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i, Object obj) {
        if (22 == i) {
            setListener((DiagnosticsScanReportListener) obj);
            return true;
        }
        if (38 != i) {
            return false;
        }
        setViewModel((DiagnosticsScanReportSummaryViewModel) obj);
        return true;
    }

    @Override // com.cccis.cccone.databinding.FragmentDiagSummaryBinding
    public void setListener(DiagnosticsScanReportListener diagnosticsScanReportListener) {
        this.mListener = diagnosticsScanReportListener;
        synchronized (this) {
            this.mDirtyFlags |= 32;
        }
        notifyPropertyChanged(22);
        super.requestRebind();
    }

    @Override // com.cccis.cccone.databinding.FragmentDiagSummaryBinding
    public void setViewModel(DiagnosticsScanReportSummaryViewModel diagnosticsScanReportSummaryViewModel) {
        this.mViewModel = diagnosticsScanReportSummaryViewModel;
        synchronized (this) {
            this.mDirtyFlags |= 64;
        }
        notifyPropertyChanged(38);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void setLifecycleOwner(LifecycleOwner lifecycleOwner) {
        super.setLifecycleOwner(lifecycleOwner);
        this.mboundView11.setLifecycleOwner(lifecycleOwner);
        this.mboundView12.setLifecycleOwner(lifecycleOwner);
        this.mboundView13.setLifecycleOwner(lifecycleOwner);
        this.mboundView14.setLifecycleOwner(lifecycleOwner);
        this.mboundView15.setLifecycleOwner(lifecycleOwner);
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i, Object obj, int i2) {
        if (i == 0) {
            return onChangeViewModelRequestDetailsViewModel((DiagnosticsReportSummaryRequestDetailsViewModel) obj, i2);
        }
        if (i == 1) {
            return onChangeViewModelScanViewModel((DiagnosticsReportSummaryScanInfoViewModel) obj, i2);
        }
        if (i == 2) {
            return onChangeViewModelOverviewViewModel((DiagnosticsReportSummaryOverviewViewModel) obj, i2);
        }
        if (i == 3) {
            return onChangeViewModelSnapShotViewModel((DiagnosticsReportSummarySnapShotViewModel) obj, i2);
        }
        if (i != 4) {
            return false;
        }
        return onChangeViewModelTechViewModel((DiagnosticsReportSummaryTechViewModel) obj, i2);
    }

    private boolean onChangeViewModelRequestDetailsViewModel(DiagnosticsReportSummaryRequestDetailsViewModel diagnosticsReportSummaryRequestDetailsViewModel, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        return true;
    }

    private boolean onChangeViewModelScanViewModel(DiagnosticsReportSummaryScanInfoViewModel diagnosticsReportSummaryScanInfoViewModel, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 2;
        }
        return true;
    }

    private boolean onChangeViewModelOverviewViewModel(DiagnosticsReportSummaryOverviewViewModel diagnosticsReportSummaryOverviewViewModel, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 4;
        }
        return true;
    }

    private boolean onChangeViewModelSnapShotViewModel(DiagnosticsReportSummarySnapShotViewModel diagnosticsReportSummarySnapShotViewModel, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 8;
        }
        return true;
    }

    private boolean onChangeViewModelTechViewModel(DiagnosticsReportSummaryTechViewModel diagnosticsReportSummaryTechViewModel, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 16;
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x006c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:31:0x006e  */
    /* JADX WARN: Code duplicated, block: B:32:0x0073  */
    /* JADX WARN: Code duplicated, block: B:35:0x007d  */
    /* JADX WARN: Code duplicated, block: B:36:0x0082  */
    /* JADX WARN: Code duplicated, block: B:40:0x008d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:41:0x008f  */
    /* JADX WARN: Code duplicated, block: B:42:0x0094  */
    /* JADX WARN: Code duplicated, block: B:45:0x009e  */
    /* JADX WARN: Code duplicated, block: B:46:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:50:0x00ae A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:51:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:54:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:55:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:56:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:61:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:63:0x0103  */
    /* JADX WARN: Code duplicated, block: B:66:0x010e  */
    /* JADX WARN: Code duplicated, block: B:69:0x0126  */
    /* JADX WARN: Code duplicated, block: B:72:0x013e  */
    /* JADX WARN: Code duplicated, block: B:75:0x0155  */
    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j;
        long j2;
        long j3;
        long j4;
        DiagnosticsReportSummaryScanInfoViewModel diagnosticsReportSummaryScanInfoViewModel;
        DiagnosticsReportSummaryTechViewModel techViewModel;
        DiagnosticsReportSummaryOverviewViewModel overviewViewModel;
        DiagnosticsReportSummaryRequestDetailsViewModel diagnosticsReportSummaryRequestDetailsViewModel;
        DiagnosticsReportSummarySnapShotViewModel snapShotViewModel;
        boolean z;
        boolean hasContent;
        boolean hasContent2;
        boolean hasContent3;
        boolean hasContent4;
        DiagnosticsReportSummaryRequestDetailsViewModel requestDetailsViewModel;
        DiagnosticsReportSummaryScanInfoViewModel scanViewModel;
        boolean hasContent5;
        synchronized (this) {
            j = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        DiagnosticsScanReportListener diagnosticsScanReportListener = this.mListener;
        DiagnosticsScanReportSummaryViewModel diagnosticsScanReportSummaryViewModel = this.mViewModel;
        long j5 = 160 & j;
        if ((223 & j) != 0) {
            if ((j & 193) != 0) {
                requestDetailsViewModel = diagnosticsScanReportSummaryViewModel != null ? diagnosticsScanReportSummaryViewModel.getRequestDetailsViewModel() : null;
                updateRegistration(0, requestDetailsViewModel);
                hasContent = requestDetailsViewModel != null ? requestDetailsViewModel.getHasContent() : false;
            } else {
                hasContent = false;
                requestDetailsViewModel = null;
            }
            if ((j & 194) != 0) {
                scanViewModel = diagnosticsScanReportSummaryViewModel != null ? diagnosticsScanReportSummaryViewModel.getScanViewModel() : null;
                j3 = 200;
                updateRegistration(1, scanViewModel);
                hasContent2 = scanViewModel != null ? scanViewModel.getHasContent() : false;
                if ((j & 196) != 0) {
                    if (diagnosticsScanReportSummaryViewModel != null) {
                        overviewViewModel = diagnosticsScanReportSummaryViewModel.getOverviewViewModel();
                    } else {
                        overviewViewModel = null;
                    }
                    j4 = 208;
                    updateRegistration(2, overviewViewModel);
                    hasContent5 = overviewViewModel != null ? overviewViewModel.getHasContent() : false;
                    if ((j & j3) != 0) {
                        if (diagnosticsScanReportSummaryViewModel != null) {
                            snapShotViewModel = diagnosticsScanReportSummaryViewModel.getSnapShotViewModel();
                        } else {
                            snapShotViewModel = null;
                        }
                        j2 = 194;
                        updateRegistration(3, snapShotViewModel);
                        hasContent3 = snapShotViewModel != null ? snapShotViewModel.getHasContent() : false;
                        if ((j & j4) != 0) {
                            techViewModel = diagnosticsScanReportSummaryViewModel != null ? diagnosticsScanReportSummaryViewModel.getTechViewModel() : null;
                            updateRegistration(4, techViewModel);
                            if (techViewModel != null) {
                                DiagnosticsReportSummaryRequestDetailsViewModel diagnosticsReportSummaryRequestDetailsViewModel2 = requestDetailsViewModel;
                                diagnosticsReportSummaryScanInfoViewModel = scanViewModel;
                                z = hasContent5;
                                diagnosticsReportSummaryRequestDetailsViewModel = diagnosticsReportSummaryRequestDetailsViewModel2;
                                hasContent4 = techViewModel.getHasContent();
                            } else {
                                DiagnosticsReportSummaryRequestDetailsViewModel diagnosticsReportSummaryRequestDetailsViewModel3 = requestDetailsViewModel;
                                diagnosticsReportSummaryScanInfoViewModel = scanViewModel;
                                z = hasContent5;
                                diagnosticsReportSummaryRequestDetailsViewModel = diagnosticsReportSummaryRequestDetailsViewModel3;
                            }
                            if ((j & 196) != 0) {
                                JavaBindingAdapters.setVisibilityVisibleWhen(this.mboundView11.getRoot(), Boolean.valueOf(z));
                                this.mboundView11.setViewModel(overviewViewModel);
                            }
                            if (j5 != 0) {
                                this.mboundView11.setListener(diagnosticsScanReportListener);
                            }
                            if ((j & j2) != 0) {
                                JavaBindingAdapters.setVisibilityVisibleWhen(this.mboundView12.getRoot(), Boolean.valueOf(hasContent2));
                                this.mboundView12.setViewModel(diagnosticsReportSummaryScanInfoViewModel);
                            }
                            if ((j & j4) != 0) {
                                JavaBindingAdapters.setVisibilityVisibleWhen(this.mboundView13.getRoot(), Boolean.valueOf(hasContent4));
                                this.mboundView13.setViewModel(techViewModel);
                            }
                            if ((j & j3) != 0) {
                                JavaBindingAdapters.setVisibilityVisibleWhen(this.mboundView14.getRoot(), Boolean.valueOf(hasContent3));
                                this.mboundView14.setViewModel(snapShotViewModel);
                            }
                            if ((j & 193) != 0) {
                                JavaBindingAdapters.setVisibilityVisibleWhen(this.mboundView15.getRoot(), Boolean.valueOf(hasContent));
                                this.mboundView15.setViewModel(diagnosticsReportSummaryRequestDetailsViewModel);
                            }
                            executeBindingsOn(this.mboundView11);
                            executeBindingsOn(this.mboundView12);
                            executeBindingsOn(this.mboundView13);
                            executeBindingsOn(this.mboundView14);
                            executeBindingsOn(this.mboundView15);
                        }
                        DiagnosticsReportSummaryRequestDetailsViewModel diagnosticsReportSummaryRequestDetailsViewModel4 = requestDetailsViewModel;
                        diagnosticsReportSummaryScanInfoViewModel = scanViewModel;
                        z = hasContent5;
                        diagnosticsReportSummaryRequestDetailsViewModel = diagnosticsReportSummaryRequestDetailsViewModel4;
                        techViewModel = null;
                    } else {
                        j2 = 194;
                        snapShotViewModel = null;
                    }
                    if ((j & j4) != 0) {
                        techViewModel = diagnosticsScanReportSummaryViewModel != null ? diagnosticsScanReportSummaryViewModel.getTechViewModel() : null;
                        updateRegistration(4, techViewModel);
                        if (techViewModel != null) {
                            DiagnosticsReportSummaryRequestDetailsViewModel diagnosticsReportSummaryRequestDetailsViewModel5 = requestDetailsViewModel;
                            diagnosticsReportSummaryScanInfoViewModel = scanViewModel;
                            z = hasContent5;
                            diagnosticsReportSummaryRequestDetailsViewModel = diagnosticsReportSummaryRequestDetailsViewModel5;
                            hasContent4 = techViewModel.getHasContent();
                        } else {
                            DiagnosticsReportSummaryRequestDetailsViewModel diagnosticsReportSummaryRequestDetailsViewModel6 = requestDetailsViewModel;
                            diagnosticsReportSummaryScanInfoViewModel = scanViewModel;
                            z = hasContent5;
                            diagnosticsReportSummaryRequestDetailsViewModel = diagnosticsReportSummaryRequestDetailsViewModel6;
                        }
                        if ((j & 196) != 0) {
                            JavaBindingAdapters.setVisibilityVisibleWhen(this.mboundView11.getRoot(), Boolean.valueOf(z));
                            this.mboundView11.setViewModel(overviewViewModel);
                        }
                        if (j5 != 0) {
                            this.mboundView11.setListener(diagnosticsScanReportListener);
                        }
                        if ((j & j2) != 0) {
                            JavaBindingAdapters.setVisibilityVisibleWhen(this.mboundView12.getRoot(), Boolean.valueOf(hasContent2));
                            this.mboundView12.setViewModel(diagnosticsReportSummaryScanInfoViewModel);
                        }
                        if ((j & j4) != 0) {
                            JavaBindingAdapters.setVisibilityVisibleWhen(this.mboundView13.getRoot(), Boolean.valueOf(hasContent4));
                            this.mboundView13.setViewModel(techViewModel);
                        }
                        if ((j & j3) != 0) {
                            JavaBindingAdapters.setVisibilityVisibleWhen(this.mboundView14.getRoot(), Boolean.valueOf(hasContent3));
                            this.mboundView14.setViewModel(snapShotViewModel);
                        }
                        if ((j & 193) != 0) {
                            JavaBindingAdapters.setVisibilityVisibleWhen(this.mboundView15.getRoot(), Boolean.valueOf(hasContent));
                            this.mboundView15.setViewModel(diagnosticsReportSummaryRequestDetailsViewModel);
                        }
                        executeBindingsOn(this.mboundView11);
                        executeBindingsOn(this.mboundView12);
                        executeBindingsOn(this.mboundView13);
                        executeBindingsOn(this.mboundView14);
                        executeBindingsOn(this.mboundView15);
                    }
                    DiagnosticsReportSummaryRequestDetailsViewModel diagnosticsReportSummaryRequestDetailsViewModel7 = requestDetailsViewModel;
                    diagnosticsReportSummaryScanInfoViewModel = scanViewModel;
                    z = hasContent5;
                    diagnosticsReportSummaryRequestDetailsViewModel = diagnosticsReportSummaryRequestDetailsViewModel7;
                    techViewModel = null;
                } else {
                    j4 = 208;
                    overviewViewModel = null;
                }
                if ((j & j3) != 0) {
                    if (diagnosticsScanReportSummaryViewModel != null) {
                        snapShotViewModel = diagnosticsScanReportSummaryViewModel.getSnapShotViewModel();
                    } else {
                        snapShotViewModel = null;
                    }
                    j2 = 194;
                    updateRegistration(3, snapShotViewModel);
                    if (snapShotViewModel != null) {
                    }
                    if ((j & j4) != 0) {
                        techViewModel = diagnosticsScanReportSummaryViewModel != null ? diagnosticsScanReportSummaryViewModel.getTechViewModel() : null;
                        updateRegistration(4, techViewModel);
                        if (techViewModel != null) {
                            DiagnosticsReportSummaryRequestDetailsViewModel diagnosticsReportSummaryRequestDetailsViewModel8 = requestDetailsViewModel;
                            diagnosticsReportSummaryScanInfoViewModel = scanViewModel;
                            z = hasContent5;
                            diagnosticsReportSummaryRequestDetailsViewModel = diagnosticsReportSummaryRequestDetailsViewModel8;
                            hasContent4 = techViewModel.getHasContent();
                        } else {
                            DiagnosticsReportSummaryRequestDetailsViewModel diagnosticsReportSummaryRequestDetailsViewModel9 = requestDetailsViewModel;
                            diagnosticsReportSummaryScanInfoViewModel = scanViewModel;
                            z = hasContent5;
                            diagnosticsReportSummaryRequestDetailsViewModel = diagnosticsReportSummaryRequestDetailsViewModel9;
                        }
                        if ((j & 196) != 0) {
                            JavaBindingAdapters.setVisibilityVisibleWhen(this.mboundView11.getRoot(), Boolean.valueOf(z));
                            this.mboundView11.setViewModel(overviewViewModel);
                        }
                        if (j5 != 0) {
                            this.mboundView11.setListener(diagnosticsScanReportListener);
                        }
                        if ((j & j2) != 0) {
                            JavaBindingAdapters.setVisibilityVisibleWhen(this.mboundView12.getRoot(), Boolean.valueOf(hasContent2));
                            this.mboundView12.setViewModel(diagnosticsReportSummaryScanInfoViewModel);
                        }
                        if ((j & j4) != 0) {
                            JavaBindingAdapters.setVisibilityVisibleWhen(this.mboundView13.getRoot(), Boolean.valueOf(hasContent4));
                            this.mboundView13.setViewModel(techViewModel);
                        }
                        if ((j & j3) != 0) {
                            JavaBindingAdapters.setVisibilityVisibleWhen(this.mboundView14.getRoot(), Boolean.valueOf(hasContent3));
                            this.mboundView14.setViewModel(snapShotViewModel);
                        }
                        if ((j & 193) != 0) {
                            JavaBindingAdapters.setVisibilityVisibleWhen(this.mboundView15.getRoot(), Boolean.valueOf(hasContent));
                            this.mboundView15.setViewModel(diagnosticsReportSummaryRequestDetailsViewModel);
                        }
                        executeBindingsOn(this.mboundView11);
                        executeBindingsOn(this.mboundView12);
                        executeBindingsOn(this.mboundView13);
                        executeBindingsOn(this.mboundView14);
                        executeBindingsOn(this.mboundView15);
                    }
                    DiagnosticsReportSummaryRequestDetailsViewModel diagnosticsReportSummaryRequestDetailsViewModel10 = requestDetailsViewModel;
                    diagnosticsReportSummaryScanInfoViewModel = scanViewModel;
                    z = hasContent5;
                    diagnosticsReportSummaryRequestDetailsViewModel = diagnosticsReportSummaryRequestDetailsViewModel10;
                    techViewModel = null;
                } else {
                    j2 = 194;
                    snapShotViewModel = null;
                }
                if ((j & j4) != 0) {
                    techViewModel = diagnosticsScanReportSummaryViewModel != null ? diagnosticsScanReportSummaryViewModel.getTechViewModel() : null;
                    updateRegistration(4, techViewModel);
                    if (techViewModel != null) {
                        DiagnosticsReportSummaryRequestDetailsViewModel diagnosticsReportSummaryRequestDetailsViewModel11 = requestDetailsViewModel;
                        diagnosticsReportSummaryScanInfoViewModel = scanViewModel;
                        z = hasContent5;
                        diagnosticsReportSummaryRequestDetailsViewModel = diagnosticsReportSummaryRequestDetailsViewModel11;
                        hasContent4 = techViewModel.getHasContent();
                    } else {
                        DiagnosticsReportSummaryRequestDetailsViewModel diagnosticsReportSummaryRequestDetailsViewModel12 = requestDetailsViewModel;
                        diagnosticsReportSummaryScanInfoViewModel = scanViewModel;
                        z = hasContent5;
                        diagnosticsReportSummaryRequestDetailsViewModel = diagnosticsReportSummaryRequestDetailsViewModel12;
                    }
                    if ((j & 196) != 0) {
                        JavaBindingAdapters.setVisibilityVisibleWhen(this.mboundView11.getRoot(), Boolean.valueOf(z));
                        this.mboundView11.setViewModel(overviewViewModel);
                    }
                    if (j5 != 0) {
                        this.mboundView11.setListener(diagnosticsScanReportListener);
                    }
                    if ((j & j2) != 0) {
                        JavaBindingAdapters.setVisibilityVisibleWhen(this.mboundView12.getRoot(), Boolean.valueOf(hasContent2));
                        this.mboundView12.setViewModel(diagnosticsReportSummaryScanInfoViewModel);
                    }
                    if ((j & j4) != 0) {
                        JavaBindingAdapters.setVisibilityVisibleWhen(this.mboundView13.getRoot(), Boolean.valueOf(hasContent4));
                        this.mboundView13.setViewModel(techViewModel);
                    }
                    if ((j & j3) != 0) {
                        JavaBindingAdapters.setVisibilityVisibleWhen(this.mboundView14.getRoot(), Boolean.valueOf(hasContent3));
                        this.mboundView14.setViewModel(snapShotViewModel);
                    }
                    if ((j & 193) != 0) {
                        JavaBindingAdapters.setVisibilityVisibleWhen(this.mboundView15.getRoot(), Boolean.valueOf(hasContent));
                        this.mboundView15.setViewModel(diagnosticsReportSummaryRequestDetailsViewModel);
                    }
                    executeBindingsOn(this.mboundView11);
                    executeBindingsOn(this.mboundView12);
                    executeBindingsOn(this.mboundView13);
                    executeBindingsOn(this.mboundView14);
                    executeBindingsOn(this.mboundView15);
                }
                DiagnosticsReportSummaryRequestDetailsViewModel diagnosticsReportSummaryRequestDetailsViewModel13 = requestDetailsViewModel;
                diagnosticsReportSummaryScanInfoViewModel = scanViewModel;
                z = hasContent5;
                diagnosticsReportSummaryRequestDetailsViewModel = diagnosticsReportSummaryRequestDetailsViewModel13;
                techViewModel = null;
            } else {
                j3 = 200;
                scanViewModel = null;
            }
            if ((j & 196) != 0) {
                if (diagnosticsScanReportSummaryViewModel != null) {
                    overviewViewModel = diagnosticsScanReportSummaryViewModel.getOverviewViewModel();
                } else {
                    overviewViewModel = null;
                }
                j4 = 208;
                updateRegistration(2, overviewViewModel);
                if (overviewViewModel != null) {
                }
                if ((j & j3) != 0) {
                    if (diagnosticsScanReportSummaryViewModel != null) {
                        snapShotViewModel = diagnosticsScanReportSummaryViewModel.getSnapShotViewModel();
                    } else {
                        snapShotViewModel = null;
                    }
                    j2 = 194;
                    updateRegistration(3, snapShotViewModel);
                    if (snapShotViewModel != null) {
                    }
                    if ((j & j4) != 0) {
                        techViewModel = diagnosticsScanReportSummaryViewModel != null ? diagnosticsScanReportSummaryViewModel.getTechViewModel() : null;
                        updateRegistration(4, techViewModel);
                        if (techViewModel != null) {
                            DiagnosticsReportSummaryRequestDetailsViewModel diagnosticsReportSummaryRequestDetailsViewModel14 = requestDetailsViewModel;
                            diagnosticsReportSummaryScanInfoViewModel = scanViewModel;
                            z = hasContent5;
                            diagnosticsReportSummaryRequestDetailsViewModel = diagnosticsReportSummaryRequestDetailsViewModel14;
                            hasContent4 = techViewModel.getHasContent();
                        } else {
                            DiagnosticsReportSummaryRequestDetailsViewModel diagnosticsReportSummaryRequestDetailsViewModel15 = requestDetailsViewModel;
                            diagnosticsReportSummaryScanInfoViewModel = scanViewModel;
                            z = hasContent5;
                            diagnosticsReportSummaryRequestDetailsViewModel = diagnosticsReportSummaryRequestDetailsViewModel15;
                        }
                        if ((j & 196) != 0) {
                            JavaBindingAdapters.setVisibilityVisibleWhen(this.mboundView11.getRoot(), Boolean.valueOf(z));
                            this.mboundView11.setViewModel(overviewViewModel);
                        }
                        if (j5 != 0) {
                            this.mboundView11.setListener(diagnosticsScanReportListener);
                        }
                        if ((j & j2) != 0) {
                            JavaBindingAdapters.setVisibilityVisibleWhen(this.mboundView12.getRoot(), Boolean.valueOf(hasContent2));
                            this.mboundView12.setViewModel(diagnosticsReportSummaryScanInfoViewModel);
                        }
                        if ((j & j4) != 0) {
                            JavaBindingAdapters.setVisibilityVisibleWhen(this.mboundView13.getRoot(), Boolean.valueOf(hasContent4));
                            this.mboundView13.setViewModel(techViewModel);
                        }
                        if ((j & j3) != 0) {
                            JavaBindingAdapters.setVisibilityVisibleWhen(this.mboundView14.getRoot(), Boolean.valueOf(hasContent3));
                            this.mboundView14.setViewModel(snapShotViewModel);
                        }
                        if ((j & 193) != 0) {
                            JavaBindingAdapters.setVisibilityVisibleWhen(this.mboundView15.getRoot(), Boolean.valueOf(hasContent));
                            this.mboundView15.setViewModel(diagnosticsReportSummaryRequestDetailsViewModel);
                        }
                        executeBindingsOn(this.mboundView11);
                        executeBindingsOn(this.mboundView12);
                        executeBindingsOn(this.mboundView13);
                        executeBindingsOn(this.mboundView14);
                        executeBindingsOn(this.mboundView15);
                    }
                    DiagnosticsReportSummaryRequestDetailsViewModel diagnosticsReportSummaryRequestDetailsViewModel16 = requestDetailsViewModel;
                    diagnosticsReportSummaryScanInfoViewModel = scanViewModel;
                    z = hasContent5;
                    diagnosticsReportSummaryRequestDetailsViewModel = diagnosticsReportSummaryRequestDetailsViewModel16;
                    techViewModel = null;
                } else {
                    j2 = 194;
                    snapShotViewModel = null;
                }
                if ((j & j4) != 0) {
                    techViewModel = diagnosticsScanReportSummaryViewModel != null ? diagnosticsScanReportSummaryViewModel.getTechViewModel() : null;
                    updateRegistration(4, techViewModel);
                    if (techViewModel != null) {
                        DiagnosticsReportSummaryRequestDetailsViewModel diagnosticsReportSummaryRequestDetailsViewModel17 = requestDetailsViewModel;
                        diagnosticsReportSummaryScanInfoViewModel = scanViewModel;
                        z = hasContent5;
                        diagnosticsReportSummaryRequestDetailsViewModel = diagnosticsReportSummaryRequestDetailsViewModel17;
                        hasContent4 = techViewModel.getHasContent();
                    } else {
                        DiagnosticsReportSummaryRequestDetailsViewModel diagnosticsReportSummaryRequestDetailsViewModel18 = requestDetailsViewModel;
                        diagnosticsReportSummaryScanInfoViewModel = scanViewModel;
                        z = hasContent5;
                        diagnosticsReportSummaryRequestDetailsViewModel = diagnosticsReportSummaryRequestDetailsViewModel18;
                    }
                    if ((j & 196) != 0) {
                        JavaBindingAdapters.setVisibilityVisibleWhen(this.mboundView11.getRoot(), Boolean.valueOf(z));
                        this.mboundView11.setViewModel(overviewViewModel);
                    }
                    if (j5 != 0) {
                        this.mboundView11.setListener(diagnosticsScanReportListener);
                    }
                    if ((j & j2) != 0) {
                        JavaBindingAdapters.setVisibilityVisibleWhen(this.mboundView12.getRoot(), Boolean.valueOf(hasContent2));
                        this.mboundView12.setViewModel(diagnosticsReportSummaryScanInfoViewModel);
                    }
                    if ((j & j4) != 0) {
                        JavaBindingAdapters.setVisibilityVisibleWhen(this.mboundView13.getRoot(), Boolean.valueOf(hasContent4));
                        this.mboundView13.setViewModel(techViewModel);
                    }
                    if ((j & j3) != 0) {
                        JavaBindingAdapters.setVisibilityVisibleWhen(this.mboundView14.getRoot(), Boolean.valueOf(hasContent3));
                        this.mboundView14.setViewModel(snapShotViewModel);
                    }
                    if ((j & 193) != 0) {
                        JavaBindingAdapters.setVisibilityVisibleWhen(this.mboundView15.getRoot(), Boolean.valueOf(hasContent));
                        this.mboundView15.setViewModel(diagnosticsReportSummaryRequestDetailsViewModel);
                    }
                    executeBindingsOn(this.mboundView11);
                    executeBindingsOn(this.mboundView12);
                    executeBindingsOn(this.mboundView13);
                    executeBindingsOn(this.mboundView14);
                    executeBindingsOn(this.mboundView15);
                }
                DiagnosticsReportSummaryRequestDetailsViewModel diagnosticsReportSummaryRequestDetailsViewModel19 = requestDetailsViewModel;
                diagnosticsReportSummaryScanInfoViewModel = scanViewModel;
                z = hasContent5;
                diagnosticsReportSummaryRequestDetailsViewModel = diagnosticsReportSummaryRequestDetailsViewModel19;
                techViewModel = null;
            } else {
                j4 = 208;
                overviewViewModel = null;
            }
            if ((j & j3) != 0) {
                if (diagnosticsScanReportSummaryViewModel != null) {
                    snapShotViewModel = diagnosticsScanReportSummaryViewModel.getSnapShotViewModel();
                } else {
                    snapShotViewModel = null;
                }
                j2 = 194;
                updateRegistration(3, snapShotViewModel);
                if (snapShotViewModel != null) {
                }
                if ((j & j4) != 0) {
                    techViewModel = diagnosticsScanReportSummaryViewModel != null ? diagnosticsScanReportSummaryViewModel.getTechViewModel() : null;
                    updateRegistration(4, techViewModel);
                    if (techViewModel != null) {
                        DiagnosticsReportSummaryRequestDetailsViewModel diagnosticsReportSummaryRequestDetailsViewModel110 = requestDetailsViewModel;
                        diagnosticsReportSummaryScanInfoViewModel = scanViewModel;
                        z = hasContent5;
                        diagnosticsReportSummaryRequestDetailsViewModel = diagnosticsReportSummaryRequestDetailsViewModel110;
                        hasContent4 = techViewModel.getHasContent();
                    } else {
                        DiagnosticsReportSummaryRequestDetailsViewModel diagnosticsReportSummaryRequestDetailsViewModel111 = requestDetailsViewModel;
                        diagnosticsReportSummaryScanInfoViewModel = scanViewModel;
                        z = hasContent5;
                        diagnosticsReportSummaryRequestDetailsViewModel = diagnosticsReportSummaryRequestDetailsViewModel111;
                    }
                    if ((j & 196) != 0) {
                        JavaBindingAdapters.setVisibilityVisibleWhen(this.mboundView11.getRoot(), Boolean.valueOf(z));
                        this.mboundView11.setViewModel(overviewViewModel);
                    }
                    if (j5 != 0) {
                        this.mboundView11.setListener(diagnosticsScanReportListener);
                    }
                    if ((j & j2) != 0) {
                        JavaBindingAdapters.setVisibilityVisibleWhen(this.mboundView12.getRoot(), Boolean.valueOf(hasContent2));
                        this.mboundView12.setViewModel(diagnosticsReportSummaryScanInfoViewModel);
                    }
                    if ((j & j4) != 0) {
                        JavaBindingAdapters.setVisibilityVisibleWhen(this.mboundView13.getRoot(), Boolean.valueOf(hasContent4));
                        this.mboundView13.setViewModel(techViewModel);
                    }
                    if ((j & j3) != 0) {
                        JavaBindingAdapters.setVisibilityVisibleWhen(this.mboundView14.getRoot(), Boolean.valueOf(hasContent3));
                        this.mboundView14.setViewModel(snapShotViewModel);
                    }
                    if ((j & 193) != 0) {
                        JavaBindingAdapters.setVisibilityVisibleWhen(this.mboundView15.getRoot(), Boolean.valueOf(hasContent));
                        this.mboundView15.setViewModel(diagnosticsReportSummaryRequestDetailsViewModel);
                    }
                    executeBindingsOn(this.mboundView11);
                    executeBindingsOn(this.mboundView12);
                    executeBindingsOn(this.mboundView13);
                    executeBindingsOn(this.mboundView14);
                    executeBindingsOn(this.mboundView15);
                }
                DiagnosticsReportSummaryRequestDetailsViewModel diagnosticsReportSummaryRequestDetailsViewModel112 = requestDetailsViewModel;
                diagnosticsReportSummaryScanInfoViewModel = scanViewModel;
                z = hasContent5;
                diagnosticsReportSummaryRequestDetailsViewModel = diagnosticsReportSummaryRequestDetailsViewModel112;
                techViewModel = null;
            } else {
                j2 = 194;
                snapShotViewModel = null;
            }
            if ((j & j4) != 0) {
                techViewModel = diagnosticsScanReportSummaryViewModel != null ? diagnosticsScanReportSummaryViewModel.getTechViewModel() : null;
                updateRegistration(4, techViewModel);
                if (techViewModel != null) {
                    DiagnosticsReportSummaryRequestDetailsViewModel diagnosticsReportSummaryRequestDetailsViewModel113 = requestDetailsViewModel;
                    diagnosticsReportSummaryScanInfoViewModel = scanViewModel;
                    z = hasContent5;
                    diagnosticsReportSummaryRequestDetailsViewModel = diagnosticsReportSummaryRequestDetailsViewModel113;
                    hasContent4 = techViewModel.getHasContent();
                } else {
                    DiagnosticsReportSummaryRequestDetailsViewModel diagnosticsReportSummaryRequestDetailsViewModel114 = requestDetailsViewModel;
                    diagnosticsReportSummaryScanInfoViewModel = scanViewModel;
                    z = hasContent5;
                    diagnosticsReportSummaryRequestDetailsViewModel = diagnosticsReportSummaryRequestDetailsViewModel114;
                }
                if ((j & 196) != 0) {
                    JavaBindingAdapters.setVisibilityVisibleWhen(this.mboundView11.getRoot(), Boolean.valueOf(z));
                    this.mboundView11.setViewModel(overviewViewModel);
                }
                if (j5 != 0) {
                    this.mboundView11.setListener(diagnosticsScanReportListener);
                }
                if ((j & j2) != 0) {
                    JavaBindingAdapters.setVisibilityVisibleWhen(this.mboundView12.getRoot(), Boolean.valueOf(hasContent2));
                    this.mboundView12.setViewModel(diagnosticsReportSummaryScanInfoViewModel);
                }
                if ((j & j4) != 0) {
                    JavaBindingAdapters.setVisibilityVisibleWhen(this.mboundView13.getRoot(), Boolean.valueOf(hasContent4));
                    this.mboundView13.setViewModel(techViewModel);
                }
                if ((j & j3) != 0) {
                    JavaBindingAdapters.setVisibilityVisibleWhen(this.mboundView14.getRoot(), Boolean.valueOf(hasContent3));
                    this.mboundView14.setViewModel(snapShotViewModel);
                }
                if ((j & 193) != 0) {
                    JavaBindingAdapters.setVisibilityVisibleWhen(this.mboundView15.getRoot(), Boolean.valueOf(hasContent));
                    this.mboundView15.setViewModel(diagnosticsReportSummaryRequestDetailsViewModel);
                }
                executeBindingsOn(this.mboundView11);
                executeBindingsOn(this.mboundView12);
                executeBindingsOn(this.mboundView13);
                executeBindingsOn(this.mboundView14);
                executeBindingsOn(this.mboundView15);
            }
            DiagnosticsReportSummaryRequestDetailsViewModel diagnosticsReportSummaryRequestDetailsViewModel115 = requestDetailsViewModel;
            diagnosticsReportSummaryScanInfoViewModel = scanViewModel;
            z = hasContent5;
            diagnosticsReportSummaryRequestDetailsViewModel = diagnosticsReportSummaryRequestDetailsViewModel115;
            techViewModel = null;
        } else {
            j2 = 194;
            j3 = 200;
            j4 = 208;
            diagnosticsReportSummaryScanInfoViewModel = null;
            techViewModel = null;
            overviewViewModel = null;
            diagnosticsReportSummaryRequestDetailsViewModel = null;
            snapShotViewModel = null;
            z = false;
            hasContent = false;
            hasContent2 = false;
            hasContent3 = false;
        }
        hasContent4 = false;
        if ((j & 196) != 0) {
            JavaBindingAdapters.setVisibilityVisibleWhen(this.mboundView11.getRoot(), Boolean.valueOf(z));
            this.mboundView11.setViewModel(overviewViewModel);
        }
        if (j5 != 0) {
            this.mboundView11.setListener(diagnosticsScanReportListener);
        }
        if ((j & j2) != 0) {
            JavaBindingAdapters.setVisibilityVisibleWhen(this.mboundView12.getRoot(), Boolean.valueOf(hasContent2));
            this.mboundView12.setViewModel(diagnosticsReportSummaryScanInfoViewModel);
        }
        if ((j & j4) != 0) {
            JavaBindingAdapters.setVisibilityVisibleWhen(this.mboundView13.getRoot(), Boolean.valueOf(hasContent4));
            this.mboundView13.setViewModel(techViewModel);
        }
        if ((j & j3) != 0) {
            JavaBindingAdapters.setVisibilityVisibleWhen(this.mboundView14.getRoot(), Boolean.valueOf(hasContent3));
            this.mboundView14.setViewModel(snapShotViewModel);
        }
        if ((j & 193) != 0) {
            JavaBindingAdapters.setVisibilityVisibleWhen(this.mboundView15.getRoot(), Boolean.valueOf(hasContent));
            this.mboundView15.setViewModel(diagnosticsReportSummaryRequestDetailsViewModel);
        }
        executeBindingsOn(this.mboundView11);
        executeBindingsOn(this.mboundView12);
        executeBindingsOn(this.mboundView13);
        executeBindingsOn(this.mboundView14);
        executeBindingsOn(this.mboundView15);
    }
}
