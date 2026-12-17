package com.cccis.cccone.p002domainobjects.workfile.predictTotalLoss;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RFAppTotalLossPredictionRequest.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\b\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00030\bHÆ\u0003J\t\u0010\u001a\u001a\u00020\nHÆ\u0003JA\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\b2\b\b\u0002\u0010\t\u001a\u00020\nHÆ\u0001J\u0014\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001f\u001a\u00020\u0005HÖ\u0081\u0004J\n\u0010 \u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006!"}, d2 = {"Lcom/cccis/cccone/domainobjects/workfile/predictTotalLoss/RFAppTotalLossPredictionRequest;", "", "companyCode", "", "repairOrderID", "", "claimNumber", "images", "", "vehicleInfo", "Lcom/cccis/cccone/domainobjects/workfile/predictTotalLoss/RFAppPredictionVehicleInfo;", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/util/List;Lcom/cccis/cccone/domainobjects/workfile/predictTotalLoss/RFAppPredictionVehicleInfo;)V", "getCompanyCode", "()Ljava/lang/String;", "getRepairOrderID", "()I", "getClaimNumber", "getImages", "()Ljava/util/List;", "getVehicleInfo", "()Lcom/cccis/cccone/domainobjects/workfile/predictTotalLoss/RFAppPredictionVehicleInfo;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "libCCCDomainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class RFAppTotalLossPredictionRequest {
    private final String claimNumber;
    private final String companyCode;
    private final List<String> images;
    private final int repairOrderID;
    private final RFAppPredictionVehicleInfo vehicleInfo;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ RFAppTotalLossPredictionRequest copy$default(RFAppTotalLossPredictionRequest rFAppTotalLossPredictionRequest, String str, int i, String str2, List list, RFAppPredictionVehicleInfo rFAppPredictionVehicleInfo, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = rFAppTotalLossPredictionRequest.companyCode;
        }
        if ((i2 & 2) != 0) {
            i = rFAppTotalLossPredictionRequest.repairOrderID;
        }
        if ((i2 & 4) != 0) {
            str2 = rFAppTotalLossPredictionRequest.claimNumber;
        }
        if ((i2 & 8) != 0) {
            list = rFAppTotalLossPredictionRequest.images;
        }
        if ((i2 & 16) != 0) {
            rFAppPredictionVehicleInfo = rFAppTotalLossPredictionRequest.vehicleInfo;
        }
        RFAppPredictionVehicleInfo rFAppPredictionVehicleInfo2 = rFAppPredictionVehicleInfo;
        String str3 = str2;
        return rFAppTotalLossPredictionRequest.copy(str, i, str3, list, rFAppPredictionVehicleInfo2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCompanyCode() {
        return this.companyCode;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getRepairOrderID() {
        return this.repairOrderID;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getClaimNumber() {
        return this.claimNumber;
    }

    public final List<String> component4() {
        return this.images;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final RFAppPredictionVehicleInfo getVehicleInfo() {
        return this.vehicleInfo;
    }

    public final RFAppTotalLossPredictionRequest copy(String companyCode, int repairOrderID, String claimNumber, List<String> images, RFAppPredictionVehicleInfo vehicleInfo) {
        Intrinsics.checkNotNullParameter(companyCode, "companyCode");
        Intrinsics.checkNotNullParameter(claimNumber, "claimNumber");
        Intrinsics.checkNotNullParameter(images, "images");
        Intrinsics.checkNotNullParameter(vehicleInfo, "vehicleInfo");
        return new RFAppTotalLossPredictionRequest(companyCode, repairOrderID, claimNumber, images, vehicleInfo);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RFAppTotalLossPredictionRequest)) {
            return false;
        }
        RFAppTotalLossPredictionRequest rFAppTotalLossPredictionRequest = (RFAppTotalLossPredictionRequest) other;
        return Intrinsics.areEqual(this.companyCode, rFAppTotalLossPredictionRequest.companyCode) && this.repairOrderID == rFAppTotalLossPredictionRequest.repairOrderID && Intrinsics.areEqual(this.claimNumber, rFAppTotalLossPredictionRequest.claimNumber) && Intrinsics.areEqual(this.images, rFAppTotalLossPredictionRequest.images) && Intrinsics.areEqual(this.vehicleInfo, rFAppTotalLossPredictionRequest.vehicleInfo);
    }

    public int hashCode() {
        return (((((((this.companyCode.hashCode() * 31) + Integer.hashCode(this.repairOrderID)) * 31) + this.claimNumber.hashCode()) * 31) + this.images.hashCode()) * 31) + this.vehicleInfo.hashCode();
    }

    public String toString() {
        return "RFAppTotalLossPredictionRequest(companyCode=" + this.companyCode + ", repairOrderID=" + this.repairOrderID + ", claimNumber=" + this.claimNumber + ", images=" + this.images + ", vehicleInfo=" + this.vehicleInfo + ")";
    }

    public RFAppTotalLossPredictionRequest(String companyCode, int i, String claimNumber, List<String> images, RFAppPredictionVehicleInfo vehicleInfo) {
        Intrinsics.checkNotNullParameter(companyCode, "companyCode");
        Intrinsics.checkNotNullParameter(claimNumber, "claimNumber");
        Intrinsics.checkNotNullParameter(images, "images");
        Intrinsics.checkNotNullParameter(vehicleInfo, "vehicleInfo");
        this.companyCode = companyCode;
        this.repairOrderID = i;
        this.claimNumber = claimNumber;
        this.images = images;
        this.vehicleInfo = vehicleInfo;
    }

    public final String getCompanyCode() {
        return this.companyCode;
    }

    public final int getRepairOrderID() {
        return this.repairOrderID;
    }

    public final String getClaimNumber() {
        return this.claimNumber;
    }

    public final List<String> getImages() {
        return this.images;
    }

    public final RFAppPredictionVehicleInfo getVehicleInfo() {
        return this.vehicleInfo;
    }
}
