package com.cccis.cccone.domainObjects.rfcloud.diagnostics;

import com.cccis.cccone.xrfmobile.core.serialization.ISODateTimeWithOffsetSerializer;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.datetime.LocalDateTime;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.IntSerializer;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: compiled from: DiagnosticSearchResult.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b;\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 b2\u00020\u0001:\u0002abB¯\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0012\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b\u0015\u0010\u0016B§\u0001\b\u0010\u0012\u0006\u0010\u0017\u001a\u00020\u0003\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019¢\u0006\u0004\b\u0015\u0010\u001aJ\u0010\u0010D\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u001cJ\u000b\u0010E\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010F\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010G\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010H\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010I\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u0010J\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010K\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010L\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010M\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010N\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010O\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u001cJ\u000b\u0010P\u001a\u0004\u0018\u00010\u0012HÆ\u0003J\u000b\u0010Q\u001a\u0004\u0018\u00010\u0014HÆ\u0003J¶\u0001\u0010R\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÆ\u0001¢\u0006\u0002\u0010SJ\u0014\u0010T\u001a\u00020U2\b\u0010V\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010W\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010X\u001a\u00020\u0005HÖ\u0081\u0004J%\u0010Y\u001a\u00020Z2\u0006\u0010[\u001a\u00020\u00002\u0006\u0010\\\u001a\u00020]2\u0006\u0010^\u001a\u00020_H\u0001¢\u0006\u0002\b`R\u001e\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u001f\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010!\"\u0004\b%\u0010#R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010!\"\u0004\b'\u0010#R\u001c\u0010\b\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010!\"\u0004\b)\u0010#R&\u0010\t\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b0\u0010!\"\u0004\b1\u0010#R\u001c\u0010\f\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b2\u0010!\"\u0004\b3\u0010#R\u001c\u0010\r\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b4\u0010!\"\u0004\b5\u0010#R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b6\u0010!\"\u0004\b7\u0010#R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b8\u0010!\"\u0004\b9\u0010#R\u001e\u0010\u0010\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u001f\u001a\u0004\b:\u0010\u001c\"\u0004\b;\u0010\u001eR\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b@\u0010A\"\u0004\bB\u0010C¨\u0006c"}, d2 = {"Lcom/cccis/cccone/domainObjects/rfcloud/diagnostics/DiagnosticSearchResult;", "", "id", "", "ownerLastName", "", "ownerCompanyName", "primaryPhotoGuid", "repairOrderNumber", "createdDateTime", "Lkotlinx/datetime/LocalDateTime;", "vehicleVin", "vehicleMake", "vehicleModel", "vehicleYear", "serviceWriterDisplayName", "serviceWriterWorkerId", "scanType", "Lcom/cccis/cccone/domainObjects/rfcloud/diagnostics/ScanType;", "scanPhase", "Lcom/cccis/cccone/domainObjects/rfcloud/diagnostics/ScanPhase;", "<init>", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlinx/datetime/LocalDateTime;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Lcom/cccis/cccone/domainObjects/rfcloud/diagnostics/ScanType;Lcom/cccis/cccone/domainObjects/rfcloud/diagnostics/ScanPhase;)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlinx/datetime/LocalDateTime;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Lcom/cccis/cccone/domainObjects/rfcloud/diagnostics/ScanType;Lcom/cccis/cccone/domainObjects/rfcloud/diagnostics/ScanPhase;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getId", "()Ljava/lang/Integer;", "setId", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getOwnerLastName", "()Ljava/lang/String;", "setOwnerLastName", "(Ljava/lang/String;)V", "getOwnerCompanyName", "setOwnerCompanyName", "getPrimaryPhotoGuid", "setPrimaryPhotoGuid", "getRepairOrderNumber", "setRepairOrderNumber", "getCreatedDateTime$annotations", "()V", "getCreatedDateTime", "()Lkotlinx/datetime/LocalDateTime;", "setCreatedDateTime", "(Lkotlinx/datetime/LocalDateTime;)V", "getVehicleVin", "setVehicleVin", "getVehicleMake", "setVehicleMake", "getVehicleModel", "setVehicleModel", "getVehicleYear", "setVehicleYear", "getServiceWriterDisplayName", "setServiceWriterDisplayName", "getServiceWriterWorkerId", "setServiceWriterWorkerId", "getScanType", "()Lcom/cccis/cccone/domainObjects/rfcloud/diagnostics/ScanType;", "setScanType", "(Lcom/cccis/cccone/domainObjects/rfcloud/diagnostics/ScanType;)V", "getScanPhase", "()Lcom/cccis/cccone/domainObjects/rfcloud/diagnostics/ScanPhase;", "setScanPhase", "(Lcom/cccis/cccone/domainObjects/rfcloud/diagnostics/ScanPhase;)V", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "copy", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlinx/datetime/LocalDateTime;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Lcom/cccis/cccone/domainObjects/rfcloud/diagnostics/ScanType;Lcom/cccis/cccone/domainObjects/rfcloud/diagnostics/ScanPhase;)Lcom/cccis/cccone/domainObjects/rfcloud/diagnostics/DiagnosticSearchResult;", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$domainObjects", "$serializer", "Companion", "domainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public final /* data */ class DiagnosticSearchResult {
    private LocalDateTime createdDateTime;
    private Integer id;
    private String ownerCompanyName;
    private String ownerLastName;
    private String primaryPhotoGuid;
    private String repairOrderNumber;
    private ScanPhase scanPhase;
    private ScanType scanType;
    private String serviceWriterDisplayName;
    private Integer serviceWriterWorkerId;
    private String vehicleMake;
    private String vehicleModel;
    private String vehicleVin;
    private String vehicleYear;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {null, null, null, null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.domainObjects.rfcloud.diagnostics.DiagnosticSearchResult$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return DiagnosticSearchResult._childSerializers$_anonymous_();
        }
    }), null, null, null, null, null, null, null, null};

    public DiagnosticSearchResult() {
        this((Integer) null, (String) null, (String) null, (String) null, (String) null, (LocalDateTime) null, (String) null, (String) null, (String) null, (String) null, (String) null, (Integer) null, (ScanType) null, (ScanPhase) null, 16383, (DefaultConstructorMarker) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return new ISODateTimeWithOffsetSerializer();
    }

    @Serializable(with = ISODateTimeWithOffsetSerializer.class)
    public static /* synthetic */ void getCreatedDateTime$annotations() {
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Integer getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getVehicleYear() {
        return this.vehicleYear;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getServiceWriterDisplayName() {
        return this.serviceWriterDisplayName;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final Integer getServiceWriterWorkerId() {
        return this.serviceWriterWorkerId;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final ScanType getScanType() {
        return this.scanType;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final ScanPhase getScanPhase() {
        return this.scanPhase;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getOwnerLastName() {
        return this.ownerLastName;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getOwnerCompanyName() {
        return this.ownerCompanyName;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getPrimaryPhotoGuid() {
        return this.primaryPhotoGuid;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getRepairOrderNumber() {
        return this.repairOrderNumber;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final LocalDateTime getCreatedDateTime() {
        return this.createdDateTime;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getVehicleVin() {
        return this.vehicleVin;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getVehicleMake() {
        return this.vehicleMake;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getVehicleModel() {
        return this.vehicleModel;
    }

    public final DiagnosticSearchResult copy(Integer id, String ownerLastName, String ownerCompanyName, String primaryPhotoGuid, String repairOrderNumber, LocalDateTime createdDateTime, String vehicleVin, String vehicleMake, String vehicleModel, String vehicleYear, String serviceWriterDisplayName, Integer serviceWriterWorkerId, ScanType scanType, ScanPhase scanPhase) {
        return new DiagnosticSearchResult(id, ownerLastName, ownerCompanyName, primaryPhotoGuid, repairOrderNumber, createdDateTime, vehicleVin, vehicleMake, vehicleModel, vehicleYear, serviceWriterDisplayName, serviceWriterWorkerId, scanType, scanPhase);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DiagnosticSearchResult)) {
            return false;
        }
        DiagnosticSearchResult diagnosticSearchResult = (DiagnosticSearchResult) other;
        return Intrinsics.areEqual(this.id, diagnosticSearchResult.id) && Intrinsics.areEqual(this.ownerLastName, diagnosticSearchResult.ownerLastName) && Intrinsics.areEqual(this.ownerCompanyName, diagnosticSearchResult.ownerCompanyName) && Intrinsics.areEqual(this.primaryPhotoGuid, diagnosticSearchResult.primaryPhotoGuid) && Intrinsics.areEqual(this.repairOrderNumber, diagnosticSearchResult.repairOrderNumber) && Intrinsics.areEqual(this.createdDateTime, diagnosticSearchResult.createdDateTime) && Intrinsics.areEqual(this.vehicleVin, diagnosticSearchResult.vehicleVin) && Intrinsics.areEqual(this.vehicleMake, diagnosticSearchResult.vehicleMake) && Intrinsics.areEqual(this.vehicleModel, diagnosticSearchResult.vehicleModel) && Intrinsics.areEqual(this.vehicleYear, diagnosticSearchResult.vehicleYear) && Intrinsics.areEqual(this.serviceWriterDisplayName, diagnosticSearchResult.serviceWriterDisplayName) && Intrinsics.areEqual(this.serviceWriterWorkerId, diagnosticSearchResult.serviceWriterWorkerId) && this.scanType == diagnosticSearchResult.scanType && this.scanPhase == diagnosticSearchResult.scanPhase;
    }

    public int hashCode() {
        Integer num = this.id;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.ownerLastName;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.ownerCompanyName;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.primaryPhotoGuid;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.repairOrderNumber;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        LocalDateTime localDateTime = this.createdDateTime;
        int iHashCode6 = (iHashCode5 + (localDateTime == null ? 0 : localDateTime.hashCode())) * 31;
        String str5 = this.vehicleVin;
        int iHashCode7 = (iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.vehicleMake;
        int iHashCode8 = (iHashCode7 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.vehicleModel;
        int iHashCode9 = (iHashCode8 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.vehicleYear;
        int iHashCode10 = (iHashCode9 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.serviceWriterDisplayName;
        int iHashCode11 = (iHashCode10 + (str9 == null ? 0 : str9.hashCode())) * 31;
        Integer num2 = this.serviceWriterWorkerId;
        int iHashCode12 = (iHashCode11 + (num2 == null ? 0 : num2.hashCode())) * 31;
        ScanType scanType = this.scanType;
        int iHashCode13 = (iHashCode12 + (scanType == null ? 0 : scanType.hashCode())) * 31;
        ScanPhase scanPhase = this.scanPhase;
        return iHashCode13 + (scanPhase != null ? scanPhase.hashCode() : 0);
    }

    public String toString() {
        return "DiagnosticSearchResult(id=" + this.id + ", ownerLastName=" + this.ownerLastName + ", ownerCompanyName=" + this.ownerCompanyName + ", primaryPhotoGuid=" + this.primaryPhotoGuid + ", repairOrderNumber=" + this.repairOrderNumber + ", createdDateTime=" + this.createdDateTime + ", vehicleVin=" + this.vehicleVin + ", vehicleMake=" + this.vehicleMake + ", vehicleModel=" + this.vehicleModel + ", vehicleYear=" + this.vehicleYear + ", serviceWriterDisplayName=" + this.serviceWriterDisplayName + ", serviceWriterWorkerId=" + this.serviceWriterWorkerId + ", scanType=" + this.scanType + ", scanPhase=" + this.scanPhase + ")";
    }

    /* JADX INFO: compiled from: DiagnosticSearchResult.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/cccis/cccone/domainObjects/rfcloud/diagnostics/DiagnosticSearchResult$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/cccis/cccone/domainObjects/rfcloud/diagnostics/DiagnosticSearchResult;", "domainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<DiagnosticSearchResult> serializer() {
            return DiagnosticSearchResult$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ DiagnosticSearchResult(int i, Integer num, String str, String str2, String str3, String str4, LocalDateTime localDateTime, String str5, String str6, String str7, String str8, String str9, Integer num2, ScanType scanType, ScanPhase scanPhase, SerializationConstructorMarker serializationConstructorMarker) {
        if ((i & 1) == 0) {
            this.id = null;
        } else {
            this.id = num;
        }
        if ((i & 2) == 0) {
            this.ownerLastName = null;
        } else {
            this.ownerLastName = str;
        }
        if ((i & 4) == 0) {
            this.ownerCompanyName = null;
        } else {
            this.ownerCompanyName = str2;
        }
        if ((i & 8) == 0) {
            this.primaryPhotoGuid = null;
        } else {
            this.primaryPhotoGuid = str3;
        }
        if ((i & 16) == 0) {
            this.repairOrderNumber = null;
        } else {
            this.repairOrderNumber = str4;
        }
        if ((i & 32) == 0) {
            this.createdDateTime = null;
        } else {
            this.createdDateTime = localDateTime;
        }
        if ((i & 64) == 0) {
            this.vehicleVin = null;
        } else {
            this.vehicleVin = str5;
        }
        if ((i & 128) == 0) {
            this.vehicleMake = null;
        } else {
            this.vehicleMake = str6;
        }
        if ((i & 256) == 0) {
            this.vehicleModel = null;
        } else {
            this.vehicleModel = str7;
        }
        if ((i & 512) == 0) {
            this.vehicleYear = null;
        } else {
            this.vehicleYear = str8;
        }
        if ((i & 1024) == 0) {
            this.serviceWriterDisplayName = null;
        } else {
            this.serviceWriterDisplayName = str9;
        }
        if ((i & 2048) == 0) {
            this.serviceWriterWorkerId = null;
        } else {
            this.serviceWriterWorkerId = num2;
        }
        if ((i & 4096) == 0) {
            this.scanType = null;
        } else {
            this.scanType = scanType;
        }
        if ((i & 8192) == 0) {
            this.scanPhase = null;
        } else {
            this.scanPhase = scanPhase;
        }
    }

    public DiagnosticSearchResult(Integer num, String str, String str2, String str3, String str4, LocalDateTime localDateTime, String str5, String str6, String str7, String str8, String str9, Integer num2, ScanType scanType, ScanPhase scanPhase) {
        this.id = num;
        this.ownerLastName = str;
        this.ownerCompanyName = str2;
        this.primaryPhotoGuid = str3;
        this.repairOrderNumber = str4;
        this.createdDateTime = localDateTime;
        this.vehicleVin = str5;
        this.vehicleMake = str6;
        this.vehicleModel = str7;
        this.vehicleYear = str8;
        this.serviceWriterDisplayName = str9;
        this.serviceWriterWorkerId = num2;
        this.scanType = scanType;
        this.scanPhase = scanPhase;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$domainObjects(DiagnosticSearchResult self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
        if (output.shouldEncodeElementDefault(serialDesc, 0) || self.id != null) {
            output.encodeNullableSerializableElement(serialDesc, 0, IntSerializer.INSTANCE, self.id);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 1) || self.ownerLastName != null) {
            output.encodeNullableSerializableElement(serialDesc, 1, StringSerializer.INSTANCE, self.ownerLastName);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 2) || self.ownerCompanyName != null) {
            output.encodeNullableSerializableElement(serialDesc, 2, StringSerializer.INSTANCE, self.ownerCompanyName);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 3) || self.primaryPhotoGuid != null) {
            output.encodeNullableSerializableElement(serialDesc, 3, StringSerializer.INSTANCE, self.primaryPhotoGuid);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 4) || self.repairOrderNumber != null) {
            output.encodeNullableSerializableElement(serialDesc, 4, StringSerializer.INSTANCE, self.repairOrderNumber);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 5) || self.createdDateTime != null) {
            output.encodeNullableSerializableElement(serialDesc, 5, lazyArr[5].getValue(), self.createdDateTime);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 6) || self.vehicleVin != null) {
            output.encodeNullableSerializableElement(serialDesc, 6, StringSerializer.INSTANCE, self.vehicleVin);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 7) || self.vehicleMake != null) {
            output.encodeNullableSerializableElement(serialDesc, 7, StringSerializer.INSTANCE, self.vehicleMake);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 8) || self.vehicleModel != null) {
            output.encodeNullableSerializableElement(serialDesc, 8, StringSerializer.INSTANCE, self.vehicleModel);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 9) || self.vehicleYear != null) {
            output.encodeNullableSerializableElement(serialDesc, 9, StringSerializer.INSTANCE, self.vehicleYear);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 10) || self.serviceWriterDisplayName != null) {
            output.encodeNullableSerializableElement(serialDesc, 10, StringSerializer.INSTANCE, self.serviceWriterDisplayName);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 11) || self.serviceWriterWorkerId != null) {
            output.encodeNullableSerializableElement(serialDesc, 11, IntSerializer.INSTANCE, self.serviceWriterWorkerId);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 12) || self.scanType != null) {
            output.encodeNullableSerializableElement(serialDesc, 12, ScanTypeSerializer.INSTANCE, self.scanType);
        }
        if (!output.shouldEncodeElementDefault(serialDesc, 13) && self.scanPhase == null) {
            return;
        }
        output.encodeNullableSerializableElement(serialDesc, 13, ScanPhaseSerializer.INSTANCE, self.scanPhase);
    }

    public /* synthetic */ DiagnosticSearchResult(Integer num, String str, String str2, String str3, String str4, LocalDateTime localDateTime, String str5, String str6, String str7, String str8, String str9, Integer num2, ScanType scanType, ScanPhase scanPhase, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : num, (i & 2) != 0 ? null : str, (i & 4) != 0 ? null : str2, (i & 8) != 0 ? null : str3, (i & 16) != 0 ? null : str4, (i & 32) != 0 ? null : localDateTime, (i & 64) != 0 ? null : str5, (i & 128) != 0 ? null : str6, (i & 256) != 0 ? null : str7, (i & 512) != 0 ? null : str8, (i & 1024) != 0 ? null : str9, (i & 2048) != 0 ? null : num2, (i & 4096) != 0 ? null : scanType, (i & 8192) != 0 ? null : scanPhase);
    }

    public final Integer getId() {
        return this.id;
    }

    public final void setId(Integer num) {
        this.id = num;
    }

    public final String getOwnerLastName() {
        return this.ownerLastName;
    }

    public final void setOwnerLastName(String str) {
        this.ownerLastName = str;
    }

    public final String getOwnerCompanyName() {
        return this.ownerCompanyName;
    }

    public final void setOwnerCompanyName(String str) {
        this.ownerCompanyName = str;
    }

    public final String getPrimaryPhotoGuid() {
        return this.primaryPhotoGuid;
    }

    public final void setPrimaryPhotoGuid(String str) {
        this.primaryPhotoGuid = str;
    }

    public final String getRepairOrderNumber() {
        return this.repairOrderNumber;
    }

    public final void setRepairOrderNumber(String str) {
        this.repairOrderNumber = str;
    }

    public final LocalDateTime getCreatedDateTime() {
        return this.createdDateTime;
    }

    public final void setCreatedDateTime(LocalDateTime localDateTime) {
        this.createdDateTime = localDateTime;
    }

    public final String getVehicleVin() {
        return this.vehicleVin;
    }

    public final void setVehicleVin(String str) {
        this.vehicleVin = str;
    }

    public final String getVehicleMake() {
        return this.vehicleMake;
    }

    public final void setVehicleMake(String str) {
        this.vehicleMake = str;
    }

    public final String getVehicleModel() {
        return this.vehicleModel;
    }

    public final void setVehicleModel(String str) {
        this.vehicleModel = str;
    }

    public final String getVehicleYear() {
        return this.vehicleYear;
    }

    public final void setVehicleYear(String str) {
        this.vehicleYear = str;
    }

    public final String getServiceWriterDisplayName() {
        return this.serviceWriterDisplayName;
    }

    public final void setServiceWriterDisplayName(String str) {
        this.serviceWriterDisplayName = str;
    }

    public final Integer getServiceWriterWorkerId() {
        return this.serviceWriterWorkerId;
    }

    public final void setServiceWriterWorkerId(Integer num) {
        this.serviceWriterWorkerId = num;
    }

    public final ScanType getScanType() {
        return this.scanType;
    }

    public final void setScanType(ScanType scanType) {
        this.scanType = scanType;
    }

    public final ScanPhase getScanPhase() {
        return this.scanPhase;
    }

    public final void setScanPhase(ScanPhase scanPhase) {
        this.scanPhase = scanPhase;
    }
}
