package com.cccis.cccone.views.home.home_main.quickSearch;

import android.app.Activity;
import android.graphics.Bitmap;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListAdapter;
import android.widget.ListView;
import com.cccis.cccone.app.ui.viewControllers.ActivityViewController;
import com.cccis.cccone.databinding.QuickSearchViewBinding;
import com.cccis.framework.ui.android.ListDataSource;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public abstract class QuickSearchViewControllerBase extends ActivityViewController<Activity, View> {
    protected final QuickSearchViewBinding binding;
    protected QuickSearchListAdapter listAdapter;

    protected abstract QuickSearchViewModel getViewModel();

    public ListView getListView() {
        return this.binding.listView;
    }

    public View getHeader() {
        return this.binding.quickSearchHeader;
    }

    public QuickSearchViewControllerBase(Activity activity, View view, ActivityViewController activityViewController) {
        super(activity, view, activityViewController);
        this.binding = QuickSearchViewBinding.bind(view);
    }

    @Override // com.cccis.framework.ui.android.ViewController
    protected void run() throws Exception {
        this.listAdapter = new QuickSearchListAdapter(getViewModel().getItems(), null);
        this.binding.listView.setAdapter((ListAdapter) this.listAdapter);
    }

    @Override // com.cccis.framework.ui.android.ViewController, com.cccis.framework.core.android.objectModel.IDisposable
    public void dispose() {
        if (this.binding.listView != null) {
            this.binding.listView.dispose();
        }
        QuickSearchListAdapter quickSearchListAdapter = this.listAdapter;
        if (quickSearchListAdapter != null) {
            quickSearchListAdapter.dispose();
        }
        super.dispose();
    }

    public class QuickSearchListAdapter extends ListDataSource<QuickSearchItemViewModel> {
        final Bitmap icon;

        public QuickSearchListAdapter(List<QuickSearchItemViewModel> list, Bitmap bitmap) {
            super(list);
            this.icon = bitmap;
        }

        @Override // com.cccis.framework.ui.android.ListDataSource, android.widget.Adapter
        public View getView(int i, View view, ViewGroup viewGroup) {
            QuickSearchItemView quickSearchItemViewCreate = QuickSearchItemView.create(QuickSearchViewControllerBase.this.context, view, requireItem(i));
            if (this.icon != null) {
                quickSearchItemViewCreate.getImage().setImageBitmap(this.icon);
                return quickSearchItemViewCreate;
            }
            quickSearchItemViewCreate.getImage().setVisibility(8);
            return quickSearchItemViewCreate;
        }
    }
}
