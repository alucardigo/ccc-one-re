package com.cccis.cccone.views.workFile.viewModels;

import com.cccis.framework.core.common.objectmodel.Action;
import com.cccis.framework.ui.R;
import io.ktor.http.LinkHeader;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WorkfileMenuItem.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001b\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0087\b\u0018\u0000 *2\u00020\u0001:\u0001*BM\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0003\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\b\b\u0003\u0010\f\u001a\u00020\u0005\u0012\b\b\u0002\u0010\r\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0007HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\tHÆ\u0003J\t\u0010!\u001a\u00020\u000bHÆ\u0003J\t\u0010\"\u001a\u00020\u0005HÆ\u0003J\t\u0010#\u001a\u00020\u000bHÆ\u0003JQ\u0010$\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0003\u0010\f\u001a\u00020\u00052\b\b\u0002\u0010\r\u001a\u00020\u000bHÆ\u0001J\u0014\u0010%\u001a\u00020\u000b2\b\u0010&\u001a\u0004\u0018\u00010'HÖ\u0083\u0004J\n\u0010(\u001a\u00020\u0005HÖ\u0081\u0004J\n\u0010)\u001a\u00020\u0007HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0006\u001a\u00020\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0016\u0010\b\u001a\u0004\u0018\u00010\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u001a\u0010\n\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u0014\u0010\f\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0013R\u0014\u0010\r\u001a\u00020\u000bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0018¨\u0006+"}, d2 = {"Lcom/cccis/cccone/views/workFile/viewModels/ContactMenuItem;", "Lcom/cccis/cccone/views/workFile/viewModels/IWorkfileMenuItem;", "type", "Lcom/cccis/cccone/views/workFile/viewModels/WorkfileMenuItemType;", "iconDrawableRes", "", LinkHeader.Parameters.Title, "", "action", "Lcom/cccis/framework/core/common/objectmodel/Action;", "isPreferred", "", "dp", "highlight", "<init>", "(Lcom/cccis/cccone/views/workFile/viewModels/WorkfileMenuItemType;ILjava/lang/String;Lcom/cccis/framework/core/common/objectmodel/Action;ZIZ)V", "getType", "()Lcom/cccis/cccone/views/workFile/viewModels/WorkfileMenuItemType;", "getIconDrawableRes", "()I", "getTitle", "()Ljava/lang/String;", "getAction", "()Lcom/cccis/framework/core/common/objectmodel/Action;", "()Z", "setPreferred", "(Z)V", "getDp", "getHighlight", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "", "hashCode", "toString", "Companion", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ContactMenuItem implements IWorkfileMenuItem {
    private final Action action;
    private final int dp;
    private final boolean highlight;
    private final int iconDrawableRes;
    private boolean isPreferred;
    private final String title;
    private final WorkfileMenuItemType type;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    public static /* synthetic */ ContactMenuItem copy$default(ContactMenuItem contactMenuItem, WorkfileMenuItemType workfileMenuItemType, int i, String str, Action action, boolean z, int i2, boolean z2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            workfileMenuItemType = contactMenuItem.type;
        }
        if ((i3 & 2) != 0) {
            i = contactMenuItem.iconDrawableRes;
        }
        if ((i3 & 4) != 0) {
            str = contactMenuItem.title;
        }
        if ((i3 & 8) != 0) {
            action = contactMenuItem.action;
        }
        if ((i3 & 16) != 0) {
            z = contactMenuItem.isPreferred;
        }
        if ((i3 & 32) != 0) {
            i2 = contactMenuItem.dp;
        }
        if ((i3 & 64) != 0) {
            z2 = contactMenuItem.highlight;
        }
        int i4 = i2;
        boolean z3 = z2;
        boolean z4 = z;
        String str2 = str;
        return contactMenuItem.copy(workfileMenuItemType, i, str2, action, z4, i4, z3);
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
    public final boolean getIsPreferred() {
        return this.isPreferred;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getDp() {
        return this.dp;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getHighlight() {
        return this.highlight;
    }

    public final ContactMenuItem copy(WorkfileMenuItemType type, int iconDrawableRes, String title, Action action, boolean isPreferred, int dp, boolean highlight) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(title, "title");
        return new ContactMenuItem(type, iconDrawableRes, title, action, isPreferred, dp, highlight);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ContactMenuItem)) {
            return false;
        }
        ContactMenuItem contactMenuItem = (ContactMenuItem) other;
        return this.type == contactMenuItem.type && this.iconDrawableRes == contactMenuItem.iconDrawableRes && Intrinsics.areEqual(this.title, contactMenuItem.title) && Intrinsics.areEqual(this.action, contactMenuItem.action) && this.isPreferred == contactMenuItem.isPreferred && this.dp == contactMenuItem.dp && this.highlight == contactMenuItem.highlight;
    }

    public int hashCode() {
        int iHashCode = ((((this.type.hashCode() * 31) + Integer.hashCode(this.iconDrawableRes)) * 31) + this.title.hashCode()) * 31;
        Action action = this.action;
        return ((((((iHashCode + (action == null ? 0 : action.hashCode())) * 31) + Boolean.hashCode(this.isPreferred)) * 31) + Integer.hashCode(this.dp)) * 31) + Boolean.hashCode(this.highlight);
    }

    public String toString() {
        return "ContactMenuItem(type=" + this.type + ", iconDrawableRes=" + this.iconDrawableRes + ", title=" + this.title + ", action=" + this.action + ", isPreferred=" + this.isPreferred + ", dp=" + this.dp + ", highlight=" + this.highlight + ")";
    }

    public ContactMenuItem(WorkfileMenuItemType type, int i, String title, Action action, boolean z, int i2, boolean z2) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(title, "title");
        this.type = type;
        this.iconDrawableRes = i;
        this.title = title;
        this.action = action;
        this.isPreferred = z;
        this.dp = i2;
        this.highlight = z2;
    }

    @Override // com.cccis.cccone.views.workFile.viewModels.IWorkfileMenuItem
    public WorkfileMenuItemType getType() {
        return this.type;
    }

    @Override // com.cccis.cccone.views.workFile.viewModels.IWorkfileMenuItem
    public int getIconDrawableRes() {
        return this.iconDrawableRes;
    }

    public /* synthetic */ ContactMenuItem(WorkfileMenuItemType workfileMenuItemType, int i, String str, Action action, boolean z, int i2, boolean z2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(workfileMenuItemType, (i3 & 2) != 0 ? 0 : i, (i3 & 4) != 0 ? "" : str, (i3 & 8) != 0 ? null : action, (i3 & 16) != 0 ? false : z, (i3 & 32) != 0 ? 0 : i2, (i3 & 64) != 0 ? false : z2);
    }

    @Override // com.cccis.cccone.views.workFile.viewModels.IWorkfileMenuItem
    public String getTitle() {
        return this.title;
    }

    @Override // com.cccis.cccone.views.workFile.viewModels.IWorkfileMenuItem
    public Action getAction() {
        return this.action;
    }

    public final boolean isPreferred() {
        return this.isPreferred;
    }

    public final void setPreferred(boolean z) {
        this.isPreferred = z;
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
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u000bJ\u000e\u0010\f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u000e¨\u0006\u000f"}, d2 = {"Lcom/cccis/cccone/views/workFile/viewModels/ContactMenuItem$Companion;", "", "<init>", "()V", "createCallContactModel", "Lcom/cccis/cccone/views/workFile/viewModels/ContactMenuItem;", "action", "Lcom/cccis/framework/core/common/objectmodel/Action;", "createEmailContactModel", "createTitleModel", LinkHeader.Parameters.Title, "", "createSpacerModel", "heightDp", "", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final ContactMenuItem createCallContactModel(Action action) {
            Intrinsics.checkNotNullParameter(action, "action");
            return new ContactMenuItem(WorkfileMenuItemType.CallCustomer, R.drawable.ic_phone_menu, WorkfileMenuItemType.CallCustomer.getTitle(), action, false, 0, false, 112, null);
        }

        public final ContactMenuItem createEmailContactModel(Action action) {
            Intrinsics.checkNotNullParameter(action, "action");
            return new ContactMenuItem(WorkfileMenuItemType.EmailCustomer, R.drawable.ic_email_menu, WorkfileMenuItemType.EmailCustomer.getTitle(), action, false, 0, false, 112, null);
        }

        public final ContactMenuItem createTitleModel(String title) {
            Intrinsics.checkNotNullParameter(title, "title");
            return new ContactMenuItem(WorkfileMenuItemType.Title, 0, title, null, false, 0, false, 120, null);
        }

        public final ContactMenuItem createSpacerModel(int heightDp) {
            return new ContactMenuItem(WorkfileMenuItemType.Spacer, 0, null, null, false, heightDp, false, 94, null);
        }
    }
}
