package com.cccis.cccone.views.navigationHub.navigation_items;

import com.cccis.cccone.app.ui.NavigationTarget;
import com.google.firebase.perf.util.Constants;
import io.ktor.http.LinkHeader;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NavigationItemModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0016\b\u0087\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u0007¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0018\u001a\u00020\tHÆ\u0003J\t\u0010\u0019\u001a\u00020\u0007HÆ\u0003J;\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u0007HÆ\u0001J\u0014\u0010\u001b\u001a\u00020\u00072\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001d\u001a\u00020\u0005HÖ\u0081\u0004J\n\u0010\u001e\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\n\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u0012¨\u0006\u001f"}, d2 = {"Lcom/cccis/cccone/views/navigationHub/navigation_items/NavigationItemModel;", "", LinkHeader.Parameters.Title, "", "iconResourceId", "", "hasArrow", "", "navigationTarget", "Lcom/cccis/cccone/app/ui/NavigationTarget;", Constants.ENABLE_DISABLE, "<init>", "(Ljava/lang/String;IZLcom/cccis/cccone/app/ui/NavigationTarget;Z)V", "getTitle", "()Ljava/lang/String;", "getIconResourceId", "()I", "getHasArrow", "()Z", "getNavigationTarget", "()Lcom/cccis/cccone/app/ui/NavigationTarget;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "toString", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class NavigationItemModel {
    public static final int $stable = 0;
    private final boolean hasArrow;
    private final int iconResourceId;
    private final boolean isEnabled;
    private final NavigationTarget navigationTarget;
    private final String title;

    public static /* synthetic */ NavigationItemModel copy$default(NavigationItemModel navigationItemModel, String str, int i, boolean z, NavigationTarget navigationTarget, boolean z2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = navigationItemModel.title;
        }
        if ((i2 & 2) != 0) {
            i = navigationItemModel.iconResourceId;
        }
        if ((i2 & 4) != 0) {
            z = navigationItemModel.hasArrow;
        }
        if ((i2 & 8) != 0) {
            navigationTarget = navigationItemModel.navigationTarget;
        }
        if ((i2 & 16) != 0) {
            z2 = navigationItemModel.isEnabled;
        }
        boolean z3 = z2;
        boolean z4 = z;
        return navigationItemModel.copy(str, i, z4, navigationTarget, z3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getIconResourceId() {
        return this.iconResourceId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getHasArrow() {
        return this.hasArrow;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final NavigationTarget getNavigationTarget() {
        return this.navigationTarget;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getIsEnabled() {
        return this.isEnabled;
    }

    public final NavigationItemModel copy(String title, int iconResourceId, boolean hasArrow, NavigationTarget navigationTarget, boolean isEnabled) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(navigationTarget, "navigationTarget");
        return new NavigationItemModel(title, iconResourceId, hasArrow, navigationTarget, isEnabled);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NavigationItemModel)) {
            return false;
        }
        NavigationItemModel navigationItemModel = (NavigationItemModel) other;
        return Intrinsics.areEqual(this.title, navigationItemModel.title) && this.iconResourceId == navigationItemModel.iconResourceId && this.hasArrow == navigationItemModel.hasArrow && this.navigationTarget == navigationItemModel.navigationTarget && this.isEnabled == navigationItemModel.isEnabled;
    }

    public int hashCode() {
        return (((((((this.title.hashCode() * 31) + Integer.hashCode(this.iconResourceId)) * 31) + Boolean.hashCode(this.hasArrow)) * 31) + this.navigationTarget.hashCode()) * 31) + Boolean.hashCode(this.isEnabled);
    }

    public String toString() {
        return "NavigationItemModel(title=" + this.title + ", iconResourceId=" + this.iconResourceId + ", hasArrow=" + this.hasArrow + ", navigationTarget=" + this.navigationTarget + ", isEnabled=" + this.isEnabled + ")";
    }

    public NavigationItemModel(String title, int i, boolean z, NavigationTarget navigationTarget, boolean z2) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(navigationTarget, "navigationTarget");
        this.title = title;
        this.iconResourceId = i;
        this.hasArrow = z;
        this.navigationTarget = navigationTarget;
        this.isEnabled = z2;
    }

    public /* synthetic */ NavigationItemModel(String str, int i, boolean z, NavigationTarget navigationTarget, boolean z2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, i, z, navigationTarget, (i2 & 16) != 0 ? true : z2);
    }

    public final String getTitle() {
        return this.title;
    }

    public final int getIconResourceId() {
        return this.iconResourceId;
    }

    public final boolean getHasArrow() {
        return this.hasArrow;
    }

    public final NavigationTarget getNavigationTarget() {
        return this.navigationTarget;
    }

    public final boolean isEnabled() {
        return this.isEnabled;
    }
}
