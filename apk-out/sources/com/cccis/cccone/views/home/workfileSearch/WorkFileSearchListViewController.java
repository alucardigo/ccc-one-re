package com.cccis.cccone.views.home.workfileSearch;

import android.view.View;
import android.view.ViewParent;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import com.cccis.cccone.app.ui.viewControllers.ActivityViewController;
import com.cccis.cccone.constants.EventNames;
import com.cccis.cccone.databinding.WorkfileSearchResultListViewBinding;
import com.cccis.cccone.modules.workfile.WorkfilePerfTracer;
import com.cccis.cccone.p002domainobjects.WorkFile;
import com.cccis.cccone.views.home.home_main.quickSearch.QuickSearchType;
import com.cccis.cccone.views.home.workfileSearch.domainObjects.OpenWorkfileSource;
import com.cccis.cccone.views.home.workfileSearch.events.SearchItemsUpdatedEvent;
import com.cccis.cccone.views.home.workfileSearch.viewModels.MruWorkfilesViewModel;
import com.cccis.cccone.views.home.workfileSearch.viewModels.WorkFileSearchItemViewModel;
import com.cccis.cccone.views.home.workfileSearch.viewModels.WorkFileSearchListViewModel;
import com.cccis.cccone.views.workFile.WorkfileLoadingViewController;
import com.cccis.cccone.views.workFile.viewModels.WorkfileDisplayInfo;
import com.cccis.framework.core.android.imaging.BitmapProviderFactory;
import com.cccis.framework.core.android.objectModel.IDisposable;
import com.cccis.framework.core.android.tools.ContractUtils;
import com.cccis.framework.core.common.api.Tracer;
import com.cccis.framework.core.common.exceptions.CCCException;
import com.cccis.framework.core.common.objectmodel.Action1;
import com.cccis.framework.ui.android.BaseActivity;
import com.cccis.framework.ui.android.INavigationController;
import com.squareup.otto.Subscribe;
import java.util.List;
import javax.inject.Inject;

/* JADX INFO: loaded from: classes6.dex */
public class WorkFileSearchListViewController extends ActivityViewController<BaseActivity, View> implements AdapterView.OnItemClickListener {
    private final Analytics analytics;

    @Inject
    BitmapProviderFactory bitmapProviderFactory;
    private final boolean hidePII;
    WorkfileSearchItemsListAdapter listAdapter;
    protected ListView listView;
    protected TextView textView;
    private final WorkFileSearchListViewModel viewModel;

    @Inject
    WorkfilePerfTracer workfilePerfTracer;

    public static WorkFileSearchListViewController create(BaseActivity baseActivity, View view, INavigationController iNavigationController, ActivityViewController activityViewController, WorkFileSearchListViewModel workFileSearchListViewModel, boolean z) {
        return new WorkFileSearchListViewController(baseActivity, view, iNavigationController, activityViewController, workFileSearchListViewModel, z);
    }

    protected WorkFileSearchListViewController(BaseActivity baseActivity, View view, INavigationController iNavigationController, ActivityViewController activityViewController, WorkFileSearchListViewModel workFileSearchListViewModel, boolean z) {
        super(baseActivity, view, iNavigationController, activityViewController);
        this.analytics = new Analytics();
        this.viewModel = workFileSearchListViewModel;
        this.hidePII = z;
    }

    @Override // com.cccis.framework.ui.android.ViewController
    protected void run() throws Exception {
        WorkfileSearchResultListViewBinding workfileSearchResultListViewBindingBind = WorkfileSearchResultListViewBinding.bind(this.view);
        this.textView = workfileSearchResultListViewBindingBind.textView;
        this.listView = workfileSearchResultListViewBindingBind.listView;
        this.textView.setText(getViewModel().getSearchLabelText());
        WorkfileSearchItemsListAdapter workfileSearchItemsListAdapter = new WorkfileSearchItemsListAdapter(getContext(), this.bitmapProviderFactory, getViewModel().getSearchItems());
        this.listAdapter = workfileSearchItemsListAdapter;
        this.listView.setAdapter((ListAdapter) workfileSearchItemsListAdapter);
    }

    @Override // com.cccis.cccone.app.ui.viewControllers.ActivityViewController, com.cccis.framework.ui.android.ViewController
    protected void onActivated() {
        super.onActivated();
        this.listView.setOnItemClickListener(this);
    }

