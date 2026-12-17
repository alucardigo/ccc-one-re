package com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockPunch.selectLaborType;

import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockPunch.roClockIn.TimeClockRepairOrderModel;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockPunch.roClockIn.TimeClockRepairOrderModel$$serializer;
import io.ktor.http.LinkHeader;
import java.util.Collection;
import java.util.Iterator;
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
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.SerializationConstructorMarker;

/* JADX INFO: compiled from: TimeClockSelectLaborTypeModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 12\u00020\u0001:\u000212BY\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u000b\u001a\u00020\t\u0012\b\b\u0002\u0010\f\u001a\u00020\t¢\u0006\u0004\b\r\u0010\u000eBg\b\u0010\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\u000b\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\t\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\r\u0010\u0013J\u000f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0007HÆ\u0003J\t\u0010 \u001a\u00020\tHÆ\u0003J\t\u0010!\u001a\u00020\u0007HÆ\u0003J\t\u0010\"\u001a\u00020\tHÆ\u0003J\t\u0010#\u001a\u00020\tHÆ\u0003J[\u0010$\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\tHÆ\u0001J\u0014\u0010%\u001a\u00020\t2\b\u0010&\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010'\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010(\u001a\u00020\u0007HÖ\u0081\u0004J%\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020\u00002\u0006\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020/H\u0001¢\u0006\u0002\b0R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0019R\u0011\u0010\n\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0018R\u0011\u0010\u000b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0019R\u0011\u0010\f\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u0019R\u0011\u0010\u001b\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u0018¨\u00063"}, d2 = {"Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockPunch/selectLaborType/TimeClockSelectLaborTypeModel;", "", "repairOrders", "", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockPunch/roClockIn/TimeClockRepairOrderModel;", "fullRepairOrderList", "clockInButtonTitle", "", "isClockInButtonEnabled", "", "addTeamButtonTitle", "isAddTeamButtonEnabled", "isNew", "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/lang/String;ZLjava/lang/String;ZZ)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/util/List;Ljava/util/List;Ljava/lang/String;ZLjava/lang/String;ZZLkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getRepairOrders", "()Ljava/util/List;", "getFullRepairOrderList", "getClockInButtonTitle", "()Ljava/lang/String;", "()Z", "getAddTeamButtonTitle", LinkHeader.Parameters.Title, "getTitle", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$timemanagement", "Companion", "$serializer", "timemanagement"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public final /* data */ class TimeClockSelectLaborTypeModel {
    private final String addTeamButtonTitle;
    private final String clockInButtonTitle;
    private final List<TimeClockRepairOrderModel> fullRepairOrderList;
    private final boolean isAddTeamButtonEnabled;
    private final boolean isClockInButtonEnabled;
    private final boolean isNew;
    private final List<TimeClockRepairOrderModel> repairOrders;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockPunch.selectLaborType.TimeClockSelectLaborTypeModel$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return TimeClockSelectLaborTypeModel._childSerializers$_anonymous_();
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockPunch.selectLaborType.TimeClockSelectLaborTypeModel$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return TimeClockSelectLaborTypeModel._childSerializers$_anonymous_$0();
        }
    }), null, null, null, null, null};

    public TimeClockSelectLaborTypeModel() {
        this((List) null, (List) null, (String) null, false, (String) null, false, false, 127, (DefaultConstructorMarker) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return new ArrayListSerializer(TimeClockRepairOrderModel$$serializer.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$0() {
        return new ArrayListSerializer(TimeClockRepairOrderModel$$serializer.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TimeClockSelectLaborTypeModel copy$default(TimeClockSelectLaborTypeModel timeClockSelectLaborTypeModel, List list, List list2, String str, boolean z, String str2, boolean z2, boolean z3, int i, Object obj) {
        if ((i & 1) != 0) {
            list = timeClockSelectLaborTypeModel.repairOrders;
        }
        if ((i & 2) != 0) {
            list2 = timeClockSelectLaborTypeModel.fullRepairOrderList;
        }
        if ((i & 4) != 0) {
            str = timeClockSelectLaborTypeModel.clockInButtonTitle;
        }
        if ((i & 8) != 0) {
            z = timeClockSelectLaborTypeModel.isClockInButtonEnabled;
        }
        if ((i & 16) != 0) {
            str2 = timeClockSelectLaborTypeModel.addTeamButtonTitle;
        }
        if ((i & 32) != 0) {
            z2 = timeClockSelectLaborTypeModel.isAddTeamButtonEnabled;
        }
        if ((i & 64) != 0) {
            z3 = timeClockSelectLaborTypeModel.isNew;
        }
        boolean z4 = z2;
        boolean z5 = z3;
        String str3 = str2;
        String str4 = str;
        return timeClockSelectLaborTypeModel.copy(list, list2, str4, z, str3, z4, z5);
    }

    public final List<TimeClockRepairOrderModel> component1() {
        return this.repairOrders;
    }

    public final List<TimeClockRepairOrderModel> component2() {
        return this.fullRepairOrderList;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getClockInButtonTitle() {
        return this.clockInButtonTitle;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getIsClockInButtonEnabled() {
        return this.isClockInButtonEnabled;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getAddTeamButtonTitle() {
        return this.addTeamButtonTitle;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getIsAddTeamButtonEnabled() {
        return this.isAddTeamButtonEnabled;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getIsNew() {
        return this.isNew;
    }

    public final TimeClockSelectLaborTypeModel copy(List<TimeClockRepairOrderModel> repairOrders, List<TimeClockRepairOrderModel> fullRepairOrderList, String clockInButtonTitle, boolean isClockInButtonEnabled, String addTeamButtonTitle, boolean isAddTeamButtonEnabled, boolean isNew) {
        Intrinsics.checkNotNullParameter(repairOrders, "repairOrders");
        Intrinsics.checkNotNullParameter(fullRepairOrderList, "fullRepairOrderList");
        Intrinsics.checkNotNullParameter(clockInButtonTitle, "clockInButtonTitle");
        Intrinsics.checkNotNullParameter(addTeamButtonTitle, "addTeamButtonTitle");
        return new TimeClockSelectLaborTypeModel(repairOrders, fullRepairOrderList, clockInButtonTitle, isClockInButtonEnabled, addTeamButtonTitle, isAddTeamButtonEnabled, isNew);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TimeClockSelectLaborTypeModel)) {
            return false;
        }
        TimeClockSelectLaborTypeModel timeClockSelectLaborTypeModel = (TimeClockSelectLaborTypeModel) other;
        return Intrinsics.areEqual(this.repairOrders, timeClockSelectLaborTypeModel.repairOrders) && Intrinsics.areEqual(this.fullRepairOrderList, timeClockSelectLaborTypeModel.fullRepairOrderList) && Intrinsics.areEqual(this.clockInButtonTitle, timeClockSelectLaborTypeModel.clockInButtonTitle) && this.isClockInButtonEnabled == timeClockSelectLaborTypeModel.isClockInButtonEnabled && Intrinsics.areEqual(this.addTeamButtonTitle, timeClockSelectLaborTypeModel.addTeamButtonTitle) && this.isAddTeamButtonEnabled == timeClockSelectLaborTypeModel.isAddTeamButtonEnabled && this.isNew == timeClockSelectLaborTypeModel.isNew;
    }

    public int hashCode() {
        return (((((((((((this.repairOrders.hashCode() * 31) + this.fullRepairOrderList.hashCode()) * 31) + this.clockInButtonTitle.hashCode()) * 31) + Boolean.hashCode(this.isClockInButtonEnabled)) * 31) + this.addTeamButtonTitle.hashCode()) * 31) + Boolean.hashCode(this.isAddTeamButtonEnabled)) * 31) + Boolean.hashCode(this.isNew);
    }

    public String toString() {
        return "TimeClockSelectLaborTypeModel(repairOrders=" + this.repairOrders + ", fullRepairOrderList=" + this.fullRepairOrderList + ", clockInButtonTitle=" + this.clockInButtonTitle + ", isClockInButtonEnabled=" + this.isClockInButtonEnabled + ", addTeamButtonTitle=" + this.addTeamButtonTitle + ", isAddTeamButtonEnabled=" + this.isAddTeamButtonEnabled + ", isNew=" + this.isNew + ")";
    }

    public /* synthetic */ TimeClockSelectLaborTypeModel(int i, List list, List list2, String str, boolean z, String str2, boolean z2, boolean z3, SerializationConstructorMarker serializationConstructorMarker) {
        this.repairOrders = (i & 1) == 0 ? CollectionsKt.emptyList() : list;
        if ((i & 2) == 0) {
            this.fullRepairOrderList = CollectionsKt.emptyList();
        } else {
            this.fullRepairOrderList = list2;
        }
        if ((i & 4) == 0) {
            this.clockInButtonTitle = "START RO CLOCK";
        } else {
            this.clockInButtonTitle = str;
        }
        if ((i & 8) == 0) {
            this.isClockInButtonEnabled = true;
        } else {
            this.isClockInButtonEnabled = z;
        }
        if ((i & 16) == 0) {
            this.addTeamButtonTitle = "ADD TEAM";
        } else {
            this.addTeamButtonTitle = str2;
        }
        if ((i & 32) == 0) {
            this.isAddTeamButtonEnabled = true;
        } else {
            this.isAddTeamButtonEnabled = z2;
        }
        if ((i & 64) == 0) {
            this.isNew = true;
        } else {
            this.isNew = z3;
        }
    }

    public TimeClockSelectLaborTypeModel(List<TimeClockRepairOrderModel> repairOrders, List<TimeClockRepairOrderModel> fullRepairOrderList, String clockInButtonTitle, boolean z, String addTeamButtonTitle, boolean z2, boolean z3) {
        Intrinsics.checkNotNullParameter(repairOrders, "repairOrders");
        Intrinsics.checkNotNullParameter(fullRepairOrderList, "fullRepairOrderList");
        Intrinsics.checkNotNullParameter(clockInButtonTitle, "clockInButtonTitle");
        Intrinsics.checkNotNullParameter(addTeamButtonTitle, "addTeamButtonTitle");
        this.repairOrders = repairOrders;
        this.fullRepairOrderList = fullRepairOrderList;
        this.clockInButtonTitle = clockInButtonTitle;
        this.isClockInButtonEnabled = z;
        this.addTeamButtonTitle = addTeamButtonTitle;
        this.isAddTeamButtonEnabled = z2;
        this.isNew = z3;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$timemanagement(TimeClockSelectLaborTypeModel self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
        if (output.shouldEncodeElementDefault(serialDesc, 0) || !Intrinsics.areEqual(self.repairOrders, CollectionsKt.emptyList())) {
            output.encodeSerializableElement(serialDesc, 0, lazyArr[0].getValue(), self.repairOrders);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 1) || !Intrinsics.areEqual(self.fullRepairOrderList, CollectionsKt.emptyList())) {
            output.encodeSerializableElement(serialDesc, 1, lazyArr[1].getValue(), self.fullRepairOrderList);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 2) || !Intrinsics.areEqual(self.clockInButtonTitle, "START RO CLOCK")) {
            output.encodeStringElement(serialDesc, 2, self.clockInButtonTitle);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 3) || !self.isClockInButtonEnabled) {
            output.encodeBooleanElement(serialDesc, 3, self.isClockInButtonEnabled);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 4) || !Intrinsics.areEqual(self.addTeamButtonTitle, "ADD TEAM")) {
            output.encodeStringElement(serialDesc, 4, self.addTeamButtonTitle);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 5) || !self.isAddTeamButtonEnabled) {
            output.encodeBooleanElement(serialDesc, 5, self.isAddTeamButtonEnabled);
        }
        if (!output.shouldEncodeElementDefault(serialDesc, 6) && self.isNew) {
            return;
        }
        output.encodeBooleanElement(serialDesc, 6, self.isNew);
    }

    public /* synthetic */ TimeClockSelectLaborTypeModel(List list, List list2, String str, boolean z, String str2, boolean z2, boolean z3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? CollectionsKt.emptyList() : list, (i & 2) != 0 ? CollectionsKt.emptyList() : list2, (i & 4) != 0 ? "START RO CLOCK" : str, (i & 8) != 0 ? true : z, (i & 16) != 0 ? "ADD TEAM" : str2, (i & 32) != 0 ? true : z2, (i & 64) != 0 ? true : z3);
    }

    public final List<TimeClockRepairOrderModel> getRepairOrders() {
        return this.repairOrders;
    }

    public final List<TimeClockRepairOrderModel> getFullRepairOrderList() {
        return this.fullRepairOrderList;
    }

    public final String getClockInButtonTitle() {
        return this.clockInButtonTitle;
    }

    public final boolean isClockInButtonEnabled() {
        return this.isClockInButtonEnabled;
    }

    public final String getAddTeamButtonTitle() {
        return this.addTeamButtonTitle;
    }

    public final boolean isAddTeamButtonEnabled() {
        return this.isAddTeamButtonEnabled;
    }

    public final boolean isNew() {
        return this.isNew;
    }

    public final String getTitle() {
        return this.repairOrders.size() + " ROs to clock-in";
    }

    /* JADX INFO: compiled from: TimeClockSelectLaborTypeModel.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\"\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007J\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u000b¨\u0006\f"}, d2 = {"Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockPunch/selectLaborType/TimeClockSelectLaborTypeModel$Companion;", "", "<init>", "()V", "create", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockPunch/selectLaborType/TimeClockSelectLaborTypeModel;", "repairOrders", "", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockPunch/roClockIn/TimeClockRepairOrderModel;", "fullRepairOrderList", "serializer", "Lkotlinx/serialization/KSerializer;", "timemanagement"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<TimeClockSelectLaborTypeModel> serializer() {
            return TimeClockSelectLaborTypeModel$$serializer.INSTANCE;
        }

        public final TimeClockSelectLaborTypeModel create(List<TimeClockRepairOrderModel> repairOrders, List<TimeClockRepairOrderModel> fullRepairOrderList) {
            Intrinsics.checkNotNullParameter(repairOrders, "repairOrders");
            Intrinsics.checkNotNullParameter(fullRepairOrderList, "fullRepairOrderList");
            List<TimeClockRepairOrderModel> list = repairOrders;
            boolean z = true;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    if (((TimeClockRepairOrderModel) it.next()).getSelectedLaborAccount() == null) {
                        z = false;
                        break;
                    }
                }
            }
            boolean z2 = z;
            return new TimeClockSelectLaborTypeModel((List) repairOrders, (List) fullRepairOrderList, "START RO CLOCK", z2, "ADD TEAM", z2, false, 64, (DefaultConstructorMarker) null);
        }
    }
}
