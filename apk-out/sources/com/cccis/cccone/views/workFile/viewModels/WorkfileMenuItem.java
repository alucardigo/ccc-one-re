package com.cccis.cccone.views.workFile.viewModels;

import com.cccis.framework.core.common.objectmodel.Action;
import com.cccis.framework.ui.R;
import io.ktor.http.LinkHeader;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WorkfileMenuItem.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0016\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0087\b\u0018\u0000 &2\u00020\u0001:\u0001&BC\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0003\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\b\u0003\u0010\n\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0007HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\tHÆ\u0003J\t\u0010\u001e\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001f\u001a\u00020\fHÆ\u0003JG\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\b\b\u0003\u0010\n\u001a\u00020\u00052\b\b\u0002\u0010\u000b\u001a\u00020\fHÆ\u0001J\u0014\u0010!\u001a\u00020\f2\b\u0010\"\u001a\u0004\u0018\u00010#HÖ\u0083\u0004J\n\u0010$\u001a\u00020\u0005HÖ\u0081\u0004J\n\u0010%\u001a\u00020\u0007HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0006\u001a\u00020\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0016\u0010\b\u001a\u0004\u0018\u00010\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0014\u0010\n\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0012R\u0014\u0010\u000b\u001a\u00020\fX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019¨\u0006'"}, d2 = {"Lcom/cccis/cccone/views/workFile/viewModels/WorkfileMenuItem;", "Lcom/cccis/cccone/views/workFile/viewModels/IWorkfileMenuItem;", "type", "Lcom/cccis/cccone/views/workFile/viewModels/WorkfileMenuItemType;", "iconDrawableRes", "", LinkHeader.Parameters.Title, "", "action", "Lcom/cccis/framework/core/common/objectmodel/Action;", "dp", "highlight", "", "<init>", "(Lcom/cccis/cccone/views/workFile/viewModels/WorkfileMenuItemType;ILjava/lang/String;Lcom/cccis/framework/core/common/objectmodel/Action;IZ)V", "getType", "()Lcom/cccis/cccone/views/workFile/viewModels/WorkfileMenuItemType;", "getIconDrawableRes", "()I", "getTitle", "()Ljava/lang/String;", "getAction", "()Lcom/cccis/framework/core/common/objectmodel/Action;", "getDp", "getHighlight", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "", "hashCode", "toString", "Companion", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class WorkfileMenuItem implements IWorkfileMenuItem {
    private final Action action;
    private final int dp;
    private final boolean highlight;
    private final int iconDrawableRes;
    private final String title;
    private final WorkfileMenuItemType type;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    public static /* synthetic */ WorkfileMenuItem copy$default(WorkfileMenuItem workfileMenuItem, WorkfileMenuItemType workfileMenuItemType, int i, String str, Action action, int i2, boolean z, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            workfileMenuItemType = workfileMenuItem.type;
        }
        if ((i3 & 2) != 0) {
            i = workfileMenuItem.iconDrawableRes;
        }
        if ((i3 & 4) != 0) {
            str = workfileMenuItem.title;
        }
        if ((i3 & 8) != 0) {
            action = workfileMenuItem.action;
        }
        if ((i3 & 16) != 0) {
            i2 = workfileMenuItem.dp;
        }
        if ((i3 & 32) != 0) {
            z = workfileMenuItem.highlight;
        }
        int i4 = i2;
        boolean z2 = z;
        return workfileMenuItem.copy(workfileMenuItemType, i, str, action, i4, z2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final WorkfileMenuItemType getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getIconDrawableRes() {
        return this.iconDrawableRes;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Action getAction() {
        return this.action;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getDp() {
        return this.dp;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getHighlight() {
        return this.highlight;
    }

    public final WorkfileMenuItem copy(WorkfileMenuItemType type, int iconDrawableRes, String title, Action action, int dp, boolean highlight) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(title, "title");
        return new WorkfileMenuItem(type, iconDrawableRes, title, action, dp, highlight);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WorkfileMenuItem)) {
            return false;
        }
        WorkfileMenuItem workfileMenuItem = (WorkfileMenuItem) other;
        return this.type == workfileMenuItem.type && this.iconDrawableRes == workfileMenuItem.iconDrawableRes && Intrinsics.areEqual(this.title, workfileMenuItem.title) && Intrinsics.areEqual(this.action, workfileMenuItem.action) && this.dp == workfileMenuItem.dp && this.highlight == workfileMenuItem.highlight;
    }

    public int hashCode() {
        int iHashCode = ((((this.type.hashCode() * 31) + Integer.hashCode(this.iconDrawableRes)) * 31) + this.title.hashCode()) * 31;
        Action action = this.action;
        return ((((iHashCode + (action == null ? 0 : action.hashCode())) * 31) + Integer.hashCode(this.dp)) * 31) + Boolean.hashCode(this.highlight);
    }

    public String toString() {
        return "WorkfileMenuItem(type=" + this.type + ", iconDrawableRes=" + this.iconDrawableRes + ", title=" + this.title + ", action=" + this.action + ", dp=" + this.dp + ", highlight=" + this.highlight + ")";
    }

    public WorkfileMenuItem(WorkfileMenuItemType type, int i, String title, Action action, int i2, boolean z) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(title, "title");
        this.type = type;
        this.iconDrawableRes = i;
        this.title = title;
        this.action = action;
        this.dp = i2;
        this.highlight = z;
    }

    @Override // com.cccis.cccone.views.workFile.viewModels.IWorkfileMenuItem
    public WorkfileMenuItemType getType() {
        return this.type;
    }

    @Override // com.cccis.cccone.views.workFile.viewModels.IWorkfileMenuItem
    public int getIconDrawableRes() {
        return this.iconDrawableRes;
    }

    public /* synthetic */ WorkfileMenuItem(WorkfileMenuItemType workfileMenuItemType, int i, String str, Action action, int i2, boolean z, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(workfileMenuItemType, (i3 & 2) != 0 ? 0 : i, (i3 & 4) != 0 ? "" : str, (i3 & 8) != 0 ? null : action, (i3 & 16) != 0 ? 0 : i2, (i3 & 32) != 0 ? false : z);
    }

    @Override // com.cccis.cccone.views.workFile.viewModels.IWorkfileMenuItem
    public String getTitle() {
        return this.title;
    }

    @Override // com.cccis.cccone.views.workFile.viewModels.IWorkfileMenuItem
    public Action getAction() {
        return this.action;
    }

    @Override // com.cccis.cccone.views.workFile.viewModels.IWorkfileMenuItem
    public int getDp() {
        return this.dp;
    }

    @Override // com.cccis.cccone.views.workFile.viewModels.IWorkfileMenuItem
    public boolean getHighlight() {
        return this.highlight;
    }

    /* JADX INFO: compiled from: WorkfileMenuItem.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005J\u000e\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\bJ\u000e\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u000bJ\u000e\u0010\f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u000eJ\u000e\u0010\u000f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u000eJ\u000e\u0010\u0010\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u000eJ\u000e\u0010\u0011\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u000eJ\u000e\u0010\u0012\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u000eJ\u000e\u0010\u0013\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u000eJ\u000e\u0010\u0014\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u000eJ\u000e\u0010\u0015\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u000eJ\u000e\u0010\u0016\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u000e¨\u0006\u0017"}, d2 = {"Lcom/cccis/cccone/views/workFile/viewModels/WorkfileMenuItem$Companion;", "", "<init>", "()V", "createSeparatorModel", "Lcom/cccis/cccone/views/workFile/viewModels/WorkfileMenuItem;", "createTitleModel", LinkHeader.Parameters.Title, "", "createSpacerModel", "heightDp", "", "createAddPhotoFromCameraModel", "action", "Lcom/cccis/framework/core/common/objectmodel/Action;", "createAddPhotoFromLibraryModel", "createAddNoteModel", "createAddTaskModel", "createAddVinModel", "createAddRepairMethodsModel", "createContactCustomerModel", "predictTotalLossMenuItem", "requestValuationMenuItem", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final WorkfileMenuItem createSeparatorModel() {
            return new WorkfileMenuItem(WorkfileMenuItemType.Separator, 0, null, null, 0, false, 62, null);
        }

        public final WorkfileMenuItem createTitleModel(String title) {
            Intrinsics.checkNotNullParameter(title, "title");
            return new WorkfileMenuItem(WorkfileMenuItemType.Title, 0, title, null, 0, false, 58, null);
        }

        public final WorkfileMenuItem createSpacerModel(int heightDp) {
            return new WorkfileMenuItem(WorkfileMenuItemType.Spacer, 0, null, null, heightDp, false, 46, null);
        }

        public final WorkfileMenuItem createAddPhotoFromCameraModel(Action action) {
            Intrinsics.checkNotNullParameter(action, "action");
            return new WorkfileMenuItem(WorkfileMenuItemType.AddPhotoFromCamera, R.drawable.ic_camera_menu, WorkfileMenuItemType.AddPhotoFromCamera.getTitle(), action, 0, false, 48, null);
        }

        public final WorkfileMenuItem createAddPhotoFromLibraryModel(Action action) {
            Intrinsics.checkNotNullParameter(action, "action");
            return new WorkfileMenuItem(WorkfileMenuItemType.AddPhotoFromLibrary, R.drawable.ic_photo_library, WorkfileMenuItemType.AddPhotoFromLibrary.getTitle(), action, 0, false, 48, null);
        }

        public final WorkfileMenuItem createAddNoteModel(Action action) {
            Intrinsics.checkNotNullParameter(action, "action");
            return new WorkfileMenuItem(WorkfileMenuItemType.AddNote, R.drawable.ic_note_menu, WorkfileMenuItemType.AddNote.getTitle(), action, 0, false, 48, null);
        }

        public final WorkfileMenuItem createAddTaskModel(Action action) {
            Intrinsics.checkNotNullParameter(action, "action");
            return new WorkfileMenuItem(WorkfileMenuItemType.AddTask, R.drawable.ic_task_menu, WorkfileMenuItemType.AddTask.getTitle(), action, 0, false, 48, null);
        }

        public final WorkfileMenuItem createAddVinModel(Action action) {
            Intrinsics.checkNotNullParameter(action, "action");
            return new WorkfileMenuItem(WorkfileMenuItemType.AddVin, com.cccis.cccone.R.drawable.ic_vin_icon, WorkfileMenuItemType.AddVin.getTitle(), action, 0, false, 48, null);
        }

        public final WorkfileMenuItem createAddRepairMethodsModel(Action action) {
            Intrinsics.checkNotNullParameter(action, "action");
            return new WorkfileMenuItem(WorkfileMenuItemType.RepairMethods, com.cccis.cccone.R.drawable.ic_repair_methods, WorkfileMenuItemType.RepairMethods.getTitle(), action, 0, false, 48, null);
        }

        public final WorkfileMenuItem createContactCustomerModel(Action action) {
            Intrinsics.checkNotNullParameter(action, "action");
            return new WorkfileMenuItem(WorkfileMenuItemType.ContactCustomer, R.drawable.ic_contacts_menu, WorkfileMenuItemType.ContactCustomer.getTitle(), action, 0, false, 48, null);
        }

        public final WorkfileMenuItem predictTotalLossMenuItem(Action action) {
            Intrinsics.checkNotNullParameter(action, "action");
            return new WorkfileMenuItem(WorkfileMenuItemType.PredictTotalLoss, com.cccis.cccone.R.drawable.ic_total_loss_menu_highlighted, WorkfileMenuItemType.PredictTotalLoss.getTitle(), action, 0, false, 48, null);
        }

        public final WorkfileMenuItem requestValuationMenuItem(Action action) {
            Intrinsics.checkNotNullParameter(action, "action");
            return new WorkfileMenuItem(WorkfileMenuItemType.RequestValuation, com.cccis.cccone.R.drawable.ic_valuation_request, WorkfileMenuItemType.RequestValuation.getTitle(), action, 0, false, 48, null);
        }
    }
}
