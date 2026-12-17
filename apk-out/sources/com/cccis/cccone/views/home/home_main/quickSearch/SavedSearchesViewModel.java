package com.cccis.cccone.views.home.home_main.quickSearch;

import com.cccis.cccone.app.AppViewModel;
import com.cccis.cccone.constants.EventNames;
import com.cccis.cccone.events.MruSearchTermsUpdatedEvent;
import com.cccis.cccone.services.location.LocationBasedDataUpdatedEvent;
import com.cccis.cccone.services.workfile.IMruSearchTermService;
import com.cccis.cccone.services.workfile.IWorkfileSearchService;
import com.cccis.cccone.services.workfile.SearchTerm;
import com.cccis.cccone.views.home.workfileSearch.viewModels.IMRUItemUpdatedDelegate;
import com.cccis.framework.core.common.analytics.IAnalyticsService;
import com.cccis.framework.core.common.collections.CollectionUtil;
import com.cccis.framework.core.common.objectmodel.Function1;
import com.squareup.otto.Bus;
import com.squareup.otto.Subscribe;
import java.lang.ref.SoftReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SavedSearchesViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0004\b\u0007\u0018\u0000  2\u00020\u0001:\u0001 B1\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u000e\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0010J\u0012\u0010\u0014\u001a\u00020\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0007J\u0012\u0010\u0017\u001a\u00020\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u0018H\u0007J\u0010\u0010\u0019\u001a\u00020\u00122\u0006\u0010\u001a\u001a\u00020\u001bH\u0014J\u000e\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001dH\u0002J\b\u0010\u001e\u001a\u00020\u0012H\u0002J\b\u0010\u001f\u001a\u00020\u0012H\u0014R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0018\u0010\u000e\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0010\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006!"}, d2 = {"Lcom/cccis/cccone/views/home/home_main/quickSearch/SavedSearchesViewModel;", "Lcom/cccis/cccone/views/home/home_main/quickSearch/QuickSearchViewModel;", "mruSearchTermService", "Lcom/cccis/cccone/services/workfile/IMruSearchTermService;", "appViewModel", "Lcom/cccis/cccone/app/AppViewModel;", "analyticsService", "Lcom/cccis/framework/core/common/analytics/IAnalyticsService;", "workfileSearchService", "Lcom/cccis/cccone/services/workfile/IWorkfileSearchService;", "eventBus", "Lcom/squareup/otto/Bus;", "<init>", "(Lcom/cccis/cccone/services/workfile/IMruSearchTermService;Lcom/cccis/cccone/app/AppViewModel;Lcom/cccis/framework/core/common/analytics/IAnalyticsService;Lcom/cccis/cccone/services/workfile/IWorkfileSearchService;Lcom/squareup/otto/Bus;)V", "itemsUpdatedDelegate", "Ljava/lang/ref/SoftReference;", "Lcom/cccis/cccone/views/home/workfileSearch/viewModels/IMRUItemUpdatedDelegate;", "setItemsUpdatedDelegate", "", "delegate", "onLocationBasedDataUpdated", "event", "Lcom/cccis/cccone/services/location/LocationBasedDataUpdatedEvent;", "onSearchTermsUpdated", "Lcom/cccis/cccone/events/MruSearchTermsUpdatedEvent;", "trackAnalytics", "item", "Lcom/cccis/cccone/views/home/home_main/quickSearch/QuickSearchItemViewModel;", "createSavedSearches", "", "fireOnItemsUpdated", "onDispose", "Companion", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class SavedSearchesViewModel extends QuickSearchViewModel {
    private static final int MAX_SAVED_SEARCH_TERMS = 3;
    private final Bus eventBus;
    private SoftReference<IMRUItemUpdatedDelegate> itemsUpdatedDelegate;
    private final IMruSearchTermService mruSearchTermService;
    public static final int $stable = 8;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public SavedSearchesViewModel(IMruSearchTermService mruSearchTermService, AppViewModel appViewModel, IAnalyticsService analyticsService, IWorkfileSearchService workfileSearchService, Bus eventBus) {
        super(appViewModel, analyticsService, workfileSearchService);
        Intrinsics.checkNotNullParameter(mruSearchTermService, "mruSearchTermService");
        Intrinsics.checkNotNullParameter(appViewModel, "appViewModel");
        Intrinsics.checkNotNullParameter(analyticsService, "analyticsService");
        Intrinsics.checkNotNullParameter(workfileSearchService, "workfileSearchService");
        Intrinsics.checkNotNullParameter(eventBus, "eventBus");
        this.mruSearchTermService = mruSearchTermService;
        this.eventBus = eventBus;
        eventBus.register(this);
        setItems(createSavedSearches());
    }

    public final void setItemsUpdatedDelegate(IMRUItemUpdatedDelegate delegate) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.itemsUpdatedDelegate = new SoftReference<>(delegate);
    }

    @Subscribe
    public final void onLocationBasedDataUpdated(LocationBasedDataUpdatedEvent event) {
        this.mruSearchTermService.fireMruWorkfilesUpdatedEvent();
    }

    @Subscribe
    public final void onSearchTermsUpdated(MruSearchTermsUpdatedEvent event) {
        setItems(createSavedSearches());
        fireOnItemsUpdated();
    }

    @Override // com.cccis.cccone.views.home.home_main.quickSearch.QuickSearchViewModel
    protected void trackAnalytics(QuickSearchItemViewModel item) {
        Intrinsics.checkNotNullParameter(item, "item");
        getAnalyticsService().mo11317trackEvent(EventNames.Categories.EVENT_CATEGORY_NAME_SEARCH, EventNames.EVENT_NAME_RECENT_SEARCH_TERM_SELECTED, "");
    }

    private final List<QuickSearchItemViewModel> createSavedSearches() {
        ArrayList arrayList = new ArrayList(this.mruSearchTermService.getItems());
        ArrayList arrayList2 = new ArrayList(3);
        if (arrayList.size() >= 3) {
            arrayList2.addAll(arrayList.subList(0, 3));
        } else {
            arrayList2.addAll(arrayList);
        }
        Collection collectionSelect = CollectionUtil.select(arrayList2, new Function1() { // from class: com.cccis.cccone.views.home.home_main.quickSearch.SavedSearchesViewModel$$ExternalSyntheticLambda0
            @Override // com.cccis.framework.core.common.objectmodel.Function1
            public final Object invoke(Object obj) {
                return SavedSearchesViewModel.createSavedSearches$lambda$0((SearchTerm) obj);
            }
        });
        Intrinsics.checkNotNull(collectionSelect, "null cannot be cast to non-null type kotlin.collections.List<com.cccis.cccone.views.home.home_main.quickSearch.QuickSearchItemViewModel>");
        return (List) collectionSelect;
    }

    static final QuickSearchItemViewModel createSavedSearches$lambda$0(SearchTerm searchTerm) {
        Intrinsics.checkNotNull(searchTerm);
        return new QuickSearchItemViewModel(searchTerm);
    }

    private final void fireOnItemsUpdated() {
        SoftReference<IMRUItemUpdatedDelegate> softReference = this.itemsUpdatedDelegate;
        if (softReference != null) {
            Intrinsics.checkNotNull(softReference);
            if (softReference.get() != null) {
                SoftReference<IMRUItemUpdatedDelegate> softReference2 = this.itemsUpdatedDelegate;
                Intrinsics.checkNotNull(softReference2);
                IMRUItemUpdatedDelegate iMRUItemUpdatedDelegate = softReference2.get();
                Intrinsics.checkNotNull(iMRUItemUpdatedDelegate);
                iMRUItemUpdatedDelegate.onItemsUpdated();
            }
        }
    }

    @Override // com.cccis.cccone.views.home.viewModels.TileViewModel
    protected void onDispose() {
        this.eventBus.unregister(this);
        this.itemsUpdatedDelegate = null;
        super.onDispose();
    }
}
