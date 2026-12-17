package com.cccis.cccone.views.home.workfileSearch.viewModels;

import com.cccis.cccone.app.AppViewModel;
import com.cccis.cccone.events.MruWorkfilesUpdatedEvent;
import com.cccis.cccone.p002domainobjects.Repairer;
import com.cccis.cccone.p002domainobjects.WorkfileSearchResult;
import com.cccis.cccone.services.location.LocationBasedDataUpdatedEvent;
import com.cccis.cccone.services.workfile.IMruWorkfilesService;
import com.cccis.cccone.services.workfile.IWorkfileSearchService;
import com.cccis.cccone.services.workfile.MruWorkfilesLoadedFromDisk;
import com.cccis.cccone.services.workfile.WorkfileMetaData;
import com.cccis.cccone.views.common.ViewScope;
import com.cccis.framework.core.common.collections.CollectionUtil;
import com.cccis.framework.core.common.objectmodel.Function1;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.squareup.otto.Bus;
import com.squareup.otto.Subscribe;
import java.lang.ref.SoftReference;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MruWorkfilesViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@ViewScope
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0017\u0018\u00002\u00020\u0001:\u0001*B)\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001eH\u0007J\u0010\u0010\u001f\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020 H\u0017J\b\u0010!\u001a\u00020\u001cH\u0016J\u0010\u0010\"\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020#H\u0007J\u0010\u0010\u0013\u001a\u00020\u001c2\b\u0010$\u001a\u0004\u0018\u00010\u0010J\b\u0010%\u001a\u00020\u001cH\u0004J\u0010\u0010&\u001a\u00020\u001c2\u0006\u0010'\u001a\u00020(H\u0016J\b\u0010)\u001a\u00020\u001cH\u0014R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\"\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000fX\u0094\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0015\u001a\u00020\u0016X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001a¨\u0006+"}, d2 = {"Lcom/cccis/cccone/views/home/workfileSearch/viewModels/MruWorkfilesViewModel;", "Lcom/cccis/cccone/views/home/workfileSearch/viewModels/WorkfileSearchBaseViewModel;", "appViewModel", "Lcom/cccis/cccone/app/AppViewModel;", "eventBus", "Lcom/squareup/otto/Bus;", "mruWorkfilesService", "Lcom/cccis/cccone/services/workfile/IMruWorkfilesService;", "workfileSearchService", "Lcom/cccis/cccone/services/workfile/IWorkfileSearchService;", "<init>", "(Lcom/cccis/cccone/app/AppViewModel;Lcom/squareup/otto/Bus;Lcom/cccis/cccone/services/workfile/IMruWorkfilesService;Lcom/cccis/cccone/services/workfile/IWorkfileSearchService;)V", "getEventBus", "()Lcom/squareup/otto/Bus;", "delegate", "Ljava/lang/ref/SoftReference;", "Lcom/cccis/cccone/views/home/workfileSearch/viewModels/MruWorkfilesViewModel$Delegate;", "getDelegate", "()Ljava/lang/ref/SoftReference;", "setDelegate", "(Ljava/lang/ref/SoftReference;)V", "searchLabelText", "", "getSearchLabelText", "()Ljava/lang/String;", "setSearchLabelText", "(Ljava/lang/String;)V", "onLocationBasedDataUpdated", "", "event", "Lcom/cccis/cccone/services/location/LocationBasedDataUpdatedEvent;", "onSavedWorkfilesChanged", "Lcom/cccis/cccone/events/MruWorkfilesUpdatedEvent;", "refreshContent", "onMruWorkfilesLoadedFromDisk", "Lcom/cccis/cccone/services/workfile/MruWorkfilesLoadedFromDisk;", "newDelegate", "loadRecentWorkfiles", "onItemSelected", "item", "Lcom/cccis/cccone/views/home/workfileSearch/viewModels/WorkFileSearchItemViewModel;", "onDispose", "Delegate", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class MruWorkfilesViewModel extends WorkfileSearchBaseViewModel {
    public static final int $stable = 8;
    private SoftReference<Delegate> delegate;
    private final Bus eventBus;
    private final IMruWorkfilesService mruWorkfilesService;
    private String searchLabelText;

    /* JADX INFO: compiled from: MruWorkfilesViewModel.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\u0016\u0010\u0005\u001a\u00020\u00032\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H&¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/views/home/workfileSearch/viewModels/MruWorkfilesViewModel$Delegate;", "", "willUpdateSearchItems", "", "updateWasCanceled", "didUpdateSearchItems", FirebaseAnalytics.Param.ITEMS, "", "Lcom/cccis/cccone/views/home/workfileSearch/viewModels/WorkFileSearchItemViewModel;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public interface Delegate {
        void didUpdateSearchItems(List<? extends WorkFileSearchItemViewModel> items);

        void updateWasCanceled();

        void willUpdateSearchItems();
    }

    public void onItemSelected(WorkFileSearchItemViewModel item) {
        Intrinsics.checkNotNullParameter(item, "item");
    }

    @Override // com.cccis.cccone.views.home.workfileSearch.viewModels.IWorkfileSearchBaseViewModel
    public void refreshContent() {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public MruWorkfilesViewModel(AppViewModel appViewModel, Bus eventBus, IMruWorkfilesService mruWorkfilesService, IWorkfileSearchService workfileSearchService) {
        super(workfileSearchService, appViewModel);
        Intrinsics.checkNotNullParameter(appViewModel, "appViewModel");
        Intrinsics.checkNotNullParameter(eventBus, "eventBus");
        Intrinsics.checkNotNullParameter(mruWorkfilesService, "mruWorkfilesService");
        Intrinsics.checkNotNullParameter(workfileSearchService, "workfileSearchService");
        this.searchLabelText = "RECENT WORKFILES";
        setTileIdentifier("MRUWorkFileSearchResult");
        this.mruWorkfilesService = mruWorkfilesService;
        this.eventBus = eventBus;
        eventBus.register(this);
        loadRecentWorkfiles();
    }

    public final Bus getEventBus() {
        return this.eventBus;
    }

    protected SoftReference<Delegate> getDelegate() {
        return this.delegate;
    }

    protected void setDelegate(SoftReference<Delegate> softReference) {
        this.delegate = softReference;
    }

    public final String getSearchLabelText() {
        return this.searchLabelText;
    }

    public final void setSearchLabelText(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.searchLabelText = str;
    }

    @Subscribe
    public final void onLocationBasedDataUpdated(LocationBasedDataUpdatedEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.mruWorkfilesService.fireMruWorkfilesUpdatedEvent();
    }

    @Subscribe
    public void onSavedWorkfilesChanged(MruWorkfilesUpdatedEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        loadRecentWorkfiles();
    }

    @Subscribe
    public final void onMruWorkfilesLoadedFromDisk(MruWorkfilesLoadedFromDisk event) {
        Intrinsics.checkNotNullParameter(event, "event");
        loadRecentWorkfiles();
    }

    public final void setDelegate(Delegate newDelegate) {
        setDelegate(newDelegate == null ? null : new SoftReference<>(newDelegate));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0021  */
    protected final void loadRecentWorkfiles() {
        Delegate delegate;
        if (getDelegate() != null) {
            SoftReference<Delegate> delegate2 = getDelegate();
            Intrinsics.checkNotNull(delegate2);
            if (delegate2.get() != null) {
                SoftReference<Delegate> delegate3 = getDelegate();
                Intrinsics.checkNotNull(delegate3);
                delegate = delegate3.get();
            } else {
                delegate = null;
            }
        } else {
            delegate = null;
        }
        if (delegate != null) {
            delegate.willUpdateSearchItems();
        }
        List<WorkfileMetaData> items = this.mruWorkfilesService.getItems();
        final boolean zIsUserTechnician = getAppViewModel().isUserTechnician();
        final Repairer repairer = getAppViewModel().getRepairer();
        Intrinsics.checkNotNullExpressionValue(repairer, "getRepairer(...)");
        final int workerId = getAppViewModel().getWorkerId();
        getSearchItems().clear();
        if (items.isEmpty()) {
            getSearchItems().add(new NoRecentResultsViewModel(new WorkfileSearchResult(0L, null, null, null, null, null, false, null, null, null, null, null, null, null, null, null, null, null, 262143, null), new Repairer(), zIsUserTechnician));
        } else {
            getSearchItems().addAll(CollectionUtil.select(items, new Function1() { // from class: com.cccis.cccone.views.home.workfileSearch.viewModels.MruWorkfilesViewModel$$ExternalSyntheticLambda0
                @Override // com.cccis.framework.core.common.objectmodel.Function1
                public final Object invoke(Object obj) {
                    return MruWorkfilesViewModel.loadRecentWorkfiles$lambda$0(zIsUserTechnician, repairer, workerId, (WorkfileMetaData) obj);
                }
            }));
        }
        if (delegate != null) {
            delegate.didUpdateSearchItems(getSearchItems());
        }
    }

    static final WorkFileSearchItemViewModel loadRecentWorkfiles$lambda$0(boolean z, Repairer repairer, int i, WorkfileMetaData input) {
        Intrinsics.checkNotNullParameter(input, "input");
        return new WorkFileSearchItemViewModel(input.toSearchResult(z), repairer, i, z);
    }

    @Override // com.cccis.cccone.views.home.viewModels.TileViewModel
    protected void onDispose() {
        this.eventBus.unregister(this);
        super.onDispose();
    }
}
