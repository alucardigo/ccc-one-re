package com.cccis.cccone.views.home.workfileSearch;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.ViewModel;
import com.cccis.cccone.R;
import com.cccis.cccone.app.ui.NavigationTarget;
import com.cccis.cccone.constants.EventNames;
import com.cccis.cccone.views.home.home_main.common.NoResultsView;
import com.cccis.cccone.views.home.home_main.quickSearch.QuickSearchItemView;
import com.cccis.cccone.views.home.home_main.quickSearch.QuickSearchItemViewModel;
import com.cccis.cccone.views.home.home_main.quickSearch.QuickSearchType;
import com.cccis.cccone.views.home.workfileSearch.viewModels.CreateWorkfileViewModel;
import com.cccis.cccone.views.home.workfileSearch.viewModels.NoRecentResultsViewModel;
import com.cccis.cccone.views.home.workfileSearch.viewModels.NoSearchResultsFoundViewModel;
import com.cccis.cccone.views.home.workfileSearch.viewModels.TipTileViewModel;
import com.cccis.cccone.views.home.workfileSearch.viewModels.WorkFileSearchItemViewModel;
import com.cccis.cccone.views.home.workfileSearch.viewModels.WorkFileSearchListFooterViewModel;
import com.cccis.cccone.views.home.workfileSearch.viewModels.WorkFileSearchListViewModel;
import com.cccis.cccone.views.home.workfileSearch.viewModels.WorkfileSearchViewModel;
import com.cccis.cccone.views.main.navigation.RootNavigator;
import com.cccis.framework.core.android.async.CoroutineApplicationScope;
import com.cccis.framework.core.android.imaging.BitmapProviderFactory;
import com.cccis.framework.core.common.analytics.IAnalyticsService;
import com.cccis.framework.core.common.api.Tracer;
import com.cccis.framework.ui.CloudImageView;
import com.cccis.framework.ui.android.ListDataSource;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.perf.util.Constants;
import external.sdk.pendo.io.mozilla.javascript.Token;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: WorkfileSearchListAdapter.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0094\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001BE\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u0014H\u0016J\b\u0010\u0017\u001a\u00020\u0014H\u0016J\u0010\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u0016\u001a\u00020\u0014H\u0016J\"\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u00142\b\u0010\u001d\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u001e\u001a\u00020\u001fH\u0016J\b\u0010 \u001a\u00020!H\u0002J \u0010\"\u001a\u00020\u001b2\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020\u0019H\u0002J\u0018\u0010&\u001a\u00020\u001b2\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010#\u001a\u00020'H\u0002J\u0010\u0010(\u001a\u00020)2\u0006\u0010#\u001a\u00020*H\u0002J\"\u0010+\u001a\u00020,2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001b2\u0006\u0010#\u001a\u00020-2\u0006\u0010\u001c\u001a\u00020\u0014H\u0002J\b\u0010.\u001a\u00020/H\u0002J\b\u00100\u001a\u00020!H\u0002J\b\u00101\u001a\u000202H\u0002J\b\u00103\u001a\u000204H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000¨\u00065"}, d2 = {"Lcom/cccis/cccone/views/home/workfileSearch/WorkFileSearchListAdapter;", "Lcom/cccis/framework/ui/android/ListDataSource;", "Landroidx/lifecycle/ViewModel;", "context", "Landroid/content/Context;", "analyticsService", "Lcom/cccis/framework/core/common/analytics/IAnalyticsService;", "rootNavigator", "Lcom/cccis/cccone/views/main/navigation/RootNavigator;", "keyboardDelegate", "Lcom/cccis/cccone/views/home/workfileSearch/KeyboardDelegate;", "workfileSearchViewModel", "Lcom/cccis/cccone/views/home/workfileSearch/viewModels/WorkfileSearchViewModel;", "bitmapProviderFactory", "Lcom/cccis/framework/core/android/imaging/BitmapProviderFactory;", FirebaseAnalytics.Param.ITEMS, "", "<init>", "(Landroid/content/Context;Lcom/cccis/framework/core/common/analytics/IAnalyticsService;Lcom/cccis/cccone/views/main/navigation/RootNavigator;Lcom/cccis/cccone/views/home/workfileSearch/KeyboardDelegate;Lcom/cccis/cccone/views/home/workfileSearch/viewModels/WorkfileSearchViewModel;Lcom/cccis/framework/core/android/imaging/BitmapProviderFactory;Ljava/util/List;)V", "indexOfLastSavedSearch", "", "getItemViewType", "position", "getViewTypeCount", Constants.ENABLE_DISABLE, "", "getView", "Landroid/view/View;", FirebaseAnalytics.Param.INDEX, "convertView", "viewGroup", "Landroid/view/ViewGroup;", "updateLastSavedSearchIndex", "", "getQuickSearchItemView", "viewModel", "Lcom/cccis/cccone/views/home/home_main/quickSearch/QuickSearchItemViewModel;", "isLast", "getNoRecentWorkfilesView", "Lcom/cccis/cccone/views/home/workfileSearch/viewModels/NoRecentResultsViewModel;", "getWorkfileSearchHeaderView", "Lcom/cccis/cccone/views/home/workfileSearch/WorkfileSearchListHeaderView;", "Lcom/cccis/cccone/views/home/workfileSearch/viewModels/WorkFileSearchListViewModel;", "getWorkfileSearchItemView", "Lcom/cccis/cccone/views/home/workfileSearch/WorkfileSearchResultItemView;", "Lcom/cccis/cccone/views/home/workfileSearch/viewModels/WorkFileSearchItemViewModel;", "getWorkFileSearchListFooterView", "Lcom/cccis/cccone/views/home/workfileSearch/WorkfileSearchListFooterView;", "onCreateWorkfileClicked", "getCreateWorkfileView", "Lcom/cccis/cccone/views/home/workfileSearch/CreateWorkfileItemView;", "getNoSearchResultsView", "Lcom/cccis/cccone/views/home/workfileSearch/NoSearchResultsView;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class WorkFileSearchListAdapter extends ListDataSource<ViewModel> {
    public static final int $stable = 8;
    private final IAnalyticsService analyticsService;
    private final BitmapProviderFactory bitmapProviderFactory;
    private final Context context;
    private int indexOfLastSavedSearch;
    private final KeyboardDelegate keyboardDelegate;
    private final RootNavigator rootNavigator;
    private final WorkfileSearchViewModel workfileSearchViewModel;

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getViewTypeCount() {
        return 9;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WorkFileSearchListAdapter(Context context, IAnalyticsService analyticsService, RootNavigator rootNavigator, KeyboardDelegate keyboardDelegate, WorkfileSearchViewModel workfileSearchViewModel, BitmapProviderFactory bitmapProviderFactory, List<? extends ViewModel> items) {
        super(items);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(analyticsService, "analyticsService");
        Intrinsics.checkNotNullParameter(rootNavigator, "rootNavigator");
        Intrinsics.checkNotNullParameter(keyboardDelegate, "keyboardDelegate");
        Intrinsics.checkNotNullParameter(workfileSearchViewModel, "workfileSearchViewModel");
        Intrinsics.checkNotNullParameter(bitmapProviderFactory, "bitmapProviderFactory");
        Intrinsics.checkNotNullParameter(items, "items");
        this.context = context;
        this.analyticsService = analyticsService;
        this.rootNavigator = rootNavigator;
        this.keyboardDelegate = keyboardDelegate;
        this.workfileSearchViewModel = workfileSearchViewModel;
        this.bitmapProviderFactory = bitmapProviderFactory;
        this.indexOfLastSavedSearch = -1;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getItemViewType(int position) {
        ViewModel item = getItem(position);
        if (item instanceof TipTileViewModel) {
            return WorkfileSearchViewType.TipTile.getId();
        }
        if (item instanceof QuickSearchItemViewModel) {
            return WorkfileSearchViewType.SavedSearches.getId();
        }
        if (item instanceof NoRecentResultsViewModel) {
            return WorkfileSearchViewType.NoSearchResults.getId();
        }
        if (item instanceof CreateWorkfileViewModel) {
            return WorkfileSearchViewType.CreateWorkfile.getId();
        }
        if (item instanceof NoSearchResultsFoundViewModel) {
            return WorkfileSearchViewType.NoSearchResults.getId();
        }
        if (item instanceof WorkFileSearchListViewModel) {
            return WorkfileSearchViewType.WorkfileSearchResultItemHeader.getId();
        }
        if (item instanceof WorkFileSearchItemViewModel) {
            return WorkfileSearchViewType.WorkfileSearchResultItem.getId();
        }
        return item instanceof WorkFileSearchListFooterViewModel ? WorkfileSearchViewType.WorkfileSearchResultItemFooter.getId() : WorkfileSearchViewType.Empty.getId();
    }

    @Override // android.widget.BaseAdapter, android.widget.ListAdapter
    public boolean isEnabled(int position) {
        ViewModel item = getItem(position);
        if ((item instanceof TipTileViewModel) || (item instanceof WorkFileSearchListViewModel) || (item instanceof WorkFileSearchListFooterViewModel) || (item instanceof CreateWorkfileViewModel)) {
            return false;
        }
        return super.isEnabled(position);
    }

    @Override // com.cccis.framework.ui.android.ListDataSource, android.widget.Adapter
    public View getView(int index, View convertView, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        ViewModel viewModelRequireItem = requireItem(index);
        Intrinsics.checkNotNullExpressionValue(viewModelRequireItem, "requireItem(...)");
        ViewModel viewModel = viewModelRequireItem;
        if (index == 0) {
            updateLastSavedSearchIndex();
        }
        boolean z = index == this.indexOfLastSavedSearch;
        if (viewModel instanceof NoRecentResultsViewModel) {
            return getNoSearchResultsView();
        }
        if (viewModel instanceof TipTileViewModel) {
            return WorkfileSearchResultTipTileView.INSTANCE.create(this.context, (TipTileViewModel) viewModel);
        }
        if (viewModel instanceof QuickSearchItemViewModel) {
            return getQuickSearchItemView(this.context, (QuickSearchItemViewModel) viewModel, z);
        }
        if (viewModel instanceof NoSearchResultsFoundViewModel) {
            return getNoSearchResultsView();
        }
        if (viewModel instanceof CreateWorkfileViewModel) {
            return getCreateWorkfileView();
        }
        if (viewModel instanceof WorkFileSearchListFooterViewModel) {
            return getWorkFileSearchListFooterView();
        }
        if (viewModel instanceof WorkFileSearchItemViewModel) {
            return getWorkfileSearchItemView(convertView, (WorkFileSearchItemViewModel) viewModel, index);
        }
        return viewModel instanceof WorkFileSearchListViewModel ? getWorkfileSearchHeaderView((WorkFileSearchListViewModel) viewModel) : new View(this.context);
    }

    private final void updateLastSavedSearchIndex() {
        List<ViewModel> items = getItems();
        Intrinsics.checkNotNullExpressionValue(items, "getItems(...)");
        synchronized (items) {
            int size = getItems().size();
            int i = -1;
            for (int i2 = 0; i2 < size; i2++) {
                if (getItems().get(i2) instanceof QuickSearchItemViewModel) {
                    i = i2;
                }
            }
            this.indexOfLastSavedSearch = i;
            Unit unit = Unit.INSTANCE;
        }
    }

    private final View getQuickSearchItemView(Context context, QuickSearchItemViewModel viewModel, boolean isLast) {
        viewModel.setQuickSearchSubType(QuickSearchType.SubType.SAVED_SEARCHES);
        QuickSearchItemView quickSearchItemViewCreate = QuickSearchItemView.INSTANCE.create(context, null, viewModel);
        SavedSearchView savedSearchView = new SavedSearchView(context, null, 0, isLast, 6, null);
        savedSearchView.addView(quickSearchItemViewCreate);
        return savedSearchView;
    }

    private final View getNoRecentWorkfilesView(Context context, NoRecentResultsViewModel viewModel) {
        View viewInflate = View.inflate(context, R.layout.tile_content, null);
        Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup = (ViewGroup) viewInflate;
        View viewFindViewById = viewGroup.findViewById(R.id.shadowFrame);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        ((ViewGroup) viewFindViewById).addView(NoResultsView.INSTANCE.createNoRecentWorkfiles(context, viewModel));
        return viewGroup;
    }

    private final WorkfileSearchListHeaderView getWorkfileSearchHeaderView(WorkFileSearchListViewModel viewModel) {
        WorkfileSearchListHeaderView workfileSearchListHeaderView = new WorkfileSearchListHeaderView(this.context);
        workfileSearchListHeaderView.setText(viewModel.getSearchLabelText());
        return workfileSearchListHeaderView;
    }

    private final WorkfileSearchResultItemView getWorkfileSearchItemView(View convertView, WorkFileSearchItemViewModel viewModel, int index) {
        WorkfileSearchResultItemView workfileSearchResultItemView;
        boolean z = index == getItemCount() + (-3);
        if (convertView != null && (convertView instanceof WorkfileSearchResultItemView)) {
            workfileSearchResultItemView = (WorkfileSearchResultItemView) convertView;
            workfileSearchResultItemView.prepareForReuse(z);
        } else {
            workfileSearchResultItemView = new WorkfileSearchResultItemView(this.context, z);
        }
        workfileSearchResultItemView.bindData(viewModel, z);
        String primaryPhotoGuid = viewModel.searchResult.getPrimaryPhotoGuid();
        CloudImageView imageView = workfileSearchResultItemView.getImageView();
        if (imageView.getIsDownloading()) {
            imageView.cancelDownload();
        }
        workfileSearchResultItemView.setTag(primaryPhotoGuid);
        if (!TextUtils.isEmpty(primaryPhotoGuid)) {
            workfileSearchResultItemView.getImageView().setErrorIconDrawableRes(com.cccis.framework.ui.R.drawable.camera_error_centered);
            workfileSearchResultItemView.getImageView().setErrorBackgroundColorRes(R.color.primaryBg);
            CloudImageView imageView2 = workfileSearchResultItemView.getImageView();
            BitmapProviderFactory bitmapProviderFactory = this.bitmapProviderFactory;
            Intrinsics.checkNotNull(primaryPhotoGuid);
            imageView2.setImageProvider(bitmapProviderFactory.create(primaryPhotoGuid, true));
            BuildersKt__Builders_commonKt.launch$default(CoroutineApplicationScope.INSTANCE.getUiThreadScope(), null, null, new AnonymousClass1(workfileSearchResultItemView, primaryPhotoGuid, null), 3, null);
        }
        return workfileSearchResultItemView;
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.home.workfileSearch.WorkFileSearchListAdapter$getWorkfileSearchItemView$1, reason: invalid class name */
    /* JADX INFO: compiled from: WorkfileSearchListAdapter.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.home.workfileSearch.WorkFileSearchListAdapter$getWorkfileSearchItemView$1", f = "WorkfileSearchListAdapter.kt", i = {}, l = {Token.TAGGED_TEMPLATE_LITERAL}, m = "invokeSuspend", n = {}, nl = {174}, s = {}, v = 2)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $guid;
        final /* synthetic */ WorkfileSearchResultItemView $searchResultItemView;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(WorkfileSearchResultItemView workfileSearchResultItemView, String str, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$searchResultItemView = workfileSearchResultItemView;
            this.$guid = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$searchResultItemView, this.$guid, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.label = 1;
                    if (this.$searchResultItemView.getImageView().beginDownloadAsync(this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                if (this.$searchResultItemView.getTag() != null && !Intrinsics.areEqual(this.$searchResultItemView.getTag().toString(), this.$guid)) {
                    CloudImageView imageView = this.$searchResultItemView.getImageView();
                    imageView.cancelDownload();
                    imageView.resetImage();
                }
            } catch (Exception e) {
                Tracer.traceError(e, "WorkFileSearchListAdapter: Unable to get WorkFileAttachment when loading attachment thumbnail; guid: " + this.$guid, new Object[0]);
            }
            return Unit.INSTANCE;
        }
    }

    private final WorkfileSearchListFooterView getWorkFileSearchListFooterView() {
        return new WorkfileSearchListFooterView(this.context, null, 0, 6, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onCreateWorkfileClicked() {
        this.keyboardDelegate.hideKeyboard();
        this.analyticsService.mo11317trackEvent(EventNames.Categories.EVENT_CATEGORY_NAME_SEARCH, EventNames.EVENT_NAME_CREATE_WORKFILE_BUTTON_PRESSED, "");
        this.rootNavigator.navTo(NavigationTarget.VIN_SCAN);
    }

    private final CreateWorkfileItemView getCreateWorkfileView() {
        CreateWorkfileItemView createWorkfileItemView = new CreateWorkfileItemView(this.context, null, 0, 6, null);
        createWorkfileItemView.getButton().setOnClickListener(new View.OnClickListener() { // from class: com.cccis.cccone.views.home.workfileSearch.WorkFileSearchListAdapter$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.onCreateWorkfileClicked();
            }
        });
        if (!this.workfileSearchViewModel.getCanCreateWorkfile()) {
            createWorkfileItemView.getButton().setVisibility(8);
            createWorkfileItemView.getButton().setVisibility(8);
        }
        return createWorkfileItemView;
    }

    private final NoSearchResultsView getNoSearchResultsView() {
        NoSearchResultsView noSearchResultsView = new NoSearchResultsView(this.context, null, 0, !this.workfileSearchViewModel.getCanCreateWorkfile(), 6, null);
        if (this.workfileSearchViewModel.getCanCreateWorkfile()) {
            noSearchResultsView.getButton().setOnClickListener(new View.OnClickListener() { // from class: com.cccis.cccone.views.home.workfileSearch.WorkFileSearchListAdapter$$ExternalSyntheticLambda1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f$0.onCreateWorkfileClicked();
                }
            });
        }
        return noSearchResultsView;
    }
}
