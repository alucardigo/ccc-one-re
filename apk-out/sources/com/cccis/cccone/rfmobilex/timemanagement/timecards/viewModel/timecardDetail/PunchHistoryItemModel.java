package com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timecardDetail;

import com.cccis.cccone.rfmobilex.timemanagement.timecards.domainObjects.TimecardLaborAccount;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.util.PunchTypeItemUtil;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.util.TimeClockUtil;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockPunch.roClockIn.TimeClockRepairOrderModel;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockPunch.selectPunchType.PunchTypeItem;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockPunch.selectPunchType.PunchTypeItem$$serializer;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timecardDetail.roPunchHistoryDetail.ROPunchHistoryDetailItemModel;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timecardDetail.roPunchHistoryDetail.ROPunchHistoryDetailModel;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timecardDetail.roPunchHistoryDetail.ROPunchHistoryDetailViewModel;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: compiled from: PunchHistoryItemModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 <2\u00020\u0001:\u0002<=B_\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011B{\b\u0010\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\b\u0010\u0010\u0016J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\t\u0010&\u001a\u00020\u0006HÆ\u0003J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\fHÆ\u0003J\t\u0010,\u001a\u00020\u000eHÆ\u0003J\t\u0010-\u001a\u00020\u000eHÆ\u0003Ju\u0010.\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u000eHÆ\u0001J\u0014\u0010/\u001a\u00020\u000e2\b\u00100\u001a\u0004\u0018\u000101HÖ\u0083\u0004J\n\u00102\u001a\u00020\u0013HÖ\u0081\u0004J\n\u00103\u001a\u00020\u0003HÖ\u0081\u0004J%\u00104\u001a\u0002052\u0006\u00106\u001a\u00020\u00002\u0006\u00107\u001a\u0002082\u0006\u00109\u001a\u00020:H\u0001¢\u0006\u0002\b;R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0004\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0018R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0018R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0018R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0018R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0018R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0011\u0010\u000f\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010#¨\u0006>"}, d2 = {"Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timecardDetail/PunchHistoryItemModel;", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timecardDetail/IPunchHistoryItem;", "id", "", "name", "punchItem", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockPunch/selectPunchType/PunchTypeItem;", "punchInTime", "punchDuration", "locationName", "note", "alert", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timecardDetail/PunchHistoryAlert;", "hasRepairOrders", "", "isMissedPunchOut", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockPunch/selectPunchType/PunchTypeItem;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timecardDetail/PunchHistoryAlert;ZZ)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockPunch/selectPunchType/PunchTypeItem;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timecardDetail/PunchHistoryAlert;ZZLkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getId", "()Ljava/lang/String;", "getName", "getPunchItem", "()Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockPunch/selectPunchType/PunchTypeItem;", "getPunchInTime", "getPunchDuration", "getLocationName", "getNote", "getAlert", "()Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timecardDetail/PunchHistoryAlert;", "getHasRepairOrders", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "equals", "other", "", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$timemanagement", "Companion", "$serializer", "timemanagement"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public final /* data */ class PunchHistoryItemModel implements IPunchHistoryItem {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final PunchHistoryAlert alert;
    private final boolean hasRepairOrders;
    private final String id;
    private final boolean isMissedPunchOut;
    private final String locationName;
    private final String name;
    private final String note;
    private final String punchDuration;
    private final String punchInTime;
    private final PunchTypeItem punchItem;

    public static /* synthetic */ PunchHistoryItemModel copy$default(PunchHistoryItemModel punchHistoryItemModel, String str, String str2, PunchTypeItem punchTypeItem, String str3, String str4, String str5, String str6, PunchHistoryAlert punchHistoryAlert, boolean z, boolean z2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = punchHistoryItemModel.id;
        }
        if ((i & 2) != 0) {
            str2 = punchHistoryItemModel.name;
        }
        if ((i & 4) != 0) {
            punchTypeItem = punchHistoryItemModel.punchItem;
        }
        if ((i & 8) != 0) {
            str3 = punchHistoryItemModel.punchInTime;
        }
        if ((i & 16) != 0) {
            str4 = punchHistoryItemModel.punchDuration;
        }
        if ((i & 32) != 0) {
            str5 = punchHistoryItemModel.locationName;
        }
        if ((i & 64) != 0) {
            str6 = punchHistoryItemModel.note;
        }
        if ((i & 128) != 0) {
            punchHistoryAlert = punchHistoryItemModel.alert;
        }
        if ((i & 256) != 0) {
            z = punchHistoryItemModel.hasRepairOrders;
        }
        if ((i & 512) != 0) {
            z2 = punchHistoryItemModel.isMissedPunchOut;
        }
        boolean z3 = z;
        boolean z4 = z2;
        String str7 = str6;
        PunchHistoryAlert punchHistoryAlert2 = punchHistoryAlert;
        String str8 = str4;
        String str9 = str5;
        return punchHistoryItemModel.copy(str, str2, punchTypeItem, str3, str8, str9, str7, punchHistoryAlert2, z3, z4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final boolean getIsMissedPunchOut() {
        return this.isMissedPunchOut;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final PunchTypeItem getPunchItem() {
        return this.punchItem;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getPunchInTime() {
        return this.punchInTime;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getPunchDuration() {
        return this.punchDuration;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getLocationName() {
        return this.locationName;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getNote() {
        return this.note;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final PunchHistoryAlert getAlert() {
        return this.alert;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final boolean getHasRepairOrders() {
        return this.hasRepairOrders;
    }

    public final PunchHistoryItemModel copy(String id, String name, PunchTypeItem punchItem, String punchInTime, String punchDuration, String locationName, String note, PunchHistoryAlert alert, boolean hasRepairOrders, boolean isMissedPunchOut) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(punchItem, "punchItem");
        Intrinsics.checkNotNullParameter(punchInTime, "punchInTime");
        return new PunchHistoryItemModel(id, name, punchItem, punchInTime, punchDuration, locationName, note, alert, hasRepairOrders, isMissedPunchOut);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PunchHistoryItemModel)) {
            return false;
        }
        PunchHistoryItemModel punchHistoryItemModel = (PunchHistoryItemModel) other;
        return Intrinsics.areEqual(this.id, punchHistoryItemModel.id) && Intrinsics.areEqual(this.name, punchHistoryItemModel.name) && Intrinsics.areEqual(this.punchItem, punchHistoryItemModel.punchItem) && Intrinsics.areEqual(this.punchInTime, punchHistoryItemModel.punchInTime) && Intrinsics.areEqual(this.punchDuration, punchHistoryItemModel.punchDuration) && Intrinsics.areEqual(this.locationName, punchHistoryItemModel.locationName) && Intrinsics.areEqual(this.note, punchHistoryItemModel.note) && Intrinsics.areEqual(this.alert, punchHistoryItemModel.alert) && this.hasRepairOrders == punchHistoryItemModel.hasRepairOrders && this.isMissedPunchOut == punchHistoryItemModel.isMissedPunchOut;
    }

    public int hashCode() {
        int iHashCode = ((((((this.id.hashCode() * 31) + this.name.hashCode()) * 31) + this.punchItem.hashCode()) * 31) + this.punchInTime.hashCode()) * 31;
        String str = this.punchDuration;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.locationName;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.note;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        PunchHistoryAlert punchHistoryAlert = this.alert;
        return ((((iHashCode4 + (punchHistoryAlert != null ? punchHistoryAlert.hashCode() : 0)) * 31) + Boolean.hashCode(this.hasRepairOrders)) * 31) + Boolean.hashCode(this.isMissedPunchOut);
    }

    public String toString() {
        return "PunchHistoryItemModel(id=" + this.id + ", name=" + this.name + ", punchItem=" + this.punchItem + ", punchInTime=" + this.punchInTime + ", punchDuration=" + this.punchDuration + ", locationName=" + this.locationName + ", note=" + this.note + ", alert=" + this.alert + ", hasRepairOrders=" + this.hasRepairOrders + ", isMissedPunchOut=" + this.isMissedPunchOut + ")";
    }

    public /* synthetic */ PunchHistoryItemModel(int i, String str, String str2, PunchTypeItem punchTypeItem, String str3, String str4, String str5, String str6, PunchHistoryAlert punchHistoryAlert, boolean z, boolean z2, SerializationConstructorMarker serializationConstructorMarker) {
        if (1023 != (i & 1023)) {
            PluginExceptionsKt.throwMissingFieldException(i, 1023, PunchHistoryItemModel$$serializer.INSTANCE.getDescriptor());
        }
        this.id = str;
        this.name = str2;
        this.punchItem = punchTypeItem;
        this.punchInTime = str3;
        this.punchDuration = str4;
        this.locationName = str5;
        this.note = str6;
        this.alert = punchHistoryAlert;
        this.hasRepairOrders = z;
        this.isMissedPunchOut = z2;
    }

    public PunchHistoryItemModel(String id, String name, PunchTypeItem punchItem, String punchInTime, String str, String str2, String str3, PunchHistoryAlert punchHistoryAlert, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(punchItem, "punchItem");
        Intrinsics.checkNotNullParameter(punchInTime, "punchInTime");
        this.id = id;
        this.name = name;
        this.punchItem = punchItem;
        this.punchInTime = punchInTime;
        this.punchDuration = str;
        this.locationName = str2;
        this.note = str3;
        this.alert = punchHistoryAlert;
        this.hasRepairOrders = z;
        this.isMissedPunchOut = z2;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$timemanagement(PunchHistoryItemModel self, CompositeEncoder output, SerialDescriptor serialDesc) {
        output.encodeStringElement(serialDesc, 0, self.getId());
        output.encodeStringElement(serialDesc, 1, self.getName());
        output.encodeSerializableElement(serialDesc, 2, PunchTypeItem$$serializer.INSTANCE, self.punchItem);
        output.encodeStringElement(serialDesc, 3, self.punchInTime);
        output.encodeNullableSerializableElement(serialDesc, 4, StringSerializer.INSTANCE, self.punchDuration);
        output.encodeNullableSerializableElement(serialDesc, 5, StringSerializer.INSTANCE, self.locationName);
        output.encodeNullableSerializableElement(serialDesc, 6, StringSerializer.INSTANCE, self.note);
        output.encodeNullableSerializableElement(serialDesc, 7, PunchHistoryAlert$$serializer.INSTANCE, self.alert);
        output.encodeBooleanElement(serialDesc, 8, self.hasRepairOrders);
        output.encodeBooleanElement(serialDesc, 9, self.isMissedPunchOut);
    }

    @Override // com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timecardDetail.IPunchHistoryItem
    public String getId() {
        return this.id;
    }

    @Override // com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timecardDetail.IPunchHistoryItem
    public String getName() {
        return this.name;
    }

    public final PunchTypeItem getPunchItem() {
        return this.punchItem;
    }

    public final String getPunchInTime() {
        return this.punchInTime;
    }

    public final String getPunchDuration() {
        return this.punchDuration;
    }

    public final String getLocationName() {
        return this.locationName;
    }

    public final String getNote() {
        return this.note;
    }

    public final PunchHistoryAlert getAlert() {
        return this.alert;
    }

    public final boolean getHasRepairOrders() {
        return this.hasRepairOrders;
    }

    public final boolean isMissedPunchOut() {
        return this.isMissedPunchOut;
    }

    /* JADX INFO: compiled from: PunchHistoryItemModel.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J$\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\n\u001a\u00020\u000bJ\u000e\u0010\f\u001a\u00020\r2\u0006\u0010\u0006\u001a\u00020\u0007J\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u000f¨\u0006\u0010"}, d2 = {"Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timecardDetail/PunchHistoryItemModel$Companion;", "", "<init>", "()V", "buildItemFromPunch", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timecardDetail/PunchHistoryItemModel;", "punchItem", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockPunch/selectPunchType/PunchTypeItem;", "alert", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timecardDetail/PunchHistoryAlert;", "isMissedPunchOut", "", "buildROPunchHistoryDetailViewModel", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timecardDetail/roPunchHistoryDetail/ROPunchHistoryDetailViewModel;", "serializer", "Lkotlinx/serialization/KSerializer;", "timemanagement"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<PunchHistoryItemModel> serializer() {
            return PunchHistoryItemModel$$serializer.INSTANCE;
        }

        public static /* synthetic */ PunchHistoryItemModel buildItemFromPunch$default(Companion companion, PunchTypeItem punchTypeItem, PunchHistoryAlert punchHistoryAlert, boolean z, int i, Object obj) {
            if ((i & 2) != 0) {
                punchHistoryAlert = null;
            }
            if ((i & 4) != 0) {
                z = false;
            }
            return companion.buildItemFromPunch(punchTypeItem, punchHistoryAlert, z);
        }

        public final PunchHistoryItemModel buildItemFromPunch(PunchTypeItem punchItem, PunchHistoryAlert alert, boolean isMissedPunchOut) {
            Intrinsics.checkNotNullParameter(punchItem, "punchItem");
            return new PunchHistoryItemModel(punchItem.getId(), PunchTypeItemUtil.Companion.getPunchDescription$default(PunchTypeItemUtil.INSTANCE, punchItem, false, 2, null), punchItem, TimeClockUtil.INSTANCE.formatPunchHistoryTime(punchItem.getPunchInDateTime()), TimeClockUtil.INSTANCE.formatPunchHistoryDuration(punchItem), null, null, alert, !punchItem.getSelectedRepairOrders().isEmpty(), isMissedPunchOut);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final ROPunchHistoryDetailViewModel buildROPunchHistoryDetailViewModel(PunchTypeItem punchItem) {
            String name;
            Intrinsics.checkNotNullParameter(punchItem, "punchItem");
            List<TimeClockRepairOrderModel> selectedRepairOrders = punchItem.getSelectedRepairOrders();
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(selectedRepairOrders, 10));
            for (TimeClockRepairOrderModel timeClockRepairOrderModel : selectedRepairOrders) {
                long id = timeClockRepairOrderModel.getId();
                String repairOrderNumber = timeClockRepairOrderModel.getRepairOrderNumber();
                if (repairOrderNumber == null) {
                    repairOrderNumber = "";
                }
                String vehicleDetails = timeClockRepairOrderModel.getVehicleDetails();
                TimecardLaborAccount selectedLaborAccount = timeClockRepairOrderModel.getSelectedLaborAccount();
                arrayList.add(new ROPunchHistoryDetailItemModel(id, (String) null, repairOrderNumber, vehicleDetails, (String) null, (selectedLaborAccount == null || (name = selectedLaborAccount.getName()) == null) ? "" : name, 18, (DefaultConstructorMarker) null));
            }
            return new ROPunchHistoryDetailViewModel(new ROPunchHistoryDetailModel((List) arrayList, (String) null, 2, (DefaultConstructorMarker) (0 == true ? 1 : 0)));
        }
    }
}
