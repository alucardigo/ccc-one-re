package com.cccis.cccone.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.TextViewBindingAdapter;
import com.cccis.cccone.R;
import com.cccis.cccone.generated.callback.OnClickListener;
import com.cccis.cccone.views.diagnostic.history.report.DiagnosticsScanReportListener;
import com.cccis.cccone.views.diagnostic.history.report.summary.overview.DiagnosticsReportSummaryOverviewViewModel;
import com.cccis.framework.ui.databinding.JavaBindingAdapters;

/* JADX INFO: loaded from: classes6.dex */
public class DiagnosticDetailSummaryOverviewCellBindingImpl extends DiagnosticDetailSummaryOverviewCellBinding implements OnClickListener.Listener {
    private static final ViewDataBinding.IncludedLayouts sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private final View.OnClickListener mCallback43;
    private final View.OnClickListener mCallback44;
    private long mDirtyFlags;
    private final CardView mboundView0;
    private final TextView mboundView10;
    private final TextView mboundView12;
    private final TextView mboundView14;
    private final TextView mboundView2;
    private final TextView mboundView6;
    private final TextView mboundView8;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.overviewTitleGuideline, 18);
        sparseIntArray.put(R.id.overviewCardDivider, 19);
    }

    public DiagnosticDetailSummaryOverviewCellBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 20, sIncludes, sViewsWithIds));
    }

    private DiagnosticDetailSummaryOverviewCellBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 1, (TextView) objArr[15], (ImageView) objArr[17], (TextView) objArr[3], (RelativeLayout) objArr[1], (LinearLayout) objArr[7], (LinearLayout) objArr[16], (LinearLayout) objArr[13], (View) objArr[19], (Guideline) objArr[18], (ImageView) objArr[4], (LinearLayout) objArr[5], (LinearLayout) objArr[11], (LinearLayout) objArr[9]);
        this.mDirtyFlags = -1L;
        this.airbagDeployedView.setTag(null);
        this.codeExpandArrow.setTag(null);
        this.dtcCountBadge.setTag(null);
        this.dtcView.setTag(null);
        this.estimatorView.setTag(null);
        this.expandFooter.setTag(null);
        CardView cardView = (CardView) objArr[0];
        this.mboundView0 = cardView;
        cardView.setTag(null);
        TextView textView = (TextView) objArr[10];
        this.mboundView10 = textView;
        textView.setTag(null);
        TextView textView2 = (TextView) objArr[12];
        this.mboundView12 = textView2;
        textView2.setTag(null);
        TextView textView3 = (TextView) objArr[14];
        this.mboundView14 = textView3;
        textView3.setTag(null);
        TextView textView4 = (TextView) objArr[2];
        this.mboundView2 = textView4;
        textView4.setTag(null);
        TextView textView5 = (TextView) objArr[6];
        this.mboundView6 = textView5;
        textView5.setTag(null);
        TextView textView6 = (TextView) objArr[8];
        this.mboundView8 = textView6;
        textView6.setTag(null);
        this.odometerView.setTag(null);
        this.rightArrow.setTag(null);
        this.roNumberView.setTag(null);
        this.scanCompletedDateView.setTag(null);
        this.scanStartedDateView.setTag(null);
        setRootTag(view);
        this.mCallback43 = new OnClickListener(this, 1);
        this.mCallback44 = new OnClickListener(this, 2);
        invalidateAll();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.mDirtyFlags = 32L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.mDirtyFlags != 0;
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
        setViewModel((DiagnosticsReportSummaryOverviewViewModel) obj);
        return true;
    }

    @Override // com.cccis.cccone.databinding.DiagnosticDetailSummaryOverviewCellBinding
    public void setListener(DiagnosticsScanReportListener diagnosticsScanReportListener) {
        this.mListener = diagnosticsScanReportListener;
        synchronized (this) {
            this.mDirtyFlags |= 2;
        }
        notifyPropertyChanged(22);
        super.requestRebind();
    }

    @Override // com.cccis.cccone.databinding.DiagnosticDetailSummaryOverviewCellBinding
    public void setViewModel(DiagnosticsReportSummaryOverviewViewModel diagnosticsReportSummaryOverviewViewModel) {
        updateRegistration(0, diagnosticsReportSummaryOverviewViewModel);
        this.mViewModel = diagnosticsReportSummaryOverviewViewModel;
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        notifyPropertyChanged(38);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i, Object obj, int i2) {
        if (i != 0) {
            return false;
        }
        return onChangeViewModel((DiagnosticsReportSummaryOverviewViewModel) obj, i2);
    }

    private boolean onChangeViewModel(DiagnosticsReportSummaryOverviewViewModel diagnosticsReportSummaryOverviewViewModel, int i) {
        if (i == 0) {
            synchronized (this) {
                this.mDirtyFlags |= 1;
            }
            return true;
        }
        if (i == 17) {
            synchronized (this) {
                this.mDirtyFlags |= 4;
            }
            return true;
        }
        if (i == 15) {
            synchronized (this) {
                this.mDirtyFlags |= 8;
            }
            return true;
        }
        if (i != 16) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 16;
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:47:0x00e1  */
    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j;
        long j2;
        String roNumber;
        String str;
        String odometer;
        boolean z;
        int i;
        boolean z2;
        boolean estimatorDisplayNameIsVisible;
        boolean z3;
        boolean z4;
        boolean zIsExpandable;
        boolean scanCompletedDateTimeIsVisible;
        boolean odometerIsVisible;
        boolean scanStartedDateTimeIsVisible;
        long j3;
        String string;
        String scanCompletedDateTime;
        String estimatorDisplayName;
        boolean z5;
        boolean z6;
        int i2;
        int dtcCount;
        synchronized (this) {
            j = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        DiagnosticsScanReportListener diagnosticsScanReportListener = this.mListener;
        DiagnosticsReportSummaryOverviewViewModel diagnosticsReportSummaryOverviewViewModel = this.mViewModel;
        long j4 = 41;
        String scanStartedDateTime = null;
        if ((61 & j) != 0) {
            if ((j & 33) != 0) {
                if (diagnosticsReportSummaryOverviewViewModel != null) {
                    scanCompletedDateTime = diagnosticsReportSummaryOverviewViewModel.getScanCompletedDateTime();
                    odometer = diagnosticsReportSummaryOverviewViewModel.getOdometer();
                    dtcCount = diagnosticsReportSummaryOverviewViewModel.getDtcCount();
                    scanStartedDateTime = diagnosticsReportSummaryOverviewViewModel.getScanStartedDateTime();
                    roNumber = diagnosticsReportSummaryOverviewViewModel.getRoNumber();
                    estimatorDisplayName = diagnosticsReportSummaryOverviewViewModel.getEstimatorDisplayName();
                } else {
                    scanCompletedDateTime = null;
                    odometer = null;
                    scanStartedDateTime = null;
                    roNumber = null;
                    estimatorDisplayName = null;
                    dtcCount = 0;
                }
                z6 = dtcCount == 0;
                z5 = dtcCount > 0;
                string = Integer.toString(dtcCount);
            } else {
                scanCompletedDateTime = null;
                odometer = null;
                string = null;
                scanStartedDateTime = null;
                roNumber = null;
                estimatorDisplayName = null;
                z5 = false;
                z6 = false;
            }
            long j5 = j & 49;
            if (j5 != 0) {
                boolean zIsExpanded = diagnosticsReportSummaryOverviewViewModel != null ? diagnosticsReportSummaryOverviewViewModel.getIsExpanded() : false;
                if (j5 != 0) {
                    j |= zIsExpanded ? 128L : 64L;
                }
                i2 = zIsExpanded ? 90 : -90;
            } else {
                i2 = 0;
            }
            zIsExpandable = ((j & 41) == 0 || diagnosticsReportSummaryOverviewViewModel == null) ? false : diagnosticsReportSummaryOverviewViewModel.getIsExpandable();
            if ((j & 37) == 0) {
                scanCompletedDateTimeIsVisible = false;
                odometerIsVisible = false;
                scanStartedDateTimeIsVisible = false;
                estimatorDisplayNameIsVisible = false;
                str = estimatorDisplayName;
                z = false;
                z3 = false;
                j3 = 0;
            } else {
                DiagnosticsReportSummaryOverviewViewModel.FieldVisibilityState fields = diagnosticsReportSummaryOverviewViewModel != null ? diagnosticsReportSummaryOverviewViewModel.getFields() : null;
                if (fields != null) {
                    boolean airbagDeployedIsVisible = fields.getAirbagDeployedIsVisible();
                    boolean roNumberIsVisible = fields.getRoNumberIsVisible();
                    scanCompletedDateTimeIsVisible = fields.getScanCompletedDateTimeIsVisible();
                    odometerIsVisible = fields.getOdometerIsVisible();
                    scanStartedDateTimeIsVisible = fields.getScanStartedDateTimeIsVisible();
                    String str2 = estimatorDisplayName;
                    z3 = roNumberIsVisible;
                    estimatorDisplayNameIsVisible = fields.getEstimatorDisplayNameIsVisible();
                    str = str2;
                    z = airbagDeployedIsVisible;
                    j3 = 0;
                } else {
                    scanCompletedDateTimeIsVisible = false;
                    odometerIsVisible = false;
                    scanStartedDateTimeIsVisible = false;
                    estimatorDisplayNameIsVisible = false;
                    str = estimatorDisplayName;
                    z = false;
                    z3 = false;
                    j3 = 0;
                }
            }
            int i3 = i2;
            z4 = z5;
            z2 = z6;
            j2 = 49;
            i = i3;
        } else {
            j4 = 41;
            j2 = 49;
            roNumber = null;
            str = null;
            odometer = null;
            z = false;
            i = 0;
            z2 = false;
            estimatorDisplayNameIsVisible = false;
            z3 = false;
            z4 = false;
            zIsExpandable = false;
            scanCompletedDateTimeIsVisible = false;
            odometerIsVisible = false;
            scanStartedDateTimeIsVisible = false;
            j3 = 0;
            string = null;
            scanCompletedDateTime = null;
        }
        if ((37 & j) != j3) {
            JavaBindingAdapters.setVisibilityVisibleWhen(this.airbagDeployedView, Boolean.valueOf(z));
            JavaBindingAdapters.setVisibilityVisibleWhen(this.estimatorView, Boolean.valueOf(estimatorDisplayNameIsVisible));
            JavaBindingAdapters.setVisibilityVisibleWhen(this.odometerView, Boolean.valueOf(odometerIsVisible));
            JavaBindingAdapters.setVisibilityVisibleWhen(this.roNumberView, Boolean.valueOf(z3));
            JavaBindingAdapters.setVisibilityVisibleWhen(this.scanCompletedDateView, Boolean.valueOf(scanCompletedDateTimeIsVisible));
            JavaBindingAdapters.setVisibilityVisibleWhen(this.scanStartedDateView, Boolean.valueOf(scanStartedDateTimeIsVisible));
        }
        if ((j & j2) != j3 && getBuildSdkInt() >= 11) {
            this.codeExpandArrow.setRotation(i);
        }
        if ((j & 33) != j3) {
            JavaBindingAdapters.setVisibilityVisibleWhen(this.dtcCountBadge, Boolean.valueOf(z4));
            TextViewBindingAdapter.setText(this.dtcCountBadge, string);
            TextViewBindingAdapter.setText(this.mboundView10, scanStartedDateTime);
            TextViewBindingAdapter.setText(this.mboundView12, scanCompletedDateTime);
            TextViewBindingAdapter.setText(this.mboundView14, odometer);
            JavaBindingAdapters.setVisibilityVisibleWhen(this.mboundView2, Boolean.valueOf(z2));
            TextViewBindingAdapter.setText(this.mboundView6, roNumber);
            TextViewBindingAdapter.setText(this.mboundView8, str);
            JavaBindingAdapters.setVisibilityVisibleWhen(this.rightArrow, Boolean.valueOf(z4));
        }
        if ((32 & j) != j3) {
            this.dtcView.setOnClickListener(this.mCallback43);
            this.expandFooter.setOnClickListener(this.mCallback44);
        }
        if ((j & j4) != j3) {
            JavaBindingAdapters.setVisibilityVisibleWhen(this.expandFooter, Boolean.valueOf(zIsExpandable));
        }
    }

    @Override // com.cccis.cccone.generated.callback.OnClickListener.Listener
    public final void _internalCallbackOnClick(int i, View view) {
        DiagnosticsReportSummaryOverviewViewModel diagnosticsReportSummaryOverviewViewModel;
        if (i != 1) {
            if (i == 2 && (diagnosticsReportSummaryOverviewViewModel = this.mViewModel) != null) {
                diagnosticsReportSummaryOverviewViewModel.onExpanderPressed();
                return;
            }
            return;
        }
        DiagnosticsScanReportListener diagnosticsScanReportListener = this.mListener;
        DiagnosticsReportSummaryOverviewViewModel diagnosticsReportSummaryOverviewViewModel2 = this.mViewModel;
        if (diagnosticsScanReportListener == null || diagnosticsReportSummaryOverviewViewModel2 == null) {
            return;
        }
        diagnosticsScanReportListener.navToCodesTab("", diagnosticsReportSummaryOverviewViewModel2.getDtcCount() > 0);
    }
}
