package com.cccis.cccone.views.navigationHub.navigation_items;

import com.cccis.cccone.constants.EventNames;
import com.cccis.framework.core.common.analytics.IAnalyticsService;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NavigationItemsViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\nR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R!\u0010\b\u001a\u0012\u0012\u0004\u0012\u00020\n0\tj\b\u0012\u0004\u0012\u00020\n`\u000b8F¢\u0006\u0006\u001a\u0004\b\f\u0010\r¨\u0006\u0011"}, d2 = {"Lcom/cccis/cccone/views/navigationHub/navigation_items/NavigationItemsViewModel;", "", "analyticsService", "Lcom/cccis/framework/core/common/analytics/IAnalyticsService;", "itemsFactory", "Lcom/cccis/cccone/views/navigationHub/navigation_items/NavigationItemModelFactory;", "<init>", "(Lcom/cccis/framework/core/common/analytics/IAnalyticsService;Lcom/cccis/cccone/views/navigationHub/navigation_items/NavigationItemModelFactory;)V", FirebaseAnalytics.Param.ITEMS, "Ljava/util/ArrayList;", "Lcom/cccis/cccone/views/navigationHub/navigation_items/NavigationItemModel;", "Lkotlin/collections/ArrayList;", "getItems", "()Ljava/util/ArrayList;", "onItemSelected", "", "item", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class NavigationItemsViewModel {
    public static final int $stable = 8;
    private final IAnalyticsService analyticsService;
    private final NavigationItemModelFactory itemsFactory;

    public NavigationItemsViewModel(IAnalyticsService analyticsService, NavigationItemModelFactory itemsFactory) {
        Intrinsics.checkNotNullParameter(analyticsService, "analyticsService");
        Intrinsics.checkNotNullParameter(itemsFactory, "itemsFactory");
        this.analyticsService = analyticsService;
        this.itemsFactory = itemsFactory;
    }

    public final ArrayList<NavigationItemModel> getItems() {
        return this.itemsFactory.createNavigationItemModels();
    }

    public final void onItemSelected(NavigationItemModel item) {
        Intrinsics.checkNotNullParameter(item, "item");
        IAnalyticsService iAnalyticsService = this.analyticsService;
        String analyticsEventName = item.getNavigationTarget().toAnalyticsEventName();
        Intrinsics.checkNotNullExpressionValue(analyticsEventName, "toAnalyticsEventName(...)");
        iAnalyticsService.mo11317trackEvent(EventNames.Categories.EVENT_CATEGORY_NAME_MENU, analyticsEventName, "");
    }
}
