package com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockCardContent;

import com.cccis.cccone.rfmobilex.timemanagement.timecards.service.ServerClock;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.util.TimeClockUtil;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockPunch.selectPunchType.PunchTypeItem;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockPunch.selectPunchType.PunchTypeItem$$serializer;
import com.cccis.cccone.xrfmobile.core.tracing.TracerKt;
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
import kotlin.uuid.Uuid;
import kotlinx.datetime.LocalDateTime;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;

/* JADX INFO: compiled from: ClockedInContentViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 B2\u00020\u0001:\u0002ABBe\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0006\u0012\b\b\u0002\u0010\f\u001a\u00020\u0006\u0012\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\b0\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012B\u007f\b\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0014\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0006\u0012\u0006\u0010\f\u001a\u00020\u0006\u0012\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u000e\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b\u0011\u0010\u0017J\b\u0010'\u001a\u00020\u0001H\u0016J\t\u0010(\u001a\u00020\u0003HÆ\u0003J\t\u0010)\u001a\u00020\u0003HÆ\u0003J\t\u0010*\u001a\u00020\u0006HÆ\u0003J\t\u0010+\u001a\u00020\bHÆ\u0003J\t\u0010,\u001a\u00020\u0003HÆ\u0003J\t\u0010-\u001a\u00020\u0003HÆ\u0003J\t\u0010.\u001a\u00020\u0006HÆ\u0003J\t\u0010/\u001a\u00020\u0006HÆ\u0003J\u000f\u00100\u001a\b\u0012\u0004\u0012\u00020\b0\u000eHÆ\u0003J\t\u00101\u001a\u00020\u0010HÆ\u0003Js\u00102\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00062\b\b\u0002\u0010\f\u001a\u00020\u00062\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\b0\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u0010HÆ\u0001J\u0014\u00103\u001a\u0002042\b\u00105\u001a\u0004\u0018\u000106HÖ\u0083\u0004J\n\u00107\u001a\u00020\u0014HÖ\u0081\u0004J\n\u00108\u001a\u00020\u0003HÖ\u0081\u0004J%\u00109\u001a\u00020:2\u0006\u0010;\u001a\u00020\u00002\u0006\u0010<\u001a\u00020=2\u0006\u0010>\u001a\u00020?H\u0001¢\u0006\u0002\b@R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0004\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0019R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0019R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0019R\u0011\u0010\u000b\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001cR\u0011\u0010\f\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001cR\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\b0\u000e¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0011\u0010\u000f\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&¨\u0006C"}, d2 = {"Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockCardContent/ClockedInContentModel;", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockCardContent/ITimeClockContentBaseModel;", "id", "", "type", "timeCardId", "", "punch", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockPunch/selectPunchType/PunchTypeItem;", "punchTitle", "timerText", "totalHoursInSeconds", "elapsedTimeInSeconds", "punchItems", "", "ringModel", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockCardContent/TimeClockRingModel;", "<init>", "(Ljava/lang/String;Ljava/lang/String;JLcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockPunch/selectPunchType/PunchTypeItem;Ljava/lang/String;Ljava/lang/String;JJLjava/util/List;Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockCardContent/TimeClockRingModel;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;JLcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockPunch/selectPunchType/PunchTypeItem;Ljava/lang/String;Ljava/lang/String;JJLjava/util/List;Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockCardContent/TimeClockRingModel;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getId", "()Ljava/lang/String;", "getType", "getTimeCardId", "()J", "getPunch", "()Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockPunch/selectPunchType/PunchTypeItem;", "getPunchTitle", "getTimerText", "getTotalHoursInSeconds", "getElapsedTimeInSeconds", "getPunchItems", "()Ljava/util/List;", "getRingModel", "()Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockCardContent/TimeClockRingModel;", "refresh", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "equals", "", "other", "", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$timemanagement", "$serializer", "Companion", "timemanagement"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public final /* data */ class ClockedInContentModel implements ITimeClockContentBaseModel {
    private final long elapsedTimeInSeconds;
    private final String id;
    private final PunchTypeItem punch;
    private final List<PunchTypeItem> punchItems;
    private final String punchTitle;
    private final TimeClockRingModel ringModel;
    private final long timeCardId;
    private final String timerText;
    private final long totalHoursInSeconds;
    private final String type;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {null, null, null, null, null, null, null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockCardContent.ClockedInContentModel$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return ClockedInContentModel._childSerializers$_anonymous_();
        }
    }), null};

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return new ArrayListSerializer(PunchTypeItem$$serializer.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ClockedInContentModel copy$default(ClockedInContentModel clockedInContentModel, String str, String str2, long j, PunchTypeItem punchTypeItem, String str3, String str4, long j2, long j3, List list, TimeClockRingModel timeClockRingModel, int i, Object obj) {
        if ((i & 1) != 0) {
            str = clockedInContentModel.id;
        }
        return clockedInContentModel.copy(str, (i & 2) != 0 ? clockedInContentModel.type : str2, (i & 4) != 0 ? clockedInContentModel.timeCardId : j, (i & 8) != 0 ? clockedInContentModel.punch : punchTypeItem, (i & 16) != 0 ? clockedInContentModel.punchTitle : str3, (i & 32) != 0 ? clockedInContentModel.timerText : str4, (i & 64) != 0 ? clockedInContentModel.totalHoursInSeconds : j2, (i & 128) != 0 ? clockedInContentModel.elapsedTimeInSeconds : j3, (i & 256) != 0 ? clockedInContentModel.punchItems : list, (i & 512) != 0 ? clockedInContentModel.ringModel : timeClockRingModel);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final TimeClockRingModel getRingModel() {
        return this.ringModel;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final long getTimeCardId() {
        return this.timeCardId;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final PunchTypeItem getPunch() {
        return this.punch;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getPunchTitle() {
        return this.punchTitle;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getTimerText() {
        return this.timerText;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final long getTotalHoursInSeconds() {
        return this.totalHoursInSeconds;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final long getElapsedTimeInSeconds() {
        return this.elapsedTimeInSeconds;
    }

    public final List<PunchTypeItem> component9() {
        return this.punchItems;
    }

    public final ClockedInContentModel copy(String id, String type, long timeCardId, PunchTypeItem punch, String punchTitle, String timerText, long totalHoursInSeconds, long elapsedTimeInSeconds, List<PunchTypeItem> punchItems, TimeClockRingModel ringModel) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(punch, "punch");
        Intrinsics.checkNotNullParameter(punchTitle, "punchTitle");
        Intrinsics.checkNotNullParameter(timerText, "timerText");
        Intrinsics.checkNotNullParameter(punchItems, "punchItems");
        Intrinsics.checkNotNullParameter(ringModel, "ringModel");
        return new ClockedInContentModel(id, type, timeCardId, punch, punchTitle, timerText, totalHoursInSeconds, elapsedTimeInSeconds, punchItems, ringModel);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ClockedInContentModel)) {
            return false;
        }
        ClockedInContentModel clockedInContentModel = (ClockedInContentModel) other;
        return Intrinsics.areEqual(this.id, clockedInContentModel.id) && Intrinsics.areEqual(this.type, clockedInContentModel.type) && this.timeCardId == clockedInContentModel.timeCardId && Intrinsics.areEqual(this.punch, clockedInContentModel.punch) && Intrinsics.areEqual(this.punchTitle, clockedInContentModel.punchTitle) && Intrinsics.areEqual(this.timerText, clockedInContentModel.timerText) && this.totalHoursInSeconds == clockedInContentModel.totalHoursInSeconds && this.elapsedTimeInSeconds == clockedInContentModel.elapsedTimeInSeconds && Intrinsics.areEqual(this.punchItems, clockedInContentModel.punchItems) && Intrinsics.areEqual(this.ringModel, clockedInContentModel.ringModel);
    }

    public int hashCode() {
        return (((((((((((((((((this.id.hashCode() * 31) + this.type.hashCode()) * 31) + Long.hashCode(this.timeCardId)) * 31) + this.punch.hashCode()) * 31) + this.punchTitle.hashCode()) * 31) + this.timerText.hashCode()) * 31) + Long.hashCode(this.totalHoursInSeconds)) * 31) + Long.hashCode(this.elapsedTimeInSeconds)) * 31) + this.punchItems.hashCode()) * 31) + this.ringModel.hashCode();
    }

    public String toString() {
        return "ClockedInContentModel(id=" + this.id + ", type=" + this.type + ", timeCardId=" + this.timeCardId + ", punch=" + this.punch + ", punchTitle=" + this.punchTitle + ", timerText=" + this.timerText + ", totalHoursInSeconds=" + this.totalHoursInSeconds + ", elapsedTimeInSeconds=" + this.elapsedTimeInSeconds + ", punchItems=" + this.punchItems + ", ringModel=" + this.ringModel + ")";
    }

    /* JADX INFO: compiled from: ClockedInContentViewModel.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockCardContent/ClockedInContentModel$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockCardContent/ClockedInContentModel;", "timemanagement"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<ClockedInContentModel> serializer() {
            return ClockedInContentModel$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ ClockedInContentModel(int i, String str, String str2, long j, PunchTypeItem punchTypeItem, String str3, String str4, long j2, long j3, List list, TimeClockRingModel timeClockRingModel, SerializationConstructorMarker serializationConstructorMarker) {
        if (543 != (i & 543)) {
            PluginExceptionsKt.throwMissingFieldException(i, 543, ClockedInContentModel$$serializer.INSTANCE.getDescriptor());
        }
        this.id = str;
        this.type = str2;
        this.timeCardId = j;
        this.punch = punchTypeItem;
        this.punchTitle = str3;
        if ((i & 32) == 0) {
            this.timerText = "0h 0m 0s";
        } else {
            this.timerText = str4;
        }
        if ((i & 64) == 0) {
            this.totalHoursInSeconds = 0L;
        } else {
            this.totalHoursInSeconds = j2;
        }
        if ((i & 128) == 0) {
            this.elapsedTimeInSeconds = 0L;
        } else {
            this.elapsedTimeInSeconds = j3;
        }
        if ((i & 256) == 0) {
            this.punchItems = CollectionsKt.emptyList();
        } else {
            this.punchItems = list;
        }
        this.ringModel = timeClockRingModel;
    }

    public ClockedInContentModel(String id, String type, long j, PunchTypeItem punch, String punchTitle, String timerText, long j2, long j3, List<PunchTypeItem> punchItems, TimeClockRingModel ringModel) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(punch, "punch");
        Intrinsics.checkNotNullParameter(punchTitle, "punchTitle");
        Intrinsics.checkNotNullParameter(timerText, "timerText");
        Intrinsics.checkNotNullParameter(punchItems, "punchItems");
        Intrinsics.checkNotNullParameter(ringModel, "ringModel");
        this.id = id;
        this.type = type;
        this.timeCardId = j;
        this.punch = punch;
        this.punchTitle = punchTitle;
        this.timerText = timerText;
        this.totalHoursInSeconds = j2;
        this.elapsedTimeInSeconds = j3;
        this.punchItems = punchItems;
        this.ringModel = ringModel;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$timemanagement(ClockedInContentModel self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
        output.encodeStringElement(serialDesc, 0, self.getId());
        output.encodeStringElement(serialDesc, 1, self.getType());
        output.encodeLongElement(serialDesc, 2, self.timeCardId);
        output.encodeSerializableElement(serialDesc, 3, PunchTypeItem$$serializer.INSTANCE, self.punch);
        output.encodeStringElement(serialDesc, 4, self.punchTitle);
        if (output.shouldEncodeElementDefault(serialDesc, 5) || !Intrinsics.areEqual(self.timerText, "0h 0m 0s")) {
            output.encodeStringElement(serialDesc, 5, self.timerText);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 6) || self.totalHoursInSeconds != 0) {
            output.encodeLongElement(serialDesc, 6, self.totalHoursInSeconds);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 7) || self.elapsedTimeInSeconds != 0) {
            output.encodeLongElement(serialDesc, 7, self.elapsedTimeInSeconds);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 8) || !Intrinsics.areEqual(self.punchItems, CollectionsKt.emptyList())) {
            output.encodeSerializableElement(serialDesc, 8, lazyArr[8].getValue(), self.punchItems);
        }
        output.encodeSerializableElement(serialDesc, 9, TimeClockRingModel$$serializer.INSTANCE, self.ringModel);
    }

    @Override // com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockCardContent.ITimeClockContentBaseModel
    public String getId() {
        return this.id;
    }

    @Override // com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockCardContent.ITimeClockContentBaseModel
    public String getType() {
        return this.type;
    }

    public final long getTimeCardId() {
        return this.timeCardId;
    }

    public final PunchTypeItem getPunch() {
        return this.punch;
    }

    public final String getPunchTitle() {
        return this.punchTitle;
    }

    public /* synthetic */ ClockedInContentModel(String str, String str2, long j, PunchTypeItem punchTypeItem, String str3, String str4, long j2, long j3, List list, TimeClockRingModel timeClockRingModel, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, j, punchTypeItem, str3, (i & 32) != 0 ? "0h 0m 0s" : str4, (i & 64) != 0 ? 0L : j2, (i & 128) != 0 ? 0L : j3, (i & 256) != 0 ? CollectionsKt.emptyList() : list, timeClockRingModel);
    }

    public final String getTimerText() {
        return this.timerText;
    }

    public final long getTotalHoursInSeconds() {
        return this.totalHoursInSeconds;
    }

    public final long getElapsedTimeInSeconds() {
        return this.elapsedTimeInSeconds;
    }

    public final List<PunchTypeItem> getPunchItems() {
        return this.punchItems;
    }

    public final TimeClockRingModel getRingModel() {
        return this.ringModel;
    }

    @Override // com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockCardContent.ITimeClockContentBaseModel
    public ITimeClockContentBaseModel refresh() {
        long differenceInSeconds;
        long j;
        if (this.punch.getPunchInDateTime() != null) {
            try {
                LocalDateTime punchInDateTime = TimeClockUtil.INSTANCE.parsePunchInDateTime(this.punch.getPunchInDateTime());
                if (punchInDateTime == null) {
                    punchInDateTime = ServerClock.INSTANCE.nowUtc();
                }
                differenceInSeconds = TimeClockUtil.INSTANCE.getDifferenceInSeconds(punchInDateTime, ServerClock.INSTANCE.nowUtc());
            } catch (Exception e) {
                TracerKt.getTracerX().traceWarning("Unable to calculate elapsed time for punch: " + e.getMessage());
                differenceInSeconds = 0L;
            }
            j = differenceInSeconds;
        } else {
            j = 0;
        }
        return copy$default(this, Uuid.INSTANCE.random().toString(), null, 0L, null, null, TimeClockUtil.INSTANCE.formattedTotalHours(Long.valueOf(j)), this.totalHoursInSeconds + RangesKt.coerceAtLeast(j - this.elapsedTimeInSeconds, 0L), j, null, null, 798, null);
    }
}
