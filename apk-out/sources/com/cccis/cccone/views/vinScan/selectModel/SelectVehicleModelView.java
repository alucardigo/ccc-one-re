package com.cccis.cccone.views.vinScan.selectModel;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import com.cccis.cccone.databinding.SelectVehicleModelViewBinding;
import com.cccis.cccone.p002domainobjects.vehicle.ITrimVehicle;
import com.cccis.framework.ui.android.ListDataSource;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SelectVehicleModelView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u001c\u0010\u001b\u001a\u00020#2\u0006\u0010\u001d\u001a\u00020\u001e2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017J\b\u0010$\u001a\u00020#H\u0002R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\f\u001a\u00020\r8F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0010\u001a\u00020\u00118F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0014\u001a\u00020\r8F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u000fR\"\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u0017X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u001c\u0010\u001d\u001a\u0004\u0018\u00010\u001eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"¨\u0006%"}, d2 = {"Lcom/cccis/cccone/views/vinScan/selectModel/SelectVehicleModelView;", "Landroid/widget/LinearLayout;", "ctx", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyle", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "binding", "Lcom/cccis/cccone/databinding/SelectVehicleModelViewBinding;", "vinTextView", "Landroid/widget/TextView;", "getVinTextView", "()Landroid/widget/TextView;", "modelsList", "Landroid/widget/ListView;", "getModelsList", "()Landroid/widget/ListView;", "vehicleDescriptionTextView", "getVehicleDescriptionTextView", "dataSource", "", "Lcom/cccis/cccone/domainobjects/vehicle/ITrimVehicle;", "getDataSource", "()Ljava/util/List;", "setDataSource", "(Ljava/util/List;)V", "vin", "", "getVin", "()Ljava/lang/String;", "setVin", "(Ljava/lang/String;)V", "", "bindData", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class SelectVehicleModelView extends LinearLayout {
    public static final int $stable = 8;
    private final SelectVehicleModelViewBinding binding;
    private List<? extends ITrimVehicle> dataSource;
    private String vin;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SelectVehicleModelView(Context ctx) {
        this(ctx, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SelectVehicleModelView(Context ctx, AttributeSet attributeSet) {
        this(ctx, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SelectVehicleModelView(Context ctx, AttributeSet attributeSet, int i) {
        super(ctx, attributeSet, i);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        SelectVehicleModelViewBinding selectVehicleModelViewBindingInflate = SelectVehicleModelViewBinding.inflate(LayoutInflater.from(getContext()), this, true);
        Intrinsics.checkNotNullExpressionValue(selectVehicleModelViewBindingInflate, "inflate(...)");
        this.binding = selectVehicleModelViewBindingInflate;
    }

    public /* synthetic */ SelectVehicleModelView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    public final TextView getVinTextView() {
        TextView vinTextView = this.binding.vinTextView;
        Intrinsics.checkNotNullExpressionValue(vinTextView, "vinTextView");
        return vinTextView;
    }

    public final ListView getModelsList() {
        ListView modelsList = this.binding.modelsList;
        Intrinsics.checkNotNullExpressionValue(modelsList, "modelsList");
        return modelsList;
    }

    public final TextView getVehicleDescriptionTextView() {
        TextView vehicleDescription = this.binding.vehicleDescription;
        Intrinsics.checkNotNullExpressionValue(vehicleDescription, "vehicleDescription");
        return vehicleDescription;
    }

    public final List<ITrimVehicle> getDataSource() {
        return this.dataSource;
    }

    public final void setDataSource(List<? extends ITrimVehicle> list) {
        this.dataSource = list;
    }

    public final String getVin() {
        return this.vin;
    }

    public final void setVin(String str) {
        this.vin = str;
    }

    public final void setDataSource(String vin, List<? extends ITrimVehicle> dataSource) {
        Intrinsics.checkNotNullParameter(vin, "vin");
        Intrinsics.checkNotNullParameter(dataSource, "dataSource");
        this.dataSource = dataSource;
        this.vin = vin;
        bindData();
    }

    private final void bindData() {
        List<? extends ITrimVehicle> list = this.dataSource;
        if (list == null) {
            throw new IllegalStateException("Required value was null.".toString());
        }
        this.binding.vinTextView.setText(this.vin);
        this.binding.modelsList.setAdapter((ListAdapter) new ListDataSource<ITrimVehicle>(list, this) { // from class: com.cccis.cccone.views.vinScan.selectModel.SelectVehicleModelView.bindData.1
            final /* synthetic */ List<ITrimVehicle> $dataSource;
            final /* synthetic */ SelectVehicleModelView this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(list);
                this.$dataSource = list;
                this.this$0 = this;
            }

            @Override // com.cccis.framework.ui.android.ListDataSource, android.widget.Adapter
            public View getView(int i, View view, ViewGroup viewGroup) {
                Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
                ITrimVehicle iTrimVehicle = this.$dataSource.get(i);
                Context context = this.this$0.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                VinModelListViewItem vinModelListViewItem = new VinModelListViewItem(context, null, 0, 6, null);
                vinModelListViewItem.setDataSource(iTrimVehicle);
                return vinModelListViewItem;
            }
        });
    }
}
