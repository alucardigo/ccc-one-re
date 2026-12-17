package com.airbnb.epoxy;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.LinearSnapHelper;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.SnapHelper;
import com.airbnb.viewmodeladapter.R;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class Carousel extends EpoxyRecyclerView {
    public static final int NO_VALUE_SET = -1;
    private static SnapHelperFactory defaultGlobalSnapHelperFactory = new SnapHelperFactory() { // from class: com.airbnb.epoxy.Carousel.1
        @Override // com.airbnb.epoxy.Carousel.SnapHelperFactory
        public SnapHelper buildSnapHelper(Context context) {
            return new LinearSnapHelper();
        }
    };
    private static int defaultSpacingBetweenItemsDp = 8;
    private float numViewsToShowOnScreen;

    public static abstract class SnapHelperFactory {
        public abstract SnapHelper buildSnapHelper(Context context);
    }

    public Carousel(Context context) {
        super(context);
    }

    public Carousel(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public Carousel(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    @Override // com.airbnb.epoxy.EpoxyRecyclerView
    protected void init() {
        super.init();
        int defaultSpacingBetweenItemsDp2 = getDefaultSpacingBetweenItemsDp();
        if (defaultSpacingBetweenItemsDp2 >= 0) {
            setItemSpacingDp(defaultSpacingBetweenItemsDp2);
            if (getPaddingLeft() == 0 && getPaddingRight() == 0 && getPaddingTop() == 0 && getPaddingBottom() == 0) {
                setPaddingDp(defaultSpacingBetweenItemsDp2);
            }
        }
        SnapHelperFactory snapHelperFactory = getSnapHelperFactory();
        if (snapHelperFactory != null) {
            snapHelperFactory.buildSnapHelper(getContext()).attachToRecyclerView(this);
        }
        setRemoveAdapterWhenDetachedFromWindow(false);
    }

    protected SnapHelperFactory getSnapHelperFactory() {
        return defaultGlobalSnapHelperFactory;
    }

    public static void setDefaultGlobalSnapHelperFactory(SnapHelperFactory snapHelperFactory) {
        defaultGlobalSnapHelperFactory = snapHelperFactory;
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void setHasFixedSize(boolean z) {
        super.setHasFixedSize(z);
    }

    public void setNumViewsToShowOnScreen(float f) {
        this.numViewsToShowOnScreen = f;
        setInitialPrefetchItemCount((int) Math.ceil(f));
    }

    public float getNumViewsToShowOnScreen() {
        return this.numViewsToShowOnScreen;
    }

    public void setInitialPrefetchItemCount(int i) {
        if (i < 0) {
            throw new IllegalStateException("numItemsToPrefetch must be greater than 0");
        }
        if (i == 0) {
            i = 2;
        }
        RecyclerView.LayoutManager layoutManager = getLayoutManager();
        if (layoutManager instanceof LinearLayoutManager) {
            ((LinearLayoutManager) layoutManager).setInitialPrefetchItemCount(i);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void onChildAttachedToWindow(View view) {
        if (this.numViewsToShowOnScreen > 0.0f) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            view.setTag(R.id.epoxy_recycler_view_child_initial_size_id, Integer.valueOf(layoutParams.width));
            int pxBetweenItems = getSpacingDecorator().getPxBetweenItems();
            int i = pxBetweenItems > 0 ? (int) (pxBetweenItems * this.numViewsToShowOnScreen) : 0;
            boolean zCanScrollHorizontally = getLayoutManager().canScrollHorizontally();
            int spaceForChildren = (int) ((getSpaceForChildren(zCanScrollHorizontally) - i) / this.numViewsToShowOnScreen);
            if (zCanScrollHorizontally) {
                layoutParams.width = spaceForChildren;
            } else {
                layoutParams.height = spaceForChildren;
            }
        }
    }

    private int getSpaceForChildren(boolean z) {
        if (z) {
            return (getTotalWidthPx(this) - getPaddingLeft()) - (getClipToPadding() ? getPaddingRight() : 0);
        }
        return (getTotalHeightPx(this) - getPaddingTop()) - (getClipToPadding() ? getPaddingBottom() : 0);
    }

    private static int getTotalWidthPx(View view) {
        if (view.getWidth() > 0) {
            return view.getWidth();
        }
        if (view.getMeasuredWidth() > 0) {
            return view.getMeasuredWidth();
        }
        return view.getContext().getResources().getDisplayMetrics().widthPixels;
    }

    private static int getTotalHeightPx(View view) {
        if (view.getHeight() > 0) {
            return view.getHeight();
        }
        if (view.getMeasuredHeight() > 0) {
            return view.getMeasuredHeight();
        }
        return view.getContext().getResources().getDisplayMetrics().heightPixels;
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void onChildDetachedFromWindow(View view) {
        Object tag = view.getTag(R.id.epoxy_recycler_view_child_initial_size_id);
        if (tag instanceof Integer) {
            view.getLayoutParams().width = ((Integer) tag).intValue();
            view.setTag(R.id.epoxy_recycler_view_child_initial_size_id, null);
        }
    }

    public static void setDefaultItemSpacingDp(int i) {
        defaultSpacingBetweenItemsDp = i;
    }

    protected int getDefaultSpacingBetweenItemsDp() {
        return defaultSpacingBetweenItemsDp;
    }

    public void setPaddingRes(int i) {
        int iResToPx = resToPx(i);
        setPadding(iResToPx, iResToPx, iResToPx, iResToPx);
        setItemSpacingPx(iResToPx);
    }

    public void setPaddingDp(int i) {
        if (i == -1) {
            i = getDefaultSpacingBetweenItemsDp();
        }
        int iDpToPx = dpToPx(i);
        setPadding(iDpToPx, iDpToPx, iDpToPx, iDpToPx);
        setItemSpacingPx(iDpToPx);
    }

    public void setPadding(Padding padding) {
        if (padding == null) {
            setPaddingDp(0);
            return;
        }
        if (padding.paddingType == Padding.PaddingType.PX) {
            setPadding(padding.left, padding.top, padding.right, padding.bottom);
            setItemSpacingPx(padding.itemSpacing);
        } else if (padding.paddingType == Padding.PaddingType.DP) {
            setPadding(dpToPx(padding.left), dpToPx(padding.top), dpToPx(padding.right), dpToPx(padding.bottom));
            setItemSpacingPx(dpToPx(padding.itemSpacing));
        } else if (padding.paddingType == Padding.PaddingType.RESOURCE) {
            setPadding(resToPx(padding.left), resToPx(padding.top), resToPx(padding.right), resToPx(padding.bottom));
            setItemSpacingPx(resToPx(padding.itemSpacing));
        }
    }

    public static class Padding {
        public final int bottom;
        public final int itemSpacing;
        public final int left;
        public final PaddingType paddingType;
        public final int right;
        public final int top;

        enum PaddingType {
            PX,
            DP,
            RESOURCE
        }

        public static Padding resource(int i, int i2) {
            return new Padding(i, i, i, i, i2, PaddingType.RESOURCE);
        }

        public static Padding resource(int i, int i2, int i3, int i4, int i5) {
            return new Padding(i, i2, i3, i4, i5, PaddingType.RESOURCE);
        }

        public static Padding dp(int i, int i2) {
            return new Padding(i, i, i, i, i2, PaddingType.DP);
        }

        public static Padding dp(int i, int i2, int i3, int i4, int i5) {
            return new Padding(i, i2, i3, i4, i5, PaddingType.DP);
        }

        public Padding(int i, int i2) {
            this(i, i, i, i, i2, PaddingType.PX);
        }

        public Padding(int i, int i2, int i3, int i4, int i5) {
            this(i, i2, i3, i4, i5, PaddingType.PX);
        }

        private Padding(int i, int i2, int i3, int i4, int i5, PaddingType paddingType) {
            this.left = i;
            this.top = i2;
            this.right = i3;
            this.bottom = i4;
            this.itemSpacing = i5;
            this.paddingType = paddingType;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && getClass() == obj.getClass()) {
                Padding padding = (Padding) obj;
                if (this.left == padding.left && this.top == padding.top && this.right == padding.right && this.bottom == padding.bottom && this.itemSpacing == padding.itemSpacing) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return (((((((this.left * 31) + this.top) * 31) + this.right) * 31) + this.bottom) * 31) + this.itemSpacing;
        }
    }

    @Override // com.airbnb.epoxy.EpoxyRecyclerView
    public void setModels(List<? extends EpoxyModel<?>> list) {
        super.setModels(list);
    }

    @Override // com.airbnb.epoxy.EpoxyRecyclerView
    public void clear() {
        super.clear();
    }
}
