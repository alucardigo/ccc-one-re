package com.cccis.cccone.views.home;

import com.cccis.cccone.app.beamer.BeamerAnnouncementsViewController;
import com.cccis.cccone.views.common.IViewComponent;
import com.cccis.cccone.views.common.ViewScope;
import com.cccis.cccone.views.home.appointments.AppointmentsViewController;
import com.cccis.cccone.views.home.appointments.item.AppointmentItemViewModel;
import com.cccis.cccone.views.home.home_main.ccc_news.CCCNewsViewController;
import com.cccis.cccone.views.home.home_main.quickNav.QuickNavNewViewController;
import com.cccis.cccone.views.home.home_main.quickSearch.QuickSearchViewController;
import com.cccis.cccone.views.home.home_main.whatsNew.WhatsNewViewController;
import com.cccis.cccone.views.home.timeclock.TimeClockHomeCardViewController;
import com.cccis.cccone.views.home.workerTasks.WorkerTasksViewController;
import com.cccis.cccone.views.home.workerTasks.item.WorkerTaskItemViewModel;
import com.cccis.cccone.views.home.workfileSearch.RecentWorkfilesViewController;
import com.cccis.cccone.views.home.workfileSearch.WorkFileSearchListViewController;
import com.cccis.cccone.views.home.workfileSearch.WorkfileSearchViewController;
import com.cccis.cccone.views.myPay.paySheet.assignments.PaysheetWorkOrderDetailsViewController;
import com.cccis.cccone.views.workFile.WorkfileLoadingViewController;
import com.cccis.framework.core.common.dependencyInjection.IDaggerComponent;
import dagger.BindsInstance;
import dagger.Subcomponent;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: HomeComponent.kt */
/* JADX INFO: loaded from: classes6.dex */
@Subcomponent(modules = {HomeModule.class})
@ViewScope
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bg\u0018\u0000 \u00192\u00020\u00012\u00020\u0002:\u0002\u0018\u0019J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H&J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0007H&J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\bH&J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\tH&J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\nH&J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u000bH&J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\fH&J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\rH&J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u000eH&J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u000fH&J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0010H&J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0011H&J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0013H&J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0014H&J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0015H&J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0016H&J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0017H&¨\u0006\u001aÀ\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/views/home/HomeComponent;", "Lcom/cccis/framework/core/common/dependencyInjection/IDaggerComponent;", "Lcom/cccis/cccone/views/common/IViewComponent;", "inject", "", "vc", "Lcom/cccis/cccone/views/home/HomeViewController;", "Lcom/cccis/cccone/views/home/home_main/quickNav/QuickNavNewViewController;", "Lcom/cccis/cccone/views/home/home_main/quickSearch/QuickSearchViewController;", "Lcom/cccis/cccone/views/home/workfileSearch/RecentWorkfilesViewController;", "Lcom/cccis/cccone/views/home/appointments/AppointmentsViewController;", "Lcom/cccis/cccone/views/home/workerTasks/WorkerTasksViewController;", "Lcom/cccis/cccone/views/home/home_main/ccc_news/CCCNewsViewController;", "Lcom/cccis/cccone/views/home/home_main/whatsNew/WhatsNewViewController;", "Lcom/cccis/cccone/views/home/workfileSearch/WorkFileSearchListViewController;", "Lcom/cccis/cccone/views/home/workfileSearch/WorkfileSearchViewController;", "Lcom/cccis/cccone/views/home/ActionBarViewController;", "Lcom/cccis/cccone/views/workFile/WorkfileLoadingViewController;", "vm", "Lcom/cccis/cccone/views/home/appointments/item/AppointmentItemViewModel;", "Lcom/cccis/cccone/views/home/workerTasks/item/WorkerTaskItemViewModel;", "Lcom/cccis/cccone/app/beamer/BeamerAnnouncementsViewController;", "Lcom/cccis/cccone/views/myPay/paySheet/assignments/PaysheetWorkOrderDetailsViewController;", "Lcom/cccis/cccone/views/home/timeclock/TimeClockHomeCardViewController;", "Factory", "Graph", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface HomeComponent extends IDaggerComponent, IViewComponent {

    /* JADX INFO: renamed from: Graph, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    /* JADX INFO: compiled from: HomeComponent.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\b\u0001\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/views/home/HomeComponent$Factory;", "", "create", "Lcom/cccis/cccone/views/home/HomeComponent;", "parentVc", "Lcom/cccis/cccone/views/home/HomeViewController;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    @Subcomponent.Factory
    public interface Factory {
        HomeComponent create(@BindsInstance HomeViewController parentVc);
    }

    void inject(BeamerAnnouncementsViewController vc);

    void inject(ActionBarViewController vc);

    void inject(HomeViewController vc);

    void inject(AppointmentsViewController vc);

    void inject(AppointmentItemViewModel vm);

    void inject(CCCNewsViewController vc);

    void inject(QuickNavNewViewController vc);

    void inject(QuickSearchViewController vc);

    void inject(WhatsNewViewController vc);

    void inject(TimeClockHomeCardViewController vc);

    void inject(WorkerTasksViewController vc);

    void inject(WorkerTaskItemViewModel vm);

    void inject(RecentWorkfilesViewController vc);

    void inject(WorkFileSearchListViewController vc);

    void inject(WorkfileSearchViewController vc);

    void inject(PaysheetWorkOrderDetailsViewController vc);

    void inject(WorkfileLoadingViewController vc);

    /* JADX INFO: renamed from: com.cccis.cccone.views.home.HomeComponent$Graph, reason: from kotlin metadata */
    /* JADX INFO: compiled from: HomeComponent.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\b¨\u0006\t"}, d2 = {"Lcom/cccis/cccone/views/home/HomeComponent$Graph;", "", "<init>", "()V", "inject", "", "instance", "component", "Lcom/cccis/cccone/views/home/HomeComponent;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        private Companion() {
        }

        public final void inject(Object instance, HomeComponent component) {
            Intrinsics.checkNotNullParameter(instance, "instance");
            Intrinsics.checkNotNullParameter(component, "component");
            if (instance instanceof HomeViewController) {
                component.inject((HomeViewController) instance);
                return;
            }
            if (instance instanceof QuickNavNewViewController) {
                component.inject((QuickNavNewViewController) instance);
                return;
            }
            if (instance instanceof RecentWorkfilesViewController) {
                component.inject((RecentWorkfilesViewController) instance);
                return;
            }
            if (instance instanceof QuickSearchViewController) {
                component.inject((QuickSearchViewController) instance);
                return;
            }
            if (instance instanceof AppointmentsViewController) {
                component.inject((AppointmentsViewController) instance);
                return;
            }
            if (instance instanceof WorkerTasksViewController) {
                component.inject((WorkerTasksViewController) instance);
                return;
            }
            if (instance instanceof CCCNewsViewController) {
                component.inject((CCCNewsViewController) instance);
                return;
            }
            if (instance instanceof WhatsNewViewController) {
                component.inject((WhatsNewViewController) instance);
                return;
            }
            if (instance instanceof WorkFileSearchListViewController) {
                component.inject((WorkFileSearchListViewController) instance);
                return;
            }
            if (instance instanceof WorkfileSearchViewController) {
                component.inject((WorkfileSearchViewController) instance);
                return;
            }
            if (instance instanceof ActionBarViewController) {
                component.inject((ActionBarViewController) instance);
                return;
            }
            if (instance instanceof WorkfileLoadingViewController) {
                component.inject((WorkfileLoadingViewController) instance);
                return;
            }
            if (instance instanceof AppointmentItemViewModel) {
                component.inject((AppointmentItemViewModel) instance);
                return;
            }
            if (instance instanceof WorkerTaskItemViewModel) {
                component.inject((WorkerTaskItemViewModel) instance);
                return;
            }
            if (instance instanceof BeamerAnnouncementsViewController) {
                component.inject((BeamerAnnouncementsViewController) instance);
                return;
            }
            if (instance instanceof PaysheetWorkOrderDetailsViewController) {
                component.inject((PaysheetWorkOrderDetailsViewController) instance);
            } else if (instance instanceof TimeClockHomeCardViewController) {
                component.inject((TimeClockHomeCardViewController) instance);
            } else {
                IViewComponent.INSTANCE.inject(instance, component);
            }
        }
    }
}
