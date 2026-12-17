package com.cccis.cccone.rfmobilex.timemanagement.timecards.service.errors;

import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: PunchErrorReason.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0015\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0016\u001a\u00020\u00178F¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015¨\u0006\u001a"}, d2 = {"Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/service/errors/PunchErrorReason;", "", "<init>", "(Ljava/lang/String;I)V", "GenericError", "NoActivePunch", "InvalidPunchStatus", "NoPunchId", "ClockSkew", "OpenPunchFromPreviousDay", "TimecardAlreadyExists", "OverlappingPunch", "OverlappingPunchOtherFacility", "PunchNotOnTimecardDay", "CategoryRequiredForPunchType", "NotesWithoutReason", "AlreadyPunchedOut", "PunchOutBeforePunchIn", "PunchOutTooLate", "OvernightWindowExpired", "OutsideProductionHours", "WorkerOutsideGeofence", "userFacingMessage", "", "getUserFacingMessage", "()Ljava/lang/String;", "timemanagement"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum PunchErrorReason {
    GenericError,
    NoActivePunch,
    InvalidPunchStatus,
    NoPunchId,
    ClockSkew,
    OpenPunchFromPreviousDay,
    TimecardAlreadyExists,
    OverlappingPunch,
    OverlappingPunchOtherFacility,
    PunchNotOnTimecardDay,
    CategoryRequiredForPunchType,
    NotesWithoutReason,
    AlreadyPunchedOut,
    PunchOutBeforePunchIn,
    PunchOutTooLate,
    OvernightWindowExpired,
    OutsideProductionHours,
    WorkerOutsideGeofence;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: compiled from: PunchErrorReason.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[PunchErrorReason.values().length];
            try {
                iArr[PunchErrorReason.GenericError.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PunchErrorReason.NoActivePunch.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[PunchErrorReason.InvalidPunchStatus.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[PunchErrorReason.NoPunchId.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[PunchErrorReason.ClockSkew.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[PunchErrorReason.OpenPunchFromPreviousDay.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[PunchErrorReason.TimecardAlreadyExists.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[PunchErrorReason.OverlappingPunch.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[PunchErrorReason.OverlappingPunchOtherFacility.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[PunchErrorReason.PunchNotOnTimecardDay.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[PunchErrorReason.CategoryRequiredForPunchType.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[PunchErrorReason.NotesWithoutReason.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[PunchErrorReason.AlreadyPunchedOut.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr[PunchErrorReason.PunchOutBeforePunchIn.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr[PunchErrorReason.PunchOutTooLate.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr[PunchErrorReason.OvernightWindowExpired.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr[PunchErrorReason.OutsideProductionHours.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr[PunchErrorReason.WorkerOutsideGeofence.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static EnumEntries<PunchErrorReason> getEntries() {
        return $ENTRIES;
    }

    public final String getUserFacingMessage() {
        switch (WhenMappings.$EnumSwitchMapping$0[ordinal()]) {
            case 1:
                return "We couldn't complete your punch. Please try again.";
            case 2:
                return "There is no active punch to close. Refresh and try again.";
            case 3:
                return "This punch cannot be updated. Refresh and try again.";
            case 4:
                return "This punch is missing its identifier. Refresh and try again.";
            case 5:
                return "Your device clock is inaccurate. Update your device's date and time settings, then try again.";
            case 6:
                return "You have an open punch from a previous day. Refresh and close it before starting a new punch.";
            case 7:
                return "A timecard already exists for this day. Refresh and try again.";
            case 8:
                return "This punch overlaps an existing punch. Refresh and adjust the punch time.";
            case 9:
                return "This punch overlaps work at another facility. Refresh and adjust the punch time.";
            case 10:
                return "This punch is not on the timecard day. Refresh and choose the correct day.";
            case 11:
                return "A category is required for this punch type. Select a category and try again.";
            case 12:
                return "A reason is required when adding notes. Add a reason and try again.";
            case 13:
                return "This punch is already closed. Refresh to see the latest timecard.";
            case 14:
                return "The punch-out time is before the punch-in time. Adjust the time and try again.";
            case 15:
                return "The punch-out time is too late for this timecard. Adjust the time and try again.";
            case 16:
                return "The overnight punch-out window has expired. Refresh and start a new punch.";
            case 17:
                return "Punches are not allowed outside production hours. Try again during your facility's scheduled hours.";
            case 18:
                return "Punching is not allowed outside of the geofence area.";
            default:
                throw new NoWhenBranchMatchedException();
        }
    }
}
