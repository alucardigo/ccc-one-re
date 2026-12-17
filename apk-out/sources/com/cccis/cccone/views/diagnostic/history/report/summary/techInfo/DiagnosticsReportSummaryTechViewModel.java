package com.cccis.cccone.views.diagnostic.history.report.summary.techInfo;

import android.view.View;
import android.widget.TextView;
import androidx.databinding.Bindable;
import androidx.lifecycle.SavedStateHandle;
import com.cccis.cccone.R;
import com.cccis.cccone.domainObjects.rfcloud.diagnostics.DiagnosticsScanReport;
import com.cccis.cccone.views.diagnostic.history.report.summary.DiagnosticExpandableCardViewModel;
import com.cccis.framework.core.android.tools.ResourceResolver;
import com.cccis.framework.core.common.strings.MaskFormatter;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import sdk.pendo.io.events.ConditionData;

/* JADX INFO: compiled from: DiagnosticsReportSummaryTechViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002:\u0001=B)\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\b\u0010)\u001a\u00020\u001fH\u0002J\b\u0010*\u001a\u00020\u001fH\u0002J\b\u0010+\u001a\u00020\u001fH\u0002J\b\u0010,\u001a\u00020\u001fH\u0002J\b\u0010-\u001a\u00020.H\u0014J\b\u0010/\u001a\u00020\u0010H\u0014JR\u00100\u001a\u00020.2\b\u00101\u001a\u0004\u0018\u0001022\u0006\u00103\u001a\u00020\u00102\u0006\u00104\u001a\u00020\u00102\u0006\u00105\u001a\u00020\u00102\u0006\u00106\u001a\u00020\u00102\u0006\u00107\u001a\u00020\u00102\u0006\u00108\u001a\u00020\u00102\u0006\u00109\u001a\u00020\u00102\u0006\u0010:\u001a\u00020\u0010H\u0016J\u0014\u0010;\u001a\u0004\u0018\u00010\b2\b\u0010<\u001a\u0004\u0018\u00010\bH\u0002R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0011R\u0014\u0010\u0012\u001a\u00020\u0010X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\u0015\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\u0018\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0017R\u0013\u0010\u001a\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0017R\u0013\u0010\u001c\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0017R\u0014\u0010\u001e\u001a\u00020\u001fX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R&\u0010$\u001a\u00020#2\u0006\u0010\"\u001a\u00020#8\u0007@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(¨\u0006>"}, d2 = {"Lcom/cccis/cccone/views/diagnostic/history/report/summary/techInfo/DiagnosticsReportSummaryTechViewModel;", "Lcom/cccis/cccone/views/diagnostic/history/report/summary/DiagnosticExpandableCardViewModel;", "Landroid/view/View$OnLayoutChangeListener;", "report", "Lcom/cccis/cccone/domainObjects/rfcloud/diagnostics/DiagnosticsScanReport;", "resources", "Lcom/cccis/framework/core/android/tools/ResourceResolver;", "phoneNumberMask", "", "savedStateHandle", "Landroidx/lifecycle/SavedStateHandle;", "<init>", "(Lcom/cccis/cccone/domainObjects/rfcloud/diagnostics/DiagnosticsScanReport;Lcom/cccis/framework/core/android/tools/ResourceResolver;Ljava/lang/String;Landroidx/lifecycle/SavedStateHandle;)V", "formatter", "Lcom/cccis/framework/core/common/strings/MaskFormatter;", "notesLineCount", "", "Ljava/lang/Integer;", "maxCollapsedNoteLines", "getMaxCollapsedNoteLines", "()I", "notes", "getNotes", "()Ljava/lang/String;", "techName", "getTechName", "techLicense", "getTechLicense", "contactPhoneNumber", "getContactPhoneNumber", "hasContent", "", "getHasContent", "()Z", "value", "Lcom/cccis/cccone/views/diagnostic/history/report/summary/techInfo/DiagnosticsReportSummaryTechViewModel$FieldVisibilityState;", "fields", "getFields", "()Lcom/cccis/cccone/views/diagnostic/history/report/summary/techInfo/DiagnosticsReportSummaryTechViewModel$FieldVisibilityState;", "setFields", "(Lcom/cccis/cccone/views/diagnostic/history/report/summary/techInfo/DiagnosticsReportSummaryTechViewModel$FieldVisibilityState;)V", "notesIsValid", "techNameIsValid", "techLicenseIsValid", "contactPhoneNumberIsValid", "updateAllFieldsVisibility", "", "getVisibleFieldCount", "onLayoutChange", "v", "Landroid/view/View;", "left", "top", "right", "bottom", "oldLeft", "oldTop", "oldRight", "oldBottom", "formatContactNumber", ConditionData.NUMBER_VALUE, "FieldVisibilityState", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class DiagnosticsReportSummaryTechViewModel extends DiagnosticExpandableCardViewModel implements View.OnLayoutChangeListener {
    public static final int $stable = 8;
    private final String contactPhoneNumber;
    private FieldVisibilityState fields;
    private final MaskFormatter formatter;
    private final boolean hasContent;
    private final int maxCollapsedNoteLines;
    private final String notes;
    private Integer notesLineCount;
    private final String techLicense;
    private final String techName;

    public /* synthetic */ DiagnosticsReportSummaryTechViewModel(DiagnosticsScanReport diagnosticsScanReport, ResourceResolver resourceResolver, String str, SavedStateHandle savedStateHandle, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(diagnosticsScanReport, resourceResolver, (i & 4) != 0 ? resourceResolver.getString(R.string.mask_phone_number) : str, savedStateHandle);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public DiagnosticsReportSummaryTechViewModel(DiagnosticsScanReport report, ResourceResolver resources, String phoneNumberMask, SavedStateHandle savedStateHandle) {
        Intrinsics.checkNotNullParameter(report, "report");
        Intrinsics.checkNotNullParameter(resources, "resources");
        Intrinsics.checkNotNullParameter(phoneNumberMask, "phoneNumberMask");
        Intrinsics.checkNotNullParameter(savedStateHandle, "savedStateHandle");
        String scanTechnicianNotes = report.getScanTechnicianNotes();
        boolean z = true;
        super(0, (scanTechnicianNotes == null || scanTechnicianNotes.length() <= 0) ? 3 : 1, true, savedStateHandle, 1, null);
        this.formatter = new MaskFormatter(phoneNumberMask);
        this.maxCollapsedNoteLines = 5;
        this.notes = report.getScanTechnicianNotes();
        this.techName = report.getTechnicianName();
        this.techLicense = report.getLicenseNumber();
        this.contactPhoneNumber = formatContactNumber(report.getContactNumber());
        if (!notesIsValid() && !techNameIsValid() && !techLicenseIsValid() && !contactPhoneNumberIsValid()) {
            z = false;
        }
        this.hasContent = z;
        this.fields = new FieldVisibilityState();
        updateAllFieldsVisibility();
    }

    public final int getMaxCollapsedNoteLines() {
        return this.maxCollapsedNoteLines;
    }

    public final String getNotes() {
        return this.notes;
    }

    public final String getTechName() {
        return this.techName;
    }

    public final String getTechLicense() {
        return this.techLicense;
    }

    public final String getContactPhoneNumber() {
        return this.contactPhoneNumber;
    }

    @Override // com.cccis.cccone.views.diagnostic.history.report.summary.IExpandableCardViewModel
    public boolean getHasContent() {
        return this.hasContent;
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

    private final boolean notesIsValid() {
        String str = this.notes;
        return str != null && str.length() > 0;
    }

    private final boolean techNameIsValid() {
        String str = this.techName;
        return str != null && str.length() > 0;
    }

    private final boolean techLicenseIsValid() {
        String str = this.techLicense;
        return str != null && str.length() > 0;
    }

    private final boolean contactPhoneNumberIsValid() {
        String str = this.contactPhoneNumber;
        return str != null && str.length() > 0;
    }

    @Override // com.cccis.cccone.views.diagnostic.history.report.summary.DiagnosticExpandableCardViewModel
    protected void updateAllFieldsVisibility() {
        setAllowedVisibleFieldCount(0);
        FieldVisibilityState fieldVisibilityState = new FieldVisibilityState();
        fieldVisibilityState.setNotesIsVisible(canMakeFieldVisible(notesIsValid(), getIsExpanded()));
        fieldVisibilityState.setTechNameIsVisible(canMakeFieldVisible(techNameIsValid(), getIsExpanded()));
        fieldVisibilityState.setTechLicenseIsVisible(canMakeFieldVisible(techLicenseIsValid(), getIsExpanded()));
        fieldVisibilityState.setContactPhoneNumberIsVisible(canMakeFieldVisible(contactPhoneNumberIsValid(), getIsExpanded()));
        setFields(fieldVisibilityState);
    }

    @Override // com.cccis.cccone.views.diagnostic.history.report.summary.DiagnosticExpandableCardViewModel
    protected int getVisibleFieldCount() {
        List listListOf = CollectionsKt.listOf((Object[]) new Boolean[]{Boolean.valueOf(!techNameIsValid()), Boolean.valueOf(!techLicenseIsValid()), Boolean.valueOf(!contactPhoneNumberIsValid()), Boolean.valueOf(!notesIsValid())});
        ArrayList arrayList = new ArrayList();
        for (Object obj : listListOf) {
            if (!((Boolean) obj).booleanValue()) {
                arrayList.add(obj);
            }
        }
        return arrayList.size();
    }

    @Override // android.view.View.OnLayoutChangeListener
    public void onLayoutChange(View v, int left, int top, int right, int bottom, int oldLeft, int oldTop, int oldRight, int oldBottom) {
        if (this.notesLineCount != null) {
            return;
        }
        TextView textView = v instanceof TextView ? (TextView) v : null;
        if (textView != null) {
            this.notesLineCount = Integer.valueOf(textView.getLineCount());
            Boolean bool = (Boolean) getSavedStateHandle().get(getExpandedStateKey());
            setExpanded(bool != null ? bool.booleanValue() : false);
            Integer num = this.notesLineCount;
            setExpandable((num != null ? num.intValue() : 0) > this.maxCollapsedNoteLines || getVisibleFieldCount() > getCollapsedVisibleFieldCount());
        }
    }

    private final String formatContactNumber(String number) {
        Long longOrNull;
        if (number == null || (longOrNull = StringsKt.toLongOrNull(number)) == null) {
            return number;
        }
        longOrNull.longValue();
        return this.formatter.format(number);
    }

    /* JADX INFO: compiled from: DiagnosticsReportSummaryTechViewModel.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\u001a\u0010\r\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u0007\"\u0004\b\u000f\u0010\tR\u001a\u0010\u0010\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0007\"\u0004\b\u0012\u0010\t¨\u0006\u0013"}, d2 = {"Lcom/cccis/cccone/views/diagnostic/history/report/summary/techInfo/DiagnosticsReportSummaryTechViewModel$FieldVisibilityState;", "", "<init>", "()V", "notesIsVisible", "", "getNotesIsVisible", "()Z", "setNotesIsVisible", "(Z)V", "techNameIsVisible", "getTechNameIsVisible", "setTechNameIsVisible", "techLicenseIsVisible", "getTechLicenseIsVisible", "setTechLicenseIsVisible", "contactPhoneNumberIsVisible", "getContactPhoneNumberIsVisible", "setContactPhoneNumberIsVisible", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class FieldVisibilityState {
        public static final int $stable = 8;
        private boolean contactPhoneNumberIsVisible;
        private boolean notesIsVisible;
        private boolean techLicenseIsVisible;
        private boolean techNameIsVisible;

        public final boolean getNotesIsVisible() {
            return this.notesIsVisible;
        }

        public final void setNotesIsVisible(boolean z) {
            this.notesIsVisible = z;
        }

        public final boolean getTechNameIsVisible() {
            return this.techNameIsVisible;
        }

        public final void setTechNameIsVisible(boolean z) {
            this.techNameIsVisible = z;
        }

        public final boolean getTechLicenseIsVisible() {
            return this.techLicenseIsVisible;
        }

        public final void setTechLicenseIsVisible(boolean z) {
            this.techLicenseIsVisible = z;
        }

        public final boolean getContactPhoneNumberIsVisible() {
            return this.contactPhoneNumberIsVisible;
        }

        public final void setContactPhoneNumberIsVisible(boolean z) {
            this.contactPhoneNumberIsVisible = z;
        }
    }
}
