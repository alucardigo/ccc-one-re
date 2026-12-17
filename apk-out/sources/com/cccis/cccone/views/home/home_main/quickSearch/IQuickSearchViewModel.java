package com.cccis.cccone.views.home.home_main.quickSearch;

import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: QuickSearchViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&R\u0018\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/views/home/home_main/quickSearch/IQuickSearchViewModel;", "", "onItemSelected", "", "item", "Lcom/cccis/cccone/views/home/home_main/quickSearch/QuickSearchItemViewModel;", FirebaseAnalytics.Param.ITEMS, "", "getItems", "()Ljava/util/List;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface IQuickSearchViewModel {
    List<QuickSearchItemViewModel> getItems();

    void onItemSelected(QuickSearchItemViewModel item);
}
