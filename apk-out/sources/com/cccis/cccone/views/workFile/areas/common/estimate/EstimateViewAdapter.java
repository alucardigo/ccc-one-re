package com.cccis.cccone.views.workFile.areas.common.estimate;

import android.view.ViewGroup;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModel;
import androidx.recyclerview.widget.AsyncDifferConfig;
import androidx.recyclerview.widget.ListAdapter;
import com.cccis.cccone.app.ui.ViewTemplateSelector;
import com.cccis.cccone.views.workFile.areas.estimate.IEstimateCommandHandler;
import com.cccis.cccone.views.workFile.areas.estimate.lines.EstimateFooterViewModel;
import com.cccis.cccone.views.workFile.areas.estimate.lines.EstimateLineHeaderViewModel;
import com.cccis.cccone.views.workFile.areas.estimate.lines.EstimateLineViewModel;
import com.cccis.framework.core.android.imaging.ImageLoader;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: EstimateViewAdapter.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0007\u0018\u00002\u0014\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00030\u0001BY\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0012\u0010\b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u00050\t\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00020\u0012¢\u0006\u0004\b\u0013\u0010\u0014J\u001e\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00020\u00032\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bH\u0016J\u001e\u0010\u001c\u001a\u00020\u001d2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00020\u00032\u0006\u0010\u001f\u001a\u00020\u001bH\u0016J\u0010\u0010 \u001a\u00020!2\u0006\u0010\u001f\u001a\u00020\u001bH\u0002J\u0012\u0010\"\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u001f\u001a\u00020\u001bH\u0002J\u0010\u0010#\u001a\u00020\u001b2\u0006\u0010\u001f\u001a\u00020\u001bH\u0016R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006$"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/common/estimate/EstimateViewAdapter;", "Landroidx/recyclerview/widget/ListAdapter;", "Landroidx/lifecycle/ViewModel;", "Lcom/cccis/cccone/views/workFile/areas/common/estimate/EstimateViewHolder;", FirebaseAnalytics.Param.ITEMS, "", "lifecycleOwner", "Landroidx/lifecycle/LifecycleOwner;", "linesState", "Landroidx/lifecycle/LiveData;", "Lcom/cccis/cccone/views/workFile/areas/estimate/lines/EstimateLineViewModel;", "dataTemplateSelector", "Lcom/cccis/cccone/app/ui/ViewTemplateSelector;", "commandHandler", "Lcom/cccis/cccone/views/workFile/areas/estimate/IEstimateCommandHandler;", "imageLoader", "Lcom/cccis/framework/core/android/imaging/ImageLoader;", "config", "Landroidx/recyclerview/widget/AsyncDifferConfig;", "<init>", "(Ljava/util/List;Landroidx/lifecycle/LifecycleOwner;Landroidx/lifecycle/LiveData;Lcom/cccis/cccone/app/ui/ViewTemplateSelector;Lcom/cccis/cccone/views/workFile/areas/estimate/IEstimateCommandHandler;Lcom/cccis/framework/core/android/imaging/ImageLoader;Landroidx/recyclerview/widget/AsyncDifferConfig;)V", "viewHolderFactory", "Lcom/cccis/cccone/views/workFile/areas/common/estimate/EstimateViewHolderFactory;", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "", "onBindViewHolder", "", "holder", "position", "positionIsValid", "", "viewModelForPosition", "getItemViewType", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class EstimateViewAdapter extends ListAdapter<ViewModel, EstimateViewHolder<ViewModel>> {
    public static final int $stable = 8;
    private List<? extends ViewModel> items;
    private final EstimateViewHolderFactory viewHolderFactory;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EstimateViewAdapter(List<? extends ViewModel> items, LifecycleOwner lifecycleOwner, LiveData<List<EstimateLineViewModel>> linesState, ViewTemplateSelector dataTemplateSelector, IEstimateCommandHandler commandHandler, ImageLoader imageLoader, AsyncDifferConfig<ViewModel> config) {
        super(config);
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(linesState, "linesState");
        Intrinsics.checkNotNullParameter(dataTemplateSelector, "dataTemplateSelector");
        Intrinsics.checkNotNullParameter(commandHandler, "commandHandler");
        Intrinsics.checkNotNullParameter(imageLoader, "imageLoader");
        Intrinsics.checkNotNullParameter(config, "config");
        this.items = items;
        this.viewHolderFactory = new EstimateViewHolderFactory(dataTemplateSelector, commandHandler, imageLoader);
        linesState.observe(lifecycleOwner, new Observer() { // from class: com.cccis.cccone.views.workFile.areas.common.estimate.EstimateViewAdapter$$ExternalSyntheticLambda0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                EstimateViewAdapter._init_$lambda$0(this.f$0, (List) obj);
            }
        });
    }

    public /* synthetic */ EstimateViewAdapter(List list, LifecycleOwner lifecycleOwner, LiveData liveData, ViewTemplateSelector viewTemplateSelector, IEstimateCommandHandler iEstimateCommandHandler, ImageLoader imageLoader, AsyncDifferConfig asyncDifferConfig, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? CollectionsKt.emptyList() : list, lifecycleOwner, liveData, viewTemplateSelector, iEstimateCommandHandler, imageLoader, asyncDifferConfig);
    }

    static final void _init_$lambda$0(EstimateViewAdapter estimateViewAdapter, List list) {
        if (list != null) {
            estimateViewAdapter.items = list;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public EstimateViewHolder<ViewModel> onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return this.viewHolderFactory.createInstanceForViewType(viewType, parent);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(EstimateViewHolder<ViewModel> holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        ViewModel viewModelViewModelForPosition = viewModelForPosition(position);
        if (viewModelViewModelForPosition != null) {
            holder.bindViewModel(viewModelViewModelForPosition);
        }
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
    public int getItemViewType(int position) {
        ViewModel viewModelViewModelForPosition = viewModelForPosition(position);
        if (viewModelViewModelForPosition == null) {
            return -1;
        }
        if (viewModelViewModelForPosition instanceof EstimateLineHeaderViewModel) {
            return 0;
        }
        if (viewModelViewModelForPosition instanceof EstimateFooterViewModel) {
            return 1;
        }
        if (viewModelViewModelForPosition instanceof EstimateLineViewModel) {
            return 2;
        }
        throw new IllegalArgumentException("EstimateViewAdapter does not support ViewModel: " + viewModelViewModelForPosition);
    }
}
