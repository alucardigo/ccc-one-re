package com.cccis.cccone.views.workFile.areas.workOrders.details;

import android.view.View;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.recyclerview.widget.AsyncDifferConfig;
import androidx.recyclerview.widget.RecyclerView;
import com.cccis.cccone.R;
import com.cccis.cccone.app.ui.ViewModelDiffCallback;
import com.cccis.cccone.databinding.WorkfileWorkorderDetailBinding;
import com.cccis.cccone.views.workFile.areas.common.tab.WorkfileTabMaterialSheetViewController;
import com.cccis.cccone.views.workFile.areas.common.widget.swipe.ElasticCoordinatorLayout;
import com.cccis.cccone.views.workFile.areas.common.widget.swipe.SwipeLayoutEx;
import com.cccis.cccone.views.workFile.areas.workOrders.details.notes.WorkOrderDetailNotesViewControllerFragmentKt;
import com.cccis.cccone.views.workFile.areas.workOrders.details.notes.WorkOrderDetailNotesViewModel;
import com.cccis.framework.core.android.imaging.ImageLoader;
import com.cccis.framework.core.android.tools.AndroidUtil;
import com.cccis.framework.ui.android.BaseActivity;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WorkOrderDetailsViewController.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0017\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u0004B\u0017\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\b\u0010\u0012\u001a\u00020\u0013H\u0014J\b\u0010\u0014\u001a\u00020\u0013H\u0014J\b\u0010\u0015\u001a\u00020\u0013H\u0002J\b\u0010\u0016\u001a\u00020\u0013H\u0016J\b\u0010\u0017\u001a\u00020\u0013H\u0016J\n\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0016J\n\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0016J\n\u0010\u001c\u001a\u0004\u0018\u00010\u001dH\u0016J\n\u0010\u001e\u001a\u0004\u0018\u00010\u001fH\u0016J\u0010\u0010 \u001a\n\u0012\u0006\b\u0001\u0012\u00020\"0!H\u0016J\u0010\u0010#\u001a\u00020\u00132\u0006\u0010\u0005\u001a\u00020\u0002H\u0016J\u0006\u0010$\u001a\u00020\u0013J\u0010\u0010%\u001a\u00020\u00132\u0006\u0010&\u001a\u00020'H\u0016R\u0014\u0010\u0005\u001a\u00020\u0002X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001e\u0010\f\u001a\u00020\r8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u0006("}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/workOrders/details/WorkOrderDetailsViewController;", "Lcom/cccis/cccone/views/workFile/areas/common/tab/WorkfileTabMaterialSheetViewController;", "Lcom/cccis/cccone/views/workFile/areas/workOrders/details/WorkOrderDetailsViewModel;", "Lcom/cccis/cccone/databinding/WorkfileWorkorderDetailBinding;", "Lcom/cccis/cccone/views/workFile/areas/workOrders/details/IWorkOrderDeailsCommandHandler;", "viewModel", "activity", "Lcom/cccis/framework/ui/android/BaseActivity;", "<init>", "(Lcom/cccis/cccone/views/workFile/areas/workOrders/details/WorkOrderDetailsViewModel;Lcom/cccis/framework/ui/android/BaseActivity;)V", "getViewModel", "()Lcom/cccis/cccone/views/workFile/areas/workOrders/details/WorkOrderDetailsViewModel;", "imageLoader", "Lcom/cccis/framework/core/android/imaging/ImageLoader;", "getImageLoader", "()Lcom/cccis/framework/core/android/imaging/ImageLoader;", "setImageLoader", "(Lcom/cccis/framework/core/android/imaging/ImageLoader;)V", "run", "", "onDispose", "renderUI", "loadContent", "shouldReloadContent", "getSwipeIndicatorView", "Landroid/view/View;", "getElasticRecyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "getElasticCoordinatorLayout", "Lcom/cccis/cccone/views/workFile/areas/common/widget/swipe/ElasticCoordinatorLayout;", "getSwipeLayout", "Lcom/cccis/cccone/views/workFile/areas/common/widget/swipe/SwipeLayoutEx;", "getAdapter", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "bindViewModel", "initialScrollToElasticContentStart", "loadWorkOrderDetailNotes", "item", "Lcom/cccis/cccone/views/workFile/areas/workOrders/details/WorkOrderDetailItemViewModel;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class WorkOrderDetailsViewController extends WorkfileTabMaterialSheetViewController<WorkOrderDetailsViewModel, WorkfileWorkorderDetailBinding> implements IWorkOrderDeailsCommandHandler {
    public static final int $stable = 8;

    @Inject
    public ImageLoader imageLoader;
    private final WorkOrderDetailsViewModel viewModel;

    @Override // com.cccis.cccone.views.workFile.areas.common.controller.MaterialSheetViewController
    public void loadContent() {
    }

    @Override // com.cccis.cccone.views.workFile.areas.common.controller.MaterialSheetViewController
    public void shouldReloadContent() {
    }

    @Override // com.cccis.cccone.views.workFile.areas.common.controller.MaterialSheetViewController, com.cccis.cccone.app.ui.viewControllers.BindingActivityViewController
    public WorkOrderDetailsViewModel getViewModel() {
        return this.viewModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WorkOrderDetailsViewController(WorkOrderDetailsViewModel viewModel, BaseActivity activity) {
        super(viewModel, activity, null, null, R.layout.workfile_workorder_detail);
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.viewModel = viewModel;
        AndroidUtil.setSystemBarTheme(activity, false);
        setTitle(getViewModel().getTitle());
    }

    public final ImageLoader getImageLoader() {
        ImageLoader imageLoader = this.imageLoader;
        if (imageLoader != null) {
            return imageLoader;
        }
        Intrinsics.throwUninitializedPropertyAccessException("imageLoader");
        return null;
    }

    public final void setImageLoader(ImageLoader imageLoader) {
        Intrinsics.checkNotNullParameter(imageLoader, "<set-?>");
        this.imageLoader = imageLoader;
    }

    @Override // com.cccis.cccone.views.workFile.areas.common.controller.MaterialSheetViewController, com.cccis.framework.ui.android.ViewController
    protected void run() {
        super.run();
        getViewModel().getLines().observe((LifecycleOwner) this.activity, new WorkOrderDetailsViewController$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.cccis.cccone.views.workFile.areas.workOrders.details.WorkOrderDetailsViewController$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return WorkOrderDetailsViewController.run$lambda$0(this.f$0, (List) obj);
            }
        }));
    }

    static final Unit run$lambda$0(WorkOrderDetailsViewController workOrderDetailsViewController, List list) {
        workOrderDetailsViewController.bindViewModel(workOrderDetailsViewController.getViewModel());
        workOrderDetailsViewController.renderUI();
        workOrderDetailsViewController.renderContentReadyState();
        return Unit.INSTANCE;
    }

    @Override // com.cccis.cccone.app.ui.viewControllers.BindingActivityViewController, com.cccis.cccone.app.ui.viewControllers.ActivityViewController, com.cccis.framework.ui.android.ViewController
    protected void onDispose() {
        getViewModel().getLines().removeObservers((LifecycleOwner) this.activity);
        super.onDispose();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void renderUI() {
        RecyclerView recyclerView;
        List<WorkOrderDetailItem> value = getViewModel().getLines().getValue();
        RecyclerView.Adapter adapter = null;
        List<WorkOrderDetailItem> listEmptyList = value instanceof List ? value : null;
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        WorkfileWorkorderDetailBinding workfileWorkorderDetailBinding = (WorkfileWorkorderDetailBinding) getBinding();
        if (workfileWorkorderDetailBinding != null && (recyclerView = workfileWorkorderDetailBinding.recyclerView) != null) {
            adapter = recyclerView.getAdapter();
        }
        Intrinsics.checkNotNull(adapter, "null cannot be cast to non-null type com.cccis.cccone.views.workFile.areas.workOrders.details.WorkOrderDetailsViewAdapter");
        WorkOrderDetailsViewAdapter workOrderDetailsViewAdapter = (WorkOrderDetailsViewAdapter) adapter;
        workOrderDetailsViewAdapter.submitList(listEmptyList);
        workOrderDetailsViewAdapter.notifyDataSetChanged();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.cccis.cccone.views.workFile.areas.common.controller.MaterialSheetViewController
    public View getSwipeIndicatorView() {
        WorkfileWorkorderDetailBinding workfileWorkorderDetailBinding = (WorkfileWorkorderDetailBinding) getBinding();
        return workfileWorkorderDetailBinding != null ? workfileWorkorderDetailBinding.swipeIndicatorView : null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.cccis.cccone.views.workFile.areas.common.controller.MaterialSheetViewController
    public RecyclerView getElasticRecyclerView() {
        WorkfileWorkorderDetailBinding workfileWorkorderDetailBinding = (WorkfileWorkorderDetailBinding) getBinding();
        if (workfileWorkorderDetailBinding != null) {
            return workfileWorkorderDetailBinding.recyclerView;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.cccis.cccone.views.workFile.areas.common.controller.MaterialSheetViewController
    public ElasticCoordinatorLayout getElasticCoordinatorLayout() {
        WorkfileWorkorderDetailBinding workfileWorkorderDetailBinding = (WorkfileWorkorderDetailBinding) getBinding();
        if (workfileWorkorderDetailBinding != null) {
            return workfileWorkorderDetailBinding.coordinatorLayout;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.cccis.cccone.views.workFile.areas.common.controller.MaterialSheetViewController
    public SwipeLayoutEx getSwipeLayout() {
        WorkfileWorkorderDetailBinding workfileWorkorderDetailBinding = (WorkfileWorkorderDetailBinding) getBinding();
        if (workfileWorkorderDetailBinding != null) {
            return workfileWorkorderDetailBinding.foregroundView;
        }
        return null;
    }

    @Override // com.cccis.cccone.views.workFile.areas.common.controller.MaterialSheetViewController
    public RecyclerView.Adapter<? extends RecyclerView.ViewHolder> getAdapter() {
        List<WorkOrderDetailItem> value = getViewModel().getLines().getValue();
        List<WorkOrderDetailItem> listEmptyList = value instanceof List ? value : null;
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        TActivity activity = this.activity;
        Intrinsics.checkNotNullExpressionValue(activity, "activity");
        LiveData<List<WorkOrderDetailItem>> lines = getViewModel().getLines();
        Intrinsics.checkNotNull(lines, "null cannot be cast to non-null type androidx.lifecycle.LiveData<kotlin.collections.List<com.cccis.cccone.views.workFile.areas.workOrders.details.WorkOrderDetailItemViewModel>>");
        AsyncDifferConfig asyncDifferConfigBuild = new AsyncDifferConfig.Builder(new ViewModelDiffCallback()).build();
        Intrinsics.checkNotNullExpressionValue(asyncDifferConfigBuild, "build(...)");
        return new WorkOrderDetailsViewAdapter(listEmptyList, (LifecycleOwner) activity, lines, asyncDifferConfigBuild, this, getImageLoader());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.cccis.cccone.app.ui.viewControllers.BindingActivityViewController
    public void bindViewModel(WorkOrderDetailsViewModel viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        WorkfileWorkorderDetailBinding workfileWorkorderDetailBinding = (WorkfileWorkorderDetailBinding) getBinding();
        if (workfileWorkorderDetailBinding != null) {
            workfileWorkorderDetailBinding.setViewModel(viewModel);
        }
    }

    public final void initialScrollToElasticContentStart() {
        super.scrollToElasticContentStartPosition(false);
    }

    @Override // com.cccis.cccone.views.workFile.areas.workOrders.details.IWorkOrderDeailsCommandHandler
    public void loadWorkOrderDetailNotes(WorkOrderDetailItemViewModel item) {
        Intrinsics.checkNotNullParameter(item, "item");
        String note = item.getNote();
        if (note != null) {
            TActivity activity = this.activity;
            Intrinsics.checkNotNullExpressionValue(activity, "activity");
            WorkOrderDetailNotesViewControllerFragmentKt.startWorkOrderDetailNoteActivity(activity, new WorkOrderDetailNotesViewModel(note, item.getOriginalDescription()));
        }
    }
}
