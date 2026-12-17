package com.cccis.cccone.views.workFile.viewModels;

import com.cccis.cccone.constants.EventNames;
import io.ktor.http.LinkHeader;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: WorkfileMenuItem.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0019\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001b\u0010\u001a\u001a\u00020\u001b8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001c\u0010\u001dj\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019¨\u0006 "}, d2 = {"Lcom/cccis/cccone/views/workFile/viewModels/WorkfileMenuItemType;", "", "<init>", "(Ljava/lang/String;I)V", "AddPhotoFromCamera", "AddPhotoFromLibrary", "AddNote", "AddTask", "AddVin", "RepairMethods", "ContactCustomer", "CallCustomer", "EmailCustomer", "TextCustomer", "Separator", "ChecklistTitle", "ChecklistAddNote", "ChecklistViewHistory", "ChecklistAddPhotoFromCamera", "ChecklistAddPhotoFromLibrary", "ChecklistBoolean", "ChecklistComplexEdit", "PredictTotalLoss", "RequestValuation", "Title", "Spacer", LinkHeader.Parameters.Title, "", "getTitle", "()Ljava/lang/String;", "title$delegate", "Lkotlin/Lazy;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum WorkfileMenuItemType {
    AddPhotoFromCamera,
    AddPhotoFromLibrary,
    AddNote,
    AddTask,
    AddVin,
    RepairMethods,
    ContactCustomer,
    CallCustomer,
    EmailCustomer,
    TextCustomer,
    Separator,
    ChecklistTitle,
    ChecklistAddNote,
    ChecklistViewHistory,
    ChecklistAddPhotoFromCamera,
    ChecklistAddPhotoFromLibrary,
    ChecklistBoolean,
    ChecklistComplexEdit,
    PredictTotalLoss,
    RequestValuation,
    Title,
    Spacer;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: title$delegate, reason: from kotlin metadata */
    private final Lazy title = LazyKt.lazy(new Function0() { // from class: com.cccis.cccone.views.workFile.viewModels.WorkfileMenuItemType$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return WorkfileMenuItemType.title_delegate$lambda$0(this.f$0);
        }
    });

    /* JADX INFO: compiled from: WorkfileMenuItem.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[WorkfileMenuItemType.values().length];
            try {
                iArr[WorkfileMenuItemType.AddPhotoFromCamera.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[WorkfileMenuItemType.AddPhotoFromLibrary.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[WorkfileMenuItemType.AddNote.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[WorkfileMenuItemType.AddTask.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[WorkfileMenuItemType.AddVin.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[WorkfileMenuItemType.RepairMethods.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[WorkfileMenuItemType.ContactCustomer.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[WorkfileMenuItemType.CallCustomer.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[WorkfileMenuItemType.EmailCustomer.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[WorkfileMenuItemType.TextCustomer.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[WorkfileMenuItemType.ChecklistAddPhotoFromCamera.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[WorkfileMenuItemType.ChecklistAddPhotoFromLibrary.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[WorkfileMenuItemType.ChecklistAddNote.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr[WorkfileMenuItemType.ChecklistViewHistory.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr[WorkfileMenuItemType.ChecklistComplexEdit.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr[WorkfileMenuItemType.PredictTotalLoss.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr[WorkfileMenuItemType.RequestValuation.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static EnumEntries<WorkfileMenuItemType> getEntries() {
        return $ENTRIES;
    }

    WorkfileMenuItemType() {
    }

    public final String getTitle() {
        return (String) this.title.getValue();
    }

    static final String title_delegate$lambda$0(WorkfileMenuItemType workfileMenuItemType) {
        switch (WhenMappings.$EnumSwitchMapping$0[workfileMenuItemType.ordinal()]) {
            case 1:
                return "Photo from Camera";
            case 2:
                return "Photo from Library";
            case 3:
                return "Note";
            case 4:
                return EventNames.Categories.EVENT_CATEGORY_NAME_WORKFILE_TASKS;
            case 5:
                return EventNames.Categories.EVENT_CATEGORY_VIN_SCAN;
            case 6:
                return EventNames.Categories.EVENT_CATEGORY_REPAIR_METHODS;
            case 7:
                return "Contact Customer";
            case 8:
                return "Call";
            case 9:
                return "Email";
            case 10:
                return "Text";
            case 11:
                return "Add From Camera";
            case 12:
                return "Add From Library";
            case 13:
                return "Add Note";
            case 14:
                return "View History";
            case 15:
                return "Edit";
            case 16:
                return "Total Loss Prediction";
            case 17:
                return "Valuation Request";
            default:
                return "";
        }
    }
}
