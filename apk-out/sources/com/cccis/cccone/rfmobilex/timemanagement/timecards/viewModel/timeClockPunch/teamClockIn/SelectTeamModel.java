package com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockPunch.teamClockIn;

import io.ktor.http.LinkHeader;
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

/* JADX INFO: compiled from: SelectTeamModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 12\u00020\u0001:\u000201BA\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fBO\b\u0010\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u000b\u0010\u0011J\u000f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\t\u0010 \u001a\u00020\u0007HÆ\u0003J\t\u0010!\u001a\u00020\tHÆ\u0003J\t\u0010\"\u001a\u00020\tHÆ\u0003JC\u0010#\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\tHÆ\u0001J\u0014\u0010$\u001a\u00020\t2\b\u0010%\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010&\u001a\u00020\u000eHÖ\u0081\u0004J\n\u0010'\u001a\u00020\u0007HÖ\u0081\u0004J%\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020\u00002\u0006\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020.H\u0001¢\u0006\u0002\b/R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0018R\u0011\u0010\n\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0018R\u0011\u0010\u001a\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u0017R\u0011\u0010\u001c\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u0017¨\u00062"}, d2 = {"Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockPunch/teamClockIn/SelectTeamModel;", "", "teams", "", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockPunch/teamClockIn/SelectTeamItemModel;", "selectedTeam", "buttonTitle", "", "isButtonEnabled", "", "multipleRoAndTeamClockingEnabled", "<init>", "(Ljava/util/List;Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockPunch/teamClockIn/SelectTeamItemModel;Ljava/lang/String;ZZ)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/util/List;Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockPunch/teamClockIn/SelectTeamItemModel;Ljava/lang/String;ZZLkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getTeams", "()Ljava/util/List;", "getSelectedTeam", "()Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockPunch/teamClockIn/SelectTeamItemModel;", "getButtonTitle", "()Ljava/lang/String;", "()Z", "getMultipleRoAndTeamClockingEnabled", "id", "getId", LinkHeader.Parameters.Title, "getTitle", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$timemanagement", "$serializer", "Companion", "timemanagement"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public final /* data */ class SelectTeamModel {
    private final String buttonTitle;
    private final boolean isButtonEnabled;
    private final boolean multipleRoAndTeamClockingEnabled;
    private final SelectTeamItemModel selectedTeam;
    private final List<SelectTeamItemModel> teams;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockPunch.teamClockIn.SelectTeamModel$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return SelectTeamModel._childSerializers$_anonymous_();
        }
    }), null, null, null, null};

    public SelectTeamModel() {
        this((List) null, (SelectTeamItemModel) null, (String) null, false, false, 31, (DefaultConstructorMarker) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return new ArrayListSerializer(SelectTeamItemModel$$serializer.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SelectTeamModel copy$default(SelectTeamModel selectTeamModel, List list, SelectTeamItemModel selectTeamItemModel, String str, boolean z, boolean z2, int i, Object obj) {
        if ((i & 1) != 0) {
            list = selectTeamModel.teams;
        }
        if ((i & 2) != 0) {
            selectTeamItemModel = selectTeamModel.selectedTeam;
        }
        if ((i & 4) != 0) {
            str = selectTeamModel.buttonTitle;
        }
        if ((i & 8) != 0) {
            z = selectTeamModel.isButtonEnabled;
        }
        if ((i & 16) != 0) {
            z2 = selectTeamModel.multipleRoAndTeamClockingEnabled;
        }
        boolean z3 = z2;
        String str2 = str;
        return selectTeamModel.copy(list, selectTeamItemModel, str2, z, z3);
    }

    public final List<SelectTeamItemModel> component1() {
        return this.teams;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final SelectTeamItemModel getSelectedTeam() {
        return this.selectedTeam;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getButtonTitle() {
        return this.buttonTitle;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getIsButtonEnabled() {
        return this.isButtonEnabled;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getMultipleRoAndTeamClockingEnabled() {
        return this.multipleRoAndTeamClockingEnabled;
    }

    public final SelectTeamModel copy(List<SelectTeamItemModel> teams, SelectTeamItemModel selectedTeam, String buttonTitle, boolean isButtonEnabled, boolean multipleRoAndTeamClockingEnabled) {
        Intrinsics.checkNotNullParameter(teams, "teams");
        Intrinsics.checkNotNullParameter(buttonTitle, "buttonTitle");
        return new SelectTeamModel(teams, selectedTeam, buttonTitle, isButtonEnabled, multipleRoAndTeamClockingEnabled);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SelectTeamModel)) {
            return false;
        }
        SelectTeamModel selectTeamModel = (SelectTeamModel) other;
        return Intrinsics.areEqual(this.teams, selectTeamModel.teams) && Intrinsics.areEqual(this.selectedTeam, selectTeamModel.selectedTeam) && Intrinsics.areEqual(this.buttonTitle, selectTeamModel.buttonTitle) && this.isButtonEnabled == selectTeamModel.isButtonEnabled && this.multipleRoAndTeamClockingEnabled == selectTeamModel.multipleRoAndTeamClockingEnabled;
    }

    public int hashCode() {
        int iHashCode = this.teams.hashCode() * 31;
        SelectTeamItemModel selectTeamItemModel = this.selectedTeam;
        return ((((((iHashCode + (selectTeamItemModel == null ? 0 : selectTeamItemModel.hashCode())) * 31) + this.buttonTitle.hashCode()) * 31) + Boolean.hashCode(this.isButtonEnabled)) * 31) + Boolean.hashCode(this.multipleRoAndTeamClockingEnabled);
    }

    public String toString() {
        return "SelectTeamModel(teams=" + this.teams + ", selectedTeam=" + this.selectedTeam + ", buttonTitle=" + this.buttonTitle + ", isButtonEnabled=" + this.isButtonEnabled + ", multipleRoAndTeamClockingEnabled=" + this.multipleRoAndTeamClockingEnabled + ")";
    }

    /* JADX INFO: compiled from: SelectTeamModel.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockPunch/teamClockIn/SelectTeamModel$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockPunch/teamClockIn/SelectTeamModel;", "timemanagement"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<SelectTeamModel> serializer() {
            return SelectTeamModel$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ SelectTeamModel(int i, List list, SelectTeamItemModel selectTeamItemModel, String str, boolean z, boolean z2, SerializationConstructorMarker serializationConstructorMarker) {
        this.teams = (i & 1) == 0 ? CollectionsKt.emptyList() : list;
        if ((i & 2) == 0) {
            this.selectedTeam = null;
        } else {
            this.selectedTeam = selectTeamItemModel;
        }
        if ((i & 4) == 0) {
            this.buttonTitle = "CLOCK INTO RO & TEAM";
        } else {
            this.buttonTitle = str;
        }
        if ((i & 8) == 0) {
            this.isButtonEnabled = false;
        } else {
            this.isButtonEnabled = z;
        }
        if ((i & 16) == 0) {
            this.multipleRoAndTeamClockingEnabled = false;
        } else {
            this.multipleRoAndTeamClockingEnabled = z2;
        }
    }

    public SelectTeamModel(List<SelectTeamItemModel> teams, SelectTeamItemModel selectTeamItemModel, String buttonTitle, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(teams, "teams");
        Intrinsics.checkNotNullParameter(buttonTitle, "buttonTitle");
        this.teams = teams;
        this.selectedTeam = selectTeamItemModel;
        this.buttonTitle = buttonTitle;
        this.isButtonEnabled = z;
        this.multipleRoAndTeamClockingEnabled = z2;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$timemanagement(SelectTeamModel self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
        if (output.shouldEncodeElementDefault(serialDesc, 0) || !Intrinsics.areEqual(self.teams, CollectionsKt.emptyList())) {
            output.encodeSerializableElement(serialDesc, 0, lazyArr[0].getValue(), self.teams);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 1) || self.selectedTeam != null) {
            output.encodeNullableSerializableElement(serialDesc, 1, SelectTeamItemModel$$serializer.INSTANCE, self.selectedTeam);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 2) || !Intrinsics.areEqual(self.buttonTitle, "CLOCK INTO RO & TEAM")) {
            output.encodeStringElement(serialDesc, 2, self.buttonTitle);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 3) || self.isButtonEnabled) {
            output.encodeBooleanElement(serialDesc, 3, self.isButtonEnabled);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 4) || self.multipleRoAndTeamClockingEnabled) {
            output.encodeBooleanElement(serialDesc, 4, self.multipleRoAndTeamClockingEnabled);
        }
    }

    public /* synthetic */ SelectTeamModel(List list, SelectTeamItemModel selectTeamItemModel, String str, boolean z, boolean z2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? CollectionsKt.emptyList() : list, (i & 2) != 0 ? null : selectTeamItemModel, (i & 4) != 0 ? "CLOCK INTO RO & TEAM" : str, (i & 8) != 0 ? false : z, (i & 16) != 0 ? false : z2);
    }

    public final List<SelectTeamItemModel> getTeams() {
        return this.teams;
    }

    public final SelectTeamItemModel getSelectedTeam() {
        return this.selectedTeam;
    }

    public final String getButtonTitle() {
        return this.buttonTitle;
    }

    public final boolean isButtonEnabled() {
        return this.isButtonEnabled;
    }

    public final boolean getMultipleRoAndTeamClockingEnabled() {
        return this.multipleRoAndTeamClockingEnabled;
    }

    public final String getId() {
        return "SelectTeam";
    }

    public final String getTitle() {
        return "Select team to clock-in";
    }
}
