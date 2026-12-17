package com.cccis.cccone.views.home.workfileSearch.viewModels;

import android.text.TextUtils;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.lifecycle.ViewModel;
import com.cccis.cccone.app.AppViewModel;
import com.cccis.cccone.app.ui.IRefreshableContent;
import com.cccis.cccone.views.home.home_main.quickSearch.QuickSearchItemViewModel;
import com.cccis.cccone.views.home.home_main.quickSearch.QuickSearchViewModel;
import com.cccis.cccone.views.home.home_main.quickSearch.SavedSearchesViewModel;
import com.cccis.cccone.views.home.viewModels.TileLayoutViewModelBase;
import com.cccis.cccone.views.home.viewModels.TileViewModel;
import com.cccis.framework.core.android.objectModel.IDisposable;
import com.cccis.framework.core.common.api.Tracer;
import com.cccis.framework.core.common.collections.CollectionUtil;
import com.cccis.framework.core.common.collections.Predicate;
import com.cccis.framework.core.common.dataTypes.ITreeNode;
import com.cccis.framework.core.common.objectmodel.Function1;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.lang.ref.SoftReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: WorkileSearchViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0092\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u0000 F2\u00020\u00012\u00020\u00022\u00020\u0003:\u0002EFB9\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\u0006\u00101\u001a\u000202J\u0012\u00103\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u0003040.H\u0016J\u0010\u00105\u001a\u0002022\u0006\u00106\u001a\u000207H\u0016J\b\u00108\u001a\u000202H\u0016J\b\u00109\u001a\u000202H\u0016J\u0016\u0010:\u001a\u0002022\f\u0010;\u001a\b\u0012\u0004\u0012\u00020<0.H\u0016J\u0010\u0010=\u001a\u0002022\b\u0010\u001c\u001a\u0004\u0018\u00010\u0002J\u0010\u0010>\u001a\u0002022\b\u0010\u001c\u001a\u0004\u0018\u00010\u001eJ\u0016\u0010?\u001a\u0002022\u0006\u0010@\u001a\u00020!2\u0006\u0010A\u001a\u00020\u0019J\b\u0010B\u001a\u000202H\u0002J\b\u0010C\u001a\u000202H\u0002J\u0006\u0010D\u001a\u000202R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0018\u001a\u00020\u0019¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0018\u0010\u001c\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u001e\u0018\u00010\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u0018\u0010\u001f\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0018\u00010\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020!X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\"\u001a\b\u0012\u0004\u0012\u00020!0#X\u0082\u000e¢\u0006\u0002\n\u0000R\u0017\u0010$\u001a\b\u0012\u0004\u0012\u00020!0%¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0017\u0010(\u001a\b\u0012\u0004\u0012\u00020*0)¢\u0006\b\n\u0000\u001a\u0004\b+\u0010,R\u001a\u0010-\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020*0.0#X\u0082\u000e¢\u0006\u0002\n\u0000R\u001d\u0010/\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020*0.0%¢\u0006\b\n\u0000\u001a\u0004\b0\u0010'¨\u0006G"}, d2 = {"Lcom/cccis/cccone/views/home/workfileSearch/viewModels/WorkfileSearchViewModel;", "Lcom/cccis/cccone/views/home/viewModels/TileLayoutViewModelBase;", "Lcom/cccis/cccone/views/home/home_main/quickSearch/QuickSearchViewModel$Delegate;", "Lcom/cccis/cccone/views/home/workfileSearch/viewModels/MruWorkfilesViewModel$Delegate;", "appViewModel", "Lcom/cccis/cccone/app/AppViewModel;", "workFileSearchListVM", "Lcom/cccis/cccone/views/home/workfileSearch/viewModels/WorkFileSearchListViewModel;", "savedSearchesVM", "Lcom/cccis/cccone/views/home/home_main/quickSearch/SavedSearchesViewModel;", "tipVM", "Lcom/cccis/cccone/views/home/workfileSearch/viewModels/TipTileViewModel;", "createWorkfileVM", "Lcom/cccis/cccone/views/home/workfileSearch/viewModels/CreateWorkfileViewModel;", "noSearchResultsFoundVM", "Lcom/cccis/cccone/views/home/workfileSearch/viewModels/NoSearchResultsFoundViewModel;", "<init>", "(Lcom/cccis/cccone/app/AppViewModel;Lcom/cccis/cccone/views/home/workfileSearch/viewModels/WorkFileSearchListViewModel;Lcom/cccis/cccone/views/home/home_main/quickSearch/SavedSearchesViewModel;Lcom/cccis/cccone/views/home/workfileSearch/viewModels/TipTileViewModel;Lcom/cccis/cccone/views/home/workfileSearch/viewModels/CreateWorkfileViewModel;Lcom/cccis/cccone/views/home/workfileSearch/viewModels/NoSearchResultsFoundViewModel;)V", "getAppViewModel", "()Lcom/cccis/cccone/app/AppViewModel;", "getWorkFileSearchListVM", "()Lcom/cccis/cccone/views/home/workfileSearch/viewModels/WorkFileSearchListViewModel;", "getSavedSearchesVM", "()Lcom/cccis/cccone/views/home/home_main/quickSearch/SavedSearchesViewModel;", "canCreateWorkfile", "", "getCanCreateWorkfile", "()Z", "delegate", "Ljava/lang/ref/SoftReference;", "Lcom/cccis/cccone/views/home/workfileSearch/viewModels/WorkfileSearchViewModel$Delegate;", "quickSearchDelegate", "searchText", "", "_searchTextFlow", "Lkotlinx/coroutines/flow/MutableStateFlow;", "searchTextFlow", "Lkotlinx/coroutines/flow/StateFlow;", "getSearchTextFlow", "()Lkotlinx/coroutines/flow/StateFlow;", "flatSearchResultViewModels", "Landroidx/compose/runtime/snapshots/SnapshotStateList;", "Landroidx/lifecycle/ViewModel;", "getFlatSearchResultViewModels", "()Landroidx/compose/runtime/snapshots/SnapshotStateList;", "_searchResultFlow", "", "searchResultFlow", "getSearchResultFlow", "reset", "", "getRefreshableContentList", "Lcom/cccis/cccone/app/ui/IRefreshableContent;", "onQuickSearchItemSelected", "item", "Lcom/cccis/cccone/views/home/home_main/quickSearch/QuickSearchItemViewModel;", "willUpdateSearchItems", "updateWasCanceled", "didUpdateSearchItems", FirebaseAnalytics.Param.ITEMS, "Lcom/cccis/cccone/views/home/workfileSearch/viewModels/WorkFileSearchItemViewModel;", "setQuickSearchDelegate", "setDelegate", "updateSearchCriteria", "searchCriteria", "shouldDelay", "updateModels", "updateFlatModels", "refreshAsync", "Delegate", "Companion", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class WorkfileSearchViewModel extends TileLayoutViewModelBase implements QuickSearchViewModel.Delegate, MruWorkfilesViewModel.Delegate {
    private MutableStateFlow<List<ViewModel>> _searchResultFlow;
    private MutableStateFlow<String> _searchTextFlow;
    private final AppViewModel appViewModel;
    private final boolean canCreateWorkfile;
    private final CreateWorkfileViewModel createWorkfileVM;
    private SoftReference<Delegate> delegate;
    private final SnapshotStateList<ViewModel> flatSearchResultViewModels;
    private final NoSearchResultsFoundViewModel noSearchResultsFoundVM;
    private SoftReference<QuickSearchViewModel.Delegate> quickSearchDelegate;
    private final SavedSearchesViewModel savedSearchesVM;
    private final StateFlow<List<ViewModel>> searchResultFlow;
    private String searchText;
    private final StateFlow<String> searchTextFlow;
    private final TipTileViewModel tipVM;
    private final WorkFileSearchListViewModel workFileSearchListVM;
    public static final int $stable = 8;
    private static final WorkFileSearchListFooterViewModel workFileSearchListFooterViewModel = new WorkFileSearchListFooterViewModel();

    /* JADX INFO: compiled from: WorkileSearchViewModel.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\b\u0010\u0005\u001a\u00020\u0003H&¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/views/home/workfileSearch/viewModels/WorkfileSearchViewModel$Delegate;", "", "willUpdateData", "", "updateWasCancelled", "didUpdateData", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public interface Delegate {
        void didUpdateData();

        void updateWasCancelled();

        void willUpdateData();
    }

    static final WorkFileSearchListViewModel getRefreshableContentList$lambda$0(WorkFileSearchListViewModel workFileSearchListViewModel) {
        return workFileSearchListViewModel;
    }

    @Inject
    public WorkfileSearchViewModel(AppViewModel appViewModel, WorkFileSearchListViewModel workFileSearchListVM, SavedSearchesViewModel savedSearchesVM, TipTileViewModel tipVM, CreateWorkfileViewModel createWorkfileVM, NoSearchResultsFoundViewModel noSearchResultsFoundVM) {
        Intrinsics.checkNotNullParameter(appViewModel, "appViewModel");
        Intrinsics.checkNotNullParameter(workFileSearchListVM, "workFileSearchListVM");
        Intrinsics.checkNotNullParameter(savedSearchesVM, "savedSearchesVM");
        Intrinsics.checkNotNullParameter(tipVM, "tipVM");
        Intrinsics.checkNotNullParameter(createWorkfileVM, "createWorkfileVM");
        Intrinsics.checkNotNullParameter(noSearchResultsFoundVM, "noSearchResultsFoundVM");
        this.appViewModel = appViewModel;
        this.workFileSearchListVM = workFileSearchListVM;
        this.savedSearchesVM = savedSearchesVM;
        this.tipVM = tipVM;
        this.createWorkfileVM = createWorkfileVM;
        this.noSearchResultsFoundVM = noSearchResultsFoundVM;
        this.canCreateWorkfile = !appViewModel.isUserTechnician();
        this.searchText = "";
        MutableStateFlow<String> MutableStateFlow = StateFlowKt.MutableStateFlow("");
        this._searchTextFlow = MutableStateFlow;
        this.searchTextFlow = FlowKt.asStateFlow(MutableStateFlow);
        this.flatSearchResultViewModels = SnapshotStateKt.mutableStateListOf();
        MutableStateFlow<List<ViewModel>> MutableStateFlow2 = StateFlowKt.MutableStateFlow(CollectionsKt.emptyList());
        this._searchResultFlow = MutableStateFlow2;
        this.searchResultFlow = FlowKt.asStateFlow(MutableStateFlow2);
        workFileSearchListVM.setDelegate(this);
        addDisposable(workFileSearchListVM);
    }

    public final AppViewModel getAppViewModel() {
        return this.appViewModel;
    }

    public final WorkFileSearchListViewModel getWorkFileSearchListVM() {
        return this.workFileSearchListVM;
    }

    public final SavedSearchesViewModel getSavedSearchesVM() {
        return this.savedSearchesVM;
    }

    public final boolean getCanCreateWorkfile() {
        return this.canCreateWorkfile;
    }

    public final StateFlow<String> getSearchTextFlow() {
        return this.searchTextFlow;
    }

    public final SnapshotStateList<ViewModel> getFlatSearchResultViewModels() {
        return this.flatSearchResultViewModels;
    }

    public final StateFlow<List<ViewModel>> getSearchResultFlow() {
        return this.searchResultFlow;
    }

    public final void reset() {
        this.searchText = "";
        this._searchTextFlow.setValue("");
        updateModels();
    }

    @Override // com.cccis.cccone.app.ui.IRefreshableContentLayout
    public List<IRefreshableContent<?>> getRefreshableContentList() {
        Collection collectionSelect = CollectionUtil.select(CollectionsKt.listOf(this.workFileSearchListVM), new Function1() { // from class: com.cccis.cccone.views.home.workfileSearch.viewModels.WorkfileSearchViewModel$$ExternalSyntheticLambda1
            @Override // com.cccis.framework.core.common.objectmodel.Function1
            public final Object invoke(Object obj) {
                return WorkfileSearchViewModel.getRefreshableContentList$lambda$0((WorkFileSearchListViewModel) obj);
            }
        });
        Intrinsics.checkNotNull(collectionSelect, "null cannot be cast to non-null type kotlin.collections.List<com.cccis.cccone.app.ui.IRefreshableContent<*>>");
        return (List) collectionSelect;
    }

    @Override // com.cccis.cccone.views.home.home_main.quickSearch.QuickSearchViewModel.Delegate
    public void onQuickSearchItemSelected(QuickSearchItemViewModel item) {
        QuickSearchViewModel.Delegate delegate;
        Intrinsics.checkNotNullParameter(item, "item");
        String title = item.title;
        Intrinsics.checkNotNullExpressionValue(title, "title");
        updateSearchCriteria(title, false);
        SoftReference<QuickSearchViewModel.Delegate> softReference = this.quickSearchDelegate;
        if (softReference == null || (delegate = softReference.get()) == null) {
            return;
        }
        delegate.onQuickSearchItemSelected(item);
    }

    @Override // com.cccis.cccone.views.home.workfileSearch.viewModels.MruWorkfilesViewModel.Delegate
    public void willUpdateSearchItems() {
        Delegate delegate;
        SoftReference<Delegate> softReference = this.delegate;
        if (softReference == null || (delegate = softReference.get()) == null) {
            return;
        }
        delegate.willUpdateData();
    }

    @Override // com.cccis.cccone.views.home.workfileSearch.viewModels.MruWorkfilesViewModel.Delegate
    public void updateWasCanceled() {
        Delegate delegate;
        SoftReference<Delegate> softReference = this.delegate;
        if (softReference == null || (delegate = softReference.get()) == null) {
            return;
        }
        delegate.updateWasCancelled();
    }

    @Override // com.cccis.cccone.views.home.workfileSearch.viewModels.MruWorkfilesViewModel.Delegate
    public void didUpdateSearchItems(List<? extends WorkFileSearchItemViewModel> items) {
        Delegate delegate;
        Intrinsics.checkNotNullParameter(items, "items");
        updateModels();
        SoftReference<Delegate> softReference = this.delegate;
        if (softReference == null || (delegate = softReference.get()) == null) {
            return;
        }
        delegate.didUpdateData();
    }

    public final void setQuickSearchDelegate(QuickSearchViewModel.Delegate delegate) {
        this.quickSearchDelegate = delegate == null ? null : new SoftReference<>(delegate);
    }

    public final void setDelegate(Delegate delegate) {
        this.delegate = delegate == null ? null : new SoftReference<>(delegate);
    }

    public final void updateSearchCriteria(String searchCriteria, boolean shouldDelay) {
        Intrinsics.checkNotNullParameter(searchCriteria, "searchCriteria");
        this.searchText = searchCriteria;
        this._searchTextFlow.setValue(searchCriteria);
        this.workFileSearchListVM.searchAsync(this.searchText, shouldDelay);
    }

    private final void updateModels() {
        List<TileViewModel> listMutableList;
        Tracer.traceInfo("WorkfileSearchViewModel will update its models.", new Object[0]);
        ArrayList arrayList = new ArrayList();
        if (!TextUtils.isEmpty(this.searchText)) {
            if (this.workFileSearchListVM.getSearchItems().size() > 20) {
                arrayList = CollectionUtil.mutableList(this.tipVM, this.workFileSearchListVM, workFileSearchListFooterViewModel, this.createWorkfileVM);
                Intrinsics.checkNotNullExpressionValue(arrayList, "mutableList(...)");
            } else if (this.workFileSearchListVM.getSearchItems().size() > 0) {
                arrayList = CollectionUtil.mutableList(this.workFileSearchListVM, workFileSearchListFooterViewModel, this.createWorkfileVM);
                Intrinsics.checkNotNullExpressionValue(arrayList, "mutableList(...)");
            } else {
                arrayList.add(this.noSearchResultsFoundVM);
            }
        } else {
            if (!this.savedSearchesVM.getItems().isEmpty()) {
                listMutableList = CollectionUtil.mutableList(this.savedSearchesVM, this.workFileSearchListVM, workFileSearchListFooterViewModel, this.createWorkfileVM);
                Intrinsics.checkNotNull(listMutableList);
            } else {
                listMutableList = CollectionUtil.mutableList(this.workFileSearchListVM, workFileSearchListFooterViewModel, this.createWorkfileVM);
                Intrinsics.checkNotNull(listMutableList);
            }
            arrayList = listMutableList;
        }
        if (!this.canCreateWorkfile) {
            CollectionUtil.remove(arrayList, new Predicate() { // from class: com.cccis.cccone.views.home.workfileSearch.viewModels.WorkfileSearchViewModel$$ExternalSyntheticLambda0
                @Override // com.cccis.framework.core.common.collections.Predicate
                public final boolean filter(Object obj) {
                    return WorkfileSearchViewModel.updateModels$lambda$0((TileViewModel) obj);
                }
            });
        }
        removeAllTiles();
        setTiles(arrayList);
        this._searchResultFlow.setValue(CollectionsKt.emptyList());
        this._searchResultFlow.setValue(CollectionsKt.toList(getTiles()));
        updateFlatModels();
    }

    static final boolean updateModels$lambda$0(TileViewModel tileViewModel) {
        return tileViewModel instanceof CreateWorkfileViewModel;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private final void updateFlatModels() {
        this.flatSearchResultViewModels.clear();
        boolean z = false;
        for (IDisposable iDisposable : getTiles()) {
            if (iDisposable instanceof WorkFileSearchListViewModel) {
                ArrayList<WorkFileSearchItemViewModel> searchItems = ((WorkFileSearchListViewModel) iDisposable).getSearchItems();
                if (searchItems.isEmpty() || !(searchItems.get(0) instanceof NoRecentResultsViewModel)) {
                    this.flatSearchResultViewModels.add(iDisposable);
                } else {
                    z = true;
                }
            } else if (iDisposable instanceof WorkFileSearchListFooterViewModel) {
                if (!z) {
                    this.flatSearchResultViewModels.add(iDisposable);
                }
            } else if (!(iDisposable instanceof CreateWorkfileViewModel) || !z) {
                this.flatSearchResultViewModels.add(iDisposable);
            }
            if (iDisposable instanceof ITreeNode) {
                List children = ((ITreeNode) iDisposable).getChildren();
                SnapshotStateList<ViewModel> snapshotStateList = this.flatSearchResultViewModels;
                Intrinsics.checkNotNull(children);
                snapshotStateList.addAll(children);
            }
        }
    }

    public final void refreshAsync() {
        this.workFileSearchListVM.loadWorkfiles();
        this.workFileSearchListVM.searchAsync(this.searchText, false);
    }
}
