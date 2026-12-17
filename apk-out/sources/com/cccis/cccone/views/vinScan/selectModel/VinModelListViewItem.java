package com.cccis.cccone.views.vinScan.selectModel;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.cccis.cccone.databinding.SelectVehicleModelListviewItemBinding;
import com.cccis.cccone.p002domainobjects.vehicle.ITrimVehicle;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: VinModelListViewItem.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\b\u0010\u0013\u001a\u00020\u0014H\u0002R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R(\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\f\u001a\u0004\u0018\u00010\r@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012¨\u0006\u0015"}, d2 = {"Lcom/cccis/cccone/views/vinScan/selectModel/VinModelListViewItem;", "Landroid/widget/LinearLayout;", "ctx", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyle", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "binding", "Lcom/cccis/cccone/databinding/SelectVehicleModelListviewItemBinding;", "value", "Lcom/cccis/cccone/domainobjects/vehicle/ITrimVehicle;", "dataSource", "getDataSource", "()Lcom/cccis/cccone/domainobjects/vehicle/ITrimVehicle;", "setDataSource", "(Lcom/cccis/cccone/domainobjects/vehicle/ITrimVehicle;)V", "bindData", "", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class VinModelListViewItem extends LinearLayout {
    public static final int $stable = 8;
    private final SelectVehicleModelListviewItemBinding binding;
    private ITrimVehicle dataSource;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public VinModelListViewItem(Context ctx) {
        this(ctx, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public VinModelListViewItem(Context ctx, AttributeSet attributeSet) {
        this(ctx, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VinModelListViewItem(Context ctx, AttributeSet attributeSet, int i) {
        super(ctx, attributeSet, i);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        SelectVehicleModelListviewItemBinding selectVehicleModelListviewItemBindingInflate = SelectVehicleModelListviewItemBinding.inflate(LayoutInflater.from(getContext()), this, true);
        Intrinsics.checkNotNullExpressionValue(selectVehicleModelListviewItemBindingInflate, "inflate(...)");
        this.binding = selectVehicleModelListviewItemBindingInflate;
    }

    public /* synthetic */ VinModelListViewItem(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    public final ITrimVehicle getDataSource() {
        return this.dataSource;
    }

    public final void setDataSource(ITrimVehicle iTrimVehicle) {
        this.dataSource = iTrimVehicle;
        bindData();
    }

    private final void bindData() {
        TextView textView = this.binding.vehicleDescription;
        ITrimVehicle iTrimVehicle = this.dataSource;
        textView.setText(iTrimVehicle != null ? iTrimVehicle.vehicleDescription() : null);
        TextView textView2 = this.binding.engineDescription;
        ITrimVehicle iTrimVehicle2 = this.dataSource;
        textView2.setText(iTrimVehicle2 != null ? iTrimVehicle2.engineName() : null);
    }
}
