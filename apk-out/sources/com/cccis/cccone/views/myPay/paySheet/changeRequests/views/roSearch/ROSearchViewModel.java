package com.cccis.cccone.views.myPay.paySheet.changeRequests.views.roSearch;

import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.cccis.cccone.p002domainobjects.WorkfileSearchResult;
import com.cccis.cccone.views.home.home_main.quickSearch.QuickSearchItemViewModel;
import com.cccis.cccone.views.home.home_main.quickSearch.QuickSearchItems;
import com.cccis.cccone.views.home.home_main.quickSearch.QuickSearchType;
import com.cccis.cccone.views.home.home_main.quickSearch.QuickSearchViewModel;
import com.cccis.cccone.views.home.workfileSearch.viewModels.WorkfileSearchViewModel;
import com.cccis.framework.core.common.collections.Predicate;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.ArrayList;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: ROSearchViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001cH\u0016R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u001a\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000f0\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010\u0011\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000f0\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0015\u001a\u00020\u0016X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u001d"}, d2 = {"Lcom/cccis/cccone/views/myPay/paySheet/changeRequests/views/roSearch/ROSearchViewModel;", "Landroidx/lifecycle/ViewModel;", "Lcom/cccis/cccone/views/home/home_main/quickSearch/QuickSearchViewModel$Delegate;", "searchViewModel", "Lcom/cccis/cccone/views/home/workfileSearch/viewModels/WorkfileSearchViewModel;", "quickSearchViewModel", "Lcom/cccis/cccone/views/home/home_main/quickSearch/QuickSearchViewModel;", "<init>", "(Lcom/cccis/cccone/views/home/workfileSearch/viewModels/WorkfileSearchViewModel;Lcom/cccis/cccone/views/home/home_main/quickSearch/QuickSearchViewModel;)V", "getSearchViewModel", "()Lcom/cccis/cccone/views/home/workfileSearch/viewModels/WorkfileSearchViewModel;", "getQuickSearchViewModel", "()Lcom/cccis/cccone/views/home/home_main/quickSearch/QuickSearchViewModel;", "_items", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "", FirebaseAnalytics.Param.ITEMS, "Lkotlinx/coroutines/flow/StateFlow;", "getItems", "()Lkotlinx/coroutines/flow/StateFlow;", "searchTipCountThreshold", "", "getSearchTipCountThreshold", "()I", "onQuickSearchItemSelected", "", "item", "Lcom/cccis/cccone/views/home/home_main/quickSearch/QuickSearchItemViewModel;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ROSearchViewModel extends ViewModel implements QuickSearchViewModel.Delegate {
    public static final int $stable = 8;
    private final MutableStateFlow<List<Object>> _items;
    private final StateFlow<List<Object>> items;
    private final QuickSearchViewModel quickSearchViewModel;
    private final int searchTipCountThreshold;
    private final WorkfileSearchViewModel searchViewModel;

    public ROSearchViewModel(WorkfileSearchViewModel searchViewModel, QuickSearchViewModel quickSearchViewModel) {
        Intrinsics.checkNotNullParameter(searchViewModel, "searchViewModel");
        Intrinsics.checkNotNullParameter(quickSearchViewModel, "quickSearchViewModel");
        this.searchViewModel = searchViewModel;
        this.quickSearchViewModel = quickSearchViewModel;
        MutableStateFlow<List<Object>> MutableStateFlow = StateFlowKt.MutableStateFlow(CollectionsKt.emptyList());
        this._items = MutableStateFlow;
        this.items = FlowKt.asStateFlow(MutableStateFlow);
        this.searchTipCountThreshold = 20;
        searchViewModel.reset();
        quickSearchViewModel.setDelegate(this);
        quickSearchViewModel.setSearchPredicate(new Predicate() { // from class: com.cccis.cccone.views.myPay.paySheet.changeRequests.views.roSearch.ROSearchViewModel$$ExternalSyntheticLambda0
            @Override // com.cccis.framework.core.common.collections.Predicate
            public final boolean filter(Object obj) {
                return ROSearchViewModel._init_$lambda$0((WorkfileSearchResult) obj);
            }
        });
        List<QuickSearchItemViewModel> listCreateQuickSearchItems = QuickSearchItems.INSTANCE.createQuickSearchItems(quickSearchViewModel.getAppViewModel(), quickSearchViewModel.getWorkfileSearchService());
        ArrayList arrayList = new ArrayList();
        for (Object obj : listCreateQuickSearchItems) {
            QuickSearchItemViewModel quickSearchItemViewModel = (QuickSearchItemViewModel) obj;
            if (quickSearchItemViewModel.quickSearchType == QuickSearchType.ON_SITE || quickSearchItemViewModel.quickSearchType == QuickSearchType.MY_WORKFILES || quickSearchItemViewModel.quickSearchType == QuickSearchType.ALL_WORKFILES) {
                arrayList.add(obj);
            }
        }
        quickSearchViewModel.setItems(arrayList);
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new AnonymousClass3(null), 3, null);
    }

    public final WorkfileSearchViewModel getSearchViewModel() {
        return this.searchViewModel;
    }

    public final QuickSearchViewModel getQuickSearchViewModel() {
        return this.quickSearchViewModel;
    }

    public final StateFlow<List<Object>> getItems() {
        return this.items;
    }

    public final int getSearchTipCountThreshold() {
        return this.searchTipCountThreshold;
    }

    static final boolean _init_$lambda$0(WorkfileSearchResult workfileSearchResult) {
        String repairOrderNumber = workfileSearchResult.getRepairOrderNumber();
        return (repairOrderNumber == null || repairOrderNumber.length() == 0) ? false : true;
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.myPay.paySheet.changeRequests.views.roSearch.ROSearchViewModel$3, reason: invalid class name */
    /* JADX INFO: compiled from: ROSearchViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.myPay.paySheet.changeRequests.views.roSearch.ROSearchViewModel$3", f = "ROSearchViewModel.kt", i = {}, l = {40}, m = "invokeSuspend", n = {}, nl = {-1}, s = {}, v = 2)
    static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass3(Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ROSearchViewModel.this.new AnonymousClass3(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                StateFlow<List<ViewModel>> searchResultFlow = ROSearchViewModel.this.getSearchViewModel().getSearchResultFlow();
                final ROSearchViewModel rOSearchViewModel = ROSearchViewModel.this;
                this.label = 1;
                if (searchResultFlow.collect(new FlowCollector() { // from class: com.cccis.cccone.views.myPay.paySheet.changeRequests.views.roSearch.ROSearchViewModel.3.1
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((List<? extends ViewModel>) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(List<? extends ViewModel> list, Continuation<? super Unit> continuation) {
                        MutableStateFlow mutableStateFlow = rOSearchViewModel._items;
                        if (rOSearchViewModel.getSearchViewModel().getSearchTextFlow().getValue().length() == 0) {
                            list = CollectionsKt.listOf(rOSearchViewModel.getQuickSearchViewModel());
                        }
                        mutableStateFlow.setValue(list);
                        return Unit.INSTANCE;
                    }
                }, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            throw new KotlinNothingValueException();
        }
    }

    @Override // com.cccis.cccone.views.home.home_main.quickSearch.QuickSearchViewModel.Delegate
    public void onQuickSearchItemSelected(QuickSearchItemViewModel item) {
        Intrinsics.checkNotNullParameter(item, "item");
        WorkfileSearchViewModel workfileSearchViewModel = this.searchViewModel;
        String title = item.title;
        Intrinsics.checkNotNullExpressionValue(title, "title");
        workfileSearchViewModel.updateSearchCriteria(title, false);
    }
}
