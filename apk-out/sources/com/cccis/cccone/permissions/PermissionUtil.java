package com.cccis.cccone.permissions;

import com.cccis.cccone.app.AppViewModel;
import com.cccis.cccone.p002domainobjects.ClientDeploymentFeatureCodes;
import com.cccis.cccone.p002domainobjects.FeatureCodes;
import com.cccis.cccone.p002domainobjects.PermissionCodes;
import com.cccis.cccone.p002domainobjects.ReferenceData;
import com.cccis.cccone.p002domainobjects.ReferenceDataEntry;
import com.cccis.cccone.p002domainobjects.RepairFacilityReferenceData;
import com.cccis.cccone.p002domainobjects.TechUserPermissionCode;
import com.cccis.cccone.services.authorization.AuthorizationService;
import com.cccis.cccone.services.clientFeature.IClientFeatureService;
import com.cccis.cccone.services.referenceData.ReferenceDataService;
import com.cccis.cccone.views.kpi.IKPIPermissionsHelper;
import com.cccis.cccone.views.navigationHub.RepairFacilityViewModel;
import java.util.ArrayList;
import java.util.Iterator;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PermissionUtil.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0016\b\u0007\u0018\u00002\u00020\u0001B1\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u0010R\u0011\u0010\u0011\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\u0012\u001a\u00020\u000f8F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0010R\u0011\u0010\u0013\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0010R\u0011\u0010\u0014\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0010R\u0011\u0010\u0015\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0010R\u0011\u0010\u0016\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0010R\u0011\u0010\u0018\u001a\u00020\u000f8F¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0010R\u0011\u0010\u0019\u001a\u00020\u000f8F¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u0010R\u0011\u0010\u001a\u001a\u00020\u000f8F¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u0010R\u0011\u0010\u001b\u001a\u00020\u000f8F¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u0010R\u0011\u0010\u001c\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0010R\u0011\u0010\u001e\u001a\u00020\u000f8F¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u0010R\u000e\u0010\u001f\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010 \u001a\u00020\u000f8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b \u0010\u0010R\u0014\u0010!\u001a\u00020\u000f8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\"\u0010\u0010R\u0011\u0010#\u001a\u00020\u000f8F¢\u0006\u0006\u001a\u0004\b$\u0010\u0010¨\u0006%"}, d2 = {"Lcom/cccis/cccone/permissions/PermissionUtil;", "", "authorizationService", "Lcom/cccis/cccone/services/authorization/AuthorizationService;", "clientFeatureService", "Lcom/cccis/cccone/services/clientFeature/IClientFeatureService;", "kpiPermissionsHelper", "Lcom/cccis/cccone/views/kpi/IKPIPermissionsHelper;", "referenceDataService", "Lcom/cccis/cccone/services/referenceData/ReferenceDataService;", "appViewModel", "Lcom/cccis/cccone/app/AppViewModel;", "<init>", "(Lcom/cccis/cccone/services/authorization/AuthorizationService;Lcom/cccis/cccone/services/clientFeature/IClientFeatureService;Lcom/cccis/cccone/views/kpi/IKPIPermissionsHelper;Lcom/cccis/cccone/services/referenceData/ReferenceDataService;Lcom/cccis/cccone/app/AppViewModel;)V", "isKpiEnabled", "", "()Z", "isKpiAvailable", "isCarwiseEnabled", "isFastIdEnabled", "isCodeScanAllowed", "isDiagnosticDashboardAllowed", "userCanVinScan", "getUserCanVinScan", "isHRPayAvailable", "isPayWFAvailable", "isTimeClockAvailable", "isMyPayAvailable", "hasTLValuationRequestFeatureCode", "getHasTLValuationRequestFeatureCode", "isMobileTLValuationClientFeatureEnabled", "hasPartsFeature", "isPayWorkflowEnabled", "hasInvoiceOrPartsPermission", "getHasInvoiceOrPartsPermission", "doesUserHaveInvoiceAccess", "getDoesUserHaveInvoiceAccess", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class PermissionUtil {
    public static final int $stable = 8;
    private final AppViewModel appViewModel;
    private final AuthorizationService authorizationService;
    private final IClientFeatureService clientFeatureService;
    private final boolean hasPartsFeature;
    private final boolean hasTLValuationRequestFeatureCode;
    private final boolean isCodeScanAllowed;
    private final boolean isDiagnosticDashboardAllowed;
    private final boolean isFastIdEnabled;
    private final boolean isKpiAvailable;
    private final boolean isKpiEnabled;
    private final ReferenceDataService referenceDataService;
    private final boolean userCanVinScan;

    @Inject
    public PermissionUtil(AuthorizationService authorizationService, IClientFeatureService clientFeatureService, IKPIPermissionsHelper kpiPermissionsHelper, ReferenceDataService referenceDataService, AppViewModel appViewModel) {
        Intrinsics.checkNotNullParameter(authorizationService, "authorizationService");
        Intrinsics.checkNotNullParameter(clientFeatureService, "clientFeatureService");
        Intrinsics.checkNotNullParameter(kpiPermissionsHelper, "kpiPermissionsHelper");
        Intrinsics.checkNotNullParameter(referenceDataService, "referenceDataService");
        Intrinsics.checkNotNullParameter(appViewModel, "appViewModel");
        this.authorizationService = authorizationService;
        this.clientFeatureService = clientFeatureService;
        this.referenceDataService = referenceDataService;
        this.appViewModel = appViewModel;
        this.isKpiEnabled = kpiPermissionsHelper.doesUserHavePermission() && kpiPermissionsHelper.doesUserHaveAccess();
        this.isKpiAvailable = kpiPermissionsHelper.isKPIAvailable();
        this.isFastIdEnabled = !appViewModel.getRepairer().isEstimatingOnly && authorizationService.hasFeatureCode(FeatureCodes.CCWRO);
        this.isCodeScanAllowed = !appViewModel.isUserTechnician() || appViewModel.getUser().hasPermission(TechUserPermissionCode.PerformDiagnosticsScan.getValue());
        this.isDiagnosticDashboardAllowed = !appViewModel.isUserTechnician() || appViewModel.getUser().hasPermission(TechUserPermissionCode.ViewDiagnosticsDashboard.getValue());
        this.userCanVinScan = !appViewModel.isUserTechnician();
        this.hasTLValuationRequestFeatureCode = authorizationService.hasFeatureCode(FeatureCodes.VSCOP);
        this.hasPartsFeature = authorizationService.hasFeatureCode(FeatureCodes.CCWPT);
    }

    /* JADX INFO: renamed from: isKpiEnabled, reason: from getter */
    public final boolean getIsKpiEnabled() {
        return this.isKpiEnabled;
    }

    /* JADX INFO: renamed from: isKpiAvailable, reason: from getter */
    public final boolean getIsKpiAvailable() {
        return this.isKpiAvailable;
    }

    public final boolean isCarwiseEnabled() {
        RepairFacilityViewModel selectedRepairFacilityViewModel = this.appViewModel.getSelectedRepairFacilityViewModel();
        return selectedRepairFacilityViewModel != null && selectedRepairFacilityViewModel.isCarwiseEnabled();
    }

    /* JADX INFO: renamed from: isFastIdEnabled, reason: from getter */
    public final boolean getIsFastIdEnabled() {
        return this.isFastIdEnabled;
    }

    /* JADX INFO: renamed from: isCodeScanAllowed, reason: from getter */
    public final boolean getIsCodeScanAllowed() {
        return this.isCodeScanAllowed;
    }

    /* JADX INFO: renamed from: isDiagnosticDashboardAllowed, reason: from getter */
    public final boolean getIsDiagnosticDashboardAllowed() {
        return this.isDiagnosticDashboardAllowed;
    }

    public final boolean getUserCanVinScan() {
        return this.userCanVinScan;
    }

    public final boolean isHRPayAvailable() {
        return this.authorizationService.hasFeatureCode(FeatureCodes.HR_PAY);
    }

    public final boolean isPayWFAvailable() {
        return this.authorizationService.hasFeatureCode(FeatureCodes.PAYWF) && isPayWorkflowEnabled();
    }

    public final boolean isTimeClockAvailable() {
        RepairFacilityViewModel selectedRepairFacilityViewModel;
        return this.authorizationService.hasFeatureCode(FeatureCodes.PAYWF) && (selectedRepairFacilityViewModel = this.appViewModel.getSelectedRepairFacilityViewModel()) != null && selectedRepairFacilityViewModel.isModernTimeClockEnabled();
    }

    public final boolean isMyPayAvailable() {
        if (this.appViewModel.getRepairer().isEstimatingOnly) {
            return false;
        }
        return isHRPayAvailable() || isPayWFAvailable();
    }

    public final boolean getHasTLValuationRequestFeatureCode() {
        return this.hasTLValuationRequestFeatureCode;
    }

    public final boolean isMobileTLValuationClientFeatureEnabled() {
        return this.clientFeatureService.isClientFeatureEnabled(ClientDeploymentFeatureCodes.EnableMobileTotalLossValuation);
    }

    private final boolean isPayWorkflowEnabled() {
        ReferenceDataEntry<RepairFacilityReferenceData> referenceDataEntry;
        ArrayList<RepairFacilityReferenceData> arrayList;
        Object next;
        ReferenceData cachedReferenceData = this.referenceDataService.getCachedReferenceData();
        if (cachedReferenceData == null || (referenceDataEntry = cachedReferenceData.repairFacilities) == null || (arrayList = referenceDataEntry.items) == null) {
            return false;
        }
        Iterator<T> it = arrayList.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((RepairFacilityReferenceData) next).repairFacilityID != this.appViewModel.requireDefaultRepairFacility().getId());
        RepairFacilityReferenceData repairFacilityReferenceData = (RepairFacilityReferenceData) next;
        if (repairFacilityReferenceData != null) {
            return repairFacilityReferenceData.isPayWorkflowEnabled;
        }
        return false;
    }

    private final boolean getHasInvoiceOrPartsPermission() {
        return this.appViewModel.getUser().hasPermission(PermissionCodes.managePartsDashboard) || this.appViewModel.getUser().hasPermission(PermissionCodes.manageInvoices);
    }

    public final boolean getDoesUserHaveInvoiceAccess() {
        RepairFacilityViewModel selectedRepairFacilityViewModel;
        return !this.appViewModel.isUserTechnician() && (selectedRepairFacilityViewModel = this.appViewModel.getSelectedRepairFacilityViewModel()) != null && selectedRepairFacilityViewModel.isInvoiceScanEnabled() && this.hasPartsFeature && getHasInvoiceOrPartsPermission();
    }
}
