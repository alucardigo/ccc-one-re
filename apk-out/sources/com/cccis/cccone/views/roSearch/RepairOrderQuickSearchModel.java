package com.cccis.cccone.views.roSearch;

import com.cccis.cccone.p002domainobjects.WorkfileSearchResult;
import com.cccis.cccone.views.home.home_main.quickSearch.IQuickSearchViewModel;
import com.cccis.cccone.views.home.home_main.quickSearch.QuickSearchItemViewModel;
import com.cccis.framework.core.common.collections.Predicate;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RepairOrderSearchViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B8\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012!\u0010\u0005\u001a\u001d\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\n0\u0006¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u0012\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0004H\u0016R\u001a\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR)\u0010\u0005\u001a\u001d\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\n0\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/cccis/cccone/views/roSearch/RepairOrderQuickSearchModel;", "Lcom/cccis/cccone/views/home/home_main/quickSearch/IQuickSearchViewModel;", FirebaseAnalytics.Param.ITEMS, "", "Lcom/cccis/cccone/views/home/home_main/quickSearch/QuickSearchItemViewModel;", "itemSelectedCallback", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "item", "", "<init>", "(Ljava/util/List;Lkotlin/jvm/functions/Function1;)V", "getItems", "()Ljava/util/List;", "roQuickSearchPredicate", "Lcom/cccis/framework/core/common/collections/Predicate;", "Lcom/cccis/cccone/domainobjects/WorkfileSearchResult;", "onItemSelected", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class RepairOrderQuickSearchModel implements IQuickSearchViewModel {
    public static final int $stable = 8;
    private final Function1<QuickSearchItemViewModel, Unit> itemSelectedCallback;
    private final List<QuickSearchItemViewModel> items;
    private final Predicate<WorkfileSearchResult> roQuickSearchPredicate;

    /* JADX WARN: Multi-variable type inference failed */
    public RepairOrderQuickSearchModel(List<QuickSearchItemViewModel> items, Function1<? super QuickSearchItemViewModel, Unit> itemSelectedCallback) {
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(itemSelectedCallback, "itemSelectedCallback");
        this.items = items;
        this.itemSelectedCallback = itemSelectedCallback;
        this.roQuickSearchPredicate = new Predicate() { // from class: com.cccis.cccone.views.roSearch.RepairOrderQuickSearchModel$$ExternalSyntheticLambda0
            @Override // com.cccis.framework.core.common.collections.Predicate
            public final boolean filter(Object obj) {
                return RepairOrderQuickSearchModel.roQuickSearchPredicate$lambda$0((WorkfileSearchResult) obj);
            }
        };
        Iterator<QuickSearchItemViewModel> it = getItems().iterator();
        while (it.hasNext()) {
            it.next().updateCount(this.roQuickSearchPredicate);
        }
    }

    @Override // com.cccis.cccone.views.home.home_main.quickSearch.IQuickSearchViewModel
    public List<QuickSearchItemViewModel> getItems() {
        return this.items;
    }

    static final boolean roQuickSearchPredicate$lambda$0(WorkfileSearchResult workfileSearchResult) {
        String repairOrderNumber = workfileSearchResult.getRepairOrderNumber();
        return (repairOrderNumber == null || repairOrderNumber.length() == 0) ? false : true;
    }

    @Override // com.cccis.cccone.views.home.home_main.quickSearch.IQuickSearchViewModel
    public void onItemSelected(QuickSearchItemViewModel item) {
        Intrinsics.checkNotNullParameter(item, "item");
        this.itemSelectedCallback.invoke(item);
    }
}
