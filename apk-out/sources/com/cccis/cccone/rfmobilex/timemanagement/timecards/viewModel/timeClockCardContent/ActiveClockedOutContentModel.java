package com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockCardContent;

import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.uuid.Uuid;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: compiled from: ActiveClockedOutContentViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\t\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 ;2\u00020\u0001:\u0002;<BY\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\u0007\u0012\u0006\u0010\u000b\u001a\u00020\u0007\u0012\u0006\u0010\f\u001a\u00020\u0007\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000e\u0010\u000fBs\b\u0010\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\u0007\u0012\u0006\u0010\u000b\u001a\u00020\u0007\u0012\u0006\u0010\f\u001a\u00020\u0007\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u000e\u0010\u0014J\b\u0010!\u001a\u00020\u0001H\u0016J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0007HÆ\u0003J\t\u0010&\u001a\u00020\u0007HÆ\u0003J\t\u0010'\u001a\u00020\u0007HÆ\u0003J\t\u0010(\u001a\u00020\u0007HÆ\u0003J\t\u0010)\u001a\u00020\u0007HÆ\u0003J\t\u0010*\u001a\u00020\u0007HÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u0003HÆ\u0003Jo\u0010,\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\u00072\b\b\u0002\u0010\f\u001a\u00020\u00072\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010-\u001a\u00020.2\b\u0010/\u001a\u0004\u0018\u000100HÖ\u0083\u0004J\n\u00101\u001a\u00020\u0011HÖ\u0081\u0004J\n\u00102\u001a\u00020\u0003HÖ\u0081\u0004J%\u00103\u001a\u0002042\u0006\u00105\u001a\u00020\u00002\u0006\u00106\u001a\u0002072\u0006\u00108\u001a\u000209H\u0001¢\u0006\u0002\b:R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0004\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0016R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001aR\u0011\u0010\t\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001aR\u0011\u0010\n\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001aR\u0011\u0010\u000b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001aR\u0011\u0010\f\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001aR\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0016¨\u0006="}, d2 = {"Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockCardContent/ActiveClockedOutContentModel;", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockCardContent/ITimeClockContentBaseModel;", "id", "", "type", "totalTime", "totalWorkedTime", "", "totalPaidBreakTime", "totalUnpaidBreakTime", "workedTimeFraction", "paidBreakTimeFraction", "unpaidBreakTimeFraction", "clockedOutDateTime", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;DDDDDDLjava/lang/String;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;DDDDDDLjava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getId", "()Ljava/lang/String;", "getType", "getTotalTime", "getTotalWorkedTime", "()D", "getTotalPaidBreakTime", "getTotalUnpaidBreakTime", "getWorkedTimeFraction", "getPaidBreakTimeFraction", "getUnpaidBreakTimeFraction", "getClockedOutDateTime", "refresh", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "equals", "", "other", "", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$timemanagement", "Companion", "$serializer", "timemanagement"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public final /* data */ class ActiveClockedOutContentModel implements ITimeClockContentBaseModel {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String clockedOutDateTime;
    private final String id;
    private final double paidBreakTimeFraction;
    private final double totalPaidBreakTime;
    private final String totalTime;
    private final double totalUnpaidBreakTime;
    private final double totalWorkedTime;
    private final String type;
    private final double unpaidBreakTimeFraction;
    private final double workedTimeFraction;

    public static /* synthetic */ ActiveClockedOutContentModel copy$default(ActiveClockedOutContentModel activeClockedOutContentModel, String str, String str2, String str3, double d, double d2, double d3, double d4, double d5, double d6, String str4, int i, Object obj) {
        return activeClockedOutContentModel.copy((i & 1) != 0 ? activeClockedOutContentModel.id : str, (i & 2) != 0 ? activeClockedOutContentModel.type : str2, (i & 4) != 0 ? activeClockedOutContentModel.totalTime : str3, (i & 8) != 0 ? activeClockedOutContentModel.totalWorkedTime : d, (i & 16) != 0 ? activeClockedOutContentModel.totalPaidBreakTime : d2, (i & 32) != 0 ? activeClockedOutContentModel.totalUnpaidBreakTime : d3, (i & 64) != 0 ? activeClockedOutContentModel.workedTimeFraction : d4, (i & 128) != 0 ? activeClockedOutContentModel.paidBreakTimeFraction : d5, (i & 256) != 0 ? activeClockedOutContentModel.unpaidBreakTimeFraction : d6, (i & 512) != 0 ? activeClockedOutContentModel.clockedOutDateTime : str4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getClockedOutDateTime() {
        return this.clockedOutDateTime;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getTotalTime() {
        return this.totalTime;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final double getTotalWorkedTime() {
        return this.totalWorkedTime;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final double getTotalPaidBreakTime() {
        return this.totalPaidBreakTime;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final double getTotalUnpaidBreakTime() {
        return this.totalUnpaidBreakTime;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final double getWorkedTimeFraction() {
        return this.workedTimeFraction;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final double getPaidBreakTimeFraction() {
        return this.paidBreakTimeFraction;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final double getUnpaidBreakTimeFraction() {
        return this.unpaidBreakTimeFraction;
    }

    public final ActiveClockedOutContentModel copy(String id, String type, String totalTime, double totalWorkedTime, double totalPaidBreakTime, double totalUnpaidBreakTime, double workedTimeFraction, double paidBreakTimeFraction, double unpaidBreakTimeFraction, String clockedOutDateTime) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(totalTime, "totalTime");
        return new ActiveClockedOutContentModel(id, type, totalTime, totalWorkedTime, totalPaidBreakTime, totalUnpaidBreakTime, workedTimeFraction, paidBreakTimeFraction, unpaidBreakTimeFraction, clockedOutDateTime);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ActiveClockedOutContentModel)) {
            return false;
        }
        ActiveClockedOutContentModel activeClockedOutContentModel = (ActiveClockedOutContentModel) other;
        return Intrinsics.areEqual(this.id, activeClockedOutContentModel.id) && Intrinsics.areEqual(this.type, activeClockedOutContentModel.type) && Intrinsics.areEqual(this.totalTime, activeClockedOutContentModel.totalTime) && Double.compare(this.totalWorkedTime, activeClockedOutContentModel.totalWorkedTime) == 0 && Double.compare(this.totalPaidBreakTime, activeClockedOutContentModel.totalPaidBreakTime) == 0 && Double.compare(this.totalUnpaidBreakTime, activeClockedOutContentModel.totalUnpaidBreakTime) == 0 && Double.compare(this.workedTimeFraction, activeClockedOutContentModel.workedTimeFraction) == 0 && Double.compare(this.paidBreakTimeFraction, activeClockedOutContentModel.paidBreakTimeFraction) == 0 && Double.compare(this.unpaidBreakTimeFraction, activeClockedOutContentModel.unpaidBreakTimeFraction) == 0 && Intrinsics.areEqual(this.clockedOutDateTime, activeClockedOutContentModel.clockedOutDateTime);
    }

    public int hashCode() {
        int iHashCode = ((((((((((((((((this.id.hashCode() * 31) + this.type.hashCode()) * 31) + this.totalTime.hashCode()) * 31) + Double.hashCode(this.totalWorkedTime)) * 31) + Double.hashCode(this.totalPaidBreakTime)) * 31) + Double.hashCode(this.totalUnpaidBreakTime)) * 31) + Double.hashCode(this.workedTimeFraction)) * 31) + Double.hashCode(this.paidBreakTimeFraction)) * 31) + Double.hashCode(this.unpaidBreakTimeFraction)) * 31;
        String str = this.clockedOutDateTime;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "ActiveClockedOutContentModel(id=" + this.id + ", type=" + this.type + ", totalTime=" + this.totalTime + ", totalWorkedTime=" + this.totalWorkedTime + ", totalPaidBreakTime=" + this.totalPaidBreakTime + ", totalUnpaidBreakTime=" + this.totalUnpaidBreakTime + ", workedTimeFraction=" + this.workedTimeFraction + ", paidBreakTimeFraction=" + this.paidBreakTimeFraction + ", unpaidBreakTimeFraction=" + this.unpaidBreakTimeFraction + ", clockedOutDateTime=" + this.clockedOutDateTime + ")";
    }

    public /* synthetic */ ActiveClockedOutContentModel(int i, String str, String str2, String str3, double d, double d2, double d3, double d4, double d5, double d6, String str4, SerializationConstructorMarker serializationConstructorMarker) {
        if (1023 != (i & 1023)) {
            PluginExceptionsKt.throwMissingFieldException(i, 1023, ActiveClockedOutContentModel$$serializer.INSTANCE.getDescriptor());
        }
        this.id = str;
        this.type = str2;
        this.totalTime = str3;
        this.totalWorkedTime = d;
        this.totalPaidBreakTime = d2;
        this.totalUnpaidBreakTime = d3;
        this.workedTimeFraction = d4;
        this.paidBreakTimeFraction = d5;
        this.unpaidBreakTimeFraction = d6;
        this.clockedOutDateTime = str4;
    }

    public ActiveClockedOutContentModel(String id, String type, String totalTime, double d, double d2, double d3, double d4, double d5, double d6, String str) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(totalTime, "totalTime");
        this.id = id;
        this.type = type;
        this.totalTime = totalTime;
        this.totalWorkedTime = d;
        this.totalPaidBreakTime = d2;
        this.totalUnpaidBreakTime = d3;
        this.workedTimeFraction = d4;
        this.paidBreakTimeFraction = d5;
        this.unpaidBreakTimeFraction = d6;
        this.clockedOutDateTime = str;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$timemanagement(ActiveClockedOutContentModel self, CompositeEncoder output, SerialDescriptor serialDesc) {
        output.encodeStringElement(serialDesc, 0, self.getId());
        output.encodeStringElement(serialDesc, 1, self.getType());
        output.encodeStringElement(serialDesc, 2, self.totalTime);
        output.encodeDoubleElement(serialDesc, 3, self.totalWorkedTime);
        output.encodeDoubleElement(serialDesc, 4, self.totalPaidBreakTime);
        output.encodeDoubleElement(serialDesc, 5, self.totalUnpaidBreakTime);
        output.encodeDoubleElement(serialDesc, 6, self.workedTimeFraction);
        output.encodeDoubleElement(serialDesc, 7, self.paidBreakTimeFraction);
        output.encodeDoubleElement(serialDesc, 8, self.unpaidBreakTimeFraction);
        output.encodeNullableSerializableElement(serialDesc, 9, StringSerializer.INSTANCE, self.clockedOutDateTime);
    }

    @Override // com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockCardContent.ITimeClockContentBaseModel
    public String getId() {
        return this.id;
    }

    @Override // com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockCardContent.ITimeClockContentBaseModel
    public String getType() {
        return this.type;
    }

    public final String getTotalTime() {
        return this.totalTime;
    }

    public final double getTotalWorkedTime() {
        return this.totalWorkedTime;
    }

    public final double getTotalPaidBreakTime() {
        return this.totalPaidBreakTime;
    }

    public final double getTotalUnpaidBreakTime() {
        return this.totalUnpaidBreakTime;
    }

    public final double getWorkedTimeFraction() {
        return this.workedTimeFraction;
    }

    public final double getPaidBreakTimeFraction() {
        return this.paidBreakTimeFraction;
    }

    public final double getUnpaidBreakTimeFraction() {
        return this.unpaidBreakTimeFraction;
    }

    public final String getClockedOutDateTime() {
        return this.clockedOutDateTime;
    }

    @Override // com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockCardContent.ITimeClockContentBaseModel
    public ITimeClockContentBaseModel refresh() {
        return copy$default(this, null, null, null, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, null, 1023, null);
    }

    /* JADX INFO: compiled from: ActiveClockedOutContentViewModel.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J8\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\u0007J\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u000f¨\u0006\u0010"}, d2 = {"Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockCardContent/ActiveClockedOutContentModel$Companion;", "", "<init>", "()V", "create", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockCardContent/ActiveClockedOutContentModel;", "type", "", "totalTime", "totalWorkedTime", "", "totalPaidBreakTime", "totalUnpaidBreakTime", "clockedOutDateTime", "serializer", "Lkotlinx/serialization/KSerializer;", "timemanagement"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<ActiveClockedOutContentModel> serializer() {
            return ActiveClockedOutContentModel$$serializer.INSTANCE;
        }

        public final ActiveClockedOutContentModel create(String type, String totalTime, double totalWorkedTime, double totalPaidBreakTime, double totalUnpaidBreakTime, String clockedOutDateTime) {
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(totalTime, "totalTime");
            double d = totalWorkedTime + totalPaidBreakTime + totalUnpaidBreakTime;
            if (d <= 8.0d) {
                d = 8.0d;
            }
            return new ActiveClockedOutContentModel(Uuid.INSTANCE.random().toString(), type, totalTime, totalWorkedTime, totalPaidBreakTime, totalUnpaidBreakTime, totalWorkedTime / d, totalPaidBreakTime / d, totalUnpaidBreakTime / d, clockedOutDateTime);
        }
    }
}
