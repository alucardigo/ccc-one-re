package com.cccis.cccone.views.roSearch;

import com.cccis.cccone.views.home.home_main.quickSearch.QuickSearchItemViewModel;
import java.util.List;
import kotlin.Metadata;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: RepairOrderSearchViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\bH&J\u0010\u0010\r\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000fH&R\u001e\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u00040\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0018\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\u0006R\u0012\u0010\u0010\u001a\u00020\u0011X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014À\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/views/roSearch/IRoSearchModel;", "", "itemSections", "Lkotlinx/coroutines/flow/StateFlow;", "", "getItemSections", "()Lkotlinx/coroutines/flow/StateFlow;", "searchTextFlow", "", "getSearchTextFlow", "updateSearchCriteria", "", "searchCriteria", "onQuickSearchItemSelected", "item", "Lcom/cccis/cccone/views/home/home_main/quickSearch/QuickSearchItemViewModel;", "searchTipCountThreshold", "", "getSearchTipCountThreshold", "()I", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface IRoSearchModel {
    StateFlow<List<Object>> getItemSections();

    StateFlow<String> getSearchTextFlow();

    int getSearchTipCountThreshold();

    void onQuickSearchItemSelected(QuickSearchItemViewModel item);

    void updateSearchCriteria(String searchCriteria);
}
