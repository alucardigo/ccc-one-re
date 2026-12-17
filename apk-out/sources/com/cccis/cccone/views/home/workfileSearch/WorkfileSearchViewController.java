package com.cccis.cccone.views.home.workfileSearch;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import androidx.lifecycle.ViewModel;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.cccis.cccone.R;
import com.cccis.cccone.app.ui.viewControllers.ActivityViewController;
import com.cccis.cccone.constants.ScreenNames;
import com.cccis.cccone.databinding.WorkfileSearchViewBinding;
import com.cccis.cccone.events.LocationChangedCompleted;
import com.cccis.cccone.views.home.home_main.quickSearch.QuickSearchItemViewModel;
import com.cccis.cccone.views.home.viewModels.HomeViewModel;
import com.cccis.cccone.views.home.workfileSearch.viewModels.IMRUItemUpdatedDelegate;
import com.cccis.cccone.views.home.workfileSearch.viewModels.WorkFileSearchItemViewModel;
import com.cccis.cccone.views.home.workfileSearch.viewModels.WorkfileSearchViewModel;
import com.cccis.cccone.views.main.navigation.RootNavigator;
import com.cccis.framework.core.android.async.BackgroundThreadExecutor;
import com.cccis.framework.core.android.async.CoroutineApplicationScope;
import com.cccis.framework.core.android.imaging.BitmapProviderFactory;
import com.cccis.framework.core.common.analytics.IAnalyticsService;
import com.cccis.framework.ui.android.BaseActivity;
import com.cccis.framework.ui.android.INavigationController;
import com.google.android.gms.analytics.ecommerce.Promotion;
import com.squareup.otto.Subscribe;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* JADX INFO: compiled from: WorkfileSearchViewController.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0093\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0004*\u0001>\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u00042\u00020\u00052\u00020\u0006BG\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u000e\u0010\u000f\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0001\u0012\u0006\u0010\u0010\u001a\u00020\u0011¢\u0006\u0004\b\u0012\u0010\u0013J\b\u0010*\u001a\u00020+H\u0014J\b\u0010,\u001a\u00020+H\u0016J\b\u0010-\u001a\u00020+H\u0016J\b\u0010.\u001a\u00020+H\u0016J\u0012\u0010/\u001a\u00020+2\b\u00100\u001a\u0004\u0018\u000101H\u0007J.\u00102\u001a\u00020+2\f\u0010\u000f\u001a\b\u0012\u0002\b\u0003\u0018\u0001032\u0006\u0010\b\u001a\u00020\u00032\u0006\u00104\u001a\u0002052\u0006\u00106\u001a\u000207H\u0016J\u0010\u00108\u001a\u00020+2\u0006\u0010\r\u001a\u000209H\u0002J\u0010\u0010:\u001a\u00020+2\u0006\u0010\r\u001a\u00020;H\u0002J\b\u0010<\u001a\u00020+H\u0016J\b\u0010@\u001a\u00020+H\u0014R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\r\u001a\u00020\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\u001e\u001a\u00020\u001f8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u001e\u0010$\u001a\u00020%8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\u0010\u0010=\u001a\u00020>X\u0082\u0004¢\u0006\u0004\n\u0002\u0010?¨\u0006A"}, d2 = {"Lcom/cccis/cccone/views/home/workfileSearch/WorkfileSearchViewController;", "Lcom/cccis/cccone/app/ui/viewControllers/ActivityViewController;", "Lcom/cccis/framework/ui/android/BaseActivity;", "Landroid/view/View;", "Lcom/cccis/cccone/views/home/workfileSearch/viewModels/WorkfileSearchViewModel$Delegate;", "Landroid/widget/AdapterView$OnItemClickListener;", "Lcom/cccis/cccone/views/home/workfileSearch/viewModels/IMRUItemUpdatedDelegate;", "activity", Promotion.ACTION_VIEW, "navigator", "Lcom/cccis/framework/ui/android/INavigationController;", "rootNavigator", "Lcom/cccis/cccone/views/main/navigation/RootNavigator;", "viewModel", "Lcom/cccis/cccone/views/home/workfileSearch/viewModels/WorkfileSearchViewModel;", "parent", "hidePII", "", "<init>", "(Lcom/cccis/framework/ui/android/BaseActivity;Landroid/view/View;Lcom/cccis/framework/ui/android/INavigationController;Lcom/cccis/cccone/views/main/navigation/RootNavigator;Lcom/cccis/cccone/views/home/workfileSearch/viewModels/WorkfileSearchViewModel;Lcom/cccis/cccone/app/ui/viewControllers/ActivityViewController;Z)V", "getViewModel", "()Lcom/cccis/cccone/views/home/workfileSearch/viewModels/WorkfileSearchViewModel;", "setViewModel", "(Lcom/cccis/cccone/views/home/workfileSearch/viewModels/WorkfileSearchViewModel;)V", "binding", "Lcom/cccis/cccone/databinding/WorkfileSearchViewBinding;", "listAdapter", "Lcom/cccis/cccone/views/home/workfileSearch/WorkFileSearchListAdapter;", "searchListViewController", "Lcom/cccis/cccone/views/home/workfileSearch/WorkFileSearchListViewController;", "bitmapProviderFactory", "Lcom/cccis/framework/core/android/imaging/BitmapProviderFactory;", "getBitmapProviderFactory", "()Lcom/cccis/framework/core/android/imaging/BitmapProviderFactory;", "setBitmapProviderFactory", "(Lcom/cccis/framework/core/android/imaging/BitmapProviderFactory;)V", "homeViewModel", "Lcom/cccis/cccone/views/home/viewModels/HomeViewModel;", "getHomeViewModel", "()Lcom/cccis/cccone/views/home/viewModels/HomeViewModel;", "setHomeViewModel", "(Lcom/cccis/cccone/views/home/viewModels/HomeViewModel;)V", "run", "", "willUpdateData", "updateWasCancelled", "didUpdateData", "onLocationChangedCompleted", "event", "Lcom/cccis/cccone/events/LocationChangedCompleted;", "onItemClick", "Landroid/widget/AdapterView;", "position", "", "id", "", "onWorkfileSearchItemSelected", "Lcom/cccis/cccone/views/home/workfileSearch/viewModels/WorkFileSearchItemViewModel;", "onQuickSearchItemSelected", "Lcom/cccis/cccone/views/home/home_main/quickSearch/QuickSearchItemViewModel;", "onItemsUpdated", "keyboardDelegate", "com/cccis/cccone/views/home/workfileSearch/WorkfileSearchViewController$keyboardDelegate$1", "Lcom/cccis/cccone/views/home/workfileSearch/WorkfileSearchViewController$keyboardDelegate$1;", "onDispose", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class WorkfileSearchViewController extends ActivityViewController<BaseActivity, View> implements WorkfileSearchViewModel.Delegate, AdapterView.OnItemClickListener, IMRUItemUpdatedDelegate {
    public static final int $stable = 8;
    private final WorkfileSearchViewBinding binding;

    @Inject
    public BitmapProviderFactory bitmapProviderFactory;
    private final boolean hidePII;

    @Inject
    public HomeViewModel homeViewModel;
    private final WorkfileSearchViewController$keyboardDelegate$1 keyboardDelegate;
    private WorkFileSearchListAdapter listAdapter;
    private final RootNavigator rootNavigator;
    private WorkFileSearchListViewController searchListViewController;
    private WorkfileSearchViewModel viewModel;

    @Override // com.cccis.cccone.views.home.workfileSearch.viewModels.WorkfileSearchViewModel.Delegate
    public void updateWasCancelled() {
    }

    @Override // com.cccis.cccone.views.home.workfileSearch.viewModels.WorkfileSearchViewModel.Delegate
    public void willUpdateData() {
    }

    public final WorkfileSearchViewModel getViewModel() {
        return this.viewModel;
    }

    public final void setViewModel(WorkfileSearchViewModel workfileSearchViewModel) {
        Intrinsics.checkNotNullParameter(workfileSearchViewModel, "<set-?>");
        this.viewModel = workfileSearchViewModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r3v2, types: [com.cccis.cccone.views.home.workfileSearch.WorkfileSearchViewController$keyboardDelegate$1] */
    public WorkfileSearchViewController(final BaseActivity activity, View view, INavigationController navigator, RootNavigator rootNavigator, WorkfileSearchViewModel viewModel, ActivityViewController<?, ?> parent, boolean z) {
        super(activity, view, navigator, parent);
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(navigator, "navigator");
        Intrinsics.checkNotNullParameter(rootNavigator, "rootNavigator");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(parent, "parent");
        this.rootNavigator = rootNavigator;
        this.viewModel = viewModel;
        this.hidePII = z;
        WorkfileSearchViewBinding workfileSearchViewBindingBind = WorkfileSearchViewBinding.bind(view);
        Intrinsics.checkNotNullExpressionValue(workfileSearchViewBindingBind, "bind(...)");
        this.binding = workfileSearchViewBindingBind;
        this.keyboardDelegate = new KeyboardDelegate() { // from class: com.cccis.cccone.views.home.workfileSearch.WorkfileSearchViewController$keyboardDelegate$1
            @Override // com.cccis.cccone.views.home.workfileSearch.KeyboardDelegate
            public void hideKeyboard() {
                BuildersKt__Builders_commonKt.launch$default(activity, null, null, new WorkfileSearchViewController$keyboardDelegate$1$hideKeyboard$1(this, null), 3, null);
            }
        };
    }

    public final BitmapProviderFactory getBitmapProviderFactory() {
        BitmapProviderFactory bitmapProviderFactory = this.bitmapProviderFactory;
        if (bitmapProviderFactory != null) {
            return bitmapProviderFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("bitmapProviderFactory");
        return null;
    }

    public final void setBitmapProviderFactory(BitmapProviderFactory bitmapProviderFactory) {
        Intrinsics.checkNotNullParameter(bitmapProviderFactory, "<set-?>");
        this.bitmapProviderFactory = bitmapProviderFactory;
    }

    public final HomeViewModel getHomeViewModel() {
        HomeViewModel homeViewModel = this.homeViewModel;
        if (homeViewModel != null) {
            return homeViewModel;
        }
        Intrinsics.throwUninitializedPropertyAccessException("homeViewModel");
        return null;
    }

    public final void setHomeViewModel(HomeViewModel homeViewModel) {
        Intrinsics.checkNotNullParameter(homeViewModel, "<set-?>");
        this.homeViewModel = homeViewModel;
    }

    @Override // com.cccis.framework.ui.android.ViewController
    protected void run() throws Exception {
        setScreenName(ScreenNames.SCREEN_NAME_SEARCH_RESULTS);
        this.viewModel.setDelegate(this);
        this.viewModel.getSavedSearchesVM().setItemsUpdatedDelegate(this);
        this.viewModel.getSavedSearchesVM().setDelegate(getHomeViewModel());
        this.binding.swipeRefreshLayout.setColorSchemeResources(R.color.primaryBlue, R.color.primaryBlue, R.color.primaryBlue);
        this.binding.swipeRefreshLayout.setOnRefreshListener(new SwipeRefreshLayout.OnRefreshListener() { // from class: com.cccis.cccone.views.home.workfileSearch.WorkfileSearchViewController$$ExternalSyntheticLambda0
            @Override // androidx.swiperefreshlayout.widget.SwipeRefreshLayout.OnRefreshListener
            public final void onRefresh() {
                BuildersKt__Builders_commonKt.launch$default(CoroutineApplicationScope.INSTANCE.getUiThreadScope(), null, null, new WorkfileSearchViewController$run$1$1(this.f$0, null), 3, null);
            }
        });
    }

    @Override // com.cccis.cccone.views.home.workfileSearch.viewModels.WorkfileSearchViewModel.Delegate
    public void didUpdateData() {
        WorkFileSearchListAdapter workFileSearchListAdapter = this.listAdapter;
        if (workFileSearchListAdapter == null) {
            Context context = this.context;
            Intrinsics.checkNotNullExpressionValue(context, "context");
            IAnalyticsService analyticsService = this.analyticsService;
            Intrinsics.checkNotNullExpressionValue(analyticsService, "analyticsService");
            this.listAdapter = new WorkFileSearchListAdapter(context, analyticsService, this.rootNavigator, this.keyboardDelegate, this.viewModel, getBitmapProviderFactory(), this.viewModel.getFlatSearchResultViewModels());
            this.binding.listView.setAdapter((ListAdapter) this.listAdapter);
            this.binding.listView.setOnItemClickListener(this);
            return;
        }
        Intrinsics.checkNotNull(workFileSearchListAdapter);
        workFileSearchListAdapter.updateItems(this.viewModel.getFlatSearchResultViewModels());
    }

    @Subscribe
    public final void onLocationChangedCompleted(LocationChangedCompleted event) {
        BackgroundThreadExecutor.executeAsync(new Runnable() { // from class: com.cccis.cccone.views.home.workfileSearch.WorkfileSearchViewController$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.viewModel.refreshAsync();
            }
        });
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
        Intrinsics.checkNotNullParameter(view, "view");
        WorkFileSearchListAdapter workFileSearchListAdapter = this.listAdapter;
        Intrinsics.checkNotNull(workFileSearchListAdapter);
        ViewModel item = workFileSearchListAdapter.getItem(position);
        if (item instanceof QuickSearchItemViewModel) {
            onQuickSearchItemSelected((QuickSearchItemViewModel) item);
        } else if (item instanceof WorkFileSearchItemViewModel) {
            onWorkfileSearchItemSelected((WorkFileSearchItemViewModel) item);
        }
    }

    private final void onWorkfileSearchItemSelected(WorkFileSearchItemViewModel viewModel) {
        if (this.searchListViewController == null) {
            BaseActivity baseActivity = (BaseActivity) this.activity;
            LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.activity);
            int i = R.layout.workfile_search_result_list_view;
            TView tview = this.view;
            Intrinsics.checkNotNull(tview, "null cannot be cast to non-null type android.view.ViewGroup");
            WorkFileSearchListViewController workFileSearchListViewControllerCreate = WorkFileSearchListViewController.create(baseActivity, layoutInflaterFrom.inflate(i, (ViewGroup) tview, false), requireNavigator(), this, this.viewModel.getWorkFileSearchListVM(), this.hidePII);
            this.searchListViewController = workFileSearchListViewControllerCreate;
            Intrinsics.checkNotNull(workFileSearchListViewControllerCreate);
            workFileSearchListViewControllerCreate.execute(this.savedInstanceState);
            WorkFileSearchListViewController workFileSearchListViewController = this.searchListViewController;
            Intrinsics.checkNotNull(workFileSearchListViewController);
            addViewController(workFileSearchListViewController);
        }
        WorkFileSearchListViewController workFileSearchListViewController2 = this.searchListViewController;
        Intrinsics.checkNotNull(workFileSearchListViewController2);
        workFileSearchListViewController2.onWorkfileSearchItemSelected(viewModel);
    }

    private final void onQuickSearchItemSelected(QuickSearchItemViewModel viewModel) {
        this.keyboardManager.hideKeyboard();
        TView tview = this.view;
        Intrinsics.checkNotNull(tview);
        tview.requestFocus();
        this.viewModel.getSavedSearchesVM().onItemSelected(viewModel);
    }

    @Override // com.cccis.cccone.views.home.workfileSearch.viewModels.IMRUItemUpdatedDelegate
    public void onItemsUpdated() {
        didUpdateData();
    }

    @Override // com.cccis.cccone.app.ui.viewControllers.ActivityViewController, com.cccis.framework.ui.android.ViewController
    protected void onDispose() {
        WorkFileSearchListAdapter workFileSearchListAdapter = this.listAdapter;
        if (workFileSearchListAdapter != null) {
            Intrinsics.checkNotNull(workFileSearchListAdapter);
            workFileSearchListAdapter.dispose();
        }
        super.onDispose();
    }
}
