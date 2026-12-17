package com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockCardContent;

import com.cccis.cccone.rfmobilex.timemanagement.timecards.service.ServerClock;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.util.TimeClockUtil;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockPunch.selectPunchType.PunchTypeItem;
import java.util.ArrayList;
import java.util.Collection;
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
import kotlin.ranges.RangesKt;
import kotlinx.datetime.LocalDateTime;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.SerializationConstructorMarker;

/* JADX INFO: compiled from: ClockedInContentViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 &2\u00020\u0001:\u0002&'B1\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tBC\b\u0010\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\b\u0010\u000eJ\u000f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0007HÆ\u0003J3\u0010\u0017\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0014\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001b\u001a\u00020\u000bHÖ\u0081\u0004J\n\u0010\u001c\u001a\u00020\u001dHÖ\u0081\u0004J%\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u00002\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020$H\u0001¢\u0006\u0002\b%R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006("}, d2 = {"Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockCardContent/TimeClockRingModel;", "", "segmentPositions", "", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockCardContent/TimeClockSegment;", "overflowSegmentPositions", "totalHoursInSeconds", "", "<init>", "(Ljava/util/List;Ljava/util/List;J)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/util/List;Ljava/util/List;JLkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getSegmentPositions", "()Ljava/util/List;", "getOverflowSegmentPositions", "getTotalHoursInSeconds", "()J", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$timemanagement", "Companion", "$serializer", "timemanagement"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public final /* data */ class TimeClockRingModel {
    private final List<TimeClockSegment> overflowSegmentPositions;
    private final List<TimeClockSegment> segmentPositions;
    private final long totalHoursInSeconds;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockCardContent.TimeClockRingModel$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return TimeClockRingModel._childSerializers$_anonymous_();
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockCardContent.TimeClockRingModel$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return TimeClockRingModel._childSerializers$_anonymous_$0();
        }
    }), null};

    public TimeClockRingModel() {
        this((List) null, (List) null, 0L, 7, (DefaultConstructorMarker) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return new ArrayListSerializer(TimeClockSegment$$serializer.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$0() {
        return new ArrayListSerializer(TimeClockSegment$$serializer.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TimeClockRingModel copy$default(TimeClockRingModel timeClockRingModel, List list, List list2, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            list = timeClockRingModel.segmentPositions;
        }
        if ((i & 2) != 0) {
            list2 = timeClockRingModel.overflowSegmentPositions;
        }
        if ((i & 4) != 0) {
            j = timeClockRingModel.totalHoursInSeconds;
        }
        return timeClockRingModel.copy(list, list2, j);
    }

    public final List<TimeClockSegment> component1() {
        return this.segmentPositions;
    }

    public final List<TimeClockSegment> component2() {
        return this.overflowSegmentPositions;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final long getTotalHoursInSeconds() {
        return this.totalHoursInSeconds;
    }

    public final TimeClockRingModel copy(List<TimeClockSegment> segmentPositions, List<TimeClockSegment> overflowSegmentPositions, long totalHoursInSeconds) {
        Intrinsics.checkNotNullParameter(segmentPositions, "segmentPositions");
        Intrinsics.checkNotNullParameter(overflowSegmentPositions, "overflowSegmentPositions");
        return new TimeClockRingModel(segmentPositions, overflowSegmentPositions, totalHoursInSeconds);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TimeClockRingModel)) {
            return false;
        }
        TimeClockRingModel timeClockRingModel = (TimeClockRingModel) other;
        return Intrinsics.areEqual(this.segmentPositions, timeClockRingModel.segmentPositions) && Intrinsics.areEqual(this.overflowSegmentPositions, timeClockRingModel.overflowSegmentPositions) && this.totalHoursInSeconds == timeClockRingModel.totalHoursInSeconds;
    }

    public int hashCode() {
        return (((this.segmentPositions.hashCode() * 31) + this.overflowSegmentPositions.hashCode()) * 31) + Long.hashCode(this.totalHoursInSeconds);
    }

    public String toString() {
        return "TimeClockRingModel(segmentPositions=" + this.segmentPositions + ", overflowSegmentPositions=" + this.overflowSegmentPositions + ", totalHoursInSeconds=" + this.totalHoursInSeconds + ")";
    }

    public /* synthetic */ TimeClockRingModel(int i, List list, List list2, long j, SerializationConstructorMarker serializationConstructorMarker) {
        this.segmentPositions = (i & 1) == 0 ? CollectionsKt.emptyList() : list;
        if ((i & 2) == 0) {
            this.overflowSegmentPositions = CollectionsKt.emptyList();
        } else {
            this.overflowSegmentPositions = list2;
        }
        if ((i & 4) == 0) {
            this.totalHoursInSeconds = 0L;
        } else {
            this.totalHoursInSeconds = j;
        }
    }

    public TimeClockRingModel(List<TimeClockSegment> segmentPositions, List<TimeClockSegment> overflowSegmentPositions, long j) {
        Intrinsics.checkNotNullParameter(segmentPositions, "segmentPositions");
        Intrinsics.checkNotNullParameter(overflowSegmentPositions, "overflowSegmentPositions");
        this.segmentPositions = segmentPositions;
        this.overflowSegmentPositions = overflowSegmentPositions;
        this.totalHoursInSeconds = j;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$timemanagement(TimeClockRingModel self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
        if (output.shouldEncodeElementDefault(serialDesc, 0) || !Intrinsics.areEqual(self.segmentPositions, CollectionsKt.emptyList())) {
            output.encodeSerializableElement(serialDesc, 0, lazyArr[0].getValue(), self.segmentPositions);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 1) || !Intrinsics.areEqual(self.overflowSegmentPositions, CollectionsKt.emptyList())) {
            output.encodeSerializableElement(serialDesc, 1, lazyArr[1].getValue(), self.overflowSegmentPositions);
        }
        if (!output.shouldEncodeElementDefault(serialDesc, 2) && self.totalHoursInSeconds == 0) {
            return;
        }
        output.encodeLongElement(serialDesc, 2, self.totalHoursInSeconds);
    }

    public /* synthetic */ TimeClockRingModel(List list, List list2, long j, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? CollectionsKt.emptyList() : list, (i & 2) != 0 ? CollectionsKt.emptyList() : list2, (i & 4) != 0 ? 0L : j);
    }

    public final List<TimeClockSegment> getSegmentPositions() {
        return this.segmentPositions;
    }

    public final List<TimeClockSegment> getOverflowSegmentPositions() {
        return this.overflowSegmentPositions;
    }

    public final long getTotalHoursInSeconds() {
        return this.totalHoursInSeconds;
    }

    /* JADX INFO: compiled from: ClockedInContentViewModel.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\t\u001a\u00020\nJ\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\f¨\u0006\r"}, d2 = {"Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockCardContent/TimeClockRingModel$Companion;", "", "<init>", "()V", "fromPunches", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockCardContent/TimeClockRingModel;", "punches", "", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockPunch/selectPunchType/PunchTypeItem;", "totalHoursInSeconds", "", "serializer", "Lkotlinx/serialization/KSerializer;", "timemanagement"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<TimeClockRingModel> serializer() {
            return TimeClockRingModel$$serializer.INSTANCE;
        }

        public final TimeClockRingModel fromPunches(List<PunchTypeItem> punches, long totalHoursInSeconds) {
            long differenceInSeconds;
            LocalDateTime localDateTimeNowUtc;
            double d;
            double d2;
            Intrinsics.checkNotNullParameter(punches, "punches");
            List listEmptyList = CollectionsKt.emptyList();
            List listEmptyList2 = CollectionsKt.emptyList();
            ArrayList<PunchTypeItem> arrayList = new ArrayList();
            for (Object obj : punches) {
                if (!((PunchTypeItem) obj).isVoided()) {
                    arrayList.add(obj);
                }
            }
            double d3 = 0.0d;
            double d4 = 0.0d;
            long j = 0;
            for (PunchTypeItem punchTypeItem : arrayList) {
                if (punchTypeItem.getDurationInSeconds() != null) {
                    differenceInSeconds = punchTypeItem.getDurationInSeconds().longValue();
                } else if (punchTypeItem.getPunchInDateTime() != null) {
                    LocalDateTime punchInDateTime = TimeClockUtil.INSTANCE.parsePunchInDateTime(punchTypeItem.getPunchInDateTime());
                    if (punchInDateTime == null) {
                        punchInDateTime = ServerClock.INSTANCE.nowUtc();
                    }
                    String punchOutDateTime = punchTypeItem.getPunchOutDateTime();
                    if (punchOutDateTime == null || (localDateTimeNowUtc = TimeClockUtil.INSTANCE.parsePunchInDateTime(punchOutDateTime)) == null) {
                        localDateTimeNowUtc = ServerClock.INSTANCE.nowUtc();
                    }
                    differenceInSeconds = TimeClockUtil.INSTANCE.getDifferenceInSeconds(punchInDateTime, localDateTimeNowUtc);
                } else {
                    differenceInSeconds = 0;
                }
                long j2 = j + differenceInSeconds;
                if (j >= 43200) {
                    double dCoerceAtMost = RangesKt.coerceAtMost((differenceInSeconds / 43200.0d) * 1.0d, 1.0d - d4);
                    if (dCoerceAtMost > 0.0d) {
                        d2 = d4 + dCoerceAtMost;
                        listEmptyList2 = CollectionsKt.plus((Collection<? extends TimeClockSegment>) listEmptyList2, new TimeClockSegment(punchTypeItem.getType(), punchTypeItem.getId(), d4, d2, dCoerceAtMost));
                        d4 = d2;
                    } else {
                        d = d4;
                        d4 = d;
                    }
                } else {
                    d = d4;
                    if (j2 <= 43200) {
                        double d5 = (differenceInSeconds / 43200.0d) * 1.0d;
                        double d6 = d3 + d5;
                        listEmptyList = CollectionsKt.plus((Collection<? extends TimeClockSegment>) listEmptyList, new TimeClockSegment(punchTypeItem.getType(), punchTypeItem.getId(), d3, d6, d5));
                        d3 = d6;
                        d4 = d;
                    } else {
                        long j3 = 43200 - j;
                        long j4 = differenceInSeconds - j3;
                        double d7 = (j3 / 43200.0d) * 1.0d;
                        double d8 = d3 + d7;
                        TimeClockSegment timeClockSegment = new TimeClockSegment(punchTypeItem.getType(), punchTypeItem.getId(), d3, d8, d7);
                        d3 = d8;
                        listEmptyList = CollectionsKt.plus((Collection<? extends TimeClockSegment>) listEmptyList, timeClockSegment);
                        double dCoerceAtMost2 = RangesKt.coerceAtMost((j4 / 43200.0d) * 1.0d, 1.0d);
                        d2 = d + dCoerceAtMost2;
                        listEmptyList2 = CollectionsKt.plus((Collection<? extends TimeClockSegment>) listEmptyList2, new TimeClockSegment(punchTypeItem.getType(), punchTypeItem.getId(), d, d2, dCoerceAtMost2));
                        d4 = d2;
                    }
                }
                j = j2;
            }
            return new TimeClockRingModel(listEmptyList, listEmptyList2, totalHoursInSeconds);
        }
    }
}
