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
import kotlinx.serialization.internal.LongSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: compiled from: PunchInCommand.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b&\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 O2\u00020\u0001:\u0002NOB\u0097\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f\u0012\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00120\u000f\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0015\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\b\u0017\u0010\u0018B\u009f\u0001\b\u0010\u0012\u0006\u0010\u0019\u001a\u00020\u0005\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r\u0012\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000f\u0012\u000e\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u000f\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u001b¢\u0006\u0004\b\u0017\u0010\u001cJ\u0010\u00103\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u001eJ\u0010\u00104\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010!J\u0010\u00105\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010!J\t\u00106\u001a\u00020\bHÆ\u0003J\u000b\u00107\u001a\u0004\u0018\u00010\nHÆ\u0003J\u0010\u00108\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u001eJ\u000b\u00109\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000f\u0010:\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fHÆ\u0003J\u000f\u0010;\u001a\b\u0012\u0004\u0012\u00020\u00120\u000fHÆ\u0003J\u000b\u0010<\u001a\u0004\u0018\u00010\bHÆ\u0003J\u0010\u0010=\u001a\u0004\u0018\u00010\u0015HÆ\u0003¢\u0006\u0002\u00100J\u0010\u0010>\u001a\u0004\u0018\u00010\u0015HÆ\u0003¢\u0006\u0002\u00100J¤\u0001\u0010?\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00120\u000f2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00152\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0015HÆ\u0001¢\u0006\u0002\u0010@J\u0014\u0010A\u001a\u00020B2\b\u0010C\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010D\u001a\u00020\u0005HÖ\u0081\u0004J\n\u0010E\u001a\u00020\bHÖ\u0081\u0004J%\u0010F\u001a\u00020G2\u0006\u0010H\u001a\u00020\u00002\u0006\u0010I\u001a\u00020J2\u0006\u0010K\u001a\u00020LH\u0001¢\u0006\u0002\bMR\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u001f\u001a\u0004\b\u001d\u0010\u001eR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\"\u001a\u0004\b \u0010!R\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\"\u001a\u0004\b#\u0010!R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0015\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u001f\u001a\u0004\b(\u0010\u001eR\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*R\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f¢\u0006\b\n\u0000\u001a\u0004\b+\u0010,R\u0017\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00120\u000f¢\u0006\b\n\u0000\u001a\u0004\b-\u0010,R\u0013\u0010\u0013\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b.\u0010%R\u0015\u0010\u0014\u001a\u0004\u0018\u00010\u0015¢\u0006\n\n\u0002\u00101\u001a\u0004\b/\u00100R\u0015\u0010\u0016\u001a\u0004\u0018\u00010\u0015¢\u0006\n\n\u0002\u00101\u001a\u0004\b2\u00100¨\u0006P"}, d2 = {"Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/PunchInCommand;", "", "timecardId", "", "workerId", "", "repairFacilityId", "punchInDateTime", "", "timecardPunchTypeId", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/PunchType;", "categorySettingId", "timecardPunchSourceId", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/PunchSource;", "teams", "", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/TimecardPunchTeam;", "repairOrders", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/TimecardPunchRepairOrder;", "notes", "latitude", "", "longitude", "<init>", "(Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/PunchType;Ljava/lang/Long;Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/PunchSource;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Double;)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/Long;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/PunchType;Ljava/lang/Long;Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/PunchSource;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Double;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getTimecardId", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getWorkerId", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getRepairFacilityId", "getPunchInDateTime", "()Ljava/lang/String;", "getTimecardPunchTypeId", "()Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/PunchType;", "getCategorySettingId", "getTimecardPunchSourceId", "()Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/PunchSource;", "getTeams", "()Ljava/util/List;", "getRepairOrders", "getNotes", "getLatitude", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getLongitude", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "copy", "(Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/PunchType;Ljava/lang/Long;Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/PunchSource;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Double;)Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/PunchInCommand;", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$timemanagement", "$serializer", "Companion", "timemanagement"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public final /* data */ class PunchInCommand {
    private final Long categorySettingId;
    private final Double latitude;
    private final Double longitude;
    private final String notes;
    private final String punchInDateTime;
    private final Integer repairFacilityId;
    private final List<TimecardPunchRepairOrder> repairOrders;
    private final List<TimecardPunchTeam> teams;
    private final Long timecardId;
    private final PunchSource timecardPunchSourceId;
    private final PunchType timecardPunchTypeId;
    private final Integer workerId;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {null, null, null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.timemanagement.timecards.domainObjects.PunchInCommand$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return PunchInCommand._childSerializers$_anonymous_();
        }
    }), null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.timemanagement.timecards.domainObjects.PunchInCommand$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return PunchInCommand._childSerializers$_anonymous_$0();
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.timemanagement.timecards.domainObjects.PunchInCommand$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return PunchInCommand._childSerializers$_anonymous_$1();
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.timemanagement.timecards.domainObjects.PunchInCommand$$ExternalSyntheticLambda3
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return PunchInCommand._childSerializers$_anonymous_$2();
        }
    }), null, null, null};

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return PunchType.INSTANCE.serializer();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$0() {
        return PunchSource.INSTANCE.serializer();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$1() {
        return new ArrayListSerializer(TimecardPunchTeam$$serializer.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$2() {
        return new ArrayListSerializer(TimecardPunchRepairOrder$$serializer.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PunchInCommand copy$default(PunchInCommand punchInCommand, Long l, Integer num, Integer num2, String str, PunchType punchType, Long l2, PunchSource punchSource, List list, List list2, String str2, Double d, Double d2, int i, Object obj) {
        if ((i & 1) != 0) {
            l = punchInCommand.timecardId;
        }
        if ((i & 2) != 0) {
            num = punchInCommand.workerId;
        }
        if ((i & 4) != 0) {
            num2 = punchInCommand.repairFacilityId;
        }
        if ((i & 8) != 0) {
            str = punchInCommand.punchInDateTime;
        }
        if ((i & 16) != 0) {
            punchType = punchInCommand.timecardPunchTypeId;
        }
        if ((i & 32) != 0) {
            l2 = punchInCommand.categorySettingId;
        }
        if ((i & 64) != 0) {
            punchSource = punchInCommand.timecardPunchSourceId;
        }
        if ((i & 128) != 0) {
            list = punchInCommand.teams;
        }
        if ((i & 256) != 0) {
            list2 = punchInCommand.repairOrders;
        }
        if ((i & 512) != 0) {
            str2 = punchInCommand.notes;
        }
        if ((i & 1024) != 0) {
            d = punchInCommand.latitude;
        }
        if ((i & 2048) != 0) {
            d2 = punchInCommand.longitude;
        }
        Double d3 = d;
        Double d4 = d2;
        List list3 = list2;
        String str3 = str2;
        PunchSource punchSource2 = punchSource;
        List list4 = list;
        PunchType punchType2 = punchType;
        Long l3 = l2;
        return punchInCommand.copy(l, num, num2, str, punchType2, l3, punchSource2, list4, list3, str3, d3, d4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Long getTimecardId() {
        return this.timecardId;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getNotes() {
        return this.notes;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final Double getLatitude() {
        return this.latitude;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final Double getLongitude() {
        return this.longitude;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Integer getWorkerId() {
        return this.workerId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Integer getRepairFacilityId() {
        return this.repairFacilityId;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getPunchInDateTime() {
        return this.punchInDateTime;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final PunchType getTimecardPunchTypeId() {
        return this.timecardPunchTypeId;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Long getCategorySettingId() {
        return this.categorySettingId;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final PunchSource getTimecardPunchSourceId() {
        return this.timecardPunchSourceId;
    }

    public final List<TimecardPunchTeam> component8() {
        return this.teams;
    }

    public final List<TimecardPunchRepairOrder> component9() {
        return this.repairOrders;
    }

    public final PunchInCommand copy(Long timecardId, Integer workerId, Integer repairFacilityId, String punchInDateTime, PunchType timecardPunchTypeId, Long categorySettingId, PunchSource timecardPunchSourceId, List<TimecardPunchTeam> teams, List<TimecardPunchRepairOrder> repairOrders, String notes, Double latitude, Double longitude) {
        Intrinsics.checkNotNullParameter(punchInDateTime, "punchInDateTime");
        Intrinsics.checkNotNullParameter(teams, "teams");
        Intrinsics.checkNotNullParameter(repairOrders, "repairOrders");
        return new PunchInCommand(timecardId, workerId, repairFacilityId, punchInDateTime, timecardPunchTypeId, categorySettingId, timecardPunchSourceId, teams, repairOrders, notes, latitude, longitude);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PunchInCommand)) {
            return false;
        }
        PunchInCommand punchInCommand = (PunchInCommand) other;
        return Intrinsics.areEqual(this.timecardId, punchInCommand.timecardId) && Intrinsics.areEqual(this.workerId, punchInCommand.workerId) && Intrinsics.areEqual(this.repairFacilityId, punchInCommand.repairFacilityId) && Intrinsics.areEqual(this.punchInDateTime, punchInCommand.punchInDateTime) && this.timecardPunchTypeId == punchInCommand.timecardPunchTypeId && Intrinsics.areEqual(this.categorySettingId, punchInCommand.categorySettingId) && this.timecardPunchSourceId == punchInCommand.timecardPunchSourceId && Intrinsics.areEqual(this.teams, punchInCommand.teams) && Intrinsics.areEqual(this.repairOrders, punchInCommand.repairOrders) && Intrinsics.areEqual(this.notes, punchInCommand.notes) && Intrinsics.areEqual((Object) this.latitude, (Object) punchInCommand.latitude) && Intrinsics.areEqual((Object) this.longitude, (Object) punchInCommand.longitude);
    }

    public int hashCode() {
        Long l = this.timecardId;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        Integer num = this.workerId;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.repairFacilityId;
        int iHashCode3 = (((iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31) + this.punchInDateTime.hashCode()) * 31;
        PunchType punchType = this.timecardPunchTypeId;
        int iHashCode4 = (iHashCode3 + (punchType == null ? 0 : punchType.hashCode())) * 31;
        Long l2 = this.categorySettingId;
        int iHashCode5 = (iHashCode4 + (l2 == null ? 0 : l2.hashCode())) * 31;
        PunchSource punchSource = this.timecardPunchSourceId;
        int iHashCode6 = (((((iHashCode5 + (punchSource == null ? 0 : punchSource.hashCode())) * 31) + this.teams.hashCode()) * 31) + this.repairOrders.hashCode()) * 31;
        String str = this.notes;
        int iHashCode7 = (iHashCode6 + (str == null ? 0 : str.hashCode())) * 31;
        Double d = this.latitude;
        int iHashCode8 = (iHashCode7 + (d == null ? 0 : d.hashCode())) * 31;
        Double d2 = this.longitude;
        return iHashCode8 + (d2 != null ? d2.hashCode() : 0);
    }

    public String toString() {
        return "PunchInCommand(timecardId=" + this.timecardId + ", workerId=" + this.workerId + ", repairFacilityId=" + this.repairFacilityId + ", punchInDateTime=" + this.punchInDateTime + ", timecardPunchTypeId=" + this.timecardPunchTypeId + ", categorySettingId=" + this.categorySettingId + ", timecardPunchSourceId=" + this.timecardPunchSourceId + ", teams=" + this.teams + ", repairOrders=" + this.repairOrders + ", notes=" + this.notes + ", latitude=" + this.latitude + ", longitude=" + this.longitude + ")";
    }

    /* JADX INFO: compiled from: PunchInCommand.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/PunchInCommand$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/PunchInCommand;", "timemanagement"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<PunchInCommand> serializer() {
            return PunchInCommand$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ PunchInCommand(int i, Long l, Integer num, Integer num2, String str, PunchType punchType, Long l2, PunchSource punchSource, List list, List list2, String str2, Double d, Double d2, SerializationConstructorMarker serializationConstructorMarker) {
        if (392 != (i & 392)) {
            PluginExceptionsKt.throwMissingFieldException(i, 392, PunchInCommand$$serializer.INSTANCE.getDescriptor());
        }
        if ((i & 1) == 0) {
            this.timecardId = null;
        } else {
            this.timecardId = l;
        }
        if ((i & 2) == 0) {
            this.workerId = null;
        } else {
            this.workerId = num;
        }
        if ((i & 4) == 0) {
            this.repairFacilityId = null;
        } else {
            this.repairFacilityId = num2;
        }
        this.punchInDateTime = str;
        if ((i & 16) == 0) {
            this.timecardPunchTypeId = null;
        } else {
            this.timecardPunchTypeId = punchType;
        }
        if ((i & 32) == 0) {
            this.categorySettingId = null;
        } else {
            this.categorySettingId = l2;
        }
        if ((i & 64) == 0) {
            this.timecardPunchSourceId = null;
        } else {
            this.timecardPunchSourceId = punchSource;
        }
        this.teams = list;
        this.repairOrders = list2;
        if ((i & 512) == 0) {
            this.notes = null;
        } else {
            this.notes = str2;
        }
        if ((i & 1024) == 0) {
            this.latitude = null;
        } else {
            this.latitude = d;
        }
        if ((i & 2048) == 0) {
            this.longitude = null;
        } else {
            this.longitude = d2;
        }
    }

    public PunchInCommand(Long l, Integer num, Integer num2, String punchInDateTime, PunchType punchType, Long l2, PunchSource punchSource, List<TimecardPunchTeam> teams, List<TimecardPunchRepairOrder> repairOrders, String str, Double d, Double d2) {
        Intrinsics.checkNotNullParameter(punchInDateTime, "punchInDateTime");
        Intrinsics.checkNotNullParameter(teams, "teams");
        Intrinsics.checkNotNullParameter(repairOrders, "repairOrders");
        this.timecardId = l;
        this.workerId = num;
        this.repairFacilityId = num2;
        this.punchInDateTime = punchInDateTime;
        this.timecardPunchTypeId = punchType;
        this.categorySettingId = l2;
        this.timecardPunchSourceId = punchSource;
        this.teams = teams;
        this.repairOrders = repairOrders;
        this.notes = str;
        this.latitude = d;
        this.longitude = d2;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$timemanagement(PunchInCommand self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
        if (output.shouldEncodeElementDefault(serialDesc, 0) || self.timecardId != null) {
            output.encodeNullableSerializableElement(serialDesc, 0, LongSerializer.INSTANCE, self.timecardId);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 1) || self.workerId != null) {
            output.encodeNullableSerializableElement(serialDesc, 1, IntSerializer.INSTANCE, self.workerId);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 2) || self.repairFacilityId != null) {
            output.encodeNullableSerializableElement(serialDesc, 2, IntSerializer.INSTANCE, self.repairFacilityId);
        }
        output.encodeStringElement(serialDesc, 3, self.punchInDateTime);
        if (output.shouldEncodeElementDefault(serialDesc, 4) || self.timecardPunchTypeId != null) {
            output.encodeNullableSerializableElement(serialDesc, 4, lazyArr[4].getValue(), self.timecardPunchTypeId);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 5) || self.categorySettingId != null) {
            output.encodeNullableSerializableElement(serialDesc, 5, LongSerializer.INSTANCE, self.categorySettingId);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 6) || self.timecardPunchSourceId != null) {
            output.encodeNullableSerializableElement(serialDesc, 6, lazyArr[6].getValue(), self.timecardPunchSourceId);
        }
        output.encodeSerializableElement(serialDesc, 7, lazyArr[7].getValue(), self.teams);
        output.encodeSerializableElement(serialDesc, 8, lazyArr[8].getValue(), self.repairOrders);
        if (output.shouldEncodeElementDefault(serialDesc, 9) || self.notes != null) {
            output.encodeNullableSerializableElement(serialDesc, 9, StringSerializer.INSTANCE, self.notes);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 10) || self.latitude != null) {
            output.encodeNullableSerializableElement(serialDesc, 10, DoubleSerializer.INSTANCE, self.latitude);
        }
        if (!output.shouldEncodeElementDefault(serialDesc, 11) && self.longitude == null) {
            return;
        }
        output.encodeNullableSerializableElement(serialDesc, 11, DoubleSerializer.INSTANCE, self.longitude);
    }

    public /* synthetic */ PunchInCommand(Long l, Integer num, Integer num2, String str, PunchType punchType, Long l2, PunchSource punchSource, List list, List list2, String str2, Double d, Double d2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : l, (i & 2) != 0 ? null : num, (i & 4) != 0 ? null : num2, str, (i & 16) != 0 ? null : punchType, (i & 32) != 0 ? null : l2, (i & 64) != 0 ? null : punchSource, list, list2, (i & 512) != 0 ? null : str2, (i & 1024) != 0 ? null : d, (i & 2048) != 0 ? null : d2);
    }

    public final Long getTimecardId() {
        return this.timecardId;
    }

    public final Integer getWorkerId() {
        return this.workerId;
    }

    public final Integer getRepairFacilityId() {
        return this.repairFacilityId;
    }

    public final String getPunchInDateTime() {
        return this.punchInDateTime;
    }

    public final PunchType getTimecardPunchTypeId() {
        return this.timecardPunchTypeId;
    }

    public final Long getCategorySettingId() {
        return this.categorySettingId;
    }

    public final PunchSource getTimecardPunchSourceId() {
        return this.timecardPunchSourceId;
    }

    public final List<TimecardPunchTeam> getTeams() {
        return this.teams;
    }

    public final List<TimecardPunchRepairOrder> getRepairOrders() {
        return this.repairOrders;
    }

    public final String getNotes() {
        return this.notes;
    }

    public final Double getLatitude() {
        return this.latitude;
    }

    public final Double getLongitude() {
        return this.longitude;
    }
}
