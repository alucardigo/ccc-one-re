package com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.graphics.views;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.cccis.cccone.R;
import com.cccis.cccone.views.workFile.areas.common.bottomSheet.BottomSheetPickerItem;
import com.cccis.cccone.views.workFile.areas.common.bottomSheet.BottomSheetPickerViewHolder;
import com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.graphics.viewmodels.IGraphicsGroupSelectViewModel;
import com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.graphics.viewmodels.JumpstartGroupingModel;
import com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.graphics.viewmodels.JumpstartSubgroupModel;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GraphicsGroupBottomSheetPickerAdapter.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B9\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\u0018\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\rH\u0016J\u0018\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00022\u0006\u0010\u001b\u001a\u00020\rH\u0016J\b\u0010\u001c\u001a\u00020\rH\u0016J\u0010\u0010\u001d\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\rH\u0002J\u001e\u0010\u001e\u001a\u00020\r2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00050 2\u0006\u0010!\u001a\u00020\"H\u0007J\u000e\u0010#\u001a\u00020\u00192\u0006\u0010$\u001a\u00020%J\u000e\u0010&\u001a\u00020\u00192\u0006\u0010'\u001a\u00020\"R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\f\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013¨\u0006("}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/jumpstart/disambiguation/graphics/views/GraphicsGroupBottomSheetPickerAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/cccis/cccone/views/workFile/areas/common/bottomSheet/BottomSheetPickerViewHolder;", "groupItems", "", "Lcom/cccis/cccone/views/workFile/areas/common/bottomSheet/BottomSheetPickerItem;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/cccis/cccone/views/workFile/areas/jumpstart/disambiguation/graphics/views/GraphicsGroupSelectListener;", "viewModel", "Lcom/cccis/cccone/views/workFile/areas/jumpstart/disambiguation/graphics/viewmodels/IGraphicsGroupSelectViewModel;", "isSubgroup", "", "selectedPosition", "", "<init>", "(Ljava/util/List;Lcom/cccis/cccone/views/workFile/areas/jumpstart/disambiguation/graphics/views/GraphicsGroupSelectListener;Lcom/cccis/cccone/views/workFile/areas/jumpstart/disambiguation/graphics/viewmodels/IGraphicsGroupSelectViewModel;ZI)V", "getSelectedPosition", "()I", "setSelectedPosition", "(I)V", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "onBindViewHolder", "", "holder", "position", "getItemCount", "clickSelection", "updateItems", "newItems", "", "subgroup", "Lcom/cccis/cccone/views/workFile/areas/jumpstart/disambiguation/graphics/viewmodels/JumpstartSubgroupModel;", "updateGroupSelection", "group", "Lcom/cccis/cccone/views/workFile/areas/jumpstart/disambiguation/graphics/viewmodels/JumpstartGroupingModel;", "updateSubgroupSelection", "sub", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class GraphicsGroupBottomSheetPickerAdapter extends RecyclerView.Adapter<BottomSheetPickerViewHolder> {
    public static final int $stable = 8;
    private final List<BottomSheetPickerItem> groupItems;
    private final boolean isSubgroup;
    private final GraphicsGroupSelectListener listener;
    private int selectedPosition;
    private final IGraphicsGroupSelectViewModel viewModel;

    public GraphicsGroupBottomSheetPickerAdapter(List<BottomSheetPickerItem> groupItems, GraphicsGroupSelectListener listener, IGraphicsGroupSelectViewModel viewModel, boolean z, int i) {
        Intrinsics.checkNotNullParameter(groupItems, "groupItems");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.groupItems = groupItems;
        this.listener = listener;
        this.viewModel = viewModel;
        this.isSubgroup = z;
        this.selectedPosition = i;
        String selectedSubgroupName = z ? viewModel.getSelectedSubgroupName() : viewModel.getSelectedGroupName();
        if (selectedSubgroupName != null) {
            int itemCount = getItemCount();
            for (int i2 = 0; i2 < itemCount; i2++) {
                if (Intrinsics.areEqual(selectedSubgroupName, this.groupItems.get(i2).getDisplay())) {
                    this.selectedPosition = i2;
                }
            }
        }
    }

    public /* synthetic */ GraphicsGroupBottomSheetPickerAdapter(List list, GraphicsGroupSelectListener graphicsGroupSelectListener, IGraphicsGroupSelectViewModel iGraphicsGroupSelectViewModel, boolean z, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, graphicsGroupSelectListener, iGraphicsGroupSelectViewModel, (i2 & 8) != 0 ? false : z, (i2 & 16) != 0 ? -1 : i);
    }

    public final int getSelectedPosition() {
        return this.selectedPosition;
    }

    public final void setSelectedPosition(int i) {
        this.selectedPosition = i;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public BottomSheetPickerViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.jumpstart_group_bottomsheet_picker_item, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        return new BottomSheetPickerViewHolder(viewInflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(BottomSheetPickerViewHolder holder, final int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        final BottomSheetPickerItem bottomSheetPickerItem = this.groupItems.get(position);
        holder.getText().setSelected(this.selectedPosition == position);
        holder.getText().setText(bottomSheetPickerItem.getDisplay());
        holder.getText().setOnClickListener(new View.OnClickListener() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.graphics.views.GraphicsGroupBottomSheetPickerAdapter$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                GraphicsGroupBottomSheetPickerAdapter.onBindViewHolder$lambda$0(this.f$0, position, bottomSheetPickerItem, view);
            }
        });
    }

    static final void onBindViewHolder$lambda$0(GraphicsGroupBottomSheetPickerAdapter graphicsGroupBottomSheetPickerAdapter, int i, BottomSheetPickerItem bottomSheetPickerItem, View view) {
        graphicsGroupBottomSheetPickerAdapter.clickSelection(i);
        if (graphicsGroupBottomSheetPickerAdapter.isSubgroup) {
            GraphicsGroupSelectListener graphicsGroupSelectListener = graphicsGroupBottomSheetPickerAdapter.listener;
            String display = bottomSheetPickerItem.getDisplay();
            Object item = bottomSheetPickerItem.getItem();
            Intrinsics.checkNotNull(item, "null cannot be cast to non-null type com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.graphics.viewmodels.JumpstartSubgroupModel");
            graphicsGroupSelectListener.onSubgroupItemClicked(display, (JumpstartSubgroupModel) item, graphicsGroupBottomSheetPickerAdapter.viewModel);
            return;
        }
        GraphicsGroupSelectListener graphicsGroupSelectListener2 = graphicsGroupBottomSheetPickerAdapter.listener;
        String display2 = bottomSheetPickerItem.getDisplay();
        Object item2 = bottomSheetPickerItem.getItem();
        Intrinsics.checkNotNull(item2, "null cannot be cast to non-null type com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.graphics.viewmodels.JumpstartGroupingModel");
        graphicsGroupSelectListener2.onGroupItemClicked(display2, (JumpstartGroupingModel) item2, graphicsGroupBottomSheetPickerAdapter.viewModel);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.groupItems.size();
    }

    private final void clickSelection(int position) {
        int i = this.selectedPosition;
        this.selectedPosition = position;
        notifyItemChanged(i);
        notifyItemChanged(this.selectedPosition);
    }

    public final int updateItems(List<BottomSheetPickerItem> newItems, JumpstartSubgroupModel subgroup) {
        Intrinsics.checkNotNullParameter(newItems, "newItems");
        Intrinsics.checkNotNullParameter(subgroup, "subgroup");
        List<BottomSheetPickerItem> list = this.groupItems;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((BottomSheetPickerItem) it.next()).getDisplay());
        }
        List list2 = CollectionsKt.toList(arrayList);
        List<BottomSheetPickerItem> list3 = newItems;
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list3, 10));
        Iterator<T> it2 = list3.iterator();
        while (it2.hasNext()) {
            arrayList2.add(((BottomSheetPickerItem) it2.next()).getDisplay());
        }
        List list4 = CollectionsKt.toList(arrayList2);
        if (!GraphicsGroupBottomSheetPickerAdapterKt.equalsIgnoreOrder(list2, list4)) {
            this.groupItems.clear();
            this.groupItems.addAll(newItems);
            this.selectedPosition = 0;
            int size = list4.size();
            for (int i = 0; i < size; i++) {
                if (Intrinsics.areEqual(list4.get(i), subgroup.getName())) {
                    this.selectedPosition = i;
                }
            }
            notifyDataSetChanged();
            boolean z = this.isSubgroup;
            GraphicsGroupSelectListener graphicsGroupSelectListener = this.listener;
            if (z) {
                String display = this.groupItems.get(this.selectedPosition).getDisplay();
                Object item = this.groupItems.get(this.selectedPosition).getItem();
                Intrinsics.checkNotNull(item, "null cannot be cast to non-null type com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.graphics.viewmodels.JumpstartSubgroupModel");
                graphicsGroupSelectListener.onSubgroupItemUpdated(display, (JumpstartSubgroupModel) item, this.viewModel);
            } else {
                String display2 = this.groupItems.get(this.selectedPosition).getDisplay();
                Object item2 = this.groupItems.get(this.selectedPosition).getItem();
                Intrinsics.checkNotNull(item2, "null cannot be cast to non-null type com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.graphics.viewmodels.JumpstartGroupingModel");
                graphicsGroupSelectListener.onGroupItemUpdated(display2, (JumpstartGroupingModel) item2, this.viewModel);
            }
        }
        return this.selectedPosition;
    }

    public final void updateGroupSelection(JumpstartGroupingModel group) {
        Intrinsics.checkNotNullParameter(group, "group");
        if (this.isSubgroup) {
            return;
        }
        int i = this.selectedPosition;
        int size = this.groupItems.size();
        for (int i2 = 0; i2 < size; i2++) {
            Object item = this.groupItems.get(i2).getItem();
            Intrinsics.checkNotNull(item, "null cannot be cast to non-null type com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.graphics.viewmodels.JumpstartGroupingModel");
            if (Intrinsics.areEqual(((JumpstartGroupingModel) item).getId(), group.getId())) {
                this.selectedPosition = i2;
            }
        }
        if (i != this.selectedPosition) {
            notifyItemChanged(i);
            notifyItemChanged(this.selectedPosition);
        }
    }

    public final void updateSubgroupSelection(JumpstartSubgroupModel sub) {
        Intrinsics.checkNotNullParameter(sub, "sub");
        if (this.isSubgroup) {
            int i = this.selectedPosition;
            int size = this.groupItems.size();
            for (int i2 = 0; i2 < size; i2++) {
                Object item = this.groupItems.get(i2).getItem();
                Intrinsics.checkNotNull(item, "null cannot be cast to non-null type com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.graphics.viewmodels.JumpstartSubgroupModel");
                if (Intrinsics.areEqual(((JumpstartSubgroupModel) item).getId(), sub.getId())) {
                    this.selectedPosition = i2;
                }
            }
            if (i != this.selectedPosition) {
                notifyItemChanged(i);
                notifyItemChanged(this.selectedPosition);
            }
        }
    }
}
