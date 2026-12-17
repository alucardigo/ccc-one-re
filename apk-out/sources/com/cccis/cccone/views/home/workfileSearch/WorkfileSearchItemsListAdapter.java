package com.cccis.cccone.views.home.workfileSearch;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.cccis.cccone.views.home.home_main.common.NoResultsView;
import com.cccis.cccone.views.home.workfileSearch.viewModels.NoRecentResultsViewModel;
import com.cccis.cccone.views.home.workfileSearch.viewModels.WorkFileSearchItemViewModel;
import com.cccis.framework.core.android.async.CoroutineApplicationScope;
import com.cccis.framework.core.android.imaging.BitmapProviderFactory;
import com.cccis.framework.core.common.api.Tracer;
import com.cccis.framework.ui.CloudImageView;
import com.cccis.framework.ui.R;
import com.cccis.framework.ui.android.ListDataSource;
import com.google.android.gms.analytics.ecommerce.Promotion;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: WorkfileSearchItemsListAdapter.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001!B%\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u0016\u0010\r\u001a\u00020\u000e2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00020\bH\u0016J\b\u0010\u0010\u001a\u00020\fH\u0016J\u0010\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\fH\u0016J\"\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\f2\b\u0010\u0016\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0017\u001a\u00020\u0018H\u0016J\b\u0010\u001e\u001a\u00020\u000eH\u0014J\u0014\u0010\u001f\u001a\u00020\u001a2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00020\bJ\u0012\u0010 \u001a\u00020\f*\b\u0012\u0004\u0012\u00020\u00020\bH\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0019\u001a\u00020\u001aX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001b\"\u0004\b\u001c\u0010\u001d¨\u0006\""}, d2 = {"Lcom/cccis/cccone/views/home/workfileSearch/WorkfileSearchItemsListAdapter;", "Lcom/cccis/framework/ui/android/ListDataSource;", "Lcom/cccis/cccone/views/home/workfileSearch/viewModels/WorkFileSearchItemViewModel;", "context", "Landroid/content/Context;", "bitmapProviderFactory", "Lcom/cccis/framework/core/android/imaging/BitmapProviderFactory;", "workFileSearchItemViewModels", "", "<init>", "(Landroid/content/Context;Lcom/cccis/framework/core/android/imaging/BitmapProviderFactory;Ljava/util/List;)V", "listHash", "", "updateItems", "", "newItems", "getViewTypeCount", "getItemViewType", "position", "getView", "Landroid/view/View;", "i", Promotion.ACTION_VIEW, "viewGroup", "Landroid/view/ViewGroup;", "isAdapterValid", "", "()Z", "setAdapterValid", "(Z)V", "onDispose", "listDiffersFromCurrent", "computeHash", "ViewType", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class WorkfileSearchItemsListAdapter extends ListDataSource<WorkFileSearchItemViewModel> {
    public static final int $stable = 8;
    private final BitmapProviderFactory bitmapProviderFactory;
    private final Context context;
    private boolean isAdapterValid;
    private int listHash;

    /* JADX INFO: compiled from: WorkfileSearchItemsListAdapter.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/cccis/cccone/views/home/workfileSearch/WorkfileSearchItemsListAdapter$ViewType;", "", "<init>", "(Ljava/lang/String;I)V", "SearchResultItem", "NoRecentResultsItem", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum ViewType {
        SearchResultItem,
        NoRecentResultsItem;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<ViewType> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: WorkfileSearchItemsListAdapter.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[WorkFileSearchItemViewModel.Type.values().length];
            try {
                iArr[WorkFileSearchItemViewModel.Type.RECENT_WORKFILES.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[WorkFileSearchItemViewModel.Type.SEARCH_RESULTS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getViewTypeCount() {
        return 2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WorkfileSearchItemsListAdapter(Context context, BitmapProviderFactory bitmapProviderFactory, List<? extends WorkFileSearchItemViewModel> workFileSearchItemViewModels) {
        super(workFileSearchItemViewModels);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(bitmapProviderFactory, "bitmapProviderFactory");
        Intrinsics.checkNotNullParameter(workFileSearchItemViewModels, "workFileSearchItemViewModels");
        this.context = context;
        this.bitmapProviderFactory = bitmapProviderFactory;
        this.listHash = computeHash(workFileSearchItemViewModels);
        this.isAdapterValid = true;
    }

    @Override // com.cccis.framework.ui.android.ListDataSource
    public void updateItems(List<WorkFileSearchItemViewModel> newItems) {
        Intrinsics.checkNotNullParameter(newItems, "newItems");
        this.listHash = computeHash(newItems);
        setItems(newItems);
        notifyDataSetChanged();
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getItemViewType(int position) {
        return getItems().get(position) != null ? ViewType.SearchResultItem.ordinal() : ViewType.NoRecentResultsItem.ordinal();
    }

    @Override // com.cccis.framework.ui.android.ListDataSource, android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        WorkfileSearchResultItemView recentWorkfilesSearchResultItemView;
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        if (i >= getItemCount()) {
            WorkfileSearchResultItemView workfileSearchResultItemView = new WorkfileSearchResultItemView(this.context, false);
            workfileSearchResultItemView.clearData();
            return workfileSearchResultItemView;
        }
        WorkFileSearchItemViewModel workFileSearchItemViewModelRequireItem = requireItem(i);
        Intrinsics.checkNotNullExpressionValue(workFileSearchItemViewModelRequireItem, "requireItem(...)");
        WorkFileSearchItemViewModel workFileSearchItemViewModel = workFileSearchItemViewModelRequireItem;
        if (workFileSearchItemViewModel instanceof NoRecentResultsViewModel) {
            return NoResultsView.INSTANCE.createNoRecentWorkfiles(this.context, (NoRecentResultsViewModel) workFileSearchItemViewModel);
        }
        if (view != null && (view instanceof WorkfileSearchResultItemView)) {
            recentWorkfilesSearchResultItemView = (WorkfileSearchResultItemView) view;
            recentWorkfilesSearchResultItemView.prepareForReuse(false);
        } else {
            int i2 = WhenMappings.$EnumSwitchMapping$0[workFileSearchItemViewModel.type.ordinal()];
            if (i2 == 1) {
                recentWorkfilesSearchResultItemView = new RecentWorkfilesSearchResultItemView(this.context);
            } else {
                if (i2 != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                recentWorkfilesSearchResultItemView = new WorkfileSearchResultItemView(this.context, false);
            }
        }
        recentWorkfilesSearchResultItemView.bindData(workFileSearchItemViewModel, false);
        String primaryPhotoGuid = workFileSearchItemViewModel.searchResult.getPrimaryPhotoGuid();
        CloudImageView imageView = recentWorkfilesSearchResultItemView.getImageView();
        recentWorkfilesSearchResultItemView.setTag(primaryPhotoGuid);
        if (imageView.getIsDownloading()) {
            imageView.cancelDownload();
        }
        if (primaryPhotoGuid != null && primaryPhotoGuid.length() > 0) {
            imageView.setErrorIconDrawableRes(R.drawable.camera_error_centered);
            imageView.setErrorBackgroundColorRes(com.cccis.cccone.R.color.primaryBg);
            imageView.setImageProvider(this.bitmapProviderFactory.create(primaryPhotoGuid, true));
            BuildersKt__Builders_commonKt.launch$default(CoroutineApplicationScope.INSTANCE.getUiThreadScope(), null, null, new AnonymousClass2(imageView, recentWorkfilesSearchResultItemView, primaryPhotoGuid, null), 3, null);
        }
        return recentWorkfilesSearchResultItemView;
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.home.workfileSearch.WorkfileSearchItemsListAdapter$getView$2, reason: invalid class name */
    /* JADX INFO: compiled from: WorkfileSearchItemsListAdapter.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.home.workfileSearch.WorkfileSearchItemsListAdapter$getView$2", f = "WorkfileSearchItemsListAdapter.kt", i = {}, l = {87}, m = "invokeSuspend", n = {}, nl = {88}, s = {}, v = 2)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $guid;
        final /* synthetic */ CloudImageView $image;
        final /* synthetic */ WorkfileSearchResultItemView $searchResultItemView;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(CloudImageView cloudImageView, WorkfileSearchResultItemView workfileSearchResultItemView, String str, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$image = cloudImageView;
            this.$searchResultItemView = workfileSearchResultItemView;
            this.$guid = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$image, this.$searchResultItemView, this.$guid, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.label = 1;
                    if (this.$image.beginDownloadAsync(this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                if (this.$searchResultItemView.getTag() != null && this.$guid != this.$searchResultItemView.getTag().toString()) {
                    this.$image.cancelDownload();
                    this.$image.resetImage();
                }
            } catch (Exception e) {
                Tracer.traceError(e, "WorkFileSearchListAdapter: Unable to get WorkFileAttachment when loading attachment thumbnail; guid: " + this.$guid, new Object[0]);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: isAdapterValid, reason: from getter */
    public final boolean getIsAdapterValid() {
        return this.isAdapterValid;
    }

    public final void setAdapterValid(boolean z) {
        this.isAdapterValid = z;
    }

    @Override // com.cccis.framework.ui.android.ListDataSource
    protected void onDispose() {
        this.isAdapterValid = false;
        super.onDispose();
    }

    public final boolean listDiffersFromCurrent(List<? extends WorkFileSearchItemViewModel> newItems) {
        Intrinsics.checkNotNullParameter(newItems, "newItems");
        return this.listHash != computeHash(newItems);
    }

    private final int computeHash(List<? extends WorkFileSearchItemViewModel> list) {
        return Arrays.hashCode(list.toArray(new WorkFileSearchItemViewModel[0]));
    }
}
