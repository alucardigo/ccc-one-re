package com.cccis.cccone.views.diagnostic.history.report.summary.scanInfo;

import androidx.databinding.Bindable;
import androidx.lifecycle.SavedStateHandle;
import com.cccis.cccone.domainObjects.rfcloud.diagnostics.DiagnosticsScanReport;
import com.cccis.cccone.views.diagnostic.history.report.summary.DiagnosticExpandableCardViewModel;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DiagnosticsReportSummaryScanInfoViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001:\u00011B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010%\u001a\u00020\"H\u0002J\b\u0010&\u001a\u00020\"H\u0002J\b\u0010'\u001a\u00020\"H\u0002J\b\u0010(\u001a\u00020\"H\u0002J\b\u0010)\u001a\u00020\"H\u0002J\b\u0010*\u001a\u00020\"H\u0002J\b\u0010+\u001a\u00020\"H\u0002J\b\u0010,\u001a\u00020\"H\u0002J\b\u0010-\u001a\u00020.H\u0014J\b\u0010/\u001a\u000200H\u0014R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\f\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u000e\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000bR\u0013\u0010\u0010\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000bR\u0013\u0010\u0012\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000bR\u0013\u0010\u0014\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000bR\u0013\u0010\u0016\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u000bR\u0013\u0010\u0018\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u000bR&\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001a\u001a\u00020\u001b8\u0007@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u0014\u0010!\u001a\u00020\"X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$¨\u00062"}, d2 = {"Lcom/cccis/cccone/views/diagnostic/history/report/summary/scanInfo/DiagnosticsReportSummaryScanInfoViewModel;", "Lcom/cccis/cccone/views/diagnostic/history/report/summary/DiagnosticExpandableCardViewModel;", "report", "Lcom/cccis/cccone/domainObjects/rfcloud/diagnostics/DiagnosticsScanReport;", "savedStateHandle", "Landroidx/lifecycle/SavedStateHandle;", "<init>", "(Lcom/cccis/cccone/domainObjects/rfcloud/diagnostics/DiagnosticsScanReport;Landroidx/lifecycle/SavedStateHandle;)V", "scanPhaseDisplay", "", "getScanPhaseDisplay", "()Ljava/lang/String;", "providerName", "getProviderName", "vehicleInfo", "getVehicleInfo", "vin", "getVin", "deviceName", "getDeviceName", "deviceId", "getDeviceId", "deviceVersion", "getDeviceVersion", "firmware", "getFirmware", "value", "Lcom/cccis/cccone/views/diagnostic/history/report/summary/scanInfo/DiagnosticsReportSummaryScanInfoViewModel$FieldVisibilityState;", "fields", "getFields", "()Lcom/cccis/cccone/views/diagnostic/history/report/summary/scanInfo/DiagnosticsReportSummaryScanInfoViewModel$FieldVisibilityState;", "setFields", "(Lcom/cccis/cccone/views/diagnostic/history/report/summary/scanInfo/DiagnosticsReportSummaryScanInfoViewModel$FieldVisibilityState;)V", "hasContent", "", "getHasContent", "()Z", "scanPhaseDisplayIsValid", "providerNameIsValid", "vehicleInfoIsValid", "vinIsValid", "deviceNameIsValid", "deviceIdIsValid", "deviceVersionIsValid", "firmwareIsValid", "updateAllFieldsVisibility", "", "getVisibleFieldCount", "", "FieldVisibilityState", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class DiagnosticsReportSummaryScanInfoViewModel extends DiagnosticExpandableCardViewModel {
    public static final int $stable = 8;
    private final String deviceId;
    private final String deviceName;
    private final String deviceVersion;
    private FieldVisibilityState fields;
    private final String firmware;
    private final boolean hasContent;
    private final String providerName;
    private final String scanPhaseDisplay;
    private final String vehicleInfo;
    private final String vin;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DiagnosticsReportSummaryScanInfoViewModel(DiagnosticsScanReport report, SavedStateHandle savedStateHandle) {
        super(0, 4, false, savedStateHandle, 5, null);
        Intrinsics.checkNotNullParameter(report, "report");
        Intrinsics.checkNotNullParameter(savedStateHandle, "savedStateHandle");
        this.scanPhaseDisplay = report.getScanTitle();
        this.providerName = report.getDiagnosticsProviderName();
        this.vehicleInfo = report.getVehicleDisplayText();
        this.vin = report.getVin();
        this.deviceName = report.getDeviceName();
        this.deviceId = report.getDeviceID();
        this.deviceVersion = report.getDeviceVersion();
        this.firmware = report.getDeviceFirmware();
        this.fields = new FieldVisibilityState();
        boolean z = true;
        setExpandable(getVisibleFieldCount() > getCollapsedVisibleFieldCount());
        updateAllFieldsVisibility();
        if (!scanPhaseDisplayIsValid() && !providerNameIsValid() && !vehicleInfoIsValid() && !vinIsValid() && !deviceNameIsValid() && !deviceIdIsValid() && !deviceVersionIsValid() && !firmwareIsValid()) {
            z = false;
        }
        this.hasContent = z;
    }

    public final String getScanPhaseDisplay() {
        return this.scanPhaseDisplay;
    }

    public final String getProviderName() {
        return this.providerName;
    }

    public final String getVehicleInfo() {
        return this.vehicleInfo;
    }

    public final String getVin() {
        return this.vin;
    }

    public final String getDeviceName() {
        return this.deviceName;
    }

    public final String getDeviceId() {
        return this.deviceId;
    }

    public final String getDeviceVersion() {
        return this.deviceVersion;
    }

    public final String getFirmware() {
        return this.firmware;
    }

    @Bindable
    public final FieldVisibilityState getFields() {
        return this.fields;
    }

    public final void setFields(FieldVisibilityState value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.fields = value;
        notifyPropertyChanged(17);
    }

    @Override // com.cccis.cccone.views.diagnostic.history.report.summary.IExpandableCardViewModel
    public boolean getHasContent() {
        return this.hasContent;
    }

    private final boolean scanPhaseDisplayIsValid() {
        return this.scanPhaseDisplay.length() > 0;
    }

    private final boolean providerNameIsValid() {
        String str = this.providerName;
        return str != null && str.length() > 0;
    }

    private final boolean vehicleInfoIsValid() {
        return this.vehicleInfo.length() > 0;
    }

    private final boolean vinIsValid() {
        String str = this.vin;
        return str != null && str.length() > 0;
    }

    private final boolean deviceNameIsValid() {
        String str = this.deviceName;
        return str != null && str.length() > 0;
    }

    private final boolean deviceIdIsValid() {
        String str = this.deviceId;
        return str != null && str.length() > 0;
    }

    private final boolean deviceVersionIsValid() {
        String str = this.deviceVersion;
        return str != null && str.length() > 0;
    }

    private final boolean firmwareIsValid() {
        String str = this.firmware;
        return str != null && str.length() > 0;
    }

    @Override // com.cccis.cccone.views.diagnostic.history.report.summary.DiagnosticExpandableCardViewModel
    protected void updateAllFieldsVisibility() {
        setAllowedVisibleFieldCount(0);
        FieldVisibilityState fieldVisibilityState = new FieldVisibilityState();
        fieldVisibilityState.setScanPhaseDisplayIsVisible(canMakeFieldVisible(scanPhaseDisplayIsValid(), getIsExpanded()));
        fieldVisibilityState.setProviderNameIsVisible(canMakeFieldVisible(providerNameIsValid(), getIsExpanded()));
        fieldVisibilityState.setVehicleInfoIsVisible(canMakeFieldVisible(vehicleInfoIsValid(), getIsExpanded()));
        fieldVisibilityState.setVinIsVisible(canMakeFieldVisible(vinIsValid(), getIsExpanded()));
        fieldVisibilityState.setDeviceNameIsVisible(canMakeFieldVisible(deviceNameIsValid(), getIsExpanded()));
        fieldVisibilityState.setDeviceIdIsVisible(canMakeFieldVisible(deviceIdIsValid(), getIsExpanded()));
        fieldVisibilityState.setDeviceVersionIsVisible(canMakeFieldVisible(deviceVersionIsValid(), getIsExpanded()));
        fieldVisibilityState.setFirmwareIsVisible(canMakeFieldVisible(firmwareIsValid(), getIsExpanded()));
        setFields(fieldVisibilityState);
    }

    @Override // com.cccis.cccone.views.diagnostic.history.report.summary.DiagnosticExpandableCardViewModel
    protected int getVisibleFieldCount() {
        List listListOf = CollectionsKt.listOf((Object[]) new Boolean[]{Boolean.valueOf(!scanPhaseDisplayIsValid()), Boolean.valueOf(!providerNameIsValid()), Boolean.valueOf(!vehicleInfoIsValid()), Boolean.valueOf(!vinIsValid()), Boolean.valueOf(!deviceNameIsValid()), Boolean.valueOf(!deviceIdIsValid()), Boolean.valueOf(!deviceVersionIsValid()), Boolean.valueOf(!firmwareIsValid())});
        ArrayList arrayList = new ArrayList();
        for (Object obj : listListOf) {
            if (!((Boolean) obj).booleanValue()) {
                arrayList.add(obj);
            }
        }
        return arrayList.size();
    }

    /* JADX INFO: compiled from: DiagnosticsReportSummaryScanInfoViewModel.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u001a\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\u001a\u0010\r\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u0007\"\u0004\b\u000f\u0010\tR\u001a\u0010\u0010\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0007\"\u0004\b\u0012\u0010\tR\u001a\u0010\u0013\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0007\"\u0004\b\u0015\u0010\tR\u001a\u0010\u0016\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0007\"\u0004\b\u0018\u0010\tR\u001a\u0010\u0019\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0007\"\u0004\b\u001b\u0010\tR\u001a\u0010\u001c\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0007\"\u0004\b\u001e\u0010\t¨\u0006\u001f"}, d2 = {"Lcom/cccis/cccone/views/diagnostic/history/report/summary/scanInfo/DiagnosticsReportSummaryScanInfoViewModel$FieldVisibilityState;", "", "<init>", "()V", "scanPhaseDisplayIsVisible", "", "getScanPhaseDisplayIsVisible", "()Z", "setScanPhaseDisplayIsVisible", "(Z)V", "providerNameIsVisible", "getProviderNameIsVisible", "setProviderNameIsVisible", "vehicleInfoIsVisible", "getVehicleInfoIsVisible", "setVehicleInfoIsVisible", "vinIsVisible", "getVinIsVisible", "setVinIsVisible", "deviceNameIsVisible", "getDeviceNameIsVisible", "setDeviceNameIsVisible", "deviceIdIsVisible", "getDeviceIdIsVisible", "setDeviceIdIsVisible", "deviceVersionIsVisible", "getDeviceVersionIsVisible", "setDeviceVersionIsVisible", "firmwareIsVisible", "getFirmwareIsVisible", "setFirmwareIsVisible", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class FieldVisibilityState {
        public static final int $stable = 8;
        private boolean deviceIdIsVisible;
        private boolean deviceNameIsVisible;
        private boolean deviceVersionIsVisible;
        private boolean firmwareIsVisible;
        private boolean providerNameIsVisible;
        private boolean scanPhaseDisplayIsVisible;
        private boolean vehicleInfoIsVisible;
        private boolean vinIsVisible;

        public final boolean getScanPhaseDisplayIsVisible() {
            return this.scanPhaseDisplayIsVisible;
        }

        public final void setScanPhaseDisplayIsVisible(boolean z) {
            this.scanPhaseDisplayIsVisible = z;
        }

        public final boolean getProviderNameIsVisible() {
            return this.providerNameIsVisible;
        }

        public final void setProviderNameIsVisible(boolean z) {
            this.providerNameIsVisible = z;
        }

        public final boolean getVehicleInfoIsVisible() {
            return this.vehicleInfoIsVisible;
        }

        public final void setVehicleInfoIsVisible(boolean z) {
            this.vehicleInfoIsVisible = z;
        }

        public final boolean getVinIsVisible() {
            return this.vinIsVisible;
        }

        public final void setVinIsVisible(boolean z) {
            this.vinIsVisible = z;
        }

        public final boolean getDeviceNameIsVisible() {
            return this.deviceNameIsVisible;
        }

        public final void setDeviceNameIsVisible(boolean z) {
            this.deviceNameIsVisible = z;
        }

        public final boolean getDeviceIdIsVisible() {
            return this.deviceIdIsVisible;
        }

        public final void setDeviceIdIsVisible(boolean z) {
            this.deviceIdIsVisible = z;
        }

        public final boolean getDeviceVersionIsVisible() {
            return this.deviceVersionIsVisible;
        }

        public final void setDeviceVersionIsVisible(boolean z) {
            this.deviceVersionIsVisible = z;
        }

        public final boolean getFirmwareIsVisible() {
            return this.firmwareIsVisible;
        }

        public final void setFirmwareIsVisible(boolean z) {
            this.firmwareIsVisible = z;
        }
    }
}
