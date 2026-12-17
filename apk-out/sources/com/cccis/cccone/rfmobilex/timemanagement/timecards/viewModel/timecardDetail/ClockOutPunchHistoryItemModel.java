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

/* JADX INFO: compiled from: ClockOutPunchHistoryItemModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 $2\u00020\u0001:\u0002#$B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007B9\b\u0010\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0006\u0010\fJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J'\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018HÖ\u0083\u0004J\n\u0010\u0019\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\u001a\u001a\u00020\u0003HÖ\u0081\u0004J%\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u00002\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!H\u0001¢\u0006\u0002\b\"R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u0004\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000e¨\u0006%"}, d2 = {"Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timecardDetail/ClockOutPunchHistoryItemModel;", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timecardDetail/IPunchHistoryItem;", "id", "", "name", "clockOutDateTime", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getId", "()Ljava/lang/String;", "getName", "getClockOutDateTime", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$timemanagement", "$serializer", "Companion", "timemanagement"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public final /* data */ class ClockOutPunchHistoryItemModel implements IPunchHistoryItem {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String clockOutDateTime;
    private final String id;
    private final String name;

    public static /* synthetic */ ClockOutPunchHistoryItemModel copy$default(ClockOutPunchHistoryItemModel clockOutPunchHistoryItemModel, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = clockOutPunchHistoryItemModel.id;
        }
        if ((i & 2) != 0) {
            str2 = clockOutPunchHistoryItemModel.name;
        }
        if ((i & 4) != 0) {
            str3 = clockOutPunchHistoryItemModel.clockOutDateTime;
        }
        return clockOutPunchHistoryItemModel.copy(str, str2, str3);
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
    public final String getClockOutDateTime() {
        return this.clockOutDateTime;
    }

    public final ClockOutPunchHistoryItemModel copy(String id, String name, String clockOutDateTime) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(clockOutDateTime, "clockOutDateTime");
        return new ClockOutPunchHistoryItemModel(id, name, clockOutDateTime);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ClockOutPunchHistoryItemModel)) {
            return false;
        }
        ClockOutPunchHistoryItemModel clockOutPunchHistoryItemModel = (ClockOutPunchHistoryItemModel) other;
        return Intrinsics.areEqual(this.id, clockOutPunchHistoryItemModel.id) && Intrinsics.areEqual(this.name, clockOutPunchHistoryItemModel.name) && Intrinsics.areEqual(this.clockOutDateTime, clockOutPunchHistoryItemModel.clockOutDateTime);
    }

    public int hashCode() {
        return (((this.id.hashCode() * 31) + this.name.hashCode()) * 31) + this.clockOutDateTime.hashCode();
    }

    public String toString() {
        return "ClockOutPunchHistoryItemModel(id=" + this.id + ", name=" + this.name + ", clockOutDateTime=" + this.clockOutDateTime + ")";
    }

    /* JADX INFO: compiled from: ClockOutPunchHistoryItemModel.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timecardDetail/ClockOutPunchHistoryItemModel$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timecardDetail/ClockOutPunchHistoryItemModel;", "timemanagement"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<ClockOutPunchHistoryItemModel> serializer() {
            return ClockOutPunchHistoryItemModel$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ ClockOutPunchHistoryItemModel(int i, String str, String str2, String str3, SerializationConstructorMarker serializationConstructorMarker) {
        if (7 != (i & 7)) {
            PluginExceptionsKt.throwMissingFieldException(i, 7, ClockOutPunchHistoryItemModel$$serializer.INSTANCE.getDescriptor());
        }
        this.id = str;
        this.name = str2;
        this.clockOutDateTime = str3;
    }

    public ClockOutPunchHistoryItemModel(String id, String name, String clockOutDateTime) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(clockOutDateTime, "clockOutDateTime");
        this.id = id;
        this.name = name;
        this.clockOutDateTime = clockOutDateTime;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$timemanagement(ClockOutPunchHistoryItemModel self, CompositeEncoder output, SerialDescriptor serialDesc) {
        output.encodeStringElement(serialDesc, 0, self.getId());
        output.encodeStringElement(serialDesc, 1, self.getName());
        output.encodeStringElement(serialDesc, 2, self.clockOutDateTime);
    }

    @Override // com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timecardDetail.IPunchHistoryItem
    public String getId() {
        return this.id;
    }

    @Override // com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timecardDetail.IPunchHistoryItem
    public String getName() {
        return this.name;
    }

    public final String getClockOutDateTime() {
        return this.clockOutDateTime;
    }
}
