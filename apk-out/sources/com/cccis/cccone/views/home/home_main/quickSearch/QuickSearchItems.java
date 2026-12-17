package com.cccis.cccone.views.home.home_main.quickSearch;

import com.cccis.cccone.app.AppViewModel;
import com.cccis.cccone.services.workfile.IWorkfileSearchService;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: QuickSearchItemsFactory.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0007\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/cccis/cccone/views/home/home_main/quickSearch/QuickSearchItems;", "", "<init>", "()V", "Factory", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class QuickSearchItems {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Factory, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: com.cccis.cccone.views.home.home_main.quickSearch.QuickSearchItems$Factory, reason: from kotlin metadata */
    /* JADX INFO: compiled from: QuickSearchItemsFactory.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n¨\u0006\u000b"}, d2 = {"Lcom/cccis/cccone/views/home/home_main/quickSearch/QuickSearchItems$Factory;", "", "<init>", "()V", "createQuickSearchItems", "", "Lcom/cccis/cccone/views/home/home_main/quickSearch/QuickSearchItemViewModel;", "appViewModel", "Lcom/cccis/cccone/app/AppViewModel;", "workfileSearchService", "Lcom/cccis/cccone/services/workfile/IWorkfileSearchService;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final List<QuickSearchItemViewModel> createQuickSearchItems(AppViewModel appViewModel, IWorkfileSearchService workfileSearchService) {
            Intrinsics.checkNotNullParameter(appViewModel, "appViewModel");
            Intrinsics.checkNotNullParameter(workfileSearchService, "workfileSearchService");
            ArrayList arrayList = new ArrayList();
            if (appViewModel.isUserServiceWriter()) {
                arrayList.add(new QuickSearchItemViewModel(QuickSearchType.MY_WORKFILES, appViewModel, workfileSearchService));
            }
            arrayList.add(new QuickSearchItemViewModel(QuickSearchType.ARRIVED_TODAY, appViewModel, workfileSearchService));
            arrayList.add(new QuickSearchItemViewModel(QuickSearchType.SCHEDULED_OUT_TODAY, appViewModel, workfileSearchService));
            arrayList.add(new QuickSearchItemViewModel(QuickSearchType.ON_SITE, appViewModel, workfileSearchService));
            arrayList.add(new QuickSearchItemViewModel(QuickSearchType.ALL_WORKFILES, appViewModel, workfileSearchService));
            return arrayList;
        }
    }
}
