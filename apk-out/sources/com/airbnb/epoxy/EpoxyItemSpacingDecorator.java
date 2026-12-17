package com.airbnb.epoxy;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes5.dex */
public class EpoxyItemSpacingDecorator extends RecyclerView.ItemDecoration {
    private boolean fillsLastSpan;
    private boolean firstItem;
    private boolean grid;
    private boolean horizontallyScrolling;
    private boolean isFirstItemInRow;
    private boolean isInFirstRow;
    private boolean isInLastRow;
    private boolean lastItem;
    private int pxBetweenItems;
    private boolean verticallyScrolling;

    public EpoxyItemSpacingDecorator() {
        this(0);
    }

    public EpoxyItemSpacingDecorator(int i) {
        setPxBetweenItems(i);
    }

    public void setPxBetweenItems(int i) {
        this.pxBetweenItems = i;
    }

    public int getPxBetweenItems() {
        return this.pxBetweenItems;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
        rect.setEmpty();
        int childAdapterPosition = recyclerView.getChildAdapterPosition(view);
        if (childAdapterPosition == -1) {
            return;
        }
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        calculatePositionDetails(recyclerView, childAdapterPosition, layoutManager);
        boolean zUseLeftPadding = useLeftPadding();
        boolean zUseRightPadding = useRightPadding();
        boolean zUseTopPadding = useTopPadding();
        boolean zUseBottomPadding = useBottomPadding();
        if (!shouldReverseLayout(layoutManager, this.horizontallyScrolling)) {
            zUseRightPadding = zUseLeftPadding;
            zUseLeftPadding = zUseRightPadding;
        } else if (!this.horizontallyScrolling) {
            zUseRightPadding = zUseLeftPadding;
            zUseLeftPadding = zUseRightPadding;
            zUseBottomPadding = zUseTopPadding;
            zUseTopPadding = zUseBottomPadding;
        }
        int i = this.pxBetweenItems / 2;
        rect.right = zUseLeftPadding ? i : 0;
        rect.left = zUseRightPadding ? i : 0;
        rect.top = zUseTopPadding ? i : 0;
        if (!zUseBottomPadding) {
            i = 0;
        }
        rect.bottom = i;
    }

    private void calculatePositionDetails(RecyclerView recyclerView, int i, RecyclerView.LayoutManager layoutManager) {
        int itemCount = recyclerView.getAdapter().getItemCount();
        boolean z = false;
        this.firstItem = i == 0;
        this.lastItem = i == itemCount + (-1);
        this.horizontallyScrolling = layoutManager.canScrollHorizontally();
        this.verticallyScrolling = layoutManager.canScrollVertically();
        boolean z2 = layoutManager instanceof GridLayoutManager;
        this.grid = z2;
        if (z2) {
            GridLayoutManager gridLayoutManager = (GridLayoutManager) layoutManager;
            GridLayoutManager.SpanSizeLookup spanSizeLookup = gridLayoutManager.getSpanSizeLookup();
            int spanSize = spanSizeLookup.getSpanSize(i);
            int spanCount = gridLayoutManager.getSpanCount();
            int spanIndex = spanSizeLookup.getSpanIndex(i, spanCount);
            this.isFirstItemInRow = spanIndex == 0;
            this.fillsLastSpan = spanIndex + spanSize == spanCount;
            boolean zIsInFirstRow = isInFirstRow(i, spanSizeLookup, spanCount);
            this.isInFirstRow = zIsInFirstRow;
            if (!zIsInFirstRow && isInLastRow(i, itemCount, spanSizeLookup, spanCount)) {
                z = true;
            }
            this.isInLastRow = z;
        }
    }

    private static boolean shouldReverseLayout(RecyclerView.LayoutManager layoutManager, boolean z) {
        boolean z2 = (layoutManager instanceof LinearLayoutManager) && ((LinearLayoutManager) layoutManager).getReverseLayout();
        return (z && (layoutManager.getLayoutDirection() == 1)) ? !z2 : z2;
    }

    private boolean useBottomPadding() {
        if (this.grid) {
            return (this.horizontallyScrolling && !this.fillsLastSpan) || (this.verticallyScrolling && !this.isInLastRow);
        }
        return this.verticallyScrolling && !this.lastItem;
    }

    private boolean useTopPadding() {
        if (this.grid) {
            return (this.horizontallyScrolling && !this.isFirstItemInRow) || (this.verticallyScrolling && !this.isInFirstRow);
        }
        return this.verticallyScrolling && !this.firstItem;
    }

    private boolean useRightPadding() {
        boolean z = this.grid;
        boolean z2 = this.horizontallyScrolling;
        if (z) {
            return (z2 && !this.isInLastRow) || (this.verticallyScrolling && !this.fillsLastSpan);
        }
        return z2 && !this.lastItem;
    }

    private boolean useLeftPadding() {
        boolean z = this.grid;
        boolean z2 = this.horizontallyScrolling;
        if (z) {
            return (z2 && !this.isInFirstRow) || (this.verticallyScrolling && !this.isFirstItemInRow);
        }
        return z2 && !this.firstItem;
    }

    private static boolean isInFirstRow(int i, GridLayoutManager.SpanSizeLookup spanSizeLookup, int i2) {
        int spanSize = 0;
        for (int i3 = 0; i3 <= i; i3++) {
            spanSize += spanSizeLookup.getSpanSize(i3);
            if (spanSize > i2) {
                return false;
            }
        }
        return true;
    }

    private static boolean isInLastRow(int i, int i2, GridLayoutManager.SpanSizeLookup spanSizeLookup, int i3) {
        int spanSize = 0;
        for (int i4 = i2 - 1; i4 >= i; i4--) {
            spanSize += spanSizeLookup.getSpanSize(i4);
            if (spanSize > i3) {
                return false;
            }
        }
        return true;
    }
}
