package com.cccis.cccone.views.home;

import android.app.Activity;
import android.widget.EditText;
import com.cccis.cccone.R;
import com.cccis.cccone.app.ui.viewControllers.ActivityViewController;
import com.google.android.gms.analytics.ecommerce.Promotion;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ActionBarViewController.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0007\u0018\u00002\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00012\u00020\u0004:\u0002\u0015\u0016B'\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u000e\u0010\u0007\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0001¢\u0006\u0004\b\b\u0010\tJ\b\u0010\f\u001a\u00020\rH\u0014J\u0010\u0010\u000e\u001a\u00020\r2\b\u0010\n\u001a\u0004\u0018\u00010\u000bJ\b\u0010\u000f\u001a\u00020\rH\u0016J\u0010\u0010\u0010\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J\b\u0010\u0013\u001a\u00020\rH\u0016J\b\u0010\u0014\u001a\u00020\rH\u0016R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/cccis/cccone/views/home/ActionBarViewController;", "Lcom/cccis/cccone/app/ui/viewControllers/ActivityViewController;", "Landroid/app/Activity;", "Lcom/cccis/cccone/views/home/ActionBarView;", "Lcom/cccis/cccone/views/home/ActionBarView$Delegate;", "activity", Promotion.ACTION_VIEW, "parent", "<init>", "(Landroid/app/Activity;Lcom/cccis/cccone/views/home/ActionBarView;Lcom/cccis/cccone/app/ui/viewControllers/ActivityViewController;)V", "delegate", "Lcom/cccis/cccone/views/home/ActionBarViewController$Delegate;", "run", "", "setDelegate", "onSearchTextTap", "onSearchTextFocusChanged", "hasFocus", "", "onSearchTextChanged", "onHamburgerButtonClicked", "Delegate", "AnalyticsDelegate", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ActionBarViewController extends ActivityViewController<Activity, ActionBarView> implements ActionBarView.Delegate {
    public static final int $stable = 8;
    private Delegate delegate;

    /* JADX INFO: compiled from: ActionBarViewController.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&¨\u0006\u0004À\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/views/home/ActionBarViewController$AnalyticsDelegate;", "", "trackHelpSelected", "", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public interface AnalyticsDelegate {
        void trackHelpSelected();
    }

    /* JADX INFO: compiled from: ActionBarViewController.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\u0010\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0007H&J\b\u0010\b\u001a\u00020\u0003H&¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/views/home/ActionBarViewController$Delegate;", "", "onSearchTextTap", "", "onSearchTextChanged", "onSearchTextFocusChanged", "hasFocus", "", "onHamburgerButtonClicked", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public interface Delegate {
        void onHamburgerButtonClicked();

        void onSearchTextChanged();

        void onSearchTextFocusChanged(boolean hasFocus);

        void onSearchTextTap();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ActionBarViewController(Activity activity, ActionBarView view, ActivityViewController<?, ?> parent) {
        super(activity, view, parent);
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(parent, "parent");
        view.setDelegate(this);
    }

    @Override // com.cccis.framework.ui.android.ViewController
    protected void run() throws Exception {
        TView tview = this.view;
        Intrinsics.checkNotNull(tview);
        ((ActionBarView) tview).getHomeActionBarSearch().setHint(R.string.searchWorkfiles);
    }

    public final void setDelegate(Delegate delegate) {
        this.delegate = delegate;
    }

    @Override // com.cccis.cccone.views.home.ActionBarView.Delegate
    public void onSearchTextTap() {
        Delegate delegate = this.delegate;
        if (delegate != null) {
            Intrinsics.checkNotNull(delegate);
            delegate.onSearchTextTap();
        }
    }

    @Override // com.cccis.cccone.views.home.ActionBarView.Delegate
    public void onSearchTextFocusChanged(boolean hasFocus) {
        TView tview = this.view;
        Intrinsics.checkNotNull(tview);
        EditText homeActionBarSearch = ((ActionBarView) tview).getHomeActionBarSearch();
        homeActionBarSearch.setHint(homeActionBarSearch.hasFocus() ? R.string.searchWorkfilesFocusedHint : R.string.searchWorkfiles);
        Delegate delegate = this.delegate;
        if (delegate != null) {
            Intrinsics.checkNotNull(delegate);
            delegate.onSearchTextFocusChanged(hasFocus);
        }
    }

    @Override // com.cccis.cccone.views.home.ActionBarView.Delegate
    public void onSearchTextChanged() {
        Delegate delegate = this.delegate;
        if (delegate != null) {
            Intrinsics.checkNotNull(delegate);
            delegate.onSearchTextChanged();
        }
    }

    @Override // com.cccis.cccone.views.home.ActionBarView.Delegate
    public void onHamburgerButtonClicked() {
        Delegate delegate = this.delegate;
        if (delegate != null) {
            Intrinsics.checkNotNull(delegate);
            delegate.onHamburgerButtonClicked();
        }
        this.keyboardManager.hideKeyboard();
    }
}
