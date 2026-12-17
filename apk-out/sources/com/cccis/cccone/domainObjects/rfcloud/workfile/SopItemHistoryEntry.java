package com.cccis.cccone.domainObjects.rfcloud.workfile;

import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.datetime.LocalDateTime;
import kotlinx.datetime.serializers.LocalDateTimeSerializer;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: compiled from: WorkFileSopItem.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 ;2\u00020\u0001:\u0002:;Bg\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\r\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011Bm\b\u0010\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\b\u0010\u0010\u0016J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0005HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\nHÆ\u0003J\t\u0010)\u001a\u00020\u0003HÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\t\u0010+\u001a\u00020\u000eHÆ\u0003J\t\u0010,\u001a\u00020\u000eHÆ\u0003Jk\u0010-\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\u000b\u001a\u00020\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u000eHÆ\u0001J\u0014\u0010.\u001a\u00020\u000e2\b\u0010/\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u00100\u001a\u00020\u0013HÖ\u0081\u0004J\n\u00101\u001a\u00020\u0007HÖ\u0081\u0004J%\u00102\u001a\u0002032\u0006\u00104\u001a\u00020\u00002\u0006\u00105\u001a\u0002062\u0006\u00107\u001a\u000208H\u0001¢\u0006\u0002\b9R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001cR\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0018R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001cR\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\"R\u0011\u0010\u000f\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\"¨\u0006<"}, d2 = {"Lcom/cccis/cccone/domainObjects/rfcloud/workfile/SopItemHistoryEntry;", "", "repairOrderSopItemID", "", "sopItemStatus", "Lcom/cccis/cccone/domainObjects/rfcloud/workfile/WorkFileSopItemStatusType;", "notes", "", "attachmentGuid", "createdDateTime", "Lkotlinx/datetime/LocalDateTime;", "createdByUserID", "createdByDisplayName", "isPhoto", "", "hasSignature", "<init>", "(JLcom/cccis/cccone/domainObjects/rfcloud/workfile/WorkFileSopItemStatusType;Ljava/lang/String;Ljava/lang/String;Lkotlinx/datetime/LocalDateTime;JLjava/lang/String;ZZ)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(IJLcom/cccis/cccone/domainObjects/rfcloud/workfile/WorkFileSopItemStatusType;Ljava/lang/String;Ljava/lang/String;Lkotlinx/datetime/LocalDateTime;JLjava/lang/String;ZZLkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getRepairOrderSopItemID", "()J", "getSopItemStatus", "()Lcom/cccis/cccone/domainObjects/rfcloud/workfile/WorkFileSopItemStatusType;", "getNotes", "()Ljava/lang/String;", "getAttachmentGuid", "getCreatedDateTime", "()Lkotlinx/datetime/LocalDateTime;", "getCreatedByUserID", "getCreatedByDisplayName", "()Z", "getHasSignature", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$domainObjects", "$serializer", "Companion", "domainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public final /* data */ class SopItemHistoryEntry {
    private final String attachmentGuid;
    private final String createdByDisplayName;
    private final long createdByUserID;
    private final LocalDateTime createdDateTime;
    private final boolean hasSignature;
    private final boolean isPhoto;
    private final String notes;
    private final long repairOrderSopItemID;
    private final WorkFileSopItemStatusType sopItemStatus;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.domainObjects.rfcloud.workfile.SopItemHistoryEntry$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return SopItemHistoryEntry._childSerializers$_anonymous_();
        }
    }), null, null, null, null, null, null, null};

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return WorkFileSopItemStatusType.INSTANCE.serializer();
    }

    public static /* synthetic */ SopItemHistoryEntry copy$default(SopItemHistoryEntry sopItemHistoryEntry, long j, WorkFileSopItemStatusType workFileSopItemStatusType, String str, String str2, LocalDateTime localDateTime, long j2, String str3, boolean z, boolean z2, int i, Object obj) {
        if ((i & 1) != 0) {
            j = sopItemHistoryEntry.repairOrderSopItemID;
        }
        long j3 = j;
        if ((i & 2) != 0) {
            workFileSopItemStatusType = sopItemHistoryEntry.sopItemStatus;
        }
        return sopItemHistoryEntry.copy(j3, workFileSopItemStatusType, (i & 4) != 0 ? sopItemHistoryEntry.notes : str, (i & 8) != 0 ? sopItemHistoryEntry.attachmentGuid : str2, (i & 16) != 0 ? sopItemHistoryEntry.createdDateTime : localDateTime, (i & 32) != 0 ? sopItemHistoryEntry.createdByUserID : j2, (i & 64) != 0 ? sopItemHistoryEntry.createdByDisplayName : str3, (i & 128) != 0 ? sopItemHistoryEntry.isPhoto : z, (i & 256) != 0 ? sopItemHistoryEntry.hasSignature : z2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getRepairOrderSopItemID() {
        return this.repairOrderSopItemID;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final WorkFileSopItemStatusType getSopItemStatus() {
        return this.sopItemStatus;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getNotes() {
        return this.notes;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getAttachmentGuid() {
        return this.attachmentGuid;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final LocalDateTime getCreatedDateTime() {
        return this.createdDateTime;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final long getCreatedByUserID() {
        return this.createdByUserID;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getCreatedByDisplayName() {
        return this.createdByDisplayName;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final boolean getIsPhoto() {
        return this.isPhoto;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final boolean getHasSignature() {
        return this.hasSignature;
    }

    public final SopItemHistoryEntry copy(long repairOrderSopItemID, WorkFileSopItemStatusType sopItemStatus, String notes, String attachmentGuid, LocalDateTime createdDateTime, long createdByUserID, String createdByDisplayName, boolean isPhoto, boolean hasSignature) {
        Intrinsics.checkNotNullParameter(sopItemStatus, "sopItemStatus");
        return new SopItemHistoryEntry(repairOrderSopItemID, sopItemStatus, notes, attachmentGuid, createdDateTime, createdByUserID, createdByDisplayName, isPhoto, hasSignature);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SopItemHistoryEntry)) {
            return false;
        }
        SopItemHistoryEntry sopItemHistoryEntry = (SopItemHistoryEntry) other;
        return this.repairOrderSopItemID == sopItemHistoryEntry.repairOrderSopItemID && this.sopItemStatus == sopItemHistoryEntry.sopItemStatus && Intrinsics.areEqual(this.notes, sopItemHistoryEntry.notes) && Intrinsics.areEqual(this.attachmentGuid, sopItemHistoryEntry.attachmentGuid) && Intrinsics.areEqual(this.createdDateTime, sopItemHistoryEntry.createdDateTime) && this.createdByUserID == sopItemHistoryEntry.createdByUserID && Intrinsics.areEqual(this.createdByDisplayName, sopItemHistoryEntry.createdByDisplayName) && this.isPhoto == sopItemHistoryEntry.isPhoto && this.hasSignature == sopItemHistoryEntry.hasSignature;
    }

    public int hashCode() {
        int iHashCode = ((Long.hashCode(this.repairOrderSopItemID) * 31) + this.sopItemStatus.hashCode()) * 31;
        String str = this.notes;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.attachmentGuid;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        LocalDateTime localDateTime = this.createdDateTime;
        int iHashCode4 = (((iHashCode3 + (localDateTime == null ? 0 : localDateTime.hashCode())) * 31) + Long.hashCode(this.createdByUserID)) * 31;
        String str3 = this.createdByDisplayName;
        return ((((iHashCode4 + (str3 != null ? str3.hashCode() : 0)) * 31) + Boolean.hashCode(this.isPhoto)) * 31) + Boolean.hashCode(this.hasSignature);
    }

    public String toString() {
        return "SopItemHistoryEntry(repairOrderSopItemID=" + this.repairOrderSopItemID + ", sopItemStatus=" + this.sopItemStatus + ", notes=" + this.notes + ", attachmentGuid=" + this.attachmentGuid + ", createdDateTime=" + this.createdDateTime + ", createdByUserID=" + this.createdByUserID + ", createdByDisplayName=" + this.createdByDisplayName + ", isPhoto=" + this.isPhoto + ", hasSignature=" + this.hasSignature + ")";
    }

    /* JADX INFO: compiled from: WorkFileSopItem.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/cccis/cccone/domainObjects/rfcloud/workfile/SopItemHistoryEntry$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/cccis/cccone/domainObjects/rfcloud/workfile/SopItemHistoryEntry;", "domainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<SopItemHistoryEntry> serializer() {
            return SopItemHistoryEntry$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ SopItemHistoryEntry(int i, long j, WorkFileSopItemStatusType workFileSopItemStatusType, String str, String str2, LocalDateTime localDateTime, long j2, String str3, boolean z, boolean z2, SerializationConstructorMarker serializationConstructorMarker) {
        if (2 != (i & 2)) {
            PluginExceptionsKt.throwMissingFieldException(i, 2, SopItemHistoryEntry$$serializer.INSTANCE.getDescriptor());
        }
        if ((i & 1) == 0) {
            this.repairOrderSopItemID = 0L;
        } else {
            this.repairOrderSopItemID = j;
        }
        this.sopItemStatus = workFileSopItemStatusType;
        if ((i & 4) == 0) {
            this.notes = null;
        } else {
            this.notes = str;
        }
        if ((i & 8) == 0) {
            this.attachmentGuid = null;
        } else {
            this.attachmentGuid = str2;
        }
        if ((i & 16) == 0) {
            this.createdDateTime = null;
        } else {
            this.createdDateTime = localDateTime;
        }
        if ((i & 32) == 0) {
            this.createdByUserID = 0L;
        } else {
            this.createdByUserID = j2;
        }
        if ((i & 64) == 0) {
            this.createdByDisplayName = null;
        } else {
            this.createdByDisplayName = str3;
        }
        if ((i & 128) == 0) {
            this.isPhoto = false;
        } else {
            this.isPhoto = z;
        }
        if ((i & 256) == 0) {
            this.hasSignature = false;
        } else {
            this.hasSignature = z2;
        }
    }

    public SopItemHistoryEntry(long j, WorkFileSopItemStatusType sopItemStatus, String str, String str2, LocalDateTime localDateTime, long j2, String str3, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(sopItemStatus, "sopItemStatus");
        this.repairOrderSopItemID = j;
        this.sopItemStatus = sopItemStatus;
        this.notes = str;
        this.attachmentGuid = str2;
        this.createdDateTime = localDateTime;
        this.createdByUserID = j2;
        this.createdByDisplayName = str3;
        this.isPhoto = z;
        this.hasSignature = z2;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$domainObjects(SopItemHistoryEntry self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
        if (output.shouldEncodeElementDefault(serialDesc, 0) || self.repairOrderSopItemID != 0) {
            output.encodeLongElement(serialDesc, 0, self.repairOrderSopItemID);
        }
        output.encodeSerializableElement(serialDesc, 1, lazyArr[1].getValue(), self.sopItemStatus);
        if (output.shouldEncodeElementDefault(serialDesc, 2) || self.notes != null) {
            output.encodeNullableSerializableElement(serialDesc, 2, StringSerializer.INSTANCE, self.notes);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 3) || self.attachmentGuid != null) {
            output.encodeNullableSerializableElement(serialDesc, 3, StringSerializer.INSTANCE, self.attachmentGuid);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 4) || self.createdDateTime != null) {
            output.encodeNullableSerializableElement(serialDesc, 4, LocalDateTimeSerializer.INSTANCE, self.createdDateTime);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 5) || self.createdByUserID != 0) {
            output.encodeLongElement(serialDesc, 5, self.createdByUserID);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 6) || self.createdByDisplayName != null) {
            output.encodeNullableSerializableElement(serialDesc, 6, StringSerializer.INSTANCE, self.createdByDisplayName);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 7) || self.isPhoto) {
            output.encodeBooleanElement(serialDesc, 7, self.isPhoto);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 8) || self.hasSignature) {
            output.encodeBooleanElement(serialDesc, 8, self.hasSignature);
        }
    }

    public /* synthetic */ SopItemHistoryEntry(long j, WorkFileSopItemStatusType workFileSopItemStatusType, String str, String str2, LocalDateTime localDateTime, long j2, String str3, boolean z, boolean z2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? 0L : j, workFileSopItemStatusType, (i & 4) != 0 ? null : str, (i & 8) != 0 ? null : str2, (i & 16) != 0 ? null : localDateTime, (i & 32) != 0 ? 0L : j2, (i & 64) != 0 ? null : str3, (i & 128) != 0 ? false : z, (i & 256) != 0 ? false : z2);
    }

    public final long getRepairOrderSopItemID() {
        return this.repairOrderSopItemID;
    }

    public final WorkFileSopItemStatusType getSopItemStatus() {
        return this.sopItemStatus;
    }

    public final String getNotes() {
        return this.notes;
    }

    public final String getAttachmentGuid() {
        return this.attachmentGuid;
    }

    public final LocalDateTime getCreatedDateTime() {
        return this.createdDateTime;
    }

    public final long getCreatedByUserID() {
        return this.createdByUserID;
    }

    public final String getCreatedByDisplayName() {
        return this.createdByDisplayName;
    }

    public final boolean isPhoto() {
        return this.isPhoto;
    }

    public final boolean getHasSignature() {
        return this.hasSignature;
    }
}
