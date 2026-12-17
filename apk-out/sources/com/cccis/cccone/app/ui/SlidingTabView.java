package com.cccis.cccone.app.ui;

import android.R;
import android.content.Context;
import android.graphics.drawable.BitmapDrawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.core.content.ContextCompat;
import androidx.viewpager.widget.ViewPager;
import com.cccis.framework.ui.android.ViewController;
import com.cccis.framework.ui.widget.SlidingTabLayout;
import com.cccis.framework.ui.widget.SlidingTabLayoutListener;
import java.util.Hashtable;

/* JADX INFO: loaded from: classes6.dex */
public abstract class SlidingTabView extends LinearLayout implements SlidingTabLayoutListener {
    protected SlidingTabViewControllerPagerAdapter<?> pagerAdapter;
    protected Hashtable<ViewController<?>, BitmapDrawable> tabIcons;

    protected void customizeTabs(SlidingTabLayout slidingTabLayout) {
    }

    public abstract SlidingTabLayout getSlidingTabLayout();

    public abstract ViewPager getViewPager();

    protected abstract void init(AttributeSet attributeSet, int i);

    public SlidingTabView(Context context) {
        super(context);
        this.tabIcons = new Hashtable<>();
        init(null, 0);
    }

    public SlidingTabView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.tabIcons = new Hashtable<>();
        init(attributeSet, 0);
    }

    public SlidingTabView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.tabIcons = new Hashtable<>();
        init(attributeSet, i);
    }

    @Override // com.cccis.framework.ui.widget.SlidingTabLayoutListener
    public void onPrepareTabView(View view, int i) {
        ImageView imageView = (ImageView) view.findViewById(R.id.icon);
        if (imageView != null) {
            imageView.setImageDrawable(this.tabIcons.get(this.pagerAdapter.getDatasource().get(i)));
        }
    }

    public void setTabIcons(Hashtable<ViewController<?>, BitmapDrawable> hashtable) {
        this.tabIcons.clear();
        this.tabIcons.putAll(hashtable);
    }

    public void setPagerAdapter(SlidingTabViewControllerPagerAdapter<?> slidingTabViewControllerPagerAdapter) {
        this.pagerAdapter = slidingTabViewControllerPagerAdapter;
        configureTabs();
    }

    private void configureTabs() {
        if (this.pagerAdapter == null) {
            throw new AssertionError("pagerAdapter cannot be null");
        }
        getViewPager().setAdapter(this.pagerAdapter);
        getSlidingTabLayout().setSlidingTabLayoutListener(this);
        getSlidingTabLayout().setCustomTabView(com.cccis.cccone.R.layout.tab_view, 0);
        getSlidingTabLayout().setCustomTabColorizer(new SlidingTabLayout.TabColorizer() { // from class: com.cccis.cccone.app.ui.SlidingTabView$$ExternalSyntheticLambda0
            @Override // com.cccis.framework.ui.widget.SlidingTabLayout.TabColorizer
            public final int getIndicatorColor(int i) {
                return this.f$0.lambda$configureTabs$0(i);
            }
        });
        customizeTabs(getSlidingTabLayout());
        getSlidingTabLayout().setViewPager(getViewPager());
        getSlidingTabLayout().setSelectedPage(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ int lambda$configureTabs$0(int i) {
        return ContextCompat.getColor(getContext(), com.cccis.cccone.R.color.tab_selected_tab_indicator_color);
    }
}
