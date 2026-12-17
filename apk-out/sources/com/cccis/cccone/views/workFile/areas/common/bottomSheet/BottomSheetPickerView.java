package com.cccis.cccone.views.workFile.areas.common.bottomSheet;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.cccis.cccone.R;
import com.cccis.cccone.databinding.WorkfileBottomsheetPickerBinding;
import com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.graphics.views.GraphicsGroupBottomSheetPickerAdapter;
import com.cccis.cccone.views.workFile.areas.jumpstart.loading.BottomSheetJumpstartPoiPickerAdapter;
import com.google.firebase.analytics.FirebaseAnalytics;
import io.ktor.http.LinkHeader;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BottomSheetPickerView.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tB\u001b\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\n\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\u000bJ\u000e\u0010\u0016\u001a\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u0018J\u0010\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u0007H\u0002J\u0010\u0010\u001c\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u0007H\u0002R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0013\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u001d"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/common/bottomSheet/BottomSheetPickerView;", "Landroid/widget/LinearLayout;", "ctx", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", LinkHeader.Parameters.Title, "(Landroid/content/Context;I)V", "binding", "Lcom/cccis/cccone/databinding/WorkfileBottomsheetPickerBinding;", "bottomSheetItemHeight", "pickerList", "Landroidx/recyclerview/widget/RecyclerView;", "labelType", "Landroid/widget/TextView;", "recyclerView", "getRecyclerView", "()Landroidx/recyclerview/widget/RecyclerView;", "initBottomSheetPickerAdapter", "adapter", "", "scrollToPositionItemCentered", "", FirebaseAnalytics.Param.INDEX, "scrollListToPosition", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class BottomSheetPickerView extends LinearLayout {
    public static final int $stable = 8;
    private final WorkfileBottomsheetPickerBinding binding;
    private final int bottomSheetItemHeight;
    private final TextView labelType;
    private final RecyclerView pickerList;
    private final RecyclerView recyclerView;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BottomSheetPickerView(Context ctx) {
        this(ctx, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BottomSheetPickerView(Context ctx, AttributeSet attributeSet) {
        this(ctx, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BottomSheetPickerView(Context ctx, AttributeSet attributeSet, int i) {
        super(ctx, attributeSet, i);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        WorkfileBottomsheetPickerBinding workfileBottomsheetPickerBindingInflate = WorkfileBottomsheetPickerBinding.inflate(LayoutInflater.from(getContext()), this, true);
        Intrinsics.checkNotNullExpressionValue(workfileBottomsheetPickerBindingInflate, "inflate(...)");
        this.binding = workfileBottomsheetPickerBindingInflate;
        this.bottomSheetItemHeight = ctx.getResources().getDimensionPixelSize(R.dimen.bottomSheetItemHeight);
        RecyclerView pickerList = workfileBottomsheetPickerBindingInflate.pickerList;
        Intrinsics.checkNotNullExpressionValue(pickerList, "pickerList");
        this.pickerList = pickerList;
        TextView labelType = workfileBottomsheetPickerBindingInflate.labelType;
        Intrinsics.checkNotNullExpressionValue(labelType, "labelType");
        this.labelType = labelType;
        this.recyclerView = pickerList;
    }

    public /* synthetic */ BottomSheetPickerView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    public final RecyclerView getRecyclerView() {
        return this.recyclerView;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BottomSheetPickerView(Context ctx, int i) {
        this(ctx, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        this.labelType.setText(i);
        this.pickerList.setLayoutManager(new LinearLayoutManager(ctx));
    }

    public final BottomSheetPickerView initBottomSheetPickerAdapter(Object adapter) {
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        if (adapter instanceof BottomSheetPickerAdapter) {
            this.pickerList.setAdapter((RecyclerView.Adapter) adapter);
            BottomSheetPickerAdapter bottomSheetPickerAdapter = (BottomSheetPickerAdapter) adapter;
            if (bottomSheetPickerAdapter.getOpenAtCenter()) {
                scrollToPositionItemCentered(bottomSheetPickerAdapter.getSelectedPosition());
                return this;
            }
            scrollListToPosition(bottomSheetPickerAdapter.getSelectedPosition());
            return this;
        }
        if (adapter instanceof BottomSheetPoiPickerAdapter) {
            this.pickerList.setAdapter((RecyclerView.Adapter) adapter);
            scrollToPositionItemCentered(((BottomSheetPoiPickerAdapter) adapter).getSelectedPosition());
            return this;
        }
        if (adapter instanceof BottomSheetCategoryPickerAdapter) {
            this.pickerList.setAdapter((RecyclerView.Adapter) adapter);
            scrollListToPosition(((BottomSheetCategoryPickerAdapter) adapter).getSelectedPosition());
            return this;
        }
        if (adapter instanceof BottomSheetJumpstartPoiPickerAdapter) {
            this.pickerList.setAdapter((RecyclerView.Adapter) adapter);
            scrollToPositionItemCentered(((BottomSheetJumpstartPoiPickerAdapter) adapter).getSelectedPosition());
            return this;
        }
        if (adapter instanceof GraphicsGroupBottomSheetPickerAdapter) {
            this.pickerList.setAdapter((RecyclerView.Adapter) adapter);
            scrollToPositionItemCentered(((GraphicsGroupBottomSheetPickerAdapter) adapter).getSelectedPosition());
        }
        return this;
    }

    private final void scrollToPositionItemCentered(int index) {
        if (index != -1) {
            int i = this.pickerList.getLayoutParams().height;
            RecyclerView.LayoutManager layoutManager = this.pickerList.getLayoutManager();
            Intrinsics.checkNotNull(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
            ((LinearLayoutManager) layoutManager).scrollToPositionWithOffset(index, (i - this.bottomSheetItemHeight) / 2);
        }
    }

    private final void scrollListToPosition(int index) {
        if (index != -1) {
            this.pickerList.scrollToPosition(index);
        }
    }
}
