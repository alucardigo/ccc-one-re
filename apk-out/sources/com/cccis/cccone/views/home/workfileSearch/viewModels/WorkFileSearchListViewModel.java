package com.cccis.cccone.views.home.workfileSearch.viewModels;

import android.text.TextUtils;
import com.cccis.cccone.app.AppViewModel;
import com.cccis.cccone.constants.EventNames;
import com.cccis.cccone.events.MruWorkfilesUpdatedEvent;
import com.cccis.cccone.p002domainobjects.RepairFacility;
import com.cccis.cccone.p002domainobjects.Repairer;
import com.cccis.cccone.p002domainobjects.Vehicle;
import com.cccis.cccone.p002domainobjects.WorkfileSearchResult;
import com.cccis.cccone.p002domainobjects.WorkfileSearchResults;
import com.cccis.cccone.services.location.LocationBasedDataUpdatedEvent;
import com.cccis.cccone.services.workfile.IMruSearchTermService;
import com.cccis.cccone.services.workfile.IMruWorkfilesService;
import com.cccis.cccone.services.workfile.IWorkfileSearchService;
import com.cccis.cccone.services.workfile.SearchTerm;
import com.cccis.cccone.services.workfile.events.NewWorkfileCreatedEvent;
import com.cccis.cccone.services.workfile.events.WorkfileSearchTimerEvent;
import com.cccis.cccone.views.home.workfileSearch.WorkfileSearchEngine;
import com.cccis.cccone.views.home.workfileSearch.events.SearchItemsUpdatedEvent;
import com.cccis.cccone.views.roSearch.RepairOrderSearchViewModelKt;
import com.cccis.cccone.views.workFile.events.WorkfileSaved;
import com.cccis.framework.core.android.async.CoroutineApplicationScope;
import com.cccis.framework.core.android.async.UIThreadExecutor;
import com.cccis.framework.core.common.analytics.IAnalyticsService;
import com.cccis.framework.core.common.api.Tracer;
import com.cccis.framework.core.common.collections.CollectionUtil;
import com.cccis.framework.core.common.objectmodel.Function1;
import com.cccis.framework.ui.android.ApplicationDialog;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.squareup.otto.Bus;
import com.squareup.otto.Subscribe;
import java.lang.ref.SoftReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import javax.inject.Inject;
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

