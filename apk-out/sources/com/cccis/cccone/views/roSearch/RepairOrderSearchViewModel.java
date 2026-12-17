package com.cccis.cccone.views.roSearch;

import androidx.compose.runtime.SnapshotStateKt;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.cccis.cccone.app.AppViewModel;
import com.cccis.cccone.p002domainobjects.RepairFacility;
import com.cccis.cccone.p002domainobjects.Repairer;
import com.cccis.cccone.p002domainobjects.WorkfileSearchResult;
import com.cccis.cccone.p002domainobjects.WorkfileSearchResults;
import com.cccis.cccone.services.workfile.IWorkfileSearchService;
import com.cccis.cccone.views.common.roSearch.NoRepairOrderResultsViewModel;
import com.cccis.cccone.views.common.roSearch.RoSearchResultsModel;
import com.cccis.cccone.views.home.home_main.quickSearch.QuickSearchItemViewModel;
import com.cccis.cccone.views.home.home_main.quickSearch.QuickSearchItems;
import com.cccis.cccone.views.home.home_main.quickSearch.QuickSearchType;
import com.cccis.cccone.views.home.workfileSearch.WorkfileSearchEngine;
import com.cccis.cccone.views.home.workfileSearch.viewModels.WorkFileSearchItemViewModel;
import com.cccis.framework.core.common.analytics.IAnalyticsService;
import com.cccis.framework.core.common.api.Tracer;
import com.cccis.framework.core.common.exceptions.CCCBusinessLogicException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: RepairOrderSearchViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\b\u0010$\u001a\u00020%H\u0002J\b\u0010&\u001a\u00020'H\u0002J\u0010\u0010(\u001a\u00020'2\u0006\u0010)\u001a\u00020\u001aH\u0016J\u0010\u0010*\u001a\u00020'2\u0006\u0010+\u001a\u00020,H\u0016J\b\u0010-\u001a\u00020'H\u0002J\u001e\u0010.\u001a\u00020'2\u0006\u0010/\u001a\u00020\u001a2\f\u00100\u001a\b\u0012\u0004\u0012\u00020\u001f0\rH\u0002J\b\u00101\u001a\u00020'H\u0002J\u000e\u00102\u001a\u00020'H\u0082@¢\u0006\u0002\u00103J\u0010\u00104\u001a\u00020'2\u0006\u00105\u001a\u000206H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r0\fX\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r0\u0010X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0013\u001a\u00020\u0014X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0017\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\r0\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0018\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\r0\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001a0\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0010X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0012R\u0014\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020!X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\"\u001a\u00020\u0014¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0016¨\u00067"}, d2 = {"Lcom/cccis/cccone/views/roSearch/RepairOrderSearchViewModel;", "Landroidx/lifecycle/ViewModel;", "Lcom/cccis/cccone/views/roSearch/IRoSearchModel;", "appViewModel", "Lcom/cccis/cccone/app/AppViewModel;", "analyticsService", "Lcom/cccis/framework/core/common/analytics/IAnalyticsService;", "workfileSearchService", "Lcom/cccis/cccone/services/workfile/IWorkfileSearchService;", "<init>", "(Lcom/cccis/cccone/app/AppViewModel;Lcom/cccis/framework/core/common/analytics/IAnalyticsService;Lcom/cccis/cccone/services/workfile/IWorkfileSearchService;)V", "_itemSections", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "", "itemSections", "Lkotlinx/coroutines/flow/StateFlow;", "getItemSections", "()Lkotlinx/coroutines/flow/StateFlow;", "searchTipCountThreshold", "", "getSearchTipCountThreshold", "()I", "_searchResultsFlow", "searchResultsFlow", "_searchTextFlow", "", "searchTextFlow", "getSearchTextFlow", "unfilteredWorkFiles", "", "Lcom/cccis/cccone/views/home/workfileSearch/viewModels/WorkFileSearchItemViewModel;", "quickSearchModel", "Lcom/cccis/cccone/views/roSearch/RepairOrderQuickSearchModel;", "repairFacilityId", "getRepairFacilityId", "getEmptyResultsSections", "Lcom/cccis/cccone/views/common/roSearch/NoRepairOrderResultsViewModel;", "resetAndReload", "", "updateSearchCriteria", "searchCriteria", "onQuickSearchItemSelected", "item", "Lcom/cccis/cccone/views/home/home_main/quickSearch/QuickSearchItemViewModel;", "executeAsyncSearch", "updateResults", "queryText", "results", "loadCachedWorkfiles", "loadRemoteWorkfiles", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "saveSearchResults", "searchResults", "Lcom/cccis/cccone/domainobjects/WorkfileSearchResults;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class RepairOrderSearchViewModel extends ViewModel implements IRoSearchModel {
    public static final int $stable = 8;
    private final MutableStateFlow<List<Object>> _itemSections;
    private final MutableStateFlow<List<ViewModel>> _searchResultsFlow;
    private final MutableStateFlow<String> _searchTextFlow;
    private final IAnalyticsService analyticsService;
    private final AppViewModel appViewModel;
    private final StateFlow<List<Object>> itemSections;
    private final RepairOrderQuickSearchModel quickSearchModel;
    private final int repairFacilityId;
    private final StateFlow<List<ViewModel>> searchResultsFlow;
    private final StateFlow<String> searchTextFlow;
    private final int searchTipCountThreshold;
    private final List<WorkFileSearchItemViewModel> unfilteredWorkFiles;
    private final IWorkfileSearchService workfileSearchService;

    /* JADX INFO: renamed from: com.cccis.cccone.views.roSearch.RepairOrderSearchViewModel$loadRemoteWorkfiles$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: RepairOrderSearchViewModel.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.roSearch.RepairOrderSearchViewModel", f = "RepairOrderSearchViewModel.kt", i = {}, l = {141}, m = "loadRemoteWorkfiles", n = {}, nl = {142}, s = {}, v = 2)
    static final class C11141 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C11141(Continuation<? super C11141> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RepairOrderSearchViewModel.this.loadRemoteWorkfiles(this);
        }
    }

    public RepairOrderSearchViewModel(AppViewModel appViewModel, IAnalyticsService analyticsService, IWorkfileSearchService workfileSearchService) {
        Intrinsics.checkNotNullParameter(appViewModel, "appViewModel");
        Intrinsics.checkNotNullParameter(analyticsService, "analyticsService");
        Intrinsics.checkNotNullParameter(workfileSearchService, "workfileSearchService");
        this.appViewModel = appViewModel;
        this.analyticsService = analyticsService;
        this.workfileSearchService = workfileSearchService;
        MutableStateFlow<List<Object>> MutableStateFlow = StateFlowKt.MutableStateFlow(CollectionsKt.emptyList());
        this._itemSections = MutableStateFlow;
        this.itemSections = FlowKt.asStateFlow(MutableStateFlow);
        this.searchTipCountThreshold = 20;
        MutableStateFlow<List<ViewModel>> MutableStateFlow2 = StateFlowKt.MutableStateFlow(CollectionsKt.emptyList());
        this._searchResultsFlow = MutableStateFlow2;
        this.searchResultsFlow = FlowKt.asStateFlow(MutableStateFlow2);
        MutableStateFlow<String> MutableStateFlow3 = StateFlowKt.MutableStateFlow("");
        this._searchTextFlow = MutableStateFlow3;
        this.searchTextFlow = FlowKt.asStateFlow(MutableStateFlow3);
        this.unfilteredWorkFiles = SnapshotStateKt.mutableStateListOf();
        RepairFacility selectedRepairFacility = appViewModel.getSelectedRepairFacility();
        Intrinsics.checkNotNull(selectedRepairFacility);
        this.repairFacilityId = selectedRepairFacility.id;
        List<QuickSearchItemViewModel> listCreateQuickSearchItems = QuickSearchItems.INSTANCE.createQuickSearchItems(appViewModel, workfileSearchService);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listCreateQuickSearchItems) {
            QuickSearchItemViewModel quickSearchItemViewModel = (QuickSearchItemViewModel) obj;
            if (quickSearchItemViewModel.quickSearchType != QuickSearchType.ARRIVED_TODAY && quickSearchItemViewModel.quickSearchType != QuickSearchType.SCHEDULED_OUT_TODAY) {
                arrayList.add(obj);
            }
        }
        this.quickSearchModel = new RepairOrderQuickSearchModel(arrayList, new AnonymousClass2(this));
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new AnonymousClass3(null), 3, null);
        resetAndReload();
    }

    @Override // com.cccis.cccone.views.roSearch.IRoSearchModel
    public StateFlow<List<Object>> getItemSections() {
        return this.itemSections;
    }

    @Override // com.cccis.cccone.views.roSearch.IRoSearchModel
    public int getSearchTipCountThreshold() {
        return this.searchTipCountThreshold;
    }

    @Override // com.cccis.cccone.views.roSearch.IRoSearchModel
    public StateFlow<String> getSearchTextFlow() {
        return this.searchTextFlow;
    }

    public final int getRepairFacilityId() {
        return this.repairFacilityId;
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.roSearch.RepairOrderSearchViewModel$2, reason: invalid class name */
    /* JADX INFO: compiled from: RepairOrderSearchViewModel.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function1<QuickSearchItemViewModel, Unit> {
        AnonymousClass2(Object obj) {
            super(1, obj, RepairOrderSearchViewModel.class, "onQuickSearchItemSelected", "onQuickSearchItemSelected(Lcom/cccis/cccone/views/home/home_main/quickSearch/QuickSearchItemViewModel;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(QuickSearchItemViewModel quickSearchItemViewModel) {
            invoke2(quickSearchItemViewModel);
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(QuickSearchItemViewModel p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            ((RepairOrderSearchViewModel) this.receiver).onQuickSearchItemSelected(p0);
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.roSearch.RepairOrderSearchViewModel$3, reason: invalid class name */
    /* JADX INFO: compiled from: RepairOrderSearchViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.roSearch.RepairOrderSearchViewModel$3", f = "RepairOrderSearchViewModel.kt", i = {}, l = {69}, m = "invokeSuspend", n = {}, nl = {-1}, s = {}, v = 2)
    static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass3(Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return RepairOrderSearchViewModel.this.new AnonymousClass3(continuation);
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
                StateFlow stateFlow = RepairOrderSearchViewModel.this.searchResultsFlow;
                final RepairOrderSearchViewModel repairOrderSearchViewModel = RepairOrderSearchViewModel.this;
                this.label = 1;
                if (stateFlow.collect(new FlowCollector() { // from class: com.cccis.cccone.views.roSearch.RepairOrderSearchViewModel.3.1
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((List<? extends ViewModel>) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(List<? extends ViewModel> list, Continuation<? super Unit> continuation) {
                        Integer numBoxInt;
                        if (list.isEmpty() || !(CollectionsKt.first((List) list) instanceof RoSearchResultsModel)) {
                            numBoxInt = null;
                        } else {
                            Object objFirst = CollectionsKt.first((List<? extends Object>) list);
                            Intrinsics.checkNotNull(objFirst, "null cannot be cast to non-null type com.cccis.cccone.views.common.roSearch.RoSearchResultsModel");
                            numBoxInt = Boxing.boxInt(((RoSearchResultsModel) objFirst).getSearchItems().size());
                        }
                        MutableStateFlow mutableStateFlow = repairOrderSearchViewModel._itemSections;
                        if (repairOrderSearchViewModel.getSearchTextFlow().getValue().length() == 0) {
                            list = CollectionsKt.listOf(repairOrderSearchViewModel.quickSearchModel);
                        } else if (numBoxInt == null || numBoxInt.intValue() <= 0) {
                            list = CollectionsKt.listOf(repairOrderSearchViewModel.getEmptyResultsSections());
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

    /* JADX INFO: Access modifiers changed from: private */
    public final NoRepairOrderResultsViewModel getEmptyResultsSections() {
        return new NoRepairOrderResultsViewModel();
    }

    private final void resetAndReload() {
        this._searchTextFlow.setValue("");
        loadCachedWorkfiles();
    }

    @Override // com.cccis.cccone.views.roSearch.IRoSearchModel
    public void updateSearchCriteria(String searchCriteria) {
        Intrinsics.checkNotNullParameter(searchCriteria, "searchCriteria");
        this._searchTextFlow.setValue(searchCriteria);
        executeAsyncSearch();
    }

    @Override // com.cccis.cccone.views.roSearch.IRoSearchModel
    public void onQuickSearchItemSelected(QuickSearchItemViewModel item) {
        Intrinsics.checkNotNullParameter(item, "item");
        String title = item.title;
        Intrinsics.checkNotNullExpressionValue(title, "title");
        updateSearchCriteria(title);
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.roSearch.RepairOrderSearchViewModel$executeAsyncSearch$1, reason: invalid class name */
    /* JADX INFO: compiled from: RepairOrderSearchViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.roSearch.RepairOrderSearchViewModel$executeAsyncSearch$1", f = "RepairOrderSearchViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return RepairOrderSearchViewModel.this.new AnonymousClass1(continuation);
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
            String value = RepairOrderSearchViewModel.this.getSearchTextFlow().getValue();
            Tracer.traceDebug("executing search for query: " + value, new Object[0]);
            List<WorkFileSearchItemViewModel> listSearch = WorkfileSearchEngine.search(RepairOrderSearchViewModel.this.unfilteredWorkFiles, value);
            Intrinsics.checkNotNullExpressionValue(listSearch, "search(...)");
            RepairOrderSearchViewModel.this.updateResults(value, listSearch);
            return Unit.INSTANCE;
        }
    }

    private final void executeAsyncSearch() {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new AnonymousClass1(null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateResults(String queryText, List<? extends WorkFileSearchItemViewModel> results) {
        Tracer.traceDebug("updating search results, query=`" + queryText + "`, item-count=" + results.size(), new Object[0]);
        this._searchResultsFlow.setValue(CollectionsKt.listOf(new RoSearchResultsModel(results, RepairOrderSearchViewModelKt.DEFAULT_RESULTS_LABEL)));
    }

    private final void loadCachedWorkfiles() {
        WorkfileSearchResults cachedSearchResults = this.workfileSearchService.getCachedSearchResults(this.repairFacilityId);
        if (cachedSearchResults == null) {
            Tracer.traceWarning("cannot load Workfiles, cached results null.", new Object[0]);
        } else {
            saveSearchResults(cachedSearchResults);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object loadRemoteWorkfiles(Continuation<? super Unit> continuation) throws CCCBusinessLogicException {
        C11141 c11141;
        if (continuation instanceof C11141) {
            c11141 = (C11141) continuation;
            if ((c11141.label & Integer.MIN_VALUE) != 0) {
                c11141.label -= Integer.MIN_VALUE;
            } else {
                c11141 = new C11141(continuation);
            }
        } else {
            c11141 = new C11141(continuation);
        }
        Object objSearchAsync = c11141.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c11141.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objSearchAsync);
            IWorkfileSearchService iWorkfileSearchService = this.workfileSearchService;
            int i2 = this.repairFacilityId;
            c11141.label = 1;
            objSearchAsync = iWorkfileSearchService.searchAsync(i2, c11141);
            if (objSearchAsync == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objSearchAsync);
        }
        WorkfileSearchResults workfileSearchResults = (WorkfileSearchResults) objSearchAsync;
        if (workfileSearchResults == null) {
            Tracer.traceWarning("cannot load Workfiles, remote results null", new Object[0]);
            return Unit.INSTANCE;
        }
        saveSearchResults(workfileSearchResults);
        return Unit.INSTANCE;
    }

    private final void saveSearchResults(WorkfileSearchResults searchResults) {
        boolean zIsUserTechnician = this.appViewModel.isUserTechnician();
        Repairer repairer = this.appViewModel.getRepairer();
        Intrinsics.checkNotNullExpressionValue(repairer, "getRepairer(...)");
        int workerId = this.appViewModel.getWorkerId();
        List<WorkfileSearchResult> searchResults2 = searchResults.getSearchResults();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(searchResults2, 10));
        Iterator<T> it = searchResults2.iterator();
        while (it.hasNext()) {
            arrayList.add(new WorkFileSearchItemViewModel((WorkfileSearchResult) it.next(), repairer, workerId, zIsUserTechnician));
        }
        this.unfilteredWorkFiles.clear();
        this.unfilteredWorkFiles.addAll(arrayList);
    }
}
