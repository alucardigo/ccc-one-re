package com.cccis.cccone.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.TextViewBindingAdapter;
import com.cccis.cccone.R;
import com.cccis.cccone.generated.callback.OnClickListener;
import com.cccis.cccone.views.diagnostic.history.report.summary.scanInfo.DiagnosticsReportSummaryScanInfoViewModel;
import com.cccis.framework.ui.databinding.JavaBindingAdapters;

/* JADX INFO: loaded from: classes6.dex */
public class DiagnosticDetailSummaryScanCellBindingImpl extends DiagnosticDetailSummaryScanCellBinding implements OnClickListener.Listener {
    private static final ViewDataBinding.IncludedLayouts sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private final View.OnClickListener mCallback39;
    private long mDirtyFlags;
    private final CardView mboundView0;
    private final TextView mboundView10;
    private final TextView mboundView12;
    private final TextView mboundView14;
    private final TextView mboundView16;
    private final TextView mboundView2;
    private final TextView mboundView4;
    private final TextView mboundView6;
    private final TextView mboundView8;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.scanTitleGuideline, 19);
        sparseIntArray.put(R.id.scanCardDivider, 20);
    }

    public DiagnosticDetailSummaryScanCellBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 21, sIncludes, sViewsWithIds));
    }

    private DiagnosticDetailSummaryScanCellBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 1, (ImageView) objArr[18], (LinearLayout) objArr[11], (LinearLayout) objArr[9], (LinearLayout) objArr[13], (LinearLayout) objArr[17], (LinearLayout) objArr[15], (LinearLayout) objArr[3], (View) objArr[20], (LinearLayout) objArr[1], (Guideline) objArr[19], (LinearLayout) objArr[5], (LinearLayout) objArr[7]);
        this.mDirtyFlags = -1L;
        this.codeExpandArrow.setTag(null);
        this.deviceIdView.setTag(null);
        this.deviceNameView.setTag(null);
        this.deviceVersionView.setTag(null);
        this.expandFooter.setTag(null);
        this.firmwareView.setTag(null);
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
        TextView textView4 = (TextView) objArr[16];
        this.mboundView16 = textView4;
        textView4.setTag(null);
        TextView textView5 = (TextView) objArr[2];
        this.mboundView2 = textView5;
        textView5.setTag(null);
        TextView textView6 = (TextView) objArr[4];
        this.mboundView4 = textView6;
        textView6.setTag(null);
        TextView textView7 = (TextView) objArr[6];
        this.mboundView6 = textView7;
        textView7.setTag(null);
        TextView textView8 = (TextView) objArr[8];
        this.mboundView8 = textView8;
        textView8.setTag(null);
        this.providerNameView.setTag(null);
        this.scanPhaseView.setTag(null);
        this.vehicleInfoView.setTag(null);
        this.vinView.setTag(null);
        setRootTag(view);
        this.mCallback39 = new OnClickListener(this, 1);
        invalidateAll();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.mDirtyFlags = 16L;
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
        if (38 != i) {
            return false;
        }
        setViewModel((DiagnosticsReportSummaryScanInfoViewModel) obj);
        return true;
    }

    @Override // com.cccis.cccone.databinding.DiagnosticDetailSummaryScanCellBinding
    public void setViewModel(DiagnosticsReportSummaryScanInfoViewModel diagnosticsReportSummaryScanInfoViewModel) {
        updateRegistration(0, diagnosticsReportSummaryScanInfoViewModel);
        this.mViewModel = diagnosticsReportSummaryScanInfoViewModel;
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
        return onChangeViewModel((DiagnosticsReportSummaryScanInfoViewModel) obj, i2);
    }

    private boolean onChangeViewModel(DiagnosticsReportSummaryScanInfoViewModel diagnosticsReportSummaryScanInfoViewModel, int i) {
        if (i == 0) {
            synchronized (this) {
                this.mDirtyFlags |= 1;
            }
            return true;
        }
        if (i == 17) {
            synchronized (this) {
                this.mDirtyFlags |= 2;
            }
            return true;
        }
        if (i == 15) {
            synchronized (this) {
                this.mDirtyFlags |= 4;
            }
            return true;
        }
        if (i != 16) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 8;
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00df  */
    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j;
        long j2;
        String str;
        String deviceVersion;
        String str2;
        String str3;
        String str4;
        int i;
        boolean z;
        boolean z2;
        boolean providerNameIsVisible;
        boolean zIsExpandable;
        boolean vehicleInfoIsVisible;
        boolean firmwareIsVisible;
        boolean vinIsVisible;
        boolean deviceVersionIsVisible;
        boolean deviceNameIsVisible;
        long j3;
        String str5;
        String str6;
        String firmware;
        String scanPhaseDisplay;
        String deviceName;
        String vin;
        String providerName;
        String vehicleInfo;
        String deviceId;
        int i2;
        synchronized (this) {
            j = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        DiagnosticsReportSummaryScanInfoViewModel diagnosticsReportSummaryScanInfoViewModel = this.mViewModel;
        String str7 = null;
        if ((31 & j) != 0) {
            if ((j & 17) == 0 || diagnosticsReportSummaryScanInfoViewModel == null) {
                deviceVersion = null;
                firmware = null;
                scanPhaseDisplay = null;
                deviceName = null;
                vin = null;
                providerName = null;
                vehicleInfo = null;
                deviceId = null;
            } else {
                deviceVersion = diagnosticsReportSummaryScanInfoViewModel.getDeviceVersion();
                firmware = diagnosticsReportSummaryScanInfoViewModel.getFirmware();
                scanPhaseDisplay = diagnosticsReportSummaryScanInfoViewModel.getScanPhaseDisplay();
                deviceName = diagnosticsReportSummaryScanInfoViewModel.getDeviceName();
                vin = diagnosticsReportSummaryScanInfoViewModel.getVin();
                providerName = diagnosticsReportSummaryScanInfoViewModel.getProviderName();
                vehicleInfo = diagnosticsReportSummaryScanInfoViewModel.getVehicleInfo();
                deviceId = diagnosticsReportSummaryScanInfoViewModel.getDeviceId();
            }
            long j4 = j & 25;
            if (j4 != 0) {
                boolean zIsExpanded = diagnosticsReportSummaryScanInfoViewModel != null ? diagnosticsReportSummaryScanInfoViewModel.getIsExpanded() : false;
                if (j4 != 0) {
                    j |= zIsExpanded ? 64L : 32L;
                }
                i2 = zIsExpanded ? 90 : -90;
            } else {
                i2 = 0;
            }
            zIsExpandable = ((j & 21) == 0 || diagnosticsReportSummaryScanInfoViewModel == null) ? false : diagnosticsReportSummaryScanInfoViewModel.getIsExpandable();
            if ((j & 19) == 0) {
                vehicleInfoIsVisible = false;
                firmwareIsVisible = false;
                vinIsVisible = false;
                deviceVersionIsVisible = false;
                deviceNameIsVisible = false;
                str7 = deviceName;
                str = deviceId;
                z2 = false;
                String str8 = vehicleInfo;
                z = false;
                int i3 = i2;
                providerNameIsVisible = false;
                str5 = firmware;
                j3 = 0;
                str6 = scanPhaseDisplay;
                str2 = providerName;
                str3 = str8;
                str4 = vin;
                j2 = 19;
                i = i3;
            } else {
                DiagnosticsReportSummaryScanInfoViewModel.FieldVisibilityState fields = diagnosticsReportSummaryScanInfoViewModel != null ? diagnosticsReportSummaryScanInfoViewModel.getFields() : null;
                if (fields != null) {
                    boolean scanPhaseDisplayIsVisible = fields.getScanPhaseDisplayIsVisible();
                    boolean deviceIdIsVisible = fields.getDeviceIdIsVisible();
                    vehicleInfoIsVisible = fields.getVehicleInfoIsVisible();
                    firmwareIsVisible = fields.getFirmwareIsVisible();
                    vinIsVisible = fields.getVinIsVisible();
                    deviceVersionIsVisible = fields.getDeviceVersionIsVisible();
                    deviceNameIsVisible = fields.getDeviceNameIsVisible();
                    String str9 = deviceId;
                    z2 = deviceIdIsVisible;
                    str = str9;
                    int i4 = i2;
                    providerNameIsVisible = fields.getProviderNameIsVisible();
                    str7 = deviceName;
                    String str10 = vehicleInfo;
                    z = scanPhaseDisplayIsVisible;
                    str5 = firmware;
                    j3 = 0;
                    str6 = scanPhaseDisplay;
                    str2 = providerName;
                    str3 = str10;
                    str4 = vin;
                    j2 = 19;
                    i = i4;
                } else {
                    vehicleInfoIsVisible = false;
                    firmwareIsVisible = false;
                    vinIsVisible = false;
                    deviceVersionIsVisible = false;
                    deviceNameIsVisible = false;
                    str7 = deviceName;
                    str = deviceId;
                    z2 = false;
                    String str11 = vehicleInfo;
                    z = false;
                    int i5 = i2;
                    providerNameIsVisible = false;
                    str5 = firmware;
                    j3 = 0;
                    str6 = scanPhaseDisplay;
                    str2 = providerName;
                    str3 = str11;
                    str4 = vin;
                    j2 = 19;
                    i = i5;
                }
            }
        } else {
            j2 = 19;
            str = null;
            deviceVersion = null;
            str2 = null;
            str3 = null;
            str4 = null;
            i = 0;
            z = false;
            z2 = false;
            providerNameIsVisible = false;
            zIsExpandable = false;
            vehicleInfoIsVisible = false;
            firmwareIsVisible = false;
            vinIsVisible = false;
            deviceVersionIsVisible = false;
            deviceNameIsVisible = false;
            j3 = 0;
            str5 = null;
            str6 = null;
        }
        if ((25 & j) != j3 && getBuildSdkInt() >= 11) {
            this.codeExpandArrow.setRotation(i);
        }
        if ((j & j2) != j3) {
            JavaBindingAdapters.setVisibilityVisibleWhen(this.deviceIdView, Boolean.valueOf(z2));
            JavaBindingAdapters.setVisibilityVisibleWhen(this.deviceNameView, Boolean.valueOf(deviceNameIsVisible));
            JavaBindingAdapters.setVisibilityVisibleWhen(this.deviceVersionView, Boolean.valueOf(deviceVersionIsVisible));
            JavaBindingAdapters.setVisibilityVisibleWhen(this.firmwareView, Boolean.valueOf(firmwareIsVisible));
            JavaBindingAdapters.setVisibilityVisibleWhen(this.providerNameView, Boolean.valueOf(providerNameIsVisible));
            JavaBindingAdapters.setVisibilityVisibleWhen(this.scanPhaseView, Boolean.valueOf(z));
            JavaBindingAdapters.setVisibilityVisibleWhen(this.vehicleInfoView, Boolean.valueOf(vehicleInfoIsVisible));
            JavaBindingAdapters.setVisibilityVisibleWhen(this.vinView, Boolean.valueOf(vinIsVisible));
        }
        if ((j & 21) != j3) {
            JavaBindingAdapters.setVisibilityVisibleWhen(this.expandFooter, Boolean.valueOf(zIsExpandable));
        }
        if ((16 & j) != j3) {
            this.expandFooter.setOnClickListener(this.mCallback39);
        }
        if ((j & 17) != j3) {
            TextViewBindingAdapter.setText(this.mboundView10, str7);
            TextViewBindingAdapter.setText(this.mboundView12, str);
            TextViewBindingAdapter.setText(this.mboundView14, deviceVersion);
            TextViewBindingAdapter.setText(this.mboundView16, str5);
            TextViewBindingAdapter.setText(this.mboundView2, str6);
            TextViewBindingAdapter.setText(this.mboundView4, str2);
            TextViewBindingAdapter.setText(this.mboundView6, str3);
            TextViewBindingAdapter.setText(this.mboundView8, str4);
        }
    }

    @Override // com.cccis.cccone.generated.callback.OnClickListener.Listener
    public final void _internalCallbackOnClick(int i, View view) {
        DiagnosticsReportSummaryScanInfoViewModel diagnosticsReportSummaryScanInfoViewModel = this.mViewModel;
        if (diagnosticsReportSummaryScanInfoViewModel != null) {
            diagnosticsReportSummaryScanInfoViewModel.onExpanderPressed();
        }
    }
}
