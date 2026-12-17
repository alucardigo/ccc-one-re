package com.cccis.cccone.views.workFile;

import com.cccis.cccone.constants.EventNames;
import com.google.firebase.perf.FirebasePerformance;
import io.ktor.http.LinkHeader;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: WorkfileTabItemIdentifier.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u000f\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0010\u001a\u00020\u0011J\u0006\u0010\u0012\u001a\u00020\u0011j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0013"}, d2 = {"Lcom/cccis/cccone/views/workFile/WorkfileTabItemIdentifier;", "", "<init>", "(Ljava/lang/String;I)V", EventNames.Categories.EVENT_CATEGORY_NAME_VEHICLE, "TechVehicle", EventNames.Categories.EVENT_CATEGORY_NAME_OVERVIEW, EventNames.Categories.EVENT_CATEGORY_NAME_PHOTOS, EventNames.Categories.EVENT_CATEGORY_ESTIMATE, EventNames.Categories.EVENT_CATEGORY_NAME_WORKFILE_PARTS, "WorkOrders", EventNames.Categories.EVENT_CATEGORY_NAME_WORKFILE_CHECKLIST, "RepairPlan", EventNames.Categories.EVENT_CATEGORY_NAME_NOTES, "Tasks", EventNames.Categories.EVENT_CATEGORY_VEHICLE_OPTIONS, "analyticsLabel", "", LinkHeader.Parameters.Title, "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum WorkfileTabItemIdentifier {
    Vehicle,
    TechVehicle,
    Overview,
    Photos,
    Estimate,
    Parts,
    WorkOrders,
    Checklist,
    RepairPlan,
    Notes,
    Tasks,
    Options;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: compiled from: WorkfileTabItemIdentifier.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[WorkfileTabItemIdentifier.values().length];
            try {
                iArr[WorkfileTabItemIdentifier.Vehicle.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[WorkfileTabItemIdentifier.TechVehicle.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[WorkfileTabItemIdentifier.Overview.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[WorkfileTabItemIdentifier.Photos.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[WorkfileTabItemIdentifier.Estimate.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[WorkfileTabItemIdentifier.Parts.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[WorkfileTabItemIdentifier.WorkOrders.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[WorkfileTabItemIdentifier.Checklist.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[WorkfileTabItemIdentifier.RepairPlan.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[WorkfileTabItemIdentifier.Notes.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[WorkfileTabItemIdentifier.Tasks.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[WorkfileTabItemIdentifier.Options.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static EnumEntries<WorkfileTabItemIdentifier> getEntries() {
        return $ENTRIES;
    }

    public final String analyticsLabel() {
        switch (WhenMappings.$EnumSwitchMapping$0[ordinal()]) {
            case 1:
            case 2:
                return EventNames.Categories.EVENT_CATEGORY_NAME_VEHICLE;
            case 3:
                return EventNames.Categories.EVENT_CATEGORY_NAME_OVERVIEW;
            case 4:
                return EventNames.Categories.EVENT_CATEGORY_NAME_PHOTOS;
            case 5:
                return EventNames.Categories.EVENT_CATEGORY_ESTIMATE;
            case 6:
                return EventNames.Categories.EVENT_CATEGORY_NAME_WORKFILE_PARTS;
            case 7:
                return EventNames.Categories.EVENT_CATEGORY_NAME_WORKFILE_WORK_ORDERS;
            case 8:
                return EventNames.Categories.EVENT_CATEGORY_NAME_WORKFILE_CHECKLIST;
            case 9:
                return "Phases";
            case 10:
                return EventNames.Categories.EVENT_CATEGORY_NAME_NOTES;
            case 11:
                return "Tasks";
            case 12:
                return EventNames.Categories.EVENT_CATEGORY_VEHICLE_OPTIONS;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public final String title() {
        switch (WhenMappings.$EnumSwitchMapping$0[ordinal()]) {
            case 1:
            case 2:
                return "VEHICLE";
            case 3:
                return "OVERVIEW";
            case 4:
                return "PHOTOS";
            case 5:
                return "ESTIMATE";
            case 6:
                return "PARTS";
            case 7:
                return "WORK";
            case 8:
                return "CHECKLIST";
            case 9:
                return "PHASES";
            case 10:
                return "NOTES";
            case 11:
                return "TASKS";
            case 12:
                return FirebasePerformance.HttpMethod.OPTIONS;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }
}
