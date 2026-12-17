package com.cccis.cccone.views.workFile.areas.vehicle.controls;

import androidx.databinding.BindingAdapter;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ConditionRatingBar.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u001a\u0014\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u0007\u001a\u0016\u0010\u0005\u001a\u00020\u0001*\u00020\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0007¨\u0006\b"}, d2 = {"setRating", "", "Lcom/cccis/cccone/views/workFile/areas/vehicle/controls/ConditionRatingBar;", "rating", "Lcom/cccis/cccone/views/workFile/areas/vehicle/controls/ConditionRatingBar$Rating;", "setListener", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/cccis/cccone/views/workFile/areas/vehicle/controls/OnConditionRatingBarListener;", "androidApp"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class ConditionRatingBarKt {
    @BindingAdapter({"rating"})
    public static final void setRating(ConditionRatingBar conditionRatingBar, ConditionRatingBar.Rating rating) {
        Intrinsics.checkNotNullParameter(conditionRatingBar, "<this>");
        Intrinsics.checkNotNullParameter(rating, "rating");
        conditionRatingBar.setConditionRating(rating);
    }

    @BindingAdapter({ServiceSpecificExtraArgs.CastExtraArgs.LISTENER})
    public static final void setListener(ConditionRatingBar conditionRatingBar, OnConditionRatingBarListener onConditionRatingBarListener) {
        Intrinsics.checkNotNullParameter(conditionRatingBar, "<this>");
        conditionRatingBar.setOnConditionRatingBarChangedListener(onConditionRatingBarListener);
    }
}
