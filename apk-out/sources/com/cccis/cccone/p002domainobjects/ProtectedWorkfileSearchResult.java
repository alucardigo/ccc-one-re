package com.cccis.cccone.p002domainobjects;

import androidx.autofill.HintConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ProtectedWorkfileSearchResult.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\n\u0018\u00002\u00020\u0001:\u0001\u0010B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R*\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u00078V@VX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR*\u0010\r\u001a\u0004\u0018\u00010\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u00078V@VX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\n\"\u0004\b\u000f\u0010\f¨\u0006\u0011"}, d2 = {"Lcom/cccis/cccone/domainobjects/ProtectedWorkfileSearchResult;", "Lcom/cccis/cccone/domainobjects/WorkfileSearchResult;", "hidePII", "", "<init>", "(Z)V", "value", "", "firstName", "getFirstName", "()Ljava/lang/String;", "setFirstName", "(Ljava/lang/String;)V", HintConstants.AUTOFILL_HINT_PHONE_NUMBER, "getPhoneNumber", "setPhoneNumber", "Factory", "libCCCDomainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ProtectedWorkfileSearchResult extends WorkfileSearchResult {
    private String firstName;
    private final boolean hidePII;
    private String phoneNumber;

    public ProtectedWorkfileSearchResult(boolean z) {
        super(0L, null, null, null, null, null, false, null, null, null, null, null, null, null, null, null, null, null, 262143, null);
        this.hidePII = z;
    }

    @Override // com.cccis.cccone.p002domainobjects.WorkfileSearchResult
    public String getFirstName() {
        if (this.hidePII) {
            return null;
        }
        return this.firstName;
    }

    @Override // com.cccis.cccone.p002domainobjects.WorkfileSearchResult
    public void setFirstName(String str) {
        if (this.hidePII) {
            return;
        }
        this.firstName = str;
    }

    @Override // com.cccis.cccone.p002domainobjects.WorkfileSearchResult
    public String getPhoneNumber() {
        if (this.hidePII) {
            return null;
        }
        return this.phoneNumber;
    }

    @Override // com.cccis.cccone.p002domainobjects.WorkfileSearchResult
    public void setPhoneNumber(String str) {
        if (this.hidePII) {
            return;
        }
        this.phoneNumber = str;
    }

    /* JADX INFO: compiled from: ProtectedWorkfileSearchResult.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/cccis/cccone/domainobjects/ProtectedWorkfileSearchResult$Factory;", "", "hidePII", "", "<init>", "(Z)V", "create", "Lcom/cccis/cccone/domainobjects/ProtectedWorkfileSearchResult;", "searchResult", "Lcom/cccis/cccone/domainobjects/WorkfileSearchResult;", "libCCCDomainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Factory {
        private final boolean hidePII;

        public Factory(boolean z) {
            this.hidePII = z;
        }

        public final ProtectedWorkfileSearchResult create(WorkfileSearchResult searchResult) {
            Intrinsics.checkNotNullParameter(searchResult, "searchResult");
            ProtectedWorkfileSearchResult protectedWorkfileSearchResult = new ProtectedWorkfileSearchResult(this.hidePII);
            protectedWorkfileSearchResult.setId(searchResult.getId());
            protectedWorkfileSearchResult.setRepairOrderNumber(searchResult.getRepairOrderNumber());
            protectedWorkfileSearchResult.setJobNumber(searchResult.getJobNumber());
            protectedWorkfileSearchResult.setLastName(searchResult.getLastName());
            protectedWorkfileSearchResult.setCompanyName(searchResult.getCompanyName());
            protectedWorkfileSearchResult.setIndividual(searchResult.getIsIndividual());
            protectedWorkfileSearchResult.setPrimaryPhotoGuid(searchResult.getPrimaryPhotoGuid());
            protectedWorkfileSearchResult.setVehicleInfo(searchResult.getVehicleInfo());
            protectedWorkfileSearchResult.setInsuranceCompanyName(searchResult.getInsuranceCompanyName());
            protectedWorkfileSearchResult.setInsuranceClaimNumber(searchResult.getInsuranceClaimNumber());
            protectedWorkfileSearchResult.setServiceWriterDisplayName(searchResult.getServiceWriterDisplayName());
            protectedWorkfileSearchResult.setServiceWriterWorkerID(searchResult.getServiceWriterWorkerID());
            protectedWorkfileSearchResult.setVehicleOutDateTime(searchResult.getVehicleOutDateTime());
            protectedWorkfileSearchResult.setVehicleInDateTime(searchResult.getVehicleInDateTime());
            protectedWorkfileSearchResult.setVehicleIn(searchResult.getIsVehicleIn());
            protectedWorkfileSearchResult.setVehicleOut(searchResult.getIsVehicleOut());
            if (!protectedWorkfileSearchResult.hidePII) {
                protectedWorkfileSearchResult.setFirstName(searchResult.getFirstName());
                protectedWorkfileSearchResult.setPhoneNumber(searchResult.getPhoneNumber());
            }
            return protectedWorkfileSearchResult;
        }
    }
}
