package com.cccis.cccone.app.ui.viewControllers;

import com.cccis.cccone.app.ui.AdjustableTabLayoutContainer;
import com.cccis.cccone.app.ui.TabLayoutContainer;
import com.cccis.framework.ui.android.BaseActivity;
import com.cccis.framework.ui.android.INavigationController;
import com.google.android.gms.analytics.ecommerce.Promotion;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AdjustableTabViewController.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\b'\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u0002*\b\b\u0001\u0010\u0003*\u00020\u00042\u000e\u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u0002H\u00030\u0005B5\u0012\u0006\u0010\u0006\u001a\u00028\u0000\u0012\u0006\u0010\u0007\u001a\u00028\u0001\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\u0012\b\u0002\u0010\n\u001a\f\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u00010\u000b¢\u0006\u0004\b\f\u0010\rJ\b\u0010\u0012\u001a\u00020\u0013H\u0015R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/cccis/cccone/app/ui/viewControllers/AdjustableTabViewController;", "TActivity", "Lcom/cccis/framework/ui/android/BaseActivity;", "TView", "Lcom/cccis/cccone/app/ui/AdjustableTabLayoutContainer;", "Lcom/cccis/cccone/app/ui/viewControllers/TabViewController;", "act", Promotion.ACTION_VIEW, "navigator", "Lcom/cccis/framework/ui/android/INavigationController;", "parent", "Lcom/cccis/cccone/app/ui/viewControllers/ActivityViewController;", "<init>", "(Lcom/cccis/framework/ui/android/BaseActivity;Lcom/cccis/cccone/app/ui/AdjustableTabLayoutContainer;Lcom/cccis/framework/ui/android/INavigationController;Lcom/cccis/cccone/app/ui/viewControllers/ActivityViewController;)V", "initialTabReconfigureCheck", "", "tabsConfiguredToFixed", "tabsReconfiguredAfterEllipsized", "onViewFinishedLayout", "", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class AdjustableTabViewController<TActivity extends BaseActivity, TView extends AdjustableTabLayoutContainer> extends TabViewController<TActivity, TView> {
    public static final int $stable = 8;
    private boolean initialTabReconfigureCheck;
    private boolean tabsConfiguredToFixed;
    private boolean tabsReconfiguredAfterEllipsized;

    public /* synthetic */ AdjustableTabViewController(BaseActivity baseActivity, AdjustableTabLayoutContainer adjustableTabLayoutContainer, INavigationController iNavigationController, ActivityViewController activityViewController, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(baseActivity, adjustableTabLayoutContainer, iNavigationController, (i & 8) != 0 ? null : activityViewController);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdjustableTabViewController(TActivity act, TView view, INavigationController iNavigationController, ActivityViewController<?, ?> activityViewController) {
        super(act, view, iNavigationController, activityViewController);
        Intrinsics.checkNotNullParameter(act, "act");
        Intrinsics.checkNotNullParameter(view, "view");
    }

    @Override // com.cccis.framework.ui.android.ViewController
    protected void onViewFinishedLayout() {
        if (!this.initialTabReconfigureCheck) {
            this.initialTabReconfigureCheck = true;
            if (((AdjustableTabLayoutContainer) this.view).isReconfigureToFixedNeeded()) {
                this.tabsConfiguredToFixed = true;
                ((TabLayoutContainer) this.view).getTabLayout().setTabMode(1);
            }
        }
        if (this.tabsConfiguredToFixed && !this.tabsReconfiguredAfterEllipsized && ((AdjustableTabLayoutContainer) this.view).getAdjustableTabLayout().isAnyTabEllipsized()) {
            this.tabsReconfiguredAfterEllipsized = true;
            ((TabLayoutContainer) this.view).getTabLayout().setTabMode(0);
            ((AdjustableTabLayoutContainer) this.view).getAdjustableTabLayout().addPadding();
        }
    }
}
