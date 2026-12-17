package com.cccis.cccone.views.diagnostic.history.report;

import androidx.lifecycle.AbstractSavedStateViewModelFactory;
import androidx.lifecycle.SavedStateHandle;
import androidx.lifecycle.ViewModel;
import androidx.savedstate.SavedStateRegistryOwner;
import com.cccis.cccone.domainObjects.rfcloud.diagnostics.DiagnosticsScanModule;
import com.cccis.cccone.domainObjects.rfcloud.diagnostics.DiagnosticsScanReport;
import com.cccis.framework.core.android.tools.ResourceResolver;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DiagnosticsScanReportViewModels.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B#\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ5\u0010\n\u001a\u0002H\u000b\"\b\b\u0000\u0010\u000b*\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u0002H\u000b0\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0014¢\u0006\u0002\u0010\u0013R\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/cccis/cccone/views/diagnostic/history/report/DiagnosticsCodesViewModelFactory;", "Landroidx/lifecycle/AbstractSavedStateViewModelFactory;", "report", "Lcom/cccis/cccone/domainObjects/rfcloud/diagnostics/DiagnosticsScanReport;", "resources", "Lcom/cccis/framework/core/android/tools/ResourceResolver;", "savedStateRegistryOwner", "Landroidx/savedstate/SavedStateRegistryOwner;", "<init>", "(Lcom/cccis/cccone/domainObjects/rfcloud/diagnostics/DiagnosticsScanReport;Lcom/cccis/framework/core/android/tools/ResourceResolver;Landroidx/savedstate/SavedStateRegistryOwner;)V", "create", "T", "Landroidx/lifecycle/ViewModel;", "key", "", "modelClass", "Ljava/lang/Class;", "handle", "Landroidx/lifecycle/SavedStateHandle;", "(Ljava/lang/String;Ljava/lang/Class;Landroidx/lifecycle/SavedStateHandle;)Landroidx/lifecycle/ViewModel;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class DiagnosticsCodesViewModelFactory extends AbstractSavedStateViewModelFactory {
    public static final int $stable = 8;
    private final DiagnosticsScanReport report;
    private final ResourceResolver resources;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DiagnosticsCodesViewModelFactory(DiagnosticsScanReport diagnosticsScanReport, ResourceResolver resourceResolver, SavedStateRegistryOwner savedStateRegistryOwner) {
        super(savedStateRegistryOwner, null);
        Intrinsics.checkNotNullParameter(savedStateRegistryOwner, "savedStateRegistryOwner");
        this.report = diagnosticsScanReport;
        this.resources = resourceResolver;
    }

    @Override // androidx.lifecycle.AbstractSavedStateViewModelFactory
    protected <T extends ViewModel> T create(String key, Class<T> modelClass, SavedStateHandle handle) {
        List<DiagnosticsScanModule> listEmptyList;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        Intrinsics.checkNotNullParameter(handle, "handle");
        DiagnosticsScanReport diagnosticsScanReport = this.report;
        if (diagnosticsScanReport == null || (listEmptyList = diagnosticsScanReport.getModules()) == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        return new DiagnosticsScanReportCodesViewModel(listEmptyList, this.report, this.resources, handle);
    }
}
