package com.cccis.cccone.domainObjects.rfcloud.workfileSearch;

import androidx.autofill.HintConstants;
import com.cccis.cccone.domainObjects.rfcloud.vehicle.Vehicle;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.datetime.LocalDateTime;

/* JADX INFO: compiled from: WorkfileSearchResult.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\bC\u0018\u00002\u00020\u0001BÛ\u0001\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0013\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0015\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u001a\u0010\u001bR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010!\"\u0004\b%\u0010#R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010!\"\u0004\b'\u0010#R\u001c\u0010\b\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010!\"\u0004\b)\u0010#R\u001c\u0010\t\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010!\"\u0004\b+\u0010#R\u001a\u0010\n\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010,\"\u0004\b-\u0010.R\u001c\u0010\f\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u0010!\"\u0004\b0\u0010#R\u001c\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b1\u00102\"\u0004\b3\u00104R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b5\u0010!\"\u0004\b6\u0010#R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b7\u0010!\"\u0004\b8\u0010#R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b9\u0010!\"\u0004\b:\u0010#R\u001e\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0086\u000e¢\u0006\u0010\n\u0002\u0010?\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b@\u0010A\"\u0004\bB\u0010CR\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u0015X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bD\u0010A\"\u0004\bE\u0010CR\u001e\u0010\u0017\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u0010\n\u0002\u0010I\u001a\u0004\b\u0017\u0010F\"\u0004\bG\u0010HR\u001e\u0010\u0018\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u0010\n\u0002\u0010I\u001a\u0004\b\u0018\u0010F\"\u0004\bJ\u0010HR\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bK\u0010!\"\u0004\bL\u0010#R\u0011\u0010M\u001a\u00020\u000b8F¢\u0006\u0006\u001a\u0004\bM\u0010,R\u0011\u0010N\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\bO\u0010!R\u0011\u0010P\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\bQ\u0010!R\u0011\u0010R\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\bS\u0010!R\u0011\u0010T\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\bU\u0010!R\u0011\u0010V\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\bW\u0010!¨\u0006X"}, d2 = {"Lcom/cccis/cccone/domainObjects/rfcloud/workfileSearch/WorkfileSearchResult;", "", "id", "", "repairOrderNumber", "", "jobNumber", "firstName", "lastName", "companyName", "isIndividual", "", "primaryPhotoGuid", "vehicleInfo", "Lcom/cccis/cccone/domainObjects/rfcloud/vehicle/Vehicle;", "insuranceCompanyName", "insuranceClaimNumber", "serviceWriterDisplayName", "serviceWriterWorkerID", "", "vehicleOutDateTime", "Lkotlinx/datetime/LocalDateTime;", "vehicleInDateTime", "isVehicleIn", "isVehicleOut", HintConstants.AUTOFILL_HINT_PHONE_NUMBER, "<init>", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Lcom/cccis/cccone/domainObjects/rfcloud/vehicle/Vehicle;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Lkotlinx/datetime/LocalDateTime;Lkotlinx/datetime/LocalDateTime;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;)V", "getId", "()J", "setId", "(J)V", "getRepairOrderNumber", "()Ljava/lang/String;", "setRepairOrderNumber", "(Ljava/lang/String;)V", "getJobNumber", "setJobNumber", "getFirstName", "setFirstName", "getLastName", "setLastName", "getCompanyName", "setCompanyName", "()Z", "setIndividual", "(Z)V", "getPrimaryPhotoGuid", "setPrimaryPhotoGuid", "getVehicleInfo", "()Lcom/cccis/cccone/domainObjects/rfcloud/vehicle/Vehicle;", "setVehicleInfo", "(Lcom/cccis/cccone/domainObjects/rfcloud/vehicle/Vehicle;)V", "getInsuranceCompanyName", "setInsuranceCompanyName", "getInsuranceClaimNumber", "setInsuranceClaimNumber", "getServiceWriterDisplayName", "setServiceWriterDisplayName", "getServiceWriterWorkerID", "()Ljava/lang/Integer;", "setServiceWriterWorkerID", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getVehicleOutDateTime", "()Lkotlinx/datetime/LocalDateTime;", "setVehicleOutDateTime", "(Lkotlinx/datetime/LocalDateTime;)V", "getVehicleInDateTime", "setVehicleInDateTime", "()Ljava/lang/Boolean;", "setVehicleIn", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "setVehicleOut", "getPhoneNumber", "setPhoneNumber", "isOnSite", "firstNameText", "getFirstNameText", "lastNameText", "getLastNameText", "companyNameText", "getCompanyNameText", "jobNumberText", "getJobNumberText", "repairOrderNumberText", "getRepairOrderNumberText", "domainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class WorkfileSearchResult {
    private String companyName;
    private String firstName;
    private long id;
    private String insuranceClaimNumber;
    private String insuranceCompanyName;
    private boolean isIndividual;
    private Boolean isVehicleIn;
    private Boolean isVehicleOut;
    private String jobNumber;
    private String lastName;
    private String phoneNumber;
    private String primaryPhotoGuid;
    private String repairOrderNumber;
    private String serviceWriterDisplayName;
    private Integer serviceWriterWorkerID;
    private LocalDateTime vehicleInDateTime;
    private Vehicle vehicleInfo;
    private LocalDateTime vehicleOutDateTime;

    public WorkfileSearchResult() {
        this(0L, null, null, null, null, null, false, null, null, null, null, null, null, null, null, null, null, null, 262143, null);
    }

    public WorkfileSearchResult(long j, String str, String str2, String str3, String str4, String str5, boolean z, String str6, Vehicle vehicle, String str7, String str8, String str9, Integer num, LocalDateTime localDateTime, LocalDateTime localDateTime2, Boolean bool, Boolean bool2, String str10) {
        this.id = j;
        this.repairOrderNumber = str;
        this.jobNumber = str2;
        this.firstName = str3;
        this.lastName = str4;
        this.companyName = str5;
        this.isIndividual = z;
        this.primaryPhotoGuid = str6;
        this.vehicleInfo = vehicle;
        this.insuranceCompanyName = str7;
        this.insuranceClaimNumber = str8;
        this.serviceWriterDisplayName = str9;
        this.serviceWriterWorkerID = num;
        this.vehicleOutDateTime = localDateTime;
        this.vehicleInDateTime = localDateTime2;
        this.isVehicleIn = bool;
        this.isVehicleOut = bool2;
        this.phoneNumber = str10;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ WorkfileSearchResult(long j, String str, String str2, String str3, String str4, String str5, boolean z, String str6, Vehicle vehicle, String str7, String str8, String str9, Integer num, LocalDateTime localDateTime, LocalDateTime localDateTime2, Boolean bool, Boolean bool2, String str10, int i, DefaultConstructorMarker defaultConstructorMarker) {
        long j2 = (i & 1) != 0 ? 0L : j;
        String str11 = (i & 2) != 0 ? null : str;
        String str12 = (i & 4) != 0 ? null : str2;
        String str13 = (i & 8) != 0 ? null : str3;
        String str14 = (i & 16) != 0 ? null : str4;
        String str15 = (i & 32) != 0 ? null : str5;
        boolean z2 = (i & 64) != 0 ? false : z;
        String str16 = (i & 128) != 0 ? null : str6;
        Vehicle vehicle2 = (i & 256) != 0 ? null : vehicle;
        String str17 = (i & 512) != 0 ? null : str7;
        String str18 = (i & 1024) != 0 ? null : str8;
        String str19 = (i & 2048) != 0 ? null : str9;
        Integer num2 = (i & 4096) != 0 ? null : num;
        LocalDateTime localDateTime3 = (i & 8192) != 0 ? null : localDateTime;
        this(j2, str11, str12, str13, str14, str15, z2, str16, vehicle2, str17, str18, str19, num2, localDateTime3, (i & 16384) != 0 ? null : localDateTime2, (32768 & i) != 0 ? null : bool, (i & 65536) != 0 ? null : bool2, (i & 131072) != 0 ? null : str10);
    }

    public final long getId() {
        return this.id;
    }

    public final void setId(long j) {
        this.id = j;
    }

    public final String getRepairOrderNumber() {
        return this.repairOrderNumber;
    }

    public final void setRepairOrderNumber(String str) {
        this.repairOrderNumber = str;
    }

    public final String getJobNumber() {
        return this.jobNumber;
    }

    public final void setJobNumber(String str) {
        this.jobNumber = str;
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

    public final String getPrimaryPhotoGuid() {
        return this.primaryPhotoGuid;
    }

    public final void setPrimaryPhotoGuid(String str) {
        this.primaryPhotoGuid = str;
    }

    public final Vehicle getVehicleInfo() {
        return this.vehicleInfo;
    }

    public final void setVehicleInfo(Vehicle vehicle) {
        this.vehicleInfo = vehicle;
    }

    public final String getInsuranceCompanyName() {
        return this.insuranceCompanyName;
    }

    public final void setInsuranceCompanyName(String str) {
        this.insuranceCompanyName = str;
    }

    public final String getInsuranceClaimNumber() {
        return this.insuranceClaimNumber;
    }

    public final void setInsuranceClaimNumber(String str) {
        this.insuranceClaimNumber = str;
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

    public final LocalDateTime getVehicleOutDateTime() {
        return this.vehicleOutDateTime;
    }

    public final void setVehicleOutDateTime(LocalDateTime localDateTime) {
        this.vehicleOutDateTime = localDateTime;
    }

    public final LocalDateTime getVehicleInDateTime() {
        return this.vehicleInDateTime;
    }

    public final void setVehicleInDateTime(LocalDateTime localDateTime) {
        this.vehicleInDateTime = localDateTime;
    }

    /* JADX INFO: renamed from: isVehicleIn, reason: from getter */
    public final Boolean getIsVehicleIn() {
        return this.isVehicleIn;
    }

    public final void setVehicleIn(Boolean bool) {
        this.isVehicleIn = bool;
    }

    /* JADX INFO: renamed from: isVehicleOut, reason: from getter */
    public final Boolean getIsVehicleOut() {
        return this.isVehicleOut;
    }

    public final void setVehicleOut(Boolean bool) {
        this.isVehicleOut = bool;
    }

    public final String getPhoneNumber() {
        return this.phoneNumber;
    }

    public final void setPhoneNumber(String str) {
        this.phoneNumber = str;
    }

    public final boolean isOnSite() {
        Boolean bool;
        return Intrinsics.areEqual((Object) this.isVehicleIn, (Object) true) && ((bool = this.isVehicleOut) == null || Intrinsics.areEqual((Object) bool, (Object) false));
    }

    public final String getFirstNameText() {
        String str = this.firstName;
        return str == null ? "" : str;
    }

    public final String getLastNameText() {
        String str = this.lastName;
        return str == null ? "" : str;
    }

    public final String getCompanyNameText() {
        String str = this.companyName;
        return str == null ? "" : str;
    }

    public final String getJobNumberText() {
        String str = this.jobNumber;
        return str == null ? "" : str;
    }

    public final String getRepairOrderNumberText() {
        String str = this.repairOrderNumber;
        return str == null ? "" : str;
    }
}
