package com.cccis.cccone.views.myPay.paySheet.changeRequests.views.roSearch;

import com.cccis.cccone.views.home.workfileSearch.viewModels.WorkFileSearchItemViewModel;
import com.cccis.cccone.views.home.workfileSearch.viewModels.WorkFileSearchListViewModel;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ROWorkfileSearchListViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t8F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/cccis/cccone/views/myPay/paySheet/changeRequests/views/roSearch/ROWorkfileSearchListViewModel;", "", "workfileListViewModel", "Lcom/cccis/cccone/views/home/workfileSearch/viewModels/WorkFileSearchListViewModel;", "<init>", "(Lcom/cccis/cccone/views/home/workfileSearch/viewModels/WorkFileSearchListViewModel;)V", "getWorkfileListViewModel", "()Lcom/cccis/cccone/views/home/workfileSearch/viewModels/WorkFileSearchListViewModel;", "searchItems", "", "Lcom/cccis/cccone/views/home/workfileSearch/viewModels/WorkFileSearchItemViewModel;", "getSearchItems", "()Ljava/util/List;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ROWorkfileSearchListViewModel {
    public static final int $stable = 8;
    private final WorkFileSearchListViewModel workfileListViewModel;

    public ROWorkfileSearchListViewModel(WorkFileSearchListViewModel workfileListViewModel) {
        Intrinsics.checkNotNullParameter(workfileListViewModel, "workfileListViewModel");
        this.workfileListViewModel = workfileListViewModel;
    }

    public final WorkFileSearchListViewModel getWorkfileListViewModel() {
        return this.workfileListViewModel;
    }

    public final List<WorkFileSearchItemViewModel> getSearchItems() {
        ArrayList<WorkFileSearchItemViewModel> searchItems = this.workfileListViewModel.getSearchItems();
        ArrayList arrayList = new ArrayList();
        for (Object obj : searchItems) {
            String repairOrderNumber = ((WorkFileSearchItemViewModel) obj).searchResult.getRepairOrderNumber();
            if (repairOrderNumber != null && repairOrderNumber.length() > 0) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }
}