/* JADX INFO: compiled from: WorkFileSearchListViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0094\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001;BA\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020'H\u0016J\u0010\u0010(\u001a\u00020%2\u0006\u0010&\u001a\u00020)H\u0007J\u0010\u0010*\u001a\u00020%2\u0006\u0010&\u001a\u00020+H\u0007J\u0010\u0010,\u001a\u00020%2\u0006\u0010&\u001a\u00020-H\u0007J\u0010\u0010.\u001a\u00020%2\u0006\u0010&\u001a\u00020/H\u0007J\u0006\u00100\u001a\u00020%J\u0016\u00101\u001a\u00020%2\u0006\u00102\u001a\u00020\u001e2\u0006\u00103\u001a\u000204J\u0010\u00105\u001a\u00020%2\u0006\u00106\u001a\u00020\u001aH\u0016J\b\u00107\u001a\u00020%H\u0016J\u0016\u00108\u001a\u00020%2\f\u00109\u001a\b\u0012\u0004\u0012\u00020\u001a0:H\u0002R\u0016\u0010\u0012\u001a\n \u0014*\u0004\u0018\u00010\u00130\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u0018\u0010\u0015\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00170\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u001b\u001a\u00060\u001cR\u00020\u0000X\u0082\u0004¢\u0006\u0002\n\u0000R(\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001e@DX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#¨\u0006<"}, d2 = {"Lcom/cccis/cccone/views/home/workfileSearch/viewModels/WorkFileSearchListViewModel;", "Lcom/cccis/cccone/views/home/workfileSearch/viewModels/MruWorkfilesViewModel;", "appViewModel", "Lcom/cccis/cccone/app/AppViewModel;", "eventBus", "Lcom/squareup/otto/Bus;", "applicationDialog", "Lcom/cccis/framework/ui/android/ApplicationDialog;", "analyticsService", "Lcom/cccis/framework/core/common/analytics/IAnalyticsService;", "workfileSearchService", "Lcom/cccis/cccone/services/workfile/IWorkfileSearchService;", "mruWorkfilesService", "Lcom/cccis/cccone/services/workfile/IMruWorkfilesService;", "mruSearchTermService", "Lcom/cccis/cccone/services/workfile/IMruSearchTermService;", "<init>", "(Lcom/cccis/cccone/app/AppViewModel;Lcom/squareup/otto/Bus;Lcom/cccis/framework/ui/android/ApplicationDialog;Lcom/cccis/framework/core/common/analytics/IAnalyticsService;Lcom/cccis/cccone/services/workfile/IWorkfileSearchService;Lcom/cccis/cccone/services/workfile/IMruWorkfilesService;Lcom/cccis/cccone/services/workfile/IMruSearchTermService;)V", "searchQueue", "Ljava/util/concurrent/ExecutorService;", "kotlin.jvm.PlatformType", "searchFutures", "", "Ljava/util/concurrent/Future;", "appDialog", "unfilteredWorkFiles", "Lcom/cccis/cccone/views/home/workfileSearch/viewModels/WorkFileSearchItemViewModel;", "analytics", "Lcom/cccis/cccone/views/home/workfileSearch/viewModels/WorkFileSearchListViewModel$Analytics;", "value", "", "searchText", "getSearchText", "()Ljava/lang/String;", "setSearchText", "(Ljava/lang/String;)V", "onSavedWorkfilesChanged", "", "event", "Lcom/cccis/cccone/events/MruWorkfilesUpdatedEvent;", "onWorkfileSaved", "Lcom/cccis/cccone/views/workFile/events/WorkfileSaved;", "onWorkfileSearchTimerEvent", "Lcom/cccis/cccone/services/workfile/events/WorkfileSearchTimerEvent;", "onLocationDataUpdated", "Lcom/cccis/cccone/services/location/LocationBasedDataUpdatedEvent;", "onNewWorkfileCreated", "Lcom/cccis/cccone/services/workfile/events/NewWorkfileCreatedEvent;", "loadWorkfiles", "searchAsync", "text", "shouldDelay", "", "onItemSelected", "item", "refreshContent", "fireSearchItemsUpdatedEvent", FirebaseAnalytics.Param.ITEMS, "", "Analytics", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class WorkFileSearchListViewModel extends MruWorkfilesViewModel {
    public static final int $stable = 8;
    private final Analytics analytics;
    private final IAnalyticsService analyticsService;
    private final ApplicationDialog appDialog;
    private final IMruSearchTermService mruSearchTermService;
    private final List<Future<?>> searchFutures;
    private final ExecutorService searchQueue;
    private String searchText;
    private final List<WorkFileSearchItemViewModel> unfilteredWorkFiles;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public WorkFileSearchListViewModel(AppViewModel appViewModel, Bus eventBus, ApplicationDialog applicationDialog, IAnalyticsService analyticsService, IWorkfileSearchService workfileSearchService, IMruWorkfilesService mruWorkfilesService, IMruSearchTermService mruSearchTermService) {
        super(appViewModel, eventBus, mruWorkfilesService, workfileSearchService);
        Intrinsics.checkNotNullParameter(appViewModel, "appViewModel");
        Intrinsics.checkNotNullParameter(eventBus, "eventBus");
        Intrinsics.checkNotNullParameter(applicationDialog, "applicationDialog");
        Intrinsics.checkNotNullParameter(analyticsService, "analyticsService");
        Intrinsics.checkNotNullParameter(workfileSearchService, "workfileSearchService");
        Intrinsics.checkNotNullParameter(mruWorkfilesService, "mruWorkfilesService");
        Intrinsics.checkNotNullParameter(mruSearchTermService, "mruSearchTermService");
        this.searchQueue = Executors.newFixedThreadPool(1);
        this.searchFutures = new ArrayList();
        this.analytics = new Analytics();
        setTileIdentifier("WorkFileSearchResult");
        this.unfilteredWorkFiles = new ArrayList();
        this.appDialog = applicationDialog;
        this.mruSearchTermService = mruSearchTermService;
        this.analyticsService = analyticsService;
        loadWorkfiles();
    }

    public final String getSearchText() {
        return this.searchText;
    }

    protected final void setSearchText(String str) {
        this.searchText = str;
    }

    @Override // com.cccis.cccone.views.home.workfileSearch.viewModels.MruWorkfilesViewModel
    public void onSavedWorkfilesChanged(MruWorkfilesUpdatedEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (TextUtils.isEmpty(this.searchText)) {
            loadRecentWorkfiles();
        }
    }

    @Subscribe
    public final void onWorkfileSaved(WorkfileSaved event) {
        Intrinsics.checkNotNullParameter(event, "event");
        IWorkfileSearchService workfileSearchService = getWorkfileSearchService();
        int i = event.getWorkfile().repairFacilityID;
        Long id = event.getWorkfile().id;
        Intrinsics.checkNotNullExpressionValue(id, "id");
        long jLongValue = id.longValue();
        Vehicle vehicleInfo = event.getWorkfile().vehicleInfo;
        Intrinsics.checkNotNullExpressionValue(vehicleInfo, "vehicleInfo");
        workfileSearchService.updateCachedSearchResultWithIdAndVehicle(i, jLongValue, vehicleInfo);
        refreshContent();
    }

    @Subscribe
    public final void onWorkfileSearchTimerEvent(WorkfileSearchTimerEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        refreshContent();
    }

    @Subscribe
    public final void onLocationDataUpdated(LocationBasedDataUpdatedEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        refreshContent();
    }

    @Subscribe
    public final void onNewWorkfileCreated(NewWorkfileCreatedEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        refreshContent();
    }

    public final void loadWorkfiles() {
        if (getDelegate() != null) {
            SoftReference<MruWorkfilesViewModel.Delegate> delegate = getDelegate();
            Intrinsics.checkNotNull(delegate);
            if (delegate.get() != null) {
                SoftReference<MruWorkfilesViewModel.Delegate> delegate2 = getDelegate();
                Intrinsics.checkNotNull(delegate2);
                MruWorkfilesViewModel.Delegate delegate3 = delegate2.get();
                Intrinsics.checkNotNull(delegate3);
                delegate3.willUpdateSearchItems();
            }
        }
        RepairFacility selectedRepairFacility = getAppViewModel().getSelectedRepairFacility();
        if (selectedRepairFacility == null) {
            this.appDialog.displayAlertBar("Cannot load workfiles because the selected Repair Facility is invalid.");
            return;
        }
        WorkfileSearchResults cachedSearchResults = getWorkfileSearchService().getCachedSearchResults(selectedRepairFacility.id);
        if (cachedSearchResults == null) {
            return;
        }
        final boolean zIsUserTechnician = getAppViewModel().isUserTechnician();
        final Repairer repairer = getAppViewModel().getRepairer();
        Intrinsics.checkNotNullExpressionValue(repairer, "getRepairer(...)");
        final int workerId = getAppViewModel().getWorkerId();
        Collection collectionSelect = CollectionUtil.select(cachedSearchResults.getSearchResults(), new Function1() { // from class: com.cccis.cccone.views.home.workfileSearch.viewModels.WorkFileSearchListViewModel$$ExternalSyntheticLambda2
            @Override // com.cccis.framework.core.common.objectmodel.Function1
            public final Object invoke(Object obj) {
                return WorkFileSearchListViewModel.loadWorkfiles$lambda$0(repairer, workerId, zIsUserTechnician, (WorkfileSearchResult) obj);
            }
        });
        Intrinsics.checkNotNull(collectionSelect, "null cannot be cast to non-null type kotlin.collections.List<com.cccis.cccone.views.home.workfileSearch.viewModels.WorkFileSearchItemViewModel>");
        this.unfilteredWorkFiles.clear();
        this.unfilteredWorkFiles.addAll((List) collectionSelect);
        if (getDelegate() != null) {
            SoftReference<MruWorkfilesViewModel.Delegate> delegate4 = getDelegate();
            Intrinsics.checkNotNull(delegate4);
            if (delegate4.get() != null) {
                SoftReference<MruWorkfilesViewModel.Delegate> delegate5 = getDelegate();
                Intrinsics.checkNotNull(delegate5);
                MruWorkfilesViewModel.Delegate delegate6 = delegate5.get();
                Intrinsics.checkNotNull(delegate6);
                delegate6.didUpdateSearchItems(getSearchItems());
            }
        }
    }

    static final WorkFileSearchItemViewModel loadWorkfiles$lambda$0(Repairer repairer, int i, boolean z, WorkfileSearchResult workfileSearchResult) {
        Intrinsics.checkNotNull(workfileSearchResult);
        return new WorkFileSearchItemViewModel(workfileSearchResult, repairer, i, z);
    }

    public final void searchAsync(final String text, final boolean shouldDelay) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.searchText = text;
        SoftReference<MruWorkfilesViewModel.Delegate> delegate = getDelegate();
        MruWorkfilesViewModel.Delegate delegate2 = delegate != null ? delegate.get() : null;
        if (delegate2 != null) {
            delegate2.willUpdateSearchItems();
        }
        ArrayList<Future> arrayList = new ArrayList(this.searchFutures);
        Tracer.traceDebugC(EventNames.Categories.EVENT_CATEGORY_NAME_SEARCH, "Will cancel %d futures", Integer.valueOf(arrayList.size()));
        for (Future future : arrayList) {
            future.cancel(true);
            this.searchFutures.remove(future);
            Tracer.traceDebugC(EventNames.Categories.EVENT_CATEGORY_NAME_SEARCH, "Cancelled a pending search request.", new Object[0]);
        }
        if (!TextUtils.isEmpty(text)) {
            setSearchLabelText(RepairOrderSearchViewModelKt.DEFAULT_RESULTS_LABEL);
            Runnable runnable = new Runnable() { // from class: com.cccis.cccone.views.home.workfileSearch.viewModels.WorkFileSearchListViewModel$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    WorkFileSearchListViewModel.searchAsync$lambda$0(shouldDelay, this, text);
                }
            };
            List<Future<?>> list = this.searchFutures;
            Future<?> futureSubmit = this.searchQueue.submit(runnable);
            Intrinsics.checkNotNullExpressionValue(futureSubmit, "submit(...)");
            list.add(futureSubmit);
            return;
        }
        setSearchLabelText("RECENT WORKFILES");
        loadRecentWorkfiles();
        SoftReference<MruWorkfilesViewModel.Delegate> delegate3 = getDelegate();
        MruWorkfilesViewModel.Delegate delegate4 = delegate3 != null ? delegate3.get() : null;
        if (delegate4 != null) {
            delegate4.didUpdateSearchItems(getSearchItems());
        }
        fireSearchItemsUpdatedEvent(getSearchItems());
    }

    static final void searchAsync$lambda$0(boolean z, final WorkFileSearchListViewModel workFileSearchListViewModel, String str) {
        boolean zInterrupted = Thread.interrupted();
        try {
            Thread.sleep(z ? 200L : 0L);
        } catch (InterruptedException unused) {
            Tracer.traceDebugC(EventNames.Categories.EVENT_CATEGORY_NAME_SEARCH, "Search Thread interrupted", new Object[0]);
            Thread.currentThread().interrupt();
            zInterrupted = true;
        }
        if (zInterrupted) {
            Tracer.traceDebugC(EventNames.Categories.EVENT_CATEGORY_NAME_SEARCH, "Search was cancelled.  Before Searching started.", new Object[0]);
            return;
        }
        final List<WorkFileSearchItemViewModel> listSearch = WorkfileSearchEngine.search(workFileSearchListViewModel.unfilteredWorkFiles, str);
        Intrinsics.checkNotNullExpressionValue(listSearch, "search(...)");
        if (Thread.interrupted()) {
            Tracer.traceDebugC(EventNames.Categories.EVENT_CATEGORY_NAME_SEARCH, "Search was cancelled.  After Searching finished.", new Object[0]);
            return;
        }
        SoftReference<MruWorkfilesViewModel.Delegate> delegate = workFileSearchListViewModel.getDelegate();
        final MruWorkfilesViewModel.Delegate delegate2 = delegate != null ? delegate.get() : null;
        if (delegate2 != null) {
            UIThreadExecutor.execute(new Runnable() { // from class: com.cccis.cccone.views.home.workfileSearch.viewModels.WorkFileSearchListViewModel$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    WorkFileSearchListViewModel.searchAsync$lambda$0$0(this.f$0, listSearch, delegate2);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void searchAsync$lambda$0$0(WorkFileSearchListViewModel workFileSearchListViewModel, List list, MruWorkfilesViewModel.Delegate delegate) {
        if (!Thread.interrupted()) {
            workFileSearchListViewModel.getSearchItems().clear();
            workFileSearchListViewModel.getSearchItems().addAll(list);
            delegate.didUpdateSearchItems(workFileSearchListViewModel.getSearchItems());
            workFileSearchListViewModel.fireSearchItemsUpdatedEvent(workFileSearchListViewModel.getSearchItems());
            return;
        }
        Tracer.traceDebugC(EventNames.Categories.EVENT_CATEGORY_NAME_SEARCH, "Search was cancelled.  Before notifying search complete.", new Object[0]);
    }

    @Override // com.cccis.cccone.views.home.workfileSearch.viewModels.MruWorkfilesViewModel
    public void onItemSelected(WorkFileSearchItemViewModel item) {
        Intrinsics.checkNotNullParameter(item, "item");
        this.analytics.trackSearch(item);
        if (!TextUtils.isEmpty(this.searchText)) {
            BuildersKt__Builders_commonKt.launch$default(CoroutineApplicationScope.INSTANCE.getDefaultThreadScope(), null, null, new AnonymousClass1(null), 3, null);
        }
        super.onItemSelected(item);
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.home.workfileSearch.viewModels.WorkFileSearchListViewModel$onItemSelected$1, reason: invalid class name */
    /* JADX INFO: compiled from: WorkFileSearchListViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.home.workfileSearch.viewModels.WorkFileSearchListViewModel$onItemSelected$1", f = "WorkFileSearchListViewModel.kt", i = {}, l = {198}, m = "invokeSuspend", n = {}, nl = {199}, s = {}, v = 2)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return WorkFileSearchListViewModel.this.new AnonymousClass1(continuation);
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
                    IMruSearchTermService iMruSearchTermService = WorkFileSearchListViewModel.this.mruSearchTermService;
                    String searchText = WorkFileSearchListViewModel.this.getSearchText();
                    Intrinsics.checkNotNull(searchText);
                    this.label = 1;
                    if (iMruSearchTermService.saveAsync(new SearchTerm(searchText), this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                Tracer.traceDebug("successfully saved a search term '%s'", WorkFileSearchListViewModel.this.getSearchText());
            } catch (Exception e) {
                Tracer.traceError(e, "Failed to save search term", new Object[0]);
            }
            return Unit.INSTANCE;
        }
    }

    @Override // com.cccis.cccone.views.home.workfileSearch.viewModels.MruWorkfilesViewModel, com.cccis.cccone.views.home.workfileSearch.viewModels.IWorkfileSearchBaseViewModel
    public void refreshContent() {
        super.refreshContent();
        loadWorkfiles();
        String str = this.searchText;
        if (str != null) {
            searchAsync(str, false);
        }
    }

    private final void fireSearchItemsUpdatedEvent(List<? extends WorkFileSearchItemViewModel> items) {
        getEventBus().post(new SearchItemsUpdatedEvent(items));
    }

    /* JADX INFO: compiled from: WorkFileSearchListViewModel.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0080\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/cccis/cccone/views/home/workfileSearch/viewModels/WorkFileSearchListViewModel$Analytics;", "", "<init>", "(Lcom/cccis/cccone/views/home/workfileSearch/viewModels/WorkFileSearchListViewModel;)V", "trackSearch", "", "item", "Lcom/cccis/cccone/views/home/workfileSearch/viewModels/WorkFileSearchItemViewModel;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public final class Analytics {
        public Analytics() {
        }

        public final void trackSearch(WorkFileSearchItemViewModel item) {
            List<String> searchMatchKeys;
            Intrinsics.checkNotNullParameter(item, "item");
            if (TextUtils.isEmpty(WorkFileSearchListViewModel.this.getSearchText()) || (searchMatchKeys = item.analytics.getSearchMatchKeys(WorkFileSearchListViewModel.this.getSearchText())) == null || searchMatchKeys.size() <= 0) {
                return;
            }
            WorkFileSearchListViewModel.this.analyticsService.mo11318trackEvent(EventNames.Categories.EVENT_CATEGORY_NAME_SEARCH, EventNames.EVENT_NAME_SEARCH_TEXT_BOX_BY_EVENT, TextUtils.join(", ", searchMatchKeys), Long.valueOf(WorkFileSearchListViewModel.this.getSearchItems().size()));
        }
    }
}
