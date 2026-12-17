package com.cccis.framework.ui.widget.bottomSheet;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.cccis.framework.ui.R;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BottomSheetPickerAdapterBase.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\b\b&\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B1\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u0018\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\tH\u0016J\u0018\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u00022\u0006\u0010\u001d\u001a\u00020\tH\u0016J\u0010\u0010\u001e\u001a\u00020\u001b2\u0006\u0010\u0006\u001a\u00020\u0007H&J\b\u0010\u001f\u001a\u00020\tH\u0016J\u0010\u0010 \u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\tH\u0002J\u000e\u0010!\u001a\u00020\u00002\u0006\u0010\"\u001a\u00020\u0015R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006#"}, d2 = {"Lcom/cccis/framework/ui/widget/bottomSheet/BottomSheetPickerAdapterBase;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/cccis/framework/ui/widget/bottomSheet/BottomSheetPickerViewHolder;", "domains", "", "Lcom/cccis/framework/ui/widget/bottomSheet/BottomSheetPickerItem;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/cccis/framework/ui/widget/bottomSheet/BaseBottomSheetPickerListener;", "selectedPosition", "", "openAtCenter", "", "<init>", "(Ljava/util/List;Lcom/cccis/framework/ui/widget/bottomSheet/BaseBottomSheetPickerListener;IZ)V", "getSelectedPosition", "()I", "setSelectedPosition", "(I)V", "getOpenAtCenter", "()Z", "viewModel", "", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "onBindViewHolder", "", "holder", "position", "handleOtherOnClickEvent", "getItemCount", "updateSelection", "initViewModel", "vm", "FrameworkUI"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class BottomSheetPickerAdapterBase extends RecyclerView.Adapter<BottomSheetPickerViewHolder> {
    private final List<BottomSheetPickerItem> domains;
    private final BaseBottomSheetPickerListener listener;
    private final boolean openAtCenter;
    private int selectedPosition;
    private Object viewModel;

    public abstract void handleOtherOnClickEvent(BaseBottomSheetPickerListener listener);

    public BottomSheetPickerAdapterBase(List<BottomSheetPickerItem> domains, BaseBottomSheetPickerListener listener, int i, boolean z) {
        Intrinsics.checkNotNullParameter(domains, "domains");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.domains = domains;
        this.listener = listener;
        this.selectedPosition = i;
        this.openAtCenter = z;
    }

    public /* synthetic */ BottomSheetPickerAdapterBase(List list, BaseBottomSheetPickerListener baseBottomSheetPickerListener, int i, boolean z, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, baseBottomSheetPickerListener, (i2 & 4) != 0 ? -1 : i, (i2 & 8) != 0 ? false : z);
    }

    public final int getSelectedPosition() {
        return this.selectedPosition;
    }

    public final void setSelectedPosition(int i) {
        this.selectedPosition = i;
    }

    public final boolean getOpenAtCenter() {
        return this.openAtCenter;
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
        holder.getText().setSelected(this.selectedPosition == position);
        holder.getText().setText(this.domains.get(position).getDisplay());
        holder.getText().setOnClickListener(new View.OnClickListener() { // from class: com.cccis.framework.ui.widget.bottomSheet.BottomSheetPickerAdapterBase$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BottomSheetPickerAdapterBase.onBindViewHolder$lambda$0(this.f$0, position, view);
            }
        });
    }

    static final void onBindViewHolder$lambda$0(BottomSheetPickerAdapterBase bottomSheetPickerAdapterBase, int i, View view) {
        bottomSheetPickerAdapterBase.updateSelection(i);
        BaseBottomSheetPickerListener baseBottomSheetPickerListener = bottomSheetPickerAdapterBase.listener;
        if (baseBottomSheetPickerListener instanceof BottomSheetPickerListener) {
            ((BottomSheetPickerListener) baseBottomSheetPickerListener).bottomSheetPickerItemSelected(bottomSheetPickerAdapterBase.domains.get(i));
        } else {
            bottomSheetPickerAdapterBase.handleOtherOnClickEvent(baseBottomSheetPickerListener);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.domains.size();
    }

    private final void updateSelection(int position) {
        int i = this.selectedPosition;
        this.selectedPosition = position;
        notifyItemChanged(i);
        notifyItemChanged(this.selectedPosition);
    }

    public final BottomSheetPickerAdapterBase initViewModel(Object vm) {
        Intrinsics.checkNotNullParameter(vm, "vm");
        this.viewModel = vm;
        return this;
    }
}
