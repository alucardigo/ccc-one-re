package com.cccis.framework.ui.widget.bottomSheet;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.cccis.framework.ui.R;
import com.cccis.framework.ui.databinding.WorkfileBottomsheetPickerBinding;
import com.google.firebase.analytics.FirebaseAnalytics;
import io.ktor.http.LinkHeader;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BottomSheetPickerView.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tB\u001b\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\n\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\u000bJ\u000e\u0010\u0013\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u0015J\u0010\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0007H\u0002J\u0010\u0010\u0019\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0007H\u0002R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u000e\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/cccis/framework/ui/widget/bottomSheet/BottomSheetPickerView;", "Landroid/widget/LinearLayout;", "ctx", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", LinkHeader.Parameters.Title, "(Landroid/content/Context;I)V", "binding", "Lcom/cccis/framework/ui/databinding/WorkfileBottomsheetPickerBinding;", "bottomSheetItemHeight", "getBottomSheetItemHeight", "()I", "pickerList", "Landroidx/recyclerview/widget/RecyclerView;", "initBottomSheetPickerAdapter", "adapter", "", "scrollToPositionItemCentered", "", FirebaseAnalytics.Param.INDEX, "scrollListToPosition", "FrameworkUI"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class BottomSheetPickerView extends LinearLayout {
    private final WorkfileBottomsheetPickerBinding binding;
    private final int bottomSheetItemHeight;
    private final RecyclerView pickerList;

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
        WorkfileBottomsheetPickerBinding workfileBottomsheetPickerBindingInflate = WorkfileBottomsheetPickerBinding.inflate(LayoutInflater.from(ctx), this, true);
        Intrinsics.checkNotNullExpressionValue(workfileBottomsheetPickerBindingInflate, "inflate(...)");
        this.binding = workfileBottomsheetPickerBindingInflate;
        this.bottomSheetItemHeight = ctx.getResources().getDimensionPixelSize(R.dimen.bottomSheetItemHeight);
        RecyclerView pickerList = workfileBottomsheetPickerBindingInflate.pickerList;
        Intrinsics.checkNotNullExpressionValue(pickerList, "pickerList");
        this.pickerList = pickerList;
    }

    public /* synthetic */ BottomSheetPickerView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    public final int getBottomSheetItemHeight() {
        return this.bottomSheetItemHeight;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BottomSheetPickerView(Context ctx, int i) {
        this(ctx, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        this.binding.labelType.setText(i);
        this.binding.pickerList.setLayoutManager(new LinearLayoutManager(ctx));
    }

    public final BottomSheetPickerView initBottomSheetPickerAdapter(Object adapter) {
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        if (adapter instanceof BottomSheetPickerAdapterBase) {
            this.binding.pickerList.setAdapter((RecyclerView.Adapter) adapter);
            BottomSheetPickerAdapterBase bottomSheetPickerAdapterBase = (BottomSheetPickerAdapterBase) adapter;
            if (bottomSheetPickerAdapterBase.getOpenAtCenter()) {
                scrollToPositionItemCentered(bottomSheetPickerAdapterBase.getSelectedPosition());
                return this;
            }
            scrollListToPosition(bottomSheetPickerAdapterBase.getSelectedPosition());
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
