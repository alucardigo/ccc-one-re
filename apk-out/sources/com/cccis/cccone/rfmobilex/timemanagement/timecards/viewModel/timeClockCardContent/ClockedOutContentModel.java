package com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockCardContent;

import com.cccis.cccone.rfmobilex.timemanagement.timecards.util.TimeClockUtil;
import com.cccis.cccone.xrfmobile.core.date.DateTime_ExtKt;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.uuid.Uuid;
import kotlinx.datetime.LocalDateTime;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: compiled from: ClockedOutContentViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 (2\u00020\u0001:\u0002'(B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bBC\b\u0010\u0012\u0006\u0010\t\u001a\u00020\n\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u0007\u0010\rJ\b\u0010\u0013\u001a\u00020\u0001H\u0016J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J3\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cHÖ\u0083\u0004J\n\u0010\u001d\u001a\u00020\nHÖ\u0081\u0004J\n\u0010\u001e\u001a\u00020\u0003HÖ\u0081\u0004J%\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\u00002\u0006\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020%H\u0001¢\u0006\u0002\b&R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0004\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000f¨\u0006)"}, d2 = {"Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockCardContent/ClockedOutContentModel;", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockCardContent/ITimeClockContentBaseModel;", "id", "", "type", "totalHours", "currentDateTimeString", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getId", "()Ljava/lang/String;", "getType", "getTotalHours", "getCurrentDateTimeString", "refresh", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$timemanagement", "$serializer", "Companion", "timemanagement"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public final /* data */ class ClockedOutContentModel implements ITimeClockContentBaseModel {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String currentDateTimeString;
    private final String id;
    private final String totalHours;
    private final String type;

    public static /* synthetic */ ClockedOutContentModel copy$default(ClockedOutContentModel clockedOutContentModel, String str, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = clockedOutContentModel.id;
        }
        if ((i & 2) != 0) {
            str2 = clockedOutContentModel.type;
        }
        if ((i & 4) != 0) {
            str3 = clockedOutContentModel.totalHours;
        }
        if ((i & 8) != 0) {
            str4 = clockedOutContentModel.currentDateTimeString;
        }
        return clockedOutContentModel.copy(str, str2, str3, str4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getTotalHours() {
        return this.totalHours;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getCurrentDateTimeString() {
        return this.currentDateTimeString;
    }

    public final ClockedOutContentModel copy(String id, String type, String totalHours, String currentDateTimeString) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(totalHours, "totalHours");
        return new ClockedOutContentModel(id, type, totalHours, currentDateTimeString);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ClockedOutContentModel)) {
            return false;
        }
        ClockedOutContentModel clockedOutContentModel = (ClockedOutContentModel) other;
        return Intrinsics.areEqual(this.id, clockedOutContentModel.id) && Intrinsics.areEqual(this.type, clockedOutContentModel.type) && Intrinsics.areEqual(this.totalHours, clockedOutContentModel.totalHours) && Intrinsics.areEqual(this.currentDateTimeString, clockedOutContentModel.currentDateTimeString);
    }

    public int hashCode() {
        int iHashCode = ((((this.id.hashCode() * 31) + this.type.hashCode()) * 31) + this.totalHours.hashCode()) * 31;
        String str = this.currentDateTimeString;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "ClockedOutContentModel(id=" + this.id + ", type=" + this.type + ", totalHours=" + this.totalHours + ", currentDateTimeString=" + this.currentDateTimeString + ")";
    }

    /* JADX INFO: compiled from: ClockedOutContentViewModel.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockCardContent/ClockedOutContentModel$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockCardContent/ClockedOutContentModel;", "timemanagement"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<ClockedOutContentModel> serializer() {
            return ClockedOutContentModel$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ ClockedOutContentModel(int i, String str, String str2, String str3, String str4, SerializationConstructorMarker serializationConstructorMarker) {
        if (7 != (i & 7)) {
            PluginExceptionsKt.throwMissingFieldException(i, 7, ClockedOutContentModel$$serializer.INSTANCE.getDescriptor());
        }
        this.id = str;
        this.type = str2;
        this.totalHours = str3;
        if ((i & 8) == 0) {
            this.currentDateTimeString = null;
        } else {
            this.currentDateTimeString = str4;
        }
    }

    public ClockedOutContentModel(String id, String type, String totalHours, String str) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(totalHours, "totalHours");
        this.id = id;
        this.type = type;
        this.totalHours = totalHours;
        this.currentDateTimeString = str;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$timemanagement(ClockedOutContentModel self, CompositeEncoder output, SerialDescriptor serialDesc) {
        output.encodeStringElement(serialDesc, 0, self.getId());
        output.encodeStringElement(serialDesc, 1, self.getType());
        output.encodeStringElement(serialDesc, 2, self.totalHours);
        if (!output.shouldEncodeElementDefault(serialDesc, 3) && self.currentDateTimeString == null) {
            return;
        }
        output.encodeNullableSerializableElement(serialDesc, 3, StringSerializer.INSTANCE, self.currentDateTimeString);
    }

    public /* synthetic */ ClockedOutContentModel(String str, String str2, String str3, String str4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, (i & 8) != 0 ? null : str4);
    }

    @Override // com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockCardContent.ITimeClockContentBaseModel
    public String getId() {
        return this.id;
    }

    @Override // com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockCardContent.ITimeClockContentBaseModel
    public String getType() {
        return this.type;
    }

    public final String getTotalHours() {
        return this.totalHours;
    }

    public final String getCurrentDateTimeString() {
        return this.currentDateTimeString;
    }

    @Override // com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockCardContent.ITimeClockContentBaseModel
    public ITimeClockContentBaseModel refresh() {
        return copy$default(this, Uuid.INSTANCE.random().toString(), null, null, TimeClockUtil.INSTANCE.clockedOutFormattedDateTime(DateTime_ExtKt.now(LocalDateTime.INSTANCE)), 6, null);
    }
}
