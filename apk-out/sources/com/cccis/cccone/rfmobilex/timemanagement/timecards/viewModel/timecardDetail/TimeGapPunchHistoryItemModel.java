package com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timecardDetail;

import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;

/* JADX INFO: compiled from: TimeGapPunchHistoryItemModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 '2\u00020\u0001:\u0002&'B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bBC\b\u0010\u0012\u0006\u0010\t\u001a\u00020\n\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u0007\u0010\rJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J1\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bHÖ\u0083\u0004J\n\u0010\u001c\u001a\u00020\nHÖ\u0081\u0004J\n\u0010\u001d\u001a\u00020\u0003HÖ\u0081\u0004J%\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u00002\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020$H\u0001¢\u0006\u0002\b%R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0004\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000f¨\u0006("}, d2 = {"Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timecardDetail/TimeGapPunchHistoryItemModel;", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timecardDetail/IPunchHistoryItem;", "id", "", "name", "gapStartTime", "gapEndTime", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getId", "()Ljava/lang/String;", "getName", "getGapStartTime", "getGapEndTime", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$timemanagement", "$serializer", "Companion", "timemanagement"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public final /* data */ class TimeGapPunchHistoryItemModel implements IPunchHistoryItem {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String gapEndTime;
    private final String gapStartTime;
    private final String id;
    private final String name;

    public static /* synthetic */ TimeGapPunchHistoryItemModel copy$default(TimeGapPunchHistoryItemModel timeGapPunchHistoryItemModel, String str, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = timeGapPunchHistoryItemModel.id;
        }
        if ((i & 2) != 0) {
            str2 = timeGapPunchHistoryItemModel.name;
        }
        if ((i & 4) != 0) {
            str3 = timeGapPunchHistoryItemModel.gapStartTime;
        }
        if ((i & 8) != 0) {
            str4 = timeGapPunchHistoryItemModel.gapEndTime;
        }
        return timeGapPunchHistoryItemModel.copy(str, str2, str3, str4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getGapStartTime() {
        return this.gapStartTime;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getGapEndTime() {
        return this.gapEndTime;
    }

    public final TimeGapPunchHistoryItemModel copy(String id, String name, String gapStartTime, String gapEndTime) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(gapStartTime, "gapStartTime");
        Intrinsics.checkNotNullParameter(gapEndTime, "gapEndTime");
        return new TimeGapPunchHistoryItemModel(id, name, gapStartTime, gapEndTime);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TimeGapPunchHistoryItemModel)) {
            return false;
        }
        TimeGapPunchHistoryItemModel timeGapPunchHistoryItemModel = (TimeGapPunchHistoryItemModel) other;
        return Intrinsics.areEqual(this.id, timeGapPunchHistoryItemModel.id) && Intrinsics.areEqual(this.name, timeGapPunchHistoryItemModel.name) && Intrinsics.areEqual(this.gapStartTime, timeGapPunchHistoryItemModel.gapStartTime) && Intrinsics.areEqual(this.gapEndTime, timeGapPunchHistoryItemModel.gapEndTime);
    }

    public int hashCode() {
        return (((((this.id.hashCode() * 31) + this.name.hashCode()) * 31) + this.gapStartTime.hashCode()) * 31) + this.gapEndTime.hashCode();
    }

    public String toString() {
        return "TimeGapPunchHistoryItemModel(id=" + this.id + ", name=" + this.name + ", gapStartTime=" + this.gapStartTime + ", gapEndTime=" + this.gapEndTime + ")";
    }

    /* JADX INFO: compiled from: TimeGapPunchHistoryItemModel.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timecardDetail/TimeGapPunchHistoryItemModel$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timecardDetail/TimeGapPunchHistoryItemModel;", "timemanagement"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<TimeGapPunchHistoryItemModel> serializer() {
            return TimeGapPunchHistoryItemModel$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ TimeGapPunchHistoryItemModel(int i, String str, String str2, String str3, String str4, SerializationConstructorMarker serializationConstructorMarker) {
        if (15 != (i & 15)) {
            PluginExceptionsKt.throwMissingFieldException(i, 15, TimeGapPunchHistoryItemModel$$serializer.INSTANCE.getDescriptor());
        }
        this.id = str;
        this.name = str2;
        this.gapStartTime = str3;
        this.gapEndTime = str4;
    }

    public TimeGapPunchHistoryItemModel(String id, String name, String gapStartTime, String gapEndTime) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(gapStartTime, "gapStartTime");
        Intrinsics.checkNotNullParameter(gapEndTime, "gapEndTime");
        this.id = id;
        this.name = name;
        this.gapStartTime = gapStartTime;
        this.gapEndTime = gapEndTime;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$timemanagement(TimeGapPunchHistoryItemModel self, CompositeEncoder output, SerialDescriptor serialDesc) {
        output.encodeStringElement(serialDesc, 0, self.getId());
        output.encodeStringElement(serialDesc, 1, self.getName());
        output.encodeStringElement(serialDesc, 2, self.gapStartTime);
        output.encodeStringElement(serialDesc, 3, self.gapEndTime);
    }

    @Override // com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timecardDetail.IPunchHistoryItem
    public String getId() {
        return this.id;
    }

    @Override // com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timecardDetail.IPunchHistoryItem
    public String getName() {
        return this.name;
    }

    public final String getGapStartTime() {
        return this.gapStartTime;
    }

    public final String getGapEndTime() {
        return this.gapEndTime;
    }
}
