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
import kotlinx.serialization.internal.LongSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: compiled from: TimecardResponse.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\bC\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 w2\u00020\u0001:\u0002vwB\u0081\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\u0006\u0010\u0011\u001a\u00020\u0012\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0005\u0012\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017\u0012\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0017\u0012\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001c0\u0017\u0012\u0006\u0010\u001d\u001a\u00020\u0005\u0012\u0006\u0010\u001e\u001a\u00020\u001f\u0012\u0006\u0010 \u001a\u00020\u0005\u0012\u0006\u0010!\u001a\u00020\u001f\u0012\u0006\u0010\"\u001a\u00020#\u0012\u0006\u0010$\u001a\u00020#\u0012\n\b\u0002\u0010%\u001a\u0004\u0018\u00010&¢\u0006\u0004\b'\u0010(B\u0093\u0002\b\u0010\u0012\u0006\u0010)\u001a\u00020\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0005\u0012\u000e\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u0017\u0012\u000e\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u0017\u0012\u000e\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u001c\u0018\u00010\u0017\u0012\b\u0010\u001d\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u001e\u001a\u00020\u001f\u0012\b\u0010 \u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010!\u001a\u00020\u001f\u0012\u0006\u0010\"\u001a\u00020#\u0012\u0006\u0010$\u001a\u00020#\u0012\b\u0010%\u001a\u0004\u0018\u00010&\u0012\b\u0010*\u001a\u0004\u0018\u00010+¢\u0006\u0004\b'\u0010,J\t\u0010P\u001a\u00020\u0003HÆ\u0003J\t\u0010Q\u001a\u00020\u0005HÆ\u0003J\u000b\u0010R\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010S\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u00103J\u0010\u0010T\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u00103J\u0010\u0010U\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u00107J\t\u0010V\u001a\u00020\fHÆ\u0003J\u0010\u0010W\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u00103J\u000b\u0010X\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010Y\u001a\u00020\u0010HÆ\u0003J\t\u0010Z\u001a\u00020\u0012HÆ\u0003J\u000b\u0010[\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\\\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010]\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000f\u0010^\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017HÆ\u0003J\u000f\u0010_\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0017HÆ\u0003J\u000f\u0010`\u001a\b\u0012\u0004\u0012\u00020\u001c0\u0017HÆ\u0003J\t\u0010a\u001a\u00020\u0005HÆ\u0003J\t\u0010b\u001a\u00020\u001fHÆ\u0003J\t\u0010c\u001a\u00020\u0005HÆ\u0003J\t\u0010d\u001a\u00020\u001fHÆ\u0003J\t\u0010e\u001a\u00020#HÆ\u0003J\t\u0010f\u001a\u00020#HÆ\u0003J\u000b\u0010g\u001a\u0004\u0018\u00010&HÆ\u0003J¤\u0002\u0010h\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u00122\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00052\u000e\b\u0002\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00180\u00172\u000e\b\u0002\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00172\u000e\b\u0002\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001c0\u00172\b\b\u0002\u0010\u001d\u001a\u00020\u00052\b\b\u0002\u0010\u001e\u001a\u00020\u001f2\b\b\u0002\u0010 \u001a\u00020\u00052\b\b\u0002\u0010!\u001a\u00020\u001f2\b\b\u0002\u0010\"\u001a\u00020#2\b\b\u0002\u0010$\u001a\u00020#2\n\b\u0002\u0010%\u001a\u0004\u0018\u00010&HÆ\u0001¢\u0006\u0002\u0010iJ\u0014\u0010j\u001a\u00020#2\b\u0010k\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010l\u001a\u00020\u001fHÖ\u0081\u0004J\n\u0010m\u001a\u00020\u0005HÖ\u0081\u0004J%\u0010n\u001a\u00020o2\u0006\u0010p\u001a\u00020\u00002\u0006\u0010q\u001a\u00020r2\u0006\u0010s\u001a\u00020tH\u0001¢\u0006\u0002\buR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b-\u0010.R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b/\u00100R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b1\u00100R\u0015\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u00104\u001a\u0004\b2\u00103R\u0015\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u00104\u001a\u0004\b5\u00103R\u0015\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\n\n\u0002\u00108\u001a\u0004\b6\u00107R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b9\u0010:R\u0015\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u00104\u001a\u0004\b;\u00103R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b<\u00100R\u0011\u0010\u000f\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b=\u0010>R\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b?\u0010@R\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\bA\u00100R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\bB\u00100R\u0013\u0010\u0015\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\bC\u00100R\u0017\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017¢\u0006\b\n\u0000\u001a\u0004\bD\u0010ER\u0017\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0017¢\u0006\b\n\u0000\u001a\u0004\bF\u0010ER\u0017\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001c0\u0017¢\u0006\b\n\u0000\u001a\u0004\bG\u0010ER\u0011\u0010\u001d\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\bH\u00100R\u0011\u0010\u001e\u001a\u00020\u001f¢\u0006\b\n\u0000\u001a\u0004\bI\u0010JR\u0011\u0010 \u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\bK\u00100R\u0011\u0010!\u001a\u00020\u001f¢\u0006\b\n\u0000\u001a\u0004\bL\u0010JR\u0011\u0010\"\u001a\u00020#¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010MR\u0011\u0010$\u001a\u00020#¢\u0006\b\n\u0000\u001a\u0004\b$\u0010MR\u0013\u0010%\u001a\u0004\u0018\u00010&¢\u0006\b\n\u0000\u001a\u0004\bN\u0010O¨\u0006x"}, d2 = {"Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/TimecardPunch;", "", "timecardPunchId", "", "punchInDateTime", "", "punchOutDateTime", "durationSeconds", "breakAllowedDurationSeconds", "hours", "", "timecardPunchType", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/PunchType;", "allocatedToSettingId", "allocatedToSettingName", "timecardPunchSource", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/PunchSource;", "paidType", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/PayStatus;", "punchInNote", "punchOutNote", "managerNote", "alerts", "", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/TimecardAlert;", "repairOrders", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/TimecardResponseRepairOrder;", "teams", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/TimecardResponseTeam;", "createdDateTime", "createdByUserId", "", "modifiedDateTime", "modifiedByUserId", "isRevised", "", "isVoided", "voidReason", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/PunchVoidReasonType;", "<init>", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Double;Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/PunchType;Ljava/lang/Long;Ljava/lang/String;Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/PunchSource;Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/PayStatus;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/String;ILjava/lang/String;IZZLcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/PunchVoidReasonType;)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(IJLjava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Double;Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/PunchType;Ljava/lang/Long;Ljava/lang/String;Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/PunchSource;Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/PayStatus;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/String;ILjava/lang/String;IZZLcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/PunchVoidReasonType;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getTimecardPunchId", "()J", "getPunchInDateTime", "()Ljava/lang/String;", "getPunchOutDateTime", "getDurationSeconds", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getBreakAllowedDurationSeconds", "getHours", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getTimecardPunchType", "()Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/PunchType;", "getAllocatedToSettingId", "getAllocatedToSettingName", "getTimecardPunchSource", "()Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/PunchSource;", "getPaidType", "()Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/PayStatus;", "getPunchInNote", "getPunchOutNote", "getManagerNote", "getAlerts", "()Ljava/util/List;", "getRepairOrders", "getTeams", "getCreatedDateTime", "getCreatedByUserId", "()I", "getModifiedDateTime", "getModifiedByUserId", "()Z", "getVoidReason", "()Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/PunchVoidReasonType;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "component23", "component24", "copy", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Double;Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/PunchType;Ljava/lang/Long;Ljava/lang/String;Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/PunchSource;Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/PayStatus;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/String;ILjava/lang/String;IZZLcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/PunchVoidReasonType;)Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/TimecardPunch;", "equals", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$timemanagement", "$serializer", "Companion", "timemanagement"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public final /* data */ class TimecardPunch {
    private final List<TimecardAlert> alerts;
    private final Long allocatedToSettingId;
    private final String allocatedToSettingName;
    private final Long breakAllowedDurationSeconds;
    private final int createdByUserId;
    private final String createdDateTime;
    private final Long durationSeconds;
    private final Double hours;
    private final boolean isRevised;
    private final boolean isVoided;
    private final String managerNote;
    private final int modifiedByUserId;
    private final String modifiedDateTime;
    private final PayStatus paidType;
    private final String punchInDateTime;
    private final String punchInNote;
    private final String punchOutDateTime;
    private final String punchOutNote;
    private final List<TimecardResponseRepairOrder> repairOrders;
    private final List<TimecardResponseTeam> teams;
    private final long timecardPunchId;
    private final PunchSource timecardPunchSource;
    private final PunchType timecardPunchType;
    private final PunchVoidReasonType voidReason;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {null, null, null, null, null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.timemanagement.timecards.domainObjects.TimecardPunch$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return TimecardPunch._childSerializers$_anonymous_();
        }
    }), null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.timemanagement.timecards.domainObjects.TimecardPunch$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return TimecardPunch._childSerializers$_anonymous_$0();
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.timemanagement.timecards.domainObjects.TimecardPunch$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return TimecardPunch._childSerializers$_anonymous_$1();
        }
    }), null, null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.timemanagement.timecards.domainObjects.TimecardPunch$$ExternalSyntheticLambda3
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return TimecardPunch._childSerializers$_anonymous_$2();
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.timemanagement.timecards.domainObjects.TimecardPunch$$ExternalSyntheticLambda4
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return TimecardPunch._childSerializers$_anonymous_$3();
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.timemanagement.timecards.domainObjects.TimecardPunch$$ExternalSyntheticLambda5
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return TimecardPunch._childSerializers$_anonymous_$4();
        }
    }), null, null, null, null, null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.timemanagement.timecards.domainObjects.TimecardPunch$$ExternalSyntheticLambda6
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return TimecardPunch._childSerializers$_anonymous_$5();
        }
    })};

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
        return PayStatus.INSTANCE.serializer();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$2() {
        return new ArrayListSerializer(TimecardAlert.INSTANCE.serializer());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$3() {
        return new ArrayListSerializer(TimecardResponseRepairOrder$$serializer.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$4() {
        return new ArrayListSerializer(TimecardResponseTeam$$serializer.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$5() {
        return PunchVoidReasonType.INSTANCE.serializer();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TimecardPunch copy$default(TimecardPunch timecardPunch, long j, String str, String str2, Long l, Long l2, Double d, PunchType punchType, Long l3, String str3, PunchSource punchSource, PayStatus payStatus, String str4, String str5, String str6, List list, List list2, List list3, String str7, int i, String str8, int i2, boolean z, boolean z2, PunchVoidReasonType punchVoidReasonType, int i3, Object obj) {
        PunchVoidReasonType punchVoidReasonType2;
        boolean z3;
        long j2 = (i3 & 1) != 0 ? timecardPunch.timecardPunchId : j;
        String str9 = (i3 & 2) != 0 ? timecardPunch.punchInDateTime : str;
        String str10 = (i3 & 4) != 0 ? timecardPunch.punchOutDateTime : str2;
        Long l4 = (i3 & 8) != 0 ? timecardPunch.durationSeconds : l;
        Long l5 = (i3 & 16) != 0 ? timecardPunch.breakAllowedDurationSeconds : l2;
        Double d2 = (i3 & 32) != 0 ? timecardPunch.hours : d;
        PunchType punchType2 = (i3 & 64) != 0 ? timecardPunch.timecardPunchType : punchType;
        Long l6 = (i3 & 128) != 0 ? timecardPunch.allocatedToSettingId : l3;
        String str11 = (i3 & 256) != 0 ? timecardPunch.allocatedToSettingName : str3;
        PunchSource punchSource2 = (i3 & 512) != 0 ? timecardPunch.timecardPunchSource : punchSource;
        PayStatus payStatus2 = (i3 & 1024) != 0 ? timecardPunch.paidType : payStatus;
        String str12 = (i3 & 2048) != 0 ? timecardPunch.punchInNote : str4;
        String str13 = (i3 & 4096) != 0 ? timecardPunch.punchOutNote : str5;
        long j3 = j2;
        String str14 = (i3 & 8192) != 0 ? timecardPunch.managerNote : str6;
        List list4 = (i3 & 16384) != 0 ? timecardPunch.alerts : list;
        List list5 = (i3 & 32768) != 0 ? timecardPunch.repairOrders : list2;
        List list6 = (i3 & 65536) != 0 ? timecardPunch.teams : list3;
        String str15 = (i3 & 131072) != 0 ? timecardPunch.createdDateTime : str7;
        int i4 = (i3 & 262144) != 0 ? timecardPunch.createdByUserId : i;
        String str16 = (i3 & 524288) != 0 ? timecardPunch.modifiedDateTime : str8;
        int i5 = (i3 & 1048576) != 0 ? timecardPunch.modifiedByUserId : i2;
        boolean z4 = (i3 & 2097152) != 0 ? timecardPunch.isRevised : z;
        boolean z5 = (i3 & 4194304) != 0 ? timecardPunch.isVoided : z2;
        if ((i3 & 8388608) != 0) {
            z3 = z5;
            punchVoidReasonType2 = timecardPunch.voidReason;
        } else {
            punchVoidReasonType2 = punchVoidReasonType;
            z3 = z5;
        }
        return timecardPunch.copy(j3, str9, str10, l4, l5, d2, punchType2, l6, str11, punchSource2, payStatus2, str12, str13, str14, list4, list5, list6, str15, i4, str16, i5, z4, z3, punchVoidReasonType2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getTimecardPunchId() {
        return this.timecardPunchId;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final PunchSource getTimecardPunchSource() {
        return this.timecardPunchSource;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final PayStatus getPaidType() {
        return this.paidType;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getPunchInNote() {
        return this.punchInNote;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getPunchOutNote() {
        return this.punchOutNote;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getManagerNote() {
        return this.managerNote;
    }

    public final List<TimecardAlert> component15() {
        return this.alerts;
    }

    public final List<TimecardResponseRepairOrder> component16() {
        return this.repairOrders;
    }

    public final List<TimecardResponseTeam> component17() {
        return this.teams;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final String getCreatedDateTime() {
        return this.createdDateTime;
    }

    /* JADX INFO: renamed from: component19, reason: from getter */
    public final int getCreatedByUserId() {
        return this.createdByUserId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPunchInDateTime() {
        return this.punchInDateTime;
    }

    /* JADX INFO: renamed from: component20, reason: from getter */
    public final String getModifiedDateTime() {
        return this.modifiedDateTime;
    }

    /* JADX INFO: renamed from: component21, reason: from getter */
    public final int getModifiedByUserId() {
        return this.modifiedByUserId;
    }

    /* JADX INFO: renamed from: component22, reason: from getter */
    public final boolean getIsRevised() {
        return this.isRevised;
    }

    /* JADX INFO: renamed from: component23, reason: from getter */
    public final boolean getIsVoided() {
        return this.isVoided;
    }

    /* JADX INFO: renamed from: component24, reason: from getter */
    public final PunchVoidReasonType getVoidReason() {
        return this.voidReason;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getPunchOutDateTime() {
        return this.punchOutDateTime;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Long getDurationSeconds() {
        return this.durationSeconds;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Long getBreakAllowedDurationSeconds() {
        return this.breakAllowedDurationSeconds;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Double getHours() {
        return this.hours;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final PunchType getTimecardPunchType() {
        return this.timecardPunchType;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Long getAllocatedToSettingId() {
        return this.allocatedToSettingId;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getAllocatedToSettingName() {
        return this.allocatedToSettingName;
    }

    public final TimecardPunch copy(long timecardPunchId, String punchInDateTime, String punchOutDateTime, Long durationSeconds, Long breakAllowedDurationSeconds, Double hours, PunchType timecardPunchType, Long allocatedToSettingId, String allocatedToSettingName, PunchSource timecardPunchSource, PayStatus paidType, String punchInNote, String punchOutNote, String managerNote, List<? extends TimecardAlert> alerts, List<TimecardResponseRepairOrder> repairOrders, List<TimecardResponseTeam> teams, String createdDateTime, int createdByUserId, String modifiedDateTime, int modifiedByUserId, boolean isRevised, boolean isVoided, PunchVoidReasonType voidReason) {
        Intrinsics.checkNotNullParameter(punchInDateTime, "punchInDateTime");
        Intrinsics.checkNotNullParameter(timecardPunchType, "timecardPunchType");
        Intrinsics.checkNotNullParameter(timecardPunchSource, "timecardPunchSource");
        Intrinsics.checkNotNullParameter(paidType, "paidType");
        Intrinsics.checkNotNullParameter(alerts, "alerts");
        Intrinsics.checkNotNullParameter(repairOrders, "repairOrders");
        Intrinsics.checkNotNullParameter(teams, "teams");
        Intrinsics.checkNotNullParameter(createdDateTime, "createdDateTime");
        Intrinsics.checkNotNullParameter(modifiedDateTime, "modifiedDateTime");
        return new TimecardPunch(timecardPunchId, punchInDateTime, punchOutDateTime, durationSeconds, breakAllowedDurationSeconds, hours, timecardPunchType, allocatedToSettingId, allocatedToSettingName, timecardPunchSource, paidType, punchInNote, punchOutNote, managerNote, alerts, repairOrders, teams, createdDateTime, createdByUserId, modifiedDateTime, modifiedByUserId, isRevised, isVoided, voidReason);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TimecardPunch)) {
            return false;
        }
        TimecardPunch timecardPunch = (TimecardPunch) other;
        return this.timecardPunchId == timecardPunch.timecardPunchId && Intrinsics.areEqual(this.punchInDateTime, timecardPunch.punchInDateTime) && Intrinsics.areEqual(this.punchOutDateTime, timecardPunch.punchOutDateTime) && Intrinsics.areEqual(this.durationSeconds, timecardPunch.durationSeconds) && Intrinsics.areEqual(this.breakAllowedDurationSeconds, timecardPunch.breakAllowedDurationSeconds) && Intrinsics.areEqual((Object) this.hours, (Object) timecardPunch.hours) && this.timecardPunchType == timecardPunch.timecardPunchType && Intrinsics.areEqual(this.allocatedToSettingId, timecardPunch.allocatedToSettingId) && Intrinsics.areEqual(this.allocatedToSettingName, timecardPunch.allocatedToSettingName) && this.timecardPunchSource == timecardPunch.timecardPunchSource && this.paidType == timecardPunch.paidType && Intrinsics.areEqual(this.punchInNote, timecardPunch.punchInNote) && Intrinsics.areEqual(this.punchOutNote, timecardPunch.punchOutNote) && Intrinsics.areEqual(this.managerNote, timecardPunch.managerNote) && Intrinsics.areEqual(this.alerts, timecardPunch.alerts) && Intrinsics.areEqual(this.repairOrders, timecardPunch.repairOrders) && Intrinsics.areEqual(this.teams, timecardPunch.teams) && Intrinsics.areEqual(this.createdDateTime, timecardPunch.createdDateTime) && this.createdByUserId == timecardPunch.createdByUserId && Intrinsics.areEqual(this.modifiedDateTime, timecardPunch.modifiedDateTime) && this.modifiedByUserId == timecardPunch.modifiedByUserId && this.isRevised == timecardPunch.isRevised && this.isVoided == timecardPunch.isVoided && this.voidReason == timecardPunch.voidReason;
    }

    public int hashCode() {
        int iHashCode = ((Long.hashCode(this.timecardPunchId) * 31) + this.punchInDateTime.hashCode()) * 31;
        String str = this.punchOutDateTime;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Long l = this.durationSeconds;
        int iHashCode3 = (iHashCode2 + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.breakAllowedDurationSeconds;
        int iHashCode4 = (iHashCode3 + (l2 == null ? 0 : l2.hashCode())) * 31;
        Double d = this.hours;
        int iHashCode5 = (((iHashCode4 + (d == null ? 0 : d.hashCode())) * 31) + this.timecardPunchType.hashCode()) * 31;
        Long l3 = this.allocatedToSettingId;
        int iHashCode6 = (iHashCode5 + (l3 == null ? 0 : l3.hashCode())) * 31;
        String str2 = this.allocatedToSettingName;
        int iHashCode7 = (((((iHashCode6 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.timecardPunchSource.hashCode()) * 31) + this.paidType.hashCode()) * 31;
        String str3 = this.punchInNote;
        int iHashCode8 = (iHashCode7 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.punchOutNote;
        int iHashCode9 = (iHashCode8 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.managerNote;
        int iHashCode10 = (((((((((((((((((((iHashCode9 + (str5 == null ? 0 : str5.hashCode())) * 31) + this.alerts.hashCode()) * 31) + this.repairOrders.hashCode()) * 31) + this.teams.hashCode()) * 31) + this.createdDateTime.hashCode()) * 31) + Integer.hashCode(this.createdByUserId)) * 31) + this.modifiedDateTime.hashCode()) * 31) + Integer.hashCode(this.modifiedByUserId)) * 31) + Boolean.hashCode(this.isRevised)) * 31) + Boolean.hashCode(this.isVoided)) * 31;
        PunchVoidReasonType punchVoidReasonType = this.voidReason;
        return iHashCode10 + (punchVoidReasonType != null ? punchVoidReasonType.hashCode() : 0);
    }

    public String toString() {
        return "TimecardPunch(timecardPunchId=" + this.timecardPunchId + ", punchInDateTime=" + this.punchInDateTime + ", punchOutDateTime=" + this.punchOutDateTime + ", durationSeconds=" + this.durationSeconds + ", breakAllowedDurationSeconds=" + this.breakAllowedDurationSeconds + ", hours=" + this.hours + ", timecardPunchType=" + this.timecardPunchType + ", allocatedToSettingId=" + this.allocatedToSettingId + ", allocatedToSettingName=" + this.allocatedToSettingName + ", timecardPunchSource=" + this.timecardPunchSource + ", paidType=" + this.paidType + ", punchInNote=" + this.punchInNote + ", punchOutNote=" + this.punchOutNote + ", managerNote=" + this.managerNote + ", alerts=" + this.alerts + ", repairOrders=" + this.repairOrders + ", teams=" + this.teams + ", createdDateTime=" + this.createdDateTime + ", createdByUserId=" + this.createdByUserId + ", modifiedDateTime=" + this.modifiedDateTime + ", modifiedByUserId=" + this.modifiedByUserId + ", isRevised=" + this.isRevised + ", isVoided=" + this.isVoided + ", voidReason=" + this.voidReason + ")";
    }

    /* JADX INFO: compiled from: TimecardResponse.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/TimecardPunch$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/TimecardPunch;", "timemanagement"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<TimecardPunch> serializer() {
            return TimecardPunch$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ TimecardPunch(int i, long j, String str, String str2, Long l, Long l2, Double d, PunchType punchType, Long l3, String str3, PunchSource punchSource, PayStatus payStatus, String str4, String str5, String str6, List list, List list2, List list3, String str7, int i2, String str8, int i3, boolean z, boolean z2, PunchVoidReasonType punchVoidReasonType, SerializationConstructorMarker serializationConstructorMarker) {
        if (8373827 != (i & 8373827)) {
            PluginExceptionsKt.throwMissingFieldException(i, 8373827, TimecardPunch$$serializer.INSTANCE.getDescriptor());
        }
        this.timecardPunchId = j;
        this.punchInDateTime = str;
        if ((i & 4) == 0) {
            this.punchOutDateTime = null;
        } else {
            this.punchOutDateTime = str2;
        }
        if ((i & 8) == 0) {
            this.durationSeconds = null;
        } else {
            this.durationSeconds = l;
        }
        if ((i & 16) == 0) {
            this.breakAllowedDurationSeconds = null;
        } else {
            this.breakAllowedDurationSeconds = l2;
        }
        if ((i & 32) == 0) {
            this.hours = null;
        } else {
            this.hours = d;
        }
        this.timecardPunchType = punchType;
        if ((i & 128) == 0) {
            this.allocatedToSettingId = null;
        } else {
            this.allocatedToSettingId = l3;
        }
        if ((i & 256) == 0) {
            this.allocatedToSettingName = null;
        } else {
            this.allocatedToSettingName = str3;
        }
        this.timecardPunchSource = punchSource;
        this.paidType = payStatus;
        if ((i & 2048) == 0) {
            this.punchInNote = null;
        } else {
            this.punchInNote = str4;
        }
        if ((i & 4096) == 0) {
            this.punchOutNote = null;
        } else {
            this.punchOutNote = str5;
        }
        if ((i & 8192) == 0) {
            this.managerNote = null;
        } else {
            this.managerNote = str6;
        }
        this.alerts = list;
        this.repairOrders = list2;
        this.teams = list3;
        this.createdDateTime = str7;
        this.createdByUserId = i2;
        this.modifiedDateTime = str8;
        this.modifiedByUserId = i3;
        this.isRevised = z;
        this.isVoided = z2;
        if ((i & 8388608) == 0) {
            this.voidReason = null;
        } else {
            this.voidReason = punchVoidReasonType;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public TimecardPunch(long j, String punchInDateTime, String str, Long l, Long l2, Double d, PunchType timecardPunchType, Long l3, String str2, PunchSource timecardPunchSource, PayStatus paidType, String str3, String str4, String str5, List<? extends TimecardAlert> alerts, List<TimecardResponseRepairOrder> repairOrders, List<TimecardResponseTeam> teams, String createdDateTime, int i, String modifiedDateTime, int i2, boolean z, boolean z2, PunchVoidReasonType punchVoidReasonType) {
        Intrinsics.checkNotNullParameter(punchInDateTime, "punchInDateTime");
        Intrinsics.checkNotNullParameter(timecardPunchType, "timecardPunchType");
        Intrinsics.checkNotNullParameter(timecardPunchSource, "timecardPunchSource");
        Intrinsics.checkNotNullParameter(paidType, "paidType");
        Intrinsics.checkNotNullParameter(alerts, "alerts");
        Intrinsics.checkNotNullParameter(repairOrders, "repairOrders");
        Intrinsics.checkNotNullParameter(teams, "teams");
        Intrinsics.checkNotNullParameter(createdDateTime, "createdDateTime");
        Intrinsics.checkNotNullParameter(modifiedDateTime, "modifiedDateTime");
        this.timecardPunchId = j;
        this.punchInDateTime = punchInDateTime;
        this.punchOutDateTime = str;
        this.durationSeconds = l;
        this.breakAllowedDurationSeconds = l2;
        this.hours = d;
        this.timecardPunchType = timecardPunchType;
        this.allocatedToSettingId = l3;
        this.allocatedToSettingName = str2;
        this.timecardPunchSource = timecardPunchSource;
        this.paidType = paidType;
        this.punchInNote = str3;
        this.punchOutNote = str4;
        this.managerNote = str5;
        this.alerts = alerts;
        this.repairOrders = repairOrders;
        this.teams = teams;
        this.createdDateTime = createdDateTime;
        this.createdByUserId = i;
        this.modifiedDateTime = modifiedDateTime;
        this.modifiedByUserId = i2;
        this.isRevised = z;
        this.isVoided = z2;
        this.voidReason = punchVoidReasonType;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$timemanagement(TimecardPunch self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
        output.encodeLongElement(serialDesc, 0, self.timecardPunchId);
        output.encodeStringElement(serialDesc, 1, self.punchInDateTime);
        if (output.shouldEncodeElementDefault(serialDesc, 2) || self.punchOutDateTime != null) {
            output.encodeNullableSerializableElement(serialDesc, 2, StringSerializer.INSTANCE, self.punchOutDateTime);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 3) || self.durationSeconds != null) {
            output.encodeNullableSerializableElement(serialDesc, 3, LongSerializer.INSTANCE, self.durationSeconds);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 4) || self.breakAllowedDurationSeconds != null) {
            output.encodeNullableSerializableElement(serialDesc, 4, LongSerializer.INSTANCE, self.breakAllowedDurationSeconds);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 5) || self.hours != null) {
            output.encodeNullableSerializableElement(serialDesc, 5, DoubleSerializer.INSTANCE, self.hours);
        }
        output.encodeSerializableElement(serialDesc, 6, lazyArr[6].getValue(), self.timecardPunchType);
        if (output.shouldEncodeElementDefault(serialDesc, 7) || self.allocatedToSettingId != null) {
            output.encodeNullableSerializableElement(serialDesc, 7, LongSerializer.INSTANCE, self.allocatedToSettingId);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 8) || self.allocatedToSettingName != null) {
            output.encodeNullableSerializableElement(serialDesc, 8, StringSerializer.INSTANCE, self.allocatedToSettingName);
        }
        output.encodeSerializableElement(serialDesc, 9, lazyArr[9].getValue(), self.timecardPunchSource);
        output.encodeSerializableElement(serialDesc, 10, lazyArr[10].getValue(), self.paidType);
        if (output.shouldEncodeElementDefault(serialDesc, 11) || self.punchInNote != null) {
            output.encodeNullableSerializableElement(serialDesc, 11, StringSerializer.INSTANCE, self.punchInNote);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 12) || self.punchOutNote != null) {
            output.encodeNullableSerializableElement(serialDesc, 12, StringSerializer.INSTANCE, self.punchOutNote);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 13) || self.managerNote != null) {
            output.encodeNullableSerializableElement(serialDesc, 13, StringSerializer.INSTANCE, self.managerNote);
        }
        output.encodeSerializableElement(serialDesc, 14, lazyArr[14].getValue(), self.alerts);
        output.encodeSerializableElement(serialDesc, 15, lazyArr[15].getValue(), self.repairOrders);
        output.encodeSerializableElement(serialDesc, 16, lazyArr[16].getValue(), self.teams);
        output.encodeStringElement(serialDesc, 17, self.createdDateTime);
        output.encodeIntElement(serialDesc, 18, self.createdByUserId);
        output.encodeStringElement(serialDesc, 19, self.modifiedDateTime);
        output.encodeIntElement(serialDesc, 20, self.modifiedByUserId);
        output.encodeBooleanElement(serialDesc, 21, self.isRevised);
        output.encodeBooleanElement(serialDesc, 22, self.isVoided);
        if (!output.shouldEncodeElementDefault(serialDesc, 23) && self.voidReason == null) {
            return;
        }
        output.encodeNullableSerializableElement(serialDesc, 23, lazyArr[23].getValue(), self.voidReason);
    }

    public /* synthetic */ TimecardPunch(long j, String str, String str2, Long l, Long l2, Double d, PunchType punchType, Long l3, String str3, PunchSource punchSource, PayStatus payStatus, String str4, String str5, String str6, List list, List list2, List list3, String str7, int i, String str8, int i2, boolean z, boolean z2, PunchVoidReasonType punchVoidReasonType, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(j, str, (i3 & 4) != 0 ? null : str2, (i3 & 8) != 0 ? null : l, (i3 & 16) != 0 ? null : l2, (i3 & 32) != 0 ? null : d, punchType, (i3 & 128) != 0 ? null : l3, (i3 & 256) != 0 ? null : str3, punchSource, payStatus, (i3 & 2048) != 0 ? null : str4, (i3 & 4096) != 0 ? null : str5, (i3 & 8192) != 0 ? null : str6, list, list2, list3, str7, i, str8, i2, z, z2, (i3 & 8388608) != 0 ? null : punchVoidReasonType);
    }

    public final long getTimecardPunchId() {
        return this.timecardPunchId;
    }

    public final String getPunchInDateTime() {
        return this.punchInDateTime;
    }

    public final String getPunchOutDateTime() {
        return this.punchOutDateTime;
    }

    public final Long getDurationSeconds() {
        return this.durationSeconds;
    }

    public final Long getBreakAllowedDurationSeconds() {
        return this.breakAllowedDurationSeconds;
    }

    public final Double getHours() {
        return this.hours;
    }

    public final PunchType getTimecardPunchType() {
        return this.timecardPunchType;
    }

    public final Long getAllocatedToSettingId() {
        return this.allocatedToSettingId;
    }

    public final String getAllocatedToSettingName() {
        return this.allocatedToSettingName;
    }

    public final PunchSource getTimecardPunchSource() {
        return this.timecardPunchSource;
    }

    public final PayStatus getPaidType() {
        return this.paidType;
    }

    public final String getPunchInNote() {
        return this.punchInNote;
    }

    public final String getPunchOutNote() {
        return this.punchOutNote;
    }

    public final String getManagerNote() {
        return this.managerNote;
    }

    public final List<TimecardAlert> getAlerts() {
        return this.alerts;
    }

    public final List<TimecardResponseRepairOrder> getRepairOrders() {
        return this.repairOrders;
    }

    public final List<TimecardResponseTeam> getTeams() {
        return this.teams;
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

    public final boolean isRevised() {
        return this.isRevised;
    }

    public final boolean isVoided() {
        return this.isVoided;
    }

    public final PunchVoidReasonType getVoidReason() {
        return this.voidReason;
    }
}
