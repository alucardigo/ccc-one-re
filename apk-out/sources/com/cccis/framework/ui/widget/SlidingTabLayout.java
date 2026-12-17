package com.cccis.framework.ui.widget;

import android.R;
import android.content.Context;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;

/* JADX INFO: loaded from: classes7.dex */
public class SlidingTabLayout extends HorizontalScrollView {
    protected static final int TAB_VIEW_PADDING_DIPS = 16;
    protected static final int TAB_VIEW_TEXT_SIZE_SP = 12;
    protected static final int TITLE_OFFSET_DIPS = 24;
    protected SparseArray<String> mContentDescriptions;
    protected boolean mDistributeEvenly;
    protected SlidingTabLayoutListener mListener;
    protected SlidingTabStrip mTabStrip;
    protected int mTabViewLayoutId;
    protected int mTabViewTextViewId;
    protected int mTitleOffset;
    protected ViewPager mViewPager;
    protected ViewPager.OnPageChangeListener mViewPagerPageChangeListener;

    public interface TabColorizer {
        int getIndicatorColor(int i);
    }

    public SlidingTabLayout(Context context) {
        this(context, null);
    }

    public SlidingTabLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public SlidingTabLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mContentDescriptions = new SparseArray<>();
        init(context);
    }

    protected void init(Context context) {
        setHorizontalScrollBarEnabled(false);
        setFillViewport(true);
        this.mTitleOffset = (int) (getResources().getDisplayMetrics().density * 24.0f);
        SlidingTabStrip slidingTabStripCreateTabStrip = createTabStrip(context);
        this.mTabStrip = slidingTabStripCreateTabStrip;
        addView(slidingTabStripCreateTabStrip, -1, -2);
    }

    protected SlidingTabStrip createTabStrip(Context context) {
        return new SlidingTabStrip(context);
    }

    public void setSelectedPage(int i) {
        this.mTabStrip.getChildAt(i).setSelected(true);
        ViewPager.OnPageChangeListener onPageChangeListener = this.mViewPagerPageChangeListener;
        if (onPageChangeListener != null) {
            onPageChangeListener.onPageSelected(i);
        }
    }

    public void setSlidingTabLayoutListener(SlidingTabLayoutListener slidingTabLayoutListener) {
        this.mListener = slidingTabLayoutListener;
    }

    public void setCustomTabColorizer(TabColorizer tabColorizer) {
        this.mTabStrip.setCustomTabColorizer(tabColorizer);
    }

    public void setDistributeEvenly(boolean z) {
        this.mDistributeEvenly = z;
    }

    public void setSelectedIndicatorColors(int... iArr) {
        this.mTabStrip.setSelectedIndicatorColors(iArr);
    }

    public void setOnPageChangeListener(ViewPager.OnPageChangeListener onPageChangeListener) {
        this.mViewPagerPageChangeListener = onPageChangeListener;
    }

    public void setCustomTabView(int i, int i2) {
        this.mTabViewLayoutId = i;
        this.mTabViewTextViewId = i2;
    }

    public void setViewPager(ViewPager viewPager) {
        this.mTabStrip.removeAllViews();
        this.mViewPager = viewPager;
        if (viewPager != null) {
            viewPager.setOnPageChangeListener(new InternalViewPagerListener());
            populateTabStrip();
        }
    }

    protected TextView createDefaultTabView(Context context) {
        TextView textView = new TextView(context);
        textView.setGravity(17);
        textView.setTextSize(2, 12.0f);
        textView.setTypeface(Typeface.DEFAULT_BOLD);
        textView.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
        TypedValue typedValue = new TypedValue();
        getContext().getTheme().resolveAttribute(R.attr.selectableItemBackground, typedValue, true);
        textView.setBackgroundResource(typedValue.resourceId);
        textView.setAllCaps(true);
        int i = (int) (getResources().getDisplayMetrics().density * 16.0f);
        textView.setPadding(i, i, i, i);
        return textView;
    }

    public void resetTabStrip() {
        this.mTabStrip.removeAllViews();
        populateTabStrip();
    }

    private void populateTabStrip() {
        View viewCreateDefaultTabView;
        TextView textView;
        PagerAdapter adapter = this.mViewPager.getAdapter();
        TabClickListener tabClickListener = new TabClickListener();
        for (int i = 0; i < adapter.getCount(); i++) {
            if (this.mTabViewLayoutId != 0) {
                viewCreateDefaultTabView = LayoutInflater.from(getContext()).inflate(this.mTabViewLayoutId, (ViewGroup) this.mTabStrip, false);
                textView = (TextView) viewCreateDefaultTabView.findViewById(this.mTabViewTextViewId);
            } else {
                viewCreateDefaultTabView = null;
                textView = null;
            }
            if (viewCreateDefaultTabView == null) {
                viewCreateDefaultTabView = createDefaultTabView(getContext());
            }
            SlidingTabLayoutListener slidingTabLayoutListener = this.mListener;
            if (slidingTabLayoutListener != null) {
                slidingTabLayoutListener.onPrepareTabView(viewCreateDefaultTabView, i);
            }
            if (textView == null && (viewCreateDefaultTabView instanceof TextView)) {
                textView = (TextView) viewCreateDefaultTabView;
            }
            if (this.mDistributeEvenly) {
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) viewCreateDefaultTabView.getLayoutParams();
                layoutParams.width = 0;
                layoutParams.weight = 1.0f;
            }
            if (textView != null) {
                textView.setText(adapter.getPageTitle(i));
            }
            viewCreateDefaultTabView.setOnClickListener(tabClickListener);
            String str = this.mContentDescriptions.get(i, null);
            if (str != null) {
                viewCreateDefaultTabView.setContentDescription(str);
            }
            this.mTabStrip.addView(viewCreateDefaultTabView);
            if (i == this.mViewPager.getCurrentItem()) {
                viewCreateDefaultTabView.setSelected(true);
            }
        }
    }

    public void setContentDescription(int i, String str) {
        this.mContentDescriptions.put(i, str);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        ViewPager viewPager = this.mViewPager;
        if (viewPager != null) {
            scrollToTab(viewPager.getCurrentItem(), 0);
        }
    }

    protected void scrollToTab(int i, int i2) {
        View childAt;
        int childCount = this.mTabStrip.getChildCount();
        if (i < 0 || i >= childCount || (childAt = this.mTabStrip.getChildAt(i)) == null) {
            return;
        }
        int left = childAt.getLeft() + i2;
        if (i > 0 || i2 > 0) {
            left -= this.mTitleOffset;
        }
        scrollTo(left, 0);
    }

    private class InternalViewPagerListener implements ViewPager.OnPageChangeListener {
        private int mScrollState;

        private InternalViewPagerListener() {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrolled(int i, float f, int i2) {
            int childCount = SlidingTabLayout.this.mTabStrip.getChildCount();
            if (i < 0 || i >= childCount) {
                return;
            }
            SlidingTabLayout.this.mTabStrip.onViewPagerPageChanged(i, f);
            View childAt = SlidingTabLayout.this.mTabStrip.getChildAt(i);
            SlidingTabLayout.this.scrollToTab(i, childAt != null ? (int) (childAt.getWidth() * f) : 0);
            if (SlidingTabLayout.this.mViewPagerPageChangeListener != null) {
                SlidingTabLayout.this.mViewPagerPageChangeListener.onPageScrolled(i, f, i2);
            }
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrollStateChanged(int i) {
            this.mScrollState = i;
            if (SlidingTabLayout.this.mViewPagerPageChangeListener != null) {
                SlidingTabLayout.this.mViewPagerPageChangeListener.onPageScrollStateChanged(i);
            }
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageSelected(int i) {
            SlidingTabLayout slidingTabLayout;
            if (this.mScrollState == 0) {
                SlidingTabLayout.this.mTabStrip.onViewPagerPageChanged(i, 0.0f);
                SlidingTabLayout.this.scrollToTab(i, 0);
            }
            int i2 = 0;
            while (true) {
                int childCount = SlidingTabLayout.this.mTabStrip.getChildCount();
                slidingTabLayout = SlidingTabLayout.this;
                if (i2 >= childCount) {
                    break;
                }
                slidingTabLayout.mTabStrip.getChildAt(i2).setSelected(i == i2);
                i2++;
            }
            if (slidingTabLayout.mViewPagerPageChangeListener != null) {
                SlidingTabLayout.this.mViewPagerPageChangeListener.onPageSelected(i);
            }
        }
    }

    private class TabClickListener implements View.OnClickListener {
        private TabClickListener() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            for (int i = 0; i < SlidingTabLayout.this.mTabStrip.getChildCount(); i++) {
                if (view == SlidingTabLayout.this.mTabStrip.getChildAt(i)) {
                    SlidingTabLayout.this.mViewPager.setCurrentItem(i, false);
                    return;
                }
            }
        }
    }

    public SlidingTabStrip getTabStrip() {
        return this.mTabStrip;
    }
}
