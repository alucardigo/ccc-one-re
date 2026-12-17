package com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timecardDetail;

import androidx.core.app.FrameMetricsAggregator;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.domainObjects.TimecardAlert;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockPunch.selectPunchType.PunchTypeItem;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockPunch.selectPunchType.PunchTypeItem$$serializer;
import com.google.firebase.messaging.Constants;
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
import kotlin.jvm.internal.Reflection;
import kotlinx.serialization.ContextualSerializer;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.LongSerializer;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: compiled from: TimeCardDetailModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001e\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 D2\u00020\u0001:\u0002CDB\u0083\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0005\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0005\u0012\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\u0005\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0013\u0010\u0014B\u008d\u0001\b\u0010\u0012\u0006\u0010\u0015\u001a\u00020\u0016\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0005\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u0005\u0012\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u0005\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018¢\u0006\u0004\b\u0013\u0010\u0019J\u0010\u0010+\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u001bJ\u000f\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000f\u0010/\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0005HÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000f\u00101\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0005HÆ\u0003J\u000f\u00102\u001a\b\u0012\u0004\u0012\u00020\u00100\u0005HÆ\u0003J\u000b\u00103\u001a\u0004\u0018\u00010\u0012HÆ\u0003J\u008a\u0001\u00104\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00052\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00052\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\u00052\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÆ\u0001¢\u0006\u0002\u00105J\u0014\u00106\u001a\u0002072\b\u00108\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u00109\u001a\u00020\u0016HÖ\u0081\u0004J\n\u0010:\u001a\u00020\bHÖ\u0081\u0004J%\u0010;\u001a\u00020<2\u0006\u0010=\u001a\u00020\u00002\u0006\u0010>\u001a\u00020?2\u0006\u0010@\u001a\u00020AH\u0001¢\u0006\u0002\bBR\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u001c\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0013\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b!\u0010 R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0005¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001eR\u0013\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0005¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u001eR\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\u0005¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u001eR\u001e\u0010\u0011\u001a\u0004\u0018\u00010\u00128\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b'\u0010(\u001a\u0004\b)\u0010*¨\u0006E"}, d2 = {"Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timecardDetail/TimeCardDetailModel;", "", "timeCardId", "", "punchItems", "", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockPunch/selectPunchType/PunchTypeItem;", "clockInDateTime", "", "clockOutDateTime", "calendarDateItems", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timecardDetail/TimeCardDetailCalendarDateItem;", "selectedDateItem", "punchHistoryItems", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timecardDetail/IPunchHistoryItem;", "timecardAlerts", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/TimecardAlert;", Constants.IPC_BUNDLE_KEY_SEND_ERROR, "", "<init>", "(Ljava/lang/Long;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timecardDetail/TimeCardDetailCalendarDateItem;Ljava/util/List;Ljava/util/List;Ljava/lang/Throwable;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/Long;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timecardDetail/TimeCardDetailCalendarDateItem;Ljava/util/List;Ljava/util/List;Ljava/lang/Throwable;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getTimeCardId", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getPunchItems", "()Ljava/util/List;", "getClockInDateTime", "()Ljava/lang/String;", "getClockOutDateTime", "getCalendarDateItems", "getSelectedDateItem", "()Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timecardDetail/TimeCardDetailCalendarDateItem;", "getPunchHistoryItems", "getTimecardAlerts", "getError$annotations", "()V", "getError", "()Ljava/lang/Throwable;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/Long;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timecardDetail/TimeCardDetailCalendarDateItem;Ljava/util/List;Ljava/util/List;Ljava/lang/Throwable;)Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timecardDetail/TimeCardDetailModel;", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$timemanagement", "$serializer", "Companion", "timemanagement"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public final /* data */ class TimeCardDetailModel {
    private final List<TimeCardDetailCalendarDateItem> calendarDateItems;
    private final String clockInDateTime;
    private final String clockOutDateTime;
    private final Throwable error;
    private final List<IPunchHistoryItem> punchHistoryItems;
    private final List<PunchTypeItem> punchItems;
    private final TimeCardDetailCalendarDateItem selectedDateItem;
    private final Long timeCardId;
    private final List<TimecardAlert> timecardAlerts;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timecardDetail.TimeCardDetailModel$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return TimeCardDetailModel._childSerializers$_anonymous_();
        }
    }), null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timecardDetail.TimeCardDetailModel$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return TimeCardDetailModel._childSerializers$_anonymous_$0();
        }
    }), null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timecardDetail.TimeCardDetailModel$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return TimeCardDetailModel._childSerializers$_anonymous_$1();
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timecardDetail.TimeCardDetailModel$$ExternalSyntheticLambda3
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return TimeCardDetailModel._childSerializers$_anonymous_$2();
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timecardDetail.TimeCardDetailModel$$ExternalSyntheticLambda4
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return TimeCardDetailModel._childSerializers$_anonymous_$3();
        }
    })};

    public TimeCardDetailModel() {
        this((Long) null, (List) null, (String) null, (String) null, (List) null, (TimeCardDetailCalendarDateItem) null, (List) null, (List) null, (Throwable) null, FrameMetricsAggregator.EVERY_DURATION, (DefaultConstructorMarker) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return new ArrayListSerializer(PunchTypeItem$$serializer.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$0() {
        return new ArrayListSerializer(TimeCardDetailCalendarDateItem$$serializer.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$1() {
        return new ArrayListSerializer(IPunchHistoryItem.INSTANCE.serializer());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$2() {
        return new ArrayListSerializer(TimecardAlert.INSTANCE.serializer());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$3() {
        return new ContextualSerializer(Reflection.getOrCreateKotlinClass(Throwable.class), null, new KSerializer[0]);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TimeCardDetailModel copy$default(TimeCardDetailModel timeCardDetailModel, Long l, List list, String str, String str2, List list2, TimeCardDetailCalendarDateItem timeCardDetailCalendarDateItem, List list3, List list4, Throwable th, int i, Object obj) {
        if ((i & 1) != 0) {
            l = timeCardDetailModel.timeCardId;
        }
        if ((i & 2) != 0) {
            list = timeCardDetailModel.punchItems;
        }
        if ((i & 4) != 0) {
            str = timeCardDetailModel.clockInDateTime;
        }
        if ((i & 8) != 0) {
            str2 = timeCardDetailModel.clockOutDateTime;
        }
        if ((i & 16) != 0) {
            list2 = timeCardDetailModel.calendarDateItems;
        }
        if ((i & 32) != 0) {
            timeCardDetailCalendarDateItem = timeCardDetailModel.selectedDateItem;
        }
        if ((i & 64) != 0) {
            list3 = timeCardDetailModel.punchHistoryItems;
        }
        if ((i & 128) != 0) {
            list4 = timeCardDetailModel.timecardAlerts;
        }
        if ((i & 256) != 0) {
            th = timeCardDetailModel.error;
        }
        List list5 = list4;
        Throwable th2 = th;
        TimeCardDetailCalendarDateItem timeCardDetailCalendarDateItem2 = timeCardDetailCalendarDateItem;
        List list6 = list3;
        List list7 = list2;
        String str3 = str;
        return timeCardDetailModel.copy(l, list, str3, str2, list7, timeCardDetailCalendarDateItem2, list6, list5, th2);
    }

    public static /* synthetic */ void getError$annotations() {
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Long getTimeCardId() {
        return this.timeCardId;
    }

    public final List<PunchTypeItem> component2() {
        return this.punchItems;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getClockInDateTime() {
        return this.clockInDateTime;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getClockOutDateTime() {
        return this.clockOutDateTime;
    }

    public final List<TimeCardDetailCalendarDateItem> component5() {
        return this.calendarDateItems;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final TimeCardDetailCalendarDateItem getSelectedDateItem() {
        return this.selectedDateItem;
    }

    public final List<IPunchHistoryItem> component7() {
        return this.punchHistoryItems;
    }

    public final List<TimecardAlert> component8() {
        return this.timecardAlerts;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final Throwable getError() {
        return this.error;
    }

    public final TimeCardDetailModel copy(Long timeCardId, List<PunchTypeItem> punchItems, String clockInDateTime, String clockOutDateTime, List<TimeCardDetailCalendarDateItem> calendarDateItems, TimeCardDetailCalendarDateItem selectedDateItem, List<? extends IPunchHistoryItem> punchHistoryItems, List<? extends TimecardAlert> timecardAlerts, Throwable error) {
        Intrinsics.checkNotNullParameter(punchItems, "punchItems");
        Intrinsics.checkNotNullParameter(calendarDateItems, "calendarDateItems");
        Intrinsics.checkNotNullParameter(punchHistoryItems, "punchHistoryItems");
        Intrinsics.checkNotNullParameter(timecardAlerts, "timecardAlerts");
        return new TimeCardDetailModel(timeCardId, punchItems, clockInDateTime, clockOutDateTime, calendarDateItems, selectedDateItem, punchHistoryItems, timecardAlerts, error);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TimeCardDetailModel)) {
            return false;
        }
        TimeCardDetailModel timeCardDetailModel = (TimeCardDetailModel) other;
        return Intrinsics.areEqual(this.timeCardId, timeCardDetailModel.timeCardId) && Intrinsics.areEqual(this.punchItems, timeCardDetailModel.punchItems) && Intrinsics.areEqual(this.clockInDateTime, timeCardDetailModel.clockInDateTime) && Intrinsics.areEqual(this.clockOutDateTime, timeCardDetailModel.clockOutDateTime) && Intrinsics.areEqual(this.calendarDateItems, timeCardDetailModel.calendarDateItems) && Intrinsics.areEqual(this.selectedDateItem, timeCardDetailModel.selectedDateItem) && Intrinsics.areEqual(this.punchHistoryItems, timeCardDetailModel.punchHistoryItems) && Intrinsics.areEqual(this.timecardAlerts, timeCardDetailModel.timecardAlerts) && Intrinsics.areEqual(this.error, timeCardDetailModel.error);
    }

    public int hashCode() {
        Long l = this.timeCardId;
        int iHashCode = (((l == null ? 0 : l.hashCode()) * 31) + this.punchItems.hashCode()) * 31;
        String str = this.clockInDateTime;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.clockOutDateTime;
        int iHashCode3 = (((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.calendarDateItems.hashCode()) * 31;
        TimeCardDetailCalendarDateItem timeCardDetailCalendarDateItem = this.selectedDateItem;
        int iHashCode4 = (((((iHashCode3 + (timeCardDetailCalendarDateItem == null ? 0 : timeCardDetailCalendarDateItem.hashCode())) * 31) + this.punchHistoryItems.hashCode()) * 31) + this.timecardAlerts.hashCode()) * 31;
        Throwable th = this.error;
        return iHashCode4 + (th != null ? th.hashCode() : 0);
    }

    public String toString() {
        return "TimeCardDetailModel(timeCardId=" + this.timeCardId + ", punchItems=" + this.punchItems + ", clockInDateTime=" + this.clockInDateTime + ", clockOutDateTime=" + this.clockOutDateTime + ", calendarDateItems=" + this.calendarDateItems + ", selectedDateItem=" + this.selectedDateItem + ", punchHistoryItems=" + this.punchHistoryItems + ", timecardAlerts=" + this.timecardAlerts + ", error=" + this.error + ")";
    }

    /* JADX INFO: compiled from: TimeCardDetailModel.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timecardDetail/TimeCardDetailModel$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timecardDetail/TimeCardDetailModel;", "timemanagement"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<TimeCardDetailModel> serializer() {
            return TimeCardDetailModel$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ TimeCardDetailModel(int i, Long l, List list, String str, String str2, List list2, TimeCardDetailCalendarDateItem timeCardDetailCalendarDateItem, List list3, List list4, Throwable th, SerializationConstructorMarker serializationConstructorMarker) {
        if ((i & 1) == 0) {
            this.timeCardId = null;
        } else {
            this.timeCardId = l;
        }
        if ((i & 2) == 0) {
            this.punchItems = CollectionsKt.emptyList();
        } else {
            this.punchItems = list;
        }
        if ((i & 4) == 0) {
            this.clockInDateTime = null;
        } else {
            this.clockInDateTime = str;
        }
        if ((i & 8) == 0) {
            this.clockOutDateTime = null;
        } else {
            this.clockOutDateTime = str2;
        }
        if ((i & 16) == 0) {
            this.calendarDateItems = CollectionsKt.emptyList();
        } else {
            this.calendarDateItems = list2;
        }
        if ((i & 32) == 0) {
            this.selectedDateItem = null;
        } else {
            this.selectedDateItem = timeCardDetailCalendarDateItem;
        }
        if ((i & 64) == 0) {
            this.punchHistoryItems = CollectionsKt.emptyList();
        } else {
            this.punchHistoryItems = list3;
        }
        if ((i & 128) == 0) {
            this.timecardAlerts = CollectionsKt.emptyList();
        } else {
            this.timecardAlerts = list4;
        }
        if ((i & 256) == 0) {
            this.error = null;
        } else {
            this.error = th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public TimeCardDetailModel(Long l, List<PunchTypeItem> punchItems, String str, String str2, List<TimeCardDetailCalendarDateItem> calendarDateItems, TimeCardDetailCalendarDateItem timeCardDetailCalendarDateItem, List<? extends IPunchHistoryItem> punchHistoryItems, List<? extends TimecardAlert> timecardAlerts, Throwable th) {
        Intrinsics.checkNotNullParameter(punchItems, "punchItems");
        Intrinsics.checkNotNullParameter(calendarDateItems, "calendarDateItems");
        Intrinsics.checkNotNullParameter(punchHistoryItems, "punchHistoryItems");
        Intrinsics.checkNotNullParameter(timecardAlerts, "timecardAlerts");
        this.timeCardId = l;
        this.punchItems = punchItems;
        this.clockInDateTime = str;
        this.clockOutDateTime = str2;
        this.calendarDateItems = calendarDateItems;
        this.selectedDateItem = timeCardDetailCalendarDateItem;
        this.punchHistoryItems = punchHistoryItems;
        this.timecardAlerts = timecardAlerts;
        this.error = th;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$timemanagement(TimeCardDetailModel self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
        if (output.shouldEncodeElementDefault(serialDesc, 0) || self.timeCardId != null) {
            output.encodeNullableSerializableElement(serialDesc, 0, LongSerializer.INSTANCE, self.timeCardId);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 1) || !Intrinsics.areEqual(self.punchItems, CollectionsKt.emptyList())) {
            output.encodeSerializableElement(serialDesc, 1, lazyArr[1].getValue(), self.punchItems);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 2) || self.clockInDateTime != null) {
            output.encodeNullableSerializableElement(serialDesc, 2, StringSerializer.INSTANCE, self.clockInDateTime);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 3) || self.clockOutDateTime != null) {
            output.encodeNullableSerializableElement(serialDesc, 3, StringSerializer.INSTANCE, self.clockOutDateTime);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 4) || !Intrinsics.areEqual(self.calendarDateItems, CollectionsKt.emptyList())) {
            output.encodeSerializableElement(serialDesc, 4, lazyArr[4].getValue(), self.calendarDateItems);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 5) || self.selectedDateItem != null) {
            output.encodeNullableSerializableElement(serialDesc, 5, TimeCardDetailCalendarDateItem$$serializer.INSTANCE, self.selectedDateItem);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 6) || !Intrinsics.areEqual(self.punchHistoryItems, CollectionsKt.emptyList())) {
            output.encodeSerializableElement(serialDesc, 6, lazyArr[6].getValue(), self.punchHistoryItems);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 7) || !Intrinsics.areEqual(self.timecardAlerts, CollectionsKt.emptyList())) {
            output.encodeSerializableElement(serialDesc, 7, lazyArr[7].getValue(), self.timecardAlerts);
        }
        if (!output.shouldEncodeElementDefault(serialDesc, 8) && self.error == null) {
            return;
        }
        output.encodeNullableSerializableElement(serialDesc, 8, lazyArr[8].getValue(), self.error);
    }

    public final Long getTimeCardId() {
        return this.timeCardId;
    }

    public /* synthetic */ TimeCardDetailModel(Long l, List list, String str, String str2, List list2, TimeCardDetailCalendarDateItem timeCardDetailCalendarDateItem, List list3, List list4, Throwable th, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : l, (i & 2) != 0 ? CollectionsKt.emptyList() : list, (i & 4) != 0 ? null : str, (i & 8) != 0 ? null : str2, (i & 16) != 0 ? CollectionsKt.emptyList() : list2, (i & 32) != 0 ? null : timeCardDetailCalendarDateItem, (i & 64) != 0 ? CollectionsKt.emptyList() : list3, (i & 128) != 0 ? CollectionsKt.emptyList() : list4, (i & 256) != 0 ? null : th);
    }

    public final List<PunchTypeItem> getPunchItems() {
        return this.punchItems;
    }

    public final String getClockInDateTime() {
        return this.clockInDateTime;
    }

    public final String getClockOutDateTime() {
        return this.clockOutDateTime;
    }

    public final List<TimeCardDetailCalendarDateItem> getCalendarDateItems() {
        return this.calendarDateItems;
    }

    public final TimeCardDetailCalendarDateItem getSelectedDateItem() {
        return this.selectedDateItem;
    }

    public final List<IPunchHistoryItem> getPunchHistoryItems() {
        return this.punchHistoryItems;
    }

    public final List<TimecardAlert> getTimecardAlerts() {
        return this.timecardAlerts;
    }

    public final Throwable getError() {
        return this.error;
    }
}
