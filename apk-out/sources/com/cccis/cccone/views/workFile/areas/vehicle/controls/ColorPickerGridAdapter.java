package com.cccis.cccone.views.workFile.areas.vehicle.controls;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.cccis.cccone.R;
import com.cccis.cccone.SelectColorCellBindingModel_;
import com.cccis.cccone.databinding.EpoxySelectColorCellBinding;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ColorPickerGridAdapter.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ$\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0016J\u0010\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\u0010\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\b\u0010\u0018\u001a\u00020\u0010H\u0016R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/vehicle/controls/ColorPickerGridAdapter;", "Landroid/widget/BaseAdapter;", "ctx", "Landroid/content/Context;", "models", "", "Lcom/cccis/cccone/SelectColorCellBindingModel_;", "<init>", "(Landroid/content/Context;Ljava/util/List;)V", "getModels", "()Ljava/util/List;", "inflator", "Landroid/view/LayoutInflater;", "getView", "Landroid/view/View;", "position", "", "convertView", "parent", "Landroid/view/ViewGroup;", "getItem", "", "getItemId", "", "getCount", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ColorPickerGridAdapter extends BaseAdapter {
    public static final int $stable = 8;
    private final LayoutInflater inflator;
    private final List<SelectColorCellBindingModel_> models;

    /* JADX WARN: Multi-variable type inference failed */
    public ColorPickerGridAdapter(Context ctx, List<? extends SelectColorCellBindingModel_> models) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(models, "models");
        this.models = models;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(ctx);
        Intrinsics.checkNotNullExpressionValue(layoutInflaterFrom, "from(...)");
        this.inflator = layoutInflaterFrom;
    }

    public final List<SelectColorCellBindingModel_> getModels() {
        return this.models;
    }

    @Override // android.widget.Adapter
    public View getView(int position, View convertView, ViewGroup parent) {
        EpoxySelectColorCellBinding epoxySelectColorCellBinding;
        if (convertView == null) {
            ViewDataBinding viewDataBindingInflate = DataBindingUtil.inflate(this.inflator, R.layout.epoxy_select_color_cell, parent, false);
            Intrinsics.checkNotNullExpressionValue(viewDataBindingInflate, "inflate(...)");
            epoxySelectColorCellBinding = (EpoxySelectColorCellBinding) viewDataBindingInflate;
            View root = epoxySelectColorCellBinding.getRoot();
            Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
            root.setTag(epoxySelectColorCellBinding);
        } else {
            Object tag = convertView.getTag();
            Intrinsics.checkNotNull(tag, "null cannot be cast to non-null type com.cccis.cccone.databinding.EpoxySelectColorCellBinding");
            epoxySelectColorCellBinding = (EpoxySelectColorCellBinding) tag;
        }
        Object item = getItem(position);
        Intrinsics.checkNotNull(item, "null cannot be cast to non-null type com.cccis.cccone.SelectColorCellBindingModel_");
        SelectColorCellBindingModel_ selectColorCellBindingModel_ = (SelectColorCellBindingModel_) item;
        epoxySelectColorCellBinding.setViewModel(selectColorCellBindingModel_.viewModel());
        epoxySelectColorCellBinding.setDelegate(selectColorCellBindingModel_.delegate());
        View root2 = epoxySelectColorCellBinding.getRoot();
        Intrinsics.checkNotNullExpressionValue(root2, "getRoot(...)");
        return root2;
    }

    @Override // android.widget.Adapter
    public Object getItem(int position) {
        return this.models.get(position);
    }

    @Override // android.widget.Adapter
    public long getItemId(int position) {
        return this.models.get(position).id();
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.models.size();
    }
}
