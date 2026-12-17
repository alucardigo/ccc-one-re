package com.cccis.cccone.views.diagnostic.history.report;

import androidx.lifecycle.SavedStateHandle;
import com.cccis.cccone.domainObjects.rfcloud.diagnostics.DTCType;
import com.cccis.cccone.domainObjects.rfcloud.diagnostics.DiagnosticTroubleCode;
import com.cccis.cccone.domainObjects.rfcloud.diagnostics.DiagnosticsScanModuleData;
import com.cccis.cccone.domainObjects.rfcloud.diagnostics.DiagnosticsScanReport;
import com.cccis.framework.core.android.tools.ResourceResolver;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: DiagnosticsScanReportViewModels.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0002\b\u0019\b\u0087\b\u0018\u0000 B2\u00020\u0001:\u0001BBY\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r\u0012\u0006\u0010\u000f\u001a\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\u000b\u00106\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00107\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u00108\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u00109\u001a\u0004\u0018\u00010\tHÆ\u0003J\t\u0010:\u001a\u00020\u000bHÂ\u0003J\u0011\u0010;\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\rHÆ\u0003J\t\u0010<\u001a\u00020\u0010HÆ\u0003J_\u0010=\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r2\b\b\u0002\u0010\u000f\u001a\u00020\u0010HÆ\u0001J\u0014\u0010>\u001a\u00020*2\b\u0010?\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010@\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010A\u001a\u00020\u0005HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\"\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u0011\u0010\u000f\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u001a\u0010!\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u0016\"\u0004\b#\u0010$R\u0011\u0010%\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u0016R\u0011\u0010'\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\u0016R\u0015\u0010)\u001a\u0004\u0018\u00010*¢\u0006\n\n\u0002\u0010-\u001a\u0004\b+\u0010,R$\u0010/\u001a\u00020*2\u0006\u0010.\u001a\u00020*@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b0\u00101\"\u0004\b2\u00103R\u001a\u00104\u001a\u00020*X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b4\u00101\"\u0004\b5\u00103¨\u0006C"}, d2 = {"Lcom/cccis/cccone/views/diagnostic/history/report/DTCViewModel;", "", "report", "Lcom/cccis/cccone/domainObjects/rfcloud/diagnostics/DiagnosticsScanReport;", "headerTitle", "", "dtc", "Lcom/cccis/cccone/domainObjects/rfcloud/diagnostics/DiagnosticTroubleCode;", "resources", "Lcom/cccis/framework/core/android/tools/ResourceResolver;", "savedStateHandle", "Landroidx/lifecycle/SavedStateHandle;", "datalist", "", "Lcom/cccis/cccone/domainObjects/rfcloud/diagnostics/DiagnosticsScanModuleData;", "viewType", "", "<init>", "(Lcom/cccis/cccone/domainObjects/rfcloud/diagnostics/DiagnosticsScanReport;Ljava/lang/String;Lcom/cccis/cccone/domainObjects/rfcloud/diagnostics/DiagnosticTroubleCode;Lcom/cccis/framework/core/android/tools/ResourceResolver;Landroidx/lifecycle/SavedStateHandle;Ljava/util/List;I)V", "getReport", "()Lcom/cccis/cccone/domainObjects/rfcloud/diagnostics/DiagnosticsScanReport;", "getHeaderTitle", "()Ljava/lang/String;", "getDtc", "()Lcom/cccis/cccone/domainObjects/rfcloud/diagnostics/DiagnosticTroubleCode;", "getResources", "()Lcom/cccis/framework/core/android/tools/ResourceResolver;", "getDatalist", "()Ljava/util/List;", "setDatalist", "(Ljava/util/List;)V", "getViewType", "()I", "stampValue", "getStampValue", "setStampValue", "(Ljava/lang/String;)V", "statusType", "getStatusType", "codeSearchUrl", "getCodeSearchUrl", "savedExpandedState", "", "getSavedExpandedState", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "value", "expanded", "getExpanded", "()Z", "setExpanded", "(Z)V", "isExpandable", "setExpandable", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "hashCode", "toString", "Companion", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class DTCViewModel {
    private final String codeSearchUrl;
    private List<DiagnosticsScanModuleData> datalist;
    private final DiagnosticTroubleCode dtc;
    private boolean expanded;
    private final String headerTitle;
    private boolean isExpandable;
    private final DiagnosticsScanReport report;
    private final ResourceResolver resources;
    private final Boolean savedExpandedState;
    private final SavedStateHandle savedStateHandle;
    private String stampValue;
    private final String statusType;
    private final int viewType;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: component5, reason: from getter */
    private final SavedStateHandle getSavedStateHandle() {
        return this.savedStateHandle;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ DTCViewModel copy$default(DTCViewModel dTCViewModel, DiagnosticsScanReport diagnosticsScanReport, String str, DiagnosticTroubleCode diagnosticTroubleCode, ResourceResolver resourceResolver, SavedStateHandle savedStateHandle, List list, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            diagnosticsScanReport = dTCViewModel.report;
        }
        if ((i2 & 2) != 0) {
            str = dTCViewModel.headerTitle;
        }
        if ((i2 & 4) != 0) {
            diagnosticTroubleCode = dTCViewModel.dtc;
        }
        if ((i2 & 8) != 0) {
            resourceResolver = dTCViewModel.resources;
        }
        if ((i2 & 16) != 0) {
            savedStateHandle = dTCViewModel.savedStateHandle;
        }
        if ((i2 & 32) != 0) {
            list = dTCViewModel.datalist;
        }
        if ((i2 & 64) != 0) {
            i = dTCViewModel.viewType;
        }
        List list2 = list;
        int i3 = i;
        SavedStateHandle savedStateHandle2 = savedStateHandle;
        DiagnosticTroubleCode diagnosticTroubleCode2 = diagnosticTroubleCode;
        return dTCViewModel.copy(diagnosticsScanReport, str, diagnosticTroubleCode2, resourceResolver, savedStateHandle2, list2, i3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final DiagnosticsScanReport getReport() {
        return this.report;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getHeaderTitle() {
        return this.headerTitle;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final DiagnosticTroubleCode getDtc() {
        return this.dtc;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final ResourceResolver getResources() {
        return this.resources;
    }

    public final List<DiagnosticsScanModuleData> component6() {
        return this.datalist;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final int getViewType() {
        return this.viewType;
    }

    public final DTCViewModel copy(DiagnosticsScanReport report, String headerTitle, DiagnosticTroubleCode dtc, ResourceResolver resources, SavedStateHandle savedStateHandle, List<DiagnosticsScanModuleData> datalist, int viewType) {
        Intrinsics.checkNotNullParameter(savedStateHandle, "savedStateHandle");
        return new DTCViewModel(report, headerTitle, dtc, resources, savedStateHandle, datalist, viewType);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DTCViewModel)) {
            return false;
        }
        DTCViewModel dTCViewModel = (DTCViewModel) other;
        return Intrinsics.areEqual(this.report, dTCViewModel.report) && Intrinsics.areEqual(this.headerTitle, dTCViewModel.headerTitle) && Intrinsics.areEqual(this.dtc, dTCViewModel.dtc) && Intrinsics.areEqual(this.resources, dTCViewModel.resources) && Intrinsics.areEqual(this.savedStateHandle, dTCViewModel.savedStateHandle) && Intrinsics.areEqual(this.datalist, dTCViewModel.datalist) && this.viewType == dTCViewModel.viewType;
    }

    public int hashCode() {
        DiagnosticsScanReport diagnosticsScanReport = this.report;
        int iHashCode = (diagnosticsScanReport == null ? 0 : diagnosticsScanReport.hashCode()) * 31;
        String str = this.headerTitle;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        DiagnosticTroubleCode diagnosticTroubleCode = this.dtc;
        int iHashCode3 = (iHashCode2 + (diagnosticTroubleCode == null ? 0 : diagnosticTroubleCode.hashCode())) * 31;
        ResourceResolver resourceResolver = this.resources;
        int iHashCode4 = (((iHashCode3 + (resourceResolver == null ? 0 : resourceResolver.hashCode())) * 31) + this.savedStateHandle.hashCode()) * 31;
        List<DiagnosticsScanModuleData> list = this.datalist;
        return ((iHashCode4 + (list != null ? list.hashCode() : 0)) * 31) + Integer.hashCode(this.viewType);
    }

    public String toString() {
        return "DTCViewModel(report=" + this.report + ", headerTitle=" + this.headerTitle + ", dtc=" + this.dtc + ", resources=" + this.resources + ", savedStateHandle=" + this.savedStateHandle + ", datalist=" + this.datalist + ", viewType=" + this.viewType + ")";
    }

    /* JADX WARN: Code duplicated, block: B:32:0x008a  */
    public DTCViewModel(DiagnosticsScanReport diagnosticsScanReport, String str, DiagnosticTroubleCode diagnosticTroubleCode, ResourceResolver resourceResolver, SavedStateHandle savedStateHandle, List<DiagnosticsScanModuleData> list, int i) {
        String strCreateStampDisplayString;
        DTCType type;
        String description;
        Intrinsics.checkNotNullParameter(savedStateHandle, "savedStateHandle");
        this.report = diagnosticsScanReport;
        this.headerTitle = str;
        this.dtc = diagnosticTroubleCode;
        this.resources = resourceResolver;
        this.savedStateHandle = savedStateHandle;
        this.datalist = list;
        this.viewType = i;
        String str2 = "";
        this.statusType = (diagnosticTroubleCode == null || (type = diagnosticTroubleCode.getType()) == null || (description = type.getDescription()) == null) ? "" : description;
        this.codeSearchUrl = "https://www.google.com/search?q=" + (diagnosticTroubleCode != null ? diagnosticTroubleCode.getCode() : null);
        Companion companion = INSTANCE;
        this.savedExpandedState = (Boolean) savedStateHandle.get(companion.getExpandedSavedStateKey(diagnosticTroubleCode));
        Boolean bool = (Boolean) savedStateHandle.get(companion.getExpandedSavedStateKey(diagnosticTroubleCode));
        boolean z = false;
        this.expanded = bool != null ? bool.booleanValue() : false;
        if (diagnosticTroubleCode != null && (strCreateStampDisplayString = diagnosticTroubleCode.createStampDisplayString()) != null) {
            str2 = strCreateStampDisplayString;
        }
        this.stampValue = str2;
        if (StringsKt.isBlank(str2)) {
            String providerAnnotation = diagnosticTroubleCode != null ? diagnosticTroubleCode.getProviderAnnotation() : null;
            if (providerAnnotation != null && !StringsKt.isBlank(providerAnnotation)) {
                z = true;
            }
        } else {
            z = true;
        }
        this.isExpandable = z;
    }

    public /* synthetic */ DTCViewModel(DiagnosticsScanReport diagnosticsScanReport, String str, DiagnosticTroubleCode diagnosticTroubleCode, ResourceResolver resourceResolver, SavedStateHandle savedStateHandle, List list, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : diagnosticsScanReport, (i2 & 2) != 0 ? null : str, (i2 & 4) != 0 ? null : diagnosticTroubleCode, (i2 & 8) != 0 ? null : resourceResolver, savedStateHandle, (i2 & 32) != 0 ? null : list, i);
    }

    public final DiagnosticsScanReport getReport() {
        return this.report;
    }

    public final String getHeaderTitle() {
        return this.headerTitle;
    }

    public final DiagnosticTroubleCode getDtc() {
        return this.dtc;
    }

    public final ResourceResolver getResources() {
        return this.resources;
    }

    public final List<DiagnosticsScanModuleData> getDatalist() {
        return this.datalist;
    }

    public final void setDatalist(List<DiagnosticsScanModuleData> list) {
        this.datalist = list;
    }

    public final int getViewType() {
        return this.viewType;
    }

    public final String getStampValue() {
        return this.stampValue;
    }

    public final void setStampValue(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.stampValue = str;
    }

    public final String getStatusType() {
        return this.statusType;
    }

    public final String getCodeSearchUrl() {
        return this.codeSearchUrl;
    }

    public final Boolean getSavedExpandedState() {
        return this.savedExpandedState;
    }

    public final boolean getExpanded() {
        return this.expanded;
    }

    public final void setExpanded(boolean z) {
        this.expanded = z;
        this.savedStateHandle.set(INSTANCE.getExpandedSavedStateKey(this.dtc), Boolean.valueOf(z));
    }

    /* JADX INFO: renamed from: isExpandable, reason: from getter */
    public final boolean getIsExpandable() {
        return this.isExpandable;
    }

    public final void setExpandable(boolean z) {
        this.isExpandable = z;
    }

    /* JADX INFO: compiled from: DiagnosticsScanReportViewModels.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0002¨\u0006\b"}, d2 = {"Lcom/cccis/cccone/views/diagnostic/history/report/DTCViewModel$Companion;", "", "<init>", "()V", "getExpandedSavedStateKey", "", "dtc", "Lcom/cccis/cccone/domainObjects/rfcloud/diagnostics/DiagnosticTroubleCode;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String getExpandedSavedStateKey(DiagnosticTroubleCode dtc) {
            return (dtc != null ? dtc.getCode() : null) + "_isExpanded";
        }
    }
}
