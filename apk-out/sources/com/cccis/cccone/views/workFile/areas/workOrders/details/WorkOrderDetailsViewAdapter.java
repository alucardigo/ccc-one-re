package com.cccis.cccone.views.workFile.areas.workOrders.details;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModel;
import androidx.recyclerview.widget.AsyncDifferConfig;
import androidx.recyclerview.widget.ListAdapter;
import com.cccis.cccone.R;
import com.cccis.framework.core.android.imaging.ImageLoader;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WorkOrderDetailsViewAdapter.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u0014\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00030\u0001BQ\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0012\u0010\b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u00050\t\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0017H\u0016J\u0010\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u0018\u001a\u00020\u0017H\u0002J\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0018\u001a\u00020\u0017H\u0002J\u001e\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00020\u00032\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u0017H\u0016J\u001e\u0010 \u001a\u00020!2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00020\u00032\u0006\u0010\u0018\u001a\u00020\u0017H\u0016R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0013\u001a\u0010\u0012\f\u0012\n \u0015*\u0004\u0018\u00010\u000e0\u000e0\u0014X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006#"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/workOrders/details/WorkOrderDetailsViewAdapter;", "Landroidx/recyclerview/widget/ListAdapter;", "Landroidx/lifecycle/ViewModel;", "Lcom/cccis/cccone/views/workFile/areas/workOrders/details/WorkOrderDetailViewHolder;", FirebaseAnalytics.Param.ITEMS, "", "lifecycleOwner", "Landroidx/lifecycle/LifecycleOwner;", "linesState", "Landroidx/lifecycle/LiveData;", "Lcom/cccis/cccone/views/workFile/areas/workOrders/details/WorkOrderDetailItemViewModel;", "config", "Landroidx/recyclerview/widget/AsyncDifferConfig;", "commandHandler", "Lcom/cccis/cccone/views/workFile/areas/workOrders/details/IWorkOrderDeailsCommandHandler;", "imageLoader", "Lcom/cccis/framework/core/android/imaging/ImageLoader;", "<init>", "(Ljava/util/List;Landroidx/lifecycle/LifecycleOwner;Landroidx/lifecycle/LiveData;Landroidx/recyclerview/widget/AsyncDifferConfig;Lcom/cccis/cccone/views/workFile/areas/workOrders/details/IWorkOrderDeailsCommandHandler;Lcom/cccis/framework/core/android/imaging/ImageLoader;)V", "weakCommandHandler", "Ljava/lang/ref/WeakReference;", "kotlin.jvm.PlatformType", "getItemViewType", "", "position", "positionIsValid", "", "viewModelForPosition", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "onBindViewHolder", "", "holder", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class WorkOrderDetailsViewAdapter extends ListAdapter<ViewModel, WorkOrderDetailViewHolder<ViewModel>> {
    public static final int $stable = 8;
    private final ImageLoader imageLoader;
    private List<? extends ViewModel> items;
    private final WeakReference<IWorkOrderDeailsCommandHandler> weakCommandHandler;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WorkOrderDetailsViewAdapter(List<? extends ViewModel> items, LifecycleOwner lifecycleOwner, LiveData<List<WorkOrderDetailItemViewModel>> linesState, AsyncDifferConfig<ViewModel> config, IWorkOrderDeailsCommandHandler commandHandler, ImageLoader imageLoader) {
        super(config);
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(linesState, "linesState");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(commandHandler, "commandHandler");
        Intrinsics.checkNotNullParameter(imageLoader, "imageLoader");
        this.items = items;
        this.imageLoader = imageLoader;
        this.weakCommandHandler = new WeakReference<>(commandHandler);
        linesState.observe(lifecycleOwner, new Observer() { // from class: com.cccis.cccone.views.workFile.areas.workOrders.details.WorkOrderDetailsViewAdapter$$ExternalSyntheticLambda0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                WorkOrderDetailsViewAdapter._init_$lambda$0(this.f$0, (List) obj);
            }
        });
    }

    public /* synthetic */ WorkOrderDetailsViewAdapter(List list, LifecycleOwner lifecycleOwner, LiveData liveData, AsyncDifferConfig asyncDifferConfig, IWorkOrderDeailsCommandHandler iWorkOrderDeailsCommandHandler, ImageLoader imageLoader, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? CollectionsKt.emptyList() : list, lifecycleOwner, liveData, asyncDifferConfig, iWorkOrderDeailsCommandHandler, imageLoader);
    }

    static final void _init_$lambda$0(WorkOrderDetailsViewAdapter workOrderDetailsViewAdapter, List list) {
        if (list != null) {
            workOrderDetailsViewAdapter.items = list;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        Object objViewModelForPosition = viewModelForPosition(position);
        WorkOrderDetailItem workOrderDetailItem = objViewModelForPosition instanceof WorkOrderDetailItem ? (WorkOrderDetailItem) objViewModelForPosition : null;
        if (workOrderDetailItem == null) {
            return -1;
        }
        if (workOrderDetailItem instanceof WorkOrderDetailHeaderViewModel) {
            return 0;
        }
        if (workOrderDetailItem instanceof WorkOrderDetailItemViewModel) {
            return 1;
        }
        throw new IllegalArgumentException("WorkOrderDetailsViewAdapter does not support ViewModel: " + workOrderDetailItem);
    }

    private final boolean positionIsValid(int position) {
        return position >= 0 && position <= this.items.size() - 1;
    }

    private final ViewModel viewModelForPosition(int position) {
        if (positionIsValid(position)) {
            return this.items.get(position);
        }
        return null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public WorkOrderDetailViewHolder<ViewModel> onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(parent.getContext());
        if (viewType == 0) {
            View viewInflate = layoutInflaterFrom.inflate(R.layout.workfile_workorder_detail_header, parent, false);
            Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type android.view.ViewGroup");
            return new WorkOrderDetailHeaderViewHolder((ViewGroup) viewInflate);
        }
        if (viewType == 1) {
            View viewInflate2 = layoutInflaterFrom.inflate(R.layout.workfile_workorder_detail_line_item, parent, false);
            Intrinsics.checkNotNull(viewInflate2, "null cannot be cast to non-null type android.view.ViewGroup");
            IWorkOrderDeailsCommandHandler iWorkOrderDeailsCommandHandler = this.weakCommandHandler.get();
            Intrinsics.checkNotNull(iWorkOrderDeailsCommandHandler);
            return new WorkOrderDetailLineViewHolder((ViewGroup) viewInflate2, iWorkOrderDeailsCommandHandler, this.imageLoader);
        }
        throw new IllegalArgumentException("WorkOrderDetailsViewAdapter does not support viewType: " + viewType);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(WorkOrderDetailViewHolder<ViewModel> holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        ViewModel viewModelViewModelForPosition = viewModelForPosition(position);
        if (viewModelViewModelForPosition != null) {
            holder.bindViewModel(viewModelViewModelForPosition);
        }
    }
}
