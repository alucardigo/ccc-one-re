package com.cccis.cccone.views.diagnostic.history.report.summary.overview;

import androidx.databinding.Bindable;
import androidx.lifecycle.SavedStateHandle;
import com.cccis.cccone.R;
import com.cccis.cccone.domainObjects.rfcloud.diagnostics.DiagnosticsScanReport;
import com.cccis.cccone.views.diagnostic.history.report.summary.DiagnosticExpandableCardViewModel;
import com.cccis.framework.core.android.tools.ResourceResolver;
import com.cccis.framework.core.common.api.Tracer;
import com.cccis.framework.core.common.strings.NumberFormatter;
import com.cccis.framework.core.common.tools.DateTimeUtil;
import j$.time.Instant;
import j$.time.LocalDateTime;
import j$.time.OffsetDateTime;
import j$.util.DesugarDate;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.datetime.ConvertersKt;

/* JADX INFO: compiled from: DiagnosticsReportSummaryOverviewViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001:\u00010B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\b\u0010'\u001a\u00020#H\u0002J\b\u0010(\u001a\u00020#H\u0002J\b\u0010)\u001a\u00020#H\u0002J\b\u0010*\u001a\u00020#H\u0002J\b\u0010+\u001a\u00020#H\u0002J\b\u0010,\u001a\u00020#H\u0002J\b\u0010-\u001a\u00020.H\u0014J\b\u0010/\u001a\u00020\u0014H\u0014R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R&\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\r8\u0007@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0013\u001a\u00020\u0014¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\u0017\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0013\u0010\u001a\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0019R\"\u0010\u001c\u001a\u0004\u0018\u00010\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u000b@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0019R\"\u0010\u001e\u001a\u0004\u0018\u00010\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u000b@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0019R\u0011\u0010 \u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0019R\u000e\u0010\"\u001a\u00020#X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010$\u001a\u00020#X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&¨\u00061"}, d2 = {"Lcom/cccis/cccone/views/diagnostic/history/report/summary/overview/DiagnosticsReportSummaryOverviewViewModel;", "Lcom/cccis/cccone/views/diagnostic/history/report/summary/DiagnosticExpandableCardViewModel;", "report", "Lcom/cccis/cccone/domainObjects/rfcloud/diagnostics/DiagnosticsScanReport;", "resources", "Lcom/cccis/framework/core/android/tools/ResourceResolver;", "savedStateHandle", "Landroidx/lifecycle/SavedStateHandle;", "<init>", "(Lcom/cccis/cccone/domainObjects/rfcloud/diagnostics/DiagnosticsScanReport;Lcom/cccis/framework/core/android/tools/ResourceResolver;Landroidx/lifecycle/SavedStateHandle;)V", "dateTimeFormat", "", "value", "Lcom/cccis/cccone/views/diagnostic/history/report/summary/overview/DiagnosticsReportSummaryOverviewViewModel$FieldVisibilityState;", "fields", "getFields", "()Lcom/cccis/cccone/views/diagnostic/history/report/summary/overview/DiagnosticsReportSummaryOverviewViewModel$FieldVisibilityState;", "setFields", "(Lcom/cccis/cccone/views/diagnostic/history/report/summary/overview/DiagnosticsReportSummaryOverviewViewModel$FieldVisibilityState;)V", "dtcCount", "", "getDtcCount", "()I", "roNumber", "getRoNumber", "()Ljava/lang/String;", "estimatorDisplayName", "getEstimatorDisplayName", "scanStartedDateTime", "getScanStartedDateTime", "scanCompletedDateTime", "getScanCompletedDateTime", "odometer", "getOdometer", "isAirbagDeployed", "", "hasContent", "getHasContent", "()Z", "roNumberIsValid", "estimatorDisplayNameIsValid", "scanStartedDateTimeIsValid", "scanCompletedDateTimeIsValid", "odometerIsValid", "isAirbagDeployedIsValid", "updateAllFieldsVisibility", "", "getVisibleFieldCount", "FieldVisibilityState", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class DiagnosticsReportSummaryOverviewViewModel extends DiagnosticExpandableCardViewModel {
    public static final int $stable = 8;
    private final String dateTimeFormat;
    private final int dtcCount;
    private final String estimatorDisplayName;
    private FieldVisibilityState fields;
    private final boolean hasContent;
    private final boolean isAirbagDeployed;
    private final String odometer;
    private final String roNumber;
    private String scanCompletedDateTime;
    private String scanStartedDateTime;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DiagnosticsReportSummaryOverviewViewModel(DiagnosticsScanReport report, ResourceResolver resources, SavedStateHandle savedStateHandle) {
        LocalDateTime javaLocalDateTime;
        Instant instant;
        LocalDateTime javaLocalDateTime2;
        Instant instant2;
        super(1, 3, false, savedStateHandle, 4, null);
        Intrinsics.checkNotNullParameter(report, "report");
        Intrinsics.checkNotNullParameter(resources, "resources");
        Intrinsics.checkNotNullParameter(savedStateHandle, "savedStateHandle");
        String string = resources.getString(R.string.diagnosticsDateTimeFormat);
        this.dateTimeFormat = string;
        this.fields = new FieldVisibilityState();
        this.dtcCount = report.getCodesReturned();
        this.roNumber = report.getRepairOrderNumber();
        this.estimatorDisplayName = report.getEstimatorName();
        this.odometer = new NumberFormatter("#,###", 7).formatNumberValue(report.getOdometer());
        boolean z = true;
        this.isAirbagDeployed = Intrinsics.areEqual((Object) report.getAirbagsDeployed(), (Object) true);
        setExpandable(getVisibleFieldCount() > getCollapsedVisibleFieldCount());
        try {
            kotlinx.datetime.LocalDateTime scanStartDateTime = report.getScanStartDateTime();
            if (scanStartDateTime != null && (javaLocalDateTime2 = ConvertersKt.toJavaLocalDateTime(scanStartDateTime)) != null && (instant2 = javaLocalDateTime2.toInstant(OffsetDateTime.now().getOffset())) != null) {
                this.scanStartedDateTime = DateTimeUtil.convertToString(DesugarDate.from(instant2), string);
            }
        } catch (Exception e) {
            Tracer.traceError(e, "Failed to convert scan start date to string", new Object[0]);
        }
        try {
            kotlinx.datetime.LocalDateTime scanCompleteDateTime = report.getScanCompleteDateTime();
            if (scanCompleteDateTime != null && (javaLocalDateTime = ConvertersKt.toJavaLocalDateTime(scanCompleteDateTime)) != null && (instant = javaLocalDateTime.toInstant(OffsetDateTime.now().getOffset())) != null) {
                this.scanCompletedDateTime = DateTimeUtil.convertToString(DesugarDate.from(instant), this.dateTimeFormat);
            }
        } catch (Exception e2) {
            Tracer.traceError(e2, "Failed to convert scan completed date to string", new Object[0]);
        }
        updateAllFieldsVisibility();
        if (!roNumberIsValid() && !estimatorDisplayNameIsValid() && !scanStartedDateTimeIsValid() && !scanCompletedDateTimeIsValid() && !odometerIsValid() && !getIsAirbagDeployed()) {
            z = false;
        }
        this.hasContent = z;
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

    public final int getDtcCount() {
        return this.dtcCount;
    }

    public final String getRoNumber() {
        return this.roNumber;
    }

    public final String getEstimatorDisplayName() {
        return this.estimatorDisplayName;
    }

    public final String getScanStartedDateTime() {
        return this.scanStartedDateTime;
    }

    public final String getScanCompletedDateTime() {
        return this.scanCompletedDateTime;
    }

    public final String getOdometer() {
        return this.odometer;
    }

    @Override // com.cccis.cccone.views.diagnostic.history.report.summary.IExpandableCardViewModel
    public boolean getHasContent() {
        return this.hasContent;
    }

    private final boolean roNumberIsValid() {
        String str = this.roNumber;
        return str != null && str.length() > 0;
    }

    private final boolean estimatorDisplayNameIsValid() {
        String str = this.estimatorDisplayName;
        return str != null && str.length() > 0;
    }

    private final boolean scanStartedDateTimeIsValid() {
        String str = this.scanStartedDateTime;
        return str != null && str.length() > 0;
    }

    private final boolean scanCompletedDateTimeIsValid() {
        String str = this.scanCompletedDateTime;
        return str != null && str.length() > 0;
    }

    private final boolean odometerIsValid() {
        return this.odometer.length() > 0 && !Intrinsics.areEqual(this.odometer, "0");
    }

    /* JADX INFO: renamed from: isAirbagDeployedIsValid, reason: from getter */
    private final boolean getIsAirbagDeployed() {
        return this.isAirbagDeployed;
    }

    @Override // com.cccis.cccone.views.diagnostic.history.report.summary.DiagnosticExpandableCardViewModel
    protected void updateAllFieldsVisibility() {
        setAllowedVisibleFieldCount(1);
        FieldVisibilityState fieldVisibilityState = new FieldVisibilityState();
        fieldVisibilityState.setRoNumberIsVisible(canMakeFieldVisible(roNumberIsValid(), getIsExpanded()));
        fieldVisibilityState.setEstimatorDisplayNameIsVisible(canMakeFieldVisible(estimatorDisplayNameIsValid(), getIsExpanded()));
        fieldVisibilityState.setScanStartedDateTimeIsVisible(canMakeFieldVisible(scanStartedDateTimeIsValid(), getIsExpanded()));
        fieldVisibilityState.setScanCompletedDateTimeIsVisible(canMakeFieldVisible(scanCompletedDateTimeIsValid(), getIsExpanded()));
        fieldVisibilityState.setOdometerIsVisible(canMakeFieldVisible(odometerIsValid(), getIsExpanded()));
        fieldVisibilityState.setAirbagDeployedIsVisible(canMakeFieldVisible(getIsAirbagDeployed(), getIsExpanded()));
        setFields(fieldVisibilityState);
    }

    @Override // com.cccis.cccone.views.diagnostic.history.report.summary.DiagnosticExpandableCardViewModel
    protected int getVisibleFieldCount() {
        List listListOf = CollectionsKt.listOf((Object[]) new Boolean[]{false, Boolean.valueOf(!roNumberIsValid()), Boolean.valueOf(!estimatorDisplayNameIsValid()), Boolean.valueOf(!scanStartedDateTimeIsValid()), Boolean.valueOf(!scanCompletedDateTimeIsValid()), Boolean.valueOf(!odometerIsValid()), Boolean.valueOf(!this.isAirbagDeployed)});
        ArrayList arrayList = new ArrayList();
        for (Object obj : listListOf) {
            if (!((Boolean) obj).booleanValue()) {
                arrayList.add(obj);
            }
        }
        return arrayList.size();
    }

    /* JADX INFO: compiled from: DiagnosticsReportSummaryOverviewViewModel.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0014\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\u001a\u0010\r\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u0007\"\u0004\b\u000f\u0010\tR\u001a\u0010\u0010\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0007\"\u0004\b\u0012\u0010\tR\u001a\u0010\u0013\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0007\"\u0004\b\u0015\u0010\tR\u001a\u0010\u0016\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0007\"\u0004\b\u0018\u0010\t¨\u0006\u0019"}, d2 = {"Lcom/cccis/cccone/views/diagnostic/history/report/summary/overview/DiagnosticsReportSummaryOverviewViewModel$FieldVisibilityState;", "", "<init>", "()V", "roNumberIsVisible", "", "getRoNumberIsVisible", "()Z", "setRoNumberIsVisible", "(Z)V", "estimatorDisplayNameIsVisible", "getEstimatorDisplayNameIsVisible", "setEstimatorDisplayNameIsVisible", "scanStartedDateTimeIsVisible", "getScanStartedDateTimeIsVisible", "setScanStartedDateTimeIsVisible", "scanCompletedDateTimeIsVisible", "getScanCompletedDateTimeIsVisible", "setScanCompletedDateTimeIsVisible", "odometerIsVisible", "getOdometerIsVisible", "setOdometerIsVisible", "airbagDeployedIsVisible", "getAirbagDeployedIsVisible", "setAirbagDeployedIsVisible", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class FieldVisibilityState {
        public static final int $stable = 8;
        private boolean airbagDeployedIsVisible;
        private boolean estimatorDisplayNameIsVisible;
        private boolean odometerIsVisible;
        private boolean roNumberIsVisible;
        private boolean scanCompletedDateTimeIsVisible;
        private boolean scanStartedDateTimeIsVisible;

        public final boolean getRoNumberIsVisible() {
            return this.roNumberIsVisible;
        }

        public final void setRoNumberIsVisible(boolean z) {
            this.roNumberIsVisible = z;
        }

        public final boolean getEstimatorDisplayNameIsVisible() {
            return this.estimatorDisplayNameIsVisible;
        }

        public final void setEstimatorDisplayNameIsVisible(boolean z) {
            this.estimatorDisplayNameIsVisible = z;
        }

        public final boolean getScanStartedDateTimeIsVisible() {
            return this.scanStartedDateTimeIsVisible;
        }

        public final void setScanStartedDateTimeIsVisible(boolean z) {
            this.scanStartedDateTimeIsVisible = z;
        }

        public final boolean getScanCompletedDateTimeIsVisible() {
            return this.scanCompletedDateTimeIsVisible;
        }

        public final void setScanCompletedDateTimeIsVisible(boolean z) {
            this.scanCompletedDateTimeIsVisible = z;
        }

        public final boolean getOdometerIsVisible() {
            return this.odometerIsVisible;
        }

        public final void setOdometerIsVisible(boolean z) {
            this.odometerIsVisible = z;
        }

        public final boolean getAirbagDeployedIsVisible() {
            return this.airbagDeployedIsVisible;
        }

        public final void setAirbagDeployedIsVisible(boolean z) {
            this.airbagDeployedIsVisible = z;
        }
    }
}
