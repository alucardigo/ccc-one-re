package com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockPunch.roClockIn;

import com.cccis.cccone.rfmobilex.timemanagement.timecards.domainObjects.EligibleTeam;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.domainObjects.EligibleTeam$$serializer;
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
import kotlinx.serialization.internal.LongSerializer;
import kotlinx.serialization.internal.SerializationConstructorMarker;

/* JADX INFO: compiled from: TimeClockSelectRepairOrderModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001f\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 A2\u00020\u0001:\u0002@AB\u0097\u0001\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\b\b\u0002\u0010\r\u001a\u00020\b\u0012\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u0012\u000e\b\u0002\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0003\u0012\u000e\b\u0002\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00110\u0003¢\u0006\u0004\b\u0014\u0010\u0015B¡\u0001\b\u0010\u0012\u0006\u0010\u0016\u001a\u00020\u0017\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\u0006\u0010\r\u001a\u00020\b\u0012\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u0003\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u0012\u000e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u0003\u0012\u000e\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0003\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019¢\u0006\u0004\b\u0014\u0010\u001aJ\u000f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003HÆ\u0003J\t\u0010*\u001a\u00020\bHÆ\u0003J\t\u0010+\u001a\u00020\bHÆ\u0003J\t\u0010,\u001a\u00020\u000bHÆ\u0003J\t\u0010-\u001a\u00020\u000bHÆ\u0003J\t\u0010.\u001a\u00020\bHÆ\u0003J\u0011\u0010/\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u0003HÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u0011HÆ\u0003J\u000f\u00101\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0003HÆ\u0003J\u000f\u00102\u001a\b\u0012\u0004\u0012\u00020\u00110\u0003HÆ\u0003J\u0099\u0001\u00103\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\r\u001a\u00020\b2\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u00032\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00112\u000e\b\u0002\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00032\u000e\b\u0002\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00110\u0003HÆ\u0001J\u0014\u00104\u001a\u00020\b2\b\u00105\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u00106\u001a\u00020\u0017HÖ\u0081\u0004J\n\u00107\u001a\u00020\u000bHÖ\u0081\u0004J%\u00108\u001a\u0002092\u0006\u0010:\u001a\u00020\u00002\u0006\u0010;\u001a\u00020<2\u0006\u0010=\u001a\u00020>H\u0001¢\u0006\u0002\b?R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001cR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\u001eR\u0011\u0010\t\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001eR\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0011\u0010\f\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010!R\u0011\u0010\r\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u001eR\u0019\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u001cR\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0017\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0003¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u001cR\u0017\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00110\u0003¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u001c¨\u0006B"}, d2 = {"Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockPunch/roClockIn/TimeClockSelectRepairOrderModel;", "", "repairOrders", "", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockPunch/roClockIn/TimeClockRepairOrderModel;", "teams", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/EligibleTeam;", "isRepairOrderEligible", "", "multipleRoAndTeamClockingEnabled", "searchTerm", "", "clockInButtonTitle", "isButtonEnabled", "filteredRepairOrderIds", "", "activeFilter", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockPunch/roClockIn/RepairOrderFilterModel;", "lastPunchRepairOrderIds", "availableFilters", "<init>", "(Ljava/util/List;Ljava/util/List;ZZLjava/lang/String;Ljava/lang/String;ZLjava/util/List;Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockPunch/roClockIn/RepairOrderFilterModel;Ljava/util/List;Ljava/util/List;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/util/List;Ljava/util/List;ZZLjava/lang/String;Ljava/lang/String;ZLjava/util/List;Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockPunch/roClockIn/RepairOrderFilterModel;Ljava/util/List;Ljava/util/List;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getRepairOrders", "()Ljava/util/List;", "getTeams", "()Z", "getMultipleRoAndTeamClockingEnabled", "getSearchTerm", "()Ljava/lang/String;", "getClockInButtonTitle", "getFilteredRepairOrderIds", "getActiveFilter", "()Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockPunch/roClockIn/RepairOrderFilterModel;", "getLastPunchRepairOrderIds", "getAvailableFilters", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "copy", "equals", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$timemanagement", "$serializer", "Companion", "timemanagement"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public final /* data */ class TimeClockSelectRepairOrderModel {
    private final RepairOrderFilterModel activeFilter;
    private final List<RepairOrderFilterModel> availableFilters;
    private final String clockInButtonTitle;
    private final List<Long> filteredRepairOrderIds;
    private final boolean isButtonEnabled;
    private final boolean isRepairOrderEligible;
    private final List<Long> lastPunchRepairOrderIds;
    private final boolean multipleRoAndTeamClockingEnabled;
    private final List<TimeClockRepairOrderModel> repairOrders;
    private final String searchTerm;
    private final List<EligibleTeam> teams;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockPunch.roClockIn.TimeClockSelectRepairOrderModel$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return TimeClockSelectRepairOrderModel._childSerializers$_anonymous_();
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockPunch.roClockIn.TimeClockSelectRepairOrderModel$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return TimeClockSelectRepairOrderModel._childSerializers$_anonymous_$0();
        }
    }), null, null, null, null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockPunch.roClockIn.TimeClockSelectRepairOrderModel$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return TimeClockSelectRepairOrderModel._childSerializers$_anonymous_$1();
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockPunch.roClockIn.TimeClockSelectRepairOrderModel$$ExternalSyntheticLambda3
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return TimeClockSelectRepairOrderModel._childSerializers$_anonymous_$2();
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockPunch.roClockIn.TimeClockSelectRepairOrderModel$$ExternalSyntheticLambda4
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return TimeClockSelectRepairOrderModel._childSerializers$_anonymous_$3();
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockPunch.roClockIn.TimeClockSelectRepairOrderModel$$ExternalSyntheticLambda5
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return TimeClockSelectRepairOrderModel._childSerializers$_anonymous_$4();
        }
    })};

    public TimeClockSelectRepairOrderModel() {
        this((List) null, (List) null, false, false, (String) null, (String) null, false, (List) null, (RepairOrderFilterModel) null, (List) null, (List) null, 2047, (DefaultConstructorMarker) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return new ArrayListSerializer(TimeClockRepairOrderModel$$serializer.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$0() {
        return new ArrayListSerializer(EligibleTeam$$serializer.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$1() {
        return new ArrayListSerializer(LongSerializer.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$2() {
        return RepairOrderFilterModel.INSTANCE.serializer();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$3() {
        return new ArrayListSerializer(LongSerializer.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$4() {
        return new ArrayListSerializer(RepairOrderFilterModel.INSTANCE.serializer());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TimeClockSelectRepairOrderModel copy$default(TimeClockSelectRepairOrderModel timeClockSelectRepairOrderModel, List list, List list2, boolean z, boolean z2, String str, String str2, boolean z3, List list3, RepairOrderFilterModel repairOrderFilterModel, List list4, List list5, int i, Object obj) {
        if ((i & 1) != 0) {
            list = timeClockSelectRepairOrderModel.repairOrders;
        }
        if ((i & 2) != 0) {
            list2 = timeClockSelectRepairOrderModel.teams;
        }
        if ((i & 4) != 0) {
            z = timeClockSelectRepairOrderModel.isRepairOrderEligible;
        }
        if ((i & 8) != 0) {
            z2 = timeClockSelectRepairOrderModel.multipleRoAndTeamClockingEnabled;
        }
        if ((i & 16) != 0) {
            str = timeClockSelectRepairOrderModel.searchTerm;
        }
        if ((i & 32) != 0) {
            str2 = timeClockSelectRepairOrderModel.clockInButtonTitle;
        }
        if ((i & 64) != 0) {
            z3 = timeClockSelectRepairOrderModel.isButtonEnabled;
        }
        if ((i & 128) != 0) {
            list3 = timeClockSelectRepairOrderModel.filteredRepairOrderIds;
        }
        if ((i & 256) != 0) {
            repairOrderFilterModel = timeClockSelectRepairOrderModel.activeFilter;
        }
        if ((i & 512) != 0) {
            list4 = timeClockSelectRepairOrderModel.lastPunchRepairOrderIds;
        }
        if ((i & 1024) != 0) {
            list5 = timeClockSelectRepairOrderModel.availableFilters;
        }
        List list6 = list4;
        List list7 = list5;
        List list8 = list3;
        RepairOrderFilterModel repairOrderFilterModel2 = repairOrderFilterModel;
        String str3 = str2;
        boolean z4 = z3;
        String str4 = str;
        boolean z5 = z;
        return timeClockSelectRepairOrderModel.copy(list, list2, z5, z2, str4, str3, z4, list8, repairOrderFilterModel2, list6, list7);
    }

    public final List<TimeClockRepairOrderModel> component1() {
        return this.repairOrders;
    }

    public final List<Long> component10() {
        return this.lastPunchRepairOrderIds;
    }

    public final List<RepairOrderFilterModel> component11() {
        return this.availableFilters;
    }

    public final List<EligibleTeam> component2() {
        return this.teams;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getIsRepairOrderEligible() {
        return this.isRepairOrderEligible;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getMultipleRoAndTeamClockingEnabled() {
        return this.multipleRoAndTeamClockingEnabled;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getSearchTerm() {
        return this.searchTerm;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getClockInButtonTitle() {
        return this.clockInButtonTitle;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getIsButtonEnabled() {
        return this.isButtonEnabled;
    }

    public final List<Long> component8() {
        return this.filteredRepairOrderIds;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final RepairOrderFilterModel getActiveFilter() {
        return this.activeFilter;
    }

    public final TimeClockSelectRepairOrderModel copy(List<TimeClockRepairOrderModel> repairOrders, List<EligibleTeam> teams, boolean isRepairOrderEligible, boolean multipleRoAndTeamClockingEnabled, String searchTerm, String clockInButtonTitle, boolean isButtonEnabled, List<Long> filteredRepairOrderIds, RepairOrderFilterModel activeFilter, List<Long> lastPunchRepairOrderIds, List<? extends RepairOrderFilterModel> availableFilters) {
        Intrinsics.checkNotNullParameter(repairOrders, "repairOrders");
        Intrinsics.checkNotNullParameter(teams, "teams");
        Intrinsics.checkNotNullParameter(searchTerm, "searchTerm");
        Intrinsics.checkNotNullParameter(clockInButtonTitle, "clockInButtonTitle");
        Intrinsics.checkNotNullParameter(lastPunchRepairOrderIds, "lastPunchRepairOrderIds");
        Intrinsics.checkNotNullParameter(availableFilters, "availableFilters");
        return new TimeClockSelectRepairOrderModel(repairOrders, teams, isRepairOrderEligible, multipleRoAndTeamClockingEnabled, searchTerm, clockInButtonTitle, isButtonEnabled, filteredRepairOrderIds, activeFilter, lastPunchRepairOrderIds, availableFilters);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TimeClockSelectRepairOrderModel)) {
            return false;
        }
        TimeClockSelectRepairOrderModel timeClockSelectRepairOrderModel = (TimeClockSelectRepairOrderModel) other;
        return Intrinsics.areEqual(this.repairOrders, timeClockSelectRepairOrderModel.repairOrders) && Intrinsics.areEqual(this.teams, timeClockSelectRepairOrderModel.teams) && this.isRepairOrderEligible == timeClockSelectRepairOrderModel.isRepairOrderEligible && this.multipleRoAndTeamClockingEnabled == timeClockSelectRepairOrderModel.multipleRoAndTeamClockingEnabled && Intrinsics.areEqual(this.searchTerm, timeClockSelectRepairOrderModel.searchTerm) && Intrinsics.areEqual(this.clockInButtonTitle, timeClockSelectRepairOrderModel.clockInButtonTitle) && this.isButtonEnabled == timeClockSelectRepairOrderModel.isButtonEnabled && Intrinsics.areEqual(this.filteredRepairOrderIds, timeClockSelectRepairOrderModel.filteredRepairOrderIds) && Intrinsics.areEqual(this.activeFilter, timeClockSelectRepairOrderModel.activeFilter) && Intrinsics.areEqual(this.lastPunchRepairOrderIds, timeClockSelectRepairOrderModel.lastPunchRepairOrderIds) && Intrinsics.areEqual(this.availableFilters, timeClockSelectRepairOrderModel.availableFilters);
    }

    public int hashCode() {
        int iHashCode = ((((((((((((this.repairOrders.hashCode() * 31) + this.teams.hashCode()) * 31) + Boolean.hashCode(this.isRepairOrderEligible)) * 31) + Boolean.hashCode(this.multipleRoAndTeamClockingEnabled)) * 31) + this.searchTerm.hashCode()) * 31) + this.clockInButtonTitle.hashCode()) * 31) + Boolean.hashCode(this.isButtonEnabled)) * 31;
        List<Long> list = this.filteredRepairOrderIds;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        RepairOrderFilterModel repairOrderFilterModel = this.activeFilter;
        return ((((iHashCode2 + (repairOrderFilterModel != null ? repairOrderFilterModel.hashCode() : 0)) * 31) + this.lastPunchRepairOrderIds.hashCode()) * 31) + this.availableFilters.hashCode();
    }

    public String toString() {
        return "TimeClockSelectRepairOrderModel(repairOrders=" + this.repairOrders + ", teams=" + this.teams + ", isRepairOrderEligible=" + this.isRepairOrderEligible + ", multipleRoAndTeamClockingEnabled=" + this.multipleRoAndTeamClockingEnabled + ", searchTerm=" + this.searchTerm + ", clockInButtonTitle=" + this.clockInButtonTitle + ", isButtonEnabled=" + this.isButtonEnabled + ", filteredRepairOrderIds=" + this.filteredRepairOrderIds + ", activeFilter=" + this.activeFilter + ", lastPunchRepairOrderIds=" + this.lastPunchRepairOrderIds + ", availableFilters=" + this.availableFilters + ")";
    }

    /* JADX INFO: compiled from: TimeClockSelectRepairOrderModel.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockPunch/roClockIn/TimeClockSelectRepairOrderModel$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockPunch/roClockIn/TimeClockSelectRepairOrderModel;", "timemanagement"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<TimeClockSelectRepairOrderModel> serializer() {
            return TimeClockSelectRepairOrderModel$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ TimeClockSelectRepairOrderModel(int i, List list, List list2, boolean z, boolean z2, String str, String str2, boolean z3, List list3, RepairOrderFilterModel repairOrderFilterModel, List list4, List list5, SerializationConstructorMarker serializationConstructorMarker) {
        this.repairOrders = (i & 1) == 0 ? CollectionsKt.emptyList() : list;
        if ((i & 2) == 0) {
            this.teams = CollectionsKt.emptyList();
        } else {
            this.teams = list2;
        }
        if ((i & 4) == 0) {
            this.isRepairOrderEligible = false;
        } else {
            this.isRepairOrderEligible = z;
        }
        if ((i & 8) == 0) {
            this.multipleRoAndTeamClockingEnabled = false;
        } else {
            this.multipleRoAndTeamClockingEnabled = z2;
        }
        if ((i & 16) == 0) {
            this.searchTerm = "";
        } else {
            this.searchTerm = str;
        }
        if ((i & 32) == 0) {
            this.clockInButtonTitle = "CLOCK INTO 0 ROS";
        } else {
            this.clockInButtonTitle = str2;
        }
        if ((i & 64) == 0) {
            this.isButtonEnabled = false;
        } else {
            this.isButtonEnabled = z3;
        }
        if ((i & 128) == 0) {
            this.filteredRepairOrderIds = null;
        } else {
            this.filteredRepairOrderIds = list3;
        }
        if ((i & 256) == 0) {
            this.activeFilter = null;
        } else {
            this.activeFilter = repairOrderFilterModel;
        }
        if ((i & 512) == 0) {
            this.lastPunchRepairOrderIds = CollectionsKt.emptyList();
        } else {
            this.lastPunchRepairOrderIds = list4;
        }
        if ((i & 1024) == 0) {
            this.availableFilters = CollectionsKt.emptyList();
        } else {
            this.availableFilters = list5;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public TimeClockSelectRepairOrderModel(List<TimeClockRepairOrderModel> repairOrders, List<EligibleTeam> teams, boolean z, boolean z2, String searchTerm, String clockInButtonTitle, boolean z3, List<Long> list, RepairOrderFilterModel repairOrderFilterModel, List<Long> lastPunchRepairOrderIds, List<? extends RepairOrderFilterModel> availableFilters) {
        Intrinsics.checkNotNullParameter(repairOrders, "repairOrders");
        Intrinsics.checkNotNullParameter(teams, "teams");
        Intrinsics.checkNotNullParameter(searchTerm, "searchTerm");
        Intrinsics.checkNotNullParameter(clockInButtonTitle, "clockInButtonTitle");
        Intrinsics.checkNotNullParameter(lastPunchRepairOrderIds, "lastPunchRepairOrderIds");
        Intrinsics.checkNotNullParameter(availableFilters, "availableFilters");
        this.repairOrders = repairOrders;
        this.teams = teams;
        this.isRepairOrderEligible = z;
        this.multipleRoAndTeamClockingEnabled = z2;
        this.searchTerm = searchTerm;
        this.clockInButtonTitle = clockInButtonTitle;
        this.isButtonEnabled = z3;
        this.filteredRepairOrderIds = list;
        this.activeFilter = repairOrderFilterModel;
        this.lastPunchRepairOrderIds = lastPunchRepairOrderIds;
        this.availableFilters = availableFilters;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$timemanagement(TimeClockSelectRepairOrderModel self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
        if (output.shouldEncodeElementDefault(serialDesc, 0) || !Intrinsics.areEqual(self.repairOrders, CollectionsKt.emptyList())) {
            output.encodeSerializableElement(serialDesc, 0, lazyArr[0].getValue(), self.repairOrders);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 1) || !Intrinsics.areEqual(self.teams, CollectionsKt.emptyList())) {
            output.encodeSerializableElement(serialDesc, 1, lazyArr[1].getValue(), self.teams);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 2) || self.isRepairOrderEligible) {
            output.encodeBooleanElement(serialDesc, 2, self.isRepairOrderEligible);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 3) || self.multipleRoAndTeamClockingEnabled) {
            output.encodeBooleanElement(serialDesc, 3, self.multipleRoAndTeamClockingEnabled);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 4) || !Intrinsics.areEqual(self.searchTerm, "")) {
            output.encodeStringElement(serialDesc, 4, self.searchTerm);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 5) || !Intrinsics.areEqual(self.clockInButtonTitle, "CLOCK INTO 0 ROS")) {
            output.encodeStringElement(serialDesc, 5, self.clockInButtonTitle);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 6) || self.isButtonEnabled) {
            output.encodeBooleanElement(serialDesc, 6, self.isButtonEnabled);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 7) || self.filteredRepairOrderIds != null) {
            output.encodeNullableSerializableElement(serialDesc, 7, lazyArr[7].getValue(), self.filteredRepairOrderIds);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 8) || self.activeFilter != null) {
            output.encodeNullableSerializableElement(serialDesc, 8, lazyArr[8].getValue(), self.activeFilter);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 9) || !Intrinsics.areEqual(self.lastPunchRepairOrderIds, CollectionsKt.emptyList())) {
            output.encodeSerializableElement(serialDesc, 9, lazyArr[9].getValue(), self.lastPunchRepairOrderIds);
        }
        if (!output.shouldEncodeElementDefault(serialDesc, 10) && Intrinsics.areEqual(self.availableFilters, CollectionsKt.emptyList())) {
            return;
        }
        output.encodeSerializableElement(serialDesc, 10, lazyArr[10].getValue(), self.availableFilters);
    }

    public /* synthetic */ TimeClockSelectRepairOrderModel(List list, List list2, boolean z, boolean z2, String str, String str2, boolean z3, List list3, RepairOrderFilterModel repairOrderFilterModel, List list4, List list5, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? CollectionsKt.emptyList() : list, (i & 2) != 0 ? CollectionsKt.emptyList() : list2, (i & 4) != 0 ? false : z, (i & 8) != 0 ? false : z2, (i & 16) != 0 ? "" : str, (i & 32) != 0 ? "CLOCK INTO 0 ROS" : str2, (i & 64) != 0 ? false : z3, (i & 128) != 0 ? null : list3, (i & 256) != 0 ? null : repairOrderFilterModel, (i & 512) != 0 ? CollectionsKt.emptyList() : list4, (i & 1024) != 0 ? CollectionsKt.emptyList() : list5);
    }

    public final List<TimeClockRepairOrderModel> getRepairOrders() {
        return this.repairOrders;
    }

    public final List<EligibleTeam> getTeams() {
        return this.teams;
    }

    public final boolean isRepairOrderEligible() {
        return this.isRepairOrderEligible;
    }

    public final boolean getMultipleRoAndTeamClockingEnabled() {
        return this.multipleRoAndTeamClockingEnabled;
    }

    public final String getSearchTerm() {
        return this.searchTerm;
    }

    public final String getClockInButtonTitle() {
        return this.clockInButtonTitle;
    }

    public final boolean isButtonEnabled() {
        return this.isButtonEnabled;
    }

    public final List<Long> getFilteredRepairOrderIds() {
        return this.filteredRepairOrderIds;
    }

    public final RepairOrderFilterModel getActiveFilter() {
        return this.activeFilter;
    }

    public final List<Long> getLastPunchRepairOrderIds() {
        return this.lastPunchRepairOrderIds;
    }

    public final List<RepairOrderFilterModel> getAvailableFilters() {
        return this.availableFilters;
    }
}
