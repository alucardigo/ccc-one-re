package com.cccis.cccone.views.workFile.areas.jumpstart.loading;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.cccis.cccone.R;
import com.cccis.cccone.p002domainobjects.PointOfImpact;
import com.cccis.cccone.views.workFile.areas.common.bottomSheet.BottomSheetPickerItem;
import com.cccis.cccone.views.workFile.areas.common.bottomSheet.BottomSheetPickerViewHolder;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BottomSheetJumpstartPoiPickerAdapter.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B/\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u0018\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u000bH\u0016J\u0018\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00022\u0006\u0010\u0019\u001a\u00020\u000bH\u0016J\b\u0010\u001a\u001a\u00020\u000bH\u0016J\u0010\u0010\u001b\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u000bH\u0002R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\n\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u0006\u001c"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/jumpstart/loading/BottomSheetJumpstartPoiPickerAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/cccis/cccone/views/workFile/areas/common/bottomSheet/BottomSheetPickerViewHolder;", "poiItems", "", "Lcom/cccis/cccone/views/workFile/areas/common/bottomSheet/BottomSheetPickerItem;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/cccis/cccone/views/workFile/areas/jumpstart/loading/JumpstartPointOfImpactListener;", "viewModel", "Lcom/cccis/cccone/views/workFile/areas/jumpstart/loading/IJumpstartPoiSelectViewModel;", "selectedPosition", "", "<init>", "(Ljava/util/List;Lcom/cccis/cccone/views/workFile/areas/jumpstart/loading/JumpstartPointOfImpactListener;Lcom/cccis/cccone/views/workFile/areas/jumpstart/loading/IJumpstartPoiSelectViewModel;I)V", "getSelectedPosition", "()I", "setSelectedPosition", "(I)V", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "onBindViewHolder", "", "holder", "position", "getItemCount", "updateSelection", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class BottomSheetJumpstartPoiPickerAdapter extends RecyclerView.Adapter<BottomSheetPickerViewHolder> {
    public static final int $stable = 8;
    private final JumpstartPointOfImpactListener listener;
    private final List<BottomSheetPickerItem> poiItems;
    private int selectedPosition;
    private final IJumpstartPoiSelectViewModel viewModel;

    public BottomSheetJumpstartPoiPickerAdapter(List<BottomSheetPickerItem> poiItems, JumpstartPointOfImpactListener listener, IJumpstartPoiSelectViewModel viewModel, int i) {
        Intrinsics.checkNotNullParameter(poiItems, "poiItems");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.poiItems = poiItems;
        this.listener = listener;
        this.viewModel = viewModel;
        this.selectedPosition = i;
        if (i > -1 && Intrinsics.areEqual(poiItems.get(i).getDisplay(), PointOfImpact.POI0.toString())) {
            this.selectedPosition = -1;
        }
        PointOfImpact selectedPoi = viewModel.getSelectedPoi();
        if (selectedPoi != null) {
            int i2 = 0;
            int i3 = -1;
            for (Object obj : poiItems) {
                int i4 = i2 + 1;
                if (i2 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                Object item = ((BottomSheetPickerItem) obj).getItem();
                Intrinsics.checkNotNull(item, "null cannot be cast to non-null type com.cccis.cccone.domainobjects.PointOfImpact");
                if (selectedPoi == ((PointOfImpact) item)) {
                    i3 = i2;
                }
                i2 = i4;
            }
            if (i3 != -1) {
                this.selectedPosition = i3;
            }
        }
    }

    public /* synthetic */ BottomSheetJumpstartPoiPickerAdapter(List list, JumpstartPointOfImpactListener jumpstartPointOfImpactListener, IJumpstartPoiSelectViewModel iJumpstartPoiSelectViewModel, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, jumpstartPointOfImpactListener, iJumpstartPoiSelectViewModel, (i2 & 8) != 0 ? -1 : i);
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
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.workfile_bottomsheet_picker_item, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        return new BottomSheetPickerViewHolder(viewInflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(BottomSheetPickerViewHolder holder, final int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        final BottomSheetPickerItem bottomSheetPickerItem = this.poiItems.get(position);
        holder.getText().setSelected(this.selectedPosition == position);
        holder.getText().setText(bottomSheetPickerItem.getDisplay());
        holder.getText().setOnClickListener(new View.OnClickListener() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.loading.BottomSheetJumpstartPoiPickerAdapter$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BottomSheetJumpstartPoiPickerAdapter.onBindViewHolder$lambda$0(this.f$0, position, bottomSheetPickerItem, view);
            }
        });
    }

    static final void onBindViewHolder$lambda$0(BottomSheetJumpstartPoiPickerAdapter bottomSheetJumpstartPoiPickerAdapter, int i, BottomSheetPickerItem bottomSheetPickerItem, View view) {
        bottomSheetJumpstartPoiPickerAdapter.updateSelection(i);
        JumpstartPointOfImpactListener jumpstartPointOfImpactListener = bottomSheetJumpstartPoiPickerAdapter.listener;
        Object item = bottomSheetPickerItem.getItem();
        Intrinsics.checkNotNull(item, "null cannot be cast to non-null type com.cccis.cccone.domainobjects.PointOfImpact");
        jumpstartPointOfImpactListener.onPoiBottomsheetItemClicked((PointOfImpact) item, bottomSheetJumpstartPoiPickerAdapter.viewModel);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.poiItems.size();
    }

    private final void updateSelection(int position) {
        int i = this.selectedPosition;
        this.selectedPosition = position;
        notifyItemChanged(i);
        notifyItemChanged(this.selectedPosition);
    }
}
