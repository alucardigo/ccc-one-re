package com.cccis.cccone.views.home.workfileSearch;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.ListAdapter;
import com.cccis.cccone.app.preferences.IRFSharedPreferences;
import com.cccis.cccone.app.ui.viewControllers.ActivityViewController;
import com.cccis.cccone.constants.EventNames;
import com.cccis.cccone.databinding.RecentWorkfilesViewBinding;
import com.cccis.cccone.views.home.home_main.common.ExpandableCardArrowView;
import com.cccis.cccone.views.home.workfileSearch.viewModels.MruWorkfilesViewModel;
import com.cccis.cccone.views.home.workfileSearch.viewModels.WorkFileSearchItemViewModel;
import com.cccis.cccone.views.main.MainActivity;
import com.cccis.framework.core.android.imaging.BitmapProviderFactory;
import com.cccis.framework.ui.android.BaseActivity;
import com.cccis.framework.ui.android.INavigationController;
import com.google.android.gms.analytics.ecommerce.Promotion;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RecentWorkfilesViewController.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B7\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u000e\u0010\n\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u000b\u0012\u0006\u0010\f\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\b\u0010 \u001a\u00020!H\u0014J\u0010\u0010$\u001a\u00020!2\u0006\u0010\u0004\u001a\u00020%H\u0016J\u0010\u0010&\u001a\u00020!2\u0006\u0010\u0004\u001a\u00020%H\u0016J\b\u0010'\u001a\u00020!H\u0002J\b\u0010(\u001a\u00020!H\u0016J\u0016\u0010)\u001a\u00020!2\f\u0010*\u001a\b\u0012\u0004\u0012\u00020,0+H\u0002J\b\u0010-\u001a\u00020\u0013H\u0014J\u0016\u0010.\u001a\u00020!2\f\u0010/\u001a\b\u0012\u0004\u0012\u00020,0+H\u0002J\b\u00100\u001a\u00020!H\u0014J\u0016\u00101\u001a\u00020!2\f\u00102\u001a\b\u0012\u0004\u0012\u00020,0+H\u0016J\u0014\u00103\u001a\u00020!2\f\u00102\u001a\b\u0012\u0004\u0012\u00020,0+J\b\u00104\u001a\u00020!H\u0014J\u0012\u00106\u001a\u00020!2\b\u00107\u001a\u0004\u0018\u000108H\u0016J\u0010\u00109\u001a\u00020!2\u0006\u0010:\u001a\u000208H\u0016J\b\u0010;\u001a\u00020!H\u0016J\b\u0010<\u001a\u00020!H\u0016J\u0016\u0010=\u001a\u00020!2\f\u0010*\u001a\b\u0012\u0004\u0012\u00020,0+H\u0016R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u0012\u001a\u00020\u00138\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001e\u0010\u0018\u001a\u00020\u00198\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u000e\u0010\u001e\u001a\u00020\u001fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00105\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006>"}, d2 = {"Lcom/cccis/cccone/views/home/workfileSearch/RecentWorkfilesViewController;", "Lcom/cccis/cccone/views/home/workfileSearch/WorkFileSearchListViewController;", "Lcom/cccis/cccone/views/home/workfileSearch/viewModels/MruWorkfilesViewModel$Delegate;", "Lcom/cccis/cccone/views/home/home_main/common/ExpandableCardArrowView$Delegate;", "activity", "Lcom/cccis/framework/ui/android/BaseActivity;", Promotion.ACTION_VIEW, "Landroid/view/View;", "navigationController", "Lcom/cccis/framework/ui/android/INavigationController;", "parent", "Lcom/cccis/cccone/app/ui/viewControllers/ActivityViewController;", "hidePII", "", "<init>", "(Lcom/cccis/framework/ui/android/BaseActivity;Landroid/view/View;Lcom/cccis/framework/ui/android/INavigationController;Lcom/cccis/cccone/app/ui/viewControllers/ActivityViewController;Z)V", "binding", "Lcom/cccis/cccone/databinding/RecentWorkfilesViewBinding;", "mruWorkfilesViewModel", "Lcom/cccis/cccone/views/home/workfileSearch/viewModels/MruWorkfilesViewModel;", "getMruWorkfilesViewModel", "()Lcom/cccis/cccone/views/home/workfileSearch/viewModels/MruWorkfilesViewModel;", "setMruWorkfilesViewModel", "(Lcom/cccis/cccone/views/home/workfileSearch/viewModels/MruWorkfilesViewModel;)V", "preferences", "Lcom/cccis/cccone/app/preferences/IRFSharedPreferences;", "getPreferences", "()Lcom/cccis/cccone/app/preferences/IRFSharedPreferences;", "setPreferences", "(Lcom/cccis/cccone/app/preferences/IRFSharedPreferences;)V", "seeMoreView", "Lcom/cccis/cccone/views/home/home_main/common/ExpandableCardArrowView;", "run", "", "isSeeMoreExpandable", "isSeeMoreExpanded", "onActivityResumed", "Landroid/app/Activity;", "onActivityStopped", "persistExpandedState", "onExpandClicked", "configureSeeMoreView", FirebaseAnalytics.Param.ITEMS, "", "Lcom/cccis/cccone/views/home/workfileSearch/viewModels/WorkFileSearchItemViewModel;", "getViewModel", "configureItemData", "searchItems", "onWorkfileLaunched", "didUpdateSearchItems", "newItems", "updateItems", "onDispose", "restoreExpanded", "onRestoreInstanceState", "savedInstanceState", "Landroid/os/Bundle;", "onSaveInstanceState", "outBundle", "willUpdateSearchItems", "updateWasCanceled", "onSearchItemsUpdated", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class RecentWorkfilesViewController extends WorkFileSearchListViewController implements MruWorkfilesViewModel.Delegate, ExpandableCardArrowView.Delegate {
    public static final int $stable = 8;
    private final RecentWorkfilesViewBinding binding;
    private boolean isSeeMoreExpandable;
    private boolean isSeeMoreExpanded;

    @Inject
    public MruWorkfilesViewModel mruWorkfilesViewModel;

    @Inject
    public IRFSharedPreferences preferences;
    private boolean restoreExpanded;
    private final ExpandableCardArrowView seeMoreView;

    @Override // com.cccis.cccone.views.home.workfileSearch.WorkFileSearchListViewController
    public void onSearchItemsUpdated(List<? extends WorkFileSearchItemViewModel> items) {
        Intrinsics.checkNotNullParameter(items, "items");
    }

    @Override // com.cccis.cccone.views.home.workfileSearch.viewModels.MruWorkfilesViewModel.Delegate
    public void updateWasCanceled() {
    }

    @Override // com.cccis.cccone.views.home.workfileSearch.viewModels.MruWorkfilesViewModel.Delegate
    public void willUpdateSearchItems() {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecentWorkfilesViewController(BaseActivity activity, View view, INavigationController navigationController, ActivityViewController<?, ?> parent, boolean z) {
        super(activity, view, navigationController, parent, null, z);
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(navigationController, "navigationController");
        Intrinsics.checkNotNullParameter(parent, "parent");
        RecentWorkfilesViewBinding recentWorkfilesViewBindingBind = RecentWorkfilesViewBinding.bind(view);
        Intrinsics.checkNotNullExpressionValue(recentWorkfilesViewBindingBind, "bind(...)");
        this.binding = recentWorkfilesViewBindingBind;
        ExpandableCardArrowView seeMoreView = recentWorkfilesViewBindingBind.seeMoreView;
        Intrinsics.checkNotNullExpressionValue(seeMoreView, "seeMoreView");
        this.seeMoreView = seeMoreView;
    }

    public final MruWorkfilesViewModel getMruWorkfilesViewModel() {
        MruWorkfilesViewModel mruWorkfilesViewModel = this.mruWorkfilesViewModel;
        if (mruWorkfilesViewModel != null) {
            return mruWorkfilesViewModel;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mruWorkfilesViewModel");
        return null;
    }

    public final void setMruWorkfilesViewModel(MruWorkfilesViewModel mruWorkfilesViewModel) {
        Intrinsics.checkNotNullParameter(mruWorkfilesViewModel, "<set-?>");
        this.mruWorkfilesViewModel = mruWorkfilesViewModel;
    }

    public final IRFSharedPreferences getPreferences() {
        IRFSharedPreferences iRFSharedPreferences = this.preferences;
        if (iRFSharedPreferences != null) {
            return iRFSharedPreferences;
        }
        Intrinsics.throwUninitializedPropertyAccessException("preferences");
        return null;
    }

    public final void setPreferences(IRFSharedPreferences iRFSharedPreferences) {
        Intrinsics.checkNotNullParameter(iRFSharedPreferences, "<set-?>");
        this.preferences = iRFSharedPreferences;
    }

    @Override // com.cccis.cccone.views.home.workfileSearch.WorkFileSearchListViewController, com.cccis.framework.ui.android.ViewController
    protected void run() {
        this.textView = this.binding.textView;
        this.listView = this.binding.listView;
        getMruWorkfilesViewModel().setDelegate(this);
        ArrayList<WorkFileSearchItemViewModel> searchItems = getMruWorkfilesViewModel().getSearchItems();
        this.textView.setText(getMruWorkfilesViewModel().getSearchLabelText());
        Context context = this.context;
        Intrinsics.checkNotNullExpressionValue(context, "context");
        BitmapProviderFactory bitmapProviderFactory = this.bitmapProviderFactory;
        Intrinsics.checkNotNullExpressionValue(bitmapProviderFactory, "bitmapProviderFactory");
        ArrayList<WorkFileSearchItemViewModel> arrayList = searchItems;
        this.listAdapter = new WorkfileSearchItemsListAdapter(context, bitmapProviderFactory, arrayList);
        this.listView.setAdapter((ListAdapter) this.listAdapter);
        Bundle bundle = this.savedInstanceState;
        if (bundle != null) {
            this.restoreExpanded = bundle.getBoolean("recent_wf_expand_key", false);
            bundle.remove("recent_wf_expand_key");
        }
        if (getPreferences().isRecentWorkfilesExpanded()) {
            this.restoreExpanded = true;
            getPreferences().clearRecentWorkfilesExpanded();
        }
        configureItemData(arrayList);
        this.seeMoreView.setDelegate(this);
        configureSeeMoreView(arrayList);
    }

    @Override // com.cccis.cccone.app.ui.viewControllers.ActivityViewController, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        WorkfileSearchItemsListAdapter workfileSearchItemsListAdapter;
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (!(activity instanceof MainActivity) || (workfileSearchItemsListAdapter = this.listAdapter) == null) {
            return;
        }
        workfileSearchItemsListAdapter.notifyDataSetChanged();
    }

    @Override // com.cccis.cccone.app.ui.viewControllers.ActivityViewController, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (activity instanceof MainActivity) {
            persistExpandedState();
        }
    }

    private final void persistExpandedState() {
        if (this.isSeeMoreExpanded) {
            getPreferences().setRecentWorkfilesExpanded();
        }
    }

    @Override // com.cccis.cccone.views.home.home_main.common.ExpandableCardArrowView.Delegate
    public void onExpandClicked() {
        WorkfileSearchItemsListAdapter workfileSearchItemsListAdapter = this.listAdapter;
        if (workfileSearchItemsListAdapter != null) {
            ArrayList<WorkFileSearchItemViewModel> searchItems = getMruWorkfilesViewModel().getSearchItems();
            if (this.isSeeMoreExpandable) {
                Object syncRoot = workfileSearchItemsListAdapter.getSyncRoot();
                Intrinsics.checkNotNullExpressionValue(syncRoot, "getSyncRoot(...)");
                synchronized (syncRoot) {
                    if (this.isSeeMoreExpanded) {
                        List<WorkFileSearchItemViewModel> listSubList = searchItems.subList(0, 5);
                        Intrinsics.checkNotNullExpressionValue(listSubList, "subList(...)");
                        workfileSearchItemsListAdapter.updateItems(listSubList);
                        this.seeMoreView.collapse();
                    } else {
                        workfileSearchItemsListAdapter.updateItems(searchItems);
                        this.seeMoreView.expand();
                    }
                    Unit unit = Unit.INSTANCE;
                }
                this.isSeeMoreExpanded = !this.isSeeMoreExpanded;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void configureSeeMoreView(List<? extends WorkFileSearchItemViewModel> items) {
        WorkfileSearchItemsListAdapter workfileSearchItemsListAdapter = this.listAdapter;
        if (workfileSearchItemsListAdapter != 0) {
            Object syncRoot = workfileSearchItemsListAdapter.getSyncRoot();
            Intrinsics.checkNotNullExpressionValue(syncRoot, "getSyncRoot(...)");
            synchronized (syncRoot) {
                if (items.size() <= 5) {
                    this.isSeeMoreExpandable = false;
                    this.seeMoreView.configureInvisible();
                    workfileSearchItemsListAdapter.updateItems(items);
                } else if (this.restoreExpanded) {
                    this.restoreExpanded = false;
                    this.isSeeMoreExpandable = true;
                    this.isSeeMoreExpanded = true;
                    this.seeMoreView.configureVisible();
                    this.seeMoreView.expand();
                    workfileSearchItemsListAdapter.updateItems(items);
                } else if (this.isSeeMoreExpanded) {
                    this.isSeeMoreExpandable = true;
                    this.seeMoreView.configureVisible();
                    this.seeMoreView.expand();
                    workfileSearchItemsListAdapter.updateItems(items);
                } else {
                    this.isSeeMoreExpandable = true;
                    this.seeMoreView.configureVisible();
                    workfileSearchItemsListAdapter.updateItems(items.subList(0, 5));
                }
                Unit unit = Unit.INSTANCE;
            }
        }
    }

    @Override // com.cccis.cccone.views.home.workfileSearch.WorkFileSearchListViewController
    protected MruWorkfilesViewModel getViewModel() {
        return getMruWorkfilesViewModel();
    }

    private final void configureItemData(List<? extends WorkFileSearchItemViewModel> searchItems) {
        Iterator<T> it = searchItems.iterator();
        while (it.hasNext()) {
            ((WorkFileSearchItemViewModel) it.next()).type = WorkFileSearchItemViewModel.Type.RECENT_WORKFILES;
        }
    }

    @Override // com.cccis.cccone.views.home.workfileSearch.WorkFileSearchListViewController
    protected void onWorkfileLaunched() {
        this.analyticsService.mo11317trackEvent(EventNames.Categories.EVENT_CATEGORY_NAME_HOME, EventNames.EVENT_NAME_RECENT_WORKFILES_SELECTED, "");
    }

    @Override // com.cccis.cccone.views.home.workfileSearch.viewModels.MruWorkfilesViewModel.Delegate
    public void didUpdateSearchItems(List<? extends WorkFileSearchItemViewModel> newItems) {
        Intrinsics.checkNotNullParameter(newItems, "newItems");
        updateItems(newItems);
    }

    public final synchronized void updateItems(List<? extends WorkFileSearchItemViewModel> newItems) {
        Intrinsics.checkNotNullParameter(newItems, "newItems");
        WorkfileSearchItemsListAdapter workfileSearchItemsListAdapter = this.listAdapter;
        if (workfileSearchItemsListAdapter != null && workfileSearchItemsListAdapter.getIsAdapterValid() && workfileSearchItemsListAdapter.listDiffersFromCurrent(newItems)) {
            configureItemData(newItems);
            configureSeeMoreView(newItems);
            workfileSearchItemsListAdapter.notifyDataSetChanged();
        }
    }

    @Override // com.cccis.cccone.views.home.workfileSearch.WorkFileSearchListViewController, com.cccis.cccone.app.ui.viewControllers.ActivityViewController, com.cccis.framework.ui.android.ViewController
    protected void onDispose() {
        getMruWorkfilesViewModel().dispose();
        super.onDispose();
    }

    @Override // com.cccis.cccone.app.ui.viewControllers.ActivityViewController
    public void onRestoreInstanceState(Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);
        this.restoreExpanded = savedInstanceState != null ? savedInstanceState.getBoolean("recent_wf_expand_key") : false;
    }

    @Override // com.cccis.cccone.app.ui.viewControllers.ActivityViewController
    public void onSaveInstanceState(Bundle outBundle) {
        Intrinsics.checkNotNullParameter(outBundle, "outBundle");
        super.onSaveInstanceState(outBundle);
        outBundle.putBoolean("recent_wf_expand_key", this.isSeeMoreExpanded);
    }
}
