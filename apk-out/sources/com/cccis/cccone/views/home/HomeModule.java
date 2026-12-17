package com.cccis.cccone.views.home;

import com.cccis.cccone.app.AppViewModel;
import com.cccis.cccone.permissions.PermissionUtil;
import com.cccis.cccone.services.clientFeature.IClientFeatureService;
import com.cccis.cccone.services.feedback.IAppReviewService;
import com.cccis.cccone.views.common.ViewScope;
import com.cccis.cccone.views.home.appointments.AppointmentsViewModel;
import com.cccis.cccone.views.home.home_main.ccc_news.CCCNewsViewModel;
import com.cccis.cccone.views.home.home_main.quickNav.QuickNavNewViewModel;
import com.cccis.cccone.views.home.home_main.quickSearch.QuickSearchViewModel;
import com.cccis.cccone.views.home.home_main.whatsNew.WhatsNewViewModel;
import com.cccis.cccone.views.home.timeclock.TimeClockHomeCardTileViewModel;
import com.cccis.cccone.views.home.viewModels.HomeViewModel;
import com.cccis.cccone.views.home.workerTasks.WorkerTasksViewModel;
import com.cccis.cccone.views.home.workfileSearch.viewModels.MruWorkfilesViewModel;
import com.cccis.framework.core.android.net.NetworkConnectivityService;
import dagger.Module;
import dagger.Provides;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: HomeModule.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\bg\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002¨\u0006\u0003À\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/views/home/HomeModule;", "", "Companion", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Module
public interface HomeModule {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    /* JADX INFO: compiled from: HomeModule.kt */
    @Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003Jp\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001fH\u0007J\u0018\u0010 \u001a\u00020!2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\"\u001a\u00020#H\u0007¨\u0006$"}, d2 = {"Lcom/cccis/cccone/views/home/HomeModule$Companion;", "", "<init>", "()V", "provideHomeViewModel", "Lcom/cccis/cccone/views/home/viewModels/HomeViewModel;", "diagQuickNavNewVM", "Lcom/cccis/cccone/views/home/home_main/quickNav/QuickNavNewViewModel;", "timeClockTileVM", "Lcom/cccis/cccone/views/home/timeclock/TimeClockHomeCardTileViewModel;", "quicksearchVM", "Lcom/cccis/cccone/views/home/home_main/quickSearch/QuickSearchViewModel;", "workFileSearchVM", "Lcom/cccis/cccone/views/home/workfileSearch/viewModels/MruWorkfilesViewModel;", "appointmentsVM", "Lcom/cccis/cccone/views/home/appointments/AppointmentsViewModel;", "workerTasksVM", "Lcom/cccis/cccone/views/home/workerTasks/WorkerTasksViewModel;", "cccNewsVM", "Lcom/cccis/cccone/views/home/home_main/ccc_news/CCCNewsViewModel;", "whatsNewVm", "Lcom/cccis/cccone/views/home/home_main/whatsNew/WhatsNewViewModel;", "appReviewService", "Lcom/cccis/cccone/services/feedback/IAppReviewService;", "networkConnectivityService", "Lcom/cccis/framework/core/android/net/NetworkConnectivityService;", "clientFeatureService", "Lcom/cccis/cccone/services/clientFeature/IClientFeatureService;", "appViewModel", "Lcom/cccis/cccone/app/AppViewModel;", "permissionUtil", "Lcom/cccis/cccone/permissions/PermissionUtil;", "provideTileViewControllerFactory", "Lcom/cccis/cccone/views/home/TileViewControllerFactory;", "parentVc", "Lcom/cccis/cccone/views/home/HomeViewController;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        private Companion() {
        }

        @Provides
        @ViewScope
        public final HomeViewModel provideHomeViewModel(QuickNavNewViewModel diagQuickNavNewVM, TimeClockHomeCardTileViewModel timeClockTileVM, QuickSearchViewModel quicksearchVM, MruWorkfilesViewModel workFileSearchVM, AppointmentsViewModel appointmentsVM, WorkerTasksViewModel workerTasksVM, CCCNewsViewModel cccNewsVM, WhatsNewViewModel whatsNewVm, IAppReviewService appReviewService, NetworkConnectivityService networkConnectivityService, IClientFeatureService clientFeatureService, AppViewModel appViewModel, PermissionUtil permissionUtil) {
            Intrinsics.checkNotNullParameter(diagQuickNavNewVM, "diagQuickNavNewVM");
            Intrinsics.checkNotNullParameter(timeClockTileVM, "timeClockTileVM");
            Intrinsics.checkNotNullParameter(quicksearchVM, "quicksearchVM");
            Intrinsics.checkNotNullParameter(workFileSearchVM, "workFileSearchVM");
            Intrinsics.checkNotNullParameter(appointmentsVM, "appointmentsVM");
            Intrinsics.checkNotNullParameter(workerTasksVM, "workerTasksVM");
            Intrinsics.checkNotNullParameter(cccNewsVM, "cccNewsVM");
            Intrinsics.checkNotNullParameter(whatsNewVm, "whatsNewVm");
            Intrinsics.checkNotNullParameter(appReviewService, "appReviewService");
            Intrinsics.checkNotNullParameter(networkConnectivityService, "networkConnectivityService");
            Intrinsics.checkNotNullParameter(clientFeatureService, "clientFeatureService");
            Intrinsics.checkNotNullParameter(appViewModel, "appViewModel");
            Intrinsics.checkNotNullParameter(permissionUtil, "permissionUtil");
            ArrayList arrayList = new ArrayList();
            arrayList.add(diagQuickNavNewVM);
            if (permissionUtil.isTimeClockAvailable()) {
                arrayList.add(timeClockTileVM);
            }
            arrayList.add(quicksearchVM);
            arrayList.add(workFileSearchVM);
            if (appViewModel.isUserServiceWriter()) {
                arrayList.add(appointmentsVM);
            }
            arrayList.add(workerTasksVM);
            arrayList.add(cccNewsVM);
            arrayList.add(whatsNewVm);
            return new HomeViewModel(arrayList, appReviewService, networkConnectivityService, clientFeatureService);
        }

        @Provides
        @ViewScope
        public final TileViewControllerFactory provideTileViewControllerFactory(AppViewModel appViewModel, HomeViewController parentVc) {
            Intrinsics.checkNotNullParameter(appViewModel, "appViewModel");
            Intrinsics.checkNotNullParameter(parentVc, "parentVc");
            return new TileViewControllerFactory(parentVc, appViewModel);
        }
    }
}
