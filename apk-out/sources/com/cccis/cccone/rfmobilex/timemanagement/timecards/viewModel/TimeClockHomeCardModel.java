package com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel;

import com.cccis.cccone.rfmobilex.timemanagement.timecards.domainObjects.GetGeofenceSettingsByWorkerResponse;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.domainObjects.GetGeofenceSettingsByWorkerResponse$$serializer;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.domainObjects.PunchStatus;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.domainObjects.TimecardAlert;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockPunch.selectPunchType.PunchTypeItem;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockPunch.selectPunchType.PunchTypeItem$$serializer;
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
import kotlinx.serialization.internal.LongSerializer;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: compiled from: TimeClockHomeCardModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b;\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 j2\u00020\u0001:\u0002ijB\u0089\u0002\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0010\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0010\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0010\u0012\u000e\b\u0002\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00030\n\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0015\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0017\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0017\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u001a\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001c\u0012\u000e\b\u0002\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001e0\n\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u0017\u0012\u000e\b\u0002\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00070\n¢\u0006\u0004\b!\u0010\"Bÿ\u0001\b\u0010\u0012\u0006\u0010#\u001a\u00020$\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0012\u001a\u00020\u0010\u0012\u000e\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\n\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u001a\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u001c\u0012\u000e\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\n\u0012\b\u0010\u001f\u001a\u0004\u0018\u00010\u0017\u0012\u000e\u0010 \u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\n\u0012\b\u0010%\u001a\u0004\u0018\u00010&¢\u0006\u0004\b!\u0010'J\u0010\u0010F\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010)J\t\u0010G\u001a\u00020\u0005HÆ\u0003J\u000b\u0010H\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010I\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000f\u0010J\u001a\b\u0012\u0004\u0012\u00020\u00070\nHÆ\u0003J\u0010\u0010K\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010)J\u0010\u0010L\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010)J\u0010\u0010M\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010)J\u0010\u0010N\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010)J\t\u0010O\u001a\u00020\u0010HÆ\u0003J\t\u0010P\u001a\u00020\u0010HÆ\u0003J\t\u0010Q\u001a\u00020\u0010HÆ\u0003J\u000f\u0010R\u001a\b\u0012\u0004\u0012\u00020\u00030\nHÆ\u0003J\t\u0010S\u001a\u00020\u0015HÆ\u0003J\u000b\u0010T\u001a\u0004\u0018\u00010\u0017HÆ\u0003J\u000b\u0010U\u001a\u0004\u0018\u00010\u0017HÆ\u0003J\u000b\u0010V\u001a\u0004\u0018\u00010\u001aHÆ\u0003J\u000b\u0010W\u001a\u0004\u0018\u00010\u001cHÆ\u0003J\u000f\u0010X\u001a\b\u0012\u0004\u0012\u00020\u001e0\nHÆ\u0003J\u000b\u0010Y\u001a\u0004\u0018\u00010\u0017HÆ\u0003J\u000f\u0010Z\u001a\b\u0012\u0004\u0012\u00020\u00070\nHÆ\u0003J\u0090\u0002\u0010[\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0012\u001a\u00020\u00102\u000e\b\u0002\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00030\n2\b\b\u0002\u0010\u0014\u001a\u00020\u00152\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00172\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00172\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\u000e\b\u0002\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001e0\n2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u00172\u000e\b\u0002\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00070\nHÆ\u0001¢\u0006\u0002\u0010\\J\u0014\u0010]\u001a\u00020\u00102\b\u0010^\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010_\u001a\u00020$HÖ\u0081\u0004J\n\u0010`\u001a\u00020\u0017HÖ\u0081\u0004J%\u0010a\u001a\u00020b2\u0006\u0010c\u001a\u00020\u00002\u0006\u0010d\u001a\u00020e2\u0006\u0010f\u001a\u00020gH\u0001¢\u0006\u0002\bhR\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010*\u001a\u0004\b(\u0010)R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b+\u0010,R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b-\u0010.R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b/\u0010.R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\n¢\u0006\b\n\u0000\u001a\u0004\b0\u00101R\u0015\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010*\u001a\u0004\b2\u0010)R\u0015\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010*\u001a\u0004\b3\u0010)R\u0015\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010*\u001a\u0004\b4\u0010)R\u0015\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010*\u001a\u0004\b5\u0010)R\u0011\u0010\u000f\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u00106R\u0011\u0010\u0011\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b7\u00106R\u0011\u0010\u0012\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b8\u00106R\u0017\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00030\n¢\u0006\b\n\u0000\u001a\u0004\b9\u00101R\u0011\u0010\u0014\u001a\u00020\u0015¢\u0006\b\n\u0000\u001a\u0004\b:\u0010;R\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u0017¢\u0006\b\n\u0000\u001a\u0004\b<\u0010=R\u0013\u0010\u0018\u001a\u0004\u0018\u00010\u0017¢\u0006\b\n\u0000\u001a\u0004\b>\u0010=R\u0013\u0010\u0019\u001a\u0004\u0018\u00010\u001a¢\u0006\b\n\u0000\u001a\u0004\b?\u0010@R\u0013\u0010\u001b\u001a\u0004\u0018\u00010\u001c¢\u0006\b\n\u0000\u001a\u0004\bA\u0010BR\u0017\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001e0\n¢\u0006\b\n\u0000\u001a\u0004\bC\u00101R\u0013\u0010\u001f\u001a\u0004\u0018\u00010\u0017¢\u0006\b\n\u0000\u001a\u0004\bD\u0010=R\u0017\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00070\n¢\u0006\b\n\u0000\u001a\u0004\bE\u00101¨\u0006k"}, d2 = {"Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/TimeClockHomeCardModel;", "", "timeCardId", "", "punchStatus", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/PunchStatus;", "punchTypeItem", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockPunch/selectPunchType/PunchTypeItem;", "previousPunchTypeItem", "punchItems", "", "totalHoursInSeconds", "workedHoursInSeconds", "paidBreakHoursInSeconds", "unpaidBreakHoursInSeconds", "isError", "", "hasPastTimeCardActivePunch", "hasPastTimeCardActivePunchUnder8Hours", "lastPunchRepairOrderIds", "headerModel", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/TimeClockHomeCardHeaderModel;", "clockInDateTime", "", "clockOutDateTime", "punchProcessType", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/PunchProcessType;", "geofenceSettings", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/GetGeofenceSettingsByWorkerResponse;", "timecardAlerts", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/TimecardAlert;", "createdDateTime", "breakPunchItems", "<init>", "(Ljava/lang/Long;Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/PunchStatus;Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockPunch/selectPunchType/PunchTypeItem;Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockPunch/selectPunchType/PunchTypeItem;Ljava/util/List;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;ZZZLjava/util/List;Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/TimeClockHomeCardHeaderModel;Ljava/lang/String;Ljava/lang/String;Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/PunchProcessType;Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/GetGeofenceSettingsByWorkerResponse;Ljava/util/List;Ljava/lang/String;Ljava/util/List;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/Long;Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/PunchStatus;Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockPunch/selectPunchType/PunchTypeItem;Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockPunch/selectPunchType/PunchTypeItem;Ljava/util/List;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;ZZZLjava/util/List;Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/TimeClockHomeCardHeaderModel;Ljava/lang/String;Ljava/lang/String;Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/PunchProcessType;Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/GetGeofenceSettingsByWorkerResponse;Ljava/util/List;Ljava/lang/String;Ljava/util/List;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getTimeCardId", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getPunchStatus", "()Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/PunchStatus;", "getPunchTypeItem", "()Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockPunch/selectPunchType/PunchTypeItem;", "getPreviousPunchTypeItem", "getPunchItems", "()Ljava/util/List;", "getTotalHoursInSeconds", "getWorkedHoursInSeconds", "getPaidBreakHoursInSeconds", "getUnpaidBreakHoursInSeconds", "()Z", "getHasPastTimeCardActivePunch", "getHasPastTimeCardActivePunchUnder8Hours", "getLastPunchRepairOrderIds", "getHeaderModel", "()Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/TimeClockHomeCardHeaderModel;", "getClockInDateTime", "()Ljava/lang/String;", "getClockOutDateTime", "getPunchProcessType", "()Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/PunchProcessType;", "getGeofenceSettings", "()Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/GetGeofenceSettingsByWorkerResponse;", "getTimecardAlerts", "getCreatedDateTime", "getBreakPunchItems", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "copy", "(Ljava/lang/Long;Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/PunchStatus;Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockPunch/selectPunchType/PunchTypeItem;Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockPunch/selectPunchType/PunchTypeItem;Ljava/util/List;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;ZZZLjava/util/List;Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/TimeClockHomeCardHeaderModel;Ljava/lang/String;Ljava/lang/String;Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/PunchProcessType;Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/GetGeofenceSettingsByWorkerResponse;Ljava/util/List;Ljava/lang/String;Ljava/util/List;)Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/TimeClockHomeCardModel;", "equals", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$timemanagement", "$serializer", "Companion", "timemanagement"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public final /* data */ class TimeClockHomeCardModel {
    private final List<PunchTypeItem> breakPunchItems;
    private final String clockInDateTime;
    private final String clockOutDateTime;
    private final String createdDateTime;
    private final GetGeofenceSettingsByWorkerResponse geofenceSettings;
    private final boolean hasPastTimeCardActivePunch;
    private final boolean hasPastTimeCardActivePunchUnder8Hours;
    private final TimeClockHomeCardHeaderModel headerModel;
    private final boolean isError;
    private final List<Long> lastPunchRepairOrderIds;
    private final Long paidBreakHoursInSeconds;
    private final PunchTypeItem previousPunchTypeItem;
    private final List<PunchTypeItem> punchItems;
    private final PunchProcessType punchProcessType;
    private final PunchStatus punchStatus;
    private final PunchTypeItem punchTypeItem;
    private final Long timeCardId;
    private final List<TimecardAlert> timecardAlerts;
    private final Long totalHoursInSeconds;
    private final Long unpaidBreakHoursInSeconds;
    private final Long workedHoursInSeconds;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.TimeClockHomeCardModel$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return TimeClockHomeCardModel._childSerializers$_anonymous_();
        }
    }), null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.TimeClockHomeCardModel$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return TimeClockHomeCardModel._childSerializers$_anonymous_$0();
        }
    }), null, null, null, null, null, null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.TimeClockHomeCardModel$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return TimeClockHomeCardModel._childSerializers$_anonymous_$1();
        }
    }), null, null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.TimeClockHomeCardModel$$ExternalSyntheticLambda3
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return TimeClockHomeCardModel._childSerializers$_anonymous_$2();
        }
    }), null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.TimeClockHomeCardModel$$ExternalSyntheticLambda4
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return TimeClockHomeCardModel._childSerializers$_anonymous_$3();
        }
    }), null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.TimeClockHomeCardModel$$ExternalSyntheticLambda5
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return TimeClockHomeCardModel._childSerializers$_anonymous_$4();
        }
    })};

    public TimeClockHomeCardModel() {
        this((Long) null, (PunchStatus) null, (PunchTypeItem) null, (PunchTypeItem) null, (List) null, (Long) null, (Long) null, (Long) null, (Long) null, false, false, false, (List) null, (TimeClockHomeCardHeaderModel) null, (String) null, (String) null, (PunchProcessType) null, (GetGeofenceSettingsByWorkerResponse) null, (List) null, (String) null, (List) null, 2097151, (DefaultConstructorMarker) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return PunchStatus.INSTANCE.serializer();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$0() {
        return new ArrayListSerializer(PunchTypeItem$$serializer.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$1() {
        return new ArrayListSerializer(LongSerializer.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$2() {
        return PunchProcessType.INSTANCE.serializer();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$3() {
        return new ArrayListSerializer(TimecardAlert.INSTANCE.serializer());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$4() {
        return new ArrayListSerializer(PunchTypeItem$$serializer.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TimeClockHomeCardModel copy$default(TimeClockHomeCardModel timeClockHomeCardModel, Long l, PunchStatus punchStatus, PunchTypeItem punchTypeItem, PunchTypeItem punchTypeItem2, List list, Long l2, Long l3, Long l4, Long l5, boolean z, boolean z2, boolean z3, List list2, TimeClockHomeCardHeaderModel timeClockHomeCardHeaderModel, String str, String str2, PunchProcessType punchProcessType, GetGeofenceSettingsByWorkerResponse getGeofenceSettingsByWorkerResponse, List list3, String str3, List list4, int i, Object obj) {
        List list5;
        String str4;
        Long l6 = (i & 1) != 0 ? timeClockHomeCardModel.timeCardId : l;
        PunchStatus punchStatus2 = (i & 2) != 0 ? timeClockHomeCardModel.punchStatus : punchStatus;
        PunchTypeItem punchTypeItem3 = (i & 4) != 0 ? timeClockHomeCardModel.punchTypeItem : punchTypeItem;
        PunchTypeItem punchTypeItem4 = (i & 8) != 0 ? timeClockHomeCardModel.previousPunchTypeItem : punchTypeItem2;
        List list6 = (i & 16) != 0 ? timeClockHomeCardModel.punchItems : list;
        Long l7 = (i & 32) != 0 ? timeClockHomeCardModel.totalHoursInSeconds : l2;
        Long l8 = (i & 64) != 0 ? timeClockHomeCardModel.workedHoursInSeconds : l3;
        Long l9 = (i & 128) != 0 ? timeClockHomeCardModel.paidBreakHoursInSeconds : l4;
        Long l10 = (i & 256) != 0 ? timeClockHomeCardModel.unpaidBreakHoursInSeconds : l5;
        boolean z4 = (i & 512) != 0 ? timeClockHomeCardModel.isError : z;
        boolean z5 = (i & 1024) != 0 ? timeClockHomeCardModel.hasPastTimeCardActivePunch : z2;
        boolean z6 = (i & 2048) != 0 ? timeClockHomeCardModel.hasPastTimeCardActivePunchUnder8Hours : z3;
        List list7 = (i & 4096) != 0 ? timeClockHomeCardModel.lastPunchRepairOrderIds : list2;
        TimeClockHomeCardHeaderModel timeClockHomeCardHeaderModel2 = (i & 8192) != 0 ? timeClockHomeCardModel.headerModel : timeClockHomeCardHeaderModel;
        Long l11 = l6;
        String str5 = (i & 16384) != 0 ? timeClockHomeCardModel.clockInDateTime : str;
        String str6 = (i & 32768) != 0 ? timeClockHomeCardModel.clockOutDateTime : str2;
        PunchProcessType punchProcessType2 = (i & 65536) != 0 ? timeClockHomeCardModel.punchProcessType : punchProcessType;
        GetGeofenceSettingsByWorkerResponse getGeofenceSettingsByWorkerResponse2 = (i & 131072) != 0 ? timeClockHomeCardModel.geofenceSettings : getGeofenceSettingsByWorkerResponse;
        List list8 = (i & 262144) != 0 ? timeClockHomeCardModel.timecardAlerts : list3;
        String str7 = (i & 524288) != 0 ? timeClockHomeCardModel.createdDateTime : str3;
        if ((i & 1048576) != 0) {
            str4 = str7;
            list5 = timeClockHomeCardModel.breakPunchItems;
        } else {
            list5 = list4;
            str4 = str7;
        }
        return timeClockHomeCardModel.copy(l11, punchStatus2, punchTypeItem3, punchTypeItem4, list6, l7, l8, l9, l10, z4, z5, z6, list7, timeClockHomeCardHeaderModel2, str5, str6, punchProcessType2, getGeofenceSettingsByWorkerResponse2, list8, str4, list5);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Long getTimeCardId() {
        return this.timeCardId;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final boolean getIsError() {
        return this.isError;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final boolean getHasPastTimeCardActivePunch() {
        return this.hasPastTimeCardActivePunch;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final boolean getHasPastTimeCardActivePunchUnder8Hours() {
        return this.hasPastTimeCardActivePunchUnder8Hours;
    }

    public final List<Long> component13() {
        return this.lastPunchRepairOrderIds;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final TimeClockHomeCardHeaderModel getHeaderModel() {
        return this.headerModel;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String getClockInDateTime() {
        return this.clockInDateTime;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final String getClockOutDateTime() {
        return this.clockOutDateTime;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final PunchProcessType getPunchProcessType() {
        return this.punchProcessType;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final GetGeofenceSettingsByWorkerResponse getGeofenceSettings() {
        return this.geofenceSettings;
    }

    public final List<TimecardAlert> component19() {
        return this.timecardAlerts;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final PunchStatus getPunchStatus() {
        return this.punchStatus;
    }

    /* JADX INFO: renamed from: component20, reason: from getter */
    public final String getCreatedDateTime() {
        return this.createdDateTime;
    }

    public final List<PunchTypeItem> component21() {
        return this.breakPunchItems;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final PunchTypeItem getPunchTypeItem() {
        return this.punchTypeItem;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final PunchTypeItem getPreviousPunchTypeItem() {
        return this.previousPunchTypeItem;
    }

    public final List<PunchTypeItem> component5() {
        return this.punchItems;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Long getTotalHoursInSeconds() {
        return this.totalHoursInSeconds;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Long getWorkedHoursInSeconds() {
        return this.workedHoursInSeconds;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Long getPaidBreakHoursInSeconds() {
        return this.paidBreakHoursInSeconds;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final Long getUnpaidBreakHoursInSeconds() {
        return this.unpaidBreakHoursInSeconds;
    }

    public final TimeClockHomeCardModel copy(Long timeCardId, PunchStatus punchStatus, PunchTypeItem punchTypeItem, PunchTypeItem previousPunchTypeItem, List<PunchTypeItem> punchItems, Long totalHoursInSeconds, Long workedHoursInSeconds, Long paidBreakHoursInSeconds, Long unpaidBreakHoursInSeconds, boolean isError, boolean hasPastTimeCardActivePunch, boolean hasPastTimeCardActivePunchUnder8Hours, List<Long> lastPunchRepairOrderIds, TimeClockHomeCardHeaderModel headerModel, String clockInDateTime, String clockOutDateTime, PunchProcessType punchProcessType, GetGeofenceSettingsByWorkerResponse geofenceSettings, List<? extends TimecardAlert> timecardAlerts, String createdDateTime, List<PunchTypeItem> breakPunchItems) {
        Intrinsics.checkNotNullParameter(punchStatus, "punchStatus");
        Intrinsics.checkNotNullParameter(punchItems, "punchItems");
        Intrinsics.checkNotNullParameter(lastPunchRepairOrderIds, "lastPunchRepairOrderIds");
        Intrinsics.checkNotNullParameter(headerModel, "headerModel");
        Intrinsics.checkNotNullParameter(timecardAlerts, "timecardAlerts");
        Intrinsics.checkNotNullParameter(breakPunchItems, "breakPunchItems");
        return new TimeClockHomeCardModel(timeCardId, punchStatus, punchTypeItem, previousPunchTypeItem, punchItems, totalHoursInSeconds, workedHoursInSeconds, paidBreakHoursInSeconds, unpaidBreakHoursInSeconds, isError, hasPastTimeCardActivePunch, hasPastTimeCardActivePunchUnder8Hours, lastPunchRepairOrderIds, headerModel, clockInDateTime, clockOutDateTime, punchProcessType, geofenceSettings, timecardAlerts, createdDateTime, breakPunchItems);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TimeClockHomeCardModel)) {
            return false;
        }
        TimeClockHomeCardModel timeClockHomeCardModel = (TimeClockHomeCardModel) other;
        return Intrinsics.areEqual(this.timeCardId, timeClockHomeCardModel.timeCardId) && this.punchStatus == timeClockHomeCardModel.punchStatus && Intrinsics.areEqual(this.punchTypeItem, timeClockHomeCardModel.punchTypeItem) && Intrinsics.areEqual(this.previousPunchTypeItem, timeClockHomeCardModel.previousPunchTypeItem) && Intrinsics.areEqual(this.punchItems, timeClockHomeCardModel.punchItems) && Intrinsics.areEqual(this.totalHoursInSeconds, timeClockHomeCardModel.totalHoursInSeconds) && Intrinsics.areEqual(this.workedHoursInSeconds, timeClockHomeCardModel.workedHoursInSeconds) && Intrinsics.areEqual(this.paidBreakHoursInSeconds, timeClockHomeCardModel.paidBreakHoursInSeconds) && Intrinsics.areEqual(this.unpaidBreakHoursInSeconds, timeClockHomeCardModel.unpaidBreakHoursInSeconds) && this.isError == timeClockHomeCardModel.isError && this.hasPastTimeCardActivePunch == timeClockHomeCardModel.hasPastTimeCardActivePunch && this.hasPastTimeCardActivePunchUnder8Hours == timeClockHomeCardModel.hasPastTimeCardActivePunchUnder8Hours && Intrinsics.areEqual(this.lastPunchRepairOrderIds, timeClockHomeCardModel.lastPunchRepairOrderIds) && Intrinsics.areEqual(this.headerModel, timeClockHomeCardModel.headerModel) && Intrinsics.areEqual(this.clockInDateTime, timeClockHomeCardModel.clockInDateTime) && Intrinsics.areEqual(this.clockOutDateTime, timeClockHomeCardModel.clockOutDateTime) && this.punchProcessType == timeClockHomeCardModel.punchProcessType && Intrinsics.areEqual(this.geofenceSettings, timeClockHomeCardModel.geofenceSettings) && Intrinsics.areEqual(this.timecardAlerts, timeClockHomeCardModel.timecardAlerts) && Intrinsics.areEqual(this.createdDateTime, timeClockHomeCardModel.createdDateTime) && Intrinsics.areEqual(this.breakPunchItems, timeClockHomeCardModel.breakPunchItems);
    }

    public int hashCode() {
        Long l = this.timeCardId;
        int iHashCode = (((l == null ? 0 : l.hashCode()) * 31) + this.punchStatus.hashCode()) * 31;
        PunchTypeItem punchTypeItem = this.punchTypeItem;
        int iHashCode2 = (iHashCode + (punchTypeItem == null ? 0 : punchTypeItem.hashCode())) * 31;
        PunchTypeItem punchTypeItem2 = this.previousPunchTypeItem;
        int iHashCode3 = (((iHashCode2 + (punchTypeItem2 == null ? 0 : punchTypeItem2.hashCode())) * 31) + this.punchItems.hashCode()) * 31;
        Long l2 = this.totalHoursInSeconds;
        int iHashCode4 = (iHashCode3 + (l2 == null ? 0 : l2.hashCode())) * 31;
        Long l3 = this.workedHoursInSeconds;
        int iHashCode5 = (iHashCode4 + (l3 == null ? 0 : l3.hashCode())) * 31;
        Long l4 = this.paidBreakHoursInSeconds;
        int iHashCode6 = (iHashCode5 + (l4 == null ? 0 : l4.hashCode())) * 31;
        Long l5 = this.unpaidBreakHoursInSeconds;
        int iHashCode7 = (((((((((((iHashCode6 + (l5 == null ? 0 : l5.hashCode())) * 31) + Boolean.hashCode(this.isError)) * 31) + Boolean.hashCode(this.hasPastTimeCardActivePunch)) * 31) + Boolean.hashCode(this.hasPastTimeCardActivePunchUnder8Hours)) * 31) + this.lastPunchRepairOrderIds.hashCode()) * 31) + this.headerModel.hashCode()) * 31;
        String str = this.clockInDateTime;
        int iHashCode8 = (iHashCode7 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.clockOutDateTime;
        int iHashCode9 = (iHashCode8 + (str2 == null ? 0 : str2.hashCode())) * 31;
        PunchProcessType punchProcessType = this.punchProcessType;
        int iHashCode10 = (iHashCode9 + (punchProcessType == null ? 0 : punchProcessType.hashCode())) * 31;
        GetGeofenceSettingsByWorkerResponse getGeofenceSettingsByWorkerResponse = this.geofenceSettings;
        int iHashCode11 = (((iHashCode10 + (getGeofenceSettingsByWorkerResponse == null ? 0 : getGeofenceSettingsByWorkerResponse.hashCode())) * 31) + this.timecardAlerts.hashCode()) * 31;
        String str3 = this.createdDateTime;
        return ((iHashCode11 + (str3 != null ? str3.hashCode() : 0)) * 31) + this.breakPunchItems.hashCode();
    }

    public String toString() {
        return "TimeClockHomeCardModel(timeCardId=" + this.timeCardId + ", punchStatus=" + this.punchStatus + ", punchTypeItem=" + this.punchTypeItem + ", previousPunchTypeItem=" + this.previousPunchTypeItem + ", punchItems=" + this.punchItems + ", totalHoursInSeconds=" + this.totalHoursInSeconds + ", workedHoursInSeconds=" + this.workedHoursInSeconds + ", paidBreakHoursInSeconds=" + this.paidBreakHoursInSeconds + ", unpaidBreakHoursInSeconds=" + this.unpaidBreakHoursInSeconds + ", isError=" + this.isError + ", hasPastTimeCardActivePunch=" + this.hasPastTimeCardActivePunch + ", hasPastTimeCardActivePunchUnder8Hours=" + this.hasPastTimeCardActivePunchUnder8Hours + ", lastPunchRepairOrderIds=" + this.lastPunchRepairOrderIds + ", headerModel=" + this.headerModel + ", clockInDateTime=" + this.clockInDateTime + ", clockOutDateTime=" + this.clockOutDateTime + ", punchProcessType=" + this.punchProcessType + ", geofenceSettings=" + this.geofenceSettings + ", timecardAlerts=" + this.timecardAlerts + ", createdDateTime=" + this.createdDateTime + ", breakPunchItems=" + this.breakPunchItems + ")";
    }

    /* JADX INFO: compiled from: TimeClockHomeCardModel.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/TimeClockHomeCardModel$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/TimeClockHomeCardModel;", "timemanagement"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<TimeClockHomeCardModel> serializer() {
            return TimeClockHomeCardModel$$serializer.INSTANCE;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ TimeClockHomeCardModel(int i, Long l, PunchStatus punchStatus, PunchTypeItem punchTypeItem, PunchTypeItem punchTypeItem2, List list, Long l2, Long l3, Long l4, Long l5, boolean z, boolean z2, boolean z3, List list2, TimeClockHomeCardHeaderModel timeClockHomeCardHeaderModel, String str, String str2, PunchProcessType punchProcessType, GetGeofenceSettingsByWorkerResponse getGeofenceSettingsByWorkerResponse, List list3, String str3, List list4, SerializationConstructorMarker serializationConstructorMarker) {
        String str4 = null;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        if ((i & 1) == 0) {
            this.timeCardId = null;
        } else {
            this.timeCardId = l;
        }
        if ((i & 2) == 0) {
            this.punchStatus = PunchStatus.ClockedOut;
        } else {
            this.punchStatus = punchStatus;
        }
        if ((i & 4) == 0) {
            this.punchTypeItem = null;
        } else {
            this.punchTypeItem = punchTypeItem;
        }
        if ((i & 8) == 0) {
            this.previousPunchTypeItem = null;
        } else {
            this.previousPunchTypeItem = punchTypeItem2;
        }
        if ((i & 16) == 0) {
            this.punchItems = CollectionsKt.emptyList();
        } else {
            this.punchItems = list;
        }
        if ((i & 32) == 0) {
            this.totalHoursInSeconds = null;
        } else {
            this.totalHoursInSeconds = l2;
        }
        if ((i & 64) == 0) {
            this.workedHoursInSeconds = null;
        } else {
            this.workedHoursInSeconds = l3;
        }
        if ((i & 128) == 0) {
            this.paidBreakHoursInSeconds = null;
        } else {
            this.paidBreakHoursInSeconds = l4;
        }
        if ((i & 256) == 0) {
            this.unpaidBreakHoursInSeconds = null;
        } else {
            this.unpaidBreakHoursInSeconds = l5;
        }
        if ((i & 512) == 0) {
            this.isError = false;
        } else {
            this.isError = z;
        }
        if ((i & 1024) == 0) {
            this.hasPastTimeCardActivePunch = false;
        } else {
            this.hasPastTimeCardActivePunch = z2;
        }
        if ((i & 2048) == 0) {
            this.hasPastTimeCardActivePunchUnder8Hours = false;
        } else {
            this.hasPastTimeCardActivePunchUnder8Hours = z3;
        }
        this.lastPunchRepairOrderIds = (i & 4096) == 0 ? CollectionsKt.emptyList() : list2;
        this.headerModel = (i & 8192) == 0 ? new TimeClockHomeCardHeaderModel(str4, (String) (objArr2 == true ? 1 : 0), 3, (DefaultConstructorMarker) (objArr == true ? 1 : 0)) : timeClockHomeCardHeaderModel;
        if ((i & 16384) == 0) {
            this.clockInDateTime = null;
        } else {
            this.clockInDateTime = str;
        }
        if ((32768 & i) == 0) {
            this.clockOutDateTime = null;
        } else {
            this.clockOutDateTime = str2;
        }
        if ((65536 & i) == 0) {
            this.punchProcessType = null;
        } else {
            this.punchProcessType = punchProcessType;
        }
        if ((131072 & i) == 0) {
            this.geofenceSettings = null;
        } else {
            this.geofenceSettings = getGeofenceSettingsByWorkerResponse;
        }
        this.timecardAlerts = (262144 & i) == 0 ? CollectionsKt.emptyList() : list3;
        if ((524288 & i) == 0) {
            this.createdDateTime = null;
        } else {
            this.createdDateTime = str3;
        }
        this.breakPunchItems = (i & 1048576) == 0 ? CollectionsKt.emptyList() : list4;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public TimeClockHomeCardModel(Long l, PunchStatus punchStatus, PunchTypeItem punchTypeItem, PunchTypeItem punchTypeItem2, List<PunchTypeItem> punchItems, Long l2, Long l3, Long l4, Long l5, boolean z, boolean z2, boolean z3, List<Long> lastPunchRepairOrderIds, TimeClockHomeCardHeaderModel headerModel, String str, String str2, PunchProcessType punchProcessType, GetGeofenceSettingsByWorkerResponse getGeofenceSettingsByWorkerResponse, List<? extends TimecardAlert> timecardAlerts, String str3, List<PunchTypeItem> breakPunchItems) {
        Intrinsics.checkNotNullParameter(punchStatus, "punchStatus");
        Intrinsics.checkNotNullParameter(punchItems, "punchItems");
        Intrinsics.checkNotNullParameter(lastPunchRepairOrderIds, "lastPunchRepairOrderIds");
        Intrinsics.checkNotNullParameter(headerModel, "headerModel");
        Intrinsics.checkNotNullParameter(timecardAlerts, "timecardAlerts");
        Intrinsics.checkNotNullParameter(breakPunchItems, "breakPunchItems");
        this.timeCardId = l;
        this.punchStatus = punchStatus;
        this.punchTypeItem = punchTypeItem;
        this.previousPunchTypeItem = punchTypeItem2;
        this.punchItems = punchItems;
        this.totalHoursInSeconds = l2;
        this.workedHoursInSeconds = l3;
        this.paidBreakHoursInSeconds = l4;
        this.unpaidBreakHoursInSeconds = l5;
        this.isError = z;
        this.hasPastTimeCardActivePunch = z2;
        this.hasPastTimeCardActivePunchUnder8Hours = z3;
        this.lastPunchRepairOrderIds = lastPunchRepairOrderIds;
        this.headerModel = headerModel;
        this.clockInDateTime = str;
        this.clockOutDateTime = str2;
        this.punchProcessType = punchProcessType;
        this.geofenceSettings = getGeofenceSettingsByWorkerResponse;
        this.timecardAlerts = timecardAlerts;
        this.createdDateTime = str3;
        this.breakPunchItems = breakPunchItems;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @JvmStatic
    public static final /* synthetic */ void write$Self$timemanagement(TimeClockHomeCardModel self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
        if (output.shouldEncodeElementDefault(serialDesc, 0) || self.timeCardId != null) {
            output.encodeNullableSerializableElement(serialDesc, 0, LongSerializer.INSTANCE, self.timeCardId);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 1) || self.punchStatus != PunchStatus.ClockedOut) {
            output.encodeSerializableElement(serialDesc, 1, lazyArr[1].getValue(), self.punchStatus);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 2) || self.punchTypeItem != null) {
            output.encodeNullableSerializableElement(serialDesc, 2, PunchTypeItem$$serializer.INSTANCE, self.punchTypeItem);
        }
        int i = 3;
        if (output.shouldEncodeElementDefault(serialDesc, 3) || self.previousPunchTypeItem != null) {
            output.encodeNullableSerializableElement(serialDesc, 3, PunchTypeItem$$serializer.INSTANCE, self.previousPunchTypeItem);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 4) || !Intrinsics.areEqual(self.punchItems, CollectionsKt.emptyList())) {
            output.encodeSerializableElement(serialDesc, 4, lazyArr[4].getValue(), self.punchItems);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 5) || self.totalHoursInSeconds != null) {
            output.encodeNullableSerializableElement(serialDesc, 5, LongSerializer.INSTANCE, self.totalHoursInSeconds);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 6) || self.workedHoursInSeconds != null) {
            output.encodeNullableSerializableElement(serialDesc, 6, LongSerializer.INSTANCE, self.workedHoursInSeconds);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 7) || self.paidBreakHoursInSeconds != null) {
            output.encodeNullableSerializableElement(serialDesc, 7, LongSerializer.INSTANCE, self.paidBreakHoursInSeconds);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 8) || self.unpaidBreakHoursInSeconds != null) {
            output.encodeNullableSerializableElement(serialDesc, 8, LongSerializer.INSTANCE, self.unpaidBreakHoursInSeconds);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 9) || self.isError) {
            output.encodeBooleanElement(serialDesc, 9, self.isError);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 10) || self.hasPastTimeCardActivePunch) {
            output.encodeBooleanElement(serialDesc, 10, self.hasPastTimeCardActivePunch);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 11) || self.hasPastTimeCardActivePunchUnder8Hours) {
            output.encodeBooleanElement(serialDesc, 11, self.hasPastTimeCardActivePunchUnder8Hours);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 12) || !Intrinsics.areEqual(self.lastPunchRepairOrderIds, CollectionsKt.emptyList())) {
            output.encodeSerializableElement(serialDesc, 12, lazyArr[12].getValue(), self.lastPunchRepairOrderIds);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 13) || !Intrinsics.areEqual(self.headerModel, new TimeClockHomeCardHeaderModel((String) null, (String) (0 == true ? 1 : 0), i, (DefaultConstructorMarker) (0 == true ? 1 : 0)))) {
            output.encodeSerializableElement(serialDesc, 13, TimeClockHomeCardHeaderModel$$serializer.INSTANCE, self.headerModel);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 14) || self.clockInDateTime != null) {
            output.encodeNullableSerializableElement(serialDesc, 14, StringSerializer.INSTANCE, self.clockInDateTime);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 15) || self.clockOutDateTime != null) {
            output.encodeNullableSerializableElement(serialDesc, 15, StringSerializer.INSTANCE, self.clockOutDateTime);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 16) || self.punchProcessType != null) {
            output.encodeNullableSerializableElement(serialDesc, 16, lazyArr[16].getValue(), self.punchProcessType);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 17) || self.geofenceSettings != null) {
            output.encodeNullableSerializableElement(serialDesc, 17, GetGeofenceSettingsByWorkerResponse$$serializer.INSTANCE, self.geofenceSettings);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 18) || !Intrinsics.areEqual(self.timecardAlerts, CollectionsKt.emptyList())) {
            output.encodeSerializableElement(serialDesc, 18, lazyArr[18].getValue(), self.timecardAlerts);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 19) || self.createdDateTime != null) {
            output.encodeNullableSerializableElement(serialDesc, 19, StringSerializer.INSTANCE, self.createdDateTime);
        }
        if (!output.shouldEncodeElementDefault(serialDesc, 20) && Intrinsics.areEqual(self.breakPunchItems, CollectionsKt.emptyList())) {
            return;
        }
        output.encodeSerializableElement(serialDesc, 20, lazyArr[20].getValue(), self.breakPunchItems);
    }

    public final Long getTimeCardId() {
        return this.timeCardId;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ TimeClockHomeCardModel(Long l, PunchStatus punchStatus, PunchTypeItem punchTypeItem, PunchTypeItem punchTypeItem2, List list, Long l2, Long l3, Long l4, Long l5, boolean z, boolean z2, boolean z3, List list2, TimeClockHomeCardHeaderModel timeClockHomeCardHeaderModel, String str, String str2, PunchProcessType punchProcessType, GetGeofenceSettingsByWorkerResponse getGeofenceSettingsByWorkerResponse, List list3, String str3, List list4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        TimeClockHomeCardHeaderModel timeClockHomeCardHeaderModel2;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        Long l6 = (i & 1) != 0 ? null : l;
        PunchStatus punchStatus2 = (i & 2) != 0 ? PunchStatus.ClockedOut : punchStatus;
        PunchTypeItem punchTypeItem3 = (i & 4) != 0 ? null : punchTypeItem;
        PunchTypeItem punchTypeItem4 = (i & 8) != 0 ? null : punchTypeItem2;
        List listEmptyList = (i & 16) != 0 ? CollectionsKt.emptyList() : list;
        Long l7 = (i & 32) != 0 ? null : l2;
        Long l8 = (i & 64) != 0 ? null : l3;
        Long l9 = (i & 128) != 0 ? null : l4;
        Long l10 = (i & 256) != 0 ? null : l5;
        boolean z4 = (i & 512) != 0 ? false : z;
        boolean z5 = (i & 1024) != 0 ? false : z2;
        boolean z6 = (i & 2048) == 0 ? z3 : false;
        List listEmptyList2 = (i & 4096) != 0 ? CollectionsKt.emptyList() : list2;
        if ((i & 8192) != 0) {
            timeClockHomeCardHeaderModel2 = new TimeClockHomeCardHeaderModel((String) (objArr3 == true ? 1 : 0), (String) (objArr2 == true ? 1 : 0), 3, (DefaultConstructorMarker) (objArr == true ? 1 : 0));
        } else {
            timeClockHomeCardHeaderModel2 = timeClockHomeCardHeaderModel;
        }
        this(l6, punchStatus2, punchTypeItem3, punchTypeItem4, listEmptyList, l7, l8, l9, l10, z4, z5, z6, listEmptyList2, timeClockHomeCardHeaderModel2, (i & 16384) != 0 ? null : str, (i & 32768) != 0 ? null : str2, (i & 65536) != 0 ? null : punchProcessType, (i & 131072) != 0 ? null : getGeofenceSettingsByWorkerResponse, (i & 262144) != 0 ? CollectionsKt.emptyList() : list3, (i & 524288) == 0 ? str3 : null, (i & 1048576) != 0 ? CollectionsKt.emptyList() : list4);
    }

    public final PunchStatus getPunchStatus() {
        return this.punchStatus;
    }

    public final PunchTypeItem getPunchTypeItem() {
        return this.punchTypeItem;
    }

    public final PunchTypeItem getPreviousPunchTypeItem() {
        return this.previousPunchTypeItem;
    }

    public final List<PunchTypeItem> getPunchItems() {
        return this.punchItems;
    }

    public final Long getTotalHoursInSeconds() {
        return this.totalHoursInSeconds;
    }

    public final Long getWorkedHoursInSeconds() {
        return this.workedHoursInSeconds;
    }

    public final Long getPaidBreakHoursInSeconds() {
        return this.paidBreakHoursInSeconds;
    }

    public final Long getUnpaidBreakHoursInSeconds() {
        return this.unpaidBreakHoursInSeconds;
    }

    public final boolean isError() {
        return this.isError;
    }

    public final boolean getHasPastTimeCardActivePunch() {
        return this.hasPastTimeCardActivePunch;
    }

    public final boolean getHasPastTimeCardActivePunchUnder8Hours() {
        return this.hasPastTimeCardActivePunchUnder8Hours;
    }

    public final List<Long> getLastPunchRepairOrderIds() {
        return this.lastPunchRepairOrderIds;
    }

    public final TimeClockHomeCardHeaderModel getHeaderModel() {
        return this.headerModel;
    }

    public final String getClockInDateTime() {
        return this.clockInDateTime;
    }

    public final String getClockOutDateTime() {
        return this.clockOutDateTime;
    }

    public final PunchProcessType getPunchProcessType() {
        return this.punchProcessType;
    }

    public final GetGeofenceSettingsByWorkerResponse getGeofenceSettings() {
        return this.geofenceSettings;
    }

    public final List<TimecardAlert> getTimecardAlerts() {
        return this.timecardAlerts;
    }

    public final String getCreatedDateTime() {
        return this.createdDateTime;
    }

    public final List<PunchTypeItem> getBreakPunchItems() {
        return this.breakPunchItems;
    }
}
