package com.cccis.cccone.views.home.home_main.quickSearch;

import com.cccis.cccone.app.AppViewModel;
import com.cccis.cccone.app.ui.IRefreshableContent;
import com.cccis.cccone.constants.EventNames;
import com.cccis.cccone.p002domainobjects.WorkfileSearchResult;
import com.cccis.cccone.services.workfile.IWorkfileSearchService;
import com.cccis.cccone.views.common.ViewScope;
import com.cccis.cccone.views.home.viewModels.TileViewModel;
import com.cccis.framework.core.android.async.CoroutineApplicationScope;
import com.cccis.framework.core.common.analytics.IAnalyticsService;
import com.cccis.framework.core.common.collections.Predicate;
import com.cccis.framework.core.common.dataTypes.ITreeNode;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.lang.ref.SoftReference;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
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
import kotlinx.coroutines.Deferred;

/* JADX INFO: compiled from: QuickSearchViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@ViewScope
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0017\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u00022\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00042\u00020\u0006:\u0003345B!\b\u0007\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010)\u001a\u00020*2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0019J\u0010\u0010+\u001a\u00020*2\b\u0010\u0017\u001a\u0004\u0018\u00010\u001bJ\u000e\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00030$H\u0016J\u0006\u0010-\u001a\u00020*J\u0010\u0010.\u001a\u00020*2\u0006\u0010/\u001a\u00020\u0003H\u0016J\u0012\u00100\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u000101H\u0016J\u0010\u00102\u001a\u00020*2\u0006\u0010/\u001a\u00020\u0003H\u0014R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\t\u001a\u00020\nX\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0012\u0010\u0015\u001a\u00060\u0016R\u00020\u0000X\u0082\u0004¢\u0006\u0002\n\u0000R\u0018\u0010\u0017\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0019\u0018\u00010\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u0018\u0010\u001a\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u001b\u0018\u00010\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\"\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u001dX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R \u0010#\u001a\b\u0012\u0004\u0012\u00020\u00030$X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(¨\u00066"}, d2 = {"Lcom/cccis/cccone/views/home/home_main/quickSearch/QuickSearchViewModel;", "Lcom/cccis/cccone/views/home/viewModels/TileViewModel;", "Lcom/cccis/framework/core/common/dataTypes/ITreeNode;", "Lcom/cccis/cccone/views/home/home_main/quickSearch/QuickSearchItemViewModel;", "Lcom/cccis/cccone/app/ui/IRefreshableContent;", "", "Lcom/cccis/cccone/views/home/home_main/quickSearch/IQuickSearchViewModel;", "appViewModel", "Lcom/cccis/cccone/app/AppViewModel;", "analyticsService", "Lcom/cccis/framework/core/common/analytics/IAnalyticsService;", "workfileSearchService", "Lcom/cccis/cccone/services/workfile/IWorkfileSearchService;", "<init>", "(Lcom/cccis/cccone/app/AppViewModel;Lcom/cccis/framework/core/common/analytics/IAnalyticsService;Lcom/cccis/cccone/services/workfile/IWorkfileSearchService;)V", "getAppViewModel", "()Lcom/cccis/cccone/app/AppViewModel;", "getAnalyticsService", "()Lcom/cccis/framework/core/common/analytics/IAnalyticsService;", "getWorkfileSearchService", "()Lcom/cccis/cccone/services/workfile/IWorkfileSearchService;", "analytics", "Lcom/cccis/cccone/views/home/home_main/quickSearch/QuickSearchViewModel$Analytics;", "delegate", "Ljava/lang/ref/SoftReference;", "Lcom/cccis/cccone/views/home/home_main/quickSearch/QuickSearchViewModel$Delegate;", "itemsUpdatedDelegate", "Lcom/cccis/cccone/views/home/home_main/quickSearch/QuickSearchViewModel$ItemsUpdatedDelegate;", "searchPredicate", "Lcom/cccis/framework/core/common/collections/Predicate;", "Lcom/cccis/cccone/domainobjects/WorkfileSearchResult;", "getSearchPredicate", "()Lcom/cccis/framework/core/common/collections/Predicate;", "setSearchPredicate", "(Lcom/cccis/framework/core/common/collections/Predicate;)V", FirebaseAnalytics.Param.ITEMS, "", "getItems", "()Ljava/util/List;", "setItems", "(Ljava/util/List;)V", "setDelegate", "", "setItemsUpdatedDelegate", "getChildren", "updateItems", "onItemSelected", "item", "getRefreshTaskAsync", "Lkotlinx/coroutines/Deferred;", "trackAnalytics", "Analytics", "Delegate", "ItemsUpdatedDelegate", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class QuickSearchViewModel extends TileViewModel implements ITreeNode<QuickSearchItemViewModel>, IRefreshableContent<Object>, IQuickSearchViewModel {
    public static final int $stable = 8;
    private final Analytics analytics;
    private final IAnalyticsService analyticsService;
    private final AppViewModel appViewModel;
    private SoftReference<Delegate> delegate;
    private List<QuickSearchItemViewModel> items;
    private SoftReference<ItemsUpdatedDelegate> itemsUpdatedDelegate;
    private Predicate<WorkfileSearchResult> searchPredicate;
    private final IWorkfileSearchService workfileSearchService;

    /* JADX INFO: compiled from: QuickSearchViewModel.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/views/home/home_main/quickSearch/QuickSearchViewModel$Delegate;", "", "onQuickSearchItemSelected", "", "item", "Lcom/cccis/cccone/views/home/home_main/quickSearch/QuickSearchItemViewModel;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public interface Delegate {
        void onQuickSearchItemSelected(QuickSearchItemViewModel item);
    }

    /* JADX INFO: compiled from: QuickSearchViewModel.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&¨\u0006\u0004À\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/views/home/home_main/quickSearch/QuickSearchViewModel$ItemsUpdatedDelegate;", "", "onQuickSearchItemsUpdated", "", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public interface ItemsUpdatedDelegate {
        void onQuickSearchItemsUpdated();
    }

    @Inject
    public QuickSearchViewModel(AppViewModel appViewModel, IAnalyticsService analyticsService, IWorkfileSearchService workfileSearchService) {
        Intrinsics.checkNotNullParameter(appViewModel, "appViewModel");
        Intrinsics.checkNotNullParameter(analyticsService, "analyticsService");
        Intrinsics.checkNotNullParameter(workfileSearchService, "workfileSearchService");
        this.appViewModel = appViewModel;
        this.analyticsService = analyticsService;
        this.workfileSearchService = workfileSearchService;
        this.analytics = new Analytics();
        this.items = QuickSearchItems.INSTANCE.createQuickSearchItems(appViewModel, workfileSearchService);
    }

    public final AppViewModel getAppViewModel() {
        return this.appViewModel;
    }

    protected final IAnalyticsService getAnalyticsService() {
        return this.analyticsService;
    }

    public final IWorkfileSearchService getWorkfileSearchService() {
        return this.workfileSearchService;
    }

    public final Predicate<WorkfileSearchResult> getSearchPredicate() {
        return this.searchPredicate;
    }

    public final void setSearchPredicate(Predicate<WorkfileSearchResult> predicate) {
        this.searchPredicate = predicate;
    }

    @Override // com.cccis.cccone.views.home.home_main.quickSearch.IQuickSearchViewModel
    public List<QuickSearchItemViewModel> getItems() {
        return this.items;
    }

    public void setItems(List<QuickSearchItemViewModel> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.items = list;
    }

    public final void setDelegate(Delegate delegate) {
        this.delegate = new SoftReference<>(delegate);
    }

    public final void setItemsUpdatedDelegate(ItemsUpdatedDelegate delegate) {
        this.itemsUpdatedDelegate = new SoftReference<>(delegate);
    }

    @Override // com.cccis.framework.core.common.dataTypes.ITreeNode
    public List<QuickSearchItemViewModel> getChildren() {
        return getItems();
    }

    public final void updateItems() {
        Iterator<QuickSearchItemViewModel> it = getItems().iterator();
        while (it.hasNext()) {
            it.next().updateCount(this.searchPredicate);
        }
        SoftReference<ItemsUpdatedDelegate> softReference = this.itemsUpdatedDelegate;
        if (softReference != null) {
            Intrinsics.checkNotNull(softReference);
            if (softReference.get() != null) {
                SoftReference<ItemsUpdatedDelegate> softReference2 = this.itemsUpdatedDelegate;
                Intrinsics.checkNotNull(softReference2);
                ItemsUpdatedDelegate itemsUpdatedDelegate = softReference2.get();
                Intrinsics.checkNotNull(itemsUpdatedDelegate);
                itemsUpdatedDelegate.onQuickSearchItemsUpdated();
            }
        }
    }

    @Override // com.cccis.cccone.views.home.home_main.quickSearch.IQuickSearchViewModel
    public void onItemSelected(QuickSearchItemViewModel item) {
        Intrinsics.checkNotNullParameter(item, "item");
        SoftReference<Delegate> softReference = this.delegate;
        if (softReference != null) {
            Intrinsics.checkNotNull(softReference);
            if (softReference.get() != null) {
                SoftReference<Delegate> softReference2 = this.delegate;
                Intrinsics.checkNotNull(softReference2);
                Delegate delegate = softReference2.get();
                Intrinsics.checkNotNull(delegate);
                delegate.onQuickSearchItemSelected(item);
            }
        }
        trackAnalytics(item);
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.home.home_main.quickSearch.QuickSearchViewModel$getRefreshTaskAsync$1, reason: invalid class name */
    /* JADX INFO: compiled from: QuickSearchViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.home.home_main.quickSearch.QuickSearchViewModel$getRefreshTaskAsync$1", f = "QuickSearchViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return QuickSearchViewModel.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            QuickSearchViewModel.this.updateItems();
            return Unit.INSTANCE;
        }
    }

    @Override // com.cccis.cccone.app.ui.IRefreshableContent
    public Deferred<Object> getRefreshTaskAsync() {
        return BuildersKt__Builders_commonKt.async$default(CoroutineApplicationScope.INSTANCE.getDefaultThreadScope(), null, null, new AnonymousClass1(null), 3, null);
    }

    protected void trackAnalytics(QuickSearchItemViewModel item) {
        Intrinsics.checkNotNullParameter(item, "item");
        this.analytics.trackItemSelected(item);
    }

    /* JADX INFO: compiled from: QuickSearchViewModel.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/cccis/cccone/views/home/home_main/quickSearch/QuickSearchViewModel$Analytics;", "", "<init>", "(Lcom/cccis/cccone/views/home/home_main/quickSearch/QuickSearchViewModel;)V", "trackItemSelected", "", "item", "Lcom/cccis/cccone/views/home/home_main/quickSearch/QuickSearchItemViewModel;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    private final class Analytics {

        /* JADX INFO: compiled from: QuickSearchViewModel.kt */
        @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
        public static final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[QuickSearchType.values().length];
                try {
                    iArr[QuickSearchType.MY_WORKFILES.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[QuickSearchType.ARRIVED_TODAY.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[QuickSearchType.SCHEDULED_OUT_TODAY.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[QuickSearchType.ON_SITE.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[QuickSearchType.ALL_WORKFILES.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        public Analytics() {
        }

        public final void trackItemSelected(QuickSearchItemViewModel item) {
            Intrinsics.checkNotNullParameter(item, "item");
            if (item.quickSearchType == null) {
                return;
            }
            int i = WhenMappings.$EnumSwitchMapping$0[item.quickSearchType.ordinal()];
            if (i == 1) {
                QuickSearchViewModel.this.getAnalyticsService().mo11317trackEvent(EventNames.Categories.EVENT_CATEGORY_NAME_HOME, EventNames.EVENT_NAME_MY_WORKFILES_SELECTED, "");
                return;
            }
            if (i == 2) {
                QuickSearchViewModel.this.getAnalyticsService().mo11317trackEvent(EventNames.Categories.EVENT_CATEGORY_NAME_HOME, EventNames.EVENT_NAME_VEHICLES_IN_TODAY_SELECTED, "");
                return;
            }
            if (i == 3) {
                QuickSearchViewModel.this.getAnalyticsService().mo11317trackEvent(EventNames.Categories.EVENT_CATEGORY_NAME_HOME, EventNames.EVENT_NAME_VEHICLES_OUT_TODAY_SELECTED, "");
            } else if (i == 4) {
                QuickSearchViewModel.this.getAnalyticsService().mo11317trackEvent(EventNames.Categories.EVENT_CATEGORY_NAME_HOME, EventNames.EVENT_NAME_VEHICLES_ONSITE_SELECTED, "");
            } else {
                if (i != 5) {
                    throw new NoWhenBranchMatchedException();
                }
                QuickSearchViewModel.this.getAnalyticsService().mo11317trackEvent(EventNames.Categories.EVENT_CATEGORY_NAME_HOME, EventNames.EVENT_NAME_ALL_WORKFILES_SELECTED, "");
            }
        }
    }
}
