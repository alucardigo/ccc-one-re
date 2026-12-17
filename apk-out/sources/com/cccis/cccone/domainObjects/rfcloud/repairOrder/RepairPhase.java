package com.cccis.cccone.domainObjects.rfcloud.repairOrder;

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
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;

/* JADX INFO: compiled from: RepairPhase.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 62\u00020\u0001:\u000256BO\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eB[\b\u0010\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\r\u0010\u0013J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0005HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\t\u0010&\u001a\u00020\u000bHÆ\u0003J\t\u0010'\u001a\u00020\u000bHÆ\u0003JU\u0010(\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u000bHÆ\u0001J\u0014\u0010)\u001a\u00020\u000b2\b\u0010*\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010+\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010,\u001a\u00020\u0005HÖ\u0081\u0004J%\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u00020\u00002\u0006\u00100\u001a\u0002012\u0006\u00102\u001a\u000203H\u0001¢\u0006\u0002\b4R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u001e\u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001e\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u001c\u0010\u0019\u001a\u0004\b\u001d\u0010\u001bR\u001e\u0010\t\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u001e\u0010\u0019\u001a\u0004\b\u001f\u0010\u001bR\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010 R\u0011\u0010\f\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010 ¨\u00067"}, d2 = {"Lcom/cccis/cccone/domainObjects/rfcloud/repairOrder/RepairPhase;", "", "id", "", "name", "", "originalStartDateTime", "Lkotlinx/datetime/LocalDateTime;", "scheduledCompleteDateTime", "completedDateTime", "isComplete", "", "isMilestone", "<init>", "(JLjava/lang/String;Lkotlinx/datetime/LocalDateTime;Lkotlinx/datetime/LocalDateTime;Lkotlinx/datetime/LocalDateTime;ZZ)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(IJLjava/lang/String;Lkotlinx/datetime/LocalDateTime;Lkotlinx/datetime/LocalDateTime;Lkotlinx/datetime/LocalDateTime;ZZLkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getId", "()J", "getName", "()Ljava/lang/String;", "getOriginalStartDateTime$annotations", "()V", "getOriginalStartDateTime", "()Lkotlinx/datetime/LocalDateTime;", "getScheduledCompleteDateTime$annotations", "getScheduledCompleteDateTime", "getCompletedDateTime$annotations", "getCompletedDateTime", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$domainObjects", "$serializer", "Companion", "domainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public final /* data */ class RepairPhase {
    private final LocalDateTime completedDateTime;
    private final long id;
    private final boolean isComplete;
    private final boolean isMilestone;
    private final String name;
    private final LocalDateTime originalStartDateTime;
    private final LocalDateTime scheduledCompleteDateTime;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.domainObjects.rfcloud.repairOrder.RepairPhase$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return RepairPhase._childSerializers$_anonymous_();
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.domainObjects.rfcloud.repairOrder.RepairPhase$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return RepairPhase._childSerializers$_anonymous_$0();
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.domainObjects.rfcloud.repairOrder.RepairPhase$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return RepairPhase._childSerializers$_anonymous_$1();
        }
    }), null, null};

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return new ISODateTimeWithOffsetSerializer();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$0() {
        return new ISODateTimeWithOffsetSerializer();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$1() {
        return new ISODateTimeWithOffsetSerializer();
    }

    public static /* synthetic */ RepairPhase copy$default(RepairPhase repairPhase, long j, String str, LocalDateTime localDateTime, LocalDateTime localDateTime2, LocalDateTime localDateTime3, boolean z, boolean z2, int i, Object obj) {
        if ((i & 1) != 0) {
            j = repairPhase.id;
        }
        long j2 = j;
        if ((i & 2) != 0) {
            str = repairPhase.name;
        }
        String str2 = str;
        if ((i & 4) != 0) {
            localDateTime = repairPhase.originalStartDateTime;
        }
        LocalDateTime localDateTime4 = localDateTime;
        if ((i & 8) != 0) {
            localDateTime2 = repairPhase.scheduledCompleteDateTime;
        }
        LocalDateTime localDateTime5 = localDateTime2;
        if ((i & 16) != 0) {
            localDateTime3 = repairPhase.completedDateTime;
        }
        return repairPhase.copy(j2, str2, localDateTime4, localDateTime5, localDateTime3, (i & 32) != 0 ? repairPhase.isComplete : z, (i & 64) != 0 ? repairPhase.isMilestone : z2);
    }

    @Serializable(with = ISODateTimeWithOffsetSerializer.class)
    public static /* synthetic */ void getCompletedDateTime$annotations() {
    }

    @Serializable(with = ISODateTimeWithOffsetSerializer.class)
    public static /* synthetic */ void getOriginalStartDateTime$annotations() {
    }

    @Serializable(with = ISODateTimeWithOffsetSerializer.class)
    public static /* synthetic */ void getScheduledCompleteDateTime$annotations() {
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final LocalDateTime getOriginalStartDateTime() {
        return this.originalStartDateTime;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final LocalDateTime getScheduledCompleteDateTime() {
        return this.scheduledCompleteDateTime;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final LocalDateTime getCompletedDateTime() {
        return this.completedDateTime;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getIsComplete() {
        return this.isComplete;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getIsMilestone() {
        return this.isMilestone;
    }

    public final RepairPhase copy(long id, String name, LocalDateTime originalStartDateTime, LocalDateTime scheduledCompleteDateTime, LocalDateTime completedDateTime, boolean isComplete, boolean isMilestone) {
        Intrinsics.checkNotNullParameter(name, "name");
        return new RepairPhase(id, name, originalStartDateTime, scheduledCompleteDateTime, completedDateTime, isComplete, isMilestone);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RepairPhase)) {
            return false;
        }
        RepairPhase repairPhase = (RepairPhase) other;
        return this.id == repairPhase.id && Intrinsics.areEqual(this.name, repairPhase.name) && Intrinsics.areEqual(this.originalStartDateTime, repairPhase.originalStartDateTime) && Intrinsics.areEqual(this.scheduledCompleteDateTime, repairPhase.scheduledCompleteDateTime) && Intrinsics.areEqual(this.completedDateTime, repairPhase.completedDateTime) && this.isComplete == repairPhase.isComplete && this.isMilestone == repairPhase.isMilestone;
    }

    public int hashCode() {
        int iHashCode = ((Long.hashCode(this.id) * 31) + this.name.hashCode()) * 31;
        LocalDateTime localDateTime = this.originalStartDateTime;
        int iHashCode2 = (iHashCode + (localDateTime == null ? 0 : localDateTime.hashCode())) * 31;
        LocalDateTime localDateTime2 = this.scheduledCompleteDateTime;
        int iHashCode3 = (iHashCode2 + (localDateTime2 == null ? 0 : localDateTime2.hashCode())) * 31;
        LocalDateTime localDateTime3 = this.completedDateTime;
        return ((((iHashCode3 + (localDateTime3 != null ? localDateTime3.hashCode() : 0)) * 31) + Boolean.hashCode(this.isComplete)) * 31) + Boolean.hashCode(this.isMilestone);
    }

    public String toString() {
        return "RepairPhase(id=" + this.id + ", name=" + this.name + ", originalStartDateTime=" + this.originalStartDateTime + ", scheduledCompleteDateTime=" + this.scheduledCompleteDateTime + ", completedDateTime=" + this.completedDateTime + ", isComplete=" + this.isComplete + ", isMilestone=" + this.isMilestone + ")";
    }

    /* JADX INFO: compiled from: RepairPhase.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/cccis/cccone/domainObjects/rfcloud/repairOrder/RepairPhase$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/cccis/cccone/domainObjects/rfcloud/repairOrder/RepairPhase;", "domainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<RepairPhase> serializer() {
            return RepairPhase$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ RepairPhase(int i, long j, String str, LocalDateTime localDateTime, LocalDateTime localDateTime2, LocalDateTime localDateTime3, boolean z, boolean z2, SerializationConstructorMarker serializationConstructorMarker) {
        if (3 != (i & 3)) {
            PluginExceptionsKt.throwMissingFieldException(i, 3, RepairPhase$$serializer.INSTANCE.getDescriptor());
        }
        this.id = j;
        this.name = str;
        if ((i & 4) == 0) {
            this.originalStartDateTime = null;
        } else {
            this.originalStartDateTime = localDateTime;
        }
        if ((i & 8) == 0) {
            this.scheduledCompleteDateTime = null;
        } else {
            this.scheduledCompleteDateTime = localDateTime2;
        }
        if ((i & 16) == 0) {
            this.completedDateTime = null;
        } else {
            this.completedDateTime = localDateTime3;
        }
        if ((i & 32) == 0) {
            this.isComplete = false;
        } else {
            this.isComplete = z;
        }
        if ((i & 64) == 0) {
            this.isMilestone = false;
        } else {
            this.isMilestone = z2;
        }
    }

    public RepairPhase(long j, String name, LocalDateTime localDateTime, LocalDateTime localDateTime2, LocalDateTime localDateTime3, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.id = j;
        this.name = name;
        this.originalStartDateTime = localDateTime;
        this.scheduledCompleteDateTime = localDateTime2;
        this.completedDateTime = localDateTime3;
        this.isComplete = z;
        this.isMilestone = z2;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$domainObjects(RepairPhase self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
        output.encodeLongElement(serialDesc, 0, self.id);
        output.encodeStringElement(serialDesc, 1, self.name);
        if (output.shouldEncodeElementDefault(serialDesc, 2) || self.originalStartDateTime != null) {
            output.encodeNullableSerializableElement(serialDesc, 2, lazyArr[2].getValue(), self.originalStartDateTime);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 3) || self.scheduledCompleteDateTime != null) {
            output.encodeNullableSerializableElement(serialDesc, 3, lazyArr[3].getValue(), self.scheduledCompleteDateTime);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 4) || self.completedDateTime != null) {
            output.encodeNullableSerializableElement(serialDesc, 4, lazyArr[4].getValue(), self.completedDateTime);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 5) || self.isComplete) {
            output.encodeBooleanElement(serialDesc, 5, self.isComplete);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 6) || self.isMilestone) {
            output.encodeBooleanElement(serialDesc, 6, self.isMilestone);
        }
    }

    public /* synthetic */ RepairPhase(long j, String str, LocalDateTime localDateTime, LocalDateTime localDateTime2, LocalDateTime localDateTime3, boolean z, boolean z2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(j, str, (i & 4) != 0 ? null : localDateTime, (i & 8) != 0 ? null : localDateTime2, (i & 16) != 0 ? null : localDateTime3, (i & 32) != 0 ? false : z, (i & 64) != 0 ? false : z2);
    }

    public final long getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public final LocalDateTime getOriginalStartDateTime() {
        return this.originalStartDateTime;
    }

    public final LocalDateTime getScheduledCompleteDateTime() {
        return this.scheduledCompleteDateTime;
    }

    public final LocalDateTime getCompletedDateTime() {
        return this.completedDateTime;
    }

    public final boolean isComplete() {
        return this.isComplete;
    }

    public final boolean isMilestone() {
        return this.isMilestone;
    }
}
