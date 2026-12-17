package com.cccis.cccone.rfmobilex.workfilecommon;

import com.cccis.cccone.domainObjects.rfcloud.claim.Claim;
import com.cccis.cccone.domainObjects.rfcloud.claim.Claim$$serializer;
import com.cccis.cccone.domainObjects.rfcloud.contact.ContactType;
import com.cccis.cccone.domainObjects.rfcloud.repairOrder.RepairPhase;
import com.cccis.cccone.domainObjects.rfcloud.repairOrder.RepairPhase$$serializer;
import com.cccis.cccone.domainObjects.rfcloud.repairOrder.RepairPhaseKt;
import com.cccis.cccone.domainObjects.rfcloud.vehicle.Vehicle;
import com.cccis.cccone.domainObjects.rfcloud.vehicle.Vehicle$$serializer;
import com.cccis.cccone.domainObjects.rfcloud.workfile.WorkFileSopPhase;
import com.cccis.cccone.domainObjects.rfcloud.workfile.WorkFileSopPhase$$serializer;
import com.cccis.cccone.domainObjects.rfcloud.workfile.WorkfileContact;
import com.cccis.cccone.domainObjects.rfcloud.workfile.WorkfileContact$$serializer;
import com.cccis.cccone.onecore.domainObjects.attachment.AttachmentHeader;
import com.cccis.cccone.onecore.domainObjects.attachment.AttachmentHeader$$serializer;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: compiled from: SharedWorkfileModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b0\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 W2\u00020\u0001:\u0002VWB¡\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\r\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u0012\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00120\r\u0012\u000e\b\u0002\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00140\r\u0012\u000e\b\u0002\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00160\r\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0007¢\u0006\u0004\b\u0019\u0010\u001aB\u00ad\u0001\b\u0010\u0012\u0006\u0010\u001b\u001a\u00020\u001c\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\r\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u0012\u000e\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\r\u0012\u000e\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\r\u0012\u000e\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\r\u0012\u0006\u0010\u0017\u001a\u00020\u0007\u0012\u0006\u0010\u0018\u001a\u00020\u0007\u0012\b\u0010\u001d\u001a\u0004\u0018\u00010\u001e¢\u0006\u0004\b\u0019\u0010\u001fJ\t\u0010<\u001a\u00020\u0003HÆ\u0003J\u000b\u0010=\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010>\u001a\u00020\u0007HÆ\u0003J\u000b\u0010?\u001a\u0004\u0018\u00010\tHÆ\u0003J\t\u0010@\u001a\u00020\u000bHÆ\u0003J\u000f\u0010A\u001a\b\u0012\u0004\u0012\u00020\u000b0\rHÆ\u0003J\u000b\u0010B\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010C\u001a\u0004\u0018\u00010\u0010HÆ\u0003J\u000f\u0010D\u001a\b\u0012\u0004\u0012\u00020\u00120\rHÆ\u0003J\u000f\u0010E\u001a\b\u0012\u0004\u0012\u00020\u00140\rHÆ\u0003J\u000f\u0010F\u001a\b\u0012\u0004\u0012\u00020\u00160\rHÆ\u0003J\t\u0010G\u001a\u00020\u0007HÆ\u0003J\t\u0010H\u001a\u00020\u0007HÆ\u0003J«\u0001\u0010I\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00102\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00120\r2\u000e\b\u0002\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00140\r2\u000e\b\u0002\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00160\r2\b\b\u0002\u0010\u0017\u001a\u00020\u00072\b\b\u0002\u0010\u0018\u001a\u00020\u0007HÆ\u0001J\u0014\u0010J\u001a\u00020\u00072\b\u0010K\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010L\u001a\u00020\u001cHÖ\u0081\u0004J\n\u0010M\u001a\u00020\u0005HÖ\u0081\u0004J%\u0010N\u001a\u00020O2\u0006\u0010P\u001a\u00020\u00002\u0006\u0010Q\u001a\u00020R2\u0006\u0010S\u001a\u00020TH\u0001¢\u0006\u0002\bUR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010$R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\r¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b+\u0010#R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\b\n\u0000\u001a\u0004\b,\u0010-R\u0017\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00120\r¢\u0006\b\n\u0000\u001a\u0004\b.\u0010*R\u0017\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00140\r¢\u0006\b\n\u0000\u001a\u0004\b/\u0010*R\u0017\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00160\r¢\u0006\b\n\u0000\u001a\u0004\b0\u0010*R\u0011\u0010\u0017\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010$R\u0011\u0010\u0018\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010$R\u0013\u00101\u001a\u0004\u0018\u00010\u00148F¢\u0006\u0006\u001a\u0004\b2\u00103R\u0013\u00104\u001a\u0004\u0018\u00010\u00148F¢\u0006\u0006\u001a\u0004\b5\u00103R\u0013\u00106\u001a\u0004\u0018\u00010\u00148F¢\u0006\u0006\u001a\u0004\b7\u00103R\u0013\u00108\u001a\u0004\u0018\u00010\u000b8F¢\u0006\u0006\u001a\u0004\b9\u0010(R\u0013\u0010:\u001a\u0004\u0018\u00010\u000b8F¢\u0006\u0006\u001a\u0004\b;\u0010(¨\u0006X"}, d2 = {"Lcom/cccis/cccone/rfmobilex/workfilecommon/SharedWorkfileModel;", "", "workfileId", "", "repairOrderNumber", "", "isNative", "", "vehicle", "Lcom/cccis/cccone/domainObjects/rfcloud/vehicle/Vehicle;", "primaryContact", "Lcom/cccis/cccone/domainObjects/rfcloud/workfile/WorkfileContact;", "contacts", "", "primaryPhotoGuid", "claimInfo", "Lcom/cccis/cccone/domainObjects/rfcloud/claim/Claim;", "attachments", "Lcom/cccis/cccone/onecore/domainObjects/attachment/AttachmentHeader;", "repairPhases", "Lcom/cccis/cccone/domainObjects/rfcloud/repairOrder/RepairPhase;", "sopPhases", "Lcom/cccis/cccone/domainObjects/rfcloud/workfile/WorkFileSopPhase;", "isCarwiseEnabled", "isCommunicating", "<init>", "(JLjava/lang/String;ZLcom/cccis/cccone/domainObjects/rfcloud/vehicle/Vehicle;Lcom/cccis/cccone/domainObjects/rfcloud/workfile/WorkfileContact;Ljava/util/List;Ljava/lang/String;Lcom/cccis/cccone/domainObjects/rfcloud/claim/Claim;Ljava/util/List;Ljava/util/List;Ljava/util/List;ZZ)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(IJLjava/lang/String;ZLcom/cccis/cccone/domainObjects/rfcloud/vehicle/Vehicle;Lcom/cccis/cccone/domainObjects/rfcloud/workfile/WorkfileContact;Ljava/util/List;Ljava/lang/String;Lcom/cccis/cccone/domainObjects/rfcloud/claim/Claim;Ljava/util/List;Ljava/util/List;Ljava/util/List;ZZLkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getWorkfileId", "()J", "getRepairOrderNumber", "()Ljava/lang/String;", "()Z", "getVehicle", "()Lcom/cccis/cccone/domainObjects/rfcloud/vehicle/Vehicle;", "getPrimaryContact", "()Lcom/cccis/cccone/domainObjects/rfcloud/workfile/WorkfileContact;", "getContacts", "()Ljava/util/List;", "getPrimaryPhotoGuid", "getClaimInfo", "()Lcom/cccis/cccone/domainObjects/rfcloud/claim/Claim;", "getAttachments", "getRepairPhases", "getSopPhases", "repairStartedPhase", "getRepairStartedPhase", "()Lcom/cccis/cccone/domainObjects/rfcloud/repairOrder/RepairPhase;", "repairCompletedPhase", "getRepairCompletedPhase", "currentRepairPhase", "getCurrentRepairPhase", "vehicleOwnerContact", "getVehicleOwnerContact", "insuredContact", "getInsuredContact", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "copy", "equals", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$workfileCommon", "$serializer", "Companion", "workfileCommon"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public final /* data */ class SharedWorkfileModel {
    private final List<AttachmentHeader> attachments;
    private final Claim claimInfo;
    private final List<WorkfileContact> contacts;
    private final boolean isCarwiseEnabled;
    private final boolean isCommunicating;
    private final boolean isNative;
    private final WorkfileContact primaryContact;
    private final String primaryPhotoGuid;
    private final String repairOrderNumber;
    private final List<RepairPhase> repairPhases;
    private final List<WorkFileSopPhase> sopPhases;
    private final Vehicle vehicle;
    private final long workfileId;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {null, null, null, null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.workfilecommon.SharedWorkfileModel$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return SharedWorkfileModel._childSerializers$_anonymous_();
        }
    }), null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.workfilecommon.SharedWorkfileModel$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return SharedWorkfileModel._childSerializers$_anonymous_$0();
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.workfilecommon.SharedWorkfileModel$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return SharedWorkfileModel._childSerializers$_anonymous_$1();
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.workfilecommon.SharedWorkfileModel$$ExternalSyntheticLambda3
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return SharedWorkfileModel._childSerializers$_anonymous_$2();
        }
    }), null, null};

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return new ArrayListSerializer(WorkfileContact$$serializer.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$0() {
        return new ArrayListSerializer(AttachmentHeader$$serializer.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$1() {
        return new ArrayListSerializer(RepairPhase$$serializer.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$2() {
        return new ArrayListSerializer(WorkFileSopPhase$$serializer.INSTANCE);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getWorkfileId() {
        return this.workfileId;
    }

    public final List<RepairPhase> component10() {
        return this.repairPhases;
    }

    public final List<WorkFileSopPhase> component11() {
        return this.sopPhases;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final boolean getIsCarwiseEnabled() {
        return this.isCarwiseEnabled;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final boolean getIsCommunicating() {
        return this.isCommunicating;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getRepairOrderNumber() {
        return this.repairOrderNumber;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getIsNative() {
        return this.isNative;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Vehicle getVehicle() {
        return this.vehicle;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final WorkfileContact getPrimaryContact() {
        return this.primaryContact;
    }

    public final List<WorkfileContact> component6() {
        return this.contacts;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getPrimaryPhotoGuid() {
        return this.primaryPhotoGuid;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Claim getClaimInfo() {
        return this.claimInfo;
    }

    public final List<AttachmentHeader> component9() {
        return this.attachments;
    }

    public final SharedWorkfileModel copy(long workfileId, String repairOrderNumber, boolean isNative, Vehicle vehicle, WorkfileContact primaryContact, List<WorkfileContact> contacts, String primaryPhotoGuid, Claim claimInfo, List<AttachmentHeader> attachments, List<RepairPhase> repairPhases, List<WorkFileSopPhase> sopPhases, boolean isCarwiseEnabled, boolean isCommunicating) {
        Intrinsics.checkNotNullParameter(primaryContact, "primaryContact");
        Intrinsics.checkNotNullParameter(contacts, "contacts");
        Intrinsics.checkNotNullParameter(attachments, "attachments");
        Intrinsics.checkNotNullParameter(repairPhases, "repairPhases");
        Intrinsics.checkNotNullParameter(sopPhases, "sopPhases");
        return new SharedWorkfileModel(workfileId, repairOrderNumber, isNative, vehicle, primaryContact, contacts, primaryPhotoGuid, claimInfo, attachments, repairPhases, sopPhases, isCarwiseEnabled, isCommunicating);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SharedWorkfileModel)) {
            return false;
        }
        SharedWorkfileModel sharedWorkfileModel = (SharedWorkfileModel) other;
        return this.workfileId == sharedWorkfileModel.workfileId && Intrinsics.areEqual(this.repairOrderNumber, sharedWorkfileModel.repairOrderNumber) && this.isNative == sharedWorkfileModel.isNative && Intrinsics.areEqual(this.vehicle, sharedWorkfileModel.vehicle) && Intrinsics.areEqual(this.primaryContact, sharedWorkfileModel.primaryContact) && Intrinsics.areEqual(this.contacts, sharedWorkfileModel.contacts) && Intrinsics.areEqual(this.primaryPhotoGuid, sharedWorkfileModel.primaryPhotoGuid) && Intrinsics.areEqual(this.claimInfo, sharedWorkfileModel.claimInfo) && Intrinsics.areEqual(this.attachments, sharedWorkfileModel.attachments) && Intrinsics.areEqual(this.repairPhases, sharedWorkfileModel.repairPhases) && Intrinsics.areEqual(this.sopPhases, sharedWorkfileModel.sopPhases) && this.isCarwiseEnabled == sharedWorkfileModel.isCarwiseEnabled && this.isCommunicating == sharedWorkfileModel.isCommunicating;
    }

    public int hashCode() {
        int iHashCode = Long.hashCode(this.workfileId) * 31;
        String str = this.repairOrderNumber;
        int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Boolean.hashCode(this.isNative)) * 31;
        Vehicle vehicle = this.vehicle;
        int iHashCode3 = (((((iHashCode2 + (vehicle == null ? 0 : vehicle.hashCode())) * 31) + this.primaryContact.hashCode()) * 31) + this.contacts.hashCode()) * 31;
        String str2 = this.primaryPhotoGuid;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Claim claim = this.claimInfo;
        return ((((((((((iHashCode4 + (claim != null ? claim.hashCode() : 0)) * 31) + this.attachments.hashCode()) * 31) + this.repairPhases.hashCode()) * 31) + this.sopPhases.hashCode()) * 31) + Boolean.hashCode(this.isCarwiseEnabled)) * 31) + Boolean.hashCode(this.isCommunicating);
    }

    public String toString() {
        return "SharedWorkfileModel(workfileId=" + this.workfileId + ", repairOrderNumber=" + this.repairOrderNumber + ", isNative=" + this.isNative + ", vehicle=" + this.vehicle + ", primaryContact=" + this.primaryContact + ", contacts=" + this.contacts + ", primaryPhotoGuid=" + this.primaryPhotoGuid + ", claimInfo=" + this.claimInfo + ", attachments=" + this.attachments + ", repairPhases=" + this.repairPhases + ", sopPhases=" + this.sopPhases + ", isCarwiseEnabled=" + this.isCarwiseEnabled + ", isCommunicating=" + this.isCommunicating + ")";
    }

    /* JADX INFO: compiled from: SharedWorkfileModel.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/cccis/cccone/rfmobilex/workfilecommon/SharedWorkfileModel$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/cccis/cccone/rfmobilex/workfilecommon/SharedWorkfileModel;", "workfileCommon"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<SharedWorkfileModel> serializer() {
            return SharedWorkfileModel$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ SharedWorkfileModel(int i, long j, String str, boolean z, Vehicle vehicle, WorkfileContact workfileContact, List list, String str2, Claim claim, List list2, List list3, List list4, boolean z2, boolean z3, SerializationConstructorMarker serializationConstructorMarker) {
        if (53 != (i & 53)) {
            PluginExceptionsKt.throwMissingFieldException(i, 53, SharedWorkfileModel$$serializer.INSTANCE.getDescriptor());
        }
        this.workfileId = j;
        if ((i & 2) == 0) {
            this.repairOrderNumber = null;
        } else {
            this.repairOrderNumber = str;
        }
        this.isNative = z;
        if ((i & 8) == 0) {
            this.vehicle = null;
        } else {
            this.vehicle = vehicle;
        }
        this.primaryContact = workfileContact;
        this.contacts = list;
        if ((i & 64) == 0) {
            this.primaryPhotoGuid = null;
        } else {
            this.primaryPhotoGuid = str2;
        }
        if ((i & 128) == 0) {
            this.claimInfo = null;
        } else {
            this.claimInfo = claim;
        }
        if ((i & 256) == 0) {
            this.attachments = CollectionsKt.emptyList();
        } else {
            this.attachments = list2;
        }
        if ((i & 512) == 0) {
            this.repairPhases = CollectionsKt.emptyList();
        } else {
            this.repairPhases = list3;
        }
        if ((i & 1024) == 0) {
            this.sopPhases = CollectionsKt.emptyList();
        } else {
            this.sopPhases = list4;
        }
        if ((i & 2048) == 0) {
            this.isCarwiseEnabled = false;
        } else {
            this.isCarwiseEnabled = z2;
        }
        if ((i & 4096) == 0) {
            this.isCommunicating = false;
        } else {
            this.isCommunicating = z3;
        }
    }

    public SharedWorkfileModel(long j, String str, boolean z, Vehicle vehicle, WorkfileContact primaryContact, List<WorkfileContact> contacts, String str2, Claim claim, List<AttachmentHeader> attachments, List<RepairPhase> repairPhases, List<WorkFileSopPhase> sopPhases, boolean z2, boolean z3) {
        Intrinsics.checkNotNullParameter(primaryContact, "primaryContact");
        Intrinsics.checkNotNullParameter(contacts, "contacts");
        Intrinsics.checkNotNullParameter(attachments, "attachments");
        Intrinsics.checkNotNullParameter(repairPhases, "repairPhases");
        Intrinsics.checkNotNullParameter(sopPhases, "sopPhases");
        this.workfileId = j;
        this.repairOrderNumber = str;
        this.isNative = z;
        this.vehicle = vehicle;
        this.primaryContact = primaryContact;
        this.contacts = contacts;
        this.primaryPhotoGuid = str2;
        this.claimInfo = claim;
        this.attachments = attachments;
        this.repairPhases = repairPhases;
        this.sopPhases = sopPhases;
        this.isCarwiseEnabled = z2;
        this.isCommunicating = z3;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$workfileCommon(SharedWorkfileModel self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
        output.encodeLongElement(serialDesc, 0, self.workfileId);
        if (output.shouldEncodeElementDefault(serialDesc, 1) || self.repairOrderNumber != null) {
            output.encodeNullableSerializableElement(serialDesc, 1, StringSerializer.INSTANCE, self.repairOrderNumber);
        }
        output.encodeBooleanElement(serialDesc, 2, self.isNative);
        if (output.shouldEncodeElementDefault(serialDesc, 3) || self.vehicle != null) {
            output.encodeNullableSerializableElement(serialDesc, 3, Vehicle$$serializer.INSTANCE, self.vehicle);
        }
        output.encodeSerializableElement(serialDesc, 4, WorkfileContact$$serializer.INSTANCE, self.primaryContact);
        output.encodeSerializableElement(serialDesc, 5, lazyArr[5].getValue(), self.contacts);
        if (output.shouldEncodeElementDefault(serialDesc, 6) || self.primaryPhotoGuid != null) {
            output.encodeNullableSerializableElement(serialDesc, 6, StringSerializer.INSTANCE, self.primaryPhotoGuid);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 7) || self.claimInfo != null) {
            output.encodeNullableSerializableElement(serialDesc, 7, Claim$$serializer.INSTANCE, self.claimInfo);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 8) || !Intrinsics.areEqual(self.attachments, CollectionsKt.emptyList())) {
            output.encodeSerializableElement(serialDesc, 8, lazyArr[8].getValue(), self.attachments);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 9) || !Intrinsics.areEqual(self.repairPhases, CollectionsKt.emptyList())) {
            output.encodeSerializableElement(serialDesc, 9, lazyArr[9].getValue(), self.repairPhases);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 10) || !Intrinsics.areEqual(self.sopPhases, CollectionsKt.emptyList())) {
            output.encodeSerializableElement(serialDesc, 10, lazyArr[10].getValue(), self.sopPhases);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 11) || self.isCarwiseEnabled) {
            output.encodeBooleanElement(serialDesc, 11, self.isCarwiseEnabled);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 12) || self.isCommunicating) {
            output.encodeBooleanElement(serialDesc, 12, self.isCommunicating);
        }
    }

    public final long getWorkfileId() {
        return this.workfileId;
    }

    public final String getRepairOrderNumber() {
        return this.repairOrderNumber;
    }

    public final boolean isNative() {
        return this.isNative;
    }

    public final Vehicle getVehicle() {
        return this.vehicle;
    }

    public final WorkfileContact getPrimaryContact() {
        return this.primaryContact;
    }

    public final List<WorkfileContact> getContacts() {
        return this.contacts;
    }

    public final String getPrimaryPhotoGuid() {
        return this.primaryPhotoGuid;
    }

    public final Claim getClaimInfo() {
        return this.claimInfo;
    }

    public /* synthetic */ SharedWorkfileModel(long j, String str, boolean z, Vehicle vehicle, WorkfileContact workfileContact, List list, String str2, Claim claim, List list2, List list3, List list4, boolean z2, boolean z3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(j, (i & 2) != 0 ? null : str, z, (i & 8) != 0 ? null : vehicle, workfileContact, list, (i & 64) != 0 ? null : str2, (i & 128) != 0 ? null : claim, (i & 256) != 0 ? CollectionsKt.emptyList() : list2, (i & 512) != 0 ? CollectionsKt.emptyList() : list3, (i & 1024) != 0 ? CollectionsKt.emptyList() : list4, (i & 2048) != 0 ? false : z2, (i & 4096) != 0 ? false : z3);
    }

    public final List<AttachmentHeader> getAttachments() {
        return this.attachments;
    }

    public final List<RepairPhase> getRepairPhases() {
        return this.repairPhases;
    }

    public final List<WorkFileSopPhase> getSopPhases() {
        return this.sopPhases;
    }

    public final boolean isCarwiseEnabled() {
        return this.isCarwiseEnabled;
    }

    public final boolean isCommunicating() {
        return this.isCommunicating;
    }

    public final RepairPhase getRepairStartedPhase() {
        Object next;
        Iterator<T> it = this.repairPhases.iterator();
        while (it.hasNext()) {
            next = it.next();
            if (Intrinsics.areEqual(((RepairPhase) next).getName(), RepairPhaseKt.StartedPhaseName)) {
                return (RepairPhase) next;
            }
        }
        next = null;
        return (RepairPhase) next;
    }

    public final RepairPhase getRepairCompletedPhase() {
        Object next;
        Iterator<T> it = this.repairPhases.iterator();
        while (it.hasNext()) {
            next = it.next();
            if (Intrinsics.areEqual(((RepairPhase) next).getName(), RepairPhaseKt.CompletedPhaseName)) {
                return (RepairPhase) next;
            }
        }
        next = null;
        return (RepairPhase) next;
    }

    public final RepairPhase getCurrentRepairPhase() {
        Object next;
        Iterator<T> it = this.repairPhases.iterator();
        while (it.hasNext()) {
            next = it.next();
            RepairPhase repairPhase = (RepairPhase) next;
            if (!repairPhase.isMilestone() && !repairPhase.isComplete()) {
                return (RepairPhase) next;
            }
        }
        next = null;
        return (RepairPhase) next;
    }

    public final WorkfileContact getVehicleOwnerContact() {
        Object next;
        Iterator<T> it = this.contacts.iterator();
        while (it.hasNext()) {
            next = it.next();
            if (((WorkfileContact) next).getContactType() == ContactType.VehicleOwner) {
                return (WorkfileContact) next;
            }
        }
        next = null;
        return (WorkfileContact) next;
    }

    public final WorkfileContact getInsuredContact() {
        Object next;
        Iterator<T> it = this.contacts.iterator();
        while (it.hasNext()) {
            next = it.next();
            if (((WorkfileContact) next).getContactType() == ContactType.Insured) {
                return (WorkfileContact) next;
            }
        }
        next = null;
        return (WorkfileContact) next;
    }
}
