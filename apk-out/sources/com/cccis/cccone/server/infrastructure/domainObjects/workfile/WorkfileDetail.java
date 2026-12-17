package com.cccis.cccone.server.infrastructure.domainObjects.workfile;

import com.cccis.cccone.common.domainObjects.estimate.PointOfImpact;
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
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: compiled from: WorkFileDetail.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0010\n\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 ;2\u00020\u0001:\u0002:;B9\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\t\u0010\nBÍ\u0001\b\u0010\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\u001d¢\u0006\u0004\b\t\u0010\u001eJ\u000b\u0010&\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u0003HÆ\u0003JE\u0010+\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010,\u001a\u00020-2\b\u0010.\u001a\u0004\u0018\u00010/HÖ\u0083\u0004J\n\u00100\u001a\u00020\fHÖ\u0081\u0004J\n\u00101\u001a\u00020\u0003HÖ\u0081\u0004J%\u00102\u001a\u0002032\u0006\u00104\u001a\u00020\u00002\u0006\u00105\u001a\u0002062\u0006\u00107\u001a\u000208H\u0001¢\u0006\u0002\b9R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\"R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b$\u0010 R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b%\u0010 ¨\u0006<"}, d2 = {"Lcom/cccis/cccone/server/infrastructure/domainObjects/workfile/WorkfileDetail;", "Lcom/cccis/cccone/server/infrastructure/domainObjects/workfile/WorkfileBase;", "primaryPhotoGuid", "", "primaryPointOfImpact", "Lcom/cccis/cccone/common/domainObjects/estimate/PointOfImpact;", "secondaryPointOfImpact", "trimCode", "vehicleTypeCode", "<init>", "(Ljava/lang/String;Lcom/cccis/cccone/common/domainObjects/estimate/PointOfImpact;Lcom/cccis/cccone/common/domainObjects/estimate/PointOfImpact;Ljava/lang/String;Ljava/lang/String;)V", "seen0", "", "itemID", "", "repairOrderNumber", "estimatorFirstName", "estimatorLastName", "estimatorDisplayName", "ownerFirstName", "ownerLastName", "ownerCompanyName", "vehicleModelName", "vehicleYear", "", "vehicleMakeCode", "vehicleMakeName", "vehicleVinNumber", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(IJLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Short;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/cccis/cccone/common/domainObjects/estimate/PointOfImpact;Lcom/cccis/cccone/common/domainObjects/estimate/PointOfImpact;Ljava/lang/String;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getPrimaryPhotoGuid", "()Ljava/lang/String;", "getPrimaryPointOfImpact", "()Lcom/cccis/cccone/common/domainObjects/estimate/PointOfImpact;", "getSecondaryPointOfImpact", "getTrimCode", "getVehicleTypeCode", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$domainObjects", "$serializer", "Companion", "domainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public final /* data */ class WorkfileDetail extends WorkfileBase {
    private final String primaryPhotoGuid;
    private final PointOfImpact primaryPointOfImpact;
    private final PointOfImpact secondaryPointOfImpact;
    private final String trimCode;
    private final String vehicleTypeCode;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {null, null, null, null, null, null, null, null, null, null, null, null, null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.server.infrastructure.domainObjects.workfile.WorkfileDetail$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return WorkfileDetail._childSerializers$_anonymous_();
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.server.infrastructure.domainObjects.workfile.WorkfileDetail$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return WorkfileDetail._childSerializers$_anonymous_$0();
        }
    }), null, null};

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return PointOfImpact.INSTANCE.serializer();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$0() {
        return PointOfImpact.INSTANCE.serializer();
    }

    public static /* synthetic */ WorkfileDetail copy$default(WorkfileDetail workfileDetail, String str, PointOfImpact pointOfImpact, PointOfImpact pointOfImpact2, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = workfileDetail.primaryPhotoGuid;
        }
        if ((i & 2) != 0) {
            pointOfImpact = workfileDetail.primaryPointOfImpact;
        }
        if ((i & 4) != 0) {
            pointOfImpact2 = workfileDetail.secondaryPointOfImpact;
        }
        if ((i & 8) != 0) {
            str2 = workfileDetail.trimCode;
        }
        if ((i & 16) != 0) {
            str3 = workfileDetail.vehicleTypeCode;
        }
        String str4 = str3;
        PointOfImpact pointOfImpact3 = pointOfImpact2;
        return workfileDetail.copy(str, pointOfImpact, pointOfImpact3, str2, str4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPrimaryPhotoGuid() {
        return this.primaryPhotoGuid;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final PointOfImpact getPrimaryPointOfImpact() {
        return this.primaryPointOfImpact;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final PointOfImpact getSecondaryPointOfImpact() {
        return this.secondaryPointOfImpact;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getTrimCode() {
        return this.trimCode;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getVehicleTypeCode() {
        return this.vehicleTypeCode;
    }

    public final WorkfileDetail copy(String primaryPhotoGuid, PointOfImpact primaryPointOfImpact, PointOfImpact secondaryPointOfImpact, String trimCode, String vehicleTypeCode) {
        return new WorkfileDetail(primaryPhotoGuid, primaryPointOfImpact, secondaryPointOfImpact, trimCode, vehicleTypeCode);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WorkfileDetail)) {
            return false;
        }
        WorkfileDetail workfileDetail = (WorkfileDetail) other;
        return Intrinsics.areEqual(this.primaryPhotoGuid, workfileDetail.primaryPhotoGuid) && this.primaryPointOfImpact == workfileDetail.primaryPointOfImpact && this.secondaryPointOfImpact == workfileDetail.secondaryPointOfImpact && Intrinsics.areEqual(this.trimCode, workfileDetail.trimCode) && Intrinsics.areEqual(this.vehicleTypeCode, workfileDetail.vehicleTypeCode);
    }

    public int hashCode() {
        String str = this.primaryPhotoGuid;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        PointOfImpact pointOfImpact = this.primaryPointOfImpact;
        int iHashCode2 = (iHashCode + (pointOfImpact == null ? 0 : pointOfImpact.hashCode())) * 31;
        PointOfImpact pointOfImpact2 = this.secondaryPointOfImpact;
        int iHashCode3 = (iHashCode2 + (pointOfImpact2 == null ? 0 : pointOfImpact2.hashCode())) * 31;
        String str2 = this.trimCode;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.vehicleTypeCode;
        return iHashCode4 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        return "WorkfileDetail(primaryPhotoGuid=" + this.primaryPhotoGuid + ", primaryPointOfImpact=" + this.primaryPointOfImpact + ", secondaryPointOfImpact=" + this.secondaryPointOfImpact + ", trimCode=" + this.trimCode + ", vehicleTypeCode=" + this.vehicleTypeCode + ")";
    }

    /* JADX INFO: compiled from: WorkFileDetail.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/cccis/cccone/server/infrastructure/domainObjects/workfile/WorkfileDetail$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/cccis/cccone/server/infrastructure/domainObjects/workfile/WorkfileDetail;", "domainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<WorkfileDetail> serializer() {
            return WorkfileDetail$$serializer.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ WorkfileDetail(int i, long j, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, Short sh, String str9, String str10, String str11, String str12, PointOfImpact pointOfImpact, PointOfImpact pointOfImpact2, String str13, String str14, SerializationConstructorMarker serializationConstructorMarker) {
        super(i, j, str, str2, str3, str4, str5, str6, str7, str8, sh, str9, str10, str11, serializationConstructorMarker);
        if (253952 != (i & 253952)) {
            PluginExceptionsKt.throwMissingFieldException(i, 253952, WorkfileDetail$$serializer.INSTANCE.getDescriptor());
        }
        this.primaryPhotoGuid = str12;
        this.primaryPointOfImpact = pointOfImpact;
        this.secondaryPointOfImpact = pointOfImpact2;
        this.trimCode = str13;
        this.vehicleTypeCode = str14;
    }

    public WorkfileDetail(String str, PointOfImpact pointOfImpact, PointOfImpact pointOfImpact2, String str2, String str3) {
        this.primaryPhotoGuid = str;
        this.primaryPointOfImpact = pointOfImpact;
        this.secondaryPointOfImpact = pointOfImpact2;
        this.trimCode = str2;
        this.vehicleTypeCode = str3;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$domainObjects(WorkfileDetail self, CompositeEncoder output, SerialDescriptor serialDesc) {
        WorkfileBase.write$Self(self, output, serialDesc);
        Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
        output.encodeNullableSerializableElement(serialDesc, 13, StringSerializer.INSTANCE, self.primaryPhotoGuid);
        output.encodeNullableSerializableElement(serialDesc, 14, lazyArr[14].getValue(), self.primaryPointOfImpact);
        output.encodeNullableSerializableElement(serialDesc, 15, lazyArr[15].getValue(), self.secondaryPointOfImpact);
        output.encodeNullableSerializableElement(serialDesc, 16, StringSerializer.INSTANCE, self.trimCode);
        output.encodeNullableSerializableElement(serialDesc, 17, StringSerializer.INSTANCE, self.vehicleTypeCode);
    }

    public final String getPrimaryPhotoGuid() {
        return this.primaryPhotoGuid;
    }

    public final PointOfImpact getPrimaryPointOfImpact() {
        return this.primaryPointOfImpact;
    }

    public final PointOfImpact getSecondaryPointOfImpact() {
        return this.secondaryPointOfImpact;
    }

    public final String getTrimCode() {
        return this.trimCode;
    }

    public final String getVehicleTypeCode() {
        return this.vehicleTypeCode;
    }
}
