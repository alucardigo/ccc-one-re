package com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timecardDetail.roPunchHistoryDetail;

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

/* JADX INFO: compiled from: ROPunchHistoryDetailItemModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 .2\u00020\u0001:\u0002-.B;\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\u0005¢\u0006\u0004\b\n\u0010\u000bBU\b\u0010\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\n\u0010\u0010J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0005HÆ\u0003JE\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\u0005HÆ\u0001J\u0014\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010#\u001a\u00020\rHÖ\u0081\u0004J\n\u0010$\u001a\u00020\u0005HÖ\u0081\u0004J%\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020\u00002\u0006\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020+H\u0001¢\u0006\u0002\b,R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0014R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0014R\u0011\u0010\t\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0014¨\u0006/"}, d2 = {"Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timecardDetail/roPunchHistoryDetail/ROPunchHistoryDetailItemModel;", "", "id", "", "roPrefixLabel", "", "roLabel", "vehicleDescription", "laborTypeDescriptionLabel", "laborTypeLabel", "<init>", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(IJLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getId", "()J", "getRoPrefixLabel", "()Ljava/lang/String;", "getRoLabel", "getVehicleDescription", "getLaborTypeDescriptionLabel", "getLaborTypeLabel", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$timemanagement", "$serializer", "Companion", "timemanagement"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public final /* data */ class ROPunchHistoryDetailItemModel {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final long id;
    private final String laborTypeDescriptionLabel;
    private final String laborTypeLabel;
    private final String roLabel;
    private final String roPrefixLabel;
    private final String vehicleDescription;

    public static /* synthetic */ ROPunchHistoryDetailItemModel copy$default(ROPunchHistoryDetailItemModel rOPunchHistoryDetailItemModel, long j, String str, String str2, String str3, String str4, String str5, int i, Object obj) {
        if ((i & 1) != 0) {
            j = rOPunchHistoryDetailItemModel.id;
        }
        long j2 = j;
        if ((i & 2) != 0) {
            str = rOPunchHistoryDetailItemModel.roPrefixLabel;
        }
        String str6 = str;
        if ((i & 4) != 0) {
            str2 = rOPunchHistoryDetailItemModel.roLabel;
        }
        String str7 = str2;
        if ((i & 8) != 0) {
            str3 = rOPunchHistoryDetailItemModel.vehicleDescription;
        }
        String str8 = str3;
        if ((i & 16) != 0) {
            str4 = rOPunchHistoryDetailItemModel.laborTypeDescriptionLabel;
        }
        String str9 = str4;
        if ((i & 32) != 0) {
            str5 = rOPunchHistoryDetailItemModel.laborTypeLabel;
        }
        return rOPunchHistoryDetailItemModel.copy(j2, str6, str7, str8, str9, str5);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getRoPrefixLabel() {
        return this.roPrefixLabel;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getRoLabel() {
        return this.roLabel;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getVehicleDescription() {
        return this.vehicleDescription;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getLaborTypeDescriptionLabel() {
        return this.laborTypeDescriptionLabel;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getLaborTypeLabel() {
        return this.laborTypeLabel;
    }

    public final ROPunchHistoryDetailItemModel copy(long id, String roPrefixLabel, String roLabel, String vehicleDescription, String laborTypeDescriptionLabel, String laborTypeLabel) {
        Intrinsics.checkNotNullParameter(roPrefixLabel, "roPrefixLabel");
        Intrinsics.checkNotNullParameter(roLabel, "roLabel");
        Intrinsics.checkNotNullParameter(vehicleDescription, "vehicleDescription");
        Intrinsics.checkNotNullParameter(laborTypeDescriptionLabel, "laborTypeDescriptionLabel");
        Intrinsics.checkNotNullParameter(laborTypeLabel, "laborTypeLabel");
        return new ROPunchHistoryDetailItemModel(id, roPrefixLabel, roLabel, vehicleDescription, laborTypeDescriptionLabel, laborTypeLabel);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ROPunchHistoryDetailItemModel)) {
            return false;
        }
        ROPunchHistoryDetailItemModel rOPunchHistoryDetailItemModel = (ROPunchHistoryDetailItemModel) other;
        return this.id == rOPunchHistoryDetailItemModel.id && Intrinsics.areEqual(this.roPrefixLabel, rOPunchHistoryDetailItemModel.roPrefixLabel) && Intrinsics.areEqual(this.roLabel, rOPunchHistoryDetailItemModel.roLabel) && Intrinsics.areEqual(this.vehicleDescription, rOPunchHistoryDetailItemModel.vehicleDescription) && Intrinsics.areEqual(this.laborTypeDescriptionLabel, rOPunchHistoryDetailItemModel.laborTypeDescriptionLabel) && Intrinsics.areEqual(this.laborTypeLabel, rOPunchHistoryDetailItemModel.laborTypeLabel);
    }

    public int hashCode() {
        return (((((((((Long.hashCode(this.id) * 31) + this.roPrefixLabel.hashCode()) * 31) + this.roLabel.hashCode()) * 31) + this.vehicleDescription.hashCode()) * 31) + this.laborTypeDescriptionLabel.hashCode()) * 31) + this.laborTypeLabel.hashCode();
    }

    public String toString() {
        return "ROPunchHistoryDetailItemModel(id=" + this.id + ", roPrefixLabel=" + this.roPrefixLabel + ", roLabel=" + this.roLabel + ", vehicleDescription=" + this.vehicleDescription + ", laborTypeDescriptionLabel=" + this.laborTypeDescriptionLabel + ", laborTypeLabel=" + this.laborTypeLabel + ")";
    }

    /* JADX INFO: compiled from: ROPunchHistoryDetailItemModel.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timecardDetail/roPunchHistoryDetail/ROPunchHistoryDetailItemModel$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timecardDetail/roPunchHistoryDetail/ROPunchHistoryDetailItemModel;", "timemanagement"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<ROPunchHistoryDetailItemModel> serializer() {
            return ROPunchHistoryDetailItemModel$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ ROPunchHistoryDetailItemModel(int i, long j, String str, String str2, String str3, String str4, String str5, SerializationConstructorMarker serializationConstructorMarker) {
        if (45 != (i & 45)) {
            PluginExceptionsKt.throwMissingFieldException(i, 45, ROPunchHistoryDetailItemModel$$serializer.INSTANCE.getDescriptor());
        }
        this.id = j;
        if ((i & 2) == 0) {
            this.roPrefixLabel = "RO# ";
        } else {
            this.roPrefixLabel = str;
        }
        this.roLabel = str2;
        this.vehicleDescription = str3;
        if ((i & 16) == 0) {
            this.laborTypeDescriptionLabel = "Labor type *";
        } else {
            this.laborTypeDescriptionLabel = str4;
        }
        this.laborTypeLabel = str5;
    }

    public ROPunchHistoryDetailItemModel(long j, String roPrefixLabel, String roLabel, String vehicleDescription, String laborTypeDescriptionLabel, String laborTypeLabel) {
        Intrinsics.checkNotNullParameter(roPrefixLabel, "roPrefixLabel");
        Intrinsics.checkNotNullParameter(roLabel, "roLabel");
        Intrinsics.checkNotNullParameter(vehicleDescription, "vehicleDescription");
        Intrinsics.checkNotNullParameter(laborTypeDescriptionLabel, "laborTypeDescriptionLabel");
        Intrinsics.checkNotNullParameter(laborTypeLabel, "laborTypeLabel");
        this.id = j;
        this.roPrefixLabel = roPrefixLabel;
        this.roLabel = roLabel;
        this.vehicleDescription = vehicleDescription;
        this.laborTypeDescriptionLabel = laborTypeDescriptionLabel;
        this.laborTypeLabel = laborTypeLabel;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$timemanagement(ROPunchHistoryDetailItemModel self, CompositeEncoder output, SerialDescriptor serialDesc) {
        output.encodeLongElement(serialDesc, 0, self.id);
        if (output.shouldEncodeElementDefault(serialDesc, 1) || !Intrinsics.areEqual(self.roPrefixLabel, "RO# ")) {
            output.encodeStringElement(serialDesc, 1, self.roPrefixLabel);
        }
        output.encodeStringElement(serialDesc, 2, self.roLabel);
        output.encodeStringElement(serialDesc, 3, self.vehicleDescription);
        if (output.shouldEncodeElementDefault(serialDesc, 4) || !Intrinsics.areEqual(self.laborTypeDescriptionLabel, "Labor type *")) {
            output.encodeStringElement(serialDesc, 4, self.laborTypeDescriptionLabel);
        }
        output.encodeStringElement(serialDesc, 5, self.laborTypeLabel);
    }

    public final long getId() {
        return this.id;
    }

    public /* synthetic */ ROPunchHistoryDetailItemModel(long j, String str, String str2, String str3, String str4, String str5, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(j, (i & 2) != 0 ? "RO# " : str, str2, str3, (i & 16) != 0 ? "Labor type *" : str4, str5);
    }

    public final String getRoPrefixLabel() {
        return this.roPrefixLabel;
    }

    public final String getRoLabel() {
        return this.roLabel;
    }

    public final String getVehicleDescription() {
        return this.vehicleDescription;
    }

    public final String getLaborTypeDescriptionLabel() {
        return this.laborTypeDescriptionLabel;
    }

    public final String getLaborTypeLabel() {
        return this.laborTypeLabel;
    }
}
