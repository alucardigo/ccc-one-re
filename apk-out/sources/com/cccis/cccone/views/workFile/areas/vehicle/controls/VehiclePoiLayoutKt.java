package com.cccis.cccone.views.workFile.areas.vehicle.controls;

import androidx.databinding.BindingAdapter;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: VehiclePoiLayout.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0016\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004H\u0007¨\u0006\u0005"}, d2 = {"setListener", "", "Lcom/cccis/cccone/views/workFile/areas/vehicle/controls/VehiclePoiLayout;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/cccis/cccone/views/workFile/areas/vehicle/controls/OnPoiSelectedListener;", "androidApp"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class VehiclePoiLayoutKt {
    @BindingAdapter({ServiceSpecificExtraArgs.CastExtraArgs.LISTENER})
    public static final void setListener(VehiclePoiLayout vehiclePoiLayout, OnPoiSelectedListener onPoiSelectedListener) {
        Intrinsics.checkNotNullParameter(vehiclePoiLayout, "<this>");
        vehiclePoiLayout.setOnPoiSelectedListener(onPoiSelectedListener);
    }
}
