package com.cccis.cccone.views.home;

import android.app.Activity;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.cccis.cccone.R;
import com.cccis.cccone.app.AppViewModel;
import com.cccis.cccone.app.ui.viewControllers.ActivityViewController;
import com.cccis.cccone.views.home.appointments.AppointmentsViewController;
import com.cccis.cccone.views.home.appointments.AppointmentsViewModel;
import com.cccis.cccone.views.home.home_main.ccc_news.CCCNewsViewController;
import com.cccis.cccone.views.home.home_main.ccc_news.CCCNewsViewModel;
import com.cccis.cccone.views.home.home_main.quickNav.QuickNavNewView;
import com.cccis.cccone.views.home.home_main.quickNav.QuickNavNewViewController;
import com.cccis.cccone.views.home.home_main.quickNav.QuickNavNewViewModel;
import com.cccis.cccone.views.home.home_main.quickSearch.QuickSearchViewController;
import com.cccis.cccone.views.home.home_main.quickSearch.QuickSearchViewModel;
import com.cccis.cccone.views.home.home_main.whatsNew.WhatsNewViewController;
import com.cccis.cccone.views.home.home_main.whatsNew.WhatsNewViewModel;
import com.cccis.cccone.views.home.timeclock.TimeClockHomeCardTileViewModel;
import com.cccis.cccone.views.home.timeclock.TimeClockHomeCardViewController;
import com.cccis.cccone.views.home.viewModels.TileViewModel;
import com.cccis.cccone.views.home.workerTasks.WorkerTasksViewController;
import com.cccis.cccone.views.home.workerTasks.WorkerTasksViewModel;
import com.cccis.cccone.views.home.workfileSearch.RecentWorkfilesViewController;
import com.cccis.cccone.views.home.workfileSearch.viewModels.MruWorkfilesViewModel;
import com.cccis.cccone.views.main.navigation.RootNavigator;
import com.cccis.framework.ui.android.BaseActivity;
import com.cccis.framework.ui.android.INavigationController;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TileViewControllerFactory.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B#\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ&\u0010\f\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00032\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012R\u001a\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/cccis/cccone/views/home/TileViewControllerFactory;", "", "parentVC", "Lcom/cccis/cccone/app/ui/viewControllers/ActivityViewController;", "Lcom/cccis/framework/ui/android/BaseActivity;", "Landroid/view/View;", "appViewModel", "Lcom/cccis/cccone/app/AppViewModel;", "<init>", "(Lcom/cccis/cccone/app/ui/viewControllers/ActivityViewController;Lcom/cccis/cccone/app/AppViewModel;)V", "hidePII", "", "createViewController", "tileViewModel", "Lcom/cccis/cccone/views/home/viewModels/TileViewModel;", "homeViewController", "Lcom/cccis/cccone/views/home/HomeViewController;", "rootNavigator", "Lcom/cccis/cccone/views/main/navigation/RootNavigator;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class TileViewControllerFactory {
    public static final int $stable = 8;
    private final boolean hidePII;
    private final ActivityViewController<BaseActivity, View> parentVC;

    public TileViewControllerFactory(ActivityViewController<BaseActivity, View> parentVC, AppViewModel appViewModel) {
        Intrinsics.checkNotNullParameter(parentVC, "parentVC");
        Intrinsics.checkNotNullParameter(appViewModel, "appViewModel");
        this.parentVC = parentVC;
        this.hidePII = appViewModel.isUserTechnician();
    }

    public final ActivityViewController<?, ?> createViewController(TileViewModel tileViewModel, HomeViewController homeViewController, RootNavigator rootNavigator) {
        Intrinsics.checkNotNullParameter(tileViewModel, "tileViewModel");
        Intrinsics.checkNotNullParameter(homeViewController, "homeViewController");
        Intrinsics.checkNotNullParameter(rootNavigator, "rootNavigator");
        if (tileViewModel instanceof QuickNavNewViewModel) {
            Activity activity = this.parentVC.getActivity();
            Intrinsics.checkNotNullExpressionValue(activity, "<get-activity>(...)");
            Context context = this.parentVC.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "<get-context>(...)");
            return new QuickNavNewViewController(activity, new QuickNavNewView(context, null, 0, 6, null), this.parentVC, homeViewController, rootNavigator);
        }
        if (tileViewModel instanceof TimeClockHomeCardTileViewModel) {
            Activity activity2 = this.parentVC.getActivity();
            Intrinsics.checkNotNullExpressionValue(activity2, "<get-activity>(...)");
            return new TimeClockHomeCardViewController(activity2, this.parentVC);
        }
        if (tileViewModel instanceof QuickSearchViewModel) {
            Activity activity3 = this.parentVC.getActivity();
            LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.parentVC.getActivity());
            int i = R.layout.quick_search_view;
            View view = this.parentVC.getView();
            Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.view.ViewGroup");
            return new QuickSearchViewController(activity3, layoutInflaterFrom.inflate(i, (ViewGroup) view, false), this.parentVC);
        }
        if (tileViewModel instanceof MruWorkfilesViewModel) {
            Activity activity4 = this.parentVC.getActivity();
            Intrinsics.checkNotNullExpressionValue(activity4, "<get-activity>(...)");
            BaseActivity baseActivity = (BaseActivity) activity4;
            LayoutInflater layoutInflaterFrom2 = LayoutInflater.from(this.parentVC.getActivity());
            int i2 = R.layout.recent_workfiles_view;
            View view2 = this.parentVC.getView();
            Intrinsics.checkNotNull(view2, "null cannot be cast to non-null type android.view.ViewGroup");
            View viewInflate = layoutInflaterFrom2.inflate(i2, (ViewGroup) view2, false);
            Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
            INavigationController navigator = this.parentVC.getNavigator();
            if (navigator != null) {
                return new RecentWorkfilesViewController(baseActivity, viewInflate, navigator, this.parentVC, this.hidePII);
            }
            throw new IllegalArgumentException("Required value was null.".toString());
        }
        if (tileViewModel instanceof AppointmentsViewModel) {
            Activity activity5 = this.parentVC.getActivity();
            Intrinsics.checkNotNullExpressionValue(activity5, "<get-activity>(...)");
            BaseActivity baseActivity2 = (BaseActivity) activity5;
            INavigationController navigator2 = this.parentVC.getNavigator();
            if (navigator2 != null) {
                return new AppointmentsViewController(baseActivity2, navigator2, this.parentVC);
            }
            throw new IllegalArgumentException("Required value was null.".toString());
        }
        if (tileViewModel instanceof WorkerTasksViewModel) {
            Activity activity6 = this.parentVC.getActivity();
            Intrinsics.checkNotNullExpressionValue(activity6, "<get-activity>(...)");
            BaseActivity baseActivity3 = (BaseActivity) activity6;
            INavigationController navigator3 = this.parentVC.getNavigator();
            if (navigator3 != null) {
                return new WorkerTasksViewController(baseActivity3, navigator3, this.parentVC);
            }
            throw new IllegalArgumentException("Required value was null.".toString());
        }
        if (tileViewModel instanceof CCCNewsViewModel) {
            Activity activity7 = this.parentVC.getActivity();
            Intrinsics.checkNotNullExpressionValue(activity7, "<get-activity>(...)");
            return new CCCNewsViewController((BaseActivity) activity7, R.layout.ccc_news_view, this.parentVC);
        }
        if (tileViewModel instanceof WhatsNewViewModel) {
            Activity activity8 = this.parentVC.getActivity();
            Intrinsics.checkNotNullExpressionValue(activity8, "<get-activity>(...)");
            return new WhatsNewViewController(activity8, this.parentVC);
        }
        throw new IllegalArgumentException("unknown tile view model: " + tileViewModel);
    }
}
