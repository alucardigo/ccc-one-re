package com.cccis.cccone.views.home.home_main.quickNav;

import com.cccis.cccone.app.ui.NavigationTarget;
import com.google.firebase.perf.util.Constants;
import io.ktor.http.LinkHeader;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: QuickNavItemModels.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0017\u0018\u00002\u00020\u0001BI\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0001\u0010\b\u001a\u00020\u0007\u0012\b\b\u0001\u0010\t\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0011\u0010\t\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0014R\u001a\u0010\n\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001a\u0010\f\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\u0017\"\u0004\b\u001a\u0010\u0019¨\u0006\u001b"}, d2 = {"Lcom/cccis/cccone/views/home/home_main/quickNav/QuickNavItemModel;", "", "navigationTarget", "Lcom/cccis/cccone/app/ui/NavigationTarget;", LinkHeader.Parameters.Title, "", "icon", "", "iconColor", "buttonBgColor", Constants.ENABLE_DISABLE, "", "isNew", "<init>", "(Lcom/cccis/cccone/app/ui/NavigationTarget;Ljava/lang/String;IIIZZ)V", "getNavigationTarget", "()Lcom/cccis/cccone/app/ui/NavigationTarget;", "getTitle", "()Ljava/lang/String;", "getIcon", "()I", "getIconColor", "getButtonBgColor", "()Z", "setEnabled", "(Z)V", "setNew", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class QuickNavItemModel {
    public static final int $stable = 8;
    private final int buttonBgColor;
    private final int icon;
    private final int iconColor;
    private boolean isEnabled;
    private boolean isNew;
    private final NavigationTarget navigationTarget;
    private final String title;

    public QuickNavItemModel(NavigationTarget navigationTarget, String title, int i, int i2, int i3, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(navigationTarget, "navigationTarget");
        Intrinsics.checkNotNullParameter(title, "title");
        this.navigationTarget = navigationTarget;
        this.title = title;
        this.icon = i;
        this.iconColor = i2;
        this.buttonBgColor = i3;
        this.isEnabled = z;
        this.isNew = z2;
    }

    public /* synthetic */ QuickNavItemModel(NavigationTarget navigationTarget, String str, int i, int i2, int i3, boolean z, boolean z2, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this(navigationTarget, str, i, i2, i3, (i4 & 32) != 0 ? true : z, (i4 & 64) != 0 ? false : z2);
    }

    public final NavigationTarget getNavigationTarget() {
        return this.navigationTarget;
    }

    public final String getTitle() {
        return this.title;
    }

    public final int getIcon() {
        return this.icon;
    }

    public final int getIconColor() {
        return this.iconColor;
    }

    public final int getButtonBgColor() {
        return this.buttonBgColor;
    }

    /* JADX INFO: renamed from: isEnabled, reason: from getter */
    public final boolean getIsEnabled() {
        return this.isEnabled;
    }

    public final void setEnabled(boolean z) {
        this.isEnabled = z;
    }

    /* JADX INFO: renamed from: isNew, reason: from getter */
    public final boolean getIsNew() {
        return this.isNew;
    }

    public final void setNew(boolean z) {
        this.isNew = z;
    }
}