    protected MruWorkfilesViewModel getViewModel() {
        return (MruWorkfilesViewModel) ContractUtils.requireNotNull(this.viewModel);
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
        WorkfileSearchItemsListAdapter workfileSearchItemsListAdapter = this.listAdapter;
        if (workfileSearchItemsListAdapter != null) {
            if (i >= workfileSearchItemsListAdapter.getCount()) {
                Tracer.traceError(new CCCException("WorkfileSearchListAdapter out of sync"), "WorkfileSearchListAdapter out of sync: onItemClick", new Object[0]);
                this.appDialog.displayAlertBar("Selected item is invalid.  Refresh search results and try again.");
            } else {
                onWorkfileSearchItemSelected(this.listAdapter.getItem(i));
            }
        }
    }

    public void onWorkfileSearchItemSelected(WorkFileSearchItemViewModel workFileSearchItemViewModel) {
        if (workFileSearchItemViewModel.isSelectable()) {
            this.workfilePerfTracer.start(workFileSearchItemViewModel.searchResult.getId());
            this.listView.setOnItemClickListener(null);
            getViewModel().onItemSelected(workFileSearchItemViewModel);
            launchWorkfile(workFileSearchItemViewModel);
        }
    }

    @Subscribe
    public void onSearchItemsUpdatedEvent(SearchItemsUpdatedEvent searchItemsUpdatedEvent) {
        onSearchItemsUpdated(searchItemsUpdatedEvent.items);
    }

    public void onSearchItemsUpdated(List<WorkFileSearchItemViewModel> list) {
        WorkfileSearchItemsListAdapter workfileSearchItemsListAdapter = this.listAdapter;
        if (workfileSearchItemsListAdapter != null) {
            workfileSearchItemsListAdapter.updateItems(list);
        }
    }

    private void launchWorkfile(WorkFileSearchItemViewModel workFileSearchItemViewModel) {
        Tracer.traceInfo("Launching workfile from %s...[isDisposed = %b]", this.simpleClassName, Boolean.valueOf(this.isDisposed));
        if (this.isDisposed) {
            return;
        }
        INavigationController iNavigationController = (INavigationController) ContractUtils.requireNotNull(getNavigator());
        WorkfileLoadingViewController workfileLoadingViewControllerCreate = WorkfileLoadingViewController.INSTANCE.create(new WorkfileDisplayInfo(workFileSearchItemViewModel), (BaseActivity) this.activity, iNavigationController, this, this.hidePII);
        workfileLoadingViewControllerCreate.setShouldDisposeUponHide(true);
        workfileLoadingViewControllerCreate.setWorkfileLaunchedCallback(new Action1() { // from class: com.cccis.cccone.views.home.workfileSearch.WorkFileSearchListViewController$$ExternalSyntheticLambda0
            @Override // com.cccis.framework.core.common.objectmodel.Action1
            public final void invoke(Object obj) {
                this.f$0.lambda$launchWorkfile$0((WorkFile) obj);
            }
        });
        iNavigationController.showViewController(workfileLoadingViewControllerCreate, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$launchWorkfile$0(WorkFile workFile) {
        onWorkfileLaunched();
        onWorkfileLaunchedInternal();
    }

    private void onWorkfileLaunchedInternal() {
        this.analyticsService.mo11317trackEvent("Workfile", EventNames.EVENT_NAME_WORKFILE_LAUNCHED, this.analytics.getOpenWorkfileSource().toString());
    }

    protected void onWorkfileLaunched() {
        this.analyticsService.mo11317trackEvent(EventNames.Categories.EVENT_CATEGORY_NAME_SEARCH, EventNames.EVENT_NAME_SEARCH_RECENT_WORKFILES_SELECTED, "");
    }

    @Override // com.cccis.cccone.app.ui.viewControllers.ActivityViewController, com.cccis.framework.ui.android.ViewController
    protected void onDispose() {
        ViewParent viewParent = this.listView;
        if (viewParent instanceof IDisposable) {
            ((IDisposable) viewParent).dispose();
        }
        this.listView.setOnItemClickListener(null);
        WorkfileSearchItemsListAdapter workfileSearchItemsListAdapter = this.listAdapter;
        if (workfileSearchItemsListAdapter != null) {
            workfileSearchItemsListAdapter.dispose();
            this.listAdapter = null;
        }
        super.onDispose();
    }

    class Analytics {
        Analytics() {
        }

        OpenWorkfileSource getOpenWorkfileSource() {
            QuickSearchType quickSearchTypeFromString;
            if (WorkFileSearchListViewController.this.getViewModel() instanceof WorkFileSearchListViewModel) {
                if (WorkFileSearchListViewController.this.viewModel != null && (quickSearchTypeFromString = QuickSearchType.fromString(WorkFileSearchListViewController.this.viewModel.getSearchText())) != null) {
                    return OpenWorkfileSource.fromQuickSearchType(quickSearchTypeFromString);
                }
                return OpenWorkfileSource.WorkfileSearch;
            }
            return OpenWorkfileSource.RecentWorkfiles;
        }
    }
}
