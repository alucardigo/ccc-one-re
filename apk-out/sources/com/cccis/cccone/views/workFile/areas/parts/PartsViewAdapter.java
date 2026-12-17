package com.cccis.cccone.views.workFile.areas.parts;

import android.view.ViewGroup;
import androidx.recyclerview.widget.AsyncDifferConfig;
import androidx.recyclerview.widget.ListAdapter;
import com.cccis.framework.core.android.imaging.ImageLoader;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PartsViewAdapter.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\b\u0007\u0018\u00002\u0014\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00030\u0001B-\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u001e\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0016J\u001e\u0010\u0015\u001a\u00020\u00162\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00020\u00032\u0006\u0010\u0018\u001a\u00020\u0014H\u0016J\u0010\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u0018\u001a\u00020\u0014H\u0002J\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0018\u001a\u00020\u0014H\u0002J\u0010\u0010\u001c\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u0014H\u0016J\u0010\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u0018\u001a\u00020\u0014H\u0016R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001f"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/parts/PartsViewAdapter;", "Landroidx/recyclerview/widget/ListAdapter;", "Lcom/cccis/cccone/views/workFile/areas/parts/PartItemLifecycleModel;", "Lcom/cccis/cccone/views/workFile/areas/parts/PartItemViewHolder;", "imageLoader", "Lcom/cccis/framework/core/android/imaging/ImageLoader;", "templateSelector", "Lcom/cccis/cccone/views/workFile/areas/parts/PartsItemsTemplateSelector;", "commandHandler", "Lcom/cccis/cccone/views/workFile/areas/parts/IPartsCommandHandler;", "config", "Landroidx/recyclerview/widget/AsyncDifferConfig;", "<init>", "(Lcom/cccis/framework/core/android/imaging/ImageLoader;Lcom/cccis/cccone/views/workFile/areas/parts/PartsItemsTemplateSelector;Lcom/cccis/cccone/views/workFile/areas/parts/IPartsCommandHandler;Landroidx/recyclerview/widget/AsyncDifferConfig;)V", "viewHolderFactory", "Lcom/cccis/cccone/views/workFile/areas/parts/PartsViewHolderFactory;", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "", "onBindViewHolder", "", "holder", "position", "positionIsValid", "", "viewModelForPosition", "getItemViewType", "getItemId", "", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class PartsViewAdapter extends ListAdapter<PartItemLifecycleModel, PartItemViewHolder<PartItemLifecycleModel>> {
    public static final int $stable = 8;
    private final PartsViewHolderFactory viewHolderFactory;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PartsViewAdapter(ImageLoader imageLoader, PartsItemsTemplateSelector templateSelector, IPartsCommandHandler commandHandler, AsyncDifferConfig<PartItemLifecycleModel> config) {
        super(config);
        Intrinsics.checkNotNullParameter(imageLoader, "imageLoader");
        Intrinsics.checkNotNullParameter(templateSelector, "templateSelector");
        Intrinsics.checkNotNullParameter(commandHandler, "commandHandler");
        Intrinsics.checkNotNullParameter(config, "config");
        setHasStableIds(true);
        this.viewHolderFactory = new PartsViewHolderFactory(templateSelector, commandHandler, imageLoader);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public PartItemViewHolder<PartItemLifecycleModel> onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return this.viewHolderFactory.createInstanceForViewType(viewType, parent);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(PartItemViewHolder<PartItemLifecycleModel> holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        PartItemLifecycleModel partItemLifecycleModelViewModelForPosition = viewModelForPosition(position);
        if (partItemLifecycleModelViewModelForPosition != null) {
            holder.bindViewModel(partItemLifecycleModelViewModelForPosition);
        }
    }

    private final boolean positionIsValid(int position) {
        return position >= 0 && position <= getItemCount() - 1;
    }

    private final PartItemLifecycleModel viewModelForPosition(int position) {
        if (positionIsValid(position)) {
            return getItem(position);
        }
        return null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        PartItemLifecycleModel partItemLifecycleModelViewModelForPosition = viewModelForPosition(position);
        if (partItemLifecycleModelViewModelForPosition == null) {
            return -1;
        }
        if (partItemLifecycleModelViewModelForPosition instanceof PartsHeaderViewModel) {
            return 0;
        }
        if (partItemLifecycleModelViewModelForPosition instanceof PartsFooterViewModel) {
            return 1;
        }
        if (partItemLifecycleModelViewModelForPosition instanceof PartLineItemViewModel) {
            return 2;
        }
        throw new IllegalArgumentException("PartsViewAdapter does not support ViewModel: " + partItemLifecycleModelViewModelForPosition);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public long getItemId(int position) {
        return getItem(position).hashCode();
    }
}
