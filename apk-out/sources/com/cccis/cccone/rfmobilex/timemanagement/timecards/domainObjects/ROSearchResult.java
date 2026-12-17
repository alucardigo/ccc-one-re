package com.cccis.cccone.rfmobilex.timemanagement.timecards.domainObjects;

import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.DoubleSerializer;
import kotlinx.serialization.internal.IntSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: compiled from: ROSearchResponse.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b2\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 Y2\u00020\u0001:\u0002XYBÓ\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0013\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0005\u0012\u0010\b\u0002\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u0016\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0019¢\u0006\u0004\b\u001a\u0010\u001bBÇ\u0001\b\u0010\u0012\u0006\u0010\u001c\u001a\u00020\f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0005\u0012\u000e\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u0016\u0012\u0006\u0010\u0018\u001a\u00020\u0019\u0012\b\u0010\u001d\u001a\u0004\u0018\u00010\u001e¢\u0006\u0004\b\u001a\u0010\u001fJ\t\u00109\u001a\u00020\u0003HÆ\u0003J\u000b\u0010:\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010;\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010<\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010=\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010>\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010?\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010@\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0002\u0010*J\u000b\u0010A\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010B\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010C\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010D\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010E\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010F\u001a\u0004\u0018\u00010\u0013HÆ\u0003¢\u0006\u0002\u00102J\u000b\u0010G\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0011\u0010H\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u0016HÆ\u0003J\t\u0010I\u001a\u00020\u0019HÆ\u0003JÜ\u0001\u0010J\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00052\u0010\b\u0002\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u00162\b\b\u0002\u0010\u0018\u001a\u00020\u0019HÆ\u0001¢\u0006\u0002\u0010KJ\u0014\u0010L\u001a\u00020\u00192\b\u0010M\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010N\u001a\u00020\fHÖ\u0081\u0004J\n\u0010O\u001a\u00020\u0005HÖ\u0081\u0004J%\u0010P\u001a\u00020Q2\u0006\u0010R\u001a\u00020\u00002\u0006\u0010S\u001a\u00020T2\u0006\u0010U\u001a\u00020VH\u0001¢\u0006\u0002\bWR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b$\u0010#R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b%\u0010#R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b&\u0010#R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b'\u0010#R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b(\u0010#R\u0015\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\n\n\u0002\u0010+\u001a\u0004\b)\u0010*R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b,\u0010#R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b-\u0010#R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b.\u0010#R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b/\u0010#R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b0\u0010#R\u0015\u0010\u0012\u001a\u0004\u0018\u00010\u0013¢\u0006\n\n\u0002\u00103\u001a\u0004\b1\u00102R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b4\u0010#R\u0019\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u0016¢\u0006\b\n\u0000\u001a\u0004\b5\u00106R\u0011\u0010\u0018\u001a\u00020\u0019¢\u0006\b\n\u0000\u001a\u0004\b7\u00108¨\u0006Z"}, d2 = {"Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/ROSearchResult;", "", "repairOrderId", "", "repairOrderNumber", "", "primaryPhotoGuid", "hatNumber", "vehicleOwnerCompanyName", "vehicleOwnerFullName", "vehicleVin", "vehicleYear", "", "vehicleMake", "vehicleModel", "vehicleLicenseNumber", "insuranceCompanyName", "claimNumber", "estimateGrossTotalAmount", "", "serviceWriterDisplayName", "laborAccounts", "", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/ROSearchLaborAccount;", "assignedToMe", "", "<init>", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/String;Ljava/util/List;Z)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(IJLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/String;Ljava/util/List;ZLkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getRepairOrderId", "()J", "getRepairOrderNumber", "()Ljava/lang/String;", "getPrimaryPhotoGuid", "getHatNumber", "getVehicleOwnerCompanyName", "getVehicleOwnerFullName", "getVehicleVin", "getVehicleYear", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getVehicleMake", "getVehicleModel", "getVehicleLicenseNumber", "getInsuranceCompanyName", "getClaimNumber", "getEstimateGrossTotalAmount", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getServiceWriterDisplayName", "getLaborAccounts", "()Ljava/util/List;", "getAssignedToMe", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "copy", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/String;Ljava/util/List;Z)Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/ROSearchResult;", "equals", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$timemanagement", "$serializer", "Companion", "timemanagement"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public final /* data */ class ROSearchResult {
    private final boolean assignedToMe;
    private final String claimNumber;
    private final Double estimateGrossTotalAmount;
    private final String hatNumber;
    private final String insuranceCompanyName;
    private final List<ROSearchLaborAccount> laborAccounts;
    private final String primaryPhotoGuid;
    private final long repairOrderId;
    private final String repairOrderNumber;
    private final String serviceWriterDisplayName;
    private final String vehicleLicenseNumber;
    private final String vehicleMake;
    private final String vehicleModel;
    private final String vehicleOwnerCompanyName;
    private final String vehicleOwnerFullName;
    private final String vehicleVin;
    private final Integer vehicleYear;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.timemanagement.timecards.domainObjects.ROSearchResult$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return ROSearchResult._childSerializers$_anonymous_();
        }
    }), null};

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return new ArrayListSerializer(ROSearchLaborAccount$$serializer.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ROSearchResult copy$default(ROSearchResult rOSearchResult, long j, String str, String str2, String str3, String str4, String str5, String str6, Integer num, String str7, String str8, String str9, String str10, String str11, Double d, String str12, List list, boolean z, int i, Object obj) {
        boolean z2;
        List list2;
        long j2 = (i & 1) != 0 ? rOSearchResult.repairOrderId : j;
        String str13 = (i & 2) != 0 ? rOSearchResult.repairOrderNumber : str;
        String str14 = (i & 4) != 0 ? rOSearchResult.primaryPhotoGuid : str2;
        String str15 = (i & 8) != 0 ? rOSearchResult.hatNumber : str3;
        String str16 = (i & 16) != 0 ? rOSearchResult.vehicleOwnerCompanyName : str4;
        String str17 = (i & 32) != 0 ? rOSearchResult.vehicleOwnerFullName : str5;
        String str18 = (i & 64) != 0 ? rOSearchResult.vehicleVin : str6;
        Integer num2 = (i & 128) != 0 ? rOSearchResult.vehicleYear : num;
        String str19 = (i & 256) != 0 ? rOSearchResult.vehicleMake : str7;
        String str20 = (i & 512) != 0 ? rOSearchResult.vehicleModel : str8;
        String str21 = (i & 1024) != 0 ? rOSearchResult.vehicleLicenseNumber : str9;
        String str22 = (i & 2048) != 0 ? rOSearchResult.insuranceCompanyName : str10;
        String str23 = (i & 4096) != 0 ? rOSearchResult.claimNumber : str11;
        long j3 = j2;
        Double d2 = (i & 8192) != 0 ? rOSearchResult.estimateGrossTotalAmount : d;
        String str24 = (i & 16384) != 0 ? rOSearchResult.serviceWriterDisplayName : str12;
        List list3 = (i & 32768) != 0 ? rOSearchResult.laborAccounts : list;
        if ((i & 65536) != 0) {
            list2 = list3;
            z2 = rOSearchResult.assignedToMe;
        } else {
            z2 = z;
            list2 = list3;
        }
        return rOSearchResult.copy(j3, str13, str14, str15, str16, str17, str18, num2, str19, str20, str21, str22, str23, d2, str24, list2, z2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getRepairOrderId() {
        return this.repairOrderId;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getVehicleModel() {
        return this.vehicleModel;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getVehicleLicenseNumber() {
        return this.vehicleLicenseNumber;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getInsuranceCompanyName() {
        return this.insuranceCompanyName;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getClaimNumber() {
        return this.claimNumber;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final Double getEstimateGrossTotalAmount() {
        return this.estimateGrossTotalAmount;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String getServiceWriterDisplayName() {
        return this.serviceWriterDisplayName;
    }

    public final List<ROSearchLaborAccount> component16() {
        return this.laborAccounts;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final boolean getAssignedToMe() {
        return this.assignedToMe;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getRepairOrderNumber() {
        return this.repairOrderNumber;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getPrimaryPhotoGuid() {
        return this.primaryPhotoGuid;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getHatNumber() {
        return this.hatNumber;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getVehicleOwnerCompanyName() {
        return this.vehicleOwnerCompanyName;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getVehicleOwnerFullName() {
        return this.vehicleOwnerFullName;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getVehicleVin() {
        return this.vehicleVin;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Integer getVehicleYear() {
        return this.vehicleYear;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getVehicleMake() {
        return this.vehicleMake;
    }

    public final ROSearchResult copy(long repairOrderId, String repairOrderNumber, String primaryPhotoGuid, String hatNumber, String vehicleOwnerCompanyName, String vehicleOwnerFullName, String vehicleVin, Integer vehicleYear, String vehicleMake, String vehicleModel, String vehicleLicenseNumber, String insuranceCompanyName, String claimNumber, Double estimateGrossTotalAmount, String serviceWriterDisplayName, List<ROSearchLaborAccount> laborAccounts, boolean assignedToMe) {
        return new ROSearchResult(repairOrderId, repairOrderNumber, primaryPhotoGuid, hatNumber, vehicleOwnerCompanyName, vehicleOwnerFullName, vehicleVin, vehicleYear, vehicleMake, vehicleModel, vehicleLicenseNumber, insuranceCompanyName, claimNumber, estimateGrossTotalAmount, serviceWriterDisplayName, laborAccounts, assignedToMe);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ROSearchResult)) {
            return false;
        }
        ROSearchResult rOSearchResult = (ROSearchResult) other;
        return this.repairOrderId == rOSearchResult.repairOrderId && Intrinsics.areEqual(this.repairOrderNumber, rOSearchResult.repairOrderNumber) && Intrinsics.areEqual(this.primaryPhotoGuid, rOSearchResult.primaryPhotoGuid) && Intrinsics.areEqual(this.hatNumber, rOSearchResult.hatNumber) && Intrinsics.areEqual(this.vehicleOwnerCompanyName, rOSearchResult.vehicleOwnerCompanyName) && Intrinsics.areEqual(this.vehicleOwnerFullName, rOSearchResult.vehicleOwnerFullName) && Intrinsics.areEqual(this.vehicleVin, rOSearchResult.vehicleVin) && Intrinsics.areEqual(this.vehicleYear, rOSearchResult.vehicleYear) && Intrinsics.areEqual(this.vehicleMake, rOSearchResult.vehicleMake) && Intrinsics.areEqual(this.vehicleModel, rOSearchResult.vehicleModel) && Intrinsics.areEqual(this.vehicleLicenseNumber, rOSearchResult.vehicleLicenseNumber) && Intrinsics.areEqual(this.insuranceCompanyName, rOSearchResult.insuranceCompanyName) && Intrinsics.areEqual(this.claimNumber, rOSearchResult.claimNumber) && Intrinsics.areEqual((Object) this.estimateGrossTotalAmount, (Object) rOSearchResult.estimateGrossTotalAmount) && Intrinsics.areEqual(this.serviceWriterDisplayName, rOSearchResult.serviceWriterDisplayName) && Intrinsics.areEqual(this.laborAccounts, rOSearchResult.laborAccounts) && this.assignedToMe == rOSearchResult.assignedToMe;
    }

    public int hashCode() {
        int iHashCode = Long.hashCode(this.repairOrderId) * 31;
        String str = this.repairOrderNumber;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.primaryPhotoGuid;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.hatNumber;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.vehicleOwnerCompanyName;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.vehicleOwnerFullName;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.vehicleVin;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        Integer num = this.vehicleYear;
        int iHashCode8 = (iHashCode7 + (num == null ? 0 : num.hashCode())) * 31;
        String str7 = this.vehicleMake;
        int iHashCode9 = (iHashCode8 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.vehicleModel;
        int iHashCode10 = (iHashCode9 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.vehicleLicenseNumber;
        int iHashCode11 = (iHashCode10 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.insuranceCompanyName;
        int iHashCode12 = (iHashCode11 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.claimNumber;
        int iHashCode13 = (iHashCode12 + (str11 == null ? 0 : str11.hashCode())) * 31;
        Double d = this.estimateGrossTotalAmount;
        int iHashCode14 = (iHashCode13 + (d == null ? 0 : d.hashCode())) * 31;
        String str12 = this.serviceWriterDisplayName;
        int iHashCode15 = (iHashCode14 + (str12 == null ? 0 : str12.hashCode())) * 31;
        List<ROSearchLaborAccount> list = this.laborAccounts;
        return ((iHashCode15 + (list != null ? list.hashCode() : 0)) * 31) + Boolean.hashCode(this.assignedToMe);
    }

    public String toString() {
        return "ROSearchResult(repairOrderId=" + this.repairOrderId + ", repairOrderNumber=" + this.repairOrderNumber + ", primaryPhotoGuid=" + this.primaryPhotoGuid + ", hatNumber=" + this.hatNumber + ", vehicleOwnerCompanyName=" + this.vehicleOwnerCompanyName + ", vehicleOwnerFullName=" + this.vehicleOwnerFullName + ", vehicleVin=" + this.vehicleVin + ", vehicleYear=" + this.vehicleYear + ", vehicleMake=" + this.vehicleMake + ", vehicleModel=" + this.vehicleModel + ", vehicleLicenseNumber=" + this.vehicleLicenseNumber + ", insuranceCompanyName=" + this.insuranceCompanyName + ", claimNumber=" + this.claimNumber + ", estimateGrossTotalAmount=" + this.estimateGrossTotalAmount + ", serviceWriterDisplayName=" + this.serviceWriterDisplayName + ", laborAccounts=" + this.laborAccounts + ", assignedToMe=" + this.assignedToMe + ")";
    }

    /* JADX INFO: compiled from: ROSearchResponse.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/ROSearchResult$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/ROSearchResult;", "timemanagement"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<ROSearchResult> serializer() {
            return ROSearchResult$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ ROSearchResult(int i, long j, String str, String str2, String str3, String str4, String str5, String str6, Integer num, String str7, String str8, String str9, String str10, String str11, Double d, String str12, List list, boolean z, SerializationConstructorMarker serializationConstructorMarker) {
        if (1 != (i & 1)) {
            PluginExceptionsKt.throwMissingFieldException(i, 1, ROSearchResult$$serializer.INSTANCE.getDescriptor());
        }
        this.repairOrderId = j;
        if ((i & 2) == 0) {
            this.repairOrderNumber = null;
        } else {
            this.repairOrderNumber = str;
        }
        if ((i & 4) == 0) {
            this.primaryPhotoGuid = null;
        } else {
            this.primaryPhotoGuid = str2;
        }
        if ((i & 8) == 0) {
            this.hatNumber = null;
        } else {
            this.hatNumber = str3;
        }
        if ((i & 16) == 0) {
            this.vehicleOwnerCompanyName = null;
        } else {
            this.vehicleOwnerCompanyName = str4;
        }
        if ((i & 32) == 0) {
            this.vehicleOwnerFullName = null;
        } else {
            this.vehicleOwnerFullName = str5;
        }
        if ((i & 64) == 0) {
            this.vehicleVin = null;
        } else {
            this.vehicleVin = str6;
        }
        if ((i & 128) == 0) {
            this.vehicleYear = null;
        } else {
            this.vehicleYear = num;
        }
        if ((i & 256) == 0) {
            this.vehicleMake = null;
        } else {
            this.vehicleMake = str7;
        }
        if ((i & 512) == 0) {
            this.vehicleModel = null;
        } else {
            this.vehicleModel = str8;
        }
        if ((i & 1024) == 0) {
            this.vehicleLicenseNumber = null;
        } else {
            this.vehicleLicenseNumber = str9;
        }
        if ((i & 2048) == 0) {
            this.insuranceCompanyName = null;
        } else {
            this.insuranceCompanyName = str10;
        }
        if ((i & 4096) == 0) {
            this.claimNumber = null;
        } else {
            this.claimNumber = str11;
        }
        if ((i & 8192) == 0) {
            this.estimateGrossTotalAmount = null;
        } else {
            this.estimateGrossTotalAmount = d;
        }
        if ((i & 16384) == 0) {
            this.serviceWriterDisplayName = null;
        } else {
            this.serviceWriterDisplayName = str12;
        }
        if ((32768 & i) == 0) {
            this.laborAccounts = null;
        } else {
            this.laborAccounts = list;
        }
        this.assignedToMe = (i & 65536) == 0 ? false : z;
    }

    public ROSearchResult(long j, String str, String str2, String str3, String str4, String str5, String str6, Integer num, String str7, String str8, String str9, String str10, String str11, Double d, String str12, List<ROSearchLaborAccount> list, boolean z) {
        this.repairOrderId = j;
        this.repairOrderNumber = str;
        this.primaryPhotoGuid = str2;
        this.hatNumber = str3;
        this.vehicleOwnerCompanyName = str4;
        this.vehicleOwnerFullName = str5;
        this.vehicleVin = str6;
        this.vehicleYear = num;
        this.vehicleMake = str7;
        this.vehicleModel = str8;
        this.vehicleLicenseNumber = str9;
        this.insuranceCompanyName = str10;
        this.claimNumber = str11;
        this.estimateGrossTotalAmount = d;
        this.serviceWriterDisplayName = str12;
        this.laborAccounts = list;
        this.assignedToMe = z;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$timemanagement(ROSearchResult self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
        output.encodeLongElement(serialDesc, 0, self.repairOrderId);
        if (output.shouldEncodeElementDefault(serialDesc, 1) || self.repairOrderNumber != null) {
            output.encodeNullableSerializableElement(serialDesc, 1, StringSerializer.INSTANCE, self.repairOrderNumber);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 2) || self.primaryPhotoGuid != null) {
            output.encodeNullableSerializableElement(serialDesc, 2, StringSerializer.INSTANCE, self.primaryPhotoGuid);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 3) || self.hatNumber != null) {
            output.encodeNullableSerializableElement(serialDesc, 3, StringSerializer.INSTANCE, self.hatNumber);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 4) || self.vehicleOwnerCompanyName != null) {
            output.encodeNullableSerializableElement(serialDesc, 4, StringSerializer.INSTANCE, self.vehicleOwnerCompanyName);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 5) || self.vehicleOwnerFullName != null) {
            output.encodeNullableSerializableElement(serialDesc, 5, StringSerializer.INSTANCE, self.vehicleOwnerFullName);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 6) || self.vehicleVin != null) {
            output.encodeNullableSerializableElement(serialDesc, 6, StringSerializer.INSTANCE, self.vehicleVin);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 7) || self.vehicleYear != null) {
            output.encodeNullableSerializableElement(serialDesc, 7, IntSerializer.INSTANCE, self.vehicleYear);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 8) || self.vehicleMake != null) {
            output.encodeNullableSerializableElement(serialDesc, 8, StringSerializer.INSTANCE, self.vehicleMake);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 9) || self.vehicleModel != null) {
            output.encodeNullableSerializableElement(serialDesc, 9, StringSerializer.INSTANCE, self.vehicleModel);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 10) || self.vehicleLicenseNumber != null) {
            output.encodeNullableSerializableElement(serialDesc, 10, StringSerializer.INSTANCE, self.vehicleLicenseNumber);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 11) || self.insuranceCompanyName != null) {
            output.encodeNullableSerializableElement(serialDesc, 11, StringSerializer.INSTANCE, self.insuranceCompanyName);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 12) || self.claimNumber != null) {
            output.encodeNullableSerializableElement(serialDesc, 12, StringSerializer.INSTANCE, self.claimNumber);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 13) || self.estimateGrossTotalAmount != null) {
            output.encodeNullableSerializableElement(serialDesc, 13, DoubleSerializer.INSTANCE, self.estimateGrossTotalAmount);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 14) || self.serviceWriterDisplayName != null) {
            output.encodeNullableSerializableElement(serialDesc, 14, StringSerializer.INSTANCE, self.serviceWriterDisplayName);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 15) || self.laborAccounts != null) {
            output.encodeNullableSerializableElement(serialDesc, 15, lazyArr[15].getValue(), self.laborAccounts);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 16) || self.assignedToMe) {
            output.encodeBooleanElement(serialDesc, 16, self.assignedToMe);
        }
    }

    public /* synthetic */ ROSearchResult(long j, String str, String str2, String str3, String str4, String str5, String str6, Integer num, String str7, String str8, String str9, String str10, String str11, Double d, String str12, List list, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(j, (i & 2) != 0 ? null : str, (i & 4) != 0 ? null : str2, (i & 8) != 0 ? null : str3, (i & 16) != 0 ? null : str4, (i & 32) != 0 ? null : str5, (i & 64) != 0 ? null : str6, (i & 128) != 0 ? null : num, (i & 256) != 0 ? null : str7, (i & 512) != 0 ? null : str8, (i & 1024) != 0 ? null : str9, (i & 2048) != 0 ? null : str10, (i & 4096) != 0 ? null : str11, (i & 8192) != 0 ? null : d, (i & 16384) != 0 ? null : str12, (32768 & i) != 0 ? null : list, (i & 65536) != 0 ? false : z);
    }

    public final long getRepairOrderId() {
        return this.repairOrderId;
    }

    public final String getRepairOrderNumber() {
        return this.repairOrderNumber;
    }

    public final String getPrimaryPhotoGuid() {
        return this.primaryPhotoGuid;
    }

    public final String getHatNumber() {
        return this.hatNumber;
    }

    public final String getVehicleOwnerCompanyName() {
        return this.vehicleOwnerCompanyName;
    }

    public final String getVehicleOwnerFullName() {
        return this.vehicleOwnerFullName;
    }

    public final String getVehicleVin() {
        return this.vehicleVin;
    }

    public final Integer getVehicleYear() {
        return this.vehicleYear;
    }

    public final String getVehicleMake() {
        return this.vehicleMake;
    }

    public final String getVehicleModel() {
        return this.vehicleModel;
    }

    public final String getVehicleLicenseNumber() {
        return this.vehicleLicenseNumber;
    }

    public final String getInsuranceCompanyName() {
        return this.insuranceCompanyName;
    }

    public final String getClaimNumber() {
        return this.claimNumber;
    }

    public final Double getEstimateGrossTotalAmount() {
        return this.estimateGrossTotalAmount;
    }

    public final String getServiceWriterDisplayName() {
        return this.serviceWriterDisplayName;
    }

    public final List<ROSearchLaborAccount> getLaborAccounts() {
        return this.laborAccounts;
    }

    public final boolean getAssignedToMe() {
        return this.assignedToMe;
    }
}
