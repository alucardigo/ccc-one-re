package com.cccis.cccone.services.workfile;

import com.cccis.cccone.p002domainobjects.ProtectedWorkfileSearchResult;
import com.cccis.cccone.p002domainobjects.Vehicle;
import com.cccis.cccone.p002domainobjects.WorkFile;
import com.cccis.cccone.p002domainobjects.WorkfileContact;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WorkfileMetaData.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u00109\u001a\u00020:2\u0006\u0010\u0004\u001a\u00020\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0013\"\u0004\b\u0018\u0010\u0015R\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0013\"\u0004\b\u001b\u0010\u0015R\u001a\u0010\u001c\u001a\u00020\u001dX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u001c\u0010\"\u001a\u0004\u0018\u00010\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u0013\"\u0004\b$\u0010\u0015R\u001e\u0010%\u001a\u0004\u0018\u00010&X\u0086\u000e¢\u0006\u0010\n\u0002\u0010+\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\u001c\u0010,\u001a\u0004\u0018\u00010\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010\u0013\"\u0004\b.\u0010\u0015R\u001c\u0010/\u001a\u0004\u0018\u00010\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b0\u0010\u0013\"\u0004\b1\u0010\u0015R\u001c\u00102\u001a\u0004\u0018\u00010\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b3\u0010\u0013\"\u0004\b4\u0010\u0015R\u001a\u00105\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b5\u00106\"\u0004\b7\u00108¨\u0006;"}, d2 = {"Lcom/cccis/cccone/services/workfile/WorkfileMetaData;", "", "workfile", "Lcom/cccis/cccone/domainobjects/WorkFile;", "hidePII", "", "<init>", "(Lcom/cccis/cccone/domainobjects/WorkFile;Z)V", "getWorkfile", "()Lcom/cccis/cccone/domainobjects/WorkFile;", "workfileId", "", "getWorkfileId", "()J", "setWorkfileId", "(J)V", "primaryPhotoGuid", "", "getPrimaryPhotoGuid", "()Ljava/lang/String;", "setPrimaryPhotoGuid", "(Ljava/lang/String;)V", "jobNumber", "getJobNumber", "setJobNumber", "repairOrderNumber", "getRepairOrderNumber", "setRepairOrderNumber", "vehicleInfo", "Lcom/cccis/cccone/domainobjects/Vehicle;", "getVehicleInfo", "()Lcom/cccis/cccone/domainobjects/Vehicle;", "setVehicleInfo", "(Lcom/cccis/cccone/domainobjects/Vehicle;)V", "serviceWriterDisplayName", "getServiceWriterDisplayName", "setServiceWriterDisplayName", "serviceWriterWorkerID", "", "getServiceWriterWorkerID", "()Ljava/lang/Integer;", "setServiceWriterWorkerID", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "firstName", "getFirstName", "setFirstName", "lastName", "getLastName", "setLastName", "companyName", "getCompanyName", "setCompanyName", "isIndividual", "()Z", "setIndividual", "(Z)V", "toSearchResult", "Lcom/cccis/cccone/domainobjects/ProtectedWorkfileSearchResult;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class WorkfileMetaData {
    public static final int $stable = 8;
    private String companyName;
    private String firstName;
    private boolean isIndividual;
    private String jobNumber;
    private String lastName;
    private String primaryPhotoGuid;
    private String repairOrderNumber;
    private String serviceWriterDisplayName;
    private Integer serviceWriterWorkerID;
    private Vehicle vehicleInfo;
    private final WorkFile workfile;
    private long workfileId;

    public WorkfileMetaData(WorkFile workfile, boolean z) {
        Intrinsics.checkNotNullParameter(workfile, "workfile");
        this.workfile = workfile;
        Long id = workfile.id;
        Intrinsics.checkNotNullExpressionValue(id, "id");
        this.workfileId = id.longValue();
        this.primaryPhotoGuid = workfile.primaryPhotoGuid;
        this.jobNumber = workfile.jobNumber;
        this.repairOrderNumber = workfile.repairOrderNumber;
        Vehicle vehicleInfo = workfile.vehicleInfo;
        Intrinsics.checkNotNullExpressionValue(vehicleInfo, "vehicleInfo");
        this.vehicleInfo = vehicleInfo;
        this.serviceWriterDisplayName = workfile.serviceWriterDisplayName;
        this.serviceWriterWorkerID = workfile.serviceWriterWorkerID;
        WorkfileContact owner = workfile.getOwner(z);
        Intrinsics.checkNotNullExpressionValue(owner, "getOwner(...)");
        this.firstName = owner.getFirstName();
        this.lastName = owner.getLastName();
        this.companyName = owner.getCompanyName();
        this.isIndividual = owner.getIsIndividual();
    }

    public final WorkFile getWorkfile() {
        return this.workfile;
    }

    public final long getWorkfileId() {
        return this.workfileId;
    }

    public final void setWorkfileId(long j) {
        this.workfileId = j;
    }

    public final String getPrimaryPhotoGuid() {
        return this.primaryPhotoGuid;
    }

    public final void setPrimaryPhotoGuid(String str) {
        this.primaryPhotoGuid = str;
    }

    public final String getJobNumber() {
        return this.jobNumber;
    }

    public final void setJobNumber(String str) {
        this.jobNumber = str;
    }

    public final String getRepairOrderNumber() {
        return this.repairOrderNumber;
    }

    public final void setRepairOrderNumber(String str) {
        this.repairOrderNumber = str;
    }

    public final Vehicle getVehicleInfo() {
        return this.vehicleInfo;
    }

    public final void setVehicleInfo(Vehicle vehicle) {
        Intrinsics.checkNotNullParameter(vehicle, "<set-?>");
        this.vehicleInfo = vehicle;
    }

    public final String getServiceWriterDisplayName() {
        return this.serviceWriterDisplayName;
    }

    public final void setServiceWriterDisplayName(String str) {
        this.serviceWriterDisplayName = str;
    }

    public final Integer getServiceWriterWorkerID() {
        return this.serviceWriterWorkerID;
    }

    public final void setServiceWriterWorkerID(Integer num) {
        this.serviceWriterWorkerID = num;
    }

    public final String getFirstName() {
        return this.firstName;
    }

    public final void setFirstName(String str) {
        this.firstName = str;
    }

    public final String getLastName() {
        return this.lastName;
    }

    public final void setLastName(String str) {
        this.lastName = str;
    }

    public final String getCompanyName() {
        return this.companyName;
    }

    public final void setCompanyName(String str) {
        this.companyName = str;
    }

    /* JADX INFO: renamed from: isIndividual, reason: from getter */
    public final boolean getIsIndividual() {
        return this.isIndividual;
    }

    public final void setIndividual(boolean z) {
        this.isIndividual = z;
    }

    public final ProtectedWorkfileSearchResult toSearchResult(boolean hidePII) {
        ProtectedWorkfileSearchResult protectedWorkfileSearchResult = new ProtectedWorkfileSearchResult(hidePII);
        protectedWorkfileSearchResult.setCompanyName(this.companyName);
        protectedWorkfileSearchResult.setFirstName(this.firstName);
        protectedWorkfileSearchResult.setLastName(this.lastName);
        protectedWorkfileSearchResult.setIndividual(this.isIndividual);
        protectedWorkfileSearchResult.setServiceWriterDisplayName(this.serviceWriterDisplayName);
        protectedWorkfileSearchResult.setServiceWriterWorkerID(this.serviceWriterWorkerID);
        protectedWorkfileSearchResult.setId(this.workfileId);
        protectedWorkfileSearchResult.setJobNumber(this.jobNumber);
        protectedWorkfileSearchResult.setRepairOrderNumber(this.repairOrderNumber);
        protectedWorkfileSearchResult.setPrimaryPhotoGuid(this.primaryPhotoGuid);
        protectedWorkfileSearchResult.setVehicleInfo(this.vehicleInfo);
        return protectedWorkfileSearchResult;
    }
}
