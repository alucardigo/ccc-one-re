package com.cccis.cccone.views.diagnostic.history.report;

import androidx.lifecycle.SavedStateHandle;
import androidx.lifecycle.ViewModel;
import com.cccis.cccone.domainObjects.rfcloud.diagnostics.DiagnosticTroubleCode;
import com.cccis.cccone.domainObjects.rfcloud.diagnostics.DiagnosticsScanModule;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DiagnosticsScanReportViewModels.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\t\b\u0007\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B\u001d\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bR\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\n¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\fR$\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u0011@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0017\u001a\u00020\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0014\"\u0004\b\u0018\u0010\u0016¨\u0006\u001a"}, d2 = {"Lcom/cccis/cccone/views/diagnostic/history/report/DiagnosticsScanReportModulesViewModel;", "Landroidx/lifecycle/ViewModel;", "modules", "", "Lcom/cccis/cccone/domainObjects/rfcloud/diagnostics/DiagnosticsScanModule;", "savedStateHandle", "Landroidx/lifecycle/SavedStateHandle;", "<init>", "(Ljava/util/List;Landroidx/lifecycle/SavedStateHandle;)V", "scanModules", "", "getScanModules", "()Ljava/util/List;", "scanModulesWithDTC", "scanModulesForDisplay", "getScanModulesForDisplay", "value", "", "expanded", "getExpanded", "()Z", "setExpanded", "(Z)V", "isExpandable", "setExpandable", "Companion", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class DiagnosticsScanReportModulesViewModel extends ViewModel {
    public static final String isExpandedSavedStateKey = "modules_isExpanded";
    private boolean expanded;
    private boolean isExpandable;
    private final SavedStateHandle savedStateHandle;
    private final List<DiagnosticsScanModule> scanModules;
    private final List<DiagnosticsScanModule> scanModulesWithDTC;
    public static final int $stable = 8;

    public DiagnosticsScanReportModulesViewModel(List<DiagnosticsScanModule> modules, SavedStateHandle savedStateHandle) {
        Intrinsics.checkNotNullParameter(modules, "modules");
        Intrinsics.checkNotNullParameter(savedStateHandle, "savedStateHandle");
        this.savedStateHandle = savedStateHandle;
        List<DiagnosticsScanModule> mutableList = CollectionsKt.toMutableList((Collection) CollectionsKt.sortedWith(modules, new Comparator() { // from class: com.cccis.cccone.views.diagnostic.history.report.DiagnosticsScanReportModulesViewModel$special$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                String moduleName = ((DiagnosticsScanModule) t).getModuleName();
                Locale locale = Locale.getDefault();
                Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
                String lowerCase = moduleName.toLowerCase(locale);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                String moduleName2 = ((DiagnosticsScanModule) t2).getModuleName();
                Locale locale2 = Locale.getDefault();
                Intrinsics.checkNotNullExpressionValue(locale2, "getDefault(...)");
                String lowerCase2 = moduleName2.toLowerCase(locale2);
                Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                return ComparisonsKt.compareValues(lowerCase, lowerCase2);
            }
        }));
        this.scanModules = mutableList;
        this.scanModulesWithDTC = new ArrayList();
        Boolean bool = (Boolean) savedStateHandle.get(isExpandedSavedStateKey);
        this.expanded = bool != null ? bool.booleanValue() : false;
        this.isExpandable = true;
        for (DiagnosticsScanModule diagnosticsScanModule : mutableList) {
            List<DiagnosticTroubleCode> dtc = diagnosticsScanModule.getDtc();
            if (dtc != null && !dtc.isEmpty()) {
                this.scanModulesWithDTC.add(diagnosticsScanModule);
            }
        }
        int i = 254;
        DefaultConstructorMarker defaultConstructorMarker = null;
        String str = null;
        Boolean bool2 = null;
        List list = null;
        List list2 = null;
        List list3 = null;
        String str2 = null;
        String str3 = null;
        this.scanModules.add(new DiagnosticsScanModule("", str, bool2, list, list2, list3, str2, str3, i, defaultConstructorMarker));
        this.scanModules.add(0, new DiagnosticsScanModule("", str, bool2, list, list2, list3, str2, str3, i, defaultConstructorMarker));
        if (this.scanModulesWithDTC.isEmpty()) {
            setExpanded(true);
            this.isExpandable = false;
            return;
        }
        int i2 = 254;
        DefaultConstructorMarker defaultConstructorMarker2 = null;
        String str4 = null;
        Boolean bool3 = null;
        List list4 = null;
        List list5 = null;
        List list6 = null;
        String str5 = null;
        String str6 = null;
        this.scanModulesWithDTC.add(new DiagnosticsScanModule("", str4, bool3, list4, list5, list6, str5, str6, i2, defaultConstructorMarker2));
        this.scanModulesWithDTC.add(0, new DiagnosticsScanModule("", str4, bool3, list4, list5, list6, str5, str6, i2, defaultConstructorMarker2));
    }

    public final List<DiagnosticsScanModule> getScanModules() {
        return this.scanModules;
    }

    public final List<DiagnosticsScanModule> getScanModulesForDisplay() {
        return this.expanded ? this.scanModules : this.scanModulesWithDTC;
    }

    public final boolean getExpanded() {
        return this.expanded;
    }

    public final void setExpanded(boolean z) {
        this.expanded = z;
        this.savedStateHandle.set(isExpandedSavedStateKey, Boolean.valueOf(z));
    }

    /* JADX INFO: renamed from: isExpandable, reason: from getter */
    public final boolean getIsExpandable() {
        return this.isExpandable;
    }

    public final void setExpandable(boolean z) {
        this.isExpandable = z;
    }
}
