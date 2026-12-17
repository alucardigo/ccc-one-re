package com.cccis.cccone.p002domainobjects;

import androidx.autofill.HintConstants;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WorkfileSearchResults.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\bI\b\u0016\u0018\u00002\u00020\u0001BÛ\u0001\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0013\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0015\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u001a\u0010\u001bB\u0011\b\u0016\u0012\u0006\u0010\u001c\u001a\u00020\u0000¢\u0006\u0004\b\u001a\u0010\u001dJ\u0014\u0010Z\u001a\u00020\u000b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001H\u0096\u0082\u0004J\n\u0010[\u001a\u00020\u0013H\u0096\u0080\u0004J\u000e\u0010\\\u001a\u00020\u0013*\u0004\u0018\u00010\u000eH\u0002J\u0018\u0010]\u001a\u00020\u000b*\u0004\u0018\u00010\u000e2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001H\u0002R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010#\"\u0004\b'\u0010%R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u0005X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010#\"\u0004\b)\u0010%R\u001c\u0010\b\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010#\"\u0004\b+\u0010%R\u001c\u0010\t\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010#\"\u0004\b-\u0010%R\u001a\u0010\n\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010.\"\u0004\b/\u00100R\u001c\u0010\f\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b1\u0010#\"\u0004\b2\u0010%R\u001c\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b3\u00104\"\u0004\b5\u00106R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b7\u0010#\"\u0004\b8\u0010%R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b9\u0010#\"\u0004\b:\u0010%R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b;\u0010#\"\u0004\b<\u0010%R\u001e\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0086\u000e¢\u0006\u0010\n\u0002\u0010A\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bB\u0010C\"\u0004\bD\u0010ER\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u0015X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bF\u0010C\"\u0004\bG\u0010ER\u001e\u0010\u0017\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u0010\n\u0002\u0010K\u001a\u0004\b\u0017\u0010H\"\u0004\bI\u0010JR\u001e\u0010\u0018\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u0010\n\u0002\u0010K\u001a\u0004\b\u0018\u0010H\"\u0004\bL\u0010JR\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u0005X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bM\u0010#\"\u0004\bN\u0010%R\u0011\u0010O\u001a\u00020\u000b8F¢\u0006\u0006\u001a\u0004\bO\u0010.R\u0011\u0010P\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\bQ\u0010#R\u0011\u0010R\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\bS\u0010#R\u0011\u0010T\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\bU\u0010#R\u0011\u0010V\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\bW\u0010#R\u0011\u0010X\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\bY\u0010#¨\u0006^"}, d2 = {"Lcom/cccis/cccone/domainobjects/WorkfileSearchResult;", "", "id", "", "repairOrderNumber", "", "jobNumber", "firstName", "lastName", "companyName", "isIndividual", "", "primaryPhotoGuid", "vehicleInfo", "Lcom/cccis/cccone/domainobjects/Vehicle;", "insuranceCompanyName", "insuranceClaimNumber", "serviceWriterDisplayName", "serviceWriterWorkerID", "", "vehicleOutDateTime", "Ljava/util/Date;", "vehicleInDateTime", "isVehicleIn", "isVehicleOut", HintConstants.AUTOFILL_HINT_PHONE_NUMBER, "<init>", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Lcom/cccis/cccone/domainobjects/Vehicle;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/util/Date;Ljava/util/Date;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;)V", "other", "(Lcom/cccis/cccone/domainobjects/WorkfileSearchResult;)V", "getId", "()J", "setId", "(J)V", "getRepairOrderNumber", "()Ljava/lang/String;", "setRepairOrderNumber", "(Ljava/lang/String;)V", "getJobNumber", "setJobNumber", "getFirstName", "setFirstName", "getLastName", "setLastName", "getCompanyName", "setCompanyName", "()Z", "setIndividual", "(Z)V", "getPrimaryPhotoGuid", "setPrimaryPhotoGuid", "getVehicleInfo", "()Lcom/cccis/cccone/domainobjects/Vehicle;", "setVehicleInfo", "(Lcom/cccis/cccone/domainobjects/Vehicle;)V", "getInsuranceCompanyName", "setInsuranceCompanyName", "getInsuranceClaimNumber", "setInsuranceClaimNumber", "getServiceWriterDisplayName", "setServiceWriterDisplayName", "getServiceWriterWorkerID", "()Ljava/lang/Integer;", "setServiceWriterWorkerID", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getVehicleOutDateTime", "()Ljava/util/Date;", "setVehicleOutDateTime", "(Ljava/util/Date;)V", "getVehicleInDateTime", "setVehicleInDateTime", "()Ljava/lang/Boolean;", "setVehicleIn", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "setVehicleOut", "getPhoneNumber", "setPhoneNumber", "isOnSite", "firstNameText", "getFirstNameText", "lastNameText", "getLastNameText", "companyNameText", "getCompanyNameText", "jobNumberText", "getJobNumberText", "repairOrderNumberText", "getRepairOrderNumberText", "equals", "hashCode", "localHashCode", "localEquals", "libCCCDomainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class WorkfileSearchResult {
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
    private Date vehicleInDateTime;
    private Vehicle vehicleInfo;
    private Date vehicleOutDateTime;

    public WorkfileSearchResult() {
        this(0L, null, null, null, null, null, false, null, null, null, null, null, null, null, null, null, null, null, 262143, null);
    }

    public WorkfileSearchResult(long j, String str, String str2, String str3, String str4, String str5, boolean z, String str6, Vehicle vehicle, String str7, String str8, String str9, Integer num, Date date, Date date2, Boolean bool, Boolean bool2, String str10) {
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
        this.vehicleOutDateTime = date;
        this.vehicleInDateTime = date2;
        this.isVehicleIn = bool;
        this.isVehicleOut = bool2;
        this.phoneNumber = str10;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ WorkfileSearchResult(long j, String str, String str2, String str3, String str4, String str5, boolean z, String str6, Vehicle vehicle, String str7, String str8, String str9, Integer num, Date date, Date date2, Boolean bool, Boolean bool2, String str10, int i, DefaultConstructorMarker defaultConstructorMarker) {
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
        Date date3 = (i & 8192) != 0 ? null : date;
        this(j2, str11, str12, str13, str14, str15, z2, str16, vehicle2, str17, str18, str19, num2, date3, (i & 16384) != 0 ? null : date2, (32768 & i) != 0 ? null : bool, (i & 65536) != 0 ? null : bool2, (i & 131072) != 0 ? null : str10);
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

    public String getFirstName() {
        return this.firstName;
    }

    public void setFirstName(String str) {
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

    public final Date getVehicleOutDateTime() {
        return this.vehicleOutDateTime;
    }

    public final void setVehicleOutDateTime(Date date) {
        this.vehicleOutDateTime = date;
    }

    public final Date getVehicleInDateTime() {
        return this.vehicleInDateTime;
    }

    public final void setVehicleInDateTime(Date date) {
        this.vehicleInDateTime = date;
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

    public String getPhoneNumber() {
        return this.phoneNumber;
    }

    public void setPhoneNumber(String str) {
        this.phoneNumber = str;
    }

    public final boolean isOnSite() {
        Boolean bool;
        return Intrinsics.areEqual((Object) this.isVehicleIn, (Object) true) && ((bool = this.isVehicleOut) == null || Intrinsics.areEqual((Object) bool, (Object) false));
    }

    public final String getFirstNameText() {
        String firstName = getFirstName();
        return firstName == null ? "" : firstName;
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

    /* JADX WARN: Illegal instructions before constructor call */
    public WorkfileSearchResult(WorkfileSearchResult other) {
        Intrinsics.checkNotNullParameter(other, "other");
        long j = other.id;
        String str = other.repairOrderNumber;
        String str2 = other.jobNumber;
        String firstName = other.getFirstName();
        String str3 = other.lastName;
        String str4 = other.companyName;
        boolean z = other.isIndividual;
        String str5 = other.primaryPhotoGuid;
        Vehicle vehicle = other.vehicleInfo;
        this(j, str, str2, firstName, str3, str4, z, str5, vehicle != null ? new Vehicle(vehicle) : null, other.insuranceCompanyName, other.insuranceClaimNumber, other.serviceWriterDisplayName, other.serviceWriterWorkerID, other.vehicleOutDateTime, other.vehicleInDateTime, other.isVehicleIn, other.isVehicleOut, other.getPhoneNumber());
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WorkfileSearchResult)) {
            return false;
        }
        WorkfileSearchResult workfileSearchResult = (WorkfileSearchResult) other;
        return this.id == workfileSearchResult.id && Intrinsics.areEqual(this.repairOrderNumber, workfileSearchResult.repairOrderNumber) && Intrinsics.areEqual(this.jobNumber, workfileSearchResult.jobNumber) && Intrinsics.areEqual(getFirstName(), workfileSearchResult.getFirstName()) && Intrinsics.areEqual(this.lastName, workfileSearchResult.lastName) && Intrinsics.areEqual(this.companyName, workfileSearchResult.companyName) && this.isIndividual == workfileSearchResult.isIndividual && Intrinsics.areEqual(this.primaryPhotoGuid, workfileSearchResult.primaryPhotoGuid) && localEquals(this.vehicleInfo, workfileSearchResult.vehicleInfo) && Intrinsics.areEqual(this.insuranceCompanyName, workfileSearchResult.insuranceCompanyName) && Intrinsics.areEqual(this.insuranceClaimNumber, workfileSearchResult.insuranceClaimNumber) && Intrinsics.areEqual(this.serviceWriterDisplayName, workfileSearchResult.serviceWriterDisplayName) && Intrinsics.areEqual(this.serviceWriterWorkerID, workfileSearchResult.serviceWriterWorkerID) && Intrinsics.areEqual(this.vehicleOutDateTime, workfileSearchResult.vehicleOutDateTime) && Intrinsics.areEqual(this.vehicleInDateTime, workfileSearchResult.vehicleInDateTime) && Intrinsics.areEqual(this.isVehicleIn, workfileSearchResult.isVehicleIn) && Intrinsics.areEqual(this.isVehicleOut, workfileSearchResult.isVehicleOut) && Intrinsics.areEqual(getPhoneNumber(), workfileSearchResult.getPhoneNumber());
    }

    public int hashCode() {
        long jHashCode = ((long) Long.hashCode(this.id)) * 31;
        String str = this.repairOrderNumber;
        long jHashCode2 = (jHashCode + ((long) (str != null ? str.hashCode() : 0))) * 31;
        String str2 = this.jobNumber;
        long jHashCode3 = (jHashCode2 + ((long) (str2 != null ? str2.hashCode() : 0))) * 31;
        String firstName = getFirstName();
        long jHashCode4 = (jHashCode3 + ((long) (firstName != null ? firstName.hashCode() : 0))) * 31;
        String str3 = this.lastName;
        long jHashCode5 = (jHashCode4 + ((long) (str3 != null ? str3.hashCode() : 0))) * 31;
        String str4 = this.companyName;
        long jHashCode6 = (((jHashCode5 + ((long) (str4 != null ? str4.hashCode() : 0))) * 31) + ((long) Boolean.hashCode(this.isIndividual))) * 31;
        String str5 = this.primaryPhotoGuid;
        long jHashCode7 = (((jHashCode6 + ((long) (str5 != null ? str5.hashCode() : 0))) * 31) + ((long) localHashCode(this.vehicleInfo))) * 31;
        String str6 = this.insuranceCompanyName;
        long jHashCode8 = (jHashCode7 + ((long) (str6 != null ? str6.hashCode() : 0))) * 31;
        String str7 = this.insuranceClaimNumber;
        long jHashCode9 = (jHashCode8 + ((long) (str7 != null ? str7.hashCode() : 0))) * 31;
        String str8 = this.serviceWriterDisplayName;
        long jHashCode10 = (jHashCode9 + ((long) (str8 != null ? str8.hashCode() : 0))) * 31;
        Integer num = this.serviceWriterWorkerID;
        long jIntValue = (jHashCode10 + ((long) (num != null ? num.intValue() : 0))) * 31;
        Date date = this.vehicleOutDateTime;
        long jHashCode11 = (jIntValue + ((long) (date != null ? date.hashCode() : 0))) * 31;
        Date date2 = this.vehicleInDateTime;
        long jHashCode12 = (jHashCode11 + ((long) (date2 != null ? date2.hashCode() : 0))) * 31;
        Boolean bool = this.isVehicleIn;
        long jHashCode13 = (jHashCode12 + ((long) (bool != null ? Boolean.hashCode(bool.booleanValue()) : 0))) * 31;
        Boolean bool2 = this.isVehicleOut;
        long jHashCode14 = 31 * (jHashCode13 + ((long) (bool2 != null ? Boolean.hashCode(bool2.booleanValue()) : 0)));
        String phoneNumber = getPhoneNumber();
        return (int) (jHashCode14 + ((long) (phoneNumber != null ? phoneNumber.hashCode() : 0)));
    }

    private final int localHashCode(Vehicle vehicle) {
        if (vehicle == null) {
            return 0;
        }
        Integer num = vehicle.year;
        int iHashCode = (num != null ? num.hashCode() : 0) * 31;
        String str = vehicle.modelName;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = vehicle.makeName;
        int iHashCode3 = (iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = vehicle.bodyStyleName;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    private final boolean localEquals(Vehicle vehicle, Object obj) {
        if (vehicle == null && obj == null) {
            return true;
        }
        if (vehicle == null || obj == null || !(obj instanceof Vehicle)) {
            return false;
        }
        Vehicle vehicle2 = (Vehicle) obj;
        return Intrinsics.areEqual(vehicle.year, vehicle2.year) && Intrinsics.areEqual(vehicle.modelName, vehicle2.modelName) && Intrinsics.areEqual(vehicle.makeName, vehicle2.makeName) && Intrinsics.areEqual(vehicle.bodyStyleName, vehicle2.bodyStyleName);
    }
}
