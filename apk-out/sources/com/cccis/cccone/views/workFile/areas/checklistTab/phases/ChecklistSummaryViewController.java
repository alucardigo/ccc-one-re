package com.cccis.cccone.views.workFile.areas.checklistTab.phases;

import android.app.Activity;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import android.widget.ExpandableListView;
import com.cccis.cccone.app.ui.viewControllers.ActivityViewController;
import com.cccis.cccone.p002domainobjects.SopItemType;
import com.cccis.cccone.p002domainobjects.WorkFileSopItem;
import com.cccis.cccone.views.workFile.WorkfileActivity;
import com.cccis.cccone.views.workFile.areas.checklistTab.CaptureChecklistPhotoEvent;
import com.cccis.cccone.views.workFile.areas.checklistTab.ChecklistMenuItemFactory;
import com.cccis.cccone.views.workFile.areas.checklistTab.WorkfileChecklistTabViewControllerKt;
import com.cccis.cccone.views.workFile.areas.checklistTab.WorkfileChecklistTabViewModel;
import com.cccis.cccone.views.workFile.areas.checklistTab.events.ChecklistSopItemUpdatedEvent;
import com.cccis.cccone.views.workFile.areas.checklistTab.phases.viewModels.ChecklistItemsViewModelBase;
import com.cccis.cccone.views.workFile.areas.checklistTab.photoCapture.ChecklistPhotoCaptureController;
import com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.common.ISopItemsService;
import com.cccis.cccone.views.workFile.areas.checklistTab.sopItems.ChecklistItemMenuDelegate;
import com.cccis.cccone.views.workFile.areas.checklistTab.sopItems.ChecklistSopItemModel;
import com.cccis.cccone.views.workFile.areas.checklistTab.sopItems.ChecklistSopItemsListModel;
import com.cccis.cccone.views.workFile.areas.checklistTab.sopItems.SopItemUnauthorizedCell;
import com.cccis.cccone.views.workFile.areas.checklistTab.sopItems.swipe.CellActionInfo;
import com.cccis.cccone.views.workFile.areas.checklistTab.sopItems.swipe.CellActionSide;
import com.cccis.cccone.views.workFile.areas.checklistTab.sopItems.swipe.SopItemCell;
import com.cccis.cccone.views.workFile.areas.tasks.TaskCell;
import com.cccis.cccone.views.workFile.areas.tasks.viewModels.WorkfileTaskItemViewModel;
import com.cccis.cccone.views.workFile.areas.tasksTab.viewModels.TasksListUpdated;
import com.cccis.framework.core.android.net.NetworkConnectivityService;
import com.cccis.framework.core.common.api.Tracer;
import com.cccis.framework.core.common.exceptions.CCCException;
import com.cccis.framework.core.common.ui.ViewModel;
import com.cccis.framework.ui.ExpandableListDataSource;
import com.cccis.framework.ui.ExpandableListDataSourceKt;
import com.cccis.framework.ui.android.INavigationController;
import com.google.android.gms.analytics.ecommerce.Promotion;
import com.squareup.otto.Bus;
import com.squareup.otto.Subscribe;
import java.lang.ref.WeakReference;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: ChecklistSummaryViewController.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000à\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u00042\u00020\u00052\u00020\u00062\u00020\u00072\u00020\bB?\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u000e\u0010\r\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0001\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011¢\u0006\u0004\b\u0012\u0010\u0013J\b\u0010;\u001a\u00020<H\u0014J\b\u0010=\u001a\u00020<H\u0014J\u0010\u0010>\u001a\u00020<2\u0006\u0010\t\u001a\u00020\u0002H\u0016J\u0010\u0010?\u001a\u00020<2\u0006\u0010\t\u001a\u00020\u0002H\u0016J\b\u0010@\u001a\u00020<H\u0002J\b\u0010A\u001a\u00020<H\u0002J\b\u0010B\u001a\u00020<H\u0002J\u0010\u0010C\u001a\u00020<2\u0006\u0010D\u001a\u00020EH\u0007J\u0010\u0010F\u001a\u00020<2\u0006\u0010D\u001a\u00020GH\u0007J\u0010\u0010H\u001a\u00020<2\u0006\u0010D\u001a\u00020IH\u0007J\u0006\u0010J\u001a\u00020<J\b\u0010K\u001a\u00020<H\u0016J0\u0010L\u001a\u00020M2\u0006\u0010\r\u001a\u00020N2\u0006\u0010O\u001a\u00020P2\u0006\u0010Q\u001a\u00020R2\u0006\u0010S\u001a\u00020R2\u0006\u0010T\u001a\u00020UH\u0016J(\u0010V\u001a\u00020M2\u0006\u0010\r\u001a\u00020N2\u0006\u0010O\u001a\u00020P2\u0006\u0010Q\u001a\u00020R2\u0006\u0010T\u001a\u00020UH\u0016J\u0010\u0010W\u001a\u00020<2\u0006\u0010\u001d\u001a\u00020\u001cH\u0016J\u0018\u0010X\u001a\u00020<2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010Y\u001a\u00020ZH\u0016J\u0010\u0010[\u001a\u00020<2\u0006\u0010\\\u001a\u00020]H\u0016J\u0014\u0010^\u001a\u00020<2\n\u0010\\\u001a\u0006\u0012\u0002\b\u00030_H\u0002J\u0006\u0010`\u001a\u00020<J\u0018\u0010a\u001a\u00020<2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010Y\u001a\u00020ZH\u0016J\u0010\u0010b\u001a\u00020<2\u0006\u0010c\u001a\u00020dH\u0002J\b\u0010e\u001a\u00020<H\u0002J\u0012\u0010f\u001a\u00020<2\b\u0010g\u001a\u0004\u0018\u00010hH\u0016J\u0010\u0010i\u001a\u00020<2\u0006\u0010j\u001a\u00020hH\u0016J\n\u0010m\u001a\u0004\u0018\u00010lH\u0002J\u0012\u0010n\u001a\u00020<2\b\u0010o\u001a\u0004\u0018\u00010lH\u0002J\u0006\u0010p\u001a\u00020<J\b\u0010q\u001a\u00020<H\u0014J\u0010\u0010r\u001a\u00020<2\u0006\u0010s\u001a\u00020dH\u0016J\u0010\u0010t\u001a\u00020<2\u0006\u0010s\u001a\u00020dH\u0016J\u0010\u0010u\u001a\u00020<2\u0006\u0010s\u001a\u00020dH\u0016J\u0010\u0010v\u001a\u00020<2\u0006\u0010s\u001a\u00020dH\u0016J\u0010\u0010w\u001a\u00020<2\u0006\u0010s\u001a\u00020dH\u0016J\u0010\u0010x\u001a\u00020<2\u0006\u0010s\u001a\u00020dH\u0016J\u0010\u0010y\u001a\u00020<2\u0006\u0010s\u001a\u00020dH\u0016R\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082.¢\u0006\u0002\n\u0000R\u0016\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u001c\u0018\u00010\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R(\u0010\u001e\u001a\u0004\u0018\u00010\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c8B@BX\u0082\u000e¢\u0006\f\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u001e\u0010#\u001a\u00020$8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\u001e\u0010)\u001a\u00020*8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R\u001e\u0010/\u001a\u0002008\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b1\u00102\"\u0004\b3\u00104R\u001e\u00105\u001a\u0002068\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R\u0010\u0010k\u001a\u0004\u0018\u00010lX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006z"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/checklistTab/phases/ChecklistSummaryViewController;", "Lcom/cccis/cccone/app/ui/viewControllers/ActivityViewController;", "Landroid/app/Activity;", "Lcom/cccis/cccone/views/workFile/areas/checklistTab/phases/WorkfileChecklistSummaryView;", "Landroid/widget/ExpandableListView$OnChildClickListener;", "Landroid/widget/ExpandableListView$OnGroupClickListener;", "Lcom/cccis/cccone/views/workFile/areas/checklistTab/sopItems/swipe/SopItemCell$Delegate;", "Lcom/cccis/cccone/views/workFile/areas/tasks/TaskCell$Delegate;", "Lcom/cccis/cccone/views/workFile/areas/checklistTab/sopItems/ChecklistItemMenuDelegate;", "activity", Promotion.ACTION_VIEW, "navigator", "Lcom/cccis/framework/ui/android/INavigationController;", "parent", "delegate", "Lcom/cccis/cccone/views/workFile/areas/checklistTab/phases/ChecklistSummaryDelegate;", "coroutineScope", "Lkotlinx/coroutines/CoroutineScope;", "<init>", "(Landroid/app/Activity;Lcom/cccis/cccone/views/workFile/areas/checklistTab/phases/WorkfileChecklistSummaryView;Lcom/cccis/framework/ui/android/INavigationController;Lcom/cccis/cccone/app/ui/viewControllers/ActivityViewController;Lcom/cccis/cccone/views/workFile/areas/checklistTab/phases/ChecklistSummaryDelegate;Lkotlinx/coroutines/CoroutineScope;)V", "getDelegate", "()Lcom/cccis/cccone/views/workFile/areas/checklistTab/phases/ChecklistSummaryDelegate;", "sopItemsViewModel", "Lcom/cccis/cccone/views/workFile/areas/checklistTab/sopItems/ChecklistSopItemsListModel;", "itemPhotoCaptureController", "Lcom/cccis/cccone/views/workFile/areas/checklistTab/photoCapture/ChecklistPhotoCaptureController;", "cellRef", "Ljava/lang/ref/WeakReference;", "Lcom/cccis/cccone/views/workFile/areas/checklistTab/sopItems/swipe/SopItemCell;", "cell", "lastSelectedCell", "getLastSelectedCell", "()Lcom/cccis/cccone/views/workFile/areas/checklistTab/sopItems/swipe/SopItemCell;", "setLastSelectedCell", "(Lcom/cccis/cccone/views/workFile/areas/checklistTab/sopItems/swipe/SopItemCell;)V", "checklistViewModel", "Lcom/cccis/cccone/views/workFile/areas/checklistTab/WorkfileChecklistTabViewModel;", "getChecklistViewModel", "()Lcom/cccis/cccone/views/workFile/areas/checklistTab/WorkfileChecklistTabViewModel;", "setChecklistViewModel", "(Lcom/cccis/cccone/views/workFile/areas/checklistTab/WorkfileChecklistTabViewModel;)V", "sopItemsService", "Lcom/cccis/cccone/views/workFile/areas/checklistTab/sopItemDetail/common/ISopItemsService;", "getSopItemsService", "()Lcom/cccis/cccone/views/workFile/areas/checklistTab/sopItemDetail/common/ISopItemsService;", "setSopItemsService", "(Lcom/cccis/cccone/views/workFile/areas/checklistTab/sopItemDetail/common/ISopItemsService;)V", "networkService", "Lcom/cccis/framework/core/android/net/NetworkConnectivityService;", "getNetworkService", "()Lcom/cccis/framework/core/android/net/NetworkConnectivityService;", "setNetworkService", "(Lcom/cccis/framework/core/android/net/NetworkConnectivityService;)V", "eventBus", "Lcom/squareup/otto/Bus;", "getEventBus", "()Lcom/squareup/otto/Bus;", "setEventBus", "(Lcom/squareup/otto/Bus;)V", "run", "", "onActivated", "onActivityResumed", "onActivityPaused", "resetLayout", "resumeDelegates", "clearDelegates", "onCaptureChecklistPhoto", "event", "Lcom/cccis/cccone/views/workFile/areas/checklistTab/CaptureChecklistPhotoEvent;", "onWorkfileSopItemUpdated", "Lcom/cccis/cccone/views/workFile/areas/checklistTab/events/ChecklistSopItemUpdatedEvent;", "onTasksListUpdated", "Lcom/cccis/cccone/views/workFile/areas/tasksTab/viewModels/TasksListUpdated;", "reloadPhasesData", "deselectSelectedCells", "onChildClick", "", "Landroid/widget/ExpandableListView;", "v", "Landroid/view/View;", "groupPosition", "", "childPosition", "id", "", "onGroupClick", "onCellTapped", "onCellActionTapped", "cellActionInfo", "Lcom/cccis/cccone/views/workFile/areas/checklistTab/sopItems/swipe/CellActionInfo;", "onTaskCellTapped", "viewModel", "Lcom/cccis/cccone/views/workFile/areas/tasks/viewModels/WorkfileTaskItemViewModel;", "onViewModelSelected", "Lcom/cccis/framework/core/common/ui/ViewModel;", "scrollToTop", "onCellSwipedCompletely", "removeItem", "itemViewModel", "Lcom/cccis/cccone/views/workFile/areas/checklistTab/sopItems/ChecklistSopItemModel;", "setupNavBarDetection", "onRestoreInstanceState", "savedInstanceState", "Landroid/os/Bundle;", "onSaveInstanceState", "outBundle", "expandableListSavedState", "Lcom/cccis/framework/ui/ExpandableListDataSource$SavedState;", "saveExpandableListSavedState", "restoreExpandableListSavedState", "savedState", "restoreExpandedState", "onDispose", "showWorkfileMenuFor", "itemModel", "displayPhotoCapture", "addPhotosFromLibrary", "displayHistoryView", "displayNoteDetailView", "displayDetailView", "updateWithReverseStatus", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ChecklistSummaryViewController extends ActivityViewController<Activity, WorkfileChecklistSummaryView> implements ExpandableListView.OnChildClickListener, ExpandableListView.OnGroupClickListener, SopItemCell.Delegate, TaskCell.Delegate, ChecklistItemMenuDelegate {
    public static final int $stable = 8;
    private WeakReference<SopItemCell> cellRef;

    @Inject
    public WorkfileChecklistTabViewModel checklistViewModel;
    private final CoroutineScope coroutineScope;
    private final ChecklistSummaryDelegate delegate;

    @Inject
    public Bus eventBus;
    private ExpandableListDataSource.SavedState expandableListSavedState;
    private ChecklistPhotoCaptureController itemPhotoCaptureController;

    @Inject
    public NetworkConnectivityService networkService;

    @Inject
    public ISopItemsService sopItemsService;
    private ChecklistSopItemsListModel sopItemsViewModel;

    public final ChecklistSummaryDelegate getDelegate() {
        return this.delegate;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChecklistSummaryViewController(Activity activity, WorkfileChecklistSummaryView view, INavigationController navigator, ActivityViewController<?, ?> parent, ChecklistSummaryDelegate delegate, CoroutineScope coroutineScope) {
        super(activity, view, navigator, parent);
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(navigator, "navigator");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        Intrinsics.checkNotNullParameter(coroutineScope, "coroutineScope");
        this.delegate = delegate;
        this.coroutineScope = coroutineScope;
    }

    private final void setLastSelectedCell(SopItemCell sopItemCell) {
        if (sopItemCell != null) {
            this.cellRef = new WeakReference<>(sopItemCell);
        }
    }

    private final SopItemCell getLastSelectedCell() {
        WeakReference<SopItemCell> weakReference = this.cellRef;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    public final WorkfileChecklistTabViewModel getChecklistViewModel() {
        WorkfileChecklistTabViewModel workfileChecklistTabViewModel = this.checklistViewModel;
        if (workfileChecklistTabViewModel != null) {
            return workfileChecklistTabViewModel;
        }
        Intrinsics.throwUninitializedPropertyAccessException("checklistViewModel");
        return null;
    }

    public final void setChecklistViewModel(WorkfileChecklistTabViewModel workfileChecklistTabViewModel) {
        Intrinsics.checkNotNullParameter(workfileChecklistTabViewModel, "<set-?>");
        this.checklistViewModel = workfileChecklistTabViewModel;
    }

    public final ISopItemsService getSopItemsService() {
        ISopItemsService iSopItemsService = this.sopItemsService;
        if (iSopItemsService != null) {
            return iSopItemsService;
        }
        Intrinsics.throwUninitializedPropertyAccessException("sopItemsService");
        return null;
    }

    public final void setSopItemsService(ISopItemsService iSopItemsService) {
        Intrinsics.checkNotNullParameter(iSopItemsService, "<set-?>");
        this.sopItemsService = iSopItemsService;
    }

    public final NetworkConnectivityService getNetworkService() {
        NetworkConnectivityService networkConnectivityService = this.networkService;
        if (networkConnectivityService != null) {
            return networkConnectivityService;
        }
        Intrinsics.throwUninitializedPropertyAccessException("networkService");
        return null;
    }

    public final void setNetworkService(NetworkConnectivityService networkConnectivityService) {
        Intrinsics.checkNotNullParameter(networkConnectivityService, "<set-?>");
        this.networkService = networkConnectivityService;
    }

    public final Bus getEventBus() {
        Bus bus = this.eventBus;
        if (bus != null) {
            return bus;
        }
        Intrinsics.throwUninitializedPropertyAccessException("eventBus");
        return null;
    }

    public final void setEventBus(Bus bus) {
        Intrinsics.checkNotNullParameter(bus, "<set-?>");
        this.eventBus = bus;
    }

    @Override // com.cccis.framework.ui.android.ViewController
    protected void run() throws Exception {
        ((WorkfileChecklistSummaryView) this.view).setDataSource(getChecklistViewModel().getPhasesData());
        ((WorkfileChecklistSummaryView) this.view).setSopItemCellDelegate(this);
        ((WorkfileChecklistSummaryView) this.view).getListView().setOnGroupClickListener(this);
        ((WorkfileChecklistSummaryView) this.view).getListView().setOnChildClickListener(this);
        ChecklistSopItemsListModel checklistSopItemsListModel = new ChecklistSopItemsListModel(getChecklistViewModel().getSopPhases(), getSopItemsService(), getEventBus(), this, this.coroutineScope);
        this.sopItemsViewModel = checklistSopItemsListModel;
        inject(checklistSopItemsListModel, getDaggerComponent());
        TActivity tactivity = this.activity;
        ChecklistSopItemsListModel checklistSopItemsListModel2 = this.sopItemsViewModel;
        ChecklistPhotoCaptureController checklistPhotoCaptureController = null;
        if (checklistSopItemsListModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sopItemsViewModel");
            checklistSopItemsListModel2 = null;
        }
        ChecklistPhotoCaptureController checklistPhotoCaptureController2 = new ChecklistPhotoCaptureController(tactivity, checklistSopItemsListModel2);
        this.itemPhotoCaptureController = checklistPhotoCaptureController2;
        addViewController(checklistPhotoCaptureController2);
        ChecklistPhotoCaptureController checklistPhotoCaptureController3 = this.itemPhotoCaptureController;
        if (checklistPhotoCaptureController3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("itemPhotoCaptureController");
        } else {
            checklistPhotoCaptureController = checklistPhotoCaptureController3;
        }
        checklistPhotoCaptureController.execute();
        onRestoreInstanceState(this.savedInstanceState);
        setupNavBarDetection();
    }

    @Override // com.cccis.cccone.app.ui.viewControllers.ActivityViewController, com.cccis.framework.ui.android.ViewController
    protected void onActivated() {
        super.onActivated();
        ChecklistSummaryExpandableListAdapter listAdapter = ((WorkfileChecklistSummaryView) this.view).getListAdapter();
        if (listAdapter != null) {
            listAdapter.notifyDataSetChanged();
        }
        resetLayout();
    }

    @Override // com.cccis.cccone.app.ui.viewControllers.ActivityViewController, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (activity instanceof WorkfileActivity) {
            resetLayout();
        }
    }

    @Override // com.cccis.cccone.app.ui.viewControllers.ActivityViewController, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (activity instanceof WorkfileActivity) {
            clearDelegates();
        }
    }

    private final void resetLayout() {
        resumeDelegates();
        SopItemCell lastSelectedCell = getLastSelectedCell();
        if (lastSelectedCell != null) {
            lastSelectedCell.resetLayout();
        }
    }

    private final void resumeDelegates() {
        ((WorkfileChecklistSummaryView) this.view).setTaskCellDelegate(this);
        ((WorkfileChecklistSummaryView) this.view).setSopItemCellDelegate(this);
    }

    private final void clearDelegates() {
        ((WorkfileChecklistSummaryView) this.view).setTaskCellDelegate(null);
        ((WorkfileChecklistSummaryView) this.view).setSopItemCellDelegate(null);
    }

    @Subscribe
    public final void onCaptureChecklistPhoto(CaptureChecklistPhotoEvent event) throws CCCException {
        Intrinsics.checkNotNullParameter(event, "event");
        ChecklistSopItemsListModel checklistSopItemsListModel = this.sopItemsViewModel;
        ChecklistPhotoCaptureController checklistPhotoCaptureController = null;
        if (checklistSopItemsListModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sopItemsViewModel");
            checklistSopItemsListModel = null;
        }
        checklistSopItemsListModel.setSelectedItem(event.getSopItemModel());
        ChecklistPhotoCaptureController checklistPhotoCaptureController2 = this.itemPhotoCaptureController;
        if (checklistPhotoCaptureController2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("itemPhotoCaptureController");
        } else {
            checklistPhotoCaptureController = checklistPhotoCaptureController2;
        }
        checklistPhotoCaptureController.capturePhoto(event.getCaptureSource());
    }

    @Subscribe
    public final void onWorkfileSopItemUpdated(ChecklistSopItemUpdatedEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        try {
            ChecklistSopItemsListModel checklistSopItemsListModel = this.sopItemsViewModel;
            if (checklistSopItemsListModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("sopItemsViewModel");
                checklistSopItemsListModel = null;
            }
            checklistSopItemsListModel.applyFilter(getChecklistViewModel().getCurrentFilter());
            ChecklistSummaryExpandableListAdapter listAdapter = ((WorkfileChecklistSummaryView) this.view).getListAdapter();
            if (listAdapter != null) {
                listAdapter.notifyDataSetChanged();
            }
        } catch (Throwable th) {
            Tracer.traceError(th, "Failed to refresh UI after a Checklist Item was updated.", new Object[0]);
        }
    }

    @Subscribe
    public final void onTasksListUpdated(TasksListUpdated event) {
        Intrinsics.checkNotNullParameter(event, "event");
        ChecklistSopItemsListModel checklistSopItemsListModel = this.sopItemsViewModel;
        if (checklistSopItemsListModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sopItemsViewModel");
            checklistSopItemsListModel = null;
        }
        checklistSopItemsListModel.reloadSopItems(getChecklistViewModel().getSopPhases());
        ChecklistSummaryExpandableListAdapter listAdapter = ((WorkfileChecklistSummaryView) this.view).getListAdapter();
        if (listAdapter != null) {
            listAdapter.notifyDataSetChanged();
        }
    }

    public final void reloadPhasesData() {
        saveExpandableListSavedState();
        ((WorkfileChecklistSummaryView) this.view).setDataSource(getChecklistViewModel().getPhasesData());
        restoreExpandableListSavedState(this.expandableListSavedState);
        ChecklistSopItemsListModel checklistSopItemsListModel = this.sopItemsViewModel;
        ChecklistSopItemsListModel checklistSopItemsListModel2 = null;
        if (checklistSopItemsListModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sopItemsViewModel");
            checklistSopItemsListModel = null;
        }
        checklistSopItemsListModel.reloadSopItems(getChecklistViewModel().getSopPhases());
        ChecklistSopItemsListModel checklistSopItemsListModel3 = this.sopItemsViewModel;
        if (checklistSopItemsListModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sopItemsViewModel");
        } else {
            checklistSopItemsListModel2 = checklistSopItemsListModel3;
        }
        checklistSopItemsListModel2.applyFilter(getChecklistViewModel().getCurrentFilter());
        ChecklistSummaryExpandableListAdapter listAdapter = ((WorkfileChecklistSummaryView) this.view).getListAdapter();
        if (listAdapter != null) {
            listAdapter.notifyDataSetChanged();
        }
    }

    @Override // com.cccis.cccone.views.workFile.areas.checklistTab.sopItems.swipe.SopItemCell.Delegate
    public void deselectSelectedCells() {
        ((WorkfileChecklistSummaryView) this.view).deselectSelectedCells();
    }

    @Override // android.widget.ExpandableListView.OnChildClickListener
    public boolean onChildClick(ExpandableListView parent, View v, int groupPosition, int childPosition, long id) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(v, "v");
        if (v instanceof SopItemUnauthorizedCell) {
            ((WorkfileChecklistSummaryView) this.view).onUnauthedCellTapped((SopItemUnauthorizedCell) v);
            return true;
        }
        ViewModel<?> child = ((WorkfileChecklistSummaryView) this.view).requireListAdapter().getChild(groupPosition, childPosition);
        if (child != null) {
            onViewModelSelected(child);
        }
        return true;
    }

    @Override // android.widget.ExpandableListView.OnGroupClickListener
    public boolean onGroupClick(ExpandableListView parent, View v, int groupPosition, long id) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(v, "v");
        ChecklistItemsViewModelBase<?, ?> group = ((WorkfileChecklistSummaryView) this.view).requireListAdapter().getGroup(groupPosition);
        if (group == null) {
            return false;
        }
        group.setExpanded(!parent.isGroupExpanded(groupPosition));
        return false;
    }

    @Override // com.cccis.cccone.views.workFile.areas.checklistTab.sopItems.swipe.SopItemCell.Delegate
    public void onCellTapped(SopItemCell cell) {
        ChecklistItemsViewModelBase<?, ?> groupForChild;
        Intrinsics.checkNotNullParameter(cell, "cell");
        ChecklistSummaryExpandableListAdapter checklistSummaryExpandableListAdapterRequireListAdapter = ((WorkfileChecklistSummaryView) this.view).requireListAdapter();
        ChecklistSopItemModel viewModel = cell.getViewModel();
        if (viewModel == null || (groupForChild = checklistSummaryExpandableListAdapterRequireListAdapter.getGroupForChild(viewModel)) == null) {
            return;
        }
        onChildClick(((WorkfileChecklistSummaryView) this.view).getListView(), cell, checklistSummaryExpandableListAdapterRequireListAdapter.getIndexForGroup(groupForChild), CollectionsKt.indexOf((List<? extends ChecklistSopItemModel>) groupForChild.getFilteredItems(), viewModel), viewModel.getRepairOrderSopItemID());
    }

    @Override // com.cccis.cccone.views.workFile.areas.checklistTab.sopItems.swipe.SopItemCell.Delegate
    public void onCellActionTapped(SopItemCell cell, CellActionInfo cellActionInfo) {
        Intrinsics.checkNotNullParameter(cell, "cell");
        Intrinsics.checkNotNullParameter(cellActionInfo, "cellActionInfo");
        onCellSwipedCompletely(cell, cellActionInfo);
    }

    @Override // com.cccis.cccone.views.workFile.areas.tasks.TaskCell.Delegate
    public void onTaskCellTapped(WorkfileTaskItemViewModel viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        ((WorkfileChecklistSummaryView) this.view).setTaskCellDelegate(null);
        this.delegate.editTask(viewModel.requireWorkerTask());
    }

    private final void onViewModelSelected(ViewModel<?> viewModel) {
        if (viewModel instanceof ChecklistSopItemModel) {
            ChecklistSopItemsListModel checklistSopItemsListModel = this.sopItemsViewModel;
            if (checklistSopItemsListModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("sopItemsViewModel");
                checklistSopItemsListModel = null;
            }
            if (checklistSopItemsListModel.onItemSelected((ChecklistSopItemModel) viewModel)) {
                ((WorkfileChecklistSummaryView) this.view).setSopItemCellDelegate(null);
                return;
            }
            return;
        }
        if (viewModel instanceof WorkfileTaskItemViewModel) {
            ((WorkfileChecklistSummaryView) this.view).setSopItemCellDelegate(null);
            ((WorkfileChecklistSummaryView) this.view).onTaskCellTapped((WorkfileTaskItemViewModel) viewModel);
        }
    }

    public final void scrollToTop() {
        ((WorkfileChecklistSummaryView) this.view).getListView().smoothScrollToPosition(0);
    }

    @Override // com.cccis.cccone.views.workFile.areas.checklistTab.sopItems.swipe.SopItemCell.Delegate
    public void onCellSwipedCompletely(final SopItemCell cell, CellActionInfo cellActionInfo) {
        Intrinsics.checkNotNullParameter(cell, "cell");
        Intrinsics.checkNotNullParameter(cellActionInfo, "cellActionInfo");
        setLastSelectedCell(cell);
        final ChecklistSopItemModel viewModel = cell.getViewModel();
        if (viewModel != null) {
            if (getNetworkService().isDeviceOnline() && (viewModel.getSopItemType() == SopItemType.Checkbox || ((viewModel.getSopItemType() == SopItemType.YesNo && cellActionInfo.side == CellActionSide.Left) || (viewModel.getSopItemType() == SopItemType.PassFail && cellActionInfo.side == CellActionSide.Left)))) {
                cell.showOverlay();
            }
            ChecklistSopItemsListModel checklistSopItemsListModel = this.sopItemsViewModel;
            if (checklistSopItemsListModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("sopItemsViewModel");
                checklistSopItemsListModel = null;
            }
            checklistSopItemsListModel.onItemSwipedCompletelyAsync(viewModel, cellActionInfo, new Function0() { // from class: com.cccis.cccone.views.workFile.areas.checklistTab.phases.ChecklistSummaryViewController$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return ChecklistSummaryViewController.onCellSwipedCompletely$lambda$0(viewModel, this, cell);
                }
            }, new Function1() { // from class: com.cccis.cccone.views.workFile.areas.checklistTab.phases.ChecklistSummaryViewController$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ChecklistSummaryViewController.onCellSwipedCompletely$lambda$1(viewModel, this, cell, (Throwable) obj);
                }
            });
        }
    }

    static final Unit onCellSwipedCompletely$lambda$0(ChecklistSopItemModel checklistSopItemModel, ChecklistSummaryViewController checklistSummaryViewController, SopItemCell sopItemCell) {
        checklistSopItemModel.setIsSavingComplete();
        ChecklistSopItemsListModel checklistSopItemsListModel = checklistSummaryViewController.sopItemsViewModel;
        if (checklistSopItemsListModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sopItemsViewModel");
            checklistSopItemsListModel = null;
        }
        if (checklistSopItemsListModel.isDeleteAllowed(checklistSopItemModel, checklistSummaryViewController.getChecklistViewModel().getCurrentFilter())) {
            checklistSummaryViewController.removeItem(checklistSopItemModel);
        }
        sopItemCell.resetLayout();
        return Unit.INSTANCE;
    }

    static final Unit onCellSwipedCompletely$lambda$1(ChecklistSopItemModel checklistSopItemModel, ChecklistSummaryViewController checklistSummaryViewController, final SopItemCell sopItemCell, Throwable ex) {
        Intrinsics.checkNotNullParameter(ex, "ex");
        checklistSopItemModel.setIsSavingComplete();
        checklistSummaryViewController.appDialog.displayError(ex, "Failed to update the checklist item", null, new DialogInterface.OnDismissListener() { // from class: com.cccis.cccone.views.workFile.areas.checklistTab.phases.ChecklistSummaryViewController$$ExternalSyntheticLambda0
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                sopItemCell.resetLayout();
            }
        });
        return Unit.INSTANCE;
    }

    private final void removeItem(ChecklistSopItemModel itemViewModel) {
        List<?> filteredItems;
        ChecklistSummaryExpandableListAdapter listAdapter = ((WorkfileChecklistSummaryView) this.view).getListAdapter();
        if (listAdapter != null) {
            ChecklistItemsViewModelBase<?, ?> groupForChild = listAdapter.getGroupForChild(itemViewModel);
            if (groupForChild != null && (filteredItems = groupForChild.getFilteredItems()) != null) {
                TypeIntrinsics.asMutableCollection(filteredItems).remove(itemViewModel);
            }
            listAdapter.notifyDataSetChanged();
        }
    }

    private final void setupNavBarDetection() {
        ChecklistMenuItemFactory menuItemsFactory = this.delegate.getMenuItemsFactory();
        TView view = this.view;
        Intrinsics.checkNotNullExpressionValue(view, "view");
        menuItemsFactory.setupNavBarDetection((WorkfileChecklistSummaryView) view);
    }

    @Override // com.cccis.cccone.app.ui.viewControllers.ActivityViewController
    public void onRestoreInstanceState(Bundle savedInstanceState) throws Exception {
        ExpandableListDataSource.SavedState savedState;
        super.onRestoreInstanceState(savedInstanceState);
        if (savedInstanceState != null && (savedState = (ExpandableListDataSource.SavedState) savedInstanceState.getParcelable(WorkfileChecklistTabViewControllerKt.CHECKLIST_GROUPS_KEY)) != null) {
            restoreExpandableListSavedState(savedState);
        }
        if (savedInstanceState != null) {
            int i = savedInstanceState.getInt(WorkfileChecklistTabViewControllerKt.CHECKLIST_SELECTED_SOP_ITEM_ID_KEY);
            ChecklistSopItemsListModel checklistSopItemsListModel = this.sopItemsViewModel;
            if (checklistSopItemsListModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("sopItemsViewModel");
                checklistSopItemsListModel = null;
            }
            checklistSopItemsListModel.setSelectedItem(getChecklistViewModel().getSopItem(i));
        }
    }

    @Override // com.cccis.cccone.app.ui.viewControllers.ActivityViewController
    public void onSaveInstanceState(Bundle outBundle) {
        WorkFileSopItem item;
        Intrinsics.checkNotNullParameter(outBundle, "outBundle");
        outBundle.putParcelable(WorkfileChecklistTabViewControllerKt.CHECKLIST_GROUPS_KEY, saveExpandableListSavedState());
        ChecklistSopItemsListModel checklistSopItemsListModel = this.sopItemsViewModel;
        if (checklistSopItemsListModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sopItemsViewModel");
            checklistSopItemsListModel = null;
        }
        ChecklistSopItemModel selectedItem = checklistSopItemsListModel.getSelectedItem();
        if (selectedItem != null && (item = selectedItem.getItem()) != null) {
            outBundle.putInt(WorkfileChecklistTabViewControllerKt.CHECKLIST_SELECTED_SOP_ITEM_ID_KEY, item.sopItemID);
        }
        super.onSaveInstanceState(outBundle);
    }

    private final ExpandableListDataSource.SavedState saveExpandableListSavedState() {
        ExpandableListDataSource.SavedState saveState;
        ChecklistSummaryExpandableListAdapter listAdapter = ((WorkfileChecklistSummaryView) this.view).getListAdapter();
        if (listAdapter != null && (saveState = listAdapter.getSaveState(((WorkfileChecklistSummaryView) this.view).getListView())) != null) {
            this.expandableListSavedState = saveState;
        }
        return this.expandableListSavedState;
    }

    private final void restoreExpandableListSavedState(ExpandableListDataSource.SavedState savedState) {
        ChecklistSummaryExpandableListAdapter listAdapter;
        if (savedState == null || (listAdapter = ((WorkfileChecklistSummaryView) this.view).getListAdapter()) == null) {
            return;
        }
        ExpandableListDataSourceKt.restoreState(((WorkfileChecklistSummaryView) this.view).getListView(), listAdapter, savedState);
    }

    public final void restoreExpandedState() {
        ChecklistSummaryExpandableListAdapter listAdapter = ((WorkfileChecklistSummaryView) this.view).getListAdapter();
        if (listAdapter != null) {
            int groupCount = listAdapter.getGroupCount();
            for (int i = 0; i < groupCount; i++) {
                ChecklistItemsViewModelBase<?, ?> group = listAdapter.getGroup(i);
                if (group != null && group.getIsExpanded()) {
                    ((WorkfileChecklistSummaryView) this.view).getListView().expandGroup(i);
                }
            }
        }
    }

    @Override // com.cccis.cccone.app.ui.viewControllers.ActivityViewController, com.cccis.framework.ui.android.ViewController
    protected void onDispose() {
        ChecklistSopItemsListModel checklistSopItemsListModel = this.sopItemsViewModel;
        if (checklistSopItemsListModel != null) {
            if (checklistSopItemsListModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("sopItemsViewModel");
                checklistSopItemsListModel = null;
            }
            checklistSopItemsListModel.dispose();
        }
        ((WorkfileChecklistSummaryView) this.view).clearAdapter();
        super.onDispose();
    }

    @Override // com.cccis.cccone.views.workFile.areas.checklistTab.sopItems.ChecklistItemMenuDelegate
    public void showWorkfileMenuFor(ChecklistSopItemModel itemModel) {
        Intrinsics.checkNotNullParameter(itemModel, "itemModel");
        this.delegate.getMenuController().loadAndShowMenu(this.delegate.getMenuItemsFactory().createMenuItemsFor(itemModel));
    }

    @Override // com.cccis.cccone.views.workFile.areas.checklistTab.sopItems.ISopItemActionsHandler
    public void displayPhotoCapture(ChecklistSopItemModel itemModel) {
        Intrinsics.checkNotNullParameter(itemModel, "itemModel");
        this.delegate.getMenuController().displayPhotoCapture(itemModel);
    }

    @Override // com.cccis.cccone.views.workFile.areas.checklistTab.sopItems.ISopItemActionsHandler
    public void addPhotosFromLibrary(ChecklistSopItemModel itemModel) {
        Intrinsics.checkNotNullParameter(itemModel, "itemModel");
        this.delegate.getMenuController().addPhotosFromLibrary(itemModel);
    }

    @Override // com.cccis.cccone.views.workFile.areas.checklistTab.sopItems.ISopItemActionsHandler
    public void displayHistoryView(ChecklistSopItemModel itemModel) {
        Intrinsics.checkNotNullParameter(itemModel, "itemModel");
        this.delegate.getMenuController().displayHistoryView(itemModel);
    }

    @Override // com.cccis.cccone.views.workFile.areas.checklistTab.sopItems.ISopItemActionsHandler
    public void displayNoteDetailView(ChecklistSopItemModel itemModel) {
        Intrinsics.checkNotNullParameter(itemModel, "itemModel");
        this.delegate.getMenuController().displayNoteDetailView(itemModel);
    }

    @Override // com.cccis.cccone.views.workFile.areas.checklistTab.sopItems.ISopItemActionsHandler
    public void displayDetailView(ChecklistSopItemModel itemModel) {
        Intrinsics.checkNotNullParameter(itemModel, "itemModel");
        this.delegate.getMenuController().displayDetailView(itemModel);
    }

    @Override // com.cccis.cccone.views.workFile.areas.checklistTab.sopItems.ISopItemActionsHandler
    public void updateWithReverseStatus(ChecklistSopItemModel itemModel) {
        Intrinsics.checkNotNullParameter(itemModel, "itemModel");
        this.delegate.getMenuController().updateWithReverseStatus(itemModel);
    }
}
