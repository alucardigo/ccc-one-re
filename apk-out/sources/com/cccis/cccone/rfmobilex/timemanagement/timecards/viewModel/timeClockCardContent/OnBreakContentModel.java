package com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockCardContent;

import com.cccis.cccone.rfmobilex.timemanagement.timecards.service.ServerClock;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.util.TimeClockUtil;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockPunch.selectPunchType.PunchTypeItem;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockPunch.selectPunchType.PunchTypeItem$$serializer;
import com.cccis.cccone.xrfmobile.core.tracing.TracerKt;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.uuid.Uuid;
import kotlinx.datetime.LocalDateTime;
import kotlinx.datetime.serializers.LocalDateTimeSerializer;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;

/* JADX INFO: compiled from: OnBreakContentViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b&\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 N2\u00020\u0001:\u0002MNB\u008b\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\f\u001a\u00020\r\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0013\u0012\u0006\u0010\u0014\u001a\u00020\u0015¢\u0006\u0004\b\u0016\u0010\u0017B\u0099\u0001\b\u0010\u0012\u0006\u0010\u0018\u001a\u00020\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u0006\u0012\u0006\u0010\u000f\u001a\u00020\u0006\u0012\u0006\u0010\u0010\u001a\u00020\u0006\u0012\u0006\u0010\u0011\u001a\u00020\u0006\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u001b¢\u0006\u0004\b\u0016\u0010\u001cJ\b\u00100\u001a\u00020\u0001H\u0016J\t\u00101\u001a\u00020\u0003HÆ\u0003J\t\u00102\u001a\u00020\u0003HÆ\u0003J\t\u00103\u001a\u00020\u0006HÆ\u0003J\t\u00104\u001a\u00020\bHÆ\u0003J\u000b\u00105\u001a\u0004\u0018\u00010\bHÆ\u0003J\t\u00106\u001a\u00020\u0003HÆ\u0003J\t\u00107\u001a\u00020\u0003HÆ\u0003J\t\u00108\u001a\u00020\rHÆ\u0003J\t\u00109\u001a\u00020\u0006HÆ\u0003J\t\u0010:\u001a\u00020\u0006HÆ\u0003J\t\u0010;\u001a\u00020\u0006HÆ\u0003J\t\u0010<\u001a\u00020\u0006HÆ\u0003J\t\u0010=\u001a\u00020\u0013HÆ\u0003J\t\u0010>\u001a\u00020\u0015HÆ\u0003J\u0097\u0001\u0010?\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u00062\b\b\u0002\u0010\u000f\u001a\u00020\u00062\b\b\u0002\u0010\u0010\u001a\u00020\u00062\b\b\u0002\u0010\u0011\u001a\u00020\u00062\b\b\u0002\u0010\u0012\u001a\u00020\u00132\b\b\u0002\u0010\u0014\u001a\u00020\u0015HÆ\u0001J\u0014\u0010@\u001a\u00020\r2\b\u0010A\u001a\u0004\u0018\u00010BHÖ\u0083\u0004J\n\u0010C\u001a\u00020\u0019HÖ\u0081\u0004J\n\u0010D\u001a\u00020\u0003HÖ\u0081\u0004J%\u0010E\u001a\u00020F2\u0006\u0010G\u001a\u00020\u00002\u0006\u0010H\u001a\u00020I2\u0006\u0010J\u001a\u00020KH\u0001¢\u0006\u0002\bLR\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0014\u0010\u0004\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001eR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0013\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b$\u0010#R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u001eR\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u001eR\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010'R\u0011\u0010\u000e\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b(\u0010!R\u0011\u0010\u000f\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b)\u0010!R\u0011\u0010\u0010\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b*\u0010!R\u0011\u0010\u0011\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b+\u0010!R\u0011\u0010\u0012\u001a\u00020\u0013¢\u0006\b\n\u0000\u001a\u0004\b,\u0010-R\u0011\u0010\u0014\u001a\u00020\u0015¢\u0006\b\n\u0000\u001a\u0004\b.\u0010/¨\u0006O"}, d2 = {"Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockCardContent/OnBreakContentModel;", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockCardContent/ITimeClockContentBaseModel;", "id", "", "type", "timeCardId", "", "punchTypeItem", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockPunch/selectPunchType/PunchTypeItem;", "previousPunchTypeItem", "timerText", "durationText", "isDurationExceeded", "", "duration", "remainingTimeInSeconds", "exceededTimeInSeconds", "elapsedTimeInSeconds", "progress", "", "punchInDateTime", "Lkotlinx/datetime/LocalDateTime;", "<init>", "(Ljava/lang/String;Ljava/lang/String;JLcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockPunch/selectPunchType/PunchTypeItem;Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockPunch/selectPunchType/PunchTypeItem;Ljava/lang/String;Ljava/lang/String;ZJJJJDLkotlinx/datetime/LocalDateTime;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;JLcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockPunch/selectPunchType/PunchTypeItem;Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockPunch/selectPunchType/PunchTypeItem;Ljava/lang/String;Ljava/lang/String;ZJJJJDLkotlinx/datetime/LocalDateTime;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getId", "()Ljava/lang/String;", "getType", "getTimeCardId", "()J", "getPunchTypeItem", "()Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockPunch/selectPunchType/PunchTypeItem;", "getPreviousPunchTypeItem", "getTimerText", "getDurationText", "()Z", "getDuration", "getRemainingTimeInSeconds", "getExceededTimeInSeconds", "getElapsedTimeInSeconds", "getProgress", "()D", "getPunchInDateTime", "()Lkotlinx/datetime/LocalDateTime;", "refresh", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "copy", "equals", "other", "", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$timemanagement", "$serializer", "Companion", "timemanagement"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public final /* data */ class OnBreakContentModel implements ITimeClockContentBaseModel {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final long duration;
    private final String durationText;
    private final long elapsedTimeInSeconds;
    private final long exceededTimeInSeconds;
    private final String id;
    private final boolean isDurationExceeded;
    private final PunchTypeItem previousPunchTypeItem;
    private final double progress;
    private final LocalDateTime punchInDateTime;
    private final PunchTypeItem punchTypeItem;
    private final long remainingTimeInSeconds;
    private final long timeCardId;
    private final String timerText;
    private final String type;

    public static /* synthetic */ OnBreakContentModel copy$default(OnBreakContentModel onBreakContentModel, String str, String str2, long j, PunchTypeItem punchTypeItem, PunchTypeItem punchTypeItem2, String str3, String str4, boolean z, long j2, long j3, long j4, long j5, double d, LocalDateTime localDateTime, int i, Object obj) {
        return onBreakContentModel.copy((i & 1) != 0 ? onBreakContentModel.id : str, (i & 2) != 0 ? onBreakContentModel.type : str2, (i & 4) != 0 ? onBreakContentModel.timeCardId : j, (i & 8) != 0 ? onBreakContentModel.punchTypeItem : punchTypeItem, (i & 16) != 0 ? onBreakContentModel.previousPunchTypeItem : punchTypeItem2, (i & 32) != 0 ? onBreakContentModel.timerText : str3, (i & 64) != 0 ? onBreakContentModel.durationText : str4, (i & 128) != 0 ? onBreakContentModel.isDurationExceeded : z, (i & 256) != 0 ? onBreakContentModel.duration : j2, (i & 512) != 0 ? onBreakContentModel.remainingTimeInSeconds : j3, (i & 1024) != 0 ? onBreakContentModel.exceededTimeInSeconds : j4, (i & 2048) != 0 ? onBreakContentModel.elapsedTimeInSeconds : j5, (i & 4096) != 0 ? onBreakContentModel.progress : d, (i & 8192) != 0 ? onBreakContentModel.punchInDateTime : localDateTime);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final long getRemainingTimeInSeconds() {
        return this.remainingTimeInSeconds;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final long getExceededTimeInSeconds() {
        return this.exceededTimeInSeconds;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final long getElapsedTimeInSeconds() {
        return this.elapsedTimeInSeconds;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final double getProgress() {
        return this.progress;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final LocalDateTime getPunchInDateTime() {
        return this.punchInDateTime;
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
    public final PunchTypeItem getPunchTypeItem() {
        return this.punchTypeItem;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final PunchTypeItem getPreviousPunchTypeItem() {
        return this.previousPunchTypeItem;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getTimerText() {
        return this.timerText;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getDurationText() {
        return this.durationText;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final boolean getIsDurationExceeded() {
        return this.isDurationExceeded;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final long getDuration() {
        return this.duration;
    }

    public final OnBreakContentModel copy(String id, String type, long timeCardId, PunchTypeItem punchTypeItem, PunchTypeItem previousPunchTypeItem, String timerText, String durationText, boolean isDurationExceeded, long duration, long remainingTimeInSeconds, long exceededTimeInSeconds, long elapsedTimeInSeconds, double progress, LocalDateTime punchInDateTime) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(punchTypeItem, "punchTypeItem");
        Intrinsics.checkNotNullParameter(timerText, "timerText");
        Intrinsics.checkNotNullParameter(durationText, "durationText");
        Intrinsics.checkNotNullParameter(punchInDateTime, "punchInDateTime");
        return new OnBreakContentModel(id, type, timeCardId, punchTypeItem, previousPunchTypeItem, timerText, durationText, isDurationExceeded, duration, remainingTimeInSeconds, exceededTimeInSeconds, elapsedTimeInSeconds, progress, punchInDateTime);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OnBreakContentModel)) {
            return false;
        }
        OnBreakContentModel onBreakContentModel = (OnBreakContentModel) other;
        return Intrinsics.areEqual(this.id, onBreakContentModel.id) && Intrinsics.areEqual(this.type, onBreakContentModel.type) && this.timeCardId == onBreakContentModel.timeCardId && Intrinsics.areEqual(this.punchTypeItem, onBreakContentModel.punchTypeItem) && Intrinsics.areEqual(this.previousPunchTypeItem, onBreakContentModel.previousPunchTypeItem) && Intrinsics.areEqual(this.timerText, onBreakContentModel.timerText) && Intrinsics.areEqual(this.durationText, onBreakContentModel.durationText) && this.isDurationExceeded == onBreakContentModel.isDurationExceeded && this.duration == onBreakContentModel.duration && this.remainingTimeInSeconds == onBreakContentModel.remainingTimeInSeconds && this.exceededTimeInSeconds == onBreakContentModel.exceededTimeInSeconds && this.elapsedTimeInSeconds == onBreakContentModel.elapsedTimeInSeconds && Double.compare(this.progress, onBreakContentModel.progress) == 0 && Intrinsics.areEqual(this.punchInDateTime, onBreakContentModel.punchInDateTime);
    }

    public int hashCode() {
        int iHashCode = ((((((this.id.hashCode() * 31) + this.type.hashCode()) * 31) + Long.hashCode(this.timeCardId)) * 31) + this.punchTypeItem.hashCode()) * 31;
        PunchTypeItem punchTypeItem = this.previousPunchTypeItem;
        return ((((((((((((((((((iHashCode + (punchTypeItem == null ? 0 : punchTypeItem.hashCode())) * 31) + this.timerText.hashCode()) * 31) + this.durationText.hashCode()) * 31) + Boolean.hashCode(this.isDurationExceeded)) * 31) + Long.hashCode(this.duration)) * 31) + Long.hashCode(this.remainingTimeInSeconds)) * 31) + Long.hashCode(this.exceededTimeInSeconds)) * 31) + Long.hashCode(this.elapsedTimeInSeconds)) * 31) + Double.hashCode(this.progress)) * 31) + this.punchInDateTime.hashCode();
    }

    public String toString() {
        return "OnBreakContentModel(id=" + this.id + ", type=" + this.type + ", timeCardId=" + this.timeCardId + ", punchTypeItem=" + this.punchTypeItem + ", previousPunchTypeItem=" + this.previousPunchTypeItem + ", timerText=" + this.timerText + ", durationText=" + this.durationText + ", isDurationExceeded=" + this.isDurationExceeded + ", duration=" + this.duration + ", remainingTimeInSeconds=" + this.remainingTimeInSeconds + ", exceededTimeInSeconds=" + this.exceededTimeInSeconds + ", elapsedTimeInSeconds=" + this.elapsedTimeInSeconds + ", progress=" + this.progress + ", punchInDateTime=" + this.punchInDateTime + ")";
    }

    /* JADX INFO: compiled from: OnBreakContentViewModel.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockCardContent/OnBreakContentModel$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockCardContent/OnBreakContentModel;", "timemanagement"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<OnBreakContentModel> serializer() {
            return OnBreakContentModel$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ OnBreakContentModel(int i, String str, String str2, long j, PunchTypeItem punchTypeItem, PunchTypeItem punchTypeItem2, String str3, String str4, boolean z, long j2, long j3, long j4, long j5, double d, LocalDateTime localDateTime, SerializationConstructorMarker serializationConstructorMarker) {
        if (8207 != (i & 8207)) {
            PluginExceptionsKt.throwMissingFieldException(i, 8207, OnBreakContentModel$$serializer.INSTANCE.getDescriptor());
        }
        this.id = str;
        this.type = str2;
        this.timeCardId = j;
        this.punchTypeItem = punchTypeItem;
        if ((i & 16) == 0) {
            this.previousPunchTypeItem = null;
        } else {
            this.previousPunchTypeItem = punchTypeItem2;
        }
        if ((i & 32) == 0) {
            this.timerText = "00:00:00";
        } else {
            this.timerText = str3;
        }
        if ((i & 64) == 0) {
            this.durationText = "";
        } else {
            this.durationText = str4;
        }
        if ((i & 128) == 0) {
            this.isDurationExceeded = false;
        } else {
            this.isDurationExceeded = z;
        }
        if ((i & 256) == 0) {
            this.duration = 0L;
        } else {
            this.duration = j2;
        }
        if ((i & 512) == 0) {
            this.remainingTimeInSeconds = 0L;
        } else {
            this.remainingTimeInSeconds = j3;
        }
        if ((i & 1024) == 0) {
            this.exceededTimeInSeconds = 0L;
        } else {
            this.exceededTimeInSeconds = j4;
        }
        if ((i & 2048) == 0) {
            this.elapsedTimeInSeconds = 0L;
        } else {
            this.elapsedTimeInSeconds = j5;
        }
        this.progress = (i & 4096) == 0 ? 1.0d : d;
        this.punchInDateTime = localDateTime;
    }

    public OnBreakContentModel(String id, String type, long j, PunchTypeItem punchTypeItem, PunchTypeItem punchTypeItem2, String timerText, String durationText, boolean z, long j2, long j3, long j4, long j5, double d, LocalDateTime punchInDateTime) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(punchTypeItem, "punchTypeItem");
        Intrinsics.checkNotNullParameter(timerText, "timerText");
        Intrinsics.checkNotNullParameter(durationText, "durationText");
        Intrinsics.checkNotNullParameter(punchInDateTime, "punchInDateTime");
        this.id = id;
        this.type = type;
        this.timeCardId = j;
        this.punchTypeItem = punchTypeItem;
        this.previousPunchTypeItem = punchTypeItem2;
        this.timerText = timerText;
        this.durationText = durationText;
        this.isDurationExceeded = z;
        this.duration = j2;
        this.remainingTimeInSeconds = j3;
        this.exceededTimeInSeconds = j4;
        this.elapsedTimeInSeconds = j5;
        this.progress = d;
        this.punchInDateTime = punchInDateTime;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$timemanagement(OnBreakContentModel self, CompositeEncoder output, SerialDescriptor serialDesc) {
        output.encodeStringElement(serialDesc, 0, self.getId());
        output.encodeStringElement(serialDesc, 1, self.getType());
        output.encodeLongElement(serialDesc, 2, self.timeCardId);
        output.encodeSerializableElement(serialDesc, 3, PunchTypeItem$$serializer.INSTANCE, self.punchTypeItem);
        if (output.shouldEncodeElementDefault(serialDesc, 4) || self.previousPunchTypeItem != null) {
            output.encodeNullableSerializableElement(serialDesc, 4, PunchTypeItem$$serializer.INSTANCE, self.previousPunchTypeItem);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 5) || !Intrinsics.areEqual(self.timerText, "00:00:00")) {
            output.encodeStringElement(serialDesc, 5, self.timerText);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 6) || !Intrinsics.areEqual(self.durationText, "")) {
            output.encodeStringElement(serialDesc, 6, self.durationText);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 7) || self.isDurationExceeded) {
            output.encodeBooleanElement(serialDesc, 7, self.isDurationExceeded);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 8) || self.duration != 0) {
            output.encodeLongElement(serialDesc, 8, self.duration);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 9) || self.remainingTimeInSeconds != 0) {
            output.encodeLongElement(serialDesc, 9, self.remainingTimeInSeconds);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 10) || self.exceededTimeInSeconds != 0) {
            output.encodeLongElement(serialDesc, 10, self.exceededTimeInSeconds);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 11) || self.elapsedTimeInSeconds != 0) {
            output.encodeLongElement(serialDesc, 11, self.elapsedTimeInSeconds);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 12) || Double.compare(self.progress, 1.0d) != 0) {
            output.encodeDoubleElement(serialDesc, 12, self.progress);
        }
        output.encodeSerializableElement(serialDesc, 13, LocalDateTimeSerializer.INSTANCE, self.punchInDateTime);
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

    public final PunchTypeItem getPunchTypeItem() {
        return this.punchTypeItem;
    }

    public final PunchTypeItem getPreviousPunchTypeItem() {
        return this.previousPunchTypeItem;
    }

    public /* synthetic */ OnBreakContentModel(String str, String str2, long j, PunchTypeItem punchTypeItem, PunchTypeItem punchTypeItem2, String str3, String str4, boolean z, long j2, long j3, long j4, long j5, double d, LocalDateTime localDateTime, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, j, punchTypeItem, (i & 16) != 0 ? null : punchTypeItem2, (i & 32) != 0 ? "00:00:00" : str3, (i & 64) != 0 ? "" : str4, (i & 128) != 0 ? false : z, (i & 256) != 0 ? 0L : j2, (i & 512) != 0 ? 0L : j3, (i & 1024) != 0 ? 0L : j4, (i & 2048) != 0 ? 0L : j5, (i & 4096) != 0 ? 1.0d : d, localDateTime);
    }

    public final String getTimerText() {
        return this.timerText;
    }

    public final String getDurationText() {
        return this.durationText;
    }

    public final boolean isDurationExceeded() {
        return this.isDurationExceeded;
    }

    public final long getDuration() {
        return this.duration;
    }

    public final long getRemainingTimeInSeconds() {
        return this.remainingTimeInSeconds;
    }

    public final long getExceededTimeInSeconds() {
        return this.exceededTimeInSeconds;
    }

    public final long getElapsedTimeInSeconds() {
        return this.elapsedTimeInSeconds;
    }

    public final double getProgress() {
        return this.progress;
    }

    public final LocalDateTime getPunchInDateTime() {
        return this.punchInDateTime;
    }

    @Override // com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockCardContent.ITimeClockContentBaseModel
    public ITimeClockContentBaseModel refresh() {
        long jCoerceAtLeast;
        long j;
        long j2;
        String str;
        try {
            jCoerceAtLeast = RangesKt.coerceAtLeast(TimeClockUtil.INSTANCE.getDifferenceInSeconds(this.punchInDateTime, ServerClock.INSTANCE.nowUtc()), 0L);
        } catch (Exception e) {
            TracerKt.getTracerX().traceWarning("Unable to calculate elapsed break time: " + e.getMessage());
            jCoerceAtLeast = this.elapsedTimeInSeconds;
        }
        long j3 = jCoerceAtLeast;
        long j4 = this.duration;
        if (j3 <= j4) {
            j2 = j4 - j3;
            j = 0;
        } else {
            j = j3 - j4;
            j2 = 0;
        }
        double d = j4 > 0 ? j2 / j4 : 0.0d;
        boolean z = j > 0;
        if (z) {
            str = TimeClockUtil.INSTANCE.formattedExceededBreakTimerText(j);
        } else {
            str = TimeClockUtil.INSTANCE.formattedBreakTimerText(j2);
        }
        return copy$default(this, Uuid.INSTANCE.random().toString(), null, 0L, null, null, str, null, z, 0L, j2, j, j3, d, null, 8542, null);
    }
}
