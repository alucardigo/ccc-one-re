package com.airbnb.epoxy;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes5.dex */
public class ListenersUtils {
    static EpoxyViewHolder getEpoxyHolderForChildView(View view) {
        RecyclerView.ViewHolder viewHolderFindContainingViewHolder;
        RecyclerView recyclerViewFindParentRecyclerView = findParentRecyclerView(view);
        if (recyclerViewFindParentRecyclerView == null || (viewHolderFindContainingViewHolder = recyclerViewFindParentRecyclerView.findContainingViewHolder(view)) == null || !(viewHolderFindContainingViewHolder instanceof EpoxyViewHolder)) {
            return null;
        }
        return (EpoxyViewHolder) viewHolderFindContainingViewHolder;
    }

    private static RecyclerView findParentRecyclerView(View view) {
        if (view == null) {
            return null;
        }
        Object parent = view.getParent();
        if (parent instanceof RecyclerView) {
            return (RecyclerView) parent;
        }
        if (parent instanceof View) {
            return findParentRecyclerView((View) parent);
        }
        return null;
    }
}
