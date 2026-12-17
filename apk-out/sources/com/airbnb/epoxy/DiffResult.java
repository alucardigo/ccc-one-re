package com.airbnb.epoxy;

import androidx.recyclerview.widget.AdapterListUpdateCallback;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListUpdateCallback;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class DiffResult {
    final DiffUtil.DiffResult differResult;
    final List<? extends EpoxyModel<?>> newModels;
    final List<? extends EpoxyModel<?>> previousModels;

    static DiffResult noOp(List<? extends EpoxyModel<?>> list) {
        if (list == null) {
            list = Collections.EMPTY_LIST;
        }
        return new DiffResult(list, list, null);
    }

    static DiffResult inserted(List<? extends EpoxyModel<?>> list) {
        return new DiffResult(Collections.EMPTY_LIST, list, null);
    }

    static DiffResult clear(List<? extends EpoxyModel<?>> list) {
        return new DiffResult(list, Collections.EMPTY_LIST, null);
    }

    static DiffResult diff(List<? extends EpoxyModel<?>> list, List<? extends EpoxyModel<?>> list2, DiffUtil.DiffResult diffResult) {
        return new DiffResult(list, list2, diffResult);
    }

    private DiffResult(List<? extends EpoxyModel<?>> list, List<? extends EpoxyModel<?>> list2, DiffUtil.DiffResult diffResult) {
        this.previousModels = list;
        this.newModels = list2;
        this.differResult = diffResult;
    }

    public void dispatchTo(RecyclerView.Adapter adapter) {
        dispatchTo(new AdapterListUpdateCallback(adapter));
    }

    public void dispatchTo(ListUpdateCallback listUpdateCallback) {
        DiffUtil.DiffResult diffResult = this.differResult;
        if (diffResult != null) {
            diffResult.dispatchUpdatesTo(listUpdateCallback);
            return;
        }
        if (this.newModels.isEmpty() && !this.previousModels.isEmpty()) {
            listUpdateCallback.onRemoved(0, this.previousModels.size());
        } else {
            if (this.newModels.isEmpty() || !this.previousModels.isEmpty()) {
                return;
            }
            listUpdateCallback.onInserted(0, this.newModels.size());
        }
    }
}
