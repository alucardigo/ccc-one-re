package com.cccis.cccone.rfmobilex.parts.partScanner.searchResult;

import com.cccis.cccone.rfmobilex.parts.partScanner.domainObjects.InvoicePartScanSearchResult;
import com.cccis.cccone.xrfmobile.common.CCCSharedViewModelBase;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: PartScanSearchResultListViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0014\u0010\u0010\u001a\u00020\u00112\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003J\u0006\u0010\u0012\u001a\u00020\u0011J\u000f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\u0014\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0014\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018HÖ\u0083\u0004J\n\u0010\u0019\u001a\u00020\u001aHÖ\u0081\u0004J\n\u0010\u001b\u001a\u00020\u001cHÖ\u0081\u0004R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\u00030\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010\f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\u00030\r¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001d"}, d2 = {"Lcom/cccis/cccone/rfmobilex/parts/partScanner/searchResult/PartScanSearchResultListViewModel;", "Lcom/cccis/cccone/xrfmobile/common/CCCSharedViewModelBase;", "results", "", "Lcom/cccis/cccone/rfmobilex/parts/partScanner/domainObjects/InvoicePartScanSearchResult;", "<init>", "(Ljava/util/List;)V", "getResults", "()Ljava/util/List;", "_items", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/cccis/cccone/rfmobilex/parts/partScanner/searchResult/PartScanSearchResultViewModel;", FirebaseAnalytics.Param.ITEMS, "Lkotlinx/coroutines/flow/StateFlow;", "getItems", "()Lkotlinx/coroutines/flow/StateFlow;", "setResults", "", "clearResults", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "parts"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PartScanSearchResultListViewModel extends CCCSharedViewModelBase {
    private final MutableStateFlow<List<PartScanSearchResultViewModel>> _items;
    private final StateFlow<List<PartScanSearchResultViewModel>> items;
    private final List<InvoicePartScanSearchResult> results;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PartScanSearchResultListViewModel copy$default(PartScanSearchResultListViewModel partScanSearchResultListViewModel, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = partScanSearchResultListViewModel.results;
        }
        return partScanSearchResultListViewModel.copy(list);
    }

    public final List<InvoicePartScanSearchResult> component1() {
        return this.results;
    }

    public final PartScanSearchResultListViewModel copy(List<InvoicePartScanSearchResult> results) {
        Intrinsics.checkNotNullParameter(results, "results");
        return new PartScanSearchResultListViewModel(results);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof PartScanSearchResultListViewModel) && Intrinsics.areEqual(this.results, ((PartScanSearchResultListViewModel) other).results);
    }

    public int hashCode() {
        return this.results.hashCode();
    }

    public String toString() {
        return "PartScanSearchResultListViewModel(results=" + this.results + ")";
    }

    public PartScanSearchResultListViewModel(List<InvoicePartScanSearchResult> results) {
        Intrinsics.checkNotNullParameter(results, "results");
        this.results = results;
        List<InvoicePartScanSearchResult> list = results;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(PartScanSearchResultViewModel.INSTANCE.fromModel((InvoicePartScanSearchResult) it.next()));
        }
        MutableStateFlow<List<PartScanSearchResultViewModel>> MutableStateFlow = StateFlowKt.MutableStateFlow(arrayList);
        this._items = MutableStateFlow;
        this.items = FlowKt.asStateFlow(MutableStateFlow);
    }

    public final List<InvoicePartScanSearchResult> getResults() {
        return this.results;
    }

    public final StateFlow<List<PartScanSearchResultViewModel>> getItems() {
        return this.items;
    }

    public final void setResults(List<InvoicePartScanSearchResult> items) {
        Intrinsics.checkNotNullParameter(items, "items");
        MutableStateFlow<List<PartScanSearchResultViewModel>> mutableStateFlow = this._items;
        List<InvoicePartScanSearchResult> list = items;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(PartScanSearchResultViewModel.INSTANCE.fromModel((InvoicePartScanSearchResult) it.next()));
        }
        mutableStateFlow.setValue(arrayList);
    }

    public final void clearResults() {
        this._items.setValue(CollectionsKt.emptyList());
    }
}
