package com.cccis.cccone.views.workFile.areas.repairPlan;

import com.cccis.cccone.constants.Strings;
import com.cccis.cccone.p002domainobjects.RepairPhase;
import com.cccis.framework.core.android.objectModel.BaseModel;
import com.cccis.framework.core.common.tools.DateTimeUtil;
import java.util.Date;

/* JADX INFO: loaded from: classes7.dex */
public class RepairPhaseViewModel extends BaseModel {
    static final String FORMAT_STRING = "E, MMM dd";
    long id;
    boolean isCompleted;
    boolean isMilestone;
    Date minimumScheduledCompleteDateTime;
    String name;
    Date originalStartDateTime;
    Date scheduledCompleteDateTime;

    public RepairPhaseViewModel(RepairPhase repairPhase) {
        this.id = repairPhase.id;
        this.name = repairPhase.name;
        this.originalStartDateTime = repairPhase.originalStartDateTime;
        this.scheduledCompleteDateTime = repairPhase.scheduledCompleteDateTime;
        this.isCompleted = repairPhase.isComplete;
        this.isMilestone = repairPhase.isMilestone;
    }

    public boolean isCompleteAllowed() {
        Date date;
        Date date2 = new Date();
        return !this.name.equalsIgnoreCase(RepairPhase.DeliveredPhaseName) || (date = this.minimumScheduledCompleteDateTime) == null || date2.after(date) || date2.getTime() == this.minimumScheduledCompleteDateTime.getTime();
    }

    public boolean isCompleteAsScheduledAllowed() {
        Date date;
        if (this.scheduledCompleteDateTime != null) {
            return !this.name.equalsIgnoreCase(RepairPhase.DeliveredPhaseName) || (date = this.minimumScheduledCompleteDateTime) == null || this.scheduledCompleteDateTime.after(date) || this.scheduledCompleteDateTime.getTime() == this.minimumScheduledCompleteDateTime.getTime();
        }
        return false;
    }

    public boolean isOverdue() {
        return (this.isCompleted || this.scheduledCompleteDateTime == null || !new Date().after(this.scheduledCompleteDateTime)) ? false : true;
    }

    public String getFriendlyScheduledCompleteDateTime() {
        Date date = this.scheduledCompleteDateTime;
        if (date == null) {
            return Strings.UNKNOWN_STRING;
        }
        return DateTimeUtil.convertToFriendlyDateTimeString(date, FORMAT_STRING);
    }

    public String getFriendlyOriginalStartDateTime() {
        Date date = this.originalStartDateTime;
        if (date == null) {
            return Strings.UNKNOWN_STRING;
        }
        return DateTimeUtil.convertToFriendlyDateTimeString(date, FORMAT_STRING);
    }
}
