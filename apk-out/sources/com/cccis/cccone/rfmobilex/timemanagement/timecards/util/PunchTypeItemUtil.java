package com.cccis.cccone.rfmobilex.timemanagement.timecards.util;

import com.cccis.cccone.rfmobilex.timemanagement.timecards.domainObjects.EligibleTeam;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.domainObjects.PunchType;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.domainObjects.TimecardPunch;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.domainObjects.TimecardResponseRepairOrder;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.domainObjects.TimecardResponseTeam;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockPunch.roClockIn.TimeClockRepairOrderModel;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockPunch.selectPunchType.PunchTypeItem;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: PunchTypeItemUtil.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/util/PunchTypeItemUtil;", "", "<init>", "()V", "Companion", "timemanagement"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class PunchTypeItemUtil {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: PunchTypeItemUtil.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\tJ\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u000b¨\u0006\f"}, d2 = {"Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/util/PunchTypeItemUtil$Companion;", "", "<init>", "()V", "getPunchDescription", "", "item", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockPunch/selectPunchType/PunchTypeItem;", "isForConfirmation", "", "punch", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/TimecardPunch;", "timemanagement"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public static /* synthetic */ String getPunchDescription$default(Companion companion, PunchTypeItem punchTypeItem, boolean z, int i, Object obj) {
            if ((i & 2) != 0) {
                z = false;
            }
            return companion.getPunchDescription(punchTypeItem, z);
        }

        public final String getPunchDescription(PunchTypeItem item, boolean isForConfirmation) {
            String teamName;
            Intrinsics.checkNotNullParameter(item, "item");
            if (item.getType() == PunchType.Break) {
                if (isForConfirmation) {
                    return item.getConfirmationPunchDisplayName();
                }
                return item.getTimeclockDisplayName();
            }
            EligibleTeam team = item.getTeam();
            if (team != null) {
                boolean zContains = StringsKt.contains((CharSequence) team.getTeamName(), (CharSequence) "team", true);
                teamName = team.getTeamName();
                if (!zContains) {
                    teamName = teamName + " Team";
                }
            } else {
                teamName = null;
            }
            if (item.getSelectedRepairOrders().size() <= 0) {
                return teamName == null ? item.getTimeclockDisplayName() : teamName;
            }
            if (item.getSelectedRepairOrders().size() != 1) {
                if (teamName == null) {
                    return "Repair Orders";
                }
                return "ROs + " + teamName;
            }
            TimeClockRepairOrderModel timeClockRepairOrderModel = (TimeClockRepairOrderModel) CollectionsKt.first((List) item.getSelectedRepairOrders());
            if (teamName != null) {
                return "RO " + timeClockRepairOrderModel.getRepairOrderNumber() + " + " + teamName;
            }
            return "RO " + timeClockRepairOrderModel.getRepairOrderNumber();
        }

        public final String getPunchDescription(TimecardPunch punch) {
            String teamName;
            Intrinsics.checkNotNullParameter(punch, "punch");
            if (punch.getTimecardPunchType() == PunchType.Break) {
                String allocatedToSettingName = punch.getAllocatedToSettingName();
                return allocatedToSettingName == null ? "Break" : allocatedToSettingName;
            }
            TimecardResponseTeam timecardResponseTeam = (TimecardResponseTeam) CollectionsKt.firstOrNull((List) punch.getTeams());
            if (timecardResponseTeam != null) {
                boolean zContains = StringsKt.contains((CharSequence) timecardResponseTeam.getTeamName(), (CharSequence) "team", true);
                teamName = timecardResponseTeam.getTeamName();
                if (!zContains) {
                    teamName = teamName + " Team";
                }
            } else {
                teamName = null;
            }
            if (punch.getRepairOrders().size() <= 0) {
                if (teamName != null) {
                    return teamName;
                }
                String allocatedToSettingName2 = punch.getAllocatedToSettingName();
                return allocatedToSettingName2 == null ? "Repair" : allocatedToSettingName2;
            }
            if (punch.getRepairOrders().size() != 1) {
                if (teamName == null) {
                    return "Repair Orders";
                }
                return "ROs + " + teamName;
            }
            TimecardResponseRepairOrder timecardResponseRepairOrder = (TimecardResponseRepairOrder) CollectionsKt.first((List) punch.getRepairOrders());
            if (teamName != null) {
                return "RO " + timecardResponseRepairOrder.getRepairOrderNumber() + " + " + teamName;
            }
            return "RO " + timecardResponseRepairOrder.getRepairOrderNumber();
        }
    }
}
