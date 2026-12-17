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
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: compiled from: TimecardResponse.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b9\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 g2\u00020\u0001:\u0002fgBË\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u0005\u0012\u0006\u0010\u000b\u001a\u00020\u0007\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u000e\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0015\u0012\u0006\u0010\u0016\u001a\u00020\u0007\u0012\u0006\u0010\u0017\u001a\u00020\u0005\u0012\u0006\u0010\u0018\u001a\u00020\u0007\u0012\u0006\u0010\u0019\u001a\u00020\u0005\u0012\u0006\u0010\u001a\u001a\u00020\u001b\u0012\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d\u0012\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020 0\u001d¢\u0006\u0004\b!\u0010\"Bã\u0001\b\u0010\u0012\u0006\u0010#\u001a\u00020\u0005\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\n\u001a\u00020\u0005\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\u0017\u001a\u00020\u0005\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\u0019\u001a\u00020\u0005\u0012\u0006\u0010\u001a\u001a\u00020\u001b\u0012\u000e\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u001d\u0012\u000e\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020 \u0018\u00010\u001d\u0012\b\u0010$\u001a\u0004\u0018\u00010%¢\u0006\u0004\b!\u0010&J\t\u0010D\u001a\u00020\u0003HÆ\u0003J\t\u0010E\u001a\u00020\u0005HÆ\u0003J\t\u0010F\u001a\u00020\u0007HÆ\u0003J\t\u0010G\u001a\u00020\tHÆ\u0003J\t\u0010H\u001a\u00020\u0005HÆ\u0003J\t\u0010I\u001a\u00020\u0007HÆ\u0003J\u000b\u0010J\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u0010\u0010K\u001a\u0004\u0018\u00010\u000eHÆ\u0003¢\u0006\u0002\u00103J\u0010\u0010L\u001a\u0004\u0018\u00010\u000eHÆ\u0003¢\u0006\u0002\u00103J\u0010\u0010M\u001a\u0004\u0018\u00010\u000eHÆ\u0003¢\u0006\u0002\u00103J\u0010\u0010N\u001a\u0004\u0018\u00010\u000eHÆ\u0003¢\u0006\u0002\u00103J\t\u0010O\u001a\u00020\u0013HÆ\u0003J\u000b\u0010P\u001a\u0004\u0018\u00010\u0015HÆ\u0003J\t\u0010Q\u001a\u00020\u0007HÆ\u0003J\t\u0010R\u001a\u00020\u0005HÆ\u0003J\t\u0010S\u001a\u00020\u0007HÆ\u0003J\t\u0010T\u001a\u00020\u0005HÆ\u0003J\t\u0010U\u001a\u00020\u001bHÆ\u0003J\u000f\u0010V\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001dHÆ\u0003J\u000f\u0010W\u001a\b\u0012\u0004\u0012\u00020 0\u001dHÆ\u0003Jî\u0001\u0010X\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u00052\b\b\u0002\u0010\u000b\u001a\u00020\u00072\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u000e2\b\b\u0002\u0010\u0012\u001a\u00020\u00132\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00152\b\b\u0002\u0010\u0016\u001a\u00020\u00072\b\b\u0002\u0010\u0017\u001a\u00020\u00052\b\b\u0002\u0010\u0018\u001a\u00020\u00072\b\b\u0002\u0010\u0019\u001a\u00020\u00052\b\b\u0002\u0010\u001a\u001a\u00020\u001b2\u000e\b\u0002\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d2\u000e\b\u0002\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020 0\u001dHÆ\u0001¢\u0006\u0002\u0010YJ\u0014\u0010Z\u001a\u00020\u001b2\b\u0010[\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\\\u001a\u00020\u0005HÖ\u0081\u0004J\n\u0010]\u001a\u00020\u0007HÖ\u0081\u0004J%\u0010^\u001a\u00020_2\u0006\u0010`\u001a\u00020\u00002\u0006\u0010a\u001a\u00020b2\u0006\u0010c\u001a\u00020dH\u0001¢\u0006\u0002\beR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b+\u0010,R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b-\u0010.R\u0011\u0010\n\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b/\u0010*R\u0011\u0010\u000b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b0\u0010,R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b1\u0010,R\u0015\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\n\n\u0002\u00104\u001a\u0004\b2\u00103R\u0015\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\n\n\u0002\u00104\u001a\u0004\b5\u00103R\u0015\u0010\u0010\u001a\u0004\u0018\u00010\u000e¢\u0006\n\n\u0002\u00104\u001a\u0004\b6\u00103R\u0015\u0010\u0011\u001a\u0004\u0018\u00010\u000e¢\u0006\n\n\u0002\u00104\u001a\u0004\b7\u00103R\u0011\u0010\u0012\u001a\u00020\u0013¢\u0006\b\n\u0000\u001a\u0004\b8\u00109R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0015¢\u0006\b\n\u0000\u001a\u0004\b:\u0010;R\u0011\u0010\u0016\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b<\u0010,R\u0011\u0010\u0017\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b=\u0010*R\u0011\u0010\u0018\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b>\u0010,R\u0011\u0010\u0019\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b?\u0010*R\u0011\u0010\u001a\u001a\u00020\u001b¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010@R\u0017\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d¢\u0006\b\n\u0000\u001a\u0004\bA\u0010BR\u0017\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020 0\u001d¢\u0006\b\n\u0000\u001a\u0004\bC\u0010B¨\u0006h"}, d2 = {"Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/TimecardResponse;", "", "timecardId", "", "workerId", "", "workerName", "", "workerWageType", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/WagePayType;", "repairFacilityId", "clockInDateTime", "clockOutDateTime", "totalHours", "", "workedHours", "paidBreakHours", "unpaidBreakHours", "timecardPunchStatus", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/PunchStatus;", "timecardPayStatus", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/PayStatus;", "createdDateTime", "createdByUserId", "modifiedDateTime", "modifiedByUserId", "isVoided", "", "timecardPunches", "", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/TimecardPunch;", "alerts", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/TimecardAlert;", "<init>", "(JILjava/lang/String;Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/WagePayType;ILjava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/PunchStatus;Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/PayStatus;Ljava/lang/String;ILjava/lang/String;IZLjava/util/List;Ljava/util/List;)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(IJILjava/lang/String;Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/WagePayType;ILjava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/PunchStatus;Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/PayStatus;Ljava/lang/String;ILjava/lang/String;IZLjava/util/List;Ljava/util/List;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getTimecardId", "()J", "getWorkerId", "()I", "getWorkerName", "()Ljava/lang/String;", "getWorkerWageType", "()Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/WagePayType;", "getRepairFacilityId", "getClockInDateTime", "getClockOutDateTime", "getTotalHours", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getWorkedHours", "getPaidBreakHours", "getUnpaidBreakHours", "getTimecardPunchStatus", "()Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/PunchStatus;", "getTimecardPayStatus", "()Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/PayStatus;", "getCreatedDateTime", "getCreatedByUserId", "getModifiedDateTime", "getModifiedByUserId", "()Z", "getTimecardPunches", "()Ljava/util/List;", "getAlerts", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "copy", "(JILjava/lang/String;Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/WagePayType;ILjava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/PunchStatus;Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/PayStatus;Ljava/lang/String;ILjava/lang/String;IZLjava/util/List;Ljava/util/List;)Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/TimecardResponse;", "equals", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$timemanagement", "$serializer", "Companion", "timemanagement"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public final /* data */ class TimecardResponse {
    private final List<TimecardAlert> alerts;
    private final String clockInDateTime;
    private final String clockOutDateTime;
    private final int createdByUserId;
    private final String createdDateTime;
    private final boolean isVoided;
    private final int modifiedByUserId;
    private final String modifiedDateTime;
    private final Double paidBreakHours;
    private final int repairFacilityId;
    private final long timecardId;
    private final PayStatus timecardPayStatus;
    private final PunchStatus timecardPunchStatus;
    private final List<TimecardPunch> timecardPunches;
    private final Double totalHours;
    private final Double unpaidBreakHours;
    private final Double workedHours;
    private final int workerId;
    private final String workerName;
    private final WagePayType workerWageType;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {null, null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.timemanagement.timecards.domainObjects.TimecardResponse$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return TimecardResponse._childSerializers$_anonymous_();
        }
    }), null, null, null, null, null, null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.timemanagement.timecards.domainObjects.TimecardResponse$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return TimecardResponse._childSerializers$_anonymous_$0();
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.timemanagement.timecards.domainObjects.TimecardResponse$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return TimecardResponse._childSerializers$_anonymous_$1();
        }
    }), null, null, null, null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.timemanagement.timecards.domainObjects.TimecardResponse$$ExternalSyntheticLambda3
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return TimecardResponse._childSerializers$_anonymous_$2();
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.timemanagement.timecards.domainObjects.TimecardResponse$$ExternalSyntheticLambda4
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return TimecardResponse._childSerializers$_anonymous_$3();
        }
    })};

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return WagePayType.INSTANCE.serializer();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$0() {
        return PunchStatus.INSTANCE.serializer();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$1() {
        return PayStatus.INSTANCE.serializer();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$2() {
        return new ArrayListSerializer(TimecardPunch$$serializer.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$3() {
        return new ArrayListSerializer(TimecardAlert.INSTANCE.serializer());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TimecardResponse copy$default(TimecardResponse timecardResponse, long j, int i, String str, WagePayType wagePayType, int i2, String str2, String str3, Double d, Double d2, Double d3, Double d4, PunchStatus punchStatus, PayStatus payStatus, String str4, int i3, String str5, int i4, boolean z, List list, List list2, int i5, Object obj) {
        List list3;
        List list4;
        long j2 = (i5 & 1) != 0 ? timecardResponse.timecardId : j;
        int i6 = (i5 & 2) != 0 ? timecardResponse.workerId : i;
        String str6 = (i5 & 4) != 0 ? timecardResponse.workerName : str;
        WagePayType wagePayType2 = (i5 & 8) != 0 ? timecardResponse.workerWageType : wagePayType;
        int i7 = (i5 & 16) != 0 ? timecardResponse.repairFacilityId : i2;
        String str7 = (i5 & 32) != 0 ? timecardResponse.clockInDateTime : str2;
        String str8 = (i5 & 64) != 0 ? timecardResponse.clockOutDateTime : str3;
        Double d5 = (i5 & 128) != 0 ? timecardResponse.totalHours : d;
        Double d6 = (i5 & 256) != 0 ? timecardResponse.workedHours : d2;
        Double d7 = (i5 & 512) != 0 ? timecardResponse.paidBreakHours : d3;
        Double d8 = (i5 & 1024) != 0 ? timecardResponse.unpaidBreakHours : d4;
        PunchStatus punchStatus2 = (i5 & 2048) != 0 ? timecardResponse.timecardPunchStatus : punchStatus;
        PayStatus payStatus2 = (i5 & 4096) != 0 ? timecardResponse.timecardPayStatus : payStatus;
        long j3 = j2;
        String str9 = (i5 & 8192) != 0 ? timecardResponse.createdDateTime : str4;
        int i8 = (i5 & 16384) != 0 ? timecardResponse.createdByUserId : i3;
        String str10 = (i5 & 32768) != 0 ? timecardResponse.modifiedDateTime : str5;
        int i9 = (i5 & 65536) != 0 ? timecardResponse.modifiedByUserId : i4;
        boolean z2 = (i5 & 131072) != 0 ? timecardResponse.isVoided : z;
        List list5 = (i5 & 262144) != 0 ? timecardResponse.timecardPunches : list;
        if ((i5 & 524288) != 0) {
            list4 = list5;
            list3 = timecardResponse.alerts;
        } else {
            list3 = list2;
            list4 = list5;
        }
        return timecardResponse.copy(j3, i6, str6, wagePayType2, i7, str7, str8, d5, d6, d7, d8, punchStatus2, payStatus2, str9, i8, str10, i9, z2, list4, list3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getTimecardId() {
        return this.timecardId;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final Double getPaidBreakHours() {
        return this.paidBreakHours;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final Double getUnpaidBreakHours() {
        return this.unpaidBreakHours;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final PunchStatus getTimecardPunchStatus() {
        return this.timecardPunchStatus;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final PayStatus getTimecardPayStatus() {
        return this.timecardPayStatus;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getCreatedDateTime() {
        return this.createdDateTime;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final int getCreatedByUserId() {
        return this.createdByUserId;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final String getModifiedDateTime() {
        return this.modifiedDateTime;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final int getModifiedByUserId() {
        return this.modifiedByUserId;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final boolean getIsVoided() {
        return this.isVoided;
    }

    public final List<TimecardPunch> component19() {
        return this.timecardPunches;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getWorkerId() {
        return this.workerId;
    }

    public final List<TimecardAlert> component20() {
        return this.alerts;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getWorkerName() {
        return this.workerName;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final WagePayType getWorkerWageType() {
        return this.workerWageType;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getRepairFacilityId() {
        return this.repairFacilityId;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getClockInDateTime() {
        return this.clockInDateTime;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getClockOutDateTime() {
        return this.clockOutDateTime;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Double getTotalHours() {
        return this.totalHours;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final Double getWorkedHours() {
        return this.workedHours;
    }

    public final TimecardResponse copy(long timecardId, int workerId, String workerName, WagePayType workerWageType, int repairFacilityId, String clockInDateTime, String clockOutDateTime, Double totalHours, Double workedHours, Double paidBreakHours, Double unpaidBreakHours, PunchStatus timecardPunchStatus, PayStatus timecardPayStatus, String createdDateTime, int createdByUserId, String modifiedDateTime, int modifiedByUserId, boolean isVoided, List<TimecardPunch> timecardPunches, List<? extends TimecardAlert> alerts) {
        Intrinsics.checkNotNullParameter(workerName, "workerName");
        Intrinsics.checkNotNullParameter(workerWageType, "workerWageType");
        Intrinsics.checkNotNullParameter(clockInDateTime, "clockInDateTime");
        Intrinsics.checkNotNullParameter(timecardPunchStatus, "timecardPunchStatus");
        Intrinsics.checkNotNullParameter(createdDateTime, "createdDateTime");
        Intrinsics.checkNotNullParameter(modifiedDateTime, "modifiedDateTime");
        Intrinsics.checkNotNullParameter(timecardPunches, "timecardPunches");
        Intrinsics.checkNotNullParameter(alerts, "alerts");
        return new TimecardResponse(timecardId, workerId, workerName, workerWageType, repairFacilityId, clockInDateTime, clockOutDateTime, totalHours, workedHours, paidBreakHours, unpaidBreakHours, timecardPunchStatus, timecardPayStatus, createdDateTime, createdByUserId, modifiedDateTime, modifiedByUserId, isVoided, timecardPunches, alerts);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TimecardResponse)) {
            return false;
        }
        TimecardResponse timecardResponse = (TimecardResponse) other;
        return this.timecardId == timecardResponse.timecardId && this.workerId == timecardResponse.workerId && Intrinsics.areEqual(this.workerName, timecardResponse.workerName) && this.workerWageType == timecardResponse.workerWageType && this.repairFacilityId == timecardResponse.repairFacilityId && Intrinsics.areEqual(this.clockInDateTime, timecardResponse.clockInDateTime) && Intrinsics.areEqual(this.clockOutDateTime, timecardResponse.clockOutDateTime) && Intrinsics.areEqual((Object) this.totalHours, (Object) timecardResponse.totalHours) && Intrinsics.areEqual((Object) this.workedHours, (Object) timecardResponse.workedHours) && Intrinsics.areEqual((Object) this.paidBreakHours, (Object) timecardResponse.paidBreakHours) && Intrinsics.areEqual((Object) this.unpaidBreakHours, (Object) timecardResponse.unpaidBreakHours) && this.timecardPunchStatus == timecardResponse.timecardPunchStatus && this.timecardPayStatus == timecardResponse.timecardPayStatus && Intrinsics.areEqual(this.createdDateTime, timecardResponse.createdDateTime) && this.createdByUserId == timecardResponse.createdByUserId && Intrinsics.areEqual(this.modifiedDateTime, timecardResponse.modifiedDateTime) && this.modifiedByUserId == timecardResponse.modifiedByUserId && this.isVoided == timecardResponse.isVoided && Intrinsics.areEqual(this.timecardPunches, timecardResponse.timecardPunches) && Intrinsics.areEqual(this.alerts, timecardResponse.alerts);
    }

    public int hashCode() {
        int iHashCode = ((((((((((Long.hashCode(this.timecardId) * 31) + Integer.hashCode(this.workerId)) * 31) + this.workerName.hashCode()) * 31) + this.workerWageType.hashCode()) * 31) + Integer.hashCode(this.repairFacilityId)) * 31) + this.clockInDateTime.hashCode()) * 31;
        String str = this.clockOutDateTime;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Double d = this.totalHours;
        int iHashCode3 = (iHashCode2 + (d == null ? 0 : d.hashCode())) * 31;
        Double d2 = this.workedHours;
        int iHashCode4 = (iHashCode3 + (d2 == null ? 0 : d2.hashCode())) * 31;
        Double d3 = this.paidBreakHours;
        int iHashCode5 = (iHashCode4 + (d3 == null ? 0 : d3.hashCode())) * 31;
        Double d4 = this.unpaidBreakHours;
        int iHashCode6 = (((iHashCode5 + (d4 == null ? 0 : d4.hashCode())) * 31) + this.timecardPunchStatus.hashCode()) * 31;
        PayStatus payStatus = this.timecardPayStatus;
        return ((((((((((((((iHashCode6 + (payStatus != null ? payStatus.hashCode() : 0)) * 31) + this.createdDateTime.hashCode()) * 31) + Integer.hashCode(this.createdByUserId)) * 31) + this.modifiedDateTime.hashCode()) * 31) + Integer.hashCode(this.modifiedByUserId)) * 31) + Boolean.hashCode(this.isVoided)) * 31) + this.timecardPunches.hashCode()) * 31) + this.alerts.hashCode();
    }

    public String toString() {
        return "TimecardResponse(timecardId=" + this.timecardId + ", workerId=" + this.workerId + ", workerName=" + this.workerName + ", workerWageType=" + this.workerWageType + ", repairFacilityId=" + this.repairFacilityId + ", clockInDateTime=" + this.clockInDateTime + ", clockOutDateTime=" + this.clockOutDateTime + ", totalHours=" + this.totalHours + ", workedHours=" + this.workedHours + ", paidBreakHours=" + this.paidBreakHours + ", unpaidBreakHours=" + this.unpaidBreakHours + ", timecardPunchStatus=" + this.timecardPunchStatus + ", timecardPayStatus=" + this.timecardPayStatus + ", createdDateTime=" + this.createdDateTime + ", createdByUserId=" + this.createdByUserId + ", modifiedDateTime=" + this.modifiedDateTime + ", modifiedByUserId=" + this.modifiedByUserId + ", isVoided=" + this.isVoided + ", timecardPunches=" + this.timecardPunches + ", alerts=" + this.alerts + ")";
    }

    /* JADX INFO: compiled from: TimecardResponse.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/TimecardResponse$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/TimecardResponse;", "timemanagement"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<TimecardResponse> serializer() {
            return TimecardResponse$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ TimecardResponse(int i, long j, int i2, String str, WagePayType wagePayType, int i3, String str2, String str3, Double d, Double d2, Double d3, Double d4, PunchStatus punchStatus, PayStatus payStatus, String str4, int i4, String str5, int i5, boolean z, List list, List list2, SerializationConstructorMarker serializationConstructorMarker) {
        if (1042495 != (i & 1042495)) {
            PluginExceptionsKt.throwMissingFieldException(i, 1042495, TimecardResponse$$serializer.INSTANCE.getDescriptor());
        }
        this.timecardId = j;
        this.workerId = i2;
        this.workerName = str;
        this.workerWageType = wagePayType;
        this.repairFacilityId = i3;
        this.clockInDateTime = str2;
        if ((i & 64) == 0) {
            this.clockOutDateTime = null;
        } else {
            this.clockOutDateTime = str3;
        }
        if ((i & 128) == 0) {
            this.totalHours = null;
        } else {
            this.totalHours = d;
        }
        if ((i & 256) == 0) {
            this.workedHours = null;
        } else {
            this.workedHours = d2;
        }
        if ((i & 512) == 0) {
            this.paidBreakHours = null;
        } else {
            this.paidBreakHours = d3;
        }
        if ((i & 1024) == 0) {
            this.unpaidBreakHours = null;
        } else {
            this.unpaidBreakHours = d4;
        }
        this.timecardPunchStatus = punchStatus;
        if ((i & 4096) == 0) {
            this.timecardPayStatus = null;
        } else {
            this.timecardPayStatus = payStatus;
        }
        this.createdDateTime = str4;
        this.createdByUserId = i4;
        this.modifiedDateTime = str5;
        this.modifiedByUserId = i5;
        this.isVoided = z;
        this.timecardPunches = list;
        this.alerts = list2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public TimecardResponse(long j, int i, String workerName, WagePayType workerWageType, int i2, String clockInDateTime, String str, Double d, Double d2, Double d3, Double d4, PunchStatus timecardPunchStatus, PayStatus payStatus, String createdDateTime, int i3, String modifiedDateTime, int i4, boolean z, List<TimecardPunch> timecardPunches, List<? extends TimecardAlert> alerts) {
        Intrinsics.checkNotNullParameter(workerName, "workerName");
        Intrinsics.checkNotNullParameter(workerWageType, "workerWageType");
        Intrinsics.checkNotNullParameter(clockInDateTime, "clockInDateTime");
        Intrinsics.checkNotNullParameter(timecardPunchStatus, "timecardPunchStatus");
        Intrinsics.checkNotNullParameter(createdDateTime, "createdDateTime");
        Intrinsics.checkNotNullParameter(modifiedDateTime, "modifiedDateTime");
        Intrinsics.checkNotNullParameter(timecardPunches, "timecardPunches");
        Intrinsics.checkNotNullParameter(alerts, "alerts");
        this.timecardId = j;
        this.workerId = i;
        this.workerName = workerName;
        this.workerWageType = workerWageType;
        this.repairFacilityId = i2;
        this.clockInDateTime = clockInDateTime;
        this.clockOutDateTime = str;
        this.totalHours = d;
        this.workedHours = d2;
        this.paidBreakHours = d3;
        this.unpaidBreakHours = d4;
        this.timecardPunchStatus = timecardPunchStatus;
        this.timecardPayStatus = payStatus;
        this.createdDateTime = createdDateTime;
        this.createdByUserId = i3;
        this.modifiedDateTime = modifiedDateTime;
        this.modifiedByUserId = i4;
        this.isVoided = z;
        this.timecardPunches = timecardPunches;
        this.alerts = alerts;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$timemanagement(TimecardResponse self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
        output.encodeLongElement(serialDesc, 0, self.timecardId);
        output.encodeIntElement(serialDesc, 1, self.workerId);
        output.encodeStringElement(serialDesc, 2, self.workerName);
        output.encodeSerializableElement(serialDesc, 3, lazyArr[3].getValue(), self.workerWageType);
        output.encodeIntElement(serialDesc, 4, self.repairFacilityId);
        output.encodeStringElement(serialDesc, 5, self.clockInDateTime);
        if (output.shouldEncodeElementDefault(serialDesc, 6) || self.clockOutDateTime != null) {
            output.encodeNullableSerializableElement(serialDesc, 6, StringSerializer.INSTANCE, self.clockOutDateTime);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 7) || self.totalHours != null) {
            output.encodeNullableSerializableElement(serialDesc, 7, DoubleSerializer.INSTANCE, self.totalHours);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 8) || self.workedHours != null) {
            output.encodeNullableSerializableElement(serialDesc, 8, DoubleSerializer.INSTANCE, self.workedHours);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 9) || self.paidBreakHours != null) {
            output.encodeNullableSerializableElement(serialDesc, 9, DoubleSerializer.INSTANCE, self.paidBreakHours);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 10) || self.unpaidBreakHours != null) {
            output.encodeNullableSerializableElement(serialDesc, 10, DoubleSerializer.INSTANCE, self.unpaidBreakHours);
        }
        output.encodeSerializableElement(serialDesc, 11, lazyArr[11].getValue(), self.timecardPunchStatus);
        if (output.shouldEncodeElementDefault(serialDesc, 12) || self.timecardPayStatus != null) {
            output.encodeNullableSerializableElement(serialDesc, 12, lazyArr[12].getValue(), self.timecardPayStatus);
        }
        output.encodeStringElement(serialDesc, 13, self.createdDateTime);
        output.encodeIntElement(serialDesc, 14, self.createdByUserId);
        output.encodeStringElement(serialDesc, 15, self.modifiedDateTime);
        output.encodeIntElement(serialDesc, 16, self.modifiedByUserId);
        output.encodeBooleanElement(serialDesc, 17, self.isVoided);
        output.encodeSerializableElement(serialDesc, 18, lazyArr[18].getValue(), self.timecardPunches);
        output.encodeSerializableElement(serialDesc, 19, lazyArr[19].getValue(), self.alerts);
    }

    public /* synthetic */ TimecardResponse(long j, int i, String str, WagePayType wagePayType, int i2, String str2, String str3, Double d, Double d2, Double d3, Double d4, PunchStatus punchStatus, PayStatus payStatus, String str4, int i3, String str5, int i4, boolean z, List list, List list2, int i5, DefaultConstructorMarker defaultConstructorMarker) {
        this(j, i, str, wagePayType, i2, str2, (i5 & 64) != 0 ? null : str3, (i5 & 128) != 0 ? null : d, (i5 & 256) != 0 ? null : d2, (i5 & 512) != 0 ? null : d3, (i5 & 1024) != 0 ? null : d4, punchStatus, (i5 & 4096) != 0 ? null : payStatus, str4, i3, str5, i4, z, list, list2);
    }

    public final long getTimecardId() {
        return this.timecardId;
    }

    public final int getWorkerId() {
        return this.workerId;
    }

    public final String getWorkerName() {
        return this.workerName;
    }

    public final WagePayType getWorkerWageType() {
        return this.workerWageType;
    }

    public final int getRepairFacilityId() {
        return this.repairFacilityId;
    }

    public final String getClockInDateTime() {
        return this.clockInDateTime;
    }

    public final String getClockOutDateTime() {
        return this.clockOutDateTime;
    }

    public final Double getTotalHours() {
        return this.totalHours;
    }

    public final Double getWorkedHours() {
        return this.workedHours;
    }

    public final Double getPaidBreakHours() {
        return this.paidBreakHours;
    }

    public final Double getUnpaidBreakHours() {
        return this.unpaidBreakHours;
    }

    public final PunchStatus getTimecardPunchStatus() {
        return this.timecardPunchStatus;
    }

    public final PayStatus getTimecardPayStatus() {
        return this.timecardPayStatus;
    }

    public final String getCreatedDateTime() {
        return this.createdDateTime;
    }

    public final int getCreatedByUserId() {
        return this.createdByUserId;
    }

    public final String getModifiedDateTime() {
        return this.modifiedDateTime;
    }

    public final int getModifiedByUserId() {
        return this.modifiedByUserId;
    }

    public final boolean isVoided() {
        return this.isVoided;
    }

    public final List<TimecardPunch> getTimecardPunches() {
        return this.timecardPunches;
    }

    public final List<TimecardAlert> getAlerts() {
        return this.alerts;
    }
}
