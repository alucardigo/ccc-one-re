package com.cccis.cccone.views.workFile.viewModels;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.cccis.framework.core.common.objectmodel.Action;
import com.cccis.framework.ui.R;
import io.ktor.http.LinkHeader;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WorkfileMenuItem.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0018\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0087\b\u0018\u0000 )2\u00020\u0001:\u0001)BM\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0003\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\b\u0003\u0010\n\u001a\u00020\u0005\u0012\b\b\u0003\u0010\u000b\u001a\u00020\u0005\u0012\b\b\u0002\u0010\f\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0007HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\tHÆ\u0003J\t\u0010 \u001a\u00020\u0005HÆ\u0003J\t\u0010!\u001a\u00020\u0005HÆ\u0003J\t\u0010\"\u001a\u00020\rHÆ\u0003JQ\u0010#\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\b\b\u0003\u0010\n\u001a\u00020\u00052\b\b\u0003\u0010\u000b\u001a\u00020\u00052\b\b\u0002\u0010\f\u001a\u00020\rHÆ\u0001J\u0014\u0010$\u001a\u00020\r2\b\u0010%\u001a\u0004\u0018\u00010&HÖ\u0083\u0004J\n\u0010'\u001a\u00020\u0005HÖ\u0081\u0004J\n\u0010(\u001a\u00020\u0007HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0006\u001a\u00020\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0016\u0010\b\u001a\u0004\u0018\u00010\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\n\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0013R\u0014\u0010\u000b\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0013R\u0014\u0010\f\u001a\u00020\rX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001b¨\u0006*"}, d2 = {"Lcom/cccis/cccone/views/workFile/viewModels/ChecklistSopMenuItem;", "Lcom/cccis/cccone/views/workFile/viewModels/IWorkfileMenuItem;", "type", "Lcom/cccis/cccone/views/workFile/viewModels/WorkfileMenuItemType;", "iconDrawableRes", "", LinkHeader.Parameters.Title, "", "action", "Lcom/cccis/framework/core/common/objectmodel/Action;", TypedValues.Custom.S_COLOR, "dp", "highlight", "", "<init>", "(Lcom/cccis/cccone/views/workFile/viewModels/WorkfileMenuItemType;ILjava/lang/String;Lcom/cccis/framework/core/common/objectmodel/Action;IIZ)V", "getType", "()Lcom/cccis/cccone/views/workFile/viewModels/WorkfileMenuItemType;", "getIconDrawableRes", "()I", "getTitle", "()Ljava/lang/String;", "getAction", "()Lcom/cccis/framework/core/common/objectmodel/Action;", "getColor", "getDp", "getHighlight", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "", "hashCode", "toString", "Companion", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ChecklistSopMenuItem implements IWorkfileMenuItem {
    private final Action action;
    private final int color;
    private final int dp;
    private final boolean highlight;
    private final int iconDrawableRes;
    private final String title;
    private final WorkfileMenuItemType type;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    public static /* synthetic */ ChecklistSopMenuItem copy$default(ChecklistSopMenuItem checklistSopMenuItem, WorkfileMenuItemType workfileMenuItemType, int i, String str, Action action, int i2, int i3, boolean z, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            workfileMenuItemType = checklistSopMenuItem.type;
        }
        if ((i4 & 2) != 0) {
            i = checklistSopMenuItem.iconDrawableRes;
        }
        if ((i4 & 4) != 0) {
            str = checklistSopMenuItem.title;
        }
        if ((i4 & 8) != 0) {
            action = checklistSopMenuItem.action;
        }
        if ((i4 & 16) != 0) {
            i2 = checklistSopMenuItem.color;
        }
        if ((i4 & 32) != 0) {
            i3 = checklistSopMenuItem.dp;
        }
        if ((i4 & 64) != 0) {
            z = checklistSopMenuItem.highlight;
        }
        int i5 = i3;
        boolean z2 = z;
        int i6 = i2;
        String str2 = str;
        return checklistSopMenuItem.copy(workfileMenuItemType, i, str2, action, i6, i5, z2);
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
    public final int getColor() {
        return this.color;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getDp() {
        return this.dp;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getHighlight() {
        return this.highlight;
    }

    public final ChecklistSopMenuItem copy(WorkfileMenuItemType type, int iconDrawableRes, String title, Action action, int color, int dp, boolean highlight) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(title, "title");
        return new ChecklistSopMenuItem(type, iconDrawableRes, title, action, color, dp, highlight);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ChecklistSopMenuItem)) {
            return false;
        }
        ChecklistSopMenuItem checklistSopMenuItem = (ChecklistSopMenuItem) other;
        return this.type == checklistSopMenuItem.type && this.iconDrawableRes == checklistSopMenuItem.iconDrawableRes && Intrinsics.areEqual(this.title, checklistSopMenuItem.title) && Intrinsics.areEqual(this.action, checklistSopMenuItem.action) && this.color == checklistSopMenuItem.color && this.dp == checklistSopMenuItem.dp && this.highlight == checklistSopMenuItem.highlight;
    }

    public int hashCode() {
        int iHashCode = ((((this.type.hashCode() * 31) + Integer.hashCode(this.iconDrawableRes)) * 31) + this.title.hashCode()) * 31;
        Action action = this.action;
        return ((((((iHashCode + (action == null ? 0 : action.hashCode())) * 31) + Integer.hashCode(this.color)) * 31) + Integer.hashCode(this.dp)) * 31) + Boolean.hashCode(this.highlight);
    }

    public String toString() {
        return "ChecklistSopMenuItem(type=" + this.type + ", iconDrawableRes=" + this.iconDrawableRes + ", title=" + this.title + ", action=" + this.action + ", color=" + this.color + ", dp=" + this.dp + ", highlight=" + this.highlight + ")";
    }

    public ChecklistSopMenuItem(WorkfileMenuItemType type, int i, String title, Action action, int i2, int i3, boolean z) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(title, "title");
        this.type = type;
        this.iconDrawableRes = i;
        this.title = title;
        this.action = action;
        this.color = i2;
        this.dp = i3;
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

    public /* synthetic */ ChecklistSopMenuItem(WorkfileMenuItemType workfileMenuItemType, int i, String str, Action action, int i2, int i3, boolean z, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this(workfileMenuItemType, (i4 & 2) != 0 ? 0 : i, (i4 & 4) != 0 ? "" : str, (i4 & 8) != 0 ? null : action, (i4 & 16) != 0 ? 0 : i2, (i4 & 32) != 0 ? 0 : i3, (i4 & 64) != 0 ? false : z);
    }

    @Override // com.cccis.cccone.views.workFile.viewModels.IWorkfileMenuItem
    public String getTitle() {
        return this.title;
    }

    @Override // com.cccis.cccone.views.workFile.viewModels.IWorkfileMenuItem
    public Action getAction() {
        return this.action;
    }

    public final int getColor() {
        return this.color;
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
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\nJ\u000e\u0010\u000b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\nJ\u000e\u0010\f\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\nJ\u000e\u0010\r\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\nJ \u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u00072\b\b\u0001\u0010\u0010\u001a\u00020\u00112\u0006\u0010\t\u001a\u00020\nJ\u000e\u0010\u0012\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\nJ\u000e\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u0011¨\u0006\u0015"}, d2 = {"Lcom/cccis/cccone/views/workFile/viewModels/ChecklistSopMenuItem$Companion;", "", "<init>", "()V", "createChecklistTitleModel", "Lcom/cccis/cccone/views/workFile/viewModels/ChecklistSopMenuItem;", LinkHeader.Parameters.Title, "", "createAddPhotoFromCameraModel", "action", "Lcom/cccis/framework/core/common/objectmodel/Action;", "createAddPhotoFromLibraryModel", "createAddNoteModel", "createViewHistoryModel", "createButtonModel", "buttonText", TypedValues.Custom.S_COLOR, "", "createComplexEditModel", "createSpacerModel", "heightDp", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final ChecklistSopMenuItem createChecklistTitleModel(String title) {
            Intrinsics.checkNotNullParameter(title, "title");
            return new ChecklistSopMenuItem(WorkfileMenuItemType.ChecklistTitle, 0, title, null, 0, 0, false, 122, null);
        }

        public final ChecklistSopMenuItem createAddPhotoFromCameraModel(Action action) {
            Intrinsics.checkNotNullParameter(action, "action");
            return new ChecklistSopMenuItem(WorkfileMenuItemType.ChecklistAddPhotoFromCamera, R.drawable.ic_camera_menu, WorkfileMenuItemType.ChecklistAddPhotoFromCamera.getTitle(), action, 0, 0, false, 112, null);
        }

        public final ChecklistSopMenuItem createAddPhotoFromLibraryModel(Action action) {
            Intrinsics.checkNotNullParameter(action, "action");
            return new ChecklistSopMenuItem(WorkfileMenuItemType.ChecklistAddPhotoFromLibrary, R.drawable.ic_photo_library, WorkfileMenuItemType.ChecklistAddPhotoFromLibrary.getTitle(), action, 0, 0, false, 112, null);
        }

        public final ChecklistSopMenuItem createAddNoteModel(Action action) {
            Intrinsics.checkNotNullParameter(action, "action");
            return new ChecklistSopMenuItem(WorkfileMenuItemType.ChecklistAddNote, R.drawable.ic_note_menu, WorkfileMenuItemType.ChecklistAddNote.getTitle(), action, 0, 0, false, 112, null);
        }

        public final ChecklistSopMenuItem createViewHistoryModel(Action action) {
            Intrinsics.checkNotNullParameter(action, "action");
            return new ChecklistSopMenuItem(WorkfileMenuItemType.ChecklistViewHistory, R.drawable.ic_history, WorkfileMenuItemType.ChecklistViewHistory.getTitle(), action, 0, 0, false, 112, null);
        }

        public final ChecklistSopMenuItem createButtonModel(String buttonText, int color, Action action) {
            Intrinsics.checkNotNullParameter(buttonText, "buttonText");
            Intrinsics.checkNotNullParameter(action, "action");
            return new ChecklistSopMenuItem(WorkfileMenuItemType.ChecklistBoolean, 0, buttonText, action, color, 0, false, 98, null);
        }

        public final ChecklistSopMenuItem createComplexEditModel(Action action) {
            Intrinsics.checkNotNullParameter(action, "action");
            return new ChecklistSopMenuItem(WorkfileMenuItemType.ChecklistComplexEdit, R.drawable.ic_edit, WorkfileMenuItemType.ChecklistComplexEdit.getTitle(), action, 0, 0, false, 112, null);
        }

        public final ChecklistSopMenuItem createSpacerModel(int heightDp) {
            return new ChecklistSopMenuItem(WorkfileMenuItemType.Spacer, 0, null, null, 0, heightDp, false, 94, null);
        }
    }
}
