package com.cccis.cccone.views.workFile.areas.common.bottomSheet;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.cccis.cccone.R;
import com.cccis.cccone.p002domainobjects.NoteCategoryType;
import com.cccis.cccone.p002domainobjects.NoteType;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.firebase.messaging.Constants;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BottomSheetPickerAdapter.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u001d\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u000bH\u0016J\u0018\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u000bH\u0016J\b\u0010\u0018\u001a\u00020\u000bH\u0016J\u0018\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u000bH\u0016J\u0010\u0010\u001c\u001a\u00020\u001a2\u0006\u0010\u0013\u001a\u00020\u000bH\u0002R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\n\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00110\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/common/bottomSheet/BottomSheetCategoryPickerAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/cccis/cccone/views/workFile/areas/common/bottomSheet/BottomSheetPickerViewHolder;", Constants.ScionAnalytics.MessageType.DATA_MESSAGE, "", "Lcom/cccis/cccone/views/workFile/areas/common/bottomSheet/PickerItemCategory;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/cccis/cccone/views/workFile/areas/common/bottomSheet/BottomSheetPickerListener;", "<init>", "(Ljava/util/List;Lcom/cccis/cccone/views/workFile/areas/common/bottomSheet/BottomSheetPickerListener;)V", "selectedPosition", "", "getSelectedPosition", "()I", "setSelectedPosition", "(I)V", "flatList", "Lcom/cccis/cccone/views/workFile/areas/common/bottomSheet/PickerItem;", "getItemViewType", "position", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "getItemCount", "onBindViewHolder", "", "holder", "updateSelection", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class BottomSheetCategoryPickerAdapter extends RecyclerView.Adapter<BottomSheetPickerViewHolder> {
    public static final int $stable = 8;
    private final List<PickerItem> flatList;
    private final BottomSheetPickerListener listener;
    private int selectedPosition;

    public BottomSheetCategoryPickerAdapter(List<PickerItemCategory> data, BottomSheetPickerListener listener) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.listener = listener;
        this.selectedPosition = -1;
        ArrayList arrayList = new ArrayList();
        List<PickerItemCategory> list = data;
        for (PickerItemCategory pickerItemCategory : list) {
            BottomSheetPickerItem bottomSheetPickerItem = (BottomSheetPickerItem) CollectionsKt.firstOrNull((List) pickerItemCategory.getItems());
            Integer value = null;
            Object item = bottomSheetPickerItem != null ? bottomSheetPickerItem.getItem() : null;
            Intrinsics.checkNotNull(item, "null cannot be cast to non-null type com.cccis.cccone.domainobjects.NoteType");
            NoteCategoryType noteCategoryTypeID = ((NoteType) item).getNoteCategoryTypeID();
            if (noteCategoryTypeID != null) {
                value = noteCategoryTypeID.getValue();
            }
            pickerItemCategory.setTypeId(value);
        }
        for (PickerItemCategory pickerItemCategory2 : CollectionsKt.sortedWith(list, new Comparator() { // from class: com.cccis.cccone.views.workFile.areas.common.bottomSheet.BottomSheetCategoryPickerAdapter$special$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(((PickerItemCategory) t).getTypeId(), ((PickerItemCategory) t2).getTypeId());
            }
        })) {
            arrayList.add(pickerItemCategory2);
            Iterator it = CollectionsKt.sortedWith(pickerItemCategory2.getItems(), new Comparator() { // from class: com.cccis.cccone.views.workFile.areas.common.bottomSheet.BottomSheetCategoryPickerAdapter$_init_$lambda$2$$inlined$sortedBy$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    return ComparisonsKt.compareValues(Long.valueOf(((BottomSheetPickerItem) t).getId()), Long.valueOf(((BottomSheetPickerItem) t2).getId()));
                }
            }).iterator();
            while (it.hasNext()) {
                arrayList.add((BottomSheetPickerItem) it.next());
            }
        }
        this.flatList = arrayList;
    }

    public final int getSelectedPosition() {
        return this.selectedPosition;
    }

    public final void setSelectedPosition(int i) {
        this.selectedPosition = i;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        PickerItem pickerItem = this.flatList.get(position);
        if (pickerItem instanceof BottomSheetPickerItem) {
            return BottomSheetType.Item.getEnumVal();
        }
        if (pickerItem instanceof PickerItemCategory) {
            return BottomSheetType.Category.getEnumVal();
        }
        return -1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public BottomSheetPickerViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(parent.getContext());
        if (viewType == BottomSheetType.Item.getEnumVal()) {
            View viewInflate = layoutInflaterFrom.inflate(R.layout.workfile_bottomsheet_picker_item, parent, false);
            Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
            return new BottomSheetPickerViewHolder(viewInflate);
        }
        View viewInflate2 = layoutInflaterFrom.inflate(R.layout.workfile_bottomsheet_picker_category, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate2, "inflate(...)");
        return new BottomSheetPickerViewHolder(viewInflate2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.flatList.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(BottomSheetPickerViewHolder holder, final int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        final PickerItem pickerItem = this.flatList.get(position);
        TextView text = holder.getText();
        if (pickerItem instanceof BottomSheetPickerItem) {
            text.setText(((BottomSheetPickerItem) pickerItem).getDisplay());
            text.setSelected(this.selectedPosition == position);
            text.setOnClickListener(new View.OnClickListener() { // from class: com.cccis.cccone.views.workFile.areas.common.bottomSheet.BottomSheetCategoryPickerAdapter$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    BottomSheetCategoryPickerAdapter.onBindViewHolder$lambda$0(this.f$0, position, pickerItem, view);
                }
            });
        } else {
            String display = pickerItem.getDisplay();
            Locale locale = Locale.getDefault();
            Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
            String upperCase = display.toUpperCase(locale);
            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
            text.setText(upperCase);
        }
    }

    static final void onBindViewHolder$lambda$0(BottomSheetCategoryPickerAdapter bottomSheetCategoryPickerAdapter, int i, PickerItem pickerItem, View view) {
        bottomSheetCategoryPickerAdapter.updateSelection(i);
        bottomSheetCategoryPickerAdapter.listener.bottomSheetPickerItemSelected((BottomSheetPickerItem) pickerItem);
    }

    private final void updateSelection(int position) {
        int i = this.selectedPosition;
        this.selectedPosition = position;
        notifyItemChanged(i);
        notifyItemChanged(this.selectedPosition);
    }
}
