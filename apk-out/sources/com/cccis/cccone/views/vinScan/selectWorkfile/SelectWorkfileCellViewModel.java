package com.cccis.cccone.views.vinScan.selectWorkfile;

import com.cccis.cccone.app.AppViewModel;
import com.cccis.cccone.constants.Strings;
import com.cccis.cccone.p002domainobjects.Claim;
import com.cccis.cccone.p002domainobjects.CustomerVisitStageType;
import com.cccis.cccone.p002domainobjects.InsuranceCompany;
import com.cccis.cccone.p002domainobjects.RepairOrderPayerType;
import com.cccis.cccone.p002domainobjects.WorkFile;
import io.ktor.sse.ServerSentEventKt;
import java.text.NumberFormat;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SelectWorkfileCellViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001a\u0010\f\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0018\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u000f\"\u0004\b\u001a\u0010\u0011R\u001a\u0010\u001b\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u000f\"\u0004\b\u001d\u0010\u0011R\u001a\u0010\u001e\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u000f\"\u0004\b \u0010\u0011¨\u0006!"}, d2 = {"Lcom/cccis/cccone/views/vinScan/selectWorkfile/SelectWorkfileCellViewModel;", "", "workfile", "Lcom/cccis/cccone/domainobjects/WorkFile;", "appViewModel", "Lcom/cccis/cccone/app/AppViewModel;", "<init>", "(Lcom/cccis/cccone/domainobjects/WorkFile;Lcom/cccis/cccone/app/AppViewModel;)V", "getWorkfile", "()Lcom/cccis/cccone/domainobjects/WorkFile;", "getAppViewModel", "()Lcom/cccis/cccone/app/AppViewModel;", "ownerName", "", "getOwnerName", "()Ljava/lang/String;", "setOwnerName", "(Ljava/lang/String;)V", "createDateTimeOrAssignmentRecievedDate", "Ljava/util/Date;", "getCreateDateTimeOrAssignmentRecievedDate", "()Ljava/util/Date;", "setCreateDateTimeOrAssignmentRecievedDate", "(Ljava/util/Date;)V", "insuranceCompanyOrPayerName", "getInsuranceCompanyOrPayerName", "setInsuranceCompanyOrPayerName", "claimRoJobNumber", "getClaimRoJobNumber", "setClaimRoJobNumber", "estimateCostOrAssignment", "getEstimateCostOrAssignment", "setEstimateCostOrAssignment", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class SelectWorkfileCellViewModel {
    public static final int $stable = 8;
    private final AppViewModel appViewModel;
    private String claimRoJobNumber;
    private Date createDateTimeOrAssignmentRecievedDate;
    private String estimateCostOrAssignment;
    private String insuranceCompanyOrPayerName;
    private String ownerName;
    private final WorkFile workfile;

    public SelectWorkfileCellViewModel(WorkFile workfile, AppViewModel appViewModel) {
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(workfile, "workfile");
        Intrinsics.checkNotNullParameter(appViewModel, "appViewModel");
        this.workfile = workfile;
        this.appViewModel = appViewModel;
        this.ownerName = "";
        this.insuranceCompanyOrPayerName = "";
        this.claimRoJobNumber = "Claim #";
        this.estimateCostOrAssignment = "";
        boolean zIsUserTechnician = appViewModel.isUserTechnician();
        this.ownerName = workfile.getPrimaryContact(zIsUserTechnician).getDisplayName(zIsUserTechnician);
        Claim claimInfo = workfile.claimInfo;
        Intrinsics.checkNotNullExpressionValue(claimInfo, "claimInfo");
        String claimNumber = claimInfo.getClaimNumber();
        RepairOrderPayerType payer = claimInfo.getPayer();
        boolean z = payer == RepairOrderPayerType.REPAIR_ORDER_PAYER_TYPE_INSURANCE_COMPANY;
        boolean z2 = workfile.stage == CustomerVisitStageType.CUSTOMER_VISIT_STAGE_ASSIGNMENT;
        boolean z3 = appViewModel.getRepairer().isEstimatingOnly;
        if (z2 && workfile.assignmentReceivedDate != null) {
            this.createDateTimeOrAssignmentRecievedDate = workfile.assignmentReceivedDate;
        } else if (!z2) {
            this.createDateTimeOrAssignmentRecievedDate = workfile.createdDateTime;
        }
        if (z2 || z) {
            InsuranceCompany insuranceCompany = claimInfo.getInsuranceCompany();
            this.insuranceCompanyOrPayerName = (insuranceCompany == null || (str = insuranceCompany.carrierName) == null) ? Strings.UNKNOWN_STRING : str;
            if (claimNumber != null) {
                this.claimRoJobNumber = this.claimRoJobNumber + ServerSentEventKt.SPACE + claimNumber;
            }
        } else if (payer != null) {
            String string = payer.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            this.insuranceCompanyOrPayerName = string;
            if (z3 && workfile.jobNumber != null) {
                this.claimRoJobNumber = this.claimRoJobNumber + ServerSentEventKt.SPACE + workfile.jobNumber;
            } else if (workfile.repairOrderNumber != null) {
                this.claimRoJobNumber = this.claimRoJobNumber + ServerSentEventKt.SPACE + workfile.repairOrderNumber;
            }
        }
        if (z2) {
            str2 = "Asgn";
        } else {
            NumberFormat currencyInstance = NumberFormat.getCurrencyInstance();
            Double estimateGrossAmount = workfile.estimateInfo.getEstimateGrossAmount();
            if (estimateGrossAmount == null) {
                str2 = currencyInstance.format(0L);
            } else {
                str2 = currencyInstance.format(estimateGrossAmount.doubleValue());
            }
            Intrinsics.checkNotNull(str2);
        }
        this.estimateCostOrAssignment = str2;
    }

    public final WorkFile getWorkfile() {
        return this.workfile;
    }

    public final AppViewModel getAppViewModel() {
        return this.appViewModel;
    }

    public final String getOwnerName() {
        return this.ownerName;
    }

    public final void setOwnerName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.ownerName = str;
    }

    public final Date getCreateDateTimeOrAssignmentRecievedDate() {
        return this.createDateTimeOrAssignmentRecievedDate;
    }

    public final void setCreateDateTimeOrAssignmentRecievedDate(Date date) {
        this.createDateTimeOrAssignmentRecievedDate = date;
    }

    public final String getInsuranceCompanyOrPayerName() {
        return this.insuranceCompanyOrPayerName;
    }

    public final void setInsuranceCompanyOrPayerName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.insuranceCompanyOrPayerName = str;
    }

    public final String getClaimRoJobNumber() {
        return this.claimRoJobNumber;
    }

    public final void setClaimRoJobNumber(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.claimRoJobNumber = str;
    }

    public final String getEstimateCostOrAssignment() {
        return this.estimateCostOrAssignment;
    }

    public final void setEstimateCostOrAssignment(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.estimateCostOrAssignment = str;
    }
}
