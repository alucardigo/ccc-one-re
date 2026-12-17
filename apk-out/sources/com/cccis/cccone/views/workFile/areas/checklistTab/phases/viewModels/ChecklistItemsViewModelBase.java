package com.cccis.cccone.views.workFile.areas.checklistTab.phases.viewModels;

import com.cccis.cccone.views.workFile.areas.checklistTab.filter.ChecklistFilterType;
import com.cccis.framework.core.common.ui.ViewModel;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: ChecklistItemsViewModelBase.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b'\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B\u000f\u0012\u0006\u0010\u0004\u001a\u00028\u0000¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001eH&J\u0015\u0010\u001f\u001a\u0004\u0018\u00018\u00012\u0006\u0010 \u001a\u00020\u0011¢\u0006\u0002\u0010!R\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\t\"\u0004\b\n\u0010\u000bR\u0012\u0010\f\u001a\u00020\rX¦\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u0012\u0010\u0010\u001a\u00020\u0011X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R\u0018\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00010\u0015X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017R\u0018\u0010\u0018\u001a\b\u0012\u0004\u0012\u00028\u00010\u0015X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u0017R\u0011\u0010\u001a\u001a\u00020\b8F¢\u0006\u0006\u001a\u0004\b\u001a\u0010\t¨\u0006\""}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/checklistTab/phases/viewModels/ChecklistItemsViewModelBase;", "T", "TItem", "Lcom/cccis/framework/core/common/ui/ViewModel;", "domainObject", "<init>", "(Ljava/lang/Object;)V", "isExpanded", "", "()Z", "setExpanded", "(Z)V", "name", "", "getName", "()Ljava/lang/String;", "sequence", "", "getSequence", "()I", "filteredItems", "", "getFilteredItems", "()Ljava/util/List;", FirebaseAnalytics.Param.ITEMS, "getItems", "isViewEmpty", "applyFilter", "", "filterType", "Lcom/cccis/cccone/views/workFile/areas/checklistTab/filter/ChecklistFilterType;", "getFilteredItemAt", "pos", "(I)Ljava/lang/Object;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class ChecklistItemsViewModelBase<T, TItem> extends ViewModel<T> {
    public static final int $stable = 8;
    private boolean isExpanded;

    public abstract void applyFilter(ChecklistFilterType filterType);

    public abstract List<TItem> getFilteredItems();

    public abstract List<TItem> getItems();

    public abstract String getName();

    public abstract int getSequence();

    public ChecklistItemsViewModelBase(T t) {
        super(t);
    }

    /* JADX INFO: renamed from: isExpanded, reason: from getter */
    public final boolean getIsExpanded() {
        return this.isExpanded;
    }

    public final void setExpanded(boolean z) {
        this.isExpanded = z;
    }

    public final boolean isViewEmpty() {
        int size = getFilteredItems().size();
        if (size > 1) {
            return false;
        }
        if (size >= 1 && size == 1) {
            return getFilteredItems().get(0) instanceof EmptyItemModel;
        }
        return true;
    }

    public final TItem getFilteredItemAt(int pos) {
        if (pos < getFilteredItems().size()) {
            return getFilteredItems().get(pos);
        }
        return null;
    }
}
