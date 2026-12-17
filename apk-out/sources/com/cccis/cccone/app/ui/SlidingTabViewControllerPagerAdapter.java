package com.cccis.cccone.app.ui;

import android.view.View;
import android.view.ViewGroup;
import androidx.viewpager.widget.PagerAdapter;
import com.cccis.cccone.app.ui.viewControllers.ActivityViewController;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class SlidingTabViewControllerPagerAdapter<T extends ActivityViewController<?, ? extends View>> extends PagerAdapter {
    private List<T> datasource;

    public SlidingTabViewControllerPagerAdapter(List<T> list) {
        this.datasource = list;
    }

    public void setDatasource(List<T> list) {
        this.datasource = list;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public Object instantiateItem(ViewGroup viewGroup, int i) {
        View view = this.datasource.get(i).getView();
        viewGroup.addView(view);
        return view;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public int getCount() {
        return this.datasource.size();
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public boolean isViewFromObject(View view, Object obj) {
        return view == ((View) obj);
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public CharSequence getPageTitle(int i) {
        return this.datasource.get(i).getTitle();
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public void destroyItem(ViewGroup viewGroup, int i, Object obj) {
        viewGroup.removeView((View) obj);
    }

    public List<T> getDatasource() {
        return this.datasource;
    }
}
