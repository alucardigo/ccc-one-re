package com.cccis.cccone.views.common.roSearch;

import androidx.lifecycle.ViewModel;
import com.cccis.cccone.views.home.workfileSearch.viewModels.WorkFileSearchItemViewModel;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RoSearchResultsModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/cccis/cccone/views/common/roSearch/RoSearchResultsModel;", "Landroidx/lifecycle/ViewModel;", "searchItems", "", "Lcom/cccis/cccone/views/home/workfileSearch/viewModels/WorkFileSearchItemViewModel;", "resultsLabel", "", "<init>", "(Ljava/util/List;Ljava/lang/String;)V", "getSearchItems", "()Ljava/util/List;", "getResultsLabel", "()Ljava/lang/String;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class RoSearchResultsModel extends ViewModel {
    public static final int $stable = 8;
    private final String resultsLabel;
    private final List<WorkFileSearchItemViewModel> searchItems;

    /* JADX WARN: Multi-variable type inference failed */
    public RoSearchResultsModel(List<? extends WorkFileSearchItemViewModel> searchItems, String resultsLabel) {
        Intrinsics.checkNotNullParameter(searchItems, "searchItems");
        Intrinsics.checkNotNullParameter(resultsLabel, "resultsLabel");
        this.searchItems = searchItems;
        this.resultsLabel = resultsLabel;
    }

    public final List<WorkFileSearchItemViewModel> getSearchItems() {
        return this.searchItems;
    }

    public final String getResultsLabel() {
        return this.resultsLabel;
    }
}
